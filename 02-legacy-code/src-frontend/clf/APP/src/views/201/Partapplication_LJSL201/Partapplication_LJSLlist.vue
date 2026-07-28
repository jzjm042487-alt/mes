<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
      <main class="fx-fill" style="overflow: hidden;">
        <div class="fill-tabs">
          <!-- tab -->
          <!-- <div style="display:flex;align-items:center;justify-content: center;width:100%">
            <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
                <el-tab-pane label="待出库" name="first"></el-tab-pane>
                <el-tab-pane label="已完成" name="second"></el-tab-pane>
            </el-tabs>
         </div> -->
          <div class="el-tab-pane fx-col">
            <!-- 搜索 -->
            <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
              <el-col >
                <div style="display: flex;flex-wrap: wrap;">
                  <div class="headerview" >
                   <!-- <div style="width: 28%;text-align: left;margin-left:3%">工号:</div> -->
                   <el-input  clearable style="width: 98%;" v-model="search.jobNumber" @keyup.enter="loadData(1)" placeholder="工号">
                </el-input>
                </div>
                <div class="headerview" >
                  <!-- <div style="width: 28%;text-align: left;margin-left:3%">部件图号:</div> -->
                   <el-input clearable style="width: 98%;" v-model="search.partNo" @keyup.enter="loadData(1)" placeholder="部件图号">
                </el-input>
                </div>
                <div class="headerview" style="width:100%;margin-left:2%"  >
                  <div style="width: 25%;text-align: left;">单据时间:</div>
                  <DateRange @submit="DateRangeChange"  :search="false" ></DateRange>
                   <el-button type="primary" @click="loadData(1)" :icon="Search">查询</el-button>
                </div>
              </div>
              </el-col>
              <div style="display: flex;justify-content: flex-end;width: 97%;margin:10px auto;">
                <el-pagination
                    style="margin:5px 10px -5px !important" small background layout="total,prev, pager, next" :total="totality"
                    @current-change="(value: number) => loadDataclick(value)" v-model:current-page="search.pageIndex"
                    class="mt-4"> </el-pagination>
              </div>
            </el-row>
              <ListCard :Data="listData" :min-date="minDate" :max-date="maxdate" :field-conf="fieldConf"  @click-card="goTask" :column="2">
              </ListCard>
              <div style="height:10vh"></div>
          </div>
        </div>
      </main>
    
      <!-- <van-calendar v-model:show="showtime" type="range" @confirm="onConfirm" /> -->
      <!-- 弹窗等 -->
      <el-drawer v-model="drawer" title="标题" direction="ltr" size="80%">
        <template #default>
          <el-form size="large" :model="formData" ref="HeaderSearch" label-width="100px" label-position="top">
            <el-row justify="center">
              <el-col :xs="22" :pull="1">
                <el-form-item label="用户" prop="mompartsdrawingnumber">
                  <el-input v-model="formData.name" placeholder="请输入"></el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="22" :pull="1">
                <el-form-item label="编码" prop="mompartsdrawingname">
                  <el-input v-model="formData.code" placeholder="请输入"></el-input>
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </template>
        <template #footer>
          <div style="flex: auto">
            <el-button @click="cancelClick" size="large">取消</el-button>
            <el-button type="primary" @click="confirmClick" size="large">查询</el-button>
          </div>
        </template>
      </el-drawer>
    </div>
  </template>
  
  <script setup lang="ts">
  import { ref, reactive , onMounted } from "vue";
  import { useRouter } from "vue-router";
  import DateRange from "@/components/DateRange.vue";
  import ListCard from "@/components/listCard.vue";
  import { $post  } from '@/utils/request'
  import  { TabsPaneContext,ElMessage } from 'element-plus'
  let activeName = ref('second')  //first
  const router = useRouter();
  const handleClick = (tab: TabsPaneContext, event: Event) => {
    search.value.flag=tab.index
    loadData(1)
}
  onMounted(()=>{
    document.title='零件申领'
     let datas= JSON.parse(sessionStorage.getItem('searchdata')||'{}');
    Object.assign(search.value, datas);
    // activeName.value=datas.flag=='0'?'first':'second'
    search.value.pageIndex=1,
    search.value.pageSize=20
    sessionStorage.removeItem('searchdata')
      loadData(1)
   
  })


  // =========== 1.头部搜索 =========== 
  let loading=ref(false);
  let minDate=ref('2010, 0, 1')
  let maxdate=ref('2010, 0, 1')
  let pageNumber=ref(1)  //当前页码
  let totality = ref(0)//数据总条数
  // 卡片字段
  let fieldConf=[{
    label:'单据编号:',
    span:2,
    prop:'momoutcode'
  },{
    label:'单据时间:',
    prop:'momdocumenttime'
  },
  // {
  //   label:'单据状态:',
  //   prop:'momdocumentstate',
  //   format: (momdocumentstate:any)=>{
  //     if(momdocumentstate==0){
	// 			return "已完成"
	// 		}else if(momdocumentstate==1){
	// 			return "存草稿"
	// 		}else if(momdocumentstate==2){
	// 			return "已红冲"
	// 		}else if(momdocumentstate==3){
	// 			return "待出库"
	// 		}
  //   }
  //   // format: (val: string) =>val=== null ?'否':'是'
  // },
  {
    label:'工号:',
    prop:'momjobnumber'
  },{
    label:'部件号:',
    prop:'mompartsdrawingnumber'
  },{
    label:'所属班组:',
    prop:'momteamname',
      format: (val: string) =>val||'-'
  },{
    label:'申请人:',
    prop:'name_CHS'
  }]
  // 查询
  let search = ref<any>({
    jobNumber:'',  //工号
    partNo:'',  //部件图号
    startTime:'',   //开始时间
    endTime:'',   //结束时间
    flag: "0", //状态0 待出库 1已出库
    pageIndex:1,
    pageSize:20
  })

  // 选择日期区间
  function DateRangeChange(values:any) {
    if(values[0]!=''){
      search.value.startTime=values[0]+' '+'00:00:00'
      search.value.endTime=values[1]+' '+'23:59:59'
    }else{
      search.value.startTime=''
      search.value.endTime=''
    }
    loadData(1)
    
    }
  // 日期选择
  function date_click(e:any){
    if(e){
      search.value.startTime=datachange(e[0])+' '+'00:00:00'
      search.value.endTime=datachange(e[1])+' '+'23:59:59'
    }else{
      search.value.startTime=''
      search.value.endTime=''
    }
    loadData(1)
  }
  // 格式化日期
  function datachange(e:any){
			  var dt = new Date(e);
        let year = dt.getFullYear();
          let month = (dt.getMonth() + 1).toString().padStart(2,'0');
          let date = dt.getDate().toString().padStart(2,'0');
			    return `${year}-${month}-${date}`;
      }
  // 加载数据  
  async function loadData(e:any) {
    if(e==1){pageNumber.value=1}
    search.value.pageIndex=pageNumber.value
    let res =await $post('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getMainListData', search.value)
      if(res.status==200){
        if(res.data.length>0){
          listData.value = res.data
          totality.value=Number(res.total)
        }else{
          listData.value =[]
          totality.value=0
        }
      }else{
        listData.value =[];
        ElMessage.error({ message: res.info})
      }
      
  }

  // 侧边弹窗
  let drawer = ref(false);
  let formData = reactive({
    name: '',
    id: '',
    age: '',
    code: '',
    date:'',
    text:''
  })
   

 function loadDataclick(e:any){
  pageNumber.value=e
   loadData('')
 }
   
  function cancelClick() {
    drawer.value = false   
  }
  function confirmClick() {
    loadData('');
    drawer.value = false
  } 
  
  // =========== 2.主体列表 ===========
  interface listType {
    [x: string]: any,
  }
  let listData = ref<listType[]>([])
    // 参数封装方法 焊缝明细参数
   function axiosdata2(e:any){
      let FilterConditions: Array<{}> = []
      if(e){
        e.datalist.forEach((item:any)=>{
          if(item.Lbracket){
            FilterConditions.push({
                      "FilterField": item.name,   //字段名
                      "Compare": item.Compare,   //默认0  需要模糊查询就传6
                      "Value": item.value,   //参数值
                      "Relation":item.Relation||1,
                      'Lbracket':item.Lbracket,
                      "Expresstype": 0,
                  })
          }else if(item.Rbracket){
            FilterConditions.push({
                      "FilterField": item.name,   //字段名
                      "Compare": item.Compare,   //默认0  需要模糊查询就传6
                      "Value": item.value,   //参数值
                      "Relation":item.Relation||1,
                      'Rbracket':item.Rbracket,
                      "Expresstype": 0,
                  })
          }else{
            FilterConditions.push({
                      "FilterField": item.name,   //字段名
                      "Compare": item.Compare,   //默认0  需要模糊查询就传6
                      "Value": item.value,   //参数值
                      "Relation":item.Relation||1,
                      "Expresstype": 0,
                  })
          }
       
        })
      }
      // relation":0   //如果是最后一个就加上这个
      if(FilterConditions.length>0){
        FilterConditions.forEach((item:any,index)=>{
          if(FilterConditions.length-1==index){
            item.relation=0
          }
        })
      }
      let datas={
          "entityFilter": {
              "FilterConditions": FilterConditions,
              "SortConditions": [],
              "IsUsePagination": e?e.IsUsePagination:false,   //是否需要分页
              "Pagination": {
                  "PageIndex": e?e.pageNumber:0,
                  "PageSize": e?e.pageSize:0,
                  "PageCount": 0,
                  "TotalCount": 0
              }
          }
      }
      return datas
    }
  // 点击新增
  function DispatchWorkersListAdd() {
    window.sessionStorage.setItem('searchdata',JSON.stringify(search.value))
    router.push({name:'Partapplication_LJSLAdd201', state:{}})
  }
  // 点击卡片
  function goTask(obj:any){
    window.sessionStorage.setItem('searchdata',JSON.stringify(search.value))
    router.push({name:'Partapplication_LJSLdetail201', state:{params:JSON.stringify(obj)}})
  }
  </script>
  
  <style scoped>

  .headerview{
    width: 50%;
    display: flex;
    align-items: center;
    padding-top: 8px;
  }
  .pd-btm {
    padding-bottom: 10px;
  }
  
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
    content: '';
  }
  
  .load-text{
    padding: 50px 5px 100px 5px;
  }
  
  </style>