<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
      <!-- 主体列表 -->
      <main class="fx-fill" style="overflow: hidden;">
        <div class="fill-tabs">
          <div class="el-tab-pane fx-col">
            <!-- 搜索 -->
            <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
              <el-col>
                <div style="display:flex;flex-wrap: wrap;padding-top: 10px;width: 98%;margin: auto;">
                <div style="display:flex;align-items: center;width:49%">
                 <!-- <div style="width: 35%;text-align: left;">工作号:</div> -->
                <el-input  style="width:100%" size="default" v-model="search.jobNumber" @keyup.enter="loadData(1)" placeholder="工作号">
                  </el-input>
               </div>
               <div style="display:flex;align-items: center;width:50%;margin-left: 1%;">
                <!-- <div style="width: 35%;text-align: left;">打印人员:</div> -->
                <el-input  style="width:100%" size="default" v-model="search.createdBy" @keyup.enter="loadData(1)" placeholder="打印人员">
                  </el-input>
               </div>
               <div style="display:flex;align-items: center;width:49%;padding-top:5px">
                <!-- <div style="width: 35%;text-align: left;"> 打印数量:</div> -->
                <el-input  style="width:100%" size="default" oninput="value=value.replace(/[^\d]|^[0]/g, '')" type="number" v-model="search.quantity" @keyup.enter="loadData(1)" placeholder="打印数量">
                  </el-input>
               </div>
               <div style="display:flex;align-items: center;width:50%;padding-top:5px;margin-left: 1%;">
                <!-- <div style="width: 35%;text-align: left;">长 度:</div> -->
                <el-input  style="width:100%" type="number" oninput="value=value.replace(/[^\d]|^[0]/g, '')" size="default" v-model="search.xbkId_MomLength" @keyup.enter="loadData(1)" placeholder="长度">
                  </el-input>
               </div>
                <div style="display: flex;align-items: center;width: 100%;margin-bottom: 10px;padding-top:5px;justify-content: space-between;">
                  <!-- 库区选择： -->
                  <el-select style="width: 80%;" v-model="search.xbkId_MomReservoirId" @change="Warehouse_change" clearable
                    placeholder="库区">
                    <el-option v-for="item in optionsdata" :key="item.id" :label="item.label" :value="item.id">
                    </el-option>
                  </el-select>
                  <el-button style="margin-left: 2%;" type="primary" @click="loadData(1)" >搜索</el-button>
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
  import { useRouter } from "vue-router";
  import ListCard from "@/components/listCard.vue";
  import { $get, $post } from '@/utils/request'
  onMounted(() => {
    
    let [jobNumber,createdBy,quantity,xbkId_MomLength,xbkId_MomReservoirId] =
     [sessionStorage.getItem('jobNumber'),sessionStorage.getItem('createdBy'),sessionStorage.getItem('quantity'),sessionStorage.getItem('xbkId_MomLength'),sessionStorage.getItem('xbkId_MomReservoirId')]
    if (jobNumber) {
      search.value.jobNumber = jobNumber
      sessionStorage.removeItem('jobNumber')
    }
    if (createdBy) {
      search.value.createdBy = createdBy
      sessionStorage.removeItem('createdBy')
    }
    if (quantity) {
      search.value.quantity = quantity
      sessionStorage.removeItem('quantity')
    }
    if (xbkId_MomLength) {
      search.value.xbkId_MomLength = xbkId_MomLength
      sessionStorage.removeItem('xbkId_MomLength')
    }
    if (xbkId_MomReservoirId) {
      search.value.xbkId_MomReservoirId = xbkId_MomReservoirId
      sessionStorage.removeItem('xbkId_MomReservoirId')
    }
    Warehousearea()
    loadData(1);
  })
  
  
  const router = useRouter();
  let loading = ref(false);
  let pagination = reactive<{ [x: string]: any }>({
    total: 0,//总数
    pageNumber: 1,//页数
    pageSize: 100,
  })
  // 查询
  let search = ref<any>({ 
    jobNumber:'',  //工号
    createdBy:'',   //打印人员
    quantity:'',  //打印数量
    xbkId_MomLength:'',  //长度
    xbkId_MomReservoirId: "" //库区ID
})
  // 加载数据
  async function loadData(e) {
    if(e==1){pagination.pageNumber=1}
    let data: any = {
      datalist: [],
      IsUsePagination: true,
      pageNumber: pagination.pageNumber,
      pageSize: pagination.pageSize
    }
    for (let i in search.value) {
      if (search.value[i]) {
        data.datalist.push({
          'name': i=='createdBy'?'momCreateEdit.createdBy':i,
          'value': search.value[i],
          'Compare': 6
        })
      }
    }
  
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/inoutboundorderpage_frm/extension/filter', axiosdata(data))
    // console.log('获取列表数据',res)
    if (res.returnValue.result.length > 0) {
      res.returnValue.result.forEach((item: any) => {
        item.xbkId_MomLength=item.xbkId.xbkId_MomLength  //长度
        item.momMaterialQuality=item.xbkId.xbkId_MomMaterialQuality  //材质
        item.momSpecifications=item.xbkId.xbkId_MomSpecifications  //规格
        item.momLeftChamfer=item.xbkId.xbkId_MomLeftChamfer  //左倒角
        item.momRightChamfer=item.xbkId.xbkId_MomRightChamfer  //右倒角
        item.momLeftInsideBoring=item.xbkId.xbkId_MomLeftInsideBoring  //左内堂
        item.momRightInsideBoring=item.xbkId.xbkId_MomRightInsideBoring  //右内堂
        item.momLeftPolish=item.xbkId.xbkId_MomLeftPolish  //左磨光
        item.momRightPolish=item.xbkId.xbkId_MomRightPolish  //右磨光
        item.createdOn = item.momCreateEdit.createdOn.substring(0, 16) //首次打印时间
        item.createdBy = item.momCreateEdit.createdBy //打印人员
        item.momJobNumber=item.jobNumber
        item.momComponentDrawingNo=item.componentDrawingNumber
        item.momPartDrawingNumber=item.partsDrawingNumber
      });
      listData.value = res.returnValue.result;
      pagination.total = res.returnValue.pagination.totalCount
    } else {
      pagination.total = 0
      listData.value = []
    }
  }
  
  // 加载库区数据
  async function Warehousearea() {
    let data = {
      datalist: [{ name: 'MomWarehouseName.MomWarehouseName_MomWarehouseName', value: '102', Compare: 6 }],
      IsUsePagination: false,
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/dgmomglyjykqfromz_frm/extension/filter', axiosdata(data))
    if (res.returnValue.result.length > 0) {
      res.returnValue.result.forEach((item: any) => {
        item.label = item.momReservoirAreaCode + '_' + item.momReservoirAreaName
      })
      optionsdata.value = res.returnValue.result;
    } else {
      optionsdata.value = []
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
  let listData = ref<listType[]>([])
  // 下拉选择数据
  let optionsdata = ref<listType[]>([])
  // 卡片字段
  let fieldConf = [{
    label: '工作号：',
    prop: 'momJobNumber',
  }, {
    label: '部件图号：',
    prop: 'momComponentDrawingNo',

  }, {
    label: '零件图号：',
    prop: 'momPartDrawingNumber',
    span:2
  }, {
    label: '线边库：',
    prop: 'reservoirName',
  }, {
    label: '材质：',
    prop: 'momMaterialQuality',
  }, {
    label: '规格：',
    prop: 'momSpecifications',
  }, {
    label: '打印数量：',
    prop: 'quantity'
  }, {
    label: '长度：',
    prop: 'xbkId_MomLength'
  }, {
    label: '首次打印：',
    prop: 'createdOn'
  }, {
    label: '打印人员：',
    prop: 'createdBy'
  }]
  // 参数封装方法
  function axiosdata(e: any) {
    let FilterConditions: Array<{}> = []
    if (e) {
      e.datalist.forEach((item: any) => {
        FilterConditions.push({
          "FilterField": item.name,   //字段名
          "Compare": item.Compare,   //默认0  需要模糊查询就传6
          "Value": item.value,   //参数值
          "Relation": 1,
          "Expresstype": 0,
        })
      })
    }
    // relation":0   //如果是最后一个就加上这个
    if (FilterConditions.length > 0) {
      FilterConditions.forEach((item: any, index) => {
        if (FilterConditions.length - 1 == index) {
          item.relation = 0
        }
      })
      // FilterConditions[FilterConditions.length-1].relation=0 
    }
    let datas = {
      "entityFilter": {
        "FilterConditions": FilterConditions,
        "SortConditions": [],
        "IsUsePagination": e ? e.IsUsePagination : false,   //是否需要分页
        "Pagination": {
          "PageIndex": e ? e.pageNumber : 0,
          "PageSize": e ? e.pageSize : 0,
          "PageCount": 0,
          "TotalCount": 0
        }
      }
    }
    return datas
  }
  // 点击卡片
  function goTask(obj: any) {
    window.sessionStorage.setItem('jobNumber', search.value.jobNumber)
    window.sessionStorage.setItem('createdBy', search.value.createdBy)
    window.sessionStorage.setItem('quantity', search.value.quantity)
    window.sessionStorage.setItem('xbkId_MomLength', search.value.xbkId_MomLength)
    window.sessionStorage.setItem('xbkId_MomReservoirId', search.value.xbkId_MomReservoirId)
    router.push({ name: 'ZaiZhiPinHistoryTack', state: { params: JSON.stringify(obj) } })
  }
  function Warehouse_change(e: any) {
    if (e) {
      pagination.pageNumber = 1
      loadData('');
    } else {
      listData.value = []
      pagination.total = 0
    }
  
  }
  </script>
    
  <style scoped>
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