<template>
  <div>
    <!-- 搜索栏-->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%;">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view" style="padding-top: 0;">
            <div>
              班组：
              <el-input style="width: 130px" v-model="queryVo.teamName" clearable @keyup.enter.native="loadData(1)"
                placeholder="班组" size="mini"></el-input>
            </div>
            <div>
              班次：
              <el-input style="width: 130px" v-model="queryVo.classesName" clearable @keyup.enter.native="loadData(1)"
                placeholder="班次" size="mini"></el-input>
            </div>
            <div>
              工号：
              <el-input style="width: 130px" v-model="queryVo.jobNumber" clearable @keyup.enter.native="loadData(1)"
                placeholder="工号" size="mini"></el-input>
            </div>
            <div>
              部件图号：
              <el-input style="width: 130px" v-model="queryVo.partsDrawingNumber" clearable
                @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
            </div>
            <div>
              零件图号：
              <el-input style="width: 130px" v-model="queryVo.componentDrawingNumber" clearable
                @keyup.enter.native="loadData(1)" placeholder="零件图号" size="mini"></el-input>
            </div>
            <div>
              状态：
              <el-select style="width: 130px" v-model="queryVo.productionStatus" @change="loadData(1)" clearable
                size="mini" placeholder="状态">
                <el-option v-for="item in statusdata" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div>
              日期筛选：
              <el-date-picker size="mini" @change="dateclick_change" v-model="datevalue" type="daterange" range-separator="至"
                start-placeholder="开始日期" end-placeholder="结束日期">
              </el-date-picker>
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
    <div class="main-table">
      <!-- 主页表格 -->
      <div >
        <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
          <div class="fx" style="align-items: baseline">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>弯管班计划</h4>
          </div>
          <div class="fx fx-group">
            <el-button size="mini" @click="inspectclick(1)">整圈排产</el-button>
          </div>
        </div>
        <!-- 表格主体  -->
        <div class="table-body fx-fill">
          <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="checkbox" :columns="columns"
            ref="multipleTable" height="40vh" :table-data="tableData"
            @checkbox-change="handleRowClick" @handleRowClick="handleRowClick" :isPagination="isPagination"
            @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
            @selection-change="handleSelectionChange">
            <template slot="productionStatus" slot-scope="{ row }">
              <span v-if="row.productionStatus == '0'">未报工</span>
              <span v-if="row.productionStatus == '1'">已报工</span>
              <span v-if="row.productionStatus == '2'">已完工</span>
            </template>
            <template slot="planMode" slot-scope="{ row }">
              <span v-if="row.planMode == 1">整圈</span>
              <span v-if="row.planMode == 2">分段</span>
            </template>
            <template slot="action" slot-scope="scope">
              <el-button type="danger" size="mini" :disabled="scope.row.generateType == 1"
                style="background-color: red;border: 1px solid red;" @click.stop="withdraw(scope, 2)">撤回</el-button>
            </template>
          </VTable>
        </div>
      </div>
      <!-- 库存明细 -->
      <div style="padding-bottom: 20px; width: 98%; margin: auto">
        <div class="table-header fx-b-c" style="padding: 0px">
          <div class="fx" style="align-items: baseline">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>库存明细</h4>
          </div>
        </div>
        <div class="" v-loading="loading" element-loading-text="加载中...">
          <el-table :data="material_detail" :border="true" height="34vh" ref="ELTABLE1"
            :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
            <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
            <el-table-column align="center" label="零件图号" prop="componentDrawingNumber" resizable></el-table-column>
            <el-table-column align="center" label="需求数量" prop="qty" resizable></el-table-column>
            <el-table-column align="center" label="库存量" prop="stockNum" resizable></el-table-column>
          </el-table>
        </div>
      </div>
    </div>
    <!-- 弯管计划编辑弹窗 -->
    <modals ref="modal" modal_title="弯管计划排产" :disabled="disabled" save_title="确 定" @cancellation="cancellation"
      top="4vh" modal_width="90%" @save="saveclick">
        <div :style="{height: tableHeight, 'overflow': 'auto'}" v-loading="loading"
          element-loading-text="加载中...">
          <div class="flex" style="
                width: 100%;
                justify-content: space-between;
                border-bottom: 1px solid #cfcdcd;
                align-items: center;">
            <div class="bujian_headers" style="border-top: none; border-bottom: none; margin-bottom: 0;padding-top: 0;">
              <div style="padding-right: 0">
                产线选择：<span style="color: red">*</span>
              </div>
              <el-select style="width: 400px" filterable @change="formtemplatesList_click"
                v-model="formtemplatesListdata" size="mini" placeholder="产线选择">
                <el-option v-for="item in formtemplatesList" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>

          </div>
          <!-- 部件选择  零件选择 -->
          <div class="flex" style="justify-content: space-between;">
            <div class="Componentselection">
              <div class="Componentselection_title">部件选择</div>
              <el-input size="small" placeholder="输入工号/部件/零件图号搜索" v-model="filterText"></el-input>
              <el-tree class="filter-tree" style="height: 34vh;overflow: auto;" :data="treedata" :props="defaultProps" node-key="id"
                @node-click="handleNodeClick" :filter-node-method="filterNode" :expand-on-click-node="false"
                highlight-current ref="tree">
              </el-tree>
            </div>
            <div class="Partselection">
              <div class="Componentselection_title flex"
                style="justify-content: space-between;width: 100%;padding: 8px 0;align-items: center;">
                <span style="padding-left: 5px;">零件选择</span>
                <el-button type="danger" @click="addPartselection_data" :disabled="!handleRowClick_materdata.id"
                  size="mini">新增</el-button>
              </div>
              <div class="" v-loading="loading1" element-loading-text="加载中...">
                <el-table :data="Partselection_data" height="34vh" :border="true"  ref="ELTABLE2"
                  @row-click="handleRowClick_mater" :header-cell-style="tableHeaderColor"
                  header-row-class-name="table-title" stripe>
                  <el-table-column width="50" label="选择" align="center">
                    <template slot-scope="{ row }">
                      <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
                    </template>
                  </el-table-column>
                  <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                  <el-table-column align="center" width="100" label="工号" prop="jobNumber" resizable></el-table-column>
                  <el-table-column align="center" width="100" label="部件图号" prop="partsDrawingNumber"
                    resizable></el-table-column>
                  <el-table-column align="center" width="110" label="零件图号" prop="componentDrawingNumber"
                    resizable></el-table-column>
                  <el-table-column align="center" width="90" label="弯头数量" prop="elbowTotal" resizable></el-table-column>
                  <el-table-column align="center" width="80" label="总根数" prop="rootsNum" resizable></el-table-column>
                  <el-table-column align="center" width="80" label="已排根数" prop="planedRootsNum"
                    resizable></el-table-column>
                  <el-table-column align="center" width="80" label="待排根数" prop="daipainum" resizable>
                    <template slot-scope="{row}">
                      <span>{{ row.daipainum || '0' }}</span>
                      <!-- <span>{{ Number(row.rootsNum)-Number(row.planedRootsNum)}}</span> -->
                    </template>
                  </el-table-column>
                  <el-table-column align="center" width="100" label="本次排产量" prop="qty" resizable>
                    <template slot-scope="{row}">
                      <el-input v-model="row.qty" oninput="value=value.replace(/[^0-9]/g,'')" style="width: 70px;"
                        type="number" clearable placeholder="" size="mini"></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" label="开始日期" prop="planBeginDate" resizable>
                    <template slot-scope="{row}">
                      <el-date-picker v-model="row.planBeginDate" style="width: 123px;" size="mini" type="date"
                        placeholder="开始日期"></el-date-picker>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" label="结束日期" prop="planEndDate" resizable>
                    <template slot-scope="{row}">
                      <el-date-picker v-model="row.planEndDate" style="width: 123px;" size="mini" type="date"
                        placeholder="结束日期"></el-date-picker>
                    </template>
                  </el-table-column>
                </el-table>
              </div>
            </div>
          </div>
          <!-- 计划预览 -->
          <div class="Componentselection_title flex"
            style="border-top: 1px solid #cfcdcd;align-items: center;justify-content: space-between;">
            <span>计划预览</span>
            <el-button type="danger" :disabled="PlanPreview.length == 0" @click="deletedata" size="mini"
              style="background-color: red;border: 1px solid red;">删除</el-button>
          </div>
          <div>
            <div v-loading="loading2" element-loading-text="加载中...">
              <el-table :data="Datatemplate_data" highlight-current-row @selection-change="handleSelectionChangedata"
                ref="Datatemplate_data" @row-click="handleRowClick_data" border :header-cell-style="tableHeaderColor"
                :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column align="center" type="selection" width="45"></el-table-column>
                <el-table-column align="center" type="index" label="序号" width="50">
                </el-table-column>
                <el-table-column align="center" prop="jobNumber" label="工号">
                </el-table-column>
                <el-table-column align="center" prop="partsDrawingNumber" label="部件图号">
                </el-table-column>
                <el-table-column align="center" prop="componentDrawingNumber" label="零件图号">
                </el-table-column>
                <el-table-column align="center" prop="qty" label="数量">
                </el-table-column>
                <!-- <el-table-column align="center" prop="teamName" label="班组">
                  </el-table-column> -->
                <el-table-column align="center" prop="planBeginDate" label="开始日期">
                </el-table-column>
                <el-table-column align="center" prop="planEndDate" label="结束日期">
                </el-table-column>
              </el-table>
            </div>
          </div>
        </div>
    </modals>
    <!-- 派工弹窗 -->
    <modals ref="modalpaigong" modal_title="派工" :disabled="disabled" save_title="确 定" @cancellation="cancellation"
      top="10vh" modal_width="40%" @save="saveclick(2)">
      <el-form size="small" label-width="80px">
        <div>
          <!-- 人员确认 -->
          <div class="flex" style="
                width: 100%;
                justify-content: space-between;
                align-items: center;
              ">
            <div class="bujian_headers flex" style="
                  border-top: none;
                  border-bottom: none;
                  margin-bottom: 0;
                  align-items: center;
                ">
              <div style="padding-right: 0">
                人员选择：<span style="color: red">*</span>
              </div>
              <el-select style="width: 400px" v-model="Dispatchingpersonnel" filterable remote reserve-keyword
                :remote-method="remoteMethod" clearable size="mini" placeholder="人员选择">
                <el-option v-for="item in personnelList" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
          </div>
        </div>
      </el-form>
    </modals>
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "HomeView",
  components: {
    modals, VTable,
  },
  data() {
    return {
      filterText: '',  //树形结构搜索
      checkDefault: '',//存放默认选中节点的id
      treedata: [],
      PlanPreview: [],   //计划预览选中数据
      defaultProps: {
        children: 'children',
        label: 'label'
      },
      planMode: 1,  //1整圈 2分段
      Partselection_data: [],   //零件选择列表
      handleNodedatas: {},
      handleRowClick_materdata: {},   //部件选择列表当前选择的数据
      formtemplatesListdata: "", //产线选择的ID
      formtemplatesList: [], //表单模版下拉数据
      personnelList: [], //选择人员下拉数据
      Datatemplate_data: [],
      datevalue: "", //选择日期的值
      Dispatchingpersonnel: "", //派工选择的人员ID
      handleRowClickdata: {}, //主列表行点击数据
      qcFormTemplateId: "", //主表模版ID
      // 筛选状态下拉数据
      statusdata: [
        {
          value: "0",
          label: "未报工",
        },
        {
          value: "1",
          label: "已报工",
        },
        {
          value: "2",
          label: "已完工",
        },
      ], //状态选择下拉数据
      // 组列表筛选条件
      queryVo: {
        teamName: '',  //班组名称
        classesName: '',  //班次名称
        jobNumber: "", //工号
        partsDrawingNumber: "", //部件图号
        componentDrawingNumber: '',  //零件图号
        productionStatus: "", //状态 任务状态(任务状态-0:未报工,1:已报工,2:已完工
      },
      declarantTime: [],  //报检日期开始 结束
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据 
      columns: [
        {
          label: "状态",
          align: "center",
          width: "100",
          slot: "productionStatus",
        },
        {
          label: "模式",
          width: "100",
          slot: "planMode",
          align: "center",
        },
        {
          label: "计划日期开始",
          width: "140",
          // sortable: true,
          prop: "planBeginDate",
          align: "center",
        },
        {
          label: "计划日期结束",
          width: "140",
          // sortable: true,
          prop: "planEndDate",
          align: "center",
        },
        {
          label: "产线",
          width: "100",
          prop: "lineName",
          align: "center",
        },
        {
          label: "班组",
          width: "100",
          prop: "teamName",
          align: "center",
        },
        {
          label: "班次",
          width: "100",
          prop: "classesName",
          align: "center",
        },
        {
          label: "落料单号",
          width: "110",
          prop: "blankingNo",
          align: "center",
        },
        {
          label: "计划数量",
          width: "110",
          // sortable: true,
          prop: "qty",
          align: "center",
        },
        {
          label: "完成数量",
          width: "100",
          prop: "finishQty",
          align: "center",
        },
        {
          label: "工号",
          width: "100",
          // sortable: true,
          prop: "jobNumber",
          align: "center",
        },
        {
          label: "部件图号",
          width: "120",
          prop: "partsDrawingNumber",
          align: "center",
        },
        {
          label: "部件名称",
          width: "120",
          prop: "partsDrawingName",
          align: "center",
        },
        {
          label: "零件图号",
          width: "120",
          prop: "componentDrawingNumber",
          align: "center",
        },
        {
          label: "零件名称",
          width: "150",
          prop: "componentDrawingName",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: "100px",
          fixed: "right",
          align: "center",
        },
      ],
      tableHeight:'',
      material_detail: [], //明细数据列表
      disabled: false, //按钮禁用
      loading: false,
      loading1: false,
      loading2: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
      // 检验标准明细分页参数
      isPagination2: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
    };
  },
  computed: {},
  watch: {
    filterText(val) {
      this.$refs.tree.filter(val);
    },
    checkDefault: {
      handler(newVal, oldVal) {
        if (newVal && this.treedata.length > 0) {
          this.$nextTick(() => {
            document.querySelector('.el-tree-node__content').click()
            //默认选中第一层级的第一个节点
            // document.querySelector('.el-tree-node__children .el-tree-node__content').click();
          })
        }
      },
      immediate: true,
    }
  },
  mounted() { 
    window.onresize = () => {
      return (() => {
        this.tableHeight = window.innerHeight - 200+'px'
      })()
    }
  },
  created() {
     this.tableHeight = window.innerHeight - 200+'px'
    this.get_formtemplates(); //获取产线列表下拉数据
    this.loadData(); //获取主页面数据

  },
  methods: {

    // 删除计划预览数据
    deletedata() {
      this.PlanPreview.forEach((item, index1) => {
        this.Partselection_data.forEach((item2, index) => {
          if (item.jobNumber == item2.jobNumber && item.partsDrawingNumber == item2.partsDrawingNumber && item.componentDrawingNumber == item2.componentDrawingNumber) {
            item2.planedRootsNum = Number(item2.planedRootsNum) - Number(item.qty)
            item2.daipainum = item2.rootsNum - item2.planedRootsNum
          }
        })
        this.Datatemplate_data.forEach((item1, index2) => {
          if (item.delid == item1.delid) {
            this.Datatemplate_data.splice(index2, this.PlanPreview.length)
          }
        })
      })
      this.$message({ type: "success", message: "删除成功!", });
    },
    // 点击新增预览数据
    addPartselection_data() {
      let numbers = this.handleRowClick_materdata.rootsNum - this.handleRowClick_materdata.planedRootsNum
      if (!this.handleRowClick_materdata.qty) {
        this.$message({ type: "error", message: "请输入本次排产量", }); return;
      }
      if (this.handleRowClick_materdata.qty < 1) {
        this.$message({ type: "error", message: "本次排产量不能小于1", }); return;
      }
      if (this.handleRowClick_materdata.qty > numbers) {
        this.$message({ type: "error", message: "本次排产量不能大于" + numbers }); return;
      }
      if (!this.handleRowClick_materdata.planBeginDate) {
        this.$message({ type: "error", message: "请选择计划开始时间" }); return;
      }
      if (!this.handleRowClick_materdata.planEndDate) {
        this.$message({ type: "error", message: "请选择计划结束时间" }); return;
      }
      if (this.handleRowClick_materdata.planBeginDate && this.handleRowClick_materdata.planEndDate) {
        if (this.get_date(this.handleRowClick_materdata.planBeginDate, this.handleRowClick_materdata.planEndDate)) {
          this.$message({ type: "error", message: this.get_date(this.handleRowClick_materdata.planBeginDate, this.handleRowClick_materdata.planEndDate) }); return;
        }
      }
      let datalist = {
        delid: util.generateuuid(),
        jobNumber: this.handleRowClick_materdata.jobNumber,
        partsDrawingNumber: this.handleRowClick_materdata.partsDrawingNumber,
        componentDrawingNumber: this.handleRowClick_materdata.componentDrawingNumber,
        planMode: this.planMode,
        qty: this.handleRowClick_materdata.qty,
        lineId: '',
        planBeginDate: util.datachange2(this.handleRowClick_materdata.planBeginDate),
        planEndDate: util.datachange2(this.handleRowClick_materdata.planEndDate),
      }
      this.Datatemplate_data.push(datalist)
      this.handleRowClick_materdata = {}
      this.$message({ type: "success", message: "新增成功!" });
      setTimeout(() => {
        this.get_getElbowComponent(this.handleNodedatas)
      }, 200);


    },

    // 对比日期
    get_date(datetime1, datetime2) {
      let date1 = new Date(datetime1);
      let date2 = new Date(datetime2);
      let [show, title] = [true, '']
      if (date1.getTime() < date2.getTime()) {
        title = ''
      } else if (date1.getTime() > date2.getTime()) {
        title = '开始日期不能大于结束日期,请重新选择！'
      } else {
        title = '开始日期不能与结束日期相同,请重新选择！'
      }
      return title
    },
    filterNode(value, data) {
      if (!value) return true;
      return data.label.indexOf(value) !== -1;
    },
    // 获取计划预览选中的数据
    handleSelectionChangedata(e) {
      this.PlanPreview = e
    },
    // 计划预览行选中事件
    handleRowClick_data(row, event, column) {
      this.$refs.Datatemplate_data.toggleRowSelection(row);
    },
    // 零件选择列表行点击事件
    handleRowClick_mater(row) {
      this.handleRowClick_materdata = row
      if (!row.isChecked) {
        this.Partselection_data.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
      }
    },

    // 部件选择点击事件
    handleNodeClick(data) {
      let datas = {}
      this.Partselection_data = []
      this.handleRowClick_materdata = {}
      if (data.monthly || data.jobNumber) {
        if (data.monthly) {
          datas = {
            jobNumber: data.children[0].jobNumber,
            partsDrawingNumber: data.children[0].partsDrawingNumber
          }
        } else if (data.jobNumber) {
          datas = {
            jobNumber: data.jobNumber,
            partsDrawingNumber: data.partsDrawingNumber,
            componentDrawingNumber: data.componentDrawingNumber
          }
        } else {
          datas = data
        }
      }
      // datas=data
      this.handleNodedatas = datas
      this.get_getElbowComponent(datas)
    },
    remoteMethod(query) {
      this.get_users(query);
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 检查报工弹窗 新增表单按钮
    Formaddition() { },
    // 选择筛选日期
    dateclick_change(e) {
      this.isPagination.pageNumber = 1
      if (e) {
        this.declarantTime = [util.datachange2(e[0]) + ' ' + '00:00:00', util.datachange2(e[1]) + ' ' + '23:59:59']
      } else {
        this.declarantTime = []
      }
      this.loadData()
    },
    // 弹窗取消
    cancellation() {
      (this.Dispatchingpersonnel = ""), //清空派工已选择的人员ID
        this.formtemplatesListdata = "";
      this.Datatemplate_data = [];
      this.Partselection_data = []
      this.treedata = []
      this.handleRowClick_materdata = {}
      this.handleRowClickdata = {}
      this.$refs.modal.handchange(false);
      this.$refs.modalpaigong.handchange(false);

    },
    // 弹窗确定
    saveclick(e) {
      if (e) {
        if (!this.Dispatchingpersonnel) {
          this.$message({ type: "error", message: "请选择人员！" });
          return;
        } else {
          this.disabled = true;
          let ids = [];
          this.selectData.forEach((item) => {
            ids.push(item.id);
          });
          let datas = [
            {
              id: ids.join(","),
              dispatchWorker: this.Dispatchingpersonnel,
            },
          ];
          this.$http
            .post(
              "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcDispatch",
              datas
            )
            .then((res) => {
              this.disabled = false;
              if (res.status != 500) {
                this.$message({ type: "success", message: "派工成功!" });
                this.cancellation();
                setTimeout(() => {
                  this.loadData();
                }, 500);
              }
            });
        }
      } else {
        if (!this.formtemplatesListdata) {
          this.$message({ type: "error", message: "请选择产线！" });
          return;
        }
        this.Datatemplate_data.forEach(item => {
          item.lineId = this.formtemplatesListdata
        })
        this.loading = true;
        this.disabled = true;
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/saveElbowClassPlan", this.Datatemplate_data).then((res) => {
          this.loading = false;
          this.disabled = false;
          if (res.status != 500) {
            this.$message.success({ message: "排产成功！" });
            this.cancellation();
            this.isPagination.pageNumber = 1
            setTimeout(() => {
              this.loadData();
            }, 500);
          }
        });
      }
    },
    // 主列表操作按钮  报工
    withdraw(scope, type) {
      this.handleRowClickdata = scope.row;
      if (type == 1) {
        this.get_formtemplates()
        this.$refs.modal.handchange(true);
      } else {
        this.$confirm('撤销后不可恢复，确定吗?', '温馨提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/revoke/" + scope.row.id).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
              this.$message.success({ message: '撤销成功!' });
              this.isPagination.pageNumber = 1
              this.material_detail = []
              setTimeout(() => {
                this.loadData()
              }, 500);
            }
          });
        }).catch(() => {

        });
      }

    },
    // 选择产线事件
    formtemplatesList_click(e) {

    },
    // 获取产线列表下拉数据
    get_formtemplates() {
      let data = {
        datalist: [{ name: "MomLineName", value: '弯管', Compare: 6, }],
        IsUsePagination: false,
      };
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgyjylinemanagementfromz_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        if (res.status == 200) {
          let arr = [];
          res.data.returnValue.result.forEach((item) => {
            arr.push({
              value: item.id,
              label: item.momLineName,
            });
          });
          this.formtemplatesList = arr;
        }
      });
    },
    // 查询弯管计划-左侧树形
    get_elbowClassPlan() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/getMonthlyPlan", {}).then((res) => {
        if (res.status == 200) {
          if (res.data.length > 0) {
            res.data.forEach((item) => {
              item.label = item.monthly + '月'
              item.children.forEach(item2 => {
                item2.label = item2.jobNumber + ' ' + item2.partsDrawingNumber
                item2.children.forEach(item3 => {
                  item3.label = item3.componentDrawingNumber
                })
              })
            });
            this.treedata = res.data;
          } else {
            this.treedata = []
          }
        }
      });
    },
    // 查询弯管计划排产数量-右侧列表
    get_getElbowComponent(datas) {
      this.loading1 = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/getElbowComponent", {
        jobNumber: datas.jobNumber || '',  //工号
        partsDrawingNumber: datas.partsDrawingNumber || '',  //部件图号
        componentDrawingNumber: datas.componentDrawingNumber || ''  //零件图号  可选
      }).then((res) => {
        this.loading1 = false
        if (res.status == 200) {
          if (res.data.length > 0) {
            res.data.forEach((item, index) => {
              item.qty = ''
              item.planBeginDate = ''
              item.planEndDate = ''
              item.id = index + 1
              item.daipainum = 0
            })
            if (this.Datatemplate_data.length > 0) {
              res.data.forEach((item, index) => {
                this.Datatemplate_data.forEach(item1 => {
                  if (item.jobNumber == item1.jobNumber && item.partsDrawingNumber == item1.partsDrawingNumber && item.componentDrawingNumber == item1.componentDrawingNumber) {
                    // item.rootsNum=item.rootsNum-item1.qty
                    item.planedRootsNum = Number(item.planedRootsNum) + Number(item1.qty)
                    item.daipainum = item.rootsNum - item.planedRootsNum
                  }
                  item.daipainum = item.rootsNum - item.planedRootsNum

                })
              })
            } else {
              res.data.forEach((item, index) => {
                item.daipainum = item.rootsNum - item.planedRootsNum
              })
            }
            this.Partselection_data = res.data
          } else {
            this.Partselection_data = []
          }

        } else {
          this.Partselection_data = []
        }
      });
    },
    // 获取库存明细数据
    get_queryQcGroupItemdetail() {
      this.loading = true;
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/ElbowComponent/stock/" + this.handleRowClickdata.id).then((res) => {
        this.loading = false;
        if (res.status == 200) {
          this.material_detail = res.data
        } else {
          this.material_detail = []
        }
      });
    },
    // 根据数据模版单条数据ID查询数据模版详情
    get_Data_template_detail(id) {
      this.loading = true;
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultById/" + id).then((res) => {
        this.loading = false;
        if (res.status == 200) {
          res.data.qcItemVoList.forEach((item) => {
            (item.itemValue2 = item.itemValue),
              (item.itemValue = item.itemValue
                ? item.itemValue.split(",")
                : []),
              (item.defaultValue = item.defaultValue
                ? item.defaultValue.split(",")
                : []);
            item.resultSetsNum = item.resultSetsNum;
            if (
              (item.qcType == 3 && item.moduleType == 1) ||
              (item.qcType == 3 && item.moduleType == 2) ||
              (item.qcType == 2 && item.moduleType == 2) ||
              (item.qcType == 1 && item.moduleType == 2) ||
              (item.qcType == 2 && item.moduleType == 1)
            ) {
              let resultSetsNum = [];
              for (let index = 0; index < item.resultSetsNum; index++) {
                resultSetsNum.push({ value: "" });
              }
              item.resultSetsNum = resultSetsNum;
            }
          });
          res.data.qcItemVoList.forEach((item) => {
            if (
              Array.isArray(item.defaultValue) &&
              Array.isArray(item.resultSetsNum)
            ) {
              item.defaultValue.forEach((it, in1) => {
                item.resultSetsNum.forEach((it2, in2) => {
                  if (in1 == in2) {
                    it2.value = it;
                  }
                });
              });
            }
            if (item.moduleType == 3 && item.itemValue.length > 0) {
              item.defaultValue = item.defaultValue[0];
            }
          });
          this.Datatemplate_data = res.data.qcItemVoList;
        } else {
          this.Datatemplate_data = [];
        }
      });
    },
    // 获取用户数据
    get_users(name) {
      let param = { pageIndex: 1, pageSize: 100, name: name };
      this.$http
        .get("/api/runtime/sys/v1.0/users?param=" + JSON.stringify(param))
        .then((res) => {
          if (res.status == 200) {
            res.data.data.forEach((item) => {
              (item.value = item.id),
                (item.label = item.code + '-' + item.name + "(" + item.sysOrgName + ")"),
                (item.sessionId = item.code);
            });
            this.personnelList = res.data.data;
          }
        });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1
      }
      this.queryVo = util.funtrim(this.queryVo);
      let datearr = []
      if (this.declarantTime.length > 0) {
        datearr = [{
          name: 'planBeginDate',
          value: this.declarantTime[0],
          Compare: 3
        }, {
          name: 'planEndDate',
          value: this.declarantTime[1],
          Compare: 5
        }]
      }
      let data = {
        datalist: [],
        IsUsePagination: true,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      if (datearr.length > 0) {
        data.datalist = datearr
      }
      for (var i in this.queryVo) {
        if (Array.isArray(this.queryVo[i])) {
          if (this.queryVo[i].length > 0) {
            data.datalist.push({
              name: i,
              value: Array.isArray(this.queryVo[i])
                ? this.queryVo[i].join(",")
                : this.queryVo[i],
              Compare: i == "jobNumber" || i == "partsDrawingNumber" || i == "teamName" || i == "classesName" || i == "componentDrawingNumber" ? 6 : 0,
            });
          }
        } else {
          if (this.queryVo[i]) {
            data.datalist.push({
              name: i,
              value: this.queryVo[i],
              Compare: i == "jobNumber" || i == "partsDrawingNumber" || i == "teamName" || i == "classesName" || i == "componentDrawingNumber" ? 6 : 0,
            });
          }
        }
      }
      this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/elbowclassplanpage_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.handleRowClickdata = {}; //清空行点击事件的数据
          (this.material_detail = []), //清空明细数据
            this.tableData = res.data.returnValue.result;
          this.isPagination.total = res.data.returnValue.pagination.totalCount;
        } else {
          this.tableData = [];
        }
      });
    },

    // 整圈排产
    inspectclick(e) {
      if (e == 1) {
        this.planMode = 1
        this.get_elbowClassPlan(); //查询弯管计划-左侧树形
        this.get_formtemplates()
        this.$refs.modal.handchange(true);
      } else {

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
      this.get_queryQcGroupItemdetail();
    },
    // 详情分页条数
    sizePageSize(e) {
      this.isPagination2.pageSize = e;
      this.get_queryQcGroupItemdetail();
    },
    // 详情分页点击
    currentnumber(e) {
      this.isPagination2.pageNumber = e;
      this.get_queryQcGroupItemdetail();
    },
    // 重置主列表筛选条件
    resetForm() {
      this.declarantTime = [],
        this.datevalue = ""
      this.queryVo = util.resetForm(this.queryVo)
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
  ::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 10px 15px;
}
.el-tree--highlight-current .el-tree-node.is-current>.el-tree-node__content {
  color: #000;
  background-color: var(--Qcolor);
}

.Componentselection_title {
  padding: 10px 0;
  font-size: 16px;
  font-weight: 600;
  width: 100%;
  border-bottom: 1px solid #cfcdcd;
}

.Componentselection {
  width: 16%;
  border-right: 1px solid #cfcdcd;
  /* height: 34vh; */
  /* overflow: auto; */
}

.Partselection {
  overflow: auto;
  width: 84%;
  /* height: 300px; */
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
  padding-top: 10px;
  padding-bottom: 0;
}

.header_view>div {
  margin-right: 20px;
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

</style>