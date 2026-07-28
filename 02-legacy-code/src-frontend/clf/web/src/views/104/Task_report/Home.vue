<template>
  <div>
    <!-- 搜索栏-->
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <!-- 筛选 -->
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
            <!-- <div>
              工序名称：
              <el-input style="width: 140px" v-model="queryVo.processname" clearable @keyup.enter.native="loadData(1)"
                placeholder="工序名称" size="mini"></el-input>
            </div> -->
            <div>
              工序序号：
              <el-input
                style="width: 140px"
                v-model="queryVo.processserialnumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="工序序号"
                size="mini"
              ></el-input>
            </div>
            <div>
              工序内容：
              <el-input
                style="width: 140px"
                v-model="queryVo.processcontent"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="工序内容"
                size="mini"
              ></el-input>
            </div>
            <!-- <div>
              计划年度：
              <el-date-picker
                style="width: 140px"
                v-model="queryVo.planyear"
                @change="loadData(1)"
                type="year"
                placeholder="选择年"
              >
              </el-date-picker>
            </div>
            <div>
              计划月度：
              <el-select
                style="width: 200px"
                multiple
                v-model="queryVo.planmonth"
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
            </div> -->
            <div>
              任务状态：
              <el-select
                style="width: 200px"
                multiple
                v-model="queryVo.productionstatus"
                @change="loadData(1)"
                filterable
                clearable
                size="mini"
                placeholder="任务状态"
              >
                <el-option label="未开工" value="0"></el-option>
                <el-option label="执行中" value="1"></el-option>
                <el-option label="已完工" value="2"></el-option>
                <el-option label="已报检" value="3"></el-option>
                <!-- <el-option label="关闭" value="4"></el-option>
                  <el-option label="已暂停" value="11"></el-option>
                  <el-option label="结束" value="12"></el-option> -->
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
          <h4>104任务报工</h4>
        </div>
        <div class="fx fx-group">
          <el-button
            size="small"
            :disabled="selectData.length != 1"
            @click.stop="inspectclick(4)"
            >工艺流转卡</el-button
          >
          <el-button
            size="small"
            :disabled="selectData.length != 1"
            @click.stop="inspectclick(1)"
            >调序申请</el-button
          >
          <el-button
            size="small"
            :disabled="selectData.length == 0"
            @click.stop="inspectclick(2)"
            >报工</el-button
          >
          <el-button
            size="small"
            :disabled="selectData.length != 1"
            @click.stop="inspectclick(3)"
            >物料齐套</el-button
          >
        </div>
      </div>
      <!-- 表格主体 :detailid="true"-->
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :handleRow="true"
          :Singlerow="true"
          isType="selection"
          :columns="columns"
          ref="multipleTable"
          height="35vh"
          :table-data="tableData"
          @handleRowClick="handleRowClick"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange"
        >
          <!-- 0: 未开工,1: 执行中,2: 已完工,11: 已暂停,4: 关闭,12: 结束, -->
          <template slot="productionstatus" slot-scope="{ row }">
            <span v-if="row.productionstatus == '0'">未开工</span>
            <span v-if="row.productionstatus == '1'">执行中</span>
            <span v-if="row.productionstatus == '2'">已完工</span>
            <span v-if="row.productionstatus == '3'">已报检</span>
            <!-- <span v-if="row.productionstatus == '4'">关闭</span>
            <span v-if="row.productionstatus == '11'">已暂停</span>
            <span v-if="row.productionstatus == '12'">结束</span> -->
          </template>
          <!-- 开工状态  0：不可开工   1：可开工 -->
          <template slot="canStartStatus" slot-scope="{ row }">
            <span v-if="row.productionstatus == 2">已完工</span>
            <span v-if="row.productionstatus < 2">
              <span v-if="row.canStartStatus == 0">不可开工</span>
              <span v-if="row.canStartStatus == 1">可开工</span>
            </span>
            <span v-if="row.productionstatus == 3">已报检</span>
          </template>
          <template slot="specification" slot-scope="{ row }">
            <span>{{
              row.specification.length == 1 ? "" : row.specification
            }}</span>
          </template>
          <template slot="processcontent" slot-scope="{ row }">
            <span v-if="row.processname">{{ row.processname }}/</span>
            {{ row.processcontent }}
          </template>
        </VTable>
      </div>
    </div>
    <!-- 报工记录 -->
    <div style="padding-bottom: 10px; width: 98%; margin: auto">
      <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-bill">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>报工记录</h4>
        </div>
      </div>
      <div >
        <el-table
          :data="material_detail"
          :border="true"
          @row-click="handleRowClick_mater"
          height="20vh"
          ref="ELTABLE1"
          :header-cell-style="tableHeaderColor"
          header-row-class-name="table-title"
          stripe
        >
          <el-table-column width="50" label="选择" align="center">
            <template slot-scope="{ row }">
              <el-checkbox
                v-model="row.isChecked"
                @change="handleRowClick_mater(row)"
              />
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            type="index"
            width="50"
            label="序号"
          ></el-table-column>
          <el-table-column
            align="center"
            label="报工时间"
            prop="momendtime"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="报工人"
            prop="momusername"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="报工工时"
            prop="momby10"
            resizable
          >
            <template slot-scope="{ row }">
              <el-input
                v-if="row.isupdate == true"
                style="width: 100%"
                v-model="row.momby10"
                clearable
                placeholder="请输入"
                size="mini"
              ></el-input>
              <span v-if="row.isupdate == false">{{ row.momby10 }}</span>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="操作"
            prop=""
            width="200"
            resizable
          >
            <template slot-scope="{ row }">
              <el-button
                size="mini"
                v-if="row.isupdate == false"
                style="border-color: #e6a23c; background-color: #e6a23c"
                @click.stop="Reporting_change(row, 1)"
                >编辑</el-button
              >
              <el-button
                size="mini"
                v-if="row.isupdate == true"
                @click.stop="Reporting_change(row, 1)"
                >保存</el-button
              >
              <el-button
                size="mini"
                style="background-color: #f56c6c; border-color: #f56c6c"
                @click.stop="Reporting_change(row, 2)"
                >撤回</el-button
              >
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>
    <!-- 焊接记录 -->
    <div style="padding-bottom: 10px; width: 98%; margin: auto">
      <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-bill">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>焊接记录</h4>
        </div>
      </div>
      <div v-loading="loading2" element-loading-text="加载中...">
        <el-table
          :data="WeldingRecordList"
          :border="true"
          height="32vh"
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
            label="表单名称"
            prop="qcFormTemplateName"
            resizable
          >
            <template slot-scope="{ row }">
              {{ row.weldType==0?"自动焊焊接过程质量记录表":"手动焊焊接过程质量记录表" }}
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="WPS号"
            prop="momzcwjandhc"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="牌号"
            prop="momMark"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="规格"
            prop="momSpecifications"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="填写人"
            prop="submitter"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="填写时间"
            prop="submitTime"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="修改人"
            prop="lastChangedby"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="修改时间"
            prop="lastChangedon"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="审批状态"
            prop="billstatus"
            resizable
          >
          <!-- 未审批  0提交审批 1审批通过 2审批不通过 3 -->
            <template slot-scope="{ row }">
              <el-tag size="small" v-if="row.billstatus == 0||row.billstatus == null" type="info" effect="dark">未审批</el-tag>
              <el-tag size="small" v-if="row.billstatus == 1" type="warning" effect="dark">审批中</el-tag>
              <el-tag size="small" v-if="row.billstatus == 2" type="success" effect="dark">审批通过</el-tag>
              <el-tag size="small" v-if="row.billstatus == 3" type="danger" effect="dark">审批不通过</el-tag>
              
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="操作"
            width="230"
            fixed="right"
            prop="currentWorker"
            resizable
          >
            <template slot-scope="{ row }">
              <el-button @click="WeldingRecordchange(row, 1)" size="mini"  icon="el-icon-view"></el-button>
              <el-button @click="WeldingRecordchange(row, 2)" :disabled="row.billstatus == 1||row.billstatus == 2" size="mini" icon="el-icon-edit"></el-button>
              <el-button @click="WeldingRecordchange(row, 3)" :disabled="row.billstatus == 1||row.billstatus == 2" type="danger" size="mini" icon="el-icon-delete"></el-button>
              <el-button @click="WeldingRecordchange(row, 4)" :disabled="row.billstatus == 1||row.billstatus == 2" size="mini" icon="el-icon-s-check"></el-button>
            </template>
          </el-table-column>
       
        </el-table>
      </div>
    </div>
    <!-- 表单填写记录 -->
    <div style="padding-bottom: 20px; width: 98%; margin: auto">
      <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-bill">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>表单填写记录</h4>
        </div>
      </div>
      <div v-loading="loading" element-loading-text="加载中...">
        <el-table
          :data="FormrecordList"
          :border="true"
          height="32vh"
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
            label="表单名称"
            prop="qcFormTemplateName"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="录入时间"
            prop="typeInDate"
            resizable
          >
            <template slot-scope="{ row }">
              <span>{{ row.momCreateEdit?.createdOn }}</span>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="录入人"
            prop="currentWorker"
            resizable
          >
            <template slot-scope="{ row }">
              <span>{{ row.momCreateEdit?.createdBy }}</span>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="更新时间"
            prop="qdtDefaultId"
            resizable
          >
            <template slot-scope="{ row }">
              <span>{{ row.momCreateEdit?.lastChangedOn }}</span>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="更新人"
            prop="qdtDefaultId"
            resizable
          >
            <template slot-scope="{ row }">
              <span>{{ row.momCreateEdit?.lastChangedBy }}</span>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>
    </div>
    <!-- 任务报工弹窗 -->
    <modals
      ref="modalpaigong"
      modal_title="任务报工"
      save_title="确 定"
      @cancellation="cancellation(1)"
      top="4vh"
      modal_width="95%"
      @save="saveclick(1)"
    >
      <div :style="{height: tableHeight, overflow: 'auto'}">
        <div class="flex Reportingmodals_header">
          <div><span>工号：</span>{{ Reportingdata.jobnumber }}</div>
          <div>
            <span>部件图号：</span>{{ Reportingdata.partsdrawingnumber }}
          </div>
          <div>
            <span>零件图号：</span>{{ Reportingdata.componentdrawingnumber }}
          </div>
          <div><span>单件工时：</span>{{ Reportingdata.djgs }}</div>
          <div><span>准结工时：</span>{{ Reportingdata.zjgs }}</div>
          <div><span>总工时：</span>{{ Reportingdata.hjgs }}</div>
          <div><span>报工工时：</span>{{ Reportingdata.bggs }}</div>
          <div><span>剩余量：</span>{{ Reportingdata.surplusnumber }}分钟</div>
          <div><span>工序名称：</span>{{ Reportingdata.processname }}</div>
          <div>
            <span>工序序号：</span>{{ handleRowClickdata.processserialnumber }}
          </div>
          <div>
            <span>控制点：</span>
            <!-- 0：H点   1：W点  9：无控制点 -->
            <span
              v-if="handleRowClickdata.qcpointtype == 0"
              style="color: #606266; font-weight: 500"
              >H点</span
            >
            <span
              v-if="handleRowClickdata.qcpointtype == 1"
              style="color: #606266; font-weight: 500"
              >W点</span
            >
            <span
              v-if="handleRowClickdata.qcpointtype == 9"
              style="color: #606266; font-weight: 500"
              >无控制点</span
            >
          </div>
          <div v-if="handleRowClickdata.dispatchRemark">
            <span>派工备注：</span
            >{{ handleRowClickdata.dispatchRemark || "-" }}
          </div>
           <div >
            <span>工种：</span
            >{{ handleRowClickdata.momgz || "-" }}
          </div>
          <!-- <div style="align-items: center" class="flex"> -->
           
            
            <div style="padding-left: 20px">
              <span style="font-weight: 600">检验编号：</span>
              <el-input
                style="width: 140px"
                v-model="inspectionNumber"
                clearable
                placeholder="检验编号"
                size="mini"
              ></el-input>
            </div>
             <div class="flex" style="padding-left: 10px">
              <span style="font-weight: 600">下料尺寸：</span>
              <el-input
                style="width: 140px"
                v-model="blankSize"
                clearable
                placeholder="下料尺寸"
                size="mini"
              ></el-input>
            </div>
            <div class="flex" style="padding-left: 10px">
              <span style="font-weight: 600">报工时间：</span>
              <el-date-picker size="mini" style="width:160px"
                v-model="reporttime" disabled
                type="datetime"
                placeholder="选择报工时间"
              >
              </el-date-picker>
            </div>
            <div
              class="flex"
              style="padding-left: 10px"
             
            >
             <!-- v-if="
                handleRowClickdata.qcpointtype != 0 &&
                handleRowClickdata.qcpointtype != 1
              " -->
              <span style="font-weight: 600">是否报检：</span>
              <el-radio v-model="qcpointtype" label="1">是</el-radio>
              <el-radio v-model="qcpointtype" label="2">否</el-radio>
            </div>
             <div
              class="flex"
              style="padding-left: 10px"
            >
              <span style="font-weight: 600">本工序是否临改：</span>
              <el-radio v-model="handleRowClickdata.momby12" label="1">是</el-radio>
              <el-radio v-model="handleRowClickdata.momby12" label="0">否</el-radio>
            </div>
            <div v-if="handleRowClickdata.processcontent"
              class="flex"
              style="padding-left: 10px"
            >
            <span>工序内容：</span>
            <div style="max-width: 90%">{{ handleRowClickdata.processcontent ||'-'}}</div>
            </div>
        
        </div>
        <div
          class="fl"
          style="
            border-bottom: 1px solid #999;
            padding-bottom: 10px;
            margin-bottom: 10px;
          "
        >
          <div class="flex" style="align-items: center">
            <div style="font-weight: 600">协作人员：</div>
            <div>
              <el-select size="mini"
                style="width: 200px"
                @change="collaborateList_change"
                clearable
                multiple
                filterable
                v-model="collaborateid"
              >
                <el-option
                  v-for="(item, index) in collaborateList"
                  :key="index"
                  :label="item.name"
                  :value="item.id"
                >
                </el-option>
              </el-select>
            </div>
            <div style="font-weight: 600; margin-left: 20px">
              报工班组人员：
            </div>
            <div>
              <el-select size="mini"
                style="width: 200px"
                @change="teamsList_change"
                clearable
                multiple
                filterable
                v-model="Reportinguserid"
              >
                <el-option
                  v-for="(item, index) in teamsList"
                  :key="index"
                  :label="item.name"
                  :value="item.id"
                >
                </el-option>
              </el-select>
            </div>
            <div style="font-weight: 600; margin-left: 20px">备注：</div>
            <div>
              <el-input
                style="width: 200px"
                v-model="remark"
                clearable
                placeholder="备注"
                size="mini"
              ></el-input>
            </div>
            <el-button size="mini" @click="lingai_view">临改查看</el-button>
            <div style="font-weight: 600; margin-left: 20px">上传图片：</div>
            <div v-if="!attachmentId">
              <el-upload
                action
                :limit="1"
                ref="rawmateriauploadref"
                :show-file-list="false"
                :http-request="UploadImage"
                :file-list="fileList"
              >
                <el-button size="mini">点击上传</el-button>
              </el-upload>
            </div>
            <div v-else>
              <el-button size="mini" @click="img_change(1)"
                >预览</el-button
              >
              <el-button size="mini" @click="img_change(2)"
                >删除</el-button
              >
            </div>
            <el-button
              style="margin-left: 10px"
              size="mini"
              @click="Formfilling(1)"
              >表单填写</el-button
            >
            <el-button
              style="margin-left: 10px"
              size="mini"
              @click="Formfilling(2)"
              >焊接记录填报</el-button
            >
          </div>
        </div>
        <!-- 焊材信息 -->
        <el-table
          v-if="queryWeldingInfoList.length > 0"
          :data="queryWeldingInfoList"
          :border="true"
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
            label="最低预热温度"
            prop="maxyltemperature"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="最高间层温度"
            prop="maxcjtemperature"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="焊接方法"
            prop="weldingmethod"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="填充金属类型"
            prop="weldingfillermetaltype"
            resizable
          >
          </el-table-column>
          <el-table-column
            align="center"
            label="填充金属种类"
            prop="fluxesfillermetaltype"
            resizable
          >
          </el-table-column>
          <el-table-column
            align="center"
            label="金属直径"
            prop="fillermetaldiameter"
            resizable
          >
          </el-table-column>
          <el-table-column
            align="center"
            label="电流"
            prop="maxcurrent"
            resizable
          >
          </el-table-column>
          <el-table-column
            align="center"
            label="电压"
            prop="maxvoltage"
            resizable
          >
          </el-table-column>
        </el-table>
        <!-- 本次报工 -->
        <div style="margin-bottom: 10px">
          <div class="table-header fx-b-c" style="padding: 0px">
            <div class="fx" style="align-items: baseline">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>本次报工</h4>
            </div>
            <!-- <el-button size="small" @click="Automatic_assign(1)">焊材申请</el-button> -->
            <el-button
              size="small"
              :disabled="ThisjobapplicationList.length == 0"
              @click="Automatic_assign(2)"
              >自动分配</el-button
            >
          </div>
          <el-table
            :data="ThisjobapplicationList"
            :border="true"
            height="26vh"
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
              label="姓名"
              prop="momusername"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              label="班组"
              prop="momteamname"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              label="工作占比%"
              prop="account"
              resizable
            >
            </el-table-column>
            <el-table-column
              align="center"
              label="工时分配(分钟)"
              prop="momby10"
              resizable
            >
              <template slot-scope="scope">
                <div @click="input_change(scope)">
                  <el-input
                    @blur="momby10input"
                    type="number"
                    style="width: 100%"
                    oninput="this.value = this.value.replace(/\\D/g,'')"
                    v-model="scope.row.momby10"
                    placeholder="请输入"
                    size="mini"
                  ></el-input>
                </div>
              </template>
            </el-table-column>
          </el-table>
        </div>
        <!-- 报工记录 -->
        <div>
          <div class="table-header fx-b-c" style="padding: 0px">
            <div class="fx" style="align-items: baseline">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>报工记录</h4>
            </div>
          </div>
          <el-table
            :data="material_detail"
            :border="true"
            height="26vh"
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
              label="报工时间"
              prop="momendtime"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              label="报工班组"
              prop="momteamname"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              label="报工人"
              prop="momusername"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              label="报工工时"
              prop="momby10"
              resizable
            >
            </el-table-column>
          </el-table>
        </div>
      </div>
    </modals>
    <!-- 物料齐套弹窗 -->
    <modals
      ref="modalwlqt"
      modal_title="物料齐套"
      @cancellation="cancellation(1)"
      top="4vh"
      modal_width="70%"
      :button_show="false"
    >
      <div>
        <div style="display: flex;justify-content: flex-end;margin-bottom: 10px;">
          <el-button type="primary" @click="deliverymodalshow">配送</el-button>
        </div>
        <el-table
          :data="KittingInfoList"
          :border="true"
          :height="tableHeight"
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
            label="工号"
            prop="jobnumber"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="部件图号"
            prop="partsdrawingnumber"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="零件图号"
            prop="componentdrawingnumber"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="需求量"
            prop="consumedquantity"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="库存量"
            prop="currentinventory"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="是否齐套"
            prop="iskitting"
            resizable
          >
            <template slot-scope="{ row }">
              {{ row.iskitting == 0 ? "否" : "是" }}
            </template>
          </el-table-column>
        </el-table>
      </div>
    </modals>
    <!-- 配送 -->
    <el-dialog
      title="配送"
      top="4vh"
      center
      :visible.sync="deliverymodal"
      width="30%"
      :close-on-click-modal="false"
      :show-close="false"
    >
    <div class="flex header_view" style="width:100%">
             <span style="color:red">*</span> 班组：
               <el-select style="width: 70%" clearable  @change="deliveryteamids_change" filterable v-model="delivery.deliveryteamids">
                <el-option v-for="(item, index) in collaborateList2" :key="index" :label="item.momteamname" :value="item.momteamid">
                </el-option>
              </el-select>
     </div>
     <div class="flex header_view" style="width:100%">
              <span style="color:red">*</span> 用户：
              <el-select style="width: 70%" clearable filterable v-model="delivery.deliveryuserid">
              <el-option v-for="(item, index) in queryUserTeamInfoList2" :key="index" :label="item.name_chs"
                :value="item.userid">
              </el-option>
            </el-select>
     </div>
      <span slot="footer" class="dialog-footer" >
            <el-button type="primary" size="mini"  @click="deliverymodal=false">取 消</el-button>
            <el-button type="primary" size="mini" @click="deliverysave">确定</el-button>
        </span>
    </el-dialog>
    <!-- 预览图片 -->
    <el-dialog
      title="预览"
      top="4vh"
      center
      :visible.sync="image_Preview"
      width="40%"
      :close-on-click-modal="true"
      :show-close="false"
    >
      <img style="width: 100%; height: auto" :src="imgUrl" alt="" />
    </el-dialog>
    <!-- 调序弹窗 -->
    <modals
      ref="modaltiaoxu"
      modal_title="调序"
      save_title="确 定"
      @cancellation="cancellation(1)"
      top="4vh"
      modal_width="95%"
      @save="tiaoxusaveclick"
    >
      <VTable
        :isBorder="true"
        :columns="Dispatchworkcolumns"
        :height="tableHeight2"
        :table-data="DispatchworkList"
      >
        <!-- 调序原因 默认值:生产调序-->
        <template slot="adjustReason" slot-scope="{ row }">
          <el-input
            style="width: 96%"
            v-model="row.adjustReason"
            clearable
            @keyup.enter.native="loadData(1)"
            placeholder="调序原因"
            size="mini"
          ></el-input>
        </template>
        <!-- 调序工序 -->
        <template slot="adjustSerialNumber" slot-scope="{ row }">
          <el-select size="mini"
            style="width: 98%"
            clearable
            filterable
            v-model="row.adjustSerialNumber"
          >
            <el-option
              v-for="(item, index) in queryAdjustOrderList"
              :key="index"
              :label="item.processinfo"
              :value="item.processserialnumber"
            >
            </el-option>
          </el-select>
        </template>
        <template slot="specification" slot-scope="{ row }">
          <span>{{
            row.specification.length == 1 ? "-" : row.specification
          }}</span>
        </template>
      </VTable>
    </modals>

    <!-- 质检表单填写 -->
    <modals
      ref="modal"
      :modal_title="modal_title"
      style="padding-top: 0"
      save_title="确 定"
      @cancellation="cancellation(2)"
      top="4vh"
      modal_width="90%"
      @save="saveclick(2)"
    >
      <el-form size="small" label-width="80px">
        <div
          style="width: 100%; margin: auto; overflow: auto"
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
                <span>部件名称：</span>{{ handleRowClickdata.partsdrawingname }}
              </div>
              <div>
                <span>零件图号：</span
                >{{ handleRowClickdata.componentdrawingnumber || "-" }}
              </div>
              <div>
                <span>零件名称：</span
                >{{ handleRowClickdata.componentdrawingname || "-" }}
              </div>
              <div><span>材质：</span>{{ handleRowClickdata.mrl || "-" }}</div>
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
              <div><span>长度：</span>{{ handleRowClickdata.len || "-" }}</div>
              <div class="flex">
                <span>质检工序：</span>
                <div>{{ handleRowClickdata.processinfo || "-" }}</div>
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
                报工时间：<span style="color: red">*</span>
              </div>
              <el-date-picker size="mini"
                v-model="qcReportingDate"
                type="datetime"
                placeholder="选择报工时间"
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
                height="35vh"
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
               
                <el-table-column
                  align="center"
                  prop="technicalFile"
                  label="技术要求"
                >
                  <template slot-scope="scope">
                    <div v-if="scope.row.dynamicValue == 1">
                      <el-select size="small"
                        v-model="scope.row.technicalFile"
                        filterable
                        clearable
                        @visible-change="dynamicValue_change(scope.row)"
                        style="width: 82%"
                        placeholder="请选择"
                      >
                        <el-option
                          v-for="(items, indexs) in scope.row.defaultValue3" :key="indexs"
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
                    <div v-else @click="uploadclick(scope)">
                      <el-input
                        style="width: 82%"
                        size="small"
                        type="text"
                        v-model="scope.row.technicalFile"
                        placeholder="请输入"
                      ></el-input>
                      <span
                        style="cursor: pointer" v-if="scope.row.resultSetsNum.length>1"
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
                        <div v-for="(itemimg,insimg) in scope.row.defaultValue" :key="insimg" style="position: relative;" >
                          <div @click.stop="img_change(itemimg, insimg, 2)" style="position: absolute;right: 0;top: 0px;cursor: pointer;"><i  style="font-size: 18px;" class="el-icon-error"></i></div>
                          <img  @click.stop="img_change(itemimg, insimg, 1)" style="width: 45px;height: 50px;cursor: pointer;margin:0 3px 3px 0;" :src="imageUrl+itemimg" />
                        </div>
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
                        v-model="row.hasConclusionvalue"
                        size="mini"
                        label="合格"
                      ></el-radio>
                      <el-radio
                        v-model="row.hasConclusionvalue"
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
          <div v-if="!taskid" style="height: 52vh"></div>
        </div>
      </el-form>
    </modals>
    <!-- 自动焊，手工焊表单填写 -->
    <handetail ref="handetailref" @hansaveclick="hansaveclick"></handetail>
    <!-- 临改查看弹窗 -->
    <modals
      ref="lingaimodal"
      modal_title="临改查看"
      save_title="确 定"
      :button_show="false"
      @cancellation="lingaicancel"
      top="4vh"
      modal_width="65%"
      @save="lingaicancel"
    >
      <VTable
        :isBorder="true"
        :columns="lingaicolumns"
        height="79vh"
        :table-data="lingaiList"
      >
        <template slot="qcPointtype" slot-scope="{ row }">
         <span v-if="row.qcPointtype == 0">H点</span>
              <span v-if="row.qcPointtype == 1">W点</span>
              <span v-if="row.qcPointtype == 9">无控制点</span>
        </template>
      </VTable>
    </modals>
  </div>
</template>
<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
import handetail from "./handetail.vue";
import axios from "axios";
export default {
  name: "HomeView",
  components: { modals, VTable,handetail },
  data() {
    return {
      momFactoryShortName:'', //车间名称
      momIsTeamLeadername:'', //班组长名称
       // 表头配置
       userid:'',
      lingaiList:[],
      lingaicolumns:[
         {
          label: "工序内容",
          width: "280",
          prop: "processContent",
          align: "center",
        },
         {
          label: "支撑文件及焊材",
          prop: "momzcwjandhc",
          align: "center",
        },
         {
          label: "工种",
          prop: "momgz",
          align: "center",
        },
        {
          label: "工装图号",
          prop: "momgzth",
          align: "center",
        },
          {
          label: "控制点",
          slot: "qcPointtype",
          align: "center",
        },
      ],
      collaborateList2:[], //配送班组下拉数据
      queryUserTeamInfoList2:[],//配送用户下拉数据
      delivery:{
        deliveryuserid:'', //用户ID
        deliveryteamids:'', //班组id
      },
      deliverymodal:false, //配送弹窗
        imageUrl :"http://" + location.host + "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/",
      // 生成的表单参数
      generate_form: {
        actualStandardName: "", //技术要求名称
        actualStandardId: [], //技术要求id
        dispatchOrderId: "", //派工单ID
        qcTaskType: "2", //类型
        qcFormTemplateId: "", //表单ID
        qcStandardId: "", //检验标准ID
      },
      qcReportingDate: "",
      fileListyuancail: [],
      taskid: "", //生成的任务id
      qcStandardNameData: [], //检验标准下拉数据
      qcFormTemplateNamelist: [], //表单名称下拉数据
      Datatemplate_data: [],
      modal_title: "",
      actualStandardNameData: [],
      formtemplatesListdata: "", //数据模版选择的ID
      sessionId: "", //系统当前用户ID
      personnelselection: [], //报工弹窗已选人员数据
      formtemplatesList: [], //表单模版下拉数据
      personnelList: [], //选择人员下拉数据
      upload_index: "",
      qcpointtype: "", //是否报检
      blankSize:'', //下料尺寸
      reporttime: "", //报工时间
      image_Preview: false, //预览图片弹窗
      fileList: [],
      remark: "", //备注
      inspectionNumber: "", //检验编号
      attachmentId: "", //图片id
      imgUrl: "",
      is_welder: false, //是否是焊接报工
      ThisjobapplicationList: [], //本次报工数据
      handleRowClickdata: {}, //主列表行点击数据
      Reportinguserid: [], //报工选择的用户
      collaborateid: [], //协作人员选择的用户分配
      Reportingdata: {}, //报工弹窗头部数据
      // 组列表筛选条件
      queryVo: {
        processserialnumber: "", //工序序号
        processcontent: "", //工序内容
        jobnumber: "", //工号1725034
        partsdrawingnumber: "", //部件图号13FR472MX
        componentdrawingnumber: "", //零件图号
        processname: "", //工序名称
        productionstatus: ["0", "1"],
        planyear: "", //年度
        planmonth: [], //月度 多选
      },
      list1: [],
      list2: [],
      teamsList: [], //班组下拉数据
      collaborateList: [], //协作人员下拉数据
      inputindex: "", //本次报工输入工时的下标
      material_detail: [], //报工数据列表
      FormrecordList: [],  //表单填写记录数据
      WeldingRecordList: [],  //焊接记录数据
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "任务状态",
          align: "center",
          width: "110",
          slot: "productionstatus",
        },
        {
          label: "开工状态",
          align: "center",
          width: "110",
          slot: "canStartStatus",
        },
        {
          label: "工号",
          width: "110",
          // sortable:true,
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
          width: "240",
          prop: "componentdrawingname",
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
          label: "工序序号",
          width: "100",
          prop: "processserialnumber",
          align: "center",
        },
         {
          label: "焊缝编号",
          width: "100",
          prop: "weldNo",
          align: "center",
        },
        {
            label: "工种",
            width: "100",
            prop: "momgz",
            align: "center",
          },
        {
          label: "工序内容",
          width: "300",
          slot: "processcontent",
          align: "center",
        },
        {
          label: "焊接方法",
          prop: "weldingMethod",
          align: "center",
        },

        {
          label: "合计工时",
          width: "100",
          prop: "hjgs",
          align: "center",
        },
        {
          label: "报工工时",
          width: "100",
          prop: "bggs",
          align: "center",
        },
        {
          label: "WPS号",
          width: "150",
          prop: "momzcwjandhc",
          align: "center",
        },
        {
          label: "文件号",
          width: "100",
          prop: "momfilenumbers",
          align: "center",
        },
        {
          label: "执行班组",
          width: "150",
          prop: "executiveteam",
          align: "center",
        },
      ],
      KittingInfoList: [], //物料齐套数据
      DispatchworkList: [], //调序列表
      queryAdjustOrderList: [], //调序工序下拉数据
      Dispatchworkcolumns: [
        {
          label: "调序原因",
          width: "220",
          slot: "adjustReason",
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
          label: "调序工序",
          slot: "adjustSerialNumber",
          width: "180",
          align: "center",
        },
        {
          label: "工序信息",
          prop: "processinfo",
          align: "center",
        },
      ],
      queryUserTeamInfoList:[], //用户数据
      queryWeldingInfoList: [], //焊材信息列表
      loading: false,
      loading2: false,
      tableHeight:'',
      tableHeight2:'',//调序表格高度
      tableHeight3:'',//自动焊 手工焊表格高度
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      timer: null // 定时器
    };
  },
  computed: {},
  watch: {},
  beforeDestroy() {
    clearInterval(this.timer);
  },
  mounted() {
    // 先立即执行一次
  this.reporttime = util.datachange();
  // 每秒执行一次（1000毫秒）
  this.timer = setInterval(() => {
    this.reporttime = util.datachange();
  }, 1000);
    window.onresize = () => {
        return (() => {
          this.tableHeight = window.innerHeight - 200+'px'
          this.tableHeight2 = window.innerHeight - 230+'px'
          this.tableHeight3 = window.innerHeight - 350+'px'
        })()
      }
  },
  created() {
    this.tableHeight = window.innerHeight - 200+'px'
    this.tableHeight2 = window.innerHeight - 230+'px'
    this.tableHeight3 = window.innerHeight - 350+'px'
    let topWin = window.self;
    // 初始化时执行
    try {
      while (topWin.location.origin === topWin.parent.location.origin) {
        if (topWin != topWin.parent) {
          topWin = topWin.parent;
        } else {
          break;
        }
      }
    } catch (e) {
      throw new Error("未找到顶级window对象");
    }
    this.queryUserTeamInfo();
    this.loadData(); //获取主页面数据
    this.get_queryTeamList(); //获取班组人员
    this.get_collaborateList();
    this.getDefaultLoginPersonAndTeam()
    this.getDefaultCJInfo()
  },
  methods: {
    // 焊接记录列操作 1 查看 2 编辑 3 删除 4审批
    WeldingRecordchange(row,type){
      if(type==1){
        let datas={...this.handleRowClickdata}
        datas.WeldingRecordid=row.id
        this.$refs.handetailref.init(datas)
      }else if(type==2){
         let datas={...this.handleRowClickdata}
        datas.WeldingRecordid=row.id
        datas.update=true
        this.$refs.handetailref.init(datas)
      }else if(type==3){
        this.$confirm("确定要删除吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
          let loading = this.$loading({
            lock: true,
            text: '删除中...',
            background: 'rgba(0, 0, 0, 0.7)',
          });
          loading.show()
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/deleteWeldReport",{id:row.id}).then((res) => {
            loading.close()
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message.success("删除成功");
              this.getqueryWeldReportList()
            }else{
               this.$message.error(res.data.info || "删除失败");
            }
          }
        });
        }).catch(() => {});
      }else{
        this.$confirm("确定要提交审批吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
          let loading = this.$loading({
            lock: true,
            text: '提交中...',
            background: 'rgba(0, 0, 0, 0.7)',
          });
          loading.show()
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/submitWeldReportApproval",{id:row.id}).then((res) => {
            loading.close()
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message.success( "提交审批成功");
              row.billstatus=1
            }else{
               this.$message.error(res.data.info || "提交审批失败");
            }
          }
        });
        }).catch(() => {});
      }
    },
    // 焊接表单填写弹窗确认事件 如果有值代表着编辑保存后要刷新列表
    hansaveclick(e){
      if(e){
        this.getqueryWeldReportList()
      }
    },
    // 根据派工单id查询焊接记录数据 
    getqueryWeldReportList(){
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldReportList",{dispatchingOrderId:this.handleRowClickdata.id}).then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.WeldingRecordList=res.data.data||[]
            }else{
               this.WeldingRecordList=[]
               this.$message.error(res.data.info || "焊接记录数据查询失败");
            }
          }
        });
    },
     // 根据当前登录人查询车间信息
    getDefaultCJInfo() {
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo").then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
               this.momFactoryShortName=res.data.data[0].momFactoryShortName
              } else {
                this.$message({
                  type: "error",
                  message: "暂无查询到相关车间信息，请先配置人员辅助信息",
                });
              }
            }
          }
        });
    },
  
     // 日期区间变化时，自动拼接成 ~ 格式的字符串
  handleWeldTimeChange(row) {
    if (!row.weldTimeRange || row.weldTimeRange.length < 2) {
      row.weldTime = ''
      return
    }
    // 把 [start, end] 转成 "start~end"
    row.weldTime = row.weldTimeRange.join('~')
  },
    // 关闭临改弹窗
    lingaicancel(){
      this.lingaiList=[]
      this.$refs.lingaimodal.handchange(false)
    },
    // 点击临改查看
    lingai_view(){
      
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryDispatchOrderChangeList",{dispatchingOrderId:this.handleRowClickdata.id}).then((res) => {
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.lingaiList=res.data.data||[]
              this.$refs.lingaimodal.handchange(true)
            }else{
               this.$message.error(res.data.info || "临改数据查询失败");
            }
          }
        });
    },
    // 打开配色弹窗
    deliverymodalshow(){
      this.delivery=util.resetForm(this.delivery);
      this.deliverymodal=true
    },
    // 配送班组确认事件
    deliverysave(){
      if(!this.delivery.deliveryteamids){
        this.$message({ type: 'error', message: '请选择班组！' });return;
      }
      if(!this.delivery.deliveryuserid){
        this.$message({ type: 'error', message: '请选择用户！' });return
      }
        let loadingInstance = this.$Loading.service();
        setTimeout(() => {
            this.$nextTick(() => {loadingInstance.close();});
            this.$message({ type: 'success', message: '操作成功！' });
            this.deliverymodal=false
        }, 1000);
    },
    // 配送选择班组事件
    deliveryteamids_change(e){
      this.queryUserTeamInfoList2=[]
      this.delivery.deliveryuserid=''
      let arrlist=[]
      if(e){
         this.collaborateList.forEach(item=>{
          if(item.momteamid == e){
            arrlist.push(item)
          }
        })
        this.queryUserTeamInfoList2=arrlist
      }
     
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
    // 图片操作事件 1预览  2删除
    img_change2(id, index, type) {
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
    async uploadimg2(file) {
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
          let loadingInstance = that.$Loading.service();
          that.$nextTick(() => {
            loadingInstance.close();
          });
          that.fileListyuancail = [];
          that.$refs.rawmateriauploadref.clearFiles();
          that.$message({ message: "文件上传失败", type: "error" });
        });
    },
    //上传图片按钮
    UploadImage2(file) {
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
      this.uploadimg2(file);
    },
    // 选择文件的时候获取当前行的数据  index
    uploadclick(e) {
      this.upload_index = e.$index;
    },
    // 获取用户下拉数据
    get_users() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldUserInfoByDetailid", {detailid: this.handleRowClickdata.detailid }).then((res) => {
        if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                res.data.data.forEach((item, index) => {
                  item.value = item.userid,
                    item.label = item.name_chs;
                });
              }
              this.personnelList = res.data.data || [];
            } else {
              this.$message({ type: "error", message: res.data.info });
            }
          }
        });
    },

    // 自动焊 手工焊 生成任务
    hancreateWeldQcTask(){
      let datas = {
          dispatchOrderId: this.handleRowClickdata.id,
          qcTaskType: this.generate_form.qcTaskType,
          qcFormTemplateId: this.generate_form.qcFormTemplateId,
          qcStandardId: this.generate_form.qcStandardId,
          // actualStandardId: this.generate_form.actualStandardId.join(","),
          // actualStandardName: this.generate_form.actualStandardName.join(","),
        };
        let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/createWeldQcTask",datas).then((res) => {
        this.$nextTick(() => {loadingInstance.close(); });
        if (res.status != 500) {
              this.taskid = res.data;
              this.$message({ type: "success", message: "生成成功!" });
              this.get_formtemplates('han');
            }
        });
    },
    //  点击表单填写按钮 1表单填写  自动焊表单填写手工焊表单填写
    Formfilling(e) {
      if(e==1){
        this.modal_title = "质检表单";
        this.qcReportingDate = util.datachange(this.qcReportingDate); //报工日期赋值当前日期
        this.$refs.modal.handchange(true);
        this.get_actualStandardName(); //技术要求下拉数据
        this.get_users();
      }else if(e==2){
       let datas={...this.tableData[0]}
       datas.momIsTeamLeadername=this.momIsTeamLeadername
       datas.momFactoryShortName=this.momFactoryShortName
       datas.update=true
        this.$refs.handetailref.init(datas);
      }
      
    },
    // 下拉选择数据模版
    formtemplatesList_click(e, type) {
      this.Datatemplate_data = [];
      if (this.modal_title != "编辑质检表单") {
        this.get_Data_template_detail(e);
      }
    },
    // 获取当前班组 用户数据
    queryUserTeamInfo() {
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryUserTeamInfo", {})
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.is_welder = res.data.team.momteamname.includes("焊");
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "数据查询失败！",
              });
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
              item.hasConclusionvalue = item.hasConclusion == 1 ? "合格" : "";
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
    // 获取表单名称下拉数据
    get_qcFormTemplateName() {
      let data = {
        datalist: [
          {
            name: "momWorkshopId",
            value: this.handleRowClickdata.momworkshopld,
          },
          { name: "performType", value: 3 },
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
        datalist: [],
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
    get_qcStandardName(id,type) {
       let loadingInstance = this.$Loading.service();
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcFormTempldateById/" + id).then((res) => {
         this.$nextTick(() => {
            loadingInstance.close();
          });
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
                this.generate_form.qcStandardId =qcStandardNameData[0].qcStandardId;
                if(type=='han'){
                  setTimeout(() => {
                    this.hancreateWeldQcTask()
                  }, 100);
                }
              }
              this.qcStandardNameData = qcStandardNameData;
            } else {
              this.qcStandardNameData = [];
            }
          }
        });
    },
    // 查询焊材信息
    queryRejectInspectionList() {
      this.queryWeldingInfoList = [];
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/wps/queryWeldingInfo", {
          wpsnumber: this.handleRowClickdata.momzcwjandhc,
        })
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.queryWeldingInfoList = res.data.data || [];
            } else {
              this.queryWeldingInfoList = [];
              this.$message({ type: "error", message: res.data.info });
            }
          }
        });
    },
    // 选择技术要求的事件
    actualStandardNameData_change(e) {
      // this.actualStandardNameData.forEach(item => {
      //   if (e == item.id) {
      //     this.generate_form.actualStandardName = item.momLLevelCode
      //   }
      // })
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
        dispatchOrderId: this.handleRowClickdata.id,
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
    // 获取表单模版下拉选择数据
    get_formtemplates(type) {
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
              if(!type){
                this.formtemplatesList_click(this.formtemplatesListdata, 1);
              }
            }
            this.Datatemplate_data = [];
            this.formtemplatesList = arr;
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
    // 查询调序工序
    get_queryAdjustOrderList() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryAdjustOrderList", {
          batchComponentorderId: this.selectData[0].batchComponentorderId, //零件分批ID
          processserialnumber: this.selectData[0].processserialnumber, //工序序号
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.queryAdjustOrderList = res.data.data;
            } else {
              this.queryAdjustOrderList = [];
              this.$message({
                type: "error",
                message: res.data.info || "调序工序数据查询失败",
              });
            }
          } else {
            this.queryAdjustOrderList = [];
          }
        });
    },
    // 调序申请保存按钮
    tiaoxusaveclick() {
      for (let index = 0; index < this.DispatchworkList.length; index++) {
        let item = this.DispatchworkList[index];
        if (item.adjustReason == "") {
          this.$message({
            type: "error",
            message: "请输入第" + (index + 1) + "行调序原因!",
          });
          return;
        }
        if (item.adjustSerialNumber == "") {
          this.$message({
            type: "error",
            message: "请选择第" + (index + 1) + "行调序工序!",
          });
          return;
        }
      }
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/Material/submitForApproval",
          this.DispatchworkList[0]
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message({ type: "success", message: "调序申请成功！" });
              this.cancellation(1);
              setTimeout(() => {
                this.loadData();
              }, 500);
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "调序申请失败！",
              });
            }
          }
        });
    },
    // 图片操作事件 1预览  2删除
    img_change(type) {
      if (type == 1) {
        this.imgUrl = util.imageUrl(this.attachmentId) 
        this.srcList = [];
        this.image_Preview = true;
      } else {
        let loadingInstance = this.$Loading.service();
        this.$http
          .delete(
            "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
              this.attachmentId
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res) {
              this.attachmentId = "";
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
          that.fileList = []; //清空数据
          that.$refs.rawmateriauploadref.clearFiles();
          if (res.status == 200) {
            that.attachmentId = res.data;
            that.$message({ message: "文件上传成功！", type: "success" });
          }
        })
        .catch(function (err) {
          let loadingInstance = that.$Loading.service();
          that.$nextTick(() => {
            loadingInstance.close();
          });
          that.fileList = [];
          that.$refs.rawmateriauploadref.clearFiles();
          that.$message({ message: "文件上传失败", type: "error" });
        });
    },
    //上传图片按钮
    UploadImage(file) {
      let name = file.file.name.split(".");
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["jpg", "png", "jpeg"].some((item) => item === types);
      if (!fileType) {
        this.$message.error("格式错误！请重新选择png,jpg,jpeg格式的图片");
        this.fileList = []; //清空数据
        return;
      }
      this.uploadimg(file);
    },
    // 获取所有月份  当前年 月
    get_month() {
      var dataArr = [];
      var data = new Date();
      // 获取当前的年
      let currentYear = data.getFullYear();
      // 获取当前的月份
      let currentMonth = data.getMonth() + 1;
      this.queryVo.planyear = data.getTime();
      // this.queryVo.planmonth = [currentMonth]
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
    // 将小时转换为分钟
    timeToMinutes(time) {
      const [hours, minutes] = time.split(":").map(Number);
      return hours * 60 + minutes;
    },
    // 将工时平均分给用户
    distributePoints(totalPoints, numPeople) {
      const basePoints = Math.floor(totalPoints / numPeople); // 每个人分到的基础分数
      const remainingPoints = totalPoints % numPeople; // 剩余的分数
      // 创建一个数组，分配基础分数
      const points = Array(numPeople).fill(basePoints);
      // 将剩余的分数分给第一个人
      points[0] += remainingPoints;
      return points;
    },
    // 1焊材申请  2自动分配
    Automatic_assign(e) {
      if (e == 1) {
        const strurl = window.sessionStorage.getItem("BE_SESSION_ID") || "";
        const SESSION_ID = JSON.parse(strurl) || [
          {
            "eyJzZXNzaW9uSWQiOiI0ODgwYTNjMy00NTMzLTQ1OTEtOTliOC1hMzljNTk1OGZiYmIiLCJ0YWJJZCI6IjRkZDZmMDQxLWQ5MDktNDdmZC1hZmY5LThhZDU1ZTk4YjM5NiIsImZ1bmNJZCI6IjRkZDZmMDQxLWQ5MDktNDdmZC1hZmY5LThhZDU1ZTk4YjM5NiIsImFwcElkIjpudWxsLCJhcHBFbnRyYW5jZSI6bnVsbCwiYm9JZCI6IjJlMmNjZjM0LTBmMDgtMTQzOS05NmJjLTMyZTIyOTZhMzcxMCIsIm1lbnVOYW1lIjoi5YWs5Y%2B4566h55CGIn0%3D_4dd6f041-d909-47fd-aff9-8ad55e98b396_http://10.81.132.32:5200/api/dgmompt/dgmomgl/v1.0/gcjmhqygsglform_frm/service/createsession":
              "f33fb04e-5d61-2a2f-78ff-15d95382a4d0",
          },
        ];
        if (typeof SESSION_ID == "object") {
          const SESSION_DATA = Object.keys(SESSION_ID)[0];
          let end = SESSION_DATA.search("_http");
          const TOKEN = SESSION_DATA.substring(0, end);
          topWin.gspframeworkService.rtf.func.openMenu({
            appMode: "spa",
            appType: "menu",
            formToken: TOKEN,
            token: TOKEN,
            funcId: "3b99ad85-e144-4696-9dce-ec8b1796cff8",
            tabId: "3b99ad85-e144-4696-9dce-ec8b1796cff8",
          });
        }
      } else {
        if (!this.Reportingdata.surplusnumber) {
          this.ThisjobapplicationList.forEach((item, index) => {
            item.momby10 = 0;
          });
          return;
        }
        let distribution = this.distributePoints(
          this.Reportingdata.surplusnumber,
          this.ThisjobapplicationList.length
        );
        this.ThisjobapplicationList.forEach((item, index) => {
          item.momby10 = distribution[index];
        });
        this.Calculatetheproportion(1);
      }
    },
    input_change(scope) {
      this.inputindex = scope.$index;
    },
    // 计算占比
    Calculatetheproportion(e) {
      if (this.Reportingdata.surplusnumber) {
        let total = 0;
        this.ThisjobapplicationList.forEach((item) => {
          item.account =
            Number(item.momby10) / Number(this.Reportingdata.surplusnumber);
          item.account = item.account * 100;
          item.account = item.account.toFixed(2);
          total += Number(item.account);
        });
        let nums = 100 - Number(total);
        if (e == 1) {
          this.ThisjobapplicationList[0].account = (
            Number(this.ThisjobapplicationList[0].account) + nums
          ).toFixed(2);
        } else {
          if (nums > 0) {
            // this.ThisjobapplicationList[0].account=(Number(this.ThisjobapplicationList[0].account)+nums).toFixed(2)
          }
        }
      }
    },
    // 工时输入
    momby10input(e) {
      if (!this.ThisjobapplicationList[this.inputindex].momby10) {
        return;
      }
      let num = 0;
      this.ThisjobapplicationList.forEach((item) => {
        num += Number(item.momby10);
      });
      if (num > Number(this.Reportingdata.surplusnumber)) {
        this.ThisjobapplicationList[this.inputindex].momby10 = "";
        this.ThisjobapplicationList[this.inputindex].account = "0.00";
        this.$message({
          type: "error",
          message: "本次报工列表所有工时之和大于剩余量，请重新输入！",
        });
      }
      this.ThisjobapplicationList.forEach((item) => {
        if (item.momby10) {
          item.account = ((Number(item.momby10) / Number(num)) * 100).toFixed(
            2
          );
        } else {
          item.momby10 = 0;
          item.account = "0.00";
        }
      });
    },
    // 协作人员选择
    collaborateList_change(id) {
      for (let index = 0; index < this.collaborateid.length; index++) {
        let item = this.collaborateid[index];
        for (let index2 = 0; index2 < this.Reportinguserid.length; index2++) {
          let items = this.Reportinguserid[index2];
          if (item == items) {
            this.$message({ type: "error", message: "不能重复选择!" });
            this.collaborateid.splice(index, 1);
          }
        }
      }
      let collaborateid = [];
      this.collaborateid.forEach((item1) => {
        this.collaborateList.forEach((item) => {
          if (item1 == item.id) {
            collaborateid.push({
              momusername: item.name_chs,
              momteamname: item.momteamname,
              account: "0.00",
              momby10: "",
              momteamgroup: item.momteamid,
              momEmployeeId: item.userid,
            });
          }
        });
      });
      this.list1 = collaborateid;
      this.ThisjobapplicationList = this.list1.concat(this.list2);
      this.Automatic_assign(2);
      // this.Calculatetheproportion()
    },
    // 班组人员选择
    teamsList_change(id) {
      for (let index = 0; index < this.collaborateid.length; index++) {
        let item = this.collaborateid[index];
        for (let index2 = 0; index2 < this.Reportinguserid.length; index2++) {
          let items = this.Reportinguserid[index2];
          if (item == items) {
            this.$message({ type: "error", message: "不能重复选择!" });
            this.Reportinguserid.splice(index2, 1);
          }
        }
      }
      let Reportinguserid = [];
      this.Reportinguserid.forEach((item1) => {
        this.teamsList.forEach((item) => {
          if (item1 == item.id) {
            Reportinguserid.push({
              momusername: item.name_chs,
              momteamname: item.momteamname,
              account: "0.00",
              momby10: "",
              momteamgroup: item.momteamid,
              momEmployeeId: item.userid,
            });
          }
        });
      });
      this.list2 = Reportinguserid;
      this.ThisjobapplicationList = this.list1.concat(this.list2);
      this.Automatic_assign(2);
      // this.Calculatetheproportion()
    },
    // 获取协作人员下拉数据
    get_collaborateList() {
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryOtherTeamUserList", {})
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data) {
                res.data.data.forEach((item) => {
                  item.name = item.name_chs + "-" + item.momteamname;
                });
              }
              this.collaborateList = res.data.data;
              const uniqueArr = Array.from(
                new Map(this.collaborateList.map(item => [item.momteamid, item])).values()
              );
              this.collaborateList2=uniqueArr
            } else {
              this.collaborateList = [];
              this.$message({ type: "error", message: res.data.info });
            }
          } else {
            this.collaborateList = [];
          }
        });
    },
    // 获取班组下拉数据
    get_queryTeamList() {
      // /api/dgmompt/dgmomgl/v1.0/Material/queryOtherTeamUserList  协作人员
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryTeamUserList", {})
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data) {
                res.data.data.forEach((item) => {
                  item.name = item.name_chs + "-" + item.momteamname;
                });
              }
              this.teamsList = res.data.data;
            } else {
              this.teamsList = [];
              this.$message({ type: "error", message: res.data.info });
            }
          } else {
            this.teamsList = [];
          }
        });
    },
    // 执行撤回方法
    withdraw(row) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/withdrawBgmx", {
          id: row.id,
          basetotalmanhour: row.basetotalmanhour,
          momby10: row.momby10,
          momDispatchOrder: row.momDispatchOrder,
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
    // 1编辑  2撤回
    Reporting_change(row, type) {
      if (type == 1) {
        if (row.isupdate == false) {
          row.isupdate = true;
        } else {
          if (row.momby10 == "") {
            this.$message({ type: "error", message: "请输入报工工时！" });
            return;
          }
          let loadingInstance = this.$Loading.service();
          this.$http
            .post("/api/dgmompt/dgmomgl/v1.0/Material/updateBgmx", {
              id: row.id,
              basetotalmanhour: row.basetotalmanhour,
              momby10: row.momby10,
              momDispatchOrder: row.momDispatchOrder,
            })
            .then((res) => {
              this.$nextTick(() => {
                loadingInstance.close();
              });
              if (res.status == 200) {
                if (res.data.status == 200) {
                  row.isupdate = false;
                  this.$message({
                    type: "success",
                    message: "报工工时编辑成功！",
                  });
                  setTimeout(() => {
                    this.loadData();
                  }, 200);
                } else {
                  this.$message({ type: "error", message: res.data.info });
                }
              }
            });
        }
      } else {
        this.$confirm("确定要把当前报工记录撤回吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            this.withdraw(row);
          })
          .catch(() => {});
      }
    },
    // 表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 执行郭志宇保存接口
    savetypeIn(data){
      let datas = {
          id: this.taskid, //普通质检任务
          reportWorkerIds: [this.userid], //报工人Id(多个用逗号隔开)
          qdtDefaultId: this.formtemplatesList.length>0?this.formtemplatesList[0].value:'', //数据模版ID
          qcReportingDate: util.datachange(),
          qcTypeInResults:data,
        };
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/normal/typeIn",datas).then((res) => {
      this.$nextTick(() => {loadingInstance.close();});
            if (res.status != 500) {
              this.$message.success({ message: "保存成功！" });
              this.hancancellation();
            }
          });
    },
  
  
    // 任务报工弹窗取消
    cancellation(e) {
      if (e == 1) {
        this.blankSize=''; //清空下料尺寸
        this.attachmentId = ""; //清空图片
        this.remark = ""; //清空备注
        this.inspectionNumber = "", //检验编号
        this.collaborateid = [];
        this.Reportinguserid = [];
        this.list2 = [];
        this.list1 = [];
        this.ThisjobapplicationList = [];
        this.Reportingdata = {};
        this.$refs.modaltiaoxu.handchange(false);
        this.DispatchworkList = [];
        this.$refs.modalpaigong.handchange(false);
        this.$refs.modalwlqt.handchange(false);
      } else {
        this.$refs.modal.handchange(false);
        for (let key in this.generate_form) {
          if (Array.isArray(this.generate_form[key])) {
            this.generate_form[key] = [];
          } else if (typeof this.generate_form[key] === "boolean") {
            this.generate_form[key] = false;
          } else {
            this.generate_form[key] = "";
          }
        }
        (this.generate_form.qcTaskType = "2"), //类型
          (this.qcReportingDate = ""),
          (this.taskid = ""), //生成的任务id
          (this.qcStandardNameData = []), //检验标准下拉数据
          (this.Datatemplate_data = []),
          (this.modal_title = ""),
          (this.actualStandardNameData = []),
          (this.formtemplatesListdata = ""), //数据模版选择的ID
          (this.sessionId = ""), //系统当前用户ID
          (this.personnelselection = []), //报工弹窗已选人员数据
          (this.formtemplatesList = []), //表单模版下拉数据
          (this.personnelList = []); //选择人员下拉数据
      }
    },
    // 任务报工弹窗确定
    saveclick(e) {
      if (e == 1) {
        let itemdata=this.handleRowClickdata;
        if( itemdata.qcpointtype != 0 && itemdata.qcpointtype != 1){
           if(!this.qcpointtype){
            this.$message({ type: "error", message: "请选择是否报检!" });return
           }
        }
        if(String(itemdata.processcontent ?? '').includes('下料')&&String(itemdata.momgz ?? '').includes('划线工')){
             if (!this.inspectionNumber) {
                this.$message({ type: "error", message: "请输入检验编号" });
                return;
              }
              if (!this.blankSize) {
                this.$message({ type: "error", message: "请输入下料尺寸!" });
                return;
              }
        }
        if (!this.reporttime) {
          this.$message({ type: "error", message: "请选择报工时间!" });
          return;
        }
        if (this.ThisjobapplicationList.length == 0) {
          this.$message({ type: "error", message: "请选择报工人员!" });
          return;
        }
        let datas = {
          momby12: itemdata.momby12, //本工序是否临改
          blankSize:this.blankSize, //下料尺寸
          isInspection:this.qcpointtype == "1" ? "1" : "0", //是否报检
          qcpointtype:this.qcpointtype == "1" ? "3" : itemdata.qcpointtype,
          reporttime: util.datachange(this.reporttime), //报工时间
          attachmentId: this.attachmentId,
          remark: this.remark,
          inspectionNumber: this.inspectionNumber,
          id: itemdata.id, //派工单ID
          finishednum: itemdata.qty,
          partorderplanid: itemdata.partorderplanid,
          batchComponentorderId: itemdata.batchComponentorderId,
          processserialnumber: itemdata.processserialnumber,
          basetotalmanhour: this.Reportingdata.basetotalmanhour, //总分钟数
          begindate: itemdata.begindate,
          enddate: itemdata.enddate,
          reportingteam: itemdata.reportingteam,
          reportDetailList: [],
        };
        this.ThisjobapplicationList.forEach((item) => {
          datas.reportDetailList.push({
            momteamgroup: item.momteamgroup, //班组ID
            momEmployeeId: item.momEmployeeId, //用户ID
            momby10: item.momby10, //工时
            username: item.momusername,
          });
        });
        let submitlist=[]
        this.selectData.forEach((item) => {
            const newData = { ...datas }
            newData.id = item.id;
            submitlist.push(newData);
        });
        let loadingInstance = this.$Loading.service();
        // /api/dgmompt/dgmomgl/v1.0/Material/addOrderReport 单个
        // api/dgmompt/dgmomgl/v1.0/Material/addBatchOrderReport 批量
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/addBatchOrderReport", submitlist)
          .then((res) => {
            this.$nextTick(() => {loadingInstance.close();});
            if (res.status == 200) {
              if (res.data.status == 200) {
                this.$message({ type: "success", message: "报工成功！" });
                this.cancellation(1);
                setTimeout(() => {
                  this.loadData();
                }, 200);
              } else {
                this.$message({
                  type: "error",
                  message: res.data.info || "接口执行失败!" + res.data.status,
                });
              }
            }
          });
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
          this.$message({ type: "error", message: "请选择报工时间！" });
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
            let arrData = [];
            item.resultSetsNum.forEach((it) => {
              arrData.push(it.value);
            });
            item.defaultValue2 = arrData;
          }
          datas.qcTypeInResults.push({
            hasConclusion: item.hasConclusion,
            hasConclusionvalue: item.hasConclusionvalue,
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
          if (item.hasConclusion == "1") {
            let hasConclusionvalue = "";
            if (item.qcResult != "") {
              hasConclusionvalue = ",{" + item.hasConclusionvalue + "}";
            } else {
              hasConclusionvalue = "{" + item.hasConclusionvalue + "}";
            }
            item.qcResult = item.qcResult + "" + hasConclusionvalue;
          }
        });
        let loadingInstance = this.$Loading.service();
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/normal/typeIn",
            datas
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status != 500) {
              this.$message.success({ message: "保存成功！" });
              this.cancellation(2);
            }
          });
      }
    },
    // 获取报工记录数据
    get_queryQcGroupItemdetail() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/Material/queryBgmxByOrderid", {
          id: this.handleRowClickdata.id || this.selectData[0].id,
        }).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data.length > 0) {
                let totalnum = 0;
                res.data.data.forEach((item) => {
                  item.isupdate = false;
                  item.hjgs = item.momby10 ? item.momby10.split(":") : [] ;
                  item.totalnum = Number(item.hjgs[0]) * 60;
                  item.totalnum = item.totalnum + Number(item.hjgs[1]);
                  totalnum += Number(item.totalnum);
                });
                if (this.Reportingdata.surplusnumber) {
                  this.Reportingdata.surplusnumber =
                    Number(this.Reportingdata.basetotalmanhour) -
                    Number(totalnum);
                }
              }
              this.material_detail = res.data.data;
            } else {
              this.material_detail = [];
              this.$message({
                type: "error",
                message: res.data.info || "接口执行失败！",
              });
            }
          }
        });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      this.queryVo = util.funtrim(this.queryVo);
      let paddedDay = [];
      if (this.queryVo.planmonth.length > 0) {
        this.queryVo.planmonth.forEach((item) => {
          if (item < 10) {
            let times = item;
            item = String(times).padStart(2, "0");
            paddedDay.push(item);
          }
        });
      }
      let datas = {
        processserialnumber: this.queryVo.processserialnumber, //工序序号
        processcontent: this.queryVo.processcontent, //工序内容
        searchType: 1,
        productionstatus: this.queryVo.productionstatus.join(","), //任务状态
        jobnumber: this.queryVo.jobnumber, //工号
        partsdrawingnumber: this.queryVo.partsdrawingnumber, //部件图号
        componentdrawingnumber: this.queryVo.componentdrawingnumber, //零件图号
        processname: this.queryVo.processname, //工序名称
        planyear: this.queryVo.planyear
          ? new Date(this.queryVo.planyear).getFullYear() + ""
          : "", //年度
        planmonth: paddedDay.join(","), //月度 多选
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
          this.handleRowClickdata = {}; //清空行点击事件的数据
          this.material_detail = [], //清空报工记录数据
           this.DispatchworkList = []; //清空表单填写记录数据
            this.WeldingRecordList=[] //清空焊接记录数据
          if (res.status == 200) {
            if (res.data.status == 200) {
              if(res.data.data&&res.data.data.length>0){
                res.data.data.forEach((item) => { 
                  item.processserialnumberList=item.processserialnumber.split('-')
                  if(item.processserialnumberList[0]<2){
                    item.canStartStatus='1'
                  }
                });
              }
              this.tableData = res.data.data;
              this.isPagination.total = res.data.count;
            } else {
              this.tableData = [];
              this.isPagination.total = 0;
              this.$message({
                type: "error",
                message: res.data.info || "接口执行失败！",
              });
            }
          } else {
            this.tableData = [];
          }
        });
    },
    // 获取报工弹窗头部的数据
    get_queryDispatchOrderByOrderid() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/Material/queryDispatchOrderByOrderid",
          { 
            id: this.handleRowClickdata.id,
            detailid: this.handleRowClickdata.detailid,
          }
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              res.data.data.surplusnumber = res.data.data.basetotalmanhour;
              this.Reportingdata = res.data.data;
              // 默认查询上一次报工的备注 图片
              this.remark = res.data.data.remark || "";
              this.attachmentId = res.data.data.attachmentId || "";
            } else {
              this.teamsList = [];
              this.$message({ type: "error", message: res.data.info });
            }
          } else {
            this.teamsList = [];
          }
        });
    },
    // 获取物料齐套的数据
    get_queryMaterialKittingInfo() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryMaterialKittingInfo", {
          id: this.handleRowClickdata.id,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.KittingInfoList = res.data.data;
            } else {
              this.KittingInfoList = [];
              this.$message({ type: "error", message: res.data.info });
            }
          } else {
            this.KittingInfoList = [];
          }
        });
    },
    // 获取表单填写记录数据
    get_Data_template() {
      this.loading = true;
      let data = {
        datalist: [
          { name: "dispatchOrderId", value: this.selectData[0].id },
          { name: "qcTaskType", value: 2 },
        ],
        IsUsePagination: false,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter",
          this.$axiosdata(data)
        )
        .then((res) => {
          this.loading = false;
          if (res.status == 200) {
            this.FormrecordList = res.data.returnValue.result;
          } else {
            this.FormrecordList = [];
          }
        });
    },
    // 主列表 1调序申请 2报工  3物料齐套 4工艺流转卡
    inspectclick(e) {
      if (e == 1) {
        for (let index = 0; index < this.selectData.length; index++) {
          if (this.selectData[index].productionstatus != 0) {
            this.$message({
              type: "error",
              message: "只有状态为【未开始】的数据才可以申请调序，请重新选择！",
            });
            return;
          }
        }
        this.$refs.modaltiaoxu.handchange(true);
        let DispatchworkList =this.selectData.map(item=>{
          return {
            batchComponentorderId: item.batchComponentorderId, //零件订单批次id
            dispatchingOrderId: item.id, // 派工单id
            partorderplanid: item.partorderplanid, //部件计划id
            partsdrawingnumber: item.partsdrawingnumber, //部件图号
            partsdrawingname: item.partsdrawingname, //部件名称
            jobnumber: item.jobnumber, //工号
            componentdrawingnumber: item.componentdrawingnumber, //零件图号
            componentdrawingname: item.componentdrawingname, //零件名称
            processserialnumber: item.processserialnumber, //工序序号
            processname: item.processname, //工序名称
            adjustReason: "生产调序", //调序原因
            adjustSerialNumber: "", //调序工序序号
            projectname: item.projectname,
            processinfo: item.processinfo,
          }
        })
        this.DispatchworkList = DispatchworkList;
        setTimeout(() => {
          this.get_queryAdjustOrderList();
        }, 100);
      } else if (e == 2) {
       
        // this.reporttime = util.datachange();
        let processserialnumber=this.selectData[0].processserialnumberList[0]
        for (let index = 0; index < this.selectData.length; index++) {
          let item=this.selectData[index]
          if (item.productionstatus >= 2) {
            this.$message({
              type: "error",
              message:
                "只有状态为【未开始,执行中】的数据才可以报工，请重新选择！",
            });
            return;
          }
          //  if(item.canStartStatus != 1){
          //     this.$message({
          //       type: "error",
          //       message: "当前任务的开工状态是不可开工！",
          //     });return
          //   }
            if(item.processserialnumberList[0]!=processserialnumber&&this.selectData.length>1){
              this.$message({
                type: "error",
                message: "工序序号不一致，不允许批量报工！`",
              });return
            }
        }
        // if (this.is_welder && !this.selectData[0].executiveteam) {
        //   this.$message({
        //     type: "error",
        //     message: "该任务需要班组长进行报工！",
        //   });
        //   return;
        // }
         this.get_qcFormTemplateName(); //获取表单名称数据下拉
        this.$refs.modalpaigong.handchange(true);
        setTimeout(() => {
          this.queryRejectInspectionList(); // 获取查询焊材信息
          this.get_queryQcGroupItemdetail(); //获取报工记录
          this.get_queryDispatchOrderByOrderid(); //获取报工弹窗头部的数据
        }, 100);
      } else if (e == 3) {
       
        this.$refs.modalwlqt.handchange(true);
        setTimeout(() => {
          this.get_queryMaterialKittingInfo();
        }, 100);
      } else {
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
      }
    },
     // 根据当前登录人
    getDefaultLoginPersonAndTeam() {
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/bendReporting/bendReportingForWork/getDefaultLoginPersonAndTeam").then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                this.userid = res.data.data[0].id;
                this.getTeamUser(res.data.data[1][0].id)
              }
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "接口执行失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 根据班组id获取所有班组下的用户
    getTeamUser(id) {
     let datas = {
          FilterConditions: [
            {
              filterField: "ParentID",
              value: id,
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
               let arr=res.data.returnValue.result.filter(item=>item.momIsTeamLeader==1)
               let user = arr.find(item => item.id === this.userid)
               let username = user ? user.momCreateEdit_CreatedBy : arr[0].momCreateEdit_CreatedBy
               this.momIsTeamLeadername=username
            }
          });
    },
    // 主列表行点击事件
    handleRowClick(row) {
      this.handleRowClickdata = {...row};
      this.handleRowClickdata.momby12=row.momby12==null?'0':row.momby12
      this.get_queryQcGroupItemdetail();
      this.getqueryWeldReportList();
    },
    // 报工记录列表行点击事件
    handleRowClick_mater(row) {
      if (!row.isChecked) {
        this.material_detail.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
        this.FormrecordList = [];
        this.get_Data_template(); //获取数据模版列表
      }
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
      if (e.length > 0) {
        this.handleRowClickdata = e[e.length - 1];
      }
    },
  },
};
</script>
<style scoped>
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 15px;
}

.bujian_header > div > span:nth-child(1) {
  font-weight: 600;
}

.bujian_header > div {
  padding-right: 50px;
  padding-bottom: 15px;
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

.Reportingmodals_header > div > span {
  font-weight: 600;
}

.Reportingmodals_header > div {
  padding-right: 20px;
  padding-bottom: 10px;
}

.Reportingmodals_header {
  width: 100%;
  flex-wrap: wrap;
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
</style>
