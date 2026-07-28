<template>
    <div>
        <!-- 搜索栏-->
        <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
                <div class="fx fx-evenlen" style="width: 100%;">
                    <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                        <div class="flex header_view">
                            <div>
                                发起单号：
                                <el-input style="width: 140px" v-model="queryVo.ordernumber" clearable
                                    @keyup.enter.native="loadData(1)" placeholder="发起单号" size="mini"></el-input>
                            </div>
                            <div>发起班组：
                                <el-select style="width:140px" v-model="queryVo.initiatingteam" @change="loadData(1)"
                                    filterable clearable size="mini" placeholder="发起班组">
                                    <el-option v-for="(item,index) in teamsList" :key="index" :label="item.momteamname" :value="item.id"></el-option>
                                </el-select>
                            </div>
                            <div>
                                发起日期：
                                <el-date-picker size="mini" @change="dateclick_change" v-model="declarantTime" type="daterange"
                                    range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期">
                                </el-date-picker>
                            </div>
                            <div>发起状态：
                                <el-select style="width:140px" v-model="queryVo.billStatus" @change="loadData(1)"
                                    filterable clearable size="mini" placeholder="发起状态">
                                    <el-option label="已取消" value="0"></el-option>
                                    <el-option label="提交审批" value="1"></el-option>
                                    <el-option label="审批通过" value="2"></el-option>
                                    <el-option label="审批不通过" value="3"></el-option>
                                </el-select>
                            </div>
                        </div>
                    </el-form>
                    <div class="solution-header fx-e-c">
                        <div class="fx fx-group flex" style="align-items: center;">
                            <el-button size="small" @click="loadData(1)">筛选</el-button>
                            <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
                                <span class="icon iconfont">&#xe6b1;</span>
                            </button>
                        </div>
                    </div>
                </div>
        </div>
        <div class="main-table">
        <!-- 主页表格 -->
        <div >
            <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
                <div class="fx" style="align-items: baseline">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>工时统计</h4>
                </div>
                <div class="fx fx-group">
                    <el-button size="small" @click="inspectclick('',1)">发起补加</el-button>
                </div>
            </div>
            <!-- 表格主体-->
            <div class="table-body fx-fill">
                <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="checkbox" :columns="columns"
                    ref="multipleTable" height="35vh" :table-data="tableData" @checkbox-change="handleRowClick" @handleRowClick="handleRowClick"
                    :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
                    @selection-change="handleSelectionChange">
                    <template slot="billStatus" slot-scope="{ row }">
                        <el-tag size="small" v-if="row.billStatus == '0'" type="info" effect="dark">已取消</el-tag>
                        <el-tag size="small" v-if="row.billStatus == '1'" type="" effect="dark">提交审批</el-tag>
                        <el-tag size="small" v-if="row.billStatus == '2'" type="success" effect="dark">审批通过</el-tag>
                        <el-tag size="small" v-if="row.billStatus == '3'" type="danger" effect="dark">审批不通过</el-tag>
                    </template>
                    <!-- :disabled="row.billStatus != 1" -->
                    <template slot="action" slot-scope="{ row }">
                        <el-button size="mini" :disabled="row.billStatus != 1"   @click="inspectclick(row,2)">取消申请</el-button>
                    </template>
                </VTable>
            </div>
        </div>
        <!-- 补加详情 -->
        <div style="padding-bottom: 20px; width: 98%; margin: auto">
            <div class="table-header fx-b-c" style="padding: 0px">
                <div class="fx" style="align-items: baseline">
                    <span class="f-title-icon f-text-orna-bill">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>补加详情({{ material_detail.length }})</h4>
                </div>
            </div>
            <div class="" v-loading="loading" element-loading-text="加载中...">
                <el-table :data="material_detail" :border="true" @row-click="handleRowClick_mater" :height="tableHeight"
                    ref="ELTABLE2" :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
                    <!-- <el-table-column    width="50"  label="选择" align="center" >
                <template slot-scope="{ row }">
                  <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
                </template>
              </el-table-column> -->
                    <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                    <el-table-column align="center" label="任务状态" width="100" prop="productionstatus" resizable>
                        <template slot-scope="{row}">
                            <!-- 派工单生产状态-0: 未开工,1: 执行中,2: 已完工,3:已报检,11: 已暂停,4: 关闭,12: 结束, -->
                             <span v-if="row.productionstatus==0">未开工</span>
                             <span v-if="row.productionstatus==1">执行中</span>
                             <span v-if="row.productionstatus==2">已完工</span>
                             <span v-if="row.productionstatus==3">已报检</span>
                             <span v-if="row.productionstatus==4">关闭</span>
                             <span v-if="row.productionstatus==11">已暂停</span>
                             <span v-if="row.productionstatus==12">结束</span>
                        </template>
                    </el-table-column>
                    <el-table-column align="center" label="工号" width="120" prop="jobnumber" resizable></el-table-column>
                    <el-table-column align="center" label="部件图号" width="120" prop="partsdrawingnumber" resizable></el-table-column>
                    <el-table-column align="center" label="部件名称" width="120" prop="partsdrawingname" resizable></el-table-column>
                    <el-table-column align="center" label="零件图号" width="130" prop="componentdrawingnumber" resizable></el-table-column>
                    <el-table-column align="center" label="部件名称" width="120" prop="componentdrawingname" resizable></el-table-column>
                    <el-table-column align="center" label="材质" width="120" prop="mrl" resizable></el-table-column>
                    <el-table-column align="center" label="规格" width="120" prop="specification" resizable></el-table-column>
                    <el-table-column align="center" label="长度" width="120" prop="len" resizable></el-table-column>
                    <el-table-column align="center" label="工序信息" width="150" prop="processinfo" resizable></el-table-column>
                    <el-table-column align="center" label="合计工时" width="120" prop="hjgs" resizable></el-table-column>
                    <el-table-column align="center" label="已补加工时"  width="120" prop="ybjgs" resizable></el-table-column>
                    <el-table-column align="center" label="本次补加工时" width="140" prop="bjgs" resizable></el-table-column>
                    <el-table-column align="center" label="总工时" prop="zgs" resizable>
                        <template slot-scope="{row}">
                             <span>{{row.zgs||'00:00'}}</span>
                        </template>
                    </el-table-column>
                </el-table>

            </div>
        </div>
        </div>
        <!-- 补加弹窗 -->
        <modals ref="modalbujia" modal_title="补加" save_title="保 存" @cancellation="cancellation" top="4vh"
            modal_width="95%" @save="saveclick">
            <div class="flex header_view">
                <div>
                    工号：
                    <el-input style="width: 140px" v-model="tasksearch.jobnumber" clearable
                        @keyup.enter.native="get_queryDispatchOrderListByConditions(1)" placeholder="工号" size="mini"></el-input>
                </div>
                <div>
                    部件图号：
                    <el-input style="width: 140px" v-model="tasksearch.partsdrawingnumber" clearable
                        @keyup.enter.native="get_queryDispatchOrderListByConditions(1)" placeholder="部件图号" size="mini"></el-input>
                </div>
                <div>
                    零件图号：
                    <el-input style="width: 140px" v-model="tasksearch.componentdrawingnumber" clearable
                        @keyup.enter.native="get_queryDispatchOrderListByConditions(1)" placeholder="零件图号" size="mini"></el-input>
                </div>
                <div>
                    工序信息：
                    <el-input style="width: 140px" v-model="tasksearch.processname" clearable
                        @keyup.enter.native="get_queryDispatchOrderListByConditions(1)" placeholder="工序信息" size="mini"></el-input>
                </div>
                <div>
                    工时范围：
                    <el-time-select size="mini"
                        placeholder="开始"
                        @change="startmanhour_change"
                        v-model="tasksearch.startmanhour"
                        style="width: 100px;"
                        :picker-options="{
                              start: '00:00',
                              end: '23:59',
                             step: '00:01',
                        }">
                    </el-time-select>
                    <el-time-select size="mini"
                      style="width: 100px;"
                      :disabled="!tasksearch.startmanhour"
                        placeholder="结束"
                        v-model="tasksearch.endmanhour"
                        :picker-options="{
                        start: '00:01',
                        end: '23:59',
                         step: '00:01',
                        minTime: tasksearch.startmanhour
                        }">
                    </el-time-select>
                </div>
                <div>
                    <el-button size="mini" @click="get_queryDispatchOrderListByConditions(1)">查询</el-button>
                    <el-button size="mini" @click="addrefill" :disabled="DispatchworkListids.length==0">添加补加</el-button>
                </div>
            </div>
            <VTable :isBorder="true" :handleRow="true" isType="selection" :columns="Dispatchworkcolumns" height="30vh"
                :table-data="DispatchworkList" ref="DispatchworkListref" :isPagination="isPagination2" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"  @selection-change="handleSelectionChangedis">
                <template slot="productionstatus" slot-scope="{ row }">
                    <span v-if="row.productionstatus == '0'">未开工</span>
                    <span v-if="row.productionstatus == '1'">执行中</span>
                    <span v-if="row.productionstatus == '2'">已完工</span>
                    <span v-if="row.productionstatus == '3'">已报检</span>
                    <span v-if="row.productionstatus == '4'">关闭</span>
                    <span v-if="row.productionstatus == '11'">已暂停</span>
                    <span v-if="row.productionstatus == '12'">结束</span>
                </template>
            </VTable>
            <!-- 补加详情 -->
            <div style="width: 100%; margin: auto;padding-top: 30px;">
                <div class="table-header fx-b-c" style="padding: 0px">
                    <div class="fx" style="align-items: baseline">
                        <span class="f-title-icon f-text-orna-bill">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4 style="width: 180px;">本次补加列表</h4>
                        <div class="flex header_view" >
                            <div>
                                工时录入：
                                <el-time-select size="mini" placeholder="工时录入" :disabled="Thisadditionaladdition.length==0" v-model="submitdata.bjgs"
                                    style="width: 140px;" :picker-options="{ start: '00:01', end: '23:59', step: '00:01',}">
                                </el-time-select>
                            </div>
                            <div>
                                <el-button size="mini" :disabled="Thisadditionaladdition.length==0" @click="piliangchange" >批量录入</el-button>
                            </div>
                            <div>
                               <span style="color: red;">*</span> 补加单号：{{ currenttime }}
                                <el-input style="width: 80px" maxlength="2" @blur="ordernumberblur" v-model="submitdata.ordernumber" clearable placeholder="单号" size="mini"></el-input>
                            </div>
                            <div>
                                <span style="color: red;">*</span>补加班组：
                                <el-select style="width:140px" v-model="submitdata.initiatingteam"  filterable clearable size="mini" placeholder="补加班组">
                                    <el-option v-for="(item,index) in teamsList" :key="index" :label="item.momteamname" :value="item.momteamname"></el-option>
                                </el-select>
                            </div>
                            <div>
                                备注：
                                <el-input style="width: 200px" v-model="submitdata.comments" clearable placeholder="备注" size="mini"></el-input>
                            </div>
                        </div>
                    </div>
                </div>
                <el-table :data="Thisadditionaladdition" :key="tableKey" :border="true" height="30vh" ref="ELTABLE3"
                    :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
                    <el-table-column align="center" type="index" fixed="left" width="50" label="序号"></el-table-column>
                    <el-table-column align="center" label="任务状态" prop="productionstatus" resizable>
                        <template  slot-scope="{ row }">
                            <span v-if="row.productionstatus == '0'">未开工</span>
                            <span v-if="row.productionstatus == '1'">执行中</span>
                            <span v-if="row.productionstatus == '2'">已完工</span>
                            <span v-if="row.productionstatus == '3'">已报检</span>
                            <span v-if="row.productionstatus == '4'">关闭</span>
                            <span v-if="row.productionstatus == '11'">已暂停</span>
                            <span v-if="row.productionstatus == '12'">结束</span>
                        </template>
                    </el-table-column>
                    
                    <el-table-column align="center" label="工号" prop="jobnumber" resizable></el-table-column>
                    <el-table-column align="center" label="部件图号" prop="partsdrawingnumber" resizable></el-table-column>
                    <el-table-column align="center" label="部件名称" prop="partsdrawingname" resizable></el-table-column>
                    <el-table-column align="center" label="零件图号" prop="componentdrawingnumber" resizable></el-table-column>
                    <el-table-column align="center" label="零件名称" width="200" prop="componentdrawingname" resizable></el-table-column>
                    <el-table-column align="center" label="材质" prop="mrl" resizable></el-table-column>
                    <el-table-column align="center" label="规格" prop="specification" resizable></el-table-column>
                    <el-table-column align="center" label="长度" prop="len" resizable></el-table-column>
                    <el-table-column align="center" label="工序信息" prop="processinfo" resizable></el-table-column>
                    <el-table-column align="center" label="合计工时" prop="hjgs" resizable></el-table-column>
                    <el-table-column align="center" label="已补加工时" width="100" prop="ybjgs" resizable></el-table-column>
                    <el-table-column align="center" label="本次补加工时" width="120" prop="bjgs" resizable>
                        <template  slot-scope="{ row }">
                            <el-time-select placeholder=""  v-model="row.bjgs"
                                    style="width: 100%;" :picker-options="{ start: '00:01', end: '23:59', step: '00:01',}">
                                </el-time-select>
                        </template>
                    </el-table-column>
                    <el-table-column align="center" label="总工时" prop="zgs" resizable></el-table-column>
                    <el-table-column align="center" label="操作" fixed="right" prop="" width="80" resizable>
                        <template slot-scope="scope">
                            <el-button size="small" @click="Reporting_change(scope)">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
            </div>
        </modals>
    </div>
</template>
<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
    name: "HomeView",
    components: { modals, VTable },
    data() {
        return {
            showAll: true,   //收起/展开图标
            handleRowClickdata: {}, //主列表行点击数据
            declarantTime: [],
            // 组列表筛选条件
            queryVo: {
               ordernumber: "",  //单号
                initiatingteam: "",  //发起班组
                billStatus: "",  //审批状态
                startdate: "", //开始日期
                enddate: ""   //结束日期
            },
            // 弹窗任务筛选
            tasksearch:{
                jobnumber: "", //工号
                partsdrawingnumber: "", //部件图号
                componentdrawingnumber: '',  //零件图号
                processname: '',  //工序名称
                startmanhour:'',
                endmanhour:''
            },
            tableKey:0,
            // 提交
            currenttime:'', //单号前面的日期
            ordernumber:'', //用来判断的单号
            submitdata:{
                bjgs:'',  //批量录入
                ordernumber:'',  //补加单号
                initiatingteam:'',  //班组
                comments:''  //备注
            },
            teamsList: [],  //班组下拉数据
            DispatchworkList: [],  //派工列表数据
            Thisadditionaladdition:[], //本次补加列表
            material_detail: [], //明细数据列表
            tableData: [], //主列表数据
            selectData: [], //主列表选中的数据
            columns: [
                {
                    label: "补加单号",
                    prop: "ordernumber",
                    align: "center",
                },
                {
                    label: "发起时间",
                    prop: "initiationtimestr",
                    align: "center",
                },
                {
                    label: "发起人",
                    prop: "initiator",
                    align: "center",
                },
                {
                    label: "发起班组",
                    prop: "initiatingteam",
                    align: "center",
                },
                {
                    label: "补加工时",
                    prop: "bjgs",
                    align: "center",
                },
                {
                    label: "审批状态",
                    align: "center",
                    slot: "billStatus",
                },

                {
                    label: "驳回原因",
                    // width: '200',
                    prop: "rejectionreason",
                    align: "center",
                },
                {
                    label: "操作",
                    width: '120',
                    slot: "action",
                    align: "center",
                },

            ],
            Dispatchworkcolumns: [
                {
                    label: "任务状态",
                    slot: 'productionstatus',
                    align: "center",
                },
                {
                    label: "工号",
                    prop: "jobnumber",
                    align: "center",
                },
                {
                    label: "部件图号",
                    prop: "partsdrawingnumber",
                    align: "center",
                },
                {
                    label: "项目名称",
                    prop: "projectname",
                    align: "center",
                },
                {
                    label: "零件图号",
                    prop: "componentdrawingnumber",
                    align: "center",
                },
                {
                    label: "部件名称",
                    prop: "partsdrawingname",
                    align: "center",
                },
                {
                    label: "零件名称",
                    width: '160',
                    prop: "componentdrawingname",
                    align: "center",
                },
                {
                    label: "材质",
                    prop: "mrl",
                    align: "center",
                },
                {
                    label: "规格",
                    slot: "specification",
                    align: "center",
                },
                {
                    label: "长度",
                    prop: "len",
                    align: "center",
                },
                {
                    label: "工序信息",
                    prop: "processinfo",
                    align: "center",
                },
                {
                    label: "合计工时",
                    prop: "hjgs",
                    align: "center",
                },
                {
                    label: "已补加工时",
                    width:'100',
                    prop: "ybjgs",
                    align: "center",
                },
                {
                    label: "总工时",
                    prop: "zgs",
                    align: "center",
                },
            ],
            DispatchworkListids:[],
            loading: false,
            loading2: false,
            tableHeight:'',
            // 主列表分页参数
            isPagination: {
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            // 任务列表分页参数
            isPagination2: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [ 20, 30, 50, 100],
                total: 0,
            },
        };
    },
    computed: {},
    watch: {},
    mounted() { 
           // 监听浏览器窗口变化，动态计算表格高度，
    window.onresize = () => {
      return (() => {
        this.tableHeight = window.innerHeight - 460 + "px";
      })();
    };
    },
    created() {
         this.tableHeight = window.innerHeight - 460 + "px";
        this.get_queryTeamList();   //获取班组下拉数据
        this.loadData(); //获取主页面数据
    },
    methods: {
        formatDate(date) {
            return String(date).padStart(2, '0');
        },
        // 批量录入
        piliangchange(){
            this.Thisadditionaladdition.forEach((item)=>{
                item.bjgs=this.submitdata.bjgs
            })
            this.submitdata.bjgs=''
            this.$forceUpdate();
        },
        // 单号市区聚焦的时候
        ordernumberblur(e){
            if(Number(this.submitdata.ordernumber)<Number(this.ordernumber)){
                this.submitdata.ordernumber=this.ordernumber
            }else{
                this.submitdata.ordernumber=this.formatDate(this.submitdata.ordernumber)
            }
        },
        // 删除本次补加列表
        Reporting_change(scope){
            this.Thisadditionaladdition.splice(scope.$index,1)
            if(this.Thisadditionaladdition.length==0){
                this.submitdata.bjgs=''
            }
        },
        // 添加补加
        addrefill(){
            let arrids=[]
            this.DispatchworkListids.forEach((item)=>{item.bjgs=''})
            for (let index = 0; index < this.Thisadditionaladdition.length; index++) {
                for (let index2 = 0; index2 < this.DispatchworkListids.length; index2++) {
                   if(this.DispatchworkListids[index2].id==this.Thisadditionaladdition[index].id){
                    arrids.push(this.Thisadditionaladdition[index].id)
                    // this.$message({ type: 'error', message: '请勿重复添加！' }); return
                   }
                }
            }
            this.Thisadditionaladdition.forEach((item,index)=>{
                arrids.forEach((items)=>{
                    if(item.id==items){
                        this.Thisadditionaladdition.splice(index,arrids.length)
                    }
                })
            })
           
            this.Thisadditionaladdition=this.Thisadditionaladdition.concat(this.DispatchworkListids)
            this.$refs.DispatchworkListref.$refs.multipleTable.clearSelection()
        },
        // 开始工时
        startmanhour_change(e){
            if(!e){
                this.tasksearch.endmanhour=''
            }
        },
        // 选择筛选日期
        dateclick_change(e) {
            if (e) {
                // this.declarantTime = [util.datachange2(e[0]) + ' ' + '00:00:00', util.datachange2(e[1]) + ' ' + '23:59:59']
                this.declarantTime = [util.datachange2(e[0]), util.datachange2(e[1])]
                this.queryVo.startdate=this.declarantTime[0], //开始日期
                this.queryVo.enddate=this.declarantTime[1]  //结束日期
            } else {
                this.declarantTime = []
                this.startdate='', //开始日期
                this.enddate= '' //结束日期
            }
              this.loadData(1)
        },
        // 获取班组下拉数据
        get_queryTeamList() {
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryUserTeamList", {}).then((res) => {
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.teamsList = res.data.data
                    } else {
                        this.teamsList = [];
                        this.$message({ type: "error", message: res.data.info });
                    }
                } else {
                    this.teamsList = [];
                }
            });
        },
        // 表头样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }
        },
        // 任务派工弹窗取消
        cancellation() {
            this.DispatchworkList=[]  //清空任务数据
            this.Thisadditionaladdition=[] //清空补加数据
            for (let key in this.tasksearch) {
                if (Array.isArray(this.tasksearch[key])) {
                    this.tasksearch[key] = [];
                } else if (typeof this.tasksearch[key] === 'boolean') {
                    this.tasksearch[key] = false;
                } else {
                    this.tasksearch[key] = '';
                }
            }
            for (let key in this.submitdata) {
                if (Array.isArray(this.submitdata[key])) {
                    this.submitdata[key] = [];
                } else if (typeof this.submitdata[key] === 'boolean') {
                    this.submitdata[key] = false;
                } else {
                    this.submitdata[key] = '';
                }
            }
            this.currenttime='', //单号前面的日期
            this.ordernumber='', //用来判断的单号
            this.$refs.modalbujia.handchange(false);
        },
        // 任务弹窗确定
        saveclick(e) {
            if(this.Thisadditionaladdition.length==0){
                this.$message({ type: 'error', message: '暂无可保存的数据！' }); return
            }
            if(this.submitdata.ordernumber==''){
                this.$message({ type: 'error', message: '请输入补加单号！' }); return
            }
            if(this.submitdata.initiatingteam==''){
                this.$message({ type: 'error', message: '请选择补加班组！' }); return
            }
           let detailList=[]
            for (let index = 0; index < this.Thisadditionaladdition.length; index++) {
                let item=this.Thisadditionaladdition[index]
                if (item.bjgs == '') {
                    this.$message({ type: 'error', message: '请选择第' + (index + 1) + '行的补加工时' }); return
                }
                detailList.push({
                    productionstatus:item.productionstatus,
                    jobnumber:item.jobnumber,
                    partsdrawingnumber:item.partsdrawingnumber,
                    partsdrawingname:item.partsdrawingname,
                    componentdrawingnumber:item.componentdrawingnumber,
                    componentdrawingname:item.componentdrawingname,
                    mrl:item.mrl,
                    specification:item.specification,
                    processinfo:item.processinfo,
                    len:item.len,
                    hjgs:item.hjgs||'00:00',
                    bjgs:item.bjgs||'00:00',
                    ybjgs:item.ybjgs||'00:00',
                    zgs:item.zgs||'00:00',
                    orderid:item.id
                })
            }
            let datas = {
                detailList:detailList,
                comments:this.submitdata.comments,
                ordernumber:this.currenttime+''+this.submitdata.ordernumber,
                initiatingteam:this.submitdata.initiatingteam
            }   
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/addWorkingHoursApproval", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.$message({ type: 'success', message: '保存成功！' });
                        this.cancellation()
                        setTimeout(() => {
                            this.loadData()
                        }, 200);
                    } else {
                        this.$message({ type: 'error', message: res.data.info || '提交失败' });
                    }
                }
            });
        },
        // 获取补加单号
        get_queryOrderNumber() {
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryOrderNumber", {}).then((res) => {
                if (res.status == 200) {
                    if (res.data.status == 200) {
                       this.submitdata.ordernumber=res.data.data
                       this.ordernumber=res.data.data  //用来判断的单号
                       this.currenttime=util.datachange2('',1)
                    } else {
                        this.submitdata.ordernumber=''
                        this.$message({ type: 'error', message: res.data.info || '补加单号查询失败！'+res.data.status });
                    }
                }
            });
        },
        // 获取明细
        get_queryAddWorkingHoursDetail() {
            this.loading = true;
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryAddWorkingHoursDetail", { id: this.handleRowClickdata.id }).then((res) => {
                this.loading = false;
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.material_detail = res.data.data
                    } else {
                        this.material_detail = []
                        this.$message({ type: 'error', message: res.data.info || '查询失败！'+res.data.status });
                    }
                }
            });
        },
        // 获取弹窗任务数据
        get_queryDispatchOrderListByConditions(e) {
            if (e == 1) { this.isPagination2.pageNumber = 1 }
            let loadingInstance = this.$Loading.service();
            this.tasksearch = util.funtrim(this.tasksearch);
            let datas=this.tasksearch
            datas.currentPage=this.isPagination2.pageNumber
            datas.pageSize=this.isPagination2.pageSize
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryDispatchOrderList", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        res.data.data.forEach((item)=>{item.bjgs=''})
                        this.DispatchworkList = res.data.data;
                        this.isPagination2.total = res.data.count;
                    } else {
                        this.DispatchworkList = [];
                        this.isPagination2.total = 0
                        this.$message({ type: 'error', message: res.data.info || '查询失败' });
                    }
                }
            });
        },
        // 获取主列表数据方法
        loadData(e) {
            if (e == 1) { this.isPagination.pageNumber = 1 }
            this.queryVo = util.funtrim(this.queryVo);
            let datas=this.queryVo
            datas.currentPage=this.isPagination.pageNumber
            datas.pageSize=this.isPagination.pageSize
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryAddWorkingHoursList", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                this.handleRowClickdata = {}; //清空行点击事件的数据
                this.material_detail = [] //清空明细数据
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        if(res.data.data&&res.data.data.length>0){
                            res.data.data.forEach((item)=>{
                                item.initiationtimestr=util.datachange(item.initiationtimestr,'')
                            })
                        }
                        this.tableData = res.data.data;
                        this.isPagination.total = res.data.count;
                    } else {
                        this.tableData = [];
                        this.isPagination.total = 0
                        this.$message({ type: 'error', message: res.data.info || '查询失败' });
                    }
                } else {
                    this.tableData = [];
                }
            });
        },
        // 取消审批
        cancelSubmit(row){
            let loadingInstance = this.$Loading.service();
            this.$http.get("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/cancelSubmit/"+row.id).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.$message({ type: 'success', message: '取消审批成功' });
                        row.billStatus=0
                    } else {
                        this.$message({ type: 'error', message: res.data.info || '取消审批失败' });
                    }
                }
            });
        },
        // 主列表按钮操作  1发起补加 2取消申请
        inspectclick(row,type) {
            if(type==1){
                this.$refs.modalbujia.handchange(true);
                setTimeout(() => {
                    this.get_queryOrderNumber()
                    this.get_queryDispatchOrderListByConditions(1)
                }, 100);
            }else{
                this.$confirm('确定要取消申请吗?', '温馨提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
                }).then(() => {
                this.cancelSubmit(row)
                }).catch(() => { });
            }
           
        },
        // 主列表行点击事件
        handleRowClick(row) {
            this.handleRowClickdata = row;
            if (!row.isChecked) {
                this.tableData.map((item) => {
                    if (item.id != row.id) {
                        this.$set(item, "isChecked", false);
                    } else {
                        this.$set(item, "isChecked", true);
                    }
                });
            }
            this.get_queryAddWorkingHoursDetail();
        },
        // 报工记录列表行点击事件
        handleRowClick_mater(row) {
            if (!row.isChecked) {
                this.material_detail.map((item) => {
                    if (item.id != row.id) {
                        this.$set(item, "isChecked", false);
                    } else {
                        this.$set(item, "isChecked", true);
                    }
                });
            }
        },
      
        // 重置主列表筛选条件
        resetForm() {
            this.queryVo=util.resetForm(this.queryVo)
            this.declarantTime = []
            this.loadData(1);
        },
        //主列表 一页显示条数
        handlePageSize(e) {
            this.isPagination.pageSize = e;
            this.loadData(1);
        },
        // 主列表 页码
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.loadData();
        },
        // 主列表获取选中的ids
        handleSelectionChange(e) {
            this.selectData = e;
        },
        // 补加弹窗选中的数据
        handleSelectionChangedis(e) {
            this.DispatchworkListids = e;
        },

    },
};
</script>
<style scoped >
::v-deep .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 15px ;
}
.el-table-filter__list-item.is-active {
    background-color: var(--color);
    color: #fff;
}

.el-table th.el-table__cell>.cell.highlight {
    color: var(--color);
}

.el-table-filter__checkbox-group label.el-checkbox {
    text-align: center !important;
}

.header_view {
    flex-wrap: wrap;
    margin: auto;
    padding-bottom: 0;
}

.header_view>div {
    margin-right: 15px;
    margin-bottom: 10px;
}

.el-table--mini {
    font-size: 13px;
}

</style>