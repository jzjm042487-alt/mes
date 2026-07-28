<template>
  <el-dialog v-model="visible" title="上传文件" draggable :append-to-body="false" width="740px" :before-close="closeTip"
    top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col" style="height: 450px;">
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
        <el-upload :action="props.impUrl" list-type="text" :limit="1"
          :on-exceed="handleExceed" :auto-upload="false" :accept="fileTypeList[fileType]" ref="UPLOAD"
          :http-request="uploadFile">
          <div style="width: 100%;padding: 20px 0;" class="fx-col fx-c-c">
            <el-icon style="color: #07c160;">
              <Upload />
            </el-icon>
            <div style="padding: 0.2rem 0;" class="red">点此处选择文件({{ fileTypeList[fileType] }})</div>
          </div>
        </el-upload>
      </div>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="Save">保 存</el-button>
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
  (event: 'submit', data?: any): void,
}>()

const props = defineProps({
  impUrl: { type: String, defualt: '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload' },
  saveUrl: { type: String, defualt: '' },
})

const UPLOAD = ref<any>()
const PREVIEW = ref<any>();

const handleExceed = (file: any) => {
  UPLOAD.value.clearFiles();
  UPLOAD.value.handleStart(file[0]);
}
/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
const fileType = ref(0); // 文件类型 0-图片 1-pdf
const fileTypeList = ['','.xls,.xlsx','.pdf','.png,.jpg,.jpeg']

// 头部
const formData = reactive({
  momfileid: "", // 文件id
  momfilename: "", // 文件名称
  fileid: "", // 新上传的文件id
})

/* ✨ 3.功能按钮函数 */
// 初始化
function init(data: any) {
  fileType.value = data.filetype || 0;
  visible.value = true;
  Object.assign(formData, data);
}

// 上传文件请求
const uploadFile = (options: any) => {
  $post(props.impUrl + '', { files: options.file }, {}, {
    headers: { "Content-Type": "multipart/form-data" }
  }).then((res: any) => {
    ElNotification.success("文件上传成功");
    formData.fileid = res;
    emit('submit',formData);
    reset();
  })
}

const Save = () => {
  UPLOAD.value.submit();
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
  UPLOAD.value.clearFiles();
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

.out-border {
  padding: 10px;
  margin-bottom: 16px;
}
</style>