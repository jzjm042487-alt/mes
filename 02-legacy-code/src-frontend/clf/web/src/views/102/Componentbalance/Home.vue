<template>
  <div>
    <!-- 搜索栏-->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp" @submit.native.prevent>
          <div class="flex header_view">
            <div>
              工号：
              <el-input style="width: 140px" v-model="queryVo.worknumber" clearable @keyup.enter.native="loadData(1)"
                placeholder="工号" size="mini"></el-input>
            </div>
            <div>
              部件图号：
              <el-input style="width: 140px" v-model="queryVo.partslistnumber" clearable
                @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
            </div>
            <!-- <div>
              车间：
              <el-select
                style="width: 140px"
                v-model="queryVo.productionWorkshop"
                @change="loadData(1)"
                filterable
                clearable
                size="mini"
                placeholder="车间"
              >
                <el-option v-for="(item, index) in workshopList" :key="index" :label="item.momFactoryShortName" :value="item.id" ></el-option>
              </el-select>
            </div>
            <div>
              下发状态：
              <el-select
                style="width: 140px"
                v-model="queryVo.momOrderStatus"
                @change="loadData(1)"
                filterable
                clearable
                size="mini"
                placeholder="下发状态"
              >
                <el-option label="未下发" value="WXF"></el-option>
                <el-option label="生产订单下发" value="SCDDXF"></el-option>
                <el-option label="派工单下发" value="PGDXF"></el-option>
              </el-select>
            </div> -->
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center">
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
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>项目中心整部件平衡（已选中{{ selectData.length }}条）</h4> <div v-if="selectData.length > 0" class="ClearSelectData" @click="ClearSelectData">清空</div>
        </div>
        <div class="fx fx-group">
          <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick">整部件外协外委</el-button>
        </div>
      </div>
      <!-- 表格主体-->
      <div class="table-body fx-fill">
        <VTable :isBorder="true" :handleRow="true" :reserveselection="true" :Singlerow="true" isType="selection"
          :columns="columns" ref="multipleTable" :height="tableHeight" :table-data="tableData"
          @checkbox-change="handleRowClick" @handleRowClick="handleRowClick" :isPagination="isPagination"
          @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange">
          <template slot="momOrderStatus" slot-scope="{ row }">
            <el-tag size="mini" v-if="row.momOrderStatus == 'WXF'" type="info" effect="dark">未下发</el-tag>
            <el-tag size="mini" v-if="row.momOrderStatus == 'SCDDXF'" type="" effect="dark">生产订单下发</el-tag>
            <el-tag size="mini" v-if="row.momOrderStatus == 'PGDXF'" type="success" effect="dark">派工单下发</el-tag>
          </template>
          <template slot="momMaterial" slot-scope="{ row }">
            <el-tag size="mini" v-if="row.momMaterial == 'N'" type="info" effect="dark">未齐套</el-tag>
            <el-tag size="mini" v-if="row.momMaterial == 'Y'" type="success" effect="dark">已齐套</el-tag>
          </template>
          <template slot="orderStatusOs" slot-scope="{ row }">
            <span v-if="row.orderStatusOs == 0">生产中</span>
            <span v-if="row.orderStatusOs == 1">领料中</span>
            <span v-if="row.orderStatusOs == 2">待下达</span>
            <span v-if="row.orderStatusOs == 3">已下达</span>
            <span v-if="row.orderStatusOs == 4">待材料</span>
            <span v-if="row.orderStatusOs == 11 || row.orderStatusOs == null">无</span>
          </template>
          <template slot="momFullset" slot-scope="{ row }">
            <el-tag size="mini" v-if="row.momFullset == 'N'" type="info" effect="dark">未齐套</el-tag>
            <el-tag size="mini" v-if="row.momFullset == 'Y'" type="success" effect="dark">已齐套</el-tag>
          </template>
          <template slot="momIsSuspend" slot-scope="{ row }">
            <el-tag size="mini" v-if="row.momIsSuspend == 'N'" type="info" effect="dark">否</el-tag>
            <el-tag size="mini" v-if="row.momIsSuspend == 'Y'" type="success" effect="dark">是</el-tag>
          </template>
        </VTable>
      </div>
    </div>
    <!--  -->
    <Edit ref="edit" @saveclick="loadData" />

  </div>
</template>
<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import Edit from "./Edit.vue";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "HomeView",
  components: { modals, VTable, Edit },
  data() {
    return {
      productionWorkshop: '',  //更换车间选择的值
      handleRowClickdata: {}, //主列表行点击数据
      // 组列表筛选条件
      queryVo: {
        momJobNumber: '', //工号
        momPartsDrawingNumber: '', //部件图号
        // productionWorkshop: '',  //车间
        // momOrderStatus:''
      },
      monthArr: [],   //获取今年的所有月份
      workshopList: [],  //车间下拉数据
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "产品名称",
          prop: "productname",
          align: "center",
        },
        {
          label: "工号",
          prop: "worknumber",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "partinforid",
          align: "center",
        },
        {
          label: "部件名称",
          prop: "partcnname",
          align: "center",
        },
        {
          label: "出产单位",
          prop: "outputunit",
          align: "center",
        },
        {
          label: "出产单位",
          prop: "outputvender",
          align: "center",
        },
        {
          label: "成台日期",
          prop: "plandateoutput",
          align: "center",
        },
        {
          label: "重量KG",
          prop: "weight",
          align: "center",
        },

        // {
        //     label: "技术变更",
        //     width: '150',
        //     prop: "momby16",
        //     align: "center",
        // },

      ],
      tableHeight: '',
      loading: false,
      loading2: false,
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
        this.tableHeight = window.innerHeight - 170 + 'px'
      })()
    }
  },
  created() {
    this.tableHeight = window.innerHeight - 170 + 'px'
    this.loadData(); //获取主页面数据

  },
  methods: {
    // 清空选中的数据
    ClearSelectData() {
      this.selectData = []
      this.$refs.multipleTable.$refs.multipleTable.clearSelection()
    },
    // 主列表操作 1更改车间  2部件下发 3部件撤回 4复制
    inspectclick(e) {
      this.$refs.edit.init(this.selectData)
    },
    // 参数封装方法 焊缝明细参数
    axiosdata2(e) {
      let FilterConditions = []

      if (e && e.datalist) {
        e.datalist.forEach((item, index) => {
          const isLast = index === e.datalist.length - 1

          FilterConditions.push({
            FilterField: item.name,
            Compare: item.Compare,
            Value: item.value,
            Relation: isLast ? 0 : 1, // 最后一条=0，其他=1 ✅
            Expresstype: 0,
            // ✅ 只有 hasSync 加括号，其他一律不加
            ...(item.name === 'hasSync' ? {
              Lbracket: '(',
              Rbracket: ')'
            } : {})
          })
        })
      }

      let datas = {
        entityFilter: {
          FilterConditions: FilterConditions,
          SortConditions: [],
          IsUsePagination: e ? e.IsUsePagination : false,
          Pagination: {
            PageIndex: e ? e.pageNumber : 0,
            PageSize: e ? e.pageSize : 0,
            PageCount: 0,
            TotalCount: 0
          }
        }
      }
      return datas
    },
    // 获取主列表数据方法
    loadData(e) {
      this.handleRowClickdata = {}; //清空行点击事件的数据
      if (e == 1) { this.isPagination.pageNumber = 1 }
      this.queryVo = util.funtrim(this.queryVo);
      let datas = {
        datalist: [
          // 🔥 只有 hasSync 这里加括号，其他一律不加
          { name: "hasSync", value: "1", Relation: 1, Compare: 0, Lbracket: "(", Rbracket: ")" }
        ],
        IsUsePagination: true,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
        SortConditions: []
      };

      // 动态追加搜索条件（不会加任何括号）
      Object.entries(this.queryVo).forEach(([key, value]) => {
        if (value) {
          datas.datalist.push({
            name: key,
            value: value,
            Compare: ['worknumber', 'partslistnumber'].includes(key) ? 6 : 0
            // 🔥 这里绝对不加 Lbracket、Rbracket
          })
        }
      })
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/partsorderplanpage_frm/extension/filter", this.axiosdata2(datas)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.returnValue.result) {
            res.data.returnValue.result.forEach(item => {
              this.workshopList.forEach(items => {
                if (item.momWorkshopld == items.id) {
                  item.momFactoryShortName = items.momFactoryShortName
                }
              })
            })
          }
          this.tableData = res.data.returnValue.result;
          this.isPagination.total = res.data.returnValue.pagination.totalCount;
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
      this.queryVo = util.resetForm(this.queryVo)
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
      this.selectData = e
     
    },


  },
};
</script>
<style scoped>
.ClearSelectData{
  color: var(--color);
  cursor: pointer;
}
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 15px;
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
  margin: auto;
  padding-bottom: 0;
}

.header_view>div {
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
