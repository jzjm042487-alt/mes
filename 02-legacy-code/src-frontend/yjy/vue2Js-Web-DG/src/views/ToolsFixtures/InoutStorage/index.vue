<template>
    <div>
        <el-tabs v-model="activeName" class="tabclass">
            <el-tab-pane label="入库" name="first">
                
            </el-tab-pane>
            <el-tab-pane label="出库" name="second">
              
            </el-tab-pane>
        </el-tabs>
        <div>
           <Warehousing v-if="activeName=='first'"></Warehousing> 
        </div>
        <div>
            <Outbound  v-if="activeName=='second'"></Outbound>
        </div>
        
    </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import moment from 'moment';
import Outbound from './Outbound'
import Warehousing from './Warehousing'
export default {
    components: {
        VTable,Warehousing,Outbound
    },
    data() {
        return {
            activeName: 'first',
            //查询条件
            formInline: { materialName: '', materialCode: '', specification: '' },//搜索的内容
            editform: { materialName: '', materialCode: '', specification: '' },//搜索的内容
            loading: false,//表格加载
            dialogVisible: false,//表格加载
            columns: [
                {
                    label: "单据编号",
                    prop: "mommaterialtype",
                    align: "center",
                },
                {
                    label: "单据时间",
                    prop: "momtype",
                    align: "center",
                    width: '150px'
                }, {
                    label: "入库仓库",
                    prop: "mommaterialname",
                    align: "center",
                    width: '200px'
                },
                {
                    label: "单据状态",
                    prop: "mommaterialcode",
                    align: "center",
                    width: '150px'
                },
                {
                    label: "物料名称",
                    prop: "momspecification",
                    align: "center",
                    width: '130px'
                },
                {
                    label: "物料编码/图号",
                    prop: "mommodelnumber",
                    align: "center",
                    width: '200px'
                }, {
                    label: "入库类型",
                    prop: "momunit",
                    align: "center",
                    width: '100px',
                }, {
                    label: "规格",
                    prop: "mominventoryceiling",
                    align: "center",
                    width: '100px',
                }, {
                    label: "型号",
                    prop: "mominventoryfloor",
                    align: "center",
                    width: '150px',
                }, {
                    label: "单位",
                    prop: "mommaintenancedays",
                    width: '130px',
                    align: "center",
                }, {
                    label: "入库数量",
                    prop: "mompassballinspectiondays",
                    align: "center",
                }, {
                    label: "入库货位",
                    prop: "mompassballinspectiondays",
                    align: "center",
                }, {
                    label: "入库库区",
                    prop: "mompassballinspectiondays",
                    align: "center",
                }, {
                    label: "经手人",
                    prop: "mompassballinspectiondays",
                    align: "center",
                }, {
                    label: "入库时间",
                    prop: "mompassballinspectiondays",
                    align: "center",
                }, {
                    label: "检修时间",
                    prop: "mompassballinspectiondays",
                    align: "center",
                }, {
                    label: "备注",
                    prop: "momremark",
                    align: "center",
                }, {
                    label: "红冲人员",
                    prop: "mompassballinspectiondays",
                    align: "center",
                }, {
                    label: "红冲时间",
                    prop: "mompassballinspectiondays",
                    align: "center",
                }, {
                    label: "操作",
                    prop: "momremark",
                    align: "center",
                    width: '200px',
                },
            ],//表格头
            tableData: [],
            isPagination: {//分页
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            Selectdata: [],
        }
    },
    created() {
        //加载数据项目建模
        this.getmindata()

    },
    methods: {
        async save_data() {
            if (!this.editform.momunit) {
                return this.$message({
                    message: "单位必填",
                    type: 'error'
                });
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/saveTooling',
                this.editform)
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'
                });
                this.getmindata()
                return this.dialogVisible = false
            } else {
                return this.$message({
                    message: res.msg,
                    type: 'error'
                });
            }
        },
        handleClose() {
            this.dialogVisible = false
        },
        edit_click() {


            if (this.Selectdata.length !== 1) {
                return this.$message({
                    message: '请选择一条数据',
                    type: 'warning'
                });
            }
            this.dialogVisible = true
            this.editform = JSON.parse(JSON.stringify(this.Selectdata[0]))
        },
        setclear_click() {
            this.formInline = { materialName: '', materialCode: '', specification: '' }
        },
        //格式化时间
        formatdata(value) {
            if (!value) {
                return ''
            }
            let date = moment(value).format('YYYY-MM-DD')
            return date
        },
        Plan_edit() {
            this.$refs.PlanSelect.init()
        },
        //加载数据
        async getmindata() {
            this.loading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryEnterWarehouse',
                {
                    pageSize: this.isPagination.pageSize,
                    pageNumber: this.isPagination.pageNumber,
                    ...this.formInline,
                })
            if (res.code == 200) {
                this.loading = false
                this.tableData = res.data.enterWarehouseList
                this.isPagination.total = res.data.total

            } else {
                this.loading = false
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
            this.loading = false
        },
        // 获取选中的ids
        handleSelectionChange(e) {
            console.log("选中", e);
            this.idsTablelist = e
            let ids = [];
            e.length && e.forEach((item) => {
                ids.push(item.id);
            });
            this.ids = e;
            this.Selectdata = e
        },
        //改变页码
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.getmindata()
        },
        // 一页显示条数
        handlePageSize(e) {
            console.log("一页显示条数", e);
            this.isPagination.pageSize = e;
            this.getmindata()
        },
        //搜索
        search_click() {
            this.getmindata()
        }
    },


}
</script>
<style scoped>
.tabclass {
    width: 100px;
    margin: 0 auto;

}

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
</style>