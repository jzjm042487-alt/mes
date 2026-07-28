<template>
  <div class="web-body-bg fx-col">

    <TabOne ref="TABONE"></TabOne>

  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue';
import TabOne from "./page/TabOne.vue";

/* ✨ 常量 */
const TABONE = ref();

/* ✨ 默认执行函数 */
onMounted(() => {
  TABONE.value.initData()
})

</script>