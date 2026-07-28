<template>
  <el-config-provider :locale="localCn">
    <ActionBubble></ActionBubble>
    <router-view></router-view>
  </el-config-provider>
</template>

<script setup lang="ts">
import zhCn  from "element-plus/dist/locale/zh-cn.mjs";//vite-env.d.ts中需加入声明
import { useRouter } from "vue-router";
import Mock from "@/utils/mock";
import ActionBubble from "@/components/ActionBubble.vue";
/* 模拟请求 */ 
console.log('mock引入成功=>',Mock);
/* EL中文设置 */ 
zhCn.el.pagination = {
  pagesize: " 条/页",
  total: "共 {total} 条",
};
let localCn=zhCn;

/* APP高度设置 */ 
let container = document.getElementById('VueApp') as HTMLElement;
let brHeight = document.documentElement.clientHeight;
container.style.height = brHeight + 'px';
/* 路由重置到首页 */
 const router=useRouter();
//  router.push({path:'/FixedWelding'})
// FixedWelding FixedWeldingindex2

</script>

<style scoped>
</style>
