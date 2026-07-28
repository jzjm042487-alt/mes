<template>
    <div>
      <!-- 搜索栏-->
      <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
        <!-- 筛选 -->
          <div class="fx fx-evenlen" style="width: 100%;">
            <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
              <div class="flex header_view" style="padding-top: 0;">
                <div>
                  <span style="color: red">*</span> 工号
                  <el-input style="width: 150px" v-model="queryVo.jobNumber" clearable
                    @keyup.enter.native="loadData(1)" placeholder="工号" size="mini"></el-input>
                </div>
                <div>
                    <span style="color: red">*</span>部件图号
                  <el-input style="width: 150px" v-model="queryVo.partsDrawingNumber" clearable
                    @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
                </div>
              </div>
            </el-form>
            <div class="solution-header fx-e-c" style="width: 9%;">
              <div class="fx  flex" style="align-items: center;">
                <el-button size="small" @click="loadData(1)">筛选</el-button>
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
            <h4>部件生产进度</h4>
          </div>
          <div class="fx fx-group">
          </div>
        </div>
        <!-- 表格主体  -->
        <div class="table-body fx-fill">
          <div>
            <VTable :isBorder="true" :columns="columns" :handleRow="true"
            :Singlerow="true"  ref="multipleTable" :height="tableHeight"  :table-data="tableData"  >
            </VTable>
          </div>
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
      modals, VTable
    },
  
    data() {
      return {
        teamsList: [],  //班组下拉数据
        modal_title: '',//弹窗标题
        showAll: true,   //收起/展开图标
        handleRowClickdata: {}, //主列表行点击数据
        headerdata: {},   //列表头部数据
        // 新增前获取的基础数据
        detaildata: {
          momteamid: '', //班组ID
          momprocedurekeyword: '',  //工序关键字
        },
        // 组列表筛选条件
        queryVo: {
            jobNumber: '',  //工号
            partsDrawingNumber: '',  //部件图号
        },
        tableData: [], //主列表数据
        selectData: [], //主列表选中的数据 
        columns: [
          {
            label: "零件图号",
            prop: "componentDrawingNumber",
            align: "center",
          },
          {
            label: '零件名称',
            prop: 'componentDrawingName',
            align: "center",
          },
          {
            label: '材质',
            prop: 'mrl',
            align: "center",
          },
          {
            label: '规格',
            prop: 'spec',
            align: "center"
          },
          {
            label: '长度',
            prop: 'len',
            align: "center"
          },
          {
            label: '数量',
            prop: 'qty',
            align: "center"
          },{
            label: '批次号',
            prop: 'batchNo',
            align: "center"
          },{
            label: '工艺路线',
            prop: 'routeLine',
            align: "center"
          },{
            label: '工序总量',
            prop: 'dispatchOrderQty',
            align: "center"
          },{
            label: '报工工序量',
            prop: 'dispatchOrderFinishQty',
            align: "center"
          },{
            label: '报工工序',
            prop: 'currentProcess',
            align: "center"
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
    watch: {
  
    },
     mounted() { 
	// 监听浏览器窗口变化，动态计算表格高度，
	window.onresize = () => {
		return (() => {
			this.tableHeight = window.innerHeight - 150+'px'
		})()
	}
    },
    created() {
      this.tableHeight = window.innerHeight - 150+'px'
    },
    methods: {
      // 获取主列表数据方法
      loadData(e) {
        if (e == 1) { this.isPagination.pageNumber = 1 }
        if(this.queryVo.jobNumber==""){
            this.$message({ type: 'error', message:'请输入工号筛选！' });return
        }
        if(this.queryVo.partsDrawingNumber==""){
            this.$message({ type: 'error', message:'请输入部件图号筛选！' });return
        }
        this.queryVo = util.funtrim(this.queryVo);
        this.handleRowClickdata = {}
        let loadingInstance = this.$Loading.service();
        this.$http.get("/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/partsReportStatus/"+this.queryVo.jobNumber+'/'+this.queryVo.partsDrawingNumber+'/0').then((res) => {
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status == 200) {
              this.tableData = res.data
          } else {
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
    /* width: 90%; */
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