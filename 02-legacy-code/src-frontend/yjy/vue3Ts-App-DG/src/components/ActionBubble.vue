<template>
  <div class="action-bubble">
    <van-floating-bubble v-model:offset="position"
      :class="{ 'close-anima': showActionBubble, 'van-floating-bubble-act': active }" axis="y"
      magnetic="x" teleport="#VueApp" @click="onBubbleClick" :gap="5">
      <div class="act-bubble-content" :class="{ 'close-act-bubble-content': !active }">
        <el-button type="primary" size="small" @click="goBack">返回上级</el-button>
        <el-button type="primary" size="small" @click="goHome">返回首页</el-button>
      </div>
      <van-icon name="apps-o" style="font-size: 24px;"/>
    </van-floating-bubble>
  </div>
</template>

<script lang="ts" setup>
import { computed, reactive, ref } from 'vue';
import { useRoute ,useRouter} from 'vue-router';
const route = useRoute();
const router = useRouter();

let position = reactive({ x: 0, y: 0 });
const active = ref(false);
const brHeight = document.documentElement.clientHeight;
position.y = brHeight - 100;
position.x = 5;

let timeoutVal: any = null;

// 隐藏悬浮球的路由
const routeNameArr:{[key:string]:boolean} = {
  "Index": true,
}

const showActionBubble = computed(() => { return typeof route.name ==='string' && routeNameArr[route.name] === true })

const onBubbleClick = () => {
  active.value = true;
  if (timeoutVal) {
    clearTimeout(timeoutVal);
  }
  timeoutVal = setTimeout(() => {
    position = { x: 5, y: position.y };
    active.value = false;
  }, 3000);
};

const goBack = () => {
  router.go(-1);
};
const goHome = () => {
  window.location.href = '/lxd/mobile/index.html#/';
};


</script>

<style scoped>
.act-bubble-content{
  position: absolute;
  bottom: 0;
  left: 42px;
  display: flex;
  height: 40px;
  align-items: center;
  padding-left: 10px;
  transition: all 0.5s ease;
  opacity: 1;
  transform: translate(0,0);
}
.close-act-bubble-content{
  opacity: 0;
  transform: translate(-150%,0);
}
</style>
