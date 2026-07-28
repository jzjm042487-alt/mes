<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <el-input v-model="formData.momwarehouse" @keyup.enter="confirmClick" placeholder="转入仓库"></el-input>
            </el-col>
            <el-col :span="12">
              <DateSelect @submit="DateRangeChange" :value="formData.momDocumentTime"></DateSelect>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <el-select v-model="formData.momdocumentstatus" @change="confirmClick" placeholder="状态" class="default-input">
                <el-option label="全部" value="9"></el-option>
                <el-option label="已完成" value="1"></el-option>
                <el-option label="草稿" value="0"></el-option>
                <el-option label="已红冲" value="2"></el-option>
                <el-option label="待审核" value="3"></el-option>
                <el-option label="出库待收货" value="7"></el-option>
              </el-select>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.momnumber" @keyup.enter="confirmClick" placeholder="单据编号">
                <template #append><el-icon @click="loadData" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>

          </el-row>
          <el-row align="middle" justify="end" class="aside-search">
            <el-col :span="20">
              <el-pagination :total="isPagination.total" v-model:current-page="pageNum"
                :page-size="isPagination.pageSize" layout="total, prev, pager, next ,slot" background small
                :pager-count="5" style="margin: 0 0 0 auto;"></el-pagination>
            </el-col>
            <el-col :span="4" style="padding-top: 0.05rem;">
              <el-button type="primary" size="small" @click="Add">新增</el-button>
            </el-col>

          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" @click-card="LookData">
          </ListCard>
        </div>
      </div>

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
  momdocumentstatus: "9", //单据状态
  momdocumenttype: "9",//单据类型
  momspecifications: "", //规格
  momDocumentTime: ["", ""]
})
//单据类型
// const documentType:any = {
//   //出入库类型
//   0: "申领入库",
//   1: "申领出库",
//   2: "退库",
//   3: "借出",
//   4: "借入",
//   5: "报损",
//   6: "报溢",
//   7: "其他入库",
//   8: "其他出库",
// }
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

const statusOpt = ["草稿", "已完成", "已红冲", "待审核","","","","出库待收货"]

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
  label: "转出仓库:",
  prop: "momborrowandlendunitsname",
},{
  label: "转入仓库:",
  prop: "momwarehousename",
}, {
  label: "申请人:",
  prop: "momhandledby",
}, {
  label: "收货人:",
  prop: "momapplicant",
}, {
  label: "单据时间:",
  prop: "momdocumenttime",
  format: (val: string) => val.substring(0, 10)
}, {
  label: "单据状态:",
  prop: "momdocumentstatus",
  format: (val: number) => statusOpt[val]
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

// 新增
function Add() {
  router.push({ name: 'transferApplication',state:{ status:0 } })
}

// 查看详情
async function LookData(row: any) {
  if (row.momdocumentstatus === "3") { 
    ElMessage.warning('请先进行审核！');
  }else if (row.momdocumentstatus === "7") {
    router.push({ name: 'transferTask',state:{ status: 1, id:row.id } })
  } else {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id: row.id })
    if (res.status == 200 && res.data.details.length > 0) {
      router.push({ name: 'MaterialLog', state: { params: JSON.stringify(res.data.details) } });
    } else {
      ElMessage.warning('没有记录');
    }
  }
}
// 日期选择
function DateRangeChange(range: Array<string>) {
  formData.momDocumentTime = range;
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