<template>
  <div class="mobileForm fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <div class="head-box">
        <el-icon size="20px" @click="goBack">
          <ArrowLeft />
        </el-icon>
        <span>切法报工</span>
      </div>
    </nav>
    <!-- 表单 -->
    <div style="padding: 0 ;overflow: auto;padding-bottom: 90px;" class="fx-fill">
      <div class="fill-tabs ">
        <div class="el-tab-pane fx-col no-search">
          <!-- 卡片列表 -->
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2">
            <template #default="{ row }">
              <el-table :data="row.arr" size="small" style="padding:0 10px 20px 10px;" border>
                <el-table-column label="长度" prop="len" align="center"></el-table-column>
                <el-table-column label="数量" prop="num" align="center"></el-table-column>
                <el-table-column label="已完成数" prop="redly" align="center"></el-table-column>
              </el-table>
            </template>
            <!-- 表单 -->
            <template #footer>
              <el-form size="large" :model="formData" ref="HeaderSearch" :rules="formRules" label-width="90px"
                label-position="left" class="footer-form">
                <el-form-item label="报工数量:" prop="applicationsnumber" label-width="110px">
                  <el-input v-model="formData.applicationsnumber" placeholder="请输入" type="number"></el-input>
                </el-form-item>
                <el-form-item label="报工数量:" prop="applicationsnumber" label-width="110px">
                  <el-input v-model="formData.applicationsnumber" placeholder="请输入" type="number"></el-input>
                </el-form-item>
              </el-form>
            </template>

          </ListCard>
        </div>
      </div>
    </div>
    <!-- 底部按钮 -->
    <el-row justify="space-around" class="btn-group">
      <el-button type="primary" @click="qrcodeShow = true" size="large" style="width: 35%;">扫码</el-button>
      <el-button type="primary" @click="submitForm" size="large" style="width: 35%;">报工</el-button>
    </el-row>
    <!-- 扫描 -->
    <el-dialog title="扫描" fullscreen v-model="qrcodeShow">
      <div class="section" style="width: 100%; margin: auto;">
        <qrcode-scanner @decodedCode="decodedCode" :flag="qrcodeShow"></qrcode-scanner>
      </div>
      <br>
      <div class="footer" style="margin-bottom: 20px;">结果预览:{{ result || '暂无' }}</div>
    </el-dialog>
  </div>
</template>
<script setup lang="ts">
import ListCard from "@/components/listCard.vue";
import { onMounted, reactive, ref, computed, } from "vue";
import { useRouter } from 'vue-router'
import { ElMessage } from "element-plus";
import qrcodeScanner from "@/components/QrcodeReader.vue";
const router = useRouter()


let routeQuery = ref({ momlength: '233', specifications: "u3[r23#4yJ", momplannedquantity: 5,/*库存数量*/ arr: [{ len: 244, num: 6, redly: 2 }], momcompletedquantity: 2 /*需求数量*/ }) //上一个页面的传参

// 表单
const HeaderSearch = ref()/* 声明ref DOM */
// 卡片字段
let fieldConf = [
  {
    label: '规格/材质',
    prop: 'specifications',
    format: (val: string) => val === null ? '暂无' : val,
    span: 2
  }, {
    label: '原料长度',
    prop: 'momlength',
    format: (val: string) => val === null ? '暂无' : val
  }, {
    label: '需求数量',
    prop: 'momcompletedquantity'
  },]
// 表单
let formData = reactive({
  applicationsnumber: 0,
})
// 卡片列表
let listData = computed(() => {
  return [routeQuery.value]
})
// 最大值
let numMax = computed(() =>
  routeQuery.value.momplannedquantity - routeQuery.value.momcompletedquantity
)
// 扫码
let result = ref('')
let qrcodeShow = ref(false);
function decodedCode(decodedText: any, decodedResult: any) {
  result.value = decodedText;
  qrcodeShow.value = false;
  console.log('扫描结果=>', result.value);
}

//表单校验规则
const formRules = reactive({
  applicationsnumber: [
    { required: true, message: '请填写数量', trigger: 'blur' },
  ],
})
// 提交
async function submitForm() {
  if (formData.applicationsnumber > numMax.value) {
    ElMessage.warning(`超出报工最大值${numMax.value}`)
    return
  }
  if (formData.applicationsnumber === 0) {
    ElMessage.warning(`报工数不能为零`)
    return
  }
  await HeaderSearch.value.validate(async (valid: boolean, fields: any) => {
    if (valid) {
      ElMessage({
        type: "success",
        message: '报工成功！'
      })
      goBack();
    } else {
      console.log('error submit!', fields)
    }
  })
}
// 返回
function goBack() {
  router.back();
}
// 周期
onMounted(() => {
  if (history.state.params) {
    // 上一个页面的传参方式：router.push({name:'PaoPingTask', state:{params:JSON.stringify(query)}})
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery.value, params);
  }
})
</script>

<style scoped>
.btn-group {
  width: 100%;
  height: 90px;
  position: absolute;
  bottom: 0;
  left: 0;
  padding-top: 20px;
  padding-bottom: 25px;
  border-top: 1px solid rgba(57, 66, 100, .08);
}

.mobileForm {
  position: relative;
  height: 100%;
  overflow: auto;
  background-color: #fff;
}

.header-search {
  padding-bottom: 10px;
}

.head-box {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 500;
  max-width: 100%;
  white-space: nowrap;
  text-overflow: ellipsis;
  color: #333;
  font-size: 17px;
}

.head-box::after {
  content: '';
}
.footer-form{
  box-shadow: var(--el-box-shadow-light);
  background-color: #fff;
  margin:20px 10px;
  padding: 20px 10px;
  border-radius: 10px;
  min-height: 450px;
}
.el-form-item{
  padding-bottom: 11px;
  border-bottom: 1px solid rgba(57, 66, 100, .08);
}
</style>
