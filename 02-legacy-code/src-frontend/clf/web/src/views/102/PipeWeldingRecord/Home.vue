<template>
    <div>
        <!-- 搜索栏-->
        <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
                <div class="fx fx-evenlen" style="width: 100%;">
                    <el-form :model="queryVo" label-width="100px" @submit.native.prevent class="fx fx-warp">
                        <div class="flex header_view" style="padding: 0;margin-bottom: 0;">
                            <div>
                                工号：
                               <el-input style="width: 160px" v-model="queryVo.jobNumber" clearable @keyup.enter.native="loadData(1)" placeholder="工号" size="mini"></el-input>
                            </div>
                             <div>
                                部件图号：
                               <el-input style="width: 160px" v-model="queryVo.partsDrawingNumber" clearable @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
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
                    <h4>102管子焊接记录 </h4>
                </div>
                <div class="fx fx-group">
                    <el-button size="small" @click="inspectclick(1)">新增</el-button>
                    <!-- <el-button size="small" :disabled="selectData.length==0" @click="inspectclick(2)">删除</el-button> -->
                </div>
            </div>
            <div class="table-body fx-fill">
                <VTable :isBorder="true"  :handleRow="false" :Singlerow="false" isType=""  :columns="columns" ref="multipleTable" :height="tableHeight" :table-data="tableData" @selection-change="handleSelectionChange"
                    :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber">
                    <template slot="action" slot-scope="{row}">
                        <el-button size="mini" icon="el-icon-edit" @click.stop="datalist_change(row, 1)"></el-button>
                         <el-button size="mini" icon="el-icon-delete" type="danger" @click.stop="datalist_change(row, 2)"></el-button>
                         <el-button size="mini" icon="el-icon-view" @click.stop="datalist_change(row, 3)"></el-button>
                    </template>
                </VTable>
            </div>
        </div>
        <!-- 新增、编辑弹窗 -->
        <Edit ref="edit" @saveclick="loadData"></Edit>
    </div>
</template>
<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import Edit from "./Edit.vue";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
    name: "PipeWeldingRecord",
    components: {
        Edit,
        modals, VTable
    },
    data() {
        return {
            handleRowClickdata: {}, //主列表行点击数据
            // 组列表筛选条件
            queryVo: {
                jobNumber:'',
                partsDrawingNumber:'',
                manufactureBranch:'102',
            },
            tableData: [], //主列表数据
            selectData: [], //主列表选中的数据 
            columns: [
                
                {
                    label: '工号',
                    prop: 'jobNumber',
                    align: "center",
                },
                {
                    label: '部件图号',
                    prop: 'partsDrawingNumber',
                    align: "center"
                },
                {
                    label: '提交时间',
                    prop: 'submitTime',
                    align: "center"
                },
                {
                    label: '提交人',
                    prop: 'submitter',
                    align: "center"
                },
                {
                    label: '操作',
                    slot: 'action',
                    width: '200',
                    align: "center"
                },
            ],
            tableHeight:'',
            loading: false,
            // 主列表分页参数
            isPagination: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 30, 50, 100],
                total: 0,
            },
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
        this.tableHeight = window.innerHeight - 170 + "px";
        this.loadData(1)
    },
    methods: {
        //主列表 1编辑  2删除  3查看
        datalist_change(row, type) {
            if (type == 1||type == 3) {
                this.handleRowClickdata = {...row}
                this.handleRowClickdata.update=type == 1?false:true //查看的时候禁用按钮以及输入框下拉框
                this.$refs.edit.init(this.handleRowClickdata)
            }else if (type == 2) { 
                let loadingInstance = this.$Loading.service();
                this.$confirm('删除后不可恢复，确定要删除吗?', '温馨提示', { 
                    confirmButtonText: '确定', 
                    cancelButtonText: '取消', 
                    type: 'warning'
                }).then(() => {
                    this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/deleteWeldReport", {
                        id: row.id
                    }).then((res) => {
                        this.$nextTick(() => { loadingInstance.close(); });
                        if (res.status == 200) {
                            if (res.data.status == 200) {
                                this.$message({ type: "success", message: "删除成功" });
                                this.loadData(1)
                            } else {
                                this.$message({ type: "error", message: res.data.info });
                            }
                        } else {
                            this.$message({ type: "error", message: res.data.info });
                        }
                    })
                }).catch(() => {
                       
                    });
                
            }
        },
        //   表头样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }
        },
        // 获取主列表数据方法
        loadData(e) {
            if (e == 1) { this.isPagination.pageNumber = 1 }
             let loadingInstance = this.$Loading.service();
            this.queryVo = util.funtrim(this.queryVo);
            let datas = {
                ...this.queryVo,
                currentPage: this.isPagination.pageNumber,
                pageSize: this.isPagination.pageSize,
            };
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldReportMainList", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if(res.data.status==200){
                        this.tableData=res.data.data||[]
                        this.isPagination.total=res.data.total
                    }else{
                        this.$message({ type: "error", message: res.data.info });
                        this.tableData=[]
                        this.isPagination.total=0
                    }
                } else {
                    this.isPagination.total=0
                    this.tableData = [];
                }
            });
        },
      
        // 1新增 2删除
        inspectclick(e) {
            if(e==1){
                this.$refs.edit.init('')
            }else{
                this.$confirm('删除后不可恢复，确定要删除吗?', '温馨提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let ids=[]
                    this.selectData.forEach(item=>{
                        ids.push(item.id)
                    })
                     let loadingInstance = this.$Loading.service();
                    this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/deleteSplitScreenData", {
                        ids:ids.join(',')
                    }).then((res) => {
                        this.$nextTick(() => { loadingInstance.close(); });
                        if (res.status == 200) {
                            if(res.data.status==200){
                                 this.$message({ type: "success", message: '删除成功！'});
                                setTimeout(() => {
                                    this.loadData(1)
                                }, 300);
                            }else{
                                this.$message({ type: "error", message: res.data.info});
                            }
                        } 
                    });
                }).catch(() => { });
            }
        },
        // 重置主列表筛选条件
        resetForm() {
             this.queryVo.searchvalue=''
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
        // 获取选中的ids
        handleSelectionChange(e) {
            this.selectData = e;
        },
    },
};
</script>
<style scoped>
:deep(.el-radio) {
    margin-right: 10px!important;
}
:deep(.el-dialog__body) {
    padding: 10px 15px!important;
}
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
    width: auto;
    margin: auto;
    padding-top: 10px;
    padding-bottom: 0;
}
.header_view>div>span{
    font-weight: 600;
}
.header_view>div {
    margin-right: 20px;
    margin-bottom: 15px;
}
.header_view>div>div{
   text-align: right;
}

.el-table--mini {
    font-size: 13px;
}

.el-table__empty-text {
    line-height: 200px;
}
</style>