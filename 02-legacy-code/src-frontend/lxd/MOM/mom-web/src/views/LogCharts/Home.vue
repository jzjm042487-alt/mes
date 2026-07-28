<template>
  <div class="web-body-bg fx-col">
    <!-- 筛选栏 -->
    <nav class="header-search">
      <VForm :formData="formData" :fieldConf="fieldConf" @submit="initChartData">
        <template #timeRange>
          <el-date-picker v-model="formData.timeRange" type="daterange" unlink-panels range-separator="到" @change="initChartData"
            start-placeholder="开始日期" end-placeholder="结束日期" :shortcuts="shortcuts" value-format="YYYY-MM-DD"/>
        </template>
      </VForm>
    </nav>
    <main class="main-table fx-col fx-fill" id="logCharts">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>图表信息</h4>
        </div>
        <div class="fx fx-group">
        </div>
      </div>

      <el-row class="main-body">
        <!-- 图表主体 -->
        <el-col :span="24" :offset="0" class="fx-warp main-charts-body fx-a-c">
          <div class="charts-item">
            <Discount @resize="upResize" @clickItem="loadTableData" :apitype="1" ref="chartOne" color="#5470c6" title="零件清单接表"/>
          </div>
          <div class="charts-item">
            <Discount @resize="upResize" @clickItem="loadTableData" :apitype="2" ref="chartTow" color="#91cc75" title="零件清单临时表"/>
          </div>
          <div class="charts-item">
            <Discount @resize="upResize" @clickItem="loadTableData" :apitype="3" ref="chartThree" color="#fac858" title="零件清单正式表"/>
          </div>
          <div class="charts-item">
            <Discount @resize="upResize" @clickItem="loadTableData" :apitype="4" ref="chartFire" color="#ee6666" title="B0M表"/>
          </div>
        </el-col>
      </el-row>

      <el-dialog title="详情" v-model="isVisible" width="70%" @close="tableData = []" top="3vh">
        <div class="detail-table">
          <VTable :columns="(Columns as any)" :table-data="tableData" :small="true" >
            <!-- 使用下划线间隔命名slot方便搜索 -->
          </VTable>
        </div>
        <span slot="footer">
          <div style="padding-bottom: 10px;">
            <el-button @click="isVisible = false" type="info" plain>关闭</el-button>
          </div>
        </span>
      </el-dialog>


    </main>
  </div>
</template>
<script setup lang="ts">
import { ref, onMounted, onUnmounted, reactive } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import Discount from "./component/Discount.vue";
import { parseTime, shortcuts } from "@/utils/tool";

/* ✨  常量*/
const chartFire = ref();
const chartOne = ref();
const chartTow = ref();
const chartThree = ref();
const echartArr = ref<any[]>([]); //echarts实例缓存
let resizeObserver: ResizeObserver | null = null; //resize监听
const upResize = function (echarts: any) {
  echartArr.value.push(echarts); //子组件@resize绑定，即可上传echarts实例到此，用于resize
}
// 表单
let formData = reactive({
  timeRange: ["", ""],
});
const fieldConf = [
  {
    label: "日期",
    prop: "timeRange",
    slot: "timeRange",
    span: 8
  },
];

let tableData = ref([])//表格
// 表格字段配置
const Columns = [
  {
    label: "ID",
    prop: "ssbjguid",
    width: 200
  }, {
    label: "名称",
    prop: "compname",
  }, {
    label: "部件图号",
    prop: "drawing",
  }, {
    label: "版本",
    prop: "ssbjbb",
  },
]

const isVisible = ref(false);
/* ✨ 函数方法 */
// 加载表格数据
function loadTableData(e: any) {
    isVisible.value = true;
    tableData.value = e.data.detaile;
}
// 初始化图表数据
function initChartData() {
  Promise.all([
    chartOne.value.loadData(formData.timeRange),
    chartTow.value.loadData(formData.timeRange),
    chartThree.value.loadData(formData.timeRange),
    chartFire.value.loadData(formData.timeRange),
  ]).then((res)=>{
    console.log('res=>',res);
  })

}
/* ✨  默认执行*/
onMounted(() => {
  const toDay = parseTime(new Date(), '{y}-{m}-{d}');
  formData.timeRange[0] = toDay + " 00:00:00";
  formData.timeRange[1] = toDay + " 23:59:59";
  initChartData();
  setTimeout(() => {
    resizeObserver = new ResizeObserver((entries) => {
      //窗口大小改变时重绘echarts
      if (echartArr.value.length > 0) {
        echartArr.value.forEach((element) => {
          element.resize({ animation: { duration: 200 } });
        });
      }
    });
    const someEl = document.querySelector("#logCharts");
    if (someEl) resizeObserver.observe(someEl);
  }, 400);
})

onUnmounted(() => {
  if (resizeObserver) resizeObserver.disconnect();
})
</script>

<style scoped>
.table-header {
  height: 50px;
}

.main-body {
  height: 100%;
}

.main-charts-body {
  border-bottom: 1px solid #e4e4e4;
  height: 100%;
}

.main-table-body {
  height: calc(100% - 50px);
}

.charts-item {
  height: 47%;
  width: 45%;
  background-color: #fff;
  box-shadow: 0px 6px 8px 0px rgba(153,153,153,0.2);
  border-radius: 10px;
}

.detail-table {
  height: 80vh;
  display: flex;
}
</style>
