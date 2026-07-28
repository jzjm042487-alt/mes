<template>
  <el-dialog v-model="visible" width="85%" title="计划换线" top="3vh" :before-close="handleClose">
    <div class="edit-table fx-col">
      <!-- 基本信息 -->
      <el-form :model="headData" label-width="100px" class="fx fx-warp head-form" ref="HEADDATA">
        <el-row style="width: 100%;">
          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item label="工号:">
              <span>
                {{ headData.jobnumber }}
              </span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item label="部件图号:">
              <span>
                {{ headData.partdrawingnumber }}
              </span>
            </el-form-item>
          </el-col>

          <el-col :xl="6" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item label="拼法:">
              <span>
                {{ headData.spelling }}
              </span>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <el-divider style="margin: 0;"></el-divider>
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>计划列表</h4>
        </div>
        <div class="fx fx-group">
        </div>
      </div>
      <VTable is-type="" :columns="(Columns as any)" :table-data="tableData" @selection-change="slectChange"
        style="padding: 0;" :span-method="arraySpanMethod">
        <template #num_slot="{ row }">
          <el-input-number v-model.number="row.momplanquantity" :min="0" :precision="0"></el-input-number>
        </template>
        <template #cx_slot="{ row }">
          <el-select v-model="row.momproductionlinesid" placeholder="请选择产线" style="width: 180px;" filterable>
            <el-option v-for="item in CXoptions" :key="item.id" :label="item.label" :value="item.id">
            </el-option>
          </el-select>
        </template>
        <template #team_slot="{ row }">
          <el-select v-model="row.teamid" placeholder="请选择班组" filterable>
            <el-option v-for="item in groupOption" :label="item.momteamname" :value="item.id"
              :key="item.id"></el-option>
          </el-select>
        </template>
        <template #class_slot="{ row }">
          <el-select v-model="row.momclassesid" placeholder="请选择班次" filterable>
            <el-option v-for="item in classOption" :label="item.momclassesname" :value="item.id"
              :key="item.id"></el-option>
          </el-select>
        </template>
        <template #date_slot="{ row }">
          <el-date-picker v-model="row.momplanendtime" placeholder="日期" style="width: 145px;"
            format="YYYY-MM-DD"></el-date-picker>
        </template>
        <!-- 操作 -->
        <template #action_slot="{ row, index }">
          <el-button type="danger" @click="removeRow(index)" size="small" :disabled="row.removeAble">删除行</el-button>
          <el-button type="primary" @click="addRow(row, index)" size="small">新增行</el-button>
        </template>
      </VTable>
    </div>
    <!-- 底部按钮 -->
    <template #footer>
      <div class="fx-e-c">
        <el-button type="primary" @click="save">保 存</el-button>
        <el-button @click="handleClose">取 消</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang='ts' setup>
import { ElNotification, ElLoadingService } from 'element-plus';
import { ref, reactive, watch } from 'vue';
import VTable from "@/components/table/index.vue";
import { $get, $post } from '@/utils/request';
import { deepClone, parseTime } from '@/utils/tool';
import { SpanMethodProps } from '@/components/table/VTable';



let visible = ref(false);
const tableData = ref<any[]>([]);
const selections = ref<any[]>([]);
const CXoptions = ref<any[]>([]);
const groupOption = ref<any[]>([]);
const classOption = ref<any[]>([]);
// 空行
const EmptyRow = {
  jobnumber: "",
  partdrawingnumber: "",
  componentdrawingno: "",
  momplanquantity: 0,
  momproductionlinesid: "",
  teamid: "",
  momclassesid: "",
  momplanendtime: null,
}
// 头数据
const headData = reactive<{ [key: string]: any }>({});

const emit = defineEmits<{
  (event: 'submit'): void,
}>()

// 表格字段配置
const Columns = [
  {
    label: "零件图号",
    prop: "componentdrawingnumber",
  }, {
    label: "拼法",
    prop: "spelling"
  }, {
    label: "原产线",
    prop: "productionline"
  }, {
    label: "可换线数",
    prop: "momchangeoverqty"
  }, {
    label: "换线数量",
    prop: "momplanquantity",
    slot: "num_slot",
    width: 180,
  }, {
    label: "产线",
    prop: "momproductionlinesid",
    slot: "cx_slot",
    width: 210,
  }, {
    label: "班组",
    prop: "teamid",
    slot: "team_slot",
  }, {
    label: "班次",
    prop: "momclassesid",
    slot: "class_slot",
  }, {
    label: "计划时间",
    prop: "momplanendtime",
    slot: "date_slot",
    width: 180,
  }, {
    label: "操作",
    prop: "groups",
    slot: "action_slot",
    fixed: "right",
    width: 200,
  },
]

/* ✨ 功能函数 */
// 初始化
function init(row: any) {
  Object.assign(headData, row);
  Object.assign(EmptyRow, row);
  EmptyRow.momclassesid = "";
  loadData();
  getOpt();
}
// 加载数据
function loadData() {
  $post('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/withdrawJK/'+headData.status, {
    tasktype: 2,
    taskids: [headData.momBatNo],
  }).then((res) => {
    tableData.value = res.data;
    tableData.value.forEach((item: any, index: number) => {
      item.removeAble = true;
      Object.assign(EmptyRow, item);
      Object.assign(item, EmptyRow);
      item.momplanendtime = new Date();
      item.momchangeoverqty = item.momchangeoverqty*1;
    })
    visible.value = true;
  })
}

// 增加
function addRow(row: any, index: number) {
  const time = row.momplanendtime;
  const newRow = deepClone(row);
  newRow.ColSpanInfo = 0;
  newRow.removeAble = false;
  newRow.momplanendtime = parseTime(time);
  tableData.value.splice(index + 1, 0, newRow);
  merge();
}
// 删除
function removeRow(index: number) {
  tableData.value.splice(index, 1);
  merge();
}

// 保存
function save() {
  let msg: string = '';
  let sum = 0;
  let redRow: any = {};
  const len = tableData.value.length;
  tableData.value.some((item: any, index: any) => {
    if (redRow.componentdrawingnumber === item.componentdrawingnumber && !item.removeAble) {
      sum += item.momplanquantity;
      item.sum = 0;
    } else {
      redRow.sum = sum;
      sum = item.momplanquantity;
      redRow = item;
    }
    if (len === index + 1) {
      redRow.sum = sum;
    }
  })
  tableData.value.some((item: any, index: any) => {
    switch (true) {
      case item.momplanquantity < 1 || isNaN(item.momplanquantity):
        msg = `第${index + 1}行数量有误`;
        break;
      case item.momproductionlinesid === "":
        msg = `第${index + 1}行未选择产线;`;
        break;
      case item.teamid === "":
        msg = `第${index + 1}行未选择班组;`;
        break;
      case item.momclassesid === "":
        msg = `第${index + 1}行未选择班次;`;
        break;
      case item.momplanendtime === null:
        msg = `第${index + 1}行未选择计划日期或计划日期有误`;
        break;
      case item.sum && item.sum !== item.momchangeoverqty:
        msg = `零件图号:${item.componentdrawingnumber} 换线数量不足或者超出`;
        redRow = item;
        break;
      default:
        break;
    }
    return msg;
  })
  if (msg) {
    ElNotification({
      title: '提示',
      message: msg,
      type: 'warning',
    })
    return;
  }

  const LoadSever = ElLoadingService({ text: '下发中...' });
  $post('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/saveSelectionData103ByCh', {
    "changeLineData": tableData.value.map((item: any) => {
      const obj: any = {
        "id": item.id,
        "eid": item.eid,
        "componentdrawingnumber": item.componentdrawingnumber,
        "momchangeoverqty": item.momchangeoverqty,
        "momblankinglistid": item.momblankinglistid,
        "momspellingid": item.momspellingid,
        "extensionData": {
          id: item.jid, // 计划id
          momBatNo: item.momBatNo, // 批次号
          momplanquantity: item.momplanquantity,//本次排产数量
          momproductionlinesid: item.momproductionlinesid,//产线id
          momunitid: item.teamid,//班组id
          momclassesid: item.momclassesid,//班次id
          momplanstarttime: parseTime(new Date()),
          momplanendtime: parseTime(item.momplanendtime),
          momblankinglistid: item.momBlankingListId,//落料单id
          mompartid: item.momPartId,//部件id
          momspellingid: item.momSpellingId,//拼法id
          momspellingdetail: item.spelling,//拼法明细
          batchOrderId: item.momBatchProductionOrderId,//生产订单分批id
          momdischargelength: item.momDischargeLength,//排料长度
          momlength: item.momLength,
          compOrderId: item.momProductionOrderId,
          dispDetailId: item.momdispatchingdetailorderid,
        },
      }
      return obj;
    }),
  }, false).then((res) => {
    if (res.status == 200) {
      $post("/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/automaticAssemblyWeldingLine", res.data, false)
        .then((res) => {
          $post("/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/issued", res.data, false).then((res1) => {
            if (res1.status == 200) {
              LoadSever.close();
              ElNotification({
                title: '提示',
                message: '保存成功',
                type: 'success',
              })
              reset();
              visible.value = false;
            }
          }).catch((err) => {
            // ElNotification.warning("同步物料需求失败");
            LoadSever.close();
            visible.value = false;
          })
        })
        .catch((err) => {
          LoadSever.close();
          visible.value = false;
          ElNotification({
            title: '提示',
            message: '计划下发集控失败',
            type: 'warning',
          })
        })
    }
  }).catch((err) => {
    ElNotification({
      title: '提示',
      message: '下发计划失败',
      type: 'warning',
    })
    LoadSever.close();
  });
}

/* ✨ 默认函数 */

// 获取下拉框数据
function getOpt() {
  Promise.all([
    $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getProductionLineData103', {}, false),
    $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/teamData', {}, false),
    $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/classData', {}, false),
  ]).then((resArr: any[]) => {
    CXoptions.value = [];
    resArr[0].data.forEach((item: any) => {
      if (item.children && Array.isArray(item.children)) {
        item.children.forEach((i: any) => {
          i.children.forEach((c: any) => {
            c.label.includes("对接焊") && CXoptions.value.push(c);
          })
        })
      }
      return item.children
    });
    const len = CXoptions.value.length;
    [CXoptions.value[len - 1], CXoptions.value[len - 2]] = [CXoptions.value[len - 2], CXoptions.value[len - 1]];

    groupOption.value = resArr[1].data;
    classOption.value = resArr[2].data;

  })
}

// 合并
function merge() {
  // 构造合并信息
  let readRow: any = {}; // 读取的行数据
  tableData.value.forEach((item: any, index: number) => {
    if (item.componentdrawingnumber === readRow.componentdrawingnumber) {
      readRow.ColSpanInfo = readRow.ColSpanInfo ? readRow.ColSpanInfo + 1 : 2; // 合并行数
      item.spaned = true; // 被合并
    } else {
      item.ColSpanInfo = 0; // 重置合并行数
      readRow = item;
    }
  });
}

// 合并参数解析
const arraySpanMethod = ({ row, column, rowIndex, columnIndex }: SpanMethodProps) => {
  if (columnIndex > 0 && columnIndex < 5) {
    if (row.ColSpanInfo) {
      return [row.ColSpanInfo, 1]
    } else if (row.spaned) {
      // 被合并
      return {
        rowspan: 0,
        colspan: 0,
      }
    } else {
      // 正常
      return {
        rowspan: 1,
        colspan: 1,
      }
    }
  }
}

// 关闭
function reset() {
  tableData.value = [];
  visible.value = false;
}
// 选择变化
function slectChange(val: any) {
  selections.value = val;
}
// 关闭提示
function handleClose(done: Function) {
  reset();
  emit("submit");
}

watch(tableData.value, (val: any) => {
  tableData.value.forEach((item: any, i: number) => { item.index = i })
})

defineExpose({
  init,
})
</script>

<style scoped>
.el-form-item {
  font-weight: bold;
}
</style>