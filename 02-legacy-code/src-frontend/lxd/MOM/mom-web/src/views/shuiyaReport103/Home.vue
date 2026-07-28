<template>
  <div class="web-body-bg fx-col" style="height: 100%;">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #year_slot>
          <el-date-picker v-model="formData.momstarttime" placeholder="年度" type="year"></el-date-picker>
        </template>
        <template #month_slot>
          <el-select v-model="formData.momendtime" placeholder="月份" multiple collapse-tags
              collapse-tags-tooltip clearable>
            <el-option v-for="item in dateMoth" :label="item.label" :value="item.value"></el-option>
          </el-select>
        </template>
        <template #issued_slot>
          <el-select v-model="formData.issued" placeholder="状态选择" @change="submitForm">
              <el-option label="全部" value=""></el-option>
              <el-option label="全部下发" value="1"></el-option>
              <el-option label="部分下发" value="2"></el-option>
              <el-option label="未下发" value="0"></el-option>
          </el-select>
        </template>
      </VForm>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <div class="fx-col" style="height: 100% ;overflow: hidden;">
        <div class="col-table-item fx-col" v-drag="'bottom'">
          <!-- 主表 -->
          <div class="table-header fx-b-c">
            <div class="fx" style="align-items: baseline;">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>计划列表</h4>
            </div>
            <div class="fx fx-group">
              <el-button type="primary" @click="backPlan" :disabled="mainSelection.length === 0">撤回</el-button>
            </div>
          </div>
          <!-- 表格主体 -->
          <VTable isType="radio" :columns="(Columns as any)" :table-data="tableData" :small="true" @selection-change="mainSelect"
            :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData" :row-click="loadDataL">
            <!-- 使用下划线间隔命名slot方便搜索 -->
             <template #status_slot="{ row }">
               <el-tag type="success" v-if="row.issued == '1'" effect="dark" >全部下发</el-tag>
               <el-tag type="" v-if="row.issued == '2'" effect="dark">部分下发</el-tag>
               <el-tag type="info" v-if="row.issued == '0'">未下发</el-tag>
             </template>
          </VTable>
        </div>
        <div class="col-table-item fx-col fx-fill">
          <!-- 子表 -->
          <div class="table-header fx-b-c child-table">
            <div class="fx" style="align-items: baseline;">
              <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
              <h4>管屏明细</h4>
            </div>
            <div class="fx fx-group">
              <el-button style="color: #fff;" :color="__primary" @click="sendData" :disabled="sendAble">发运</el-button>
              <el-button style="color: #fff;" :color="__primary" @click="openEdit" :disabled="btnAble">计划下发</el-button>
            </div>
          </div>
          <el-row style="height: 90%;overflow-y: hidden;">
            <!-- 左 -->
            <el-col :span="13" class="fx" style="height: 100%;overflow-y: auto;">
              <VTable isType="checkbox" :columns="(ColumnsL as any)" :table-data="lShowData" :row-click="loadDataR"
                @selection-change="selectChange" style="width: 100%;">
                <!-- 使用下划线间隔命名slot方便搜索 -->
                <template #material_head="{ col }">
                  <el-dropdown trigger="click" @command="(val: string) => { lStatus = val }" style="line-height: 23px;">
                    <span>
                      {{ col.label }}
                      <el-icon class="el-icon--right">
                        <CaretBottom />
                      </el-icon>
                    </span>
                    <template #dropdown>
                      <el-dropdown-menu>
                        <el-dropdown-item :command="''">全部</el-dropdown-item>
                        <el-dropdown-item command="1" :class="{ 'dropdown-active': lStatus === '1' }"
                          style="justify-content: center;">已派发</el-dropdown-item>
                        <el-dropdown-item command="0" :class="{ 'dropdown-active': lStatus === '0' }"
                          style="justify-content: center;">未派发</el-dropdown-item>
                      </el-dropdown-menu>
                    </template>
                  </el-dropdown>
                </template>
                <template #status_slot="{ row }">
                  <el-tag type="success" v-if="row.ybsystatus == '1'" effect="dark">已派发</el-tag>
                  <el-tag type="info" v-if="row.ybsystatus == '0'">未派发</el-tag>
                </template>
              </VTable>
            </el-col>
            <!-- 右 -->
            <el-col :span="11" class="fx" style="height: 100%;overflow-y: auto;">
              <VTable :columns="(ColumnsR as any)" :table-data="rTableData">
                <template #status_slot="{ row }">
                  <el-tag type="success" v-if="row.planstatus == '2'" effect="dark">已完成</el-tag>
                  <el-tag type="info" v-if="row.planstatus == '0'">未完成</el-tag>
                </template>
              </VTable>
            </el-col>
          </el-row>
        </div>
      </div>

    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit @submit="laodTongQiuData1" ref="EDIT"></Edit>
      <TongQiuEdit @submit="submitForm" ref="TONGQIUEDIT"></TongQiuEdit>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, computed } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $get, $post } from "@/utils/request";
import { getTheme } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import Edit from "./component/Edit.vue";
import TongQiuEdit from "../TongQiu103/component/Edit.vue"
import { ElMessage, ElMessageBox } from "element-plus";

/* 1.特殊属性 */
// 筛选表单字段
const fieldConf = [{
  prop: "jobnumber",
  label: "工号"
}, {
  prop: "partsdrawingnumber",
  label: "部件图号"
}, {
  prop: "momstarttime",
  label: "计划年度",
  slot: "year_slot"
}, {
  prop: "momendtime",
  label: "计划月度",
  slot: "month_slot"
}, {
  prop: "issued",
  label: "下发状态",
  slot: "issued_slot"
},]

const dateMoth = [
  { label: "一月", value: 1 },
  { label: "二月", value: 2 },
  { label: "三月", value: 3 },
  { label: "四月", value: 4 },
  { label: "五月", value: 5 },
  { label: "六月", value: 6 },
  { label: "七月", value: 7 },
  { label: "八月", value: 8 },
  { label: "九月", value: 9 },
  { label: "十月", value: 10 },
  { label: "十一月", value: 11 },
  { label: "十二月", value: 12 },
]

const EDIT = ref();
const TONGQIUEDIT = ref();
// 表格字段配置
const Columns = [
  {
    label: "项目名称",
    prop: "projectname",
  }, {
    label: "工号",
    prop: "jobnumber",
  }, {
    label: "部件图号",
    prop: "partno",
  }, {
    label: "部件名称",
    prop: "partname",
  }, {
    label: "项目时间",
    prop: "projecttime",
    format: (row: any) => typeof row.projecttime === 'string' ? row.projecttime.substring(0, 10) : ""
  }, {
    label: "落料单导入",
    prop: "blankingimport",
    sort: true,
    format: (row: any) => row.blankingimport === '1' ? '是' : "否"
  }, {
    label: "开始日期",
    prop: "momstarttime",
  }, {
    label: "结束日期",
    prop: "momendtime",
  }, {
    label: "下发状态",
    prop: "issued",
    slot: "status_slot",
  }, {
    label: "下发数量",
    prop: "distributionqty",
  }, {
    label: "未下发数量",
    prop: "undistributionqty",
  }, {
    label: "计划数量",
    prop: "mominventoryquantity",
  }, {
    label: "完成数量",
    prop: "momcompletedquantity",
  }, {
    label: "待完成数量",
    prop: "momuncompletedquantity",
  },
]

// 按钮禁用
let btnAble = computed(() => {
  return selection.value.length === 0 || selection.value.some((row: any) => (row.ybsystatus == '1' || row.isShipped === '1'))
}
)
// 是否能点击发运
const sendAble = computed(() => {
  return selection.value.length === 0 || selection.value.some((row: any) => row.isShipped === '1')
})
// 表格字段配置(左)
const ColumnsL = [
  {
    label: "零件图号",
    prop: "componentno",
  }, {
    label: "批次号",
    prop: "batchno",
    width: 80,
  }, {
    label: "零件名称",
    prop: "componentname",
  }, {
    label: "可下发数量",
    prop: "mominventoryquantity",
    width: 100,
  },{
    label: "发运状态",
    prop: "isShipped",
    slot: "isShipped",
    type: "status",
    width: 100,
    status: [
      { text: "未发运", value: "0" , type: "info"},
      { text: "已发运", value: "1" , type: "success"},
    ]
  }, {
    label: "派发状态",
    prop: "ybsystatus",
    slot: "status_slot",
    header: "material_head",
  },

]
// 表格字段配置(右)
const ColumnsR = [
  {
    label: "工序",
    prop: "processname",
    width: 125,
  }, {
    label: "是否同步",
    prop: "isSync",
    width: 100,
    format: (row: any) => row.isSync == 0 ? '否' : '是'
  }, {
    label: "头数",
    prop: "headcount",
    width: 80,
  }, {
    label: "完成数",
    prop: "momheadcompletedquantity",
    width: 100,
  }, {
    label: "计划完成时间",
    prop: "momendtime",
    width: 125,
  }, {
    label: "状态",
    prop: "planstatus",
    slot: "status_slot",
  },
]
/* 2.变量声明 */


// 表单值
let formData = reactive<any>({
  jobnumber: '',
  issued:"",
  partsdrawingnumber: '',
  tiemRange: [null, null],
  momstarttime: new Date(),
  momendtime: [],
})

let tableData = ref([])//表格
let clickRow: any = ref(null);//点击行
let lTableData = ref([])//左子表格
let rTableData = ref([])//右子表格
let lStatus = ref('');
const lShowData = computed(() => {
  if (lStatus.value === '') {
    return lTableData.value
  } else {
    return lTableData.value.filter((item: any) => {
      return item.ybsystatus == lStatus.value;
    })
  }
})
// 表格选择
let selection: any = ref([]);
const mainSelection = ref<any[]>([]);

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})

/* 3.事件函数 */

//加载数据
async function loadData() {
  let query = {
    momtype: 1,//类型
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
    jobnumber: formData.jobnumber,
    partno: formData.partsdrawingnumber,
    issued: formData.issued,
    momstarttime: formData.momstarttime?formData.momstarttime.getFullYear():"",
    momendtime: formData.momendtime?formData.momendtime.map((item: number) => item < 10 ? `0${Number(item)}` : item).join(","):"",
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/teamPlan/getPlanListData103', query)
  tableData.value = res.data;
  lTableData.value = [];
  rTableData.value = [];
  lStatus.value = '';
  isPagination.value.total = res.countPage;
}

// 发运
function sendData() { 
  $get("/api/dgmompt/dgmomgl/v1.0/thirdPartyMomApi/tubePanelNodeCompletion", {
    componentOrderIds: selection.value.map((item: any) => item.id).join(","),
    type: "0"
  }).then(res => {
    ElMessage.success("发运成功");
    loadData();
  })
}

// 加载子表数据（左）
async function loadDataL(row: any) {
  clickRow.value = row;
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/teamPlan/getTubePanelsDetailData/${row.id}`, {})
  lTableData.value = res.data;
  lTableData.value.forEach((item: any) => {
    item.mompartorderid = row.id;
    item.blankingimport = row.blankingimport;
    item.partno = row.partno;
    item.jobnumber = row.jobnumber;
  });
  rTableData.value = [];
}
// 加载子表数据（右）
async function loadDataR(row: any) {
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/teamPlan/getTubePanelsProcessData/${row.id}/${row.batchno}`, {})
  rTableData.value = res.data;
}
/* 4.功能按钮函数 */

async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 打开编辑
function openEdit() {
  if (clickRow.value.blankingimport != 1) {
    ElMessageBox.confirm('当前订单没导入落料单，是否继续下发？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      EDIT.value.init(selection.value);
    }).catch(() => { })
  }else{
    EDIT.value.init(selection.value);
  }
}

// 加载通球数据
function laodTongQiuData1(data:any) { 
  TONGQIUEDIT.value.initAfter(data);
}
// 选择结果
function selectChange(arr: Array<any>) {
  selection.value = arr;
}

// 主表选择
function mainSelect(arr: any[]) { 
  mainSelection.value = arr;
}

// 撤回计划
function backPlan() { 
  $post('/api/dgmompt/dgmomgl/v1.0/teamPlan/revokePlan',
    mainSelection.value.map((item: any) => item.id)
  ).then(() => { 
    ElMessage.success('撤回成功');
    loadData();
  })
}
/* 5.默认执行函数 */

onMounted(() => {
  formData.momendtime = [new Date().getMonth() + 1];
  loadData();
})
</script>

<style scoped>
.header-search {
  box-shadow: var(--el-box-shadow-light);
}

.child-table {
  padding-top: 10px;
  padding-bottom: 10px;
}

.col-table-item {
  height: 50%;
  position: relative;
}
</style>
