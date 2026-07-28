

<template>
    <div class="fx-col" style="height: 100%;background-color: #fff;overflow:auto">
        <main class="parent">
            <!-- 任务详情 -->
            <el-descriptions :column="2" class="minbox">
                <el-descriptions-item min-width="130px" label="任务详情"></el-descriptions-item>
                <el-descriptions-item min-width="130px" >
                </el-descriptions-item>
                <el-descriptions-item min-width="130px" label="工号:">{{ clickdata.jobNumber }}</el-descriptions-item>
                <el-descriptions-item label="部件号:">{{ clickdata.partsDrawingNumber ||'-'}}</el-descriptions-item>
                <el-descriptions-item  label="零件名:">{{ clickdata.componentOrderId_partsDrawingName||'-' }}</el-descriptions-item>
                <el-descriptions-item label="零件号:">{{ clickdata.componentDrawingNumber ||'-'}}</el-descriptions-item>
                <el-descriptions-item label="派工量:">{{ clickdata.nums}}
                </el-descriptions-item>
                <el-descriptions-item label="完成量:">{{ clickdata.reportNum}}
                </el-descriptions-item>
            </el-descriptions> 
            <div style="border-bottom:1px solid #e5e2e2;width:100%"></div>
            <ListCard :Data="Partselection_data" :field-conf="fieldConf"  :column=2>
            </ListCard>
      
        </main>
    </div>
</template>
<script setup lang="ts">
import { useRouter } from "vue-router";
import { onMounted, ref, } from "vue";
import { $post,$get } from '@/utils/request'
import qrcodeScanner from "@/components/QrcodeReader.vue";
import VTable from '@/components/table/index.vue'
import { ElMessage,ElMessageBox } from 'element-plus'
let clickdata: any = ref({});
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
// 卡片列表
let listData = ref<listType[]>([]);//卡片
let Partselection_data=ref<listType[]>([]);   
let ispagination=ref(false)   //列表是否开启分页
let status_type=ref(0)


// 卡片字段
let fieldConf = [{
    label: '批次号:',
    prop: 'batchNo',
}, {  label: '数量:',
    prop: 'reportQty',
}, {
   label: '报工时间:',
    prop: 'reportDate',
    span: 2,
},{
    label: '报工人员:',
    prop: 'detail',
    span: 2,
}]
const router = useRouter();

onMounted(() => {
    //获取上一页传过来的值
    if(history.state.params){
        const params = JSON.parse(history.state.params);
        clickdata.value = params
    }
    get_reportRecord();  //获取报工记录数据
     document.title ='报工记录'
    })  
   
   // 查询报工记录数据
   async function get_reportRecord() {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/reportRecord/'+clickdata.value.id)
    if(res.length>0){
        Partselection_data.value=res
    }else{
        Partselection_data.value=[]
    }
    }

    /* 4.功能按钮函数 */
</script>
<style scoped>
.titles{
    padding-top:10px;
    text-align:left;
    padding-left:3.5%;
    font-size:15px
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