<template>
  <div>
    <!-- 搜索栏-->
    <div class=" f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%;">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              工号：
              <el-input style="width: 130px" v-model="queryVo.jobNumber" clearable @keyup.enter.native="loadData(1)"
                placeholder="工号" size="mini"></el-input>
            </div>
            <div>
              项目名称：
              <el-input style="width: 130px" v-model="queryVo.projectName" clearable @keyup.enter.native="loadData(1)"
                placeholder="工序名称" size="mini"></el-input>
            </div>
            <div>
              部件图号：
              <el-input style="width: 130px" v-model="queryVo.partDrawingNumber" clearable
                @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
            </div>
            <div>
              部件名称：
              <el-input style="width: 130px" v-model="queryVo.partDrawingName" clearable
                @keyup.enter.native="loadData(1)" placeholder="部件名称" size="mini"></el-input>
            </div>
            <div>
              批次/流程号：
              <el-input style="width: 130px" v-model="queryVo.assemblyBatchNo" clearable
                @keyup.enter.native="loadData(1)" placeholder="批次/流程号" size="mini"></el-input>
            </div>
            <div>
              探伤节点：
              <el-input style="width: 130px" v-model="queryVo.flawNode" clearable @keyup.enter.native="loadData(1)"
                placeholder="探伤节点" size="mini"></el-input>
            </div>
            <div>
              探伤方式：
              <el-select style="width: 130px" v-model="queryVo.flawType" @change="loadData(1)" clearable size="mini"
                placeholder="探伤方式">
                <el-option v-for="item in tslxList" :key="item.value" :label="item.label" :value="item.label">
                </el-option>
              </el-select>
            </div>
            <div>
              焊缝类型：
              <el-input style="width: 130px" v-model="queryVo.weldTypeName" clearable @keyup.enter.native="loadData(1)"
                placeholder="焊缝类型" size="mini"></el-input>
            </div>
            <div>
              焊缝编号：
              <el-input style="width: 130px" v-model="queryVo.weldCode" clearable @keyup.enter.native="loadData(1)"
                placeholder="焊缝编号" size="mini"></el-input>
            </div>
            <div>
              状态：
              <el-select style="width: 150px" v-model="queryVo.taskStatus" @change="loadData(1)" clearable size="mini"
                placeholder="状态">
                <el-option v-for="item in statusdata" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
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
             <div>
              探伤类型：
              <el-select style="width: 140px" v-model="queryVo.qcTaskType" @change="loadData(1)" clearable size="mini"
                placeholder="质检类型">
                <el-option label="备料探伤" value="1"></el-option>
                <!-- <el-option label="专检" value="2"></el-option>
                <el-option label="自检" value="3"></el-option>
                <el-option label="首检" value="4"></el-option>
                <el-option label="抽检" value="5"></el-option>
                <el-option label="互检" value="6"></el-option> -->
                <el-option label="常规探伤" value="8"></el-option>
                <el-option label="非常规探伤" value="7"></el-option>
                <el-option label="附件探伤" value="9"></el-option>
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
          <h4>质检项目</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick(5)">撤回已报工</el-button>
          <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick(4)">撤回报告</el-button>
          <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick(3)">生成报告</el-button>
          <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick(1)">报检</el-button>
          <el-button size="small" :disabled="selectData.length == 0 ? true : false" @click="inspectclick(2)">派工</el-button>
        </div>
      </div>
      <!-- 表格主体-->
      <div class="table-body fx-fill">
        <VTable :isBorder="true" :handleRow="true" isType="selection" :columns="columns"
          ref="multipleTable" :height="tableHeight" :table-data="tableData" @handleRowClick="handleRowClick"
          :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange">

          <template slot="taskStatus" slot-scope="{ row }">
            <span v-if="row.taskStatus == '0'">待报检</span>
            <span v-if="row.taskStatus == '1'">已报检</span>
            <span v-if="row.taskStatus == '2'">已派工</span>
            <span v-if="row.taskStatus == '3'">录入已完工</span>
            <span v-if="row.taskStatus == '4'">评片已完工</span>
          </template>
          <template slot="generateQcReport" slot-scope="{ row }">
            <el-tag size="small" type="warning" v-if="row.generateQcReport == 0 || row.generateQcReport == null"
              effect="dark">未生成</el-tag>
            <el-tag size="small" type="success" v-else-if="row.generateQcReport == 1" effect="dark">已生成</el-tag>
            <span v-else>-</span>
          </template>
          <template slot="qualified" slot-scope="{ row }">
            <el-tag size="small" type="" v-if="row.qualified == 0 || row.qualified == null" effect="dark">未检</el-tag>
            <el-tag size="small" type="danger" v-else-if="row.qualified == 1" effect="dark">不合格</el-tag>
            <el-tag size="small" type="success" v-else effect="dark">合格</el-tag>
          </template>
          <!-- 报检日期 -->
          <template slot="declarantTime" slot-scope="{ row }">
            <span>{{
              row.declarantTime ? row.declarantTime.substring(0, 10) : "-"
            }}</span>
          </template>
          <!-- 派工日期 -->
          <template slot="dispatchTime" slot-scope="{ row }">
            <span>{{
              row.dispatchTime ? row.dispatchTime.substring(0, 10) : "-"
            }}</span>
          </template>
          <template slot="action" slot-scope="scope">
            <el-button type="danger" v-if="scope.row.taskStatus == 3" size="mini"
              @click.stop="withdraw(scope, 3)">查看</el-button>
            <el-button type="danger" v-if="scope.row.taskStatus != 3" :disabled="scope.row.taskStatus != '2'" size="mini"
              @click.stop="withdraw(scope, 1)">报工</el-button>
            <el-button type="danger" size="mini" @click.stop="withdraw(scope, 2)">评片</el-button>
          </template>
        </VTable>
      </div>
    </div>
    <!-- 探伤报工 -->
    <modals ref="modalrenwu" :button_show="button_show" :modal_title="resulttitle" :disabled="disabled" save_title="确 定"
      @cancellation="cancellation_renwu" top="4vh" modal_width="90%" @save="saveclick_renwu(1)">
      <el-form size="small" label-width="80px">
        <div :style="{ width: '100%', margin: '0 auto', height: tableHeight, overflow: 'auto' }">
          <div class="flex" style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;">
            <div class="bujian_header flex Datatemplate"
              style="border-top: none;border-bottom: none;margin-bottom: 0;flex-wrap: wrap;padding: 0;">
              <div>工号：{{ handleRowClickdata.jobNumber || '-' }}</div>
              <div>项目名称：{{ handleRowClickdata.projectName || '-' }}</div>
              <div>部件图号：{{ handleRowClickdata.partDrawingNumber || '-' }}</div>
              <div>部件名称：{{ handleRowClickdata.partDrawingName || '-' }}</div>
              <div>母材零件图号：{{ handleRowClickdata.pDrawingNumber || '-' }}</div>
              <div>零件名称：{{ handleRowClickdata.pDrawingName || '-' }}</div>
              <div>子材零件图号：{{ handleRowClickdata.sDrawinglNumber || '-' }}</div>
              <div>零件名称：{{ handleRowClickdata.sDrawingName || '-' }}</div>
              <div>批次/流程号：{{ handleRowClickdata.assemblyBatchNo || '-' }}</div>
              <div>探伤节点：{{ handleRowClickdata.flawNode || '-' }}</div>
              <div>探伤方式：{{ handleRowClickdata.flawType || '-' }}</div>
              <div>工序名称：{{ handleRowClickdata.flawProcessName || '-' }}</div>
              <div>检验标准：{{ handleRowClickdata.qcStandardName || '-' }}</div>
              <div>表单名称：{{ handleRowClickdata.qcFormTemplateName || '-' }}</div>
              <div>焊缝条数：{{ handleRowClickdata.weldTotalNum || '-' }}</div>
            </div>
          </div>
          <!-- 焊缝明细 -->
          <div>
            <div class="flex"
              style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
              <div class="bujian_headers" style="border-top: none;border-bottom: none;margin-bottom: 0;">
                <div style="font-size: 16px;font-weight: 600;padding-right: 20px;">焊缝明细</div>
              </div>
            </div>
            <div v-loading="loading" element-loading-text="加载中...">
              <el-table :data="WeldDetails_data" :header-cell-style="tableHeaderColor" ref="Datatemplate_dataref"
                @row-click="Datatemplate_dataClick" @selection-change="(e) => Datatemplate_dataChange(e)" border
                :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column width="50" label="选择" align="center">
                  <template slot-scope="{ row }">
                    <el-checkbox v-model="row.isChecked" @change="Datatemplate_dataClick(row)" />
                  </template>
                </el-table-column>
                <el-table-column align="center" type="index" label="序号" width="50">
                </el-table-column>
                <el-table-column align="center" prop="weldCode" label="焊缝编号">
                </el-table-column>
                <el-table-column align="center" prop="weldLength" label="焊缝长度">
                  <template slot-scope="{row}">
                    <span>{{ row.weldLength || '0' }}</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="sliceBitStatus" label="状态">
                  <template slot-scope="{row}">
                    <span v-if="row.sliceBitStatus == 0">未生成</span>
                    <span v-if="row.sliceBitStatus == 1">已生成</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="technicalFile" width="150" label="操作">
                  <template slot-scope="scope">
                    <el-button type="danger" size="mini" :disabled="scope.row.sliceBitStatus == 1 || resulttitle == '探伤报工查看'"
                      @click.stop="WeldDetails_click(scope, 1)">生成</el-button>
                    <el-button type="danger" size="mini" :disabled="scope.row.sliceBitStatus == 0 || resulttitle == '探伤报工查看'"
                      @click.stop="WeldDetails_click(scope, 2)">更新</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
          <!-- 片位明细 -->
          <div>
            <div class="flex"
              style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
              <div class="bujian_headers" style="border-top: none;border-bottom: none;margin-bottom: 0;">
                <div style="font-size: 16px;font-weight: 600;padding-right: 20px;">片位明细</div>
              </div>
              <div class="flex">
                <el-button type="danger" size="mini" v-if="resulttitle != '探伤报工查看'" :disabled="PieceDetailsids.length == 0"
                  @click.stop="PieceDetail_click(1)">录入质检结果</el-button>
                <el-button type="danger" size="mini" :disabled="PieceDetailsids.length == 0"
                  @click.stop="PieceDetail_click(2)">查看结果</el-button>
              </div>
            </div>
            <div>
              <div v-loading="loadingpianwei" element-loading-text="加载中...">
                <el-table :data="PieceDetails_data" height="500" overflow="auto" ref="PieceDetailss" @row-click="PieceDetailsClick"
                  :header-cell-style="tableHeaderColor" @selection-change="(e) => PieceDetailsChange(e)"
                  highlight-current-row tooltip-effect="dark" border
                  :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                  <el-table-column align="center" type="selection" width="50">
                  </el-table-column>
                  <el-table-column align="center" type="index" label="序号" width="50">
                  </el-table-column>
                  <el-table-column align="center" prop="sliceBitCode" label="片位号">
                  </el-table-column>
                  <el-table-column align="center" prop="sliceBitLength" label="片位长度">
                  </el-table-column>
                  <el-table-column align="center" prop="typeIn" label="是否录入">
                    <template slot-scope="{row}">
                      <span v-if="row.typeIn == 0">未录入</span>
                      <span v-if="row.typeIn == 1">已录入</span>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="typeInWorker" label="录入人">
                  </el-table-column>
                  <el-table-column align="center" prop="typeInTime" label="录入时间">
                  </el-table-column>
                </el-table>
              </div>
            </div>
          </div>
        </div>
      </el-form>
    </modals>
    <!-- 焊缝明细  生成/更新 -->
    <modals ref="modalhanfengmx" :modal_title="modalhanfengmxtitle" :disabled="disabled" save_title="确 定"
      @cancellation="modalhanfengmxclose" top="4vh" modal_width="90%" @save="saveclickmodalhanfengmx">
      <el-form size="small" label-width="80px">
        <div :style="{width: '100%',margin: 'auto',height:tableHeight2,overflow: 'auto'}" v-loading="loadingpianwei"
          element-loading-text="加载中...">
          <div class="flex" style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;">
            <div class="bujian_header flex Datatemplate"
              style="border-top: none;border-bottom: none;margin-bottom: 0;flex-wrap: wrap;padding: 0;">
              <div>切片长度：<span style="color:red">*</span> <el-input style="width:140px" type="number"
                  v-model="weldLength" clearable placeholder="切片长度" size="mini"></el-input></div>
              <div>切片数量：<span style="color:red">*</span><el-input style="width:140px" type="number"
                  v-model="weldSliceBitCount" clearable placeholder="切片数量" size="mini"></el-input></div>
              <div>焊缝类型：<span style="color:red">*</span>
                <el-select style="width:140px" v-model="weldSeamType" size="mini" placeholder="焊缝类型">
                  <el-option label="纵缝" value="1"></el-option>
                  <el-option label="环缝" value="2"></el-option>
                </el-select>
              </div>
              <div> <el-button size="small" @click="GeneratePreview_click">生成预览</el-button></div>
            </div>
          </div>
          <!-- 片位明细 -->
          <div>
            <div class="flex"
              style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
              <div class="bujian_headers" style="border-top: none;border-bottom: none;margin-bottom: 0;">
                <div style="font-size: 16px;font-weight: 600;padding-right: 20px;">片位明细</div>
              </div>
            </div>
            <div>
              <div>
                <el-table :data="GeneratePreview_data" :header-cell-style="tableHeaderColor" border
                  :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                  <el-table-column align="center" type="index" label="序号" fixed="left" width="50">
                  </el-table-column>
                  <el-table-column align="center" prop="sliceBitCode" label="片位号">
                  </el-table-column>
                  <el-table-column align="center" prop="sliceBitLength" label="片位长度">
                  </el-table-column>
                </el-table>
              </div>
            </div>
          </div>
        </div>
      </el-form>
    </modals>
    <!-- 评片 -->
    <modals ref="modalpingpian" modal_title="评片" :disabled="disabled" save_title="确 定"
      @cancellation="saveclick_pingpian" top="4vh" modal_width="80%" @save="saveclick_renwu(2)">
      <el-form size="small" label-width="80px">
        <div  :style="{width: '100%',margin: 'auto',height:tableHeight,overflow: 'auto'}">
          <div class="flex" style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;">
            <div class="bujian_header flex Datatemplate"
              style="border-top: none;border-bottom: none;margin-bottom: 0;flex-wrap: wrap;padding: 0;">
              <div>工号：{{ handleRowClickdata.jobNumber || '-' }}</div>
              <div>项目名称：{{ handleRowClickdata.projectName || '-' }}</div>
              <div>部件图号：{{ handleRowClickdata.partDrawingNumber || '-' }}</div>
              <div>部件名称：{{ handleRowClickdata.partDrawingName || '-' }}</div>
              <div>母材零件图号：{{ handleRowClickdata.pDrawingNumber || '-' }}</div>
              <div>零件名称：{{ handleRowClickdata.pDrawingName || '-' }}</div>
              <div>子材零件图号：{{ handleRowClickdata.sDrawinglNumber || '-' }}</div>
              <div>零件名称：{{ handleRowClickdata.sDrawingName || '-' }}</div>
              <div>批次/流程号：{{ handleRowClickdata.assemblyBatchNo || '-' }}</div>
              <div>探伤节点：{{ handleRowClickdata.flawNode || '-' }}</div>
              <div>探伤方式：{{ handleRowClickdata.flawType || '-' }}</div>
              <div>工序名称：{{ handleRowClickdata.flawProcessName || '-' }}</div>
              <div>检验标准：{{ handleRowClickdata.qcStandardName || '-' }}</div>
              <div>表单名称：{{ handleRowClickdata.qcFormTemplateName || '-' }}</div>
              <div>焊缝条数：{{ handleRowClickdata.weldTotalNum || '-' }}</div>
            </div>
          </div>
          <!-- 焊缝明细 -->
          <div>
            <div class="flex"
              style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
              <div class="bujian_headers" style="border-top: none;border-bottom: none;margin-bottom: 0;">
                <div style="font-size: 16px;font-weight: 600;padding-right: 20px;">焊缝明细</div>
              </div>
            </div>
            <div v-loading="loading" element-loading-text="加载中...">
              <el-table :data="WeldDetails_data" :header-cell-style="tableHeaderColor" ref="Datatemplate_dataref"
                @row-click="Datatemplate_dataClick" border :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column width="50" label="选择" align="center">
                  <template slot-scope="{ row }">
                    <el-checkbox v-model="row.isChecked" @change="Datatemplate_dataClick(row)" />
                  </template>
                </el-table-column>
                <el-table-column align="center" type="index" label="序号" width="50">
                </el-table-column>
                <el-table-column align="center" prop="weldCode" label="焊缝编号">
                </el-table-column>
                <el-table-column align="center" prop="weldLength" label="焊缝长度">
                  <template slot-scope="{row}">
                    <span>{{ row.weldLength || '0' }}</span>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
          <!-- 片位明细 -->
          <div>
            <div class="flex"
              style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
              <div class="bujian_headers" style="border-top: none;border-bottom: none;margin-bottom: 0;">
                <div style="font-size: 16px;font-weight: 600;padding-right: 20px;">片位明细</div>
              </div>
            </div>
            <div>
              <div v-loading="loading" element-loading-text="加载中...">
                <el-table :data="PieceDetails_data" ref="PieceDetails" :header-cell-style="tableHeaderColor" border
                  :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                  <el-table-column align="center" type="index" label="序号" width="50">
                  </el-table-column>
                  <el-table-column align="center" prop="sliceBitCode" label="片位号">
                  </el-table-column>
                  <el-table-column align="center" prop="sliceBitLength" label="片位长度">
                  </el-table-column>
                  <el-table-column align="center" prop="typeIn" label="是否录入">
                    <template slot-scope="{row}">
                      <span v-if="row.typeIn == 0">未录入</span>
                      <span v-if="row.typeIn == 1">已录入</span>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="typeInWorker" label="录入人">
                    <template slot-scope="{row}">
                      <span>{{ row.typeInWorker || '-' }}</span>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="typeInTime" label="录入时间">
                    <template slot-scope="{row}">
                      <span>{{ row.typeInTime || '-' }}</span>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="checkInWorker" label="评片人">
                    <template slot-scope="{row}">
                      <span>{{ row.checkInWorker || '-' }}</span>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="checkInTime" label="评片时间">
                    <template slot-scope="{row}">
                      <span>{{ row.checkInTime || '-' }}</span>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="checkInResult" label="评片结果">
                    <template slot-scope="{row}">
                      <el-select style="width: 100px" v-model="row.checkInResult" size="mini" placeholder="状态">
                        <el-option label="合格" value="0"></el-option>
                        <el-option label="不合格" value="1"></el-option>
                      </el-select>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="precisionNum" width="100" label="操作">
                    <template slot-scope="{row}">
                      <el-button size="small" @click="FormView_click(row)">查看</el-button>
                    </template>
                  </el-table-column>
                </el-table>
              </div>
            </div>
          </div>
        </div>
      </el-form>
    </modals>
    <!-- 表单填写弹窗 -->
    <modals ref="modal" :modal_title="modal_title" :disabled="disabled" save_title="确 定" @cancellation="cancellation"
      top="4vh" modal_width="85%" @save="saveclick">
      <el-form size="small" label-width="80px">
        <div  :style="{width: '100%',margin: 'auto',height:tableHeight2,overflow: 'auto'}">
          <div class="flex" style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;">
            <div class="bujian_header flex Datatemplate"
              style="border-top: none;border-bottom: none;margin-bottom: 0;flex-wrap: wrap;padding: 0;">
              <div>工号：{{ handleRowClickdata.jobNumber || '-' }}</div>
              <div>项目名称：{{ handleRowClickdata.projectName || '-' }}</div>
              <div>部件图号：{{ handleRowClickdata.partDrawingNumber || '-' }}</div>
              <div>部件名称：{{ handleRowClickdata.partDrawingName || '-' }}</div>
              <div>母材零件图号：{{ handleRowClickdata.pDrawingNumber || '-' }}</div>
              <div>零件名称：{{ handleRowClickdata.pDrawingName || '-' }}</div>
              <div>子材零件图号：{{ handleRowClickdata.sDrawinglNumber || '-' }}</div>
              <div>零件名称：{{ handleRowClickdata.sDrawingName || '-' }}</div>
              <div>批次/流程号：{{ handleRowClickdata.assemblyBatchNo || '-' }}</div>
              <div>探伤节点：{{ handleRowClickdata.flawNode || '-' }}</div>
              <div>探伤方式：{{ handleRowClickdata.flawType || '-' }}</div>
              <div>工序名称：{{ handleRowClickdata.flawProcessName || '-' }}</div>
              <div>检验标准：{{ handleRowClickdata.qcStandardName || '-' }}</div>
              <div>表单名称：{{ handleRowClickdata.qcFormTemplateName || '-' }}</div>
              <div>焊缝条数：{{ handleRowClickdata.weldTotalNum || '-' }}</div>
              <div class="flex" style="width:50%">片位号：<div v-for="(item, index) in PieceDetailsids" :key="index">{{
                item.sliceBitCode }}<span v-if="PieceDetailsids.length - 1 != index">、</span></div>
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
              <el-select style="width: 600px" multiple v-model="personnelselection" filterable clearable size="mini"
                placeholder="人员选择">
                <el-option v-for="item in personnelList" :key="item.id" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
          </div>
          <!-- 数据模版 -->
          <div class="flex"
            style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
            <div class="bujian_headers" style="border-top: none;border-bottom: none;margin-bottom: 0;">
              <!-- <div style="font-size: 16px;font-weight: 600;padding-right: 20px;">表单录入</div> -->
              <div style="padding-right: 0;">表单模版：<span style="color: red;">*</span></div>
              <el-select style="width: 500px" @change="formtemplatesList_click" filterable
                v-model="formtemplatesListdata" size="mini" placeholder="表单模版">
                <el-option v-for="item in formtemplatesList" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
          </div>
          <div>
            <div v-loading="loading" element-loading-text="加载中...">
              <el-table :data="Datatemplate_data" highlight-current-row border :header-cell-style="tableHeaderColor"
                :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column align="center" type="index" label="序号" width="50">
                </el-table-column>
                <el-table-column align="center" prop="groupName" label="项次分组">
                </el-table-column>
                <el-table-column align="center" prop="name" label="项次名称">
                </el-table-column>
                <el-table-column align="center" prop="qcType" label="项次分类">
                  <template slot-scope="{row}">
                    <span v-if="row.qcType == 1">定性</span>
                    <span v-if="row.qcType == 2">定量</span>
                    <span v-if="row.qcType == 3">自定义</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="Inspectionstandards" label="控件类型">
                  <template slot-scope="{row}">
                    <!-- (1:字符串输入框,2:数字输入框,3:单选框,4:多选框,5:文件上传) -->
                    <span v-if="row.moduleType == 1">字符串输入框</span>
                    <span v-if="row.moduleType == 2">数字输入框</span>
                    <span v-if="row.moduleType == 3">单选框</span>
                    <span v-if="row.moduleType == 4">多选框</span>
                    <span v-if="row.moduleType == 5">文件上传</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="itemValue2" label="控件值">
                </el-table-column>
                <el-table-column align="center" prop="technicalFile" label="技术要求">
                  <template slot-scope="{row}">
                    <span>{{ row.technicalFile || '-' }}</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="precisionNum" label="精度(小数位数)">
                  <template slot-scope="{row}">
                    <div v-if="row.moduleType == 2">
                      <el-input style="width:80px;margin-right:10px" maxlength="1" :disabled="true" size="mini"
                        type="text" v-model="row.precisionNum" placeholder="请输入"></el-input>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="notes" width="270" label="检验结果">
                  <template slot-scope="scope">
                    <!-- 文本输入框 -->
                    <div v-if="scope.row.qcType == 3 && scope.row.moduleType == 1">
                      <el-input style="width:80px;margin-right:10px" size="mini" type="text"
                        v-for="(item, index) in scope.row.resultSetsNum" :key="index" v-model="item.value"
                        placeholder="请输入"></el-input>
                    </div>
                    <div v-if="scope.row.qcType == 2 && scope.row.moduleType == 1">
                      <el-input style="width:80px;margin-right:10px" size="mini" type="text"
                        v-for="(item, index) in scope.row.resultSetsNum" :key="index" v-model="item.value"
                        placeholder="请输入"></el-input>
                    </div>

                    <!-- 数字输入框 没有小数点 -->
                    <div v-if="scope.row.qcType == 3 && scope.row.moduleType == 2">
                      <el-input style="width:80px;margin-right:10px" v-for="(item, index) in scope.row.resultSetsNum"
                        :key="index" oninput="value=value.replace(/[^0-9]/g,'')" v-model="item.value"
                        placeholder="请输入"></el-input>
                    </div>
                    <!-- 数字输入框 有数点 -->
                    <div v-if="scope.row.qcType == 2 && scope.row.moduleType == 2">
                      <el-input style="width:80px;margin-right:10px" v-for="(item, index) in scope.row.resultSetsNum"
                        :key="index" type="number" v-model="item.value" placeholder="请输入"></el-input>
                    </div>
                    <!-- 单选按钮 -->
                    <div v-if="scope.row.moduleType == 3 && scope.row.itemValue.length > 0">
                      <el-radio v-model="scope.row.defaultValue" size="mini" :label="item"
                        v-for="(item, index) in scope.row.itemValue" :key="index"></el-radio>
                    </div>
                    <!-- 多选按钮 -->
                    <div v-if="scope.row.moduleType == 4 && scope.row.itemValue.length > 0">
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
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
        </div>
      </el-form>
    </modals>
    <!-- 数据模版结果查看 -->
    <modals ref="modalresult" :button_show="button_show" modal_title="结果查看" @cancellation="cancellation" top="4vh"
      modal_width="85%">
      <el-form size="small" label-width="80px">
        <div style="width: 100%;margin: auto;height:73vh;overflow: auto;">
          <div class="flex" style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;">
            <div class="bujian_header flex Datatemplate"
              style="border-top: none;border-bottom: none;margin-bottom: 0;flex-wrap: wrap;padding: 0;">
              <div>工号：{{ handleRowClickdata.jobNumber || '-' }}</div>
              <div>项目名称：{{ handleRowClickdata.projectName || '-' }}</div>
              <div>部件图号：{{ handleRowClickdata.partDrawingNumber || '-' }}</div>
              <div>部件名称：{{ handleRowClickdata.partDrawingName || '-' }}</div>
              <div>母材零件图号：{{ handleRowClickdata.pDrawingNumber || '-' }}</div>
              <div>零件名称：{{ handleRowClickdata.pDrawingName || '-' }}</div>
              <div>子材零件图号：{{ handleRowClickdata.sDrawinglNumber || '-' }}</div>
              <div>零件名称：{{ handleRowClickdata.sDrawingName || '-' }}</div>
              <div>批次/流程号：{{ handleRowClickdata.assemblyBatchNo || '-' }}</div>
              <div>探伤节点：{{ handleRowClickdata.flawNode || '-' }}</div>
              <div>探伤方式：{{ handleRowClickdata.flawType || '-' }}</div>
              <div>工序名称：{{ handleRowClickdata.flawProcessName || '-' }}</div>
              <div>检验标准：{{ handleRowClickdata.qcStandardName || '-' }}</div>
              <div>表单名称：{{ handleRowClickdata.qcFormTemplateName || '-' }}</div>
              <div>焊缝条数：{{ handleRowClickdata.weldTotalNum || '-' }}</div>
              <div class="flex">片位号：<div v-for="(item, index) in PieceDetailsids" :key="index">{{ item.sliceBitCode
                  }}<span v-if="PieceDetailsids.length - 1 != index">、</span></div>
              </div>
            </div>
          </div>

          <div>
            <div v-loading="loading" element-loading-text="加载中...">
              <el-table :data="Datatemplate_data" highlight-current-row border :header-cell-style="tableHeaderColor"
                :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column align="center" type="index" label="序号" width="50">
                </el-table-column>
                <el-table-column align="center" prop="groupName" label="项次分组">
                </el-table-column>
                <el-table-column align="center" prop="name" label="项次名称">
                </el-table-column>
                <el-table-column align="center" prop="qcType" label="项次分类">
                  <template slot-scope="{row}">
                    <span v-if="row.qcType == 1">定性</span>
                    <span v-if="row.qcType == 2">定量</span>
                    <span v-if="row.qcType == 3">自定义</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="Inspectionstandards" label="控件类型">
                  <template slot-scope="{row}">
                    <!-- (1:字符串输入框,2:数字输入框,3:单选框,4:多选框,5:文件上传) -->
                    <span v-if="row.moduleType == 1">字符串输入框</span>
                    <span v-if="row.moduleType == 2">数字输入框</span>
                    <span v-if="row.moduleType == 3">单选框</span>
                    <span v-if="row.moduleType == 4">多选框</span>
                    <span v-if="row.moduleType == 5">文件上传</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="itemValue2" label="控件值">
                </el-table-column>
                <el-table-column align="center" prop="technicalFile" label="技术要求">
                  <template slot-scope="{row}">
                    <span>{{ row.technicalFile || '-' }}</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="precisionNum" label="精度(小数位数)">
                  <template slot-scope="{row}">
                    <div v-if="row.moduleType == 2">
                      <span>{{ row.precisionNum }}</span>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="notes" width="270" label="检验结果">
                  <template slot-scope="scope">
                    <!-- 文本输入框 -->
                    <div v-if="scope.row.qcType == 3 && scope.row.moduleType == 1">
                      <span v-for="(item, index) in scope.row.resultSetsNum" :key="index">
                        {{ item.value || '" "' }} <span v-if="scope.row.resultSetsNum.length - 1 != index">、</span>
                      </span>
                      <!-- <el-input style="width:80px;margin-right:10px" :disabled="Datatemplate_data.length>0" size="mini" type="text"  v-for="(item,index) in scope.row.resultSetsNum" :key="index" v-model="item.value" placeholder=""></el-input> -->
                    </div>
                    <div v-if="scope.row.qcType == 2 && scope.row.moduleType == 1">
                      <span v-for="(item, index) in scope.row.resultSetsNum" :key="index">
                        {{ item.value || '" "' }} <span v-if="scope.row.resultSetsNum.length - 1 != index">、</span>
                      </span>
                      <!-- <el-input style="width:80px;margin-right:10px" :disabled="Datatemplate_data.length>0" size="mini" type="text"  v-for="(item,index) in scope.row.resultSetsNum" :key="index" v-model="item.value" placeholder=""></el-input> -->
                    </div>

                    <!-- 数字输入框 没有小数点 -->
                    <div v-if="scope.row.qcType == 3 && scope.row.moduleType == 2">
                      <span v-for="(item, index) in scope.row.resultSetsNum" :key="index">
                        {{ item.value || '" "' }} <span v-if="scope.row.resultSetsNum.length - 1 != index">、</span>
                      </span>
                      <!-- <el-input style="width:80px;margin-right:10px" :disabled="Datatemplate_data.length>0" v-for="(item,index) in scope.row.resultSetsNum" :key="index" oninput="value=value.replace(/[^0-9]/g,'')"  v-model="item.value"  placeholder=""></el-input> -->
                    </div>
                    <!-- 数字输入框 有数点 -->
                    <div v-if="scope.row.qcType == 2 && scope.row.moduleType == 2">
                      <span v-for="(item, index) in scope.row.resultSetsNum" :key="index">
                        {{ item.value || '" "' }} <span v-if="scope.row.resultSetsNum.length - 1 != index">、</span>
                      </span>
                      <!-- <el-input style="width:80px;margin-right:10px" :disabled="Datatemplate_data.length>0" v-for="(item,index) in scope.row.resultSetsNum" :key="index" type="number" v-model="item.value"  placeholder=""></el-input> -->
                    </div>
                    <!-- 单选按钮 -->
                    <div v-if="scope.row.moduleType == 3 && scope.row.itemValue.length > 0">
                      <el-radio v-model="scope.row.defaultValue" size="mini" :label="item"
                        v-for="(item, index) in scope.row.itemValue" :key="index"></el-radio>
                    </div>
                    <!-- 多选按钮 -->
                    <div v-if="scope.row.moduleType == 4 && scope.row.itemValue.length > 0">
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
                          <el-button size="small" @click="img_change(itemimg, index, 2)"
                            disabled>删除</el-button>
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
      top="10vh" modal_width="40%" @save="saveclick(1)">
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
  </div>
</template>

<script>
import axios from 'axios';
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
      imgUrl: '',    //图片预览的路径
      srcList: [],  //图片预览的数据数组
      upload_index: '',  //上传图片点击的当前行
      image_Preview: false,  //预览图片弹窗
      fileListyuancail: [],
      tableHeight:'', //列表高度
      tableHeight2:'',
      resulttitle: '',
      button_show: false,   //是否开启弹窗底部按钮
      GeneratePreview_data: [],   //焊缝生成/更细弹窗列表数据
      GeneratePreview_type: '',
      weldLength: '',    //切片长度
      weldSliceBitCount: '',    //切片数量
      weldSeamType: '1',   //焊缝类型  1：纵缝; 2：环缝
      modalhanfengmxtitle: '',  //焊缝明细  生成/更新 弹窗标题
      loadingpianwei: false,  //片位loading
      WeldDetails_data: [], //焊缝明细数据
      handleWeldDetailsdata: {},  //焊缝明细选中的数据
      PieceDetails_data: [],  //片位明细数据
      personnelselection: [],   //已选人员数据

      formtemplatesListdata: '',  //选择数据模版后的数据
      tslxList: [],  //探伤方式下拉数据
      declarantTime: [],  //报检筛选日期
      personnelList: [],  //人员数据选择数据
      Dispatchingpersonnel: '',   //派工选择的人员
      FlawdetectionnodeList: [],   //探伤节点下拉数据
      InspectionmethodList: [],    //探伤方式下拉数据
      WeldTypeList: [],    //焊缝类型下拉数据
      WeldNoList: [],    //焊缝编号下拉数据
      modal_title: '',    //弹窗标题
      PieceDetailsids: [],  //片位明细已选中的数据
      formtemplatesList: [],   //表单模版下拉数据
      Datatemplate_data: [],
      datevalue: '',   //选择日期的值
      handleRowClickdata: {},   //主列表行点击数据
      uodateid: '',   //修改的时候查询的ID
      Inspectionstandardsids: [],
      selection: [],   //检验标准列表默认选中的数据
      qcFormTemplateId: '',  //主表模版ID
      defaultexpandedkeys: [],    //设置已有项次回显数组
      defaultcheckedkeys: [],
      Inspectionstandards: [],   //检验标准下拉数据
      // 新增修改质检模版弹窗 参数
      templatedata: {
        TemplateType: '',  //模版类型
        weldingQcTaskType: '',  //探伤类型
        PartType: '',   //部件类型
        qcTemplateName: '',   //模版名称
      },
      // 筛选状态下拉数据
      statusdata: [{
        value: '0',
        label: "待报检",
      }, {
        value: '1',
        label: "已报检",
      }, {
        value: '2',
        label: "已派工",
      }, {
        value: '3',
        label: "录入已完工",
      }, {
        value: '4',
        label: "评片已完工",
      }],   //状态选择下拉数据
      // 主列表筛选条件
      queryVo: {
        qcTaskType: '',   //必传参数
        zzpId: 'null',
        assemblyBatchNo: '', //批次/流程号
        jobNumber: '',   //工号
        projectName: '',   //项目名称
        partDrawingNumber: '',   //部件图号
        generateQcReport: '',  //是否生成报告
        partDrawingName: '',   //部件名称
        flawNode: '',  //探伤节点
        flawType: '',   //探伤方式
        weldTypeName: '',   //焊缝类型
        weldCode: '',  //焊缝编号
        taskStatus: '',   //状态 0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完
        // pagination:{}
      },
      tableData: [],   //主列表数据
      selectData: [],   //主列表选中的数据
      columns: [
        {
          label: "状态",
          align: "center",
          width: '90',
          slot: "taskStatus",
        },
        {
          label: "生成报告",
          align: "center",
          width: '100',
          slot: "generateQcReport",
        },
        {
          label: "检验结果",
          width: "80",
          slot: "qualified",
          align: "center",
        },
        {
          label: "工号",
          width: '100',
          sortable: true,
          prop: "jobNumber",
          align: "center",
        },
        {
          label: "部件图号",
          width: '110',
          prop: "partDrawingNumber",
          align: "center",
        },
        {
          label: "批次/流程号",
          width: '110',
          prop: "assemblyBatchNo",
          align: "center",
        },

        {
          label: "母材材质",
          width: '140',
          prop: "baseMetal",
          align: "center",
        },
        {
          label: "母材外径",
          width: "90",
          prop: "baseMetalDiameter",
          align: "center",
        },
        {
          label: "母材壁厚",
          width: "90",
          prop: "baseMetalThickness",
          align: "center",
        },
        {
          label: "子材材质",
          width: "150",
          prop: "sonMetal",
          align: "center",
        },
        {
          label: "子材外径",
          width: "90",
          prop: "sonMetalDiameter",
          align: "center",
        },
        {
          label: "子材壁厚",
          width: "90",
          prop: "sonMetalThickness",
          align: "center",
        },
        {
          label: "母材零件图号",
          width: "110",
          prop: "pDrawingNumber",
          align: "center",
        },
        {
          label: "子材零件图号",
          width: "110",
          prop: "sDrawinglNumber",
          align: "center",
        },
        {
          label: "焊缝类型",
          width: '110',
          prop: "weldTypeName",
          align: "center",
        },
        {
          label: "焊接方法",
          width: '80',
          prop: "weldingMethod",
          align: "center",
        },
        {
          label: "焊缝编号",
          width: '110',
          sortable: true,
          prop: "weldCode",
          align: "center",
        },
        {
          label: "探伤节点",
          width: '80',
          prop: "flawNode",
          align: "center",
        },
        {
          label: "探伤方式",
          width: '80',
          prop: "flawType",
          align: "center",
        },
        {
          label: "工序名称",
          width: '100',
          prop: "flawProcessName",
          align: "center",
        },
        {
          label: "检验标准",
          width: '125',
          prop: "qcStandardName",
          align: "center",
        },
        {
          label: "报检时间",
          width: '110',
          sortable: true,
          prop: "declarantTime",
          align: "center",
        },
        {
          label: "报检人",
          width: '100',
          sortable: true,
          prop: "declaranter",
          align: "center",
        },
        {
          label: "派工日期",
          sortable: true,
          width: '110',
          prop: "dispatchTime",
          align: "center",
        },
        {
          label: "派工人",
          width: '100',
          sortable: true,
          prop: "dispatchWorker",
          align: "center",
        },

        {
          label: "执行人员",
          width: '110',
          sortable: true,
          prop: "currentWorker",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: "150px",
          fixed: "right",
          align: "center",
        },
      ],
      disabled: false,   //按钮禁用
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
			this.tableHeight = window.innerHeight - 190+'px'
      this.tableHeight2 = window.innerHeight - 235+'px'
		})()
	}
  },
  created() {
    this.tableHeight = window.innerHeight - 190+'px'
    this.tableHeight2 = window.innerHeight - 235+'px'
    this.loadData();   //获取主页面数据
    this.get_tslxListdata();   //获取探伤方式数据
    this.get_users();
    this.get_currentuser()
  },
  methods: {
  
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
       let loadingInstance = this.$Loading.service();
      try {
        const formData = new FormData();
        formData.append('files', file.file);
        const res = await axios.post('/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload', formData, {
          headers: { 'Content-Type': 'multipart/form-data' }
        });
        this.$nextTick(() => { loadingInstance.close(); });
        this.fileListyuancail = []; // 清空数据
        this.$refs.rawmateriauploadref.clearFiles();
        if (res.status === 200) {
          this.Datatemplate_data[this.upload_index].defaultValue.push(res.data);
          this.$message({ message: '文件上传成功！', type: 'success' });
        } else {
          this.$message({ message: '文件上传失败，请重试！', type: 'error' });
        }
      } catch (err) {
        this.$message({ message: '文件上传失败！', type: 'error' });
        this.$nextTick(() => { loadingInstance.close(); });
        this.fileListyuancail = []; // 清空数据
        this.$refs.rawmateriauploadref.clearFiles();
      }
    },

    //上传图片按钮
    UploadImage(file) {
      const fileObj = file.file;
      if (!fileObj) {
        this.$message.error("文件不存在！");
        this.fileListyuancail = [];
        return;
      }

      // 获取文件扩展名并小写
      const nameArr = fileObj.name.split('.');
      const ext = nameArr[nameArr.length - 1].toLowerCase();
      const allowTypes = ["jpg", "png", "jpeg"];
      if (!allowTypes.includes(ext)) {
        this.$message.error("格式错误！请重新选择png、jpg、jpeg格式的图片");
        this.fileListyuancail = [];
        return;
      }

      // 校验大小（如需要，可自行设置限制，以下为5MB限制）
      const maxSize = 5 * 1024 * 1024;
      if (fileObj.size && fileObj.size > maxSize) {
        this.$message.error("上传图片不能大于5MB！");
        this.fileListyuancail = [];
        return;
      }

      this.uploadimg(file);
    },

    // 生成预览
    GeneratePreview_click() {
      if (!this.weldLength) {
        this.$message.error('请输入焊缝长度！'); return
      }
      if (!this.weldSliceBitCount) {
        this.$message.error('请输入切片数量！'); return
      }
      if (this.weldLength < this.weldSliceBitCount) {
        this.$message.error('焊缝长度必须大于切片数量！'); return
      }
      if (!this.weldSeamType) {
        this.$message.error('请选择焊缝类型'); return
      }
      this.loadingpianwei = true
      let url = this.GeneratePreview_type == 1 ? '/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/weld/doSlice' : '/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/weld/preSlice'
      this.$http.post(url, {
        weldQcTaskId: this.handleWeldDetailsdata.id,
        weldLength: this.weldLength,
        weldSliceBitCount: this.weldSliceBitCount,
        weldSeamType: this.weldSeamType
      }).then((res) => {
        this.loadingpianwei = false
        if (res.status == 200) {
          this.$message.success('操作成功');
          if (this.GeneratePreview_type == 1) {
            this.modalhanfengmxclose()
            this.get_normalqctaskpage()
          } else {
            this.GeneratePreview_data = res.data
          }
        }
      });
    },
    // 焊缝明细 生成/更新 弹窗确定事件
    saveclickmodalhanfengmx() {
      if (this.GeneratePreview_data.length == 0) {
        this.$message.error('请先点击生成预览再确定'); return
      }
      this.GeneratePreview_type = 1
      this.GeneratePreview_click()
    },
    // 焊缝明细 生成/更新 弹窗关闭事件
    modalhanfengmxclose() {
      this.GeneratePreview_data = []
      this.weldLength = ''
      this.weldSliceBitCount = ''
      this.weldSeamType = ''
      this.GeneratePreview_type = ''
      this.$refs.modalhanfengmx.handchange(false)
    },
    // 获取探伤类型下拉数据
    get_tslxListdata() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmtsmethodz_frm/extension/filter", this.$axiosdata()).then((res) => {
        if (res.status == 200) {
          let arr = []
          res.data.returnValue.result.forEach(item => {
            arr.push({
              value: item.id,
              label: item.momTsMethod
            })
          })
          this.tslxList = arr
        }
      });
    },
    // 根据数据模版单条数据ID查询数据模版详情
    async get_Data_template_detail(id) {
      try {
        this.loading = true;
        const res = await this.$http.get("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultById/" + id);
        this.loading = false;
        if (res.status === 200) {
          const qcItemVoList = res.data.qcItemVoList || [];

          qcItemVoList.forEach(item => {
            item.itemValue2 = item.itemValue;
            item.itemValue = item.itemValue ? item.itemValue.split(",") : [];
            item.defaultValue = item.defaultValue ? item.defaultValue.split(",") : [];
            
            if (
              (item.qcType === 3 && (item.moduleType === 1 || item.moduleType === 2)) ||
              (item.qcType === 2 && item.moduleType === 2) ||
              (item.qcType === 1 && item.moduleType === 2) ||
              (item.qcType === 2 && item.moduleType === 1)
            ) {
              // 以item.resultSetsNum为长度创建对象数组
              let setsNumCount = Array.isArray(item.resultSetsNum) ? item.resultSetsNum.length : (+item.resultSetsNum || 0);
              let resultSetsNum = [];
              for (let i = 0; i < setsNumCount; i++) {
                resultSetsNum.push({ value: "" });
              }
              item.resultSetsNum = resultSetsNum;
            }
          });

          qcItemVoList.forEach(item => {
            // 匹配长度赋值
            if (Array.isArray(item.defaultValue) && Array.isArray(item.resultSetsNum)) {
              item.defaultValue.forEach((val, idx) => {
                if (item.resultSetsNum[idx]) {
                  item.resultSetsNum[idx].value = val;
                }
              });
            }

            if (item.moduleType === 3) {
              if (item.itemValue.length > 0) {
                item.defaultValue = item.defaultValue[0] || "";
              } else {
                item.defaultValue = '合格';
                item.itemValue = ['合格', '不合格'];
              }
            }
          });

          this.Datatemplate_data = qcItemVoList;
        }
      } catch (error) {
        this.loading = false;
        this.$message.error('获取数据模版详情失败');
      }
    },
    
    // 下拉选择数据模版
    formtemplatesList_click(e) {
      this.Datatemplate_data = [];
      this.get_Data_template_detail2(e);
    },
    // 获取表单模版下拉选择数据
    get_formtemplates() {
      let param = {
        qcFormTemplateId: this.handleRowClickdata.qcFormTemplateId,
        qcStandardId: this.handleRowClickdata.qcStandardId,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcDataTemplate",
          JSON.stringify(param)
        )
        .then((res) => {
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
    remoteMethod(query) {
      this.get_users(query);
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 拼片表单查看按钮
    FormView_click(row) {
      this.PieceDetailsids = [row]
      this.Datatemplate_data = []
      this.modal_title = '评片表单查看'
      this.get_Data_template_detail(row.id)
      this.$refs.modalresult.handchange(true);
    },
    // 焊缝明细操作按钮  1生成  2更新
    WeldDetails_click(scope, type) {
      if (type == 1) {
        this.handleWeldDetailsdata = scope.row
        this.modalhanfengmxtitle = '焊缝明细-生成'
        this.$refs.modalhanfengmx.handchange(true)
      } else {
        this.$confirm('更新后,会删除所有评片结果、质检录入结果,是否确认更新?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.weldLength = scope.row.weldLength
          this.weldSliceBitCount = scope.row.weldSliceBitCount
          this.weldSeamType = scope.row.weldSeamType
          this.handleWeldDetailsdata = {...scope.row}
          this.modalhanfengmxtitle = '焊缝明细-更新'
          this.$refs.modalhanfengmx.handchange(true)

        }).catch(() => {

        });

      }
    },
    // 根据数据模版单条数据ID查询数据模版详情
    get_Data_template_detail(id) {
      let data = {
        datalist: [{ name: 'qcRelationId', value: this.PieceDetailsids[0].id }],
        IsUsePagination: false,
        pageNumber: 0,
        pageSize: 0,
      }

      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qctypeinresultpage_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        if (res.status == 200) {
          res.data.returnValue.result.forEach(item => {
            item.itemValue2 = item.qdtDefaultId.qdtDefaultId_itemId_itemValue,
              item.itemValue = item.qdtDefaultId.qdtDefaultId_itemId_itemValue ? item.qdtDefaultId.qdtDefaultId_itemId_itemValue.split(",") : [],
              item.defaultValue = item.qcResult ? item.qcResult.split(",") : []
            item.resultSetsNum = item.qdtDefaultId.qdtDefaultId_qcTemplateItemId_resultSetsNum
            item.groupName = item.qcGroupName
            item.name = item.qcItemName
            item.moduleType = item.qdtDefaultId.qdtDefaultId_itemId_moduleType
            item.qcType = item.qdtDefaultId.qdtDefaultId_itemId_qcType
            item.technicalFile = item.qdtDefaultId.qdtDefaultId_itemId_technicalFile
            item.precisionNum = item.qdtDefaultId.qdtDefaultId_precisionNum
            if (item.qcType == 3 && item.moduleType == 1 || item.qcType == 3 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 2 || item.qcType == 1 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 1) {
              let resultSetsNum = []
              for (let index = 0; index < item.resultSetsNum; index++) {
                resultSetsNum.push({ value: '' })
              }
              item.resultSetsNum = resultSetsNum
            }
          })
          res.data.returnValue.result.forEach(item => {
            if (Array.isArray(item.defaultValue) && Array.isArray(item.resultSetsNum)) {
              item.defaultValue.forEach((it, in1) => {
                item.resultSetsNum.forEach((it2, in2) => {
                  if (in1 == in2) {
                    it2.value = it
                  }
                })
              })
            }
            if (item.moduleType == 3 && item.itemValue.length > 0) {
              item.defaultValue = item.defaultValue[0]
            } else if (item.moduleType == 3 && item.itemValue.length == 0) {
              item.defaultValue = '合格';
              item.itemValue = ['合格', '不合格']
            }
          })
          this.Datatemplate_data = res.data.returnValue.result

        } else {
          this.Datatemplate_data = []
        }
      });
    },
    get_Data_template_detail2(id) {
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultById/" + id).then((res) => {
        if (res.status == 200) {
          res.data.qcItemVoList.forEach(item => {
            item.itemValue2 = item.itemValue,
              item.itemValue = item.itemValue ? item.itemValue.split(",") : [],
              item.defaultValue = item.defaultValue ? item.defaultValue.split(",") : []
            item.resultSetsNum = item.resultSetsNum
            item.moduleType = item.moduleType
            if (item.qcType == 3 && item.moduleType == 1 || item.qcType == 3 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 2 || item.qcType == 1 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 1) {
              let resultSetsNum = []
              for (let index = 0; index < item.resultSetsNum; index++) {
                resultSetsNum.push({ value: '' })
              }
              item.resultSetsNum = resultSetsNum
            }
          })
          res.data.qcItemVoList.forEach(item => {
            if (Array.isArray(item.defaultValue) && Array.isArray(item.resultSetsNum)) {
              item.defaultValue.forEach((it, in1) => {
                item.resultSetsNum.forEach((it2, in2) => {
                  if (in1 == in2) {
                    it2.value = it
                  }
                })
              })
            }
            if (item.moduleType == 3 && item.itemValue.length > 0) {
              item.defaultValue = item.defaultValue[0]
            } else if (item.moduleType == 3 && item.itemValue.length == 0) {
              item.defaultValue = '合格';
              item.itemValue = ['合格', '不合格']
            }
          })
          this.Datatemplate_data = res.data.qcItemVoList

        } else {
          this.Datatemplate_data = []
        }
      });
    },
    // 片位明细 1填写 2更新 按钮点击事件
    PieceDetail_click(type) {
      let sessionId = ''
      this.personnelList.forEach(item => {
        if (this.sessionId == item.userCode) {
          sessionId = item.userId
        }
      })
      this.personnelselection = sessionId ? [sessionId] : []
      this.Datatemplate_data = []
      if (type == 1) {
        this.modal_title = '表单填写'
        this.$refs.modal.handchange(true);
      } else {
        if (this.PieceDetailsids.length > 1) {
          this.$message.error('只能选择一条数据进行查看!'); return
        } else {
          this.get_Data_template_detail(this.PieceDetailsids[0].id)
          this.$refs.modalresult.handchange(true);
        }
      }

    },
    // 评片焊缝明细已选中的数据
    Datatemplate_dataChange(e) {
    },
    // 评片焊缝明细点击当前行选中
    Datatemplate_dataClick(row) {
      if (!row.isChecked) {
        this.WeldDetails_data.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
      }
      this.handleWeldDetailsdata = row
      this.PieceDetails_data = []
      this.get_weldslicebitpage()

    },
    // 获取片尾明细已选中的数据
    PieceDetailsChange(e) {
      this.PieceDetailsids = e
    },
    // 片位明细点击当前行选中
    PieceDetailsClick(row, column, event) {
      this.$refs.PieceDetailss.toggleRowSelection(row);
    },

    // 选择筛选日期
    dateclick_change(e) {
      if (e) {
        this.declarantTime = [util.datachange2(e[0]) + ' ' + '00:00:00', util.datachange2(e[1]) + ' ' + '59:59:59']
      } else {
        this.declarantTime = []
      }
      this.loadData()
    },

    // 探伤任务弹窗取消 
    cancellation_renwu() {
      this.formtemplatesListdata = ''
      this.PieceDetails_data = []
      this.$refs.modalrenwu.handchange(false);
      this.$refs.modalpingpian.handchange(false);
      this.loadData()
    },
    // 探伤任务弹窗确定
    saveclick_renwu(e) {
      if (e == 1) {
        this.cancellation_renwu()
      } else {
        this.loading = true;
        this.disabled = true;
        let datas = []
        this.PieceDetails_data.forEach(item => {
          datas.push({
            sliceBitId: item.id,
            id: this.handleWeldDetailsdata.id,
            qualified: item.checkInResult
          })
        })
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/weld/checkIn", datas).then((res) => {
          this.loading = false;
          this.disabled = false;
          if (res.status != 500) {
            this.$message.success({ message: "操作成功！" });
            this.Datatemplate_data = [],
              this.WeldDetails_data = [],
              this.handleRowClickdata = {},
              this.PieceDetails_data = [],
              this.cancellation()
            this.$refs.modalpingpian.handchange(false);
            setTimeout(() => {
              this.loadData()
            }, 500);
          }
        });
      }

    },
    // 评片弹窗确定
    saveclick_pingpian() {
      this.cancellation_renwu()
    },

    // 表单填写弹窗取消
    cancellation() {
      this.personnelselection = '',
        this.Dispatchingpersonnel = '',   //派工选择的人员
        this.$refs.modal.handchange(false);
      this.$refs.modalpaigong.handchange(false);
      this.$refs.modalresult.handchange(false);
      this.formtemplatesListdata = ''
    },
    // 表单填写弹窗确定
    saveclick(e) {
      if (e) {
        if (!this.Dispatchingpersonnel) {
          this.$message({ type: "error", message: "请选择人员！" });
          return;
        } else {
          this.disabled = true;
          let [ids, idslist] = [[], []];
          this.selectData.forEach((item) => {
            ids.push(item.id.split(","));
          });
          ids.forEach(item => {
            item.forEach(item2 => {
              idslist.push(item2)
            })
          })
          let datas = [];
          idslist.forEach(item => {
            datas.push({
              id: item,
              dispatchWorker: this.Dispatchingpersonnel
            })
          })
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcDispatch", datas)
            .then((res) => {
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
        if (!this.formtemplatesListdata) {
          this.$message({ type: "error", message: "请选择数据模版！" });
          return;
        }
        let sliceBitIds = []
        this.PieceDetailsids.forEach(item => {
          sliceBitIds.push(item.id)
        })
        let datas = {
          id: this.handleWeldDetailsdata.id, //焊缝明细ID
          reportWorkerIds: this.personnelselection, //报工人Id(多个用逗号隔开)
          qdtDefaultId: this.formtemplatesListdata, //数据模版ID
          sliceBitIds: sliceBitIds,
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
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/weld/typeIn", datas).then((res) => {
          this.loading = false;
          this.disabled = false;
          if (res.status != 500) {
            this.$message.success({ message: "操作成功！" });
            this.Datatemplate_data = [],
              (this.Dispatchingpersonnel = ""), //清空派工已选择的人员ID
              (this.personnelselection = []);
            this.formtemplatesListdata = "";
            this.$refs.modal.handchange(false);
            this.get_weldslicebitpage()
          }
        });
      }

    },
    
    // 主列表操作按钮  1报工  2评片
    withdraw(scope, type) {
      let sessionId = ''
      this.personnelList.forEach(item => {
        if (this.sessionId == item.userCode) {
          sessionId = item.userId
        }
      })
      this.personnelselection = [sessionId]
      if (type == 1 || type == 2) {
        this.PieceDetails_data = []
        this.WeldDetails_data = []
        this.handleRowClickdata = scope.row;
        this.get_formtemplates(); //获取表单模版下拉数据
        this.get_normalqctaskpage()

        if (type == 1) {
          this.resulttitle = '探伤报工'
          this.$refs.modalrenwu.handchange(true);   //打开探伤任务弹窗
        } else {
          this.$refs.modalpingpian.handchange(true);   //打开探伤任务弹窗
        }
      } else {
        this.resulttitle = '探伤报工查看'
        this.handleRowClickdata = scope.row;
        this.get_formtemplates(); //获取表单模版下拉数据
        this.$refs.modalrenwu.handchange(true);
        this.get_normalqctaskpage()
      }
    },

    // 获取表单模版详情数据
    get_queryQcGroupItemdetail(id) {
       let loadingInstance = this.$Loading.service();
      this.$http.get("api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcFormTempldateById/" + id).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.templatedata.TemplateType = Number(res.data.performType),       //模版类型
            this.templatedata.weldingQcTaskType = res.data.flawDetecTypeId,  //探伤类型
            this.templatedata.PartType = res.data.partTypeId.split(","),      //部件类型
            this.templatedata.qcTemplateName = res.data.name      //模版名称
          res.data.qcStandardMains.forEach((item, index) => {
            if (index == 0) {
              item.radio = true
            } else {
              item.radio = false
            }
            item.notes = item.remark
            item.data = item.qcItems
            item.qtQsDetails.forEach(items => {
              item.qcStandardName = items.qcStandardName.split(",")
              item.Inspectionstandards = item.qcStandardNames.split(",")
              item.id = item.id
            })
            item.data.forEach(item2 => {
              item2.groupId = item2.qcItem.groupId,
                item2.id = item2.qcItem.id,
                item2.groupName = item2.qcItem.groupName
              item2.itemValue = item2.qcItem.itemValue
              item2.moduleType = item2.qcItem.moduleType
              item2.partTypeName = item2.qcItem.partTypeName
              item2.qcType = item2.qcItem.qcType
              item2.name = item2.qcItem.name
            })
          })
          this.formtemplates_data = res.data.qcStandardMains
          this.templatepopup = true
        }
      });
    },
    // 查询焊缝编码明细列表
    get_normalqctaskpage() {
       let loadingInstance = this.$Loading.service();
      let data = {
        datalist: [],
        IsUsePagination: false,
      };
      let idslist = this.handleRowClickdata.id.split(",")
      idslist.forEach(item => {
        data.datalist.push({
          name: 'ID',
          value: item,
          Compare: 0,
          Expresstype: 0,
        });
      })
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.WeldDetails_data = res.data.returnValue.result

        }
      });
    },
    // 查询片位明细
    get_weldslicebitpage() {
      let data = {
        datalist: [{ name: 'weldQcTaskId', value: this.handleWeldDetailsdata.id }],
        IsUsePagination: false,
        pageNumber: 0,
        pageSize: 0,
      }
      this.loadingpianwei = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/weldslicebitpage_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        this.loadingpianwei = false
        if (res.status == 200) {
          res.data.returnValue.result.forEach(item => {
            item.typeInTime = util.FormatTime(item.typeInTime)
            item.checkInTime = util.FormatTime(item.checkInTime)
          })
          this.PieceDetails_data = res.data.returnValue.result
        }
      });
    },


  
    // 获取通过主表ID查询明细列表
    get_Inspection_standards() {
      let data = {
        datalist: [{ name: 'qcFormTemplateId', value: this.qcFormTemplateId, Compare: 0 }],
        IsUsePagination: true,
        pageNumber: this.isPagination2.pageNumber,
        pageSize: this.isPagination2.pageSize,
      }
      this.loading = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qctemplateqcstandardlist_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        this.loading = false
        if (res.status == 200) {
          this.material_detail = res.data.returnValue.result;
          this.isPagination2.total = res.data.returnValue.pagination.totalCount
        } else {
          this.material_detail = [];
        }
      });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) { this.isPagination.pageNumber = 1 }
      this.queryVo = util.funtrim(this.queryVo);
      let datearr = []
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
      let data = {
        datalist: [],
        IsUsePagination: true,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
       const compareMap = {
          'assemblyBatchNo': 6,
          'projectName': 6,
          'jobNumber': 6,
          'partDrawingNumber': 6,
          'partDrawingName': 6,
          'flawNode': 6,
          'weldTypeName': 6,
        };
      if (datearr.length > 0) {
        data.datalist = datearr
      }
      for (var i in this.queryVo) {
        if (this.queryVo[i]) {
          data.datalist.push({
            name: i,
            value: this.queryVo[i],
            Compare: compareMap[i] || 0,
          });
        }
      }
      data.datalist.forEach(item => {
        if (item.name == 'zzpId') {
            item.Compare = 12
        }
      })
       let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.handleRowClickdata = {};    //清空行点击事件的数据
          res.data.returnValue.result.forEach(item => {
            item.declarantTime = item.declarantTime ? util.datachange2(item.declarantTime) : ''
            item.dispatchTime = item.dispatchTime ? util.datachange2(item.dispatchTime) : ''
          })
          this.tableData = res.data.returnValue.result
          this.material_detail = []
          this.isPagination.total = res.data.returnValue.pagination.totalCount
        } else {
          this.tableData = [];
        }
      });
    },
 
    // 1报检  2派工 3生成报告 4撤回报告 5 撤回已报工
    inspectclick(e) {
      let sessionId = ''
      this.personnelList.forEach(item => {
        if (this.sessionId == item.userCode) {
          sessionId = item.userId
        }
      })
      this.Dispatchingpersonnel = sessionId
      if (e == 1) {
        let [ids, idslist] = [[], []];
        for (let index = 0; index < this.selectData.length; index++) {
          if (this.selectData[index].taskStatus != 0) {
            this.$message({
              type: "error",
              message: "当前数据不为待报检，请重新选择！",
            });
            return;
          }
          ids.push(this.selectData[index].id.split(","));
        }
        ids.forEach(item => {
          item.forEach(item2 => {
            idslist.push(item2)
          })
        })
        this.$confirm("是否将已选中的数据进行报检操作?", "提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
           let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/reportForInspection", idslist).then((res) => {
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
        // this.get_users();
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
          if (this.selectData[index].taskStatus != 4) {
            this.$message({ type: "error", message: "只有评片已完成的数据才可以生成，请重新选择!" }); return;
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

      } else if (e == 4) {
        let [ idslist, ids] = [[], []]
        for (let index = 0; index < this.selectData.length; index++) {
          if (this.selectData[index].generateQcReport == '0') {
            this.$message({ type: "error", message: "选中的数据包含未生成，请重新选择!" }); return;
          }
          ids.push(this.selectData[index].id.split(","));
        }
        ids.forEach(item => {
          item.forEach(item2 => {
            idslist.push(item2)
          })
        })
         let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/revokeReport", idslist).then((res) => {
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status != 500) {
            this.$message({ type: "success", message: "撤回报告成功!" });
            setTimeout(() => {
              this.loadData();
            }, 500);
          }
        });
      } else {
        let [ids, idslist] = [[], []]
        for (let index = 0; index < this.selectData.length; index++) {
          if (this.selectData[index].taskStatus < 3) {
            this.$message({ type: "error", message: "只有录入已完成和评片已完成的才可以撤回，请重新选择!" }); return;
          }
          ids.push(this.selectData[index].id.split(","));
        }
        ids.forEach(item => {
          item.forEach(item2 => {
            idslist.push(item2)
          })
        })
         let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/typeIn/withdraw", idslist).then((res) => {
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status != 500) {
            this.$message({ type: "success", message: "撤回已报工成功!" });
            setTimeout(() => {
              this.loadData();
            }, 500);
          }
        });
      }
    },

    // 主列表行点击事件
    handleRowClick(row) {
      this.handleRowClickdata = row
    },

    // 详情分页条数
    sizePageSize(e) {
      this.isPagination2.pageSize = e
      this.get_Inspection_standards();
    },
    // 详情分页点击
    currentnumber(e) {
      this.isPagination2.pageNumber = e
      this.get_Inspection_standards();
    },

    // 重置主列表筛选条件
    resetForm() {
      this.declarantTime = [],
        this.datevalue = ""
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
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e
    },
  }
}
</script>
<style scoped> 
::v-deep .el-dialog__body {
    text-align: initial;
    padding: 15px;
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