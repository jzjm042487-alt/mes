<template>
    <div class="body-bg fx-col">
        <main style="overflow: auto;background-color: #eff2f5;height: 100%;">

            <div class=" no-search">
                <div class="el-tab-pane fx-col">
                    <!-- 搜索 -->
                    <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
                        <el-col>
                            <div style="display: flex;flex-wrap: wrap;padding-bottom: 10px">
                                <div class="headerview">
                                    <el-input size="default" clearable style="width: 98%;" v-model="search.processCode"
                                        @keyup.enter="getProcessData" placeholder="工序编码">
                                    </el-input>
                                </div>
                                <div class="headerview">
                                    <el-input size="default" clearable style="width: 98%;" v-model="search.processName"
                                        @keyup.enter="getProcessData" placeholder="工序名称">
                                        <template #append><el-icon @click="getProcessData" style="color:#409eff ;">
                                                <Search />
                                            </el-icon></template>
                                    </el-input>
                                </div>
                            </div>
                        </el-col>
                        <div class="fx" v-if="partDataList.length > 0"
                            style="justify-content: space-between;width: 94%;margin: auto;padding-top: 10px;">
                            <div style="font-size: 15px;">工序列表，共有 {{ partDataList.length }} 条数据</div>
                            <div></div>
                        </div>
                    </el-row>
<!--  @click="(() => { item.isshow = !item.isshow })" -->
                    <div :class="item.isshow ? 'center_views2' : 'center_views'" v-for="(item, index) in partDataList"
                        :key="index">
                        <div style="width: 100%;">工序编码：{{ item.processCode }}</div>
                        <div style="width: 100%;">工序名称：{{ item.processName }}</div>
                        <!-- <div>工序工时：{{ item.processHour||0 }}</div> -->
                        <div style="display: flex;width: 100%;">
                            <div style="width:50%">计划量：{{ item.qty }}</div>
                            <div style="width:50%">工序报工量：{{item.finishedNum}}</div>
                        </div>
                         <div style="display: flex;justify-content: space-between;width: 100%;">
                           <el-input-number :disabled="item.finishedNum>item.qty" v-model.number="item.num" :min="0" placeholder="报工数量"/>
                            <el-button style="margin-right:14px" :disabled="item.finishedNum>item.qty" @click="submitForm(item)" type="primary" >报工</el-button>
                        </div>
                    </div>
                    <div v-if="partDataList.length == 0"><van-empty description="暂无数据" /></div>
                    <div style="height: 8vh;"></div>
                    <!-- 底部按钮 -->
                    <!-- <el-row justify="space-around" v-if="partDataList.length > 0" class="btn-group">
                        <el-button type="primary" @click="buttom_click(1)" size="large"
                            style="width: 35%;">上一步</el-button>
                        <el-button type="primary" @click="buttom_click(2)" size="large"
                            style="width: 35%;">下一步</el-button>
                    </el-row> -->
                </div>
            </div>
             <UserSelect ref="USERSLECT" @submit="onConfirm">
          </UserSelect>
        </main>
       
    </div>
</template>
<script setup lang="ts">
import { onMounted, ref } from "vue";
import { $post } from "@/utils/request";
import { ElMessage } from 'element-plus';
import UserSelect from "@/components/UserSelect.vue";
onMounted(() => {
    // console.log(JSON.parse(history.state.params));
    if (history.state.params) {
        const params = JSON.parse(history.state.params);
        // idsDataList.value = params || []
        // momComponentOrderId.value=history.state.momComponentOrderId
        Object.assign(routeQuery.value, params)
        getProcessData()
    }
})
interface listType {
    [x: string]: any,
}
const USERSLECT = ref();
// 查询
let routeQuery = ref<any>({})
// let momComponentOrderId=ref('')
let search = ref<any>({
    processCode: '',
    processName: ''
})
let partDataList = ref<listType[]>([])   //已完成的数据显示
// let idsDataList = ref<listType[]>([])   //传过来的数据
let submitFormnum=ref(0) //报工数量
let submitFormdata=ref<any>({})
// 点击报工
async function submitForm(row: any) {
    submitFormdata.value=row
    submitFormnum.value=row.num
  if (row.num < 1) {
    ElMessage.warning(`报工数不能为零`)
    return
  } 
  USERSLECT.value.init();
}

// 确认报工
async function onConfirm(val: any[]/*选择的人员*/, cb: Function) {
//   const compDataList = listData.value[clickIndex.value];
//   const {num} = listData.value[clickIndex.value];
  let query: any = {
    userIds: val.map((item) => item.id),
     reportQuantity: submitFormnum.value, //报工数量
    //  compDataList:partDataList.value
     compDataList: [{
      id: routeQuery.value.id,
      process : [submitFormdata.value],
      momComponentDrawNo: routeQuery.value.componentDrawingNumber,
      momComponentName: routeQuery.value.componentDrawingName,
      momJobNumber: routeQuery.value.momJobNumber,
  }] 
};
console.log(query);

  const url = '/api/dgmompt/dgmomgl/v1.0/rollWeldingReportService106/rollWeldingDataReport106';
  let res = await $post(url , query)

  if (res.status == 200) {
    ElMessage({
      type: "success",
      message: '报工成功！'
    })
     USERSLECT.value.cancel();
    window.history.go(-1); 
  } else {
    ElMessage({
      type: "error",
      message: res.info,
    })
  }
};

// 获取数据
async function getProcessData() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/materialPreparationReportService106/getProcessData', {
        // momBatchOrderId: idsDataList.value[0].momBatchOrderId,
        id:routeQuery.value.id,
        processCode: search.value.processCode,
        processName: search.value.processName
    })
    if (res.status == 200) {
        res.data.forEach((item: any) => {
            item.num = 0
        })
        partDataList.value = res.data || []
    } else {
        partDataList.value = []
        ElMessage.error(res.info);
    }
}

</script>

<style scoped>
.headerview {
    width: 50%;
    display: flex;
    align-items: center;
    padding-top: 8px;
}

.custom-drawer .el-drawer__container {
    z-index: 1000;
    /* 设置一个足够高的值 */
}

.center_views>div,
.center_views2>div {
    width: 47%;
    font-size: 14px;
    text-align: left;
    padding-left: 3%;
    padding-top: 12px;
}

.center_views {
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

.center_views2 {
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