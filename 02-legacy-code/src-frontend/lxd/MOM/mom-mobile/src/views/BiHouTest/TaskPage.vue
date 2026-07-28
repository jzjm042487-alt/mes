<template>
  <div class="mobileForm fx-col">
    <!-- 主体列表 -->
    <el-divider>
      <b>基础信息</b>
    </el-divider>
    <el-descriptions class="form-card" border :column="2">
      <el-descriptions-item label="工号:">{{ formData.momjobnumber }}</el-descriptions-item>
      <el-descriptions-item label="部件图号:">{{ formData.mompartsdrawingnumber }}</el-descriptions-item>
      <el-descriptions-item label="零件图号:" span="2">{{ formData.momcomponentdrawingno }}</el-descriptions-item>
      <el-descriptions-item label="验收标准:" span="2">{{ formData.facstandardname }}</el-descriptions-item>
      <el-descriptions-item label="检查日期:" span="1" v-show="!activeTab">
        <DateSelect @submit="DateRangeChange" :value="formData.checkdate" :default-to-day="true" :range="false">
        </DateSelect>
      </el-descriptions-item>
    </el-descriptions>
    <van-form @failed="onFailed" @submit="submitForm" style="height: 100%;position: relative;">

      <van-field v-model="formData.testinginstrumcode" label="仪器" is-link readonly name="testinginstrumcode"
        placeholder="点击选择仪器" @click="selectDevice" required :rules="[{ required: true, message: '仪器不能为空' }]" />
      <van-field v-model="formData.validityperiod2" label="超期时间" readonly name="validityperiod2" placeholder="超期时间" />
      <!-- 分割线 -->
      <van-row :gutter="10" align="center" style="background-color: #eff2f5ef;">
        <van-col :span="activeTab ? 18 : 12"><van-divider content-position="center"
            :style="{ color: '#1989fa', borderColor: '#1989fa', padding: '0 16px' }">检查信息</van-divider></van-col>
        <van-button @click="showAdd" icon="plus" type="primary" size="small" v-show="!activeTab">材质规格</van-button>
        <van-col span="6" class="fx-c-c" style="display: flex;">
          <van-button @click="showLog" icon="notes-o" type="primary" size="small">检测记录</van-button>
        </van-col>
      </van-row>

      <!-- 主列表 -->
      <FormCard :Data="listData" :field-conf="fieldConf" :column="2" :show-close="!activeTab" :card-class-name="showCard"
        @val-change="valChange" :show-all="true">
        <template #result_slot="{ row }">
          <div class="switch-wrap">
            <el-switch v-model="row.checkresult" active-text="合格" inactive-text="不合格" :active-value="0"
              :inactive-value="1" inline-prompt></el-switch>
            <div class="switch-mask"></div>
          </div>
        </template>
        <template #index_slot="{ row }">
          <span class="eg">{{ row.index }}</span>
        </template>
        <template #act_slot="{ row, index }">
          <el-button type="primary" @click="copyRow(row, index)" v-show="!activeTab">复 制</el-button>
        </template>
      </FormCard>

      <div class="btn-wrap">
        <van-button round block type="primary" native-type="submit">
          {{ !activeTab ? "提交" : "保存" }}
        </van-button>
      </div>
    </van-form>
    <el-drawer v-model="showPicker" direction="btt" size="60%" class="drawer-header">
      <!-- 工号 -->
      <van-picker :columns="deviceOpt" @confirm="onConfirm" @cancel="onCancel"
        :columns-field-names="{ text: 'testinginstrumcode', value: 'testinginstrumcode' }">
        <template #title>
          <el-input v-model="search" style="width: 200px;" placeholder="关键字筛选"></el-input>
        </template>
      </van-picker>
    </el-drawer>
    <van-back-top bottom="0.5rem" />
    <AddMaterial ref="ADD" @submit="Add"></AddMaterial>
    <TestLog ref="LOG" :active-tab="activeTab"></TestLog>
  </div>
</template>

<script setup lang="ts">
import { $post } from "@/utils/request";
import { ElLoadingService, ElMessage, ElNotification } from "element-plus";
import { ref, reactive, onMounted, computed } from "vue";
import FormCard from "@/components/FormCard.vue";
import AddMaterial from "./component/AddMaterial.vue";
import DateSelect from "@/components/DateRange.vue";
import TestLog from "./component/TestLog.vue";
import router from "@/router";
import { deepClone } from "@/utils/tool";

interface Picker {
  selectedIndexes: number[],
  selectedOptions: any[],
  selectedValues: string[],
}
const ADD = ref();
const LOG = ref();
/* ✨ 变量 */

let activeTab = ref<number>(0);
// 基础信息
const formData = reactive<{ [x: string]: any }>({
  id: "",//在制品id
  momjobnumber: "", //工号
  mompartsdrawingnumber: "", //部件图号
  momcomponentdrawingno: "", //部件名称
  momdocumenttime: "", //验收标准
  testinginstrumid: "", // 仪器id
  testinginstrumcode: "", // 仪器
  validityperiod2: "", //仪器超期时间
  checkdate: "", // 检查日期
})
let listData = ref<any[]>([])
// 卡片字段
let fieldConf = [{
  label: "材质:",
  prop: "material",
  span: 13,
}, {
  label: "规格:",
  prop: "specification",
  span: 11,
}, {
  label: "数据1:",
  prop: "data1",
  type: "number",
}, {
  label: "数据2:",
  prop: "data2",
  type: "number",
}, {
  label: "技术要求:",
  prop: "requirement",
}, {
  label: "检测结果:",
  prop: "checkresult",
  slot: "result_slot"
}, {
  label: "抽检根数:",
  prop: "momcjgs",
}, {
  label: "抽检比例:",
  prop: "momcjbl",
  format: (val: any) => val + "%"
}, {
  label: "已检根数:",
  prop: "yjnumber",
}, {
  label: "已检比例:",
  prop: "yjbl",
  format: (val: any) => val + "%"
}, {
  label: '材质规格序号:',
  prop: 'index',
  slot: "index_slot"
}, {
  label: '',
  prop: 'material',
  slot: "act_slot"
},]

/* ✨ 弹窗选择器 */
// 选择器
const showPicker = ref(false);

// 仪器
let search = ref('');
let deviceData = ref<any[]>([]);
let deviceOpt = computed(() => {
  if (search.value === '') {
    return deviceData.value
  }
  return deviceData.value.filter((item: any) => {
    return item.testinginstrumcode.indexOf(search.value) !== -1
  })
})


// 下拉选择事件
function selectDevice() {
  showPicker.value = true;
  let Serve = ElLoadingService({ text: "加载中，请稍候..." });
  Promise.all([
    $post('/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findYQlist', {}, false).then((res) => {
      deviceData.value = res.data;
    }),
  ]).then((res) => {
    Serve.close();
  })
}
const DateRangeChange = (range: Array<string>) => {
  formData.checkdate = range[0];
}
const onConfirm = (e: Picker) => {
  formData.testinginstrumid = e.selectedOptions[0]["id"];
  formData.testinginstrumcode = e.selectedOptions[0]["testinginstrumcode"];
  formData.validityperiod2 = e.selectedOptions[0]["validityperiod2"];
  showPicker.value = false;
};
const onCancel = (e: Picker) => {
  showPicker.value = false;
  search.value = '';
};
const showCard = function (row: any) {
  if (Object.prototype.hasOwnProperty.call(row, 'check') && row.check === false) {
    return 'close-anima';
  }
  return ''
}
// 输入值改变
function valChange(row: any) {
  if (row.data1 < row.min || row.data1 > row.max || row.data2 < row.min || row.data2 > row.max) {
    row.checkresult = 1;
  } else {
    row.checkresult = 0;
  }
}
/* ✨ 函数 */
// 新增
function showAdd() {
  ADD.value.initData(listData.value, formData);
}
// 记录
function showLog() {
  LOG.value.initData(formData);
}
// 复制
function copyRow(row: any, i: number) {
  listData.value.splice(i, 0, deepClone(row));
  ElNotification.success("数据已添加到下一行");
}
// 确认新增
function Add(arr: any[], copyNum: number) {
  const CloneArr: any[] = [];

  listData.value = arr;
  listData.value.forEach((item: any, index: number) => {
    item.index = index + 1;
    item.data1 = "";
    item.data2 = "";
    item.checkresult = 0;
    item.requirement = '';
    const match = item.specification.match(/×(.*)$/);
    if (match && match[0]) {
      const num = Number(match[0].replace('×', ''));
      if (isNaN(num)) {
        console.warn("规格格式错误");
        return;
      }
      item.min = num - Number((num * item.negativeDeviation / 100).toFixed(2));
      item.max = num + Number((num * item.positiveDeviation / 100).toFixed(2));
      item.jsyqsx = item.max;
      item.jsyqxx = item.min;
      console.log(num, item.positiveDeviation);
      item.requirement = item.min + " / " + item.max;
    }
    for (let i = 0; i < copyNum; i++) {
      CloneArr.push(deepClone(item));
    }
  });
  listData.value = CloneArr;
}
// 提交
function submitForm() {
  const arr = listData.value.filter(item => item.check);//过滤被叉掉的数据
  if (arr.length === 0) {
    ElMessage.warning('尚未添加数据！');
    return;
  }
  let msg = '';
  let flag = arr.some((item, index) => {
    item.yqid = formData.testinginstrumid;
    item.zzpid = formData.id;
    item.checkdate = formData.checkdate;

    if (item.data1 === "" || item.data2 === "") {
      msg = `第${index + 1}行数据未填写！`
      return true;
    }
  })
  if (flag) {
    ElMessage.warning(msg);
  } else {
    const API = activeTab.value ? "/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/updateWallThicknessResult" : "/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/saveWallThicknessResult";
    $post(API, arr).then((res) => {
      ElNotification.success({
        title: "提示",
        message: res.msg,
      });
      router.go(-1);
    })
  }
}
// 初始化
function initData() {
  if (activeTab.value) {
    if (formData.momby19) {
      formData.checkdate = formData.momby19;
    }
    $post("/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findWallThicknessResult", { id: formData.id }).then((res) => {
      listData.value = res.data;
      listData.value.forEach((v: any, i: number) => {
        v.hfbm = v.hfbm || '';
        if (v.jsyqsx && v.jsyqxx) {
          v.requirement = v.jsyqxx + " / " + v.jsyqsx;
          v.min = Number(v.jsyqxx);
          v.max = Number(v.jsyqsx);
          v.check = true;
        }
        v.checkresult = Number(v.checkresult);
        if (i === 0) {
          formData.testinginstrumid = v.yqid; // 仪器id
          formData.testinginstrumcode = v.testinginstrumcode; // 仪器
          formData.validityperiod2 = v.validityperiod2; //仪器超期时间
        }
      });
      // 匹配检测比列
      $post(`/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findPfbInfo`, {
        "momjobnumber": formData.momjobnumber,
        "mompartsdrawingnumber": formData.mompartsdrawingnumber,
      }).then((res) => {
        const materialMap = new Map();
        if (res.data) {
          res.data.forEach((item: any) => {
            materialMap.set(item.mommaterial + item.momspecification, {
              momcjgs: item.momcjgs,
              momcjbl: item.momcjbl,
              yjnumber: item.yjnumber,
              yjbl: item.yjbl,
            });
          })
        }
        const defaultVal = {
          momcjgs: 0,
          momcjbl: 0,
          yjnumber: 0,
          yjbl: 0,
        }
        listData.value.forEach(item => {
          const key = item.material + item.specification;
          if (materialMap.has(key)) {
            Object.assign(item, materialMap.get(key));
          } else {
            Object.assign(item, defaultVal);
          }
        });
      })
    })
  } else {
    listData.value = [];
  }
}

/* ✨ 默认执行函数 */
const onFailed = (errorInfo: any) => {
  console.log('failed', errorInfo);
};

// 周期
onMounted(() => {
  if (history.state.params) {
    const routeQuery = JSON.parse(history.state.params);
    activeTab.value = history.state.status;
    Object.assign(formData, routeQuery);
    initData();
  } else {
    throw new Error('非法跳转！')
  }
})
</script>

<style scoped>
.form-card {
  padding: 0 10px 10px 10px;
}

.mobileForm {
  height: 100%;
  overflow: auto;
  background-color: #fff;
}

.switch-wrap {
  position: relative;
}

.switch-mask {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
}

.btn-wrap {
  padding: 10px 10%;
  width: 80%;
  position: fixed;
  bottom: 0;
  background-color: rgba(255, 255, 255, 0.85);
}
</style>