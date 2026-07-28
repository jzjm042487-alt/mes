<template>
    <div class="body-bg fx-col">
        <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
            <div class=" no-search">
                <div class="el-tab-pane fx-col">
                     <div class="fx" v-if="partDataList.length>0" style="justify-content: space-between;width: 94%;margin: auto;padding-top: 10px;">
                        <div style="font-size: 15px;">工序列表，共有 {{ partDataList.length }} 条数据</div>
                        <div></div>
                     </div>
                            <div  :class="item.isshow?'center_views2':'center_views'" v-for="(item,index) in partDataList" @click="(()=>{item.isshow=!item.isshow})" :key="index">
                                <div style="width: 100%;">工序编码：{{item.processCode}}</div>
                                <div style="width: 100%;">工序名称：{{item.processName}}</div>
                                <div style="width: 100%;">单件工时：{{item.processHour}}</div>
                                <div style="width: 100%;justify-content: center;" class="fx">
                                    <el-button type="primary" size="small" @click.stop="formadd(item)">表单填写</el-button>
                                </div>
                            </div>
                           <div v-if="partDataList.length==0"><van-empty description="暂无数据" /></div>
                           <div style="height: 8vh;"></div>
                    <!-- 底部按钮 -->
                    <el-row justify="space-around" v-if="partDataList.length>0" class="btn-group">
                        <el-button type="primary"  @click="buttom_click(1)" size="large" style="width: 35%;">返回</el-button>
                        <el-button type="primary" @click="buttom_click(2)" size="large" style="width: 35%;">下一步</el-button>
                    </el-row>
                </div>
            </div>
        </main>
    </div>
</template>
<script setup lang="ts">
import { onMounted, ref, computed } from "vue";
  import { useRouter } from 'vue-router'
import {$post } from "@/utils/request"; 
import { ElMessage } from 'element-plus';
onMounted(() => {
    if (history.state.params) {
        const params = JSON.parse(history.state.params);
        Object.assign(routeQuery.value, params)
        getCompOrderData()
    }
})
const router = useRouter()
let routeQuery :any= ref({})//上一个页面的传参
// =========== 2.主体列表 ===========
interface listType {
    [x: string]: any,
}
let partDataList=ref<listType[]>([])   //已完成的数据显示
// 表单填写
function formadd(item:any){
    router.push({name:'zpExpressionFormfilling', state:{params:JSON.stringify(item)}})
}
// 点击底部按钮
 function buttom_click(e:any){
    if (e == 1) {
        window.history.go(-1); return
    }
    let arr:any[]=[]
    partDataList.value.forEach((item:any)=>{
        if(item.isshow){
            arr.push(item)
        }
    })
    if(arr.length==0){
        ElMessage.error('请选择工序数据！');return
    }
    routeQuery.value.process=arr
    router.push({name:'Assembly_detail', state:{params:JSON.stringify(routeQuery)}})
 }
  // 获取数据
  async function getCompOrderData() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/assemblyReportService106/getProcessData',{
        momBatchOrderId:routeQuery.value.momBatchOrderId,
        status:routeQuery.value.status
    })
    if(res.status==200){
        if(res.data&&res.data.length>0){
            res.data.forEach((item:any)=>{
                item.Child_level=[]
            })
        }
        partDataList.value=res.data||[]
    }else{
        partDataList.value=[]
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

.btn-group {
    width: 100%;
    position: absolute;
    bottom: 0;
    left: 0;
    z-index: 2;
    padding-top: 10px;
    padding-bottom: 10px;
}

</style>