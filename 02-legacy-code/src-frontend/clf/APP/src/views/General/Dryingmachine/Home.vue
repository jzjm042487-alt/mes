<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <main class="fx-fill" style="overflow: hidden;">
            <div class="fill-tabs">
                <div class="el-tab-pane fx-col">
                    <el-row :gutter="5" class="serchbox">
                        <el-col :span="24">
                            所属仓库：
                            <el-select style="width: 76%;" v-model="search.momWarehouseId"
                                @change="momWarehouseData_change" clearable placeholder="仓库">
                                <el-option v-for="item in momWarehouseData" :key="item.ID" :label="item.warehouseName"
                                    :value="item.ID">
                                </el-option>
                            </el-select>
                        </el-col>
                        <el-col :span="24" style="padding-top: 5px;">
                            烘机名称：
                            <el-select style="width: 76%;" v-model="search.ID" @change="loadData" clearable
                                placeholder="烘机名称">
                                <el-option v-for="item in warehouseNamelist" :key="item.id"
                                    :label="item.momDryingMachineName" :value="item.id">
                                </el-option>
                            </el-select>
                        </el-col>
                    </el-row>
                    <!-- 卡片列表 -->
                    <ListCard :Data="listData1" :field-conf="fieldConf" :card-class-name="cardClass"
                        @load-data="setCardData" @click-card="cardClick" :column=2>
                        <template #default="{ row }">
                            <div
                                style="padding:0 20px 10px 20px;font-size: 14px;display: flex;justify-content: space-between;">
                                <div style="display: flex;">
                                    <span style="margin-right: 10px;"> 烘机状态:</span>
                                    <span v-if="row.momdryingmachinestatus == 0">空闲中</span>
                                    <el-tag v-if="row.momdryingmachinestatus == 1" type="danger"
                                        effect="dark">烘焙中</el-tag>
                                    <el-tag v-if="row.momdryingmachinestatus == 2" type="success"
                                        effect="dark">保温中</el-tag>
                                    <span v-if="row.momdryingmachinestatus == 3">维修中</span>
                                    <span v-if="row.momdryingmachinestatus == 4">暂停中</span>
                                    <el-tag v-if="row.momdryingmachinestatus == 5" type="warning"
                                        effect="dark">装炉中</el-tag>
                                </div>
                                <div style="display: flex;">
                                    <button class="btn bgcolor" style="margin-right: 10px;"
                                        @click.stop="baking_change(row, 1)"
                                        v-if="row.momdryingmachinestatus == 0 || row.momdryingmachinestatus == 5">开始烘焙</button>
                                    <button class="btn bgcolor" @click.stop="baking_change(row, 2)"
                                        v-if="row.momdryingmachinestatus == 1">完成烘焙</button>
                                </div>
                            </div>
                        </template>
                    </ListCard>
                </div>
            </div>
            <el-dialog v-model="dialogVisible" :title="dialogVisibletitle" top="10vh" :close-on-click-modal="false"
                width="90%" :before-close="handleClose">
                <div style="width: 100%;margin-bottom: 15px;text-align: left;">
                    完成烘焙时间：
                    <div><el-date-picker style="width: 100%;" v-model="updatedata.endTime" format="YYYY-MM-DD HH:mm"
                            date-format="MMM DD, YYYY" time-format="HH:mm" type="datetime" placeholder="请选择" /></div>
                </div>
                <div style="width: 100%;margin-bottom: 15px;text-align: left;">
                    实际最低温度：
                    <div><el-input type="number" size="default" style="width: 100%;" v-model="updatedata.actualMinTemp"
                            placeholder="数量"></el-input></div>
                </div>
                <div style="width: 100%;margin-bottom: 15px;text-align: left;">
                    实际最高温度：
                    <div><el-input type="number" size="default" style="width: 100%;" v-model="updatedata.actualMaxTemp"
                            placeholder="数量"></el-input></div>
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
import { ElMessageBox, ElMessage } from 'element-plus'
import utils from "@/utils/utils";
import { $post, $get, $put } from '@/utils/request'
const router = useRouter();
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}

/* 2.变量声明 */
let currentPage = ref(1)//当前页码
let loading = ref(false);
let dialogVisible = ref(false)
let dialogVisibletitle = ref('')
let search = reactive({
    ID: '',
    momWarehouseId: '',  //仓库ID
})
let changedata:any = reactive({})
let updatedata:any = reactive({
    endTime: '',   //完成时间
    reachTempTime: '',  //达到温度时间
    actualMinTemp: '',
    actualMaxTemp: ''
})
let listData1 = ref<listType[]>([]); // 卡片列表
let kcmxIds = ref<listType[]>([]); // 子表数据
let momWarehouseData = ref<listType[]>([]);   //仓库下拉数据
let warehouseNamelist = ref<listType[]>([]);   //烘机名称下拉数据
let fieldConf = [{
    label: '仓库:',
    prop: 'momwarehousename',
},
{
    label: '烘机名称:',
    prop: 'momdryingmachinename',
},
{
    label: '烘机类型:',
    prop: 'momdryingmachinetype',
    format: (val: string) => {
        if (val == '0') {
            return '常规'
        } else if (val == '1') {
            return '核电'
        }
    }
    // format: (val: string) => val.substring(0, 16)
}, {
    label: '关联库区:',
    prop: 'momreservoirareaname',
    format: (val: string) => val ? val : '-'
}, {
    label: '烘焙开始时间:',
    prop: 'mombakingstarttime',
    span: 2,
    format: (val: string) => val ? val.substring(0, 16) : '-'
},
{
    label: '预计结束时间:',
    span: 2,
    prop: 'yjstandardbakingtime',
    format: (val: string) => val ? val.substring(0, 16) : '-'
},
{
    label: '烘焙结束时间:',
    span: 2,
    prop: 'mombakingendtime',
    format: (val: string) => val ? val.substring(0, 16) : '-'
}, {
    label: '保温开始时间:',
    span: 2,
    prop: 'mombakingendtime',
    format: (val: string) => val ? val.substring(0, 16) : '-'
}, {
    label: '最大保温时间:',
    span: 2,
    prop: 'yjmomBakingEndTime',
    format: (val: string) => val ? val.substring(0, 16) : '-'
},
{
    label: '最大装炉量:',
    prop: '',
}, {
    label: '实际装炉量:',
    prop: 'momactualfurnacesnum',
},
  
]
/* 3.事件函数 */
// 仓库选择事件
function momWarehouseData_change(e: any) {
    if (e) {
        get_momDryingMachineName();
    } else {
        search.ID = ''
        // momWarehouseData.value = []
    }
    loadData()
}
// 获取烘机名称数据
async function get_momDryingMachineName() {
    let warehouseName = ''
    if (search.momWarehouseId) {
        momWarehouseData.value.forEach((item: any) => {
            if (search.momWarehouseId == item.ID) {
                warehouseName = item.warehouseName
            }
        })
    }
    let data: any = {
        datalist: [{ 'name': 'MomWarehouseId.MomWarehouseId_MomWarehouseName', value: warehouseName, Compare: 6 }],
        IsUsePagination: false,
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/dgmomglsymhjgl_frm/extension/filter', utils.axiosdata(data))
    warehouseNamelist.value = res.returnValue.result
}
// 格式化日期
function datachange(e: any, f: any) {

    if (e) {
        var dt = new Date(e);
    } else {
        var dt = new Date();
    }
    let year = dt.getFullYear();
    let month = (dt.getMonth() + 1).toString().padStart(2, '0');
    let date = dt.getDate().toString().padStart(2, '0');
    if (f) {
        dt.setMinutes(dt.getMinutes() + Number(f))
    }
    let hour = dt.getHours().toString().padStart(2, '0');
    let minute = dt.getMinutes().toString().padStart(2, '0');
    let second = dt.getSeconds().toString().padStart(2, '0');
    return `${year}-${month}-${date} ${hour}:${minute}:${second}`;
}
// 弹窗确定按钮
async function submit_change() {
    if (updatedata.actualMinTemp == '') {
        ElMessage({ message: '请输入最低温度', type: 'error', }); return
    }
    if (updatedata.actualMinTemp < 1) {
        ElMessage({ message: '最低温度不能小于1', type: 'error', }); return
    }
    if (updatedata.actualMaxTemp == '') {
        ElMessage({ message: '请输入最高温度', type: 'error', }); return
    }
    if (updatedata.actualMaxTemp <= updatedata.actualMinTemp) {
        ElMessage({ message: '最高温度必须大于最低温度', type: 'error', }); return
    }
    if (!updatedata.endTime) {
        updatedata.endTime = new Date()
        // console.log(changedata.value.mombakingstarttime.getTime())
        // if(updatedata.endTime.getTime()>changedata.value.mombakingstarttime.getTime()){
        //     ElMessage({ message: '焙完成时间不能打印开始时间', type: 'error',});return
        // }
    }
    if (updatedata.endTime && updatedata.reachTempTime) {
        if (updatedata.reachTempTime.getTime() > updatedata.endTime.getTime()) {
            ElMessage({ message: '达到温度时间不能晚于完成烘焙时间!', type: 'error', }); return
        }
    }
    let kcmxldslist: Array<{}> = []
    kcmxIds.value.forEach((item: any) => {
        kcmxldslist.push(item.id)
    })
    let data = updatedata
    data.endTime = datachange(data.endTime,'')
    if (data.reachTempTime) {
        data.reachTempTime = datachange(data.reachTempTime,'')
    }
    data.mainId = changedata.id
    data.kcmxIds = kcmxldslist
    let res = await $put('/api/dgmompt/dgmomgl/v1.0/endbakintime_frm/service/endbakingtime', data)
    if (res) {
        ElMessage({ message: '烘焙完成', type: 'success', });
        handleClose()
        setTimeout(() => {
            loadData()
        }, 500);
    }

}
// 关闭弹窗
function handleClose() {
    dialogVisible.value = false
    updatedata.endTime = ''
    updatedata.reachTempTime = ''
    updatedata.actualMinTemp = ''
    updatedata.actualMaxTemp = ''
}
// 执行开始烘焙方法
async function Bakingxecution(row: any) {
    let res = await $put('/api/dgmompt/dgmomgl/v1.0/dgmomglsymhjgl_frm/service/startcompletebakingtime', {
        hjids: [row.id],
        flag: 0,
    })
    if (res) {
        ElMessage({ message: '开始成功', type: 'success', });
        setTimeout(() => {
            loadData()
        }, 500);
    }
}
// 1.开始烘焙  2.完成烘焙
function baking_change(row: any, type: any) {
    dialogVisibletitle.value = type == 1 ? '开始烘焙' : '完成烘焙'
    if (type == 1) {
        getdetail(row)
    } else {
        updatedata.actualMinTemp = 120
        getdetail(row)
        changedata = row
        dialogVisible.value = true
    }

}

// 查询、加载子表数据
async function getdetail(e: any) {
    let data = {
        "entityFilter": {
            "FilterConditions": [
                { "filterField": "MomWarehouseId.MomWarehouseId", "value": e.ckid, "lbracket": "", "rbracket": "", "relation": "1", "compare": 0, "expresstype": 0 },
                { "filterField": "MomReservoirAreaId.MomReservoirAreaId", "value": e.kqid, "lbracket": "", "rbracket": "", "relation": 0, "compare": 0, "expresstype": 0 }],
            "SortConditions": [],
            "IsUsePagination": true,
            "Pagination": { "PageIndex": 1, "PageSize": 20, "PageCount": 0, "TotalCount": 0 }
        },
        "requestInfo": {
            "dataChange": [],
            "variableChange": {
                "ChangeType": "Modify",
                "ChangeInfo": { "momReservoirAreaId": e.kqid }
            }
        }
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/dgmomglsymkcmx_frm/extension/filter', data)
    // console.log('获取子表列表数据', res)
    if (res.returnValue.result.length > 0) {
        kcmxIds.value = res.returnValue.result
        if (dialogVisibletitle.value == '开始烘焙') {
            Bakingxecution(e)
        }

    } else {
        kcmxIds.value = []
        if (dialogVisibletitle.value == '开始烘焙') {
            ElMessage({ message: '没有烘机明细，不能开始！', type: 'error', });
        }

    }

}
// 获取仓库数据
async function get_momWarehouseData() {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/dryingMachineManagement/dryingMachineManagementService/getDefaultWarehouse')
    if (res.status == 200) {
        momWarehouseData.value = res.data
        if (res.data.length > 0 && !search.momWarehouseId) {
            search.momWarehouseId = res.data[0].ID
        }
    } else {
        momWarehouseData.value = []
    }
    loadData();   //获取列表
    if (momWarehouseData.value.length > 0) {
        get_momDryingMachineName()
    }
}
// 查询、加载
async function loadData() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/dryingMachineManagement/dryingMachineManagementService/getMainList', {
        ckid: search.momWarehouseId,
        id: search.ID
    })
    if (res.status == 200) {
        res.data.forEach((item: any) => {
            if (item.momdryingmachinestatus == 0 || item.momdryingmachinestatus == 5) {
                item.mombakingstarttime = ''
                item.mombakingendtime = ''
                item.momMaxBWTime = ''
                item.standardbakingtime = ''
            }
            if (item.standardbakingtime) {
                item.yitime = new Date(item.mombakingstarttime).getTime() + (Number(item.standardbakingtime) * 60 * 1000);
                var newDate = new Date(item.yitime);
                item.yjstandardbakingtime = datachange(newDate,'')

            }
            if (item.momMaxBWTime && item.mombakingendtime) {
                item.time = new Date(item.mombakingendtime).getTime() + (Number(item.momMaxBWTime) * 60 * 1000);
                var newDate2 = new Date(item.time);
                item.yjmomBakingEndTime = datachange(newDate2,'')
            }
        })
        listData1.value = res.data
    } else {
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
// 点击卡片
function cardClick(obj: object, index: any) {
    window.sessionStorage.setItem('momWarehouseId', search.momWarehouseId)
    window.sessionStorage.setItem('params', JSON.stringify(obj))
    router.push({
        name: 'Dryingmachinedetail', state: { params: JSON.stringify(obj) }
    })

}
/* 5.默认执行函数 */
onMounted(() => {
    document.title = '烘机管理'
    let [momWarehouseId] = [sessionStorage.getItem('momWarehouseId')]
    if (momWarehouseId) {
        search.momWarehouseId = momWarehouseId
    }
    sessionStorage.removeItem('momWarehouseId')
    get_momWarehouseData()   //获取仓库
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