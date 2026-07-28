<template>
  <el-dialog v-model="visible" title="计划下发" draggable :append-to-body="false" width="90%" :before-close="closeTip"
    top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>计划</h4>
        </div>
        <div class="fx fx-group">
          <div class="item">
            <span>分配班组：</span>
            <el-select v-model="headData.dispatchinggroup" placeholder="请选择班组" filterable @click.once="getGroupOpt"
              :load="selectLoading" clearable value-key="id">
              <el-option v-for="item in selectGroupOpt" :label="item.momteamname" :value="item"></el-option>
            </el-select>
          </div>
          <div class="item">
            <span>计划结束时间：</span>
            <el-date-picker v-model="headData.momcompletetime" placeholder="日期"></el-date-picker>
          </div>
          <el-button style="color: #fff;" :color="__primary" class="item" @click="edits"
            :disabled="planBtnAble">修改选中行</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable isType="checkbox" :columns="(Columns as any)" :table-data="tableData" @selection-change="selectionChange"
        :span-method="arraySpanMethod">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #num_edit="{ row }">
          <el-input v-model.number="row.issuedqty" type="number" @change="summary"></el-input>
        </template>
        <template #group_edit="{ row }">
          <el-select v-model="row.dispatchinggroup" placeholder="请选择班组" filterable @click.once="getGroupOpt" clearable>
            <el-option v-for="item in selectGroupOpt" :label="item.momteamname" :value="item.id"></el-option>
          </el-select>
        </template>
        <template #star_date="{ row }">
          <el-date-picker v-model="row.momcompletetime" placeholder="日期" style="width: 150px;"></el-date-picker>
        </template>
      </VTable>
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
          <h4>库存</h4>
        </div>
        <div class="fx fx-group">
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="likuColumns" :table-data="tableData2">
      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="submit">派 发</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { computed, reactive, ref } from 'vue';
import { deepClone, getTheme, parseTime, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VTable from "@/components/table/index.vue";
import { $get, $post, } from '@/utils/request';
import { ElMessageBox, ElNotification, } from 'element-plus';

/* ✨ 1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit'): void,
}>()
interface SpanMethodProps {
  row: any,
  column: any,
  rowIndex: number
  columnIndex: number
}
let selectLoading = ref(false);
// 按钮禁用
const planBtnAble = computed(() => {
  return selections.value.length === 0;
})

/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
// 头部
let headData = reactive({
  dispatchinggroup: { id: '', momteamname: '' },
  momcompletetime: new Date(),
  issuedqty: ""
})
// 表格
const Columns = [/* 字段 */
  {
    label: "工号",
    prop: "jobnumber",
    width: 120,
  }, {
    label: "部件图号",
    prop: "partsdrawingnumber",
  }, {
    label: "孔组件编号",
    prop: "momholeassemblyno",
  }, {
    label: "零件图号",
    prop: "componentdrawingnumber",
    width: 165,
  }, {
    label: "弯管图号",
    prop: "elbowdrawingnumber",
    width: 165,
  }, {
    label: "管子长度",
    prop: "tubelength",
    width: 100,
  }, {
    label: "弯曲半径",
    prop: "bendingradius",
    width: 100,
  }, {
    label: "弯头数量",
    prop: "angleheadqty",
    width: 100,
  }, {
    label: "需求数量",
    prop: "elbowqty",
    width: 100,
  },
  {
    label: "本次派发量",
    prop: "issuedqty",
    slot: "num_edit",
    width: 100,
  }, {
    label: "派发班组",
    prop: "dispatchinggroup",
    slot: "group_edit"
  }, {
    label: "计划结束时间",
    prop: "momcompletetime",
    slot: "star_date",
    width: 200
  }, {
    label: "出产日期",
    prop: "leadtime",
  },
]
const likuColumns = [/* 字段 */
  {
    label: "工号",
    prop: "momjobnumber",
    width: 120,
  }, {
    label: "部件图号",
    prop: "mompartdrawno",
  }, {
    label: "材质",
    prop: "mommaterial",
  }, {
    label: "规格",
    prop: "momspecifications",
  }, {
    label: "长度",
    prop: "momlength",
  }, {
    label: "派发数量",
    prop: "qty",
  }, {
    label: "接长形式",
    prop: "momform",
  }, {
    label: "库存数",
    prop: "momstockqty",
  },
]
//数据
let tableData = ref<any[]>([{
  jobnumber: '',//工号
  mompartorderid: '',//部件图号
  mominventoryquantity: '',//库存
  pendingproduction: '',//待排产量
  schedulableproduction: '',//可排产量
  scheduledproduction: '',//本次排产量
  starttime: null,//开始时间
  endtime: null,//结束时间
  "momtype": 2
}]);
const tableData2 = ref<any[]>([]);
//选中行
let selections = ref<any[]>([]);
//班组
let selectGroupOpt = ref<any[]>([]); //下拉选项

/* ✨ 3.功能按钮函数 */

// 保存
function submit() {
  let msg: string = '';
  let tip: number[] = [];
  tableData2.value.forEach((item: any, index: number) => {
    if (item.qty > item.momstockqty) {
      tip.push(index + 1);
    }
  })
  tableData.value.some((item: any, index: number) => {
    if (item.issuedqty > item.elbowqty - item.completeqty) {
      msg = `第${index + 1}条派发数量超出;`;
      return true;
    } else if (item.issuedqty <= 0) {
      msg = `第${index + 1}条派发数量填写错误;`;
      return true;
    } else if (item.dispatchinggroup === '' || item.dispatchinggroup === null) {
      msg = `第${index + 1}条未选择班组;`;
      return true;
    } else if (item.momcompletetime === '' || item.momcompletetime === null) {
      msg = `第${index + 1}条未选择计划日期;`
      return true;
    }
  })
  if (msg) {
    ElNotification({
      title: '提示',
      message: msg,
      type: 'warning',
    })
    return;
  }
  function main() {
    let query: any = {};
    query["elbowPlanDetails"] = tableData.value.map((item: any) => {
      let obj: any = {};
      Object.assign(obj, item);
      obj.momcompletetime = parseTime(obj.momcompletetime, "{y}-{m}-{d}");
      return obj
    })
    $post('/api/dgmompt/dgmomgl/v1.0/ElbowPlan/saveElbowPlanDetailData', query).then((res: any) => {
      ElNotification({
        title: '提示',
        message: '派发成功',
        type: 'success',
      });
      let details: any = {
        "materialsData": tableData2.value,
        "status": null,
        "currentPage": null,
        "pageSize": null,
        "momjobnumber": null,
        "mompartdrawno": null,
        "momconversionseq1": true
      };
      $post('/api/dgmompt/dgmomgl/v1.0/turnOverTask/saveZKData', details).catch((err) => {
        ElNotification.error("库存保存失败！");
      });
      emit("submit");
      reset();
    });
  }
  if (tip.length > 0) {
    ElMessageBox.confirm(`第${tip.join(',')}行在制品库存不足，是否确认派发？`, '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      main();
    }).catch(() => { })
  } else {
    main();
  }
}
// 批量编辑
function edits() {
  selections.value.forEach((item: any) => {
    if (item.issuedqty) {
      item.dispatchinggroup = headData.dispatchinggroup.id;
      item.dispatchinggroupname = headData.dispatchinggroup.momteamname;
      item.momcompletetime = headData.momcompletetime;
    }
  })
}

/* ✨ 4.事件函数 */

// 子表多选
function selectionChange(arr: any[], cb: Function) {
  let selectArr: any[] = []; // 选中数据

  if (selections.value.length > arr.length && arr.length !== 0) {
    let cancelNos: string = ""; // 取消的编号
    let ids: string[] = arr.map((item: any) => item.id); // arr的id
    selections.value.some((row: any) => {
      if (!ids.includes(row.id)) {
        cancelNos = row.momholeassemblyno || "lxd"; // 记录取消的编号
        return true;
      }
    })
    // 取消勾选
    selectArr = selections.value.filter((row: any, index: number) => {
      if (row.momholeassemblyno === cancelNos) { // 取消同编号的行
        cb(row, false);
        return false;
      }
      return true;
    })
  } else {
    const selectObj: Record<string, boolean> = {}; // 选中数据对象
    // 勾选
    arr.forEach(row => {
      if (row.status === "2") {
        cb(row, false);
      } else {
        row.momholeassemblyno ? (selectObj[row.momholeassemblyno] = true) : (selectArr.push(row));
      }
    })
    // 勾选上相同孔组件的其他行
    tableData.value.forEach((row: any) => {
      if (row.momholeassemblyno && selectObj[row.momholeassemblyno]) {
        cb(row, true);
        selectArr.push(row);
      }
    })
  }
  selections.value = selectArr;
}

// 表格合并方法
const arraySpanMethod = ({ row, column, rowIndex, columnIndex }: SpanMethodProps) => {
  if (columnIndex === 4) {
    if (row.ColSpanInfo) {
      return [row.ColSpanInfo, 1]
    } else if (row.spaned) {
      return {
        rowspan: 0,
        colspan: 0,
      }
    } else {
      return {
        rowspan: 1,
        colspan: 1,
      }
    }
  }
}

// 数量汇总
function summary() {
  // 创建一个映射，方便通过id快速查找arr1中的数据
  const idToNumberMap = new Map();
  tableData.value.forEach(item => {
    idToNumberMap.set(item.id, item.issuedqty);
  });

  // 遍历arr2，通过ids匹配arr1中的数据，并将number值累加到qty上
  tableData2.value.forEach(item => {
    const ids = item.ids.split(',');
    let totalNumber = 0;
    ids.forEach((id: string) => {
      if (idToNumberMap.has(id)) {
        totalNumber += idToNumberMap.get(id);
      }
    });
    item.qty = totalNumber;
  });
}


/* ✨ 5.默认执行函数 */

// 获取班组
async function getGroupOpt() {
  selectLoading.value = true;
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/teamData', {}, false);
  selectGroupOpt.value = res.data;
  selectLoading.value = false;
}

// 初始化
function init(data: any[]) {
  tableData.value = deepClone(data);
  tableData.value.forEach((item: any) => {
    item.issuedqty = item.elbowqty - item.completeqty;
    if (item.dispatchinggroup) {
      selectGroupOpt.value.push({ id: item.dispatchinggroup, momteamname: item.dispatchinggroupname })
    }
  })
  $post('/api/dgmompt/dgmomgl/v1.0/ElbowPlan/queryQty', { elbowPlanDetails: tableData.value }).then((res) => {
    tableData2.value = res.materialsVo.materialsData || [];
    summary();
    visible.value = true;
  });//查库存
}
// 关闭提示
function closeTip(done: Function) {
  ElMessageBox.confirm('内容尚未保存，确认关闭？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    reset();
    done();
  }).catch(() => { })
}
// 关闭
function reset() {
  tableData.value = [];
  headData.dispatchinggroup = { id: '', momteamname: '' };
  headData.momcompletetime = new Date();
  visible.value = false;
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
</style>