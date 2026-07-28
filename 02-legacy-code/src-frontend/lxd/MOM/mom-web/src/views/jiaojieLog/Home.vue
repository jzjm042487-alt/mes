<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
      </VForm>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <div class="col-table-item fx-col" v-drag="'bottom'">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>数据列表</h4>
          </div>
          <div class="fx fx-group">
            <el-button type="primary" :color="__primary" @click="addRef?.init()" size="small">新 增</el-button>
            <el-button type="danger" @click="handleDelete" size="small" :disabled="selections.length === 0">删 除</el-button>
            <el-button type="primary" :color="__primary" @click="handleEdit" size="small" :disabled="selections.length !== 1">编 辑</el-button>
          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData" :small="true" is-type="radio"
          @selection-change="selectChange" :isPagination="isPagination" @handle-page-number="loadData" >
        </VTable>
      </div>
    </main>

    <!-- 新增/编辑弹窗 -->
    <Edit ref="editRef" @submit="loadData" />
    <Add ref="addRef" @submit="loadData" />
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted } from "vue";
import VForm from "@/components/form/index.vue";
import type { FormFieldConf } from "@/components/form/types";
import VTable from "@/components/table/index.vue";
import Edit from "./component/Edit.vue";
import Add from "./component/Add.vue";
import { $post } from "@/utils/request";
import { getTheme, parseTime } from "@/utils/tool";
import { ElMessage, ElMessageBox } from "element-plus";
const { __primary } = getTheme();

/* ✨1.特殊属性 */
// 弹窗组件引用
const addRef = ref<any>();
const editRef = ref<any>();

/* ✨1.特殊属性 */
// 筛选表单字段
const fieldConf: FormFieldConf[] = [
  {
    prop: "momHandoverDateStart",
    label: "交班日期起",
    type: "date",
  },
  {
    prop: "momHandoverDateEnd",
    label: "交班日期止",
    type: "date",
  },
  {
    prop: "momJobGroup",
    label: "班组",
    type: "select",
    options: [
      { label: "联一装配作业组", value: "联一装配作业组" },
      { label: "联一备料作业组", value: "联一备料作业组" },
    ],
  },
  {
    prop: "momShift",
    label: "班次",
    type: "select",
    options: [
      { label: "早班", value: "早班" },
      { label: "晚班", value: "晚班" },
    ],
  },
  {
    prop: "momJobNumber",
    label: "工号",
  },
  {
    prop: "momIssue",
    label: "问题",
  },
]

// 表单值
let formData = reactive({
  momHandoverDateStart: '',
  momHandoverDateEnd: '',
  momJobGroup: '',
  momShift: '',
  momJobNumber: '',
  momIssue: '',
})

// 表格字段配置
const Columns = [
  {
    label: "交班日期",
    prop: "momHandoverDate",
    width: "120",
    format: (row:any)=>{
      return parseTime(row.momHandoverDate, '{y}-{m}-{d}');
    }
  },
  {
    label: "班组",
    prop: "momJobGroup",
  },
  {
    label: "班次",
    prop: "momShift",
    width: "80",
  },
  {
    label: "工号",
    prop: "momJobNumber",
    width: "100",
  },
  {
    label: "问题",
    prop: "momIssue",
  },
  {
    label: "问题内容",
    prop: "momIssueContent",
    minWidth: "150",
  },
  {
    label: "问题回复",
    prop: "momIssueResponse",
    minWidth: "150",
  },
  {
    label: "现场实际情况",
    prop: "momActualSituation",
    minWidth: "200",
  },
  {
    label: "提交日期",
    prop: "momSubmitDate",
    width: "120",
    format: (row:any)=>{
      return parseTime(row.momSubmitDate, '{y}-{m}-{d}');
    }
  },
  {
    label: "上传人",
    prop: "momUploader",
    width: "100",
  },
  {
    label: "上传时间",
    prop: "momUploadTime",
    width: "160",
    format: (row:any)=>{
      return parseTime(row.momUploadTime, '{y}-{m}-{d}');
    }
  },
]

/* ✨2.变量声明 */

let tableData = ref([])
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
async function loadData() {
  let query = {
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
    ...formData,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/shiftHandoverRecordService/queryData', query)
  tableData.value = res.data || [];
  isPagination.value.total = res.total || 0;
}

// 表格选择
function selectChange(data: any[]) {
  selections.value = data || [];
}

/* ✨4.功能按钮函数 */

// 保存
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 删除
function handleDelete() {
  ElMessageBox.confirm('确定删除所选数据吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(async () => {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/shiftHandoverRecordService/deleteData', { ids: selections.value.map((item: any) => item.id).join(',') })
    if (res.status === 200) {
      ElMessage.success('删除成功');
      loadData();
    }
  })
}

// 编辑
function handleEdit() {
  editRef.value.init(selections.value[0]);
}

/* ✨5.默认执行函数 */

onMounted(() => {
  loadData();
})
</script>

<style scoped>
.header-search {
  box-shadow: var(--el-box-shadow-light);
}

.col-table-item {
  flex: 1;
  position: relative;
  min-height: 0;
}
</style>
