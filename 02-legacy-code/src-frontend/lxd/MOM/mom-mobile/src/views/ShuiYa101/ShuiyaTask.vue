<template>
  <div class="mobileForm fx-col">
    <!-- 表单 -->
    <div class="fx-fill">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <!-- 搜索 -->
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
            <el-col :span="12">
              <div style="position: relative;" class="filter-item">
                <el-input size="default" v-model="routeQuery.batchno" placeholder="批次号" @keyup.enter="loadData">
                </el-input>
              </div>
            </el-col>

            <el-col :span="12">
              <div style="position: relative;" class="filter-item">
                <el-input size="default" v-model="routeQuery.componentno" placeholder="零件图号" @keyup.enter="loadData">
                  <template #append><el-icon @click="loadData" style="color:#409eff ;">
                      <Search />
                    </el-icon></template>
                </el-input>
              </div>
            </el-col>
          </el-row>

          <el-row align="middle" justify="end" class="aside-search">
            <el-col :span="20">
              <el-pagination :total="isPagination.total" v-model:current-page="pageNum"
                :page-size="isPagination.pageSize" layout="total, prev, pager, next ,slot" background small
                :pager-count="5" style="margin: 0 0 0 auto;"></el-pagination>
            </el-col>

          </el-row>
          <div class="fx-fill fx-warp">
            <el-checkbox v-for="(item) in listShowData" :key="item.did" v-model="item.check" class="c-box"
              @change="(s: boolean) => { updateCache(s, item) }">
              <template #default>
                <span class="no-label"> {{ item.batchno }} </span>
              </template>
            </el-checkbox>
          </div>
          <el-button round size="large" type="primary" @click="clickSubmit" v-if="editAble" style="margin:10px;">报
            工</el-button>
        </div>
      </div>
    </div>
    <!-- 弹窗 -->
    <UserSelect @refresh="loadData" @submit="submitForm" ref="USERSLECT">
    </UserSelect>
  </div>
</template>
<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, reactive, ref, } from "vue";
import { $post } from "@/utils/request";
import { ElMessage } from "element-plus";
import UserSelect from "@/components/UserSelect.vue";
import cache from "@/utils/cache";


const editAble = ref(true);
let RefreshTimer: any = null;
//上一个页面的传参
let routeQuery = reactive({
  id: "",
  momplanquantity: "",//需求数量
  momcompletedquantity: "",//完成数量
  jobnumber: "",//工号
  partno: "",//部件图号
  componentno: "",//零件图号
  batchno: "",//批次号
})

const momtype = 2;

const formid = ref("");

// 分页器
const isPagination = reactive({
  currentPage: 1,
  pageSize: 50,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})
// 页数
let pageNum = computed({
  get() {
    return isPagination.currentPage;
  },
  set(val: number) {
    if (isPagination.currentPage == val) {
      return;
    }
    isPagination.currentPage = val;
  }
})
// 弹窗
const USERSLECT = ref();
let listData = ref<any[]>([]);
let cacheData: { [id: string]: any } = {}; // 用于记录选中的数据
const listShowData = computed(() => {
  return listData.value.slice(isPagination.pageSize * (isPagination.currentPage - 1), isPagination.pageSize * isPagination.currentPage);
});

/* ✨ 函数 */

// 加载信息
function loadData() {
  let query = {
    batchno: routeQuery.batchno,
    componentno: routeQuery.componentno,
    jobnumber: routeQuery.jobnumber,//工号
    partno: routeQuery.partno,//部件图号
    type: 1,// 详情
    momtype: momtype,//接口类型 水压
    status: Number(!editAble.value),//完工状态
  };
  // 使用/mock开头的是模拟接口
  $post('/api/dgmompt/dgmomgl/v1.0/teamPlan/getTeamPlanListData101', query,).then((res) => {
    if (res.status === 200) {
      if (Array.isArray(res.data)) {
        res.data.forEach((v: any) => {
          v.applicationsnumber = 1;
          v.momtype = momtype;
          v.check = cacheData[v.did]? true : false;
        })
        formid.value = res.formid;
        listData.value = res.data;
        isPagination.total = res.data.length;
      }
    }
  });

}

function clickSubmit() {
  USERSLECT.value.init();
}
// 报工
async function submitForm(userData: any) {
  const userIds = userData.map((item: any) => item.id);;
  let query: any = { data: [] };
  query.data = Object.values(cacheData);
  query.data.forEach((row: any) => {
    row.collaborator = userIds;
  })
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/teamPlan/reportingWork101', query);
  if (res.status === 200) {
    ElMessage.success('报工成功')
    USERSLECT.value.cancel();
    setTimeout(() => {
      const firstdata = query.data[0];
      window.location.href = `/clf/mobile/index.html#/Qualitytesting_ZLJC?gh=${firstdata.jobnumber}&luciflag=101&bjth=${firstdata.partno}&gpth=${firstdata.componentno}&formid=${formid.value}&waterpressure=true&checkedassemblyBatchNoList=${encodeURIComponent(JSON.stringify(query.data.map((v: any) => v.batchno)))}`;
    }, 600);
    // loadData();
  }
}


// 更新缓存
function updateCache(status: boolean, item: any) {
  if (status) {
    cacheData[item.did] = item;
  } else {
    delete cacheData[item.did];
  }
}
/* ✨默认执行函数  */
onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    editAble.value = history.state.tab === "0";
    Object.assign(routeQuery, params);
  }
  loadData();
  RefreshTimer = setInterval(() => {
    const size = cache.session.get("baseSize");
    if (size && document.documentElement.style.fontSize !== size) {
      // window.location.reload();

      // 当前页面宽度相对于 750 宽的缩放比例，可根据自己需要修改。
      const scale = document.documentElement.clientWidth / 390;
      // 设置页面根节点字体大小
      document.documentElement.style.fontSize =
        100 * Math.min(scale, 2) + 'px';
      cache.session.set("baseSize", document.documentElement.style.fontSize);
      loadData();
    }
  }, 400)
})
onBeforeUnmount(() => {
  clearInterval(RefreshTimer);
})
</script>

<style scoped>
.mobileForm {
  position: relative;
  height: 100%;
  overflow: auto;
  background-color: #fff;
}

.c-box {
  padding: 20px 7px;
  margin: 5px 10px;
  width: 45%;
  margin-right: 0;
  border: 1px solid rgba(57, 66, 100, .4);
  border-radius: 10px;
  box-sizing: border-box;
  background-color: #fafafa;
  box-shadow: 2px 2px 4px 0 rgba(57, 66, 100, .08);
}

.c-box.is-checked {
  background-color: var(--igix-checked);
}

.c-box.is-checked .no-label {
  color: #333 !important;
}

.fx-warp {
  align-content: flex-start;
  padding-top: 10px;
  padding-bottom: 100px;
}

.no-label {
  font-size: 20px;
  letter-spacing: 4px;
}
</style>
