<template>
  <div >
    <!-- 搜索栏-->
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp" @submit.native.prevent>
          <div class="flex" style="padding-top: 0">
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
              程序号
              <el-input
                style="width: 160px"
                v-model="queryVo.momProgramNumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="程序号"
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
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>机加程序基础数据</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" @click="inspectclick">新增</el-button>
          <el-button
            size="small"
            :disabled="selectData.length == 0"
            style="background-color: #f78989; border: 1px solid #f78989"
            @click="datalist_change('', 2)"
            >删除</el-button
          >
        </div>
      </div>
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :columns="columns"
          isType="selection"
          ref="multipleTable"
          :height="tableHeight"
          :table-data="tableData"
          @selection-change="handleSelectionChange"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
        >
          <template slot="momTaskStatus" slot-scope="{ row }">
            <el-tag size="mini"
              v-if="!row.momTaskStatus || row.momTaskStatus == 0"
              type=""
              effect="dark"
              >待编制</el-tag
            >
            <el-tag size="mini" v-if="row.momTaskStatus == 1" type="success" effect="dark"
              >已编制</el-tag
            >
            <el-tag size="mini" v-if="row.momTaskStatus == 2" type="warning" effect="dark"
              >待编制</el-tag
            >
          </template>
          <template slot="simplifiedDiagramURLId" slot-scope="{ row }">
            <el-button
              :disabled="!row.simplifiedDiagramURLId"
              size="mini"
              @click.stop="img_change(row.simplifiedDiagramURLId)"
              >预览</el-button
            >
          </template>
          <template slot="action" slot-scope="{ row }">
            <el-button size="mini" @click.stop="datalist_change(row, 1)"
              >编辑</el-button
            >
          </template>
        </VTable>
      </div>
    </div>
    <!-- 弹窗组件 -->
    <MachiningBasicDataDialog
      ref="MachiningBasicDataDialog"
      :workshopList="workshopList"
      @saveclick="loadData(1)"
    />

    <el-dialog
      title="预览"
      top="4vh"
      center
      :visible.sync="image_Preview"
      width="40%"
      :close-on-click-modal="true"
      :show-close="false"
    >
      <img style="max-width: 100%; max-height: 70vh;display: flex;margin: auto;" :src="imgUrl" alt="" />
    </el-dialog>
  </div>
</template>

<script>
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
import MachiningBasicDataDialog from "./MachiningBasicDataDialog.vue";
export default {
  name: "HomeView",
  components: {
    VTable,
    MachiningBasicDataDialog,
  },
  data() {
    return {
      image_Preview: false, //预览弹窗
      imgUrl: "", //预览路径
      workshopList: [], //车间下拉数据
      handleRowClickdata: {}, //主列表行点击数据
      // 组列表筛选条件
      queryVo: {
        momProgramNumber: "", //程序号
        compDrawing: "", //零件图号
      },
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "状态",
          width: "120",
          slot: "momTaskStatus",
          align: "center",
        },
        {
          label: "版本",
          width: "120",
          prop: "momTaskVersion",
          align: "center",
        },
        {
          label: "程序号",
          width: "120",
          prop: "momProgramNumber",
          align: "center",
        },
        {
          label: "零件图号",
          width: "120",
          prop: "compDrawing",
          align: "center",
        },
        {
          label: "零件名称",
          width: "170",
          prop: "compName",
          align: "center",
        },
        {
          label: "零件数量",
          width: "120",
          prop: "momNumber",
          align: "center",
        },
        {
          label: "工序编码",
          width: "120",
          prop: "processCode",
          align: "center",
        },
        {
          label: "工序名称",
          width: "160",
          prop: "processName",
          align: "center",
        },
        {
          label: "工序内容",
          width: "160",
          prop: "processContent",
          align: "center",
        },
        {
          label: "加工车间",
          width: "120",
          prop: "workshopId",
          align: "center",
        },
        {
          label: "设备类型",
          width: "120",
          prop: "momDeviceType",
          align: "center",
        },
        {
          label: "加工设备",
          width: "120",
          prop: "processingEquipment",
          align: "center",
        },
        {
          label: "焊材牌号",
          width: "120",
          prop: "materialGrade",
          align: "center",
        },
        {
          label: "毛胚种类",
          width: "120",
          prop: "roughMaterialTypes",
          align: "center",
        },
        {
          label: "毛坯尺寸",
          width: "120",
          prop: "roughMaterialSize",
          align: "center",
        },
        {
          label: "刀具",
          width: "120",
          prop: "knife",
          align: "center",
        },
        {
          label: "工装",
          width: "120",
          prop: "workwear",
          align: "center",
        },
        {
          label: "备注",
          width: "150",
          prop: "momNotes",
          align: "center",
        },
        {
          label: "附件",
          width: "120",
          prop: "attachmentName",
          align: "center",
        },
        {
          label: "工艺简图",
          width: "120",
          slot: "simplifiedDiagramURLId",
          align: "center",
        },
        {
          label: "编制人员",
          width: "120",
          prop: "createdBy",
          align: "center",
        },
        {
          label: "编制时间",
          width: "160",
          prop: "createdOn",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          fixed: "right",
          width: "90",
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
    this.get_workshopList(); //获取车间下拉数据
  },
  methods: {
    // 图片预览
    img_change(id) {
      this.imgUrl = util.imageUrl(id);
      this.image_Preview = true;
    },
    // 获取车间数据
    get_workshopList() {
      let loadingInstance = this.$Loading.service();
      let datas = {
        datalist: [],
        IsUsePagination: false,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/gcjmsymgcglform_frm/extension/filter",
          this.$axiosdata(datas),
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
    //主列表 1编辑  2删除 3预览
    datalist_change(row, type) {
      if (type == 1) {
        this.$refs.MachiningBasicDataDialog.init("edit", row);
      } else if (type == 2) {
        this.$confirm("删除后不可恢复，确定要删除吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            let ids = this.selectData.map((item) => String(item.id));
            let loadingInstance = this.$Loading.service();
            this.$http
              .post(
                "/api/dgmompt/dgmomgl/v1.0/machiningTask/machiningTaskService/delete",
                ids,
              )
              .then((res) => {
                this.$nextTick(() => {
                  loadingInstance.close();
                });
                if (res.status == 200) {
                  if (res.data.code == 200) {
                    this.$message({ type: "success", message: "删除成功！" });
                    setTimeout(() => {
                      this.loadData(1);
                    }, 300);
                  } else {
                    this.$message({
                      type: "error",
                      message: res.data.message || "删除失败！" + res.data.code,
                    });
                  }
                }
              });
          })
          .catch(() => {});
      } else {
        this.$refs.MachiningBasicDataDialog.previewAttachment(row);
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
            Compare: i == "momProgramNumber" || i == "compDrawing" ? 6 : 0,
          });
        }
      }
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/jjrw/v1.0/jjrwlist_frm/extension/filter",
          this.$axiosdata(datas),
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          //   console.log('查询主列表数据',res)
          if (res.status == 200) {
            res.data.returnValue.result.forEach((item) => {
              item.createdBy = item.momCreateEdit.createdBy;
              item.createdOn = item.momCreateEdit.createdOn;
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

    // 新增
    inspectclick(e) {
      this.$refs.MachiningBasicDataDialog.init("add");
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
