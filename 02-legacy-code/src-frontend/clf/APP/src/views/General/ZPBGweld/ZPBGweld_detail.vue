<template>
    <div class="fx-col" style="height: 100%;background-color: #fff;overflow:auto">
        <main class="parent">
            <!-- 任务详情 -->
            <el-descriptions :column="2" class="minbox">
                <el-descriptions-item min-width="130px" label="任务详情"></el-descriptions-item>
                <el-descriptions-item min-width="130px">
                    <div class="fx" style=" justify-content: flex-end;">
                        <el-button type="primary" size="small" :disabled="queryDataList.length==0" @click="bgjlchange(3)">临改查看</el-button>
                        <el-button style="margin-left: 10px;" size="small" type="primary" @click="bgjlchange(1)">报工记录</el-button>
                        <el-button style="margin-left: 10px;" size="small" type="primary" @click="bgjlchange(2)">SOP查看</el-button>
                    </div>
                </el-descriptions-item>
                <el-descriptions-item min-width="130px" label="工号:">{{ clickdata.jobNumber }}</el-descriptions-item>
                <el-descriptions-item label="部件号:">{{ clickdata.partsDrawingNumber || '-' }}</el-descriptions-item>
                <el-descriptions-item label="零件名:">{{ clickdata.componentOrderId_partsDrawingName || '-'
                }}</el-descriptions-item>
                <el-descriptions-item label="零件号:">{{ clickdata.componentDrawingNumber || '-' }}</el-descriptions-item>
                <el-descriptions-item label="派工量:">{{ clickdata.nums }}
                </el-descriptions-item>
                <el-descriptions-item label="完成量:">{{ clickdata.reportNum }}
                </el-descriptions-item>
            </el-descriptions>
            <div style="border-bottom:1px solid #e5e2e2;width:100%"></div>
            <!-- 工序选择 -->
            <div class="titles">工序选择</div>
            <el-descriptions :column="2" class="minbox">
                <el-descriptions-item label="管屏选择：">
                    <el-select style="width:50%" @change="changetubePanels" v-model="tubePanels" placeholder="管屏选择">
                        <el-option v-for="item in tubePanelslist" :key="item.id" :label="item.batchNo" :value="item.id">
                        </el-option>
                    </el-select>
                    <button style="margin-left: 10px;" v-if="selectionChangeids.length==0" class="btn" >批量报工</button>
                    <button style="margin-left: 10px;" v-else class="btn bgcolor" @click="Batchnumber = true">批量报工</button>
                </el-descriptions-item>
            </el-descriptions>
            <div  v-if="checkedassemblyBatchNoList.length > 0"
                style="width: 96%;margin: auto;padding-bottom: 0;text-align: left;">
                <div><span v-for="(item, index) in checkedassemblyBatchNoList" :key="index">{{ item }}<span
                            v-if="index != checkedassemblyBatchNoList.length - 1">，</span></span></div>
            </div>
            <!-- 选择批次号 -->
            <el-drawer v-model="Batchnumber" direction="btt" size="80vh" :close-on-click-modal="true"
                title="I am the title" :with-header="false">
                <div class="drawer_header_view">
                    <div @click="Batchnumber = false">取消</div>
                    <div @click="Batchnumber = false">确定</div>
                </div>
                <div style="padding-top: 32px;text-align: left">
                    <el-checkbox v-model="checkAll" v-if="tubePanelslist.length > 0" :indeterminate="isIndeterminate"
                        @change="handleCheckAllChange"> 全选
                    </el-checkbox>
                    <el-checkbox-group v-model="checkedassemblyBatchNoList" @change="handleCheckedCitiesChange">
                        <el-checkbox v-for="item in tubePanelslist" :key="item.id" :label="item.batchNo"
                            :value="item.batchNo">
                            {{ item.batchNo }}
                        </el-checkbox>
                    </el-checkbox-group>
                    <div v-if="tubePanelslist.length == 0" style="padding: 100px 0;text-align: center;">
                        暂无数据
                    </div>
                </div>
            </el-drawer>
            <VTable :tableData="assemblyprocesspagetable" :hand="false" isType="selection" @row-click="row_clickChange"
                @selectionChange="selectionChange" :columns="ass_columns" :ispagination="ispagination">
                <template #hasFinishReport="{ row }">
                    {{ row.hasFinishReport == 1 ? '是' : '否' }}
                </template>
            </VTable>
            <div style="border-bottom:1px solid #e5e2e2;width:100%"></div>
            <!-- 物料消耗 -->
            <div class="titles">物料消耗</div>
            <VTable :tableData="tableDataSLQK" :columns="columns" :ispagination="ispagination"
                @row-click="row_clickChange2">
                <template #action="scope">
                    <button class="btn bgcolor" v-if="scope.row.hasMatch == 1"
                        @click="Returning_inventory(scope)">退库</button>
                    <button v-else :disabled="scope.row.hasMatch == 0">退库</button>
                </template>
            </VTable>
            <div style="border-bottom:1px solid #e5e2e2;width:100%"></div>
            <!-- 扫码上料 -->
            <el-descriptions :column="1" class="minbox">
                <el-descriptions-item label="扫码上料"></el-descriptions-item>
                <el-descriptions-item label="管圈条码:">
                    <el-input size="default" clearable v-model="ScanCode.momTubeCoilTopCode"
                        @keyup.enter="ScanCode_change(2)" placeholder="管圈条码" style="margin-right: 5px;width:60%">
                    </el-input>
                    <button class="btn  bgcolor" @click="addscanQRCode">扫码</button>
                </el-descriptions-item>

            </el-descriptions>
            <div style="border-bottom:1px solid #e5e2e2;width:100%"></div>
            <!-- 上料情况 -->
            <el-descriptions :column="1" class="minbox" style="padding-bottom:0">
                <el-descriptions-item label="上料情况"></el-descriptions-item>
            </el-descriptions>
            <!-- @click="drawer=true" -->
            <div class="fx" style="width:95%;margin:auto;align-items: center">
                <div>小组选择：</div>
                <el-select style="width: 76%;" v-model="groupid" @change="groupchange" placeholder="小组选择">
                    <el-option v-for="item in groupdata" :key="item.teamId" :label="item.teamName" :value="item.teamId">
                    </el-option>
                </el-select>
            </div>
            <VTable :tableData="userdata" :columns="tableDataRYPP_columns" :ispagination="ispagination">
                <template v-slot:action="scope">
                    <button class="btn bgcolor" @click.stop="deletechange(scope)">删除</button>
                </template>
            </VTable>
            <!-- 底部按钮 -->
            <div class="button_bottom">
                <button class="btn  bgcolor" @click="work_change(2)">取 消</button>
                <button class="btn  bgcolor" @click="work_change(1)">报 工</button>
            </div>
            <div style="height:120px"></div>
            <!-- 选择人员 -->
            <el-drawer v-model="drawer" direction="btt" size="65vh" :close-on-click-modal="true" :with-header="false">
                <div class="drawer_header_view">
                    <div @click="drawer = false">取消</div>
                    <div @click="user_save">确定</div>
                </div>
                <div style="padding-top: 40px;">
                    <div class="userlist_center" v-for="(item, index) in userList" :key="index"
                        @click="name_click(index)">
                        <div :class="item.show == true ? 'userlist_name' : ''"><el-icon v-if="item.show == true"
                                color="#1989fa" size="18">
                                <Check />
                            </el-icon> {{ item.momUserName }}</div>
                    </div>
                </div>
            </el-drawer>
            <!-- 报工记录 -->
            <el-drawer v-model="popup" direction="btt" size="80vh" :close-on-click-modal="true" :with-header="false">
                <div class="drawer_header_view">
                    <div></div>
                    <div>报工记录</div>
                    <div></div>
                </div>
                <div style="padding-top:30px">
                    <ListCard :Data="Partselection_data" :field-conf="fieldConf" :column=2>
                    </ListCard>
                </div>
            </el-drawer>
               <!-- 临改数据 -->
            <el-drawer v-model="lastminutepopup" direction="btt" size="80vh" :close-on-click-modal="true" :with-header="false">
                <div class="drawer_header_view">
                    <div></div>
                    <div>临改查看</div>
                    <div></div>
                </div>
                <div style="padding-top:30px">
                    <ListCard :Data="queryDataList" :field-conf="lastminuteConf" :column=2>
                    </ListCard>
                </div>
            </el-drawer>
          
            <!-- sop列表 -->
            <el-drawer v-model="soppopup" direction="btt" size="80vh" :close-on-click-modal="true" :with-header="false">
                <div class="drawer_header_view">
                    <div></div>
                    <div>SOP列表</div>
                    <div></div>
                </div>
                <div style="padding-top:30px">
                    <VTable :tableData="sopList" height="72vh" style="padding: 0;" :ispagination="false"
                        :columns="sopcolumns">
                        <template #action="scope">
                            <button class="btn  bgcolor" @click="sop_click(scope.row)">预览</button>

                        </template>
                    </VTable>
                </div>
            </el-drawer>
        </main>
    </div>
</template>
<script setup lang="ts">
import { useRouter } from "vue-router";
import { onMounted, ref, } from "vue";
import { $post, $get } from '@/utils/request'
import qrcodeScanner from "@/components/QrcodeReader.vue";
import VTable from '@/components/table/index.vue'
import { scanQRCode } from "@/utils/tool";
import { ElMessage, ElMessageBox } from 'element-plus'
let clickdata: any = ref({});
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
// 扫码
let QRCODE = ref();
let qrTypeShow = ref(false);
let teamClassesId = ref('')  //班组ID
let groupid = ref('')    //小组id
let groupdata = ref<listType[]>([]);//小组下拉选择数据
let listData = ref<listType[]>([]);//卡片

const handleCheckAllChange = (val: boolean) => {
    let arrlist:any = []
    tubePanelslist.value.forEach((item) => {
        arrlist.push(item.batchNo)
    });
    checkedassemblyBatchNoList.value = val ? arrlist : []
    isIndeterminate.value = false
}
const handleCheckedCitiesChange = (value: string[]) => {
    const checkedCount = value.length
    checkAll.value = checkedCount === tubePanelslist.length
    isIndeterminate.value = checkedCount > 0 && checkedCount < tubePanelslist.value.length
}
let isIndeterminate = ref(true)
let checkAll = ref(false)
let checkedassemblyBatchNoList = ref<listType[]>([]);//批量报工选择的数据
let Batchnumber = ref(false)  //批量选择弹窗

// 扫码请求接口后返回的数据
let ScanCode: any = ref({
    momTubeCoilTopCode: '', //扫码的参数
    componentGid: '',     //物料ID
    scancode: '',        //扫码返回的参数
    id: '', //线边库ID
    assemblyComponentId: ''   //物料消耗ID
})
// 人员数据
let assemblyProcessId = ref('')   //当前选中的工序ID
let tubePanelslistform = ref({
    dispatchOrderId: '',
    id: ''
})  //当前选择的管屏数据
let queryDataList=ref<listType[]>([]); //临改数据
let lastminutepopup=ref(false); //临改查看弹窗
let selectionChangeids = ref<listType[]>([]);   //大工序选中的数据
let Material_consumptionform:any = ref({})  //物料消耗单选的数据
let tableDataSLQK = ref<listType[]>([]);   //物料消耗列表
let userList = ref<listType[]>([]);   //人员选择列表
let tubePanelslist = ref<listType[]>([]);   //管屏下拉数据
let assemblyprocesspagetable = ref<listType[]>([]);   //工序数据列表
let tubePanels = ref('')     //管屏选择完成后的数据
let userdata = ref<listType[]>([]);   //人员已选数据
let Partselection_data = ref<listType[]>([]);   //报工记录数据
let drawer = ref(false)         //人员选择弹窗 
let popup = ref(false)          //报工记录弹窗
let ispagination = ref(false)   //列表是否开启分页
// sop列表弹窗
let soppopup = ref(false)
let sopList = ref<listType[]>([]);
let sopcolumns = [{
    label: 'SOP名称',
    align: 'center',
    prop: 'sopName',
}, {
    label: '文件名称',
    align: 'center',
    prop: 'fileName',
}, {
    label: '操作',
    align: 'center',
    width: '85px',
    slot: 'action'
}];
// 显示平均分人员列表
let tableDataRYPP_columns = [
    {
        label: '姓名',
        align: 'center',
        prop: 'label',
    }, {
        label: '完成数',
        align: 'center',
        prop: 'reportNum',
    }, {
        label: '操作',
        align: 'center',
        width: '85px',
        slot: 'action'
    }
]
// 工序数据表头
let ass_columns = [
    {
        label: '大工序',
        align: 'center',
        prop: 'processGroupName',
    }, {
        label: '是否报工',
        align: 'center',
        slot: 'hasFinishReport',
        width: '90'
    }
]
// 物料消耗表头
let columns = [
    {
        label: '零件图号',
        align: 'center',
        prop: 'componentDrawingNo',
    },
    {
        label: '管圈条码',
        align: 'center',
        prop: 'xbkQrCode'
    }, {
        label: '操作',
        align: 'center',
        slot: 'action',
        width: '75'
    }
]
// 报工记录卡片字段
let fieldConf = [{
    label: '批次号:',
    prop: 'batchNo',
}, {
    label: '数量:',
    prop: 'reportQty',
}, {
    label: '报工时间:',
    prop: 'reportDate',
    span: 2,
}, {
    label: '报工人员:',
    prop: 'detail',
    span: 2,
}]
// 临改查看卡片字段
let lastminuteConf=[{
    label: '临改号:',
    prop: 'tempmodno',
    span: 2,
}, {
    label: '内容:',
    prop: 'affectedprocess',
    span: 2,
}, {
    label: '创建时间:',
    prop: 'momcreateedit_createdon',
    span: 2,
}, {
    label: '创建人:',
    prop: 'momcreateedit_createdby',
    span: 2,
}]
const router = useRouter();

onMounted(() => {
    //获取上一页传过来的值
    if (history.state.params) {
        const params = JSON.parse(history.state.params);
        clickdata.value = params
    }
    listData.value = []  //扫码完成返回的数据
    get_groupdata()   //获取小组分组数据
    getGPlist();   //获取下拉管屏数据
    get_queryDataList(); //获取临改数据 
    document.title = '装配报工-焊接执行'
})
// 获取临改数据
async function get_queryDataList() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/partChangeInfo/queryDataList', {
        "startpage":1,
        "limitlength":100,
        "momjobnumber":clickdata.value.jobNumber,
        "mompartdrawingno":clickdata.value.partsDrawingNumber
    },false)
    if(res.status==200){
        queryDataList.value=res.data||[]
    }
}
// 大工序多选中的数据
function selectionChange(e: any) {
    selectionChangeids.value = e
}
//小组选择事件
function groupchange(id: any) {
    get_personneldata(id)
    groupdata.value.forEach((item: any) => {
        if (id == item.teamId) {
            teamClassesId.value = item.teamClassesId
        }
    })
}
// sop预览
function sop_click(row: any) {
    router.push({ name: 'pdf', state: { params: JSON.stringify(row) } })
}
// 获取sop列表
async function get_sopList() {
    let data = {
        datalist: [{ Compare: 0, name: "standardProcessId_MomProcessCode", value: 'S211011300' }],
        IsUsePagination: false
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/sopinfopage_frm/extension/filter', axiosdata(data))
    sopList.value = res.returnValue.result

}
// 报工记录按钮
function bgjlchange(e: any) {
    if (e == 1) {
        get_reportRecord();
    } else if(e==2){
        soppopup.value = true
        setTimeout(() => {
            get_sopList()
        }, 100);
    }else{
        lastminutepopup.value=true
    }
}
// 删除列表
function deletechange(item: any) {
    if (userdata.value.length == 1) {
        ElMessage({ message: "至少保留一条数据", type: 'error' }); return
    }
    userdata.value.splice(item.index, 1)
    let nums = average(100, userdata.value.length)
    if (!nums) {
        return '选择人员过多分不过来'
    }
    userdata.value.forEach((item: any, index: any) => {
        item.reportNum = nums[index] / 100
    })

}
//计算平均分方法 100  人员数组的长度
function average(total: any, pageid: any) {
    if (pageid > total) {
        return false;
    }
    let parr = new Array();
    if (Math.floor(total / pageid) === total / pageid) { //整除
        for (let i = 0; i < pageid; i++) {
            parr.push(total / pageid);
        }
    } else { //非整除
        let y = 0;
        for (let i = 0; i < pageid; i++) {
            let psize = Math.floor(total / pageid);
            y += psize;
            parr.push(psize);
        }
        if (y < total) {
            let last = total - y;
            for (let i = 0; i < last; i++) {
                parr[i]++;
            }
        }
    }

    return parr;
}
// 扫码 确认 
async function ScanCode_change(e: any) {
    if (get_judge() == true) {
        if (e == 1) {
            qrTypeShow.value = true
        } else {
            if (tableDataSLQK.value.length == 0) {
                ElMessage({ message: "物料消耗暂无数据，无法进行操作！", type: 'error' }); return
            }
            if (!ScanCode.value.momTubeCoilTopCode) {
                ElMessage({ message: "请先输入或者扫描管圈条码", type: 'error' }); return
            }
            get_Data_template_detail(ScanCode.value.momTubeCoilTopCode);
        }
    }
}
async function queren(componentGid: any) {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/lineEdgeLibrary/confirmed', {
        xbkIds: ScanCode.value.id,
        qrCode: ScanCode.value.scancode,
        assemblyComponentId: ScanCode.value.assemblyProcessId,
        componentGid: ScanCode.value.componentGid,
    })
    if (!res) {
        ElMessage({ message: "确认成功", type: 'success' });
        ScanCode.value.momTubeCoilTopCode = ''
        get_tableDataSLQK()
    }
}
// 公用判断方法
function get_judge() {
    let show = true
    if (!tubePanels.value) {
        show = false
        ElMessage({ message: "请先选择管屏", type: 'error' }); return
    }
    return show
}
function row_clickChange2() { }
// 工序单选事件
function row_clickChange(e: any) {
    tubePanelslistform.value.dispatchOrderId = e.dispatchOrderId
    tubePanelslistform.value.id = e.id
    assemblyProcessId.value = e.id
    Material_consumption(e)
}
// 退库
async function Returning_inventory(scope: any) {
    await ElMessageBox.confirm('确定要退库吗？', '温馨提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
    }).then(() => {
        let res = $post('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/lineEdgeLibrary/withdraw', {
            xbkIds: scope.row.xbkIds,
            qrCode: scope.row.xbkQrCode,
            assemblyComponentId: scope.row.id,
            componentGid: scope.row.componentGid
        })
        ElMessage({ message: "退库成功！", type: 'success' });
        setTimeout(() => {
            Material_consumption(scope.row)
        }, 1000);
    }).catch(() => {

    })
}
// 获取选中的ids
async function Material_consumption(e: any) {
    Material_consumptionform.value = e
    // if (e.hasFinishReport == 1) {
    //     ElMessage({message:"当前选中数据已报工",type: 'error'});return
    // }
    let data = {
        datalist: [{ Compare: 0, name: "assemblyProcessId", value: assemblyProcessId.value }],
        IsUsePagination: false
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/assemblycomponentpage_frm/extension/filter', axiosdata(data))
    ScanCode.value.momTubeCoilTopCode = ''
    if (res.returnValue.result.length > 0) {
        tableDataSLQK.value = res.returnValue.result
    } else {
        tableDataSLQK.value = []
    }
}
async function get_tableDataSLQK() {
    let data = {
        datalist: [{ Compare: 0, name: "assemblyProcessId", value: assemblyProcessId.value }],
        IsUsePagination: false
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/assemblycomponentpage_frm/extension/filter', axiosdata(data))
    if (res.returnValue.result.length > 0) {
        tableDataSLQK.value = res.returnValue.result
    } else {
        tableDataSLQK.value = []
    }
}
// 下拉选择管屏事件
async function changetubePanels() {
    tableDataSLQK.value = []
    let data = {
        datalist: [{ Compare: 6, name: "assemblyBatchNoId", value: tubePanels.value }],
        IsUsePagination: false
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/assemblyprocesspage_frm/extension/filter', axiosdata(data))
    if (res.returnValue.result.length > 0) {
        let datalist:any = []
        var word = "焊";
        res.returnValue.result.forEach(item => {
            if (item.processGroupName.includes(word) && item.hasFinishReport != 1) {
                datalist.push(item)
            }
        })
        assemblyprocesspagetable.value = datalist
    } else {
        assemblyprocesspagetable.value = []
    }
}
// 获取管屏下拉数据
async function getGPlist() {
    let datas = {
        datalist: [
            { Compare: 6, name: "assemblyPlanId", value: clickdata.value.id },
            { Compare: 6, name: "hasFinishReport", value: '0' },
            { Compare: 6, name: "weldingFinish", value: '0' },
        ],
        IsUsePagination: false,
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/assemblybatchnopage_frm/extension/filter', axiosdata(datas))
    ScanCode.value.momTubeCoilTopCode = ''
    if (res.returnValue.result.length > 0) {
        res.returnValue.result.forEach((item: any) => {
            item.batchNos = item.batchNo.split('#')
            item.batchNo1 = item.batchNos[0]
        })
        res.returnValue.result.sort((a: any, b: any) => {
            return a.batchNo1 - b.batchNo1
        })
        tubePanelslist.value = res.returnValue.result
    } else {
        tubePanelslist.value = []
    }

}

// 打开平台扫描功能
function addscanQRCode() {
  scanQRCode().subscribe(decodedCode);
}
// 扫码成功回调
function decodedCode(decodedText: any, decodedResult: any) {
    // document.getElementById('myFileInput').value = ''; // 清空已选的文件

    get_Data_template_detail(decodedText)
}

const uniqueById = (arr) => {
  return [...new Map(arr.map(item => [item.id, item])).values()];
};
// 报工 取消按钮事件
async function work_change(e: any) {
    if (e == 1) {
        if (!tubePanels.value) {
            ElMessage({ message: '请选择管屏', type: 'error' }); return
        }
        if (selectionChangeids.value.length == 0) {
            ElMessage({ message: '请选择需要报工的大工序', type: 'error' }); return
        }
        if (get_judge() == true) {
            if (Material_consumptionform.value.hasFinishReport == 1) {
                ElMessage({ message: "当前选择的大工序已报工，请重新选择管屏", type: 'error' }); return
            }
            // if(tableDataSLQK.value.length==0){
            //      ElMessage({message:"物料消耗暂无数据，无法进行操作！",type: 'error'});return
            // }
            if (!groupid.value) {
                ElMessage({ message: '请选择小组', type: 'error' }); return
            }
            if (userdata.value.length == 0) {
                ElMessage({ message: '当前小组暂无人员', type: 'error' }); return
            }
            let reportWorkers:any=[]
             let assemblyComponent:any=[]
            // [reportWorkers, assemblyComponent] = [[], []];
            // 处理物料消耗数据
            tableDataSLQK.value.forEach((item: any) => {
                assemblyComponent.push({
                    id: item.id,
                    hasMatch: item.hasMatch,
                    consumptionQty: item.consumptionQty,
                    xbkQrCode: item.xbkQrCode,
                    xbkIds: item.xbkIds
                })
            })
            let assemblyProcess:any = []
            // 处理管屏批量报工
            selectionChangeids.value.forEach((item, index) => {
                assemblyProcess.push({
                    id: item.id,   //装配计划工序ID
                    dispatchOrderId: item.dispatchOrderId, //派工单ID
                    assemblyComponent: assemblyComponent
                })
            })
            // 处理报工人员数据
            userdata.value.forEach((item: any) => {
                if (item.reportNum > 0) {
                    reportWorkers.push({
                        teamId: teamClassesId.value,
                        reportWorkerId: item.reportWorkerId,
                        reportNum: item.reportNum
                    })
                }
            });
            let assemblyBatchNo:any = []
            //批量报工选择的管屏
            // console.log(tubePanelslist.value,checkedassemblyBatchNoList.value)
            checkedassemblyBatchNoList.value.forEach((item:any)=>{
                tubePanelslist.value.forEach((items:any)=>{
                    if(item==items.batchNo){
                         assemblyBatchNo.push({
                            id: items.id,   //选择的管屏ID
                            assemblyProcess: []
                        })
                    }
                })
            })
            assemblyBatchNo=assemblyBatchNo.concat([{
                    id: tubePanels.value,   //选择的管屏ID
                    assemblyProcess: assemblyProcess
                }])
            let datas = {
                batchReport:checkedassemblyBatchNoList.value.length>0?true:false, //是否批量报工
                id: clickdata.value.id,  //装配计划ID
                assemblyBatchNo: uniqueById(assemblyBatchNo),   //管屏集合
                reportWorkers: reportWorkers  //报工人员
            }
            let res = await $post(`/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/report`, datas)
            changetubePanels()

            clickdata.value.reportNum = clickdata.value.reportNum + 1
            ElMessage({ message: '报工成功', type: 'success' });
            tubePanels.value = ''
            checkedassemblyBatchNoList.value=[]
            assemblyprocesspagetable.value = []
            tableDataSLQK.value = []
            getGPlist()
        }
    } else {
        tubePanels.value = ''
        assemblyprocesspagetable.value = []
        tableDataSLQK.value = []
         checkedassemblyBatchNoList.value=[]
    }
}
// 选择用户
function name_click(e: any) {
    userList.value.forEach((item: any, index: any) => {
        if (e == index) {
            item.show = !item.show
        }
    })
    user_save(1)
}
// 选择完成人员后确定按钮
function user_save(e: any) {
    let userids: Array<{}> = []
    userList.value.forEach((item: any) => {
        if (item.show == true) {
            userids.push({
                'reportWorkerId': item.momEmployeeID.momEmployeeID,
                'teamId': item.id,
                'label': item.momUserName
            })
        }
    })
    let nums = average(100, userids.length)
    if (!nums) {
        return '选择人员过多分不过来'
    }
    userids.forEach((item: any, index: any) => {
        item.reportNum = nums[index] / 100
    })
    userdata.value = userids
    if (e == 1) {

    } else {
        drawer.value = false
    }
}

// 获取分组下的人员
async function get_personneldata(teamId: any) {
    let data = {
        datalist: [{ Compare: 0, name: "ParentID", value: teamId }],
        IsUsePagination: false
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/dgmomglhqybzxzglrylist_frm/extension/filter', axiosdata(data))
    let userids: Array<{}> = []
    res.returnValue.result.forEach((item: any) => {
        userids.push({
            'reportWorkerId': item.momEmployeeId.momEmployeeId,
            'teamId': item.id,
            'label': item.momEmployeeId.momEmployeeId_Name,
            'reportNum': ''
        })
    })
    let nums = average(100, userids.length)
    if (!nums) {
        return '选择人员过多分不过来'
    }
    userids.forEach((item: any, index: any) => {
        item.reportNum = nums[index] / 100
    })
    userdata.value = userids

}
// 查询小组数据数据
async function get_groupdata() {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/user/team')
    groupdata.value = res
    // 默认选中小组
    if (groupdata.value.length == 1) {
        groupid.value = groupdata.value[0].teamId
        get_personneldata(groupid.value)
    }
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
            "SortConditions": e.SortConditions || [],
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
// 根据选择的管圈id扫码查询库存详情
async function get_Data_template_detail(id: any) {
    for (let index = 0; index < tableDataSLQK.value.length; index++) {
        if (tableDataSLQK.value[index].xbkQrCode == ScanCode.value.momTubeCoilTopCode) {
            ElMessage({ message: '条码【' + ScanCode.value.momTubeCoilTopCode + '】已上料！请重新扫其他条码', type: 'error', }); return
        }

    }
    let res = await $get(`/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/lineEdgeLibrary/scanCode/` + clickdata.value.id + '/' + id)
    if (res.id) {
        ScanCode.value.momTubeCoilTopCode = id
        ScanCode.value.scancode = res.momTubeCoilTopCode
        ScanCode.value.componentGid = res.componentGid
        ScanCode.value.id = res.id
        for (let index = 0; index < tableDataSLQK.value.length; index++) {
            if (tableDataSLQK.value[index].componentGid == res.componentGid && tableDataSLQK.value[index].xbkQrCode == null) {
                ScanCode.value.assemblyProcessId = tableDataSLQK.value[index].id;
                queren(res.componentGid);
                break
            }
        }
    }
}

// 查询报工记录数据
async function get_reportRecord() {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/reportRecord/' + clickdata.value.id)
    popup.value = true
    if (res.length > 0) {
        Partselection_data.value = res
    } else {
        Partselection_data.value = []
    }
}


</script>
<style scoped>
.titles {
    padding-top: 10px;
    text-align: left;
    padding-left: 3.5%;
    font-size: 15px
}

.button_bottom>button {
    height: 35px;
    width: 25%
}

.button_bottom {
    position: absolute;
    display: flex;
    align-items: center;
    justify-content: space-around;
    bottom: 0;
    left: 0;
    width: 100%;
    background-color: white;
    z-index: 32;
    padding: 10px 0;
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