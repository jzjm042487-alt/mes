
<template>
    <div id="spmain">
        <el-container>
            <el-main>
                <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                    <div>
                    <el-form-item label="日期">
                        <el-date-picker @change="search_clickmain" value-format="yyyy-MM-dd" v-model="formInline.searchbegindate" type="daterange"
                            range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期">
                        </el-date-picker>
                    </el-form-item>
                    <el-form-item label="工作号">
                        <el-input clearable placeholder="工作号" style="width: 140px" @keyup.enter.native="search_clickmain"
                            v-model="formInline.momjobnumber"></el-input>
                    </el-form-item>
                    <el-form-item label="部件图号">
                        <el-input clearable placeholder="部件图号" style="width: 140px" @keyup.enter.native="search_clickmain"
                            v-model="formInline.mompartsdrawingnumber"></el-input>
                    </el-form-item>
                    <el-form-item label="生产状态" style="margin-right:40px ;">
                        <el-select style="width: 140px"  @change="search_clickmain" clearable placeholder="状态" v-model="formInline.productionstatus">
                            <el-option label="未开工" value="1">
                            </el-option>
                            <el-option label="已开工" value="2">
                            </el-option>
                            <el-option label="已完成" value="3">
                            </el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item label="计划年度：">
                            <el-date-picker style="width:100px" v-model="formInline.searchyear" @change="search_clickmain"
                                type="year" placeholder="年度">
                            </el-date-picker>
                        </el-form-item>
                        <!-- filterable -->
                        <el-form-item label="计划月度：">
                            <el-select style="width:100px" v-model="formInline.searchmonth" @change="search_clickmain"
                                clearable size="mini" placeholder="月度">
                                <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                                    :value="item.id"></el-option>
                            </el-select>
                        </el-form-item>
                    </div>
                    <div>
                        <el-form-item>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="search_clickmain">查询</button>
                        </el-form-item>
                    </div>
                </el-form>
                <VTable height="40vh" :highlightCurrentRow="true"   :isBorder="true"  :loading="loadingmain" :columns="columnsmain" :table-data="tableDatamain"
                    :isPagination="isPaginationmain" @handlePageSize="handlePageSizemain" @handlePageNumber="handlePageNumbermain"
                    @row-click="handleRowClick" >
                    <template slot="xfzt" slot-scope="{row}">
                        <el-tag v-if="row.xfzt == '1'" type="warning" effect="dark">未下发</el-tag>
                        <el-tag v-else-if="row.xfzt == '2'" type="" effect="dark">部分下发</el-tag>
                        <el-tag v-if="row.xfzt == '3'" type="success" effect="dark">已全部下发</el-tag>
                    </template>
                    <template slot="productionstatus" slot-scope="{row}">
                        <el-tag v-if="row.productionstatus == '1'" type="warning" effect="dark">未开始</el-tag>
                        <el-tag v-else-if="row.productionstatus == '2'" type="" effect="dark">生产中</el-tag>
                        <el-tag v-if="row.productionstatus == '3'" type="success" effect="dark">已完成</el-tag>
                    </template>
                    <template slot="begindate" slot-scope="{row}">
                        <span>{{ row.begindate.substr(0, 10) }}</span>
                    </template>
                    <template slot="enddate" slot-scope="{row}">
                        <span>{{ row.enddate.substr(0, 10) }}</span>
                    </template>
                    <template slot="xfstate" slot-scope="{row}">
                        <span>{{ row.momgrade ? '已下发' : '未下发' }}</span>
                    </template>
                    <template slot="ljmx" slot-scope="{row}">
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            @click.stop="openhandleRowClick(row)">查看明细</button>
                    </template>
                </VTable>
                <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>管屏信息</h4>
                    </div>
                <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                    <div>
                        <el-form-item label="下发状态" style="margin-right:40px ;">
                            <el-select :disabled="!this.handleRow.partorderplanid" style="width: 140px"  @change="search_click"  clearable placeholder="状态" v-model="formInline.gpxfstaue">
                                <el-option label="未下发" value="0">
                                </el-option>
                                <el-option label="已下发" value="1">
                                </el-option>
                            </el-select>
                        </el-form-item>
                        <el-form-item label="零件图号">
                            <el-input :disabled="!this.handleRow.partorderplanid" clearable placeholder="零件图号" style="width: 140px" v-model="formInline.drawing"
                                @keyup.enter.native="search_click"></el-input>
                        </el-form-item>
                        <el-form-item label="班 组">
                            <el-select :disabled="!this.handleRow.partorderplanid" style="width: 140px"  @change="search_click" clearable placeholder="班组" v-model="formInline.momteamname">
                                <el-option v-for="item in BzList" :label="item.momteamname" :value="item.id" :key="item.id">
                                </el-option>
                            </el-select>
                        </el-form-item>
                    </div>
                    <div>
                        <el-form-item>
                            <el-button type="primary" :disabled="Selectdata.length==0" @click="tubePanelNodeCompletion">装配转序</el-button>
                            <el-button type="primary" :disabled="Selectdata.length==0" @click="gpfp_click">管屏分配</el-button>
                            <el-button type="primary" :disabled="Selectdata.length==0" @click="withdraw_change">管屏撤回</el-button>
                                <!-- <button class="btn bgcolor" style="margin-left: 10px;" v-preventReClick icon="el-icon-search"
                                @click="generate_change">生成在制品</button> -->
                        </el-form-item>
                    </div>
                </el-form>


                <VTable :isBorder="true" isType="selection" :loading="loading" :columns="columns" :table-data="tableData"
                    :isPagination="isPagination" @handlePageSize="handlePageSize" height="30vh" @handlePageNumber="handlePageNumber"
                    @selection-change="handleSelectionChange"  >
                    <template slot="xfstate" slot-scope="{row}">
                        <el-tag size="small" v-if="row.momby5 == '1'" type="success" effect="dark">已下发</el-tag>
                        <el-tag size="small" v-else type="warning" effect="dark">未下发</el-tag>
                    </template>
                      <template slot="assemblytransfer" slot-scope="{row}">
                        <el-tag size="small" v-if="row.assemblytransfer == 1" type="success" effect="dark">是</el-tag>
                        <el-tag size="small" v-else type="warning" effect="dark">否</el-tag>
                    </template>
                    <!-- @row-click="handleRowClick" -->
                    <template slot="productionstatus" slot-scope="{row}">
                        <span v-if="row.productionstatus == 0">未开始</span>
                        <span v-if="row.productionstatus == 1">生产中</span>
                        <span v-if="row.productionstatus == 2">已完成</span>
                    </template>
                    <template slot="momby6" slot-scope="{row}">
                        <el-tag size="small" v-if="row.momby6 == '1'" type="success" effect="dark">已生成</el-tag>
                        <el-tag size="small" v-else type="warning" effect="dark">未生成</el-tag>
                    </template>
                    
                    <template slot="begindate" slot-scope="{row}">
                        <span>{{ row.begindate.substr(0, 10) }}</span>
                    </template>
                    <template slot="enddate" slot-scope="{row}">
                        <span>{{ row.enddate.substr(0, 10) }}</span>
                    </template>
                    <template slot="ISqt" slot-scope="{row}">
                        <span>否</span>
                    </template>
                    <template slot="ljmx" slot-scope="{row}">
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            @click.stop="openLJMX(row)">查看明细</button>
                    </template>
                </VTable>
                <el-dialog title="零件明细" center top="4vh" :visible.sync="dialogVisible" width="80%" :before-close="handleClose">
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>零件明细</h4>
                    </div>
                    <VTable :height="'70vh'" :isBorder="true" :loading="loadingxq" :columns="columnsxq"
                        :table-data="tableDataxq">
                        <template slot="productionstatus" slot-scope="{row}">
                            <span v-if="row.productionstatus == 1">未开始</span>
                            <span v-if="row.productionstatus == 2">生产中</span>
                            <span v-if="row.productionstatus == 3">已完成</span>
                        </template>
                    </VTable>
                </el-dialog>
            </el-main>
        </el-container>
        <TubeScreenDistribution @search_click="search_clickmain" ref="tubescreendistribution"></TubeScreenDistribution>
    </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import TubeScreenDistribution from "./TubeScreenDistribution.vue";
import { isDate } from "moment";
export default {
    components: {
        VTable,
        TubeScreenDistribution,
    },
    data() {
        return {
            handleRow:{},
            dialogVisible: false,
            formInline: {
                  momjobnumber:'',
                  mompartsdrawingnumber:'',
                  searchenddate: [],
                  searchbegindate: [] ,
                  searchyear: '',
                  searchmonth: '',
                },
                monthArr: [],
            loading: false,
            loadingxq: false,
            loadingmain: false,
            columnsmain:[{
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                    with: '200px'
                }, {
                    label: "项目名称",
                    prop: "momprojectname",
                    align: "center",
                    with: '200px'
                },
                {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                    with: '200px'
                },
                {
                    label: "部件名称",
                    prop: "mompartsdrawingname",
                    align: "center",
                    with: '200px'
                },   {
                    label: "项目计划",
                    prop: "scrollplandatestr",
                    align: "center",
                    width: '120px'
                }, {
                    label: "部件类型",
                    prop: "momgrade",
                    align: "center",
                    with: '200px'
                },  {
                    label: "部件计划数",
                    prop: "tubepaneltotalnum",
                    align: "center",
                    with: '200px'
                }, {
                    label: "工段计划数",
                    prop: "zpsnumber",
                    align: "center",
                    with: '200px'
                }, {
                    label: "已下发数",
                    prop: "yxfnumber",
                    align: "center",
                    with: '200px'
                }, {
                    label: "已生产数",
                    prop: "yscnumber",
                    align: "center",
                    with: '200px'
                },  {
                    label: "已完成数",
                    prop: "ywcnumber",
                    align: "center",
                    with: '200px'
                }, 
                {
                    label: "下发状态",
                    // prop: "xfzt",
                    align: "center",
                    width: '100px',
                    slot:'xfzt'
                },
                
                 {
                    label: "生产状态",
                    prop: "productionstatus",
                    align: "center",
                    width: '100px',
                    slot: 'productionstatus'
                }, ],
            tableDatamain:[],
            columns: [
                {
                    label: "项目名称",
                    prop: "momprojectname",
                    align: "center",
                    width: '160px'
                },
                {
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                    width: '120px'
                },
                {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                    width: '120px'
                },
                {
                    label: "下发状态",
                    prop: "momby5",
                    align: "center",
                    width: '80px',
                    slot: 'xfstate'
                },
                {
                    label: "是否装配转序",
                    prop: "assemblytransfer",
                    align: "center",
                    width: '120px',
                    slot: 'assemblytransfer'
                },
                {
                    label: "是否生成在制品",
                    prop: "momby6",
                    align: "center",
                    width: '140px',
                    slot: 'momby6'
                },
                
                {
                    label: "部件名称",
                    prop: "mompartsdrawingname",
                    align: "center",
                    width: '120px'
                },
               
                {
                    label: "零件图号",
                    prop: "drawing",
                    align: "center",
                    width: '120px'
                },
                  {
                    label: "批次号",
                    prop: "batchno",
                    align: "center",
                    width: '100px'
                },
                {
                    label: "零件名称",
                    prop: "compname",
                    align: "center",
                    width: '200px'
                },
                {
                    label: "班组名称",
                    prop: "momteamname",
                    align: "center",
                    width: '90px'
                },
                // {
                //     label: "管屏类型",
                //     prop: "gplx",
                //     align: "center",
                //     width: '100px'
                // },
                {
                    label: "部件类型",
                    prop: "momgrade",
                    align: "center",
                    width: '100px'
                },
                {
                    label: "管屏等级",
                    prop: "momtemplatename",
                    align: "center",
                    width: '100px'
                },
                // {
                //     label: "计划开始时间",
                //     prop: "begindate",
                //     align: "center",
                //     width: '130px',
                //     slot: 'begindate'
                // },
                {
                    label: "计划完成时间",
                    prop: "enddate",
                    align: "center",
                    width: '130px',
                    slot: 'enddate'
                },
                {
                    label: "是否齐套",
                    prop: "",
                    align: "center",
                    width: '80px',
                    slot:'ISqt'
                },
                {
                    label: "总屏数",
                    prop: "qty",
                    align: "center",
                    width: '80px'
                },
                {
                    label: "零件明细",
                    slot: "ljmx",
                    align: "center",
                    width: '100px',
                    fixed: 'right'
                },
            ],
            columnsxq: [
                {
                    label: "零件图号",
                    prop: "drawing",
                    align: "center",
                },
                {
                    label: "零件名称",
                    prop: "compname",
                    align: "center",
                },
                {
                    label: "计划数量",
                    prop: "qty",
                    align: "center",
                },
                {
                    label: "计划开始时间",
                    prop: "begindate",
                    align: "center",
                },
                {
                    label: "生产状态",
                    prop: "productionstatus",
                    align: "center",
                    slot: "productionstatus"
                },
                {
                    label: "完成数量",
                    prop: "finishgty",
                    align: "center",
                },

            ],
            tableData: [],
            isPaginationmain: {//分页
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            isPagination: {//分页
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            Selectdata: [],
            tableDataxq: [],
            BzList: [],
        }
    },
    created() {
        this.get_month();
        this.search_clickmain()
        this.getbzdata()
    },
    methods: {
            // 装配转序
           async tubePanelNodeCompletion(){
                if(this.Selectdata.length==0){
                    this.$message({  message: '请选择需要转序的数据！',type: 'error'});return
                }
                for (let index = 0; index < this.Selectdata.length; index++) { 
                    let item=this.Selectdata[index];
                    if(item.assemblytransfer==1){
                        this.$message({  message: '请选择还未转序的数据！',type: 'error'});return
                    }
                }
                const loading = this.$loading({
                    lock: true,
                    text: "正在转序中...",
                    spinner: "el-icon-loading",
                });
            let res = await this.$get('/api/dgmompt/dgmomgl/v1.0/thirdPartyMomApi/tubePanelNodeCompletion?type='+1+'&componentOrderIds='+this.Selectdata.map(item => item.componentorderids).join(','))
            loading.close();
                if(res.status==200){
                    this.$message({  message: res.info||'操作成功！',type: 'success'})
                    this.getdata();   //操作完成 刷新接口
                }
            },
            
            // 获取所有月份  当前年 月
            get_month() {
            var dataArr = [];
            var data = new Date();
            // 获取当前的年
            this.formInline.searchyear = data.getTime()
            // 获取当前的月份
            let currentMonth = data.getMonth() + 1;
            data.setMonth(data.getMonth() + 1, 1); //获取到当前月份,设置月份
            for (var i = 0; i < 12; i++) {
                data.setMonth(data.getMonth() - 1); //每次循环一次 月份值减1
                var m = data.getMonth() + 1;
                m = m;
                dataArr.push(m);
            }
            // 根据月份排序
            dataArr.sort((a, b) => {
                return a - b;
            });
            // 在月份后面拼接 月
            let monthArr = []
            dataArr.forEach(item => {
                monthArr.push({
                    id: item,
                    month: item + '月'
                })
            })
            this.monthArr = monthArr
        },
       async generate_function(){
            const loading = this.$loading({
                    lock: true,
                    text: "正在生成中...",
                    spinner: "el-icon-loading",
                });
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/generateWebZzp',this.Selectdata)
            loading.close();
            if(res.code==200){
                this.$message({  message: '操作成功！',type: 'success'})
                this.getdata();   //操作完成 刷新接口
                this.search_clickmain()
            }else{
                this.$message({  message: res.msg,type: 'error'})
            }
        },
        // 生成在制品
        generate_change(){
            if(this.Selectdata.length==0){
                this.$message({  message: '请选择需要生成的数据！',type: 'error'});return
            }
            this.$confirm('确定要生成在制品吗！', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
            }).then(() => {
                 this.generate_function()
            }).catch(() => {});
        },
        // 管屏撤回
        withdraw_change(){
            if(this.Selectdata.length==0){
                this.$message({  message: '请选择需要撤回的数据！',type: 'error'});return
            }
            let ids=[]
            for (let index = 0; index < this.Selectdata.length; index++) {
                if(this.Selectdata[index].momby5!=1){
                    this.$message({  message: '选择的数据当中包含了未下发的数据，请重新选择！',type: 'error'});return
                }
                ids.push(this.Selectdata[index].id)
            }
            this.$confirm('撤回后需重新下发！', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
            }).then(() => {
                 this.withdraw_changes(ids)
            }).catch(() => {});
        },
        async  withdraw_changes(ids){
            const loading = this.$loading({
                    lock: true,
                    text: "正在撤回中...",
                    spinner: "el-icon-loading",
                });
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/revocationDgMomComponentBatchOrder/'+this.handleRow.partorderplanid,{
                id:ids.join(',')
            })
            loading.close();
            if(res.code==200){
                this.$message({  message: '操作成功！',type: 'success'})
                // this.isPagination.pageNumber=1
                this.getdata();   //操作完成 刷新接口
                this.search_clickmain()
                
            }else{
                this.$message({  message: res.msg,type: 'error'})
            }
        },
        search_clickmain() {
            this.isPaginationmain.pageNumber=1
            //查询计划数据
            this.queryPartPlanList()
        },
        async queryPartPlanList() {
            this.loadingmain = true
            let datas={
                momjobnumber:this.formInline.momjobnumber,
                    mompartsdrawingnumber:this.formInline.mompartsdrawingnumber,
                    productionstatus: this.formInline.productionstatus,
                    momtowerdatestr1:this.formInline.searchbegindate==null?'': this.formInline.searchbegindate[0],
                    momtowerdatestr2:this.formInline.searchbegindate==null?'': this.formInline.searchbegindate[1],
                searchyear:this.formInline.searchyear,
                searchmonth:this.formInline.searchmonth+''
            }
            if(datas.searchyear){
                var data = new Date(datas.searchyear);
                datas.searchyear = data.getFullYear()+'';
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryPartPlanList/' + this.isPaginationmain.pageSize + "/" + this.isPaginationmain.pageNumber,
            datas)
             if(res.data&&res.data.length>0){
                res.data.forEach((item,index) => {
                    item.xfzt='1'
                    if(item.zpsnumber>0&&item.zpsnumber==item.yxfnumber){
                        item.xfzt='3'
                    }else if(item.zpsnumber>0&&item.yxfnumber>0){
                        item.xfzt='2'
                    }else {
                        item.xfzt='1'
                    }
                });
             }
             this.tableDatamain = res.data
            this.isPaginationmain.total = res.totality
            this.loadingmain = false
            this.tableData=[]
        },
       async openLJMX(row) {
            this.dialogVisible = true
            this.loadingxq = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryNextComponentBatchOrder', {
                partorderplanid: row.partorderplanid,
                componentgid: row.componentgid
            })
            this.tableDataxq = res.data
            this.loadingxq = false
        },
        handleClose() {
            this.dialogVisible = false
        },
        gpfp_click() {
            if (this.Selectdata.length == 0) {
                return this.$message({
                    message: '请选择管屏分配数据',
                    type: 'warning'
                });
            }
            console.log(this.Selectdata)
            this.$refs.tubescreendistribution.init(this.Selectdata)


        },
        async getdata() {
            this.Selectdata = []
            let datas={
                searchenddate1: this.formInline.searchenddate ? this.formInline.searchenddate[0] : '',
                searchenddate2: this.formInline.searchenddate ? this.formInline.searchenddate[1] : '',
                searchbegindate1: this.formInline.searchbegindate ? this.formInline.searchbegindate[0] : '',
                searchbegindate2: this.formInline.searchbegindate ? this.formInline.searchbegindate[1] : '',
                gpxfstaue: this.formInline.gpxfstaue,
                drawing: this.formInline.drawing,
                momteamname: this.formInline.momteamname,
                partorderplanid:this.handleRow.partorderplanid,
                // searchyear:this.formInline.searchyear,
                // searchmonth:this.formInline.searchmonth+''
            }
            if(datas.searchyear){
                var data = new Date(datas.searchyear);
                datas.searchyear = data.getFullYear()+'';
            }
            this.loading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryComponentBatchOrder/' + this.isPagination.pageSize + "/" + this.isPagination.pageNumber,datas)
            if(res.data.length>0){
                res.data.sort(function(a, b) {
                      return a.batchno-b.batchno ;
                });
            }
            this.tableData = res.data
            this.isPagination.total = res.totality
            this.loading = false 

        },
        async getbzdata() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryBzList', {
            })
            this.BzList = res.data
        },
        //查询数据
        search_click() {
            this.getdata()
        },

        // 获取选中的ids
        handleSelectionChange(e) {
            this.Selectdata = e
        },
        async handleRowClick(row) {
            this.isPagination= {//分页
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            this.handleRow = row
           this.getdata()
        },
        // 一页显示条数
        handlePageSize(e) {
            this.isPagination.pageSize = e;
            this.search_click()
        },
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.search_click()
        },
        // 一页显示条数
        handlePageSizemain(e) {
            this.isPaginationmain.pageSize = e;
            this.queryPartPlanList()
        },
        handlePageNumbermain(e) {
            this.isPaginationmain.pageNumber = e;
            this.queryPartPlanList()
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