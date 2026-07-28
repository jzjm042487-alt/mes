<template>
  <el-dialog v-model="visible" title="零件选择" draggable :append-to-body="false" width="90%" :before-close="reset"
    top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <nav>
        <VForm :form-data="formData" :field-conf="fieldConf" @submit="loadData">
          <template #job_slot>
            {{ formData.momJobNumber }}
          </template>
          <template #parts_slot>
            {{ formData.momPartsDrawingNumber }}
          </template>
          <!-- 工艺路线 -->
          <template #slot_routeline>
            <el-select v-model="formData.routeLineLabel" placeholder="请选择" @change="loadData" clearable
              :disabled="isPreview">
              <el-option v-for="item in routeLineOptions" :key="item.value" :label="item.label" :value="item.value">
              </el-option>
            </el-select>
          </template>
          <!-- 车间 -->
          <template #slot_workshop>
            <el-select v-model="formData.momWorkshop" placeholder="请选择" @change="loadData" clearable @clear="loadData"
              :disabled="isPreview">
              <el-option v-for="item in workshopOptions" :key="item.value" :label="item.label" :value="item.value">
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
          <el-button type="primary" @click="insertContent">填充工序</el-button>
          <el-button type="primary" @click="mergeRows" v-show="!isPreview">合并</el-button>
          <el-button type="primary" @click="selectStash" :disabled="isPreview">选中暂存</el-button>
          <el-button type="warning" @click="cancelStash" v-show="isPreview">取消暂存</el-button>
          <b class="total-hours" v-show="isPreview">暂存工时：<b class="total-num">{{ totalWorkingHours }}&nbsp;</b>分钟</b>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="Columns" :table-data="tableData" @selection-change="selectChange" is-type="default"
        ref="VTABLE" :tree="ChildTreeCof" :cell-class="CellClass" row-key="batchOrderId"
        :expand-row-keys="expandedRowKeys">

        <template #act_slot="{ row, index }">
          <el-button type="primary" @click="copyRow(row, index)" size="small"
            v-if="!row.isCopied && !isPreview">复制行</el-button>
          <el-button type="primary" @click="copyContent(row)" size="small" v-show="row.data && row.data.length > 0">复制工序</el-button>
          <el-button type="danger" @click="deleteRow(row, index)" size="small"
            v-if="row.isCopied && !isPreview">删除</el-button>
        </template>

        <template #content_slot="{ row }">
          <div class="tree-table" v-if="isPreview?row.p_data?.length:row.data?.length">
            <!-- 内部子表：外层 div 已用 @click.stop 防止冒泡触发展开折叠；预览时不显示复选框 -->
            <el-table :ref="(el: any) => setSubTableRef(row, el)" :data="isPreview?row.p_data:row.data" size="small" border
              @selection-change="(val: any[]) => handleSubSelection(val, row)"
              header-row-class-name="header-row" :cell-class-name="treeCellClass">
              <el-table-column v-if="!isPreview" type="selection" width="55" />
              <el-table-column label="序号" prop="processSerialNumber" align="center" width="70"></el-table-column>
              <el-table-column label="工时(分钟)" prop="workingHours" align="center" width="110"></el-table-column>

              <el-table-column label="工序名称" prop="processName" align="left">
                <template #default="{ row }">
                  <el-input v-model="row.processName" placeholder="" size="small"></el-input>
                </template>
              </el-table-column>
            </el-table>
          </div>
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
        <el-button style="color: #fff;" :color="__primary" @click="Save" :disabled="saveAble" v-show="isPreview">保
          存</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { computed, nextTick, reactive, ref } from 'vue';
import { debounce, deepClone, getTheme, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $get, $post, } from '@/utils/request';
import { ElMessage } from 'element-plus';
import { v4 as uuidv4 } from 'uuid';


/* ✨ 1.特殊属性 */
defineEmits<{
  (event: 'submit'): void,
}>()

const VTABLE = ref<any>(null);
// 总计工时
const totalWorkingHours = ref(0);

// 按钮禁用
const saveAble = computed(() => {
  return tableData.value.length === 0;
})

// 工艺路线下拉选项
const routeLineOptions = ref<any[]>([])
// 车间下拉选项
const workshopOptions = ref<any[]>([])

const modalType = ref(0); // 弹窗类型 0:正常申请 1:整部件申请
// 备注
const remark = ref("");

// 选中暂存时快照每个批次下已选中的工序（子表勾选项），预览/保存时用此数据，避免被后续 loadData 等覆盖
const stashDispatchOrdersMap = ref<Map<string, any[]>>(new Map());
// 暂存
function selectStash() {
  if (selections.value.length === 0) {
    ElMessage.warning("请先选择要暂存的数据");
    return;
  }
  selections.value.forEach((item: any) => {
    // 从subTableRefs中获取子表选中项
    const DomTable = subTableRefs.value[item.batchOrderId];
    if (DomTable) {
      const list = DomTable.getSelectionRows();
      // 没有选中的都设置为false
      item.data.forEach((r: any) => {
        r.check = false;
      });
      // 选中的都设置为true
      list.forEach((r: any) => {
        r.check = true;
      });

      item.workingHours = list.reduce((acc: number, cur: any) => acc + (cur.workingHours || 0), 0);
      item.processCount = list.length;
      item.p_data = list;
      const cacheList:any[] = [];
      list.forEach((r: any) => {
        cacheList.push(r);
      });
      stashDispatchOrdersMap.value.set(item.batchOrderId, cacheList);
    } else {
      // 没有Dom时，默认为 用户未展开子表格，直接勾选了并暂存，这种情况直接添加所有子级工序
      item.data.forEach((r: any) => {
        r.check = true;
      });
      item.workingHours = item.data.reduce((acc: number, cur: any) => acc + (cur.workingHours || 0), 0);
      item.processCount = item.data.length;
      item.p_data = item.data;
      const cacheList:any[] = [];
      item.data.forEach((r: any) => {
        cacheList.push(r);
      });
      stashDispatchOrdersMap.value.set(item.batchOrderId, cacheList);
    }
  });
  ElMessage.success("选中暂存成功");
}

const cancelStash = () => {
  selections.value.forEach((item: any) => {
    stashDispatchOrdersMap.value.delete(item.batchOrderId);
  });
  Preview();
}

// 内部子表 ref，用于默认全选
const subTableRefs = ref<Record<string, any>>({});

// 内部子表挂载后默认选中所有子项（与 check 状态一致）
function setSubTableRef(parentRow: any, el: any) {
  if (!el || !parentRow) return;
  const key = parentRow.batchOrderId;
  if (key) subTableRefs.value[key] = el;
}

// 受控展开：已展开行的 batchOrderId 列表，避免子内容点击导致误折叠
const expandedRowKeys = ref<string[]>([]);


// 加载子表树 插槽 和 展开
const ChildTreeCof = {
  slot: "content_slot",
  click: function (row: any, expandedRows: any[]) {
    const cacheData = stashDispatchOrdersMap.value.get(row.batchOrderId);
    // 如果没有被选中缓存，且属于展开操作，就默认选中子表所有
    if (!cacheData && expandedRows.length > 0) { 
      console.log("没有缓存");
      
      nextTick(() => {
        const DomTable = subTableRefs.value[row.batchOrderId];
        if (DomTable) {
          DomTable.toggleAllSelection();
        }
      })
    } // 如果被选中缓存了，根据选中缓存的数量，如果等于子表数量，就默认选中子表所有，否则就遍历缓存，依次选中这些缓存项
    else if (cacheData) {
      if (cacheData.length === row.balanceDispatchOrders.length) {
        console.log("选中缓存，且等于子表数量");
        
        nextTick(() => {
          const DomTable = subTableRefs.value[row.batchOrderId];
          if (DomTable) {
            DomTable.toggleAllSelection();
          }
        })
      } else {
        console.log("选中缓存，且不等于子表数量");
        nextTick(() => {
          const DomTable = subTableRefs.value[row.batchOrderId];
          if (DomTable) {
            cacheData.forEach((item: any) => {
              DomTable.toggleRowSelection(item, true);
            })
          }
        })
      }
    }
  }
}

// 子表选择。如果选中项长度不为0则将父级也设置为选中
function handleSubSelection(selection: any[], row: any) { 
  if (selection.length > 0) {
    VTABLE.value.toggleRowSelection(row, true);
  }
}

/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);

const isPreview = ref(false); // 是否预览
// 父信息
const formData = reactive<any>({
  "id": "",
  "momJobNumber": "", // 工号
  "momPartsDrawingNumber": "",// 部件号
  componentDrawingName: "", // 零件名称
  componentDrawingNumber: "", // 零件图号
  routeLineLabel: "", // 工艺路线
  momWorkshop: "", // 车间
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
},
{
  label: "车间",
  prop: "momWorkshop",
  span: 6,
  slot: "slot_workshop",
}, {
  prop: "mrl",
  label: "材质:",
  span: 6,
}, {
  prop: "spec",
  label: "规格:",
  span: 6,
},
]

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
  }, {
    label: "批次号",
    prop: "batchNo",
    sort: true,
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
    label: "当前工序条数",
    prop: "processCount",
  }, {
    label: "工时汇总",
    prop: "workingHours",
  }, {
    label: "操作",
    prop: "batchOrderId",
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

const copyData = ref<any[]>([]);



/* ✨ 3.功能按钮函数 */


// 复制行：将当前行深克隆，新行的 batchOrderId 拼接时间戳，插入到当前行下一行
let isCopying = false; // 防止重复复制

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
  // 复制时默认选中所有工序，并为每个工序重新生成 id（用于子表格选中判断）
  if (clonedRow.balanceDispatchOrders) {
    clonedRow.balanceDispatchOrders.forEach((order: any) => {
      order.id = uuidv4();
      order.check = true;
    });
  }
  if (clonedRow.data) {
    clonedRow.data = deepClone(row.data);
    // 复制 data 时也需要重新生成 id
    clonedRow.data.forEach((item: any) => {
      item.id = uuidv4();
    });
  }
  if (clonedRow.data) {
    clonedRow.data = deepClone(row.data);
    // 复制 data 时也需要重新生成 id
    clonedRow.data.forEach((item: any) => {
      item.id = uuidv4();
    });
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
      });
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
  stashDispatchOrdersMap.value.delete(row.batchOrderId);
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
// 初始化
function init(data: any, type: number) {
  modalType.value = type;
  if (data) {
    Object.assign(formData, data);
    return $get(`/api/dgmompt/dgmomgl/v1.0/outSourcing/os/balanced/${formData.id}`, {
    }).then((res: any) => {
      totalWorkingHours.value = 0;
      cacheTableData.value = (res.balanceBatchOrders || [])
        // .filter((item: any) => item.componentDrawingNumber && !item.componentDrawingNumber.includes("MX"));
      // 工艺路线下拉选项map
      const routeLineMap = new Map();
      // 车间下拉选项map
      const workshopMap = new Map();
      cacheTableData.value.forEach((item: any, index: number) => {
        item.rowIndex = index; // 行号
        item.ColSpanInfo = 1; // 合并行数
        item.spaned = false; // 是否被合并
        // 工艺路线下拉选项map
        if (item.routeLine) {
          routeLineMap.set(item.routeLine, item.routeLine);
        }
        if (item.balanceDispatchOrders) {
          item.balanceDispatchOrders.sort((a: any, b: any) => a.processSerialNumber - b.processSerialNumber);
          // 工序数量
          item.processCount = item.balanceDispatchOrders.length;
          // 车间下拉选项map
          if (item.balanceDispatchOrders.length > 0) {
            item.balanceDispatchOrders.forEach((order: any) => {
              order.check = true; // 默认被选中
              order.id = uuidv4();
              order.subName = order.subName ?? order.processName; // 内部子表「子项名称」列
              if (order.workShop) {
                workshopMap.set(order.workShop, order.workShop);
              }
            });
          }
          item.data = deepClone(item.balanceDispatchOrders);// 默认展示全部工序
          
        }
      });
      // 转为下拉选项
      routeLineOptions.value = [...routeLineMap.keys()].map(item => ({
        label: item,
        value: item,
      }));
      // 转为下拉选项
      workshopOptions.value = [...workshopMap.keys()].map(item => ({
        label: item,
        value: item,
      }));
      tableData.value = res.balanceBatchOrders || [];
      visible.value = true;
      loadData();
    });
  }
}

// 加载数据
function loadData() {
  isPreview.value = false;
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
    let keyWord: String = formData.routeLineLabel;
    arr = arr.filter((item: any) => {
      if (modalType.value === 1) {
        // 将数据项的全部工序赋值
      }
      return item.routeLine && item.routeLine === keyWord;
    });
  }
  
  arr.forEach((item: any) => {
    if (item.balanceDispatchOrders && item.balanceDispatchOrders.length > 0) {
      item.balanceDispatchOrders.forEach((order: any) => {
        // 如果有车间选项就筛选balanceDispatchOrders（使用 show 字段控制显示，不影响 check）
        if (formData.momWorkshop !== "") { 
          // show 用于控制是否显示，不影响 check（用户选中状态）
          order.show = order.workShop === formData.momWorkshop;
        }
        order.mrl = item.mrl;
        order.spec = item.spec;
      });
      // balanceDispatchOrders 是全部工序，但 data 用于显示时过滤
      item.data = item.balanceDispatchOrders.filter((o: any) => o.show !== false);
    }
  })
  tableData.value = arr;
}

// 预览（只显示选中暂存的主表行 + 每行在「选中暂存」时快照的子表选中项）
function Preview() {
  const keydata = Array.from(stashDispatchOrdersMap.value.keys());
  if (keydata.length === 0) {
    ElMessage.warning("尚未选中暂存数据")
    // 回到预览状态
    isPreview.value = false;
    return;
  }
  tableData.value = cacheTableData.value.filter((item: any) => keydata.includes(item.batchOrderId));
  isPreview.value = true;
  tableData.value.forEach((item: any) => {
    const p_data = stashDispatchOrdersMap.value.get(item.batchOrderId) || [];
    item.p_data = p_data;
  });
  totalWorkingHours.value = Array.from(stashDispatchOrdersMap.value.values()).reduce((acc: number, cur: any[]) => acc + cur.reduce((a: number, b: any) => a + (b.workingHours || 0), 0), 0);
}
// 取消预览
function cancelPreview() {
  isPreview.value = false;
  loadData();
}

// 保存：直接从暂存数据构建请求体，按 partsOrderId 分类构建 balanceApplyDtos
function Save() {
  // 按 partsOrderId 分类分批订单
  const balanceApplyDtosMap = new Map<string, any[]>();

  // 遍历已选中的 batchOrderId，构建分批订单并按 partsOrderId 分组
  Array.from(stashDispatchOrdersMap.value.keys())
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
        // 如果是复制的数据，要取原始的batchOrderId
        batchOrderId: rowData.isCopied ? rowData.originalBatchOrderId : batchOrderId,
        mrl: stashDispatchOrdersMap.value.get(batchOrderId)?.[0]?.mrl || "",
        spec: stashDispatchOrdersMap.value.get(batchOrderId)?.[0]?.spec || "",
        qty: rowData?.qty || 0,
        balanceDispatchOrders: (stashDispatchOrdersMap.value.get(batchOrderId) || []).map((o: any) =>
          pickDispatchOrderFields(o)
        ),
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
  /*
{
    "remark": "", //申请原因
    "balanceApplyDtos": [ //平衡数据集
        {
            "partsOrderId": "", //部件订单ID
            "balanceBatchOrders": [ //分批订单
                {
                    "batchOrderId": "", //分批订单ID
                    "mrl": "",
                    "spec": "",
                    "qty": 0, //需求量
                    "balanceDispatchOrders": [ //派工单
                        {
                            "dispatchOrderId": "", //派工单ID
                            "processName": "", //工序名称
                            "workingHours": 0.0 //工时
                        }
                    ]
                }
            ]
        }
    ]
}
    */
  const payload = {
    remark: remark.value, // 备注
    balanceApplyDtos,
  };
  $post('/api/dgmompt/dgmomgl/v1.0/outSourcing/os/balanced/apply', payload).then((res: any) => {
    ElMessage.success('保存成功');
    visible.value = false;
    reset();
  });
}

// 只保留后端需要的工序字段，与接口约定一致（不含前端追加的 subName 等）
function pickDispatchOrderFields(order: any) {
  return {
    dispatchOrderId: order.dispatchOrderId,
    processSerialNumber: order.processSerialNumber,
    processCode: order.processCode,
    processName: order.processName,
    processContent: order.processContent,
    workingHours: order.workingHours,
    balanced: order.balanced,
    check: order.check,
    mrl: order.mrl,
    spec: order.spec,
  };
}


// 类名
const CellClass = ({ row }: any) => {
  if (stashDispatchOrdersMap.value.has(row.batchOrderId)) {
    return "check-bg"
  }
  return ""
}
//  子表类 - 选中行高亮（仅对 processSerialNumber 字段列生效）
const treeCellClass = ({ row, column }: any) => {
  if (row.check !== false) {
    return "sub-check-bg"
  }
  return ""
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
  expandedRowKeys.value = [];
  subTableRefs.value = {};
  formData.componentDrawingName = "";
  formData.componentDrawingNumber = "";
  visible.value = false;
  workshopOptions.value = [];
  formData.momWorkshop = "";
  formData.routeLineLabel = "";
  routeLineOptions.value = [];
  stashDispatchOrdersMap.value.clear();
  totalWorkingHours.value = 0;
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

.total-hours {
  margin-left: 20px;
  line-height: 32px;
}

.total-num {
  font-size: 18px;
}

.remark {
  padding: 0 20px 20px 10px;
}


</style>