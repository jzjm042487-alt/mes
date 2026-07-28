<template>
    <div class="fx-col" style="height: 100%;background-color: #fff">
        <main class="parent" style="overflow: auto;">
            <div class="titleview">
                <span>任务信息</span>
                <span></span>
            </div>
            <!-- 任务信息 -->
            <el-descriptions :column="2" class="minbox" >
                <el-descriptions-item min-width="130px" label="仓库:">{{ clickdata.MomWarehouseName }}</el-descriptions-item>
                <el-descriptions-item min-width="130px" >
                </el-descriptions-item>
                <el-descriptions-item label="日期:">{{ clickdata.momTaskTime ||'-'}}</el-descriptions-item>
                <el-descriptions-item  label="班次:">{{ clickdata.MomClassesName||'-' }}</el-descriptions-item>
                <el-descriptions-item label="烘焙时间:">{{ clickdata.momBakingTime ||'-'}}</el-descriptions-item>
                <el-descriptions-item label="烘焙温度:">{{ clickdata.momBakingTemperature||'-'}}
                </el-descriptions-item>
            </el-descriptions>
            <div style="border-bottom:1px solid #e5e2e2;width:94%;margin:auto"></div>
            <div class="titleview">
                <span>任务明细({{tableData.length}})</span>
                <span></span>
            </div>
            <div style="max-height: 30vh;overflow: auto;">
                <div v-if="tableData.length>0" style="margin-bottom: 20px;">
                    <div  class="center_view back1" v-for="(item,index) in tableData" :key="index">
                    <div>工号：{{item.momProductionOrderId_momJobNumber||'-'}}</div>
                    <div>图号：{{ item.momProductionOrderId_momPartsDrawingNumber ||'-'}}</div>
                    <div>牌号：{{item.momBasicData_MomMark||'-'}}</div>
                    <div>规格：{{item.momBasicData_MomSpecifications||'-'}}</div>
                    <div>计划量：{{item.momNumber}}</div>
                    <div>装炉数量：{{ item.momWaitBakingVolume }} </div>
                </div>
            </div>
            <div v-else class="nodata">暂无数据</div>
            </div>
            <div class="titleview">
                <span>任务执行({{listData.length}})</span>
                <button class="btn bgcolor" @click="newbakingchange">新建烘焙</button>
            </div>
            <div v-if="listData.length>0" style="margin-bottom: 20px;">
                    <div  class="center_view back2" v-for="(item,index) in listData" @click="listDatachange(item)" :key="index">
                    <div  style="font-weight: 600;">序号：{{index+1}}</div>
                    <div>烘焙设备：{{item.momHJGLId_MomDryingMachineName}}</div>
                    <div>实际装炉量：{{item.momActualFurnacesNum}}</div>
                    <div>烘焙人：{{item.momEmployeeId_Name}}</div>
                    <div style="width:75%">装炉时间：{{item.version||'-'}}</div>
                    <div style="width:25%">
                        <button class="btn bgcolor" v-if="item.momHJGLId.momHJGLId_MomDryingMachineStatus==5" @click.stop="get_momDryingMachineName(item)">开始烘焙</button>
                        <button class="btn" v-else :disabled="true">开始烘焙</button>
                    </div>
                </div>
            </div>
            <div v-else class="nodata">
                <van-empty description="暂无数据" />
            </div>
   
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
import { useRouter } from "vue-router";
import { onMounted, ref, } from "vue";
import { $post,$get,$put } from '@/utils/request'
import utils from '@/utils/utils.ts'
const router = useRouter();
import { ElMessage,ElMessageBox  } from 'element-plus'
let clickdata: any = ref({});  //上一页传过来的数据接收
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
// 扫码
let QRCODE = ref();
let qrTypeShow = ref(false);
let listData = ref<listType[]>([]);//卡片  返修执行
let tableData=ref<listType[]>([]);//table数据

onMounted(() => {
    //获取上一页传过来的值
    if(history.state.params){
        const params = JSON.parse(history.state.params);
        clickdata.value = params
        clickdata.value.momTaskTime=clickdata.value.momTaskTime.substring(0, 10)
    }

    document.title ='烘焙明细'
    get_detail()
    get_Taskexecution()
})
// 获取烘机名称数据
async function get_momDryingMachineName(row:any){
    Bakingxecution(row)
}
    // 执行开始烘焙方法
    async function Bakingxecution(row:any) {
        let res= await $put('/api/dgmompt/dgmomgl/v1.0/dgmomglsymhjgl_frm/service/startcompletebakingtime',{
            hjids:[row.momHJGLId.momHJGLId],
            flag:0,
        })
        if(res){
            ElMessage({ message: '开始成功', type: 'success',});
            get_Taskexecution()
        }
    }
    //新建烘焙事件
    function newbakingchange(){
        router.push({name: 'NewBaking', state: {  params: JSON.stringify(clickdata.value)}})
    } 
    // 任务执行点击事件
    function listDatachange(item:any){
        router.push({name: 'BakingView', state: { params: JSON.stringify(item)}})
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
      // 查询任务执行数据
      async function get_Taskexecution() {
        let data: any ={
            datalist:[{name:'MomMigrationTaskId',value:clickdata.value.id}],
            IsUsePagination:true,
            pageNumber:1,
            pageSize:100
        }
      let res = await $post('/api/dgmompt/dgmomgl/v1.0/dgmomglhqyhbjlkgzy_frm/extension/filter',utils.axiosdata(data))
      if(res.returnValue.result.length>0){
        res.returnValue.result.forEach((item:any) => {
            item.momHJGLId_MomDryingMachineName=item.momHJGLId.momHJGLId_MomDryingMachineName   //设备名称
            item.momEmployeeId_Name=item.momEmployeeId.momEmployeeId_Name   //烘焙人员
            item.time=item.momBakingStartTime
            if(clickdata.value.momBakingTime){
                item.time=new Date(item.momBakingStartTime).getTime()+ (Number(clickdata.value.momBakingTime) * 60 * 1000);
                var newDate = new Date(item.time);
                item.yjmomBakingEndTime=utils.datachange(newDate)
            }
        });
        listData.value=res.returnValue.result
    }
      }
    // 查询任务明细数据
    async function get_detail() {
      let res = await $put('/api/dgmompt/dgmomgl/v1.0/dgmomglykrw_frm/extension/retrieve/'+clickdata.value.id)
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
  


</script>
<style scoped>
.back1{
    background-color: #c8e1fa;
}
.back2{
    background-color: #eee7cf;
}
.titleview{
    width: 94%;
    display: flex;
    align-items: center;
    justify-content: space-between;
    border-bottom:1px solid #e5e2e2;
    margin: auto;
    font-size: 16px;
    font-weight: 600;
    padding: 10px 0;
}
.nodata{
    width: 100%;
    text-align: center;
    font-size: 15px;
    color: #999;
    padding: 50px 0;
}
 .center_view>div{
  width: 48%;
  font-size: 15px;
  text-align: left;
  padding-left: 2%;
  padding-top: 10px;
}
.center_view{
  display: flex;
  flex-wrap: wrap;
  width: 96%;
  margin: auto;
  padding-bottom: 10px;
  /* background-color: white; */
  border-radius: 5px;
  margin-top: 10px;
  /* border: 1px solid #cecccc; */
  box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
}
.button_bottom>button{
    height:35px;
    width:25%
}
.button_bottom{
    position:absolute;
    display:flex;
    align-items:center;
    justify-content: space-around;
    bottom:0;
    left:0;
    width:100%;
    background-color:white;
    z-index:32;
    padding:10px 0;
}
.userlist_name{
    color: #1989fa;
}
.userlist_center{
    font-size: 16px;
    padding-bottom: 10px;
    display: flex;
    align-items: center;
    justify-content: center;
}
.drawer_header_view{
    position: absolute;
    z-index: 2;
    top: 0;
    left: 3%;
    width: 94%;
    height: 50px;
    background-color: white;
    display: flex;
    align-items: center;
    justify-content: space-between;
    font-size: 18px;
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

.minbox {
    padding: 10px;
}

.box {
    position: fixed;
    bottom: 10px;
    width: 100%;
    height: 40px;
    z-index: 100000;
}
</style>