<template>
  <div>
    <!-- 搜索栏-->
    <div class=" f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%;">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              工号：
              <el-input style="width: 130px" v-model="queryVo.jobNumber" clearable @keyup.enter.native="loadData(1)"
                placeholder="工号" size="mini"></el-input>
            </div>
            <div>
              部件图号：
              <el-input style="width: 130px" v-model="queryVo.partDrawingNumber" clearable
                @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
            </div>
            <div>
              批次/流程号：
              <el-input style="width: 130px" v-model="queryVo.assemblyBatchNo" clearable
                @keyup.enter.native="loadData(1)" placeholder="批次/流程号" size="mini"></el-input>
            </div>
            <div>
              探伤节点：
               <el-select style="width: 130px"  v-model="queryVo.flawNode" @change="loadData(1)" clearable size="mini"
                placeholder="探伤节点">
                <el-option label="热处理前" value="热处理前"></el-option>
                <el-option label="热处理后" value="热热处理后处理前"></el-option>
                <el-option label="水压前" value="水压前"></el-option>
                <el-option label="水压后" value="水压后"></el-option>
                <el-option label="返修后" value="返修后"></el-option>
              </el-select>
            </div>
            <div>
              探伤方式：
              <el-select style="width: 130px"  v-model="queryVo.flawType" @change="loadData(1)" clearable size="mini"
                placeholder="探伤方式">
                <el-option v-for="item in tslxList" :key="item.value" :label="item.label" :value="item.label">
                </el-option>
              </el-select>
            </div>
            <div>
              焊缝编号：
              <el-input style="width: 130px" v-model="queryVo.weldCode" clearable @keyup.enter.native="loadData(1)"
                placeholder="焊缝编号" size="mini"></el-input>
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
    <!-- 主页表格 -->
    <div class="main-table">
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>101探伤报检</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick(1)">报检</el-button>
          <el-button size="small" :disabled="selectData.length == 0 " @click="inspectclick(2)">委托计划下发</el-button>
        </div>
      </div>
      <!-- 表格主体-->
      <div class="table-body fx-fill">
        <VTable :isBorder="true" :handleRow="true" isType="selection" :columns="columns" 
          ref="multipleTable" :height="tableHeight" :table-data="tableData" @handleRowClick="handleRowClick"
          :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange">
          <template slot="delegatePlan" slot-scope="{ row }">
             <el-tag type="success" size="mini" v-if="row.delegatePlan == 1" effect="dark">已计划</el-tag>
             <el-tag type="warning" size="mini" v-else effect="dark">未计划</el-tag>
          </template>
          <template slot="qualified" slot-scope="{ row }">
              <el-tag type="success" size="mini" v-if="row.qualified == 0 || row.qualified == null" effect="dark">合格</el-tag>
              <el-tag type="danger" size="mini" v-else-if="row.qualified == 1" effect="dark">不合格</el-tag>
              <el-tag type="" size="mini" v-else effect="dark">未检</el-tag>
          </template>
          <!-- 报检日期 -->
          <template slot="declarantTime" slot-scope="{ row }">
            <span>{{
              row.declarantTime ? row.declarantTime.substring(0, 10) : "-"
            }}</span>
          </template>
          <!-- 派工日期 -->
          <template slot="dispatchTime" slot-scope="{ row }">
            <span>{{
              row.dispatchTime ? row.dispatchTime.substring(0, 10) : "-"
            }}</span>
          </template>
          <template slot="action" slot-scope="{ row }">
            <el-button size="small" @click.stop="printclick(row)">查看排料图</el-button>
          </template>
        </VTable>
      </div>
    </div>
   <!-- 排料图查看列表 -->
    <el-dialog
      title="排料图查看"
      :close-on-click-modal="false"
      :visible.sync="dialogVisible"
      width="90%"
      top="4vh"
      :before-close="handleClose"
    >
      <el-table
        :data="markerList"
        :border="true"
        :header-cell-style="tableHeaderColor"
        :height="tableHeight2"
        ref="detailref"
        header-row-class-name="table-title"
        stripe
        @row-click="detailrowclick"
        @selection-change="(e) => detailrowclickChange(e)"
      >
        <el-table-column
          type="selection"
          align="center"
          width="45"
        ></el-table-column>
        <el-table-column align="center" type="index" width="50" label="序号">
        </el-table-column>
        <el-table-column
          align="center"
          width="120"
          label="零件图号"
          prop="momcomponentdrawingno"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="120"
          label="流程号"
          prop="momcodenumber"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="120"
          label="材质"
          prop="mommaterial"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="120"
          label="规格"
          prop="momspecification"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="120"
          label="排料状态"
          prop="layoutstatus"
          resizable
        >
          <template slot-scope="{ row }">
            <el-tag size="mini" type="" effect="dark" v-if="row.layoutstatus == 0"
              >未排料</el-tag
            >
            <el-tag size="mini" type="success" effect="dark" v-if="row.layoutstatus == 1"
              >已排料</el-tag
            >
            <el-tag size="mini" type="warning" effect="dark" v-if="row.layoutstatus == 2"
              >待审批</el-tag
            >
          </template>
        </el-table-column>
        <el-table-column
          align="center"
          width="140"
          label="是否生成焊缝 "
          prop="momissynchf"
          resizable
        >
          <template slot-scope="{ row }">
            <el-tag size="mini"  type="success" effect="dark" v-if="row.momissynchf == 1"
              >是</el-tag
            >
            <el-tag size="mini" type="warning" effect="dark" v-else>否</el-tag>
          </template>
        </el-table-column>
        <el-table-column
          align="center"
          width="140"
          label="是否生成派工单 "
          prop="momisgeneratedispatchorder"
          resizable
        >
          <template slot-scope="{ row }">
            <el-tag size="mini"
              type="success"
              effect="dark"
              v-if="row.momisgeneratedispatchorder == 1"
              >是</el-tag
            >
            <el-tag size="mini" type="warning" effect="dark" v-else>否</el-tag>
          </template>
        </el-table-column>
        <el-table-column
          align="center"
          width="140"
          label="是否生成订单 "
          prop="momisgenerateorder"
          resizable
        >
          <template slot-scope="{ row }">
            <el-tag size="mini"
              type="success"
              effect="dark"
              v-if="row.momisgenerateorder == 1"
              >是</el-tag
            >
            <el-tag size="mini" type="warning" effect="dark" v-else>否</el-tag>
          </template>
        </el-table-column>
        <el-table-column
          align="center"
          width="140"
          label="是否生成分批 "
          prop="momisgenerateorderbatch"
          resizable
        >
          <template slot-scope="{ row }">
            <el-tag size="mini"
              type="success"
              effect="dark"
              v-if="row.momisgenerateorderbatch == 1"
              >是</el-tag
            >
            <el-tag size="mini" type="warning" effect="dark" v-else>否</el-tag>
          </template>
        </el-table-column>
        <el-table-column
          align="center"
          width="90"
          label="排料人"
          prop="nester"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="160"
          label="排料时间"
          prop="nesttime"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="90"
          label="审核人"
          prop="momapprover"
          resizable
        >
        </el-table-column>
        <el-table-column
          align="center"
          width="160"
          label="审核时间"
          prop="momapproverdate"
          resizable
        >
        </el-table-column>
      </el-table>
      <span slot="footer" class="dialog-footer">
        <el-button class="btn" size="mini" @click="handleClose">取消</el-button>
        <el-button size="mini" class="btn bgcolor" @click="saveclick" :loading="loading"
          >预览</el-button
        >
      </span>
    </el-dialog>
    <!-- 打印预览弹窗 -->
    <print ref="printdialog"></print>
  </div>
</template>

<script>
import modals from '@/components/modal/modal.vue';
import util from '@/utils/utils.js';
import print from "@/components/print/print.vue";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: 'HomeView',
  components: {
    modals, VTable,print,
  },
  data() {
    return {
      markerList: [], //已排料数据
      material_detailids: [], //排料图查看列表选中的数据
      dialogVisible: false, //排料图查看弹窗
      tslxList: [],  //探伤方式下拉数据
      // 筛选状态下拉数据
      statusdata: [{
        value: '0',
        label: "待报检",
      }, {
        value: '1',
        label: "已报检",
      }, {
        value: '2',
        label: "已派工",
      }, {
        value: '3',
        label: "录入已完工",
      }, {
        value: '4',
        label: "评片已完工",
      }],   //状态选择下拉数据
      // 主列表筛选条件
      queryVo: {
        qcTaskType: ['1','9','7','8'],   //必传参数
        zzpId: 'null',
        assemblyBatchNo: '', //批次/流程号
        jobNumber: '',   //工号
        projectName: '',   //项目名称
        partDrawingNumber: '',   //部件图号
        generateQcReport: '',  //是否生成报告
        partDrawingName: '',   //部件名称
        flawNode: '',  //探伤节点
        flawType: '',   //探伤方式
        weldTypeName: '',   //焊缝类型
        weldCode: '',  //焊缝编号
        // taskStatus: '11',   //状态 0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完 11生产未完工
        // pagination:{}
      },
      declarantTime:[],
      tableData: [],   //主列表数据
      selectData: [],   //主列表选中的数据
      columns: [
         {
          label: "委托计划",
          align: "center",
          width: '100',
          slot: "delegatePlan",
        },
        {
          label: "检验结果",
          width: "80",
          slot: "qualified",
          align: "center",
        },
        {
          label: "工号",
          width: '100',
          // sortable: true,
          prop: "jobNumber",
          align: "center",
        },
        {
          label: "部件图号",
          width: '110',
          prop: "partDrawingNumber",
          align: "center",
        },
        {
          label: "批次/流程号",
          width: '110',
          prop: "assemblyBatchNo",
          align: "center",
        },
        {
          label: "焊缝类型",
          width: '110',
          prop: "weldTypeName",
          align: "center",
        },
        {
          label: "焊接方法",
          width: '80',
          prop: "weldingMethod",
          align: "center",
        },
        {
          label: "焊缝编号",
          width: '110',
          // sortable: true,
          prop: "weldCode",
          align: "center",
        },
        {
          label: "探伤节点",
          width: '80',
          prop: "flawNode",
          align: "center",
        },
        {
          label: "探伤方式",
          width: '80',
          prop: "flawType",
          align: "center",
        },
        {
          label: "工序名称",
          width: '100',
          prop: "flawProcessName",
          align: "center",
        },
        {
          label: "母材材质",
          width: '140',
          prop: "baseMetal",
          align: "center",
        },
        {
          label: "母材外径",
          width: "90",
          prop: "baseMetalDiameter",
          align: "center",
        },
        {
          label: "母材壁厚",
          width: "90",
          prop: "baseMetalThickness",
          align: "center",
        },
        {
          label: "子材材质",
          width: "150",
          prop: "sonMetal",
          align: "center",
        },
        {
          label: "子材外径",
          width: "90",
          prop: "sonMetalDiameter",
          align: "center",
        },
        {
          label: "子材壁厚",
          width: "90",
          prop: "sonMetalThickness",
          align: "center",
        },
        {
          label: "母材零件图号",
          width: "110",
          prop: "pDrawingNumber",
          align: "center",
        },
        {
          label: "子材零件图号",
          width: "110",
          prop: "sDrawinglNumber",
          align: "center",
        },
        
        {
          label: "检验标准",
          width: '125',
          prop: "qcStandardName",
          align: "center",
        },
        {
          label: "报检时间",
          width: '110',
          sortable: true,
          prop: "declarantTime",
          align: "center",
        },
        {
          label: "报检人",
          width: '100',
          sortable: true,
          prop: "declaranter",
          align: "center",
        },
        {
          label: "派工日期",
          sortable: true,
          width: '110',
          prop: "dispatchTime",
          align: "center",
        },
        {
          label: "派工人",
          width: '100',
          sortable: true,
          prop: "dispatchWorker",
          align: "center",
        },

        {
          label: "执行人员",
          width: '110',
          sortable: true,
          prop: "currentWorker",
          align: "center",
        },
         {
          label: "操作",
          align: "center",
          width: '120',
          fixed: 'right',
          slot: "action",
        },
      ],
      loading: false,
      tableHeight:'',
      tableHeight2:'',
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 50,
        pageSizeOptions: [ 50, 100,150,200],
        total: 0,
      },
    
    }
  },
  computed: {

  },
  watch: {

  },
  mounted() {
    // 监听浏览器窗口变化，动态计算表格高度，
	window.onresize = () => {
		return (() => {
			this.tableHeight = window.innerHeight - 170+'px'
      this.tableHeight2 = window.innerHeight - 255+'px'
		})()
	}
  },
  created() {
    this.tableHeight = window.innerHeight - 170+'px'
    this.tableHeight2 = window.innerHeight - 255+'px'
    this.loadData();   //获取主页面数据
    this.get_tslxListdata();   //获取探伤方式数据
  },
  methods: {
      // 拼法详情行点击事件
    detailrowclick(row) {
      this.markerList.forEach((item) => {
        if (item.id == row.id) {
          this.$nextTick(() => {
            this.$refs.detailref.toggleRowSelection(item, true);
          });
        } else {
          this.$nextTick(() => {
            this.$refs.detailref.toggleRowSelection(item, false);
          });
        }
      });
    },
    // 拼法详情选中的数据
    detailrowclickChange(e) {
      this.material_detailids = e;
    },
       tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
     // 排料图查看弹窗 预览按钮
    saveclick() {
      if (this.material_detailids.length == 0) {
        this.$message({ message: "请选择数据进行预览", type: "error" });
        return;
      }
      this.$refs.printdialog.print_close(true);
      let ids = [];
      this.material_detailids.forEach((item) => {
        ids.push(item.id);
      });
      this.$refs.printdialog.queryPrintDataByPljlbIds(ids.join(","));
      return;
    },
    // 排料图查看取消事件
    handleClose() {
      this.dialogVisible = false;
      this.markerList = [];
    },
    // 点击排料图查看
    async printclick(row) {
      const loading = this.$loading({
        lock: true,
        text: "获取中...",
        spinner: "el-icon-loading",
      });
      this.$http.get(
        "/api/dgmompt/dgmomgl/v1.0/Material/getSpellingData?momjobnumber=" +
          row.jobNumber +
          "&mompartdrawno=" +
          row.partDrawingNumber,
      ).then((res) => {
         loading.close();
        if (res.status == 200) {
          if (res.data.status == 200 ) {
            if(res.data.data && res.data.data.length > 0){
              this.markerList = res.data.data||[];
              this.dialogVisible = true;
            }else{
              this.$message({ message: "暂无数据可查看！", type: "error" });
            }
          } else {
            this.$message({ message: res.data.info, type: "error" });
          }
        }
      })
        loading.close();
      
    },
    // 获取探伤类型下拉数据
    get_tslxListdata() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmtsmethodz_frm/extension/filter", this.$axiosdata()).then((res) => {
        if (res.status == 200) {
          let arr = []
          res.data.returnValue.result.forEach(item => {
            arr.push({
              value: item.id,
              label: item.momTsMethod
            })
          })
          this.tslxList = arr
        }
      });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) { this.isPagination.pageNumber = 1 }
      this.queryVo = util.funtrim(this.queryVo);
      let datearr = []
      if (this.declarantTime.length > 0) {
        datearr = [{
          name: 'declarantTime',
          value: this.declarantTime[0],
          Compare: 3
        }, {
          name: 'declarantTime',
          value: this.declarantTime[1],
          Compare: 5
        }]
      }
      let data = {
        datalist: [],
        SortConditions:[],
        IsUsePagination: true,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      if (datearr.length > 0) {
        data.datalist = datearr
      }
      for (var i in this.queryVo) {
      
        if (this.queryVo[i]) {
          if(i!='qcTaskType'){
              data.datalist.push({
              name: i,
              value: this.queryVo[i],
              Compare: i == 'assemblyBatchNo' || i == "jobNumber" || i == "projectName" || i == "partDrawingNumber" || i == "partDrawingName" || i == "flawNode" || i == "weldTypeName" ? 7 : 0,
            });
          }
        }

      }
      data.datalist.forEach(item => {
        if (item.name == 'zzpId') {
            item.Compare = 12
        }
      })
      let idslist = this.queryVo.qcTaskType
      idslist.forEach((item,index) => {
       
        if(index == 0){
          data.datalist.push({
          name: 'qcTaskType',
          value: item,
          Compare: 0,
          Expresstype: 0,
          Relation: '2',
          Lbracket: '(',
        });
        }else if(index == idslist.length - 1){
          data.datalist.push({
          name: 'qcTaskType',
          value: item,
          Compare: 0,
          Expresstype: 0,
          Relation: '1',
          Rbracket: ')',
        });
        }else{
          data.datalist.push({
          name: 'qcTaskType',
          value: item,
          Relation: '2',
          Compare: 0,
          Expresstype: 0,
        });
        }
       
      })
      data.SortConditions = [
        {
          "sortField": "assemblyBatchNo",
          "sortType": "Asc"
        },
        {
          "sortField": "weldTypeName",
          "sortType": "Asc"
        },
        {
          "sortField": "weldCode",
          "sortType": "Asc"
        },
        {
          "sortField": "flawNode",
          "sortType": "Asc"
        }
      ]
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.handleRowClickdata = {};    //清空行点击事件的数据
          res.data.returnValue.result.forEach(item => {
            item.declarantTime = item.declarantTime ? util.datachange2(item.declarantTime) : ''
            item.dispatchTime = item.dispatchTime ? util.datachange2(item.dispatchTime) : ''
          })
          this.tableData = res.data.returnValue.result
          this.material_detail = []
          this.isPagination.total = res.data.returnValue.pagination.totalCount
        } else {
          this.tableData = [];
        }
      });
    },
   
    // 1报检  2委托计划下发
    inspectclick(e) {
  
       let [ids, idslist] = [[], []];
        for (let index = 0; index < this.selectData.length; index++) {
          ids.push(this.selectData[index].id.split(","));
        }
        ids.forEach(item => {
          item.forEach(item2 => {
            idslist.push({id: item2})
          })
        })
      if (e == 1) {
        this.$confirm("是否将已选中的数据进行报检操作?", "提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
           let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/batchEdit/taskStatus", idslist).then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status != 500) {
              this.$message({ type: "success", message: "报检成功!" });
              setTimeout(() => {
                this.inspectclick(2)
              }, 300);
            }
          });
        })
          .catch(() => { });
      } else if (e == 2) {
          let idarr=idslist.map(item=>item.id)
           let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/delegatePlan101", idarr).then((res) => {
            this.$nextTick(() => {loadingInstance.close();});
            if (res.status != 500) {
              this.$message({ type: "success", message: "委托计划成功!" });
              setTimeout(() => {
                this.loadData();
              }, 500);
            }
          });
      } 
    },

    // 主列表行点击事件
   handleRowClick(row) {
  this.handleRowClickdata = row

  // 🔥 只做一件事：清空 + 选中匹配的其他行
  // 绝对不要手动选中当前行！
  this.$nextTick(() => {
    // 清空所有选择
    this.$refs.multipleTable.$refs.multipleTable.clearSelection()
    // 循环选中匹配行
    this.tableData.forEach(item => {
      if (
        row.jobNumber === item.jobNumber &&
        row.partDrawingNumber === item.partDrawingNumber &&
        item.dispatchOrderId?.dispatchOrderId_componentDrawingNumber === row.dispatchOrderId?.dispatchOrderId_componentDrawingNumber &&
        row.assemblyBatchNo === item.assemblyBatchNo &&
        row.weldTypeName === item.weldTypeName &&
        row.flawNode === item.flawNode &&
        item.weldCode === row.weldCode
      ) {
        this.$refs.multipleTable.$refs.multipleTable.toggleRowSelection(item, true)
      }
    })
  })
},
    // 重置主列表筛选条件
    resetForm() {
      this.declarantTime = [],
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
      this.selectData = e
    },
  }
}
</script>
<style scoped>
.header_view {
  flex-wrap: wrap;
  margin: auto;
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
  padding-bottom: 15px;
  width: 20%;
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