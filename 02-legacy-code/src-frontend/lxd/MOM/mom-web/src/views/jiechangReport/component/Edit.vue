<template>
  <el-dialog v-model="visible" width="94%" :before-close="handleClose" top="3vh">
    <div class="dialog-body fx-col">
      <div class="header_form">
        <el-divider content-position="left" style="margin-top: 10px;">
          <span class="f-title-icon f-text-orna-manage"><i class="f-icon f-icon-page-title-administer"></i></span>
          <span>{{ titleText }}-计划编辑</span>
          <label element-loading-svg-view-box="-25, -25, 100, 100">
            <span class="label-mg">班组：</span>
            <el-select v-model="groupInfo" placeholder="请选择班组" value-key="id" filterable>
              <el-option v-for="item in groupOption" :label="item.momteamname" :value="item" :key="item.id"></el-option>
            </el-select>
          </label>
          <label><span class="label-mg">班次：</span>
            <el-select v-model="classInfo" placeholder="请选择班次" value-key="id" filterable>
              <el-option v-for="item in classOption" :label="item.momclassesname" :value="item"
                :key="item.id"></el-option>
            </el-select>
          </label>
          <label><span class="label-mg">库存校验：</span>
            <el-switch v-model="scmodel" :active-value="1" :inactive-value="0" active-text="是" inactive-text="否"
              inline-prompt></el-switch>
          </label>
          <label><span class="label-mg">是否生成坡口上料任务：</span>
            <el-switch v-model="momIsPKSL" :active-value="1" :inactive-value="0" active-text="是" inactive-text="否"
              inline-prompt></el-switch>
          </label>
        </el-divider>
        <el-input v-model="chanxianTxt" v-show="modalType === 2" disabled style="width: 350px;"></el-input>

      </div>

      <!-- 部件-零件计划 -->
      <div class="tree_and_table fx-col fx-fill">
        <!-- 标题 -->
        <el-row>
          <el-col :span="6" class="title-box fx-b-c">
            <h4>部件选择</h4>
            <el-input v-model="filterText" clearable placeholder="筛选工号、部件号" />
          </el-col>
          <el-col :span="18" class="fx-b-c title-box">
            <h4>零件计划选择</h4>
            <el-button type="primary" @click="addChanxian" size="small" style="color: #fff;"
              :color="__primary">添加计划</el-button>
          </el-col>
        </el-row>
        <!-- 内容 -->
        <el-row class="fx-fill">
          <!-- 部件-零件 -->
          <el-col :span="5" class="tree-box">
            <div v-loading="treeLoading">
              <el-tree :data="partTree" :props="treeProps" accordion @node-click="handleNodeClick" lazy
                :load="getPartData" :filter-node-method="filterNode" ref="treeRef" />
            </div>
          </el-col>
          <el-col :span="19" class="table-box" v-loading="pieceLoading">
            <VTable isType="checkbox" :isIndex="false" :columns="(pieceColumns as any)" :table-data="pieceData"
              @selection-change="pieceChange" style="padding: 0;" ref="PIECE" :cell-class="disableClass"
              :row-click="selectable" :tree="ChildTreeCof">
              <template #want_num="{ row }">
                <el-input v-model="row.quantity" type="number" @input="qtyRule(row)"
                  :disabled="planidStr[row.id] === 0"></el-input>
              </template>
              <template #pinfa_slot="{ row }">
                <el-input v-model="row.spelling"></el-input>
              </template>
              <template #end_date="{ row }">
                <el-date-picker v-model="row.endtime" placeholder="" style="width: 145px;"></el-date-picker>
              </template>
              <template #tree_slot="{ row }">
                <div class="tree-table">
                  <el-table :data="ChildTreeData[row.spellingid]" size="small" header-row-class-name="header-row" border
                    fit>
                    <el-table-column :index="1" label="序号" width="56" type="index" align="center" />
                    <el-table-column label="长度" prop="momlength" align="center" width="100"></el-table-column>
                    <el-table-column label="材质" prop="mommaterial" align="center" width="100"></el-table-column>
                    <el-table-column label="规格" prop="momspecifications" align="center" width="100"></el-table-column>
                    <el-table-column label="左倒角" prop="momleftchamfer" align="center" width="150"></el-table-column>
                    <el-table-column label="右倒角" prop="momrightchamfer" align="center" width="150"></el-table-column>
                    <el-table-column label="需求数量" prop="qty" align="center" width="100"></el-table-column>
                    <el-table-column label="库存数量" prop="momusenumber1" align="center"></el-table-column>
                  </el-table>
                </div>
              </template>
            </VTable>
          </el-col>
        </el-row>
      </div>
      <!-- 计划预览 🌈-->
      <div class="fx-col preview " v-drag="'top'">
        <div class="fx-e-c fx-group">
          <el-divider content-position="left">
            <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
            <span>计划预览</span>
          </el-divider>
          <span style="white-space: nowrap;margin-left: 24px">计划结束时间：</span>
          <div class="item">
            <el-date-picker v-model="endtime" placeholder="日期"></el-date-picker>
          </div>
          <el-button type="primary" class="item" @click="edits" size="small" style="color: #fff;"
            :color="__primary">修改选中行</el-button>
          <el-button type="danger" @click="removePlan" :disabled="moveAble" size="small" plain>移除计划</el-button>
          <el-button @click="getXBKQtyData" type="primary" class="item" size="small" :disabled="btnAble"
            style="color: #fff;" :color="__primary">库存查询</el-button>
        </div>

        <div v-loading="planLoading" element-loading-svg-view-box="-25, -25, 100, 100" class="preview-box fx-fill">
          <VTable is-type="checkbox" :columns="(planColumns as any)" :table-data="planData"
            @selection-change="planChange" style="padding: 0;">
            <template #end_date="{ row }">
              <el-date-picker v-model="row.endtime" placeholder="" style="width: 145px;"></el-date-picker>
            </template>
            <template #cx_slot="{ row }">
              <el-select v-model="row.momproductionlinesid" placeholder="请选择产线" style="width: 180px;" filterable>
                <el-option v-for="item in CXoptions" :key="item.id" :label="item.label" :value="item.id">
                </el-option>
              </el-select>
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

    <inventoryEdit ref="INVENTORY" />
    <el-dialog title="请选择产线：" v-model="cxVisible" width="30%" append-to-body :close-on-click-modal="false"
      :before-close="() => { cxVisible = false }">
      <div class="item">
        <el-select v-model="chanxian" placeholder="请选择产线" filterable value-key="id">
          <el-option v-for="item in CXoptions" :key="item.id" :label="item.label" :value="item">
          </el-option>
        </el-select>
      </div>
      <template #footer>
        <span>
          <el-button type="primary" @click="addPlan">确认</el-button>
        </span>
      </template>
    </el-dialog>

  </el-dialog>
</template>
<script lang='ts' setup>
import { ref, computed, watch } from 'vue';
import { ElMessageBox, ElNotification, ElLoadingService } from "element-plus";
import VTable from "@/components/table/index.vue";
import { $get, $post } from '@/utils/request';
import { Theme, deepClone, parseTime } from "@/utils/tool.ts";
import inventoryEdit from "./inventory.vue";
const { __primary } = Theme;

import Node from './node';
/* ✨ 特殊值 */
const PIECE = ref();
const treeRef = ref();
const INVENTORY = ref();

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
      return '排产-新增'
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
const btnAble = computed((): boolean => {
  return selectPlan.value.length !== 1
})

/* ✨ 2.变量声明 =》=》=》=》=》=》*/
let visible = ref(false);
const cxVisible = ref(false);
let modalType = ref(0);//弹窗类型 
let modes = ref(0);//0.公用排产 1.整圈排产 2.编辑
let scmodel = ref(1);//是否开启库存校验
// 是下发集控
let momIsPKSL = ref(1);
//产线
let chanxian = ref<any>(null);
// 产线选项
let CXoptions = ref<any[]>([]);

//班组
let groupInfo = ref<any>(null);
let classInfo = ref<any>(null);
let groupOption = ref<any[]>([]);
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
let treeClickNode: any = {}; // 树点击的节点
//过滤
const filterText = ref('');
const filterNode = (value: string, data: any) => {
  if (!value) return true
  return data.label.includes(value)
}
//零件字段 
const pieceColumns = [
  {
    label: "管圈图号",
    prop: "tubecoilnumber",
  }, {
    label: "长度",
    prop: "momlength",
    width: 100,
  }, {
    label: "材质",
    prop: "momMaterial",
  }, {
    label: "规格",
    prop: "momSpecification",
  }, {
    label: "需求量",
    prop: "requirement",
    width: 100,
  }, {
    label: "已排产量",
    prop: "scheduledproduction",
    width: 100,
    format: (row: any, col: any, val: any) => val ? val : 0
  }, {
    label: "待排产量",
    prop: "scheduleproduction",
    width: 100,
    format: (row: any, col: any, val: any) => val ? val : 0
  }, {
    label: "本次排产量",
    prop: "quantity",
    width: 100,
    slot: 'want_num',
  }, {
    label: "拼法预览",
    prop: "spellingpreview",
  }, {
    label: "是否异种钢",
    prop: "momatypeofsteel",
    width: 110,
    format: (...data: any[]) => { return data[2] == 1 ? '是' : '否' }
  }, {
    label: "结束日期",
    prop: "endtime",
    slot: 'end_date',
    width: 200
  },]
// 零件表格
let endtime = ref('');//结束日期
const pieceData = ref([]);
let pieceLoading = ref(false);// 零件loading
let selectPiece = ref([]);//选中的零件计划


// 查询立库库存
async function getLKData(row: any, query: any, onlyQuery = false) {
  const spellingid = row.spellingid;
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/selectTubeQty/${spellingid}`, {})
  return Promise.all(res.data.map((element: any, index: number) => {
    // 从规格中提取外径和壁厚
    let outsideDiameter = "";
    let wallThickness = "";
    if (element.momspecifications) {
      const specRegex = /φ([\d.]+)×([\d.]+)/;
      const match = element.momspecifications.match(specRegex);
      if (match) {
        outsideDiameter = match[1];
        wallThickness = match[2];
      }
    }
    element.index = index;
    element.qty = row.scheduleproduction;
    element.quantity = row.quantity;
    element.momusenumber1 = "查询中...";
    return $post("/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataList",
      {
        warehouseID: "1",
        pageSize: 999,
        currentPage: 1,
        material_length: element.momlength,
        part_no: cacheInfo.value.jobnumber,
        part_drawing_no: cacheInfo.value.partnumber,
        broove_1: element.momleftchamfer ? 1 : 0,
        broove_2: element.momrightchamfer ? 1 : 0,
        material_quality: element.mommaterial,//材质
        outside_diameter: outsideDiameter,//外径
        wall_thickness: wallThickness,//壁厚
        ...query
      },
      {},
      { headers: { Repeat: false } },
      false
    ).then((res) => {
      element.momusenumber1 = res.materialNumber || 0;
    })
  }))
    .then(() => { 
      if (onlyQuery) { ChildTreeCache.value[spellingid] = res.data; } 
      else {
        ChildTreeData.value[spellingid] = res.data;
      }
      return res.data; // 返回数据，确保Promise链完整
    });
}

// 子表树
const ChildTreeData = ref<Record<string, any[]>>({}); //缓存
// 用来做判断的子表信息缓存
const ChildTreeCache = ref<Record<string, any[]>>({}); //缓存

// 加载子表树 插槽 和 展开
const ChildTreeCof = {
  slot: "tree_slot",
  click: function (row: any, expandedRows: any[]) {
    const spellingid: string = row.spellingid;
    const flag = expandedRows.some((item: any) => spellingid === item.spellingid);
    if (flag) {
      getLKData(row, {
        broove_1: 0,
        broove_2: 0,
        pipe_property: "倒角",
      });
    }
  }
}

//计划预览字段 
let planQty = ref<{ [x: string]: number[] }>({});// 数量校验 id:number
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
  label: "长度",
  prop: "momlength",
  width: 100,
}, {
  label: "本次排产量",
  prop: "quantity",
}, {
  label: "拼法",
  prop: "spelling",
}, {
  label: "产线",
  prop: "chanxian",
  slot: "cx_slot",
  width: 210,
}, {
  label: "是否异种钢",
  prop: "momatypeofsteel",
  format: (...data: any[]) => { return data[2] == 1 ? '是' : '否' }
}, {
  label: "班组",
  prop: "teamname",
}, {
  label: "结束日期",
  prop: "endtime",
  slot: "end_date",
  width: 200,
},]
// 计划预览表格
let planData = ref<{ [x: string]: any }[]>([]);
let planidStr = ref<{ [id: string]: number }>({});//计划预览的id
let selectPlan = ref([]);//选中的计划
let planLoading = ref(false);// 计划loading

let chanxianTxt = ref('');//编辑计划

/* 3.事件函数 =》=》=》=》=》=》 */

// 获取部件树数据
async function getPartData(node: Node, resolve: (data: any) => void) {
  if (node.level === 0) {
    treeLoading.value = true;
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getYearMonthData103', {}, false);
    treeLoading.value = false;
    resolve(res.data);
  }
  else if (node.level === 1) {
    resolve(node.data.children);
  }
  else if (node.level === 2) {
    let date = node.parent.data.label + '-' + node.label;
    treeLoading.value = true;
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getPartSelectionData103/' + date, {}, false);
    treeLoading.value = false;
    res.data.forEach((element: any) => {
      element.children.forEach((item: any) => {
        item.able = true;
        item.leaf = true;
      });
    });
    resolve(res.data);
  }
  else if (node.level === 3) {
    cacheInfo.value.jobnumber = node.data.jobnumber;
    cacheInfo.value.partnumber = node.data.partsdrawingnumber;
    cacheInfo.value.partid = node.data.id;
    resolve(node.data.children);
  }
  else if (node.level === 4) {
    pieceLoading.value = true;
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getComponentSelectionData103/' + node.data.id + '/1', {}, false);
    pieceLoading.value = false;
    pieceData.value = res.data;
    // 加载零件信息
    resolve([]);
  }

}

// 关闭
function reset() {
  pieceData.value = [];
  planData.value = [];
  pieceData.value = [];
  planidStr.value = {};
  chanxianTxt.value = '';
  selectPlan.value = [];
  selectPiece.value = [];
  groupInfo.value = null;
  classInfo.value = null;
  planQty.value = {};
  visible.value = false;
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
  treeClickNode = data;
  //点击了具体的零件
  if (data.able) {
    treeLoading.value = true;
    pieceLoading.value = true;
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getComponentSelectionData103/' + data.id + '/1', {}, false);
    pieceLoading.value = false;
    treeLoading.value = false;
    pieceData.value = res.data;
    pieceData.value.forEach((item: any) => {
      item.MomBatchProductionOrderld = data.id;
      item.jobnumber = cacheInfo.value.jobnumber;
      item.partnumber = cacheInfo.value.partnumber;
      item.partid = cacheInfo.value.partid;
      item.quantity = item.scheduleproduction;
    });
    return;
  } else
    //点击部件
    if (data.jobnumber) {
      cacheInfo.value.jobnumber = data.jobnumber;
      cacheInfo.value.partnumber = data.partsdrawingnumber;
      cacheInfo.value.partid = data.id;
      treeLoading.value = true;
      pieceLoading.value = true;

      let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getComponentSelectionData103/' + data.id + '/0', {}, false);
      pieceLoading.value = false;
      treeLoading.value = false;
      pieceData.value = res.data;
      pieceData.value.forEach((item: any) => {
        item.MomBatchProductionOrderld = data.id;
        item.jobnumber = cacheInfo.value.jobnumber;
        item.partnumber = cacheInfo.value.partnumber;
        item.partid = cacheInfo.value.partid;
        item.quantity = item.scheduleproduction;
      });
    }
}

/* 4.功能按钮函数 =》=》=》=》=》=》*/

// 添加
function addChanxian() {
  let msg: string = '';
  let idStr = '';
  selectPiece.value.map((item: any, i: number) => {
    idStr += `,${item.id}`;
    // if (item.quantity * 1 + item.scheduledproduction * 1 > item.requirement * 1) {
    //   msg = `第${i + 1}行本次排产量超出需求;`
    // }
  });
  if (selectPiece.value.length < 1) {
    msg = '请选择至少一条数据;';
  }
  else if (groupInfo.value === null) {
    msg = '请选择执行计划的班组;';
  }
  else if (classInfo.value === null) {
    msg = '请选择执行计划的班次;';
  }
  selectPiece.value.forEach((v: any, i: number) => {
    const num = planidStr.value[v.id];
    if (typeof num === "number" && (planidStr.value[v.id] === 0 || planidStr.value[v.id] < v.quantity * 1)) {
      msg += `零件${v.tubecoilnumber}本次排产数量已超出;`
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

  if (scmodel.value) {
    Promise.all(selectPiece.value.map((item: any) => {
      return getLKData(item, {
        broove_1: 0,
        broove_2: 0,
        pipe_property: "倒角",
      },true)
    }))
      .then(() => {
        // 遍历selectPiece，根据spellingid获取子级数据，判断这些这些数据的momusenumber1值是否小于本次排产量。如果小于，则提示库存不足
        selectPiece.value.forEach((v: any, i: number) => {
          const childrenList = ChildTreeCache.value[v.spellingid];
          if (childrenList) {
            const _no = `零件${v.tubecoilnumber}的:`;
            let _msg = "";
            childrenList.forEach((child: any) => {
              if (child.momusenumber1 < child.quantity * 1) {
                _msg += `${child.momlength},`
              }
            })
            if (_msg) {
              msg += `${_no}${_msg}库存不足；`
            }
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
  
        cxVisible.value = true;
      })
  } else {
    cxVisible.value = true;
  }
}
// 确认添加
function addPlan() {
  const job_part = cacheInfo.value.jobnumber;
  if (planData.value.some((item: any) => item.jobnumber !== job_part)) {
    ElNotification({
      title: '提示',
      message: '只能下发同一个工号的计划！',
      type: 'warning',
    })
    return;
  }
  cxVisible.value = false;
  //添加产线、班组等字段
  let arr = selectPiece.value.map((item: any) => {
    item.uuid = '';
    item.endtime = endtime.value;
    item.momproductionlinesid = chanxian.value.id;//产线id
    item.momLineName = chanxian.value.label;//产线名称
    item.teamid = groupInfo.value.id;//班组id
    item.teamname = groupInfo.value.momteamname;//班组名称
    item.momclassesid = classInfo.value.id;//班次id
    return deepClone(item);
  });

  arr.map((item) => {
    if (typeof item.id === 'string') {
      planidStr.value[item.id] = typeof planidStr.value[item.id] === "number" ? planidStr.value[item.id] - item.quantity * 1 : item.scheduleproduction * 1 - item.quantity * 1; // 剩余待排产量
    }
  })
  planData.value = Array.prototype.concat(planData.value, arr) as never[];
  initPlanQty();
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
        planidStr.value[item.id] += item.quantity * 1;
      });
      planData.value = planData.value.filter((item: any) => {
        if (idStr.indexOf(item.id) === -1) {
          return true;
        }
      });
    });
}
// 库存查询
function getXBKQtyData() {
  $post("/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getXBKQtyData", {
    "extensionDatas": planData.value.map((item: any) => {
      let obj: any = {
        id: item.uuid,//编辑时新增的数据带“”，编辑时编辑的那条数据带自身id
        momplanquantity: item.quantity,//本次排产数量
        momscheduledproduction: item.momscheduledproduction ? (item.momscheduledproduction - item.quantity) : undefined,//编辑时的排产数变换量
        momproductionlinesid: item.momproductionlinesid,//产线id
        momunitid: item.teamid,//班组id
        momclassesid: item.momclassesid,//班次id
        momplanstarttime: parseTime(item.starttime),
        momplanendtime: parseTime(item.endtime),
        momblankinglistid: item.momblankingid,//落料单id
        mompartid: item.partid,//部件id
        momspellingid: item.spellingid,//拼法id
        momspellingdetail: item.spelling,//拼法明细
        momproductionorderid: item.momproductionorderid,//生产订单分批id
        momisfullturn: modes.value,//是否整圈
        momscheduleproduction: item.requirement - item.quantity - item.scheduledproduction,//待排产量
        momdischargelength: item.momdischargelength,//排料长度
        momlength: item.momlength,
      };
      return obj;
    })
  }, false).then((res) => {
    INVENTORY.value.init(res.data);
  })

}
// 提交
async function submit() {
  let msg: string = '';
  if (planData.value.length === 0) {
    msg = '保存失败！未添加任何计划'
  } else {
    planData.value.some((item: any, index: any) => {
      if (item.endtime === null) {
        msg = `第${index + 1}行未选择计划日期或计划日期有误`
        return true
      }
      if (item.quantity < 1 || isNaN(item.quantity)) {
        msg = `第${index + 1}行本次排产量有误`
        return true
      }
      if (item.quantity * 1 + item.scheduledproduction * 1 > item.requirement * 1) {
        msg = `第${index + 1}行本次排产量超出需求`
      }
      if (item.momproductionlinesid === "") {
        msg = `第${index + 1}行请选择产线;`;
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
  let LoadSever = ElLoadingService({ text: "加载中，请稍候..." });
  $post('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/saveSelectionData103', {
    "inventoryVerification": scmodel.value,
    "momIsPKSL": momIsPKSL.value,
    "extensionDatas": planData.value.map((item: any) => {
      const obj: any = {
        ...item,
        id: item.uuid,//编辑时新增的数据带“”，编辑时编辑的那条数据带自身id
        momplanquantity: item.quantity,//本次排产数量
        momscheduledproduction: item.momscheduledproduction ? (item.momscheduledproduction - item.quantity) : undefined,//编辑时的排产数变换量
        momproductionlinesid: item.momproductionlinesid,//产线id
        momunitid: item.teamid,//班组id
        momclassesid: item.momclassesid,//班次id
        momplanstarttime: parseTime(item.starttime),
        momplanendtime: parseTime(item.endtime),
        momblankinglistid: item.momblankingid,//落料单id
        mompartid: item.partid,//部件id
        momspellingid: item.spellingid,//拼法id
        momspellingdetail: item.spelling,//拼法明细
        momproductionorderid: item.momproductionorderid,//生产订单分批id
        momisfullturn: modes.value,//是否整圈
        momscheduleproduction: item.requirement - item.scheduledproduction,//待排产量(需求-《计算后的》已排产)
        momdischargelength: item.momdischargelength,//排料长度
        momlength: item.momlength,
      };
      return obj;
    })
  }, false).then((res) => {
    if (res.status == 200) {
      handleNodeClick(treeClickNode);
      const ids = res.data;
      $post("/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/automaticAssemblyWeldingLine", ids, false)
        .then((res) => {
          $post("/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/issued", ids, false).then((res1) => {
            if (res1.status == 200) {
              LoadSever.close();
              ElNotification({
                title: '提示',
                message: '保存成功',
                type: 'success',
              })
              emit("submit");
              reset();
              visible.value = false;
            }
          }).catch((err) => {
            ElNotification.warning("同步物料需求失败");
          })
        })
        .catch((err) => {
          LoadSever.close();
          emit("submit");
          reset();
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
    resetPlanQty();
    LoadSever.close();
  });
}
// 批量编辑
function edits() {
  selectPlan.value.forEach((item: any) => {
    item.endtime = endtime.value;
    // item.momproductionlinesid = chanxian.value;
  })
}
// 排产量限制
function qtyRule(row: any) {
  if (row.quantity * 1 < 0) {
    row.quantity = 0;
  } else if (row.quantity * 1 + row.scheduledproduction * 1 > row.requirement * 1) {
    if (planidStr.value[row.id]) {
      row.quantity = planidStr.value[row.id];
    } else {
      row.quantity = row.scheduleproduction;
    }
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

/* ✨ 其他函数 */

// 获取产线
async function getCX() {
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getProductionLineData103', {});
  CXoptions.value = [];
  res.data.forEach((item: any) => {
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
  visible.value = true;
}
// 获取班组
async function getGroups() {
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/teamData', {});
  groupOption.value = res.data;
}
// 获取班次
async function getClass() {
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/classData', {});
  classOption.value = res.data;
}
// 编辑-获取计划
async function getPlan(id: string) {
  planLoading.value = true;
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/modifyExtensionData103/' + id, {});
  planLoading.value = false;
  if (res.status == 200) {
    planData.value = res.data.map((item: any) => {
      item.momscheduledproduction = item.quantity;
      item.uuid = item.id;
      item.spelling = item.spellingpreview;
      return item
    });
    const row = res.data[0];
    chanxianTxt.value = row.momlinename;
    groupInfo.value = { id: row.teamid, label: row.teamname };
  }
  visible.value = true;
}
// 初始化
function init(type: number, edit?: any/*编辑的数据*/) {
  modalType.value = type;
  if (type === 2) {
    getPlan(edit.id as string);
    modes.value = edit.modes;
  } else {
    modes.value = type;
  }
  getCX();
  getGroups();
  getClass();
}
// 设置计划数量校验对象
function initPlanQty() {
  planData.value.forEach((v: any) => {
    if (planQty.value[v.id]) {
      planQty.value[v.id][1] = v.quantity;//(原本)已排产、(暂存)本次排产量
    } else {
      planQty.value[v.id] = [v.scheduledproduction, v.quantity];//(原本)已排产、(暂存)本次排产量
    }
  });
}
// 设置已排产量
function setPlanQty() {
  planData.value.forEach((v: any) => {
    const arr = planQty.value[v.id];
    if (arr !== undefined) {
      v.scheduledproduction = arr.reduce((a, b) => a * 1 + b * 1); // 已排产
      v.scheduleproduction = v.requirement - v.scheduledproduction;  // 待排产量
    }
  });
}
// 重置已排产量
function resetPlanQty() {
  planData.value.forEach((v: any) => {
    const arr = planQty.value[v.id];
    if (arr !== undefined) {
      v.scheduledproduction = arr[0]; // 已排产
      v.scheduleproduction = v.requirement - v.scheduledproduction;  // 待排产量
    }
  });
}
// 禁用后样式
type rowType = { row: { id: string } }
function disableClass(row: rowType) {
  if (planidStr.value[row.row.id] === 0) {
    return 'grey'
  }
  return ''
}
// 复选禁用
function selectable(row: { id: string }) {
  return planidStr.value[row.id]
}
</script>
<style scoped lang="scss">
h4 {
  margin-bottom: 0;
}

.label-mg {
  display: inline-block;
  min-width: 80px;
  padding: 5px 0 20px 10px;
  text-align: right;
}

.dialog-body {
  text-align: left;
  height: 85vh;
  min-height: 250px;

  .header_form {
    height: 40px;
  }

  .tree_and_table {
    height: calc(100% - 310px);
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

    >.fx-fill {
      height: 80%;

      // 部件树结构 和 零件表格
      .tree-box {
        overflow: auto;
        height: 100%;

        .el-tree {
          min-width: 150px;
          width: fit-content;
        }
      }

      .table-box {
        border-left: 1px solid #dcdfe6;
        height: 100%;
      }
    }

  }

  .preview {
    min-height: 250px;

    .fx-group {
      padding-bottom: 5px;
      height: 55px;
    }

    .preview-box {
      height: 185px;
    }
  }
}
</style>