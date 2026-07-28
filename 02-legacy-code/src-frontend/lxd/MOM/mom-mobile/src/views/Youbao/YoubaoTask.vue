<template>
  <div class="mobileForm fx-col">
    <!-- 表单 -->
    <el-row class="form-title">
      <el-col :span="12">计划数：<b class="num">{{ routeQuery.momplanquantity }}</b></el-col>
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
    </el-descriptions>
    <!-- 底部按钮 -->
    <el-row justify="space-around" class="btn-group">
      <el-button type="primary" @click="drawer = true" size="large" style="width: 45%;">报 工</el-button>
    </el-row>
    <!-- 扫描 -->

    <!-- 弹窗 -->
    <UserSelect :show="drawer" @close="drawer = false" @refresh="loadData" @submit="submitForm">
    </UserSelect>
  </div>
</template>
<script setup lang="ts">
import { onMounted, reactive, ref, } from "vue";
import { useRouter } from 'vue-router'
import { $get, $post } from "@/utils/request";
import UserSelect from "@/components/addUser.vue";
import { ElMessage } from "element-plus";
import { scanQRCode } from "@/utils/tool";
const router = useRouter()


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
  projectname: '',//项目名称
  jid: "",
  jobnumber: '',//工号
  partname: '',//部件名称
  partno: '',//部件图号
  componentno: '',//零件图号
  componentname: '',//零件名称
  guanpin: '',//管屏号
  status: '',//状态
  nos: '',//批次号
  momlength: '',//长度
  eid: '',
  momCompBatchOrderId: '',
})

//零件号列表
let componentNoOpt = ref<any[]>([]);
// 弹窗
let drawer = ref(false);


/* ✨ 函数 */
// 查零件图号
function getComponentData() {
  $get(`/api/dgmompt/dgmomgl/v1.0/teamPlan/getCompNoData/${encodeURIComponent(routeQuery.jobnumber)}/${routeQuery.partno}/2`, {}, false).then((res) => {
    if (res.data) {
      componentNoOpt.value = res.data;
    } else {
      ElMessage.error('零件图号查询出错，返回' + res.data)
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
    momtype: 2,
  };
  await $post('/api/dgmompt/dgmomgl/v1.0/teamPlan/selectDataById', query).catch((err) => {
    {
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
    }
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
      formData.eid = res.data.eid;
      formData.momCompBatchOrderId = res.data.momCompBatchOrderId;

      formData.guanpin = formData.componentno;
      formData.status = '可油包';
    }
  });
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
    id: formData.jid,
    eid: formData.eid,
    jid: formData.jid,
    momCompBatchOrderId: formData.momCompBatchOrderId,
    momtype: 2,
    nos: formData.nos,
    momlength: formData.momlength,
    collaborator: data.map((item) => item.id),
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/teamPlan/reportingWork', query);
  if (res.status === 200) {
    ElMessage.success('报工成功')
    router.replace({ path: "/youbao", });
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
})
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
}

.form-title {
  height: 50px;
  line-height: 50px;
  box-shadow: var(--el-box-shadow-light);
}

.form-title .num {
  font-size: 20px;
}

.form-title {
  font-size: 16px;
}

.form-card {
  padding: 20px 20px 100px 20px;
}

.qr-list {
  padding: 14px 0;
  border-bottom: 1px #ededed solid;
  width: 80%;
}
</style>
