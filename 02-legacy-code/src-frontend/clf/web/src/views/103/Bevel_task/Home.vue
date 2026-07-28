<template>
  <div>
    <!-- 搜索栏-->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
        <div class="flex" style="justify-content: space-between;">
          <div>
            <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
              <div class="flex header_view">
                <div>
                  工号：
                  <el-input style="width: 140px" v-model="queryVo.jobNumber" clearable
                    @keyup.enter.native="loadData(1)" placeholder="工号" size="mini"></el-input>
                </div>
                <div>
                  部件图号：
                  <el-input style="width: 140px" v-model="queryVo.partNumber" clearable
                    @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
                </div>
                <div>
                 状态：
                 <el-select
                    style="width: 140px"
                    v-model="queryVo.status"
                    @change="loadData(1)"
                    clearable
                    size="mini"
                    placeholder="状态"
                >
                    <el-option label="全部" value=""></el-option>
                    <el-option label="未派发" value="0"></el-option>
                    <el-option label="部分派发" value="1"></el-option>
                    <el-option label="已派发" value="2"></el-option>
                    <el-option label="已完成" value="3"></el-option>
                </el-select>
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
    </div>
    <div class="main-table">
    <!-- 主页表格 -->
        <div class="">
          <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
            <div class="fx" style="align-items: baseline">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>坡口任务</h4>
            </div>
            <div class="fx fx-group">
              <!-- <el-button size="small" @click="inspectclick(1)">新增</el-button>
              <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick(2)">删除</el-button> -->
            </div>
          </div>
          <!-- 表格主体 checkbox selection-->
          <div class="table-body fx-fill">
            <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="checkbox" :columns="columns"
              ref="multipleTable" height="35vh" @checkbox-change="handleRowClick" :table-data="tableData" @handleRowClick="handleRowClick"
              :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
              @selection-change="handleSelectionChange">
            </VTable>
          </div>
        </div>
        <!-- 明细 -->
        <div style="padding-bottom: 35px; width: 98%; margin: auto">
          <div class="table-header fx-b-c" style="padding: 0px">
            <div class="fx" style="align-items: baseline;justify-content: space-between;width: 100%;">
              <div class="fx" style="align-items: baseline">
                <span class="f-title-icon f-text-orna-bill">
                  <i class="f-icon f-icon-page-title-administer"></i>
                </span>
                <h4>任务明细</h4>
              </div>
              <div>
                <el-button type="danger" :disabled="material_detailids.length==0" size="mini"
                  @click.stop="withdraw">下发集控</el-button>
                  <el-button type="danger" :disabled="!handleRowClickdata.id" size="mini"
                  @click.stop="sortchange">排序</el-button>
              </div>
            </div>
          </div>
          <div class="" v-loading="loading" element-loading-text="加载中...">
            <el-table :data="material_detail" :border="true" @row-click="handleRowClick_mater" :height="tableHeight3" ref="ELTABLE1"
              :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe
              @selection-change="(e) => handleSelectionChange2(e)">
              <!-- <el-table-column    width="50"  label="选择" align="center" >
                  <template slot-scope="{ row }">
                    <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
                  </template>
                </el-table-column> -->
              <el-table-column align="center" type="selection" width="45"></el-table-column>
              <el-table-column align="center" type="index" width="60" label="序号"></el-table-column>
              <el-table-column align="center" label="工号" prop="jobNumber" resizable></el-table-column>
              <el-table-column align="center" label="部件图号"  prop="partNumber" resizable></el-table-column>
              <el-table-column align="center" label="部件名称" show-overflow-tooltip prop="partName" resizable></el-table-column>
              <el-table-column align="center" label="材质规格"  show-overflow-tooltip prop="specifications" resizable></el-table-column>
              <el-table-column align="center" label="倒角数量"  prop="chamferQty" resizable></el-table-column>
              <el-table-column align="center" label="倒角完成数"  prop="chamferCompleteQty" resizable></el-table-column>
              <el-table-column align="center" label="项目计划"  prop="projectPlan" resizable></el-table-column>
              <el-table-column align="center" label="计划时间" width="150" prop="endTime" resizable></el-table-column>
              <el-table-column align="center" label="下发集控"  prop="issued" resizable>
                <template slot-scope="{row}">
                  <el-tag size="mini" v-if="row.issued==1" type="success" effect="dark">是</el-tag>
                  <el-tag size="mini" v-else type="danger" effect="dark">否</el-tag>
                </template>
              </el-table-column>
              <el-table-column align="center" label="状态"  prop="status" show-overflow-tooltip resizable><template slot-scope="{row}">
                  <el-tag size="mini" v-if="row.status==1" type="success" effect="dark">已下发</el-tag>
                  <el-tag size="mini" v-else type="danger" effect="dark">未下发</el-tag>
                </template>
              </el-table-column>
            </el-table>
            <div style="margin-bottom: 10px;">
                <el-pagination
                    background
                    style="text-align: right; padding: 12px 0;right: 20px;"
                    @size-change="(e) => handlePageSize2(e)"
                    @current-change="(e) => handlePageNumber2(e)"
                    :small="true"
                    :current-page="isPagination2.pageNumber"
                    :page-sizes="isPagination2.pageSizeOptions"
                    :page-size="isPagination2.pageSize"
                    layout="total, sizes, prev, pager, next"
                    :total="isPagination2.total"
                    />
            </div>
          </div>
        </div>
    </div>
    <!-- 倒角信息列表弹出 save_title="保 存" @save="saveclick" -->
         <modals
            ref="modal"
            modal_title="倒角信息"
            :button_show="false"
            @cancellation="cancellation"
            top="4vh"
            modal_width="75%"
            >
            <el-button type="danger" :disabled="queryDJInfoList.length==0" size="mini"
              @click.stop="chamferPlanServicechange">下发集控</el-button>
              <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="" :columns="DJInfocolumns"
                :height="tableHeight2"  :table-data="queryDJInfoList"
                :isPagination="isPagination3" @handlePageSize="handlePageSize3" @handlePageNumber="handlePageNumber3"
                >
                <template slot="status" slot-scope="{row}">
                    <el-tag v-if="row.status==0" type="info" effect="dark">未派发</el-tag>
                    <el-tag v-if="row.status==1" type="warning" effect="dark">部分派发</el-tag>
                    <el-tag v-if="row.status==2" type="" effect="dark">已派发</el-tag>
                    <el-tag v-if="row.status==3" type="success" effect="dark">已完成</el-tag>
                </template>
                </VTable>
            </modals>

        <!-- 排序 -->
        <sorts ref="sortsref" @saveSortData="saveSortData"></sorts>

  </div>
</template>
<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import sorts from "./sort.vue";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "HomeView",
  components: { modals, VTable,sorts },
  data() {
    return {
      handleRowClickdata: {}, //主列表行点击数据
      monthArr: [],
      // 组列表筛选条件
      queryVo: {
        jobNumber: "", //工号
        partNumber: "", //部件图号
        status: '',  //状态
      },
     queryDJInfoList:[], //弹窗倒角信息数据
      // 明细表
      material_detailids: [],  //明细表选中的数据
      detaildata: {},
      material_detail: [], //报工数据列表
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        // {
        //   label: "状态",
        //   slot: "status",
        //   align: "center",
        // },
        {
          label: "项目名称",
          prop: "projectName",
          align: "center",
        },
        {
          label: "工号",
          prop: "jobNumber",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "partNumber",
          align: "center",
        },
        {
          label: "部件名称",
          prop: "partName",
          align: "center",
        },
         {
          label: "排料人员",
          prop: "momDisCharger",
          align: "center",
        },
         {
          label: "左倒角",
          prop: "leftChamferQty",
          align: "center",
        },
         {
          label: "右倒角",
          prop: "rightChamferQty",
          align: "center",
        },
         {
          label: "左右倒角",
          prop: "leftAndRightChamferQty",
          align: "center",
        },
         {
          label: "倒角总数",
          prop: "totalChamferQty",
          align: "center",
        },
         {
          label: "排料时间",
          prop: "planTime",
          align: "center",
        },
        // {
        //   label: "操作",
        //   slot: "action",
        //   width: "80px",
        //   fixed: "right",
        //   align: "center",
        // },
      ],
      DJInfocolumns: [
        {
          label: "工号",
          prop: "jobNumber",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "partNumber",
          align: "center",
        },
        {
          label: "规格材质",
          prop: "specifications",
          align: "center",
        },
         {
          label: "零件长度",
          prop: "blankingLength",
          align: "center",
        },
        
         {
          label: "数量",
          prop: "momNumber",
          align: "center",
        },
         {
          label: "左倒角",
          prop: "leftChamfer",
          align: "center",
        },
         {
          label: "右倒角",
          prop: "rightChamfer",
          align: "center",
        },
      ],
      tableHeight:0,
      tableHeight2:0,
      tableHeight3:0,
      loading: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      //   明细分页
      isPagination2: {
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
    //   倒角信息数据分页
        isPagination3: {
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
     window.onresize = () => {
        return (() => {
          this.tableHeight = window.innerHeight - 420+'px'
          this.tableHeight2 = window.innerHeight - 220+'px'
          this.tableHeight3 = window.innerHeight - 500+'px'
        })()
      }
  },
  created() {
     this.tableHeight = window.innerHeight - 420+'px'
     this.tableHeight2 = window.innerHeight - 220+'px'
     this.tableHeight3 = window.innerHeight - 500+'px'
    this.loadData(); //获取主页面数据

  },
  methods: {
    // 排序保存接口回调
    saveSortData(){
     setTimeout(() => {
      this.loadData()
     }, 300);
    },  
    // 弹窗下发集控
    chamferPlanServicechange(){
       let loadingInstance = this.$Loading.service();
       this.$http.post("/api/dgmompt/dgmomgl/v1.0/chamferPlanService/issued",{
        // ids:this.material_detailids.map(item=>item.id).join(','),
        ids:this.handleRowClickdata.id
       }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
             this.$message({ type: 'success', message: res.data.info });
          } else {
            this.$message({ type: 'error', message: res.data.info || '查询数据失败！'+res.data.status });
          }
        }
      });
    },
    //弹窗取消
    cancellation(){
        this.$refs.modal.handchange(false)
    }, 
    // 查询倒角信息数据
    get_queryDJInfoList(){
        let loadingInstance = this.$Loading.service();
         let ids=this.material_detailids.map(item=>item.id)
       this.$http.post("/api/dgmompt/dgmomgl/v1.0/chamferPlanService/queryDJInfoList", {
         ids:ids.join(','),
         currentPage:this.isPagination3.pageNumber,
         pageSize:this.isPagination3.pageSize
       }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        // console.log('倒角信息列表',res)
        if (res.status == 200) {
          if (res.data.status == 200) {
            if(res.data.data&&res.data.data.length>0){
             
                 this.queryDJInfoList = res.data.data||[]
                 this.isPagination3.total=res.data.total||0
            }else{
                this.$message({ type: 'error', message: '暂无倒角信息数据' });
            }
          } else {
            this.material_detail = []
            this.$message({ type: 'error', message: res.data.info || '查询数据失败！'+res.data.status });
          }
        }
      });
    },
    // 排序
    sortchange(){
      this.$refs.sortsref.init(this.handleRowClickdata)
    },
    // 下发集控
    withdraw() {
       this.$refs.modal.handchange(true)
       this.isPagination3.pageNumber=1
       setTimeout(() => {
        this.get_queryDJInfoList()
       }, 100);
        // this.$confirm('确定要下发集控吗?', '温馨提示', {
        //   confirmButtonText: '确定',
        //   cancelButtonText: '取消',
        //   type: 'warning'
        // }).then(() => {
        //   this.deleteGxGsPzInfo(row)
        // }).catch(() => { });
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
      let datas={
        ids:this.handleRowClickdata.jids,
        currentPage:this.isPagination2.pageNumber,
        pageSize:this.isPagination2.pageSize
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/chamferPlanService/queryDJDetail", datas).then((res) => {
        this.loading = false;
        if (res.status == 200) {
          if (res.data.status == 200) {
             if(res.data.data&&res.data.data.length>0){
              res.data.data.forEach(item=>{
                item.endTime=item.endTime?util.datachange2(item.endTime):''
              })
             }
            this.material_detail = res.data.data||[]
            this.isPagination2.total=res.data.total||0
          } else {
            this.material_detail = []
            this.$message({ type: 'error', message: res.data.info || '查询倒角计划详情失败！' });
          }
        }
      });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) { this.isPagination.pageNumber = 1 }
      this.queryVo = util.funtrim(this.queryVo);
      let datas={...this.queryVo}
      datas.currentPage=this.isPagination.pageNumber
      datas.pageSize=this.isPagination.pageSize
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/chamferPlanService/queryDJList",datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        this.handleRowClickdata = {}; //清空行点击事件的数据
        this.material_detail = [] //清空明细数据
        // console.log('获取列表数据',res)
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.tableData = res.data.data;
            this.isPagination.total = res.data.total;
          } else {
            this.tableData = [];
            this.isPagination.total = 0
            this.$message({ type: 'error', message: '查询失败！'+res.data.status });
          }
        }
      });
    },

    // 主列表行点击事件
    handleRowClick(row) {
        this.tableData.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          }else{
            this.$set(item, "isChecked", true);
          }
        });
      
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
     //明细 一页显示条数
    handlePageSize2(e) {
        this.isPagination2.pageNumber=1
      this.isPagination2.pageSize = e;
      this.get_queryQcGroupItemdetail();
    },
    // 明细 页码
    handlePageNumber2(e) {
      this.isPagination2.pageNumber = e;
      this.get_queryQcGroupItemdetail();
    },
      //倒角信息数据 一页显示条数
    handlePageSize3(e) {
      this.isPagination3.pageNumber=1
      this.isPagination3.pageSize = e;
      this.get_queryDJInfoList();
    },
    // 倒角信息数据 页码
    handlePageNumber3(e) {
      this.isPagination3.pageNumber = e;
      this.get_queryDJInfoList();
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
  /* width: 99%; */
  margin: auto;
  padding-bottom: 0;
  /* padding-top: 10px; */
}

.header_view>div {
  margin-right: 15px;
  margin-bottom: 10px;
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