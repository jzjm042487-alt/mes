<template>
  <div class="mobileForm fx-col">                                                                                                                                                                                                                                                                                                                                                                                    
    <!-- 表单 -->
    <el-row class="form-title">
      <el-col :span="12"><span>计划数：</span><b class="num">{{ routeQuery.momplanquantity }}</b></el-col>
      <el-col :span="12">完成数：<b class="num">{{ routeQuery.momcompletedquantity }}</b></el-col>
    </el-row>
    <div style="padding: 0px 20px 10px 20px ; ">
      <!-- col1 -->
      <el-row :gutter="15">
        <el-col :span="12">
          <el-input v-model="formData.id" @keyup.enter="loadData" placeholder="管屏二维码">
            <template #append>
              <el-icon @click="openCamera" style="color:#409eff ;">
                <FullScreen />
              </el-icon>
            </template>
          </el-input>
        </el-col>
        <el-col :span="12">
          <div style="position: relative;" class="filter-item">
            <el-select v-model="routeQuery.componentno" placeholder="零件图号" @change="handleComNoChange">
              <el-option v-for="item in componentNoOpt" :label="item.mompartdrawingnumber + '/' + item.nos"
                :value="item.id"></el-option>
            </el-select>
          </div>
        </el-col>
      </el-row>
    </div>
    <el-divider>
      <b>管屏信息</b>
    </el-divider>
    <el-descriptions class="form-card" border :column="2">
      <el-descriptions-item label="项目名称:" span="2">{{ formData.projectname }}</el-descriptions-item>
      <el-descriptions-item label="工号:" span="2">{{ formData.jobnumber }}</el-descriptions-item>
      <el-descriptions-item label="部件图号:" span="2">{{ formData.partno }}</el-descriptions-item>
      <el-descriptions-item label="部件名称:" span="2">{{ formData.partname }}</el-descriptions-item>
      <el-descriptions-item label="零件图号:" span="2">{{ formData.componentno }}</el-descriptions-item>
      <el-descriptions-item label="零件名称:" span="2">{{ formData.componentname }}</el-descriptions-item>
      <el-descriptions-item label="管屏号:" span="2">{{ formData.guanpin }}</el-descriptions-item>
      <el-descriptions-item label="批次号:" span="2">{{ formData.nos }}</el-descriptions-item>
      <el-descriptions-item label="状态:" span="2">{{ formData.status }}</el-descriptions-item>

      <el-descriptions-item label="管子规格:" span="2">{{ formData.PipeSpec }}</el-descriptions-item>
      <el-descriptions-item label="弯管半径:" span="2">{{ formData.momR }}</el-descriptions-item>

      <el-descriptions-item label="水温:" span="2">{{ tqForm.momWaterTemperature }}</el-descriptions-item>
      <el-descriptions-item label="保温时间:" span="2">{{ tqForm.momHoldingTime }}</el-descriptions-item>
      <el-descriptions-item label="实验压力:" span="2">{{ tqForm.momTestPressure }}</el-descriptions-item>
      <el-descriptions-item label="工作压力:" span="2">{{ tqForm.momWorkPressure }}</el-descriptions-item>

      <el-descriptions-item label="通球计算结果:" span="2">
        <div v-for="(item,index) in tqForm.result" :key="index">
          <p class="mrl mtb">{{ item.mrl }}</p>
          <p class="mrl" v-for="str in item.result">{{ str }}</p>
        </div>
      </el-descriptions-item>

    </el-descriptions>
    <el-divider><b style="color: #1989fa;">报工记录</b></el-divider>

    <div class="fx-col list-box">
      <ListCard :field-conf="fieldConf" :Data="listData" :column="2" :card-class-name="() => 'slotBtm'">
        <template #default="{ row }">
          <div style="padding-bottom: 7px;">
            <el-button type="primary" @click="revokeReport(row)">撤回</el-button>
          </div>
        </template>
      </ListCard>
    </div>
    <!-- 底部按钮 -->
    <el-row justify="space-around" class="btn-group">
      <el-button type="primary" @click="openDrawer" size="large" style="width: 90%;">报 工</el-button>
    </el-row>
    <!-- 扫描 -->
    <!-- 弹窗 -->
    <UserSelect :show="drawer" @close="drawer = false" @refresh="loadData" @submit="submitForm">
    </UserSelect>
  </div>
</template>
<script setup lang="ts">
import { onMounted, reactive, ref, } from "vue";
import { $get, $post } from "@/utils/request";
import { ElMessage } from "element-plus";
import UserSelect from "./component/addUser.vue";
import { scanQRCode } from "@/utils/tool";
import ListCard from "@/components/listCard.vue";


//上一个页面的传参
let routeQuery = reactive({
  id: "",


  momplanquantity: "",//需求数量
  momcompletedquantity: "",//完成数量
  jobnumber: "",//工号
  partno: "",//部件图号
  componentno: "",//零件图号
})
let formData = reactive({
  id: '',
  jid: "",
  projectname: '',//项目名称
  jobnumber: '',//工号
  partname: '',//部件名称
  partno: '',//部件图号
  componentno: '',//零件图号
  componentname: '',//零件名称
  guanpin: '',//管屏号
  nos: '',//批次号
  momlength: '',//长度
  status: '',//状态
  formid: '',//表单id
  PipeSpec: '',//管子规格
  momR: '',//弯管半径
  eid: '',
  momCompBatchOrderId: '',
})
// 通球信息
const tqForm = reactive<any>({
  momWaterTemperature: '',//水温
  momTestPressure: '',//试验压力
  momHoldingTime: '',//保持时间
  momWorkPressure: '',//工作压力
  result: [],//计算结果
})
// 弹窗
let drawer = ref(false);

//零件号列表
let componentNoOpt = ref<any[]>([]);

const listData = ref([]);
// 卡片字段
const fieldConf = [{
  label: '零件图号:',
  prop: 'componentdrawingnumber',
},{
  label: '批次号:',
  prop: 'mombatno',
},  {
  label: '报工人:',
  prop: 'reporter',
}, {
  label: '报工时间:',
  prop: 'reporttime',
  format: (val: any) => {
    return val.substr(0, 10);
  }
}, {
  label: '报工占比:',
  prop: 'reportproportion',
  format: (val: any) => {
    const arr = val.split(';');
    arr.forEach((item: any, index: number) => {
      arr[index] = item * 100 + '%';
    });
    return arr.join(';');
  }
}, ]

/* ✨ 函数 */
// 查零件图号
function getComponentData() {
  $get(`/api/dgmompt/dgmomgl/v1.0/teamPlan/getCompNoData/${encodeURIComponent(routeQuery.jobnumber)}/${routeQuery.partno}/1`, {}, false).then((res) => {
    if (res.data) {
      componentNoOpt.value = res.data;
    } else {
      ElMessage.error('零件号查询出错，返回' + res.data)
    }
  })
}
// 查询通球信息
function getTqData() { 
  $post(`/api/dgmompt/dgmomgl/v1.0/piggingDataService/queryData`, {
      momJobNumber: formData.jobnumber,
      momPartDrawNo: formData.partno,
  }, false).then((res) => {
    if (res.data && res.data.length > 0) {
      const data = res.data[0];
      tqForm.momWaterTemperature =data.momWaterTemperature;
      tqForm.momTestPressure = data.momTestPressure;
      tqForm.momHoldingTime = data.momHoldingTime;
      tqForm.momWorkPressure = data.momWorkPressure;
      tqForm.result = [];
      data.materialSpes.forEach((item: any) => {
        const mrl = `弯管半径：${item.momBendRadius} 外径：${item.momPipeNominalDw} 壁厚：${item.momPipeNominalThick}`;
        const result:any[] = [];
          item.piggingDetails.forEach((t: any) => {
            let str = t.momResult + " " +t.momSelectBall;
            if (str.includes('弯管')) {
              str = "R" + item.momBendRadius + " " + str;
            }
            result.push(str);
          })
          let obj = { mrl: mrl, result };
          tqForm.result.push(obj);
        }
      )
    }
  })
}
// 选择零件图号
function handleComNoChange(id: any) {
  formData.id = id;
  loadData();
}

// 加载管屏信息
async function loadData() {
  let query = {
    workInProgressId: formData.id,
    jobnumber: routeQuery.jobnumber,
    partno: routeQuery.partno,
    momtype: 1,
  };
  await $post('/api/dgmompt/dgmomgl/v1.0/teamPlan/selectDataById', query).catch((err) => {
    formData.jobnumber = "";
    formData.projectname = "";
    formData.componentno = "";
    formData.componentname = "";
    formData.partno = "";
    formData.partname = "";
    formData.nos = "";
    formData.momlength = "";
    formData.jid = "";
    formData.eid = "";
    formData.momCompBatchOrderId = ""; 

    formData.guanpin = "";
    formData.status = '';
  }).then((res) => {
    if (res.status === 200) {
      formData.jobnumber = res.data.momjobnumber;
      formData.projectname = res.data.projectname;
      formData.componentno = res.data.mompartdrawingnumber;
      formData.componentname = res.data.componentdrawingname;
      formData.partno = res.data.momcomponentdrawingno;
      formData.partname = res.data.partsdrawingname;
      formData.nos = res.data.nos;
      formData.momlength = res.data.momlength;
      formData.jid = res.data.jid;
      formData.formid = res.formid;
      formData.eid = res.data.eid;
      formData.momCompBatchOrderId = res.data.momCompBatchOrderId;

      formData.guanpin = formData.componentno;
      formData.status = '可水压';
    }
    loadPipeSpec();
    getR();
  });

}

// 加载管子规格
function loadPipeSpec() { 
  $post("/api/dgmompt/dgmomgl/v1.0/piggingDataService/getTubeSpecData", {
    "momPartNumber": formData.partno,
    "momComponentNumber": formData.componentno,
    "momJobNumber":  formData.jobnumber
  }).then((res) => {
    if (res.status === 200) {
      formData.PipeSpec = res.data.map((item:any) => item.momSpecification).join('; ');
    }
  })
}

// 扫码成功回调
function decodedCode(decodedText: any, decodedResult: any) {
  formData.id = decodedText;
  loadData();
}
// 打开扫码
function openCamera() {
  scanQRCode().subscribe(decodedCode);
}
// 查询报工记录
function loadReportData() {
  $get(`/api/dgmompt/dgmomgl/v1.0/teamPlan/getBGJLData/${encodeURIComponent(routeQuery.jobnumber)}/${formData.partno}`,{}).then((res) => {
    if (res.status === 200) {
      listData.value = res.data||[];
    }
  })
}
// 查询弯管半径
function getR() { 
  $post("/api/dgmompt/dgmomgl/v1.0/piggingDataService/getBendRadiusData", {
    "momPartNumber": formData.partno,
    "momComponentNumber": formData.componentno,
    "momJobNumber":  formData.jobnumber
  }).then((res) => {
    const data = res.data || [];
    
    formData.momR = data.map((item: any) => item.momBendingRadius ).join('; ');
  })
}
// 撤回报工
function revokeReport(row:any) {
  $post(`/api/dgmompt/dgmomgl/v1.0/teamPlan/revoke/${row.id}`, {})
   .then((res) => {
      if (res.status === 200) {
        ElMessage.success('撤回成功');
        loadReportData();
      }
    })
}
// 打开弹窗
function openDrawer() {
  if (!formData.componentno) {
    ElMessage.warning('请先获取管屏信息');
    return;
  }
  drawer.value = true;
}

// 报工
async function submitForm(data: any[]) {
  if (formData.id == "" || formData.partno == "" || formData.jobnumber == "" || formData.componentno == "") {
    return ElMessage.warning('请填写完所有信息');
  }
  let query = {
    workInProgressId: formData.id,
    jobnumber: routeQuery.jobnumber,
    partno: routeQuery.partno,
    componentno: formData.componentno,
    eid: formData.eid,
    jid: formData.jid,
    momCompBatchOrderId: formData.momCompBatchOrderId,
    id: formData.jid,
    momtype: 1,
    nos: formData.nos,
    momlength: formData.momlength,
    collaborator: data.map((item) => item.userId),
    reportProportion: data.map((item) => item.momNumber/100),
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/teamPlan/reportingWork', query);
  if (res.status === 200) {
    ElMessage.success('报工成功')
    setTimeout(() => {
      window.location.href = `/clf/mobile/index.html#/Qualitytesting_ZLJC103?gh=${encodeURIComponent(routeQuery.jobnumber)}&formName=${encodeURIComponent("103分厂管子水压和通球记录")}&luciflag=101&bjth=${routeQuery.partno}&gpth=${formData.componentno}&waterpressure=true&checkedassemblyBatchNoList=${encodeURIComponent(JSON.stringify([formData.nos]))}`;
    }, 600);
  }
}

/* ✨默认执行函数  */
onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery, params);
    formData.partno = routeQuery.partno;
    formData.jobnumber = routeQuery.jobnumber;
  }
  getComponentData();
  loadReportData();
  getTqData();
})
</script>

<style scoped>
.btn-group {
  width: 100%;
  position: fixed;
  bottom: 0;
  left: 0;
  padding: 10px 0;
  background-color: #fff;
}

.mobileForm {
  position: relative;
  overflow: auto;
  background-color: #fff;
}

.form-title {
  height: 50px;
  line-height: 50px;
}

.form-title {
  font-size: 16px;
}

.form-title .num {
  font-size: 20px;
}

.form-card {
  padding: 20px 20px 10px 20px;
}

.mrl,.mtb{
  padding: 0;
  margin: 0 0 3px 0;
}
.mtb{
  color: red;
}
.list-box{
  min-height: 450px;
}
</style>
