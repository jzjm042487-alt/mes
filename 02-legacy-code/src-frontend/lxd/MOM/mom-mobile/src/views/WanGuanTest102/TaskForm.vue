<template>
  <div class="body-bg fx-col" id="wanguan103">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: auto;">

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

      <van-sticky :offset-top="0">
        <van-row align="center" style="background-color: #eff2f5ef;padding-right: 0.02rem;">
          <van-col span="12"><van-divider content-position="center"
              :style="{ color: '#1989fa', borderColor: '#1989fa', paddingRight: '0.16rem' }">弯头信息</van-divider></van-col>
          <van-col span="12" style="background-color: #FFF;padding: 0 0.02rem;">
            <DateRange :range="false" title="检查日期修改" :value="headData.typeInTime" @submit="setTime"></DateRange>
          </van-col>
        </van-row>
        <van-row align="center" class="qrhead">
            <van-col span="12">
              <el-select v-model="headData.qualified" placeholder="状态"  @change="loadData">
                <el-option  label="待检弯头" value="9" v-if="pageType === 0"/>
                <el-option  label="已检合格" value="0"/>
                <el-option  label="已检不合格" value="1"/>
              </el-select>
            </van-col>
            <van-col span="12">
              <DialogPicker :list-data="compOpt" title="零件图号选择" :filter="true" v-model="headData.compNo"
               @submit="loadData" ></DialogPicker>
            </van-col>
          </van-row>
      </van-sticky>

      <div style="max-height: 100vh;overflow: auto;" class="fx">
        <FormCard :Data="listData" :field-conf="fieldConf" :column="2" style="padding-bottom: 100px;"
          :show-close="(row: any) => Number(row.manualGenerate)" @close-card="RemoveCard" :card-class-name="CardClass"
          @val-change="valueValid" v-on:click-card="clickCard">
          <template #result_slot="{ row }">
            <van-radio-group v-model="row.qualified" direction="horizontal" style="position: relative">
              <van-radio :name="0">合格</van-radio>
              <van-radio :name="1">不合格</van-radio>
              <div style="position: absolute;top: 0;left: 0;width: 100%;color: transparent;">1</div>
            </van-radio-group>
          </template>
          <template #act_slot="{ row }">
            <el-button type="primary" @click="copyRow(row)" :disabled="maskShow">复制</el-button>
          </template>
        </FormCard>
      </div>

      <div class="bottom_btn" v-show="editAble">
        <van-button type="primary" @click="submitForm">
          提 交
        </van-button>
        <van-button type="success" @click="overSubmit">
          抽检完成
        </van-button>
      </div>
      <div class="bottom_btn" v-show="!editAble"> 
        <van-button type="primary" @click="submitForm" class="van-editBtn">
          修改选中项
        </van-button>
      </div>
      <van-back-top bottom="1rem" />
    </main>

  <!-- 弹窗等 -->
  <el-drawer v-model="drawerShow" direction="btt" class="drawer-header" size="45%">

    <van-picker-group title="时间选择" :tabs="['日期', '时间']" @confirm="drawerConfirm" @cancel="drawerClose"
      cancel-button-text="取消">
      <van-date-picker v-model="formData.date" :min-date="new Date('2024-01-01')" :formatter="formatter" />
      <van-time-picker v-model="formData.time"  :formatter="formatter" :columns-type="['hour', 'minute', 'second']"/>
    </van-picker-group>

  </el-drawer>

  </div>
</template>

<script setup lang="ts">
import { ref, onActivated, onMounted, computed } from "vue";
import FormCard from "@/components/FormCard.vue";
import { $delete, $post, $put } from '@/utils/request'
import { reactive } from "vue";
import { ElMessage, ElMessageBox, ElNotification } from "element-plus";
import { useRouter } from "vue-router";
import { deepClone, parseTime } from "@/utils/tool";
import DialogPicker from "@/components/DialogPicker.vue";
import DateRange from "@/components/DateRange.vue";
const router = useRouter();

/* ✨ 默认执行函数 */
onActivated(() => { });

// =========== 1.头部搜索 ===========

const headData = reactive({
  id: "", // 主键
  jobNumber: "", // 工号
  partsDrawingNumber: "",//部件图号
  componentDrawingNumber: "",//零件图号
  typeInTime:"",//日期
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

const editAble = computed(() => { 
  return listData.value.length !== 0 && pageType.value === 0 && headData.qualified === "9"
})
// 时间选择
const drawerShow = ref(false);
const selectRow = ref<{typeInTime:string}>({typeInTime:""});
const formData = reactive({
  date: [],
  time: [],
});
//弹窗清空
const drawerClose = function () {
  drawerShow.value = false;
}

// 弹窗确认
const drawerConfirm = function () {
  selectRow.value.typeInTime = formData.date.join('-') + ' ' + formData.time.join(':');
  drawerShow.value = false;
}

// 零件图号
const compOpt = ref<any[]>([]);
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
  // slot: "min_slot",
  type: "number",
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
  span: 24,
}, {
  label: '检查时间:',
  prop: 'typeInTime',
  type:"text",
  read:true,
  span: 24,
}, {
  label: '检查结果:',
  prop: 'qualified',
  span: 16,
  slot: "result_slot"
  // 技术要求>实际圆度 并且 最小壁厚要求>弯管拉伸面 两个条件同时满足为合格，否则不合格
}, {
  label: '操作:',
  span: 8,
  prop: 'qualified',
  slot: "act_slot"
  // 技术要求>实际圆度 并且 最小壁厚要求>弯管拉伸面 两个条件同时满足为合格，否则不合格
},]


/* ✨ 函数 */
// 查询
function loadData() {
  maskShow.value = pageType.value === 1 || headData.qualified !== "9";
  $post("/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/eblowSampling/query", {
    elbowSamplingBaseId: headData.id,
    componentDrawingNumber: headData.compNo,
    qualified: headData.qualified,
    typeInTimeBegin:  headData.typeInTime,
    typeInTimeEnd:  headData.typeInTime,
  }).then((res) => {
    if (res && res.length > 0) {
      const code = headData.headCode;
      Object.assign(headData, res[0]); // 暂取第一个
      headData.headCode = code;
      headData.process = "" + headData.processSerialNumber;
      headData.process += " / " + headData.processNo;
      headData.process += " / " + headData.processName;

      let arr = res.splice(0,100);
      listData.value = arr.reduce((acc: any[], curr: any) => {
        curr.elbowSamplingDetail.forEach((v: any) => { v.componentDrawingNumber = curr.componentDrawingNumber; })
        return acc.concat(curr.elbowSamplingDetail);
      }, []);

      listData.value.forEach((item: any) => {
        headData.qualified == "9" ? ( item.typeInTime = parseTime(new Date()) ) : (item.typeInTime = parseTime(item.typeInTime));
        item.qualified = item.qualified * 1;
        item.id = item.elbowSamplingDetailId;
        item.mrl = item.elbowSamplingBase["mrl"];
        item.spec = item.elbowSamplingBase["spec"];
        item.bendingRadius = item.elbowSamplingBase["bendingRadius"].replace("R", "");
        item.baseElbowTotal = item.elbowSamplingBase["baseElbowTotal"];
        item.baseDetectedTotal = item.elbowSamplingBase["baseDetectedTotal"];
        item._technicalReq = (item.bendingRadius * 1 / matchNumbersInParentheses(item.spec)).toFixed(2);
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
          item.specNumber = matchNumbersInParentheses(item.elbowWtConfig["spec"]); // C1
        } else {
          console.error("配置项不存在")
        }

      });
    } else {
      listData.value = [];
    }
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
    if (headData.qualified === "9" ) {
      return (item.maxOuterDiameter && item.minOuterDiameter && item.qualified !== 9 && item.delete !== false)
    }
    return item.check
  })
  if (query.length === 0 && !msg) {
    msg += "至少填写完(选中)一条检验项！";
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
  $put(`/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/elbowSamplingBase/completeElbowSampling/${headData.id}`, {}).then((res) => {
    router.go(-1)
  })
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
// 零件下拉选项
function getCompOpt() {
  $post("/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/eblowSampling/componentDrawingNumber", {
    "elbowSamplingBaseId": headData.id,
    "jobNumber": headData.jobNumber,
    "partsDrawingNumber": headData.partsDrawingNumber,
  },false).then((res) => {
    compOpt.value = res.map((item: any) => {
      return { label: item.componentDrawingNumber, value: item.componentDrawingNumber } as any; // 类型转换
    });
  })
}
/* ✨ 事件 */

// 输入值后校验
function valueValid(item: any) {
  // 技术要求>实际圆度 并且 最小壁厚要求>弯管拉伸面 两个条件同时满足为合格，否则不合格
  if (item.maxOuterDiameter * 1 && item.minOuterDiameter * 1) {
    // 实际圆度
    item.actualRoundness = Number(2 * (item.maxOuterDiameter - item.minOuterDiameter) / (item.maxOuterDiameter + item.minOuterDiameter) * 100).toFixed(2);
    if (item.minWallThickness * 1) {
      item.minWtReq = item.ecMinWallThickness * (1 - (1 / (4 * item.bendingRadius / item.specNumber + 2))) + item.corrosionAllowance;
      item.minWtReq = Number(item.minWtReq).toFixed(2);// 最小壁厚要求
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
  if (row.delete === false) {
      return "close-anima"
  }
  return row.check ? 'warning' : ''
}
// 选择日期
function setTime(val: any[]) {
  headData.typeInTime = val[0];
  // loadData();
  let flag = false;//是否有修改
  // 对check状态为true的修改检查时间typeInTime
  listData.value.forEach((item: any) => {
    if (item.check) {
      item.typeInTime = val[0];
      flag = true;
    }
  })
  if (flag) {
    ElMessage.success("修改成功");
  } else {
    ElMessage.warning("没有选中项需要修改");
  }
}
//时间选择
function clickCard(row:any,i?:number,prop?:string){
  row.check = typeof i === 'number'? true : !row.check;
  if (prop==="typeInTime") {
    drawerShow.value = true;
    selectRow.value = row;
  }
}
// 日期选择器格式化
const formatter = (type: string, option: any) => {
  if (type === 'year') {
    option.text += '年';
  }
  if (type === 'month') {
    option.text += '月';  
  }
  if (type === 'day') {
    option.text += '日';
  }
  if (type === 'hour') {
    option.text += '时';
  }
  if (type === 'minute') {
    option.text += '分';
  }
  if (type === 'second') {
    option.text += '秒';
  }
  return option;
};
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
    headData.qualified = history.state.type === 'edit' ? "9" : "0";
    getCompOpt();
    loadData();
  } else {
    throw new Error('非法跳转！')
  }
})
</script>

<style lang="scss">
#wanguan103 {
  .el-tab-pane {
    overflow: auto;
    position: relative;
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
    .van-editBtn{
      width: 100%;
      border-radius: 20px;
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