<template>
  <div>
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted" >
      <div class="fx fx-evenlen" style="width: 100%">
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
              状态：
              <el-select
                style="width: 150px"
                v-model="queryVo.delegateIssue"
                @change="loadData(1)"
                clearable
                size="mini"
                placeholder="状态"
              >
                <el-option label="未下发" value="0">未下发</el-option>
                <el-option label="已下发" value="3">部分下发</el-option>
                <el-option label="已下发" value="1">已下发</el-option>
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
    <!-- 主页表格 -->
    <div class="main-table">
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>101委托下发</h4>
        </div>
        <div class="fx fx-group">
       
           <el-button
            size="small"
            :disabled="selectData.length == 0"
            @click="inspectclick(3)"
            >生成Excel</el-button
          >
        </div>
      </div>
      <!-- 表格主体-->
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :handleRow="true"
          isType="checkbox"
          :Singlerow="true"
          :columns="columns1"
          ref="multipleTable1"
          height="35vh"
          :table-data="tableData"
          @handleRowClick="handleRowClick"
          @checkbox-change="handleRowClick"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange"
        >
          <template slot="delegateIssue" slot-scope="{ row }">
            <el-tag type="success" size="mini" v-if="row.delegateIssue == 1" effect="dark"
              >已下发</el-tag
            >
            <el-tag type="" size="mini" v-if="row.delegateIssue == 3" effect="dark"
              >部分下发</el-tag
            >
            <el-tag
              type="warning" size="mini"
              v-if="row.delegateIssue == 0 || row.delegateIssue == null"
              effect="dark"
              >未下发</el-tag
            >
          </template>
          <template slot="action" slot-scope="{ row }">
            <el-button size="mini" type="danger" @click.stop="IssuedRecordchange(row)">PDF下发记录</el-button>
          </template>
        </VTable>
        <div class="flex"
          style="
            width: 100%;
            text-align: left;
           
            padding-bottom: 10px;padding-top: 30px;
          "
        >
         <div>
           <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
         </div>
          <span  style="margin-right: 30px; font-weight: 600; font-size: 16px;">委托明细</span>
           <el-form :model="detailform" label-width="100px" class="fx fx-warp">
            <div class="flex header_view">
              <div>
                状态：
                <el-select
                  style="width: 140px"
                  v-model="detailform.delegateIssue"
                  @change="get_Inspection_standards(1)"
                  clearable
                  size="mini"
                  placeholder="状态"
                >
                  <el-option label="未下发" value="0">未下发</el-option>
                  <!-- <el-option label="已下发" value="3">部分下发</el-option> -->
                  <el-option label="已下发" value="1">已下发</el-option>
                </el-select>
              </div>
              <div>
                批次号/流程号：
                <el-select
                  style="width: 200px"
                  v-model="detailform.assemblyBatchNo"
                  multiple
                  clearable
                  size="mini"
                  placeholder="批次号/流程号"
                >
                  <el-option v-for="item in queryProcessNoList" :key="item.assemblyBatchNo" :label="item.assemblyBatchNo" :value="item.assemblyBatchNo"></el-option>
                </el-select>
                <!-- <el-input
                  style="width: 140px"
                  v-model="detailform.assemblyBatchNo"
                  clearable
                  @keyup.enter.native="get_Inspection_standards(1)"
                  placeholder="批次号/流程号"
                  size="mini"
                ></el-input> -->
              </div>
              <div>
                母材零件图号：
                <el-input
                  style="width: 140px"
                  v-model="detailform.pdrawingNumber"
                  clearable
                  @keyup.enter.native="get_Inspection_standards(1)"
                  placeholder="母材零件图号"
                  size="mini"
                ></el-input>
              </div>
              <div>
                焊接类型：
                <el-input
                  style="width: 140px"
                  v-model="detailform.weldTypeName"
                  clearable
                  @keyup.enter.native="get_Inspection_standards(1)"
                  placeholder="焊接类型"
                  size="mini"
                ></el-input>
              </div>
            </div>
          </el-form>
          <div> 
            <el-button size="mini" @click="get_Inspection_standards(1)">查询</el-button> 
            <el-button
                size="mini"
                :disabled="selectData2.length == 0"
                @click="inspectclick(1)"
                >生成PDF</el-button
              >
              <el-button
                size="mini"
                :disabled="selectData2.length == 0"
                @click="inspectclick(2)"
                >委托下发</el-button
              >
          </div>
        </div>
        <!-- 
        :isPagination="isPagination2"
          @handlePageSize="sizePageSize"
          @handlePageNumber="currentnumber"
         -->
        <VTable
          :isBorder="true"
          :columns="columns2"
          ref="multipleTable2"
          height="36vh"
          isType="selection"
          :table-data="material_detail"
          :isPagination="isPagination2"
          @handlePageSize="sizePageSize"
          @handlePageNumber="currentnumber"
          @handleRowClick="handleRowClick2"
          @selection-change="handleSelectionChange2"
        >
          <template slot="taskStatus" slot-scope="{ row }">
            <span v-if="row.taskStatus == '0'">待报检</span>
            <span v-if="row.taskStatus == '1'">已报检</span>
            <span v-if="row.taskStatus == '2'">已派工</span>
            <span v-if="row.taskStatus == '3'">录入已完工</span>
            <span v-if="row.taskStatus == '4'">评片已完工</span>
            <span v-if="row.taskStatus == '11'">生产未完工</span>
          </template>
          <template slot="generateQcReport" slot-scope="{ row }">
            <el-tag
              type="warning" size="mini"
              v-if="row.generateQcReport == 0 || row.generateQcReport == null"
              effect="dark"
              >未生成</el-tag
            >
            <el-tag
              type="success" size="mini"
              v-else-if="row.generateQcReport == 1"
              effect="dark"
              >已生成</el-tag
            >
            <span v-else>-</span>
          </template>
          <template slot="delegateIssue" slot-scope="{ row }">
            <el-tag type="success" size="mini" v-if="row.delegateIssue == 1" effect="dark"
              >已下发</el-tag
            >
            <el-tag type="warning" size="mini" v-else effect="dark">未下发</el-tag>
          </template>
          <!-- 是否合格(0:合格,1:不合格)-0: 合格,1: 不合格,2: 未检, -->
          <template slot="qualified" slot-scope="{ row }">
            <el-tag type="success" size="mini" v-if="row.qualified == 0 || row.qualified == null" effect="dark">合格</el-tag>
            <el-tag type="danger" size="mini" v-else-if="row.qualified == 1" effect="dark">不合格</el-tag>
            <el-tag type="" size="mini" v-else effect="dark">未检</el-tag>
          </template>
          <template slot="declarantTime" slot-scope="{ row }">
            <span>{{
              row.declarantTime ? row.declarantTime.substring(0, 10) : "-"
            }}</span>
          </template>
          <template slot="dispatchTime" slot-scope="{ row }">
            <span>{{
              row.dispatchTime ? row.dispatchTime.substring(0, 10) : "-"
            }}</span>
          </template>
        </VTable>
      </div>
    </div>
    <!-- PDF下发记录弹窗组件 -->
    <IssuedRecordDialog ref="IssuedRecordDialog" />
    <exportPDF
      ref="openDialog"
      :form-data="handleRowClickdata"
      :detection-list="material_detail"
    />
    
  </div>
</template>

<script>
import util from "@/utils/utils.js";
import axios from "axios";
import VTable from "@/components/Table_Component/Table_Component.vue";
import exportPDF from "@/components/exportPDF/index.vue";
import IssuedRecordDialog from "./IssuedRecordDialog.vue";
export default {
  name: "HomeView",
  components: {
    VTable,
    exportPDF,
    IssuedRecordDialog,
  },
  data() {
    return {
      detailform:{
        delegateIssue: "", //委托下发状态
        assemblyBatchNo: [], //批次号 
        pdrawingNumber: "", //母材零件图号
        weldTypeName: "", //焊接类型名称
      },
      selectData2:[],//明细选中的数据
      openDialog: false,
      // 可选：自定义检测列表
      customDetectionList: [], // 自定义检测项目数据
      tableHeight: "", //列表高度
      handleRowClickdata: {}, //主列表行点击数据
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
          label: "评片已完工",
        },
        {
          value: "11",
          label: "生产未完工",
        },
      ], //状态选择下拉数据
      // 主列表筛选条件
      queryVo: {
        jobNumber: "", //工号
        delegateIssue: "", //是否下发 0未下发 1已下发
        partDrawingNumber: "", //部件图号
      },
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      material_detail: [],
      queryProcessNoList: [], //流程号下拉数据
      columns1: [
        {
          label: "工号",
          prop: "jobNumber",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "partDrawingNumber",
          align: "center",
        },
        {
          label: "下发状态",
          align: "center",
          slot: "delegateIssue",
        },
        {
          label: "操作",
          align: "center",
          width: "140",
          slot: "action",
        },
      ],
      columns2: [
        {
          label: "状态",
          align: "center",
          width: "100",
          slot: "taskStatus",
        },
        {
          label: "委托下发",
          align: "center",
          width: "100",
          slot: "delegateIssue",
        },

        {
          label: "生成报告",
          align: "center",
          width: "100",
          slot: "generateQcReport",
        },
        {
          label: "检验结果",
          width: "100",
          slot: "qualified",
          align: "center",
        },
        {
          label: "工号",
          width: "110",
          // sortable: true,
          prop: "jobNumber",
          align: "center",
        },
        {
          label: "部件图号",
          width: "110",
          prop: "partDrawingNumber",
          align: "center",
        },
        {
          label: "批次/流程号",
          width: "110",
          prop: "assemblyBatchNo",
          align: "center",
        },

        {
          label: "母材材质",
          width: "140",
          prop: "baseMetal",
          align: "center",
        },
        {
          label: "母材外径",
          width: "100",
          prop: "baseMetalDiameter",
          align: "center",
        },
        {
          label: "母材壁厚",
          width: "100",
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
          width: "100",
          prop: "sonMetalDiameter",
          align: "center",
        },
        {
          label: "子材壁厚",
          width: "100",
          prop: "sonMetalThickness",
          align: "center",
        },
        {
          label: "母材零件图号",
          width: "110",
          prop: "pdrawingNumber",
          align: "center",
        },
        {
          label: "子材零件图号",
          width: "110",
          prop: "sdrawingLNumber",
          align: "center",
        },
        {
          label: "焊缝类型",
          width: "110",
          prop: "weldTypeName",
          align: "center",
        },
        {
          label: "焊接方法",
          width: "150",
          prop: "weldingMethod",
          align: "center",
        },
        {
          label: "焊缝编号",
          width: "110",
          // sortable: true,
          prop: "weldCode",
          align: "center",
        },
        {
          label: "探伤节点",
          width: "110",
          prop: "flawNode",
          align: "center",
        },
        {
          label: "探伤方式",
          width: "110",
          prop: "flawType",
          align: "center",
        },
        // {
        //   label: "工序名称",
        //   width: "100",
        //   prop: "flawProcessName",
        //   align: "center",
        // },
        {
          label: "检验标准",
          width: "125",
          prop: "momLLevelCode",
          align: "center",
        },
        // {
        //   label: "表单名称",
        //   width:'110',
        //   prop: "qcFormTemplateName",
        //   align: "center",
        // },
        {
          label: "报检时间",
          width: "170",
          // sortable: true,
          prop: "createTime",
          align: "center",
        },
        {
          label: "报检人",
          width: "100",
          prop: "declaranter",
          align: "center",
        },
        // {
        //   label: "派工日期",
        //   sortable: true,
        //   width: "110",
        //   prop: "dispatchTime",
        //   align: "center",
        // },
        // {
        //   label: "派工人",
        //   width: "100",
        //   sortable: true,
        //   prop: "dispatchWorker",
        //   align: "center",
        // },

        // {
        //   label: "执行人员",
        //   width: "110",
        //   sortable: true,
        //   prop: "currentWorker",
        //   align: "center",
        // },
        // {
        //   label: "操作",
        //   slot: "action",
        //   width: "150px",
        //   fixed: "right",
        //   align: "center",
        // },
      ],
      disabled: false, //按钮禁用
      loading: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [ 20,50, 100,150],
        total: 0,
      },
      dataWorker: "",
      // 检验标准明细分页参数
      isPagination2: {
        pageNumber: 1,
        pageSize: 50,
        pageSizeOptions: [ 50, 100,150,200],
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
        this.tableHeight = window.innerHeight - 470 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 470 + "px";
    this.loadData(); //获取主页面数据
  },
  beforeDestroy() {
    if (this.dataWorker) {
      this.dataWorker.terminate(); // 终止Worker线程
      this.dataWorker = null;
    }
  },
  methods: {
    // 点击PDF下发记录按钮
    IssuedRecordchange(row) {
      this.$refs.IssuedRecordDialog.init(row);
    },
    // 明细获取选中的行
    handleRowClick2(row) {
      // this.handleRowClickdata = row;
    },
    // 明细获取选中的ids
    handleSelectionChange2(e) {
      this.selectData2 = e;
    },
    fetchDelegationDetail() {
      // 开启loading
      this.loadingInstance = this.$Loading.service();
      const datas = {
        jobNumber: this.handleRowClickdata.jobNumber,
        partDrawingNumber: this.handleRowClickdata.partDrawingNumber,
      };
      // 发起请求（仅获取原始数据，不做处理）
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/delegationIssuance/delegationIssuanceDetail",
          datas
        )
        .then((res) => {
          this.loadingInstance.close();
          if (res.status === 200) {
            // 原始数据交给Worker异步处理（主线程释放）
            if (this.dataWorker) {
              this.dataWorker.postMessage({
                type: "processTableData",
                data: {
                  list: res.data.data,
                  total: res.data.total,
                },
              });
            } else {
              // 降级处理：浏览器不支持Worker时，主线程处理（不推荐）
              this.material_detail = res.data.data;
              this.loadingInstance.close();
            }
          } else {
            this.loadingInstance.close();
            this.material_detail = [];
          }
        })
        .catch((err) => {
          this.loadingInstance.close();
          this.material_detail = [];
        });
    },
    // 获取流程号下拉数据
    get_queryProcessNo() {
      let datas = {
        jobNumber: this.handleRowClickdata.jobNumber,
        partDrawingNumber: this.handleRowClickdata.partDrawingNumber,
      };
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/delegationIssuance/queryProcessNo",datas).then((res) => {
          if (res.status == 200) {
            this.queryProcessNoList = res.data.data;
          } else {
            this.queryProcessNoList = [];
          }
        });
    },
    // 获取通过主表ID查询明细列表
    get_Inspection_standards(e) {
      if(!this.handleRowClickdata.jobNumber){
        this.$message.error("请选择主列表数据");
        return;
      }
      
      if (e == 1) {
        this.isPagination2.pageNumber = 1;  
      }
      let loadingInstance = this.$Loading.service();
      let datas = {
        ...this.detailform,
        jobNumber: this.handleRowClickdata.jobNumber,
        partDrawingNumber: this.handleRowClickdata.partDrawingNumber,
        currentPage: this.isPagination2.pageNumber,
        pageSize: this.isPagination2.pageSize,
      };
      datas.assemblyBatchNo = datas.assemblyBatchNo.length > 0 ? datas.assemblyBatchNo.join(',') : ''  
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/delegationIssuance/delegationIssuanceDetail",
          datas
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            this.material_detail = res.data.data;
            this.isPagination2.total = res.data.total;
          } else {
            this.isPagination2.total = 0;
            this.material_detail = [];
          }
        });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      let datas = {
        ...this.queryVo,
        currentPage: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/delegationIssuance/delegationIssuanceIndex",
          datas
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            this.assemblyBatchNoList = [];
            this.detailform=util.resetForm(this.detailform)
            this.material_detail = [];
            if (res.data.status == 200) {
              res.data.data.forEach((item, index) => {
                item.id = index + 1;
              });
              this.tableData = res.data.data || [];
              this.isPagination.total = res.data.total;
            } else {
              this.isPagination.total = 0;
              this.tableData = [];
            }
          }
        });
    },
    // 执行李江的下发
    updateDelegationIssuance(datas){
        let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/delegationIssuance/updateDelegationIssuance",datas).then((res) => {
                this.$nextTick(() => {loadingInstance.close();});
                if (res.status == 200) {
                  if (res.data.status == 200) {
                    this.$message({
                      type: "success",
                      message: "委托计划下发成功!",
                    });
                    setTimeout(() => {
                      this.loadData(1);
                    }, 300);
                  } else {
                    this.$message({ type: "error", message: res.data.info });
                  }
                }
              });
    },
    //委托下发
    inspectclick(e) {
      if (e == 1) {
        // this.$refs.openDialog.init();return;
        let that = this;
         let datas = {
          list: that.selectData2
        };
         let loadingInstance = that.$Loading.service();
        axios.post("/api/dgmompt/dgmomgl/v1.0/delegationIssuance/generateDelegationIssuanceDetailPdf",datas,
            {
               method: 'post',
               responseType: 'blob',
               headers: {
                // "Content-Type": "multipart/form-data",
              }
            }
          ).then(function (res) {
           
            that.$nextTick(() => {loadingInstance.close(); });
               if (res.status == 200) {
                  const blob = new Blob([res.data], { type: "application/pdf" });
                  const url = window.URL.createObjectURL(blob);
                  const link = document.createElement("a");
                  link.href = url;
                  link.download = that.selectData[0].jobNumber+'-'+that.selectData[0].partDrawingNumber+"-委托下发明细.pdf";
                  document.body.appendChild(link);
                  link.click();
                  window.URL.revokeObjectURL(url);
                  document.body.removeChild(link);
                  that.$message({
                    type: "success",
                    message: "PDF生成成功，已开始下载!",
                  });
                } else {
                  that.$message({
                    type: "error",
                    message: "PDF生成失败!",
                  });
                }
          }).catch(function (err) {
            that.$message({ message: "生成PDF失败！", type: "error" });
            that.$nextTick(() => {loadingInstance.close();});
          });

      } else if(e==2){
        let datas = {
          list: this.selectData2
        };
        for (let index = 0; index < this.selectData2.length; index++) {
          let item = this.selectData2[index];
          if (item.delegateIssue == 1) {
            this.$message({
              type: "error",
              message: "勾选的数据中包含了已下发的数据，请重新选择!",
            });
            return;
          }
        }
        this.$confirm("确定要下发吗?", "提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/delegationIssuance/delegationIssuance",datas).then((res) => {
                this.$nextTick(() => {loadingInstance.close();});
                if (res.status == 200) {
                  if (res.data.status == 200) {
                    setTimeout(() => {
                      this.updateDelegationIssuance(datas)
                    }, 100);
                  } else {
                    this.$message({ type: "error", message: res.data.info });
                  }
                }
              });
          })
          .catch(() => {});
      }else{
         let that = this;
         let datas = {
          jobNumber: that.selectData[0].jobNumber,
          partDrawingNumber: that.selectData[0].partDrawingNumber,
        };
        let loadingInstance = that.$Loading.service();
        axios.post("/api/dgmompt/dgmomgl/v1.0/delegationIssuance/generateDelegationIssuanceDetailExcel",datas,
            {
               method: 'post',
               responseType: 'blob',
               headers: {
                // "Content-Type": "multipart/form-data",
              }
            }
          ).then(function (res) {
            that.$nextTick(() => {loadingInstance.close(); });
               if (res.status == 200) {
                  const blob = new Blob([res.data], { type: "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet" });
                  const url = window.URL.createObjectURL(blob);
                  const link = document.createElement("a");
                  link.href = url;
                  link.download = datas.jobNumber+'-'+datas.partDrawingNumber+"-委托下发明细.xlsx";
                  document.body.appendChild(link);
                  link.click();
                  window.URL.revokeObjectURL(url);
                  document.body.removeChild(link);
                  that.$message({
                    type: "success",
                    message: "Excel生成成功，已开始下载!",
                  });
                } else {
                  that.$message({
                    type: "error",
                    message: "Excel生成失败!",
                  });
                }
          }).catch(function (err) {
            that.$message({ message: "生成Excel失败！", type: "error" });
            
            that.$nextTick(() => {loadingInstance.close();});
          });
      }
    },

    // 主列表行点击事件
    handleRowClick(row) {
      if (!row.isChecked) {
        this.tableData.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
      }
      this.handleRowClickdata = row;
      this.isPagination2.pageNumber = 1;
      this.get_queryProcessNo()
      this.get_Inspection_standards();
    },

    // 详情分页条数
    sizePageSize(e) {
      this.isPagination2.pageSize = e;
      this.isPagination2.pageNumber = 1;
      this.get_queryProcessNo()
      this.get_Inspection_standards();
    },
    // 详情分页点击
    currentnumber(e) {
      this.isPagination2.pageNumber = e;
      this.get_queryProcessNo()
      this.get_Inspection_standards();
    },

    // 重置主列表筛选条件
    resetForm() {
      this.queryVo = util.resetForm(this.queryVo);
      this.loadData(1);
    },
    //主列表 一页显示条数
    handlePageSize(e) {
      this.isPagination.pageNumber = 1;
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
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial !important;
  padding: 15px 15px !important;
}
.header_view {
  flex-wrap: wrap;
  margin: auto;
}

.header_view > div {
  margin-right: 15px;
  margin-bottom: 10px;
}

.bujian_header > div > span:nth-child(1) {
  font-weight: 500;
  font-size: 16px;
}

.bujian_header > div {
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

.modal_view > div {
  width: 33%;
  padding-bottom: 14px;
  display: flex;
}
</style>
