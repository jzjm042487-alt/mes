<template>
  <div class="zhibaoshu-wrapper" :id="elementId">
    <!-- 表格 -->
    <table class="zhibaoshu-table">
      <!-- 表头行 -->
      <thead>
        <tr class="header-row">
          <th colspan="6">
            <div class="header-cell">
              <div class="header-left">
                <div class="title-cn">八、焊接 WELDING</div>
                <div class="title-en">WELDING</div>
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
              <span class="cn">焊缝编号或部位</span>
              <span class="en">WELD NO.</span>
            </div>
          </th>
          <th>
            <div class="cell-content">
              <span class="cn">焊接种类</span>
              <span class="en">WELDING PROCESS</span>
            </div>
          </th>
          <th>
            <div class="cell-content">
              <span class="cn">焊工代号</span>
              <span class="en">WELDER NO.</span>
            </div>
          </th>
          <th>
            <div class="cell-content">
              <span class="cn">焊接材料牌号</span>
              <span class="en">WELDING MATERIAL</span>
              <span class="en">（FILLER MATERIAL）</span>
            </div>
          </th>
          <th>
            <div class="cell-content">
              <span class="cn">焊接工艺</span>
              <span class="en">WPS NO.</span>
            </div>
          </th>
          <th>
            <div class="cell-content">
              <span class="cn">施焊日期</span>
              <span class="en">OPERATION DATE</span>
            </div>
          </th>
        </tr>
      </thead>

      <!-- 数据行 -->
      <tbody>
        <tr v-for="row in tableData" :key="row.key" class="data-row">
          <td class="editable-cell" :class="{ 'is-empty': !formData[row.key + '_weldingLocation'] }">
            <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_weldingLocation'] }}</span>
            <el-input
              v-else
              class="zhibaoshu-table-input"
              type="textarea"
              autosize
              v-model="formData[row.key + '_weldingLocation']"
              :disabled="disabled"
              placeholder=""
              @input="handleInput(row.key + '_weldingLocation')"
            />
          </td>
          <td class="editable-cell" :class="{ 'is-empty': !formData[row.key + '_weldingTypes'] }">
            <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_weldingTypes'] }}</span>
            <el-input
              v-else
              class="zhibaoshu-table-input"
              type="textarea"
              autosize
              v-model="formData[row.key + '_weldingTypes']"
              :disabled="disabled"
              placeholder=""
              @input="handleInput(row.key + '_weldingTypes')"
            />
          </td>
          <td class="editable-cell" :class="{ 'is-empty': !formData[row.key + '_welderCode'] }">
            <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_welderCode'] }}</span>
            <el-input
              v-else
              class="zhibaoshu-table-input"
              type="textarea"
              autosize
              v-model="formData[row.key + '_welderCode']"
              :disabled="disabled"
              placeholder=""
              @input="handleInput(row.key + '_welderCode')"
            />
          </td>
          <td class="editable-cell" :class="{ 'is-empty': !formData[row.key + '_weldingGrade'] }">
            <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_weldingGrade'] }}</span>
            <el-input
              v-else
              class="zhibaoshu-table-input"
              type="textarea"
              autosize
              v-model="formData[row.key + '_weldingGrade']"
              :disabled="disabled"
              placeholder=""
              @input="handleInput(row.key + '_weldingGrade')"
            />
          </td>
          <td class="editable-cell" :class="{ 'is-empty': !formData[row.key + '_weldingProcess'] }">
            <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_weldingProcess'] }}</span>
            <el-input
              v-else
              class="zhibaoshu-table-input"
              type="textarea"
              autosize
              v-model="formData[row.key + '_weldingProcess']"
              :disabled="disabled"
              placeholder=""
              @input="handleInput(row.key + '_weldingProcess')"
            />
          </td>
          <td class="editable-cell last-cell" :class="{ 'is-empty': !formData[row.key + '_weldingDate'] }">
            <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_weldingDate'] }}</span>
            <el-input
              v-else
              class="zhibaoshu-table-input"
              type="textarea"
              autosize
              v-model="formData[row.key + '_weldingDate']"
              :disabled="disabled"
              placeholder=""
              @input="handleInput(row.key + '_weldingDate')"
            />
            <!-- 操作图标，预览模式下隐藏 -->
            <div v-if="!props.isPreview" class="operation-icon">
              <el-icon color="red" title="删除" @click="handleDeleteRow(tableData.indexOf(row))"><Delete /></el-icon>
              <el-icon color="#409eff" class="top-icon" title="在上一行插入" @click="handleInsertRowAbove(tableData.indexOf(row))"><CirclePlus /></el-icon>
              <el-icon color="#67c23a" class="btm-icon" title="在下一行插入" @click="handleInsertRowBelow(tableData.indexOf(row))"><CirclePlus /></el-icon>
            </div>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup lang="ts">
import { $put } from '@/utils/request';
import { ElMessageBox, ElNotification } from 'element-plus';
import { ref, reactive, watch, nextTick } from 'vue';

interface WeldingRow {
  key: string;
  weldingLocation: string;
  weldingTypes: string;
  welderCode?: string;
  weldingGrade: string;
  weldingProcess?: string;
  weldingDate?: string;
  id?: string;
}

interface Props {
  modelValue: Record<string, string>;
  disabled?: boolean;
  elementId?: string;
  tableData?: WeldingRow[];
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
  elementId: 'zhibaoshu-table-10',
  tableData: () => [],
  modelValue: () => ({}),
  productNo: '',
  drawingNo: '',
  isPreview: false,
});

const emit = defineEmits<Emits>();

// 表格数据（改为 ref，支持增删行）
const tableData = ref<WeldingRow[]>([]);

// 初始化或刷新表格数据
const refreshTableData = () => {
  // 先清空 formData，避免残留旧数据
  Object.keys(formData).forEach(key => delete formData[key]);

  if (props.tableData && props.tableData.length > 0) { 
    tableData.value = props.tableData.map((item: any, index: number) => ({
      key: `row_${index}`,
      weldingLocation: item.weldingLocation || '',
      weldingTypes: item.weldingTypes || '',
      welderCode: item.welderCode || '',
      weldingGrade: item.weldingGrade || '',
      weldingProcess: item.weldingProcess || '',
      weldingDate: item.weldingDate || '',
      id: item.id || '',
    }))
  } else { 
    tableData.value = [{
      key: 'row_0',
      weldingLocation: '',
      weldingTypes: '',
      welderCode: '',
      weldingGrade: '',
      weldingProcess: '',
      weldingDate: '',
    }]
  }

  // 初始化表单字段
  initFormData();
}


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
    weldingLocation: '',
    weldingTypes: '',
    welderCode: '',
    weldingGrade: '',
    weldingProcess: '',
    weldingDate: '',
  });
  nextTick(() => initFormData());
};

// 在指定行前插入一行
const handleInsertRowAbove = (rowIndex: number) => {
  const newKey = genNextKey();
  tableData.value.splice(rowIndex, 0, {
    key: newKey,
    weldingLocation: '',
    weldingTypes: '',
    welderCode: '',
    weldingGrade: '',
    weldingProcess: '',
    weldingDate: '',
  });
  nextTick(() => initFormData());
};

// 在指定行后插入一行
const handleInsertRowBelow = (rowIndex: number) => {
  const newKey = genNextKey();
  tableData.value.splice(rowIndex + 1, 0, {
    key: newKey,
    weldingLocation: '',
    weldingTypes: '',
    welderCode: '',
    weldingGrade: '',
    weldingProcess: '',
    weldingDate: '',
  });
  nextTick(() => initFormData());
};

// 删除指定行
const handleDeleteRow = (rowIndex: number) => {
  if (tableData.value.length <= 1) return;
  const row = tableData.value[rowIndex];
  if (row.id) {
    ElMessageBox.confirm('是否确认删除选中行？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      // 删除
      $put(`/api/dgmompt/dgmomgl/v1.0/qcguaranteeweldingpage_frm/service/delete/${row.id}`, {})
        .then(() => {
          ElNotification.success('删除成功');
          tableData.value.splice(rowIndex, 1);
          // 清理该行的表单数据（用精确前缀匹配，避免误删 row_1 当成 row_0）
          Object.keys(formData).forEach(key => {
            const prefix = row.key + '_';
            const isWeldingDate = key === row.key;
            if (key.startsWith(prefix) || isWeldingDate) {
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
      const isWeldingDate = key === row.key;
      if (key.startsWith(prefix) || isWeldingDate) {
        delete formData[key];
      }
    });
    emit('update:modelValue', { ...formData });
  }
};

// 表单数据（焊工代号、焊接工艺、施焊日期可编辑）
const formData = reactive<Record<string, string>>({
});

// 初始化表单字段
const initFormData = () => {
  tableData.value.forEach((row) => {
    if (!row.key) return;
    formData[row.key + '_weldingLocation'] = row.weldingLocation ?? '';
    formData[row.key + '_weldingTypes'] = row.weldingTypes ?? '';
    formData[row.key + '_welderCode'] = row.welderCode ?? '';
    formData[row.key + '_weldingGrade'] = row.weldingGrade ?? '';
    formData[row.key + '_weldingProcess'] = row.weldingProcess ?? '';
    formData[row.key + '_weldingDate'] = row.weldingDate ?? '';
  });
};

// 监听 tableData 变化，初始化表单数据
watch(
  () => props.tableData,
  () => {
    refreshTableData();
  },
  { immediate: true }
);

const handleInput = (key: string) => {
  emit('update:modelValue', { ...formData });
  emit('update:tableData', tableData.value.map(r => ({
    weldingLocation: formData[r.key + '_weldingLocation'] ?? '',
    weldingTypes: formData[r.key + '_weldingTypes'] ?? '',
    welderCode: r.welderCode,
    weldingGrade: formData[r.key + '_weldingGrade'] ?? '',
    weldingProcess: r.weldingProcess,
    weldingDate: r.weldingDate,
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
    text-align: center;
  }

  // 表头行样式
  .header-row {
    th {
      border-top: 2px solid #000;
      border-bottom: 2px solid #000;
      border-left: 2px solid #000;
      border-right: 2px solid #000;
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
    align-items: flex-start;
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

  // 列标题行
  .column-header-row {
    background: #f5f5f5;

    th {
      height: 40px;
      padding: 4px 2px;
      vertical-align: middle;
    }

    .cell-content {
      display: flex;
      flex-direction: column;
      align-items: center;
      justify-content: center;
      gap: 1px;
    }

    .cn {
      font-size: 12px;
      font-family: "宋体", serif;
      font-weight: bold;
      color: #000;
    }

    .en {
      font-size: 9px;
      font-family: "Times New Roman", serif;
      color: #333;
    }
  }

  // 数据行
  .data-row {
    background: #fff;

    td {
      height: 32px;
      padding: 2px 4px;
      font-size: 12px;
      font-family: "Times New Roman", serif;
      line-height: 26px;
    }

    .weld-no-cell {
      font-family: "宋体", serif;
      text-align: left;
      padding-left: 6px;
      white-space: pre-wrap;
      font-size: 11px;
    }

    .filler-material-cell {
      font-family: "宋体", serif;
      font-size: 11px;
      white-space: pre-wrap;
    }
  }

  // 可编辑单元格
  .editable-cell {
    position: relative;
    padding: 2px 4px;

    &.is-empty {
      background: transparent;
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
