<template>
    <div>
        <!-- 搜索栏-->
        <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
            <div class="fx fx-evenlen" style="width: 100%;">
                <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                    <div class="flex header_view">
                        <div>班组：
                            <el-select style="width:140px" v-model="queryVo.momteamid" @change="loadData(1)" filterable
                                clearable size="mini" placeholder="班组">
                                <el-option v-for="(item, index) in teamsList" :label="item.momteamname"
                                    :value="item.id" :key="index"></el-option>
                            </el-select>
                        </div>
                        <div>年份：
                            <el-date-picker  size="mini" style="width:120px" v-model="queryVo.momyear" @change="loadData(1)"
                                type="year" placeholder="年份">
                            </el-date-picker>

                        </div>
                        <div>月份：
                            <el-select style="width:200px" multiple v-model="queryVo.mommonth" @change="loadData(1)"
                                filterable clearable size="mini" placeholder="月份">
                                <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                                    :value="item.id"></el-option>
                            </el-select>
                        </div>
                        <div>是否分配：
                            <el-select style="width:140px" v-model="queryVo.momisdistribute" @change="loadData(1)"
                                filterable clearable size="mini" placeholder="是否分配">
                                <el-option label="否" value="0"></el-option>
                                <el-option label="是" value="1"></el-option>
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
                    <h4>工时分配</h4>
                </div>
                <div class="fx fx-group">
                    <el-button size="small" :disabled="!handleRowClickdata.id"
                        @click="inspectclick('', 3)">工时刷新</el-button>
                    <el-button size="small"  @click="inspectclick('', 2)">月度工时</el-button>
                    <el-button size="small" :disabled="!handleRowClickdata.id"
                        @click="inspectclick('', 1)">工时分配</el-button>
                </div>
            </div>
            <!-- 表格主体-->
            <div class="table-body fx-fill">
                <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="checkbox" :columns="columns"
                    ref="multipleTable" height="35vh" :table-data="tableData" @checkbox-change="handleRowClick"
                    @handleRowClick="handleRowClick" :isPagination="isPagination" @handlePageSize="handlePageSize"
                    @handlePageNumber="handlePageNumber" @selection-change="handleSelectionChange">
                    <template slot="momisdistribute" slot-scope="{ row }">
                        <el-tag size="mini" v-if="row.momisdistribute == '0'" type="info" effect="dark">否</el-tag>
                        <el-tag size="mini" v-if="row.momisdistribute == '1'" type="success" effect="dark">是</el-tag>
                    </template>
                </VTable>
            </div>
        </div>
        <!-- 分配记录 分配详情 -->
        <div class="flex" style="padding-bottom: 15px;width: 98%;margin: auto;justify-content: space-between;">
            <div style=" width: 49%;">
                <div class="table-header fx-b-c" style="padding: 0px">
                    <div class="fx" style="align-items: baseline">
                        <span class="f-title-icon f-text-orna-bill">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>分配记录</h4>
                    </div>
                </div>
                <div class="" v-loading="loading" element-loading-text="加载中...">
                    <el-table :data="material_detail" :border="true" @row-click="handleRowClick_mater" :height="tableHeight"
                        ref="ELTABLE2" :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
                        <el-table-column width="50" label="选择" align="center">
                            <template slot-scope="{ row }">
                                <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
                            </template>
                        </el-table-column>
                        <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                        <el-table-column align="center" label="版本" prop="momversion" resizable></el-table-column>
                        <el-table-column align="center" label="本次参与工时" prop="bccygs" resizable></el-table-column>
                        <el-table-column align="center" label="参与人数" prop="momparticipantnumber" resizable></el-table-column>
                        <el-table-column align="center" label="分配人" prop="momallocator" resizable></el-table-column>
                        <el-table-column align="center" label="分配时间" width="200" prop="momallocatortime"
                            resizable></el-table-column>
                    </el-table>

                </div>
            </div>
            <div style="width: 49%;">
                <div class="table-header fx-b-c" style="padding: 0px">
                    <div class="fx" style="align-items: baseline">
                        <span class="f-title-icon f-text-orna-bill">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>分配详情</h4>
                    </div>
                </div>
                <div  v-loading="loading2" element-loading-text="加载中...">
                    <el-table :data="material_detail2" :border="true" :height="tableHeight" ref="ELTABLE3"
                        :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
                        <el-table-column align="center" label="人员名称" prop="momusername" resizable></el-table-column>
                        <el-table-column align="center" label="分配工时" prop="fpgs" resizable></el-table-column>
                        <el-table-column align="center" label="分配占比" prop="momallocatopercentage" resizable>
                            <template slot-scope="{row}">
                                <span>{{ row.momallocatopercentage || '00:00' }}%</span>
                            </template>
                        </el-table-column>
                    </el-table>

                </div>
            </div>
        </div>
       </div>
        <!-- 工时分配弹窗 -->
        <modals ref="modalbujia" modal_title="工时分配" save_title="保 存" @cancellation="cancellation(1)" top="4vh"
            modal_width="75%" @save="saveclick(1)">
            <div class="flex" style="justify-content: space-between;padding-bottom: 10px;">
                <div>
                    <span style="padding-right: 10px;">当前版本: {{ handleRowClickdata.momlatestversion }}</span>
                    <span style="padding-right: 10px;">本次总分配工时: {{ handleRowClickdata.cyzgs }}</span>
                    <span style="padding-right: 10px;"> 已分配工时: {{ Assignedworkinghours }}</span>
                    <span>剩余分配工时: {{ remainingwork }}</span>
                </div>
                <div>
                    <el-button size="small" :disabled="DispatchworkList.length == 0"
                        @click="Automaticassign(1)">自动分配</el-button>
                    <el-button size="small" @click="Automaticassign(2)">添加人员</el-button>
                </div>
            </div>
            <VTable :isBorder="true" :handleRow="true" isType="" :columns="Dispatchworkcolumns" :height="tableHeight2"
                :table-data="DispatchworkList" ref="DispatchworkListref">
                <template slot="fpgs" slot-scope="scope">
                    <div>
                        <el-input @blur="fpgsinput(scope)" style="width: 96%" type="number" v-model="scope.row.fpgs"
                            placeholder="请输入" size="mini"></el-input>
                    </div>
                </template>
                <template slot="momallocatopercentage" slot-scope="scope">
                    <div>{{ scope.row.momallocatopercentage }}%</div>
                </template>

                <template slot="action" slot-scope="{ row }">
                    <el-button size="small" @click="Automaticassign(3, row)">删除</el-button>
                </template>
            </VTable>

        </modals>
        <!-- 选择人员弹窗 -->
        <modals ref="modaluser" modal_title="添加人员" save_title="保 存" @cancellation="cancellation(2)" top="4vh"
            modal_width="40%" @save="saveclick(2)">
            <VTable :isBorder="true" :handleRow="true" isType="selection" :columns="userListcolumns" height="67vh" @selection-change="userhandleSelectionChange"
                :table-data="userList" ref="userDataList">
            </VTable>

        </modals>
        <!-- 月度工时 -->
        <modals ref="modalyuedu" modal_title="月度工时" save_title="保 存" @cancellation="cancellation(3)" top="4vh"
            modal_width="80%" @save="saveclick(3)">
            <div class="fx fx-evenlen" style="width: 100%;">
                <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                    <div class="flex header_view">
                        <div>班组：
                            <el-select  style="width:140px" v-model="yuedudata.momteamid" @change="yueduteamsList_change" filterable
                                 size="mini" placeholder="班组">
                                <el-option v-for="(item, index) in yueduteamsList" :key="index" :label="item.momteamname"
                                    :value="item.id"></el-option>
                            </el-select>
                        </div>
                        <div>年份：
                            <el-date-picker size="mini" style="width:120px" v-model="yuedudata.momyear" 
                                type="year" placeholder="年份">
                            </el-date-picker>
                        </div>
                        <div>月份：
                            <el-select style="width:200px"  v-model="yuedudata.mommonth" 
                                filterable  size="mini" placeholder="月份">
                                <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                                    :value="item.id"></el-option>
                            </el-select>
                        </div>
                        <div>统计日期：
                            <el-date-picker size="mini" @change="dateclick_change" v-model="declarantTime" type="daterange"
                                range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期">
                            </el-date-picker>
                        </div>
                    </div>
                </el-form>
                <div class="solution-header fx-e-c">
                    <div class="fx fx-group flex" style="align-items: center;">
                        <el-button size="small" @click="queryMonthlyManHour(1)">查询</el-button>
                    </div>
                </div>
            </div>
            <VTable :isBorder="true" :handleRow="true" isType="" :columns="yueduListcolumns" :height="tableHeight2"
                :table-data="yueduList">
                <template slot="momstartdate" slot-scope="scope">
                    <div>{{ scope.row.momstartdate }}-{{ scope.row.momenddate }}</div>
                </template>
            </VTable>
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
                momteamid: "",  //发起班组
                momisdistribute: "",  //审批状态
                momyear: '',
                mommonth: []
            },
            yuedudata:{
                momstartdate:'',  //开始时间
                momenddate:'',  //结束时间
                momyear:'',  //年份
                mommonth:'', //月份
                momteamid:'', //班组ID
                momteamname:''  //班组名称
            },
            monthArr: [],   //获取今年的所有月份
            Assignedworkinghours: "0:00",  //已分配工时
            remainingwork: '0:00',  //剩余工时
            inputindex: '',
            yueduList:[], //月度弹窗列表
            userList: [],  //选择人员列表
            userListids: [],  //选择人员选中的数据
            teamsList: [],  //班组下拉数据
            yueduteamsList:[], //月度弹窗下拉班组
            DispatchworkList: [],  //派工列表数据
            material_detail: [], //明细数据列表
            material_detail2: [],
            tableData: [], //主列表数据
            selectData: [], //主列表选中的数据
            columns: [
                {
                    label: "是否分配",
                    width:'100',
                    slot: "momisdistribute",
                    align: "center",
                },
                {
                    label: "年份",
                    width:'100',
                    prop: "momyear",
                    align: "center",
                },
                {
                    label: "月份",
                    width:'100',
                    prop: "mommonth",
                    align: "center",
                },
               
                {
                    label: "班组名称",
                    prop: "momteamname",
                    align: "center",
                },
                {
                    label: "参与总工时",
                    prop: "cyzgs",
                    align: "center",
                },
                {
                    label: "工时更新时间",
                    prop: "mommanhourupdatetime",
                    align: "center",
                },
                {
                    label: "最新版本",
                    prop: "momlatestversion",
                    align: "center",
                },
                {
                    label: "最新参与工时",
                    prop: "zxcygs",
                    align: "center",
                },
                {
                    label: "派工单工时",
                    prop: "pgdgs",
                    align: "center",
                },
                {
                    label: "补加工时",
                    prop: "bjgs",
                    align: "center",
                },
                // {
                //     label: "操作",
                //     width: '120',
                //     slot: "action",
                //     align: "center",
                // },

            ],
            Dispatchworkcolumns: [
                {
                    label: "人员名称",
                    prop: "momusername",
                    align: "center",
                },
                {
                    label: "分配工时",
                    slot: "fpgs",
                    align: "center",
                },
                {
                    label: "分配占比",
                    slot: "momallocatopercentage",
                    align: "center",
                },
                {
                    label: "操作",
                    width: '100',
                    slot: "action",
                    align: "center",
                },
            ],
            userListcolumns: [{
                label: "班组",
                prop: "momteamname",
                align: "center",
            }, {
                label: "姓名",
                prop: "name_chs",
                align: "center",
            },],
            yueduListcolumns: [{
                label: "年份",
                prop: "momyear",
                align: "center",
            },{
                label: "月份",
                prop: "mommonth",
                align: "center",
            },{
                label: "统计日期",
                slot: "momstartdate",
                align: "center",
            },{
                label: "班组名称",
                prop: "momteamname",
                align: "center",
            }, {
                label: "参与总工时",
                prop: "cyzgs",
                align: "center",
            },{
                label: "派工单工时",
                prop: "pgdgs",
                align: "center",
            },{
                label: "补加工时",
                prop: "bjgs",
                align: "center",
            }],
            loading: false,
            loading2: false,
            // 主列表分页参数
            isPagination: {
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            tableHeight:'',
            tableHeight2:'', //月度工时弹窗列表高度
            // 任务列表分页参数
            isPagination2: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 30, 50, 100],
                total: 0,
            },
        };
    },
    computed: {},
    watch: {},
    mounted() { 
        window.onresize = () => {
        return (() => {
            this.tableHeight = window.innerHeight - 400 + "px";
            this.tableHeight2 = window.innerHeight - 260 + "px";
        })();
        };
    },
    created() {
        this.tableHeight = window.innerHeight - 400 + "px";
        this.tableHeight2 = window.innerHeight - 260 + "px";
        this.get_queryTeamList();   //获取班组下拉数据
        this.get_month()  //获取当前年月 
        this.loadData(); //获取主页面数据
      
    },
    methods: {
         // 选择统计日期
        dateclick_change(e) {
            if (e) {
                this.yuedudata.momstartdate=util.datachange2(e[0])
                this.yuedudata.momenddate=util.datachange2(e[1])
            }else{
                this.yuedudata.momstartdate=''
                this.yuedudata.momenddate=''
            }
        },
        // 工时输入框
        fpgsinput(scope) {
            this.inputindex = this.DispatchworkList.findIndex(item => item.id === scope.row.id)
            if (!this.DispatchworkList[this.inputindex].fpgs) {
                this.DispatchworkList[this.inputindex].fpgs = ''
            }
            let totalnum = 0
            this.DispatchworkList.forEach(item => {
                totalnum += Number(item.fpgs)
            })
            let totalMinutes = this.timeToMinutes(this.handleRowClickdata.cyzgs);
            if (totalnum > totalMinutes) {
                this.Automaticassign(1)
            }
            let result = this.calculateExactPercentages(this.DispatchworkList, totalMinutes)
            result.forEach(item => {
                if (!item.fpgs) {
                    item.momallocatopercentage = '0.00%'
                }
            })
            this.DispatchworkList = result
            this.get_count()
        },
        // 计算已分配工时  剩余工时
        get_count() {
            let totalMinutes = this.timeToMinutes(this.handleRowClickdata.cyzgs);
            let totalfpgs = 0
            this.DispatchworkList.forEach((item, index) => {
                totalfpgs += Number(item.fpgs)
            })
            let remainingwork = Number(totalMinutes) - Number(totalfpgs)
            this.Assignedworkinghours = this.formatSeconds(totalfpgs),  //已分配工时
                this.remainingwork = this.formatSeconds(remainingwork)  //剩余工时
        },
        // 计算百分比
        calculateExactPercentages(arr, total) {
            // 总精度（保留四位小数）
            const PRECISION = 10000;
            // 计算每个部分的原始百分比（放大10000倍，使用整数运算）
            const scaledPercentages = arr.map(item => Math.round((item.fpgs / total) * PRECISION * 100));
            // 计算缩放后的百分比总和
            const sumScaled = scaledPercentages.reduce((sum, p) => sum + p, 0);
            // 如果总和不等于1000000（即100%），则需要调整
            if (sumScaled !== PRECISION * 100) {
                // 计算差值
                const difference = PRECISION * 100 - sumScaled;
                // 创建带索引的百分比数组，并按值排序（升序）
                const percentagesWithIndex = scaledPercentages
                    .map((p, i) => ({ p, i }))
                    .sort((a, b) => a.p - b.p);
                // 调整最小的几个百分比，直到差值被消除
                let remainingDiff = Math.abs(difference);
                let i = 0;
                while (remainingDiff > 0 && i < percentagesWithIndex.length) {
                    const index = percentagesWithIndex[i].i;
                    if (difference > 0) {
                        // 需要增加总和：给最小的百分比加1
                        scaledPercentages[index]++;
                        remainingDiff--;
                    } else {
                        // 需要减少总和：从最大的百分比减1（但不能减到负数）
                        if (scaledPercentages[index] > 0) {
                            scaledPercentages[index]--;
                            remainingDiff--;
                        }
                    }
                    i++;
                }
            }
            // 构建结果对象（转换为两位小数的百分比字符串）
            return arr.map((item, index) => ({
                ...item,
                momallocatopercentage: ((scaledPercentages[index] / PRECISION)).toFixed(2)
            }));
        },
        // 将小时转换为分钟
        timeToMinutes(time) {
            const [hours, minutes] = time.split(':').map(Number);
            return hours * 60 + minutes;
        },
        // 分钟转时间格式
        formatSeconds(seconds) {
            const h = Math.floor(seconds / 3600);
            const m = Math.floor((seconds % 3600) / 60);
            const s = seconds % 60;
            // 补零函数：确保数字为两位数
            const pad = (n) => n < 10 ? '0' + n : n;

            // 根据小时数是否存在返回不同格式
            return h > 0
                ? `${h}:${pad(m)}:${pad(s)}`
                : `${m}:${pad(s)}`;
        },
        // 将工时平均分给用户
        distributePoints(totalPoints, numPeople) {
            const basePoints = Math.floor(totalPoints / numPeople); // 每个人分到的基础分数
            const remainingPoints = totalPoints % numPeople; // 剩余的分数
            // 创建一个数组，分配基础分数
            const points = Array(numPeople).fill(basePoints);
            // 将剩余的分数分给第一个人
            points[0] += remainingPoints;
            return points;
        },
        // 1自动分配 2添加人员 3删除
        Automaticassign(e, row) {
            if (e == 1) {
                let totalMinutes = this.timeToMinutes(this.handleRowClickdata.cyzgs);
                let distribution = this.distributePoints(totalMinutes, this.DispatchworkList.length);
                this.DispatchworkList.forEach((item, index) => {
                    item.fpgs = distribution[index]
                })
                // 计算占比
                let result = this.calculateExactPercentages(this.DispatchworkList, totalMinutes)
                this.DispatchworkList = result
                this.get_count()

            } else if (e == 2) {
                this.$refs.modaluser.handchange(true);
                setTimeout(() => {
                    this.get_queryTeamUserList()
                }, 100);
            } else {
                let index = this.DispatchworkList.findIndex(item => item.id === row.id)
                this.DispatchworkList.splice(index, 1)
                this.Automaticassign(1)

            }

        },
        // 获取所有月份  当前年 月
        get_month(e) {
            var dataArr = [];
            var data = new Date();
            // 获取当前的年
            let currentYear = data.getFullYear();
            // 获取当前的月份
            let currentMonth = data.getMonth() + 1;
            if(e==1){
                this.yuedudata.momyear = data.getTime()
                this.yuedudata.mommonth = currentMonth
            }else{
                this.queryVo.momyear = data.getTime()
                this.queryVo.mommonth = [currentMonth]
            }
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
        // 查询月度列表
        queryMonthlyManHour(){
            let loadingInstance = this.$Loading.service();
            let datas={
                momstartdate:this.yuedudata.momstartdate,
                momenddate:this.yuedudata.momenddate,
                momyear:this.yuedudata.momyear? new Date(this.yuedudata.momyear).getFullYear() + '' : '',
                mommonth:this.yuedudata.mommonth?String(this.yuedudata.mommonth).padStart(2, '0'):'',
                momteamid:this.yuedudata.momteamid,
                momteamname:this.yuedudata.momteamname
            }
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryMonthlyManHour",datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.yueduList=res.data.data
                    } else {
                        this.$message({ type: "error", message: res.data.info });
                    }
                }
            });
        },
        // 月度弹窗选择班组事件
        yueduteamsList_change(e){
            this.yueduteamsList.forEach(item=>{
                if(e==item.id){
                    this.yuedudata.momteamname=item.momteamname
                }
            })
        },
        // 获取当前班组
        get_queryUserTeamList() {
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryUserTeamList", {}).then((res) => {
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        if(res.data.data&&res.data.data.length>0){
                            let yueduteamsList=[]
                            this.teamsList.forEach(item=>{
                                if(item.id==res.data.data[0].id){
                                    yueduteamsList.push(item)
                                }
                            })
                            this.yuedudata.momteamid=yueduteamsList.length>0?yueduteamsList[0].id:''
                            this.yuedudata.momteamname=yueduteamsList.length>0?yueduteamsList[0].momteamname:''
                            this.yueduteamsList=yueduteamsList
                        }
                    } else {
                        this.$message({ type: "error", message: res.data.info });
                    }
                }
            });
        },
        // 获取班组下拉数据
        get_queryTeamList() {
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryTeamList", {}).then((res) => {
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
        filterArrayById(arr1, arr2) {
            const idsInArr1 = new Set(arr1.map(item => item.id));
            return arr2.filter(item => !idsInArr1.has(item.id));
        },
        // 获取人员下拉数据
        get_queryTeamUserList() {
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryTeamUserList", {}).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        let resultData = []
                        if (res.data.data && res.data.data.length > 0) {
                            resultData = this.filterArrayById(this.DispatchworkList, res.data.data)
                        }
                        this.userList = resultData
                    } else {
                        this.userList = [];
                        this.$message({ type: "error", message: res.data.info });
                    }
                } else {
                    this.userList = [];
                }
            });
        },
        // 表头样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }
        },
        // 任务派工弹窗取消 1工时分配取消 2选择人员取消 3月度工时取消
        cancellation(e) {
            if (e == 1) {
                this.DispatchworkList = []  //清空任务数据
                this.$refs.modalbujia.handchange(false);
                this.Assignedworkinghours= "0:00",  //已分配工时
                this.remainingwork='0:00'  //剩余工时
            } else if(e==2){
                this.userList = []
                this.$refs.modaluser.handchange(false);
            }else{
                this.yueduList=[]
                this.declarantTime=[]
                this.$refs.modalyuedu.handchange(false);
                for (let key in this.yuedudata) {
                if (Array.isArray(this.yuedudata[key])) {
                    this.yuedudata[key] = [];
                } else if (typeof this.yuedudata[key] === 'boolean') {
                    this.yuedudata[key] = false;
                } else {
                    this.yuedudata[key] = '';
                }
            }
            }
        },
        // 任务弹窗确定 1工时分配保存 2选择人员确定 3月度工时确定
        saveclick(e) {
            if (e == 1) {
                if (this.DispatchworkList.length == 0) {
                    this.$message({ type: 'error', message: '暂无可保存的数据！' }); return
                }
                let detailList = []
                for (let index = 0; index < this.DispatchworkList.length; index++) {
                    let item = this.DispatchworkList[index]
                    if (item.fpgs <= 0) {
                        this.$message({ type: 'error', message: '请输入第' + (index + 1) + '行的分配工时' }); return
                    }
                    detailList.push({
                        "momusername": item.momusername,
                        "fpgs": this.formatSeconds(item.fpgs),
                        "momallocatopercentage": Number(item.momallocatopercentage)
                    })
                }
                let datas = {
                    detailList: detailList,
                    bccygs: this.handleRowClickdata.cyzgs,
                    parentid: this.handleRowClickdata.id
                }
                let loadingInstance = this.$Loading.service();
                this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/addAllocateRecode", datas).then((res) => {
                    this.$nextTick(() => { loadingInstance.close(); });
                    if (res.status == 200) {
                        if (res.data.status == 200) {
                            this.$message({ type: 'success', message: '保存成功！' });
                            this.cancellation(1)
                            setTimeout(() => {
                                this.loadData()
                            }, 200);
                        } else {
                            this.$message({ type: 'error', message: res.data.info || '提交失败' });
                        }
                    }
                });
            } else if(e==2){
                if (this.userListids.length == 0) {
                    this.$message({ type: 'error', message: '请选择人员后再保存' }); return
                }
                let DispatchworkList = []
                this.userListids.forEach(item => {
                    DispatchworkList.push({
                        'id': item.id,
                        "momusername": item.name_chs,
                        "fpgs": 0,
                        "momallocatopercentage": 0
                    })
                })
                this.DispatchworkList = this.DispatchworkList.concat(DispatchworkList)
                this.cancellation(2)
                this.Automaticassign(1)
            }else{
                  if (this.yueduList.length == 0) {
                        this.$message({ type: 'error', message: '暂无可保存的数据！' }); return
                  }
                 let loadingInstance = this.$Loading.service();
                this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/addMonthlyManHour", this.yueduList).then((res) => {
                    this.$nextTick(() => { loadingInstance.close(); });
                    if (res.status == 200) {
                        if (res.data.status == 200) {
                            this.$message({ type: "success", message: '保存成功！' });
                            this.cancellation(3)
                            this.loadData(1)
                        } else {
                            this.$message({ type: "error", message: res.data.info });
                        }
                    }
                });
            }
        },

        // 获取左侧明细
        get_queryAddWorkingHoursDetail() {
            this.material_detail2 = [] //清空明细数据
            this.loading = true;
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryAllocateRecodeList", {
                parentid: this.handleRowClickdata.id,
                currentPage: 1,
                pageSize: 100
            }).then((res) => {
                this.loading = false;
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.material_detail = res.data.data
                    } else {
                        this.material_detail = []
                        this.$message({ type: 'error', message: res.data.info || '查询失败！' + res.data.status });
                    }
                }
            });
        },
        // 获取右侧分配详情
        get_queryRecodeDetailList(row) {
            this.loading2 = true;
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryRecodeDetailList", {
                parentid: row.id,
                currentPage: 1,
                pageSize: 100
            }).then((res) => {
                this.loading2 = false;
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.material_detail2 = res.data.data
                    } else {
                        this.material_detail = []
                        this.$message({ type: 'error', message: res.data.info || '查询失败！' + res.data.status });
                    }
                }
            });
        },

        // 获取主列表数据方法
        loadData(e) {
            this.handleRowClickdata = {}; //清空行点击事件的数据
            this.material_detail = [] //清空明细数据
            this.material_detail2 = [] //清空明细数据
            if (e == 1) { this.isPagination.pageNumber = 1 }
            let paddedDay = []
            if (this.queryVo.mommonth.length > 0) {
                this.queryVo.mommonth.forEach(item => {
                    let times = item
                    item = String(times).padStart(2, '0');
                    paddedDay.push(item)
                })
            }
            let datas = {
                momteamid: this.queryVo.momteamid,  //发起班组
                momisdistribute: this.queryVo.momisdistribute,  //审批状态
                momyear: this.queryVo.momyear ? new Date(this.queryVo.momyear).getFullYear() + '' : '',
                mommonth: paddedDay.join(','),
                currentPage: this.isPagination.pageNumber,
                pageSize: this.isPagination.pageSize
            }
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryAllocatedList", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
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

        // 主列表按钮操作  1工时分配 2月度工时 3工时刷新
        inspectclick(row, type) {
            if (type == 1) {
                this.$refs.modalbujia.handchange(true);
            } else if (type == 2) {
                this.get_queryUserTeamList()
                this.get_month(1)
                 this.$refs.modalyuedu.handchange(true);
            } else {
                let loadingInstance = this.$Loading.service();
                this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/updateMonthlyManHour", {
                    ids:this.handleRowClickdata.id
                }).then((res) => {
                    this.$nextTick(() => { loadingInstance.close(); });
                    if (res.status == 200) {
                        if (res.data.status == 200) {
                            this.$message({ type: "success", message: '刷新成功！' });
                            this.loadData(1)
                        } else {
                            this.$message({ type: "error", message: res.data.info });
                        }
                    }
                });
            }
        },
        // 选择人员选中的数据
        userhandleSelectionChange(e) {
            this.userListids = e;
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
            this.get_queryRecodeDetailList(row)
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
        },


    },
};
</script>
<style scoped>
::v-deep .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 15px;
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