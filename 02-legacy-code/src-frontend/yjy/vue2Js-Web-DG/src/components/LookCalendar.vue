<template>
  <el-dialog v-model="visible" title="日历选择" width="90%" top="3vh">
    <el-calendar>
      <template #date-cell="{ data }">
        <p :class="{
          'is-selected': isSelect(data.day),
          'select-range': isRange(data.date),
        }" class="my-calendar" @click="setDate(data)">
          <b>{{ data.day.substring(5, 10) }}{{ data.isSelected ? '✨' : '' }}</b>
        <p>{{ getNotes(data.day) }}</p>
        </p>
      </template>
    </el-calendar>
  </el-dialog>
</template>
<script setup lang="ts">
import { ref } from "vue";
/* ✨ 变量 */
let visible = ref(false);
function init() {
  visible.value = true;
}
//选择结果
let dateRange = ref<string[]>(["", ""]);

// 请求获取的备注信息
let res = [
  {
    date: "2023-11-11",
    notes: "昨夜雨疏风骤"
  },
  {
    date: "2023-11-23",
    notes: "浓睡不消残酒。试问卷帘人，却道海棠依旧。"
  },
];

// 最大值
let maxDate=0;
// 最小值
let minDate=0;

/* ✨ 函数 */

// 渲染文本
function getNotes(day: any) {
  let str = "";
  res.some((item: any) => {
    if (item.date === day) {
      str = item.notes;
      return true;
    }
  })
  return str;
}
// 选择事件
function setDate(data: any) {
  let { day,date } = data;
  date=date.getTime();
  dateRange.value.shift();
  dateRange.value.push(day);
  // 赋时间区间值
  if (date<minDate||minDate===0) {
    minDate=date;
  }else{
    maxDate=date;
  }
}

// 通过区间判断是否介于两者之间
function isRange(date:any) {
  const t=date.getTime()
  return t>minDate&&t<maxDate
}
// 判断是否为选中
function isSelect(day:string) {
  return dateRange.value.includes(day);
}

// 暴露方法
defineExpose({
  init,
})
</script>

<style scoped>
.my-calendar,
.is-selected {
  height: 100%;
  overflow-y: auto;
}

.is-selected {
  background-color: rgb(153, 244, 173);
}
.select-range{
  background-color: #ccccff;
}
</style>