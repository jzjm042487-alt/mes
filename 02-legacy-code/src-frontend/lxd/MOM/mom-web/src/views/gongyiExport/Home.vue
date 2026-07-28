<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>数据列表</h4>
        </div>
        <div class="fx fx-group">
          <el-upload
            ref="upload"
            class="upload-demo"
            action="/api/dgmompt/dgmomgl/v1.0/processDataExportService/importProcessData"
            :limit="1"
            :on-exceed="handleExceed"
            :auto-upload="true"
            accept=".xls,.xlsx"
            :show-file-list="false"
            :before-upload="handleBeforeUpload"
            :on-success="handleSuccess"
          >
            <template #trigger>
              <el-button type="primary" size="small" :color="__primary" style="color: #fff;" :loading="importLoadings">导入Excel</el-button>
            </template>
            <el-button type="primary" size="small" @click="loadData()" :color="__primary" style="color: #fff;margin: 0 0 5px 14px ;" :disabled="tableData.length === 0">全部导出</el-button>
          </el-upload>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" @selection-change="selectChange" :small="true"
        is-type="radio" >
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #action_slot="{ row }">
          <el-button type="primary" size="small" @click="loadData(row)" :disabled="row.momStatus !== '1'">导出</el-button>
        </template>
        <template #type_slot="{ row }">
          <el-tag type="success" v-if="row.momStatus == 1" effect="dark">是</el-tag>
          <el-tag type="info" v-else effect="dark">否</el-tag>
        </template>

      </VTable>

    </main>

    <!-- 弹窗等 -->
    <footer>
      
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { ref, onMounted, } from "vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { Theme } from "@/utils/tool";
const { __primary } = Theme;
import { ElLoading, genFileId } from 'element-plus'
import type { UploadInstance, UploadProps, UploadRawFile } from 'element-plus'
import ExcelJS from 'exceljs';
import saveAs from 'file-saver';

/* ✨1.特殊属性 */

// 表格字段配置
const Columns = [
  {
    label: "（最新）部件图号",
    prop: "momPartDrawNo",
  }, {
    label: "零件图号",
    prop: "momCompDrawNo",
  }, {
    label: "是否有工艺数据",
    prop: "momStatus",
    slot: "type_slot",
  }, {
    label: "操作",
    prop: "action",
    slot: "action_slot",
  },
]

/* ✨2.变量声明 */


// 文件导入
const upload = ref<UploadInstance>();
const importLoadings = ref(false);
const handleBeforeUpload = (file: UploadRawFile) => {
  importLoadings.value = true;
  return true;
}
const handleSuccess = (res: any) => {
  importLoadings.value = false;
  tableData.value = res.data.processDataList || [];
}


//表格
let tableData = ref([])
// 表格选择
let selections = ref<any[]>([]);
/* ✨3.事件函数 */

//加载数据
async function loadData(row?: any) {
  const query = row? [row] : tableData.value
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/processDataExportService/queryProcessDataDetail', { processDataList: query });
  if (res.data) {
    const loadingService = ElLoading.service({
      lock: true,
      text: '正在导出数据，请稍后...',
    });
    // 添加数据
    for (const name in res.data) {
      const workbook = new ExcelJS.Workbook();
      const worksheet = workbook.addWorksheet('Data');
      
      worksheet.properties.defaultRowHeight = 15;
      worksheet.properties.defaultColWidth = 20;
      // 添加表头
      worksheet.addRow(['工序序号', '工序编码', '工序名称' , '工序内容', '支撑文件及焊材', '工装', '设备', '控制点', '单件工时', '准结工时', '合计工时']);
      const cellname = ['A1','B1','C1','D1','E1','F1','G1','H1','I1','J1','K1'];
      const headstyle = {
        type: 'pattern',
        pattern: 'solid',
        fgColor: { argb: 'FFC0000' },
      }
      cellname.forEach((cell, index) => {
        worksheet.getCell(cell).fill = headstyle;
      });
      
      if (Object.prototype.hasOwnProperty.call(res.data, name)) {
        const arr = res.data[name];
        arr.forEach((item:any) => {
          worksheet.addRow([item.momprocedurenumber, item.momprocedurecode, item.momprocedurename, item.momprocedurecontent, item.momzcwjandhc, item.momgz,
           item.momsb, item.momqualitypoint, item.momdjmanhour, item.momzjmanhour, item.momhjmanhour
          ]);
        });
      }
      loadingService.setText('正在下载'+name+'，请稍后...');
      const blob = await workbook.xlsx.writeBuffer();
      saveAs(new Blob([blob]), name+'.xlsx');
    }

    loadingService.close();
  }
}
// 多选
function selectChange(row: any) {
  selections.value = row;
}


const handleExceed: UploadProps['onExceed'] = (files) => {
  upload.value!.clearFiles()
  const file = files[0] as UploadRawFile
  file.uid = genFileId()
  upload.value!.handleStart(file)
}


/* ✨4.功能按钮函数 */


/* ✨5.默认执行函数 */

onMounted(() => {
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
