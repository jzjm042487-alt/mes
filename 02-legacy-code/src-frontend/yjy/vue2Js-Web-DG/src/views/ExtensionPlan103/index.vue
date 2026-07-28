
<template>
    <div id="spmain">
        <el-container>
            <el-main>
                <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                    <div>
                
                        <el-form-item label="工作号">
                        <el-input clearable placeholder="工作号" style="width: 140px" @keyup.enter.native="search_click"
                            v-model="formInline.momjobnumber"></el-input>
                    </el-form-item>
                    <el-form-item label="项目名称">
                        <el-input clearable placeholder="项目名称" style="width: 140px" @keyup.enter.native="search_click"
                            v-model="formInline.momprojectname"></el-input>
                    </el-form-item>
                    <el-form-item label="部件图号">
                        <el-input clearable placeholder="部件图号" style="width: 140px" @keyup.enter.native="search_click"
                            v-model="formInline.mompartsdrawingnumber"></el-input>
                    </el-form-item>
                    <el-form-item label="部件名称">
                        <el-input clearable placeholder="部件名称" style="width: 140px" @keyup.enter.native="search_click"
                            v-model="formInline.mompartsdrawingname"></el-input>
                    </el-form-item>
                    <el-form-item label="零件图号">
                        <el-input clearable placeholder="零件图号" style="width: 140px" v-model="formInline.momcomponentdrawingno"
                            @keyup.enter.native="search_click"></el-input>
                    </el-form-item>
                    <el-form-item label="产线" >
                            <el-select clearable placeholder="产线" style="width: 140px" v-model="formInline.momlinename">
                                <el-option v-for="(item,index) in lineList " :label="item.momlinename" :value="item.momlinename" :key="index+'A'">
                                </el-option>
                            </el-select>

                        </el-form-item>
                        <el-form-item label="状态" >
                            <el-select clearable placeholder="状态"  multiple   v-model="formInline.momstatus">
                                <el-option  label="未开始" value="0" >
                                </el-option>
                                <el-option  label="生产中" value="1" >
                                </el-option>
                                <el-option  label="已完工" value="2" >
                                </el-option>
                            </el-select>

                        </el-form-item>
                    </div>
                    <div>
                        <el-form-item>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="search_click">筛选</button>
                        </el-form-item>
                    </div>
                </el-form>
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>机焊班计划103</h4>
                </div>

                <VTable :height="'40vh'" :isBorder="true" isType="selection" :loading="loading" :columns="columns" :table-data="tableData"
                    :isPagination="isPagination" :handleRow="true" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
                    @row-click="handleRowClick">
                    <template slot="momstatus" slot-scope="{row,index}">
                        <span v-if="row.momstatus == 0">未开始</span>
                        <span v-if="row.momstatus == 1">生产中</span>
                        <span v-if="row.momstatus == 2">已完工</span>
                    </template>
                    <template slot="momisfullturn" slot-scope="{row,index}">
                        <span v-if="row.momisfullturn == 1">整圈排产</span>
                        <span v-if="row.momisfullturn == 0">拼法排产</span>
                    </template>
                    <template slot="momcompletequantity" slot-scope="{row,index}">
                        {{ row.momcompletequantity }}
                    </template>
                    <template slot="dwc" slot-scope="{row,index}">
                        {{ row.momplanquantity - row.momcompletequantity }}
                    </template>
                    <template slot="momplanstarttimestr" slot-scope="{row,index}">
                        {{ formatdata(row.momplanstarttimestr) }}
                        <!-- <span>{{ moment(row.momplanstarttimestr).format('YYYYMMDD')}}</span> -->
                    </template>
                    <template slot="option" slot-scope="{row,index}">
                        <button class="btn  bgcolor" @click.stop="TKPlanReporting(row)" v-preventReClick
                            icon="el-icon-search">{{ row.momstatus == 2 ? '查看' : '报工' }}</button>
                    </template>
                </VTable>
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>拼法明细</h4>
                </div>
                <VTable :height="'40vh'" :isBorder="true" :loading="loadingxq" :columns="columnsxq"
                    :table-data="tableDataxq">

                </VTable>
            </el-main>
        </el-container>
        <PlanReporting @search_click="search_click" ref="planreporting"></PlanReporting>
    </div>
</template>
<script>
import moment from 'moment';
import VTable from "@/components/Table_Component/Table_Component.vue";
import PlanReporting from "./PlanReporting.vue";
export default {
    components: {
        moment,
        VTable,
        PlanReporting,
    },
    data() {
        return {
            formInline: { momlinename: '' ,momprojectname:'',mompartsdrawingname:"",momcomponentdrawingno:'',momjobnumber:'',momstatus:['0','1']},
            loading: false,
            loadingxq: false,
            columns: [
                {
                    label: "状态",
                    prop: "momstatus",
                    align: "center",
                    slot: 'momstatus',
                },
                {
                    label: "模式",
                    prop: "momisfullturn",
                    align: "center",
                    slot: 'momisfullturn'
                },
                {
                    label: "计划日期",
                    prop: "momplanstarttimestr",
                    align: "center",
                    slot: 'momplanstarttimestr',
                    width: '130px'
                },
                {
                    label: "产线",
                    prop: "momlinename",
                    align: "center",
                    width: '100px'
                },
                {
                    label: "班组",
                    prop: "momteamname",
                    align: "center",
                    width: '100px'
                },
                // {
                //     label: "班次",
                //     prop: "momprojectname",
                //     align: "center",
                //     width: '120px'
                // },
                // {
                //     label: "落料单号",
                //     prop: "momblankingid",
                //     align: "center",
                //     width: '150px'
                // },
                {
                    label: "拼法",
                    prop: "momspellingdetail",
                    align: "center",
                    width: '280px'
                },
                {
                    label: "计划数量",
                    prop: "momplanquantity",
                    align: "center",
                },
                {
                    label: "完成数量",
                    prop: "momcompletequantity",
                    align: "center",
                    slot: "momcompletequantity"
                },
                {
                    label: "待完成量",
                    // prop: "dwc",
                    align: "center",
                    slot: 'dwc'
                },
                {
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                    width: '90px'
                },
                {
                    label: "项目名称",
                    prop: "momprojectname",
                    align: "center",
                    width: '120px'
                },
                {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                    width: '140px'
                },
                {
                    label: "部件名称",
                    prop: "mompartsdrawingname",
                    align: "center",
                    width: '140px'
                },
                {
                    label: "零件图号",
                    prop: "momcomponentdrawingno",
                    align: "center",
                    width: '130px'
                },
                {
                    label: "元件图号",
                    prop: "",
                    align: "center",
                    width: '120px'
                },
                {
                    label: "操作",
                    prop: "option",
                    align: "center",
                    width: '100px',
                    slot: 'option',
                    fixed: 'right',
                },
            ],
            columnsxq: [
                {
                    label: "状态",
                    prop: "completestatus",
                    align: "center",
                },
                {
                    label: "在制品特征",
                    prop: "articlesinprocesstrait",
                    align: "center",
                },
                {
                    label: "需求数量",
                    prop: "momplanquantity",
                    align: "center",
                },
                {
                    label: "库存量",
                    prop: "inventoryquantity",
                    align: "center",
                },
            ],
            tableData: [],
            isPagination: {//分页
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            tableDataxq: [],
            lineList: [],
        }
    },
    created() {
        this.getdata()
    },
    methods: {
        //格式化时间
        formatdata(value) {
            let date = moment(value).format('YYYY-MM-DD')
            return date
        },

        TKPlanReporting(row) {
            this.$refs.planreporting.init(row)
        },
        async getdata() {
            //获取主页数据
            this.loading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan103/findExtensionPlanList' + '/' + this.isPagination.pageSize + "/" + this.isPagination.pageNumber, {
                ...this.formInline,
                momstatus:this.formInline.momstatus.toString()
            })
            this.tableData = res.data
            this.isPagination.total = res.totality
            this.loading = false
            //获取产线下拉数据
            let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan103/findProductionLineInfoList', {
            })
            this.lineList = res1.data

        },

        //查询数据
        search_click() {
            this.tableDataxq=[]
            this.getdata()
        },

        async handleRowClick(row) {
            this.loadingxq = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan103/findExtensionPlanDetailList', {
                id: row.id,
                momspellingdetail: row.momspellingdetail,
                momplanquantity: row.momplanquantity,

            })
            this.tableDataxq = res.data
            this.loadingxq = false
        },
        // 一页显示条数
        handlePageSize(e) {
            console.log("一页显示条数", e);
            this.isPagination.pageSize = e;
            this.getdata()
        },
        handlePageNumber(e) {
            console.log("页码", e);
            this.isPagination.pageNumber = e;
            this.search_click()
        },
    }
}
</script>
<style>
#spmain {
    padding: 10px
}

.MainHeader {
    display: flex;
    justify-content: space-between
}
</style>