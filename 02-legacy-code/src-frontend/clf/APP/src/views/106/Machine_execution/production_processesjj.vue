<template>
    <div class="body-bg fx-col">
        <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
            
            <div class=" no-search">
                <div class="el-tab-pane fx-col">
                    <!-- 搜索 -->
                    <el-row :gutter="5" align="middle"  justify="space-around" class="aside-search">
                    <el-col >
                        <div style="display: flex;flex-wrap: wrap;padding-bottom: 10px">
                        <div class="headerview">
                        <el-input size="default" clearable style="width: 98%;" v-model="search.processCode" @keyup.enter="getProcessData" placeholder="工序编码">
                        </el-input>
                        </div>
                        <div class="headerview">
                        <el-input size="default" clearable style="width: 98%;" v-model="search.processName" @keyup.enter="getProcessData" placeholder="工序名称">
                            <template #append><el-icon @click="getProcessData" style="color:#409eff ;">
                                                <Search />
                                            </el-icon></template>
                                </el-input>
                        </div>
                    </div>
                    </el-col>
                     <div class="fx" v-if="partDataList.length>0" style="justify-content: space-between;width: 94%;margin: auto;padding-top: 10px;">
                        <div style="font-size: 15px;">工序列表，共有 {{ partDataList.length }} 条数据</div>
                        <div></div>
                     </div>
                    </el-row>
                            <div  :class="item.isshow?'center_views2':'center_views'" v-for="(item,index) in partDataList" @click="(()=>{item.isshow=!item.isshow})" :key="index">
                                <div style="width: 100%;">工序编码：{{item.processCode}}</div>
                                <div style="width: 100%;">工序名称：{{item.processName}}</div>
                                <div>工序工时：{{item.processHour||0}}</div>
                                 <div>工序报工量：{{item.finishedNum}}</div>
                            </div>
                           <div v-if="partDataList.length==0"><van-empty description="暂无数据" /></div>
                           <div style="height: 8vh;"></div>
                    <!-- 底部按钮 -->
                    <el-row justify="space-around" v-if="partDataList.length>0" class="btn-group">
                        <el-button type="primary"  @click="buttom_click(1)" size="large" style="width: 35%;"
                            :disabled="btnAble">上一步</el-button>
                        <el-button type="primary" @click="buttom_click(2)" size="large" style="width: 35%;"
                            :disabled="btnAble">下一步</el-button>
                    </el-row>
                </div>
            </div>
        </main>
    </div>
</template>
<script setup lang="ts">
import { onMounted, ref, computed } from "vue";
  import { useRouter } from 'vue-router'
import { $post} from "@/utils/request"; 
import { ElMessage } from 'element-plus';
  const router = useRouter()
onMounted(() => {
    if (history.state.params) {
        const params = JSON.parse(history.state.params);
        idsDataList.value=params||[]
        Object.assign(routeQuery.value, history.state)
        getProcessData()
    }
})
let btnAble = computed(() => {
    return false
})
// =========== 2.主体列表 ===========
interface listType {
    [x: string]: any,
}
let routeQuery:any=ref({})
  // 查询
  let search = ref<any>({
    processCode:'',
    processName:''
  })
let partDataList=ref<listType[]>([])   //已完成的数据显示
let idsDataList=ref<listType[]>([])   //传过来的数据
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
    idsDataList.value[0].Child_level=arr
    router.push({name:'executejj', state:{params:JSON.stringify(idsDataList.value),momComponentOrderId:routeQuery.value.momComponentOrderId}})
 }
  // 获取数据
  async function getProcessData() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/machiningReportService106/getProcessData',{
          id:idsDataList.value[0].id,
        processCode:search.value.processCode,
        processName:search.value.processName
    })
    if(res.status==200){
        partDataList.value=res.data||[]
    }else{
        partDataList.value=[]
      ElMessage.error(res.info);
    }
  }

</script>

<style scoped>
  .headerview{
    width: 50%;
    display: flex;
    align-items: center;
    padding-top: 8px;
  }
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