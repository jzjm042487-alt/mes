
<template>
    <div id="spmain">
        <el-container>
            <el-main>
                <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                    <div>
                    <el-form-item label="工号">
                        <el-input clearable placeholder="工号" style="width: 140px" @keyup.enter.native="search_click"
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
                    <el-form-item label="工位" >
                            <el-select clearable placeholder="工位" filterable @change="search_click" style="width: 140px" v-model="formInline.momlinename">
                                <el-option v-for="(item,index) in lineList " :label="item.momlinename" :value="item.momlinename" :key="index+'A'">
                                </el-option>
                            </el-select>
                        </el-form-item>
                        <el-form-item label="状态" >
                            <el-select clearable placeholder="状态"  multiple @change="search_click"  v-model="formInline.momstatus">
                                <el-option  label="未开始" value="0" >
                                </el-option>
                                <el-option  label="生产中" value="1" >
                                </el-option>
                                <el-option  label="已完工" value="2" >
                                </el-option>
                            </el-select>
                        </el-form-item>
                        <el-form-item label="任务类型" >
                            <el-select clearable placeholder="任务类型" disabled  @change="search_click"  v-model="formInline.mommachineweldtype">
                                <el-option  label="机焊" value="0" >
                                </el-option>
                                <el-option  label="手氩" value="1" >
                                </el-option>
                                <!-- <el-option  label="已完工" value="2" >
                                </el-option> -->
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
                    <h4>102机焊班计划</h4>
                </div>

                <VTable :height="'40vh'" :isBorder="true" isType="selection" :loading="loading" :columns="columns" :table-data="tableData"
                    :isPagination="isPagination" :handleRow="true" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
                    @row-click="handleRowClick">
                    <template slot="momweldtype" slot-scope="{row}">
                        <span v-if="row.momweldtype == 0">正焊</span>
                        <span v-if="row.momweldtype == 1">反焊</span>
                    </template>
                    <template slot="momstatus" slot-scope="{row}">
                        <el-tag v-if="row.momstatus == '0'" type="warning" effect="dark">未开始</el-tag>
                        <el-tag v-if="row.momstatus == '1'" type="" effect="dark">生产中</el-tag>
                        <el-tag v-if="row.momstatus == '2'" type="success" effect="dark">已完工</el-tag>
                        <!-- <span v-if="row.momstatus == 0">未开始</span>
                        <span v-if="row.momstatus == 1">生产中</span>
                        <span v-if="row.momstatus == 2">已完工</span> -->
                    </template>
                    <template slot="bb_momstatus" slot-scope="{row}">
                      <el-tag v-if="row.momrepairweld == '1'" type="success" effect="dark">是</el-tag>
                      <el-tag v-else type="warning" effect="dark">否</el-tag>
                    </template>
                    <template slot="momisfullturn" slot-scope="{row}">
                        <span v-if="row.momisfullturn == 1">整圈排产</span>
                        <span v-if="row.momisfullturn == 0">拼法排产</span>
                    </template>
                    <template slot="momproductionlinesid" slot-scope="{row}">
                        <el-select placeholder="工位" filterable  @change="momproductionlinesid_change(row)" style="width: 90%" v-model="row.momproductionlinesid">
                                <el-option v-for="(item,index) in lineList " :label="item.momlinename" :value="item.id" :key="index+'A'">
                                </el-option>
                         </el-select>
                    </template>
                   
                    <template slot="momcompletequantity" slot-scope="{row}">
                        {{ row.momcompletequantity||'-' }}
                    </template>
                    <template slot="momteamname" slot-scope="{row}">
                        {{ row.momteamname||'-' }}
                    </template>
                    <template slot="momnos" slot-scope="{row}">
                        {{ row.momnos||'-' }}
                    </template>
                    <template slot="dwc" slot-scope="{row}">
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
            formInline: { momlinename: '' ,momprojectname:'',mompartsdrawingname:"",momcomponentdrawingno:'',momjobnumber:'',momstatus:['0','1'],mommachineweldtype:'0'},
            loading: false,
            loadingxq: false,
            columns: [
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
                    label: "焊接方向",
                    prop: "momstatus",
                    align: "center",
                    slot: 'momweldtype',
                },
                {
                    label: "元件图号",
                    prop: "jhno",
                    align: "center",
                    width: '120px'
                },
                {
                    label: "补报标识",
                    prop: "momstatus",
                    align: "center",
                    slot: 'bb_momstatus',
                },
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
                    label: "工位(可编辑)",
                    prop: "momproductionlinesid",
                    slot: 'momproductionlinesid',
                    align: "center",
                    width: '250px'
                },
                {
                    label: "计划日期",
                    prop: "momplanstarttimestr",
                    align: "center",
                    slot: 'momplanstarttimestr',
                    width: '130px'
                },
              
                {
                    label: "班组",
                    prop: "momteamname",
                    align: "center",
                    slot:'momteamname',
                    width: '120px'
                },
                {
                    label: "管段号",
                    prop: "momnos",
                    slot:'momnos',
                    align: "center",
                    width: '120px'
                },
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
        // 修改工位
      async momproductionlinesid_change(row){
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/updateMomproductionlines'+'/'+row.id+"/"+ row.momproductionlinesid,{})
            if(res.code==200){
                this.$message({ message: res.msg, type: 'success' }); 
                this.getdata() 
            }else{
                this.$message({ message: res.msg, type: 'error' }); 
            }
        },  
        //格式化时间
        formatdata(value) {
            let date = moment(value).format('YYYY-MM-DD')
            return date
        },

      TKPlanReporting (row) {
            this.$refs.planreporting.init(row)
            this.$refs.planreporting.getdata(row)
            
        },
        async getdata() {
            //获取主页数据
            this.loading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/findExtensionPlanList' + '/' + this.isPagination.pageSize + "/" + this.isPagination.pageNumber, {
                ...this.formInline,
                momstatus:this.formInline.momstatus.toString()
            })
            this.tableData = res.data
            this.isPagination.total = res.totality
            this.loading = false
            //获取产线下拉数据
            let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/findProductionLineInfoList', {
            })
            if(res1.data.length>0){
                let lineArr=[]
                res1.data.forEach(item => {
                    if (item.momlinename.includes('机焊线')) {
                        lineArr.push(item)
                    }
                });
                this.lineList = lineArr
            }else{
                this.lineList = []
            }
            
        },

        //查询数据
        search_click() {
            this.tableDataxq=[]
            this.isPagination.pageNumber=1
            this.getdata()
        },

        async handleRowClick(row) {
            this.loadingxq = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/findExtensionPlanDetailList', {
                id: row.id,
                momspellingdetail: row.momspellingdetail,
                momplanquantity: row.momplanquantity,

            })
            this.tableDataxq = res.data
            this.loadingxq = false
        },
        // 一页显示条数
        handlePageSize(e) {
            this.isPagination.pageSize = e;
            this.getdata()
        },
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.getdata()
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