<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden">
      <div class="fill-tabs">
        <div style="width: 100%; margin: auto; position: relative">
          <el-tabs
            v-model="activeName"
            class="demo-tabs"
            @tab-click="handleClick"
          >
            <el-tab-pane label="待完成" name="first"></el-tab-pane>
            <el-tab-pane label="已完成" name="second"></el-tab-pane>
          </el-tabs>
        </div>
        <div class="el-tab-pane fx-col">
          <!-- 搜索 -->
          <el-row
            :gutter="5"
            align="middle"
            justify="space-around"
            class="aside-search"
          >
            <el-col>
              <div style="display: flex; flex-wrap: wrap; padding-bottom: 10px">
                <div class="headerview" style="width: 49%">
                  <el-input
                    size="default"
                    clearable
                    style="width: 100%"
                    v-model="search.jobNumber"
                    @keyup.enter="loadData(1)"
                    placeholder="工号"
                  >
                  </el-input>
                </div>
                <div class="headerview" style="width: 49%; margin-left: 1%">
                  <el-input
                    size="default"
                    clearable
                    style="width: 100%"
                    v-model="search.partDrawingNumber"
                    @keyup.enter="loadData(1)"
                    placeholder="部件图号"
                  >
                   <!-- <template #append
                    ><el-icon @click="loadData(1)" style="color: #409eff">
                      <Search /> </el-icon
                  ></template> -->
                  </el-input>
                </div>
                 <div class="headerview" style="width: 99%">
                      <el-input size="default" v-model="search.pDrawingNumber" style="width: 100%" @keyup.enter="loadData(1)" placeholder="零件图号">
                                                <template #append><el-icon @click="loadData(1)" style="color:#409eff ;">
                                                        <Search />
                                                    </el-icon></template>
                                            </el-input>
                 </div>
                <!-- <el-input
                  size="default"
                  clearable
                  style="width: 100%; margin-top: 10px"
                  v-model="search.packageNo"
                  @keyup.enter="loadData(1)"
                  placeholder="水压批次号"
                >
                  <template #append
                    ><el-icon @click="loadData(1)" style="color: #409eff">
                      <Search /> </el-icon
                  ></template>
                </el-input> -->
                <!-- <div class="headerview" style="width: 100%;">
                  <div style="width: 22%;text-align: left;">表单名称:</div>
                  <el-select style="width: 98%;" ref="selectblur" v-model="search.qcFormTemplateId"  @change="loadData(1)" clearable  placeholder="表单名称"  >
                    <el-option v-for="(item,index) in qcFormTemplateNamelist" :key="item.id" :label="item.name" :value="item.id" ></el-option>
                   </el-select>
                </div> -->
              </div>
            </el-col>
            <el-pagination
              :total="pagination.total"
              :current-page="pagination.pageNumber"
              :page-size="pagination.pageSize"
              @current-change="loadDataclick"
              :pager-count="5" 
              layout="total, prev, pager, next ,slot"
              background
              size="small"
              style="margin: 0 0 0 auto"
            ></el-pagination>
          </el-row>
          <ListCard
            :Data="listData"
            :field-conf="fieldConf"
            @click-card="goTask"
            :column="2"
          >
            <template #default="{ row }">
              <!-- <button
                class="btn bgcolor"
                style="margin-bottom: 10px; margin-right: 10px"
                @click.stop="item_change(row, 1)"
              >
                集箱查询
              </button> -->
              <button
                class="btn bgcolor"
                v-if="row.taskStatus == 4"
                style="margin-bottom: 10px"
                @click.stop="item_change(row,2)"
              >
                撤回
              </button>
            </template>
          </ListCard>
        </div>
      </div>
    </main>

    <!-- 集箱查询 -->
    <el-drawer
      v-model="drawer"
      :close-on-click-modal="true"
      title="集箱查询"
      :with-header="false"
      direction="btt"
      size="85%"
    >
      <template #default>
        <div style="height: 100%; overflow: auto">
          <ListCard :Data="headerList" :field-conf="headerConf" :column="2">
          </ListCard>
        </div>
      </template>
    </el-drawer>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post, $put, $get } from "@/utils/request";
import utils from "@/utils/utils";
import { ElMessage, ElMessageBox, type TabsPaneContext } from "element-plus";
const router = useRouter();
const route = useRoute();
let activeName = ref("first"); //first
const handleClick = (tab: TabsPaneContext, event: Event) => {
  pagination.pageNumber = 1;
  search.value.taskStatus = tab.index == '0' ? 3 : 4;
  window.sessionStorage.setItem("taskStatus", tab.index+'');
  loadData(1);
};
onMounted(() => {
  document.title = "103水压审批";
  // 获取其他页面传过来的筛选条件
  let queryParams = {};
  queryParams = route.query;
  const params = queryParams as any; 
  if (params.gh) {
    search.value.jobNumber = params.gh; //工号
    search.value.qcFormTemplateId = params.formid; //表单名称ID
    search.value.partDrawingNumber = params.bjth; //部件图号
    search.value.dispatchOrderId_componentDrawingNumber = params.gpth; //零件图号
    isreturn.value = params.isreturn || false; //是否返回
    search.value.assemblyBatchNo = params.mombatchno
      ? decodeURIComponent(params.mombatchno)
      : "";
    waterpressure.value = params.waterpressure || false; //水压报工跳转过来的
    checkedassemblyBatchNoList.value = params.checkedassemblyBatchNoList
      ? JSON.parse(params.checkedassemblyBatchNoList)
      : [];
  }
  // 获取缓存的筛选条件
    let [searchdaata] = [sessionStorage.getItem('searchdaata')]
     if(searchdaata){
        Object.assign(search.value, JSON.parse(searchdaata))
        activeName.value=search.value.taskStatus==3?'first':'second'
     }
  get_qcFormTemplateName();
  sessionStorage.removeItem("searchdaata");
});

// =========== 1.头部搜索 ===========
let loading = ref(false);
let isreturn = ref(false); //是否跳转回去
let waterpressure = ref(false); //水压报工
let pagination = reactive<{ [x: string]: any }>({
  total: 0, //总数
  pageNumber: 1, //页数
  pageSize: 10,
});
let drawer = ref(false)
let headerConf = [
  {
    label: "工号:",
    prop: "jobNumber",
  },
  {
    label: "部件图号:",
    prop: "partsDrawingNumber",
  },
  {
    label: "零件图号:",
    prop: "componentDrawingNumber",
  },
  {
    label: "流程号:",
    prop: "seqNo",
  },
];
let headerList = ref<listType[]>([]); //集箱查询数据
const selectblur = ref();
// 查询
let search = ref<any>({
  // packageNo: "", //批次号
  jobNumber: "", //工号
  partDrawingNumber: "", //部件图号
  pDrawingNumber: "", //零件图号
  taskStatus: "3", //状态 任务状态(任务状态-0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完
  qcTaskType: "",
  qcFormTemplateId: "", // 表单名称ID
});
async function normalqctaskpage_frm(id: any) {
  let datas = {
    dataChange: [
      {
        ChangeType: "Modify",
        ChangeInfo: {
          DataId: id,
          taskStatus: "3",
        },
      },
    ],
  };
  let res = await $put("/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm", datas);
  if (res.innerDataChange.length > 0) {
    ElMessage.success("撤回成功！");
    setTimeout(() => {
      loadData(1);
    }, 400);
  }
}
// 查询集箱数据
async function get_headerList(row: any) {
   headerList.value=[]
  let res = await $get("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/components/0/"+row.packageNo);
  if (res&&res.length > 0) {
        res.forEach((item:any)=>{
          item.seqno=item.seqNo.split('#')
        })
        res.sort((a:any,b:any)=>{
          return a.seqno[0]-b.seqno[0]
        })
    headerList.value=res
  }
}
// 撤回事件
function item_change(row: any,type:any) {
  if(type==1){
     drawer.value = true;
      setTimeout(() => {
        get_headerList(row)
      }, 100);
  }else{
    ElMessageBox.confirm("确定要撤回吗？", "温馨提示", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning",
  })
    .then(() => {
      normalqctaskpage_frm(row.id);
    })
    .catch(() => {});
  }
  
}

 // 加载数据
  async function loadData(e:any) {
    if(e==1){pagination.pageNumber=1}
    let data: any ={
        datalist:[],
        IsUsePagination:true,
        pageNumber:pagination.pageNumber,
        pageSize:pagination.pageSize
      }
      for (let i in search.value) { 
          if(search.value[i]){
            data.datalist.push({
            'name':i,
            'value':search.value[i],
            'Compare':i=='dispatchOrderId_batchNo'||i=='jobNumber'||i=='partDrawingNumber'||i=='pDrawingNumber'?6:0,
          })
          }
      }
    let res =await $post('/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter', utils.axiosdata(data))
    // selectblur.value.blur()
      if(res.returnValue.result.length>0){
        res.returnValue.result.forEach((item:any) => {
          item.processName =item.dispatchOrderId.dispatchOrderId_componentDrawingName;
          item.dispatchOrderId_componentDrawingName =item.pDrawingName;
          item.assemblyBatchNo =item.dispatchOrderId.dispatchOrderId_batchNo;
          item.dispatchOrderId_componentDrawingNumber =item.pDrawingNumber;
          item.samplingProportion=item.samplingProportion+'%'
          if(item.dispatchOrderId.dispatchOrderId_processName){
            item.glgx=item.dispatchOrderId.dispatchOrderId_processName+'/'+item.dispatchOrderId.dispatchOrderId_processSerialNumber+'/'+item.dispatchOrderId.dispatchOrderId_processNo
          }else{
            item.glgx=''
          }
          
        });
        listData.value = res.returnValue.result;
        pagination.total=res.returnValue.pagination.totalCount
      }else{
        pagination.total=0
        listData.value =[]
      }
  }

// 查询表单名称数据
async function get_qcFormTemplateName() {
  let data: any = {
    datalist: [],
    IsUsePagination: false,
  };
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter",
    utils.axiosdata(data)
  );
  if (res.returnValue.result.length > 0) {
    let arrlist=res.returnValue.result.filter((item:any)=>item.name=='103分厂管子水压和通球记录')
    qcFormTemplateNamelist.value = arrlist;
    search.value.qcFormTemplateId =arrlist.length>0?arrlist[0].id:'';
    loadData(1);
  } else {
    qcFormTemplateNamelist.value = [];
  }
}

function loadDataclick(e: any) {
  pagination.pageNumber = e;
  loadData("");
}

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any;
}
let checkedassemblyBatchNoList = ref<listType[]>([]); //传过来的批量报工数据
let listData = ref<listType[]>([]);
// 表单名称下拉选择数据
let qcFormTemplateNamelist = ref<listType[]>([]);
// 卡片字段
let fieldConf = [
  {
    label: "工作号:",
    prop: "jobNumber",
  },
  {
    label: "批次号:",
    prop: "assemblyBatchNo",
  },
  {
    label: "部件图号:",
    prop: "partDrawingNumber",
  },
  {
    label: "零件图号:",
    prop: "dispatchOrderId_componentDrawingNumber",
  },
  {
    label: "质检点位:",
    prop: "qcPointTypeName",
  },
  {
    label: "水压批次号:",
    prop: "packageNo",
  },
  // {
  //   label:'热处理典卡:',
  //   span:'2',
  //   prop:'htPointCard'
  // },
  {
    label: "工序名称:",
    span: "2",
    prop: "processName",
  },
  {
    label: "表单名称:",
    span: "2",
    prop: "qcFormTemplateName",
  },
];


// 点击卡片
function goTask(obj: any) {
  window.sessionStorage.setItem('searchdaata', JSON.stringify(search.value))
  obj.isreturn = isreturn.value; // 油包跳转过来的 是否跳转回去
  obj.waterpressure = waterpressure.value; //水压跳转过来的 是否跳转回去
  obj.checkedassemblyBatchNoList = checkedassemblyBatchNoList.value;
  router.push({
    name: "Water_pressure_detail103",
    state: { params: JSON.stringify(obj) },
  });
}
</script>

<style scoped>
.Testingtype {
  position: absolute;
  right: 0;
  top: 10px;
  z-index: 3;
}
.headerview {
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
  content: "";
}

.load-text {
  padding: 50px 5px 100px 5px;
}
</style>
