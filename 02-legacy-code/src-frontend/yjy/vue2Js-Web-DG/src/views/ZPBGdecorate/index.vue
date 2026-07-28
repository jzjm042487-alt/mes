<template>
    <div id="spmain">
        <el-container>
            <el-main>
                <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                    <div>
                        <el-form-item label="工号">
                            <el-input clearable placeholder="工号" style="width: 140px" @keyup.enter.native="search_click"
                                v-model="formInline.componentOrderId_jobNumber"></el-input>
                        </el-form-item>
                        <el-form-item label="部件图号">
                            <el-input clearable placeholder="部件图号" style="width: 140px"
                                @keyup.enter.native="search_click"
                                v-model="formInline.componentOrderId_partsDrawingNumber"></el-input>
                        </el-form-item>
                        <el-form-item label="零件图号">
                            <el-input clearable placeholder="零件图号" style="width: 140px"
                                @keyup.enter.native="search_click"
                                v-model="formInline.componentOrderId_componentDrawingNumber"></el-input>
                        </el-form-item>
                        <el-form-item label="开始时间">
                            <el-date-picker @change="search_click" value-format="yyyy-MM-dd"
                                v-model="formInline.beginDate" type="date">
                            </el-date-picker>
                            <!-- type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" -->
                        </el-form-item>
                        <!-- <el-form-item label="结束日期">
                            <el-date-picker value-format="yyyy-MM-dd" v-model="formInline.searchenddate" type="daterange"
                                range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期"></el-date-picker>
                        </el-form-item> -->
                    </div>
                    <div>
                        <el-form-item>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="search_click">查询</button>
                        </el-form-item>
                    </div>
                </el-form>
                <div class="fx-b-c">
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>装配报工-装点</h4>
                    </div>
                    <div>
                        <button class="btn  bgcolor" style="margin-right:10px" v-preventReClick icon="el-icon-search"
                            @click="zpjhPlan_click">装配计划</button>
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            @click="Capacityclick">产能校验</button>
                    </div>
                </div>
                <!-- :height="'400px'"  -->
                <VTable :highlightCurrentRow="true" height="75vh" :isBorder="true" :loading="loading" :columns="columns"
                    :table-data="tableData" :isPagination="isPagination" @handlePageSize="handlePageSize"
                    @handlePageNumber="handlePageNumber" @row-click="handleRowClick">
                    <template slot="option" slot-scope="{row}">
                        <button class="btn  bgcolor" style="margin-right:10px" v-preventReClick icon="el-icon-search"
                            @click="BG_click(row)">报工</button>
                        <button class="btn  bgcolor" @click="BGjl_click(row)" v-preventReClick
                            icon="el-icon-search">报工记录</button>
                    </template>
                    <template slot="partsDrawingNumber" slot-scope="{row}">
                        <span v-if="row.componentOrderId"> {{
                            row.componentOrderId.componentOrderId_partsDrawingNumber }}</span>
                    </template>
                    <template slot="jobNumber" slot-scope="{row}">
                        <span v-if="row.componentOrderId">{{ row.componentOrderId.componentOrderId_jobNumber }}</span>
                    </template>
                    <template slot="componentDrawingNumber" slot-scope="{row}">
                        <span v-if="row.componentOrderId"> {{
                            row.componentOrderId.componentOrderId_componentDrawingNumber }}</span>
                    </template>
                    <template slot="reportNum" slot-scope="{row}">
                        <span v-if="row.componentOrderId"> {{ row.reportNum
                            }}</span>
                    </template>
                    <template slot="productionStatus" slot-scope="{row}">
                        <span v-if="row.componentOrderId">
                            <span v-if="row.productionStatus == 0">
                                未开始
                            </span>
                            <span v-if="row.productionStatus == 1">
                                生产中
                            </span>
                            <span v-if="row.productionStatus == 2">
                                已完工
                            </span>
                        </span>
                    </template>
                    <template slot="assemblyPlanStatus" slot-scope="{row}">
                        <span v-if="row.componentOrderId">
                            <span v-if="row.componentOrderId.componentOrderId_assemblyPlanStatus == 0">
                                未计划
                            </span>
                            <span v-if="row.componentOrderId.componentOrderId_assemblyPlanStatus == 1">
                                计划中
                            </span>
                            <span v-if="row.componentOrderId.componentOrderId_assemblyPlanStatus == 2">
                                计划完成
                            </span>
                        </span>
                    </template>
                    <template slot="endnum" slot-scope="{row}">
                        <span v-if="row.componentOrderId">
                            {{ row.dailyDischargeNum - row.reportNum }}
                        </span>
                    </template>

                </VTable>
            </el-main>
        </el-container>
        <AssemblingPlanningedit ref="assemblingplanningedit" @search_click="search_click"></AssemblingPlanningedit>
        <AssemblyWorkReport ref="AssemblyWorkReport" @bg_click="bg_click" @handleClose="bg_click"></AssemblyWorkReport>
        <el-dialog title="报工记录" top="30px" :visible.sync="dialogVisible" width="60%" :before-close="handleClose">
            <VTable :isBorder="true" height="80vh" :columns="columnsBGJL" :table-data="tableDataBGJL">
            </VTable>
        </el-dialog>
        <el-dialog title="产能校验" top="4vh" :visible.sync="Capacitypopup" :close-on-click-modal="false" width="95%"
            :before-close="Capacity_Close">
            <div style="height: 84vh;overflow: auto;" v-loading="loading">
                <!-- 工序负荷列表 -->
                <div style="display: flex;align-items: center;padding-bottom: 10px;">
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <div style="font-weight: 600;font-size: 16px;padding-right: 20px;">工序负荷</div>
                    </div>
                    日期选择：
                    <el-date-picker size="mini" value-format="yyyy-MM-dd" @change="starendTime_change"
                        v-model="starendTime" type="daterange" range-separator="至" start-placeholder="开始日期"
                        end-placeholder="结束日期"></el-date-picker>

                    <div style="margin-left: 10px">
                        <button class="btn bgcolor" v-preventReClick icon="el-icon-search"
                            @click="Capacitybalance">产能平衡</button>
                    </div>
                </div>

                <el-table :header-cell-style="tableHeaderColor" @row-click="handleRowCapacityData" :data="CapacityData"
                    height="270px" ref="Capacity" stripe :cell-style="cellStyle" border>
                    <el-table-column align="center" width="55" fixed="left" type="index" label="序号"> </el-table-column>
                    <el-table-column align="center" fixed="left" width="130" prop="processName" label="工序">
                    </el-table-column>
                    <el-table-column align="center" v-for="(item, i) in Discharge_format" :key="i" :prop="i" :label="i">
                    </el-table-column>
                    <el-table-column align="center" fixed="right" width="100" prop="totalnumber" label="合计">
                        <template slot-scope="{row}">
                            <span>{{ row.totalnumber }}%</span>
                        </template>
                    </el-table-column>
                </el-table>
                <!-- 负荷明细 -->
                <div style="display: flex;align-items: center;padding: 10px 0; ">
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <div style="font-weight: 600;font-size: 16px;padding-right: 20px;">负荷明细</div>
                        <span v-if="changedata.processName">工序名称：{{ changedata.processName }}</span>
                    </div>
                </div>
                <el-table :header-cell-style="tableHeaderColor" :data="CapacityDatadetail" height="300px"
                    ref="Capacitydetail" stripe :cell-style="{ padding: '5px 0', 'font-size': '13px' }" border>
                    <el-table-column align="center" width="55" fixed="left" type="index" label="序号"> </el-table-column>
                    <el-table-column align="center" fixed="left" width="130" prop="componentDrawingNumber" label="零件图号">
                    </el-table-column>
                    <el-table-column align="center" v-for="(val, k) in Spelling_format" :key="k" :prop="k" :label="k">
                    </el-table-column>
                    <el-table-column align="center" fixed="right" width="100" prop="totalnumber"
                        label="合计"></el-table-column>
                </el-table>
            </div>

        </el-dialog>
    </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import AssemblingPlanningedit from "./AssemblingPlanningedit.vue";
import AssemblyWorkReport from './AssemblyWorkReport.vue'
import utils from "@/utils/utils";
export default {
    components: {
        VTable,
        AssemblingPlanningedit,
        AssemblyWorkReport,
    },
    data() {
        return {
            // 产能校验
            CapacityData: [],  //工序负荷列表
            Discharge_format: { '': '' },    //工序负荷动态数据
            Spelling_format: { '': '' },
            CapacityDatadetail: [],   //负荷明细数据
            Capacitypopup: false,
            starendTime: [],
            changedata: {},  //行点击的数据
            loading: false,


            tableDataBGJL: [],
            columnsBGJL: [
                {
                    label: "批次号",
                    prop: "batchNo",
                    align: "center",
                },
                {
                    label: "报工时间",
                    prop: "reportDate",
                    align: "center",
                },
                {
                    label: "报工详情",
                    prop: "detail",
                    align: "center",
                },
            ],
            dialogVisible: false,
            isPagination: {//分页
                pageNumber: 1,
                pageSize: 15,
                pageSizeOptions: [15, 25, 35, 50, 100],
                total: 0,
            },
            formInline: {},
            loadingkC: false,
            tableData: [],
            tableDataKC: [],
            columns: [
                {
                    label: "报工状态",
                    prop: "productionStatus",
                    align: "center",
                    with: '200px',
                    slot: 'productionStatus',
                },
                {
                    label: "计划状态",
                    prop: "assemblyPlanStatus",
                    align: "center",
                    with: '200px',
                    slot: 'assemblyPlanStatus',
                }, {
                    label: "工号",
                    prop: "jobNumber",
                    align: "center",
                    width: '100px',
                    slot: 'jobNumber'
                },
                {
                    label: "部件图号",
                    prop: "partsDrawingNumber",
                    align: "center",
                    width: '150px',
                    slot: 'partsDrawingNumber'
                },
                {
                    label: "零件图号",
                    prop: "componentDrawingNumber",
                    align: "center",
                    width: '130px',
                    slot: 'componentDrawingNumber'
                },
                {
                    label: "装配平台",
                    prop: "lineName",
                    align: "center",
                    with: '200px'
                    // }, {
                    //     label: "班组",
                    //     prop: "momjobnumber",
                    //     align: "center",
                    //     with: '200px'
                    // }, {
                    //     label: "班次",
                    //     prop: "momjobnumber",
                    //     align: "center",
                    //     with: '200px'
                }, {
                    label: "开始日期",
                    prop: "beginDate",
                    align: "center",
                    with: '200px'
                }, {
                    label: "结束日期",
                    prop: "endDate",
                    align: "center",
                    with: '200px'
                }, {
                    label: "排产量",
                    prop: "dailyDischargeNum",
                    align: "center",
                    with: '200px'
                }, {
                    label: "已完成量",
                    prop: "reportNum",
                    align: "center",
                    with: '200px',
                    slot: 'reportNum'
                }, {
                    label: "待完成量",
                    prop: "endnum",
                    align: "center",
                    slot: 'endnum'
                }, {
                    label: "操作",
                    align: "center",
                    width: '200px',
                    slot: 'option'
                },
            ],
            columnsKC: [
                {
                    label: "状态",
                    prop: "momjobnumber",
                    align: "center",
                    with: '200px'
                }, {
                    label: "管屏图号",
                    prop: "momjobnumber",
                    align: "center",
                    with: '200px'
                }, {
                    label: "需求数量",
                    prop: "momjobnumber",
                    align: "center",
                    with: '200px'
                }, {
                    label: "库存量",
                    prop: "momjobnumber",
                    align: "center",
                    with: '200px'
                },
            ],
        }
    },
    created() {
        this.getmiandata()

    },
    methods: {
        // 点击产能平衡
        async Capacitybalance() {
            this.$Loading.service();
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/partsProcessLoad/balance', {})
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close(); });
        },
        //获取产能校验列表数据
        async get_Capacity_verification(e) {
            this.loading = true
            this.CapacityDatadetail = []
            let datas = {
                beginDate: utils.datachange2(this.starendTime[0]),
                endDate: utils.datachange2(this.starendTime[1]),
                processName: e || ''
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/partsProcessLoad', datas)
            this.loading = false
            if (res.length > 0) {
                res.forEach(item => {
                    item.totalnumber = 0
                    item.currentDate = utils.datachange2(item.currentDate)
                    item.partsProcessLoadSubVos.forEach(items => {
                        items.currentDate = utils.datachange2(items.currentDate)
                        item.totalnumber += Number(items.loadTime)
                    })
                })
                if (!e) {
                    this.CapacityData = res
                    this.Discharge_format = {}
                    this.formatdata(1);    //调用动态表格处理
                    this.$refs.Capacity.doLayout()
                    this.$nextTick(() => {
                        this.$refs.Capacity.doLayout()
                    });
                } else {
                    this.CapacityDatadetail = res
                    this.Spelling_format = {}
                    this.formatdata(2);    //调用动态表格处理
                    this.$nextTick(() => {
                        this.$refs.Capacitydetail.doLayout()
                    });
                }
            } else {

            }

        },
        cellStyle({ row, column, rowIndex, columnIndex }) {
            if (columnIndex > 1) {
                // 动态字段背景颜色变化
                if (columnIndex > 1 && row[column.property] > 100) {
                    return 'background-color:#e15b6d'
                } else {
                    return 'background-color:#33CEAC'
                }
            }

        },
        // 点击主列表产能校验按钮
        Capacityclick() {
            this.Capacitypopup = true
            this.starendTime = [utils.getStartTime(), utils.getEndTime()]
            this.get_Capacity_verification()
        },
        // 工序负荷列表行点击
        handleRowCapacityData(row) {
            this.changedata = row
            this.get_Capacity_verification(row.processName)
        },
        // 产能弹窗日期选择事件
        starendTime_change(e) {
            this.starendTime = e ? e : []
            if (!e) {
                this.CapacityData = []
                this.CapacityDatadetail = []
                this.changedata.processName = ''
                this.Discharge_format = { '': '' }
                this.Spelling_format = { '': '' }
            } else {
                this.get_Capacity_verification()
            }
        },
        // 表格头部样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return 'color:rgb(55, 55, 55);font-size:13px;height:28px;background-color: #f8f6f6;'
            }
        },
        // 产能校验弹窗关闭事件
        Capacity_Close() {
            this.Capacitypopup = false
            this.CapacityData = []
            this.CapacityDatadetail = []
            this.Discharge_format = { '': '' }
            this.Spelling_format = { '': '' }

        },
        // 处理动态数据的方法 1工序负荷  2负荷明细
        formatdata(e) {
            if (e == 1) {
                let obj = this.Discharge_format;
                this.CapacityData = this.CapacityData.map((item, i, arr) => {
                    const arrList = item.partsProcessLoadSubVos ? item.partsProcessLoadSubVos : []
                    let discharge = { ...item };
                    arrList.map((item, i, arr) => {
                        discharge[item.currentDate] = item.loadTime;
                        if (obj.hasOwnProperty(item.currentDate)) {
                            return
                        } else {
                            obj[item.currentDate] = 1;
                        }
                    })
                    return discharge;
                })

            } else {
                let obj = this.Spelling_format;
                this.CapacityDatadetail = this.CapacityDatadetail.map((item, i, arr) => {
                    const arrList = item.partsProcessLoadSubVos ? item.partsProcessLoadSubVos : []
                    let discharge = { ...item };
                    arrList.map((item, i, arr) => {
                        discharge[item.currentDate] = item.loadTime;
                        if (obj.hasOwnProperty(item.currentDate)) {
                            return
                        } else {
                            obj[item.currentDate] = 1;
                        }
                    })
                    return discharge;
                })
            }
        },
        bg_click() {
            this.search_click()
        },
        BGjl_click(row) {
            this.dialogVisible = true
            this.reportRecord(row)
        },
        //获取报工记录
        async reportRecord(row) {
            let res = await this.$get('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/reportRecord/' + row.id, {},
            )
            this.tableDataBGJL = res
        },
        //aserLofting
        async reportRecord1(row, e) {
            this.$refs.AssemblyWorkReport.init(row)
            // this.loading=true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/laserLofting', {
                material_id: row.componentOrderId.componentOrderId_componentDrawingNumber,
                line_id: row.lineId
            })
            // this.loading=false
            // if(res.status!=500){
            //     this.$refs.AssemblyWorkReport.init(row)
            // }else{
            //     this.$message({
            //         message: '激光放样连接失败',
            //         type: 'error'
            //     });
            // }

        },
        BG_click(row) {
            this.reportRecord1(row)
        },
        async getmiandata() {
            // 请求前封装参数格式调用
            let data = {
                datalist: [],
                IsUsePagination: true,
                pageNumber: this.isPagination.pageNumber,
                pageSize: this.isPagination.pageSize
            }
            for (var i in this.formInline) {
                if (Array.isArray(this.formInline[i])) {
                    console.log(this.formInline[i]);
                    if (this.formInline[i].length > 0) {
                        this.formInline[i].map(item => {
                            data.datalist.push({
                                name: i,
                                value: item,
                                Compare: i == 'name' || i == 'partTypeId' ? 6 : 0
                            })
                        })

                    }
                } else {
                    if (i == 'beginDate') {
                        if (this.formInline[i]) {
                            data.datalist.push({
                                name: i,
                                value: this.formInline[i],
                                Compare: i == 'name' || i == 'partTypeId' ? 6 : 0
                            })
                            data.datalist.push({
                                name: i,
                                value: this.formInline[i],
                                Compare: i == 'name' || i == 'partTypeId' ? 6 : 0
                            })
                        }
                    } else {
                        if (this.formInline[i]) {
                            data.datalist.push({
                                name: 'componentOrderId.' + i,
                                value: this.formInline[i],
                                Compare: 6// i == 'name' ? 6 : 0
                            })
                        }
                    }

                }
            }
            // 调用参数封装方法
            this.loading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/assemblyplanpage_frm/extension/filter',
                this.$Axiosdata(data)
            )
            this.tableData = res.returnValue.result
            this.isPagination.total = res.returnValue.pagination.totalCount
            this.loading = false
            // 
        },
        zpjhPlan_click() {
            this.$refs.assemblingplanningedit.init()
        },
        handleClose() {
            this.dialogVisible = false
        },
        // 查询
        search_click() {
            this.isPagination.pageNumber = 1;
            this.getmiandata()
        },
        // 一页显示条数
        handlePageSize(e) {
            this.isPagination.pageSize = e;
            this.getmiandata()
        },
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.getmiandata()
        },
        async handleRowClick(row) {

        },

    }
}
</script>
<style>
#spmain {
    padding: 10px;

}

.MainHeader {
    display: flex;
    justify-content: space-between
}
</style>