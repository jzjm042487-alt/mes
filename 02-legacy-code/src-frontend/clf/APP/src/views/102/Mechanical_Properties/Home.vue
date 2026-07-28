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
            <!-- 搜索 -->
            <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
              <el-col >
                <div style="display: flex;flex-wrap: wrap;padding-bottom: 10px">
                <div class="headerview">
                   <el-input size="default" clearable style="width: 98%;" v-model="search.jobNumber" @keyup.enter="loadData(1)" placeholder="工号">
                </el-input>
                </div>
                <div class="headerview">
                   <el-input size="default" clearable style="width: 98%;" v-model="search.partDrawingNumber" @keyup.enter="loadData(1)" placeholder="部件图号">
                </el-input>
                </div>
                <div class="headerview" style="width: 50%;">
                  <el-select style="width: 98%;" ref="selectblur" disabled v-model="search.qcFormTemplateId" filterable @change="loadData(1)" clearable  placeholder="表单名称"  >
                    <el-option v-for="(item) in qcFormTemplateNamelist" :key="item.id" :label="item.name" :value="item.id" ></el-option>
                   </el-select>
                </div>
                <div class="headerview">
                  <el-input size="default" v-model="search.assemblyBatchNo" @keyup.enter="loadData(1)" placeholder="批次号">
                                <template #append><el-icon @click="loadData(1)" style="color:#409eff ;">
                                        <Search />
                                    </el-icon></template>
                            </el-input>
                </div>
              </div>
              </el-col>
              <el-pagination :pager-count="6" :total="pagination.total" :current-page="pagination.pageNumber" :page-size="pagination.pageSize"
              @current-change="loadDataclick" layout="total, prev, pager, next ,slot" background small
              style="margin: 0 0 0 auto;"></el-pagination>
            </el-row>
              <ListCard :Data="listData" :field-conf="fieldConf"  @click-card="goTask" :column="2">
              </ListCard>
              <div style="height:10vh"></div>
          </div>
        </div>
      </main>

      
    </div>
  </template>
  
  <script setup lang="ts">
  import { ref, reactive , onMounted } from "vue";
  import { useRouter,useRoute } from "vue-router";
  import ListCard from "@/components/listCard.vue";
  import { $post  } from '@/utils/request'
  import type { TabsPaneContext } from 'element-plus'
  let activeName = ref('first')  //first
  const router = useRouter();
  const route = useRoute();
  const handleClick = (tab: TabsPaneContext, event: Event) => {
    search.value.taskStatus=tab.index=='0'?2:3
    loadData(1)
}

  onMounted(()=>{
    document.title='102机械性能试验'
      // 获取其他页面传过来的筛选条件
      let params:any = {};
      params=route.query
      if(params.gh){
        search.value.jobNumber=params.gh  //工号
        search.value.qcFormTemplateId=params.formid  //表单名称ID
        search.value.partDrawingNumber=params.bjth  //部件图号
        search.value.dispatchOrderId_componentDrawingNumber=params.gpth  //零件图号
        isreturn.value=params.isreturn||false  //是否返回
        search.value.assemblyBatchNo=params.mombatchno?decodeURIComponent(params.mombatchno):''
        waterpressure.value=params.waterpressure||false  //水压报工跳转过来的
        checkedassemblyBatchNoList.value=params.checkedassemblyBatchNoList?JSON.parse(params.checkedassemblyBatchNoList):[]
      }
      // 获取缓存的筛选条件
      let [searchdaata] = [sessionStorage.getItem('searchdaata')]
       if(searchdaata){
          Object.assign(search.value, JSON.parse(searchdaata))
          activeName.value=search.value.taskStatus==2?'first':'second'
       }
    get_qcFormTemplateName()
    sessionStorage.removeItem('searchdaata')
  })

  let loading=ref(false);
  let isreturn=ref(false) //是否跳转回去
  let waterpressure=ref(false) //水压报工
  let pagination = reactive<{ [x: string]: any }>({
    total: 0,//总数
    pageNumber: 1,//页数
    pageSize: 1,
  })
  const selectblur = ref()
  // 查询
  let search = ref<any>({
    assemblyBatchNo:'',  //批次号
    jobNumber:'',  //工号
    partDrawingNumber:'',  //部件图号
    dispatchOrderId_componentDrawingNumber:'',   //零件图号
    taskStatus: "2", //状态 任务状态(任务状态-0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完
    qcTaskType: "",
    qcFormTemplateId:'',// 表单名称ID
  })

  // 加载数据
  async function loadData(e:any) {
    if(e==1){pagination.pageNumber=1}
    let data: any ={
        datalist:[],
        IsUsePagination:true,
        pageNumber:pagination.pageNumber,
        pageSize:pagination.pageSize
      }
      for (let i in search.value) { 
          if(search.value[i]){
            data.datalist.push({
            'name':i,
            'value':search.value[i],
            'Compare':i=='jobNumber'||i=='partDrawingNumber'||i=='assemblyBatchNo'?6:0,
          })
          }
      }
    let res =await $post('/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter', axiosdata2(data))
    selectblur.value.blur()
      if(res.returnValue.result.length>0){
        res.returnValue.result.forEach((item:any) => {
          item.dispatchOrderId_componentDrawingName =item.dispatchOrderId.dispatchOrderId_componentDrawingName;
          item.dispatchOrderId_batchNo =item.dispatchOrderId.dispatchOrderId_batchNo;
          item.dispatchOrderId_componentDrawingNumber =item.dispatchOrderId.dispatchOrderId_componentDrawingNumber;
          item.samplingProportion=item.samplingProportion+'%'
          item.glgx=item.dispatchOrderId.dispatchOrderId_processName+'/'+item.dispatchOrderId.dispatchOrderId_processSerialNumber+'/'+item.dispatchOrderId.dispatchOrderId_processNo
        });
        
        listData.value = res.returnValue.result;
        pagination.total=res.returnValue.pagination.totalCount
      }else{
        pagination.total=0
        listData.value =[]
      }
  }
   // 查询表单名称数据
   async function get_qcFormTemplateName() {
        let data: any ={
        datalist:[],
        IsUsePagination:false,
      }
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter',axiosdata2(data))
        if(res.returnValue.result.length>0){
        let arrlist:any[]=[]
        res.returnValue.result.forEach((item:any)=>{
         if(item.name=='102机械性能试验'){
            arrlist.push(item)
          }
        })
        if(arrlist.length>0){
            search.value.qcFormTemplateId=arrlist[0].id
        }
            qcFormTemplateNamelist.value=arrlist
            loadData(1)
        }else{
          qcFormTemplateNamelist.value=[]
        }
    }

 function loadDataclick(e:any){
  pagination.pageNumber=e
   loadData('')
 }
   
  // =========== 2.主体列表 ===========
  interface listType {
    [x: string]: any,
  }
  let checkedassemblyBatchNoList=ref<listType[]>([])  //传过来的批量报工数据
  let listData = ref<listType[]>([])
  // 表单名称下拉选择数据
  let qcFormTemplateNamelist=ref<listType[]>([])
  // 卡片字段
  let fieldConf=[{
    label:'工作号:',
    prop:'jobNumber'
  },{
    label:'批次号:',
    prop:'assemblyBatchNo'
  },{
    label:'部件图号:',
    prop:'partDrawingNumber'
  },{
    label:'零件图号:',
    prop:'dispatchOrderId_componentDrawingNumber'
  },{
    label:'质检点位:',
    span:'2',
    prop:'qcPointTypeName'
  },
  {
    label:'表单名称:',
    span:'2',
    prop:'qcFormTemplateName'
  },
  {
    label:'关联工序:',
    prop:'glgx'
  }]
    // 参数封装方法 焊缝明细参数
   function axiosdata2(e:any){
      let FilterConditions: Array<{}> = []
      if(e){
        e.datalist.forEach((item:any)=>{
          if(item.Lbracket){
            FilterConditions.push({
                      "FilterField": item.name,   //字段名
                      "Compare": item.Compare,   //默认0  需要模糊查询就传6
                      "Value": item.value,   //参数值
                      "Relation":item.Relation||1,
                      'Lbracket':item.Lbracket,
                      "Expresstype": 0,
                  })
          }else if(item.Rbracket){
            FilterConditions.push({
                      "FilterField": item.name,   //字段名
                      "Compare": item.Compare,   //默认0  需要模糊查询就传6
                      "Value": item.value,   //参数值
                      "Relation":item.Relation||1,
                      'Rbracket':item.Rbracket,
                      "Expresstype": 0,
                  })
          }else{
            FilterConditions.push({
                      "FilterField": item.name,   //字段名
                      "Compare": item.Compare,   //默认0  需要模糊查询就传6
                      "Value": item.value,   //参数值
                      "Relation":item.Relation||1,
                      "Expresstype": 0,
                  })
          }
        })
      }
      // relation":0   //如果是最后一个就加上这个
      if(FilterConditions.length>0){
        FilterConditions.forEach((item:any,index)=>{
          if(FilterConditions.length-1==index){
            item.relation=0
          }
        })
      }
      let datas={
          "entityFilter": {
              "FilterConditions": FilterConditions,
              "SortConditions": [],
              "IsUsePagination": e?e.IsUsePagination:false,   //是否需要分页
              "Pagination": {
                  "PageIndex": e?e.pageNumber:0,
                  "PageSize": e?e.pageSize:0,
                  "PageCount": 0,
                  "TotalCount": 0
              }
          }
      }
      return datas
    }
  
  // 点击卡片
  function goTask(obj:any){
    window.sessionStorage.setItem('searchdaata', JSON.stringify(search.value))
       obj.isreturn=isreturn.value   // 油包跳转过来的 是否跳转回去
       obj.waterpressure=waterpressure.value  //水压跳转过来的 是否跳转回去
       obj.checkedassemblyBatchNoList=checkedassemblyBatchNoList.value
    router.push({name:'Mechanical_Propertiesdetail', state:{params:JSON.stringify(obj)}})
  }

  </script>
  
  <style scoped>
  .Testingtype{
    position: absolute;
   right: 0;
    top: 10px;
    z-index: 3;
  }
  .headerview{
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
  
  .load-text{
    padding: 50px 5px 100px 5px;
  }
  
  </style>