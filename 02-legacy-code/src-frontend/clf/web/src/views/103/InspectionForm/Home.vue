<template>
    <div class="home fx-col" style="height: 100vh;" v-loading="loading" element-loading-text="加载中...">
        <div id="page-main" class=" fx-fill" style="padding-bottom: 30px;">
            <!-- 表头功能栏 -->
            <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>巡检表单(电子签名)</h4>
                    <div style="padding-left: 30px;">
                        <span style="color: red;">*</span> 报工时间：
                        <el-date-picker size="mini" style="width: 170px;" @change="datetime_change" v-model="search.datetime"
                            type="date" placeholder="报工时间"></el-date-picker>
                    </div>
                    <div style="padding-left: 30px;">
                        工序：
                        <el-select style="width: 170px" filterable clearable :loading="loading1"
                            v-model="search.processName" @change="get_LoadData(1)" size="mini" placeholder="选择工序">
                            <el-option v-for="item in ProcessDataList" :key="item.taskName" :label="item.taskName"
                                :value="item.taskName">
                            </el-option>
                        </el-select>
                    </div>
                    <el-button style="margin-left: 20px;" size="small" @click="get_LoadData(1)">查询</el-button>
                    <el-button style="margin-left: 20px;" :disabled="tableData.length == 0" size="small"
                        @click="exportMultiPagePdf" >导出PDF</el-button>
                </div>
                <div class="fx fx-group">

                </div>
            </div>
            <!-- 表格主体 -->
            <div class="table-body fx-fill" ref="contentToConvert" >
                <div id="pdf-details">
                    <el-table :data="tableData"  :span-method="combinedSpanMethod" :cell-style="cellStyle"
                        :header-cell-style="tableHeaderColor" :border="true" ref="multipleTable" style="width: 100%">
                        <el-table-column label="班组" align="center">
                            <el-table-column prop="taskName" align="center" label="检查工序">
                            </el-table-column>
                            <el-table-column prop="inspectionFrequency" align="center" label="频次">
                            </el-table-column>
                            <el-table-column prop="taskTime" align="center" label="任务生成时间">
                            </el-table-column>
                        </el-table-column>
                        <el-table-column label="德阳管子质检组" align="center">
                            <el-table-column prop="jobNumber" width="130" align="center" label="工号">
                            </el-table-column>
                        </el-table-column>
                        <el-table-column label="巡检时间" align="center">
                            <el-table-column prop="partsDrawingNumber" align="center" label="部件图号">
                            </el-table-column>
                        </el-table-column>
                        <el-table-column :label="inspectionContent_time" align="center">
                            <el-table-column prop="inspectionContent" width="350px" align="center" label="巡检内容">
                                <template slot-scope="{row}">
                                    <span style="white-space: pre-line;" v-if="row.inspectionContent">
                                        <div style="width: 100%;text-align: left;line-height: 17px;"
                                            v-for="(item, index) in row.inspectionContent" :key="index">{{ item }}</div>
                                    </span>
                                </template>
                            </el-table-column>
                        </el-table-column>
                        <el-table-column label="记录编号" align="center">
                            <el-table-column prop="qualified" align="center" label="巡检结果">
                                <template slot-scope="{row}">
                                    <span v-if="row.isInspectionItems == 1">{{ row.qualified }}</span>
                                    <span v-else>
                                        <span v-if="row.taskName == '管子下料'">自动下料</span>
                                        <span v-else>无检查项次</span>
                                    </span>
                                </template>
                            </el-table-column>
                        </el-table-column>
                        <el-table-column label="QMD/GCKZ" align="center">
                            <el-table-column prop="city" align="center" label="检查员">
                                <template slot-scope="{row}">
                                    <!-- <img style="width: 127px;height: 60px;" :src="row.electronicSignature" alt=""> -->
                                    <img v-if="row.reportTime" style="width: 100%;height: 60px;"
                                        :src="row.electronicSignature" alt="暂无签名">
                                </template>
                            </el-table-column>
                            <el-table-column prop="reportTime" align="center" label="时间">
                            </el-table-column>
                            <el-table-column prop="handlingSituation" align="center" width="250px" label="跟踪处理情况">
                            </el-table-column>
                        </el-table-column>
                    </el-table>
                </div>
              <div v-if="false" class="ant-table-body">
                <div v-for="(item,index) in tableData2" :key="index">
                    <el-table :data="item"  :cell-style="cellStyle"
                    :header-cell-style="tableHeaderColor" :border="true"  style="width: 100%;height: 1600px;">
                    <el-table-column label="班组" align="center">
                        <el-table-column prop="taskName" align="center" label="检查工序">
                        </el-table-column>
                        <el-table-column prop="inspectionFrequency" align="center" label="频次">
                        </el-table-column>
                        <el-table-column prop="taskTime" align="center" label="任务生成时间">
                        </el-table-column>
                    </el-table-column>
                    <el-table-column label="德阳管子质检组" align="center">
                        <el-table-column prop="jobNumber" width="130" align="center" label="工号">
                        </el-table-column>
                    </el-table-column>
                    <el-table-column label="巡检时间" align="center">
                        <el-table-column prop="partsDrawingNumber" align="center" label="部件图号">
                        </el-table-column>
                    </el-table-column>
                    <el-table-column :label="inspectionContent_time" align="center">
                        <el-table-column prop="inspectionContent" width="350px" align="center" label="巡检内容">
                            <template slot-scope="{row}">
                                <span style="white-space: pre-line;" v-if="row.inspectionContent">
                                    <div style="width: 100%;text-align: left;line-height: 17px;"
                                        v-for="(item, index) in row.inspectionContent" :key="index">{{ item }}</div>
                                </span>
                            </template>
                        </el-table-column>
                    </el-table-column>
                    <el-table-column label="记录编号" align="center">
                        <el-table-column prop="qualified" align="center" label="巡检结果">
                            <!-- <template slot-scope="{row}">
                            </template> -->
                        </el-table-column>
                    </el-table-column>
                    <el-table-column label="QMD/GCKZ" align="center">
                        <el-table-column prop="city" align="center" label="检查员">
                        </el-table-column>
                        <el-table-column prop="reportTime" align="center" label="时间">
                        </el-table-column>
                        <el-table-column prop="handlingSituation" align="center" width="250px" label="跟踪处理情况">
                        </el-table-column>
                    </el-table-column>
                </el-table>
                </div>
              </div>
            </div>
        </div>
    </div>
</template>

<script>
import util from '@/utils/utils'
import htmlPdf from '@/utils/pdf.js';
export default {
    name: 'HomeView',
    components: {
    },
    data() {
        return {
            inspectionContent_time: '',
            imgSrc: [],
            tableData2:[],
            // 主列表分页参数
            isPagination: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 30, 50, 100],
                total: 0,
            },
            // 筛选条件
            search: {
                datetime: '',  //日期
                processName: '', //工序
                startTime: '',
                endTime: ''
            },
            loading1: false,
            loading: false,
            tableData: [],  //列表数据
            ProcessDataList: [],  //部件工序下拉数据
            pos: '',
            spanArr: [],//用于存放每一行记录的合并数

        }
    },
    computed: {

    },
    created() {
        this.getProcessData()  //查询工序下拉数据 
    },

    methods: {
        to2DArray(arr, size) {
            return arr.reduce((result, item, index) => {
                if (index % size === 0) {
                    result.push([item]);
                } else {
                    result[result.length - 1].push(item);
                }
                return result;
            }, []);
        },
        // imgUrl 远程图片资源地址
        getBase64(imgUrl) {
            let that = this
            let imgSrc = []
            this.tableData.forEach(item => {
                window.URL = window.URL || window.webkitURL;
                var xhr = new XMLHttpRequest();
                xhr.open("get", item.electronicSignature, true);
                xhr.responseType = "blob";
                xhr.onload = function () {
                    if (this.status == 200) {
                        var blob = this.response;
                        let oFileReader = new FileReader();
                        oFileReader.onloadend = function (e) {
                            item.electronicSignature = e.target.result
                            that.$forceUpdate()
                        };
                        oFileReader.readAsDataURL(blob);
                    }
                }
                xhr.send();
            })
        },
   
        // 导出PDF
         exportMultiPagePdf() {
            this.$Loading.service();
            var TypeName = '综合巡检表单(' + this.search.startTime + '至' + this.search.endTime + ')'
            htmlPdf(TypeName, document.querySelector('#pdf-details'),this.tableData2,false);
            setTimeout(() => {
                let loadingInstance = this.$Loading.service();
                this.$nextTick(() => { loadingInstance.close(); });
            }, 1500);
            return

        },
        // 日期选择
        datetime_change(e) {
            if (e) {
                let DateArr = []
                this.getWeekDays(e).forEach(item => {
                    DateArr.push(util.datachange2(item))
                })
                this.search.startTime = DateArr[0]
                this.search.endTime = DateArr[DateArr.length - 1]
                this.inspectionContent_time = this.search.startTime + ' 至 ' + this.search.endTime
                this.get_LoadData()
            } else {
                this.inspectionContent_time = ''
                this.search.startTime = ''
                this.search.endTime = ''
                this.tableData = []
            }
        },
        // 获取周一到周六
        getWeekDays(date) {
            let currentDate = new Date(date);
            let dayOfWeek = currentDate.getDay();
            // 计算当前日期距离周一的天数偏移
            let diffToMonday = dayOfWeek === 0 ? -6 : 1 - dayOfWeek;  // 如果是周日，则返回 -6，其他周则返回 1 - dayOfWeek
            // 设置周一日期
            currentDate.setDate(currentDate.getDate() + diffToMonday);
            let weekDays = [];
            for (let i = 0; i < 7; i++) {
                let day = new Date(currentDate);  // 克隆当前日期
                day.setDate(currentDate.getDate() + i);  // 增加天数以获得周一到周六的日期
                weekDays.push(day);
            }
            return weekDays;
        },
        // 部件图号远程搜索
        remoteMethod2(e) {
            if (e) {
                this.get_momJobNumber(this.search.momJobNumber, 1, e)
            }
        },
        // 校验数据列表变色
        cellStyle({ row, column, rowIndex, columnIndex }) {
            if (row.momWeldingQty > 0) {
                return 'background-color:#42b983;color:white;padding:4px 0'
            } else {
                return 'padding:4px 0'
            }
        },
        // 合并行方法
        combinedSpanMethod({ row, column, rowIndex, columnIndex }) {
            if (columnIndex === 0 || columnIndex === 1) {
                const _row = this.spanArr[rowIndex];
                const _col = _row > 0 ? 1 : 0;
                return {
                    // [0,0] 表示这一行不显示， [2,1]表示行的合并数
                    rowspan: _row,
                    colspan: _col
                };
            }

        },


        handlePageNumber(e) {
            this.isPagination.pageNumber = e
            this.get_LoadData()
        },
        handlePageSize(e) {
            this.isPagination.pageNumber = 1
            this.isPagination.pageSize = e
            this.get_LoadData()
        },
        // 表头样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0 || rowIndex === 1) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;font-size:14px";
            }
        },
        // 查询工序数据
        getProcessData() {
            this.loading1 = true
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getProcessData", {}).then((res) => {
                this.loading1 = false
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.ProcessDataList = res.data.data
                    } else {
                        this.ProcessDataList = []
                        this.$message({ type: "error", message: res.data.info || '查询失败！' + res.data.status, });
                    }


                }
            });
        },

        // 获取列表数据
        get_LoadData(e) {
            if (!this.search.datetime) {
                this.$message({ type: "error", message: '请选择报工时间', }); return
            }
            this.tableData = []
            this.spanArr = []
            this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/inspectionReport", {
                processName: this.search.processName, //工序
                startTime: this.search.startTime,
                endTime: this.search.endTime
            }).then((res) => {
                let loadingInstance = this.$Loading.service();
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.tableData = res.data.data
                        //    判断pid是否相同
                        for (var i = 0; i < this.tableData.length; i++) {
                            let item = this.tableData[i];
                            // 分割巡检内容
                            item.inspectionContent2 = item.inspectionContent
                            item.inspectionContent = item.inspectionContent.split("\\n")
                            // 先清空处理情况字段的值
                            item.handlingSituation = ''
                            item.text = ''
                            // 判断分割后的数据是否存在  给处理情况赋值
                            if (item.inspectionContent && item.inspectionContent.length > 0) {
                                if (item.inspectionContent2.includes('跟踪处理情况')) {
                                    item.inspectionContent.forEach((items, is) => {
                                        if (items.includes('跟踪处理情况')) {
                                            this.tableData[i].text = this.tableData[i].inspectionContent[is].split('跟踪处理情况')
                                            this.tableData[i].handlingSituation = this.tableData[i].text[1]
                                            this.tableData[i].inspectionContent.splice(is, 1)
                                        }
                                    })

                                }
                              
                            }
                            if (i === 0) {
                                this.spanArr.push(1);
                                this.pos = 0;
                            } else {
                                if (this.tableData[i].taskName === this.tableData[i - 1].taskName) {
                                    this.spanArr[this.pos] += 1;
                                    this.spanArr.push(0);
                                   
                                } else {
                                    this.spanArr.push(1);
                                    this.pos = i;
                                }

                            }
                        }
                        const size =11;
                        const twoDArray = this.to2DArray(this.tableData, size);
                        this.tableData2=twoDArray
                        this.$nextTick(() => {
                            this.$refs.multipleTable.doLayout()
                        })
                        this.getBase64()
                      
                    } else {
                        this.$message({ type: "error", message: res.data.info || '查询失败！' + res.data.status, });
                        this.tableData = []
                    }
                }
            });
        },

    }
}
</script>
<style scoped>
.el-table-filter__list-item.is-active {
    background-color: var(--color);
    color: #fff;
}

.el-table th.el-table__cell>.cell.highlight {
    color: var(--color);
}

.el-table-filter__checkbox-group label.el-checkbox {
    text-align: center !important;
}

.header_view {
    align-items: center;
    width: 99%;
    margin: auto;
    padding-bottom: 20px;
}

.header_view>div {
    margin-right: 50px;
}


.bujian_header>div>span:nth-child(1) {
    font-weight: 500;
    font-size: 16px;
}

.bujian_header>div {
    max-width: 46%;
    padding-right: 20px;
}

.bujian_header {
    padding: 15px 0;
    border-bottom: 1px solid #cfcdcd;
    border-top: 1px solid #cfcdcd;
    width: 100%;
    display: flex;
    /* align-items: center; */
    justify-content: flex-start;
    margin-bottom: 15px;
}

.el-table--mini {
    font-size: 13px;
}

.el-table__empty-text {
    line-height: 200px;
}

.modal_view {
    width: 100%;
    display: flex;
    flex-wrap: wrap;
}

.modal_view>div {
    width: 33%;
    padding-bottom: 14px;
    display: flex;
}
</style>