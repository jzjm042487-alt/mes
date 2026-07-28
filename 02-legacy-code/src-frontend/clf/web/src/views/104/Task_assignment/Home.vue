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
              <el-input style="width: 140px" v-model="queryVo.processserialnumber" clearable
                @keyup.enter.native="loadData(1)" placeholder="工序序号" size="mini"></el-input>
            </div>
            <div>
              工序内容：
              <el-input style="width: 140px" v-model="queryVo.processcontent" clearable
                @keyup.enter.native="loadData(1)" placeholder="工序内容" size="mini"></el-input>
            </div>
            <div>任务状态：
              <el-select style="width:140px" v-model="queryVo.productionstatus" @change="loadData(1)" filterable
                clearable size="mini" placeholder="任务状态">
                <el-option label="未开工" value="0"></el-option>
                <el-option label="执行中" value="1"></el-option>
                <el-option label="已完工" value="2"></el-option>
                <el-option label="已报检" value="3"></el-option>
                <!-- <el-option label="关闭" value="4"></el-option>
                  <el-option label="已暂停" value="11"></el-option>
                  <el-option label="结束" value="12"></el-option> -->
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
    <div class="f-page-main">
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>104任务派工</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" :disabled="selectData.length == 0" @click.stop="inspectclick(3)">派发撤回</el-button>
          <el-button size="small" :disabled="selectData.length != 1" @click.stop="inspectclick(1)">工艺流转卡</el-button>
          <el-button size="small" :disabled="selectData.length == 0" @click.stop="inspectclick(2)">派工</el-button>
        </div>
      </div>
      <!-- 表格主体-->
      <div class="table-body fx-fill">
        <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="selection" :columns="columns"
          ref="multipleTable" height="42vh" :table-data="tableData" @handleRowClick="handleRowClick"
          :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange">
          <!-- 0: 未开工,1: 执行中,2: 已完工,11: 已暂停,4: 关闭,12: 结束, -->
          <template slot="productionstatus" slot-scope="{ row }">
            <span v-if="row.productionstatus == '0'">未开工</span>
            <span v-if="row.productionstatus == '1'">执行中</span>
            <span v-if="row.productionstatus == '2'">已完工</span>
             <span v-if="row.productionstatus == '3'">已报检</span>
            <!-- <span v-if="row.productionstatus == '4'">关闭</span>
            <span v-if="row.productionstatus == '11'">已暂停</span>
            <span v-if="row.productionstatus == '12'">结束</span> -->
          </template>
           <template slot="processcontent" slot-scope="{ row }">
            <span v-if="row.processname">{{row.processname}}/</span>
           {{ row.processcontent }}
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
          <h4>报工记录</h4>
        </div>
      </div>
      <div class="" v-loading="loading" element-loading-text="加载中...">
        <el-table :data="material_detail" :border="true" @row-click="handleRowClick_mater" height="32vh" ref="ELTABLE1"
          :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
          <el-table-column width="50" label="选择" align="center">
            <template slot-scope="{ row }">
              <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
            </template>
          </el-table-column>
          <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
          <el-table-column align="center" label="报工时间" prop="momendtime" resizable></el-table-column>
          <el-table-column align="center" label="报工人" prop="momusername" resizable></el-table-column>
          <el-table-column align="center" label="报工工时" prop="momby10" resizable>
          </el-table-column>
        </el-table>

      </div>
    </div>
    <!-- 表单填写记录 -->
    <div style="padding-bottom: 20px; width: 98%; margin: auto">
      <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-bill">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>表单填写记录</h4>
        </div>
      </div>
      <div v-loading="loading2" element-loading-text="加载中...">
        <el-table :data="FormrecordList" :border="true" height="32vh" :header-cell-style="tableHeaderColor"
          header-row-class-name="table-title" stripe>
          <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
          <el-table-column align="center" label="表单名称" prop="qcFormTemplateName" resizable></el-table-column>
          <el-table-column align="center" label="录入时间" prop="typeInDate" resizable>
            <template slot-scope="{row}">
              <span>{{ row.momCreateEdit.createdOn }}</span>
            </template>
          </el-table-column>
          <el-table-column align="center" label="录入人" prop="currentWorker" resizable>
            <template slot-scope="{row}">
              <span>{{ row.momCreateEdit.createdBy }}</span>
            </template>
          </el-table-column>
          <el-table-column align="center" label="更新时间" prop="qdtDefaultId" resizable>
            <template slot-scope="{row}">
              <span>{{ row.momCreateEdit.lastChangedOn }}</span>
            </template>
          </el-table-column>
          <el-table-column align="center" label="更新人" prop="qdtDefaultId" resizable>
            <template slot-scope="{row}">
              <span>{{ row.momCreateEdit.lastChangedBy }}</span>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>
    </div>
    <!-- 任务派工弹窗 -->
    <modals ref="modalpaigong" modal_title="任务派工" save_title="确 定" @cancellation="cancellation" top="4vh"
      modal_width="95%" @save="saveclick">
      <div v-if="is_welder == false">
        <VTable :isBorder="true" :columns="Dispatchworkcolumns" :height="tableHeight" :table-data="DispatchworkList">
          <template slot="teamids" slot-scope="{ row }">
            <el-select style="width: 90%" clearable multiple filterable v-model="row.teamids">
              <el-option v-for="(item, index) in teamsList" :key="index" :label="item.momteamname" :value="item.id">
              </el-option>
            </el-select>
          </template>
          <template slot="specification" slot-scope="{ row }">
            <span>{{ row.specification.length == 1 ? '-' : row.specification }}</span>
          </template>
        </VTable>
      </div>
      <div v-if="is_welder == true">
        <VTable :isBorder="true" :columns="hanDispatchworkcolumns" :height="tableHeight" :table-data="DispatchworkList">
          <template slot="teamids" slot-scope="{ row }">
            <el-select style="width: 90%" clearable multiple size="small" filterable v-model="row.teamids">
              <el-option v-for="(item, index) in teamsList" :key="index" :label="item.momteamname" :value="item.id">
              </el-option>
            </el-select>
          </template>
          <template slot="specification" slot-scope="{ row }">
            <span>{{ row.specification.length == 1 ? '-' : row.specification }}</span>
          </template>
          <template slot="mainWelder" slot-scope="{ row }">
            <el-select style="width: 90%" size="small" multiple clearable filterable v-model="row.mainWelder">
              <el-option v-for="(item, index) in queryUserTeamInfoList" :key="index" :label="item.name_chs"
                :value="item.userid">
              </el-option>
            </el-select>
          </template>
          <template slot="auxiliaryWelder" slot-scope="{ row }">
            <el-select style="width: 90%" size="small" clearable multiple filterable v-model="row.auxiliaryWelder">
              <el-option v-for="(item, index) in queryUserTeamInfoList" :key="index" :label="item.name_chs"
                :value="item.userid">
              </el-option>
            </el-select>
          </template>
        </VTable>
      </div>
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
      showAll: true,   //收起/展开图标
      handleRowClickdata: {}, //主列表行点击数据
      monthArr: [],
      is_welder: false,  //是否是焊工
      // 组列表筛选条件
      queryVo: {
        processserialnumber: '',  //工序序号
        processcontent: '',    //工序内容
        productionstatus: '0', //任务状态
        jobnumber: "", //工号
        partsdrawingnumber: "", //部件图号
        componentdrawingnumber: '',  //零件图号
        processname: '',  //工序名称
        planyear: '',   //年度
        planmonth: [],  //月度 多选
      },
      queryUserTeamInfoList: [], //用户下拉数据
      team: {}, //当前班组
      teamsList: [],  //班组下拉数据
      DispatchworkList: [],  //派工列表数据
      material_detail: [], //报工数据列表
      FormrecordList: [],  //表单填写记录数据
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "任务状态",
          align: "center",
          width: '110',
          slot: "productionstatus",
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
          width: '160',
          prop: "componentdrawingname",
          align: "center",
        },
        {
          label: "材质",
          width: '120',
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
          width: '100',
          prop: "processserialnumber",
          align: "center",
        },
        // {
        //   label: "工序名称",
        //   width: "120",
        //   prop: "processname",
        //   align: "center",
        // },
        {
          label: "工序内容",
          width: "300",
          slot: "processcontent",
          align: "center",
        },

        {
          label: "WPS号",
          width: "150",
          prop: "momzcwjandhc",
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
          label: "文件号",
          width: '100',
          prop: "momfilenumbers",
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
          width: "270",
          slot: 'teamids',
          align: "center",
        },
        {
          label: "工号",
          prop: "jobnumber",
          align: "center",
        },

        {
          label: "部件图号",
          prop: "partsdrawingnumber",
          align: "center",
        },
        {
          label: "零件图号",
          prop: "componentdrawingnumber",
          align: "center",
        },
        {
          label: "零件名称",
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
          label: "工序内容",
          width: '200',
          prop: "processcontent",
          align: "center",
        },

        {
          label: "工序信息",
          prop: "processinfo",
          width: '120',
          align: "center",
        },


      ],
      hanDispatchworkcolumns: [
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
          label: "部件图号",
          width: '110',
          prop: "partsdrawingnumber",
          align: "center",
        },
        {
          label: "零件图号",
          width: '110',
          prop: "componentdrawingnumber",
          align: "center",
        },
        {
          label: "零件名称",
          width: '110',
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
          slot: "specification",
          align: "center",
        },
        {
          label: "长度",
          width: '100',
          prop: "len",
          align: "center",
        },
        {
          label: "工序内容",
          width: '200',
          prop: "processcontent",
          align: "center",
        },

        {
          label: "工序信息",
          prop: "processinfo",
          width: '120',
          align: "center",
        },
        {
          label: "焊接方法",
          prop: "weldingMethod",
          align: "center",
        },
        {
          label: "主焊工",
          prop: "mainWelder",
          width: '240',
          slot: 'mainWelder',
          align: "center",
        },
        {
          label: "辅助焊工",
          width: '240',
          slot: 'auxiliaryWelder',
          prop: "auxiliaryWelder",
          align: "center",
        },
      ],
      loading: false,
      loading2: false,
      tableHeight:'',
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
  mounted() { 
  window.onresize = () => {
        return (() => {
          this.tableHeight = window.innerHeight - 190+'px'
        })()
      }},
  created() {
  this.tableHeight = window.innerHeight - 190+'px'
    let topWin = window.self;
    // 初始化时执行
    try {
      while (topWin.location.origin === topWin.parent.location.origin) {
        if (topWin != topWin.parent) {
          topWin = topWin.parent;
        } else {
          break;
        }
      }
    } catch (e) {
      throw new Error("未找到顶级window对象");
    }
    this.get_queryTeamList();   //获取班组下拉数据
    this.loadData(); //获取主页面数据
    this.queryUserTeamInfo()
  },
  methods: {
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
    // 获取表单填写记录数据
    get_Data_template() {
      this.loading2 = true;
      let data = {
        datalist: [{ name: "dispatchOrderId", value: this.selectData[0].id }, { name: "qcTaskType", value: 2 }],
        IsUsePagination: false,
      };
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        this.loading2 = false;
        if (res.status == 200) {
          this.FormrecordList = res.data.returnValue.result;
        } else {
          this.FormrecordList = []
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
      let DispatchworkList = []
      let teamids=[]
      for (let index = 0; index < this.DispatchworkList.length; index++) {
         const item = this.DispatchworkList[index];
        if(item.teamids.length>0){
          teamids.push(item)
        }
        // 批量报工
        if (!this.is_welder) {
            if (item.teamids.length == 0) {
              this.$message({ type: 'error', message: '请选择第' + (index + 1) + '行的执行班组' }); return
            }
        }
        
        if (item.mainWelder?.length > 0) {
          DispatchworkList.push(item);
        }
      }
      // 焊工报工
      if (this.is_welder) {
         if(teamids.length==0){
              this.$message({ type: 'error', message: '请至少选择一个执行班组' }); return
            }
        if (DispatchworkList.length == 0) {
          this.$message({ type: 'error', message: '请至少选择一个主焊工' }); return
        }
        for (let index = 0; index < this.DispatchworkList.length; index++) {
          let mainList = this.DispatchworkList[index].mainWelder || [];
          let auxList = this.DispatchworkList[index].auxiliaryWelder || [];
          const hasRepeat = mainList.some(item => auxList.includes(item));
          if (hasRepeat) {
            this.$message.error(`第${index + 1}行：主焊工和辅助焊工不能有相同人员`);
            return;
          }
        }
        
      }
    
      let datas = []
      if (this.is_welder) {
        DispatchworkList.forEach(item => {
          if(item.teamids.length>0){
             datas.push({
            'id': item.id,
            'qty': item.qty,
            'begindate': item.begindate,
            'enddate': item.enddate,
            'mainWelder': item.mainWelder.join(","),
            'weldingMethod': item.weldingMethod,
            'auxiliaryWelder': item.auxiliaryWelder.join(","),
            'teamids': item.teamids.join(",")
          })
          }
        })
      } else {
        this.DispatchworkList.forEach(item => {
          datas.push({
            'id': item.id,
            'qty': item.qty,
            'begindate': item.begindate,
            'enddate': item.enddate,
            'mainWelder': item.mainWelder,
            'weldingMethod': item.weldingMethod,
            'auxiliaryWelder': item.auxiliaryWelder,
            'teamids': item.teamids.join(",")
          })
        })
      }
      if (datas.length == 0) {
        this.$message({ type: 'error', message: '暂无可保存的数据' }); return
      }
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
    // 获取当前班组 用户数据
    queryUserTeamInfo() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldUserInfo", {}).then((res) => {
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.queryUserTeamInfoList = res.data.data
            this.team = res.data.team
          } else {
            this.queryUserTeamInfoList = []
            this.team = {}
            this.$message({ type: 'error', message: res.data.info || '数据查询失败！' });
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
            this.$message({ type: 'error', message: res.data.info || '数据查询失败！' });
          }
        }
      });
    },
    // 根据派工单id查询焊缝派工数据
    get_queryWeldOrderList(ids) {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldOrderList", { ids: ids.join(',') }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
            if (res.data.data) {
              res.data.data.forEach(item => {
                item.teamids = []
                item.mainWelder = ''
                item.auxiliaryWelder = ''
              })
            }
            this.DispatchworkList = res.data.data
          } else {
            this.DispatchworkList = []
            this.$message({ type: 'error', message: res.data.info || '数据查询失败！' });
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
          let times = item
          item = String(times).padStart(2, '0');
          paddedDay.push(item)
        })
      }
      let datas = {
        processserialnumber: this.queryVo.processserialnumber,  //工序序号
        processcontent: this.queryVo.processcontent,    //工序内容
        searchType: 0, //派工：0  报工：1  报检：2  质检：3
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
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.tableData = res.data.data;
            this.isPagination.total = res.data.count;
          } else {
            this.tableData = [];
            this.isPagination.total = 0
            this.$message({ type: 'error', message: res.data.info || '获取数据失败！'+res.data.status });
          }
        } else {
          this.tableData = [];
        }
      });
    },
    // 执行撤回方法
    withdrawDispatching(ids) {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/withdrawDispatching", {
        ids: ids.join(',')
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.$message({ type: "success", message: '撤回成功！' });
            setTimeout(() => {
              this.loadData(1)
            }, 200);
          } else {
            this.$message({ type: "error", message: res.data.info });
          }
        }
      });
    },
    // 主列表派工按钮操作 1工艺流转卡 2派工 3撤回
    inspectclick(e) {
      if (e == 1) {
        let datas = '&GZH=' + this.selectData[0].jobnumber + '&BJTH=' + this.selectData[0].partsdrawingnumber + '&LJTH=' + this.selectData[0].componentdrawingnumber + '&JH=' + encodeURIComponent(this.selectData[0].batchno) + '&WJH=' + this.selectData[0].momfilenumbers
        window.open('http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FSC%252F104%25E5%25B7%25A5%25E8%2589%25BA%25E6%25B5%2581%25E8%25BD%25AC%25E5%258D%25A1.cpt&ref_t=design&ref_c=87dc2dbc-21f0-4b8a-9f96-5f42838bcd99&funcId=5a17908a-b811-0c42-4865-86d3ac7d6715&appType=menu&tabId=5a17908a-b811-0c42-4865-86d3ac7d6715&cvft=eyJzZXNzaW9uSWQiOiJjMGMzMTlkYi0xYTZiLTQ0ZjItOGMwMC0yYzdiZjg0ZDI3ZGYiLCJ0YWJJZCI6IjVhMTc5MDhhLWI4MTEtMGM0Mi00ODY1LTg2ZDNhYzdkNjcxNSIsImZ1bmNJZCI6IjVhMTc5MDhhLWI4MTEtMGM0Mi00ODY1LTg2ZDNhYzdkNjcxNSIsImFwcElkIjpudWxsLCJhcHBFbnRyYW5jZSI6bnVsbCwiYm9JZCI6ImEyYThhM2ZlLWNjNjAtZjJhNC1hNzc2LWZlMWNlMjQxYjM5ZSIsIm1lbnVOYW1lIjoiMTA05bel6Im65rWB6L2s5Y2hIn0%3D' + datas)
      } else if (e == 2) {
        let ids = []
        for (let index = 0; index < this.selectData.length; index++) {
          if (this.selectData[index].productionstatus != '0') {
            this.$message({ type: 'error', message: '只有状态为【未开始】的数据才可以派工，请重新选择！' }); return
          }
          ids.push(this.selectData[index].id)
        }
        this.is_welder = this.team.momteamname.includes('焊')
        // this.is_welder=true
        this.$refs.modalpaigong.handchange(true);
        let DispatchworkList = []
        if (this.is_welder == true) {
          setTimeout(() => {
            this.get_queryWeldOrderList(ids)
          }, 100);

        } else {
          this.selectData.forEach(item => {
            DispatchworkList.push({
              'id': item.id,
              'qty': item.qty,
              'begindate': item.begindate,
              'enddate': item.enddate || '',
              'teamids': [],
              'jobnumber': item.jobnumber,
              'projectname': item.projectname,
              'partsdrawingnumber': item.partsdrawingnumber,
              'partsdrawingname': item.partsdrawingname,
              'componentdrawingnumber': item.componentdrawingnumber,
              'componentdrawingname': item.componentdrawingname,
              'mrl': item.mrl,
              'weldingMethod': '',  //焊接方法
              'mainWelder': '', //主焊工
              'processcontent': item.processcontent, //工序内容
              'auxiliaryWelder': '', //辅助焊工
              'specification': item.specification,
              'len': item.len,
              'processinfo': item.processinfo
            })
          })
          this.DispatchworkList = DispatchworkList
        }
      } else {
        let ids = []
        for (let index = 0; index < this.selectData.length; index++) {
          let item = this.selectData[index]
          if (item.productionstatus != '1') {
            this.$message({ type: 'error', message: '只有状态为【执行中】的数据才可以撤回，请重新选择！' }); return
          }
          ids.push(this.selectData[index].id)
        }
        this.$confirm('确定要撤回吗?', '温馨提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.withdrawDispatching(ids)
        }).catch(() => { });
      }
    },
    // 主列表行点击事件
    handleRowClick(row) {
      this.handleRowClickdata = row;
      this.get_queryQcGroupItemdetail();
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
        this.FormrecordList = []
        this.get_Data_template();   //获取数据模版列表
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
      if (e.length > 0) {
        this.handleRowClickdata = e[e.length - 1];
      }
    },
  },
};
</script>
<style scoped>
::v-deep .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding:0 15px!important;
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