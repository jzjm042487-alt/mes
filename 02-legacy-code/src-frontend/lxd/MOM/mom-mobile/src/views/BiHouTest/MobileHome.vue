<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="activetab" class="fill-tabs" @tab-change="loadData" stretch style="height: 100%;">
        <el-tab-pane :label="item.label" :name="item.name" class="fx-col" v-for="item in Tabs">
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <DialogPicker :list-data="jobOpt" :loading="selectLoading" @submit="jobChange" title="工号选择" :filter="true"
              v-model="item['query']['momjobnumber']"></DialogPicker>
            </el-col>
            <el-col :span="12">
              <DialogPicker :list-data="partOpt" :loading="selectLoading" @submit="partChange" title="部件号选择" :filter="true" @init="getpartOpt"
              v-model="item['query']['mompartsdrawingnumber']"></DialogPicker>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <DialogPicker :list-data="compOpt" :loading="selectLoading" @submit="" title="零件图号选择" :filter="true" @init="getcompOpt"
              v-model="item['query']['momcomponentdrawingno']"></DialogPicker>
            </el-col>
            <el-col :span="12">
              <el-input v-model='item["query"]["mombatchno"]' @keyup.enter="loadData" placeholder="批次号">
                <template #append><el-icon @click="confirmClick" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>
          <el-row align="middle" justify="end" class="aside-search">
            <el-col :span="24">
              <el-pagination :total="isPagination.total" v-model:current-page="pageNum"
                :page-size="isPagination.pageSize" layout="total, prev, pager, next ,slot" background small
                :pager-count="5" style="margin: 0 0 0 auto;"></el-pagination>
            </el-col>
          </el-row>
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" @click-card="CardClick">
          </ListCard>


        </el-tab-pane>
      </el-tabs>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, onActivated, computed } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import DialogPicker from "@/components/DialogPicker.vue";
import { reactive } from "vue";

const router = useRouter();

/* ✨ 默认执行函数 */
onActivated(() => { loadData(); getjobOpt(); });

// =========== 1.头部搜索 ===========

// 搜索
function confirmClick() {
  isPagination.currentPage = 1;
  loadData();
}
// 表单值
let activetab = ref<number>(0); // 状态 0未执行   1已执行

const Tabs = reactive<any[]>([
  { name: 0, label: '待执行' , query :{
    momjobnumber: "", //工号
    mompartsdrawingnumber: "", //部件图号
    momcomponentdrawingno: "", //零件图号
    mombatchno:"", //批次号
    momby7:0,
    } },
  { name: 1, label: '已执行' , query :{
    momjobnumber: "", //工号
    mompartsdrawingnumber: "", //部件图号
    momcomponentdrawingno: "", //零件图号
    mombatchno:"", //批次号
    momby7:1,
  } },
])
// 分页器
const isPagination = reactive({
  currentPage: 1,
  pageSize: 20,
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
    loadData();
  }
})

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([])
// 卡片字段
let fieldConf = computed(() => { 
  if (activetab.value === 0) {
    return [{
      label: "工号:",
      prop: "momjobnumber",
    }, {
      label: "部件图号:",
      prop: "mompartsdrawingnumber",
    }, {
      label: "管屏图号:",
      prop: "momcomponentdrawingno",
    }, {
      label: "管屏批次号:",
      prop: "mombatchno",
    }, {
      label: "生产时间:",
      prop: "momcreateeditcreatedon",
    },]
  } else {
    return [{
      label: "工号:",
      prop: "momjobnumber",
    }, {
      label: "部件图号:",
      prop: "mompartsdrawingnumber",
    }, {
      label: "管屏图号:",
      prop: "momcomponentdrawingno",
    }, {
      label: "管屏批次号:",
      prop: "mombatchno",
    }, {
      label: "生产时间:",
      prop: "momcreateeditcreatedon",
    }, {
      label: "检测时间:",
      prop: "momby19",
    },]
  }
})

const selectLoading = ref(false);
const jobOpt = ref<any[]>([]);
const partOpt = ref<any[]>([]);
const compOpt = ref<any[]>([]);

/* ✨ 函数 */

// 查询
async function loadData() {
  let res = await $post(`/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findToDoWallThicknessXBK/${isPagination.pageSize}/${isPagination.currentPage}`, 
  Tabs[activetab.value]["query"])
  listData.value = res.data || [];
  isPagination.total = Number(res.totality) || 0;
}

// 点击卡片
function CardClick(row: any) {
  router.push({ name: 'BihouTask', state: { params: JSON.stringify(row), status: activetab.value } })
}

//查询工号列表
function getjobOpt() {
  $post(`/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findMomJobnumber`, {}, false).then((res) => {
    jobOpt.value = res.data?.map((item:any) => {
      return { label:item.momjobnumber,value:item.momjobnumber }
    }) || [];
  })
}
const jobChange = (val:string)=>{
  Tabs[activetab.value]["query"]["momjobnumber"] = val;
  Tabs[activetab.value]["query"]["momcomponentdrawingno"] = "";
  Tabs[activetab.value]["query"]["mompartsdrawingnumber"] = "";
  partOpt.value = [];
  compOpt.value = [];
}
//查询部件号列表
function getpartOpt() {
  if (Tabs[activetab.value]["query"]["momjobnumber"]) {
    selectLoading.value = true;
    $post(`/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findMomPartsdrawingnumber`, Tabs[activetab.value]["query"], false).then((res) => {
      selectLoading.value = false;
      partOpt.value = res.data.map((item:any)=>{
        return { label:item.mompartsdrawingnumber,value:item.mompartsdrawingnumber }
      });

    })
  }
}
const partChange = ()=>{
  Tabs[activetab.value]["query"].momcomponentdrawingno = "";
  compOpt.value = [];
}
//查询零件号列表
function getcompOpt() {
  if (Tabs[activetab.value]["query"].mompartsdrawingnumber) {
    selectLoading.value = true;
    $post(`/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findMomcomponentdrawingno`, Tabs[activetab.value]["query"], false).then((res) => {
      selectLoading.value = false;
      compOpt.value = res.data.map((item:any)=>{
        return { label:item.momcomponentdrawingno,value:item.momcomponentdrawingno }
      });
    })
  }
}


</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}

.select-mask {
  width: 70%;
}
</style>