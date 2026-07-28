<template>
    <el-dialog width="80%" title="吨位查看" top="50px" :visible.sync="innerVisible" append-to-body>
        <div>
            <div style="height: 400px;">
                <div>
                    <el-row :gutter="20">
                        <el-col :span="12">
                            <div class="fx" style="align-items: baseline;">
                                <span class="f-title-icon f-text-orna-manage">
                                    <i class="f-icon f-icon-page-title-administer"></i>
                                </span>
                                <h4>吨位汇总</h4>
                            </div>
                            <el-divider></el-divider>
                        </el-col>
                        <el-col :span="12">
                            <div class="fx" style="align-items: baseline;">
                                <span class="f-title-icon f-text-orna-manage">
                                    <i class="f-icon f-icon-page-title-administer"></i>
                                </span>
                                <h4>吨位明细</h4>
                            </div>
                            <el-divider></el-divider>

                        </el-col>
                    </el-row>
                    <el-row :gutter="20">
                        <el-col :span="12">
                            <VTable :height="'500px'" :highlightCurrentRow="true" :isBorder="true" :loading="loading"
                                :columns="columns" :table-data="tableData" @row-click="getmxtable">
                            </VTable>
                        </el-col>
                        <el-col :span="12">
                            <VTable :height="'500px'" :isBorder="true" :loading="loading" :columns="columns1"
                                :table-data="tableDatamx">
                            </VTable>
                        </el-col>
                    </el-row>

                </div>
            </div>
            <span slot="footer" class="dialog-footer" style="display: block;text-align: center;">
                <el-button class="btn  bgcolor" @click="go_click" :loading="loading" >确认</el-button>
                <el-button class="btn" @click="handleClose">取消</el-button>
            </span>
        </div>
        <PlaningAnalysis ref="PlaningAnalysis" @close_click="close_click"></PlaningAnalysis>
        <!-- <el-dialog width="75%" title="滚动计划分析" top="70px" :visible.sync="innerVisible1" append-to-body>
                <div style="height: 600px;">
                    
                </div>
                <span slot="footer" class="dialog-footer">
                    <el-button class="btn  bgcolor" @click="Analysis_click">确认</el-button>
                    <el-button class="btn" @click="innerVisible1 = false">取消</el-button>
                </span>
            </el-dialog> -->
    </el-dialog>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import PlaningAnalysis from './PlaningAnalysis.vue'
export default {
    components: {
        VTable,
        PlaningAnalysis
    },
    data() {
        return {
            //查询条件
            formInline: {},//搜索的内容
            loading: false,//表格加载
            innerVisible: false,//
            columns1: [
                {
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                    width: '150px'
                },
                {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                    width: '150px'
                }, {
                    label: "吨位",
                    prop: "momtotalweight",
                    align: "center",
                }, {
                    label: "工时",
                    prop: "momtotalworkhours",
                    align: "center",
                }, {
                    label: "等级",
                    prop: "partproductiontype",
                    align: "center",
                },
            ],
            columns: [
                {
                    label: "月度",
                    prop: "monthly",
                    align: "center",
                }, {
                    label: "总吨位",
                    prop: "totaltonnage",
                    align: "center",
                },
                {
                    label: "总工时",
                    prop: "totalhour",
                    align: "center",
                }, {
                    label: "高等级",
                    prop: "heightclass",
                    align: "center",
                },
                {
                    label: "低等级",
                    prop: "lowclass",
                    align: "center",
                    width: '200px'
                },
            ],//表格头、
            tableData: [],
            tableDatamx: [],
            isPagination: {//分页
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            Selectdata: []
        }
    },
    created() {

    },
    methods: {
        getmxtable(row) {
            this.tableDatamx = row.dgMomPartPlanList
        },
        go_click() {
            this.$refs.PlaningAnalysis.init(this.getData)
        },
        init(Selectdata) {
            this.innerVisible = true
            this.getmindata(Selectdata)
        },
        //加载数据
        async getmindata(Selectdata) {
            this.loading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/RollingPlan/handlePartPlanList', Selectdata)
            if (res.code == 200) {
                this.getData = res.data
                this.tableData = res.data.dwLook
            } else {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
            this.loading = false
        },
        handleClose() {
            this.innerVisible = false
            this.tableDatamx = []
        },
        close_click() {
            console.log('2112');
            this.handleClose()
            this.$emit('close_click')
        },
    },


}
</script>
<style scoped>
#spmain {
    padding: 20px 30px 0px;


}

.maindatasty {
    background-color: #f7f7f7;
    padding: 7px;

    .bordermain {
        border-radius: 10px;
        min-height: 700px;
    }
}

.MainHeader {
    display: flex;
    justify-content: space-between
}

.el-divider--horizontal {
    margin: 10px 0;
}
</style>