<template>
    <div>
        <!-- 搜索栏-->
        <div class=" f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
            <div class="fx fx-evenlen" style="width: 100%;">
                <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                    <div class="flex header_view">
                        <div>
                            工号：
                            <el-input style="width: 130px" v-model="queryVo.momJobNumber" clearable
                                @keyup.enter.native="loadData(1)" placeholder="工号" size="mini"></el-input>
                        </div>
                        <div>
                            部件图号：
                            <el-input style="width: 130px" v-model="queryVo.momPartsDrawingNumber" clearable
                                @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
                        </div>
                        <div>计划年度：
                            <el-date-picker style="width:120px" size="mini" v-model="queryVo.momYear" @change="loadData(1)"
                                type="year" placeholder="选择年">
                            </el-date-picker>
                        </div>
                        <div>计划月度：
                            <el-select style="width:200px" multiple v-model="queryVo.momMonth" @change="loadData(1)"
                                filterable clearable size="mini" placeholder="项目计划月度">
                                <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                                    :value="item.id"></el-option>
                            </el-select>
                        </div>
                    </div>
                </el-form>
                <div class="solution-header fx-e-c">
                    <div class="fx fx-group flex" style="align-items: center;">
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
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>103排料导入</h4>
                </div>
                <div class="fx fx-group">
                    <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick(1)">排料导入</el-button>
                    <el-button size="small" :disabled="selectData.length == 0 ? true : false"
                        @click="inspectclick(2)">导入删除</el-button>
                    <el-button size="small" :disabled="selectData.length == 0 ? true : false"
                        @click="inspectclick(3)">追加导入</el-button>
                </div>
            </div>
            <!-- 表格主体-->
            <div class="table-body fx-fill">
                <VTable :isBorder="true" :handleRow="true" isType="selection" :columns="columns" 
                    ref="multipleTable" :height="tableHeight" :table-data="tableData" @handleRowClick="handleRowClick"
                    :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
                    @selection-change="handleSelectionChange">
                    <template slot="layoutstatus" slot-scope="{ row }">
                        <el-tag size="small" type="warning" effect="dark" v-if="row.layoutstatus == '0'||row.layoutstatus == null">未排料</el-tag>
                        <el-tag size="small" type="" effect="dark" v-if="row.layoutstatus == '1'">部分排料</el-tag>
                        <el-tag size="small" type="success" effect="dark" v-if="row.layoutstatus == '2'">已排料</el-tag>
                    </template>
                    <template slot="blankingimport" slot-scope="{  }">
                        <el-tag size="small" type="success" effect="dark">已导入</el-tag>
                    </template>
                    <template slot="materialimportstatus" slot-scope="{  }">
                        <el-tag size="small" type="success" effect="dark">已导入</el-tag>
                    </template>
                </VTable>
            </div>
        </div>
        <!-- 排料导入 -->
        <modals ref="modalrenwu" :modal_title="popuptitle" :disabled="disabled" save_title="确认导入"
            @cancellation="cancellation_renwu" top="4vh" modal_width="95%" @save="saveclick_renwu(1)">
            <el-form size="small" label-width="80px">
                <div style="width: 100%;margin: auto;height:71vh;overflow: auto;">
                    <div style="width: 100%;border-bottom: 1px solid #cfcdcd;">
                        <!-- 头部 -->
                        <div class="Materialdischarge_header">
                            <div>
                                <el-tabs v-model="activeName" @tab-click="handleClick">
                                    <el-tab-pane label="切法" name="1"></el-tab-pane>
                                    <el-tab-pane label="拼法" name="2"></el-tab-pane>
                                    <el-tab-pane label="数据校验" name="3"></el-tab-pane>
                                </el-tabs>
                            </div>
                            <div class="fx">
                                <el-button v-if="activeName == '1'" size="mini" :disabled="import_Data.length == 0"
                                    @click="Materialdischarge(2)">切法调整</el-button>
                                <el-button size="mini" @click="Materialdischarge(4)">料单操作</el-button>
                                <el-button style="margin-right: 10px" size="mini" @click="Materialdischarge(1)">下载模版</el-button>
                                <el-upload action :limit="1" ref="rawmateriauploadref" :show-file-list="false"
                                    :http-request="rawmaterialExcel" :file-list="rawmaterialfileList">
                                    <el-button size="small">选择文件</el-button>
                                </el-upload>
                                <el-button style="margin-left: 10px" size="mini" @click="Materialdischarge(3)">数据统计</el-button>
                            </div>
                        </div>
                        <div v-if="activeName == '1'">
                            <el-table :data="import_Data" :header-cell-style="tableHeaderColor" :cell-style="cellStyle1"
                                :border="true" height="62vh" ref="multipleTable1">
                                <!-- <el-table-column align="center" type="selection" width="45"></el-table-column> -->
                                <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                                <el-table-column align="center" label="长度" prop="momrawlength"
                                    resizable></el-table-column>
                                <el-table-column align="center" label="数量" prop="momrawnumber"
                                    resizable></el-table-column>
                                <el-table-column align="center" label="材质" width="120" show-overflow-tooltip prop="mommaterial"
                                    resizable></el-table-column>
                                <el-table-column align="center" label="规格" prop="momspecifications"
                                    resizable></el-table-column>
                                <el-table-column align="center" width="120" v-for="(item, index) in Spelling_format"
                                    :key="index" :prop="index" :label="index">
                                    <template slot-scope="{row}">

                                        <span style="font-size: 14px;font-weight: 600" v-if="row[index]">
                                            <span v-if="row[index].split('/').length == 1">{{ row[index].split('/')[0]
                                            }}</span>
                                            <span v-if="row[index].split('/').length > 1">{{ row[index].split('/')[0]
                                                }}/
                                                <span
                                                    v-if="Number(row[index].split('/')[1]) > Number(row[index].split('/')[0])"
                                                    style="color: red">{{ row[index].split('/')[1] }}</span>
                                                <span v-else>{{ row[index].split('/')[1] }} </span>
                                            </span>
                                        </span>
                                        <!-- <span style="font-size: 14px;font-weight: 600" v-if="row[index]">{{ row[index].split('/')[1] }}</span> -->
                                        <!-- <el-input v-model="row[index]" placeholder="请输入" ></el-input> -->
                                    </template>
                                </el-table-column>
                                <!-- <el-table-column align="center" v-for="(item, index) in Spelling_format2" :key="index" :prop="index" :label="index"> -->
                                <!-- <template slot-scope="{row}">
                                    <el-input v-model="row[index]" placeholder="请输入" ></el-input>
                               </template> -->
                                <!-- </el-table-column> -->
                                <el-table-column align="center" label="余料" prop="momoddments"
                                    resizable></el-table-column>
                                <el-table-column align="center" label="校验" prop="check" resizable></el-table-column>
                            </el-table>
                        </div>
                        <div v-if="activeName == '2'">
                            <el-table :data="import_Data2" :header-cell-style="tableHeaderColor" :cell-style="cellStyle2"
                                :border="true" height="62vh" ref="multipleTable2">
                                <!-- <el-table-column align="center" type="selection" width="45"></el-table-column> -->
                                <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                                <el-table-column align="center" label="长度" prop="momuselength"
                                    resizable></el-table-column>
                                <el-table-column align="center" label="数量" prop="momusenumber"
                                    resizable></el-table-column>
                                <el-table-column align="center" label="材质" prop="mommaterial"
                                    resizable></el-table-column>
                                <el-table-column align="center" label="规格" prop="momspecifications"
                                    resizable></el-table-column>
                                <el-table-column align="center" label="管屏图号" prop="momtubedrawno"
                                    resizable></el-table-column>
                                <el-table-column align="center" v-for="(item, index) in Spelling_format1" :key="index"
                                    :prop="index" :label="index">
                                    <template slot-scope="{row}">
                                        <span style="font-size: 14px;font-weight: 600">{{ row[index] }}</span>
                                    </template>
                                </el-table-column>
                                <el-table-column align="center" label="定向" prop="momdirectional"
                                    resizable></el-table-column>
                                <el-table-column align="center" label="校验" prop="check" resizable></el-table-column>
                            </el-table>
                        </div>
                        <div v-if="activeName == '3'">
                            <el-table :data="import_Data3" :header-cell-style="tableHeaderColor"
                                :cell-style="cellStyle3" :border="true" height="62vh" ref="multipleTable3">
                                <!-- <el-table-column align="center" type="selection" width="45"></el-table-column> -->
                                <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                                <el-table-column align="center" label="长度" prop="momLength" resizable></el-table-column>
                                <el-table-column align="center" label="排料数量" prop="qty" resizable></el-table-column>
                                <el-table-column align="center" label="材质" prop="momMaterial"
                                    resizable></el-table-column>
                                <el-table-column align="center" label="规格" prop="momSpecifications"
                                    resizable></el-table-column>
                                <el-table-column align="center" label="落料数量" prop="requireQty"
                                    resizable></el-table-column>
                                <el-table-column align="center" prop="check" label="是否满足">
                                    <template slot-scope="{row}">
                                        <el-tag type="warning" effect="dark" v-if="row.check == '0'">不满足</el-tag>
                                        <el-tag type="success" effect="dark" v-if="row.check == '1'">满足</el-tag>
                                    </template>
                                </el-table-column>
                            </el-table>
                        </div>
                    </div>
                </div>
            </el-form>
        </modals>

        <!-- 计划编制 -->
        <modals ref="datastatistics" modal_title="原料使用数据统计" :disabled="disabled" save_title="导出"
            @cancellation="datastatistics_out_close" top="4vh" modal_width="80%" @save="datastatistics_out">
            <el-form size="small" label-width="80px">
                <div v-loading="loading" element-loading-text="加载中...">
                    <el-table :data="datastatistics_list" id="datastatistics" :header-cell-style="tableHeaderColor"
                        :border="true" height="71vh" ref="multipleTable">
                        <!-- <el-table-column align="center" type="selection" width="45"></el-table-column> -->
                        <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                        <el-table-column align="center" label="长度" prop="momlength" resizable></el-table-column>
                        <el-table-column align="center" label="原料材质" prop="mommaterialy" resizable></el-table-column>
                        <el-table-column align="center" label="原料规格" prop="momspecificationy"
                            resizable></el-table-column>
                        <el-table-column align="center" label="导入数量" prop="momnumbery" resizable></el-table-column>
                        <el-table-column align="center" label="排料数量" prop="momnumberp" resizable>
                            <template slot-scope="{ row }">
                                {{ row.momnumberp == null ? '0' : row.momnumberp }}
                            </template>
                        </el-table-column>
                        <el-table-column align="center" label="排料材质" prop="mommaterialp" resizable>
                        </el-table-column>
                        <el-table-column align="center" label="排料规格" prop="momspecificationp" resizable>
                        </el-table-column>
                        <el-table-column align="center" label="数据校验" prop="check" resizable>
                            <template slot-scope="{ row }">
                                {{ row.check == null ? '0' : row.check }}
                            </template>
                        </el-table-column>
                    </el-table>
                </div>
            </el-form>
        </modals>

        <!-- 零件列表弹窗 -->
        <modals ref="part" modal_title="料单操作" :disabled="disabled" :button_show="false" @cancellation="partlist_close"
            top="4vh" modal_width="90%">
            <el-form size="small" label-width="80px">
                <div class="table-header fx-b-c" style="padding: 0 0 10px 0">
                    <div class="fx" style="align-items: baseline;">
                        <div class="elinput">
                            零件图号：
                            <el-select clearable size="mini" v-model="formInline.momcomponentdrawingno"
                                style="width: 130px" filterable @change="get_select_Data(1)" placeholder="零件图号">
                                <el-option v-for="(item, index) in componentDrawingNoList" :key="index"
                                    :label="item.text" :value="item.text"></el-option>
                            </el-select>
                        </div>
                        <div class="elinput">
                            材质：
                            <el-select clearable size="mini" v-model="formInline.mommaterial" style="width: 130px"
                                filterable @change="get_select_Data(1)" placeholder="材质">
                                <el-option v-for="(item, index) in materialsList" :key="index" :label="item"
                                    :value="item"></el-option>
                            </el-select>
                        </div>
                        <div class="elinput">
                            规格：
                            <el-select clearable size="mini" v-model="formInline.spesLists" style="width: 130px"
                                filterable @change="spesList_change" placeholder="规格">
                                <el-option v-for="(item, index) in spesList" :key="index" :label="item"
                                    :value="item"></el-option>
                            </el-select>
                        </div>
                        <div class="elinput">
                            长度上限：
                            <el-select clearable size="mini" v-model="formInline.upperLength" style="width: 100px"
                                filterable @change="get_select_Data(1)" placeholder="长度上限">
                                <el-option v-for="(item, index) in upperLength" :key="index" :label="item.text"
                                    :value="item.text"></el-option>
                            </el-select>
                        </div>
                        <div class="elinput">
                            长度下限：
                            <el-select clearable size="mini" v-model="formInline.lowerLength" style="width: 100px"
                                filterable @change="get_select_Data(1)" placeholder="长度下限">
                                <el-option v-for="(item, index) in lowerLength" :key="index" :label="item.text"
                                    :value="item.text"></el-option>
                            </el-select>
                        </div>
                        <div class="elinput">
                            是否弯管:
                            <el-select size="mini" v-model="formInline.isBend" style="width: 100px" filterable
                                @change="get_select_Data(1)" placeholder="弯管">
                                <el-option label="否" value="0"></el-option>
                                <el-option label="是" value="1"></el-option>
                            </el-select>
                        </div>
                    </div>
                    <div class="fx fx-group">
                        <el-button size="small" :disabled="merginglengthData.length == 0"
                            @click="MergeBlanking_change">合并长度</el-button>
                    </div>
                </div>
                <div v-loading="loading" element-loading-text="加载中...">
                    <div v-if="formInline.isBend == '0'">
                        <el-table :header-cell-style="tableHeaderColor" :isBorder="true" :handleRow="true"
                            :data="selectListleft" height="69vh" stripe ref="selectListleftref" tooltip-effect="dark"
                            :cell-style="{ padding: '5px 0', 'font-size': '13px' }"
                            @row-click="handleRowClick_selectListleft"
                            @selection-change="(e) => MergeBlanking_handleSelectionChange(e)" border>
                            <!-- :reserve-selection="true" -->
                            <el-table-column type="selection" width="45"></el-table-column>
                            <el-table-column align="center" prop="momjobnumber" label="工号"> </el-table-column>
                            <el-table-column align="center" prop="mompartdrawingno" label="部件图号"></el-table-column>
                            <el-table-column align="center" prop="momcomponentdrawingno" label="零件图号">
                            </el-table-column>
                            <el-table-column align="center" prop="mommaterial" label="材质"> </el-table-column>
                            <el-table-column align="center" prop="momspecification" label="规格"> </el-table-column>
                            <el-table-column align="center" prop="mombuttjoint" label="是否对接">
                                <template slot-scope="{row}">
                                    <div>{{ row.mombuttjoint == 0 ? '否' : '是' }}</div>
                                </template>
                            </el-table-column>
                            <el-table-column align="center" prop="momblankinglength" label="长度"> </el-table-column>
                            <el-table-column align="center" prop="momdesignnumber" label="数量"> </el-table-column>
                            <el-table-column align="center" prop="momlayoutednumber" label="已排数量"> </el-table-column>
                            <el-table-column align="center" prop="mommergelength" label="合并长度"> </el-table-column>
                        </el-table>
                    </div>
                    <div v-else>
                        <el-table :header-cell-style="tableHeaderColor" :isBorder="true" :handleRow="true"
                            :data="selectListleft" height="69vh" stripe ref="selectListleftref" tooltip-effect="dark"
                            :cell-style="{ padding: '5px 0', 'font-size': '13px' }"
                            @row-click="handleRowClick_selectListleft"
                            @selection-change="(e) => MergeBlanking_handleSelectionChange(e)" border>
                            <el-table-column type="selection" width="45"></el-table-column>
                            <el-table-column align="center" prop="momjobnumber" label="工号"> </el-table-column>
                            <el-table-column align="center" prop="mompartdrawingno" label="部件图号"></el-table-column>
                            <el-table-column align="center" prop="momcomponentdrawingno" label="零件图号">
                            </el-table-column>
                            <el-table-column align="center" prop="mommaterial" label="材质"> </el-table-column>
                            <el-table-column align="center" prop="momspecification" label="规格"> </el-table-column>
                            <el-table-column align="center" prop="momblankinglength" label="长度"> </el-table-column>
                            <el-table-column align="center" prop="momdesignnumber" label="数量"> </el-table-column>
                            <el-table-column align="center" prop="momlayoutednumber" label="已排料数量"> </el-table-column>
                            <el-table-column align="center" prop="mommergelength" label="合并长度"> </el-table-column>
                        </el-table>
                    </div>
                    <!-- v-if="selectListleft.length > 0" -->
                    <div
                        style="display: flex;align-items: center;justify-content: flex-end; padding: 10px 0;margin-top: 10px;">
                        <el-pagination background style="text-align: right; padding: 6px 0;right: 20px"
                            @size-change="(e) => handlePageSize2(e)" @current-change="(e) => handlePageNumber2(e)"
                            :small="true" :current-page="isPaginationMaterials.pageNumber"
                            :page-sizes="isPaginationMaterials.pageSizeOptions"
                            :page-size="isPaginationMaterials.pageSize" layout="total, sizes, prev, pager, next"
                            :total="isPaginationMaterials.total" />
                    </div>
                </div>
            </el-form>
        </modals>

        <!-- 合并长度弹窗 -->
        <el-dialog title="合并长度" :visible.sync="MergeBlankingshow" width="60%" top="4vh" :close-on-click-modal="false"
            :before-close="MergeBlankingshow_close" center>
            <div>
                <VTable :isBorder="true" :loading="loading" :columns="selectdata_columns" height="67vh"
                    :table-data="merginglengthData">
                    <template slot="mommergenumber" slot-scope="{ row }">
                        <el-input size="small" @blur="mommergenumberblur" type="number" v-model="row.mommergenumber"
                            placeholder="合并数量" style="width: 100%"></el-input>
                    </template>
                </VTable>
            </div>
            <span slot="footer" style='align-items: center;justify-content: center' class="fx">
                合并长度：
                <div style="margin-right: 10px;"><el-input clearable size="small" type="number" v-model="Partlength"
                        placeholder="合并长度" style="width: 115px"></el-input>
                </div>
                <el-button size="small" :disabled="disabled" @click="MergeBlankingshow_close">取 消</el-button>
                <el-button type="primary" :disabled="disabled" size="small"
                    @click="MergeBlankingshow_save">确定合并</el-button>
            </span>
        </el-dialog>

    </div>
</template>

<script>
import * as XLSX from 'xlsx';
import FileSaver from 'file-saver';
import modals from '@/components/modal/modal.vue';
import util from '@/utils/utils.js';
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
    name: 'HomeView',
    components: {
        modals, VTable,
    },
    data() {
        return {
            popuptitle: '',// 弹窗标题
            Partlength: '',  //输入的合并长度
            spesList: [],   //规格下拉数据
            materialsList: [],  //材质下拉数据
            componentDrawingNoList: [],   //零件图号下拉数据
            upperLength: [],   //上线数据
            lowerLength: [],   //下线数据
            formInline: {
                isBend: "0",   //是否弯管
                momcomponentdrawingno: '',    //零件图号
                mompartdrawingno: '',  //部件图号
                upperLength: '',    //长度上线
                lowerLength: '',   //长度下限
                partplanid: '',   //部件计划id
                spesLists: '',
                mommaterial: '',    //材质 
                momdiameter: '',  //直径
                momwallthickness: ''  //壁厚
            },
            MergeBlankingshow: false,  //合并长度弹窗
            merginglengthData: [],  //零件列表选中的数据  合并长度弹窗列表的数据
            merginglength: '',  //合并长度输入的值
            // 合并下料弹窗列表表头数据
            selectdata_columns: [
                {
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                },
                {
                    label: "部件图号",
                    align: "center",
                    prop: "mompartdrawingno",
                },
                {
                    label: "长度",
                    prop: "momblankinglength",
                    align: "center",
                },
                {
                    label: "数量",
                    prop: "momdesignnumber2",
                    align: "center",
                },
                {
                    label: "合并数量",
                    prop: "mommergenumber",
                    align: "center",
                    slot: 'mommergenumber'
                },

                {
                    label: "合并长度",
                    prop: "mommergelength",
                    align: "center",
                },
            ],
            selectListleft: [],  //零件列表数据
            Spelling_format: {},      //切法、拼法、校验数据动态数据
            Spelling_format1: {},
            Spelling_format2: {},
            datastatistics_list: [],  //数据统计列表
            rawmaterialfileList: [],  //上传的文件
            activeName: '1',   //tab切换下标
            showAll: true,   //收起/展开图标
            declarantTime: [],  //报检筛选日期
            // 主列表筛选条件
            queryVo: {
                momJobNumber: '',   //工号
                momPartsDrawingNumber: '',   //部件图号
                issuedStatus: '',   //状态 0:未下发,1:部分下发,2:已下发,
                momYear: '',   //年度
                momMonth: [],  //月度 多选
            },
            import_Data: [],  //弹窗 导入解析数据
            import_Data2: [],  //弹窗 导入解析数据
            import_Data3: [],  //数据校验
            tableData: [],   //主列表数据
            selectData: [],   //主列表选中的数据
            columns: [
                {
                    label: "排料状态",
                    align: "center",
                    slot: "layoutstatus",
                },
                {
                    label: "项目名称",
                    prop: "momprojectname",
                    align: "center",
                },
                {
                    label: "工号",
                    sortable: true,
                    prop: "momjobnumber",
                    align: "center",
                },
                {
                    label: "部件图号",
                    prop: "mompartsdrawingnumber",
                    align: "center",
                },
                {
                    label: "项目计划",
                    prop: "layoutplandate",
                    align: "center",
                },
                {
                    label: "落料单",
                    align: "center",
                    slot: "blankingimport",
                },
                {
                    label: "原材料",
                    align: "center",
                    slot: "materialimportstatus",
                },
                //   {
                //     label: "排料人",
                //     width:'130',
                //     prop: "momPartsDrawingName",
                //     align: "center",
                //   },
            ],
            disabled: false,   //按钮禁用
            loading: false,
            monthArr: [],   //获取今年的所有月份
            // 主列表分页参数
            isPagination: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 30, 50, 100],
                total: 0,
            },
            tableHeight:'',
            momqfrealdetail: '', //判断是否已经点击过切法调整
            // 料单分页参数
            isPaginationMaterials: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 30, 50, 100],
                total: 0,
            },
        }
    },
    computed: {

    },
    watch: {

    },
    mounted() { 
         // 监听浏览器窗口变化，动态计算表格高度，
	window.onresize = () => {
		return (() => {
			this.tableHeight = window.innerHeight - 180+'px'
		})()
	}
    },
    created() {
        this.tableHeight = window.innerHeight - 180+'px'
        this.get_month();   //获取所有月份
        this.loadData();   //获取主页面数据
    },
    methods: {
        // 合并数量失去焦点
        mommergenumberblur() {
            for (let index = 0; index < this.merginglengthData.length; index++) {
                if (Number(this.merginglengthData[index].mommergenumber) > this.merginglengthData[index].momdesignnumber2) {
                    this.merginglengthData[index].mommergenumber = this.merginglengthData[index].momdesignnumber2
                    this.$message({ message: '合并数量不能大于原有的数量!', type: 'error' }); return
                }
                if (Number(this.merginglengthData[index].mommergenumber) < 1 || !this.merginglengthData[index].mommergenumber) {
                    this.merginglengthData[index].mommergenumber = this.merginglengthData[index].momdesignnumber2
                    this.$message({ message: '合并数量必填!', type: 'error' }); return
                }
            }
        },
        // 规格下拉点击事件
        spesList_change(e) {
            if (e) {
                let arrlist = e.split('×')
                let momdiameter = arrlist[0].split('φ')
                this.formInline.momdiameter = momdiameter[1]
                this.formInline.momwallthickness = arrlist[1]
            } else {
                this.formInline.momdiameter = ''
                this.formInline.momwallthickness = ''
            }
            this.get_select_Data(1)
        },
        // 合并长度弹窗关闭事件
        MergeBlankingshow_close() {
            this.MergeBlankingshow = false
            this.Partlength = ''
        },
        // 合并长度弹窗保存事件
        MergeBlankingshow_save() {
            let [momblankinglength, data] = [[], []]
            this.merginglengthData.forEach(item => {
                momblankinglength.push(item.momblankinglength)
                data.push({
                    id: item.id,
                    momdesignnumber: item.momdesignnumber2,  //数量
                    mommergelength: this.Partlength,   //合并长度
                    mommergenumber: item.mommergenumber
                })
            })
            if (this.Partlength == '') {
                this.$message({ message: '请输入合并长度!', type: 'error' }); return
            } else if (this.Partlength < 1) {
                this.$message({ message: '输入的合并长度，不能小于1', type: 'warning' }); return
            } else {
                this.disabled = true
                let loadingInstance = this.$Loading.service();
                this.$http.post(`/api/dgmompt/dgmomgl/v1.0/Material/updateMommergelength`, data).then((res) => {
                    this.disabled = false
                    this.$nextTick(() => { loadingInstance.close(); });
                    if (res.data.status == 200) {
                        this.Partlength = ''
                        this.MergeBlankingshow = false
                        this.$message.success({ title: '成功', message: `操作成功！` });
                        setTimeout(() => {
                            this.get_select_Data()
                        }, 500);
                    } else {
                        this.$message.error({ title: '错误', message: res.data.info });
                    }
                });
            }
        },
        // 获取零件数据方法
        get_select_Data(e) {
            if (e == 1) { this.isPaginationMaterials.pageNumber = 1 }
            let loadingInstance = this.$Loading.service();
            this.formInline.limitlength = this.isPaginationMaterials.pageSize,
                this.formInline.startpage = this.isPaginationMaterials.pageNumber
            let [partplanid] = [[]]
            this.selectData.forEach(item => {
                partplanid.push(item.id)
            })
            this.formInline.partplanid = partplanid.join(","),
                this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryBlankSheetBl", this.formInline).then((res) => {
                    this.$nextTick(() => { loadingInstance.close(); });
                    if (res.data.status == 200) {
                        if (res.data.data) {
                            if (this.formInline.isBend == '1') {
                                res.data.data.forEach(item => {
                                    item.momdesignnumber = item.momrequirednumber
                                    item.mommergenumber = 0
                                })
                            }
                            this.selectListleft = res.data.data
                            this.$refs.selectListleftref.doLayout()
                        }
                        // 材质数据
                        if (res.data.materialsList) {
                            let materialsList = res.data.materialsList.split(',')
                            let materialsListArr = []
                            materialsList.forEach(item => {
                                if (item) { materialsListArr.push(item) }
                            })
                            this.materialsList = materialsListArr
                        }
                        // 规格数据
                        if (res.data.spesList) {
                            let spesList = res.data.spesList.split(',')
                            let spesListArr = []
                            spesList.forEach(item => {
                                if (item) { spesListArr.push(item) }
                            })
                            this.spesList = spesListArr
                        }
                        let [lengthListstring, lengthList, componentDrawingNoListstring, componentDrawingNoList] = ['', [], '', []]
                        if (res.data.lengthList) {
                            lengthListstring = res.data.lengthList.split(",")
                            lengthListstring.forEach(item => {
                                if (item) {
                                    lengthList.push({ text: item })
                                }
                            })
                        }
                        if (res.data.componentDrawingNoList) {
                            componentDrawingNoListstring = res.data.componentDrawingNoList.split(",")
                            componentDrawingNoListstring.forEach(item => {
                                if (item) {
                                    componentDrawingNoList.push({ text: item })
                                }
                            })
                            this.componentDrawingNoList = componentDrawingNoList,  //零件图号下拉数据
                                this.upperLength = lengthList,
                                this.lowerLength = lengthList
                        }
                        this.isPaginationMaterials.total = res.data.count
                    } else {
                        this.$message.error({ title: '错误', message: res.data.info || '接口执行失败!' });
                    }
                });
        },
        // 零件列表关闭事件
        partlist_close() {
            this.selectListleft = []
            this.isPaginationMaterials.pageNumber = 1
            this.$refs.part.handchange(false);
        },
        // 零件数据列表选中事件
        handleRowClick_selectListleft(row) {
            this.$refs.selectListleftref.toggleRowSelection(row);
        },
        // 零件数据列表选中的数据
        MergeBlanking_handleSelectionChange(e) {
            this.merginglengthData = e

        },
        // 合并长度按钮
        MergeBlanking_change() {
            for (let index = 0; index < this.merginglengthData.length; index++) {
                let item = this.merginglengthData[index]
                // 数量-已排数量
                item.momdesignnumber2 = Number(item.momdesignnumber) - Number(item.momlayoutednumber)
                // 合并数量赋值
                item.mommergenumber = item.momdesignnumber2
            }
            this.MergeBlankingshow = true
        },
        // 获取数据统计
        get_datastatistics() {
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/dischargeStatistics/" + this.selectData[0].id + '/' + this.selectData[0].momrawbatch, {}).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
                         this.datastatistics_list = res.data.data||[]
                    } else {
                        this.datastatistics_list = []
                        this.$message.error({ message: res.data.info || '接口执行失败!' }); return
                    }
                } else {
                    this.datastatistics_list = [];
                }
            });
        },
        // 获取切法 拼法  数据校验三个tab的数据方法
        get_data_List() {
            if (this.activeName == '3') {
                let loadingInstance = this.$Loading.service();
                this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/dataVerification/" + this.selectData[0].id, {}).then((res) => {
                    this.$nextTick(() => { loadingInstance.close(); });
                    if (res.status == 200) {
                        if (res.data.status == 200) {
                            this.import_Data3 = res.data.data || []
                        } else {
                            this.$message.error({ message: res.data.info || '接口执行失败！!' }); return
                        }
                    } else {
                        this.import_Data3 = []
                    }
                });
            } else {
                let loadingInstance = this.$Loading.service();
                this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryImportData/" + Number(this.activeName - 1) + '/' + this.selectData[0].id, {}).then((res) => {
                    this.$nextTick(() => { loadingInstance.close(); });
                    if (res.status == 200) {
                        if (res.data.status == 200) {
                            if (res.data.data && res.data.data.length > 0) {
                                if (this.activeName == '1' || this.activeName == '2') {
                                    let lengths1 = []
                                    let lengths2 = []
                                    this.momqfrealdetail = res.data.data[0].momqfrealdetail
                                   
                                    res.data.data.forEach((item, index) => {
                                        if (this.activeName == '1') {
                                            item.arrlist=[]
                                              let checktotal=0
                                            // 理论
                                            if (item.momqfdetail) {
                                                item.detaillist = item.momqfdetail.split('+')
                                                let arrlist = []
                                                item.detaillist.forEach((item, ins) => {
                                                    checktotal+=Number(item)
                                                    arrlist.push({
                                                        name: '理论' + Number(ins + 1),
                                                        value: item == null ? '0' : item
                                                    })
                                                })
                                                item.arrlist = arrlist
                                            } else {
                                                item.arrlist = []
                                            }
                                            item.momoddments=item.momoddments||0  //余量
                                            // 计算总长-段数汇总长-余量  如果调整过不减掉余量
                                            if(item.momqfrealdetail){
                                                item.checktotal=item.momrawlength-checktotal
                                            }else{
                                                item.checktotal=item.momrawlength-checktotal-Number(item.momoddments)
                                            }
                                            // 实际
                                            if (item.momqfrealdetail) {
                                                item.momqfdetaildetaillist = item.momqfrealdetail.split('+')
                                                let momqfdetailarrlist = []
                                                item.momqfdetaildetaillist.forEach((item, ins) => {
                                                    momqfdetailarrlist.push({
                                                        name: '实际' + Number(ins + 1),
                                                        value: item == null ? '0' : item
                                                    })
                                                })
                                                item.momqfdetailarrlist = momqfdetailarrlist
                                            } else {
                                                item.momqfdetailarrlist = []
                                            }
                                            // 实际用途
                                            item.momPurposeList=[]
                                            if(item.momPurpose){
                                                item.momPurposeData = item.momPurpose.split(',')
                                                let momPurposeList = []
                                                item.momPurposeData.forEach((item, ins) => {
                                                    momPurposeList.push({
                                                        name: '第' + Number(ins + 1)+'段用途',
                                                        value: item == null ? '0' : item
                                                    })
                                                })
                                                item.momPurposeList = momPurposeList
                                            }else{
                                                item.momPurposeList=[]
                                            }
                                          
                                        } else if (this.activeName == '2') {
                                            if (item.mompf) {
                                                item.detaillist = item.mompf.split('+')
                                                let arrlist = []
                                                item.detaillist.forEach((item, ins) => {
                                                    arrlist.push({
                                                        name: '第' + Number(ins + 1) + '段',
                                                        value: item
                                                    })
                                                })
                                                item.arrlist = arrlist
                                            }
                                        }
                                        if (this.activeName == '1') {
                                            lengths1.push(item.arrlist.length)
                                            lengths2.push(item.momqfdetailarrlist.length)
                                        } else {
                                            lengths1.push(item.arrlist.length)
                                        }

                                    })
                                    let lengths = Math.max(...lengths1)
                                    res.data.data.forEach(item => {
                                        item.lengths = Number(lengths)
                                    })
                                    if (this.activeName == '1') {
                                        res.data.data.forEach((item, index) => {
                                            item.arrlist.forEach((item1, index1) => {
                                                if (item.momqfdetailarrlist.length > 0) {
                                                    item1.name = item1.name + '/' + item.momqfdetailarrlist[index1].name
                                                    item1.value = item1.value + ' / ' + item.momqfdetailarrlist[index1].value
                                                } else {
                                                    item1.value = item1.value
                                                }
                                            })
                                            let result = [];
                                            let i = 0, j = 0;
                                            while (i < item.arrlist.length || j < item.momPurposeList.length) {
                                            if (i < item.arrlist.length) {
                                                result.push(item.arrlist[i]);  // 添加 arr1 的元素
                                                i++;
                                            }
                                            if (j < item.momPurposeList.length) {
                                                result.push(item.momPurposeList[j]);  // 添加 arr2 的元素
                                                j++;
                                            }
                                            }
                                            item.arrlist=result
                                        })
                                        this.import_Data = res.data.data
                                    } else if (this.activeName == '2') {
                                        this.import_Data2 = res.data.data
                                    } else {

                                    }
                                    this.formatdata();    //调用动态表格处理
                                }
                                if (this.import_Data.length > 0 && this.activeName == '1') {
                                    setTimeout(() => {
                                        this.$refs.multipleTable1.doLayout()
                                    }, 500);
                                }
                                if (this.import_Data2.length > 0 && this.activeName == '2') {
                                    setTimeout(() => {
                                        this.$refs.multipleTable2.doLayout()
                                    }, 500);
                                }
                            } else {
                                this.import_Data = []
                                this.import_Data2 = []
                            }
                        } else {
                            this.import_Data = []
                            this.import_Data2 = []
                            this.$message.error({ message: res.data.info || '接口执行失败！!' }); return
                        }
                    } else {
                        this.import_Data = [];
                        this.import_Data2 = []
                    }
                });
            }

        },
        // 数据统计弹窗关闭
        datastatistics_out_close() {
            this.disabled = false
            this.$refs.datastatistics.handchange(false);
            this.datastatistics_list = []
        },
        // 处理数据 动态表格 1切法  2拼法 校验数据
        formatdata() {
            if (this.activeName == '1') {
                let obj = this.Spelling_format;
                this.import_Data = this.import_Data.map((item, i, arr) => {
                    const arrList = item.arrlist ? item.arrlist : []
                    let discharge = { ...item };
                    arrList.map((item, i, arr) => {
                        discharge[item.name] = item.value;
                        if (obj.hasOwnProperty(item.name)) {
                            return
                        } else {
                            obj[item.name] = 1;
                        }
                    })
                    return discharge;
                })

            } else if (this.activeName == '2') {
                let obj = this.Spelling_format1;
                this.import_Data2 = this.import_Data2.map((item, i, arr) => {
                    const arrList = item.arrlist ? item.arrlist : []
                    let discharge = { ...item };
                    arrList.map((item, i, arr) => {
                        discharge[item.name] = item.value;
                        if (obj.hasOwnProperty(item.name)) {
                            return
                        } else {
                            obj[item.name] = 1;
                        }
                    })
                    return discharge;
                })
            }
        },
        // 导出按钮
        datastatistics_out() {
            if (this.datastatistics_list.length == 0) {
                this.$message.error({ message: '暂无可导出的数据!' }); return
            }
            this.disabled = true
            var sheet1 = XLSX.utils.table_to_sheet(document.querySelector("#datastatistics"))
            var wb = XLSX.utils.book_new()
            XLSX.utils.book_append_sheet(wb, sheet1, "原料使用数据统计")
            var wbout = XLSX.write(wb, {
                bookType: "xlsx",
                bookSST: true,
                type: "array"
            });
            setTimeout(() => {
                this.disabled = false
            }, 1000);
            try {
                FileSaver.saveAs(new Blob([wbout], { type: "application/octet-stream" }), "原料使用数据统计.xlsx");
                this.$message.success({ title: '成功', message: '原料使用数据统计导出成功！' })
            } catch (e) {
                this.$message.error({ title: '失败', message: '原料使用数据统计导出失败！' })
            }
        },
        // 导入文件  
        rawmaterialExcel(file) {
            let name = file.file.name.split('.')
            const types = name[name.length - 1]; //获取文件后缀
            const fileType = ["xlsx", "xls"].some((item) => item === types);
            if (!fileType) {
                this.rawmaterialfileList = []; //清空数据
                this.$message.error("请选择xlsx, xls格式文件");
                this.$refs.rawmateriauploadref.clearFiles();
                return;
            }
            this.$Loading.service();
            this.uploadrawmaterial(file)
            this.$refs.rawmateriauploadref.clearFiles();
        },
        // 导入数据  请求后台接口
        async uploadrawmaterial(file) {
            const formData = new FormData()
            formData.append('file', file.file)
            let partPlanIds = this.selectData.map(item => item.id)
            let loadingInstance = this.$Loading.service();
            let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/dischargeImport103?partplanids=" + partPlanIds.join(','), {
                method: "post",
                headers: {
                    "Content-Type": "multipart/form-data"
                }, body: formData
            })
            this.loading = false;
            res.json().then((data) => {
                this.rawmaterialfileList = []; //清空数据
                this.$refs.rawmateriauploadref.clearFiles();
                this.$nextTick(() => { loadingInstance.close(); });
                if (data.status == 200) {
                    this.activeName = '1'
                    this.$message.success({ message: '文件导入成功!' });
                    this.Spelling_format = {}
                    setTimeout(() => {
                        this.get_data_List()
                    }, 500);
                } else {
                    this.$message.error({ message: data.info || '文件上传失败' });
                }
            })

        },
        // 弹窗按钮点击事件 1模版下载 2切法调整 3数据统计 4料单操作
        Materialdischarge(e) {
            if (e == 1) { 
                let loadingInstance = this.$Loading.service();
                window.open("/clf/web/103排料导入模版.xlsx");
                setTimeout(() => {
                    this.$nextTick(() => { loadingInstance.close(); });
                    this.$message.success({ message: '模版下载成功!' });
                }, 500);
            } else if (e == 2) {
                let checklist = []
                for (let index = 0; index < this.import_Data.length; index++) {
                    if (Number(this.import_Data[index].check) == 0) {
                        checklist.push(this.import_Data[index].check)
                    }
                }
                if (checklist.length == this.import_Data.length) {
                    // this.$message.error({ message: '暂无可调整的数据' }); return
                }
                this.$confirm('确定要将切法调整吗?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let loadingInstance = this.$Loading.service();
                    this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/cuttingAdjustment/" + this.selectData[0].id, {}).then((res) => {
                        this.$nextTick(() => { loadingInstance.close(); });
                        if (res.status == 200) {
                            if (res.data.status == 200) {
                                this.Spelling_format = {}
                                this.$message.success({ message: res.data.info });
                                setTimeout(() => {
                                    this.get_data_List();
                                }, 500);
                                return
                            } else {
                                this.$message.error({ message: res.data.info || '调整失败！'+res.data.status }); return
                            }
                        }
                    });
                }).catch(() => {

                });

            } else if (e == 3) {
                this.$refs.datastatistics.handchange(true);
                setTimeout(() => {
                    this.get_datastatistics()
                }, 300);
            } else {
                this.$refs.part.handchange(true);
                setTimeout(() => {
                    this.get_select_Data()
                }, 300);

            }

        },
        // tab切换
        handleClick(tab, event) {
            this.import_Data = []
            this.import_Data2 = []
            this.import_Data3 = []
            this.Spelling_format = {}
            this.Spelling_format1 = {}
            this.Spelling_format2 = {}
            this.get_data_List()
        },
        // 获取所有月份  当前年 月
        get_month() {
            var dataArr = [];
            var data = new Date();
            // 获取当前的年
            let currentYear = data.getFullYear();
            this.queryVo.momYear = data.getTime()
            // 获取当前的月份
            let currentMonth = data.getMonth() + 1;
            this.queryVo.momMonth = [util.formatMonth(currentMonth)]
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
                id: util.formatMonth(item),
                month: item + "月",
                });
            })
            this.monthArr = monthArr
        },
        // 判断导入弹窗列表 校验字段
        cellStyle1({ row, column, rowIndex, columnIndex }) {
            if (columnIndex == Number(row.lengths) + 6 && row.check < 0||row.checktotal< 0) {
                return 'background-color:red'
            }
        },
        // 判断导入弹窗列表 校验字段
        cellStyle2({ row, column, rowIndex, columnIndex }) {
            if (columnIndex == Number(row.lengths) + 6 && row.check < 0) {
                return 'background-color:red'
            }
        },
        // 校验数据列表变色 不满足 红色
        cellStyle3({ row, column, rowIndex, columnIndex }) {
            if (row.check != '1') {
                return 'background-color:red'
            }
        },
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }
        },
        // 弹窗取消 
        cancellation_renwu() {
            this.activeName = '1'
            this.$refs.modalrenwu.handchange(false);
            this.import_Data = []
            this.import_Data2 = []
            this.Spelling_format = {}
            this.Spelling_format1 = {}
            this.Spelling_format2 = {}
        },
        // 提交排料方法
        SubmitMaterial() {
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/dischargeImport/" + this.selectData[0].id, {}).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.$message.success({ message: "确认导入成功！" });
                        this.cancellation_renwu()
                        setTimeout(() => {
                            this.loadData()
                        }, 500);
                    } else {
                        this.$message.error({ message: res.data.info || '导入失败！'+res.data.status }); return
                    }
                }
            });
        },
        // 弹窗确定
        saveclick_renwu(e) {
            if (this.import_Data.length == 0) {
                this.$message.error({ message: "请先上传文件后再确认导入！" }); return
            }
            if (!this.momqfrealdetail) {
                this.$message.error({ message: "请先进行切法调整再操作！" }); return
            }
            let loadingInstance = this.$Loading.service();
            this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/dataVerification/" + this.selectData[0].id, {}).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        if (res.data.data && res.data.data.length > 0) {
                            let show = true
                            for (let index = 0; index < res.data.data.length; index++) {
                                if (res.data.data[index].check == '0') {
                                    show = false
                                    // this.$message.error({ message:'数据校验列表中包含了不满足的数据，无法提交!' }); return
                                }
                            }
                            if (show == false) {
                                this.$confirm('数据校验列表中包含了不满足的数据,是否提交？', '温馨提示', {
                                    confirmButtonText: '继续提交',
                                    cancelButtonText: '取消',
                                    type: 'warning'
                                }).then(() => {
                                    setTimeout(() => {
                                        this.SubmitMaterial()
                                    }, 200);
                                }).catch(() => { })
                            } else {
                                setTimeout(() => {
                                    this.SubmitMaterial()
                                }, 200);
                            }
                        } else {
                            this.$message.error({ message: '数据校验不满足，请检查数据!' }); return
                        }
                    } else {
                        this.$message.error({ message: res.data.info || '接口执行失败！!' }); return
                    }
                } else {
                    this.import_Data3 = []
                }
            });

        },
        // 获取主列表数据方法
        loadData(e) {
            if (e == 1) { this.isPagination.pageNumber = 1 }
            this.queryVo = util.funtrim(this.queryVo);
            let datas = {
                momYear: this.queryVo.momYear,
                momMonth: this.queryVo.momMonth ? this.queryVo.momMonth.join(",") : '',
                currentPage: this.isPagination.pageNumber,
                pageSize: this.isPagination.pageSize,
                momJobNumber: this.queryVo.momJobNumber,
                momPartsDrawingNumber: this.queryVo.momPartsDrawingNumber,
            }
            if (datas.momYear) {
                var data = new Date(datas.momYear);
                datas.momYear = data.getFullYear() + '';
            }
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/dischargeImportHomePage", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        if (res.data.data && res.data.data.length > 0) {
                            res.data.data.sort((a, b) => {
                                return a.momjobnumber - b.momjobnumber
                            })
                        }
                        this.tableData = res.data.data
                        this.isPagination.total = res.data.total
                    } else {
                        this.isPagination.total = 0
                        this.tableData = []
                        this.$message.error({ message: res.data.info }); return
                    }
                } else {
                    this.isPagination.total = 0
                    this.tableData = [];
                }
            });
        },
        // 排料导入  导入删除 
        inspectclick(e) {
            if (e == 1) {
                for (let index = 0; index < this.selectData.length; index++) {
                    let item = this.selectData[index];
                    if (item.layoutstatus == 1||item.layoutstatus == 2) {
                        this.$message.error({ message: "只有未排料的才能导入数据，请重新选择！" }); return
                    }
                    if (item.momrawbatch != item.momrawbatch) {
                        this.$message.error({ message: '已选中数据的原材料批次号不一致，请重新选择！' }); return
                    }
                }
                this.popuptitle = '排料导入'
                this.$refs.modalrenwu.handchange(true);   //打开探伤任务弹窗
                setTimeout(() => {
                    this.get_data_List()
                }, 500);
            } else if (e == 2) {
                this.$confirm('确定已选中的数据删除吗?', '提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    let partplanid = this.selectData.map(item => item.id)
                    let loadingInstance = this.$Loading.service();
                    this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/dischargeDelete/" + partplanid.join(","), {
                    }).then((res) => {
                        this.$nextTick(() => { loadingInstance.close(); });
                        if (res.status == 200) {
                            if (res.data.status == 200) {
                                this.$message({ type: 'success', message: '删除成功!' });
                                this.isPagination.pageNumber = 1
                                setTimeout(() => {
                                    this.loadData()
                                }, 500);
                            } else {
                                this.$message.error({ message: res.data.info }); return
                            }

                        }
                    });
                }).catch(() => {

                });
            } else {
                for (let index = 0; index < this.selectData.length; index++) {
                    let item = this.selectData[index];
                    if (item.layoutstatus != 2) {
                        this.$message.error({ message: "只有已排料的才能追加导入数据，请重新选择！" }); return
                    }
                    if (item.momrawbatch != this.selectData[0].momrawbatch) {
                        this.$message.error({ message: '已选中数据的原材料批次号不一致，请重新选择！' }); return
                    }
                }
                this.popuptitle = '追加导入'
                this.$refs.modalrenwu.handchange(true);   //打开探伤任务弹窗
                setTimeout(() => {
                    this.get_data_List()
                }, 500);
            }
        },
        // 主列表行点击事件
        handleRowClick(row) {
            // this.handleRowClickdata = row
        },
        // 重置主列表筛选条件
        resetForm() {
           this.queryVo=util.resetForm(this.queryVo)
            this.loadData(1)
        },
        //主列表 一页显示条数  
        handlePageSize(e) {
            this.isPagination.pageSize = e;
            this.loadData(1)
        },
        // 主列表 页码
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.loadData()
        },
        //料单列表 一页显示条数  
        handlePageSize2(e) {
            this.isPaginationMaterials.pageSize = e;
            this.get_select_Data()
        },
        // 料单列表 页码
        handlePageNumber2(e) {
            this.isPaginationMaterials.pageNumber = e;
            this.get_select_Data()
        },
        // 获取选中的ids 
        handleSelectionChange(e) {
            this.selectData = e
        },
    }
}
</script>
<style scoped>
.elinput { 
    padding-right: 20px
}

.header_view {
    flex-wrap: wrap;
    /* width: 99%; */
    margin: auto;
    padding-top: 10px;
    padding-bottom: 0;
}

.header_view>div {
    margin-right: 20px;
    margin-bottom: 15px;
}

.el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 15px 25px 15px 25px;
}

.el-tabs__nav-wrap::after {
    content: "";
    position: absolute;
    left: 0;
    bottom: 0;
    width: 100%;
    height: 2px;
    background-color: #fff;
    z-index: 1;
}

.Materialdischarge_header {
    width: 100%;
    display: flex;
    align-items: center;
    justify-content: space-between;
}
</style>