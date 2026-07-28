<template>
  <div>
    <!-- 搜索栏-->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%;">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              工号：
              <el-input style="width: 140px" v-model="queryVo.jobnumber" clearable @keyup.enter.native="loadData(1)"
                placeholder="工号" size="mini"></el-input>
            </div>
            <div>
              部件图号：
              <el-input style="width: 140px" v-model="queryVo.partsdrawingnumber" clearable
                @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
            </div>
            <div>
              零件图号：
              <el-input style="width: 140px" v-model="queryVo.componentdrawingnumber" clearable
                @keyup.enter.native="loadData(1)" placeholder="零件图号" size="mini"></el-input>
            </div>
              <div>
              工序序号：
              <el-input style="width: 140px" v-model="queryVo.processserialnumber" clearable @keyup.enter.native="loadData(1)"
                placeholder="工序序号" size="mini"></el-input>
            </div>
            <div>
              工序名称：
              <el-input style="width: 140px" v-model="queryVo.processname" clearable @keyup.enter.native="loadData(1)"
                placeholder="工序名称" size="mini"></el-input>
            </div>
            <!-- <div>计划年度：
              <el-date-picker style="width:140px" v-model="queryVo.planyear" @change="loadData(1)" type="year"
                placeholder="选择年">
              </el-date-picker>

            </div>
            <div>计划月度：
              <el-select style="width:200px" multiple v-model="queryVo.planmonth" @change="loadData(1)" filterable
                clearable size="mini" placeholder="项目计划月度">
                <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                  :value="item.id"></el-option>
              </el-select>
            </div> -->
            <div>任务状态： 
                <el-select style="width:140px"  v-model="queryVo.productionstatus" @change="loadData(1)" filterable clearable size="mini" placeholder="任务状态">
                  <el-option  label="未开工" value="0"></el-option>
                  <el-option  label="执行中" value="1"></el-option>
                  <el-option  label="已完工" value="2"></el-option>
                   <el-option  label="已报检" value="3"></el-option>
                  <el-option  label="关闭" value="4"></el-option>
                  <el-option  label="已暂停" value="11"></el-option>
                  <el-option  label="结束" value="12"></el-option>
                </el-select>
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
          <h4>106完工报检</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" :disabled="selectData.length != 1" @click="inspectclick(1)">撤回</el-button>
          <el-button size="small" :disabled="selectData.length != 1" @click="inspectclick(3)">报检</el-button>
        </div>
      </div>
      <!-- 表格主体-->
      <div class="table-body fx-fill">
        <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="selection" :columns="columns"
          ref="multipleTable" height="35vh" :table-data="tableData" @handleRowClick="handleRowClick"
          :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange">
          <!-- 0: 未开工,1: 执行中,2: 已完工,11: 已暂停,4: 关闭,12: 结束, -->
          <template slot="productionstatus" slot-scope="{ row }">
            <span v-if="row.productionstatus == '0'">未开工</span>
            <span v-if="row.productionstatus == '1'">执行中</span>
            <span v-if="row.productionstatus == '2'">已完工</span>
            <span v-if="row.productionstatus == '3'">已报检</span>
            <span v-if="row.productionstatus == '4'">关闭</span>
            <span v-if="row.productionstatus == '11'">已暂停</span>
            <span v-if="row.productionstatus == '12'">结束</span>
          </template>
          <template slot="qcTaskStatus" slot-scope="{ row }">
            <el-tag size="mini" v-if="row.qcTaskStatus == '0' || row.qcTaskStatus == null" type="danger" effect="dark">未检查</el-tag>
            <el-tag size="mini" v-if="row.qcTaskStatus == '1'" type="" effect="dark">待出报告</el-tag>
            <el-tag size="mini" v-if="row.qcTaskStatus == '2'" type="success" effect="dark">任务完成</el-tag>
          </template>
          <template slot="specification" slot-scope="{ row }">
            <span>{{ row.specification.length == 1 ? '-' : row.specification }}</span>
          </template>
        </VTable>
      </div>
    </div>
    <!-- 报工记录 -->
    <div style="padding-bottom: 20px; width: 98%; margin: auto">
      <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-bill">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>驳回记录</h4>
        </div>
      </div>
      <div class="" v-loading="loading" element-loading-text="加载中...">
        <el-table :data="ReasonforrejectionList" :border="true" @row-click="handleRowClick_mater" height="30vh"
          ref="ELTABLE1" :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
          <el-table-column align="center" type="index" width="55" label="序号"></el-table-column>
          <el-table-column align="center" label="驳回次数" width="140" prop="inspectionTime" resizable></el-table-column>
          <el-table-column align="center" label="驳回原因" prop="rejectReason" resizable>
            <template slot-scope="{row}">{{ row.rejectReason || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="驳回时间" show-overflow-tooltip prop="create_date"
            resizable></el-table-column>
          <el-table-column align="center" label="是否撤回" width="140" prop="momiswithdraw" resizable>
            <template slot-scope="{row}">
              <el-tag v-if="row.momiswithdraw == '0' || row.momiswithdraw == null" type="danger"
                effect="dark">否</el-tag>
              <el-tag v-if="row.momiswithdraw == '1'" type="success" effect="dark">是</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="驳回图片" prop="attachmentId" resizable>
            <template slot-scope="{row}">
              <div class="flex" style="justify-content: center;">
                <!-- <div style="margin-right: 10px;"><el-button type="danger" v-if='row.show==true' :disabled="row.momiswithdraw == '1'" size="mini"
                  @click.stop="Reasonforrejec_images(row, 1)">撤回</el-button></div> -->
                <div v-if="row.srcList.length > 0" style="display: flex;">
                  <div v-for="(items, indexs) in row.srcList" :key="indexs"
                    style="position: relative;display: flex;align-items: center;">
                    <el-image style="width: 50px; height: 60px;display: flex;margin-right: 10px;" :src="items"
                      :preview-src-list="row.srcList">
                    </el-image>
                  </div>
                </div>
              </div>
              <!-- <el-button type="danger" :disabled="!row.attachmentId" size="mini"
                @click.stop="Reasonforrejec_images(row, 2)">预览</el-button> -->
            </template>
          </el-table-column>

        </el-table>
      </div>
    </div>
    
    <!-- 报工记录 -->
    <div style="padding-bottom: 20px; width: 98%; margin: auto">
      <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-bill">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>报工记录</h4>
        </div>
      </div>
      <div class="" v-loading="loading" element-loading-text="加载中...">
        <el-table :data="material_detail" :border="true" @row-click="handleRowClick_mater" height="30vh" ref="ELTABLE2"
          :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
          <!-- <el-table-column    width="50"  label="选择" align="center" >
              <template slot-scope="{ row }">
                <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
              </template>
            </el-table-column> -->
          <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
          <el-table-column align="center" label="报工时间" prop="momendtime" resizable></el-table-column>
          <el-table-column align="center" label="报工人" prop="momusername" resizable></el-table-column>
          <el-table-column align="center" label="报工工时" prop="momby10" resizable>
          </el-table-column>
          <!-- <el-table-column align="center" label="操作"  prop="" width="200" resizable>
              <template slot-scope="{row}">
                <el-button size="small" @click="Reporting_change(row,1)">编辑</el-button>
                <el-button size="small" style="background-color: #f56c6c;border-color: #f56c6c;" @click="Reporting_change(row,2)">撤回</el-button>
              </template>
            </el-table-column> -->
        </el-table>

      </div>
    </div>
    </div>
    <!-- 图片预览弹窗 -->
    <el-dialog title="预览" top="4vh" center :visible.sync="image_Preview" width="80%" :close-on-click-modal="true"
      :show-close="false">
      <el-image style="width: auto; height: auto" :src="imgUrl" :preview-src-list="srcList">
      </el-image>
    </el-dialog>
    <!-- 撤回弹窗 -->
    <el-dialog title="撤回" top="10vh" center :visible.sync="withdrawpopup" width="40%" :close-on-click-modal="false"
      :show-close="false">
      <div>
        撤回原因：
        <el-input style="width:80%" v-model="rejectreason" clearable placeholder="撤回原因" size="mini"></el-input>
      </div>
      <div class="flex" style="align-items: center;justify-content: center;padding-top: 20px;">
          <el-button size="small"  @click="withdrawpopup=false">取消</el-button>
          <el-button size="small"  @click="rejectreason_change">确定</el-button>
      </div>
    </el-dialog>
    <!-- 报检弹窗 -->
    <el-dialog title="报检" top="10vh" center :visible.sync="updateOrder" width="40%" :close-on-click-modal="false"
      :show-close="false">
      <div class="fx">
        报检备注：
        <el-input style="width:80%" :rows="3" type="textarea" v-model="inspectionRemark" clearable placeholder="报检备注" size="mini"></el-input>
      </div>
      <div class="flex" style="align-items: center;justify-content: center;padding-top: 20px;">
          <el-button size="small"  @click="updateOrder=false">取消</el-button>
          <el-button size="small"  @click="inspectclick(2)">确定</el-button>
      </div>
    </el-dialog>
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
      showAll: true,   //收起/展开图标
      handleRowClickdata: {}, //主列表行点击数据
      monthArr: [],
      // 组列表筛选条件
      queryVo: {
        processserialnumber:'',  //工序序号
        productionstatus: '', //任务状态
        jobnumber: "", //工号
        partsdrawingnumber: "", //部件图号
        componentdrawingnumber: '',  //零件图号
        processname: '',  //工序名称
        planyear: '',   //年度
        planmonth: [],  //月度 多选
      },
      rejectreason:'', //撤回原因
      withdrawpopup: false, //撤回弹窗
      image_Preview: false, //图片预览弹窗
      imgUrl: '',    //图片预览的路径
      srcList: [],  //图片预览的数据数组
      ReasonforrejectionList: [], //驳回原因列表
      teamsList: [],  //班组下拉数据
      DispatchworkList: [],  //派工列表数据
      material_detail: [], //报工数据列表
      tableData: [], //主列表数据
      updateOrder:false, //报检弹窗
      inspectionRemark:'',  //检查备注
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "任务状态",
          align: "center",
          width: '110',
          slot: "productionstatus",
        },
        
         {
          label: "报检次数",
          width: '110',
          prop: "inspectionTime",
          align: "center",
        },
        {
          label: "质检状态",
          align: "center",
          width: '110',
          slot: "qcTaskStatus",
        },
        {
          label: "工号",
          width: '110',
          sortable: true,
          prop: "jobnumber",
          align: "center",
        },
        {
          label: "项目名称",
          width: '120',
          prop: "projectname",
          align: "center",
        },
        {
          label: "部件图号",
          width: '120',
          prop: "partsdrawingnumber",
          align: "center",
        },
        {
          label: "部件名称",
          width: '120',
          prop: "partsdrawingname",
          align: "center",
        },
        {
          label: "零件图号",
          width: '120',
          prop: "componentdrawingnumber",
          align: "center",
        },
        {
          label: "零件名称",
          width: '200',
          prop: "componentdrawingname",
          align: "center",
        },
        {
          label: "材质",
          width: '100',
          prop: "mrl",
          align: "center",
        },
        {
          label: "规格",
          width: '100',
          prop: "specification",
          slot: 'specification',
          align: "center",
        },

        {
          label: "长度",
          width: '100',
          prop: "len",
          align: "center",
        },
         {
          label: "工序序号",
          width: "100",
          prop: "processserialnumber",
          align: "center",
        },
        {
          label: "工序名称",
          width: "120",
          prop: "processname",
          align: "center",
        },
           {
          label: "工序内容",
          width: "200",
          prop: "processcontent",
          align: "center",
        },
        {
          label: "合计工时",
          width: '100',
          prop: "hjgs",
          align: "center",
        },
        {
          label: "报工工时",
          width: '100',
          prop: "bggs",
          align: "center",
        },
        {
          label: "执行班组",
          // width:'100',
          prop: "executiveteam",
          align: "center",
        },

      ],
      Dispatchworkcolumns: [
        {
          label: "执行班组",
          width: "170",
          slot: 'teamids',
          align: "center",
        },
        {
          label: "工号",
          width: '100',
          prop: "jobnumber",
          align: "center",
        },
        {
          label: "项目名称",
          width: '120',
          prop: "projectname",
          align: "center",
        },
        {
          label: "部件图号",
          width: '120',
          prop: "partsdrawingnumber",
          align: "center",
        },
        {
          label: "部件名称",
          width: '120',
          prop: "partsdrawingname",
          align: "center",
        },
        {
          label: "零件图号",
          width: '120',
          prop: "componentdrawingnumber",
          align: "center",
        },
        {
          label: "零件名称",
          width: '160',
          prop: "componentdrawingname",
          align: "center",
        },
        {
          label: "材质",
          prop: "mrl",
          align: "center",
        },
        {
          label: "规格",
          slot: "specification",
          align: "center",
        },
        {
          label: "长度",
          prop: "len",
          align: "center",
        },
        {
          label: "工序信息",
          prop: "processinfo",
          align: "center",
        },


      ],
      loading: false,
      loading2: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },

    };
  },
  computed: {},
  watch: {},
  mounted() { },
  created() {
    // this.get_month()
    this.get_queryTeamList();   //获取班组下拉数据
    this.loadData(); //获取主页面数据

  },
  methods: {
    // 确定撤回
    rejectreason_change(){
      let loadingInstance = this.$Loading.service();
      let item=this.selectData[0]
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/addWithdrawInspectionApproval", {
      "jobnumber": item.jobnumber,
      "orderdetailid":item.detailid,
      "partorderplanid": item.partorderplanid,
      "partsdrawingname": item.partsdrawingname,
      "partsdrawingnumber": item.partsdrawingnumber,
      "dispatchingorderid": item.id,
      "componentdrawingnumber": item.componentdrawingnumber,
      "componentdrawingname": item.componentdrawingname,
      "mrl":item.mrl,
      "processinfo": item.processinfo,
      "len": item.len,
      "specification": item.specification,
      "projectname": item.projectname,
      "rejectreason": this.rejectreason
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.$message({ type: "success", message: '撤回提交成功！' });
            this.withdrawpopup=false
            setTimeout(() => {
              this.loadData(1)
            }, 200);
          } else {
            this.$message({ type: "error", message: res.data.info });
          }
        }
      });
    },
    // 驳回原因弹窗按钮操作  1撤回 2预览图片
    Reasonforrejec_images(row, type) {
      if (type == 1) {
        this.$confirm('确定要撤回吗?', '温馨提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.withdrawRejectInspection(row)
        }).catch(() => { });
      } else {
        this.imgUrl = ''
        this.srcList = []
        const imageUrl = 'http://' + location.host + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + row.attachmentId
        this.imgUrl = imageUrl;
        this.srcList.push(imageUrl);
        this.image_Preview = true
      }
    },
    // 撤回驳回原因
    withdrawRejectInspection(row) {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/withdrawRejectInspection", {
        orderid: row.orderid,
        id: row.id
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.$message({ type: "success", message: '撤回成功！' });
            setTimeout(() => {
              this.queryRejectInspectionList()
            }, 200);
          } else {
            this.$message({ type: "error", message: res.data.info });
          }
        }
      });
    },
    // 获取所有月份  当前年 月
    get_month() {
      var dataArr = [];
      var data = new Date();
      // 获取当前的年
      let currentYear = data.getFullYear();
      // 获取当前的月份
      let currentMonth = data.getMonth() + 1;
      this.queryVo.planyear = data.getTime()
      this.queryVo.planmonth = [currentMonth]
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
      let monthArr = []
      dataArr.forEach(item => {
        monthArr.push({
          id: item,
          month: item + '月'
        })
      })
      this.monthArr = monthArr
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

    // 表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 任务派工弹窗取消
    cancellation() {
      this.DispatchworkList = []
      this.$refs.modalpaigong.handchange(false);
    },
    // 任务弹窗确定
    saveclick(e) {
      for (let index = 0; index < this.DispatchworkList.length; index++) {
        if (this.DispatchworkList[index].teamids.length == 0) {
          this.$message({ type: 'error', message: '请选择第' + (index + 1) + '行的班组' }); return
        }
      }
      let datas = []
      this.DispatchworkList.forEach(item => {
        datas.push({
          'id': item.id,
          'qty': item.qty,
          'begindate': item.begindate,
          'enddate': item.enddate,
          'teamids': item.teamids.join(",")
        })
      })
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/sendWork", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.$message({ type: 'success', message: '提交成功！' });
            this.cancellation()
            setTimeout(() => {
              this.loadData()
            }, 200);
          } else {
            this.$message({ type: 'error', message: res.data.info || '提交失败' });
          }
        }
      });
    },
    // 查询驳回原因列表
    queryRejectInspectionList() {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryRejectInspectionList", { 
        orderid: this.handleRowClickdata.id,
        orderdetailid:this.handleRowClickdata.detailid
       }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
            if (res.data.data && res.data.data.length > 0) {
              let imageUrl = 'http://' + location.host + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/'
              res.data.data.forEach((item, index) => {
                item.srcList = []
                item.attachmentId = item.attachmentId ? item.attachmentId.split(',') : []
                if (res.data.data.length - 1 == index) {
                  item.show = true
                }
              })
              res.data.data.forEach(item1 => {
                item1.attachmentId.forEach(item2 => {
                  item1.srcList.push(imageUrl + item2)
                })
              })
            }
            this.ReasonforrejectionList = res.data.data
          } else {
            this.$message({ type: "error", message: res.data.info });
          }
        }
      });
    },
    // 获取报工记录数据
    get_queryQcGroupItemdetail() {
      this.loading = true;
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryBgmxByOrderid", { id: this.handleRowClickdata.id }).then((res) => {
        this.loading = false;
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.material_detail = res.data.data
          } else {
            this.material_detail = []
            this.$message({ type: 'error', message: res.data.info || '获取报工记录失败！' });
          }
        }
      });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) { this.isPagination.pageNumber = 1 }
      this.queryVo = util.funtrim(this.queryVo);
      let paddedDay = []
      if (this.queryVo.planmonth.length > 0) {
        this.queryVo.planmonth.forEach(item => {
          // if (item < 10) {
          let times = item
          item = String(times).padStart(2, '0');
          paddedDay.push(item)
          // }
        })
      }
      let datas = {
        processserialnumber: this.queryVo.processserialnumber, //工序序号
        searchType: 6,
        productionstatus: this.queryVo.productionstatus, //任务状态
        jobnumber: this.queryVo.jobnumber, //工号
        partsdrawingnumber: this.queryVo.partsdrawingnumber, //部件图号
        componentdrawingnumber: this.queryVo.componentdrawingnumber,  //零件图号
        processname: this.queryVo.processname,  //工序名称
        planyear: this.queryVo.planyear ? new Date(this.queryVo.planyear).getFullYear() + '' : '',   //年度
        planmonth: paddedDay.join(','),  //月度 多选
        currentPage: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize
      }
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryDispatchOrderListByConditions", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        this.handleRowClickdata = {}; //清空行点击事件的数据
        this.material_detail = [], //清空报工记录数据
          this.DispatchworkList = []//清空表单填写记录数据
        this.ReasonforrejectionList = []
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.tableData = res.data.data;
            this.isPagination.total = res.data.count;
          } else {
            this.tableData = [];
            this.isPagination.total = 0
            this.$message({ type: 'error', message: res.data.info || '获取数据失败！' });
          }
        } else {
          this.tableData = [];
        }
      });
    },
    // 主列表报检按钮操作 1撤回 2 报检  3打开报检弹窗
    inspectclick(e) {
      if (e == 1) {
        this.rejectreason=''
        if(this.selectData[0].qcTaskStatus=='0'||this.selectData[0].qcTaskStatus==null){
          this.withdrawpopup=true
        }else{
          this.$message({ type: 'error', message: '质检状态为【未检查】的数据才可以撤回！' });return
        }
      } else if(e==2){
        this.$confirm('确定要报检吗?', '温馨提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
        let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/updateOrderStatus106?orderids=" + this.selectData[0].detailid+'&inspectionRemark='+this.inspectionRemark, {}).then((res) => {
          
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message({ type: 'success', message: '报检成功！' });
              this.inspectionRemark=''
              this.updateOrder=false
              setTimeout(() => {
                this.loadData(1)
              }, 500);
            } else {
              this.$message({ type: 'error', message: res.data.info || '报检失败' + res.data.status });
            }
          }
        });
        }).catch(() => { });
       
      }else{
        this.updateOrder=true
      }
    },
    // 主列表行点击事件
    handleRowClick(row) {
      this.handleRowClickdata = row;
      this.get_queryQcGroupItemdetail();
      this.queryRejectInspectionList()
    },
    // 报工记录列表行点击事件
    handleRowClick_mater(row) {
      if (!row.isChecked) {
        this.material_detail.map((item) => {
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
<style scoped >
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

.el-table--mini {
  font-size: 13px;
}

.el-table__empty-text {
  line-height: 200px;
}

</style>