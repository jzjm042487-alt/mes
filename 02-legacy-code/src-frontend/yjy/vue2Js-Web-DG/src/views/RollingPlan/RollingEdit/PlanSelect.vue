<template>
    <el-dialog top="30px" title="计划选择" :visible.sync="dialogVisible" width="85%" :before-close="handleClose">
        <!-- 搜索条件 -->
        <div style="height: 500px;">
            <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                <div>
                    <el-form-item label="开始时间">
                        <el-date-picker value-format="yyyy-MM" v-model="formInline.momtowerdatestr1" type="month"
                            placeholder="开始时间">
                        </el-date-picker>
                    </el-form-item>
                    <el-form-item label="结束时间">
                        <el-date-picker value-format="yyyy-MM" v-model="formInline.momtowerdatestr2" type="month"
                            placeholder="结束时间">
                        </el-date-picker>
                    </el-form-item>
                    <el-form-item label="原材料齐套">
                        <el-select clearable @change="search_click" v-model="formInline.momfullset">
                            <el-option label="未齐套" value="0">
                            </el-option>
                            <el-option label="齐套" value="1">
                            </el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item label="资料齐套">
                        <el-select clearable @change="search_click" v-model="formInline.mommaterial">
                            <el-option label="未齐套" value="0">
                            </el-option>
                            <el-option label="齐套" value="1">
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
            <VTable :height="'480px'" :isBorder="true" isType="selection" :loading="loading" :columns="columns"
                :table-data="tableData" @selection-change="handleSelectionChange">
                <!-- <template slot="option" slot-scope="{row}">
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                            style="margin-right:10px">编辑</button>
                    </template> -->
                <template slot="mommaterial" slot-scope="{row}">
                    <span>{{ row.mommaterial == 0 ? '未齐套' : '已齐套' }}</span>
                </template>
                <template slot="momfullset" slot-scope="{row}">
                    <span>{{ row.momfullset == 0 ? '未齐套' : '已齐套' }}</span>
                </template>
                <template slot="momareaid" slot-scope="{row}">
                    <el-select clearable v-model="row.momareaid" @change="momareanamechange(row)">
                        <el-option v-for="item in AreaList" :key="item.id" 
                            :label="item.momareaname" :value="item.id">
                        </el-option>
                    </el-select>
                </template>
                <template slot="scrollplandatestr" slot-scope="{row}">
                    <el-date-picker style="width: 150px;" v-model="row.scrollplandatestr" type="date" placeholder="选择日期">
                    </el-date-picker>
                </template>
                <template slot="jhyd" slot-scope="{row}">
                    <el-select @change="jhydchange(row)" v-model="row.jhyd">
                        <el-option label="当月" value="0">
                        </el-option>
                        <el-option label="次月" value="1">
                        </el-option>
                        <el-option label="次次月" value="2">
                        </el-option>
                    </el-select>
                </template>
            </VTable>


        </div>
        <span slot="footer" class="dialog-footer">
            <el-button class="btn  bgcolor" @click="select_click">确认</el-button>
            <el-button class="btn" @click="handleClose">取 消</el-button>
        </span>
        <TonnageView ref="TonnageView" @close_click="close_click" :SelectGetdata="SelectGetdata"></TonnageView>
        <!-- <el-dialog width="80%" title="吨位查看" top="50px" :visible.sync="innerVisible" append-to-body>
            <div >
                <div style="height: 400px;">
                  
                </div>
                <span slot="footer" class="dialog-footer" style="display: block;text-align: center;">
                    <el-button class="btn  bgcolor" @click="innerVisible1 = true">确认</el-button>
                    <el-button class="btn" @click="innerVisible = false">取消</el-button>
                </span>
            </div>

            <el-dialog width="75%" title="滚动计划分析" top="70px" :visible.sync="innerVisible1" append-to-body>
                <div style="height: 600px;">
                    <PlaningAnalysis></PlaningAnalysis>
                </div>
                <span slot="footer" class="dialog-footer">
                    <el-button class="btn  bgcolor" @click="Analysis_click">确认</el-button>
                    <el-button class="btn" @click="innerVisible1 = false">取消</el-button>
                </span>
            </el-dialog>
        </el-dialog> -->
    </el-dialog>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import TonnageView from './TonnageView.vue'
export default {
    components: {
        VTable,
        TonnageView,
    },
    data() {
        return {
            //查询条件
            formInline: {},//搜索的内容
            loading: false,//表格加载
            columns: [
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
                },
                {
                    label: "项目计划月度",
                    prop: "momprojectplan",
                    align: "center",
                    width: '200px'
                },
                {
                    label: "商品月度",
                    prop: "mommonthly",
                    align: "center",
                },
                {
                    label: "原材料齐套",
                    prop: "momfullset",
                    align: "center",
                    width: '100px',
                    slot: 'momfullset'
                }, {
                    label: "资料齐套",
                    prop: "mommaterial",
                    align: "center",
                    slot: 'mommaterial'
                }, {
                    label: "区域",
                    prop: "momareaid",
                    align: "center",
                    width: '150px',
                    slot: 'momareaid'
                }, {
                    label: "滚动月度",
                    prop: "",
                    align: "center",
                    width: '150px',
                    slot: 'jhyd'
                }, {
                    label: "滚动计划",
                    prop: "scrollplandatestr",
                    align: "center",
                    width: '200px',
                    slot: "scrollplandatestr"
                },
            ],//表格头
            tableData: [],
            AreaList: [],
            Selectdata: [],
            SelectGetdata: {},
            dialogVisible: false,
            innerVisible: false,
            innerVisible1: false,
        }
    },
    created() {
        //加载数据项目建模
        this.getmindata()

    },
    methods: {

        select_click() {
            let flag = this.Selectdata.length == 0 ? '未选择数据' : ''

            this.Selectdata.map(item => {
                if (!item.jhyd) {
                    flag = '计划月度'
                }
                if (!item.scrollplandatestr) {
                    flag = '滚动计划未填'
                }
                if (!item.momareaid) {
                    flag = '区域未选择'
                }

            })
            if (flag) {
                return this.$message({
                    message: flag,
                    type: 'warning'
                });
            }
            this.$refs.TonnageView.init(this.Selectdata)


        },
        jhydchange(row) {
            let Data = new Date().getDate()
            let Month = new Date().getMonth() + 1
            console.log(Month);
            let FullYear = new Date().getFullYear()
            if (row.jhyd == 1) {
                if (Month == 12) {
                    FullYear = FullYear + 1
                    Month = 1
                } else {
                    Month = Month + 1
                }

            } else if (row.jhyd == 2) {
                if (Month == 12) {
                    FullYear = FullYear + 1
                    Month = 2
                } else if (Month == 11) {
                    FullYear = FullYear + 1
                    Month = 1
                } else {
                    Month = Month + 2
                }
            }
            if (Month < 10) {
                Month = '0' + Month
            }
            if (Data < 10) {
                Data = '0' + Data
            }
            row.scrollplandatestr = FullYear + '-' + Month + '-' + Data
        },
        init() {
            this.dialogVisible = true
            this.getmindata()
        },
        momareanamechange(row) {
            this.AreaList.map(item => {
                if (item.id == row.momareaid) {
                row.momareaname=item.momareaname
               }
            })

        },
        handleClose() {
            this.formInline = {},//搜索的内容
                this.dialogVisible = false


        },
        //加载数据
        async getmindata() {
            this.loading = true

            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/RollingPlan/findPartPlanListXZ', { ...this.formInline })
            if (res.code == 200) {
                this.loading = false
                this.tableData = res.data
            } else {
                this.loading = false
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
            let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/RollingPlan/findAreaList', {})
            this.AreaList = res1.data
            this.loading = false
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
        Analysis_click() {
            this.dialogVisible = false
            this.innerVisible = false
            this.innerVisible1 = false

        },
        //搜索
        search_click() {
            this.getmindata()
        },
        close_click() {
            console.log('2112');
            this.handleClose()
            this.$emit('search_click')
        },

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
}</style>