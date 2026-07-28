<template>
  <div>
    <!-- 搜索栏-->
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              工号：
              <el-input
                style="width: 140px"
                v-model="queryVo.jobNumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="工号"
                size="mini"
              ></el-input>
            </div>
            <div>
              部件图号：
              <el-input
                style="width: 140px"
                v-model="queryVo.partsDrawingNumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="部件图号"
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
          <h4>中台部件升版</h4>
        </div>
        <div class="fx fx-group">
           
        </div>
      </div>
      <!-- 表格主体 selection-->
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :handleRow="true"
          :reserveselection="false"
          :Singlerow="true"
          isType=""
          :columns="columns"
          ref="multipleTable"
          :height="tableHeight"
          :table-data="tableData"
          @checkbox-change="handleRowClick"
          @handleRowClick="handleRowClick"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange"
        >
        <template slot="version" slot-scope="{ row }">
             <!-- <span v-for="(item,index) in row.versionDetailsList" :key="index"> -->
              <span>{{ row.versionDetailsList[0].version }}</span>
             <!-- </span> -->
          </template>
          <template slot="action" slot-scope="{ row }">
              <el-button
                size="mini"
                type="primary"
                @click.stop="item_change(row)"
              >部件升级</el-button>
          </template>
        </VTable>
      </div>
    </div>

    <Edit ref="Editref" @saveclick="loadData"></Edit>
  </div>
</template>
<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import Edit from "./detail.vue"
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
    name: "HomeView",
    components: { modals, VTable,Edit },
    data() {
        return {
            handleRowClickdata: {}, //主列表行点击数据
            // 组列表筛选条件
            queryVo: {
                jobNumber: '', //工号
                partsDrawingNumber: '', //部件图号
            },
            tableData: [], //主列表数据
            selectData: [], //主列表选中的数据
            columns:[
                    {
                        label: "工号",
                        align: "center",
                        prop: "jobNumber",
                    }, {
                        label: "部件图号",
                        align: "center",
                        prop: "partsDrawingNumber",
                    }, {
                        label: "计划时间",
                        align: "center",
                        prop: "projectPlanDate",
                    }, {
                        label: "数据来源",
                        align: "center",
                        prop: "sourceData",
                    }, {
                        label: "下发版本",
                        align: "center",
                        prop: "originalVersion",
                        // slot: "originalVersion_slot",
                    }, {
                        label: "最新版本",
                        align: "center",
                        slot: "version",
                        // slot: "curVersion_slot",
                    },
                    {
                        label: "操作",
                        width: '120',
                        align: "center",
                        slot: "action",
                        fixed: "right",
                    },
                    ],
            tableHeight:'',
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
          this.tableHeight = window.innerHeight - 170+'px'
        })()
      }
    },
    created() {
        this.tableHeight = window.innerHeight - 170+'px'
        this.loadData(); //获取主页面数据
    },
    methods: {
        // 表头样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }
        },

        // 部件升级
        item_change(row){
            this.$refs.Editref.init(row)
        },
      

        // 获取主列表数据方法
        loadData(e) {
            this.handleRowClickdata = {}; //清空行点击事件的数据
            if (e == 1) { this.isPagination.pageNumber = 1 }
            this.queryVo = util.funtrim(this.queryVo);
            let datas = {
               "pagination": { //分页参数
                "pageSize": this.isPagination.pageSize,
                "pageIndex": this.isPagination.pageNumber,
                "totalCount": 0,
                "pageCount": 0
                },
                "jobNumber": this.queryVo.jobNumber, //工号
                "partsDrawingNumber": this.queryVo.partsDrawingNumber, //部件图号
              
            };
             let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/assemblyPlan/ap/query/upGradedPartsOrder104", datas).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    res.data.upGradedOrderList.forEach(item => {
                        item.id = item.orderId;
                    });
                    this.tableData = res.data.upGradedOrderList||[];
                    this.isPagination.total = res.data.pagination.totalCount;
                } else {
                    this.tableData = [];
                    this.isPagination.total = 0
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
            this.queryVo=util.resetForm(this.queryVo)
            this.declarantTime = []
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
        // 主列表获取选中的ids
        handleSelectionChange(e) {
            this.tableids=e
        },
    },
};
</script>
<style scoped>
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

</style>
