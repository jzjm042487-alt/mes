<template>
  <div>
    <!-- 搜索栏-->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              简图名称：
              <el-input
                style="width: 140px"
                v-model="queryVo.MomDiagramName"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="简图名称"
                size="mini"
              ></el-input>
            </div>
            <div>
              工厂：
              <el-select
                style="width: 180px"
                v-model="queryVo.workshopName"
                @change="loadData(1)"
                filterable
                clearable
                size="mini"
                placeholder="工厂"
              >
                <el-option
                  v-for="(item, index) in workshopList" :key="index"
                  :label="item.momFactoryShortName"
                  :value="item.momFactoryShortName"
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
          <h4>探伤简图</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" @click="inspectclick(1)">新增</el-button>
          <el-button
            size="small"
            :disabled="tableids.length == 0"
            @click="inspectclick(2)"
            >删除</el-button
          >
        </div>
      </div>
      <!-- 表格主体 :isPagination="isPagination"-->
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :handleRow="true"
          :Singlerow="true"
          isType="selection"
          :columns="columns"
          ref="multipleTable"
          :height="tableHeight"
          :table-data="tableData"
          @checkbox-change="handleRowClick"
          @handleRowClick="handleRowClick"
          @handlePageSize="handlePageSize"
          :isPagination="isPagination"
          @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange"
        >
          <template slot="momDiagramType" slot-scope="{ row }">
            <span v-for="(item, index) in typeList" :key="index">
              <span v-if="row.momDiagramType == item.id">{{
                typeList[row.momDiagramType].name
              }}</span>
            </span>
          </template>
          <template slot="momDiagram" slot-scope="{ row }">
            <el-button
              v-if="row.momDiagram"
              style="margin-left: 10px"
              @click.stop="momDiagramchange(row)"
              size="mini"
              >预览</el-button
            >
          </template>
          <template slot="action" slot-scope="{ row }">
            <el-button size="mini" @click="inspectclick(3, row)"
              >修改</el-button
            >
          </template>
        </VTable>
      </div>
    </div>
    <!-- 弹窗组件 -->
    <FlawDetectionSketchDialog
      ref="FlawDetectionSketchDialog"
      :workshopList="workshopList"
      @saveclick="loadData(1)"
    />
    <!-- 预览弹窗 -->
    <el-dialog :visible.sync="dialogVisible" top="4vh">
      <img class="ImagePreview" :src="previewImage" alt="" />
    </el-dialog>
  </div>
</template>
<script>
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
import FlawDetectionSketchDialog from "./FlawDetectionSketchDialog.vue";
export default {
  name: "HomeView",
  components: { VTable, FlawDetectionSketchDialog },
  data() {
    return {
      typeList: [
        { id: 0, name: "坡口形式" },
        { id: 1, name: "焊缝简图" },
      ],
      dialogVisible: false,
      previewImage: "",
      handleRowClickdata: {}, //主列表行点击数据
      // 组列表筛选条件
      queryVo: {
        MomDiagramName: "", //简图名称
        workshopName: "", //工厂短名
      },
      workshopList: [], //工厂下拉数据
      tableData: [], //主列表数据
      tableids: [], //主列表选中的数据
      columns: [
        {
          label: "简图名称",
          prop: "momDiagramName",
          align: "center",
        },
        {
          label: "简图编号",
          prop: "momDiagramCode",
          align: "center",
        },
        {
          label: "简图类型",
          slot: "momDiagramType",
          align: "center",
        },
        {
          label: "工厂",
          prop: "workShopName",
          align: "center",
        },

        {
          label: "简图",
          slot: "momDiagram",
          align: "center",
        },
        {
          label: "操作",
          width: "140",
          fixed: "right",
          slot: "action",
          align: "center",
        },
      ],
      tableHeight: "",
      loading: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100, 150],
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
    this.get_workshop();
    this.loadData(); //获取主页面数据
  },
  methods: {
    // 点击预览
    momDiagramchange(row) {
      this.previewImage = row.momDiagram;
      this.dialogVisible = true;
    },
    // 表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 获取工厂数据
    get_workshop() {
      let datas = {
        datalist: [],
        IsUsePagination: false,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/gcjmsymgcglform_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          if (res.status == 200) {
            this.workshopList = res.data.returnValue.result;
          } else {
            this.workshopList = [];
          }
        });
    },

    // 执行删除接口
    Executedistribution() {
      let ids = this.tableids.map((item) => item.id);
      const loading = this.$loading({
        lock: true,
        text: "正在删除中...",
        spinner: "el-icon-loading",
      });
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/flawDetectionSketch/deleteFlawDetectionSketch",
          {
            ids: ids,
          }
        )
        .then((res) => {
          loading.close();
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({ type: "success", message: "删除成功！" });
              setTimeout(() => {
                this.loadData(1);
              }, 300);
            } else {
              this.$message.error({ message: res.data.message });
            }
          }
        });
    },
    // 主列表操作 1新增 2删除 3修改
    inspectclick(type, row) {
      switch (type) {
        case 1:
          this.$refs.FlawDetectionSketchDialog.init('add');
          break;
        case 2:
          this.$confirm("确定要撤回吗?", "温馨提示", {
            confirmButtonText: "确定",
            cancelButtonText: "取消",
            type: "warning",
          })
            .then(() => {
              this.Executedistribution();
            })
            .catch(() => {});
          break;
        case 3:
          this.$refs.FlawDetectionSketchDialog.init('edit', row);
          break;
      }
    },

    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      this.queryVo = util.funtrim(this.queryVo);
      let datas = {
        ...this.queryVo,
        currentPage: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      this.handleRowClickdata = {}; //清空行点击事件的数据
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/flawDetectionSketch/queryFlawDetectionSketch",datas).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.tableData = res.data.result;
              this.isPagination.total = res.data.total || 0;
            } else {
              this.tableData = [];
              this.isPagination.total = res.data.total;
              this.$message.error(res.data.message);
            }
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
    },
    // 重置主列表筛选条件
    resetForm() {
      this.queryVo = util.resetForm(this.queryVo);
      this.tableData = [];
      this.loadData(1);
    },
    //主列表 一页显示条数
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.loadData();
    },
    // 主列表 页码
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.loadData();
    },
    // 主列表获取选中的ids
    handleSelectionChange(e) {
      this.tableids = e;
    },
  },
};
</script>
<style scoped>
.modalupdate > div {
  padding-bottom: 15px;
}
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
