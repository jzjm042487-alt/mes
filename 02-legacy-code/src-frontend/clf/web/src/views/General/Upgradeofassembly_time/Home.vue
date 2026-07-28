<template>
    <div>
        <!-- 搜索栏-->
        <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
                <div  class="fx fx-evenlen" style="width: 100%;">
                    <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                        <div class="flex header_view" style="padding-top: 0;">
                            <div>
                                工号
                                <el-input style="width: 160px" v-model="queryVo.jobNumber" clearable
                                    @keyup.enter.native="loadData(1)" placeholder="工号" size="mini"></el-input>
                            </div>
                            <div>
                                部件图号
                                <el-input style="width: 160px" v-model="queryVo.partsDrawingNumber" clearable
                                    @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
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
                    <h4>装配工时升版</h4>
                </div>
                <div class="fx fx-group">
                    <!-- <el-button size="small" @click="inspectclick">新增</el-button> -->
                </div>
            </div>
            <div class="table-body fx-fill">
                <VTable :isBorder="true" :columns="columns" ref="multipleTable" :height="tableHeight" :table-data="tableData"
                    @selection-change="handleSelectionChange" :isPagination="isPagination"
                    @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber">
                    <template slot="componentId" slot-scope="{row}">
                        <el-select style="width: 96%" v-model="row.componentId" clearable size="mini" placeholder="工艺最新版本" >
                            <el-option v-for="(item,index) in row.versionDetailsList" :key="index" :label="item.version" :value="item.componentId"></el-option>
                        </el-select> 
                    </template>
                    <template slot="action" slot-scope="{row}">
                        <el-button size="small" :disabled="!row.componentId" @click="datalist_change(row, 1)">升版</el-button>
                        <!-- <el-button size="small" style="background-color: #f78989;border: 1px solid #f78989"
                            @click="datalist_change(row, 2)">撤回</el-button> -->
                    </template>
                </VTable>
            </div>
        </div>
        <!-- 升版 -->
        <modals ref="modal" modal_title="升版" :disabled="disabled" :button_show="true" save_title="保存"
            @cancellation="cancellation(1)" top="4vh" modal_width="95%" @save="saveclick">
            <div>
                <el-form :model="popupdata" label-width="100px" class="fx fx-warp">
                    <div class="flex header_view" style="padding-top: 0;">
                        <div>
                            工序编码
                            <el-input style="width: 140px" v-model="popupdata.processNo" clearable
                                @keyup.enter.native="loadData(1)" placeholder="工序编码" size="mini"></el-input>
                        </div>
                        <div>
                            工序名称
                            <el-input style="width: 140px" v-model="popupdata.processName" clearable
                                @keyup.enter.native="loadData(1)" placeholder="工序名称" size="mini"></el-input>
                        </div>
                        <div>
                            零件图号
                            <el-input style="width: 140px" v-model="popupdata.componentDrawingNumber" clearable
                                @keyup.enter.native="loadData(1)" placeholder="零件图号" size="mini"></el-input>
                        </div>
                        <div>
                            升版类型
                            <el-select style="width: 180px" v-model="popupdata.status" clearable  size="mini" placeholder="升版类型">
                                <el-option label="忽略" value="0"></el-option>
                                <el-option label="待更新工时" value="1"></el-option>
                                <el-option label="待新增派工单" value="2"></el-option>
                            </el-select>
                        </div>
                    </div>
                </el-form>
                <el-table :data="UpgradeversionList" :header-cell-style="tableHeaderColor" :cell-style="cellStyle"
                    :border="true" :height="tableHeight2" @row-click="handleRowClicksb"
                    @selection-change="(e) => handleSelectionChangesb(e)" ref="Upgradeversionref">
                    <!-- <el-table-column align="center" type="selection" width="45"></el-table-column> -->
                    <el-table-column align="center" type="index" width="55" label="序号"></el-table-column>
                    <el-table-column align="center" label="零件图号" width="110" prop="componentDrawingNumber" resizable></el-table-column>
                    <el-table-column align="center" label="零件编码" width="130" prop="componentDrawingCode" resizable>
                        <template slot-scope="{row}">
                            {{ row.componentDrawingCode||'-' }}
                        </template>
                    </el-table-column>
                    <el-table-column align="center" label="零件名称" show-overflow-tooltip width="180"  prop="componentDrawingName" resizable></el-table-column>
                    <el-table-column align="center" label="所属版本" width="100" prop="curVersion" resizable></el-table-column>
                    <el-table-column align="center" label="文件号" show-overflow-tooltip width="110" prop="craftFileNumbers" resizable></el-table-column>
                    <el-table-column align="center" label="工序编码" width="100"  prop="processNo" resizable></el-table-column>
                    <el-table-column align="center" label="工序序号" width="100" prop="processSerialNumber" resizable></el-table-column>
                    <el-table-column align="center" label="工序名称" show-overflow-tooltip width="110" prop="processName" resizable></el-table-column>
                    <el-table-column align="center" label="工序内容" show-overflow-tooltip width="150" prop="processContent" resizable></el-table-column>
                    <el-table-column align="center" label="准结工时" width="100" prop="quasiManHour" resizable></el-table-column>
                    <el-table-column align="center" label="定额工时" width="100" prop="baseTotalManHour" resizable></el-table-column>
                    <el-table-column align="center" label="升版定额工时" width="140" prop="upGradedBaseTotalManHour" resizable>
                        <template slot-scope="{row}">
                            <el-input style="width: 98%" type="number" maxlength="5" v-model="row.upGradedBaseTotalManHour" clearable placeholder="升版定额工时" size="mini"></el-input>
                        </template>
                    </el-table-column>
                    <el-table-column align="center" label="升版版本" width="100" prop="upGradedVersion" resizable>
                        <template slot-scope="{row}">
                            {{ row.upGradedVersion||'-' }}
                        </template>
                    </el-table-column>
                    <el-table-column align="center" label="升版文件号" show-overflow-tooltip width="120" prop="upGradedCraftFileNumbers" resizable>
                        <template slot-scope="{row}">
                            {{ row.upGradedCraftFileNumbers||'-' }}
                        </template>
                    </el-table-column>
                  
                    <el-table-column width="120" align="center" label="升版类型" prop="status">
                        <template slot-scope="{row}">
                            <span v-if="row.status == '0'">忽略</span>
                            <span v-if="row.status == '1'">待更新工时</span>
                            <span v-if="row.status == '2'">待新增派工单</span>
                        </template>
                    </el-table-column>
                </el-table>
            </div>
        </modals>
    </div>
</template>

<script>
import axios from "axios";
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
    name: "HomeView",
    components: {
        modals, VTable
    },
    data() {
        return {
            handleRowClickdata: {}, //主列表行点击数据
            // 组列表筛选条件
            queryVo: {
                jobNumber: '',  //工号
                partsDrawingNumber: ''  //部件图号
            },
            Upgradeversion_Data: [], //升版弹窗的列表
            Upgradeversion_Dataids:[],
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
                    label: '计划时间',
                    prop: 'projectPlanDate',
                    align: "center"
                },
                {
                    label: '数据来源',
                    prop: 'sourceData',
                    align: "center"
                },
                {
                    label: '初始版本',
                    prop: 'originalVersion',
                    align: "center"
                },
                {
                    label: '当前版本',
                    prop: 'curVersion',
                    align: "center"
                },
                  {
                    label: '工艺最新版本',
                    prop: 'componentId',
                    slot:'componentId',
                    align: "center"
                },
                {
                    label: '操作',
                    slot: 'action',
                    width: '80',
                    align: "center"
                },
            ],
            popupdata:{
                processNo:'',
                processName:'',
                componentDrawingNumber:'',
                status:''
            },
            disabled: false, //按钮禁用
            loading: false,
            tableHeight:'',
            tableHeight2:'',
            // 主列表分页参数
            isPagination: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 30, 50, 100],
                total: 0,
            },
        };
    },
    computed: {
        UpgradeversionList() {
        return this.Upgradeversion_Data.filter(item => {
            let processNo = item.processNo?item.processNo.toLowerCase().includes(this.popupdata.processNo.toLowerCase()):'';
            let processName = item.processName?item.processName.toLowerCase().includes(this.popupdata.processName.toLowerCase()):'';
            let componentDrawingNumber = item.componentDrawingNumber?item.componentDrawingNumber.toLowerCase().includes(this.popupdata.componentDrawingNumber.toLowerCase()):'';
            let status=item.status.includes(this.popupdata.status)
            return processNo && processName && componentDrawingNumber && status;
        });
        }
    },
    watch: {

    },
    mounted() { 
         // 监听浏览器窗口变化，动态计算表格高度，
    window.onresize = () => {
      return (() => {
        this.tableHeight = window.innerHeight - 175 + "px";
        this.tableHeight2 = window.innerHeight - 260 + "px";
      })();
    };
    },
    created() {
        this.tableHeight = window.innerHeight - 175 + "px";
        this.tableHeight2 = window.innerHeight - 260 + "px";
        this.loadData(1);
    },
    methods: {
        // 数据列表变色 1更新 2新增
        cellStyle({ row, column, rowIndex, columnIndex }) {
            if (row.status == '1') {
                return 'background-color:#8BF576;'
            }
            if (row.status == '2') {
                return 'background-color:#FF804A;'
            }
        },
        //主列表 1升版  2撤回
        datalist_change(row, type) {
            if (type == 1) {
                if (!row.componentId) {
                    this.$message({ type: "error", message: "请选择工艺最新版本!" });
                    return;
                }
                this.$refs.modal.handchange(true);
                this.handleRowClickdata = row
               setTimeout(() => {
                let loadingInstance = this.$Loading.service();
                    this.$http.post("/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/query/upGradedDispatchOrder101", {
                        "orderId": row.orderId,
                        "componentId": row.componentId||'',
                        "curVersion": row.curVersion
                    }).then((res) => {
                        this.$nextTick(() => { loadingInstance.close(); });
                        if (res.status == 200) {
                            if(res.data&&res.data.length){
                                res.data.sort((a,b)=>{
                                    return b.status-a.status
                                })
                            }
                           this.Upgradeversion_Data=res.data
                        }else{
                            this.Upgradeversion_Data=[]
                        }
                    });
               }, 100);
            } else if (type == 2) {
                this.$confirm('确定要撤回吗?', '温馨提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                     let loadingInstance = this.$Loading.service();
                    this.$http.post("/api/dgmompt/dgmomgl/v1.0/sopfilepage_frm/batchdeleteandsave", {
                        ids: [row.id]
                    }).then((res) => {
                        this.$nextTick(() => { loadingInstance.close(); });
                        if (res.status != 500) {
                            this.$message({ type: "success", message: '撤回成功！' });
                            setTimeout(() => {
                                this.loadData(1)
                            }, 300);
                        }
                    });
                }).catch(() => { });
            }
        },
        //   表头样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }
        },
        // 查看弹窗弹窗取消
        cancellation(e) {
            this.popupdata.processNo=''
            this.popupdata.processName=''
            this.popupdata.componentDrawingNumber=''
            this.popupdata.status=''
          this.$refs.modal.handchange(false);
          this.Upgradeversion_Data=[]
        },
        // 弹窗确定
        saveclick(e) {
            if (this.Upgradeversion_Data.length==0) {
                this.$message({ type: "error", message: "暂无可保存的数据!" });
                return;
            }
             let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/submit/upGradedDispatchOrder101", this.Upgradeversion_Data).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status != 500) {
                    this.$message({ type: "success", message: '保存成功！' });
                    this.cancellation()
                    setTimeout(() => {
                        this.loadData()
                    }, 300);
                }
            });
        },

        // 获取主列表数据方法
        loadData(e) {
            if (e == 1) { this.isPagination.pageNumber = 1 }
            this.handleRowClickdata = {}
             let loadingInstance = this.$Loading.service();
            this.queryVo = util.funtrim(this.queryVo);
            let datas = this.queryVo
            datas.pagination={
                    pageIndex: this.isPagination.pageNumber,
                    pageSize: this.isPagination.pageSize
                }
           
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/query/upGradedPartsOrder101", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if(res.data.upGradedOrderList&&res.data.upGradedOrderList.length>0){
                        res.data.upGradedOrderList.forEach(item => {
                            if(item.versionDetailsList.length>0){
                                item.componentId=item.versionDetailsList[0].componentId
                            }
                        });
                    }
                    this.tableData = res.data.upGradedOrderList
                    this.isPagination.total = res.data.pagination.totalCount
                } else {
                    this.isPagination.total = 0
                    this.tableData = [];
                }
            });
        },

        // 重置主列表筛选条件
        resetForm() {
            this.queryVo.jobNumber = "",
            this.queryVo.partsDrawingNumber = ''
            this.loadData(1);
        },
         // 升版列表选中事件
         handleRowClicksb(row) {
            this.$refs.Upgradeversionref.toggleRowSelection(row);
        },
        // 升版列表选中的数据
        handleSelectionChangesb(e) {
            this.Upgradeversion_Dataids = e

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
<style scoped >
::v-deep .el-dialog__body {
  padding: 15px !important;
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

.el-table__empty-text {
    line-height: 200px;
}
</style>