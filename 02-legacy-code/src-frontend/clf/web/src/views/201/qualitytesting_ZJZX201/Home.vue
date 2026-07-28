<template>
  <div>
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              工号：
              <el-input
                style="width: 140px"
                v-model="queryVo.jobnumber"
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
                v-model="queryVo.partsdrawingnumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="部件图号"
                size="mini"
              ></el-input>
            </div>
            <div>
              零件图号：
              <el-input
                style="width: 140px"
                v-model="queryVo.componentdrawingnumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="零件图号"
                size="mini"
              ></el-input>
            </div>
            <div>
              工序名称：
              <el-input
                style="width: 140px"
                v-model="queryVo.processname"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="工序名称"
                size="mini"
              ></el-input>
            </div>

            <div>
              状态：
              <el-select
                style="width: 200px"
                multiple
                v-model="queryVo.qcTaskStatus"
                @change="loadData(1)"
                clearable
                size="mini"
                placeholder="状态"
              >
                <el-option label="未检查" value="0"></el-option>
                <el-option label="待出报告" value="1"></el-option>
                <el-option label="完成检查" value="2"></el-option>
              </el-select>
            </div>
            <div>
              检查人：
              <el-select
                style="width: 140px"
                filterable
                v-model="queryVo.physicalcheckuser"
                @change="loadData(1)"
                clearable
                size="mini"
                placeholder="检查人"
              >
                <el-option
                  v-for="(item, index) in queryTeamUserList"
                  :key="index"
                  :label="item.name_chs"
                  :value="item.name_chs"
                ></el-option>
              </el-select>
            </div>
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center">
            <el-button size="small" @click="loadData(1)">筛选</el-button>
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
    <div>
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>质检任务</h4>
        </div>
        <div class="fx fx-group">
           <el-button
            size="small"
            :disabled="selectData.length != 1"
            @click.stop="inspectclick(5)"
            >任务拆分</el-button
          >
          <el-button
            size="small"
            :disabled="selectData.length == 0"
            @click.stop="inspectclick(4)"
            >探伤任务</el-button
          >
          <el-button
            size="small"
            :disabled="selectData.length != 1"
            @click.stop="inspectclick(3)"
            >工艺流转卡</el-button
          >
          <el-button
            size="small"
            :disabled="selectData.length != 1"
            @click.stop="inspectclick(2)"
            >撤回</el-button
          >
        </div>
      </div>
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :handleRow="true"
          :Singlerow="true"
          isType="selection"
          :columns="columns"
          ref="multipleTable"
          height="37vh"
          :table-data="tableData"
          @handleRowClick="handleRowClick"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange"
        >
          <template slot="momby5" slot-scope="{ row }">
            <el-tag size="mini" v-if="row.momby5 == '1'" type="success" effect="dark"
              >是</el-tag
            >
            <el-tag size="mini" v-else type="danger" effect="dark">否</el-tag>
          </template>
          <template slot="qcTaskStatus" slot-scope="{ row }">
            <el-tag size="mini"
              v-if="row.qcTaskStatus == '0' || row.qcTaskStatus == null"
              type="danger"
              effect="dark"
              >未检查</el-tag
            >
            <el-tag size="mini" v-if="row.qcTaskStatus == '1'" type="" effect="dark"
              >待出报告</el-tag
            >
            <el-tag size="mini" v-if="row.qcTaskStatus == '2'" type="success" effect="dark"
              >完成检查</el-tag
            >
          </template>
          <template slot="specification" slot-scope="{ row }">
            <span>{{
              row.specification.length == 1 ? "-" : row.specification
            }}</span>
          </template>
          <template slot="qcpointtype" slot-scope="{ row }">
            <span v-if="row.qcpointtype == 0">H</span>
            <span v-if="row.qcpointtype == 1">W</span>
            <span v-if="row.qcpointtype == 9">未知</span>
          </template>

          <template slot="rejectReason" slot-scope="{ row }">
            <el-button
              type="danger"
              v-if="row.inspectionTime > 1"
              size="mini"
              @click.stop="withdraw(row, 5)"
              >查看</el-button
            >
            <span v-else>-</span>
          </template>

          <template slot="action" slot-scope="scope">
            <!-- 实物检查 -->
            <div class="fx" style="justify-content: flex-end">
              <el-button
                type="danger"
                size="mini"
                :disabled="
                  scope.row.qcTaskStatus == '1' || scope.row.qcTaskStatus == '2'
                "
                v-if="scope.row.qcpointtype != '' && scope.row.momzcwjandhc"
                @click.stop="withdraw(scope, 2)"
                >实物检查(审)</el-button
              >
              <el-button
                type="danger" style="width:100px"
                size="mini"
                :disabled="
                scope.row.qcTaskStatus == '1' || scope.row.qcTaskStatus == '2'"
                v-else
                @click.stop="withdraw(scope, 2)"
                >实物检查</el-button
              >
              <!-- <el-button
                type="danger"
                size="mini"
                :disabled="
                  scope.row.qcTaskStatus == '1' || scope.row.qcTaskStatus == '2'
                "
                @click.stop="withdraw(scope, 2)"
                >{{
                  scope.row.qcpointtype != "" && scope.row.momzcwjandhc
                    ? "实物检查(审)"
                    : "实物检查"
                }}</el-button
              > -->
              <!-- :disabled="scope.row.qcTaskStatus != '1'" -->
              <el-button
                type="danger"
                size="mini"
                :disabled="scope.row.qcTaskStatus == '2'"
                @click.stop="withdraw(scope, 3)"
                >报告出具</el-button
              >
              <el-button
                type="danger"
                size="mini"
                :disabled="scope.row.qcTaskStatus == '2'"
                @click.stop="withdraw(scope, 4)"
                >完成检查</el-button
              >
            </div>
          </template>
        </VTable>
      </div>
    </div>
    <!-- 质检明细 -->
    <div style="padding-bottom: 35px; width: 98%; margin: auto">
      <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-bill">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>质检表单</h4>
        </div>
      </div>
      <!-- 表格主体 -->
      <div class="" v-loading="loading" element-loading-text="加载中...">
        <el-table
          :data="material_detail"
          :border="true"
          height="36vh"
          ref="ELTABLE1"
          :header-cell-style="tableHeaderColor"
          header-row-class-name="table-title"
          stripe
        >
          <el-table-column
            align="center"
            type="index"
            width="50"
            label="序号"
          ></el-table-column>
          <el-table-column
            align="center"
            label="是否归档"
            prop="qcGroupName"
            resizable
          >
            <template slot-scope="{ row }">
              <el-tag
                v-if="row.generateQcReport == '0'"
                type="danger"
                effect="dark"
                >未归档</el-tag
              >
              <el-tag
                v-if="row.generateQcReport == '1'"
                type="success"
                effect="dark"
                >已归档</el-tag
              >
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="表单名称"
            prop="qcFormTemplateName"
            resizable
          ></el-table-column>
          <!-- <el-table-column align="center" label="表单备注" prop="qcResult" resizable >
            </el-table-column> -->
          <el-table-column
            align="center"
            label="录入时间"
            prop="typeInDate"
            resizable
          >
            <template slot-scope="{ row }">
              <span>{{ row.momCreateEdit.createdOn }}</span>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="录入人"
            prop="currentWorker"
            resizable
          >
            <template slot-scope="{ row }">
              <span>{{ row.momCreateEdit.createdBy }}</span>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="更新时间"
            prop="qdtDefaultId"
            resizable
          >
            <template slot-scope="{ row }">
              <span>{{ row.lastChangedOn }}</span>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="更新人"
            prop="qdtDefaultId"
            resizable
          >
            <template slot-scope="{ row }">
              <span>{{ row.momCreateEdit.lastChangedBy }}</span>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="操作"
            prop=""
            width="330"
            resizable
          >
            <template slot-scope="{ row }">
              <el-button size="small" @click="material_change(row, 4)"
                >审批</el-button
              >
              <el-button size="small" @click="material_change(row, 3)"
                >报告查看</el-button
              >
              <el-button size="small" @click="material_change(row, 1)"
                >编辑</el-button
              >
              <el-button size="small" @click="material_change(row, 2)"
                >删除</el-button
              >
            </template>
          </el-table-column>
        </el-table>
        <div
          style="
            width: 100%;
            padding-top: 10px;
            display: flex;
            position: relative;
            justify-content: flex-end;
          "
        >
          <el-pagination
            :total="isPagination2.total"
            :current-page="isPagination2.pageNumber"
            :page-sizes="isPagination2.pageSizeOptions"
            :page-size="isPagination2.pageSize"
            :small="true"
            @size-change="(e) => sizePageSize(e)"
            @current-change="(e) => currentnumber(e)"
            layout="total, sizes, prev, pager, next"
            background
          ></el-pagination>
        </div>
      </div>
    </div>
    </div>
    <!-- 报工弹窗 -->
    <modals
      ref="modal"
      :modal_title="modal_title"
      style="padding-top: 0"
      :disabled="disabled"
      save_title="确 定"
      @cancellation="cancellation"
      top="4vh"
      modal_width="90%"
      @save="saveclick"
    >
      <div>
        <el-form size="small" label-width="80px">
          <div
            :style="{
              width: '100%',
              height: tableHeight2,
              margin: 'auto',
              overflow: 'auto',
            }"
            v-loading="loading"
            element-loading-text="加载中..."
          >
            <div
              class="flex"
              style="
                width: 100%;
                justify-content: space-between;
                border-bottom: 1px solid #cfcdcd;
              "
            >
              <div
                class="bujian_header flex Datatemplate"
                style="
                  border-top: none;
                  border-bottom: none;
                  margin-bottom: 0;
                  flex-wrap: wrap;
                  padding: 0;
                "
              >
                <div>
                  <span>工号：</span>{{ handleRowClickdata.jobnumber || "-" }}
                </div>
                <div>
                  <span>项目名称：</span
                  >{{ handleRowClickdata.projectname || "-" }}
                </div>
                <div>
                  <span>部件图号：</span
                  >{{ handleRowClickdata.partsdrawingnumber || "-" }}
                </div>
                <div>
                  <span>部件名称：</span
                  >{{ handleRowClickdata.partsdrawingname }}
                </div>
                <div>
                  <span>零件图号：</span
                  >{{ handleRowClickdata.componentdrawingnumber || "-" }}
                </div>
                <div>
                  <span>零件名称：</span
                  >{{ handleRowClickdata.componentdrawingname || "-" }}
                </div>
                <div>
                  <span>材质：</span>{{ handleRowClickdata.mrl || "-" }}
                </div>
                <div class="flex">
                  <span>规格：</span>
                  <div v-if="handleRowClickdata.specification">
                    {{
                      handleRowClickdata.specification.length == 1
                        ? "-"
                        : handleRowClickdata.specification
                    }}
                  </div>
                </div>
                <div>
                  <span>长度：</span>{{ handleRowClickdata.len || "-" }}
                </div>
                <div class="flex">
                  <span>工序内容：</span>
                  <div>{{ handleRowClickdata.processcontent || "-" }}</div>
                </div>
              </div>
            </div>
            <!-- 表单创建 -->
            <div
              class="flex"
              style="
                width: 100%;
                justify-content: space-between;
                border-bottom: 1px solid #cfcdcd;
                align-items: center;
              "
            >
              <div
                class="bujian_headers flex"
                style="
                  border-top: none;
                  border-bottom: none;
                  margin-bottom: 0;
                  align-items: center;
                "
              >
                <div style="padding-right: 0">
                  质检类型：<span style="color: red">*</span>
                </div>
                <el-select
                  style="width: 150px"
                  :disabled="modal_title == '编辑质检表单'"
                  filterable
                  v-model="generate_form.qcTaskType"
                  clearable
                  size="mini"
                  placeholder="质检类型"
                >
                  <el-option label="专检" value="2"></el-option>
                  <!-- <el-option label="自检" value="3"></el-option> -->
                  <el-option label="首检" value="4"></el-option>
                  <el-option label="抽检" value="5"></el-option>
                  <!-- <el-option label="互检" value="6"></el-option> -->
                </el-select>
                <div style="padding-left: 20px">
                  表单名称：<span style="color: red">*</span>
                </div>
                <el-select
                  style="width: 200px"
                  @change="qcFormTemplateId_change"
                  :disabled="modal_title == '编辑质检表单'"
                  filterable
                  v-model="generate_form.qcFormTemplateId"
                  clearable
                  size="mini"
                  placeholder="表单名称"
                >
                  <el-option
                    v-for="item in qcFormTemplateNamelist"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                  >
                  </el-option>
                </el-select>
                <!-- <div style="padding-left: 20px">
                检验标准：<span style="color: red">*</span>
              </div>
              <el-select style="width: 180px" disabled filterable
                v-model="generate_form.qcStandardId" clearable size="mini" placeholder="检验标准">
                <el-option v-for="item in qcStandardNameData" :key="item.qcStandardId" :label="item.qcStandardName"
                  :value="item.qcStandardId">
                </el-option>
              </el-select> -->
                <div style="padding-left: 20px">技术要求：</div>
                <el-select
                  style="width: 350px"
                  :disabled="modal_title == '编辑质检表单'"
                  @change="actualStandardNameData_change"
                  multiple
                  filterable
                  v-model="generate_form.actualStandardId"
                  clearable
                  size="mini"
                  placeholder="技术要求"
                >
                  <el-option
                    v-for="item in actualStandardNameData"
                    :key="item.id"
                    :label="item.momLLevelCode"
                    :value="item.id"
                  >
                  </el-option>
                </el-select>
              </div>
              <el-button
                type="danger"
                size="mini"
                v-if="modal_title == '质检表单'"
                :disabled="taskid ? true : false"
                @click.stop="generate_change"
                >生成</el-button
              >
            </div>
            <!-- 人员确认 -->
            <div
              class="flex"
              v-if="taskid"
              style="
                width: 100%;
                justify-content: space-between;
                border-bottom: 1px solid #cfcdcd;
                align-items: center;
              "
            >
              <div
                class="bujian_headers flex"
                style="
                  border-top: none;
                  border-bottom: none;
                  margin-bottom: 0;
                  align-items: center;
                "
              >
                <div style="padding-right: 0">人员选择：</div>
                <el-select
                  style="width: 600px"
                  multiple
                  filterable
                  v-model="personnelselection"
                  clearable
                  size="mini"
                  placeholder="人员选择"
                >
                  <el-option
                    v-for="item in personnelList"
                    :key="item.id"
                    :label="item.label"
                    :value="item.value"
                  >
                  </el-option>
                </el-select>
                <div style="padding-left: 10px">
                  报告出具时间：<span style="color: red">*</span>
                </div>
                <el-date-picker
                  v-model="qcReportingDate"
                  type="datetime"
                  placeholder="选择报告出具时间"
                >
                </el-date-picker>
              </div>
            </div>
            <!-- 数据模版 -->
            <div
              class="flex"
              v-if="taskid"
              style="
                width: 100%;
                justify-content: space-between;
                border-bottom: 1px solid #cfcdcd;
                align-items: center;
              "
            >
              <div
                class="bujian_headers"
                style="border-top: none; border-bottom: none; margin-bottom: 0"
              >
                <div style="padding-right: 0">
                  数据模版：<span style="color: red">*</span>
                </div>
                <el-select
                  style="width: 600px"
                  filterable
                  @change="formtemplatesList_click"
                  v-model="formtemplatesListdata"
                  size="mini"
                  placeholder="数据模版"
                >
                  <el-option
                    v-for="item in formtemplatesList"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  >
                  </el-option>
                </el-select>
              </div>
            </div>
            <div v-if="taskid">
              <div v-loading="loading" element-loading-text="加载中...">
                <el-table
                  :data="Datatemplate_data"
                  highlight-current-row
                  border
                  height="34vh"
                  :header-cell-style="tableHeaderColor"
                  :cell-style="{ padding: '5px 0', 'font-size': '13px' }"
                >
                  <el-table-column
                    align="center"
                    type="index"
                    label="序号"
                    width="50"
                  >
                  </el-table-column>
                  <el-table-column
                    align="center"
                    prop="groupName"
                    label="项次分组"
                  >
                  </el-table-column>
                  <el-table-column align="center" prop="name" label="项次名称">
                  </el-table-column>
                  <!-- <el-table-column
                  align="center"
                  width="120"
                  prop="qcType"
                  label="项次分类"
                >
                  <template slot-scope="{ row }">
                    <span v-if="row.qcType == 1">定性</span>
                    <span v-if="row.qcType == 2">定量</span>
                    <span v-if="row.qcType == 3">自定义</span>
                  </template>
                </el-table-column> -->
                  <!-- <el-table-column
                  align="center"
                  prop="moduleType"
                  width="120"
                  label="控件类型"
                >
                  <template slot-scope="{ row }">
                    <span v-if="row.moduleType == 1">字符串输入框</span>
                    <span v-if="row.moduleType == 2">数字输入框</span>
                    <span v-if="row.moduleType == 3">单选框</span>
                    <span v-if="row.moduleType == 4">多选框</span>
                    <span v-if="row.moduleType == 5">文件上传</span>
                  </template>
                </el-table-column> -->
                  <!-- <el-table-column
                  align="center"
                  prop="itemValue2"
                  label="控件值"
                  width="150"
                >
                </el-table-column> -->
                  <el-table-column
                    align="center"
                    prop="technicalFile"
                    label="技术要求"
                  >
                    <template slot-scope="scope">
                      <div v-if="scope.row.dynamicValue == 1">
                        <el-select
                          v-model="scope.row.technicalFile"
                          filterable
                          clearable
                          @visible-change="dynamicValue_change(scope.row)"
                          style="width: 82%"
                          placeholder="请选择"
                        >
                          <el-option
                            v-for="(items, indexs) in scope.row.defaultValue3"
                            :key="indexs"
                            :label="items"
                            :value="items"
                          ></el-option>
                        </el-select>
                        <span
                          style="cursor: pointer"
                          @click="copy_change(scope.$index)"
                          >复制</span
                        >
                      </div>
                      <div v-else>
                        <el-input
                          style="width: 82%"
                          size="small"
                          type="text"
                          v-model="scope.row.technicalFile"
                          placeholder="请输入"
                        ></el-input>
                        <span
                          style="cursor: pointer"
                          @click="copy_change(scope.$index)"
                          >复制</span
                        >
                      </div>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="notes" label="实测值">
                    <template slot-scope="scope">
                      <div>
                        <!-- 文本输入框 -->
                        <div
                          v-if="
                            scope.row.qcType == 3 && scope.row.moduleType == 1
                          "
                        >
                          <el-input
                            style="width: 80%; margin-right: 10px"
                            size="small"
                            type="text"
                            v-for="(item, index) in scope.row.resultSetsNum"
                            :key="index"
                            v-model="item.value"
                            placeholder="请输入"
                          ></el-input>
                        </div>
                        <div
                          v-if="
                            scope.row.qcType == 2 && scope.row.moduleType == 1
                          "
                        >
                          <el-input
                            style="width: 80%; margin-right: 10px"
                            size="small"
                            type="text"
                            v-for="(item, index) in scope.row.resultSetsNum"
                            :key="index"
                            v-model="item.value"
                            placeholder="请输入"
                          ></el-input>
                        </div>
                        <!-- 数字输入框 没有小数点 -->
                        <div
                          v-if="
                            scope.row.qcType == 3 && scope.row.moduleType == 2
                          "
                        >
                          <!-- <el-input style="width:80px;margin-right:10px"    v-for="(item,index) in scope.row.resultSetsNum" :key="index" oninput="value=value.replace(/[^0-9]/g,'')"  v-model="item.value"  placeholder="请输入"></el-input> -->
                          <el-input
                            style="width: 80%; margin-right: 10px"
                            v-for="(item, index) in scope.row.resultSetsNum"
                            :key="index"
                            type="number"
                            v-model="item.value"
                            placeholder="请输入"
                          ></el-input>
                        </div>
                        <!-- 数字输入框 有数点 -->
                        <div
                          v-if="
                            scope.row.qcType == 2 && scope.row.moduleType == 2
                          "
                        >
                          <el-input
                            style="width: 80%; margin-right: 10px"
                            v-for="(item, index) in scope.row.resultSetsNum"
                            :key="index"
                            type="number"
                            v-model="item.value"
                            placeholder="请输入"
                          ></el-input>
                        </div>
                        <!-- 单选按钮 -->
                        <div
                          v-if="
                            scope.row.moduleType == 3 &&
                            scope.row.itemValue.length > 0
                          "
                        >
                          <el-radio
                            v-model="scope.row.defaultValue"
                            size="mini"
                            :label="item"
                            v-for="(item, index) in scope.row.itemValue"
                            :key="index"
                          ></el-radio>
                        </div>
                        <!-- 多选按钮 -->
                        <div
                          v-if="
                            scope.row.moduleType == 4 &&
                            scope.row.itemValue.length > 0
                          "
                        >
                          <div v-if="scope.row.downBoxDisplay == false">
                            <el-checkbox-group v-model="scope.row.defaultValue">
                              <el-checkbox
                                v-for="(item, index) in scope.row.itemValue"
                                :key="index"
                                :label="item"
                              ></el-checkbox>
                            </el-checkbox-group>
                          </div>
                          <div v-else>
                            <el-select
                              style="width: 100%"
                              multiple
                              v-model="scope.row.defaultValue"
                              clearable
                              size="mini"
                              placeholder="请选择"
                            >
                              <el-option
                                v-for="(item, index) in scope.row.itemValue"
                                :key="index"
                                :label="item"
                                :value="item"
                              ></el-option>
                            </el-select>
                          </div>
                        </div>
                        <!-- 文件上传 multiple  :on-exceed="handleExceed" v-if="scope.row.moduleType==5"-->
                        <div
                          v-if="scope.row.moduleType == 5"
                          @click="uploadclick(scope)"
                        >
                         <div style="width: 100%;display: flex;flex-wrap: wrap;" >
                        <img v-for="(itemimg,insimg) in scope.row.defaultValue" :key="insimg" @click="img_change(itemimg, insimg, 1)" style="width: 40px;height: 50px;cursor: pointer;margin:0 3px 3px 0;" :src="imageUrl+itemimg" alt=""/>
                        <el-upload v-if="scope.row.defaultValue.length <= 9"
                              action
                              :limit="1"
                              ref="rawmateriauploadref"
                              :show-file-list="false"
                              :http-request="UploadImage"
                              :file-list="fileListyuancail"
                            >
                              <el-button size="small"
                                >上传</el-button
                              >
                          </el-upload>
                      </div>
                        </div>
                      </div>
                    </template>
                  </el-table-column>
                  <el-table-column
                    align="center"
                    prop="hasConclusion"
                    label="结论"
                  >
                    <template slot-scope="{ row }">
                      <div v-if="row.hasConclusion == 1">
                        <el-radio
                          v-model="row.conformResult"
                          size="mini"
                          label="合格"
                        ></el-radio>
                        <el-radio
                          v-model="row.conformResult"
                          size="mini"
                          label="不合格"
                        ></el-radio>
                      </div>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="remark" label="备注">
                    <template slot-scope="{ row }">
                      <el-input
                        style="width: 100%"
                        size="small"
                        type="text"
                        v-model="row.remark"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                </el-table>
              </div>
            </div>
            <div v-if="!taskid" style="height: 50vh"></div>
          </div>
        </el-form>
      </div>
    </modals>
    <!-- 派工弹窗 -->
    <modals
      ref="modalpaigong"
      modal_title="派工"
      :disabled="disabled"
      save_title="确 定"
      @cancellation="cancellation"
      top="4vh"
      modal_width="90%"
      @save="saveclick(2)"
    >
      <el-form size="small" label-width="80px">
        <VTable
          :isBorder="true"
          :columns="Dispatchworkcolumns"
          height="64vh"
          :table-data="DispatchworkList"
        >
          <template slot="teamids" slot-scope="{ row }">
            <el-select
              style="width: 100%"
              clearable
              multiple
              filterable
              v-model="row.teamids"
            >
              <el-option
                v-for="item in personnelList"
                :key="item.id"
                :label="item.label"
                :value="item.value"
              >
              </el-option>
            </el-select>
          </template>
        </VTable>
      </el-form>
    </modals>
    <!-- 探伤任务 -->
    <modals
      ref="modaltanshang"
      modal_title="探伤任务"
      :disabled="disabled"
      save_title="确 定"
      @cancellation="cancellation"
      top="4vh"
      modal_width="65%"
      @save="flawdetection"
    >
      <div :style="{ height: tableHeight2, overflow: 'auto' }">
        <el-form size="small" label-width="80px">
          <div
            v-for="(item, index) in flawdetectionList"
            :key="index"
            class="reject"
          >
            <div style="width: 100%">
              <div class="reject_left">
                <div><span>序号：</span> {{ index + 1 }}</div>
                <div><span>工号：</span> {{ item.jobnumber }}</div>
                <div><span>部件图号：</span> {{ item.partsdrawingnumber }}</div>
                <div>
                  <span>零件图号：</span> {{ item.componentdrawingnumber }}
                </div>
                <div>
                  <span>零件名称：</span> {{ item.componentdrawingname }}
                </div>
                <div><span>工序名称：</span> {{ item.processname }}</div>
              </div>
              <div class="reject_left">
                <div><span>工序信息：</span> {{ item.processinfo }}</div>
                <div><span>工序内容：</span> {{ item.processcontent }}</div>
              </div>
              <div class="flex">
                  <div
                class="reject_left"
                style="display: flex; align-items: center;width:40%"
              >
                <div><span>探伤节点：</span></div>
                <div>
                  <el-select
                    style="width: 200px"
                    v-model="item.weldNodeName"
                    filterable
                    size="mini"
                    placeholder="探伤节点"
                    @change="weldNodeName_change(item, index)"
                  >
                    <el-option
                      v-for="(item2, index2) in item.nodeList"
                      :key="index2"
                      :label="item2.name"
                      :value="item2.nodename"
                    ></el-option>
                  </el-select>
                </div>
              </div>
              <div
                class="reject_left"
                style="display: flex; align-items: center;width:40%"
              >
                <div><span>探伤比例：</span></div>
                <el-select
                  style="width: 200px"
                  v-model="item.samplingProportion"
                  clearable
                  filterable
                  size="mini"
                  placeholder="探伤比例"
                >
                  <el-option
                    v-for="(item3, index3) in item.samplingProportionlist"
                    :key="index3"
                    :label="item3"
                    :value="item3"
                  ></el-option>
                </el-select>
              </div>
              </div>
            </div>
          </div>
        </el-form>
      </div>
    </modals>
    <!-- 图片预览弹窗 -->
    <el-dialog
      title="预览"
      top="4vh"
      center
      :visible.sync="image_Preview"
      width="40%"
      :close-on-click-modal="true"
      :show-close="false"
    >
      <el-image
        style="width: auto; height: auto"
        :src="imgUrl"
        :preview-src-list="srcList"
      >
      </el-image>
    </el-dialog>

    <!-- 实物检查 -->
    <el-dialog
      title="实物检查"
      top="4vh"
      center
      :visible.sync="reject"
      width="45%"
      :before-close="cancellation"
      :close-on-click-modal="false"
      :show-close="false"
    >
      <div v-for="(item, index) in reject_data" :key="index" class="reject">
        <div style="width: 100%">
          <div class="reject_left">
            <div>工号：{{ handleRowClickdata.jobnumber }}</div>
            <div>部件图号：{{ handleRowClickdata.partsdrawingnumber }}</div>
            <div>零件图号：{{ handleRowClickdata.componentdrawingnumber }}</div>
          </div>
          <div class="reject_left">
            <div>报检次数：{{ handleRowClickdata.inspectionTime || "0" }}</div>
            <div>零件名称：{{ handleRowClickdata.componentdrawingname }}</div>
            <div>工序内容：{{ handleRowClickdata.processcontent }}</div>
          </div>
          <div class="reject_left">
            <div>
              报检备注：{{ handleRowClickdata.inspectionRemark || "-" }}
            </div>
          </div>
          <div class="reject_left" style="display: flex; align-items: center">
            备注：<el-input
              style="width: 90%"
              type="textarea"
              v-model="item.rejectReason"
              clearable
              placeholder="备注"
              size="mini"
            ></el-input>
          </div>
          <div class="reject_left" style="display: flex">
            图片上传：
            <div v-if="item.srcList.length > 0" style="display: flex">
              <div
                v-for="(items, indexs) in item.srcList"
                :key="indexs"
                style="position: relative; display: flex; align-items: center"
              >
                <el-image
                  style="
                    width: 80px;
                    height: 100px;
                    display: flex;
                    margin-right: 10px;
                  "
                  :src="items"
                  :preview-src-list="item.srcList"
                >
                </el-image>
                <div
                  style="
                    position: absolute;
                    right: 2px;
                    top: -10px;
                    background-color: #fff;
                    border-radius: 50%;
                    height: 16px;
                    width: 16px;
                    display: flex;
                    align-items: center;
                    justify-content: center;
                  "
                  @click="rejectimg_change(item, index, 2, indexs)"
                >
                  <i class="el-icon-circle-close"></i>
                </div>
              </div>
            </div>
            <div
              v-if="item.srcList.length < 5"
              @click="itemindex_change(index)"
            >
              <el-upload
                action
                :limit="1"
                :show-file-list="false"
                :http-request="reject_UploadImage"
                :file-list="fileList"
              >
                <el-button size="small"
                  ><i class="el-icon-plus"></i>上传</el-button
                >
              </el-upload>
            </div>
            <!-- <div v-else>
              <el-button size="small" @click="rejectimg_change(item, index, 1)">预览</el-button>
              <el-button size="small" @click="rejectimg_change(item, index, 2)">删除</el-button>
            </div> -->
          </div>
        </div>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button type="primary" size="mini" @click="cancellation"
          >取消</el-button
        >
        <el-button type="primary" size="mini" @click="physicalInspection_save"
          >合格</el-button
        >
        <el-button
          type="danger"
          style="background-color: #f56c6c; border-color: #f56c6c"
          size="mini"
          @click="reject_save"
          >驳回</el-button
        >
      </span>
    </el-dialog>
    <!-- 查看驳回原因 -->
    <el-dialog
      title="查看驳回原因"
      top="4vh"
      center
      :visible.sync="Reasonforrejection"
      width="95%"
      :before-close="cancellation"
      :close-on-click-modal="false"
      :show-close="true"
    >
      <el-table
        :data="ReasonforrejectionList"
        :header-cell-style="tableHeaderColor"
        :border="true"
        height="72vh"
      >
        <el-table-column
          align="center"
          type="index"
          width="55"
          label="序号"
        ></el-table-column>
        <el-table-column
          align="center"
          label="驳回次数"
          width="140"
          prop="inspectionTime"
          resizable
        ></el-table-column>
        <el-table-column
          align="center"
          label="驳回原因"
          prop="rejectReason"
          resizable
        >
          <template slot-scope="{ row }">{{
            row.rejectReason || "-"
          }}</template>
        </el-table-column>
        <el-table-column
          align="center"
          label="驳回时间"
          show-overflow-tooltip
          prop="create_date"
          resizable
        ></el-table-column>
        <el-table-column
          align="center"
          label="是否撤回"
          width="140"
          prop="momiswithdraw"
          resizable
        >
          <template slot-scope="{ row }">
            <el-tag
              v-if="row.momiswithdraw == '0' || row.momiswithdraw == null"
              type="danger"
              effect="dark"
              >否</el-tag
            >
            <el-tag v-if="row.momiswithdraw == '1'" type="success" effect="dark"
              >是</el-tag
            >
          </template>
        </el-table-column>
        <el-table-column
          align="center"
          label="驳回图片"
          width="440"
          prop="attachmentId"
          resizable
        >
          <template slot-scope="{ row }">
            <div class="flex" style="justify-content: center">
              <div style="margin-right: 10px">
                <el-button
                  type="danger"
                  v-if="row.show == true"
                  :disabled="row.momiswithdraw == '1'"
                  size="mini"
                  @click.stop="Reasonforrejec_images(row, 1)"
                  >撤回</el-button
                >
              </div>
              <div v-if="row.srcList.length > 0" style="display: flex">
                <div
                  v-for="(items, indexs) in row.srcList"
                  :key="indexs"
                  style="position: relative; display: flex; align-items: center"
                >
                  <el-image
                    style="
                      width: 50px;
                      height: 60px;
                      display: flex;
                      margin-right: 10px;
                    "
                    :src="items"
                    :preview-src-list="row.srcList"
                  >
                  </el-image>
                </div>
              </div>
            </div>
            <!-- <el-button type="danger" v-if='row.show == true' :disabled="row.momiswithdraw == '1'" size="mini"
              @click.stop="Reasonforrejec_images(row, 1)">撤回</el-button>
            <el-button type="danger" :disabled="!row.attachmentId" size="mini"
              @click.stop="Reasonforrejec_images(row, 2)">预览</el-button> -->
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>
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
      chaifencount: 1, //拆分数量
     imageUrl :"http://" + location.host + "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/",
      flawdetectionList: [], //探伤任务弹窗数据
      flawdetectioncolumns: [
        {
          label: "工号",
          prop: "jobnumber",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "partsdrawingnumber",
          align: "center",
        },
        {
          label: "零件图号",
          prop: "componentdrawingnumber",
          align: "center",
        },
        {
          label: "零件名称",
          prop: "componentdrawingname",
          align: "center",
        },

        {
          label: "工序名称",
          prop: "processname",
          align: "center",
        },
        {
          label: "工序信息",
          prop: "processinfo",
          align: "center",
        },
        {
          label: "工序内容",
          prop: "processcontent",
          width: "300",
          align: "center",
        },
      ],
      ReasonforrejectionList: [], //驳回原因数据
      Reasonforrejection: false, //驳回原因弹窗
      physicalInspection: false, //实物检查弹窗
      checkRemark: "", //实物检查备注
      images_index: "", //驳回列表获取的下标
      reject: false, //驳回弹窗
      reject_data: [], //驳回弹窗列表
      fileList: [],

      imgUrl: "", //图片预览的路径
      srcList: [], //图片预览的数据数组
      upload_index: "", //上传图片点击的当前行
      image_Preview: false, //预览图片弹窗
      fileListyuancail: [],

      queryTeamUserList: [], //检查人下拉数据
      modal_title: "质检表单",
      showAll: true, //收起/展开图标
      taskid: "", //生成的任务id
      formtemplatesListdata: "", //数据模版选择的ID
      sessionId: "", //系统当前用户ID
      personnelselection: [], //报工弹窗已选人员数据
      formtemplatesList: [], //表单模版下拉数据
      personnelList: [], //选择人员下拉数据
      Datatemplate_data: [],
      datevalue: "", //选择日期的值
      datevalue2: "", //选择报工录入日期的值
      qcReportingDate: "", //报告出具时间
      pageSize: "100", //人员选择分页
      // 质检表单
      handleRowClickdata: {}, //主列表行点击数据
      id: "", //修改的ID
      selection: [], //检验标准列表默认选中的数据
      qcFormTemplateId: "", //主表模版ID
      actualStandardNameData: [], //技术要求下拉数据
      tableHeight: "",
      tableHeight2: "", //弹窗高度
      // 生成的表单参数
      generate_form: {
        actualStandardName: "", //技术要求名称
        actualStandardId: [], //技术要求id
        dispatchOrderId: "", //派工单ID
        qcTaskType: "2", //类型
        qcFormTemplateId: "", //表单ID
        qcStandardId: "", //检验标准ID
      },
      // 组列表筛选条件
      queryVo: {
        physicalcheckuser: "",
        searchType: 3,
        jobnumber: "", //工号
        partsdrawingnumber: "", //部件图号
        componentdrawingnumber: "", //零件图号
        qcTaskStatus: ["0"], //状态 任务状态(任务状态-0:待质检,1:质检中,2:已完检
        processname: "", //工序名称
      },
      qcStandardNameData: [], //检验标准下拉数据
      qcFormTemplateNamelist: [], //表单名称下拉数据
      declarantTime: [], //报检日期开始 结束
      declarantTime2: [], //录入报工日期开始 结束
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "是否跳序",
          align: "center",
          width: "100",
          slot: "momby5",
        },
        {
          label: "状态",
          align: "center",
          width: "100",
          slot: "qcTaskStatus",
        },

        {
          label: "工号",
          width: "120",
          prop: "jobnumber",
          align: "center",
        },
        {
          label: "部件图号",
          width: "120",
          prop: "partsdrawingnumber",
          align: "center",
        },
        {
          label: "零件图号",
          width: "120",
          prop: "componentdrawingnumber",
          align: "center",
        },
        {
          label: "零件名称",
          width: "200",
          prop: "componentdrawingname",
          align: "center",
        },
        {
          label: "焊缝编号",
          width: "120",
          prop: "weldNo",
          align: "center",
        },
        {
          label: "工序名称",
          width: "120",
          prop: "processname",
          align: "center",
        },
        {
          label: "工序信息",
          width: "140",
          prop: "processinfo",
          align: "center",
        },
        {
          label: "工序内容",
          width: "200",
          prop: "processcontent",
          align: "center",
        },

        {
          label: "报检次数",
          width: "100",
          prop: "inspectionTime",
          align: "center",
        },
        {
          label: "报检人",
          width: "100",
          prop: "momby2",
          align: "center",
        },
         {
          label: "报检人电话",
          width: "120",
          prop: "mobilephone",
          align: "center",
        },
        {
          label: "报检时间",
          sortable: true,
          width: "160",
          prop: "inspectiondate",
          align: "center",
        },
        {
          label: "驳回原因",
          width: "100",
          slot: "rejectReason",
          align: "center",
        },
        {
          label: "WPS号",
          width: "100",
          prop: "momzcwjandhc",
          align: "center",
        },
        {
          label: "控制点",
          width: "100",
          slot: "qcpointtype",
          align: "center",
        },
        // qualityinspectors
        {
          label: "检査人员",
          width: "100",
          prop: "physicalcheckuser",
          align: "center",
        },
        {
          label: "检查时间",
          sortable: true,
          width: "160",
          prop: "physicalchecktime",
          align: "center",
        },
        {
          label: "检查备注",
          width: "140",
          prop: "checkRemark",
          align: "center",
        },

        {
          label: "材质",
          width: "100",
          prop: "mrl",
          align: "center",
        },
        {
          label: "规格",
          width: "100",
          slot: "specification",
          align: "center",
        },
        {
          label: "长度",
          width: "100",
          prop: "len",
          align: "center",
        },

        {
          label: "项目名称",
          width: "150",
          prop: "projectname",
          align: "center",
        },
        {
          label: "部件名称",
          width: "120",
          prop: "partsdrawingname",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: "310px",
          fixed: "right",
          align: "center",
        },
      ],
      // 派工弹窗列表数据
      DispatchworkList: [],
      Dispatchworkcolumns: [
        {
          label: "执行人员",
          width: "170",
          slot: "teamids",
          align: "center",
        },
        {
          label: "工号",
          width: "100",
          prop: "jobnumber",
          align: "center",
        },
        {
          label: "项目名称",
          width: "120",
          prop: "projectname",
          align: "center",
        },
        {
          label: "部件图号",
          width: "120",
          prop: "partsdrawingnumber",
          align: "center",
        },
        {
          label: "部件名称",
          width: "120",
          prop: "partsdrawingname",
          align: "center",
        },
        {
          label: "零件图号",
          width: "120",
          prop: "componentdrawingnumber",
          align: "center",
        },
        {
          label: "零件名称",
          width: "160",
          prop: "componentdrawingname",
          align: "center",
        },
        {
          label: "材质",
          prop: "mrl",
          align: "center",
        },
        {
          label: "规格",
          slot: "specification",
          align: "center",
        },
        {
          label: "长度",
          prop: "len",
          align: "center",
        },
        {
          label: "工序信息",
          prop: "processinfo",
          align: "center",
        },
      ],
      employeenamedata: "", //当前登录人信息数据
      material_detail: [], //明细数据列表
      disabled: false, //按钮禁用
      loading: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 50,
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
        this.tableHeight = window.innerHeight - 400 + "px";
        this.tableHeight2 = window.innerHeight - 240 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 400 + "px";
    this.tableHeight2 = window.innerHeight - 240 + "px";
    this.loadData(); //获取主页面数据
    this.get_users(); //获取用户数据
    this.get_currentuser(); //获取当前用户
    this.get_actualStandardName(); //技术要求下拉数据
    this.getDefaultLoginPersonAndTeam();
  },
  methods: {
    // 探伤任务选择探伤节点
    weldNodeName_change(item, index) {
      item.samplingProportion = "";
      item.nodeList.forEach((items, indexs) => {
        if (item.weldNodeName == items.nodename) {
          item.samplingProportionlist = items.detectionratio;
        }
      });
    },
    // 探伤任务弹窗确定按钮
    flawdetection() {
      if (this.flawdetectionList.length == 0) {
        this.$message.error({ message: "暂无可操作的数据！" });
        return;
      }
      let datas = [];
      for (let index = 0; index < this.flawdetectionList.length; index++) {
        const item = this.flawdetectionList[index];
        if (!item.weldNodeName) {
          this.$message.error({
            message: "请选择第" + (index + 1) + "条数据的探伤节点",
          });
          return;
        }
        if (!item.samplingProportion) {
          this.$message.error({
            message: "请选择第" + (index + 1) + "条数据的探伤比例",
          });
          return;
        }
        datas.push({
          weldDetailId: item.weldDetailId,
          weldNodeName: item.weldNodeName,
          samplingProportion: item.samplingProportion,
        });
      }
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/generateWeldQcTask", datas)
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$refs.modaltanshang.handchange(false);
              this.$message({ type: "success", message: "生成质检任务成功!" });
              setTimeout(() => {
                this.loadData(1)
              }, 300);
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "生成质检任务失败",
              });
            }
          }
        });
    },
    // 复制技术文件给实测值
    copy_change(index) {
      if (!this.Datatemplate_data[index].technicalFile) {
        this.$message.error({ message: "请先维护数据再点击复制" });
        return;
      } else {
        this.Datatemplate_data[index].resultSetsNum[0].value =
          this.Datatemplate_data[index].technicalFile;
        this.$message.success({ message: "复制成功" });
      }
    },
    // 根据当前登录人
    getDefaultLoginPersonAndTeam() {
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/bendReporting/bendReportingForWork/getDefaultLoginPersonAndTeam"
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                this.getqueryTeamUserList(res.data.data[0].id); //查询检查人下拉数据
              }
            } else {
              this.$message({ type: "error", message: res.data.info });
            }
          }
        });
    },
    // 触发动态表单的时候
    dynamicValue_change(e) {
      let defaultValueArr = [];
      if (e.name) {
        for (let i = 0; i < e.defaultValues.length; i++) {
          let item = e.defaultValues[i];
          for (const key in item) {
            if (item.hasOwnProperty(key)) {
              if (e.name && e.name == key) {
                defaultValueArr.push(item[key]);
              }
            }
          }
        }
      }
      if (e.referenceNames) {
        let arrlist = [];
        let referenceNames = e.referenceNames.split(",");
        this.Datatemplate_data.forEach((items) => {
          referenceNames.forEach((item3) => {
            if (item3 == items.name) {
              for (let i = 0; i < items.defaultValues.length; i++) {
                let item2 = items.defaultValues[i];
                for (const key in item2) {
                  if (item2.hasOwnProperty(key)) {
                    if (
                      items.technicalFile &&
                      items.technicalFile == item2[key]
                    ) {
                      arrlist.push(item2);
                    }
                  }
                }
              }
            }
          });
        });
        for (let i = 0; i < arrlist.length; i++) {
          let item2 = arrlist[i];
          for (const key in item2) {
            if (item2.hasOwnProperty(key)) {
              if (e.name && e.name == key) {
                defaultValueArr.push(item2[key]);
              }
            }
          }
        }
      }
      if (defaultValueArr.length > 0) {
        e.defaultValue3 = Array.from(new Set(defaultValueArr));
      }
    },
    // 撤回驳回原因
    withdrawRejectInspection(row) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/withdrawRejectInspection", {
          orderid: row.orderid,
          id: row.id,
          orderdetailid: this.handleRowClickdata.detailid,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message({ type: "success", message: "撤回成功！" });
              setTimeout(() => {
                this.queryRejectInspectionList();
              }, 200);
            } else {
              this.$message({ type: "error", message: res.data.info });
            }
          }
        });
    },
    // 查询驳回原因列表
    queryRejectInspectionList() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryRejectInspectionList", {
          orderid: this.handleRowClickdata.id,
          orderdetailid: this.handleRowClickdata.detailid,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                let imageUrl =
                  "http://" +
                  location.host +
                  "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/";
                res.data.data.forEach((item, index) => {
                  item.srcList = [];
                  item.attachmentId = item.attachmentId
                    ? item.attachmentId.split(",")
                    : [];
                  if (res.data.data.length - 1 == index) {
                    item.show = true;
                  }
                });
                res.data.data.forEach((item1) => {
                  item1.attachmentId.forEach((item2) => {
                    item1.srcList.push(imageUrl + item2);
                  });
                });
              }
              this.ReasonforrejectionList = res.data.data;
            } else {
              this.$message({ type: "error", message: res.data.info });
            }
          }
        });
    },
    // 驳回原因弹窗按钮操作  1撤回 2预览图片
    Reasonforrejec_images(row, type) {
      if (type == 1) {
        this.$confirm("确定要撤回吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            this.withdrawRejectInspection(row);
          })
          .catch(() => {});
      } else {
        this.imgUrl = "";
        this.srcList = [];
        const imageUrl =
          "http://" +
          location.host +
          "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
          row.attachmentId;
        this.imgUrl = imageUrl;
        this.srcList.push(imageUrl);
        this.image_Preview = true;
      }
    },
    // 图片操作事件 1预览  2删除
    rejectimg_change(item, index, type, indexs) {
      if (type == 1) {
        this.imgUrl = "";
        this.srcList = [];
        const imageUrl =
          "http://" +
          location.host +
          "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
          item.attachmentId;
        this.imgUrl = imageUrl;
        this.srcList.push(imageUrl);
        this.image_Preview = true;
      } else {
        let loadingInstance = this.$Loading.service();
        this.$http
          .delete(
            "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
              item.attachmentId[indexs]
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res) {
              this.reject_data[index].attachmentId.splice(indexs, 1);
              this.reject_data[index].srcList.splice(indexs, 1);
            } else {
              this.$message.error({ message: "文件删除失败" });
            }
          });
      }
    },
    // 上传图片 请求后台接口
    async rejectuploadimg(file) {
      let that = this;
      that.$Loading.service();
      const formData = new FormData();
      formData.append("files", file.file);
      axios
        .post(
          "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload",
          formData,
          {
            headers: {
              //头部参数
              "Content-Type": "multipart/form-data",
              // header('Access-Control-Allow-Origin:*')
            },
          }
        )
        .then(function (res) {
          //请求成功
          let loadingInstance = that.$Loading.service();
          that.$nextTick(() => {
            loadingInstance.close();
          });
          that.fileList = []; //清空数据
          // that.$refs.rawmateriauploadref.clearFiles();
          if (res.status == 200) {
            const imageUrl =
              "http://" +
              location.host +
              "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
              res.data;
            that.imgUrl = imageUrl;
            that.reject_data[that.images_index].srcList.push(imageUrl);
            that.reject_data[that.images_index].attachmentId.push(res.data);
            that.$message({ message: "文件上传成功！", type: "success" });
          }
        })
        .catch(function (err) {
          that.$message({ message: "文件上传失败！", type: "error" });
          let loadingInstance = that.$Loading.service();
          that.$nextTick(() => {
            loadingInstance.close();
          });
          that.fileList = []; //清空数据
        });
    },
    //上传图片按钮
    reject_UploadImage(file) {
      let name = file.file.name.split(".");
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["jpg", "png", "jpeg", "tiff"].some(
        (item) => item === types
      );
      if (!fileType) {
        this.$message.error("格式错误！请重新选择jpg,png,jpeg,tiff格式的图片");
        this.fileList = []; //清空数据
        return;
      }
      this.rejectuploadimg(file);
    },
    // 驳回上传图片的时候获取下标
    itemindex_change(index) {
      this.images_index = index;
    },
    // 查询检查人下拉数据  id是传过来的用户ID
    getqueryTeamUserList(id) {
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryTeamUserList", {})
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.queryTeamUserList = res.data.data || [];
              if (this.queryTeamUserList.length > 0) {
                this.queryTeamUserList.forEach((item) => {
                  if (item.userid == id) {
                    this.employeenamedata = item;
                  }
                });
              }
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "查询检查人数据失败",
              });
            }
          }
        });
    },
    // 执行驳回操作
    rejectInspectionApplication(reject_data) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/Material/rejectInspectionApplication",
          reject_data
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.cancellation();
              this.$message({ type: "success", message: "驳回成功" });
              setTimeout(() => {
                this.loadData();
              }, 500);
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "驳回失败",
              });
            }
          }
        });
    },
    // 确定驳回按钮
    reject_save() {
      if (this.reject_data.length == 0) {
        this.$message({ type: "error", message: "暂无可驳回的数据" });
      }
      let reject_data = [];
      this.reject_data.forEach((item) => {
        reject_data.push({
          attachmentId: item.attachmentId.join(","),
          orderdetailid: this.handleRowClickdata.detailid,
          orderid: item.orderid,
          processinfo: item.processinfo,
          rejectReason: item.rejectReason,
          inspectionTime: item.inspectionTime,
          jobnumber: item.jobnumber,
          componentdrawingnumber: item.componentdrawingnumber,
          partsdrawingnumber: item.partsdrawingnumber,
        });
      });
      if (reject_data[0].rejectReason == "") {
        this.$message({ type: "error", message: "驳回请输入备注！" });
        return;
      }
      this.$confirm("确定要驳回吗?", "温馨提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          this.rejectInspectionApplication(reject_data);
        })
        .catch(() => {});
    },
    //  实物检查弹窗确定
    physicalInspection_save() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/physicalInspection", {
          detailid: this.handleRowClickdata.detailid,
          id: this.handleRowClickdata.id,
          checkRemark: this.reject_data[0].rejectReason,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.cancellation();
              this.$message({ type: "success", message: "操作成功" });
              setTimeout(() => {
                this.loadData();
              }, 500);
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "操作失败",
              });
            }
          }
        });
    },
    // 选择技术要求的事件
    actualStandardNameData_change(e) {
      this.getactualStandardName();
    },
    getactualStandardName() {
      let arr = [];
      this.generate_form.actualStandardId.forEach((item1) => {
        this.actualStandardNameData.forEach((item) => {
          if (item1 == item.id) {
            arr.push(item.momLLevelCode);
          }
        });
      });
      this.generate_form.actualStandardName = arr;
    },
    // 根据质检类型，表单名称，检验标准生成
    generate_change() {
      if (!this.generate_form.qcTaskType) {
        this.$message.error({ message: "请选择质检类型" });
        return;
      }
      if (!this.generate_form.qcFormTemplateId) {
        this.$message.error({ message: "请选择质检表单名称" });
        return;
      }
      if (!this.generate_form.qcStandardId) {
        this.$message.error({ message: "请选择当前表单未配置检验标准" });
        return;
      }
      this.getactualStandardName();
      let datas = {
        dispatchOrderId: this.generate_form.dispatchOrderId,
        qcTaskType: this.generate_form.qcTaskType,
        qcFormTemplateId: this.generate_form.qcFormTemplateId,
        qcStandardId: this.generate_form.qcStandardId,
        actualStandardId: this.generate_form.actualStandardId.join(","),
        actualStandardName: this.generate_form.actualStandardName.join(","),
      };
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/createWeldQcTask",
          datas
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status != 500) {
            this.taskid = res.data;
            this.$message({ type: "success", message: "生成成功!" });
            this.get_formtemplates();
          }
        });
    },
    // 删除接口
    delete_fun(id) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/batchdeleteandsave",
          { ids: [id] }
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status != 500) {
            this.$message({ type: "success", message: "删除成功!" });
            this.get_queryQcGroupItemdetail();
          }
        });
    },
    // 撤回接口
    withdraw_fun(id) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/typeIn/withdraw",
          [id]
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status != 500) {
            setTimeout(() => {
              this.delete_fun(id);
            }, 100);
          }
        });
    },
    // 获取表单模版详情数据
    queryQcFormTempldateById(row) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .get(
          "api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcFormTempldateById/" +
            row.qcFormTemplateId
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.reportUrl) {
              let datas =
                "&GH=" +
                row.jobNumber +
                "&BH=" +
                row.partDrawingNumber +
                "&LH=" +
                row.pDrawingNumber +
                "&GXXH=" +
                this.selectData[0].processinfo;

              window.open(res.data.reportUrl + datas);
            } else {
              this.$message({
                message: "请先维护表单模版的报告地址！",
                type: "error",
              });
            }
          }
        });
    },
    // 表单明细点击操作事件 1编辑  2删除 3报告查看 4审批
    material_change(row, type) {
      if (type == 1) {
        this.modal_title = "编辑质检表单";
        this.generate_form.dispatchOrderId =
          row.dispatchOrderId.dispatchOrderId; //给生成的表单参数派工单ID赋值
        this.generate_form.qcTaskType = row.qcTaskType; // 类型
        this.generate_form.qcFormTemplateId = row.qcFormTemplateId; //表单名称id
        this.generate_form.qcStandardId = row.qcStandardId; //检验标准id
        this.generate_form.actualStandardId = row.actualStandardId
          ? row.actualStandardId.split(",")
          : []; //技术要求id
        this.generate_form.actualStandardName = row.actualStandardName
          ? row.actualStandardName.split(",")
          : []; //技术要求
        this.taskid = row.id; //任务id
        this.formtemplatesListdata = row.qdtDefaultId;
        this.$refs.modal.handchange(true);
        this.get_qcFormTemplateName();
        this.get_qcStandardName(row.qcFormTemplateId);
        this.get_qcreportrecordpage_frm(row.id);
        setTimeout(() => {
          this.get_formtemplates();
        }, 100);
        setTimeout(() => {
          this.get_Data_template_detail2(row.id);
        }, 300);
      } else if (type == 2) {
        this.$confirm("此操作将永久删除该数据, 是否继续?", "提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            this.withdraw_fun(row.id);
          })
          .catch(() => {});
      } else if (type == 3) {
        this.queryQcFormTempldateById(row);
      } else {
        this.$confirm("确定要提交审批吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            let loadingInstance = this.$Loading.service();
            this.$http
              .post("/api/dgmompt/dgmomgl/v1.0/Material/addQcTaskApproval", {
                id: row.id,
              })
              .then((res) => {
                this.$nextTick(() => {
                  loadingInstance.close();
                });
                if (res.status == 200) {
                  if (res.data.status == 200) {
                    this.$message({
                      type: "success",
                      message: "提交审核成功!",
                    });
                  } else {
                    this.$message({
                      type: "error",
                      message: res.data.info || "提交审核失败",
                    });
                  }
                }
              });
          })
          .catch(() => {});
      }
    },
    // 图片操作事件 1预览  2删除
    img_change(id, index, type) {
      if (type == 1) {
        this.imgUrl = "";
        this.srcList = [];
        const imageUrl =
          "http://" +
          location.host +
          "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
          id;
        this.imgUrl = imageUrl;
        this.srcList.push(imageUrl);
        this.image_Preview = true;
      } else {
        let loadingInstance = this.$Loading.service();
        this.$http
          .delete("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" + id)
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res) {
              this.Datatemplate_data[this.upload_index].defaultValue.splice(
                index,
                1
              );
              this.$message.success({ message: "文件删除成功" });
            } else {
              this.$message.error({ message: "文件删除失败" });
            }
          });
      }
    },
    // 上传图片 请求后台接口
    async uploadimg(file) {
      let that = this;
      that.$Loading.service();
      const formData = new FormData();
      formData.append("files", file.file);
      axios
        .post(
          "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload",
          formData,
          {
            headers: {
              //头部参数
              "Content-Type": "multipart/form-data",
              // header('Access-Control-Allow-Origin:*')
            },
          }
        )
        .then(function (res) {
          //请求成功
          let loadingInstance = that.$Loading.service();
          that.$nextTick(() => {
            loadingInstance.close();
          });
          that.fileListyuancail = []; //清空数据
          that.$refs.rawmateriauploadref.clearFiles();
          if (res.status == 200) {
            that.Datatemplate_data[that.upload_index].defaultValue.push(
              res.data
            );
            that.$message({ message: "文件上传成功！", type: "success" });
          }
        })
        .catch(function (err) {
          that.$message({ message: "文件上传失败！", type: "error" });
          let loadingInstance = that.$Loading.service();
          that.$nextTick(() => {
            loadingInstance.close();
          });
          that.fileListyuancail = []; //清空数据
          that.$refs.rawmateriauploadref.clearFiles();
        });
    },
    //上传图片按钮
    UploadImage(file) {
      let name = file.file.name.split(".");
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["jpg", "png", "jpeg", "tiff"].some(
        (item) => item === types
      );
      if (!fileType) {
        this.$message.error("格式错误！请重新选择png,jpg,jpeg,tiff格式的图片");
        this.fileListyuancail = []; //清空数据
        return;
      }
      this.uploadimg(file);
    },
    // 选择文件的时候获取当前行的数据  index
    uploadclick(e) {
      this.upload_index = e.$index;
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 检查报工弹窗 新增表单按钮
    Formaddition() {},
    // 选择筛选日期
    dateclick_change(e) {
      if (e) {
        this.declarantTime = [
          util.datachange2(e[0]) + " " + "00:00:00",
          util.datachange2(e[1]) + " " + "23:59:59",
        ];
      } else {
        this.declarantTime = [];
      }
      this.loadData();
    },
    // 选择报工录入筛选日期
    dateclick_change2(e) {
      if (e) {
        this.declarantTime2 = [
          util.datachange2(e[0]) + " " + "00:00:00",
          util.datachange2(e[1]) + " " + "23:59:59",
        ];
      } else {
        this.declarantTime2 = [];
      }
      this.loadData();
    },
    // 选择表单后查询检验标准
    qcFormTemplateId_change(id) {
      this.generate_form.qcStandardId = "";
      this.taskid = "";
      this.qcStandardNameData = [];
      if (id) {
        this.get_qcStandardName(id);
      }
    },
    // 获取技术要求下拉数据
    get_actualStandardName() {
      let data = {
        datalist: [
          // { name: 'MomLevelSort', value: 1, Lbracket: "(", relation: 2, relation: 2 },
          // { name: 'MomLevelSort', value: 2, Rbracket: ")", relation: 0 }
        ],
        IsUsePagination: false,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter",
          this.$axiosdata(data)
        )
        .then((res) => {
          if (res.status == 200) {
            this.actualStandardNameData = res.data.returnValue.result || [];
          }
        });
    },
    // 获取检验标准数据
    get_qcStandardName(id) {
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcFormTempldateById/" +
            id
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data) {
              let qcStandardNameData = [];
              res.data.qcStandardMains.forEach((item) => {
                if (item.qtQsDetails && item.qtQsDetails.length > 0) {
                  qcStandardNameData = qcStandardNameData.concat(
                    item.qtQsDetails
                  );
                }
              });
              if (qcStandardNameData.length > 0) {
                this.generate_form.qcStandardId =
                  qcStandardNameData[0].qcStandardId;
              }
              this.qcStandardNameData = qcStandardNameData;
            } else {
              this.qcStandardNameData = [];
            }
          }
        });
    },
    // 弹窗取消
    cancellation() {
      this.$refs.modaltanshang.handchange(false);

      this.qcFormTemplateNamelist = [];
      this.Reasonforrejection = false;
      this.ReasonforrejectionList = [];
      this.physicalInspection = false;
      this.checkRemark = "";

      this.reject = false;
      this.reject_data = [];
      this.taskid = ""; //清空任务id
      this.generate_form = util.resetForm(this.generate_form);
      this.generate_form.qcTaskType = "2";
      this.formtemplatesList = []; //清空数据模版下拉数据

      this.personnelselection = []; //清空报工弹窗选择人员的列表
      this.DispatchworkList = []; //清空弹窗派工列表
      this.formtemplatesListdata = ""; //清空报工弹窗选择的表单ID
      this.Datatemplate_data = []; //清空报工弹窗的表单明细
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
          this.$http
            .post(
              "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcDispatch",
              datas
            )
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
        if (this.taskid == "") {
          this.$message({ type: "error", message: "请先点击生成按钮!" });
          return;
        }
        // if (this.personnelselection.length == 0) {
        //   this.$message({ type: "error", message: "请选择人员！" });
        //   return;
        // }
        if (!this.qcReportingDate) {
          this.$message({ type: "error", message: "请选择报告出具时间！" });
          return;
        }
        if (!this.formtemplatesListdata) {
          this.$message({ type: "error", message: "请选择数据模版！" });
          return;
        }
        this.getactualStandardName();
        let datas = {
          id: this.taskid, //普通质检任务
          reportWorkerIds: this.personnelselection, //报工人Id(多个用逗号隔开)
          qdtDefaultId: this.formtemplatesListdata, //数据模版ID
          actualStandardName: this.generate_form.actualStandardName.join(","), //技术标准名称
          actualStandardId: this.generate_form.actualStandardId.join(","), //技术标准id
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
                            "条数据实测值第" +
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
                          "条数据实测值第" +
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
            //   item.defaultValue2 = item.resultSetsNum;
            let arrData = [];
            item.resultSetsNum.forEach((it) => {
              arrData.push(it.value);
            });
            item.defaultValue2 = arrData;
          }

          datas.qcTypeInResults.push({
            // hasConclusion: item.hasConclusion,
            conformResult: item.conformResult,
            id: "", //数据ID 不传值可选
            qcRelationId: this.taskid, //普通质检ID,探伤片位ID 不传值可选
            remark: item.remark,
            technicalFile: item.technicalFile,
            qdtDefaultId: item.qdtDefaultId,
            qcGroupName: item.groupName, //项次分组名称
            qcItemName: item.name, //项次名称
            qcResult: item.defaultValue2
              ? item.defaultValue2.join(",")
              : item.defaultValue2, //实测值(多个用逗号隔开)
          });
        });
        datas.qcTypeInResults.forEach((item) => {
          // if(item.hasConclusion=='1'){
          //   let conformResult=''
          //   if(item.qcResult!=''){
          //       conformResult=',{'+item.conformResult+'}'
          //   }else{
          //      conformResult='{'+item.conformResult+'}'
          //   }
          //    item.qcResult=item.qcResult+''+conformResult
          // }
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

    // 主列表操作按钮 实物检查  质检表单报工 检查完工 查看驳回原因
    withdraw(scope, type) {
      if (type == 3 || type == 4) {
        // 判断是否有检查人
        if (scope.row.physicalcheckuser) {
          // 判断是班组长或者是作业长 0不是  1是
          if (
            this.employeenamedata.momisteamleader != 1 &&
            this.employeenamedata.momisforman != 1
          ) {
            // 判断当前登录人跟数据检查人是否一致
            if (scope.row.physicalcheckuser != this.employeenamedata.name_chs) {
              this.$message({
                type: "error",
                message:
                  "当前数据只有检查人【" +
                  scope.row.physicalcheckuser +
                  "】才可以操作",
              });
              return;
            }
          }
        }
      }
      this.handleRowClickdata = scope.row; //当前行的数据
      if (type == 2) {
        // this.physicalInspection = true
        this.selectData = [scope.row];
        this.inspectclick(1);
      } else if (type == 3) {
        let sessionId = "";
        this.personnelList.forEach((item) => {
          if (this.sessionId == item.userCode) {
            sessionId = item.userId;
          }
        });
        this.personnelselection = sessionId ? [sessionId] : [];
        this.get_qcFormTemplateName();
        this.generate_form.dispatchOrderId = scope.row.id; //给生成的表单参数派工单ID赋值
        this.modal_title = "质检表单";
        this.$refs.modal.handchange(true);
        this.qcReportingDate = util.datachange(this.qcReportingDate); //报工日期赋值当前日期
      } else if (type == 4) {
        this.$confirm("确定要完成任务吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            if (scope.row.qcTaskStatus == 1) {
              let loadingInstance = this.$Loading.service();
              this.$http
                .put(
                  "/api/dgmompt/dgmomgl/v1.0/plandispatch_frm",
                  {
                    dataChange: [
                      {
                        ChangeType: "Modify",
                        ChangeInfo: {
                          DataId: scope.row.detailid, //派工单详情ID
                          qcTaskStatus: "2", //写死
                        },
                      },
                    ],
                  }
                  // [
                  //   {
                  //     id: scope.row.id,
                  //     qcTaskStatus: 2
                  //   },
                  // ]
                )
                .then((res) => {
                  this.$nextTick(() => {
                    loadingInstance.close();
                  });
                  if (res.status == 200) {
                    scope.row.qcTaskStatus = 2;
                    this.$message({ type: "success", message: "操作成功!" });
                  }
                });
            } else {
              let loadingInstance = this.$Loading.service();
              this.$http
                .post("/api/dgmompt/dgmomgl/v1.0/Material/taskFinish", {
                  id: scope.row.id,
                  detailid: scope.row.detailid,
                })
                .then((res) => {
                  this.$nextTick(() => {
                    loadingInstance.close();
                  });
                  if (res.status != 500) {
                    scope.row.qcTaskStatus = 2;
                    this.$message({ type: "success", message: "操作成功!" });
                  }
                });
            }
          })
          .catch(() => {});
      } else {
        this.handleRowClickdata = scope;
        this.Reasonforrejection = true;
        setTimeout(() => {
          this.queryRejectInspectionList();
        }, 100);
      }
    },
    // 下拉选择数据模版
    formtemplatesList_click(e, type) {
      this.Datatemplate_data = [];
      if (this.modal_title != "编辑质检表单") {
        this.get_Data_template_detail(e);
      }
    },
    // 获取表单名称下拉数据
    get_qcFormTemplateName() {
      let data = {
        datalist: [
          {
            name: "momWorkshopId",
            value: this.handleRowClickdata.momworkshopld,
          },
          { name: "performType", value: 1 },
          // Compare:6
        ],
        IsUsePagination: false,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter",
          this.$axiosdata(data)
        )
        .then((res) => {
          this.loading = false;
          if (res.status == 200) {
            this.qcFormTemplateNamelist = res.data.returnValue.result;
          }
        });
    },
    // 获取表单模版下拉选择数据
    get_formtemplates() {
      let param = {
        qcFormTemplateId: this.generate_form.qcFormTemplateId,
        qcStandardId: this.generate_form.qcStandardId,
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
            if (arr.length > 0) {
              this.formtemplatesListdata = arr[0].value;
              this.formtemplatesList_click(this.formtemplatesListdata, 1);
            }
            this.Datatemplate_data = [];
            this.formtemplatesList = arr;
          }
        });
    },
    // 获取质检明细数据
    get_queryQcGroupItemdetail() {
      this.loading = true;
      let data = {
        datalist: [
          { name: "dispatchOrderId", value: this.handleRowClickdata.id },
        ],
        IsUsePagination: true,
        pageNumber: this.isPagination2.pageNumber,
        pageSize: this.isPagination2.pageSize,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter",
          this.$axiosdata(data)
        )
        .then((res) => {
          this.loading = false;
          if (res.status == 200) {
            this.material_detail = res.data.returnValue.result;
            this.isPagination2.total =
              res.data.returnValue.pagination.totalCount;
          } else {
            this.material_detail = [];
            this.isPagination2.total = 0;
          }
        });
    },
    // 获取单个用户，日期数据
    get_qcreportrecordpage_frm(id) {
      let data = {
        datalist: [{ name: "reportSourceId", value: id }],
        IsUsePagination: false,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/qcreportrecordpage_frm/extension/filter",
          this.$axiosdata(data)
        )
        .then((res) => {
          if (res.status == 200) {
            if (
              res.data.returnValue.result &&
              res.data.returnValue.result.length > 0
            ) {
              let arr = [];
              this.qcReportingDate = res.data.returnValue.result[0].reportTime;
              res.data.returnValue.result.forEach((item) => {
                arr.push(item.reportWorkerId);
              });
              this.personnelselection = arr;
            }
          }
        });
    },
    // 判断是JSON还是字符串
    safeParse(str) {
      try {
        JSON.parse(str);
        return true;
      } catch (e) {
        return false;
      }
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
              item.conformResult = item.hasConclusion == 1 ? "合格" : "";
              (item.itemValue2 = item.itemValue),
                (item.itemValue = item.itemValue
                  ? item.itemValue.split(",")
                  : []),
                (item.resultSetsNum = item.resultSetsNum);
              if (item.dynamicValue == 1) {
                if (this.safeParse(item.defaultValue)) {
                  item.defaultValues = item.defaultValue
                    ? JSON.parse(item.defaultValue)
                    : [];
                  if (item.defaultValues.length > 0) {
                    item.defaultValue = [];
                  } else {
                    item.defaultValue = [item.defaultValues];
                  }
                } else {
                  item.defaultValues = item.defaultValue
                    ? item.defaultValue.split(",")
                    : [];
                  item.defaultValue = item.defaultValues;
                }
                item.defaultValue3 = [];
              } else {
                item.defaultValue = item.defaultValue
                  ? item.defaultValue.split(",")
                  : [];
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
              if (
                Array.isArray(item.defaultValue) &&
                Array.isArray(item.resultSetsNum)
              ) {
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
                item.defaultValue = "合格";
                item.itemValue = ["合格", "不合格"];
              }
            });
            res.data.qcItemVoList.sort((a, b) => {
              return a.sortNo - b.sortNo;
            });
            this.Datatemplate_data = res.data.qcItemVoList;
          } else {
            this.Datatemplate_data = [];
          }
        });
    },
    // 根据数据任务id查询已保存的表单项
    get_Data_template_detail2(id) {
      let datas = {
        datalist: [{ name: "qcRelationId", value: id }],
        IsUsePagination: false,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/qctypeinresultpage_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          if (res.status == 200) {
            res.data.returnValue.result.forEach((item) => {
              item.groupName = item.qcGroupName;
              item.name = item.qcItemName;
              item.sortNo =
                item.qdtDefaultId.qdtDefaultId_qcTemplateItemId_sortNo;
              item.technicalFile = item.technicalFile;
              item.precisionNum =
                item.qdtDefaultId.qdtDefaultId_itemId_precisionNum;
              (item.itemValue2 =
                item.qdtDefaultId.qdtDefaultId_itemId_itemValue),
                (item.itemValue = item.qdtDefaultId
                  .qdtDefaultId_itemId_itemValue
                  ? item.qdtDefaultId.qdtDefaultId_itemId_itemValue.split(",")
                  : []);
              item.qcResult2 = item.qcResult ? item.qcResult.split(",") : [];
              item.hasConclusion=item.qdtDefaultId.qdtDefaultId_hasConclusion||0;
              if (item.qcResult) {
                // 提取{}中的值
                // let extractedMatch = item.qcResult.match(/\{([^}]*)\}/);
                // let extractedValue = extractedMatch ? extractedMatch[1] : "";
                // item.conformResult = extractedValue;
                // item.hasConclusion = extractedValue ? "1" : "0";
                // 移除逗号和{合格}
                let modified = "";
                if (item.qcResult2.length > 1) {
                  modified = item.qcResult.replace(/, *\{[^}]*\}/, "");
                } else {
                  modified = item.qcResult.replace(/\{[^}]*\}/, "");
                }

                item.qcResult = modified;
              }
              item.defaultValue = item.qcResult ? item.qcResult.split(",") : [];
              item.resultSetsNum =
                item.qdtDefaultId.qdtDefaultId_qcTemplateItemId_resultSetsNum;
              item.moduleType =
                item.qdtDefaultId.qdtDefaultId_itemId_moduleType;
              item.qcType = item.qdtDefaultId.qdtDefaultId_itemId_qcType;
              item.qdtDefaultId = item.qdtDefaultId.qdtDefaultId;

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
            res.data.returnValue.result.forEach((item) => {
              if (
                Array.isArray(item.defaultValue) &&
                Array.isArray(item.resultSetsNum)
              ) {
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
                item.defaultValue = "合格";
                item.itemValue = ["合格", "不合格"];
              }
            });
            res.data.returnValue.result.sort((a, b) => {
              return a.sortNo - b.sortNo;
            });
            this.Datatemplate_data = res.data.returnValue.result;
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
    get_users(name) {
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcUsers", {
          teamNames: ["质检班组"],
        })
        .then((res) => {
          if (res.status == 200) {
            res.data.forEach((item) => {
              (item.value = item.userId),
                (item.label = item.teamName + "_" + item.userName);
            });
            this.personnelList = res.data;
          }
        });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      this.queryVo = util.funtrim(this.queryVo);
      this.handleRowClickdata = {}; //清空行点击事件的数据
      this.material_detail = [];
      let datas = {
        searchType: 3,
        physicalcheckuser: this.queryVo.physicalcheckuser, //检查人
        jobnumber: this.queryVo.jobnumber,
        partsdrawingnumber: this.queryVo.partsdrawingnumber, //部件图号
        componentdrawingnumber: this.queryVo.componentdrawingnumber, //零件图号
        qcTaskStatus: this.queryVo.qcTaskStatus.join(","), //状态 任务状态(任务状态-0:待质检,1:质检中,2:已完检
        processname: this.queryVo.processname, //工序名称
        currentPage: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/Material/queryDispatchOrderListByConditions",
          datas
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data) {
                res.data.data.forEach((item) => {
                  item.nodeList = [];
                  item.samplingProportionlist = [];
                  item.weldNodeName = "";
                  item.samplingProportion = "";
                });
              }
              this.tableData = res.data.data;
              this.isPagination.total = res.data.count;
            } else {
              this.tableData = [];
              this.isPagination.total = 0;
              this.$message({
                type: "error",
                message: res.data.info || "后端接口异常，请联系管理员！",
              });
            }
          } else {
            this.tableData = [];
          }
        });
    },
    // 实物检查撤回
    withdrawPhysicalInspection(row) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/withdrawPhysicalInspection", {
          id: row.id,
          detailid: row.detailid,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message({ type: "success", message: "撤回成功！" });
              setTimeout(() => {
                this.loadData(1);
              }, 200);
            } else {
              this.$message({ type: "error", message: res.data.info });
            }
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
    // 1驳回 2撤回 3工艺流传卡 4探伤任务 5任务拆分
    inspectclick(e) {
      if (e == 1) {
        let rejectList = [];
        for (let index = 0; index < this.selectData.length; index++) {
          // if (this.selectData[index].qcTaskStatus > 0) {
          //   this.$message({ type: "error", message: "只有未检查的数据才可以驳回，请重新选择！" }); return
          // }
          let item = this.selectData[index];
          rejectList.push({
            jobnumber: item.jobnumber, //工号
            partsdrawingnumber: item.partsdrawingnumber, //部件图号
            componentdrawingnumber: item.componentdrawingnumber, //零件图号
            processinfo: item.processinfo, //工序名称
            inspectionTime: item.inspectionTime, //报检次数
            rejectReason: "", //驳回原因
            attachmentId: [], //文件id
            orderid: item.id,
            srcList: [],
          });
        }
        this.reject_data = rejectList;
        this.reject = true;
      } else if (e == 2) {
        for (let index = 0; index < this.selectData.length; index++) {
          if (this.selectData[index].qcTaskStatus == 0) {
            this.$message({
              type: "error",
              message: "当前数据状态为【未检查】，无法操作撤回！",
            });
            return;
          }
        }
        this.$confirm("确定要撤回吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            this.withdrawPhysicalInspection(this.selectData[0]);
          })
          .catch(() => {});
      } else if (e == 3) {
        let datas =
          "&GZH=" +
          this.selectData[0].jobnumber +
          "&BJTH=" +
          this.selectData[0].partsdrawingnumber +
          "&LJTH=" +
          this.selectData[0].componentdrawingnumber +
          "&JH=" +
          encodeURIComponent(this.selectData[0].batchno) +
          "&WJH=" +
          this.selectData[0].momfilenumbers;
        window.open(
          "http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FSC%252F104%25E5%25B7%25A5%25E8%2589%25BA%25E6%25B5%2581%25E8%25BD%25AC%25E5%258D%25A1.cpt&ref_t=design&ref_c=87dc2dbc-21f0-4b8a-9f96-5f42838bcd99&funcId=5a17908a-b811-0c42-4865-86d3ac7d6715&appType=menu&tabId=5a17908a-b811-0c42-4865-86d3ac7d6715&cvft=eyJzZXNzaW9uSWQiOiJjMGMzMTlkYi0xYTZiLTQ0ZjItOGMwMC0yYzdiZjg0ZDI3ZGYiLCJ0YWJJZCI6IjVhMTc5MDhhLWI4MTEtMGM0Mi00ODY1LTg2ZDNhYzdkNjcxNSIsImZ1bmNJZCI6IjVhMTc5MDhhLWI4MTEtMGM0Mi00ODY1LTg2ZDNhYzdkNjcxNSIsImFwcElkIjpudWxsLCJhcHBFbnRyYW5jZSI6bnVsbCwiYm9JZCI6ImEyYThhM2ZlLWNjNjAtZjJhNC1hNzc2LWZlMWNlMjQxYjM5ZSIsIm1lbnVOYW1lIjoiMTA05bel6Im65rWB6L2s5Y2hIn0%3D" +
            datas
        );
      } else if (e == 4) {
        let flawdetectionList = this.selectData.map((item) => {
          return item;
        });
        let datas = [];
        flawdetectionList.forEach((item) => {
          datas.push({
            partorderplanid: item.partorderplanid,
            orderid: item.id,
            weldNo: item.weldNo,
          });
        });
        let loadingInstance = this.$Loading.service();
        this.$http
          .post("/api/dgmompt/dgmomgl/v1.0/Material/queryDetectionNode", datas)
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status == 200) {
              if (res.data.status == 200) {
                this.$refs.modaltanshang.handchange(true);
                if (res.data.data) {
                  const nodenameMap = {
                    beforeHtDesc: '热处理前',
                    afterHt1Desc: '第一次热处理后',
                    afterHt2Desc: '第二次热处理后',
                    afterHt3Desc: '第三次热处理后',
                    afterHt4Desc: '第四次热处理后',
                    afterHt5Desc: '第五次热处理后',
                    afterWpDesc: '水压后'
                  };
                  flawdetectionList.forEach((item, index) => {
                    res.data.data.forEach((item2, index2) => {
                      if(item2.nodeList){
                        item2.nodeList.forEach(item3 => {
                          if (nodenameMap.hasOwnProperty(item3.nodename)) {
                            item3.name = nodenameMap[item3.nodename];
                          }
                        });
                      }
                      if (item.id == item2.orderid) {
                        item.weldDetailId = item2.weldDetailId;
                        item.nodeList = item2.nodeList;
                        item.weldDetailId = item2.weldDetailId;
                      }
                    });
                  });
                  this.flawdetectionList = flawdetectionList;
                }
              } else {
                this.$message({
                  type: "error",
                  message: res.data.info || "查询探伤节点失败！",
                });
              }
            }
          });
      }else if (e == 5) {
         this.chaifencount=1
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
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e;
    },
  },
};
</script>
<style scoped>
.reject_left > div > span {
  font-weight: 600;
}
.el-radio input[aria-hidden="true"] {
  display: none !important;
}

.el-radio:focus:not(.is-focus):not(:active):not(.is-disabled) .el-radio__inner {
  box-shadow: none !important;
}

.reject_left > div {
  padding-right: 15px;
}

.reject_left {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
  padding-bottom: 15px;
}

.reject {
  border: 1px solid #e6e5e5;
  width: 100%;
  display: flex;
  justify-content: space-between;
  margin-bottom: 20px;
  border-radius: 5px;
  padding: 10px;
  box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
}

.el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 10px 25px 30px;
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
  /* width: 99%; */
  margin: auto;
  padding-bottom: 0;
  /* padding-top: 10px; */
}

.header_view > div {
  margin-right: 15px;
  margin-bottom: 10px;
}

.bujian_header > div > span:nth-child(1) {
  font-weight: 600;
  /* font-size: 16px; */
}

.bujian_header > div {
  /* width: 20%; */
  padding-right: 50px;
  padding-bottom: 15px;
}

.bujian_headers {
  padding: 15px 0;
  border-bottom: 1px solid #cfcdcd;
  border-top: 1px solid #cfcdcd;
  width: 100%;
  display: flex;
  /* align-items: center; */
  justify-content: flex-start;
  margin-bottom: 15px;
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
</style>
