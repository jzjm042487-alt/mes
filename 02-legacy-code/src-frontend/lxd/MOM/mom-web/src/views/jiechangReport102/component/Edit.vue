<template>
  <el-dialog v-model="visible" width="94%" :title="titleText" :before-close="handleClose" top="3vh">
    <div class="dialog-body">

      <el-divider content-position="left" style="margin-top: 10px;">
        <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
        <span>产线选择</span></el-divider>
      <span class="label-mg">产线：</span><label v-loading="cxLoading" element-loading-svg-view-box="-25, -25, 100, 100"
        v-show="modalType !== 2">
        <el-select v-model="chanxian" placeholder="产线设备" style="width: 280px;">
          <el-option v-for="item in CXoptions" :label="item.label" :value="item.id"></el-option>
        </el-select>
      </label>
      <el-input v-model="chanxianTxt" v-show="modalType === 2" disabled style="width: 350px;"></el-input>
      <span class="label-mg">班组：</span><label v-loading="cxLoading" element-loading-svg-view-box="-25, -25, 100, 100">
        <el-select v-model="classInfo" placeholder="请选择班组" value-key="id" filterable>
          <el-option v-for="item in classOption" :label="item.momteamname" :value="item" :key="item.id"></el-option>
        </el-select>
      </label>
      <!-- 分割线 -->
      <el-divider></el-divider>
      <div class="tree_and_table">
        <!-- 标题 -->
        <el-row>
          <el-col :span="6" class="title-box fx-b-c">
            <h4>部件选择</h4>
            <el-input v-model="filterText" clearable placeholder="筛选工号、部件号" />
          </el-col>
          <el-col :span="18" class="fx-b-c title-box">
            <h4>零件计划选择</h4>
            <div>
              <el-button type="primary" @click="publicPlan" size="small" :disabled="publicAble" style="color: #fff;" :color="__primary">共用排产</el-button>
              <el-button type="primary" @click="addPlan" size="small" style="color: #fff;" :color="__primary">添加计划</el-button>
            </div>
          </el-col>
        </el-row>
        <!-- 内容 -->
        <el-row>
          <!-- 部件-零件 -->
          <el-col :span="6" class="tree-box" v-loading="treeLoading" element-loading-svg-view-box="-25, -25, 100, 100">
            <el-tree v-if="chanxian" :data="partTree" :props="treeProps" default-expand-all @node-click="handleNodeClick"
              lazy :load="getPartData" :filter-node-method="filterNode" :highlight-current="true" ref="treeRef" />
            <p v-else style="margin-top: 20px;color: #999;text-align: center;">请先选择产线</p>
          </el-col>
          <el-col :span="18" class="table-box" v-loading="pieceLoading" element-loading-text="加载中...">
            <VTable isType="checkbox" :isIndex="false" :columns="(pieceColumns as any)" :table-data="pieceData"
              @selection-change="pieceChange" style="padding: 0;" ref="PIECE" :cell-class="disableClass" :row-click="selectable">
              <!-- 本次排产 -->
              <template #want_num="{ row }">
                <el-input v-model="row.quantity" type="number"  @input="qtyRule"></el-input>
              </template>
              <template #pinfa_slot="{ row }">
                <el-input v-model="row.spelling"></el-input>
              </template>
              <template #star_date="{ row }">
                <el-date-picker v-model="row.starttime" placeholder="日期" style="width: 100%;"
                  v-if="row.showtime"></el-date-picker>
                <el-input v-model="row.starttime" placeholder="日期" readonly prefix-icon="Calendar"
                  @click="() => { row.showtime = true; }" v-else></el-input>
              </template>
              <template #end_date="{ row }">
                <el-date-picker v-model="row.endtime" placeholder="日期" style="width: 100%;"
                  v-if="row.showtime"></el-date-picker>
                <el-input v-model="row.endtime" placeholder="日期" readonly prefix-icon="Calendar"
                  @click="() => { row.showtime = true; }" v-else></el-input>
              </template>
            </VTable>
          </el-col>
        </el-row>
      </div>
      <!-- 预览 -->
      <el-divider content-position="left" style="margin-bottom: 15px;">
        <span class="f-title-icon f-text-orna-manage"><i class="f-icon f-icon-page-title-administer"></i></span>
        <span>计划预览</span>
      </el-divider>
      <div class="fx-col">
        <div class="fx-e-c fx-group">
          <div class="item">
            <span>计划开始时间：</span>
            <el-date-picker v-model="starttime" placeholder="日期" format="YYYY-MM-DD"></el-date-picker>
          </div>
          <div class="item">
            <span>计划结束时间：</span>
            <el-date-picker v-model="endtime" placeholder="日期" format="YYYY-MM-DD"></el-date-picker>
          </div>
          <el-button type="primary" class="item" @click="edits" size="small" style="color: #fff;" :color="__primary">修改选中行</el-button>
          <el-button type="danger" @click="removePlan" :disabled="moveAble" size="small" plain>移除计划</el-button>
        </div>
        <div v-loading="planLoading" element-loading-svg-view-box="-25, -25, 100, 100" style="min-height: 150px;">
          <VTable is-type="checkbox" :columns="(planColumns as any)" :table-data="planData" ref="V_Table"
            @selection-change="planChange" style="padding: 0;">
              <!-- 本次排产 -->
            <template #want_num="{ row }">
              <el-input v-model="row.quantity" type="number"
                @input="qtyRule"></el-input>
            </template>
            <template #star_date="{ row }">
              <el-date-picker v-model="row.starttime" placeholder="日期" style="width: 100%;"></el-date-picker>
            </template>
            <template #end_date="{ row }">
              <el-date-picker v-model="row.endtime" placeholder="日期" style="width: 100%;"></el-date-picker>
            </template>
          </VTable>
        </div>
      </div>

    </div>
    <!-- 底部按钮 -->
    <template #footer>
      <div class="fx-e-c">
        <el-button @click="reset">取 消</el-button>
        <el-button type="primary" @click="submit" style="color: #fff;" :color="__primary">
          确 认
        </el-button>
      </div>
    </template>

    <PublicEdit @submit="submitEdit" ref="EDIT"></PublicEdit>
  </el-dialog>
</template>
<script lang='ts' setup>
import { ref, computed, watch } from 'vue';
import { ElMessageBox, ElNotification } from "element-plus";
import VTable from "@/components/table/index.vue";
import { $get, $post } from '@/utils/request';
import { isEmpty, parseTime,Theme } from "@/utils/tool.ts";
const { __primary }= Theme;
import Node from './node';
import PublicEdit from "./PublicPlan.vue";

/* ✨ 特殊值 */
const V_Table = ref();
const PIECE = ref();
const treeRef = ref();
const EDIT = ref();

const emit = defineEmits<{
  (event: 'submit'): void,
}>()
// 标题
const titleText = computed(() => {
  switch (modalType.value) {
    case 0:
      return '排产-新增'
      break;
    case 1:
      return '整圈排产-新增'
      break;
    case 2:
      return '接长计划-编辑'
      break;
    default:
      return '弹窗'
      break;
  }
})
//编辑的数据无法移除
let moveAble = computed((): boolean => {
  return modalType.value === 2 && selectPlan.value.some((item: any) => item.id === planData.value[0].id)
})
//共用排产
let publicAble = computed((): boolean => {
  return selectPiece.value.length !== 1;
})
/* ✨ 2.变量声明 =》=》=》=》=》=》*/
let visible = ref(false);
let modalType = ref(0);//弹窗类型 
let modes = ref(0);//0.公用排产 1.整圈排产 2.编辑
//产线
let chanxian = ref("");
// 产线选项
let CXoptions = ref<any[]>([]);
let cxLoading = ref(false);// 产线loading

//班组
let classInfo = ref<any>(null);
let classOption = ref<any[]>([]);
// 部件信息
let cacheInfo = ref<any>({ jobnumber: '', partnumber: '', partid: '' });//暂存工号、部件图号、部件id

// 部件树选项
let partTree = ref([]);
// 部件树配置
const treeProps = {
  children: 'children',
  label: 'label',
  isLeaf: 'leaf',
}
let treeLoading = ref(false);// 部件树loading
//过滤
const filterText = ref('');
const filterNode = (value: string, data: any) => {
  if (!value) return true
  return data.label.includes(value)
}

//零件字段 
let endtime = ref('');//结束日期
let starttime = ref('');//开始日期
const pieceColumns = [
  {
    label: "管圈图号",
    prop: "tubecoilnumber",
  }, {
    label: "元件图号",
    prop: "tubecoilno",
  }, {
    label: "需求量",
    prop: "requirement",
    width: 100,
  }, {
    label: "已排产量",
    prop: "scheduledproduction",
    width: 100,
  }, {
    label: "待排产量",
    prop: "scheduleproduction",
    width: 100,
  }, {
    label: "本次排产量",
    prop: "quantity",
    width: 100,
    slot: 'want_num',
  }, {
    label: "拼法预览",
    prop: "spellingpreview",
  }, {
    label: "开始日期",
    prop: "starttime",
    slot: "star_date",
    width: 200,
  }, {
    label: "结束日期",
    prop: "endtime",
    slot: 'end_date',
    width: 200
  },]
// 零件表格
const pieceData = ref([]);
let pieceLoading = ref(false);// 零件loading
let selectPiece = ref([]);//选中的零件计划

//计划预览字段 
const planColumns = [{
  label: "工号",
  prop: "jobnumber",
}, {
  label: "部件图号",
  prop: "partnumber",
}, {
  label: "管圈图号",
  prop: "tubecoilnumber",
}, {
  label: "元件图号",
  prop: "tubecoilno",
}, {
  label: "本次排产量",
  prop: "quantity",
  slot: "want_num"
}, {
  label: "拼法",
  prop: "spelling",
}, {
  label: "是否整圈",
  prop: "momisfullturn",
  width: 100,
  format: (...data: any[]) => data[2] == 1 ? '是' : '否'
}, {
  label: "连续管段",
  prop: "nos",
}, {
  label: "班组",
  prop: "teamname",
}, {
  label: "开始日期",
  prop: "starttime",
  slot: "star_date",
  width: 200,
}, {
  label: "结束日期",
  prop: "endtime",
  slot: "end_date",
  width: 200,
},]
// 计划预览表格
let planQty = ref<{ [x: string]: number[] }>({});// 数量校验 id:number
let planData = ref<{ [x: string]: any }[]>([]);
let planidStr = ref<{[id:string]:boolean}>({});//计划预览的id
let selectPlan = ref([]);//选中的计划
let planLoading = ref(false);// 计划loading

let chanxianTxt = ref('');//编辑计划

/* 3.事件函数 =》=》=》=》=》=》 */

// 获取部件树数据
async function getPartData(node: Node, resolve: (data: any) => void) {
  if (node.level === 0) {
    treeLoading.value = true;
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getPartSelectionData102', {}, false);
    treeLoading.value = false;
    resolve(res.data);
  }
  else if (node.level === 1) {
    resolve(node.data.children);
  }
  else if (node.level === 2) {
    resolve(node.data.jobAndParts);
  }
  else if (node.level === 3) {
    cacheInfo.value.jobnumber = node.data.jobnumber;
    cacheInfo.value.partnumber = node.data.partsdrawingnumber;
    cacheInfo.value.partid = node.data.id;
    resolve([]);
  }
  else if (node.level === 4) {
    pieceLoading.value = true;
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getComponentSelectionData102/' + node.data.id + '/0', {}, false);
    pieceLoading.value = false;
    pieceData.value = res.data;
    // 加载零件信息
    resolve([]);
  }

}

// 关闭
function reset() {
  partTree.value = [];
  planData.value = [];
  pieceData.value = [];
  chanxian.value = "";
  chanxianTxt.value = '';
  selectPlan.value = [];
  selectPiece.value = [];
  classInfo.value = null;
  visible.value = false;
  planQty.value = {};
  filterText.value = "";
}
// 关闭提示
function handleClose(done: Function) {
  ElMessageBox.confirm("内容尚未保存，确认关闭？", '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      reset();
      done();
    })
    .catch(() => { });
}

// 部件树点击
const handleNodeClick = async (data: any) => {
  //点击了具体的零件
  if (data.able) {
    pieceLoading.value = true;
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getComponentSelectionData102/' + data.id + '/0', {}, false);
    pieceLoading.value = false;
    pieceData.value = res.data;
    pieceData.value.forEach((item: any) => {
      item.MomBatchProductionOrderld = data.id;
      item.jobnumber = cacheInfo.value.jobnumber;
      item.partnumber = cacheInfo.value.partnumber;
      item.partid = cacheInfo.value.partid;
      item.quantity = item.scheduleproduction;
    });
    // setPlanQty();
    return;
  }
  //点击部件
  if (data.jobnumber) {
    cacheInfo.value.jobnumber = data.jobnumber;
    cacheInfo.value.partnumber = data.partsdrawingnumber;
    cacheInfo.value.partid = data.id;
    pieceLoading.value = true;
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getComponentSelectionData102/' + data.id + '/0', {}, false);
    pieceLoading.value = false;
    pieceData.value = res.data;
    pieceData.value.forEach((item: any) => {
      item.MomBatchProductionOrderld = data.id;
      item.jobnumber = cacheInfo.value.jobnumber;
      item.partnumber = cacheInfo.value.partnumber;
      item.partid = cacheInfo.value.partid;
      item.quantity = item.scheduleproduction;
      item.showtime = false; // 直接使用date-picker 会出现卡顿
      item.momisfullturn = 1;
    });
    // setPlanQty();
  }
}

/* 4.功能按钮函数 =》=》=》=》=》=》*/

// 添加计划
function addPlan(data?: any[]) {
  let picee: any[] = Array.isArray(data) ? data : selectPiece.value;
  let msg: string = '';
  if (picee.length < 1) {
    msg = '请选择至少一条数据';
  }
  else if (classInfo.value === null) {
    msg = '请选择执行计划的班组';
  }
  else if (chanxian.value == "") {
    msg = '请选择具体的产线';
  }
  selectPiece.value.forEach((v: any, i: number) => {
    if (v.quantity+v.scheduledproduction>v.requirement) {
      msg += `选中的计划排产量超出需求；`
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
  //添加产线、班组等字段
  let arr = picee.map((item: any) => {
    let obj: any = {};
    Object.assign(obj, item);
    obj.momproductionorderid = item.momproductionorderid;
    obj.momproductionlinesid = chanxian.value;//产线id
    obj.teamid = classInfo.value.id;//班组id
    obj.teamname = classInfo.value.momteamname;//班组名称
    return obj;
  });
  planData.value = Array.prototype.concat(planData.value, arr) as never[];
  getPlanQty();
  // setPlanQty();
  planData.value.map((item)=>{
    if (typeof item.id==='string') {
      planidStr.value[item.id] = true;
    }
  })
  PIECE.value.clearSelection();
}
// 移除计划
function removePlan() {
  if (selectPlan.value.length < 1) {
    ElNotification({
      title: '提示',
      message: '请选择至少一条数据',
      type: 'warning',
    })
    return;
  }
  ElMessageBox.confirm("确定要移除已选中的数据吗？", '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      let idStr = '';
      selectPlan.value.forEach((item: any) => {
        idStr += item.id;
        planQty.value[item.id][1] = 0;
        planidStr.value[item.id]=false;
      });
      // setPlanQty();
      planData.value = planData.value.filter((item: any) => {
        if (idStr.indexOf(item.id) === -1) {
          return true;
        }
      });
    });
}
// 提交
async function submit() {
  let msg: string = '';
  if (chanxian.value.length < 3) {
    msg = '请选择具体的产线';
  } else if (planData.value.length === 0) {
    msg = '保存失败！未添加任何计划'
  } else {
    planData.value.some((item: any, index: any) => {
      if ( isEmpty(item.starttime) || isEmpty(item.endtime) || new Date(item.starttime).getTime() > new Date(item.endtime).getTime()) {
        msg = `第${index + 1}行未选择计划日期或计划日期有误`
        return true
      }
      if (item.quantity < 1 || isNaN(item.quantity)) {
        msg = `第${index + 1}行本次排产量有误`
        return true
      }
      if (item.quantity*1+item.scheduledproduction*1>item.requirement*1) {
        msg = `第${index + 1}行本次排产量超出需求`
      }
    })
  }
  if (msg) {
    ElNotification({
      title: '提示',
      message: msg,
      type: 'warning',
    })
    return;
  }
  setPlanQty();
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/saveSelectionData', {
    "extensionDatas": planData.value.map((item: any) => {
      let obj: any = {
        id: item.id,//编辑时新增的数据带“”，编辑时编辑的那条数据带自身id
        momplanquantity: item.quantity,//本次排产数量
        momscheduledproduction: item.momscheduledproduction ? (item.momscheduledproduction - item.quantity) : undefined,//编辑时的排产数变换量
        momproductionlinesid: item.momproductionlinesid,//产线id
        momunitid: item.teamid,//班组id
        momplanstarttime: parseTime(item.starttime),
        momplanendtime: parseTime(item.endtime),
        momblankinglistid: item.momblankingid,//落料单id
        mompartid: item.partid,//部件id
        momspellingid: item.spellingid,//拼法id
        momspellingdetail: item.spelling,//拼法明细
        momproductionorderid: item.momproductionorderid,//生产订单分批id
        // momisfullturn: modes.value,//是否整圈
        momscheduleproduction: item.requirement - item.scheduledproduction,//待排产量
        nos: item.nos,
        momisfullturn: item.momisfullturn,//是否整圈
      };
      return obj;
    })
  });
  if (res.status = 200) {
    ElNotification({
      title: '提示',
      message: '保存成功',
      type: 'success',
    })
    emit("submit");
    reset();
    visible.value = false;
  }
}
// 批量编辑
function edits() {
  selectPlan.value.forEach((item: any) => {
    item.endtime = endtime.value;
    item.starttime = starttime.value;
  })
}
// 初始化
function init(type: number, edit?: any/*编辑的数据*/) {
  modalType.value = type;
  if (type === 2) {
    getPlan(edit.id as string);
    modes.value = edit.modes;
  }
  Promise.all([
    $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getProductionLineData102', {}, false).then((res) => {
      CXoptions.value = res.data;
      visible.value = true;
    }),
    $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/teamData102', {}).then((res) => {
      classOption.value = res.data;
    }),
  ]).then((res) => {
    visible.value = true;
  })
}
// 共用排产
function publicPlan() {
  let msg: string = '';
  if (classInfo.value === null) {
    msg = '请选择执行计划的班组';
  }
  else if (chanxian.value == "") {
    msg = '请选择具体的产线';
  }
  if (msg) {
    ElNotification({
      title: '提示',
      message: msg,
      type: 'warning',
    })
    return;
  }
  EDIT.value.init(selectPiece.value[0]);
}
//共用排产提交
function submitEdit(data: any[]) {
  addPlan(data);
}
// 设置计划数量校验对象
function getPlanQty() {
  planData.value.forEach((v: any) => {
    if (planQty.value[v.id]) {
      planQty.value[v.id][1] = v.quantity;//[(原本)已排产,(暂存)本次排产量]
    } else {
      planQty.value[v.id] = [v.scheduledproduction, v.quantity];//(原本)已排产、(暂存)本次排产量
    }
  });
}
// 设置已排产量
function setPlanQty() {
  pieceData.value.forEach((v: any) => {
    const arr = planQty.value[v.id];
    if (arr !== undefined) {
      v.scheduledproduction = arr.reduce((a, b) => a * 1 + b * 1);
    }
  });
}
// 排产量限制
function qtyRule(row:any) {
  if (row.quantity*1<0) {
    row.quantity = 0;
  }else if (row.quantity*1+row.scheduledproduction*1>row.requirement*1) {
    row.quantity = row.requirement;
  }
}
/* 5.默认执行函数 =》=》=》=》=》=》*/
defineExpose({
  init,
})

watch(filterText, (val) => {
  treeRef.value!.filter(val)
})
// 多选改变
function planChange(val: any) {
  selectPlan.value = val;
}
function pieceChange(val: any) {
  selectPiece.value = val;
}
// 编辑-获取计划
async function getPlan(id: string) {
  planLoading.value = true;
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/modifyExtensionData/' + id, {});
  planLoading.value = false;
  if (res.status == 200) {
    planData.value = res.data.map((item: any) => {
      item.momscheduledproduction = item.quantity;
      item.spelling = item.spellingpreview;
      return item
    });
    const row = res.data[0];
    chanxian.value = row.lineid as never;
    chanxianTxt.value = row.momlinename;
    classInfo.value = { id: row.teamid, label: row.teamname };
  }
  visible.value = true;
}
// 禁用后样式
type rowType = { row: { id: string } }
function disableClass(row: rowType) {
  if (planidStr.value[row.row.id]) {
    return 'grey'
  }
}
// 复选禁用
function selectable(row: { id: string }) {
  return planidStr.value[row.id]
}
</script>
<style scoped lang="scss">
.dialog-body {
  text-align: left;
}

h4 {
  margin-bottom: 0;
}

.label-mg {
  display: inline-block;
  width: 80px;
  padding-top: 5px;
  text-align: right;
}

.fx-group {
  padding-bottom: 5px;
}

.tree_and_table {
  border: 1px solid #dcdfe6;

  .title-box {
    padding: 5px 10px;
    border-bottom: 1px solid #dcdfe6;
    background-color: #fafafa;
  }

  .title-box>h4 {
    text-wrap: nowrap;
    padding-right: 10px;
  }

  .title-box.fx-b-c {
    border-left: 1px solid #dcdfe6;
  }

  // 部件树结构 和 零件表格
  .tree-box {
    overflow: auto;
    max-height: 250px;

    .el-tree {
      width: 400px;
    }
  }

  .table-box {
    border-left: 1px solid #dcdfe6;
    height: 250px;
  }

}
</style>