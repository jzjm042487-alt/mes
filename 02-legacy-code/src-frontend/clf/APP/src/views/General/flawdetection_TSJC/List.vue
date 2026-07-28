<template>
  <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs">
        <div style="width: 100%;margin: auto;position: relative;">
          <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
            <el-tab-pane label="待完成" name="first"></el-tab-pane>
            <el-tab-pane label="已完成" name="second"></el-tab-pane>
          </el-tabs>
        </div>
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
            <el-col>
              <div style="display: flex;flex-wrap: wrap;">
                <div class="headerview">
                  <el-input size="default" clearable style="width: 97%;" v-model="search.jobNumber"
                    @keyup.enter="loadData" placeholder="工号">
                  </el-input>
                </div>
                <div class="headerview">
                  <el-input size="default" clearable style="width: 97%;" v-model="search.partDrawingNumber"
                    @keyup.enter="loadData" placeholder="部件图号">
                  </el-input>
                </div>
                <div class="headerview" style='width:100%'>
                  <el-input size="default" clearable style="width: 98%;" v-model="search.pDrawingNumber"
                    @keyup.enter="loadData" placeholder="零件图号">
                     <template #append><el-icon @click="loadData" style="color:#409eff ;">
                        <Search />
                      </el-icon></template>
                  </el-input>
                </div>
              </div>
            </el-col>
          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" @click-card="goTask" :column="2">
          </ListCard>
          <div style="height:10vh"></div>
        </div>

      </div>

    </main>
 
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import utils from "@/utils/utils";
import { $post } from '@/utils/request'
import type { TabsPaneContext } from 'element-plus'
let activeName = ref('first')  //first
const router = useRouter();
const handleClick = (tab: TabsPaneContext, event: Event) => {
  pagination.pageNumber = 1
  window.sessionStorage.setItem('taskStatus', tab.index)
  loadData(tab.index)
}

onMounted(() => {
  if (history.state.params) {
    const params = history.state.params;
    Testingtype.value = params
    if (params == 1) {
      document.title = 'RT/TOFD探伤'
    } else if (params == 2) {
      document.title = 'UT探伤'
    } else {
      document.title = 'MT/PT探伤'
    }
  }


  let [jobNumber, partDrawingNumber, pDrawingNumber] = [sessionStorage.getItem('jobNumber'), sessionStorage.getItem('partDrawingNumber'), sessionStorage.getItem('pDrawingNumber')]
  if (jobNumber) {
    search.value.jobNumber = jobNumber
  }
  if (partDrawingNumber) {
    search.value.partDrawingNumber = partDrawingNumber
  }
  if (pDrawingNumber) {
    search.value.pDrawingNumber = pDrawingNumber
  }

  loadData(0)
  sessionStorage.removeItem('jobNumber')
  sessionStorage.removeItem('partDrawingNumber')
  sessionStorage.removeItem('pDrawingNumber')
})


// =========== 1.头部搜索 ===========
let Testingtype = ref();
let loading = ref(false);
let pagination = reactive<{ [x: string]: any }>({
  total: 0,//总数
  pageNumber: 1,//页数
  pageSize: 200,
})

// 查询
let search = ref<any>({
  zzpId: 'null',
  // taskStatus:'2',
  jobNumber: '',  //工号
  partDrawingNumber: '',  //部件图号
  pDrawingNumber: '',   //零件图号

})

// 加载数据
async function loadData(e: any) {
  let data: any = {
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
        'Compare': i == 'jobNumber' || i == 'partDrawingNumber' || i == 'pDrawingNumber' ? 6 : 0,
      })
    }
  }
  let arr: Array<{}> = []
  if (Testingtype.value == 1) {
    arr = [


      { name: 'flawType', value: 'RT', Compare: 0, Relation: 2, Lbracket: '(' },
      { name: 'flawType', value: 'TOFD', Compare: 0, Rbracket: ")" }]
    if (e == 0) {
      arr.push(
        { name: 'taskStatus', value: e == 0 ? '2' : '3', Compare: 0 },

      )
    } else {
      arr.push(
        { name: 'taskStatus', value: '3', Compare: 0, Relation: 2, Lbracket: '(' },
        { name: 'taskStatus', value: '4', Compare: 0, Rbracket: ")" }
        //  {name:'taskStatus',value:'4',Compare:0}
      )
    }
  } else if (Testingtype.value == 2) {
    arr = [{ name: 'flawType', value: 'UT', Compare: 0 }]
    if (e == 0) {
      arr.push(
        { name: 'taskStatus', value: '2', Compare: 0, Relation: 2, Lbracket: '(' },
        { name: 'taskStatus', value: '3', Compare: 0, Rbracket: ")" }
      )
    } else {
      arr.push(
        { name: 'taskStatus', value: '4', Compare: 0 }
      )
    }
  } else {
    arr = [
      { name: 'flawType', value: 'PT', Compare: 0, Relation: 2, Lbracket: '(' },
      { name: 'flawType', value: 'MT', Compare: 0, Rbracket: ")" }
    ]
    if (e == 0) {
      arr.push(
        { name: 'taskStatus', value: '2', Compare: 0, Relation: 2, Lbracket: '(' },
        { name: 'taskStatus', value: '3', Compare: 0, Rbracket: ")" }
      )
    } else {
      arr.push(
        { name: 'taskStatus', value: '4', Compare: 0 }
      )
    }
  }
  data.datalist = data.datalist.concat(arr)
  data.datalist.forEach((item: any, index: any) => {
    if (item.name == 'zzpId') {
      item.Compare = 12
    }
  })
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter', utils.axiosdata(data))
  if (res.returnValue.result.length > 0) {
    res.returnValue.result.forEach((item: any) => {
      item.samplingProportion = item.samplingProportion + '%'
      item.glgx = item.dispatchOrderId.dispatchOrderId_processName + '/' + item.dispatchOrderId.dispatchOrderId_processSerialNumber + '/' + item.dispatchOrderId.dispatchOrderId_processNo
    });

    listData.value = res.returnValue.result;
    pagination.total = res.returnValue.pagination.totalCount
  } else {
    pagination.total = 0
    listData.value = []
  }
}


// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([])
// 下拉选择数据
// let optionsdata=ref<listType[]>([])
// 卡片字段
let fieldConf = [{
  label: '工作号:',
  prop: 'jobNumber'
}, {
  label: '抽检比例:',
  prop: 'samplingProportion'
}, {
  label: '部件图号:',
  span: '2',
  prop: 'partDrawingNumber'
}, {
  label: '焊缝类型:',
  span: '2',
  prop: 'weldTypeName'
}, {
  label: '已检米数:',
  prop: 'finishSliceBitsLen'
}, {
  label: '探伤方式:',
  prop: 'flawType'
}]


// 点击卡片
function goTask(obj: any) {
  window.sessionStorage.setItem('Testingtype', Testingtype.value)
  window.sessionStorage.setItem('jobNumber', search.value.jobNumber)
  window.sessionStorage.setItem('partDrawingNumber', search.value.partDrawingNumber)
  window.sessionStorage.setItem('pDrawingNumber', search.value.pDrawingNumber)
  router.push({ name: 'TSPGlistdetail', state: { params: JSON.stringify(obj) } })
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