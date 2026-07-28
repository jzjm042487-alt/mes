<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #month_slot>
          <div class="fx">
            <el-date-picker v-model="formData.year" type="year" placeholder="年份" style="width: 35%;"
              value-format="YYYY" />
            &nbsp;-&nbsp;
            <el-select v-model="formData.month" style="width: 55%;" placeholder="月份" multiple collapse-tags
              collapse-tags-tooltip clearable>
              <el-option v-for="item in dateMoth" :label="item.label" :value="item.value"></el-option>
            </el-select>
          </div>
        </template>
        <template #status_slot>
          <el-select v-model="formData.status" placeholder="">
            <el-option label="全部" :value="''"></el-option>
            <el-option label="未派发" :value="0"></el-option>
            <el-option label="部分派发" :value="1"></el-option>
            <el-option label="已派发" :value="2"></el-option>
            <el-option label="已完成" :value="3"></el-option>
          </el-select>
        </template>
      </VForm>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <div :span="20" class="fx-col" style="height: 100% ;overflow: hidden;">
        <div class="col-table-item fx-col" v-drag="'bottom'">
          <!-- 表头功能栏 -->
          <div class="table-header fx-b-c">
            <div class="fx" style="align-items: baseline;">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>孔组件任务</h4>
            </div>
            <div class="fx fx-group">
            </div>
          </div>
          <!-- 表格主体 -->
          <VTable :columns="(Columns as any)" :table-data="tableData" :row-click="selectChange" :small="true"
            :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData">
            <!-- 使用下划线间隔命名slot方便搜索 -->
            <template #status_slot="{ row }">
              <el-tag type="info" v-if="row.status == 0" effect="dark">未派发</el-tag>
              <el-tag type="success" v-if="row.status == 1" effect="dark">部分派发</el-tag>
              <el-tag type="" v-if="row.status == 2" effect="dark">已派发</el-tag>
              <el-tag type="" v-if="row.status == 3" effect="dark">已完成</el-tag>
            </template>
          </VTable>
        </div>

        <div class="col-table-item fx-col fx-fill">
          <!-- 表头功能栏 -->
          <div class="table-header fx-b-c">
            <div class="fx" style="align-items: baseline;">
              <h4>任务明细</h4>
            </div>
            <div class="fx fx-group">
              <el-button style="color: #fff;" :color="__primary" @click="openEdit"
                :disabled="planBtnAble">任务下发</el-button>
            </div>
          </div>
          <VTable :columns="(childColumns as any)" :table-data="tableChildData" :small="true"
            :isPagination="ChildPagination" @handlePageSize="loadChildData" @handlePageNumber="loadChildData"
            is-type="default" @selection-change="selectChildChange">
            <!-- 使用下划线间隔命名slot方便搜索 -->
            <template #status_slot="{ row }">
              <el-tag type="info" v-if="row.status == 0" effect="dark">未下发</el-tag>
              <el-tag type="success" v-if="row.status == 1" effect="dark">已下发</el-tag>
              <el-tag type="" v-if="row.status == 2" effect="dark">已完成</el-tag>
            </template>
            <template #action_slot="{ row }">
              <el-button type="primary" size="small" @click="openLook(row)">查看</el-button>
            </template>
          </VTable>
        </div>
      </div>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit @submit="submitForm" ref="EDIT"></Edit>
      <Look ref="LOOK"></Look>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, computed, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { getTheme } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import Edit from "./component/Edit.vue";
import Look from "./component/Look.vue";
import { v4 as uuidv4 } from 'uuid';

/* ✨1.特殊属性 */
// 筛选表单字段
const fieldConf = [{
  prop: "momjobnumber",
  label: "工号"
}, {
  prop: "partsdrawingnumber",
  label: "部件图号"
}, {
  prop: "state",
  label: "状态",
  slot: "status_slot"
}, {
  prop: "month",
  label: "项目计划",
  slot: "month_slot",
  span: 8,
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

// 表单值
let formData = reactive({
  momjobnumber: '',
  partsdrawingnumber: '',
  componentdrawingnumber: '',
  month: [1],
  year: "2024",
  status: ''
})

const EDIT = ref();
const LOOK = ref();
// 表格字段配置
const Columns = [
  {
    label: "项目名称",
    prop: "momprojectname",
  }, {
    label: "工作号",
    prop: "jobnumber",
  }, {
    label: "部件图号",
    prop: "partsdrawingnumber",
  }, {
    label: "部件名称",
    prop: "partname",
  }, {
    label: "项目计划",
    prop: "momprojectplan",
  }, {
    label: "孔总数",
    prop: "holestotalqty",
  }, {
    label: "派发数量",
    prop: "dispatchingqty",
    width: 100,
  }, {
    label: "完成数量",
    prop: "completeqty",
    width: 100,
  }, {
    label: "状态",
    prop: "status",
    slot: "status_slot"
  },
]
const childColumns = [
  {
    label: "管屏图号",
    prop: "componentdrawingnumber",
  }, {
    label: "孔组件编号",
    prop: "momholeassemblyno",
  }, {
    label: "焊缝米数",
    prop: "weldSeamMeter",
    width: 110,
  }, {
    label: "加固米数",
    prop: "reinforceMeter",
    width: 110,
  }, {
    label: "状态",
    prop: "status",
    slot: "status_slot"
  }, {
    label: "派发班组",
    prop: "momdispatchinggroupname",
  }, {
    label: "下发时间",
    prop: "momplanstarttime",
  }, {
    label: "实际完成时间",
    prop: "momcompletetime",
  }, {
    label: "报工人",
    prop: "reportingworkers",
  }, {
    label: "报工时间",
    prop: "reportingtime",
  }, {
    label: "操作",
    prop: "action",
    fixed: "right",
    width: 110,
    slot: "action_slot",
  },
]
// 计划下发按钮禁用
const planBtnAble = computed(() => {
  return childSelections.value.length === 0 || childSelections.value.some((item: any) => item.status == 1);
})
/* ✨2.变量声明 */


let tableData = ref<any[]>([])//表格
let tableChildData = ref<any[]>([]);//子表
// 表格选择
let selections = ref({ id: '', currentPage: 1, pageSize: 10 });
let childSelections = ref([]);

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 10,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})
const ChildPagination = ref({
  pageNumber: 1,
  pageSize: 10,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})
/* ✨3.事件函数 */

//加载数据
async function loadData() {
  let query = {
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
    jobnumber: formData.momjobnumber,
    partsdrawingnumber: formData.partsdrawingnumber,
    componentdrawingnumber: formData.componentdrawingnumber,
    starttime: formData.year === null ? '' : formData.year,
    endtime: formData.year === null ? '' : formData.month.map((item: number) => item < 10 ? `0${Number(item)}` : item).join(","),
    status: formData.status,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/HoleAssemblyPlan/selectHoleAssemblyPlanData', query)
  tableData.value = res.data;
  tableData.value.forEach((element: any) => {
    element.id = uuidv4();
  });
  isPagination.value.total = res.totality;
  tableChildData.value = [];
  selections.value.id = '';
}

// 行点击
function selectChange(row: any) {
  if (row.id !== selections.value.id) {
    selections.value = row;
    loadChildData();
  }
}

//加载子表
async function loadChildData() {
  selections.value.currentPage = ChildPagination.value.pageNumber;
  selections.value.pageSize = ChildPagination.value.pageSize;
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/HoleAssemblyPlan/selectHoleAssemblyDetailData', selections.value)
  tableChildData.value = res.data;
  ChildPagination.value.total = res.totality;
}
/* ✨4.功能按钮函数 */

// 保存
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 查看
function openLook(row: any) {
  LOOK.value.init(row);
}
// 打开编辑
function openEdit() {
  EDIT.value.init(childSelections.value);
}

// 子表多选
function selectChildChange(arr: any) {
  childSelections.value = arr;
}

/* ✨5.默认执行函数 */

onMounted(() => {
  const TODAY = new Date();
  formData.year = TODAY.getFullYear() + "";
  formData.month = [TODAY.getMonth() + 1];
  loadData();
})
</script>

<style scoped>
.header-search {
  box-shadow: var(--el-box-shadow-light);
}

.tree-box {
  border-right: 1px solid rgba(57, 66, 100, .08);
  padding: 20px 10px;
}

.col-table-item {
  height: 50%;
  position: relative;
}
</style>
