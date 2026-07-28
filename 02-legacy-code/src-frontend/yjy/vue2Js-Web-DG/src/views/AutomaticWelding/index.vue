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
                            <el-select @change="search_click" style="width:120px" clearable placeholder="状态" v-model="formInline.momby1">
                                <el-option label="未编制" value="0">
                                </el-option>
                                <el-option label="部分编制" value="1">
                                </el-option>
                                <el-option label="已编制" value="2">
                                </el-option>
                            </el-select>
                        </el-form-item>
                        <el-form-item label="计划年度：">
                            <el-date-picker style="width:100px" v-model="formInline.searchyear" @change="search_click" type="year"  placeholder="年度">
                        </el-date-picker>
                        </el-form-item>
                        <!-- filterable -->
                        <el-form-item label="计划月度：">
                            <el-select style="width:100px" v-model="formInline.searchmonth" @change="search_click"  clearable size="mini" placeholder="月度">
                            <el-option  v-for="(item,index) in monthArr" :key="index" :label="item.month" :value="item.id"></el-option>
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
                        <h4>自动焊计划编制</h4>
                    </div>
                </div>
                <VTable :highlightCurrentRow="true" :height="'30vh'"  :selectable="selectable" :Singlerow="true"  :handleRow="true" isType="selection" :isBorder="true" :loading="loading"
                    :columns="columns" :table-data="tableData" :isPagination="isPagination"
                    @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber" @row-click="handleRowClick">
                    <template slot="momby1" slot-scope="{row}">
                        <el-tag v-if="row.momby1 == '0'" type="warning" effect="dark">未编制</el-tag>
                        <el-tag v-if="row.momby1 == '1'" type="" effect="dark">部分编制</el-tag>
                        <el-tag v-if="row.momby1 == '2'" type="success" effect="dark">已编制</el-tag>
                    </template>
                </VTable>
                <div class="fx-b-c">
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>自动焊明细</h4>
                        <el-select style="padding-left:20px" clearable placeholder="状态" v-model="cdpandxpstaue"
                            @change="handleRowClick(1)" :disabled="!handlrow.id">
                            <el-option label="未编制" value="0">
                            </el-option>
                            <el-option label="已编制" value="1">
                            </el-option>
                            <el-option label="部分编制" value="2">
                            </el-option>
                        </el-select>
                        <button class="btn bgcolor" v-if="tableDataGP.length>0" style="margin-left: 10px;" v-preventReClick
                             :disabled="tableDataGP.length==0" icon="el-icon-search" @click="ZDHPlan_click(4)">{{tabledataform.momby10==0?'同步':'全选'}}</button>
                             <button class="btn bgcolor" v-if="tableDataGP.length>0" style="margin-left: 10px;" v-preventReClick
                                :disabled="multipleSelection.length==0" icon="el-icon-search" @click="ZDHPlan_click(7)">计划转跨</button>
                    </div>
                    <div>
                        <button class="btn  bgcolor" style="margin-right: 10px;"
                            :disabled="multipleSelection.length != 1" v-preventReClick icon="el-icon-search"
                            @click="ZDHPlan_click(1)">升版</button>
                        <button class="btn  bgcolor" style="margin-right: 10px;" :disabled="multipleSelection.length == 0" v-preventReClick
                            icon="el-icon-search" @click="ZDHPlan_click(3)">自动焊计划(AB跨)</button>
                        <button class="btn  bgcolor" style="margin-right: 10px;" :disabled="multipleSelection.length == 0" v-preventReClick
                            icon="el-icon-search" @click="ZDHPlan_click(2)">自动焊计划(BC跨)</button>
                            <!-- <button class="btn  bgcolor" style="margin-right: 10px;" :disabled="multipleSelection.length == 0" v-preventReClick
                            icon="el-icon-search"  @click="ZDHPlan_click(5)">自动焊计划(AB跨重发)</button>
                        <button class="btn  bgcolor" :disabled="multipleSelection.length == 0" v-preventReClick
                            icon="el-icon-search" @click="ZDHPlan_click(6)">自动焊计划(BC跨重发)</button> -->
                    </div>
                </div>
                <el-row :gutter="20">
                    <el-col :span="10">
                        <!-- @row-click="handleRowClickGP" -->
                        <VTable :highlightCurrentRow="true" ref="tableDataGPref" :selectable="selectable" :isBorder="true" :handleRow="true" isType="selection"
                            @selection-change="handleSelectionChange" @row-click="handleRowClickGP_change" :loading="loading1" :columns="columns1"
                            :table-data="tableDataGP" :height="'400px'" >
                            <template slot="cdpandxpstaue" slot-scope="{row}">
                                <el-tag v-if="row.cdpandxpstaue == '1'" type="success" effect="dark">已编制</el-tag>
                                <el-tag v-else-if="row.cdpandxpstaue == '2'" type="" effect="dark">部分编制</el-tag>
                                <el-tag v-else type="warning" effect="dark">未编制</el-tag>
                            </template>
                        </VTable>
                    </el-col>
                    <el-col :span="14">
                        <div v-loading="loading2">
                            <el-table :data="tableData1"   :cell-style="{ padding: '6px 0', 'font-size': '14px' }"
                                style="width: 100%" row-key="ids" height="400px" border lazy :load="load" :default-expand-all="true"
                                :tree-props="{ children: 'children', hasChildren: 'hasChildren' }"
                                :header-cell-style="tableHeaderColor">
                                <el-table-column type="index" align="center" label="序号" width="60"></el-table-column>
                                <el-table-column prop="compname" align="center" label="管屏名称"
                                    width="240"></el-table-column>
                                <el-table-column prop="drawing" align="center" label="管屏图号"
                                    width="120"></el-table-column>
                                <el-table-column prop="lengthnum" align="center" label="长度"
                                    width="100"></el-table-column>
                                <!-- <el-table-column prop="cdpandxpstaue" align="center" label="编制状态" width="100">
                                    <template slot-scope="{row}">
                                        <el-tag v-if="row.cdpandxpstaue == '1'" type="success" effect="dark">已编制</el-tag>
                                        <el-tag v-else-if="row.cdpandxpstaue == '2'" type="" effect="dark">部分编制</el-tag>
                                        <el-tag v-else type="warning" effect="dark">未编制</el-tag>
                                    </template>
                                </el-table-column> -->
                                <!-- <el-table-column prop="batchno" align="center" label="批次号" width="90"></el-table-column> -->
                                <el-table-column prop="ppxs" align="center" label="拼屏形式" width="200"></el-table-column>
                                <el-table-column prop="qty" align="center" label="屏数" width="90"></el-table-column>
                                <el-table-column prop="finishqty" align="center" label="完成数量"
                                    width="100"></el-table-column>
                                <el-table-column prop="enddatestr" align="center" label="计划完成时间"
                                    width="170"></el-table-column>
                                    <!-- <el-table-column prop="momlevelcodecj" align="center" label="层级码"
                                    width="120"></el-table-column> -->
                            </el-table>
                            <!-- <vxe-table height="400px" border resizable ref="xTable"
                                :tree-config="{ transform: true, rowField: 'id', parentField: 'parentId' }"
                                :data="tableData1" @toggle-tree-expand="toggleExpandChangeEvent">
                                <vxe-column type="seq" title="序号" tree-node width="90"></vxe-column>
                                <vxe-column field="drawing" title="管屏图号"></vxe-column>
                                <vxe-column field="compname" width="200" title="零件名称"></vxe-column>
                                <vxe-column field="ppxs" title="拼屏形式"></vxe-column>
                                <vxe-column field="qty" title="屏数" width="100px"></vxe-column>
                                <vxe-column field="finishqty" title="完成数量" width="100px"></vxe-column>
                                <vxe-column field="enddatestr" title="计划完成时间"></vxe-column>
                            </vxe-table> -->
                        </div>
                    </el-col>
                </el-row>
            </el-main>
        </el-container>
        <AutomaticWeldingedit ref="AutomaticWeldingedit" @search_click="search_click"></AutomaticWeldingedit>
        <modals ref="modals" modal_title="自动焊升版" @cancellation="cancellation" @save="savechange" save_title="升版"
            modal_width="80%">
            <div style="height: 64vh;overflow: auto;">
                <!-- header -->
                <div class="modal_header_view" v-if="multipleSelection.length > 0">
                    <div>工号：{{ multipleSelection[0].momjobnumber }}</div>
                    <div>部件图号：{{ multipleSelection[0].mompartsdrawingnumber }}</div>
                    <div>零件图号：{{ multipleSelection[0].drawing }}</div>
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
                    <div v-if="Screensplicing_data.length == 0" style="text-align: center;padding: 100px 0;width: 100%;">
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
                                v-for="(items, indexs) in Screensplicing_update_data[indexsss].ScreenForm" :key="indexs">
                                <div>
                                    <el-input @blur="input_blur(indexs)" @focus="input_focus(indexs)"
                                        oninput="value=value.replace(/[^\d]/g,'')"
                                        v-model="Screensplicing_update_data[indexsss].ScreenForm[indexs]"
                                        @input="input_change(indexs)" style="width: 100%;text-align: center;"
                                        maxlength="1" type="number"></el-input>
                                </div>
                                <span v-if="Screensplicing_update_data[indexsss].ScreenForm.length - 1 != indexs">+</span>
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
            tabledataform:{},   //主列表当前行点击的数据
            // 自动焊 升版数据
            selectable:true,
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
            monthArr:[],
            formInline: {
                momby1: '',
                beginDate: '',
                momjobnumber: '',
                mompartsdrawingnumber: '',
                searchyear:'',
                searchmonth:'',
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
                },
                {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                },
                {
                    label: "部件名称",
                    prop: "mompartsdrawingname",
                    align: "center",
                },
                {
                    label: "项目计划",
                    prop: "scrollplandatestr",
                    align: "center",
                },
                {
                    label: "总屏数",
                    prop: "zpsnumber",
                    align: "center",
                },
                {
                    label: "已编制量",
                    prop: "yxfnumber",
                    align: "center",
                },
                {
                    label: "状态",
                    prop: "momby1",
                    align: "center",
                    slot: 'momby1',
                },
            ],
            columns1: [
                {
                    label: "管屏名称",
                    prop: "compname",
                    align: "center",
                    width: '180'
                }, {
                    label: "管屏图号",
                    prop: "drawing",
                    align: "center",
                    // width: '130'

                },
                 {
                   
                    label: "批次号",
                    prop: "batchno",
                    align: "center",
                },
                {
                   
                   label: "当前跨",
                   prop: "momby10",
                   align: "center",
               },
                {
                    label: "编制状态",
                    prop: "cdpandxpstaue",
                    align: "center",
                    slot: 'cdpandxpstaue'
                },
            ],
            multipleSelection: [],
            ScreenFormnumber: '',
            DataList: [],
            change_num:0,
            tongbu:''
        }
    },
    created() {
        this.get_month();
        this.getmiandata()

    },
    methods: {
        // 获取所有月份  当前年 月
        get_month(){
        var dataArr = [];
        var data = new Date();
        // 获取当前的年
        // let currentYear = data.getFullYear();
        this.formInline.searchyear=data.getTime()
        // 获取当前的月份
        let currentMonth = data.getMonth() + 1;
        // this.formInline.searchmonth=currentMonth
        data.setMonth(data.getMonth() + 1, 1); //获取到当前月份,设置月份
        for (var i = 0; i < 12; i++) {
            data.setMonth(data.getMonth()- 1); //每次循环一次 月份值减1
            var m = data.getMonth() + 1;
            m = m;
            dataArr.push(m);
        }
        // 根据月份排序
        dataArr.sort((a, b) => {
            return a - b;
            });
        // 在月份后面拼接 月
        let monthArr=[]
        dataArr.forEach(item=>{ 
            monthArr.push({
            id:item,
            month:item+'月'
            })
        })
        this.monthArr=monthArr
        },
       
        leftheaderStyle({ row, column, rowIndex, columnIndex }) {
        if (columnIndex === 0) {
            return "seltAllbtnDis";
        }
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
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findCdpAndXpOrderList/0', {
                componentorderid: tree.componentorderid,
                compname: tree.compname,
                momlevelcodecj:tree.momlevelcodecj
            })
            if (res.code == 200) {
                if (res.data.length > 0) {
                    res.data.forEach(item => {
                        item.enddatestr=item.enddatestr.substring(0,10)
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
            this.DataList=[]
            this.indexsss='-1'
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
                'componentOrderId': this.multipleSelection[0].componentorderid,   //零件订单ID
                'jobNumber': this.multipleSelection[0].momjobnumber,  //工号
                'partsDrawingNumber': this.multipleSelection[0].mompartsdrawingnumber,  //部件图号
                'componentDrawingNumber': this.multipleSelection[0].drawing,  //零件图号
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
                this.handleRowClickGP(this.multipleSelection[0],0)
            }

        },
    
        toggleExpandChangeEvent({ row, expanded }) {
            const $table = this.$refs.xTable
            // console.log('节点展开事件', expanded, '获取父节点：', $table.getParentRow(row))
        },
        // 自动查询右侧数据第一级
        async get_right_data(e){
            let arr= []
             this.tableData1.forEach((item)=>{
                if(item.ljlb=='次大屏'){
                    arr.push(this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findCdpAndXpOrderList/'+e, {
                        componentorderid: item.componentorderid,
                        compname: item.compname,
                        momlevelcodecj:item.momlevelcodecj,
                        partorderplanid:item.partorderplanid
                    }))
                }
                
                return 
                // console.log('自动查询第二级数据',res)
                // if (res.code == 200) {
                //     if (res.data.length > 0) {
                //         res.data.forEach(items => {
                //             items.enddatestr=items.enddatestr.substring(0,10)
                //             items.hasChildren = items.haschildren,
                //             items.ids = this.generateUUID()
                //         })
                //         item.children=res.data
                //     }
                // } else {
                   
                // }
            })
           await Promise.all(arr).then(res=>{
            res.forEach((it,ins)=>{
                 if (it.code == 200&& it.data.length > 0) {
                        // this.tableData1.forEach(item=>{
                        //     if(item.ljlb=='次大屏'){
                                    it.data.forEach(items => {
                                            items.enddatestr=items.enddatestr.substring(0,10)
                                            items.hasChildren = items.haschildren,
                                            items.ids = this.generateUUID()
                                    })
                                // item.children=it.data
                        //     }
                        // })
                       
                } 
            })
            for (let index = 0; index < res.length; index++) {
                this.tableData1.some(item=>{
                            if(item.ljlb=='次大屏'&&item.children.length==0&&item.haschildren==true){
                                item.children=res[index].data;
                                return true
                            }
                })
            }
             
            })
            
        },
        // 查询右下角列表
        async handleRowClickGP(row,e) {
            this.loading2 = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findCdpAndXpOrderList/'+e, {
                componentorderid: row.componentorderid,
                compname: row.compname,
                momlevelcodecj:row.momlevelcodecj,
                partorderplanid:row.partorderplanid
            })
            this.tableData1 = []
            if (res.data.length > 0) {
                res.data.forEach(item => {
                    item.enddatestr=item.enddatestr.substring(0,10)
                    item.hasChildren = false
                    item.ids = this.generateUUID()
                    item.children=[]
                })
            }
            this.tableData1 = res.data
            if( res.data.length>0){
                this.get_right_data(e);
            }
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
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findPartPlanList' + "/" +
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
            let res = await this.$get('/api/dgmompt/dgmomgl/v1.0/blankingUpgraded/zdh/blankingDetail/' + this.multipleSelection[0].componentorderid)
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
        // 点击 1升版 2自动焊计划AB 3 自动焊计划BC  4同步焊缝 5自动焊计划AB重发 6自动焊计划BC重发 7计划转跨
        async ZDHPlan_click(e) {
            if (e == 1) {
                const loading = this.$loading({
                    lock: true,
                    text: "获取中...",
                    spinner: "el-icon-loading",
                });
                let res = await this.$get('/api/dgmompt/dgmomgl/v1.0/blankingUpgraded/zdh/upgradeVerification/' + this.multipleSelection[0].componentorderid)
                loading.close();
                if (res == true) {
                    this.get_blankingDetail()
                    this.$refs.modals.modal_show = true
                } else {
                    this.$message({ message: '该管屏下有次大屏或小屏派工单已报工!', type: 'error' });
                }

            } else if(e==2||e==3){
                for (let index = 0; index < this.multipleSelection.length; index++) {
                   if(this.multipleSelection[index].cdpandxpstaue==1){
                    this.$message({ message: '已选的自动焊明细数据当中包含了【已编制】，请重新选择！', type: 'error' });return
                   }
                }
                let types=e==2?'BC':'AB'
                this.$refs.AutomaticWeldingedit.init(this.multipleSelection,types)
            }else if(e==4){
                // 0同步 1全选
                if(this.tabledataform.momby10==0){
                    this.tongbu=''
                    if(this.tableDataGP.length==0){
                        this.$message({ message: '暂无可同步数据!', type: 'error' });return
                    }
                    this.change_num==0
                    this.multipleSelection.forEach(item=>{
                        this.$refs.tableDataGPref.$refs.multipleTable.toggleRowSelection(item,false)
                    })
                    this.tableDataGP.forEach((item,index)=>{
                        this.synchronization(item,index,1)
                    })
                }else{
                    this.tongbu=1
                    this.tableDataGP.forEach(item=>{
                        this.$refs.tableDataGPref.$refs.multipleTable.toggleRowSelection(item,true)
                    })
                }
               
               
            }else if(e==5||e==6){
                for (let index = 0; index < this.multipleSelection.length; index++) {
                   if(this.multipleSelection[index].cdpandxpstaue!=1){
                    this.$message({ message: '已选的自动焊明细数据当中包含了【未编制】，请重新选择！', type: 'error' });return
                   }
                }
                let types=e==6?'BC':'AB'
                this.$refs.AutomaticWeldingedit.init(this.multipleSelection,types,'重发')
            }else if(e==7){
                for (let index = 0; index < this.multipleSelection.length; index++) {
                    if(this.multipleSelection[index].momby10!='BC'){
                        this.$message({ message: '只能操作BC跨的计划转到AB跨的计划', type: 'error' });return
                    }
                }
                this.$confirm('是否确认转化?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    
                    this.automaticWeldingZk()
                }).catch(() => {});
             
                
            }
        },
        async automaticWeldingZk(){
            const loading = this.$loading({
                    lock: true,
                    text: "转跨中...",
                    spinner: "el-icon-loading",
                });
                let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/automaticWeldingZk',this.multipleSelection)
                loading.close();
                if (res.code == 200) {
                    this.$message({message: res.msg,type: 'success'});
                    this.tableData1 = []
                    this.loading1 = true
                    let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findGpOrderList', {
                        partorderplanid: this.handlrow.id,
                        cdpandxpstaue: this.cdpandxpstaue
                    })
                    this.loading1 = false
                    this.tableDataGP = res1.data
                } else {
                    this.$message({message: res.msg,type: 'error'});
                }
        },
         // 自动查询右侧数据第一级
         async synchronization_right(list,index,e){
            let arr= []
            let loading = this.$loading({
                    lock: true,
                    text: "正在执行同步...",
                    spinner: "el-icon-loading",
                });
            list.forEach((item)=>{
                arr.push(this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findCdpAndXpOrderList/'+e, {
                    componentorderid: item.componentorderid,
                    compname: item.compname,
                    momlevelcodecj:item.momlevelcodecj,
                    partorderplanid:item.partorderplanid
                }))
            })
           await Promise.all(arr).then(res=>{})
            this.change_num++
            if(this.tableDataGP.length==this.change_num){
                this.$message({ message: '数据同步完成!', type: 'success' });
                this.tabledataform.momby10=1
                this.tableData.forEach((item,index)=>{
                    if(this.tabledataform.id==item.id){
                        this.tableData[index].momby10=1
                    }
                })
                this.$forceUpdate()
                this.tableDataGP.forEach(item=>{
                    this.$refs.tableDataGPref.$refs.multipleTable.toggleRowSelection(item)
                })
            }
            loading.close();
        },
        // 同步焊缝
         async synchronization(row,index,e) {
            let loading = this.$loading({
                    lock: true,
                    text: "加载中...",
                    spinner: "el-icon-loading",
                });
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findCdpAndXpOrderList/'+e, {
                componentorderid: row.componentorderid,
                compname: row.compname,
                momlevelcodecj:row.momlevelcodecj,
                partorderplanid:row.partorderplanid
            })
            loading.close();
            if (res.data.length > 0) {
                res.data.forEach(item => {
                    item.enddatestr=item.enddatestr.substring(0,10)
                    item.hasChildren = false
                    item.ids = this.generateUUID()
                    item.children=[]
                })
            }else{
                this.$message({ message: '暂无可同步数据!', type: 'error' });
            }
           
            if( res.data.length>0){
                this.synchronization_right(res.data,index,e);
            }
            
        },
        // 查询
        search_click() {
            this.handlrow = {}
            this.tableData1=[]
            this.isPagination.pageNumber=1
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
            this.tabledataform=row
            this.change_num=0
            if (row == 1) {

            } else {
                this.cdpandxpstaue = ''
                this.handlrow = row
            }

            this.tableData1 = []
            this.loading1 = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/findGpOrderList', {
                partorderplanid: this.handlrow.id,
                cdpandxpstaue: this.cdpandxpstaue
            })
            this.loading1 = false
            this.tableDataGP = res.data
        },
        // 左下角行点击事件
        handleRowClickGP_change(){
            this.change_num=0
            this.tongbu=''
        },
        handleSelectionChange(val) {
            this.multipleSelection = val;
            if(this.tongbu!=1){
                if(val.length>0&&this.change_num==0){
                    this.handleRowClickGP(this.multipleSelection[this.multipleSelection.length-1],0)
                }
            }
           
            
        }
    }
}
</script>
<style>
::v-deep .el-table__header-wrapper .el-checkbox{
    visibility: hidden;
    /* display: none; */
}
::v-deep .seltAllbtnDis .cell {
    visibility: hidden;
  }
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