<template>
    <div id="dialogjhedit">
        <el-dialog :title="title" top="30px" :visible.sync="dialogVisible" :close-on-click-modal="false" width="92%"
            :before-close="handleClose">
            <div v-loading="loading2">
                <el-form size="mini" :inline="true" :rules="rules" ref="ruleForm" :model="modelform">
                    <!-- <el-form-item label="班组" prop="workgroupid">
                        <el-select clearable placeholder="班组" v-model="modelform.workgroupid">
                            <el-option v-for="item in BzList" :label="item.momteamname" :value="item.id" :key="item.id">
                            </el-option>
                        </el-select>
                    </el-form-item> -->
                    <el-form-item label="完成日期" prop="enddatestr">
                        <el-date-picker value-format="yyyy-MM-dd" v-model="modelform.enddatestr" type="date"
                            placeholder="完成日期">
                        </el-date-picker>
                    </el-form-item>
                    <el-form-item>
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            @click="edit_click">批量修改</button>

                    </el-form-item>
                </el-form>
                <!-- <div class="fx-b-c">
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>自动焊计划</h4>
                    </div>
                </div> -->
                <!-- <div>
                    <el-tabs v-model="activeName" @tab-click="handleClick">
                        <el-tab-pane v-for="(item, index) in tableData" :key="index" :label="item.title"
                            :name="item.title"></el-tab-pane>
                    </el-tabs>
                    <el-table :data="tableData1" :select-on-indeterminate="true"  @row-click="handleRowClick"
                        @selection-change="handleSelectionChange" @select="select" @select-all="selectAll"
                        :cell-style="{ padding: '6px 0', 'font-size': '14px' }" style="width: 100%" row-key="ids"
                        height="58vh" border lazy :load="load" ref="multipleTable"
                        :tree-props="{ children: 'children', hasChildren: 'hasChildren' }"
                        :header-cell-style="tableHeaderColor"> 
                        <el-table-column width="50" align="center" :selectable="checkSelectSet" type="selection" />
                        <el-table-column type="index" align="center" label="序号" width="60"></el-table-column>
                        <el-table-column prop="compname" align="center" label="管屏名称" width="240"></el-table-column>
                        <el-table-column prop="cdpandxpstaue" align="center" label="编制状态" width="90">
                            <template  slot-scope="{row}">
                                <el-tag v-if="row.cdpandxpstaue == '1'" type="success" effect="dark">已编制</el-tag>
                                <el-tag v-else-if="row.cdpandxpstaue == '2'" type="" effect="dark">部分编制</el-tag>
                                <el-tag v-else type="warning" effect="dark">未编制</el-tag>
                            </template>
                           
                        </el-table-column>
                        <el-table-column prop="drawing" align="center" label="管屏图号" width="120"></el-table-column>
                        <el-table-column prop="lengthnum" align="center" label="长度" width="90"></el-table-column>
                        <el-table-column prop="batchno" align="center" label="批次号" width="90"></el-table-column>
                        <el-table-column prop="ppxs" align="center" label="拼屏形式"></el-table-column>
                        <el-table-column prop="qty" align="center" label="屏数" width="90"></el-table-column>
                        <el-table-column prop="finishqty" align="center" label="完成数量" width="90"></el-table-column>
                        <el-table-column prop="workgroupid" align="center" label="班组">
                            <template slot-scope="{row}">
                                <el-select  placeholder="班组" filterable :disabled="row.cdpandxpstaue!=0" v-model="row.workgroupid"
                                    @change="workgroupid_change(row)">
                                    <el-option v-for="item in BzList" :label="item.momteamname" :key="item.id"
                                        :value="item.id">
                                    </el-option>
                                </el-select>
                            </template>
                        </el-table-column>
                        <el-table-column prop="enddatestr" align="center" label="计划完成时间">
                            <template slot-scope="{row}">
                                <el-date-picker value-format="yyyy-MM-dd" :disabled="row.cdpandxpstaue!=0" @change="enddatestr_change(row)" style="width: 100%;" v-model="row.enddatestr"
                                    type="date" placeholder="完成日期">
                                </el-date-picker>
                            </template>
                        </el-table-column>
                    </el-table>
                </div> -->
                <VTable :isBorder="true" isType="selection" height="66vh" :loading="loading" :columns="columns" :table-data="tableData"
                @row-click="handleRowClick" @selection-change="handleSelectionChange">
                <template slot="enddatestr" slot-scope="{row}">
                    <el-date-picker value-format="yyyy-MM-dd" style="width: 140px;" v-model="row.enddatestr" type="date"
                        placeholder="完成日期">
                    </el-date-picker>
                </template>
                <!-- <template slot="workgroupid" slot-scope="{row}">
                    <el-select clearable placeholder="班组" v-model="row.workgroupid">
                        <el-option v-for="item in BzList" :label="item.momteamname" :key="item.id" :value="item.id">
                        </el-option>
                    </el-select>
                </template> -->
            </VTable>
                <div style="width:100%;display: flex;justify-content: center;">
                    <span slot="footer" class="dialog-footer">
                        <el-button class="btn bgcolor" :loading="xfloading" v-preventReClick
                        @click="JHPF_click">计划派发</el-button>
                        <el-button class="btn" @click="handleClose">取 消</el-button>
                    </span>
                </div>
            </div>
        </el-dialog>
    </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import moment from 'moment';
export default {

    components: {
        VTable,
    },
    data() {
        return {
            columns: [
                {
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                },
                {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                },
                {
                    label: "管屏名称",
                    prop: "compname",
                    align: "center",
                }, {
                    label: "管屏图号",
                    prop: "drawing",
                    align: "center",
                },
                // {
                //     label: "总屏数",
                //     prop: "assemblyPlanStatus",
                //     align: "center",
                //     with: '100px',
                // },
                // {
                //     label: "派发量",
                //     prop: "assemblyPlanStatus",
                //     align: "center",
                //     with: '100px',
                // },
                // {
                //     label: "派发班组",
                //     prop: "workgroupid",
                //     align: "center",
                //     slot: 'workgroupid'
                // },
                {
                    label: "计划完成日期",
                    prop: "enddatestr",
                    align: "center",
                    with: '200px',
                    slot: 'enddatestr'
                },
            ],
            loading2: false,
            tableData: [],  //tab切换数据
            tableData1: [],//懒加载数据
            Childleveldata: [],   //存储懒加载二级数据
            activeName: '',
            loading: false,
            xfloading: false,
            dialogVisible: false,
            modelform: { enddatestr: '', workgroupid: '' },
            rules: {
                enddatestr: [
                    { required: true, message: '请选择计划完成日期', trigger: 'change' }
                ],
                // workgroupid: [
                //     { required: true, message: '请选择班组', trigger: 'change' }
                // ],
            },
            multipleSelection: [],
            BzList: [],
            Selectdata: [],
            types:'',   //A B
            title:'',  //弹窗标题
            chongfa:'', //重发的时候有值
        };
    },
    created() {

    },

    methods: {
        checkSelectSet(row){
            //row 就是每行的数据
        // let data = this.tableData1 //这是多选按钮保存的数据
        //return : false  就是禁用
        //return : true  不禁用
        return row.cdpandxpstaue != 0?false:true
        // return data.findIndex(item => row.cdpandxpstaue != 0 ) === -1
        },
        // 批量修改
        async Batchmodification(arrlist,e) {
            this.loading2 = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/updateComponentBatchOrderList', arrlist)
            this.loading2 = false
           if(res.code==200){
               this.modelform.enddatestr=''
               this.modelform.workgroupid=''
               this.$message({ message: '数据修改成功!',type: 'success'});
               this.multipleSelection.forEach(item=>{
                item.cdpandxpstaue=1
                if (item.cdpandxpstaue==1) {
                    this.$refs.multipleTable.toggleRowSelection(item, false);
                }
                this.$refs.multipleTable.clearSelection()
                });return
           }
        },
        // 列表选择班组
        async workgroupid_change(row) {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/updateComponentBatchOrderList', [row])
           if(res.code==200){
              if(row.workgroupid&&row.enddatestr){
                    return row.cdpandxpstaue=1
              }
           }
           return row.cdpandxpstaue=1
        },
        // 列表选择计划完成时间
        async enddatestr_change(row){
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/updateComponentBatchOrderList', [row])
           if(res.code==200){
              if(row.workgroupid&&row.enddatestr){
                    return row.cdpandxpstaue=1
              }
           }
           return row.cdpandxpstaue=1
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
            // // tabledata第一层只要有在selection里面就是全选
            // const isSelect = selection.some(el => {
            //     const tableDataIds = this.tableData1.map(j => j.id)
            //     return tableDataIds.includes(el.id)
            // })
            // // tableDate第一层只要有不在selection里面就是全不选
            // const isCancel = !this.tableData1.every(el => {
            //     const selectIds = selection.map(j => j.id)
            //     return selectIds.includes(el.id)
            // })
            // if (isSelect) {
            //     selection.map(el => {
            //         if (el.children) {
            //             // 解决子组件没有被勾选到
            //             this.setChildren(el.children, true)
            //         }
            //     })
            // }
            // if (isCancel) {
            //     this.tableData1.map(el => {
            //         if (el.children) {
            //             // 解决子组件没有被勾选到
            //             this.setChildren(el.children, false)
            //         }
            //     })
            // }
        },
        // 右下角列表懒加载
        async load(tree, treeNode, resolve) {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findCdpAndXpOrderList', {
                componentorderid: tree.componentorderid,
                compname: tree.compname,
                momlevelcodecj:tree.momlevelcodecj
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
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findCdpAndXpOrderList', {
                componentorderid: row.componentorderid,
                compname: row.compname,
                momlevelcodecj:row.momlevelcodecj
            })
            this.tableData1 = []
            if (res.data.length > 0) {
                res.data.forEach(item => {
                    item.hasChildren = item.haschildren
                    item.ids = this.generateUUID()
                })
            }
            this.tableData1 = res.data
            this.loading2 = false
        },
        // tab切换事件
        handleClick(e) {
            this.tableData1 = []
            this.handleRowClickGP(this.tableData[e.index])
        },
        async getbzdata() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryBzList', {
            })
            this.BzList = res.data

        },
        async handleRowClick(row) {
            // if(row.cdpandxpstaue==0){
                this.$refs.multipleTable.toggleRowSelection(row);//行点击选中
            // }
            
        },
        edit_click() {
            this.$refs['ruleForm'].validate((valid) => {
                if (valid) {
                    this.someEdit()
                } else {
                    return false;
                }
            });
        },
        someEdit() {
            if (this.multipleSelection.length == 0) {
                return this.$message({
                    message: '未选择修改数据',
                    type: 'warning'
                });
            }
            this.multipleSelection.forEach(item => {
                item.enddatestr = this.modelform.enddatestr
                item.workgroupid = this.modelform.workgroupid
            })
            // this.Batchmodification(this.multipleSelection)
        },
        async JHPF_click() {
            let flag = ''
            let data = this.tableData.map(item => {
                if (!item.enddatestr) {
                    flag = '计划日期未选择'
                }
                // if (!item.workgroupid) {
                //     flag = '班组未选择'
                // }
                return {
                    componentorderid: item.componentorderid,
                    enddatestr: item.enddatestr,
                    workgroupid: item.workgroupid,
                    partorderplanid: item.partorderplanid,
                    drawing: item.drawing,
                    id: item.id,
                    momlevelcodecj:item.momlevelcodecj,
                    momby10:item.momby10
                }
            })

            if (flag) {
                return this.$message({
                    message: flag,
                    type: 'warning'
                });
            }
            this.xfloading = true
            //  makeCdpAndXpClassPlan
            let url=this.chongfa?'updateComponentBatchOrderListBY/':'updateComponentBatchOrderList/'
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/'+url+this.types,
                data
            )
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'

                });
                this.handleClose()
                this.$emit('search_click')
                this.xfloading = false
            } else {
                this.xfloading = false
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }

        },

        init(table,types,cf) {
            this.types=types
            cf=cf||''
            this.chongfa=cf
            this.title=types=='AB'?'自动焊计划(AB跨'+cf+')':'自动焊计划(BC跨'+cf+')'
            this.dialogVisible = true
            let tableData = JSON.parse(JSON.stringify(table))
            // console.log(this.tableData)
            tableData.forEach(item => {
                item.title = item.drawing + '/' + item.batchno
            })
            tableData.sort((a, b) => {
              return a.momlevelcodecj - b.momlevelcodecj;
            });
            this.tableData=tableData
            this.activeName = this.tableData[0].title
            // this.handleRowClickGP(this.tableData[0])
            // this.getbzdata(this.tableData)

        },
        handleClose() {
            this.tableData1 = []
            this.modelform = { enddatestr: '', workgroupid: '' },
                this.tableData = []
            this.dialogVisible = false
            this.xfloading = false
            this.$refs['ruleForm'].resetFields();

        },
        // 获取选中的ids
        handleSelectionChange(e) {
            // e.forEach(item=>{
            // if (item.cdpandxpstaue==1) {
            //     this.$refs.multipleTable.toggleRowSelection(item, false);
            //  }
            // })
            // console.log(e)
            this.multipleSelection = e
        },

    }
};
</script>
<style scoped lang="less">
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
