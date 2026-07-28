<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #status_slot>
          <el-select v-model="formData.momprocess" placeholder="">
            <el-option label="全部" value=""></el-option>
            <el-option label="自动焊" value="自动焊"></el-option>
            <el-option label="弯管" value="弯管"></el-option>
            <el-option label="装配" value="装配"></el-option>
            <el-option label="接长" value="接长"></el-option>
          </el-select>
        </template>
      </VForm>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <div class="main-table-item fx-col" v-drag="'bottom'">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>转跨出库任务</h4>
          </div>
          <div class="fx fx-group">
            <el-button style="color: #fff;" :color="__primary" @click="openEdit" class="item">新 增</el-button>
          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData" :row-click="selectChange" :small="true"
          :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData">
          <!-- 使用下划线间隔命名slot方便搜索 -->

          <template #status_slot="{ row }">
            <!-- 0:未开工,1:已开工,2:已完工 -->
            <el-tag type="info" v-if="row.momstatus == '0'" effect="dark">未下发</el-tag>
            <el-tag type="success" v-else-if="row.momstatus == '1'" effect="dark">已下发</el-tag>
            <el-tag type="" v-else-if="row.momstatus == '2'" effect="dark">已转运</el-tag>
        </template>
        </VTable>
      </div>

      <div class="child-table-item fx-col fx-fill">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <h4>任务明细</h4>
          </div>
          <div class="fx fx-group">
          </div>
        </div>
        <VTable :columns="(childColumns as any)" :table-data="tableChildData" :small="true" is-type="default"
          @selection-change="selectChildChange" :span-method="arraySpanMethod">
          <!-- 使用下划线间隔命名slot方便搜索 -->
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
import { reactive, ref, onMounted,} from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { getTheme } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import Edit from "./component/Edit.vue";

/* ✨1.特殊属性 */
const EDIT = ref();
interface SpanMethodProps {
  row: any,
  column: any,
  rowIndex: number
  columnIndex: number
}
// 筛选表单字段
const fieldConf = [ {
  prop: "momjobnumber",
  label: "工号"
}, {
  prop: "mompartdrawno",
  label: "部件图号"
},{
  prop: "momlength",
  label: "长度"
},{
  prop: "momextensionform",
  label: "接长形式"
},{
  prop: "momprocess",
  label: "工序",
  slot: "status_slot"
},]

// 表单值
let formData = reactive({
  momjobnumber: '',
  mompartdrawno: '',
  momextensionform: "",
  momlength: "",
  momprocess: "",
})
// 表格字段配置
const Columns = [
  {
    label: "工序",
    prop: "momprocess",
  }, {
    label: "类型",
    prop: "momtype",
    formatter: (row: any) => {      
      return row.momtype === "1" ? "出库" : "转跨";}
  }, {
    label: "工号",
    prop: "momjobnumber",
  }, {
    label: "部件图号",
    prop: "mompartdrawno",
  }, {
    label: "材质",
    prop: "mommaterial",
  }, {
    label: "规格",
    prop: "momspecifications",
  }, {
    label: "状态",
    prop: "momstatus",
    slot:"status_slot"
  }, {
    label: "时间",
    prop: "momcreateedit_CREATEDON",
    format: (row:any,col:any,val:string)=>val.substring(0,10),
  },
]
const childColumns = [
{
    label: "长度",
    prop: "momlength",
  }, {
    label: "接长形式",
    prop: "momextensionform",
  }, {
    label: "左倒角",
    prop: "momleftchamfer",
    width: 100,
  }, {
    label: "右倒角",
    prop: "momrightchamfer",
    width: 100,
  },{
    label: "需求数",
    prop: "momdemandqty",
    width: 100,
  },{
    label: "库存数",
    prop: "momstockqty",
    width: 100,
  },{
    label: "产线",
    prop: "momlinename",
  },
]


/* ✨2.变量声明 */


let tableData = ref([])//表格
let tableChildData = ref([]);//子表
// 表格选择
let selections = ref({ details: [] });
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
    ...formData,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/turnOverTask/selectData', query)
  tableData.value = res.data;
  isPagination.value.total = res.total || 0;
  tableChildData.value = [];
}

// 主表行点击
function selectChange(row: any) {
  selections.value = row;
  loadChildData();
}

//加载子表
function loadChildData() {
  tableChildData.value = selections.value.details || [];
}

/* ✨4.功能按钮函数 */

// 保存
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 打开编辑
function openEdit() {
  EDIT.value.init();
}

// 子表多选
function selectChildChange(arr: any[], cb: Function) {
  childSelections.value = arr;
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

.main-table-item {
  height: 60%;
  position: relative;
}
.child-table-item {
  height: 40%;
} 
</style>
