<template>
    <div v-loading="loading" class="fx-col" style="height: 100%;background-color: #fff">
        <main class="parent">
            <el-descriptions :column="2" class="minbox">
                <el-descriptions-item min-width="130px" label="工号:">{{ clickdata.momjobnumber }}</el-descriptions-item>
                <el-descriptions-item label="部件号:">{{ clickdata.mompartsdrawingnumber }}</el-descriptions-item>
                <el-descriptions-item label="零件号:">{{ clickdata.drawing }}</el-descriptions-item>
                <el-descriptions-item v-if="showtype != 2" label="累计完成进度:">{{ DGXdata.momby2 }}%</el-descriptions-item>
                <el-descriptions-item label="计划日期:">{{ clickdata.begindate ?
                    clickdata.begindate.substring(0, 10) : '' }}</el-descriptions-item>
                <el-descriptions-item label="班组:">{{ clickdata.momteamname }}</el-descriptions-item>

            </el-descriptions>
            <!-- 卡片列表 -->
            <div>
                <div v-if="showtype != 2" style="height: 40vh;overflow: auto;padding:10px 0">
                    <div :class="item.check ? 'listdataviewac' : 'listdataview'" v-for="(item, index) in listData"
                        @click="listData_change(index)" :key="index">
                        <div>序号：{{ item.processserialnumber }}</div>
                        <div>完成进度：{{ item.schedule }}%</div>
                        <div style="width: 100%;">工序编码：[{{ item.processno }}]</div>
                        <div style="width: 100%;">工序名称：{{ item.replacedStr }}</div>
                        <div class="listdataicon" style="width: 30px;">
                            <el-icon :size="20" v-if="item.check" color="#409efc">
                                <CircleCheckFilled />
                            </el-icon>
                            <el-icon :size="20" v-else color="#999">
                                <CircleCheck />
                            </el-icon>

                        </div>
                    </div>
                </div>
                <!-- <ListCard style="max-height:400px;overflow: scroll;" :Data="listData" :field-conf="fieldConf" :column=2
                    v-if="showtype != 2"></ListCard> -->
                <div v-else>
                    <el-tabs type="card" class="demo-tabs" v-model="tabsName">
                        <el-tab-pane label="未报工" name="first">
                        </el-tab-pane>
                        <el-tab-pane label="已完工" name="second">
                        </el-tab-pane>
                    </el-tabs>
                    <ListCard v-if="tabsName == 'second'" :Data="ybglistData" style="max-height:400px;overflow: scroll;"
                        @click-card="cardClickwg" :field-conf="fieldConf" :column=2>
                    </ListCard>
                    <ListCard v-if="tabsName == 'first'" :Data="wbglistData" style="max-height:400px;overflow: scroll;"
                        :card-class-name="cardClass" @click-card="cardClick" :field-conf="fieldConf" :column=2>
                    </ListCard>
                </div>
            </div>

            <!-- 任务分配 -->
            <div style="padding: 10px;background-color: #fff;padding-bottom: 100px;">
                <div style="display: flex;justify-content:space-between;padding-bottom: 10px;">
                    <h5> 任务完成分配</h5>
                    <div style="display: flex;">
                        <!-- <button class="btn  bgcolor" style="margin-right: 10px;" @click="generateZZP">生成在制品(临时)</button> -->
                        <button class="btn  bgcolor" @click="addtable">新增</button>
                    </div>
                </div>
                <el-row :gutter="10">
                    <el-col :span="24">
                        <el-input v-model="note" placeholder="备注" type="textarea"
                            style="width: 100%;margin-bottom: 10px;"></el-input>
                    </el-col>
                </el-row>
                <el-table border :data="tableData" style="width: 100%">
                    <el-table-column prop="momteamgroup" label="班组" width="120">
                        <template #default="scope">
                            <el-select clearable placeholder="班组" v-model="scope.row.momteamgroup"
                                @change="getPersonnel(scope)">
                                <el-option v-for="(item, index) in classlist" :key="index" :label="item.momteamname"
                                    :value="item.id">
                                </el-option>
                            </el-select>
                        </template>
                    </el-table-column>
                    <el-table-column prop="momemployeeid" label="姓名" width="110">
                        <template #default="scope">
                            <el-select clearable placeholder="人员" v-model="scope.row.momemployeeid">
                                <el-option v-for="(item, index) in scope.row.Personnellist" :key="index"
                                    :label="item.momusername" :value="item.momuserid">
                                </el-option>
                            </el-select>
                        </template>
                    </el-table-column>
                    <el-table-column prop="momby2" label="占比%" width="100">
                        <template #default="scope">
                            <el-input
                                oninput="if(!/^[0-9]+$/.test(value)) value=value.replace(/\D/g,'');if(value>100)value=100;if(value<0)value=null"
                                onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable
                                v-model="scope.row.momby2" type="number" min="1"></el-input>
                        </template>
                    </el-table-column>
                    <el-table-column prop="momby9" label="焊缝代码" width="100">
                        <template #default="scope">
                            <el-input v-model="scope.row.momby9"
                                oninput="value=value.replace(/[^\a-\z\A-\Z]/g,'')"></el-input>
                        </template>
                    </el-table-column>
                    <el-table-column prop="del" label="操作" width="85">
                        <template #default="scope">
                            <button class="btn  bgcolor" @click="deltable(scope.row.id)">删除</button>
                        </template>
                    </el-table-column>
                </el-table>
                <div v-if="showtype != 2">
                    <div style="display: flex;justify-content:space-between;padding:20px 0px 8px;">
                        <h5> 已完成明细</h5>
                    </div>
                    <el-table border :data="tableDatamx" style="width: 100%">
                        <el-table-column prop="processserialnumber" label="序号" width="60">
                        </el-table-column>
                        <el-table-column prop="momteamname" label="班组" width="100" />
                        <el-table-column prop="momusername" label="姓名" width="100" />
                        <el-table-column prop="momby2" label="占比" width="100">
                            <template #default="scope">
                                <span>{{ scope.row.momby2 }}%</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="momcreateeditcreatedontime" label="报工时间" width="160">
                        </el-table-column>
                        <el-table-column prop="momby9" label="焊缝代码" width="100">
                            <template #default="scope">
                                <span>{{ scope.row.momby9 }}</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="momby8" label="备注" width="160">
                        </el-table-column>

                    </el-table>

                </div>
            </div>
            <!-- 弹框 -->
            <el-dialog v-model="centerDialogVisible" title="报工明细" width="90%" center>
                <el-table v-loading="loadingdialog" border :data="PTGXtableDatamx"
                    style="width: 100%;overflow: scroll; height: 300px;">
                    <el-table-column prop="momteamname" label="班组" width="80" />
                    <el-table-column prop="momusername" label="姓名" width="70" />
                    <el-table-column prop="momby2" label="占比" width="60">
                        <template #default="scope">
                            <span>{{ scope.row.momby2 }}%</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="momcreateeditcreatedontime" label="报工时间">
                    </el-table-column>


                </el-table>
                <template #footer>
                    <span class="dialog-footer">
                        <el-button type="primary" @click="centerDialogVisible = false">
                            关闭
                        </el-button>
                    </span>
                </template>
            </el-dialog>
        </main>

        <div class="box">
            <button class="btn  bgcolor " style="width: 40%;height: 40px;margin-right: 20px;" @click="BG_click(1)"
                v-loading="loading">撤回</button>
            <button class="btn  bgcolor " style="width: 40%;height: 40px;" @click="BG_click(2)"
                v-loading="loading">报工</button>
        </div>
    </div>
</template>
<script setup lang="ts">
import { v4 } from 'uuid'
import { useRouter } from "vue-router";
import { ref, onMounted } from "vue";
import { $post } from '@/utils/request'
import { ElMessage } from 'element-plus'
const router = useRouter();
let clickdata: any = ref({});
let DGXdata: any = ref({});
let LoginInfo: any = ref({});
const note = ref('');
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
let loading = ref(false);
let centerDialogVisible = ref(false);
let loadingdialog = ref(false);
let showtype = ref(1);
let tabsName = ref('first');
// 卡片列表
let PTGXtableDatamx = ref<listType[]>([]);//卡片
let listData = ref<listType[]>([]);//卡片
let wbglistData = ref<listType[]>([]);//卡片
let ybglistData = ref<listType[]>([]);//卡片
let tableData = ref<listType[]>([]);//任务分配
let tableDatamx = ref<listType[]>([]);//已经完成明细
let classlist = ref<listType[]>([]);//班组下拉
let Personnellist = ref<listType[]>([]);//班组下拉

let fieldConf = [{//卡片显示字段
    label: '序号:',
    prop: 'processserialnumber',
}, {
    label: '完成进度:',
    prop: 'schedule',
    format: (val: string) => val + '%'
}
    // ,{
    //     label: '工序编码:',
    //     prop: 'processno',
    //     span: 2
    // }
    , {
    label: '工序名称:',
    prop: 'replacedStr',
    // html: (val: string, row: any) => `<span">${val} <span>:</span> ${row.processcontent}</span>`,
    span: 2
}]

onMounted(() => {
    clickdata.value = JSON.parse(history.state.params);
    findLoginPersonInfo()
    if (history.state.DGXdata == 2) {
        showtype.value = JSON.parse(history.state.DGXdata)
        DGXdata.value.momby2 = 0
        return
    }


    //获取上一页传过来的值
    DGXdata.value.momby2 = Number(DGXdata.value.momby2)
    DGXdata.value = JSON.parse(history.state.DGXdata);
    document.title = DGXdata.value.momprocessname
})
// 工序卡片点击事件
function listData_change(index: any) {
    listData.value[index].check = !listData.value[index].check
}
// 点击卡片
function cardClick(obj: any, index: any) {
    obj.cardClassstate = !obj.cardClassstate
}
async function cardClickwg(obj: any, index: any) {
    centerDialogVisible.value = true
    loadingdialog.value = true

    let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/findDispatchOrderReportWorkDetail111', {
        id: obj.id
    },)
    if (res.code == 200) {
        PTGXtableDatamx.value = res.data
        loadingdialog.value = false
    } else {
        loadingdialog.value = false
        loadingdialog.value = true
        ElMessage({
            message: res.msg,
            type: 'error',

        })
    }
}
function cardClass(item: any) {
    if (item.cardClassstate) {
        return 'green'
    }
    return ''
}
async function findLoginPersonInfo() {
    loading.value = true
    // 查询当前登录人的信息及班组信息
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/findLoginPersonInfo', {
    },)
    if (res.code == 200) {
        LoginInfo.value = res.data
    } else {
        ElMessage({
            message: res.msg,
            type: 'error',

        })
    }

    getLJlist()
}
// 生成在制品
async function generateZZP() {
    if (listData.value.length == 0) {
        return ElMessage({ message: '工序数据为空，不能生成!', type: 'error', })
    }
    loading.value = true;
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/generateZzp', {
        id: clickdata.value.id,
        qty: clickdata.value.qty,
        momclassesid: clickdata.value.workgroupid,
        dispatchOrderInfoList: JSON.parse(JSON.stringify(listData.value)),
        dgMomBgRecordsMxList: [],
    },)
    loading.value = false
    if (res.code == 200) {
        ElMessage({ message: res.msg, type: 'success', })
    } else {
        ElMessage({ message: res.msg, type: 'error', })
    }
}
//报工校验
async function BG_click(e: any) {//报工校验
    // dispatchOrderDetailReportWork
    if (tableData.value.length == 0) {
        return ElMessage({
            message: '无任务分配数据',
            type: 'error',
        })
    }

    let alljd = 0
    let err = ''
    let dgMomBgRecordsMxList = []
    dgMomBgRecordsMxList = tableData.value.map((item: any) => {
        if (!item.momteamgroup) {
            err = '班组未选择'
        }
        if (!item.momemployeeid) {
            err = '人员未选择'
        }
        if (!item.momby2 || item.momby2 == 0) {
            err = '工作占比必填且不为0'
        }
        alljd += Number(item.momby2)
        return {
            momteamgroup: item.momteamgroup,
            momemployeeid: item.momemployeeid,
            momby2: item.momby2,
            momby9: item.momby9,
            momby8: note.value,
        }
    })
    if (err) {
        return ElMessage({
            message: err,
            type: 'error',

        })
    }
    if (showtype.value == 2 && alljd != 100) {
        return ElMessage({
            message: '总工作必须为100%',
            type: 'error',

        })
    } else {
        // if (alljd + Number(DGXdata.value.momby2) > 100) {
        //     return ElMessage({
        //         message: '总工作占比超过100',
        //         type: 'error',

        //     })
        // }

    }
    const newListLength = new Set(tableData.value.map((item: any) => item.momemployeeid)).size;
    //根据选择人的id进行去重获取去重后的数组长度
    if (newListLength !== tableData.value.length) {
        return ElMessage({
            message: '人员选择不能重复',
            type: 'error',
        })
    }

    if (showtype.value == 2) {
        let datalist = wbglistData.value.filter((item: any) => {
            return item.cardClassstate
        })
        if (datalist.length == 0) {
            return ElMessage({ message: '未选择工序', type: 'error', })
        }
        loading.value = true
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/dispatchOrderDetailReportWorkPT', {
            id: clickdata.value.id,
            qty: clickdata.value.qty,
            // tubepanellv:sessionStorage.getItem('tubepanellv'),
            momclassesid: clickdata.value.workgroupid,
            dispatchOrderInfoList: JSON.parse(JSON.stringify(datalist)),
            dgMomBgRecordsMxList: dgMomBgRecordsMxList,
            // batchcomponentorderid:clickdata.value.batchcomponentorderid,
            // componentorderid:clickdata.value.componentorderid,
        },)
        if (res.code == 200) {
            loading.value = false
            router.back();
        } else {
            loading.value = false
            return ElMessage({
                message: res.msg,
                type: 'error',

            })
        }
    } else {
        const listDataarr: any[] = []
        listData.value.forEach((item:any) => {
            if (item.check) {
                listDataarr.push(item)
            }
        })
        // 1撤回  2报工流程
        if (e == 1) {
            if (listDataarr.length == 0) {
                ElMessage({ message: '请选择需要撤回的派工单！', type: 'error', }); return
            }
            for (let index = 0; index < listDataarr.length; index++) {
                const items = listDataarr[index];
                if (items.schedule == '0.0') {
                    return ElMessage({
                        message: '序号为【' + items.processserialnumber + '】的派工单未进行派工，无法进行撤回操作！',
                        type: 'error',
                    })
                }
            }
              loading.value = true
            let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/dispatchOrderDetailReportWorkCH', {
                // id: clickdata.value.id,
                dispatchOrderInfoList: listDataarr,
            },)
            if (res.code == 200) {
                tableData.value=[]
                loading.value = false
                ElMessage({message: res.msg,type: 'success',})
                setTimeout(() => {
                    getLJlist();  //更新派工单数据列表
                }, 300);
            } else {
                loading.value = false
                return ElMessage({
                    message: res.msg,
                    type: 'error',
                })
            }
            
        } else {
            if (listDataarr.length == 0) {
                ElMessage({ message: '请选择需要报工的工序！', type: 'error', }); return
            }
            let totalnum = 0
            tableData.value.forEach((item) => {
                totalnum += Number(item.momby2)
            })
            for (let index = 0; index < listData.value.length; index++) {
                if (listData.value[index].check) {
                    if (Number(listData.value[index].schedule) + totalnum > 100) {
                        ElMessage({ message: listData.value[index].replacedStr + '报工占比超出100%！', type: 'error', }); return
                    }
                }
            }
            loading.value = true
            let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/dispatchOrderDetailReportWork', {
                id: clickdata.value.id,
                tubepanellv: sessionStorage.getItem('tubepanellv'),
                qty: clickdata.value.qty,
                momclassesid: clickdata.value.workgroupid,
                dispatchOrderInfoList: listDataarr,
                dgMomBgRecordsMxList: dgMomBgRecordsMxList,
                // batchcomponentorderid:clickdata.value.batchcomponentorderid,
                // componentorderid:clickdata.value.componentorderid,
            },)
            if (res.code == 200) {
                loading.value = false
                router.back();
            } else {
                loading.value = false
                return ElMessage({
                    message: res.msg,
                    type: 'error',
                })
            }
        }

    }

}

// 任务分配加数据
function addtable() {
    let newUuid = v4()
    tableData.value.push({ id: newUuid, Personnellist: Personnellist.value, momteamgroup: LoginInfo.value.teamid, momemployeeid: LoginInfo.value.userid, momby2: '', momby9: '' })
    let averagelist: any = average(100 - DGXdata.value.momby2, tableData.value.length)
    tableData.value.map((item: any, index: any) => {
        item.momby2 = averagelist[index]
    })
}
//任务分配删除数据
function deltable(id: string) {
    tableData.value = tableData.value.filter((item: any) => {
        return item.id !== id
    })
    let averagelist: any = average(100 - DGXdata.value.momby2, tableData.value.length)
    tableData.value.map((item: any, index: any) => {
        item.momby2 = averagelist[index]
    })
}

function average(total: any, pageid: any): any {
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
        // psize = Math.ceil(total/pageid); //向上取整
    }
    return parr;
}

//获取初始数据，班组和卡片数据
async function getLJlist() {
    loading.value = true
    if (showtype.value != 2) {
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryDispatchOrderListAndSchedule', {
            id: clickdata.value.id,
            dprcessid: DGXdata.value.id
        },)
        if (res.code == 200) {
            // let replacedStr='[]'
            if (res.data.length > 0) {
                res.data.forEach((item: any) => {
                    item.check = false;
                    item.regex = new RegExp(`${item.processno}`, "g");
                    item.replacedStr1 = item.processname.replace(item.regex, "");
                    item.replacedStr = item.replacedStr1.replace(/\[|\]/g, "");
                    item.processname2 = item.replacedStr.split(" ")
                    item.replacedStr = item.processname2[0];
                })
            }
            listData.value = res.data
        } else {
            ElMessage({
                message: res.msg,
                type: 'error',
            })
        }
    } else {
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryDispatchOrderListAndSchedule111', {
            id: clickdata.value.id,
            tubepanellv: clickdata.value.tubepanellv,
            orderstatus: 2
        },)
        let res1 = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryDispatchOrderListAndSchedule111', {
            id: clickdata.value.id,
            tubepanellv: clickdata.value.tubepanellv,
            orderstatus: 0
        },)
        if (res1.code == 200) {
            console.log(res1.data)
            ybglistData.value = res.data
        } else {
            ElMessage({
                message: res1.msg,
                type: 'error',
            })
        }
        if (res.code == 200) {
            wbglistData.value = res1.data
            wbglistData.value.map((item: any) => {
                item.cardClassstate = true
            })
        } else {
            ElMessage({
                message: res.msg,
                type: 'error',
            })
        }
    }

    //获取班组下拉
    let res1 = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryBzList', {
        id: clickdata.value.id
    },)
    if (res1.code == 200) {
        classlist.value = res1.data
    } else {
        ElMessage({
            message: res1.msg,
            type: 'error',
        })
    }

    //获取人员下拉
    if (LoginInfo.value.teamid) {
        let res2 = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryTeamGroupPersonnel', {
            id: LoginInfo.value.teamid
        },)
        if (res2.code == 200) {
            Personnellist.value = res2.data
        } else {
            ElMessage({
                message: res2.msg,
                type: 'error',
            })
        }
    }


    //获取报工记录
    if (showtype.value != 2) {
        let res3 = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/findDispatchOrderReportWorkDetail', {
            id: clickdata.value.id,
            dprcessid: DGXdata.value.id
        },)
        if (res3.code == 200) {
            tableDatamx.value = res3.data
        } else {
            ElMessage({
                message: res3.msg,
                type: 'error',
            })
        }
    }
    addtable()
    loading.value = false
}

//根据选择的班组查询对应的人员
async function getPersonnel(scope: any) {
    //首先清空选择的人
    tableData.value[scope.$index].Personnellist = []
    tableData.value[scope.$index].momemployeeid = ''
    if (!scope.row.momteamgroup) {
        return null
    }

    let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryTeamGroupPersonnel', {
        id: scope.row.momteamgroup
    },)
    if (res.code == 200) {
        tableData.value[scope.$index].Personnellist = res.data
    } else {
        tableData.value[scope.$index].Personnellist = []
        ElMessage({
            message: res.msg,
            type: 'error',
        })
    }

}

</script>
<style scoped>
.listdataicon {
    position: absolute;
    right: 0;
    top: 10;
}

.listdataview>div,
.listdataviewac>div {
    width: 50%;
    text-align: left;
    display: flex;
    padding-bottom: 12px;
}

.listdataviewac {
    position: relative;
    width: 96%;
    margin: auto;
    border: 1px solid #d8d7d7;
    background-color: #bbd2ebec;
    box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
    padding: 12px 12px 0 12px;
    border-radius: 10px;
    margin-bottom: 10px;
    display: flex;
    flex-wrap: wrap;
    font-size: 15px;
}

.listdataview {
    position: relative;
    width: 96%;
    margin: auto;
    border: 1px solid #d8d7d7;
    box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
    padding: 12px 12px 0 12px;
    border-radius: 10px;
    margin-bottom: 10px;
    display: flex;
    flex-wrap: wrap;
    font-size: 15px;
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