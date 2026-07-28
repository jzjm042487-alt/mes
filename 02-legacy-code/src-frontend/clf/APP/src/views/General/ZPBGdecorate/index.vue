<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <main class="fx-fill" style="overflow: hidden;">
            <div class="fill-tabs">
                <div class="el-tab-pane fx-col">
                    <div style="display:flex;align-items:center;justify-content: center;width:100%">
                        <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
                            <el-tab-pane label="待完成" name="first"></el-tab-pane>
                            <el-tab-pane label="已完成" name="second"></el-tab-pane>
                        </el-tabs>
                    </div>
                        <el-row :gutter="5"  class="serchbox">
                            <el-col :span="12">
                                <el-input size="default" v-model="search.componentOrderId_jobNumber" @keyup.enter="loadData" placeholder="工作号"
                                    style="padding-bottom: 5px;">
                                </el-input>
                                <el-input size="default" v-model="search.lineName" @keyup.enter="loadData" placeholder="产线" >
                                </el-input>
                            </el-col>
                            <el-col :span="12">
                                <el-input size="default"  style="padding-bottom: 5px;" v-model="search.componentOrderId_partsDrawingNumber" @keyup.enter="loadData" placeholder="部件图号">
                                </el-input>
                                <el-input size="default" v-model="search.componentOrderId_componentDrawingNumber" @keyup.enter="loadData" placeholder="零件图号">
                                    <template #append><el-icon @click="loadData" style="color:#409eff ;">
                                            <Search />
                                        </el-icon></template>
                                </el-input>
                            </el-col>
                        </el-row>
                        <div style="display: flex;justify-content:space-between;padding-bottom: 10px;">
                            <span></span>
                            <el-pagination
                                style="margin:5px 10px -5px !important" small background layout="total,prev, pager, next" :total="totality"
                                @current-change="(value: number) => currentnumber(value)" v-model:current-page="currentPage"
                                class="mt-4"> </el-pagination>
                        </div>
                        <!-- 卡片列表 -->
                        <ListCard :Data="listData1" :field-conf="fieldConf" :card-class-name="cardClass" @load-data="setCardData"
                            @click-card="cardClick" :column=2>
                            <!-- <template #default="{ row }">
                                <button class="btn  bgcolor" @click.stop="seeLJlist(row)" style="margin-bottom: 10px;">查看零件</button>
                            </template> -->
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
import { $post } from '@/utils/request'
const router = useRouter();
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
let activeName = ref('first')  //first  tab切换
const handleClick = (tab: TabsPaneContext, event: Event) => {
    productionStatus.value=tab.index
    loadData()
}
let currentPage = ref(1)//当前页码
let totality = ref(0)//数据总条数
/* 2.变量声明 */
let loading = ref(false);
// 搜索
let search = reactive({
    componentOrderId_jobNumber: '',  //工号
    componentOrderId_partsDrawingNumber: '',  //部件图号
    componentOrderId_componentDrawingNumber: '',   //零件图号
    lineName:''
})
let productionStatus:any=ref('0')
// 卡片列表
let listData1 = ref<listType[]>([]);
// 卡片字段
let fieldConf = [{
    label: '工  号:',
    prop: 'jobNumber',
}, {  label: '零件号:',
    prop: 'componentDrawingNumber',
}, {
   label: '部件图号:',
    prop: 'partsDrawingNumber'
},{
    label: '产线:',
    prop: 'lineName',
    span: 2
},  {
    label: '开始日期:',
    prop: 'beginDate',
    // format: (val: string) => val.substring(0, 10)
},  {
    label: '结束日期:',
    prop: 'endDate',
    // format: (val: string) => val.substring(0, 10)
},  {
    label: '计划量:',
    prop: 'nums',
    span: 1
},{
    label: '已完成量:',
    prop: 'reportNum',
    span: 1,
},]
/* 3.事件函数 */

 // 请求参数封装方法
 function axiosdata(e:any){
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
// 查询、加载
async function loadData() {
    let data: any ={
        datalist:[],
        IsUsePagination:true,
        pageNumber:currentPage.value,
        pageSize:20
      }
      for (let i in search) { 
          if(search[i]){
            data.datalist.push({
            'name':i,
            'value':search[i],
            'Compare':6
          })
          }
      }
      let arr: Array<{}> = []
      if(productionStatus.value==0){
        arr=[
        {name:'productionStatus',value:'0',Compare:0,Relation:2,Lbracket:'('},
        {name:'productionStatus',value:'1',Compare:0,Rbracket:")"}
      ]
      }else{
        arr=[{name:'productionStatus',value:'2',Compare:0}]
      }
      data.datalist= data.datalist.concat(arr)
    let res= await $post('/api/dgmompt/dgmomgl/v1.0/assemblyplanpage_frm/extension/filter', axiosdata(data))
    if (res.returnValue.result.length>0) {
        res.returnValue.result.forEach(item => {
            item.jobNumber=item.componentOrderId.componentOrderId_jobNumber,
            item.partsDrawingNumber=item.componentOrderId.componentOrderId_partsDrawingNumber,
            item.componentDrawingNumber=item.componentOrderId.componentOrderId_componentDrawingNumber
            item.nums=item.dailyDischargeNum,
            item.componentOrderId_partsDrawingName=item.componentOrderId.componentOrderId_partsDrawingName
            item.ljlb=item.componentOrderId.componentOrderId_ljlb
        });
        listData1.value = res.returnValue.result
        totality.value = res.returnValue.pagination.totalCount
    }else{
        listData1.value = []
        totality.value = 0
    }
   


}

// 加载更多
function setCardData(cb: Function) {
    cb && cb();
}
/* 4.功能按钮函数 */

//分页切换加载
function currentnumber(e: number) {
    currentPage.value = e;
    loadData();
}
// 点击卡片
function cardClick(obj: object, index: any) {
    window.sessionStorage.setItem('lineName',search.lineName)
    window.sessionStorage.setItem('productionStatus',productionStatus.value)
    window.sessionStorage.setItem('partDrawingNumber',search.componentOrderId_partsDrawingNumber)
    window.sessionStorage.setItem('componentDrawingNumber',search.componentOrderId_componentDrawingNumber)
    window.sessionStorage.setItem('jobNumber',search.componentOrderId_jobNumber)
    if(productionStatus.value==0){
        router.push({name: 'ZPBGdecorate_detail', state: { params: JSON.stringify(obj) }})
    }else{
        router.push({name: 'ZPBGdecorate_records', state: { params: JSON.stringify(obj) }})
    }
   

}
/* 5.默认执行函数 */
onMounted(() => {
    document.title='装配报工-装点'
    let [productionStatus,partDrawingNumber,componentDrawingNumber,jobNumber,lineName]=[sessionStorage.getItem('productionStatus'),sessionStorage.getItem('partDrawingNumber'),sessionStorage.getItem('componentDrawingNumber'),sessionStorage.getItem('jobNumber'),sessionStorage.getItem('lineName')]
    if(productionStatus){
        productionStatus=productionStatus.toString()
    }
    if(productionStatus){search.lineName=lineName}
    if(partDrawingNumber){search.componentOrderId_partsDrawingNumber=partDrawingNumber}
    if(componentDrawingNumber){search.componentOrderId_componentDrawingNumber=componentDrawingNumber}
    if(jobNumber){search.componentOrderId_jobNumber=jobNumber}
    loadData();
    sessionStorage.removeItem('productionStatus')
   sessionStorage.removeItem('partDrawingNumber')
   sessionStorage.removeItem('componentDrawingNumber')
    sessionStorage.removeItem('jobNumber')
    sessionStorage.removeItem('lineName')
})
function cardClass(item: any) {
    if (item.productionstatus == 0) {
        return 'green'
    }
    return ''
}
</script>
  
<style scoped>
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

.serchbox {
    padding: 5px;
}
</style>