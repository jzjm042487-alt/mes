<template>
  <div >
    <!-- 搜索栏-->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="flex" style="justify-content: space-between">
        <div>
          <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
            <div class="flex header_view">
              <div>
                工号：
                <el-input
                  style="width: 140px"
                  v-model="queryVo.jobNumber"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="工号"
                  size="mini"
                ></el-input>
              </div>
              <div>
                部件图号：
                <el-input
                  style="width: 140px"
                  v-model="queryVo.partDrawingNumber"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="部件图号"
                  size="mini"
                ></el-input>
              </div>
              <div>
                计划年度：
                <el-date-picker
                  style="width: 140px"
                  size="mini"
                  v-model="queryVo.planYear"
                  @change="loadData(1)"
                  type="year"
                  placeholder="选择年"
                >
                </el-date-picker>
              </div>
              <!-- multiple -->
              <div>
                计划月度：
                <el-select
                  style="width: 140px"
                  v-model="queryVo.planMonth"
                  @change="loadData(1)"
                  filterable
                  clearable
                  size="mini"
                  placeholder="项目计划月度"
                >
                  <el-option
                    v-for="(item, index) in monthArr"
                    :key="index"
                    :label="item.month"
                    :value="item.id"
                  ></el-option>
                </el-select>
              </div>
              <div>
                编制状态：
                <el-select
                  style="width: 140px"
                  v-model="queryVo.planningStatus"
                  @change="loadData(1)"
                  clearable
                  size="mini"
                  placeholder="编制状态"
                >
                  <el-option label="未编制" value="0"></el-option>
                  <el-option label="已编制" value="1"></el-option>
                </el-select>
              </div>
            </div>
          </el-form>
        </div>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center">
            <el-button size="mini" @click="loadData(1)">筛选</el-button>
            <button
              class="btn btn-secondary btn-icon fx-c-c"
              title="重置"
              @click="resetForm"
            >
              <span class="icon iconfont">&#xe6b1;</span>
            </button>
          </div>
        </div>
      </div>
    </div>
    <div class="main-table">
        <!-- 主页表格 -->
        <div >
          <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
            <div class="fx" style="align-items: baseline">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>项目计划</h4>
            </div>
            <div class="fx fx-group">
              <el-button size="mini"
                :disabled="!handleRowClickdata.id"
                @click="inspectclick"
                >计划编制</el-button
              >
              <el-button
                  type="danger"
                  @click.stop="Reporting_change('', 4)"
                  size="mini"
                  >同步人员</el-button
                >
            </div>
          </div>
          <!-- 表格主体 checkbox selection-->
          <div class="table-body fx-fill">
            <VTable
              :isBorder="true"
              :handleRow="true"
              :Singlerow="true"
              isType="checkbox"
              :columns="columns"
              ref="multipleTable"
              height="35vh"
              :table-data="tableData"
              @handleRowClick="handleRowClick"
              @checkbox-change="handleRowClick"
              :isPagination="isPagination"
              @handlePageSize="handlePageSize"
              @handlePageNumber="handlePageNumber"
              @selection-change="handleSelectionChange"
            >
              <template slot="planningstatus" slot-scope="scope">
                <el-tag size="small"
                  type="success"
                  v-if="scope.row.planningstatus == '1'"
                  effect="dark"
                >
                  已编制</el-tag
                >
                <el-tag type="danger" size="small" v-else effect="dark">未编制</el-tag>
              </template>
            </VTable>
          </div>
        </div>
        <!-- 明细 -->
        <div style="padding-bottom: 20px; width: 98%; margin: auto">
          <div class="table-header fx-b-c" style="padding: 0px">
            <div
              class="fx"
              style="
                align-items: baseline;
                justify-content: space-between;
                width: 100%;
              "
            >
              <div class="fx" style="align-items: baseline">
                <span class="f-title-icon f-text-orna-bill">
                  <i class="f-icon f-icon-page-title-administer"></i>
                </span>
                <h4>派工单</h4>
                <div style="padding-left: 20px">
                  零件图号：
                  <el-input
                    style="width: 140px"
                    v-model="detail.compDrawing"
                    clearable
                    @keyup.enter.native="get_queryQcGroupItemdetail"
                    placeholder="零件图号"
                    size="mini"
                  ></el-input>
                </div>
                <div style="padding-left: 20px">
                  工序编码：
                  <el-input
                    style="width: 140px"
                    v-model="detail.processCode"
                    clearable
                    @keyup.enter.native="get_queryQcGroupItemdetail"
                    placeholder="工序编码"
                    size="mini"
                  ></el-input>
                </div>
              </div>
              <div>
              
                <el-button
                  type="danger"
                  @click.stop="Reporting_change('', 3)"
                  :disabled="material_detailids.length == 0"
                  size="mini"
                  >任务下发</el-button
                >
                <el-button size="mini" :disabled="material_detailids.length == 0" @click.stop="Reporting_change('', 2)">下发撤回</el-button>
                 <el-button size="mini" :disabled="material_detailids.length == 0" @click.stop="Reporting_change('', 5)">删除</el-button>
              </div>
            </div>
          </div>
          <div v-loading="loading" element-loading-text="加载中...">
            <!-- @row-click="handleRowClick_mater" -->
            <el-table
              :data="material_detail"
              :border="true"
              height="38vh"
              ref="ELTABLE1"
              :header-cell-style="tableHeaderColor"
              header-row-class-name="table-title"
              stripe highlight-current-row
              @selection-change="(e) => handleSelectionChange2(e)"
            >
              <!-- <el-table-column    width="50"  label="选择" align="center" >
                  <template slot-scope="{ row }">
                    <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
                  </template>
                </el-table-column> -->
              <el-table-column
                align="center" 
                type="selection"
                width="45"
              ></el-table-column>
              <el-table-column
                align="center" fixed="left"
                type="index"
                width="60"
                label="序号"
              ></el-table-column>
              <el-table-column
                align="center"
                label="下发状态"
                width="100"
                prop="planStatus"
                resizable
              >
                <template slot-scope="{ row }">
                  <el-tag size="mini" v-if="row.planStatus == 0" type="info" effect="dark"
                    >未下发</el-tag
                  >
                  <el-tag size="mini" v-if="row.planStatus == 1" type="warning" effect="dark"
                    >下发失败</el-tag
                  >
                  <el-tag size="mini" v-if="row.planStatus == 2" type="success" effect="dark"
                    >已下发</el-tag
                  >
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                label="生产状态"
                width="100"
                prop="productStatus"
                resizable
              >
                <template slot-scope="{ row }">
                  <el-tag size="mini" v-if="row.productStatus == 0" type="info" effect="dark"
                    >未开工</el-tag
                  >
                  <el-tag size="mini" v-if="row.productStatus == 1" type="warning" effect="dark"
                    >已开工</el-tag
                  >
                  <el-tag size="mini" v-if="row.productStatus == 2" type="success" effect="dark"
                    >已完工</el-tag
                  >
                  <el-tag size="mini" v-if="row.productStatus == 3" type="success" effect="dark"
                    >已报工</el-tag
                  >
                </template>
              </el-table-column>
              
              <el-table-column
                align="center"
                label="零件图号"
                width="140"
                prop="compDrawing"
                resizable
              ></el-table-column>
              <el-table-column
                align="center"
                label="零件名称"
                width="160"
                prop="compName"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                width="140"
                label="数量"
                prop="qty"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                width="140"
                label="下发数量"
                prop="quality"
                resizable
              >
                <template slot-scope="{ row }">
                  <el-input
                    maxlength="6" size="mini"
                    @blur="quality_blur(row)"
                    v-model.number="row.quality"
                    placeholder="下发数量"
                  ></el-input>
                </template>
              </el-table-column>

              <el-table-column
                align="center"
                label="工序编码"
                width="140"
                prop="processCode"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="工序名称"
                show-overflow-tooltip
                width="140"
                prop="processName"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                width="140"
                label="工序内容"
                show-overflow-tooltip
                prop="processContent"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                width="140"
                label="工序序号"
                prop="processSerialNumber"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="准节工时"
                width="140"
                prop="zjHours"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="单件工时"
                width="140"
                prop="djHours"
                resizable
              >
              
              </el-table-column>
              <el-table-column
                align="center"
                label="机加程序号"
                width="140"
                prop="djHours"
                resizable
              >
                 <template slot-scope="{ row }">
                  {{ row.baseId.baseId_MomProgramNumber||'-' }}
                </template>
              </el-table-column>
                 <el-table-column
                align="center"
                label="设备名称"
                width="140"
                prop="djHours"
                resizable
              >
                 <template slot-scope="{ row }">
                  {{ row.equipmentId.equipmentId_MomEquipmentName }}
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                label="设备编码"
                width="140"
                prop="djHours"
                resizable
              >
                 <template slot-scope="{ row }">
                  {{ row.equipmentId.equipmentId_MomEquipmentNumber }}
                </template>
              </el-table-column>
                <el-table-column
                align="center"
                label="作业班组"
                width="140"
                prop="djHours"
                resizable
              >
                 <template slot-scope="{ row }">
                  {{ row.teamId.teamId_MomTeamName }}
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                label="操作"
                prop=""
                fixed="right"
                width="110"
                resizable
              >
                <template slot-scope="{ row }">
                  <el-button size="mini" @click.stop="Reporting_change(row, 1)"
                    >报工明细</el-button
                  >
                </template>
              </el-table-column>
            </el-table>
          </div>
        </div>
    </div>
    <!-- 计划编制弹窗 -->
    <modals
      ref="planningmodal"
      modal_title="工艺路线"
      save_title="确认"
      @cancellation="cancellation(1)"
      top="4vh"
      modal_width="70%"
      @save="saveclick(1)"
    >
      <div class="flex header_view">
        <div>
          零件图号：
          <el-input
            style="width: 140px"
            v-model="selectCompdata.compNumber"
            clearable
            @keyup.enter.native="get_selectComp"
            placeholder="零件图号"
            size="mini"
          ></el-input>
        </div>
        <div>
          工艺路线：
          <el-input
            style="width: 140px"
            v-model="selectCompdata.routeLine"
            clearable
            @keyup.enter.native="get_selectComp"
            placeholder="工艺路线"
            size="mini"
          ></el-input>
        </div>
        <div>
          <el-button type="primary" size="mini" @click="get_selectComp"
            >查询</el-button
          >
        </div>
      </div>
      <VTable
        :isBorder="true"
        :handleRow="true"
        :Singlerow="true"
        isType="selection"
        :columns="selectCompcolumns"
        :height="tableHeight2"
        :table-data="selectCompList"
        @selection-change="planningselectionChange"
      >
        <template slot="momfilenumbers" slot-scope="{row}"> 
            <el-tag size="mini" v-if="!row.momfilenumbers" type="info" effect="dark">无工艺文件</el-tag>
             <el-tag size="mini" v-if="row.momfilenumbers" type="success" effect="dark">有工艺文件</el-tag>
        </template>
      </VTable>
    </modals>
    <!-- 编制弹窗 -->
    <modals
      ref="planningmodal2"
      modal_title="编制"
      save_title="确认"
      @cancellation="cancellation(2)"
      top="4vh"
      modal_width="90%"
      @save="saveclick(2)"
    >
      <div class="flex header_view">
        <div>
          <span style="color: red">*</span> 班组：
          <el-select
            style="width: 150px"
            v-model="preparationdata.groupid"
            filterable
            clearable
            @change="groupid_change"
            size="mini"
            placeholder="班组"
          >
            <el-option
              v-for="(item) in groupList"
              :key="item.id"
              :label="item.momTeamName"
              :value="item.id"
            >
            </el-option>
          </el-select>
        </div>
        <div>
          <span style="color: red">*</span>人员：
          <el-select
            style="width: 150px"
            v-model="preparationdata.userid"
            clearable
            multiple
            filterable
            size="mini"
            placeholder="人员"
          >
            <el-option
              v-for="(item) in userList"
              :key="item.momEmployeeID.momEmployeeID"
              :label="item.momEmployeeID.momEmployeeID_Name"
              :value="item.momEmployeeID.momEmployeeID"
            >
            </el-option>
          </el-select>
        </div>
        <div>
          <span style="color: red">*</span>设备：
          <el-select
            style="width: 150px"
            v-model="preparationdata.equipmentid"
            clearable
            @change="equipmentid_change"
            size="mini"
            placeholder="设备"
          >
            <el-option
              v-for="(item) in equipmentList"
              :key="item.id"
              :label="item.momEquipmentName"
              :value="item.id"
            >
            </el-option>
          </el-select>
        </div>

        <div>
          <span style="color: red">*</span>计划完成时间：
          <el-date-picker
            style="width: 150px"
            size="mini"
            v-model="preparationdata.Completiontime"
            type="date"
            placeholder="计划完成时间"
          >
          </el-date-picker>
        </div>
        <div>
          <el-button size="mini" @click="Batchpreparation">批量编制</el-button>
        </div>
      </div>
      <el-table
        :data="preparationList"
        :border="true"
        :height="tableHeight2"
        ref="parentTable"
        :row-key="getRowKeys"
        default-expand-all
        :header-cell-style="tableHeaderColor"
        header-row-class-name="table-title"
        stripe
      >
        <!-- <el-table-column
              width="45"
              align="center"
              fixed="left"
              :selectable="checkSelectSet"
              type="selection"
            /> -->
        <el-table-column
          align="center"
          type="index"
          width="50"
          label="序号"
        ></el-table-column>
        <el-table-column align="center" type="expand" label="展开" width="50">
          <template slot-scope="scope1">
            <!--  @row-click="handleRowClick_mater2" -->
            <el-table
              :header-cell-style="tableHeaderColor"
              :data="scope1.row?.childlevelList || []"
              :height="tableHeight"
              :ref="`childTable_${scope1.row.id}`"
              header-row-class-name="table-title"
              stripe
              @selection-change="
                (selection) => handleSelectionChange3(scope1.row, selection)
              "
            >
              <el-table-column
                align="center"
                type="selection"
                fixed="left"
                width="45"
              ></el-table-column>
              <el-table-column
                align="center"
                type="index"
                width="50"
                label="序号"
              ></el-table-column>
              <!-- <el-table-column
                align="center"
                label="零件图号"
                width="140"
                prop="drawing"
                resizable
              ></el-table-column>
              <el-table-column
                align="center"
                width="170"
                label="零件名称"
                prop="compname"
                resizable
              ></el-table-column>
              <el-table-column
                align="center"
                label="数量"
                width="100"
                prop="qty"
                resizable
              ></el-table-column> -->
              <el-table-column
                align="center"
                width="120"
                label="工序编码"
                prop="momprocedurecode"
                resizable
              ></el-table-column>
              <el-table-column
                align="center"
                width="160"
                label="工序名称"
                show-overflow-tooltip
                prop="momprocedurename"
              ></el-table-column>

              <el-table-column
                align="center"
                label="工序内容"
                show-overflow-tooltip
                prop="momprocedurecontent"
                width="160"
                resizable
              ></el-table-column>
              <el-table-column
                align="center"
                label="工序序号"
                width="120"
                prop="momprocedurenumber"
                resizable
              ></el-table-column>
              <el-table-column
                align="center"
                width="120"
                label="加工程序"
                prop="momprogramnumber"
                resizable
              ></el-table-column>
              <el-table-column
                align="center"
                width="140"
                label="下发设备"
                prop="equipmentid"
                resizable
              >
                <template slot-scope="scope">
                  <el-select
                    style="width: 100%"
                    v-model="scope.row.equipmentid"
                    size="mini"
                    @change="rowequipmentid_change(scope)"
                    placeholder="设备"
                  >
                    <el-option
                      v-for="(item) in equipmentList"
                      :key="item.id"
                      :label="item.momEquipmentName"
                      :value="item.id"
                    >
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                width="140"
                label="加工区域"
                prop="processingArea"
                resizable
              >
                <template slot-scope="scope">
                  <el-select
                    style="width: 100%"
                    v-model="scope.row.processingArea"
                    size="mini"
                    :disabled="!scope.row.equipmentid"
                    placeholder="加工区域"
                  >
                    <el-option label="精加工" value="0"></el-option>
                    <el-option label="粗加工" value="1"></el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                label="下发班组"
                width="140"
                prop="groupid"
                resizable
              >
                <template slot-scope="scope">
                  <el-select
                    style="width: 100%"
                    v-model="scope.row.groupid"
                    filterable
                    clearable
                    @change="rowgroupid_change(scope)"
                    size="mini"
                    placeholder="班组"
                  >
                    <el-option
                      v-for="(item) in groupList"
                      :key="item.id"
                      :label="item.momTeamName"
                      :value="item.id"
                    >
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                label="下发人员"
                width="140"
                prop="userid"
                resizable
              >
                <template slot-scope="scope">
                  <el-select
                    style="width: 100%"
                    v-model="scope.row.userid"
                    clearable multiple
                    filterable
                    size="mini"
                    :disabled="!scope.row.groupid"
                    placeholder="人员"
                    @visible-change="(visible) => visible && userList_change(scope1, scope)"
                    @change="rowuserid_change(scope1, scope)"
                  >
                    <el-option
                      v-for="(item) in scope.row?.userList"
                      :key="item.momEmployeeID.momEmployeeID"
                      :label="item.momEmployeeID.momEmployeeID_Name"
                      :value="item.momEmployeeID.momEmployeeID"
                    >
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                width="160"
                label="计划完成时间"
                prop="Completiontime"
                resizable
              >
                <template slot-scope="scope">
                  <el-date-picker size="mini"
                    style="width: 100%"
                    v-model="scope.row.Completiontime"
                    type="date"
                    placeholder="计划完成时间"
                  >
                  </el-date-picker>
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                width="220"
                label="操作"
                fixed="right"
                resizable
              >
                <template slot-scope="scope">
                  <el-button size="small"
                    :disabled="!scope.row.attachmentid"
                    @click="item_change(scope, 1)"
                    >预览加工程序</el-button
                  >
                  <el-button size="small"
                    :disabled="!scope.row.fileInfoUrlId"
                    @click="item_change(scope, 2)"
                    >预览图纸</el-button
                  >
                </template>
              </el-table-column>
            </el-table>
          </template>
        </el-table-column>

        <el-table-column
          align="center"
          label="零件图号"
          prop="drawing"
          resizable
        ></el-table-column>
        <el-table-column
          align="center"
          label="零件名称"
          prop="compname"
          resizable
        ></el-table-column>
        <el-table-column
          align="center"
          label="数量"
          prop="qty"
          resizable
        ></el-table-column>
        <el-table-column
          align="center"
          label="工艺路线"
          prop="routeline"
          resizable
        ></el-table-column>
      </el-table>
    </modals>

    <!-- 任务明细弹窗 -->
    <modals
      ref="modaldetail"
      modal_title="任务明细"
      save_title="确认"
      :button_show="false"
      @cancellation="cancellation(3)"
      top="4vh"
      modal_width="90%"
    >
      <!-- <div :style="{ height: tableHeight3, overflow: 'auto' }"> -->
        <!-- <Machining_task_details
          ref="Machiningtaskdetails" :parameterdata="handleRowClickdata"
        ></Machining_task_details> -->
      <!-- </div> -->
       <VTable
        :isBorder="true"
        :handleRow="true"
        :Singlerow="false"
        isType=""
        :columns="detailcolumns"
        :height="tableHeight3"
        :table-data="detailList"
      >
        <template slot="machiningTaskId_productStatus" slot-scope="{ row }">
              <el-tag size="small" v-if="row.machiningTaskId.machiningTaskId_productStatus == 0||row.machiningTaskId.machiningTaskId_productStatus == null" type="info" effect="dark">未开工</el-tag>
              <el-tag size="small" v-if="row.machiningTaskId.machiningTaskId_productStatus == 1" type="warning" effect="dark">已开工</el-tag>
              <el-tag size="small" v-if="row.machiningTaskId.machiningTaskId_productStatus == 2" type="success" effect="dark">已完工</el-tag>
              <el-tag size="small" v-if="row.machiningTaskId.machiningTaskId_productStatus == 3" type="success" effect="dark">已报工</el-tag>
       </template>
        <template slot="machiningTaskId_planStatus" slot-scope="{ row }">
              <el-tag size="mini" v-if="row.machiningTaskId.machiningTaskId_planStatus == 0" type="info" effect="dark">未下发</el-tag>
              <el-tag size="mini" v-if="row.machiningTaskId.machiningTaskId_planStatus == 1" type="warning" effect="dark">下发失败</el-tag>
              <el-tag size="mini" v-if="row.machiningTaskId.machiningTaskId_planStatus == 2" type="success" effect="dark">已下发</el-tag>
        </template>
        <template slot="machiningTaskId_compDrawing" slot-scope="{ row }">
              {{row.machiningTaskId.machiningTaskId_compDrawing}}
        </template>
        <template slot="machiningTaskId_compName" slot-scope="{ row }">
              {{row.machiningTaskId.machiningTaskId_compName}}
        </template>
        <template slot="machiningTaskId_qty" slot-scope="{ row }">
              {{row.machiningTaskId.machiningTaskId_qty}}
        </template>
        <template slot="machiningTaskId_processCode" slot-scope="{ row }">
              {{row.machiningTaskId.machiningTaskId_processCode}}
        </template>
        <template slot="machiningTaskId_processName" slot-scope="{ row }">
              {{row.machiningTaskId.machiningTaskId_processName}}
        </template>
        <template slot="machiningTaskId_processContent" slot-scope="{ row }">
              {{row.machiningTaskId.machiningTaskId_processContent}}
        </template>
        <template slot="machiningTaskId_processSerialNumber" slot-scope="{ row }">
              {{row.machiningTaskId.machiningTaskId_processSerialNumber}}
        </template>
        <template slot="machiningTaskId_zjHours" slot-scope="{ row }">
              {{row.machiningTaskId.machiningTaskId_zjHours}}
        </template>
        <template slot="machiningTaskId_djHours" slot-scope="{ row }">
              {{row.machiningTaskId.machiningTaskId_djHours}}
        </template>
        <template slot="machiningTaskId_planCompleteTime" slot-scope="{ row }">
              {{row.machiningTaskId.machiningTaskId_planCompleteTime}}
        </template>
        <template slot="equipmentId_MomEquipmentName" slot-scope="{ row }">
              {{row.machiningTaskId.machiningTaskId_equipmentId.equipmentId_MomEquipmentName}}
        </template>
        <template slot="machiningTaskId_teamId_MomTeamName" slot-scope="{ row }">
              {{row.machiningTaskId.machiningTaskId_teamId_MomTeamName}}
        </template>
      </VTable>
    </modals>
  
    <!--  -->
    <el-dialog
      title="预览"
      center
      @closed="handleClosePreview"
      append-to-body
      top="4vh"
      :visible.sync="Preview_popup"
      width="80%"
      :close-on-click-modal="false"
    >
      <iframe
        :src="fileUrl"
        id="iframeBox"
        ref="iframeRef"
        frameborder="0"
        :style="{ width: '100%', height: tableHeight3 }"
      ></iframe>
    </el-dialog>
    <FilePreview
      :visible.sync="previewVisible"
      :file-url="imgUrl"
      :file-name="currentFileName"
    />
  </div>
</template>
<script>
  import FilePreview from "../Machining_basic_data/FilePreview.vue";
import modals from "@/components/modal/modal.vue";
import Machining_task_details from "@/views/101jj/Machining_task_details/Home.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
import axios from 'axios';
export default {
  name: "HomeView",
  components: { modals, VTable, Machining_task_details ,FilePreview},
  data() {
    return {
      
      previewVisible:false,
      currentFileName:'', //pdf预览文件名
      Preview_popup: false, //pdf预览弹窗
      fileUrl: "", //pdf预览路径
      childlevelListids: [], //编制列表二级选中的数据
      preparationdata: {
        groupid: "", //班组id
        userid: [], //用户id
        equipmentid: "", //设备id
        Completiontime: "", //计划完成时间
        processingArea: "", //加工区域
      },
      equipmentList: [], //设备下拉数据
      groupList: [], //班组下拉数据
      userList: [], //用户下拉数据
      image_Preview: false, //预览弹窗
      imgUrl: "", //预览路径
      preparationList: [], // 编制弹窗列表
      selectCompListids: [], //工艺路线选中的数据
      selectCompList: [], //工艺路线
      selectCompdata: {
        partNumber: "", //部件图号
        compNumber: "", //零件图号
        routeLine: "", //工艺路线
      },
      handleRowClickdata: {}, //主列表行点击数据
      monthArr: [],
      detailcolumns: [
        { label: "生产状态", width: "120", slot: "machiningTaskId_productStatus", align: "center" },
        { label: "下发状态", width: "120", slot: "machiningTaskId_planStatus", align: "center" },
        // { label: "任务类型", width: "120", slot: "machiningTaskId_TaskSource", align: "center" },
        { label: "零件图号", width: "120", slot: "machiningTaskId_compDrawing", align: "center" },
        { label: "零件名称", width: "120", slot: "machiningTaskId_compName", align: "center" },
        { label: "计划数量", width: "120", slot: "machiningTaskId_qty", align: "center" },
        { label: "工序编码", width: "120", slot: "machiningTaskId_processCode", align: "center" },
        { label: "工序名称", width: "120", slot: "machiningTaskId_processName", align: "center" },
        { label: "工序内容", width: "170", slot: "machiningTaskId_processContent", align: "center" },
        { label: "工序序号", width: "120", slot: "machiningTaskId_processSerialNumber", align: "center" },
        { label: "准节工时", width: "120", slot: "machiningTaskId_zjHours", align: "center" },
        { label: "单件工时", width: "120", slot: "machiningTaskId_djHours", align: "center" },
        { label: "完成数量", width: "120", prop: "reportWorkNum", align: "center" },
        { label: "计划完成时间", width: "150", slot: "machiningTaskId_planCompleteTime", align: "center" },
        { label: "设备", width: "120", slot: "equipmentId_MomEquipmentName", align: "center" },
        { label: "班组", width: "120", slot: "machiningTaskId_teamId_MomTeamName", align: "center" },
        { label: "报工人", width: "120", prop: "reportWorkUser", align: "center" },
        { label: "报工时间", width: "160", prop: "reportWorkTime", align: "center" },
      ],
      // 组列表筛选条件
      queryVo: {
        jobNumber: "", //工号119127
        partDrawingNumber: "", //部件图号65S146MX
        planMonth: "", //月
        planYear: "", //年
        planningStatus: "", //计划编制状态（0：未编制 1：已编制）
      },
      // 明细表
      material_detailids: [], //明细表选中的数据
      detaildata: {},
      material_detail: [], //明细数据列表
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      detailList: [], //任务明细弹窗的数据
      columns: [
        {
          label: "编制状态",
          slot: "planningstatus",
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
          label: "项目名称",
          prop: "momprojectname",
          align: "center",
        },
        {
          label: "项目计划时间",
          prop: "momprojectplan",
          align: "center",
        },
      ],
      // 工艺路线弹窗列表
      selectCompcolumns: [
        {
          label: "零件图号",
          prop: "drawing",
          align: "center",
        },
        {
          label: "零件名称",
          prop: "compname",
          width: "250",
          align: "center",
        },
        {
          label: "数量",
          prop: "qty",
          align: "center",
        },
        // {
        //   label: "入库数量",
        //   prop: "momprocessname",
        //   align: "center",
        // },
        {
          label: "工艺路线",
          prop: "routeline",
          align: "center",
        },
        {
          label: "是否有工艺流转卡",
          slot: "momfilenumbers",
          align: "center",
        },
        {
          label: "文件号",
          prop: "cardnamehz",
          align: "center",
        },
      ],
      // 用于存储所有选中状态
      allSelections: {
        parent: [],
        children: {}, // 格式: { 父ID: [选中的子项数组] }
      },
      // 明细筛选
      detail: {
        productionOrderId: "",
        compDrawing: "",
        processCode: "",
      },
      tableHeight: 0,
      tableHeight2: 0,
      tableHeight3: 0,
      loading: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
    };
  },
  computed: {},
  watch: {},
  mounted() {
    window.onresize = () => {
      return (() => {
        this.tableHeight = window.innerHeight - 400 + "px";
        this.tableHeight2 = window.innerHeight - 260 + "px";
        this.tableHeight3 = window.innerHeight - 150 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 400 + "px";
    this.tableHeight2 = window.innerHeight - 260 + "px";
    this.tableHeight3 = window.innerHeight - 150 + "px";
    this.get_month();
    this.loadData(); //获取主页面数据
    this.get_groupList(); //获取班组下拉数据
  },
  methods: {
    // 下发数量判断
    quality_blur(row){
      if(row.quality >row.qty){
        this.$message.error("下发数量不能大于计划数量");
        row.quality = row.qty;
      }
    },
    // 处理 PDF 文件流（预览或下载）
    handlePdfStream (blob) {
      if (!blob) return;
      const pdfBlob = new Blob([blob], { type: 'application/pdf' });
      const pdfUrl = URL.createObjectURL(pdfBlob); // 用新的 blob 生成 URL
      this.fileUrl=pdfUrl;
      setTimeout(() => {
        URL.revokeObjectURL(pdfUrl);
      }, 1000);
    },
    // 下载  预览
    item_change(scope, type) {
      if (type == 2) {
      let that = this;
      let loadingInstance = that.$Loading.service();
      axios.post(
        "/api/dgmompt/dgmomgl/v1.0/machiningTask/machiningTaskService/getFileToYTHByFileId",
        // { objOid: '3034099809' },
         {objOid:scope.row.fileInfoUrlId},
        {
          responseType: 'blob', // 必须指定接收二进制
        }
      ).then(async function (res) {
        loadingInstance.close();

        // 从响应头获取真实文件类型
        const contentType = res.headers['content-type'] || '';
        const blob = res.data;

         const arrayBuffer = await blob.slice(0, 5).arrayBuffer();
        const uint8 = new Uint8Array(arrayBuffer);
        const header = String.fromCharCode(...uint8);

        if (!header.startsWith('%PDF-')) {
          that.$message.error('预览失败，不是PDF文件!');
          return;
        }

        that.Preview_popup = true;
        that.handlePdfStream(blob); // 传入后端返回的PDF二进制blob
      }).catch(function (err) {
        loadingInstance.close();
        that.$message({ message: "预览失败！", type: "error" });
      });
      } else {
         this.previewVisible = false
         this.currentFileName=scope.row.attachmentName
        this.imgUrl =util.imageUrl(scope.row.attachmentid)
         this.$nextTick(() => {
          this.previewVisible = true
        });return
        
      }
    },
    // pdf弹窗关闭
    handleClosePreview() {
      this.Preview_popup = false;
    },
    // 列表选择设备
    rowequipmentid_change(scope) {
      this.equipmentList.forEach((item) => {
        if (item.id == scope.row.equipmentid) {
          scope.row.processingArea = item.processingArea || "0";
        }
      });
    },
    // 列表选择班组的时候
    rowgroupid_change(scope) {
      scope.row.userList = [];
      scope.row.userid = "";
    },
    // 选择人员
    rowuserid_change(scope1, scope){
        scope.row.employeeNames = scope.row.userList
        .filter(item => {
          // 原来 == 改成 数组.includes
          return scope.row.userid?.includes(item.momEmployeeID.momEmployeeID);
        })
        .map(item => item.momEmployeeID.momEmployeeID_Name)
        .join(',');
    },
    // 列表选择人员打开下拉框的时候
    userList_change(scope1, scope) {
      if (!scope.row.groupid) {
        return;
      }
      let datas = {
        FilterConditions: [
          {
            filterField: "ParentID",
            value: scope.row.groupid,
            lbracket: "",
            rbracket: "",
            relation: 0,
            compare: 0,
            expresstype: 0,
          },
        ],
        SortConditions: [],
        IsUsePagination: false,
        Pagination: {
          PageIndex: 1,
          PageSize: 200,
          PageCount: 0,
          TotalCount: 0,
        },
      };
      this.$http
        .put(
          "/api/dgmompt/dgmomgl/v1.0/aboutuserslist_frm/extension/query?entityFilter=" +
            JSON.stringify(datas),
          { dataChange: [], variableChange: null }
        )
        .then((res) => {
          if (res.status == 200) {
            scope.row.userList = res.data.returnValue.result || [];
          }
        });
    },
    // 顶部选择设备
    equipmentid_change(e) {
      this.equipmentList.forEach((item) => {
        if (item.id == e) {
          this.preparationdata.processingArea = item.processingArea || "0"; //加工区域枚举值 0精加工 1粗加工
        }
      });
    },
    // 批量修改
    Batchpreparation() {
      if (
        !this.preparationdata.groupid ||
        !this.preparationdata.userid.length ||
        !this.preparationdata.equipmentid ||
        !this.preparationdata.Completiontime
      ) {
        this.$message({
          type: "error",
          message: "请填写完成后再点击批量编制!",
        });
        return;
      }
      const newArray = Object.entries(this.allSelections.children).flatMap(
        ([key, arr]) => {
          return arr.map((item) => ({ ...item }));
        }
      );
      if (newArray.length == 0) {
        this.$message({ type: "error", message: "请选择需要批量编制的数据!" });
        return;
      }
      const userIdArr = this.preparationdata.userid || []
    // 过滤匹配 → 提取姓名 → 逗号拼接
   let employeeNames = this.userList.filter(item => userIdArr.includes(item.momEmployeeID?.momEmployeeID))
      .map(item => item.momEmployeeID?.momEmployeeID_Name)
      .filter(Boolean) // 过滤空值
      .join(',')
      this.preparationList.forEach((item) => {
        item.childlevelList.forEach((item1) => {
          newArray.forEach((item3) => {
            if (item3.gylxmxid == item1.gylxmxid) {
              item1.userList = this.userList;
              item1.groupid = this.preparationdata.groupid;
              item1.userid = this.preparationdata.userid;
              item1.employeeNames = employeeNames;
              item1.equipmentid = this.preparationdata.equipmentid;
              item1.Completiontime = this.preparationdata.Completiontime;
              item1.processingArea = this.preparationdata.processingArea;
            }
          });
          // 取消选中
          setTimeout(() => {
            let childTable = this.$refs[`childTable_${item1.id}`];
            if (childTable) {
              childTable.clearSelection();
            }
          }, 100);
        });
      });
      this.$message({ type: "success", message: "批量编制成功!" });
      this.preparationdata = util.resetForm(this.preparationdata);
    },
    // 获取班组信息
    get_groupList() {

       let datas = {
        "entityFilter":{
          "FilterConditions":[{"FilterField":"MomProductionLine.MomProductionLine","Compare":0,"Value":"052161a0-6340-4116-a732-4b776c67e3aa","Expresstype":0,"Lbracket":"(","Rbracket":")","relation":0}],"SortConditions":[],"IsUsePagination":true,"Pagination":{"PageIndex":1,"PageSize":20,"PageCount":0,"TotalCount":0}},"requestInfo":{"dataChange":[],"variableChange":null}}
      ;
      // let datas = {
      //   datalist: [
      //     {
      //       name: "MomAssociatedFactory.MomAssociatedFactory",
      //       value: this.handleRowClickdata.momworkshopld,
      //     },
      //     {
      //       name: "MomProductionLine.MomProductionLine",
      //       value: '052161a0-6340-4116-a732-4b776c67e3aa',
      //       Lbracket:'(',
      //       Rbracket:')'
      //     },
      //     {
      //       name: "MomProductionLine.MomProductionLine",
      //       value: '052161a0-6340-4116-a732-4b776c67e3aa',
      //       Lbracket:'(',
      //       Rbracket:')'
      //     },
      //   ],
      //   IsUsePagination: false,
      // };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/bzgllist_frm/extension/filter",
          datas
        )
        .then((res) => {
          if (res.status == 200) {
            this.groupList = res.data.returnValue.result;
          }
        });
    },
    // 获取设备数据
    get_equipment() {
      let datas = {
        datalist: [
          {
            name: "momWorkshop.momWorkshop_ID",
            value: this.handleRowClickdata.momworkshopld,
          },
        ],
        IsUsePagination: false,
      };
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomglsymxtsjsbtzform_frm/extension/filter",this.$axiosdata(datas)).then((res) => {
          if (res.status == 200) {
            this.equipmentList = res.data.returnValue.result || [];
          }
        });
    },
    // 班组选择事件
    groupid_change(e) {
      this.preparationdata.userid = "";
      this.userList = [];
      if (!e) {
        return;
      }
      let datas = {
        FilterConditions: [
          {
            filterField: "ParentID",
            value: e,
            lbracket: "",
            rbracket: "",
            relation: 0,
            compare: 0,
            expresstype: 0,
          },
        ],
        SortConditions: [],
        IsUsePagination: false,
        Pagination: {
          PageIndex: 1,
          PageSize: 200,
          PageCount: 0,
          TotalCount: 0,
        },
      };
      this.$http.put("/api/dgmompt/dgmomgl/v1.0/aboutuserslist_frm/extension/query?entityFilter=" + JSON.stringify(datas),{ dataChange: [], variableChange: null }).then((res) => {
          if (res.status == 200) {
            this.userList = res.data.returnValue.result || [];
          }
        });
    },
    // 图片预览
    img_change(id) {
      this.imgUrl = util.imageUrl(id);
      this.image_Preview = true;
    },
    getRowKeys(row) {
      return row.id;
    },
    // 明细列表行操作事件 1任务明细 2撤回 3任务下发 4同步 5删除
    Reporting_change(row, type) {
      this.detaildata = row;
      if (type == 1) {
        this.$refs.modaldetail.handchange(true);
        setTimeout(() => {
          this.getdetailList(row)
        }, 100);
      } else if(type==2||type==3){
        let datas=[]
        for (let index = 0; index < this.material_detailids.length; index++) {
          const item = this.material_detailids[index];
          if(type==2){
             if(item.planStatus!=2){
                this.$message({type: "error", message: "已下发的数据才可以撤回，请重新选择!",});return
              }
          }
          if(type==3){
            if(item.quality < 1){
              this.$message({type: "error", message: "下发数量有小于1的，请重新选择!",});return
            }
            if(item.planStatus==2){
              this.$message({type: "error", message: "已下发的数据无需再次下发，请重新选择!",});return
            }
          }
          
          datas.push({
              'momDataStatus':type==2?true:false,
              'taskId':item.id,
              "productId":item.productionOrderId.productionOrderId,
              "processCode":item.momJobNumber,
              "compCode":item.momPartDrawingNumber,
              "taskType":item.taskSource,
              "partsCode":item.compDrawing,
              "partsName":item.compName,
              "partsNum":item.compCode,
              "partsId":item.compId.compId,
              "materialId":item.materialId,
              "texture":item.compId.compId_Mrl,
              "specific":item.specifications,
              "outerDiameter":item.outerDiameter,
              "wallThickness":item.wallThickness,
              "trumpet":item.trumpet,
              "singleWeight":item.singleWeight,
              "weightUnit":"kg",
              "quality":item.quality,
              "processNumber":Number(item.processSerialNumber),
              "processId":item.processCode,
              "processName":item.processName,
              "processDetail":item.processContent,
              "nextProcessId":item.nextProcessCode,
              "quasiHours":item.zjHours,
              "singleHours":item.djHours,
              "totalHours":item.hjHours,
              "deviceId":item.equipmentId.equipmentId,
              "teamId":item.teamId.teamId,
              "personId":item.employeeId,
              "processArea":item.processingArea,
              "processProgramId":item.baseId.baseId,
              "paperId":item.fileInfoUrlId,
              "issuedStatus":"0"
          });
        }
        let title=type==2?"撤回":"下发"
        this.$confirm("确定要"+title+"吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
             let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/machiningTask/machiningTaskService/machiningTasksIssuing",datas).then((res) => {
                this.$nextTick(() => {loadingInstance.close();});
              if (res.status == 200) {
                  if (res.data.code == 200) {
                    this.$message({ type: "success", message: res.data.message  });
                    setTimeout(() => {
                      this.get_queryQcGroupItemdetail()
                    }, 300);
                  } else {
                    this.$message({
                      type: "error",
                      message: res.data.message || "操作失败！",
                    });
                  }
                }
              })
        }).catch(() => {});
      }else if(type==4){
        this.$confirm("确定要同步人员吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
          let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/machiningTask/machiningTaskService/synPersonInfo",{}).then((res) => {
              this.$nextTick(() => {loadingInstance.close();});
            if (res.status == 200) {
                if (res.data.code == 200) {
                  this.$message({ type: "success", message: "同步成功!" });
                } else {
                  this.$message({
                    type: "error",
                    message: res.data.message || "同步失败！",
                  });
                }
              }
            })
        }).catch(() => {});
      }else if(type==5){
        let ids=this.material_detailids.map(item=>item.id)
        this.$confirm("确定要删除吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
          let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/machiningTask/machiningTaskService/batchDelete",ids).then((res) => {
              this.$nextTick(() => {loadingInstance.close();});
            if (res.status == 200) {
                if (res.data.code == 200) {
                  this.$message({ type: "success", message: "删除成功!" });
                  setTimeout(() => {
                    this.get_queryQcGroupItemdetail()
                  }, 500);
                } else {
                  this.$message({
                    type: "error",
                    message: res.data.message || "删除失败！",
                  });
                }
              }
            })
        }).catch(() => {});
      }
    },
     // 报工记录的接口地址
    getdetailList(row) {
      this.detailList = [];
      let datas = {
        datalist: [{name:"machiningTaskId.machiningTaskId",value:row.id}],
        IsUsePagination: false,
        pageNumber: 1,
        pageSize: 150,
      };
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/jjrw/v1.0/jjbgjllist_frm/extension/filter", this.$axiosdata(datas)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); this.loading = false; });
        if (res.status == 200) {
          this.detailList = res.data.returnValue.result || [];
        } else {
          this.detailList = [];
        }
      }).catch(() => {
        loadingInstance.close();
      });
    },
    // 计划编制-打开工艺路线弹窗
    inspectclick(e) {
      if (this.handleRowClickdata.planningstatus == 1) {
        this.$message({
          type: "error",
          message: "已编制的数据无需再次编制，请选择其他数据!",
        });
        return;
      }
      this.selectCompdata.partNumber =
      this.handleRowClickdata.mompartsdrawingnumber;
      this.$refs.planningmodal.handchange(true);
      setTimeout(() => {
        this.get_selectComp();
        this.get_groupList();
        this.get_equipment();
      }, 100);
    },
 
    // 计划编制选择零件 -----工艺路线
    get_selectComp() {
      let loadingInstance = this.$Loading.service();
      this.selectCompdata = util.funtrim(this.selectCompdata);
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/machiningTask/machiningTaskService/selectComp",this.selectCompdata ).then((res) => {
          this.$nextTick(() => {loadingInstance.close(); });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.selectCompList = res.data.result || [];
            } else {
              this.selectCompList = [];
              this.$message({
                type: "error",
                message: res.data.message || "查询失败！",
              });
            }
          }
        });
    },
    // 根据零件id匹配需要编制的工序列表
    get_matchProcessByCompIds(data) {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/machiningTask/machiningTaskService/matchProcessByCompIds/" + this.handleRowClickdata.mompartsdrawingnumber, data ).then((res) => {
          this.$nextTick(() => { loadingInstance.close();});
          // console.log("根据零件id匹配需要编制的工序列表", res);
          if (res.status == 200) {
            if (res.data.code == 200) {
              if (res.data.result && res.data.result.length > 0) {
                this.preparationList.forEach((item) => {
                  res.data.result.forEach((item2) => {
                    (item.simplifieddiagramurlid =
                      item2.simplifieddiagramurlid || ""),
                      (item2.groupid = ""), //班组id
                      (item2.userid = []), //用户id多选
                      (item2.processingArea = ""), //加工区域
                      (item2.equipmentid = ""), //设备id
                      (item2.Completiontime = ""), //计划完成时间
                      (item2.userList = []); //用户列表
                    if (item.id == item2.id) {
                      item.childlevelList.push(item2);
                    }
                  });
                });
              }
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "查询失败！",
              });
            }
          }
        });
    },
    // 获取所有月份  当前年 月
    get_month() {
      var dataArr = [];
      var data = new Date();
      let currentYear = data.getFullYear();// 获取当前的年
      let currentMonth = data.getMonth() + 1;// 获取当前的月份
      this.queryVo.planYear = data.getTime();
      this.queryVo.planMonth = currentMonth;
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
          id: item,
          month: item + "月",
        });
      });
      this.monthArr = monthArr;
    },
    // 表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
 
   
    // 弹窗取消  1工艺路线弹窗 2编制弹窗  3任务明细弹窗
    cancellation(e) {
      if (e == 1) {
        this.$refs.planningmodal.handchange(false);
        this.selectCompdata = util.resetForm(this.selectCompdata);
        this.selectCompList = [];
      } else if (e == 2) {
        this.preparationdata = util.resetForm(this.preparationdata);
        this.preparationList = [];
        this.$refs.planningmodal2.handchange(false);
      } else if (e == 3) {
        this.$refs.modaldetail.handchange(false);
      }
    },
    // 弹窗确定事件  1工艺路线弹窗 2计划编制弹窗
    saveclick(e) {
      if (e == 1) {
        if (this.selectCompListids.length == 0) {
          this.$message({ type: "error", message: "请选择工艺路线的数据！" });
          return;
        }
        this.$refs.planningmodal2.handchange(true);
        let data = this.selectCompListids.map((item) => item.id);
        let arrlist = this.selectCompListids.map((item) => ({
          ...item,
          childlevelList: [],
        }));
        setTimeout(() => {
          this.preparationList = arrlist;
          this.get_matchProcessByCompIds(data);
        }, 100);
      } else if (e == 2) {
        if (this.preparationList.length == 0) {
          this.$message({ type: "error", message: "暂无可编制的数据!" });
          return;
        }
        let datas = [];
        this.preparationList.forEach((item1) => {
          item1.childlevelList.forEach((item) => {
            datas.push({
              // ID: "string",
              ProductionOrderId: this.handleRowClickdata.id, //生产管理ID
              projectName: this.handleRowClickdata.momprojectname, //项目名称
              MomJobNumber: this.handleRowClickdata.momjobnumber, //工号
              MomPartDrawingNumber:this.handleRowClickdata.mompartsdrawingnumber, //部件号
              MomPartName: this.handleRowClickdata.mompartsdrawingname, //部件名称
              TaskSource: "0", //任务来源（0：常规 1：核电）
              compDrawing: item.drawing, //零件图号
              compName: item.compname, //零件名称
              compCode: item1.compcode, //零件编号(一级获取)
              compId: item.id, //零件id(一级获取)
              wlId: item.wlid, //仓库id
              materialId: item.mrl, //材质
              specifications: item.plmguige, //规格
              outerDiameter: item.diameter, //外径
              wallThickness: item.wallthick, //壁厚
              singleWeight: item.singleweight, //单重
              MomNumber: item.qty, //数量
              // "trumpet": "string", //小号
              processSerialNumber: item.momprocedurenumber, //工序序号
              processCode: item.momprocedurecode, //工序代码
              processName: item.momprocedurename, //工序名称
              processContent: item.momprocedurecontent, //工序内容
              zjHours: item.zjgs, //准结工时
              djHours: item.djgs, //单件工时
              hjHours: item.hjgs, //合计工时
              equipmentId: item.equipmentid, //设备id
              teamId: item.groupid, //班组id
              employeeId: item.userid.join(','),
              employeeNames:item.employeeNames,
              employeeCodes: (item.userList || [])
              .filter(userItem => {
                const userId = userItem.momEmployeeID?.momEmployeeID
                return (item.userid || []).includes(userId?.toString())
              })
              .map(userItem => userItem.momEmployeeID?.momEmployeeID_Code || '')
              .join(','),
              ssbjguid: this.handleRowClickdata.ssbjid,
              // "dispatcherOrderId": "string",
              nextProcessCode:item.momnextprocedurecode,
              processingArea: item.processingArea, //加工区域
              baseId: item.cxid, //程序id
              planStatus: "0", //计划状态
              drawingPreviewId: item.simplifieddiagramurlid, //简图id
              planCompleteTime: item.Completiontime?util.datachange(item.Completiontime):'', //计划完成时间,
              // "planStartTime": "",  //计划开始时间
              workShopId: this.handleRowClickdata.momworkshopld, //车间id
              gyLineMxId: item.gylxmxid,
              qcPointTYPE: item.momqualitypoint, //质量点
              sdZjHours: item.sdzj,
              sdDjHours: item.sddj,
              sdHjHours: item.sdhj,
              fileInfoUrlId: item.fileInfoUrlId,
            });
          });
        });
        // console.log(datas);return
         let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/machiningTask/machiningTaskService/planPreparation",datas).then((res) => {
            this.$nextTick(() => {loadingInstance.close();});
            if (res.status == 200) {
              if (res.data.code == 200) {
                this.$message({ type: "success", message: "计划编制成功！" });
                this.cancellation(1);
                this.cancellation(2);
                setTimeout(() => {
                  this.loadData(1);
                }, 500);
              } else {
                this.$message({
                  type: "error",
                  message: res.data.message || "计划编制失败！",
                });
              }
            }
          });
        // this.$refs.planningmodal2.handchange(false);
      }
    },
    // 获取明细数据
    get_queryQcGroupItemdetail() {
      this.detail.productionOrderId = this.handleRowClickdata.id;
      this.loading = true;
      let datas = {
        datalist: [],
        IsUsePagination: false,
      };
      for (var i in this.detail) {
        if (this.detail[i]) {
          datas.datalist.push({
            name: i,
            value: this.detail[i],
            Compare: i == "compDrawing" || i == "processCode" ? 6 : 0,
          });
        }
      }
      datas.datalist.forEach((item) => {
        if (item.name == "productionOrderId") {
          item.name = "productionOrderId.productionOrderId";
        }
      });
      this.$http
        .post(
          "/api/dgmompt/jjrw/v1.0/jjjhlist101_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          this.loading = false;
          if (res.status == 200) {
            res.data.returnValue.result.forEach((item) => {
              item.quality = item.qty||''
            });
            this.material_detail = res.data.returnValue.result || [];
          } else {
            this.material_detail = [];
          }
        });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      for (const key in this.queryVo) {
        if (typeof this.queryVo[key] == "string"){
          this.queryVo[key] = util.trim(this.queryVo[key]);
        }
      }
      let datas = {
        ...this.queryVo,
        pageNum: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
        planYear: this.queryVo.planYear? new Date(this.queryVo.planYear).getFullYear() + "" : "", //年度
        planMonth: this.queryVo.planMonth + "",
      };
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/machiningTask/machiningTaskService/queryPlanList",datas).then((res) => {
          this.$nextTick(() => {loadingInstance.close();});
          this.handleRowClickdata = {}; //清空行点击事件的数据
          this.material_detail = []; //清空明细数据
          this.detail = util.resetForm(this.detail);
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.tableData = res.data.result || [];
              this.isPagination.total = res.data.total;
            } else {
              this.tableData = [];
              this.isPagination.total = 0;
              this.$message({
                type: "error",
                message: res.data.info || "查询失败！",
              });
            }
          }
        });
    },

    // 主列表行点击事件
    handleRowClick(row) {
      this.tableData.map((item) => {
        if (item.id != row.id) {
          this.$set(item, "isChecked", false);
        } else {
          this.$set(item, "isChecked", true);
        }
      });
    },
    // 报工记录列表行点击事件
    handleRowClick_mater(row) {
      this.$refs.ELTABLE1.toggleRowSelection(row);
    },
    // 编制二级列表行点击事件
    handleRowClick_mater2(row) {
      this.$refs.ELTABLE2.toggleRowSelection(row);
    },
    // 重置主列表筛选条件
    resetForm() {
      this.queryVo = util.resetForm(this.queryVo);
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
    // 获取主列表选中的ids
    handleSelectionChange(e) {
      if (e.length ==1) {
        this.handleRowClickdata = e[e.length - 1];
        this.get_queryQcGroupItemdetail();
      }
      this.selectData = e;
    },
    // 明细表选中的数据
    handleSelectionChange2(e) {
      this.material_detailids = e;
    },
    // 编制列表二级选中的数据
    handleSelectionChange3(parentRow, selection) {
      this.allSelections.children[parentRow.id] = selection;
      // this.childlevelListids = e;
    },
    // 计划编制弹窗列表选中的数据
    planningselectionChange(e) {
      this.selectCompListids = e;
    },
    
  },
};
</script>
<style scoped>
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 15px;
}
.el-table-filter__list-item.is-active {
  background-color: var(--color);
  color: #fff;
}

.el-table th.el-table__cell > .cell.highlight {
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

.header_view > div {
  margin-right: 15px;
  margin-bottom: 10px;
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

.modal_view > div {
  width: 33%;
  padding-bottom: 14px;
  display: flex;
}
</style>
