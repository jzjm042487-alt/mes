<template>
    <div
    style="overflow-y: auto;height: 100vh;"
    @scroll="scrollEventFn"
      class="body-bg fx-col"
      v-loading="loading"
      element-loading-text="加载中..."
    >
      <main>
        <div style="margin: auto;">
          <el-tabs
          v-model="activeName"
          @tab-change="activeNamechange"
          style="margin: 10px 10px 0"
        >
          <el-tab-pane label="对接焊" name="9"></el-tab-pane>
          <el-tab-pane label="角焊缝" name="10"></el-tab-pane>
        </el-tabs>
        </div>
        <el-row
          :gutter="5"
          align="middle"
          justify="space-around"
          class="serchbox"
        >
          <el-col :span="24">
            <!-- <el-date-picker style="width: 100%;margin-bottom: 6px;" value-format="YYYY-MM-DD" v-model="search.searchbegindate1" type="date"
                          placeholder="开始日期" /> -->
            <el-select
              style="width: 100%; margin-bottom: 6px"
              multiple
              clearable
              ref="selectblur"
              placeholder="状态"
              v-model="search.checkstatus"
            >
              <!-- <el-option label="未审批" value="0"> </el-option> -->
              <!-- <el-option label="已撤销" value="1"> </el-option> -->
              <el-option label="已下发" value="5"> </el-option>
              <el-option label="生产中" value="3"> </el-option>
              <!-- <el-option label="已驳回" value="2"> </el-option> -->
              <el-option label="已完成" value="4"> </el-option>
              
            </el-select>
  
            <el-input
              size="default"
              v-model="search.jobnumber"
              @keyup.enter="loadData"
              placeholder="工作号"
              style="padding-bottom: 5px"
            >
            </el-input>
  
            <el-input
              size="default"
              v-model="search.partsdrawingnumber"
              @keyup.enter="loadData"
              placeholder="部件号"
            >
              <template #append
                ><el-icon @click="loadData" style="color: #409eff">
                  <Search /> </el-icon
              ></template>
            </el-input>
          </el-col>
        </el-row>
        <div style="display: flex; justify-content: space-between">
          <h6 style="padding: 13px 10px 0px">共{{ totality }}条</h6>
          <!-- <el-pagination
            style="margin: 5px 10px -5px !important"
            small
            background
            layout="prev, pager, next"
            :total="totality"
            @current-change="(value: number) => currentnumber(value)"
            v-model:current-page="currentPage"
            class="mt-4"
          >
          </el-pagination> -->
        </div>
        <!-- 卡片列表 -->
        <ListCard
          :Data="listData1"
          :field-conf="fieldConf"
          :card-class-name="cardClass"
          @load-data="setCardData"
          @click-card="cardClick"
          :column="2"
        >
          <template #default="{ row }">
            <button class="btn bgcolor" style="margin-bottom: 10px"
            @click.stop='DjhDetailsclick(row)' >查看报告详情
            </button>
          </template>
        </ListCard>
      </main>
    </div>
  </template>
  
  <script setup lang="ts">
  import { ref, reactive, onMounted } from "vue";
  import { useRouter } from "vue-router";
  import ListCard from "@/components/listCard.vue";
  import { $post } from "@/utils/request";
  const router = useRouter();

  /* 1.特殊属性 */
  interface listType {
    [x: string]: any;
  }
  let currentPage = ref(1); //当前页码
  let totality = ref(0); //数据总条数
  const selectblur=ref()
  /* 2.变量声明 */
  let loading = ref(false);
  let activeName = ref("9");
  // 搜索
  let search = reactive({
    jobnumber: "",
    partsdrawingnumber:'',
    drawing: "",
    checkstatus: ['5','3'],
  });
  // 卡片列表
  let listData1 = ref<listType[]>([]);
  // 卡片字段
  let fieldConf = [
    {
      label: "工  号:",
      prop: "jobnumber",
    },
    {
      label: "部件图号:",
      prop: "partsdrawingnumber",
      // }, {
      //     label: '进度:',
      //     prop: 'schedule',
      //     format: (val: string) => val + '%'
    },
    {
      label: "部件名称:",
      prop: "partsdrawingname",
      span: 2,
    },
    {
      label: "状态:",
      prop: "productionstatus",
      span: 1,
      format: (val: string) => {
        if (val == "0") {
          return "未开始";
        } else if (val == "1") {
          return "生产中";
        } else if (val == "2") {
          return "已完成";
        }
        //  else if (val == "3") {
        //   return "生产中";
        // } else if (val == "4") {
        //   return "已完成";
        // } else if (val == "5") {
        //   return "已下发";
        // }
      },
    },
    {
      label: "计划量:",
      prop: "qty",
    },
    {
      label: "待完成数:",
      prop: "dwcnumber",
    },
      {
      label: "完成数:",
      prop: "finishednum",
    },
    {
      label: "返修总数:",
      prop: "wasteqty",
    },
    {
      label: "生成方式:",
      prop: "dispatchtype",
      format: (val: string) => {
        if (val == "5") {
          return "固定焊手动生成";
        } else if (val == "6") {
          return "工段计划自动生成";
        } 
      },
    },
    {
      label: "备注:",
      prop: "remark",
    },
  
    // {
    //   label: "撤回总数:",
    //   prop: "chnumber",
    // },
  ];

  /* 5.默认执行函数 */
  onMounted(() => {
    document.title = "固定焊报工";
    let params =  window.localStorage.getItem('jobnumber2');
    let mompartsdrawingnumber= window.localStorage.getItem('mompartsdrawingnumber2');
  if(params){
    search.jobnumber=params
  }
  if(mompartsdrawingnumber){
    search.partsdrawingnumber=mompartsdrawingnumber
  }
   
    loadData();
  });
  function activeNamechange(tab:any) {
    activeName.value = tab;
    currentPage.value=1
    loadData();  
  }
  /* 3.事件函数 */
  function scrollEventFn(event:any){
  const { scrollTop, clientHeight, scrollHeight } = event.target;
      // 当滚动到底部时，并且没有正在加载更多的状态&& !this.isLoadingMore
      if (scrollTop + clientHeight >= scrollHeight ) {
          if(totality.value!=listData1.value.length){
            currentPage.value++
            loadData()
          }
      }
}
  // 查询、加载
  async function loadData() {
    loading.value = true;
    let query: any = { ...search };
    query.checkstatus = query.checkstatus.toString();
    let res = await $post(
      "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/findGdhPlanList222/10/" +
        currentPage.value,
      {
        ...query,
        componenttype: activeName.value,
      }
    );
    selectblur.value.blur()
    loading.value = false;
    if (res.code == 200) {
      if(res.data.length>0){
        res.data.forEach((item:any)=>{
          item.dwcnumber=Number(item.qty)-Number(item.finishednum)
        })
        res.data.sort(function(a:any,b:any){
          if (a.jobnumber !== b.jobnumber) {
              return a.jobnumber-b.jobnumber
            }
             // 如果jobnumber相同，则按照partsdrawingnumber属性进行升序排序
            return a.partsdrawingnumber.localeCompare(b.partsdrawingnumber);
          })
      }
      if(currentPage.value>1){
        listData1.value = listData1.value.concat(res.data)
      }else{
        listData1.value = res.data;
      }
      totality.value = res.totality;
    }
    
  }

  // 加载更多
  function setCardData(cb: Function) {
    cb && cb();
  }
  function DjhDetailsclick(row:any) {
     row.activeName=activeName.value
     router.push({
      name: "DjhDetails",
      state: { params: JSON.stringify(row) },
    });
  }
  /* 4.功能按钮函数 */
  //分页切换加载
  // function currentnumber(e: number) {
  //   currentPage.value = e;
  //   loadData();
  // }
  // 点击卡片
  function cardClick(obj: any, index: any) {
      obj['activeName']=activeName.value
    router.push({
      name: "djhbg",
      state: { params: JSON.stringify(obj) },
    });
  }
  function cardClass(item: any) {
    // if (item.productionstatus == 0) {
    //     return 'green'
    // }
    return "";
  }
  </script>
  
  <style scoped>
  .head-box {
    display: flex;
    justify-content: space-between;
    align-items: center;
    font-weight: 500;
    max-width: 100%;
    white-space: nowrap;
    text-overflow: ellipsis;
    color: #333;
    font-size: 17px;
  }
  
  .head-box::after {
    content: "";
  }
  
  .serchbox {
    padding: 5px;
  }
  </style>
  