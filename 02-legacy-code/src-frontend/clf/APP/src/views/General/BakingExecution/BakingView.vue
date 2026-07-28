<template>
    <div class="fx-col" style="height: 100%;background-color: #fff">
        <main class="parent" style="overflow: auto;">
            <div class="titleview">
                <span>任务信息</span>
                <span></span>
            </div>
            <div class="minbox" style="padding-bottom: 0;">
                <!-- 任务信息 -->
                <el-descriptions :column="2" >
                    <el-descriptions-item min-width="130px" label="仓库:">{{ clickdata.MomWarehouseName }}</el-descriptions-item>
                    <el-descriptions-item min-width="130px" >
                    </el-descriptions-item>
                    <el-descriptions-item label="日期:">{{ clickdata.momTaskTime ||'-'}}</el-descriptions-item>
                    <el-descriptions-item  label="班次:">{{ clickdata.MomClassesName||'-' }}</el-descriptions-item>
                    <el-descriptions-item label="烘焙时间:">{{ clickdata.momBakingTime ||'-'}}</el-descriptions-item>
                    <el-descriptions-item label="烘焙温度:">{{ clickdata.momBakingTemperature||'-'}}</el-descriptions-item>
                    <el-descriptions-item label="烘焙设备:">{{ details.momHJGLId_MomDryingMachineName ||'-'}}</el-descriptions-item>
                    <el-descriptions-item label="烘焙人员:">{{ details.momEmployeeId_Name||'-'}}</el-descriptions-item>
                </el-descriptions>
                <el-descriptions :column="1"  >
                    <el-descriptions-item label="装炉时间:" >{{ details.momBakingStartTime||'-'}}</el-descriptions-item>
                </el-descriptions>
                <el-descriptions :column="2" >
                    <el-descriptions-item label="最大装炉量(KG):">{{ details.momMaxFurnacesNum ||'-'}}</el-descriptions-item>
                    <el-descriptions-item  label="实际装炉量(KG):">{{ details.momActualFurnacesNum||'-' }}</el-descriptions-item>
                </el-descriptions>
            </div>
            <div style="border-bottom:1px solid #e5e2e2;width:94%;margin:auto"></div>
            <div class="titleview">
                <span>装炉明细</span>
               <div>
               </div>
            </div>
            <div style="height: 55vh;overflow: auto;">
                <div v-if="tableData.length>0" style="margin-bottom: 20px;">
                    <div  class="center_view" v-for="(item,index) in tableData" :key="index" >
                    <div>牌号：{{item.inventoryId_MomMaterialId_MomMark||'-'}}</div>
                    <div>规格：{{item.inventoryId_MomMaterialId_MomSpecifications||'-'}}</div>
                    <div>检验编码：{{item.inventoryId_MomInspectionCode||'-'}}</div>
                    <div>烘焙次数：{{item.inventoryId_MomBakingCount}}</div>
                    <div>装炉量：{{ item.inventoryId_MomPhysicallnventory }} </div>
                    <div>装炉位置：{{ item.inventoryId_MomGoodsAllocation_MomGoodsAllocation }} </div>
                </div>
            </div>
            <div v-else class="nodata">暂无数据</div>
            </div>
          
        </main>
    </div>
</template>
<script setup lang="ts">
import { useRouter } from "vue-router";
import { onMounted, ref, } from "vue";
import { $post } from '@/utils/request'
import utils from '@/utils/utils'
let clickdata: any = ref({});   //首页的数据
let details: any = ref({});   //接收上一个页面传过来的数据
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}

// 卡片列表, 
let tableData=ref<listType[]>([]);//table数据
const router = useRouter();
onMounted(() => {
    //获取上一页传过来的值
    if(history.state.params){
        const detailsparams = JSON.parse(history.state.params);
        details.value = detailsparams
    }
    const params = JSON.parse(sessionStorage.getItem('params')||'{}');
    clickdata.value = params
    clickdata.value.momTaskTime=clickdata.value.momTaskTime.substring(0, 10)
    document.title ='烘焙查看'
    get_detailData()
})
    // 查询详情数据
    async function get_detailData() {
        let data: any ={
            datalist:[{name:'bakingRecordId',value:details.value.id}],
            IsUsePagination:false
        }
      let res = await $post('/api/dgmompt/dgmomgl/v1.0/bakingrecorddetailpage_frm/extension/filter',utils.axiosdata(data))
      if(res.returnValue.result.length>0){
        res.returnValue.result.forEach((item:any) => {
            item.inventoryId_MomMaterialId_MomMark=item.inventoryId.inventoryId_MomMaterialId_MomMark   //牌号
            item.inventoryId_MomMaterialId_MomSpecifications=item.inventoryId.inventoryId_MomMaterialId_MomSpecifications   //规格
            item.inventoryId_MomInspectionCode=item.inventoryId.inventoryId_MomInspectionCode   //检验编码
            item.inventoryId_MomBakingCount=item.inventoryId.inventoryId_MomBakingCount   //烘焙次数
            item.inventoryId_MomPhysicallnventory=item.inventoryId.inventoryId_MomPhysicallnventory   //装炉量
            item.inventoryId_MomGoodsAllocation_MomGoodsAllocation=item.inventoryId.inventoryId_MomGoodsAllocation_MomGoodsAllocation   //装位置
            
        });
        tableData.value=res.returnValue.result
    }
      }

</script>
<style scoped>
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
    padding: 100px 0;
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
  background-color: white;
  border-radius: 5px;
  margin-top: 10px;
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