<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="activeTab" class="fill-tabs" @tab-change="tabChange" stretch style="height: 100%;">
        <el-tab-pane :label="item.label" :name="item.name" class="fx-col" v-for="item in Tabs">
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <el-input v-model="formData.momwarehouse" @keyup.enter="confirmClick" placeholder="仓库"></el-input>
            </el-col>
            <el-col :span="12">
              <DateSelect @submit="DateRangeChange" :value="formData.momDocumentTime"></DateSelect>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="24">
              <el-input v-model="formData.momnumber" @keyup.enter="confirmClick" placeholder="单据编号">
                <template #append><el-icon @click="loadData" style="color:#409eff ;">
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

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" @click-card="OutWarehouse">
          </ListCard>


        </el-tab-pane>
      </el-tabs>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onActivated } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import DateSelect from "@/components/DateRange.vue";
import { $get, $post } from '@/utils/request'
import { reactive } from "vue";
import { ElMessage } from "element-plus";

const router = useRouter();

/* ✨ 默认执行函数 */
onActivated(() => { loadData() });

// =========== 1.头部搜索 ===========

// 搜索
function confirmClick() {
  isPagination.currentPage = 1;
  loadData();
}
// 表单值
let formData = reactive<any>({
  momnumber: "", //单据编号
  mommaterialname: "", //物料名称
  mommaterialcode: "", //物料编码
  momweldingmaterialgrade: "", //焊材牌号
  mominspectioncode: "", //检验编码
  momwarehouse: "", //出入库仓库
  momhandledby: "", //经手人
  momapplicant: "", //申请人
  momassignmentgroup: "", //所属班组
  momjobnumber: "", //工号
  momcomponentdrawing: "", //部件图号
  momdocumentstatus: "3", //单据状态
  momdocumenttype: "5",//入库类型
  momspecifications: "", //规格
  momDocumentTime: ["", ""]
})

let activeTab = ref('3');
const Tabs = [
  { name: '3', label: '待报损' },
  { name: '1', label: '报损记录' },
]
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

const statusOpt = ["草稿", "已完成", "已红冲", "待报损"]

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([
])
// 卡片字段
let fieldConf = [{
  label: "单据编号:",
  prop: "momnumber",
  span: 2,
  html: (val:string)=>val.replace(/\d{3,3}$/,`<span class='eg'>${val.substring(val.length-3)}</span>`)
}, {
  label: "单据时间:",
  prop: "momdocumenttime",
  format: (val: string) => val.substring(0, 10)
}, {
  label: "单据状态:",
  prop: "momdocumentstatus",
  format: (val: number) => statusOpt[val]
}, {
  label: "报损仓库:",
  prop: "momwarehousename",
}, {
  label: "申请人:",
  prop: "momhandledby",
},]

// 查询
async function loadData() {
  let query: any = {
    currentPage: isPagination.currentPage,
    pageSize: isPagination.pageSize,
  };
  Object.assign(query, formData);
  if (formData.momDocumentTime[0] === "") {
    query.momDocumentTime = null;
  }
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getInOrOutBoundList', query)
  listData.value = res.inOrOutBounds;
  isPagination.total = res.pageCount || 0;
}

// 点击卡片
function OutWarehouse(row: any) {
  if (activeTab.value === '3') {
    router.push({ name: 'baosunTaskApproval', state: { params: JSON.stringify(row) } })
  } else if (activeTab.value === '1') {
    // 查看详情
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id: row.id }).then((res)=>{
      if (res.data.details.length > 0) {
        router.push({ name: 'MaterialLog', state: { params: JSON.stringify(res.data.details) } });
      } else {
        ElMessage.warning('没有记录');
      }
    })
  }
}
// 日期选择
function DateRangeChange(range: Array<string>) {
  formData.momDocumentTime = range;
}

function tabChange(tab: string) {
  formData.momdocumentstatus = tab;
  isPagination.currentPage = 1;
  loadData();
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