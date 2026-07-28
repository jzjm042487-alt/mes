<template>
  <div class="web-body-bg fx-col" style="height: 100%;min-width: 1024px;">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="FormDataL" :field-conf="fieldConf" @submit="submitForm" :line="true">
        <template #year_slot>
          <el-date-picker v-model="FormDataL.momYear" placeholder="年度" type="year"></el-date-picker>
        </template>
        <template #month_slot>
          <el-select v-model="FormDataL.momMonth" placeholder="月份" multiple collapse-tags
              collapse-tags-tooltip clearable>
            <el-option v-for="item in dateMoth" :label="item.label" :value="item.value"></el-option>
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
            <el-form :model="FormDataR" inline>
              <el-form-item label="长度" prop="tubelength" class="not-margin">
                <el-input v-model.number="FormDataR.tubelength" @keyup.enter.native="loadDataR(FormDataR)"
                  placeholder="长度" type="number"></el-input>
              </el-form-item>
              <el-form-item label="管屏图号" prop="momcomponentdrawingno" class="not-margin">
                <el-input v-model="FormDataR.momcomponentdrawingno" @keyup.enter.native="loadDataR(FormDataR)"
                  placeholder="管屏图号" clearable></el-input>
              </el-form-item>
              <el-form-item label="计划时间" prop="plantimes" class="not-margin plantimes">
                <el-date-picker v-model="FormDataR.plantimes" type="daterange" placeholder="计划时间"
                  start-placeholder="开始日期" end-placeholder="结束日期" clearable :shortcuts="shortcuts"></el-date-picker>
              </el-form-item>
              <el-button @click="loadDataR(FormDataR)" type="primary" style="color: #fff;" :color="__primary"
                size="small">筛选</el-button>
              <el-button type="primary" @click="addUser" size="small" style="color: #fff;"
                :color="__primary">配置协作人员</el-button>
            </el-form>
          </div>
        </div>
        <el-row style="height: 90%;overflow-y: hidden;">
          <!-- 左 -->
          <el-col :span="8" class="fx" style="height: 100%;overflow-y: auto;" v-loading="tableLoading">
            <!-- 表格主体 -->
            <VTable :columns="(ColumnsL as any)" :table-data="tableData" :small="true" :isPagination="isPagination"
              @handlePageNumber="loadDataL" :row-click="loadDataR">
              <!-- 使用下划线间隔命名slot方便搜索 -->
            </VTable>
          </el-col>
          <!-- 右 -->
          <el-col :span="16" class="fx" style="height: 100%;overflow-y: auto;">
            <VTable :columns="(ColumnsR as any)" :table-data="rTableData" :row-click="loadDataB" :small="true"
              @selection-change="selectChange" style="width: 100%;" :span-method="arraySpanMethod">
              <!-- 使用下划线间隔命名slot方便搜索 -->
              <template #status_slot="{ row }">
                <!-- 0:未开工,1:已开工,2:已完工 -->
                <el-tag type="info" v-if="row.status == '0'" effect="dark">未开工</el-tag>
                <el-tag type="" v-else-if="row.status == '1'" effect="dark">已开工</el-tag>
                <el-tag type="success" v-else-if="row.status == '2'" effect="dark">已完工</el-tag>
              </template>
              <!-- 操作 -->
              <template #act_slot="{ row }">
                <el-button type="primary" size="small" @click.stop="openEdit(row)"
                  :disabled="row.status === '2'">报工</el-button>
              </template>
              <template #pin_slot>
                屏数:{{ pinTotal }}
              </template>
              <template #total_slot>
                已完成数:{{ total }}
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

        <el-row style="height: 88%;overflow-y: hidden;">
          <VTable :columns="(ColumnsB as any)" :table-data="bTableData">
            <template #action="{ row }">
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
import { $post } from "@/utils/request";
import { Theme, deepClone, shortcuts } from "@/utils/tool";
const { __primary } = Theme;//主题默认色
import UserSelect from "@/components/select/TeamUserSelect.vue";
import Edit from "./component/Edit.vue";
import { ElNotification } from "element-plus";
const EDIT = ref();

/* 1.特殊属性 */
interface SpanMethodProps {
  row: any,
  column: any,
  rowIndex: number
  columnIndex: number
}
// 筛选表单字段
const fieldConf = [{
  prop: "jobnumber",
  label: "工号"
}, {
  prop: "partsdrawingnumber",
  label: "部件图号"
}, {
  prop: "momYear",
  label: "计划年度",
  slot: "year_slot"
}, {
  prop: "momMonth",
  label: "计划月度",
  slot: "month_slot"
},]

// 表格字段配置(左)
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
  width: 165,
}, {
  label: "长度",
  prop: "tubelength",
  width: 80,
}, {
  label: "小屏形式",
  prop: "tubenum",
}, {
  label: "屏数",
  prop: "qty",
  header: "pin_slot",
  width: 120,
}, {
  label: "已完成数",
  prop: "compqty",
  header: "total_slot",
}, {
  label: "接长形式",
  prop: "form",
}, {
  label: "接长数量",
  prop: "momnumber",
}, {
  label: "计划完成时间",
  prop: "plantime",
}, {
  label: "状态",
  prop: "status",
  slot: "status_slot",
  width: 90,
}, {
  label: "操作",
  width: 80,
  fixed: 'right',
  prop: "-",
  slot: "act_slot",
},
]
// 表格字段配置
const ColumnsB = [
  {
    label: "报工人",
    prop: "reportworker",
  }, {
    label: "班组",
    prop: "reportteam",
  }, {
    label: "报工时间",
    prop: "reporttime",
    width: 100,
  }, {
    label: "报工数量",
    prop: "compqty",
    width: 100,
  }, {
    label: "操作",
    prop: "-",
    slot: 'action',
    fixed: "right",
    width: 'auto'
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
let FormDataL = reactive<any>({
  jobnumber: '',
  partsdrawingnumber: '',
  status: "",
  momYear: new Date(),
  momMonth: [],
})
// 表单值
let FormDataR = reactive({
  id: "",
  momjobnumber: "",
  mompartsdrawingnumber: "",
  tubelength: '',//长度
  momcomponentdrawingno: '',//零件图号
  plantimes: []
})

let total = ref(0); //总数
let pinTotal = ref(0); //总数
let tableLoading = ref(false); //表格加载状态
let tableData = ref([])//表格
let tableSlect = ref({});
let rTableData = ref<any[]>([])//右子表格
let rtableSlect = ref<any>({});
let bTableData = ref([])//下子表格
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

// 表格合并方法
const arraySpanMethod = ({row, column, rowIndex, columnIndex }: SpanMethodProps) => {
  if (columnIndex === 7 || columnIndex === 8 ) {
    if (row.ColSpanInfo) {
      return [row.ColSpanInfo,1]
    } else if(row.spaned){
      return {
        rowspan: 0,
        colspan: 0,
      }
    }else{
      return {
        rowspan: 1,
        colspan: 1,
      }
    }
  }
}
/* 3.事件函数 */

//加载数据（左）
function loadDataL() {
  tableLoading.value = true;
  let query = {
    momYear: FormDataL.momYear ? FormDataL.momYear.getFullYear() : "",
    momMonth: FormDataL.momMonth?(FormDataL.momMonth.map((item: number) => item < 10 ? `0${Number(item)}` : item).join(",")):"",
    "momjobnumber": FormDataL.jobnumber,
    "mompartsdrawingnumber": FormDataL.partsdrawingnumber,
    "status": FormDataL.status,
    "pageSize": isPagination.value.pageSize,
    "currentPage": isPagination.value.pageNumber,
    "specifications": "",
  };
  $post('/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/getHomePageData', query, false).then((res) => {
    tableData.value = res.data;
    total.value = 0;
    pinTotal.value = 0;
    rTableData.value = [];
    bTableData.value = [];
    isPagination.value.total = res.total;
    tableLoading.value = false;
  })
}

// 加载子表数据（右）
async function loadDataR(row: any) {
  tableSlect.value = row;
  total.value = 0;
  pinTotal.value = 0;
  if (!row.id && !row.momjobnumber) {
    ElNotification.warning("未选择部件")
  } else {
    FormDataR["id"] = row.id;
    FormDataR["momjobnumber"] = row.momjobnumber;
    FormDataR["mompartsdrawingnumber"] = row.mompartsdrawingnumber;
    let res = await $post(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/getDetailData`, FormDataR)
    rTableData.value = res.data;
    // 构造合并信息
    let readRow: any = {}; // 读取的行数据
    rTableData.value.forEach((item: any, index: number) => {
      total.value += item.compqty*1;
      pinTotal.value += item.qty*1;
      if (item.momcomponentdrawingno === readRow.momcomponentdrawingno && item.tubelength === readRow.tubelength) {
        readRow.ColSpanInfo = readRow.ColSpanInfo ? readRow.ColSpanInfo + 1 : 2; // 合并行数
        item.spaned = true; // 被合并
        return;
      }else{
        readRow = item;
      }
    });
    bTableData.value = [];
    getExtension();
  }
}
// 获取接长形式
function getExtension() {
  let query = {
    extensionForms: rTableData.value.map((item: any, index, arr) => {
      return {
        momjobnumber: item.momjobnumber,
        mompartsdrawingnumber: item.mompartsdrawingnumber,
        momcomponentdrawingno: item.momcomponentdrawingno, //管屏图号
        momlength: item.tubelength,
      }
    })
  };
  $post(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/getExtensionType`, query).then((res) => {
    if (Array.isArray(res.data.extensionForms)) {
      rTableData.value.forEach((item: any, index: number) => {
        item.form = res.data.extensionForms[index]['form'];
        item.momnumber = res.data.extensionForms[index]['momnumber'];
        item.formid = res.data.extensionForms[index]['id'];
      });
    }
  })
}
// 加载子表数据（下）
async function loadDataB(row: any) {
  rtableSlect.value = deepClone(row);
  rtableSlect.value.momnumber = 0;
  let res = await $post(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/getBGData`, rtableSlect.value)
  bTableData.value = res.data;
  bTableData.value.forEach((element: any) => {
    element.specifications = row.specifications;
  });
}
/* 4.功能按钮函数 */
// 撤回计划
function backPlan(row: any) {
  $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/Quash", row).then((res) => {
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

// 打开编辑
function openEdit(row: any) {
  if (userData.value.length === 0) {
    ElNotification.warning("请先配置协助人员!");
    addUser();
  } else {
    EDIT.value.init(row);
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
  FormDataL.momMonth = [new Date().getMonth() + 1];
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

.not-margin {
  margin-bottom: 0;
  width: 200px;
  margin-right: 20px;
}

@media only screen and (max-width:1024px) {
  .not-margin {
    width: 160px;
  }
}

.plantimes {
  width: 280px;
}
</style>
