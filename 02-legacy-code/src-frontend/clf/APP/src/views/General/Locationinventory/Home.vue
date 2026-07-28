<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <main class="fx-fill" style="overflow: hidden;">
           <div class="fill-tabs">
            <div  class="el-tab-pane fx-col">
                  <!-- 仓库 货位 牌号 检验编码 -->
                <el-row :gutter="5"  class="serchbox">
                    <el-col :span="12">
                        <el-select style="width: 100%;padding-bottom: 5px;" v-model="search.momWarehouseId" @change="loadData(1)" clearable  placeholder="仓库"  >
                        <el-option v-for="item in momWarehouseData" :key="item.ID" :label="item.warehouseName" :value="item.ID">
                        </el-option>
                    </el-select>
                        <el-input size="default" v-model="search.MomGoodsAllocation_MomGoodsAllocation" @keyup.enter="loadData(1)" placeholder="货位"
                            style="padding-bottom: 5px;">
                            <template #append><el-icon @click="qrTypeShow=true" style="color:#409eff ;">
                                <CameraFilled />
                                </el-icon>
                            </template>
                        </el-input>
                    </el-col>
                    <el-col :span="12">
                        <el-input size="default" v-model="search.momMaterialId_MomMark" @keyup.enter="loadData(1)" placeholder="牌号">
                        </el-input>
                        <el-input size="default" style="margin-top:5px" v-model="search.MomInspectionCode" @keyup.enter="loadData(1)" placeholder="检验编码">
                            <template #append><el-icon @click="loadData(1)" style="color:#409eff ;">
                                    <Search />
                                </el-icon>
                            </template>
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
                <ListCard :Data="listData1" :field-conf="fieldConf" :card-class-name="cardClass" @load-data="setCardData" :column=2>
                </ListCard>
            </div>
           </div>
       

              <!-- 扫描 -->
            <qrcode-scanner @decodedCode="decodedCode"  @errorCode="errorCode" ref="QRCODE"></qrcode-scanner>
            <el-drawer v-model="qrTypeShow" direction="btt" class="drawer-header" title="扫码方式">
                <el-button type="primary" link size="large" style="width: 35%;" >
                    <label class="file-select">
                    <b class="txt">相 册</b>
                    <input class="files" type="file" id="myFileInput" style="width: 100%;height: 100%;opacity: 0;" @change="seleceFile" />
                    </label>
                </el-button>
                <el-button type="primary" link size="large" style="width: 35%;" @click="openCamera">摄像头</el-button>
            </el-drawer>
        </main>
    </div>
</template>
  
<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post,$get } from '@/utils/request'
import qrcodeScanner from "@/components/QrcodeReader.vue";
const router = useRouter();
// 扫码
let QRCODE = ref();
let qrTypeShow = ref(false);
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
let currentPage = ref(1)//当前页码
let totality = ref(0)//数据总条数
/* 2.变量声明 */
let loading = ref(false);
 let momWarehouseData=ref<listType[]>([]);   //仓库下拉数据
// 搜索
let search:any = reactive({
    momWarehouseId: '',    //仓库
    momMaterialId_MomMark: '',  //牌号
    MomGoodsAllocation_MomGoodsAllocation: '', //货位
    MomInspectionCode:''  //检验编码
})
// 卡片列表
let listData1 = ref<listType[]>([]);
// 卡片字段
let fieldConf = [
{
    label: '仓库名称:',
    prop: 'momWarehouse_MomWarehouseName',
    format: (val: string) => val||'-'
}, {
    label: '库区名称:',
    prop: 'momReservoirArea_MomReservoirAreaName',
    format: (val: string) => val||'-'
}, {
   label: '货位:',
    prop: 'momGoodsAllocation_MomGoodsAllocation',
    format: (val: string) => val||'-'
}, {
   label: '实物库存:',
    prop: 'momPhysicallnventory'
}, {
   label: '物料名称:',
    prop: 'momMaterialId_MomMaterialName',
    format: (val: string) => val||'-'
},{  
    label: '规格:',
    prop: 'momMaterialId_MomSpecifications',
    format: (val: string) => val||'-'
},{
    label: '牌号:',
    prop: 'momMaterialId_MomMark',
    format: (val: string) => val||'-'
}, {
    label: '单位:',
    prop: 'momMaterialId_MomUnit',
     format: (val: string) => val||'-'
    // span: 2
}, {
    label: '有效日期:',
    prop: 'momPeriodValidity',
    format: (val: string) => val?val.substring(0, 10):'-'
},{
    label: '检验编码:',
    prop: 'momInspectionCode',
    format: (val: string) => val||'-'
},{
    label: '烘焙次数:',
    prop: 'momBakingCount',
}, 
]
/* 3.事件函数 */
    // 扫码成功回调
    function decodedCode(decodedText: any, decodedResult: any) {
        document.getElementById('myFileInput').value = ''; // 清空已选的文件
        search.MomGoodsAllocation_MomGoodsAllocation=decodedText
        currentPage.value=1
        loadData('')
    }
       //扫码失败
   function errorCode(){
        document.getElementById('myFileInput').value = ''; // 清空已选的文件
    }
    //选择文件
    function seleceFile(e: Event) {
        const dom = e.target as any
        QRCODE.value.Init(dom.files[0]);
        qrTypeShow.value = false;
    }
    // 打开扫码
    function openCamera() {
    QRCODE.value.Init();
    qrTypeShow.value = false;
    }
    // 获取烘机名称数据
 async function get_momDryingMachineName(){
    let res= await $get('/api/dgmompt/dgmomgl/v1.0/dryingMachineManagement/dryingMachineManagementService/getDefaultWarehouse')
    if(res.status==200){
        momWarehouseData.value=res.data
        if(res.data.length>0&&!search.momWarehouseId){
            search.momWarehouseId=res.data[0].ID
        }
    }else{
        momWarehouseData.value=[]
    }
}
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
async function loadData(e:any) {
    if(e==1){ currentPage.value=1}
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
    let res= await $post('/api/dgmompt/dgmomgl/v1.0/locationinventory/extension/filter', axiosdata(data))
    if (res.returnValue.result.length>0) {
        res.returnValue.result.forEach((item:any)=>{
            item.momWarehouse_MomWarehouseName=item.momWarehouseId.momWarehouse_MomWarehouseName  //仓库名称
            item.momReservoirArea_MomReservoirAreaName=item.momReservoirAreaId.momReservoirArea_MomReservoirAreaName  //库区名称
            item.momGoodsAllocation_MomGoodsAllocation=item.momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation  //货位
            item.momMaterialId_MomMaterialName=item.momMaterialId.momMaterialId_MomMaterialName  //物料名称
            item.momMaterialId_MomSpecifications=item.momMaterialId.momMaterialId_MomSpecifications  //规格
            item.momMaterialId_MomMark=item.momMaterialId.momMaterialId_MomMark  //牌号
            item.momMaterialId_MomUnit=item.momMaterialId.momMaterialId_MomUnit  //单位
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
    loadData('');
}

/* 5.默认执行函数 */
onMounted(() => {
    document.title='货位库存'
     let datas= JSON.parse(sessionStorage.getItem('searchdata')||'{}');
    Object.assign(search, datas);
    get_momDryingMachineName()
    loadData(1);
    sessionStorage.removeItem('searchdata')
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