<template>
  <el-dialog v-model="visible" title="申领出库单" width="90%" top="3vh" :before-close="closeTip">
    <!-- 弹窗高度溢出页面请关闭 draggable -->
    <el-divider style="margin:0;"></el-divider>
    <div class="edit-table fx-col">
      <!-- 基本信息 -->
      <el-form :model="headData" label-width="100px" class="fx fx-warp head-form" ref="HEADDATA">
        <el-row style="width: 100%;">
          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span>单据编号:</span></template>
              <span style="color: #169BD5;">
                {{ headData.momnumber }}
              </span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span>单据类型:</span></template>
              <span v-if="headData.momdocumenttype == 0">{{ '申领出库' }}</span>
              <span v-else-if="headData.momdocumenttype == 1">{{ '申领出库' }}</span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span>所属作业组:</span></template>
              <span>
                {{ headData.momassignmentgroup == 'null' ? '暂无作业组' : headData.momassignmentgroup }}
              </span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span>申请人:</span></template>
              <span>
                {{ headData.momapplicant }}
              </span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span>经手人:</span></template>
              <el-select v-model="headData.momhandledby" filterable remote :remote-method="getUser" placeholder="请选择">
                <el-option v-for="val in userOpt" :label="val.sysOrgName + '-' + val.name" :value="val.name"
                  :key="val.id"></el-option>
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span>工号:</span></template>
              <VSelect :value="headData.momjobnumber" valuefield="momjobnumber" labelfield="momjobnumber"
                :options="jobOpt" :loading="selectLoading" @update="(val: any) => { headData.momjobnumber = val }"
                v-show="editAble" @change="getpartOpt" @blur="jobUnFocus">
              </VSelect>
              <span v-show="!editAble">{{ headData.momjobnumber }}</span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span>部件图号:</span></template>
              <VSelect :value="headData.momcomponentdrawing" valuefield="momcomponentdrawing" clearable
                labelfield="momcomponentdrawing" :options="partOpt" :loading="selectLoading" @blur="partUnFocus"
                @update="(val: any) => { headData.momcomponentdrawing = val }" v-show="editAble" no-data-text="请先选择工号">
              </VSelect>
              <span v-show="!editAble">{{ headData.momcomponentdrawing }}</span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span class="form-label">出库仓库:</span></template>
              <el-select v-model="headData.momwarehouse" @change="HouseChange" placeholder="请选择" value-key="id"
                v-show="editAble">
                <el-option v-for="val in cangkuOpt" :key="val.id" :label="val.momwarehousename" :value="val">
                </el-option>
              </el-select>
              <span v-show="!editAble">{{ headData.momwarehousename }}</span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span>单据时间:</span></template>
              <el-date-picker v-model="headData.momdocumenttime" type="date" value-format="YYYY-MM-DD"
                placeholder="选择日期" v-if="editAble">
              </el-date-picker>
              <span v-show="!editAble">{{ headData.momdocumenttime && headData.momdocumenttime.substring(0, 10)
                }}</span>
            </el-form-item>
          </el-col>
          <el-col :xl="8" :lg="12" :md="12" :sm="12" :xs="12">
            <el-form-item>
              <template #label> <span>工单备注:</span></template>
              <el-input v-model="headData.momnotes" placeholder="备注" type="textarea" :readonly="!editAble"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <el-divider content-position="left" style="margin-right: 16px;">
          <div class="fx" style="align-items: baseline;width:100%">
            <span class="f-title-icon f-text-orna-manage"><i class="f-icon f-icon-page-title-administer"></i></span>
            <h4>单据信息</h4>
            <div style="display: flex;align-items: center;justify-content: space-between;margin-left: auto;"
              v-show="modalType == 0">
              <div style="display: flex;align-items: center;">
                <div class="fx-c-c">
                  <div class="circle" style="background: #333;"></div>
                  未红冲
                </div>
                <div class="fx-c-c" style="color: #409eff;">
                  <div class="circle" style="background: #409eff;"></div>
                  被红冲
                </div>
                <div class="fx-c-c" style="color: red;">
                  <div class="circle" style="background: red;"></div>
                  已红冲
                </div>
              </div>
            </div>
          </div>
        </el-divider>
        <div class="fx fx-group" style="padding-left: 0.5rem;">
          <el-button @click="goOut" type="primary" size="small" v-show="modalType">焊材代用查询</el-button>
          <el-button @click="addRow" type="primary" size="small" v-show="editAble">新增行</el-button>
          <el-button type="danger" @click="remove" size="small" v-show="editAble" :disabled="btnAble">删除行</el-button>
          <el-button @click="redRush" type="danger" size="small" v-show="!modalType && rushAble" :disabled="btnAble">红
            冲</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" @selection-change="selectChange" :is-type="'default'"
        :cell-class="RowColor">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <!-- 物料 -->
        <template #mommaterial_slot="{ row }">
          <el-select v-model="row.mommaterial" @change="(val: any) => { AutoEdit(row, val) }" placeholder="请搜索物料或检验编码"
            value-key="label" filterable v-show="editAble" >
            <el-option v-for="val in wuliaoOpt" :key="val.label" :label="val.label" :value="val"
              :disabled="val.disabled" v-show="!val.hide">
            </el-option>
          </el-select>
          <span v-show="!editAble">{{ row.mommaterialname }}</span>
        </template>
        <!-- 数量 -->
        <template #qty_slot="{ row }">
          <el-input clearable type="number" v-model="row.momquantity" placeholder="数量" v-show="editAble"></el-input>
          <span v-show="!editAble">{{ row.momquantity }}</span>
        </template>
        <!-- 检验编码 -->
        <template #code_slot="{ row }">
          <el-select v-model="row.mominspectioncode" placeholder="检验编码" :loading="selectLoading" v-show="isBack"
            value-key="mominspectioncode" @visible-change="(open: boolean) => { open && getOutCodeData(row); }"
            @change="(val: any) => { codeChange(val, row) }">
            <el-option v-for="val in row.outcodeArr" :label="val.mominspectioncode" :value="val"></el-option>
          </el-select>
          <span v-show="!isBack">{{ row.mominspectioncode }}</span>
        </template>
        <!-- 货位 -->
        <template #house_slot="{ row }">
          <el-select v-model="row.momgoodsallocation" @change="setReservoirarea(row)" placeholder="货位" value-key="id"
            :loading="selectLoading" no-data-text="请先选物料、检验编码" v-show="isBack"
            @visible-change="(open: boolean) => { open && gethuoweiOpt(row) }">
            <el-option v-for="val in huoweiOpt" :key="val.id" :label="val.name" :value="val"></el-option>
          </el-select>
          <span v-show="!isBack">{{ row.momgoodsallocationname }}</span>
        </template>
        <!-- 有效期 -->
        <template #overdue_time="{ row }">
          <el-date-picker v-model="row.momperiodvalidity" placeholder="有效期" clearable :disabled="true"
            value-format="YYYY-MM-DD" style="width: 100%;"></el-date-picker>
        </template>
        <!-- 备注 -->
        <template #note_slot="{ row }">
          <el-input clearable v-model="row.momnotes" placeholder="备注" v-show="editAble"></el-input>
          <span v-show="!editAble">{{ row.momnotes }}</span>
        </template>
      </VTable>

    </div>

    <template #footer>
      <div class="wxts">
        温馨提示：点击存草稿后本单据可以修改删除，点击保存后本单据将不允许修改删除
      </div>
      <div class="fx-e-c ">
        <el-button type="primary" @click="Save(0)" v-show="editAble">存草稿</el-button>
        <!-- save保存1 -->
        <el-button type="primary" @click="Save(1)" v-show="saveAble">保 存</el-button>
        <el-button @click="reset">取 消</el-button>
      </div>
    </template>

  </el-dialog>
</template>
<script lang='ts' setup>
import { ElMessageBox, ElNotification, ElLoadingService } from 'element-plus';
import VTable from "@/components/table/index.vue";
import VSelect from "@/components/select/index.vue";
import { computed, reactive, ref, watch } from 'vue';
import { $get, $post } from '@/utils/request';
import { isEmpty, parseTime, deepClone } from '@/utils/tool';
// import { v4 as uuidv4 } from 'uuid';


/* ✨1.特殊属性 */
const emit = defineEmits<{
  (event: 'refresh'): void,
}>()
const saveAble = computed(() => {
  return modalType.value !== 0
})
const btnAble = computed(() => {
  return selections.value.length === 0 || selections.value.some((item: any) => item.momredrush * 1)
})
// 能否编辑
const editAble = computed(() => {
  return modalType.value == 1 || modalType.value == 2
})
// 是否出库编辑
const isBack = computed(() => {
  return modalType.value == 3 || modalType.value == 1 || modalType.value == 2
})
const HEADDATA = ref();
let topWin: any = window.self;
try {
  while (topWin.location.origin === topWin.parent.location.origin) {
    if (topWin != topWin.parent) {
      topWin = topWin.parent;
    } else {
      break;
    }
  }
} catch (e) {
  throw new Error("未找到顶级window对象");
}

/* ✨2.变量声明 */
let visible = ref(false);
//下拉load
let selectLoading = ref(false);
//弹窗类型
let modalType = ref(1);// 0 查看 1 新增  2 编辑 3出库
let rushAble = ref(false);
let ParentId = ref('');//点击行的id
let houseCache = ref<any>({});//仓库暂存
// 基础信息
let headData = reactive<{ [x: string]: any }>({
  momhandledbyid: "", //用户id
  momdocumentstatus: "", //0草稿  1保存
  id: "", //id
  momnumber: "", //单据编号
  momwarehousingunit: "", //出库单位
  momwarehouse: "", //出库仓库
  mombranch: "",
  momassignmentgroup: "",
  momhandledby: "", //经手人
  momapplicant: "", //申请人
  momjobnumber: "",//工号
  momcomponentdrawing: "",//部件图号
  momdocumenttime: "", //出库时间
  momdocumenttype: "1", //单据类型
  momworkorderremarks: "", //工单备注
})
//空行
const EmptyRow = {
  mommaterial: {},//物料信息
  mommaterialid: "",//物料id
  mommaterialname: "", //物料名称
  mommaterialcode: "", //物料编号
  momweldingmaterialgrade: "", //牌号
  momspecifications: "", //规格
  code: {},//检验编码选择
  mominspectioncode: "", //检验编码
  momunit: "", //单位
  momquantity: "", //出出库数量
  momavailablestock: "",//库存
  momisspecialuse: "", //是否专用
  momgoodsallocation: {}, //出出库货位
  momreservoirarea: "", //出出库库区
  momreservoirareaname: "",
  momperiodvalidity: "", //有效期
  momnotes: "", //备注
  momredrush: "0",//红冲状态
};
const Columns = [/* 字段 */
  {
    label: "物料名称",
    prop: "mommaterial",
    slot: "mommaterial_slot",
    width: 220,
  }, {
    label: "物料编号",
    prop: "mommaterialcode",
  }, {
    label: "牌号",
    prop: "momweldingmaterialgrade",
  }, {
    label: "规格",
    prop: "momspecifications",
  }, {
    label: "单位",
    prop: "momunit",
  }, {
    label: "检验编码",
    prop: "mominspectioncode",
    slot: "code_slot",
  }, {
    label: "有效期",
    prop: "momperiodvalidity",
    slot: "overdue_time",
  }, {
    label: "数量",
    prop: "momquantity",
    slot: "qty_slot",
  }, {
    label: "出库货位",
    prop: "momgoodsallocation",
    slot: "house_slot",
  }, {
    label: "出库库区",
    prop: "momreservoirareaname",
  }, {
    label: "烘焙次数",
    prop: "mombakingcount",
  }, {
    label: "库存",
    prop: "momavailablestock",
  }, {
    label: "是否专用",
    prop: "momisspecialuse",
  }, {
    label: "备注",
    prop: "momnotes",
    slot: "note_slot",
  },
  {
    label: "红冲人",
    prop: "redrusher",
    width: 156,
  }, {
    label: "红冲时间",
    prop: "redrushtime",
    width: 156,
  },
]
//表格
let tableData = ref<any[]>([]);
let selections = ref<any[]>([]);
// 下拉
let wuliaoOpt = ref<any[]>([]);

let cangkuOpt = ref<any[]>([]);//仓库
let huoweiOpt = ref<any[]>([]);//货位
// 工号
let jobOpt = ref<any[]>([]);
// 部件图号
let partOpt = ref<any[]>([]);

let userOpt = ref<any[]>([]);//人员

/* ✨3.事件函数 */
// 必填校验（true则通过）
function RowRule() {
  let str = "";
  tableData.value.map((row, index, arr) => {
    switch (true) {
      case isEmpty(row.mommaterial.id):
        str += `第${index + 1}行物料名称未填；`
        break;
      case (row.momquantity <= 0):
        str += `第${index + 1}行数量填写错误；`
        break;
      case (row.momquantity > row.momavailablestock):
        str += `第${index + 1}行数量超出库存；`
        break;
      case isEmpty(row.momgoodsallocation.id):
        str += `第${index + 1}行出库货位未填；`
        break;
      case (new Date(row.momperiodvalidity).getTime() < new Date().getTime()):
        str += `第${index + 1}行有效期已超期；`
        break;
      default:
        break;
    }
  });
  if (tableData.value.length === 0) { str = "未添加物料！" }
  if (str) {
    ElNotification.warning({
      title: "温馨提示",
      message: str,
    });
  }
  return !str;
}
// 初始化 
async function initData() {

  modalType.value = 1;
  let Serve = ElLoadingService({ text: "加载中，请稍候..." });
  Promise.all([
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getMaxCode', {
      nowDate: parseTime(new Date(), '{y}{m}{d}'),
      status: headData.momdocumenttype,
    }, false).then((res) => {
      Object.assign(headData, res.data);
      headData.momwarehouse = {
        id: headData.momwarehouse,
        momwarehousename: headData.momwarehousename
      };//仓库
      houseCache.value = headData.momwarehouse;
      getwuliaoOpt(headData.momwarehouse);
    }),
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getInOrOutBoundWarehouse', {}, false).then((res) => { cangkuOpt.value = res.data; }),
    getjobOpt(),
  ]).then((res) => {
    addRow();
    visible.value = true;
    Serve.close();
  })
}
// 查看
async function LookData(row: any) {
  const { id, momdocumentstatus } = row;
  ParentId.value = id;
  rushAble.value = momdocumentstatus == "1";
  modalType.value = 0;
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData/', { id ,type:1})
  if (res.status == 200) {
    Object.assign(headData, res.data);
    tableData.value = res.data.details;
    visible.value = true;
  }
}
// 出库
async function OutData(row: any) {
  const { id } = row;
  rushAble.value = false;
  modalType.value = 3;
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id })
  if (res.status == 200) {
    Object.assign(headData, res.data);
    houseCache.value = { id: headData.momwarehouse, momwarehousename: headData.momwarehousename };
    res.data.details.forEach((item: any) => {
      item.mommaterial = { id: item.mommaterialid, label: item.mommaterialname + ' / ' + item.mommaterialcode + ' / ' + item.momweldingmaterialgrade + ' / ' + item.momspecifications + ' / ' + item.mominspectioncode };
      item.momgoodsallocation = { id: item.momgoodsallocation, name: item.momgoodsallocationname };
      item.outcodeArr = [];
      item.momperiodvalidity = "";
    });
    tableData.value = res.data.details;
    visible.value = true;
  }
}
// 获取检验编码
async function getOutCodeData(row: any) {
  if (row.mommaterial.id) {
    selectLoading.value = true;
    let res = await $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getOutCodeData`, {
      houseId: typeof headData.momwarehouse === 'string' ? headData.momwarehouse : headData.momwarehouse.id,
      mommaterialid: row.mommaterial.id,
      momjobnumber: headData.momjobnumber,
      mompartno: headData.momcomponentdrawing,
    }, false)
    selectLoading.value = false;
    if (res.status === 200 && res.data) {
      let resCodeArr:any = {};// 去重
      row.outcodeArr = res.data.filter((v:any) => {
        if (!resCodeArr[v.mominspectioncode]) { 
          resCodeArr[v.mominspectioncode] = true
          return true;
        }
        return false;
       });
    }
  }
}
// 编辑
async function editData(row: any) {
  const { id } = row;
  modalType.value = 2;
  let Serve = ElLoadingService({ text: "加载中，请稍候..." });
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id }, false)
  if (res.status == 200) {
    let repeat: any = {};//去重
    Object.assign(headData, res.data);
    houseCache.value = { id: headData.momwarehouse, momwarehousename: headData.momwarehousename };
    headData.momwarehouse = { id: headData.momwarehouse, momwarehousename: headData.momwarehousename };
    res.data.details.forEach((item: any) => {
      item.mommaterial = { id: item.mommaterialid, label: item.mommaterialname + ' / ' + item.mommaterialcode + ' / ' + item.momweldingmaterialgrade + ' / ' + item.momspecifications + ' / ' + item.mominspectioncode };
      item.momgoodsallocation = { id: item.momgoodsallocation, name: item.momgoodsallocationname };
      if (!repeat[item.momgoodsallocation.id]) {
        repeat[item.momgoodsallocation.id] = 1;
        huoweiOpt.value.push(item.momgoodsallocation);//回显
      }
    });
    tableData.value = res.data.details;
    Promise.all([
      $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getInOrOutBoundWarehouse', {}, false).then((res) => { cangkuOpt.value = res.data; }),
      getwuliaoOpt(houseCache.value),
      getjobOpt(),
    ]).then(() => {
      getpartOpt();
      Serve.close();
      visible.value = true;
    })
  }
}

// 获取货位
async function gethuoweiOpt(row: any) {
  if (row.mominspectioncode) {
    selectLoading.value = true;
    let res = await $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getGoodsAllocationData`, {
      houseid: houseCache.value.id,
      type: headData.momdocumenttype,
      materialid: row.mommaterial.id,
      code: row.mominspectioncode,
    }, false)
    selectLoading.value = false;
    if (!res.data || res.data.length === 0) {
      // huoweiOpt.value = [];
      // row.momgoodsallocation = { id: "", name: "" };
      return Promise.reject("未查询到货位列表")
    } else if (res.status === 200 && res.data) {
      huoweiOpt.value = res.data;
    }
  }
}
// 获取物料
async function getwuliaoOpt(house: any/*仓库信息*/) {
  wuliaoOpt.value = [];
  // 查询物料名称列表
  let res = await $get(
    `/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getOutBoundData`,
    { id: house.id }, false
  );
  if (!res.data || res.data.length === 0) {
    ElNotification.warning("此仓库暂无物料");
  } else if (res.status === 200 && res.data) {
    res.data.forEach((val: any) => {
      val.label = val.mommaterialname + ' / ' + val.mommaterialcode + ' / ' + val.momweldingmaterialgrade + ' / ' + val.momspecifications + ' / ' + val.mominspectioncode
    });
    wuliaoOpt.value = res.data;
  }
}
// 切换仓库
function HouseChange(house: any) {
  if (tableData.value.length === 1 && tableData.value[0].mommaterial.id) {
    ElMessageBox.confirm('切换仓库将会清空已有数据，是否继续', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      houseCache.value = house;
      tableData.value = [];
      addRow();
      getwuliaoOpt(house);
    }).catch(() => {
      headData.momwarehouse = houseCache.value;
    })
  } else {
    houseCache.value = house;
    getwuliaoOpt(house);
    tableData.value = [];
    addRow();
  }
}
// 选择检验编码
function codeChange(val: any, row: any) {
  row.momperiodvalidity = val.momperiodvalidity;
  row.mominspectioncode = val.mominspectioncode;
  huoweiOpt.value.push({ id: val.momgoodsallocationid, name: val.momgoodsallocation });
  row.momgoodsallocation = { id: val.momgoodsallocationid, name: val.momgoodsallocation };
  row.momreservoirarea = val.momreservoirareaid;
  row.momreservoirareaname = val.momreservoirareaname;
}
//设置库区
function setReservoirarea(row: any) {
  row.momreservoirarea = row.momgoodsallocation.reservoirAreaData[0]["id"];
  row.momreservoirareaname = row.momgoodsallocation.reservoirAreaData[0]["name"];
  row.momavailablestock = row.momgoodsallocation.momphysicallnventory;
  if (modalType.value === 3) {
    row.momperiodvalidity = row.momgoodsallocation.momperiodvalidity;
  }
}

// 获取人员
async function getUser(val: string) {
  let query = {
    "pageIndex": 1, "pageSize": 100, "withPermission": true, "withAllOrg": true, "withAllGroup": true, "notGetCurrentUser": true, "notGetInit": true, "authOp": "UserManage", "showOrgAllPath": true, "queryMode": "0003",
    "orgId": "", "codeOrName": val
  };
  let queryStr = JSON.stringify(query);
  queryStr = encodeURI(queryStr);
  selectLoading.value = true;
  let res = await $get('/api/runtime/sys/v1.0/users' + '?param=' + queryStr, false);
  if (res.data) {
    userOpt.value = res.data;
    selectLoading.value = false;
  }
}
// 获取工号
async function getjobOpt() {
  selectLoading.value = true;
  let res = await $get(
    "/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getJobNumbers", {}, false
  );
  selectLoading.value = false;
  if (!res.data || res.data.length === 0) {
    ElNotification.warning("未查询到工号信息");
  } else if (res.status === 200) {
    jobOpt.value = res.data;
  }
}
// 工号手动录入
function jobUnFocus(val: any) {
  if (val.target.value) {
    headData.momjobnumber = val.target.value;
  }
}
// 工号手动录入
function partUnFocus(val: any) {
  if (val.target.value) {
    headData.momcomponentdrawing = val.target.value;
  }
}
// 获取部件图号
async function getpartOpt() {
  if (headData.momjobnumber) {
    selectLoading.value = true;
    let res = await $get(
      `/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getPartDrawNo`, { jobnumber: headData.momjobnumber }, false
    );
    selectLoading.value = false;
    if (!res.data || res.data.length === 0) {
      ElNotification.warning("未查询到部件图号信息");
    } else if (res.status === 200) {
      partOpt.value = res.data;
    }
  }
}

/* ✨4.功能按钮函数 */

// 打开新页签
function goOut() {
  const SESSION_ID = JSON.parse(window.sessionStorage.getItem('BE_SESSION_ID') as string) || [{
    "eyJzZXNzaW9uSWQiOiI0ODgwYTNjMy00NTMzLTQ1OTEtOTliOC1hMzljNTk1OGZiYmIiLCJ0YWJJZCI6IjRkZDZmMDQxLWQ5MDktNDdmZC1hZmY5LThhZDU1ZTk4YjM5NiIsImZ1bmNJZCI6IjRkZDZmMDQxLWQ5MDktNDdmZC1hZmY5LThhZDU1ZTk4YjM5NiIsImFwcElkIjpudWxsLCJhcHBFbnRyYW5jZSI6bnVsbCwiYm9JZCI6IjJlMmNjZjM0LTBmMDgtMTQzOS05NmJjLTMyZTIyOTZhMzcxMCIsIm1lbnVOYW1lIjoi5YWs5Y%2B4566h55CGIn0%3D_4dd6f041-d909-47fd-aff9-8ad55e98b396_http://10.81.132.32:5200/api/dgmompt/dgmomgl/v1.0/gcjmhqygsglform_frm/service/createsession":
      "bef1debf68b98eb38a6777520bd4d5acc31"
  }];
  if (typeof SESSION_ID == 'object') {
    const SESSION_DATA = Object.keys(SESSION_ID)[0]
    let end = SESSION_DATA.search('_http');
    const TOKEN = SESSION_DATA.substring(0, end);
    topWin.gspframeworkService.rtf.func.openMenu({ appMode: "spa", appType: "menu", formToken: TOKEN, token: TOKEN, funcId: "3b99ad85-e144-4696-9dce-ec8b1796cff8", tabId: "3b99ad85-e144-4696-9dce-ec8b1796cff8" })
  }
}
// 增加
function addRow() {
  let obj = {};
  const len = tableData.value.length;
  if (len) {
    obj = deepClone(tableData.value[len - 1]);
  } else {
    obj = deepClone(EmptyRow);
  }
  // obj.id = uuidv4();
  tableData.value.push(obj);
}
// 删除
function remove() {
  ElMessageBox.confirm('确认删除选中行吗？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    let arr = selections.value.map((item: any) => item.id);
    tableData.value = tableData.value.filter((item: any) => !arr.includes(item.id));
  })
}
// 自动填写
function AutoEdit(row: any, val: any) {
  let notEdit = {
    id: row.id,
    momgoodsallocation: { id:val.momgoodsallocationid,name:val.momgoodsallocation },
    momquantity: '1',
    code: { mominspectioncode: val.mominspectioncode }
  };
  huoweiOpt.value = [];
  huoweiOpt.value.push(notEdit.momgoodsallocation);
  Object.assign(row, val);
  Object.assign(row, notEdit);
  gethuoweiOpt(row).then(() => {
    row.momquantity = 1;
    huoweiOpt.value.some((item: any) => {
      if (item.id === val.momgoodsallocationid) {
        row.momreservoirarea = item.reservoirAreaData[0]["id"];
        row.momreservoirareaname = item.reservoirAreaData[0]["name"];
        row.momgoodsallocation = { id: item.id, name: item.name };
        row.momavailablestock = item.momphysicallnventory;
        return true;
      }
    })
  });
}
// 保存
async function Save(type: number) {
  if (!RowRule()) {
    return;
  }
  let body: any = {};
  Object.assign(body, headData);
  body.momdocumentstatus = type;//存储类型
  body.momdocumenttype = headData.momdocumenttype;//单据类型
  if (modalType.value !== 3) {
    body.momwarehousename = headData.momwarehouse.momwarehousename;
    body.momwarehouse = headData.momwarehouse.id;//仓库
  }
  // 把下拉框的 id 和 name 都传过去
  body.details = tableData.value.map(item => {
    let obj: any = {};
    Object.assign(obj, item);
    obj.mommaterialid = item["mommaterial"]["id"];
    obj.momgoodsallocationname = item["momgoodsallocation"]['name'];
    obj.momgoodsallocation = item["momgoodsallocation"]['id'];
    obj.momredrush = 0;
    return obj
  });
  let url = (modalType.value == 1) ? `/api/dgmompt/dgmomgl/v1.0/inOrOutBound/insertInOrOutBound` : `/api/dgmompt/dgmomgl/v1.0/inOrOutBound/updateInOrOutBound`;// 新增 / 编辑
  let res = await $post(
    url,
    body
  );
  if (res.status == 200) {
    reset();
    visible.value = false;
    emit('refresh');
    let msg = res.info? "保存成功，单据编号为："+res.info: "保存成功";
    ElNotification.success({
      title: "提示",
      message: msg,
      duration:4000
    });
  }
}
// 红冲
async function redRush() {
  let body = {
    details: {},
  };
  Object.assign(body, headData);
  body.details = selections.value;// 选中数据

  let res = await $post(
    `/api/dgmompt/dgmomgl/v1.0/inOrOutBound/redFlush`,
    body
  );
  if (res.status == 200) {
    Promise.all([
      LookData({ id: ParentId.value, momdocumentstatus: Number(rushAble.value) }),
      emit('refresh')
    ]).then(() => {
      ElNotification.success({
        title: "提示",
        message: "红冲成功",
      });
    })
  } else if (res.status != 200) {
    ElNotification.error({ title: "错误", message: res.info });
  }
}

// 关闭提示
function closeTip(done: Function) {
  if(modalType.value===0){
    reset();
    return;
  }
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
  HEADDATA.value.resetFields();
  visible.value = false;
  huoweiOpt.value = [];
  
}


/* ✨4.默认执行函数 */
// 行颜色
function RowColor({ row }: any) {
  if (row.momredrush == 1) {
    return "blue";
  } else if (row.momredrush == 2) {
    return "red";
  }
  return ''
}
function selectChange(data: any) {
  selections.value = data;
}
watch(modalType, (val, old) => {
  let len = Columns.length;
  if (val == 0) {
    Columns[len - 1].width = 156;
    Columns[len - 2].width = 156;
  } else {
    Columns[len - 1].width = 1;
    Columns[len - 2].width = 1;
  }
}, { immediate: true })
defineExpose({
  initData,
  LookData,
  editData,
  OutData,
})
</script>
<style scoped>
.form-label::after {
  content: "*";
  color: red;
  margin-left: 2px;
}

.wxts {
  text-align: center;
  font-size: 14px;
  color: red;
}

.head-form {
  padding-top: 10px;
}

.table-header {
  padding-top: 0;
}

.circle {
  width: 10px;
  height: 10px;
  margin: 0 10px;
}
</style>