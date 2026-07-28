<template>
  <div class="web-body-bg fx-col" style="height: 100%;">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #year_slot>
          <el-date-picker v-model="formData.momYear" placeholder="年度" type="year"></el-date-picker>
        </template>
        <template #month_slot>
          <el-select v-model="formData.momMonth" placeholder="月份" multiple collapse-tags
              collapse-tags-tooltip clearable>
            <el-option v-for="item in dateMoth" :label="item.label" :value="item.value"></el-option>
          </el-select>
        </template>
        <template #status_slot>
          <el-select v-model="formData.status" placeholder="状态" @change="statusChange">
            <el-option label="全部" :value="99"></el-option>
            <el-option label="完成" :value="1"></el-option>
            <el-option label="未完成" :value="0"></el-option>
          </el-select>
        </template>
      </VForm>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">

      <div class="col-table-item fx-col" style="height: 70%;padding-bottom: 6px;" v-drag="'bottom'">
        <div class="table-header fx-b-c child-table">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
            <h4>管屏信息</h4>
          </div>
          <div class="fx fx-group">
            <el-button type="primary" @click="addUser" size="small" style="color: #fff;"
              :color="__primary">配置协作人员</el-button>
          </div>
        </div>
        <el-row style="height: 90%;overflow-y: hidden;">
          <!-- 左 -->
          <el-col :span="8" class="fx" style="height: 100%;overflow-y: auto;" v-loading="tableLoading">
            <!-- 表格主体 -->
            <VTable :columns="(ColumnsL as any)" :table-data="tableData" :small="true" :isPagination="isPagination"
              @handlePageNumber="loadDataL" :row-click="loadDataR">
            </VTable>
          </el-col>
          <!-- 右 -->
          <el-col :span="16" class="fx" style="height: 100%;overflow-y: auto;">
            <VTable :columns="(ColumnsR as any)" :table-data="lTableData" :row-click="loadDataB" :small="true"
              @selection-change="selectChange" style="width: 100%;">
              <!-- 使用下划线间隔命名slot方便搜索 -->
              <template #status_slot="{ row }">
                <el-tag type="info" v-if="row.status == '0'" effect="dark">未开工</el-tag>
                <el-tag type="" v-else-if="row.status == '1'" effect="dark">已开工</el-tag>
                <el-tag type="success" v-else-if="row.status == '2'" effect="dark">已完工</el-tag>
              </template>
              <!-- 操作 -->
              <template #act_slot="{ row }">
                <el-button type="primary" size="small" @click.stop="openEdit(row)"
                  :disabled="row.status === '2'">报工</el-button>
              </template>
            </VTable>
          </el-col>
        </el-row>
      </div>

      <div class="fx-col fx-fill" style="height: 30%;">
        <!-- 子表 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>报工记录</h4>
          </div>
          <div class="fx fx-group">
          </div>
        </div>

        <el-row style="overflow-y: hidden;" class="fx-fill">
          <VTable :columns="(ColumnsB as any)" :table-data="rTableData">
            <template #status_slot="{ row }">
              <el-button type="primary" size="small" @click="backPlan(row)">撤回</el-button>
            </template>
          </VTable>
        </el-row>
      </div>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit @refresh="loadDataR(tableSlect)" ref="EDIT" :user-data="userData"></Edit>
    </footer>

    <UserSelect @submit="checkUser" ref="ADDUSER" :cache="true"></UserSelect>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $get, $post } from "@/utils/request";
import UserSelect from "@/components/select/TeamUserSelect.vue";
import { Theme } from "@/utils/tool";
const { __primary } = Theme;//主题默认色
import Edit from "./component/Edit.vue";
import { ElNotification } from "element-plus";

/* 1.特殊属性 */
// 筛选表单字段
const fieldConf = [{
  prop: "jobnumber",
  label: "工号"
}, {
  prop: "partsdrawingnumber",
  label: "部件图号"
}, {
  prop: "status",
  label: "任务状态",
  slot: "status_slot",
}, {
  prop: "momYear",
  label: "计划年度",
  slot: "year_slot"
}, {
  prop: "momMonth",
  label: "计划月度",
  slot: "month_slot"
},]

const EDIT = ref();
// 表格字段配置
const ColumnsL = [
  {
    label: "工号",
    prop: "momjobnumber",
    width: 120,
  }, {
    label: "部件图号",
    prop: "mompartsdrawingnumber",
  }, {
    label: "区域",
    prop: "workcenter",
  },
]

// 表格字段配置(右)
const ColumnsR = [{
  label: "管屏图号",
  prop: "momcomponentdrawingno",
}, {
  label: "材质规格",
  prop: "specifications",
}, {
  label: "拼屏组",
  prop: "momsplicingscreengroup",
}, {
  label: "拼法",
  prop: "momsplicingscreenform",
}, {
  label: "状态",
  prop: "status",
  slot: "status_slot",
  width: 90,
}, {
  label: "操作",
  fixed: 'right',
  width: 80,
  prop: "-",
  slot: "act_slot",
},
]
// 表格字段配置(下)
const ColumnsB = [
  {
    label: "报工人",
    prop: "reportworker",
    width: 100,
  }, {
    label: "报工班组",
    prop: "reportteam",
    width: 80,
  }, {
    label: "报工时间",
    prop: "reporttime",
    width: 100,
  }, {
    label: "完成拼法",
    prop: "spellings",
  }, {
    label: "操作",
    prop: "planstatus",
    slot: "status_slot",
    width: 80,
  },
]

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
/* 2.变量声明 */


// 表单值
let formData = reactive<any>({
  momYear: new Date(),
  momMonth: [],
  jobnumber: '',
  partsdrawingnumber: '',
  status: 99
})

let tableLoading = ref(false); //表格加载状态
let tableData = ref([])//表格
let tableSlect = ref({});
let lTableData = ref([])//右子表格
let rtableSlect = ref({});
let rTableData = ref([])//下子表格
// 表格选择
let selection: any = ref([]);
// 人员列表
const ADDUSER = ref();
const userData = ref<any[]>([]);

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})

/* 3.事件函数 */

//加载数据（左）
function loadDataL() {
  tableLoading.value = true;
  let query = {
    "momjobnumber": formData.jobnumber,
    "mompartsdrawingnumber": formData.partsdrawingnumber,
    "status": formData.status,
    "pageSize": isPagination.value.pageSize,
    "currentPage": isPagination.value.pageNumber,
    "specifications": "",
    momYear: formData.momYear?formData.momYear.getFullYear():"",
    momMonth: formData.momMonth?(formData.momMonth.map((item: number) => item < 10 ? `0${Number(item)}` : item).join(",")):"",
  };
  $post('/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling/getHomePageData', query, false).then((res) => {
    tableData.value = res.data;
    lTableData.value = [];
    rTableData.value = [];
    isPagination.value.total = res.total;
    tableLoading.value = false;
  })
}

// 加载子表数据（右）
async function loadDataR(row: any) {
  tableSlect.value = row;
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling/getDetailData/${row.id}/${formData.status}`, {})
  lTableData.value = res.data;
  rTableData.value = [];
}
// 加载子表数据（下）
async function loadDataB(row: any) {
  rtableSlect.value = row;
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling/getBGData/${row.id}`, {})
  rTableData.value = res.data;
}
/* 4.功能按钮函数 */

// 撤回计划
function backPlan(row: any) {
  $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling/Quash", row).then((res) => {
    ElNotification.success("撤回成功");
    Promise.all([
      loadDataR(tableSlect.value),
      loadDataB(rtableSlect.value)
    ]);
  })
}
// 查询
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadDataL();
}

// 报工
function openEdit(row: any) {
  if (userData.value.length === 0) {
    ElNotification.warning("请先配置协助人员!");
    addUser();
  } else {
    EDIT.value.init(row);
  }
}

// 切换状态筛选
function statusChange() {
  if (Object.hasOwnProperty.call(tableSlect.value, "id")) {
    loadDataR(tableSlect.value);
  }
}

// 选择结果
function selectChange(arr: Array<any>) {
  selection.value = arr;
}
// 选择人员
function checkUser(data: any[]) {
  userData.value = data;
}
// 添加人员
function addUser() {
  ADDUSER.value.open();
}

/* 5.默认执行函数 */

onMounted(() => {
  formData.momMonth = [new Date().getMonth() + 1];
  loadDataL();
})
</script>

<style scoped>
.header-search {
  box-shadow: var(--el-box-shadow-light);
}

.child-table {
  border-top: 1px var(--el-border-color) var(--el-border-style);
  padding-top: 10px;
  padding-bottom: 10px;
}
</style>
