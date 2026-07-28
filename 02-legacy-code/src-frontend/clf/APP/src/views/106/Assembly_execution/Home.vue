<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden">
      <div class="fill-tabs">
        <div style="width: 100%; margin: auto; position: relative">
          <el-tabs
            v-model="activeName"
            class="demo-tabs"
            @tab-click="handleClick"
          >
            <el-tab-pane label="待完成" name="0"></el-tab-pane>
            <el-tab-pane label="已完成" name="1"></el-tab-pane>
          </el-tabs>
        </div>
        <div class="el-tab-pane fx-col">
          <!-- 搜索 -->
          <el-row
            :gutter="5"
            align="middle"
            justify="space-around"
            class="aside-search"
          >
            <el-col>
              <div style="display: flex; flex-wrap: wrap; padding-bottom: 10px">
                <div class="headerview">
                  <el-input
                    size="default"
                    clearable
                    style="width: 98%"
                    v-model="search.jobNumber"
                    @keyup.enter="loadData(1)"
                    placeholder="工号"
                  >
                  </el-input>
                </div>
                <div class="headerview">
                  <el-input
                    size="default"
                    clearable
                    style="width: 98%"
                    v-model="search.partDrawingNumber"
                    @keyup.enter="loadData(1)"
                    placeholder="部件图号"
                  >
                  </el-input>
                </div>
                <div
                  class="headerview"
                  style="width: 49%"
                  @click="showtime = true"
                >
                  <DateRange
                    @submit="DateRangeChange"
                    width="100%"
                    :search="false"
                  ></DateRange>
                </div>
                <div class="headerview" style="width: 50%; margin-left: 1%">
                  <el-input
                    size="default"
                    clearable
                    style="width: 98%"
                    v-model="search.momCompDrawNo"
                    @keyup.enter="loadData(1)"
                    placeholder="零件图号"
                  >
                    <template #append
                      ><el-icon @click="loadData(1)" style="color: #409eff">
                        <Search /> </el-icon
                    ></template>
                  </el-input>
                </div>
              </div>
            </el-col>
            <!-- <el-pagination :total="pagination.total" :current-page="pagination.pageNumber" :page-size="pagination.pageSize"
              @current-change="loadDataclick" layout="total, prev, pager, next ,slot" background small
              style="margin: 0 0 0 auto;"></el-pagination> -->
          </el-row>
          <div class="list-container" ref="listRef" @scroll="handleScroll">
            <div
              v-for="(item, index) in listData"
              :data-id="item.ids"
              @click="goTask(item)"
              :key="item.ids"
            >
              <div class="center_views">
                <div>序号：{{ index + 1 }}</div>
                <div>工号：{{ item.momJobNumber }}</div>
                <div>部件图号：{{ item.momPartDrawNo }}</div>
                <div>零件序号：{{ item.momCompSerialNumber }}</div>
                <div>零件图号：{{ item.momCompDrawNo }}</div>
                <div>零件名称：{{ item.momCompName }}</div>
                <div>备料备注：{{ item.stocckComment }}</div>
                <div>计划数：{{ item.momPlanQty }}</div>
                <div>完成数：{{ item.momCompleteQty }}</div>
                <div>计划时间：{{ item.momAssemblyPlanTime }}</div>
                <div style="width: 100%">
                  机加备注：{{ item.machiningComment }}
                </div>
                <div style="width:100%;display: flex;justify-content: center;" v-if="item.momCompleteQty>0">
                 <el-button type="primary" @click.stop="itemchange(item)" size="small">撤回</el-button>
                </div>
              </div>
            </div>
          </div>
          <!-- <ListCard :Data="listData" :field-conf="fieldConf" @click-card="goTask" :column="2">
                    </ListCard> -->
        </div>
      </div>
    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import { $post } from "@/utils/request";
import { ElMessage, ElMessageBox, type TabsPaneContext } from "element-plus";
const router = useRouter();
const route = useRoute();
let activeName = ref("0"); //first
const handleClick = (tab: TabsPaneContext, event: Event) => {
  search.value.status = tab.index;
  loadData(1);
};
onMounted(() => {
  document.title = "装配执行";
  // 获取其他页面传过来的筛选条件
  let params = {};
  params = route.query;
  let searchdata = sessionStorage.getItem("searchdata")||"{}";
  Object.assign(search.value, JSON.parse(searchdata));
  activeName.value = search.value.status + "";
  loadData(1);
  sessionStorage.removeItem("searchdata");
});

// =========== 1.头部搜索 ===========
let loading = ref(false);
let pagination = reactive<{ [x: string]: any }>({
  total: 0, //总数
  pageNumber: 1, //页数
  pageSize: 20,
});
// 查询
let search = ref<any>({
  status: "0",
  jobNumber: "", //工号
  partDrawingNumber: "", //部件图号
  momCompDrawNo: "", //零件图号
  startTime: "",
  endTime: "",
});
let showtime = ref(false);
// 按ID计算偏移量并滑动
const scrollToTargetById = (targetId) => {
  if (!listRef.value) return;
  // 1. 查找目标元素（通过data-id属性）
  const targetEl = listRef.value.querySelector(`[data-id="${targetId}"]`);
  if (!targetEl) return;
  // 2. 计算偏移量（容器滚动高度 = 目标元素顶部距离 - 容器顶部）
  const containerTop = listRef.value.getBoundingClientRect().top;
  const targetTop = targetEl.getBoundingClientRect().top;
  const scrollOffset = targetTop - containerTop + listRef.value.scrollTop;
  // 3. 平滑滚动到指定偏移量
  listRef.value.scrollTo({
    top: scrollOffset,
    behavior: "smooth",
  });
};
// 监听滚动
const handleScroll = () => {
  // console.log('当前滚动位置：', listRef.value.scrollTop);
};
// 撤回
async function withdrawReportData(row: any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/assemblyReportService106/withdrawReportData",
    row
  );
  if (res.status == 200) {
    ElMessage.success("操作成功!");
    loadData(1);
  } else {
    ElMessage.error(res.info);
  }
}
// 撤回
function itemchange(row: any) {
  ElMessageBox.confirm(
    "确定要撤回吗？",
    "温馨提示",
    {
      confirmButtonText: "确定",
      cancelButtonText: "取消",
      type: "warning",
    }).then(() => {
     
      withdrawReportData(row);
    }).catch(() => {

    });
}
// 选择日期区间
function DateRangeChange(values: any) {
  if (values[0] != "") {
    search.value.startTime = values[0] + " " + "00:00:00";
    search.value.endTime = values[1] + " " + "23:59:59";
  } else {
    search.value.startTime = "";
    search.value.endTime = "";
  }
  showtime.value = false;
  loadData(1);
}
// 加载数据
async function loadData(e: any) {
  if (e == 1) {
    pagination.pageNumber = 1;
  }
  listData.value = [];
  let datas: any = {
    status: search.value.status,
    momJobNumber: search.value.jobNumber,
    momPartDrawNo: search.value.partDrawingNumber,
    momCompDrawNo: search.value.momCompDrawNo,
    startTime: search.value.startTime,
    endTime: search.value.endTime,
  };
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/assemblyReportService106/getMainData",
    datas
  );
  if (res.status == 200) {
    if (res.data && res.data.length > 0) {
      res.data.forEach((item: any, index: any) => {
        item.ids = index++;
      });
    }
    listData.value = res.data || [];
    if (sessionStorage.getItem("itemdata")&&listData.value.length>0) {
      let data = sessionStorage.getItem("itemdata")||"{}";
      let itemdata = JSON.parse(data);
      setTimeout(() => {
        let id =Number(itemdata.ids)-1
        console.log(id);
        scrollToTargetById(id);
      }, 200);
    }
    sessionStorage.removeItem("itemdata");
  } else {
    listData.value = [];
    ElMessage.error(res.info);
  }
}

interface listType {
  [x: string]: any;
}
const listRef:any = ref(null);
let listData = ref<listType[]>([]);

// 点击卡片
function goTask(obj: any) {
  window.sessionStorage.setItem("searchdata", JSON.stringify(search.value));
   window.sessionStorage.setItem("itemdata", JSON.stringify(obj));
  obj.status = search.value.status;
  router.push({ name: "Assemblygx", state: { params: JSON.stringify(obj) } });
}
</script>

<style scoped>
.center_views > div,
.center_views2 > div {
  width: 47%;
  font-size: 14px;
  text-align: left;
  padding-left: 3%;
  padding-top: 12px;
}

.center_views {
  display: flex;
  flex-wrap: wrap;
  width: 95%;
  margin: auto;
  padding-bottom: 10px;
  background-color: white;
  border-radius: 5px;
  margin-top: 10px;
  box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
}

.center_views2 {
  display: flex;
  flex-wrap: wrap;
  width: 95%;
  margin: auto;
  padding-bottom: 10px;
  box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
  background-color: #c8dbee;
  border-radius: 5px;
  margin-top: 10px;
}
/* 🔥 必须配置：滚动容器固定高度 + 垂直滚动 */
.list-container {
  width: 100%;
  margin: auto;
  height: 86%; /* 高度小于列表总高度，才会出现滚动条 */
  border: 1px solid #eee;
  overflow-y: auto; /* 开启垂直滚动 */
  margin-bottom: 20px;
  padding-bottom: 40px;
  position: relative;
  top: 0;
}
.list-item {
  padding: 15px;
  border-bottom: 1px solid #f5f5f5;
}
.headerview {
  width: 50%;
  display: flex;
  align-items: center;
  padding-top: 8px;
}

.pd-btm {
  padding-bottom: 10px;
}

.load-text {
  padding: 50px 5px 100px 5px;
}
</style>
