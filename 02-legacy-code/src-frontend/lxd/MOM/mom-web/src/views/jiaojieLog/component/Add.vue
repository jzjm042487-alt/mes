<template>
  <el-dialog v-model="visible" title="新增交接班记录" draggable :append-to-body="false" width="50%" :before-close="closeTip"
    top="10vh">
    <el-form :model="formData" :rules="rules" ref="FORM" label-width="100px">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="班组" prop="momJobGroup">
            <el-select v-model="formData.momJobGroup" placeholder="请选择班组" style="width: 100%;">
              <el-option label="联一装配作业组" value="联一装配作业组"></el-option>
              <el-option label="联一备料作业组" value="联一备料作业组"></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="班次" prop="momShift">
            <el-select v-model="formData.momShift" placeholder="请选择班次" style="width: 100%;">
              <el-option label="白班" value="白班"></el-option>
              <el-option label="晚班" value="晚班"></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="提交日期" prop="momSubmitDate">
            <el-date-picker v-model="formData.momSubmitDate" type="date" placeholder="请选择日期" value-format="YYYY-MM-DD" style="width: 100%;"></el-date-picker>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="上传文件" prop="file">
            <el-upload
              ref="UPLOAD"
              :auto-upload="false"
              :limit="1"
              :accept="'.xls,.xlsx'"
              :on-exceed="handleExceed"
              :on-change="handleFileChange"
              :on-remove="handleFileRemove"
              :http-request="uploadFile"
              drag
            >
              <el-icon class="el-icon--upload"><Upload /></el-icon>
              <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
              <template #tip>
                <div class="el-upload__tip">只能上传 xls/xlsx 文件</div>
                <el-button type="primary" link @click='download'>下载模板</el-button>
              </template>
            </el-upload>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
    <template #footer>
      <div class="fx-e-c">
        <el-button @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="Save">保 存</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang='ts' setup>
import { reactive, ref } from 'vue';
import { getTheme } from "@/utils/tool";
const { __primary } = getTheme();
import { $post } from '@/utils/request';
import { ElMessageBox, ElNotification } from 'element-plus';
import { Upload } from '@element-plus/icons-vue';

const emit = defineEmits<{
  (event: 'submit'): void,
}>()

const FORM = ref<any>();
const UPLOAD = ref<any>();
let hasFile = ref(false);

const formData = reactive<any>({
  momJobGroup: '',
  momShift: '',
  momSubmitDate: '',
})

const rules = {
  momJobGroup: {
    required: true,
    message: '班组必填',
    trigger: 'change',
  },
  momShift: {
    required: true,
    message: '班次必填',
    trigger: 'change',
  },
  momSubmitDate: {
    required: true,
    message: '提交日期必填',
    trigger: 'change',
  },
}

let visible = ref(false);

const download = () => {
  window.open("/lxd/交接班记录模板.xlsx", '_blank')
}

function handleExceed(file: any) {
  UPLOAD.value.clearFiles();
  UPLOAD.value.handleStart(file[0]);
  hasFile.value = true;
}

function handleFileChange(file: any) {
  hasFile.value = !!file;
}

function handleFileRemove() {
  hasFile.value = false;
}

function init() {
  visible.value = true;
}

function uploadFile(options: any) {
  const query = {
    momJobGroup: formData.momJobGroup,
    momShift: formData.momShift,
    momSubmitDate: formData.momSubmitDate,
  };
  $post('/api/dgmompt/dgmomgl/v1.0/shiftHandoverRecordService/importSaveData', { file: options.file }, query, {
    headers: { "Content-Type": "multipart/form-data" }
  }).then((res: any) => {
    if (res.status === 200) {
      ElNotification.success({ message: '保存成功' });
      emit('submit');
      reset();
    } else {
      ElNotification.error({ message: res.message || '保存失败' });
    }
  }).catch(() => {
    UPLOAD.value.clearFiles();
    hasFile.value = false;
  });
}

function Save() {
  FORM.value.validate((valid: boolean) => {
    if (valid) {
      if (!hasFile.value) {
        ElNotification.warning({ message: '请选择文件' });
        return;
      }
      UPLOAD.value.submit();
    }
  })
}

function closeTip(done: Function) {
  ElMessageBox.confirm('内容尚未保存，确认关闭？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    reset();
    done();
  }).catch(() => { })
}

function reset() {
  FORM.value.resetFields();
  Object.assign(formData, {
    momJobGroup: '',
    momShift: '',
    momSubmitDate: '',
  });
  UPLOAD.value?.clearFiles();
  hasFile.value = false;
  visible.value = false;
}

defineExpose({
  init,
})
</script>

<style scoped>
</style>
