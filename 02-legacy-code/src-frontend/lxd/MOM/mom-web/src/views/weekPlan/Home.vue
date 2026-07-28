<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #time_range>
          <el-date-picker v-model="formData.datatime" type="daterange" unlink-panels range-separator="到"
            start-placeholder="开始日期" end-placeholder="结束日期" :shortcuts="shortcuts" />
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
            <h4>计划列表（已选中{{selections.length}}条）<el-button link type="primary" @click="clearSelection">清空</el-button></h4>
          </div>
          <div class="fx fx-group">
            <el-button style="color: #fff;" :color="__primary" @click="openImport">导 入</el-button>
            <el-button style="color: #fff;" :color="__primary" @click="exportFile" :disabled="planBtnAble">导 出</el-button>
            <el-button style="color: #fff;" :color="__primary" @click="openEdit" class="item">计划编制</el-button>
            <el-button type="danger" @click="remove" :disabled="planBtnAble">删除</el-button>
            <el-button type="primary" @click="edit" :disabled="planBtnAble">编辑</el-button>
          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData" @selection-change="selectChange" :small="true"
          :isPagination="isPagination" @handlePageNumber="loadData" is-type="default" :select-cache="true" ref="TABLE" >
          <!-- 使用下划线间隔命名slot方便搜索 -->
        </VTable>
      </div>

    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit @submit="submitForm" ref="EDIT"></Edit>
      <VImport ref="IMPORT" impUrl="/api/dgmompt/dgmomgl/v1.0/weeklyPlanPreparationService106/importWeeklyPlan" tempUrl="/lxd/周计划导入模板.xlsx"
      @submit="importSave"></VImport>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, computed, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { getTheme, parseTime, shortcuts } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import Edit from "./component/Edit.vue";
import { ElLoading, ElMessage, ElMessageBox } from "element-plus";
import ExcelJS from 'exceljs';
import saveAs from 'file-saver';
import VImport from "@/components/file/VImport.vue";

/* ✨1.特殊属性 */
const EDIT = ref();
const TABLE = ref<any>();
const IMPORT = ref();
// 筛选表单字段
const fieldConf = [{
  prop: "momJobNumber",
  label: "工号"
}, {
  prop: "momPartDrawNo",
  label: "部件图号"
}, {
  prop: "datatime",
  label: "计划时间",
  slot: "time_range",
  span: 8,
},]

// 表单值
let formData = reactive({
  "momJobNumber": "", // 工号
  "momPartDrawNo": "", // 部件图号
  "momCompDrawNo": "", // 零件图号
  "processName": "", // 工序
  datatime:[]
})
// 表格字段配置
const Columns = [
  {
    label: "项目名称",
    prop: "momProjectName",
  },{
    label: "工号",
    prop: "momJobNumber",
  }, {
    label: "部件图号",
    prop: "momPartDrawNo",
  }, {
    label: "部件名称",
    prop: "momPartName",
  }, {
    label: "数量",
    prop: "momCompleteQty",
    width: 100,
  }, {
    label: "总重量",
    prop: "momSumWeight",
  }, {
    label: "周计划内容",
    prop: "momPlanContent",
  }, {
    label: "周次",
    prop: "momWeek",
  },  {
    label: "序号",
    prop: "momSerialNumber",
    width: 100,
  }, {
    label: "备注",
    prop: "momRemark",
  }, {
    label: "零件数量",
    prop: "momPartQty",
  },  {
    label: "零件完成数量",
    prop: "momPartCompleteQty",
  }, {
    label: "零件完成百分比",
    prop: "roti",
  },  {
    label: "装配件任务量",
    prop: "momAssemblyQty",
  },  {
    label: "装配件任务完成量",
    prop: "momAssemblyCompleteQty",
  }, {
    label: "装配件任务完成比",
    prop: "zroti",
  },{
    label: "计划时间",
    prop: "momPlanEndTime",
    width: 200
  },
]


// 按钮禁用
const planBtnAble = computed(() => { 
  return selections.value.length === 0;
});
/* ✨2.变量声明 */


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
async function loadData() {
  let query = {
    ...formData,
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
    startTime: formData.datatime[0] ? parseTime(formData.datatime[0]) :'' ,
    endTime: formData.datatime[1] ? parseTime(formData.datatime[1]) :'',
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/weeklyPlanPreparationService106/getWeeklyPlanIndexData', query)
  tableData.value = res.data || [];
  tableData.value.forEach((item: any) => {
    item.roti = (item.momPartCompleteQty / item.momPartQty * 100 || 0).toFixed(2) + "%";
    item.zroti = (item.momAssemblyCompleteQty / item.momAssemblyQty * 100 || 0).toFixed(2) + "%";
  });
  isPagination.value.total = res.total || 0;
  tableChildData.value = [];
}

// 打开导入
const openImport = () => {
  IMPORT.value.init()
}

// 导入保存的结果
function importSave(res: any) {
  if (res.data) {
    EDIT.value.init(2, res.data);
  }
}


// 导出
async function exportFile() {
  if (selections.value.length) {
    const loadingService = ElLoading.service({
      lock: true,
      text: '正在导出数据，请稍后...',
    });
    // 添加数据
    const workbook = new ExcelJS.Workbook();
    const worksheet = workbook.addWorksheet('Data');
    
    worksheet.properties.defaultRowHeight = 15;
    worksheet.properties.defaultColWidth = 20;
    // 添加表头（将Columns字段名映射到excel表头）
    const head = Columns.map((item: any) => { 
      return item.label;
    }).slice(0, 10);
    worksheet.addRow(head);
    const cellname = ['A1','B1','C1','D1','E1','F1','G1','H1','I1','J1','K1','L1','M1','N1','O1','P1','Q1','R1','S1','T1','U1','V1','W1','X1','Y1','Z1'];
    const headstyle = {
      type: 'pattern',
      pattern: 'solid',
      fgColor: { argb: 'FFC0C0C0' },
    }
    cellname.forEach((cell, index) => {
      worksheet.getCell(cell).fill = headstyle;
    });     
    selections.value.forEach((item: any) => { 
      const valConf = Columns.slice(0, 10).map((conf: any) => { 
        return item[conf.prop];
      });
      worksheet.addRow(valConf);        
    });
    loadingService.setText('正在下载，请稍后...');
    const blob = await workbook.xlsx.writeBuffer();
    saveAs(new Blob([blob]), '106周计划导出.xlsx');
    
    loadingService.close();
  }
}

// 删除
function remove(row: any) { 
  ElMessageBox.confirm("确认删除该计划？", "提示", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning",
  }).then(() => {
    $post(`/api/dgmompt/dgmomgl/v1.0/weeklyPlanPreparationService106/deleteWeeklyPlan/${selections.value.map((item: any) => item.id).join(",")}`, {})
      .then(() => { 
        ElMessage.success("删除成功");
        loadData();
      })
  }).catch(() => {
    console.log("取消删除");
  });
}

// 编辑
function edit() { 
  EDIT.value.init(0, selections.value);
}

// 主表清空选中
function clearSelection() {
  TABLE.value.clearSelection();
  TABLE.value.clearSelectCache();
}

// 主表行点击
function selectChange(data: any) {
  selections.value = data;
}
/* ✨4.功能按钮函数 */

// 查询
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 打开编辑
function openEdit() {
  EDIT.value.init(1);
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
  height: 100%;
  position: relative;
}
</style>
