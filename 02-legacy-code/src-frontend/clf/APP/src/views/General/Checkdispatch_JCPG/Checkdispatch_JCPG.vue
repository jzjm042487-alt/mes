<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
    <main class="fx-fill" style="overflow: hidden">
      <div class="fill-tabs">
        <div class="el-tab-pane fx-col">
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
                    style="width: 97%"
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
                    v-model="search.partDrawingNumber"
                    @keyup.enter="loadData(1)"
                    placeholder="部件图号"
                  >
                  </el-input>
                </div>
                <div class="headerview">
                  <el-input
                    size="default"
                    clearable
                    style="width: 97%"
                    v-model="search.dispatchOrderId_componentDrawingNumber"
                    @keyup.enter="loadData(1)"
                    placeholder="零件图号"
                  >
                  </el-input>
                </div>
                <div class="headerview">
                  <el-input
                    size="default"
                    clearable
                    style="width: 100%"
                    v-model="search.qcStandardName"
                    @keyup.enter="loadData(1)"
                    placeholder="检验标准"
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
              small
              style="margin: 10px 0 0 auto"
            ></el-pagination>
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
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from "@/utils/request";
import utils from "@/utils/utils";
onMounted(() => {
  document.title = "检查派工";
  if (history.state.params) {
    const params = history.state.params;
    Testingtype.value = params;
  }
  let datas= JSON.parse(sessionStorage.getItem('searchdata')||'{}');
  Object.assign(search.value, datas);
   loadData("");
});

// =========== 1.头部搜索 ===========
let Testingtype = ref();
let loading = ref(false);
let pagination = reactive<{ [x: string]: any }>({
  total: 0, //总数
  pageNumber: 1, //页数
  pageSize: 10,
});
// 卡片字段
let fieldConf = [
  {
    label: "工作号:",
    prop: "jobNumber",
  },
  {
    label: "部件图号:",
    prop: "partDrawingNumber",
  },
  {
    label: "零件图号:",
    prop: "dispatchOrderId_componentDrawingNumber",
  },
  {
    label: "质检点位:",
    prop: "qcPointTypeName",
  },
  {
    label: "检验标准:",
    span: 2,
    prop: "qcStandardName",
  },
  {
    label: "关联工序:",
    span: 2,
    prop: "glgx",
  },
];
// 查询
let search = ref<any>({
  jobNumber: "", //工号
  partDrawingNumber: "", //部件图号
  dispatchOrderId_componentDrawingNumber: "", //零件图号
  qcStandardName: "", //检验标准
  taskStatus: "1", //状态 任务状态(任务状态-0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完
  qcTaskType: "2",
});
const router = useRouter();

// 加载数据
async function loadData(e: any) {
  if (e == 1) {
    pagination.pageNumber = 1;
  }
  let data: any = {
    datalist: [],
    IsUsePagination: true,
    pageNumber: pagination.pageNumber,
    pageSize: pagination.pageSize,
  };
  for (let i in search.value) {
    if (search.value[i]) {
      data.datalist.push({
        name: i,
        value: search.value[i],
        Compare:
          i == "jobNumber" ||
          i == "partDrawingNumber" ||
          i == "dispatchOrderId_componentDrawingNumber" ||
          i == "qcStandardName"
            ? 6
            : 0,
      });
    }
  }
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter",
    utils.axiosdata(data)
  );
  // console.log('获取列表数据',res);
  if (res.returnValue.result.length > 0) {
    res.returnValue.result.forEach((item: any) => {
      if (item.dispatchOrderId) {
        item.dispatchOrderId_componentDrawingNumber =
          item.dispatchOrderId.dispatchOrderId_componentDrawingNumber;
        item.glgx =
          item.dispatchOrderId.dispatchOrderId_processName +
          "/" +
          item.dispatchOrderId.dispatchOrderId_processSerialNumber +
          "/" +
          item.dispatchOrderId.dispatchOrderId_processNo;
      }
    });
    listData.value = res.returnValue.result;
    pagination.total = res.returnValue.pagination.totalCount;
  } else {
    pagination.total = 0;
    listData.value = [];
  }
}

function loadDataclick(e: any) {
  pagination.pageNumber = e;
  loadData("");
}

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any;
}
let listData = ref<listType[]>([]);
// 点击卡片
function goTask(obj: any) {
  window.sessionStorage.setItem("searchdata", JSON.stringify(search.value));
  router.push({
    name: "Checkdispatch_JCPGdetail",
    state: { params: JSON.stringify(obj) },
  });
}
</script>

<style scoped>
.Testingtype {
  position: absolute;
  left: 0;
  top: 10px;
  z-index: 3;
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

.head-box {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 500;
  max-width: 100%;
  white-space: nowrap;
  text-overflow: ellipsis;
  color: #333;
  font-size: 17px;
}
.head-box::after {
  content: "";
}

.load-text {
  padding: 50px 5px 100px 5px;
}
</style>
