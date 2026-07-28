<template>
  <el-dialog v-model="visible" title="汇总结果" width="80%" top="5vh" :before-close="reset">
    <el-divider style="margin: 0 0 10px 0;"></el-divider>

    <div class="fx fx-col" style="height: 70vh;">

      <VTable :table-data="tableData" :columns="columnsInfo" is-type="radio" style="padding: 10px 0;"
        >
      </VTable>
    </div>

    <template #footer>
      <div class="fx-c-c">
        <el-button type="" @click="reset">关 闭</el-button>
        <el-button type="primary" @click="exportExcel">导出Excel</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { ref } from 'vue';
import VTable from "@/components/table/index.vue";
import { deepClone } from '@/utils/tool';
import ExcelJS from 'exceljs';
import saveAs from 'file-saver';

/* ✨ 1.特殊属性 */

/* ✨ 2.变量声明 */
const visible = ref(false);

const tableData = ref<any[]>([]);
// 字段信息
const columnsInfo = [{
  prop: "momjobnumber",
  label: "工号",
},{
  prop: "mompartdrawingno",
  label: "部件图号",
  width: 166,
}, {
  prop: "mommaterial",
  label: "材质",
}, {
  prop: "momspecification",
  label: "规格",
}, {
  prop: "momdesignnumber",
  label: "数量",
}, {
  prop: "length",
  label: "长度",
}, {
  prop: "mommergelength",
  label: "合并长度",
},]


/* ✨ 3.函数声明 */

// 初始化
function init(arr: any[]) {
  tableData.value = deepClone(arr);
  tableData.value.forEach(item => {
    item.mommergenumber = item.momdesignnumber;
  });
  visible.value = true;
}

async function exportExcel() {
  const workbook = new ExcelJS.Workbook();
  const worksheet = workbook.addWorksheet('Data');

  // 添加表头
  worksheet.addRow(['工号', '部件图号', '材质', '规格', '数量' , '长度', '合并长度']);
  
  // 添加数据
  tableData.value.forEach((item:any) => {
    worksheet.addRow([item.momjobnumber, item.mompartdrawingno, item.mommaterial, item.momspecification, item.momdesignnumber, item.length, item.mommergelength]);
  });

  const blob = await workbook.xlsx.writeBuffer();
  saveAs(new Blob([blob]), '料单长度合并结果.xlsx');
}

/* ✨ 4.事件声明 */
const reset = () => {
  tableData.value = [];
  visible.value = false;
}
/* ✨ 5.方法声明 */

defineExpose({
  init,
})
</script>

<style lang="scss" scoped>
.nav {
  display: flex;

  .nav-list {
    // 禁止换行
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
    list-style: none;

    &>li {
      padding-right: 14px;
    }
  }

}
</style>