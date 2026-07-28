<template>
  <div>
    <!-- 搜索栏-->
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view" style="padding-top: 0">
            <div>
              <span style="color: red">*</span> 部件图号：
              <el-select size="mini"
                style="width: 140px"
                @change="momcomponentdrawing_change"
                v-model="queryVo.momcomponentdrawing"
                filterable
                remote
                reserve-keyword
                placeholder="部件图号"
                :remote-method="drawingnumber_serach"
                :loading="momcomponentdrawing_loading"
              >
                <el-option
                  v-for="(item, index) in drawingnumberList"
                  :key="index"
                  :label="item.momcomponentdrawing"
                  :value="item.momcomponentdrawing"
                >
                </el-option>
              </el-select>
            </div>
            <div>
              零件名称
              <el-input
                style="width: 140px"
                v-model="queryVo.momcomponentname"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="零件名称"
                size="mini"
              ></el-input>
            </div>
            <div>
              零件编码
              <el-input
                style="width: 140px"
                v-model="queryVo.compcode"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="零件编码"
                size="mini"
              ></el-input>
            </div>
            <div>
              BOM版本
              <el-select size="mini"
                style="width: 140px"
                v-model="queryVo.momversionnumber"
                filterable
                clearable
                placeholder="BOM版本"
                @change="loadData(1)"
              >
                <el-option
                  v-for="(item, index) in momversionnumberList"
                  :key="index"
                  :label="item.momversionnumber"
                  :value="item.momversionnumber"
                >
                </el-option>
              </el-select>
            </div>
            <div>
              开始时间
              <el-date-picker size="mini"
                style="width: 180px"
                @change="loadData(1)"
                v-model="queryVo.searchtime1"
                type="date"
                placeholder="开始时间"
              >
              </el-date-picker>
            </div>
            <div>
              结束时间
              <el-date-picker size="mini"
                style="width: 180px"
                @change="loadData(1)"
                v-model="queryVo.searchtime2"
                type="date"
                placeholder="结束时间"
              >
              </el-date-picker>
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
    <!-- 主页表格 -->
    <div class="main-table">
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>BOM管理</h4>
        </div>
        <div class="fx fx-group">
          <el-button
            size="small"
            @click="inspectclick(1)"
            :disabled="selectData.length != 1"
            >查看工艺路线历史数据</el-button
          >
          <el-button
            size="small"
            @click="inspectclick(2)"
            :disabled="selectData.length == 0"
            >编辑零件类别</el-button
          >
        </div>
      </div>
      <!-- 表格主体  -->
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :handleRow="false"
          :Singlerow="true"
          isType="selection"
          :columns="columns"
          ref="multipleTable"
          :height="tableHeight"
          :table-data="tableData"
          @checkbox-change="handleRowClick"
          @handleRowClick="handleRowClick"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange"
        >
          <template slot="isoutsourcing" slot-scope="{ row }">
            <el-tag size="small" type="success" v-if="!row.isoutsourcing" effect="dark"
              >否</el-tag
            >
            <!-- <el-tag type="" v-if="row.yxfnumber>0&&row.yxfnumber<row.cdpsl" effect="dark">部分下发</el-tag> -->
            <el-tag size="small" type="danger" v-else effect="dark">是</el-tag>
          </template>
        </VTable>
      </div>
    </div>

    <!-- 查看详情弹窗 -->
    <modals
      ref="modal"
      modal_title="工艺路线信息"
      :disabled="disabled"
      :button_show="false"
      save_title="确 定"
      @cancellation="cancellation(1)"
      top="4vh"
      modal_width="95%"
      @save="saveclick"
    >
      <div :style="{height: tableHeight, overflow: 'auto'}">
        <el-form :model="Processroute" label-width="100px" class="fx fx-warp">
          <div style="width: 100%; justify-content: space-between" class="fx">
            <div class="flex header_view" style="padding-top: 0">
              <div>
                部件版本
                <el-select size="mini"
                  style="width: 140px"
                  v-model="Processroute.momversionnumber"
                  filterable
                  clearable
                  placeholder="部件版本"
                  @change="loadData(1)"
                >
                  <el-option
                    v-for="(item, index) in momversionnumberList2"
                    :key="index"
                    :label="item.momversionnumber"
                    :value="item.momversionnumber"
                  >
                  </el-option>
                </el-select>
              </div>
              <div>
                部件图号：
                <el-input
                  style="width: 130px"
                  disabled
                  v-model="Processroute.ssbjdh"
                  clearable
                  @keyup.enter.native="get_findProcessLineList(1)"
                  placeholder="部件图号"
                  size="mini"
                ></el-input>
              </div>
              <div>
                零件图号：
                <el-input
                  style="width: 130px"
                  v-model="Processroute.drawing"
                  clearable
                  @keyup.enter.native="get_findProcessLineList(1)"
                  placeholder="零件图号"
                  size="mini"
                ></el-input>
              </div>
              <div>
                零件名称
                <el-input
                  style="width: 130px"
                  v-model="Processroute.momcomponentname"
                  clearable
                  @keyup.enter.native="get_findProcessLineList(1)"
                  placeholder="零件名称"
                  size="mini"
                ></el-input>
              </div>
              <div>
                工艺文件
                <el-input
                  style="width: 130px"
                  v-model="Processroute.momfilenumbers"
                  clearable
                  @keyup.enter.native="get_findProcessLineList(1)"
                  placeholder="文件标识"
                  size="mini"
                ></el-input>
              </div>
            </div>
            <div class="fx">
              <div style="padding-right: 10px">
                <el-button size="mini" @click="Workinghoursprocessing"
                  >101工时处理</el-button
                >
              </div>
              <div style="padding-right: 10px">
                <el-button size="mini" @click="get_findProcessLineList(1)">筛选</el-button>
              </div>
              <div>
                <el-button
                  size="mini"
                  :disabled="detailtableData.length == 0"
                  @click="exportExcel"
                  >导出</el-button
                >
              </div>
            </div>
          </div>
        </el-form>
        <!-- @handleRowClick="handleRowClick_detail" -->
        <VTable
          :isBorder="true"
          :columns="detailcolumns"
          @checkbox-change="handleRowClick_detail"
           @handleRowClick="handleRowClick_detail"
          :handleRow="true"
          :Singlerow="true"
          isType="checkbox"
          height="35vh"
          :table-data="detailtableData"
          :isPagination="isPagination2"
          @handlePageSize="handlePageSize2"
          @handlePageNumber="handlePageNumber2"
        >
          <template slot="isoutsourcing" slot-scope="{ row }">
            <el-tag size="small" type="success" v-if="!row.isoutsourcing" effect="dark"
              >否</el-tag
            >
            <el-tag size="small" type="danger" v-else effect="dark">是</el-tag>
          </template>
          <template slot="momby9_slot" slot-scope="{ row }">
            <el-select
              style="width: 100%"
              @change="momLjLb_change(row)"
              v-model="row.momby9"
              filterable
              size="mini"
              placeholder="零件号分类"
            >
              <el-option label="自制件" value="0"></el-option>
              <el-option label="借用件" value="1"></el-option>
              <el-option label="标准件" value="2"></el-option>
            </el-select>
          </template>
          <template slot="momnewfilenumbers" slot-scope="{ row }">
            <el-input
              style="width: 98%"
              v-model="row.momnewfilenumbers"
              placeholder="工艺文件"
              size="mini"
              readonly
              @click.native="openFileSelectModal(row)"
            >
            <i slot="suffix" class="el-input__icon el-icon-circle-plus-outline" @click.stop="openFileSelectModal(row)"></i>
          </el-input>
          </template>
        </VTable>
        <el-table
          :data="detailtableData"
          v-show="false"
          :header-cell-style="tableHeaderColor"
          id="exportData"
        >
          <el-table-column
            align="center"
            prop="momversionnumber"
            label="部件版本"
          >
          </el-table-column>
          <el-table-column
            align="center"
            prop="momcomponentdrawing1"
            label="部件图号"
          >
          </el-table-column>
          <el-table-column align="center" prop="drawing" label="层级序号">
          </el-table-column>
          <el-table-column align="center" prop="drawing" label="零件图号">
          </el-table-column>
          <el-table-column align="center" prop="ljlb" label="零件类别">
          </el-table-column>
          <el-table-column align="center" prop="routeline" label="工艺路线">
          </el-table-column>
          <el-table-column
            align="center"
            prop="momProcessRoute"
            label="工艺路线"
          >
          </el-table-column>
          <el-table-column align="center" prop="xqs" label="需求数">
          </el-table-column>
          <el-table-column align="center" prop="momPlanQuantity" label="计划数">
          </el-table-column>
          <el-table-column align="center" prop="isoutsourcing" label="是否外购">
            <template slot-scope="{ row }">
              <span v-if="!row.isoutsourcing">否</span>
              <span v-else>是</span>
            </template>
          </el-table-column>
          <el-table-column align="center" prop="compname" label="零件名称">
          </el-table-column>
          <el-table-column
            align="center"
            prop="momnewfilenumbers"
            label="工艺文件"
          >
          </el-table-column>
        </el-table>
        <!-- 工艺流转卡 -->
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>工艺流转卡</h4>
        </div>
        <VTable
          :isBorder="true"
          :columns="material_columns"
          height="35vh"
          :table-data="material_detail"
        >
          <template slot="momqualitypoint" slot-scope="scope">
            <el-select
              style="width: 100%"
              @change="momqualitypoint_change(scope)"
              v-model="scope.row.momqualitypoint"
              filterable
              clearable
              placeholder="质检点"
            >
              <el-option label="H" value="H"></el-option>
              <el-option label="W" value="W"></el-option>
            </el-select>
          </template>
          <template slot="action" slot-scope="scope">
            <el-button
              type="danger"
              size="mini"
              @click.stop="Requestparameters(scope)"
              >查看请求参数</el-button
            >
          </template>
        </VTable>
      </div>
    </modals>

    <!-- 编辑零件类别 -->
    <modals
      ref="PartCategory"
      modal_title="编辑零件类别"
      save_title="保存"
      @cancellation="PartCategoryclose"
      top="4vh"
      modal_width="75%"
      @save="PartCategory_change"
    >
      <VTable
        :isBorder="true"
        :columns="PartCategory_columns"
        height="64vh"
        :table-data="selectData"
      >
        <template slot="newljlb" slot-scope="{ row }">
          <el-select size="mini"
            style="width: 140px"
            v-model="row.newljlb"
            filterable
            clearable
            placeholder="零件类别"
          >
            <el-option
              v-for="(item, index) in findLjLbList"
              :key="index"
              :label="item.momcomponenttypename"
              :value="item.momcomponenttypename"
            >
            </el-option>
          </el-select>
        </template>
      </VTable>
    </modals>

    <!-- 工艺文件选择弹窗 -->
    <FileSelectModal ref="fileSelectModal" @confirm="handleFileSelectConfirm" />
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import * as XLSX from "xlsx";
import FileSaver from "file-saver";
import VTable from "@/components/Table_Component/Table_Component.vue";
import FileSelectModal from "./FileSelectModal.vue";
export default {
  name: "HomeView",
  components: {
    modals,
    VTable,
    FileSelectModal,
  },
  data() {
    return {
      tableHeight: "",
      drawingnumberList: [], //部件图号下拉数据
      momversionnumberList: [], //版本下拉数据
      momversionnumberList2: [], //版本下拉数据
      momcomponentdrawing_loading: false, //下拉框loading
      handleRowClickdata: {}, //主列表行点击数据
      // 组列表筛选条件
      queryVo: {
        momcomponentdrawing: "", //部件图号
        momversionnumber: "", //版本
        momcomponentname: "", //零件名称
        compcode: "", //零件编码
        searchtime1: "",
        searchtime2: "",
      },
      Processroute: {
        ssbjdh: "", //部件图号
        drawing: "", //零件图号
        momcomponentname: "", //零件名称
        seqno: "", //层级码,
        momversionnumber: "", //版本
        momfilenumbers: "", //工艺文件
      },
      detailtableData: [], //弹窗主表列表数据
      tableData: [], //主列表数据
      findLjLbList: [], //零件类别下拉数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "转化时间",
          // sortable: true,
          width: "170",
          prop: "version",
          align: "center",
        },
        {
          label: "BOM版本",
          // sortable: true,
          width: "120",
          prop: "momversionnumber",
          align: "center",
        },
        {
          label: "部件图号",
          width: "160",
          prop: "momcomponentdrawing1",
          align: "center",
        },
        {
          label: "零件序号",
          width: "120",
          prop: "seqno",
          align: "center",
        },
        {
          label: "零件图号",
          width: "120",
          prop: "momcomponentdrawing",
          align: "center",
        },
        {
          label: "零件名称",
          width: "140",
          prop: "momcomponentname",
          align: "center",
        },
        {
          label: "零件类别",
          width: "140",
          prop: "ljlb",
          align: "center",
        },
        {
          label: "工艺路线",
          width: "140",
          prop: "routeline",
          align: "center",
        },
        {
          label: "是否外购件",
          width: "140",
          slot: "isoutsourcing",
          align: "center",
        },
        {
          label: "规格",
          width: "120",
          prop: "momspecification",
          align: "center",
        },
        {
          label: "材质",
          width: "120",
          prop: "mommaterial",
          align: "center",
        },
        {
          label: "壁厚",
          width: "120",
          prop: "momthick",
          align: "center",
        },
        {
          label: "设计数量",
          width: "120",
          prop: "qty",
          align: "center",
        },
        {
          label: "单重",
          width: "120",
          prop: "singleweight",
          align: "center",
        },
        {
          label: "总重",
          width: "120",
          prop: "sumweight",
          align: "center",
        },
        {
          label: "定额",
          width: "120",
          prop: "de",
          align: "center",
        },
        {
          label: "零件长度",
          width: "120",
          prop: "momcomponentlength",
          align: "center",
        },
        {
          label: "零件宽度",
          width: "120",
          prop: "momcomponentwidth",
          align: "center",
        },
        {
          label: "零件高度",
          width: "120",
          prop: "momcomponentheight",
          align: "center",
        },
        {
          label: "部件代号",
          width: "150",
          prop: "ssbjdh",
          align: "center",
        },
        {
          label: "工艺备注",
          width: "120",
          prop: "gybz",
          align: "center",
        },
        {
          label: "设计备注",
          width: "120",
          prop: "sjbz",
          align: "center",
        },
        {
          label: "工艺流转卡",
          width: "150",
          prop: "momby10",
          align: "center",
        },
        {
          label: "层级码",
          width: "130",
          prop: "momlevelcode",
          align: "center",
        },
        {
          label: "分批数量",
          width: "120",
          prop: "mombatchquantity",
          align: "center",
        },
        {
          label: "合批数量",
          width: "120",
          prop: "momlotquantity",
          align: "center",
        },
      ],
      // 零件类别弹窗表头数据
      PartCategory_columns: [
        {
          label: "零件图号",
          prop: "momcomponentdrawing",
          align: "center",
        },
        {
          label: "零件名称",
          prop: "momcomponentname",
          align: "center",
        },
        {
          label: "材质",
          prop: "mommaterial",
          align: "center",
        },
        {
          label: "规格",
          prop: "momspecification",
          align: "center",
        },
        {
          label: "旧零件类别",
          prop: "ljlb",
          align: "center",
        },
        {
          label: "新零件类别",
          prop: "newljlb",
          slot: "newljlb",
          align: "center",
        },
      ],
      // 查看工艺历史数据弹窗列表主表
      detailcolumns: [
      {
          label: "数据来源",
          prop: "dataly",
          align: "center",
        },
        {
          label: "部件版本",
          prop: "momversionnumber",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "momcomponentdrawing1",
          width: "120",
          align: "center",
        },
        {
          label: "层级序号",
          prop: "seqno",
          align: "center",
        },
        {
          label: "零件图号",
          prop: "drawing",
          width: "120",
          align: "center",
        },
        {
          label: "零件类别",
          prop: "ljlb",
          align: "center",
        },
        // momby9 零件号分类
        {
          label: "零件号分类",
          prop: "momby9",
          align: "center",
          slot: "momby9_slot",
          width: "120",
        },
        {
          label: "工艺路线",
          prop: "routeline",
          align: "center",
        },
        {
          label: "是否外购件",
          width: "120",
          slot: "isoutsourcing",
          align: "center",
        },
        {
          label: "零件名称",
          prop: "compname",
          align: "center",
        },
        {
          label: "文件号汇总",
          prop: "momfilenumbershz",
          width: "280",
          align: "center",
        },
        {
          label: "工艺标识",
          width: "280",
          slot: "momnewfilenumbers",
          align: "center",
        },
      ],
      // 工艺流转卡表头
      material_columns: [
        {
          label: "文件标识",
          width: "200",
          prop: "momfilenumbers",
          align: "center",
        },
        {
          label: "文件号",
          width: "120",
          prop: "momfilenumbershz",
          align: "center",
        },
        {
          label: "工序执行车间",
          width: "120",
          prop: "momprocedworkshop",
          align: "center",
        },
        {
          label: "工序序号",
          width: "120",
          prop: "momprocedurenumber",
          align: "center",
        },
        {
          label: "工序编码",
          width: "120",
          prop: "momprocedurecode",
          align: "center",
        },
        {
          label: "工序名称",
          width: "220",
          prop: "momprocedurename",
          align: "center",
        },
        {
          label: "工序内容",
          width: "220",
          prop: "momprocedurecontent",
          align: "center",
        },
        {
          label: "准结工时",
          width: "120",
          prop: "momzjmanhour",
          align: "center",
        },
        {
          label: "单件工时",
          width: "120",
          prop: "djgs",
          align: "center",
        },
        {
          label: "合计工时",
          width: "120",
          prop: "momhjmanhour",
          align: "center",
        },
        {
          label: "质检点",
          prop: "momqualitypoint",
          slot: "momqualitypoint",
          width: "150",
          align: "center",
        },
        {
          label: "资质要求",
          prop: "momaptitude",
          width: "120",
          align: "center",
        },
        {
          label: "设备类型",
          prop: "momequipmenttype",
          width: "120",
          align: "center",
        },
        {
          label: "支撑文件(热处理)",
          width: "150",
          prop: "momsupportingfileheat",
          align: "center",
        },
        {
          label: "支撑车间(焊接)",
          width: "150",
          prop: "momsupportingfilewl",
          align: "center",
        },
      ],
      material_detail: [], //工艺流转卡数据列表
      disabled: false, //按钮禁用
      loading: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 50,
        pageSizeOptions: [50,100, 200, 300, 500],
        total: 0,
      },
      isPagination2: {
        pageNumber: 1,
        pageSize: 15,
        pageSizeOptions: [15, 35, 50, 100],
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
        this.tableHeight = window.innerHeight - 170 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 170 + "px";
    this.queryVo.searchtime1 = util.datachange2() + " " + "00:00:00";
    this.queryVo.searchtime2 = util.datachange2() + " " + "23:59:59";
    this.get_drawingnumberList();
    this.loadData(); //获取主页面数据
  },
  methods: {
    // 导出数据
    exportExcel() {
      this.$Loading.service();
      this.selectData.forEach((item) => {
        if (item.momPlanTime) {
          item.momPlanTime = util.datachange2(item.momPlanTime);
        }
      });
      setTimeout(() => {
        var xlsxParam = { raw: true }; // 导出的内容只做解析，不进行格式转换
        let wb;
        const tableDom = document.querySelector("#exportData");

        // 步骤1：给表格提前设置居中样式（导出时继承，实现单元格字体居中）
        // 给表格所有单元格添加居中样式
        const allCells = tableDom.querySelectorAll("td, th");
        allCells.forEach((cell) => {
          cell.style.textAlign = "center"; // 水平居中
          cell.style.verticalAlign = "middle"; // 垂直居中（可选）
        });

        // 步骤2：表格转工作簿
        wb = XLSX.utils.table_to_book(tableDom, xlsxParam);
        const sheetName = wb.SheetNames[0]; // 获取第一个工作表名称
        const worksheet = wb.Sheets[sheetName];

        // 步骤3：手动设置列宽（!cols 数组对应每一列的宽度，按需求调整数组长度和值）
        // 格式：[{wch: 宽度值}, {wch: 宽度值}, ...]  wch：字符宽度单位
        // 示例：设置第1列宽15，第2列宽20，第3列宽18，后续列可按需添加
        worksheet["!cols"] = [
          { wch: 15 },
          { wch: 15 },
          { wch: 15 },
          { wch: 15 },
          { wch: 15 },
          { wch: 15 },
          { wch: 15 },
          { wch: 15 },
          { wch: 15 },
          { wch: 15 },
          { wch: 30 },
          { wch: 15 },
        ];

        // 步骤4：导出Excel
        var wbout = XLSX.write(wb, {
          bookType: "xlsx",
          bookSST: true,
          type: "array",
        });
        try {
          FileSaver.saveAs(
            new Blob([wbout], { type: "application/octet-stream" }),
            "工艺路线信息.xlsx"
          );
        } catch (e) {
          if (typeof console !== "undefined") {
            console.error("导出Excel失败：", e);
          }
        }
        return wbout;
      }, 300);
      setTimeout(() => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => {
          loadingInstance.close();
        });
        this.$message({ type: "success", message: "导出成功!" });
      }, 800);
    },
    // 101工时处理
    Workinghoursprocessing() {
       let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "http://10.81.132.31:6300/yuejun/esbService/esbDgHttpApi/gscl/" +
            this.Processroute.ssbjdh,
          {}
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({ type: "success", message: "操作成功！" });
            } else {
              this.$message({
                type: "error",
                message: res.data.msg || "修改失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 工艺流转卡列表 选择质检点事件
    momqualitypoint_change(scope) {
     let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/mom/BomController/updateProcessLineMxInfo",
          {
            id: scope.row.id,
            momqualitypoint: scope.row.momqualitypoint,
          }
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({ type: "success", message: "质检点修改成功" });
            } else {
              this.$message({
                type: "error",
                message: res.data.msg || "修改失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 零件类别弹窗关闭
    PartCategoryclose() {
      this.$refs.PartCategory.handchange(false);
    },
    // 零件类别弹窗保存
    PartCategory_change() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/mom/BomController/updateLjLbList",
          this.selectData
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({ type: "success", message: "保存成功" });
              this.PartCategoryclose();
              setTimeout(() => {
                this.loadData();
              }, 500);
            } else {
              this.$message({
                type: "error",
                message: res.data.msg || "后端接口异常，请联系管理员！",
              });
            }
          }
        });
    },
    // 零件号分类切换事件
    momLjLb_change(row) {
      if (!row.momby9 && row.momby9 !== 0) return;
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/mom/BomController/updateBomLjLb", {
          bomid: row.bomid,
          momby9: row.momby9,
        })
        .then((res) => {
          loadingInstance.close();
          if (res.data.code == "200") {
            this.$message.success("保存成功");
          } else {
            this.$message.error({
              message: res.data.msg || "后端接口异常，请联系管理员！",
            });
          }
        });
    },
    // 主列表部件图号选择事件
    momcomponentdrawing_change(e) {
      this.queryVo.momversionnumber = "";
      this.get_momversionnumber(e, 1);
      this.loadData(1);
    },
    // 工艺文件名称修改
    momfilenumbersnlur(e) {
      let datas = [
        {
          bomid:'73c9c2f9-4941-44df-bb06-c1a8b42bd9d7',
          id: e.id,
          momfilenumbers: e.momfilenumbers,
          momnewfilenumbers: e.momnewfilenumbers,
        },
      ];
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/mom/BomController/updateProcessRoutList",
          datas
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
              e.momfilenumbers = e.momnewfilenumbers;
            } else {
              e.momnewfilenumbers = e.momfilenumbers;
              this.$message({
                type: "error",
                message: res.data.msg || "执行保存工艺文件名称失败！",
              });
            }
          }
        });
    },
    // 打开文件选择弹窗
    openFileSelectModal(row) {
      this.$refs.fileSelectModal.open(row);
    },
    // 文件选择弹窗确认回调
    handleFileSelectConfirm({ row, fileNumbers }) {
      let datas = [
        {
          bomid: '73c9c2f9-4941-44df-bb06-c1a8b42bd9d7',
          id: row.id,
          momfilenumbers: row.momfilenumbers,
          momnewfilenumbers: fileNumbers,
        },
      ];
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/mom/BomController/updateProcessRoutList",
          datas
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
              row.momfilenumbers = fileNumbers;
              row.momnewfilenumbers = fileNumbers;
              this.$message({ type: "success", message: "工艺文件更新成功" });
            } else {
              this.$message({
                type: "error",
                message: res.data.msg || "执行保存工艺文件名称失败！",
              });
            }
          }
        });
    },
    // 部件图号搜索请求接口
    drawingnumber_serach(query) {
      if (query !== "") {
        this.get_drawingnumberList(query);
      }
    },
    //获取零件类别下拉数据
    get_findLjLbList() {
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/mom/BomController/findLjLbList", {
          momssbjguid: this.selectData[0].momssbjguid,
        })
        .then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.findLjLbList = res.data.data;
            } else {
              this.findLjLbList = [];
              this.$message({
                type: "error",
                message: res.data.msg || "后端接口异常，请联系管理员！",
              });
            }
          } else {
            this.findLjLbList = [];
          }
        });
    },
    //获取版本下拉数据
    get_momversionnumber(e, type) {
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/mom/BomController/findPartBBDraw", {
          momcomponentdrawing: e,
        })
        .then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
              if (type == 1) {
                this.momversionnumberList = res.data.data;
              } else {
                this.momversionnumberList2 = res.data.data;
              }
            } else {
              if (type == 1) {
                this.momversionnumberList = [];
              } else {
                this.momversionnumberList2 = [];
              }
              this.$message({
                type: "error",
                message: res.data.msg || "后端接口异常，请联系管理员！",
              });
            }
          } else {
            if (type == 1) {
              this.momversionnumberList = [];
            } else {
              this.momversionnumberList2 = [];
            }
          }
        });
    },
    //获取部件图号下拉数据
    get_drawingnumberList(query) {
      this.momcomponentdrawing_loading = true;
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/mom/BomController/findPartDraw", {
          momcomponentdrawing: query || "",
        })
        .then((res) => {
          this.momcomponentdrawing_loading = false;
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.drawingnumberList = res.data.data;
            } else {
              this.drawingnumberList = [];
              this.$message({
                type: "error",
                message: res.data.msg || "后端接口异常，请联系管理员！",
              });
            }
          } else {
            this.drawingnumberList = [];
          }
        });
    },
    //获取子表的数据
    get_Subtable(id) {
      this.material_detail = [];
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/mom/BomController/findProcessLineMxList",
          {
            id: id,
          }
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.material_detail = res.data.data;
            } else {
              this.material_detail = [];
              this.$message({
                type: "error",
                message: res.data.msg || "数据查询失败！" + res.data.code,
              });
            }
          } else {
            this.material_detail = [];
          }
        });
    },
    //获取弹窗主表数据
    get_findProcessLineList(e) {
      if (e == 1) {
        this.isPagination2.pageNumber = 1;
      }
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/mom/BomController/findProcessLineList/" + this.isPagination2.pageSize + "/" + this.isPagination2.pageNumber,
          this.Processroute
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              if (res.data.data) {
                res.data.data.forEach((item) => {
                  item.dataly=item.ssbjguid.includes("MX-")?'一体化':'T5'
                  item.isoutsourcing = item.routeline ? item.routeline.includes("外购") : false;
                  item.momnewfilenumbers = item.momfilenumbers;
                  item.momcomponentdrawinglist = item.ssbjdh.split("/");
                  item.momcomponentdrawing1 = item.momcomponentdrawinglist[0];
                });
              }
              this.detailtableData = res.data.data;
              this.isPagination2.total = res.data.totality;
            } else {
              this.detailtableData = [];
              this.isPagination2.total = 0;
              this.$message({
                type: "error",
                message: res.data.msg || "后端接口异常，请联系管理员！",
              });
            }
          }
        });
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 查看弹窗弹窗取消
    cancellation(e) {
      this.$refs.modal.handchange(false);
      this.detailtableData = [];
      this.material_detail = [];
      this.Processroute.drawing = "";
      this.Processroute.seqno = "";
      this.Processroute.momfilenumbers = "";
      this.isPagination.pageNumber = 1;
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
        if (!this.formtemplatesListdata) {
          this.$message({ type: "error", message: "请选择产线！" });
          return;
        }
        this.Datatemplate_data.forEach((item) => {
          item.lineId = this.formtemplatesListdata;
        });
        this.loading = true;
        this.disabled = true;
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/saveElbowClassPlan",
            this.Datatemplate_data
          )
          .then((res) => {
            this.loading = false;
            this.disabled = false;
            if (res.status != 500) {
              this.$message.success({ message: "排产成功！" });
              this.cancellation();
              this.isPagination.pageNumber = 1;
              this.loadData();
              setTimeout(() => {
                this.loadData();
              }, 500);
            }
          });
      }
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      if (e == 1 && !this.queryVo.momcomponentdrawing) {
        this.$message({ type: "error", message: "请选择部件图号进行查询！" });
        return;
      }
      let datas = {
        momversionnumber: this.queryVo.momversionnumber,
        momcomponentdrawing: this.queryVo.momcomponentdrawing,
        momlevelcode: this.queryVo.momlevelcode,
        momcomponentname: this.queryVo.momcomponentname, //零件名称
        compcode: this.queryVo.compcode, //零件编码
        searchtime1: this.queryVo.searchtime1,
        searchtime2: this.queryVo.searchtime2,
      };
      if (datas.searchtime1) {
        datas.searchtime1 =
          util.datachange2(datas.searchtime1) + " " + "00:00:00";
      }
      if (datas.searchtime2) {
        datas.searchtime2 =
          util.datachange2(datas.searchtime1) + " " + "23:59:59";
      }
      this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/mom/BomController/findBomList/" +
            this.isPagination.pageSize +
            "/" +
            this.isPagination.pageNumber,
          datas
        )
        .then((res) => {
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            this.handleRowClickdata = {}; //清空行点击事件的数据
            if (res.data.code == 200) {
              if (res.data.data) {
                res.data.data.forEach((item, index) => {
                  item.isoutsourcing = item.routeline
                    ? item.routeline.includes("外购")
                    : false;
                  item.momcomponentdrawinglist = item.ssbjdh.split("/");
                  item.momcomponentdrawing1 = item.momcomponentdrawinglist[0];
                });
              }
              this.tableData = res.data.data;
              this.isPagination.total = res.data.totality;
            } else {
              this.tableData = [];
              this.isPagination.total = 0;
              this.$message({
                type: "error",
                message: res.data.msg || "后端接口异常，请联系管理员！",
              });
            }
          } else {
            this.tableData = [];
            this.isPagination.total = 0;
          }
        });
    },

    // 1查看工艺路线历史数据 2编辑零件类别
    inspectclick(e) {
      if (e == 1) {
        this.$refs.modal.handchange(true);
        this.get_momversionnumber(this.Processroute.ssbjdh, 2);
        setTimeout(() => {
          this.get_findProcessLineList();
        }, 300);
      } else {
        this.get_findLjLbList();
        this.$refs.PartCategory.handchange(true);
      }
    },
    // 主列表行点击事件
    handleRowClick(row) {
      // if (!row.isChecked) {
      //   this.tableData.map((item) => {
      //     if (item.id != row.id) {
      //       this.$set(item, "isChecked", false);
      //     } else {
      //       this.$set(item, "isChecked", true);
      //     }
      //   });
      // }
      this.handleRowClickdata = row;
      this.Processroute.ssbjdh = row.momcomponentdrawing1;
      this.Processroute.momversionnumber = row.momversionnumber;
    },
    //   弹窗主列表行点击事件
    handleRowClick_detail(row) {
       if (!row.isChecked) {
          this.detailtableData.map((item) => {
            if (item.id != row.id) {
              this.$set(item, "isChecked", false);
            } else {
              this.$set(item, "isChecked", true);
            }
          });
          this.material_detail = []; //主表点击的时候先清空子表数据
      }
      this.get_Subtable(row.id);
    },
    // 重置主列表筛选条件
    resetForm() {
      this.queryVo = util.resetForm(this.queryVo);
      this.loadData(1);
    },
     //工艺路线主表 一页显示条数
     handlePageSize2(e) {
      this.isPagination2.pageSize = e;
      this.get_findProcessLineList(1);
    },
    // 工艺路线主表 页码
    handlePageNumber2(e) {
      this.isPagination2.pageNumber = e;
      this.get_findProcessLineList();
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
      e.forEach((item) => {
        item.newljlb = "";
      });
      this.selectData = e;
      if (e.length > 0) {
        this.Processroute.ssbjdh = e[0].momcomponentdrawing1;
        this.Processroute.momversionnumber = e[0].momversionnumber;
      }
    },
  },
};
</script>
<style scoped>
.el-table__fixed-right {
  height: 100% !important;
}
.el-tree--highlight-current .el-tree-node.is-current > .el-tree-node__content {
  color: #000;
  background-color: var(--Qcolor);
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
  /* margin: auto; */
  padding-top: 10px;
  padding-bottom: 0;
}

.header_view > div {
  margin-right: 20px;
  margin-bottom: 15px;
}

.el-table--mini {
  font-size: 13px;
}

.el-table__empty-text {
  line-height: 200px;
}

.el-icon-circle-plus-outline:hover {
  cursor: pointer;
}
</style>
