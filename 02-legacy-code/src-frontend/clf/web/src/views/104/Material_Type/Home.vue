<template>
    <div>
        <!-- 搜索栏-->
        <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
            <div class="fx fx-evenlen" style="width: 100%;">
                <el-form :model="queryVo" @submit.native.prevent label-width="100px" class="fx fx-warp">
                    <div class="flex " style="padding-top: 0;">
                        <div style="padding-right: 15px;">
                            零件类型
                          <el-input style="width: 160px" @keyup.enter.native="loadData()" v-model="queryVo.momMaterialTypeName" clearable
                                placeholder="零件类型" size="mini"></el-input>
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
                    <h4>104物料类型维护</h4>
                </div>
                <div class="fx fx-group">
                    <el-button size="small" @click="inspectclick">新增</el-button>
                </div>
            </div>
            <div class="table-body fx-fill">
                <VTable :isBorder="true" :columns="columns" ref="multipleTable" :height="tableHeight" :table-data="tableData"
                    @selection-change="handleSelectionChange">
                    <template slot="action" slot-scope="{row}">
                        <el-button size="small" @click="datalist_change(row, 1)">编辑</el-button>
                        <el-button size="small" style="background-color: #f78989;border: 1px solid #f78989"
                            @click="datalist_change(row, 2)">删除</el-button>
                    </template>
                </VTable>
            </div>
        </div>
        <!-- 维护 -->
        <modals ref="modal" modal_title="类型维护" :disabled="disabled" :button_show="true" save_title="保 存"
            @cancellation="cancellation" top="20vh" modal_width="35%" @save="saveclick">
            <div>
                <el-form label-width="100px" class="fx fx-warp" @submit.native.prevent>
                    <div style="width: 100%;justify-content: space-between;padding-bottom: 10px;" class="fx">
                        <div class="header_view" style="padding-top: 0;width: 100%;">
                            <div class="flex" style="align-items: center;width: 100%;"> 
                                <span>零件类型：</span> <span
                                    style="color: red;">*</span>
                                <el-input style="width: 80%;" v-model="momMaterialTypeName" clearable placeholder="零件类型"
                                    size="small"></el-input>
                            </div>
                        </div>
                    </div>
                </el-form>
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
    components: {
        modals, VTable
    },
    data() {
        return {
            handleRowClickdata: {}, //主列表行点击数据
            queryVo: {
                momMaterialTypeName: "", //零件类型
            },
            momMaterialTypeName:'', //弹窗新增修改的值
            tableData: [], //主列表数据
            selectData: [], //主列表选中的数据 
            columns: [
                {
                    label: "零件类型",
                    prop: "momMaterialTypeName",
                    align: "center",
                },
                {
                    label: '创建人',
                    prop: 'momcreateedit_createdby',
                    align: "center"
                },
                {
                    label: '创建时间',
                    prop: 'createdon',
                    align: "center"
                },
                 {
                    label: '更新人',
                    prop: 'momcreateedit_lastchangedby',
                    align: "center"
                },
                {
                    label: '更新时间',
                    prop: 'lastchangedon',
                    align: "center"
                },

                {
                    label: '操作',
                    slot: 'action',
                    width: '180',
                    align: "center"
                },
            ],
            tableHeight:'',
            disabled: false, //按钮禁用
            loading: false,
          
        };
    },
    computed: {},
    watch: {

    },
    mounted() { 
        // 监听浏览器窗口变化，动态计算表格高度，
        window.onresize = () => {
        return (() => {
            this.tableHeight = window.innerHeight - 150 + "px";
        })();
        };
    },
    created() {
        this.tableHeight = window.innerHeight - 150 + "px";
        this.loadData();
    },
    methods: {
        //主列表 1编辑  2删除 
        datalist_change(row, type) {
            if (type == 1) {
                this.handleRowClickdata = row
                this.$refs.modal.handchange(true)
                this.momMaterialTypeName = row.momMaterialTypeName
            } else if (type == 2) {
                this.$confirm('删除后不可恢复，确定要删除吗?', '温馨提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let loadingInstance = this.$Loading.service();
                    this.$http.post("/api/dgmompt/dgmomgl/v1.0/materialType/deleteMaterialType", {
                        ids: row.id
                    }).then((res) => {
                        this.$nextTick(() => { loadingInstance.close(); });
                        if (res.status == 200) {
                            if(res.data.status==200){
                                this.$message({ type: "success", message: '删除成功！' });
                                setTimeout(() => {
                                    this.loadData()
                                }, 300);
                            }else{
                                this.$message({ type: "error", message: res.data.info });
                            }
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
            this.$refs.modal.handchange(false);
            this.handleRowClickdata={}
            this.momMaterialTypeName = ''
        },
        // 弹窗确定
        saveclick(e) {
            if (this.momMaterialTypeName == "") {
                this.$message({ type: "error", message: "请输入零件类型!" });
                return;
            }
            this.momMaterialTypeName = util.trim(this.momMaterialTypeName);
            let datas = {
                id: this.handleRowClickdata.id||"",
                momMaterialTypeName: this.momMaterialTypeName
            }
            let url=this.handleRowClickdata.id?'updateMaterialType':'addMaterialType'
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/materialType/"+url, datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                   if(res.data.status==200){
                    this.$message({ type: "success", message: '提交成功！' });
                        this.cancellation()
                        setTimeout(() => {
                            this.loadData()
                        }, 300);
                    }else{
                        this.$message({ type: "error", message: res.data.info||"提交失败!"+res.data.status });
                    }
                }
            });
        },

        // 获取主列表数据方法
        loadData(e) {
            this.handleRowClickdata = {}
            let loadingInstance = this.$Loading.service();
            this.queryVo = util.funtrim(this.queryVo);
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/materialType/queryDataList", this.queryVo).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if(res.data.status==200){
                        this.tableData = res.data.data
                    }else{
                        this.$message({ type: "error", message: res.data.info });
                    }
                } else {
                    this.tableData = [];
                }
            });
        },
        // 新增维护
        inspectclick(e) {
            this.$refs.modal.handchange(true);
        },
        // 重置主列表筛选条件
        resetForm() {
           this.queryVo=util.resetForm(this.queryVo)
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