<template>
  <div>
    <p>这里是路由About页面</p>
    <el-button type="success" @click="go">返回</el-button>
  </div>
</template>
<script setup lang="ts">
import { onMounted } from "vue";
import { useRoute,useRouter } from 'vue-router'
const route=useRoute()
const router=useRouter()

onMounted(()=>{
  console.log('query=>',route.query);
  console.log('params=>',route.params);
})

function go() {
  router.back()
}
</script>
