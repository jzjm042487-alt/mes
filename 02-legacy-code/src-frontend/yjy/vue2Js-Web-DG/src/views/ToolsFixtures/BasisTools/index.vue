<template>
    <div>
        <div id="spmain">
            <!-- 搜索条件 -->
            <!-- <div class="fx" style="align-items: baseline;">
                <span class="f-title-icon f-text-orna-manage">
                    <i class="f-icon f-icon-page-title-administer"></i>
                </span>
                <h4>物料信息</h4>
            </div> -->
            <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                <div>
                    <el-form-item label="物料名称">
                        <el-input placeholder="物料名称" v-model="formInline.materialName" style="width: 100px;"></el-input>
                    </el-form-item>
                    <el-form-item label="物料编码">
                        <el-input placeholder="物料编码" v-model="formInline.materialCode" style="width: 100px;"></el-input>
                    </el-form-item>
                    <el-form-item label="规格">
                        <el-input placeholder="规格" v-model="formInline.specification" style="width: 100px;"></el-input>
                    </el-form-item>
                    <el-form-item label="物料类型">
                        <el-input placeholder="物料类型" v-model="formInline.mommaterialtype" style="width: 100px;"></el-input>
                    </el-form-item>
                    <el-form-item label="型号">
                        <el-input placeholder="型号" v-model="formInline.mommodelnumber" style="width: 100px;"></el-input>
                    </el-form-item>
                    <el-form-item label="分类">
                        <el-input placeholder="分类" v-model="formInline.momtype" style="width: 100px;"></el-input>
                    </el-form-item>
                </div>
                <div>
                    <el-form-item>
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            @click="search_click">筛选</button>
                    </el-form-item>
                    <el-form-item>
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            @click="setclear_click">重置</button>
                    </el-form-item>
                    <!-- <el-form-item>
                        <el-button type="warning" @click="edit_click">编辑</el-button>
                    </el-form-item> -->
                </div>
            </el-form>
            <div class="fx" style="justify-content: space-between;">
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>物料明细</h4>
               </div>
               <el-button type="warning" size="mini" style="height: 28px;" @click="edit_click">编辑</el-button>
            </div>

            <VTable :isBorder="true" isType="selection" height="560px" :loading="loading" :columns="columns" :table-data="tableData"
                :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
                @selection-change="handleSelectionChange">
            </VTable>
        </div>
        <el-dialog title="基础资料编辑" :visible.sync="dialogVisible" width="70%" :before-close="handleClose">
            <el-descriptions>
                <el-descriptions-item label="物料编码/图号">{{ editform.mommaterialcode }}</el-descriptions-item>
                <el-descriptions-item label="物料名称">{{ editform.mommaterialname }}</el-descriptions-item>
                <el-descriptions-item label="物料类型">{{ editform.mommaterialtype }} </el-descriptions-item>
                <el-descriptions-item label="规格">{{ editform.momspecification }}</el-descriptions-item>
                <el-descriptions-item label="型号">{{ editform.mommodelnumber }}</el-descriptions-item>
            </el-descriptions>
            <el-descriptions>
                <el-descriptions-item label="修检天数">
                    <el-input-number v-model="editform.mommaintenancedays"></el-input-number>
                </el-descriptions-item>
                <el-descriptions-item label="通球检查天数">
                    <el-input-number v-model="editform.mompassballinspectiondays"></el-input-number>
                </el-descriptions-item>
                <el-descriptions-item label="单位"><span style="color: red;">*</span>
                    <el-input clearable style="width: 100px;" v-model="editform.momunit" placeholder="请输入内容"></el-input>
                </el-descriptions-item>
                <el-descriptions-item label="规库上限">
                    <el-input-number v-model="editform.mominventoryceiling"></el-input-number>
                </el-descriptions-item>
                <el-descriptions-item label="库存下限">
                    <el-input-number v-model="editform.mominventoryfloor"></el-input-number>
                </el-descriptions-item>

                <el-descriptions-item label="备注">
                    <el-input type="textarea" clearable v-model="editform.momremark"
                        placeholder="请输入内容"></el-input></el-descriptions-item>
            </el-descriptions>
            <span slot="footer" class="dialog-footer">
                <el-button @click="dialogVisible = false">取 消</el-button>
                <el-button type="primary" @click="save_data">确 定</el-button>
            </span>
        </el-dialog>
    </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import moment from 'moment';
export default {
    components: {
        VTable,
    },
    data() {
        return {
            //查询条件
            formInline: { materialName: '', materialCode: '', specification: '',mommaterialtype:'', mommodelnumber:'',momtype:''},//搜索的内容
            editform: { materialName: '', materialCode: '', specification: '' },//搜索的内容
            loading: false,//表格加载
            dialogVisible: false,//表格加载
            columns: [
                {
                    label: "物料类型",
                    prop: "mommaterialtype",
                    align: "center",
                },
                {
                    label: "分类",
                    prop: "momtype",
                    align: "center",
                    width: '120px'
                }, {
                    label: "物料名称",
                    prop: "mommaterialname",
                    align: "center",
                    width: '200px'
                },
                {
                    label: "物料编码/图号",
                    prop: "mommaterialcode",
                    align: "center",
                    width: '150px'
                },
                {
                    label: "规格",
                    prop: "momspecification",
                    align: "center",
                    width: '130px'
                },
                {
                    label: "型号",
                    prop: "mommodelnumber",
                    align: "center",
                    width: '180px'
                }, {
                    label: "单位",
                    prop: "momunit",
                    align: "center",
                    width: '80px',
                }, {
                    label: "库存上限",
                    prop: "mominventoryceiling",
                    align: "center",
                    width: '100px',
                }, {
                    label: "库存下限",
                    prop: "mominventoryfloor",
                    align: "center",
                    width: '100px',
                }, {
                    label: "检修天数",
                    prop: "mommaintenancedays",
                    width: '130px',
                    align: "center",
                }, {
                    label: "通球检查天数",
                    prop: "mompassballinspectiondays",
                    align: "center",
                }, {
                    label: "备注",
                    prop: "momremark",
                    align: "center",
                    width: '170px',
                },
            ],//表格头
            tableData: [],
            isPagination: {//分页
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [ 20, 30, 50, 100],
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
            this.this.formInline={ materialName: '', materialCode: '', specification: '',mommaterialtype:'', mommodelnumber:'',momtype:''}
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
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Tooling/queryTooling',
                {
                    pageSize: this.isPagination.pageSize,
                    pageNumber: this.isPagination.pageNumber,
                    ...this.formInline,
                })
            if (res.code == 200) {
                this.loading = false
                this.tableData = res.data.toolingList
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