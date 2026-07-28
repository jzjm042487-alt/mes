<template>
  <div>
    <!-- 搜索栏-->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%;">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              工号：
              <el-select style="width:140px"  v-model="queryVo.jobnumber" @change="jobnumberchange"  filterable
                clearable size="mini" placeholder="工号">
                <el-option v-for="(item,index) in jobnumberList" :key="index" :label="item.momjobnumber" :value="item.momjobnumber"></el-option>
              </el-select>
              <!-- <el-input style="width: 140px" v-model="queryVo.jobnumber" clearable @keyup.enter.native="loadData(1)"
                placeholder="工号" size="mini"></el-input> -->
            </div>
            <div>
              部件图号：
              <el-select style="width:140px" @change="partsdrawingnumberchange" @visible-change="(val)=>partsdrawingnumbervisible(val)" v-model="queryVo.partsdrawingnumber"  filterable
                clearable size="mini" placeholder="部件图号">
                <el-option v-for="(item,index) in partsdrawingnumberList" :key="index" :label="item.mompartsdrawingnumber" :value="item.mompartsdrawingnumber"></el-option>
              </el-select>
            </div>
            <div>
              零件图号：
              <el-select style="width:140px"  v-model="queryVo.componentdrawingnumber" filterable
                clearable size="mini" placeholder="零件图号">
                <el-option v-for="(item,index) in componentdrawingnumberList" :key="index" :label="item.componentdrawingnumber" :value="item.componentdrawingnumber"></el-option>
              </el-select>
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
    <div >
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>201任务派工</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" :disabled="selectData.length == 0" @click.stop="inspectclick(3)">派发撤回</el-button>
          <el-button size="small" :disabled="selectData.length != 1" @click.stop="inspectclick(1)">工艺流转卡</el-button>
          <el-button size="small" :disabled="selectData.length == 0" @click.stop="inspectclick(2)">派工</el-button>
        </div>
      </div>
      <!-- 表格主体-->
      <div class="table-body fx-fill">
        <VTable class="main-vtable"  :isBorder="true" :handleRow="false" :Singlerow="false" isType="selection" :columns="columns"
          ref="multipleTable" :height="tableHeight" :table-data="tableData" @handleRowClick="handleRowClick"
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
          <template slot="dispatchType" slot-scope="{ row }">
            <span v-if="row.dispatchType == '2'">外协</span>
            <span v-else-if="row.dispatchType == '3'">外委</span>
            <span v-else>车间工序</span>
          </template>
           <template slot="teamids" slot-scope="{ row }">
            <div v-if="row.productionstatus!='0'" style="width: 98%;">{{ row.executiveteam ||'-'}}</div>
            <el-select v-else style="width: 98%" collapse-tags size="mini" clearable multiple @change="executiveteam_change(row)" filterable v-model="row.teamids">
               <el-option-group
                v-for="group in teamsgroupList"
                :key="group.label"
                :label="group.label">
                <el-option
                  v-for="item in group.options"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value">
                </el-option>
              </el-option-group>
              <!-- <el-option v-for="(item, index) in teamsList" :key="index" :label="item.momteamname" :value="item.id">
              </el-option> -->
            </el-select>
          </template>
          <template slot="dispatchComment" slot-scope="{ row }">
            <span v-if="row.productionstatus!=1">{{ row.dispatchComment||'-' }}</span>
            <el-input @blur="dispatchCommentblur(row)" style="width:98%" v-else v-model="row.dispatchComment" placeholder="备注" size="mini" ></el-input>
          </template>
           <template slot="processcontent" slot-scope="{ row }">
            <div>
              <span v-if="row.processname">{{row.processname}}/</span>
               {{ row.processcontent }}
            </div>
          </template>
          
          <template slot="specification" slot-scope="{ row }">
            <span>{{ row.specification.length == 1 ? '-' : row.specification }}</span>
          </template>
        </VTable>
      </div>
    </div>
    <!-- 报工记录 -->
    <div style="padding-bottom: 20px; width: 98%; margin: auto" v-show="false">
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
          <!-- <el-table-column align="center" label="操作"  prop="" width="200" resizable>
              <template slot-scope="{row}">
                <el-button size="small" @click="Reporting_change(row,1)">编辑</el-button>
                <el-button size="small" style="background-color: #f56c6c;border-color: #f56c6c;" @click="Reporting_change(row,2)">撤回</el-button>
              </template>
            </el-table-column> -->
        </el-table>

      </div>
    </div>
    <!-- 表单填写记录 -->
    <div style="padding-bottom: 20px; width: 98%; margin: auto" v-show="false">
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
      <div >
        <VTable :isBorder="true" :columns="Dispatchworkcolumns" :height="tableHeight2" :table-data="DispatchworkList">
          <template slot="teamids" slot-scope="{ row }">
            <el-select style="width: 90%" size="small" clearable multiple filterable v-model="row.teamids">
               <el-option-group
                v-for="group in teamsgroupList"
                :key="group.label"
                :label="group.label">
                <el-option
                  v-for="item in group.options"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value">
                </el-option>
              </el-option-group>
              <!-- <el-option v-for="(item, index) in teamsList" :key="index" :label="item.momteamname" :value="item.id">
              </el-option> -->
            </el-select>
          </template>
          <template slot="dispatchComment" slot-scope="{ row }">
            <el-input style="width:98%" v-model="row.dispatchComment" placeholder="请输入备注" size="small" clearable></el-input>
          </template>
          <template slot="processcontent" slot-scope="{ row }">
            <div>
              <span v-if="row.processname">{{row.processname}}/</span>
               {{ row.processcontent }}
            </div>
          </template>
          <template slot="specification" slot-scope="{ row }">
            <span>{{ row.specification.length == 1 ? '-' : row.specification }}</span>
          </template>
           <template slot="action" slot-scope="{ row }">
           <el-button type="primary" size="small" @click.stop="DispatchworkListdel(row)">删除</el-button>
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
  // 加在这里！！！
  beforeRouteLeave(to, from, next) {
    try {
      const wrap = document.querySelector('.main-vtable .el-table__body-wrapper')
      if (wrap) {
        this.savedScroll = wrap.scrollTop
      }
    } catch (e) {}
    next()
  },
  data() {
    return {
      scrollListenerAttached: false, // 标记是否已绑定滚动监听
      savedScroll: 0, // 保存的滚动位置
      partsdrawingnumberList:[], //部件图号下拉数据
      componentdrawingnumberList:[], //零件图号下拉数据
      handleRowClickdata: {}, //主列表行点击数据
      monthArr: [],
      is_welder: false,  //是否是焊工
      // 组列表筛选条件
      queryVo: {
        processserialnumber: '',  //工序序号
        processcontent: '',    //工序内容
        productionstatus: '', //任务状态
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
      teamsgroupList:[], //根据工作中心分组的班组下拉数据
      DispatchworkList: [],  //派工列表数据
      material_detail: [], //报工数据列表
      FormrecordList: [],  //表单填写记录数据
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "任务状态",
          align: "center",
          width: '80',
          slot: "productionstatus",
        },
        {
          label: "生产类型",
          align: "center",
          width: '80',
          slot: "dispatchType",
        },
        {
          label: "工序号",
          width: '110',
          prop: "processserialnumber",
          align: "center",
        },
          {
          label: "工序信息",
          prop: "processinfo",
          width: "110",
          align: "center",
        },
        {
          label: "工序内容",
          width: "200",
          showOverflowTooltip: true,
          prop: "processcontent",
          align: "center",
        },
       
         {
          label: "执行班组",
          width:'180',
          // prop: "executiveteam",
          slot:'teamids',
          align: "center",
        },
        {
          label: "备注",
          width: '150',
          slot: "dispatchComment",
          align: "center",
        },
        {
          label: "工号",
          width: '100',
          // sortable: true,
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
          label: "流程号",
          prop: "momcodenumber",
          align: "center",
        },
        // {
        //   label: "工序名称",
        //   width: "120",
        //   prop: "processname",
        //   align: "center",
        // },
        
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

       

      ],
      Dispatchworkcolumns: [
        {
          label: "执行班组",
          width: "270",
          slot: 'teamids',
          align: "center",
        },
        {
          label: "备注",
          width: '200',
          slot: "dispatchComment",
          align: "center",
        },
        {
          label: "工序内容",
          width: '220',
          showOverflowTooltip: true,
          prop: "processcontent",
          align: "center",
        },

        {
          label: "工序信息",
          prop: "processinfo",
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
       
        // {
        //   label: "材质",
        //   prop: "mrl",
        //   align: "center",
        // },
        // {
        //   label: "规格",
        //   slot: "specification",
        //   align: "center",
        // },
        // {
        //   label: "长度",
        //   prop: "len",
        //   align: "center",
        // },

       
        {
          label: "操作",
          slot: "action",
          fixed: "right",
          width: '90',
          align: "center",
        },

      ],
      loading: false,
      loading2: false,
      jobnumberList:[], //工号下拉数据
      tableHeight: 'calc(100vh - 170px)',    // ✅ 正确
      tableHeight2: 'calc(100vh - 240px)',   // ✅ 正确
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 100,
        pageSizeOptions: [100,150,200],
        total: 0,
      },

    };
  },
  computed: {},
  watch: {},
 
  created() {
    // this.tableHeight = window.innerHeight - 200+'px'
    // this.tableHeight2 = window.innerHeight - 250+'px'

     // 页面创建时先读取缓存
    const lastScroll = sessionStorage.getItem('tableScroll')
    if (lastScroll) {
      this.savedScroll = Number(lastScroll)
    }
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
    this.queryJobnumberList(); //查询工号下拉数据
    this.get_queryTeamList();   //获取班组下拉数据
    // this.loadData(); //获取主页面数据
    this.queryUserTeamInfo()
  },
 mounted() {
  
},
  
  methods: {
    // 主列表修改备注
    dispatchCommentblur(row){
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/updateDispatchRemark106?detailid="+row.detailid+"&dispatchRemark="+row.dispatchComment, {
         }).then((res) => {
        if (res.status == 200) {
          if (res.data.status == 200) {
          } else {
            this.$message({ type: "error", message: res.data.info||'备注修改失败' });
          }
        }
      });
    },
    // 主列表选择班组
    executiveteam_change(row){
      if(row.teamids.length>0){
        this.$refs.multipleTable.$refs.multipleTable.toggleRowSelection(row,true);
      }else{
        this.$refs.multipleTable.$refs.multipleTable.toggleRowSelection(row,false);
      }
    },
    // 工号选择事件
    jobnumberchange(e){
        this.componentdrawingnumberList = []
        this.queryVo.partsdrawingnumber = ''
        this.partsdrawingnumberList=[]
        this.queryVo.componentdrawingnumber = ''
    },
    // 不是焊工派工弹窗删除数据 1不是焊工 2是焊工
    DispatchworkListdel(row){
       if(this.DispatchworkList.length==1){
          this.$message({ type: "error", message: "请至少保留一条数据" });  return
        }else{
          let isIndex = this.DispatchworkList.findIndex(item=>item.id==row.id)
          this.DispatchworkList.splice(isIndex,1)
        }
    },
    // 部件图号选择事件
    partsdrawingnumberchange(e){
      if(!e){
         this.componentdrawingnumberList=[]
         this.queryVo.componentdrawingnumber = ''
      }else{
        let ids=this.partsdrawingnumberList.find(item=>item.mompartsdrawingnumber==e)
         this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryComponentList", {
          id:ids.id
        }).then((res) => {
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.componentdrawingnumberList = res.data.data
          } else {
            this.componentdrawingnumberList = [];
            this.$message({ type: "error", message: res.data.info });
          }
        }
      });
      }
    },
    // 根据工号查询部件图号数据
    partsdrawingnumbervisible(e){
      if(!this.queryVo.jobnumber){
        this.partsdrawingnumberList = []
        this.queryVo.partsdrawingnumber = ''
        this.componentdrawingnumberList=[]
        this.queryVo.componentdrawingnumber = ''
      }
     
      if(this.queryVo.jobnumber&&e){
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryDrawingnumberByJobnumber", {
          momjobnumber:this.queryVo.jobnumber
        }).then((res) => {
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.partsdrawingnumberList = res.data.data
          } else {
            this.partsdrawingnumberList = [];
            this.$message({ type: "error", message: res.data.info });
          }
        }
      });
      }
    },
    // 获取所有月份  当前年 月
    get_month() {
      var dataArr = [];
      var data = new Date();
      // 获取当前的年
      // let currentYear = data.getFullYear();
      // 获取当前的月份
      // let currentMonth = data.getMonth() + 1;
      this.queryVo.planyear = data.getTime()
      // this.queryVo.planmonth = [currentMonth]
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
    // 查询工号下拉数据
    queryJobnumberList() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryJobnumberList", {}).then((res) => {
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.jobnumberList = res.data.data
          }else{
            this.jobnumberList = [];
            this.$message({ type: "error", message: res.data.info });
          }
        }
      });
    },
    // 获取班组下拉数据
    get_queryTeamList() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryTeamList", {}).then((res) => {
        if (res.status == 200) {
          if (res.data.status == 200) {
            let datalist=res.data.data.filter(item=>item.centername!='201综合')
            this.teamsList = datalist
            const groupMap = {};
            datalist.forEach(item => {
              const key = item.centerid;
              if (!groupMap[key]) {
                groupMap[key] = {
                  label: item.centername, // 分组名
                  options: []
                };
              }
              // 推入子选项
              groupMap[key].options.push({
                value: item.id,
                label: item.momteamname
              });
            });
            // 转成你要的数组格式
            const options = Object.values(groupMap);
            this.teamsgroupList = options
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
      this.DispatchworkList.forEach(item=>{
        this.tableData.forEach(items=>{
          if(item.id==items.id){
            items.teamids=item.teamids||[]
            if(items.teamids.length==0){
              this.$refs.multipleTable.$refs.multipleTable.toggleRowSelection(items,false);
            }
          }
        })
      })
      this.DispatchworkList = []
      this.$refs.modalpaigong.handchange(false);
    },
    // 任务弹窗确定
    saveclick(e) {
      let [datas]=[[]]  
      for (let index = 0; index < this.DispatchworkList.length; index++) {
        let item=this.DispatchworkList[index]
          if (item.teamids.length == 0) {
              this.$message({ type: 'error', message: '请选择第' + (index + 1) + '行的执行班组' }); return
            }
           datas.push({
            'id': item.id,
            'qty': item.qty,
            'begindate': item.begindate,
            'enddate': item.enddate,
            // 'mainWelder': item.mainWelder,
            // 'weldingMethod': item.weldingMethod,
            'auxiliaryWelder': item.auxiliaryWelder,
            'dispatchComment': item.dispatchComment, //派工备注
            'teamids': item.teamids.join(",")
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
            this.$message({ type: 'error', message: res.data.info || '获取当前班组数据失败！' });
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
            this.$message({ type: 'error', message: res.data.info || '获取报工记录数据失败！' });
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
            this.$message({ type: 'error', message: res.data.info || '根据派工单id查询焊缝派工数据失败！' });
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
            res.data.data.forEach(item=>{
              item.teamids=item.teamids||[]
            })
            this.tableData = res.data.data;
            this.isPagination.total = res.data.count;
          } else {
            this.tableData = [];
            this.isPagination.total = 0
            this.$message({ type: 'error', message: res.data.info || '数据查询失败！'+res.data.status });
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
        // const strurl=window.sessionStorage.getItem('BE_SESSION_ID')||''
        // const SESSION_ID = JSON.parse(strurl) || [{
        //   "eyJzZXNzaW9uSWQiOiI0ODgwYTNjMy00NTMzLTQ1OTEtOTliOC1hMzljNTk1OGZiYmIiLCJ0YWJJZCI6IjRkZDZmMDQxLWQ5MDktNDdmZC1hZmY5LThhZDU1ZTk4YjM5NiIsImZ1bmNJZCI6IjRkZDZmMDQxLWQ5MDktNDdmZC1hZmY5LThhZDU1ZTk4YjM5NiIsImFwcElkIjpudWxsLCJhcHBFbnRyYW5jZSI6bnVsbCwiYm9JZCI6IjJlMmNjZjM0LTBmMDgtMTQzOS05NmJjLTMyZTIyOTZhMzcxMCIsIm1lbnVOYW1lIjoi5YWs5Y%2B4566h55CGIn0%3D_4dd6f041-d909-47fd-aff9-8ad55e98b396_http://10.81.132.32:5200/api/dgmompt/dgmomgl/v1.0/gcjmhqygsglform_frm/service/createsession":
        //     "5a17908a-b811-0c42-4865-86d3ac7d6715"
        // }];
        // if (typeof SESSION_ID == 'object') {
        //   const SESSION_DATA = Object.keys(SESSION_ID)[0]
        //   let end = SESSION_DATA.search('_http');
        //   const TOKEN = SESSION_DATA.substring(0, end);
        //   topWin.gspframeworkService.rtf.func.openMenu({ appMode: "spa", appType: "menu", formToken: TOKEN, token: TOKEN, funcId: "3b99ad85-e144-4696-9dce-ec8b1796cff8", tabId: "3b99ad85-e144-4696-9dce-ec8b1796cff8" })
        // }
      } else if (e == 2) {
        let ids = []
        for (let index = 0; index < this.selectData.length; index++) {
          let item=this.selectData[index]
           if (item.dispatchType == '2'||item.dispatchType == '3') {
            this.$message({ type: 'error', message: '外协和外委生产类型的数据不能派工，请重新选择！' }); return
          }
          if (item.productionstatus != '0') {
            this.$message({ type: 'error', message: '只有状态为【未开始】的数据才可以派工，请重新选择！' }); return
          }
          if (item.teamids.length == 0) {
            this.$message({ type: 'error', message: '已选择的数据中请选择班组，再点击派工！' }); return
          }
          ids.push(item.id)
        }
        // this.is_welder = this.team.momteamname.includes('焊') //焊工报工201没有这个业务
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
              'teamids': item.teamids||[],
              'jobnumber': item.jobnumber,
              'projectname': item.projectname,
              'partsdrawingnumber': item.partsdrawingnumber,
              'partsdrawingname': item.partsdrawingname,
              'componentdrawingnumber': item.componentdrawingnumber,
              'componentdrawingname': item.componentdrawingname,
              'dispatchComment': item.dispatchComment, //新增的字段  备注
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
      // this.handleRowClickdata = row;
      // this.get_queryQcGroupItemdetail();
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
        this.get_queryQcGroupItemdetail();
      }
    },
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

.el-table--mini {
  font-size: 13px;
}

.el-table__empty-text {
  line-height: 200px;
}
</style>