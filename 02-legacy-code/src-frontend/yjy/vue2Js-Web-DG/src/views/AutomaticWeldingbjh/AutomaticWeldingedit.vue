<template>
    <div id="dialogjhedit">
        <el-dialog title="下发自动焊班计划" top="30px" :visible.sync="dialogVisible" :close-on-click-modal="false" width="90%"
            :before-close="handleClose">
            <div v-loading="loading2">
                <!-- :rules="rules" -->
                <el-form size="mini" :inline="true" ref="ruleForm" :model="modelform">
                    <el-form-item label="设备" prop="workgroupid">
                        <el-select clearable placeholder="设备" v-model="modelform.workgroupid">
                            <el-option v-for="item in BzList" :label="item.momequipmentname" :value="item.id"
                                :key="item.id">
                            </el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item label="开始日期" prop="enddatestr">
                        <el-date-picker value-format="yyyy-MM-dd" v-model="modelform.enddatestr" type="date"
                            placeholder="开始日期">
                        </el-date-picker>
                    </el-form-item>
                    <el-form-item label="类型" prop="leixing">
                        <el-select clearable placeholder="类型" v-model="modelform.leixing">
                            <el-option label="次大屏" value="0"></el-option>
                            <el-option label="小屏" value="1"></el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item>
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            @click="edit_click">批量修改</button>

                    </el-form-item>
                </el-form>
                <div style="display: flex;">
                    <div style="height: 67vh;overflow: auto;width: 17%;">
                        <div :class="activeName == index ? 'actitle' : 'tabtitle'" v-for="(item, index) in tableData"
                            @click="handleClick(index)" :key="index">{{ item.title }}</div>
                        <!-- <el-tabs v-model="activeName" :tab-position="tabPosition" @tab-click="handleClick" style="height: 67vh;overflow: auto;">
                            <el-tab-pane v-for="(item, index) in tableData" :key="index" :label="item.title"
                                :name="item.title"></el-tab-pane>
                    </el-tabs> -->
                    </div>
                    <div style="width: 88%;" v-if="tab_index >= 0">
                        <!-- :rowKey="getRowKey" -->
                        <VTable :isBorder="true" isType="selection" height="64vh" :rowKey="getRowKey"
                            :reserveselection="true" ref="multipleTableRef" :loading="loading" :columns="columns"
                            :table-data="tableData[tab_index]?.dgmomcomponentbatchorderlist || []"
                            @selection-change="handleSelectionChanges">
                            <template slot="type" slot-scope="{row}">
                                <el-tag v-if="row.type == '已全部下发'" type="success" effect="dark">已全部下发</el-tag>
                                <el-tag v-else-if="row.type == '部分下发'" type="" effect="dark">部分下发</el-tag>
                                <el-tag v-else type="warning" effect="dark">未下发</el-tag>
                            </template>
                            <template slot="begindate" slot-scope="{row}">
                                <el-date-picker value-format="yyyy-MM-dd" :disabled="row.selectdisable"
                                    style="width: 140px;" v-model="row.begindate" type="date" placeholder="开始日期">
                                </el-date-picker>
                            </template>
                            <template slot="devicetypeid" slot-scope="{row}">
                                <el-select clearable placeholder="设备" :disabled="row.selectdisable"
                                    v-model="row.devicetypeid">
                                    <el-option v-for="item in BzList" :label="item.momequipmentname" :key="item.id"
                                        :value="item.id">
                                    </el-option>
                                </el-select>
                            </template>
                            <template slot="bcxfnuber" slot-scope="{row}">
                                <el-input :disabled="row.selectdisable" clearable placeholder="本次下发量"
                                    style="width: 100%" v-model="row.bcxfnuber"></el-input>
                            </template>
                        </VTable>
                    </div>
                </div>

                <div style="width:100%;display: flex;justify-content: center;">
                    <span slot="footer" class="dialog-footer">
                        <el-button class="btn bgcolor" :loading="xfloading" v-preventReClick
                            @click="JHPF_click">下发计划</el-button>
                        <el-button class="btn" @click="handleClose">取 消</el-button>
                    </span>
                </div>
            </div>
        </el-dialog>
        <!-- 物料库存信息 -->
        <modals ref="Materialinventory_modal" modal_title="物料库存信息" :button_show="true" save_title="确定下发"
            @cancellation="cancellation" top="4vh" modal_width="90%" @save="view_change">
            <el-form size="small" label-width="80px">
                <VTable :isBorder="true" :columns="Materialinventorycolumns" :margintop="margintop" height="65vh"
                    :table-data="MaterialinventoryData">
                    <template slot="LKKC" slot-scope="{row}">
                        <span>{{ row.LKKC==null?'立库无库存':row.LKKC }}</span>
                    </template>
                </VTable>
            </el-form>
        </modals>
    </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import modals from "@/components/modal/modal.vue";
import moment from 'moment';
export default {
    components: {
        VTable, modals
    },
    data() {
        return {
            tabPosition: 'left',
            columns: [
                // {
                //     label: "工号",
                //     prop: "momjobnumber",
                //     align: "center",
                //     width:'100px'
                // },


                {
                    label: "管屏图号",
                    prop: "drawing",
                    align: "center",
                    width: '120px'
                },
                {
                    label: "零件长度",
                    prop: "lengthnum",
                    align: "center",
                    width: '100px'
                },
                {
                    label: "类型",
                    prop: "ljlb",
                    align: "center",
                    width: '100px'
                },
                {
                    label: "拼屏形式",
                    prop: "ppxs",
                    align: "center",
                    width: '200px'
                },
                {
                    label: "接长形式",
                    prop: "jcxs",
                    align: "center",
                    width: '130'
                },
                // {
                //     label: "部件名称",
                //     prop: "mompartsdrawingname",
                //     align: "center",
                //     width:'140px',
                // },
                {
                    label: "派发班组",
                    prop: "momteamname",
                    align: "center",
                    width: '120px',
                },
                {
                    label: "设备",
                    prop: "devicetypeid",
                    align: "center",
                    width: '150px',
                    slot: 'devicetypeid'
                },
                {
                    label: "计划数",
                    prop: "qty",
                    width: '100px',
                    align: "center",
                }, {
                    label: "累计派发数",
                    prop: "momby8",
                    width: '100px',
                    align: "center",
                }
                , {
                    label: "班计划状态",
                    prop: "type",
                    width: '120px',
                    align: "center",
                    slot: 'type'
                },

                {
                    label: "计划开始日期",
                    prop: "begindate",
                    align: "center",
                    width: '200px',
                    slot: 'begindate'
                },
                {
                    label: "本次下发数量",
                    prop: "bcxfnuber",
                    align: "center",
                    width: '140px',
                    slot: 'bcxfnuber'
                },
                {
                    label: "计划完成日期",
                    prop: "enddatestr",
                    align: "center",
                    width: '150px',
                },
                {
                    label: "层级码",
                    prop: "momlevelcodecj",
                    align: "left",
                    width: '140px'
                }
            ],
            loading2: false,
            tab_index: '-1',
            MaterialinventoryData: [], //物料信息弹窗列表
            // 物料库存信息弹窗
            Materialinventorycolumns: [
                {
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                }, {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                }, {
                    label: "材质",
                    prop: "material",
                    align: "center",
                }, {
                    label: "规格",
                    prop: "specification",
                    align: "center",
                }, {
                    label: "长度",
                    prop: "lengthnum",
                    align: "center",
                }, {
                    label: "数量",
                    prop: "qty",
                    align: "center",
                }, {
                    label: "接长形式",
                    prop: "jcxs",
                    align: "center",
                }, {
                    label: "库存",
                    prop: "LKKC",
                    slot:'LKKC',
                    align: "center",
                },
            ],
            tableData: [{
                dgmomcomponentbatchorderlist: []
            }],  //tab切换数据
            tableData1: [],//懒加载数据
            Childleveldata: [],   //存储懒加载二级数据
            activeName: 0,
            loading: false,
            xfloading: false,
            dialogVisible: false,
            modelform: { enddatestr: '', workgroupid: '', leixing: '' },
            rules: {
                enddatestr: [
                    { required: true, message: '请选择计划完成日期', trigger: 'change' }
                ],
                workgroupid: [
                    { required: true, message: '请选择班组', trigger: 'change' }
                ],
            },
            multipleSelection: [],
            BzList: [],
            Selectdata: [],
            tablejson: '',   //json
            margintop: "20",
        };
    },
    created() {

    },

    methods: {
        // 提交给李江
        async saveZKData() {
            let datas = {
                materialsData: [],
                momconversionseq1: true
            }
            this.MaterialinventoryData.forEach(item => {
                datas.materialsData.push({
                    "id": "",//(非必填)
                    "momcompdrawno": "",   //零件图号(非必填)
                    "momconverqty": 0,        // 转跨数量(非必填)
                    "momconversionseq1": "自动焊",//工序(根据计划写)
                    "momform": item.jcxs,//接长形式
                    "momhasconverqty": 0,//已转跨数量(非必填)
                    "momjobnumber": item.momjobnumber,//工号
                    "momleftchamfer": "",//左倒角(非必填)
                    "momlength": item.lengthnum,//长度
                    "mommaterial": item.material,//材质
                    "mompartdrawno": item.mompartsdrawingnumber,//部件图号
                    "momprocess": "",//工序(非必填)
                    "momrightchamfer": "",//右倒角(非必填)
                    "momspecifications": item.specification,//规格
                    "momstockqty": 0,//库存量(非必填)
                    "momunconverqty": 0,//待转跨量(非必填)
                    "qty": 0,//需求量
                })
            })
            this.$Loading.service();
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/turnOverTask/saveZKData', datas)
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
                    this.$message({ message: res.info, type: 'success' });
                    // this.$nextTick(() => {
                    //     this.$refs.multipleTableRef.$refs.multipleTable.clearSelection()
                    // })
                    // this.modelform = { enddatestr: '', workgroupid: '' },
                    // this.multipleSelection = []
                    // this.$refs.Materialinventory_modal.handchange(false)
                    setTimeout(() => {
                        this.init(this.tablejson)
                    }, 500);
            }else{
                    this.$message({ type: 'error', message: res.info || '后端接口异常，请联系管理员！' });
            }
   
        },
        // 执行自动焊下发接口
       async get_execute(){
          this.$Loading.service();
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/makeCdpAndXpClassPlan',
                this.multipleSelection
            )
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close(); });
            
            if (res.code == 200) {
                
                setTimeout(() => {
                    // this.saveZKData()
                    this.handleClose(1)
                    // this.init(this.tablejson)
                }, 200);
            } else {
                this.$message({
                    message: res.msg,
                    type: 'error'
                });
            }
        },
        // 确认下发
        async view_change() {
            this.get_execute();return
            if(this.MaterialinventoryData.length==0){
                this.$message({message: '暂无可下发的数据!',type: 'error'});return
            }
            let [kclist]=[[]]
            this.MaterialinventoryData.forEach((item,index)=>{
                if(item.LKKC==null||item.LKKC<item.lengthnum){
                    kclist.push(index+1)
                }
            })
            if(kclist.length>0){
                 this.$confirm('物料库存信息列表第'+kclist[0]+'条数据库存不足，是否继续下发？', '温馨提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                    }).then(() => {
                        this.get_execute()
                    }).catch(() => { });
            }else{
                this.get_execute()
            }
          
        },
        // 查看物料库存信息弹窗取消
        cancellation(e) {
            this.$refs.Materialinventory_modal.handchange(false);
            this.MaterialinventoryData = []
        },
        // 跨分页选择功能 获取id
        getRowKey(row) {
            return row.id;
        },
        // tab切换事件
        handleClick(e) {
            this.activeName = e
            this.tab_index = e
        },
        // 批量修改
        async Batchmodification(arrlist) {
            this.loading2 = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/updateComponentBatchOrderList', arrlist)
            this.loading2 = false
            //    console.log('修改',res)
            if (res.code == 200) {
                this.modelform.enddatestr = ''
                this.modelform.workgroupid = ''
                this.$message({ message: '数据修改成功!', type: 'success' });
            }
        },
        // 列表选择班组
        workgroupid_change(row) {
            let arrlist = [row]
            this.Batchmodification(arrlist)
        },
        // 列表选择计划完成时间
        enddatestr_change(row) {
            if (row.enddatestr) {
                let arrlist = [row]
                this.Batchmodification(arrlist)
            }
        },
        setChildren(children, type) {
            // 编辑多个子层级
            children.map(j => {
                this.toggleSelection(j, type)
                if (j.children) {
                    this.setChildren(j.children, type)
                }
            })
        },
        // 选中父节点时，子节点一起选中取消
        select(selection, row) {
            const hasSelect = selection.some(el => {
                return row.id === el.id
            })
            if (hasSelect) {
                if (row.children) {
                    // 解决子组件没有被勾选到
                    this.setChildren(row.children, true)
                }
            } else {
                if (row.children) {
                    this.setChildren(row.children, false)
                }
            }
        },
        toggleSelection(row, select) {
            if (row) {
                this.$nextTick(() => {
                    this.$refs.multipleTable &&
                        this.$refs.multipleTable.toggleRowSelection(row, select)
                })
            }
        },
        // 选择全部
        selectAll(selection) {
            // tabledata第一层只要有在selection里面就是全选
            const isSelect = selection.some(el => {
                const tableDataIds = this.tableData1.map(j => j.id)
                return tableDataIds.includes(el.id)
            })
            // tableDate第一层只要有不在selection里面就是全不选
            const isCancel = !this.tableData1.every(el => {
                const selectIds = selection.map(j => j.id)
                return selectIds.includes(el.id)
            })
            if (isSelect) {
                selection.map(el => {
                    if (el.children) {
                        // 解决子组件没有被勾选到
                        this.setChildren(el.children, true)
                    }
                })
            }
            if (isCancel) {
                this.tableData1.map(el => {
                    if (el.children) {
                        // 解决子组件没有被勾选到
                        this.setChildren(el.children, false)
                    }
                })
            }
        },
        // 右下角列表懒加载
        async load(tree, treeNode, resolve) {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findCdpAndXpOrderList', {
                componentorderid: tree.componentorderid,
                compname: tree.compname
            })
            if (res.code == 200) {
                if (res.data.length > 0) {
                    res.data.forEach(item => {
                        item.hasChildren = item.haschildren,
                            item.ids = this.generateUUID()
                    })
                }
                resolve(res.data)
                this.setNewRowData(tree, res.data)
            } else {
                resolve([])
                this.setNewRowData(tree, [])
            }

        },
        setNewRowData(row, loadData) {
            row.children = loadData
        },
        // 表头样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 900;background-color:#F0F0F1;font-size:15px";
            } else {
                return "color:rgba(0, 0, 0, .65);font-size:14px";
            }
        },
        // 生成uuid唯一标识
        generateUUID() {
            let timestamp = new Date().getTime();
            const uuid = 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, function (c) {
                const r = (timestamp + Math.random() * 16) % 16 | 0;
                timestamp = Math.floor(timestamp / 16);
                return (c === 'x' ? r : (r & 0x3 | 0x8)).toString(16);
            });
            return uuid;
        },
        // 查询懒加载列表
        async handleRowClickGP(row) {
            this.loading2 = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findGpAndCdpAndXpOrderListFZ', row)
            // console.log('获取数据',res)
            this.tableData1 = []
            if (res.data.length > 0) {
                res.data.forEach(item => {
                    item.title = item.drawing + '/' + item.batchno
                    item.dgmomcomponentbatchorderlist.forEach(items => {
                        if (!items.momby8 || items.momby8 == 0) {
                            items.type = '未下发'
                            items.selectdisable = false
                        } else if (items.qty == items.momby8) {
                            items.selectdisable = true
                            items.type = '已全部下发'
                        } else if (items.qty > items.momby8) {
                            items.selectdisable = false
                            items.type = '部分下发'
                        }
                        if (items.type == '部分下发' || items.type == '未下发') {
                            if (items.ljlb == '次大屏' && items.momlevelcodecj.length == 12) {
                                items.selectdisable = true
                            }
                        }
                        if (items.ljlb == '次大屏') {
                            items.bcxfnuber = 1
                        }
                        if (items.ljlb == '小屏') {
                            items.bcxfnuber = Number(items.qty) - Number(items.momby8)
                        }
                    })
                    item.dgmomcomponentbatchorderlist.sort((a, b) => {
                        return a.momlevelcodecj - b.momlevelcodecj
                    })
                })
            }
            this.tab_index = '0',
                this.tableData = res.data
            this.activeName = 0
            this.loading2 = false
        },
        // 获取物料库存数据
        async get_MaterialinventoryData() {
            this.$Loading.service();
            let ids = []
            this.multipleSelection.forEach(item => {
                ids.push(item.id)
            })
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/zTxpWlXq', {
                id: ids.join(',')
            })
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close(); });
                if (res.code == 200) {
                    this.MaterialinventoryData=res.data
                } else {
                    this.MaterialinventoryData = [];
                    this.$message({ type: 'error', message: res.msg || '后端接口异常，请联系管理员！' });
                }
        },

        async getbzdata() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findSBTZ', {
            })
            this.BzList = res.data
        },
        // async handleRowClick(row) {
        //     this.$refs.multipleTable.toggleRowSelection(row);//行点击选中
        // },
        edit_click() {
            if (!this.modelform.workgroupid) {
                this.$message({ message: '请选择设备', type: 'error' }); return
            }
            if (!this.modelform.enddatestr) {
                this.$message({ message: '请选择开始日期', type: 'error' }); return
            }
            if (!this.modelform.leixing) {
                this.$message({ message: '请选择类型', type: 'error' }); return
            }
            this.someEdit()
        },
        someEdit() {
            if (this.tableData.length == 0) {
                return this.$message({
                    message: '暂无可修改的数据',
                    type: 'warning'
                });
            }
            //   this.multipleSelection.forEach(item1=> {
            this.tableData.forEach(item2 => {
                item2.dgmomcomponentbatchorderlist.forEach(item3 => {

                    if (item3.selectdisable == false) {
                        if (this.modelform.leixing == 0) {
                            if (item3.ljlb === '次大屏') {
                                this.$nextTick(() => {
                                    this.$refs.multipleTableRef.$refs.multipleTable.toggleRowSelection(item3, true)
                                })
                                item3.begindate = this.modelform.enddatestr
                                item3.devicetypeid = this.modelform.workgroupid
                            }
                        }
                        if (this.modelform.leixing == 1) {
                            if (item3.ljlb === '小屏') {
                                this.$nextTick(() => {
                                    this.$refs.multipleTableRef.$refs.multipleTable.toggleRowSelection(item3, true)
                                })
                                item3.begindate = this.modelform.enddatestr
                                item3.devicetypeid = this.modelform.workgroupid
                            }
                        }
                    }

                })
            })
            // })
            this.modelform.enddatestr = ''
            this.modelform.workgroupid = ''
            this.modelform.leixing = ''
        },
        async JHPF_click() {
            if (this.multipleSelection.length == 0) {
                this.$message({ message: '请选择数据！', type: 'error' }); return
            }
            
            for (let index = 0; index < this.multipleSelection.length; index++) {
                for (let index2 = 0; index2 < this.tableData.length; index2++) {
                    for (let index3 = 0; index3 < this.tableData[index2].dgmomcomponentbatchorderlist.length; index3++) {
                        if (this.multipleSelection[index].id == this.tableData[index2].dgmomcomponentbatchorderlist[index3].id) {
                            if (!this.tableData[index2].dgmomcomponentbatchorderlist[index3].begindate) {
                                this.$message({ message: '选中的数据包含开始日期未选择，请选择后再提交', type: 'error' }); return
                            }
                            if (!this.tableData[index2].dgmomcomponentbatchorderlist[index3].devicetypeid) {
                                this.$message({ message: '选中的数据包含设备未选择，请选择后再提交', type: 'error' }); return
                            }
                        }
                    }
                }

            }
            this.get_execute();return
             this.$refs.Materialinventory_modal.handchange(true)
            setTimeout(() => {
                this.get_MaterialinventoryData();
            }, 300);
        },
        // 初始化数据方法 父组件调用的方法
        init(table) {
            this.tablejson = table
            this.dialogVisible = true
            let tableData = JSON.parse(JSON.stringify(table))
            this.tableData = [],
            this.handleRowClickGP(tableData)
            this.getbzdata(this.tableData)

        },
        handleClose(e) {
            this.$nextTick(() => {
                this.$refs.multipleTableRef.$refs.multipleTable.clearSelection()
            })
            this.multipleSelection = []
            this.tableData1 = []
            this.modelform = { enddatestr: '', workgroupid: '' },
            this.dialogVisible = false
            this.xfloading = false
            this.$refs['ruleForm'].resetFields();
            this.$emit('search_click2',e)

        },
        // 获取选中的ids
        handleSelectionChanges(e) {
            this.multipleSelection = e
        },

    }
};
</script>
<style scoped lang="less">
.actitle {
    width: 100%;
    font-size: 15px;
    color: var(--color);
    padding: 7px 0;
    cursor: pointer;
    border-right: 2px solid var(--color);
}

.tabtitle {
    font-size: 15px;
    width: 100%;
    padding: 7px 0;
    cursor: pointer;
}

.MainHeader {
    display: flex;
    justify-content: space-between;
}

.el-form-item {
    padding: 0 18px;
}

.dataclass {
    padding: 10%;
}

.my-calendar,
.is-selected {
    height: 100%;
    overflow-y: auto;
}

.is-selected {
    background-color: #6daef0;
    color: #fff;
}

.select-range {
    background-color: #ebf1fc;
}

.el-calendar-table .el-calendar-day {
    padding: 0 !important;
}
</style>
