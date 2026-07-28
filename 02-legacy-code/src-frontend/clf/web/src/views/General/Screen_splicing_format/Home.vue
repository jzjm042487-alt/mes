<template>
    <div>
        <!-- 搜索栏-->
        <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
                <div class="fx fx-evenlen" style="width: 100%;">
                    <el-form :model="queryVo" label-width="100px" @submit.native.prevent class="fx fx-warp">
                        <div class="flex header_view" style="padding: 0;margin-bottom: 0;">
                            <div>
                                关键字搜索：
                               <el-input style="width: 160px" v-model="queryVo.searchvalue" clearable @keyup.enter.native="loadData(1)" placeholder="请输入关键字查询" size="mini"></el-input>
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
                    <h4>自动焊跑屏形式维护 </h4>
                </div>
                <div class="fx fx-group">
                    <el-button size="small" @click="inspectclick(1)">新增</el-button>
                    <el-button size="small" :disabled="selectData.length==0" @click="inspectclick(2)">删除</el-button>
                </div>
            </div>
            <div class="table-body fx-fill">
                <VTable :isBorder="true"  :handleRow="true" :Singlerow="true" isType="selection"  :columns="columns" ref="multipleTable" :height="tableHeight" :table-data="tableData" @selection-change="handleSelectionChange"
                    :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber">
                    <template slot="action" slot-scope="{row}">
                        <el-button size="mini" @click.stop="datalist_change(row, 1)">编辑</el-button>
                    </template>
                </VTable>
            </div>
        </div>
        <!-- SOP维护 -->
        <modals ref="modal" :modal_title="modal_title"  :button_show="true" save_title="保 存"
            @cancellation="cancellation(1)" top="4vh" modal_width="35%" @save="saveclick">
            <div>
                <el-form  label-width="100px" class="fx fx-warp">
                    <div style="width: 100%;justify-content: space-between;padding-bottom: 10px;" class="fx">
                        <div class=" header_view" style="padding-top: 0;width: 100%;">
                            <div class="flex"> 
                                <div style="width: 100px;"> <span>管子根数：</span><span style="color: red;">*</span></div>
                                <el-input style="width: 350px" min="1"  v-model.number="addform.momrootnumber" clearable  placeholder="管子根数" size="small"></el-input>
                            </div>
                            <div class="flex"> 
                                <div style="width: 100px;"> <span>节距上限：</span><span style="color: red;">*</span></div>
                                <el-input style="width: 350px" v-model="addform.pitchupperlimit" clearable  placeholder="节距上限" size="small"></el-input>
                            </div>
                            <div class="flex"> 
                                <div style="width: 100px;"> <span>节距下限：</span><span style="color: red;">*</span></div>
                                <el-input style="width: 350px" v-model="addform.pitchlowerlimit" clearable  placeholder="节距下限" size="small"></el-input>
                            </div>
                            <div class="flex"> 
                                <div style="width: 100px;"> <span>拼屏形式：</span><span style="color: red;">*</span></div>
                                <el-input style="width: 350px" v-model="addform.momsplicingscreenform" clearable  placeholder="拼屏形式" size="small"></el-input>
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
            // 组列表筛选条件
            queryVo: {
                searchvalue:'',
            },
            // 新增、修改提交参数
            addform:{
                id:'',
                momrootnumber:'', //根数
                pitchupperlimit:'',
                pitchlowerlimit:'',
                // mommaterial:'',  //材质
                // momwallthickness:'', //外径
                // momdiameter:'', //壁厚
                momsplicingscreenform:'', //拼屏形式
            },
            modal_title:'',  //弹窗标题
            tableData: [], //主列表数据
            selectData: [], //主列表选中的数据 
            columns: [
                {
                    label: "管子根数",
                    prop: "momrootnumber",
                    align: "center",
                },
                // {
                //     label: "材质",
                //     prop: "mommaterial",
                //     align: "center",
                // },
                {
                    label: '节距上限',
                    prop: 'pitchupperlimit',
                    align: "center",
                },
                {
                    label: '节距下限',
                    prop: 'pitchlowerlimit',
                    align: "center",
                },
                {
                    label: '拼屏形式',
                    prop: 'momsplicingscreenform',
                    align: "center"
                },
                {
                    label: '创建时间',
                    prop: 'momcreateedit_createdon',
                    align: "center"
                },
                {
                    label: '创建人',
                    slot: 'momcreateedit_createdby',
                    align: "center"
                },
                {
                    label: '操作',
                    slot: 'action',
                    width: '100',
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
        //主列表 1编辑 
        datalist_change(row, type) {
            if (type == 1) {
                 this.modal_title='编辑'
                this.handleRowClickdata = row
                this.addform.id=row.id
                this.addform.pitchupperlimit=row.pitchupperlimit||'',
                this.addform.pitchlowerlimit=row.pitchlowerlimit||'',
                this.addform.momrootnumber=row.momrootnumber
                // this.addform.mommaterial=row.mommaterial
                // this.addform.momwallthickness=row.momwallthickness
                // this.addform.momdiameter=row.momdiameter
                this.addform.momsplicingscreenform=row.momsplicingscreenform
                this.$refs.modal.handchange(true)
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
            this.addform.id=''
            this.addform.momrootnumber=''
            this.addform.mommaterial=''
            this.addform.momwallthickness=''
            this.addform.momdiameter=''
            this.addform.momsplicingscreenform=''
            this.$refs.modal.handchange(false);
        },
        // 弹窗确定
        saveclick(e) {
            if (!this.addform.momrootnumber) {
                this.$message({ type: "error", message: "请输入管子根数" });
                return;
            }
            if (this.addform.momrootnumber<1) {
                this.$message({ type: "error", message: "管子根数不能小于1" });
                return;
            }
         
            if (this.addform.pitchupperlimit=="") {
                this.$message({ type: "error", message: "请输入节距上限" });
                return;
            }
            if (this.addform.pitchlowerlimit == "") {
                this.$message({ type: "error", message: "请输入节距下限" });
                return;
            }
            if (this.addform.momsplicingscreenform=='') {
                this.$message({ type: "error", message: "请输入拼屏形式!" });
                return;
            }
            this.addform = util.funtrim(this.addform);
             let loadingInstance = this.$Loading.service();
            let url=this.modal_title=='编辑'?'updateSplitScreenData':'addSplitScreenData'
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/"+url,this.addform).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if(res.data.status==200){
                        this.$message({ type: "success", message: '保存成功！'});
                        this.cancellation()
                        setTimeout(() => {
                            this.loadData()
                        }, 500);
                    }else{
                        this.$message({ type: "error", message: res.data.info||'保存失败!'+res.data.status});
                    }
                } 
            });
        },

        // 获取主列表数据方法
        loadData(e) {
            if (e == 1) { this.isPagination.pageNumber = 1 }
            this.handleRowClickdata = {}
             let loadingInstance = this.$Loading.service();
            this.queryVo = util.funtrim(this.queryVo);
            let datas = {
                searchvalue: this.queryVo.searchvalue,
                startpage: this.isPagination.pageNumber,
                limitlength: this.isPagination.pageSize,
            };
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/querySplitScreenDataList", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if(res.data.status==200){
                        this.tableData=res.data.data||[]
                        this.isPagination.total=res.data.count
                    }else{
                        this.$message({ type: "error", message: res.data.info });
                        this.tableData=res.data.data
                        this.isPagination.total=res.data.count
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
                this.modal_title='新增'
                this.$refs.modal.handchange(true);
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