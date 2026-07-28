<template>
  <div class="body-bg fx-col" id="wanguan103">
    <!-- 头部搜索 -->
    <main class="fx-col" style="height: 140%;">

      <el-descriptions :column="2" border size="small" style="padding: 5px 10px;">
        <el-descriptions-item label="工号:">{{ headData.jobNumber }}</el-descriptions-item>
        <el-descriptions-item label="部件图号:">{{ headData.partsDrawingNumber }}</el-descriptions-item>
        <el-descriptions-item label="质检点位:">{{ headData.qcPoints }}</el-descriptions-item>
        <el-descriptions-item label="检验标准:">{{ headData.inspectionName }}</el-descriptions-item>
        <el-descriptions-item label="弯头总数:">{{ headData.elbowTotal }}</el-descriptions-item>
        <el-descriptions-item label="已检弯头数:">{{ headData.detectedTotal }}</el-descriptions-item>
        <el-descriptions-item label-class-name="wd-70" label="制造标准:" :span="2">{{ headData.facStandards
          }}</el-descriptions-item>
        <el-descriptions-item label-class-name="wd-80" label="关联工序:" :span="2">{{ headData.process
          }}</el-descriptions-item>
      </el-descriptions>

      <van-row align="center">
        <van-col span="24"><van-divider content-position="center"
            :style="{ color: '#1989fa', borderColor: '#1989fa', padding: '0 16px' }">弯头信息</van-divider></van-col>
      </van-row>

      <FormCard :Data="listData" :field-conf="fieldConf" :column="2" style="padding-bottom: 100px;" :show-mask="maskShow"
        :show-close="(row: any) => Number(row.manualGenerate)" @close-card="RemoveCard" :card-class-name="CardClass"
        @val-change="valueValid" @load-more="loadPlmName">
        <template #result_slot="{ row }">
          <van-radio-group v-model="row.qualified" direction="horizontal" style="position: relative">
            <van-radio :name="0">合格</van-radio>
            <van-radio :name="1">不合格</van-radio>
            <div style="position: absolute;top: 0;left: 0;width: 100%;color: transparent;">1</div>
          </van-radio-group>
        </template>
        <template #act_slot="{ row }">
          <el-button type="primary" @click="copyRow(row)">复制</el-button>
        </template>
        <template #min_slot="{ row }">
          <van-field v-model.number="row.minWallThickness" label="" @blur="valueValid(row)" v-if="row.plmName === '常规管'"
            label-width="auto" clearable class="card-input normal" type="number" />
          <span v-else >{{ row.minWallThickness }}</span>
        </template>
      </FormCard>

      <div class="bottom_btn" v-show="listData.length !== 0 && pageType === 0">
        <van-button type="primary" @click="submitForm">
          保 存
        </van-button>
        <!-- 抽检完成 -->
        <van-button type="success" @click="overSubmit">
          提 交
        </van-button>
      </div>
      <van-back-top bottom="1rem" />
    </main>

  </div>
</template>

<script setup lang="ts">
import { ref, onActivated, onMounted } from "vue";
import FormCard from "@/components/FormCard.vue";
import { $delete, $post, $put } from '@/utils/request'
import { reactive } from "vue";
import { ElMessage, ElMessageBox, ElNotification } from "element-plus";
import { useRouter } from "vue-router";
import { deepClone, parseTime } from "@/utils/tool";
import { filterParmsFormat } from "@/utils/tool";
const router = useRouter();

/* ✨ 默认执行函数 */
onActivated(() => { });

// =========== 1.头部搜索 ===========

const headData = reactive({
  id: "", // 主键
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
  detectedTotal: "",//已检弯头数
  elbowTotal: "",//弯头总数
  compNo: "",//零件图号筛选
  qualified:"9", // 是否已检
})
// 零件图号
const maskShow = ref(true);// 显示遮罩
const pageType = ref(0); // 页面类型 0:编辑 1:查看
// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([]);
// 卡片字段
const fieldConf = [{
  label: '材质:',
  prop: 'mrl',
  span: 13,
}, {
  label: '规格:',
  prop: 'spec',
  span: 11,
}, {
  label: '弯曲半径(R):',
  prop: 'bendingRadius'
}, {
  label: '直管计算厚度:', //最小壁厚要求
  prop: 'minWtReq',
}, {
  label: '弯头外侧最小需要厚度:',
  prop: 'minElbowThickness',
  span: 24,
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
  slot: "min_slot",
}, {
  label: '技术要求(%):',
  prop: 'technicalReq',
  type: "number",
  format: (val: number) => val * 100
}, {
  label: '实际圆度(%):',
  prop: 'actualRoundness',
}, {
  label: '零件图号:',
  prop: 'componentDrawingNumber',
}, {
  label: '类型:',
  prop: 'plmName',
}, {
  label: '检查结果:',
  prop: 'qualified',
  span: 16,
  slot: "result_slot"
  // 技术要求>实际圆度 并且 弯管拉伸面最小壁厚 > 最小壁厚要求 两个条件同时满足为合格，否则不合格
}, {
  label: '操作:',
  span: 8,
  prop: 'qualified',
  slot: "act_slot"
},]

/* ✨ 函数 */
// 查询
function loadData() {
  maskShow.value = pageType.value === 1;
  $post("/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/eblowSampling/query", {
    elbowSamplingBaseId: headData.id,
    componentDrawingNumber: "",
    qualified: "",
  }).then((res) => {
    if (res && res.length > 0) {
      const code = headData.headCode;
      const compno = res[0].componentDrawingNumber;
      Object.assign(headData, res[0]); // 暂取第一个
      headData.headCode = code;
      headData.process = "" + headData.processSerialNumber;
      headData.process += " / " + headData.processNo;
      headData.process += " / " + headData.processName;

      listData.value = res[0]["elbowSamplingDetail"];
      // listData.value = res.reduce((arr: any[], item: any) => {
      //   arr = Array.prototype.concat(arr, item.elbowSamplingDetail);
      //   return arr;
      // },[]);

      listData.value.forEach((item: any,index:number) => {
        item.typeInTime = parseTime(new Date());
        item.componentDrawingNumber = compno;
        item.plmName = "查询中...";
        item.qualified = item.qualified * 1;
        item.id = item.elbowSamplingDetailId;
        item.mrl = item.elbowSamplingBase["mrl"];
        item.spec = item.elbowSamplingBase["spec"];
        item.bendingRadius = item.elbowSamplingBase["bendingRadius"].replace("R", "");
        item.baseElbowTotal = item.elbowSamplingBase["baseElbowTotal"];
        item.baseDetectedTotal = item.elbowSamplingBase["baseDetectedTotal"];
        item._technicalReq = (item.bendingRadius * 1 / matchNumbersInParentheses(item.spec)).toFixed(2);
        item.minElbowThickness = 0;
        switch (true) {
          case item._technicalReq <= 1.4:
            item.technicalReq = 14;
            break;
          case 1.4 < item._technicalReq && item._technicalReq < 2.5:
            item.technicalReq = 12;
            break;
          case 2.5 <= item._technicalReq && item._technicalReq < 4:
            item.technicalReq = 10;
            break;
          case 4 <= item._technicalReq:
            item.technicalReq = 8;
            break;
          default:
            break;
        }

        if (item.maxOuterDiameter * 1 && item.minOuterDiameter * 1) {
          item.actualRoundness = Number(2 * (item.maxOuterDiameter - item.minOuterDiameter) / (item.maxOuterDiameter + item.minOuterDiameter) * 100).toFixed(2);
        }
        if (item.elbowWtConfig) {
          item.corrosionAllowance = item.elbowWtConfig["corrosionAllowance"] * 1;//腐蚀余量 A1
          item.ecMinWallThickness = item.elbowWtConfig["ecMinWallThickness"] * 1;// 最小外经 D0
          item.minWtReq = item.ecMinWallThickness;
          item.specNumber = matchNumbersInParentheses(item.elbowWtConfig["spec"]); // C1

          item.minElbowThickness = item.minWtReq * (1 - (1 / (4 * item.bendingRadius / item.specNumber + 2))) + item.corrosionAllowance;
          item.minElbowThickness = Number(item.minElbowThickness).toFixed(2);// 弯头外侧最小需要厚度
        } else {
          console.error("配置项不存在")
        }


      });

      loadPlmName(0, 10);
    } else {
      listData.value = [];
    }
  })
}

function loadPlmName(star: number, end: number) {
  listData.value.slice(star, end).forEach((item: any, index: number) => {
    const query = filterParmsFormat([
      { compare: 6, filed: "CompName", value: '内螺纹管' },
      { compare: 0, filed: "mrl", value: item.mrl },
      { compare: 6, filed: "Ssbjdh", value: headData.partsDrawingNumber },
    ],{pageNumber:1,pageSize:1})
    $post("/api/dgmompt/dgmomgl/v1.0/dgfgmcomponentz_frm/extension/filter",query,{},{headers:{Repeat:false}},false).then((res) => {
      item.plmName = "常规管";
      if (res && res.returnValue.result.length > 0) {
        item.plmName = "内螺纹管";
      }
    })
  })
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
      ElMessage.success("提交成功");
      loadData();
    })
  }
}
// 抽检完成
function overSubmit() {
  if (headData.detectedTotal == '0') {
    ElMessageBox.confirm('已检数为0,是否确认抽检完成？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      $put(`/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/elbowSamplingBase/completeElbowSampling/${headData.id}`, {}).then((res) => {
        router.go(-1)
      })      
     }).catch(() => { })
  } else {
    $put(`/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/elbowSamplingBase/completeElbowSampling/${headData.id}`, {}).then((res) => {
      router.go(-1)
    })      
  }

}
// 复制
function copyRow(row: any) {
  listData.value.unshift(deepClone(row));
  listData.value[0]['elbowSamplingDetailId'] = '';
  listData.value[0]['id'] = '';
  listData.value[0]['manualGenerate'] = '1';
  ElNotification.success("数据已添加到首行");
}
// 删除
function RemoveCard(row: any) {
  ElMessageBox.confirm('是否确认删除？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    if (row.id === "") {
      row.delete = false;
    } else {
      $delete(`/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/elbowSamplingDetail/${row.id}`).then((res) => {
        row.delete = false;
      })
    }
  }).catch(() => { })
}
/* ✨ 事件 */

// 输入值后校验
function valueValid(item: any) {
  // 技术要求>实际圆度 并且 最小壁厚要求 < 弯管拉伸面 两个条件同时满足为合格，否则不合格
  if (item.maxOuterDiameter * 1 && item.minOuterDiameter * 1) {
    // 实际圆度
    item.actualRoundness = Number(2 * (item.maxOuterDiameter - item.minOuterDiameter) / (item.maxOuterDiameter + item.minOuterDiameter) * 100).toFixed(2);
    if (item.plmName === "内螺纹管") {
      item.qualified = item.technicalReq > item.actualRoundness ? 0 : 1;
    } else if (item.minWallThickness * 1) {
      // item.minWtReq = item.ecMinWallThickness * (1 - (1 / (4 * item.bendingRadius / item.specNumber + 2))) + item.corrosionAllowance;
      // item.minWtReq = Number(item.minWtReq).toFixed(2);// 最小壁厚要求
      // 最小壁厚要求*(1 - 1/(4*item.bendingRadius/item.specNumber+2))
      if (item.minWtReq < item.minWallThickness && item.technicalReq > item.actualRoundness) {
        item.qualified = 0;
      } else {
        item.qualified = 1;
      }
    }
  }
}
// 卡片隐藏样式
function CardClass(row: any) {
  return row.delete === false ? 'close-anima' : ''
}

// 规格直径截取
function matchNumbersInParentheses(str: string) {
  const regex = /φ(.*)×/g;
  const match = str.match(regex);
  if (match && match[0]) {
    return Number(match[0].substring(1, match[0].length - 1).trim()); // 去除数字前后可能的空格
  }
  return 1;
}
// 周期
onMounted(() => {
  if (history.state.params) {
    const routeQuery = JSON.parse(history.state.params);
    Object.assign(headData, routeQuery);
    pageType.value = history.state.type === 'edit' ? 0 : 1;
    loadData();
  } else {
    throw new Error('非法跳转！')
  }
})
</script>

<style lang="scss" scoped>
#wanguan103 {
  .el-tab-pane {
    overflow: auto;
    position: relative;
  }
  .list-box{
    height: 100vh;
  }
  .qrhead {
    background-color: rgb(255 255 255 / 80%);
    box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
  }

  .bottom_btn {
    width: 100%;
    position: fixed;
    bottom: 0;

    .van-button {
      width: 50%;
    }

    .van-button--primary {
      border-start-start-radius: 20px;
      border-bottom-left-radius: 20px;
    }

    .van-button--success {
      border-end-end-radius: 20px;
      border-start-end-radius: 20px;
    }
  }

  .wd-70 {
    width: 70px;
  }

  .wd-80 {
    width: 80px;
  }
}
</style>