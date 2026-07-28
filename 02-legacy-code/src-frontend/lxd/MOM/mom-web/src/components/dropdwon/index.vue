<template>
  <el-dropdown trigger="click" @command="(val: string) => { select = val; update(val); }" style="line-height: 23px;">
    <el-button type="primary" link v-if="showBtn">{{ btn }}</el-button>
    <span v-else>
      {{ title }}({{ statusTxt }})
      <el-icon class="el-icon--right">
        <CaretBottom />
      </el-icon>
    </span>
    <template #dropdown>
      <el-dropdown-menu>
        <el-dropdown-item v-for="item in options" :command="item.value" :key="item.value"
          :class="{ 'dropdown-active': select === item.value }">{{ item.text }}</el-dropdown-item>
      </el-dropdown-menu>
    </template>
  </el-dropdown>
</template>

<script lang="ts" setup>
import { computed, ref } from "vue";
/*
  ✨ 说明：组件主要用于列表头部的下拉筛选
  update方法接收选择的值。
*/
const props = defineProps<{
  update(val: any): void
  options: { text: string, value: any, [x: string]: any }[],//下拉选项
  title?: string, //标题文本
  btn?: string //按钮文本
}>()

const showBtn = computed(() => {
  return props.btn && props.btn.length > 0;
});
let select = ref('');//选择的值
const statusTxt = computed(() => {
  let str = "";
  props.options.some((item) => {
    if (item.value === select.value) {
      str = item.text;
      return true;
    }
  });
  return str
});
</script>

<style lang="scss" scoped>
.el-dropdown-item {
  justify-content: center;
}
</style>