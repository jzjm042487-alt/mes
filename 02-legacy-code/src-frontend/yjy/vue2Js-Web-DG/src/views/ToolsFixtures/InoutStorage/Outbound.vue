<template>
    <div>
        <div id="spmain">
            <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                <div>
                    <el-form-item label="单据编号" >
                        <el-input placeholder="单据编号" style="width:130px" v-model="formInline.documentCode"></el-input>
                    </el-form-item>
                    <el-form-item label="物料名称">
                        <el-input placeholder="物料名称" style="width:130px" v-model="formInline.materialName"></el-input>
                    </el-form-item>
                    <el-form-item label="物料编码">
                        <el-input placeholder="物料编码" style="width:130px" v-model="formInline.materialCode"></el-input>
                    </el-form-item>
                    <el-form-item label="出库仓库">
                        <el-input placeholder="出库仓库" style="width:130px" v-model="formInline.enterWarehouse"></el-input>
                    </el-form-item>
                    <el-form-item label="申请人">
                        <el-input placeholder="申请人" style="width:130px" v-model="formInline.applicant"></el-input>
                    </el-form-item>
                    <el-form-item label="所属班组">
                        <el-input placeholder="所属班组" style="width:130px" v-model="formInline.team"></el-input>
                    </el-form-item>
                   
                    <el-form-item label="工号">
                        <el-input placeholder="工号" style="width:130px" v-model="formInline.jobNumber"></el-input>
                    </el-form-item>
                    <el-form-item label="部件号"> 
                        <el-input placeholder="部件图号" style="width:130px" v-model="formInline.partDrawingNumber"></el-input>
                    </el-form-item>
                    <el-form-item label="单据状态">
                        <el-select style="width:130px" v-model="formInline.documentStatus" placeholder="请选择">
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
                        <el-date-picker value-format="yyyy-MM-dd" @change="datechange" v-model="formInline.documenttime"
                            type="daterange" align="right" unlink-panels range-separator="至" start-placeholder="开始日期"
                            end-placeholder="结束日期">
                    </el-date-picker> </el-form-item>
                </div>

            </el-form>
          
            <div style="display: flex;justify-content: space-between;">
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>申领出库明细</h4>
                </div>
                <div>
                    <vxe-button style="margin-right: 10px;" status="success" content="新增" @click="add_click"></vxe-button>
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
        <el-dialog title="出库单" top='20px' :visible.sync="dialogVisible" width="90%" :before-close="handleClose">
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

                    <el-form-item label="所属班组" prop="teamname" v-if="usershow">
                        {{ editform.teamname }}
                    </el-form-item>
                    <el-form-item label="经手人" prop="momapplicant">
                        <el-select :disabled="editform.momdocumentstatus == 0" style="width: 150px;" v-model="editform.momapplicant" filterable
                            remote reserve-keyword placeholder="请输入关键词" @change="Userschange" v-if="usershow"
                            :remote-method="queryUsers" :loading="loadingSQR">
                            <el-option :label="item.username" :value="item.username"
                                v-for="(item, index) in momapplicantlist" :key="index + 'hud'">
                            </el-option>
                        </el-select>
                    </el-form-item>

                    <el-form-item label="出库仓库" prop="momenterwarehouse">
                        <el-select :disabled="editform.momdocumentstatus == 0" @change="StorageReservoirArea"
                            placeholder="出库仓库" v-model="editform.momenterwarehouse">
                            <el-option :label="item.momwarehousename" :value="item.id" v-for="item in queryWarehouseList"
                                :key="item.id">
                            </el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item label="单据时间:" prop="momdocumenttime">
                        <el-date-picker :disabled="editform.momdocumentstatus == 0" value-format="yyyy-MM-dd"
                            v-model="editform.momdocumenttime" type="date" placeholder="选择日期">
                        </el-date-picker>
                    </el-form-item>
                    <el-form-item>
                        <el-form-item v-if="editform.momdocumentstatus == 0"> <button class="btn  bgcolor" v-preventReClick
                                icon="el-icon-search" @click="hc_click">红冲</button></el-form-item>
                        <!-- <el-form-item v-if="editform.momdocumentstatus == 0">
                        <button class="btn  bgcolor" v-preventReClick
                            icon="el-icon-search">退库</button></el-form-item> -->
                        <el-form-item v-else> <button class="btn  bgcolor" @click="adddialog_click" v-preventReClick
                                icon="el-icon-search">新增</button></el-form-item>
                    </el-form-item>
                </el-form>
                <el-form ref="formName" :rules="rules" size="mini" :inline="true" :model="editform">

                    <el-form-item label="工号:" prop="momjobnumber">
                        <el-select clearable :disabled="editform.momdocumentstatus == 0" placeholder="工号"
                            v-model="editform.momjobnumber" @change="momjobnumberchange">
                            <el-option :label="item.momjobnumber" :value="item.momjobnumber"
                                v-for="item in queryJobNumberList" :key="item.momjobnumber">
                            </el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item label="部件图号:" prop="mompartdrawingnumber">
                        <el-select :disabled="editform.momdocumentstatus == 0" clearable placeholder="部件图号"
                            v-model="editform.mompartdrawingnumber">
                            <el-option :label="item.mompartsdrawingnumber" :value="item.id" v-for="item in bjhNumberList"
                                :key="item.id">
                            </el-option>
                        </el-select>

                    </el-form-item>
                    <el-form-item label="申请人:">
                        {{ editform.momoperatingperson }}
                    </el-form-item>
                   

                </el-form>
                <VTable ref="VTabledialog" v-show="VTabledialog" :isBorder="true" :height="'400px'" :columns="columnsdialog"
                    :table-data="tableDatadialog" isType="selection" @selection-change="handleSelectionChange1">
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
                        <el-input disabled v-model="row.kqmc"></el-input>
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
                    <template slot="mommaterialname" slot-scope="scope">
                        <!-- <el-select v-model="row.mommaterialid" :disabled="editform.momdocumentstatus == 0"  remote reserve-keyword filterable 
                            :remote-method="queryTooling"  @change="mommaterialnamechange(row)">
                            <el-option v-for="item in Toolinglist" :key="item.id" :label="item.mommaterialname+'/'+item.mommaterialcode+'/'+item.mommodelnumber+'/'+item.momspecification+'/'+item.momunit"
                                :value="item.id">
                            </el-option>
                        </el-select> -->

                        <el-select :disabled="editform.momdocumentstatus == 0"  v-model="scope.row.mommaterialid" filterable
                            remote reserve-keyword placeholder="请输入关键词"  :remote-method="queryTooling" @change="mommaterialnamechange(scope)">
                            <el-option :label="item.mommaterialname+'/'+item.mommaterialcode+'/'+item.mommodelnumber+'/'+item.momspecification+'/'+item.momunit" :value="item.id"
                                v-for="(item, index) in Toolinglist" :key="item.id">
                            </el-option>
                        </el-select>
                       
                    </template>
                    <template slot="mommaintenancetime" slot-scope="{row}">
                        <el-date-picker :disabled="editform.momdocumentstatus == 0" v-model="row.mommaintenancetime"
                            type="date" style="width:130px" placeholder="选择日期">
                        </el-date-picker>
                    </template>
                    <template slot="kykc" slot-scope="{row}">
                        <span v-show="VTabledialog">{{ row.kykc }}</span>
                    </template>
                </VTable>
                <div style="text-align:center">
                    合计：{{ momnumber }}</div>
                <div style="display: flex;">单据备注: <el-input style="width: 500px;"
                        :disabled="editform.momdocumentstatus == 0" type="textarea" placeholder="单据备注"
                        v-model="editform.momremark"></el-input>


                </div>
            </div>
            <span slot="footer" class="dialog-footer">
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
                    { required: true, message: '请选择出库仓库', trigger: 'blur' },
                ],
                momdocumenttime: [
                    { required: true, message: '请选择单据时间', trigger: 'blur' },
                ],
                momjobnumber: [
                    { required: true, message: '请选择工号', trigger: 'blur' },
                ],
                mompartdrawingnumber: [
                    { required: true, message: '请选择部件图号', trigger: 'blur' },
                ],
                momapplicant: [
                    { required: true, message: '申请人必填', trigger: 'blur' },
                ],
            },
            queryWarehouseList: [],
            tableDatadialog: [],
            Toolinglist: [],
            queryJobNumberList: [],
            bjhNumberList: [],
            //查询条件
            formInline: {
                materialtype: "", team: '', jobNumber: '', partDrawingNumber: '',
                documentCode: '', materialName: '', materialCode: '', modelNumber: '', applicant: '',
                specification: '', documentOffTime: '', documentOnTime: '', enterWarehouse: '', operatingPerson: '',
                documentStatus: '',
            },//搜索的内容
            editform: { materialName: '', materialCode: '', specification: '' },//搜索的内容
            loading: false,//表格加载
            dialogVisible: false,//表格加载
            loadingSQR: false,//表格加载
            usershow: true,//表格加载
            VTabledialog: true,//表格加载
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
                    label: "出库仓库",
                    prop: "momwarehousename",
                    align: "center",
                    width: '100px',

                },
                {
                    label: "单据状态",
                    prop: "momdocumentstatus",
                    align: "center",

                    slot: 'momdocumentstatus'
                },
                {
                    label: "所属班组",
                    prop: "momteamname",
                    align: "center",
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
                },
                {
                    label: "物料编码/图号",
                    prop: "mommaterialcode",
                    align: "center",
                    width: '150px'
                }, {
                    label: "出库类型",
                    prop: "",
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
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                    width: '100px',
                }, {
                    label: "部件图号",
                    prop: "mompartdrawingnumber",
                    width: '80px',
                    align: "center",
                }, {
                    label: "出库数量",
                    prop: "momnumber",
                    align: "center",
                }, {
                    label: "出库货位",
                    prop: "momfreightspacename",
                    align: "center",
                    width: '150px',
                }, {
                    //     label: "入库库区",
                    //     prop: "momreservoirarea",
                    //     align: "center",
                    //     width: '150px',
                    // }, {
                    label: "申请人",
                    prop: "momapplicant",
                    align: "center",
                    width: '150px',
                }, {
                    label: "经手人",
                    prop: "momoperatingperson",
                    align: "center",
                    width: '150px',
                }, {
                    label: "出库时间",
                    prop: "momtime",
                    align: "center",
                    width: '150px',
                    slot: "momtime"
                }, {
                    label: "备注",
                    prop: "momremark",
                    width: '150px',
                    align: "center",
                }, {
                    label: "红冲人员",
                    prop: "momredpunchperson",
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
                    width: '160px',
                    slot: 'mommaterialname'
                }, {
                    label: "物料编码/图号",
                    prop: "mommaterialcode",
                    align: "center",
                    width: '140px'
                }, {
                    label: "型号",
                    prop: "mommodelnumber",
                    align: "center",
                    width: '90px',
                }, {
                    label: "规格",
                    prop: "momspecification",
                    align: "center",
                    width: '90px',
                }, {
                    label: "单位",
                    prop: "momunit",
                    width: '90px',
                    align: "center",
                }, {
                    label: "数量",
                    prop: "momnumber",
                    align: "center",
                    width: '120px',
                    slot: "momnumber"
                }, {
                    label: "可用库存",
                    prop: "kykc",
                    align: "center",
                    width: '100px',
                    slot: 'kykc'
                }, {
                    label: "出库货位",
                    width: '140px',
                    prop: "momfreightspace",
                    align: "center",
                    slot: "momfreightspace"
                }, {
                    label: "出库库区",
                    prop: "momreservoirarea",
                    width: '130px',
                    align: "center",
                    slot: 'momreservoirarea'
                }, {
                    label: "检修时间",
                    prop: "mommaintenancetime",
                    align: "center",
                    slot: 'mommaintenancetime',
                    width: '150px'
                }, {
                    label: "备注",
                    prop: "momremark",
                    align: "center",
                    width: '130px',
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
            mommaterialnamechangeindex:0,
            StorageReservoirArealist: [],
            Selectdatadiglog: [],
            momapplicantlist: [],
            momnumber: 0,
        }
    },
    created() {
        //加载数据项目建模
        this.getmindata()

    },
    methods: {
        //获取库存数量
        async getkqnumber(row) {
            row.kykc = ''
            if (this.editform.momenterwarehouse && row.momfreightspace && row.momreservoirarea && row.mommaterialid) {

            } else {
                return
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryNumber',
                {

                    ckid: this.editform.momenterwarehouse,
                    hwid: row.momfreightspace,
                    kqid: row.momreservoirarea,
                    wlid: row.mommaterialid

                }

            )
            this.VTabledialog = false
            if (res.data.bbData) {

                row.kykc = await res.data.bbData.momactualinventory
            }

            this.VTabledialog = true

        },
        async getUser() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/ReportLossReportOverflow/getUser',
            )
            this.editform.momapplicant = res.data.user.username
            this.editform.momoperatingperson = res.data.user.username
            let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryUsers/' + this.editform.momapplicant,
            )
            this.momapplicantlist = res1.data.user
            this.Userschange(this.editform.momapplicant)


        },
        Userschange(value) {

            let s = this.momapplicantlist.find(item => {
                return item.username == value
            })
            if (!s) {
                return
            }

            this.editform.teamname = s.teamname
            this.editform.userid = s.userid
            this.editform.username = s.username
            this.editform.bzglid = s.bzglid
            this.editform.momapplicant = value
            this.usershow = false
            this.usershow = true

        },
        //获取用户信息数据

        async queryUsers(query) {

            if (query !== '') {
                this.loadingSQR = true;
                setTimeout(async () => {

                    let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryUsers/' + query,
                    )
                    this.momapplicantlist = res.data.user
                    this.loadingSQR = false;
                }, 200);

            } else {
                this.momapplicantlist = [];
            }


        },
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
                item.warehouse = item.momenterwarehouse
                item.crkmxId = item.crkmxid
                return item
            })
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/redRushEnterWarehouse/1',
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
        mommaterialnamechange(scope) {
            let row=scope.row
            this.mommaterialnamechangeindex=scope.index
            this.queryIntoStorageReservoirArea(row.mommaterialid)
            // row.mommaterialcode = ''
            // row.mommodelnumber = ''
            // row.momunit = ''
            // row.mommaintenancedays = ''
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
                    row.mommaterialid = item.id
                    row.momspecification = item.momspecification
                }
            })
            this.getkqnumber(row)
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
            this.tableDatadialog.push({ idadd: uniqueId })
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
                   
                    let flag = ''
                    let listdada = []
                    this.tableDatadialog.map(item => {
                        item.momretutnquantity=0
                        listdada.push(item.mommaterialid)
                        if (!item.mommaterialname) {
                            flag = '物料名称未选择'
                        }
                        else if (!item.momnumber || item.momnumber == 0) {
                            flag = '数量必填'
                        }
                        else if (item.momnumber > item.kykc) {
                            flag = '数量不能大于可用库存'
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
                     
                        return this.$message({
                            message: flag,
                            type: 'error'
                        });
                    }
                    if (this.tableDatadialog.length == 0) {
                      
                        return this.$message({
                            message: '无新增明细数据',
                            type: 'error'
                        });
                    }
                    let obj = {
                        id: this.editform.id,
                        scjhId: this.editform.mompartdrawingnumber,//选择的部件号id
                        team: this.editform.bzglid,//所属班组id
                        applicant: this.editform.userid,//用户id
                        insertEnterWarehousMxList: this.tableDatadialog,
                        ...this.editform,
                        momdocumentstatus: type,
                        momdocumenremark: this.editform.momremark,

                    }
                    // return console.log(obj);
                    this.loadingdialog = true
                    let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/insertOutWarehouse',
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
            this.editform.momdocumenremark = this.editform.momremark
            this.editform.momenterwarehouse = this.editform.momwarehouseid
            this.getck()


            await this.StorageReservoirArea()//查货位下拉数据


            this.queryTooling()//物料名称下拉
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryEnterWarehousemx/' + row.id,
            )//编辑明细数据
            this.tableDatadialog = res.data.enterWarehouseList


            this.tableDatadialog.map(item => {
                this.momfreightspacechange(item)
                if (item.momredrush == 1) {
                    item.selectdisable = true
                } else {
                    item.selectdisable = false
                }
            })
            this.heji()//计算数量合计
            this.getkqnumber(row)///获取行对应库存数量
            this.queryJobNumber()//查询工号     
            let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryUsers/' + this.editform.momapplicant,
            )
            this.momapplicantlist = res1.data.user
            this.Userschange(this.editform.momapplicant)
            this.loadingdialog = false
        },

        //获取仓库
        async getck() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryWarehouse/1',
            )
            this.queryWarehouseList = res.data.queryReportWarehouse

        },

        // 根据仓库ID 物料ID 查询货位
        async queryIntoStorageReservoirArea(wlid){
            let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryIntoStorageReservoirArea',
                {
                    "ckId": this.editform.momenterwarehouse,
                    "state": "2",
                    "wlId": wlid
                })
            if (res1.code == 200) {
                // console.log('根据仓库ID 物料ID 查询货位',res1)
                // row.momfreightspace
                // console.log(this.tableDatadialog[this.mommaterialnamechangeindex].momfreightspace)
                if(res1.data.queryIntoStorageReservoirAreaList.length>0){
                    this.StorageReservoirArealist = res1.data.queryIntoStorageReservoirAreaList
                    // this.tableDatadialog[this.mommaterialnamechangeindex].momfreightspace=this.StorageReservoirArealist[0].hwid
                }
               
            } else {
                this.$message({
                    message: res1.msg,
                    type: 'warning'
                });
            }
        },
        //物料名称下拉框
        async queryTooling(materialName) {
            let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryCkMaterial',
            // editform.momenterwarehouse
            // let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryTooling',
                {
                    "warehouse": this.editform.momenterwarehouse,
                    'pageSize': 10,
                    'pageNumber': 1,
                    'name':materialName
                })
            if (res1.code == 200) {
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
            this.editform.momenterwarehousetype = 1
            this.editform.momdocumenttime = moment(new Date()).format('YYYY-MM-DD')
            this.queryJobNumber()//查询工号
            this.getck()//查询仓库
            this.queryTooling() //查询物料下拉
            this.getUser()//查询当前用户
            let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/getCode',
            )
            this.editform.momdocumentcode= 'SLCK'+ res1.data.code



        },

        momfreightspacechange(row) {
            row.momreservoirarea = ''
            row.kqmc = ''
            this.StorageReservoirArealist.map(item => {
                if (item.hwid == row.momfreightspace) {
                    // console.log(item);
                    row.momreservoirarea = item.kqid
                    row.kqmc = item.kqmc
                }
            })
            this.getkqnumber(row)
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
                    state: 1
                }
            )
            // this.StorageReservoirArealist = res.data.queryIntoStorageReservoirAreaList
            this.tableDatadialog.map(item => {
                this.getkqnumber(item)
            })



        },
        // 获取工号
        async queryJobNumber() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/ReportLossReportOverflow/queryJobNumber',
                {  
                    //  houseId: this.editform.momenterwarehouse,
                    state: 0
                }
            )
            this.queryJobNumberList = res.data.queryJobNumberList


        },
        // 获取部件
        async momjobnumberchange() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/ReportLossReportOverflow/queryNumber',
                {
                    number: this.editform.momjobnumber,
                    state: 0
                }
            )
            this.bjhNumberList = res.data.queryJobNumberList
            console.log(res);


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
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryOutWarehouse',
                {
                    pageSize: this.isPagination.pageSize,
                    pageNumber: this.isPagination.pageNumber,
                    ...this.formInline,
                })
            if (res.code == 200) {
                this.loading = false
                this.tableData = res.data.warehousePageList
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
}</style>