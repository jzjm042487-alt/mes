<template>
  <div>
    <!-- 搜索栏-->
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex" style="padding-top: 0">
            <div style="padding-right: 15px">
              工序编码/名称
              <el-select size="mini"
                @change="loadData(1)"
                style="width: 300px"
                remote
                reserve-keyword
                :remote-method="remoteMethod"
                clearable
                filterable
                placeholder="工序编码/名称"
                v-model="queryVo.standardProcessId"
              >
                <el-option
                  v-for="(item, index) in StandardprocessList"
                  :key="index"
                  :label="item.name"
                  :value="item.id"
                ></el-option>
              </el-select>
            </div>
            <div style="padding-right: 15px">
              工步信息
              <el-input
                style="width: 160px"
                v-model="queryVo.stepInformation"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="工步信息"
                size="mini"
              ></el-input>
            </div>
            <div style="padding-right: 15px">
              SOP名称
              <el-input
                style="width: 160px"
                v-model="queryVo.sopName"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="SOP名称"
                size="mini"
              ></el-input>
            </div>
            <div style="padding-right: 15px">
              车间
              <el-select
                @change="loadData(1)"
                style="width: 160px"
                clearable size="mini"
                filterable
                placeholder="选择车间"
                v-model="queryVo.workShopId"
              >
                <el-option
                  v-for="(item, index) in workshopList"
                  :key="index"
                  :label="item.momFactoryName"
                  :value="item.id"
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
    <!-- 主页表格 -->
    <div class="main-table">
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>SOP绑定</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" @click="inspectclick">新增</el-button>
        </div>
      </div>
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :columns="columns"
          ref="multipleTable"
          :height="tableHeight"
          :table-data="tableData"
          @selection-change="handleSelectionChange"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
        >
          <template slot="createdBy" slot-scope="{ row }">
            <span>{{ row.momCreateEdit.createdBy || "-" }}</span>
          </template>
          <template slot="createdOn" slot-scope="{ row }">
            <span>{{ row.momCreateEdit.createdOn || "-" }}</span>
          </template>
          <template slot="hasAvailable" slot-scope="{ row }">
            <el-switch
              @change="switch_change(row)"
              v-model="row.elswitch"
            ></el-switch>
          </template>
          <template slot="action" slot-scope="{ row }">
            <el-button size="mini" @click="datalist_change(row, 3)"
              >预览</el-button
            >
            <el-button size="mini" @click="datalist_change(row, 1)"
              >编辑</el-button
            >
            <el-button
              size="mini"
              style="background-color: #f78989; border: 1px solid #f78989"
              @click="datalist_change(row, 2)"
              >删除</el-button
            >
          </template>
        </VTable>
      </div>
    </div>
    <!-- SOP维护弹窗组件 -->
    <SopBindingDialog
      ref="SopBindingDialog"
      :workshopList="workshopList"
      @saveclick="loadData(1)"
    />
    <!-- 预览弹窗 -->
    <el-dialog
      title="PDF预览"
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
        style="width: 100%; height: 75vh"
      ></iframe>
    </el-dialog>
  </div>
</template>

<script>
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
import SopBindingDialog from "./SopBindingDialog.vue";
export default {
  name: "HomeView",
  components: {
    VTable,
    SopBindingDialog,
  },
  data() {
    return {
      Preview_popup: false, //pdf预览弹窗
      fileUrl: "", //pdf预览路径
      workshopList: [], //车间数据
      StandardprocessList: [], //标准工序数据
      handleRowClickdata: {}, //主列表行点击数据
      // 组列表筛选条件
      queryVo: {
        workShopId: "", //车间id
        standardProcessId: "", //选择工序
        stepInformation: "", //工步信息
        sopName: "", //sop名称
      },
      detailtableData: [], //弹窗列表数据
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "工序编码",
          prop: "ProcessCode",
          align: "center",
        },
        {
          label: "工序名称",
          prop: "ProcessName",
          align: "center",
        },
        {
          label: "工步信息",
          prop: "stepInformation",
          align: "center",
        },
        {
          label: "SOP名称",
          prop: "sopName",
          align: "center",
        },
        {
          label: "文件名称",
          prop: "fileName",
          align: "center",
        },
        {
          label: "车间",
          prop: "workShopIdName",
          align: "center",
        },
        {
          label: "创建人",
          slot: "createdBy",
          align: "center",
        },
        {
          label: "创建时间",
          slot: "createdOn",
          align: "center",
        },

        {
          label: "操作",
          slot: "action",
          width: "210",
          align: "center",
        },
      ],
      tableHeight: "",
      disabled: false, //按钮禁用
      loading: false,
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
        this.tableHeight = window.innerHeight - 170 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 170 + "px";
    this.get_Standardprocess(); //获取标准工序维护数据
    this.get_workshopList(); //获取车间数据
  },
  methods: {
    // 获取车间数据
    get_workshopList() {
      let datas = {
        datalist: [],
        IsUsePagination: false,
      };
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/gcjmsymgcglform_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            res.data.returnValue.result.forEach((item) => {
              item.name = item.momProcessCode + "/" + item.momProcessName;
            });
            this.workshopList = res.data.returnValue.result;
            setTimeout(() => {
              this.loadData(1);
            }, 100);
          } else {
            this.workshopList = [];
          }
        });
    },
    // pdf弹窗关闭
    handleClosePreview() {
      this.Preview_popup = false;
    },
    // 开关按钮事件
    switch_change(row) {
      if (row.elswitch == true) {
        row.hasAvailable = "1";
      } else {
        row.hasAvailable = "0";
      }
      let datas = [
        {
          id: row.id,
          stepInformation: row.stepInformation, //工步信息
          sopName: row.sopName, //sop名称
          fileName: row.fileName, //文件名称
          hasAvailable: row.hasAvailable, //是否可用
          attachmentId: row.attachmentId, //附件ID
          standardProcessId: row.standardProcessId.standardProcessId, //弹窗选择标准工序的ID
          stepInformation: row.stepInformation, //工步信息输入
        },
      ];
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/sopInfo", datas)
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status != 500) {
            this.$message({ type: "success", message: "修改成功！" });
          }
        });
    },

    // 工序信息搜索
    remoteMethod(e) {
      if (e) {
        this.get_Standardprocess(e);
      }
    },
    // 获取标准工序维护数据
    get_Standardprocess(value) {
      let datas = {
        datalist: [
          {
            Relation: 2,
            name: "momProcessCode",
            value: value || "",
            Compare: 6,
          },
          {
            Relation: 1,
            name: "momProcessName",
            value: value || "",
            Compare: 6,
          },
        ],
        IsUsePagination: true,
        pageNumber: 1,
        pageSize: 100,
      };
      if (!value) {
        datas.datalist = [];
      }
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/dgyjystandardprocessmaintenance_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          if (res.status == 200) {
            res.data.returnValue.result.forEach((item) => {
              item.name = item.momProcessCode + "/" + item.momProcessName;
            });
            this.StandardprocessList = res.data.returnValue.result;
          } else {
            this.StandardprocessList = [];
          }
        });
    },
    //主列表 1编辑  2删除 3预览
    datalist_change(row, type) {
      if (type == 1) {
        this.$refs.SopBindingDialog.init("edit", row);
      } else if (type == 2) {
        this.$confirm("删除后不可恢复，确定要删除吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            let loadingInstance = this.$Loading.service();
            this.$http
              .post(
                "/api/dgmompt/dgmomgl/v1.0/sopinfopage_frm/batchdeleteandsave",
                {
                  ids: [row.id],
                }
              )
              .then((res) => {
                this.$nextTick(() => {
                  loadingInstance.close();
                });
                if (res.status != 500) {
                  this.$message({ type: "success", message: "删除成功！" });
                  setTimeout(() => {
                    this.loadData();
                  }, 300);
                  // this.$http.delete("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/"+row.attachmentId).then((res2) => {
                  // });
                }
              });
          })
          .catch(() => {});
      } else {
        this.fileUrl =
          "http://" +
          location.host +
          "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
          row.attachmentId;
        this.Preview_popup = true;
      }
    },
    //   表头样式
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
      this.handleRowClickdata = {};
      this.queryVo = util.funtrim(this.queryVo);
       let loadingInstance = this.$Loading.service();
      let datas = {
        datalist: [],
        IsUsePagination: true,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      for (var i in this.queryVo) {
        if (Array.isArray(this.queryVo[i])) {
          if (this.queryVo[i].length > 0) {
            datas.datalist.push({
              name: i,
              value: Array.isArray(this.queryVo[i])
                ? this.queryVo[i].join(",")
                : this.queryVo[i],
              Compare: i == "sopName" || i == "stepInformation" ? 6 : 0,
            });
          }
        } else {
          if (this.queryVo[i]) {
            datas.datalist.push({
              name: i,
              value: this.queryVo[i],
              Compare: i == "sopName" || i == "stepInformation" ? 6 : 0,
            });
          }
        }
      }
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/sopinfopage_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            res.data.returnValue.result.forEach((item) => {
              item.ProcessCode =
                item.standardProcessId.standardProcessId_MomProcessCode;
              item.ProcessName =
                item.standardProcessId.standardProcessId_MomProcessName;
              this.workshopList.forEach((items) => {
                if (item.workShopId == items.id) {
                  item.workShopIdName = items.momFactoryName;
                }
              });
            });
            this.tableData = res.data.returnValue.result;
            this.isPagination.total =
              res.data.returnValue.pagination.totalCount;
          } else {
            this.isPagination.total = 0;
            this.tableData = [];
          }
        });
    },

    // 新增零件申领
    inspectclick(e) {
      this.$refs.SopBindingDialog.init("add");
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
