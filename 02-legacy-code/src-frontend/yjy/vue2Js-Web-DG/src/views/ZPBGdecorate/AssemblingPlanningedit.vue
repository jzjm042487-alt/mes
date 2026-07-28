
<template>
    <div id="dialogjhedit">
        <el-dialog title="装配计划编制" top="30px" :visible.sync="dialogVisible"  :close-on-click-modal="false" width="95%" :before-close="handleClose">
            <el-row v-loading="loading">
                <el-col :span="10">
                    <el-form size="mini" :inline="true" :rules="rules" ref="ruleForm" :model="calendarform">
                        <el-form-item label="计划月度" prop="dateMonthly">
                            <el-date-picker :clearable="false" value-format="yyyy-MM" v-model="calendarform.dateMonthly"
                                @change="changedata" type="month" placeholder="选择月">
                            </el-date-picker>
                        </el-form-item>
                        <el-form-item label="装配平台" prop="lineId">
                            <el-select placeholder="装配平台" v-model="calendarform.lineId" @change="changedata">
                                <el-option v-for="item in momLinelist" :label="item.momLineName" :key="item.id" :value="item.id">
                                </el-option>
                            </el-select>
                        </el-form-item>
                    </el-form>
                    <div style="height:490px;overflow-y: scroll;">
                        <el-calendar  v-if="calendarform.lineId && calendarform.dateMonthly" v-model="dateMonthlycalendar"
                        v-loading="calendarloading">
                        <template slot-scope="{date, data}" slot="dateCell">
                            <p :class="{
                                'is-selected': isSelect(data.day),
                                'select-range': isRange(data),
                            }" class="my-calendar dataclass" @click="setDate(data)">
                                <b>{{ data.day.substring(5, 10) }}
                                    <br />
                                    <span v-if="getNotes(data.day)"><span style="font-size: 10px;">已计划数:</span> {{
                                        getNotes(data.day) }}</span>
                                </b>
                            </p>
                        </template>
                    </el-calendar>
                    </div>
                    
                </el-col>
                <el-col :span="14">
                    <div class="fx-b-c">
                        <div class="fx" style="align-items: baseline;">
                            <span class="f-title-icon f-text-orna-manage">
                                <i class="f-icon f-icon-page-title-administer"></i>
                            </span>
                            <h4>计划编制</h4>
                        </div>
                        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="add_click">查询</button>
                    </div>
                    <el-form style="padding: 20px 0 0px" size="mini" :inline="true" :model="searchform" :rules="searchrules"
                        ref="searchform">
                        <el-form-item label="工号" prop="jobNumber">
                            <el-input placeholder="工号" v-model="searchform.jobNumber" style="width: 100px;"></el-input>
                        </el-form-item>
                        <el-form-item label="部件图号" prop="partsDrawingNumber">
                            <el-input placeholder="部件图号" v-model="searchform.partsDrawingNumber"
                                style="width: 120px;"></el-input>
                        </el-form-item>
                        <el-form-item label="管屏图号" prop="componentDrawingNumber">
                            <el-input placeholder="管屏图号" v-model="searchform.componentDrawingNumber"
                                style="width: 120px;"></el-input>
                        </el-form-item>
                    </el-form>
                    <VTable :height="'430px'" :isBorder="true" :loading="loadingkC" :columns="columnsKC"
                        :table-data="tableDataKC">
                        <template slot="dailyDischargeNum" slot-scope="{row}">
                            <el-input clearable type="number"
                               
                               
                                v-model="row.dailyDischargeNum"></el-input>
                                <!--  @blur="dailyDischargeNumblur(row)" oninput="if(!/^[0-9]+$/.test(value)) value=value.replace(/\D/g,'');if(value<=0)value=null" :max="row.qty - row.assemblyPlanNum"
                                onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))" -->
                        </template>
                    </VTable>
                </el-col>
            </el-row>
            <span slot="footer" class="dialog-footer">
                <el-button class="btn  bgcolor" @click="save_click" :loading="loading">保存</el-button>
                <el-button class="btn  " @click="handleClose">取 消</el-button>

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
            calendarform: { dateMonthly: '', lineId: '' },
            searchform: { jobNumber: '', partsDrawingNumber: '', componentDrawingNumber: '' },
            maxDate: 0,
            minDate: 0,
            dateRange: ["", ""],
            // 请求获取的备注信息
            datanotes: [],
            pickerOptions: {},
            timePoint: '',
            value: '',
            value1: '',
            dialogVisible: false,
            loading: false,
            loadingkC: false,
            tableDataKC: [],
            columnsKC: [
                {
                    label: "工号",
                    prop: "jobNumber",
                    align: "center",
                    width: '90px'
                },
                {
                    label: "部件图号",
                    prop: "partsDrawingNumber",
                    align: "center",
                    width: '130px'
                },
                {
                    label: "管屏图号",
                    prop: "componentDrawingNumber",
                    align: "center",
                    width: '140px',
                }, {
                    label: "需求量",
                    prop: "qty",
                    align: "center",
                    with: '200px'
                }, {
                    label: "已排产量",
                    prop: "assemblyPlanNum",
                    align: "center",
                    with: '200px'
                }, {
                    label: "日排产量",
                    prop: "dailyDischargeNum",
                    align: "center",
                    with: '200px',
                    slot: 'dailyDischargeNum'
                },
            ],
            momLinelist: [],
            calendarloading: false,
            rules: {
                dateMonthly: [
                    { required: true, message: '请选择月度', trigger: 'change' }
                ],
                lineId: [
                    { required: true, message: '请选择装配平台', trigger: 'change' }
                ],
            },
            searchrules: {
                jobNumber: [
                    { required: true, message: '请输入工号', trigger: 'change' }
                ],
                partsDrawingNumber: [
                    { required: true, message: '请输入部件图号', trigger: 'change' }
                ],
            }
        };
    },
    created() {

    },

    methods: {
        dailyDischargeNumblur(row) {
            let qty= row.qty? row.qty:0
            let assemblyPlanNum= row.assemblyPlanNum? row.assemblyPlanNum:0
            if (row.dailyDischargeNum > qty -assemblyPlanNum) {
                row.dailyDischargeNum = null
            }
        },
        async save_click() {
            if (!this.calendarform.lineId) {
                return this.$message({
                    message: '装配平台未选择',
                    type: 'warning'
                });
            }
            // 
            if (!this.maxDate) {
                return this.$message({
                    message: '时间未选择',
                    type: 'warning'
                });
            }
            if (!this.minDate) {
                this.minDate= this.maxDate
            }
            for (let index = 0; index < this.tableDataKC.length; index++) {
                if(this.tableDataKC[index].dailyDischargeNum===''){
                    this.tableDataKC[index].dailyDischargeNum=0
                    // this.$message({ message: '计划编制列表第'+Number(index+1)+'条数据的日排产量不能为空',type: 'error'});return
                }
                // if(Number(this.tableDataKC[index].dailyDischargeNum)+Number(this.tableDataKC[index].assemblyPlanNum)!=this.tableDataKC[index].qty){
                //     this.$message({ message: '计划编制列表第'+Number(index+1)+'条数据的已排产量+日排产量不等于需求量，请重新输入！',type: 'error'});return
                // }
            }
           let  assemblyPlanOrders = this.tableDataKC.filter(item => {
                return item.dailyDischargeNum
            })
            if (assemblyPlanOrders.length <= 0) {
                return this.$message({
                    message: '无编制数据',
                    type: 'warning'
                });
            }
            assemblyPlanOrders = assemblyPlanOrders.map(item => {
                return {
                    componentOrderId: item.id,
                    dailyDischargeNum: item.dailyDischargeNum
                }
            })
            this.momLinelist.map(item => {
                if (this.calendarform.lineId == item.id) {
                    this.calendarform.lineName = item.momLineName
                }
            })
            let saveobj = {
                assemblyPlanOrders: assemblyPlanOrders,
                productionLineAndDateRange: {
                    lineId: this.calendarform.lineId,
                    lineName: this.calendarform.lineName,
                    beginDate: moment(this.minDate).format('YYYY-MM-DD'),
                    endDate: moment(this.maxDate).format('YYYY-MM-DD')
                }
            }
            this.loading=true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/save',
                { ...saveobj }
            )
            this.loading=false
            if (res.status != 500) {
                this.$message({
                    message: '保存成功',
                    type: 'success'
                });
                this.handleClose()
                this.$emit('search_click')
              
            } else {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
            // http://localhost:5200

        },
        //获取产线列表
        async getmomLineName() {
            let data = {
                datalist: [],
                IsUsePagination: false,
                pageNumber: 0,
                pageSize: 0,
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/dgyjylinemanagementfromz_frm/extension/filter',
                this.$Axiosdata(data)
            )
            let arrlist=[]
            if(res.returnValue.result.length>0){
                var word = "装配";
                res.returnValue.result.forEach(item => {
                    if (item.momLineName.includes(word)) {
                        arrlist.push(item)
                    } 
                });
            }
            this.momLinelist =arrlist
            this.monthchange()

        },
        changedata() {
            this.maxDate = 0,
                this.minDate = 0,
                this.dateRange = ["", ""],
                this.dateMonthlycalendar = this.calendarform.dateMonthly
            this.monthchange()
        },
        async monthchange() {
            this.$refs['ruleForm'].validate(async (valid) => {
                if (valid) {
                    this.calendarloading = true
                    let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/getMonthlyPlanNum',
                        this.calendarform)
                    this.datanotes = res
                    this.calendarloading = false
                } else {
                    return false;
                }
            });

        },
        async add_click() {
            this.$refs['searchform'].validate(async (valid) => {
                if (valid) {
                    this.loadingkC = true
                    let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/getComponentOrder', {
                        ...this.searchform
                    })
                    if(res&&res.length>0){
                        res.forEach((item,index)=>{
                            item.dailyDischargeNum=Number(item.qty)-Number(item.assemblyPlanNum)
                        })
                    }
                    this.tableDataKC = res
                    this.loadingkC = false
                } else {
                    return false;
                }
            });

        },
        //限制日期
        disDate() {
            // 当前日期
            let now = new Date();
            //本月结束时间
            let monthEndDate = new Date(now.getFullYear(), now.getMonth() + 1, 0);
            let timeEnd = Date.parse(monthEndDate);
            this.pickerOptions.disabledDate = time => (time.getTime() < timeEnd) || (time.getTime() > timeEnd + 60 * 60 * 1000 * 24);
        },

        init() {
            this.calendarform.dateMonthly = moment(new Date()).format('YYYY-MM')
            this.getmomLineName()

            this.dialogVisible = true
        },
        handleClose() {
            this.$refs['ruleForm'].resetFields();
            this.$refs['searchform'].resetFields();
            this.tableDataKC = [],
                this.calendarform.lineId = ''
            this.searchform = { jobNumber: '', partsDrawingNumber: '', componentDrawingNumber: '' },
                this.maxDate = 0,
                this.minDate = 0,
                this.dateRange = ["", ""],
                this.dialogVisible = false
            this.calendarloading = false
            this.loading=false
        },
        setDate(data) {
            if (moment(data.day).format('YYYY-MM') != moment(this.calendarform.dateMonthly).format('YYYY-MM')) {
                this.monthchange()
                this.calendarform.dateMonthly = moment(data.day).format('YYYY-MM')
               
            }
            if (this.dateRange[0] && this.dateRange[1]) {
                this.dateRange = ['', '']
                this.minDate = 0
                this.maxDate = 0
            }
            let { day } = data;
            let date = new Date(day)
            date = date.getTime();
            this.dateRange.shift();
            this.dateRange.push(day);
            // 赋时间区间值

            let datefome0 = new Date(this.dateRange[0]).getTime()
            let datefome1 = new Date(this.dateRange[1]).getTime()
            if (isNaN(datefome1) || isNaN(datefome0)) {

            }
            if (datefome0 > datefome1) {
                this.maxDate = datefome0
                this.minDate = datefome1
            } else {
                this.maxDate = datefome1
                this.minDate = datefome0
            }
            //判断如果点击是不是当月的,就清掉选择数据
            if (isNaN(datefome1) || isNaN(datefome0)) {

            } else {
                if (moment(this.maxDate).format('YYYY-MM') !== moment(this.minDate).format('YYYY-MM')) {
                    this.dateRange = ['', '']
                    this.minDate = 0
                    this.maxDate = 0


                }

            }
            if (this.minDate == this.maxDate) {
                this.maxDate = ''
                this.dateRange[0] = ''
            }

        },
        getNotes(day) {
            let str = "";
            this.datanotes.some((item) => {
                if (item.dateMonthly === day) {
                    str = item.planNum;
                    return true;
                }
            })
            return str;
        },
        isRange(data) {
            let { day } = data;
            let date = new Date(day)
            const t = date.getTime()
            return t > this.minDate && t < this.maxDate

        },
        // 判断是否为选中
        isSelect(day) {
            return this.dateRange.includes(day);
        }

    }
};
</script>
<style scoped lang="less">
.MainHeader {
    display: flex;
    justify-content: space-between;
}

.el-form-item {
    padding: 0 18px;
}

.dataclass {
    padding: 10%;
}

.my-calendar,
.is-selected {
    height: 100%;
    overflow-y: auto;
}

.is-selected {
    background-color: #6daef0;
    color: #fff;
}

.select-range {
    background-color: #ebf1fc;
}

.el-calendar-table .el-calendar-day {
    padding: 0 !important;
}
</style>
