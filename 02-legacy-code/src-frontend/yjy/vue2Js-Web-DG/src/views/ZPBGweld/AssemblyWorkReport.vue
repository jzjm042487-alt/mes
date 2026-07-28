
<template>
    <div id="dialogjhedit">
        
        <el-dialog title="装配报工-焊接" top="30px" :visible.sync="dialogVisible" width="95%"  :close-on-click-modal="false" :before-close="handleClose">
            <el-form size="mini" :inline="true" style="margin-left: 10px;">
                <el-form-item label="工号:">
                    {{ form.componentOrderId.componentOrderId_jobNumber }}
                </el-form-item>
                <el-form-item label="部件图号:">
                    {{ form.componentOrderId.componentOrderId_partsDrawingNumber }}
                </el-form-item>
                <el-form-item label="零件图号:">
                    {{ form.componentOrderId.componentOrderId_componentDrawingNumber }}
                </el-form-item>
                <el-form-item label="零件名称:">
                </el-form-item>
                <el-form-item label="派工量:">
                    {{ form.dailyDischargeNum }}
                </el-form-item>
                <el-form-item label="完成量:">
                    {{ form.reportNum }}
                </el-form-item>
            </el-form>
            <el-divider></el-divider>

            <el-row :gutter="20" v-loading="loading">
                <el-col :span="8">
                    <div class="fx-b-c">
                        <div class="fx" style="align-items: baseline;">
                            <span class="f-title-icon f-text-orna-manage">
                                <i class="f-icon f-icon-page-title-administer"></i>
                            </span>
                            <h4>工序选择</h4>
                        </div>
                    </div>
                    <el-divider></el-divider>
                    管屏选择： <el-select placeholder="管屏选择" filterable  v-model="tubePanels" @change="changetubePanels">
                        <el-option v-for="item in tubePanelslist" :label="item.batchNo" :key="item.id" :value="item.id">
                        </el-option>
                    </el-select>

                    <div style="margin-top: 10px;">
                        <VTable :isBorder="true" :height="'200px'" :handleRow="true" :Singlerow="true" isType="selection"  :highlightCurrentRow="true" :loading="loading1"
                            @row-click="row_clickChange" @selection-change="handleSelectionChange" :columns="columnsassemblyprocesspage"
                            :table-data="assemblyprocesspagetable">
                            <template slot="hasFinishReport" slot-scope="{row}">
                                {{ row.hasFinishReport == 1 ? '是' : '否' }}
                            </template>
                        </VTable>
                    </div>
                    <el-divider></el-divider>
                    <div class="fx-b-c">
                        <div class="fx" style="align-items: baseline;">
                            <span class="f-title-icon f-text-orna-manage">
                                <i class="f-icon f-icon-page-title-administer"></i>
                            </span>
                            <h4>小组选择</h4>
                        </div>
                        <el-select style="width: 70%"  @change="group_change" v-model="groupid" size="mini"  placeholder="小组选择">
                                <el-option
                                v-for="(item,index) in groupdata"
                                :key="index"
                                :label="item.teamName"
                                :value="item.teamId">
                                </el-option>
                        </el-select>
                        <!-- <button @click="addperson" class="btn  bgcolor" v-preventReClick icon="el-icon-search">新增</button> -->

                    </div>
                    <el-divider></el-divider>
                    <VTable :isBorder="true" :height="'230px'" :columns="columnsRYPP" :table-data="tableDataRYPP">
                        <template slot="action" slot-scope="scope">
                            <button @click="tableDataRYPPdel(scope)" class="btn bgcolor" v-preventReClick icon="el-icon-search">删除</button>
                        </template>
                    </VTable>
                </el-col>
                <el-col :span="10">


                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>物料消耗</h4>
                    </div>
                    <el-divider></el-divider>
                    <VTable :isBorder="true" :columns="columnsSLQK" :height="'260px'" :table-data="tableDataSLQK"
                        :loading="loading2">
                        <template slot="option" slot-scope="{row}">
                            <!-- <button  class="btn  bgcolor" :disabled="row.hasMatch!==0" v-preventReClick icon="el-icon-search" @click="TK_click">退库{{ row.hasMatch }}</button> -->
                            <el-button type="success" size="mini" v-if="row.hasMatch == 1"
                                @click="TK_click(row)">退库</el-button>
                            <el-button type="success" size="mini" disabled v-if="row.hasMatch == 0">退库</el-button>
                        </template>
                        <template slot="hasBend" slot-scope="{row}">
                            {{ row.hasBend == 0 ? '否' : '是' }}
                        </template>
                        <template slot="hasMatch" slot-scope="{row}">
                            {{ row.hasMatch == 0 ? '否' : '是' }}
                        </template>
                    </VTable>
                    <div class="fx-b-c">
                        <div class="fx" style="align-items: baseline;">
                            <span class="f-title-icon f-text-orna-manage">
                                <i class="f-icon f-icon-page-title-administer"></i>
                            </span>
                            <h4>扫码上料</h4>
                        </div>
                    </div>
                    <el-divider></el-divider>
                    管图条码：<el-select placeholder="管图条码" @change="select_click" filterable v-model="momTubeCoilTopCode">
                        <el-option v-for="(item,index) in scanCodeslist" :label="item.label" :key="index"
                            :value="item.value">
                        </el-option>
                    </el-select>
                    <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="sm_click">确认</button>
                    <div style="margin-top: 10px; height: 200px;overflow: scroll;" v-loading="loading3">
                        <el-card class="box-card" v-if="smdata.momPartDrawingNumber">
                            <div>零件图号:{{ smdata.momPartDrawingNumber }}</div>
                            <div>拼法预览:{{ smdata.momScreenSplicingForm }}</div>
                            <div>NO号:{{ smdata.momBatchNo }}</div>
                            <div>机焊时间:{{ formatdata(smdata.jhTime) }}</div>
                            <div>弯管时间:{{ formatdata(smdata.wgTime) }}</div>
                        </el-card>
                    </div>


                </el-col>
                <el-col :span="6">

                    <div class="fx-b-c">
                        <div class="fx" style="align-items: baseline;">
                            <span class="f-title-icon f-text-orna-manage">
                                <i class="f-icon f-icon-page-title-administer"></i>
                            </span>
                            <h4>报工记录</h4>
                        </div>
                    </div>
                    <el-divider></el-divider>
                    <VTable :isBorder="true" :columns="columnsBGJL" :table-data="tableDataBGJL">
                    </VTable>
                </el-col>
            </el-row>
            <span slot="footer" class="dialog-footer">
                <el-button class="btn  bgcolor" :loading="loading" @click="bg_click">报工</el-button>
                <el-button class="btn  " @click="handleClose">取 消</el-button>

            </span>
            <el-dialog title="人员选择" :visible.sync="innerVisible" width="60%" append-to-body>
                <el-transfer style="margin: auto;" filterable :filter-method="filterMethod" :titles="['未选', '已选']"
                    filter-placeholder="输入班组/姓名搜索" v-model="generateData_value" :data="generateData">
                </el-transfer>
                <div slot="footer" class="dialog-footer">
                    <el-button @click="innerVisible = false">取 消</el-button>
                    <el-button type="primary" @click="saveclick">确定</el-button>
                </div>
            </el-dialog>

        </el-dialog>

        <template>
  <div>
  
  </div>
</template>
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
            assemblyprocesspagetableids:[], //管屏下面列表选中的数据
            groupid:'',   //小组选择的ID
            groupdata:[],   //小组下拉选择的数据
            teamClassesId:'',  //班组ID

            momTubeCoilTopCode: '',//条码
            form: {
                componentOrderId: {
                    componentOrderId_jobNumber: ''  ,
                    componentOrderId_componentDrawingNumber: '',
                    componentOrderId_assemblyPlanNum: '',
                    componentOrderId_partsDrawingNumber: '',
                    reportNum:"",
                }
            },
            columnsSLQK: [{
                label: "零件图号",
                prop: "componentDrawingNo",
                align: "center",
                width: '130px'
            },
            {
                label: "是否弯管",
                prop: "hasBend",
                align: "center",
                width: '80px',
                slot: "hasBend"
            },
            {
                label: "是否匹配",
                prop: "hasMatch",
                align: "center",
                width: '100px',
                slot: 'hasMatch'
            },
            {
                label: "需求量",
                prop: "consumptionQty",
                align: "center",
            }, {
                label: "在制品条码",
                prop: "xbkQrCode",
                align: "center",
                width: '130px'
            },
            {
                label: "操作",
                prop: "option",
                align: "center",
                width: '80px',
                fixed: 'right',
                slot: 'option'

            },
            ],
            columnsassemblyprocesspage: [{
                label: "大工序",
                prop: "processGroupName",
                align: "center",
            }, {
                label: "是否报工",
                prop: "hasFinishReport",
                align: "center",
                width: '90px',
                slot: 'hasFinishReport'
            },],
            columnsRYPP: [
                {
                    label: "姓名",
                    prop: "momUserName",
                    align: "center",
                }, {
                    label: "完成数",
                    prop: "reportNum",
                    align: "center",
                }, {
                    label: "操作",
                    prop: "action",
                    align: "center",
                    slot:'action'
                },],
            columnsBGJL: [
            {
                    label: "批次号",
                    prop: "batchNo",
                    align: "center",
                },
                {
                    label: "报工时间",
                    prop: "reportDate",
                    align: "center",
                },
                {
                    label: "报工详情",
                    prop: "detail",
                    align: "center",
                },
            ],
            tableDataSLQK: [],
            assemblyprocesspagetable: [],
            tubePanelslist: [],
            tubePanels: '',
            tableDataRYPP: [],
            tableDataBGJL: [],
            scanCodeslist: [],
            dialogVisible: false,
            loading: false,
            loading1: false,
            loading2: false,
            loading3: false,
            innerVisible: false,
            smdata: {},
            assemblyProcess: {},
            //
            generateData: [],    //报工人员数据
            userdata: [],
            generateData_value: [],  //已选的报工人员数据
            filterMethod(query, item) {
                return item.label.indexOf(query) > -1;
            },
        };
    },
    created() {

    },

    methods: {
        // 管屏下面列表选中的数据
        handleSelectionChange(e){
            this.assemblyprocesspagetableids=e
        },
            // 获取小组数据
          async  get_group() {
                let res = await this.$get('/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/user/team')
                this.groupdata = res;
                if(this.groupdata.length>0){
                    this.groupid=this.groupdata[0].teamId
                    this.get_personneldata(this.groupid)
                }
            },
        // 已选人员进行删除操作
        tableDataRYPPdel(scope){
            if(this.tableDataRYPP.length==1){
                this.$message({ type: "error", message: "至少保留一条数据!" });return
            }
            this.tableDataRYPP.splice(scope.$index,1)
            let nums = this.average(100, this.tableDataRYPP.length)
            this.tableDataRYPP.forEach((item,index)=>{item.reportNum=nums[index]/100})
        },
         // 人员小组选择事件 调用获取小组下的人员方法
        group_change(e){
          this.get_personneldata(e)
         this.groupdata.forEach(item=>{
            if(e==item.teamId){
                this.teamClassesId=item.teamClassesId
            }
         })
         this.tableDataRYPP.forEach(item=>{
            item.teamId=this.teamClassesId
         })
        
        },
         // 根据小组ID获取人员数据
       async get_personneldata(teamId){
        let data = {
            datalist: [{name:'ParentID',value:teamId}],
            IsUsePagination: false
        };
        let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/dgmomglhqybzxzglrylist_frm/extension/filter',this.$Axiosdata(data))
        // console.log('根据小组ID获取人员数据',res);
                if(res.returnValue.result.length>0){
                    let arr=[]
                    res.returnValue.result.forEach(item=>{
                        arr.push({
                            reportWorkerId:item.momEmployeeId.momEmployeeId,
                            teamId:'',
                            reportNum:'',
                            momUserName:item.momEmployeeId.momEmployeeId_Name
                        })
                    })
                    let nums = this.average(100, arr.length)
                    arr.forEach((item,index)=>{item.reportNum=nums[index]/100})
                    this.tableDataRYPP=arr
                }
        },
        // 报工按钮事件
        async bg_click() {
            let flag = ''
            let assemblyComponent = this.tableDataSLQK.map(item => {
                return item
            })
            if (flag) {
                return this.$message({
                    message: flag,
                    type: 'error'
                });
            }
            if (this.tubePanels == '') {
                return this.$message({
                    message: '请选择管屏',
                    type: 'error'
                });
            }
            if(this.assemblyprocesspagetableids.length==0){
                return this.$message({
                    message: '请选择需要报工大工序！',
                    type: 'error'
                });
            }
            if (this.groupid == '') {
                return this.$message({
                    message: '请选择小组',
                    type: 'error'
                });
            }
            if (this.tableDataRYPP.length == 0) {
                return this.$message({
                    message: '当前小组下暂无人员',
                    type: 'error'
                });
            }
            let arrlist=[]
            this.assemblyprocesspagetableids.forEach(item=>{
                arrlist.push({
                    id: item.id,//装配计划工序ID
                    dispatchOrderId: item.dispatchOrderId,//装配计划工序ID
                    assemblyComponent: assemblyComponent
                })
            })
            let obj = {
                id: this.form.id,
                assemblyBatchNo: [{
                    id: this.tubePanels,//装配计划管屏ID
                    assemblyProcess: arrlist,
                }],
                reportWorkers: this.tableDataRYPP,
            }
            this.loading = true
            let res = await this.$post('api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/report',obj)
            this.loading = false
            if (res.status!= '500') {
                this.form.reportNum=(this.form.reportNum)+1
                this.generateData = [],    //报工人员数据
                this.userdata = [],
                this.generateData_value = [],  //已选的报工人员数据
                this.momTubeCoilTopCode = ''
                this.assemblyProcess = {}
                this.smdata = {}
                this.tableDataSLQK = [],
                // this.assemblyprocesspagetable = [],
                this.tubePanelslist = [],
                // this.tubePanels = '',
                this.tableDataRYPP = [],
                this.tableDataBGJL = [],
                this.scanCodeslist = []
                this.changetubePanels()
                if( this.form.reportNum==this.form.dailyDischargeNum){
                    this.handleClose()
                    this.$emit('bg_click')
                }
            }
        },

        addperson() {
            this.innerVisible = true
            this.get_userlistdata()
        },
        async get_userlistdata() {
            let data = {
                datalist: [],
                IsUsePagination: false
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/gzglanduservo/extension/filter', this.$Axiosdata(data))
            if (res.status!= 500) {
                if (res.returnValue.result.length > 0) {
                    res.returnValue.result.forEach(item => {
                        item.label = item.momUserName,
                            item.key = item.id
                    })
                    this.generateData = res.returnValue.result
                    this.userdata = res.returnValue.result
                } else {
                    this.generateData = []
                }
            }
        },

        // ----人员选择弹窗点击确定按钮----
        saveclick() {
            if (this.generateData_value.length == 0) {
                this.$message({ type: "error", message: "请先选中人员移动到右侧！" });
                return;
            }
            let arr = []
            this.generateData_value.forEach(item1 => {
                this.userdata.forEach(item2 => {
                    if (item1 == item2.id) {
                        arr.push({
                            reportWorkerId: item2.id,
                            teamId: item2.parentID,
                            reportNum: '',
                            momUserName: item2.momUserName
                        })
                    }
                })
            })
            let nums = this.average(100, arr.length)
            if (!nums) {
                return '选择人员过多分不过来'
            }
            arr.forEach((item, index) => {
                item.reportNum = nums[index] / 100
            })
            this.tableDataRYPP = arr
            this.innerVisible = false
        },
        average(total, pageid) {
            if (pageid > total) {
                return false;
            }
            let parr = new Array();
            if (Math.floor(total / pageid) === total / pageid) { //整除
                for (let i = 0; i < pageid; i++) {
                    parr.push(total / pageid);
                }
            } else { //非整除
                let y = 0;
                for (let i = 0; i < pageid; i++) {
                    let psize = Math.floor(total / pageid);
                    y += psize;
                    parr.push(psize);
                }
                if (y < total) {
                    let last = total - y;
                    for (let i = 0; i < last; i++) {
                        parr[i]++;
                    }
                }
            }

            return parr;
        },
        ///
        async TK_click(row) {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/lineEdgeLibrary/withdraw', {
                xbkIds: row.xbkIds,
                qrCode: row.xbkQrCode,
                assemblyComponentId: row.id,
                componentGid: row.componentGid
            }
            )
            if (res.status!= '500') {
                this.$message({
                    message: '退库成功',
                    type: 'success'
                });
                this.momTubeCoilTopCode = ''
                this.scanCodeslist = []
                this.getscanCodes()
                return this.row_clickChange(this.assemblyProcess)
            }
        },
        formatdata(value) {
            if (!value) {
                return
            }
            return moment(value).format('YYYY-MM-DD')
        },
        async select_click() {
            
            this.loading3 = true
            let res = await this.$get('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/lineEdgeLibrary/scanCode/'
                + this.form.id + '/' + this.momTubeCoilTopCode, {}
            )
            this.loading3 = false
            this.smdata = res


        },
        async sm_click() {
            if (this.tableDataSLQK.length == 0) {
                return this.$message({
                    message: '物料消耗没有数据',
                    type: 'warning'
                });
            }
            if (this.smdata.flagbj == true) {
                return this.$message({
                    message: '已经匹配过了',
                    type: 'warning'
                });
            }
            let obj = {}
            this.tableDataSLQK.map(item => {
                if (item.componentGid == this.smdata.componentGid) {
                    // obj = item
                    obj.xbkQrCode = item.xbkQrCode ? item.xbkQrCode + ',' + this.momTubeCoilTopCode : this.momTubeCoilTopCode
                    obj.xbkIds = item.xbkIds ? item.xbkIds + ',' + this.smdata.id : this.smdata.id
                    obj.assemblyComponentId = item.id,
                        obj.componentGid = item.componentGid

                }
            })
            if (!obj.assemblyComponentId) {
                return this.$message({
                    message: '未匹配到以上物料消耗,请更换条码!',
                    type: 'warning'
                });
            }
            let res = await this.$post('api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/lineEdgeLibrary/confirmed',
                {
                    xbkIds: obj.xbkIds,
                    qrCode: obj.xbkQrCode,
                    assemblyComponentId: obj.assemblyComponentId,
                    componentGid: obj.componentGid
                }
            )

            if (res.status!= '500') {
                this.smdata.flagbj = true
                this.tableDataSLQK.map(item => {
                    if (item.componentGid == this.smdata.componentGid) {
                        item.xbkQrCode = item.xbkQrCode ? item.xbkQrCode + ',' + this.momTubeCoilTopCode : this.momTubeCoilTopCode
                        item.xbkIds = item.xbkIds ? item.xbkIds + ',' + this.smdata.id : this.smdata.id
                        item.hasMatch = 1
                    }
                })
            }

        },

        // 获取选中的ids
        async row_clickChange(e) {
            if (e.hasFinishReport == 1) {
                return this.$message({
                    message: '已报工数据不能选择',
                    type: 'warning'
                });
            }
            this.assemblyProcess = e
            let data = {
                datalist: [{
                    Compare: 0,
                    name: "assemblyProcessId",
                    value: e.id
                }],
                IsUsePagination: false,
                pageNumber: 0,
                pageSize: 0,
            }
            this.loading2 = true

            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/assemblycomponentpage_frm/extension/filter',
                this.$Axiosdata(data)
            )
            this.tableDataSLQK = res.returnValue.result
            this.loading2 = false

        },
        async changetubePanels() {
            let data = {
                datalist: [
                    {
                        Compare: 6,
                        name: "assemblyBatchNoId",
                        value: this.tubePanels
                    }],
                IsUsePagination: false,
                pageNumber: 0,
                pageSize: 0,
            }
            this.loading1 = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/assemblyprocesspage_frm/extension/filter',
                this.$Axiosdata(data,[{
                "sortField": "processSerialNumber",
                "sortType": "Asc"
                }])
            )
            let assemblyprocesspagetable=[]
            if(res.returnValue.result){
                var word = "焊";
                res.returnValue.result.forEach(item=>{
                    if (item.processGroupName.includes(word)) {
                        assemblyprocesspagetable.push(item)
                    }
                })
            }
            this.assemblyprocesspagetable = assemblyprocesspagetable
            this.loading1 = false 
            
        },


        init(row) {
            this.form = row
            this.dialogVisible = true
            this.getGPlist()//查询管评
            this.getscanCodes()//查询扫描下拉数据
            this.reportRecord()//报工记录
            this.get_group();  //获取小组数据
        },
        //获取报工记录

        async reportRecord() {
            let res = await this.$get('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/reportRecord/' + this.form.id, {},
            )
            this.tableDataBGJL = res
        },
        //获取条码数据
        async getscanCodes() {
            let res = await this.$post('api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/lineEdgeLibrary/scanCodes', {
                momJobNumber:this.form.componentOrderId.componentOrderId_jobNumber,
                momPartDrawingNumber:this.form.componentOrderId.componentOrderId_partsDrawingNumber, //部件图号
                hasFinishReport:0
            },
            )
            let [arr,arr2]=[[],[]]
            if(res.length>0){
                res.forEach((item) => {
                arr.push({
                    value: item.momTubeCoilTopCode,
                    label: item.momTubeCoilTopCode+'-'+item.momTubeCoilTailCode,
                });
                });
                const uniqueArr = [...new Set(arr.map(JSON.stringify))].map(JSON.parse);
                this.scanCodeslist = uniqueArr
            }else{
                this.scanCodeslist = []
            }
           
        },
        // 管评选择下拉框数据

        async getGPlist() {
            let data = {
                datalist: [
                    {
                        Compare: 6,
                        name: "assemblyPlanId",
                        value: this.form.id
                    },  {
                        Compare: 6,
                        name: "hasFinishReport",
                        value: '0'
                    }, {
                        Compare: 6,
                        name: "weldingFinish",
                        value: '0'
                    }],
                IsUsePagination: false,
                pageNumber: 0,
                pageSize: 0,
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/assemblybatchnopage_frm/extension/filter',
                this.$Axiosdata(data)
            )
            this.tubePanelslist = res.returnValue.result
        },
        handleClose() {
            this.groupdata=[]
            this.groupid=''
            this.generateData = [],    //报工人员数据
                this.userdata = [],
                this.generateData_value = [],  //已选的报工人员数据
                this.momTubeCoilTopCode = ''
            this.assemblyProcess = {}
            this.smdata = {}
            this.tableDataSLQK = [],
                this.assemblyprocesspagetable = [],
                this.tubePanelslist = [],
                this.tubePanels = '',
                this.tableDataRYPP = [],
                this.tableDataBGJL = [],
                this.scanCodeslist = [],
                this.dialogVisible = false
                this.$emit('handleClose',1)
        },

    }
};
</script>
<style>
.el-divider--horizontal {
    margin: 10px 0;
}

.el-dialog__body {
    padding: 0 20px;
}
</style>

