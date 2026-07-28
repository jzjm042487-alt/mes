<template>
  <el-drawer direction="btt" size="80%" :title="'预览(打印IP:'+PrintIP+')'" :close-on-click-modal="false" v-model="modalShow"
    :before-close="cancel" modal-class="small-modal nopd-modal" >

    <div id="printModel" ref="PRINT" class="body-bg fx-col">
      <ListCard :Data="listData" :field-conf="fieldConf" :column="6" :card-class-name="() => 'superfont slotBtm'">
        <template #title="{ row }">
          <div class="print-box fx-b-c">
            <div>
              <td class="el-descriptions__cell" style="padding:0px 20px 10px 15px;display: block;">
                <span class="">工号:</span>
                <span>&nbsp;{{ row.partno }}</span>
              </td>
              <td class="el-descriptions__cell" style="padding:0px 20px 10px 15px;display: block;">
                <span class="">物料名称:</span>
                <span>&nbsp;{{ row.mommaterialname }}</span>
              </td>
            </div>
            <el-image style="width: 110px; height: 100px" :src="row.toDataURL" fit="contain"></el-image>
          </div>
        </template>
      </ListCard>
      <div class="bottom_btn">
        <van-button type="primary" @click="cancel">
          取 消
        </van-button>
        <van-button type="success" @click="getPrintData">
          打 印
        </van-button>
      </div>
    </div>

  </el-drawer>
</template>

<script lang="ts" setup>
import { ref, onMounted, nextTick } from "vue";
import ListCard from "@/components/listCard.vue";
import QRcode from "qrcode";
import html2canvas from 'html2canvas';
import { ElLoading, ElMessage } from "element-plus";
import { $get } from "@/utils/request";

const PRINT = ref();
let listData = ref<any[]>([]);
const modalShow = ref(false);
let PrintIP = '';

const props = defineProps({
  loadData: { type: Function, required: true },
})


// 卡片字段
const fieldConf = [ {
  label: '部件号:',
  span: 6,
  prop: 'partdrawingno',
}, {
  label: '理论长:L=',
  span: 3,
  prop: 'materialLength'
}, {
  label: '实际长:L=',
  span: 3,
  prop: 'materialRealLength',
}, {
  label: '接长形式:',
  span: 6,
  prop: 'splicing'
}, {
  label: '材质:',
  prop: 'materialquality',
  span: 6,
}, {
  label: '外径:',
  span: 3,
  prop: 'outsideDiameter',
}, {
  label: '壁厚:',
  span: 3,
  prop: 'wallthickness'
}, {
  label: '左倒角:',
  span: 3,
  prop: 'boove1',
}, {
  label: '右倒角:',
  span: 3,
  prop: 'boove2'
}, {
  label: '数量:',
  span: 2,
  prop: 'demandqty'
},]


// html转图片
function getPrintData() {
  ElLoading.service({ text: '正在读取数据...' });
  if (PRINT.value && PRINT.value.children && PRINT.value.children[0]) {
    nextTick(() => {
      const domArr: any[] = Array.from(document.querySelectorAll("#printModel .el-card__body"));
      // domArr.pop();
      // domArr.pop(); // 去掉最后空白元素
      const Base64Arr: any[] = [];
      Promise.all(domArr.map((item: HTMLElement) => {
        return new Promise((resolve) => {
          html2canvas(item).then((canvas) => {
            // 创建一个新的canvas以调整大小
            const newCanvas = document.createElement('canvas');
            const newContext = newCanvas.getContext('2d');

            // 设置新的canvas的宽高
            newCanvas.width = 380;
            newCanvas.height = 580;

            // 将原canvas的内容绘制到新canvas上
            newContext?.drawImage(canvas, 0, 0, newCanvas.width, newCanvas.height);

            // 获取新的canvas的base64数据
            const base64 = newCanvas.toDataURL();

            // const base64 = canvas.toDataURL(); // 将canvas转换为base64图片
            Base64Arr.push(base64); // 将base64图片放入数组中
            resolve(base64);
          });
        });
      })).then(() => {
        printMethods(Base64Arr); // 调用打印方法
      });
    })
  }
}

// 打印方法2
function printMethods(Base64Arr:any[]) {
  const base64 = Base64Arr.map(row => row);
  if (base64.length === 0|| !base64[0]) {
    ElMessage.error("打印数据为空");
    return;
  }
  // 工号 部件图号 零件图号 材质 外径 壁厚 数量 左坡口 左磨光 左内镗 
  let [flag, align]: any = [false, 1]
  const bodydata = new FormData()
  bodydata.append('flag', flag)
  bodydata.append('align', align)
  bodydata.append('base64Str', base64[0])
  console.log('=>', bodydata);
  ElLoading.service({ text: '正在打印...' })

  fetch('http://' + PrintIP + ':8080/printer/printBitmap', {
    method: 'POST',
    body: bodydata
  }).then(res => {
    ElLoading.service().close();
    return res.json();
  }).then(res => {
    ElMessage.success(JSON.stringify(res));
    $get(`/api/dgmompt/dgmomgl/v1.0/turnOverTask/updateTime/${listData.value[0].id}`, {}).then((res) => {
      props.loadData();
    })

  }).catch(error => {
    $get(`/api/dgmompt/dgmomgl/v1.0/turnOverTask/updateTime/${listData.value[0].id}`, {}).then((res) => {
      props.loadData();
    })
    ElLoading.service().close();
  })
}

// 打印1
// function submitPrint() {
//   let row = listData.value[0];
//   // 工号 部件图号 零件图号 材质 外径 壁厚 数量 左坡口 左磨光 左内镗 
//   let [flag, align, printStr, width, height]: any = [false, 1, '', 200, 200]
//   printStr = `物料名称:${row.mommaterialname}\n工号:${row.partno}\n部件号:${row.partdrawingno}\n理论长:L=${row.materialLength}   实际长:L=${row.materialRealLength}\n材质:${row.materialquality}  \n外径:${row.outsideDiameter}  壁厚:${row.wallthickness}\n左倒角:${row.boove1 ? "是" : "空"}  右倒角:${row.boove2 ? "是" : "空"}\n接长形式:${row.splicing}\n数量:${row.demandqty}`
//   let qrcodedata = row.taskid;
//   const bodydata = new FormData()
//   bodydata.append('flag', flag)
//   bodydata.append('str', qrcodedata)
//   bodydata.append('align', align)
//   bodydata.append('printStr', printStr)
//   bodydata.append('width', width)
//   bodydata.append('height', height)
//   console.log('=>', bodydata);

//   fetch('http://' + PrintIP + ':8080/printer/printQRWithContent', {
//     method: 'POST',
//     // headers:{"Content-Type":"multipart/form-data:"},
//     body: bodydata
//   }).then(res => {
//     return res.json()
//   }).then(res => {
//     ElMessage.success(JSON.stringify(res));
//     $get(`/api/dgmompt/dgmomgl/v1.0/turnOverTask/updateTime/${row.id}`, {}).then((res) => {
//       props.loadData();
//     })

//   }).catch(error => {
//     $get(`/api/dgmompt/dgmomgl/v1.0/turnOverTask/updateTime/${row.id}`, {}).then((res) => {
//       props.loadData();
//     })
//   })
// }


function cancel() {
  modalShow.value = false;
}

// 打印初始化数据
function initData(data: any[]) {
  listData.value = data;
  listData.value.forEach((row: any) => {
    QRcode.toDataURL(row.taskid)
      .then((res: any) => {
        row.toDataURL = res
        modalShow.value = true;
      })
      .catch((err: any) => {
        console.error(err)
      })
  })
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
  font-size: 20px;
  font-weight: bold;
  width: 100%;
  text-align: left;
  padding-right: 10px;
}

.bottom_btn {
  width: 100%;
  position: fixed;
  bottom: 0;

  .van-button {
    width: 50%;
  }

  .van-button--primary {
    border-start-start-radius: 20px;
    border-bottom-left-radius: 20px;
  }

  .van-button--success {
    border-end-end-radius: 20px;
    border-start-end-radius: 20px;
  }
}
</style>