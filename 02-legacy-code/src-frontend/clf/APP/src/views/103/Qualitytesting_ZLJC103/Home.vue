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
            
                <div class="headerview">
                   <el-input size="default" clearable style="width: 98%;" v-model="search.dispatchOrderId_batchNo" @keyup.enter="loadData(1)" placeholder="批次号">
                </el-input>
                </div>
                <div class="headerview">
                  <el-select style="width: 98%;"  v-model="search.qcTaskType" @change="loadData(1)" clearable  placeholder="质检类型"  >
                        <el-option label="专检" value="2" ></el-option>
                        <el-option label="自检" value="3" ></el-option>
                        <el-option label="首检" value="4" ></el-option>
                        <el-option label="抽检" value="5" ></el-option>
                        <el-option label="互检" value="6" ></el-option>
                   </el-select>
                </div>
                <div class="headerview">
                  <!-- <div style="width: 32%;text-align: left;">表单名称:</div> @change="loadData(1)"-->
                  <el-select style="width: 98%;" ref="selectblur"  @visible-change="momallocationidVisible" v-model="search.qcFormTemplateId" filterable  clearable  placeholder="表单名称"  >
                    <el-option v-for="(item) in qcFormTemplateNamelist" :key="item.id" :label="item.name" :value="item.id" ></el-option>
                   </el-select>
                               
                </div>
                <div class="headerview">
                <el-input size="default" v-model="search.pDrawingNumber" @keyup.enter="loadData(1)" placeholder="零件图号">
                                <template #append><el-icon @click="loadData(1)" style="color:#409eff ;">
                                        <Search />
                                    </el-icon></template>
                            </el-input>
                </div>
              </div>
              </el-col>
              <el-pagination :total="pagination.total" :pager-count="5" :current-page="pagination.pageNumber" :page-size="pagination.pageSize"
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
  import { useRouter,useRoute } from "vue-router";
  import  utils from "@/utils/utils";
  import ListCard from "@/components/listCard.vue";
  import { $post  } from '@/utils/request'
  import { ElMessage, ElLoading } from 'element-plus';
  let activeName = ref('first')  //first
  const router = useRouter();
  const route = useRoute();
  const handleClick = (tab: any, event: Event) => {
    pagination.pageNumber=1
    search.value.taskStatus=tab.index=='0'?2:3
    window.sessionStorage.setItem('taskStatus',tab.index)
    loadData(1)
}

  onMounted(()=>{
    document.title='103质量检查'
      let queryParams = {};
      queryParams = route.query;
      const params = queryParams as any; 
      if(route.query.momqctask){
        sessionStorage.removeItem('searchdaata')
            search.value.qcFormTemplateId=route.query.formid  //表单名称ID
            search.value.id = route.query.momqctask
            isreturn.value = params.isreturn || false  //是否返回
            waterpressure.value = params.waterpressure || false  //水压报工跳转过来的
            sessionStorage.setItem('luciflag', params.luciflag)
            get_qcFormTemplateName(1);
      } else if(params.gh){
        sessionStorage.removeItem('searchdaata')
        sessionStorage.setItem('luciflag',params.luciflag)
        search.value.jobNumber=params.gh  //工号
         search.value.partDrawingNumber=params.bjth  //部件图号
        search.value.pDrawingNumber=params.gpth  //零件图号
        isreturn.value=params.isreturn||false  //是否返回
        search.value.dispatchOrderId_batchNo=params.mombatchno?decodeURIComponent(params.mombatchno):''
        waterpressure.value=params.waterpressure||false  //水压报工跳转过来的
        checkedassemblyBatchNoList.value=params.checkedassemblyBatchNoList?JSON.parse(params.checkedassemblyBatchNoList):[]
        if(params.formName){
           formName.value=params.formName?decodeURIComponent(params.formName):''
           get_qcFormTemplateName(1)
        }else{
          search.value.qcFormTemplateId=params.formid  //表单名称ID
          get_qcFormTemplateName(1)
        }
      }else{
         get_qcFormTemplateName(1)
        sessionStorage.removeItem('luciflag')
      }
    // 获取缓存的筛选条件
      let [searchdaata] = [sessionStorage.getItem('searchdaata')]
       if(searchdaata){
          Object.assign(search.value, JSON.parse(searchdaata))
          activeName.value=search.value.taskStatus==2?'first':'second'
       }
      sessionStorage.removeItem('searchdaata')
  })

  // =========== 1.头部搜索 ===========
  let formName=ref('');  //传过来的表单名称
  let loading=ref(false);
  let isreturn=ref(false) //是否跳转回去
  let waterpressure=ref(false) //水压报工
  let pagination = reactive<{ [x: string]: any }>({
    total: 0,//总数
    pageNumber: 1,//页数
    pageSize: 20,
  })
  const selectblur = ref()
  // 查询
  let search = ref<any>({
    dispatchOrderId_batchNo:'',  //批次号
    jobNumber:'',  //工号
    partDrawingNumber:'',  //部件图号
    pDrawingNumber:'',   //零件图号
    taskStatus: "2", //状态 任务状态(任务状态-0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完
    qcTaskType: "",
    qcFormTemplateId:'',// 表单名称ID
  })
function momallocationidVisible(data: any) {
  if (!data) {
    selectblur.value.blur();
  }
}
  // 加载数据
  async function loadData(e:any) {
    if(e==1){pagination.pageNumber=1}
    if(search.value.qcFormTemplateId==''){
      ElMessage.error('请选择表单名称');return
    }
    let data: any ={
        datalist:[],
        IsUsePagination:true,
        pageNumber:pagination.pageNumber,
        pageSize:pagination.pageSize
      }
      const compareMap = {
          'pDrawingNumber': 6,
          'dispatchOrderId_batchNo': 6,
          'jobNumber': 7,
          'partDrawingNumber': 7
        };

        for (let i in search.value) { 
          if (search.value[i]) {
            data.datalist.push({
              'name': i,
              'value': search.value[i],
              'Compare': compareMap[i] || 0 // 优先取映射值，无则默认0
            });
          }
        }
    let res =await $post('/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter', utils.axiosdata(data))
    // selectblur.value.blur()
      if(res.returnValue.result.length>0){
        res.returnValue.result.forEach((item:any) => {
       
          item.dispatchOrderId_componentDrawingName =item.pDrawingName;
          item.assemblyBatchNo =item.dispatchOrderId.dispatchOrderId_batchNo;
          item.dispatchOrderId_componentDrawingNumber =item.pDrawingNumber;
          item.samplingProportion=item.samplingProportion+'%'
          if(item.dispatchOrderId.dispatchOrderId_processName){
            item.glgx=item.dispatchOrderId.dispatchOrderId_processName+'/'+item.dispatchOrderId.dispatchOrderId_processSerialNumber+'/'+item.dispatchOrderId.dispatchOrderId_processNo
          }else{
            item.glgx=''
          }
        });
        listData.value = res.returnValue.result;
        pagination.total=res.returnValue.pagination.totalCount
      }else{
        pagination.total=0
        listData.value =[]
      }
  }
   // 查询表单名称数据
   async function get_qcFormTemplateName(e) {
        let data: any ={
        datalist:[{name:'momWorkshopId',value:'ba78a506-8f9f-49d3-8632-e548746c7b56'}],
        IsUsePagination:false,
      }
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter',utils.axiosdata(data),true)
        if(res.returnValue.result.length>0){
          let arrList=res.returnValue.result.filter(item=>item.performType=='1')
          arrList.forEach(item=>{ 
            if(formName.value==item.name){
              search.value.qcFormTemplateId=item.id
            }
          })
          qcFormTemplateNamelist.value=arrList
          // 代表着跳转过来的查询
          if(e==1){
            loadData(1)
          }
        }else{
          qcFormTemplateNamelist.value=[]
        }
        //  loadData(0)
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
    prop:'pDrawingNumber'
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
  // , {
  //       label: '是否检验:',
  //       prop: 'momInventoryState',
  //       format: (val: string) => {
  //           if (val == '0') {
  //               return '未盘点'
  //           } else if (val == '1') {
  //               return '盘点中'
  //           } else if (val == '2') {
  //               return '已完成'
  //           } else if (val == '3') {
  //               return '提交待审核'
  //           }
  //       }
  //   }
  {
    label:'关联工序:',
    prop:'glgx'
  }]

  // 点击卡片
  function goTask(obj:any){
    window.sessionStorage.setItem('searchdaata', JSON.stringify(search.value))
       obj.isreturn=isreturn.value   // 油包跳转过来的 是否跳转回去
       obj.waterpressure=waterpressure.value  //水压跳转过来的 是否跳转回去
       obj.checkedassemblyBatchNoList=checkedassemblyBatchNoList.value
     
    router.push({name:'Qualitytesting_ZLJCdetail103', state:{params:JSON.stringify(obj)}})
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