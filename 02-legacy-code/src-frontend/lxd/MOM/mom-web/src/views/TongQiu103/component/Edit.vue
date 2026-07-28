<template>
  <el-dialog v-model="visible" :title="modelType === 0 ? '新增' : '编辑'" draggable :append-to-body="false" width="90%"
    :before-close="closeTip" top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>参数填写</h4>
        </div>
      </div>
      <el-form :model="formData" :rules="rules" ref="FORM" label-width="100px" inline>
        <div class="fx-s-c">
          <el-form-item label="工 号" prop="momJobNumber" label-width="75px">
            <el-select v-model="formData.momJobNumber" placeholder="工号" filterable clearable @change="getPartNo" :disabled="!!modelType">
              <el-option v-for="item in jobOpt" :label="item.momJobNumber" :value="item.momJobNumber"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="部件图号" prop="momPartDrawNo">
            <el-select v-model="formData.PartDrawNo" placeholder="部件图号" filterable :loading="selectLoading" clearable
              value-key="id" @change="loadData" :disabled="!!modelType">
              <el-option v-for="item in partOpt" :label="item.momPartDrawNo" :value="item"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="部件名称" prop="momPartDrawName">
            <el-input v-model="formData.momPartDrawName" placeholder="部件名称" disabled></el-input>
          </el-form-item>
        </div>
        <div class="fx-s-c">
          <el-form-item label="水 温" prop="momWaterTemperature" label-width="75px">
            <el-input v-model="formData.momWaterTemperature" placeholder="请输入" clearable></el-input>
          </el-form-item>
          <el-form-item label="保压时间" prop="momHoldingTime">
            <el-input v-model="formData.momHoldingTime" placeholder="请输入" clearable></el-input>
          </el-form-item>
          <el-form-item label="试验压力" prop="momTestPressure">
            <el-input v-model="formData.momTestPressure" placeholder="请输入" clearable></el-input>
          </el-form-item>
          <el-form-item label="工作压力" prop="momWorkPressure">
            <el-input v-model="formData.momWorkPressure" placeholder="请输入" clearable></el-input>
          </el-form-item>
        </div>
      </el-form>
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
          <h4>参数计算</h4>
        </div>
        <div class="fx fx-group">
          <el-button style="color: #fff;" :color="__primary" class="item" @click="computeResult">计算</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="Columns" :table-data="tableData" :span-method="spanMethod">
        <template #Ball_slot="{ row }">
          <el-select v-model="row.momSelectBall" placeholder="请选择" filterable>
              <el-option v-for="item in ballList" :key="item.id" :label="item.specifications" :value="item.specifications">
              </el-option>
          </el-select>
        </template>
        <template #rowHeader="{ row }">
          <div class="fx-b-c row-header" v-if="row.header">
            <div class="header-item"><b>管子公称外径(Dw):</b><el-input v-model="row.momPipeNominalDw" type="number"
                placeholder="请输入" @change="computePipeNominalDn(row)"></el-input></div>
            <div class="header-item"><b>管子公称壁厚(δ):</b><el-input v-model="row.momPipeNominalThick" type="number"
                placeholder="请输入" @change="computePipeNominalDn(row)"></el-input></div>
            <div class="header-item"><b>弯管半径(R):</b><el-input v-model="row.momBendRadius" type="number"
                placeholder="请输入"></el-input></div>
            <div class="header-item"><b>螺纹高度:</b><el-input v-model="row.momThreadHeight" type="number" placeholder="请输入"
                @change="computePipeNominalDn(row)"></el-input></div>
            <div class="header-item"><b>管子公称内径(Dn):</b><el-input v-model="row.momPipeNominalDn" placeholder="不可输入"
                readonly></el-input></div>
          </div>
          <div v-else>
            {{ row.momPipeDock }}
          </div>
        </template>
      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="Save">保 存</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { onMounted, reactive, ref } from 'vue';
import { deepClone, filterParmsFormat, getTheme, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VTable from "@/components/table/index.vue";
import { $post, } from '@/utils/request';
import { ElMessageBox, ElNotification, } from 'element-plus';
import { SpanMethodProps } from '@/components/table/VTable';
import { v4 as uuidv4 } from 'uuid';

/* ✨ 1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit'): void,
}>()
let selectLoading = ref(false);

/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
const modelType = ref(0); // 0新增 1编辑
// 头部
const FORM = ref<any>();
let formData = reactive<any>({
  momuuid: "",
  "momJobNumber": "",
  "momPartDrawNo": "",
  PartDrawNo: null,
  momPartDrawName: "", // 部件名称
  "momProjectPlan": "",
  "momWorkShopId": "",
  momPartOrderId:"", // 部件id
  momPipeNominalDw: "", // 管子公称外径
  momWaterTemperature: "", // 水温
  momHoldingTime: "", // 保压时间
  momTestPressure: "", // 试验压力
  momBendRadius: "", // 弯管半径
  momPipeNominalThick: "", // 管子公称壁厚
  momPipeNominalDn: "", // 管子公称内径
  momThreadHeight: 0, // 螺纹高度
  momWorkPressure: "", // 工作压力
})
const rules = {
  momJobNumber: [
    {
      required: true,
      message: '请选择工号',
      trigger: 'blur',
    },
  ],
  momPartDrawNo: [
    {
      required: true,
      message: '请选择部件图号',
      trigger: 'blur',
    },
  ],
  momPipeNominalDw: {
    required: true,
    message: '管子公称外径必填',
    trigger: 'blur',
  },
  momPipeNominalThick: {
    required: true,
    message: '管子公称壁厚必填',
    trigger: 'blur',
  },
  momPipeNominalDn: {
    required: true,
    message: '管子公称内径必填',
    trigger: 'blur',
  },
  momBendRadius: {
    required: true,
    message: '弯管半径必填',
    trigger: 'blur',
  },
}
const Columns = [
  {
    label: "管子有无对接",
    prop: "momPipeDock",
    slot: "rowHeader",
    width: 120,
  }, {
    label: "管子有无弯头",
    prop: "momPipeBend",
    width: 120,
  }, {
    label: "对接通球直径",
    prop: "momDiameterDock",
  }, {
    label: "弯头通球直径",
    prop: "momDiameterBend",
  }, {
    label: "(电建规)通球直径",
    prop: "momDiameter",
  }, {
    label: "计算结果",
    prop: "momResult",
  }, {
    label: "最小通球直径",
    prop: "momMimDiameter",
  }, {
    label: "实际选用钢球",
    prop: "momSelectBall",
    slot: "Ball_slot"
  },
]
//数据
const tableData = ref<any[]>([]);
const MaterialData = ref<any[]>([]); //材质规格数据
//班组
const jobOpt = ref<any[]>([]); //下拉选项
const partOpt = ref<any[]>([]); //下拉选项

/* ✨ 3.功能按钮函数 */
// 初始化
function init(data: any) {
  const dataCopy = deepClone(data);
  getBallList();
  if (dataCopy) {
    modelType.value = 1;
    Object.assign(formData, dataCopy);
    getPartNo();
    MaterialData.value = dataCopy.materialSpes || [];
    computeResult();
  } else {
    modelType.value = 0;
    visible.value = true;
  }
}

// 水压油包下发后初始化
function initAfter(data: any) { 
  modelType.value = 0;
  visible.value = true;
  formData.momJobNumber = data.momJobNumber;
  getBallList(false);
  getPartNo().then(res => {
    // 便利部件号列表找到部件号为 data.momPartDrawNo 的项次，并使用这一项执行loadData
    const querydata = partOpt.value.find((v: any) => { return v.momPartDrawNo === data.momPartDrawNo });
    if (querydata) {
      formData.PartDrawNo = querydata;
      loadData(querydata);
    }
  });
}

// 保存
function Save() {
  FORM.value.validate((valid: boolean) => {
    if (valid) {
      computeResult();
      let str = "";
      tableData.value.forEach((item: any, index) => {
        if (item.header) {
          const oldVal = tableData.value.filter((v: any) => { return v.momuuid === item.momuuid && !v.header });
          if (oldVal.length === 0) {
            str += `第${index}条未计算数据`
          }
          item.piggingDetails = oldVal.map((v: any) => {
            return {
              momDiameter: v.momDiameter,
              momDiameterBend: v.momDiameterBend,
              momDiameterDock: v.momDiameterDock,
              momPipeBend: v.momPipeBend,
              momPipeDock: v.momPipeDock,
              momSelectBall: v.momSelectBall,
              momMimDiameter: v.momMimDiameter,
              momResult: v.momResult,
            }
          });
        }
      })
      console.log(str);
      if (modelType.value === 0) {
        $post('/api/dgmompt/dgmomgl/v1.0/piggingDataService/saveData', {
          ...formData,
          materialSpes: tableData.value.filter((v: any) => { return v.header })
        })
          .then(res => {
            ElNotification.success({ message: '保存成功' });
            emit('submit');
            reset();
          })
      } else {
        $post('/api/dgmompt/dgmomgl/v1.0/piggingDataService/updateData', {
          ...formData,
          materialSpes: tableData.value.filter((v: any) => { return v.header })
        })
          .then(res => {
            ElNotification.success({ message: '修改成功' });
            emit('submit');
            reset();
          })
      }

    }
  })
}

/**
 * 计算结果
 * @param init 是否是初始化，初始化时会到ballList中遍历找相近的值进行赋值
*/
function computeResult() {
  // 根据MaterialData中的数据生成tableData
  const arr: any[] = [];
  MaterialData.value.forEach((item: any) => {

    // 编辑
    if (item.piggingDetails) {
      item.header = true;
      arr.push(item);
      arr.push(...item.piggingDetails.map((v: any) => { v.momuuid = item.momuuid; return v; }));
      item.piggingDetails = null;
    } else {
      // 新增
      item.momPipeNominalDn = computePipeNominalDn(item);
      if (!item.momPipeNominalDw || !item.momBendRadius || !item.momPipeNominalThick || !item.momPipeNominalDn) {
        console.log('缺少必要参数', item);
        return;
      }
      const { momPipeNominalDw, momBendRadius, momPipeNominalDn, momuuid } = item;
      const momDiameterDock = computeDockDiameter(parseFloat(momPipeNominalDn));
      const momDiameterBend = computeBendDiameter(parseFloat(momPipeNominalDw), parseFloat(momBendRadius), parseFloat(momPipeNominalDn));
      const momDiameter = computeDiameter(parseFloat(momPipeNominalDw), parseFloat(momBendRadius), parseFloat(momPipeNominalDn));
      const valMap = new Map();
      tableData.value.forEach((v: any) => { 
        if (v.momuuid === item.momuuid && !v.header) {
          valMap.set(v.momResult, v.momSelectBall)
        }
      });
      console.log(momuuid,valMap);
      
  
      arr.push(item);
      if (item.momBendRadius * 1 >= 150) {
        arr.push({
          momuuid,
          momPipeDock: "有",
          momPipeBend: "无",
          momSelectBall: valMap.get("直管有对接的通球直径") || 0,
          momDiameterDock,
          momDiameterBend,
          momDiameter,
          momResult: "直管有对接的通球直径",
          momMimDiameter: Math.max(momDiameterDock, momDiameter), // 取 momDiameterDock 和 momDiameter 中的最大值
        });
      }
      if (item.momBendRadius * 1 < 1000) {
        arr.push({
          momuuid,
          momPipeDock: "有",
          momPipeBend: "有",
          momSelectBall: valMap.get("弯管且有对接的通球直径") || 0,
          momDiameterDock,
          momDiameterBend,
          momDiameter,
          momResult: "弯管且有对接的通球直径",
          momMimDiameter: Math.max(Math.min(momDiameterDock, momDiameterBend), momDiameter), // 取 momDiameterDock 和 momDiameterBend 中的最小值 ;再与 momDiameter 取最大值
        });
      }
      if (item.momBendRadius * 1 >= 150) {
        arr.push({
          momuuid,
          momPipeDock: "无",
          momPipeBend: "无",
          momSelectBall: valMap.get("直管无对接的通球直径") || 0,
          momDiameterDock,
          momDiameterBend,
          momDiameter,
          momResult: "直管无对接的通球直径",
          momMimDiameter: Number((0.9 * parseFloat(momPipeNominalDn)).toFixed(2)), // 取 0.9Dn
        });
      }
      if (item.momBendRadius * 1 < 1000) {
        arr.push({
          momuuid,
          momPipeDock: "无",
          momPipeBend: "有",
          momSelectBall: valMap.get("弯管且无对接的通球直径") || 0,
          momDiameterDock,
          momDiameterBend,
          momDiameter,
          momResult: "弯管且无对接的通球直径",
          momMimDiameter: Math.max(momDiameterBend, momDiameter), // 取 momDiameterBend 和 momDiameter 中的最大值
        });
      }
    }
  });

  tableData.value = arr.flat();
  tableData.value.forEach((item: any, index) => { 
    let min = 1; // 最小差值
    let minVal = 0; // 最小值
    ballList.value.forEach((v: any) => { 
      const _min = Math.abs(v.specifications - item.momMimDiameter);
      if (_min < min) {
        min = _min;
        minVal = v.specifications;
      }
    });
    if (min < 1) {
      item.momSelectBall = minVal;
    }
  });
}

/* ✨ 4.事件函数 */

// 解析部件参数
function loadData(data: any) {
  tableData.value = [];
  formData.momProjectPlan = data.momProjectPlan;
  formData.momWorkShopId = data.momWorkShopId;
  formData.momPartDrawNo = data.momPartDrawNo;
  formData.momPartOrderId = data.id;
  formData.momPartDrawName = data.momPartDrawName;
  formData.momWaterTemperature = "20℃~70℃",
  formData.momHoldingTime = "≥10s",
  formData.momTestPressure = "",
  // 查询材质规格数据
  $post('/api/dgmompt/dgmomgl/v1.0/piggingDataService/getMaterialSpeData', { momPartDrawNo: formData.momPartDrawNo }).then(res => {
    MaterialData.value = res.data || [];
    const len = MaterialData.value.length;
    const rMap = new Map();
    for (let i = 0; i < len; i++) {
      const element = deepClone(MaterialData.value[i]);
      element.momBendRadius = "R1000";
      element.momuuid = uuidv4();
      if (!rMap.has(element.momPipeNominalDw)) {
        MaterialData.value.push(element);
        rMap.set(element.momPipeNominalDw, true);
      }
    }
    // 根据材质规格循环创建表格数据,结构特征:每一条材质规格生成一个具备header:true的行,并合并当前formData的数据到行
    MaterialData.value.forEach((item: any) => {
      if (!item.momPipeNominalDw || !item.momPipeNominalThick) {
        return;
      }
      formData.momuuid = item.momuuid;
      if (item.momBendRadius) {
        formData.momBendRadius = item.momBendRadius.replace('R', '');
      } else {
        formData.momBendRadius = ""
      }
      formData.momPipeNominalDw = item.momPipeNominalDw;
      formData.momPipeNominalThick = item.momPipeNominalThick;
      Object.assign(item, formData);
      item.header = true;
      item.momPipeNominalDn = computePipeNominalDn(item);
      tableData.value.push(item);
    });
  })
  // 查询水压
  $post("/api/dgmompt/dgmomgl/v1.0/piggingDataService/getWorkPressureData", { momPartDrawNo: formData.momPartDrawNo }).then(res => { 
    if (res.data ) {
      formData.momWorkPressure = res.data.momWorkPressure || "";
      formData.momTestPressure = res.data.momTestPressure || "";
    }
  });
}

// 计算对接通球直径
function computeDockDiameter(Dn: number) {
  let value = 0;
  switch (true) {
    case Dn <= 25:
      value = 0.75 * Dn
      break;
    case 25 < Dn && Dn <= 40:
      value = 0.8 * Dn
      break;
    case 40 < Dn && Dn <= 55:
      value = 0.85 * Dn
      break;
    case 55 < Dn:
      value = 0.9 * Dn
      break;
    default:
      break;
  }
  return Number(value.toFixed(2));
}

// 计算弯头通球直径
function computeBendDiameter(Dw: number, R: number, Dn: number) {
  let value = 0;
  switch (true) {
    case R < Dw:
      value = 0.65 * Dn;
      break;
    case Dw <= R && R < 1.4 * Dw:
      value = 0.7 * Dn;
      break;
    case 1.4 * Dw <= R && R < 1.8 * Dw:
      value = 0.75 * Dn;
      break;
    case 1.8 * Dw <= R && R < 2.5 * Dw:
      value = 0.8 * Dn;
      break;
    case 2.5 * Dw <= R && R < 3.5 * Dw:
      value = 0.85 * Dn;
      break;
    case 3.5 * Dw <= R:
      value = 0.9 * Dn;
      break;
    default:
      break;
  }
  return Number(value.toFixed(2));
}

// 计算(电建规)通球直径
function computeDiameter(Dw: number, R: number, Dn: number) {
  let value = 0;
  switch (true) {
    case 60 <= Dw && Dw <= 76:
      if (R >= 2.5 * Dw) {
        value = 0.85 * Dn;
      } else if (1.8 * Dw <= R && R < 2.5 * Dw) {
        value = 0.75 * Dn;
      } else if (1.4 * Dw <= R && R < 1.8 * Dw) {
        value = 0.7 * Dn;
      } else {
        value = 0.65 * Dn;
      }
      break;
    case 32 < Dw && Dw < 60:
      if (R >= 2.5 * Dw) {
        value = 0.8 * Dn;
      } else if (1.8 * Dw <= R && R < 2.5 * Dw) {
        value = 0.75 * Dn;
      } else if (1.4 * Dw <= R && R < 1.8 * Dw) {
        value = 0.7 * Dn;
      } else {
        value = 0.65 * Dn;
      }
      break;
      break;
    case Dw <= 32:
      if (R >= 2.5 * Dw) {
        value = 0.7 * Dn;
      } else if (1.8 * Dw <= R && R < 2.5 * Dw) {
        value = 0.7 * Dn;
      } else if (1.4 * Dw <= R && R < 1.8 * Dw) {
        value = 0.7 * Dn;
      } else {
        value = 0.65 * Dn;
      }
      break;
      break;
    default:
      break;
  }
  return Number(value.toFixed(2));
}

// 计算管子公称内径
function computePipeNominalDn(data: any) {
  data.momPipeNominalDn = (data.momPipeNominalDw * 1 - 2 * data.momPipeNominalThick - 2 * data.momThreadHeight).toFixed(2);
  return data.momPipeNominalDn;
}

// 表格合并方法
function spanMethod({ row, column, rowIndex, columnIndex }: SpanMethodProps) {
  if (row.header === true) {
    if (columnIndex === 0) {
      return {
        rowspan: 1,
        colspan: 1,
      }
    } else if (columnIndex === 1) {
      return [1, 8]
    } else {
      return {
        rowspan: 1,
        colspan: 0,
      }
    }
  }
}

/* ✨ 5.默认执行函数 */

// 获取工号
async function getJobNumber() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/piggingDataService/getPartOrderData', { status: 0 }, false);
  jobOpt.value = res.data || [];
  return res;
}
// 获取部件号
function getPartNo() {
  partOpt.value = [];
  formData.PartDrawNo = "";
  selectLoading.value = true;
  return $post('/api/dgmompt/dgmomgl/v1.0/piggingDataService/getPartOrderData', { status: 1, momJobNumber: formData.momJobNumber })
    .then(res => {
      partOpt.value = res.data || [];
      res.data.some((item: any) => {
        if (item.momPartDrawNo === formData.momPartDrawNo) {
          formData.PartDrawNo = item;
          return true;
        }
      });
      selectLoading.value = false;
      visible.value = true;
    });
}
// 获取钢球列表
const ballList = ref<any[]>([]);
function getBallList(laod: boolean = true) { 
  const query = filterParmsFormat([{
    compare: 6,
    filed: "Specifications",
    value: "",
  }])
  return $post("/api/dgmompt/dgmomgl/v1.0/steelballhqy_frm/extension/filter", query, laod).then(res => { 
    ballList.value = res.returnValue.result || [];
    ballList.value.forEach((item: any) => { item.specifications = Number(item.specifications) });
  });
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
  FORM.value.resetFields();
  formData.momPartDrawNo = "";
  formData.momJobNumber = "";
  formData.PartDrawNo = "";
  tableData.value = [];
  ballList.value = [];
  visible.value = false;
}

onMounted(() => {
  getJobNumber();
})
defineExpose({
  init,
  initAfter
})
</script>
<style scoped>
.table-box {
  height: 400px;
}

.table-header {
  padding-top: 0;
}

.row-header {
  padding: 10px 0;
  width: 100%;
  overflow-x: auto;
  background-color: #409eff1f;
}
.header-item>.el-input{
  width: 100px;
}
</style>