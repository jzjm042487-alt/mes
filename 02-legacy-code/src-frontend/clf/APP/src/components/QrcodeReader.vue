<template>
  <el-dialog fullscreen v-model="flag" :before-close="stop" title="&nbsp;扫 码" :show-close="false">
    <template #title>
      <div class="qrheader">
        <span>扫 码</span><sup class="close" @click="stop">×</sup>
      </div>
    </template>
    <div class="section" >
      <div id="QrCodeRender" v-loading="loading"></div>
    </div>
    <br>
    <template #footer>
      <el-row justify="space-around" class="btn-group">
        <el-button type="" icon="CameraFilled" @click="reverseCameras" size="large" style="width: 35%;" v-show="devicesId.length>1">反转摄像头</el-button>
      </el-row>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { Html5Qrcode, Html5QrcodeScanType, Html5QrcodeSupportedFormats, } from "html5-qrcode";
import { ref,nextTick, onUnmounted} from "vue";
import { ElMessage } from "element-plus";
/*
✨ 说明：这是一个移动端扫码组件，一般放在一个全屏弹窗中；
✨ 需要使用HTTPS协议
通过绑定decodedCode获取扫描结果
默认使用后摄像头，如需切换请修改Init方法中的id赋值
*/
let loading = ref(true);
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
let devicesId = ref<any[]>([]);//摄像头id
let image = ref<File>();//图片文件
// Emit
const emit = defineEmits<{
(event: 'decodedCode', decodedText: any, decodedResult: any): void,
(event: 'errorCode'): void,
}>()

let flag=ref(false);//弹窗显示隐藏
let CamerasIndex:number = 0;// 取哪一个摄像头

//成功
function onScanSuccess(decodedText: any, decodedResult: any) {
emit('decodedCode', decodedText, decodedResult);
stop();
}
// 失败
function onScanErr(err: any) {
  emit('errorCode');
loading.value = false;
console.log('未检测到二维码=>',);
}
// 初始化
function Init(file?:File) {
flag.value=true;
image.value=file;
if (file) {
  nextTick(() => {
    start();
  });
  return;
}
Html5Qrcode.getCameras().then((devices) => {
  if (devices && devices.length) {
    devicesId.value = devices.map((item:any)=>item.id);
    CamerasIndex=devicesId.value.length-1;
    nextTick(() => {
      start();
    });
  }
}).catch((err:string) => {
  if (/http[^s]/g.test(err)) {
   ElMessage.warning("http协议无权调用设备，请使用https协议");
  }else{
    ElMessage.warning("未获取到相机访问权限，当前地址："+window.location.href);
  }
  stop();
});
}

// 调用服务
function start() {
QRcode = QRcode || new Html5Qrcode("QrCodeRender");
if (image.value) {
  QRcode.scanFile(image.value).then((val:string) => {
    emit('decodedCode', val, '');
    stop();
  }).catch((err) => {
    console.log(err)
    emit('errorCode');
    ElMessage.error("未识别到二维码");
    stop();
  });
  return;
}
if (devicesId.value.length>0) {
  const ID = devicesId.value[CamerasIndex];
  QRcode.start(
    ID,
    config,
    onScanSuccess,
    onScanErr
  )
} else {
  ElMessage.error("错误：未获取到摄像头");
  stop();
}
}
// 停用服务
function stop() {
// console.log('关闭=>',);
if (QRcode&&QRcode.getState()===2) {
  QRcode.stop();
}
loading.value = true;
flag.value=false;
}
// 反转摄像头
function reverseCameras(){
if (CamerasIndex<devicesId.value.length-1) {
  CamerasIndex++;
}else{
  CamerasIndex=0;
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
defineExpose({
Init,
})
onUnmounted(() => {
stop();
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
width: 100%; 
margin: auto;
position: absolute;
top: 100px;
bottom: 100px;
left: 0;
}
.btn-group{
width: 100%;
position: absolute;
bottom: 0;
left: 0;
padding-top: 20px;
padding-bottom: 25px;
}
.qrheader{
font-size: 20px;
position: relative;
}
.qrheader .close{
position: absolute;
top: 0;
right: 0;
font-size: 28px;
color: red;
}
</style>
