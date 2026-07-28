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
        <template #status_slot>
          <el-select v-model="formData.momOrderStatus" placeholder="请选择" clearable @change="loadData">
            <el-option label="生产订单下发" value="SCDDXF"></el-option>
            <el-option label="派工单下发" value="PGDXF"></el-option>
            <el-option label="未下发" value="WXF"></el-option>
          </el-select>
        </template>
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
            <h4>订单列表（已选中{{selections.length}}条）<el-button link type="primary" @click="clearSelection">清空</el-button></h4>
          </div>
          <div class="fx fx-group">
            <el-button style="color: #fff;" :color="__primary" @click="openEdit(1)" size="small"
              :disabled="editBtnAble">整部件平衡</el-button>
            <el-button style="color: #fff;" :color="__primary" @click="openEditOne(0)" size="small"
              :disabled="editBtnAble">平衡申请</el-button>
            <el-button style="color: #fff;" :color="__primary" @click="openEditOne(0)" size="small"
              :disabled="editsBtnAble">多部件平衡</el-button>
            <el-button style="color: #fff;" :color="__primary" @click="openThreePackage" size="small"
              >三包平衡</el-button>
          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData" :row-click="loadChildData" :small="true"
          @selection-change="selectChange" :isPagination="isPagination" @handle-page-number="loadData"
          is-type="default" :select-cache="true"  ref="TABLE">
          <!-- 使用下划线间隔命名slot方便搜索 -->
           <template #status_slot="{ row }">
            <el-tag type="" v-if="row.momOrderStatus == 'SCDDXF'" effect="dark">生产订单下发</el-tag>
            <el-tag type="success" v-else-if="row.momOrderStatus == 'PGDXF'" effect="dark">派工单下发</el-tag>
            <el-tag type="info" v-else-if="row.momOrderStatus == 'WXF'" effect="dark">未下发</el-tag>
           </template>
        </VTable>
      </div>

      <div class="col-table-item fx-col fx-fill">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <h4>计划详情</h4>
          </div>
          <div class="fx fx-group">
            <label class="f-label">
              <b>外协类型：</b>
              <el-input v-model="childFilters.momManufacturer" placeholder="请输入" class="f-input"></el-input>
            </label>
            <label class="f-label">
              <b>零件名称：</b>
              <el-input v-model="childFilters.momManufacturer" placeholder="请输入" class="f-input"></el-input>
            </label>
            <label class="f-label">
              <b>零件图号：</b>
              <el-input v-model="childFilters.momManufacturer" placeholder="请输入" class="f-input"></el-input>
            </label>
            <label class="f-label">
              <b>状态：</b>
              <el-input v-model="childFilters.momManufacturer" placeholder="请输入" class="f-input"></el-input>
            </label>
            <label class="f-label" style="margin-right: 10px;">
              <b>生产车间：</b>
              <el-input v-model="childFilters.momManufacturer" placeholder="请输入" class="f-input"></el-input>
            </label>
            <el-button type="primary" size="small" @click="loadChildData" style="margin: 2px 5px 0 auto;">筛
              选</el-button>
          </div>
        </div>
        <VTable :columns="(childColumns as any)" :table-data="tableChildData" :small="true" is-type="default">
        </VTable>
      </div>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <EditAll @submit="submitForm" ref="EDIT"></EditAll>
      <Edits @submit="submitForm" ref="EDITS"></Edits>
      <ThreePackage @submit="submitForm" ref="THREEPACKAGE"></ThreePackage>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, computed, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import ThreePackage from './component/ThreePackage.vue';
import { $post } from "@/utils/request";
import { getTheme, filterParmsFormat, parseTime } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import EditAll from "./component/Edit.vue";
import Edits from "./component/Edits.vue";

/* ✨1.特殊属性 */
const THREEPACKAGE = ref<any>(null);
const EDIT = ref();
const EDITS = ref();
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
  }, {
    prop: "momOrderStatus",
  label: "状态",
    slot: "status_slot"
  }]

// 表单值
const formData = reactive({
  momJobNumber: '',
  momPartsDrawingNumber: '',
  momOrderStatus: '',
  momPlanYear: 2025,
  momPlanMonthly: ['01'],
})
// 表格字段配置
const Columns = [
  {
    label: "工号",
    prop: "momJobNumber",
  }, {
    label: "项目名称",
    prop: "momProjectName",
  }, {
    label: "状态",
    prop: "assemblyPlanStatus",
    slot: "status_slot"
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
    label: "外协计划进度",
    prop: "momFixedAmount",
  }, {
    label: "外协报工进度",
    prop: "momFixedAmount",
  }, {
    label: "外委计划进度",
    prop: "momFixedAmount",
  }, {
    label: "外委报工进度",
    prop: "momFixedAmount",
  },
]

const childFilters = reactive({
  momManufacturer: '',
  momWinningBidAmount: '',
  momProportion: '',
  momIsNewManufacturer: '',
})

const childColumns = [
  {
    label: "状态",
    prop: "momManufacturer",
    width: 100,
  }, {
    label: "平衡单号",
    prop: "momManufacturer",
  }, {
    label: "零件图号",
    prop: "momWinningBidAmount",
  }, {
    label: "零件名称",
    prop: "momWinningBidAmount",
  }, {
    label: "计划类型",
    prop: "momWinningBidAmount",
  }, {
    label: "是否结算",
    prop: "momWinningBidAmount",
  }, {
    label: "工序内容",
    prop: "momWinningBidAmount",
  }, {
    label: "需求数量",
    prop: "momWinningBidAmount",
  }, {
    label: "报工量",
    prop: "momProportion",
  }, {
    label: "欠产量",
    prop: "momProportion",
  }, {
    label: "发货量",
    prop: "momProportion",
  }, {
    label: "收货量",
    prop: "momProportion",
  }, {
    label: "要求交期",
    prop: "momProportion",
  }, {
    label: "执行车间",
    prop: "momProportion",
  }, {
    label: "送往车间",
    prop: "momProportion",
  }, {
    label: "备注",
    prop: "momIsNewManufacturer",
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

// 计划下发按钮禁用
const editBtnAble = computed(() => {
  return selections.value.length !== 1;
})
const editsBtnAble = computed(() => {
  return selections.value.length <= 1;
})
/* ✨2.变量声明 */


const TABLE = ref<any>(null);
let tableData = ref([])//表格
let tableChildData = ref([]);//子表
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
  }, {
    compare: 0,
    filed: "momOrderStatus",
    value: formData.momOrderStatus,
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

//加载子表
function loadChildData(row: any) {
}

// 清空选中
function clearSelection() {
  TABLE.value.clearSelection();
  TABLE.value.clearSelectCache();
  selections.value = [];
}


/* ✨4.功能按钮函数 */

// 保存
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 打开整部件编辑
function openEdit(type = 0) {
  EDIT.value.init(selections.value[0], type);
}
// 打开平衡计划编辑
function openEditOne(type = 0) {
  EDITS.value.init({
    ...selections.value[0],
    id: selections.value.map((item: any) => item.id).join(','),
    momJobNumber: selections.value.map((item: any) => item.momJobNumber).join(','),
    momPartsDrawingNumber: selections.value.map((item: any) => item.momPartsDrawingNumber).join(','),
  },
    type);
}
// 打开三包平衡
function openThreePackage() {
  THREEPACKAGE.value.init();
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
  height: 50%;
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
