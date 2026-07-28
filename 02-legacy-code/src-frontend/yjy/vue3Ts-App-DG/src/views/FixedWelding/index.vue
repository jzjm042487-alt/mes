<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
    <main>
      <div>
        <el-row
          :gutter="5"
          align="middle"
          justify="space-around"
          class="serchbox"
        >
          <el-col :span="24">
            <el-select
              style="width: 100%; margin-bottom: 6px"
              @change="loadData(1)"
              multiple
              clearable
              ref="selectblur"
              placeholder="状态"
              v-model="search.executionstates"
            >
              <el-option label="未执行" value="0"> </el-option>
              <el-option label="执行中" value="1"> </el-option>
              <el-option label="已完成" value="2"> </el-option>
              <!-- <el-option label="已下发" value="5"> </el-option>
            <el-option label="生产中" value="3"> </el-option> -->
              <!-- <el-option label="已驳回" value="2"> </el-option> -->
              <!-- <el-option label="已完成" value="4"> </el-option> -->
            </el-select>
            <el-input
              size="default"
              v-model="search.momjobnumber"
              @keyup.enter="loadData(1)"
              placeholder="工作号"
              style="padding-bottom: 5px; width: 49%"
            >
            </el-input>
            <el-input
              size="default"
              v-model="search.mompartsdrawingnumber"
              @keyup.enter="loadData(1)"
              placeholder="部件号"
              style="padding-bottom: 5px; width: 49%; margin-left: 1%"
            >
            </el-input>
          </el-col>
          <!-- <el-pagination
            :total="pagination.total"
            :current-page="pagination.pageNumber"
            :page-size="pagination.pageSize"
            @current-change="loadDataclick"
            layout="total, prev, pager, next ,slot"
            background
            small
            style="margin: 0 0 0 auto"
          ></el-pagination> -->
        </el-row>
        <!-- 卡片列表 -->
        <ListCard
          :Data="listData1"
          :field-conf="fieldConf"
          :card-class-name="cardClass"
          @load-data="setCardData"
          @click-card="cardClick"
          :column="2"
        >
        </ListCard>
      </div>
    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from "@/utils/request";
const router = useRouter();
const selectblur = ref();
/* 1.特殊属性 */
interface listType {
  [x: string]: any;
}
let pagination = reactive<{ [x: string]: any }>({
  total: 0, //总数
  pageNumber: 1, //页数
  pageSize: 30,
});
// let currentPage = ref(1); //当前页码
let totality = ref(0); //数据总条数
/* 2.变量声明 */
let loading = ref(false);
let activeName = ref("9");
// 搜索
let search = reactive({
  momjobnumber: "",
  mompartsdrawingnumber: "",
  executionstates: ["0", "1"],
});
// 卡片列表
let listData1 = ref<listType[]>([]);
// 卡片字段
let fieldConf = [
  {
    label: "工  号:",
    prop: "momjobnumber",
  },

  {
    label: "状态:",
    prop: "executionstate",
    span: 1,
    format: (val: string) => {
      if (val == "0") {
        return "未执行";
      } else if (val == "1") {
        return "执行中";
      } else if (val == "2") {
        return "已完成";
      }
    },
  },
  {
    label: "部件号:",
    prop: "mompartsdrawingnumber",
  },
];
// function loadDataclick(e: any) {
//   pagination.pageNumber = e;
//   loadData("");
// }
/* 5.默认执行函数 */
onMounted(() => {
  let gh = window.localStorage.getItem("gh");
  if (gh) {
    search.momjobnumber = gh;
  }
  let bjth = window.localStorage.getItem("bjth");
  if (bjth) {
    search.mompartsdrawingnumber = bjth;
  }
  window.localStorage.removeItem("gh");
  window.localStorage.removeItem("bjth");
  window.localStorage.removeItem("jobnumber2");
  window.localStorage.removeItem("mompartsdrawingnumber2");
  document.title = "固定焊报工";
  loadData(1);
});

// 查询、加载
async function loadData(e: any) {
  if (e == 1) {
    pagination.pageNumber = 1;
  }
  loading.value = true;
  let query: any = { ...search };
  query.executionstates = query.executionstates.toString();
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/findGdhPlanList333/" +
      pagination.pageSize +
      "/" +
      pagination.pageNumber,
    {
      ...query,
      // componenttype: activeName.value,
    }
  );
  loading.value = false;
  selectblur.value.blur();
  if (res.code == 200) {
    res.data.forEach((item: any) => {
      item.dwcnumber = Number(item.apscurrentnum) - Number(item.finishednum);
    });
    // pagination.total = res.totality || 0;
    listData1.value = res.data || [];
    totality.value = res.totality;
  }
}

// 加载更多
function setCardData(cb: Function) {
  cb && cb();
}

// 点击卡片
function cardClick(obj: any, index: any) {
  obj["activeName"] = activeName.value;
  window.localStorage.setItem("gh", search.momjobnumber);
  window.localStorage.setItem("jobnumber2", obj.momjobnumber);
  window.localStorage.setItem(
    "mompartsdrawingnumber2",
    obj.mompartsdrawingnumber
  );
  window.localStorage.setItem("bjth", search.mompartsdrawingnumber);
  router.push({
    name: "FixedWeldingindex2",
    state: { params: JSON.stringify(obj) },
  });
}
function cardClass(item: any) {
  // if (item.productionstatus == 0) {
  //     return 'green'
  // }
  return "";
}
</script>

<style scoped>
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

.serchbox {
  padding: 5px;
}
</style>
