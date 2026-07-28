  <template>
    <div>
      <!-- 搜索栏-->
      <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
          <div class="fx fx-evenlen" style="width: 100%;">
            <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
              <div class="flex header_view" style="padding-top: 0;">
                <div>
                    工号
                  <el-input style="width: 140px" v-model="queryVo.jobNumber" clearable
                    @keyup.enter.native="loadData(1)" placeholder="工号" size="mini"></el-input>
                </div>
                <div>
                    部件图号
                  <el-input style="width: 140px" v-model="queryVo.partNo" clearable
                    @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
                </div>
                <div>
                    状态
                    <el-select size="mini" style="width: 140px" @change="loadData(1)" v-model="queryVo.flag" >
                        <el-option  label="待出库" value="0"></el-option>
                        <el-option  label="已出库" value="1"></el-option>
                    </el-select>
                </div>
                <div>
                    日期筛选
                    <el-date-picker size="mini" @change="dateclick_change" v-model="datevalue" type="daterange"
                    range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期">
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
                  <h4>零件申领</h4>
                </div>
                <div class="fx fx-group">
                  <el-button size="small" @click="inspectclick">新增</el-button>
                </div>
              </div>
              <!-- 表格主体  -->
              <div class="table-body fx-fill">
                <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="checkbox" :columns="columns" ref="multipleTable" height="40vh" :table-data="tableData"  :isPagination="isPagination"
                          @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
                  @checkbox-change="handleRowClick" @handleRowClick="handleRowClick"  @selection-change="handleSelectionChange">
                  <template slot="momdocumentstate" slot-scope="{row}">
                      <el-tag size="mini" type="success" v-if="row.momdocumentstate==0" effect="dark">已完成</el-tag>
                      <el-tag size="mini" type="" v-if="row.momdocumentstate==1" effect="dark">存草稿</el-tag>
                      <el-tag size="mini" type="danger" v-if="row.momdocumentstate==2" effect="dark">已红冲</el-tag>
                      <el-tag size="mini" type="warning" v-if="row.momdocumentstate==3" effect="dark">待出库</el-tag>
                  </template>
                </VTable>
              </div>
            </div>
            <!-- 申领明细 -->
            <div style="padding-bottom: 20px; width: 98%; margin: auto">
              <div class="table-header fx-b-c" style="padding: 0px">
                <div class="fx" style="align-items: baseline">
                  <span class="f-title-icon f-text-orna-manage">
                    <i class="f-icon f-icon-page-title-administer"></i>
                  </span>
                  <h4>申领明细</h4>
                </div>
              </div>
              <!-- 表格主体 -->
              <div class="" v-loading="loading" element-loading-text="加载中...">
                <el-table :data="material_detail" :border="true" height="38vh" ref="ELTABLE1" 
                  :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
                  <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                  <el-table-column  align="center" label="零件名称" prop="compname" resizable></el-table-column>
                  <el-table-column  align="center" label="零件图号" prop="drawing" resizable></el-table-column>
                  <el-table-column  align="center" label="材质" prop="mrl" resizable></el-table-column>
                  <el-table-column  align="center" label="工艺路线" prop="routeline" resizable></el-table-column>
                  <el-table-column  align="center" label="数量" prop="momnumber" resizable></el-table-column>
                </el-table>
              </div>
            </div>
      </div>
      <!-- 新增-零件申领弹窗 -->
      <modals ref="modal" modal_title="新增-零件申领" :disabled="disabled" :button_show="true" save_title="提 交"
        @cancellation="cancellation(1)" top="4vh" modal_width="90%" @save="saveclick">
        <div >
        <el-form :model="detaildata" label-width="100px" class="fx fx-warp">
             <div style="width: 100%;justify-content: space-between" class="fx">
                <div class="flex header_view" style="padding-top: 0;width: 100%;">
                  <div>单据编号：{{ detaildata.momoutcode }}</div>
                  <div>申请人员：{{  detaildata.name_CHS||'-' }}</div>
                  <div>单据时间：{{ detaildata.momdocumenttime }}</div>
                  <div>所属班组：{{ detaildata.momteamname }}</div>
                    <div>
                     <span style="color:red">*</span> 仓库：
                      <el-select size="mini" style="width: 140px" v-model="detaildata.momwarehouseid" filterable clearable placeholder="仓库" @change="WareHouses_change">
                          <el-option  v-for="(item) in WareHousesdata"  :key="item.id" :label="item.momwarehousename"  :value="item.id">
                          </el-option>
                      </el-select>
                    </div>
                    <div>
                      <span style="color:red">*</span>工号：
                      <el-select size="mini" style="width: 140px" v-model="detaildata.momjobnumber" filterable clearable placeholder="工号" @change="momjobnumber_change">
                          <el-option  v-for="(item) in momjobnumberdata"  :key="item.id" :label="item.momjobnumber"  :value="item.momjobnumber">
                          </el-option>
                      </el-select>
                    </div>
                    <div>
                      <span style="color:red">*</span>部件图号：
                      <el-select size="mini" style="width: 140px" v-model="detaildata.mompartsdrawingnumber" filterable clearable placeholder="部件图号" @change="mompartsdrawingnumber_change">
                          <el-option  v-for="(item) in mompartsdrawingnumberList"  :key="item.id" :label="item.mompartsdrawingnumber"  :value="item.id">
                          </el-option>
                      </el-select>
                    </div>
                    <div>零件名称：{{ detaildata.mompartsdrawingname||'-' }}</div>
              </div>
             </div>
        </el-form>
          <VTable :isBorder="true" :columns="detailcolumns" @selection-change="handleSelectionChangedetail" @checkbox-change="handleRowClick_detail" @handleRowClick="handleRowClick_detail"  :handleRow="false" :Singlerow="false" isType="selection"  :height="tableHeight"  :table-data="detailtableData">
            <template slot="nums" slot-scope="scope">
              <el-input  @input="holeDiggingclick(scope)" size="mini" :disabled="scope.row.nums2<1" v-model="scope.row.nums" clearable style="width: 100%;" oninput="value=value.replace(/[^0-9]/g,'')"
            placeholder="请输入"></el-input>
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
    components: {
      modals, VTable
    },
    data() {
      return {
     
        momcomponentdrawing_loading:false,  //下拉框loading
        handleRowClickdata: {}, //主列表行点击数据
        datevalue: "", //选择日期的值
        // 新增前获取的基础数据
        detaildata:{
          momoutcode:'', //单据编号
          name_CHS:'',  //申请人员
          momdocumenttime:'',   //单据时间
          momteamname:'',   //所属班组
          mompartsdrawingname:'',// 部件名称
          mompartsdrawingnumber:'', //部件图号
          momjobnumber:'',   //工号
          momjobnumberid:'',  //工号ID
          momwarehouseid:'', //仓库id
          userId:'',  //人员ID
          teamId:'',  //班组ID
        },
        // 组列表筛选条件
        queryVo: {
          jobNumber:'',  //工号
          partNo:'',  //部件图号
          startTime:'',   //开始时间
          endTime:'',   //结束时间
          flag: "0", //状态0 待出库 1已出库
          pageIndex:1,
          pageSize:20
        },
        Processroute:{
            ssbjdh:'',  //部件图号
            drawing: "", //零件图号
            momcomponentname:'', //零件名称
            seqno: "", //层级码,
            momversionnumber:'',//版本
            momfilenumbers:'',  //工艺文件
        },
        detailtableData: [],  //弹窗列表数据
        detailtableData_ids:[], // 弹窗列表选中的数据
        WareHousesdata:[], //仓库下拉数据
        momjobnumberdata:[],  //工号下拉数据
        mompartsdrawingnumberList:[],  //部件图号下拉数据
        tableData: [], //主列表数据
        material_detail:[],  //子表明细数据
        selectData: [], //主列表选中的数据 
        columns: [
          {
            label: "单据编号",
            prop: "momoutcode",
            align: "center",
          },
          {
             label:'单据时间',
             prop:'momdocumenttime',
            align: "center",
          },
          {
            label:'单据状态',
            prop:'momdocumentstate',
            slot:'momdocumentstate',
            align: "center",
          },
          {
           label:'工号',
            prop:'momjobnumber',
            align: "center"
          },
          {
           label:'部件号',
            prop:'mompartsdrawingnumber',
            align: "center"
          },
          {
            label:'所属班组',
            prop:'momteamname',
            align: "center"
          },
          {
            label:'申请人',
            prop:'name_CHS',
            align: "center"
          },
        ],
        // 弹窗列表表头
        detailcolumns: [
          {
            label: "零件名称",
            prop: "compname",
            align: "center",
          },
          {
            label: "零件图号",
            prop: "drawing",
            align: "center",
          },
          {
            label: "库区",
            prop: "momreservoirareaname",
            align: "center",
          },
          {
            label: "货位",
            prop: "momgoodsallocation",
            align: "center",
          },
          {
            label: "规格",
            prop: "plmguige",
            align: "center",
          },
          {
            label: "材质",
            prop: "mrl",
            align: "center",
          },
          {
            label: "工艺路线",
            prop: "routeline",
            align: "center",
          },
          {
            label: "可用库存",
            prop: "currentinventory",
            align: "center",
          },
          {
            label: "已申领数",
            prop: "momapplynumber",
            align: "center",
          },
          {
            label: "可申领数",
            prop: "nums2",
            align: "center",
          },
          {
            label: "数量",
            slot: "nums",
            align: "center",
          },
        ],
        tableHeight: '',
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
       window.onresize = () => {
        return (() => {
          this.tableHeight = window.innerHeight - 290+'px'
        })()
      }
     },
    created() {
      this.tableHeight = window.innerHeight - 290+'px'
        this.loadData(); //获取主页面数据
    },
    methods: {
      // 选择筛选日期
      dateclick_change(e) {
          if (e) {
             this.queryVo.startTime=util.datachange2(e[0])+' '+'00:00:00'
             this.queryVo.endTime=util.datachange2(e[1])+' '+'23:59:59'
          }else{
            this.queryVo.startTime=''
             this.queryVo.endTime=''
          }
            this.loadData()
      },
 
      tableHeaderColor({ row, column, rowIndex, columnIndex }) {
        if (rowIndex === 0) {
          return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
        }
      },
      // 查看弹窗弹窗取消
      cancellation(e) {
           this.$refs.modal.handchange(false);
           this.detaildata.mompartsdrawingname=''
           this.detaildata.mompartsdrawingnumber=''
           this.detaildata.momjobnumber=''
           this.detaildata.momwarehouseid=''
           this.detailtableData=[]
      },
      // 弹窗确定
      saveclick(e) {
        if (!this.detaildata.momwarehouseid) {
            this.$message({ type: "error", message: "请选择仓库！" });
            return;
          }
          if (!this.detaildata.momjobnumber) {
            this.$message({ type: "error", message: "请选择工号！" });
            return;
          }
          if (!this.detaildata.mompartsdrawingnumber) {
            this.$message({ type: "error", message: "请选择部件图号！" });
            return;
          }
          if(this.detailtableData_ids.length==0){
            this.$message({ type: "error", message: "请选择需要提交的数据！" });
            return;
          }
          for (let index = 0; index < this.detailtableData_ids.length; index++) {
            if(this.detailtableData_ids[index].nums<1){
              this.$message({ type: 'error', message: '数量不能为空或者小于1' });return
            }
          }
          let arrlist=[]
          this.detailtableData_ids.forEach(item=>{
            arrlist.push({
              momPartList: item.mompartlist,
              momNumber: item.nums + '',
              bbId: item.id
            })
          })
          let item=this.detaildata
          let datas={
            momOutCode: item.momoutcode,  //单据编号
            ckId: item.momwarehouseid,  //仓库id
            momHandledBy: item.userId,  //人员id
            momTeamId: item.teamId,  //班组id
            momProductionPlan: item.momjobnumberid,   //工号id
            childDataList: arrlist,
            momJobNumber:item.momjobnumber,  //工号
            momPartDrawingNo: item.mompartsdrawingname,  //部件图号
          }
        let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/insertData", datas).then((res) => {
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message({ type: 'success', message: '提交成功!' });
              this.cancellation()
              setTimeout(() => {
                this.loadData()
              }, 500);
            } else {
              this.tableData = [];
              this.$message({ type: 'error', message: res.data.info || '执行失败！'+res.data.status });
            }
          } else {
            this.tableData = [];
          }
        });
      },

      // 输入处理0开头的方法
      holeDiggingclick(scope) {
        let e=scope.row
        if (e.nums > 0) {
          var str = e.nums.toString(); // 将数字转换为字符串
          e.nums = str.replace(/^0+/, ''); // 使用正则表达式替换掉前导零
          if (e.nums > e.nums2) {
            this.$message({ type: 'error', message: '当前输入的数量不能大于' + e.nums2 });
            setTimeout(() => {
              e.nums = '1'
            }, 500);
          }
        }
      },
      // 部件图号选择事件
      mompartsdrawingnumber_change(e){
        this.detaildata.mompartsdrawingname=''
        this.detailtableData=[]
        if(e){
          this.mompartsdrawingnumberList.forEach(item=>{
            if(e==item.id){
              this.detaildata.mompartsdrawingname=item.mompartsdrawingname
            }
          })
          this.getComponentData(e)
        }
      },
       // 选择工号事件
       momjobnumber_change(e){
        if(e){
          this.detaildata.mompartsdrawingnumber=''
          this.getPartsDrawingNumber(e)
          this.momjobnumberdata.forEach(item=>{
            if(e==item.momjobnumber){
              this.detaildata.momjobnumberid=item.id
            }
          })
        }else{
          this.detailtableData=[]
          this.mompartsdrawingnumberList=[]
          this.detaildata.mompartsdrawingnumber=''
          this.detaildata.mompartsdrawingname=''
        }
      },
      // 选择仓库事件
      WareHouses_change(e){
         this.momjobnumberdata=[]
         this.detailtableData=[]
          this.mompartsdrawingnumberList=[]
          this.detaildata.mompartsdrawingnumber=''
          this.detaildata.momjobnumber=''
          this.detaildata.mompartsdrawingname=''
        if(e){
          this.getProductionOrder(e)
        }

      },
      //获取弹窗底部列表
      getComponentData(e) {
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getComponentData",{
          ckId: this.detaildata.momwarehouseid,
          productionOrderId: e,
          partDrawingNumber: '',
          processRoute: ''
        }).then((res) => {
            if (res.status == 200) {
              if (res.data.status == 200) {
                if(res.data.data){
                  res.data.data.forEach(item=>{
                        if(Number(item.currentinventory)-Number(item.momapplynumber)<=0){
                          item.nums = 0
                          item.nums2 = 0
                          item.selectdisable = true  //禁用选择框
                        }else{
                          item.selectdisable = false
                          item.nums = Number(item.currentinventory)-Number(item.momapplynumber)
                          item.nums2 = Number(item.currentinventory)-Number(item.momapplynumber)
                        }
                  })
                }
                  this.detailtableData=res.data.data
                } else {
                  this.detailtableData=[]
                  this.$message({ type: 'error', message: res.data.info || '执行失败！'+res.data.status });
                }
              } 
          });
      },
      // 根据工号获取部件图号
      getPartsDrawingNumber(id) {
        this.$http.get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getPartsDrawingNumber/"+id,{}).then((res) => {
            if (res.status == 200) {
              if (res.data.status == 200) {
                  this.mompartsdrawingnumberList=res.data.data||[]
                } else {
                  this.mompartsdrawingnumberList=[]
                  this.$message({ type: 'error', message: res.data.info || '执行失败！'+res.data.status });
                }
              } 
          });
      },
      // 工号去重
      uniqueById(array) {
          const map = new Map();
          return array.filter(obj => !map.has(obj.momjobnumber) && map.set(obj.momjobnumber, 1));
      },
       //根据仓库ID获取工号下拉数据  
       getProductionOrder(id) {
        this.$http.get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getProductionOrder/"+id,{}).then((res) => {
            if (res.status == 200) {
              if (res.data.status == 200) {
                let datalist=res.data.data.filter(item=>item.id)
                let uniqueArray = this.uniqueById(datalist);
                  this.momjobnumberdata=uniqueArray
                } else {
                  this.momjobnumberdata=[]
                  this.$message({ type: 'error', message: res.data.info || '执行失败！'+res.data.status });
                }
              } 
          });
      },
      //获取仓库下拉数据  
      getWareHouses() {
        this.$http.get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getWareHouses",{}).then((res) => {
            if (res.status == 200) {
              if (res.data.status == 200) {
                  this.WareHousesdata=res.data.data||[]
                } else {
                  this.WareHousesdata=[]
                  this.$message({ type: 'error', message: res.data.info || '执行失败！'+res.data.status });
                }
              } 
          });
      },
      //获取新增基础的数据  
      getDefaultInfo() {
        this.$http.get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultInfo",{}).then((res) => {
            if (res.status == 200) {
              if (res.data.status == 200) {
                let {momOutCode,teamName,userName,teamId,userId}=res.data.data
                  this.detaildata.momoutcode = momOutCode;
                  this.detaildata.teamId = teamId;
                  this.detaildata.userId = userId;
                  this.detaildata.momteamname = teamName;
                  this.detaildata.name_CHS = userName
                  this.detaildata.momdocumenttime=util.datachange2()
                } else {
                  this.$message({ type: 'error', message: res.data.info || '执行失败！'+res.data.status });
                }
              } 
          });
      },
      // 获取申领明细数据
      getDetailData() {
        this.loading = true;
        this.$http.get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDetailData/"+this.handleRowClickdata.id,)
          .then((res) => {
            this.loading = false;
            if (res.status == 200) {
            if (res.data.status == 200) {
              this.material_detail = res.data.data.detailChildVos||[];
            } else {
              this.material_detail = [];
              this.$message({ type: 'error', message: res.data.info || '查询数据失败！'+res.data.status });
            }
          } else {
            this.material_detail = [];
          }
          });
      },
      // 获取主列表数据方法
      loadData(e) {
        if(e==1){this.isPagination.pageNumber=1}
        this.queryVo = util.funtrim(this.queryVo);
        this.queryVo.pageIndex=this.isPagination.pageNumber
         this.queryVo.pageSize=this.isPagination.pageSize
        this.handleRowClickdata={}
        this.material_detail=[]
        let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getMainListData", this.queryVo).then((res) => {
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.tableData = res.data.data||[];
              this.isPagination.total=Number(res.data.total)
            } else {
              this.tableData = [];
              this.isPagination.total=0
              this.$message({ type: 'error', message: res.data.info || '查询数据失败！'+res.data.status });
            }
          } else {
            this.tableData = [];
          }
        });
      },
    
      // 新增零件申领
      inspectclick(e) {
        this.getDefaultInfo()
        this.getWareHouses();
        this.$refs.modal.handchange(true);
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
        this.getDetailData()
      },
      // 弹窗列表选中的数据
      handleSelectionChangedetail(e){
        this.detailtableData_ids=e
      },  
    //   弹窗列表行点击事件
    handleRowClick_detail(row){
      
    },
      // 重置主列表筛选条件
      resetForm() {
        this.queryVo=util.resetForm(this.queryVo)
        this.queryVo.flag = "0",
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
    padding: 15px !important;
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
  
  .header_view>div {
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