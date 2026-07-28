<template>
  <div>
    <ul style="height: 100%;" class="fx-col fx-c-c">
      <li class="qr-list">
        <div class="el-link">
          <div class="file-select">
            <b class="txt">图 片</b>
            <input class="files" type="file" style="width: 100%;height: 100%;opacity: 0;" @change="seleceFile"
              accept="image/*" ref="IMAGE" />
          </div>
        </div>
      </li>
      <li class="qr-list">
        <div class="el-link" @click="openCamera">
          <b class="txt">摄像头</b>
        </div>
      </li>
    </ul>
    <!-- 弹窗 -->
    <el-dialog fullscreen v-model="visible" :before-close="stop" title="&nbsp;扫 码" :show-close="false" :modal="false"
      :class="{ 'hide': hide }">
      <template #header>
        <div class="qrheader">
          <span>扫 码</span><sup class="close" @click="stop">×</sup>
        </div>
      </template>
      <div class="section" v-loading="loading" element-loading-text="启动中...">
        <div id="QrCodeRender"></div>
      </div>
      <br>
      <template #footer>
        <el-row justify="space-around" class="btn-group">
          <el-button type="" icon="CameraFilled" @click="reverseCameras" size="large" style="width: 35%;"
            v-show="devicesId.length > 1">反转摄像头</el-button>
        </el-row>
      </template>
    </el-dialog>
  </div>
</template>
<script setup lang="ts">
import { Html5Qrcode, Html5QrcodeScanType, Html5QrcodeSupportedFormats, } from "html5-qrcode";
import { ref, nextTick, onUnmounted } from "vue";
import { ElMessage } from "element-plus";

/* ✨ 说明 */
/* 绑定handleResult处理扫码结果，通过ref调用open打开扫码 */


// 扫码
let loading = ref(true);
let hide = ref(false);//透明隐藏
const IMAGE = ref();
// 配置
let QRcode: Html5Qrcode;
const config = {
  fps: 3, qrbox: { width: 250, height: 250 }, formatsToSupport: [
    Html5QrcodeSupportedFormats.QR_CODE,
    Html5QrcodeSupportedFormats.UPC_A,
    Html5QrcodeSupportedFormats.UPC_E,
    Html5QrcodeSupportedFormats.UPC_EAN_EXTENSION,
  ],
  supportedScanTypes: [Html5QrcodeScanType.SCAN_TYPE_CAMERA]
};
let devicesId = ref<any[]>([]);//摄像头id
// Props
const props = defineProps({
  handleResult: { type: Function, required: true },
})

let visible = ref(false);//弹窗显示隐藏
let CamerasIndex: number = 0;// 取哪一个摄像头

/* ✨ 函数 */
//选择文件
function seleceFile() {
  const dom: HTMLInputElement = IMAGE.value;
  if (dom !== null && dom.files !== null) {
    Init();
  }
}
//清空文件
function clearFile() {
  if(IMAGE.value){IMAGE.value.value = "";}
}
// 打开扫码
function openCamera() {
  Init();
}

//成功
function onScanSuccess(decodedText: any, decodedResult: any) {
  props.handleResult(decodedText, decodedResult);
  stop();
}
// 失败
function onScanErr(err: any) {
  loading.value = false;
  console.log('未检测到二维码=>',);
}
// 初始化
function Init() {
  if (IMAGE.value.files.length) {
    hide.value = true;
    visible.value = true;
    nextTick(() => {
      start(0);
    });
  } else {
    hide.value = false;
    visible.value = true;
    Html5Qrcode.getCameras().then((devices) => {
      if (devices && devices.length) {
        devicesId.value = devices.map((item: any) => item.id);
        CamerasIndex = devicesId.value.length - 1;
        nextTick(() => {
          start(1);
        });
      } else {
        ElMessage.warning("未检测到摄像头");
      }
    }).catch((err: string) => {
      if (/http[^s]/g.test(err + '')) {
        ElMessage.warning("http协议无权调用设备，请使用https协议");
      } else {
        ElMessage.warning("未获取到相机访问权限");
      }
      stop();
    });
  }
}

// 调用服务
function start(type: number/* 调用模式 0 图片 1 摄像头 */) {
  QRcode = QRcode || new Html5Qrcode("QrCodeRender");
  if (type === 0) {
    QRcode.scanFile(IMAGE.value.files[0]).then((val: string) => {
      props.handleResult(val, '');
      stop();
    }).catch((err) => {
      if (/^NotFoundException/.test(err + '')) {
        ElMessage.warning("未识别到条码/二维码");
      } else {
        ElMessage.warning("启用失败。" + err);
      }
      stop();
    });
    return;
  } else if (type === 1) {
    if (devicesId.value.length > 0) {
      const ID = devicesId.value[CamerasIndex];
      QRcode.start(
        ID,
        config,
        onScanSuccess,
        onScanErr
      )
    } else {
      ElMessage.error("未检测到摄像头");
      stop();
    }
  }
}
// 停用服务
function stop() {
  console.log('关闭=>',);
  if (QRcode && QRcode.getState() === 2) {
    QRcode.stop();
  }
  clearFile();
  visible.value = false;
  loading.value = true;
}
// 反转摄像头
function reverseCameras() {
  if (CamerasIndex < devicesId.value.length - 1) {
    CamerasIndex++;
  } else {
    CamerasIndex = 0;
  }
  QRcode.stop().then(() => {
    const ID = devicesId.value[CamerasIndex];
    QRcode.start(
      ID,
      config,
      onScanSuccess,
      onScanErr
    )
  });
}

/* ✨ 默认执行函数 */
onUnmounted(() => {
  stop();
})
defineExpose({
  open,
})

</script>
<style scoped>
.qr-list {
  border-bottom: 1px #ededed solid;
  width: 80%;
}

.qr-list:hover {
  background-color: #e8e8e8;
}

.section {
  padding: auto;
  width: 100%;
  margin: auto;
  position: absolute;
  top: 100px;
  bottom: 100px;
  left: 0;
}

.btn-group {
  width: 100%;
  position: absolute;
  bottom: 0;
  left: 0;
  padding-top: 20px;
  padding-bottom: 25px;
}

.qrheader {
  font-size: 20px;
  position: relative;
}

.qrheader .close {
  position: absolute;
  top: 0;
  right: 0;
  font-size: 28px;
  color: red;
}

/* 扫码 */

.file-select {
  position: relative;
  width: 100%;
  height: 100%;
}

.file-select .files:hover {
  cursor: pointer;
}

.file-select .txt {
  position: absolute;
  z-index: 1;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
}

.file-select .files {
  position: absolute;
  z-index: 2;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
}

.el-link {
  width: 100%;
  height: 32px;
  white-space: nowrap;
}

</style>