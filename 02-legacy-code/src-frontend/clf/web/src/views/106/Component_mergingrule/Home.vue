<template>
  <div class="main-table">
    <!-- 主页表格 -->
    <div >
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>106部件合并规则</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" @click="inspectclick('', 1)"
            >新增合并规则</el-button
          >
          <el-button
            size="small"
            :disabled="tableData.length == 0"
            @click="inspectclick('', 2)"
            >保存</el-button
          >
        </div>
      </div>
      <!-- 表格主体  -->
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :handleRow="false"
          :Singlerow="false"
          isType="checkbox"
          :columns="columns"
          ref="multipleTable"
          height="40vh"
          :table-data="tableData"
          @checkbox-change="handleRowClick"
          @selection-change="handleSelectionChange"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
        >
          <template slot="momRuleName" slot-scope="{ row }">
            <el-input
              style="width: 98%"
              @input="momRuleName_input(row)"
              v-model="row.momRuleName"
              clearable
              placeholder="名称"
              size="mini"
            ></el-input>
          </template>
          <template slot="momNotes" slot-scope="{ row }">
            <el-input
              style="width: 98%"
              @input="momRuleName_input(row)"
              v-model="row.momNotes"
              clearable
              placeholder="备注"
              size="mini"
            ></el-input>
          </template>
          <template slot="action" slot-scope="{ row }">
            <el-button
              size="small"
              :disabled="tableData.length == 0"
              @click="inspectclick(row, 3)"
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
        <div>
          <el-button
            size="small"
            :disabled="selectData.length == 0"
            @click="detail_change(1)"
            >新增</el-button
          >
          <el-button
            size="small"
            :disabled="detailtableData_ids.length == 0"
            @click="detail_change(2)"
            >删除</el-button
          >
        </div>
      </div>
      <!-- 表格主体 -->
      <div class="" v-loading="loading" element-loading-text="加载中...">
        <el-table
          :data="tableData[tableDataindex]?.details"
          @selection-change="(e) => detailSelectionChange(e)"
          :border="true"
          height="39vh"
          ref="ELTABLE1"
          :header-cell-style="tableHeaderColor"
          header-row-class-name="table-title"
          stripe
        >
          <el-table-column
            width="45"
            align="center"
            fixed="fixed"
            type="selection"
          />
          <el-table-column
            align="center"
            type="index"
            width="50"
            label="序号"
          ></el-table-column>
          <el-table-column
            align="center"
            label="部件图号"
            prop="momPartDrawNo"
            resizable
          >
            <template slot-scope="{ row }">
              <el-input
                style="width: 98%"
                @input="momPartDrawNo_input(row)"
                v-model="row.momPartDrawNo"
                clearable
                placeholder="部件图号"
                size="mini"
              ></el-input>
            </template>
          </el-table-column>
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
  components: {
    modals,
    VTable,
  },
  data() {
    return {
      tableDataindex: -1,
      handleRowClickdata: {}, //主列表行点击数据
      tableData: [], //主列表数据
      material_detail: [], //子表明细数据
      detailtableData_ids: [], //明细列表选中的数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "规则名称",
          slot: "momRuleName",
          align: "center",
        },
        {
          label: "备注",
          slot: "momNotes",
          align: "center",
        },
        {
          label: "创建人",
          prop: "momCreateEdit_createdBy",
          align: "center",
        },
        {
          label: "创建时间",
          prop: "momCreateEdit_createdOn",
          align: "center",
        },
        {
          label: "修改人",
          prop: "momCreateEdit_lastChangedBy",
          align: "center",
        },
        {
          label: "修改时间",
          prop: "momCreateEdit_lastChangedOn",
          align: "center",
        },
        {
          label: "操作",
          width: "100",
          align: "center",
          slot: "action",
        },
      ],
      isPagination: {
        pageNumber: 1,
        pageSize: 50,
        pageSizeOptions: [50, 100],
        total: 0,
      },
      disabled: false, //按钮禁用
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
    // 明细表输入内容 修改主表的isupdate=true
    momPartDrawNo_input(e) {
      this.tableData[this.tableDataindex].isupdate = true;
    },
    // 输入事件 改变isupdate=true
    momRuleName_input(e) {
     
      // let index=this.tableData.findIndex(item=>item.ids==e.ids)
      e.isupdate = true;
    },
    // 表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },

    // 获取主列表数据方法
    loadData() {
      this.handleRowClickdata = {};
      this.tableDataindex=-1
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/partMergingRule106/queryData", {
          currentPage: this.isPagination.pageNumber,
          pageSize: this.isPagination.pageSize,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data) {
                res.data.data.forEach((item) => {
                  item.isChecked = false;
                  item.ids = item.id ? item.id : util.generateuuid();
                  item.momCreateEdit_createdOn = item.momCreateEdit_createdOn
                    ? util.js_date_time(item.momCreateEdit_createdOn)
                    : "";
                  item.momCreateEdit_lastChangedOn =
                    item.momCreateEdit_lastChangedOn
                      ? util.js_date_time(item.momCreateEdit_lastChangedOn)
                      : "";
                      item.details.forEach((items)=>{
                        items.ids=items.id?items.id:util.generateuuid()
                      })
                });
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

    //主列表 新增 2保存 3删除
    inspectclick(row, e) {
      if (e == 1) {
        let data = [
          {
            details: [], //明细数据
            id: "", //主键
            isupdate: true, //是否修改
            ids: util.generateuuid(), //生成uuid 删除用
            momRuleName: "", //规则名称
            momNotes: "", //备注
          },
        ];
        this.tableData = this.tableData.concat(data);
      } else if (e == 2) {
        let arrlist = this.tableData.filter((item) => item.isupdate == true);
        if (arrlist.length == 0) {
          this.$message({
            type: "error",
            message: "没有新增或修改过数据，无需保存！",
          });
          return;
        }
        for (let index = 0; index < arrlist.length; index++) {
          const item = arrlist[index];
          if (!item.momRuleName) {
            this.$message({
              type: "error",
              message: "请维护第" + (index + 1) + "行的规则名称",
            });
            return;
          }
          item.momRuleName = util.trim(item.momRuleName);
        }
        let loadingInstance = this.$Loading.service();
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/partMergingRule106/saveData",
            arrlist
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status == 200) {
              if (res.data.status == 200) {
                this.$message({
                  type: "success",
                  message: res.data.info || "保存成功!",
                });
                this.isPagination.pageNumber = 1;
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
        this.$confirm("确定要删除吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
            // 有ID 删除就调用接口
            if(row.id){
               let loadingInstance = this.$Loading.service();
                 this.$http.post("/api/dgmompt/dgmomgl/v1.0/partMergingRule106/deleteMainData",{ids:row.id}).then((res) => {
                this.$nextTick(() => {
                  loadingInstance.close();
                });
                if (res.status == 200) {
                  if (res.data.status == 200) {
                    this.$message({
                      type: "success",
                      message: res.data.info || "删除成功!",
                    });
                    const ids = this.tableData.filter(
                      (item) => row.ids == item.ids
                    );
                    ids.forEach((item) => {
                      this.tableData.forEach((items, index) => {
                        if (item.ids == items.ids) {
                          this.tableData.splice(index, 1);
                        }
                      });
                    });
                    setTimeout(() => {
                      this.isPagination.pageNumber=1
                      this.loadData()
                    }, 300);
                  } else {
                    this.$message({
                      type: "error",
                      message: res.data.info || "删除失败！" + res.status,
                    });
                  }
                }
              });
            }else{
               let index=this.tableData.findIndex(item=>item.ids==row.ids)
               this.tableData.splice(index, 1);
            }
           
          })
          .catch(() => {});
      }
    },
    //   1新增 2删除
    detail_change(e) {
      if (e == 1) {
        for (
          let index = 0;
          index < this.tableData[this.tableDataindex].details.length;
          index++
        ) {
          const item = this.tableData[this.tableDataindex].details[index];
          if (item.momPartDrawNo == "") {
            this.$message({
              type: "error",
              message: "请维护明细表第" + Number(index + 1) + "行的部件图号",
            });
            return;
          }
        }
        let data = {
          id: "",
          ids: util.generateuuid(),
          momPartDrawNo: "",
          parentID: "",
        };
         this.tableData[this.tableDataindex].isupdated = true;
        this.tableData[this.tableDataindex].details =
          this.tableData[this.tableDataindex].details.concat(data);
      } else {
        this.$confirm("确定要删除已选中的明细数据吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
             let ids=this.detailtableData_ids.map(item=>String(item.ids))
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/partMergingRule106/deleteDetailData",{ids:ids.join(',')}).then((res) => {
                this.$nextTick(() => {loadingInstance.close();});
                if (res.status == 200) {
                  if (res.data.status == 200) {
                    this.$message({
                      type: "success",
                      message: res.data.info || "删除成功!",
                    });
                   this.detailtableData_ids.forEach((item) => {
                      this.tableData.forEach((item1)=>{
                          item1.details.forEach((items, index) => {
                              if (item.ids == items.ids) {
                                this.tableData[this.tableDataindex].details.splice(index, 1);
                              }
                          });
                      })
                    });
                  } else {
                    this.$message({
                      type: "error",
                      message: res.data.info || "删除失败！" + res.status,
                    });
                  }
                }
              });
          }).catch(() => {});
      }
    },
    // 主列表行点击事件
    handleRowClick(row) {
      this.tableData.map((item) => {
        if (item.ids == row.ids) {
          this.$set(item, "isChecked", true);
        } else {
          this.$set(item, "isChecked", false);
        }
      });
      this.tableDataindex = this.tableData.indexOf(row);
      this.selectData = [row];
      this.handleRowClickdata = row;
    },
    //主列表 一页显示条数
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.isPagination.pageNumber = 1;
      this.loadData();
    },
    // 主列表 页码
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.loadData();
    },
    // 明细列表
    detailSelectionChange(e) {
      this.detailtableData_ids = e;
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
