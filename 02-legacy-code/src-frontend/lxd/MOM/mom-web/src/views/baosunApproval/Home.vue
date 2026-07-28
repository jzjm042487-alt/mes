<template>
  <div class="web-body-bg fx-col">

    <TabTow ref="TABTOW"></TabTow>

  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue';
import TabTow from "./page/TabTow.vue";

/* ✨ 常量 */
const TABTOW = ref();

/* ✨ 变量 */

/* ✨ 函数 */

/* ✨ 默认执行函数 */
onMounted(() => {
  TABTOW.value.initData();
})

</script>