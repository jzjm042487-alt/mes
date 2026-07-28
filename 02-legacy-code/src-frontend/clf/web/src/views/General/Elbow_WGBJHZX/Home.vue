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
            <h4>弯管班计划执行</h4>
          </div>
          <div class="fx fx-group">
            <el-button size="mini" :disabled="selectData.length == 0" @click="inspectclick(1)">计划报工</el-button>
            <el-button size="mini" @click="inspectclick(2)">无计划报工</el-button>
          </div>
        </div>
        <!-- 表格主体  -->
        <div class="table-body fx-fill">
          <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="checkbox" :columns="columns" ref="multipleTable" height="40vh" :table-data="tableData"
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
    <modals ref="modal" :modal_title="statustitle" :disabled="disabled" save_title="报 工" @cancellation="cancellation"
      top="4vh" modal_width="90%" @save="saveclick(1)">
      <el-form size="small" label-width="80px">
        <div :style="{height: tableHeight, 'overflow': 'auto'}" v-loading="loading"
          element-loading-text="加载中...">
          <div class="flex" style="width: 100%;justify-content: space-between;" v-if="statustitle != '无计划报工'">
            <div class="bujian_header" style="border-top: none;border-bottom: none;margin-bottom: 0;padding: 0;">
              <div>工号：{{ handleRowClickdata.jobNumber || '-' }}</div>
              <div>部件图号：{{ handleRowClickdata.partsDrawingNumber || '-' }}</div>
              <div>零件图号：{{ handleRowClickdata.componentDrawingNumber || '-' }}</div>
              <div>零件名称：{{ handleRowClickdata.componentDrawingName || '-' }}</div>
              <div>派工量：{{ handleRowClickdata.qty || '-' }}</div>
              <div>完成量：{{ handleRowClickdata.finishQty || '-' }}</div>

            </div>
          </div>
          <div v-if="statustitle == '计划报工'">
            <div class="flex" v-if="handleRowClickdata.elbowContent">弯管详情：<div style="width:94%">
                {{ handleRowClickdata.elbowContent || '-' }}</div>
            </div>
          </div>

          <div class="flex" style="
                width: 100%;
                justify-content: space-between;
                border-bottom: 1px solid #cfcdcd;
                align-items: center;">
          </div>
          <!-- 扫码上料  人员匹配  报工记录 -->
          <div class="flex" style="justify-content: space-between;">
            <div class="Componentselection">
              <div class="Componentselection_title">扫码上料</div>
              <div class="bujian_headers" style="border-top: none; border-bottom: none; margin-bottom: 0;">
                <div style="padding-right: 0">
                  管圈条码：<span style="color: red">*</span>
                </div>
                <el-select style="width: 300px" filterable remote reserve-keyword :remote-method="remoteMethod"
                  @change="formtemplatesList_click" v-model="formtemplatesListdata" size="mini" placeholder="条码选择">
                  <el-option v-for="(item, index) in formtemplatesList" :key="index" :label="item.label"
                    :value="item.value">
                  </el-option>
                </el-select>
              </div>
              <div class="flex titlecenter">
                <div v-if="statustitle == '无计划报工'">工号：{{ Feedingdetail.momJobNumber || '-' }}</div>
                <div>部件图号：{{ Feedingdetail.momComponentDrawingNo || '-' }}</div>
                <div v-if="statustitle == '无计划报工'">零件图号：{{ Feedingdetail.momPartDrawingNumber || '-' }}</div>
                <div>机焊时间：{{ Feedingdetail.momCreateEditCreatedOn || '-' }}</div>
                <div>机焊报工人员：{{ Feedingdetail.reportingWorkers || '-' }}</div>
                <div v-if="statustitle == '无计划报工'">弯管信息：{{ Feedingdetail.bendRegionJson || '-' }}</div>
                <div>连续管段：{{ Feedingdetail.momNos || '-' }}</div>
                <div v-if="Feedingdetail.lineEdgeLibraryInfo">
                  下料长度：{{ Feedingdetail.lineEdgeLibraryInfo.cuttingLength || '-' }}
                </div>
                <div v-if="Feedingdetail.lineEdgeLibraryInfo">
                  弯头数：{{ Feedingdetail.lineEdgeLibraryInfo.numberOfBends || '-' }}
                </div>
                <div v-if="Feedingdetail.lineEdgeLibraryInfo">规格：{{ Feedingdetail.lineEdgeLibraryInfo.spec || '-' }}</div>
                <div v-if="Feedingdetail.lineEdgeLibraryInfo">材质：{{ Feedingdetail.lineEdgeLibraryInfo.material || '-' }}
                </div>
              </div>
              <!-- 上料情况 -->
              <div class="Componentselection_title" style="border-top: 1px solid #cfcdcd;"><span>上料情况</span></div>
              <div>
                <div>
                  <el-table :data="Datatemplate_data" highlight-current-row border :header-cell-style="tableHeaderColor"
                    :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                    <el-table-column align="center" type="index" label="序号" width="50">
                    </el-table-column>
                    <el-table-column align="center" prop="momPartDrawingNumber" label="零件图号">
                    </el-table-column>
                    <el-table-column align="center" prop="momNumber" label="需求量">
                    </el-table-column>
                    <el-table-column align="center" width="120" prop="momTubeCoilTopCode" label="管圈条码">
                    </el-table-column>
                    <el-table-column align="center" prop="action" label="操作">
                      <template slot-scope="scope">
                        <el-button size="mini" @click="detaildata(scope)">删除</el-button>
                      </template>
                    </el-table-column>
                  </el-table>
                </div>
              </div>
            </div>
            <div class="Componentselection" style="width: 24%;">
              <div class="Componentselection_title flex"
                style="justify-content: space-between;width: 100%;padding: 8px 0;align-items: center;">
                <span style="padding-left: 5px;">小组选择</span>
                <el-select style="width: 70%" :disabled="Datatemplate_data.length == 0" @change="group_change"
                  v-model="groupid" size="mini" placeholder="小组选择">
                  <el-option v-for="(item, index) in groupdata" :key="index" :label="item.teamName" :value="item.teamId">
                  </el-option>
                </el-select>
                <!-- <el-button type="danger" :disabled="Datatemplate_data.length==0" @click="adduser" style="margin-right: 5px;" size="mini">新增</el-button> -->
              </div>
              <div class="flex userlist_data" style="padding-top: 10px;font-weight:600">
                <div>序号</div>
                <div>姓名</div>
                <div>完成数</div>
                <div>操作</div>
              </div>
              <div style="height: 345px;overflow: auto;" v-if="userlist_data.length > 0">
                <div class="flex userlist_data" style="font-size:13px" v-for="(item, index) in userlist_data"
                  :key="index">
                  <div>{{ index + 1 }}</div>
                  <div>{{ item.momUserName }}</div>
                  <div>{{ item.reportNum }}</div>
                  <div> <el-button size="mini" @click="userdelete(index)">删除</el-button></div>
                </div>
              </div>
              <div v-else style="padding: 100px 0;font-size: 14px;color: #999;text-align: center;">暂无报工人员数据</div>
            </div>
            <div class="Partselection">
              <div class="Componentselection_title flex"
                style="justify-content: space-between;width: 100%;align-items: center;">
                <span style="padding-left: 5px;">报工记录</span>
              </div>
              <div class="">
                <el-table :data="Partselection_data" :border="true" ref="ELTABLE1" :header-cell-style="tableHeaderColor"
                  header-row-class-name="table-title" stripe>
                  <!-- @row-click="handleRowClick_mater" -->
                  <!-- <el-table-column   width="50"  label="选择" align="center" >
                      <template slot-scope="{ row }">
                        <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
                      </template>
                    </el-table-column> -->
                  <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                  <el-table-column align="center" width="90" label="批次号" prop="batchNo" resizable>
                    <template slot-scope="{row}">
                      <div>
                        {{ row.batchNo == 'null' ? '-' : row.batchNo }}
                      </div>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" width="90" label="数量" prop="reportQty" resizable></el-table-column>
                  <el-table-column align="center" width="165" label="报工时间" prop="reportDate"
                    resizable></el-table-column>
                  <el-table-column align="center" label="报工详情" prop="detail" resizable></el-table-column>
                </el-table>
              </div>
            </div>
          </div>
        </div>
      </el-form>
    </modals>
    <!-- 选择报工人员弹窗 -->
    <modals ref="modalpaigong" modal_title="选择报工人员" :disabled="disabled" save_title="确 定"
      @cancellation="cancellation(2)" top="4vh" modal_width="60%" @save="saveclick(2)">
      <el-form size="small" label-width="80px">
        <div style="margin: auto;width: 100%;display: flex;align-items: center;justify-content: center;">
          <div>
            <el-transfer style="margin: auto;" filterable :filter-method="filterMethod" :titles="['未选', '已选']"
              filter-placeholder="输入班组/姓名搜索" v-model="generateData_value" :data="generateData">
            </el-transfer>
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
    modals,
    VTable,
  },
  data() {
    return {
      groupid: '',   //人员小组选择的ID
      groupdata: [],  //小组选择数据
      teamClassesId: '',  //班组ID
      statustitle: '',   //1计划报工   2无计划报工
      generateData: [],    //报工人员数据
      userdata: [],
      generateData_value: [],  //已选的报工人员数据
      filterMethod(query, item) {
        return item.label.indexOf(query) > -1;
      },

      userlist_data: [],    //已经选择好的人员数据
      Partselection_data: [],   //零件选择列表
      Feedingdetail: { lineEdgeLibraryInfo: {} },   //上料详情
      formtemplatesListdata: "", //数据模版选择的ID
      sessionId: "", //系统当前用户ID
      personnelselection: [], //报工弹窗已选人员数据
      formtemplatesList: [], //表单模版下拉数据
      personnelList: [], //选择人员下拉数据
      Datatemplate_data: [],
      datevalue: "", //选择日期的值
      Dispatchingpersonnel: "", //派工选择的人员ID
      handleRowClickdata: {}, //主列表行点击数据
      uodateid: "", //修改的时候查询的ID
      qcStandardName: [],
      id: "", //修改的ID
      selection: [], //检验标准列表默认选中的数据
      templateSelectionindex: "0", //检验标准下标 项次根据index根据显示对应的二维数组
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
          width: "90",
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
          width: "130",
          // sortable: true,
          prop: "planBeginDate",
          align: "center",
        },
        {
          label: "计划日期结束",
          width: "130",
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
          width: "100",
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
          label: "待完成数",
          width: "100",
          prop: "completed",
          align: "center",
        },
        {
          label: "工号",
          width: "110",
          // sortable: true,
          prop: "jobNumber",
          align: "center",
        },
        {
          label: "项目名称",
          width: "120",
          prop: "projectName",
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
          width: "120",
          prop: "componentDrawingName",
          align: "center",
        },
        // {
        //   label: "操作",
        //   slot: "action",
        //   width: "100px",
        //   fixed: "right",
        //   align: "center",
        // },
      ],
      tableHeight:'',
      material_detail: [], //明细数据列表
      disabled: false, //按钮禁用
      loading: false,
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
    this.loadData(); //获取主页面数据
  },
  methods: {
    // 条码搜索事件
    remoteMethod(e) {
      if (e) {
        this.get_Pipering_data(e)
      }

    },
    // 人员小组选择事件 调用获取小组下的人员方法
    group_change(e) {
      this.get_personneldata(e)
      this.groupdata.forEach(item => {
        if (e == item.teamId) {
          this.teamClassesId = item.teamClassesId
        }
      })
    },
    // 删除已选在小组的用户
    userdelete(index) {
      if (this.userlist_data.length == 1) {
        this.$message({ type: "error", message: "至少保留一条数据!" }); return
      }
      this.userlist_data.splice(index, 1)
      let nums = this.distributeScores(this.Datatemplate_data.length, this.userlist_data.length)
      this.userlist_data.forEach((item, index) => { item.reportNum = nums[index] })
    },
    // 删除已扫码上料的数据
    detaildata(scope) {
      if (this.Datatemplate_data.length == 1) {
        this.$message({ type: "error", message: "至少保留一条数据!" }); return
      }
      this.Datatemplate_data.splice(scope.$index, 1)
      let nums = this.distributeScores(this.Datatemplate_data.length, this.userlist_data.length)
      this.userlist_data.forEach((item, index) => { item.reportNum = nums[index] })
    },
    //计算平均分方法 100  人员数组的长度
    average(total, pageid) {
      if (pageid > total) {
        return false;
      }
      let parr = new Array();
      if (Math.floor(total / pageid) === total / pageid) { //整除
        for (let i = 0; i < pageid; i++) {
          parr.push(total / pageid);
        }
      } else { //非整除
        let y = 0;
        for (let i = 0; i < pageid; i++) {
          let psize = Math.floor(total / pageid);
          y += psize;
          parr.push(psize);
        }
        if (y < total) {
          let last = total - y;
          for (let i = 0; i < last; i++) {
            parr[i]++;
          }
        }
      }

      return parr;
    },
    distributeScores(totalScore, numberOfPeople) {
      // 计算平均分
      let averageScore = totalScore / numberOfPeople;
      averageScore = averageScore.toFixed(2)
      // 分配平均分给每个人
      const distributedScores = Array(numberOfPeople).fill(averageScore);
      // 计算剩余的分数
      let remainingScore = totalScore - (averageScore * numberOfPeople);
      remainingScore = remainingScore.toFixed(2)
      // 将剩余的分数加到第一个人的得分上
      distributedScores[0] = Number(distributedScores[0]) + Number(remainingScore);
      distributedScores[0] = distributedScores[0].toFixed(2)
      return distributedScores;
    },
    // 计算平均分方法 num1上料情况数据条数  num2人员个数
    Averagescore(num1, num2) {
      let number = num1;
      let count = num2; // 假设有5个变量需要赋值
      let variables = new Array(count).fill(0);
      let quotient = Math.floor(number / count);
      let remainder = number % count;
      for (let i = 0; i < count; i++) {
        variables[i] = quotient;
      }
      for (let i = 0; i < remainder; i++) {
        variables[i] += 1;
      }
      return variables
    },
    // 点击新增用户
    adduser() {
      this.$refs.modalpaigong.handchange(true);
      setTimeout(() => {
        if (this.userlist_data.length > 0) {
          let arr = []
          this.userlist_data.forEach(item => {
            arr.push(item.reportWorkerId)
          })
          this.generateData_value = arr
        }
      }, 200);
    },
    // 零件选择列表行点击事件
    handleRowClick_mater(row) {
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
    cancellation(e) {
      if (e == 2) {
        this.$refs.modalpaigong.handchange(false);
        this.generateData_value = []
      } else {
        this.Dispatchingpersonnel = "", //清空派工已选择的人员ID
        this.personnelselection = [];
        this.formtemplatesList = [];
        this.userlist_data = [];
        this.userdata = [];
        this.formtemplatesListdata = "";
        this.Datatemplate_data = [];
        this.Partselection_data = [];
        this.Feedingdetail = {}
        this.$refs.modal.handchange(false);
        this.groupid = ''
        this.groupdata = []
      }
    },
    // 弹窗确定
    saveclick(e) {
      if (e == 1) {
        if (this.Datatemplate_data.length == 0) {
          this.$message({ type: "error", message: "请先选择管圈条码！" }); return
        }
        if (this.groupid == '') {
          this.$message({ type: "error", message: "请选择小组" }); return
        }
        if (this.userlist_data.length == 0) {
          this.$message({ type: "error", message: "当前小组下暂无人员" }); return
        }
        this.disabled = true;
        this.loading = true
        let [xbkIds, reportWorkers] = [[], []];
        this.Datatemplate_data.forEach((item) => {
          xbkIds.push(item.id);
        });
        this.userlist_data.forEach(item => {
          if (item.reportNum > 0) {
            reportWorkers.push({
              teamId: this.teamClassesId,
              reportWorkerId: item.reportWorkerId,
              reportNum: item.reportNum
            })
          }
        });
        let datas = {}
        let url = ''
        if (this.statustitle == '无计划报工') {
          url = '/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/nonePlan/report'
          datas = {
            reportWorkers: reportWorkers,
            xbkIds: xbkIds,
          };
        } else {
          url = '/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/report'
          datas = {
            elbowClassPlanId: this.handleRowClickdata.id,
            xbkIds: xbkIds,
            reportWorkers: reportWorkers
          };
        }

        this.$http.post(url, datas).then((res) => {
          this.disabled = false;
          this.loading = false
          if (res.status != 500) {
            this.$message({ type: "success", message: "报工成功!" });
            this.cancellation();
            this.handleRowClickdata = {}
            setTimeout(() => {
              this.loadData();
            }, 300);
          }
        });

      } else {
        if (this.generateData_value.length == 0) {
          this.$message({ type: "error", message: "请先选中人员移动到右侧！" });
          return;
        }
        let arr = []
        this.generateData_value.forEach(item1 => {
          this.userdata.forEach(item2 => {
            if (item1 == item2.id) {
              arr.push({
                reportWorkerId: item2.momEmployeeID.momEmployeeID,
                teamId: item2.parentID,
                reportNum: '',
                momUserName: item2.momUserName
              })
            }
          })
        })
        let nums = this.distributeScores(this.Datatemplate_data.length, arr.length)
        arr.forEach((item, index) => {
          item.reportNum = nums[index]
        })
        this.userlist_data = arr
        this.cancellation(2)
      }
    },

    // 下拉选择数据模版
    formtemplatesList_click(e) {
      for (let index = 0; index < this.Datatemplate_data.length; index++) {
        if (this.Datatemplate_data[index].momTubeCoilTopCode == e) {
          this.$message({ type: "error", message: e + "管圈条码以上料，请重新选择！" }); return
        }
      }
      this.get_Data_template_detail(e);
    },
    // 获取管圈条码下拉数据
    get_Pipering_data(e) {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/lineEdgeLibrary/scanCodes", {
        momJobNumber: this.statustitle == '无计划报工' ? '' : this.handleRowClickdata.jobNumber,
        momPartDrawingNumber: this.statustitle == '无计划报工' ? '' : this.handleRowClickdata.partsDrawingNumber, //部件图号
        momComponentDrawingNo: this.statustitle == '无计划报工' ? '' : this.handleRowClickdata.componentDrawingNumber,  //零件图号
        nonePlan: this.statustitle == '无计划报工' ? true : false,
        momTubeCoilTopCode: e || '',
        "pagination": {
          "pageSize": 1,
          "pageIndex": 10
        }
      }).then((res) => {
        if (res.status == 200) {
          let [arr] = [[]];
          if (res.data.lineEdgeLibraries.length > 0) {
            res.data.lineEdgeLibraries.forEach((item) => {
              arr.push({
                value: item.momTubeCoilTopCode,
                label: item.momTubeCoilTopCode + '-' + item.momTubeCoilTailCode,
              });
            });
            const uniqueArr = [...new Set(arr.map(JSON.stringify))].map(JSON.parse);
            this.formtemplatesList = uniqueArr;
          } else {
            this.formtemplatesList = []
          }
        }
      });
    },
    // 查询报工记录数据
    get_reportRecord() {
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/reportRecord/" + this.handleRowClickdata.id).then((res) => {
        if (res.status == 200) {
          if (res.data.length > 0) {
            res.data.forEach(item => {
              item.reportDate = util.datachange(item.reportDate)
            })
            this.Partselection_data = res.data
          } else {
            this.Partselection_data = []
          }
        }
      });
    },

    // 获取质检明细数据
    get_queryQcGroupItemdetail() {
      this.loading = true;
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/ElbowComponent/stock/" + this.handleRowClickdata.id).then((res) => {
        this.loading = false;
        if (res.status == 200) {
          this.material_detail = res.data
        }
      });
    },
    // 根据选择的管圈id扫码查询库存详情
    get_Data_template_detail(id) {
      this.loading = true;
      let url = this.statustitle == '无计划报工' ? '/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/nonePlan/scanCode' : '/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/lineEdgeLibrary/scanCode/' + this.handleRowClickdata.id
      this.$http.get(url + '/' + id).then((res) => {
        this.loading = false;
        if (res.status == 200) {
          res.data.momCreateEditCreatedOn = util.datachange(res.data.momCreateEditCreatedOn)
          if (res.data.bendRegionJson) {
            res.data.bendRegionJson = JSON.parse(res.data.bendRegionJson)
          }
          this.Feedingdetail = res.data
          let arr = []
          arr.push(res.data)
          this.Datatemplate_data = this.Datatemplate_data.concat(arr)
          if (this.Datatemplate_data.length == 1) {
            if (this.groupdata.length > 0) {
              this.groupid = this.groupdata[0].teamId
            }
            this.get_personneldata(this.groupid)
          }
          let nums = this.distributeScores(this.Datatemplate_data.length, this.userlist_data.length)
          this.userlist_data.forEach((item, index) => { item.reportNum = nums[index] })
        }
      });
    },
    //获取当前用户数据
    get_currentuser() {
      this.$http.get("/api/runtime/sys/v1.0/websession").then((res) => {
        if (res.status == 200) {
          this.sessionId = res.data.sessionId;
        }
      });
    },
    // 获取小组数据
    get_group() {
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/user/team").then((res) => {
        if (res.status == 200) {
          this.groupdata = res.data;
          if (res.data.length > 0) {
            this.teamClassesId = res.data[0].teamClassesId
          }
        }
      });
    },
    // 根据小组ID获取人员数据
    get_personneldata(teamId) {
      let data = {
        datalist: [{ name: 'ParentID', value: teamId }],
        IsUsePagination: false
      };
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomglhqybzxzglrylist_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        if (res.status == 200) {
          if (res.data.returnValue.result.length > 0) {
            let arr = []
            res.data.returnValue.result.forEach(item => {
              arr.push({
                reportWorkerId: item.momEmployeeId.momEmployeeId,
                teamId: '',
                reportNum: '',
                momUserName: item.momEmployeeId.momEmployeeId_Name
              })
            })
            let nums = this.distributeScores(this.Datatemplate_data.length, arr.length)
            arr.forEach((item, index) => { item.reportNum = nums[index] })
            this.userlist_data = arr
          }
        } else {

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
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/elbowclassplanpage_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.handleRowClickdata = {}; //清空行点击事件的数据
          (this.material_detail = []) //清空明细数据
          if (res.data.returnValue.result.length > 0) {
            res.data.returnValue.result.forEach(item => {
              item.completed = Number(item.qty) - Number(item.finishQty)
            })
          }
          this.tableData = res.data.returnValue.result;
          this.isPagination.total = res.data.returnValue.pagination.totalCount;
        } else {
          this.tableData = [];
        }
      });
    },

    // 无条码   无计划
    inspectclick(e) {
      this.get_group();
      if (e == 1) {
        let ids = [];
        for (let index = 0; index < this.selectData.length; index++) {
          if (this.selectData[index].taskStatus == 2) {
            this.$message({
              type: "error",
              message: "当前数据已完工，请重新选择！",
            });
            return;
          }
          ids.push(this.selectData[index].id);
        }
        this.statustitle = '计划报工'
        this.get_Pipering_data(); //获取管圈下拉数据
        this.get_reportRecord();   //获取报工记录数据
        this.$refs.modal.handchange(true);

      } else {
        this.statustitle = '无计划报工'
        this.get_Pipering_data(); //获取管圈下拉数据
        this.$refs.modal.handchange(true);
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
      if (row.elbowContent) {
        row.elbowContent = JSON.parse(row.elbowContent)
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
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e;
    },
  },
};
</script>

<style scoped>
::v-deep .el-dialog__body {
    padding: 10px 15px!important;
}
.titlecenter>div {
  padding-bottom: 10px;
  padding-right: 20px;
}

.titlecenter {
  flex-wrap: wrap;
}

:deep(.el-transfer-panel) {
  /* height: 400px; 穿梭框高度 */
  width: 300px;
}

:deep(.el-transfer-panel__list.is-filterable) {
  height: 400px;
  /* 穿梭框列表高度 */
}

:deep(.el-transfer-panel__body) {
  height: 400px;
  /* 穿梭框视图层高度 */
}


.userlist_data>div:nth-child(1) {
  width: 20%;
}

.userlist_data>div:nth-child(2) {
  width: 33%;
}

.userlist_data>div:nth-child(3) {
  width: 27%;
}

.userlist_data>div:nth-child(4) {
  width: 20%;
}

.userlist_data {
  width: 96%;
  margin: auto;
  padding: 5px 0;
  font-size: 14px;
  border-bottom: 1px solid #e7e4e4;
  display: flex;
  align-items: center;
  justify-content: center;
}

.Componentselection_title {
  padding: 10px 0;
  font-size: 16px;
  font-weight: 600;
  width: 100%;
  border-bottom: 1px solid #cfcdcd;
}

.Componentselection {
  width: 40%;
  border-right: 1px solid #cfcdcd;
  height: 70vh;
  overflow: auto;
}

.Partselection {
  overflow: auto;
  height: 70vh;
  width: 40%;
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
  padding-right: 30px;
  padding-bottom: 15px;
}

.bujian_headers {
  padding: 15px 0;
  border-bottom: 1px solid #cfcdcd;
  border-top: 1px solid #cfcdcd;
  width: 100%;
  display: flex;
  justify-content: flex-start;
  margin-bottom: 15px;
}

.bujian_header {
  padding: 15px 0;
  border-bottom: 1px solid #cfcdcd;
  border-top: 1px solid #cfcdcd;
  width: 100%;
  display: flex;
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