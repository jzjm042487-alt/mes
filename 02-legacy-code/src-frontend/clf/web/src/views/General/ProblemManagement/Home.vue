<template>
    <div>
        <!-- 搜索栏-->
        <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
            <div class="fx fx-evenlen" style="width: 100%;">
                <el-form :model="queryVo" @submit.native.prevent label-width="100px" class="fx fx-warp">
                    <div class="flex " style="padding-top: 0;">
                        <div style="padding-right: 15px;">
                            问题分类
                            <el-select size="mini" filterable style="width: 150px;" v-model="queryVo.momCategory"
                                @change="loadData(1)" clearable placeholder="问题分类">
                                <el-option v-for="(item, index) in wtflList" :key="index" :label="item.dictionaryTip"
                                    :value="item.dictionaryTip"></el-option>
                            </el-select>
                        </div>
                        <div style="padding-right: 15px;">
                            状态
                            <el-select size="mini" style="width: 150px;" v-model="queryVo.momStatus"
                                @change="loadData(1)" clearable placeholder="状态">
                                <el-option label="待处理" value="0"></el-option>
                                <el-option label="已关闭" value="1"></el-option>
                            </el-select>
                        </div>
                        <div style="padding-right: 15px;">
                            提问时间
                            <el-date-picker @change="daterangetimeChange" v-model="daterangetime" size="mini"
                                type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期">
                            </el-date-picker>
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
        <!-- 主页表格 -->
        <div class="main-table">
            <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
                <div class="fx" style="align-items: baseline">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>问题管理</h4>
                </div>
                <div class="fx fx-group">
                    <!-- <el-button size="small" @click="inspectclick">新增</el-button> -->
                </div>
            </div>
            <div class="table-body fx-fill">
                <VTable :isBorder="true" :columns="columns" ref="multipleTable" :height="tableHeight"
                    :table-data="tableData" @selection-change="handleSelectionChange" :isPagination="isPagination"
                    @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber">
                    <!-- 状态 -->
                    <template slot="momStatus" slot-scope="{row}">
                        <el-tag size="mini" effect="dark"
                            :type="row.momStatus == 0 ? 'danger' : 'success'">{{ row.momStatus == 0 ? '待处理' : '已关闭' }}</el-tag>
                    </template>
                    <template slot="action" slot-scope="{row}">
                        <el-button size="mini" @click.stop="datalist_change(row, 1)">详情</el-button>
                        <el-button size="mini" :disabled="row.momStatus == 1"
                            style="background-color: #f78989;border: 1px solid #f78989"
                            @click.stop="datalist_change(row, 2)">关闭</el-button>
                    </template>
                </VTable>
            </div>
        </div>
        <!-- 详情和关闭弹窗组件 -->
        <DetailModal ref="detailModal" :data="handleRowClickdata" :actionUrl="actionUrl" @cancellation="handleDetailCancellation"></DetailModal>
        <CloseModal ref="closeModal" :rowId="handleRowClickdata.id" @cancellation="handleCloseCancellation" @success="handleCloseSuccess"></CloseModal>
    </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
import DetailModal from "./DetailModal.vue";
import CloseModal from "./CloseModal.vue";
export default {
    name: "HomeView",
    components: {
        modals, VTable, DetailModal, CloseModal
    },
    data() {
        return {
            isPagination: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 50, 100, 150],
                total: 0,
            },
            daterangetime: [], //时间范围
            wtflList: [], //问题类型下拉数据
            handleRowClickdata: {}, //主列表行点击数据
            queryVo: {
                momCategory: "", //问题分类
                momStatus: "", //状态 0 待处理 1 已关闭
                momQuestionTimeStart: "", //提问时间开始
                momQuestionTimeEnd: "", //提问时间结束
            },
            momMaterialTypeName: '', //弹窗新增修改的值
            tableData: [], //主列表数据
            selectData: [], //主列表选中的数据 
            columns: [
                {
                    label: "问题分类",
                    prop: "momCategory",
                    align: "center",
                },
                {
                    label: '状态',
                    slot: 'momStatus',
                    align: "center"
                },
               
                {
                    label: '提交班组',
                    prop: 'momTeamName',
                    align: "center"
                },
                 {
                    label: '提交时间',
                    prop: 'momQuestionTime',
                    align: "center"
                },
                {
                    label: '提交人',
                    prop: 'momCreateEditCreatedBy',
                    align: "center"
                },
                {
                    label: '问题描述',
                    prop: 'momDescription',
                    align: "center"
                },
                {
                    label: '关闭时间',
                    prop: 'momCloseTime',
                    align: "center"
                },
                {
                    label: '关闭人',
                    prop: 'momClosePersonName',
                    align: "center"
                },
                {
                    label: '关闭说明',
                    prop: 'momCloseReason',
                    align: "center"
                },
                {
                    label: '操作',
                    slot: 'action',
                    width: '160',
                    align: "center"
                },
            ],
            tableHeight: '',
            disabled: false, //按钮禁用
            loading: false,
            actionUrl: '',
        };
    },
    computed: {},
    watch: {

    },
    mounted() {
        // 监听浏览器窗口变化，动态计算表格高度，
        window.onresize = () => {
            return (() => {
                this.tableHeight = window.innerHeight - 170 + "px";
            })();
        };
    },
    created() {
        this.actionUrl = "http://" + location.host + "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/"
        this.tableHeight = window.innerHeight - 170 + "px";
        this.loadData();
        this.get_wtflListdata(); //获取问题类型下拉数据
    },
    methods: {
        // 时间范围选择器改变时触发
        daterangetimeChange(val) {
            if (val) {
                this.queryVo.momQuestionTimeStart = util.datachange2(val[0]) + ' ' + '00:00:00'
                this.queryVo.momQuestionTimeEnd = util.datachange2(val[1]) + ' ' + '23:59:59'

            } else {
                this.queryVo.momQuestionTimeStart = ''
                this.queryVo.momQuestionTimeEnd = ''
            }
            this.loadData(1)
        },
        //主列表 1详情  2关闭 
        datalist_change(row, type) {
            this.handleRowClickdata = { ...row }
            if (type == 1) {
                this.$refs.detailModal.open();
                this.getqueryDataById(row)
            } else if (type == 2) {
                this.$refs.closeModal.open();
            }
        },
        //   表头样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }
        },
        // 详情弹窗取消
        handleDetailCancellation() {
            this.handleRowClickdata = {}
        },
        // 关闭弹窗取消
        handleCloseCancellation() {
            // 取消关闭操作，不需要额外处理
        },
        // 关闭成功回调
        handleCloseSuccess() {
            setTimeout(() => {
                this.loadData(1)
            }, 300);
        },
        // 获取主列表数据方法
        loadData(e) {
            if (e==1) { this.isPagination.pageNumber = 1}
            this.handleRowClickdata = {}
            let loadingInstance = this.$Loading.service();
            this.queryVo = util.funtrim(this.queryVo);
            let datas={
                ...this.queryVo,
               currentPage :this.isPagination.pageNumber,
               pageSize :this.isPagination.pageSize
            }
            
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/problemLedgerService/queryData", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        res.data.data.forEach(item => {
                            item.momQuestionTime = item.momQuestionTime ? util.datachange(item.momQuestionTime) : '-'
                            item.momCloseTime = item.momCloseTime ? util.datachange(item.momCloseTime) : '-'
                        })
                        this.tableData = res.data.data || []
                        this.isPagination.total = res.data.total || 0
                    } else {
                        this.isPagination.total = 0
                        this.$message({ type: "error", message: res.data.info });
                    }
                } else {
                    this.tableData = [];
                }
            });
        },
        // 查询问题详情
        getqueryDataById(row) {
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/problemLedgerService/queryDataById", {
                id: row.id
            }).then((res) => {
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        if (res.data.data.attachmentIds) {
                            this.imagesurl = this.actionUrl + res.data.data.attachmentIds[0]
                            this.handleRowClickdata.attachmentIds = res.data.data.attachmentIds.map((item) => {
                                return this.actionUrl + item
                            })
                        } else {
                            this.imagesurl = ''
                            this.handleRowClickdata.attachmentIds = []
                        }
                    } else {
                        this.$message({ type: "error", message: res.data.info });
                    }
                    // this.wtflList = res.data.returnValue ? res.data.returnValue.dgmomglhqyzdsjs : []
                }
            });
        },

        // 获取问题类型下拉数据
        get_wtflListdata() {
            this.$http.put("/api/dgmompt/dgmomgl/v1.0/hqydictionary_frm/extension/retrieve/79b90909-b200-4247-b679-2716f8ee1e70", {}).then((res) => {
                if (res.status == 200) {
                    this.wtflList = res.data.returnValue ? res.data.returnValue.dgmomglhqyzdsjs : []
                } else {
                    this.wtflList = []
                }
            });
        },
        // 新增维护
        inspectclick(e) {
            this.$refs.modal.handchange(true);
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
        // 重置主列表筛选条件
        resetForm() {
            this.queryVo = util.resetForm(this.queryVo)
            this.loadData(1);
        },
        // 获取选中的ids
        handleSelectionChange(e) {
            this.selectData = e;
        },
    },
};
</script>
<style scoped>
.el-table__fixed-right {
    height: 100% !important;
}

.el-tree--highlight-current .el-tree-node.is-current>.el-tree-node__content {
    color: #000;
    background-color: var(--Qcolor);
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
    /* width: 99%; */
    margin: auto;
    padding-top: 10px;
    padding-bottom: 0;
}

.header_view>div>span {
    font-weight: 600;
}

.header_view>div {
    margin-right: 20px;
    margin-bottom: 15px;
}


.el-table--mini {
    font-size: 13px;
}
</style>