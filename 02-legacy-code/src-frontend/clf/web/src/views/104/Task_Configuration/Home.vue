<template>
  <div>
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
        <div class="fx fx-evenlen" style="width: 100%;">
          <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
            <div class="flex header_view" style="padding-top: 0;">
              <div>
                班组
                <el-select size="mini" style="width: 150px" @change="loadData(1)" clearable filterable v-model="queryVo.teamid">
                  <el-option v-for="(item, index) in teamsList" :key="index" :label="item.momteamname" :value="item.id">
                  </el-option>
                </el-select>
              </div>
              <div>
                车间
                <el-select size="mini" style="width: 150px" @change="loadData(1)" clearable filterable v-model="queryVo.workshopid">
                  <el-option v-for="(item, index) in queryFactoryList" :key="index" :label="item.momfactoryshortname" :value="item.id">
                  </el-option>
                </el-select>
              </div>
              <div>
                工序关键字
                <el-input style="width: 150px" v-model="queryVo.momprocedurekeyword" clearable
                  @keyup.enter.native="loadData(1)" placeholder="工序关键字" size="mini"></el-input>
              </div>
            </div>
          </el-form>
          <div class="solution-header fx-e-c">
            <div class="fx fx-group flex" style="align-items: center;">
              <el-button size="small" @click="loadData(1)">筛选</el-button>
              <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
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
          <h4>104任务配置</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" @click="inspectclick(1)">新增</el-button>
          <el-button size="small" @click="inspectclick(2)" :disabled="selectData.length != 1">修改</el-button>
          <el-button size="small" @click="inspectclick(3)" :disabled="selectData.length == 0">删除</el-button>
        </div>
      </div>
      <!-- 表格主体  -->
      <div class="table-body fx-fill">
        <div>
          <VTable :isBorder="true" :columns="columns" ref="multipleTable" :height="tableHeight" :handleRow="true"
            :Singlerow="true" isType="selection" :table-data="tableData" :isPagination="isPagination"
            @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber" @checkbox-change="handleRowClick"
            @handleRowClick="handleRowClick" @selection-change="handleSelectionChange">
          </VTable>
        </div>
      </div>
    </div>
    <!-- 新增-修改弹窗组件 -->
    <TaskConfigurationDialog
      ref="TaskConfigurationDialog"
      :teamsList="teamsList"
      :workshopList="queryFactoryList"
      @saveclick="loadData(1)"
    />
  </div>
</template>

<script>
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
import TaskConfigurationDialog from "./TaskConfigurationDialog.vue";
export default {
  name: "HomeView",
  components: {
    VTable,
    TaskConfigurationDialog,
  },

  data() {
    return {
      teamsList: [],  //班组下拉数据
      showAll: true,   //收起/展开图标
      handleRowClickdata: {}, //主列表行点击数据
      headerdata: {},   //列表头部数据
      queryFactoryList:[], //车间下拉数据
      // 组列表筛选条件
      queryVo: {
        workshopid:'',
        teamid: '',  //班组ID
        momprocedurekeyword: '',  //工序关键字
      },
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据 
      columns: [
        {
          label: "班组名称",
          prop: "momteamname",
          align: "center",
        },
        {
          label: "车间",
          prop: "momfactoryshortname",
          align: "center",
        },
        
        {
          label: '工序关键字',
          width: '360',
          prop: 'momprocedurekeyword',
          align: "center",
        },
        {
          label: '创建人',
          prop: 'momcreateedit_createdby',
          align: "center",
        },
        {
          label: '创建时间',
          prop: 'createdon',
          align: "center"
        },
        {
          label: '更新人',
          prop: 'momcreateedit_lastchangedby',
          align: "center"
        },
        {
          label: '更新时间',
          prop: 'lastchangedon',
          align: "center"
        },
      ],
      tableHeight:'',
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
  watch: {

  },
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
    this.get_queryTeamList() //获取班组数据
    this.get_queryFactoryList()
    this.loadData()
  },
  methods: {
     // 获取车间下拉数据
     get_queryFactoryList() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryFactoryList", {}).then((res) => {
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.queryFactoryList = res.data.data
          } else {
            this.queryFactoryList = [];
            this.$message({ type: "error", message: res.data.info });
          }
        } else {
          this.queryFactoryList = [];
        }
      });
    },
    // 获取班组下拉数据
    get_queryTeamList() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryTeamList", {}).then((res) => {
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.teamsList = res.data.data
          } else {
            this.teamsList = [];
            this.$message({ type: "error", message: res.data.info });
          }
        } else {
          this.teamsList = [];
        }
      });
    },

    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) { this.isPagination.pageNumber = 1 }
      this.queryVo = util.funtrim(this.queryVo);
      let datas = {
        workshopid:this.queryVo.workshopid||'',
        momteamid: this.queryVo.teamid,  //班组ID
        momprocedurekeyword: this.queryVo.momprocedurekeyword,  //工序关键字
        currentPage: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize
      }
      this.handleRowClickdata = {}
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryTaskConfigurationList", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.tableData = res.data.data
            this.isPagination.total = res.data.count
          } else {
            this.tableData = [];
            this.isPagination.total = 0
            this.$message({ type: 'error', message: res.data.info || '获取数据失败！'+res.data.status });
          }
        } else {
          this.tableData = [];
        }
      });
    },
    //   批量删除数据方法
    Deletedata() {
      let ids = []
      this.selectData.forEach(item => {
        ids.push(item.id)
      })
      let loadingInstance = this.$Loading.service();
      this.$http.post('/api/dgmompt/dgmomgl/v1.0/Material/deleteTaskConfiguration', { ids: ids.join(",") }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.$message({ type: 'success', message: '删除成功!' });
            setTimeout(() => {
              this.loadData(1)
            }, 300);
          } else {
            this.$message({ type: 'error', message: res.data.info || '删除失败！' });
          }
        }
      });
    },
    // 新增/修改/删除
    inspectclick(e) {
      if (e == 1) {
        this.$refs.TaskConfigurationDialog.init("add");
      } else if (e == 2) {
        this.$refs.TaskConfigurationDialog.init("edit", this.selectData[0]);
      } else {
        this.$confirm('确定要将选中的数据删除吗?', '温馨提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.Deletedata()
        }).catch(() => {
        });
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
    },
    // 重置主列表筛选条件
    resetForm() {
      this.queryVo.teamid = "",
        this.queryVo.momprocedurekeyword = "",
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
.formview>div:nth-child(1) {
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

.el-tree--highlight-current .el-tree-node.is-current>.el-tree-node__content {
  color: #000;
  background-color: var(--Qcolor);
}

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
  /* width: 99%; */
  margin: auto;
  padding-top: 10px;
  padding-bottom: 0;
}

.header_view>div>span {
  font-weight: 600;
}

.header_view>div {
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