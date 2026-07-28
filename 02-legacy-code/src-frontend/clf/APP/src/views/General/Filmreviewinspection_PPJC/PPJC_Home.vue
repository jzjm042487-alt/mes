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
              <el-col >
                <div style="display: flex;flex-wrap: wrap;">
                <div class="headerview">
                   <el-input size="default" clearable style="width: 97%;" v-model="search.jobNumber" @keyup.enter="loadData(1)" placeholder="工号">
                </el-input>
                </div>
                <div class="headerview">
                   <el-input size="default" clearable style="width: 97%;" v-model="search.partDrawingNumber" @keyup.enter="loadData(1)" placeholder="部件图号">
                </el-input>
                </div>
                <div class="headerview" style="width:100%;margin-bottom:10px">
                   <el-input size="default" clearable style="width: 97%;" v-model="search.pDrawingNumber" @keyup.enter="loadData(1)" placeholder="零件图号">
                     <template #append><el-icon @click="loadData(1)" style="color:#409eff ;">
                        <Search />
                      </el-icon></template>
                  </el-input>
                </div>
              </div>
              </el-col>
              <el-pagination :total="pagination.total" :current-page="pagination.pageNumber" :page-size="pagination.pageSize"
              @current-change="loadDataclick" layout="total, prev, pager, next ,slot" background small
              style="margin: 0 0 0 auto;"></el-pagination>
            </el-row>
           
              <ListCard :Data="listData" :field-conf="fieldConf"  @click-card="goTask" :column="2">
              </ListCard>
           
          </div>
        </div>
      </main>
      
    </div>
  </template>
  
  <script setup lang="ts">
  import { ref, reactive , onMounted } from "vue";
  import { useRouter } from "vue-router";
  import ListCard from "@/components/listCard.vue";
  import { $post  } from '@/utils/request'
  import type { TabsPaneContext } from 'element-plus'
  let activeName = ref('first')  //first
  const router = useRouter();
  const handleClick = (tab: TabsPaneContext, event: Event) => {
    search.value.taskStatus=tab.index=='0'?3:4
    loadData(1)
}
  onMounted(()=>{
    document.title='评片检查'
     let datas= JSON.parse(sessionStorage.getItem('searchdata')||'{}');
    Object.assign(search.value, datas);
    if(datas.taskStatus){ activeName.value=datas.taskStatus=='3'?'first':'second'}
    sessionStorage.removeItem('searchdata')
    loadData(1)
  })


  // =========== 1.头部搜索 ===========
  let Testingtype=ref();
  let loading=ref(false);
  let pagination = reactive<{ [x: string]: any }>({
    total: 0,//总数
    pageNumber: 1,//页数
    pageSize: 10,
  })
  
  // 查询
  let search = ref<any>({
    zzpId:'null',
    taskStatus:'3',
    jobNumber:'',  //工号
    partDrawingNumber:'',  //部件图号
    pDrawingNumber:'',   //零件图号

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
            'Compare':i=='jobNumber'||i=='partDrawingNumber'||i=='pDrawingNumber'?6:0,
          })
          }
      }
      let arr: Array<{}> = []
      arr=[{name:'flawType',value:'RT',Compare:0,Relation:2,Lbracket:'('},{name:'flawType',value:'TOFD',Compare:0,Rbracket:")"}]
      data.datalist= data.datalist.concat(arr)
      data.datalist.forEach((item:any,index:any)=>{
          if(item.name=='zzpId'){
              item.Compare=12
          }
      })
    let res =await $post('/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter', axiosdata2(data))
      if(res.returnValue.result.length>0){
        res.returnValue.result.forEach((item:any) => {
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



 function loadDataclick(e:any){
  pagination.pageNumber=e
   loadData('')
 }
   
  
  // =========== 2.主体列表 ===========
  interface listType {
    [x: string]: any,
  }
  let listData = ref<listType[]>([])
  // 卡片字段
  let fieldConf=[{
    label:'工作号:',
    prop:'jobNumber'
  },{
    label:'部件图号:',
    prop:'partDrawingNumber'
  },{
    label:'焊缝类型:',
    prop:'weldTypeName'
  },{
    label:'抽检比例:',
    prop:'samplingProportion'
  },{
    label:'透照张数:',
    prop:'sliceBitsNum'
  },{
    label:'透照米数:',
    prop:'finishSliceBitsLen'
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
    window.sessionStorage.setItem('Testingtype',Testingtype.value)
    window.sessionStorage.setItem('searchdata',JSON.stringify(search.value))
    router.push({name:'PPJC_detail', state:{params:JSON.stringify(obj)}})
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