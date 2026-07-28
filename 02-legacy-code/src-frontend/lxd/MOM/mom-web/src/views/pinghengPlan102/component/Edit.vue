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
          <template #partsOrder_slot>
            <el-select v-model="formData.partsOrderId" placeholder="请选择" multiple filterable clearable>
                <el-option v-for="item in PartsOrderOptions" :key="item.id" :label="item.processesName" :value="item.id">
                </el-option>
            </el-select>
          </template>

        </VForm>
      </nav>
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
        </div>
        <div class="fx fx-group">
          <!-- 选中暂存，筛选后仍然存在 -->
          <el-button type="primary" @click="selectStash" :disabled="isPreview">选中暂存</el-button>
          <el-button type="warning" @click="cancelStash" v-show="isPreview">取消暂存</el-button>
          <el-button type="primary" @click="mergeRows" v-show="!isPreview">合并</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="Columns" :table-data="tableData" @selection-change="selectChange" is-type="checkbox" 
      :cell-class="CellClass">
        <template #content_slot="{ row }">
          <div class="tree-table" v-if="row.data && row.data.length > 0">
            <el-table :data="row.data" size="small" header-row-class-name="header-row" border fit>
              <el-table-column label="序号" prop="processSerialNumber" align="center"></el-table-column>
              <el-table-column label="工序内容" prop="processContent" align="center"></el-table-column>
              <el-table-column label="工时(分钟)" prop="workingHours" align="center"></el-table-column>
            </el-table>
          </div>
        </template>
        <template #act_slot="{ row }">
          <el-button type="primary" @click="addRow(row)" size="small" v-show="!isPreview">选 择</el-button>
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
import { computed, reactive, ref } from 'vue';
import { useRoute } from 'vue-router';
import { deepClone, filterParmsFormat, getTheme, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import Process from "./Process.vue"
import { $post, } from '@/utils/request';
import { ElMessage } from 'element-plus';

/* ✨ 1.特殊属性 */
defineEmits<{
  (event: 'submit'): void,
}>()
// 工序
const PROCESS = ref();
const route = useRoute();

// 按钮禁用
const saveAble = computed(()=>{
  return tableData.value.length === 0;
})

const clickRow = ref<any>({});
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
  partsOrderId: [], // 大工序
  routeLineVal: "", // 工艺路线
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
  label: "大工序:",
  prop: "partsOrderId",
  span: 12,
  slot: "partsOrder_slot"
}, {
  prop: "componentDrawingNumber",
  label: "零件图号:",
  span: 6,
}, {
  prop: "routeLineVal",
  label: "工艺路线:",
  span: 6,
},]

const Columns = [
  {
    label: "零件图号",
    prop: "componentDrawingNumber",
    width: 'auto',
  }, {
    label: "零件名称",
    prop: "componentDrawingName",
    width: 'auto',
  }, {
    label: "需求量",
    prop: "qty",
    width: 'auto',
  }, {
    label: "批次号",
    prop: "batchNo",
    width: 'auto',
  }, {
    label: "工艺路线",
    prop: "routeLine",
  }, {
    label: "工序内容",
    prop: "data",
    slot: "content_slot",
    width: 260,
  }, {
    label: "选择工序",
    prop: "id",
    slot: "act_slot",
    width: 'auto',
  }
]
//数据
const cacheTableData = ref<any[]>([]);
const tableData = ref<any[]>([]);
// 表格选择
const selections = ref<any[]>([]);

// 大工序下拉选项
const PartsOrderOptions = ref<any[]>([]);

// 选中暂存：主表勾选行 key 集合
const selectDataMap = ref<Map<string, boolean>>(new Map());
// 选中暂存时快照每个批次下已选中的工序（子表勾选项），预览/保存时用此数据
const stashDispatchOrdersMap = ref<Map<string, any[]>>(new Map());

function selectStash() {
  selections.value.forEach((item: any) => {
    selectDataMap.value.set(item.batchOrderId, true);
    // 快照工序数据
    const fromData = Array.isArray(item.data) ? item.data : [];
    const fromOrders = (item.balanceDispatchOrders || []).filter((o: any) => o.check !== false);
    const selectedOrders = fromData.length > 0 ? fromData : fromOrders;
    stashDispatchOrdersMap.value.set(item.batchOrderId, selectedOrders);
  });
  ElMessage.success("选中暂存成功");
}

function cancelStash() {
  selections.value.forEach((item: any) => {
    selectDataMap.value.delete(item.batchOrderId);
    stashDispatchOrdersMap.value.delete(item.batchOrderId);
  });
  loadData();
}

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
        firstRow.data = deepClone(firstRow.balanceDispatchOrders);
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


// 类名
const CellClass = ({ row }: any) => {
  if (selectDataMap.value.has(row.batchOrderId)) {
    return "check-bg"
  }
  return ""
}
/* ✨ 3.功能按钮函数 */
// 初始化
function init(data: any) {
  console.log(data);
  
  if (data) {
    loadPartsOrder(data.id);
    Object.assign(formData, data);
  }
}

// 查询大工序
function loadPartsOrder(partsOrderId: string) {
  let data: any[] = [
    {
        "filed": "MomIsProBalance",
        "compare": 0,
        "value": "1",
    }
  ];

  // 如果有 momFactoryName 参数，添加工厂筛选条件
  const momFactoryName = route.query.momFactoryName as string;
  if (momFactoryName) {
    data.push({
        "filed": "Workshop.Workshop_MomFactoryName",
        "compare": 6,
        "value": momFactoryName,
    });
  }
  $post(`/api/dgmompt/dgmomgl/v1.0/yjygsdgxzb_frm/extension/filter`, filterParmsFormat(data))
    .then((res: any) => { 
      PartsOrderOptions.value = res.returnValue.result || [];
      visible.value = true;
    })
}

// 加载数据
function loadData() {
  // 如果有 momFactoryName 参数，添加工厂筛选条件
  const momFactoryName = route.query.momFactoryName as string;
  return $post(`/api/dgmompt/dgmomgl/v1.0/outSourcing/os/balanced/${formData.id}/102`, formData.partsOrderId).then((res: any) => {
    cacheTableData.value = res.balanceBatchOrders || [];
    // 如果工厂名称包含103 ，就过滤掉componentDrawingName字段包含“大屏”的数据
    if (momFactoryName && momFactoryName.includes("103")) {
      cacheTableData.value = cacheTableData.value.filter((item: any) => !item.componentDrawingName.includes("大屏"));
    }
    cacheTableData.value.forEach((item: any, index: number) => {
      item.rowIndex = index; // 行号
      item.ColSpanInfo = 1; // 合并行数
      item.spaned = false; // 是否被合并
    });
    tableData.value = res.balanceBatchOrders || [];
    visible.value = true;
    if (cacheTableData.value.length === 0) {
      ElMessage.warning('暂无数据');
      return;
    }
    // 执行前端筛选
    filterTableData();
  });
}

// 前端筛选数据
function filterTableData() {
  let result = cacheTableData.value;
  
  // 零件图号筛选
  if (formData.componentDrawingNumber) {
    result = result.filter((item: any) => 
      item.componentDrawingNumber && item.componentDrawingNumber.toLowerCase().includes(formData.componentDrawingNumber.toLowerCase())
    );
  }
  
  // 工艺路线筛选
  if (formData.routeLineVal) {
    result = result.filter((item: any) => 
      item.routeLine && item.routeLine.toLowerCase().includes(formData.routeLineVal.toLowerCase())
    );
  }
  
  tableData.value = result;
  tableData.value.forEach((item: any) => { 
    item.data = item.balanceDispatchOrders || []; // 工序数据
  });
}

// 预览（只显示选中暂存的主表行）
function Preview() {
  const data = cacheTableData.value.filter((item: any) => selectDataMap.value.has(item.batchOrderId));
  if (data.length === 0) {
    ElMessage.warning("尚未选中暂存数据")
    return;
  }
  tableData.value = data;
  isPreview.value = true;
  tableData.value.forEach((item: any) => {
    // 使用选中暂存时快照的工序列表
    item.data = stashDispatchOrdersMap.value.get(item.batchOrderId) || [];
    item.processCount = item.data?.length ?? 0;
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

  Array.from(selectDataMap.value.keys())
    .filter((id) => id != null && id !== "")
    .forEach((batchOrderId) => {
      // 从缓存数据中查找对应的 partsOrderId
      const rowData = cacheTableData.value.find((item: any) => item.batchOrderId === batchOrderId);
      const partsOrderId = rowData?.partsOrderIdOther;
      if (!partsOrderId) {
        ElMessage.warning("找不到分批订单的部件计划id")
        throw new Error("找不到分批订单的部件计划id")
      }

      const balanceBatchOrder = {
        batchOrderId: batchOrderId,
        mrl: rowData?.mrl || "",
        spec: rowData?.spec || "",
        qty: rowData?.qty || 0,
        balanceDispatchOrders: stashDispatchOrdersMap.value.get(batchOrderId) || []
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
  row.balanceDispatchOrders = row.balanceDispatchOrders || [];
  row.balanceDispatchOrders.forEach((item: any) => { 
    item.qty = row.qty; // 需求量
    item.maxQty = row.qty || 0; // 最大需求量
  });
  PROCESS.value.init(row.balanceDispatchOrders);
  clickRow.value = row;
}
// 保存新增行
function saveRow(arr: any[]) {
  if (selections.value.length === 0) {
    return ElMessage.warning('请选择需要新增的行');
  }
  const data = deepClone(arr);
  
  clickRow.value["data"] = data;
}
/* ✨ 4.事件函数 */
// 行选择
function selectChange(data: any[]) {
  selections.value = data || [];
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
  formData.routeLineVal = "";
  visible.value = false;
  remark.value = "";
  selectDataMap.value.clear();
  stashDispatchOrdersMap.value.clear();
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