<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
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
            <h4>数据列表</h4>
          </div>
          <div class="fx fx-group">
            <el-button style="color: #fff;" :color="__primary" @click="openImport" size="small">导 入</el-button>
          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData" :small="true" @selection-change="selectChange"
          :isPagination="isPagination" @handle-page-number="loadData" is-type="default" 
          >
          <!-- 使用下划线间隔命名slot方便搜索 -->
        </VTable>


    </main>

    <!-- 弹窗等 -->
    <footer>
      <VImport ref="IMPORT" impUrl="/api/dgmompt/dgmomgl/v1.0/partChangeInfo/dataImport" tempUrl=""
        @submit="submitForm" :imp-before="impDate" :data="{ momPlanMonth: importDateStr }">
        <template #tip>
          <!-- 年月选择 -->
          <div style="padding: 15px 20px;" class="fx fx-c-c">
            <b>计划月份：</b>
            <el-date-picker v-model="importDate" type="month" placeholder="计划日期选择"></el-date-picker>
          </div>
        </template>
      </VImport>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { getTheme, parseTime } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VImport from "@/components/file/VImport.vue";
import { ElMessage } from "element-plus";

/* ✨1.特殊属性 */
const IMPORT = ref<any>();
// 筛选表单字段
const fieldConf = [{
  prop: "momjobnumber",
  label: "工号"
},{
  prop: "mompartdrawingno",
  label: "部件号"
},]

// 表单值
let formData = reactive({
  momjobnumber: '', // 工号
  mompartdrawingno: '', // 部件号
})

const importDate = ref(new Date()); // 计划日期
const importDateStr = ref<any>(''); // 计划日期字符串
const impDate = () => {
  if (!importDate.value) {
    ElMessage.warning("请先选择计划日期");
    return false;
  }
  importDateStr.value = parseTime(importDate.value, '{y}-{m}'); // 格式化日期为YYYY-MM-DD
  return true;
}

// 表格字段配置
const Columns = [
  {
    label: "工号",
    prop: "momjobnumber",
  }, {
    label: "部件图号",
    prop: "mompartdrawingno",
  }, {
    label: "临改号",
    prop: "tempmodno",
  }, {
    label: "内容",
    prop: "affectedprocess",
  }, {
    label: "创建时间",
    prop: "momcreateedit_createdon",
  }, {
    label: "创建人",
    prop: "momcreateedit_createdby",
  },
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
  let query = {
    startpage: isPagination.value.pageNumber,
    limitlength: isPagination.value.pageSize,
    ...formData,
  };
  $post('/api/dgmompt/dgmomgl/v1.0/partChangeInfo/queryDataList', query).then((res: any) => { 
    tableData.value = res.data || [];
    tableData.value.forEach((item: any) => { item.momfileid = item.fileid || null });
    isPagination.value.total = res.count || 0;
  });
}



// 主表行选择
function selectChange(data: any[]) {
  selections.value = data || [];
}

/* ✨4.功能按钮函数 */

// 提交查询表单
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}



// 打开导入
const openImport = () => {
  IMPORT.value.init()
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

.tree-box {
  border-right: 1px solid rgba(57, 66, 100, .08);
  padding: 20px 10px;
}

.col-table-item {
  height: 50%;
  position: relative;
}
</style>
