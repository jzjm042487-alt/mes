<template>
    <div class="fx-col" style="height: 100%;background-color: #fff">
        <main class="parent" style="overflow: auto;">
            <div class="titleview">
                <span>任务信息</span>
                <span></span>
            </div>
            <!-- 任务信息 -->
            <el-descriptions :column="2" class="minbox" style="padding-bottom: 0;">
                <el-descriptions-item min-width="130px" label="仓库:">{{ clickdata.MomWarehouseName
                    }}</el-descriptions-item>
                <el-descriptions-item min-width="130px">
                </el-descriptions-item>
                <el-descriptions-item label="日期:">{{ clickdata.momTaskTime || '-' }}</el-descriptions-item>
                <el-descriptions-item label="班次:">{{ clickdata.MomClassesName || '-' }}</el-descriptions-item>
                <el-descriptions-item label="烘焙时间:">{{ clickdata.momBakingTime || '-' }}</el-descriptions-item>
                <el-descriptions-item label="烘焙温度:">{{ clickdata.momBakingTemperature || '-' }}
                </el-descriptions-item>
            </el-descriptions>
            <div
                style="display: flex;justify-content: flex-start;width: 94%;margin: auto;padding-bottom: 10px;align-items: center;">
                烘焙设备:
                <el-select style="width: 85%;" :disabled="tableData3.length > 0" v-model="Bakeryequipment" clearable
                    placeholder="烘焙设备">
                    <el-option v-for="item in Bakeryequipmentdata" :key="item.id" :label="item.momDryingMachineName"
                        :value="item.id">
                    </el-option>
                </el-select>
            </div>
            <div style="border-bottom:1px solid #e5e2e2;width:94%;margin:auto"></div>
            <div class="titleview">
                <span>任务明细({{ tableData1.length }})</span>
                <span></span>
            </div>
            <div style="max-height: 30vh;overflow: auto;">
                <div v-if="tableData1.length > 0" style="margin-bottom: 20px;">
                    <div class="center_view back1" v-for="(item, index) in tableData1" :key="index"
                        @click="listDatachange(item, 1)">
                        <div style="width: 100%;" v-if="!item.show"><el-icon size="18px">
                                <CircleCheck />
                            </el-icon></div>
                        <div style="width: 100%;" v-else><el-icon size="18px" color="#409eff">
                                <SuccessFilled />
                            </el-icon></div>
                        <div>工号：{{ item.momProductionOrderId_momJobNumber || '-' }}</div>
                        <div>图号：{{ item.momProductionOrderId_momPartsDrawingNumber || '-' }}</div>
                        <div>牌号：{{ item.momBasicData_MomMark || '-' }}</div>
                        <div>规格：{{ item.momBasicData_MomSpecifications || '-' }}</div>
                        <div>计划量：{{ item.momNumber }}</div>
                        <div>装炉数量：{{ item.momWaitBakingVolume }} </div>

                    </div>
                </div>
                <div v-else class="nodata">暂无数据</div>
            </div>
            <div class="titleview">
                <span>库存明细({{ tableData2.length }})</span>
                <button class="btn bgcolor" @click="work_change(2,'')">装炉</button>
            </div>
            <div style="max-height: 30vh;overflow: auto;">
                <div v-if="tableData2.length > 0" style="margin-bottom: 20px;">
                    <div class="center_view back2" v-for="(item, index) in tableData2" :key="index"
                        @click="listDatachange(item, 2)">
                        <div style="width: 49%;" v-if="!item.show"><el-icon size="18px">
                                <CircleCheck />
                            </el-icon></div>
                        <div style="width: 49%;" v-else><el-icon size="18px" color="#409eff">
                                <SuccessFilled />
                            </el-icon></div>
                        <div>牌号/名称：{{ item.brand || '-' }}/{{ item.materialName || '-' }}</div>
                        <div>规格：{{ item.spec || '-' }}</div>
                        <div>检验编码：{{ item.inspectCode || '-' }}</div>
                        <div>工号：{{ item.jobNumber || '-' }}</div>
                        <div>图号：{{ item.partsDrawingNumber || '-' }}</div>
                        <div>烘焙次数：{{ item.bakingFrequency }}</div>
                        <div>仓库：{{ item.wareHouseName }} </div>
                        <div>库区：{{ item.reservoirAreaName }} </div>
                        <div>货位：{{ item.goodsLocationName }} </div>
                        <div>是否专用：{{ item.dedicated == 1 ? '是' : '否' }} </div>
                        <div>库存数量：{{ item.inventoryNum }}</div>
                    </div>
                </div>
                <div v-else class="nodata">暂无数据</div>
            </div>
            <div class="titleview">
                <span>装炉明细({{ tableData3.length }})</span>
            </div>
            <div style="max-height: 30vh;overflow: auto;">
                <div v-if="tableData3.length > 0" style="margin-bottom: 20px;">
                    <div class="center_view back3" v-for="(item, index) in tableData3" :key="index">
                        <div>牌号/名称：{{ item.brand || '-' }}/{{ item.materialName || '-' }}</div>
                        <div>规格：{{ item.spec || '-' }}</div>
                        <div>检验编码：{{ item.inspectCode || '-' }}</div>
                        <div>烘焙次数：{{ item.bakingFrequency }}</div>
                        <div>装炉量：{{ item.Stoveloadingnumber }} </div>
                        <div>装炉位置：{{ item.Storagelocationname }} </div>
                        <div style="width: 100%;text-align: center;"><button class="btn bgcolor"
                                @click="work_change(3, index)">删除</button></div>
                    </div>
                </div>
                <div v-else class="nodata">暂无数据</div>
            </div>
            <div style="height: 60px;"></div>
            <!-- 底部按钮 -->
            <div class="button_bottom" style="box-shadow: 0 -4px 2px -1px rgba(0, 0, 0, 0.1)">
                <button class="btn bgcolor" style="width: 50%;" @click="work_change(1,'')">确定</button>
            </div>
            <el-dialog v-model="dialogVisible" :close-on-click-modal="false" title="装炉" width="90%"
                :before-close="handleClose">
                <div class="dialogVisible_view">
                    <div>库区：{{ momReservoirAreaId_MomReservoirAreaName || '-' }}</div>
                </div>
                <div class="dialogVisible_view">
                    <div style="width: 100%;text-align: left;">烘箱层数：
                        <el-select style="width:67%" v-model="Storagelocationid" clearable @change="hongxiang"
                            placeholder="烘箱层数">
                            <el-option v-for="item in StoragelocationData" :key="item.id"
                                :label="item.momGoodsAllocation" :value="item.id">
                            </el-option>
                        </el-select>
                    </div>
                </div>
                <!-- oninput ="value=value.replace(/[^\d]/g,'')" -->
                <div class="dialogVisible_view">
                    <div style="width: 100%;text-align: left;">装炉数量：
                        <el-input size="default" style="width: 69%;" type="number"
                            oninput="if(isNaN(value)) { value = parseFloat(value) } if(value.indexOf('.')>0){value=value.slice(0,value.indexOf('.')+3)}"
                            v-model="Stoveloadingnumber" placeholder="装炉数量"></el-input>
                    </div>
                </div>
                <div class="dialogVisible_view">
                    <div>待烘焙量： {{ totalnumber }} </div>
                </div>
                <div class="dialogVisible_view">
                    <div>库存数量： {{ inventorydetailData.inventoryNum }} </div>
                </div>
                <template #footer>
                    <div class="dialog-footer">
                        <el-button @click="handleClose">取消</el-button>
                        <el-button type="primary" @click="handleSubmit">确定</el-button>
                    </div>
                </template>
            </el-dialog>
           
        </main>
    </div>
</template>
<script setup lang="ts">
import { useRouter } from "vue-router";
import { onMounted, reactive, ref, } from "vue";
import { $post, $get, $put } from '@/utils/request'
import { ElMessage, ElMessageBox, TabsPaneContext } from 'element-plus'
import utils from "@/utils/utils.ts"
let clickdata: any = ref({});    //接收上一个页面传过来的数据
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
let isPagination = ref({
    pageSize: 100,
    pageNumber: 1,
    total: 0
})
// 扫码
let ykrwmxId = ref('')   //任务明细id
let inventorydetailData:any = reactive({})  // 选中的库存明细数据
let renwudata:any = reactive({})  // 选中的任务明细数据
let dialogVisible = ref(false)   //装炉弹窗
let momBasicData = ref('')
// 卡片列表, 
let Bakeryequipment = ref('')   //烘焙设备ID
let Storagelocationid = ref('')   //库区货位选择的ID
let StoragelocationData:any = ref([])  //货位库位下拉数据
let reservoirAreaId = ref('')   //库区id
let momReservoirAreaId_MomReservoirAreaName = ref<string>('')   //库区名称
let Stoveloadingnumber = ref('')   //装炉量
let totalnumber:any = ref(0)   //计划量-已烘数量
let Bakeryequipmentdata :any= ref([]) //状态选择下拉数据
let tableData1 = ref<listType[]>([]);//任务明细table数据
let tableData2 = ref<listType[]>([]);//库存明细table数据
let tableData3 = ref<listType[]>([]);//装炉明细table数据
const router = useRouter();
onMounted(() => {
    //获取上一页传过来的值
    if (history.state.params) {
        const params = JSON.parse(sessionStorage.getItem('params')||'{}');
        clickdata.value = params
        clickdata.value.momTaskTime = clickdata.value.momTaskTime.substring(0, 10)
    }
    get_equipmentData()
    get_detail()
    document.title = '新建烘焙'
})
function hongxiang(e: any) {
    for (let index = 0; index < tableData3.value.length; index++) {
        if (tableData3.value[index].inventoryId == inventorydetailData.inventoryId && tableData3.value[index].Storagelocationid == e) {
            Storagelocationid.value = ''
            ElMessage({ message: '不能装在同一层！', type: 'error' }); return
        }
        if (tableData3.value[index].bakingFrequency != inventorydetailData.bakingFrequency && tableData3.value[index].Storagelocationid == e) {
            Storagelocationid.value = ''
            ElMessage({ message: '烘焙次数不一致，不得装同一层！', type: 'error' }); return
        };
        if (tableData3.value[index].inspectCode != inventorydetailData.inspectCode && tableData3.value[index].Storagelocationid == e) {
            Storagelocationid.value = ''
            ElMessage({ message: '检验编码不一致，不得装同一层！', type: 'error' }); return
        };
        if (tableData3.value[index].brand != inventorydetailData.brand && tableData3.value[index].Storagelocationid == e) {
            Storagelocationid.value = ''
            ElMessage({ message: '牌号不一致，不得装同一层！', type: 'error' }); return
        };
        if (tableData3.value[index].materialName != inventorydetailData.materialName && tableData3.value[index].Storagelocationid == e) {
            Storagelocationid.value = ''
            ElMessage({ message: '名称不一致，不得装同一层！', type: 'error' }); return
        };
        if (tableData3.value[index].spec != inventorydetailData.spec && tableData3.value[index].Storagelocationid == e) {
            Storagelocationid.value = ''
            ElMessage({ message: '规格不一致，不得装同一层！', type: 'error' }); return
        };

    }
}

function generateUUID() {
    return 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, function (c) {
        var r = Math.random() * 16 | 0,
            v = c === 'x' ? r : (r & 0x3 | 0x8);
        return v.toString(16);
    });
}
// 卡片点击  1点击的任务明细
function listDatachange(e: any, type: any) {
    if (type == 1) {
        renwudata = e
        ykrwmxId.value = e.id
        isPagination.value.pageNumber = 1
        momBasicData.value = e.momBasicData.momBasicData
        let totalnum = e.momNumber - e.momWaitBakingVolume
        totalnumber.value = totalnum.toFixed(2)
        tableData1.value.forEach((item: any, index: any) => {
            if (e.id == item.id) {
                item.show = true
            } else {
                item.show = false
            }
        })
        get_inventoryData()   //执行查询库存明细数据
    } else if (type == 2) {
        inventorydetailData = e
        tableData2.value.forEach((item: any, index: any) => {
            if (e.id == item.id) {
                item.show = true
            } else {
                item.show = false
            }
        })
    } else {

    }
}

//装炉弹窗确定
function handleSubmit() {
    if (!Storagelocationid.value) {
        ElMessage({ message: '请选择烘箱层数', type: 'error' }); return
    }
    if (!Stoveloadingnumber.value) {
        ElMessage({ message: '请输入装炉数量', type: 'error' }); return
    }
    if (Stoveloadingnumber.value <= 0) {
        ElMessage({ message: '装炉数量不能小于或等于0', type: 'error' }); return
    }

    if (Number(Stoveloadingnumber.value) > Number(totalnumber.value)) {

        ElMessage({ message: '装炉数量不能大于待烘焙数量' + totalnumber.value, type: 'error' }); return
    }
    if (Number(Stoveloadingnumber.value) > Number(inventorydetailData.inventoryNum)) {
        ElMessage({ message: '装炉数量不能大于库存量', type: 'error' }); return
    }
   let Storagelocationname = ''
    StoragelocationData.value.forEach((item: any) => {
        if (Storagelocationid.value == item.id) {
            Storagelocationname = item.momGoodsAllocation
        }
    });
    let inventorydetailDataform = {
        bakingFrequency: inventorydetailData.bakingFrequency,
        brand: inventorydetailData.brand,
        dedicated: inventorydetailData.dedicated,
        goodsLocationName: inventorydetailData.goodsLocationName,
        hasGrant: inventorydetailData.hasGrant,
        id: inventorydetailData.id,
        inspectCode: inventorydetailData.inspectCode,
        inventoryId: inventorydetailData.inventoryId,
        inventoryNum: inventorydetailData.inventoryNum,
        spec: inventorydetailData.spec,
        jobNumber: inventorydetailData.jobNumber,
        materialId: inventorydetailData.materialId,
        materialName: inventorydetailData.materialName,
        reservoirAreaId: inventorydetailData.reservoirAreaId,
        ykrwmxId: inventorydetailData.ykrwmxId,
        uuid : generateUUID(),
        Storagelocationid : Storagelocationid.value,
        Stoveloadingnumber : Stoveloadingnumber.value,
        Storagelocationname : Storagelocationname
    }
    inventorydetailDataform.ykrwmxId = ykrwmxId.value
    inventorydetailDataform.reservoirAreaId = reservoirAreaId.value
    let datalist = [inventorydetailDataform]
    tableData3.value = tableData3.value.concat(datalist)
    handleClose()
}

//装炉弹窗关闭 
function handleClose() {
    // 关闭装炉弹窗  情况表单数据
    Storagelocationid.value = ''
    Stoveloadingnumber.value = ''
    momReservoirAreaId_MomReservoirAreaName.value = ''
    dialogVisible.value = false
}
// 查询库区数据
async function get_WarehouseData(e: any) {
    let data: any = {
        datalist: [{ name: 'MomReservoirAreaMessage.MomReservoirAreaMessage_ID', value: e }],
        SortConditions: [{ sortField: 'momGoodsAllocation' }],
        IsUsePagination: false,
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/dgmomglyjyhwfromz_frm/extension/filter', utils.axiosdata(data))
    if (res.returnValue.result.length > 0) {
        res.returnValue.result.forEach((element: any) => {
            element.titles = element.momGoodsAllocation.split('-')
            element.momGoodsAllocations = element.titles[1]
        });
        res.returnValue.result.sort((a: any, b: any) => {
            return a.momGoodsAllocations - b.momGoodsAllocations
        })
    }
    StoragelocationData.value = res.returnValue.result
}
// 查询任务明细数据
async function get_detail() {
    let res = await $put('/api/dgmompt/dgmomgl/v1.0/dgmomglykrw_frm/extension/retrieve/' + clickdata.value.id)
    if (res.returnValue.dgmomglykrwmxs.length > 0) {
        res.returnValue.dgmomglykrwmxs.forEach((item: any) => {
            // item.momBasicData_MomMaterialName=item.momBasicData.momBasicData_MomMaterialName //牌号名称
            item.momBasicData_MomMark = item.momBasicData.momBasicData_MomMark   //牌号
            item.momBasicData_MomSpecifications = item.momBasicData.momBasicData_MomSpecifications   //规格
            item.momProductionOrderId_momJobNumber = item.momProductionOrderId.momProductionOrderId_momJobNumber   //工号
            item.momProductionOrderId_momPartsDrawingNumber = item.momProductionOrderId.momProductionOrderId_momPartsDrawingNumber   //图号
        });

        tableData1.value = res.returnValue.dgmomglykrwmxs
    } else {
        tableData1.value = []
    }
}
// 查询库存明细数据
async function get_inventoryData() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/baking/baking/inventoryDetails', {
        inventoryId: clickdata.value.momWarehouseId.momWarehouseId,
        materialId: momBasicData.value,
        jobNumber: renwudata.momProductionOrderId_momJobNumber,
        partsDrawingNumber: renwudata.momProductionOrderId_momPartsDrawingNumber,
        pagination: {
            pageSize: isPagination.value.pageSize,
            pageIndex: isPagination.value.pageNumber
        }
    })
    if (res.inventorys && res.inventorys.length > 0) {
        res.inventorys.forEach((item: any, index: any) => {
            item.id = new Date().getTime() + index
        })
        isPagination.value.total = res.pagination.totalCount
        tableData2.value = res.inventorys
        inventorydetailData.id = ''
    }
}
// 查询设备数据
async function get_equipmentData() {
    let data: any = {
        datalist: [
            { name: 'MomWarehouseId.MomWarehouseId_ID', value: clickdata.value.momWarehouseId.momWarehouseId },
            { name: 'MomDryingMachineStatus', value: '0', Lbracket: '(', Relation: 2 },
            { name: 'MomDryingMachineStatus', value: '5', Rbracket: ')', Relation: 1 }
        ],
        IsUsePagination: false,
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/dgmomglsymhjgl_frm/extension/filter', utils.axiosdata(data))
    res.returnValue.result.forEach((item: any) => {
        item.name=item.momDryingMachineStatus=='0'?'空闲中':'装炉中'
            item.momDryingMachineName = item.momDryingMachineName + '(' + item.name + ')'
        });
    Bakeryequipmentdata.value = res.returnValue.result
}
// 1烘焙 2装炉 3删除
async function work_change(e: any, index: any) {
    if (e == 1) {
        if (tableData3.value.length == 0) {
            ElMessage({ message: '请先点击装炉再进行烘焙操作！', type: 'error' }); return
        }
        let datas: any = []
        tableData3.value.forEach((item: any) => {
            datas.push({
                ykrwId: clickdata.value.id,  //移库任务id
                dryingMachineId: Bakeryequipment.value,   //烘焙设备id
                wareHouseId: clickdata.value.momWarehouseId.momWarehouseId,  //仓库ID
                ykrwmxId: item.ykrwmxId,   //移库任务明细id 
                reservoirAreaId: item.reservoirAreaId,  //库区id
                stoveLoadingNum: Number(item.Stoveloadingnumber),   //装炉量
                inventoryId: item.inventoryId,   //库存id
                positionId: item.Storagelocationid   //货位id
            })
        });
        await $post(`/api/dgmompt/dgmomgl/v1.0/baking/baking/doBaking`, datas)
        ElMessage({ message: '装炉成功', type: 'success' });
        window.history.back();
    } else if (e == 2) {
        for (let index = 0; index < tableData3.value.length; index++) {
            //    if(tableData3.value[index].id==inventorydetailData.id){
            //        ElMessage({message: '当前库存已装炉，不能重复装炉！',type: 'error'});return
            //    };
            if (tableData3.value[index].materialName != inventorydetailData.materialName) {
                ElMessage({ message: '焊条和焊剂不能同时装炉，请重新选择！', type: 'error' }); return
            };

        }

        if (!Bakeryequipment.value) {
            ElMessage({ message: '请选择烘焙设备', type: 'error' }); return
        }
        if (!inventorydetailData.id) {
            ElMessage({ message: '请选择需要装炉的数据', type: 'error' }); return
        }
        if (inventorydetailData.hasGrant == '1') {
            ElMessage({ message: '当前数据不能烘焙', type: 'error' }); return
        }
        // 库区ID 库区名称
        let [momReservoirAreaId, MomReservoirAreaName] = ['', '']
        Bakeryequipmentdata.value.forEach((item: any) => {
            if (Bakeryequipment.value == item.id) {
                momReservoirAreaId = item.momReservoirAreaId.momReservoirAreaId
                MomReservoirAreaName = item.momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName
            }
        })
        reservoirAreaId.value = momReservoirAreaId
        momReservoirAreaId_MomReservoirAreaName.value = MomReservoirAreaName
        get_WarehouseData(momReservoirAreaId)   //执行装炉弹窗获取库位货位下拉选择的接口
        dialogVisible.value = true          //打开装炉弹窗
    } else {
        ElMessageBox.confirm('确定要删除吗？', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
        }).then(() => {
            tableData3.value.splice(index, 1)
        }).catch(() => { });
    }
}

/* 4.功能按钮函数 */

</script>
<style scoped>
.back1 {
    background-color: #c8e1fa;
}

.back2 {
    background-color: #eee7cf;
}

.back3 {
    background-color: #d2fac8;
}

.dialogVisible_view {
    width: 100%;
    display: flex;
    align-items: center;
    padding-bottom: 15px;
    font-size: 16px;
}

.titleview {
    width: 94%;
    display: flex;
    align-items: center;
    justify-content: space-between;
    border-bottom: 1px solid #e5e2e2;
    margin: auto;
    font-size: 16px;
    font-weight: 600;
    padding: 10px 0;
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
    font-size: 14px;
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

.button_bottom>button {
    height: 35px;
    width: 25%
}

.button_bottom {
    position: fixed;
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