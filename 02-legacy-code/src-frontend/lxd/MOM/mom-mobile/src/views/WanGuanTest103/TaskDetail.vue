<template>
  <div class="body-bg fx-col">
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <el-divider><b>基础信息</b></el-divider>

          <el-descriptions :column="2" border size="small" style="padding: 5px 10px;">
            <el-descriptions-item label="工号:">{{ headData.jobNumber }}</el-descriptions-item>
            <el-descriptions-item label="部件图号:">{{ headData.partsDrawingNumber }}</el-descriptions-item>
            <el-descriptions-item label="零件图号:">{{ headData.componentDrawingNumber }}</el-descriptions-item>
            <el-descriptions-item label="制造标准:">{{ headData.facStandards }}</el-descriptions-item>
            <el-descriptions-item label="质检点位:">{{ headData.qcPoints }}</el-descriptions-item>
            <el-descriptions-item label="检验标准:">{{ headData.inspectionName }}</el-descriptions-item>
            <el-descriptions-item label="关联工序:">{{ headData.processName }}</el-descriptions-item>
          </el-descriptions>

          <el-divider><b style="color: #1989fa;">弯头信息</b></el-divider>

          <div class="fx-c-c" style="height: fit-content;">
            <FormCard :Data="listData" :field-conf="fieldConf" :column="2" style="padding-bottom: 100px;">
              <template #result_slot="{ row }">
                <van-radio-group v-model="row.qualified" direction="horizontal">
                  <van-radio :name="1">合格</van-radio>
                  <van-radio :name="2">不合格</van-radio>
                </van-radio-group>
              </template>
            </FormCard>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from "vue";
import FormCard from "@/components/FormCard.vue";
import { reactive } from "vue";

/* ✨ 默认执行函数 */

// =========== 1.头部搜索 ===========

const headData = reactive({
  jobNumber: "", // 工号
  partsDrawingNumber: "",//部件图号
  componentDrawingNumber: "",//零件图号
  facStandards: "",//制造标准
  qcPoints: "",//质检点位
  inspectionName: "",//检验标准
  processName: "",//工序名称
  headCode: "",//头码
  tailCode: "",//尾码
  xbkId: "",//线边库ID 多个都好隔开
})


// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([]);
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
  label: '直管计算厚度:', //最小壁厚要求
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
  label: '技术要求(%):',
  prop: 'technicalReq',
}, {
  label: '实际圆度(%):',
  prop: 'actualRoundness',
}, {
  label: '弯管拉伸面最小壁厚:',
  prop: 'minWallThickness',
  span: 24,
  type: "number",
}, {
  label: '检查结果:',
  prop: 'qualified',
  span: 24,
  slot: "result_slot"
  // 技术要求>实际圆度 并且 最小壁厚要求>弯管拉伸面 两个条件同时满足为合格，否则不合格
},]

/* ✨ 函数 */


// 周期
onMounted(() => {
  if (history.state.params) {
    const routeQuery = JSON.parse(history.state.params);
    Object.assign(headData, routeQuery);
    if (!routeQuery["elbowSamplingDetail"]) { return; }
    listData.value = routeQuery["elbowSamplingDetail"];
    console.log('=>', routeQuery);
    listData.value.forEach((item: any) => {
      item.mrl = item.elbowSamplingBase["mrl"];
      item.spec = item.elbowSamplingBase["spec"];
      item.bendingRadius = item.elbowSamplingBase["bendingRadius"].substring(1);
      item.baseElbowTotal = item.elbowSamplingBase["baseElbowTotal"];
      item.baseDetectedTotal = item.elbowSamplingBase["baseDetectedTotal"];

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
  } else {
    throw new Error('非法跳转！')
  }
})
</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}

.select-mask {
  width: 70%;
}
</style>