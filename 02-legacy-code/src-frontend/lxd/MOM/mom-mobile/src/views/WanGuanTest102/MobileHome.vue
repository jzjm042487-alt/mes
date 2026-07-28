<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="formData.momstatus" class="fill-tabs" @tab-change="loadData" stretch style="height: 100%;">

        <!-- Tab1 -->
        <el-tab-pane label="未完成" class="fx-col" name="0" style="overflow: auto;">
          <el-row :gutter="5" align="middle" justify="end" class="aside-search">
            <el-col :span="12">
              <el-input v-model="formData.jobNumber" @keyup.enter="loadData" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.partsDrawingNumber" @keyup.enter="loadData" placeholder="部件图号">
                <template #append><el-icon @click="loadData" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>


          <ListCard :Data="listData" :field-conf="fieldConf" @click-card="goTask" :column="2">
          </ListCard>
        </el-tab-pane>

        <!-- Tab2 -->
        <el-tab-pane label="已完成" class="fx-col" name="1" style="overflow: auto;">
          <el-row :gutter="5" align="middle" justify="end" class="aside-search">
            <el-col :span="12">
              <el-input v-model="formData.jobNumber" @keyup.enter="loadData" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.partsDrawingNumber" @keyup.enter="loadData" placeholder="部件图号">
                <template #append><el-icon @click="loadData" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>


          <ListCard :Data="listData" :field-conf="fieldConf" @click-card="goTask" :column="2">
          </ListCard>
        </el-tab-pane>

      </el-tabs>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, onActivated, onMounted } from "vue";
import { useRouter } from "vue-router";
import { $post } from '@/utils/request'
import { reactive } from "vue";
import ListCard from "@/components/listCard.vue";
import { filterParmsFormat } from "@/utils/tool";

const router = useRouter();

/* ✨ 默认执行函数 */
onActivated(() => { });

// =========== 1.头部搜索 ===========

const formData = reactive({
  headCode: "",//头码
  momCreateEdit_lastChangedBy: "", //检查人
  plantime: ["", ""], // 日期
  momstatus: '0',//tab
  partsDrawingNumber: "", //部件图号
  jobNumber: "", //工号
})




// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([]);
// 卡片字段
const fieldConf = [{
  label: '工号:',
  prop: 'jobNumber'
}, {
  label: '部件图号:',
  prop: 'partsDrawingNumber',
}, {
  label: '弯头总数:',
  prop: 'elbowTotal'
}, {
  label: '已检弯头数:',
  prop: 'detectedTotal',
}, {
  label: '材质:',
  prop: 'mrl',
}, {
  label: '规格:',
  prop: 'spec',
}, {
  label: '弯曲半径:',
  prop: 'bendingRadius',
},]

/* ✨ 函数 */
// 查询
function loadData() {
  const data = filterParmsFormat([
    { compare: 6, filed: "parsPlanOrderId_momPartsDrawingNumber", value: formData.partsDrawingNumber },
    { compare: 6, filed: "parsPlanOrderId_momJobNumber", value: formData.jobNumber },
    { compare: 6, filed: "finishedSampling", value: formData.momstatus },
  ])
  $post("/api/dgmompt/dgmomgl/v1.0/elbowsamplingbasepage_frm/extension/filter", data).then((res) => {
    listData.value = res.returnValue.result;
    listData.value.forEach((v:any) => {
      v.jobNumber = v.parsPlanOrderId.parsPlanOrderId_momJobNumber;
      v.partsDrawingNumber = v.parsPlanOrderId.parsPlanOrderId_momPartsDrawingNumber;
    });
  })
}

/* ✨ 事件 */
onMounted(() => {
  loadData();
});

// 点击卡片
function goTask(row: any) {
  if (formData.momstatus === "1") {
    router.push({ name: 'wanguantestTask102', state: { params: JSON.stringify(row), type: "look" } })
  } else {
    router.push({ name: 'wanguantestTask102', state: { params: JSON.stringify(row), type: "edit" } })
  }
}
</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}

.select-mask {
  width: 70%;
}
</style>