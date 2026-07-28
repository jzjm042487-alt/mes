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
              <el-input v-model="formData.momcomponentdrawing" @keyup.enter="confirmClick"
                placeholder="部件图号"></el-input>
            </el-col>
          </el-row>

          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="24">
              <DialogPicker :listData="warehouseOpt" :loading="warehouseLoading" title="仓库"
                v-model="formData.momwarehousename" @submit="warehouseSubmit" :show-label="true" :cancle="false"
                :filter="true">
              </DialogPicker>
            </el-col>
          </el-row>

          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <DateSelect @submit="DateRangeChange" :title="'单据时间'" :defaultToDay="true"  :value="formData.momDocumentTime"></DateSelect>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.momnumber" @keyup.enter="confirmClick" placeholder="单据编号">
                <template #append><el-icon @click="openCamera" style="color:#409eff ;">
                    <FullScreen />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>

          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <el-input v-model="formData.momsteelsealnumber" @keyup.enter="confirmClick" placeholder="钢印号">
              </el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.momapplicant" @keyup.enter="confirmClick" placeholder="申请人">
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
import { parseTime, scanQRCode } from "@/utils/tool";
import DialogPicker from "@/components/DialogPicker.vue";

const router = useRouter();

/* ✨ 默认执行函数 */
onActivated(() => {
  loadData() 
  warehouseLoad();
  $get(`/api/dgmompt/dgmomgl/v1.0/inOrOutBound/deletedData/1/3/${parseTime(new Date(),'{y}-{m}-{d}')}`)
});

// =========== 1.头部搜索 ===========

// 打开扫码
function openCamera() {
  scanQRCode().subscribe(setNumberCode);
}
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
  application: "", //申请人
  momsteelsealnumber: "", //钢印号
  momDocumentTime: ["", ""]
})

// 仓库
let warehouseOpt = ref<any[]>([]);
let warehouseLoading = ref(false);
function warehouseSubmit(val: string, label: string) {
  formData.momwarehouse = val;
  formData.momwarehousename = label;
}
function warehouseLoad() {
  warehouseOpt.value = [];
  $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getCurrentUserWarehouse').then((res: any) => {
    /**
     * [
    {
        "momWareHouseName": "103焊材库,102焊材库,测试焊材仓库",
        "momWareHouse": "aee392ef-d8d8-4ba9-8b4a-95d7894c3765,4a0dda3c-332c-421f-aeee-9e2136ac7a4c,2d83c2f5-aa5b-4bb7-8dd4-c8d932e18efc"
    }
]
     * 
    */
   if (res.data) {
     res.data.forEach((item: any) => { 
      const ids = item.momWareHouse.split(',');
      item.momWareHouseName.split(',').forEach((warehouse: string,index: number) => {
        warehouseOpt.value.push({
          label: warehouse,
          value: ids[index]
        })
      })
     })
   }
    warehouseLoading.value = false;
  })
}

let activeTab = ref('3');
const Tabs = [
  { name: '3', label: '待发放' },
  { name: '1', label: '发放记录' },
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
  label: "单据时间:",
  prop: "momdocumenttime",
  format: (val: string) => val.substring(0, 10)
},{
  label: "单据状态:",
  prop: "momdocumentstatus",
  format: (val: number) => statusOpt[val]
}, {
  label: "申请人:",
  prop: "momapplicant",
}, {
  label: "所属班组:",
  prop: "momassignmentgroup",
}, {
  label: "流程号:",
  prop: "momprocessnumber",
}, {
  label: "钢印号:",
  prop: "momsteelsealnumber",
}, {
  label: "物料信息:",
  prop: "materialInfo",
},]

// 查询
async function loadData() {
  let query: any = {
    currentPage: isPagination.currentPage,
    pageSize: isPagination.pageSize,
    type:0,
  };
  Object.assign(query, formData);
  if (formData.momDocumentTime[0] === "") {
    query.momDocumentTime = null;
  }
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/returnStockDataApp', query)
  listData.value = res.inOrOutBounds;
  listData.value.forEach((item: any) => {
    item.momspecifications = item.momspecifications || '';
    const arr = item.momspecifications.split(',');
    item.materialInfo = arr.reduce((acc: string, cur: string) => { 
      return acc + `${item.momweldingmaterialgrade}(${cur||'无规格'}) / `;
    }, '')
    // 去除最后一个/
    item.materialInfo = item.materialInfo.substring(0, item.materialInfo.length - 3);
  });
  isPagination.total = res.total || 0;
}

// 点击卡片
function OutWarehouse(row: any) {
  if (activeTab.value === '3') {
    router.push({ name: 'ChuKuTask', state: { params: JSON.stringify(row) } })
  } else if (activeTab.value === '1') {
    // 查看详情
    $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/modifyInOrOutBoundData', { id: row.id }).then((res)=>{
      if (res.data.details.length > 0) {
        router.push({ name: 'ChuKuLog', state: { params: JSON.stringify(res.data) } });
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

// 设置单据编码
function setNumberCode(text:string){
  if (typeof text === 'string') {
    formData.momnumber = text;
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