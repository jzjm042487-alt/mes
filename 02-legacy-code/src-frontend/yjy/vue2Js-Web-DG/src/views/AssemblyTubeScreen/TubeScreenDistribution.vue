<template>
    <el-dialog top="30px" title="管屏分配" center :visible.sync="dialogVisible" width="90%" :before-close="handleClose">

        <el-container v-loading="xfloading">
            <el-main><el-form size="mini" :inline="true" :model="formInline" class="">
                    <!-- <el-form-item label="部件类型">
                        <el-select clearable placeholder="部件类型" v-model="formInline.parttypeid"
                            @change="PartTypechange('formInline', 'formInline')">
                            <el-option v-for="item in PartTypeList" :label="item.momgrade" :value="item.id" :key="item.id">
                            </el-option>
                        </el-select>
                    </el-form-item> -->
                    <!-- <el-form-item label="管屏类型">
                        <el-select :disabled="!formInline.parttypeid" clearable placeholder=""
                            v-model="formInline.tubepanel">
                            <el-option v-for="item in formInline.TubePanelList" :label="item.momnotes" :value="item.id" :key="item.id">
                            </el-option>
                        </el-select>
                    </el-form-item> -->
                    <!-- <el-form-item label="班组">
                        <el-select clearable placeholder="班组" v-model="formInline.workgroupid">
                            <el-option v-for="item in BzList" :label="item.momteamname" :value="item.id">
                            </el-option>
                        </el-select>
                    </el-form-item> -->
                    <el-form-item label="管屏等级">
                        <el-select clearable placeholder="管屏等级" v-model="formInline.tubepanellv">
                            <el-option v-for="item in PanelGradeList" :label="item.momtemplatename" :value="item.id" :key="item.id">
                            </el-option>
                        </el-select>
                    </el-form-item>
                    <el-form-item label="计划日期">
                        <el-date-picker style="width: 150px;" v-model="formInline.begindate" type="date" placeholder="选择日期">
                        </el-date-picker>
                    </el-form-item>
                    <el-form-item>
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="Some_edit">批量修改</button>
                    </el-form-item>
                    <el-form-item>
                        <button class="btn  bgcolor" :loading="xfloading" v-preventReClick icon="el-icon-search" @click="XF_click('1')">下发任务</button>
                 </el-form-item>
                    <el-form-item>
                        <button class="btn "  :loading="xfloading" v-preventReClick icon="el-icon-search"  @click="XF_click('2')">重新生成</button>

                    </el-form-item>
                </el-form>
                <VTable :height="'300px'" :isBorder="true" isType="selection" :columns="columns" :table-data="tableData"
                    @selection-change="handleSelectionChange" @row-click="handleRowClick">
                    <template slot="productionstatus" slot-scope="{row,index}">
                        <span v-if="row.productionstatus == 0">未开始</span>
                        <span v-if="row.productionstatus == 1">生产中</span>
                        <span v-if="row.productionstatus == 2">已完成</span>
                    </template>
                    <template slot="parttypeid" slot-scope="{row,index}">
                        <el-select disabled clearable placeholder="部件类型" v-model="row.parttypeid"
                            @change="PartTypechange(row, index)">
                            <el-option v-for="item in PartTypeList" :label="item.momgrade" :value="item.id" :key="item.id"> 
                            </el-option>
                        </el-select>
                    </template>
                    <template slot="begindateda" slot-scope="{row,index}">
                        <span>{{ row.begindateda.substr(0, row.begindateda.lastIndexOf('-')) }}</span>
                    </template>
                    <template slot="tubepanel" slot-scope="{row}">
                        <el-select :disabled="!row.parttypeid" clearable placeholder="" v-model="row.tubepanel">
                            <el-option v-for="item in row.TubePanelList" :label="item.momnotes" :value="item.id" :key="item.id">
                            </el-option>
                        </el-select>
                    </template>
                    <!-- <template slot="workgroupid" slot-scope="{row}">
                        <el-select clearable placeholder="班组" v-model="row.workgroupid">
                            <el-option v-for="item in BzList" :label="item.momteamname" :value="item.id">
                            </el-option>
                        </el-select>
                    </template> -->
                    <template slot="tubepanellv" slot-scope="{row}">
                        <el-select @change="tubepanellvchange(row)" clearable placeholder="管屏等级" v-model="row.tubepanellv">
                            <el-option v-for="item in PanelGradeList" :label="item.momtemplatename" :value="item.id" :key="item.id">
                            </el-option>
                        </el-select>
                    </template>
                    <template slot="begindate" slot-scope="{row}">
                        <el-date-picker style="width: 150px;" format="yyyy-MM-dd" v-model="row.begindate" type="date" placeholder="选择日期">
                        </el-date-picker>
                    </template>
                </VTable>
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>管屏工序明细</h4>
                </div>
                <el-row :gutter="20" style="height: 250px;overflow: scroll;">
                    <el-col :span="24">

                        <VTable :clickRowSelcect="false" :selectIDfalg="true" :isBorder="true" :loading="loading"
                            :columns="columns1" :table-data="tableData1">

                        </VTable>
                    </el-col>
                    <!-- <el-col :span="12">
                        <div class="fx" style="align-items: baseline;">
                            <span class="f-title-icon f-text-orna-manage">
                                <i class="f-icon f-icon-page-title-administer"></i>
                            </span>
                            <h4>派工单列表</h4>
                        </div>
                        <VTable :isBorder="true" :height="'200px'" :loading="loading" :columns="columns2"
                            :table-data="tableData2">
                            <template slot="productionstatus" slot-scope="{row,index}">
                                <span v-if="row.productionstatus == 0">未开始</span>
                                <span v-if="row.productionstatus == 1">生产中</span>
                                <span v-if="row.productionstatus == 2">已完成</span>
                            </template>
                            <template slot="finishednum" slot-scope="{row,index}">
                                {{ row.finishednum }}
                            </template>
                        </VTable>
                    </el-col> -->
                </el-row>
            </el-main>
        </el-container>
        <span slot="footer" class="dialog-footer">

        </span>
    </el-dialog>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import moment from 'moment';
export default {

    components: {
        moment,
        VTable,
    },
    data() {
        return {
            tableData2: [],
            formInline: { parttypeid: '', tubepanel: '',begindate:'', tubepanellv: '', TubePanelList: [] },
            dialogVisible: false,
            xfloading: false,
            columns: [{
                label: "项目名称",
                prop: "momprojectname",
                align: "center",
                width: '160px'
            },
            {
                label: "工号",
                prop: "momjobnumber",
                align: "center",
                width: '120px'
            },
            {
                label: "部件图号",
                prop: "mompartsdrawingnumber",
                align: "center",
                width: '130px'
            },
            {
                label: "零件图号",
                prop: "drawing",
                align: "center",
                width: '150px'
            },
            {
                label: "生产月份",
                prop: "begindateda",
                align: "center",
                slot: 'begindateda',

            },
            {
                label: "状态",
                prop: "productionstatus",
                align: "center",
                slot: 'productionstatus'
            },      {
                label: "班组",
                prop: "momteamname",
                align: "center",
                width: '150px',
                // slot: 'workgroupid'
            },
            {
                label: "部件类型",
                prop: "parttypeid",
                align: "center",
                width: '150px',
                slot:'parttypeid'
            },
            {
                label: "管屏等级",
                prop: "tubepanellv",
                align: "center",
                width: '150px',
                slot: "tubepanellv"
            },
            {
                label: "计划完成时间",
                prop: "begindate",
                align: "center",
                width: '180px',
                slot: 'begindate',
            },

            ],
            loading: false,
            tableData: [],
            tableData1: [],
            columns1: [
                // {
                //     label: "工序编号",
                //     prop: "momprocesscode",
                //     align: "center",
                // },
                // {
                //     label: "工序名称",
                //     prop: "momprocessname",
                //     align: "center",
                // },
                // {
                //     label: "工序占比",
                //     prop: "momjobproportion",
                //     align: "center",
                // },
            ],
            columns2: [
                {
                    label: "工序序号",
                    prop: "processserialnumber",
                    align: "center",
                },
                {
                    label: "工序编号",
                    prop: "processno",
                    align: "center",
                },
                {
                    label: "工序名称",
                    prop: "processname",
                    align: "center",
                },
                {
                    label: "工序内容",
                    prop: "processcontent",
                    align: "center",
                },
                {
                    label: "派工单状态",
                    prop: "productionstatus",
                    align: "center",
                    slot: "productionstatus"
                },
                {
                    label: "生成数量",
                    prop: "qty",
                    align: "center",
                },
                {
                    label: "完成数量",
                    prop: "finishednum",
                    align: "center",
                    slot: 'finishednum'
                },
            ],
            PanelGradeList: [],//管屏等级
            PartTypeList: [],//部件类型
            BzList: [],//班组
            Selectdata: [],//勾选数据

        }
    },
    methods: {
        tubepanellvchange(row) {
            if (this.tableData1.length == 0) {
                return
            }
            this.PanelGradeList.map(item => {
                if (item.id == row.tubepanellv) {
                    row['momtemplatename'] = item.momtemplatename
                }
            })
            let delindex = null//指定删除的数据需要加到最上面
            let additem = {}//指定添加
            if (row.momtemplatename) {
                this.tableData1.map((item, index) => {
                    if (item.gpdj == row.momtemplatename) {
                        delindex = index
                        additem = item

                    }
                })
                this.tableData1.splice(delindex, 1)
                this.tableData1.unshift(additem)

            }

        },
        async XF_click(type) {
            //校验必填
            // saveComponentBatchorde
            //校验部件号和部件类型相同
            let err = ''
            let arr = this.tableData.map(item => {
                if (!item.parttypeid) {
                    err = '部件类型未选择'
                } else if (!item.tubepanellv) {
                    err = '管屏等级未选择'
                } else if (!item.begindate) {
                    err = '日期未选择'
                }
                return {
                    parttypeid: item.parttypeid,
                    mompartsdrawingnumber: item.mompartsdrawingnumber
                }
            })
            if (err) {
                return this.$message({
                    message: err,
                    type: 'warning'
                });
            }
            if (this.tableData.length != 1) {//如果只有一条数据则不用校验填写不一致
                const d = await [...new Set(arr.map(t => JSON.stringify(t)))].map(s => JSON.parse(s))//去重
                if (arr.length == d.length) {//判断去重的数据和现在的数据是否一直，如果长度相同说明填写的数据不相同
                    return this.$message({
                        message: '同部件号下部件类型不相同',
                        type: 'warning'
                    });
                }
            }
            if (type == '1') {
                this.saveComponentBatchorde()
            } else {
                this.getsaveather()
            }          
        },
    
        async generate_function(){
            const loading = this.$loading({
                    lock: true,
                    text: "正在生成在制品...",
                    spinner: "el-icon-loading",
                });
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/generateWebZzp',this.tableData)
            loading.close();
            this.xfloading=false
            if(res.code==200){
                this.dialogVisible=false
                this.$message({  message: '生成在制品成功！',type: 'success'})
                setTimeout(() => {
                    this.$emit('search_click')
                }, 300);
                // this.getdata();   //操作完成 刷新接口
                // this.search_clickmain()
            }else{
                this.$message({  message: res.msg,type: 'error'})
            }
        },
        async saveComponentBatchorde() {
            const loading = this.$loading({
                    lock: true,
                    text: "正在下发...",
                    spinner: "el-icon-loading",
                });
            let data = this.tableData.map(item => {
                return {
                    id: item.id,
                    parttypeid: item.parttypeid,
                    // tubepanel: item.tubepanel,
                    workgroupid: item.workgroupid,
                    tubepanellv: item.tubepanellv,
                    begindate: new Date(item.begindate),
                     partorderplanid:item.partorderplanid,
                }
            })
            this.xfloading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/saveComponentBatchOrder', data)
            loading.close();
            if (res.code == 200) {
                setTimeout(() => {
                    this.generate_function()
                }, 200);
                // this.getsaveather(data)
            } else {
                this.xfloading=false
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
        },
        async getsaveather() {
            let data = this.tableData.map(item => {
                return {
                    id: item.id,
                    parttypeid: item.parttypeid,
                    // tubepanel: item.tubepanel,
                    workgroupid: item.workgroupid,
                    tubepanellv: item.tubepanellv,
                    begindate: new Date(item.begindate),
                    partorderplanid:item.partorderplanid,
                }
            })
            this.xfloading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/saveComponentBatchOrder1', data)
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'
                });
                this.$emit('search_click')
                this.xfloading=false
            } else {
                this.xfloading=false
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
        },
        // 获取选中的ids
        handleSelectionChange(e) {
            this.Selectdata = e
        },
        async handleRowClick(row) {
            this.loading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/findGpDjAndGxZbList', {
            })
            this.tableData1 = res.data.tableData
            this.PanelGradeList.map(item => {
                if (item.id == row.tubepanellv) {
                    row['momtemplatename'] = item.momtemplatename
                }
            })
            this.columns1 = res.data.tableHand.map(item => {
                return {
                    label: item.lm,
                    prop: item.zd,
                    align: "center",
                }
            })
            let delindex = null//指定删除的数据需要加到最上面
            let additem = {}//指定添加
            if (row.momtemplatename) {
                this.tableData1.map((item, index) => {
                    if (item.gpdj == row.momtemplatename) {
                        delindex = index
                        additem = item
                    }
                })
                this.tableData1.splice(delindex, 1)
                this.tableData1.unshift(additem)
            }
            this.loading = false
        },
        Some_edit() {
            if (this.Selectdata.length == 0) {
                return this.$message({
                    message: '未勾选修改的数据',
                    type: 'warning'
                });
            }
            this.Selectdata = this.Selectdata.map(item => {
                item.tubepanellv = this.formInline.tubepanellv?this.formInline.tubepanellv: item.tubepanellv
                // item.workgroupid = this.formInline.workgroupid
                item.tubepanel = this.formInline.tubepanel?this.formInline.tubepanel: item.tubepanel
                item.parttypeid = this.formInline.parttypeid?this.formInline.parttypeid: item.parttypeid
                item.TubePanelList = this.formInline.TubePanelList?this.formInline.TubePanelList: item.TubePanelList
                item.begindate = this.formInline.begindate?this.formInline.begindate: item.begindate

                return item
            })
            this.tableData1 = []
        },
        handleClose() {
            this.dialogVisible = false
            this.tableData1 = []
            this.columns1= []
        },
        init(data) {
            this.tableData = JSON.parse(JSON.stringify(data))
            let date = moment(new Date()).format('YYYY')
            let date1 = moment(new Date()).format('MM')
            let date2 = moment(new Date()).format('DD')
            if (date2 > 25) {
                date1=Number(date1) +1
          }
            
            this.tableData.map(async (item, index) => {
              item.begindateda = item.enddate;
                item.begindate=date+'-'+date1+'-25'
                if (item.parttypeid) {
                    let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryTubePanelListByPartTypeID', {
                        id: item.parttypeid
                    })
                    this.tableData[index].TubePanelList = res.data
                }
            })
            this.formInline = { parttypeid: '',begindate:'', tubepanel: '', workgroupid: '', tubepanellv: '', TubePanelList: [] },
                this.dialogVisible = true
                this.listdata()
                this.getbzdata()
        },
        async PartTypechange(row, index) {
            if (row == 'formInline') {
                this.formInline.tubepanel = ''
                this.formInline.TubePanelList = []
                let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryTubePanelListByPartTypeID', {
                    id: this.formInline.parttypeid
                })
                this.formInline.TubePanelList = res.data
            } else {
                // TubePanelList:[],//管屏类型
                row.TubePanelList = []
                row.tubepanel = ''
                let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryTubePanelListByPartTypeID', {
                    id: row.parttypeid
                })
                this.tableData[index].TubePanelList = res.data
                this.$set(this.tableData, index, this.tableData[index])
            }

        }
        ,
        async listdata() {//获取下拉数据
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryPanelGradeList', {//管屏等级
            })
            this.PanelGradeList = res.data
            let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryPartTypeList', {//部件类型
            })
            this.PartTypeList = res1.data
        },
        async getbzdata() {//班组
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/queryBzList', {
            })
            this.BzList = res.data
        },
    }
}
</script>
