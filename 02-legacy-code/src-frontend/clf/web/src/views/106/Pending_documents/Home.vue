<template>
  <div>
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view" style="padding-top: 0">
            <div>
              工具工装名称
              <el-input
                style="width: 150px"
                v-model="queryVo.momToolinaId_MomMaterialName"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="工具工装名称"
                size="mini"
              ></el-input>
            </div>
            <div>
              状态
              <el-select size="mini"
                style="width: 150px"
                @change="loadData(1)"
                clearable
                filterable
                v-model="queryVo.momProcessState"
              >
                <el-option label="待处理" value="0"></el-option>
                <el-option label="已处理" value="1"></el-option>
              </el-select>
            </div>
            <div>
              经手人
              <el-input
                style="width: 150px"
                v-model="queryVo.momProcessUser_Name"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="经手人"
                size="mini"
              ></el-input>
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
        <div class="fx" style="align-items: center">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>工具工装待处理单据</h4>
        </div>
        <div class="fx fx-group"></div>
      </div>
      <!-- 表格主体  -->
      <div class="table-body fx-fill">
        <div>
          <VTable
            :isBorder="true"
            :columns="columns"
            ref="multipleTable"
            :height="tableHeight"
            :handleRow="true"
            :Singlerow="true"
            isType=""
            :table-data="tableData"
            :isPagination="isPagination"
            @handlePageSize="handlePageSize"
            @handlePageNumber="handlePageNumber"
          >
            <template slot="momReplaceReturnState" slot-scope="{ row }">
              <span v-if="row.momReplaceReturnState == '0'">更换</span>
              <span v-if="row.momReplaceReturnState == '1'">归还</span>
              <span v-if="row.momReplaceReturnState == '2'">报废</span>
            </template>
            <!-- 处理类型 -->
            <template slot="momProcessType" slot-scope="{ row }">
              <span v-if="row.momProcessType == '0'">报废</span>
              <span v-if="row.momProcessType == '1'">维修</span>
              <span v-if="row.momProcessType == null">-</span>
            </template>
            <!-- 工具工装名称 -->
            <template slot="momToolinaId_MomMaterialName" slot-scope="{ row }">
              <span>{{ row.momToolinaId.momToolinaId_MomMaterialName }}</span>
            </template>
            <!-- 单据状态 -->
            <template slot="momProcessState" slot-scope="{ row }">
              <el-tag size="small"
                v-if="row.momProcessState == '0'"
                type="danger"
                effect="dark"
                >待处理</el-tag
              >
              <el-tag size="small"
                v-if="row.momProcessState == '1'"
                type="success"
                effect="dark"
                >已处理</el-tag
              >
            </template>
            <!-- 分类 -->
            <template slot="momToolinaId_MomMaterialType" slot-scope="{ row }">
              <span>{{ row.momToolinaId.momToolinaId_MomMaterialType }}</span>
            </template>
            <!-- 物料编码 -->
            <template slot="momToolinaId_MomMaterialCode" slot-scope="{ row }">
              <span>{{ row.momToolinaId.momToolinaId_MomMaterialCode }}</span>
            </template>
            <!-- 规格型号 -->
            <template slot="momToolinaId_MomSpecification" slot-scope="{ row }">
              <span>{{
                row.momToolinaId.momToolinaId_MomSpecification || "-"
              }}</span>
            </template>
            <!-- 单位 -->
            <template slot="momToolinaId_MomUnit" slot-scope="{ row }">
              <span>{{ row.momToolinaId.momToolinaId_MomUnit }}</span>
            </template>

            <template slot="momCreateEdit" slot-scope="{ row }">
              <span>{{ row.momCreateEdit.createdBy }}</span>
            </template>
            <template slot="momProcessUser" slot-scope="{ row }">
              <span>{{ row.momProcessUser.momProcessUser_Name }}</span>
            </template>
            <template slot="action" slot-scope="{ row }">
              <el-button
                type="danger"
                size="mini"
                :disabled="row.momProcessState == 1"
                @click="flag_change(row, 3)"
                >维修完成</el-button
              >
              <el-button
                type="danger"
                size="mini"
                :disabled="row.momProcessState == 1"
                @click="flag_change(row, 2)"
                >报废处理</el-button
              >
            </template>
          </VTable>
        </div>
      </div>
    </div>
    <modals
      ref="confirmmodal"
      :modal_title="handleRowClickdata.type=='2'?'报废':'维修'"
      :button_show="true"
      save_title="确 定"
      @cancellation="cancellation"
      top="4vh"
      modal_width="90%"
      @save="confirmmodal_change"
    >
      <div>
        <h5>最多选择{{ handleRowClickdata.momNumber }}条数据</h5>
        <VTable
          :isBorder="true"
          :handleRow="true"
          :Singlerow="false"
          isType="selection"
          :columns="confirmDatacolumns1"
          height="58vh"
          :table-data="confirmData"
          @selection-change="confirmDataChange1"
        >
        </VTable>
      </div>
    </modals>
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "HomeView",
  components: {
    modals,
    VTable,
  },

  data() {
    return {
      confirmData: [], //弹窗数据列表
      confirmDatacolumns1: [
        {
          label: "统一编码",
          prop: "momuniquenumber",
          align: "center",
        },
        {
          label: " 名称",
          width: "120",
          prop: "mommaterialname",
          align: "center",
        },
        {
          label: "物料编码/图号",
          width: "140",
          prop: "mommaterialcode",
          align: "center",
        },
        {
          label: "物料类型",
          width: "120",
          prop: "mommaterialtype",
          align: "center",
        },
        {
          label: "型号",
          prop: "mommodelnumber",
          align: "center",
        },
        {
          label: "规格",
          prop: "momspecification",
          align: "center",
        },
        {
          label: "单位",
          prop: "momunit",
          align: "center",
        },
        {
          label: "分类",
          prop: "momtype",
          align: "center",
        },
      ],
      confirmData1ids: [],

      teamsList: [], //班组下拉数据
      handleRowClickdata: {}, //主列表行点击数据
      headerdata: {}, //列表头部数据
      // 组列表筛选条件
      queryVo: {
        momToolinaId_MomMaterialName: "",
        momProcessState: "",
        momProcessUser_Name: "",
      },
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "单据类型",
          width: "110",
          slot: "momReplaceReturnState",
          prop: "momReplaceReturnState",
          align: "center",
        },
        {
          label: "处理类型",
          width: "110",
          slot: "momProcessType",
          align: "center",
        },
        {
          label: "单据状态",
          width: "110",
          slot: "momProcessState",
          align: "center",
        },
        {
          label: "工具工装名称",
          width: "140",
          slot: "momToolinaId_MomMaterialName",
          align: "center",
        },
        {
          label: "分类",
          width: "110",
          slot: "momToolinaId_MomMaterialType",
          align: "center",
        },
        {
          label: "物料编码/图号",
          width: "150",
          slot: "momToolinaId_MomMaterialCode",
          align: "center",
        },
        {
          label: "规格型号",
          width: "140",
          slot: "momToolinaId_MomSpecification",
          align: "center",
        },
        {
          label: "单位",
          width: "100",
          slot: "momToolinaId_MomUnit",
          align: "center",
        },
        {
          label: "数量",
          width: "100",
          prop: "momNumber",
          align: "center",
        },
        {
          label: "操作时间",
          width: "170",
          prop: "momReplacementTime",
          align: "center",
        },
        {
          label: "借出人",
          slot: "momCreateEdit",
          align: "center",
        },
        {
          label: "经手人",
          slot: "momProcessUser",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: "200",
          fixed: "right",
          align: "center",
        },
      ],
      disabled: false, //按钮禁用
      loading: false,
      tableHeight:'',
      // 主列表分页参数
      isPagination: {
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
        this.tableHeight = window.innerHeight - 170+'px'
      })()
    }
  },
  created() {
    this.tableHeight = window.innerHeight - 170+'px'
    this.loadData();
  },
  methods: {
    confirmDataChange1(e) {
      this.confirmData1ids = e;
    },
    // 弹窗确定
    confirmmodal_change() {
      if (this.confirmData1ids.length == 0) {
        this.$message({ type: "error", message: "请选择数据" });
        return;
      }
      if (this.confirmData1ids.length > this.handleRowClickdata.momNumber) {
        this.$message({
          type: "error",
          message: "只能选择" + this.handleRowClickdata.momNumber + "条数据",
        });
        return;
      }
      let datalist=[]
      this.confirmData1ids.forEach((item)=>{
        datalist.push(
           {
             MXID: this.handleRowClickdata.parentID, //出入库明细ID
            kcmxID: item.id, //库存明细ID
            // kcID: this.handleRowClickdata.kcid, //库存ID
            mainId: '', //出入主表Id
            wlId: this.handleRowClickdata.momToolinaId.momToolinaId, //工具id
            ID: this.handleRowClickdata.id, //借用还回ID
            flag: "0", //是否通过 0：通过 1：不通过
            type: this.handleRowClickdata.type, //类型（0：更换 1：还回 2：报废 3：维修）
            hrhcType: 0, //换入换出类型（0：换入 1：换出 ）
            momNumber: 1, //数量
            kqId: this.handleRowClickdata.momReservoirAreaId.momReservoirAreaId, //库区id
            hwId: this.handleRowClickdata.momGoodSalLocationId.momGoodSalLocationId, //货位id
            // shopId: this.Basicinformation.shopId, //车间id
           },
        )
      })
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/examinePassOrNotPassLastest",
          datalist
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({
                type: "success",
                message: "操作成功！",
              });
              this.cancellation()
              setTimeout(() => {
                this.loadData();
              }, 200);
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "后端接口异常，请联系管理员！",
              });
            }
          }
        });
    },
    // /关闭弹窗
    cancellation() {
      this.confirmData = [];
      this.$refs.confirmmodal.handchange(false);
    },
    // 获取更换列表数据
    getKCMXYFFByKcId(row, e) {
      let loadingInstance = this.$Loading.service();
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getKCMXYFFByKcId/" +this.handleRowClickdata.parentID).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              if (res.data.result && res.data.result.length > 0) {
                this.confirmData = res.data.result || [];
                this.$refs.confirmmodal.handchange(true);
                return;
              } else {
                return
                this.$Loading.service();
                this.$http
                  .post(
                    "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/examinePassOrNotPassNew",
                    [
                      {
                        MXID: row.parentID, //明细ID
                        ID: row.id, //借用还回ID
                        type: e, //类型（0：更换 1：还回 2：报废  3：维修）
                        momNumber: row.momNumber, //数量
                      },
                    ]
                  )
                  .then((res) => {
                    let loadingInstance = this.$Loading.service();
                    this.$nextTick(() => {
                      loadingInstance.close();
                    });
                    if (res.status == 200) {
                      if (res.data.code == 200) {
                        this.$message({
                          type: "success",
                          message: "操作成功！",
                        });
                        setTimeout(() => {
                          this.loadData();
                        }, 200);
                      } else {
                        this.$message({
                          type: "error",
                          message:
                            res.data.message || "后端接口异常，请联系管理员！",
                        });
                      }
                    }
                  });
              }
            } else {
              this.confirmData = [];
            }
          }
        });
    },
    // 维修完成  报废处理
    flag_change(row, e) {
      row.type=e
      this.handleRowClickdata = row;
      this.getKCMXYFFByKcId(row, e);
    },
    //  表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },

    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      let loadingInstance = this.$Loading.service();
      let datas = {
        datalist: [],
        IsUsePagination: true,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      for (var i in this.queryVo) {
        if (this.queryVo[i]) {
          datas.datalist.push({
            name: i,
            value: this.queryVo[i],
            Compare:
              i == "momToolinaId_MomMaterialName" || i == "momProcessUser_Name"
                ? 6
                : 0,
          });
        }
      }
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/gjgzdcldj_frm/extension/filter",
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
            this.isPagination.total = 0;
            this.tableData = [];
          }
        });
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
    },
    // 重置主列表筛选条件
    resetForm() {
      this.queryVo.momProcessState = "",
      this.queryVo.momToolinaId_MomMaterialName = "",
      this.queryVo.momProcessUser_Name = "",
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
.formview > div:nth-child(1) {
  width: 120px;
  text-align: right;
}

.formview {
  width: 100%;
  display: flex;
  align-items: center;
  padding-bottom: 30px;
}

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
  margin: auto;
  padding-top: 10px;
  padding-bottom: 0;
}

.header_view > div > span {
  font-weight: 600;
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
</style>
