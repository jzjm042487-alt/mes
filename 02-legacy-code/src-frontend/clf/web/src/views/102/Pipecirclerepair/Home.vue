<template>
    <div>
        <!-- 搜索栏-->
        <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
            <div class="fx fx-evenlen" style="width: 100%;">
                <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                    <div class="flex header_view" style="padding-top: 0;">
                        <div>
                            工号
                            <el-input style="width: 140px" v-model="queryVo.momJobNumber" clearable
                                @keyup.enter.native="loadData(1)" placeholder="工号" size="mini"></el-input>
                        </div>
                        <div>
                            部件图号
                            <el-input style="width: 140px" v-model="queryVo.momPartDrawingNo" clearable
                                @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
                        </div>
                        <div>
                            零件图号
                            <el-input style="width: 140px" v-model="queryVo.momComponentDrawingNo" clearable
                                @keyup.enter.native="loadData(1)" placeholder="零件图号" size="mini"></el-input>
                        </div>
                        <div>
                            管圈条码
                            <el-input style="width: 140px" v-model="queryVo.momHeaderCode" clearable
                                @keyup.enter.native="loadData(1)" placeholder="管圈条码" size="mini"></el-input>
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
            <div>
                <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
                    <div class="fx" style="align-items: baseline">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>管圈返修</h4>
                    </div>
                    <div class="fx fx-group">
                        <!-- <el-button size="small" @click="inspectclick">新增</el-button> -->
                    </div>
                </div>
                <!-- 表格主体  -->
                <div class="table-body fx-fill">
                    <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="checkbox" :columns="columns"
                        ref="multipleTable" height="35vh" :table-data="tableData"
                        @checkbox-change="handleRowClick" @handleRowClick="handleRowClick"
                        @selection-change="handleSelectionChange" :isPagination="isPagination"
                        @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber">
                    </VTable>
                </div>
            </div>
            <!-- 明细 -->
            <div style="padding-bottom: 20px; width: 98%; margin: auto">
                <div class="table-header fx-b-c" style="padding: 0px">
                    <div class="fx" style="align-items: center;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>明细</h4>
                        <div style="padding-left: 20px">
                            <el-tabs v-model="activeName" @tab-click="handleClick">
                                <el-tab-pane label="返修执行" name="0"></el-tab-pane>
                                <el-tab-pane label="返修记录" name="1"></el-tab-pane>
                            </el-tabs>
                        </div>
                    </div>
                    <div class="fx fx-group">
                        <el-button size="small" :disabled="material_detail.length == 0 || activeName != '0'"
                            @click="view_change()">提交</el-button>
                    </div>
                </div>
                <div v-if="activeName == 0" v-loading="loading" element-loading-text="加载中...">
                    <el-table :data="material_detail" :border="true" height="38vh" ref="ELTABLE1"
                        :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
                        <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                        <el-table-column align="center" label="焊缝位置" prop="weldLocation" resizable></el-table-column>
                        <el-table-column align="center" label="焊缝类型" prop="weldTypeName" resizable></el-table-column>
                        <el-table-column align="center" label="材质组合" prop="materialGroup" resizable></el-table-column>
                        <el-table-column align="center" label="照片编号" prop="photoNumber" resizable></el-table-column>
                        <el-table-column align="center" label="是否返修" prop="momlsRepair" resizable>
                            <template slot-scope="{row}">
                                <el-select size="small" v-model="row.momlsRepair" placeholder="请选择">
                                    <el-option label="否" value="0"></el-option>
                                    <el-option label="是" value="1"></el-option>
                                </el-select>
                            </template>
                        </el-table-column>
                    </el-table>
                </div>
                <div v-if="activeName == 1" v-loading="loading" element-loading-text="加载中...">
                    <el-table :data="material_detail2" :border="true" height="38vh" ref="ELTABLE2"
                        :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
                        <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                        <el-table-column align="center" label="焊缝位置" prop="weldLocation" resizable></el-table-column>
                        <el-table-column align="center" label="焊缝类型" prop="weldTypeName" resizable></el-table-column>
                        <el-table-column align="center" label="材质组合" prop="materialGroup" resizable></el-table-column>
                        <el-table-column align="center" label="照片编号" prop="photoNumber" resizable></el-table-column>
                        <el-table-column align="center" label="是否返修" prop="momlsRepair" resizable>
                            <template slot-scope="{row}">
                                <span>{{ row.momlsRepair == '0' ? '否' : '是' }}</span>
                            </template>
                        </el-table-column>
                        <el-table-column align="center" label="返修时间" prop="momRepairTime" resizable></el-table-column>
                        <el-table-column align="center" label="返修人" prop="momRepairUser" resizable></el-table-column>
                    </el-table>
                </div>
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
    components: {
        modals, VTable
    },
    data() {
        return {
            activeName: '0',
            handleRowClickdata: {}, //主列表行点击数据
            datevalue: "", //选择日期的值
            // 新增前获取的基础数据
            detaildata: {
                momoutcode: '', //单据编号
                name_CHS: '',  //申请人员
                momdocumenttime: '',   //单据时间
                momteamname: '',   //所属班组
                mompartsdrawingname: '',// 部件名称
                mompartsdrawingnumber: '', //部件图号
                momjobnumber: '',   //工号
                momjobnumberid: '',  //工号ID
                momwarehouseid: '', //仓库id
                userId: '',  //人员ID
                teamId: '',  //班组ID
            },
            // 组列表筛选条件
            queryVo: {
                momJobNumber: '',
                momPartDrawingNo: '',
                momComponentDrawingNo: '',
                momHeaderCode: ''
            },
            Processroute: {
                ssbjdh: '',  //部件图号
                drawing: "", //零件图号
                momcomponentname: '', //零件名称
                seqno: "", //层级码,
                momversionnumber: '',//版本
                momfilenumbers: '',  //工艺文件
            },

            tableData: [], //主列表数据
            material_detail: [],  //子表明细数据
            material_detail2: [],
            selectData: [], //主列表选中的数据 
            columns: [
                {
                    label: "项目名称",
                    prop: "momProjectName",
                    align: "center",
                },
                {
                    label: '工号',
                    prop: 'momJobNumber',
                    align: "center",
                },
                {
                    label: '部件名称',
                    prop: 'momPartName',
                    align: "center",
                },
                {
                    label: '部件图号',
                    prop: 'momPartDrawingNo',
                    align: "center"
                },
                {
                    label: '零件名称',
                    prop: 'momComponentName',
                    align: "center"
                },
                {
                    label: '管圈头码',
                    prop: 'momHeaderCode',
                    align: "center"
                },
                {
                    label: '管圈尾码',
                    prop: 'momTailCode',
                    align: "center"
                },
            ],
            sessionId: '',  //当前用户
            disabled: false, //按钮禁用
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
    mounted() { },
    created() {
        this.loadData(); //获取主页面数据
        this.getuser()
    },
    methods: {
        // 获取当前用户ID
        getuser() {
            this.$http.get("/api/runtime/sys/v1.0/websession", {}).then((res) => {
                if (res.status == 200) {
                    this.sessionId = res.data.sessionId || ''
                }
            });
        },
        // tab点击切换
        handleClick(e) {
            this.material_detail = []
            this.material_detail2 = []
            this.getDetailData()
        },
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }
        },
        // 提交接口
        view_change() {
            if (this.material_detail.length == 0) {
                this.$message({ type: 'error', message: '暂无可提交的数据!' }); return
            }
            let dgmomgllxfxrwmxbs = []
            this.material_detail.forEach((item) => {
                dgmomgllxfxrwmxbs.push({
                    'ChangeType': 'Modify',
                    ChangeInfo: {
                        'DataId': item.id,
                        'momlsRepair': item.momlsRepair,
                        'momRepairUser': this.sessionId,
                        'momRepairTime': util.datachange()
                    }
                })
            });
            let datas = {
                dataChange: [{
                    ChangeType: 'Modify',
                    ChangeInfo: {
                        'DataId': this.handleRowClickdata.id,
                        dgmomgllxfxrwmxbs: dgmomgllxfxrwmxbs
                    }
                }]
            }
            let loadingInstance = this.$Loading.service();
            this.$http.put("api/dgmompt/dgmomgl/v1.0/dgmomgllxfxrw_frm", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    this.$message({ type: 'success', message: '提交成功!' });
                    setTimeout(() => {
                        this.getDetailData()
                    }, 500);
                }
            });
        },
        // 获取明细数据
        getDetailData() {
            if (!this.handleRowClickdata.id) { return }
            this.loading = true;
            this.$http.put("/api/dgmompt/dgmomgl/v1.0/dgmomgllxfxrw_frm/extension/retrieve/" + this.handleRowClickdata.id, {}).then((res) => {
                this.loading = false;
                if (res.status == 200) {
                    let [arr1, arr2] = [[], []]
                    res.data.returnValue.dgmomgllxfxrwmxbs.forEach((item) => {
                        if (!item.momRepairTime && !item.momRepairUser) {
                            arr1.push(item)
                        } else {
                            arr2.push(item)
                        }
                    });
                    this.material_detail = arr1;
                    this.material_detail2 = arr2;
                } else {
                    this.material_detail = [];
                    this.material_detail2 = []
                }
            });
        },

        // 获取主列表数据方法
        loadData(e) {
            if (e == 1) {
                this.isPagination.pageNumber = 1
            }
            this.queryVo = util.funtrim(this.queryVo);
            let data = {
                datalist: [],
                IsUsePagination: true,
                pageNumber: this.isPagination.pageNumber,
                pageSize: this.isPagination.pageSize,
            };
            for (var i in this.queryVo) {
                if (Array.isArray(this.queryVo[i])) {
                    if (this.queryVo[i].length > 0) {
                        data.datalist.push({
                            name: i,
                            value: Array.isArray(this.queryVo[i])
                                ? this.queryVo[i].join(",")
                                : this.queryVo[i],
                            Compare: 6,
                        });
                    }
                } else {
                    if (this.queryVo[i]) {
                        data.datalist.push({
                            name: i,
                            value: this.queryVo[i],
                            Compare: 6,
                        });
                    }
                }
            }
            this.handleRowClickdata = {}
            this.material_detail = []
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomgllxfxrw_frm/extension/filter", this.$axiosdata(data)).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    this.tableData = res.data.returnValue.result
                    this.isPagination.total = res.data.returnValue.pagination.totalCount
                } else {
                    this.tableData = [];
                    this.isPagination.total = 0
                }
            });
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
        // 主列表行点击事件
        handleRowClick(row) {
            if (!row.isChecked) {
                this.tableData.map((item) => {
                    if (item.id != row.id) {
                        this.$set(item, "isChecked", false);
                    } else {
                        this.$set(item, "isChecked", true);
                    }
                });
            }
            this.activeName = '0'
            this.handleRowClickdata = row;
            this.getDetailData()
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