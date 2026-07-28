<template>
  <div class="body-bg fx">
    <div class="aside-bar fx-col">
      <b class="bar-head">停靠点</b>
      <p class="bar-title" :class="{ 'bar-title-act': formData.baseNum === 1 }" @click="handleClickBar(1)">
        南
      </p>
      <p class="bar-title" :class="{ 'bar-title-act': formData.baseNum === 6 }" @click="handleClickBar(6)">
        北
      </p>
      <p class="bar-title" :class="{ 'bar-title-act': !formData.baseNum }" @click="handleClickBar(0)">
        记录
      </p>
      <p class="bar-title" :class="{ 'bar-title-act': formData.baseNum === 12, 'flash':hasMaterial }" @click="handleClickBar(12)" style="padding: 10px 10px;">
        光电信号
      </p>
    </div>
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <!-- 内Tab -->
      <el-tabs v-model="formData.tabName" class="fill-tabs" @tab-change="handleClick" stretch style="height: 100%;"
        v-show="!isLog&&formData.baseNum !== 12">
        <el-tab-pane :label="item.label" :name="item.name" class="fx-col" v-for="item in Tabs">

          <ListCard :Data="listData" :field-conf="fieldConf" :column="6" :card-class-name="cardClass">
            <template #default="{ row }">
              <div class="btn-group">
                <el-button type="primary" size="default" @click="toHear(row)" :disabled="row.momarrivalstatus === '1'"
                  v-show="false">人员到达</el-button>
                <el-button type="primary" size="default" @click="getHour(row)">取货完成</el-button>
                <el-button type="primary" size="default" @click="submitPrint(row)">打 印</el-button>
              </div>
            </template>
          </ListCard>
        </el-tab-pane>

      </el-tabs>
      <!-- 记录 -->
      <div class="print-log fx-col" v-show="isLog">
        <ListCard :Data="listData" :field-conf="fieldConf" :column="6" :card-class-name="() => 'slotBtm'">
          <template #default="{ row }">
            <div class="btn-group">
              <el-button type="primary" size="default" @click="submitPrint(row)">打 印</el-button>
            </div>
          </template>
        </ListCard>
      </div>
      <div class="print-log fx-col" v-show="formData.baseNum === 12">
        <ListCard :Data="lightListData" :field-conf="lightFieldConf" :column="6" >
        </ListCard>
      </div>

    </main>

    <!-- 弹窗等 -->
    <PrintCode :load-data="loadData" ref="PRINTCODE"> </PrintCode>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted,onBeforeUnmount, computed } from "vue";
import ListCard from "@/components/listCard.vue";
import { $post, $get } from '@/utils/request'
import { ElMessage, ElMessageBox } from "element-plus";
import PrintCode from "./Print.vue";
import router from "@/router";



const PRINTCODE = ref();
// const showToHear = computed(() => {
//   return formData.baseNum === 1;
// })

const Tabs = [
  { name: 1, label: "1号库" },
  { name: 3, label: "2号库" },
  { name: 62, label: "2号料架" },
];

// 表单
let formData = reactive<{ [x: string]: any }>({
  tabName: 1, // 状态
  baseNum: 1, // 基准库位
  printIP: '', // 打印机IP
})
const isLog = computed(() => {
  return formData.baseNum===0;
})
// 是否有物料
const hasMaterial = ref(false);

interface listType {
  [x: string]: any,
}
const listData = ref<listType[]>([]);
const lightListData = ref<listType[]>([]);
const keyData = ref<{ [id: string]: any }>({});
let updateStatus: any = null;
let lightUpdateStatus: any = null;
const loading = ref(false); // 加载中
const MaterialLoadings = ref(false); // 物料加载中

// 标签页
const handleClick = () => {
  loadData();
}
function handleClickBar(num: number) {
  formData.baseNum = num;
  if (num === 12) {
    // loadLight();
    clearInterval(updateStatus);
  }else{
    loadData();
  }
}
// =========== 2.主体列表 ===========

// 卡片字段
let fieldConf = [{
  label: '工号:',
  span: 3,
  prop: 'partno'
}, {
  label: '物料名称:',
  span: 3,
  prop: 'mommaterialname',
}, {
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
  label: '接长形式:',
  prop: 'splicing',
  span: 6
}, {
  label: '数量:',
  span: 2,
  prop: 'materialnumber'
}, {
  label: '应取数:',
  span: 2,
  prop: 'demandqty',
}, {
  label: '返库数:',
  span: 2,
  prop: 'returnqty'
  }, {
  label: 'taskid:',
  span: 6,
  prop: 'taskid'
  },
]

const lightFieldConf = [ {
  label: '光电信号:',
  span: 6,
  prop: 'momphotoelectricsignal',
  // 110=西有料东无料，101西无料东有料，111=东西均有料
  // format: (value:any)=>{ switch (value) {
  //   case '110':
  //     return "西有料东无料";
  //     break;
  //   case '101':
  //     return "西无料东有料";
  //   break;
  //   case '111':
  //     return "东西均有料";
  //   break;
  
  //   default:
  //     return "无异常";
  //     break;
  // } }
}]
// 查询
async function loadData() {
  if (!formData.baseNum) {
    printLog();
    return;
  }
  clearInterval(updateStatus);
  loading.value = true;
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/turnOverTask/queryZKData',{}, {status: formData.tabName * formData.baseNum})
  loading.value = false;
  keyData.value = {};
  listData.value = res.data;
  res.data.forEach((item: any) => {
    keyData.value[item.id] = item;
  })
  formData.total = res.totality || 0;
  updateStatus =  setInterval(() => {
    if (!loading.value) {
      loading.value = true;
      Promise.all([
        $post('/api/dgmompt/dgmomgl/v1.0/turnOverTask/queryZKData', {},{status: formData.tabName * formData.baseNum} ,{headers:{Repeat:false}}, false),
      ]).then(([res1]) => {
        loading.value = false;
        res1.data.forEach((item: any) => {
          const v = keyData.value[item.id];
          if (!v) {
            keyData.value = {};
            listData.value = res.data;
            res.data.forEach((item: any) => {
              keyData.value[item.id] = item;
            })
          }
        })
      })
    }
  }, 10000);
}

// 查询光电信号
function loadLight() {
    clearInterval(lightUpdateStatus);
  lightUpdateStatus = setInterval(() => {
    if (!MaterialLoadings.value) { 
      MaterialLoadings.value = true;
      hasMaterial.value = false;
      $post("/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataListTwo", {
        appId: "1880066788775956481",
      }, false).then((res) => {
        if (res.data) {
          hasMaterial.value = res.data !== "100=东西均无料";
          lightListData.value = [{ momphotoelectricsignal: res.data }];
        }
        MaterialLoadings.value = false;
      }).catch(() => { MaterialLoadings.value = false; })
    }

    }, 10000)
}

//人员到达
function toHear(row: any) {
  $get(`/api/dgmompt/dgmomgl/v1.0/turnOverTask/updateStatus/${row.taskid}/0`, {}).then((res) => {
    loadData();
    ElMessage.success('人员到达成功');
  })
}

// 取货完成
function getHour(row: any) {
  if (!row.printtime) {
    ElMessage.warning('订单尚未打印，请打印后再取货!');
    return;
  }
  ElMessageBox.confirm('确认取货完成吗？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    $get(`/api/dgmompt/dgmomgl/v1.0/turnOverTask/updateStatus/${row.taskid}/1`, {}).then((res) => {
      ElMessage.success('取货完成成功');
      loadData();
    })
  }).catch(() => {
    console.log('取消')
  })
}


// 打印
function submitPrint(row: any) {
  if (!formData.printIP) {
    ElMessageBox.confirm('尚未设置打印机IP，是否前往设置？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      router.push({ path: '/help' })
    }).catch(() => {
      console.log('取消')
    })
    if (!formData.printIP) {
      return;
    }
  }

  PRINTCODE.value.initData([row]);
}


// 打印日志
function printLog() {
  $get('/api/dgmompt/dgmomgl/v1.0/turnOverTask/printLog', {}).then((res) => {
    listData.value = res.data || [];
  })
}

function cardClass(row:any) {
  // if (row.momphotoelectricsignal !== null) {
  //   return 'slotBtm flash'
  // }
  return 'slotBtm'
}

/* ✨ 默认执行函数 */

onMounted(() => {
  loadData();
  loadLight();
  formData.printIP = window.localStorage.getItem('momIpAddress') || '';
})

onBeforeUnmount(() => {
  clearInterval(updateStatus);
})

</script>

<style scoped>
.aside-bar {
  border-right: 1px dashed;
  overflow: hidden;
  height: 100%;
  width: 55px;
  transition: all 0.3s ease-in-out;
}


.bar-head {
  padding: 10px 0 9px 0;
  border-bottom: 1px solid #ccc;
}

.bar-title {
  padding: 10px 0;
  margin: 1px 0;
  border: solid 1px #409eff;
  background-color: #c6e2ff;
}

.bar-title-act {
  color: #fff;
  font-weight: bold;
  background-color: #409eff;
}


.btn-group {
  padding-bottom: 10px;
}

.print-log {
  height: 100%;
}
</style>