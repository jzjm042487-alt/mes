<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <el-input v-model="formData.jobNumber" @keyup.enter="loadData" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.partsDrawingNumber" @keyup.enter="loadData" placeholder="部件号">
              </el-input>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <DialogPicker :list-data="indexOpt" title="工序选择" v-model="formData.processName">
              </DialogPicker>
            </el-col>
            <el-col :span="12">
              <DialogPicker :list-data="stepOpt" title="工步选择" v-model="formData.momProcessName">
              </DialogPicker>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="24">
              <DateSelect @submit="DateRangeChange" :value="formData.times" :defaultToDay="true" :search="true">
              </DateSelect>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" class="aside-search">
            <el-col :span="12">完成焊口数合计：<b style="font-size: 0.16rem;">{{ formData.compWeldToTalQTY }}</b> </el-col>
            <el-col :span="12"> 绩效合计：<b style="font-size: 0.16rem;">{{ formData.meritsWeldTotalQTY }}</b> </el-col>
          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2">
          </ListCard>
        </div>
      </div>

    </main>

  </div>
</template>

<script setup lang="ts">
import { ref, onActivated, onMounted } from "vue";
import ListCard from "./component/listCard.vue";
import DateSelect from "@/components/DateRange.vue";
import DialogPicker from "@/components/DialogPicker.vue";
import { $post } from '@/utils/request'
import { reactive } from "vue";


/* ✨ 常量 */
interface listType {
  [x: string]: any,
}
/* ✨ 变量 */

let listData = ref<listType[]>([])
// 表单值
let formData = reactive({
  processName: "", //工序
  momProcessName: "", //工步
  jobNumber: "", //工号
  partsDrawingNumber: "", //部件图号
  times: ["", ""],
  compWeldToTalQTY: "",
  meritsWeldTotalQTY: "",
})
// 卡片字段
const fieldConf = [{
    label: "工号:",
    prop: "jobnumber",
  }, {
    label: "部件号:",
    prop: "partsdrawingnumber",
  }, {
    label: "工序:",
    prop: "processname",
  }, {
    label: "工步:",
    prop: "momprocessname",
  }, {
    label: "外径:",
    prop: "momdiameter",
  }, {
    label: "壁厚:",
    prop: "momthick",
  }, {
    label: "长度:",
    prop: "momlong",
  }, {
    label: "完成焊口数:",
    prop: "momcompweldqty",
  },]

const indexOpt = ref<any[]>([]);
const stepOpt = ref<any[]>([]);

/* ✨ 函数 */
// 查询
function loadData() {
  $post(`/api/dgmompt/dgmomgl/v1.0/fixedWeldingMerits/selectMeritsData`, formData).then(res => {
    const ResData:any[] = res.data.details || [];
    // 将listData按时间分类
    const groupedData = ResData.reduce((acc, item) => {
      const { momtime } = item;
      if (!acc[momtime]) {
        acc[momtime] = { bar: momtime, details: [], expend: false };
      }
      acc[momtime].details.push(item);
      return acc;
    }, {});

    listData.value = Object.values(groupedData);

    formData.compWeldToTalQTY = res.data.compWeldToTalQTY;
    formData.meritsWeldTotalQTY = res.data.meritsWeldTotalQTY;
  })
}

// 日期选择
function DateRangeChange(range: Array<string>) {
  formData.times = range;
  if (!range[2]) {
    loadData();
  }
}

// 工序选择\工步选择
function getSelected() {
  $post(`/api/dgmompt/dgmomgl/v1.0/fixedWeldingMerits/queryProcesses/0`, {}).then(res => {
    indexOpt.value = res.data.map((item: any) => { return { label: item, value: item } });
  });
  $post(`/api/dgmompt/dgmomgl/v1.0/fixedWeldingMerits/queryProcesses/1`, {}).then(res => {
    stepOpt.value = res.data.map((item: any) => { return { label: item, value: item } });
  })
}

/* ✨ 默认执行函数 */
onActivated(() => { loadData() });
onMounted(() => { getSelected() });

</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}

.select-mask {
  width: 70%;
}

</style>