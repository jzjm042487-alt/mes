
<template>
  <el-dialog v-model="visible" title="借入单" width="90%" top="3vh" :before-close="closeTip">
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
              借入单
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
              <template #label> <span>经手人:</span></template>
              <span>
                {{ headData.momhandledby }}
              </span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span>借出单位:</span></template>
              <el-select v-model="headData.momborrowandlendunits" placeholder="请选择" value-key="id"
                v-show="editAble">
                <el-option v-for="val in cangkuOpt" :key="val.id" :label="val.momwarehousename" :value="val">
                </el-option>
              </el-select>
              <span v-show="!editAble">{{ headData.momborrowandlendunitsname }}</span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span class="form-label">入库仓库:</span></template>
              <el-select v-model="headData.momwarehouse" @change="gethuoweiOpt" placeholder="请选择" value-key="id"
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
              <el-date-picker v-model="headData.momdocumenttime" value-format="YYYY-MM-DD" type="date" placeholder="选择日期" v-if="editAble">
              </el-date-picker>
              <span v-show="!editAble">{{ headData.momdocumenttime && headData.momdocumenttime.substring(0, 10) }}</span>
            </el-form-item>
          </el-col>
          <el-col :xl="8" :lg="12" :md="12" :sm="12" :xs="12">
            <el-form-item>
              <template #label> <span>工单备注:</span></template>
              <el-input v-model="headData.momnotes" placeholder="备注" type="textarea" :readonly="!modalType"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <el-divider content-position="left" style="margin-right: 16px;">
          <div class="fx" style="align-items: baseline;width:100%;">
            <span class="f-title-icon f-text-orna-manage"><i class="f-icon f-icon-page-title-administer"></i></span>
            <h4>单据信息</h4>
            <div style="display: flex;align-items: center;justify-content: space-between;margin-left: auto;"
              v-if="modalType == 0">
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
        <div class="fx fx-group">
          <el-button @click="addRow" type="primary" size="small" v-show="editAble">新增行</el-button>
          <el-button type="danger" @click="remove" size="small" v-show="editAble" :disabled="btnAble">删除行</el-button>
          <el-button @click="redRush" type="danger" size="small" v-show="!modalType && rushAble"  :disabled="btnAble">红 冲</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" @selection-change="selectChange" :is-type="'default'"
      :cell-class="RowColor">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <!-- 物料 -->
        <template #mommaterial_slot="{ row }">
          <el-select v-model="row.mommaterial" @change="(val: any) => { AutoEdit(row, val) }" placeholder="请搜索物料或牌号"
            value-key="label" filterable :remote="true" :remote-method="getwuliaoOpt" v-show="editAble">
            <el-option v-for="val in wuliaoOpt" :key="val.label" :label="val.label" :value="val" :disabled="val.disabled"
              v-show="!val.hide">
              <el-button v-if="val.disabled" text type="primary" @click="getwuliaoOpt(undefined)">加载更多...</el-button>
            </el-option>
          </el-select>
          <span v-show="!editAble">{{ row.mommaterialname }}</span>
        </template>
        <!-- 检验编码 -->
        <template #code_slot="{ row }">
          <el-input clearable v-model="row.mominspectioncode" placeholder="检验编码" v-show="editAble"></el-input>
          <span v-show="!editAble">{{ row.mominspectioncode }}</span>
        </template>
        <!-- 数量 -->
        <template #qty_slot="{ row }">
          <el-input clearable type="number" v-model="row.momquantity" placeholder="数量" v-show="editAble"></el-input>
          <span v-show="!editAble">{{ row.momquantity }}</span>
        </template>
        <!-- 还回 -->
        <template #borrowed_slot="{ row }">
          <el-input clearable type="number" v-model="row.momborrowedandreturned"
          :disabled="modalType!==3" @change="()=>{
            row.momborrowedbutnotreturned=row.momquantity - row.momborrowedandreturned
          }"></el-input>
        </template>
        <!-- 货位 -->
        <template #house_slot="{ row }">
          <el-select v-model="row.momgoodsallocation" @change="setReservoirarea(row)" placeholder="货位" value-key="id"
            no-data-text="请先选择仓库" v-show="editAble" :loading="selectLoading">
            <el-option v-for="val in huoweiOpt" :key="val.id" :label="val.name" :value="val"></el-option>
          </el-select>
          <span v-show="!editAble">{{ row.momgoodsallocationname }}</span>
        </template>
        <!-- 有效期 -->
        <template #overdue_time="{ row }">
          <el-date-picker v-model="row.momperiodvalidity" placeholder="有效期" clearable :disabled="!editAble"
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
        <el-button type="primary" @click="Save(0)" :disabled="saveAble" v-show="editAble">存草稿</el-button>
        <el-button type="primary" @click="Save(6)" :disabled="saveAble" v-show="modalType">保 存</el-button>
        <el-button @click="reset">取 消</el-button>
      </div>
    </template>

  </el-dialog>
</template>
<script lang='ts' setup>
import { ElMessageBox, ElNotification, ElLoadingService } from 'element-plus';
import VTable from "@/components/table/index.vue";
import { computed, reactive, ref, watch } from 'vue';
import { $get, $post } from '@/utils/request';
import { isEmpty, parseTime, deepClone } from '@/utils/tool';
import { v4 as uuidv4 } from 'uuid';


/* ✨1.特殊属性 */
const emit = defineEmits<{
  (event: 'refresh'): void,
}>()
const saveAble = computed(() => {
  return tableData.value.length === 0
})
const btnAble = computed(() => {
  return selections.value.length === 0 || selections.value.some((item:any) => item.momredrush*1)
})
// 能否编辑
const editAble = computed(() => {
  return modalType.value == 1 || modalType.value == 2
})
const HEADDATA = ref();
/* ✨2.变量声明 */
let visible = ref(false);
//弹窗类型
let modalType = ref(1);// 0 查看 1 新增  2 编辑 3 还回
let rushAble = ref(false);
let ParentId = ref('');//点击行的id
// 基础信息
let headData = reactive<{ [x: string]: any }>({
  momhandledbyid: "", //用户id
  momdocumentstatus: "", //0草稿  1保存
  id: "", //id
  momnumber: "", //单据编号
  momborrowandlendunits: "", //借入借出单位id
  momborrowandlendunitsname:"", // 借入借出单位
  momwarehouse: "", //出库仓库id
  momwarehousename: "", //出库仓库
  mombranch: "",
  momassignmentgroup: "",
  momhandledby: "", //经手人
  momdocumenttime: "", //入库时间
  momdocumenttype: "4", //单据类型
  momworkorderremarks: "", //工单备注
})
//空行
const EmptyRow = {
  id: "",
  mommaterial: {},//物料信息
  mommaterialid: "",//物料id
  mommaterialname: "", //物料名称
  mommaterialcode: "", //物料编号
  momweldingmaterialgrade: "", //牌号
  momspecifications: "", //规格
  mominspectioncode: "", //检验编码
  momunit: "", //单位
  momavailablestock: "",//库存
  momquantity: "", //出入库数量
  momisspecialuse: "", //是否专用
  momgoodsallocation: {}, //出入库货位
  momreservoirarea: "", //出入库库区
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
  },{
    label: "检验编码",
    prop: "mominspectioncode",
    slot: "code_slot",
  },   {
    label: "有效期",
    prop: "momperiodvalidity",
    slot:"overdue_time"
  }, {
    label: "数量",
    prop: "momquantity",
    slot: "qty_slot",
  },{
    label: "入库货位",
    prop: "momgoodsallocation",
    slot: "house_slot",
  },{
    label: "入库库区",
    prop: "momreservoirareaname",
  }, {
    label: "库存",
    prop: "momavailablestock",
  },{
    label: "借入已还回",
    prop: "momborrowedandreturned",
    slot: "borrowed_slot",
  },{
    label: "借入未还回",
    prop: "momborrowedbutnotreturned",
  }, {
    label: "是否专用",
    prop: "momisspecialuse",
  }, {
    label: "借入时间（天）",
    prop: "momlendtime",
  },{
    label: "备注",
    prop: "momnotes",
    slot: "note_slot",
  }, {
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
//下拉load
let selectLoading = ref(false);
let wuliaoOpt = ref<any[]>([]);
let currentPage = ref(1);//物料分页
let queryName = ref('');//物料搜索

let cangkuOpt = ref<any[]>([]);//仓库
let huoweiOpt = ref<any[]>([]);//货位

/* ✨3.事件函数 */
// 必填校验（true则通过）
function RowRule() {
  let str = "";
  tableData.value.map((row, index, arr) => {
    // 新增或编辑
    switch (true) {
      case isEmpty(row.mommaterial.id):
        str += `第${index + 1}行物料名称未填；`
        break;
      case isEmpty(row.mominspectioncode):
        str += `第${index + 1}行检验编码未填；`
        break;
      case (row.momquantity <= 0):
        str += `第${index + 1}行数量填写错误；`
        break;
      case (modalType.value==3&&row.momborrowedbutnotreturned<0||row.momborrowedandreturned<=0):
        str += `第${index + 1}行还回数量填写错误；`
        break;
      case isEmpty(row.momgoodsallocation)||isEmpty(row.momgoodsallocation.id):
        str += `第${index + 1}行入库货位未填；`
        break;
      default:
        break;
    }
  });
  if (str) {
    ElNotification.warning({
      title: "温馨提示",
      message: str,
    });
  }
  return !str;
}
// 初始化 
async function initData(selectList: any) {
  modalType.value = 1;
  let Serve = ElLoadingService({ text: "加载中，请稍候..." });
  if (Array.isArray(selectList)) {
    tableData.value = selectList.map((item: any) => {
      let obj = {
        mommaterial: { id: item.id, label: item.mommaterialname + ' / ' + item.mommaterialcode + ' / ' + item.momweldingmaterialgrade + ' / ' + item.momspecifications + ' / ' + item.mominspectioncode },
        momgoodsallocation: { id: '' }
      };
      Object.assign(obj, item);
      return obj;
    });
  }else{
    addRow();
  }
  Promise.all([
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getMaxCode', {
      nowDate: parseTime(new Date(), '{y}{m}{d}'),
      status: headData.momdocumenttype,
    }, false).then((res) => { 
      Object.assign(headData, res.data);
      headData.momborrowandlendunits={};
      headData.momwarehouse = {
        id:headData.momwarehouse,
        momwarehousename:headData.momwarehousename
      };//仓库
      gethuoweiOpt(headData.momwarehouse);
     }),
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getInOrOutBoundWarehouse', {}, false).then((res) => { cangkuOpt.value = res.data; }),
    getwuliaoOpt(undefined),
  ]).then((res) => {
    visible.value = true;
    Serve.close();
  })
}
// 查看
async function LookData(row: any) {
  const { id, momdocumentstatus } = row;
  ParentId.value=id;
  rushAble.value = momdocumentstatus == "1";
  modalType.value = 0;
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id })
  if (res.status == 200) {
    Object.assign(headData, res.data);
    tableData.value = res.data.details;
    visible.value = true;
  }
}
// 编辑
async function editData(row: any , type?:number) {
  const { id } = row;
  modalType.value = type || 2;
  let Serve = ElLoadingService({ text: "加载中，请稍候..." });
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id }, false)
  if (res.status == 200) {
    Object.assign(headData, res.data);
    headData.momwarehouse = { id: headData.momwarehouse, momwarehousename: headData.momwarehousename };
    headData.momborrowandlendunits = { id: headData.momborrowandlendunits };
    res.data.details.forEach((item: any) => {
      item.mommaterial = { id: item.mommaterialid, label: item.mommaterialname + ' / ' + item.mommaterialcode + ' / ' + item.momweldingmaterialgrade + ' / ' + item.momspecifications + ' / ' + item.mominspectioncode };
      item.momgoodsallocation = { id: item.momgoodsallocation, name: item.momgoodsallocationname };
    });
    tableData.value = res.data.details;
    Promise.all([
      $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getInOrOutBoundWarehouse', {}, false).then((res) => { cangkuOpt.value = res.data; }),
      gethuoweiOpt(headData.momwarehouse),
      getwuliaoOpt(undefined),
    ]).then(() => {
      Serve.close();
      visible.value = true;
    })
  }
}

// 获取货位
async function gethuoweiOpt(house: any) {
  selectLoading.value = true;
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getGoodsAllocationData`, {
    houseid: house.id,
    type: headData.momdocumenttype,
    materialid: ""
  }, false)
  selectLoading.value = false;
  if (!res.data || res.data.length === 0) {
    huoweiOpt.value = [];
    return Promise.reject("未查询到货位信息")
  } else if (res.status === 200 && res.data) {
    huoweiOpt.value = res.data;
  }
}
// 获取物料
async function getwuliaoOpt(val: any) {
  if (val === '') { return; }
  if (typeof val === 'string' && queryName.value != val) {
    currentPage.value = 1;
    queryName.value = val;
    wuliaoOpt.value = [];
  }
  let reg = new RegExp(/^\w{1,}$/);
  // 查询物料名称列表
  let body = {
    mommaterialname: "", //物料名称
    mommaterialcode: "", //物料编号
    momweldingmaterialgrade: "", //牌号
    momspecifications: "", //规格
    mominspectioncode: "", //检验编码
    momdistributiontimes: null, //时间
    pageSize: 10,
    currentPage: currentPage.value,
  };
  reg.test(val) ? (body.momweldingmaterialgrade = val) : body.mommaterialname = val;
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/inOrOutBound/selectMaterialMangement",
    body, false
  );
  if (res.status === 200 && res.data) {
    wuliaoOpt.value.pop();
    res.data.forEach((val: any) => {
      val.label = val.mommaterialname + ' / ' + val.mommaterialcode + ' / ' + val.momweldingmaterialgrade + ' / ' + val.momspecifications ;
    });
    wuliaoOpt.value = Array.prototype.concat(wuliaoOpt.value, res.data);
    if (res.totality > wuliaoOpt.value.length) {
      wuliaoOpt.value.push({ id: 'load', disabled: true, load: true });//最后一项的加载更多
    }
    currentPage.value++;
  }
}
//设置库区
function setReservoirarea(row: any) {
  row.momreservoirarea = row.momgoodsallocation.reservoirAreaData[0]["id"];
  row.momreservoirareaname = row.momgoodsallocation.reservoirAreaData[0]["name"];
}

/* ✨4.功能按钮函数 */
// 增加
function addRow() {
  let obj = { id: '' };
  const len = tableData.value.length;
  if (len) {
    obj = deepClone(tableData.value[len - 1]);
  } else {
    obj = deepClone(EmptyRow);
  }
  obj.id = uuidv4();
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
    id : row.id,
    momgoodsallocation : row.momgoodsallocation,
    momquantity : '1' ,
    mominspectioncode : "",
  };
  Object.assign(row, val);
  Object.assign(row, notEdit);
  huoweiOpt.value.some((item: any) => {
    if (item.id === val.momgoodsallocationid) {
      row.momreservoirarea = item.reservoirAreaData[0]["id"];
      row.momreservoirareaname = item.reservoirAreaData[0]["name"];
      row.momgoodsallocation = { id: item.id, name: item.name };
      row.momavailablestock = item.momphysicallnventory;
      return true;
    }
  })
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
  body.momwarehouse = headData.momwarehouse.id;//仓库
  body.momwarehousename = headData.momwarehouse.momwarehousename;
  body.momborrowandlendunits = headData.momborrowandlendunits.id;//单位
  body.momborrowandlendunitsname = headData.momborrowandlendunits.momwarehousename;
  // 把下拉框的 id 和 name 都传过去
  body.details = tableData.value.map(item => {
    let obj: any = {};
    Object.assign(obj, item);
    obj.mommaterialid = item['mommaterial']['id'];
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
  currentPage.value=1;
  wuliaoOpt.value=[];
  HEADDATA.value.resetFields();
  visible.value = false;
}
// 红冲
async function redRush() {
  let body = {
    details: {},
  };
  Object.assign(body, headData);
  body.details=selections.value;// 选中数据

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
/* ✨4.默认执行函数 */
// 行颜色
function RowColor({ row }:any) {
  if (row.momredrush == 1) {
    return "blue";
  } else if (row.momredrush == 2) {
    return "red";
  }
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
function selectChange(data: any) {
  selections.value = data;
}
defineExpose({
  initData,
  LookData,
  editData,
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