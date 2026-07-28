<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="formData.momstatus" class="fill-tabs" @tab-change="handleClick" stretch style="height: 100%;">

        <!-- Tab1 -->
        <el-tab-pane label="弯管检查表单" class="fx-col" name="0" style="overflow: auto;">
          <el-row :gutter="5" align="middle" justify="end" class="aside-search" style="padding-top:20px ;">
            <el-col :span="24">
              <el-input v-model="headData.headCode" @keyup.enter="loadData" placeholder="管圈条码">
                <template #append><el-icon @click="openCamera" style="color:#409eff ;">
                    <FullScreen />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>
          <el-divider><b>基础信息</b></el-divider>

          <el-descriptions :column="2" border size="small" style="padding: 5px 10px;">
            <el-descriptions-item label="工号:">{{ headData.jobNumber }}</el-descriptions-item>
            <el-descriptions-item label="部件图号:">{{ headData.partsDrawingNumber }}</el-descriptions-item>
            <el-descriptions-item label="零件图号:">{{ headData.componentDrawingNumber }}</el-descriptions-item>
            <el-descriptions-item label="制造标准:">{{ headData.facStandards }}</el-descriptions-item>
            <el-descriptions-item label="质检点位:">{{ headData.qcPoints }}</el-descriptions-item>
            <el-descriptions-item label="检验标准:">{{ headData.inspectionName }}</el-descriptions-item>
            <el-descriptions-item label="关联工序:">{{ headData.process }}</el-descriptions-item>
          </el-descriptions>

          <el-divider><b style="color: #1989fa;">弯头信息</b></el-divider>

          <div class="fx-c-c" style="height: fit-content;">
            <van-form @submit="submitForm">
              <FormCard :Data="listData" :field-conf="fieldConf" :column="2" style="padding-bottom: 100px;"
                @val-change="valueValid">
                <template #result_slot="{ row }">
                  <van-radio-group v-model="row.qualified" direction="horizontal" style="position: relative">
                    <van-radio :name="0">合格</van-radio>
                    <van-radio :name="1">不合格</van-radio>
                    <div style="position: absolute;top: 0;left: 0;width: 100%;color: transparent;">1</div>
                  </van-radio-group>
                </template>
                <template #footer>
                  <van-button round block type="primary" native-type="submit">
                    提 交
                  </van-button>
                </template>
              </FormCard>
            </van-form>
          </div>
        </el-tab-pane>

        <!-- Tab2 -->
        <el-tab-pane label="弯管检查记录" class="fx-col" name="1">
          <el-row :gutter="5" align="middle" justify="end" class="aside-search">
            <el-col :span="12">
              <el-input v-model="formData.momCreateEdit_lastChangedBy" @keyup.enter="loadData" placeholder="检测人"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.headCode" @keyup.enter="loadData" placeholder="管圈条码">
                <template #append><el-icon @click="openCamera" style="color:#409eff ;">
                    <FullScreen />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" justify="end" class="aside-search" style="padding-top: 0;">
            <el-col :span="24">
              <DateSelect @submit="DateRangeChange" :search="true" :value="formData.plantime"></DateSelect>
            </el-col>
          </el-row>


          <FormCard :Data="logData" :field-conf="LookFieldConf" @click-card="goTask" :column="2"
            @val-change="valueValid">
          </FormCard>
        </el-tab-pane>

      </el-tabs>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, onActivated } from "vue";
import { useRouter } from "vue-router";
import FormCard from "@/components/FormCard.vue";
import DateSelect from "@/components/DateRange.vue";
import { $post } from '@/utils/request'
import { reactive } from "vue";
import { FullScreen } from "@element-plus/icons-vue";
import { ElMessage } from "element-plus";
import { filterParmsFormat, scanQRCode } from "@/utils/tool";

const router = useRouter();

/* ✨ 默认执行函数 */
onActivated(() => { });

// =========== 1.头部搜索 ===========

const headData = reactive({
  jobNumber: "", // 工号
  partsDrawingNumber: "",//部件图号
  componentDrawingNumber: "",//零件图号
  facStandards: "",//制造标准
  qcPoints: "",//质检点位
  inspectionName: "",//检验标准
  process: "",//工序
  processSerialNumber: "",
  processNo: "",
  processName: "",
  headCode: "",//头码
  tailCode: "",//尾码
  xbkId: "",//线边库ID 多个都好隔开
})
const formData = reactive({
  headCode: "",//头码
  momCreateEdit_lastChangedBy: "", //检查人
  plantime: ["",""], // 日期
  momstatus: '0',//tab
})



// 打开扫码
function openCamera() {
  scanQRCode().subscribe(handleCamera);

}
// 扫码成功
function handleCamera(code: string) {
  formData.momstatus ? formData.headCode = code : headData.headCode = code;
  loadData();
}


// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([]);
let logData = ref<listType[]>([]); // 记录数据
// 卡片字段
const fieldConf = [{
  label: '材质:',
  prop: 'mrl'
}, {
  label: '规格:',
  prop: 'spec',
}, {
  label: '弯曲半径(R):',
  prop: 'bendingRadius'
}, {
  label: '弯头总数:',
  prop: 'baseElbowTotal',
}, {
  label: '已检头数:',
  prop: 'baseDetectedTotal'
}, {
  label: '最小壁厚要求:',
  prop: 'minWtReq',
}, {
  label: '最小外径:',
  prop: 'minOuterDiameter',
  type: "number",
}, {
  label: '最大外径:',
  prop: 'maxOuterDiameter',
  type: "number",
}, {
  label: '弯管拉伸面最小壁厚:',
  prop: 'minWallThickness',
  span: 24,
  type: "number",
}, {
  label: '技术要求(%):',
  prop: 'technicalReq',
  format:(val:number)=>val*100
}, {
  label: '实际圆度(%):',
  prop: 'actualRoundness',
}, {
  label: '检查结果:',
  prop: 'qualified',
  span: 24,
  slot: "result_slot"
  // 技术要求>实际圆度 并且 最小壁厚要求>弯管拉伸面 两个条件同时满足为合格，否则不合格
},]

const LookFieldConf = [{
  label: '管圈条码:',
  prop: 'headCode',
  span: 24,
  format: (val: any, row: any) => { return val + '/' + row.tailCode }
}, {
  label: '工号:',
  prop: 'jobNumber',
}, {
  label: '部件图号:',
  prop: 'partsDrawingNumber'
}, {
  label: '零件图号:',
  prop: 'componentDrawingNumber',
}, {
  label: '弯头数:',
  prop: 'elbowTotal'
}, {
  label: '已检头数:',
  prop: 'detectedTotal'
}, {
  label: '合格弯头数:',
  prop: 'unqualifiedTotal',
  format: (val: any, row: any) => { return row.detectedTotal - val }
}, {
  label: '检测人:',
  prop: 'momCreateEdit',
  span: 8,
  format: (val: any, row: any) => { return row.momCreateEdit.lastChangedBy }

}, {
  label: '检测时间:',
  prop: 'momCreateEdit',
  span: 16,
  format: (val: any, row: any) => { return row.momCreateEdit.createdOn }
},]
/* ✨ 函数 */
// 查询
function loadData() {
  if (formData.momstatus === "0") {
    $post("/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/eblowSampling/query", { headCode: headData.headCode }).then((res) => {
      if (res && res.length > 0) {
        const code = headData.headCode;
        Object.assign(headData, res[0]);
        headData.headCode = code;
        headData.process = "" + headData.processSerialNumber;
        headData.process += " / " + headData.processNo;
        headData.process += " / " + headData.processName;

        listData.value = res[0]["elbowSamplingDetail"];
        listData.value.forEach((item: any) => {
          item.qualified = item.qualified * 1;
          item.id = item.elbowSamplingDetailId;
          item.mrl = item.elbowSamplingBase["mrl"];
          item.spec = item.elbowSamplingBase["spec"];
          item.bendingRadius = item.elbowSamplingBase["bendingRadius"].substring(1);
          item.baseElbowTotal = item.elbowSamplingBase["baseElbowTotal"];
          item.baseDetectedTotal = item.elbowSamplingBase["baseDetectedTotal"];
          item._technicalReq = (item.bendingRadius*1/matchNumbersInParentheses(item.spec)).toFixed(2);
          switch (true) {
            case item._technicalReq<=1.4:
              item.technicalReq = 0.14;
              break;
            case 1.4<item._technicalReq&&item._technicalReq<2.5:
              item.technicalReq = 0.12;
              break;
            case 2.5<=item._technicalReq&&item._technicalReq<4:
              item.technicalReq = 0.1;
              break;
            case 4<=item._technicalReq:
              item.technicalReq = 0.08;
              break;
            default:
              break;
          }

          try {
            item.corrosionAllowance = item.elbowWtConfig["corrosionAllowance"] * 1;//腐蚀余量 A1
            item.ecMinWallThickness = item.elbowWtConfig["ecMinWallThickness"] * 1;// 最小外经 D0
            item.specNumber = item.elbowWtConfig["spec"].substring(1, item.elbowWtConfig["spec"].search('*')); // C1
          } catch {
            console.error("配置项不存在")
            item.corrosionAllowance = 23;//腐蚀余量 A1
            item.ecMinWallThickness = 12;// 最小外经 D0
            item.specNumber = "φ60×8".substring(1, "φ60×8".search('×')); // C1
          }

        });
      }
    })
  } else if (formData.momstatus === "1") {
    const data = filterParmsFormat([
      { compare: 3, filed: "momCreateEdit_lastChangedOn", value: formData.plantime[0] },
      { compare: 5, filed: "momCreateEdit_lastChangedOn", value: formData.plantime[1] },
      { compare: 0, filed: "momCreateEdit_lastChangedBy", value: formData.momCreateEdit_lastChangedBy },
      { compare: 6, filed: "headCode", value: formData.headCode },
    ])
    $post('/api/dgmompt/dgmomgl/v1.0/elbowsamplingpage_frm/extension/filter', data).then((res: any) => {
      logData.value = res.returnValue.result;
    })
  }
}
// 提交
function submitForm() {
  let msg = "";
  // 至少有一张卡片最大外径、最小外径、检测结果同事有值
  const query = listData.value.filter((item, index) => {
    if (item.maxOuterDiameter < item.minOuterDiameter) {
      msg = "最小外径不能大于最大外径！";
      return false;
    }
    return (item.maxOuterDiameter && item.minOuterDiameter && item.qualified !== 9 && item.delete !== false)
  })
  if (query.length === 0 && !msg) {
    msg += "至少填写完一条检验项！";
  }
  if (msg) {
    ElMessage.warning(msg);
  } else {
    $post("/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/elbowSamplingDetail/typeCheckIn", query).then((res) => {
      ElMessage.success("提交成功")
    })
  }
}

/* ✨ 事件 */
// 标签页
const handleClick = (tabName: string) => {
  if (tabName === "1") {
    loadData()
  }
}

// 输入值后校验 并计算
function valueValid(item: any) {
  // 技术要求>实际圆度 并且 最小壁厚要求>弯管拉伸面 两个条件同时满足为合格，否则不合格
  if (item.maxOuterDiameter * 1 && item.minOuterDiameter * 1) {
    // 实际圆度
    item.actualRoundness = Number(2 * (item.maxOuterDiameter - item.minOuterDiameter) / (item.maxOuterDiameter + item.minOuterDiameter) * 100).toFixed(2);
    if (item.minWallThickness * 1) {
      console.log('=>', item.ecMinWallThickness, item.bendingRadius, item.specNumber, item.corrosionAllowance);
      item.minWtReq = item.ecMinWallThickness * (1 - (1 / (4 * item.bendingRadius / item.specNumber + 2))) + item.corrosionAllowance;
      item.minWtReq = Number(item.minWtReq).toFixed(2);// 最小壁厚要求
      if (item.minWtReq > item.minWallThickness && item.technicalReq > item.actualRoundness) {
        item.qualified = 0;
      } else {
        item.qualified = 1;
      }
    }
  }
}
// 日期选择
function DateRangeChange(range: Array<string>) {
  formData.plantime = range;
  loadData();
}
// 规格直径截取
function matchNumbersInParentheses(str:string) {
    const regex = /φ(.*)×/g;
    const match = str.match(regex);
    if (match && match[0]) {
        return Number(match[0].substring(1,match[0].length-1).trim()); // 去除数字前后可能的空格
    }
    return 1;
}
// 点击卡片
function goTask(row: any) {
  if (formData.momstatus === "1") {
    router.push({ name: 'wanguantestDetail', state: { params: JSON.stringify(row), } })
  }
}
</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}

.select-mask {
  width: 70%;
}
</style>