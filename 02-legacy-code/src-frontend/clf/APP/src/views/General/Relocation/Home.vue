<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <main class="fx-fill" style="overflow: hidden;">
            <div class="fill-tabs">
                <div class="el-tab-pane fx-col">
                    <el-row :gutter="5" class="serchbox">
                        <el-col :span="12">
                            <el-select style="width: 100%;" v-model="search.momWarehouseId"
                                @change="momWarehouseData_change" clearable placeholder="仓库">
                                <el-option v-for="item in momWarehouseData" :key="item.ID" :label="item.warehouseName"
                                    :value="item.ID">
                                </el-option>
                            </el-select>
                        </el-col>
                        <el-col :span="12">
                            <el-input size="default" v-model="search.hwName" @keyup.enter="loadData(1)"
                                placeholder="货位" style="padding-bottom: 5px;">
                                <template #append><el-icon @click="addscanQRCode" style="color:#409eff ;">
                                        <CameraFilled />
                                    </el-icon>
                                </template>
                            </el-input>
                        </el-col>

                        <el-col :span="24" style="padding-top: 5px;">
                            <el-input size="default" style="margin-top:5px" v-model="search.mark"
                                @keyup.enter="loadData(1)" placeholder="牌号/检验编码">
                                <template #append><el-icon @click="loadData(1)" style="color:#409eff ;">
                                        <Search />
                                    </el-icon>
                                </template>
                            </el-input>
                        </el-col>
                    </el-row>
                    <div style="display: flex;justify-content:space-between;padding-bottom: 10px">
                        <span></span>
                        <el-pagination style="margin:5px 10px -5px !important" small background
                            layout="total,prev, pager, next" :total="totality"
                            @current-change="(value: number) => currentnumber(value)" v-model:current-page="currentPage"
                            class="mt-4"> </el-pagination>
                    </div>
                    <!-- 卡片列表 -->
                    <ListCard :Data="listData1" :field-conf="fieldConf" :card-class-name="cardClass"
                        @load-data="setCardData" @click-card="cardClick" :column=2>
                        <template #default="{ row }">
                            <div style="padding:0 20px 10px 20px;display: flex;justify-content:center;">
                                    <button class="btn bgcolor" @click.stop="baking_change(row)">移库</button>
                            </div>
                        </template>
                    </ListCard>
                </div>
            </div>


            <el-dialog v-model="dialogVisible" :title="dialogVisibletitle" :close-on-click-modal="false" width="90%" :before-close="handleClose" >
          <div style="width: 100%;display: flex;align-items: center;margin-bottom: 15px;">
              物料名称：{{ changedata.mommaterialname }}， 牌号：{{ changedata.mommark }}，数量：{{ changedata.momphysicallnventory }}
          </div>
          <div style="width: 100%;display: flex;align-items: center;margin-bottom: 15px;">
              规格：{{ changedata.momspecifications }}， 检验编码：{{ changedata.mominspectioncode }}
          </div>
          <div style="width: 100%;display: flex;align-items: center;margin-bottom: 15px;">
              换入库区：
              <el-select style="width: 70%;" @change="WarehouseareaDatachange" v-model="updatedata.kqid"  clearable  placeholder="库区"  >
                      <el-option v-for="item in WarehouseareaData" :key="item.ID" :label="item.MomReservoirAreaName" :value="item.ID">
                      </el-option>
              </el-select>
          </div>
          <div style="width: 100%;display: flex;align-items: center;margin-bottom: 15px;">
              换入货位：
              <el-select style="width: 70%;" v-model="updatedata.hwid"  @change="StoragelocationData_change"  placeholder="货区"  >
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

            <!-- 扫描 -->
            <!-- <qrcode-scanner @decodedCode="decodedCode" @errorCode="errorCode" ref="QRCODE"></qrcode-scanner>
            <el-drawer v-model="qrTypeShow" direction="btt" class="drawer-header" title="扫码方式">
                <el-button type="primary" link size="large" style="width: 35%;">
                    <label class="file-select">
                        <b class="txt">相 册</b>
                        <input class="files" type="file" id="myFileInput" style="width: 100%;height: 100%;opacity: 0;"
                            @change="seleceFile" />
                    </label>
                </el-button>
                <el-button type="primary" link size="large" style="width: 35%;" @click="openCamera">摄像头</el-button>
            </el-drawer> -->
        </main>
    </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import ListCard from "@/components/listCard.vue";
import { ElMessageBox, ElMessage } from 'element-plus'
import { scanQRCode } from "@/utils/tool";
import { $post, $get, $put } from '@/utils/request'
import  utils  from "@/utils/utils";
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
// 扫码
let QRCODE = ref();
let qrTypeShow = ref(false);
/* 2.变量声明 */
let currentPage = ref(1)//当前页码
let totality = ref(0)//数据总条数
let loading = ref(false);
let dialogVisible = ref(false)
let dialogVisibletitle = ref('')
let search = reactive({
    hwName:'',  //货位
    mark:'',  //牌号/检验编码
    momWarehouseId:'', //仓库ID
    ckname:''
})
let changedata:any = reactive({})
let updatedata = reactive({
    kqid:'',
    hwid:'',
    momAvailableStock:''
})
let listData1 = ref<listType[]>([]); // 卡片列表
let momWarehouseData = ref<listType[]>([]);   //仓库下拉数据
let WarehouseareaData=ref<listType[]>([]); // 库区下拉选择列表
let StoragelocationData=ref<listType[]>([]); // 货位下拉选择列表
// 卡片字段
let fieldConf = [{
  label: '物料名称:',
  prop: 'mommaterialname',
},
{
  label: '库区:',
  prop: 'momreservoirareaname',
},
{
  label: '牌号:',
  prop: 'mommark',
},
{
  label: '规格:',
  prop: 'momspecifications',
}, {
  label: '单位:',
  prop: 'momunit',
}, {
  label: '检验编码:',
  prop: 'mominspectioncode',
},{
  label: '烘焙次数:',
  prop: 'mombakingcount',
},
{
  label: '工号:',
  prop: 'momjobnumber',
  format: (val: string) => val?val:'-'
},{
  label: '部件图号:',
  prop: 'mompartdrawno',
  format: (val: string) => val?val:'-'
},
{
  label: '货位:',
  prop: 'momgoodsallocation',
},{
  label: '数量:',
  prop: 'momphysicallnventory',
},

]
/* 3.事件函数 */
// 获取仓库数据
async function get_momWarehouseData2() {
  let res= await $get('/api/dgmompt/dgmomgl/v1.0/dryingMachineManagement/dryingMachineManagementService/getWarehouseArea/'+changedata.value.ckid+'/0')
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
// 退炉  换炉库区选择
function WarehouseareaDatachange(e:any){
  updatedata.hwid = ''
  StoragelocationData.value=[]  //清空货位数据
  if(e){
      get_StoragelocationData(e)
  }
}
// 货位选择判断
function StoragelocationData_change(e:any){
  if(e==changedata.value.hwid){
      updatedata.hwid = ''
      ElMessage({ message: '不能选择相同货位，请重新选择！', type: 'error',});return
  }
}
// 扫码成功回调
function decodedCode(decodedText: any, decodedResult: any) {
    // document.getElementById('myFileInput').value = ''; // 清空已选的文件
    search.hwName = decodedText
    currentPage.value = 1
    loadData('')
}
  // 打开平台扫描功能
    function addscanQRCode() {
    scanQRCode().subscribe(decodedCode);
    }
//扫码失败
// function errorCode() {
//     document.getElementById('myFileInput').value = ''; // 清空已选的文件
// }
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
// 仓库选择事件
function momWarehouseData_change(e: any) {
    if (e) {
        momWarehouseData.value.forEach((item:any)=>{
            if(e==item.ID){
                search.ckname=item.warehouseName
            }
        })
    } else {
      search.ckname=''
    }
    loadData(1)
}
// 弹窗确定按钮
async function submit_change(){
    if(!updatedata.kqid){
        ElMessage({ message: '请选择库区', type: 'error',});return
    }
    if(!updatedata.hwid){
        ElMessage({ message: '请选择货位', type: 'error',});return
    }
    if(!updatedata.momAvailableStock){
        ElMessage({ message: '请输入数量', type: 'error',});return
    }
    if(Number(updatedata.momAvailableStock)>Number(changedata.value.momphysicallnventory)){
        ElMessage({ message: '输入的数量不能大于'+changedata.value.momphysicallnventory, type: 'error',});return
    }
    let datas={
        "wlid": changedata.value.wlid,   //物料ID
        "ckid": changedata.value.ckid,    //仓库ID
        "kqId": updatedata.kqid,    //选择的库区ID
        "hwId": updatedata.hwid,    //货位ID
        "id": changedata.value.id,   //子表ID
        "momBakingCount": changedata.value.mombakingcount,   //烘焙次数
        'momInspectionCode':changedata.value.mominspectioncode, //检验编码
        "number": Number(updatedata.momAvailableStock)    //换炉数量
    }
    let res= await $post('/api/dgmompt/dgmomgl/v1.0/dryingMachineManagement/dryingMachineManagementService/relocation',datas)
    if(res.status==200){
        handleClose()
        ElMessage({ message: res.info, type: 'success',});
        setTimeout(() => {loadData('')}, 500);
    }
   
}
// 关闭弹窗
function handleClose() {
    dialogVisible.value = false
    updatedata=utils.resetForm(updatedata)
}

// 1.移库按钮
function baking_change(row: any) {
    updatedata.momAvailableStock=row.momphysicallnventory
    dialogVisibletitle.value = '移库'
    changedata.value = row
    dialogVisible.value = true
    get_momWarehouseData2()
}
// 请求参数封装方法
function axiosdata(e: any) {
    let FilterConditions: Array<{}> = []
    if (e) {
        e.datalist.forEach((item: any) => {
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
    if (FilterConditions.length > 0) {
        FilterConditions.forEach((item: any, index) => {
            if (FilterConditions.length - 1 == index) {
                item.relation = 0
            }
        })
    }
    let datas = {
        "entityFilter": {
            "FilterConditions": FilterConditions,
            "SortConditions": [],
            "IsUsePagination": e ? e.IsUsePagination : false,   //是否需要分页
            "Pagination": {
                "PageIndex": e ? e.pageNumber : 0,
                "PageSize": e ? e.pageSize : 0,
                "PageCount": 0,
                "TotalCount": 0
            }
        }
    }
    return datas
}
// 获取首页筛选下拉仓库数据
async function get_momWarehouseData() {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/dryingMachineManagement/dryingMachineManagementService/getDefaultWarehouse')
    if (res.status == 200) {
        momWarehouseData.value = res.data
        if (res.data.length > 0 && !search.momWarehouseId) {
            search.momWarehouseId = res.data[0].ID
            momWarehouseData.value.forEach((item:any)=>{
                if(search.momWarehouseId==item.ID){
                    search.ckname=item.warehouseName
                }
            })
        }
    } else {
        momWarehouseData.value = []
    }
}
// 查询、加载
async function loadData(e: any) {
    if (e == 1) { currentPage.value = 1 }
    let datas = {
        "ckName": search.ckname||'',
        "hwName": search.hwName,
        "mark": search.mark,
        "inspectionCode": search.mark,
        "pageSize": 20,
        "currentPage":currentPage.value
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/dryingMachineManagement/dryingMachineManagementService/getRelocationMainList',datas)
    if (res.status == 200) {
        listData1.value = res.data
        totality.value = res.count
    } else {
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
    loadData('');     //获取列表
}
// 点击卡片
function cardClick(obj: object, index: any) {
}
/* 5.默认执行函数 */
onMounted(() => {
    document.title = '焊材移库'
    get_momWarehouseData()   //获取仓库
    setTimeout(() => {
            loadData('')
        }, 800);
})
function cardClass(item: any) {
    if (item.momExecutionStatus == 0) {
        return 'green'
    }
    return ''
}
</script>

<style scoped>
.serchbox {
    padding: 5px;
}
</style>