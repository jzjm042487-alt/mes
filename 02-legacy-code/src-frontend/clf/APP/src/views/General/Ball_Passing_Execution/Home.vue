<template>
  <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs">
        <div style="width: 92%;margin: auto;position: relative;">
          <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="待完成" name="0"></el-tab-pane>
            <el-tab-pane label="已完成" name="1"></el-tab-pane>
          </el-tabs>
        </div>
        <div class="el-tab-pane fx-col">
          <!-- 搜索 -->
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
            <el-col>
              <div style="display: flex;flex-wrap: wrap;padding-bottom: 10px">
                <div class="headerview">
                  <el-input size="default" clearable style="width: 98%;" v-model="search.jobNumber"
                    @keyup.enter="loadData(1)" placeholder="工号">
                  </el-input>
                </div>
                <div class="headerview">
                  <el-input size="default" clearable style="width: 100%;" v-model="search.partsDrawingNumber"
                    @keyup.enter="loadData(1)" placeholder="部件图号">
                  </el-input>
                </div>
                <div class="headerview" style="width: 100%;">
                  <el-input size="default" v-model="search.componentDrawingNumber" @keyup.enter="loadData"
                    placeholder="零件图号">
                    <template #append><el-icon @click="loadData" style="color:#409eff ;">
                        <Search />
                      </el-icon></template>
                  </el-input>
                </div>
              </div>
            </el-col>
            <el-pagination :total="pagination.total" :current-page="pagination.pageNumber"
              :page-size="pagination.pageSize" @current-change="loadDataclick" layout="total, prev, pager, next ,slot"
              background small style="margin: 0 0 0 auto;"></el-pagination>
          </el-row>
          <ListCard :Data="listData" :field-conf="fieldConf" @click-card="goTask" :column="2">
          </ListCard>
        </div>
      </div>
    </main>

  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import utils from "@/utils/utils";
import type { TabsPaneContext } from 'element-plus'

onMounted(() => {
  document.title='通球执行报工'
  // 获取其他页面传过来的筛选条件
  let params = {};
  params = route.query
  let datas= JSON.parse(sessionStorage.getItem('searchdata')||'{}');
  Object.assign(search.value, datas);
  loadData(1)
  sessionStorage.removeItem('searchdata')
})


// =========== 1.头部搜索 ===========
let loading = ref(false);
let isreturn = ref(false) //是否跳转回去
let waterpressure = ref(false) //水压报工
let pagination = reactive<{ [x: string]: any }>({
  total: 0,//总数
  pageNumber: 1,//页数
  pageSize: 20,
})
// 查询
let search = ref<any>({
  jobNumber: '',  //工号
  partsDrawingNumber: '',  //部件图号
  componentDrawingNumber: '',   //零件图号
  reportStatus: "0",
})
let activeName = ref('0')  //first
const router = useRouter();
const route = useRoute();
const handleClick = (tab: TabsPaneContext, event: Event) => {
  pagination.pageNumber = 1
  search.value.reportStatus = tab.index
  window.sessionStorage.setItem('reportStatus', tab.index+'')
  loadData(1)
}
// 加载数据
async function loadData(e: any) {
  if (e == 1) { pagination.pageNumber = 1 }
  let data: any = {
    //Asc Desc
    SortConditions:[{sortField:'jobNumber',sortType:'Asc'},{sortField:'partsDrawingNumber',sortType:'Asc'}],
    datalist: [],
    IsUsePagination: true,
    pageNumber: pagination.pageNumber,
    pageSize: pagination.pageSize
  }
  for (let i in search.value) {
    if (search.value[i]) {
      data.datalist.push({
        'name': i,
        'value': search.value[i],
        'Compare': i == 'jobNumber' || i == 'partsDrawingNumber' || i == 'componentDrawingNumber' ? 6 : 0,
      })
    }
  }
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/balldiameterqcpage_frm/extension/filter', utils.axiosdata(data))
  // selectblur.value.blur()
  if (res.returnValue.result.length > 0) {
    res.returnValue.result.forEach((item: any) => {
      item.dainum = Number(item.total) - Number(item.checkedTotal)
    });

    listData.value = res.returnValue.result;
    pagination.total = res.returnValue.pagination.totalCount
  } else {
    pagination.total = 0
    listData.value = []
  }
}

function loadDataclick(e: any) {
  pagination.pageNumber = e
  loadData('')
}

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let checkedassemblyBatchNoList = ref<listType[]>([])  //传过来的批量报工数据
let listData = ref<listType[]>([])
// 卡片字段
let fieldConf = [{
  label: '工作号:',
  prop: 'jobNumber'
}, {
  label: '部件图号:',
  prop: 'partsDrawingNumber'
}, {
  label: '零件图号:',
  prop: 'componentDrawingNumber'
}, {
  label: '总量:',
  prop: 'total'
}, {
  label: '已检数量:',
  prop: 'checkedTotal'
}, {
  label: '待检数量:',
  prop: 'dainum'
}]
// 点击卡片
function goTask(obj: any) {
  window.sessionStorage.setItem('searchdata', JSON.stringify(search.value))
  obj.isreturn = isreturn.value   // 油包跳转过来的 是否跳转回去
  obj.waterpressure = waterpressure.value  //水压跳转过来的 是否跳转回去
  obj.checkedassemblyBatchNoList = checkedassemblyBatchNoList.value

  router.push({ name: 'Ball_Passing_Executiondetail', state: { params: JSON.stringify(obj) } })
}

</script>

<style scoped>
.Testingtype {
  position: absolute;
  right: 0;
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
  content: '';
}

.load-text {
  padding: 50px 5px 100px 5px;
}
</style>