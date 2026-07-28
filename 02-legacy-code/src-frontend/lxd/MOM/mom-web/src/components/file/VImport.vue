<template>
  <!-- 上传文件弹窗 -->
  <el-dialog v-model="uploiadVisible" title="文件导入" width="55%" :destroy-on-close="true">
    <el-upload ref="upload" class="upload-demo" :action="impUrl" :limit="1" :on-exceed="handleExceed" :auto-upload="true"
      accept=".xls,.xlsx,.xlsm" :show-file-list="false" :before-upload="handleBeforeUpload" :on-success="handleSuccess"
      :on-error="handleError" :data="data">
      <template #trigger>
        <div style="border: 1px solid #2dc4dc;min-width: 40vw;border-radius: 5px;padding: 20px 10px;"
          v-loading="importLoadings">
          <el-icon :size="40">
            <MostlyCloudy />
          </el-icon>
          <p>
            点击或拖动文件到此处，上传.xls,.xlsx,.xlsm 文件
          </p>
        </div>
      </template>
      <template #tip>
        <div style="padding: 15px 20px;">
          <el-button type="primary" link @click='download' v-if="props.tempUrl">下载模板</el-button>
          <slot name="tip"></slot>
        </div>
      </template>
    </el-upload>
  </el-dialog>
</template>
<script lang="ts" setup>

import { ref } from 'vue'
import { ElNotification, genFileId, type UploadInstance, type UploadProps, type UploadRawFile } from 'element-plus'

/* ✨1.特殊属性 */
const upload = ref<UploadInstance>();

const emit = defineEmits<{
  (event: 'submit', data: any): void,
}>()

const props = defineProps({
  impUrl: { type: String, required: true },
  tempUrl: { type: String, defualt: '' },
  impBefore: { type: Function, default: () => true },
  data: { type: Object, default: () => ({}) },
})

/* ✨2.变量 */
const uploiadVisible = ref(false); //显示弹窗
const importLoadings = ref(false);

/* ✨3.方法 */
const handleBeforeUpload = (file: UploadRawFile) => {
  const flag = props.impBefore(file);
  if(flag === false){return false;}
  importLoadings.value = true;
  return true;
}
const handleSuccess = (res: any) => {
  importLoadings.value = false;
  ElNotification.success('导入成功！')
  uploiadVisible.value = false;
  emit('submit', res);
}

const handleError = (err: any) => {
  importLoadings.value = false;
  ElNotification.error('导入失败！')
}

const handleExceed: UploadProps['onExceed'] = (files) => {
  upload.value!.clearFiles()
  const file = files[0] as UploadRawFile
  file.uid = genFileId();
  upload.value!.handleStart(file)
}

const download = () => {
  window.open(props.tempUrl, '_blank')
}

function init(){
  uploiadVisible.value = true;
}

defineExpose({
  init,
})

</script>