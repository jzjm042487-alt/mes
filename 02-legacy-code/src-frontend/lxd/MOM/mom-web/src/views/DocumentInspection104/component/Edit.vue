<template>
  <el-dialog v-model="visible" :title="modelType === 0 ? '新增' : '编辑'" draggable :append-to-body="false" width="90%"
    :before-close="closeTip" top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <el-form :model="formData" :rules="rules" ref="FORM" label-width="100px" inline>
        <div class="fx-s-c">
          <el-form-item label="检验编号" prop="mominspectionnumber">
            <el-input v-model="formData.mominspectionnumber" placeholder="多个编码请用逗号隔开" type="textarea" style="width: 240px"></el-input>
          </el-form-item>
          <el-form-item label="类型" prop="momtype" label-width="150px">
            <el-select v-model="formData.momtype" placeholder="">
              <el-option label="原材料" value="0"></el-option>
              <el-option label="焊接材料" value="1"></el-option>
            </el-select>
          </el-form-item>
        </div>
      </el-form>
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c" v-show="modelType">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
          <h4>已上传文件</h4>
        </div>
        <div class="fx fx-group">
        </div>
      </div>
      <div class="out-border" v-show="modelType">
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
          :on-change="handleUpload" :limit="1" :on-exceed="handleExceed" :auto-upload="false" accept=".png,.jpg,.jpeg,.pdf"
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
const modelType = ref(0); // 0新增 1编辑
// 头部
const FORM = ref<any>();
const formData = reactive({
  id: "",//修改时会有值
  mominspectionnumber: "", // 检验编号
  momtype: '0', // 类型
  momfileid: "", // 文件id
  momfilename: "", // 文件名称
})
const rules = {
  mominspectionnumber: {
    required: true,
    message: '检验编号必填',
    trigger: 'blur',
  },
}

/* ✨ 3.功能按钮函数 */
// 初始化
function init(data: any) {
  if (data) {
    // 修改
    visible.value = true;
    modelType.value = 1;
    Object.assign(formData, data);
  } else {
    formData.id = "";
    modelType.value = 0;
    visible.value = true;
  }
}

// 提交
function submit() {
  FORM.value.validate((valid: boolean) => {
    if (valid) {
      UPLOAD.value.submit();
    }
  })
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

// 保存
function Save() {
  if (modelType.value === 0) {
    $post('/api/dgmompt/dgmomgl/v1.0/inspectionDocument/addInspectionDocument', formData)
      .then(res => {
        ElNotification.success({ message: '保存成功' });
        emit('submit');
        reset();
      })
  } else {
    $post('/api/dgmompt/dgmomgl/v1.0/inspectionDocument/updateInspectionDocument', formData)
      .then(res => {
        ElNotification.success({ message: '修改成功' });
        emit('submit');
        reset();
      })
  }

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
  FORM.value.resetFields();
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