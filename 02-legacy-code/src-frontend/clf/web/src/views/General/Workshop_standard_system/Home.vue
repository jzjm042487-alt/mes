<template>
  <div class="main-table">
    <!-- 主页表格 -->
    <div >
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>车间标准体系</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="mini" @click="inspectclick('', 1)">新增</el-button>
          <el-button size="mini" @click="loadData(1)">查询</el-button>
        </div>
      </div>
      <!-- 表格主体  -->
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :handleRow="true"
          :Singlerow="true"
          isType="checkbox"
          :columns="columns"
          ref="multipleTable"
          height="40vh"
          :table-data="tableData"
          @handleRowClick="handleRowClick"
          @checkbox-change="handleRowClick"
          @selection-change="handleSelectionChange"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
        >
          <template slot="momHasDetails" slot-scope="{ row }">
             <el-tag size="mini" v-if="row.momHasDetails=='0'" type="warning" effect="dark">否</el-tag>
             <el-tag size="mini" v-else type="success" effect="dark">是</el-tag>
          </template>
          <template slot="action" slot-scope="{ row }">
             <el-button
              size="mini"
              :disabled="tableData.length == 0"
              @click.stop="inspectclick(row, 3)"
              >获取明细</el-button
            >
             <el-button
              size="mini"
              :disabled="tableData.length == 0"
              @click.stop="inspectclick(row, 4)"
              >修改</el-button
            >
             <el-button size="mini"
              :disabled="tableData.length == 0"
              @click.stop="inspectclick(row, 2)"
              >删除</el-button
            >
          </template>
        </VTable>
      </div>
    </div>
    <!-- 明细 -->
    <div style="padding-bottom: 20px; width: 98%; margin: auto">
      <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-bill">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>明细</h4>
        </div>
        <div></div>
      </div>
      <!--  @selection-change="(e) => detailSelectionChange(e)"-->
      <div class="" v-loading="loading" element-loading-text="加载中...">
        <el-table
          :data="tableData[tableDataindex]?.details"
          :border="true"
          height="40vh"
          ref="ELTABLE1"
          :header-cell-style="tableHeaderColor"
          header-row-class-name="table-title" stripe>
          <!-- <el-table-column
            width="45"
            align="center"
            fixed="fixed"
            type="selection"
          /> -->
          <el-table-column
            align="center"
            type="index"
            width="50"
            label="序号"
          ></el-table-column>
          <el-table-column
            align="center"
            label="生产人员名称"
            prop="hgxm"
            resizable
          >
          </el-table-column>
           <el-table-column
            align="center"
            label="员工号"
            prop="ygbh"
            resizable
          >
          </el-table-column>
           <el-table-column
            align="center"
            label="钢印号"
            prop="gyh"
            resizable
          >
          </el-table-column>
           <el-table-column
            align="center"
            label="焊工资格标准体系"
            prop="bztx"
            resizable
          >
          </el-table-column>
           <el-table-column
            align="center"
            label="焊接方法"
            prop="hjff"
            resizable
          >
          </el-table-column>
           <el-table-column
            align="center"
            label="证书编号"
            prop="zsbh"
            resizable
          >
          </el-table-column>
          <el-table-column
            align="center"
            show-overflow-tooltip="true"
            label="项目代号"
            prop="xmdh"
            resizable
          >
          </el-table-column>
          <el-table-column
            align="center"
            label="签证日期"
            prop="qzrq"
            resizable
          >
          </el-table-column>
            <el-table-column
            align="center"
            label="证书有效期"
            prop="zsyxq"
            resizable
          >
          </el-table-column>
            <el-table-column
            align="center"
            label="授权有效期"
            prop="sqrq"
            resizable
          >
          </el-table-column>
        </el-table>
      </div>
    </div>
    <!-- 新增/修改弹窗组件 -->
    <WorkshopStandardSystemDialog ref="WorkshopStandardSystemDialog" @saveclick="loadData(1)" />
  </div>
</template>

<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import WorkshopStandardSystemDialog from "./WorkshopStandardSystemDialog.vue";
export default {
  name: "HomeView",
  components: {
    VTable,
    WorkshopStandardSystemDialog,
  },
  data() {
    return {
      tableDataindex: -1,
      handleRowClickdata: {}, //主列表行点击数据
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "标准体系",
          prop: "bztx",
          align: "center",
        },
        {
          label: "分厂名称",
          prop: "fcmc",
          align: "center",
        },
         {
          label: "明细是否有数据",
          slot: "momHasDetails",
          align: "center",
        },
        {
          label: "操作",
          width: "240",
          align: "center",
          slot: "action",
        },
      ],
      isPagination: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20,50, 100],
        total: 0,
      },
      loading: false,
    };
  },
  computed: {},
  watch: {},
  mounted() {},
  created() {
    this.loadData(); //获取主页面数据
  },
  methods: {
    // 表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },

    // 获取主列表数据方法
    loadData(e) {
      if(e==1){this.isPagination.pageNumber=1}
      this.handleRowClickdata = {};
      this.tableDataindex=-1
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/standardSystem/queryData", {
          currentPage: this.isPagination.pageNumber,
          pageSize: this.isPagination.pageSize,
        }).then((res) => {
          this.$nextTick(() => {loadingInstance.close()});
          if (res.status == 200) {
            if (res.data.status == 200) {
                if(res.data.data){
                    res.data.data.forEach(item=>{
                        item.momHasDetails=item.momHasDetails||'0'
                    })
                }
              this.tableData = res.data.data || [];
              this.isPagination.total = res.data.total;
            } else {
              this.isPagination.total = 0;
              this.tableData = [];
              this.$message({
                type: "error",
                message: res.data.info || "查询数据失败！" + res.status,
              });
            }
          }
        });
    },

    //主列表 新增 2删除 3获取明细 4修改
    inspectclick(row, e) {
      if (e == 1) {
        this.$refs.WorkshopStandardSystemDialog.init("add");
      } else if (e == 2) {
         this.$confirm("确定要删除吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
                let loadingInstance = this.$Loading.service();
                 this.$http.post("/api/dgmompt/dgmomgl/v1.0/standardSystem/deleteMainData",{ids:row.id}).then((res) => {
                this.$nextTick(() => {loadingInstance.close();});
                if (res.status == 200) {
                  if (res.data.status == 200) {
                    this.$message({
                      type: "success",
                      message: res.data.info || "删除成功!",
                    });
                     let index=this.tableData.findIndex(item=>item.id==row.id)
                     this.tableData.splice(index, 1);
                     this.tableDataindex=-1
                     if(this.tableData.length==0){
                        this.isPagination.pageNumber=1
                        this.loadData();
                     }
                  } else {
                    this.$message({
                      type: "error",
                      message: res.data.info || "删除失败！" + res.status,
                    });
                  }
                }
              });
          })
          .catch(() => {});
      } else if (e == 3){
         let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/standardSystem/getDetailData",row).then((res) => {
            this.$nextTick(() => {loadingInstance.close();});
            if (res.status == 200) {
              if (res.data.status == 200) {
                this.$message({type: "success",message: res.data.info || "获取成功!"});
                setTimeout(() => {
                  this.loadData();
                }, 300);
              } else {
                this.$message({
                  type: "error",
                  message: res.data.info || "保存失败！" + res.status,
                });
              }
            }
          });
      } else {
        this.$refs.WorkshopStandardSystemDialog.init("edit", row);
      }
    },
 
    // 主列表行点击事件
    handleRowClick(row) {
      this.tableData.map((item) => {
        if (item.id == row.id) {
          this.$set(item, "isChecked", true);
        } else {
          this.$set(item, "isChecked", false);
        }
      });
      this.tableDataindex=this.tableData.findIndex(item=>item.id==row.id)
      this.selectData = [row];
      this.handleRowClickdata = row;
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
  /* width: 99%; */
  margin: auto;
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
</style>
