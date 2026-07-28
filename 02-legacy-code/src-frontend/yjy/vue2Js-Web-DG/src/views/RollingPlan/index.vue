<template>
    <div>
        <div id="spmain">
            <!-- 搜索条件 -->
            <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                <div>

                    <el-form-item label="年度">
                        <el-date-picker  value-format="yyyy" v-model="formInline.momplanyear" type="year" placeholder="选择年">
                        </el-date-picker>
                    </el-form-item>
                    <el-form-item label="季度">
                        <el-select clearable @change="momplanquarterchange" v-model="formInline.momplanquarter">
                            <el-option label="一季度" value="1">
                            </el-option>
                            <el-option label="二季度" value="2">
                            </el-option>
                            <el-option label="三季度" value="3">
                            </el-option>
                            <el-option label="四季度" value="4">
                            </el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item label="开始月度">
                        <el-select clearable  v-model="formInline.momplanmonthly1">
                            <el-option :label="item.label" :value="item.value" v-for="item in momlanmonthlylist" :key="item.value">
                            </el-option>
                        </el-select>

                    </el-form-item>
                    <el-form-item label="结束月度">
                        <el-select clearable  v-model="formInline.momplanmonthly2">
                            <el-option :label="item.label" :value="item.value" v-for="item in momlanmonthlylist" :key="item.value">
                            </el-option>
                        </el-select>

                    </el-form-item>
                    <el-form-item label="工号">
                        <el-select filterable clearable @change="momjobnumberchange" v-model="formInline.momjobnumber">
                            <el-option v-for="item in queryJobNumberlist" :key="item.momjobnumber"
                                :label="item.momjobnumber" :value="item.momjobnumber">
                            </el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item label="部件图号">
                        <el-select filterable clearable v-model="formInline.mompartsdrawingnumber" no-data-text="暂无，请先选部件号">
                            <el-option v-for="item in queryPartNumberlist" :key="item.mompartsdrawingnumber"
                                :label="item.mompartsdrawingnumber" :value="item.mompartsdrawingnumber">
                            </el-option>
                        </el-select>
                    </el-form-item>

                </div>
                <div>
                    <el-form-item>
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            @click="search_click">筛选</button>
                    </el-form-item>
                </div>


            </el-form>
             <el-form :inline="true"  > 
            <el-form-item>
                <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="search_click">计划同步</button>
            </el-form-item>
            <el-form-item>
                <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="Plan_edit">计划编制</button>
            </el-form-item>
            <el-form-item>
                <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="search_click">进度查询</button>
            </el-form-item>
            <el-form-item>
                <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="KittingClick" :disabled="btnAble">原材料齐套查询</button>
            </el-form-item>
            <el-form-item>
                <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="WorkInProgressClick" :disabled="btnAble">在制品进度</button>
            </el-form-item>
            <el-form-item>
                <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="MaterialDocumentsClick" :disabled="btnAble">料单齐套查询</button>
            </el-form-item>
        </el-form>
        </div>
       
        <div class="maindatasty">
            <div class="bordermain f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
                <VTable :isBorder="true" :height="'600px'" isType="radio" :loading="loading" :columns="columns" :table-data="tableData"
                    :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
                    @selection-change="handleSelectionChange" :handleRow="true">
                    <template slot="option" slot-scope="{row}">
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            style="margin-right:10px">编辑</button>
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            style="margin-right:10px">暂停</button>
                    </template>
                    <template slot="mommaterial" slot-scope="{row}">
                        <span>{{ row.mommaterial == 0 ? '未齐套' : '已齐套' }}</span>
                    </template>
                    <template slot="momfullset" slot-scope="{row}">
                        <span>{{ row.momfullset == 0 ? '未齐套' : '已齐套' }}</span>
                    </template>
                    <template slot="momiscompletebuy" slot-scope="{row}">
                        <span>{{ row.momiscompletebuy == 0 ? '未齐套' : '已齐套' }}</span>
                    </template>
                    <template slot="momby1" slot-scope="{row}">
                        <span v-if='row.momby1 == 1'>未开工 </span>
                        <span v-if='row.momby1 == 2'>已开工 </span>
                        <span v-if='row.momby1 == 3'>已完工 </span>
                    </template>
                    <template slot="scrollplandatestr" slot-scope="{row,index}">
                        <!-- <span>{{ row.scrollplandatestr.substr(0, 10) }}</span> -->
                        {{ formatdata(row.scrollplandatestr) }}
                    </template>

                </VTable>
            </div>
        </div>
        <PlanSelect ref="PlanSelect" @search_click="search_click"></PlanSelect>
        <KittingModal ref="KittingM" @ShowDetaile="ShowDetaile"></KittingModal>
        <WorkInProgressModal ref="WorkInProgressM"></WorkInProgressModal>
        <SecondaryDatabases ref="SecondaryDatabases"></SecondaryDatabases>
        <MaterialDocuments ref="MaterialDocuments"  @ShowDetaile="ShowMaterialDetaile"></MaterialDocuments>
        <MaterialDocumentDetail ref="MaterialDocumentDetail"></MaterialDocumentDetail>
    </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import PlanSelect from './RollingEdit/PlanSelect.vue';
import KittingModal from "./RollingEdit/KittingModal.vue";
import WorkInProgressModal from "./RollingEdit/WorkInProgressModal.vue";
import SecondaryDatabases from './RollingEdit/SecondaryDatabases.vue';
import MaterialDocuments from './RollingEdit/MaterialDocuments.vue';
import MaterialDocumentDetail from './RollingEdit/MaterialDocumentDetail.vue';
import moment from 'moment';
export default {
    components: {
        VTable,
        PlanSelect,
        KittingModal,
        WorkInProgressModal,
        SecondaryDatabases,
        MaterialDocuments,
        MaterialDocumentDetail,
    },
    data() {
        return {
            //查询条件
            formInline: { mompartsdrawingnumber: '', momjobnumber: '',momplanyear:'',  momplanquarter:'', momplanmonthly2:'', momplanmonthly1:'', },//搜索的内容
            loading: false,//表格加载
            columns: [
                {
                    label: "状态",
                    prop: "momby1",
                    align: "center",
                    slot: 'momby1'
                    // }, {
                    //     label: "变更内容",
                    //     prop: "hastypesetting",
                    //     align: "center",
                },
                {
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                    width: '150px'
                }, {
                    label: "项目名称",
                    prop: "momprojectname",
                    align: "center",
                    width: '200px'
                },
                {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                    width: '150px'
                },
                {
                    label: "部件名称",
                    prop: "mompartsdrawingname",
                    align: "center",
                    width: '130px'
                },
               {
                    label: "项目计划月度",
                    prop: "momprojectplan",
                    align: "center",
                    width: '200px'
                }, {
                    label: "原材料齐套",
                    prop: "momfullset",
                    align: "center",
                    width: '100px',
                    slot: 'momfullset'
                }, {
                    label: "资料齐套",
                    prop: "mommaterial",
                    align: "center",
                    slot: 'mommaterial',
                    width: '100px',
                }, {
                    label: "滚动计划",
                    prop: "scrollplandatestr",
                    align: "center",
                    width: '150px',
                    slot: 'scrollplandatestr'
                }, {
                    label: "外协收获进度",
                    prop: "momoutsourcingper",
                    width: '130px',
                    align: "center",
                }, {
                    label: "外协厂家",
                    prop: "momoutsourcingfactory",
                    align: "center",
                }, {
                    label: "外委收货进度",
                    prop: "momoutsideper",
                    align: "center",
                    width: '130px',
                }, {
                    label: "外委厂家",
                    prop: "momoutsidefactory",
                    align: "center",
                }, {
                    label: "外购件齐套",
                    prop: "momiscompletebuy",
                    align: "center",
                    slot: 'momiscompletebuy',
                    width: '100px',
                  
                }, {
                    label: "商品月度",
                    prop: "mommonthly",
                    align: "center",
                },
                {
                    label: "总重量",
                    prop: "momtotalweight",
                    align: "center",
                      width: '100px',
                },
                {
                    label: "结算重量",
                    prop: "momsettlementweight",
                    align: "center",
                    width: '100px',
                }, {
                    label: "提交重量",
                    prop: "momreportweight",
                    align: "center",
                }, {
                    label: "总工时",
                    prop: "momtotalworkhours",
                    align: "center",
                    width: '80px'
                },
                {
                    label: "生产车间",
                    prop: "productionworkshop",
                    align: "center",
                    width: '200px'
                }, {
                    label: "车间工时",
                    prop: "momworkshophours",
                    align: "center",
                    width: '80px'
                }, {
                    label: "已报工时",
                    prop: "momreporthours",
                    align: "center",
                    width: '80px'
                }, {
                    label: "总包数",
                    prop: "momtotalpackage",
                    align: "center",
                    width: '80px'
                }, {
                    label: "发包量",
                    prop: "momsendpackage",
                    align: "center",
                    width: '80px'
                },
                {
                    label: "备注",
                    prop: "momremark",
                    align: "center",
                    width: '200px',
                },
                {
                    label: "年度",
                    prop: "momplanyear",
                    align: "center",
                },
                {
                    label: "季度",
                    prop: "momplanquarter",
                    align: "center",
                }, {
                    label: "月度",
                    prop: "momplanmonthly",
                    align: "center",
                },
                {
                    label: "操作",
                    prop: "option",
                    align: "center",
                    slot: 'option',
                    width: '160px',
                    fixed: 'right',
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
            queryJobNumberlist: [],
            queryPartNumberlist: [],
            momlanmonthlylist: [],
        }
    },
    created() {
        //加载数据项目建模
        this.getmindata()
        this.queryJobNumber()

    },
    methods: {
         //格式化时间
        formatdata(value) {
            if (!value) {
                return ''
            }
            let date = moment(value).format('YYYY-MM-DD')
            return date
        },
        // 齐套
        KittingClick(){
          this.$refs.KittingM.init(this.Selectdata[0]["id"]);

        },
        // 二级库查询
        ShowDetaile(row){
          this.$refs.SecondaryDatabases.init(row)
        },
        ShowMaterialDetaile(row){
          this.$refs.MaterialDocumentDetail.init(row)
        },
        //在制品
        WorkInProgressClick(){
          this.$refs.WorkInProgressM.init(this.Selectdata[0]["id"]);
        },
        // 料单齐套查询
        MaterialDocumentsClick(){
          this.$refs.MaterialDocuments.init(this.Selectdata[0]["id"]);
        },
        momplanquarterchange() {
            this.formInline.momplanmonthly1 = ''
            this.formInline.momplanmonthly2 = ''
            this.momlanmonthlylist = []
            if (this.formInline.momplanquarter == 1) {

                this.formInline.momplanmonthly1 = '01'
                this.formInline.momplanmonthly2 = '03'
                this.momlanmonthlylist = [{label:'一月',value:'01'},{label:'二月',value:'02'} , {label:'三月',value:'03'}]
     
            }
            if (this.formInline.momplanquarter == 2) {
                this.formInline.momplanmonthly1 = '04'
                this.formInline.momplanmonthly2 ='06'
                this.momlanmonthlylist = [{label:'四月',value:'04'},{label:'五月',value:'05'} , {label:'六月',value:'06'}]
            }
            if (this.formInline.momplanquarter == 3) {
                this.formInline.momplanmonthly1 = '07'
                this.formInline.momplanmonthly2 ='09'
                this.momlanmonthlylist =[{label:'七月',value:'07'},{label:'八月',value:'08'} , {label:'九月',value:'09'}]
            }
            if (this.formInline.momplanquarter == 4) {
                this.formInline.momplanmonthly1 = '10'
                this.formInline.momplanmonthly2 ='12'
                this.momlanmonthlylist = [{label:'十月',value:'10'},{label:'十一月',value:'11'} , {label:'十二月',value:'12'}]
            }
        },
        async momjobnumberchange() {
            this.formInline.mompartsdrawingnumber = ''
            if (!this.formInline.momjobnumber) {

                return this.queryPartNumberlist = []
            }
            let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/RollingPlan/queryPartNumber', { momjobnumber: this.formInline.momjobnumber })
            if (res1.code == 200) {

                this.queryPartNumberlist = res1.data
            } else {
                this.$message({
                    message: res1.msg,
                    type: 'warning'
                });
            }
        },
        async queryJobNumber() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/RollingPlan/queryJobNumber', {})
            if (res.code == 200) {
                this.queryJobNumberlist = res.data
            } else {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }

        },
        Plan_edit() {
            this.$refs.PlanSelect.init()
        },
        //加载数据
        async getmindata() {
            this.loading = true

            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/RollingPlan/findPartPlanList' + "/" + this.isPagination.pageSize + "/" + this.isPagination.pageNumber,
                { ...this.formInline })
            if (res.code == 200) {
                this.loading = false
                this.tableData = res.data
                this.isPagination.total = res.totality
            } else {
                this.loading = false
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
            this.loading = false
        },
        // 获取选中
        handleSelectionChange(e) {
            this.Selectdata = e;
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
    computed:{
      btnAble(){
        return this.Selectdata.length!==1
      }
    }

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