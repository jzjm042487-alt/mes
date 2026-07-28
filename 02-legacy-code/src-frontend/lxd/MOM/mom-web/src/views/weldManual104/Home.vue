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
            <h4>数据列表（已选中{{selections.length}}条）<el-button link type="primary" @click="clearSelection">清空</el-button></h4>
          </div>
          <div class="fx fx-group">
            <el-button style="color: #fff;" :color="__primary" @click="openImport" size="small">导 入</el-button>
            <el-button style="color: #fff;" :color="__primary" @click="exportFile" size="small"
              :disabled="delBtnAble">导 出</el-button>
            <el-button type="danger" @click="remove" size="small" :disabled="delBtnAble">删 除</el-button>
          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData" :small="true" @selection-change="selectChange"
          :isPagination="isPagination" @handle-page-number="loadData" is-type="default" :row-click="loadChildData"
          ref="TABLE" :select-cache="true">
          <!-- 使用下划线间隔命名slot方便搜索 -->
          <template #act_slot="{ row }">
            <el-button type="primary" size="small" @click="openUpload(row)">上传</el-button>
            <el-button type="primary" @click.stop="Preview(row)" size="small" v-show="row.momfileid">查看</el-button>
            <el-button type="danger" @click.stop="deleteFile(row)" size="small" v-show="row.momfileid">删除</el-button>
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
          </div>
        </div>
        <VTable :columns="(childColumns as any)" :table-data="tableChildData" :small="true" is-type="">
        </VTable>
      </div>

    </main>

    <!-- 弹窗等 -->
    <footer>
      <VImport ref="IMPORT" impUrl="/api/dgmompt/dgmomgl/v1.0/wps/dataImport" tempUrl="/lxd/焊接工艺规程WPS模板.xlsx"
        @submit="submitForm"></VImport>
      <VPreview ref="PREVIEW"></VPreview>
      <VUpload ref="UPLOAD" impUrl="/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload" saveUrl="" @submit="saveFile"></VUpload>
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
import { ElLoading, ElMessageBox, ElNotification} from "element-plus";
import VImport from "@/components/file/VImport.vue";
import VPreview from '@/components/file/preview.vue';
import VUpload from '@/components/file/Vupload.vue';
import ExcelJS from 'exceljs';
import saveAs from 'file-saver';

/* ✨1.特殊属性 */
const IMPORT = ref<any>();
const PREVIEW = ref<any>();
const UPLOAD = ref<any>();
const TABLE = ref<any>();
// 筛选表单字段
const fieldConf = [{
  prop: "wpsnumber",
  label: "WPS编号"
},]

// 表单值
let formData = reactive({
  wpsnumber: '', // 检验编号
})
// 表格字段配置
const Columns = [
  {
    label: "WPS号",
    prop: "wpsnumber",
  }, {
    label: "版本",
    prop: "versionnumber",
  }, {
    label: "创建人",
    prop: "momcreateedit_createdby",
  }, {
    label: "创建时间",
    prop: "momcreateedit_createdon",
  }, {
    label: "更新人",
    prop: "momcreateedit_lastchangedby",
  }, {
    label: "更新时间",
    prop: "momcreateedit_lastchangedon",
  }, {
    label: "文件操作",
    prop: "act",
    slot: "act_slot",
    fixed: "right",
    width: 200,
  },
]


const childColumns = [
  {
    label: "最低预热温度要求",
    prop: "minyltemperaturerequirement",
  }, {
    label: "最低预热温度(℃)",
    prop: "maxyltemperature",
  }, {
    label: "最高层间温度(℃)",
    prop: "maxcjtemperature",
  }, {
    label: "母材厚度(mm)",
    prop: "basemetalthickness",
  }, {
    label: "后热温度(℃)",
    prop: "maxhrtemperature",
  }, {
    label: "后热时间(h)",
    prop: "maxhrtime",
  }, {
    label: "保护气",
    prop: "protectivegas",
  }, {
    label: "气体流量(l/min)",
    prop: "maxgasflowrate",
  }, {
    label: "焊层",
    prop: "weldlayer",
  }, {
    label: "焊接方法",
    prop: "weldingmethod",
  }, {
    label: "填充金属种类(焊材)",
    prop: "weldingfillermetaltype",
  }, {
    label: "填充金属种类(焊剂)",
    prop: "fluxesfillermetaltype",
  }, {
    label: "填充金属直径(mm)",
    prop: "fillermetaldiameter",
  }, {
    label: "电流极性",
    prop: "currentpolarity",
  }, {
    label: "电流(A)",
    prop: "maxcurrent",
  }, {
    label: "电压(V)",
    prop: "maxvoltage",
  }, {
    label: "焊接速度(cm/min)",
    prop: "maxweldingspeed",
  }, {
    label: "线能量(KJ/cm)",
    prop: "maxlineenergy",
  },
]


// 计划下发按钮禁用
const delBtnAble = computed(() => {
  return selections.value.length === 0;
})
/* ✨2.变量声明 */


let tableData = ref([])//表格
const tableChildData = ref<any[]>([]);//子表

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
function loadData() {
  let query = {
    startpage: isPagination.value.pageNumber,
    limitlength: isPagination.value.pageSize,
    ...formData,
  };
  $post('/api/dgmompt/dgmomgl/v1.0/wps/queryDataList', query).then((res: any) => { 
    tableData.value = res.data || [];
    tableData.value.forEach((item: any) => { item.momfileid = item.fileid || null });
    isPagination.value.total = res.count || 0;
  });
}

//加载子表
function loadChildData(row: any) {
  if (!row) return;
  clickRow.value = row;
  $post('/api/dgmompt/dgmomgl/v1.0/wps/queryDetailList', { id: row.id })
    .then((res: any) => {
      tableChildData.value = res.data || [];
    });
}


// 主表行选择
function selectChange(data: any[]) {
  selections.value = data || [];
}

// 主表清空选中
function clearSelection() {
  TABLE.value.clearSelection();
  TABLE.value.clearSelectCache();
}
/* ✨4.功能按钮函数 */

// 提交查询表单
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 预览
function Preview(row: any) {
  PREVIEW.value.init(row.momfileid);
}

// 删除
function remove() {
  const ids = selections.value.map((item: any) => item.id).join(',');
  ElMessageBox.confirm('确认删除选中行吗？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    $post(`/api/dgmompt/dgmomgl/v1.0/wps/deleteWps`, { ids }).then(() => {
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

// 打开导入
const openImport = () => {
  IMPORT.value.init()
}

// 上传文件
function openUpload(row: any) {
  UPLOAD.value.init(row);
}
// 保存文件
function saveFile(data: any) {
  $post('/api/dgmompt/dgmomgl/v1.0/wps/addFile', data).then(() => {
    ElNotification.success("保存成功！");
    if (data.momfileid) {
      $post('/api/dgmompt/dgmomgl/v1.0/wps/deleteFile', { id: data.momfileid }, false).then(() => {
        ElNotification.success("已自动删除旧文件!");
      });
    }
    loadData();
  });
}

// 删除文件
function deleteFile(row: any) {
  ElMessageBox.confirm('确认删除该文件吗？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    $post('/api/dgmompt/dgmomgl/v1.0/wps/deleteFile', { id: row.id }).then(() => {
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

// 导出
async function exportFile() {
  const ids = selections.value.map((item: any) => item.id).join(',')
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/wps/dataExport', { ids });
  if (res.data) {
    const loadingService = ElLoading.service({
      lock: true,
      text: '正在导出数据，请稍后...',
    });
    // 添加数据
    if (res.data) {
      const workbook = new ExcelJS.Workbook();
      const worksheet = workbook.addWorksheet('Data');
      
      worksheet.properties.defaultRowHeight = 15;
      worksheet.properties.defaultColWidth = 20;
      // 添加表头（将childColumns和Columns合并，并将字段名映射到excel表头）
      const head = childColumns.map((item: any) => item.label);
      head.unshift("WPS号");
      head.push("版本");
      head.push("创建人");
      head.push("创建时间");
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
      res.data.forEach((item: any) => { 
        worksheet.addRow([item.wpsnumber, item.minyltemperaturerequirement, item.minyltemperature, item.maxcjtemperature, item.basemetalthickness, item.minhrtemperature,
          item.maxhrtemperature, item.minhrtime, item.maxhrtime, item.protectivegas, item.mingasflowrate, item.maxgasflowrate, item.weldlayer, item.weldingmethod,
          item.weldingfillermetaltype, item.fluxesfillermetaltype, item.fillermetaldiameter, item.currentpolarity, item.mincurrent, item.maxcurrent, item.minvoltage,
          item.maxvoltage, item.minweldingspeed,item.maxweldingspeed, item.minlineenergy, item.maxlineenergy, item.versionnumber, item.momcreateedit_createdby, item.momcreateedit_createdon
          ]);        
      });
      loadingService.setText('正在下载，请稍后...');
      const blob = await workbook.xlsx.writeBuffer();
      saveAs(new Blob([blob]), '焊接工艺规程导出.xlsx');
    }
    
    loadingService.close();
  }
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
</style>
