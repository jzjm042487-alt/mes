<template>
  <div>
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form
          :model="queryVo"
          @submit.native.prevent
          label-width="100px"
          class="fx fx-warp"
        >
          <div class="flex header_view">
            <div>
              项目名称：
              <el-input
                style="width: 140px"
                v-model="queryVo.momProjectName"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="项目名称"
                size="mini"
              ></el-input>
            </div>
            <div>
              工号：
              <el-input
                style="width: 140px"
                v-model="queryVo.momJobNumber"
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
                v-model="queryVo.momPartsDrawingNumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="部件图号"
                size="mini"
              ></el-input>
            </div>
            <div>
              部件名称：
              <el-input
                style="width: 140px"
                v-model="queryVo.momPartsDrawingName"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="部件名称"
                size="mini"
              ></el-input>
            </div>
            <div>
              建模状态：
              <el-select
                style="width: 140px"
                v-model="queryVo.hasModelRelation"
                @change="loadData(1)"
                filterable
                clearable
                size="mini"
                placeholder="建模状态"
              >
                <el-option label="未建模" value="0"></el-option>
                <el-option label="普通质检建模" value="1"></el-option>
                <el-option label="探伤质检建模" value="2"></el-option>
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
    <div >
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>部件计划</h4>
        </div>
        <div class="fx fx-group"></div>
      </div>
      <input
        type="file"
        ref="uploadref"
        style="display: none"
        accept=".xlsx"
        @change="handleFileUpload"
      />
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
          @checkbox-change="handleRowClick"
          @handleRowClick="handleRowClick"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange"
        >
          <template slot="hasModelRelation" slot-scope="{ row }">
            <span v-if="row.hasModelRelation == '0'">未建模</span>
            <span v-if="row.hasModelRelation == '1'">普通质检建模</span>
            <span v-if="row.hasModelRelation == '2'">探伤质检建模</span>
          </template>
          <template slot="qcProjectModelID" slot-scope="{ row }">
            <span v-if="row.qcProjectModelID">
              {{
                row.qcProjectModelID["qcProjectModelID_facStandardName"] || "-"
              }}</span
            >
          </template>
        </VTable>
      </div>
    </div>
    <!-- 焊缝详情 -->
    <div
      class="flex"
      style="
        padding-bottom: 15px;
        width: 98%;
        margin: auto;
        justify-content: space-between;
      "
    >
      <div style="width: 100%">
        <div class="table-header fx-b-c" style="padding: 0px">
          <div class="fx" style="align-items: baseline">
            <span class="f-title-icon f-text-orna-bill">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>焊缝详情</h4>
          </div>
          <div class="fx">
            <!-- <div v-if="handleRowClickdata.id">
              <el-upload
                action
                :limit="1"
                ref="rawmateriauploadref2"
                :show-file-list="false"
                :http-request="Uploadimg"
                :file-list="fileListimg"
              >
                <el-button size="small">图片上传</el-button>
              </el-upload>
            </div> -->
            <!-- <div v-if="handleRowClickdata.id" style="margin-left: 10px">
              <el-upload
                action
                :limit="1"
                :show-file-list="false"
                :http-request="getExcelyuancail"
                :file-list="fileListyuancail"
              >
                <el-button size="small" size="small">导入</el-button>
              </el-upload>
            </div> -->
            <!-- <el-button
              size="small"
              style="margin-left: 10px"
              @click="download(1)"
              size="small"
              >模版下载</el-button
            > -->
            <el-button
              size="small"
              :disabled="material_detail.length == 0"
              style="margin-left: 10px"
              @click="download(4)"
              >导入</el-button
            >
            <el-button
              size="small"
              :disabled="material_detail.length == 0"
              style="margin-left: 10px"
              @click="download(2)"
              >已维护导出</el-button
            >
            <el-button
              size="small"
              :disabled="material_detail.length == 0"
              style="margin-left: 10px"
              @click="download(3)"
              >原始数据导出</el-button
            >
            <el-button
              size="small"
              :disabled="material_detail.length == 0"
              @click="weldModelingConfig104"
              >保存</el-button
            >
          </div>
        </div>
        <div v-loading="loading" element-loading-text="加载中...">
          <!--  @row-click="handleRowClick_mater" -->
          <el-table
            :data="material_detail"
            :border="true"
            :height="tableHeight"
            :header-cell-style="tableHeaderColor"
            header-row-class-name="table-title"
            stripe
          >
            <!-- <el-table-column width="50" label="选择" align="center">
                            <template slot-scope="{ row }">
                                <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
                            </template>
                        </el-table-column> -->
            <!-- <el-table-column align="center" fixed="left" type="index" width="50" label="序号"></el-table-column> -->
            <el-table-column
              align="center"
              label="工序焊缝ID"
              width="150"
              prop="weldDetailId"
              resizable
            >
            </el-table-column>
            <el-table-column
              align="center"
              label="焊缝编号"
              width="120"
              prop="weldNo"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.weldNo"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="焊缝内容"
              width="150"
              prop="weldContext"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.weldContext"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            
             <el-table-column
              align="center"
              label="焊缝类型"
              width="150"
              prop="weldTypeName"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.weldTypeName"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="母材图号"
              width="160"
              prop="pdrawing"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.pdrawing"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="母材序号"
              width="150"
              prop="pseqNo"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.pseqNo"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="母材材质"
              width="150"
              prop="pmrl"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.pmrl"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="母材规格"
              width="150"
              prop="pspec"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.pspec"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="子材图号"
              width="160"
              prop="sdrawing"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.sdrawing"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="子材序号"
              width="150"
              prop="sseqNo"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.sseqNo"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="子材材质"
              width="150"
              prop="smrl"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.smrl"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="子材规格"
              width="150"
              prop="sspec"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.sspec"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="坡口形式"
              width="150"
              prop="pkxs"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.pkxs"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="焊缝数量"
              width="150"
              prop="weldsNumber"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model.number="row.weldsNumber"
                  oninput="value = value.replace(/[^\d]/g,'');if(value > 100) value = 100;if(value < 0 || value == '' || value == null) value = 0;"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="焊接方法"
              width="150"
              prop="weldMethod"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.weldMethod"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="热处理前探伤方法"
              width="200"
              prop="beforeHtDesc"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  type="textarea"
                  :rows="2"
                  style="width: 97%"
                  v-model="row.beforeHtDesc"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="第一次热处理后探伤方法"
              width="200"
              prop="afterHt1Desc"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.afterHt1Desc"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="第二次热处理后探伤方法"
              width="200"
              prop="afterHt2Desc"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.afterHt2Desc"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="第三次热处理后探伤方法"
              width="200"
              prop="afterHt3Desc"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.afterHt3Desc"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <!-- <el-table-column
              align="center"
              label="第四次热处理后探伤方法"
              width="200"
              prop="afterHt4Desc"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.afterHt4Desc"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="第五次热处理后探伤方法"
              width="200"
              prop="afterHt5Desc"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.afterHt5Desc"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column> -->
            <el-table-column
              align="center"
              label="水压后探伤方法"
              width="200"
              prop="afterWpDesc"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.afterWpDesc"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
          </el-table>
          <div v-show="false">
            <el-table
              :data="newmaterial_detail"
              :border="true"
              id="exportData"
              :height="tableHeight"
              :header-cell-style="tableHeaderColor"
              header-row-class-name="table-title"
              stripe
            >
              <el-table-column
                align="center"
                label="工序焊缝ID"
                width="150"
                prop="weldDetailId"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="焊缝编号"
                width="120"
                prop="weldNo"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="焊缝内容"
                width="150"
                prop="weldContext"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="焊缝类型"
                width="150"
                prop="weldTypeName"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="母材图号"
                width="150"
                prop="pdrawing"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="母材序号"
                width="150"
                prop="pseqNo"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="母材材质"
                width="150"
                prop="pmrl"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="母材规格"
                width="150"
                prop="pspec"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="子材图号"
                width="150"
                prop="sdrawing"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="子材序号"
                width="150"
                prop="sseqNo"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="子材材质"
                width="150"
                prop="smrl"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="子材规格"
                width="150"
                prop="sspec"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="坡口形式"
                width="150"
                prop="pkxs"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="焊缝数量"
                width="150"
                prop="weldsNumber"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="焊接方法"
                width="150"
                prop="weldMethod"
                resizable
              >
              </el-table-column>

              <el-table-column
                align="center"
                label="热处理前探伤方法"
                width="200"
                prop="beforeHtDesc"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="第一次热处理后探伤方法"
                width="200"
                prop="afterHt1Desc"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="第二次热处理后探伤方法"
                width="200"
                prop="afterHt2Desc"
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="第三次热处理后探伤方法"
                width="200"
                prop="afterHt3Desc"
                resizable
              >
              </el-table-column>
              <!-- <el-table-column
                align="center"
                label="第四次热处理后探伤方法"
                width="200"
                prop="afterHt4Desc"
                resizable
                >
                </el-table-column>
                <el-table-column
                align="center"
                label="第五次热处理后探伤方法"
                width="200"
                prop="afterHt5Desc"
                resizable
                >
                </el-table-column> -->
              <el-table-column
                align="center"
                label="水压后探伤方法"
                width="200"
                prop="afterWpDesc"
                resizable
              >
              </el-table-column>
            </el-table>
            <el-table
              :data="datalist"
              :border="true"
              id="exportData2"
              :height="tableHeight"
              :header-cell-style="tableHeaderColor"
              header-row-class-name="table-title"
              stripe
            >
              <el-table-column align="center" label="工号" prop="" resizable>
              </el-table-column>
              <el-table-column
                align="center"
                label="部件图号"
                prop=""
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="探伤方法"
                prop=""
                resizable
              >
              </el-table-column>
              <el-table-column
                align="center"
                label="验收标准"
                prop=""
                resizable
              >
              </el-table-column>
              <el-table-column align="center" label="级别" prop="" resizable>
              </el-table-column>
            </el-table>
          </div>
        </div>
      </div>
    </div>
  </div>
  </div>
</template>
<script>
// import { read, utils } from "xlsx";
// import * as XLSX from "xlsx";
import XLSX from "sheetjs-style"; // 或 'sheetjs-style'
import axios from "axios";
import FileSaver from "file-saver";
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import ExcelJS from "exceljs";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "HomeView",
  components: { modals, VTable },
  data() {
    return {
      formData: "", //获取xlsx的文件
      fileListimg: [],
      datalist: [],
      tableHeight: "",
      handleRowClickdata: {}, //主列表行点击数据
      // 组列表筛选条件
      queryVo: {
        momProjectName: "", //项目名称
        momJobNumber: "", //工号
        momPartsDrawingNumber: "", //部件图号
        momPartsDrawingName: "", //部件名称
        hasModelRelation: "", //建模状态 0未建模 1普通建模 2探伤建模
      },
      weldProductionMsg: [], //焊缝产品信息104
      monthArr: [], //获取今年的所有月份
      material_detail: [], //明细数据列表
      newmaterial_detail: [], //最终要导出的数据
      originalDataList: [], //明细列表原始数据列表
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      fileListyuancail: [], //上传文件数据
      columns: [
        {
          label: "建模状态",
          slot: "hasModelRelation",
          align: "center",
        },
        {
          label: "工号",
          prop: "momJobNumber",
          align: "center",
        },
        {
          label: "项目名称",
          prop: "momProjectName",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "momPartsDrawingNumber",
          align: "center",
        },
        {
          label: "部件名称",
          prop: "momPartsDrawingName",
          align: "center",
        },
        {
          label: "制造标准",
          slot: "qcProjectModelID",
          align: "center",
        },
      ],
      loading: false,
      loading2: false,
      uploading: false,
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
    // 监听浏览器窗口变化，动态计算表格高度，
    window.onresize = () => {
      return (() => {
        this.tableHeight = window.innerHeight - 400 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 400 + "px";
    this.loadData(); //获取主页面数据
  },
  methods: {
    async handleFileUpload(e) {
      let loadingInstance = this.$Loading.service();
      const file = e.target.files[0];
      if (!file) return;
      try {
        const workbook = new ExcelJS.Workbook();
        const arrayBuffer = await file.arrayBuffer();
        await workbook.xlsx.load(arrayBuffer);
        // 遍历所有 sheet（逻辑与原代码一致）
        for (const sheet of workbook.worksheets) {
          const name = sheet.name.toLowerCase();
          // 处理 sheet1 和 sheet2 数据上传
          if (name === "探伤委托") {
            const data = [];
            sheet.eachRow((row) => {
              data.push(row.values.slice(1));
            });
            let resultlist = [];
            const headers = data[0];
            for (let i = 1; i < data.length; i++) {
              const row = data[i];
              const obj = {};
              headers.forEach((header, index) => {
                obj[header] =
                  row[index] !== null && row[index] !== undefined
                    ? row[index]
                    : "";
              });
              // 映射到目标对象结构 pName 母材名称 sName  子材名称
              resultlist.push({
                weldDetailId: obj["工序焊缝ID"],
                partsOrderId: this.handleRowClickdata.id,
                pseqNo: obj["母材序号"],
                sseqNo: obj["子材序号"],
                weldNo: obj["焊缝编号"],
                pdrawing: obj["母材图号"],
                pmrl: obj["母材材质"],
                pspec: obj["母材规格"],
                smrl: obj["子材材质"],
                sspec: obj["子材规格"],
                sdrawing: obj["子材图号"],
                weldContext: obj["焊缝内容"],
                weldTypeName:obj["焊缝类型"],
                weldMethod: obj["焊接方法"],
                pkxs: obj["坡口形式"],
                weldsNumber: obj["焊缝数量"],
                beforeHtDesc: obj["热处理前探伤方法"],
                afterHt1Desc: obj["第一次热处理后探伤方法"],
                afterHt2Desc: obj["第二次热处理后探伤方法"],
                afterHt3Desc: obj["第三次热处理后探伤方法"],
                afterHt4Desc: "", // 原始数据中无此列，默认为空
                afterHt5Desc: "", // 原始数据中无此列，默认为空
                afterWpDesc: obj["水压后探伤方法"], // 注意：原始表头是"水压后探伤方法"，与目标属性匹配
              });
            }
            this.material_detail = resultlist;
          }
          if (name === "产品信息") {
            const data = [];
            sheet.eachRow((row) => {
              data.push(row.values.slice(1));
            });
            let datalist = [];
            for (let i = 1; i < data.length; i++) {
              const item = data[i]; // 当前数据行
              // 按索引对应赋值，缺失的元素用null/空值兜底
              datalist.push({
                partsOrderId: this.handleRowClickdata.id, // 固定值
                jobNumber: item[0] !== undefined ? item[0] : null, // 对应"工号"（索引0）
                partsDrawingNumber: item[1] !== undefined ? item[1] : null, // 对应"部件图号"（索引1）
                weldMethod: item[2] !== undefined ? item[2] : null, // 对应"探伤方法"（索引2）
                standardName: item[3] !== undefined ? item[3] : null, // 对应"验收标准"（索引3）
                levelCode: item[4] !== undefined ? item[4] : null, // 对应"级别"（索引4）
              });
            }
            this.weldProductionMsg = datalist;
          }
          // 处理 sheet3 图片上传
          if (name === "产品图片") {
            const images = [];
            sheet.getImages().forEach((image) => {
              const img = workbook.getImage(image.imageId);
              // 调用工具函数（需用 this 指向 methods 中的函数）
              const base64 = `data:image/${
                img.extension
              };base64,${this.arrayBufferToBase64(img.buffer)}`;
              images.push(base64);
            });

            // 循环上传图片
            for (const base64Img of images) {
              const blob = this.base64ToBlob(base64Img);
              const formData = new FormData();
              formData.append("files", blob, "excel_image.png");
              this.formData = formData;
            }
          }
        }

        this.$nextTick(() => {
          loadingInstance.close();
        });
      } catch (err) {
        if (err.response) {
          // console.error("接口状态码：", err.response.status);
          // console.error("接口响应：", err.response.data);
        }
        this.$nextTick(() => {
          loadingInstance.close();
        });
        alert(`上传失败：${err.message || "未知错误"}`);
      } finally {
        this.$nextTick(() => {
          loadingInstance.close();
        });
      }
    },

    // 4. base64 转 Blob 工具函数（定义在 methods 中）
    base64ToBlob(base64Data) {
      const parts = base64Data.split(",");
      const byteString = atob(parts[1]);
      const mimeString = parts[0].match(/:(.*?);/)[1];
      const ab = new ArrayBuffer(byteString.length);
      const ia = new Uint8Array(ab);
      for (let i = 0; i < byteString.length; i++) {
        ia[i] = byteString.charCodeAt(i);
      }
      return new Blob([ab], { type: mimeString });
    },

    // 5. ArrayBuffer 转 base64 工具函数（定义在 methods 中）
    arrayBufferToBase64(buffer) {
      let binary = "";
      const bytes = new Uint8Array(buffer);
      for (let i = 0; i < bytes.byteLength; i++) {
        binary += String.fromCharCode(bytes[i]);
      }
      return window.btoa(binary);
    },
    // 上传图片 请求后台接口
    async upload_request() {
      let that = this;
      // that.$Loading.service();
      // const formData = new FormData();
      // formData.append("files", file.file);
      axios
        .post(
          "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload",
          this.formData,
          {
            headers: {
              "Content-Type": "multipart/form-data",
            },
          }
        )
        .then(function (res) {
          //请求成功
          // that.fileListimg = []; //清空数据
          // that.$refs.rawmateriauploadref2.clearFiles();
          // console.log("图片上传成功！", res);
          if (res.status == 200) {
            that.formData = "";
            that.updateImg(res.data);
          }
        })
        .catch(function (err) {
          // that.fileListimg = []; //清空数据
          that.$message({ message: "图片上传失败！", type: "error" });
          // let loadingInstance = that.$Loading.service();
          // that.$nextTick(() => {
          //   loadingInstance.close();
          // });
        });
    },
    //上传img按钮
    Uploadimg(file) {
      let name = file.file.name.split(".");
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["png", "jpg", "jpeg"].some((item) => item === types);
      if (!fileType) {
        this.$message.error("格式错误！请重新选择png,jpg,jpeg格式的文件");
        this.fileListimg = []; //清空数据
        return;
      }
      this.upload_request(file);
    },
    // 去重核心函数
    deduplicateWeldData(rawData) {
      const targetFields = [
        "pdrawing",
        "sdrawing",
        "pseqNo",
        "sseqNo",
        "pmrl",
        "pspec",
        "smrl",
        "sspec",
      ];
      const seenKeys = new Set(); // 存储已出现的“唯一标识键”
      const result = [];
      rawData.forEach((item) => {
        // 拼接当前数据的“唯一标识键”（用特殊符号分隔，避免字段值拼接冲突）
        const uniqueKey = targetFields
          .map((field) => item[field] ?? "") // 处理字段为 null/undefined 的情况，用空字符串替代
          .join("_$$_"); // 分隔符建议用特殊组合（如 _$$_），避免与字段值重复
        // 3. 仅保留首次出现的记录
        if (!seenKeys.has(uniqueKey)) {
          seenKeys.add(uniqueKey); // 记录标识键，后续重复项会被过滤
          result.push(item); // 加入去重结果
        }
      });
      return result;
    },
    // 模板 1下载  2已维护导出 3原始数据导出 4导入
    download(e) {
      if (e == 1) {
        window.open("/clf/web/104MOM系统探伤委托模板.xlsx");
        this.$message.success("模版下载成功！");
      } else if (e == 2 || e == 3) {
        let title = e == 2 ? "已维护数据" : "原始数据";
        let uniqueWeldData = this.deduplicateWeldData(this.originalDataList); // 去重后赋值
        uniqueWeldData.forEach((item) => { 
          if(item.pname&&item.sname){
            item.weldContext=item.name+'+'+item.sname
          }
        });
        this.newmaterial_detail =
          e == 2 ? this.material_detail : uniqueWeldData;
        const loadingInstance = this.$Loading.service();
        setTimeout(() => {
          try {
            const xlsxParam = { raw: true };
            const tableElement = document.querySelector("#exportData");
            const tableElement2 = document.querySelector("#exportData2");

            if (!tableElement)
              throw new Error("未找到第一个表格元素（#exportData）");
            if (!tableElement2)
              throw new Error("未找到第二个表格元素（#exportData2）");

            const dataRows = tableElement.querySelectorAll("tbody tr");
            if (dataRows.length === 0)
              throw new Error("第一个表格中没有可导出的数据");

            // 基础视觉样式 - 居中
            const visualBaseStyle = {
              alignment: {
                horizontal: "center",
                vertical: "center",
                wrapText: true,
              },
              font: { name: "宋体", sz: 12, family: 2, charset: 134 },
            };

            // 左对齐样式 - 用于指定列的内容
            const leftAlignStyle = {
              alignment: {
                horizontal: "left",
                vertical: "center",
                wrapText: true,
              },
              font: { name: "宋体", sz: 12, family: 2, charset: 134 },
            };

            const visualHeaderStyle = {
              alignment: {
                horizontal: "center",
                vertical: "center",
                wrapText: true,
              },
              font: {
                name: "宋体",
                sz: 14,
                bold: true,
                family: 2,
                charset: 134,
              },
            };

            const wopts = {
              bookType: "xlsx",
              bookSST: false,
              type: "array",
              cellStyles: true,
              cellNF: true,
              sheetStubs: true,
            };

            // -------------------------- 第一个页签：探伤委托 --------------------------
            const wb = XLSX.utils.table_to_book(tableElement, xlsxParam);
            const defaultSheet = wb.Sheets[wb.SheetNames[0]];

            wb.SheetNames = [];
            wb.Sheets = {};
            XLSX.utils.book_append_sheet(wb, defaultSheet, "探伤委托");

            const headerCells =
              tableElement.querySelectorAll("thead th, thead td");
            const columnCount = headerCells.length;
            const rowCount = dataRows.length + 1;

            // 列宽/行高配置
            defaultSheet["!cols"] = Array.from(
              { length: columnCount },
              (_, colIdx) => ({
                wch: 25,
                hidden: colIdx === 0 ? true : false,
              })
            );
            defaultSheet["!rows"] = Array.from({ length: rowCount }, () => ({
              hpx: 25,
            }));
            defaultSheet["!freeze"] = { r: 1, c: 3 };

            // 需要左对齐的列索引（C=2, D=3, F=5, G=6, H=7, J=9, K=10）
            const leftAlignColumns = [2, 3, 5, 6, 7, 9, 10];

            // 设置单元格样式
            for (let row = 1; row <= rowCount; row++) {
              for (let colIdx = 0; colIdx < columnCount; colIdx++) {
                const colLetter = getColumnLetter(colIdx);
                const cellAddr = `${colLetter}${row}`;
                const originalCell = defaultSheet[cellAddr] || {
                  t: "s",
                  v: "",
                };

                // 判断是否为表头行
                if (row === 1) {
                  // 表头全部居中
                  defaultSheet[cellAddr] = {
                    ...originalCell,
                    s: visualHeaderStyle,
                  };
                } else {
                  // 内容行：指定列左对齐，其他列居中
                  if (leftAlignColumns.includes(colIdx)) {
                    defaultSheet[cellAddr] = {
                      ...originalCell,
                      s: leftAlignStyle,
                    };
                  } else {
                    defaultSheet[cellAddr] = {
                      ...originalCell,
                      s: visualBaseStyle,
                    };
                  }
                }
              }
            }

            // 关键修改：为第一个表格添加自动筛选
            // 设置筛选范围：从A1到最后一列最后一行的数据区域
            const lastColLetter = getColumnLetter(columnCount - 1);
            const lastRow = rowCount;
            defaultSheet["!autofilter"] = {
              ref: `A1:${lastColLetter}${lastRow}`,
            };

            // -------------------------- 第二个页签：产品信息 --------------------------
            const book2 = XLSX.utils.table_to_book(tableElement2, xlsxParam);
            if (!book2 || !book2.SheetNames.length)
              throw new Error("无法解析第二个表格数据");
            const productSheet = book2.Sheets[book2.SheetNames[0]];
            if (!productSheet) throw new Error("第二个表格工作表创建失败");

            XLSX.utils.book_append_sheet(wb, productSheet, "产品信息");
            const emptySheet = XLSX.utils.aoa_to_sheet([["产品图片区域"]]);
            XLSX.utils.book_append_sheet(wb, emptySheet, "产品图片");

            const columnCount2 =
              tableElement2.querySelectorAll("thead th, thead td").length;
            const rowCount2 =
              tableElement2.querySelectorAll("tbody tr").length + 1;

            productSheet["!cols"] = Array.from(
              { length: columnCount2 },
              () => ({ wch: 25 })
            );
            productSheet["!rows"] = Array.from({ length: rowCount2 }, () => ({
              hpx: 25,
            }));

            // 第二个表格设置样式（全部居中）
            for (let row = 1; row <= rowCount2; row++) {
              for (let colIdx = 0; colIdx < columnCount2; colIdx++) {
                const colLetter = getColumnLetter(colIdx);
                const cellAddr = `${colLetter}${row}`;
                const originalCell = productSheet[cellAddr] || {
                  t: "s",
                  v: "",
                };

                productSheet[cellAddr] = {
                  ...originalCell,
                  s: row === 1 ? visualHeaderStyle : visualBaseStyle,
                };
              }
            }

            // -------------------------- 导出Excel --------------------------
            const wbout = XLSX.write(wb, wopts);
            FileSaver.saveAs(
              new Blob([wbout], {
                type: "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
              }),
              `${
                this.handleRowClickdata.momJobNumber + title || "未知编号"
              }焊缝详情.xlsx`
            );

            this.$message({ type: "success", message: "导出成功" });
          } catch (e) {
            console.error("导出失败:", e);
            this.$message({ type: "error", message: `导出失败: ${e.message}` });
          } finally {
            loadingInstance.close();
          }
        }, 1000);
        // 列索引转字母工具函数
        function getColumnLetter(colIndex) {
          if (colIndex < 0) return "A";
          let letter = "";
          let index = colIndex;
          while (index >= 0) {
            letter = String.fromCharCode((index % 26) + 65) + letter;
            index = Math.floor(index / 26) - 1;
          }
          return letter;
        }
      } else {
        this.$refs.uploadref.value = "";
        this.$refs.uploadref.click();
      }
    },
    //解析excel
    async analysis(file) {
      // const parseResult = await this.parseExcelImages(file.file);
      // console.log("parseResult", parseResult);
      return new Promise(function (resolve, reject) {
        const reader = new FileReader();
        reader.onload = function (e) {
          const data = e.target.result;
          let datajson = read(data, {
            type: "binary",
          });
          const result = [];
          datajson.SheetNames.forEach((sheetName) => {
            result.push({
              sheetName: sheetName,
              sheet: utils.sheet_to_json(datajson.Sheets[sheetName]),
            });
          });
          resolve(result);
        };
        reader.readAsBinaryString(file.file);
      });
    },

    //导入文件
    getExcelyuancail(file) {
      let name = file.file.name.split(".");
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.$message.error("请选择,xlsx,xls格式的文件");
        this.fileListyuancail = []; //清空数据
        return;
      }
      let loadingInstance = this.$Loading.service();
      this.handleFileUpload(file);
      setTimeout(() => {
        this.analysis(file).then((tableJson) => {
          if (tableJson && tableJson.length > 0) {
            //成功解析出数据
            let dataExcel = tableJson[0];
            if (tableJson.length == 1) {
              this.$message.error("模版缺少产品信息页签");
              this.fileListyuancail = []; //清空数据
              return;
            }
            if (dataExcel.sheet.length == 0) {
              this.$message.error("探伤委托数据为空，请维护数据后再导入！");
              this.fileListyuancail = []; //清空数据
              return;
            }
            const result = dataExcel.sheet.map((obj) => {
              return {
                weldDetailId: obj["工序焊缝ID"] || "",
                partsOrderId: this.handleRowClickdata.id,
                pseqNo: obj["母材序号"],
                sseqNo: obj["子材序号"],
                weldNo: obj["焊缝编号"],
                pdrawing: obj["母材图号"],
                pmrl: obj["母材材质"], //母材材质
                pspec: obj["母材规格"], //母材规格
                smrl: obj["子材材质"], //子材材质
                sspec: obj["子材规格"], //子材规格
                sdrawing: obj["子材图号"],
                weldContext: obj["焊缝内容"],
                weldMethod: obj["焊接方法"],
                pkxs: obj["坡口形式"],
                weldsNumber: obj["焊缝数量"], //焊缝数量
                beforeHtDesc: obj["热处理前探伤方法"],
                afterHt1Desc: obj["第一次热处理后探伤方法"],
                afterHt2Desc: obj["第二次热处理后探伤方法"],
                afterHt3Desc: obj["第三次热处理后探伤方法"],
                afterHt4Desc: obj["第四次热处理后探伤方法"],
                afterHt5Desc: obj["第五次热处理后探伤方法"],
                afterWpDesc: obj["水压后探伤比例"],
              };
            });
            const result2 = tableJson[1].sheet.map((obj) => {
              return {
                partsOrderId: this.handleRowClickdata.id,
                jobNumber: obj["工号"],
                partsDrawingNumber: obj["部件图号"],
                weldMethod: obj["探伤方法"],
                standardName: obj["验收标准"],
                levelCode: obj["级别"],
              };
            });
            this.material_detail = result;
            this.weldProductionMsg = result2;
            this.$nextTick(() => {
              loadingInstance.close();
            });
            this.$message.success("数据导入成功！");
            this.fileListyuancail = []; //清空数据
          } else {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            this.fileListyuancail = []; //清空数据
            this.$message.error("数据导入失败！");
          }
        });
      }, 200);
      setTimeout(() => {
        this.$nextTick(() => {
          loadingInstance.close();
        });
      }, 700);
    },
 
    // 表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    deepCopyObj(obj) {
      const newObj = {};
      for (const key in obj) {
        if (obj.hasOwnProperty(key)) {
          // 如果属性是对象（且不是null），递归拷贝；否则直接赋值
          newObj[key] =
            typeof obj[key] === "object" && obj[key] !== null
              ? deepCopyObj(obj[key])
              : obj[key];
        }
      }
      return newObj;
    },
    // 获取明细
    get_queryAddWorkingHoursDetail() {
      this.loading = true;
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/weldModelingConfig104/" +
            this.handleRowClickdata.id
        )
        .then((res) => {
          this.loading = false;
          if (res.status == 200) {
            this.originalDataList = res.data.map((item) =>
              this.deepCopyObj(item)
            );
            this.material_detail = [...res.data];
          } else {
            this.material_detail = [];
          }
        });
    },
    // 更新部件订单weldDiagram104属性
    updateImg(id) {
      let datas = {
        dataChange: [
          {
            ChangeType: "Modify",
            ChangeInfo: {
              DataId: this.handleRowClickdata.id,
              weldDiagram104: id,
            },
          },
        ],
      };
      this.$http.put("/api/dgmompt/dgmomgl/v1.0/dgmomglclfscgl_frm", datas).then((res) => {});
    },
    // 保存焊缝产品信息104
    funweldProductionMsg() {
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/weldProductionMsg",
          this.weldProductionMsg
        )
        .then((res) => {
          if (res.status != 500) {
          } else {
            this.$message({
              type: "error",
              message: "保存焊缝产品信息失败" + res.status,
            });
          }
        });
    },
    // 保存事件
    weldModelingConfig104() {
      if (this.formData) {
        this.upload_request();
      }
      let loadingInstance = this.$Loading.service();
      this.material_detail.forEach((item) => {
        item.id = "";
      });
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/weldModelingConfig104",
          this.material_detail
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status != 500) {
            this.$message({ type: "success", message: "保存成功" });
            if (this.weldProductionMsg.length > 0) {
              this.funweldProductionMsg(); //保存焊缝信息
            }
            setTimeout(() => {
              //  this.loadData()
              this.get_queryAddWorkingHoursDetail();
            }, 200);
          }
        });
    },
    // 获取主列表数据方法
    loadData(e) {
      this.handleRowClickdata = {}; //清空行点击事件的数据
      this.material_detail = []; //清空明细数据
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      this.queryVo = util.funtrim(this.queryVo);
      let datas = {
        datalist: [
          // {name:'momOrderStatus',value:''},
        ],
        IsUsePagination: true,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
        SortConditions: [
          {
            sortField: "momProjectPlan",
            sortType: "Desc",
          },
        ],
      };
      for (var i in this.queryVo) {
        if (this.queryVo[i]) {
          datas.datalist.push({
            name: i,
            value: this.queryVo[i],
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
      let data = [
        {
          name: "momOrderStatus",
          value: "SCDDXF",
          Lbracket: "(",
          Relation: 2,
          Compare: 0,
        },
        { name: "momOrderStatus", value: "PGDXF", Rbracket: ")", Compare: 0 },
      ];
      datas.datalist = datas.datalist.concat(data);
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/scrollplan_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            this.tableData = res.data.returnValue.result;
            this.isPagination.total =
              res.data.returnValue.pagination.totalCount;
          } else {
            this.tableData = [];
            this.isPagination.total = 0;
            // this.$message({ type: 'error', message: res.statusText || '查询失败' });
          }
        });
    },
    // 主列表行点击事件
    handleRowClick(row) {
      this.handleRowClickdata = row;
      if (!row.isChecked) {
        this.tableData.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
      }
      this.get_queryAddWorkingHoursDetail();
    },
    // 报工记录列表行点击事件
    handleRowClick_mater(row) {
      // if (!row.isChecked) {
      //     this.material_detail.map((item) => {
      //         if (item.id != row.id) {
      //             this.$set(item, "isChecked", false);
      //         } else {
      //             this.$set(item, "isChecked", true);
      //         }
      //     });
      // }
    },
    // 重置主列表筛选条件
    resetForm() {
      this.queryVo = util.resetForm(this.queryVo);
      this.declarantTime = [];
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
    // 主列表获取选中的ids
    handleSelectionChange(e) {},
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
</style>
