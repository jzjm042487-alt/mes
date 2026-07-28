<template>
  <el-dialog title="预览" v-model="previewVisible" :close-on-click-modal="false" top="4vh" center width="80%">
    <iframe :src="fileUrl" frameborder="0" style="width: 100%; height: 80vh"></iframe>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref } from "vue";

const previewVisible = ref(false);
const fileUrl = ref('');

function init(fileId: string) {
  fileUrl.value = "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" + fileId;
  previewVisible.value = true;
}

defineExpose({
  init
})
</script>