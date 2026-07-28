<template>
  <el-dialog v-model="visible" title="三包平衡" draggable :append-to-body="false" width="90%" :before-close="reset"
    top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表格主体 -->
      <VTable :columns="Columns" :table-data="tableData" @selection-change="selectChange" is-type="checkbox"
        ref="VTABLE">
        <!-- 协作单位下拉框 -->
        <template #out_sourcing_factory_slot="{ row }">
          <el-select v-model="row.outSourcingFactory" placeholder="请选择协作单位" size="small" filterable remote
            :remote-method="(val: string) => getFactoryList(val, row)" :loading="row.loading">
            <el-option v-for="item in row.factoryOptions" :key="item.id" :label="item.momFactoryName" :value="item.momFactoryName">
            </el-option>
          </el-select>
        </template>
        <!-- 完工时间日期选择 -->
        <template #completed_date_slot="{ row }">
          <el-date-picker v-model="row.completedDate" type="date" placeholder="选择完工时间" size="small"
            value-format="YYYY-MM-DD">
          </el-date-picker>
        </template>
        <!-- 操作 -->
         <template #act_slot="{ row }">
          <el-button type="primary" @click="pasteRowButton(row)" size="small">粘贴</el-button>

         </template>
      </VTable>
      <!-- 底部按钮区 -->
      <div class="table-footer fx-e-c" style="margin-top: 10px;">
        <div class="tip">支持复制excel行粘贴到表格中</div>
        <el-button type="primary" @click="addRow">新增行</el-button>
        <el-button type="danger" @click="deleteRow" :disabled="selections.length === 0">删除选中行</el-button>
      </div>
      <!-- 备注输入 -->
      <div class="remark-box" style="margin-top: 20px;">
        <div class="remark-label">备注：</div>
        <el-input v-model="remark" type="textarea" placeholder="请输入备注" :rows="3"></el-input>
      </div>
    </div>
    <template #footer>
      <div class="fx-e-c">
        <el-button type="" @click="reset">关 闭</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="Save">保 存</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { getCurrentInstance, ref, onMounted, onUnmounted } from 'vue';
import { filterParmsFormat, getTheme, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VTable from "@/components/table/index.vue";
import { $post, } from '@/utils/request';
import { ElMessage } from 'element-plus';

/* ✨ 1.特殊属性 */
defineEmits<{
  (event: 'submit'): void,
}>()

// 弹窗可见性
const visible = ref(false);
// 表格数据
const tableData = ref<any[]>([]);
// 选中项
const selections = ref<any[]>([]);
// 备注
const remark = ref('');
// VTable 引用
const VTABLE = ref<any>(null);

// 新增行模板
const newRowTemplate = {
  jobNumber: "", //工号 
  partsDrawingNumber: "", //部件图号 
  partsDrawingName: "", //部件名称 
  projectName: "", //项目名称 
  componentDrawing: "", //零件图号 
  componentName: "", //零件名称 
  unit: "", //单位 
  completedDate: "", //完工时间 
  workingHours: 0.0, //工时 
  processContext: "", //工序内容 
  routeLine: "", //工艺路线 
  mrl: "", //材质 
  spec: "", //规格 
  qty: 0, //数量 
  weight: 0.0, //总重量 
  unitWeight: 0.0, //单重量 
  outSourcingFactory: "", //协作单位 
  workshop: "" ,//出产单位 
  factoryOptions: [], //工厂选项
};

// 表格列配置
const Columns = [
  {
    prop: "jobNumber",
    label: "工号",
    slot: "input",
    type: "input"
  },
  {
    prop: "partsDrawingNumber",
    label: "部件图号",
    type: "input",
    slot: "input"
  },
  {
    prop: "partsDrawingName",
    label: "部件名称",
    type: "input",
    slot: "input"
  },
  {
    prop: "projectName",
    label: "项目名称",
    type: "input",
    slot: "input"
  },
  {
    prop: "componentDrawing",
    label: "零件图号",
    width: 150,
    type: "input",
    slot: "input"
  },
  {
    prop: "componentName",
    label: "零件名称",
    type: "input",
    slot: "input"
  },
  {
    prop: "unit",
    label: "单位",
    type: "input",
    slot: "input"
  },
  {
    prop: "qty",
    label: "数量",
    slot: "input",
    type: "number"
  },
  {
    prop: "workingHours",
    label: "工时",
    slot: "input",
    type: "number"
  },
  {
    prop: "weight",
    label: "重量",
    slot: "input",
    type: "number"
  },
  {
    prop: "workshop",
    label: "出产单位",
    type: "input",
    slot: "input"
  },
  {
    prop: "processContext",
    label: "工序内容",
    type: "input",
    slot: "input"
  },
  {
    prop: "outSourcingFactory",
    label: "协作单位",
    width: 150,
    slot: "out_sourcing_factory_slot"
  },
  {
    prop: "mrl",
    label: "材质",
    type: "input",
    slot: "input"
  },
  {
    prop: "spec",
    label: "规格",
    type: "input",
    slot: "input"
  },
  {
    prop: "completedDate",
    label: "完工时间",
    width: 120,
    slot: "completed_date_slot"
  }, {
    prop: "id",
    label: "操作",
    slot: "act_slot",
    fixed: "right",
    width: 120,
  },
];

// 处理选中变化
function selectChange(val: any[]) {
  selections.value = val;
}

// 新增行
function addRow() {
  tableData.value.push(JSON.parse(JSON.stringify(newRowTemplate)));
}

// 删除选中行
function deleteRow() {
  if (selections.value.length === 0) {
    ElMessage.warning('请先选择要删除的行');
    return;
  }

  // 从表格数据中移除选中的行
  const selectedIds = selections.value.map(item => tableData.value.indexOf(item));
  selectedIds.sort((a, b) => b - a); // 从后往前删除，避免索引问题
  selectedIds.forEach(index => {
    tableData.value.splice(index, 1);
  });

  // 清空选中
  selections.value = [];

  // 刷新表格选择状态
  if (VTABLE.value) {
    VTABLE.value.clearSelection();
  }

  ElMessage.success('删除成功');
}

// 通过按钮粘贴
async function pasteRowButton(row: any) {
  // 如果不是https网址，需要弹出一个窗口让用户粘贴内容
  if (window.location.protocol !== 'https:') {
    const text = await window.prompt('请粘贴内容，并按回车键确认');
    if (text) {
      pasteRow(row, text);
    }
    return;
  }
  try {
    const text = await navigator.clipboard.readText();
    pasteRow(row, text);
    console.log('剪贴板内容：', text);
  } catch (err) {
    console.error('读取剪贴板失败', err);
  }
}

// 粘贴excel数据行
async function pasteRow(row: any, text: string) {
  if (row === null) {
    addRow();
    row = tableData.value[tableData.value.length - 1];
  }
  try {
    // 从剪贴板获取数据
    let clipboardText = '';

    // 检测是否支持 navigator.clipboard API
    if (navigator.clipboard && navigator.clipboard.readText) {
      clipboardText = await navigator.clipboard.readText();
    } else {
      clipboardText = text;
    }

    if (!clipboardText) {
      ElMessage.warning('剪贴板为空');
      return;
    }
    
    // 解析Excel数据（通常是制表符分隔的数据）
    const data = clipboardText.trim().split('\t');
    if (data.length === 0) {
      ElMessage.warning('剪贴板内容格式不正确');
      return;
    }
    
    // 定义字段映射顺序（根据Excel表格的列顺序）
    const fieldOrder = [
      'jobNumber', // 工号
      'partsDrawingNumber', // 部件图号
      'partsDrawingName', // 部件名称
      'projectName', // 项目名称
      'componentDrawing', // 零件图号
      'componentName', // 零件名称
      'unit', // 单位
      'qty', // 数量
      'workingHours', // 工时
      'weight', // 重量
      'workshop', // 出产单位
      'processContext', // 工序内容
      'outSourcingFactory', // 协作单位
      'mrl', // 材质
      'spec', // 规格
      'completedDate' // 完工时间
    ];
    
    // 填充数据到对应的字段
    data.forEach((value, index) => {
      if (index < fieldOrder.length) {
        const field = fieldOrder[index];
        // 转换数字类型字段
        if (field === 'qty' || field === 'workingHours' || field === 'weight' || field === 'unitWeight') {
          row[field] = value ? parseFloat(value) : 0;
        } else if (field === 'completedDate') {
          // 尝试将日期字符串转换为YYYY-MM-DD格式
          const date = new Date(value);
          if (!isNaN(date.getTime())) {
            row[field] = date.toISOString().split('T')[0];
          } else {
            // 如果无法转换，使用原始值
            row[field] = value;
          }
        } else {
          row[field] = value;
        }
      }
    });
    
    ElMessage.success('粘贴成功');
  } catch (error) {
    console.error('粘贴失败:', error);
    ElMessage.error('粘贴失败，请检查剪贴板权限或数据格式');
  }
}



// 获取工厂列表
function getFactoryList(val: string, row: any) {
  // 接口参数格式转换
  const body = filterParmsFormat([
    {
      compare: 6,
      filed: "MomFactoryName",
      value: val,
    }
  ]);

  // 发送请求
  row.loading = true;
  $post('/api/dgmompt/dgmomgl/v1.0/gcjmsymgcglform_frm/extension/filter', body, false).then((res: any) => {
    if (res.returnValue && res.returnValue.result) {
      row.factoryOptions = res.returnValue.result;
    }
    // 隐藏加载状态
    row.loading = false;
  });
}

// 保存数据
function Save() {
  // 验证数据
  const invalidRows = tableData.value.filter((row, index) => {
    return !row.jobNumber || !row.partsDrawingNumber || !row.componentDrawing || !row.componentName;
  });

  if (invalidRows.length > 0) {
    ElMessage.warning('请填写必填字段：工号、部件图号、零件图号、零件名称');
    return;
  }

  // 准备提交数据
  const submitData = {
    threeToolsFixtures: tableData.value,
    remark: remark.value
  };

  // 调用提交接口
  $post('/api/dgmompt/dgmomgl/v1.0/outSourcing/os/three/toolsFixtures', submitData).then((res: any) => {
    ElMessage.success('保存成功');
    reset();
    // 触发父组件的提交事件
    (getCurrentInstance() as any)?.emit('submit');
  }).catch((error: any) => {
    console.error('保存失败:', error);
    ElMessage.error('保存失败');
  });
}

// 重置
function reset() {
  visible.value = false;
  tableData.value = [];
  selections.value = [];
  remark.value = '';
  if (VTABLE.value) {
    VTABLE.value.clearSelection();
  }
}

// 初始化
function init() {
  visible.value = true;
  // 新增一行默认数据
  addRow();
}

const ListenerPaste = function (e: any) {
  if (visible.value) {
    const text = e.clipboardData?.getData('text/plain') || '';
    pasteRow(null, text);
  }
}

onMounted(() => {
  document.addEventListener('paste', ListenerPaste);
});
// 卸载时取消监听
onUnmounted(() => {
  document.removeEventListener('paste', ListenerPaste);
});

defineExpose({
  init,
  reset
});
</script>
<style scoped>
.remark-label {
  padding: 0 10px;
  text-align: left;
}
.tip {
  color: #999;
  font-size: 12px;
  margin-bottom: 10px;
  margin-right: auto;
}
</style>
