<template>
    <div class="body-bg fx-col">
        <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
            <div class=" no-search">
                <div class="el-tab-pane fx-col">
                    <div v-for="(item, index) in idsDataList" :key="index">
                        <div class="center_views">
                            <div>工号：{{ item.jobNumber||'-' }}</div>
                            <div>部件号：{{ item.partsDrawingNumber||'-' }}</div>
                            <div>零件序号：{{ item.componentSequenceNumber||'-' }}</div>
                            <div>零件图号：{{ item.componentDrawingNumber }}</div>
                            <div style="width: 100%;">零件名称：{{ item.componentDrawingName }}</div>
                            <div>单板排料数：{{ item.bcQty }}</div>
                        </div>
                    </div>
                    <div class="flex" style="justify-content: flex-start;text-align: left;width: 94%;margin: auto;padding-top: 10px;">
                        可报工数量：{{ routeQuery.kbgqty }}
                    </div>
                    <!-- 报工数量 -->
                    <div class="flex"
                        style="justify-content: flex-start;text-align: left;width: 94%;margin: auto;padding-top: 10px;">
                        本次报工量：
                        <el-input size="default" type="number" oninput="this.value = this.value.replace(/\\D/g,'')"
                            clearable style="width: 75%;" v-model="Reportingforwork_num" placeholder="本次报工量">
                        </el-input>
                    </div>
                    <div class="flex"
                        style="justify-content: flex-start;text-align: left;width: 94%;margin: auto;padding-top: 10px;">
                        报工人员：
                        <el-select v-model="collaborateid" style="width: 78%;" multiple ref="selectblur"
                            @visible-change="momallocationidVisible" filterable clearable placeholder="请选择">
                            <el-option v-for="item in TeamUserList" :key="item.momEmployeeId" :label="item.name"
                                :value="item.momEmployeeId">
                            </el-option>
                        </el-select>
                    </div>
                    <div style="height: 8vh;"></div>
                    <!-- 底部按钮 -->
                    <el-row justify="space-around" v-if="routeQuery.status==0" class="btn-group">
                        <el-button type="primary" @click="buttom_click(1)" size="large" style="width: 35%;">返回</el-button>
                        <el-button type="primary" @click="buttom_click(2)" size="large" style="width: 35%;">报工</el-button>
                    </el-row>
                </div>
            </div>
        </main>
    </div>
</template>
<script setup lang="ts">
import { onMounted, ref, computed } from "vue";
import { useRouter } from 'vue-router'
import { $get, $post, $put, $del } from "@/utils/request";
import { ElMessage } from 'element-plus';
onMounted(() => {
    if (history.state.params) {
        const params = JSON.parse(history.state.params);
        routeQuery.value = params
        routeQuery.value.kbgqty=Number(routeQuery.value.yclPlNumber)-Number(routeQuery.value.completeQty)
        Reportingforwork_num.value=routeQuery.value.kbgqty
        getNumericalControlDetailData()
    }
    get_teamList()
})
// 表单
let routeQuery:any = ref({})//上一个页面的传参
let Reportingforwork_num = ref('')  //报工数量
let collaborateid:any = ref([]) //报工人员多选
let TeamUserList = ref<listType[]>([]) //人员下拉选择数据
// =========== 2.主体列表 ===========
interface listType {
    [x: string]: any,
}
const selectblur = ref()  //人员下拉框
let idsDataList = ref<listType[]>([])   //上个页面穿过来的数据
  // 获取当前用户ID
  async function getuser() {
        let res = await $get('/api/runtime/sys/v1.0/websession')
        if(res.sessionId){
            TeamUserList.value.forEach((item:any)=>{
                if(res.sessionId==item.momEmployeeId_Code){
                    collaborateid.value=[item.momEmployeeId]
                }
            })
        }
    }
function momallocationidVisible(data:any) {
    if (!data) {
        selectblur.value.blur();
    }
}
// 点击底部按钮
async function buttom_click(e: any) {
    if (e == 1) {
        window.history.go(-1); return
    } else {
        if(Reportingforwork_num.value==''||Reportingforwork_num.value<1){
            ElMessage.error('本次报工数量不能为空也不能小于1'); return
        }
        if(Reportingforwork_num.value>routeQuery.value.yclPlNumber){
            ElMessage.error('本次报工数量不能大于'+routeQuery.value.yclPlNumber); return
        }
        if (collaborateid.value.length == 0) {
            ElMessage.error('请选择报工人员'); return
        }
        let datas = {
            bcQty:Reportingforwork_num.value,  //本次报工数量
            yclPlNumber:routeQuery.value.yclPlNumber, //原材料数量
            userIds: collaborateid.value,   //报工人员数据
            data: idsDataList.value  
        }
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/numericalControlService106/numericalControlReport', datas)
        if (res.status == 200) {
            ElMessage.success('报工成功!');
            setTimeout(() => {
                window.history.go(-1); return
            }, 300);
        } else {
            ElMessage.error(res.info);
        }
    }
}
// 获取数据
async function get_teamList() {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/user/team')
    if (res && res.length > 0) {
        get_userList(res[0].teamId)
    } else {
        ElMessage.error('获取班组失败！');
    }
}
// 获取下发数据
async function getNumericalControlDetailData() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/numericalControlService106/getNumericalControlDetailData', {
        dischargeId: routeQuery.value.dischargeId
    })
    if (res.status == 200) {
        idsDataList.value = res.data || []
    }
}
// 获取用户数据
async function get_userList(id: any) {
    let res = await $put('/api/dgmompt/dgmomgl/v1.0/dgmomglhqybzxzglrylist_frm/extension/query',{})
    if (res.returnValue.result) {
        res.returnValue.result.forEach((item: any) => {
            item.name = item.momEmployeeId.momEmployeeId_Name
            item.momEmployeeId_Code=item.momEmployeeId.momEmployeeId_Code
            item.momEmployeeId = item.momEmployeeId.momEmployeeId

        })
        TeamUserList.value = res.returnValue.result || []
        getuser()
    }
}
</script>

<style scoped>
.custom-drawer .el-drawer__container {
    z-index: 1000;
    /* 设置一个足够高的值 */
}
.center_views>div{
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