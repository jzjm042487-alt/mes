<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="el-tabs fill-tabs" stretch style="height: 100%;">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <DialogPicker :loading="productionLineLoad" :listData="productionLineOpt" @submit="getExtensionFormOpt"
                title="产线" v-model="formData.momLineId" :show-label="true" :cancle="false"
                :filter="true"></DialogPicker>
            </el-col>
            <el-col :span="12">
              <DialogPicker :loading="extensionFormLoad" :listData="extensionFormOpt" @submit="loadData"
                title="接长形式" v-model="formData.extensionFormId" :show-label="true" :cancle="false"
                :filter="true">
              </DialogPicker>
            </el-col>
          </el-row>

          <el-row class="aside-search" v-if="listData.length" style="text-align: left;">
            当前任务:第【{{formData.momPalletNo}}】托/共【{{formData.total}}】托，短管数量共【{{formData.limit}}】根
          </el-row>
          <el-row align="middle" justify="end" class="aside-search" v-else>
            暂无数据
          </el-row>

          <div class="data-list" v-if="listData.length">
            <div class="data-card" v-for="(item, index) in listData" :key="index">
              <div class="card-side west" :class="{ 'active': item.momLeftChamfer }">
                <span class="direction-text">西</span>
              </div>
              <div class="card-cont">
                <div class="content-left">
                  <span class="field-num">{{ item.momPipeSegNum }}</span>
                  <div class="field-item">
                    <span v-if="item.momLeftChamfer">左{{ item.momLeftChamfer }}</span>
                    <span v-if="item.momRightChamfer">右{{ item.momRightChamfer }}</span>
                    <span v-if="!item.momLeftChamfer && !item.momRightChamfer">-</span>
                  </div>
                  <div class="field-item">{{ item.momMaterial || '-' }}&nbsp;/&nbsp;{{ item.momSpecifications || '-' }}</div>
                </div>
                <div class="content-center">
                  <div class="pipe-length"><span class="red">{{ item.momLenth }}mm</span></div>
                </div>
              </div>
              <div class="card-side east" :class="{ 'active': item.momRightChamfer }">
                <span class="direction-text">东</span>
              </div>
            </div>
          </div>
          <el-empty v-else description="暂无数据" />

          <div class="btn-box">
            <el-button type="primary" class="submit-btn" @click="submit" round>分拣完成</el-button>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>
<script setup lang="ts">
import { $get } from '@/utils/request';
import { onMounted, reactive, ref } from 'vue';
import DialogPicker from "@/components/DialogPicker.vue";
import { ElMessage } from 'element-plus';


/* ✨ 常量 */

// 数据列表
const listData = ref<any[]>([]);

/* ✨ 变量 */
const formData = reactive({
  momLineId: "",
  momLineName: "",
  extensionFormId: "",
  extensionFormName: "",
  momPalletNo: "0",
  limit: "0",
  total: "0",
})
// 产线下拉选项
const productionLineOpt = ref<any[]>([]);
const productionLineLoad = ref(false);
// 获取产线下拉选项
function getProductionLineOpt() {
  productionLineLoad.value = true;
  $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getProductionLineData103', {}).then(res => {
    productionLineLoad.value = false;
    res.data.forEach((item: any) => {
      if (item.children && Array.isArray(item.children)) {
        item.children.forEach((i: any) => {
          i.children.forEach((c: any) => {
            c.label.includes("对接焊") && productionLineOpt.value.push({
              value: c.id,
              label: c.label,
            });
          })
        })
      }
      return item.children
    });
    const len = productionLineOpt.value.length;
    [productionLineOpt.value[len - 1], productionLineOpt.value[len - 2]] = [productionLineOpt.value[len - 2], productionLineOpt.value[len - 1]];
  })
}

// 接长形式下拉选项
const extensionFormOpt = ref<any[]>([]);
const extensionFormLoad = ref(false);

// 获取接长形式下拉选项
function getExtensionFormOpt(id?: string, label?: string) {
  extensionFormOpt.value = [];
  formData.momLineName = label || "";
  formData.extensionFormId = "";
  extensionFormLoad.value = true;
  // 清空listData
  listData.value = [];
  formData.limit = "0";
  formData.total = "0";
  formData.momPalletNo = "0";
  $get("/api/dgmompt/dgmomgl/v1.0/shortTubeSorting/getExtensionType", {
    momLineId: id || formData.momLineId
  }, false).then((res: any) => {
    extensionFormLoad.value = false;
    extensionFormOpt.value = res.data.map((item: { momJCId: any; momSpellingDetail: any; }) => {
      return {
        value: item.momJCId,
        label: item.momSpellingDetail,
      }
    });
  })
}

/* ✨ 功能函数 */
function loadData(id?: string, label?: string) {
  if (!id || !label) {
    return;
  }
  formData.extensionFormName = label || "";
  formData.extensionFormId = id || "";
  $get("/api/dgmompt/dgmomgl/v1.0/shortTubeSorting/getData", {
    momJCId: id || formData.extensionFormId
  }).then(res => {
    listData.value = res.data.list || [];
    formData.limit = res.data.limit;
    formData.total = res.data.total;
    formData.momPalletNo = res.data.current;
  })
}

function submit() {
  if (listData.value.length === 0) {
    ElMessage.warning("暂无数据")
  }
  $get("/api/dgmompt/dgmomgl/v1.0/shortTubeSorting/updateData", {
    momJCId: formData.extensionFormId,
    momPalletNo: formData.momPalletNo,
    momLineName: formData.momLineName,
    num: formData.limit,
  }).then(res => {
    ElMessage.success("操作成功")
    loadData(formData.extensionFormId, formData.extensionFormName);
  })
}
/* ✨ 默认执行函数 */
onMounted(() => {
  getProductionLineOpt();
 })

</script>

<style scoped>
.data-list {
  padding: 0.1rem;
  padding-bottom: 0.7rem;
  overflow-y: auto;
  flex: 1;
}

.data-card {
  display: flex;
  align-items: stretch;
  background: #e4e8ed;
  border-radius: 8px;
  margin-bottom: 0.1rem;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.card-side {
  width: 0.4rem;
  display: flex;
  align-items: center;
  justify-content: center;
  background: rgba(0, 0, 0, 0.05);
}

.card-side.west {
  border-right: 1px dashed rgba(0, 0, 0, 0.2);
}

.card-side.east {
  border-left: 1px dashed rgba(0, 0, 0, 0.2);
}

.card-side.active {
  background: #e74c3c;
}

.card-side.active .direction-text {
  color: #fff;
}

.direction-text {
  color: #333;
  font-size: 0.16rem;
  font-weight: bold;
  writing-mode: vertical-rl;
  text-orientation: mixed;
}

.direction-text.red,
.red {
  color: #e74c3c;
}

.card-cont {
  flex: 1;
  display: flex;
  gap: 0.1rem;
  background: #aeb4bc8f;
}

.content-left {
  flex: 2;
  display: flex;
  flex-direction: column;
  justify-content: center;
  gap: 0.04rem;
  position: relative;
}

.content-center {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  gap: 0.04rem;
  background: #FDEDED;
  border-radius: 6px;
  padding: 0.08rem;
  margin: .1rem;
}

.field-item {
  color: #333;
  font-size: 0.14rem;
  line-height: 1.4;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.field-num {
  position: absolute;
  left: 0.05rem;
  top: 0;
  font-weight: bold;
  font-size: 0.2rem;
  color: #e74c3c;
}

.pipe-length {
  color: #333;
  font-size: 0.14rem;
  font-weight: bold;
  line-height: 1.4;
}

.btn-box {
  background-color: #fff;
  position: fixed;
  bottom: 0;
  left: 0;
  right: 0;
  width: 100%;
  height: 0.5rem;
  margin-bottom: 5px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.submit-btn {
  width: 90%;
  height: 100%;
}
</style>
