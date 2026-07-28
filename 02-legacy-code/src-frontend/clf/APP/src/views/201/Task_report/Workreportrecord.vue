<template>
    <div class="body-bg fx-col">
        <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
            <div class=" no-search">
                <div class="el-tab-pane fx-col">
                            <div  class="center_views" v-for="(item,index) in queryBgmxByOrderidList" :key="index">
                                <div style="width: 100%;">报工时间：{{item.momendtime}}</div>
                                <div style="width: 100%;">报工人：{{item.momusername}}</div>
                                <div style="width: 100%;">报工工时：
                                    <el-input v-if="item.isupdate" size="default" clearable style="width: 70%;" v-model="item.momby10" placeholder="部件图号">
                                    </el-input>
                                    <span v-else>{{item.momby10}}</span>
                                </div>
                                <div class="fx" style="justify-content: center;width: 100%;">
                                    <el-button type="danger" @click="item_change(item,1)" size="small">撤回</el-button>
                                    <el-button type="primary" v-if="!item.isupdate" @click="item.isupdate=true" size="small">编辑</el-button>
                                    <el-button type="primary" v-if="item.isupdate" @click="item_change(item,2)" size="small">保存</el-button>
                                </div>
                            </div>
                           <div v-if="queryBgmxByOrderidList.length==0"><van-empty description="暂无报工数据" /></div>
                
                </div>
            </div>
        </main>
    </div>
</template>
<script setup lang="ts">
import { onMounted, ref, computed } from "vue";
  import { useRouter } from 'vue-router'
import { $get, $post,$put,$del } from "@/utils/request"; 
import { ElMessage,ElMessageBox } from 'element-plus';
onMounted(() => {
    if (history.state.params) {
        const params = JSON.parse(history.state.params);
        Object.assign(routeQuery.value, params)
    }
    queryBgmxByOrderid()
})
const router = useRouter()
let routeQuery:any = ref({})//上一个页面的传参
interface listType {
    [x: string]: any,
}
let queryBgmxByOrderidList=ref<listType[]>([])   //已完成的数据显示
// 撤回报工
async function withdrawBgmx(row:any) {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/withdrawBgmx', {
        id: row.id,
        basetotalmanhour: row.basetotalmanhour,
        momby10: row.momby10,
        momDispatchOrder: row.momDispatchOrder
        })
        if(res.status==200){
             ElMessage.success('撤回成功!');
             setTimeout(() => {
                queryBgmxByOrderid()
             }, 500);
        }else{
            ElMessage.error(res.info);
        }
}
// 1删除报工记录 2保存编辑报工记录
async function item_change(row:any,type:any){
    if(type==1){
        ElMessageBox.confirm('确定要撤回吗？','温馨提示',{
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
        }).then(() => {
            withdrawBgmx(row)
        }).catch(() => {})
    }else{
        if (row.momby10 == "") {
            ElMessage.error('请输入报工工时！'); return
        }
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/updateBgmx', {
            id: row.id,
            basetotalmanhour: row.basetotalmanhour,
            momby10: row.momby10,
            momDispatchOrder: row.momDispatchOrder
        })
        if(res.status==200){
            row.isupdate = false
             ElMessage.success('报工工时编辑成功');
        }else{
            ElMessage.error(res.info);
        }
    }
}
// 获取报工记录
async function queryBgmxByOrderid() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/Material/queryBgmxByOrderid', {id:routeQuery.value.id})
    if(res.status==200){
        queryBgmxByOrderidList.value=res.data||[]
    }else{
        queryBgmxByOrderidList.value=[]
        ElMessage.error(res.info);
    }
}
</script>

<style scoped>
.custom-drawer .el-drawer__container {
  z-index: 1000; /* 设置一个足够高的值 */
}
  .center_views>div,.center_views2>div{
    width: 47%;
    font-size: 14px;
    text-align: left;
    padding-left: 3%;
    padding-top: 12px;
  }
  .center_views{
    display: flex;
    flex-wrap: wrap;
    width: 95%;
    margin: auto;
    padding-bottom: 10px;
    background-color: white;
    border-radius: 5px;
    margin-top: 10px;
    box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
  }
  .center_views2{
    display: flex;
    flex-wrap: wrap;
    width: 95%;
    margin: auto;
    padding-bottom: 10px;
    box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
    background-color: #c8dbee;
    border-radius: 5px;
    margin-top: 10px;
  }
.userlist_name {
    color: #1989fa;
}

.userlist_center {
    font-size: 16px;
    padding-bottom: 10px;
    display: flex;
    align-items: center;
    justify-content: center;
}

.drawer_header_view {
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

.center_view>div>div {
    padding-left: 10px;
}

.center_view>div:nth-child(1) {
    border-bottom: 1px solid #c3c0c0;
    /* padding-bottom: 10px; */
    padding-top: 0;
    width: 100%;
    padding-left: 6px;
    font-weight: 600;
    font-size: 18px;
}

.center_view>div {
    font-size: 16px;
    text-align: left;
    padding-top: 10px;
}

.center_view {
    padding-top: 10px;
    display: flex;
    flex-wrap: wrap;
    width: 96%;
    margin: auto;
    padding-bottom: 10px;
    background-color: white;

}

.qrcode_view {
    position: relative;
    width: 100%;
    background-color: white;
    padding: 10px 0;
    margin-top: 2px;
}

.header_center {
    width: 50%;
    font-size: 14px;
    text-align: left;
    padding-bottom: 10px;
    display: flex;
}

.header_viewtitle {
    text-align: left;
    font-size: 17px;
    font-weight: 600;
    width: 100%;
    padding-bottom: 10px;
    margin-bottom: 15px;
    border-bottom: 1px solid #d3d0d0;
}

.header_view {
    width: 94%;
    margin: auto;
}

.header_box {
    width: 100%;
    margin: auto;
    background-color: white;
    padding: 20px 0;
}

.btn-group {
    width: 100%;
    position: absolute;
    bottom: 0;
    left: 0;
    z-index: 2;
    padding-top: 10px;
    padding-bottom: 10px;
}

.mobileForm {
    position: relative;
    height: 100%;
    overflow: auto;
    background-color: #fff;
}

.header-search {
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
</style>