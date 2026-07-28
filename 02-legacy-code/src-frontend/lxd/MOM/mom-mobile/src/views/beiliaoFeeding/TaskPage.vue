<template>
  <div class="mobileForm fx-col">
    <!-- 表单 -->
    <el-form :model="formData" label-width="0.7rem" ref="DataForm">
      <el-divider>
        <b>上料信息</b>
      </el-divider>
      <el-form-item label="工号" class="just-label">
        <el-input v-model="formData.momjobnumber" placeholder="工号" readonly>
        </el-input>
      </el-form-item>
      <el-form-item label="部件图号" class="just-label">
        <el-input v-model="formData.mompartdrawno" placeholder="部件图号" readonly>
        </el-input>
      </el-form-item>
      <el-form-item label="长度" class="just-label" prop="momlength">
        <el-select v-model="formData.momlength" placeholder="长度" @change="handleLengthChange">
          <el-option v-for="item in lengthOpt" :label="item.momlength" :value="item.momlength"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="材质" class="just-label" prop="mommaterialquality">
        <el-select v-model="formData.mommaterialquality" placeholder="材质" @change="handleMaterialChange">
          <el-option v-for="item in MaterialOpt" :label="item.mommaterialquality"
            :value="item.mommaterialquality"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="规格" class="just-label" prop="specifications">
        <el-select v-model="formData.specifications" placeholder="规格" @change="handleSpecifChange" value-key="momspecifications">
          <el-option v-for="item in SpecificatOpt" :label="item.momspecifications"
            :value="item"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="可上料数" class="just-label" prop="momqty">
        <el-input v-model="formData.momqty" :disabled="true" placeholder="库存数量" type="number">
        </el-input>
      </el-form-item>
      <el-form-item label="数量" class="just-label" prop="momfeedingqty">
        <el-input v-model="formData.momfeedingqty" placeholder="数量" type="number" @change="handleNumberChange">
        </el-input>
      </el-form-item>
      <el-form-item label="捆件号" class="just-label" prop="momBundleNo">
        <el-input v-model="formData.momBundleNo" placeholder="捆件号">
          <template #append>
            <el-icon @click="openCamera" style="color:#409eff ;">
              <FullScreen />
            </el-icon>
          </template>
        </el-input>
      </el-form-item>
      <el-form-item label="上料产线" class="just-label" prop="productionline">
        <el-select v-model="formData.productionline" placeholder="产线" @change="handleLinesChange" value-key="momproductionline">
          <el-option v-for="item in LinesOpt" :label="item.momproductionlinename" :value="item"></el-option>
        </el-select>
      </el-form-item>
    </el-form>

    <!-- 底部按钮 -->
    <el-row justify="space-around" class="btn-group">
      <el-button type="primary" @click="submitForm" size="large" style="width: 45%;" :disabled="btnAble"
        :loading="btnLoading">确认上料</el-button>
    </el-row>
    <!-- 扫描 -->

  </div>
</template>
<script setup lang="ts">
import { computed, onMounted, reactive, ref, } from "vue";
import { useRouter } from 'vue-router'
import { $get, $post } from "@/utils/request";
import { ElMessage } from "element-plus";
import { scanQRCode } from "@/utils/tool";
const router = useRouter()
const DataForm = ref();

//上一个页面的传参
let routeQuery = reactive({
  momjobnumber: "",//工号
  mompartdrawno: "",//部件图号
})
let formData = reactive({
  momjobnumber: '',//工号
  mompartdrawno: '',//部件图号
  momlength: '',//长度
  mommaterialquality: '',//材质
  momspecifications: '',//规格
  specifications: '',//规格选项
  momBundleNo: '',//捆件号
  productionline: {},//产线选项
  momproductionline: '',//产线id
  momproductionlinename: '',//产线name
  momfeedingqty: "",//上料数量
  momqty: "",//库存数量
})
let btnLoading = ref(false);

//长度下拉
let lengthOpt = ref<any[]>([]);
//材质下拉
let MaterialOpt = ref<any[]>([]);
//规格下拉
let SpecificatOpt = ref<any[]>([]);
//产线下拉
let LinesOpt = ref<any[]>([]);

// 按钮禁用
let btnAble = computed(() => {
  return formData.momproductionline == ""
})
/* ✨ 函数 */
// 查长度
function getLengthData() {
  const { momjobnumber, mompartdrawno } = routeQuery;
  $post('/api/dgmompt/dgmomgl/v1.0/StockFeeding/getLengthData', { momjobnumber, mompartdrawno }, false).then((res) => {
    if (res.status == 200 && res.data) {
      lengthOpt.value = res.data;
    } else {
      ElMessage.error('长度查询出错，返回' + res.data)
    }
  })
}
// 选择长度
function handleLengthChange() {
  formData.mommaterialquality = "";
  formData.momspecifications = "";
  formData.momqty = "";
  formData.specifications = "";
  getMaterialData();
}
// 查材质
function getMaterialData() {
  const { momjobnumber, mompartdrawno } = routeQuery;
  $post('/api/dgmompt/dgmomgl/v1.0/StockFeeding/getMaterialQualityData/', {
    momjobnumber, mompartdrawno,
    momlength: formData.momlength,
  }).then((res) => {
    if (res.status == 200 && res.data) {
      MaterialOpt.value = res.data;
    } else {
      ElMessage.error('材质查询出错，返回' + res.data)
    }
  })
}
// 选择材质
function handleMaterialChange() {
  formData.momspecifications = "";
  formData.momqty = "";
  formData.specifications = "";
  getSpecificationsData();
}
// 选择规格
function handleSpecifChange(val:any){
  formData.momspecifications = val.momspecifications;
  formData.momqty = val.momqty;
}
// 查规格
function getSpecificationsData() {
  const { momjobnumber, mompartdrawno } = routeQuery;
  $post(`/api/dgmompt/dgmomgl/v1.0/StockFeeding/getSpecificationsData`, {
    momjobnumber, mompartdrawno,
    momlength: formData.momlength,
    mommaterialquality: formData.mommaterialquality,
  }).then((res) => {
    if (res.status == 200 && res.data) {
      SpecificatOpt.value = res.data;
    } else {
      ElMessage.error('规格查询出错，返回' + res.data)
    }
  })
}
// 查产线
function getLinesData() {
  $get('/api/dgmompt/dgmomgl/v1.0/StockFeeding/getProductionLines', {}).then((res) => {
    if (res.status == 200 && res.data) {
      LinesOpt.value = res.data;
    } else {
      ElMessage.error('产线查询出错，返回' + res.data)
    }
  })
}
// 选择产线
function handleLinesChange(val: { momproductionline: string; momproductionlinename: string; }) {
  formData.momproductionline = val.momproductionline;
  formData.momproductionlinename = val.momproductionlinename;
}

// 数量改变
function handleNumberChange(val:number) {
  if (val>Number(formData.momqty)) {
    formData.momfeedingqty=''+formData.momqty;
  }
  if(val<=0){
    formData.momfeedingqty='1';
  }
}

// 扫码成功回调
async function decodedCode(decodedText: any, decodedResult: any) {
  formData.momBundleNo = decodedText;
  $get(`/api/dgmompt/dgmomgl/v1.0/StockFeeding/getStockFeedingDetailData/${decodedText}`,{}).then((res)=>{
    formData.momfeedingqty = res.data.momqty;
    formData.momspecifications = res.data.momspecifications;
    formData.mommaterialquality = res.data.mommaterialquality;
    formData.momlength = res.data.momlength;
  })
}
// 打开扫码
function openCamera() {
  scanQRCode().subscribe(decodedCode);
}

// 报工
async function submitForm() {
  let query = formData;
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/StockFeeding/saveFeeding', query);
  if (res.status === 200) {
    ElMessage.success('成功');
    if (formData.momqty == formData.momfeedingqty) {
      router.push({name:"beiliaoHome"});
    } else {
      DataForm.value.resetFields();
      getLengthData();
    }
  }
}

/* ✨默认执行函数  */
onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery, params);
    formData.momjobnumber = routeQuery.momjobnumber;
    formData.mompartdrawno = routeQuery.mompartdrawno;
  }
  getLengthData();
  getLinesData();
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
  padding-bottom: 100px;
}

.el-select {
  width: 100%;
}

.el-form-item {
  width: 100%;
  border-bottom: 1px solid #ebedf0;
  margin: 0;
  padding: 9px 0;
}

.el-form {
  padding: 10px;
  margin: 10px;
  border-radius: 10px;
  background-color: #fff;
  border: 1px solid #ebedf0;
}

.qr-list {
  padding: 14px 0;
  border-bottom: 1px #ededed solid;
  width: 80%;
}
</style>
