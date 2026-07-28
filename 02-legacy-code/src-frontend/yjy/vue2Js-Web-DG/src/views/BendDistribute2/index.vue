<template>
    <div id="spmain">
        <el-container>
            <el-main>
                <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                    <div>
                        <el-form-item label="下发日期">
                           <el-date-picker value-format="yyyy-MM-dd" v-model="formInline.momproschedultime"
                                type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期">
                            </el-date-picker>
                        </el-form-item>
                        <el-form-item label="下发人">
                            <el-input clearable placeholder="下发人" style="width: 140px" @keyup.enter.native="search_click"
                                v-model="formInline.momproschedulper"></el-input>
                        </el-form-item>
                        <!-- <el-form-item label="下发状态">
                            
                            <el-select clearable placeholder="下发状态" v-model="formInline.momby5">
                                <el-option label="成功" value="1">
                                </el-option>
                                <el-option label="失败" value="0">
                                </el-option>
                            </el-select>
                        </el-form-item> -->
                    </div>
                    <div>
                        <!-- <router-link to="/FixedWelding">taas</router-link> -->
                        <el-form-item>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="search_click">筛选</button>
                        </el-form-item>
                        <el-form-item> <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="xf_click">下发</button>
                        </el-form-item>
                        <el-form-item>
                        </el-form-item>
                    </div>
                </el-form>
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>7跨弯管计划下发记录</h4>
                </div>
                <VTable :height="'550px'" :isBorder="true" isType="selection" :loading="loading" :columns="columns" :table-data="tableData"
                    :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
                    @selection-change="handleSelectionChange">
                    <template slot="momproschedultime" slot-scope="{row,index}">
                {{ formatdata1(row.momproschedultime) }}
            </template>
                    <template slot="momproschedultimeDate" slot-scope="{row,index}">
                {{ formatdata(row.momproschedultime) }}
            </template>
                    <template slot="momby5" slot-scope="{row,index}">
                {{ row.momby5==0?'失败':'成功' }}
            </template>
                    <template slot="option" slot-scope="{row,index}">
                        <button class="btn  bgcolor" style="margin-right: 10px;" @click.stop="cx_click(row, 1)"
                            v-preventReClick icon="el-icon-search">请求参数</button>
                        <button class="btn  bgcolor" @click.stop="cx_click(row, 2)" v-preventReClick
                            icon="el-icon-search">返回结果</button>
                    </template>
                </VTable>
            </el-main>
        </el-container>
        <el-dialog :title="title" :visible.sync="dialogTableVisible" :before-close="handleClose">
            <div style="height: 600px;overflow:scroll;">
                
                 <button class="btn  bgcolor" @click.stop="copyText" v-preventReClick
                            icon="el-icon-search">复制</button>
            <json-viewer v-loading="loadingjson" :value="findPartSchedulingParamterAndResult" :expand-depth=3>
            </json-viewer></div>

        </el-dialog>
        <wgxf ref="wgxf" @search_click="search_click"></wgxf>
    </div>
</template>
<script>
import moment from 'moment';
import JsonViewer from 'vue-json-viewer'
import VTable from "@/components/Table_Component/Table_Component.vue";
import wgxf from './wgxf'
export default {
    components: {
        JsonViewer,
        VTable,
        wgxf
    },
    data() {
        return {
            title:'',
            formInline: { momproschedultime: [], },//搜索的内容
            loading: false,//表格加载
            loadingjson: false,//表格加载
            columns: [
            // {
            //         label: "下发状态",
            //         prop: "momby5",
            //         align: "center",
            //         slot:'momby5'
            //     },
                {
                    label: "部件零件信息",
                    prop: "momby2",
                    align: "center",
                    width:'550px'
                },
                // {
                //     label: "部件图号",
                //     prop: "mompartsdrawingnumber",
                //     align: "center",
                // },
                // {
                //     label: "零件图号",
                //     prop: "momcomponentdrawingno",
                //     align: "center",
                // },
                {
                    label: "下发日期",
                    prop: "momproschedultime",
                    align: "center",
                    slot: "momproschedultimeDate",
                },
                {
                    label: "下发人",
                    prop: "momproschedulper",
                    align: "center",
                },
                {
                    label: "下发时间",
                    prop: "momproschedultime",
                    slot: "momproschedultime",
                    align: "center",
                },
                {
                    label: "操作",
                    prop: "option",
                    align: "center",
                    slot: "option",
                    width:"250px"
                },
            ],//表格头
            tableData: [],//表格数据
            isPagination: {//分页
                pageNumber: 1,
                pageSize: 10,
                pageSizeOptions: [10, 20, 30, 50, 100],
                total: 0,
            },
            Selectdata: [],
            dialogTableVisible: false,
            findPartSchedulingParamterAndResult: '',
        }
    },
    created() {
        this.getmindata()
    },
    methods: {
       // 复制
       copyText() {
            let data = JSON.stringify(this.findPartSchedulingParamterAndResult)
            if (!data) {
                return this.$message.error('无复制数据')
            }
            console.log(navigator.clipboard, window.isSecureContext);
            if (navigator.clipboard && window.isSecureContext) {
                navigator.clipboard.writeText(data).then(() => {
                    this.$message.success('复制成功')
                }).catch((error) => {
                    this.$message.error('复制失败')
                })
            } else {
                // 创建text area
                let textArea = document.createElement("textarea");
                textArea.value = data;
                // 使text area不在viewport，同时设置不可见
                textArea.style.position = "absolute";
                textArea.style.opacity = 0;
                textArea.style.left = "-999999px";
                textArea.style.top = "-999999px";
                document.body.appendChild(textArea);
                textArea.focus();
                textArea.select();
                return new Promise((res, rej) => {
                    // 执行复制命令并移除文本框
                    document.execCommand('copy') ? res() : rej();
                    textArea.remove();
                    this.$message.success('复制成功')
                });
            }

        },
        handleClose() {
            this.dialogTableVisible = false
        },
        //格式化时间
        formatdata(value) {
            let date = moment(value).format('YYYY-MM-DD')
            return date
        },
        //格式化时间
        formatdata1(value) {
            if (value) {
                let date = moment(value).format('YYYY-MM-DD HH:mm:ss ')
                return date
            } else {
                return ''
            }

        },
        async getmindata() {
            let urlapi = "?limitlength=" + this.isPagination.pageSize + "&startpage=" + this.isPagination.pageNumber
            
            this.loading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/findBendingPlanSchedulingJL' + "/" + this.isPagination.pageSize + "/" + this.isPagination.pageNumber, {
                momproschedultimestar: this.formInline.momproschedultime ? this.formInline.momproschedultime[0] : '',
                momproschedultimeend: this.formInline.momproschedultime ? this.formInline.momproschedultime[1] : '',
                momproschedulper: this.formInline.momproschedulper,
                // momby5: this.formInline.momby5,
       
            })

            this.tableData = res.data
            this.isPagination.total = res.totality
            this.loading = false
        },
        //下发
        xf_click() {
            this.$refs.wgxf.init()
        },
        //查询
        async cx_click(row, type) {
            this.dialogTableVisible = true
            this.loadingjson = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/findBendingPlanSchedulingParamterAndResult', {
                id: row.id,
                paramtype: type
            })
            if (type == 1) {
                this.title='请求参数'
            }else{
                this.title='返回结果'
            }
            this.findPartSchedulingParamterAndResult = res.data
            this.loadingjson = false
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
            console.log("页码", e);
            this.isPagination.pageNumber = e;
        },
        // 一页显示条数
        handlePageSize(e) {
            console.log("一页显示条数", e);
            this.isPagination.pageSize = e;
            this.getmindata()
        },
        search_click() {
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