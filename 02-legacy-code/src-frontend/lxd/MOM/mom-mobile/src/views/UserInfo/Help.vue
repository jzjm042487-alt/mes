
<template>
  <div class="body-bg fx-col">
    <div class="userinfo-form">
      <el-form-item label="主题色同步：">
        <el-switch v-model="themeFlag" :active-value="true" :inactive-value="false" @change="syncTheme">
        </el-switch>
        <el-button type="primary" size="small" @click="logout" style="margin-left: auto;"
          v-show="showLoginOut">退出登录</el-button>
      </el-form-item>
    </div>
    <div class="userinfo-form">
      <el-form-item label="打印IP设置：">
        <DialogPicker :loading="selectLoad" :listData="ipOpt" @submit="setPrintIP" title="打印设备IP" @init="getIp"
          v-model="PrintIP" :show-label="true"> </DialogPicker>
      </el-form-item>
    </div>
    <el-row class="userinfo-form">
      <el-form-item label="当 前 环 境：">
        {{ ENV }}
      </el-form-item>
    </el-row>
    <el-row class="userinfo-form">
      <el-form-item label="打印服务下载：">
        <el-link @click="download">
          <el-icon color="#409Eff" size="0.28rem">
            <Download />
          </el-icon>
        </el-link>
      </el-form-item>
    </el-row>
  </div>
</template>
<script lang="ts" setup>
import { $post } from '@/utils/request';
import { computed, onMounted, ref } from 'vue';
import cache from "@/utils/cache";
import { ElMessage, ElMessageBox } from 'element-plus';
import DialogPicker from "@/components/DialogPicker.vue";
import { filterParmsFormat } from "@/utils/tool";
import { useUserStore } from "@/stores/user";

const userStore = useUserStore();

const showLoginOut = computed(() => {
  return ENV.value === "浏览器"
});
const ENV = ref("未知");

let PrintIP = ref("");

// 打印IP设置
const printIP = ref("");
const printDevice = ref("");
const ipOpt = ref<any[]>([]);
const selectLoad = ref(false);

const themeFlag = ref(false);//同步开关

function download() {
  window.location.href = "/lxd/mobile/PrinterServer.apk"
}

// 同步主题色
function syncTheme(val: boolean) {
  if (val) {
    cache.local.set("igix_theme_key", userStore.userInfo.themeInfo[0].path.themesColor);
  } else {
    cache.local.remove("igix_theme_key");
  }
  // location.reload();
}

// 加载IP
function getIp() {
  $post('/api/dgmompt/dgmomgl/v1.0/mobileipgl_frm/extension/filter', filterParmsFormat([])).then(res => {
    if (res.returnValue.result.length > 0) {
      ipOpt.value = res.returnValue.result;
      ipOpt.value.forEach(item => {
        item.label = item.momIpAddress + " - " + item.momMobilelCode;
        item.value = item.momIpAddress;
      })
      ipOpt.value.unshift({ label: "当前设备", value: "localhost" });
    } else {
      ipOpt.value = []
    }
  })
}

function setPrintIP(val:string,label:string) {
  printDevice.value = label;
  printIP.value = val;
  cache.local.set("momIpAddress", val);
}

// 退出登录
function logout() {
  ElMessageBox.confirm('是否退出当前账号？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    $post("/api/runtime/sys/v1.0/logout", {}).then((res) => {
      ElMessage.success('退出成功');
      if (res.logoutUri) {
        window.location.href = res.logoutUri;
      }
    })
  }).catch((err) => {
  })
}

// 默认执行

onMounted(() => {
  PrintIP.value = window.localStorage.getItem('momIpAddress') || '';

  // 获取用户信息（已从 store 获取）
  const localTheme = cache.local.get("igix_theme_key");
  if (localTheme) {
    const theme = userStore.userInfo.themeInfo[0].path.themesColor;
    cache.local.set("igix_theme_key", theme);
    themeFlag.value = localTheme === theme;
  }
  // 获取打印IP
  if (cache.local.get("momIpAddress")) {
    printIP.value = cache.local.get("momIpAddress")+"";
    ipOpt.value = [{ label: "当前设备", value: "localhost" }]
  }
  try {
    let WIN = window as any;
    // 获取环境
    if (WIN && WIN.JsBridgeService) {
      WIN.JsBridgeService.getJsBridgeService();
      const setEnv = function () {
        setTimeout(() => {
          if (WIN.FARRIS_JSBridge_ENV) {
            ENV.value = WIN.FARRIS_JSBridge_ENV;
            // 如果到了最顶层window
          } else if (WIN.parent === WIN) { 
            ENV.value = "未知";
            return;
          } else {
            // 向上查找环境
            WIN = WIN.parent;
            setEnv();
          }
        }, 1000);
      }
      setEnv();
    }
  } catch (error) {
    ElMessage.warning("获取环境失败");
  }
})


</script>

<style scoped>
.font {
  font-size: 18px;
}

.help {
  padding-top: 24px;
  justify-content: center;
  align-items: center;
}

.userinfo-form {
  color: #969799;
  font-size: 14px;
  line-height: 50px;
  padding: 20px 30px 0 30px;
  text-align: left;
  border-bottom: 1px solid #f0f0f0;
}
</style>