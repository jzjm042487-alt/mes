<template>
  <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="activeTab" class="fill-tabs" @tab-change="tabChange" stretch style="height: 100%;">

        <el-tab-pane :label="pane.label" class="fx-col dbl-search" v-for="pane in paneList" :name="pane.name">
          <!-- 搜索 -->
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
            <el-col :span="12">
              <div style="position: relative;" class="filter-item">
                <div class="select-mask" @click="drawerOpen(2)"></div>
                <el-input size="default" v-model="momjobnumber" placeholder="工作号" suffix-icon="ArrowDown">
                </el-input>
              </div>
            </el-col>

            <el-col :span="12">
              <div style="position: relative;" class="filter-item">
                <div class="select-mask icon-mask" @click="drawerOpen(3)"></div>
                <el-input size="default" v-model="partno" placeholder="部件号" suffix-icon="ArrowDown">
                </el-input>
              </div>
            </el-col>

            <el-col :span="12">
              <div style="position: relative;" class="filter-item">
                <el-select v-model="formData.momstarttime" placeholder="年度" clearable>
                    <el-option v-for="item in yearOpt" :key="item" :label="item" :value="item">
                      {{ item }}年
                    </el-option>
                </el-select>
              </div>
            </el-col>
            <el-col :span="12">
              <div style="position: relative;" class="filter-item fx">
                <div class="fx-fill">
                  <el-select v-model="formData.momendtime" placeholder="月度" clearable>
                      <el-option v-for="item in 12" :key="item" :label="item" :value="item">
                        {{ item }}月
                      </el-option>
                  </el-select>
                </div>
                <el-button type="primary" @click="loadData">
                  <el-icon><Search /></el-icon>
                </el-button>
              </div>
            </el-col>
            <el-pagination :total="formData.total" v-model:current-page="pageNum" :page-size="formData.pageSize"
              layout="total, prev, pager, next ,slot" background small :pager-count="5"
              style="margin: 0 0 0 auto;"></el-pagination>
          </el-row>
          <!-- 卡片列表 -->
          <ListCard :Data="listData1" :field-conf="fieldConf" @click-card="cardClick" 
            :column="2">
          </ListCard>
        </el-tab-pane>

      </el-tabs>
    </main>

    <!-- 弹窗等 -->
    <el-drawer v-model="drawerShow" direction="btt" class="drawer-header" size="60%">

      <van-picker v-if="drawerType === 2" :columns="filterjobNoOpt" v-model="formData.jobnumber"
        :columns-field-names="{ text: 'jobnumber', value: 'jobnumber' }" @confirm="drawerConfirm" @cancel="drawerClose"
        :loading="selectLoading" cancel-button-text="清空">
        <template #title>
          <el-input v-model="search" style="width: 200px;"></el-input>
        </template>
      </van-picker>

      <van-picker v-if="drawerType === 3" :columns="filterpartNoOpt" v-model="formData.partno"
        :columns-field-names="{ text: 'partsdrawingnumber', value: 'partsdrawingnumber' }" @confirm="drawerConfirm" @cancel="drawerClose"
        :loading="selectLoading" cancel-button-text="清空">
        <template #title>
          <el-input v-model="search" style="width: 200px;"></el-input>
        </template>
      </van-picker>
    </el-drawer>

  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, onActivated } from "vue";
import ListCard from "@/components/listCard.vue";
import { $get, $post } from '@/utils/request'
import { computed } from "vue";
import router from "@/router";

/*✨ 1.特殊属性 */
interface listType {
  [x: string]: any,
}

/* *✨ 2.变量声明 */
let loading = ref(false);
// 标签页
const activeTab = ref('0');
const paneList = [
  { name: "0", label: '未完成' },
  { name: "1", label: '已完成' },
]
// 表单
let formData = reactive<{ [x: string]: any }>({
  jobnumber: [''],//工号
  partno: [''],//部件图号
  momteamname: [''],//班组 0 id 
  momendtime: 12,//月度
  momstarttime: 2024,//年度
  total: 0,//总数
  pageNumber: 1,//页数
  pageSize: 10,
})
// 页数
let pageNum = computed({
  get() {
    return formData.pageNumber;
  },
  set(val: number) {
    if (formData.pageNumber == val) {
      return;
    }
    formData.pageNumber = val;
    loadData();
  }
})

//工号回显
let momjobnumber = ref("");
//部件号回显
let partno = ref("");
let yearOpt = ref<number[]>([]);



// drawer loading
let selectLoading = ref(false);
let search = ref('');

//工号列表
let jobNoOpt = ref<any[]>([]);
let filterjobNoOpt = computed(() => {
  if (search.value === '') {
    return jobNoOpt.value
  }
  return jobNoOpt.value.filter((item: any) => {
    return item.jobnumber.indexOf(search.value) !== -1
  })
})
//部件号列表
let partNoOpt = ref<any[]>([]);
let filterpartNoOpt = computed(() => {
  if (search.value === '') {
    return partNoOpt.value
  }
  return partNoOpt.value.filter((item: any) => {
    return item.partsdrawingnumber.indexOf(search.value) !== -1
  })
})

/* ✨ 弹窗 */
let drawerShow = ref(false);
let drawerType = ref(0);
//打开弹窗选择
function drawerOpen(type: number) {
  drawerType.value = type;
  drawerShow.value = true;
  if (type===3) {
    if (momjobnumber.value=='') {
      getPartNoOpt('undefined');
    }else{
      getPartNoOpt(momjobnumber.value);
    }
  }
}
//弹窗清空
function drawerClose() {
  switch (drawerType.value) {
    case 2:
      formData.jobnumber.fill('');
      momjobnumber.value = "";
      break;
    case 3:
      formData.partno.fill('');
      partno.value = "";
      break;
    default:
      break;
  }
  drawerShow.value = false;
  search.value = ''
}
// 弹窗确认
function drawerConfirm(e: { selectedValues: any }) {
  const { selectedValues } = e;
  switch (drawerType.value) {
    case 2:
      formData.jobnumber = selectedValues;
      formData.partno.fill('');
      momjobnumber.value = selectedValues[0];
      partno.value = "";
      break;
    case 3:
      formData.partno = selectedValues;
      partno.value = selectedValues[0];
      break;
    default:
      break;
  }
  drawerShow.value = false;
  search.value = ''
}

// 卡片列表
let listData1 = ref<listType[]>([]);
// 卡片字段
let fieldConf = [{
  label: '工号:',
  prop: 'jobnumber',
}, {
  label: '部件号:',
  prop: 'partno'
}, {
  label: '需求数量:',
  prop: 'momplanquantity',
}, {
  label: '完成数量:',
  prop: 'momcompletedquantity',
},]



/* ✨3.事件函数 */

// 查询、加载
async function loadData() {
  let query = {
    jobnumber: momjobnumber.value,//工号
    partno: partno.value,//部件图号
    currentPage: formData.pageNumber,
    pageSize: formData.pageSize,
    momtype:2,//接口类型
    status:activeTab.value,//完工状态
    momstarttime:formData.momstarttime,
    momendtime:formData.momendtime,
  };
  // 使用/mock开头的是模拟接口
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/teamPlan/getTeamPlanListData', query,)
  if (res.status === 200) {
    listData1.value = res.data;
    formData.total = res.totality;
  }
}

// 获取班组、工号
async function getGroupOpt() {
  selectLoading.value = true;
  Promise.all([
    $get('/api/dgmompt/dgmomgl/v1.0/teamPlan/getJobNumberData', {}, false).then((res) => {
      jobNoOpt.value = res.data;
    })
  ]).then((res) => {
    selectLoading.value = false;
  })
}
// 获取部件号
async function getPartNoOpt(jobnumber:string) {
  selectLoading.value = true;
  let  res = await  $get('/api/dgmompt/dgmomgl/v1.0/teamPlan/getPartNoData/'+jobnumber, {}, false)
  partNoOpt.value = res.data;
  selectLoading.value = false;
}
/* ✨4.功能按钮函数 */

// 点击tab切换
const tabChange = (tabName: string) => {
  loadData();
}
// 点击卡片
function cardClick(obj: object, index: any) {
  if (activeTab.value==='0') {
    router.push({name:'YoubaoTask', state:{params:JSON.stringify(obj)}})
  }
}
/* ✨5.默认执行函数 */
onMounted(() => {
  formData.momstarttime = new Date().getFullYear();
  formData.momendtime = new Date().getMonth() + 1;
  yearOpt.value = Array.from(new Array(20), (_, i) => i + formData.momstarttime - 10);
  getGroupOpt();
})
onActivated(() => { loadData() });
</script>

<style scoped>
.icon-mask{
  width: 70%;
}
</style>