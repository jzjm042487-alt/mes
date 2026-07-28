<template>
  <div class="mobileForm fx-col">
    <!-- 表单 -->
    <el-form size="large" :model="formData" ref="HeaderSearch" :rules="formRules"
      style="padding: 0 ;overflow: auto;padding-bottom: 0.75rem;" class="fx-fill" label-width="90px"
      label-position="left">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <div class="qrhead">
            <van-divider content-position="left"
              :style="{ color: '#1989fa', borderColor: '#1989fa', padding: '0 16px' }">管屏信息</van-divider>
          </div>
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" :_show="true">
            <template #footer>
              <el-row class="fx-col" style="margin-top:20px ;">
                <van-sticky :offset-top="0">
                  <van-row align="center" class="qrhead">
                    <van-col span="18"><van-divider content-position="left"
                        :style="{ color: '#1989fa', borderColor: '#1989fa', padding: '0 16px' }">上料信息（点击选择）</van-divider></van-col>
                    <van-col span="6">
                      <el-checkbox v-model="checkAll" border size="small" label="全 选" @change="checkQr"></el-checkbox>
                      <el-button type="danger" @click="deleteQr" size="small" plain>删除选中</el-button>
                    </van-col>
                  </van-row>
                </van-sticky>
                <ListCard :Data="qrListData" :field-conf="qrFieldConf" :column="3" @click-card="selectQr"
                  :card-class-name="QrClass">
                </ListCard>
              </el-row>
            </template>
          </ListCard>
        </div>
      </div>
    </el-form>
    <!-- 底部按钮 -->
    <el-row justify="space-around" class="btn-group">
      <el-button type="primary" icon="CameraFilled" @click="openCamera" size="large" style="width: 35%;"
        :disabled="btnAble">扫描上料</el-button>
      <el-button type="primary" @click="submitForm" size="large" style="width: 35%;" :disabled="btnAble">下一步</el-button>
    </el-row>
    <!-- 扫描 -->

  </div>
</template>
<script setup lang="ts">
import ListCard from "./component/listCard.vue";
import { onMounted, reactive, ref, computed } from "vue";
import { useRouter } from 'vue-router'
import { $post } from "@/utils/request";
import { deepClone, scanQRCode } from "@/utils/tool";
import { ElMessage, ElMessageBox } from "element-plus";
const router = useRouter();


let btnAble = computed(() => {
  return false
})
// 表单
const HeaderSearch = ref()/* 声明ref DOM */
let routeQuery = ref<any>({ length: '', numberofpipes: '', extensionnumber: 0, loadednumber: 0, }) //上一个页面的传参
let formData = reactive({
  applicationsnumber: 0,
})

// 列表
const fieldConf = [
  {
    label: '长度:',
    prop: 'momlength',
    format: (val: string) => val === null ? '暂无' : val
  }, {
    label: '管子数量:',
    prop: 'numberofpipes',
    format: (val: string) => val === null ? '暂无' : val
  }, {
    label: '接长形式:',
    prop: 'extensiontype',
    format: (val: string) => val === null ? '暂无' : val
  }, {
    label: '接长数量:',
    prop: 'momrootnumber',
    format: (val: string) => val === null ? '暂无' : val
  }, {
    label: '已上料数量:',
    prop: 'extensionnumber',
    format: (val: string) => val === null ? '0' : val
  }, {
    label: '是否上料:',
    prop: 'isfeeding',
    format: (val: string) => val ? '是' : '否'
  },]
const qrFieldConf = [
  {
    label: '长度:',
    prop: 'momlength',
  },
  {
    label: '接长形式:',
    prop: 'extensiontype',
    span: 2,
  },
]
let listData = ref([]);
let qrListData = ref<any[]>([]);

let checkAll = ref(false);

// 加载
async function loadData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getAutomaticWeldingWeldingTasks', routeQuery.value)
  if (res.status == 200) {
    listData.value = res.data;
  }
  return res;
}
// 删除
function deleteQr() {
  if (qrListData.value.length === 0) {
    return;
  }
  ElMessageBox.confirm('是否删除选中数据？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    let ids: string[] = [];
    qrListData.value.forEach((item: any) => {
      if (item.check) {
        ids.push(item.id);
      }
    })
    if (ids.length === 0) {
      ElMessage.warning('未选中数据');
      return;
    }
    $post('/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/deleteSLJL', ids).then((res) => {
      if (res.status == 200) {
        ElMessage.success('删除成功');
        loadData().then((res) => {
          decodedCode();
        });
      }
    });
  }).catch(() => { })
}
// 选择
function selectQr(row: any) {
  row.check = !row.check;
}
// 全选
function checkQr() {
  qrListData.value.forEach((item: any) => {
    item.check = checkAll.value;
  });
}
function QrClass(row: any) {
  return row.check ? 'green' : ''
}

// 扫码成功回调
function decodedCode(decodedText = '', decodedResult?: any) {
  let query: { "automaticWeldings": any[] } = { "automaticWeldings": [] };
  query.automaticWeldings = listData.value.map((item) => {
    let obj: any = deepClone(item);
    let extensiontype = obj.extensiontype;//接长形式
    Object.assign(obj, routeQuery.value);
    obj.extensiontype = extensiontype;
    obj.code = decodedText;
    return obj;
  });
  if (query.automaticWeldings.length === 0) {
    qrListData.value = [];
    return;
  }
  $post("/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getFeeding", query).then((res: any) => {
    if (res.status == 200) {
      qrListData.value = res.data;
    }
  })
}
// 打开扫码
function openCamera() {
  scanQRCode().subscribe(decodedCode);
}

//表单校验规则
const formRules = reactive({
  applicationsnumber: [
    { required: true, message: '请填写数量', trigger: 'blur' },
  ],
})
// 下一步
async function submitForm() {
  let query: any = {};
  Object.assign(query, listData.value[0]);
  Object.assign(query, routeQuery.value);
  let str: string[] = [];
  query.extensionids = [];
  qrListData.value.map((item) => {
    str.push(item.extensiontype);
    if (item.momisused == '0' || item.momisused == null) {
      query.extensionids.push(item.id);
    }
  });
  query.extensiontype = str.join('/');
  router.push({ name: 'PaoPingTask', state: { params: JSON.stringify(query) } })
}

/* ✨ 默认执行函数 */
onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery.value, params)
  }
  loadData().then((res) => {
    decodedCode();
  })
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
  background-color: rgba(255, 255, 255, 0.2);
}

.mobileForm {
  position: relative;
  height: 100%;
  overflow: auto;
  background-color: #fff;
}

.qr-list {
  padding: 14px 0;
  border-bottom: 1px #ededed solid;
  width: 80%;
}

.qrhead {
  background-color: #ffffff8f;
  border-top: 1px dashed rgba(117, 146, 248, 0.1);
  box-shadow: 0 0.02rem 0.05rem rgba(0, 0, 0, 0.1);
}

.txt {
  font-size: 0.16rem;
}
</style>
