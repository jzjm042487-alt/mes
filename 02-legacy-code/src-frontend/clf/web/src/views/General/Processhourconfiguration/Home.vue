<template>
  <div>
    <!-- 搜索栏-->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
        <div class="flex" style="justify-content: space-between;">
          <div>
            <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
              <div class="flex header_view">
                <div>
                  部件类型：
                  <el-input style="width: 140px" v-model="queryVo.mombjstyle" clearable
                    @keyup.enter.native="loadData(1)" placeholder="部件类型" size="mini"></el-input>
                </div>
                <div>
                  零件类型：
                  <el-input style="width: 140px" v-model="queryVo.momljstyle" clearable
                    @keyup.enter.native="loadData(1)" placeholder="零件类型" size="mini"></el-input>
                </div>
                <div>
                  工序编码：
                  <el-input style="width: 140px" v-model="queryVo.momprocessno" clearable
                    @keyup.enter.native="loadData(1)" placeholder="工序编码" size="mini"></el-input>
                </div>
                <div>
                  工序名称：
                  <el-input style="width: 140px" v-model="queryVo.momprocessname" clearable
                    @keyup.enter.native="loadData(1)" placeholder="工序名称" size="mini"></el-input>
                </div>
              </div>
            </el-form>
          </div>
          <div class="solution-header fx-e-c">
            <div class="fx fx-group flex" style="align-items: center;">
              <el-button size="small" @click="loadData(1)">筛选</el-button>
              <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
                <span class="icon iconfont">&#xe6b1;</span>
              </button>
            </div>
          </div>
        </div>
      <!-- </transition> -->
    </div>
    <div class="main-table">
    <!-- 主页表格 -->
    <div >
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>工序工时影响配置</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" @click="inspectclick(1)">新增</el-button>
          <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick(2)">删除</el-button>
        </div>
      </div>
      <!-- 表格主体 checkbox selection-->
      <div class="table-body fx-fill">
        <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="selection" :columns="columns"
          ref="multipleTable" height="35vh" :table-data="tableData" @handleRowClick="handleRowClick"
          :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange">
          <template slot="action" slot-scope="scope">
            <el-button type="danger" size="mini" @click.stop="withdraw(scope, 1)">编辑</el-button>
            <!-- <el-button type="danger" size="mini" @click.stop="withdraw(scope, 2)">删除</el-button> -->
          </template>
        </VTable>
      </div>
    </div>
    <!-- 明细 -->
    <div style="padding-bottom: 20px; width: 98%; margin: auto">
      <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline;justify-content: space-between;width: 100%;">
          <div class="fx" style="align-items: baseline">
            <span class="f-title-icon f-text-orna-bill">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>影响参数列表</h4>
          </div>
          <div>
            <el-button type="danger" :disabled="!handleRowClickdata.id" size="mini"
              @click.stop="withdraw('', 3)">新增</el-button>
            <el-button type="danger" :disabled="material_detailids.length == 0" size="mini"
              @click.stop="withdraw('', 4)">删除</el-button>

          </div>
        </div>
      </div>
      <div class="" v-loading="loading" element-loading-text="加载中...">
        <el-table :data="material_detail" :border="true" @row-click="handleRowClick_mater" height="40vh" ref="ELTABLE1"
          :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe
          @selection-change="(e) => handleSelectionChange2(e)">
          <!-- <el-table-column    width="50"  label="选择" align="center" >
              <template slot-scope="{ row }">
                <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
              </template>
            </el-table-column> -->
          <el-table-column align="center" type="selection" width="45"></el-table-column>
          <el-table-column align="center" type="index" width="60" label="序号"></el-table-column>
          <el-table-column align="center" label="参数编码" width="100" prop="momcsbm" resizable></el-table-column>
          <el-table-column align="center" label="参数名称" width="200" prop="momcsmc" resizable></el-table-column>
          <el-table-column align="center" label="参数值获取SQL" prop="momcssql" resizable>
          </el-table-column>
          <el-table-column align="center" label="操作" prop="" width="80" resizable>
            <template slot-scope="{row}">
              <el-button size="small" @click.stop="Reporting_change(row, 1)">编辑</el-button>
              <!-- <el-button size="small" style="background-color: #f56c6c;border-color: #f56c6c;"
                @click="Reporting_change(row, 2)">删除</el-button> -->
            </template>
          </el-table-column>
        </el-table>

      </div>
    </div>
  </div>
    <!-- 主表新增/编辑 -->
    <GxGsPzDialog ref="GxGsPzDialog" @saveclick="loadData" />
    <!-- 明细表新增/编辑 -->
    <GxGsPzMxDialog ref="GxGsPzMxDialog" @saveclick="get_queryQcGroupItemdetail" />
  </div>
</template>
<script>
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
import GxGsPzDialog from "./GxGsPzDialog.vue";
import GxGsPzMxDialog from "./GxGsPzMxDialog.vue";
export default {
  name: "HomeView",
  components: { VTable, GxGsPzDialog, GxGsPzMxDialog },
  data() {
    return {
      handleRowClickdata: {}, //主列表行点击数据
      monthArr: [],
      // 组列表筛选条件
      queryVo: {
        mombjstyle: "", //部件类型
        momljstyle: "", //零件类型
        momprocessno: '',  //工序编码
        momprocessname: '',  //工序名称
      },
      // 明细表
      material_detailids: [],  //明细表选中的数据
      material_detail: [], //报工数据列表
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "部件类型",
          prop: "mombjstyle",
          align: "center",
        },
        {
          label: "零件类型",
          prop: "momljstyle",
          align: "center",
        },
        {
          label: "工序编码",
          prop: "momprocessno",
          align: "center",
        },
        {
          label: "工序名称",
          prop: "momprocessname",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: "80px",
          fixed: "right",
          align: "center",
        },
      ],
      tableHeight:0,
      loading: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },

    };
  },
  computed: {},
  watch: {},
  mounted() { 
     window.onresize = () => {
        return (() => {
          this.tableHeight = window.innerHeight - 400+'px'
        })()
      }
  },
  created() {
     this.tableHeight = window.innerHeight - 400+'px'
    this.loadData(); //获取主页面数据
  },
  methods: {
    // 明细列表行操作事件
    Reporting_change(row, type) {
      if (type == 1) {
        this.$refs.GxGsPzMxDialog.init('edit', row, this.handleRowClickdata.id);
      }
    },
    // 新增 删除
    inspectclick(e) {
      if (e == 1) {
        this.handleRowClickdata = {};
        this.$refs.GxGsPzDialog.init('add');
      } else {
        this.$confirm('确定要删除吗?', '温馨提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.deleteGxGsPzInfo();
        }).catch(() => { });
      }
    },
    // 主列表 1编辑 2删除 3明细新增 4明细表批量删除
    withdraw(scope, type) {
      let row = scope.row;
      if (type == 1) {
        this.handleRowClickdata = row;
        this.$refs.GxGsPzDialog.init('edit', row);
      } else if (type == 2) {
        this.$confirm('确定要删除吗?', '温馨提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.deleteGxGsPzInfo(row);
        }).catch(() => { });
      } else if (type == 3) {
        if (this.selectData.length > 1) {
          this.$message({ type: 'error', message: '请选择主表的一条数据' }); return;
        }
        this.$refs.GxGsPzMxDialog.init('add', null, this.handleRowClickdata.id);
      } else {
        this.$confirm('确定要删除选中的数据吗?', '温馨提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.deleteGxGsPzMxInfo();
        }).catch(() => { });
      }
    },
    // 删除主表数据
    deleteGxGsPzInfo(row) {
      let ids = []
      this.selectData.forEach(item => {
        ids.push(item.id)
      })
       let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/GxGsPz/deleteGxGsPzInfo", {
        id: ids.join(',')
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.$message({ type: 'success', message: '删除成功！' });
            setTimeout(() => {
              this.loadData(1)
            }, 300);
          } else {
            this.$message({ type: 'error', message: res.data.msg || '删除失败' });
          }
        }
      });
    },
    // 批量删除明细数据
    deleteGxGsPzMxInfo() {
      let ids = []
      this.material_detailids.forEach(item => {
        ids.push(item.id)
      })
       let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/GxGsPz/deleteGxGsPzMxInfo", {
        id: ids.join(',')
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.$message({ type: 'success', message: '删除成功！' });
            this.get_queryQcGroupItemdetail()
          } else {
            this.$message({ type: 'error', message: res.data.msg || '删除失败' });
          }
        }
      });
    },
    // 获取所有月份  当前年 月
    get_month() {
      var dataArr = [];
      var data = new Date();
      // 获取当前的年
      let currentYear = data.getFullYear();
      // 获取当前的月份
      let currentMonth = data.getMonth() + 1;
      this.queryVo.planyear = data.getTime()
      this.queryVo.planmonth = [currentMonth]
      data.setMonth(data.getMonth() + 1, 1); //获取到当前月份,设置月份
      for (var i = 0; i < 12; i++) {
        data.setMonth(data.getMonth() - 1); //每次循环一次 月份值减1
        var m = data.getMonth() + 1;
        m = m;
        dataArr.push(m);
      }
      // 根据月份排序
      dataArr.sort((a, b) => {
        return a - b;
      });
      // 在月份后面拼接 月
      let monthArr = []
      dataArr.forEach(item => {
        monthArr.push({
          id: item,
          month: item + '月'
        })
      })
      this.monthArr = monthArr
    },

    // 表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 获取明细数据
    get_queryQcGroupItemdetail() {
      this.loading = true;
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/GxGsPz/queryGxGsPzMxList", this.handleRowClickdata).then((res) => {
        this.loading = false;
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.material_detail = res.data.data
          } else {
            this.material_detail = []
            this.$message({ type: 'error', message: res.data.info || '查询失败！' });
          }
        }
      });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) { this.isPagination.pageNumber = 1 }
       let loadingInstance = this.$Loading.service();
      this.queryVo = util.funtrim(this.queryVo);
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/GxGsPz/queryGxGsPzList/" + this.isPagination.pageNumber + '/' + this.isPagination.pageSize, this.queryVo).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        this.handleRowClickdata = {}; //清空行点击事件的数据
        this.material_detail = [] //清空明细数据
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.tableData = res.data.data;
            this.isPagination.total = res.data.totality;
          } else {
            this.tableData = [];
            this.isPagination.total = 0
            this.$message({ type: 'error', message: res.data.info || '查询失败！' });
          }
        }
      });
    },

    // 主列表行点击事件
    handleRowClick(row) {
      // this.handleRowClickdata = row;
      // this.get_queryQcGroupItemdetail();
    },
    // 报工记录列表行点击事件
    handleRowClick_mater(row) {
      this.$refs.ELTABLE1.toggleRowSelection(row);
    },
    // 重置主列表筛选条件
    resetForm() {
      this.queryVo=util.resetForm(this.queryVo)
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
    // 获取主列表选中的ids
    handleSelectionChange(e) {
      if (e.length > 0) {
        this.handleRowClickdata = e[e.length - 1]
        this.get_queryQcGroupItemdetail()
      }
      this.selectData = e;
    },
    handleSelectionChange2(e) {
      this.material_detailids = e;
    }
  },
};
</script>
<style scoped>
.el-table-filter__list-item.is-active {
  background-color: var(--color);
  color: #fff;
}

.el-table th.el-table__cell>.cell.highlight {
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

.header_view>div {
  margin-right: 15px;
  margin-bottom: 15px;
}

.bujian_header>div>span:nth-child(1) {
  font-weight: 500;
  font-size: 16px;
}

.bujian_header>div {
  width: 20%;
  /* padding-right: 50px;   */
  padding-bottom: 15px;
}

.bujian_headers {
  padding: 15px 0;
  border-bottom: 1px solid #cfcdcd;
  border-top: 1px solid #cfcdcd;
  width: 100%;
  display: flex;
  /* align-items: center; */
  justify-content: flex-start;
  margin-bottom: 15px;
}

.bujian_header {
  padding: 15px 0;
  border-bottom: 1px solid #cfcdcd;
  border-top: 1px solid #cfcdcd;
  width: 100%;
  display: flex;
  /* align-items: center; */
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

.modal_view>div {
  width: 33%;
  padding-bottom: 14px;
  display: flex;
}
</style>