<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
      <!-- 主体列表 -->
      <main class="fx-fill" style="overflow: hidden;">
        <div class="fill-tabs">
          <div style="display:flex;align-items:center;justify-content: center;width:100%">
            <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
                <el-tab-pane label="可退库单据" name="first"></el-tab-pane>
                <el-tab-pane label="退库历史" name="second"></el-tab-pane>
            </el-tabs>
         </div>
          <div class="el-tab-pane fx-col">
            <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
              <el-col >
                <div style="display: flex;flex-wrap: wrap;">
                <div class="headerview" >
                   <div style="width: 28%;text-align: left;margin-left:3%">工号:</div>
                   <el-input size="default" clearable style="width: 60%;" v-model="search.jobNumber" @keyup.enter="loadData" placeholder="工号">
                </el-input>
                </div>
                <div class="headerview">
                    <div style="width: 28%;text-align: left;">部件图号:</div>
                   <el-input size="default" clearable style="width: 65%;" v-model="search.partNo" @keyup.enter="loadData" placeholder="部件图号">
                </el-input>
                </div>
                <div class="headerview" style="width:95%;margin-left:2%" @click="showtime=true">
                  <div style="width: 20%;text-align: left;">单据时间:</div>
                  <DateRange @submit="DateRangeChange" width="100%" :search="false"></DateRange>
                </div>
              </div>
              </el-col>
            </el-row>
              <ListCard :Data="listData" :min-date="minDate" :max-date="maxdate" :field-conf="fieldConf"  @click-card="goTask" :column="2">
              </ListCard>
          </div>
        </div>
      </main>
    </div>
  </template>
  
  <script setup lang="ts">
  import { ref, reactive , onMounted } from "vue";
  import { useRouter } from "vue-router";
  import DateRange from "@/components/DateRange.vue";
  import ListCard from "@/components/listCard.vue";
  import { $post  } from '@/utils/request'
  import  { TabsPaneContext,ElMessage } from 'element-plus'
  let activeName = ref('first')  //first
  let showtime=ref(false)
  const router = useRouter();
  const handleClick = (tab: TabsPaneContext, event: Event) => {
    search.value.flag=tab.index
    loadData()
}
  onMounted(()=>{
    document.title='零件退库'
    let datas= JSON.parse(sessionStorage.getItem('searchdata')||'{}');
    Object.assign(search.value, datas);
     activeName.value=datas.flag=='0'?'first':'second'
    sessionStorage.removeItem('searchdata')
      loadData()
  })


  // =========== 1.头部搜索 =========== 
  let loading=ref(false);
  let minDate=ref(2010, 0, 1)
  let maxdate=ref(2010, 0, 1)
  // 卡片字段
  let fieldConf=[{
    label:'单据编号:',
    span:2,
    prop:'momoutcode'
  },{
    label:'单据时间:',
    span:2,
    prop:'momdocumenttime'
  },{
    label:'单据状态:',
    prop:'momdocumentstate',
    format: (momdocumentstate:any)=>{
      if(momdocumentstate==0){
				return "已完成"
			}else if(momdocumentstate==1){
				return "存草稿"
			}else if(momdocumentstate==2){
				return "已红冲"
			}else if(momdocumentstate==3){
				return "待出库"
			}
    }
    // format: (val: string) =>val=== null ?'否':'是'
  },{
    label:'工号:',
    prop:'momjobnumber'
  },{
    label:'部件号:',
    prop:'mompartsdrawingnumber'
  },{
    label:'所属班组:',
    prop:'momteamname'
  },{
    label:'申请人:',
    prop:'name_CHS'
  }]
  // 查询
  let search = ref<any>({
    jobNumber:'',  //工号
    partNo:'',  //部件图号
    startTime:'',   //开始时间
    endTime:'',   //结束时间
    flag: "0", //状态0 待出库 1已出库

  })
  // 选择日期区间
  function DateRangeChange(values:any) {
    if(values[0]!=''){
      search.value.startTime=values[0]+' '+'00:00:00'
      search.value.endTime=values[1]+' '+'23:59:59'
    }else{
      search.value.startTime=''
      search.value.endTime=''
    }
    showtime.value=false
    loadData()
    }
  
  // 加载数据
  async function loadData() {
    let res =await $post('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getTKMainListData', search.value)
      if(res.status==200){
        if(res.data.length>0){
          listData.value = res.data
        }else{
          listData.value =[]
        }
      }else{
        listData.value =[]
        ElMessage.error(res.info);
      }
      
  }
  
  // 侧边弹窗
  let drawer = ref(false);
  let formData = reactive({
    name: '',
    id: '',
    age: '',
    code: '',
    date:'',
    text:''
  })
   

  // =========== 2.主体列表 ===========
  interface listType {
    [x: string]: any,
  }
  let listData = ref<listType[]>([])


  // 点击卡片
  function goTask(obj:any){
      window.sessionStorage.setItem('searchdata',JSON.stringify(search.value))
    router.push({name:'Partapplication_LJSLdetail', state:{params:JSON.stringify(obj)}})
  }
  </script>
  
  <style scoped>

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