<template>
  <div style="position: relative;width: 100%;" class="filter-item fx-s-c">
    <div class="select-mask" @click="drawerShow = true" :class="{ 'mask-width': search }"></div>
    <el-input size="default" :style="{width: width}" v-model="timeRange" placeholder="日期筛选">
      <template #append v-if="search">
        <div @click="loadData" style="color:#409eff ;" class="fx-c-c">
          <el-icon>
            <Search />
          </el-icon>
          <span>筛选</span>
        </div>
      </template>
    </el-input>
  </div>
  <!-- 弹窗等 -->
  <el-drawer v-model="drawerShow" :with-header="false" direction="btt" class="drawer-header" size="50%">

    <van-picker-group title="日期区间" :tabs="['开始日期', '结束日期']" @confirm="drawerConfirm" @cancel="drawerClose"
      cancel-button-text="清空">
      <van-date-picker v-model="formData.startTime" :min-date="minDate" :formatter="formatter" @change="setEndMin" />
      <van-date-picker v-model="formData.endTime" :min-date="minDateEnd" :formatter="formatter" />
    </van-picker-group>

  </el-drawer>
</template>
<script setup lang="ts">
/* ✨ 时间区间选择器 */
import { reactive } from "vue";
import { ref } from "vue";

/* ✨ 变量 */
defineProps({
  search: { type: Boolean, default: false },//是否显示搜索图标
  width: { type: String, default: '80%' },//是否显示搜索图标
})

const emit = defineEmits<{
  (event: 'submit', range: Array<string>): void,
}>()

const formData = reactive({
  startTime: ["", "", ""],
  endTime: ["", "", ""],
})

let timeRange = ref("");//仅用于显示
let drawerShow = ref(false);//弹窗显隐
const minDate = new Date(); //2025, 0, 1
const minDateEnd = ref(new Date());
let clear = false;//是否已清空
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
  return option;
};
const setEndMin = () => {
  minDateEnd.value = new Date(formData.startTime.join('-'))
}

/* ✨ 函数 */
function loadData() {
  if (clear) {
    emit("submit", ["", ""])
  }else{
    const reg = RegExp(/\d{1,}/);
    let startTime = formData.startTime.join('-');
    let endTime = formData.endTime.join('-');
    startTime = reg.test(startTime) ? startTime : "";
    endTime = reg.test(endTime) ? endTime : "";
    timeRange.value = (startTime && endTime) ? (startTime + ' 到 ' + endTime) : '';
    console.log('=>',clear);
    emit("submit", [startTime, endTime]);
  }
}

//弹窗清空
function drawerClose() {
  timeRange.value = "";
  emit("submit", ["", ""]);
  drawerShow.value = false;
  clear=true;
}

// 弹窗确认
function drawerConfirm() {
  clear=false;
  drawerShow.value = false;
  loadData();
}
</script>
<style>
.mask-width {
  width: 70%;
}
</style>