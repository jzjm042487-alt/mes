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
                工号
                <el-input
                  style="width: 160px"
                  v-model="queryVo.jobnumber"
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
                  v-model="queryVo.partdrawingnumber"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="部件图号"
                  size="mini"
                ></el-input>
              </div>
              <div>计划年度：
              <el-date-picker size="mini" style="width:120px" v-model="queryVo.searchyear" @change="loadData(1)"
                type="year" placeholder="选择年">
              </el-date-picker>

            </div>
            <!-- multiple -->
            <div>计划月度：
              <el-select style="width:200px"  v-model="queryVo.searchmonth"
                @change="loadData(1)" filterable clearable size="mini" placeholder="项目计划月度">
                <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                  :value="item.id"></el-option>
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
            <h4>103探伤委托推送</h4>
          </div>
          <div class="fx fx-group">
            <el-button size="small" :disabled="selectData.length!=1" @click="inspectclick">推送</el-button>
          </div>
        </div>
        <!--   -->
        <div class="table-body fx-fill">
          <VTable
          :Singlerow="true"
            :handleRow="true"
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
          </VTable>
        </div>
      </div>
      <!-- 推送弹窗组件 -->
      <DelegationPushDialog ref="DelegationPushDialog" />
    </div>
  </template>

  <script>
  import util from "@/utils/utils.js";
  import VTable from "@/components/Table_Component/Table_Component.vue";
  import DelegationPushDialog from "./DelegationPushDialog.vue";
  export default {
    name: "HomeView",
    components: {
      VTable,
      DelegationPushDialog,
    },
    data() {
      return {
        expands: [],
        handleRowClickdata: {}, //主列表行点击数据
        // 组列表筛选条件
        queryVo: {
          jobnumber: "", //工号 W117574
          partdrawingnumber: "", //部件图号 286M112MX
          searchyear: '',   //年度  
         searchmonth: '',  //月度 多选
        },
        tableData: [], //主列表数据
        selectData: [], //主列表选中的数据
        columns: [
          {
            label: "项目名称",
            prop: "momprojectname",
            align: "center",
          },
          {
            label: "工号",
            prop: "jobnumber",
            align: "center",
          },
          {
            label: "部件图号",
            prop: "partdrawingnumber",
            align: "center",
          },
          {
            label: "部件名称",
            prop: "mompartsdrawingname",
            align: "center",
          },
          {
            label: "项目计划",
            prop: "momprojectplan",
            align: "center",
          },
        ],
        tableHeight: "",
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
        this.get_month()
        this.loadData();
      this.tableHeight = window.innerHeight - 170 + "px";
    },
    methods: {
        // 获取所有月份  当前年 月
        get_month() {
        var dataArr = [];
        var data = new Date();
        // 获取当前的年
        let currentYear = data.getFullYear();
        // this.previewdata.planYear = data.getTime()
        // 获取当前的月份
        let currentMonth = data.getMonth() + 1;
        this.queryVo.searchyear = data.getTime();
        this.queryVo.searchmonth = util.formatMonth(currentMonth);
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
        let monthArr = [];
        dataArr.forEach((item) => {
            monthArr.push({
             id: util.formatMonth(item),
            month: item + "月",
            });
        });
        this.monthArr = monthArr;
        },
      //   表头样式
      tableHeaderColor({ row, column, rowIndex, columnIndex }) {
        if (rowIndex === 0) {
          return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
        }
      },
      // 获取主列表数据方法
      loadData(e) {
        if (e == 1) {this.isPagination.pageNumber = 1; }
        this.handleRowClickdata = {};
        this.queryVo = util.funtrim(this.queryVo);
        let datas = {
          ...this.queryVo,
        };
         var data = new Date(datas.searchyear);
          datas.searchyear=datas.searchyear?data.getFullYear() + '' : '';
        let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/WeldingTaskWT/queryPartOrderInfo/"+this.isPagination.pageSize+'/'+this.isPagination.pageNumber,datas).then((res) => {
            this.$nextTick(() => {loadingInstance.close(); });
            if (res.status == 200) {
              if(res.data.code == 200){
                res.data.data.forEach(item=>{
                  item.id = item.partorderid;
                })
                 this.tableData = res.data.data||[];
                 this.isPagination.total = res.data.totality||0;
              }else{
                this.$message({
                  type: "error",
                  message: res.data.msg || "查询失败" + res.data.code,
                });
                 this.isPagination.total = 0;
                 this.tableData = [];
              }
            }
          });
      },

      // 推送按钮
      inspectclick(e) {
        if(this.selectData.length != 1){
          this.$message.error("请选择一条数据");
          return;
        }
        this.$refs.DelegationPushDialog.init(this.selectData[0].id);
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
        this.handleRowClickdata =e.length>0?e[0]||{}:{};
      },
    },
  };
  </script>
  <style scoped>

  ::v-deep .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding:5px 15px;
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
