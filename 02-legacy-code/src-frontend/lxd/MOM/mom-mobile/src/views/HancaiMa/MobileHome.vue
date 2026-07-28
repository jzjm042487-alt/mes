<template>
  <div class="body-bg fx-col" id="hancaima">
    <main class="fx-fill" style="overflow: auto; background-color: #eff2f5;">
      <div class="no-search">
        <!-- 扫码输入 -->
        <div style="padding: 10px 15px; background: #fff;">
          <el-input v-model="formData.code" placeholder="扫码或输入焊材码" @keyup.enter="decodedCode">
            <template #append>
              <el-icon @click="openCamera" style="color:#409eff;">
                <FullScreen />
              </el-icon>
            </template>
          </el-input>
        </div>

        <!-- 扫码结果 -->
        <div v-if="formData.processNo">
          <el-divider><b>条码信息</b></el-divider>
          <el-descriptions class="form-card boldfont largefont" border :column="2">
            <el-descriptions-item label="工号:" span="2">{{ formData.jobNumber }}</el-descriptions-item>
            <el-descriptions-item label="部件图号:" span="2">{{ formData.compDrawNo }}</el-descriptions-item>
            <el-descriptions-item label="零件图号:" span="2">{{ formData.partDrawNo }}</el-descriptions-item>
            <el-descriptions-item label="工序序号:" span="2">{{ formData.processSerialNumber }}</el-descriptions-item>
            <el-descriptions-item label="工序编码:" span="2">{{ formData.processNo }}</el-descriptions-item>
            <el-descriptions-item label="工序名称:" span="2">{{ formData.processName }}</el-descriptions-item>
            <el-descriptions-item label="工序内容:" span="2">{{ formData.processContent }}</el-descriptions-item>
            <el-descriptions-item label="wps号:" span="2">{{ formData.momZcwjAndHc }}</el-descriptions-item>
            <el-descriptions-item label="控制点:" span="2">{{ formData.qcPointType }}</el-descriptions-item>
          </el-descriptions>
        </div>

        <!-- 空状态 -->
        <div v-else class="empty-tip">
          <el-empty description="扫描二维码获取物料信息" />
        </div>
      </div>
    </main>
  </div>
</template>

<script setup lang="ts">
import { reactive } from 'vue';
import { $get } from '@/utils/request';
import { scanQRCode } from '@/utils/tool';

/* ✨ 变量 */
const formData = reactive({
  code: '',
  qcPointType: '', // 控制点  枚举值  0: H    1: W   3:手动
  processName: '',
  processContent: '',
  jobNumber: '',
  partDrawNo: '',
  compDrawNo: '',
  processNo: '',//编码
  processSerialNumber: '',//序号
  momZcwjAndHc: '', // wps号
});

/* ✨ 功能函数 */

// 打开扫码
function openCamera() {
  scanQRCode().subscribe(decodedCode);
}

// 扫码成功 / 回车触发
function decodedCode(code?: string) {
  if (typeof code === "string") {
    formData.code = code;
  }
  if (!formData.code) return;
  getCodeInfo();
}

// 获取信息
function getCodeInfo() {
  if (!formData.code) return;
  $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/queryDispatchOrderInfoByApplyId`, {
    applyId: formData.code
  }).then((res: any) => {
    if (res.data) {
      Object.assign(formData, res.data);
      if (res.data.qcPointType === '0') {
        formData.qcPointType = 'H';
      } else if (res.data.qcPointType === '1') {
        formData.qcPointType = 'W';
      } else {
        formData.qcPointType = '手动';
      }
    }
  });
}
</script>

<style scoped lang="scss">
.empty-tip {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 50vh;
}
</style>
