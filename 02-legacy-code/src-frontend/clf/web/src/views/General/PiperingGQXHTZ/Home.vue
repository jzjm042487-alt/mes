<template>
    <div>
        <!-- 搜索栏-->
        <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
            <div class="fx fx-evenlen" style="width: 100%;">
                <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                    <div class="flex header_view" style="padding-top: 0;">
                        <div>
                            工号：
                            <el-select size="mini" v-model="queryVo.jobNumber" filterable remote reserve-keyword
                                placeholder="输入工号" :loading="loading" @change="JobNumber_change"
                                :remote-method="JobNumber_search">
                                <el-option v-for="item in queryJobNumberList" :key="item.jobnumber"
                                    :label="item.jobnumber" :value="item.jobnumber">
                                </el-option>
                            </el-select>
                        </div>
                        <div>
                            部件图号：
                            <el-select size="mini" v-model="queryVo.partsDrawingNumber" filterable @change="loadData(1)"
                                placeholder="请选择">
                                <el-option v-for="item in partsDrawingNumberList" :key="item.ssbjid"
                                    :label="item.partsdrawingnumber" :value="item.ssbjid">
                                </el-option>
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
        <!-- 主页表格 -->
        <div class="main-table">
            <div class="table-header fx-b-c" style="padding: 12px 12px  14px">
                <div class="fx" style="align-items: baseline">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>管圈序号调整</h4>
                </div>
                <div class="fx fx-group">
                    <!-- <el-button size="small" :disabled="tableData.length==0" @click="inspectclick">确定调整</el-button> -->
                </div>
            </div>
            <!-- 表格主体  -->
            <div style="width: 98%;margin: auto;padding-bottom: 10px;">
                <el-table :data="tableData" :header-cell-style="tableHeaderColor" row-key="id" :border="true"
                    :height="tableHeight" ref="ELTABLE1">
                    <el-table-column label="序号" type="index" width="60" align="center" />
                    <el-table-column label="管屏图号" prop="gpdrawing" align="center" />
                    <el-table-column label="零件名称" prop="componentdrawingname" align="center" />
                    <el-table-column label="零件图号" prop="componentdrawingnumber" align="center" />
                    <el-table-column label="层级序号" prop="seqno" align="center" />
                    <el-table-column label="管圈序号" prop="uda8" align="center">
                        <template slot-scope="{row}">
                            <el-input oninput="value=value.replace(/\D|^0/g, '')" @blur="srotnumblur(row)" maxlength="4"
                                v-model="row.uda8" clearable></el-input>
                        </template>
                    </el-table-column>
                </el-table>
            </div>
        </div>
    </div>
</template>

<script>
import Sortable from 'sortablejs'
export default {
    name: "HomeView",
    components: {
    },
    data() {
        return {
            tableHeight:'',
            loading: false,
            // 组列表筛选条件
            queryVo: {
                jobNumber: "", //工号
                partsDrawingNumber: "", //部件图号
            },
            tableData: [],
            queryJobNumberList: [],  //工号下拉数据
            partsDrawingNumberList: []  //部件图号下拉数据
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
        this.initSort();  //初始化拖拽
    },
    created() {
         this.tableHeight = window.innerHeight - 150 + "px";
        this.get_queryJobNumber(); //获取工号列表下拉数据

    },
    methods: {
        // 失去焦点
        srotnumblur(row) {
            if (row.uda8) {
                this.inspectclick(row)
            }

        },
        // 工号搜索事件
        JobNumber_change(e) {
            this.queryVo.partsDrawingNumber = ''
            this.get_partsDrawingNumber(e)
        },
        // 工号远程搜索事件
        JobNumber_search(e) {
            this.get_queryJobNumber(e)
        },
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }
        },
        // 拖拽
        initSort() {
            return
            const el = document.querySelectorAll('.el-table__body-wrapper > table > tbody')[0]
            // const sortable = new Sortable(el, options);
            // 根据具体需求配置options配置项
            const sortable = new Sortable(el, {
                // number 定义鼠标选中列表单元可以开始拖动的延迟时间；
                // swapThreshold: 1, // Threshold of the swap zone
                // invertSwap: false, // Will always use inverted swap zone if set to true
                // invertedSwapThreshold: 1, // Threshold of the inverted swap zone (will be set to swapThreshold value by default)
                delay: 0,
                onEnd: (evt) => { // 监听拖动结束事件
                    // 我们有了 evt.oldIndex 和 evt.newIndex 这两个参数做索引，我们可以根据绑定在表格上面的 data 这个 Array 找到两个相应的记录。就可以针对数据进行操作啦。
                    // 下面将拖拽后的顺序进行修改
                    const currRow = this.tableData.splice(evt.oldIndex, 1)[0]
                    this.tableData.splice(evt.newIndex, 0, currRow)
                }
            })
        },
        // 获取部件图号事件
        get_partsDrawingNumber(e) {
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/queryPartNumber", {
                jobnumber: e
            }).then((res) => {
                if (res.status == 200) {
                    if (res.data.code == 200) {
                        let arr = []
                        if (res.data.data) {
                            res.data.data.forEach(item => {
                                if (item.ssbjid) {
                                    arr.push(item)
                                }
                            });
                        }
                        this.partsDrawingNumberList = arr
                    } else {
                        this.partsDrawingNumberList = []
                    }
                }
            });
        },
        // 获取工号数据
        get_queryJobNumber(e) {
            this.loading = true
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/queryJobNumber", {
                jobnumber: e
            }).then((res) => {
                this.loading = false
                if (res.status == 200) {
                    if (res.data.code == 200) {
                        this.queryJobNumberList = res.data.data
                    } else {
                        this.queryJobNumberList = []
                    }
                }
            });
        },

        // 获取主列表数据方法
        loadData(e) {
            if (!this.queryVo.jobNumber) {
                this.$message({ type: "error", message: "请先选择工号！", }); return;
            }
            if (!this.queryVo.partsDrawingNumber) {
                this.$message({ type: "error", message: "请选择部件图号！", }); return;
            }
             let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/queryGqComponentNumber", {
                ssbjid: this.queryVo.partsDrawingNumber
            }).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.code == 200) {
                        if (res.data.data) {
                            res.data.data.forEach(item => {
                                item.srotnum = ''
                            })
                        }
                        this.tableData = res.data.data;
                    } else {
                        this.tableData = [];
                    }
                }
            });
        },

        //确认调整
        inspectclick(row) {
             let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/qrGqComponentXH", {
                id: row.id,
                uda8: row.uda8
            }).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.code == 200) {
                        this.$message({ type: "success", message: "调整成功!" });
                    } else {
                        this.$message({ type: "error", message: res.data.msg });
                    }
                }
            });
        },
        // 重置主列表筛选条件
        resetForm() {
            this.queryVo.jobNumber = '',
                this.queryVo.partsDrawingNumber = '',
                this.partsDrawingNumberList = []
            this.tableData = []
            this.get_queryJobNumber()
        },
    },
};
</script>
<style scoped>
.el-tree--highlight-current .el-tree-node.is-current>.el-tree-node__content {
    color: #000;
    background-color: var(--Qcolor);
}

.Componentselection_title {
    padding: 10px 0;
    font-size: 16px;
    font-weight: 600;
    width: 100%;
    border-bottom: 1px solid #cfcdcd;
}

.Componentselection {
    width: 16%;
    border-right: 1px solid #cfcdcd;
    height: 300px;
    overflow: auto;
}

.Partselection {
    overflow: auto;
    width: 84%;
    height: 300px;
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

.bujian_header>div>span:nth-child(1) {
    font-weight: 500;
    font-size: 16px;
}

.bujian_header>div {
    width: 20%;
    /* padding-right: 50px;   */
    padding-bottom: 15px;
}

.bujian_headers {
    padding: 15px 0;
    border-bottom: 1px solid #cfcdcd;
    border-top: 1px solid #cfcdcd;
    width: 100%;
    display: flex;
    /* align-items: center; */
    justify-content: flex-start;
    margin-bottom: 15px;
}

.bujian_header {
    padding: 15px 0;
    border-bottom: 1px solid #cfcdcd;
    border-top: 1px solid #cfcdcd;
    width: 100%;
    display: flex;
    /* align-items: center; */
    justify-content: flex-start;
    margin-bottom: 15px;
}

.el-table--mini {
    font-size: 13px;
}

.el-table__empty-text {
    line-height: 200px;
}

.modal_view {
    width: 100%;
    display: flex;
    flex-wrap: wrap;
}

.modal_view>div {
    width: 33%;
    padding-bottom: 14px;
    display: flex;
}
</style>