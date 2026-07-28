<template>
  <el-dialog title="pdf预览" v-model="previewVisible" :close-on-click-modal="false" top="4vh" center width="80%">
    <iframe :src="fileUrl" frameborder="0" style="width: 100%; height: 800px"></iframe>
  </el-dialog>
</template>

<script setup lang="ts">
import { $post } from "@/utils/request";
import { ref } from "vue";

const previewVisible = ref(false);
const fileUrl = ref('');

function init(row: any, clickRow:any) {
  $post('http://127.0.0.1:5200/api/dgmompt/dgmomgl/v1.0/qualityCertificate/mergeFile', {mompartorderplanid: clickRow.id})
    .then((res: any) => { 

    });
  // fileUrl.value = "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" + fileId;
  previewVisible.value = true;
}

defineExpose({
  init
})
</script>