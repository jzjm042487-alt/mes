<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #year_slot>
          <el-date-picker v-model="formData.momPlanYear" placeholder="年度" type="year"></el-date-picker>
        </template>
        <template #month_slot>
          <el-select v-model="formData.momPlanMonthly" placeholder="月份" multiple collapse-tags collapse-tags-tooltip
            clearable>
            <el-option v-for="item in dateMoth" :label="item.label" :value="item.value"></el-option>
          </el-select>
        </template>
      </VForm>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <div class="col-table-item fx-col">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData"  :small="true"
          @selection-change="selectChange" :isPagination="isPagination" @handle-page-number="loadData"
          ref="TABLE">
          <!-- 使用下划线间隔命名slot方便搜索 -->
           <template #act_slot="{ row }">
            <el-button style="color: #fff;" :color="__primary" @click="openEdit(row)" size="small">查 看</el-button>
          </template>
        </VTable>
      </div>

    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit @submit="submitForm" ref="EDIT"></Edit>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { getTheme, filterParmsFormat, parseTime } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import Edit from "./components/Edit.vue";

/* ✨1.特殊属性 */
const EDIT = ref();
// 筛选表单字段
const fieldConf = [{
  prop: "momJobNumber",
  label: "工号"
}, {
  prop: "momPartsDrawingNumber",
  label: "部件图号"
}, {
  prop: "momPlanYear",
  label: "计划年度",
  slot: "year_slot"
}, {
  prop: "momPlanMonthly",
  label: "计划月度",
  slot: "month_slot",
  span: 6,
},]

// 表单值
const formData = reactive({
  momJobNumber: '',
  momPartsDrawingNumber: '',
  momPlanYear: 2025,
  momPlanMonthly: ['01'],
})
// 表格字段配置
const Columns = [
   {
    label: "项目名称",
    prop: "momProjectName",
  },{
    label: "工号",
    prop: "momJobNumber",
  }, {
    label: "部件图号",
    prop: "momPartsDrawingNumber",
  }, {
    label: "部件名称",
    prop: "momPartsDrawingName",
  }, {
    label: "计划交期",
    prop: "momProjectPlan",
  }, {
    label: "操作",
    prop: "act_slot",
    slot: "act_slot",
    fixed: "right",
  },
]


const dateMoth = [
  { label: "一月", value: '01' },
  { label: "二月", value: '02' },
  { label: "三月", value: '03' },
  { label: "四月", value: '04' },
  { label: "五月", value: '05' },
  { label: "六月", value: '06' },
  { label: "七月", value: '07' },
  { label: "八月", value: '08' },
  { label: "九月", value: '09' },
  { label: "十月", value: '10' },
  { label: "十一月", value: '11' },
  { label: "十二月", value: '12' },
]

/* ✨2.变量声明 */


let tableData = ref([])//表格
// 表格选择
let selections = ref<any[]>([]);

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})

/* ✨3.事件函数 */

//加载数据
function loadData() {
  const body = filterParmsFormat([ {
    compare: 0,
    filed: "momPlanMonthly",
    value: formData.momPlanMonthly,
    multiple: true,
  },{
    compare: 0,
    filed: "momPlanYear",
    value: parseTime(formData.momPlanYear, '{y}'),
  }, {
    compare: 0,
    filed: "momJobNumber",
    value: formData.momJobNumber,
  }, {
    compare: 0,
    filed: "momPartsDrawingNumber",
    value: formData.momPartsDrawingNumber,
  },
  ], isPagination.value);
  $post("/api/dgmompt/dgmomgl/v1.0/dgmomglclfscgl_frm/extension/filter", body).then((res: any) => { 
    tableData.value = res.returnValue.result || [];
    isPagination.value.total = res.returnValue.pagination.totalCount || 0;
  })
}

// 主表行点击
function selectChange(data: any[]) {
  selections.value = data || [];
}

// 打开编辑
function openEdit(row: any) {
  EDIT.value.init(row);
}


/* ✨4.功能按钮函数 */

// 保存
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}


/* ✨5.默认执行函数 */

onMounted(() => {
  const DATA = new Date();
  formData.momPlanYear = DATA.getTime();
  formData.momPlanMonthly = [dateMoth.find((item: any) => Number(item.value) === (DATA.getMonth() + 1))?.value || ''];
  loadData();
})
</script>

<style scoped lang="scss">
.header-search {
  box-shadow: var(--el-box-shadow-light);
}

.tree-box {
  border-right: 1px solid rgba(57, 66, 100, .08);
  padding: 20px 10px;
}

.col-table-item {
  height: 100%;
  position: relative;
}

.table-header {
  white-space: nowrap;

  .fx-group {
    flex-wrap: wrap;

    .f-label {
      display: flex;
      align-items: center;
      margin-left: 7px;

      .f-input {
        width: 150px;
      }
    }
  }
}
</style>
