<template>
  <div class="mobileForm fx-col">
    <div>
      <el-row :gutter="15">
        <el-col :span="24">
          <el-input v-model="formData.code" placeholder="条码" @keyup.enter="submitCode(0)">
            <template #append>
              <el-icon @click="openCamera(0)" style="color:#409eff ;">
                <FullScreen />
              </el-icon>
            </template>
          </el-input>
        </el-col>
      </el-row>
    </div>
    <el-divider>
      <b>条码信息</b>
    </el-divider>
    <el-descriptions class="form-card" border :column="2">
      <el-descriptions-item label="工号:" span="2">{{ formData.jobnumber }}</el-descriptions-item>
      <el-descriptions-item label="部件图号:" span="2">{{ formData.partno }}</el-descriptions-item>
      <el-descriptions-item label="零件图号:" span="2">{{ formData.compno }}</el-descriptions-item>
      <el-descriptions-item label="形式:" span="2">{{ formData.form }}</el-descriptions-item>
    </el-descriptions>
    <el-divider>
      <b>返修贴码</b>
    </el-divider>
    <el-input v-model="formData.tailcode" placeholder="返修码" @keyup.enter="submitCode(1)">
      <template #append>
        <el-icon @click="openCamera(2)" style="color:#409eff ;">
          <FullScreen />
        </el-icon>
      </template>
    </el-input>
    <!-- 底部按钮 -->
    <el-row justify="space-around" class="btn-group">
      <el-button type="primary" @click="submit" size="large" style="width: 45%;">提 交</el-button>
    </el-row>
    <!-- 扫描 -->
  </div>
</template>
<script setup lang="ts">
import { reactive } from 'vue';
import { $get, $post } from '@/utils/request';
import { ElMessage } from 'element-plus';
import { scanQRCode } from '@/utils/tool';

/* ✨ 常量 */
const formData = reactive({
  code: "",
  id: "",
  jobnumber: "",
  partno: "",
  compno: "", //零件图号
  form: "", //形式
  headcode: '', // 头码
  tailcode: '', // 尾码
})

/* ✨ 变量 */
let cameType = 0; //扫码类型

/* ✨ 功能函数 */

// 打开扫码
function openCamera(type: number) {
  if (typeof type === 'number') {
    cameType = type;
    scanQRCode().subscribe(decodedCode);
  }
}
//扫码成功
function decodedCode(code: string) {
  switch (cameType) {
    case 0:
      formData.code = code;
      $get(`/api/dgmompt/dgmomgl/v1.0/MachineWelding/getMessageByCode/${code}`).then((res) => {
        if (!res.data) {
          return ElMessage.warning('条码不存在')
        }
        Object.assign(formData, res.data);
        formData.headcode = "";
        formData.tailcode = "";
      })
      break;
    case 2:
      formData.tailcode = code;
      break;
    default:
      break;
  }
}
function submitCode(type: number) { 
  switch (type) {
    case 0:
      $get(`/api/dgmompt/dgmomgl/v1.0/MachineWelding/getMessageByCode/${formData.code}`).then((res) => {
        if (!res.data) {
          return ElMessage.warning('条码不存在')
        }
        Object.assign(formData, res.data);
        formData.headcode = "";
        formData.tailcode = "";
      })
      break;
    case 2:
      submit();
      break;
    default:
      break;
  }
}
// 提交
function submit() {
  if (formData.code === "" || (formData.headcode === "" && formData.tailcode === "")) {
    return ElMessage.warning('请先扫描条码')
  }
  $post('/api/dgmompt/dgmomgl/v1.0/MachineWelding/saveByRepairCode', formData).then((res) => {
    ElMessage.success('成功！')
  })
}
/* ✨ 默认执行函数 */

</script>

<style scoped>
.btn-group {
  width: 100%;
  position: fixed;
  bottom: 0;
  left: 0;
  padding-top: 20px;
  padding-bottom: 25px;
}

.mobileForm {
  position: relative;
  height: 100%;
  overflow: auto;
  background-color: #fff;
  padding: 20px 20px 10px 20px;
}



.qr-list {
  padding: 14px 0;
  border-bottom: 1px #ededed solid;
  width: 80%;
}
</style>
