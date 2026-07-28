<template>
    <div id="spmain">
        <el-container>
            <el-main>
                <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                    <div>
                        <el-form-item label="物料编码ID">
                            <el-input clearable placeholder="物料编码ID" style="width: 140px" @keyup.enter.native="search_click"
                                v-model="formInline.itemno"></el-input>
                        </el-form-item>

                        <el-form-item label="物料类型">
                            <el-select @change="search_click" style="width: 140px" clearable placeholder="物料类别" v-model="formInline.itemtype">
                                <el-option label="原材料" value="10">
                                </el-option>
                                <el-option label="管段" value="21">
                                </el-option>
                                <el-option label="管圈" value="22">
                                </el-option>
                            </el-select>
                        </el-form-item>
                          <el-form-item label="是否推送">
                            <el-select @change="search_click" style="width: 140px"  placeholder="是否推送" v-model="formInline.ispull">
                                <el-option label="未推送" value="0">
                                </el-option>
                                <el-option label="已推送" value="1">
                                </el-option>
                            </el-select>
                        </el-form-item>
                        <el-form-item label="工号">
                            <el-input clearable placeholder="工号" style="width: 140px" @keyup.enter.native="search_click"
                                v-model="formInline.jobnum"></el-input>
                        </el-form-item>
                        <el-form-item label="部件图号">
                            <el-input clearable placeholder="部件图号" style="width: 140px" @keyup.enter.native="search_click"
                                v-model="formInline.partdrawnum"></el-input>
                        </el-form-item>

                    </div>
                    <div>
                        <el-form-item>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="search_click">查询</button>
                        </el-form-item>
                        <!-- <el-form-item>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="dialogVisible = true">新增</button>
                        </el-form-item> -->
                        <el-form-item>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="adddata">数据生成</button>
                        </el-form-item>
                        <el-form-item>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="datapush">数据推送</button>
                        </el-form-item>
                    </div>
                </el-form>
                <div class="fx-b-c">
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>产品目录</h4>
                    </div>
                </div>
                <VTable :highlightCurrentRow="true" height="76vh" :isBorder="true" :loading="loading" :columns="columns"
                    :table-data="tableData" :isPagination="isPagination" @handlePageSize="handlePageSize"
                    @handlePageNumber="handlePageNumber">
                    <template slot="itemtype" slot-scope="{row}">
                        <span v-if="row.itemtype == 10">原材料</span>
                        <span v-if="row.itemtype == 21">管段</span>
                        <span v-if="row.itemtype == 22">管圈</span>
                    </template>
                    <template slot="flagprocessed" slot-scope="{row}">
                        <span v-if="row.flagprocessed == 0">否</span>
                        <span v-if="row.flagprocessed == 1">是</span>
                    </template>
                    <template slot="option" slot-scope="{row}">
                        <button class="btn  ERRbgcolor" style="margin-right: 10px;" @click="del_click(row)">删除</button>
                        <button class="btn  bgcolor" @click="edit_click(row)">修改</button>
                    </template>
                </VTable>
            </el-main>
        </el-container>
        <el-dialog title="产品目录维护" top="30px" :close-on-click-modal='false' :visible.sync="dialogVisible" width="80%" :before-close="handleClose">
           <div style="height: 70vh;overflow: hidden;">
               <el-row :gutter="20">
                <el-col :span="8">
                    <el-form size="mini" :model="modelform"  label-width="100px">
                        <el-form-item label="物料标识编码" prop="itemno">
                            <el-input clearable  v-model="modelform.itemno" style="width:70%"></el-input>
                        </el-form-item>
                        <el-form-item label="物料名称" prop="itemname">
                            <el-input clearable v-model="modelform.itemname" style="width:70%"></el-input>
                        </el-form-item>
                        <el-form-item label="物料类型" prop="itemtype">
                            <el-select clearable placeholder="物料类别" style="width:70%" v-model="modelform.itemtype">
                                <el-option label="原材料" :value='10'>
                                </el-option>
                                <el-option label="管段" :value='21'>
                                </el-option>
                                <el-option label="管圈" :value='22'>
                                </el-option>
                            </el-select>
                        </el-form-item>
                        <el-form-item label="材质" prop="mrl">
                            <el-input clearable style="width:70%"v-model="modelform.mrl"></el-input>
                        </el-form-item>
                        <el-form-item label="长度" prop="length">
                            <el-input-number controls-position="right" clearable style="width:70%"
                                v-model="modelform.length"></el-input-number>
                        </el-form-item>
                        <el-form-item label="外径" prop="externaldiameter">
                            <el-input-number controls-position="right" clearable style="width:70%"
                                v-model="modelform.externaldiameter"></el-input-number>
                        </el-form-item>
                        <el-form-item label="壁厚" prop="thickness">
                            <el-input-number controls-position="right" clearable style="width:70%"
                                v-model="modelform.thickness"></el-input-number>
                        </el-form-item>
                        <el-form-item label="重量" prop="weight">
                            <el-input-number controls-position="right" clearable style="width:70%"
                                v-model="modelform.weight"></el-input-number>
                        </el-form-item>
                        <el-form-item label="工号" prop="jobnum">
                            <el-input clearable style="width:70%" v-model="modelform.jobnum"></el-input>
                        </el-form-item>
                    </el-form></el-col>
                <el-col :span="8">
                     <el-form size="mini" :model="modelform" label-width="100px">
                        <el-form-item label="左倒角" prop="leftchamfer"> <el-input clearable style="width:70%"
                                v-model="modelform.leftchamfer"></el-input></el-form-item>
                        <el-form-item label="左内镗" prop="leftinsideboring"> <el-input clearable style="width:70%"
                                v-model="modelform.leftinsideboring"></el-input></el-form-item>
                        <el-form-item label="左缩口" prop="leftnecking"> <el-input clearable style="width:70%"
                                v-model="modelform.leftnecking"></el-input></el-form-item>
                        <el-form-item label="左磨光" prop="leftpolish"> <el-input clearable style="width:70%"
                                v-model="modelform.leftpolish"></el-input></el-form-item>
                        <el-form-item label="左焊口" prop="leftweld"> <el-input clearable style="width:70%"
                                v-model="modelform.leftweld"></el-input></el-form-item>
                        <el-form-item label="部件图号" prop="partdrawnum"> <el-input clearable style="width:70%"
                                v-model="modelform.partdrawnum"></el-input></el-form-item>
                        <el-form-item label="零件图号" prop="drawingnum"> <el-input clearable style="width:70%"
                                v-model="modelform.drawingnum"></el-input></el-form-item>
                        <el-form-item label="备注" prop="remark">
                            <el-input type="textarea" :rows="2" clearable style="width:70%"
                                v-model="modelform.remark"></el-input></el-form-item>
                    </el-form></el-col>
                <el-col :span="8"> 
                    <el-form size="mini" :model="modelform" label-width="100px">
                        <el-form-item label="右倒角" prop="rightchamfer"> <el-input clearable style="width:70%"
                                v-model="modelform.rightchamfer"></el-input></el-form-item>
                        <el-form-item label="右内镗" prop="rightlnsideboring"> <el-input clearable style="width:70%"
                                v-model="modelform.rightlnsideboring"></el-input></el-form-item>
                        <el-form-item label="右缩口" prop="rightnecking"> <el-input clearable style="width:70%"
                                v-model="modelform.rightnecking"></el-input></el-form-item>
                        <el-form-item label="右磨光" prop="rightpolish"> <el-input clearable style="width:70%"
                                v-model="modelform.rightpolish"></el-input></el-form-item>
                        <el-form-item label="右焊口" prop="rightweld"> <el-input clearable style="width:70%"
                                v-model="modelform.rightweld"></el-input></el-form-item>
                        <el-form-item label="是否已加工" prop="flagprocessed">
                            <el-radio-group v-model="modelform.flagprocessed">
                                <el-radio :label="0">否</el-radio>
                                <el-radio :label="1">是</el-radio>
                            </el-radio-group></el-form-item>
                    </el-form></el-col>
            </el-row>
           </div>
            <span slot="footer" class="dialog-footer">
                <el-button class="btn" @click="handleClose">取 消</el-button>
                <el-button class="btn  bgcolor" @click="save_click" :loading="loading1">保存</el-button>
            </span>
        </el-dialog>
    </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
    components: {
        VTable,
    },
    data() {
        return {
            isPagination: {//分页
                pageNumber: 1,
                pageSize: 15,
                pageSizeOptions: [15, 25, 35, 50, 100],
                total: 0,
            },
            formInline: {
                ispull:'0',
                itemno: "",
                itemtype: "",
                jobnum: "", partdrawnum: "",
            },
            loading: false,
            loading1: false,
            tableData: [],
            columns: [
                {
                    label: "物料标识编码",
                    prop: "itemno",
                    align: "center",
                    width: '160px',
                },
                {
                    label: "物料名称",
                    prop: "itemname",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "物料类型",
                    prop: "itemtype",
                    align: "center",
                    width: '110px',
                    slot: 'itemtype'
                },
                {
                    label: "材质",
                    prop: "mrl",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "长度",
                    prop: "length",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "外径",
                    prop: "externaldiameter",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "壁厚",
                    prop: "thickness",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "重量",
                    prop: "weight",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "工号",
                    prop: "jobnum",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "部件图号",
                    prop: "partdrawnum",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "零件图号",
                    prop: "drawingnum",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "是否已加工",
                    prop: "flagprocessed",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "备注",
                    prop: "remark",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "左倒角",
                    prop: "leftchamfer",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "左内镗",
                    prop: "leftinsideboring",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "左缩口",
                    prop: "leftnecking",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "左磨光",
                    prop: "leftpolish",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "左焊口",
                    prop: "leftweld",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "右倒角",
                    prop: "rightchamfer",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "右内镗",
                    prop: "rightlnsideboring",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "右缩口",
                    prop: "rightnecking",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "右磨光",
                    prop: "rightpolish",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "右焊口",
                    prop: "rightweld",
                    align: "center",
                    width: '110px',
                },
                {
                    label: "操作",
                    prop: "",
                    align: "center",
                    width: '150px',
                    slot: "option",
                    fixed: 'right'
                },
            ],
            //产品弹框
            dialogVisible: false,
            modelform: {},
        }
    },
    created() {
        this.getmiandata()
    },
    methods: {
        async del_click(row) {
            this.loading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/productCatalog/deleteProductCatalog', { id: row.id })
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'

                });
                this.loading = false
                this.search_click()
            } else {
                this.loading = false
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
        },
        async adddata() {
            let loading=this.$loading({text:'数据生成中'})
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/productCatalog/insertProductCatalogData',)
            loading.close()
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'

                });
                this.loading = false
                this.search_click()
            } else {
                this.loading = false
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }

        },
        //数据推送
        async datapush() {
            let loading=this.$loading({text:'数据推送中'})
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/productCatalog/102dataPush')
            loading.close()
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'
                })
            } else {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
        },
        async save_click() {
            this.loading1 = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/productCatalog/saveProductCatalog', {
                ...this.modelform
            })
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'

                });
                this.handleClose()
                this.search_click()
            } else {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
            this.loading1 = false
        },
        edit_click(row) {
            this.modelform = JSON.parse(JSON.stringify(row))
            if (this.modelform.itemtype == 0) {
                this.modelform.itemtype = ''
            }
            this.dialogVisible = true
        },
        handleClose() {
            this.dialogVisible = false
            this.modelform = {}

        },
        async getmiandata() {
            // 调用参数封装方法
            this.loading = true
            this.tableDataGP = []
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/productCatalog/102queryProductCatalog', {
                ...this.formInline,
                pageNumber: this.isPagination.pageNumber,
                pageSize: this.isPagination.pageSize,

            })
            this.tableData = res.data.productCatalogDao
            this.isPagination.total = res.data.total
            this.loading = false

        },
        // 查询
        search_click() {
            this.isPagination.pageNumber = 1;
            this.getmiandata()
        },
        // 一页显示条数
        handlePageSize(e) {
            this.isPagination.pageSize = e;
             this.search_click()
        },
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.getmiandata()
        },
    }
}
</script>
<style>
#spmain {
    padding: 10px
}

.MainHeader {
    display: flex;
    justify-content: space-between
}
</style>