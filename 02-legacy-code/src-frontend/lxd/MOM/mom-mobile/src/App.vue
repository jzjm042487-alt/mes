<template>
  <el-config-provider :locale="localCn">
    <router-view v-slot="{ Component }">
      <keep-alive :max="10" :exclude="['Home']" :include="/\w{1,}Home/g">
        <component :is="Component" />
      </keep-alive>
    </router-view>
    <ActionBubble></ActionBubble>
  </el-config-provider>
</template>

<script setup lang="ts">
import zhCn from "element-plus/dist/locale/zh-cn.mjs";//vite-env.d.ts中需加入声明
import { onBeforeUnmount, onMounted } from "vue";
import ActionBubble from "@/components/ActionBubble.vue";
import cache from "./utils/cache";
import { useUserStore } from "./stores/user";

/* EL中文设置 */
zhCn.el.pagination = {
  pagesize: " 条/页",
  total: "共 {total} 条",
};
let localCn = zhCn;

function setRem() {
  // 当前页面宽度相对于 750 宽的缩放比例，可根据自己需要修改。
  const scale = document.documentElement.clientWidth / 390;
  // 设置页面根节点字体大小
  document.documentElement.style.fontSize =
    100 * Math.min(scale, 2) + 'px';
}

// 改变窗口大小时重新设置 rem
// window.onresize = function () {
//   setRem();
// };
window.addEventListener('resize', setRem);

// 检测设备类型
function detectDeviceType() {
  const ua = navigator.userAgent;

  // 检测移动设备
  if (/Android|webOS|iPhone|iPad|iPod|BlackBerry|IEMobile|Opera Mini/i.test(ua)) {
    // 进一步区分平板和手机
    if (/iPad/i.test(ua)) {
      return 'tablet';
    } else {
      return 'mobile';
    }
  }
  // 检测触摸设备但UA不识别为移动设备（如带触摸屏的PC）
  else if ('ontouchstart' in window) {
    return 'desktop-touch';
  }
  // 默认认为是桌面设备
  else {
    return 'desktop';
  }
}

/* ✨ 生命周期函数 */

onMounted(() => {
  setRem();
  cache.session.set("baseSize", document.documentElement.style.fontSize);

  // 加载用户信息到 Pinia store
  const userStore = useUserStore();
  userStore.loadUserInfo();

  // 使用示例
  const deviceType = detectDeviceType();
  console.log(`当前设备类型: ${deviceType}`);

})

onBeforeUnmount(() => {
  window.removeEventListener('resize', setRem);
  cache.session.remove('userId');
})
</script>

<style scoped></style>
