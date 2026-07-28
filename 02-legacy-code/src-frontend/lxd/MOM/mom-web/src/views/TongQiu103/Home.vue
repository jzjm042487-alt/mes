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
            <h4>通球数据列表</h4>
          </div>
          <div class="fx fx-group">
            <el-button style="color: #fff;" :color="__primary" @click="openEdit(0)" size="small">新 增</el-button>
            <el-button style="color: #fff;" :color="__primary" @click="openEdit(1)" size="small" :disabled="editBtnAble">修 改</el-button>
            <el-button type="danger" @click="remove" size="small" :disabled="delBtnAble">删 除</el-button>
          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns1 as any)" :table-data="tableData" :row-click="getDetail" :small="true" @selection-change="selectChange"
          :isPagination="isPagination" @handle-page-number="loadData" is-type="default">
          <!-- 使用下划线间隔命名slot方便搜索 -->
        </VTable>
        <!-- 表格主体 -->
        <VTable :columns="(Columns2 as any)" :table-data="tableData2" :row-click="loadChildData" :small="true" >
          <!-- 使用下划线间隔命名slot方便搜索 -->
        </VTable>
      </div>

      <div class="col-table-item2 fx-col fx-fill">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <h4>计算结果</h4>
          </div>
          <div class="fx fx-group">
          </div>
        </div>
        <VTable :columns="(childColumns as any)" :table-data="tableChildData" :small="true" >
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
import { getTheme } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import Edit from "./component/Edit.vue";
import { ElMessageBox, ElNotification } from "element-plus";

/* ✨1.特殊属性 */
const EDIT = ref();
// 筛选表单字段
const fieldConf = [ {
  prop: "momJobNumber",
  label: "工号"
}, {
  prop: "momPartDrawNo",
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
  momJobNumber: '',
  momPartDrawNo: '',
  month: [1],
  year: "2024",
  status: ''
})
// 表格字段配置
const Columns1 = [
  {
    label: "工号",
    prop: "momJobNumber",
  }, {
    label: "部件图号",
    prop: "momPartDrawNo",
  }, {
    label: "项目计划",
    prop: "momProjectPlan",
  },
]
const Columns2 = [{
    label: "管子公称外径(Dw)",
    prop: "momPipeNominalDw",
  }, {
    label: "管子公称壁厚(δ)",
    prop: "momPipeNominalThick",
  }, {
    label: "弯管外径(R)",
    prop: "momBendRadius",
  }, {
    label: "螺纹高度",
    prop: "momThreadHeight",
  }, {
    label: "管子公称内径(Dn)",
    prop: "momPipeNominalDn",
  },
]
const childColumns = [
  {
    label: "管子有无对接",
    prop: "momPipeDock",
    width: 100,
  }, {
    label: "管子有无弯头",
    prop: "momPipeBend",
    width: 100,
  }, {
    label: "对接通球直径",
    prop: "momDiameterDock",
  }, {
    label: "弯头通球直径",
    prop: "momDiameterBend",
  }, {
    label: "(电建规)通球直径",
    prop: "momDiameter",
  }, {
    label: "计算结果",
    prop: "momResult",
  }, {
    label: "最小通球直径",
    prop: "momMimDiameter",
  }, {
    label: "实际选用钢球",
    prop: "momSelectBall",
  },
]


// 计划下发按钮禁用
const editBtnAble = computed(() => {
  return selections.value.length !== 1;
})
const delBtnAble = computed(() => {
  return selections.value.length === 0;
})
/* ✨2.变量声明 */


let tableData = ref([])//表格
const tableData2 = ref([])//子表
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
async function loadData() {
  let query = {
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
    momJobNumber: formData.momJobNumber,
    momPartDrawNo: formData.momPartDrawNo,
    starttime: formData.year === null ? '' : formData.year,
    endtime: formData.year === null ? '' : formData.month.join(','),
    status: formData.status,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/piggingDataService/queryData', query)
  tableData.value = res.data || [];
  isPagination.value.total = res.total || 0;
  tableChildData.value = [];
  tableData2.value = [];
}

const getDetail = (row: any) => { 
  tableData2.value = row.materialSpes || [];
  tableChildData.value = [];
}
// 主表行点击
function selectChange(data: any[]) {
  selections.value = data || [];
}

//加载子表
function loadChildData(row: any) {
  tableChildData.value = row.piggingDetails || [];
}

/* ✨4.功能按钮函数 */

// 保存
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 打开编辑
function openEdit(type: number = 0) {
  if (type === 0) {
    EDIT.value.init(null);
  } else {
    EDIT.value.init(selections.value[0]);
  }
}

// 删除
function remove () { 
  const ids = selections.value.map((item: any) => item.id);
  ElMessageBox.confirm('确认删除选中行吗？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    $post(`/api/dgmompt/dgmomgl/v1.0/piggingDataService/deletedData/${ids}`, { }).then(() => {
      ElNotification({
        title: '成功',
        message: '删除成功',
        type: 'success',
        duration: 2000,
      });
      loadData();
    });
  }).catch(() => {
    console.log('取消删除');
  });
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
  height: 60%;
  position: relative;
}
.col-table-item2 {
  height: 40%;
  position: relative;
}
</style>
