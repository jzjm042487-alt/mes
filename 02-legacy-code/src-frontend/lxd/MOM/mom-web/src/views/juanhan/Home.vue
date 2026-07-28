<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <!-- 状态 -->
        <template #status_slot>
          <el-select v-model="formData.momXFStatus" placeholder="状态">
            <el-option label="全部" value=""></el-option>
            <el-option label="未下发" value="0"></el-option>
            <el-option label="已下发" value="1"></el-option>
          </el-select>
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
          <h4>卷焊计划</h4>
        </div>
        <div class="fx fx-group">
          <el-button style="color: #fff;" :color="__primary" @click="submitEdit" size="small" :disabled="btnAble">计划下发</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable isType="default" :columns="(Columns as any)" :table-data="tableData" :small="true"
        :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData"
        @selection-change="selectChange">
        <!-- 状态 -->
        <template #status_slot="{ row }">
          <el-tag type="success" v-if="row.momXFStatus == 1" effect="dark">已下发</el-tag>
          <el-tag type="info" v-else effect="dark">未下发</el-tag>
        </template>
        <template #action_slot="{ row }">
          <el-button type="primary" @click="lookParam(row)" size="small">查看参数</el-button>
        </template>
      </VTable>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <el-dialog v-model="jsonVisible" title="参数详情" center width="70%">
        <div style="height: 50vh;overflow: auto;">
          <JsonViewer :value="jsonData" :expand-depth=5 copyable   sort></JsonViewer>
        </div>
      </el-dialog>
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
import JsonViewer from 'vue-json-viewer';
import { ElNotification } from "element-plus";

/* 1.特殊属性 */
const btnAble = computed(() => {
  return selection.value.length === 0
})

// 筛选表单字段
const fieldConf = [
  {
    prop: "momJobNumber",
    label: "工号"
  }, {
    prop: "momComponentDrawNo",
    label: "零件图号"
  }, {
    prop: "momComponentName",
    label: "零件名称"
  }, {
    prop: "momXFStatus",
    slot: 'status_slot',
    label: "状态",
  }, {
    prop: "momMaterial",
    label: "材质"
  },]
// 表格字段配置
const Columns = [{
  label: "状态",
  prop: "momXFStatus",
  sort: true,
  slot: 'status_slot',
  width: 100,
}, {
  label: "工号",
  prop: "momJobNumber",
}, {
  label: "零件图号",
  prop: "momComponentDrawNo",
}, {
  label: "零件名称",
  prop: "momComponentName",
}, {
  label: "材质",
  prop: "momMaterial",
}, {
  label: "规格",
  prop: "momSpecification",
}, {
  label: "材质类型",
  prop: "momMaterialType",
}, {
  label: "长度",
  prop: "momLength",
  width: 100,
}, {
  label: "宽度",
  prop: "momWidth",
  width: 100,
}, {
  label: "厚度",
  prop: "momWallThickness",
  width: 100,
}, {
  label: "计划数量",
  prop: "momPlanQuantity",
  width: 100,
}, {
  label: "完成数量",
  prop: "momCompletedQty",
  width: 100,
}, {
  label: "操作",
  prop: "act",
  slot: "action_slot",
  fixed: "right",
},
]

/* 2.变量声明 */

// 表单值
const formData = reactive({
  momJobNumber: '',//工号
  momPartsDrawingNumber: '',//部件图号
  momComponentDrawNo: '',//零件图号
  momComponentName:'', // 零件名称
  momXFStatus: '',//状态
  momMaterial:'',//材质
})
const tableData = ref([]);//表格
const selection = ref<any[]>([]);
// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})

const jsonVisible = ref(false);
const jsonData = ref<any>({})

/* 3.事件函数 */

//加载数据
async function loadData() {
  let query: any = {};
  Object.assign(query, formData);
  query.currentPage = isPagination.value.pageNumber;
  query.pageSize = isPagination.value.pageSize;

  let res = await $post('/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106New/getRollWeldingData', query);
  if (res.status == 200) {
    tableData.value = res.data || [];
    isPagination.value.total = res.total || 0;
  }
}

/* 4.功能按钮函数 */

// 查看参数
function lookParam(row:any) {
  $post('/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106New/checkParam', row).then((res) => {
    jsonData.value = res.data;
    jsonVisible.value = true;
  });
}
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}
// 选择结果
function selectChange(arr: Array<any>) {
  selection.value = arr;
}
// 新增计划
function submitEdit(type: number) {
  $post('/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106New/dispatchDevice', selection.value).then((res) => {
    ElNotification.success("计划下发成功!");
      loadData();
  });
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
