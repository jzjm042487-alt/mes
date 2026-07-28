<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #month_slot>
          <div class="fx">
            <el-date-picker v-model="formData.year" type="year" placeholder="年份" style="width: 35%;"
              value-format="YYYY" />
            &nbsp;-&nbsp;
            <el-select v-model="formData.month" style="width: 55%;" placeholder="月份" multiple collapse-tags
              collapse-tags-tooltip clearable>
              <el-option v-for="item in dateMoth" :label="item.label" :value="item.value"></el-option>
            </el-select>
          </div>
        </template>

        <template #status_slot>
          <el-select v-model="formData.status" placeholder="">
            <el-option label="全部" :value="''"></el-option>
            <el-option label="未下发" :value="0"></el-option>
            <el-option label="部分下发" :value="1"></el-option>
            <el-option label="已下发" :value="2"></el-option>
            <el-option label="已完成" :value="3"></el-option>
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
            <h4>弯管派工</h4>
          </div>
          <div class="fx fx-group">
          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData" :row-click="selectChange" :small="true"
          :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData">
          <!-- 使用下划线间隔命名slot方便搜索 -->

          <template #status_slot="{ row }">
            <el-tag type="info" v-if="row.status == '0'" effect="dark">未下发</el-tag>
            <el-tag type="warning" v-else-if="row.status == '1'" effect="dark">部分下发</el-tag>
            <el-tag type="" v-else-if="row.status == '2'" effect="dark">已下发</el-tag>
            <el-tag type="success" v-else effect="dark">已完成</el-tag>
          </template>
        </VTable>
      </div>

      <div class="col-table-item fx-col fx-fill">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <h4>任务明细</h4>
          </div>
          <div class="fx fx-group">
            <el-select v-model="selections.momholeassemblyno" placeholder="孔组件编号" clearable filterable
              @change="loadChildData">
              <el-option v-for="item in nosOpt" :label="item.momholeassemblyno" :value="item.momholeassemblyno">
              </el-option>
            </el-select>

            <el-button style="color: #fff;" :color="__primary" @click="openEdit" class="item"
              :disabled="planBtnAble">任务下发</el-button>
          </div>
        </div>
        <VTable :columns="(childColumns as any)" :table-data="tableChildData" :small="true" is-type="default"
          @selection-change="selectChildChange" :span-method="arraySpanMethod">
          <!-- 使用下划线间隔命名slot方便搜索 -->
          <template #status_slot="{ row }">
            <el-tag type="info" v-if="row.status == '0'" effect="dark">未下发</el-tag>
            <el-tag type="warning" v-else-if="row.status == '1'" effect="dark">部分下发</el-tag>
            <el-tag type="" v-else-if="row.status == '2'" effect="dark">已下发</el-tag>
            <el-tag type="success" v-else effect="dark">已完成</el-tag>
          </template>

          <template #status_head>
            <VDropdwon :options="statusEnum" :title="'状态'" :update="(val: any) => { lStatus = val; loadChildData(); }">
            </VDropdwon>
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
import { reactive, ref, onMounted, computed, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { deepClone, getTheme } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import Edit from "./component/Edit.vue";
import { v4 as uuidv4 } from 'uuid';
import VDropdwon from "@/components/dropdwon/index.vue";

/* ✨1.特殊属性 */
const EDIT = ref();
interface SpanMethodProps {
  row: any,
  column: any,
  rowIndex: number
  columnIndex: number
}
// 筛选表单字段
const fieldConf = [{
  prop: "state",
  label: "状态",
  slot: "status_slot"
}, {
  prop: "momjobnumber",
  label: "工号"
}, {
  prop: "partsdrawingnumber",
  label: "部件图号"
}, {
  prop: "month",
  label: "项目计划",
  slot: "month_slot",
  span: 8,
},]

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

// 表单值
let formData = reactive({
  momjobnumber: '',
  partsdrawingnumber: '',
  month: [1],
  year: "2024",
  status: ''
})
// 下拉选项
let lStatus = ref('');//状态筛选
const statusEnum: any[] = [{
  text: "全部",
  value: ''
}, {
  text: "未下发",
  value: '0'
}, {
  text: "部分下发",
  value: '1'
}, {
  text: "已下发",
  value: '2'
}, {
  text: "已完成",
  value: '3'
},];
const nosOpt = ref<any[]>([]);//图号
// 表格字段配置
const Columns = [
  {
    label: "项目名称",
    prop: "momprojectname",
  }, {
    label: "工作号",
    prop: "momjobnumber",
  }, {
    label: "部件图号",
    prop: "partsdrawingnumber",
  }, {
    label: "部件名称",
    prop: "partname",
  }, {
    label: "项目计划",
    prop: "momprojectplan",
  }, {
    label: "总弯管数量",
    prop: "totalelbowqty",
  }, {
    label: "总弯头数量",
    prop: "totalangleheadqty",
  }, {
    label: "派发数量",
    prop: "dispatchingqty",
    width: 100,
  }, {
    label: "完成数量",
    prop: "completeqty",
    width: 100,
  }, {
    label: "状态",
    prop: "status",
    slot: "status_slot"
  },
]
const childColumns = [
  {
    label: "状态",
    prop: "status",
    slot: "status_slot",
    header: "status_head",
  }, {
    label: "孔组件编号",
    prop: "momholeassemblyno",
  }, {
    label: "零件图号",
    prop: "componentdrawingnumber",
    width: 165,
  }, {
    label: "弯管图号",
    prop: "elbowdrawingnumber",
    width: 165,
  }, {
    label: "管子长度",
    prop: "tubelength",
  }, {
    label: "需求数量",
    prop: "elbowqty",
    width: 100,
  }, {
    label: "弯头数量",
    prop: "angleheadqty",
    width: 100,
  }, {
    label: "弯曲半径",
    prop: "bendingradius",
    width: 100,
  }, {
    label: "派发班组",
    prop: "dispatchinggroupname",
  }, {
    label: "下发数量",
    prop: "issuedqty",
    width: 100,
  }, {
    label: "已完成数量",
    prop: "completeqty",
    width: 100,
  }, {
    label: "计划结束时间",
    prop: "momcompletetime",
  }, {
    label: "实际完成时间",
    prop: "realitycompletiontime",
  }, {
    label: "弯管简图",
    prop: "elbowdiagram",
  },
]


// 计划下发按钮禁用
const planBtnAble = computed(() => {
  return childSelections.value.length === 0 || childSelections.value.some((item: any) => item.status == 2 || item.status == 3);
})
/* ✨2.变量声明 */


let tableData = ref([])//表格
let tableChildData = ref([]);//子表
// 表格选择
let selections = ref({ id: '', status: "", momholeassemblyno: '' });
let childSelections = ref<any[]>([]);

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})

// 表格合并方法
const arraySpanMethod = ({ row, column, rowIndex, columnIndex }: SpanMethodProps) => {
  if (columnIndex === 3) {
    if (row.ColSpanInfo) {
      return [row.ColSpanInfo, 1]
    } else if (row.spaned) {
      return {
        rowspan: 0,
        colspan: 0,
      }
    } else {
      return {
        rowspan: 1,
        colspan: 1,
      }
    }
  }
}
/* ✨3.事件函数 */

//加载数据
async function loadData() {
  let query = {
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
    momjobnumber: formData.momjobnumber,
    partsdrawingnumber: formData.partsdrawingnumber,
    starttime: formData.year === null ? '' : formData.year,
    endtime: formData.year === null ? '' : formData.month.map((item: number) => item < 10 ? `0${Number(item)}` : item).join(","),
    status: formData.status,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/ElbowPlan/selectElbowPlanData', query)
  tableData.value = res.data;
  tableData.value.forEach((item: any) => {
    item.id = uuidv4();
  })
  isPagination.value.total = res.totality;
  tableChildData.value = [];
  selections.value.id = '';
}

// 主表行点击
function selectChange(row: any) {
  // if (row.id !== selections.value.id) {
  selections.value = deepClone(row);
  loadChildData();
  getNosOpt();
  // }
}

//加载子表
function loadChildData() {
  if (selections.value.id === "") { return };
  selections.value.status = lStatus.value;
  $post('/api/dgmompt/dgmomgl/v1.0/ElbowPlan/selectElbowPlanDetailData', selections.value).then((res) => {
    tableChildData.value = res.data;
    let readRow: any = {}; // 读取的行数据
    tableChildData.value.forEach((item: any, index: number) => {
      if (item.momholeassemblyno !== null && item.momholeassemblyno !== '' && item.momholeassemblyno === readRow.momholeassemblyno) {
        readRow.ColSpanInfo = readRow.ColSpanInfo ? readRow.ColSpanInfo + 1 : 2; // 合并行数
        item.spaned = true; // 被合并
        return;
      } else {
        readRow = item;
      }
    });
  });

}

function getNosOpt() {
  $post('/api/dgmompt/dgmomgl/v1.0/ElbowPlan/queryHoleNos', selections.value, false).then((res) => {
    nosOpt.value = res.data.filter((item: any) => item.momholeassemblyno !== null && item.momholeassemblyno !== '');
  })
}

/* ✨4.功能按钮函数 */

// 保存
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 打开编辑
function openEdit() {
  EDIT.value.init(childSelections.value);
}

// 子表多选
function selectChildChange(arr: any[], cb: Function) {
  let selectArr: any[] = []; // 选中数据
  
  if (childSelections.value.length > arr.length && arr.length !== 0) {
    let cancelNos: string = ""; // 取消的编号
    let ids: string[] = arr.map((item: any) => item.id); // arr的id
    childSelections.value.some((row: any) => {
      if (!ids.includes(row.id)) {
        cancelNos = row.momholeassemblyno || "lxd"; // 记录取消的编号
        return true;
      }
    })
    // 取消勾选
    selectArr = childSelections.value.filter((row: any, index: number) => {
      if (row.momholeassemblyno === cancelNos) { // 取消同编号的行
        cb(row, false);
        return false;
      }
      return true;
    })
  } else {
    const selectObj: Record<string, boolean> = {}; // 选中数据对象
    // 勾选
    arr.forEach(row => {
      if (row.status === "2") {
        cb(row, false);
      } else {
        row.momholeassemblyno ? (selectObj[row.momholeassemblyno] = true) : (selectArr.push(row));
      }
    })
    // 勾选上相同孔组件的其他行
    tableChildData.value.forEach((row: any) => {
      if (row.momholeassemblyno && selectObj[row.momholeassemblyno]) {
        cb(row, true);
        selectArr.push(row);
      }
    })
  }
  childSelections.value = selectArr;
}

/* ✨5.默认执行函数 */

onMounted(() => {
  const TODAY = new Date();
  formData.year = TODAY.getFullYear() + "";
  formData.month = [TODAY.getMonth() + 1];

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
