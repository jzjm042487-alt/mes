<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <el-steps :active="activeStep" align-center>
        <el-step v-for="(step,index) in stepData" :title="'步骤 '+(index+1)" :icon="step.icon" :key="step.value" :description="'删除'+step.label" />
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
          <h4>部件删除流程</h4>
        </div>
        <div class="fx fx-group">
          <el-form-item label="部件选择:" style="margin-bottom: 0;width: 600px;">
            <el-select v-model="partInfo" placeholder="搜索后选择部件,点击执行" clearable filterable remote :loading="loading"
              :remote-method="getPartOpt" multiple collapse-tags :max-collapse-tags="3" style="width: 100%;" :disabled="overStep>0">
              <el-option v-for="item in partOpt" :key="item.drawing" :label="item.drawing" :value="item.drawing">
              </el-option>
            </el-select>
          </el-form-item>
        </div>
      </div>
      <!-- 表格主体 -->
      <div class="table-body fx-col">
        <div class="fx-fill">
          <el-tabs v-model="activeTab" stretch type="border-card" class="demo-tabs" :before-leave="handleClick">
            <el-tab-pane v-for="item in stepData" :name="item.value">
              <template #label>
                <span>
                  <el-icon color="#67c23a" v-show="overStep>item.value"><SuccessFilled /></el-icon>
                  <span>{{ item.label }}</span>
                </span>
              </template>
              {{ infoText }}
            </el-tab-pane>
          </el-tabs>
        </div>
        <div style="height: 100px;width: 100%;" class="fx-c-c">
          <el-button type="primary" v-if="activeStep===0" size="large" @click="nextStep" style="margin-left: 10px">
            开始执行
          </el-button>
          <div v-else>
            <el-button type="danger" size="large" @click="runRemove">执行删除</el-button>
            <el-button type="success"  size="large" @click="nextStep" :disabled="!nextAble">
              {{ activeTab === 6 ? "完成" : "下一步" }}
              <el-icon style="margin-left: 10px;"><DArrowRight /></el-icon>
            </el-button>
          </div>

        </div>
      </div>
    </main>

    <!-- 弹窗等 -->
    <footer>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { $post } from '@/utils/request';
import { debounce } from '@/utils/tool';
import { ElMessage } from 'element-plus';
import { ref } from 'vue';

/* ✨1.特殊属性 */
// 公用
const stepData = [
  { value:1,label:"工艺路线明细",icon:"Share" },
  { value:2,label:"工艺路线",icon:"Share" },
  // { value:3,label:"物料表",icon:"Postcard" },
  { value:3,label:"BOM表" ,icon:"Box"},
  { value:4,label:"零件清单" ,icon:"Document"},
  { value:5,label:"零件清单临时表",icon:"DocumentChecked" },
  { value:6,label:"零件清单接口表的状态",icon:"SuccessFilled" },
];
let overStep: number = 0; // 执行到第几步
const activeStep = ref<number>(0); // 步骤条
const activeTab = ref<number>(0); // tab页
const nextAble = ref(false);// 是否可点击下一步

const loading = ref(false);
const partInfo = ref([]); // 部件
const partOpt = ref<any[]>([]); // 部件下拉列表

const infoText = ref(""); // 信息文本

/* ✨ 函数 */

// 获取部件下拉选项
const getPartOpt = debounce(function (search: string) {
  if (search !== "") {
    loading.value = true;
    $post("/api/dgmompt/dgmomgl/v1.0/mom/DispatchOrderSettleAccounts/findBjInfo", { drawing: search },false)
    .then((res) => {
    loading.value = false;
    partOpt.value = res.data;
    })
  }
}, 800, false);
// 执行删除
function runRemove() {
  $post(`/api/dgmompt/dgmomgl/v1.0/mom/DispatchOrderSettleAccounts/deleteBjInfo/${overStep>2?overStep+1:overStep}`,{drawing:partInfo.value.join()})
  .then((res)=>{
    ElMessage.success(res.msg+"");
    nextAble.value = true;
  })
}
// 下一步
function nextStep() {
  if (partInfo.value.length === 0) {
    return ElMessage.warning("请先选择要删除的部件！")
  }
  nextAble.value = false;
  if (activeStep.value >= 6) {
    activeStep.value = 0;
    activeTab.value = 0;
    overStep = 0;
    return;
  }
  ++activeStep.value;
  overStep = activeStep.value;
  activeTab.value = activeStep.value; // 这回触发tab事件

}
// 点击tab
function handleClick(tab: any) {
  const flag = tab <= overStep;
  if (!flag) {
    ElMessage.warning("请按步骤顺序执行操作！")
  }else if(tab > 0){
    $post(`/api/dgmompt/dgmomgl/v1.0/mom/DispatchOrderSettleAccounts/findBjInfoCount/${tab>2?tab+1:tab}`,{drawing:partInfo.value.join()})
    .then((res)=>{
      infoText.value = res.data;
      if (/【0】/g.test(res.data)) {
        nextAble.value = true;
      }
    })
  }
  return flag
}

</script>

<style scoped>
.demo-tabs {
  height: 100%;
}
</style>
