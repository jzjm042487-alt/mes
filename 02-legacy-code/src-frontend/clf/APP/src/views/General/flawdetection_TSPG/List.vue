<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
      <!-- 主体列表 -->
      <main class="fx-fill" style="overflow: hidden;">
        <div class="fill-tabs" >
          <div class="el-tab-pane fx-col">
            <!-- 搜索 -->
            <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
              <el-col >
                <div style="display: flex;flex-wrap: wrap;">
                <div class="headerview">
                   <div style="width: 32%;text-align: left;">工号:</div>
                   <el-input size="default" clearable style="width: 65%;" v-model="search.jobNumber" @keyup.enter="confirmClick" placeholder="工号">
                </el-input>
                </div>
                <div class="headerview">
                  <div style="width: 32%;text-align: left;">部件图号:</div>
                   <el-input size="default" clearable style="width: 65%;" v-model="search.partDrawingNumber" @keyup.enter="confirmClick" placeholder="部件图号">
                </el-input>
                </div>
                <div class="headerview" v-if="Testingtype!=4">
                  <div style="width: 32%;text-align: left;">零件图号:</div>
                   <el-input size="default" clearable style="width: 65%;" v-model="search.pDrawingNumber" @keyup.enter="confirmClick" placeholder="零件图号">
                </el-input>
                </div>
                <div class="headerview" v-if="Testingtype==4">
                    <div style="width: 32%;text-align: left;">管圈头码:</div>
                   <el-input size="default" clearable style="width: 65%;" v-model="headerQrCode" @keyup.enter="confirmClick" placeholder="管圈头码">
                </el-input>
                </div>
                <div class="headerview" v-if="Testingtype==4">
                   <div style="width: 32%;text-align: left;">管圈尾码:</div>
                   <el-input size="default" clearable style="width: 65%;" v-model="tailQrCode" @keyup.enter="confirmClick" placeholder="管圈尾码">
                  </el-input>
                </div>
                <div class="headerview" v-if="Testingtype==4" style="justify-content: flex-end;">
                  <el-button @click="confirmClick" type="primary" icon="Search" >搜索</el-button>
                </div>
                <div class="headerview" v-else style="justify-content: flex-end;">
                  <el-button @click="confirmClick" type="primary" icon="Search" >搜索</el-button>
                </div>
            
              </div>
              </el-col>
              <!-- <el-pagination :total="pagination.total" :current-page="pagination.pageNumber" :page-size="pagination.pageSize"
              @current-change="loadDataclick" layout="total, prev, pager, next ,slot" background small
              style="margin: 0 0 0 auto;"></el-pagination> -->
            </el-row>
                <ListCard :Data="listData" :field-conf="fieldConf" @loadMore="loadMore" @click-card="goTask" :column="2">
                </ListCard>
              <div style="height:10vh"></div>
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
  onMounted(()=>{
    if (history.state.params) {
      const params = history.state.params;
      Testingtype.value=params
      if(params==1){
        document.title = 'RT/TOFD派工'
      }else if(params==2){
        document.title = 'UT派工'
      }else if(params==3){
        document.title = 'MT/PT派工'
      }else{
        document.title = '管圈派工'
      }
    }
    let [jobNumber,partDrawingNumber,pDrawingNumber]=[sessionStorage.getItem('jobNumber'),sessionStorage.getItem('partDrawingNumber'),sessionStorage.getItem('pDrawingNumber')]
    if (jobNumber) {
        search.value.jobNumber=jobNumber
    }
    if (partDrawingNumber) {
        search.value.partDrawingNumber=partDrawingNumber
    }
    if (pDrawingNumber) {
        search.value.pDrawingNumber=pDrawingNumber
    }
    sessionStorage.removeItem('jobNumber')
    sessionStorage.removeItem('partDrawingNumber')
    sessionStorage.removeItem('pDrawingNumber')
    if(Testingtype.value==4){
      gqtsloadData(0)
    }else{
      loadData(1)
    }
  })


  let headerQrCode=ref('')
  let tailQrCode=ref('')
  const router = useRouter();
  let Testingtype=ref();
  let loading=ref(false);
  let pagination = reactive<{ [x: string]: any }>({
    total: 0,//总数
    pageNumber: 1,//页数
    pageSize: 200,
  })
  // 卡片字段
  let fieldConf=[{
    label:'工作号:',
    span:2,
    prop:'jobNumber'
  },{
    label:'部件图号:',
    span:2,
    prop:'partDrawingNumber'
  },{
    label:'焊缝类型:',
    span:2,
    prop:'weldTypeName'
  },{
    label:'焊缝条数:',
    prop:'weldTotalNum'
  },{
    label:'母材图号:',
    prop:'pDrawingNumber'
  },{
    label:'探伤类型:',
    prop:'flawType'
  },{
    label:'子材图号:',
    span:2,
    prop:'sDrawinglNumber'
  },{
    label:'关联工序:',
    span:2,
    prop:'glgx'
  }]
  // 查询
  let search = ref<any>({
    zzpId:'null',
    taskStatus:'1',
    jobNumber:'',  //工号
    partDrawingNumber:'',  //部件图号
    pDrawingNumber:'',   //零件图号

  })
  function loadMore(e:any){
    //  console.log('触底了',pagination.total)
  }
  // 管圈探伤加载数据
  async function gqtsloadData(e:any) {
    let datas={
        qcTaskType:'1',   //必传参数
        taskStatus:'1',
        jobNumber:search.value.jobNumber,  //工号
        partDrawingNumber:search.value.partDrawingNumber,  //部件图号
        headerQrCode:headerQrCode.value,
        tailQrCode:tailQrCode.value,
        pagination:{
            pageIndex:pagination.pageNumber,
            pageSize:pagination.pageSize,
        }
    }
    let res =await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/weld/queryQcWeldTask', datas)
      if(res.qcTasks){
        res.qcTasks.forEach((item:any) => {
          if(item.dispatchOrderId){
            item.glgx=item.dispatchOrderId.dispatchOrderId_processName+'/'+item.dispatchOrderId.dispatchOrderId_processSerialNumber+'/'+item.dispatchOrderId.dispatchOrderId_processNo
          }
        });
        let arr=[{
          label:'工号:',
          prop:'jobNumber'
        },{
          label:'部件图号:',
          prop:'partDrawingNumber'
        },{
          label:'母材图号:',
          prop:'pDrawingNumber'
        },{
          label:'探伤类型:',
          prop:'flawType'
        },{
          label:'子材图号:',
          prop:'sDrawinglNumber'
        },{
          label:'焊缝类型:',
          prop:'weldTypeName'
        },{
          label:'焊缝条数:',
          prop:'weldTotalNum'
        }
        ,
        // {
        //   label:'关联工序:',
        //   span:2,
        //   prop:'glgx'
        // },
        {
          label:'管圈头码:',
          span:2,
          prop:'headerQrCode'
        },{
          label:'管圈尾码:',
          span:2,
          prop:'tailQrCode'
        }]
        fieldConf=arr
        listData.value = res.qcTasks
        pagination.total=res.pagination.totalCount
      }else{
        pagination.total=0
        listData.value =[]
      }
  }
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
      if(Testingtype.value==1){
        arr=[{name:'flawType',value:'RT',Compare:0,Relation:2,Lbracket:'('},{name:'flawType',value:'TOFD',Compare:0,Rbracket:")"}]
      }else if(Testingtype.value==2){
        arr=[{name:'flawType',value:'UT',Compare:0}]
      }else{
        arr=[{name:'flawType',value:'PT',Compare:0,Relation:2,Lbracket:'('},{name:'flawType',value:'MT',Compare:0,Rbracket:")"}]
      }
      data.datalist= data.datalist.concat(arr)
      data.datalist.forEach((item:any,index:any)=>{
          if(item.name=='zzpId'){
              item.Compare=12
          }
      })
    let res =await $post('/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter', axiosdata2(data))
      if(res.returnValue.result.length>0){
        res.returnValue.result.forEach((item:any) => {
          if(item.dispatchOrderId){
            item.glgx=item.dispatchOrderId.dispatchOrderId_processName+'/'+item.dispatchOrderId.dispatchOrderId_processSerialNumber+'/'+item.dispatchOrderId.dispatchOrderId_processNo
          }       
        });
        listData.value = res.returnValue.result;
        pagination.total=res.returnValue.pagination.totalCount
      }else{
        pagination.total=0
        listData.value =[]
      }
  }

  // 侧边弹窗
  let drawer = ref(false);


  function confirmClick() {
    pagination.pageNumber=1
    if(Testingtype.value==4){
      gqtsloadData(0)
    }else{
      loadData(1)
    }
    drawer.value = false
  } 
  
  // =========== 2.主体列表 ===========
  interface listType {
    [x: string]: any,
  }
  let listData = ref<listType[]>([])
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
       window.sessionStorage.setItem('jobNumber',search.value.jobNumber)
       window.sessionStorage.setItem('partDrawingNumber',search.value.partDrawingNumber)
       window.sessionStorage.setItem('pDrawingNumber',search.value.pDrawingNumber)
    // router.push({name:'TSPGdetail', state:{params:JSON.stringify(obj)}})
    router.push({ name: 'TSPGlistdetail', state: { params: JSON.stringify(obj) } })
  }

  </script>
  
  <style scoped>
  .Testingtype{
    position: absolute;
    left: 0;
    top: 10px;
    z-index: 3;
  }
  .headerview{
    width: 50%;
    display: flex;
    align-items: center;
    padding-top: 8px;
  }

  
  </style>