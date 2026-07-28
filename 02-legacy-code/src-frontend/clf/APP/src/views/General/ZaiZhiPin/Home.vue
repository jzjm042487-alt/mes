<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
      <!-- 主体列表 -->
      <main class="fx-fill" style="overflow: hidden;">
        <div class="fill-tabs">
          <div class="el-tab-pane fx-col">
            <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
              <el-col>
                <div style="display: flex;align-items: center;justify-content: space-between;margin: auto;width: 97%;margin-bottom: 10px;padding-top: 10px;">
                  <!-- 长度搜索： -->
                     <el-input size="default" clearable v-model="search.momLength" @keyup.enter="loadData(1)" placeholder="输入长度"
                     style="width: 55%;">
                  </el-input>
                  <el-button type="primary" @click="loadData(1)" >搜索</el-button>
                  <el-button type="primary" style="margin-left: 5px;" @click="ZaiZhiPinHistory">补打标签</el-button>
                </div>
              </el-col>
              <el-pagination :total="pagination.total" :current-page="pagination.pageNumber"
                :page-size="pagination.pageSize" @current-change="loadDataclick" layout="total, prev, pager, next ,slot"
                background small style="margin: 0 0 0 auto;"></el-pagination>
            </el-row>
            <ListCard :Data="listData" :field-conf="fieldConf" @click-card="goTask" :column="2">
                <template #default="{row}">
                      <el-button style="margin-bottom: 15px;" type="primary" @click.stop="close_change(row)">关闭</el-button>
                </template>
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
  import { $get, $post,$put } from '@/utils/request'
  import { ElMessage ,ElMessageBox } from "element-plus";
  const router = useRouter();
  onMounted(() => {
    document.title='在制品入库'
    let [momjobnumber] = [sessionStorage.getItem('momjobnumber')]
    Warehousearea()
    if (momjobnumber) {
      search.value.momLength = momjobnumber
      sessionStorage.removeItem('momjobnumber')
      loadData(1);
    }
  })
  
  // 执行关闭方法
  async function funclose(row:any){
    let res = await $put('/api/dgmompt/dgmomgl/v1.0/xbktable_frm', {
              "dataChange": [
                  {
                      "ChangeType": "Modify",
                      "ChangeInfo": {
                          "DataId": row.id,//线边库ID
                          "bundleOff": "1"//(0:否,1:是)
                      }
                  }
              ]
          })
          if(res){
            ElMessage({ type: 'success',message: '关闭成功',})
            setTimeout(() => {
                loadData(1)
            }, 300);
          }
      
  }
  // 关闭事件
  async function close_change(row:any) {
    ElMessageBox.confirm('确定要关闭当前数据吗？','温馨提示',{
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }).then(() => {
        funclose(row)
     
      }).catch(() => {})
  }
  // 加载数据
  async function loadData(e:any) {
    if(search.value.momLength==''){
      ElMessage.error('请输入长度进行搜索');return
    }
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
          'name': i,
          'value': search.value[i],
          'Compare': i=='blmscsj'?'13':''
        })
      }
    }
  
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/xbktable_frm/extension/filter', axiosdata(data))
    if (res.returnValue.result.length > 0) {
      let  arrlist:any=[]
      res.returnValue.result.forEach((item: any) => {
  
        if(item.momMaterialQuality){
          item.specifications = item.momMaterialQuality + '/' + item.momSpecifications
        }else{
          item.specifications ="-"
        }
        if(item.blmscsj){
          arrlist.push(item)
        }
      });
      listData.value =arrlist;
      pagination.total =arrlist.length>0?res.returnValue.pagination.totalCount:0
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
  let loading = ref(false);
  let pagination = reactive<{ [x: string]: any }>({
    total: 0,//总数
    pageNumber: 1,//页数
    pageSize: 20,
  })
  let search = ref<any>({ momLength: "" ,blmscsj:'null',bundleOff:'0'})

  interface listType {
    [x: string]: any,
  }
  let listData = ref<listType[]>([])
  // 下拉选择数据
  let optionsdata = ref<listType[]>([])
  // 卡片字段
  let fieldConf = [{
    label: '工作号：',
    prop: 'momJobNumber'
  }, {
    label: '部件图号：',
    prop: 'momComponentDrawingNo'
  }, {
    label: '规格/材质：',
    prop: 'specifications',
    span: 2
  }, {
    label: '零件图号：',
    prop: 'momPartDrawingNumber',
    span: 2
  }, {
    label: '批次号：',
    prop: 'momBatchNo'
  }, {
    label: '长度：',
    prop: 'momLength'
  }, {
    label: '数量：',
    prop: 'momNumber'
  }, {
    label: '左倒角：',
    prop: 'momLeftChamfer'
  }, {
    label: '左内镗：',
    prop: 'momLeftInsideBoring'
  }, {
    label: '左磨光：',
    prop: 'momLeftPolish'
  }, {
    label: '右磨光：',
    prop: 'momRightPolish'
  }, {
    label: '右倒角：',
    prop: 'momRightChamfer'
  }, {
    label: '右内镗：',
    prop: 'momRightInsideBoring'
  },]
  // 参数封装方法
  function axiosdata(e: any) {
    let FilterConditions: Array<{}> = []
    if (e) {
      e.datalist.forEach((item: any) => {
        FilterConditions.push({
          "FilterField": item.name,   //字段名
          "Compare": item.Compare||0,   //默认0  需要模糊查询就传6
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
  // 点击补打标签
  function ZaiZhiPinHistory(){
    router.push({ name: 'ZaiZhiPinHistory', state: { params: '' } })
  }
  // 点击卡片
  function goTask(obj: any) {
    window.sessionStorage.setItem('momjobnumber', search.value.momLength)
    router.push({ name: 'ZaiZhiPinTack', state: { params: JSON.stringify(obj) } })
  }

  </script>
    <!-- scoped -->
  <style >
  .card-box .el-descriptions .el-descriptions__body{
    padding-bottom: 0!important;
  }
  
  .load-text {
    padding: 50px 5px 100px 5px;
  }
  </style>