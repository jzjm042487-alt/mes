<template>
  <div class="testPage">

    <div class="head404">
      <b class="ysbt">404</b>
      <b class="ysbt">Page Not Found</b>
    </div>

    <div class="txtbg404">
      <p>对不起，您访问的页面不存在</p>
      <br />
      <el-button type="primary" @click="goBack" plain>返回首页</el-button>
    </div>

  </div>
</template>
<script lang="ts" setup>
import { useRouter } from "vue-router";
const router=useRouter();
function goBack() {
  router.push({path:"/"});
}
</script>
<style lang='scss'>
.testPage {
  font-size: 20px;
  height: 100vh;
  background-color: #f2f6fc;
  color: #a0cfff;
  display: flex;
  flex-direction: column;
  justify-content: center;

  .head404 {
    >.ysbt {
      display: inline-block;
      font-size: 50px;
      text-align: center;
      padding-left: 0;
      font-family: 'SourceHanSansCN-Bold';
    }
  }
}
</style>