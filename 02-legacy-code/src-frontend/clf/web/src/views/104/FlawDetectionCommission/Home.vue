<template>
  <div>
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
        <div class="fx fx-evenlen" style="width: 100%;">
          <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
            <div class="flex header_view" style="padding-top: 0;">
              <div>
                工号
                <el-input style="width: 150px" v-model="queryVo.momJobNumber" clearable
                  @keyup.enter.native="loadData(1)" placeholder="工号" size="mini"></el-input>
              </div>
              <div>
                部件图号
                <el-input style="width: 150px" v-model="queryVo.momPartsDrawingNumber" clearable
                  @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
              </div>
               <div>
                委托状态
                <el-select style="width: 150px" size="mini" @change="loadData(1)" clearable  placeholder="委托状态" v-model="queryVo.finishWeldTs">
                  <el-option label="未委托" value="0"> </el-option>
                  <el-option label="委托完成" value="1"> </el-option>
                </el-select>
              </div>
            </div>
          </el-form>
          <div class="solution-header fx-e-c">
            <div class="fx fx-group flex" style="align-items: center;">
              <el-button size="mini" @click="loadData(1)">筛选</el-button>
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
          <h4>104探伤委托</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="mini" :disabled="selectData.length!=1" @click="inspectclick(1)">委托维护</el-button>
        </div>
      </div>
      <!-- 表格主体  -->
      <div class="table-body fx-fill">
        <div>
          <VTable :isBorder="true" :columns="columns" ref="multipleTable" :height="tableHeight" :handleRow="true"
            :Singlerow="true" isType="selection" :table-data="tableData" :isPagination="isPagination"
            @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber" @checkbox-change="handleRowClick"
            @handleRowClick="handleRowClick" @selection-change="handleSelectionChange">
            <template slot="finishWeldTs" slot-scope="{ row }">
              <el-tag size="small" v-if="row.finishWeldTs == '0' || row.finishWeldTs == null" type="danger" effect="dark">未委托</el-tag>
              <el-tag size="small" v-if="row.finishWeldTs == '1'" type="success" effect="dark">委托完成</el-tag>
            </template>
             <template slot="action" slot-scope="{ row }">
               <el-button size="mini" @click="itemchange(row,1)">检验标准</el-button>
              <el-button size="mini" :disabled="row.finishWeldTs == '1'" @click="itemchange(row,2)">部件委托完成</el-button>
            </template>
          </VTable>
        </div>
      </div>
    </div>
    <!-- 树组件 -->
     <detail ref="detailref" @Maintenancecompleted="loadData(1)"></detail>
     <!-- 检验标准维护修改弹窗组件 -->
     <Testingmethod ref="Testingmethodref" @Testingmethodsave="loadData(1)"></Testingmethod>
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import detail from "./detail.vue";
import Testingmethod from "./Testingmethod.vue";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "HomeView",
  components: {
    modals, VTable,detail,Testingmethod
  },
  data() {
    return {
      handleRowClickdata: {}, //主列表行点击数据
      // 组列表筛选条件1925022N 三峡南疆1#高加 148FN412.03MX
      queryVo: {
        momOrderStatus:'PGDXF',
        // id:'48b269df-3b6e-4328-a188-f189f0ed87f3',
        finishWeldTs:'0', //0：否 1：是
        momJobNumber: '',  //工号1924116S
        momPartsDrawingNumber: '',  //部件图号
      },
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据 
      columns: [
        {
          label: "工号",
          prop: "momJobNumber",
          align: "center",
        },
        {
          label: "项目名称",
          prop: "momProjectName",
          align: "center",
        },
        
        {
          label: '部件图号',
          prop: 'momPartsDrawingNumber',
          align: "center",
        },
        {
          label: '部件名称',
          prop: 'momPartsDrawingName',
          align: "center",
        },
        {
          label: '项目计划',
          prop: 'momProjectPlan',
          align: "center"
        },
        {
          label: '委托状态',
          slot: 'finishWeldTs',
          align: "center"
        },
        {
          label: '操作',
          slot: 'action',
          width: 220,
          align: "center"
        },
      ],
      tableHeight:'',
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
    this.loadData()
  },
  methods: {
    // 部件维护完成
    itemchange(row,type) {
      if(type==1){
        this.$refs.Testingmethodref.init(row)
        return
      }
      this.$confirm("该操作会生成整个部件的探伤任务,是否确认提交?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
          let loadingInstance = this.$Loading.service();
          // let datas = {
          //   "dataChange": [
          //     { "ChangeType": "Modify", "ChangeInfo": { "DataId": this.handleRowClickdata.id, "finishWeldTs": "1" } }
          //   ]
          // }
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/synchronizedWeldModel/104/" + row.id, {}).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status != 500 && res.status != 404) {
              this.$message({
                type: "success",
                message: "维护完成！",
              });
              setTimeout(() => {
                this.loadData();
              }, 300);
            }
          });
        }).catch(() => { });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      let data = {
        datalist: [],
        IsUsePagination: true,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
        SortConditions: [
                    //       {
                    //     "sortField": "momJobNumber",
                    //     "sortType": "Asc"
                    // }
                ]
      };
      this.queryVo = util.funtrim(this.queryVo);
      for (var i in this.queryVo) {
        if (this.queryVo[i]) {
            data.datalist.push({
              name: i,
              value: this.queryVo[i],
              Compare: i == "momJobNumber" || i == "momPartsDrawingNumber"  ? 6 : 0,
            });
          }
      }
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomglclfscgl_frm/extension/filter",this.$axiosdata(data)).then((res) => {
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status == 200) {
            this.tableData = res.data.returnValue.result || [];
            this.isPagination.total =res.data.returnValue.pagination.totalCount;
          } else {
            this.isPagination.total =0
            this.tableData = [];
          }
        });
    },
    // 委托维护
    inspectclick(e) {
        this.$refs.detailref.init(this.selectData[0]);
    },
    // 主列表行点击事件
    handleRowClick(row) {
      // if (!row.isChecked) {
      //   this.tableData.map((item) => {
      //     if (item.id != row.id) {
      //       this.$set(item, "isChecked", false);
      //     } else {
      //       this.$set(item, "isChecked", true);
      //     }
      //   });
      // }
      this.handleRowClickdata = row;
    },
    // 重置主列表筛选条件
    resetForm() {
        this.queryVo=util.resetForm(this.queryVo);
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
</style>