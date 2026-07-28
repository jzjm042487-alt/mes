<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="activeTab" class="fill-tabs" @tab-change="tabChange" stretch style="height: 100%;">
        <el-tab-pane :label="item.label" :name="item.name" class="fx-col" v-for="item in Tabs">
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <el-input v-model="formData.momjobnumber" @keyup.enter="confirmClick" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.momcomponentdrawing" @keyup.enter="confirmClick" placeholder="部件图号"></el-input>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <DateSelect @submit="DateRangeChange" :value="formData.momDocumentTime"></DateSelect>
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
            <el-col :span="16">
              <el-pagination :total="isPagination.total" v-model:current-page="pageNum" :page-size="isPagination.pageSize"
                layout="total, prev, pager, next ,slot" background small :pager-count="5"
                style="margin: 0 0 0 auto;"></el-pagination>
            </el-col>
            <el-col :span="8" style="padding-top: 0.05rem;" v-show="activeTab==='3'">
              <el-button type="danger" size="small" @click="Remove">删除</el-button>
              <el-button type="primary" size="small" @click="Add">新增</el-button>
            </el-col>

          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" @click-card="cardClick"  :show-check="activeTab==='3'"
            :card-class-name="cardClass">
            <template #default="{row}">
              <el-row style="padding:0px 20px 10px 0px;" justify="end">
                <el-button type="primary" size="small" @click.stop="LookData(row)">详 情</el-button>
              </el-row>
            </template>
            <template #title="{row}" >
              <td class="el-descriptions__cell" ><span class="el-descriptions__label">单据编号:</span><span class="el-descriptions__content"><span data-v-36615593="">{{row.momnumber.substring(0,13)}}<span class="eg">{{ row.momnumber.substring(13) }}</span></span></span></td>
            </template>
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
import { ElMessage, ElMessageBox } from "element-plus";
import { parseTime } from "@/utils/tool";
import { useUserStore } from "@/stores/user";

const router = useRouter();
const userStore = useUserStore();

/* ✨ 默认执行函数 */
onActivated(() => {
    formData.momapplicant = userStore.userInfo.name;
    $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/deletedData/1/3/${parseTime(new Date(),'{y}-{m}-{d}')}`)
    loadData();
 });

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
  momwarehouse: "", //出出库仓库
  momhandledby: "", //经手人
  momapplicant: "", //申请人
  momassignmentgroup: "", //所属班组
  momjobnumber: "", //工号
  momcomponentdrawing: "", //部件图号
  momdocumentstatus: "3", //单据状态
  momdocumenttype: "1",//出库类型
  momspecifications: "", //规格
  momDocumentTime: ["", ""]
})

let activeTab = ref('3');
const Tabs = [
  { name: '3', label: '待出库' },
  { name: '1', label: '已完成' },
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

const statusOpt = ["草稿", "已完成", "已红冲", "待出库"]

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([
])
// 卡片字段
let fieldConf = computed(() => {
  const baseFields: any[] = [{
    prop: "momdocumenttime",
    label: "单据时间:",
    format: (val: string) => val.substring(0, 10)
  }, {
    prop: "momjobnumber",
    label: "工号:",
  }, {
    prop: "momcomponentdrawing",
    label: "部件图号:"
  }, {
    label: "单据状态:",
    prop: "momdocumentstatus",
    format: (val: number) => statusOpt[val]
  }, {
    label: "申请人:",
    prop: "momapplicant",
  }, {
    label: "班组:",
    prop: "momassignmentgroup",
  }, {
    label: "流程号:",
    prop: "momprocessnumber",
  }]

  if (activeTab.value === '3') {
    baseFields.splice(6, 0, {
      label: "仓库:",
      prop: "momwarehousename",
    });
  }

  return baseFields;
})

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

  let res = await $post('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getInOrOutBoundListApp', query)
  listData.value = res.inOrOutBounds;
  isPagination.total = res.total || 0;
}

// 点击卡片
function Add() {
  router.push({ name: 'ShenLing201Task' })
}

//删除
function Remove(row:any) {
    const ids:string[] = [];
    listData.value.some((v:any)=>{if(v.check){ids.push(v.id)}});
    if (ids.length===0) {
      return ElMessage.warning('未选中数据');
    }
  ElMessageBox.confirm('是否确认删除选中数据？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    let query = { ids };
    let res = await $post(
      "/api/dgmompt/dgmomgl/v1.0/inOrOutBound/deleteBatData",
      query
    );
    if (res.status == 200) {
      ElMessage.success('删除成功');
      loadData();
    }
  }).catch(() => { })
}

// 查看详情
async function LookData(row: any) {
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id: row.id })
  if (res.status == 200 && res.data.details.length > 0) {
    router.push({ name: 'MaterialLog', state: { params: JSON.stringify(res.data.details) } });
  } else {
    ElMessage.warning('没有记录');
  }
}
//点击卡片
function cardClick(row: any) {
  row.check = activeTab.value === '1'? false :!row.check;
}
// 日期选择
function DateRangeChange(range: Array<string>) {
  formData.momDocumentTime = range;
  loadData();
}

function tabChange(tab: string) {
  formData.momdocumentstatus = tab;
  isPagination.currentPage = 1;
  loadData();
}
const cardClass = (row: any) => {
  if (row.check) {
    return 'green slotBtm';
  } else {
    return 'slotBtm';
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