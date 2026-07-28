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
              <DateSelect @submit="DateRangeChange" :defaultToDay="true" :value="formData.momDocumentTime"></DateSelect>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.momnumber" @keyup.enter="confirmClick" placeholder="单据编号">
                <template #append v-if="activeTab === '8'"><el-icon @click="loadData" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>

          <el-row :gutter="5" align="middle" class="aside-search" v-if="item.name==='1'">
            <el-col :span="24">
              <el-input v-model="formData.momapplicant" @keyup.enter="confirmClick" placeholder="申请人">
                <template #append><el-icon @click="loadData" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>
          <!-- 分页器 -->
          <!-- <el-row align="middle" justify="end" class="aside-search">
            <el-col :span="16">
              <el-pagination :total="isPagination.total" v-model:current-page="pageNum" :page-size="isPagination.pageSize"
                layout="total, prev, pager, next ,slot" background small :pager-count="5"
                style="margin: 0 0 0 auto;"></el-pagination>
            </el-col>
          </el-row> -->

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2">
            <template #default="{ row }" >
              <el-row justify="end" style="padding:0 20px 10px;">
                <el-button type="danger" size="small" @click="Remove(row)" v-if="item.name==='8'">删除</el-button>
                <el-button @click="cardClick(row)" type="primary" size="small" v-else>申请退库</el-button>
              </el-row>
            </template>
          </ListCard>


        </el-tab-pane>
      </el-tabs>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, onActivated } from "vue";
import ListCard from "@/components/listCard.vue";
import DateSelect from "@/components/DateRange.vue";
import { $get, $post } from '@/utils/request'
import { reactive } from "vue";
import router from "@/router";
import { ElMessage, ElMessageBox } from "element-plus";


/* ✨ 默认执行函数 */
onActivated(() => {
  loadData() 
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
  momdocumentstatus: "1", //单据状态
  momdocumenttype: "1",//出库类型
  momspecifications: "", //规格
  momDocumentTime: ["", ""]
})

let activeTab = ref('1');
const Tabs = [
  { name: '1', label: '可退库单据' },
  { name: '8', label: '退库历史' },
]

function tabChange(tab: string) {
  formData.momdocumentstatus = tab;
  formData.momdocumenttype = tab == '8' ? "2" : "1";
  isPagination.currentPage = 1;
  loadData();
}

// =========== 2.主体列表 ===========

// 分页器
const isPagination = reactive({
  currentPage: 1,
  pageSize: 999,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})

const statusOpt = ["草稿", "已完成", "已红冲", "待出库", "待入库"]

interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([]);
// 卡片字段
let fieldConf = [{
  label: "单据编号:",
  prop: "momnumber",
  span: 2,
  html: (val:string)=>val.replace(/\d{3,3}$/,`<span class='eg'>${val.substring(val.length-3)}</span>`)
}, {
  prop: "momjobnumber",
  label: "工号:",
}, {
  prop: "momcomponentdrawing",
  label: "部件图号:"
}, {
  label: "牌号:",
  prop: "momweldingmaterialgrade",
}, {
  label: "规格:",
  prop: "momspecifications",
}, {
  label: "单据时间:",
  prop: "momdocumenttime",
  format: (val: string) => val.substring(0, 10)
}, {
  label: "单据状态:",
  prop: "momdocumentstatus",
  format: (val: number) => statusOpt[val]
}, {
  label: "申请人:",
  prop: "momapplicant",
}, {
  label: "所属作业组:",
  prop: "momassignmentgroup",
},]

/* ✨ 函数 */

// 查询
async function loadData() {
  let query: any = {
    currentPage: isPagination.currentPage,
    pageSize: isPagination.pageSize,
    type:1, // 0看所有，1只看自己。查询姓名时可以查询到他人
  };
  Object.assign(query, formData);
  if (activeTab.value === '8') {
    query.momapplicant = "";
  }
  if (formData.momDocumentTime[0] === "") {
    query.momDocumentTime = [];
  }
  if (formData.momDocumentTime.length > 2) {
    formData.momDocumentTime.pop();
  }
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/returnStockDataApp', query)
  listData.value = res.inOrOutBounds;
  isPagination.total = res.total || 0;
}

// 查看详情
async function cardClick(row: any) {
  if (activeTab.value === "1") {
    router.push({ name: 'TuiKuTask', state: { params: JSON.stringify(row) } });
  }
  else{
    // 查看详情
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id: row.id }).then((res) => {
      if (res.data.details.length > 0) {
        router.push({ name: 'MaterialLog', state: { params: JSON.stringify(res.data.details) } });
      } else {
        ElMessage.warning('没有记录');
      }
    })
  }
}

//删除
function Remove(row:any) {
    const ids:string[] = [row.id];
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


// 日期选择
function DateRangeChange(range: Array<string>) {
  formData.momDocumentTime = range;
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