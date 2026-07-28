<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <main class="fx-fill" >
             <div class="fill-tabs">
                <div class="el-tab-pane fx-col">
                    <el-pagination :total="pagination.total" :current-page="pagination.pageNumber"
                          :page-size="pagination.pageSize" @current-change="loadDataclick" layout="total, prev, pager, next ,slot"
                          background small style="margin: 10px 0 0 auto;padding-bottom: 10px;"></el-pagination>
                           <!-- 卡片列表 -->
                        <ListCard :Data="listData1" :field-conf="fieldConf" :card-class-name="cardClass" @load-data="setCardData" :column=2>
                            <template #default="{ row }">
                                <button class="btn  bgcolor" @click.stop="seeLJlist(row,1)" style="margin-bottom: 10px;margin-right: 10px;">换炉</button>
                                <button class="btn  bgcolor" @click.stop="seeLJlist(row,2)" style="margin-bottom: 10px;">退炉</button>
                            </template>
                        </ListCard>
                </div>
                
              </div>
            <el-dialog v-model="dialogVisible" :title="dialogVisibletitle" :close-on-click-modal="false" width="90%" :before-close="handleClose" >
            <div style="width: 100%;display: flex;align-items: center;margin-bottom: 15px;">
                物料名称：{{ changedata.momMaterialId_MomMaterialName }}， 牌号：{{ changedata.momMaterialId_MomMark }}，数量：{{ updatedata.numbers }}
            </div>
            <div style="width: 100%;display: flex;align-items: center;margin-bottom: 15px;">
                规格：{{ changedata.momMaterialId_MomSpecifications }}， 检验编码：{{ changedata.momInspectionCode }}
            </div>
            <div style="width: 100%;display: flex;align-items: center;margin-bottom: 15px;">
                换入库区：
                <el-select style="width: 70%;" @change="WarehouseareaDatachange" v-model="updatedata.momGoodsAllocation_MomGoodsAllocation"  clearable  placeholder="库区"  >
                        <el-option v-for="item in WarehouseareaData" :key="item.ID" :label="item.MomReservoirAreaName" :value="item.ID">
                        </el-option>
                </el-select>
            </div>
            <div style="width: 100%;display: flex;align-items: center;margin-bottom: 15px;">
                换入货位：
                <el-select style="width: 70%;" v-model="updatedata.momGoodsAllocationId"  @change="StoragelocationData_change"  placeholder="货区"  >
                        <el-option v-for="item in StoragelocationData" :key="item.ID" :label="item.MomGoodsAllocation" :value="item.ID">
                        </el-option>
                </el-select>
            </div>
            <div style="width: 100%;display: flex;align-items: center;">
                换入数量：
                <el-input size="default" style="width: 70%;" min="1" oninput="if(isNaN(value)) { value = parseFloat(value) } if(value.indexOf('.')>0){value=value.slice(0,value.indexOf('.')+3)}" v-model="updatedata.momAvailableStock" placeholder="数量"></el-input>
            </div>
            <template #footer>
            <div class="dialog-footer">
                <el-button @click="handleClose">取消</el-button>
                <el-button type="primary" @click="submit_change">确定</el-button>
            </div>
            </template>
             </el-dialog>
        </main>
    </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post,$get } from '@/utils/request'
import { ElMessage } from 'element-plus'
let clickdata: any = ref({});   //上个页面传过来的值
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
let pagination = reactive<{ [x: string]: any }>({
  total: 0,//总数
  pageNumber: 1,//页数
  pageSize: 20,
})
let currentPage = ref(1)//当前页码
let dialogVisible=ref(false)  //弹窗
let dialogVisibletitle=ref('') //弹窗标题
/* 2.变量声明 */
let loading = ref(false);
// 搜索
let updatedata = reactive({
    momAvailableStock:'',  //数量
    numbers:'',  //原数量
    momMaterialId_MomMaterialName:'',  //物料名称
    momMaterialId_MomMark:'',  //牌号
    momGoodsAllocation_MomGoodsAllocation:'',  //库区ID
    momGoodsAllocationId:'',  //货位ID
})
let changedata=ref<any>({})  //当前操作的数据
let listData1 = ref<listType[]>([]);// 卡片列表
let WarehouseareaData=ref<listType[]>([]); // 库区下拉选择列表
let StoragelocationData=ref<listType[]>([]); // 货位下拉选择列表
// 卡片字段
let fieldConf = [{
    label: '物料名称:',
    prop: 'momMaterialId_MomMaterialName',
},
{
    label: '牌号:',
    prop: 'momMaterialId_MomMark',
},
{
    label: '规格:',
    prop: 'momMaterialId_MomSpecifications',
}, {
    label: '单位:',
    prop: 'momMaterialId_MomUnit',
}, {
    label: '检验编码:',
    prop: 'momInspectionCode',
},{
    label: '烘焙次数:',
    prop: 'momBakingCount',
},
{
    label: '工号:',
    prop: 'momJobNumber',
    format: (val: string) => val?val:'-'
},{
    label: '部件图号:',
    prop: 'momPartNo',
    format: (val: string) => val?val:'-'
},
{
    label: '货位:',
    prop: 'momGoodsAllocation_MomGoodsAllocation',
},{
    label: '数量:',
    prop: 'momPhysicallnventory',
},

]
/* 3.事件函数 */

// 退炉  换炉库区选择
function WarehouseareaDatachange(e:any){
    updatedata.momGoodsAllocationId=''
    StoragelocationData.value=[]  //清空货位数据
    if(e){
        get_StoragelocationData(e)
    }
}
// 货位选择判断
function StoragelocationData_change(e:any){
    if(e==changedata.value.momGoodsAllocationId.momGoodsAllocationId){
        updatedata.momGoodsAllocationId=''
        ElMessage({ message: '不能选择相同货位，请重新选择！', type: 'error',});return
    }
}
 // 获取仓库数据
 async function get_momWarehouseData() {
    let type=dialogVisibletitle.value=='换炉'?1:0
    let res= await $get('/api/dgmompt/dgmomgl/v1.0/dryingMachineManagement/dryingMachineManagementService/getWarehouseArea/'+changedata.value.momWarehouseId.
momWarehouseId+'/'+type)
    if(res.status==200){
        WarehouseareaData.value=res.data
    }else{
        WarehouseareaData.value=[]
    }
}
 // 根据库区ID获取货位数据
 async function get_StoragelocationData(e:any) {
    let res= await $get('/api/dgmompt/dgmomgl/v1.0/dryingMachineManagement/dryingMachineManagementService/getStorageLocation/'+e)
    if(res.status==200){
        StoragelocationData.value=res.data
    }else{
        StoragelocationData.value=[]
    }
}
function loadDataclick(e: any) {
  pagination.pageNumber = e
  loadData()
}
// 弹窗确定按钮
async function submit_change(){
    if(!updatedata.momGoodsAllocation_MomGoodsAllocation){
        ElMessage({ message: '请选择库区', type: 'error',});return
    }
    if(!updatedata.momGoodsAllocationId){
        ElMessage({ message: '请选择货位', type: 'error',});return
    }
    if(!updatedata.momAvailableStock){
        ElMessage({ message: '请输入数量', type: 'error',});return
    }
    if(updatedata.momAvailableStock>changedata.value.momPhysicallnventory){
        ElMessage({ message: '输入的数量不能大于'+changedata.value.momPhysicallnventory, type: 'error',});return
    }
    let datas={
        "momPeriodValidity": changedata.value.momPeriodValidity,    //有效期
        "momPartNo": changedata.value.momPartNo,    //部件图号
        "momWarehouseId": changedata.value.momWarehouseId.momWarehouseId,   //仓库ID
        "momJobNumber": changedata.value.momJobNumber,   //工号
        "momInspectionCode": changedata.value.momInspectionCode,  //检验编码
        "oldKQId": changedata.value.momReservoirAreaId.momReservoirAreaId,    //原数据的库区ID
        "hjId": clickdata.value.id,     //主表ID
        "kqId": updatedata.momGoodsAllocation_MomGoodsAllocation,    //选择的库区ID
        "momIsGrant": changedata.value.momIsGrant||"0",   //是否可下发
        "momBakingCount": changedata.value.momBakingCount+'',  //烘焙次数
        "momIsSpecialUse": changedata.value.momIsSpecialUse||"0",   //是否可用
        "hwId": updatedata.momGoodsAllocationId,    //货位ID
        "id": changedata.value.id,   //子表ID
        "momMaterialId": changedata.value.momMaterialId.momMaterialId,   //物料ID
        "momNumber": updatedata.momAvailableStock+''    //换炉数量
    }
    if(dialogVisibletitle.value=='退炉'){
        datas.momIsGrant="0"
    }
    let url=dialogVisibletitle.value=='换炉'?'changeFurnace':'decommissioning'
    let res= await $post('/api/dgmompt/dgmomgl/v1.0/dryingMachineManagement/dryingMachineManagementService/'+url,datas)
    if(res.status==200){
        handleClose()
        ElMessage({ message: res.info, type: 'success',});
        setTimeout(() => {loadData()}, 500);
    }
   
}
// 关闭弹窗
function handleClose(){
    dialogVisible.value=false
    updatedata.momGoodsAllocation_MomGoodsAllocation=''
    updatedata.momGoodsAllocationId=''
    updatedata.momAvailableStock=''   //情况已经输入的数量
    WarehouseareaData.value=[]   //清空下拉仓库数据
    StoragelocationData.value=[]  //清空下拉货位数据
}
// 列表按钮点击
function seeLJlist(row:any,type:any){
    dialogVisibletitle.value=type==1?'换炉':'退炉'
    if(type==1&&clickdata.value.momdryingmachinestatus==1){
        ElMessage({ message: '烘焙中不允许换炉！', type: 'error',});
        return
    }
    if(type==2&&clickdata.value.momdryingmachinestatus==1){
        ElMessage({ message: '烘焙中不允许退炉！', type: 'error',});
        return
    }
    updatedata.numbers=row.momPhysicallnventory
    updatedata.momAvailableStock=row.momPhysicallnventory
    changedata.value=row
    dialogVisible.value=true
    get_momWarehouseData();  //查询库区下拉数据
}
// 查询、加载
async function loadData() {
    let data = { 
        "entityFilter": { 
            "FilterConditions": [
                { "filterField": "MomWarehouseId.MomWarehouseId", "value": clickdata.value.ckid, "lbracket": "", "rbracket": "", "relation": "1", "compare": 0, "expresstype": 0 }, 
                { "filterField": "MomReservoirAreaId.MomReservoirAreaId", "value": clickdata.value.kqid, "lbracket": "", "rbracket": "", "relation": 0, "compare": 0, "expresstype": 0 }],
                 "SortConditions": [],
                  "IsUsePagination": true, 
                "Pagination": { "PageIndex": pagination.pageNumber, "PageSize": pagination.pageSize, "PageCount": 0, "TotalCount": 0 } 
            }, 
            "requestInfo": {
                 "dataChange": [],
                 "variableChange": {
                     "ChangeType": "Modify",
                      "ChangeInfo": { "momReservoirAreaId": clickdata.value.kqid }
                 } 
                } 
            }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/dgmomglsymkcmx_frm/extension/filter', data)
    // console.log('获取子表列表数据', res)
    if (res.returnValue.result.length > 0) {
        res.returnValue.result.forEach((item: any) => {
            item.momMaterialId_MomMaterialName = item.momMaterialId.momMaterialId_MomMaterialName   //物料名称
            item.momMaterialId_MomMark = item.momMaterialId.momMaterialId_MomMark  //牌号
            item.momMaterialId_MomSpecifications=item.momMaterialId.momMaterialId_MomSpecifications  //规格
            item.momMaterialId_MomUnit=item.momMaterialId.momMaterialId_MomUnit  //单位
            item.momGoodsAllocation_MomGoodsAllocation=item.momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation  //货位
            item.momMaterialId_MomJobNumber=item.momMaterialId.momMaterialId_MomJobNumber
        })
        pagination.total = res.returnValue.pagination.totalCount
        listData1.value = res.returnValue.result
    } else {
         pagination.total =0
        listData1.value = []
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

/* 5.默认执行函数 */
onMounted(() => {
    document.title = '烘机管理'
    if(history.state.params){
        const params = JSON.parse(history.state.params);
        clickdata.value = params
    }
    loadData();   //获取列表
})
function cardClass(item: any) {
    if (item.momExecutionStatus == 0) {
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