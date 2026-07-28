<template>
  <div>
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp" @submit.native.prevent>
          <div class="flex" style="padding-top: 0">
            <div style="padding-right: 15px">
              工号
              <el-input
                style="width: 160px"
                v-model="queryVo.momJobNumber"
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
                v-model="queryVo.momPartDrawNo"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="部件图号"
                size="mini"
              ></el-input>
            </div>
             <div>
                    状态：
                    <el-select
                        style="width: 150px"
                        v-model="queryVo.momOrderStatus"
                        @change="loadData(1)"
                        clearable
                        size="mini"
                        placeholder="状态"
                    >
                        <el-option label="未开工" value="1">未开工</el-option>
                        <el-option label="已开工" value="2">已开工</el-option>
                        <el-option label="已完工" value="3">已完工</el-option>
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
          <h4>完工数据确认</h4>
        </div>
        <div class="fx fx-group">
        </div>
      </div>
      <div >
        <el-table
          :data="tableData"
          :border="true"
          style="width:100%;height:100%"
          :cell-style="cellStyle"
          ref="ELTABLE1" :height="tableHeight2"
          :header-cell-style="tableHeaderColor"
          header-row-class-name="table-title"
          stripe
        >
          <el-table-column
            align="center"
            type="index"
            width="60"
            label="序号"
          ></el-table-column>
          <el-table-column
            align="center"
            label="工号"
            prop="momJobNumber"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="部件图号"
            prop="momPartDrawNo"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="状态"
            prop="planStatus"
            resizable
          >
            <template slot-scope="{ row }">
              <el-tag size="small" v-if="row.momOrderStatus == 1" type="info" effect="dark">未开工</el-tag>
              <el-tag size="small" v-if="row.momOrderStatus == 2" type="" effect="dark">已开工</el-tag>
              <el-tag size="small" v-if="row.momOrderStatus == 3" type="success" effect="dark">已完工</el-tag>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="操作"
            prop="" width="100"
            resizable
          >
           <template slot-scope="{ row }">
              <el-button size="mini" type="primary" @click="inspectclick(row)">详情</el-button>
            </template>
        </el-table-column>
        </el-table>
         <div style="padding: 10px 0;position: relative;margin-bottom: 20px;">
          <el-pagination :total="isPagination.total" :current-page="isPagination.pageNumber"
            :page-sizes="isPagination.pageSizeOptions" :page-size="isPagination.pageSize" :small="true"
            @size-change="(e) => sizePageSize(e)" @current-change="(e) => currentnumber(e)"
            layout="total, sizes, prev, pager, next" background></el-pagination>
        </div>
      </div>
      
    </div>
    <modals
      ref="detailmodal"
      modal_title="完工数据详情"
      save_title="保 存"
      @cancellation="cancellation"
      top="4vh"
      modal_width="90%"
      @save="saveclick"
    >
      <div class="flex">
        <div style="padding-right: 10px;"> 工号：{{ handleRowClickdata.momJobNumber }}</div>
        <div style="padding-right: 10px;"> 部件图号：{{ handleRowClickdata.momPartDrawNo }}</div>
        <div> 状态：{{ handleRowClickdata.momOrderStatus == 1 ? "已开工" : handleRowClickdata.momOrderStatus == 2 ? "已开工" : "已完工" }}</div>
      </div>
      <VTable
        :isBorder="true"
        :handleRow="true"
        :Singlerow="false"
        isType=""
        :columns="columns"
        :height="tableHeight"
        :table-data="detailList"
      >
         <template slot="momWeldedParts" slot-scope="{ row }">
                    <el-input 
                        style="width: 96%" v-model.lazy="row.momWeldedParts" clearable placeholder="焊接部位"
                        size="mini"></el-input>
         </template>
         <template slot="momSteelSealNumber" slot-scope="{ row }">
                    <el-input 
                        style="width: 96%" v-model.lazy="row.momSteelSealNumber" clearable placeholder="钢印号"
                        size="mini"></el-input>
         </template>
         <template slot="momMaterialName" slot-scope="{ row }">
                    <el-input 
                        style="width: 96%" v-model.lazy="row.momMaterialName" clearable placeholder="焊材名称"
                        size="mini"></el-input>
         </template>
         <template slot="momMark" slot-scope="{ row }">
                    <el-input 
                        style="width: 96%" v-model.lazy="row.momMark" clearable placeholder="牌号"
                        size="mini"></el-input>
         </template>
         <template slot="momSpecifications" slot-scope="{ row }">
                    <el-input 
                        style="width: 96%" v-model.lazy="row.momSpecifications" clearable placeholder="规格"
                        size="mini"></el-input>
         </template>
         <template slot="momInspectionCode" slot-scope="{ row }">
                    <el-input 
                        style="width: 96%" v-model.lazy="row.momInspectionCode" clearable placeholder="检验编号"
                        size="mini"></el-input>
         </template>
         <template slot="momApplyQuantity" slot-scope="{ row }">
                    <el-input @input="(val) => filterNumber(val, row, 1, 'momApplyQuantity')" :data-row="row" maxlength="6"
                        style="width: 96%" v-model.lazy="row.momApplyQuantity" clearable placeholder="申请数"
                        size="mini"></el-input>
         </template>
          <template slot="momQuantity" slot-scope="{ row }">
                    <el-input @input="(val) => filterNumber(val, row, 1, 'momQuantity')" :data-row="row" maxlength="6"
                        style="width: 96%" v-model.lazy="row.momQuantity" clearable placeholder="出入库数"
                        size="mini"></el-input>
         </template>
         <template slot="momReturnQuantity" slot-scope="{ row }">
                    <el-input @input="(val) => filterNumber(val, row, 1, 'momReturnQuantity')" :data-row="row" maxlength="6"
                        style="width: 96%" v-model.lazy="row.momReturnQuantity" clearable placeholder="退库数"
                        size="mini"></el-input>
         </template>
         <template slot="momNotes" slot-scope="{ row }">
                    <el-input   style="width: 96%" v-model.lazy="row.momNotes" clearable placeholder="备注"
                        size="mini"></el-input>
         </template>
      </VTable>
    </modals>
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "HomeView",
  components: { modals, VTable },
  data() {
    return {
      handleRowClickdata: {},
      queryVo: {
        momJobNumber: "",
        momPartDrawNo: "",//56S23MX
        momOrderStatus: "",
      },
      tableData: [],
      selectData: [],
      detailList: [], // 详情列表
      columns: [
        // { label: "工号", width: "120", prop: "momJobNumber", align: "center" },
        // { label: "部件图号", width: "120", prop: "momPartDrawNo", align: "center" },
        { label: "零件图号", width: "120", prop: "momCompDrawNo", align: "center" },
        { label: "流程号", width: "120", prop: "momProcessNumber", align: "center" },
        { label: "焊接部位", width: "150", slot: "momWeldedParts", align: "center" },
        { label: "申请人", width: "120", prop: "momApplicant", align: "center" },
        { label: "钢印号", width: "120", slot: "momSteelSealNumber", align: "center" },
        { label: "审核人", width: "120", prop: "momReviewer", align: "center" },
        { label: "发放人", width: "120", prop: "momHandledBy", align: "center" },
        { label: "焊材名称", width: "130", slot: "momMaterialName", align: "center" },
        { label: "牌号", width: "150", slot: "momMark", align: "center" },
        { label: "规格", width: "130", slot: "momSpecifications", align: "center" },
        { label: "检验编号", width: "150", slot: "momInspectionCode", align: "center" },
        { label: "申请数(kg)", width: "120", slot: "momApplyQuantity", align: "center" },
        { label: "出入库数(kg)", width: "120", slot: "momQuantity", align: "center" },
        { label: "退库数(kg)", width: "120", slot: "momReturnQuantity", align: "center" },
        { label: "备注", width: "170", slot: "momNotes", align: "center" },
        { label: "出入库时间", width: "160", prop: "momDocumentTime", align: "center" },
      ],
      tableHeight: "",
      tableHeight2: "",
      loading: false,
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
     window.onresize = () => {
      return (() => {
        this.tableHeight = window.innerHeight - 220 + "px";
        this.tableHeight2 = window.innerHeight - 160 + "px";
      })();
    };
  },
 
  created() {
    this.tableHeight = window.innerHeight - 220 + "px";
    this.tableHeight2 = window.innerHeight - 160 + "px";
    this.loadData();
   
  },
  methods: {
     // 输入框处理
        filterNumber(val, row, type, prop) {
            // 空值清空
            if (val === '' || val === null || !row) {
                if (type === 1) {
                    this.$set(row, prop, '');
                } else {
                    // this.$set(row, prop, '');
                }
                return;
            }
            let newVal = val.toString();
            // ==================================
            // type=2 → 只允许整数，直接去掉所有小数点
            // ==================================
            if (type === 2) {
                newVal = newVal.replace(/[^\d]/g, ''); // 只留数字
            }
            // ==================================
            // type=1 → 允许数字 + 1个小数点 + 2位小数
            // ==================================
            else {
                newVal = newVal.replace(/[^\d.]/g, ''); // 只留数字和小数点
                // 开头是小数点 → 0.
                if (newVal === '.') {
                    newVal = '0.';
                }
                // 多个小数点 → 只保留第一个
                if (newVal.indexOf('.') !== newVal.lastIndexOf('.')) {
                    newVal = newVal.substring(0, newVal.lastIndexOf('.'));
                }
                // 小数最多 2 位
                if (newVal.includes('.')) {
                    const [intPart, decPart] = newVal.split('.');
                    newVal = intPart + '.' + decPart.substring(0, 2);
                }
            }
            // 赋值
            if (type === 1) {
                this.$set(row, prop, newVal);
            } else {
                // this.$set(row, prop, newVal);
            }
        },
     // 分页条数
    sizePageSize(e) {
      this.isPagination.pageSize = e;
      this.loadData();
    },
    // 分页点击
    currentnumber(e) {
      this.isPagination.pageNumber = e;
      this.loadData();
    },
   
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      } else {
        return "height:25px;font-weight: 400;font-size:13px";
      }
    },
    cellStyle({ row, column, rowIndex, columnIndex }) {
      return { padding: "5px 0", fontSize: "13px" };
    },
    cancellation(e) {
     this.detailList = [];
      this.$refs.detailmodal.handchange(false);
    },
    saveclick(e) {
     
      if (this.detailList.length == 0) {
        this.$message({ type: "error", message: "暂无可保存的数据！" });
        return;
      }
      let datas = {
        momJobNumber: this.handleRowClickdata.momJobNumber,
        momPartDrawNo: this.handleRowClickdata.momPartDrawNo,
        details: this.detailList,
      };
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/completionDataConfirmationService/saveData", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.$message({ type: "success", message: "保存成功！" });
            this.cancellation();
            setTimeout(() => { this.loadData(1); }, 300);
          } else {
            this.$message({ type: "error", message: res.data.info || "保存失败" + res.data.status });
          }
        }
      });
    },
    // 明细数据
    get_queryQcGroupItemdetail() {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/completionDataConfirmationService/queryDetailData", {
        momJobNumber: this.handleRowClickdata.momJobNumber,
        momPartDrawNo: this.handleRowClickdata.momPartDrawNo,
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close();  });
        if (res.status == 200) {
          if(res.data.status == 200){
            this.detailList = res.data.data || [];
          }else{
            this.$message({ type: "error", message: res.data.message || "查询失败" + res.data.status });
          }
        } else {
          this.detailList = [];
        }
      }).catch(() => {
        loadingInstance.close();
      });
    },
    loadData(e) {
      if (e == 1) { this.isPagination.pageNumber = 1; }
      this.handleRowClickdata = {};
      this.queryVo = util.funtrim(this.queryVo);
      let datas = {
        ...this.queryVo,
        currentPage: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/completionDataConfirmationService/queryMainData", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close();  });
        if (res.status == 200) {
            if(res.data.status == 200){
                 this.tableData = res.data.data || [];
                 this.isPagination.total = res.data.total || 0;
            }else{
                 this.tableData =  [];
                 this.isPagination.total = 0;
                this.$message({ type: "error", message: res.data.message || "查询失败" + res.data.status });
            }
        } 
      }).catch(() => {
        loadingInstance.close();
      });
    },
    inspectclick(row) {
        this.handleRowClickdata = row;
        this.$refs.detailmodal.handchange(true);
        setTimeout(() => {
            this.get_queryQcGroupItemdetail();
        }, 100);
    },
    resetForm() {
      this.queryVo = util.resetForm(this.queryVo);
      this.loadData(1);
    },
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.loadData(1);
    },
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.loadData();
    },
    handleSelectionChange(e) {
      this.selectData = e;
    },
  },
};
</script>

<style scoped>


.f-page-main {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  min-height: 0; /* 关键：允许flex子项收缩，不被内容撑开 */
}

.table-body {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-height: 0;
  overflow: hidden;
}

/* 只给当前页面的主表格生效，不影响弹窗里的 VTable */
.table-body ::v-deep .el-table {
  flex: 1 !important;
  height: 100% !important;
  display: flex;
  flex-direction: column;
}
.table-body ::v-deep .el-table__inner-wrapper {
  flex: 1;
  display: flex;
  flex-direction: column;
  min-height: 0;
}
.table-body ::v-deep .el-table__body-wrapper {
  flex: 1;
  overflow-y: auto !important;
  overflow-x: auto !important;
  min-height: 0 !important;
}

/* 原有样式保留 */
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 10px 15px;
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