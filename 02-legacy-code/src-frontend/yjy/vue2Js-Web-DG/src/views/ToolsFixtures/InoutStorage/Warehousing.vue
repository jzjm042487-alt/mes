<template>
    <div>
        <div id="spmain">
            <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                <div>
                    <el-form-item label="单据编号" >
                        <el-input placeholder="单据编号"  style="width:130px" v-model="formInline.documentCode"></el-input>
                    </el-form-item>
                    <el-form-item label="物料名称">
                        <el-input placeholder="物料名称"  style="width:130px" v-model="formInline.materialName"></el-input>
                    </el-form-item>
                    <el-form-item label="物料编码">
                        <el-input placeholder="物料编码"  style="width:130px" v-model="formInline.materialCode"></el-input>
                    </el-form-item>
                    <el-form-item label="型号">
                        <el-input placeholder="型号"  style="width:130px" v-model="formInline.modelNumber"></el-input>
                    </el-form-item>
                    <el-form-item label="规格">
                        <el-input placeholder="规格"  style="width:130px" v-model="formInline.specification"></el-input>
                    </el-form-item>
                    <el-form-item label="物料类型">
                        <el-input placeholder="物料类型"  style="width:130px" v-model="formInline.mommaterialtype"></el-input>
                    </el-form-item>
                   
                    <el-form-item label="入库仓库">
                        <el-input placeholder="入库仓库" style="width:130px" v-model="formInline.momwarehousename"></el-input>
                    </el-form-item>
                    <el-form-item label="经手人">
                        <el-input placeholder="经手人" style="width:130px" v-model="formInline.operatingPerson"></el-input>
                    </el-form-item>
                    <el-form-item label="单据状态" >
                        <el-select style="width:130px"  v-model="formInline.documentStatus" placeholder="请选择">
                            <el-option label="已完成" value="0">
                            </el-option>
                            <el-option label="草稿" value="1">
                            </el-option>
                            <el-option label="已红冲" value="2">
                            </el-option>
                            <el-option label="待出库" value="3">
                            </el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item label="单据时间">
                        <!-- <el-input placeholder="单据时间" v-model="formInline.documentOffTime"></el-input> -->
                        <el-date-picker value-format="yyyy-MM-dd" @change="datechange" v-model="formInline.momdocumenttime"
                            type="daterange" align="right" unlink-panels range-separator="至" start-placeholder="开始日期"
                            end-placeholder="结束日期">
                   </el-date-picker> </el-form-item>
                </div>

            </el-form>
            <!-- <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                <div>
                    <el-form-item label="单据时间">
                        <el-date-picker value-format="yyyy-MM-dd" @change="datechange" v-model="formInline.momdocumenttime"
                            type="daterange" align="right" unlink-panels range-separator="至" start-placeholder="开始日期"
                            end-placeholder="结束日期">
                   </el-date-picker> </el-form-item>
                    <el-form-item label="入库仓库">
                        <el-input placeholder="入库仓库" v-model="formInline.momwarehousename"></el-input>
                    </el-form-item>
                    <el-form-item label="经手人">
                        <el-input placeholder="经手人" v-model="formInline.operatingPerson"></el-input>
                    </el-form-item>
                    <el-form-item label="单据状态">
                        <el-select v-model="formInline.documentStatus" placeholder="请选择">
                            <el-option label="已完成" value="0">
                            </el-option>
                            <el-option label="草稿" value="1">
                            </el-option>
                            <el-option label="已红冲" value="2">
                            </el-option>
                            <el-option label="待出库" value="3">
                            </el-option>
                        </el-select>
                    </el-form-item>
                </div>
                <div>
                    <el-form-item>
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            @click="search_click">筛选</button>
                    </el-form-item>
                    <el-form-item>
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            @click="setclear_click">重置</button>
                    </el-form-item>
                  
                </div>
            </el-form> -->
            <div style="display: flex;justify-content: space-between;">
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>申领入库明细</h4>
                </div>
                <div>
                    <!-- <el-button size="mini"  v-preventReClick
                        type="success"></el-button> -->
                        <vxe-button style="margin-right: 10px;"   status="success" content="新增" @click="add_click"></vxe-button>
                        <vxe-button status="info" content="复制"></vxe-button>

                </div>
            </div>


            <VTable :isBorder="true" :height="'550px'" isType="selection" :loading="loading" :columns="columns"
                :table-data="tableData" :isPagination="isPagination" @handlePageSize="handlePageSize"
                @handlePageNumber="handlePageNumber" @selection-change="handleSelectionChange">
                <template slot="momdocumentstatus" slot-scope="{row}">
                    <span v-if="row.momdocumentstatus == 0">已完成</span>
                    <span v-if="row.momdocumentstatus == 1">草稿</span>
                    <span v-if="row.momdocumentstatus == 2">已红冲</span>
                    <span v-if="row.momdocumentstatus == 3">待出库</span>
                </template>
                <template slot="momdocumenttime" slot-scope="{row}">
                    <span>{{ formatdata(row.momdocumenttime) }}</span>
                </template>
                <template slot="momtime" slot-scope="{row}">
                    <span>{{ formatdata(row.momtime) }}</span>
                </template>
                <template slot="mommaintenancetime" slot-scope="{row}">
                    <span>{{ formatdata(row.mommaintenancetime) }}</span>
                </template>
                <template slot="option" slot-scope="{row}">

                    <button class="btn  bgcolor" v-if="row.momdocumentstatus == 0" v-preventReClick icon="el-icon-search"
                        @click="edit_click(row)">查看</button>
                    <button class="btn  bgcolor" v-if="row.momdocumentstatus == 1" v-preventReClick icon="el-icon-search"
                        @click="edit_click(row)">查看</button>

                </template>
                <template slot="momenterwarehousetype" slot-scope="{row}">
                    <span v-if="row.momenterwarehousetype == 0">入库</span>
                    <span v-if="row.momenterwarehousetype == 1">出库</span>
                    <span v-if="row.momenterwarehousetype == 2">借出</span>
                    <span v-if="row.momenterwarehousetype == 3">报损</span>
                    <span v-if="row.momenterwarehousetype == 4">报溢</span>
                </template>
            </VTable>
        </div>
        <el-dialog title="入库单" top='20px' :visible.sync="dialogVisible" width="90%" :before-close="handleClose">
            <div v-loading="loadingdialog">
                <el-form ref="formName" :rules="rules" size="mini" :inline="true" :model="editform" class="MainHeader">

                    <el-form-item label="单据编号:">{{ editform.momdocumentcode ? editform.momdocumentcode : '新增后自动生成'
                    }}
                    </el-form-item>
                    <el-form-item label="单据类型:">
                        <span v-if="editform.momenterwarehousetype == 0">入库</span>
                        <span v-if="editform.momenterwarehousetype == 1">出库</span>
                        <span v-if="editform.momenterwarehousetype == 2">借出</span>
                        <span v-if="editform.momenterwarehousetype == 3">报损</span>
                        <span v-if="editform.momenterwarehousetype == 4">报溢</span>
                    </el-form-item>
                    <el-form-item label="入库仓库" prop="momenterwarehouse">
                        <el-select :disabled="editform.momdocumentstatus == 0" clearable @change="StorageReservoirArea"
                            placeholder="入库仓库" v-model="editform.momenterwarehouse">
                            <el-option :label="item.momwarehousename" :value="item.id" v-for="item in queryWarehouseList"
                                :key="item.id">
                            </el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item label="经手人:">{{ editform.momoperatingperson ? editform.momoperatingperson : '默认当前登录人'
                    }}

                    </el-form-item>
                    <el-form-item label="单据时间:" prop="momdocumenttime">
                        <el-date-picker :disabled="editform.momdocumentstatus == 0" value-format="yyyy-MM-dd"
                            v-model="editform.momdocumenttime" type="date" placeholder="选择日期">
                        </el-date-picker>
                    </el-form-item>
                    <el-form-item>
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            v-if="editform.momdocumentstatus == 0" @click="hc_click">红冲</button>
                        <button class="btn  bgcolor" @click="adddialog_click" v-else v-preventReClick
                            icon="el-icon-search">新增</button>

                    </el-form-item>
                </el-form>
                <VTable :isBorder="true" :height="'400px'" :columns="columnsdialog" :table-data="tableDatadialog"
                    isType="selection" @selection-change="handleSelectionChange1">
                    <template slot="option" slot-scope="{row}">
                        <el-button type="danger" :disabled="editform.momdocumentstatus == 0"
                            @click="deldialog_click(row)">删除</el-button>
                    </template>
                    <template slot="momnumber" slot-scope="{row}">

                        <el-input @change="heji" :disabled="editform.momdocumentstatus == 0"
                            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable :min="1"
                            v-model="row.momnumber" type="number"></el-input>
                    </template>
                    <template slot="momfreightspace" slot-scope="{row}">
                        <el-select @change="momfreightspacechange(row)" v-model="row.momfreightspace"
                            :disabled="!editform.momenterwarehouse || editform.momdocumentstatus == 0">
                            <el-option :label="item.hwmc" :value="item.hwid" v-for="item in StorageReservoirArealist"
                                :key="item.hwid">
                            </el-option>
                        </el-select>
                    </template>
                    <template slot="momreservoirarea" slot-scope="{row}">
                        <el-input :disabled="editform.momdocumentstatus == 0" v-model="row.kqmc"></el-input>
                    </template>
                    <template slot="momremark" slot-scope="{row}">
                        <el-input :disabled="editform.momdocumentstatus == 0" v-model="row.momremark"></el-input>
                    </template>
                    <template slot="momdocumentstatus" slot-scope="{row}">
                        <span v-if="row.momdocumentstatus == 0">已完成</span>
                        <span v-if="row.momdocumentstatus == 1">草稿</span>
                        <span v-if="row.momdocumentstatus == 2">已红冲</span>
                        <span v-if="row.momdocumentstatus == 3">待出库</span>
                    </template>
                    <template slot="momenterwarehousetype" slot-scope="{row}">
                        <span v-if="row.momenterwarehousetype == 0">入库</span>
                        <span v-if="row.momenterwarehousetype == 1">出库</span>
                        <span v-if="row.momenterwarehousetype == 2">借出</span>
                        <span v-if="row.momenterwarehousetype == 3">报损</span>
                        <span v-if="row.momenterwarehousetype == 4">报溢</span>
                    </template>
                    <template slot="mommaterialname" slot-scope="{row}" >
                  
                        <el-select :disabled="editform.momdocumentstatus == 0"  v-model="row.mommaterialid" filterable
                            remote reserve-keyword placeholder="请输入关键词"  :remote-method="queryTooling" @change="mommaterialnamechange(row)">
                            <el-option :label="item.name" :value="item.id"
                                v-for="(item, index) in Toolinglist" :key="index + 'hud'">
                            </el-option>
                        </el-select>

                    </template>
                    <template slot="mommaintenancetime" slot-scope="{row}">
                        <el-date-picker value-format="yyyy-MM-dd" :disabled="editform.momdocumentstatus == 0"
                            v-model="row.mommaintenancetime" type="date" style="width:130px" placeholder="选择日期">
                        </el-date-picker>
                    </template>
                </VTable>
                <div style="text-align:center">
                    合计：{{ momnumber }}</div>
                <div style="display: flex;">单据备注: <el-input style="width: 500px;"
                        :disabled="editform.momdocumentstatus == 0" type="textarea" placeholder="单据备注"
                        v-model="editform.momremark"></el-input> </div>
            </div><span slot="footer" class="dialog-footer">
                <el-button type="primary" :loading="loadingdialog" @click="save_data(1)"
                    v-if="editform.momdocumentstatus != 0">存草稿</el-button>
                <el-button type="primary" :loading="loadingdialog" @click="save_data(0)"
                    v-if="editform.momdocumentstatus != 0">确 定</el-button>
            </span>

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
            loadingdialog: false,
            rules: {
                momenterwarehouse: [
                    { required: true, message: '请选择入库仓库', trigger: 'blur' },
                ],
                momdocumenttime: [
                    { required: true, message: '请选择单据时间', trigger: 'blur' },
                ],
            },
            queryWarehouseList: [],
            tableDatadialog: [],
            Toolinglist: [],
            //查询条件
            formInline: {
                mommaterialtype: "",
                documentCode: '', materialName: '', materialCode: '', modelNumber: '',
                specification: '', documentOffTime: '', documentOnTime: '', momwarehousename: '', operatingPerson: '',
                documentStatus: '', momdocumenremark: ''
            },//搜索的内容
            editform: { materialName: '', materialCode: '', specification: '' },//搜索的内容
            loading: false,//表格加载
            dialogVisible: false,//表格加载
            columns: [
                {
                    label: "单据编号",
                    prop: "momdocumentcode",
                    align: "center",
                    width: '150px'
                },
                {
                    label: "单据时间",
                    prop: "momdocumenttime",
                    align: "center",
                    width: '100px',
                    slot: 'momdocumenttime'
                }, {
                    label: "入库仓库",
                    prop: "momwarehousename",
                    align: "center",
                    width: '100px',

                },
                {
                    label: "单据状态",
                    prop: "momdocumentstatus",
                    align: "center",
                    width:'100px',
                    slot: 'momdocumentstatus'
                },
                {
                    label: "物料类型",
                    prop: "mommaterialtype",
                    align: "center",
                    width: '130px'
                },
                {
                    label: "物料名称",
                    prop: "mommaterialname",
                    align: "center",
                    width: '130px',
                    // slot: 'mommaterialname'
                },
                {
                    label: "物料编码/图号",
                    prop: "mommaterialcode",
                    align: "center",
                    width: '150px'
                }, {
                    label: "入库类型",
                    prop: "momenterwarehousetype",
                    align: "center",
                    width: '100px',
                    slot: "momenterwarehousetype"
                }, {
                    label: "规格",
                    prop: "momspecification",
                    align: "center",
                    width: '100px',
                }, {
                    label: "型号",
                    prop: "mommodelnumber",
                    align: "center",
                    width: '100px',
                }, {
                    label: "单位",
                    prop: "momunit",
                    width: '80px',
                    align: "center",
                }, {
                    label: "入库数量",
                    prop: "momnumber",
                    align: "center",
                    width:'100px',
                }, {
                    label: "入库货位",
                    prop: "momfreightspacename",
                    align: "center",
                    width: '150px',
                }, {
                    label: "入库库区",
                    prop: "momreservoirareaname",
                    align: "center",
                    width: '150px',
                }, {
                    label: "经手人",
                    prop: "momoperatingperson",
                    align: "center",
                    width: '150px',
                }, {
                    label: "入库时间",
                    prop: "momtime",
                    align: "center",
                    width: '150px',
                    slot: "momtime"
                }, {
                    label: "检修时间",
                    prop: "mommaintenancetime",
                    align: "center",
                    width: '150px',
                    slot: 'mommaintenancetime'
                }, {
                    label: "备注",
                    prop: "momremark",
                    width: '150px',
                    align: "center",
                }, {
                    label: "红冲人员",
                    prop: "momredpunchperson",
                    width:'100px',
                    align: "center",
                }, {
                    label: "红冲时间",
                    prop: "momredpunchtime",
                    align: "center",
                    width: '150px',
                }, {
                    label: "操作",
                    prop: "option",
                    align: "center",
                    slot: 'option',
                    fixed: 'right'

                },
            ],//表格头
            columnsdialog: [
                {
                    label: "物料名称",
                    prop: "mommaterialname",
                    align: "center",
                    width: '130px',
                    slot: 'mommaterialname'
                }, {
                    label: "物料编码/图号",
                    prop: "mommaterialcode",
                    align: "center",
                    width: '200px'
                }, {
                    label: "型号",
                    prop: "mommodelnumber",
                    align: "center",
                    width: '150px',
                }, {
                    label: "单位",
                    prop: "momunit",
                    width: '90px',
                    align: "center",
                }, {
                    label: "规格",
                    prop: "momspecification",
                    align: "center",
                    width: '90px',
                }, {
                    label: "入库数量",
                    prop: "momnumber",
                    align: "center",
                    width: '130px',
                    slot: "momnumber"
                }, {
                    label: "入库货位",
                    prop: "momfreightspace",
                    align: "center",
                    slot: "momfreightspace",
                    width: '150px',
                }, {
                    label: "入库库区",
                    prop: "momreservoirarea",
                    width: '130px',
                    align: "center",
                    slot: 'momreservoirarea'
                }, {
                    label: "检修时间",
                    prop: "mommaintenancetime",
                    width: '140px',
                    align: "center",
                    slot: 'mommaintenancetime'
                }, {
                    label: "备注",
                    prop: "momremark",
                    width: '130px',
                    align: "center",
                    slot: 'momremark'
                }, {
                    label: "操作",
                    prop: "option",
                    align: "center",
                    slot: 'option',
                    fixed: 'right'
                },
            ],
            tableData: [],
            isPagination: {//分页
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            Selectdata: [],
            StorageReservoirArealist: [],
            Selectdatadiglog: [],
            momnumber: 0,
        }
    },
    created() {
        //加载数据项目建模
        this.getmindata()

    },
    methods: {
        heji() {
            this.momnumber = 0
            this.tableDatadialog.map(item => {
                this.momnumber += Number(item.momnumber)
            })
        },
        async hc_click() {
            if (this.Selectdatadiglog.length == 0) {
                return this.$message({
                    message: '未选择数据红冲',
                    type: 'error'
                });
            }

            let obj = this.Selectdatadiglog.map(item => {
                item.crkId = this.editform.id
                item.crkmxId = item.crkmxid
                item.warehouse = item.momenterwarehouse
                return item
            })
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/redRushEnterWarehouse/0',
                obj)
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'
                });
                this.handleClose()
                this.getmindata()
            } else {
                return this.$message({
                    message: res.msg,
                    type: 'error'
                });
            }




        },
        mommaterialnamechange(row) {
            row.mommaterialcode = ''
            row.mommodelnumber = ''
            row.momunit = ''
            row.mommaintenancedays = ''
            // row.mommaterialid = ''
            if (!row.mommaterialid) {
                return
            }
            this.Toolinglist.map(item => {
                if (item.id == row.mommaterialid) {
                    row.mommaterialcode = item.mommaterialcode
                    row.mommodelnumber = item.mommodelnumber
                    row.momunit = item.momunit
                    row.mommaintenancedays = item.mommaintenancedays
                    // row.mommaterialid = item.id
                    row.momspecification = item.momspecification
                }
            })
        },
        async getUser() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/ReportLossReportOverflow/getUser',
            )
            this.editform.momoperatingperson = res.data.user.username
        


        },
        datechange() {
            if (this.formInline.momdocumenttime) {
                this.formInline.documentOffTime = this.formInline.momdocumenttime[1]
                this.formInline.documentOnTime = this.formInline.momdocumenttime[0]
            } else {
                this.formInline.documentOffTime = ''
                this.formInline.documentOnTime = ''
            }

        },
        adddialog_click() {
            const uuid = require('uuid');
            const uniqueId = uuid.v4();
            this.tableDatadialog.push({ idadd: uniqueId, })
        },
        async deldialog_click(row) {
            if (row.idadd) {
                this.tableDatadialog = this.tableDatadialog.filter(item => {
                    return item.idadd !== row.idadd
                })
            } else {
                let obj = {}
                if (this.tableDatadialog.length == 1) {
                    obj = { crkId: this.editform.id, idList: [row.crkmxid], }
                }
                else {
                    obj = { idList: [row.crkmxid], }
                }
                let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/deleteEnterWarehouse',
                    obj)
                if (res.code == 200) {
                    this.getmindata()
                    this.tableDatadialog = this.tableDatadialog.filter(item => {
                        return item.crkmxid !== row.crkmxid
                    })
                } else {
                    return this.$message({
                        message: res.msg,
                        type: 'error'
                    });
                }
            }

        },
        async save_data(type) {

            this.$refs["formName"].validate(async (valid) => {
                if (valid) {
                  
                    let listdada = []
                    let flag = ''
                    this.tableDatadialog.map(item => {
                        listdada.push(item.mommaterialid)
                        item.momretutnquantity=0
                        if (!item.mommaterialid) {
                            flag = '物料名称未选择'
                        }

                        else if (!item.momnumber || item.momnumber == 0) {
                            flag = '数量必填'
                        }
                        else if (!item.momfreightspace) {
                            flag = '入库货位未选择'
                        }
                        // else if (!item.mommaintenancetime) {
                        //     flag = '无检修时间'
                        // }
                    })
                    
                    let listdada1 = new Set(listdada)
                    if (listdada.length !== listdada1.size) {
                        flag = '存在重复值物料数据'
                    }
                    if (flag) {
                        // this.loadingdialog = true
                        return this.$message({
                            message: flag,
                            type: 'error'
                        });
                    }
                    if (this.tableDatadialog.length == 0) {
                        // this.loadingdialog = true
                        return this.$message({
                            message: '无新增明细数据',
                            type: 'error'
                        });
                    }
                    let obj = {
                        id: this.editform.id,

                        insertEnterWarehousMxList: this.tableDatadialog,
                        ...this.editform,
                        momdocumenremark: this.editform.momremark,
                        momdocumentstatus: type

                    }
                    this.loadingdialog = true
                    let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/insertEnterWarehouse',
                        obj)
                    this.loadingdialog = false
                    if (res.code == 200) {
                        this.$message({
                            message: res.msg,
                            type: 'success'
                        });
                        this.handleClose()
                        this.getmindata()
                    } else {
                        return this.$message({
                            message: res.msg,
                            type: 'error'
                        });
                    }
                   

                } else {
                    return false;
                }
            });
        },
        handleClose() {

            this.tableDatadialog = []
            this.editform = {}
            this.dialogVisible = false
            this.momnumber = 0

        },
        async edit_click(row) {
            this.dialogVisible = true
            this.loadingdialog = true

            this.editform = JSON.parse(JSON.stringify(row))
            this.editform.momdocumenremark = row.momremark

            await this.StorageReservoirArea()

            this.getck()
            this.queryTooling()
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryEnterWarehousemx/' + row.id,
            )
            this.tableDatadialog = res.data.enterWarehouseList
            this.tableDatadialog.map(item => {

                if (item.momredrush == 1) {
                    item.selectdisable = true
                } else {
                    item.selectdisable = false
                }

            })


            this.tableDatadialog.map(item => {
                this.momfreightspacechange(item)
            })
            this.heji()
            this.loadingdialog = false
        },
        //获取仓库
        async getck() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryWarehouse/0',
            )
            this.queryWarehouseList = res.data.queryWarehouseList

        },

        //物料名称下拉框
        async queryTooling(materialName) {
            let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryTooling',
                {
                    pageSize: 10,
                    pageNumber: 1,
                    materialName:materialName||''
                })
            if (res1.code == 200) {
                if(res1.data.toolingList.length>0){
                    res1.data.toolingList.forEach(item=>{
                        item.name=item.mommaterialname+'/'+item.mommaterialcode+'/'+item.mommodelnumber+'/'+item.momspecification+'/'+item.momunit
                    })
                }
                this.Toolinglist = res1.data.toolingList
            } else {
                this.$message({
                    message: res1.msg,
                    type: 'warning'
                });
            }
        },
        async add_click() {
            this.dialogVisible = true
            this.editform.momenterwarehousetype = 0
            this.editform.momdocumenttime = moment(new Date()).format('YYYY-MM-DD')
   let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/getCode',
            )
            this.editform.momdocumentcode= 'RKD'+ res1.data.code

            this.getck()
            this.getUser()
            this.queryTooling()
         

        },

        momfreightspacechange(row) {
            row.momreservoirarea = ''
            row.kqmc = ''
            this.StorageReservoirArealist.map(item => {
                if (item.hwid == row.momfreightspace) {
                    row.momreservoirarea = item.kqid
                    row.momreservoirareaname = item.kqmc
                    row.kqmc = item.kqmc
                }
            })
        },
        async StorageReservoirArea() {
            this.editform.momfreightspace = ''
            this.StorageReservoirArealist = []
            this.tableDatadialog.map(item => {
                item.momfreightspace = ''
                item.kqmc = ''
            })
            if (!this.editform.momenterwarehouse) {
                return
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryIntoStorageReservoirArea',
                {
                    ckId: this.editform.momenterwarehouse,
                    state: 0
                }
            )
            this.StorageReservoirArealist = res.data.queryIntoStorageReservoirAreaList


        },
        setclear_click() {
            this.formInline = { materialName: '', materialCode: '', specification: '' }
        },
        //格式化时间
        formatdata(value) {
            if (!value) {
                return ''
            }
            let date = moment(value).format('YYYY-MM-DD')
            return date
        },
        Plan_edit() {
            this.$refs.PlanSelect.init()
        },
        //加载数据
        async getmindata() {
            this.loading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryEnterWarehouse',
                {
                    pageSize: this.isPagination.pageSize,
                    pageNumber: this.isPagination.pageNumber,
                    ...this.formInline,
                })
            if (res.code == 200) {
                this.loading = false
                this.tableData = res.data.enterWarehouseList
                this.isPagination.total = res.data.total

            } else {
                this.loading = false
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
            this.loading = false
        },
        // 获取选中的ids
        handleSelectionChange(e) {
            console.log("选中", e);
            this.idsTablelist = e
            let ids = [];
            e.length && e.forEach((item) => {
                ids.push(item.id);
            });
            this.ids = e;
            this.Selectdata = e
        },
        handleSelectionChange1(e) {
            this.Selectdatadiglog = e
            console.log(this.Selectdatadiglog);
        },

        //改变页码
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.getmindata()
        },
        // 一页显示条数
        handlePageSize(e) {
            console.log("一页显示条数", e);
            this.isPagination.pageSize = e;
            this.getmindata()
        },
        //搜索
        search_click() {
            this.getmindata()
        }
    },


}
</script>
<style scoped>
.tabclass {
    width: 100px;
    margin: 0 auto;

}

#spmain {
    padding: 20px 30px 0px;


}

.maindatasty {
    background-color: #f7f7f7;
    padding: 7px;

    .bordermain {
        border-radius: 10px;
        min-height: 700px;
    }
}

.MainHeader {
    display: flex;
    justify-content: space-between
}
</style>