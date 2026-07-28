<template>
  <div style="font-size: 13px">
    <div>
      <div id="spmain">
        <!-- 搜索条件 -->
        <el-form
          size="mini"
          :inline="true"
          :model="formInline"
          class="MainHeader"
        >
          <div>
            <el-form-item label="项目名称">
              <el-input
                clearable
                placeholder="项目名称"
                style="width: 140px"
                @keyup.enter.native="search_click"
                v-model="formInline.momProjectName"
              ></el-input>
            </el-form-item>
            <el-form-item label="工作号">
              <el-input
                clearable
                placeholder="工作号"
                style="width: 140px"
                @keyup.enter.native="search_click"
                v-model.trim="formInline.momJobNumber"
              ></el-input>
            </el-form-item>
            <el-form-item label="部件图号">
              <el-input
                clearable
                placeholder="部件图号"
                style="width: 140px"
                @keyup.enter.native="search_click"
                v-model.trim="formInline.momPartsDrawingNumber"
              ></el-input>
            </el-form-item>
            <el-form-item label="部件名称">
              <el-input
                clearable
                placeholder="部件名称"
                style="width: 140px"
                @keyup.enter.native="search_click"
                v-model.trim="formInline.momPartsDrawingName"
              ></el-input>
            </el-form-item>
            <!-- <el-form-item label="质检模板">
                            <el-input clearable placeholder="质检模板" style="width: 140px" @keyup.enter.native="search_click"
                                v-model="formInline.momPartsDrawingNumber"></el-input>
                        </el-form-item>
                        <el-form-item label="质检标准">
                            <el-input clearable placeholder="质检标准" style="width: 140px" @keyup.enter.native="search_click"
                                v-model="formInline.momPartsDrawingNumber"></el-input>
                        </el-form-item> -->
            <!--  -->
            <el-form-item label="排料状态">
              <el-select
                clearable
                placeholder="排料状态"
                style="width: 140px"
                @change="getmindata"
                v-model="formInline.layoutStatus"
              >
                <el-option label="未排料" value="WPL"></el-option>
                <el-option label="部分排料" value="BFPL"></el-option>
                <el-option label="已完成排料" value="PLWC"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="建模状态">
              <el-select
                clearable
                placeholder="建模状态"
                style="width: 140px"
                @change="getmindata"
                v-model="formInline.hasModelRelation"
              >
                <el-option label="未建模" value="0"> </el-option>
                <el-option label="普通质检建模" value="1"> </el-option>
                <el-option label="探伤质检建模" value="2"> </el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="派工单时间">
              <el-date-picker
                v-model="formInline.dispatchDate"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
              >
              </el-date-picker>
            </el-form-item>
            <el-form-item label="装配计划">
              <el-select
                clearable
                placeholder="装配计划"
                style="width: 140px"
                @change="getmindata"
                v-model="formInline.assemblyPlanStatus"
                multiple
              >
                <el-option label="未完成" value="0"> </el-option>
                <el-option label="已完成" value="2"> </el-option>
              </el-select>
            </el-form-item>
          </div>
          <div>
            <!-- <router-link to="/FixedWelding">taas</router-link> -->
            <el-form-item>
              <button
                class="btn bgcolor"
                v-preventReClick
                icon="el-icon-search"
                @click="search_click"
              >
                筛选
              </button>
            </el-form-item>
          </div>
        </el-form>
      </div>
      <!-- 主数据 项目建模-->
      <div class="maindatasty">
        <div
          class="bordermain f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
        >
          <div
            style="
              display: flex;
              justify-content: flex-end;
              padding-bottom: 10px;
            "
          >
            <el-button
              type="primary"
              :disabled="Selectdata.length != 1"
              @click.stop="Viewingthelayout_diagram()"
              >排料图查看</el-button
            >
            <el-button
              type="primary"
              :disabled="Selectdata.length != 1"
              @click.stop="wgcl_click"
              >弯管常量</el-button
            >
            <el-button
              type="primary"
              :disabled="Selectdata.length != 1"
              @click.stop="zjgl_click()"
              >质检关联</el-button
            >
            <el-button
              type="primary"
              :disabled="Selectdata.length != 1"
              @click.stop="hfbh_click()"
              >焊缝建模</el-button
            >
            <el-button
              type="primary"
              :disabled="Selectdata.length != 1"
              @click.stop="Repairmodeling_click()"
              >返修建模</el-button
            >
          </div>
          <VTable
            :isBorder="true"
            isType="selection"
            :loading="loading"
            :columns="columns"
            :table-data="tableData"
            :isPagination="isPagination"
            height="78vh"
            @handlePageSize="handlePageSize"
            @handlePageNumber="handlePageNumber"
            @selection-change="handleSelectionChange"
          >
            <template slot="layoutStatus" slot-scope="{ row }">
              <el-tag
                v-if="row.layoutStatus == 'WPL'"
                type="warning"
                effect="dark"
                >未排料</el-tag
              >
              <el-tag v-if="row.layoutStatus == 'BFPL'" type="" effect="dark"
                >部分排料</el-tag
              >
              <el-tag
                v-if="row.layoutStatus == 'PLWC'"
                type="success"
                effect="dark"
                >已完成排料</el-tag
              >
              <!-- <span v-if="row.layoutStatus =='WPL'">未排料</span>
                        <span v-if="row.layoutStatus =='BFPL'">部分排料</span>
                        <span v-if="row.layoutStatus =='PLWC'">已完成排料</span> -->
            </template>
            <template slot="momOrderStatus" slot-scope="{ row }">
              <el-tag
                v-if="row.momOrderStatus == 'WXF'"
                type="warning"
                effect="dark"
                >未下发</el-tag
              >
              <el-tag
                v-if="row.momOrderStatus == 'SCDDXF'"
                type=""
                effect="dark"
                >生产订单下发</el-tag
              >
              <el-tag
                v-if="row.momOrderStatus == 'PGDXF'"
                type="success"
                effect="dark"
                >派工单下发</el-tag
              >
            </template>
            <template slot="assemblyPlanStatus" slot-scope="{ row }">
              <el-tag
                v-if="row.assemblyPlanStatus == '0'"
                type="warning"
                effect="dark"
                >未完成</el-tag
              >
              <el-tag v-if="row.assemblyPlanStatus == '2'" type="" effect="dark"
                >已完成</el-tag
              >
            </template>

            <template slot="planningStatus" slot-scope="{ row }">
              <el-tag
                v-if="row.planningStatus == '0'"
                type="warning"
                effect="dark"
                >未编制</el-tag
              >
              <el-tag v-if="row.planningStatus == '1'" type="" effect="dark"
                >部分编制</el-tag
              >
              <el-tag
                v-if="row.planningStatus == '2'"
                type="success"
                effect="dark"
                >已编制</el-tag
              >
            </template>
            <template slot="facStandardName" slot-scope="{ row }">
              <span v-if="row.qcProjectModelID">
                {{
                  row.qcProjectModelID["qcProjectModelID_facStandardName"]
                }}</span
              >
            </template>
            <template slot="qcTemplateNames" slot-scope="{ row }">
              <span v-if="row.qcProjectModelID">
                {{
                  row.qcProjectModelID.qcProjectModelID_qcTemplateNames
                }}</span
              >
            </template>

            <template slot="hasModelRelation" slot-scope="{ row }">
              <span v-if="row.hasModelRelation == 0">未关联</span>
              <span v-if="row.hasModelRelation == 1"> 已关联</span>
            </template>
            <!-- <template slot="option" slot-scope="{row}">
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                style="margin-right:10px" @click.stop="Viewingthelayout_diagram(row)">排料图查看</button>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                style="margin-right:10px" @click.stop="wgcl_click(row)">弯管常量</button>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                style="margin-right:10px" @click.stop="zjgl_click(row)">质检关联</button>
                            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                                @click.stop="hfbh_click(row)">焊缝编号</button>
                        </template> -->
          </VTable>
        </div>
      </div>
    </div>
    <!-- 质检模板关联匹配 -->
    <QualityAssociation
      @search_click="search_click"
      ref="qualityassociation"
    ></QualityAssociation>
    <!-- 质检委托 -->
    <QualityEntrust
      ref="qualityentrust"
      @search_click="search_click"
    ></QualityEntrust>
    <ConstModel ref="ConstModel"></ConstModel>
    <!-- 返修建模 -->
    <el-dialog
      title="返修建模"
      :close-on-click-modal="false"
      :visible.sync="RepairmodelingVisible"
      width="90%"
      top="4vh"
      :before-close="Repairmodelingclose"
    >
      <VTable
        :isBorder="true"
        :columns="Repairmodelingcolumns"
        :table-data="RepairmodelingList"
        :height="tableheight"
      >
       <template slot="weldCode" slot-scope="{ row }">
          <el-input
            placeholder="焊缝编号"
            type="text"
            maxlength="6"
            style="width: 98%"
            v-model.trim="row.weldCode"
          ></el-input>
        </template>
       <template slot="assemblyBatchNo" slot-scope="{ row }">
          <el-input
            placeholder="流程号"
            type="text"
            style="width: 98%"
            v-model.trim="row.assemblyBatchNo"
          ></el-input>
        </template>
         <template slot="groove" slot-scope="{ row }">
          <el-input
            placeholder="坡口形式"
            type="text"
            style="width: 98%"
            v-model.trim="row.groove"
          ></el-input>
        </template>
       <template slot="sdrawinglNumber" slot-scope="{ row }">
          <el-input
            placeholder="子材图号"
            type="text"
            maxlength="6"
            style="width: 98%"
            v-model.trim="row.sdrawinglNumber"
          ></el-input>
        </template>
        <template slot="sonMetal" slot-scope="{ row }">
          <el-input
            placeholder="子材材质"
            type="text"
            style="width: 98%"
            v-model.trim="row.sonMetal"
          ></el-input>
        </template>
        <template slot="sonMetalDiameter" slot-scope="{ row }">
          <el-input
            placeholder="子材外径"
            type="text"
            style="width: 98%"
            v-model.trim="row.sonMetalDiameter"
          ></el-input>
        </template>
        <template slot="sonMetalThickness" slot-scope="{ row }">
          <el-input
            placeholder="子材壁厚"
            type="text"
            style="width: 98%"
            v-model.trim="row.sonMetalThickness"
          ></el-input>
        </template>
         <template slot="sdrawingName" slot-scope="{ row }">
          <el-input
            placeholder="子材零件名称"
            type="text"
            style="width: 98%"
            v-model.trim="row.sdrawingName"
          ></el-input>
        </template>
        <template slot="pdrawingNumber" slot-scope="{ row }">
          <el-input
            placeholder="母材图号"
            type="text"
            maxlength="6"
            style="width: 98%"
            v-model.trim="row.pdrawingNumber"
          ></el-input>
        </template>
        <template slot="baseMetal" slot-scope="{ row }">
          <el-input
            placeholder="母材材质"
            type="text"
            style="width: 98%"
            v-model.trim="row.baseMetal"
          ></el-input>
        </template>
        <template slot="baseMetalDiameter" slot-scope="{ row }">
          <el-input
            placeholder="母材外径"
            type="text"
            style="width: 98%"
            v-model.trim="row.baseMetalDiameter"
          ></el-input>
        </template>
        <template slot="baseMetalThickness" slot-scope="{ row }">
          <el-input
            placeholder="母材壁厚"
            type="text"
            style="width: 98%"
            v-model.trim="row.baseMetalThickness"
          ></el-input>
        </template>
         <template slot="pdrawingName" slot-scope="{ row }">
          <el-input
            placeholder="母材零件名称"
            type="text"
            style="width: 98%"
            v-model.trim="row.pdrawingName"
          ></el-input>
        </template>
       
        <template slot="flawType" slot-scope="{ row }">
          <el-input
            placeholder="探伤方式"
            type="text"
            maxlength="6"
            style="width: 98%"
            v-model.trim="row.flawType"
          ></el-input>
        </template>
        
         <template slot="weldingMethod" slot-scope="{ row }">
          <el-input
            placeholder="焊接方法"
            type="text"
            style="width: 98%"
            v-model.trim="row.weldingMethod"
          ></el-input>
        </template>
         <template slot="weldTypeId" slot-scope="{ row }">
          <el-select
            v-model="row.weldTypeId"
            style="width: 98%"
            filterable
            @change="weldTypeIdchange(row)"
            clearable
            placeholder="请选择"
          >
            <el-option
              v-for="(item, index) in weldTypeIdList"
              :key="index"
              :label="item.momWeldTypeName"
              :value="item.id"
            >
            </el-option>
          </el-select>
        </template>
        <template slot="qcStandardId" slot-scope="{ row }">
          <el-select
            v-model="row.qcStandardId"
            style="width: 98%"
            @change="qcStandardIdchange(row)"
            filterable
            clearable
            placeholder="请选择"
          >
            <el-option
              v-for="(item, index) in qcStandardOpt"
              :key="index"
              :label="item.momLLevelCode"
              :value="item.id"
            >
            </el-option>
          </el-select>
        </template>
        <template slot="weldTotalNum" slot-scope="{ row }">
          <el-input
            placeholder="焊缝数量"
            type="text"
            maxlength="5"
            @input="(val) => handleCheckWeldSeamNumber(val, row)"
            style="width: 98%"
            v-model="row.weldTotalNum"
          ></el-input>
        </template>
        <template slot="flawNode" slot-scope="{ row }">
          <el-input
            placeholder="探伤节点"
            type="text"
            style="width: 98%"
            v-model.trim="row.flawNode"
          ></el-input>
        </template>
        <template slot="samplingProportion" slot-scope="{ row }">
          <el-input
            placeholder="探伤比例"
            type="text"
            @input="(val) => handleCheckInspectionRatio(val, row)"
            style="width: 98%"
            v-model="row.samplingProportion"
          ></el-input>
        </template>
        <template slot="action" slot-scope="{ row, index }">
          <el-button
            type="primary"
            @click.stop="Repairmodeling_change(row, index, 1)"
            >复制</el-button
          >
          <el-button
            type="danger"
            @click.stop="Repairmodeling_change(row, index, 2)"
            >删除</el-button
          >
        </template>
      </VTable>
      <span slot="footer" class="dialog-footer">
        <el-button class="btn" @click="Repairmodelingclose">取消</el-button>
        <el-button
          class="btn bgcolor"
          @click="Repairmodeling_saveclick"
          :loading="loading"
          >保存</el-button
        >
      </span>
    </el-dialog>
    <!-- 排料图查看列表 -->
    <el-dialog
      title="排料图查看"
      :close-on-click-modal="false"
      :visible.sync="dialogVisible"
      width="90%"
      top="4vh"
      :before-close="handleClose"
    >
      <el-table
        :data="markerList"
        :border="true"
        :header-cell-style="tableHeaderColor"
        height="68vh"
        ref="detailref"
        header-row-class-name="table-title"
        stripe
        @row-click="detailrowclick"
        @selection-change="(e) => detailrowclickChange(e)"
      >
        <el-table-column
          type="selection"
          align="center"
          width="45"
        ></el-table-column>
        <el-table-column align="center" type="index" width="50" label="序号">
        </el-table-column>
        <el-table-column
          align="center"
          width="120"
          label="零件图号"
          prop="momcomponentdrawingno"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="120"
          label="流程号"
          prop="momcodenumber"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="120"
          label="材质"
          prop="mommaterial"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="120"
          label="规格"
          prop="momspecification"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="120"
          label="排料状态"
          prop="layoutstatus"
          resizable
        >
          <template slot-scope="{ row }">
            <el-tag type="" effect="dark" v-if="row.layoutstatus == 0"
              >未排料</el-tag
            >
            <el-tag type="success" effect="dark" v-if="row.layoutstatus == 1"
              >已排料</el-tag
            >
            <el-tag type="warning" effect="dark" v-if="row.layoutstatus == 2"
              >待审批</el-tag
            >
          </template>
        </el-table-column>
        <el-table-column
          align="center"
          width="140"
          label="是否生成焊缝 "
          prop="momissynchf"
          resizable
        >
          <template slot-scope="{ row }">
            <el-tag type="success" effect="dark" v-if="row.momissynchf == 1"
              >是</el-tag
            >
            <el-tag type="warning" effect="dark" v-else>否</el-tag>
          </template>
        </el-table-column>
        <el-table-column
          align="center"
          width="140"
          label="是否生成派工单 "
          prop="momisgeneratedispatchorder"
          resizable
        >
          <template slot-scope="{ row }">
            <el-tag
              type="success"
              effect="dark"
              v-if="row.momisgeneratedispatchorder == 1"
              >是</el-tag
            >
            <el-tag type="warning" effect="dark" v-else>否</el-tag>
          </template>
        </el-table-column>
        <el-table-column
          align="center"
          width="140"
          label="是否生成订单 "
          prop="momisgenerateorder"
          resizable
        >
          <template slot-scope="{ row }">
            <el-tag
              type="success"
              effect="dark"
              v-if="row.momisgenerateorder == 1"
              >是</el-tag
            >
            <el-tag type="warning" effect="dark" v-else>否</el-tag>
          </template>
        </el-table-column>
        <el-table-column
          align="center"
          width="140"
          label="是否生成分批 "
          prop="momisgenerateorderbatch"
          resizable
        >
          <template slot-scope="{ row }">
            <el-tag
              type="success"
              effect="dark"
              v-if="row.momisgenerateorderbatch == 1"
              >是</el-tag
            >
            <el-tag type="warning" effect="dark" v-else>否</el-tag>
          </template>
        </el-table-column>
        <el-table-column
          align="center"
          width="90"
          label="排料人"
          prop="nester"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="160"
          label="排料时间"
          prop="nesttime"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="90"
          label="审核人"
          prop="momapprover"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="160"
          label="审核时间"
          prop="momapproverdate"
          resizable
        >
        </el-table-column>
      </el-table>
      <span slot="footer" class="dialog-footer">
        <el-button class="btn" @click="handleClose">取消</el-button>
        <el-button class="btn bgcolor" @click="saveclick" :loading="loading"
          >预览</el-button
        >
      </span>
    </el-dialog>
    <!-- 打印预览弹窗 -->
    <print ref="printdialog"></print>
  </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import QualityAssociation from "./QualityAssociation.vue";
import QualityEntrust from "./QualityEntrust.vue";
import ConstModel from "./ConstModel.vue";
import print from "@/components/print/print.vue";
import { parseTime } from "@/utils/tool";
export default {
  components: {
    VTable,
    QualityAssociation,
    QualityEntrust,
    ConstModel,
    print,
  },
  data() {
    return {
      RepairmodelingList: [], //返修建模列表
      RepairmodelingVisible: false, //返修建模弹窗
      tableheight: "", //返修建模表格高度
      qcStandardOpt: [], //质检标准下拉框数据

      workshopid: "", //车间ID
      //查询条件
      formInline: {
        momJobNumber: "",
        dispatchDate: [],
        assemblyPlanStatus: "",
        momPartsDrawingNumber: "",
        momProjectName: "",
        momPartsDrawingName: "",
        hasModelRelation: "",
        layoutStatus: "",
      }, //搜索的内容
      loading: false, //表格加载
      markerList: [], //已排料数据
      material_detailids: [], //排料图查看列表选中的数据
      dialogVisible: false, //排料图查看弹窗
      columns: [
        {
          label: "排料状态",
          prop: "layoutStatus",
          width: "120px",
          align: "center",
          slot: "layoutStatus",
        },
        {
          label: "派工单下发状态",
          prop: "momOrderStatus",
          width: "120px",
          align: "center",
          slot: "momOrderStatus",
        },
        {
          label: "装配计划",
          prop: "assemblyPlanStatus",
          width: "120px",
          align: "center",
          slot: "assemblyPlanStatus",
        },
        {
          label: "编制状态",
          prop: "planningStatus",
          width: "120px",
          align: "center",
          slot: "planningStatus",
        },
        {
          label: "工号",
          prop: "momJobNumber",
          align: "center",
          width: "120px",
        },
        {
          label: "项目名称",
          prop: "momProjectName",
          align: "center",
          width: "140px",
        },
        {
          label: "部件图号",
          prop: "momPartsDrawingNumber",
          align: "center",
          width: "140px",
        },

        {
          label: "部件名称",
          prop: "momPartsDrawingName",
          align: "center",
          width: "140px",
        },
        // {
        //     label: "车间",
        //     prop: "momWorkshopld",
        //     align: "center",
        //     with: '200px'
        // },
        {
          label: "滚动计划日期",
          prop: "scrollPlanDate",
          align: "center",
          // slot: 'scrollPlanDate',
          width: "150px",
        },
        {
          label: "制造标准",
          prop: "qcProjectModelID",
          align: "center",
          width: "140px",
          slot: "facStandardName",
        },
        {
          label: "质量模板",
          prop: "qcProjectModelID",
          align: "center",
          width: "200px",
          slot: "qcTemplateNames",
        },

        {
          label: "状态",
          prop: "momxfstatus",
          width: "200",
          align: "center",
        },
        // {
        //     label: "操作",
        //     prop: "option",
        //     align: "center",
        //     slot: 'option',
        //     width: '400px',
        //     fixed: 'right',
        // },
      ], //表格头
      Repairmodelingcolumns: [
        {
          label: "工号",
          prop: "jobNumber",
          width: "120px",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "partDrawingNumber",
          width: "120px",
          align: "center",
        },
          {
          label: "焊缝编号",
          slot: "weldCode",
          width: "130px",
          align: "center",
        },
         {
          label: "流程号",
          slot: "assemblyBatchNo",
          width: "150px",
          align: "center",
        },
         {
          label: "坡口形式",
          slot: "groove",
          width: "150px",
          align: "center",
        },
        {
          label: "子材图号",
          slot: "sdrawinglNumber",
          width: "130px",
          align: "center",
        },
        {
          label: "子材材质",
          slot: "sonMetal",
          width: "130px",
          align: "center",
        },
        {
          label: "子材外径",
          slot: "sonMetalDiameter",
          width: "130px",
          align: "center",
        },
        {
          label: "子材壁厚",
          slot: "sonMetalThickness",
          width: "130px",
          align: "center",
        },
        {
          label: "子材零件名称",
          slot: "sdrawingName",
          width: "170px",
          align: "center",
        },
        {
          label: "母材图号",
          slot: "pdrawingNumber",
          width: "130px",
          align: "center",
        },
        {
          label: "母材材质",
          slot: "baseMetal",
          width: "130px",
          align: "center",
        },
        {
          label: "母材外径",
          slot: "baseMetalDiameter",
          width: "130px",
          align: "center",
        },
         {
          label: "母材壁厚",
          slot: "baseMetalThickness",
          width: "130px",
          align: "center",
        },
        {
          label: "母材零件名称",
          slot: "pdrawingName",
          width: "170px",
          align: "center",
        },
        {
          label: "探伤方法",
          slot: "flawType",
          width: "130px",
          align: "center",
        },
        {
          label: "焊接方法",
          slot: "weldingMethod",
          width: "170px",
          align: "center",
        },
        {
          label: "焊缝类型",
          slot: "weldTypeId",
          width: "170px",
          align: "center",
        },
        {
          label: "检验标准",
          slot: "qcStandardId",
          width: "170px",
          align: "center",
        },
        {
          label: "焊缝数量",
          slot: "weldTotalNum",
          width: "130px",
          align: "center",
        },
        {
          label: "探伤节点",
          slot: "flawNode",
          width: "130px",
          align: "center",
        },
        {
          label: "探伤比例(%)",
          slot: "samplingProportion",
          width: "130px",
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
      weldTypeIdList:[], //焊缝类型下拉数据
      tableData: [], //表格数据
      isPagination: {
        //分页
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
      Selectdata: [],
      rowform: {},
    };
  },
  mounted() {
    // 监听浏览器窗口变化，动态计算表格高度，
    window.onresize = () => {
      return (() => {
        this.tableheight = window.innerHeight - 220 + "px";
      })();
    };
  },
  created() {
    this.tableheight = window.innerHeight - 220 + "px";
    //加载数据项目建模
    this.getmindata();
    this.getqcStandard();
    this.getweldTypeIdList()
  },
  methods: {
    // 选择检验标准后
    qcStandardIdchange(row){
      if(row.qcStandardId){
        this.qcStandardOpt.forEach(item => {
          if (item.id == row.qcStandardId) {
            row.qcStandardName = item.momLevelName
          }
        });
      }else{
        row.qcStandardName = ''
      }
    },
    // 选择焊缝类型后
    weldTypeIdchange(row) { 
      if(row.weldTypeId){
         this.weldTypeIdList.forEach(item => {
          if (item.id == row.weldTypeId) {
            row.weldTypeName = item.momWeldTypeName
          }
        });
      }else{
        row.weldTypeName = ''
      }
    },  
    // 返修建模 检验标准下拉框触发时赋值
    qcStandardOptchange(is, row) {
      if (is) {
        row.qcStandardOpt = this.qcStandardOpt;
      }
    },
    // 获取焊缝类型下拉数据
    getweldTypeIdList() {
      const query = {
        FilterConditions: [ ],
        SortConditions: [],
        IsUsePagination: false,
      };
      this.$post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmweldtypez_frm/extension/filter",
        query,
      ).then((res) => {
        this.weldTypeIdList = res.returnValue.result || [];
      });
    },
    // 获取检验标准
    getqcStandard() {
      const query = {
        FilterConditions: [
          {
            FilterField: "MomLevelSort",
            Compare: 0,
            Value: "1",
            Relation: 1,
            Expresstype: 0,
            Lbracket: "(",
            Rbracket: ")",
            relation: 0,
          },
        ],
        SortConditions: [],
        IsUsePagination: true,
        Pagination: {
          PageIndex: 1,
          PageSize: 20,
          PageCount: 0,
          TotalCount: 0,
        },
      };
      this.$post(
        "/api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter",
        query,
      ).then((res) => {
        this.qcStandardOpt = res.returnValue.result || [];
      });
    },

    // 焊缝编号(weldTotalNum)校验：仅允许输入整数，禁止所有非数字内容
    handleCheckWeldSeamNumber(inputVal, row) {
      let val = inputVal || "";
      // 核心过滤：只保留纯数字（彻底剔除中文/字母/小数点/符号/空格等所有非整数内容）
      val = val.replace(/[^\d]/g, "");
      // 用this.$set强制赋值，解决Vue2表格行数据响应式绑定失效问题（必加）
      this.$set(row, "weldTotalNum", val);
    },
    // 探伤比例统一处理：过滤非数字 + 0-100数值校验
    handleCheckInspectionRatio(inputVal, row) {
      let val = inputVal || "";
      // 1. 强过滤：仅保留数字和单个小数点，中文/字母/符号/全角标点全部过滤
      val = val.replace(/[^\d.]/g, "");
      // 2. 处理多小数点：只保留第一个，禁止12.3.4、..5这类非法格式
      if (val.split(".").length > 2) {
        val = val.substring(0, val.lastIndexOf("."));
      }

      // 3. 首位小数点补0：输入.6 → 0.6，符合数值输入习惯
      if (val.startsWith(".")) {
        val = "0" + val;
      }

      // 4. 业务刚需：限制仅保留1位小数（探伤比例够用，要2位则把slice(0,1)改slice(0,2)）
      if (val.includes(".")) {
        const [intPart, decPart] = val.split(".");
        val = `${intPart}.${(decPart || "").slice(0, 1)}`;
      }

      // 5. 数值范围严格校验：0-100，超100置100，小于0置0
      const numVal = val ? Number(val) : "";
      const finalVal =
        numVal === "" ? "" : numVal > 100 ? 100 : numVal < 0 ? 0 : numVal;

      // 6. 同步到表格行数据，完成双向绑定（无任何DOM操作，核心！）
      row.samplingProportion = finalVal;
    },
    // 返修建模列表操作 1复制 2删除
    Repairmodeling_change(row, index, type) {
      if (type == 1) {
        let datas={...row}
        datas.qcStandardId='' //检验标准id
        datas.qcStandardOpt=[],  //检验标准下拉框
        datas.weldingMethod='', //焊接方法
        this.RepairmodelingList.push(datas)
      } else if (type == 2) {
        this.RepairmodelingList.splice(index, 1);
      }
    },
    // 返修建模弹窗关闭
    Repairmodelingclose() {
      this.RepairmodelingVisible = false;
      this.RepairmodelingList = [];
    },
    // 保存返修建模
    Repairmodeling_saveclick() {
      if (this.RepairmodelingList.length == 0) {
        this.$message({ message: "暂无可保存的数据！", type: "error" });
        return;
      }
      for (let index = 0; index < this.RepairmodelingList.length; index++) {
        const item = this.RepairmodelingList[index];
        if (!item.weldCode) {
          this.$message({ message: "请选择第"+(index+1)+"行的焊缝编号！", type: "error" });
          return;
        }
        if (!item.assemblyBatchNo) {
          this.$message({ message: "请输入第"+(index+1)+"行的流程号！", type: "error" });
          return;
        }
        if (!item.groove) {
          this.$message({ message: "请输入第"+(index+1)+"行坡口形式！", type: "error" });
          return;
        }
        if (!item.pdrawingNumber) {
          this.$message({ message: "请输入第"+(index+1)+"行母材图号！", type: "error" });
          return;
        }
         if (!item.sdrawinglNumber) {
          this.$message({ message: "请输入第"+(index+1)+"行子材图号！", type: "error" });
          return;
        }
        if (!item.baseMetal) {
          this.$message({ message: "请输入第"+(index+1)+"行母材材质！", type: "error" });
          return;
        }
         if (!item.sonMetal) {
          this.$message({ message: "请输入第"+(index+1)+"行子材材质！", type: "error" });
          return;
        }
         if (!item.flawType) {
          this.$message({ message: "请输入第"+(index+1)+"行探伤方法！", type: "error" });
          return;
        }
         if (!item.weldingMethod) {
          this.$message({ message: "请输入第"+(index+1)+"行焊接方法！", type: "error" });
          return;
        }
         if (!item.weldTypeId) {
          this.$message({ message: "请选择第"+(index+1)+"行焊缝类型！", type: "error" });
          return;
        }
         if (!item.qcStandardId) {
          this.$message({ message: "请选择第"+(index+1)+"行检验标准！", type: "error" });
          return;
        }
         if (!item.weldTotalNum) {
          this.$message({ message: "请输入第"+(index+1)+"行焊缝数量！", type: "error" });
          return;
        }
        if (!item.samplingProportion) {
          this.$message({ message: "请输入第"+(index+1)+"行探伤比例！", type: "error" });
          return;
        }
      }
       const loading = this.$loading({
        lock: true,
        text: "保存中...",
        spinner: "el-icon-loading",
      });
      this.$post("/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/repair/createWeldQcTask",this.RepairmodelingList).then((res) => {
        loading.close();
        if (res.status != 500) {
          this.$message({ message: "保存成功！", type: "success" });
          this.Repairmodelingclose();
        }
      });
    },
    // 返修建模-查询数据
    async getrepairdata() {
      const loading = this.$loading({
        lock: true,
        text: "获取中...",
        spinner: "el-icon-loading",
      });
      let row=this.Selectdata[0]
      let res = await this.$get(
        "/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/repair/" + row.id,
      );
      loading.close();
       if (res && res.length > 0) {
        res.forEach(item=>{

          item.projectName=row.momProjectName,
          item.partOrderId=row.id,
          item.momWorkshopId=row.momWorkshopld,
          item.flawNode='返修后', //默认
          item.partDrawingNumber=row.momPartsDrawingNumber
          item.jobNumber=row.momJobNumber
        })
            this.RepairmodelingList = res||[]
        }else{
          this.RepairmodelingList = []
            // this.$message({ message: '返修建模数据查询失败', type: 'error' });
        }
    },
    // 点击返修建模
    Repairmodeling_click() {
      this.RepairmodelingVisible = true;
      setTimeout(() => {
        this.getrepairdata();
      }, 100);
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:30px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 拼法详情行点击事件
    detailrowclick(row) {
      this.markerList.forEach((item) => {
        if (item.id == row.id) {
          this.$nextTick(() => {
            this.$refs.detailref.toggleRowSelection(item, true);
          });
        } else {
          this.$nextTick(() => {
            this.$refs.detailref.toggleRowSelection(item, false);
          });
        }
      });
    },
    // 拼法详情选中的数据
    detailrowclickChange(e) {
      this.material_detailids = e;
    },
    // 排料图查看弹窗 预览按钮
    saveclick() {
      if (this.material_detailids.length == 0) {
        this.$message({ message: "请选择数据进行预览", type: "error" });
        return;
      }
      this.$refs.printdialog.print_close(true);
      let ids = [];
      this.material_detailids.forEach((item) => {
        ids.push(item.id);
      });
      this.$refs.printdialog.queryPrintDataByPljlbIds(ids.join(","));
      return;
    },
    // 排料图查看取消事件
    handleClose() {
      this.dialogVisible = false;
      this.markerList = [];
    },
    // 点击排料图查看
    async Viewingthelayout_diagram() {
      let row = this.Selectdata[0];
      const loading = this.$loading({
        lock: true,
        text: "获取中...",
        spinner: "el-icon-loading",
      });
      let res = await this.$get(
        "/api/dgmompt/dgmomgl/v1.0/Material/getSpellingData?momjobnumber=" +
          row.momJobNumber +
          "&mompartdrawno=" +
          row.momPartsDrawingNumber,
      );
      loading.close();
      if (res.status == 200) {
        if (res.data && res.data.length > 0) {
          this.markerList = res.data;
          this.dialogVisible = true;
        } else {
          this.$message({ message: "暂无数据可查看！", type: "error" });
        }
      }
    },
    // 获取当前用户车间信息
    async getDefaultCJInfo() {
      let res = await this.$get(
        "/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo",
      );
      // console.log('获取车间信息',res)
      if (res.status == 200) {
        if (res.data && res.data.length > 0) {
          this.workshopid = res.data[0].id;
        }
      }
    },

    //加载数据
    async getmindata() {
      this.loading = true;
      // 请求前封装参数格式调用
      let data = {
        datalist: [],
        IsUsePagination: true,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      let SortConditions = [{ sortField: "momProjectPlan", sortType: "Desc" }];
      for (var i in this.formInline) {
        if (i === "dispatchDate" && this.formInline[i].length > 0) {
          data.datalist.push({
            multiple: true,
            name: i,
            value: this.formInline[i].map((item) =>
              parseTime(item, "{y}-{m}-{d} {h}:{i}:{s}"),
            ),
            Compare: 3,
          });
        } else if (Array.isArray(this.formInline[i])) {
          if (this.formInline[i].length > 0) {
            data.datalist.push({
              name: i,
              value: Array.isArray(this.formInline[i])
                ? this.formInline[i].join(",")
                : this.formInline[i],
              Compare:
                i == "momProjectName" ||
                i == "momJobNumber" ||
                i == "momPartsDrawingNumber" ||
                i == "momPartsDrawingName"
                  ? 6
                  : 0,
            });
          }
        } else {
          if (this.formInline[i]) {
            data.datalist.push({
              name: i,
              value: this.formInline[i],
              Compare:
                i == "momProjectName" ||
                i == "momJobNumber" ||
                i == "momPartsDrawingNumber" ||
                i == "momPartsDrawingName"
                  ? 6
                  : 0,
            });
          }
        }
      }
      // 调用参数封装方法
      let res = await this.$post(
        "/api/dgmompt/dgmomgl/v1.0/scrollplan_frm/extension/filter",
        this.$Axiosdata(data, SortConditions),
      );
      this.loading = false;
      if (res.returnValue) {
        this.tableData = res.returnValue.result || [];
        this.isPagination.total = res.returnValue.pagination.totalCount;
      }
    },
    // 质检关联打开质检关联弹框
    zjgl_click() {
      let row = this.Selectdata[0];
      this.rowform = row;
      // 102车间执行判断
      // if(row.momWorkshopld=='14720016-072c-4752-8a16-d37d1ad866af'&&row.layoutStatus=='WPL'){
      //     this.$message({message: '当前部件订单排料状态不为已排料，请联系技术组进行排料',type: 'error'});
      //     return
      // }
      if (
        row.momWorkshopld == "14720016-072c-4752-8a16-d37d1ad866af" &&
        row.momOrderStatus == "WXF"
      ) {
        this.$message({
          message: "当前派工单未下发，请联系技术组进行下发！",
          type: "error",
        });
        return;
      }
      this.$refs.qualityassociation.init(row);
    },
    //焊缝编号
    hfbh_click() {
      this.$refs.qualityentrust.init(this.Selectdata[0]);
    },
    wgcl_click() {
      this.$refs.ConstModel.init(this.Selectdata[0]);
    },
    // 获取选中的ids
    handleSelectionChange(e) {
      this.idsTablelist = e;
      let ids = [];
      e.length &&
        e.forEach((item) => {
          ids.push(item.id);
        });
      this.ids = e;
      this.Selectdata = e;
    },
    //改变页码
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.getmindata();
    },
    // 一页显示条数
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.getmindata();
    },
    //搜索
    search_click(e) {
      this.getmindata();
      // if (e == 1) {
      //     this.hfbh_click(this.rowform)
      // } else {
      //     this.getmindata()
      // }
    },
  },
};
</script>
<style scoped>
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 15px;
}
#spmain {
  padding: 20px 30px 0px;
}

.maindatasty {
  background-color: #f7f7f7;
  padding: 7px;

  .bordermain {
    border-radius: 10px;
    min-height: 700px;
  }
}

.MainHeader {
  display: flex;
  justify-content: space-between;
}
</style>
