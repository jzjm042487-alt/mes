<template>
  <el-dialog v-model="visible" title="零件选择" draggable :append-to-body="false" width="90%" :before-close="reset"
    top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <nav>
        <VForm :form-data="formData" :field-conf="fieldConf" @submit="loadData">
          <template #job_slot>
            <el-input v-model="formData.momJobNumber" readonly></el-input>
          </template>
          <template #parts_slot>
            <el-input v-model="formData.momPartsDrawingNumber" readonly></el-input>
          </template>
          <!-- 工艺路线 -->
          <template #slot_routeline>
            <el-input v-model="formData.routeLineLabel" placeholder="请输入" :disabled="!!modalType"></el-input>
          </template>
        </VForm>
      </nav>
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
        </div>
        <div class="fx fx-group">
          <el-button type="primary" @click="insertContent">填充工序</el-button>
          <el-button type="primary" @click="mergeRows" v-show="!isPreview">合并</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="Columns" :table-data="tableData" @selection-change="selectChange" is-type="checkbox" ref="VTABLE"
      :cell-class="CellClass">
        <template #content_slot="{ row }">
          <div class="tree-table" v-if="row.data && row.data.length > 0">
            <el-table :data="row.data" size="small" header-row-class-name="header-row" border fit>
              <el-table-column label="序号" prop="processSerialNumber" align="center" width="60"></el-table-column>
              <el-table-column label="工序内容" prop="processContent" align="center" width="220"></el-table-column>
              <el-table-column label="工时(分钟)" prop="workingHours" align="center"></el-table-column>
            </el-table>
          </div>
        </template>
        <template #act_slot="{ row, index }">
          <el-button type="primary" @click="copyRow(row, index)" size="small"
            v-if="!row.isCopied && !isPreview">复制行</el-button>
          <el-button type="danger" @click="deleteRow(row, index)" size="small"
            v-if="row.isCopied && !isPreview">删除</el-button>
          <el-button type="primary" @click="addRow(row)" size="small" v-show="!isPreview">选 择</el-button>
          <el-button type="primary" @click="copyContent(row)" size="small" v-show="row.data && row.data.length > 0">复制工序</el-button>
          <el-button type="warning" @click="removeRow(row)" size="small" v-show="isPreview">移 除</el-button>
        </template>
      </VTable>
    </div>
    <template #footer>
      <div class="remark">
        <el-input type="textarea" v-model="remark" placeholder="备注" size="small" autosize
          style="width: 100%;"></el-input>
      </div>
      <div class="fx-e-c">
        <el-button type="" @click="reset">关 闭</el-button>
        <el-button type="primary" @click="Preview" v-show="!isPreview">预 览</el-button>
        <el-button type="" @click="cancelPreview" v-show="isPreview">取消预览</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="Save" :disabled="saveAble" v-show="isPreview">保 存</el-button>
      </div>
    </template>
    <Process ref="PROCESS" @submit="saveRow"></Process>
  </el-dialog>
</template>
<script lang='ts' setup>
import { computed, nextTick, reactive, ref } from 'vue';
import { debounce, deepClone, getTheme, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import Process from "./Process.vue"
import { $get, $post, } from '@/utils/request';
import { ElMessage } from 'element-plus';

/* ✨ 1.特殊属性 */
defineEmits<{
  (event: 'submit'): void,
}>()
// 工序
const PROCESS = ref();
const VTABLE = ref();

// 按钮禁用
const saveAble = computed(()=>{
  return selections.value.length === 0;
})

const clickRow = ref<any>({});
const copyData = ref<any[]>([]);

const modalType = ref(0); // 弹窗类型 0:正常申请 1:整部件申请
/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
// 备注
const remark = ref("");
const isPreview = ref(false); // 是否预览
// 父信息
const formData = reactive<any>({
  "id": "",
  "momJobNumber": "", // 工号
  "momPartsDrawingNumber": "",// 部件号
  componentDrawingName: "", // 零件名称
  componentDrawingNumber: "", // 零件图号
  routeLineLabel: "", // 工艺路线
  mrl: "", // 材质
  spec: "", // 规格
})

// 筛选表单字段
const fieldConf = [{
  prop: "momJobNumber",
  label: "工号:",
  slot: "job_slot",
}, {
  prop: "momPartsDrawingNumber",
  label: "部件图号:",
  slot: "parts_slot"
}, {
  prop: "componentDrawingName",
  label: "零件名称:",
  span: 6,
}, {
  prop: "componentDrawingNumber",
  label: "零件图号:",
  span: 6,
}, {
  label: "工艺路线",
  prop: "routeLineVal",
  span: 6,
  slot: "slot_routeline",
  }, {
  prop: "mrl",
  label: "材质:",
  span: 6,
}, {
  prop: "spec",
  label: "规格:",
  span: 6,
},]

const Columns = [
  {
    label: "零件图号",
    prop: "componentDrawingNumber",
    sort: true,
  }, {
    label: "零件名称",
    prop: "componentDrawingName",
  }, {
    label: "需求量",
    prop: "qty",
    width: 'auto',
  }, {
    label: "批次号",
    prop: "batchNo",
    width: 'auto',
    sort: true,
  }, {
    label: "下发状态",
    prop: "outSourcingIssued",
    type: "status",
    slot: "1",
    status:[
      {
        value: '1',
        text: '已平衡',
        type: "success"
      },
    ]
  }, {
    label: "材质",
    prop: "mrl",
  }, {
    label: "规格",
    prop: "spec",
  }, {
    label: "工艺路线",
    prop: "routeLine",
    sort: true,
  }, {
    label: "工艺备注",
    prop: "gybz",
  }, {
    label: "工序内容",
    prop: "data",
    slot: "content_slot",
    width: 390,
  }, {
    label: "选择工序",
    prop: "id",
    slot: "act_slot",
    fixed: "right",
    width: 260,
  }
]
//数据
const cacheTableData = ref<any[]>([]);
const tableData = ref<any[]>([]);
// 表格选择
const selections = ref<any[]>([]);


const CellClass = ({ row }: any) => {
  if (row.outSourcingIssued === '1') {
    return "red";
  }
  return "";
}

/* ✨ 3.功能按钮函数 */
// 初始化
function init(data: any, type: number) {
  modalType.value = type;
  formData.routeLineLabel = type === 1 ?"外协、外委":"";
  if (data) {
    Object.assign(formData, data);
    return $get(`/api/dgmompt/dgmomgl/v1.0/outSourcing/os/balanced/${formData.id}`, {
    }).then((res: any) => {
      cacheTableData.value = res.balanceBatchOrders || [];
      cacheTableData.value.forEach((item: any, index: number) => {
        item.rowIndex = index; // 行号
        item.ColSpanInfo = 1; // 合并行数
        item.spaned = false; // 是否被合并
      });
      tableData.value = res.balanceBatchOrders || [];
      visible.value = true;
      loadData();
    });
  }
}

// 加载数据
function loadData() {
  if (cacheTableData.value.length === 0) {
    return ElMessage.warning('暂无数据');
    return;
  }
  let arr = cacheTableData.value;
  if (formData.componentDrawingNumber) {
    arr = arr.filter((item: any) => item.componentDrawingNumber && item.componentDrawingNumber.includes(formData.componentDrawingNumber));
  }
  if (formData.componentDrawingName) {
    arr = arr.filter((item: any) => item.componentDrawingName && item.componentDrawingName.includes(formData.componentDrawingName));
  }
  // 材质规格过滤
  if (formData.mrl) {
    arr = arr.filter((item: any) => item.mrl && item.mrl.includes(formData.mrl));
  }
  if (formData.spec) {
    arr = arr.filter((item: any) => item.spec && item.spec.includes(formData.spec));
  }
  if (formData.routeLineLabel) {
    let keyWord:string[] = formData.routeLineLabel.split("、");
    arr = arr.filter((item: any) => {
      if (modalType.value === 1) {
        // 将数据项的全部工序赋值
        item.data = item.balanceDispatchOrders;
      }
      return keyWord.some(key => item.routeLine && item.routeLine.includes(key));
    });
  }
  tableData.value = arr;
  // 添加了工序数据的自动选中
  nextTick(() => { 
    const tableDataArr = tableData.value.filter((item: any) => item.data && item.data.length > 0);
    tableDataArr.forEach((item: any) => { 
      VTABLE.value.toggleRowSelection(item, true);
    });
  });
}

// 预览（暂时只显示添加了工序的数据）
function Preview() {
  const flag = cacheTableData.value.filter((item: any) => item.data && item.data.length !== 0);
  if (flag.length === 0) {
    ElMessage.warning('请先选择工序');
    return;
  }
  isPreview.value = true;
  tableData.value = flag;
  nextTick(() => { 
    VTABLE.value.allSelection();
  });
}
// 取消预览
function cancelPreview() {
  isPreview.value = false;
  loadData();
}

// 保存：按 partsOrderId 分类构建 balanceApplyDtos
function Save() {
  // 按 partsOrderId 分类分批订单
  const balanceApplyDtosMap = new Map<string, any[]>();

  selections.value.forEach((item: any) => {
    const partsOrderId = item.partsOrderIdOther;
    if (!partsOrderId) {
        ElMessage.warning("找不到分批订单的部件计划id")
        throw new Error("找不到分批订单的部件计划id")
      }
    const balanceBatchOrder = {
      // 如果是复制的数据，要取原始的batchOrderId
      batchOrderId: item.isCopied ? item.originalBatchOrderId : item.batchOrderId,
      balanceDispatchOrders: item.data,
      mrl: item.mrl,
      spec: item.spec,
      qty: item.qty,
    };

    if (!balanceApplyDtosMap.has(partsOrderId)) {
      balanceApplyDtosMap.set(partsOrderId, []);
    }
    balanceApplyDtosMap.get(partsOrderId)!.push(balanceBatchOrder);
  });

  // 构建 balanceApplyDtos 数组
  const balanceApplyDtos = Array.from(balanceApplyDtosMap.entries()).map(([partsOrderId, balanceBatchOrders]) => ({
    partsOrderId,
    balanceBatchOrders,
  }));
  $post('/api/dgmompt/dgmomgl/v1.0/outSourcing/os/balanced/apply', {
    remark: remark.value, // 备注
    balanceApplyDtos,
  }).then((res: any) => {
    ElMessage.success('保存成功');
    visible.value = false;
    reset();
  });
}

// 选择工序
function addRow(row: any) {
  const data = deepClone(row.balanceDispatchOrders || []);
  // 往末尾添加一条数据,用于新增工序
  data.push({
    "dispatchOrderId": "",
    "processSerialNumber": data.length,
    "processCode": null,
    "processName": null,
    "processContent": "",
    "workingHours": 0,
    "balanced": true,
    "qty": row.qty,
    "maxQty": row.qty,
    "hour": 0,
    "minm": 0,
    "unitWorkingHours": 0,
    "check": false,
    "editAble": true, // 是否可编辑
    // 是否是新增的行
    "isNew": true,
  });
  data.forEach((item: any) => { 
    item.qty = row.qty; // 需求量
    item.maxQty = row.qty || 0; // 最大需求量
    item.processSerialNumber = Number(item.processSerialNumber); // 工序序号
  });
  data.sort((a: any, b: any) => a.processSerialNumber - b.processSerialNumber);
  PROCESS.value.init(data);
  clickRow.value = row;
}
// 复制工序
function copyContent(row: any) {
  // 1. 筛选当前行 data 中 isNew 不为 true 的项
  copyData.value = (row.data || []);
  
  if (copyData.value.length === 0) {
    ElMessage.warning('暂无可复制的工序');
    return;
  }
  
  ElMessage.success("复制工序成功");
}
// 填充工序
function insertContent() {
  if (copyData.value.length === 0) {
    ElMessage.warning('暂无可用的工序模板');
    return;
  }

  // 使用复制工序的行作为模板
  const templateProcesses = deepClone(copyData.value || []);

  // 遍历所有选中的行，直接填充工序
  selections.value.forEach((row: any) => {
    row.data = [];
    templateProcesses.forEach((proc: any, index: number) => {
      const newProc = deepClone(proc);
      newProc.processSerialNumber = row.data.length + 1;
      newProc.check = false;
      // 材质规格要使用目标行的材质规格
      newProc.mrl = row.mrl;
      newProc.spec = row.spec;
      row.data.push(newProc);
    });
  });

  ElMessage.success('已填充工序内容');
}
// 保存新增行
function saveRow(arr: any[]) {
  if (selections.value.length === 0) {
    return ElMessage.warning('请选择需要新增的行');
  }
  const data = deepClone(arr);
  
  clickRow.value["data"] = data;
  console.log(data);
  
}

// 移除行
function removeRow(row: any) {
  // 把当前行的data字段置为空
  row.data = [];
  // 重新获取预览数据
  Preview();
}
/* ✨ 4.事件函数 */
// 复制行：将当前行深克隆，新行的 batchOrderId 拼接时间戳，插入到当前行下一行
let isCopying = false; // 防止重复复制
// 行选择
function selectChange(data: any[]) {
  selections.value = data || [];
}

function doCopyRow(row: any) {
  // 根据 row 查找在 tableData 中的实际索引
  const actualIndex = tableData.value.findIndex((item: any) => item.batchOrderId === row.batchOrderId);
  if (actualIndex === -1) {
    ElMessage.warning("未找到要复制的行");
    isCopying = false;
    return;
  }

  const clonedRow = deepClone(row);
  const originalBatchOrderId = clonedRow.batchOrderId.split(',')[0]; // 保留原始 batchOrderId
  clonedRow.batchOrderId = `${originalBatchOrderId},${Date.now()}`;
  clonedRow.isCopied = true; // 标记为复制出来的数据
  clonedRow.originalBatchOrderId = originalBatchOrderId; // 保存原始 batchOrderId 便于后续处理
  if (clonedRow.data) {
    clonedRow.data = [];
  }
  // 插入到当前行下一行
  // tableData.value.splice(actualIndex + 1, 0, clonedRow);
  // 同步添加到缓存数据中，以便选中暂存时能正确映射
  cacheTableData.value.splice(actualIndex + 1, 0, clonedRow);

  isCopying = false;
}

// 使用 debounce 防抖包装复制函数
const copyRow = debounce((row: any) => {
  // 防止重复复制
  if (isCopying) {
    return;
  }
  isCopying = true;
  doCopyRow(row);
}, 300);

// 合并行：根据 componentOrderId 合并所有数据
function mergeRows() {
  if (cacheTableData.value.length === 0) {
    return ElMessage.warning("暂无数据");
  }

  // 按 componentOrderId 分组
  const groupMap = new Map<string, any[]>();
  cacheTableData.value.forEach((item: any) => {
    const key = item.componentOrderId;
    if (!groupMap.has(key)) {
      groupMap.set(key, []);
    }
    groupMap.get(key)!.push(item);
  });

  // 处理每个分组
  const mergedRows: any[] = [];

  // 先将groupMap中的数据拆分一次，确保每个分组最多100条
  const splitGroupMap = new Map<string, any[]>();
  groupMap.forEach((group) => {
    if (group.length > 100) {
      for (let i = 0; i < group.length; i += 100) {
        console.log("超出100",group[i].componentOrderId);
        splitGroupMap.set(group[i].componentOrderId, group.slice(i, i + 100));
      }
    } else {
      splitGroupMap.set(group[0].componentOrderId, group);
    }
  });

  groupMap.forEach((groupData) => {
    if (groupData.length === 1) {
      // 只有一条数据，不需要合并
      mergedRows.push(groupData[0]);
    } else {
      // 先将groupMap中的数据拆分一次，确保每个分组最多100条
      const splitGroupData: any[] = [];
      if (groupData.length > 100) {
        // 按序号排序
        groupData.sort((a: any, b: any) => a.batchNo.replace("#", "") - b.batchNo.replace("#", ""));
        // 记录序号+拆分数据，后续将这些数据插入到groupMap
        for (let i = 0; i < groupData.length; i += 100) {
          splitGroupData.push(groupData.slice(i, i + 100));
        }
      } else {
        splitGroupData.push(groupData);
      }

      splitGroupData.forEach((group: any) => { 
        // 多条数据需要合并
        const firstRow = deepClone(group[0]);
        
        // batchOrderId 用逗号拼接
        const mergedBatchOrderIdsArr = group.map((item: any) => item.batchOrderId);
        firstRow.batchOrderId = mergedBatchOrderIdsArr.join(',');
        
        // qty 累加
        firstRow.qty = group.reduce((sum: number, item: any) => sum + (item.qty || 0), 0);
        
        // batchNo 处理：移除 # 号后找最大值和最小值
        const batchNoValues = group
          .map((item: any) => {
            const match = item.batchNo?.match(/^(\d+)#?$/);
            return match ? parseInt(match[1], 10) : null;
          })
          .filter((v: number | null) => v !== null) as number[];
        
        if (batchNoValues.length > 0) {
          const minVal = Math.min(...batchNoValues);
          const maxVal = Math.max(...batchNoValues);
          firstRow.batchNo = `${minVal}#-${maxVal}#`;
        }
        
        // balanceDispatchOrders 合并（按 processSerialNumber 去重合并）
        const dispatchMap = new Map<string, any>();
        group.forEach((item: any) => {
          if (item.balanceDispatchOrders) {
            item.balanceDispatchOrders.forEach((order: any) => {
              if (!dispatchMap.has(order.processSerialNumber)) {
                dispatchMap.set(order.processSerialNumber, deepClone(order));
              }
            });
          }
        });
        firstRow.balanceDispatchOrders = Array.from(dispatchMap.values())
          .sort((a: any, b: any) => a.processSerialNumber - b.processSerialNumber);
        // firstRow.data = deepClone(firstRow.balanceDispatchOrders);
        firstRow.processCount = firstRow.balanceDispatchOrders.length;
        firstRow.workingHours = firstRow.balanceDispatchOrders.reduce(
          (sum: number, o: any) => sum + (o.workingHours || 0), 0
        );
        
        // 标记为合并后的数据
        firstRow.isMerged = true;
        firstRow.mergedComponentOrderIds = group.map((item: any) => item.componentOrderId);
        
        mergedRows.push(firstRow);
      })
    }
  });

  // 替换为合并后的数据
  cacheTableData.value = mergedRows;
  loadData();
  ElMessage.success("合并成功");
}


// 删除行：只允许删除复制出来的数据
function deleteRow(row: any, _index: number) {
  if (!row.isCopied) {
    ElMessage.warning("只能删除复制出来的数据");
    return;
  }
  // 根据 row 查找在 tableData 中的实际索引
  const actualIndex = tableData.value.findIndex((item: any) => item.batchOrderId === row.batchOrderId);
  if (actualIndex === -1) {
    ElMessage.warning("未找到要删除的行");
    return;
  }
  tableData.value.splice(actualIndex, 1);
  // 从缓存数据中同步删除
  const cacheIndex = cacheTableData.value.findIndex((item: any) => item.batchOrderId === row.batchOrderId);
  if (cacheIndex !== -1) {
    cacheTableData.value.splice(cacheIndex, 1);
  }
}

/* ✨ 5.默认执行函数 */


// 关闭
function reset() {
  tableData.value = [];
  isPreview.value = false;
  selections.value = [];
  cacheTableData.value = [];
  formData.componentDrawingName = "";
  formData.componentDrawingNumber = "";
  visible.value = false;
  remark.value = "";
}

defineExpose({
  init,
})
</script>
<style scoped>
.table-box {
  height: 400px;
}

.table-header {
  padding-top: 0;
}
.remark {
  padding: 0 20px 20px 10px;
}
</style>