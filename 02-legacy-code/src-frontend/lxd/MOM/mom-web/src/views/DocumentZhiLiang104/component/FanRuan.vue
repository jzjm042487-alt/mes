<template>
  <el-dialog title="表单" v-model="previewVisible" :close-on-click-modal="false" top="2vh" center width="80%">
    <iframe :src="formUrl" frameborder="0" style="width: 100%; height: 800px"></iframe>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref } from "vue";

const previewVisible = ref(false);
const formUrl = ref('');

function init(url: string) {
  formUrl.value = url;
  previewVisible.value = true;
}

defineExpose({
  init
})
</script>