<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
      <div class=" no-search">
        <div class="el-tab-pane fx-col">
          <van-form @failed="onFailed" @submit="submitForm">
            <van-cell-group inset>
              <van-field v-model="headData.codeNumber" label="单据编号" name="codeNumber" placeholder="单据编号" readonly />
              <van-field v-model="headData.momdocumenttime" readonly name="momdocumenttime" label="单据时间"
                placeholder="点击选择时间" />
              <van-field v-model="headData.momTypeNewName" label="类型" name="momTypeNew" placeholder="类型" readonly 
              @click="showPicker = true; pickerType = 1" :rules="[{ required: true, message: '类型不能为空' }]"  is-link/>
              <van-field v-model="headData.momwarehousename" label="仓库" name="momwarehousename" placeholder="仓库" readonly 
              @click="showPicker = true; pickerType = 2"   is-link/>
              <van-field v-model="headData.userName" label="申请人" name="userName" placeholder="申请人" readonly />
              <van-field v-model="headData.teamGroup" label="班组" name="teamGroup" placeholder="班组" readonly />
              <van-field v-model="headData.momNotes" label="备注" name="momNotes" placeholder="备注" />
            </van-cell-group>
            <!-- 分割线 -->
            <van-sticky :offset-top="0">
              <van-row align="center" style="background-color: #eff2f5ef;">
                <van-col span="12"><van-divider content-position="center"
                    :style="{ color: '#1989fa', borderColor: '#1989fa', padding: '0 16px' }">物料信息</van-divider></van-col>
                <van-col span="6"><van-button @click="goHome" icon="notes-o" type="primary"
                      size="small">查看记录</van-button></van-col>
                <van-col span="6"><van-button @click="showAdd" icon="plus" type="primary"
                    size="small">选择物料</van-button></van-col>
              </van-row>
            </van-sticky>
            <!-- 主列表 -->
            <FormCard :Data="listData" :field-conf="fieldConf" :column="2" :show-close="true"
              :card-class-name="showCard">
            </FormCard>

            <div style="margin: 16px;">
              <van-button round block type="primary" native-type="submit">
                提交
              </van-button>
            </div>
          </van-form>
        </div>
      </div>
      <van-back-top bottom="0.5rem" />
    </main>

    <van-popup v-model:show="showPicker" position="bottom">
      <!-- 类型 -->
      <van-picker :columns="typeOpt" @confirm="onConfirm" @cancel="showPicker = false"
        :columns-field-names="{ text: 'label', value: 'value' }" v-if="pickerType === 1"/>
      <!-- 仓库 -->
      <van-picker :columns="cangkuOpt" @confirm="onConfirm" @cancel="showPicker = false"
        :columns-field-names="{ text: 'momWarehouseName', value: 'id' }" v-if="pickerType === 2" />

    </van-popup>
    <AddMaterial ref="ADD" @submit="Add"></AddMaterial>
  </div>
</template>

<script setup lang="ts">
import { $get, $post } from "@/utils/request";
import { ElLoadingService, ElMessage, ElNotification } from "element-plus";
import { ref, reactive, onMounted } from "vue";
import { parseTime } from "@/utils/tool";
import FormCard from "@/components/FormCard.vue";
import AddMaterial from "./component/AddMaterial.vue";
import router from "@/router";
import { useUserStore } from "@/stores/user";

const userStore = useUserStore();

const ADD = ref();
/* ✨ 变量 */

const showPicker = ref(false);

const typeOpt = [
  { label: '工具工装', value: 0 },
  { label: '劳保', value: 1 },
]
const pickerType = ref(1);
// 基础信息
const headData = reactive<{ [x: string]: any }>({
  "ID": "",//
  "codeNumber": "",//单据编号
  "ckID": "",//仓库ID
  "ckName": "",//
  "shopId": "",//车间ID
  "momTypeNew": 0,// 类型
  "momTypeNewName":"工具工装",// 类型名称
  "userId": "",//
  "userName": "",//
  "momNotes": "",//备注
  "momdocumenttime": "",
  "ckId": "",//仓库ID
  "momwarehousename": "",//仓库名称
  "childList": [
    //   {
    //       "momNumber": 0, //入库数量
    //       "wlID": "",//
    //       "kqID": "",//库区ID
    //       "hwID": "",//
    //       "momNotes": "",//
    //       "kcId": "",//
    //       "momReturnTime": "",//预计还回时间
    //       "momApplicationReason": "",//申领原因
    //       "momApplicant": "",//
    //       "teamGroup": ""
    //  }
  ]
})
const cangkuOpt = ref<any[]>([]);//仓库选项
let listData = ref<any[]>([
])
// 卡片字段
let fieldConf = [{
  label: "物料名称:",
  prop: "mommaterialname",
}, {
  label: "编码:",
  prop: "mommaterialcode",
}, {
  label: "类型:",
  prop: "mommaterialtype",
}, {
  label: "分类:",
  prop: "momtype",
}, {
  label: "型号:",
  prop: "mommodelnumber",
}, {
  label: "单位:",
  prop: "momunit",
},{
  label: "可用库存:",
  prop: "momphysicalinventory",
}, {
  label: "数量:",
  prop: "momNumber",
  type: 'number',
  },]

/* ✨ 弹窗选择器 */


/* ✨ 函数 */
// 新增
function showAdd() {
  ADD.value.initData(listData.value,headData.momTypeNew,headData.ckId);
}
// 返回主页
function goHome() { 
  router.push({ name: "jieyongTool101", query:{tabs: "0"} });
}
// 确认新增
function Add(arr: any[]) {
  listData.value = arr;
  listData.value.forEach(v => {
    v.hwID = v.hwid;
    v.kqID = v.momreservoirareaid;
    v.wlID = v.jid;  
    v.kcId = v.kid;
    v.momNumber = "";
  });
}
// 提交
function submitForm() {
  const arr = listData.value.filter(item => item.check);//过滤被叉掉的数据
  if (arr.length === 0) {
    ElMessage.warning('请选择物料！');
    return;
  }
  let msg = '';
  let flag = arr.some((item, index) => {
    if (isNaN(item.momNumber) || item.momNumber < 1) {
      msg = `第${index + 1}行数量填写错误！`
      return true;
    }
    if (item.momNumber > item.momphysicalinventory) {
      msg = `第${index + 1}行数量超出库存！`
      return true;
    }
    item.momApplicant = headData.userName;
    item.teamGroup = headData.teamGroup;
    headData.shopId = item.cjId;
  })
  if (flag) {
    ElMessage.warning(msg);
  } else {
    let body: any = {};
    Object.assign(body, headData);
    body.childList = arr;
    body.ckID = arr[0].momwarehouseid;
    $post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/saveDCKDataApp", body).then((res) => {
      if (res.code == 200) {
        let msg = "提交成功";
        ElNotification.success({
          title: "提示",
          message: msg,
          duration: 4000
        });
        router.push({ name: "jieyongTool101" });
      }
    })
  }
}
// 初始化
function initData() {
  ElLoadingService({ text: "加载中，请稍候..." });
  $get('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCKInfo', {}, false).then((res) => {
    if (!res.data) {
      ElMessage.error("未绑定人员辅助信息仓库权限！");
      router.go(-1);
    }
    cangkuOpt.value = res.data;
    headData.ckID = res.data[0].id;
    if (!headData.ckId && cangkuOpt.value.length!==0) {
      headData.ckId = cangkuOpt.value[0]["id"];
      headData.momwarehousename = cangkuOpt.value[0]["momWarehouseName"];
    }
  }).then(() => {
    headData.momdocumenttime = parseTime(new Date(), '{y}/{m}/{d} {h}:{i}:{s}');
    headData.userId = userStore.userInfo.id;
    headData.userName = userStore.userInfo.name;
    headData.teamGroup = userStore.teamList[0]?.momteamname || '';
    $post('/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getCodeNumber', {
      "beID": "ac8b8589-df7e-4c88-9806-ff966322d179",
      "beFieldLabel": "MomNumber",
      "defaultCodeRuleId": "eca38800-a436-486e-a8a6-28c7ff7abbc6"
    }).then((res: any) => {
      headData.codeNumber = res.result.momCode;
    });
  });
}

/* ✨ 默认执行函数 */
const onFailed = (errorInfo: any) => {
  console.log('failed', errorInfo);
};

function onConfirm(e: any) {
  showPicker.value = false;
  switch (pickerType.value) {
    case 1:
      headData.momTypeNew = e.selectedOptions[0]["value"];
      headData.momTypeNewName = e.selectedOptions[0]["label"];
      break;
    case 2:
      headData.ckId = e.selectedOptions[0]["id"];
      headData.momwarehousename = e.selectedOptions[0]["momwarehousename"];
      break;
  }
}

const showCard = function (row: any) {
  if (Object.prototype.hasOwnProperty.call(row, 'check') && row.check === false) {
    return 'close-anima';
  }
  return ''
}

onMounted(() => {
  initData();
})
</script>

<style scoped>
.el-tab-pane {
  padding-top: 10px;
}
</style>