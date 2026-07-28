<template>
  <div class="body-bg fx-col">
    <van-field v-model="formData.mompackageno" label="批次号" name="mompackageno" required
      :rules="[{ required: true, message: '批次号不能为空' }]" />
    <div class="van-cell van-field">
      <div class="van-cell__title van-field__label van-field__label--required"><label>是否免水压</label></div>
      <el-switch v-model="formData.momishydraulic" active-text="是" inactive-text="否" :active-value="1"
        :inactive-value="0" inline-prompt></el-switch>
    </div>
    <!-- 分割线 -->
    <van-sticky :offset-top="0">
      <van-row align="center" style="background-color: #eff2f5ef;">
        <van-col :span="activeTab ? 24 : 18"><van-divider content-position="left"
            :style="{ color: '#1989fa', borderColor: '#1989fa', padding: '0 16px' }">数据列表</van-divider></van-col>
        <van-button @click="showAdd" icon="plus" type="primary" size="small" v-show="!activeTab">选择零件</van-button>
      </van-row>
    </van-sticky>
    <!-- 主体列表 -->
    <van-form @failed="onFailed" @submit="clickSubmit" class="fx-fill" style="overflow: auto;">
      <!-- 主列表 -->
      <FormCard :Data="listData" :field-conf="fieldConf" :column="2" :show-close="true" :card-class-name="showCard"
        :show-mask="!!activeTab">
        <template #result_slot="{ row }">
          <el-switch v-model="row.checkresult" active-text="合格" inactive-text="不合格" :active-value="0"
            :inactive-value="1" inline-prompt></el-switch>
        </template>
      </FormCard>
      <van-back-top bottom="1rem" />
    </van-form>

    <div style="margin: 16px 10%;width:80%;position: fixed;bottom: 0.1rem;" v-show="!activeTab">
      <van-button round block type="primary" native-type="submit" @click="clickSubmit">
        提交
      </van-button>
    </div>
    <!-- 弹窗 -->
    <AddMaterial ref="ADD" @submit="Add"></AddMaterial>
    <UserSelect @submit="submitForm" ref="USERSLECT">
    </UserSelect>
  </div>
</template>

<script setup lang="ts">
import { $get, $post } from "@/utils/request";
import { ElMessage, ElNotification } from "element-plus";
import { ref, reactive, onMounted, onBeforeUnmount } from "vue";
import FormCard from "@/components/FormCard.vue";
import AddMaterial from "./component/AddMaterial.vue";
import { parseTime } from "@/utils/tool";
import UserSelect from "@/components/UserSelect.vue";
import cache from "@/utils/cache";

const ADD = ref();
const USERSLECT = ref();
/* ✨ 变量 */

let activeTab = ref<number>(0);
// 基础信息
let RefreshTimer: any = null;
const formData = reactive({
  id: "",
  mompackageno: "",//批次号
  momishydraulic: "0",//是否免水压 0 否 1 是
})
let listData = ref<any[]>([])

const fieldConf = [{
  label: "工号:",
  prop: "momjobnumber",
}, {
  label: "部件图号:",
  prop: "mompartno",
}, {
  label: "零件图号:",
  prop: "momcompno",
}, {
  label: "批次号:",
  prop: "batno",
}, {
  label: "材质:",
  prop: "mommaterialquality",
}, {
  label: "规格:",
  prop: "momspecifications",
}, {
  label: "数量:",
  prop: "momnumber",
},]


const showCard = function (row: any) {
  if (Object.prototype.hasOwnProperty.call(row, 'check') && row.check === false) {
    return 'close-anima';
  }
  return ''
}
/* ✨ 函数 */
// 新增
function showAdd() {
  ADD.value.initData(listData.value);
}
// 确认新增
function Add(arr: any[]) {
  listData.value = arr;
}
// 选择人员
function clickSubmit() {
  const arr = listData.value.filter(item => item.check);//过滤被叉掉的数据
  if (arr.length === 0) {
    ElMessage.warning('尚未添加数据！');
    return;
  } else {
    USERSLECT.value.init();
  }
}
// 提交
function submitForm(user: any[]) {
  const arr = listData.value.filter(item => item.check);//过滤被叉掉的数据
  let userIds = "";
  user.map(v => { userIds += ("," + v.id) })
  let query = {
    "id": formData.id,
    "momPackageNo": formData.mompackageno,
    "momPackers": userIds,
    "momishydraulic": formData.momishydraulic,
    packings: arr
  }
  $post("/api/dgmompt/dgmomgl/v1.0/Hydraulic101/savePackingData", query).then((res) => {
    ElNotification.success({
      title: "提示",
      message: res.info,
    });
    USERSLECT.value.cancel();
    // router.go(-1);
    setTimeout(() => {
      const firstdata = arr[0];
      window.location.href = `/clf/mobile/index.html#/Qualitytesting_ZLJC?gh=${firstdata.momjobnumber}&luciflag=101&bjth=${firstdata.mompartno}&gpth=${firstdata.momcompno}&formid=${firstdata.formid}&waterpressure=true&mombatchno=${encodeURIComponent(firstdata.batno)}&checkedassemblyBatchNoList=${encodeURIComponent(JSON.stringify(arr.map((v: any) => v.batno)))}`;
    }, 600);
  })
}
// 初始化
function initData() {
  const now = parseTime(new Date(), "{y}{m}{d}");
  $get(`/api/dgmompt/dgmomgl/v1.0/Hydraulic101/getPackingNo/${now}`).then((res) => {
    formData.mompackageno = res.data.mompackageno;
    formData.id = res.data.id;
  })
}

/* ✨ 默认执行函数 */
const onFailed = (errorInfo: any) => {
  console.log('failed', errorInfo);
};

// 周期
onMounted(() => {
  initData();
  RefreshTimer = setInterval(() => {
    const size = cache.session.get("baseSize");
    if (size && document.documentElement.style.fontSize !== size) {
      // window.location.reload();

      // 当前页面宽度相对于 750 宽的缩放比例，可根据自己需要修改。
      const scale = document.documentElement.clientWidth / 390;
      // 设置页面根节点字体大小
      document.documentElement.style.fontSize =
        100 * Math.min(scale, 2) + 'px';
      cache.session.set("baseSize", document.documentElement.style.fontSize);
      initData();
    }
  }, 400)
})

onBeforeUnmount(() => {
  clearInterval(RefreshTimer);
})
</script>

<style scoped>
.form-card {
  padding: 0 10px 10px 10px;
}
</style>