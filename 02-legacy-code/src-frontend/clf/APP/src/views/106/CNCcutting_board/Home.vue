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
                    style="width: 100%"
                    v-model="search.momPartsDrawingNumber"
                    @keyup.enter="loadData(1)"
                    placeholder="部件图号"
                  >
                  </el-input>
                </div>
                <div class="headerview">
                  <el-input
                    size="default"
                    clearable
                    style="width: 98%"
                    v-model="search.material"
                    @keyup.enter="loadData(1)"
                    placeholder="材质"
                  >
                  </el-input>
                </div>
                <div class="headerview">
                  <el-input
                    size="default"
                    clearable
                    style="width: 100%"
                    v-model="search.typesettingNo"
                    @keyup.enter="loadData(1)"
                    placeholder="排版图号"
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
          <ListCard
            :Data="listData"
            :field-conf="fieldConf"
            @click-card="goTask"
            :column="2"
          >
          </ListCard>
        </div>
      </div>
    </main>
  
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import ListCard from "@/components/listCard.vue";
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
  document.title = "数控切板报工";
  let params = {};
  params = route.query;
  // 获取缓存的筛选条件
  let searchdata = sessionStorage.getItem("searchdata")||"{}";
  Object.assign(search.value, JSON.parse(searchdata));
  activeName.value = search.value.status + "";
  loadData(1);
});

// =========== 1.头部搜索 ===========
let loading = ref(false);
let pagination = reactive<{ [x: string]: any }>({
  total: 0, //总数
  pageNumber: 1, //页数
  pageSize: 20,
});
const selectblur = ref();
// 查询
let search = ref<any>({
  status: "0",
  jobNumber: "", //工号
  momPartsDrawingNumber: "", //部件图号
  material: "", //材质
  typesettingNo: "", //排版图号
});

// 加载数据
async function loadData(e: any) {
  if (e == 1) {
    pagination.pageNumber = 1;
  }
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/numericalControlService106/getNumericalControlData",
    search.value
  );
  if (res.status == 200) {
    listData.value = res.data || [];
  } else {
    listData.value = [];
    ElMessage.error(res.info);
  }
}

// 分页点击
function loadDataclick(e: any) {
  pagination.pageNumber = e;
  loadData("");
}

interface listType {
  [x: string]: any;
}
let listData = ref<listType[]>([]);
// 卡片字段
let fieldConf = [
  {
    label: "工作号:",
    prop: "jobNumber",
  },
  {
    label: "部件图号:",
    prop: "partsDrawingNumber",
  },
  {
    label: "材质:",
    prop: "material",
  },
  {
    label: "尺寸:",
    prop: "momSize",
  },
  {
    label: "排版图号:",
    prop: "typesettingNo",
  },
  {
    label: "计划时间:",
    prop: "issuedTime",
  },
  {
    label: "壁厚:",
    prop: "wallThickness",
  },
  {
    label: "原料排料量:",
    prop: "yclPlNumber",
  },
];

// 点击卡片
function goTask(obj: any) {
  window.sessionStorage.setItem("searchdata", JSON.stringify(search.value));
  obj.status = search.value.status;
  router.push({
    name: "CNCcutting_board_detail",
    state: { params: JSON.stringify(obj) },
  });
}
</script>
<style scoped>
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
