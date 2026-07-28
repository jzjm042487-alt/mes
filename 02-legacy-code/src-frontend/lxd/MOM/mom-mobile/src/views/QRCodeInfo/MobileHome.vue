<template>
  <div class="mobileForm fx-col">
    <div>
      <el-row :gutter="15">
        <el-col :span="24">
          <el-input v-model="formData.code" placeholder="条码" @keyup.enter="decodedCode">
            <template #append>
              <el-icon @click="openCamera" style="color:#409eff ;">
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
    <el-descriptions class="form-card boldfont largefont" border :column="2">
      <el-descriptions-item label="工号:" span="2">{{ formData.momjobnumber }}</el-descriptions-item>
      <el-descriptions-item label="部件图号:" span="2">{{ formData.momcomponentdrawingno }}</el-descriptions-item>
      <el-descriptions-item label="零件图号:" span="2">{{ formData.mompartdrawingnumber }}</el-descriptions-item>
      <el-descriptions-item label="头码:" span="2">{{ formData.momtubecoiltailcode }}</el-descriptions-item>
      <el-descriptions-item label="尾码:" span="2">{{ formData.momtubecoiltopcode }}</el-descriptions-item>
      <el-descriptions-item label="NO号:" span="2">{{ formData.momnonumber }}</el-descriptions-item>
      <el-descriptions-item label="连续段号:" span="2">{{ formData.momnos }}</el-descriptions-item>
      <el-descriptions-item label="机焊时间:" span="2">{{ formData.momcreateedit_CREATEDON }}</el-descriptions-item>
      <el-descriptions-item label="报工人:" span="2">{{ formData.momcreateedit_CREATEDBY }}</el-descriptions-item>
      <el-descriptions-item label="物料形式:" span="2">{{ formData.mommaterialform }}</el-descriptions-item>
      <el-descriptions-item label="使用状态:" span="2">{{ formData.mommaterialstate }}</el-descriptions-item>
      <el-descriptions-item label="弯管人:" span="2">{{ formData.workers }}</el-descriptions-item>
      <el-descriptions-item label="弯管时间:" span="2">{{ formData.workertime }}</el-descriptions-item>
      <el-descriptions-item label="焊接方式:" span="2">{{ formData.momisfullturn }}</el-descriptions-item>
    </el-descriptions>
    <!-- 扫描 -->
  </div>
</template>
<script setup lang="ts">
import { reactive } from 'vue';
import { $get } from '@/utils/request';
import { scanQRCode } from '@/utils/tool';

/* ✨ 常量 */
const formData = reactive({
  code:"",
  momjobnumber:"",
  momcomponentdrawingno:"",
  mompartdrawingnumber:"",
  momtubecoiltailcode:"",
  momtubecoiltopcode:"",
  momnos:"",
  momcreateedit_CREATEDON:"",
  momcreateedit_CREATEDBY:"",
  momisfullturn:"",
  mommaterialform:"",
  mommaterialstate:"",
  workers:"",  
  workertime:"",
  momnonumber:"",
})

/* ✨ 变量 */

/* ✨ 功能函数 */

// 打开扫码
function openCamera(type:number) {
  scanQRCode().subscribe(decodedCode);
}
//扫码成功
function decodedCode(code:string) {
  if (typeof code === "string") {
    formData.code = code;
  }
  $get(`/api/dgmompt/dgmomgl/v1.0/MachineWelding/queryIdentifyByCode/${formData.code}`).then((res)=>{

    Object.assign(formData,res.data);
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
  padding: 20px 20px 10px 20px ; 
}



.qr-list {
  padding: 14px 0;
  border-bottom: 1px #ededed solid;
  width: 80%;
}
</style>
