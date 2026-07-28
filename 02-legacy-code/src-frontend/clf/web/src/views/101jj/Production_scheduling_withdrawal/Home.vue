<template>
    <div>
        <!-- 搜索栏-->
        <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
            <div class="fx fx-evenlen" style="width: 100%;">
                <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                    <div class="flex header_view">
                        <div>工号：
                            <el-input style="width: 140px" v-model="queryVo.momJobNumber" clearable
                                @keyup.enter.native="loadData(1)" placeholder="工号" size="mini"></el-input>
                        </div>
                        <div>部件图号：
                            <el-input style="width: 140px" v-model="queryVo.momPartsDrawingNumber" clearable
                                @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
                        </div>
                    </div>
                </el-form>
                <div class="solution-header fx-e-c">
                    <div class="fx fx-group flex" style="align-items: center;">
                        <el-button size="small" @click="loadData(1)">筛选</el-button>
                        <!-- <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
                            <span class="icon iconfont">&#xe6b1;</span>
                        </button> -->
                    </div>
                </div>
            </div>
        </div>
    
        <!-- 主页表格 -->
        <div class="main-table">
            <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
                <div class="fx" style="align-items: baseline">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>APS排产撤回</h4>
                </div>
                <div class="fx fx-group"> <el-button size="small" :disabled="tableids.length==0"
                        @click="inspectclick">撤回</el-button></div>
            </div>
            <!-- 表格主体 :isPagination="isPagination"-->
            <div class="table-body fx-fill">
                <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="selection" :columns="columns"
                    ref="multipleTable" :height="tableHeight" :table-data="tableData" @checkbox-change="handleRowClick"
                    @handleRowClick="handleRowClick"  @handlePageSize="handlePageSize"
                    @handlePageNumber="handlePageNumber" @selection-change="handleSelectionChange">
                    <template slot="momOrderStatus" slot-scope="{ row }">
                        <el-tag v-if="row.momOrderStatus == 'WXF'" type="info" effect="dark">未下发</el-tag>
                        <el-tag v-if="row.momOrderStatus == 'SCDDXF'" type="" effect="dark">生产订单下发</el-tag>
                        <el-tag v-if="row.momOrderStatus == 'PGDXF'" type="success" effect="dark">派工单下发</el-tag>
                    </template>
                    <template slot="momMaterial" slot-scope="{ row }">
                        <el-tag v-if="row.momMaterial == 'N'" type="info" effect="dark">未齐套</el-tag>
                        <el-tag v-if="row.momMaterial == 'Y'" type="success" effect="dark">已齐套</el-tag>
                    </template>
                    <template slot="orderStatusOs" slot-scope="{ row }">
                        <span v-if="row.orderStatusOs == 0">生产中</span>
                        <span v-if="row.orderStatusOs == 1">领料中</span>
                        <span v-if="row.orderStatusOs == 2">待下达</span>
                        <span v-if="row.orderStatusOs == 3">已下达</span>
                        <span v-if="row.orderStatusOs == 4">待材料</span>
                        <span v-if="row.orderStatusOs == 11">无</span>
                    </template>
                    <template slot="momFullset" slot-scope="{ row }">
                        <el-tag v-if="row.momFullset == 'N'" type="info" effect="dark">未齐套</el-tag>
                        <el-tag v-if="row.momFullset == 'Y'" type="success" effect="dark">已齐套</el-tag>
                    </template>
                      <template slot="momIsSuspend" slot-scope="{ row }">
                        <el-tag v-if="row.momIsSuspend == 'N'" type="info" effect="dark">否</el-tag>
                        <el-tag v-if="row.momIsSuspend == 'Y'" type="success" effect="dark">是</el-tag>
                    </template>
                </VTable>
            </div>
        </div>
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
            handleRowClickdata: {}, //主列表行点击数据
            // 组列表筛选条件
            queryVo: {
                momJobNumber: '', //工号119122
                momPartsDrawingNumber: '', //部件图号62S215MX
            },
            monthArr: [],   //获取今年的所有月份
            workshopList: [],  //车间下拉数据
            tableData: [], //主列表数据
            selectData: [], //主列表选中的数据
            columns: [
               
                {
                    label: "工号",
                    prop: "jobNumber",
                    align: "center",
                },
                {
                    label: "部件图号",
                    prop: "partsDrawingNumber",
                    align: "center",
                },
                {
                    label: "部件名称",
                    slot: "partsDrawingName",
                    align: "center",
                },
                {
                    label: "任务批次号",
                    prop: "apsNo",
                    align: "center",
                },
                {
                    label: "下发时间",
                    prop: "apsDate",
                    align: "center",
                },
                {
                    label: "产线",
                    prop: "lineName",
                    align: "center",
                },
            ],
            tableHeight:'',
            tableids:[],
            loading: false,
            loading2: false,
            // 主列表分页参数
            isPagination: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 30, 50, 100, 150],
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
			this.tableHeight = window.innerHeight - 150+'px'
		})()
	}
    },
    created() {
        this.tableHeight = window.innerHeight - 150+'px'
    },
    methods: {

        // 获取所有月份  当前年 月
        get_month(e) {
            var dataArr = [];
            var data = new Date();
            // 获取当前的年
            let currentYear = data.getFullYear();
            // 获取当前的月份
            let currentMonth = data.getMonth() + 1;
            if (e == 1) {
                this.yuedudata.momyear = data.getTime()
                this.yuedudata.mommonth = currentMonth
            } else {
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
        // 表头样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }
        },
        // 获取车间数据
        get_workshop() {
            let datas = {
                datalist: [],
                IsUsePagination: false,
            };
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/gcjmsymgcglform_frm/extension/filter", this.$axiosdata(datas)).then((res) => {
                if (res.status == 200) {
                    this.workshopList = res.data.returnValue.result;
                } else {
                    this.workshopList = [];
                }
            });
        },
    
        // 执行撤回接口
        Executedistribution(){
            let ids=this.tableids.map(item => item.id)
             const loading = this.$loading({
                lock: true,
                text: "正在撤回中...",
                spinner: "el-icon-loading",
            });
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/aps/componentOrder/aps/rollBack/101", ids).then((res) => {
                 loading.close();
                if (res.status != 500) {
                    this.$message({ type: 'success', message:'撤回成功！' });
                    setTimeout(() => {
                        this.loadData()
                    }, 300);
                } 
            });
        },
        // 主列表操作
        inspectclick() {
            this.$confirm('确定要撤回吗?', '温馨提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
            }).then(() => {
                this.Executedistribution()
            }).catch(() => { });
        },

        // 获取主列表数据方法
        loadData(e) {
            if(!this.queryVo.momJobNumber||!this.queryVo.momPartsDrawingNumber){
                this.$message({ type: 'error', message:'工号部件图号必填！' });return
            }
            this.queryVo = util.funtrim(this.queryVo);
            this.handleRowClickdata = {}; //清空行点击事件的数据
             let loadingInstance = this.$Loading.service();
            this.$http.get("/api/dgmompt/dgmomgl/v1.0/aps/componentOrder/aps/log/"+this.queryVo.momJobNumber+'/'+this.queryVo.momPartsDrawingNumber).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    this.tableData = res.data||[];
                } else {
                    this.tableData = [];
                }
            });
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
        },
        // 重置主列表筛选条件
        resetForm() {
            this.queryVo=util.resetForm(this.queryVo)
            this.tableData=[]
            // this.loadData(1);
        },
        //主列表 一页显示条数
        handlePageSize(e) {
            this.isPagination.pageSize = e;
            this.loadData();
        },
        // 主列表 页码
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.loadData();
        },
        // 主列表获取选中的ids
        handleSelectionChange(e) {
            this.tableids=e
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

.el-table__empty-text {
    line-height: 200px;
}
</style>