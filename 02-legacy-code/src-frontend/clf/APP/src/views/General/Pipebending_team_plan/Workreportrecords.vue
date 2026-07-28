<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <main class="fx-fill" style="overflow: hidden;">
            <div class="fill-tabs">
                <div class="el-tab-pane fx-col">
                    <el-row :gutter="5"  class="serchbox">
                        <el-col :span="12">
                            <el-input size="default" v-model="search.jobNumber" @keyup.enter="loadData" placeholder="工作号"
                                style="padding-bottom: 5px;">
                            </el-input>
                            <el-select style="width: 100%;"  v-model="search.productionStatus" @change="loadData" clearable  placeholder="状态"  >
                                <el-option v-for="item in statusdata" :key="item.value" :label="item.label" :value="item.value">
                            </el-option>
                            </el-select>
                        </el-col>
                        <el-col :span="12">
                            <el-input size="default" style="padding-bottom: 5px;" v-model="search.componentDrawingNumber" @keyup.enter="loadData" placeholder="部件图号">
                            </el-input>
                            <el-input size="default" v-model="search.partDrawingNumber" @keyup.enter="loadData" placeholder="零件图号">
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
let currentPage = ref(1)//当前页码
let totality = ref(0)//数据总条数
/* 2.变量声明 */
let loading = ref(false);
let statusdata=ref([
        {
          value: "0",
          label: "未报工",
        },
        {
          value: "1",
          label: "已报工",
        },
        {
          value: "2",
          label: "已完工",
        }
      ]) //状态选择下拉数据
// 搜索
let search = reactive({
    jobNumber: '',
    partDrawingNumber: '',
    componentDrawingNumber: '',
    productionStatus:''
})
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
    label: '班组:',
    prop: 'teamName',
}, {
    label: '产线:',
    prop: 'lineName',
    span: 2
},  {
    label: '开始日期:',
    prop: 'planBeginDate',
    // format: (val: string) => val.substring(0, 10)
},  {
    label: '结束日期:',
    prop: 'planEndDate',
    // format: (val: string) => val.substring(0, 10)
},  {
    label: '计划量:',
    prop: 'qty',
    span: 1
},{
    label: '已完成量:',
    prop: 'finishQty',
    span: 1,
    // format: (val: string) => {
    //     if (val == '0') {
    //         return '未开始'
    //     } else if (val == '1') {
    //         return '生产中'
    //     } else {
    //         return '已完成'
    //     }
    // }
},]
/* 3.事件函数 */

 // 请求参数封装方法
 function axiosdata(e:any){
      let FilterConditions: Array<{}> = []
      if(e){
        e.datalist.forEach((item:any)=>{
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
    let res= await $post('/api/dgmompt/dgmomgl/v1.0/elbowclassplanpage_frm/extension/filter', axiosdata(data))
    // console.log('获取列表数据',res)
    if (res.returnValue.result.length>0) {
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

//分页切换加载
function currentnumber(e: number) {
    currentPage.value = e;
    loadData();
}
// 点击卡片
function cardClick(obj: object, index: any) {
    window.sessionStorage.setItem('productionStatus',search.productionStatus)
    window.sessionStorage.setItem('partDrawingNumber',search.partDrawingNumber)
    window.sessionStorage.setItem('componentDrawingNumber',search.componentDrawingNumber)
    window.sessionStorage.setItem('jobNumber',search.jobNumber)
    router.push({
        name: 'Reporting_for_work', state: { params: JSON.stringify(obj) }
    })

}
/* 5.默认执行函数 */
onMounted(() => {
    document.title='弯管任务列表'
    let [productionStatus,partDrawingNumber,componentDrawingNumber,jobNumber]=[sessionStorage.getItem('productionStatus'),sessionStorage.getItem('partDrawingNumber'),sessionStorage.getItem('componentDrawingNumber'),sessionStorage.getItem('jobNumber')]
    if(productionStatus){search.productionStatus=productionStatus}
    if(partDrawingNumber){search.partDrawingNumber=partDrawingNumber}
    if(componentDrawingNumber){search.componentDrawingNumber=componentDrawingNumber}
    if(jobNumber){search.jobNumber=jobNumber}
    loadData();
    sessionStorage.removeItem('productionStatus')
   sessionStorage.removeItem('partDrawingNumber')
   sessionStorage.removeItem('componentDrawingNumber')
    sessionStorage.removeItem('jobNumber')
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