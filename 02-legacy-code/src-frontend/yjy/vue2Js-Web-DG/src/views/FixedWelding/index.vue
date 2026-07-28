<template>
    <div id="spmain">
        <el-container>
            <el-main>
                <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                    <div>
                        <el-form-item label="工作号">
                            <el-input clearable placeholder="工作号" style="width: 140px" @keyup.enter.native="search_click"
                                v-model="formInline.jobnumber"></el-input>
                        </el-form-item>
                        <el-form-item label="部件图号">
                            <el-input clearable placeholder="部件图号" style="width: 140px" @keyup.enter.native="search_click"
                                v-model="formInline.partsdrawingnumber"></el-input>
                        </el-form-item>
                        <el-form-item label="零件图号">
                            <el-input clearable placeholder="零件图号" style="width: 140px"
                                v-model="formInline.componentdrawingnumber" @keyup.enter.native="search_click"></el-input>
                        </el-form-item>
                        <el-form-item label="项目计划日期">
                            <!-- <el-date-picker value-format="yyyy-MM" type="years" v-model="formInline.momplanstarttimestr" >
                            </el-date-picker> -->
                            <SelectMonths ref="selectMonths" v-model="formInline.scrollplandatestr1" placeholder="请选择月份"
                                @submitBtn="submitBtn" value-format="yyyy-MM" @resetBtn="resetBtn" />
                            <!-- <el-date-picker value-format="yyyy-MM-dd" v-model="formInline.momplanstarttimestr" type="date"
                           ></el-date-picker> -->
                        </el-form-item>
                        <!-- <el-form-item label="规格">
                            <el-input clearable placeholder="规格" style="width: 140px" v-model="formInline.diameter"
                                @keyup.enter.native="search_click"></el-input>
                        </el-form-item> -->
                        <el-form-item label="状态">
                            <el-select multiple clearable placeholder="审批状态" v-model="formInline.checkstatus">
                                <el-option label="未审批" value="0">
                                </el-option>
                                <el-option label="已撤销" value="1">
                                </el-option>
                                <el-option label="生产中" value="3">
                                </el-option>
                                <el-option label="已驳回" value="2">
                                </el-option>
                                <el-option label="已完成" value="4">
                                </el-option>
                                <el-option label="待报工" value="5">
                                </el-option>
                            </el-select>
                        </el-form-item>
                    </div>
                    <div>
                        <el-form-item>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="search_click">查询</button>
                        </el-form-item>
                        <el-form-item>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="add_Click">新增</button>
                        </el-form-item>
                        <el-form-item>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="edit_Click">修改</button>
                        </el-form-item>
                        <el-form-item> <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="sp_Click">审核</button>
                        </el-form-item>
                        <el-form-item> <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="cx_click">撤销</button>
                        </el-form-item>
                        <el-form-item> <button class="btn  bgcolor" v-preventReClick @click="bg_Click"
                                icon="el-icon-search">报工</button>
                        </el-form-item>
                        <el-form-item>
                        </el-form-item>
                    </div>
                </el-form>
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>固定焊</h4>
                </div>
                <div></div>
                <VTable :height="'300px'" :isBorder="true" isType="selection" :loading="loading" :columns="columns"
                    :table-data="tableData" :isPagination="isPagination" @handlePageSize="handlePageSize"
                    @handlePageNumber="handlePageNumber" @selection-change="handleSelectionChange"
                    @row-click="handleRowClick">
                    <template slot="qtydj" slot-scope="{row}">
                        <span>{{ row.qty ? row.qty * 2 : '' }}</span>

                    </template>
                    <template slot="qty" slot-scope="{row}">
                        <span style="color: rgb(219, 6, 95)" v-if="row.selectdisable">{{ row.qty }}</span>
                        <span v-else>{{ row.qty }}</span>
                    </template>
                    <template slot="finishednum" slot-scope="{row}">
                        <span style="color: rgb(219, 6, 95)" v-if="row.selectdisable">{{ row.finishednum }}</span>
                        <span v-else>{{ row.finishednum }}</span>
                    </template>
                    <template slot="wasteqty" slot-scope="{row}">
                        <span style="color: rgb(219, 6, 95)" v-if="row.selectdisable">{{ row.wasteqty }}</span>
                        <span v-else>{{ row.wasteqty }}</span>
                    </template>
                    <template slot="momapprovestatus" slot-scope="{row}">
                        <span>{{ row.momapprovestatus === '0' ? '未审批' : '已审批' }}</span>
                    </template>
                    <template slot="UnfinishedQuantity" slot-scope="{row}">
                        <span style="color: rgb(219, 6, 95)" v-if="row.selectdisable">{{ row.qty ? row.qty - row.finishednum
                            : '' }}</span>
                        <span v-else>{{ row.qty ? row.qty - row.finishednum : '' }}</span>
                    </template>
                    <template slot="processname" slot-scope="{row}">
                        <span style="color: rgb(127, 146, 255);" v-if="row.processname == '固定焊（角焊缝）'">{{
                            row.processname }}</span>
                        <span style="color: rgb(8, 124, 29)" v-else-if="row.processname == '固定焊（对接焊）'">{{ row.processname
                        }}</span>
                        <span style="color: rgb(219, 6, 95)" v-else>{{ row.processname }}</span>
                    </template>
                    <template slot="checkstatus" slot-scope="{row}">
                        <span v-if="row.checkstatus == 0"> 待审核</span>
                        <span v-if="row.checkstatus == 1">已撤销</span>
                        <span v-if="row.checkstatus == 2">已驳回</span>
                        <span v-if="row.checkstatus == 3"> 生产中</span>
                        <span v-if="row.checkstatus == 4"> 已完成</span>
                        <span v-if="row.checkstatus == 5"> 待报工</span>
                    </template>
                </VTable>
                <el-row :gutter="20">
                    <el-col :span="12">
                        <div class="table-header fx-b-c">
                            <div class="fx" style="align-items: baseline;">
                                <span class="f-title-icon f-text-orna-manage">
                                    <i class="f-icon f-icon-page-title-administer"></i>
                                </span>
                                <h4>报工明细</h4>
                            </div>
                        </div>
                        <VTable :height="'300px'" :highlightCurrentRow="true" :isBorder="true" :loading="loadingxq"
                            :columns="columnsxq" :table-data="tableDataxq" @row-click="handleRowClickxq">
                        </VTable>
                    </el-col>
                    <el-col :span="12">
                        <div class="table-header fx-b-c">
                            <div class="fx" style="align-items: baseline;">
                                <span class="f-title-icon f-text-orna-manage">
                                    <i class="f-icon f-icon-page-title-administer"></i>
                                </span>
                                <h4>报工焊口编号明细</h4>
                            </div>
                            <div class="fx fx-group">
                                <button class="btn  bgcolor" v-preventReClick @click="fxbg_Click"
                                    icon="el-icon-search">返修报工</button>
                            </div>
                        </div>
                        <VTable :clickRowSelcect="false" :height="'300px'" :isBorder="true" isType="selection"
                            :loading="loadingxqbh" :columns="columnsxqbh" :table-data="tableDataxqbh"
                            @selection-change="handleSelectionChangexqbh">

                        </VTable>
                    </el-col>
                </el-row>


            </el-main>
        </el-container>
        <el-dialog title="确认所选数据返修?" :visible.sync="dialogVisible" width="20%" height="30px" :before-close="handleClose">
            <div style="display: flex;" v-if="!selectXQ.momweldingnumber">
                <div style="width: 150px;">请填写返修数：</div>
                <el-input v-model="momcompletedquantno"
                    onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" type="number" min="1"
                    label="返修数"></el-input>
            </div>
            <span slot="footer" class="dialog-footer">
                <el-button @click="handleClose">取 消</el-button>
                <el-button type="primary" @click="savefxbg">确 定</el-button>
            </span>
        </el-dialog>
        <AddReview @search_click="search_click" ref="addreview"></AddReview>
        <Reporting @search_click="search_click" ref="reporting"></Reporting>
        <RepairReport ref="repairreport"></RepairReport>
    </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import AddReview from "./AddReview.vue";
import Reporting from "./Reporting.vue";
import RepairReport from "./RepairReport.vue";
import SelectMonths from '@/components/SelectMonths'
export default {
    components: {
        VTable,
        AddReview,
        Reporting,
        RepairReport,
        SelectMonths
    },
    data() {
        return {
            momcompletedquantno: 1,//返修数
            dialogVisible: false,
            formInline: { jobnumber: '', partsdrawingnumber: "", checkstatus: ['3', '5'], componentdrawingnumber: '', scrollplandatestr1: '' },//搜索的内容
            loading: false,//表格加载
            loadingxq: false,//表格加载
            loadingxqbh: false,//表格加载
            columns: [
                {
                    label: "项目名称",
                    prop: "projectname",
                    align: "center",
                    width: '100px'
                },
                {
                    label: "工号",
                    prop: "jobnumber",
                    align: "center",
                    width: '100px'
                },
                {
                    label: "部件图号",
                    prop: "partsdrawingnumber",
                    align: "center",
                    width: '130px'
                },
                {
                    label: "零件图号",
                    prop: "componentdrawingnumber",
                    align: "center",
                    width: '300px'
                },
                {
                    label: "材质",
                    prop: "material",
                    align: "center",
                    width: '150px'
                },
                {
                    label: "外径",
                    prop: "diameter",
                    align: "center",
                    width: '80px'
                },
                {
                    label: "壁厚",
                    prop: "wallthick",
                    align: "center",
                    width: '80px'
                },
                {
                    label: "焊接工序",
                    prop: "processname",
                    align: "center",
                    width: '150px',
                    slot: 'processname'
                }, {
                    label: "倒角数",
                    prop: "qty",
                    align: "center",
                    slot: "qtydj",
                },
                {
                    label: "焊口总数",
                    prop: "qty",
                    align: "center",
                    width: '80px',
                    slot: 'qty'
                },
                {
                    label: "完成数",
                    prop: "finishednum",
                    align: "center",
                    width: '70px',
                    slot: 'finishednum'
                },
                {
                    label: "返修数",
                    prop: "wasteqty",
                    align: "center",
                    width: '70px',
                    slot: 'wasteqty'
                },
                {
                    label: "待完成数",
                    prop: "UnfinishedQuantity",
                    align: "center",
                    width: '90px',
                    slot: 'UnfinishedQuantity'
                },
                {
                    label: "状态",
                    prop: "checkstatus",
                    align: "center",
                    slot: 'checkstatus',
                    width: '100px'

                },
                {
                    label: "制单时间",
                    prop: "momcreateeditcreated",
                    align: "center",
                    width: '180px'
                },
                {
                    label: "项目计划时间",
                    prop: "scrollplandatestr",
                    align: "center",
                    width: '180px'
                },
                {
                    label: "备注",
                    prop: "remark",
                    align: "center",
                    width: '150px'
                },
                {
                    label: "驳回原因",
                    prop: "reason",
                    align: "center",
                    width: '150px'
                },
            ],//表格头
            columnsxq: [
                {
                    label: "焊接工步",
                    prop: "momprocessname",
                    align: "center",
                },
                {
                    label: "焊口编号",
                    prop: "momweldingnumber",
                    align: "center",
                },
                {
                    label: "报工人",
                    prop: "mompeportingworker",
                    align: "center",
                },
                {
                    label: "报工焊口数",
                    prop: "momcompletedquantno",
                    align: "center",
                },
                {
                    label: "报工时间",
                    prop: "momendtimewg",
                    align: "center",
                },
                // {
                //     label: "返修人",
                //     prop: "reason",
                //     align: "center",
                //     width: '100px'
                // },
                {
                    label: "返修数",
                    prop: "momby1",
                    align: "center",
                    width: '100px'
                },
                // {
                //     label: "返修时间",
                //     prop: "reason",
                //     align: "center",
                //     width: '100px'
                // },
            ],
            columnsxqbh: [
                {
                    label: "焊口编号",
                    prop: "weldingnumber",
                    align: "center",
                },
                {
                    label: "返修人",
                    prop: "momemployeeid",
                    align: "center",
                },
                {
                    label: "返修数",
                    prop: "momrepairsnumber",
                    align: "center",
                },
                {
                    label: "返修时间",
                    prop: "momcreateeditcreated",
                    align: "center",
                },
            ],
            tableData: [],//表格数据
            isPagination: {//分页
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            tableDataxq: [],
            tableDataxqbh: [
            ],//表格数据
            isPaginationxq: {//分页
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            Selectdata: [],
            Selectdataxqbh: [],
            selectXQ: {},
            loading1: false,
            dialogVisible: false
        }
    },
    created() {
        this.getmindata()
    },
    methods: {
        submitBtn(val) {
            const months = JSON.parse(JSON.stringify(val))
            const monthsArr = months.map(item => {
                return item
            })
            this.formInline.scrollplandatestr1 = monthsArr.join(',')
        },
        resetBtn() {
            this.formInline.scrollplandatestr1 = null
        },
        handleClose() {
            this.dialogVisible = false
            this.momcompletedquantno = 1
        },
        async cx_click() {
            if (this.Selectdata.length == 0) {
                return this.$message({
                    message: '请选择撤销数据',
                    type: 'warning'
                });
            }
            let flag = false
            this.Selectdata.map(item => {
                if (item.checkstatus !== '0' && item.checkstatus !== '2') {
                    flag = true
                }

            })
            if (flag) {
                return this.$message({
                    message: '待审核和已驳回的数据才能撤销',
                    type: 'warning'
                });
            }


            let ids = this.Selectdata.map(item => {
                return item.id
            })

            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/deleteWeldingTask', { id: ids.toString() },)
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'

                });
                this.search_click()
            } else {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
        },
        //主表行点击事件
        async handleRowClick(row) {
            if (row.selectdisable) {
                return
            }
            this.loadingxq = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/weldingTaskReportRecords', {
                id: row.id
            })
            this.tableDataxqbh = []
            this.selectXQ = {}
            this.tableDataxq = res.data
            this.loadingxq = false
        },
        async handleRowClickxq(row) {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/findRepairReportRecords', {
                id: row.id

            })

            this.selectXQ = row
            this.loadingxqbh = true
            if (!row.momweldingnumber) {
                //焊口编号没有
                this.tableDataxqbh = res.data.map(item => {
                    return {
                        ...row,//先传这个不然后面会被覆盖
                        momrepairsnumber: item.momcompletedquantno,//回显返修数
                        momemployeeid: item.momemployeeid, //回显返修人
                        momcreateeditcreated: item.momcreateeditcreated,//时间
                        selectdisable: true,

                    }
                })

                return this.loadingxqbh = false

            }
            //焊口编号有 对焊口有编号进行解析
            let weldingnumber = row.momweldingnumber
            let a = weldingnumber.substring(0, weldingnumber.indexOf('-'))//截取焊口起始编号
            let b = weldingnumber.substring(weldingnumber.indexOf('-') + 1)//截取焊口结束编号
            let c = Number(b) - Number(a)//相减
            let list = []
            let index = 1
            for (index; index <= c + 1; index++) {//相减的就是几条焊口编号数据进行循环
                if (res.data.length != 0) {
                    let fxdata = {}
                    res.data.map(item => {
                        if (item.momby1 == index) {//判断是否报修过了接口数据进行对比，有就加进去没有就不加，对有的进行多选控制
                            fxdata = {
                                selectdisable: true,
                                momrepairsnumber: item.momcompletedquantno,//回显返修数
                                momemployeeid: item.momemployeeid,//回显返修人
                                momcreateeditcreated: item.momcreateeditcreated,//时间
                            }
                        }

                    })
                    list.push({ weldingnumber: index, ...row, ...fxdata })
                } else {
                    list.push({ weldingnumber: index, ...row })
                }
            }
            this.tableDataxqbh = list

            this.loadingxqbh = false
        },
        add_Click() {
            this.$refs.addreview.init('add')
        },
        //审批打开弹框
        sp_Click() {
            if (this.Selectdata.length == 0) {
                return this.$message({
                    message: '请选择审批数据',
                    type: 'warning'
                });
            }
            let flag = false
            this.Selectdata.map(item => {
                if (item.checkstatus !== '0' && item.checkstatus !== '2') {
                    flag = true
                }

            })
            if (flag) {
                return this.$message({
                    message: '审核数据为待审核或者驳回才可以审核',
                    type: 'warning'
                });
            }
            this.$refs.addreview.init('sp', this.Selectdata)
        },
        //修改打开弹框
        edit_Click() {
            if (this.Selectdata.length == 0) {
                return this.$message({
                    message: '请选择修改数据',
                    type: 'warning'
                });
            }
            let flag = false
            this.Selectdata.map(item => {
                if (item.checkstatus !== '0' && item.checkstatus !== '2') {
                    flag = true
                }

            })
            if (flag) {
                return this.$message({
                    message: '待审核和驳回数据才可以修改',
                    type: 'warning'
                });
            }
            this.$refs.addreview.init('edit', this.Selectdata)
        },
        bg_Click() {
            if (this.Selectdata.length !== 1) {
                return this.$message({
                    message: '请选择一条报工数据',
                    type: 'warning'
                });
            }
            if (this.Selectdata[0].checkstatus != 5 && this.Selectdata[0].checkstatus !== '3') {
                return this.$message({
                    message: '请选择待报工或生产中的数据',
                    type: 'warning'
                });
            }
            this.$refs.reporting.init(this.Selectdata[0])
        },
        async fxbg_Click() {

            if (Object.keys(this.selectXQ).length == 0) {//判断是否有选择报工明细数据
                return this.$message({
                    message: '请选择报工明细数据',
                    type: 'warning'
                });
            }
            if (this.selectXQ.momweldingnumber && this.Selectdataxqbh.length == 0) {//判断是否有编号，没有编号就整单，有编号就得勾选编号
                return this.$message({
                    message: '请选择焊口编号明细数据',
                    type: 'warning'
                });
            }
            // else if (!this.selectXQ.momweldingnumber && !this.tableDataxqbh[0].momrepairsnumber) {
            //     return this.$message({
            //         message: '请填写返修数',
            //         type: 'warning'
            //     });
            // }
            //这里询问是否确认返修，没有编号的需要填写返修数量
            // this.$prompt('请填写返修数', '确认所选数据进行返修吗', {
            //     confirmButtonText: '确定',
            //     cancelButtonText: '取消',

            // }).then(({ value }) => {
            //     this.savefxbg()
            // }).catch(() => {
            //     this.$message({
            //         type: 'info',
            //         message: '取消输入'
            //     });
            // });
            this.dialogVisible = true
        },
        async savefxbg() {
            console.log(this.momcompletedquantno);
            if (!this.momcompletedquantno) {
                return this.$message({
                    message: '请填写返修数',
                    type: 'warning'
                });
            }
            let allfxs = 0
            this.tableDataxqbh.map(item => {
                allfxs += Number(item.momrepairsnumber)
                console.log(Number(this.selectXQ.momcompletedquantno), Number(allfxs));
            })
            // 总焊口数-总报的返修数不能小于当前输入的返修数
            if (Number(this.selectXQ.momcompletedquantno) - Number(allfxs) < Number(this.momcompletedquantno) && !this.selectXQ.momweldingnumber) {
                return this.$message({
                    message: '填写返修数超过可报返修数',
                    type: 'warning'
                });
            }
            let list = []
            if (this.selectXQ.momweldingnumber) {//有编号吧明细数据封装到数组里面加对应编号和编号数量
                list = this.Selectdataxqbh.map(item => {
                    return {
                        ...item,
                        momsingleweldingnumber: item.weldingnumber,//有编号的编号
                        momrepairsnumber: 1//有编号的返修数量为1
                    }
                })
            } else {
                //没有编号就传当前明细数据加上返修数量，返修数量字段已经加入了并且可以修改
                list = [{ ...this.selectXQ, momrepairsnumber: this.momcompletedquantno }]
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/weldingTaskRepairReport',
                list
            )
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'

                });
                this.handleClose()
                this.tableDataxq = []
                this.tableDataxqbh = []
                this.search_click()
            } else {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }

            // this.$refs.repairreport.init(this.Selectdataxqbh)
        },
        async getmindata() {
            let obj = { ...this.formInline }
            obj.checkstatus = obj.checkstatus.toString()
            this.loading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/findWeldingTaskList/' + this.isPagination.pageSize + "/" + this.isPagination.pageNumber, {
                // pageNum:this.isPagination.pageNumber,
                // pageSize:this. isPagination.pageSize,
                ...obj

            })

            if (res.data.length > 0) {
                let allHKZS = 0
                let allWCS = 0
                let allFXS = 0
                res.data.map(item => {
                    item.material = item.mrl
                    allHKZS += Number(item.qty)
                    allWCS += Number(item.finishednum)
                    allFXS += Number(item.wasteqty)
                })
                res.data.push({
                    processname: '合计：',
                    qty: allHKZS,
                    finishednum: allHKZS,
                    wasteqty: allFXS,
                    selectdisable: true
                })

            } this.tableData = res.data
            this.isPagination.total = res.totality
            this.loading = false
        },

        // 获取选中的ids
        handleSelectionChange(e) {
            this.Selectdata = e
        },
        handlePageNumber(e) {
            console.log("页码", e);
            this.isPagination.pageNumber = e;
            this.getmindata()
        },
        // 一页显示条数
        handlePageSize(e) {
            console.log("一页显示条数", e);
            this.isPagination.pageSize = e;
            this.getmindata()
        },
        // 获取选中的ids
        handleSelectionChangexqbh(e) {
            this.Selectdataxqbh = e

        },
        handlePageNumberxq(e) {
            console.log("页码", e);
            this.isPagination.pageNumber = e;
        },
        // 一页显示条数
        handlePageSizexq(e) {
            console.log("一页显示条数", e);
            this.isPagination.pageSize = e;
            this.getmindata()
        },
        search_click() {
            this.loading=true
            setTimeout( ()=> {
                this.getmindata()
            }, 500);
            this.tableDataxq = []
            this.tableDataxqbh = []
        }
    },


}
</script>
<style scoped>
#spmain {
    padding: 10px
}

.MainHeader {
    display: flex;
    justify-content: space-between
}

.bgxqclass {
    /* display: flex; */

    .bgmxtable {
        width: 880px;
        margin-right: 50px;
    }

}
</style>