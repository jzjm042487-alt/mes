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
                    v-model="search.momJobNumber"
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
                    v-model="search.momComponentDrawNo"
                    @keyup.enter="loadData(1)"
                    placeholder="零件图号"
                  >
                    <!-- <template #append
                      ><el-icon @click="loadData(1)" style="color: #409eff">
                        <Search /> </el-icon
                    ></template> -->
                  </el-input>
                </div>
                  <div class="headerview" style="width: 100%">
                  <el-input
                    size="default"
                    clearable
                    style="width: 99%"
                    v-model="search.momShortName"
                    @keyup.enter="loadData(1)"
                    placeholder="工序短名"
                  >
                    <template #append
                      ><el-icon @click="loadData(1)" style="color: #409eff">
                        <Search /> </el-icon
                    ></template>
                  </el-input>
                </div>
              </div>
            </el-col>
          </el-row>
           <div class="list-container" ref="listRef" @scroll="handleScroll">
            <div
              v-for="(item, index) in listData"
              :data-id="item.ids" @click="goTask(item)"
              :key="item.ids"
            >
              <div class="center_views">
                <div>序号：{{index+1 }}</div>
                <div>工号：{{ item.momJobNumber }}</div>
                <div>零件图号：{{ item.momComponentDrawNo }}</div>
                <div>计划数：{{ item.momPlannedQuantity }}</div>
                <div>完成数：{{ item.momCompleteQuantity }}</div>
                <div>计划时间：{{ item.momPlanDate }}</div>
                <div>工序短名：{{ item.momShortName }}</div>
                <div style="width: 100%">
                  备料备注：{{ item.stocckComment }}
                </div>
              </div>
            </div>
          </div>
          <!-- <ListCard
            :Data="listData"
            :field-conf="fieldConf"
            @click-card="goTask"
            :column="2"
          >
          </ListCard> -->
        </div>
      </div>
    </main>
    <!-- 弹窗等 -->
    <el-drawer v-model="drawer" title="标题" direction="ltr" size="80%">
      <template #default> </template>
      <template #footer>
        <div style="flex: auto">
          <el-button @click="cancelClick" size="large">取消</el-button>
          <el-button type="primary" @click="confirmClick" size="large"
            >查询</el-button
          >
        </div>
      </template>
    </el-drawer>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import { $post } from "@/utils/request";
import { TabsPaneContext, ElMessage } from "element-plus";
const router = useRouter();
const route = useRoute();
let activeName = ref("0"); //first
const handleClick = (tab: TabsPaneContext, event: Event) => {
  search.value.status = tab.index;
  loadData(1);
};
onMounted(() => {
  document.title = "机加执行";
  let params = {};
  params = route.query;
  // 获取缓存的筛选条件
  let searchdata = sessionStorage.getItem("searchdata")||"{}";
  Object.assign(search.value, JSON.parse(searchdata));
   activeName.value=search.value.status+''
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
  momJobNumber: "", //工号
  momComponentDrawNo: "", //零件图号
  momShortName:'', //工序短名
});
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
// 加载数据
async function loadData(e: any) {
  if (e == 1) {
    pagination.pageNumber = 1;
  }
  listData.value=[]
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/machiningReportService106/getMainData",
    search.value
  );
  if (res.status == 200) {
    if (res.data && res.data.length > 0) {
      res.data.forEach((item: any, index: any) => {
        item.ids = index++;
        item.nums = item.momPlannedQuantity - item.momCompleteQuantity;
      });
    }
    listData.value = res.data || [];
     if(sessionStorage.getItem("itemdata")&&listData.value.length>0){
      let itemdata = JSON.parse(sessionStorage.getItem("itemdata")||'{}')
        setTimeout(() => {
          scrollToTargetById(itemdata.ids)
        }, 200);
    }
    sessionStorage.removeItem("itemdata");
  } else {
    listData.value = [];
    ElMessage.error(res.info);
  }
}

// 侧边弹窗
let drawer = ref(false);
// 分页点击
function loadDataclick(e: any) {
  pagination.pageNumber = e;
  loadData("");
}

function cancelClick() {
  drawer.value = false;
}
function confirmClick() {
  pagination.pageNumber = 1;
  loadData(1);
  drawer.value = false;
}

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any;
}
const listRef:any = ref(null);
let listData = ref<listType[]>([]);

// 点击卡片
function goTask(obj: any) {
  window.sessionStorage.setItem("itemdata", JSON.stringify(obj));
  window.sessionStorage.setItem("searchdata", JSON.stringify(search.value));
  router.push({ name: "partListjj", state: { params: JSON.stringify(obj) } });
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
