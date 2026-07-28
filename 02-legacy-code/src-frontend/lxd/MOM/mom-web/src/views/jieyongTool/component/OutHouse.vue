
<template>
  <el-dialog v-model="visible" title="借出单" width="90%" top="3vh" :before-close="closeTip">
    <!-- 弹窗高度溢出页面请关闭 draggable -->
    <el-divider style="margin:0;"></el-divider>
    <div class="edit-table fx-col">
      <!-- 基本信息 -->
      <el-form :model="headData" label-width="100px" class="fx fx-warp head-form" ref="HEADDATA">
        <el-row style="width: 100%;">
          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item prop="momdocumentcode">
              <template #label> <span>单据编号:</span></template>
              <span style="color: #169BD5;">
                {{ headData.momdocumentcode }}
              </span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span>单据类型:</span></template>
              借出单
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
            <el-form-item prop="teamname">
              <template #label> <span>所属作业组:</span></template>
              <span>
                {{ headData.teamname == null ? '暂无作业组' : headData.teamname }}
              </span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span class="form-label">申请人:</span></template>
              <span v-if="editAble">
                <VSelect :value="headData.user" valuefield="userid" clearable labelfield="username"
                  :options="applicantOpt" :loading="selectLoad" v-show="editAble" @update="applicantChange"
                  :isremote="searchUser" :kv="true">
                </VSelect>
              </span>
              <span v-else>{{ headData.applicantname }}</span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item prop="momdocumenttime">
              <template #label> <span>单据时间:</span></template>
              <el-date-picker v-model="headData.momdocumenttime" value-format="YYYY-MM-DD" type="date" placeholder="选择日期"
                v-if="editAble" readonly>
              </el-date-picker>
              <span v-else>{{ headData.momdocumenttime && headData.momdocumenttime.substring(0, 10) }}</span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item prop="momcreateedit">
              <template #label> <span>经手人:</span></template>
              <span>
                {{ headData.momcreateedit }}
              </span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span class="form-label">工号:</span></template>
              <VSelect :value="headData.momjobnumber" valuefield="momjobnumber" labelfield="momjobnumber"
                :options="jobOpt" :loading="selectLoad" v-show="editAble" @change="getPartNo"
                @update="(val: any) => { headData.momjobnumber = val; }">
              </VSelect>
              <span v-show="!editAble">{{ headData.momjobnumber }}</span>
            </el-form-item>
          </el-col>

          <el-col :xl="4" :lg="6" :md="8" :sm="8" :xs="12">
            <el-form-item>
              <template #label> <span class="form-label">部件图号:</span></template>
              <el-select v-model="headData.part" placeholder="请搜索选择" :loading="selectLoad" filterable v-show="editAble"
                value-key="id"
                @change="(val: any) => { headData.mompartdrawingnumber = val.mompartsdrawingnumber; headData.scjhId = val.id; }">
                <el-option v-for="val in partOpt" :key="val.id" :label="val.mompartsdrawingnumber" :value="val">
                </el-option>
              </el-select>
              <span v-show="!editAble">{{ headData.mompartdrawingnumber }}</span>
            </el-form-item>
          </el-col>


          <el-col :xl="8" :lg="12" :md="12" :sm="12" :xs="12">
            <el-form-item prop="momdocumenremark">
              <template #label> <span>工单备注:</span></template>
              <el-input v-model="headData.momdocumenremark" placeholder="备注" type="textarea"
                :readonly="!editAble"></el-input>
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
          <el-button @click="redRush" type="danger" size="small" v-show="!modalType && rushVisible" :disabled="rushAble">红
            冲</el-button>
          <el-button @click="EditBack" type="warning" size="small" v-show="!modalType && rushVisible" :disabled="backAble">还
            回</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" @selection-change="selectChange" :is-type="'default'"
        :cell-class="RowColor">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <!-- 物料 -->
        <template #mommaterial_slot="{ row }">
          <el-select v-model="row.mommaterial" @change="(val: any) => { AutoEdit(row, val) }" placeholder="请搜索选择"
            value-key="label" filterable v-show="editAble" :loading="materialLoad" no-data-text="请先选仓库">
            <el-option v-for="val in wuliaoOpt" :key="val.label" :label="val.label" :value="val" v-show="!val.hide">
            </el-option>
          </el-select>
          <span v-show="!editAble">{{ row.mommaterialname }}</span>
        </template>
        <!-- 货位 -->
        <template #house_slot="{ row }">
          <el-select v-model="row.momgoodsallocation" @change="setReservoirarea(row)" placeholder="货位" value-key="hwid"
            :loading="selectLoading" @visible-change="(val: boolean) => { backShowGoods(val, row) }" v-show="editAble"
            no-data-text="请先选物料">
            <el-option v-for="val in GoodsCache[row.id]" :key="val.hwid" :label="val.hwmc" :value="val"></el-option>
          </el-select>
          <span v-show="!editAble">{{ row.momfreightspacename }}</span>
        </template>
        <!-- 备注 -->
        <template #note_slot="{ row }">
          <el-input clearable v-model="row.momdocumenremark" placeholder="备注" v-show="editAble"></el-input>
          <span v-show="!editAble">{{ row.momdocumenremark }}</span>
        </template>
        <!-- 数量 -->
        <template #qty_slot="{ row }">
          <el-input v-model="row.momnumber" placeholder="数量" type="number" v-if="editAble"></el-input>
          <span v-else>{{ row.momnumber }}</span>
        </template>
        <!-- 还回时间 -->
        <template #passdate_slot="{ row }">
          <el-date-picker v-model="row.momreturntime" type="date" placeholder="选择日期" v-if="editAble" style="width: 100%;">
          </el-date-picker>
          <span v-else>{{ row.momreturntime && row.momreturntime.substring(0, 10) }}</span>
        </template>
      </VTable>

    </div>

    <template #footer>
      <div class="wxts">
        温馨提示：点击存草稿后本单据可以修改删除，点击保存后本单据将不允许修改删除
      </div>
      <div class="fx-e-c ">
        <el-button type="primary" @click="Save(1)" :disabled="saveAble" v-show="editAble">存草稿</el-button>
        <!-- save出库1 编辑和新增都传 3 -->
        <el-button type="primary" @click="Save(0)" :disabled="saveAble" v-show="modalType">保 存</el-button>
        <el-button @click="reset">取 消</el-button>
      </div>
    </template>

  </el-dialog>
</template>
<script lang='ts' setup>
import { ElMessageBox, ElNotification, ElLoadingService, ElMessage } from 'element-plus';
import VTable from "@/components/table/index.vue";
import { computed, reactive, ref, watch } from 'vue';
import { $get, $post } from '@/utils/request';
import { isEmpty, deepClone, parseTime } from '@/utils/tool';
import VSelect from "@/components/select/index.vue";


/* ✨1.特殊属性 */
const emit = defineEmits<{
  (event: 'refresh'): void,
  (event: 'editback', row: any, select: any[]): void,
}>()
const saveAble = computed(() => {
  return tableData.value.length === 0
})
const btnAble = computed(() => {
  return selections.value.length === 0 || selections.value.some((item: any) => item.momredrush * 1)
})
const backAble = computed(() => {
  return selections.value.length === 0 || selections.value.some((item: any) => item.momlendnoreturnnumber == 0)
})
const rushAble = computed(() => {
  return selections.value.length === 0 || selections.value.some((item: any) => item.momlendreturnnumber != 0)
})
// 能否编辑
const editAble = computed(() => {
  return modalType.value == 1 || modalType.value == 2
})
const HEADDATA = ref();

/* ✨2.变量声明 */
let visible = ref(false);
//下拉load
let selectLoading = ref(false);
//弹窗类型
let modalType = ref(1);// 0 查看 1 新增  2 编辑 3出库
let rushVisible = ref(false);
let ParentId = ref('');//点击行的id
let ParentRow = {};//点击行
let houseCache = ref<any>({});//仓库暂存
let selectLoad = ref(false);
let materialLoad = ref(false);
let applicantOpt = ref<any[]>([]);//申请人下拉
// 基础信息
let headData = reactive<{ [x: string]: any }>({
  momdocumentstatus: "", //0草稿  1保存
  momdocumentcode: "", //单据编号
  momborrowandlendunits: "", //借入借出单位id
  momwarehouse: "", //出库仓库obj
  mombranch: "",
  momcreateedit: "", //经手人
  user: '',//申请人对象
  applicant: "", //申请人id
  applicantname: "", //申请人
  momcomponentdrawing: "",//部件图号
  momdocumenttime: "", //出库时间
  momenterwarehousetype: "3", //单据类型
  momdocumenremark: "", //工单备注
  momjobnumber: '',//工号
  part: '',//部件图号
  mompartdrawingnumber: '',//部件图号
  "id": "",
  "momenterwarehouse": "",//仓库id
  "scjhId": "",// 生产计划id
  "team": "",
  teamname: "",
  bzglid: "",//班组id
})
// 空表单
const EmptyForm: { [x: string]: any } = {
  momdocumentstatus: "", //0草稿  1保存
  momdocumentcode: "", //单据编号
  momborrowandlendunits: "", //借入借出单位id
  momwarehouse: "", //出库仓库obj
  mombranch: "",
  momcreateedit: "", //经手人
  user: '',//申请人对象
  applicant: "", //申请人id
  applicantname: "", //申请人
  momcomponentdrawing: "",//部件图号
  momdocumenttime: "", //出库时间
  momenterwarehousetype: "3", //单据类型
  momdocumenremark: "", //工单备注
  momjobnumber: '',//工号
  part: '',//部件图号
  mompartdrawingnumber: '',//部件图号
  "id": "",
  "momenterwarehouse": "",//仓库id
  "scjhId": "",// 生产计划id
  "team": "",
  teamname: "",
  bzglid: "",//班组id
}
//空行
const EmptyRow = {
  mommaterial: {},//物料信息
  id: "",//物料id
  mommaterialname: "", //物料名称
  mommaterialcode: "", //物料编号
  momweldingmaterialgrade: "", //牌号
  momspecification: "", //规格
  mominspectioncode: "", //检验编码
  momunit: "", //单位
  momdocumentcode: "", //
  momavailablestock: "",//库存
  momgoodsallocation: {}, //出出库货位
  momfreightspace: "",//货位id
  momfreightspacename: "",//货位
  momreservoirarea: "", //出出库库区
  momreservoirareaname: "",
  momdocumenremark: "", //备注
  momredrush: "0",//红冲状态
  momreturntime: "",//还回时间
  momnumber: 0,
  "mominventoryfloor": 0,
  "mommaintenancedays": 0,
  "mommaterialtype": "",//物料类型
  "mommodelnumber": "",//型号
  "mominventoryceiling": 0,
  "mompassballinspectiondays": 0,
  "version": null,
  momretutnquantity: 0,//出出库数量
  "momtype": ""
};
const Columns = [/* 字段 */
  {
    label: "物料名称",
    prop: "mommaterial",
    slot: "mommaterial_slot",
    width: 220,
  }, {
    label: "物料编号/图号",
    prop: "mommaterialcode",
  }, {
    label: "物料类型",
    prop: "mommaterialtype",
  }, {
    label: "型号",
    prop: "mommodelnumber",
  }, {
    label: "规格",
    prop: "momspecification",
  }, {
    label: "单位",
    prop: "momunit",
  }, {
    label: "可用库存",
    prop: "mominventoryceiling",
  }, {
    label: "数量",
    prop: "momnumber",
    slot: "qty_slot"
  }, {
    label: "已还回数",
    prop: "momlendreturnnumber",
  }, {
    label: "未还回数",
    prop: "momlendnoreturnnumber",
  }, {
    label: "出库货位",
    prop: "momgoodsallocation",
    slot: "house_slot",
  }, {
    label: "出库库区",
    prop: "momreservoirareaname",
  }, {
    label: "预计还回时间",
    prop: "momreturntime",
    slot: "passdate_slot"
  }, {
    label: "备注",
    prop: "momdocumenremark",
    slot: "note_slot",
  },
  {
    label: "红冲人",
    prop: "momredpunchperson",
    width: 156,
  }, {
    label: "红冲时间",
    prop: "momredpunchtime",
    format: (...data:any[])=>{ if (typeof data[2] === 'string') {
      return data[2].substring(0,10);
    } },
    width: 156,
  },
]
//表格
let tableData = ref<any[]>([]);
let selections = ref<any[]>([]);
let wuliaoOpt = ref<any[]>([]);
// 下拉
let GoodsCache = ref<{ [id: string]: any[] }>({});//货位缓存

let cangkuOpt = ref<any[]>([]);//仓库
let jobOpt = ref<any[]>([]);//工号
let partOpt = ref<any[]>([]);//部件号

/* ✨3.事件函数 */
// 必填校验（true则通过）
function RowRule() {
  let str = "";
  tableData.value.map((row, index, arr) => {
    switch (true) {
      case isEmpty(headData.user.userid):
        str += `申请人未填；`
        break;
      case isEmpty(headData.mompartdrawingnumber):
        str += `部件号未填；`
        break;
      case (row.momnumber <= 0 || row.momnumber <= 0):
        str += `第${index + 1}行数量填写错误；`
        break;
      case (row.momnumber > row.mominventoryceiling):
        str += `第${index + 1}行数量超出库存；`
        break;
      case isEmpty(row.id):
        str += `第${index + 1}行物料未填；`
        break;
      case isEmpty(row.momfreightspace):
        str += `第${index + 1}行货位未填；`
        break;
      case isEmpty(row.momreturntime):
        str += `第${index + 1}行还回时间未填；`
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
async function initData() {
  modalType.value = 1;
  let Serve = ElLoadingService({ text: "加载中，请稍候..." });
  Promise.all([
    $post('/api/dgmompt/dgmomgl/v1.0/Tooling/getCode', {}, false).then((res) => {
      headData.momdocumentcode = 'JCD' + res.data.code;
    }),
    $post('/api/dgmompt/dgmomgl/v1.0/ReportLossReportOverflow/getUser', {}, false).then((res) => {
      headData.momcreateedit = res.data.user.username;
    }),
    $post(`/api/dgmompt/dgmomgl/v1.0/Tooling/queryWarehouse/1`, {}, false).then((res) => {
      cangkuOpt.value = res.data.queryReportWarehouse;
    }),
    $post(`/api/dgmompt/dgmomgl/v1.0/Tooling/queryUsers/1`, {}, false).then((res) => {
      applicantOpt.value = res.data.user;
      applicantChange(res.data.user[0])
    }),
  ]).then((res) => {
    headData.momdocumenttime = parseTime(new Date());
    addRow();
    visible.value = true;
    Serve.close();
  })
}
// 查看
async function LookData(row: any) {
  ParentRow = deepClone(row);
  const { id, momdocumentstatus } = row;
  ParentId.value = id;
  rushVisible.value = momdocumentstatus == "0";
  modalType.value = 0;
  let res = await $post(`/api/dgmompt/dgmomgl/v1.0/Tooling/queryLendWarehousemx/${id}`, {})
  if (res.code == 200) {
    Object.assign(headData, row);
    headData.applicant = row.momapplicantid;
    headData.applicantname = row.momapplicant;
    headData.teamname = row.momteamname;
    tableData.value = res.data.enterWarehouseList;
    tableData.value.forEach(item => {
      item.warehouse = headData.momenterwarehouse;
      item.mominventoryceiling = item.momactualinventory;
      item.crkid = row.id;
    });
    visible.value = true;
  }
}
// 出库
async function OutData(row: any) {
  const { id } = row;
  rushVisible.value = false;
  modalType.value = 3;
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id })
  if (res.code == 200) {
    Object.assign(headData, res.data);
    tableData.value = res.data.details;
    visible.value = true;
  }
}

// 编辑
async function editData(row: any, type?: number) {
  const { id } = row;
  ParentId.value = id;
  modalType.value = type || 2;
  let Serve = ElLoadingService({ text: "加载中，请稍候..." });
  let res = await $post(`/api/dgmompt/dgmomgl/v1.0/Tooling/queryLendWarehousemx/${id}`, {}, false)
  if (res.code == 200) {
    // 回显
    Object.assign(headData, row);
    headData.applicant = row.momapplicantid;
    headData.applicantname = row.momapplicant;
    headData.user = { userid: row.momapplicantid, username: row.momapplicant };
    applicantOpt.value = [{ userid: row.momapplicantid, username: row.momapplicant }];
    headData.part = { id: row.scglid, mompartsdrawingnumber: row.mompartdrawingnumber };
    headData.scjhId = row.scglid;

    headData.momwarehouse = { id: row.momenterwarehouse, momwarehousename: row.momwarehousename };
    houseCache.value = { id: row.momenterwarehouse, momwarehousename: row.momwarehousename };
    headData.momenterwarehouse = row.momenterwarehouse;

    headData.momdocumenremark = row.momremark;

    headData.team = row.momteam;
    headData.teamname = row.momteamname;
    //明细表回显
    tableData.value = res.data.enterWarehouseList;
    tableData.value.forEach(item => {
      item.warehouse = headData.momenterwarehouse;
      item.crkid = row.id;
      item.mominventoryceiling = item.momactualinventory;
      item.momgoodsallocation = {
        "kqid": item.momreservoirarea,
        "kqmc": item.momreservoirareaname,
        "hwid": item.momfreightspace,
        "hwmc": item.momfreightspacename,
      };
      item.mommaterial = {
        hide: true,
        id: item.mommaterialid,
        label: item.mommaterialname + ' / ' + item.mommaterialcode + ' / ' + item.mommodelnumber + ' / ' + item.momspecification
      };
      if (Array.isArray(GoodsCache.value[row.id])) {
        GoodsCache.value[row.id].push(item.momgoodsallocation);
      } else {
        GoodsCache.value[row.id] = [item.momgoodsallocation];
      }
    });
    // 下拉选项回显
    $post(`/api/dgmompt/dgmomgl/v1.0/Tooling/queryWarehouse/1`, {}, false).then((res) => {
      cangkuOpt.value = res.data.queryReportWarehouse;
    }).then(async (res) => {
      let result = await $post(`/api/dgmompt/dgmomgl/v1.0/ReportLossReportOverflow/queryJobNumber`, {
        "houseId": houseCache.value.id,
        "number": '',
        "state": "0"
      }, false).then((res) => {
        selectLoad.value = false;
        jobOpt.value = res.data.queryJobNumberList.filter((item: any) => {
          return Boolean(item.momjobnumber);
        });
      })
      return result;
    }).then(async (res) => {
      let result;
      if (headData.momjobnumber) {
        result = await $post(`/api/dgmompt/dgmomgl/v1.0/ReportLossReportOverflow/queryNumber`, {
          "houseId": houseCache.value.id,
          "number": headData.momjobnumber,
          "state": "0"
        }, false).then((res) => {
          partOpt.value = res.data.queryJobNumberList;
        })
      }
      return result;
    })
      .then((res) => {
        getwuliaoOpt();
        visible.value = true;
        Serve.close();
      })

  }
}
// 获取工号
function getJobNo() {
  headData.momjobnumber = '';
  headData.part = "";
  jobOpt.value = [];
  partOpt.value = [];
  selectLoad.value = true;
  $post(`/api/dgmompt/dgmomgl/v1.0/ReportLossReportOverflow/queryJobNumber`, {
    "houseId": houseCache.value.id,
    "number": '',
    "state": "0"
  }, false).then((res) => {
    selectLoad.value = false;
    jobOpt.value = res.data.queryJobNumberList.filter((item: any) => {
      return Boolean(item.momjobnumber);
    });
  })
}
// 部件图号
function getPartNo() {
  partOpt.value = [];
  headData.mompartdrawingnumber = "";
  if (headData.momjobnumber) {
    $post(`/api/dgmompt/dgmomgl/v1.0/ReportLossReportOverflow/queryNumber`, {
      "houseId": houseCache.value.id,
      "number": headData.momjobnumber,
      "state": "0"
    }, false).then((res) => {
      partOpt.value = res.data.queryJobNumberList;
    })
  }
}
// 选完物料 获取货位
async function gethuoweiOpt(row: any) {
  selectLoading.value = true;
  let res = await $post(`/api/dgmompt/dgmomgl/v1.0/Tooling/queryIntoStorageReservoirArea`, {
    "ckId": houseCache.value.id,
    "wlId": row.mommaterial.id,
    "state": 2
  }, false)
  selectLoading.value = false;
  if (!res.data || res.data.queryIntoStorageReservoirAreaList.length === 0) {
    GoodsCache.value[row.mommaterial.id] = [];  // 缓存
    return Promise.reject("未查询到货位信息");
  } else {
    GoodsCache.value[row.mommaterial.id] = res.data.queryIntoStorageReservoirAreaList;  // 缓存
  }
}
// 选完仓库 获取物料
async function getwuliaoOpt() {
  materialLoad.value = true;
  wuliaoOpt.value = [];
  // 查询物料名称列表
  let res = await $post(
    `/api/dgmompt/dgmomgl/v1.0/Tooling/queryTkMaterial`,
    {
      "momwarehouse": houseCache.value.id
    }, false
  );
  if (!res.data || res.data.toolingList.length === 0) {
    ElNotification.warning("未查询到物料信息");
  } else {
    res.data.toolingList.forEach((val: any) => {
      val.label = val.mommaterialname + ' / ' + val.mommaterialcode + ' / ' + val.mommodelnumber + ' / ' + val.momspecification
    });
    wuliaoOpt.value = res.data.toolingList;
  }
  materialLoad.value = false;
}
// 回显货位
function backShowGoods(visible: boolean, row: any) {
  // 下拉显示且id存在
  if (visible && row.momfreightspace) {
    let flag: boolean = !Array.isArray(GoodsCache.value[row.id]) || // 是否需要获取物料数据
      GoodsCache.value[row.id].some((item) => item.hide);// 带hide的是编辑时用来暂时回显的数据
    if (flag) {
      gethuoweiOpt(row);
    }
  }
}
// 切换仓库
function HouseChange(house: any) {
  if (tableData.value.length === 1 && tableData.value[0].mommaterial.label) {
    ElMessageBox.confirm('切换仓库将会清空已有数据，是否继续', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      houseCache.value = house;
      headData.momenterwarehouse = house.id;
      tableData.value = [];
      addRow();
      getwuliaoOpt();
      getJobNo();
    }).catch(() => {
      headData.momwarehouse = houseCache.value;
    })
  } else {
    houseCache.value = house;
    headData.momenterwarehouse = house.id;
    getJobNo();
    getwuliaoOpt();
    tableData.value = [];
    addRow();
  }
}
//选完货位 设置库区
function setReservoirarea(row: any) {
  row.mominventoryceiling = row.momgoodsallocation["momactualinventory"];
  row.momfreightspace = row.momgoodsallocation["hwid"];
  row.momreservoirarea = row.momgoodsallocation["kqid"];
  row.momreservoirareaname = row.momgoodsallocation["kqmc"];
}
// 搜索用户
function searchUser(val: string) {
  if (val === '') {
    return;
  }
  selectLoad.value = true;
  $post(`/api/dgmompt/dgmomgl/v1.0/Tooling/queryUsers/${val}`, {}, false).then((res) => {
    selectLoad.value = false;
    if (res.code == 200) {
      applicantOpt.value = res.data.user;
    }
  });
}
// 选择用户
function applicantChange(val: any) {
  headData.applicant = val.userid;
  headData.user = val;
  headData.team = val.bzglid;
  headData.teamname = val.teamname;
}
/* ✨4.功能按钮函数 */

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
  if (isNaN(row.mompassballinspectiondays)) {
    ElMessage.warning("预计还回天数非法数字");
  }
  let notEdit = {
    mominventoryceiling: '',
    momreturntime: parseTime(row.mompassballinspectiondays * 24 * 60 * 60 * 1000 + (new Date().getTime())),
  };
  Object.assign(row, val);
  Object.assign(row, notEdit);
  gethuoweiOpt(row);
}
// 保存
async function Save(type: number) {
  if (!RowRule()) {
    return;
  }
  let body: any = {};
  Object.assign(body, headData);
  body.momdocumentstatus = type;//存储类型 0 保存  1 草稿
  // 把下拉框的 id 和 name 都传过去
  body.insertEnterWarehousMxList = tableData.value.map(item => {
    let obj: any = {};
    Object.assign(obj, item);
    obj.mommaterialid = item["mommaterial"]["id"];
    return obj
  });
  let url = "/api/dgmompt/dgmomgl/v1.0/Tooling/insertLendWarehouse";// 新增 
  let res = await $post(
    url,
    body
  );
  if (res.code == 200) {
    reset();
    visible.value = false;
    emit('refresh');
    ElNotification.success({
      title: "提示",
      message: "保存成功",
    });
  }
}
// 红冲
async function redRush() {
  let body = [];
  body = selections.value;// 选中数据
  let res = await $post(
    `/api/dgmompt/dgmomgl/v1.0/Tooling/redRushLendWarehouse`,
    body
  );
  if (res.code == 200) {
    Promise.all([
      LookData({ id: ParentId.value, momdocumentstatus: Number(rushVisible.value) }),
      emit('refresh')
    ]).then(() => {
      ElNotification.success({
        title: "提示",
        message: "红冲成功",
      });
    })
  } else if (res.code != 200) {
    ElNotification.error({ title: "错误", message: res.info });
  }
}
// 还回
function EditBack() {
  emit('editback', ParentRow, selections.value)
  reset();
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
  GoodsCache.value = {};
  jobOpt.value = [];
  partOpt.value = [];
  houseCache.value = {};
  for (const key in EmptyForm) {
    if (Object.prototype.hasOwnProperty.call(headData, key)) {
      headData[key] = EmptyForm[key];
    } else {
      delete headData[key];
    }
  }
  visible.value = false;
}


/* ✨4.默认执行函数 */
// 行颜色
function RowColor({ row }: any) {
  if (row.momredrush == 1 && row.momflag) {
    return "red";
  } else if (row.momredrush == 1) {
    return "blue";
  }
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