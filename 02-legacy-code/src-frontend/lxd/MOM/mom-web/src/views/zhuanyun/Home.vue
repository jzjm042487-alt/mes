<template>
  <div class="web-body-bg fx-col">
    <main class="main-table fx-col fx-fill">
      <!-- 表格主体 -->
      <TabOne ref="TABONE"></TabOne>

    </main>

  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import TabOne from "./page/TabOne.vue";
// import TabTow from "./page/TabTow.vue";

/* ✨ 常量 */
const TABONE = ref();
const TABTOW = ref();
const route = useRoute();
const router = useRouter();

/* ✨ 变量 */
let activeName = ref('');
const routePath = route.path;

/* ✨ 函数 */

// 换tab页
function handleClick(tab: any) {
  switch (tab.paneName) {
    case '1':
      router.replace({ path: routePath, query: { tabs: '1' } })
      TABONE.value.initData()
      break;

    case '2':
      router.replace({ path: routePath, query: { tabs: '2' } })
      TABTOW.value.initData()
      break;

    default:
      break;
  }
}
/* ✨ 默认执行函数 */
onMounted(() => {
  activeName.value = route.query.tabs ? route.query.tabs as string : '1';
  handleClick({ paneName: activeName.value });
})

</script>