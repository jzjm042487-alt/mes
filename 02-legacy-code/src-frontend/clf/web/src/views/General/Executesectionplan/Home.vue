<template>
  <div>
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
              部件图号：
              <el-input style="width: 130px" v-model="queryVo.partDrawingNumber" clearable
                @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
            </div>
            <div>计划年度：
              <el-date-picker size="mini" style="width:120px" v-model="queryVo.partOrderPlanId_momPlanYear" @change="loadData(1)"
                type="year" placeholder="选择年">
              </el-date-picker>

            </div>
            <div>计划月度：
              <el-select style="width:200px" multiple v-model="queryVo.partOrderPlanId_momPlanMonthly"
                @change="loadData(1)" filterable clearable size="mini" placeholder="项目计划月度">
                <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                  :value="item.id"></el-option>
              </el-select>
            </div>
            <div>
              编制状态：
              <el-select style="width: 130px" v-model="queryVo.issuedStatus" @change="loadData(1)" clearable size="mini"
                placeholder="状态">
                <el-option v-for="item in statusdata" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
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
          <h4>工段计划</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick(1)">计划编制</el-button>
          <el-button size="small" :disabled="selectData.length == 0 ? true : false" @click="inspectclick(2)">焊口保存</el-button>
          <el-button size="small" @click="inspectclick(3)">预览</el-button>
          <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick(4)">生成派工单</el-button>
        </div>
      </div>
      <!-- 表格主体-->
      <div class="table-body fx-fill">
        <VTable :isBorder="true" :handleRow="true" isType="selection" :columns="columns" ref="multipleTable"
          :height="tableHeight" :table-data="tableData" @handleRowClick="handleRowClick" :isPagination="isPagination"
          @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange">
          <!-- 工艺路线状态 -->
          <template slot="craftFileStatus" slot-scope="{ row }">
            <el-tag size="small" type="warning" effect="dark" v-if="row.craftFileStatus == '0'">未解析</el-tag>
            <el-tag size="small" type="" effect="dark" v-if="row.craftFileStatus == '1'">部分解析</el-tag>
            <el-tag size="small" type="success" effect="dark" v-if="row.craftFileStatus == '2'">完全解析</el-tag>
          </template>
          <!-- 下发状态 -->
          <template slot="issuedStatus" slot-scope="{ row }">
            <el-tag size="small" type="warning" effect="dark" v-if="row.issuedStatus == '0'">未编制</el-tag>
            <el-tag size="small" type="" effect="dark" v-if="row.issuedStatus == '1'">部分编制</el-tag>
            <el-tag size="small" type="success" effect="dark" v-if="row.issuedStatus == '2'">已编制</el-tag>
          </template>
          <!-- 是否挖孔 -->
          <template slot="holeDigging" slot-scope="{ row }">
            <el-tag size="small" type="warning" effect="dark" v-if="row.holeDigging == '0'">否</el-tag>
            <el-tag size="small" type="success" effect="dark" v-if="row.holeDigging == '1'">是</el-tag>
          </template>
          <!-- 挖孔数 -->
          <template slot="holeDiggingNum" slot-scope="{ row }">
            <el-input style="width: 95%" @input="holeDiggingclick(row, 1)" maxlength="5"
              oninput="value=value.replace(/[^0-9]/g,'')" v-model="row.holeDiggingNum" placeholder="挖孔数"
              size="mini"></el-input>
          </template>
          <!-- 是否对接 -->
          <template slot="buttJoint" slot-scope="{ row }">
            <el-tag size="small" type="warning" effect="dark" v-if="row.buttJoint == '0'">否</el-tag>
            <el-tag size="small" type="success" effect="dark" v-if="row.buttJoint == '1'">是</el-tag>
          </template>
          <!-- 对接数 -->
          <template slot="buttJointNum" slot-scope="{ row }">
            <el-input style="width: 95%" @input="holeDiggingclick(row, 2)" maxlength="5"
              oninput="value=value.replace(/[^0-9]/g,'')" v-model="row.buttJointNum" placeholder="对接数"
              size="mini"></el-input>
          </template>
          <!-- 对接数 -->
          <template slot="weldingJointTotalNum" slot-scope="{ row }">
            <span>{{ row.weldingJointTotalNum || '0' }}</span>
          </template>
          <template slot="action" slot-scope="scope">
            <el-button type="danger" :disabled="!scope.row.save_show" size="mini"
              @click.stop="withdraw(scope, 1)">保存</el-button>
          </template>
        </VTable>
      </div>
    </div>
    <!-- 计划编制 -->
    <modals ref="modalrenwu" :modal_title="resulttitle" :disabled="disabled" save_title="保 存"
      @cancellation="cancellation_renwu" top="4vh" modal_width="95%" @save="saveclick_renwu(1)">
      <el-form size="small" label-width="80px">
        <div v-if="inspecttype == 1" :style="{height:tableHeight2,overflow: 'auto'}">
          <div style="width: 100%;border-bottom: 1px solid #cfcdcd;">
            <!-- 批量编辑 -->
            <div class="bujian_header flex Datatemplate" style="border-top: none;border-bottom: none;padding: 0;">
              <div>批量编辑：</div>
              <div>
                分配班组：
                <el-select style="width: 130px" filterable v-model="batchupdate.workGroupId" clearable size="mini"
                  placeholder="分配班组">
                  <el-option v-for="item in MomWorkCenterName_data" :key="item.id" :label="item.momTeamName"
                    :value="item.id">
                  </el-option>
                </el-select>
              </div>
              <div>
                部件类型：
                <el-select style="width: 130px" filterable :disabled="issuedStatus == 2" v-model="batchupdate.partTypeId"
                  clearable size="mini" placeholder="部件类型">
                  <el-option v-for="item in partstype_data" :key="item.id" :label="item.momGrade" :value="item.id">
                  </el-option>
                </el-select>
              </div>
              <div>
                管屏等级：
                <el-select style="width: 130px" filterable :disabled="issuedStatus == 2" v-model="batchupdate.tubePanelLv"
                  clearable size="mini" placeholder="管屏等级">
                  <el-option v-for="item in getTubescreen_level_data" :key="item.id" :label="item.momTemplateName"
                    :value="item.id">
                  </el-option>
                </el-select>
              </div>
              <el-button type="danger" size="mini" @click.stop="PieceDetail_click(1)">批量编辑</el-button>
            </div>
          </div>

          <!-- 左侧部件图号多选   右侧两个列表 -->
          <div class="flex" style="width:100%">
            <!-- 左侧 -->
            <div class="MultipleChoice">
              <div v-for="(item, index) in WeldDetails_data" :key="index" style="cursor:pointer;margin-bottom:10px"
                @click="checkboxclick(item, index)">
                <i v-if="!item.checked" style="color:#d6d3d3;font-size:17px" class="el-icon-circle-check"></i>
                <i v-else style="color:var(--color);font-size:17px" class="el-icon-success"></i>
                <span v-if="!item.checked"> {{ item.jobNumber }}-{{ item.partsDrawingNumber }}</span>
                <span v-else style="color:var(--color)"> {{ item.jobNumber }}-{{ item.partsDrawingNumber }}</span>
              </div>
            </div>
            <!-- 右侧 -->
            <div style="width:86%">
              <div>
                <div v-loading="loading" element-loading-text="加载中...">
                  <el-table v-if="WeldDetails_data.length > 0"
                    :data="WeldDetails_data[checkbox_index].workshopSectionEditVos"
                    :header-cell-style="tableHeaderColor" ref="Datatemplate_dataref" @row-click="Datatemplate_dataClick"
                    @selection-change="(e) => Datatemplate_dataChange(e)" height="280px" border
                    :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                    <!-- fixed="left"  -->
                    <el-table-column width="45" fixed="left" align="center" type="selection" />
                    <el-table-column align="center" type="index" label="序号" width="50">
                    </el-table-column>
                    <el-table-column align="center" prop="projectName" width="120" label="项目名称">
                    </el-table-column>
                    <el-table-column align="center" width="80" prop="jobNumber" label="工号">
                    </el-table-column>
                    <el-table-column align="center" width="120" prop="partsDrawingNumber" label="部件图号">
                    </el-table-column>
                    <el-table-column align="center" width="130" prop="partsDrawingName" label="部件名称">
                    </el-table-column>
                    <el-table-column align="center" width="100" prop="batchNo" label="批次号">
                    </el-table-column>
                    <el-table-column align="center" width="110" prop="componentDrawingNumber" label="零件图号">
                      <template slot-scope="{ row }">
                        {{ row.componentDrawingNumber }}
                      </template>
                    </el-table-column>
                    <el-table-column align="center" prop="workGroupId" width="130" label="班组名称">
                      <template slot-scope="{ row }">
                        <div>
                          <el-select style="width: 100%" :disabled="assemblyIssued == 1" v-model="row.workGroupId"
                            filterable size="mini" placeholder="班组">
                            <el-option v-for="item in MomWorkCenterName_data" :key="item.id" :label="item.momTeamName"
                              :value="item.id">
                            </el-option>
                          </el-select>
                        </div>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" width="130" prop="partTypeId" label="部件类型">
                      <template slot-scope="{row}">
                        <div>
                          <el-select style="width: 100%" filterable :disabled="assemblyIssued == 1 || issuedStatus == 2"
                            @change="partstype_dataclick(row)" v-model="row.partTypeId" size="mini" placeholder="部件类型">
                            <el-option v-for="item in partstype_data" :key="item.id" :label="item.momGrade"
                              :value="item.id">
                            </el-option>
                          </el-select>
                        </div>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" prop="valueRatio" width="135px" :label="bfb">
                      <template slot="header">
                        <span style="color:red" v-if="bfbnum > 100">{{ bfb }}</span>
                        <span v-if="bfbnum <= 100">{{ bfb }}</span>
                      </template>
                      <template slot-scope="{row}">
                        <div>
                          <el-input style="width: 90%" maxlength="5" :disabled="assemblyIssued == 1 || issuedStatus == 2"
                            @blur="valueRatio_change(row)" v-model="row.valueRatio" clearable placeholder="占比"
                            size="mini"></el-input>
                        </div>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" prop="tubePanelLv" width="115px" label="加工等级">
                      <template slot-scope="{row}">
                        <div>
                          <el-select style="width: 100%" :disabled="assemblyIssued == 1 || issuedStatus == 2" filterable
                            v-model="row.tubePanelLv" @change="tubePanelLv_change" size="mini" placeholder="加工等级">
                            <el-option v-for="item in getTubescreen_level_data" :key="item.id"
                              :label="item.momTemplateName" :value="item.id">
                            </el-option>
                          </el-select>
                        </div>
                      </template>
                    </el-table-column>
                    <!-- <el-table-column align="center" prop="projectPlan" width="90" label="项目计划">
                  </el-table-column> -->
                    <el-table-column align="center" width="100" prop="assemblyIssued" label="装配班计划">
                      <template slot-scope="{ row }">
                        <el-tag size="small" type="success" effect="dark" v-if="row.assemblyIssued == '1'">已下发</el-tag>
                        <el-tag size="small" type="warning" effect="dark" v-else>未下发</el-tag>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" width="80" prop="sectionStatus" label="计划状态">
                      <template slot-scope="{ row }">
                        <el-tag size="small" type="success" effect="dark" v-if="row.sectionStatus == '1'">已计划</el-tag>
                        <el-tag size="small" type="warning" effect="dark" v-else>未计划</el-tag>
                      </template>
                    </el-table-column>
                  </el-table>
                  <el-table v-else id="table1" :data="datadata" :header-cell-style="tableHeaderColor" height="280px"
                    border :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                    <el-table-column width="45" align="center" fixed="left" type="selection" />
                    <el-table-column align="center" type="index" label="序号" width="50">
                    </el-table-column>
                    <el-table-column align="center" prop="projectName" label="项目名称">
                    </el-table-column>
                    <el-table-column align="center" width="80" prop="jobNumber" label="工号">
                    </el-table-column>
                    <el-table-column align="center" width="100" prop="partsDrawingNumber" label="部件图号">
                    </el-table-column>
                    <el-table-column align="center" prop="partsDrawingName" label="部件名称">
                    </el-table-column>
                    <el-table-column align="center" width="110" prop="componentDrawingNumber" label="零件图号">
                    </el-table-column>
                    <el-table-column align="center" prop="workGroupId" width="130" label="班组名称">
                      <template slot-scope="{ row }">
                        <div>
                          <el-select style="width: 100%" v-model="row.workGroupId" filterable size="mini"
                            placeholder="班组">
                            <el-option v-for="item in MomWorkCenterName_data" :key="item.id" :label="item.momTeamName"
                              :value="item.id">
                            </el-option>
                          </el-select>
                        </div>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" width="130" prop="partTypeId" label="部件类型">
                      <template slot-scope="{row}">
                        <div>
                          <el-select style="width: 100%" filterable v-model="row.partTypeId" size="mini"
                            placeholder="部件类型">
                            <el-option v-for="item in partstype_data" :key="item.id" :label="item.momGrade"
                              :value="item.id">
                            </el-option>
                          </el-select>
                        </div>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" prop="valueRatio" label="价值占比">
                      <template slot-scope="{row}">
                        <div>
                          {{ row.valueRatio || '0%' }}
                        </div>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" prop="tubePanelLv" width="115px" label="管屏等级">
                      <template slot-scope="{row}">
                        <div>
                          <el-select style="width: 100%" filterable v-model="row.tubePanelLv" size="mini"
                            placeholder="管屏等级">
                            <el-option v-for="item in getTubescreen_level_data" :key="item.id"
                              :label="item.momTemplateName" :value="item.id">
                            </el-option>
                          </el-select>
                        </div>
                      </template>
                    </el-table-column>
                    <!-- <el-table-column align="center" prop="projectPlan" width="90" label="项目计划">
                  </el-table-column> -->
                    <el-table-column align="center" width="80" prop="sectionStatus" label="计划状态">
                      <template slot-scope="{ row }">
                        <el-tag type="success" effect="dark" v-if="row.sectionStatus == '1'">已计划</el-tag>
                        <el-tag type="warning" effect="dark" v-else>未计划</el-tag>
                      </template>
                    </el-table-column>
                  </el-table>
                </div>
              </div>
              <!-- 管屏工序明细 -->
              <div>
                <div class="flex"
                  style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
                  <div class="bujian_headers" style="border-top: none;border-bottom: none;margin-bottom: 0;">
                    <span class="f-title-icon f-text-orna-manage">
                      <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <div style="font-size: 16px;font-weight: 600;padding-right: 20px;">管屏工序明细</div>
                  </div>
                </div>
                <div>
                  <div>
                    <el-table :data="PieceDetails_data" ref="PieceDetailss" :header-cell-style="tableHeaderColor2"
                      highlight-current-row tooltip-effect="dark" border height="280px"
                      :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                      <el-table-column align="center" type="index" label="序号" width="50">
                      </el-table-column>
                      <el-table-column v-for="(item, index) in gp_tableHand" header-align="center" :label="item.lm"
                        :prop="item.zd" align="center" :key="index">

                      </el-table-column>
                    </el-table>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div v-if="inspecttype == 4" :style="{height:tableHeight2,overflow: 'auto'}">
          <!-- 左侧部件图号多选   右侧两个列表 -->
          <div class="flex" style="width:100%">
            <!-- 左侧 -->
            <div class="MultipleChoice">
              <div v-for="(item, index) in WeldDetails_data" :key="index" style="cursor:pointer;margin-bottom:10px"
                @click="checkboxclick(item, index)">
                <i v-if="!item.checked" style="color:#d6d3d3;font-size:17px" class="el-icon-circle-check"></i>
                <i v-else style="color:var(--color);font-size:17px" class="el-icon-success"></i>
                <span v-if="!item.checked"> {{ item.jobNumber }}-{{ item.partsDrawingNumber }}</span>
                <span v-else style="color:var(--color)"> {{ item.jobNumber }}-{{ item.partsDrawingNumber }}</span>
              </div>
            </div>
            <!-- 右侧 -->
            <div style="width:86%">
              <!-- 焊缝明细 -->
              <div>
                <div v-loading="loading" element-loading-text="加载中...">
                  <el-table v-if="WeldDetails_data.length > 0"
                    :data="WeldDetails_data[checkbox_index].workshopSectionEditVos"
                    :header-cell-style="tableHeaderColor" ref="Datatemplate_dataref" @row-click="Datatemplate_dataClick"
                    @selection-change="(e) => Datatemplate_dataChange(e)" height="618px" border
                    :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                    <!-- fixed="left"  -->
                    <el-table-column width="45" align="center" type="selection" />
                    <el-table-column align="center" type="index" label="序号" width="50">
                    </el-table-column>
                    <el-table-column align="center" prop="projectName" width="120" label="项目名称">
                    </el-table-column>
                    <el-table-column align="center" width="80" prop="jobNumber" label="工号">
                    </el-table-column>
                    <el-table-column align="center" width="120" prop="partsDrawingNumber" label="部件图号">
                    </el-table-column>
                    <el-table-column align="center" width="130" prop="partsDrawingName" label="部件名称">
                    </el-table-column>
                    <el-table-column align="center" width="100" prop="batchNo" label="批次号">
                    </el-table-column>
                    <el-table-column align="center" width="110" prop="componentDrawingNumber" label="零件图号">
                      <template slot-scope="{ row }">
                        {{ row.componentDrawingNumber }}
                      </template>
                    </el-table-column>
                    <el-table-column align="center" prop="workGroupId" width="130" label="班组名称">
                      <template slot-scope="{ row }">
                        <div>
                          <el-select style="width: 100%" disabled v-model="row.workGroupId" filterable size="mini"
                            placeholder="班组">
                            <el-option v-for="item in MomWorkCenterName_data" :key="item.id" :label="item.momTeamName"
                              :value="item.id">
                            </el-option>
                          </el-select>
                        </div>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" width="130" prop="partTypeId" label="部件类型">
                      <template slot-scope="{row}">
                        <div>
                          <el-select style="width: 100%" filterable disabled @change="partstype_dataclick(row)"
                            v-model="row.partTypeId" size="mini" placeholder="部件类型">
                            <el-option v-for="item in partstype_data" :key="item.id" :label="item.momGrade"
                              :value="item.id">
                            </el-option>
                          </el-select>
                        </div>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" prop="valueRatio" width="135px" :label="bfb">
                      <template slot="header">
                        <span style="color:red" v-if="bfbnum > 100">{{ bfb }}</span>
                        <span v-if="bfbnum <= 100">{{ bfb }}</span>
                      </template>
                      <template slot-scope="{row}">
                        <div>
                          <el-input style="width: 90%" maxlength="5" disabled @blur="valueRatio_change(row)"
                            v-model="row.valueRatio" clearable placeholder="占比" size="mini"></el-input>
                        </div>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" prop="tubePanelLv" width="115px" label="加工等级">
                      <template slot-scope="{row}">
                        <div>
                          <el-select style="width: 100%" disabled filterable v-model="row.tubePanelLv"
                            @change="tubePanelLv_change" size="mini" placeholder="加工等级">
                            <el-option v-for="item in getTubescreen_level_data" :key="item.id"
                              :label="item.momTemplateName" :value="item.id">
                            </el-option>
                          </el-select>
                        </div>
                      </template>
                    </el-table-column>

                    <el-table-column align="center" prop="projectPlan" width="90" label="项目计划">
                    </el-table-column>
                    <el-table-column align="center" width="100" prop="assemblyIssued" label="装配班计划">
                      <template slot-scope="{ row }">
                        <el-tag type="success" effect="dark" v-if="row.assemblyIssued == '1'">已下发</el-tag>
                        <el-tag type="warning" effect="dark" v-else>未下发</el-tag>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" width="80" prop="sectionStatus" label="计划状态">
                      <template slot-scope="{ row }">
                        <el-tag type="success" effect="dark" v-if="row.sectionStatus == '1'">已计划</el-tag>
                        <el-tag type="warning" effect="dark" v-else>未计划</el-tag>
                      </template>
                    </el-table-column>
                  </el-table>
                  <el-table v-else id="table1" :data="datadata" :header-cell-style="tableHeaderColor" height="618px"
                    border :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                    <el-table-column width="45" align="center" fixed="left" type="selection" />
                    <el-table-column align="center" type="index" label="序号" width="50">
                    </el-table-column>
                    <el-table-column align="center" prop="projectName" label="项目名称">
                    </el-table-column>
                    <el-table-column align="center" width="80" prop="jobNumber" label="工号">
                    </el-table-column>
                    <el-table-column align="center" width="100" prop="partsDrawingNumber" label="部件图号">
                    </el-table-column>
                    <el-table-column align="center" prop="partsDrawingName" label="部件名称">
                    </el-table-column>
                    <el-table-column align="center" width="110" prop="componentDrawingNumber" label="零件图号">
                    </el-table-column>
                    <el-table-column align="center" prop="workGroupId" width="130" label="班组名称">
                      <template slot-scope="{ row }">
                        <div>
                          <el-select style="width: 100%" v-model="row.workGroupId" filterable size="mini"
                            placeholder="班组">
                            <el-option v-for="item in MomWorkCenterName_data" :key="item.id" :label="item.momTeamName"
                              :value="item.id">
                            </el-option>
                          </el-select>
                        </div>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" width="130" prop="partTypeId" label="部件类型">
                      <template slot-scope="{row}">
                        <div>
                          <el-select style="width: 100%" filterable v-model="row.partTypeId" size="mini"
                            placeholder="部件类型">
                            <el-option v-for="item in partstype_data" :key="item.id" :label="item.momGrade"
                              :value="item.id">
                            </el-option>
                          </el-select>
                        </div>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" prop="valueRatio" label="价值占比">
                      <template slot-scope="{row}">
                        <div>
                          {{ row.valueRatio || '0%' }}
                        </div>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" prop="tubePanelLv" width="115px" label="管屏等级">
                      <template slot-scope="{row}">
                        <div>
                          <el-select style="width: 100%" filterable v-model="row.tubePanelLv" size="mini"
                            placeholder="管屏等级">
                            <el-option v-for="item in getTubescreen_level_data" :key="item.id"
                              :label="item.momTemplateName" :value="item.id">
                            </el-option>
                          </el-select>
                        </div>
                      </template>
                    </el-table-column>
                    <el-table-column align="center" prop="projectPlan" width="90" label="项目计划">
                    </el-table-column>
                    <el-table-column align="center" width="80" prop="sectionStatus" label="计划状态">
                      <template slot-scope="{ row }">
                        <el-tag type="success" effect="dark" v-if="row.sectionStatus == '1'">已计划</el-tag>
                        <el-tag type="warning" effect="dark" v-else>未计划</el-tag>
                      </template>
                    </el-table-column>
                  </el-table>
                </div>
              </div>

            </div>
          </div>
        </div>
      </el-form>
    </modals>
    <!-- 预览 -->
    <modals ref="modalhanfengmx" modal_title="工段计划预览" :button_show="button_show" :disabled="disabled" save_title="确 定"
      @cancellation="modalhanfengmxclose" top="4vh" modal_width="90%" @save="saveclickmodalhanfengmx">
      <el-form size="small" label-width="80px">
        <div style="width: 100%;margin: auto;" v-loading="loading" element-loading-text="加载中...">
          <div class="flex" style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;">
            <div class="bujian_header flex Datatemplate"
              style="border-top: none;border-bottom: none;flex-wrap: wrap;padding: 0;">
              <div>工号：<el-input style="width:120px" @keyup.enter.native="get_preview_data(1)"
                  v-model="previewdata.jobNumber" clearable placeholder="工号" size="mini"></el-input></div>
              <div>部件图号：<el-input style="width:120px" @keyup.enter.native="get_preview_data(1)"
                  v-model="previewdata.partsDrawingNumber" clearable placeholder="部件图号" size="mini"></el-input></div>
              <div>生产班组：
                <el-select style="width: 130px" @change="get_preview_data(1)" filterable v-model="previewdata.teamId"
                  clearable size="mini" placeholder="分配班组">
                  <el-option v-for="item in MomWorkCenterName_data" :key="item.id" :label="item.momTeamName"
                    :value="item.id">
                  </el-option>
                </el-select>
              </div>
              <div>计划年度：
                <el-date-picker style="width:120px" v-model="previewdata.planYear" @change="get_preview_data(1)"
                  type="year" placeholder="选择年">
                </el-date-picker>
              </div>
              <div>计划月度：
                <el-select style="width:190px" multiple v-model="previewdata.planMonthly" @change="monthArr_change"
                  filterable clearable size="mini" placeholder="项目计划月度">
                  <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                    :value="item.id"></el-option>
                </el-select>
              </div>
              <!-- 右侧按钮 -->
              <div>
                <el-button size="small" @click="get_preview_data(1)">查询</el-button>
                <el-button size="small" @click="exportExcel">导出</el-button>
              </div>
            </div>
          </div>
          <!-- 预览数据列表 -->
          <div>
            <div class="tableBody" ref="tableBody" :style="{height:tableHeight3,overflow: 'auto'}">
               <table id="out-table1" v-show="false" style="width:100%">
                <div v-for="(item, index) in previewtableData" :key="index" style="width:100%">
                  <el-table :data="item.list" stripe :show-header="index === 0" border ref="tables" show-summary
                    :header-cell-style="tableHeaderColor" :summary-method="getSummaries">
                    <el-table-column align="center" type="index" label="序号" width="60px">
                    </el-table-column>
                    <el-table-column align="center" prop="projectName" label="项目名称">
                    </el-table-column>
                    <el-table-column align="center" prop="jobNumber" label="工号">
                    </el-table-column>
                    <el-table-column align="center" prop="partsDrawingNumber" label="部件图号">
                    </el-table-column>
                    <el-table-column align="center" prop="projectPlan" label="项目计划">
                    </el-table-column>
                    <el-table-column align="center" prop="tubeNum" label="管屏数">
                    </el-table-column>
                    <el-table-column align="center" prop="totalWeight" label="重量(kg)">
                    </el-table-column>
                    <el-table-column align="center" prop="teamName" label="生产班组">
                    </el-table-column>
                  </el-table>
                </div>
                <!-- <div class='sum_footer' ref='sum_heji'>
                  <div class='sum_footer_unit left'></div>
                  <div class='sum_footer_unit'>本页合计</div>
                  <div class='sum_footer_unit'>{{getTotal('amount1')}}</div>
                  <div class='sum_footer_unit'>{{getTotal('amount2')}}</div>
              </div> -->
              </table>
              <table v-if="previewtableData.length > 0" style="width:100%">
                <div v-for="(item, index) in previewtableData" :key="index" style="width:100%">
                  <el-table :data="item.list" stripe :show-header="index === 0" border ref="table" show-summary
                    :header-cell-style="tableHeaderColor" :summary-method="getSummaries">
                    <el-table-column align="center" type="index" label="序号" width="60px">
                    </el-table-column>
                    <el-table-column align="center" prop="projectName" label="项目名称">
                    </el-table-column>
                    <el-table-column align="center" prop="jobNumber" label="工号">
                    </el-table-column>
                    <el-table-column align="center" prop="partsDrawingNumber" label="部件图号">
                    </el-table-column>
                    <el-table-column align="center" prop="projectPlan" label="项目计划">
                    </el-table-column>
                    <el-table-column align="center" prop="tubeNum" label="管屏数">
                    </el-table-column>
                    <el-table-column align="center" prop="totalWeight" label="重量(kg)">
                    </el-table-column>
                    <el-table-column align="center" prop="teamName" label="生产班组">
                    </el-table-column>
                      <!-- <el-table-column align="center" prop="action" fixed="right" width="100" label="操作">
                          <template slot-scope="{ row }">
                            <el-button size="small" @click="exportExcel">查看</el-button>
                        </template>
                    </el-table-column> -->
                  </el-table>
                </div>
                <!-- <div class='sum_footer' ref='sum_heji'>
                  <div class='sum_footer_unit left'></div>
                  <div class='sum_footer_unit'>本页合计</div>
                  <div class='sum_footer_unit'>{{getTotal('amount1')}}</div>
                  <div class='sum_footer_unit'>{{getTotal('amount2')}}</div>
              </div> -->
              </table>

              <div v-if="previewtableData.length == 0" style="padding: 150px 0;width:100%;text-align: center;">暂无数据</div>
            </div>
            <div v-if="previewtableData.length > 0"
              style="width:100%;text-align: right;padding:10px 0;font-size: 16px;font-weight: 500;">
              <span>对接总数：{{ buttJointTotalNum || '0' }}，</span>
              <span>挖孔总数：{{ holeDiggingTotalNum || '0' }}，</span>
              <span>总焊口数：{{ weldingJointTotalNum || '0' }}</span>
            </div>
            <div class="pagination_view" style="padding-bottom: 30px;" v-if="previewtableData.length > 0">
              <el-pagination :total="isPagination2.total" :current-page="isPagination2.pageNumber"
                :page-sizes="isPagination2.pageSizeOptions" :page-size="isPagination2.pageSize" :small="true"
                @size-change="(e) => sizePageSize(e)" @current-change="(e) => currentnumber(e)"
                layout="total, sizes, prev, pager, next" background></el-pagination>
            </div>
          </div>
        </div>
      </el-form>
    </modals>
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
      tableHeight:'',
      weldingJointTotalNum: 0,//总焊口数
      buttJointTotalNum: 0,//对接数
      holeDiggingTotalNum: 0,//挖孔数 

      assemblyIssued: '',
      showAll: true,   //收起/展开图标
      initData: [],
      previewtableData: [],
      bfb: '价值占比',
      bfbnum: 0,

      datadata: [],
      detail: {
        jobNumber: '',   //工号
        partsDrawingNumber: '',   //部件图号
        componentDrawingNumber: '',   //零件图号
        sectionStatus: ''  //工段计划状态(0:未计划,1:已计划)
      },
      WeldDetails_selectdata: [],   //工段详情右侧选中的数据
      inspecttype: '',  //1计划编制  4生成派工单
      resulttitle: '',
      button_show: false,   //是否开启弹窗底部按钮
      WeldDetails_data: [], //焊缝明细数据
      handleWeldDetailsdata: {},  //焊缝明细选中的数据
      personnelselection: [],   //已选人员数据

      formtemplatesListdata: '',  //选择数据模版后的数据
      declarantTime: [],  //报检筛选日期
      personnelList: [],  //人员数据选择数据
      Dispatchingpersonnel: '',   //派工选择的人员
      modal_title: '',    //弹窗标题
      Datatemplate_data: [],
      datevalue: '',   //选择日期的值
      handleRowClickdata: {},   //主列表行点击数据
      selection: [],   //检验标准列表默认选中的数据
      tableHeight2:'',
      tableHeight3:'',
      // 预览弹窗筛选参数
      previewdata: {
        jobNumber: '',   //工号
        partsDrawingNumber: '',   //部件图号
        teamId: '',   //班组ID
        planYear: '',   //年
        planMonthly: [],   //月
      },
      // 筛选状态下拉数据
      statusdata: [{
        value: '0',
        label: "未编制",
      }, {
        value: '1',
        label: "部分编制",
      }, {
        value: '2',
        label: "已编制",
      }],   //状态选择下拉数据
      // 主列表筛选条件
      queryVo: {
        jobNumber: '',   //工号
        partDrawingNumber: '',   //部件图号
        issuedStatus: '',   //状态 0:未下发,1:部分下发,2:已下发,
        partOrderPlanId_momPlanYear: '',   //年度
        partOrderPlanId_momPlanMonthly: [],  //月度 多选
      },
      // 批量编辑数据
      batchupdate: {
        workGroupId: '',
        tubePanelLv: '',
        partTypeId: ''
      },
      tableData: [],   //主列表数据
      selectData: [],   //主列表选中的数据
      MomWorkCenterName_data: [],   //班组下拉数据
      partstype_data: [],    //部件类型下拉数据
      getTubescreen_level_data: [],   //管屏等级下拉数据
      AssemblyPlan_data: [],  //管屏工序明细数据
      PieceDetails_data: [],
      gp_tableHand: [],      //
      checkbox_index: 0,   //单选切换下标显示  一级 二级数据  
      columns: [
        {
          label: "项目名称",
          width: '120',
          prop: "momProjectName",
          align: "center",
        },
        {
          label: "工号",
          width: '100',
          sortable: true,
          prop: "momJobNumber",
          align: "center",
        },
        {
          label: "部件图号",
          width: '110',
          prop: "momPartsDrawingNumber",
          align: "center",
        },
        {
          label: "部件名称",
          width: '130',
          prop: "momPartsDrawingName",
          align: "center",
        },
        {
          label: "材质",
          width: '110',
          prop: "mrl",
          align: "center",
        },
        {
          label: "规格",
          width: '110',
          prop: "spec",
          align: "center",
        },
        {
          label: "项目计划日期",
          width: '140',
          prop: "partOrderPlanId_momProjectPlan",
          align: "center",
        },

        {
          label: "工艺路线状态",
          align: "center",
          width: '120',
          slot: "craftFileStatus",
        },
        {
          label: "编制状态",
          align: "center",
          width: '100',
          slot: "issuedStatus",
        },
        {
          label: "总管屏数",
          width: "100",
          prop: "tubePanelTotalNum",
          align: "center",
        },
        {
          label: "已下发数量",
          width: '110',
          prop: "issuedNum",
          align: "center",
        },
        {
          label: "是否挖孔",
          align: "center",
          width: '100',
          slot: "holeDigging",
        },
        {
          label: "挖孔数量",
          width: '100',
          slot: "holeDiggingNum",
          align: "center",
        },
        {
          label: "是否对接",
          align: "center",
          width: '100',
          slot: "buttJoint",
        },
        {
          label: "对接数量",
          width: '100',
          slot: "buttJointNum",
          align: "center",
        },
        {
          label: "总焊口数",
          width: '100',
          slot: "weldingJointTotalNum",
          align: "center",
        },
        {
          label: "分配工作组",
          prop: "workGroupNames",
          width: "200",
          align: "center",
        },
        // {
        //   label: "操作",
        //   slot: "action",
        //   width: "90px",
        //   fixed:"right",
        //   align: "center",
        // },
      ],
      disabled: false,   //按钮禁用
      loading: false,
      monthArr: [],   //获取今年的所有月份
      issuedStatus: '0', //是否编制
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
			this.tableHeight = window.innerHeight - 170+'px'
      this.tableHeight2 = window.innerHeight - 210+'px'
      this.tableHeight3 = window.innerHeight - 270+'px'
		})()
	}
  },
  created() {
    this.tableHeight = window.innerHeight - 170+'px'
    this.tableHeight2 = window.innerHeight - 210+'px'
    this.tableHeight3 = window.innerHeight - 270+'px'
    this.get_users();
    this.get_currentuser()
    this.get_MomWorkCenterName();
    this.get_partstype()
    this.get_Tube_screen_level()
    this.get_AssemblyPlan()
    this.get_month();   //获取所有月份
    this.loadData();   //获取主页面数据
  },
  methods: {
    // 选择部件类型
    partstype_dataclick(e) {
      this.WeldDetails_data[this.checkbox_index].workshopSectionEditVos.forEach(item => {
        if (item.partsDrawingNumber == e.partsDrawingNumber) {
          item.partTypeId = e.partTypeId
        }
      })
    },
    // 选择等级的时候明细进行筛选
    tubePanelLv_change(e) {
      let [level, arr] = ['', {}]
      this.getTubescreen_level_data.forEach(item => {
        if (item.id == e) {
          level = item.momTemplateName
        }
      })
      this.PieceDetails_data.forEach((item, index) => {
        if (level == item.gpdj) {
          arr = item
          this.PieceDetails_data.splice(index, 1)
        }
      })
      this.PieceDetails_data.unshift(arr)
      this.tableHeaderColor2('', '', 1)
    },
    // 计划编辑  占比输入事件
    valueRatio_change(e) {
      let bfb = 0
      this.WeldDetails_data[this.checkbox_index].workshopSectionEditVos.forEach(items => {
        bfb += Number(items.valueRatio)
      })
      this.bfbnum = bfb.toFixed(2)
      this.bfb = '价值占比' + bfb.toFixed(2) + '%'
      this.$refs.Datatemplate_dataref.toggleRowSelection(e, false);
    },
    // 选择月份触发事件
    monthArr_change(e) {
      this.get_preview_data(1)
    },
    // 预览结果导出数据
    exportExcel() {
      if (this.previewtableData.length == 0) {
        this.$notify.error({ title: '温馨提示', message: '暂无可导出数据！' }); return
      }
      var sheet1 = XLSX.utils.table_to_sheet(document.querySelector("#out-table1"))
      var wb = XLSX.utils.book_new()
      XLSX.utils.book_append_sheet(wb, sheet1, "工段计划预览数据")
      var wbout = XLSX.write(wb, {
        bookType: "xlsx",
        bookSST: true,
        type: "array"
      });
      try {
        FileSaver.saveAs(
          new Blob([wbout], { type: "application/octet-stream" }),
          "工段计划预览数据.xlsx"
        );
        this.$notify.success({ title: '成功', message: '数据导出成功！' })
      } catch (e) {
        this.$notify.error({ title: '失败', message: '数据导出失败！' })
      }
    },
    // 获取所有月份  当前年 月
     get_month() {
      var dataArr = [];
      var data = new Date();
      // 获取当前的年
      let currentYear = data.getFullYear();
      // this.previewdata.planYear = data.getTime()
      // 获取当前的月份
      let currentMonth = data.getMonth() + 1;
      // this.previewdata.planMonthly = [currentMonth]
      this.queryVo.partOrderPlanId_momPlanYear = data.getTime();
      this.queryVo.partOrderPlanId_momPlanMonthly = [util.formatMonth(currentMonth)];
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
      let monthArr = [];
      dataArr.forEach((item) => {
        monthArr.push({
          id: util.formatMonth(item),
          month: item + "月",
        });
      });
      this.monthArr = monthArr;
    },

    // 表格合计
    getSummaries(param) {
      const { columns, data } = param;
      const sums = [];
      columns.forEach((column, index) => {
        if (index === 4) {
          sums[index] = data[0].teamName + "合计";
          return;
        } else if (index == 5 || index == 6) {
          const values = data.map((item) => Number(item[column.property]));
          if (!values.every((value) => isNaN(value))) {
            sums[index] = values.reduce((prev, curr) => {
              const value = Number(curr);
              if (!isNaN(value)) {
                return prev + curr;
              } else {
                return prev;
              }
            }, 0);
            sums[index] = sums[index].toFixed(0)
            sums[index] += "";
          } else {
            sums[index] = "";
          }
        }
      });
      return sums;
    },
    // 计算表格合计行
    getTotal(name) {
      var sum = 0;
      this.initData.forEach((n) => {
        sum += parseFloat(n[teamName]);
      })
      sum = sum.toFixed(0)
      return sum;
    },
    checkboxclick(item, e) {
      this.issuedStatus = item.issuedStatus
      this.batchupdate.partTypeId = ''
      this.batchupdate.tubePanelLv = ''
      this.checkbox_index = e
      this.WeldDetails_data.forEach((item, index) => {
        if (e == index) {
          item.checked = true
        } else {
          item.checked = false
        }
      })
      this.$forceUpdate()
    },
    // 查询工段计划详情
    get_Plandetails(e) {
      let ids = []
      if (e == 1) {
        this.selectData.forEach(item => {
          if (item.checked == true) {
            ids.push(item.id)
          }
        })
      } else {
        this.selectData.forEach(item => {
          ids.push(item.id)
        })
      }

      let loadingInstance = this.$Loading.service();
        
      let data = {
        ids: ids,  //工段计划ID(多个传数组)
        jobNumber: this.detail.jobNumber,
        partsDrawingNumber: this.detail.partsDrawingNumber,
        componentDrawingNumber: this.detail.componentDrawingNumber,
        sectionStatus: this.detail.sectionStatus
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/wss/workshopSection/queryWorkshopSectionDetail", data).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          let bfb = 0
          if (res.data.length > 0) {
            res.data.forEach((item, index) => {
              item.issuedStatus = this.selectData[index].issuedStatus
              if (index == 0) {
                item.checked = true
              } else {
                item.checked = false
              }
              if (item.workshopSectionEditVos.length > 0) {
                item.workshopSectionEditVos.forEach(element => {
                  bfb += Number(element.valueRatio)
                  element.projectPlan = util.datachange2(element.projectPlan)
                });
              }
            })
            this.issuedStatus = res.data[0].issuedStatus
            this.WeldDetails_data = res.data
            if (bfb < 1) {
              this.bfbnum = 100
              this.bfb = '价值占比100.00%'
              const totalScore = 100;
              const numberOfPeople = this.WeldDetails_data[this.checkbox_index].workshopSectionEditVos.length;
              const averageScore = totalScore / numberOfPeople;
              const scores = [];
              for (let i = 0; i < numberOfPeople; i++) {
                scores.push(averageScore.toFixed(2));
              }
              let nums = 0
              scores.forEach(item => {
                nums += Number(item)
                this.WeldDetails_data[this.checkbox_index].workshopSectionEditVos.forEach(items => {
                  items.valueRatio = item
                })
              })
              let valueRatio = this.WeldDetails_data[this.checkbox_index].workshopSectionEditVos[0].valueRatio
              let numlength = Number(totalScore) - nums.toFixed(2)
              this.WeldDetails_data[this.checkbox_index].workshopSectionEditVos[0].valueRatio = Number(valueRatio) + Number(numlength)
              let valueRationumber = this.WeldDetails_data[this.checkbox_index].workshopSectionEditVos[0].valueRatio
              this.WeldDetails_data[this.checkbox_index].workshopSectionEditVos[0].valueRatio = valueRationumber.toFixed(2)
            } else {
              let num = bfb > 120 ? 100.00 : bfb.toFixed(2)
              this.bfbnum = num
              this.bfb = '价值占比' + num + '%'
            }
          } else {
            this.bfbnum = 100
            this.bfb = '价值占比100.00%'
            this.WeldDetails_data = []
          }
        } else {
          this.WeldDetails_data = []
        }
      });
    },
    // 查询片位明细
    get_MomWorkCenterName() {
      let data = {
        // 手工焊 装配工作中心
        datalist: [
          { name: 'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName', value: '装配工作中心' },
          { name: 'momAssociatedWorkCenter.momAssociatedWorkCenter_MomWorkCenterName', value: '孔组件中心' }
        ],
        IsUsePagination: false,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomglhqysymbzglform_frm/extension/filter", this.axiosdata2(data)).then((res) => {
        if (res.status == 200) {
          this.MomWorkCenterName_data = res.data.returnValue.result
        }
      });
    },
    // 查询部件类型列表
    get_partstype() {
      let data = {
        datalist: [{ name: 'MomType', value: '0' }],
        IsUsePagination: false,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/jzdjdygl_frm/extension/filter", this.axiosdata(data)).then((res) => {
        if (res.status == 200) {
          this.partstype_data = res.data.returnValue.result
        }
      });
    },
    // 查询管屏等级
    get_Tube_screen_level() {
      let data = {
        datalist: [],
        IsUsePagination: false,
      }
      let SortConditions = [
        {
          "sortField": "momTemplateName",
          "sortType": "Asc"
        }
      ]
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomglljgpjgdjgl_frm/extension/filter", this.axiosdata(data, SortConditions)).then((res) => {
        if (res.status == 200) {
          this.getTubescreen_level_data = res.data.returnValue.result
        }
      });
    },
    // 查询管屏工序明细
    get_AssemblyPlan() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/findGpDjAndGxZbList", {}).then((res) => {
        if (res.status == 200) {
          this.PieceDetails_data = res.data.data.tableData
          this.gp_tableHand = res.data.data.tableHand
        }
      });
    },
    // 获取预览列表数据
    get_preview_data(e) {
      if (e == 1) { this.isPagination2.pageNumber = 1 }
      this.loading = true
      let currentYear = ''
      if (this.previewdata.planYear) {
        var data = new Date(this.previewdata.planYear);
        currentYear = data.getFullYear();
      }
      let datas = {
        teamId: this.previewdata.teamId,
        jobNumber: this.previewdata.jobNumber,
        partsDrawingNumber: this.previewdata.partsDrawingNumber,
        planYear: currentYear || '',
        planMonthly: this.previewdata.planMonthly,
        pagination: {
          pageIndex: this.isPagination2.pageNumber,
          pageSize: this.isPagination2.pageSize
        }
      }
      this.previewtableData = []
      this.initData = []
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/wss/workshopSection/queryTubeStatistics", datas).then((res) => {
        this.loading = false
        if (res.status == 200) {
          if (res.data.tubeStatistics.length > 0) {
            res.data.tubeStatistics.forEach(item => {
              this.buttJointTotalNum += item.buttJointTotalNum || 0
              this.holeDiggingTotalNum += item.holeDiggingTotalNum || 0
              this.weldingJointTotalNum += item.weldingJointTotalNum || 0
            })
            this.initData = res.data.tubeStatistics
            this.isPagination2.total = res.data.pagination.totalCount
            // 数据按姓名字段分层
            this.initData.forEach(item1 => {
              if (this.previewtableData.length == 0) {
                this.previewtableData.push({ teamName: item1.teamName, list: [item1] })
              } else {
                let res = this.previewtableData.some(item => {//判断相同姓名，有就添加到当前项
                  if (item.teamName == item1.teamName) {
                    item.list.push(item1)
                    return true
                  }
                })
                if (!res) {//如果没找相同姓名就添加一个新对象
                  this.previewtableData.push({ teamName: item1.teamName, list: [item1] })
                }
              }
            });
          } else {
            this.initData = []
            this.previewtableData = []
            this.isPagination2.total = 0
          }
        }
      });
    },
    // 是否 对接，挖孔下拉选择事件 输入事件
    holeDiggingclick(e, type) {
      this.tableData.forEach((item, index) => {
        if (e.id == item.id) {
          item.save_show = true
          if (type == 1) {
            if (e.holeDiggingNum > 0) {
              var str = e.holeDiggingNum.toString(); // 将数字转换为字符串
              e.holeDiggingNum = str.replace(/^0+/, ''); // 使用正则表达式替换掉前导零
              item.holeDigging = '1'
            } else {
              item.holeDigging = '0'
            }
          } else {
            if (e.buttJointNum > 0) {
              var str = e.buttJointNum.toString(); // 将数字转换为字符串
              e.buttJointNum = str.replace(/^0+/, ''); // 使用正则表达式替换掉前导零
              item.buttJoint = '1'
            } else {
              item.buttJoint = '0'
            }
          }
          item.weldingJointTotalNum = Number(e.holeDiggingNum) + Number(e.buttJointNum)
        }

      })
    },
    // 焊缝明细 生成/更新 弹窗确定事件
    saveclickmodalhanfengmx() {
      this.modalhanfengmxclose()
    },
    // 焊缝明细 生成/更新 弹窗关闭事件
    modalhanfengmxclose() {
      this.declarantTime = [],
        this.datevalue = "",
        this.previewdata.teamId = ''
      this.previewdata.jobNumber = ''
      this.previewdata.partsDrawingNumber = ''
      this.previewdata.planYear = ''
      this.previewdata.planMonthly = []
      this.isPagination2.pageNumber = 1
      this.isPagination2.pageSize = 20
      this.$refs.modalhanfengmx.handchange(false)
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
    get_users(name) {
      let data = {
        datalist: [],
        IsUsePagination: false,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/gzglanduservo/extension/filter", this.axiosdata(data)).then((res) => {
        if (res.status == 200) {
          res.data.returnValue.result.forEach((item) => {
            (item.value = item.momEmployeeID.momEmployeeID),
              (item.label = item.momUserName)
          });
          this.personnelList = res.data.returnValue.result
        }
      });
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
      if (rowIndex === 1) {
        return "color:red";
      }
    },
    tableHeaderColor2({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
      if (rowIndex === 1) {
        return "color:red";
      }
    },
    // 批量编辑
    PieceDetail_click(type) {

      if (!this.batchupdate.workGroupId && !this.batchupdate.partTypeId && !this.batchupdate.tubePanelLv) {
        this.$message.error({ message: "班组,部件类型,管屏等级，请至少选择一个进行批量编辑" }); return
      }
      if (this.WeldDetails_selectdata.length == 0) {
        this.$message.error({ message: "请选择需要批量更新的数据" }); return
      }
      for (let index = 0; index < this.WeldDetails_selectdata.length; index++) {
        if (this.WeldDetails_selectdata[index].assemblyIssued == 1) {
          this.$message.error({ message: "勾选的数据当中包含了，装配班计划已下发，请重新选择！" }); return
        }
      }
      let title = ''
      if (this.batchupdate.workGroupId) { title = '班组名称' }
      if (this.batchupdate.partTypeId) { title = '部件类型' }
      if (this.batchupdate.tubePanelLv) { title = '管屏等级' }
      if (this.batchupdate.partTypeId && this.batchupdate.tubePanelLv) { title = '部件类型,管屏等级' }
      if (this.batchupdate.workGroupId && this.batchupdate.tubePanelLv) { title = '班组名称,管屏等级' }
      if (this.batchupdate.workGroupId && this.batchupdate.partTypeId) { title = '班组名称,部件类型' }
      if (this.batchupdate.workGroupId && this.batchupdate.partTypeId && this.batchupdate.tubePanelLv) { title = '班组名称,部件类型,管屏等级' }
      this.$confirm('列表选中数据的[' + title + ']将会被替换，是否继续', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.WeldDetails_selectdata.forEach(item => {
          this.WeldDetails_data[this.checkbox_index].workshopSectionEditVos.forEach(items => {
            if (item.id == items.id) {
              items.workGroupId = this.batchupdate.workGroupId ? this.batchupdate.workGroupId : items.workGroupId
              items.partTypeId = this.batchupdate.partTypeId ? this.batchupdate.partTypeId : items.partTypeId
              items.tubePanelLv = this.batchupdate.tubePanelLv ? this.batchupdate.tubePanelLv : items.tubePanelLv
            }
            this.$refs.Datatemplate_dataref.toggleRowSelection(items, false);
          });
        })
        this.$message.success({ message: "批量编辑成功！" });
        this.tubePanelLv_change(this.batchupdate.tubePanelLv)
        this.WeldDetails_selectdata = []
        this.batchupdate.workGroupId = ''
        this.batchupdate.partTypeId = ''
        this.batchupdate.tubePanelLv = ''
      }).catch(() => {
      });
    },
    // 评片焊缝明细已选中的数据
    Datatemplate_dataChange(e) {
      this.WeldDetails_selectdata = e
    },
    // 评片焊缝明细点击当前行选中
    Datatemplate_dataClick(row) {
      if (row.tubePanelLv) {
        this.tubePanelLv_change(row.tubePanelLv)
      }
      this.$refs.Datatemplate_dataref.toggleRowSelection(row);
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
      this.batchupdate.workGroupId = ''
      this.batchupdate.partTypeId = ''
      this.batchupdate.tubePanelLv = ''
      this.checkbox_index = 0

      this.Datatemplate_data = [],
        this.WeldDetails_data = [],
        this.handleRowClickdata = {},
        this.PieceDetails_data = [],
        this.$refs.modalrenwu.handchange(false);
      this.loadData()
    },
    // 生成派工单明细
    getsaveather(ids, arrlist) {
      const loading = this.$loading({
        lock: true,
        text: "正在生成派工单明细...",
        spinner: "el-icon-loading",
      });
      let datas = ids.map(item => { return { id: item } })
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/saveComponentBatchOrder1", datas).then((res) => {
        loading.close();
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.$message({ message: '派工单明细生成成功！', type: 'success' });
            setTimeout(() => {
              if (this.inspecttype == 4) {
                this.get_Plandetails()
              } else {
                this.SaveData(arrlist)
              }
            }, 100);

          } else {
            this.$message({ message: '生成派工单明细：' + res.data.msg, type: 'error' });
          }
        }
      });

    },
    // 批量生成派工单接口
    generatePGD(ids, arrlist) {
      const loading = this.$loading({
        lock: true,
        text: "正在生成派工单...",
        spinner: "el-icon-loading",
      });
      let datas = {
        "ids": ids.join(","),
        "requestInfo": {
          "dataChange": [],
          "variableChange": null
        }
      }
      this.$http.put("/api/dgmompt/dgmomgl/v1.0/dgmomglljfpdd_frm/service/batchgeneratedispatchlist", datas).then((res) => {
        loading.close();
        if (res.status != 500) {
          this.$message.success({ message: "派工单生成成功！" });
          setTimeout(() => {
            this.getsaveather(ids, arrlist)
          }, 100);
        } else {
          this.$notify.error({ title: '批量生成派工单失败!', message: res.data.Message });
        }
      });
    },
    // 保存数据方法
    SaveData(arrlist) {
      const loading = this.$loading({
        lock: true,
        text: "正在保存数据...",
        spinner: "el-icon-loading",
      });
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/wss/workshopSection/updateWorkshopSectionDetail", arrlist).then((res) => {
        loading.close();
        if (res.status != 500) {
          this.$message.success({ message: "数据保存成功！" });
          this.get_Plandetails()
        }
      });
    },
    // 探伤任务弹窗确定
    saveclick_renwu(e) {
      if (this.WeldDetails_data.length == 0) {
        this.$message.error({ message: "暂无可保存的数据！" }); return
      }
      if (this.WeldDetails_selectdata.length == 0) {
        this.$message.error({ message: "请选择需要保存的数据！" }); return
      }
      let [arrlist, ids] = [[], []]
      this.WeldDetails_selectdata.forEach(item => {
        if (item.hasIssued != '1') {
          ids.push(item.id)
        }
      })
      arrlist = [{
        id: this.WeldDetails_data[this.checkbox_index].id,
        workshopSectionDetail: this.WeldDetails_selectdata
      }]
      /**  执行顺序 如果ids数组大于0代表着要请求 派工单 派工单明细接口
       * 1.派工单
       * 2.派工单明细
       * 3.保存数据
       */
      // 等于4就是生成派工单保存按钮
      if (this.inspecttype == 4) {
        setTimeout(() => {
          this.generatePGD(ids, arrlist)  //执行派工单接口
        }, 100);
      } else {
        if (ids.length > 0) {
          setTimeout(() => {
            this.generatePGD(ids, arrlist)  //执行派工单接口
          }, 100);
        } else {
          setTimeout(() => {
            this.SaveData(arrlist)  //执行保存数据接口
          }, 100);
        }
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
        this.$refs.modalrenwu.handchange(false);
      this.loadData()
    },
    // 焊口保存  
    withdraw(scope, type) {
      let data = []
      this.selectData.forEach(item => {
        // if(item.save_show==true){
        data.push({
          id: item.id,   //工段计划ID
          holeDigging: item.holeDigging,  //是否挖孔(0:否,1:是)
          buttJoint: item.buttJoint,  //是否对接(0:否,1:是)
          holeDiggingNum: item.holeDiggingNum,  //挖孔数
          buttJointNum: item.buttJointNum,  //对接数
        })
        // }
      })
      this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/wss/workshopSection/updateHk", data).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status != 500) {
          this.$message.success({ message: "保存成功！" });
          this.loadData()
        }
      });
    },
    // 参数封装方法 焊缝明细参数
    axiosdata2(e) {
      let FilterConditions = []
      if (e) {
        e.datalist.forEach(item => {
          FilterConditions.push({
            "FilterField": item.name,   //字段名
            "Compare": item.Compare,   //默认0  需要模糊查询就传6
            "Value": item.value,   //参数值
            "Relation": 2,
            "Expresstype": 0,
          })
        })
      }
      // relation":0   //如果是最后一个就加上这个
      if (FilterConditions.length > 0) {
        FilterConditions[0].Lbracket = '('
        FilterConditions[FilterConditions.length - 1].Rbracket = ')'
        FilterConditions[FilterConditions.length - 1].relation = 0
        FilterConditions[FilterConditions.length - 1].Relation = 1
      }
      let datas = {
        "entityFilter": {
          "FilterConditions": FilterConditions,
          "SortConditions": [],
          "IsUsePagination": e ? e.IsUsePagination : false,   //是否需要分页
          "Pagination": {
            "PageIndex": e ? e.pageNumber : 0,
            "PageSize": e ? e.pageSize : 0,
            "PageCount": 0,
            "TotalCount": 0
          }
        }
      }
      return datas
    },
    // 
    getfiles(e) {
      let arr = []
      e.partOrderPlanId_momPlanMonthly.forEach((item, index) => {
        arr.push({
          Compare: 0,
          Expresstype: 0,
          name: 'partOrderPlanId.partOrderPlanId_momPlanMonthly',
          Relation: '2',
          value: item + ''
        })
      })
      if (arr.length > 1) {
        arr[0].Lbracket = '('
        arr[arr.length - 1].Rbracket = ')'
      }
      arr[arr.length - 1].Relation = 1
      return arr
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) { this.isPagination.pageNumber = 1 }
      this.queryVo = util.funtrim(this.queryVo);
      let SortConditions = [
        {
          "sortField": "partOrderPlanId.partOrderPlanId_momJobNumber",
          "sortType": "Asc"
        },
        {
          "sortField": "partOrderPlanId.partOrderPlanId_momPartsDrawingNumber",
          "sortType": "Asc"
        }
      ]
      let data = {
        datalist: [],
        IsUsePagination: true,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      for (var i in this.queryVo) {
        if (Array.isArray(this.queryVo[i])) {
          if (this.queryVo[i].length > 0) {
            this.getfiles(this.queryVo).forEach(item => {
              data.datalist.push(item)
            })
          }
        } else {
          if (this.queryVo[i]) {
            data.datalist.push({
              name: i,
              value: this.queryVo[i],
              Compare: i == "jobNumber" || i == "partDrawingNumber" ? 6 : 0,
            });
          }
        }

      }
      data.datalist.forEach(item => {
        if (item.name == 'jobNumber') {
          item.name = 'partOrderPlanId.partOrderPlanId_momJobNumber'
        }
        if (item.name == 'partDrawingNumber') {
          item.name = 'partOrderPlanId.partOrderPlanId_momPartsDrawingNumber'
        }
        if (item.name == 'partOrderPlanId_momPlanYear') {
          item.name = 'partOrderPlanId.partOrderPlanId_momPlanYear'
          if (item.value) {
            var data = new Date(item.value);
            item.value = data.getFullYear() + '';
          }
        }
        if (item.name == 'partOrderPlanId_momPlanMonthly') {
          item.name = 'partOrderPlanId.partOrderPlanId_momPlanMonthly'
        }
      })
      this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/workshopsectionplan_frm/extension/filter", this.axiosdata(data, SortConditions)).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.handleRowClickdata = {};    //清空行点击事件的数据
          this.material_detail = []
          if (res.data.returnValue.result.length > 0) {
            res.data.returnValue.result.forEach(item => {
              item.save_show = false
              item.momProjectName = item.partOrderPlanId.partOrderPlanId_momProjectName  //项目名称
              item.momJobNumber = item.partOrderPlanId.partOrderPlanId_momJobNumber   //工号
              item.momPartsDrawingNumber = item.partOrderPlanId.partOrderPlanId_momPartsDrawingNumber //部件图号
              item.momPartsDrawingName = item.partOrderPlanId.partOrderPlanId_momPartsDrawingName  //部件名称
              item.partOrderPlanId_momProjectPlan = item.partOrderPlanId.partOrderPlanId_momProjectPlan
            })
            res.data.returnValue.result.sort(function (a, b) {
              return a.momJobNumber - b.momJobNumber
            })
            this.tableData = res.data.returnValue.result
            this.isPagination.total = res.data.returnValue.pagination.totalCount
          } else {
            this.isPagination.total = 0
            this.tableData = []
          }

        } else {
          this.tableData = [];
        }
      });
    },
    // 参数封装方法
    axiosdata(e, f) {
      let FilterConditions = []
      if (e) {
        e.datalist.forEach(item => {
          if (item.Lbracket) {
            FilterConditions.push({
              "FilterField": item.name,   //字段名
              "Compare": item.Compare,   //默认0  需要模糊查询就传6
              "Value": item.value,   //参数值
              "Relation": item.Relation,
              'Lbracket': item.Lbracket,
              "Expresstype": 0,
            })
          } else if (item.Rbracket) {
            FilterConditions.push({
              "FilterField": item.name,   //字段名
              "Compare": item.Compare,   //默认0  需要模糊查询就传6
              "Value": item.value,   //参数值
              "Relation": item.Relation,
              'Rbracket': item.Rbracket,
              "Expresstype": 0,
            })
          } else {
            FilterConditions.push({
              "FilterField": item.name,   //字段名
              "Compare": item.Compare,   //默认0  需要模糊查询就传6
              "Value": item.value,   //参数值
              "Relation": 1,
              "Expresstype": 0,
            })
          }

        })
      }
      // relation":0   //如果是最后一个就加上这个
      if (FilterConditions.length > 0) {
        FilterConditions[FilterConditions.length - 1].relation = 0
      }
      let datas = {
        "entityFilter": {
          "FilterConditions": FilterConditions,
          "SortConditions": f ? f : [],
          "IsUsePagination": e ? e.IsUsePagination : false,   //是否需要分页
          "Pagination": {
            "PageIndex": e ? e.pageNumber : 0,
            "PageSize": e ? e.pageSize : 0,
            "PageCount": 0,
            "TotalCount": 0
          }
        }
      }
      return datas
    },
    // 1计划编制  2焊口编辑  3预览  4生成派工单
    inspectclick(e) {
      this.inspecttype = e
      if (e == 1 || e == 4) {
        this.resulttitle = e == 1 ? '计划编制' : '生成派工单'
        this.selectData.forEach((item, index) => {
          if (index == 0) {
            item.checked = true
          } else {
            item.checked = false
          }
        })
        this.$refs.modalrenwu.handchange(true);   //打开弹窗
        this.get_MomWorkCenterName();
        this.get_partstype()
        this.get_Tube_screen_level()
        this.get_AssemblyPlan()
        setTimeout(() => {
           this.get_Plandetails()
        }, 100);
      } else if (e == 2) {
        this.withdraw()
      } else if (e == 3) {
        this.previewdata.planYear = ''
        this.previewdata.planMonthly = []
        if (this.queryVo.partOrderPlanId_momPlanYear) {
          this.previewdata.planYear = this.queryVo.partOrderPlanId_momPlanYear
        }
        if (this.queryVo.partOrderPlanId_momPlanMonthly && this.queryVo.partOrderPlanId_momPlanMonthly.length > 0) {
          this.previewdata.planMonthly = this.queryVo.partOrderPlanId_momPlanMonthly
        }
        this.get_preview_data(1)
        this.$refs.modalhanfengmx.handchange(true)
      }
    },
    // 主列表行点击事件
    handleRowClick(row) {
      this.handleRowClickdata = row
    },
    // 详情分页条数
    sizePageSize(e) {
      this.isPagination2.pageSize = e
      this.get_preview_data();
    },
    // 详情分页点击
    currentnumber(e) {
      this.isPagination2.pageNumber = e
      this.get_preview_data();
    },
    // 重置主列表筛选条件
    resetForm() {
      this.declarantTime = []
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
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 10px 15px;
}
/* 合计行整体样式修改开始 */
.el-table .el-table__footer-wrapper tbody td {
  font-weight: bolder;
}

.tableBody {
  /* 让表格字段过多时也只存在一个横向滚动条 */
  display: flex;
  flex-wrap: wrap;
  align-content: flex-start;
  overflow: auto;
}

.sum_footer {
  display: flex;
  display: -webkit-flex;
  height: 40px;
  overflow: visible !important;
}

.sum_footer_unit {
  flex-shrink: 0;
  font-size: 13px;
  font-weight: 800;
  color: #606266;
  padding: 0 4px;
  display: flex;
  align-items: center;
  justify-content: center;
  word-break: break-word;
  border-bottom: 1px solid #ebeef5;
  border-right: 1px solid #ebeef5;
  border-top: 1px solid #ebeef5;
  text-align: center;
  width: 100px;
}

.left {
  border-left: 1px solid #ebeef5;
}


.MultipleChoice {
  width: 14%;
  border-right: 1px solid rgb(207, 205, 205);
  margin-right: 10px;
  height: 618px;
  overflow: auto;
}

.MultipleChoice>div:nth-child(1) {
  padding-top: 10px;
}

.header_view {
  flex-wrap: wrap;
  width: auto;
  margin: auto;
  padding-bottom: 0px;
}

.header_view>div {
  margin-right: 15px;
  margin-bottom: 10px;
}


.bujian_header>div:nth-child(1) {
  font-weight: 600;
  font-size: 14px;
}

.bujian_header>div {
  font-size: 14px;
  margin-right: 20px;
}

.bujian_headers {
  padding: 15px 0;
  border-bottom: 1px solid #cfcdcd;
  border-top: 1px solid #cfcdcd;
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: flex-start;
  margin-bottom: 10px;

}

.bujian_header {
  padding: 15px 0;
  border-bottom: 1px solid #cfcdcd;
  border-top: 1px solid #cfcdcd;
  width: 100%;
  display: flex;
  align-items: center;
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