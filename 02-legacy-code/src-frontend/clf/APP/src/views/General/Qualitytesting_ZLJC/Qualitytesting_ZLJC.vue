<template>
  <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs">
        <div style="width: 100%;margin: auto;position: relative;">
          <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="待完成" name="first"></el-tab-pane>
            <el-tab-pane label="已完成" name="second"></el-tab-pane>
          </el-tabs>
        </div>
        <div class="el-tab-pane fx-col">
          <!-- 搜索 -->
          <el-row :gutter="5" align="middle" v-if="luciflag != '101'" justify="space-around" class="aside-search">
            <el-col>
              <div style="display: flex;flex-wrap: wrap;padding-bottom: 10px">
                <div class="headerview">
                  <el-input size="default" clearable style="width: 98%;" v-model="search.jobNumber"
                    @keyup.enter="loadData(1)" placeholder="工号">
                  </el-input>
                </div>
                <div class="headerview">
                  <el-input size="default" clearable style="width: 100%;" v-model="search.partDrawingNumber"
                    @keyup.enter="loadData(1)" placeholder="部件图号">
                  </el-input>
                </div>
                <div class="headerview">
                  <el-input size="default" clearable style="width: 98%;" v-model="search.assemblyBatchNo"
                    @keyup.enter="loadData(1)" placeholder="批次号">
                  </el-input>
                </div>
                <div class="headerview">
                  <el-select style="width: 100%;" v-model="search.qcTaskType" @change="loadData(1)" clearable
                    placeholder="质检类型">
                    <el-option label="专检" value="2"></el-option>
                    <el-option label="自检" value="3"></el-option>
                    <el-option label="首检" value="4"></el-option>
                    <el-option label="抽检" value="5"></el-option>
                    <el-option label="互检" value="6"></el-option>
                  </el-select>
                </div>
                <div class="headerview">
                  <el-select style="width: 98%;" ref="selectblur" @visible-change="momallocationidVisible"
                    v-model="search.qcFormTemplateId" filterable @change="loadData(1)" clearable placeholder="表单名称">
                    <el-option v-for="(item) in qcFormTemplateNamelist" :key="item.id" :label="item.name"
                      :value="item.id"></el-option>
                  </el-select>

                </div>
                <div class="headerview">
                  <el-input size="default" v-model="search.dispatchOrderId_componentDrawingNumber"
                    @keyup.enter="loadData(1)" placeholder="零件图号">
                    <template #append><el-icon @click="loadData(1)" style="color:#409eff ;">
                        <Search />
                      </el-icon></template>
                  </el-input>
                </div>
              </div>
            </el-col>
            <el-pagination :total="pagination.total" :pager-count="5" :current-page="pagination.pageNumber"
              :page-size="pagination.pageSize" @current-change="loadDataclick" layout="total, prev, pager, next ,slot"
              background small style="margin: 0 0 0 auto;"></el-pagination>
          </el-row>
          <ListCard :Data="listData" :field-conf="fieldConf" @click-card="goTask" :column="2">
          </ListCard>
            <!-- 报表展示 -->
            <el-drawer v-model="reportpopup" direction="btt" size="70vh" :close-on-click-modal="true" :with-header="false">
              <iframe :src="reporturl" style="width: 100%;height: 100%;" frameborder="0"></iframe>
            </el-drawer>
        </div>
      </div>
    </main>


  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import utils from '@/utils/utils'
import type { TabsPaneContext } from 'element-plus'
let activeName = ref('first')  //first
const router = useRouter();
const route = useRoute();
const handleClick = (tab: TabsPaneContext, event: Event) => {
  pagination.pageNumber = 1
  search.value.taskStatus = tab.index == '0'? 2 : 3
  loadData(1)
}
let reportpopup=ref(false); //报表查看弹窗
let luciflag = ref('')  //车间信息
let reporturl = ref('') //报表地址
onMounted(() => {
  document.title='质量检查'
  // 获取其他页面传过来的筛选条件
  let queryParams = {};
  queryParams = route.query;
  const params = queryParams as any; 
  if(route.query.momqctask){
    search.value.id = route.query.momqctask
    isreturn.value = params.isreturn || false  //是否返回
     waterpressure.value = params.waterpressure || false  //水压报工跳转过来的
    sessionStorage.setItem('luciflag', params.luciflag)
    loadData(1);
   get_qcFormTemplateName();return
  }else if (route.query.itemid) {
    luciflag.value = params.luciflag
    isreturn.value = params.isreturn || false  //是否返回
    waterpressure.value = params.waterpressure || false  //水压报工跳转过来的
    sessionStorage.setItem('luciflag', params.luciflag)
    search.value.id = params.itemid || ''  //热处理传过来的数据id
  } else if (params.gh) {
    sessionStorage.setItem('luciflag', params.luciflag)
    luciflag.value = params.luciflag
    search.value.jobNumber = params.gh  //工号
    search.value.id = params.itemid || ''  //热处理传过来的数据id
    search.value.qcFormTemplateId = params.formid || ''  //表单名称ID
    search.value.partDrawingNumber = params.bjth || ''  //部件图号
    search.value.dispatchOrderId_componentDrawingNumber = params.gpth || ''  //零件图号
    isreturn.value = params.isreturn || false  //是否返回
    search.value.assemblyBatchNo = params.mombatchno ? decodeURIComponent(params.mombatchno) : ''
    waterpressure.value = params.waterpressure || false  //水压报工跳转过来的
    checkedassemblyBatchNoList.value = params.checkedassemblyBatchNoList ? JSON.parse(params.checkedassemblyBatchNoList) : []
  } else {
    sessionStorage.removeItem('luciflag')
  }
  // 获取缓存的筛选条件
  let [searchdaata] = [sessionStorage.getItem('searchdaata')]
   if(searchdaata){
      Object.assign(search.value, JSON.parse(searchdaata))
      activeName.value=search.value.taskStatus==2?'first':'second'
   }
  loadData(1)
  get_qcFormTemplateName()
  sessionStorage.removeItem('searchdaata')
})


// =========== 1.头部搜索 ===========
let loading = ref(false);
let isreturn = ref(false) //是否跳转回去
let waterpressure = ref(false) //水压报工
let pagination = reactive<{ [x: string]: any }>({
  total: 0,//总数
  pageNumber: 1,//页数
  pageSize: 20,
})
const selectblur = ref()
// 查询
let search = ref<any>({
  id: '',  //热处理传过来的id
  assemblyBatchNo: '',  //批次号
  jobNumber: '',  //工号
  partDrawingNumber: '',  //部件图号
  dispatchOrderId_componentDrawingNumber: '',   //零件图号
  taskStatus: "2", //状态 任务状态(任务状态-0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完
  qcTaskType: "",
  qcFormTemplateId: '',// 表单名称ID
})

// 加载数据
async function loadData(e: any) {
  if (e == 1) { pagination.pageNumber = 1 }
  let data: any = {
    datalist: [],
    IsUsePagination: true,
    pageNumber: pagination.pageNumber,
    pageSize: pagination.pageSize
  }
  for (let i in search.value) {
    if (search.value[i]) {
      data.datalist.push({
        'name': i,
        'value': search.value[i],
        'Compare': i == 'jobNumber' || i == 'partDrawingNumber' || i == 'assemblyBatchNo' || i == 'dispatchOrderId_componentDrawingNumber' ? 7 : 0,
      })
    }
  }
  if (search.value.taskStatus == 3) {
    data.datalist.forEach((item: any, index: any) => {
      if (item.name == "taskStatus") {
        data.datalist.splice(index, 1)
        // item.Relation=2
        // item.Lbracket='('
      }
    })
    data.datalist.push({
      name: 'taskStatus',
      Relation:2,
      value: 3,
      Compare: 0,
      Lbracket: "("
    })
    data.datalist.push({
      name: 'taskStatus',
      value: 4,
      Compare: 0,
      Rbracket: ")"
    })
  }
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter', utils.axiosdata(data))
  if (res.returnValue.result.length > 0) {
    res.returnValue.result.forEach((item: any) => {
      item.dispatchOrderId_componentDrawingName = item.dispatchOrderId.dispatchOrderId_componentDrawingName;
      item.dispatchOrderId_batchNo = item.dispatchOrderId.dispatchOrderId_batchNo;
      item.dispatchOrderId_componentDrawingNumber = item.dispatchOrderId.dispatchOrderId_componentDrawingNumber;
      item.samplingProportion = item.samplingProportion + '%'
      item.glgx = item.dispatchOrderId.dispatchOrderId_processName + '/' + item.dispatchOrderId.dispatchOrderId_processSerialNumber + '/' + item.dispatchOrderId.dispatchOrderId_processNo
    });

    listData.value = res.returnValue.result;
    pagination.total = res.returnValue.pagination.totalCount
 
  } else {
     pagination.total = 0
    listData.value = []
    // WHW  51S216MX 39# 正面
     //  这四个值都有的时候 接口没有返回值就跳转   batchno批次号 jobnumber工号 drawing 部件图号 formid 表单名称ID
    let item=search.value
    if(item.jobNumber&&item.partDrawingNumber&&item.assemblyBatchNo&&item.qcFormTemplateId){
      reportpopup.value=true
       let datas = '&jobnumber=' + item.jobNumber + '&drawing=' + item.partDrawingNumber + '&batchno=' +encodeURIComponent(item.assemblyBatchNo)  + '&formid=' + item.qcFormTemplateId
      reporturl.value='http://10.81.132.31:8080/webroot/decision/view/report?viewlet=102%252F%25E8%25B4%25A8%25E9%2587%258F%25E8%25A1%25A8%25E5%258D%2595%25E6%259F%25A5%25E8%25AF%25A2.cpt&ref_t=design&ref_c=f69ec782-9469-46f0-a86d-a6b45f86150a' + datas
      //  window.open('http://10.81.132.31:8080/webroot/decision/view/report?viewlet=102%252F%25E8%25B4%25A8%25E9%2587%258F%25E8%25A1%25A8%25E5%258D%2595%25E6%259F%25A5%25E8%25AF%25A2.cpt&ref_t=design&ref_c=f69ec782-9469-46f0-a86d-a6b45f86150a' + datas)
    }
   
  }
}
// 查询表单名称数据
async function get_qcFormTemplateName() {
  let data: any = {
    datalist: [{ name: 'hasDisplay', value: 0 }],
    IsUsePagination: false,
  }
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter', utils.axiosdata(data),false)
  if (res.returnValue.result.length > 0) {
    let arrList:any[] = []
    res.returnValue.result.forEach((item:any) => {
      if (item.performType != '6') {
        arrList.push(item)
      }
    })
    qcFormTemplateNamelist.value = arrList
  } else {
    qcFormTemplateNamelist.value = []
  }
}

function loadDataclick(e: any) {
  pagination.pageNumber = e
  loadData('')
}
// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let checkedassemblyBatchNoList = ref<listType[]>([])  //传过来的批量报工数据
let listData = ref<listType[]>([])
// 表单名称下拉选择数据
let qcFormTemplateNamelist = ref<listType[]>([])
// 卡片字段
let fieldConf = [{
  label: '工作号:',
  prop: 'jobNumber'
}, {
  label: '批次号:',
  prop: 'assemblyBatchNo'
}, {
  label: '部件图号:',
  prop: 'partDrawingNumber'
}, {
  label: '零件图号:',
  prop: 'dispatchOrderId_componentDrawingNumber'
}, {
  label: '质检点位:',
  span: '2',
  prop: 'qcPointTypeName'
},
{
  label: '表单名称:',
  span: '2',
  prop: 'qcFormTemplateName'
},
// , {
//       label: '是否检验:',
//       prop: 'momInventoryState',
//       format: (val: string) => {
//           if (val == '0') {
//               return '未盘点'
//           } else if (val == '1') {
//               return '盘点中'
//           } else if (val == '2') {
//               return '已完成'
//           } else if (val == '3') {
//               return '提交待审核'
//           }
//       }
//   }
{
  label: '关联工序:',
  prop: 'glgx'
}]

// 解决手机端下拉框搜索闪退的问题
function momallocationidVisible(data: any) {
  if (!data) {
    selectblur.value.blur();
  }
}
// 点击卡片
function goTask(obj: any) {
  window.sessionStorage.setItem('searchdaata', JSON.stringify(search.value))
  obj.isreturn = isreturn.value   // 油包跳转过来的 是否跳转回去
  obj.waterpressure = waterpressure.value  //水压跳转过来的 是否跳转回去
  obj.checkedassemblyBatchNoList = checkedassemblyBatchNoList.value

  router.push({ name: 'Qualitytesting_ZLJCdetail', state: { params: JSON.stringify(obj) } })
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
  content: '';
}

.load-text {
  padding: 50px 5px 100px 5px;
}
</style>