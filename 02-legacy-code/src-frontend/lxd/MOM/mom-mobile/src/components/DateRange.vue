<template>
  <div style="position: relative;" class="filter-item fx-s-c">
    <div class="select-mask" @click="drawerShow = true" :class="{ 'mask-width': search }"></div>
    <el-input size="default" v-model="timeRange" :placeholder="title">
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
  <el-drawer v-model="drawerShow" direction="btt" class="drawer-header date-range-drawer" size="45%">

    <van-picker-group title="日期区间" :tabs="['开始日期', '结束日期']" @confirm="drawerConfirm" @cancel="drawerClose"
      cancel-button-text="清空" v-if="range">
      <van-date-picker v-model="formData.startTime" :min-date="minDate" :formatter="formatter" @change="setEndMin" />
      <van-date-picker v-model="formData.endTime" :min-date="minDateEnd" :formatter="formatter" />
    </van-picker-group>

    <van-date-picker v-model="formData.startTime" :min-date="minDate" :formatter="formatter" @confirm="drawerConfirm" @cancel="drawerClose" />
  </el-drawer>
</template>
<script setup lang="ts">
/* ✨ 时间区间选择器 */
import { parseTime } from "@/utils/tool";
import { computed } from "vue";
import { onMounted, reactive } from "vue";
import { ref } from "vue";

/* ✨ 变量 */
const props = defineProps({
  search: { type: Boolean, default: false },//是否显示搜索图标
  title: { type: String, default: '日期选择' },
  range: { type: Boolean, default: true },//是否日期区间
  defaultToDay: { type: Boolean, default: false },//是否默认今天
  value: { type: [String,Array<string>], required:true } // 用于显示
})

const emit = defineEmits<{
  (event: 'submit', range: Array<string>): void,
}>();

const formData = reactive({
  startTime: ["", "", ""],
  endTime: ["", "", ""],
})
// 显示的日期
let timeRange = computed(()=>{
  if (typeof props.value === "string") {
    return props.value
  }else if(typeof props.value === "object"){
    if (props.value[0]===props.value[1]) {
      return props.value[0]
    }
    return props.value[0]?props.value[0]+'到'+props.value[1]:""
  }
});//仅用于显示
let drawerShow = ref(false);//弹窗显隐
const minDate = new Date(2024, 0, 1);
const minDateEnd = ref(new Date(2024, 0, 1));
const toDay = parseTime(new Date(),'{y}-{m}-{d}');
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
  } else {
    const reg = RegExp(/\d{1,}/);
    let startTime = formData.startTime.join('-');
    let endTime = formData.endTime.join('-');
    if ( props.range ) {
      startTime = reg.test(startTime) ? startTime : "";
      endTime = reg.test(endTime) ? endTime : "";
      emit("submit", [startTime, endTime]);
    }else{
      startTime = reg.test(startTime) ? startTime : "";
      emit("submit", [startTime]);
    }
  }
}

//弹窗清空
function drawerClose() {
  emit("submit", ["", ""]);
  drawerShow.value = false;
  clear = true;
}

// 弹窗确认
function drawerConfirm() {
  clear = false;
  drawerShow.value = false;
  loadData();
}

// 默认函数
onMounted(()=>{
  if (props.defaultToDay&&toDay!==null) {
    emit("submit", [toDay, toDay]);
    formData.startTime = toDay.split('-');
    formData.endTime = toDay.split('-');
  }
})
</script>
<style>
.mask-width {
  width: 70%;
}
</style>