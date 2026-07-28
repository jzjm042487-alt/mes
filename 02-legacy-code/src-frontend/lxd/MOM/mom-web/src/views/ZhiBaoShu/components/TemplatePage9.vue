<template>
  <div class="zhibaoshu-wrapper" :id="elementId">
    <!-- 表格 -->
    <table class="zhibaoshu-table">
      <!-- 表头行 -->
      <thead>
        <tr class="header-row">
          <th colspan="10">
            <div class="header-cell">
              <div class="header-left">
                <div class="title-cn">九、热处理 </div>
                <div class="title-en">HEAT TREATMENT</div>
              </div>
              <div class="header-right">
                <div class="info-row">产品编号：<span class="info-value">{{ props.productNo || '——' }}</span></div>
                <div class="info-row">产品图号：<span class="info-value">{{ props.drawingNo || '——' }}</span></div>
              </div>
            </div>
          </th>
        </tr>
      </thead>

      <!-- 数据区域 - 每条数据3行 -->
      <tbody>
        <template v-for="(row) in tableData" :key="row.key">
          <!-- 第1行：标题行 -->
          <tr class="data-header-row">
            <td class="part-name-cell">
              <span class="label">工件名称</span>
              <span class="en">PART'S NAME</span>
            </td>
            <td class="method-cell">
              <span class="label">方法</span>
              <span class="en">METHOD</span>
            </td>
            <td class="require-cell" rowspan="2">
              <span class="label">工艺要求</span>
              <span class="en">REQUIRE</span>
            </td>
            <td>
              <span class="label">入炉温度</span>
              <span class="en">INTER TEMP.</span>
              <span class="en">℃</span>
            </td>
            <td>
              <span class="label">升温速度</span>
              <span class="en">HEATING RATE</span>
              <span class="en">℃/h</span>
            </td>
            <td>
              <span class="label">保温温度</span>
              <span class="en">HOLDING TEMP.</span>
              <span class="en">℃</span>
            </td>
            <td>
              <span class="label">保温时间</span>
              <span class="en">HOLDING TIME</span>
              <span class="en">h</span>
            </td>
            <td>
              <span class="label">降温速度</span>
              <span class="en">COOLING RATE</span>
              <span class="en">℃/h</span>
            </td>
            <td>
              <span class="label">冷却方式</span>
              <span class="en">COOLING METHOD</span>
            </td>
            <td>
              <span class="label">出炉温度</span>
              <span class="en">COME OUT TEMP</span>
              <span class="en">℃</span>
            </td>
          </tr>

          <!-- 第2行：数据值行 -->
          <tr class="data-value-row">
            <td class="part-name-cell">
              <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_workpieceName'] }}</span>
              <el-input
                v-else
                class="zhibaoshu-table-input"
                type="textarea"
                autosize
                v-model="formData[row.key + '_workpieceName']"
                :disabled="disabled"
                placeholder=""
                @input="handleInput(row.key + '_workpieceName')"
              />
            </td>
            <td class="method-cell">
              <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_method'] }}</span>
              <el-input
                v-else
                class="zhibaoshu-table-input"
                type="textarea"
                autosize
                v-model="formData[row.key + '_method']"
                :disabled="disabled"
                placeholder=""
                @input="handleInput(row.key + '_method')"
              />
            </td>
            <td class="editable-cell require-cell" :class="{ 'is-empty': !formData[row.key + '_interTemp'] }">
              <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_interTemp'] }}</span>
              <el-input
                v-else
                class="zhibaoshu-table-input"
                type="textarea"
                autosize
                v-model="formData[row.key + '_interTemp']"
                :disabled="disabled"
                placeholder=""
                @input="handleInput(row.key + '_interTemp')"
              />
            </td>
            <td class="editable-cell" :class="{ 'is-empty': !formData[row.key + '_heatingRate'] }">
              <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_heatingRate'] }}</span>
              <el-input
                v-else
                class="zhibaoshu-table-input"
                type="textarea"
                autosize
                v-model="formData[row.key + '_heatingRate']"
                :disabled="disabled"
                placeholder=""
                @input="handleInput(row.key + '_heatingRate')"
              />
            </td>
            <td class="editable-cell" :class="{ 'is-empty': !formData[row.key + '_holdingTemp'] }">
              <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_holdingTemp'] }}</span>
              <el-input
                v-else
                class="zhibaoshu-table-input"
                type="textarea"
                autosize
                v-model="formData[row.key + '_holdingTemp']"
                :disabled="disabled"
                placeholder=""
                @input="handleInput(row.key + '_holdingTemp')"
              />
            </td>
            <td class="editable-cell" :class="{ 'is-empty': !formData[row.key + '_holdingTime'] }">
              <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_holdingTime'] }}</span>
              <el-input
                v-else
                class="zhibaoshu-table-input"
                type="textarea"
                autosize
                v-model="formData[row.key + '_holdingTime']"
                :disabled="disabled"
                placeholder=""
                @input="handleInput(row.key + '_holdingTime')"
              />
            </td>
            <td class="editable-cell" :class="{ 'is-empty': !formData[row.key + '_coolingRate'] }">
              <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_coolingRate'] }}</span>
              <el-input
                v-else
                class="zhibaoshu-table-input"
                type="textarea"
                autosize
                v-model="formData[row.key + '_coolingRate']"
                :disabled="disabled"
                placeholder=""
                @input="handleInput(row.key + '_coolingRate')"
              />
            </td>
            <td class="editable-cell last-cell" :class="{ 'is-empty': !formData[row.key + '_coolingMethod'] }">
              <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_coolingMethod'] }}</span>
              <el-input
                v-else
                class="zhibaoshu-table-input"
                type="textarea"
                autosize
                v-model="formData[row.key + '_coolingMethod']"
                :disabled="disabled"
                placeholder=""
                @input="handleInput(row.key + '_coolingMethod')"
              />
            </td>
            <td class="editable-cell last-cell" :class="{ 'is-empty': !formData[row.key + '_disTemperature'] }">
              <span v-if="props.isPreview" class="preview-text">{{ formData[row.key + '_disTemperature'] }}</span>
              <el-input
                v-else
                class="zhibaoshu-table-input"
                type="textarea"
                autosize
                v-model="formData[row.key + '_disTemperature']"
                :disabled="disabled"
                placeholder=""
                @input="handleInput(row.key + '_disTemperature')"
              />
              <!-- 操作图标，预览模式下隐藏 -->
              <div v-if="!props.isPreview" class="operation-icon">
                <el-icon color="red" title="删除" @click="handleDeleteRow(tableData.indexOf(row))"><Delete /></el-icon>
                <el-icon color="#409eff" class="top-icon" title="在上一行插入" @click="handleInsertRowAbove(tableData.indexOf(row))"><CirclePlus /></el-icon>
                <el-icon color="#67c23a" class="btm-icon" title="在下一行插入" @click="handleInsertRowBelow(tableData.indexOf(row))"><CirclePlus /></el-icon>
              </div>
            </td>
          </tr>

          <!-- 第3行：温度-时间曲线 -->
          <tr class="data-curve-row">
            <td colspan="2" class="curve-title-cell">
              <div class="curve-title-area">
                <span class="cn">温度-时间</span>
                <span class="cn">记录曲线</span>
                <span class="cn">（示意图）</span>
                <span class="en">THE RECORD CURVE</span>
                <span class="en">OF TEMP. AND TIME</span>
              </div>
            </td>
            <td colspan="8" class="curve-image-cell">
              <div class="curve-image-area">
                <span class="actualHoldingTemperature">{{ row.actualHoldingTemperature || '-' }}</span>
                <span class="actualEntryTemperature">{{ row.actualEntryTemperature || '-' }}</span>
                <span class="actualDisTemperature">{{ row.actualDisTemperature || '-' }}</span>
                <span class="actualCoolingMethod">{{ row.actualCoolingMethod || '-' }}</span>
                <span class="actualCoolingRate">{{ row.actualCoolingRate || '-' }}</span>
                <span class="actualHeatingRate">{{ row.actualHeatingRate || '-' }}</span>
                <span class="actualHeatDuration">{{ row.actualHeatDuration || '-' }}</span>
                <img src="@/assets/imgs/temp-time.png" alt="温度-时间记录曲线" />
              </div>
            </td>
          </tr>
        </template>
      </tbody>
    </table>
  </div>
</template>

<script setup lang="ts">
import { $put } from '@/utils/request';
import { ElMessageBox, ElNotification } from 'element-plus';
import { ref, reactive, watch, nextTick } from 'vue';

interface HeatTreatmentRow {
  key: string;
  workpieceName: string;
  method: string;
  // 工艺参数（接口字段）
  entryTemperature?: string;
  heatingRate?: string;
  holdingTemperature?: string;
  heatDuration?: string;
  coolingRate?: string;
  coolingMethod?: string;
  disTemperature?: string;
  id?: string;
  actualHoldingTemperature?: string;
  actualEntryTemperature?: string;
  actualDisTemperature?: string;
  actualCoolingMethod?: string;
  actualCoolingRate?: string;
  actualHeatingRate?: string;
  actualHeatDuration?: string;
}

interface Props {
  modelValue: Record<string, string>;
  disabled?: boolean;
  elementId?: string;
  tableData?: HeatTreatmentRow[];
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
  elementId: 'zhibaoshu-table-9',
  tableData: () => [],
  modelValue: () => ({}),
  productNo: '',
  drawingNo: '',
  isPreview: false,
});

const emit = defineEmits<Emits>();


// 表格数据（改为 ref，支持增删行）
const tableData = ref<HeatTreatmentRow[]>([]);

// 初始化或刷新表格数据
const refreshTableData = () => {
  // 先清空 formData，避免残留旧数据
  Object.keys(formData).forEach(key => delete formData[key]);

  if (props.tableData && props.tableData.length > 0) {
    tableData.value = props.tableData.map((item: any, index: number) => ({
      key: `row_${index}`,
      workpieceName: item.workpieceName || '',
      method: item.method || '',
      entryTemperature: item.entryTemperature || '',
      heatingRate: item.heatingRate || '',
      holdingTemperature: item.holdingTemperature || '',
      heatDuration: item.heatDuration || '',
      coolingRate: item.coolingRate || '',
      coolingMethod: item.coolingMethod || '',
      disTemperature: item.disTemperature || '',
      id: item.id || '',
      ...item,
    }));
  } else {
    tableData.value = [{
      key: 'row_0',
      workpieceName: '',
      method: '',
      entryTemperature: '',
      heatingRate: '',
      holdingTemperature: '',
      heatDuration: '',
      coolingRate: '',
      coolingMethod: '',
      disTemperature: '',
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
    workpieceName: '',
    method: '',
    entryTemperature: '',
    heatingRate: '',
    holdingTemperature: '',
    heatDuration: '',
    coolingRate: '',
    coolingMethod: '',
    disTemperature: '',
  });
  nextTick(() => initFormData());
};

// 在指定行前插入一行
const handleInsertRowAbove = (rowIndex: number) => {
  const newKey = genNextKey();
  tableData.value.splice(rowIndex, 0, {
    key: newKey,
    workpieceName: '',
    method: '',
    entryTemperature: '',
    heatingRate: '',
    holdingTemperature: '',
    heatDuration: '',
    coolingRate: '',
    coolingMethod: '',
    disTemperature: '',
  });
  nextTick(() => initFormData());
};

// 在指定行后插入一行
const handleInsertRowBelow = (rowIndex: number) => {
  const newKey = genNextKey();
  tableData.value.splice(rowIndex + 1, 0, {
    key: newKey,
    workpieceName: '',
    method: '',
    entryTemperature: '',
    heatingRate: '',
    holdingTemperature: '',
    heatDuration: '',
    coolingRate: '',
    coolingMethod: '',
    disTemperature: '',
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
      $put(`/api/dgmompt/dgmomgl/v1.0/qcguaranteehtpage_frm/service/delete/${row.id}`, {})
        .then(() => {
          ElNotification.success('删除成功');
          tableData.value.splice(rowIndex, 1);
          // 清理该行的表单数据（用精确前缀匹配，避免误删 row_1 当成 row_0）
          Object.keys(formData).forEach(key => {
            const prefix = row.key + '_';
            const isCoolingMethod = key === row.key;
            if (key.startsWith(prefix) || isCoolingMethod) {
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
      const isCoolingMethod = key === row.key;
      if (key.startsWith(prefix) || isCoolingMethod) {
        delete formData[key];
      }
    });
    emit('update:modelValue', { ...formData });
  }
};


// 表单数据（工艺参数可编辑）
const formData = reactive<Record<string, string>>({
});


// 初始化表单字段
const initFormData = () => {
  tableData.value.forEach((row) => {
    if (!row.key) return;
    formData[row.key + '_workpieceName'] = row.workpieceName ?? '';
    formData[row.key + '_method'] = row.method ?? '';
    formData[row.key + '_interTemp'] = row.entryTemperature ?? '';
    formData[row.key + '_heatingRate'] = row.heatingRate ?? '';
    formData[row.key + '_holdingTemp'] = row.holdingTemperature ?? '';
    formData[row.key + '_holdingTime'] = row.heatDuration ?? '';
    formData[row.key + '_coolingRate'] = row.coolingRate ?? '';
    formData[row.key + '_coolingMethod'] = row.coolingMethod ?? '';
    formData[row.key + '_disTemperature'] = row.disTemperature ?? '';
    formData[row.key + '_actualHoldingTemperature'] = row.actualHoldingTemperature ?? '';
    formData[row.key + '_actualEntryTemperature'] = row.actualEntryTemperature ?? '';
    formData[row.key + '_actualDisTemperature'] = row.actualDisTemperature ?? '';
    formData[row.key + '_actualCoolingMethod'] = row.actualCoolingMethod ?? '';
    formData[row.key + '_actualCoolingRate'] = row.actualCoolingRate ?? '';
    formData[row.key + '_actualHeatingRate'] = row.actualHeatingRate ?? '';
    formData[row.key + '_actualHeatDuration'] = row.actualHeatDuration ?? '';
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
    workpieceName: formData[r.key + '_workpieceName'] ?? '',
    method: formData[r.key + '_method'] ?? '',
    entryTemperature: formData[r.key + '_interTemp'] ?? '',
    heatingRate: formData[r.key + '_heatingRate'] ?? '',
    holdingTemperature: formData[r.key + '_holdingTemp'] ?? '',
    heatDuration: formData[r.key + '_holdingTime'] ?? '',
    coolingRate: formData[r.key + '_coolingRate'] ?? '',
    coolingMethod: formData[r.key + '_coolingMethod'] ?? '',
    disTemperature: formData[r.key + '_disTemperature'] ?? '',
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

  // 数据标题行
  .data-header-row {
    background: #f5f5f5;

    td {
      height: 32px;
      padding: 4px 2px;
      vertical-align: middle;
    }

    .label {
      display: block;
      font-size: 11px;
      font-family: "宋体", serif;
      font-weight: bold;
      color: #000;
    }

    .en {
      display: block;
      font-size: 8px;
      font-family: "Times New Roman", serif;
      color: #333;
    }

    .part-name-cell,
    .method-cell {
      background: #f5f5f5;
    }

    .require-cell {
      background: #e8e8e8;
    }
  }

  // 数据值行
  .data-value-row {
    background: #fff;

    td {
      height: 28px;
      padding: 2px 4px;
      font-size: 12px;
      font-family: "Times New Roman", serif;
      line-height: 24px;
    }

    .part-name-cell {
      font-family: "宋体", serif;
      text-align: left;
      padding-left: 6px;
      background: #fff;
    }

    .method-cell {
      font-family: "宋体", serif;
      text-align: center;
      background: #fff;
    }
  }

  // 工艺要求单元格
  .require-cell {
    background: #f0f0f0;
  }

  // 可编辑单元格
  .editable-cell {
    position: relative;
    padding: 2px 4px;

    &.is-empty {
      background: transparent;
    }
  }

  // 温度-时间曲线行
  .data-curve-row {
    td {
      padding: 0;
      border-top: 1px dashed #ccc;
    }
  }

  // 曲线标题单元格
  .curve-title-cell {
    background: #f5f5f5;
    text-align: center;
    vertical-align: middle;
    padding: 10px;
  }

  .curve-title-area {
    height: 100%;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    gap: 2px;

    .cn {
      font-size: 12px;
      font-weight: bold;
      font-family: "宋体", serif;
      color: #000;
    }

    .en {
      font-size: 8px;
      font-family: "Times New Roman", serif;
      color: #333;
    }
  }

  // 曲线图片单元格
  .curve-image-cell {
    padding: 10px;
    background: #fff;
  }

  .curve-image-area {
    width: 100%;
    height: 100%;
    min-height: 120px;
    display: flex;
    align-items: center;
    justify-content: center;
    position: relative;

    .actualHoldingTemperature,
    .actualEntryTemperature,
    .actualDisTemperature,
    .actualCoolingMethod,
    .actualCoolingRate,
    .actualHeatingRate,
    .actualHeatDuration {
      position: absolute;
    }
    .actualHoldingTemperature {
      top: 33%;
      left: 39%;
    }
    .actualEntryTemperature {
      top: 72%;
      left: 26%;
    }
    .actualDisTemperature {
      top: 71%;
      left: 59%;
    }
    .actualCoolingMethod {
      top: 81%;
      left: 71%;
    }
    .actualCoolingRate {
      top: 45%;
      left: 63%;
    }
    .actualHeatingRate {
      top: 40%;
      left: 24%;
    }
    .actualHeatDuration {
      top: 48%;
      left: 42%;
    }
    img {
      max-width: 100%;
      max-height: 100%;
      object-fit: contain;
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
