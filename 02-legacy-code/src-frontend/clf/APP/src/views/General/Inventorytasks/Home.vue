<template>
    <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
        <main class="fx-fill" style="overflow: hidden;">
            <div class="fill-tabs">
                <div class="el-tab-pane fx-col">
                    <el-row :gutter="5" class="serchbox">
                        <el-col :span="24">
                            <el-select style="width: 49%;padding-bottom: 5px;" v-model="search.momWarehouseId"
                                @change="loadData(1)" clearable placeholder="仓库名称">
                                <el-option v-for="item in momWarehouseData" :key="item.ID" :label="item.warehouseName"
                                    :value="item.ID">
                                </el-option>
                            </el-select>
                            <el-select style="width: 49%;padding-bottom: 5px;margin-left: 1%;"
                                v-model="search.MomInventoryState" @change="loadData(1)" clearable placeholder="盘点状态">
                                <el-option label="未盘点" value="0"></el-option>
                                <el-option label="盘点中" value="1"></el-option>
                                <el-option label="已完成" value="2"></el-option>
                                <el-option label="提交待审核" value="3"></el-option>
                            </el-select>
                        </el-col>
                        <el-col :span="24">
                            <el-input size="default" style="margin-top:5px" v-model="search.MomTaskCode"
                                @keyup.enter="loadData(1)" placeholder="任务编码">
                                <template #append><el-icon @click="loadData(1)" style="color:#409eff ;">
                                        <Search />
                                    </el-icon>
                                </template>
                            </el-input>
                        </el-col>
                    </el-row>
                    <div style="display: flex;justify-content:space-between;padding-bottom: 10px;">
                        <span></span>
                        <el-pagination style="margin:5px 10px -5px !important" small background
                            layout="total,prev, pager, next" :total="totality"
                            @current-change="(value: number) => currentnumber(value)" v-model:current-page="currentPage"
                            class="mt-4"> </el-pagination>
                    </div>
                    <!-- 卡片列表 -->
                    <ListCard :Data="listData1" :field-conf="fieldConf" :card-class-name="cardClass"
                        @load-data="setCardData" :column=2>
                        <template #default="{ row }">
                            <button class="btn bgcolor" style="margin-right: 10px;margin-bottom: 10px;"
                                @click.stop="operation_change(row, 1)">查看详情</button>
                            <!-- <button class="btn bgcolor" style="margin-bottom: 10px;" v-if="row.momInventoryState == 1"
                                @click.stop="operation_change(row, 2)">结束盘点</button> -->
                        </template>
                    </ListCard>
                </div>
            </div>

            <!-- 查看数据 -->
            <el-drawer v-model="checkShow" direction="btt" size="95vh" :close-on-click-modal="false"
                :with-header="false" class="drawer-header" title="查看">
                <div style="position: relative;">
                    <div class="checkShow_header">
                        <div>查看详情-共{{ listData2.length }}条数据</div>
                        <div @click="closecheckShow" class="checkShow_close"><el-icon
                                size="22"><el-icon-close /></el-icon></div>
                    </div>
                </div>
                <div style="height: 35px;"></div>
                <div style="height: 82vh;overflow: auto;">
                    <div v-if="listData2.length > 0" style="margin-bottom: 20px;">
                        <div class="center_view back3" v-for="(item, index) in listData2" :key="index">
                            <div>库区名称：{{ item.MomReservoirAreaName || '-' }}</div>
                            <div>货位：{{ item.MomGoodsAllocation || '-' }}</div>
                            <div>实物库存：{{ item.MomPhysicallnventory }}</div>
                            <div>物料名称：{{ item.MomMaterialName || '' }}</div>
                            <div>规格：{{ item.MomSpecifications || '-' }} </div>
                            <div>牌号：{{ item.MomMark || '-' }} </div>
                            <div>盈亏数：{{ item.profitLossFigures }} </div>
                            <div @click="changepandian(index)">盘点数：
                                <el-input placeholder="盘点数" style="width:50% ;" @input="momInventoryNumber_input"
                                    type="number" maxlength="5" v-model="item.momInventoryNumber"></el-input>
                            </div>
                            <div>盘点人：{{ item.momCreateEdit_CreatedBy || '-' }} </div>
                            <div style="width: 100%;">检验编码：{{ item.MomInspectionCode || '-' }} </div>
                            <div style="width: 100%;">有效日期：{{ item.MomPeriodValidity }} </div>
                        </div>
                    </div>
                    <div v-else class="nodata">暂无数据</div>
                </div>
                <div class="dialog-footer" style="margin-top: 10px;">
                    <el-button style="width: 30%;" type="primary" :disabled="changerow.momInventoryState != 1"
                        @click="handleSubmit(1)">提交审核</el-button>
                    <el-button style="width: 30%;" type="primary" @click="handleSubmit(3)">新增盘点</el-button>
                    <el-button style="width: 30%;" type="primary" @click="handleSubmit(2)">保存</el-button>
                </div>
            </el-drawer>

            <!-- 新增数据 -->
            <el-drawer v-model="addShow" direction="btt" size="95vh" :close-on-click-modal="false" :with-header="false"
                class="drawer-header">
                <div style="position: relative;">
                    <div class="checkShow_header">
                        <div>新增盘点</div>
                        <div @click="addShow_change(1)" class="checkShow_close"><el-icon
                                size="22"><el-icon-close /></el-icon></div>
                    </div>
                </div>
                <div style="height: 35px;"></div>
                <div style="height: 82vh;overflow: auto;">
                    <div class="material_view">
                        <span><span style="color: red;">*</span>物料名称:</span>
                        <el-select ref="momMaterialNameidref" v-model="addInventory.momMaterialNameid"
                            @visible-change="changeVisible" @change="materialList_change" style="width: 76%;" filterable
                            remote reserve-keyword placeholder="牌号/规格" :remote-method="remoteMethod">
                            <el-option v-for="item in materialList" :key="item.id" :label="item.name"
                                :value="item.id" />
                        </el-select>
                    </div>
                    <div class="material_view">
                        <span><span style="color: red;">*</span>物料编码:</span>
                        <div style="width: 76%;">{{ addInventory.momMaterialCode || '-' }}</div>
                    </div>
                    <div class="material_view">
                        <span><span style="color: red;">*</span>牌号:</span>
                        <div style="width: 76%;">{{ addInventory.momMark || '-' }}</div>
                    </div>
                    <div class="material_view">
                        <span><span style="color: red;">*</span>规格:</span>
                        <div style="width: 76%;">{{ addInventory.momSpecifications || '-' }}</div>
                    </div>
                    <div class="material_view">
                        <span><span style="color: red;">*</span>单位:</span>
                        <div style="width: 76%;">{{ addInventory.momUnit || '-' }}</div>
                    </div>
                    <div class="material_view">
                        <span><span style="color: red;">*</span>检验编码:</span>
                        <el-input size="default" style="width: 76%;" v-model="addInventory.Verifycode"
                            placeholder="请输入">
                        </el-input>
                    </div>
                    <div class="material_view">
                        <span><span style="color: red;">*</span>有效期:</span>
                        <el-date-picker style="width: 76%;" v-model="addInventory.periodofvalidity" type="date"
                            placeholder="请选择" size="default" />
                    </div>

                    <div class="material_view">
                        <span><span style="color: red;">*</span>数量:</span>
                        <el-input size="default" style="width: 76%;" type="number" v-model="addInventory.momnumber"
                            placeholder="请输入"> </el-input>
                    </div>
                    <div class="material_view">
                        <span><span style="color: red;">*</span>货位:</span>
                        <el-select ref="momallocationidref" @change="goodsallocationList_change"
                            @visible-change="momallocationidVisible" v-model="addInventory.momallocationid"
                            style="width: 76%;" filterable placeholder="请选择货位">
                            <el-option v-for="item in goodsallocationList" :key="item.id" :label="item.name"
                                :value="item.id" />
                        </el-select>
                    </div>
                </div>

                <div class="dialog-footer" style="margin-top: 10px;">
                    <el-button style="width: 45%;" type="primary" @click="addShow_change(1)">取消</el-button>
                    <el-button style="width: 45%;" type="primary" @click="addShow_change(2)">保存</el-button>
                </div>
            </el-drawer>

            <!-- 扫描 -->
            <qrcode-scanner @decodedCode="decodedCode" @errorCode="errorCode" ref="QRCODE"></qrcode-scanner>
            <el-drawer v-model="qrTypeShow" direction="btt" class="drawer-header" title="扫码方式">
                <el-button type="primary" link size="large" style="width: 35%;">
                    <label class="file-select">
                        <b class="txt">相 册</b>
                        <input class="files" type="file" id="myFileInput" style="width: 100%;height: 100%;opacity: 0;"
                            @change="seleceFile" />
                    </label>
                </el-button>
                <el-button type="primary" link size="large" style="width: 35%;" @click="openCamera">摄像头</el-button>
            </el-drawer>
        </main>
    </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, nextTick } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post, $get, $put } from '@/utils/request'
import utils from '@/utils/utils'
import qrcodeScanner from "@/components/QrcodeReader.vue";
import { ElMessage, ElMessageBox } from 'element-plus'
const router = useRouter();
// 扫码
let QRCODE = ref();
const momMaterialNameidref = ref()  //物料选择ref
const momallocationidref = ref()  //货位选择ref
let qrTypeShow = ref(false);
let addShow = ref(false)
let checkShow = ref(false)
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
let currentPage = ref(1)//当前页码
let totality = ref(0)//数据总条数
// 弹窗
let currentPage2 = ref(1)//当前页码
let totality2 = ref(0)//数据总条数
/* 2.变量声明 */
let loading = ref(false);
let pandian_index = ref('')
let momWarehouseData = ref<listType[]>([]);   //仓库下拉数据
let materialList = ref<listType[]>([]);   //物料选择下拉数据
let goodsallocationList = ref<listType[]>([]);   //货位下拉数据
// 搜索
let changerow:any = ref({})  //当前点击行的数据
let search = reactive({
    momWarehouseId: '',    //仓库
    MomInventoryState: '',  //盘点状态
    MomTaskCode: '', //任务编号
})
let addInventory:any = reactive({
    momMaterialNameid: '', //物料id
    momMaterialName: '',  //物料名称
    momMaterialCode: '',  //物料编码
    momMark: '', //牌号
    momSpecifications: '', //规格
    momUnit: '', //单位
    Verifycode: '', //检验编码
    periodofvalidity: '', //有效期
    momnumber: '',  //数量
    momallocationid: '',  //货位
    kqid: ''  //库区id
})
// 卡片列表
let listData1 = ref<listType[]>([]);
// 弹窗列表
let listData2 = ref<listType[]>([]);
// 卡片字段
let fieldConf = [
    {
        label: '任务编号:',
        prop: 'momTaskCode',
        format: (val: string) => val || '-',
        span: 2
    }, {
        label: '仓库名称:',
        prop: 'momWareHouseId_MomWarehouseName',
        format: (val: string) => val || '-'
    }, {
        label: '盘点状态:',
        prop: 'momInventoryState',
        format: (val: string) => {
            if (val == '0') {
                return '未盘点'
            } else if (val == '1') {
                return '盘点中'
            } else if (val == '2') {
                return '已完成'
            } else if (val == '3') {
                return '提交待审核'
            }
        }
    }, {
        label: '盘点进度:',
        prop: 'momWareProcess'
    }, {
        label: '时间:',
        prop: 'version',
        format: (val: string) => val ? val.substring(0, 10) : '-'
    }, {
        label: '指定人员:',
        prop: 'momDesignatedPeopleName',
        format: (val: string) => val || '-'
    }
]

/* 3.事件函数 */
// 货位选择完成
function goodsallocationList_change(id: any) {
    goodsallocationList.value.forEach((item, index) => {
        if (item.id == id) {
            addInventory.kqid = item.reservoirAreaData[0].id
        }
    })
}
//货位选择处理失去光标
function momallocationidVisible(data:any) {
    if (!data) {
        momallocationidref.value.blur();
    }
}
// 物料选择处理失去光标
function changeVisible(data:any) {
    // 如果下拉框是隐藏的时候，则让select 失去光标
    if (!data) {
        momMaterialNameidref.value.blur();
    }
}
// 远程搜索
const remoteMethod = (query: string) => {
    if (query) {
        get_material_dataList(query)
    }
}
// 选择完成物料完成
function materialList_change(e: any) {
    materialList.value.forEach((item:any, index:any) => {
        if (item.id == e) {
            addInventory.momMaterialName = item.momMaterialName,  //物料名称
                addInventory.momMaterialCode = item.momMaterialCode,  //物料编码
                addInventory.momMark = item.momMark, //牌号
                addInventory.momSpecifications = item.momSpecifications, //规格
                addInventory.momUnit = item.momUnit //单位
        }
    })
}
function coloedata() {
    addInventory=utils.resetForm(addInventory)
   
}
// 新增弹窗 关闭 保存事件 1关闭  2保存 
async function addShow_change(e: any) {
    if (e == 1) {
        checkShow.value = true
        addShow.value = false
        coloedata()
    } else {
        if (!addInventory.momMaterialNameid) {
            ElMessage({ message: '请选择物料名称!', type: 'error' }); return
        }
        if (addInventory.Verifycode == '') {
            ElMessage({ message: '请输入物料编码!', type: 'error' }); return
        }
        if (!addInventory.periodofvalidity) {
            ElMessage({ message: '请选择有效期!', type: 'error' }); return
        }
        if (addInventory.momnumber == '') {
            ElMessage({ message: '请输入数量!', type: 'error' }); return
        }
        if (addInventory.momnumber == '') {
            ElMessage({ message: '请输入数量!', type: 'error' }); return
        }
        if (Number(addInventory.momnumber) < 1) {
            ElMessage({ message: '数量不能小于1!', type: 'error' }); return
        }
        if (addInventory.momallocationid == '') {
            ElMessage({ message: '请选择货位!', type: 'error' }); return
        }
        let formdata = [{
            mainId: changerow.value.id, //主表ID
            wlId: addInventory.momMaterialNameid, //物料ID
            verifyCode: addInventory.Verifycode,  //检验编码
            periodValidity: utils.datachange(addInventory.periodofvalidity,''), //有效期
            ckId: changerow.value.momWareHouseId.momWareHouseId, //仓库id
            hwId: addInventory.momallocationid,  //货位id
            kqId: addInventory.kqid,
            momNumber: Number(addInventory.momnumber)// 盘点数量
        }]
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/inventoryTask/IInventoryTaskService/addPdDetailData', formdata)
        if (res.code == 200) {
            checkShow.value = true
            addShow.value = false
            coloedata()
            ElMessage({ message: '保存成功!', type: 'success' }); 
            setTimeout(() => {
                get_Viewdata()
            }, 300);
        } else {
            ElMessage({ message: res.message, type: 'error' }); 
        }
    }
}
// 获取物料下拉数据
async function get_material_dataList(params:any) {
    let datas: any = {
        datalist: [
            { name: 'momMark', 'value': params, 'Compare': 6, Relation: 2 },
            { name: 'momSpecifications', 'value': params, 'Compare': 6, Relation: 1 }
        ],
        IsUsePagination: true,
        pageNumber: 1,
        pageSize: 20
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/dgmomglyjjcsjfromz_frm/extension/filter', axiosdata(datas))
    if (res.returnValue.result) {
        res.returnValue.result.forEach((item:any, index:any) => {
            item.name = item.momMaterialCode + '/' + item.momMaterialName+'/'+item.momMark + '/' + item.momSpecifications
        });
        materialList.value = res.returnValue.result
    }
}
// 根据仓库ID查询货位
async function getGoodsAllocationData() {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getGoodsAllocationData?houseid=' + changerow.value.momWareHouseId.momWareHouseId + '&type=6')
    if (res.status == 200) {
        goodsallocationList.value = res.data || []
    } else {
        goodsallocationList.value = []
    }
}
// 更新状态接口
async function updatestate() {
    let data1: any = {
        mainId: changerow.value.id,
        "requestInfo": {
            "dataChange": [],
            "variableChange": null
        }
    }
    let res = await $put('/api/dgmompt/dgmomgl/v1.0/dgmomglhqypdmxform_frm/service/updatestate', data1, {})
    if (!res.returnValue) {
        changerow.value.momInventoryState = '1'
        setTimeout(() => {
            loadData('')
        }, 300);
    }
}
// 2提交审核   2保存  3新增
async function handleSubmit(e:any) {
    if (listData2.value.length == 0) {
        let title = e == 1 ? '暂无可审核的数据！' : '暂无可保存的数据！'
        ElMessage({ message: title, type: 'error' }); return
    }
    if (e == 1) {
        let data1: any = {
            id: changerow.value.id,
            flag: '2',
            "requestInfo": {
                "dataChange": [],
                "variableChange": null
            }
        }
        let res = await $put('/api/dgmompt/dgmomgl/v1.0/dgmomglsympdrw_frm/service/endinventory', data1, {})
        if (!res.returnValue) {
            ElMessage({ type: 'success', message: '提交审核成功！', })
            changerow.value.momInventoryState = '3'
            setTimeout(() => {
                loadData('')
            }, 300);
        }
        return
    } else if (e == 2) {
        let dataChange:any[] = []
        listData2.value.forEach((item: any) => {
            if (item.show == true) {
                dataChange.push({
                    ChangeType: 'Modify',
                    ChangeInfo: {
                        DataId: item.id,
                        momInventoryNumber: Number(item.momInventoryNumber),
                        profitLossFigures: Number(item.profitLossFigures)
                    },
                })
            }
        })
        if (dataChange.length == 0) {
            ElMessage({ message: '未修改过数据，无需保存！', type: 'error' }); return
        }
        let datas: any = {
            "dataChange": dataChange,
            "variableChange": null
        }
        let res = await $put('/api/dgmompt/dgmomgl/v1.0/dgmomglhqypdmxform_frm', datas, {
            // "headers": {"Content-Type": "application/json" }
        })
        if (!res.returnValue) {
            ElMessage({ type: 'success', message: '操作成功！', })
            setTimeout(() => {
                updatestate()
                get_Viewdata()
            }, 300);
        }
    } else {
        addInventory.periodofvalidity = new Date()
        checkShow.value = false
        addShow.value = true
        getGoodsAllocationData();  //根据仓库ID查询货位数据
    }

}
// 扫码成功回调
function decodedCode(decodedText: any, decodedResult: any) {
    document.getElementById('myFileInput').value = ''; // 清空已选的文件
    search.MomGoodsAllocation_MomGoodsAllocation = decodedText
    currentPage.value = 1
    loadData('')
}
//扫码失败
function errorCode() {
    document.getElementById('myFileInput').value = ''; // 清空已选的文件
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
// 获取仓库名称数据
async function get_momDryingMachineName() {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/dryingMachineManagement/dryingMachineManagementService/getDefaultWarehouse')
    if (res.status == 200) {
        momWarehouseData.value = res.data
        if (res.data.length > 0 && !search.momWarehouseId) {
            search.momWarehouseId = res.data[0].ID
        }
    } else {
        momWarehouseData.value = []
    }

}
function changepandian(index: any) {
    pandian_index.value = index
}
// 盘点数量输入监听
function momInventoryNumber_input(e: any) {
    if (e != '') {
        listData2.value[pandian_index.value].show = true
        let nums = Number(e) - Number(listData2.value[pandian_index.value].MomPhysicallnventory)
        nums.toFixed(0)
        listData2.value[pandian_index.value].profitLossFigures = nums
    }
}
// 请求参数封装方法
function axiosdata(e: any) {
    let FilterConditions: Array<{}> = []
    if (e) {
        e.datalist.forEach((item: any) => {
            if (item.Lbracket) {
                FilterConditions.push({
                    "FilterField": item.name,   //字段名
                    "Compare": item.Compare,   //默认0  需要模糊查询就传6
                    "Value": item.value,   //参数值
                    "Relation": item.Relation || 1,
                    'Lbracket': item.Lbracket,
                    'Rbracket': item.Rbracket,
                    "Expresstype": 0,
                })
            } else if (item.Rbracket) {
                FilterConditions.push({
                    "FilterField": item.name,   //字段名
                    "Compare": item.Compare,   //默认0  需要模糊查询就传6
                    "Value": item.value,   //参数值
                    "Relation": item.Relation || 1,
                    'Lbracket': item.Lbracket,
                    'Rbracket': item.Rbracket,
                    "Expresstype": 0,
                })
            } else {
                FilterConditions.push({
                    "FilterField": item.name,   //字段名
                    "Compare": item.Compare,   //默认0  需要模糊查询就传6
                    "Value": item.value,   //参数值
                    "Relation": item.Relation || 1,
                    "Expresstype": 0,
                })
            }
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
            "SortConditions": [],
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
// 查询、加载
async function loadData(e: any) {
    if (e == 1) { currentPage.value = 1 }
    let data: any = {
        datalist: [],
        IsUsePagination: true,
        pageNumber: currentPage.value,
        pageSize: 20
    }
    for (let i in search) {
        if (search[i]) {
            data.datalist.push({
                'name': i,
                'value': search[i],
                'Compare': 6
            })
        }
    }
    data.datalist.forEach((item: any, index: any) => {
        if (item.name == "MomInventoryState") {
            item.Compare = 0,
                item.Lbracket = '('
            item.Rbracket = ")"
        }
    })
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/dgmomglsympdrw_frm/extension/filter', axiosdata(data))
    if (res.returnValue.result.length > 0) {
        res.returnValue.result.forEach((item: any) => {
            item.momWareHouseId_MomWarehouseName = item.momWareHouseId.momWareHouseId_MomWarehouseName  //仓库名称
        })
        listData1.value = res.returnValue.result
        totality.value = res.returnValue.pagination.totalCount
    } else {
        listData1.value = []
        totality.value = 0
    }



}

// 查询弹窗数据
async function get_Viewdata() {
    let data: any = {
        datalist: [],
        // { Compare: 0, name: "id", value: changerow.value.id }
        IsUsePagination: true,
        pageNumber: currentPage2.value,
        pageSize: 20
    }
    let jsondata = JSON.stringify(axiosdata(data))
    let res = await $put('/api/dgmompt/dgmomgl/v1.0/dgmomglhqypdmxform_frm/extension/query?entityFilter=' + encodeURIComponent(jsondata),
        {
            "dataChange": [],
            "variableChange": {
                "ChangeType":
                    "Modify",
                "ChangeInfo": {
                    "mainId": changerow.value.id
                }
            }
        }, {
        "headers": {
            "Content-Type": "application/json"
        }
    }
    )
    if (res.returnValue.result.length > 0) {
        res.returnValue.result.forEach((item: any) => {
            item.MomReservoirAreaName = item.momInventoryDetailsId.momInventoryDetailsId_MomReservoirArea_MomReservoirAreaName  //库区名称
            item.MomGoodsAllocation = item.momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation  //货位
            item.MomMaterialName = item.momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName  //物料名称
            item.MomPhysicallnventory = item.momInventoryDetailsId.momInventoryDetailsId_MomPhysicallnventory  //实物库存
            item.MomSpecifications = item.momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications  //规格
            item.MomMark = item.momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark  //牌号
            item.MomPeriodValidity = item.momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity  //有效期
            item.MomInspectionCode = item.momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode  //检验编码
            if (changerow.value.momInventoryState != '1') {
                item.momInventoryNumber = item.momInventoryNumber < 1 ? item.momPhysicalInventory : item.momInventoryNumber   //盘点数如果是0就显示实物库存
            }

        })
        listData2.value = res.returnValue.result
        // totality2.value = res.returnValue.pagination.totalCount
    } else {
        listData2.value = []
        totality2.value = 0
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
    loadData('');
}
//弹窗 分页切换加载
function currentnumber2(e: number) {
    currentPage2.value = e;
    get_Viewdata();
}
// 关闭弹窗
function closecheckShow() {
    checkShow.value = false
}
// 结束盘点执行方法
async function Endinventory(row: any) {
    let res = await $put('/api/dgmompt/dgmomgl/v1.0/dgmomglsympdrw_frm/service/endinventory', { id: row.id })
    if (!res.returnValue) {
        ElMessage({ type: 'success', message: '操作成功！', })
        listData1.value.forEach((item: any, index: any) => {
            if (row.id == item.id) {
                item.momInventoryState = "2"
            }
        })
    }
}
// 点击查看 结束盘点
function operation_change(row: any, type: any) {
    changerow.value = row
    if (type == 1) {
        checkShow.value = true
        listData2.value = []
        get_Viewdata()
    } else {
        ElMessageBox.confirm('确定要将任务编号为【' + row.momTaskCode + '】的数据，结束盘点吗？', '温馨提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning',
        }).then(() => {
            Endinventory(row)
        }).catch(() => {

        })
    }
}

/* 5.默认执行函数 */
onMounted(() => {
    document.title = '盘点任务'
     let datas= JSON.parse(sessionStorage.getItem('searchdata')||'{}');
    Object.assign(search, datas);
    get_momDryingMachineName()
    loadData(1);
    sessionStorage.removeItem('searchdata')
})
function cardClass(item: any) {
    if (item.productionstatus == 0) {
        return 'green'
    }
    return ''
}
</script>

<style scoped>
.material_view>div {
    text-align: left;
}

.material_view>span {
    font-size: 16px;
    font-weight: 600;
}

.material_view {

    width: 98%;
    display: flex;
    align-items: center;
    justify-content: space-between;
    margin: auto;
    padding: 10px 0
}

.nodata {
    width: 100%;
    text-align: center;
    font-size: 15px;
    color: #999;
    padding: 100px 0;
}

.center_view>div {
    width: 48%;
    font-size: 15px;
    text-align: left;
    padding-left: 2%;
    padding-top: 10px;
}

.center_view {
    position: relative;
    display: flex;
    flex-wrap: wrap;
    width: 96%;
    margin: auto;
    padding-bottom: 10px;
    /* background-color: white; */
    border-radius: 5px;
    margin-top: 10px;
    box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
}

.checkShow_close {
    position: absolute;
    right: 0px;
    top: 0px
}

.checkShow_header {
    width: 100%;
    position: absolute;
    top: 0;
    right: 0;
    background-color: white;
    font-size: 17px;
    padding-bottom: 10px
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

.serchbox {
    padding: 5px;
}
</style>