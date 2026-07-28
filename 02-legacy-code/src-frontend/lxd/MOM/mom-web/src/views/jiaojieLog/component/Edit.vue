<template>
  <el-dialog v-model="visible" title="新增交接班记录" draggable :append-to-body="false" width="50%" :before-close="closeTip"
    top="10vh">
    <el-form :model="formData" :rules="rules" ref="FORM" label-width="100px">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="交班日期" prop="momHandoverDate">
            <el-date-picker v-model="formData.momHandoverDate" type="date" placeholder="请选择日期" value-format="YYYY-MM-DD" style="width: 100%;"></el-date-picker>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="工号" prop="momJobNumber">
            <el-input v-model="formData.momJobNumber" placeholder="请输入工号" ></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="问题" prop="momIssue">
            <el-input v-model="formData.momIssue" placeholder="请输入" ></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="问题内容" prop="momIssueContent">
            <el-input v-model="formData.momIssueContent" placeholder="请输入" type="textarea" autosize></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="班组" prop="momJobGroup">
            <el-select v-model="formData.momJobGroup" placeholder="请选择班组" style="width: 100%;">
              <el-option label="联一装配作业长" value="联一装配作业长"></el-option>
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
import { ElNotification } from 'element-plus';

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


function init(row: any) {
  visible.value = true;
  if (row) {
    Object.assign(formData, row);
  }
}


function Save() {
  FORM.value.validate((valid: boolean) => {
    if (valid) {
      const query = formData;
      $post('/api/dgmompt/dgmomgl/v1.0/shiftHandoverRecordService/updateData', query).then((res: any) => {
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
  })
}

function closeTip(done: Function) {
  reset();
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
