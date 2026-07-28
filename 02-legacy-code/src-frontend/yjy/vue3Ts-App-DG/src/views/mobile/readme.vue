<template>
  <div id='txt'>
    <!-- 头部标题 -->
    <div>
      <h6>如何使用扫码</h6>
      <p class="des">1.到<b>vite.config.ts</b>中注册插件<b>basicSsl</b>并开启<b>https</b>配置。</p>
      <h6>如何使用Mock模拟请求</h6>
      <p class="des">1.到<b>mock.ts</b>注册接口并在<b>App.vue</b>中导入mockjs。</p>
    </div>
    <el-button type="primary" plain> 
      <el-icon  @click="goBack">
        <ArrowLeft />
      </el-icon>
      <span>返回</span>
    </el-button>
  </div>
</template>
<script lang='ts' setup>
import { useRouter } from "vue-router";
const router = useRouter();
/* 1.特殊属性 */
/* 2.变量声明 */
/* 3.事件函数 */
/* 4.功能按钮函数 */
// 点击头部返回
function goBack() {
  router.back();
}
/* 5.默认执行函数 */
</script>
<style scoped>
#txt {
  padding: 20px 10px 0 10px;
}

ol li {
  list-style: decimal;
}

.des {
  text-indent: 2em;
  text-align: left;
  letter-spacing: 2px;
}
</style>