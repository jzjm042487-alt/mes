<template>
  <div class="mobileForm fx-col">
    <!-- 表单 -->
    <el-form :model="formData" label-width="0.7rem">
      <el-divider>
        <b>管圈信息</b>
      </el-divider>
      <el-form-item label="管圈条码" class="just-label">
        <el-input v-model="formData.barcode" @keyup.enter="decodedCode(formData.barcode)" placeholder="管圈条码">
          <template #append>
            <el-icon @click="openCamera" style="color:#409eff ;">
              <FullScreen />
            </el-icon>
          </template>
        </el-input>
      </el-form-item>
      <el-form-item label="工号" class="just-label">
        <el-input v-model="formData.momJobNumber" placeholder="工号" readonly>
        </el-input>
      </el-form-item>
      <el-form-item label="部件图号" class="just-label">
        <el-input v-model="formData.momPartDrawingNo" placeholder="部件图号" readonly>
        </el-input>
      </el-form-item>
      <el-form-item label="零件图号" class="just-label">
        <el-input v-model="formData.momComponentDrawingNo" placeholder="零件图号" readonly>
        </el-input>
      </el-form-item>
      <el-form-item label="NO号" class="just-label">
        <el-input v-model="formData.momNoNumber" placeholder="NO号" readonly>
        </el-input>
      </el-form-item>
      <el-form-item label="探伤时间" class="just-label">
        <el-input v-model="formData.momDetectionTime" placeholder="探伤时间" readonly>
        </el-input>
      </el-form-item>
      <el-form-item label="探伤结果" class="just-label">
        <el-input v-model="formData.DetectionStatus" placeholder="探伤结果" readonly>
        </el-input>
      </el-form-item>
      <el-form-item label="通球人员" class="just-label">
        <el-input v-model="formData.momPiggingUserName" placeholder="通球人员选择" readonly @click="userDrawer=true;" suffix-icon="ArrowDown" >
        </el-input>
      </el-form-item>
      <el-form-item label="通球结果" class="just-label">
        <el-select v-model="formData.momPiggingResult" placeholder="通球结果">
          <el-option label="合格" :value="0"></el-option>
          <el-option label="不合格" :value="1"></el-option>
        </el-select>
      </el-form-item>
    </el-form>

    <!-- 底部按钮 -->
    <el-row justify="space-around" class="btn-group">
      <el-button type="primary" @click="submitForm" size="large" style="width: 75%;" :loading="btnLoading">提 交</el-button>
    </el-row>
    <!-- 扫描 -->

    <!-- 人员 -->
    <el-drawer v-model="userDrawer" direction="btt" class="drawer-header" size="60%">
      <van-picker :columns="filteruserOpt" v-model="user"
        :columns-field-names="{ text: 'name', value: 'id' }" @confirm="userConfirm" @cancel="userClose"
        :loading="userLoading" cancel-button-text="清空">
        <template #title>
          <el-input v-model="search" style="width: 200px;" placeholder="搜索"></el-input>
        </template>
      </van-picker>
    </el-drawer>
  </div>
</template>
<script setup lang="ts">
import { computed, onMounted, reactive, ref, } from "vue";
import { useRouter } from 'vue-router'
import { $get, $post } from "@/utils/request";
import { ElMessage } from "element-plus";
import { scanQRCode } from "@/utils/tool";
const router = useRouter()

/* ✨ 变量 */
let formData = reactive<{ [x: string]: any }>({
  barcode: '',// 管圈条码
  momDispatchOrderDetailId: '',//id
  momJobNumber: '',//工号
  momPartDrawingNo: '',//部件图号
  momComponentDrawingNo: '',//零件图号
  momNoNumber: '',//NO号
  momDetectionTime: '',//探伤时间
  DetectionStatus: '',//探伤结果
  momPiggingUser: '',//通球人员id
  momPiggingUserName: '',//通球人员
  momPiggingResult: '',//通球结果  0：合格  1：不合格
})
let btnLoading = ref(false);
let userLoading = ref(false);


// 人员弹窗
let userDrawer = ref(false);
let search = ref('');
let user = ref([]);
let userOpt = ref<any[]>([]);//通球人员列表
// 筛选
let filteruserOpt = computed(() => {
  if (search.value === '') {
    return userOpt.value
  }
  return userOpt.value.filter((item: any) => {
    return item.name.indexOf(search.value) !== -1
  })
})
// 确认
function userConfirm(e: { selectedValues: any ,selectedOptions:Array<any>}) {
  const { selectedOptions} = e;
  formData.momPiggingUser = user.value[0];
  formData.momPiggingUserName = selectedOptions[0]['name'];
  userDrawer.value = false;
  search.value = ''
}
// 取消
function userClose() {
  formData.momPiggingUser = '';
  formData.momPiggingUserName = '';
  userDrawer.value = false;
}

/* ✨ 函数 */

// 扫码成功回调
async function decodedCode(decodedText: any) {
  formData.barcode = decodedText;
  $post(`/api/dgmompt/dgmomgl/v1.0/Material/queryOrderDetailByCode?barcode=${decodedText}`, {}).then((res) => {
    for (const key in formData) {
      if (Object.prototype.hasOwnProperty.call(res.data, key)) {
        formData[key] = res.data[key];
      }
    }
    formData.DetectionStatus = '合格';
    formData.momDispatchOrderDetailId = res.data.id;
  })
}
// 打开扫码
function openCamera() {
  scanQRCode().subscribe(decodedCode);
}

// 报工
async function submitForm() {
  let query = formData;
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/getPiggingReport', query);
  if (res.status === 200) {
    ElMessage.success('成功')
    router.push({ name: 'tongqiuHome' })
  }
}

//加载当前班组
async function loadSelfData() {
  userLoading.value = true;
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getUsers/1/999`, false);
  if (!res.data) {
    ElMessage.error('人员查询出错，返回' + res.data)
  } else if (res.data.length === 0) {
    ElMessage.warning('人员查询返回空数组[]')
  } else if (res.data) {
    userOpt.value = res.data.map((item: any) => {
      return {
        id: item.id,
        name: item.momusername,
        momteamname: item.momteamname,
        teamid: item.teamid,
      }
    });
  }
  userLoading.value = false;
}
/* ✨默认执行函数  */
onMounted(() => {
  loadSelfData();
})

</script>

<style scoped>
.btn-group {
  width: 100%;
  position: absolute;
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
