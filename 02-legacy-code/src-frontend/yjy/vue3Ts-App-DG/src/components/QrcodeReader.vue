<template>
  <div id="QrCodeRender" v-loading="loading"></div>
</template>

<script setup lang="ts">
import { Html5Qrcode, Html5QrcodeScanType, Html5QrcodeSupportedFormats, } from "html5-qrcode";
import { watch, onMounted, ref } from "vue";
import { ElMessage } from "element-plus";

let loading=ref(true);
// 配置
let QRcode: Html5Qrcode;
let config = {
  fps: 3, qrbox: { width: 250, height: 250 }, formatsToSupport: [
    Html5QrcodeSupportedFormats.QR_CODE,
    Html5QrcodeSupportedFormats.UPC_A,
    Html5QrcodeSupportedFormats.UPC_E,
    Html5QrcodeSupportedFormats.UPC_EAN_EXTENSION,
  ],
  supportedScanTypes: [Html5QrcodeScanType.SCAN_TYPE_CAMERA]
};
let devicesId = ref('');//摄像头id
// Emit
const emit = defineEmits<{
  (event: 'decodedCode', decodedText: any, decodedResult: any): void,
}>()
// Props
const props = defineProps(['flag'])

//成功
function onScanSuccess(decodedText: any, decodedResult: any) {
  emit('decodedCode', decodedText, decodedResult);
}
// 失败
function onScanErr(err: any) {
  loading.value=false;
  console.log('未检测到二维码=>',);
}
// 初始化
function Init() {
  QRcode = new Html5Qrcode("QrCodeRender");
  Html5Qrcode.getCameras().then((devices) => {
    if (devices && devices.length) {
      devicesId.value = devices[0].id;
      start(); //扫码
    }
  }).catch(() => {
    ElMessage.error("错误：未获取到相机访问权限");
  });
}

// 调用服务
function start() {
  if (devicesId.value) {
    QRcode.start(
      devicesId.value,
      config,
      onScanSuccess,
      onScanErr
    )
  }else{
    ElMessage.error("错误：未获取到相机访问权限");
  }
}
// 停用服务
function stop() {
  QRcode.stop()
}

onMounted(() => {
  Init();
})

watch(props,()=>{
  if (props.flag===false) {
    console.log('关闭=>',);
    if (devicesId.value){stop();}
  }else if(props.flag===true){
    console.log('启动=>',);
    start();
  }
})


</script>

<style scoped>
.header {
  padding: 10px;
  background: black;
  color: white;
}

.section {
  padding: auto;
}
</style>
