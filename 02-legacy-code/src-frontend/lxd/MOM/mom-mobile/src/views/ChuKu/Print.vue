<template>
  <el-drawer direction="btt" size="100%" :title="'打印预览:'+PrintIP" :close-on-click-modal="false" v-model="modalShow"
    :before-close="cancel" modal-class="small-modal nopd-modal" >

    <div id="printModel" ref="PRINT" class="body-bg fx-col">
      <ListCard v-show="!loadOver" :Data="listData" :field-conf="fieldConf" :column="2" :card-class-name="() => 'black slotBtm print-card'">
        <template #title="{ row }">
          <div class="print-box">
            <div class="code-row">
              <div class="inspection-code">
                <span class="code-value">{{ row.mominspectioncode }}</span>
                <span class="code-value">{{ row.mommaterialname }}</span>
                <span class="code-value">{{ row.momweldingmaterialgrade }} \ {{ row.momspecifications }}</span>
              </div>
              <canvas ref="qrCanvas" class="qrcode-canvas" :data-id="row.id"></canvas>
            </div>
            <div class="header-label"></div>
          </div>
        </template>
        <template #default="{ row }">
          <td class="el-descriptions__cell" :class="{ 'hide': timeShow && row.checkresult }"
            style="padding:0rem 0.2rem 0.1rem 0.15rem;">
            <span class="el-descriptions__label">条码时效:</span>
            <el-switch v-model="row.checkresult" active-text="启用" inactive-text="关闭" :active-value="false"
              :inactive-value="true" inline-prompt @change="setTimeliness(row)" :class="{ 'hide': timeShow }"></el-switch>
            <b style="font-size: 0.16rem;">&nbsp;{{ row.checkresult ? "" : row.momtimeliness }}</b>
          </td>
        </template>
      </ListCard>
      <iframe :srcdoc="printContent" frameborder="0" class="print-iframe" v-show="loadOver" ref="PRINTIFRAME"></iframe>
      <div class="bottom_btn">
        <van-button type="primary" @click="cancel">
          返 回
        </van-button>
        <van-button type="success" @click="html2Img">
          PDA打印
        </van-button>
        <van-button type="warning" class="last-btn" @click="getPrintData">
          网页打印
        </van-button>
      </div>
    </div>

  </el-drawer>
</template>

<script lang="ts" setup>
import { ref, nextTick, onMounted } from "vue";
import ListCard from "@/components/listCard.vue";
import html2canvas from 'html2canvas';
import QRCode from 'qrcode';
import { parseTime } from "@/utils/tool";
import { ElLoading, ElMessage, ElMessageBox } from "element-plus";
import router from "@/router";

const PRINT = ref();
let listData = ref<any[]>([]);
const modalShow = ref(false);
const PRINTIFRAME = ref();
let PrintIP = '';
// 打印内容
const printContent = ref(``);
// 是否加载完成
const loadOver = ref(false);

// 打印成功回调
let onPrintSuccessCallback: Function | null = null;

const timeShow = ref(false);

defineProps({
  fieldConf: {
    type: Array<any>,
    default: () => [],
  },
})


// 获取打印数据
function getPrintData() {
  if (PRINT.value && PRINT.value.children && PRINT.value.children[0]) {
    timeShow.value = true;
    nextTick(() => {
      const domArr: any[] = Array.from(document.querySelectorAll("#printModel .el-card__body"));
      // domArr.pop();
      // domArr.pop(); // 去掉最后空白元素
      const Base64Arr: any[] = [];
      listData.value.forEach((item: any) => {
        setTimeliness(item); // 设置时效
      })
      Promise.all(domArr.map((item: HTMLElement) => {
        item.style.transform = 'rotate(90deg)'
        return new Promise((resolve) => {
          html2canvas(item).then((canvas) => {
            // 直接使用html2canvas生成的canvas获取base64数据
            const base64 = canvas.toDataURL();
            Base64Arr.push(base64); // 将base64图片放入数组中
            item.style.transform = "";
            resolve(base64);
          });
        });
      })).then(() => {
        printMethods(Base64Arr); // 调用打印方法
        timeShow.value = false;
      });
    })
  }
}

// html转图片
async function html2Img() {
  loadOver.value = false;
  if (!PrintIP) {
    await ElMessageBox.confirm('尚未设置打印机IP，是否前往设置？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      router.push({ path: '/help' })
    }).catch(() => {
      console.log('取消')
    })
    if (!PrintIP) {
      return;
    }
  }
  ElLoading.service({ text: '正在读取数据...' });
  if (PRINT.value && PRINT.value.children && PRINT.value.children[0]) {
    nextTick(() => {
      const domArr: any[] = Array.from(document.querySelectorAll("#printModel .el-card__body"));
      // domArr.pop();
      // domArr.pop(); // 去掉最后空白元素
      const Base64Arr: any[] = [];
      Promise.all(domArr.map((item: HTMLElement) => {
        item.style.transform = 'rotate(90deg)'
        return new Promise((resolve) => {
          html2canvas(item).then((canvas) => {
            // 创建一个新的canvas以调整大小
            const newCanvas = document.createElement('canvas');
            const newContext = newCanvas.getContext('2d');

            // 设置新的canvas的宽高
            newCanvas.width = 340;
            // 按比例获取原canvas的高
            // @ts-ignore
            newCanvas.height = ((item.getAttribute('height') || 1) / (item.getAttribute('width') || 1)) * newCanvas.width;
            
            // 将原canvas的内容绘制到新canvas上
            newContext?.drawImage(canvas, 0, 5, newCanvas.width, newCanvas.height);

            // 获取新的canvas的base64数据
            const base64 = newCanvas.toDataURL();

            Base64Arr.push(base64); // 将base64图片放入数组中
            item.style.transform = "";
            resolve(base64);
          });
        });
      })).then(() => {
        PDAPrint(Base64Arr); // 调用打印方法
      });
    })
  }
}

// 打印方法
function printMethods(base64: any[]) {
  if (!Array.isArray(base64) || base64.length === 0) {
    ElMessage.error("打印数据为空");
    return;
  }
  // 生成打印内容
  printContent.value = base64.map((item: string) => {
    return `<div><img style="width:100%;height:auto;margin:0px auto;" src="${item}"></div>`;
  }).join('');
  loadOver.value = true;
  PRINTIFRAME.value.srcdoc = printContent.value;
  // 页面加载完成后调用print
  PRINTIFRAME.value.onload = function () {
    const printWindow = PRINTIFRAME.value.contentWindow;
    if (!printWindow) {
      ElMessage.error("打印窗口不存在");
      return;
    }
    printWindow.print();
    printWindow.onafterprint = function () {
      // 所有打印任务完成后调用回调
      if (onPrintSuccessCallback) {
        onPrintSuccessCallback();
        onPrintSuccessCallback = null; // 重置回调
      }
      // 打印完成后关闭新窗口
      loadOver.value = false;
    };
  }
}

// PDA打印方法
function PDAPrint(Base64Arr: any[]) {
  const base64 = Base64Arr.map(row => row);
  if (base64.length === 0|| !base64[0]) {
    ElMessage.error("打印数据为空");
    return;
  }
  // listData.value.forEach((item: any) => {
  //   generatePrintRecord(item);
  // })
  ElLoading.service({ text: '正在打印...' })
  // 从base64的第一项开始，利用Promise的then方法请求打印IP，每请求一次将base64数据unshifft，并请求打印
  const requestPrint = (row: any) => { 
    let [flag, align]: any = [true, 1]
    const bodydata = new FormData()
    bodydata.append('flag', flag)
    bodydata.append('align', align)
    bodydata.append('base64Str', row)
    console.log('=>', bodydata);
    fetch('http://' + PrintIP + ':8080/printer/printBitmap', {
      method: 'POST',
      body: bodydata
    }).then(res => {
      base64.shift();
      if (base64.length > 0) {
        requestPrint(base64[0]);
      } else {
        ElLoading.service().close();
        // 所有打印任务完成后调用回调
        if (onPrintSuccessCallback) {
          onPrintSuccessCallback();
          onPrintSuccessCallback = null; // 重置回调
        }
      }
      return res.json();
    }).then(res => {
      if (res === 'fail') {
        ElMessage.error("打印失败");
      }
    }).catch(err => { 
      ElLoading.service().close();
    })
  }

  requestPrint(base64[0]);
}


// 设置时效
function setTimeliness(row: any) {
  row.momtimeliness = parseTime(new Date(), "{h}:{i}:{s}") + " 至 " + parseTime((new Date().getTime() + 1000 * 60 * 60 * 4), "{h}:{i}:{s}");
  row.datetime = parseTime(new Date());
}

function cancel() {
  modalShow.value = false;
  loadOver.value = false;
}

function initData(data: any[], id?: string, callback?: Function) {
  listData.value = data;
  modalShow.value = true;
  // 将id设置到每个打印项中，用于二维码
  if (id) {
    data.forEach((item: any) => {
      item.id = id;
    });
  }
  // 设置打印成功回调
  if (callback) {
    onPrintSuccessCallback = callback;
  }
  // 生成二维码
  setTimeout(() => {
    generateQRCode();
  }, 100);
}

// 生成二维码
function generateQRCode() {
  const canvases = document.querySelectorAll('.qrcode-canvas') as NodeListOf<HTMLCanvasElement>;
  listData.value.forEach((item: any, index: number) => {
    if (canvases[index] && item.id) {
      QRCode.toCanvas(canvases[index], item.id, {
        width: 140,
        margin: 1,
        color: {
          dark: '#000000',
          light: '#ffffff'
        }
      });
    }
  });
}
// 默认执行

onMounted(() => {
  PrintIP = window.localStorage.getItem('momIpAddress') || '';
})

defineExpose({
  initData
})
</script>


<style scoped lang="scss">
.print-box {
  font-size: 24px;
  font-weight: bold;
  width: 100%;
  text-align: left;
}

.code-row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0.1rem 0.1rem 0.1rem 0;
}

.inspection-code {
  display: flex;
  flex-direction: column;
  flex: 1;
}

.code-label {
  font-size: 12px;
  color: #999;
}

.code-value {
  font-size: 24px;
  font-weight: bold;
  color: #333;
}

.qrcode-canvas {
  width: 140px;
  height: 140px;
}

.bottom_btn {
  width: 100%;
  position: fixed;
  bottom: 0;

  .van-button {
    width: 33%;
  }

  .van-button--primary {
    border-start-start-radius: 20px;
    border-bottom-left-radius: 20px;
  }

  .last-btn {
    border-end-end-radius: 20px;
    border-start-end-radius: 20px;
  }
}

.print-iframe {
  height: 100%;
  max-width: 100%;
  margin: 0 auto;
}
</style>