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
            <el-button style="color: #fff;" :color="__primary" @click="" size="small">导 入</el-button>

          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData" :row-click="loadChildData" :small="true" @selection-change="selectChange"
          :isPagination="isPagination" @handle-page-number="loadData" is-type="default">
          <!-- 使用下划线间隔命名slot方便搜索 -->
           <template #act_slot="{ row }">
            <div class="red" v-if="row.momSettlementAmount/row.momTotalAmount>1.2"></div>
            <div class="yellow" v-else></div>
           </template>
        </VTable>
      </div>

      <div class="col-table-item fx-col fx-fill">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <h4>详情</h4>
          </div>
          <div class="fx fx-group">
            <el-input v-model="formData.momManufacturer" placeholder="厂商名称"></el-input>
            <el-button type="primary" size="small" @click="loadChildData(clickRow)" style="margin: 2px 5px 0 15px;">筛 选</el-button>
          </div>
        </div>
        <VTable :columns="(childColumns as any)" :table-data="tableChildData" :small="true" is-type="default">
        </VTable>
      </div>
    </main>

    <!-- 弹窗等 -->
    <footer>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { getTheme } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色

/* ✨1.特殊属性 */
// 筛选表单字段
const fieldConf = [ {
  prop: "momBidNumber",
  label: "标书号"
},]

// 表单值
let formData = reactive({
  momBidNumber: '',
  momManufacturer: '',
})
// 表格字段配置
const Columns = [
  {
    label: "标书号",
    prop: "momBidNumber",
  }, {
    label: "总价",
    prop: "momTotalAmount",
  }, {
    label: "已结算金额",
    prop: "momSettlementAmount",
  }, {
    label: "结算率",
    prop: "momFixedAmount",
    format: (row:any) => (row.momSettlementAmount/row.momTotalAmount*100).toFixed(2) + '%',
  }, {
    label: "预算对比",
    prop: "momBudgetAmount",
  }, {
    label: "定标对比",
    prop: "momFixedAmount",
  }, {
    label: "预警",
    prop: "act_slot",
    slot: 'act_slot',
  },   
]
const childColumns = [
  {
    label: "厂商名称",
    prop: "momManufacturer",
  }, {
    label: "工号",
    prop: "jobNumber",
  }, {
    label: "部件号",
    prop: "componentDrawing",
  }, {
    label: "加工内容",
    prop: "-",
  }, {
    label: "预算总金额",
    prop: "momWinningBidAmount",
  },  {
    label: "已结算金额",
    prop: "momSettlementAmount",
  },  {
    label: "结算占比",
    prop: "-",
    format: (row:any) => (row.momSettlementAmount/row.momWinningBidAmount*100).toFixed(2) + '%',
  }, {
    label: "厂商占比",
    prop: "momProportion",
    format: (row:any) => row.momProportion + '%',
  },  {
    label: "厂商实际占比",
    prop: "momRealProportion",
    format: (row:any) => row.momRealProportion + '%',
  },   
]


/* ✨2.变量声明 */


let tableData = ref([])//表格
let tableChildData = ref([]);//子表
// 表格选择
let selections = ref<any[]>([]);
// 表格点击
const clickRow = ref<any>();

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
  clickRow.value = null;
  selections.value = [];
  let query = {
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
    momBidNumber: formData.momBidNumber,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/reportFormsManageService/queryReportData', query)
  tableData.value = res.data || [];
  isPagination.value.total = res.total || 0;
  tableChildData.value = [];
}

// 主表行点击
function selectChange(data: any[]) {
  selections.value = data || [];
}

//加载子表
function loadChildData(row: any) {
  if (!row) return;
  clickRow.value = row;
  return $post('/api/dgmompt/dgmomgl/v1.0/reportFormsManageService/queryReportDetailData', { 
    id: row.id,
    momManufacturer: formData.momManufacturer
  }).then((res: any) => {
    tableChildData.value = res.data || [];
  });
}

/* ✨4.功能按钮函数 */

// 保存
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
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
.red {
  padding: 10px 15px;
  background-color:#f5222d;
}
.yellow {
  padding: 10px 15px;
  background-color:#faad14;
}
</style>
