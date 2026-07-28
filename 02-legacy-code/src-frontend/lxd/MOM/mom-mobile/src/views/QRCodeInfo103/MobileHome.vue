<template>
  <div class="body-bg fx-col" id="wanguan103">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs no-search">
        <!-- 1 焊缝信息 2 转运信息 3 自动焊信息 -->
      <el-tabs v-model="activeTab" class="fill-tabs" @tab-change="tabChange" stretch style="height: 100%;">
        <el-tab-pane label="焊缝信息" class="fx-col" name="0">
          <el-row :gutter="15" style="padding: 10px;">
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
          <el-collapse v-model="activeNames">
            <el-collapse-item title="条码信息" name="0" style="padding:0 10px;">
              <el-descriptions :column="1" border  style="padding: 5px 10px;" class="boldfont largefont">
                <el-descriptions-item  label="工号:">{{ formData.momjobnumber }}</el-descriptions-item>
                <el-descriptions-item  label="部件图号:">{{ formData.momcomponentdrawingno }}</el-descriptions-item>
                <el-descriptions-item  label="零件图号:">{{ formData.mompartdrawingnumber }}</el-descriptions-item>
                <el-descriptions-item  label="条码:">{{ formData.momtubecoilcode }}</el-descriptions-item>
                <el-descriptions-item  label="报工人:">{{ formData.momcreateedit_CREATEDBY }}</el-descriptions-item>
                <el-descriptions-item  label="生产产线:">{{ formData.momproductionline }}</el-descriptions-item>
                <el-descriptions-item  label="焊口数:">{{ formData.momweldnumber }}</el-descriptions-item>
                <el-descriptions-item  label="通球状态:">{{ formData.mompassballstatus }}</el-descriptions-item>
                <el-descriptions-item  label="接长形式:" >{{ formData.extensiontype }}</el-descriptions-item>
                <el-descriptions-item  label="报工时间:" >{{ formData.momcreateedit_CREATEDON }}</el-descriptions-item>
              </el-descriptions>
            </el-collapse-item>
          </el-collapse>

          <el-divider><b style="color: #1989fa;">明细</b></el-divider>

          <div class="fx-col fx-fill">
            <listCard :field-conf="fieldConf" :Data="listData" :column="2"></listCard>
          </div>
        </el-tab-pane>

        <el-tab-pane label="转运信息" class="fx-col" name="1">
          <el-row :gutter="15" style="padding: 10px;">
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
          <div class="fx-col fx-fill">
            <listCard :field-conf="fieldConf2" :Data="transferData" :column="6" :card-class-name="()=>'largefont boldfont'"></listCard>
          </div>
        </el-tab-pane>

        <el-tab-pane label="自动焊信息" class="fx-col" name="2">
          <el-row :gutter="15" style="padding: 10px;">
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
          <el-collapse v-model="activeNames">
            <el-collapse-item title="条码信息" name="2" style="padding:0 10px;">
              <el-descriptions :column="2" border  style="padding: 5px 10px;" class="boldfont largefont">
              <el-descriptions-item  label="工号:" span="2">{{ weldFormData.jobNumber }}</el-descriptions-item>
              <el-descriptions-item  label="部件图号:" span="2">{{ weldFormData.partsDrawingNumber }}</el-descriptions-item>
              <el-descriptions-item  label="零件图号:" span="2">{{ weldFormData.componentDrawingNumber }}</el-descriptions-item>
              <el-descriptions-item  label="批次号:" span="2">{{ weldFormData.batchNo }}</el-descriptions-item>
              <el-descriptions-item  label="零件名称:" span="2">{{ weldFormData.componentDrawingName }}</el-descriptions-item>
              <el-descriptions-item  label="拼屏形式:" span="2">{{ weldFormData.spellingForm }}</el-descriptions-item>
              <el-descriptions-item  label="管子数量:" span="2">{{ weldFormData.tubeNum }}</el-descriptions-item>
              <el-descriptions-item  label="管子长度:" span="2">{{ weldFormData.tubeLength }}</el-descriptions-item>
            </el-descriptions>
            </el-collapse-item>
          </el-collapse>


          <el-divider><b style="color: #1989fa;">明细</b></el-divider>
          <div class="fx-col fx-fill" style="min-height: 500px;">
            <listCard :field-conf="fieldConf3" :Data="weldData" :column="2" :card-class-name="()=>'largefont boldfont'"></listCard>
          </div>
        </el-tab-pane>
      </el-tabs>
         
      </div>
    </main>
  </div>
</template>
<script setup lang="ts">
import { reactive, ref } from 'vue';
import { $get, $post } from '@/utils/request';
import listCard from "@/components/listCard.vue"
import { scanQRCode } from '@/utils/tool';

/* ✨ 常量 */
const formData: any = reactive({
  code: "",
  momjobnumber: "",
  momcomponentdrawingno: "",
  mompartdrawingnumber: "",
  momtubecoilcode: "",
  momcreateedit_CREATEDON: "",
  momcreateedit_CREATEDBY: "",
  momproductionline: "",
  momweldnumber: "",
  mompassballstatus: "",
  extensiontype: "",
  flawdetections:[],
})
const weldFormData: any = reactive({
  code: "",
  jobNumber: "",
  partsDrawingNumber: "",
  componentDrawingNumber: "",
  batchNo: "",
  componentDrawingName: "",
  spellingForm: "",
  tubeNum: "",
  tubeLength: "",
})

/* ✨ 变量 */
const listData = ref([]);
const activeTab = ref('0');
const transferData = ref([]);
const weldData = ref([]);

const activeNames = ref(['0']);

// 卡片字段
const fieldConf = [{
  label: '焊口编号:',
  prop: 'momweldcode',
}, {
  label: '探伤状态:',
  prop: 'scadareport',
}, {
  label: '探伤线:',
  prop: 'momflawdetectionline',
}, {
  label: '探伤时间:',
  prop: 'momflawdetectiontime',
}, {
  label: '探伤人:',
  prop: 'momflawdetectionworker',
}, {
  label: '评片状态:',
  prop: 'taskstatus',
}, {
  label: '返修状态:',
  prop: 'repairstatus',
}, {
  label: '返修次数:',
  prop: 'momrepairfrequency',
}, {
  label: '照片名称:',
  prop: 'imagename',
  span: 2,
}, {
  label: '检验标准:',
  prop: 'qcstandardname',
  span: 2,
}, {
  label: '是否合格:',
  prop: 'qualified',
  html: (val: string) => { if (val === '不合格') { return '<span class="eg">不合格</span>' }; return val }
}, {
  label: '缺陷信息:',
  prop: 'momdefectmessage',
  span: 2,
}, ]

// 卡片字段
let fieldConf2 = [{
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
}, ]

// 卡片字段
let fieldConf3 = [{
  label: '条码:',
  span: 2,
  prop: 'momTubeCoilTopCode'
}, {
  label: '接长形式:',
  span: 2,
  prop: 'momExtensionForm',
},]
/* ✨ 功能函数 */


// 点击tab切换
const tabChange = (tabName: string) => {
  formData.code = "";
  activeNames.value = [tabName];
}

// 打开扫码
function openCamera(type: number) {
  scanQRCode().subscribe(decodedCode);
}
//扫码成功
function decodedCode(code: string) {
  if (typeof code === "string") {
    formData.code = code;
  }
  if(formData.code===""){
    return;
  }
  if (activeTab.value === '0') {
    $get(`/api/dgmompt/dgmomgl/v1.0/MachineWelding/queryIdentifyByCode103/${formData.code}`).then((res) => {
      Object.assign(formData, res.data);
      listData.value = res.data.flawdetections;
    })
  }else if (activeTab.value === '1') {
    $post('/api/dgmompt/dgmomgl/v1.0/turnOverTask/queryZKData',{},{taskId:formData.code}).then((res) => {
      if (res.data&&res.data.length) {
        transferData.value = res.data;
      }
    })
  }else if (activeTab.value === '2') {
    $get('/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/selectDataByCode',{code:formData.code}).then((res) => {
      if (res.data) {
        Object.assign(weldFormData, res.data.dataByCode);
        weldData.value = res.data.dataByCodeDetail;
      }
    })
  }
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
.qualified-eg{
  background-color: #f56c6c;
  border: #f56c6c 1px solid;
  color: #fff;
}
</style>
