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
                style="width: 130px"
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
                style="width: 130px"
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
          <h4>委托下发</h4>
        </div>
        <div class="fx fx-group">
          <el-button
            size="small"
            :disabled="selectData.length == 0"
            @click="inspectclick(3)"
            >在制品关联</el-button
          >
          <el-button
            size="small" 
            :disabled="selectData.length == 0"
            @click="inspectclick(1)"
            >生成PDF</el-button
          >
          <el-button
            size="small"
            :disabled="selectData.length == 0"
            @click="inspectclick(2)"
            >委托下发</el-button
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
          height="36vh"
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
        </VTable>
        <div
          style="
            width: 100%;
            text-align: left;
            font-weight: 600;
            font-size: 16px;
            padding-bottom: 10px;
          "
        >
          委托明细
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
          :height="tableHeight"
          :table-data="material_detail"
          :isPagination="isPagination2"
          @handlePageSize="sizePageSize"
          @handlePageNumber="currentnumber"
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
          <template slot="qualified" slot-scope="{ row }">
            <el-tag
              type="" size="mini"
              v-if="row.qualified == 0 || row.qualified == null"
              effect="dark"
              >未检</el-tag
            >
            <el-tag type="danger" size="mini" v-else-if="row.qualified == 1" effect="dark"
              >不合格</el-tag
            >
            <el-tag type="success" size="mini" v-else effect="dark">合格</el-tag>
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
    <exportPDF
      ref="openDialog"
      :form-data="handleRowClickdata"
      :detection-list="material_detail"
    />
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import axios from "axios";
import VTable from "@/components/Table_Component/Table_Component.vue";
import exportPDF from "@/components/exportPDF/index.vue";
export default {
  name: "HomeView",
  components: {
    modals,
    VTable,
    exportPDF,
  },
  data() {
    return {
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
          width: "110",
          prop: "weldTypeName",
          align: "center",
        },
        {
          label: "焊接方法",
          width: "110",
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
          prop: "qcStandardName",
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
          width: "110",
          // sortable: true,
          prop: "declarantTime",
          align: "center",
        },
        {
          label: "报检人",
          width: "100",
          // sortable: true,
          prop: "declaranter",
          align: "center",
        },
        
      ],
      disabled: false, //按钮禁用
      loading: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
      dataWorker: "",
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
        this.tableHeight = window.innerHeight - 430 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 430 + "px";
    this.loadData(); //获取主页面数据

  },
  beforeDestroy() {
    if (this.dataWorker) {
      this.dataWorker.terminate(); // 终止Worker线程
      this.dataWorker = null;
    }
  },
  methods: {
    // 获取通过主表ID查询明细列表
    get_Inspection_standards() {
      let loadingInstance = this.$Loading.service();
      let datas = {
        jobNumber: this.handleRowClickdata.jobNumber,
        partDrawingNumber: this.handleRowClickdata.partDrawingNumber,
        currentPage: this.isPagination2.pageNumber,
        pageSize: this.isPagination2.pageSize,
      };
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
        this.isPagination.pageNumber == 1;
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
    //2委托下发 1生成PDF 3在制品关联
    inspectclick(e) {
      if (e == 1) {
        let that = this;
         let datas = {
          jobNumber: that.selectData[0].jobNumber,
          partDrawingNumber: that.selectData[0].partDrawingNumber,
        };
        that.$Loading.service();
        axios.post("/api/dgmompt/dgmomgl/v1.0/delegationIssuance/generateDelegationIssuanceDetailPdf",datas,
            {
               method: 'post',
               responseType: 'blob',
               headers: {
                // "Content-Type": "multipart/form-data",
              }
            }
          ).then(function (res) {
            // console.log(res);
            let loadingInstance = that.$Loading.service();
            that.$nextTick(() => {loadingInstance.close(); });
               if (res.status == 200) {
                  const blob = new Blob([res.data], { type: "application/pdf" });
                  const url = window.URL.createObjectURL(blob);
                  const link = document.createElement("a");
                  link.href = url;
                  link.download = datas.jobNumber+'-'+datas.partDrawingNumber+"-委托下发明细.pdf";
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
            let loadingInstance = that.$Loading.service();
            that.$nextTick(() => {loadingInstance.close();});
          });

      } else if(e==2){
        let datas = {
          jobNumber: "",
          partDrawingNumber: "",
        };
        for (let index = 0; index < this.selectData.length; index++) {
          let item = this.selectData[index];
          if (item.delegateIssue == 1) {
            this.$message({
              type: "error",
              message: "当前状态已下发，请重新选择!",
            });
            return;
          }
          datas.jobNumber = item.jobNumber;
          datas.partDrawingNumber = item.partDrawingNumber;
        }
        this.$confirm("确定要下发吗?", "提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            this.$Loading.service();
            this.$http
              .post(
                "/api/dgmompt/dgmomgl/v1.0/delegationIssuance/issueDelegation102",
                datas
              )
              .then((res) => {
                let loadingInstance = this.$Loading.service();
                this.$nextTick(() => {
                  loadingInstance.close();
                });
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
          })
          .catch(() => {});
      }else{
        let datas = {
          momjobnumber: "",
          mompartsdrawingnumber: "",
        };
        for (let index = 0; index < this.selectData.length; index++) {
          let item = this.selectData[index];
          // if (item.delegateIssue == 1) {
          //   this.$message({
          //     type: "error",
          //     message: "当前状态已下发，请重新选择!",
          //   });
          //   return;
          // }
          datas.momjobnumber = item.jobNumber;
          datas.mompartsdrawingnumber = item.partDrawingNumber;
        }
        this.$confirm("确定要关联吗?", "提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/extensionPlanReportWorkXn",datas).then((res) => {
                this.$nextTick(() => {loadingInstance.close();});
                if (res.status == 200) {
                  if (res.data.code == 200) {
                    this.$message({
                      type: "success",
                      message: "关联成功!",
                    });
                    setTimeout(() => {
                      this.loadData();
                    }, 300);
                  } else {
                    this.$message({ type: "error", message: res.data.msg||"关联失败!" });
                  }
                }
              });
          })
          .catch(() => {});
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
      this.get_Inspection_standards();
    },

    // 详情分页条数
    sizePageSize(e) {
      this.isPagination2.pageSize = e;
      this.isPagination2.pageNumber = 1;
      this.get_Inspection_standards();
    },
    // 详情分页点击
    currentnumber(e) {
      this.isPagination2.pageNumber = e;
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
  margin-bottom: 5px;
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
