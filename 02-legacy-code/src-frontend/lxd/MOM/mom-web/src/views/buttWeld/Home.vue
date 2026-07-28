<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #component_slot>
          <el-input v-model="formData.momComponentDrawingNo" placeholder="零件图号" clearable></el-input>
        </template>
        <template #job_slot>
          <el-input v-model="formData.momJobNumber" placeholder="工号" clearable></el-input>
        </template>
        <template #part_name_slot>
          <el-input v-model="formData.momPartDrawingName" placeholder="部件名称" clearable></el-input>
        </template>
        <template #part_no_slot>
          <el-input v-model="formData.momPartDrawingNo" placeholder="部件图号" clearable></el-input>
        </template>
      </VForm>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <div class="col-table-item fx-col">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>固定焊缝列表</h4>
          </div>
          <div class="fx fx-group">
            <el-button style="color: #fff;" :color="__primary" @click="generateButtwelds" size="small"
              :disabled="editBtnAble">生成固定焊焊缝</el-button>
          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData" @selection-change="selectChange"
          :isPagination="isPagination" @handle-page-number="loadData" is-type="radio" ref="TABLE">
          <template #act_slot="{ row }">
            <el-button style="color: #fff;" :color="__primary" @click="openEdit(row)" size="small">查 看</el-button>
          </template>
        </VTable>
      </div>
    </main>

    <!-- 编辑弹窗 -->
    <Edit ref="EDIT" @submit="loadData" />
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, onMounted, computed } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import Edit from "./component/Edit.vue";
import { $post } from "@/utils/request";
import { getTheme } from "@/utils/tool";
import { ElMessage } from "element-plus";

const { __primary } = getTheme();

/* ✨1.特殊属性 */
const EDIT = ref();

// 筛选表单字段
const fieldConf = [{
  prop: "momJobNumber",
  label: "工号",
  slot: "job_slot"
}, {
  prop: "momPartDrawingNo",
  label: "部件图号",
  slot: "part_no_slot"
}, {
  prop: "momPartDrawingName",
  label: "部件名称",
  slot: "part_name_slot"
}, {
  prop: "momComponentDrawingNo",
  label: "零件图号",
  slot: "component_slot"
}]

// 表单值
const formData = reactive({
  momJobNumber: '',
  momPartDrawingNo: '',
  momPartDrawingName: '',
  momComponentDrawingNo: '',
})

// 表格字段配置
const Columns = [
  {
    label: "工号",
    prop: "momJobNumber",
  }, {
    label: "部件图号",
    prop: "momPartDrawingNo",
  }, {
    label: "部件名称",
    prop: "momPartDrawingName",
  }, {
    label: "操作",
    prop: "act_slot",
    slot: "act_slot",
    fixed: "right",
  },
]

/* ✨2.变量声明 */
let tableData = ref<any[]>([])
let selections = ref<any[]>([]);

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})

// 编辑按钮禁用
const editBtnAble = computed(() => {
  return selections.value.length !== 1;
})

/* ✨3.事件函数 */

//加载数据
function loadData() {
  const payload = {
    momJobNumber: formData.momJobNumber,
    momPartDrawingNo: formData.momPartDrawingNo,
    momPartDrawingName: formData.momPartDrawingName,
    momComponentDrawingNo: formData.momComponentDrawingNo,
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
  };

  $post("/api/dgmompt/dgmomgl/v1.0/Material/queryButtwelds", payload).then((res: any) => {
    tableData.value = res.data || [];
    isPagination.value.total = res.total || 0;
  })
}

// 表格选择变化
function selectChange(data: any[]) {
  selections.value = data || [];
}

// 保存
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 打开编辑
function openEdit(row: any) {
  EDIT.value.init(row);
}

// 生成固定焊焊缝
function generateButtwelds() {
  const row = selections.value[0];
  const payload = {
    momComponentDrawingNo: row.momComponentDrawingNo,
    momPartOrderPlanId: row.momPartOrderPlanId,
    totalButtWelds: row.totalButtWelds || 0,
  };

  $post("/api/dgmompt/dgmomgl/v1.0/Material/generateButtwelds", payload).then((res: any) => {
    if (res.status === 200) {
      ElMessage.success(res.info || '生成成功');
      loadData();
    } else {
      ElMessage.error(res.info || '生成失败');
    }
  });
}

/* ✨4.默认执行函数 */
onMounted(() => {
  loadData();
})
</script>

<style scoped lang="scss">
.header-search {
  box-shadow: var(--el-box-shadow-light);
}

.col-table-item {
  flex: 1;
  position: relative;
  min-height: 0;
}

.table-header {
  white-space: nowrap;

  .fx-group {
    flex-wrap: wrap;
  }
}
</style>
