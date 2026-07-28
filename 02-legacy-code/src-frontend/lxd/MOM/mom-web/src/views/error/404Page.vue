<template>
  <div class="testPage">

    <div class="head404">
      <p class="ysbt">404</p>
      <b class="ysbt">Page Not Found</b>
    </div>

    <div class="txtbg404">
      <p>对不起，您访问的页面不存在或暂时不可用</p>
      <br />
      <el-button type="primary" @click="goBack" plain>返回上一个页面</el-button>
    </div>

  </div>
</template>
<script lang="ts" setup>
import { useRouter } from "vue-router";
const router=useRouter();
function goBack() {
  router.go(-1)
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
      font-size: 50px;
      text-align: center;
      padding-left: 0;
      font-family: 'SourceHanSansCN-Bold';
    }
  }
}
</style>