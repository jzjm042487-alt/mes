
<template>
  <div>
    <!-- 搜索栏-->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%;">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              工号：
              <el-input style="width: 140px" v-model="queryVo.jobNumber" clearable @keyup.enter.native="loadData(1)"
                placeholder="工号" size="mini"></el-input>
            </div>
            <div>
              部件图号：
              <el-input style="width: 140px" v-model="queryVo.partDrawingNumber" clearable
                @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
            </div>
            <div>
              零件图号：
              <el-input style="width: 140px" v-model="queryVo.dispatchOrderId_componentDrawingNumber" clearable
                @keyup.enter.native="loadData(1)" placeholder="零件图号" size="mini"></el-input>
            </div>
            <div>
              工序名称：
              <el-input style="width: 140px" v-model="queryVo.dispatchOrderId_processName" clearable
                @keyup.enter.native="loadData(1)" placeholder="工序名称" size="mini"></el-input>
            </div>
            <div>
              状态：
              <el-select style="width: 140px" v-model="queryVo.taskStatus" @change="loadData(1)" clearable size="mini"
                placeholder="状态">
                <el-option v-for="item in statusdata" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div>
              质检类型：
              <el-select style="width: 140px" v-model="queryVo.qcTaskType" @change="loadData(1)" clearable size="mini"
                placeholder="质检类型">
                <el-option label="专检" value="2"></el-option>
                <el-option label="自检" value="3"></el-option>
                <el-option label="首检" value="4"></el-option>
                <el-option label="抽检" value="5"></el-option>
                <el-option label="互检" value="6"></el-option>
              </el-select>
            </div>
            <div>
              装配批次号/流程号：
              <el-input style="width: 140px" v-model="queryVo.assemblyBatchNo" clearable
                @keyup.enter.native="loadData(1)" placeholder="装配批次号/流程号" size="mini"></el-input>
            </div>
            <div>
              报检日期：
              <el-date-picker size="mini" @change="dateclick_change" v-model="datevalue" type="daterange" range-separator="至"
                start-placeholder="开始日期" end-placeholder="结束日期">
              </el-date-picker>
            </div>
            <div>
              录入报工日期：
              <el-date-picker size="mini" @change="dateclick_change2" v-model="datevalue2" type="daterange" range-separator="至"
                start-placeholder="开始日期" end-placeholder="结束日期">
              </el-date-picker>
            </div>
            <div>
              派工单批次号：
              <el-input style="width: 140px" v-model="queryVo.dispatchOrderId_batchNo" clearable
                @keyup.enter.native="loadData(1)" placeholder="派工单批次号" size="mini"></el-input>
            </div>
            <div>
              表单名称：
              <el-select style="width: 140px" v-model="queryVo.qcFormTemplateId" @change="loadData(1)" clearable
                filterable size="mini" placeholder="表单名称">
                <el-option v-for="(item) in qcFormTemplateNamelist" :key="item.id" :label="item.name"
                  :value="item.id"></el-option>
              </el-select>
            </div>
            <div>
              是否生成报告：
              <el-select style="width: 150px" v-model="queryVo.generateQcReport" @change="loadData(1)" clearable
                size="mini" placeholder="状态">
                <el-option label="未生成" value="0"></el-option>
                <el-option label="已生成" value="1"></el-option>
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
    <div class="main-table">
        <!-- 主页表格 -->
        <div>
          <!-- 表头功能栏 -->
          <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
            <div class="fx" style="align-items: baseline">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>质检项目</h4>
            </div>
            <div class="fx fx-group">
              <el-button size="small" :disabled="selectData.length != 1" @click="inspectclick(4)">任务拆分</el-button>
              <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick(3)">生成报告</el-button>
              <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick(1)">报检</el-button>
              <el-button size="small" :disabled="selectData.length == 0 ? true : false"
                @click="inspectclick(2)">派工</el-button>
            </div>
          </div>
          <!-- 表格主体-->
          <div class="table-body fx-fill">
            <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="selection" :columns="columns"
              ref="multipleTable" height="34vh" :table-data="tableData"
              @handleRowClick="handleRowClick" :isPagination="isPagination" @handlePageSize="handlePageSize"
              @handlePageNumber="handlePageNumber" @selection-change="handleSelectionChange">
              <template slot="generateQcReport" slot-scope="{ row }">
                <el-tag size="mini" type="warning" v-if="row.generateQcReport == 0 || row.generateQcReport == null"
                  effect="dark">未生成</el-tag>
                <el-tag size="mini" type="success" v-else-if="row.generateQcReport == 1" effect="dark">已生成</el-tag>
                <span v-else>-</span>
              </template>
              <template slot="taskStatus" slot-scope="{ row }">
                <span v-if="row.taskStatus == '0'">待报检</span>
                <span v-if="row.taskStatus == '1'">已报检</span>
                <span v-if="row.taskStatus == '2'">已派工</span>
                <span v-if="row.taskStatus == '3'">录入已完工</span>
                <span v-if="row.taskStatus == '4'">评片已完成</span>
              </template>
              <template slot="qualified" slot-scope="{ row }">
                <!-- <span v-if="row.qualified == 1">不合格</span>
                  <span v-else>合格</span> -->
                <el-tag type="" size="mini" v-if="row.qualified == 0 || row.qualified == null" effect="dark">未检</el-tag>
                <el-tag type="danger" size="mini" v-else-if="row.qualified == 1" effect="dark">不合格</el-tag>
                <el-tag type="success" size="mini" v-else effect="dark">合格</el-tag>
              </template>

              <!-- 报检日期 -->
              <template slot="declarantTime" slot-scope="{ row }">
                <span>{{
                  row.declarantTime ? row.declarantTime.substring(0, 16) : "-"
                }}</span>
              </template>
              <!-- 派工日期 -->
              <template slot="dispatchTime" slot-scope="{ row }">
                <span>{{
                  row.dispatchTime ? row.dispatchTime.substring(0, 16) : "-"
                }}</span>
              </template>
              <!-- /  :disabled="scope.row.taskStatus != '2'" -->
              <template slot="action" slot-scope="scope">
                <el-button type="danger" size="mini" @click.stop="withdraw(scope, 3)">报工</el-button>
              </template>
            </VTable>
          </div>
        </div>
        <!-- 质检明细 -->
        <div style="padding-bottom: 40px; width: 98%; margin: auto">
          <div class="table-header fx-b-c" style="padding: 0px">
            <div class="fx" style="align-items: baseline">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>质检明细</h4>
            </div>
          </div>
          <!-- 表格主体 -->
          <div class="" v-loading="loading" element-loading-text="加载中...">
            <el-table :data="material_detail" :border="true" height="38vh" ref="ELTABLE1"
              :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
              <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
              <el-table-column align="center" label="项次分组" prop="qcGroupName" resizable></el-table-column>
              <el-table-column align="center" label="项次名称" prop="qcItemName" resizable></el-table-column>
              <el-table-column align="center" label="检验结果" prop="qcResult" resizable width="280">
                <template slot-scope="{row}">
                  <span>{{ row.qcResult || '-' }}</span>
                </template>
              </el-table-column>
              <el-table-column align="center" label="项次类型" prop="qdtDefaultId" resizable>
                <template slot-scope="{row}">
                  <div v-if="row.qdtDefaultId">
                    <span v-if="row.qdtDefaultId.qdtDefaultId_itemId_qcType == 1">定性</span>
                    <span v-if="row.qdtDefaultId.qdtDefaultId_itemId_qcType == 2">定量</span>
                    <span v-if="row.qdtDefaultId.qdtDefaultId_itemId_qcType == 3">自定义</span>
                  </div>
                </template>
              </el-table-column>
              <el-table-column align="center" label="控件类型" prop="qdtDefaultId" resizable>
                <template slot-scope="{row}">
                  <div v-if="row.qdtDefaultId">
                    <span v-if="row.qdtDefaultId.qdtDefaultId_itemId_moduleType == 1">字符串输入框</span>
                    <span v-if="row.qdtDefaultId.qdtDefaultId_itemId_moduleType == 2">数字输入框</span>
                    <span v-if="row.qdtDefaultId.qdtDefaultId_itemId_moduleType == 3">单选框</span>
                    <span v-if="row.qdtDefaultId.qdtDefaultId_itemId_moduleType == 4">多选框</span>
                    <span v-if="row.qdtDefaultId.qdtDefaultId_itemId_moduleType == 5">文件上传</span>
                  </div>
                </template>
              </el-table-column>
              <el-table-column align="center" label="结果组数" prop="qdtDefaultId" resizable>
                <template slot-scope="{row}">
                  <span v-if="row.qdtDefaultId">{{ row.qdtDefaultId.qdtDefaultId_qcTemplateItemId_resultSetsNum || '-'
                  }}</span>
                </template>
              </el-table-column>
              <el-table-column align="center" label="项次值" prop="qdtDefaultId" resizable>
                <template slot-scope="{row}">
                  <span v-if="row.qdtDefaultId">{{ row.qdtDefaultId.qdtDefaultId_itemId_itemValue || '-' }}</span>
                </template>
              </el-table-column>

            </el-table>
            <div style="
                  width: 100%;
                  padding-top: 10px;
                  display: flex;
                  position: relative;
                  justify-content: flex-end;
                ">
              <el-pagination :total="isPagination2.total" :current-page="isPagination2.pageNumber"
                :page-sizes="isPagination2.pageSizeOptions" :page-size="isPagination2.pageSize" :small="true"
                @size-change="(e) => sizePageSize(e)" @current-change="(e) => currentnumber(e)"
                layout="total, sizes, prev, pager, next" background></el-pagination>
            </div>
          </div>
        </div>
    </div>
    <!-- 报工弹窗 -->
    <modals ref="modal" modal_title="检查报工" style="padding: 15px;" :disabled="disabled" save_title="确 定"
      @cancellation="cancellation" top="4vh" modal_width="90%" @save="saveclick">
      <el-form size="small" label-width="80px">
        <div style="width: 100%; margin: auto; overflow: auto" v-loading="loading" element-loading-text="加载中...">

          <div class="flex" style="
                width: 100%;
                justify-content: space-between;
                border-bottom: 1px solid #cfcdcd;
              ">
            <div class="bujian_header flex Datatemplate" style="
                  border-top: none;
                  border-bottom: none;
                  margin-bottom: 0;
                  flex-wrap: wrap;
                  padding: 0;
                ">
              <div>工号：{{ handleRowClickdata.jobNumber || "-" }}</div>
              <div>
                项目名称：{{
                  handleRowClickdata.dispatchOrderId_projectName || "-"
                }}
              </div>
              <div>
                部件图号：{{ handleRowClickdata.partDrawingNumber || "-" }}
              </div>
              <div>部件名称：{{ handleRowClickdata.partDrawingName }}</div>
              <div>
                零件图号：{{
                  handleRowClickdata.dispatchOrderId_componentDrawingNumber ||
                  "-"
                }}
              </div>
              <div>
                零件名称：{{
                  handleRowClickdata.dispatchOrderId_componentDrawingName || "-"
                }}
              </div>
              <div>
                批次号：{{ handleRowClickdata.assemblyBatchNo || "-" }}
              </div>
              <div>
                检验标准编号：{{ handleRowClickdata.qcStandardName || "-" }}
              </div>
              <div>
                检验标准名称：{{ handleRowClickdata.momLevelName || "-" }}
              </div>
              <div>
                表单名称：{{ handleRowClickdata.qcFormTemplateName || "-" }}
              </div>
              <div class="flex" style="width: 50%">
                <div style="width: 50px">工序：</div>
                <div>
                  {{ handleRowClickdata.dispatchOrderId_processContent || "-" }}
                </div>
              </div>
            </div>
          </div>
          <!-- 人员确认 -->
          <div class="flex" style="
                width: 100%;
                justify-content: space-between;
                border-bottom: 1px solid #cfcdcd;
                align-items: center;
              ">
            <div class="bujian_headers flex" style="
                  border-top: none;
                  border-bottom: none;
                  margin-bottom: 0;
                  align-items: center;
                ">

              <div style="padding-right: 0">
                人员选择：<span style="color: red">*</span>
              </div>
              <el-select style="width: 600px" multiple filterable v-model="personnelselection" clearable size="mini"
                placeholder="人员选择">
                <el-option v-for="item in personnelList" :key="item.id" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
              <div style="padding-left: 10px">
                报工时间：<span style="color: red">*</span>
              </div>
              <el-date-picker size="small" v-model="qcReportingDate" type="datetime" placeholder="选择报工时间">
              </el-date-picker>
            </div>
          </div>
          <!-- 数据模版 -->
          <div class="flex" style="
                width: 100%;
                justify-content: space-between;
                border-bottom: 1px solid #cfcdcd;
                align-items: center;
              ">
            <div class="bujian_headers" style="border-top: none; border-bottom: none; margin-bottom: 0">
              <div style="padding-right: 0">
                数据模版：<span style="color: red">*</span>
              </div>
              <el-select style="width: 600px" filterable @change="formtemplatesList_click"
                v-model="formtemplatesListdata" size="mini" placeholder="数据模版">
                <el-option v-for="item in formtemplatesList" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
          </div>
          <div>
            <div v-loading="loading" element-loading-text="加载中...">
              <el-table :data="Datatemplate_data" :height="tableHeight2" highlight-current-row border
                :header-cell-style="tableHeaderColor" :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column align="center" type="index" label="序号" width="50">
                </el-table-column>
                <el-table-column align="center" prop="groupName" width="120" label="项次分组">
                </el-table-column>
                <el-table-column align="center" prop="name" width="130" label="项次名称">
                </el-table-column>
                <el-table-column align="center" width="120" prop="qcType" label="项次分类">
                  <template slot-scope="{ row }">
                    <span v-if="row.qcType == 1">定性</span>
                    <span v-if="row.qcType == 2">定量</span>
                    <span v-if="row.qcType == 3">自定义</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="moduleType" width="120" label="控件类型">
                  <template slot-scope="{ row }">
                    <!-- (1:字符串输入框,2:数字输入框,3:单选框,4:多选框,5:文件上传) -->
                    <span v-if="row.moduleType == 1">字符串输入框</span>
                    <span v-if="row.moduleType == 2">数字输入框</span>
                    <span v-if="row.moduleType == 3">单选框</span>
                    <span v-if="row.moduleType == 4">多选框</span>
                    <span v-if="row.moduleType == 5">文件上传</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="itemValue2" label="控件值" width="150">
                </el-table-column>
                <el-table-column align="center" prop="technicalFile" width="150" label="技术要求">
                  <template slot-scope="{ row }">
                    <span>{{ row.technicalFile || "-" }}</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="precisionNum" width="120" label="精度(小数位数)">
                  <template slot-scope="{ row }">
                    <div v-if="row.moduleType == 2">
                      <el-input style="width: 80px; margin-right: 10px" maxlength="1" size="small" type="text"
                        v-model="row.precisionNum" placeholder="请输入"></el-input>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="notes" label="默认值">
                  <template slot-scope="scope">
                    <div v-if="scope.row.dynamicValue == 1">
                      <el-select v-model="scope.row.resultSetsNum" filterable clearable
                        @visible-change="dynamicValue_change(scope.row)" style="width: 90%;" placeholder="请选择">
                        <el-option v-for="(items, indexs) in scope.row.defaultValue3" :key="indexs" :label="items"
                          :value="items"></el-option>
                      </el-select>
                    </div>
                    <div v-else>
                      <!-- 文本输入框 -->
                      <div v-if="scope.row.qcType == 3 && scope.row.moduleType == 1">
                        <el-input style="width: 30%; margin-right: 10px" size="small" type="text"
                          v-for="(item, index) in scope.row.resultSetsNum" :key="index" v-model="item.value"
                          placeholder="请输入"></el-input>
                      </div>
                      <div v-if="scope.row.qcType == 2 && scope.row.moduleType == 1">
                        <el-input style="width: 30%; margin-right: 10px" size="small" type="text"
                          v-for="(item, index) in scope.row.resultSetsNum" :key="index" v-model="item.value"
                          placeholder="请输入"></el-input>
                      </div>
                      <!-- 数字输入框 没有小数点 -->
                      <div v-if="scope.row.qcType == 3 && scope.row.moduleType == 2">
                        <el-input style="width: 30%; margin-right: 10px"
                          v-for="(item, index) in scope.row.resultSetsNum" :key="index" type="number"
                          v-model="item.value" placeholder="请输入"></el-input>
                      </div>
                      <!-- 数字输入框 有数点 -->
                      <div v-if="scope.row.qcType == 2 && scope.row.moduleType == 2">
                        <el-input style="width: 30%; margin-right: 10px"
                          v-for="(item, index) in scope.row.resultSetsNum" :key="index" type="number"
                          v-model="item.value" placeholder="请输入"></el-input>
                      </div>
                      <!-- 单选按钮 -->
                      <div v-if="
                        scope.row.moduleType == 3 &&
                        scope.row.itemValue.length > 0
                      ">
                        <el-radio v-model="scope.row.defaultValue" size="mini" :label="item"
                          v-for="(item, index) in scope.row.itemValue" :key="index"></el-radio>
                      </div>
                      <!-- 多选按钮 -->
                      <div v-if="
                        scope.row.moduleType == 4 &&
                        scope.row.itemValue.length > 0
                      ">
                        <el-checkbox-group v-model="scope.row.defaultValue">
                          <el-checkbox v-for="(item, index) in scope.row.itemValue" :key="index"
                            :label="item"></el-checkbox>
                        </el-checkbox-group>
                      </div>
                      <!-- 文件上传 multiple  :on-exceed="handleExceed" v-if="scope.row.moduleType==5"-->
                      <div v-if="scope.row.moduleType == 5" @click="uploadclick(scope)">
                        <div v-if="scope.row.defaultValue.length < 1">
                          <el-upload action :limit="1" ref="rawmateriauploadref" :show-file-list="false"
                            :http-request="UploadImage" :file-list="fileListyuancail">
                            <el-button size="small" >点击上传</el-button>
                          </el-upload>
                        </div>
                        <div v-else>
                          <div v-for="(itemimg, index) in scope.row.defaultValue" :key="index">
                            <el-button size="small" @click="img_change(itemimg, index, 1)">预览</el-button>
                            <el-button size="small" @click="img_change(itemimg, index, 2)">删除</el-button>
                          </div>
                        </div>
                      </div>
                    </div>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
        </div>
      </el-form>
    </modals>
    <!-- 派工弹窗 -->
    <modals ref="modalpaigong" modal_title="派工" :disabled="disabled" save_title="确 定" @cancellation="cancellation"
      top="10vh" modal_width="40%" @save="saveclick(2)">
      <el-form size="small" label-width="80px">
        <div>
          <!-- 人员确认 -->
          <div class="flex" style="
                width: 100%;
                justify-content: space-between;
                align-items: center;
              ">
            <div class="bujian_headers flex" style="
                  border-top: none;
                  border-bottom: none;
                  margin-bottom: 0;
                  align-items: center;
                ">
              <div style="padding-right: 0">
                人员选择：<span style="color: red">*</span>
              </div>
              <el-select style="width: 400px" v-model="Dispatchingpersonnel" clearable filterable size="mini"
                placeholder="人员选择">
                <el-option v-for="item in personnelList" :key="item.id" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
          </div>
        </div>
      </el-form>
    </modals>
    <!-- 任务拆分弹窗 -->
    <modals ref="modalchaifen" modal_title="任务拆分"  save_title="确 定" @cancellation="cancelchaifen"
      top="10vh" modal_width="30%" @save="savechaifen">
      <el-form size="small" label-width="80px">
        <div>
          任务数量:
           <el-input style="width: 80%" type="number" v-model="chaifencount" clearable placeholder="任务数量" size="mini"></el-input>
        </div>
      </el-form>
    </modals>
    <el-dialog title="预览" top="4vh" center :visible.sync="image_Preview" width="80%" :close-on-click-modal="true"
      :show-close="false">
      <el-image style="width: auto; height: auto" :src="imgUrl" :preview-src-list="srcList">
      </el-image>
    </el-dialog>
  </div>
</template>

<script>
import axios from "axios";
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "HomeView",
  components: {
    modals,
    VTable,
  },
  data() {
    return {
      chaifencount:0,//拆分数量
      imgUrl: '',    //图片预览的路径
      srcList: [],  //图片预览的数据数组
      upload_index: '',  //上传图片点击的当前行
      image_Preview: false,  //预览图片弹窗
      fileListyuancail: [],
      formtemplatesListdata: "", //数据模版选择的ID
      sessionId: "", //系统当前用户ID
      personnelselection: [], //报工弹窗已选人员数据
      formtemplatesList: [], //表单模版下拉数据
      personnelList: [], //选择人员下拉数据
      Datatemplate_data: [],
      datevalue: "", //选择日期的值
      datevalue2: "", //选择报工录入日期的值
      qcReportingDate: '', //报工时间
      Dispatchingpersonnel: "", //派工选择的人员ID
      handleRowClickdata: {}, //主列表行点击数据
      uodateid: "", //修改的时候查询的ID
      qcStandardName: [],
      id: "", //修改的ID
      selection: [], //检验标准列表默认选中的数据
      templateSelectionindex: "0", //检验标准下标 项次根据index根据显示对应的二维数组
      qcFormTemplateId: "", //主表模版ID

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
          label: "评片已完成",
        },
      ], //状态选择下拉数据
      // 组列表筛选条件
      queryVo: {
        dispatchOrderId_processName: '', //工序名称
        dispatchOrderId_batchNo: '',
        generateQcReport: '', //是否生成报告
        jobNumber: "", //工号
        partDrawingNumber: "", //部件图号
        qualified: '',  //检验结果
        dispatchOrderId_componentDrawingNumber: '',  //零件图号
        taskStatus: "", //状态 任务状态(任务状态-0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完
        qcTaskType: "",
        assemblyBatchNo: '', //批次号 assemblyBatchNo
        qcFormTemplateId: '',   //表单名称
      },
      qcFormTemplateNamelist: [],  //表单名称下拉数据
      declarantTime: [],  //报检日期开始 结束
      declarantTime2: [],  //录入报工日期开始 结束
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "状态",
          align: "center",
          width: "120",
          slot: "taskStatus",
          // stateList:[   { text: '新增', value: 1 },
          // { text: '更新', value: 2 },]
        },
        {
          label: "生成报告",
          align: "center",
          width: '120',
          slot: "generateQcReport",
        },
        {
          label: "检验结果",
          width: "120",
          slot: "qualified",
          align: "center",
        },
        {
          label: "工号",
          width: "120",
          // sortable: true,
          prop: "jobNumber",
          align: "center",
        },
        {
          label: "部件图号",
          width: "120",
          prop: "partDrawingNumber",
          align: "center",
        },
        {
          label: "表单名称",
          width: '150',
          prop: "qcFormTemplateName",
          align: "center",
        },
        {
          label: "零件图号",
          width: "110",
          prop: "dispatchOrderId_componentDrawingNumber",
          align: "center",
        },
        {
          label: "零件名称",
          width: "150",
          prop: "dispatchOrderId_componentDrawingName",
          align: "center",
        },
        {
          label: "装配批次号/流程号",
          width: "170",
          prop: "assemblyBatchNo",
          align: "center",
        },
        {
          label: "派工单批次号",
          width: "110",
          prop: "dispatchBatchNo",
          align: "center",
        },

        {
          label: "质检点类型",
          width: "100",
          prop: "qcPointTypeName",
          align: "center",
        },
        {
          label: "检验标准",
          width: "125",
          prop: "qcStandardName",
          align: "center",
        },
        {
          label: "工序编码",
          width: "130",
          prop: "dispatchOrderId_processNo",
          align: "center",
        },


        {
          label: "工序名称",
          width: "170",
          prop: "dispatchOrderId_processName",
          align: "center",
        },
        {
          label: "坡口形式",
          width: "80",
          prop: "groove",
          align: "center",
        },
        {
          label: "焊接方法",
          width: "80",
          prop: "weldingMethod",
          align: "center",
        },

        {
          label: "报检日期",
          width: "130",
          sortable: true,
          slot: "declarantTime",
          align: "center",
        },
        {
          label: "报检人员",
          width: "80",
          prop: "declaranter",
          align: "center",
        },
        {
          label: "派工时间",
          width: "130",
          sortable: true,
          slot: "dispatchTime",
          align: "center",
        },
        {
          label: "派工人",
          width: '100',
          prop: "dispatchWorker",
          align: "center",
        },
        {
          label: "执行人",
          width: '80',
          prop: "currentWorker",
          align: "center",
        },
        {
          label: "录入报工时间",
          width: "170",
          prop: "typeInDate",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: "100px",
          fixed: "right",
          align: "center",
        },
      ],
      tableHeight:'',
      tableHeight2:'',
      material_detail: [], //明细数据列表
      disabled: false, //按钮禁用
      loading: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
      // 检验标准明细分页参数
      isPagination2: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
    };
  },
  computed: {},
  watch: {},
  mounted() { 
    // 监听浏览器窗口变化，动态计算表格高度，
    window.onresize = () => {
      return (() => {
        this.tableHeight = window.innerHeight - 400+'px'
        this.tableHeight2 = window.innerHeight - 430+'px'
      })()
    }
  },
  created() {
    this.tableHeight = window.innerHeight - 400+'px'
    this.tableHeight2 = window.innerHeight - 430+'px'
    this.loadData(); //获取主页面数据
    this.get_users(); //获取用户数据
    this.get_currentuser(); //获取当前用户
    this.get_qcFormTemplateName();
  },
  methods: {
    // 触发动态表单的时候
    dynamicValue_change(e) {
      let defaultValueArr = []
      if (e.name) {
        for (let i = 0; i < e.defaultValue.length; i++) {
          let item = e.defaultValue[i];
          for (const key in item) {
            if (item.hasOwnProperty(key)) {
              if (e.name && e.name == key) {
                defaultValueArr.push(item[key])
              }
            }
          }
        }
      }
      if (e.referenceNames) {
        let arrlist = []
        let referenceNames = e.referenceNames.split(',')
        this.Datatemplate_data.forEach((items) => {
          referenceNames.forEach((item3) => {
            if (item3 == items.name) {
              for (let i = 0; i < items.defaultValue.length; i++) {
                let item2 = items.defaultValue[i];
                for (const key in item2) {
                  if (item2.hasOwnProperty(key)) {
                    if (items.resultSetsNum && items.resultSetsNum == item2[key]) {
                      arrlist.push(item2)
                    }
                  }
                }
              }
            }
          })
        })
        for (let i = 0; i < arrlist.length; i++) {
          let item2 = arrlist[i];
          for (const key in item2) {
            if (item2.hasOwnProperty(key)) {
              if (e.name && e.name == key) {
                defaultValueArr.push(item2[key])
              }
            }
          }
        }
      }
      if (defaultValueArr.length > 0) {
        e.defaultValue3 = Array.from(new Set(defaultValueArr))
      }
    },
    // 图片操作事件 1预览  2删除
    img_change(id, index, type) {
      if (type == 1) {
        this.imgUrl = ''
        this.srcList = []
        const imageUrl = 'http://' + location.host + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + id
        this.imgUrl = imageUrl;
        this.srcList.push(imageUrl);
        this.image_Preview = true
      } else {
         let loadingInstance = this.$Loading.service();
        this.$http.delete("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" + id).then((res) => {
          this.$nextTick(() => { loadingInstance.close(); });
          if (res) {
            this.Datatemplate_data[this.upload_index].defaultValue.splice(index, 1)
            this.$message.success({ message: '文件删除成功' });
          } else {
            this.$message.error({ message: '文件删除失败' });
          }
        });
      }
    },
    // 上传图片 请求后台接口
    async uploadimg(file) {
      let that = this
      that.$Loading.service();
      const formData = new FormData()
      formData.append('files', file.file)
      axios.post('/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload', formData,
        {
          headers: { //头部参数
            'Content-Type': 'multipart/form-data'
            // header('Access-Control-Allow-Origin:*')
          }
        }).then(function (res) { //请求成功
          let loadingInstance = that.$Loading.service();
          that.$nextTick(() => { loadingInstance.close(); });
          that.fileListyuancail = []; //清空数据
          that.$refs.rawmateriauploadref.clearFiles();
          if (res.status == 200) {
            that.Datatemplate_data[that.upload_index].defaultValue.push(res.data)
            that.$message({ message: '文件上传成功！', type: 'success' });
          }
        }).catch(function (err) {
            that.$message({ message: '文件上传失败！', type: 'error' });
             let loadingInstance = that.$Loading.service();
            that.$nextTick(() => { loadingInstance.close(); });
            that.fileListyuancail = []; //清空数据
            that.$refs.rawmateriauploadref.clearFiles();
         })

    },
    //上传图片按钮
    UploadImage(file) {
      let name = file.file.name.split('.')
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["jpg", "png", "jpeg"].some((item) => item === types);
      if (!fileType) {
        this.$message.error("格式错误！请重新选择png,jpg,jpeg格式的图片");
        this.fileListyuancail = []; //清空数据
        return;
      }
      this.uploadimg(file)
    },
    // 选择文件的时候获取当前行的数据  index
    uploadclick(e) {
      this.upload_index = e.$index
    },
    remoteMethod(query) {
      this.get_users(query);
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 检查报工弹窗 新增表单按钮
    Formaddition() { },
    // 选择筛选日期
    dateclick_change(e) {
      if (e) {
        this.declarantTime = [util.datachange2(e[0]) + ' ' + '00:00:00', util.datachange2(e[1]) + ' ' + '23:59:59']
      } else {
        this.declarantTime = []
      }
      this.loadData()
    },
    // 选择报工录入筛选日期
    dateclick_change2(e) {
      if (e) {
        this.declarantTime2 = [util.datachange2(e[0]) + ' ' + '00:00:00', util.datachange2(e[1]) + ' ' + '23:59:59']
      } else {
        this.declarantTime2 = []
      }
      this.loadData()
    },
    // 根据检验标准id获取检验标准数据
    get_qcStandardName(id) {
      let data = {
        datalist: [{ name: 'id', value: id }],
        IsUsePagination: false,
      };
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        if (res.status == 200) {
          if (res.data.returnValue.result.length > 0) {
            this.handleRowClickdata.qcStandardName = res.data.returnValue.result[0].momLLevelCode
            this.handleRowClickdata.momLevelName = res.data.returnValue.result[0].momLevelName
          }

        }
      });
    },
    // 弹窗取消
    cancellation() {
      this.Dispatchingpersonnel = "", //清空派工已选择的人员ID
      this.personnelselection = [];
      this.formtemplatesListdata = "";
      this.Datatemplate_data = [];
      this.$refs.modal.handchange(false);
      this.$refs.modalpaigong.handchange(false);
    },
    // 弹窗确定
    saveclick(e) {
      if (e) {
        if (!this.Dispatchingpersonnel) {
          this.$message({ type: "error", message: "请选择人员！" });
          return;
        } else {
          this.disabled = true;
          let ids = [];
          this.selectData.forEach((item) => {
            ids.push(item.id);
          });
          let datas = [
            {
              id: ids.join(","),
              dispatchWorker: this.Dispatchingpersonnel,
            },
          ];
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcDispatch", datas).then((res) => {
            this.disabled = false;
            if (res.status != 500) {
              this.$message({ type: "success", message: "派工成功!" });
              this.cancellation();
              setTimeout(() => {
                this.loadData();
              }, 500);
            }
          });
        }
      } else {
        if (this.personnelselection.length == 0) {
          this.$message({ type: "error", message: "请选择人员！" });
          return;
        }
        if (!this.qcReportingDate) {
          this.$message({ type: "error", message: "请选择报工时间！" });
          return;
        }
        if (!this.formtemplatesListdata) {
          this.$message({ type: "error", message: "请选择数据模版！" });
          return;
        }
        let datas = {
          id: this.handleRowClickdata.id, //普通质检任务
          reportWorkerIds: this.personnelselection, //报工人Id(多个用逗号隔开)
          qdtDefaultId: this.formtemplatesListdata, //数据模版ID
          qcReportingDate: util.datachange(this.qcReportingDate),
          qcTypeInResults: [],
        };
        let show = true;
        for (let index = 0; index < this.Datatemplate_data.length; index++) {
          if (Array.isArray(this.Datatemplate_data[index].resultSetsNum)) {
            this.Datatemplate_data[index].resultSetsNum.forEach(
              (item, indexs) => {
                if (this.Datatemplate_data[index].precisionNum > 0) {
                  if (
                    this.Datatemplate_data[index].precisionNum > 0 &&
                    item.value != ""
                  ) {
                    let digitdata = item.value.split(".");
                    if (digitdata.length > 1) {
                      if (
                        digitdata[1].length >
                        this.Datatemplate_data[index].precisionNum
                      ) {
                        show = false;
                        this.$notify.error({
                          message:
                            "数据模版的第" +
                            Number(index + 1) +
                            "条数据默认值第" +
                            Number(indexs + 1) +
                            "输入框的小数位数不能大于" +
                            this.Datatemplate_data[index].precisionNum +
                            "位",
                        });
                        return;
                      }
                    }
                  }
                  if (
                    this.Datatemplate_data[index].precisionNum == 0 &&
                    item.value != ""
                  ) {
                    let digitdata = item.value.split(".");
                    if (digitdata.length > 1) {
                      show = false;
                      this.$notify.error({
                        message:
                          "数据模版的第" +
                          Number(index + 1) +
                          "条数据默认值第" +
                          Number(indexs + 1) +
                          "输入框的不能有小数点",
                      });
                      return;
                    }
                  }
                }
              }
            );
          }
        }
        if (!show) {
          return;
        }
        this.Datatemplate_data.forEach((item, index) => {
          if (
            (item.qcType == 3 && item.moduleType == 1) ||
            (item.qcType == 3 && item.moduleType == 2) ||
            (item.qcType == 2 && item.moduleType == 2) ||
            (item.qcType == 1 && item.moduleType == 2) ||
            (item.qcType == 2 && item.moduleType == 1)
          ) {
            let defaultValue2 = [];
            for (let index = 0; index < item.resultSetsNum.length; index++) {
              defaultValue2.push(item.resultSetsNum[index].value);
            }
            item.defaultValue2 = defaultValue2;
          }
          if (item.moduleType == 4) {
            let defaultValue2 = [];
            item.defaultValue.forEach((item2) => {
              defaultValue2.push(item2);
            });
            item.defaultValue2 = defaultValue2;
          } else if (item.moduleType == 3) {
            item.defaultValue2 = [item.defaultValue];
          } else if (item.moduleType == 5) {
            item.defaultValue2 = [item.defaultValue];
          }
          if (item.dynamicValue == 1) {
            item.defaultValue2 = [item.resultSetsNum];
          }
          datas.qcTypeInResults.push({
            id: "", //数据ID 不传值可选
            qcRelationId: "", //普通质检ID,探伤片位ID 不传值可选
            qdtDefaultId: item.qdtDefaultId,
            qcGroupName: item.groupName, //项次分组名称
            qcItemName: item.name, //项次名称
            qcResult: item.defaultValue2
              ? item.defaultValue2.join(",")
              : item.defaultValue2, //默认值(多个用逗号隔开)
          });
        });
        this.loading = true;
        this.disabled = true;
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/normal/typeIn",
            datas
          )
          .then((res) => {
            this.loading = false;
            this.disabled = false;
            if (res.status != 500) {
              this.$message.success({ message: "报工成功！" });
              this.cancellation();
              setTimeout(() => {
                this.loadData();
              }, 500);
            }
          });
      }
    },
    // 主列表操作按钮  报工
    withdraw(scope, type) {
      let sessionId = ''
      this.personnelList.forEach(item => {
        if (this.sessionId == item.userCode) {
          sessionId = item.userId
        }
      })
      this.personnelselection = sessionId ? [sessionId] : []
      this.handleRowClickdata = scope.row;
      if (this.handleRowClickdata.qcStandardId) {
        this.get_qcStandardName(this.handleRowClickdata.qcStandardId)
      }
      this.get_formtemplates(); //获取表单模版下拉数据
      this.$refs.modal.handchange(true);
      this.qcReportingDate = util.datachange(this.qcReportingDate)
    },
    // 下拉选择数据模版
    formtemplatesList_click(e) {
      this.Datatemplate_data = [];
      this.get_Data_template_detail(e);
    },
    // 获取表单名称下拉数据
    get_qcFormTemplateName() {
      let data = {
        datalist: [],
        IsUsePagination: false,
      };
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter",
        this.$axiosdata(data)).then((res) => {
          this.loading = false;
          if (res.status == 200) {
            let arrList = []
            res.data.returnValue.result.forEach(item => {
              if (item.performType != '6') {
                arrList.push(item)
              }
            })
            this.qcFormTemplateNamelist = arrList;
          }
        });
    },
    // 获取表单模版下拉选择数据
    get_formtemplates() {
      let param = {
        qcFormTemplateId: this.handleRowClickdata.qcFormTemplateId,
        qcStandardId: this.handleRowClickdata.qcStandardId,
      };
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcDataTemplate", JSON.stringify(param)).then((res) => {
        if (res.status == 200) {
          let arr = [];
          res.data.forEach((item) => {
            arr.push({
              value: item.id,
              label: item.name,
            });
          });
          this.formtemplatesList = arr;
        }
      });
    },
    // 获取质检明细数据
    get_queryQcGroupItemdetail() {
      this.loading = true;
      let data = {
        datalist: [{ name: "qcRelationId", value: this.handleRowClickdata.id }],
        IsUsePagination: true,
        pageNumber: this.isPagination2.pageNumber,
        pageSize: this.isPagination2.pageSize,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/qctypeinresultpage_frm/extension/filter",
          this.$axiosdata(data)
        )
        .then((res) => {
          this.loading = false;
          if (res.status == 200) {
            this.material_detail = res.data.returnValue.result;
            this.isPagination2.total =
              res.data.returnValue.pagination.totalCount;
          }
        });
    },
    // 根据数据模版单条数据ID查询数据模版详情
    get_Data_template_detail(id) {
      this.loading = true;
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultById/" +
          id
        )
        .then((res) => {
          this.loading = false;
          if (res.status == 200) {
            res.data.qcItemVoList.forEach((item) => {
              item.itemValue2 = item.itemValue,
                item.itemValue = item.itemValue ? item.itemValue.split(",") : [],
                item.resultSetsNum = item.resultSetsNum;
              if (item.dynamicValue == 1) {
                item.defaultValue = item.defaultValue ? JSON.parse(item.defaultValue) : [];
                item.defaultValue3 = []
              } else {
                item.defaultValue = item.defaultValue ? item.defaultValue.split(",") : [];
              }
              if (
                (item.qcType == 3 && item.moduleType == 1) ||
                (item.qcType == 3 && item.moduleType == 2) ||
                (item.qcType == 2 && item.moduleType == 2) ||
                (item.qcType == 1 && item.moduleType == 2) ||
                (item.qcType == 2 && item.moduleType == 1)
              ) {
                let resultSetsNum = [];
                for (let index = 0; index < item.resultSetsNum; index++) {
                  resultSetsNum.push({ value: "" });
                }
                item.resultSetsNum = resultSetsNum;
              }
            });
            res.data.qcItemVoList.forEach((item) => {
              if (Array.isArray(item.defaultValue) && Array.isArray(item.resultSetsNum)) {
                item.defaultValue.forEach((it, in1) => {
                  item.resultSetsNum.forEach((it2, in2) => {
                    if (in1 == in2) {
                      it2.value = it;
                    }
                  });
                });
              }
              if (item.moduleType == 3 && item.itemValue.length > 0) {
                item.defaultValue = item.defaultValue[0];
              } else if (item.moduleType == 3 && item.itemValue.length == 0) {
                item.defaultValue = '合格';
                item.itemValue = ['合格', '不合格']
              }
            });
            res.data.qcItemVoList.sort((a, b) => {
              return a.sortNo - b.sortNo
            })
            this.Datatemplate_data = res.data.qcItemVoList;
          } else {
            this.Datatemplate_data = [];
          }
        });
    },
    //获取当前用户数据
    get_currentuser() {
      this.$http.get("/api/runtime/sys/v1.0/websession").then((res) => {
        if (res.status == 200) {
          this.sessionId = res.data.sessionId;
        }
      });
    },
    // 获取用户数据
    get_users() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcUsers", { teamNames: ['质检班组'] }).then((res) => {
        if (res.status == 200) {
          res.data.forEach((item) => {
            (item.value = item.userId),
              (item.label = item.teamName + '_' + item.userName)
          });
          this.personnelList = res.data
        }
      });

    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) { this.isPagination.pageNumber = 1 }
      this.queryVo = util.funtrim(this.queryVo);
      let [datearr, datearr2] = [[], []]
      if (this.declarantTime.length > 0) {
        datearr = [{
          name: 'declarantTime',
          value: this.declarantTime[0],
          Compare: 3
        }, {
          name: 'declarantTime',
          value: this.declarantTime[1],
          Compare: 5
        }]
      }
      if (this.declarantTime2.length > 0) {
        datearr2 = [{
          name: 'typeInDate',
          value: this.declarantTime2[0],
          Compare: 3
        }, {
          name: 'typeInDate',
          value: this.declarantTime2[1],
          Compare: 5
        }]
      }
      let data = {
        datalist: [],
        IsUsePagination: true,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      if (datearr.length > 0) {
        data.datalist = data.datalist.concat(datearr)
      }
      if (datearr2.length > 0) {
        data.datalist = data.datalist.concat(datearr2)
      }
      const compareMap = {
          'dispatchOrderId_componentDrawingNumber': 6,
          'dispatchOrderId_batchNo': 6,
          'jobNumber': 6,
          'partDrawingNumber': 6,
          'qcFormTemplateName': 6,
        };
      for (var i in this.queryVo) {
        if (Array.isArray(this.queryVo[i])) {
          if (this.queryVo[i].length > 0) {
            data.datalist.push({
              name: i,
              value: Array.isArray(this.queryVo[i]) ? this.queryVo[i].join(",") : this.queryVo[i],
              Compare: compareMap[i] || 0,
            });
          }
        } else {
          if (this.queryVo[i]) {
            data.datalist.push({
              name: i,
              value: this.queryVo[i],
              Compare: compareMap[i] || 0,
            });
          }
        }
      }
      data.datalist.forEach(item => {
        if (item.name == 'dispatchOrderId_batchNo') {
          item.name = 'dispatchOrderId.dispatchOrderId_batchNo'
        }
        if (item.name == 'dispatchOrderId_processName') {
          item.name = 'dispatchOrderId.dispatchOrderId_processName'
        }
      })
       let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter",
          this.$axiosdata(data)
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            this.handleRowClickdata = {}; //清空行点击事件的数据
            (this.material_detail = []), //清空明细数据
              res.data.returnValue.result.forEach((item) => {
                item.dispatchOrderId_componentDrawingName =
                  item.dispatchOrderId.dispatchOrderId_componentDrawingName;
                item.dispatchOrderId_componentDrawingNumber =
                  item.dispatchOrderId.dispatchOrderId_componentDrawingNumber;
                item.dispatchBatchNo = item.dispatchOrderId.dispatchOrderId_batchNo;
                item.dispatchOrderId_processSerialNumber =
                  item.dispatchOrderId.dispatchOrderId_processSerialNumber;
                item.dispatchOrderId_processName =
                  item.dispatchOrderId.dispatchOrderId_processName;
                item.dispatchOrderId_projectName =
                  item.dispatchOrderId.dispatchOrderId_projectName;
                item.dispatchOrderId_processContent =
                  item.dispatchOrderId.dispatchOrderId_processContent;
                item.dispatchOrderId_processNo = '【' + item.dispatchOrderId.dispatchOrderId_processNo + '】';
              });
            this.tableData = res.data.returnValue.result;
            this.material_detail = [];
            this.isPagination.total =
              res.data.returnValue.pagination.totalCount;
          } else {
            this.tableData = [];
          }
        });
    },
    // 关闭拆分弹窗
    cancelchaifen(){
      this.$refs.modalchaifen.handchange(false);
    },
    // 保存拆分
    savechaifen(){
      if (this.chaifencount <=1) {
        this.$message({
          type: "error",
          message: "任务数量不能小于2！",
        });
        return;
      }
      let loadingInstance = this.$Loading.service();
      let count = this.chaifencount>1?this.chaifencount-1:this.chaifencount
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/copyWeldQcTask", { 
        weldQcTaskIds: this.selectData.map(item => item.id),
        count: count,
       }).then((res) => {
        this.$nextTick(() => {
          loadingInstance.close();
        });
        if (res.status != 500) {
          this.$message({ type: "success", message: "拆分成功!" });
          setTimeout(() => {
            this.$refs.modalchaifen.handchange(false);
            this.loadData();
          }, 500);
        }
      });
    },

    // 1报检  2派工 3生成报告 4任务拆分
    inspectclick(e) {
      let sessionId = ''
      this.personnelList.forEach(item => {
        if (this.sessionId == item.userCode) {
          sessionId = item.userId.userId
        }
      })
      this.Dispatchingpersonnel = sessionId || ''
      if (e == 1) {
        let ids = [];
        for (let index = 0; index < this.selectData.length; index++) {
          if (this.selectData[index].taskStatus != 0) {
            this.$message({
              type: "error",
              message: "勾选的数据中包含已报检，请重新选择！",
            });
            return;
          }
          ids.push(this.selectData[index].id);
        }
        this.$confirm("是否将已选中的数据进行报检操作?", "提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
             let loadingInstance = this.$Loading.service();
            this.$http
              .post(
                "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/reportForInspection",
                ids
              )
              .then((res) => {
                this.$nextTick(() => {
                  loadingInstance.close();
                });
                if (res.status != 500) {
                  this.$message({ type: "success", message: "报检成功!" });
                  setTimeout(() => {
                    this.loadData();
                  }, 500);
                }
              });
          })
          .catch(() => { });
      } else if (e == 2) {
        for (let index = 0; index < this.selectData.length; index++) {
          if (this.selectData[index].taskStatus != 1) {
            this.$message({
              type: "error",
              message: "只有已报检的数据才可以派工，请重新选择！",
            });
            return;
          }
        }
        this.$refs.modalpaigong.handchange(true);
      } else if (e == 3) {
        /**判断条件
         * 状态：评片已完成  ；      
         * 相同工号部件号 探伤节点 探伤方式 ； 
         *  未生成质检报告
         */
        let [jobNumber, partDrawingNumber, flawNode, flawType, idslist, ids] = ['', '', '', '', [], []]
        for (let index = 0; index < this.selectData.length; index++) {
          jobNumber = this.selectData[index].jobNumber
          partDrawingNumber = this.selectData[index].partDrawingNumber
          flawNode = this.selectData[index].flawNode
          flawType = this.selectData[index].flawType
          if (this.selectData[index].generateQcReport == 1) {
            this.$message({ type: "error", message: "选中的数据包含已生成，请重新选择!" }); return;
          }
          if (this.selectData[index].taskStatus != 3 || this.selectData[index].taskStatus != 4) {
            this.$message({ type: "error", message: "录入已完工或评片完工 才能生成报告，请重新选择!" }); return;
          }
          if (this.selectData[index].jobNumber != jobNumber) {
            this.$message({ type: "error", message: "已选的数据中，工号不一致请重新选择！" }); return;
          }
          if (this.selectData[index].partDrawingNumber != partDrawingNumber) {
            this.$message({ type: "error", message: "已选的数据中，部件图号不一致请重新选择！" }); return;
          }
          if (this.selectData[index].flawNode != flawNode) {
            this.$message({ type: "error", message: "已选的数据中，探伤节点不一致请重新选择！" }); return;
          }
          if (this.selectData[index].flawType != flawType) {
            this.$message({ type: "error", message: "已选的数据中，探伤方式不一致请重新选择！" }); return;
          }
          ids.push(this.selectData[index].id.split(","));
        }
        ids.forEach(item => {
          item.forEach(item2 => {
            idslist.push(item2)
          })
        })
         let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/generateReport", idslist).then((res) => {
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status != 500) {
            this.$message({ type: "success", message: "生成报告成功!" });
            setTimeout(() => {
              this.loadData();
            }, 500);
          }
        });

      }else if (e == 4) {
        this.chaifencount=2
        this.$refs.modalchaifen.handchange(true);
      }
    },
    // 主列表行点击事件
    handleRowClick(row) {
      this.handleRowClickdata = row;
      this.get_queryQcGroupItemdetail();
    },
    // 详情分页条数
    sizePageSize(e) {
      this.isPagination2.pageSize = e;
      this.get_queryQcGroupItemdetail();
    },
    // 详情分页点击
    currentnumber(e) {
      this.isPagination2.pageNumber = e;
      this.get_queryQcGroupItemdetail();
    },
    // 重置主列表筛选条件
    resetForm() {
      this.declarantTime = [],
        this.declarantTime2 = [],
        this.datevalue = "",
        this.datevalue2 = ""
     this.queryVo=util.resetForm(this.queryVo)
      this.loadData(1);
    },
    //主列表 一页显示条数
    handlePageSize(e) {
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
  flex-wrap: wrap;
  margin: auto;
  padding-bottom: 0;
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
  /* width: 20%; */
  padding-bottom: 15px;
  padding-right: 15px;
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

</style>