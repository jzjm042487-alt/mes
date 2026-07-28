<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
    <main class="fx-fill" style="overflow: hidden">
      <div class="fill-tabs">
        <div style="width: 100%; margin: auto; position: relative">
          <el-tabs
            v-model="activeName"
            class="demo-tabs full-width-tabs"
            @tab-click="handleClick"
          >
            <el-tab-pane label="手动上料" name="0"></el-tab-pane>
            <el-tab-pane label="自动生成" name="1"></el-tab-pane>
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
              <div style="display: flex; flex-wrap: wrap">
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
                  <el-select
                    style="width: 98%"
                    v-model="search.status"
                    @change="loadData(1)"
                    placeholder="状态"
                  >
                    <el-option label="待完成" value="0"></el-option>
                    <el-option label="已完成" value="1"></el-option>
                  </el-select>
                </div>
                <div class="headerview" style="width: 100%" v-if="activeName === '1'">
                  <el-select ref="selectblur"
                    style="width: 98%" clearable filterable
                    v-model="search.momLength" @visible-change="(visible) => {getQueryLengthList(visible)}"
                    @change="loadData(1)"
                    placeholder="长度" v-loading="loading2"
                  >
                    <el-option v-for="item in LengthList" :key="item" :label="item" :value="item"></el-option>
                  </el-select>
                </div>
                <div class="headerview" style="width: 100%">
                  <el-input
                    size="default"
                    clearable
                    style="width: 98%"
                    v-model="search.momPartDrawNo"
                    @keyup.enter="loadData(1)"
                    placeholder="部件图号"
                  >
                    <template #append
                      ><el-icon @click="loadData(1)" style="color: #409eff">
                        <Search /> </el-icon
                    ></template>
                  </el-input>
                </div>
              </div>
            </el-col>
            <el-pagination
              :total="pagination.total"
              :current-page="pagination.pageNumber"
              :page-size="pagination.pageSize"
              @current-change="loadDataclick"
              layout="total, prev, pager, next ,slot"
              background
              :size="'small'"
              style="margin: 8px 0 0 auto"
            ></el-pagination>
          </el-row>
          <div class="list-container" v-if="listData.length>0" ref="listRef">
            <div
              v-for="(item, index) in listData"
              :data-id="item.ids"
              @click="goTask(item)"
              :key="item.ids"
            >
              <!-- 手动上料 -->
              <div class="center_views" v-if="activeName === '0'">
                <div><span>序号：</span>{{ index + 1 }}</div>
                <div><span>工号：</span>{{ item.momJobNumber }}</div>
                <div style="width: 100%">
                  <span>部件图号：</span>{{ item.momPartDrawNo }}
                </div>
              </div>
              <!-- 自动生成 -->
              <div class="center_views" v-else>
                <div
                  style="
                    width: 100%;
                    text-align: center;
                    font-size: 20px;
                    font-weight: 600;
                  "
                >
                  <span>长度：</span>{{ item.momLength }}
                </div>
                <div><span>工号：</span>{{ item.momJobNumber }}</div>
                <div style="width: 100%;"><span>部件图号：</span>{{ item.momPartDrawNo }}</div>
                <div><span>产线：</span>{{ item.momLineName }}</div>
                <div><span>接长形式：</span>{{ item.momExtendForm }}</div>
                <div><span>接长长度：</span>{{ item.momCompLength }}</div>
                <div><span>材质：</span>{{ item.momQuality }}</div>
                <div><span>规格：</span>{{ item.momSpecification }}</div>
                <div><span>左倒角：</span>{{ item.momLeftChamfer }}</div>
                <div><span>右倒角：</span>{{ item.momRightChamfer }}</div>

                <div><span>数量：</span>{{ item.momIssuedQuantity }}</div>
                <div style="width: 100%" class="fx-c-c" v-if="search.status==0">
                  <el-button type="primary" @click="save_change(item)"
                    >确认上料</el-button
                  >
                </div>
              </div>
            </div>
          </div>
          <div class="empty" v-else>
              <van-empty description="暂无数据" />
            </div>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import { $post } from "@/utils/request";
import { TabsPaneContext, ElMessage,ElMessageBox } from "element-plus";
const router = useRouter();
const route = useRoute();
let activeName = ref("0"); //first
const handleClick = (tab: TabsPaneContext, event: Event) => {
  search.value.momAuto = tab.index;
  loadData(1);
};
onMounted(() => {
  document.title = "坡口上料";
  let params = {};
  params = route.query;
  // 获取缓存的筛选条件
  let searchdata = JSON.parse(sessionStorage.getItem("searchdata") || "{}");
  Object.assign(search.value, searchdata);
  sessionStorage.removeItem("searchdata");
  activeName.value = search.value.momAuto + "";
  loadData(1);
});
let pagination = reactive<{ [x: string]: any }>({
  total: 0, //总数
  pageNumber: 1, //页数
  pageSize: 20,
});
// =========== 1.头部搜索 ===========
let selectblur = ref();
let loading = ref(false);
let loading2 = ref(false);
let listRef:any = ref(null);
// 查询
let search = ref<any>({
  momAuto: "0",
  status: "0",
  momJobNumber: "", //工号
  momPartDrawNo: "", //部件图号
  momLength: "", //长度
});
interface listType {
  [x: string]: any;
}
let LengthList = ref<any[]>([]);
let listData = ref<listType[]>([]);
function loadDataclick(e: any) {
  pagination.pageNumber = e;
  loadData("");
}
// 查询长度下拉数据
async function getQueryLengthList(data:any) {
   if (!data) {
      selectblur.value.blur();
      return
    }
  loading2.value = true;
      let res = await $post(
        "/api/dgmompt/dgmomgl/v1.0/grooveFeedingService103/QueryLengthList",
        {
          status: search.value.status,
          momAuto: "1",
          momJobNumber: search.value.momJobNumber,
          momPartDrawNo: search.value.momPartDrawNo,
        },false
      );
      loading2.value = false;
      if (res.status == 200) {
           LengthList.value = res.data || [];
      } else {
        LengthList.value = [];
        ElMessage.error(res.info || "查询长度下拉数据失败");
      }
}
async function IssueControl(row:any) {
   let datas = { ...row };
      datas.momAuto = "1"; //自动生成
      datas.destination = "2";
      let res = await $post(
        "/api/dgmompt/dgmomgl/v1.0/grooveFeedingService103/IssueControl",
        datas
      );
      if (res.status == 200) {
            ElMessage.success(res.info);
            setTimeout(() => {
                loadData(1);
            }, 500);
      } 
}
// 确认上料
async function save_change(row:any) {
  ElMessageBox.confirm("确定要上料吗？", "温馨提示", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning",
  })
    .then(() => {
     IssueControl(row)
  }).catch(() => {});
}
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
// 加载数据
async function loadData(e: any) {
  let datas = { ...search.value };
  datas.currentPage = pagination.pageNumber;
  datas.pageSize = pagination.pageSize;
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/grooveFeedingService103/QueryGrooveFeedingHome",
    datas
  );
  if (res.status == 200) {
    listData.value = res.data || [];
    pagination.total = res.total || 0;
    if (res.data && res.data.length > 0) {
      res.data.forEach((item: any, index: any) => {
        item.ids = index++;
      });
    }
    if (sessionStorage.getItem("itemdata") && listData.value.length > 0) {
      let itemdata = JSON.parse(sessionStorage.getItem("itemdata")||'{}');
      setTimeout(() => {
        scrollToTargetById(itemdata.ids);
      }, 200);
    }
    sessionStorage.removeItem("itemdata");
  } else {
    listData.value = [];
    pagination.total = 0;
    ElMessage.error(res.info);
  }
}

// 点击卡片
function goTask(obj: any) {
  if (activeName.value === "1") {
    return;
  }
  window.sessionStorage.setItem("itemdata", JSON.stringify(obj));
  window.sessionStorage.setItem("searchdata", JSON.stringify(search.value));
  obj.status = search.value.status;
  router.push({
    name: "loadingfeeding",
    state: { params: JSON.stringify(obj) },
  });
}
</script>
<style scoped>
.center_views > div > span {
  font-weight: 600;
}
.center_views > div,
.center_views2 > div {
  width: 47%;
  font-size: 15px;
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
/* 🔥 必须配置：滚动容器固定高度 + 垂直滚动 */
.list-container {
  width: 100%;
  margin: auto;
  height: 91.5%; /* 高度小于列表总高度，才会出现滚动条 */
  border: 1px solid #eee;
  overflow-y: auto; /* 开启垂直滚动 */
  margin-bottom: 20px;
  padding-bottom: 40px;
  position: relative;
  top: 0;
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
