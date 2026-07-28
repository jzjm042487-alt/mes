<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <!-- 状态 -->
        <template #status_slot>
          <el-select v-model="formData.status" placeholder="状态" @change="loadData">
            <el-option label="全部" value=""></el-option>
            <el-option label="未开始" value="0"></el-option>
            <el-option label="生产中" value="1"></el-option>
            <el-option label="已完成" value="2"></el-option>
          </el-select>
        </template>
        <!-- 下发集控状态 -->
        <template #jk_slot>
          <el-select v-model="formData.momissued" placeholder="下发状态" @change="loadData" disabled>
            <el-option label="全部" value=""></el-option>
            <el-option label="是" value="1"></el-option>
            <el-option label="否" value="0"></el-option>
          </el-select>
        </template>
        <!-- 日期选择 -->
        <template #time_range>
          <el-date-picker v-model="formData.TimeRanges" type="daterange" unlink-panels range-separator="到"
            start-placeholder="开始日期" end-placeholder="结束日期" :shortcuts="shortcuts" />
        </template>
      </VForm>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>接长计划</h4>
        </div>
        <div class="fx fx-group">
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable isType="default" :columns="(Columns as any)" :table-data="tableData" :small="true"
        :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData"
        @selection-change="selectChange">
        <!-- 状态 -->
        <template #status_slot="{ row }">
          <el-tag type="" v-if="row.status == 1" effect="dark">生产中</el-tag>
          <el-tag type="success" v-else-if="row.status == 2" effect="dark">已完成</el-tag>
          <el-tag type="info" v-else effect="dark">未开始</el-tag>
        </template>
        <!-- 操作 -->
        <template #action_slot="{ row }">
            <el-button @click.stop="handleReport(row)" type="primary" size="small" v-if="row.sReportAble">补报</el-button>
          <el-button @click.stop="lookProduct(row)" type="primary" size="small">查看在制品</el-button>
        </template>
      </VTable>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <Product ref="PRODUCT"></Product>
      <Report ref="REPORT"></Report>

      <el-dialog v-model="jsonVisible" title="参数详情" center width="70%">
        <div style="height: 50vh;overflow: auto;">
          <JsonViewer :value="jsonData" :expand-depth=5 copyable sort></JsonViewer>
        </div>
      </el-dialog>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { parseTime } from "@/utils/tool";
import Product from "./component/Product.vue";
import Report from "./component/Report.vue";
import JsonViewer from 'vue-json-viewer';

/* 1.特殊属性 */
const PRODUCT = ref();
const REPORT = ref();

// 筛选表单字段
const fieldConf = [
  {
    prop: "groups",
    label: "班组"
  }, {
    prop: "productionline",
    label: "设备"
  }, {
    prop: "jobnumber",
    label: "工号"
  }, {
    prop: "partdrawingnumber",
    label: "部件图号"
  }, {
    prop: "componentdrawingno",
    label: "零件图号"
  }, {
    prop: "status",
    slot: 'status_slot',
    label: "状态",
  }, {
    prop: "TimeRanges",
    slot: 'time_range',
    label: "计划日期",
    span: 6,
  }, {
    prop: "momissued",
    slot: 'jk_slot',
    label: "下发集控",
  }, {
    prop: "jid",
    label: "接长计划id",
  },]
// 表格字段配置
const Columns = [{
  label: "状态",
  prop: "status",
  sort: true,
  slot: 'status_slot',
  width: 100,
}, {
  label: "工号",
  prop: "jobnumber",
}, {
  label: "部件图号",
  prop: "partdrawingnumber",
}, {
  label: "零件图号",
  prop: "componentdrawingno",
}, {
  label: "计划数量",
  prop: "planquantity",
  width: 100,
}, {
  label: "完成数量",
  prop: "completequantity",
  width: 100,
}, {
  label: "待完成数量",
  prop: "uncompletequantity",
  width: 100,
}, {
  label: "产线",
  prop: "productionline",
  sort: true,
}, {
  label: "接长计划id",
  prop: "jid",
  width: 300,
}, {
  label: "操作",
  prop: "groups",
  slot: "action_slot",
  fixed: "right",
  width: 340,
},
]
// 时间快捷选项
const shortcuts = [
  {
    text: '最近一周',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
      return [start, end]
    },
  },
  {
    text: '最近一月',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
      return [start, end]
    },
  },
  {
    text: '最近三周',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 90)
      return [start, end]
    },
  },
]

/* 2.变量声明 */

// 表单值
let formData = reactive({
  groups: '',//班组
  productionline: '',//设备/产线
  jobnumber: '',//工号
  partsdrawingnumber: '',//部件图号
  componentdrawingno: '',//零件图号
  status: '',//状态
  momissued: '1',//下发集控
  jid: '',//接长计划id
  TimeRanges: [null, null],//开始-结束日期
})
let tableData = ref([]);//表格
let selection = ref<any[]>([]);
// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})

const jsonVisible = ref(false);
const jsonData = ref('');
/* 3.事件函数 */

//加载数据
async function loadData() {
  let query: any = {};
  Object.assign(query, formData);
  if (formData.TimeRanges === null) {
    formData.TimeRanges = [null, null]
  }
  query.momplanstarttime = parseTime(formData.TimeRanges[0]);
  query.momplanendtime = parseTime(formData.TimeRanges[1]);
  query.currentPage = isPagination.value.pageNumber;
  query.pageSize = isPagination.value.pageSize;

  let res = await $post('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/selectExtensionData103', query);
  if (res.status == 200) {
    tableData.value = res.data;
    tableData.value.forEach((item: any) => { 
      const { momfactoryshortname, momissued } = item;
      item.sReportAble = (momfactoryshortname && momfactoryshortname.includes('102') && momissued === '1')
    })
    isPagination.value.total = res.countPage || 0;
  }
}

/* 4.功能按钮函数 */

async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}
// 选择结果
function selectChange(arr: Array<any>) {
  selection.value = arr;
}

// 查看在制品
function lookProduct(row: any) { 
  PRODUCT.value.init(row);
}
// 120 补报
function handleReport(row: any) {
  REPORT.value.init(row);
}

/* 5.默认执行函数 */

onMounted(() => {
  loadData();
})
</script>

<style scoped>
.header-search {
  box-shadow: var(--el-box-shadow-light);
}
</style>
