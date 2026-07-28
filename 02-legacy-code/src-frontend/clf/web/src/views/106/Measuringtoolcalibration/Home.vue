<template>
  <div>
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              名称：
              <el-input
                style="width: 140px"
                v-model="queryVo.momMaterialName"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="名称"
                size="mini"
              ></el-input>
            </div>
            <!-- <div>
              规格：
              <el-input
                style="width: 140px"
                v-model="queryVo.momSpecification"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="规格"
                size="mini"
              ></el-input>
            </div> -->
            <div>
              型号：
              <el-input
                style="width: 140px"
                v-model="queryVo.momModelNumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="型号"
                size="mini"
              ></el-input>
            </div>
            <div>
              唯一编码：
              <el-input
                style="width: 140px"
                v-model="queryVo.momUniqueNumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="唯一编码"
                size="mini"
              ></el-input>
            </div>
            <div>
              工具编码：
              <el-input
                style="width: 140px"
                v-model="queryVo.momMaterialCode"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="工具编码"
                size="mini"
              ></el-input>
            </div>
            <div>
              是否临期/过期：
              <el-switch v-model="queryVo.isOverdue" @change="loadData(1)">
              </el-switch>
            </div>
            <div>
              是否报废：
              <el-select
                style="width: 140px"
                v-model="queryVo.momIsScrapped"
                @change="loadData(1)"
                clearable
                size="mini"
                placeholder="是否报废"
              >
                <el-option label="否" value="0"></el-option>
                <el-option label="是" value="1"></el-option>
              </el-select>
            </div>
            <div>
              是否已送检：
              <el-select
                style="width: 120px"
                v-model="queryVo.isSentForInspection"
                @change="loadData(1)"
                clearable
                size="mini"
                placeholder="是否已送检"
              >
                <el-option label="未送检" value="0"></el-option>
                <el-option label="已送检" value="1"></el-option>
              </el-select>
            </div>
            <div>
              有效期：
              <el-date-picker size="mini" 
                style="width: 160px" @change="loadData(1)"
                v-model="queryVo.validityPeriod"
                type="month"
                placeholder="有效期">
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
          <h4>106量具检定管理</h4>
        </div>
        <div class="fx fx-group"></div>
      </div>
      <!-- 表格主体-->
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :handleRow="true"
          isType=""
          :Singlerow="true"
          :columns="columns1"
          :cellStyle="getCellStyle"
          ref="multipleTable1"
          :height="tableHeight"
          :table-data="tableData"
          @handleRowClick="handleRowClick"
          @checkbox-change="handleRowClick"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange"
        >
          <template slot="momLendingStatus" slot-scope="{ row }">
            <el-tag size="small"  v-if="!row.momApplicant" type="">否</el-tag>
            <el-tag size="small"  v-else type="success">是</el-tag>
          </template>
            <template slot="isSentForInspection" slot-scope="{ row }">
               <el-tag size="small" v-if="row.isSentForInspection=='1'"  type="success">已送检</el-tag>
               <el-tag size="small" v-else type="">未送检</el-tag>
                <el-button style="margin-left: 10px;"
                type="danger" size="mini"
                :disabled="row.momIsScrapped == 1||row.isSentForInspection==1"
                @click="itemchange(row,2)"
                >送检</el-button
              >
          </template>
          <template slot="momIsScrapped" slot-scope="{ row }">
            <el-tag size="small"  v-if="row.momIsScrapped == 0" type="">否</el-tag>
            <el-tag size="small"  v-else type="success">是</el-tag>
          </template>
          <template slot="momUniqueNumber" slot-scope="{ row }">
            <el-input size="mini"
              style="width: 96%"
              :disabled="row.momIsScrapped == 1"
              v-model="row.momUniqueNumber"
              @blur="momUniqueNumberblur(row)"
              placeholder="唯一编号"
            ></el-input>
          </template>
          <template slot="verificationDate" slot-scope="{ row }">
            <el-date-picker size="mini"
              style="width: 96%"
              @change="momUniqueNumberblur(row)"
              :disabled="row.momIsScrapped == 1"
              v-model="row.verificationDate"
              type="date"
              placeholder="检定日期"
            >
            </el-date-picker>
          </template>
          <template slot="validityPeriod" slot-scope="{ row }">
            <el-date-picker size="mini"
              style="width: 96%"
              @change="momUniqueNumberblur(row)"
              :disabled="row.momIsScrapped == 1"
              v-model="row.validityPeriod"
              type="date"
              placeholder="有效期"
            >
            </el-date-picker>
          </template>
          <template slot="momNotes" slot-scope="{ row }">
            <el-input size="mini"
              style="width: 96%"
              @blur="momUniqueNumberblur(row)"
              :disabled="row.momIsScrapped == 1"
              v-model="row.momNotes"
              placeholder="备注"
            ></el-input>
          </template>
          <template slot="action" slot-scope="{ row }">
            <el-button
              type="danger" size="mini"
              :disabled="row.momIsScrapped == 1"
              @click="itemchange(row,1)"
              >报废</el-button
            >
           
          </template>
        </VTable>
      </div>
    </div>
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
      columns1: [
        {
          label: "名称",
          width: "140",
          prop: "momMaterialName",
          align: "center",
        },
        {
          label: "型号",
          width: "140",
          prop: "momModelNumber",
          align: "center",
        },
        // {
        //   label: "规格",
        //   prop: "momSpecification",
        //   align: "center",
        // },
        {
          label: "工具编码",
          align: "center",
          width: "140",
          prop: "momMaterialCode",
        },
        {
          label: "唯一编号",
          width: "150",
          align: "center",
          slot: "momUniqueNumber",
        },
        {
          label: "检定日期",
          align: "center",
          width: "150",
          slot: "verificationDate",
        },
        {
          label: "有效期",
          align: "center",
          width: "150",
          slot: "validityPeriod",
        },
        {
          label: "是否借出",
          align: "center",
          width: "110",
          slot: "momLendingStatus",
        },
         {
          label: "是否已送检",
          align: "center",
          width:'160',
          slot: "isSentForInspection",
        },
        {
          label: "借用人",
          width: "140",
          align: "center",
          prop: "momApplicant",
        },
        {
          label: "借用时间",
          width: "150",
          align: "center",
          prop: "momDocumentTime",
        },
        {
          label: "是否已报废",
          align: "center",
          width: "110",
          slot: "momIsScrapped",
        },
        {
          label: "备注",
          align: "center",
          width: "170",
          slot: "momNotes",
        },
        {
          label: "操作",
          align: "center",
          fixed: "right",
          width: "110px",
          slot: "action",
        },
      ],
      momjobnumberDataList: [], //工号下拉数据
      partsDrawingNumberList: [], //部件图号下拉数据
      tableHeight: "", //列表高度
      handleRowClickdata: {}, //主列表行点击数据
      // 主列表筛选条件
      queryVo: {
        validityPeriod: "", //有效期
        isSentForInspection: "", //是否已送检
        momLendingStatus: "", //是否借出
        momMaterialName: "", //名称
        momSpecification: "", //规格
        momModelNumber: "", //型号
        momMaterialCode: "", //工具编码
        momUniqueNumber: "", //唯一编号
        isOverdue: false, //是否临期/过期 false未 true过期
        momIsScrapped: "", //是否报废 0否 1是
      },
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据

      disabled: false, //按钮禁用
      loading: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 50, 100, 150],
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
        this.tableHeight = window.innerHeight - 200 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 200 + "px";
    this.loadData(); //获取主页面数据
  },

  methods: {
    // 唯一编号失去聚焦
    momUniqueNumberblur(row) {
      if (!row.momUniqueNumber) {
        row.momUniqueNumber = row.momUniqueNumber2;
      }
      this.modifyMeasuringToolCheck(row);
    },
    // 执行修改接口
    modifyMeasuringToolCheck(row) {
      let datas = { ...row };
       if(row.validityPeriod!=row.validityPeriod2){
           datas.isSentForInspection=0
        }
     datas.validityPeriod = datas.validityPeriod? util.datachange2(datas.validityPeriod) + " 00:00:00": "",
     datas.verificationDate = datas.verificationDate? util.datachange2(datas.verificationDate) + " 00:00:00" : "",
     this.$http.post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/modifyMeasuringToolCheck",datas,).then((res) => {
            if (res.status == 200) {
              if (res.data.code == 200) {
                // 判断检定日期是发生 变化  如果有变化就就修改是否已送检字段=0
                if(row.validityPeriod!=row.validityPeriod2){
                  row.isSentForInspection=0
                }
                // this.$message.success("修改成功");
              } else {
                this.$message.error(res.data.message);
              }
            }
          });
    },
    checkValidity(validityPeriod) {
      // 兼容低版本浏览器的 padStart 方法
      const padStart = (str, length, padChar) => {
        str = String(str);
        while (str.length < length) {
          str = padChar + str;
        }
        return str;
      };

      // 工具函数：格式化日期为 YYYY-MM-DD（仅保留年月日，消除时分秒干扰）
      const formatDateToYMD = (date) => {
        const year = date.getFullYear();
        const month = padStart(date.getMonth() + 1, 2, "0");
        const day = padStart(date.getDate(), 2, "0");
        return `${year}-${month}-${day}`;
      };

      try {
        // 1. 校验入参非空
        if (!validityPeriod) {
          console.error(`【日期校验】有效期（validityPeriod）不能为空`);
          return false;
        }

        // 2. 解析有效期为日期对象，校验格式合法性
        const validBaseDate = new Date(validityPeriod);
        if (isNaN(validBaseDate.getTime())) {
          console.error(
            `【日期校验】有效期格式错误：${validityPeriod}，仅支持 YYYY-MM-DD / YYYY/MM/DD`,
          );
          return false;
        }
        // 格式化有效期（仅保留年月日）
        const validBaseDateStr = formatDateToYMD(validBaseDate);

        // 3. 计算「当前日期 + 7天」（核心：生效判断的临界日期）
        const currentDate = new Date();
        currentDate.setHours(0, 0, 0, 0); // 重置时分秒，避免时间干扰
        const currentPlus7Days = new Date(currentDate);
        currentPlus7Days.setDate(currentDate.getDate() + 7); // 自动处理跨月/跨年
        const currentPlus7DaysStr = formatDateToYMD(currentPlus7Days);

        // 4. 转换为时间戳（数值对比最精准，避免字符串歧义）
        const validBaseTime = new Date(validBaseDateStr).getTime();
        const currentPlus7DaysTime = new Date(currentPlus7DaysStr).getTime();
        // 5. 核心判断：有效期 ≤ 当前日期+7天 → 生效
        const isEffective = validBaseTime <= currentPlus7DaysTime;
        return isEffective;
      } catch (error) {
        console.error(`【日期校验】异常：`, error);
        return false;
      }
    },
    getCellStyle({ row, column }) {
      if (row.validityPeriod && row.momIsScrapped != "1") {
        const isEffective = this.checkValidity(row.validityPeriod);
        if (isEffective) {
          return {
            backgroundColor: "#f56c6c",
            // color: "#fff",
          };
        }
      }
      return {};
    },
    // 1报废 2报检
    itemchange(row,type) {
      if(type==1){
        this.$confirm("此操作将报废该量具, 是否继续?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          let loadingInstance = this.$Loading.service();
          let datas = { ...row };
          (datas.validityPeriod = datas.validityPeriod
            ? util.datachange2(datas.validityPeriod) + " 00:00:00"
            : ""),
            (datas.verificationDate = datas.verificationDate
              ? util.datachange2(datas.verificationDate) + " 00:00:00"
              : ""),
            (datas.momIsScrapped = "1");
          this.$http
            .post(
              "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/modifyMeasuringToolCheck",
              datas,
            )
            .then((res) => {
              this.$nextTick(() => {
                loadingInstance.close();
              });
              if (res.status == 200) {
                if (res.data.code == 200) {
                  row.momIsScrapped = "1";
                  this.$message.success("报废成功");
                } else {
                  this.$message.error(res.data.message);
                }
              }
            });
        })
        .catch(() => {});
      }else{
        this.$confirm("确定要送检吗?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          let loadingInstance = this.$Loading.service();
          let datas = { ...row };
           datas.isSentForInspection=1
          this.$http
            .post(
              "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/modifyMeasuringToolCheck",
              datas,
            )
            .then((res) => {
              this.$nextTick(() => {
                loadingInstance.close();
              });
              if (res.status == 200) {
                if (res.data.code == 200) {
                  row.isSentForInspection = 1
                  this.$message.success("送检成功");
                } else {
                  this.$message.error(res.data.message);
                }
              }
            });
        })
        .catch(() => {});
      }
      
    },
    // 查询对应的文件信息
    getfileinfodata(row) {
      this.detailrowitem = row;
      let loadingInstance = this.$Loading.service();
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/getFileInfo/" +
            row.id,
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              if (res.data.result) {
                res.data.result.forEach((item) => {
                  item.ids = item.id || util.generateuuid();
                  item.fileInfo = item.fileInfo
                    ? JSON.parse(item.fileInfo)
                    : item.fileInfo;
                });
              }
              this.queryDJInfoList = res.data.result || [];
              this.$refs.modal.handchange(true);
            } else {
              this.$message.error(res.data.info || "附件信息查询失败");
            }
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
        pageNum: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
        datas.validityPeriod=datas.validityPeriod?util.FormatTime(datas.validityPeriod,1):"" 
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/selectMeasuringToolCheckList",
          datas,
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            this.material_detail = [];
            if (res.data.code == 200) {
              res.data.result.forEach((item) => {
                item.momUniqueNumber2 = item.momUniqueNumber || "";
              });
              res.data.result.forEach(item=>{
                 item.validityPeriod2=item.validityPeriod
              })
              this.tableData = res.data.result || [];
              this.isPagination.total = res.data.total;
            } else {
              this.isPagination.total = 0;
              this.tableData = [];
            }
          }
        });
    },

    // 主列表行点击事件
    handleRowClick(row) {
      return;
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
  /* background-color: #f7adad; */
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
