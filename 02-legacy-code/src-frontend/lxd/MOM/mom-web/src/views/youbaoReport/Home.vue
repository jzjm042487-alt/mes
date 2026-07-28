<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #date_slot>
          <el-date-picker v-model="formData.tiemRange" placeholder="" type="daterange" range-separator="到"
            start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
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
          <h4>油包计划</h4>
        </div>
        <div class="fx fx-group">
          <el-button style="color: #fff;" :color="__primary" @click="openEdit" size="small">计划编制</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" :small="true"
        :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData"
        @selection-change="selectChange">
        <!-- 使用下划线间隔命名slot方便搜索 -->
      </VTable>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit @submit="submitForm" ref="EDIT"></Edit>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { getTheme, parseTime } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import Edit from "./component/Edit.vue";

/* 1.特殊属性 */
// 筛选表单字段
const fieldConf = [ {
  prop: "jobnumber",
  label: "工号"
}, {
  prop: "partsdrawingnumber",
  label: "部件图号"
},{
  prop: "tiemRange",
  label: "日期",
  slot: "date_slot",
  span:6,
},]

const EDIT=ref();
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
    label: "开始日期",
    prop: "momstarttime",
  }, {
    label: "结束日期",
    prop: "momendtime",
  }, {
    label: "库存数量",
    prop: "mominventoryquantity",
  }, {
    label: "计划数量",
    prop: "momplanquantity",
  }, {
    label: "完成数量",
    prop: "momcompletedquantity",
  }, {
    label: "待完成数量",
    prop: "momuncompletedquantity",
  },
]

/* 2.变量声明 */


// 表单值
let formData = reactive({
  jobnumber: '',
  partsdrawingnumber: '',
  tiemRange: [null,null]
})
let tableData = ref([])//表格
// 表格选择
let selection: any = ref([]);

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
  let query={
    momtype:2,//类型
    currentPage:isPagination.value.pageNumber,
    pageSize:isPagination.value.pageSize,
    jobnumber:formData.jobnumber,
    partno:formData.partsdrawingnumber,
    momstarttime:parseTime(formData.tiemRange[0],'{y}-{m}-{d} {h}:{i}:{s}'),
    momendtime:parseTime(formData.tiemRange[1],'{y}-{m}-{d} {h}:{i}:{s}'),
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/teamPlan/getPlanListData', query)
  tableData.value = res.data;
  isPagination.value.total = res.countPage;
}

/* 4.功能按钮函数 */

async function submitForm() {
  isPagination.value.pageNumber=1;
  loadData();
}

// 打开编辑
function openEdit() {
  EDIT.value.init();
}

// 选择结果
function selectChange(arr: Array<any>) {
  selection.value = arr;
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

.tree-box {
  border-right: 1px solid rgba(57, 66, 100, .08);
  padding: 20px 10px;
}
</style>
