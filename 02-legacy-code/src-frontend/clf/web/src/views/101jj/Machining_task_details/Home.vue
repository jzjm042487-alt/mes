<template>
  <div class="page-container" >
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp" @submit.native.prevent>
          <div class="flex" style="padding-top: 0">
            <div style="padding-right: 15px">
              工号
              <el-input
                style="width: 160px"
                v-model="queryVo.momJobNumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="工号"
                size="mini"
              ></el-input>
            </div>
            <div style="padding-right: 15px">
              部件图号
              <el-input
                style="width: 160px"
                v-model="queryVo.momPartDrawingNumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="部件图号"
                size="mini"
              ></el-input>
            </div>
            <div style="padding-right: 15px">
              零件图号
              <el-input
                style="width: 160px"
                v-model="queryVo.compDrawing"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="零件图号"
                size="mini"
              ></el-input>
            </div>
            <div style="padding-right: 15px">
              工序编码
              <el-input
                style="width: 160px"
                v-model="queryVo.processCode"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="工序编码"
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
    <div class="f-page-main">
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>机加任务明细, <span style="font-size: 14px;">共({{ tableData.length }})条</span> </h4>
        </div>
        <div class="fx fx-group">
          <el-button
            size="mini"
            @click="inspectclick(3)"
          >接口日志</el-button>
        </div>
      </div>

      <div class="table-body fx-fill">
        <!-- 🔥 表格：保留height:100%撑满，不写死内部高度 -->
        <el-table
          :data="tableData" 
          :border="true"
          style="width:100%;height:100%"
          :cell-style="cellStyle"
          :header-cell-style="tableHeaderColor"
          ref="ELTABLE1"
          header-row-class-name="table-title"
          stripe highlight-current-row hover
          v-loading="loading"
        >
          <el-table-column
            align="center" 
            type="index"
            width="60"
            label="序号"
          ></el-table-column>
          <el-table-column
            align="center"
            label="工号"
            prop="momJobNumber"
            width="100"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="部件图号"
            width="130" show-overflow-tooltip
            prop="momPartDrawingNumber"
            resizable 
          ></el-table-column>
          <el-table-column
            align="center"
            label="下发状态"
            width="100"
            prop="planStatus"
            resizable
          >
            <template slot-scope="{ row }">
              <el-tag size="mini" v-if="row.planStatus == 0" type="info" effect="dark">未下发</el-tag>
              <el-tag size="mini" v-if="row.planStatus == 1" type="warning" effect="dark">下发失败</el-tag>
              <el-tag size="mini" v-if="row.planStatus == 2" type="success" effect="dark">已下发</el-tag>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="生产状态"
            width="100"
            prop="productStatus"
            resizable
          >
            <template slot-scope="{ row }">
              <el-tag size="small" v-if="row.productStatus == 0||row.productStatus == null" type="info" effect="dark">未开工</el-tag>
              <el-tag size="small" v-if="row.productStatus == 1" type="warning" effect="dark">已开工</el-tag>
              <el-tag size="small" v-if="row.productStatus == 2" type="success" effect="dark">已完工</el-tag>
              <el-tag size="small" v-if="row.productStatus == 3" type="success" effect="dark">已报工</el-tag>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="任务类型"
            prop="taskSource"
            resizable
          >
            <template slot-scope="{ row }">
              <span v-if="row.taskSource == 0">常规</span>
              <span v-else-if="row.taskSource == 1">核电</span>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="零件图号"
            width="150"
            show-overflow-tooltip
            prop="compDrawing"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="零件名称"
            width="150" show-overflow-tooltip
            prop="compName"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="数量"
            prop="qty"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="工序编码"
            width="110"
            prop="processCode"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="工序名称"
            show-overflow-tooltip
            width="130"
            prop="processName"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            width="130"
            label="工序内容"
            show-overflow-tooltip
            prop="processContent"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="工序序号"
            prop="processSerialNumber"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="准节工时"
            prop="zjHours"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="单件工时"
            prop="djHours"
            resizable
          ></el-table-column>
        </el-table>
        
      </div>
    </div>

  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";

export default {
  name: "HomeView",
  components: { modals, VTable },
   props: {
          parameterdata: {
            type: Object,
            default: () => {}
          }
        },
  data() {
    return {
      handleRowClickdata: {},
      queryVo: {
        momJobNumber: "",
        momPartDrawingNumber: "",
        processCode: "",
        compDrawing: "",
      },
      tableData: [],
      selectData: [],
      topWin: "",
      disabled: false,
      loading: false,
      isPagination: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
    };
  },
  computed: {},
  watch: {
    tableData: {
      handler() {
        // 数据更新后强制重绘表格，修复滚动计算
        this.$nextTick(() => {
          this.$refs.ELTABLE1.doLayout();
        });
      },
      deep: true
    }
  },
  mounted() {},
  created() {
    this.loadData();
    let topWin = window.self;
    try {
      while (topWin.location.origin === topWin.parent.location.origin) {
        if (topWin != topWin.parent) {
          topWin = topWin.parent;
          this.topWin = topWin;
        } else {
          break;
        }
      }
    } catch (e) {
      throw new Error("未找到顶级window对象");
    }
  },
  methods: {

    get_workshopList() {
      let loadingInstance = this.$Loading.service();
      let datas = { datalist: [], IsUsePagination: false };
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/gcjmsymgcglform_frm/extension/filter", this.$axiosdata(datas)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          res.data.returnValue.result.forEach((item) => {
            item.name = item.momProcessCode + "/" + item.momProcessName;
          });
          this.workshopList = res.data.returnValue.result;
          setTimeout(() => { this.loadData(1); }, 100);
        } else {
          this.workshopList = [];
        }
      });
    },
    datalist_change(row, type) {
      if (type == 1) {
        this.handleRowClickdata = row;
        Object.assign(this.submitdata, row);
        this.submitdata.standardProcessId = row.standardProcessId.standardProcessId;
        this.get_queryCompDrawing(this.submitdata.compDrawing);
        this.submitdata.compDrawing = row.compDrawing + "/" + row.compName;
        this.get_ProcessList(this.submitdata.processCode);
        this.$refs.modal.handchange(true);
      } else if (type == 2) {
        this.$confirm("删除后不可恢复，确定要删除吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
          let ids = this.selectData.map((item) => String(item.id));
          let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/machiningTask/machiningTaskService/delete", ids).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
              if (res.data.code == 200) {
                this.$message({ type: "success", message: "删除成功！" });
                setTimeout(() => { this.loadData(1); }, 300);
              } else {
                this.$message({ type: "error", message: res.data.message || "删除失败！" + res.data.code });
              }
            }
          });
        }).catch(() => {});
      } else {
        this.imgUrl = "http://" + location.host + "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" + row.attachmentId;
        this.Preview_popup = true;
      }
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      } else {
        return "height:25px;font-weight: 400;font-size:13px";
      }
    },
    cellStyle({ row, column, rowIndex, columnIndex }) {
      return { padding: "5px 0", fontSize: "13px" };
    },
    cancellation(e) {
      this.ProcessList = [];
      this.queryCompDrawingList = [];
      this.$refs.modal.handchange(false);
      this.submitdata = util.resetForm(this.submitdata);
    },
    saveclick(e) {
      if (!this.submitdata.momProgramNumber) {
        this.$message({ type: "error", message: "请输入程序号" });
        return;
      }
      if (this.submitdata.compDrawing == "") {
        this.$message({ type: "error", message: "请选择零件图号" });
        return;
      }
      let datas = { ...this.submitdata };
      datas.momProgramNumber = util.trim(datas.momProgramNumber);
      datas.compDrawing = datas.compDrawing.split("/")[0];
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/machiningTask/machiningTaskService/insertOrUpdate", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.$message({ type: "success", message: "保存成功！" });
            this.cancellation();
            setTimeout(() => { this.loadData(1); }, 300);
          } else {
            this.$message({ type: "error", message: res.data.message || "保存失败" + res.data.code });
          }
        }
      });
    },
    get_queryQcGroupItemdetail() {
      let datas = { datalist: [], IsUsePagination: false };
      for (var i in this.queryVo) {
        if (this.queryVo[i]) {
          datas.datalist.push({ name: i, value: this.queryVo[i], Compare: 6 });
        }
      }
      this.loading = true;
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/jjrw/v1.0/jjjhlist101_frm/extension/filter", this.$axiosdata(datas)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); this.loading = false; });
        if (res.status == 200) {
          res.data.returnValue.result.forEach((item) => {
            item.quality = item.qty || "";
          });
          this.tableData = res.data.returnValue.result || [];
        } else {
          this.tableData = [];
        }
      }).catch(() => {
        this.loading = false;
        loadingInstance.close();
      });
    },
    loadData(e) {
      this.get_queryQcGroupItemdetail();
    },
    inspectclick(e) {
      const SESSION_ID = JSON.parse(window.sessionStorage.getItem("BE_SESSION_ID")) || [
        {
          "eyJzZXNzaW9uSWQiOiI0ODgwYTNjMy00NTMzLTQ1OTEtOTliOC1hMzljNTk1OGZiYmIiLCJ0YWJJZCI6IjRkZDZmMDQxLWQ5MDktNDdmZC1hZmY5LThhZDU1ZTk4YjM5NiIsImZ1bmNJZCI6IjRkZDZmMDQxLWQ5MDktNDdmZC1hZmY5LThhZDU1ZTk4YjM5NiIsImFwcElkIjpudWxsLCJhcHBFbnRyYW5jZSI6bnVsbCwiYm9JZCI6IjJlMmNjZjM0LTBmMDgtMTQzOS05NmJjLTMyZTIyOTZhMzcxMCIsIm1lbnVOYW1lIjoi5YWs5Y%2B4566h55CGIn0%3D_4dd6f041-d909-47fd-aff9-8ad55e98b396_http://10.81.132.33:5200/api/dgmompt/dgmomgl/v1.0/gcjmhqygsglform_frm/service/createsession":
            "bef1debf68b98eb38a6777520bd4d5acc31",
        },
      ];
      if (typeof SESSION_ID == "object") {
        const SESSION_DATA = Object.keys(SESSION_ID)[0];
        let end = SESSION_DATA.search("_http");
        const TOKEN = SESSION_DATA.substring(0, end);
        this.topWin.gspframeworkService.rtf.func.openMenu({
          appMode: "spa",
          appType: "menu",
          formToken: TOKEN,
          token: TOKEN,
          funcId: "1e445f75-6ccd-e6a1-266e-f3e6c1254d69",
          tabId: "1e445f75-6ccd-e6a1-266e-f3e6c1254d69",
        });
      }
    },
    resetForm() {
      this.queryVo = util.resetForm(this.queryVo);
      this.loadData(1);
    },
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.loadData(1);
    },
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.loadData();
    },
    handleSelectionChange(e) {
      this.selectData = e;
    },
  },
};
</script>

<style scoped>


.f-page-main {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  min-height: 0; /* 关键：允许flex子项收缩，不被内容撑开 */
}

.table-body {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-height: 0;
  overflow: hidden;
}

/* 只给当前页面的主表格生效，不影响弹窗里的 VTable */
.table-body ::v-deep .el-table {
  flex: 1 !important;
  height: 100% !important;
  display: flex;
  flex-direction: column;
}
.table-body ::v-deep .el-table__inner-wrapper {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-height: 0;
}
.table-body ::v-deep .el-table__body-wrapper {
  flex: 1;
  overflow-y: auto !important;
  overflow-x: auto !important;
  min-height: 0 !important;
}

/* 原有样式保留 */
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 15px;
}

.titles {
  width: 80px;
  font-weight: 600;
  display: flex;
  justify-content: flex-end;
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

.header_view > div:nth-child(1) {
  width: 100%;
  display: flex;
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