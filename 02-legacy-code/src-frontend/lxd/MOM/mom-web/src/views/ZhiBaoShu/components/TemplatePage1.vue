<template>
  <div class="zhibaoshu-wrapper" :id="elementId">
    <!-- 表格 -->
    <table class="zhibaoshu-table">
      <!-- 表头行 - 合并单元格 -->
      <thead>
        <tr class="header-row">
          <th colspan="5">
            <div class="header-cell">
              <div class="header-left">
                <div class="title-cn">二、主要受压元件原材料</div>
                <div class="title-en">MAIN PRESSURE RAW MATERIALS</div>
              </div>
              <div class="header-right">
                <div class="info-row">产品编号：<span class="info-value">{{ props.productNo || '——' }}</span></div>
                <div class="info-row">产品图号：<span class="info-value">{{ props.drawingNo || '——' }}</span></div>
              </div>
            </div>
          </th>
        </tr>
      </thead>

      <!-- 列标题行 -->
      <thead>
        <tr class="column-header-row">
          <th>
            <div class="cell-content">
              <span class="cn">零件名称</span>
              <span class="en">PART NAME</span>
            </div>
          </th>
          <th>
            <div class="cell-content">
              <span class="cn">零件图号</span>
              <span class="en">DRAWING NO.</span>
            </div>
          </th>
          <th>
            <div class="cell-content">
              <span class="cn">牌号/规格</span>
              <span class="en">MATERIALS /SIZE</span>
            </div>
          </th>
          <th>
            <div class="cell-content">
              <span class="cn">检验编号</span>
              <span class="en">R.I. NO.</span>
            </div>
          </th>
          <th>
            <div class="cell-content">
              <span class="cn">代用单号</span>
              <span class="en">MSF. NO.</span>
            </div>
          </th>
        </tr>
      </thead>

      <!-- 数据行 -->
      <tbody>
        <tr v-for="row in tableData" :key="row.key" class="data-row">
          <td>
            <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_partName'] }}</span>
            <el-input
              v-else
              class="zhibaoshu-table-input"
              type="textarea"
              autosize
              v-model="formData[row.key + '_partName']"
              :disabled="disabled"
              placeholder=""
              @input="handleInput(row.key + '_partName')"
            />
          </td>
          <td>
            <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_drawingNo'] }}</span>
            <el-input
              v-else
              class="zhibaoshu-table-input"
              type="textarea"
              autosize
              v-model="formData[row.key + '_drawingNo']"
              :disabled="disabled"
              placeholder=""
              @input="handleInput(row.key + '_drawingNo')"
            />
          </td>
          <td>
            <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_material'] }}</span>
            <el-input
              v-else
              class="zhibaoshu-table-input"
              type="textarea"
              autosize
              v-model="formData[row.key + '_material']"
              :disabled="disabled"
              placeholder=""
              @input="handleInput(row.key + '_material')"
            />
          </td>
          <td class="editable-cell" :class="{ 'is-empty': !formData[row.key] }">
            <span v-if="props.isPreview" class="preview-text">{{ formData[row.key] }}</span>
            <el-input
              v-else
              class="zhibaoshu-table-input"
              type="textarea"
              autosize
              v-model="formData[row.key]"
              :disabled="disabled"
              placeholder=""
              @input="handleInput(row.key)"
            />
          </td>
          <td class="last-cell">
            <!-- 操作图标，预览模式下隐藏 -->
            <div v-if="!props.isPreview" class="operation-icon">
              <el-icon color="red" title="删除" @click="handleDeleteRow(tableData.indexOf(row))"><Delete /></el-icon>
              <el-icon color="#409eff" class="top-icon" title="在上一行插入" @click="handleInsertRowAbove(tableData.indexOf(row))"><CirclePlus /></el-icon>
              <el-icon color="#67c23a" class="btm-icon" title="在下一行插入" @click="handleInsertRowBelow(tableData.indexOf(row))"><CirclePlus /></el-icon>
            </div>
            <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_msfNo'] }}</span>
            <el-input
              v-else
              class="zhibaoshu-table-input"
              type="textarea"
              autosize
              v-model="formData[row.key + '_msfNo']"
              :disabled="disabled"
              placeholder=""
              @input="handleInput(row.key + '_msfNo')"
            />
          </td>
        </tr>
      </tbody>

      <!-- 注脚行 -->
      <tfoot>
        <tr class="footer-row">
          <td colspan="5">
            <div class="footer-cell">
              <span class="cn">注：材料数据见附件</span>
              <span class="en">REMARKS: THE MATERIAL DATA REFERS TO THE ATTACHMENT</span>
            </div>
          </td>
        </tr>
      </tfoot>
    </table>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, watch, nextTick } from 'vue';
import type { ZhiBaoRow } from '../types/zhibao';
import { ElMessageBox, ElNotification } from 'element-plus';
import { $put } from '@/utils/request';

interface Props {
  modelValue: Record<string, string>;
  disabled?: boolean;
  elementId?: string;
  tableData?: ZhiBaoRow[];
  productNo?: string;
  drawingNo?: string;
  isPreview?: boolean;
}

interface Emits {
  (e: 'update:modelValue', value: Record<string, string>): void;
  (e: 'update:tableData', value: any[]): void;
}

const props = withDefaults(defineProps<Props>(), {
  disabled: false,
  elementId: 'zhibaoshu-table',
  modelValue: () => ({}),
  tableData: () => [],
  productNo: '',
  drawingNo: '',
  isPreview: false,
});

const emit = defineEmits<Emits>();

// 表格数据（改为 ref，支持增删行）
const tableData = ref<ZhiBaoRow[]>([]);

// 初始化或刷新表格数据
const refreshTableData = () => {
  // 先清空 formData，避免残留旧数据
  Object.keys(formData).forEach(key => delete formData[key]);

  if (props.tableData && props.tableData.length > 0) {
    tableData.value = props.tableData.map((item: any, index: number) => ({
      key: `row_${index}`,
      partName: item.componentName || '',
      drawingNo: item.componentDrawing || '',
      material: item.gradeSpec || '',
      msfNo: item.substituteNumber || '',
      inspectionNumber: item.inspectionNumber || '',
      id: item.id || '',
    }));
  } else {
    tableData.value = [{
      key: 'row_0',
      partName: '',
      drawingNo: '',
      material: '',
      msfNo: '',
      inspectionNumber: '',
    }];
  }
  // 初始化表单字段
  initFormData();
};

// 生成下一个唯一 key
const genNextKey = () => {
  const keys = tableData.value.map(r => parseInt(r.key.replace('row_', '')));
  return 'row_' + (keys.length > 0 ? Math.max(...keys) + 1 : 0);
};

// 新增一行（追加到最后）
const handleAddRow = () => {
  const newKey = genNextKey();
  tableData.value.push({
    key: newKey,
    partName: '',
    drawingNo: '',
    material: '',
    msfNo: '',
    inspectionNumber: '',
  });
  nextTick(() => initFormData());
};

// 在指定行前插入一行
const handleInsertRowAbove = (rowIndex: number) => {
  const newKey = genNextKey();
  tableData.value.splice(rowIndex, 0, {
    key: newKey,
    partName: '',
    drawingNo: '',
    material: '',
    msfNo: '',
    inspectionNumber: '',
  });
  nextTick(() => initFormData());
};

// 在指定行后插入一行
const handleInsertRowBelow = (rowIndex: number) => {
  const newKey = genNextKey();
  tableData.value.splice(rowIndex + 1, 0, {
    key: newKey,
    partName: '',
    drawingNo: '',
    material: '',
    msfNo: '',
    inspectionNumber: '',
  });
  nextTick(() => initFormData());
};

// 删除指定行
const handleDeleteRow = (rowIndex: number) => {
  // 如果有id就提示，并用接口删除，没有id就直接删除
  if (tableData.value.length <= 1) return;
  const row = tableData.value[rowIndex];
  if (row.id) {
    ElMessageBox.confirm('是否确认删除选中行？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      // 删除
      $put(`/api/dgmompt/dgmomgl/v1.0/qcguaranteepmpage_frm/service/delete/${row.id}`, {})
      .then(() => {
        ElNotification.success('删除成功');
        tableData.value.splice(rowIndex, 1);
        // 清理该行的表单数据（用精确前缀匹配，避免误删 row_1 当成 row_0）
        Object.keys(formData).forEach(key => {
          const prefix = row.key + '_';
          const isInspection = key === row.key;
          if (key.startsWith(prefix) || isInspection) {
            delete formData[key];
          }
        });
        emit('update:modelValue', { ...formData });
      }).catch(() => { });
    }).catch(() => { });
  } else {
    tableData.value.splice(rowIndex, 1);
    // 清理该行的表单数据（用精确前缀匹配，避免误删 row_1 当成 row_0）
    Object.keys(formData).forEach(key => {
      const prefix = row.key + '_';
      const isInspection = key === row.key;
      if (key.startsWith(prefix) || isInspection) {
        delete formData[key];
      }
    });
    emit('update:modelValue', { ...formData });
  }
};

// 表单数据（检验编号可编辑）
const formData = reactive<Record<string, string>>({
});

// 初始化表单字段
const initFormData = () => {
  tableData.value.forEach((row) => {
    if (!row.key) return;
    formData[row.key + '_partName'] = row.partName ?? '';
    formData[row.key + '_drawingNo'] = row.drawingNo ?? '';
    formData[row.key + '_material'] = row.material ?? '';
    formData[row.key] = row.inspectionNumber ?? '';
    formData[row.key + '_msfNo'] = row.msfNo ?? '';
  });
};

// 监听 props.tableData 变化，重新初始化表格
watch(
  () => props.tableData,
  () => {
    refreshTableData();
  },
  { immediate: true }
);

// 监听外部modelValue变化
watch(
  () => props.modelValue,
  (newVal) => {
    if (newVal) {
      Object.keys(newVal).forEach((key) => {
        formData[key] = newVal[key] || '';
      });
    }
  },
  { immediate: true, deep: true }
);

const handleInput = (key: string) => {
  emit('update:modelValue', { ...formData });
  emit('update:tableData', tableData.value.map(r => ({
    componentName: r.partName,
    componentDrawing: r.drawingNo,
    gradeSpec: r.material,
    inspectionNumber: formData[r.key] ?? '',
    substituteNumber: r.msfNo,
  })));
};

// 暴露方法供外部调用
defineExpose({
  getFormData: () => ({ ...formData }),
  setFormData: (data: Record<string, string>) => {
    Object.keys(data).forEach((key) => {
      if (key in formData) {
        formData[key] = data[key];
      }
    });
  },
  resetForm: () => {
    Object.keys(formData).forEach((key) => {
      formData[key] = '';
    });
  },
  // 获取该模板的默认字段定义（供Home.vue动态生成表单结构）
  getDefaultFields: () => ({ ...formData }),
  // 新增一行
  addRow: () => handleAddRow(),
  // 获取按视觉顺序的行数据（供保存时按正确顺序序列化）
  getTableData: () => [...tableData.value],
});
</script>

<style scoped lang="scss">
.zhibaoshu-wrapper {
  width: 794px;
  margin: 0 auto;
  font-family: "宋体", "Microsoft YaHei", serif;
  color: #000;
  background: #fff;
  box-sizing: border-box;
}

.zhibaoshu-table {
  width: 100%;
  border-collapse: collapse;
  table-layout: fixed;
  border: 1px solid #000;

  th,
  td {
    border: 1px solid #000;
    padding: 0;
    vertical-align: middle;
    text-align: left;
  }

  // 表头行样式
  .header-row {
    th {
      border-top: 2px solid #000;
      border-bottom: 2px solid #000;
      background: #fff;
    }
  }

  .header-cell {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 6px 10px;
    width: 100%;
  }

  .header-left {
    display: flex;
    flex-direction: column;
    justify-content: center;
  }

  .title-cn {
    font-size: 16px;
    font-weight: bold;
    font-family: "宋体", serif;
    line-height: 1.4;
  }

  .title-en {
    font-size: 11px;
    font-family: "Times New Roman", serif;
    letter-spacing: 1px;
    color: #333;
    line-height: 1.4;
  }

  .header-right {
    font-size: 13px;
    font-family: "宋体", serif;
    display: flex;
    flex-direction: column;
    justify-content: center;
    text-align: left;
  }

  .info-row {
    line-height: 1.4;
  }

  .info-separator {
    display: none;
  }

  // 列标题行
  .column-header-row {
    th {
      border-top: 1px solid #000;
      background: #f5f5f5;
    }
  }

  .cell-content {
    display: flex;
    flex-direction: column;
    align-items: center;
    padding: 4px 2px;
    line-height: 1.4;
  }

  .cn {
    font-size: 12px;
    font-family: "宋体", serif;
  }

  .en {
    font-size: 9px;
    font-family: "Times New Roman", serif;
    color: #333;
  }

  // 数据行
  tbody tr {
    td {
      height: 28px;
      padding: 2px 4px;
      font-size: 12px;
      line-height: 24px;

      &:first-child {
        text-align: left;
        padding-left: 6px;
      }

      &:nth-child(2) {
        text-align: left;
      }

      &:nth-child(3) {
        text-align: left;
        font-family: "Times New Roman", serif;
      }

      &:nth-child(4) {
        text-align: center;
      }

      &:last-child {
        text-align: center;
        font-size: 11px;
      }
    }

    &:nth-child(odd) {
      background: #fff;
    }

    &:nth-child(even) {
      background: #fafafa;
    }
  }

  .data-row {
    font-family: "Times New Roman";
  }

  // 可编辑单元格
  .editable-cell {
    position: relative;
    padding: 2px 4px;

    &.is-empty {
      background: transparent;
    }
  }

  // 空行样式
  tr:has(.empty) td {
    background: #fff;
  }

  // 注脚行
  .footer-row {
    td {
      border-top: 1px solid #000;
      border-bottom: 2px solid #000;
      background: #fff;
    }
  }

  .footer-cell {
    padding: 6px 10px;
    display: flex;
    flex-direction: column;
    font-size: 11px;
    font-family: "宋体", serif;
    .en {
      font-family: "Times New Roman", serif;
    }
  }

  .preview-text {
    white-space: pre-wrap;
  }

  // 每一项数据的最后格子
  .last-cell {
    position: relative;
    .operation-icon {
      position: absolute;
      right: -60px;
      top: 0;
      height: 100%;
      display: flex;
      align-items: center;
      gap: 6px;
      .el-icon {
        opacity: 0.8;
        font-size: 14px;
        cursor: pointer;
        &.top-icon {
          border-top: 1px solid #409EFF;
        }
        &.btm-icon {
          border-bottom: 1px solid #67c23a;
        }
      }
    }
  }
}
</style>
