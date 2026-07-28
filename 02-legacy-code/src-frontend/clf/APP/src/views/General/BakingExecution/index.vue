<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <main class="fx-fill" style="overflow: hidden;">
            <div class="fill-tabs">
                <div class="el-tab-pane fx-col">
                    <el-row :gutter="5"  class="serchbox">
                        <el-col :span="12">
                            <el-select   style="padding-bottom: 5px;width: 100%;" v-model="search.momWarehouseId" @change="loadData" clearable  placeholder="仓库"  >
                                <el-option v-for="item in momWarehouseData" :key="item.id" :label="item.momWarehouseName" :value="item.id">
                                </el-option>
                            </el-select>
                            <el-select  style="padding-bottom: 5px;width: 100%;" v-model="search.momClassesId" @change="loadData" clearable  placeholder="班次"  >
                                <el-option v-for="item in momClassesData" :key="item.id" :label="item.momClassesName" :value="item.id">
                                </el-option>
                            </el-select>
                        </el-col>
                        <el-col :span="12">
                            <el-date-picker style="width: 100%;margin-bottom: 6px;" @change="loadData" value-format="YYYY-MM-DD" v-model="search.momTaskTime" type="date"
                                placeholder="日期" />
                            <el-select  style="width: 100%;" v-model="search.momExecutionStatus" @change="loadData" clearable  placeholder="状态"  >
                                <el-option v-for="item in statusdata" :key="item.value" :label="item.label" :value="item.value">
                                </el-option>
                            </el-select>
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
                        <template #default="{row,index}">
                            <div style="position: relative;">
                                <div style="position: absolute;right: 10px;top: 0;background-color: #007bffec;width: 25px;height: 25px;border-radius: 50px;text-align: center;line-height: 25px;color: white;">{{index+1}}</div>
                            </div>
                            <button class="btn bgcolor" style="margin-bottom: 10px;" @click.stop="detail_change(row)">查看任务明细</button>
                        </template>
                    </ListCard>
                </div>
            </div>
            <!-- :before-close="handleClose" -->
            <el-drawer v-model="drawer" title="查看任务明细" direction="btt" size="76vh" :with-header="false" :close-on-click-modal="true">
              <div style="height: 100%;overflow: auto;">
                <VTable :tableData="tableData" height="70vh" style="padding: 0;" :columns="columns" :ispagination="false"></VTable>
              </div>
            </el-drawer>
        </main>
    </div>
</template>
  
<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter } from "vue-router";
import VTable from '@/components/table/index.vue'
import ListCard from "@/components/listCard.vue";
import { $post,$put } from '@/utils/request'
import utils from "@/utils/utils";
const router = useRouter();
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
let currentPage = ref(1)//当前页码
let totality = ref(0)//数据总条数
/* 2.变量声明 */
let loading = ref(false);
let drawer=ref(false)
let statusdata=ref([
        {
          value: "0",
          label: "未开始",
        },
        {
          value: "1",
          label: "执行中",
        },
        {
          value: "2",
          label: "已完成",
        }
      ]) //状态选择下拉数据
// 搜索
let search = reactive({
    momTaskTime:'',  //日期
    momWarehouseId:'',  //仓库ID
    momClassesId:'',   //班次ID
    momExecutionStatus:'0',   //状态
})
let columns=[{
    label:'牌号',
    align:'center',
    prop:'momBasicData_MomMark',
   },{
    label:'规格',
    align:'center',
    prop:'momBasicData_MomSpecifications',
   },{
    label:'计划量',
    align:'center',
    prop:'momNumber'
   }
]
// 卡片列表
let listData1 = ref<listType[]>([]);
let momWarehouseData=ref<listType[]>([]);   //仓库下拉数据
let  momClassesData=ref<listType[]>([]);   //班次下拉数据
let tableData=ref<listType[]>([]);//查看明细数据
// 卡片字段
let fieldConf = [{
    label: '仓库:',
    prop: 'MomWarehouseName',
}, 
{  label: '班次:',
    prop: 'MomClassesName',
},
 {  label: '日期:',
    prop: 'momTaskTime',
    format: (val: string) => val.substring(0, 10)
},{
    label: '烘焙温度:',
    prop: 'momBakingTemperature',
    format: (val: string) => val?val:'-'
}, {
   label: '烘焙时间:',
   span: 1,
    prop: 'momBakingTime',
    format: (val: string) => val?val:'-'
} ,
{
    label: '状态:',
    prop: 'momExecutionStatus',
    format: (val: string) => {
        if (val == '0') {
            return '未开始'
        } else if (val == '1') {
            return '执行中'
        } else {
            return '已完成'
        }
    }
},
]
/* 3.事件函数 */
// 列表查看明细按钮
async function detail_change(row:any){
    let res = await $put('/api/dgmompt/dgmomgl/v1.0/dgmomglykrw_frm/extension/retrieve/'+row.id)
      drawer.value=true
      if(res.returnValue.dgmomglykrwmxs.length>0){
        res.returnValue.dgmomglykrwmxs.forEach((item:any) => {
            item.momBasicData_MomMark=item.momBasicData.momBasicData_MomMark   //牌号
            item.momBasicData_MomSpecifications=item.momBasicData.momBasicData_MomSpecifications   //规格
            item.momProductionOrderId_momJobNumber=item.momProductionOrderId.momProductionOrderId_momJobNumber   //工号
            item.momProductionOrderId_momPartsDrawingNumber=item.momProductionOrderId.momProductionOrderId_momPartsDrawingNumber   //图号
        });
            tableData.value=res.returnValue.dgmomglykrwmxs
        }else{
            tableData.value=[]
        }
}
 // 获取仓库数据
async function get_momWarehouseData() {
    let data: any ={ datalist:[],IsUsePagination:false,}
    let res= await $post('/api/dgmompt/dgmomgl/v1.0/dgmomglyjyckfromz_frm/extension/filter', utils.axiosdata(data))
    momWarehouseData.value=res.returnValue.result
}
 // 获取班次数据
 async function get_momClassesData() {
    let data: any ={ datalist:[],IsUsePagination:false,}
    let res= await $post('/api/dgmompt/dgmomgl/v1.0/dgyjyclassesmanagefromz_frm/extension/filter', utils.axiosdata(data))
    momClassesData.value=res.returnValue.result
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
            if(i!='momTaskTime'){
                data.datalist.push({
                    'name':i,
                    'value':search[i],
                    'Compare':6
                })
            }
          }
      }
      if(search.momTaskTime){
                data.datalist.push({
                    'name':'momTaskTime',
                    'value':search.momTaskTime+' 00:00:00',
                    'Compare':3
                })
                data.datalist.push({
                    'name':'momTaskTime',
                    'value':search.momTaskTime+' 23:59:59',
                    'Compare':5
                })
            }
    let res= await $post('/api/dgmompt/dgmomgl/v1.0/dgmomglykrw_frm/extension/filter', utils.axiosdata(data))
    if (res.returnValue.result.length>0) {
        res.returnValue.result.forEach((item:any)=>{
            item.MomWarehouseName=item.momWarehouseId.momWarehouseId_MomWarehouseName   //仓库名称
            item.MomClassesName=item.momClassesId.momClassesId_MomClassesName       //班次名称
        })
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
    loadData();     //获取列表
}
// 点击卡片
function cardClick(obj: object, index: any) {
    window.sessionStorage.setItem('params',JSON.stringify(obj) )
    window.sessionStorage.setItem('searchdata',JSON.stringify(search) )
    router.push({
        name: 'BakingExecution_detail', state: { params: JSON.stringify(obj) }
    })
}
/* 5.默认执行函数 */
onMounted(() => {
    document.title='烘焙执行'
    let datas=JSON.parse(sessionStorage.getItem('searchdata')||'{}')
    window.Object.assign(search, datas);
    search.momTaskTime=datas.momTaskTime||utils.datachange2('','')
    sessionStorage.removeItem('searchdata')
    loadData();   //获取列表
    get_momWarehouseData()   //获取仓库
    get_momClassesData()    //获取班次
})
function cardClass(item: any) {
    if (item.momExecutionStatus == 0) {
        return 'green'
    }
    return ''
}
</script>
  
<style scoped>
.el-drawer__header{
    margin-bottom: 0px!important;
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

.serchbox {
    padding: 5px;
}
</style>