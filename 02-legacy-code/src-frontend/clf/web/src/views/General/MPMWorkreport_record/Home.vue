<template>
    <div>
        <!-- 搜索栏-->
        <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
            <!-- 筛选 -->
                <div class="fx fx-evenlen" style="width: 100%;">
                    <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                        <div class="flex header_view" style="padding-top: 0;">
                            <div>
                                类型
                                <el-select size="mini" @change="loadData(1)" style="width: 160px;" clearable placeholder="选择类型"
                                    v-model="queryVo.typeName">
                                    <el-option label="拼屏" value="拼屏"></el-option>
                                    <el-option label="跑屏" value="跑屏"></el-option>
                                </el-select>
                            </div>
                            <div>
                                <span style="color: red;">*</span> 报工日期
                                <el-date-picker size="mini" @change="dateclick_change" v-model="declarantTime" type="daterange"
                                    range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期">
                                </el-date-picker>
                            </div>
                        </div>
                    </el-form>
                    <div class="solution-header fx-e-c">
                        <div class="fx fx-group flex" style="align-items: center;">
                            <el-button size="small" @click="loadData(1)">筛选</el-button>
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
                    <h4>MPM报工记录(AB跨)</h4>
                </div>
                <div class="fx fx-group">
                </div>
            </div>
            <div class="table-body fx-fill">
                <VTable :isBorder="true" :columns="columns" ref="multipleTable" :height="tableHeight" :table-data="tableData">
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
    components: {
        modals, VTable
    },
    data() {
        return {
            // 组列表筛选条件
            declarantTime: [],
            queryVo: {
                startTime: '',
                endTime: "",
                typeName: '',
            },
            tableHeight:'',
            tableData: [], //主列表数据
            columns: [
                {
                    label: '产线',
                    prop: 'sort_name',
                    align: "center",
                },
                {
                    label: '任务状态',
                    prop: 'state',
                    align: "center"
                },
                {
                    label: '成屏长度mm',
                    prop: 'leng_num',
                    align: "center"
                },
                {
                    label: '类型',
                    prop: "type_name",
                    align: "center"
                },
                {
                    label: '报工数',
                    prop: "value",
                    align: "center"
                },
                {
                    label: '起始时间',
                    prop: "dt",
                    align: "center"
                }, {
                    label: '最后时间',
                    prop: "maxdt",
                    align: "center"
                }, {
                    label: '持续时长',
                    prop: "count_time",
                    align: "center"
                }, {
                    label: '持续时长(秒)',
                    prop: "count_second",
                    align: "center"
                },
            ],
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
        this.declarantTime = [util.datachange2() + ' ' + '00:00:00', util.datachange2() + ' ' + '23:59:59']
        this.queryVo.startTime = this.declarantTime[0]
        this.queryVo.endTime = this.declarantTime[1]
        this.loadData()
    },
    methods: {
        // 选择筛选日期
        dateclick_change(e) {
            this.tableData=[]
            if (e) {
                this.declarantTime = [util.datachange2(e[0]) + ' ' + '00:00:00', util.datachange2(e[1]) + ' ' + '23:59:59']
                this.queryVo.startTime = this.declarantTime[0]
                this.queryVo.endTime = this.declarantTime[1]
                this.loadData()
            } else {
                this.declarantTime = []
                this.queryVo.startTime = ''
                this.queryVo.endTime = ''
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
            if(!this.queryVo.startTime){
                this.$message({ message: '报工日期必须！', type: 'error' });
                return
            }
             let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/getMPMReport", this.queryVo).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if(res.data.status==200){
                        if(res.data.data&&res.data.data.length>0){
                            res.data.data.forEach(item=>{
                                item.dt=util.datachange(item.dt)
                                item.maxdt=util.datachange(item.maxdt)
                            })
                        }
                        this.tableData = res.data.data
                    }else{
                        this.tableData = [];
                        this.$message({ message: '数据查询失败'+res.data.info, type: 'error' });
                    }
                } else {
                    this.tableData = [];
                }
            });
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