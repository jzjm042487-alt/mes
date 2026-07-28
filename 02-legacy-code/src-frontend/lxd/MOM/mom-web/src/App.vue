<template>
  <el-config-provider :locale="localCn">
    <router-view></router-view>
  </el-config-provider>
</template>

<script setup lang="ts">
import zhCn  from "element-plus/dist/locale/zh-cn.mjs";//vite-env.d.ts中需加入声明
import { onBeforeUnmount } from "vue";
// import Mock from "@/utils/mock";
import { debounce ,Theme } from "@/utils/tool";
import cache from "./utils/cache";
/* 模拟请求 */ 
// console.log('mock引入成功=>',Mock);

/* EL中文设置 */ 
zhCn.el.pagination = {
  pagesize: " 条/页",
  total: "共 {total} 条",
};
let localCn=zhCn;

/* APP高度设置 */ 
let container = document.getElementById('VueApp') as HTMLElement;
function Resize() {
  let brHeight = document.documentElement.clientHeight;
  container.style.height = brHeight + 'px';
}
window.onresize = debounce(Resize,500,false);

/* 主题色 */
let root = document.querySelector(":root") as HTMLElement;
for (const prop in Theme) {
  if (Theme.hasOwnProperty(prop)) {
    const color = Theme[prop];
    root.style.setProperty("--igix-"+prop.substring(2), color );
  }
}

onBeforeUnmount(() => {
  cache.session.remove('userId')
})
</script>

<style scoped>
</style>
