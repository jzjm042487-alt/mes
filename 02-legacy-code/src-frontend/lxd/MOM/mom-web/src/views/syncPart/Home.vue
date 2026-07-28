<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <el-steps :active="activeStep" align-center>
        <el-step :title="'初始数据'" icon="SetUp" :key="0" description="零件清单接口表数据" />
        <el-step v-for="step in stepData" :title="'步骤 ' + step.value" :icon="step.icon" :key="step.value"
          :description="step.label" />
      </el-steps>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4 style="white-space: nowrap;">部件信息同步流程</h4>
        </div>
        <div class="fx fx-group">
          
          <el-form v-model="formData" ref="form" :inline="true" class="title-form">
            <el-form-item label="车间选择:">
              <el-select v-model="formData.workshop" placeholder="车间" clearable filterable
                @change="handleWorkshopChange" :disabled="overStep > 0">
                <el-option v-for="item in workshopOpt" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="部件选择:">
              <el-select v-model="formData.part" placeholder="搜索后选择部件,点击执行" clearable filterable remote
                :loading="loading" :remote-method="getPartOpt" style="width: 100%;"
                :disabled="overStep > 0 || formData.workshop === ''">
                <el-option v-for="item in partOpt" :key="item.drawing" :label="item.drawing" :value="item.drawing">
                </el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="" size="">
              <el-dropdown>
                <el-button type="primary">
                  同步操作<el-icon class="el-icon--right"><arrow-down /></el-icon>
                </el-button>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item @click="syncFile">同步工艺文件汇总</el-dropdown-item>
                    <el-dropdown-item @click="syncStep">同步工艺流程卡</el-dropdown-item>
                    <el-dropdown-item @click="syncPipe">同步管子工艺流程卡</el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </el-form-item>

            <el-form-item label="" size="">
              <el-dropdown :disabled="btnAble">
                <el-button type="primary" :disabled="btnAble">
                  转化操作<el-icon class="el-icon--right"><arrow-down /></el-icon>
                </el-button>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item @click="transferComponet">一体化零件清单转化</el-dropdown-item>
                    <el-dropdown-item @click="transferGy">一体化工艺路线数据转化</el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </el-form-item>
          </el-form>

        </div>
      </div>
      <!-- 表格主体 -->
      <div class="table-body fx-col">
        <div class="fx-fill">
          <el-tabs v-model="activeTab" stretch type="border-card" class="demo-tabs" :before-leave="handleClick">
            <el-tab-pane v-for="item in stepData" :name="item.value">
              <template #label>
                <span>
                  <el-icon color="#67c23a" v-show="overStep >= item.value">
                    <SuccessFilled />
                  </el-icon>
                  <span>{{ item.label }}</span>
                </span>
              </template>
              {{ infoText }}
            </el-tab-pane>
          </el-tabs>
        </div>
        <div style="height: 100px;width: 100%;" class="fx-c-c">
          <el-button type="primary" v-if="activeStep === 0" size="large" @click="nextStep" style="margin-left: 10px">
            开始执行
          </el-button>
          <div v-else>
            <el-button type="success" size="large" @click="nextStep" :disabled="!nextAble">
              {{ activeTab === stepData.length ? "完成" : "下一步" }}
              <el-icon style="margin-left: 10px;">
                <DArrowRight />
              </el-icon>
            </el-button>
          </div>

        </div>
      </div>
    </main>

    <!-- 弹窗等 -->
    <el-dialog title="表单" v-model="dialogVisible" width="40%" top="30vh">
      <el-form v-model="formData" ref="form" :inline="true" style="padding-bottom: 50px;">
        <el-form-item label="车间选择:">
          <el-select v-model="formData.workshop" placeholder="车间" clearable filterable @change="" style="width: 240px;">
            <el-option v-for="item in workshopOpt" :key="item.value" :label="item.label" :value="item.value">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="部件选择:">
          <el-select v-model="formData.part" placeholder="搜索后选择部件,点击执行" clearable filterable remote :loading="loading"
            :remote-method="getPartOpt" style="width: 240px;" :disabled="overStep > 0 || formData.workshop === ''">
            <el-option v-for="item in partOpt" :key="item.drawing" :label="item.drawing" :value="item.drawing">
            </el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <span slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="nextStep">执行</el-button>
      </span>
    </el-dialog>

  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { $post } from '@/utils/request';
import { debounce } from '@/utils/tool';
import { ElMessage, ElNotification } from 'element-plus';
import { computed, reactive, ref } from 'vue';

/* ✨1.特殊属性 */
const BASE_URL = "http://10.81.132.31:6300";
// 公用,步骤条
const stepData = [
  { value: 1, label: "同步零件清单临时表", icon: "Document", url: "zhComponentListCapp" },
  { value: 2, label: "同步零件清单正式表", icon: "Postcard", url: "zhTempComponentListToComponentList" },
  { value: 3, label: "同步BOM表", icon: "Box", url: "componentListToBom" },
  { value: 4, label: "同步工艺路线主表", icon: "CreditCard", url: "toGenerateProcessRoute" },
  { value: 5, label: "匹配工艺文件号", icon: "Folder", url: "toFindMomFileNumbers" },
  { value: 6, label: "生成工艺路线明细", icon: "SuccessFilled", url: "toGenerateProcessRouteMX" },
];
let overStep = ref<number>(0); // 执行到第几步
const activeStep = ref<number>(0); // 步骤条
const activeTab = ref<number>(0); // tab页
const nextAble = ref(false);// 是否可点击下一步

const loading = ref(false);
// 表单
let formData = reactive({
  part: "", // 部件
  workshop: "", // 车间
});
const partOpt = ref<any[]>([]); // 部件下拉列表
const infoText = ref(""); // 数据信息文本
// 车间选项
const workshopOpt = ref([
  { value: "101", label: "101车间" },
  { value: "102", label: "102车间" },
  { value: "103", label: "103车间" },
  { value: "104", label: "104车间" },
  { value: "106", label: "106车间" },
  { value: "201", label: "201车间" },
]);

// 弹窗
const dialogVisible = ref(false);

const btnAble = computed(() => {
  return  formData.part === "" || formData.workshop === "";
});
/* ✨ 函数 */

// 获取部件下拉选项
const getPartOpt = debounce(function (search: string) {
  if (search !== "") {
    loading.value = true;
    $post(`${BASE_URL}/yuejun/esbService/esbDgHttpApi/findPartDrawing/${search}/${formData.workshop}`, {}, false)
      .then((res) => {
        loading.value = false;
        partOpt.value = res.data;
      })
  }
}, 800, false);
// 下一步
function nextStep() {
  if (formData.part === "" || formData.workshop === "") {
    dialogVisible.value = true;
    return;
  }
  dialogVisible.value = false;
  nextAble.value = false;
  if (activeStep.value >= stepData.length) {
    activeStep.value = 0;
    activeTab.value = 0;
    overStep.value = 0;
    formData.part = "";
    formData.workshop = "";
    return;
  }
  ++activeStep.value;
  overStep.value = activeStep.value;
  activeTab.value = activeStep.value; // 这会触发tab事件

}
// 点击tab
function handleClick(tab: number) {
  if (!checkPart()) {
    return false;
  }
  const flag = true;
  overStep.value = tab;
  activeStep.value = tab;
  // const flag = tab <= overStep.value;
  // if (!flag) {
  //   ElMessage.warning("请按步骤顺序执行操作！")
  // } else
  if (tab > 0) {
    let url = stepData[tab - 1].url;
    $post(`${BASE_URL}/yuejun/esbService/esbDgHttpApi/${url}/${formData.part}/${formData.workshop}`, {})
      .then((res) => {
        ElNotification.success(res.info+"");
        infoText.value = res.info;
        nextAble.value = true;
      })
  }
  return flag
}

// 车间变化时，清空部件选项
function handleWorkshopChange() {
  formData.part = "";
  partOpt.value = [];
}

// 同步工艺文件汇总
function syncFile() {
  if (!checkPart()) {
    return;
  }
  $post(`${BASE_URL}/yuejun/esbService/esbDgHttpApi/getFileSummary`, {}, {}, { timeout: 1800000 },)
    .then((res) => {
       ElNotification.success(res.info+"");
     })
}

// 同步工艺流程卡
function syncStep() {
  if (!checkPart()) {
    return;
  }
  $post(`${BASE_URL}/yuejun/esbService/esbDgHttpApi/getRouteFlowCard/${formData.part}/${formData.workshop}`, {}, {}, { timeout: 1800000 },)
    .then((res) => {
       ElNotification.success(res.info+"");
     })
}

// 同步管子工艺流程卡
function syncPipe() {
  if (!checkPart()) {
    return;
  }
  $post(`${BASE_URL}/yuejun/esbService/esbDgHttpApi/getPipeRouteFlowCard/${formData.part}/${formData.workshop}`, {}, {}, { timeout: 1800000 },)
    .then((res) => {
       ElNotification.success(res.info+"");
     })
}

// 转化
function transferComponet() {
  if (!checkPart()) {
    return;
  }
  $post(`${BASE_URL}/yuejun/esbService/esbDgHttpApi/PLMtoGenerateLjqd/${formData.part}/${formData.workshop}`, {})
    .then((res) => {
       ElNotification.success(res.info+"");
     })
}

function transferGy() {
  if (!checkPart()) {
    return;
  }
  $post(`${BASE_URL}/yuejun/esbService/esbDgHttpApi/PLMtoGenerateGYLX/${formData.part}/${formData.workshop}`, {})
    .then((res) => {
       ElNotification.success(res.info+"");
     })
}

// 工号部件号空校验
function checkPart() {
  if (formData.part === "" || formData.workshop === "") { 
    ElMessage.warning("请选择车间和部件！");
    return false;
  }
  return true;
}

</script>

<style scoped>
.demo-tabs {
  height: 100%;
}

.title-form .el-form-item {
  margin-bottom: 0px;
}
</style>
