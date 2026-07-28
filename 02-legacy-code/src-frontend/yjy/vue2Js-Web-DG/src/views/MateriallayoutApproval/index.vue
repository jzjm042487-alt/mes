<template>
    <div id="spmain">
        <el-container>
            <el-main>
                <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                    <div>
                        <el-form-item label="工作号">
                            <el-input clearable placeholder="工作号" style="width: 140px"
                                @keyup.enter.native="search_click" v-model="formInline.momjobnumber"></el-input>
                        </el-form-item>
                        <el-form-item label="部件图号">
                            <el-input clearable placeholder="部件图号" style="width: 140px"
                                @keyup.enter.native="search_click"
                                v-model="formInline.mompartsdrawingnumber"></el-input>
                        </el-form-item>
                        <el-form-item label="审批状态">
                            <el-select clearable placeholder="审批状态" @change="search_click"
                                v-model="formInline.momapprovestatus">
                                <el-option label="提交审批" value="1">
                                </el-option>
                                <el-option label="已审批" value="2">
                                </el-option>
                            </el-select>
                        </el-form-item>
                        <el-form-item label="下发状态">
                            <el-select clearable placeholder="下发状态" @change="search_click"
                                v-model="formInline.momxfstatus">
                                <el-option label="未下发" value="0">
                                </el-option>
                                <el-option label="已下发" value="1">
                                </el-option>
                            </el-select>
                        </el-form-item>
                    </div>
                    <div>
                        <!-- <router-link to="/ProjectModeling">taas</router-link> -->
                        <el-form-item>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="search_click">查询</button>
                        </el-form-item>
                        <!-- 审核 -->
                        <el-form-item> <button class="btn  bgcolor" :disabled="Selectdata.length==0" v-preventReClick icon="el-icon-search"
                                @click="sp_click">预览</button>
                        </el-form-item>
                        <el-form-item> <button class="btn  bgcolor" :disabled="Selectdata.length==0" @click="xf_click" v-preventReClick
                                icon="el-icon-search">下发</button>
                        </el-form-item>
                     
                    </div>
                </el-form>
                <!-- 主表 -->
                <VTable :isBorder="true" isType="selection" height="40vh" :handleRow="true" :loading="loading" :columns="columns"
                    :table-data="tableData" :isPagination="isPagination" @row-click="rowclick" @handlePageSize="handlePageSize"
                    @handlePageNumber="handlePageNumber" @selection-change="handleSelectionChange">
                    <template slot="momapprovestatus" slot-scope="{row}">
                        <el-tag type="" v-if="row.momapprovestatus=='1'" effect="dark"> 提交审批</el-tag>
                        <el-tag type="success" v-else effect="dark"> 已审批</el-tag>
                    </template>
                    <template slot="momxfstatus" slot-scope="{row}">
                        <el-tag type="danger" v-if="row.momxfstatus=='0'" effect="dark"> 未下发</el-tag>
                        <el-tag type="success" v-else effect="dark"> 已下发</el-tag>
                        <!-- <span>{{ row.momxfstatus === '0' ? '未下发' : '已下发' }}</span> -->
                    </template>
                </VTable>
                <!-- 子表 -->
                <div class="table-header fx-b-c" style="padding: 0">
                            <div class="fx" style="align-items: baseline;">
                                <span class="f-title-icon f-text-orna-manage">
                                    <i class="f-icon f-icon-page-title-administer"></i>
                                </span>
                                <h4>明细</h4>
                            </div>
                </div>
                <VTable :isBorder="true"  height="35vh" :loading="loading2" :columns="detail_columns" :table-data="detail_tableData" >
                    <template slot="momby19" slot-scope="{row}">
                        <el-tag v-if="row.momby19 == '0'" type="warning" effect="dark">未生成</el-tag>
                        <el-tag v-if="row.momby19 == '1'" type="success" effect="dark">已生成</el-tag>
                        <el-tag v-if="row.momby19 == '2'" type="" effect="dark">生成中</el-tag>
                        <el-tag v-if="row.momby19 == '3'" type="danger" effect="dark">生成异常</el-tag>
                    </template>
                    <template slot="operate" slot-scope="{row}">
                        <button class="btn bgcolor" :disabled="row.momby19 == 1||row.momby19 == 2"
                        @click="get_luoliadan(row,1)" v-preventReClick >生成落料单订单</button>
                        <button class="btn bgcolor" style="margin-left: 10px;" :disabled="row.momby19 != 1" @click="get_luoliadan(row,2)" v-preventReClick >删除订单</button>
                    </template>
                </VTable>
            </el-main>
        </el-container>
        <ApprovalExecution @search_click="search_click" ref="approvalexecutionref"></ApprovalExecution>
    </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import ApprovalExecution from "./ApprovalExecution/index";
export default {
    components: {
        VTable,
        ApprovalExecution
    },
    data() {
        return {
            loading2:false,
            detail_id:'',  //主表当前行点击的ID  用于查询子表 
            detail_tableData:[],  //子表数据列表
            detail_columns: [
                {
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                },
                {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                },
                {
                    label: "项目名称",
                    prop: "momprojectname",
                    align: "center",
                },
                {
                    label: "部件名称",
                    prop: "mompartsdrawingname",
                    align: "center",
                },
                {
                    label: "是否生成落料单",
                    prop: "momby19",
                    align: "center",
                    slot: 'momby19'
                },
                {
                    label: "操作",
                    align: "center",
                    slot: 'operate',
                    width:'270'
                },
             
            ],//表格头
            formInline: { momjobnumber: '', mompartsdrawingnumber: "", momapprovestatus: '', momxfstatus: "" },//搜索的内容
            loading: false,//表格加载
            columns: [
                {
                    label: "排料时间",
                    prop: "momcreateedit_CREATETIME",
                    align: "center",
                },
                {
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                },
                {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                },
                {
                    label: "材质",
                    prop: "momby1",
                    align: "center",
                },
                {
                    label: "规格",
                    prop: "momby2",
                    align: "center",
                },
                // {
                //     label: "审批状态",
                //     prop: "momapprovestatus",
                //     align: "center",
                //     slot: 'momapprovestatus'
                // },
                {
                    label: "下发状态",
                    prop: "momxfstatus",
                    align: "center",
                    slot: 'momxfstatus'
                },
                {
                    label: "排料员",
                    prop: "momcreateedit_CREATEDBY",
                    align: "center",
                },
            ],//表格头
            tableData: [],//表格数据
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
        this.getmindata()
    },
    methods: {
        // 删除订单
        async deleteLldOrderData(row){
            this.$Loading.service();
                let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Material/deleteLldOrderData', {
                    partplanid: row.id
                })
                let loadingInstance = this.$Loading.service();
                this.$nextTick(() => {loadingInstance.close();}); 
                if (res.status == 200) {
                    this.$message({ type: 'success', message: '删除订单成功!' });
                    setTimeout(() => {
                        this.get_detail_data();
                    }, 300);
                } else {
                    this.$message({ type: 'error', message: res.info });
                }
        },
        // 生成落料单
        async get_luoliadan(row,e) {
          if(e==1){
            this.$Loading.service();
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Material/generateLldComponentOrder', {
                partplanid: row.id
            })
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => {loadingInstance.close();}); 
            if (res.status == 200) {
                this.$message({ type: 'success', message: '操作成功，正在生成中!' });
                setTimeout(() => {
                    this.get_detail_data();
                }, 300);
            } else {
                this.$message({ type: 'error', message: res.info });
            }
          }else{
            this.$confirm('确定要删除订单吗?', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
            }).then(() => {
                this.deleteLldOrderData(row)
            }).catch(() => {
                    
            });
          }
        },
        // 查询子表数据
        async get_detail_data() {
            this.loading2 = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/findPartPlanList', {
                momproductionorderid:this.detail_id
            })
            this.loading2 = false
            if(res.code==200){
                this.detail_tableData = res.data
            }else{
                this.detail_tableData = []
                this.$message({ message: res.msg, type: 'error'});
            }
        },
        async getmindata() {
            this.loading = true
            this.detail_tableData=[]
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/findLayoutRecords' + "/" + this.isPagination.pageSize + "/" + this.isPagination.pageNumber, {
                ...this.formInline
            })
            this.tableData = res.data
            this.isPagination.total = res.totality
            this.loading = false
        },
        //审批打卡弹框
        sp_click() {
            if (this.Selectdata.length !== 1) {
                return this.$message({
                    message: '请选择一条数据审批',
                    type: 'warning'
                });
            }
            this.$refs.approvalexecutionref.init(this.Selectdata[0])
        },
        //下发
        async xf_click() {
            if (this.Selectdata.length == 0) {
                return this.$message({
                    message: '请选择数据审批',
                    type: 'warning'
                });
            }
            this.$confirm(`是否确认下发生成生产订单，下发后不可再调整切法和拼法！`)
                .then(async (_) => {
                    let ids = this.Selectdata.map(item => {
                        return item.id
                    })
                    let momproductionorderid = this.Selectdata.map(item => {
                        return item.momproductionorderid
                    })
                    this.loading = true
                    let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/Material/generateProductionOrder', {
                        id: ids.toString(),
                        momproductionorderid:momproductionorderid.join(',')
                    })
                    this.loading = false
                    if (res.code == 200) {
                        this.$message({message: res.msg,type: 'success'});
                        this.search_click()
                    } else {
                        this.$message({
                            message: res.msg, type: 'warning'});
                    }
                }).catch(_ => {});

            // 
        },
        // 主表行点击事件
        rowclick(e){
            this.detail_id=e.momproductionorderid
            this.get_detail_data();
        },
        // 获取选中的ids
        handleSelectionChange(e) {
            this.idsTablelist = e
            let ids = [];
            e.length && e.forEach((item) => {
                ids.push(item.id);
            });
            this.ids = e;
            this.Selectdata = e
        },
        handlePageNumber(e) {
            // console.log("页码", e);
            this.isPagination.pageNumber = e;
            this.getmindata()
        },
        // 一页显示条数
        handlePageSize(e) {
            // console.log("一页显示条数", e);
            this.isPagination.pageSize = e;
            this.getmindata()
        },
        search_click() {
            this.isPagination.pageNumber = 1
            this.getmindata()
        }
    },


}
</script>
<style scoped>
#spmain {
    padding: 10px
}

.MainHeader {
    display: flex;
    justify-content: space-between
}
</style>