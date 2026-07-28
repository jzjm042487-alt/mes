<template>
  <el-dialog v-model="visible" title="上传文件" draggable :append-to-body="false" width="90%"
    :before-close="closeTip" top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
          <h4>已上传文件</h4>
        </div>
        <div class="fx fx-group">
        </div>
      </div>
      <div class="out-border">
        <el-button type="primary" link @click="preview">
          {{ formData.momfilename }}
        </el-button>
      </div>
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
          <h4>本次上传文件</h4>
        </div>
        <div class="fx fx-group">
        </div>
      </div>
      <!-- 表格主体 -->
      <div class="out-border">
        <el-upload action="/api/dgmompt/dgmomgl/v1.0/UserAssistInfo/uploadSignature" list-type="text"
          :on-change="handleUpload" :limit="1" :on-exceed="handleExceed" :auto-upload="false" :accept="fileType ? '.pdf':'.png,.jpg,.jpeg'"
          ref="UPLOAD" :http-request="uploadFile">
          <div style="width: 100%;padding: 20px 0;" class="fx-col fx-c-c">
            <el-icon style="color: #07c160;">
              <Upload />
            </el-icon>
            <div style="padding: 0.2rem 0;" class="red">点此处选择文件</div>
          </div>
        </el-upload>
      </div>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="submit">保 存</el-button>
      </div>
    </template>

    <pdfPreview ref="PREVIEW"></pdfPreview>
  </el-dialog>
</template>
<script lang='ts' setup>
import { reactive, ref } from 'vue';
import { getTheme, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import { $post, } from '@/utils/request';
import { ElNotification, } from 'element-plus';
import pdfPreview from '@/components/file/preview.vue';

/* ✨ 1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit'): void,
}>()
const UPLOAD = ref<any>()
const PREVIEW = ref<any>();

const handleExceed = (file: any) => {
  UPLOAD.value.clearFiles();
  UPLOAD.value.handleStart(file[0]);
}
const handleUpload = (file: any) => {
  formData.momfilename = file.name;
}
/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
const fileType = ref(0); // 文件类型 0-图片 1-pdf
const modalType = ref(0); // 弹窗类型 0-新增 1-编辑

// 头部
const formData = reactive({
  momfileid: "", // 文件id
  momfilename: "", // 文件名称
})

/* ✨ 3.功能按钮函数 */
// 初始化
function init(data: any, clickRow:any) {
  fileType.value = data.filetype;
  visible.value = true;
  Object.assign(formData, data);
  Object.assign(formData, clickRow);
  modalType.value = data.momfileid? 1 : 0;
}

// 提交
function submit() {
  UPLOAD.value.submit();
}
// 上传文件请求
const uploadFile = (options: any) => {
  $post("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload", { files: options.file }, {}, {
    headers: { "Content-Type": "multipart/form-data" }
  }).then((res: any) => {
    ElNotification.success("文件上传成功");
    formData.momfileid = res;
    Save();
  })
}

const Save = () => {
  const URL = modalType.value? '/api/dgmompt/dgmomgl/v1.0/qualityCertificate/queryDataList':"/api/dgmompt/dgmomgl/v1.0/qualityCertificate/addQualityCertificate";
  $post(URL, formData).then((res: any) => {
    ElNotification.success("保存成功");
    emit('submit');
    reset();
  })
}

/* ✨ 4.事件函数 */

/* ✨ 5.默认执行函数 */

// 预览
function preview() { 
  PREVIEW.value.init(formData.momfileid);
}
// 关闭提示
function closeTip(done: Function) {
  reset();
}
// 关闭
function reset() {
  formData.momfileid = "";
  formData.momfilename = "";
  visible.value = false;
}

defineExpose({
  init,
})
</script>
<style scoped>
.table-box {
  height: 400px;
}

.table-header {
  padding-top: 0;
}
.out-border{
  padding: 10px;
  margin-bottom: 16px;
}
</style>