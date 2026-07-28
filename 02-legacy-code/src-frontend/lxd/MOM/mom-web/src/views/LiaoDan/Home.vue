<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #status_slot>
          <el-select v-model="formData.compilationStatus" placeholder="状态" @change="submitForm" clearable>
            <el-option v-for="item in statusOpt" :label="item.type" :value="item.parms"></el-option>
          </el-select>
        </template>
        <template #year_slot>
          <el-date-picker v-model="formData.planyear" placeholder="年度" type="year"></el-date-picker>
        </template>
        <template #month_slot>
          <el-select v-model="formData.planmonth" placeholder="月份" multiple collapse-tags
              collapse-tags-tooltip clearable>
            <el-option v-for="item in dateMoth" :label="item.label" :value="item.value"></el-option>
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
          <h4>任务列表</h4>
        </div>
        <div class="fx fx-group">
          <el-button type="primary" @click="edit" size="small" :disabled="editAble">编制</el-button>
          <el-button type="primary" @click="showDetail" size="small" :disabled="lookAble">查看料单</el-button>
          <el-button type="primary" @click="compilationComplete" size="small" :disabled="detailAble">编制完成</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" @selection-change="selectChange" :small="true"
        is-type="radio" :isPagination="isPagination" @handle-page-number="loadData">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #status_slot="{ row }">
          <el-tag type="info" v-if="row.compilationStatus == 0" effect="dark">未编制</el-tag>
          <el-tag type="" v-else-if="row.compilationStatus == 1" effect="dark">进行中</el-tag>
          <el-tag type="success" v-else-if="row.compilationStatus == 2" effect="dark">已完成</el-tag>
        </template>
      </VTable>

    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit ref="EDIT"></Edit>
      <Detail ref="DETAIL"></Detail>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, computed, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import Edit from './component/Edit.vue';
import Detail from './component/Detail.vue';
import { $post } from "@/utils/request";
import { ElMessage, ElMessageBox } from "element-plus";

/* ✨1.特殊属性 */

const idDev = import.meta.env.MODE === "development";
const DETAIL = ref(); //详情组件
const EDIT = ref(); //弹窗组件
// 表单值
let formData = reactive<any>({
  "planyear": null,
  "planmonth": [],
  "momfullset": [],
  "dischargeStatus": [],
  "compilationStatus": "",
  "momJobNumber": "",
  "momPartsDrawingNumber": "",
  "materialparsestatus": "1,2",
  currentPage: 1,
  pageSize: 20,
})

// 筛选表单字段
const fieldConf = [{
  prop: "momJobNumber",
  label: "工作号",
}, {
  prop: "momPartsDrawingNumber",
  label: "部件图号",
} ,{
  prop: "compilationStatus",
  label: "编制状态",
  slot: "status_slot",
}, {
  prop: "momstarttime",
  label: "计划年度",
  slot: "year_slot"
}, {
  prop: "momendtime",
  label: "计划月度",
  slot: "month_slot"
}, ]

// 表格字段配置
const Columns = [
{
  prop: "compilationStatus",
  label: "编制状态",
  slot: "status_slot",
}, {
  prop: "hascreateblanking",
  label: "落料单状态",
  slot: true,
  type: "status",
  status: [
    {
      text: "未生成",
      value: "0",
      type: "info"
    },
    {
      text: "已生成",
      value: "1",
      type: "success"
    }
  ]
  
}, {
  prop: "momprojectname",
  label: "项目名称",
}, {
  prop: "momjobnumber",
  label: "工作号",
}, {
  prop: "mompartsdrawingnumber",
  label: "部件图号",
}, {
  prop: "mompartsdrawingname",
  label: "部件名称",
}, {
  prop: "layoutplandate",
  label: "项目日期",
},{
  prop: "momby6",
  label: "当前编制版本",
}, {
  prop: "momby16",
  label: "生产版本",
}, {
  prop: "isupgrade",
  label: "是否有升版",
  format: (row:any) => { return row.isupgrade? "是" : "无" },
},{
  prop: "compiler",
  label: "编制人",
}, {
  prop: "startCompilationDate",
  label: "开始编制",
}, {
  prop: "endCompilationDate",
  label: "结束编制",
},
]
// 状态下拉
const statusOpt = [
  {
    type: "未开始",
    parms: "0",
  }, {
    type: "进行中",
    parms: "1",
  }, {
    type: "已完成",
    parms: "2",
  }
]

const dateMoth = [
  { label: "一月", value: '01' },
  { label: "二月", value: '02' },
  { label: "三月", value: '03' },
  { label: "四月", value: '04' },
  { label: "五月", value: '05' },
  { label: "六月", value: '06'},
  { label: "七月", value: '07' },
  { label: "八月", value: '08' },
  { label: "九月", value: '09' },
  { label: "十月", value: 10 },
  { label: "十一月", value: 11 },
  { label: "十二月", value: 12 },
]

// 编辑
const editAble = computed(() => {
  return selections.value.length !== 1 || selections.value[0]?.hascreateblanking !== "0";
})
// 查看
const lookAble = computed(() => {
  return selections.value.length !== 1;
})
// 完成
const detailAble = computed(() => {
  return selections.value.length === 0 ;
})

/* ✨2.变量声明 */
// 分页器
const isPagination = reactive({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})
let tableData = ref<any[]>([])//表格

// 表格选择
let selections = ref<any[]>([]);


/* ✨3.事件函数 */

function submitForm() {
  formData.currentPage = 1;
  loadData();
}
//加载数据
async function loadData() {
  formData.currentPage = isPagination.pageNumber;
  formData.pageSize = isPagination.pageSize;
  let query: any = {
    ...formData,
    // 如果月份小于10要补0
    planmonth: formData.planmonth.map((item: number) => item < 10 ? `0${Number(item)}` : item).join(","),
    planyear: formData.planyear ? formData.planyear.getFullYear() : null
  };
  $post("/api/dgmompt/dgmomgl/v1.0/Material/listAll",
    query,
  ).then((res) => {
    tableData.value = res.data || [];
    tableData.value.forEach((item: any) => { 
      item.momby6 = item.momby6 ? item.momby6 : "";
      item.momby16 = item.momby16 ? item.momby16 : "";
      if (!item.momby6) {
        item.isupgrade = true; // 未绑定时默认有升版
      } else if (!item.momby16) { 
        item.isupgrade = false; // 未下发时默认无升版
      } else { // 已发下则判断版本号
        const arr = [item.momby6, item.momby16];
        arr.sort(); // 最后一项是大版本号
        item.isupgrade = arr[1] !== item.momby6; // 当前版本号不是大版本号，则有升版
      }
    });
    
    isPagination.total = res.countPage || 0;
  })
}
// 多选
function selectChange(arr: any[]) {
  selections.value = arr;
}

/* ✨4.功能按钮函数 */
function edit() {
  const row = selections.value[0];
  EDIT.value.init(row);
}

function showDetail() {
  const ids = selections.value.map((item) => item.id).join(",");
  const row = selections.value[0];
  row.ids = ids;
  DETAIL.value.init(row);
}

// 编制完成
async function compilationComplete() {
  ElMessageBox.confirm("确定编制完成吗？", "提示", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning",
  }).then(() => {
    const ids = selections.value.map((item) => item.id).join(",");
    $post("/api/dgmompt/dgmomgl/v1.0/Material/completeCompilation",
      {
        "mompartorderplanid": ids,
      }
    ).then((res) => {
      ElMessage.success("操作成功");
      loadData();
    })
  })
}



/* ✨5.默认执行函数 */

onMounted(() => {
  formData.planyear = new Date();
  const currentMonth = new Date().getMonth() + 1;
  const twoDigitMonth = currentMonth.toString().padStart(2, '0'); // 更简洁的补零方式
  formData.planmonth = [twoDigitMonth];
  if (idDev) {
    formData.planyear = new Date("2025-01-01");
    formData.planmonth = ["05"];
    formData.compilationStatus = "1";
  }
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
