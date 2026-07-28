<template>
    <div >  
         <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
                <div class="fx fx-evenlen" style="width: 100%">
                    <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                        <div class="flex header_view">
                            <div>
                                工号：
                                <el-input style="width: 140px" v-model="queryVo.jobNumber" clearable
                                    @keyup.enter.native="loadData(1)" placeholder="工号" size="mini"></el-input>
                            </div>
                            <div>
                                部件图号：
                                <el-input style="width: 140px" v-model="queryVo.partDrawingNum" clearable
                                    @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
                            </div>
                            <!-- <div>
                    状态：
                    <el-select
                        style="width: 150px"
                        v-model="queryVo.delegateIssue"
                        @change="loadData(1)"
                        clearable
                        size="mini"
                        placeholder="状态"
                    >
                        <el-option label="未下发" value="0">未下发</el-option>
                        <el-option label="已下发" value="3">部分下发</el-option>
                        <el-option label="已下发" value="1">已下发</el-option>
                    </el-select>
                    </div> -->
                        </div>
                    </el-form>
                    <div class="solution-header fx-e-c">
                        <div class="fx fx-group flex" style="align-items: center">
                            <el-button size="small" @click="loadData(1)">筛选</el-button>
                            <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
                                <span class="icon iconfont">&#xe6b1;</span>
                            </button>
                        </div>
                    </div>
                </div>
            </div>
        <!-- 主页表格 -->
        <div class="main-table">
            <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
                <div class="fx" style="align-items: baseline">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>附件焊缝建模</h4>
                </div>
                <div class="fx fx-group">
                    <!-- <el-button
            size="small"
            :disabled="selectData.length == 0"
            @click="inspectclick(3)"
            >生成Excel</el-button
          > -->
                </div>
            </div>
            <!-- 表格主体-->
            <div class="table-body fx-fill">
                    <VTable :isBorder="true" :handleRow="true" isType="checkbox" :Singlerow="true" :columns="columns1"
                        ref="multipleTable1" height="34vh" :table-data="tableData" @handleRowClick="handleRowClick"
                        @checkbox-change="handleRowClick" :isPagination="isPagination" @handlePageSize="handlePageSize"
                        @handlePageNumber="handlePageNumber" @selection-change="handleSelectionChange">
                        <!-- <template slot="delegateIssue" slot-scope="{ row }">
                            <el-tag type="success" size="mini" v-if="row.delegateIssue == 1" effect="dark">已下发</el-tag>
                            <el-tag type="" size="mini" v-if="row.delegateIssue == 3" effect="dark">部分下发</el-tag>
                            <el-tag type="warning" size="mini"
                                v-if="row.delegateIssue == 0 || row.delegateIssue == null" effect="dark">未下发</el-tag>
                        </template> -->
                        <template slot="action" slot-scope="{ row }">
                            <el-button size="mini" type="primary" @click.stop="handleClick(row)">编辑焊缝</el-button>
                        </template>
                    </VTable>
                <div class="flexw" style=" width: 98%;padding-bottom: 10px;padding-top: 30px;margin: auto;">
                    <span style="margin-right: 30px; font-weight: 600; font-size: 16px;">委托明细</span>
                    <div>
                        <el-button size="mini" @click="revokeclick(4)" :disabled="selectData3.length == 0">生成PDF</el-button>
                        <el-button size="mini" @click="revokeclick(2)" :disabled="selectData3.length == 0">委托下发</el-button>
                        <el-button size="mini" @click="revokeclick(1)" :disabled="selectData3.length == 0">删除</el-button>
                        <el-button size="mini" @click="revokeclick(3)" :disabled="selectData3.length == 0">委托下发撤回</el-button>
                        
                    </div>
                </div>
                <VTable :isBorder="true" :handleRow="false" :Singlerow="true" :columns="columns2" ref="multipleTable2" height="40vh" isType="selection"
                    :table-data="material_detail" @handleRowClick="handleRowClick3"
                    @selection-change="handleSelectionChange3">
                   <template slot="delegateIssue" slot-scope="{ row }">
                            <el-tag type="success" size="mini" v-if="row.delegateIssue == 1" effect="dark">已下发</el-tag>
                            <el-tag type="warning" size="mini" v-if="row.delegateIssue == 0 || row.delegateIssue == null" effect="dark">未下发</el-tag>
                    </template>
                    <template slot="weldPdfFileId" slot-scope="{ row }">
                            <el-tag type="success" size="mini" v-if="row.weldPdfFileId" effect="dark">已生成</el-tag>
                            <el-tag type="warning" size="mini" v-if="!row.weldPdfFileId" effect="dark">未生成</el-tag>
                    </template>
                </VTable>
            </div>
            <div style="position: fixed; top: 0; left: -9999px; width: 210mm; opacity: 0.001; z-index: -100;">
                <prints ref="printsref" @refreshList="get_Inspection_standards"></prints>
            </div>
        </div>
        <!-- 焊接工序 -->
        <modals ref="hanjie" modal_title="焊缝维护" save_title="保 存" @cancellation="cancellation" top="4vh"
            modal_width="90%" @save="saveclick">
            <div class="fx" style="justify-content: flex-end; padding-bottom: 5px">
                <el-button size="small" @click="hanjiechange(1)">新增</el-button>
                <el-button size="small" :disabled="selectData2.length != 1" @click="hanjiechange(2)">复制</el-button>
                <el-button size="small" :disabled="selectData2.length == 0" @click="hanjiechange(3)">删除</el-button>
            </div>
            <VTable :isBorder="true" :columns="columns3" :handleRow="false" :Singlerow="false" ref="multipleTable3"
                :height="tableHeight2" @selection-change="handleSelectionChange2" isType="selection"
                :table-data="tableData2">
                <template slot="weldCode" slot-scope="{ row }">
                    <el-input style="width: 98%" v-model="row.weldCode" clearable placeholder="焊缝编号"
                        size="mini"></el-input>
                </template>
                <template slot="assemblyBatchNo" slot-scope="{ row }">
                    <el-input style="width: 98%" v-model="row.assemblyBatchNo" clearable placeholder="批次号"
                        size="mini"></el-input>
                </template>
                <template slot="weldTypeId" slot-scope="{ row }">
                    <el-select clearable filterable style="width: 98%"  v-model="row.weldTypeId" placeholder="焊缝类型"
                        size="mini">
                        <el-option v-for="(item) in hflxList" :key="item.id" :label="item.momWeldTypeName"
                            :value="item.id"></el-option>
                    </el-select>
                </template>
                 <template slot="componentDrawingNumber" slot-scope="{ row }">
                    <el-select clearable filterable style="width: 98%" v-model="row.componentDrawingNumber"
                        @change="componentDrawingNumberchange(row)" placeholder="零件图号" size="mini">
                        <el-option v-for="(item) in componentDrawingNumberList" :key="item.drawing2" :label="item.drawing2"
                            :value="item.drawing"></el-option>
                    </el-select>
                </template>
                  <template slot="componentNum" slot-scope="{ row }">
                    <el-input @input="(val) => filterNumber(val, row, 1,'componentNum')" :data-row="row" maxlength="9"
                        style="width: 96%" v-model="row.componentNum" clearable placeholder="总屏数"
                        size="mini"></el-input>
                </template>
                <template slot="baseMetalId" slot-scope="{ row }">
                    <el-select clearable filterable style="width: 96%" v-model="row.baseMetalId"
                        @change="baseMetalIdchange(row)" placeholder="母材图号" size="mini">
                        <el-option v-for="(item) in partDrawingNumberList" :key="item.id" :label="item.drawing2"
                            :value="item.id"></el-option>
                    </el-select>
                </template>
                <template slot="pComponentNum" slot-scope="{ row }">
                    <el-input @input="(val) => filterNumber(val, row, 2,'pComponentNum')" :data-row="row" maxlength="9"
                        style="width: 96%" v-model="row.pComponentNum" clearable placeholder="母材数量"
                        size="mini"></el-input>
                </template>
                <template slot="sonMetalId" slot-scope="{ row }">
                    <el-select style="width: 96%" filterable clearable v-model="row.sonMetalId" @change="sonMetalIdchange(row)"
                        placeholder="子材图号" size="mini">
                        <el-option v-for="(item) in partDrawingNumberList" :key="item.id" :label="item.drawing2"
                            :value="item.id"></el-option>
                    </el-select>
                </template>
                <template slot="sComponentNum" slot-scope="{ row }">
                    <el-input @input="(val) => filterNumber(val, row, 2,'sComponentNum')" :data-row="row" maxlength="9"
                        style="width: 96%" v-model="row.sComponentNum" clearable placeholder="子材数量"
                        size="mini"></el-input>
                </template>
                 <template slot="weldPicId" slot-scope="{ row }">
                    <el-select clearable filterable style="width: 96%" v-model="row.weldPicId" @change="weldPicIdchange(row)"
                         placeholder="探伤简图" size="mini">
                        <el-option v-for="(item) in flawDetectionSketchList" :key="item.id" :label="item.momDiagramName"
                            :value="item.id"></el-option>
                    </el-select>
                </template>
                <template slot="flawNode" slot-scope="{ row }">
                    <el-select style="width: 96%" v-model="row.flawNode" clearable placeholder="探伤节点" size="mini">
                        <el-option v-for="item in tsjdList" :key="item.id" :label="item.momTsNode"
                            :value="item.momTsNode"></el-option>
                    </el-select>
                </template>
                <template slot="flawType" slot-scope="{ row }">
                    <el-select style="width: 96%" v-model="row.flawType" clearable placeholder="探伤方式" size="mini">
                        <el-option v-for="item in tsfsList" :key="item.id" :label="item.momTsMethod"
                            :value="item.momTsMethod"></el-option>
                    </el-select>
                </template>
                <template slot="samplingProportion" slot-scope="{ row }">
                    <el-input @input="(val) => filterNumber(val, row, 1,'samplingProportion')" :data-row="row" maxlength="9"
                        style="width: 96%" v-model="row.samplingProportion" clearable placeholder="探伤比例"
                        size="mini"></el-input>
                </template>
                 <template slot="qcStandardId" slot-scope="{ row }">
                    <el-select style="width: 96%" v-model="row.qcStandardId" clearable placeholder="探伤标准" size="mini">
                        <el-option v-for="item in tsbzList" :key="item.id" :label="item.momLevelName"
                            :value="item.id"></el-option>
                    </el-select>
                </template>
                <template slot="groove" slot-scope="{ row }">
                    <el-select style="width: 96%" v-model="row.groove" clearable placeholder="坡口形式" size="mini">
                        <el-option v-for="item in pkxsList" :key="item.id" :label="item.dictionaryKey"
                            :value="item.dictionaryKey"></el-option>
                    </el-select>
                </template>

                <template slot="weldingMethod" slot-scope="{ row }">
                    <el-select style="width: 96%" v-model="row.weldingMethod" clearable placeholder="焊接方法" size="mini">
                        <el-option v-for="item in hjffList" :key="item.id" :label="item.dictionaryKey"
                            :value="item.dictionaryKey"></el-option>
                    </el-select>
                    <!-- <el-input style="width: 96%"  v-model="row.weldMethod" clearable placeholder="焊接方法" size="mini"></el-input> -->
                </template>
                 <template slot="hfxs" slot-scope="{ row }">
                    <el-input @input="(val) => filterNumber(val, row, 1,'hfxs')" :data-row="row" maxlength="9"
                        style="width: 96%" v-model ="row.hfxs" clearable placeholder="焊缝系数"
                        size="mini"></el-input>
                </template>
                <template slot="remark" slot-scope="{ row }">
                    <el-input
                        style="width: 96%" v-model="row.remark" clearable placeholder="备注"
                        size="mini"></el-input>
                </template>
            </VTable>
        </modals>
         <!-- 撤回原因 -->
        <modals ref="modalReasonforwithdrawal" modal_title="撤回原因" save_title="确认" @cancellation="cancellation(2)" top="14vh"
        modal_width="35%" @save="saveclick(2)">
        <el-form size="small" label-width="80px">
            <div class="flex header_view">
            <div style="width: 100%;" class="fl"> 撤回人：<div style="width: 82%;">{{ detailsubmit.momWithdrawalPerson }}</div></div>
            </div>
            <div class="flex header_view">
            <div style="width: 100%;" class="fl"> 撤回时间：<div style="width: 82%;">{{ detailsubmit.momWithdrawalTime }}</div>
            </div>
            </div>
            <div class="flex header_view" style="align-items: center;">
            <div style="width: 100%;" class="fl"> 撤回原因：<span style="color: red;">*</span>
                <el-input style="width: 82%" type="textarea" :rows="3" v-model="detailsubmit.momWithdrawalReason" clearable placeholder="撤回原因"
                size="small"></el-input>
            </div>
            </div>
        </el-form>
        </modals>
        <!-- 审批流程选择弹窗 -->
        <modals ref="modalProcessApproval" modal_title="审批流程选择" save_title="发起" @cancellation="cancellation(3)" top="14vh"
        modal_width="35%" @save="saveProcessApproval">
        <el-form size="small" label-width="80px">
            <div class="flex header_view">
            <div style="width: 100%;" class="fl"> 审批流程：<span style="color: red;">*</span>
                <el-select
                        style="width: 82%"
                        v-model="processapprovaid"
                        @change="handleProcessChange"
                         filterable
                        size="mini"
                        placeholder="审批流程"
                    >
                        <el-option v-for="(item) in processapprovalList" :key="item.procDefId" :label="item.procDefName" :value="item.procDefId"></el-option>
                    </el-select>
            </div>
            </div>
        </el-form>
        </modals>
    </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import prints from "./prints.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
    name: "HomeView",
    components: {
        modals,
        VTable,prints
    },
    data() {
        return {
            processapprovalList:[],
            processapprovaid:'', //流程id
            simulationPaths:[], //模拟流程返回的节点路径
            detailsubmit:{
                momWithdrawalPerson:'', //人员
                momWithdrawalReason:'',//原因
                momWithdrawalTime:'', //当前时间
            },
            materialSpecsList: [], //母材子材材质规格序号
            selectData2: [],//弹窗明细选中的数据
            selectData3: [],//明细选中的数据
            handleRowClickdata: {}, //主列表行点击数据
            handleClickdata: {}, //编辑焊缝数据
            // 筛选状态下拉数据
            statusdata: [
                {
                    value: "0",
                    label: "待报检",
                },
                {
                    value: "1",
                    label: "已报检",
                },
                {
                    value: "2",
                    label: "已派工",
                },
                {
                    value: "3",
                    label: "录入已完工",
                },
                {
                    value: "4",
                    label: "评片已完工",
                },
                {
                    value: "11",
                    label: "生产未完工",
                },
            ], //状态选择下拉数据
            // 主列表筛选条件
            queryVo: {
                jobNumber: "", //工号
                // delegateIssue: "", //是否下发 0未下发 1已下发
                partDrawingNum: "", //部件图号
            },
            tableData: [], //主列表数据
            selectData: [], //主列表选中的数据
            tableData2: [], //弹窗列表数据
            material_detail: [],
            columns1: [
                {
                    label: "工号",
                    prop: "jobNumber",
                    align: "center",
                },
                {
                    label: "部件图号",
                    prop: "partDrawingNumber",
                    align: "center",
                },
                {
                    label: "部件名称",
                    prop: "momPartsDrawingName",
                    align: "center",
                },
                {
                    label: "项目名称",
                    prop: "momProjectName",
                    align: "center",
                },
                {
                    label: "操作",
                    align: "center",
                    width: "120",
                    slot: "action",
                },
            ],
            columns2: [
                {
                    label: "焊缝编号",
                    width: '120',
                    align: "center",
                    prop: "weldCode",
                },
                {
                    label: "是否下发",
                    width: '120',
                    align: "center",
                    slot: "delegateIssue",
                },
                 {
                    label: "是否生成PDF",
                    width: '120',
                    align: "center",
                    slot: "weldPdfFileId",
                },
                {
                    label: "批次号",
                    width: '120',
                    align: "center",
                    prop: "assemblyBatchNo",
                },
                {
                    label: "焊缝类型",
                    width: '120',
                    align: "center",
                    prop: "weldTypeName",
                },
                {
                    label: "零件图号",
                    width: '120',
                    align: "center",
                    prop: "componentDrawingNumber",
                },
                 {
                    label: "总屏数",
                    width: '120',
                    align: "center",
                    prop: "componentNum",
                },
                {
                    label: "母材图号",
                    width: '120',
                    align: "center",
                    prop: "pDrawingNumber",
                },
                 {
                    label: "母材数量",
                    width: '120',
                    align: "center",
                    prop: "pComponentNum",
                },
                {
                    label: "材质",
                    width: '120',
                    align: "center",
                    prop: "baseMetal",
                },
                {
                    label: "外径",
                    width: '120',
                    align: "center",
                    prop: "baseMetalDiameter",
                },
                {
                    label: "壁厚",
                    width: '120',
                    align: "center",
                    prop: "baseMetalThickness",
                },
                {
                    label: "子材图号",
                    width: '120',
                    align: "center",
                    prop: "sDrawinglNumber",
                },
                   {
                    label: "子材数量",
                    width: '120',
                    align: "center",
                    prop: "sComponentNum",
                },
                {
                    label: "子材材质",
                    width: '120',
                    align: "center",
                    prop: "sonMetal",
                },

                {
                    label: "子材外径",
                    width: '120',
                    align: "center",
                    prop: "sonMetalDiameter",
                },
                {
                    label: "子材壁厚",
                    width: '120',
                    align: "center",
                    prop: "sonMetalThickness",
                },
                {
                    label: "探伤节点",
                    width: '120',
                    align: "center",
                    prop: "flawNode",
                },
                {
                    label: "探伤方式",
                    width: '120',
                    align: "center",
                    prop: "flawType",
                },
                {
                    label: "探伤比例",
                    width: '120',
                    align: "center",
                    prop: "samplingProportion",
                },
                {
                    label: "坡口形式",
                    width: '120',
                    align: "center",
                    prop: "groove",
                },
                {
                    label: "焊接方法",
                    width: '120',
                    align: "center",
                    prop: "weldingMethod",
                },
                {
                    label: "焊缝系数",
                    width: '120',
                    align: "center",
                    prop: "hfxs",
                },
                {
                    label: "焊缝条数",
                    width: '120',
                    align: "center",
                    prop: "weldTotalNum",
                },
            ],
            columns3: [
                {
                    label: "焊缝编号",
                    width: '140',
                    align: "center",
                    slot: "weldCode",
                },
                 {
                    label: "批次号",
                    width: '160',
                    align: "center",
                    slot: "assemblyBatchNo",
                },
                {
                    label: "焊缝类型",
                    width: '160',
                    align: "center",
                    slot: "weldTypeId",
                },
                {
                    label: "零件图号",
                    width: '160',
                    align: "center",
                    slot: "componentDrawingNumber",
                },
                 {
                    label: "总屏数",
                    width: '160',
                    align: "center",
                    slot: "componentNum",
                },
                
                {
                    label: "母材图号",
                    width: '160',
                    align: "center",
                    slot: "baseMetalId",
                },
                 {
                    label: "母材数量",
                    width: '160',
                    align: "center",
                    slot: "pComponentNum",
                },
                {
                    label: "材质",
                    width: '120',
                    align: "center",
                    prop: "baseMetal",
                },
                {
                    label: "外径",
                    width: '120',
                    align: "center",
                    prop: "baseMetalDiameter",
                },
                {
                    label: "壁厚",
                    width: '120',
                    align: "center",
                    prop: "baseMetalThickness",
                },
                {
                    label: "子材图号",
                    width: '160',
                    align: "center",
                    slot: "sonMetalId",
                },
                  {
                    label: "子材数量",
                    width: '160',
                    align: "center",
                    slot: "sComponentNum",
                },
                {
                    label: "子材材质",
                    width: '120',
                    align: "center",
                    prop: "sonMetal",
                },

                {
                    label: "子材外径",
                    width: '120',
                    align: "center",
                    prop: "sonMetalDiameter",
                },
                {
                    label: "子材壁厚",
                    width: '120',
                    align: "center",
                    prop: "sonMetalThickness",
                },
                 {
                    label: "探伤简图",
                    width: '150',
                    align: "center",
                    slot: "weldPicId",
                },
                {
                    label: "探伤节点",
                    width: '150',
                    align: "center",
                    slot: "flawNode",
                },
                {
                    label: "探伤方式",
                    width: '150',
                    align: "center",
                    slot: "flawType",
                },
                {
                    label: "探伤比例",
                    width: '120',
                    align: "center",
                    slot: "samplingProportion",
                },
                {
                    label: "探伤标准",
                    width: '160',
                    align: "center",
                    slot: "qcStandardId",
                },
                {
                    label: "坡口形式",
                    width: '160',
                    align: "center",
                    slot: "groove",
                },
                {
                    label: "焊接方法",
                    width: '160',
                    align: "center",
                    slot: "weldingMethod",
                },
                 {
                    label: "焊缝系数",
                    width: '120',
                    align: "center",
                    slot: "hfxs",
                },
                {
                    label: "焊缝条数",
                    width: '120',
                    align: "center",
                    prop: "weldTotalNum",
                },
                 {
                    label: "备注",
                    width: '160',
                    align: "center",
                    slot: "remark",
                },
            ],
            tsfsList: [], //探伤类型下拉数据
            tsjdList: [], //探伤方式下拉数据
            hflxList: [], //焊缝类型下拉数据
            tsbzList: [], //探伤标准下拉数据
            pkxsList: [], //坡口形式下拉数据
            hjffList: [], //焊接方法下拉数据
            partDrawingNumberList: [], //母子材图号下拉数据
            componentDrawingNumberList: [], //零件图号下拉数据
            flawDetectionSketchList: [], //探伤简图下拉数据
            tableHeight2: '',
            tableHeight: '',
            disabled: false, //按钮禁用
            loading: false,
            // 主列表分页参数
            isPagination: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 50, 100, 150],
                total: 0,
            },
            mainId: '', //主id
            timer: null, // 定时器
        };
    },
    computed: {},
    watch: {},
    mounted() {
        // 监听浏览器窗口变化，动态计算表格高度，
        window.onresize = () => {
            return (() => {
                this.tableHeight = window.innerHeight - 470 + "px";
                this.tableHeight2 = window.innerHeight - 250 + "px";
            })();
        };
    },
    created() {
        this.tableHeight = window.innerHeight - 470 + "px";
        this.tableHeight2 = window.innerHeight - 250 + "px";
        this.loadData(); //获取主页面数据
        this.get_tsfsListdata() //获取探伤方式下拉数据
        this.get_tsjdListdata() //获取探伤节点下拉数据
        this.get_hflxListdata() //获取焊缝类型下拉数据
        this.get_tsbzListdata() //获取探伤标准下拉数据
        
        // this.get_pkxxListdata() //获取坡口形式下拉数据
        // this.get_hjffListdata() //获取焊接方法下拉数据
    },
    beforeDestroy() {
        if (this.timer) {
            clearInterval(this.timer)
            this.timer = null
        }
    },
    methods: {
        // 焊缝简图下拉选择改变时触发
        weldPicIdchange(row){
            this.flawDetectionSketchList.forEach(item => {
                if (item.id == row.weldPicId) {
                    row.diagram = item.momDiagram;
                }
            });
        },
        // 获取探伤简图下拉数据
        getqueryFlawDetectionSketch(){
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/flawDetectionSketch/queryFlawDetectionSketch",{
            currentPage: 1,
            pageSize: 100,
          }).then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.flawDetectionSketchList = res.data.result;
            } else {
              this.flawDetectionSketchList = [];
            }
          }
        });
        },
        // 获取流程审批下拉数据
        getprocessapprovalList(){
             this.$http.post("/api/runtime/wf/v1.0/processInstances/startProcess-simulation", {
                                bizDefKey : '838a441a-ee13-4ba6-ab96-bca99ccde780', //(固定)
                                dataId:this.mainId,
                                nextFlowNodes : [] ,//(固定空数组)
                                otherAssignNodes : [] //(固定空数组)
                                }).then((res) => {
                                        if (res.status == 200) {
                                          this.processapprovalList = res.data.procDefs;
                                        }else{
                                            this.processapprovalList=[]
                                              this.$message({
                                                type: "error",
                                                message: res.data.info || "获取流程审批下拉数据失败！" + res.data.code,
                                              });
                                        }
                                });
        },
         // 根据当前登录人
        getDefaultLoginPersonAndTeam() {
        this.$http.get("/api/dgmompt/dgmomgl/v1.0/bendReporting/bendReportingForWork/getDefaultLoginPersonAndTeam").then((res) => {
            if (res.status == 200) {
                if (res.data.status == 200) {
                    if (res.data.data && res.data.data.length > 0) {
                        this.detailsubmit.momWithdrawalPerson = res.data.data[0].employeename;
                    }
                } else {
                this.$message({
                    type: "error",
                    message: res.data.info || "获取当前人员失败！" + res.data.code,
                });
                }
            }
            });
        },
        // 1 2 委托下发 3 委托下发撤回 4生成PDF
        revokeclick(type){
            if(type==1){
                for(let i=0;i<this.selectData3.length;i++){
                    let item = this.selectData3[i]
                    if(item.delegateIssue==1){
                        this.$message({
                            message: '请选择未下发的数据进行删除！',
                            type: 'error'
                        });
                        return
                    }
                }
                this.$confirm('确定删除吗？', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    this.$http.post("/api/dgmompt/dgmomgl/v1.0/attachmentWeld/attachmentWeldService/batchRevoke",this.selectData3.map(item=>item.id).filter(item=>item)).then((res) => {
                        if (res.status == 200) {
                            if (res.data.code == 200) {
                                this.$message({
                                    message: '删除成功',
                                    type: 'success'
                                });
                                this.get_Inspection_standards(); //获取主页面数据
                            } else {
                                this.$message({
                                    message: res.data.message || '删除失败',
                                    type: 'error'
                                });
                            }
                        }
                    }).catch(() => { });
                }).catch(() => { });
            }else if(type==2){
                for(let i=0;i<this.selectData3.length;i++){
                    let item = this.selectData3[i]
                    if(item.delegateIssue==1){
                        this.$message({
                            message: '请选择未下发的数据进行下发！',
                            type: 'error'
                        });
                        return
                    }
                    
                    if(!item.weldPdfFileId){
                        this.$message({
                            message: '请选择已生成PDF的数据进行下发！',
                            type: 'error'
                        });
                        return
                    }
                }
                this.$confirm('确定要下发吗？', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    this.selectData3.forEach(item=>{
                        // item.pdfId = item.weldPdfFileId
                        item.partDrawingName = this.handleRowClickdata.momPartsDrawingName
                    })
                    let loading = this.$loading({
                        lock: true,
                        text: '下发中...',
                        background: 'rgba(0, 0, 0, 0.7)'
                    });
                    this.$http.post("/api/dgmompt/dgmomgl/v1.0/attachmentWeld/attachmentWeldService/surfaceEntrustment",this.selectData3).then((res) => {
                        loading.close()
                        if (res.status == 200) {
                            if (res.data.code == 200) {
                                this.$message({
                                    message: '下发成功',
                                    type: 'success'
                                });
                                this.get_Inspection_standards(); //获取主页面数据
                            } else {
                                this.$message({
                                    message: res.data.message || '下发失败',
                                    type: 'error'
                                });
                            }
                        }
                    }).catch(() => { });
                }).catch(() => { });
            }else if(type==3){
                for(let i=0;i<this.selectData3.length;i++){
                    let item = this.selectData3[i]
                    if(item.delegateIssue!=1){
                        this.$message({
                            message: '请选择已下发的数据委托下发撤回！',
                            type: 'error'
                        });
                        return
                    }
                }
                this.getDefaultLoginPersonAndTeam()
                this.timer = setInterval(() => {
                this.detailsubmit.momWithdrawalTime = util.datachange()
                }, 1000)
                this.$refs.modalReasonforwithdrawal.handchange(true);
               
            }else{
                   for(let i=0;i<this.selectData3.length;i++){
                    let item = this.selectData3[i]
                    if(item.weldPdfFileId){
                        this.$message({
                            message: '请选择未生成PDF的数据进行生成！',
                            type: 'error'
                        });
                        return
                    }
                }
                this.$refs.printsref.init(this.selectData3,this.handleRowClickdata)
            }
        },
         // 查询母材图号子才图号数据
        getqueryComponent() {
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/attachmentWeld/attachmentWeldService/queryComponent", {
                partDrawingNum: this.handleClickdata.partDrawingNumber,
            }).then((res) => {
                if (res.status == 200) {
                    if (res.data.code == 200) {
                        res.data.result.forEach(item=>{
                            item.drawing2 = '('+item.seqno+')'+item.drawing
                        })
                        this.partDrawingNumberList = res.data.result || []
                        this.componentDrawingNumberList = (res.data.result || []).filter(item => {
                        return !item.seqno?.includes('/') && !item.seqno?.includes('-');
                        });
                    } else {
                        this.partDrawingNumberList = []
                    }
                }
            });
        },
        // 获取焊接方法下拉数据
        get_hjffListdata() {
            this.$http.put("/api/dgmompt/dgmomgl/v1.0/hqydictionary_frm/extension/retrieve/5c7f590d-e4c2-4cc5-bfdb-84258b6fb8bd", {}).then((res) => {
                if (res.status == 200) {
                    this.hjffList = res.data.returnValue ? res.data.returnValue.dgmomglhqyzdsjs : []
                }
            });
        },
        // 获取坡口形式下拉数据
        get_pkxxListdata() {
            this.$http.put("/api/dgmompt/dgmomgl/v1.0/hqydictionary_frm/extension/retrieve/576d30dc-b81a-4f54-a09a-a073008a47c1", {}).then((res) => {
                if (res.status == 200) {
                    this.pkxsList = res.data.returnValue ? res.data.returnValue.dgmomglhqyzdsjs : []
                }
            });
        },
        // 获取技术要求下拉数据
        get_tsbzListdata() {
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter", this.$axiosdata()).then((res) => {
                if (res.status == 200) {
                    this.tsbzList = res.data.returnValue.result
                }
            });
        },
        // 获取焊缝类型下拉数据
        get_hflxListdata() {
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmweldtypez_frm/extension/filter", this.$axiosdata()).then((res) => {
                if (res.status == 200) {
                    this.hflxList = res.data.returnValue.result
                }
            });
        },
        // 获取探伤节点下拉数据
        get_tsjdListdata() {
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmtsnodez_frm/extension/filter", this.$axiosdata()).then((res) => {
                if (res.status == 200) {
                    this.tsjdList = res.data.returnValue.result
                }
            });
        },
        // 获取探伤方式下拉数据
        get_tsfsListdata() {
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmtsmethodz_frm/extension/filter", this.$axiosdata()).then((res) => {
                if (res.status == 200) {
                    this.tsfsList = res.data.returnValue.result
                }
            });
        },
        // 取消
        cancellation(e) {
            if(e==2){
                this.$refs.modalReasonforwithdrawal.handchange(false);
                this.processapprovaid=''
                this.detailsubmit=util.resetForm(this.detailsubmit)
            }else if(e==3){
                this.$refs.modalProcessApproval.handchange(false);
                this.processapprovaid=''
            }else{
                this.$refs.hanjie.handchange(false);
                this.tableData2 = []
            }
            
        },
        // 流程选择下拉框变化事件 - 调用模拟启动流程接口
        handleProcessChange(processId) {
            if (!processId) {
                this.simulationPaths = [];
                return;
            }
            this.$http.post("/api/runtime/wf/v1.0/processInstances/startProcess-simulation", {
                processDefinitionId: processId,
                dataId: this.mainId
            }).then((res) => {
                if (res.status == 200 && res.data && res.data.simulationPaths) {
                    this.simulationPaths = res.data.simulationPaths;
                } else {
                    this.simulationPaths = [];
                }
            }).catch(() => {
                this.simulationPaths = [];
            });
        },
        // 审批流程选择弹窗保存
        saveProcessApproval() {
            if(!this.processapprovaid){
                this.$message({message: '请选择审批流程',type: 'error'});return
            }
            let loadingInstance = this.$Loading.service();
            // 构造nextFlowNodes
            let nextFlowNodes = [];
            if (this.simulationPaths.length > 0) {
                this.simulationPaths.forEach(path => {
                    if (path.nodeId && path.nodeName) {
                        nextFlowNodes.push({
                            nodeId: path.nodeId,
                            nodeName: path.nodeName
                        });
                    }
                });
            }
            // 第一步 正式启动审批流程
            this.$http.post("/api/runtime/wf/v1.0/processInstances/startProcess", {
                processDefinitionId: this.processapprovaid,
                bizDefKey: '838a441a-ee13-4ba6-ab96-bca99ccde780',
                dataId: this.mainId,
                nextFlowNodes: nextFlowNodes,
                otherAssignNodes: []
            }).then((res) => {
                if (res.status == 200) {
                    // 第二步 更新审批报告状态
                    this.$http.put(`/api/dgmompt/dgmomgl/v1.0/approvalqcreport_frm/extension/retrieve/${this.mainId}`, {
                        dataChange: [],
                        variableChange: null
                    }).then((res2) => {
                        if (res2.status == 200) {
                            // 第三步 获取提交后的通知配置信息
                            this.$http.get("/api/runtime/task/v1.0/task-center-setting/code", {
                                params: {
                                    code: 'Info_After_Submit',
                                    ownerType: 'bizdefkey',
                                    ownerId: '838a441a-ee13-4ba6-ab96-bca99ccde780'
                                }
                            }).then((res3) => {
                                this.$nextTick(() => {loadingInstance.close(); });
                                this.$message({
                                    message: '操作成功！',
                                    type: 'success'
                                });
                                this.cancellation(3);
                                this.cancellation(2);
                                this.get_Inspection_standards();
                            }).catch(() => {
                                this.$nextTick(() => {loadingInstance.close(); });
                                this.$message({
                                    message: '获取通知配置失败！',
                                    type: 'error'
                                });
                            });
                        } else {
                            this.$nextTick(() => {loadingInstance.close(); });
                            this.$message({
                                message: '更新审批报告状态失败！',
                                type: 'error'
                            });
                        }
                    }).catch(() => {
                        this.$nextTick(() => {loadingInstance.close(); });
                        this.$message({
                            message: '更新审批报告状态失败！',
                            type: 'error'
                        });
                    });
                } else {
                    this.$nextTick(() => {loadingInstance.close(); });
                    this.$message({
                        message: '启动审批流程失败！',
                        type: 'error'
                    });
                }
            }).catch(() => {
                this.$nextTick(() => {loadingInstance.close(); });
                this.$message({
                    message: '启动审批流程失败！',
                    type: 'error'
                });
            });
        },
        // 保存
        saveclick(e) {
            if(e!=2){
                if (this.tableData2.length == 0) {
                this.$message({
                    message: '暂无可保存的数据！',
                    type: 'error'
                });
                return
            }
            for(let i = 0; i < this.tableData2.length; i++){
                let item = this.tableData2[i]
                if(item.flawNode == ''){
                    this.$message({
                        message: '请输入第'+(i+1)+'行探伤节点！',
                        type: 'error'
                    });
                    return
                }
                if(item.flawType == ''){
                    this.$message({
                        message: '请输入第'+(i+1)+'行探伤方式！',
                        type: 'error'
                    });
                    return
                }
                if(item.samplingProportion == ''){
                    this.$message({
                        message: '请输入第'+(i+1)+'行探伤比例！',
                        type: 'error'
                    });
                    return
                }
                if(item.qcStandardId == ''){
                    this.$message({
                        message: '请选择第'+(i+1)+'行探伤标准！',
                        type: 'error'
                    });
                    return
                }
                 if(item.baseMetalId){
                    item.pDrawingNumber = this.partDrawingNumberList.find(i => i.id == item.baseMetalId)?.drawing || '';
                }
                if(item.sonMetalId){
                    item.sDrawinglNumber = this.partDrawingNumberList.find(i => i.id == item.sonMetalId)?.drawing || '';
                }
                if(item.qcStandardId){
                    item.qcStandardName = this.tsbzList.find(i => i.id == item.qcStandardId)?.momLevelName || '';
                }
                if(item.weldTypeId){
                    item.weldTypeName = this.hflxList.find(i => i.id == item.weldTypeId)?.momWeldTypeName || '';
                }
              }
               let loadingInstance = this.$Loading.service();
                this.$http.post("/api/dgmompt/dgmomgl/v1.0/attachmentWeld/attachmentWeldService/save",
                    this.tableData2
                ).then((res) => {
                        this.$nextTick(() => {
                            loadingInstance.close();
                        });
                        if (res.status == 200) {
                            if (res.data.code == 200) {
                                this.$message({
                                    message: '保存成功！',
                                    type: 'success'
                                });
                                this.cancellation()
                                setTimeout(() => {
                                    this.loadData()
                                }, 300);
                            } else {
                                this.$message({
                                    message: '保存失败！',
                                    type: 'error'
                                });
                            }
                        }
                });
            }else{
                let datas={...this.detailsubmit}
                datas.momType=0
                datas.momJobNumber=this.handleRowClickdata.jobNumber
                datas.momPartDrawNo=this.handleRowClickdata.partDrawingNumber
                // 处理 detailData 数组，确保包含所有需要的字段
                datas.detailData=this.selectData3.map(item => ({
                    ...item,
                    momTaskId: item.id, // 探伤id
                    baseMetal: item.baseMetal || '', // 母材材质
                    baseMetalDiameter: item.baseMetalDiameter || '', // 母材外径
                    baseMetalThickness: item.baseMetalThickness || '', // 母材壁厚
                    sonMetal: item.sonMetal || '', // 子材材质
                    sonMetalDiameter: item.sonMetalDiameter || '', // 子材外径
                    sonMetalThickness: item.sonMetalThickness || '' // 子材壁厚
                }))
                if(!datas.momWithdrawalReason){
                    this.$message({message: '请输入撤回原因！',type: 'error'});return
                }
                // if(!this.processapprovaid){
                //     this.$message({message: '请选择审批流程',type: 'error'});return
                // }
               let loadingInstance = this.$Loading.service();
                this.$http.post("/api/dgmompt/dgmomgl/v1.0/flawDetectionPlanService/addApprovalData",datas).then((res) => {
                        if (res.status == 200) {
                            if (res.data.status == 200) {
                                this.mainId=res.data.mainId
                                this.getprocessapprovalList()
                                // 打开审批流程选择弹窗（不关闭撤回原因弹窗）
                                this.$nextTick(() => {loadingInstance.close(); });
                                setTimeout(() => {
                                    this.$refs.modalProcessApproval.handchange(true);
                                }, 300);
                            } else {
                                this.$nextTick(() => {loadingInstance.close();});
                                this.$message({
                                    message: res.data.info||'新增撤回失败！',
                                    type: 'error'
                                });
                            }
                        }else{
                            this.$nextTick(() => {loadingInstance.close();});
                        }
                });
            }
        },
        // 获取选中的ids
        handleSelectionChange2(e) {
            this.selectData2 = e;
        },
        // 明细获取选中的行
        handleRowClick3(row) {
            // this.handleRowClickdata = row;
        },
        // 明细获取选中的ids
        handleSelectionChange3(e) {
            this.selectData3 = e;
        },
        // 焊接工序 1新增 2复制 3删除
        hanjiechange(e) {
            if (e == 1) {
                this.tableData2.push({
                    "id":'',
                    "componentDrawingNumber":'', //零件图号
                    "componentNum":'', //总屏数
                    "pComponentNum":'', //母材数量
                    "sComponentNum":'', //子材数量
                    "hfxs":'1', //焊缝系数
                    "ids": util.generateuuid(),
                    "taskStatus": "0", //任务状态 传0
                    "flawNode": "", //探伤节点
                    "flawType": "", //探伤方式
                    "currentWorker": "", //当前执行人
                    "jobNumber": this.handleClickdata.jobNumber, //工号
                    "partDrawingNumber": this.handleClickdata.partDrawingNumber, //部件图号
                    "baseMetalId": "", //母材ID(零件清单)
                    "sonMetalId": "", //子材ID(零件清单)
                    "baseMetal": "", //母材材质
                    "baseMetalDiameter": "", //母材外径
                    "baseMetalThickness": "", //母材壁厚
                    "sonMetal": "", //子材材质
                    "sonMetalDiameter": "", //子材外径
                    "sonMetalThickness": "", //子材壁厚
                    "groove": "", //坡口形式
                    "weldingMethod": "", //焊接方法
                    "qcStandardId": "", //检验标准ID
                    "qcStandardName": "", //检验标准名称
                    "samplingProportion": 0.0, //抽检比例
                    "weldTypeName": "", //焊缝类型名称
                    "weldTypeId": "", //焊缝类型ID
                    "weldCode": "", //焊缝编号
                    "weldTotalNum": 0, //焊缝条数
                    "momWorkshopId": this.handleClickdata.momWorkshopId, //所属车间
                    "qcTaskType": "9", //质检任务类型 ---传9
                    "pDrawingNumber": "", //母材零件图号
                    "sDrawinglNumber": "", //子材零件图号
                    "pDrawingName": "", //母材零件名称
                    "sDrawingName": "", //子材零件名称
                    "qcPointTypeName": "", //普通质检点类型
                    "partDrawingName": "", //部件名称
                    "projectName": "", //项目名称
                    "partOrderId": this.handleClickdata.id, //部件订单ID
                    "assemblyBatchNo": "", //管屏批次号
                    "weldPicId": "", //普通质检点类型ID
                    "diagram": "", //base64
                    "remark": "" //备注
                });

            } else if (e == 2) {
                let item = this.selectData2[0];
                this.tableData2.push({
                    ids:util.generateuuid(),
                    componentDrawingNumber:item.componentDrawingNumber,
                    componentNum:item.componentNum,
                    pComponentNum:item.pComponentNum,
                    sComponentNum:item.sComponentNum,
                    hfxs:item.hfxs,
                    taskStatus:"0",
                    flawNode:item.flawNode,
                    flawType:item.flawType,
                    currentWorker:item.currentWorker,
                    jobNumber:item.jobNumber,
                    partDrawingNumber:item.partDrawingNumber,
                    baseMetalId:item.baseMetalId,
                    sonMetalId:item.sonMetalId,
                    baseMetal:item.baseMetal,
                    baseMetalDiameter:item.baseMetalDiameter,
                    baseMetalThickness:item.baseMetalThickness,
                    sonMetal:item.sonMetal,
                    sonMetalDiameter:item.sonMetalDiameter,
                    sonMetalThickness:item.sonMetalThickness,
                    groove:item.groove,
                    weldingMethod:item.weldingMethod,
                    qcStandardId:item.qcStandardId,
                    qcStandardName:item.qcStandardName,
                    samplingProportion:item.samplingProportion,
                    weldTypeName:item.weldTypeName,
                    weldTypeId:item.weldTypeId,
                    weldCode:item.weldCode,
                    weldTotalNum:item.weldTotalNum||0,
                    momWorkshopId:item.momWorkshopId,
                    qcTaskType:item.qcTaskType,
                    pDrawingNumber:item.pDrawingNumber,
                    sDrawinglNumber:item.sDrawinglNumber,
                    pDrawingName:item.pDrawingName,
                    sDrawingName:item.sDrawingName,
                    qcPointTypeName:item.qcPointTypeName,
                    partDrawingName:item.partDrawingName,
                    projectName:item.projectName,
                    partOrderId:item.partOrderId,
                    assemblyBatchNo:item.assemblyBatchNo,
                    weldPicId:item.weldPicId|| "",
                    diagram:item.diagram|| "",
                    remark:item.remark||""
                })
                this.$refs.multipleTable2.$refs.multipleTable.clearSelection();
                this.$message({
                    message: '复制成功',
                    type: 'success'
                });
            } else if (e == 3) {
                this.$confirm("是否确认删除？", "提示",
                    {
                        confirmButtonText: "确定",
                        cancelButtonText: "取消",
                        type: "warning",
                    }
                ).then(() => {
                    let ids=this.selectData2.map(item=>item.id).filter(item=>item)
                    if(ids.length>0){
                      let loadingInstance = this.$Loading.service();
                     this.$http.post("/api/dgmompt/dgmomgl/v1.0/attachmentWeld/attachmentWeldService/batchRevoke",ids).then((res) => {
                                this.$nextTick(() => {
                                    loadingInstance.close();
                                });
                                if (res.status == 200) {
                                    if (res.data.code == 200) {
                                        this.$message({
                                            message: '删除成功',
                                            type: 'success'
                                        });
                                        this.selectData2.forEach(item => {
                                            this.tableData2.forEach((item2, index) => {
                                                if (item.ids == item2.ids) {
                                                    this.tableData2.splice(index, 1)
                                                }
                                            })
                                        })
                                    } else {
                                        this.$message({
                                            message: '删除失败',
                                            type: 'error'
                                        });
                                    }
                                } 
                     });
                    }else{
                         this.selectData2.forEach(item => {
                                            this.tableData2.forEach((item2, index) => {
                                                if (item.ids == item2.ids) {
                                                    this.tableData2.splice(index, 1)
                                                }
                                            })
                                        })
                    }
                   
                    
                }).catch(() => { });
            }

        },
        // 选择零件图号的事件
        componentDrawingNumberchange(row) {
            let item = this.componentDrawingNumberList.find(item => item.drawing == row.componentDrawingNumber);
            if (item) {
                row.baseMetalId=item.id;
                row.componentNum = item.qty?Number(item.qty):''
                // 材质 外径 厚度 数量
                row.baseMetal = item.mrl;
                row.baseMetalDiameter = item.diameter;
                row.baseMetalThickness = item.wallthick;
                row.pDrawingName=item.compName
                row.pComponentNum=item.qty?Number(item.qty):''
            } else {
                row.baseMetalId='';
                 row.componentNum='';
                row.baseMetal = '';
                row.baseMetalDiameter = '';
                row.pDrawingName='';
                row.baseMetalThickness = '';
                row.pComponentNum='';
            }
        },
        // 选择母材序号的事件
        baseMetalIdchange(row) {
            let item = this.partDrawingNumberList.find(item => item.id == row.baseMetalId);
            if (item) {
                // 材质 外径 厚度 数量
                row.baseMetal = item.mrl;
                row.baseMetalDiameter = item.diameter;
                row.baseMetalThickness = item.wallthick;
                row.pComponentNum=item.qty?Number(item.qty):''
            } else {
                row.baseMetal = '';
                row.baseMetalDiameter = '';
                row.baseMetalThickness = '';
                row.pComponentNum='';
            }
        },
        // 选择子材序号的事件
        sonMetalIdchange(row) {
            let item = this.partDrawingNumberList.find(item => item.id == row.sonMetalId);
            if (item) {
                row.sonMetal = item.mrl;
                row.sonMetalDiameter = item.diameter;
                row.sonMetalThickness = item.wallthick;
                row.sComponentNum=item.qty?Number(item.qty):''
                row.sDrawingName=item.compName
                row.weldTotalNum=item.qty
                // row.weldTotalNum=item.qty?Number(item.qty):''
            } else {
                row.sonMetal = '';
                row.sonMetalDiameter = '';
                row.sonMetalThickness = '';
                row.sComponentNum='';
                row.sDrawingName='';
                row.weldTotalNum='';
            }
        },
        // 输入框处理
      filterNumber(val, row, type, prpo) {
        // 1. 格式化
        let newVal = val + '';
        if (type === 2) {
            newVal = newVal.replace(/[^\d]/g, '');
        } else {
            newVal = newVal.replace(/[^\d.]/g, '');
            if (newVal === '.') newVal = '0.';
            let arr = newVal.split('.');
            if (arr.length > 2) newVal = arr[0] + '.' + arr[1];
            if (arr[1]?.length > 2) newVal = arr[0] + '.' + arr[1].substring(0, 2);
        }

        // 2. 直接赋值
        row[prpo] = newVal;

        // 3. 计算结果
        const num = Number(row.sComponentNum || 0);
        const hfxs = Number(row.hfxs || 0);
        row.weldTotalNum = num * hfxs;

        // ==============================================
        // 🔥🔥🔥 终极绝杀：强制整个表格重新渲染
        // ==============================================
        this.tableData2 = JSON.parse(JSON.stringify(this.tableData2));
        },

        // 编辑焊缝
        handleClick(row) {
            this.get_pkxxListdata() //获取坡口形式下拉数据
            this.get_hjffListdata() //获取焊接方法下拉数据
            this.handleClickdata = row;
            this.getqueryComponent()
            this.getqueryFlawDetectionSketch() //获取探伤简下拉数据
            this.$refs.hanjie.handchange(true);
            setTimeout(() => {
                this.get_Inspection_standards(1);
            }, 100);
        },

        // 获取通过主表ID查询明细列表
        get_Inspection_standards(e) {
            let datas = {partOrderId: this.handleRowClickdata.id||this.handleClickdata.id}
            if(e==1){datas.delegateIssue=0}
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/attachmentWeld/attachmentWeldService/queryDetail",
               datas
            ).then((res) => {
                    this.$nextTick(() => {
                        loadingInstance.close();
                    });
                    if (res.status == 200) {
                        if (res.data.code == 200) {
                            res.data.result.forEach(item => {
                                item.ids = util.generateuuid();
                            })
                            if (e == 1) {
                                this.tableData2 = res.data.result || [];
                               
                            } else {
                                this.material_detail = res.data.result || [];
                            }
                        } else {
                            if (e == 1) {
                                this.tableData2 = [];
                            } else {
                                this.material_detail = [];
                            }
                        }
                    } else {
                        if (e == 1) {
                            this.tableData2 = [];
                        } else {
                            this.material_detail = [];
                        }
                    }
            });
        },
        // 获取主列表数据方法
        loadData(e) {
            if (e == 1) {
                this.isPagination.pageNumber = 1;
            }
            let datas = {
                ...this.queryVo,
                pageNum: this.isPagination.pageNumber,
                pageSize: this.isPagination.pageSize,
            };
            let loadingInstance = this.$Loading.service();
            this.$http
                .post(
                    "/api/dgmompt/dgmomgl/v1.0/attachmentWeld/attachmentWeldService/queryPart",
                    datas
                )
                .then((res) => {
                    this.$nextTick(() => {
                        loadingInstance.close();
                    });
                    if (res.status == 200) {
                        this.material_detail = [];
                        if (res.data.code == 200) {
                            this.tableData = res.data.result || [];
                            this.isPagination.total = res.data.total;
                        } else {
                            this.isPagination.total = 0;
                            this.tableData = [];
                        }
                    }
                });
        },

        // 主列表行点击事件
        handleRowClick(row) {
            if (!row.isChecked) {
                this.tableData.map((item) => {
                    if (item.id != row.id) {
                        this.$set(item, "isChecked", false);
                    } else {
                        this.$set(item, "isChecked", true);
                    }
                });
            }
            this.handleRowClickdata = row;
            this.get_Inspection_standards();
        },



        // 重置主列表筛选条件
        resetForm() {
            this.queryVo = util.resetForm(this.queryVo);
            this.loadData(1);
        },
        //主列表 一页显示条数
        handlePageSize(e) {
            this.isPagination.pageNumber = 1;
            this.isPagination.pageSize = e;
            this.loadData(1);
        },
        // 主列表 页码
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.loadData();
        },
        // 获取选中的ids
        handleSelectionChange(e) {
            this.selectData = e;
        },
    },
};
</script>
<style scoped>

/* 全屏布局 */
.fx-col {
    height: 100vh;
    display: flex;
    flex-direction: column;
    overflow: hidden;
}

.f-page-main {
    flex: 1;
    display: flex;
    flex-direction: column;
    overflow: hidden;
}

.table-body {
    flex: 1;
    display: flex;
    flex-direction: column;
    min-height: 0;
    overflow: hidden;
}

/* 两个表格自动平分高度，永远显示 */
.table-body>.v-table {
    flex: 1;
    min-height: 0;
}

::v-deep .el-dialog--center .el-dialog__body {
    text-align: initial !important;
    padding: 15px 15px !important;
}

.header_view {
    flex-wrap: wrap;
    margin: auto;
}

.header_view>div {
    margin-right: 15px;
    margin-bottom: 10px;
}

.bujian_header>div>span:nth-child(1) {
    font-weight: 500;
    font-size: 16px;
}

.bujian_header>div {
    padding-bottom: 15px;
    width: 20%;
}

.bujian_headers {
    padding: 15px 0;
    border-bottom: 1px solid #cfcdcd;
    border-top: 1px solid #cfcdcd;
    width: 100%;
    display: flex;
    justify-content: flex-start;
    margin-bottom: 15px;
}

.bujian_header {
    padding: 15px 0;
    border-bottom: 1px solid #cfcdcd;
    border-top: 1px solid #cfcdcd;
    width: 100%;
    display: flex;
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
