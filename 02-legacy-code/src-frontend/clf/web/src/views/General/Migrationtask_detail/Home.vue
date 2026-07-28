<template>
    <div   >
       <!-- 搜索栏-->
       <div class=" f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted" style="position: relative;">
            <div >
              <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                <div class="flex header_view">
                  <div>
                    任务编号：
                    <el-input style="width: 120px"  v-model="queryVo.taskid" clearable @keyup.enter.native="loadData(1)" placeholder="任务编号" size="mini"></el-input>
                  </div>
                  <div>
                    物料名称：
                    <el-input style="width: 120px"  v-model="queryVo.materialname" clearable @keyup.enter.native="loadData(1)" placeholder="物料名称" size="mini"></el-input>
                  </div>
                  <div>
                    物料编号：
                    <el-input style="width: 120px"  v-model="queryVo.materialcode" clearable @keyup.enter.native="loadData(1)" placeholder="物料编号" size="mini"></el-input>
                  </div>    
                  <div>
                    所属仓库：
                    <el-input style="width: 120px"  v-model="queryVo.warehouse" clearable @keyup.enter.native="loadData(1)" placeholder="所属仓库" size="mini"></el-input>
                  </div>
                  <div>
                    操作人员：
                    <el-input style="width: 120px"  v-model="queryVo.username" clearable @keyup.enter.native="loadData(1)" placeholder="操作人员" size="mini"></el-input>
                  </div>
                <div>
                  单据时间：
                  <el-date-picker size="mini" @change="dateclick_change"  v-model="datevalue" type="daterange"
                    range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期">
                  </el-date-picker>
                </div>
              </div>
              </el-form>
            </div>
      </div>
      <!-- 主页表格 -->
      <div class="f-page-main ">
        <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>{{tabsdataList[type_index].name}}</h4>
          </div>
          <div class="fx fx-group" >
            <el-button size="small" :disabled="selectData.length==0" @click="inspectclick(1)">检修完成</el-button>
            <el-button size="small" :disabled="selectData.length==0" @click="inspectclick(2)">报废</el-button>
          </div>
        </div>
        <!-- 表格主体 checkbox-->
        <div class="table-body fx-fill">
          <VTable
              :isBorder="true"
              :handleRow="true"
              isType=""
              :Singlerow="true"
              :columns="columns"
              ref="multipleTable"
              :height="tableHeight"
              :table-data="tableData"
              @checkbox-change="handleRowClick"
            @handleRowClick="handleRowClick"
              :isPagination="isPagination"
              @handlePageSize="handlePageSize"
              @handlePageNumber="handlePageNumber"
              @selection-change="handleSelectionChange"
            >
            
            <template slot="taskStatus" slot-scope="{ row }">
              <span v-if="row.taskStatus == '0'">待报检</span>
              <span v-if="row.taskStatus == '1'">已报检</span>
              <span v-if="row.taskStatus == '2'">已派工</span>
              <span v-if="row.taskStatus == '3'">录入已完工</span>
              <span v-if="row.taskStatus == '4'">评片已完</span>
            </template>
        </VTable>
        </div>
      </div>
    
    </div>
  </template>
  
  <script>
  import modals from '@/components/modal/modal.vue';
  import util from '@/utils/utils.js';
  import VTable from "@/components/Table_Component/Table_Component.vue";
  export default {
    name: 'HomeView',
    components: {
      modals,VTable,
    },
    data(){
      return{
        activeName:'移库任务明细',
        tabsdataList:[{id:'1',name:'移库任务明细' }],
        type_index:0,
        declarantTime:[],  //报检筛选日期
        datevalue:[],   //选择日期的值
        handleRowClickdata:{},   //主列表行点击数据
        // 检查完成 参数
        templatedata:{
          TemplateType:'',  //模版类型
          weldingQcTaskType:'',  //探伤类型
          PartType:'',   //部件类型
          qcTemplateName:'',   //模版名称
        },
      // 主列表筛选条件
      queryVo: {
        'taskid':'',  //任务编号
        "freightspace":'',   //货位
        "materialcode": "",  //物料编码/图号
        "materialname": "",  //物料名称
        "pageNumber": 1, 
        "pageSize": 20,
        "warehouse": "",   //仓库
        'starttime':'',
        'endtime':''
      },
      tableData: [],   //主列表数据
      selectData: [],   //主列表选中的数据
      columns_data: [
          {
            label: "任务编号",
            // sortable:true,
            prop: "taskid",
            width:'140',
            align: "center",
          },
          {
            label: "所属仓库",
            width:'140',
            prop: "warehousename",
            align: "center",
          },
          {
            label: "物料类型",
            prop: "materialtype",
            width:'100',
            align: "center",
          },
          {
            label: "物料名称",
            width:'160',
            prop: "materialname",
            align: "center",
          },
          {
            label: "物料编号/图号",
            prop: "materialcode",
            width:'140',
            align: "center",
          },
          {
            label: "型号",
            prop: "modelnumber",
            width:'160',
            align: "center",
          },
          {
            label: "规格",
            prop: "specification",
            width:'100',
            align: "center",
          },
          {
            label: "单位",
            prop: "unit",
            width:'100',
            align: "center",
          },
          {
            label: "移出库区",
            prop: "reservoirareanameout",
            width:'130',
            align: "center",
          },
          {
            label: "移出货位",
            width:'100',
            prop: "freightspaceoutname",
            align: "center",
          },
          {
            label: "移入库区",
            width:'100',
            prop: "freightspacename",
            align: "center",
          },
          {
            label: "移入货位",
            width:'100',
            prop: "reservoirareaname",
            align: "center",
          },
          {
            label: "数量",
            width:'100',
            prop: "movenumber",
            align: "center",
          },
          {
            label: "操作人员",
            prop: "username",
            width:'100',
            align: "center",
          },
          {
            label: "移库时间",
            prop: "datatime",
            width:'160',
            align: "center",
          },
      ],
      tableHeight:'',
      columns:[],   //默认第一个的表格字段
      disabled: false,   //按钮禁用
      loading:false,
      // 主列表分页参数
      isPagination: {
          pageNumber: 1,
          pageSize: 20,
          pageSizeOptions: [ 20, 30, 50, 100],
          total: 0,
        },
    } 
  } ,
    computed: {
     
    },
    watch: {
      
    },
    mounted() {
       // 监听浏览器窗口变化，动态计算表格高度，
      window.onresize = () => {
        return (() => {
          this.tableHeight = window.innerHeight - 170+'px'
        })()
      }
    },
    created () { 
       this.tableHeight = window.innerHeight - 170+'px'
      this.datevalue=[util.getStartTime(),util.getEndTime()]
      this.columns=this.columns_data
      this.loadData();   //获取主页面数据
    },
    methods: {
      // 顶部tab切换
      handleClick(tab, event) {
        this.type_index=tab.index
        if(tab.index==0){
          this.columns=this.columns_data
        }
      },
    
      tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
      },
  
      // 选择筛选日期
      dateclick_change(e) {
        if (e) {
          this.declarantTime=[util.datachange2(e[0])+' '+'00:00:00',util.datachange2(e[1])+' '+'59:59:59']
        }else{
          this.declarantTime=[]
        }
          this.loadData()
      },
  
  
      // 获取主列表数据方法 
      loadData (e) {
        if(e==1){this.isPagination.pageNumber=1}
        this.queryVo.starttime=this.datevalue?util.datachange2(this.datevalue[0]):'',
        this.queryVo.endtime=this.datevalue?util.datachange2(this.datevalue[1]):'',
        this.queryVo.pageNumber=this.isPagination.pageNumber,
        this.queryVo.pageSize=this.isPagination.pageSize
        let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Tooling/queryMoveLibrary",this.queryVo).then((res) => {
            this.$nextTick(() => {loadingInstance.close();}); 
            if(res.status==200&&res.data.code==200){
              this.handleRowClickdata={};    //清空行点击事件的数据、
              this.tableData = res.data.data.pageMoveLibraryList
              this.isPagination.total=res.data.data.total
            }else{
              this.tableData = [];
              this.$message({type: "error", message: res.data.msg});
            }
        });
      },
   
    // 报检  派工  生成报告
    inspectclick(e) {
        if (e == 1) {
          // this.$refs.modalpaigong.handchange(true);
        } else if(e==2){
          this.$message({
                type: "error",
                message: "功能开发中，敬请期待！",
              });
        }
    },
   
      // 主列表行点击事件
      handleRowClick(row){
        if (!row.isChecked) {
          this.tableData.map((item) => {
            if (item.id != row.id) {
              this.$set(item, "isChecked", false);
            }else{
              this.$set(item, "isChecked", true);
            }
          });
        } 
       
        this.handleRowClickdata = row;
      },
     
       // 重置主列表筛选条件
       resetForm () {
        this.declarantTime=[],
        this.datevalue = ""
        this.queryVo=util.resetForm(this.queryVo)
        this.loadData(1)
      },
      //主列表 一页显示条数  
      handlePageSize(e) {
        this.isPagination.pageSize = e;
        this.loadData(1)
      },
      // 主列表 页码
      handlePageNumber(e) {
        this.isPagination.pageNumber = e;
        this.loadData()
      },
      // 获取选中的ids
      handleSelectionChange(e) {
        this.selectData=e
      },
    }
  }
  </script>
  <style>
  .el-tabs_view{
    position: absolute;
    top: 0;
    left: 50%;
    transform: translate(-50%,-0%);
  }
  .pagination_view{
      width: 100%;
      padding-top: 10px;
      display: flex;
      position: relative;
      justify-content: flex-end;
  }
  .header_view{
     flex-wrap: wrap;
     width: 99%;
     margin: auto;
     /* padding-bottom: 20px; */
  }
  .header_view>div{
    margin-right:15px ;
    margin-bottom: 10px;
  }
  .bujian_header > div > span:nth-child(1) {
    font-weight: 500;
    font-size: 16px;
  }
  .bujian_header > div {
    padding-bottom: 15px;
    width: 20%;
  }
  .bujian_headers{
    padding: 15px 0;
    width: 100%;
    display: flex;
    justify-content: flex-start;
    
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
  .el-table--mini{
    font-size: 13px;
  }
  .el-table__empty-text{
    line-height: 200px;
  }
  
  </style>