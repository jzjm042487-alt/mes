<template>
    <div id="spmain">
        <el-container>
            <el-main>
                <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
                    <div>
                        <el-form-item label="开始时间">
                            <el-date-picker @change="search_click" value-format="yyyy-MM-dd"
                                v-model="formInline.beginDate" type="daterange" range-separator="至"
                                start-placeholder="开始日期" end-placeholder="结束日期">
                            </el-date-picker>
                        </el-form-item>
                        <el-form-item label="工号">
                            <el-input clearable placeholder="工号" style="width: 120px" @keyup.enter.native="search_click"
                                v-model="formInline.momjobnumber"></el-input>
                        </el-form-item>
                        <el-form-item label="部件图号">
                            <el-input clearable placeholder="部件图号" style="width: 120px"
                                @keyup.enter.native="search_click"
                                v-model="formInline.mompartsdrawingnumber"></el-input>
                        </el-form-item>

                        <el-form-item label="状态">
                            <el-select @change="search_click" style="width: 120px;" clearable placeholder="状态"
                                v-model="formInline.momby1">
                                <el-option label="未派发" value="0">
                                </el-option>
                                <el-option label="部分派发" value="1">
                                </el-option>
                                <el-option label="已派发" value="2">
                                </el-option>
                            </el-select>
                        </el-form-item>
                        <el-form-item label="计划年度：">
                            <el-date-picker style="width:100px" v-model="formInline.searchyear" @change="search_click"
                                type="year" placeholder="年度">
                            </el-date-picker>
                        </el-form-item>
                        <!-- filterable -->
                        <el-form-item label="计划月度：">
                            <el-select style="width:100px" v-model="formInline.searchmonth" @change="search_click"
                                clearable size="mini" placeholder="月度">
                                <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                                    :value="item.id"></el-option>
                            </el-select>
                        </el-form-item>
                    </div>
                    <div>
                        <el-form-item>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click="search_click">查询</button>
                        </el-form-item>
                    </div>
                </el-form>
                <div class="fx-b-c">
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>自动焊班计划</h4>
                    </div>
                </div>
                <VTable :highlightCurrentRow="true" :height="'30vh'" :isBorder="true" :loading="loading"
                    :columns="columns" :table-data="tableData" :isPagination="isPagination"
                    @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber" @row-click="handleRowClick">
                    <template slot="assemblyplanstatus" slot-scope="{row}">
                        <el-tag v-if="row.assemblyplanstatus == '0'" type="warning" effect="dark">未派发</el-tag>
                        <el-tag v-if="row.assemblyplanstatus == '1'" type="" effect="dark">部分派发</el-tag>
                        <el-tag v-if="row.assemblyplanstatus == '2'" type="success" effect="dark">已派发</el-tag>

                    </template>
                </VTable>
                <div class="fx-b-c">
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>自动焊明细</h4>
                    </div>
                    <div>
                        <!-- <button class="btn  bgcolor" style="margin-right: 10px;"
                            :disabled="multipleSelectiondata.length != 1" v-preventReClick icon="el-icon-search"
                            @click="ZDHPlan_click(1)">升版</button> -->

                        <button class="btn  bgcolor" :disabled="multipleSelectiondata.length == 0" v-preventReClick
                            icon="el-icon-search" @click="ZDHPlan_click(2)">下发自动焊班计划</button>
                    </div>
                </div>
                <el-row :gutter="20">
                    <el-col :span="24">
                        <VTable :highlightCurrentRow="true" :isBorder="true" ref="handleRowkGP" :handleRow="false"
                            isType="selection" @selection-change="handleSelectionChange" :loading="loading1"
                            :columns="columns1" :table-data="tableDataGP" :height="'50vh'"
                            @row-click="handleRowClickGP">
                            <!-- <template slot="cdpandxpstaue" slot-scope="{row}">
                                <el-tag v-if="row.cdpandxpstaue == '1'" type="success" effect="dark">已下发</el-tag>
                                <el-tag v-else type="warning" effect="dark">未下发</el-tag>
                            </template> -->
                            <template slot="type" slot-scope="{row}">
                                <el-tag v-if="row.type == '已全部下发'" type="success" effect="dark">已全部下发</el-tag>
                                <el-tag v-else-if="row.type == '部分已下发'" type="" effect="dark">部分下发</el-tag>
                                <el-tag v-else type="warning" effect="dark">未下发</el-tag>
                            </template>
                        </VTable>
                    </el-col>
                </el-row>
            </el-main>
        </el-container>
        <AutomaticWeldingedit ref="AutomaticWeldingedit" @search_click2="search_change"></AutomaticWeldingedit>
        <modals ref="modals" modal_title="自动焊升版" @cancellation="cancellation" @save="savechange" save_title="升版"
            modal_width="80%">
            <div style="height: 64vh;overflow: auto;">
                <!-- header -->
                <div class="modal_header_view" v-if="multipleSelectiondata.length > 0">
                    <div>工号：{{ multipleSelectiondata[0].momjobnumber }}</div>
                    <div>部件图号：{{ multipleSelectiondata[0].mompartsdrawingnumber }}</div>
                    <div>零件图号：{{ multipleSelectiondata[0].drawing }}</div>
                </div>
                <div class="modal_center_box">
                    <div v-for="(item, index) in DataList" :key="index" style="width: 100%;">
                        <div class="fx" style="padding-top: 10px;font-size: 15px;">拼屏形式：
                            <div v-for="(it, i) in item.title" :key="i">
                                {{ it }}
                                <span v-if="item.title.length - 1 != i">+</span>
                            </div>
                        </div>
                        <div style="width: 100%;display: flex;">
                            <div v-for="(items, indexs) in item" :key="indexs"
                                @click="Screensplicing_change(items, index, indexs)">
                                <div
                                    :class="[Screensplicing_index == indexs && DataList_index == index ? 'modal_centeractive' : 'modal_center']">
                                    <div class="fx modalcent">
                                        <div>拼屏组：</div>{{ items.momSplicingScreenGroup }}
                                    </div>
                                    <div class="fx modalcent">
                                        <div>长 度：</div>{{ items.momRequiredLength }}
                                    </div>
                                    <div class="fx modalcent">
                                        <div>根 数：</div>{{ items.momRequiredNumber }}
                                    </div>
                                    <div class="fx modalcent">
                                        <div>拼屏形式：</div>
                                        <div style="width: 90px;">{{ items.momSplicingScreenForm }}</div>
                                    </div>

                                </div>
                            </div>
                        </div>

                    </div>
                    <div v-if="Screensplicing_data.length == 0"
                        style="text-align: center;padding: 100px 0;width: 100%;">
                        暂无数据
                    </div>
                </div>
                <!--  -->
                <div class="update_data" v-if="indexsss >= 0">
                    <div class="fx">
                        <div style="padding-right: 30px;"
                            v-if="Screensplicing_update_data[indexsss].momSplicingScreenForm">
                            原形式：{{ Screensplicing_update_data[indexsss].momSplicingScreenForm }}</div>
                        <div class="fx">新形式：
                            <div v-for="(item, index) in Screensplicing_update_data[this.indexsss].ScreenForm"
                                :key="index">
                                {{ item }}
                                <span style="padding-right: 4px;"
                                    v-if="Screensplicing_update_data[indexsss].ScreenForm.length - 1 != index">+</span>
                            </div>
                        </div>
                    </div>
                    <div class="fx">
                        <div style="padding-right: 30px;"><i @click="addplus(1)" class="el-icon-circle-plus"></i></div>
                        <div><i @click="addplus(2)" class="el-icon-remove"></i></div>
                    </div>
                    <div class="fx">
                        <div class="fx">
                            <div style="width: 50px;">升版：</div>
                            <div class="fx" style="align-items: center;"
                                v-for="(items, indexs) in Screensplicing_update_data[indexsss].ScreenForm"
                                :key="indexs">
                                <div>
                                    <el-input @blur="input_blur(indexs)" @focus="input_focus(indexs)"
                                        oninput="value=value.replace(/[^\d]/g,'')"
                                        v-model="Screensplicing_update_data[indexsss].ScreenForm[indexs]"
                                        @input="input_change(indexs)" style="width: 100%;text-align: center;"
                                        maxlength="1" type="number"></el-input>
                                </div>
                                <span
                                    v-if="Screensplicing_update_data[indexsss].ScreenForm.length - 1 != indexs">+</span>
                            </div>
                        </div>
                    </div>
                    <div class="fx">
                        <div>剩余根数：{{ Screensplicing_update_data[indexsss].surplus }}</div>
                    </div>
                    <div class="fx">
                        <div>转序：<el-input :disabled="Screensplicing_update_data[indexsss].surplus < 1" clearable
                                placeholder="转序" style="width: 140px" size="mini"
                                v-model="Screensplicing_update_data[indexsss].momReorder"></el-input></div>
                    </div>
                </div>

            </div>
        </modals>
    </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import modals from "@/components/modal/modal.vue";
import AutomaticWeldingedit from "./AutomaticWeldingedit.vue";
export default {
    components: {
        VTable, modals,
        AutomaticWeldingedit,
    },
    data() {
        return {
            // 自动焊 升版数据
            Screensplicing_data: [],   //原数据
            Screensplicing_update_data: [],   //新数据
            arrlist: [],
            DataList_index: '-1',
            Screensplicing_index: '-1',
            indexsss: '-1',
            Childleveldata: [],   //存储懒加载二级数据
            handlrow: {},
            cdpandxpstaue: '',
            isPagination: {//分页
                pageNumber: 1,
                pageSize: 5,
                pageSizeOptions: [5, 20, 30, 50, 100],
                total: 0,
            },
            tableDataGP: [],
            monthArr: [],
            formInline: {
                momby1: '',
                beginDate: '',
                momjobnumber: '',
                mompartsdrawingnumber: '',
                searchyear: '',
                searchmonth: '',
            },
            loading: false,
            loading1: false,
            loading2: false,
            tableData: [],
            tableData1: [],
            columns: [
                {
                    label: "项目名称",
                    prop: "momprojectname",
                    align: "center",
                },
                {
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                    // width: '100px',
                },
                {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                    // width: '150px',
                },
                {
                    label: "部件名称",
                    prop: "mompartsdrawingname",
                    align: "center",
                    // width: '160px',
                },
                {
                    label: "项目计划",
                    prop: "scrollplandatestr",
                    align: "center",
                    // with: '200px'
                },
                {
                    label: "总屏数",
                    prop: "zpsnumber",
                    align: "center",
                    // with: '100px',
                },
                // {
                //     label: "累计派发数",
                //     prop: "yxfnumber",
                //     align: "center",
                //     with: '100px',
                // },
                // {
                //     label: "完成量",
                //     prop: "yscnumber",
                //     align: "center",
                //     with: '100px',
                // },

                {
                    label: "状态",
                    prop: "assemblyplanstatus",
                    align: "center",
                    // with: '100px',
                    slot: 'assemblyplanstatus',
                },
            ],
            columns1: [

                {
                    label: "管屏图号",
                    prop: "drawing",
                    align: "center",
                    width: '120'
                }, {
                    label: "批次号",
                    prop: "batchno",
                    align: "center",
                    width: '100'
                }, {
                    label: "零件名称",
                    width: '200',
                    prop: "compname",
                    align: "center",
                }, {
                    label: "零件类别",
                    prop: "ljlb",
                    align: "center",
                    width: '100'
                }, {
                    label: "零件长度",
                    prop: "lengthnum",
                    align: "center",
                    width: '100'
                }, {
                    label: "拼屏形式",
                    prop: "ppxs",
                    align: "center",
                    width: '200'
                }, {
                    label: "接长形式",
                    prop: "jcxs",
                    align: "center",
                    width: '130'
                },
                {
                    label: "计划数",
                    prop: "qty",
                    align: "center",
                    width: '100'
                }, {
                    label: "累计派发数",
                    prop: "momby8",
                    align: "center",
                    width: '100'
                }, {
                    label: "班计划状态",
                    prop: "type",
                    align: "center",
                    slot: 'type',
                    width: '110'
                }, {
                    label: "完成数",
                    prop: "finishqty",
                    align: "center",
                    width: '100'
                }, {
                    label: "计划完成时间",
                    prop: "enddatestr",
                    align: "center",
                    width: '170'
                },
                {
                    label: "层级码",
                    prop: "momlevelcodecj",
                    align: "left",
                    width: '100'
                }

            ],
            multipleSelectiondata: [],
            ScreenFormnumber: '',
            DataList: [],
        }
    },
    created() {
        this.get_month()
        this.getmiandata()

    },
    methods: {
        // 获取所有月份  当前年 月
        get_month() {
            var dataArr = [];
            var data = new Date();
            // 获取当前的年
            // let currentYear = data.getFullYear();
            this.formInline.searchyear = data.getTime()
            // 获取当前的月份
            let currentMonth = data.getMonth() + 1;
            // this.formInline.searchmonth=currentMonth
            data.setMonth(data.getMonth() + 1, 1); //获取到当前月份,设置月份
            for (var i = 0; i < 12; i++) {
                data.setMonth(data.getMonth() - 1); //每次循环一次 月份值减1
                var m = data.getMonth() + 1;
                m = m;
                dataArr.push(m);
            }
            // 根据月份排序
            dataArr.sort((a, b) => {
                return a - b;
            });
            // 在月份后面拼接 月
            let monthArr = []
            dataArr.forEach(item => {
                monthArr.push({
                    id: item,
                    month: item + '月'
                })
            })
            this.monthArr = monthArr
        },
        // 表头样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 900;background-color:#F0F0F1;font-size:15px";
            } else {
                return "color:rgba(0, 0, 0, .65);font-size:14px";
            }
        },
        // 右下角列表懒加载
        async load(tree, treeNode, resolve) {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findCdpAndXpOrderList', {
                componentorderid: tree.componentorderid,
                compname: tree.compname
            })
            if (res.code == 200) {
                if (res.data.length > 0) {
                    res.data.forEach(item => {
                        item.hasChildren = item.haschildren,
                            item.ids = this.generateUUID()
                    })
                }
                resolve(res.data)
            } else {
                resolve([])
            }

        },
        generateUUID() {
            let timestamp = new Date().getTime();
            const uuid = 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, function (c) {
                const r = (timestamp + Math.random() * 16) % 16 | 0;
                timestamp = Math.floor(timestamp / 16);
                return (c === 'x' ? r : (r & 0x3 | 0x8)).toString(16);
            });
            return uuid;
        },
        // 加减操作 1加 2减
        addplus(e) {
            if (e == 1) {
                let numbers = 0
                for (let index = 0; index < this.Screensplicing_update_data[this.indexsss].ScreenForm.length; index++) {
                    if (this.Screensplicing_update_data[this.indexsss].ScreenForm[index]) {
                        numbers += Number(this.Screensplicing_update_data[this.indexsss].ScreenForm[index])
                    }
                }
                if (numbers == this.Screensplicing_update_data[this.indexsss].momRequiredNumber) {
                    this.$message({ message: '剩余根数为0，不能进行新增操作', type: 'error' }); return
                } else {
                    this.Screensplicing_update_data[this.indexsss].ScreenForm.push(this.Screensplicing_update_data[this.indexsss].momRequiredNumber - numbers)
                    let numbers2 = 0
                    for (let index = 0; index < this.Screensplicing_update_data[this.indexsss].ScreenForm.length; index++) {
                        if (this.Screensplicing_update_data[this.indexsss].ScreenForm[index]) {
                            numbers2 += Number(this.Screensplicing_update_data[this.indexsss].ScreenForm[index])
                        }
                    }
                    this.Screensplicing_update_data[this.indexsss].surplus = this.Screensplicing_update_data[this.indexsss].momRequiredNumber - numbers2
                }

            } else {
                if (this.Screensplicing_update_data[this.indexsss].ScreenForm.length == 1) {
                    this.$message({ message: '至少保留一个形式，不能进行移除操作', type: 'error' }); return
                } else {
                    this.Screensplicing_update_data[this.indexsss].ScreenForm.splice(this.Screensplicing_update_data[this.indexsss].ScreenForm.length - 1, 1)
                    let numbers2 = 0
                    for (let index = 0; index < this.Screensplicing_update_data[this.indexsss].ScreenForm.length; index++) {
                        if (this.Screensplicing_update_data[this.indexsss].ScreenForm[index]) {
                            numbers2 += Number(this.Screensplicing_update_data[this.indexsss].ScreenForm[index])
                        }
                    }
                    this.Screensplicing_update_data[this.indexsss].surplus = this.Screensplicing_update_data[this.indexsss].momRequiredNumber - numbers2
                }
            }
        },
        // 获得聚焦的时候
        input_focus(e) {
            this.ScreenFormnumber = this.Screensplicing_update_data[this.indexsss].ScreenForm[e]
        },
        // 升版输入框失去焦点
        input_blur(e) {
            let datalist = JSON.parse(window.localStorage.getItem('Screensplicing_data'))
            let num2 = 0
            this.Screensplicing_update_data[this.indexsss].ScreenForm.forEach(item => {
                if (item) {
                    num2 += Number(item)
                }
            })
            if (!this.Screensplicing_update_data[this.indexsss].ScreenForm[e]) {
                this.Screensplicing_update_data[this.indexsss].ScreenForm[e] = datalist[this.indexsss].ScreenForm[e] || this.Screensplicing_update_data[this.Screensplicing_index].momRequiredNumber - num2
            }
            this.Screensplicing_update_data[this.indexsss].surplus = this.Screensplicing_update_data[this.indexsss].momRequiredNumber - num2
            this.$forceUpdate()
        },
        // 升版输入框输入
        input_change(e) {
            let [num, num2] = [0, 0]
            let datalist = JSON.parse(window.localStorage.getItem('Screensplicing_data'))
            if (this.Screensplicing_update_data[this.indexsss].ScreenForm[e] < 1 && this.Screensplicing_update_data[this.indexsss].ScreenForm[e]) {
                this.Screensplicing_update_data[this.indexsss].ScreenForm[e] = datalist[this.indexsss].ScreenForm[e]
                this.Screensplicing_update_data[this.indexsss].ScreenForm.forEach(item => {
                    if (item) {
                        num2 += Number(item)
                    }
                })
                this.Screensplicing_update_data[this.indexsss].surplus = this.Screensplicing_update_data[this.indexsss].momRequiredNumber - num2
            } else {
                this.Screensplicing_update_data[this.indexsss].ScreenForm.forEach(item => {
                    if (item) {
                        num += Number(item)
                    }
                })
                if (!this.Screensplicing_update_data[this.indexsss].ScreenForm[e]) {
                    this.Screensplicing_update_data[this.indexsss].surplus = num; return
                }

                if (num > this.Screensplicing_update_data[this.indexsss].momRequiredNumber) {
                    this.$message({ message: '升版数量不能大于根数', type: 'error' });
                    // setTimeout(() => {
                    if (this.Screensplicing_update_data[this.indexsss].ScreenForm.length == 1) {
                        this.Screensplicing_update_data[this.indexsss].ScreenForm[e] = this.Screensplicing_update_data[this.indexsss].momRequiredNumber
                    } else {
                        this.Screensplicing_update_data[this.indexsss].ScreenForm[e] = this.ScreenFormnumber
                    }

                    // this.Screensplicing_update_data[this.Screensplicing_index].ScreenForm[e]=datalist[this.Screensplicing_index].ScreenForm[e]
                    // }, 100);
                }
                this.Screensplicing_update_data[this.indexsss].ScreenForm.forEach(item => {
                    if (item) {
                        num2 += Number(item)
                    }
                })
                this.Screensplicing_update_data[this.indexsss].surplus = this.Screensplicing_update_data[this.indexsss].momRequiredNumber - num2
            }

        },
        // 自动焊选择拼屏数据
        Screensplicing_change(item, index, indexs) {
            let indexsss = ''
            this.Screensplicing_data.forEach((items, index) => {
                if (item.id == items.id) {
                    indexsss = index
                }
            })
            this.indexsss = indexsss
            this.DataList_index = index
            this.Screensplicing_index = indexs
        },
        // 自动焊升版弹窗关闭
        cancellation() {
            this.DataList = []
            this.indexsss = '-1'
            this.DataList_index_index = '-1',
                this.Screensplicing_index = '-1',
                window.localStorage.removeItem('Screensplicing_data')
            this.Screensplicing_update_data = []
            this.Screensplicing_data = []
            this.$refs.modals.modal_show = false
        },
        // 自动焊升版弹窗确定
        async savechange() {
            if (this.Screensplicing_update_data.length == 0) {
                this.$message({ message: '暂无可升版的数据!', type: 'error' }); return
            }
            let zdhBlankingDetails = []
            let incrementedNumbers = this.Screensplicing_update_data.map((item) => {
                const obj = { ...item, like: 'eat' };
                return obj;
            });
            incrementedNumbers.forEach(item => {
                item.ScreenForm = item.ScreenForm.join('+')
                zdhBlankingDetails.push({
                    'id': item.id,
                    'MomSplicingScreenGroup': item.momSplicingScreenGroup,
                    'MomSplicingScreenForm': item.momSplicingScreenForm,
                    'MomSmallScreenForm': item.momSmallScreenForm,
                    'MomRequiredNumber': item.momRequiredNumber,
                    'MomRequiredLength': item.momRequiredLength,
                    'MomReorderNumber': item.surplus,
                    'MomReorder': item.momReorder,
                    'newSplicingScreenForm': item.ScreenForm
                })
            })
            let datas = {
                'componentOrderId': this.multipleSelectiondatadata[0].componentorderid,   //零件订单ID
                'jobNumber': this.multipleSelectiondata[0].momjobnumber,  //工号
                'partsDrawingNumber': this.multipleSelectiondata[0].mompartsdrawingnumber,  //部件图号
                'componentDrawingNumber': this.multipleSelectiondata[0].drawing,  //零件图号
                zdhBlankingDetails: zdhBlankingDetails
            }
            const loading = this.$loading({
                lock: true,
                text: "升版中...",
                spinner: "el-icon-loading",
            });
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/blankingUpgraded/zdh/upgrade', datas)
            loading.close();
            if (res.status != 500) {
                this.$message({ message: '升版成功！', type: 'success' });
                this.cancellation()
                this.handleRowClickGP(this.multipleSelectiondata[0])
            }

        },
        toggleExpandChangeEvent({ row, expanded }) {
            const $table = this.$refs.xTable
            // console.log('节点展开事件', expanded, '获取父节点：', $table.getParentRow(row))
        },
        // 查询右下角列表
        async handleRowClickGP(row) {
            return
            this.loading2 = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findCdpAndXpOrderList', {
                componentorderid: row.componentorderid,
                compname: row.compname
            })
            this.tableData1 = []
            if (res.data.length > 0) {
                res.data.forEach(item => {
                    item.hasChildren = item.haschildren
                    item.ids = this.generateUUID()
                })
            }
            this.tableData1 = res.data
            this.loading2 = false
        },
        async getmiandata() {
            // 调用参数封装方法
            this.loading = true
            this.tableDataGP = []
            let datas={
                momby1: this.formInline.momby1,
                scrollplandatestr1: this.formInline.beginDate ? this.formInline.beginDate[0] : null,
                scrollplandatestr2: this.formInline.beginDate ? this.formInline.beginDate[1] : null,
                momjobnumber: this.formInline.momjobnumber,
                mompartsdrawingnumber: this.formInline.mompartsdrawingnumber,
                searchyear:this.formInline.searchyear,
                searchmonth:this.formInline.searchmonth+''
            }
            if(datas.searchyear){
                var data = new Date(datas.searchyear);
                datas.searchyear = data.getFullYear()+'';
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findPartPlanListYbz' + "/" +
            this.isPagination.pageSize + "/" + this.isPagination.pageNumber, datas)
            this.tableData = res.data
            this.isPagination.total = res.totality
            this.loading = false

        },
        // 查询落料单详情
        async get_blankingDetail() {
            const loading = this.$loading({
                lock: true,
                text: "加载中...",
                spinner: "el-icon-loading",
            });
            let res = await this.$get('/api/dgmompt/dgmomgl/v1.0/blankingUpgraded/zdh/blankingDetail/' + this.multipleSelectiondata[0].componentorderid)
            loading.close();
            if (res.zdhBlankingDetails) {
                if (res.zdhBlankingDetails.length > 0) {
                    res.zdhBlankingDetails.forEach(item => {
                        item.surplus = 0
                        item.nums = 0
                        item.ScreenForm = item.momSplicingScreenForm.split('+')
                        item.ScreenForm.forEach(items => {
                            if (items) {
                                item.nums += Number(items)
                                item.surplus = Number(item.momRequiredNumber) - Number(item.nums)
                            }
                        })

                    })
                    res.zdhBlankingDetails.sort((a, b) => a.momSplicingScreenGroup.localeCompare(b.momSplicingScreenGroup))

                    const groupedArray = res.zdhBlankingDetails.reduce((result, currentObject) => {
                        const numValue = currentObject.momSplicingScreenGroup;
                        // 检查结果数组中是否已存在与当前对象 num 属性值相同的子数组
                        const foundIndex = result.findIndex(group => group.length > 0 && group[0].momSplicingScreenGroup === numValue);
                        if (foundIndex !== -1) {
                            result[foundIndex].push(currentObject);
                        } else {
                            result.push([currentObject]);
                        }

                        return result;
                    }, []);
                    groupedArray.forEach(item => {
                        item.title = []
                        item.sort((a, b) => { return a.momSplicingScreenOrder - b.momSplicingScreenOrder; });
                        item.forEach((items, indexs) => {
                            item.title.push(items.momSplicingScreenForm)
                        })
                    })
                    this.DataList = groupedArray
                }

                window.localStorage.setItem('Screensplicing_data', JSON.stringify(res.zdhBlankingDetails))

                this.Screensplicing_data = res.zdhBlankingDetails
                this.Screensplicing_update_data = res.zdhBlankingDetails
            } else {
                this.Screensplicing_data = []
            }
        },
        // 点击 1升版 2自动焊计划
        async ZDHPlan_click(e) {
            if (e == 1) {
                const loading = this.$loading({
                    lock: true,
                    text: "获取中...",
                    spinner: "el-icon-loading",
                });
                let res = await this.$get('/api/dgmompt/dgmomgl/v1.0/blankingUpgraded/zdh/upgradeVerification/' + this.multipleSelectiondata[0].componentorderid)
                loading.close();
                if (res == true) {
                    this.get_blankingDetail()
                    this.$refs.modals.modal_show = true
                } else {
                    this.$message({ message: '该管屏下有次大屏或小屏派工单已报工!', type: 'error' });
                }

            } else {
                this.$refs.AutomaticWeldingedit.init(this.multipleSelectiondata)
            }
        },
        // 自动焊弹窗操作时间
        search_change(e){
            if(e == 1){
                this.getmiandata()
            }else{
                this.search_click2()
            }
        },
        // 查询二级数据列表
        async search_click2() {
            this.loading1 = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findGpAndCdpAndXpOrderList', this.handlrow)
            this.loading1 = false
            if (res.code == 200) {
                if (res.data.length > 0) {
                    res.data.forEach(items => {
                        items.enddatestr = items.enddatestr.substring(0, 10)
                        if (!items.momby8 || items.momby8 == 0) {
                            items.type = '未下发'
                        } else if (items.qty == items.momby8) {
                            items.type = '已全部下发'
                        } else if (items.qty > items.momby8) {
                            items.type = '部分已下发'
                        }
                    })
                }
                this.tableDataGP = res.data
                this.tableDataGP.forEach(item => {
                    this.$nextTick(() => {
                        this.$refs.handleRowkGP.$refs.multipleTable.toggleRowSelection(item, true)
                    })
                })

            } else {
                this.tableDataGP = []
            }
        },
        async search_click() {
            this.handlrow = {}
            this.tableData1 = []
            this.isPagination.pageNumber = 1
            this.getmiandata()
        },
        // 一页显示条数
        handlePageSize(e) {
            // console.log("一页显示条数", e);
            this.isPagination.pageSize = e;
            this.getmiandata()
        },
        handlePageNumber(e) {
            // console.log("页码", e);
            this.isPagination.pageNumber = e;
            this.getmiandata()
        },
        async handleRowClick(row) {
            if (row == 1) {

            } else {
                this.cdpandxpstaue = ''
                this.handlrow = row
            }
            this.tableData1 = []
            this.loading1 = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findGpAndCdpAndXpOrderList', this.handlrow)
            this.loading1 = false
            if (res.code == 200) {
                if (res.data.length > 0) {
                    res.data.forEach(items => {
                        items.enddatestr = items.enddatestr.substring(0, 10)
                        if (!items.momby8 || items.momby8 == 0) {
                            items.type = '未下发'
                        } else if (items.qty == items.momby8) {
                            items.type = '已全部下发'
                        } else if (items.qty > items.momby8) {
                            items.type = '部分已下发'
                        }
                    })
                }
                this.tableDataGP = res.data
                this.tableDataGP.forEach(item => {
                    this.$nextTick(() => {
                        this.$refs.handleRowkGP.$refs.multipleTable.toggleRowSelection(item, true)
                    })
                })
            } else {
                this.tableDataGP = []
            }
        },
        handleSelectionChange(val) {
            this.multipleSelectiondata = val;
        }
    }
}
</script>
<style>
.update_data>.fx>.fx>.fx>div {
    height: 25px;
    width: 60px;
    border: 1px solid #999;
    display: flex;
    align-items: center;
    justify-content: center;
}

.update_data>.fx>div>i {
    cursor: pointer;
    font-size: 20px;
}

.update_data>.fx {
    padding-bottom: 10px;
}

.update_data {
    padding-top: 20px;
}

.modalcent>div {
    width: 70px;
}

.modalcent {
    padding-top: 8px;
    padding-left: 8px;
}

.modal_centeractive {
    width: 160px;
    border: 1px solid var(--color);
    background-color: var(--Qcolor);
    /* border: 1px solid #999; */
    border-radius: 3px;
    margin: 10px 10px 0 0;
    padding-bottom: 8px;
    cursor: pointer;
}

.modal_center {
    width: 160px;
    /* border: 1px solid var(--color); */
    border: 1px solid #999;
    border-radius: 3px;
    margin: 10px 10px 0 0;
    padding-bottom: 8px;
    cursor: pointer;
}

.modal_center_box {
    width: 100%;
    /* display: flex;
    flex-wrap: wrap; */
    font-size: 13px;
}

.modal_header_view>div {
    padding-right: 30px;
}

.modal_header_view {
    width: 100%;
    display: flex;
    align-items: center;
}

#spmain {
    padding: 10px
}

.MainHeader {
    display: flex;
    justify-content: space-between
}
</style>