<template>
    <el-dialog width="75%" title="滚动计划分析" top="10px" :visible.sync="innerVisible1" append-to-body>
        <div style="height: 600px;overflow-y: scroll;" v-loading="saveloding">
            <div v-loading="saveloding">
                <el-row :gutter="20">
                    <el-col :span="15">
                        <el-form size="mini" :inline="true" :model="formInline">
                            <!-- <el-form-item> <button class="btn  bgcolor" v-preventReClick icon="el-icon-search">计划选择</button>
                            </el-form-item> 
                            <el-form-item> <button class="btn  bgcolor" v-preventReClick icon="el-icon-search">负荷计算</button>
                            </el-form-item>-->
                            <el-form-item><button class="btn  bgcolor" v-preventReClick @click="cnjy">产能校验</button>
                            </el-form-item>
                            <!-- <el-form-item> <button class="btn  bgcolor" v-preventReClick icon="el-icon-search">吨位查看</button>
                            </el-form-item>
                            <el-form-item><button class="btn  bgcolor" v-preventReClick icon="el-icon-search">导出</button>

                            </el-form-item> -->
                        </el-form>

                        <VTable :height="'400px'" :isBorder="true" :loading="loading" :columns="columns"
                            :table-data="tableData">
                            <template slot="qgnumber" slot-scope="{row}">
                                <el-input onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable
                                    :min="1" v-model="row.qgnumber" type="number"></el-input>
                            </template>
                            <template slot="djnumber" slot-scope="{row}">
                                <el-input onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable
                                    :min="1" v-model="row.djnumber" type="number"></el-input>
                            </template>
                            <template slot="mgnumber" slot-scope="{row}">
                                <el-input onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable
                                    :min="1" v-model="row.mgnumber" type="number"></el-input>
                            </template>
                            <template slot="ntnumber" slot-scope="{row}">
                                <el-input onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable
                                    :min="1" v-model="row.ntnumber" type="number"></el-input>
                            </template>
                            <template slot="synumber" slot-scope="{row}">
                                <el-input onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable
                                    :min="1" v-model="row.synumber" type="number"></el-input>
                            </template>
                            <template slot="hknumber" slot-scope="{row}">
                                {{ Number(row.jhnumber ? row.jhnumber : 0) + Number(row.synumber ? row.synumber : 0) }}
                            </template>
                            <template slot="jhnumber" slot-scope="{row}">
                                <el-input onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable
                                    :min="1" v-model="row.jhnumber" type="number"></el-input>
                            </template>
                            <!-- <template slot="wgnumber" slot-scope="{row}">
                   
                            </template> -->
                            <template slot="wgdrnumber" slot-scope="{row}">
                                <el-input-number @change="changewg(row, 0)" v-model="row.wgdrnumber" :precision="0"
                                    :max="row.wgnumber" :min="0"></el-input-number>
                            </template>
                            <template slot="wgsrnumber" slot-scope="{row}">

                                <el-input-number @change="changewg(row, 1)" v-model="row.wgsrnumber" :precision="0"
                                    :max="row.wgnumber" :min="0"></el-input-number>
                            </template>
                            <template slot="gpnumber" slot-scope="{row}">
                                <el-input onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable
                                    :min="1" v-model="row.gpnumber" type="number"></el-input>
                            </template>
                            <template slot="rclnumber" slot-scope="{row}">
                                <el-input onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable
                                    :min="1" v-model="row.rclnumber" type="number"></el-input>
                            </template>
                            <template slot="sysynumber" slot-scope="{row}">
                                <el-input onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable
                                    :min="1" v-model="row.sysynumber" type="number"></el-input>
                            </template>
                            <template slot="ybnumber" slot-scope="{row}">
                                <el-input onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" clearable
                                    :min="1" v-model="row.ybnumber" type="number"></el-input>
                            </template>

                            <template slot="momfullset" slot-scope="{row}">
                                <span>{{ row.momfullset == 0 ? '未齐套' : '已齐套' }}</span>
                            </template>
                            <template slot="mommaterial" slot-scope="{row}">
                                <span>{{ row.mommaterial == 0 ? '未齐套' : '已齐套' }}</span>
                            </template>
                        </VTable>
                        <div style="font-size: 16px;" v-if="Analysis.length != 0">
                            部件类型分析:
                            <div style="color:#b8741a;">
                                产月度{{ Analysis[0].monthly + '至' + Analysis[Analysis.length - 1].monthly }}月,总排产吨位：{{
                                    alltotaltonnage }}T，高等级：{{ allheightclass }}T，
                                低等级{{ alllowclass }}T</div>

                            <span v-for="item in Analysis" :key="item.id">
                                <div> {{ item.monthly }}月总吨位：{{ item.totaltonnage }}T，高等级{{ item.heightclass }}T，低等级{{
                                    item.lowclass }}T
                                </div>
                            </span>
                        </div>
                    </el-col>
                    <el-col :span="9">
                        <div class="fx" style="align-items: baseline;padding-bottom: 10px;">
                            <span class="f-title-icon f-text-orna-manage">
                                <i class="f-icon f-icon-page-title-administer"></i>
                            </span>
                            <h4>产能校验</h4>
                        </div>
                        <h4>非智能备料中心</h4>
                        <VTable :height="'350px'" :isBorder="true" :loading="loading" :columns="columns1"
                            :table-data="tableData1">

                        </VTable>
                        <h4>5/7跨智能备料中心</h4>
                        <VTable :height="'350px'" :isBorder="true" :loading="loading" :columns="columns1"
                            :table-data="tableData2">


                        </VTable>
                    </el-col>
                </el-row>

            </div>
        </div>
        <span slot="footer" class="dialog-footer">
            <el-button class="btn  bgcolor" @click="save_click">确认</el-button>
            <el-button class="btn" @click="innerVisible1 = false">取消</el-button>
        </span>
    </el-dialog>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
    components: {
        VTable,
    },
    data() {
        return {
            //查询条件
            formInline: {},//搜索的内容
            loading: false,//表格加载
            saveloding: false,//表格加载
            innerVisible1: false,//
            columns: [
                {
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                    width: '100px'
                },
                {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                    width: '100px'
                }, {
                    label: "滚动计划",
                    prop: "scrollplandatestr",
                    align: "center",
                    width: '120px'
                }, {
                    label: "原材料齐套",
                    prop: "momfullset",
                    align: "center",
                    width: '100px',
                    slot: "momfullset"
                }, {
                    label: "资料齐套",
                    prop: "mommaterial",
                    align: "center",
                    slot: 'mommaterial'
                }, {
                    label: "切管",
                    prop: "qgnumber",
                    align: "center",
                    slot: 'qgnumber',
                    width: '130px'
                }, {
                    label: "倒角",
                    prop: "djnumber",
                    align: "center",
                    slot: 'djnumber',
                    width: '130px'
                }, {
                    label: "磨光",
                    prop: "mgnumber",
                    align: "center",
                    slot: 'mgnumber',
                    width: '130px'
                // }, {
                //     label: "內膛",
                //     prop: "ntnumber",
                //     align: "center",
                //     slot: 'ntnumber',
                //     width: '130px'
                }, {
                    label: "焊口总数",
                    prop: "hknumber",
                    align: "center",
                    slot: 'hknumber',
                    width: '130px'
                }, {
                    label: "机焊",
                    prop: "jhnumber",
                    align: "center",
                    slot: 'jhnumber',
                    width: '130px'
                }, {
                    label: "手氬",
                    prop: "synumber",
                    align: "center",
                    slot: 'synumber',
                    width: '130px'
                }, {
                    label: "弯管",
                    prop: "wgnumber",
                    align: "center",
                    width: '130px'
                }, {
                    label: "手弯单R",
                    prop: "wgdrnumber",
                    align: "center",
                    slot: 'wgdrnumber',
                    width: '150px'
                }, {
                    label: "手弯双R",
                    prop: "wgsrnumber",
                    align: "center",
                    slot: 'wgsrnumber',
                    width: '150px'
                    // }, {
                    //     label: "装配",
                    //     prop: "gpnumber",
                    //     align: "center",
                }, {
                    label: "管屏",
                    prop: "gpnumber",
                    align: "center",
                    slot: 'gpnumber',
                    width: '130px'

                }, {
                    label: "热处理",
                    prop: "rclnumber",
                    align: "center",
                    slot: 'rclnumber',
                    width: '130px'
                }, {
                    label: "水压",
                    prop: "sysynumber",
                    align: "center",
                    slot: 'sysynumber',
                    width: '130px'
                }, {
                    label: "油包",
                    prop: "ybnumber",
                    align: "center",
                    slot: 'ybnumber',
                    width: '130px'
                },
            ],//表格头
            columns1: [
                // {
                //     label: "工序",
                //     prop: "momJobNumber",
                //     align: "center",
                //     width: '60px'
                // },
                // {
                //     label: "第一个月",
                //     prop: "momJobNumber",
                //     align: "center",
                // }, {
                //     label: "第二个月",
                //     prop: "momJobNumber",
                //     align: "center",
                // }, {
                //     label: "第三个月",
                //     prop: "momJobNumber",
                //     align: "center",
                // }, {
                //     label: "负载率",
                //     prop: "momJobNumber",
                //     align: "center",
                // },
            ],//表格头
            columns2: [
                // {
                //     label: "备料",
                //     prop: "momJobNumber",
                //     align: "center",
                //     width: '60px'
                // },
                // {
                //     label: " 组队焊",
                //     prop: "momJobNumber",
                //     align: "center",
                // }, {
                //     label: "弯管",
                //     prop: "momJobNumber",
                //     align: "center",
                // }, {
                //     label: "装配",
                //     prop: "momJobNumber",
                //     align: "center",
                // },
            ],//表格头
            tableData: [],
            tableData1: [],
            tableData2: [],
            Analysis: [],
            isPagination: {//分页
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            Selectdata: [],
            alltotaltonnage: 0,
            allheightclass: 0,
            alllowclass: 0,
        }
    },
    created() {
        //加载数据项目建模
        this.getmindata()

    },
    methods: {
        async cnjy() {
this.saveloding=true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/RollingPlan/checkCapacity', this.tableData)
            console.log(res)
            if (res.code == 5000) {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });

            } else {
                this.tableData1 = res.data.fznList
                this.tableData2 = res.data.znList
                
            }
            let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/RollingPlan/checkCapacityTableHander', this.tableData)

            this.columns1 = res1.data.map(item => {
                return { label: item.lm, prop: item.zd, align: 'center', with: '200px' }
            })
this.saveloding=false
        },
        changewg(row, type) {
            if (type == 0) {
                row.wgsrnumber = row.wgnumber - row.swdnumber
            } else {
                row.wgdrnumber = row.wgnumber - row.swsnumber
            }
            // console.log(row.swdnumber, row.wgnumber, row.swsnumber);
        },
        async save_click() {

            this.saveloding = true

            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/RollingPlan/handleSavePartPlanList', this.tableData)
            if (res.status != 500) {
                this.$message({
                    message: '保存成功',
                    type: 'success'

                });
                this.$emit('close_click')
                this.saveloding = false
                this.innerVisible1 = false

            } else {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
                this.saveloding = false
            }
        },
        init(table) {
            this.innerVisible1 = true
            this.tableData = table.partPlanList.map(item => {

                item.swdnumber = 0
                item.swsnumber = 0
                return item
            })
            this.Analysis = table.dwLook
            table.dwLook.map(item => {
                this.alltotaltonnage += Number(item.totaltonnage)
                this.allheightclass += Number(item.heightclass)
                this.alllowclass += Number(item.lowclass)
                console.log(item.lowclass, this.alllowclass);
            })

        },
        //加载数据
        async getmindata() {
            // this.loading = true
            // this.loading = false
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