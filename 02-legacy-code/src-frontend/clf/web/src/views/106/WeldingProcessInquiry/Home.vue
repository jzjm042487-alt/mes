<template>
  <div>
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
        <div class="fx fx-evenlen" style="width: 100%;">
          <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
            <div class="flex header_view" style="padding-top: 0;">
              <div>
                结构件
                <el-input style="width: 150px" v-model="queryVo.structuralComponent" clearable
                  @keyup.enter.native="loadData(1)" placeholder="结构件" size="mini"></el-input>
              </div>
              <div>
                母材1
                <el-input style="width: 150px" v-model="queryVo.baseMaterial1" clearable
                  @keyup.enter.native="loadData(1)" placeholder="母材1" size="mini"></el-input>
              </div>
              <div>
                母材2
                 <el-input style="width: 150px" v-model="queryVo.baseMaterial2" clearable
                  @keyup.enter.native="loadData(1)" placeholder="母材2" size="mini"></el-input>
              </div>
              <div>
                焊接方法
                 <el-input style="width: 150px" v-model="queryVo.weldingMethod" clearable
                  @keyup.enter.native="loadData(1)" placeholder="焊接方法" size="mini"></el-input>
              </div>
              <div>
                焊材牌号
                <el-input style="width: 150px" v-model="queryVo.weldingMaterialGrade" clearable
                  @keyup.enter.native="loadData(1)" placeholder="焊材牌号" size="mini"></el-input>
              </div>
              <div>
                焊材规格
                <el-input style="width: 150px" v-model="queryVo.specifications" clearable
                  @keyup.enter.native="loadData(1)" placeholder="焊材规格" size="mini"></el-input>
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
        <div class="fx" style="align-items: center">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>焊接工艺查询</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" @click="inspectclick(1)">新增</el-button>
          <el-button size="small" @click="inspectclick(2)" :disabled="selectData.length == 0">提交审批</el-button>
          <el-button size="small" @click="inspectclick(3)" :disabled="selectData.length == 0 || CanBeDeleted==false">删除</el-button>
        </div>
      </div>
      <!-- 表格主体  -->
      <div class="table-body fx-fill">
        <div>
          <VTable :isBorder="true" :columns="columns" ref="multipleTable" :height="tableHeight" :handleRow="true"
            :Singlerow="true" isType="selection" :table-data="tableData" :isPagination="isPagination"
            @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber" @checkbox-change="handleRowClick"
            @handleRowClick="handleRowClick" @selection-change="handleSelectionChange">
            <template slot="billStatus" slot-scope="{ row }">
                <el-tag size="small" effect="dark" v-if="row.billStatus == 0" type="">制单</el-tag>
                <el-tag size="small" effect="dark" v-if="row.billStatus == 1" type="warning">审批中</el-tag>
                <el-tag size="small" effect="dark" v-if="row.billStatus == 2" type="success">审批通过</el-tag>
                <el-tag size="small" effect="dark" v-if="row.billStatus == 3" type="danger">审批不通过</el-tag>
            </template>
            <template slot="action" slot-scope="{ row }">
                <el-button size="mini" type="primary" @click.stop="batchCancelchange(row)" :disabled="row.billStatus != 1">取消审批</el-button>
            </template>

          </VTable>
        </div>
      </div>
    </div>
    <!-- 新增-修改 -->
    <modals ref="modal" :modal_title="modal_title" :disabled="disabled" :button_show="true" save_title="保 存"
      @cancellation="cancellation" top="4vh" modal_width="90%" @save="saveclick">
      <div class="flex" style="justify-content: flex-end;padding-bottom: 10px;">
        <el-button size="small" @click="addData">新增</el-button>
        <el-button size="small" :disabled="selectData2.length==0" @click="delData">删除</el-button>
      </div>
      <VTable :isBorder="true" :columns="columns2" ref="multipleTable1" :height="tableHeight2" :handleRow="false"
            isType="selection" :table-data="tableData2"  @checkbox-change="handleRowClick2"
            @handleRowClick="handleRowClick2" @selection-change="handleSelectionChange2">
            <template slot="structuralComponent" slot-scope="{ row }">
                <el-input size="small" style="width: 98%;" clearable v-model="row.structuralComponent" placeholder="请输入"></el-input>
            </template>
            <template slot="baseMaterial1" slot-scope="{ row }">
                <el-input size="small" style="width: 98%;" clearable v-model="row.baseMaterial1" placeholder="请输入"></el-input>
            </template>
            <template slot="baseMaterial2" slot-scope="{ row }">
                <el-input size="small" style="width: 98%;" clearable v-model="row.baseMaterial2" placeholder="请输入"></el-input>
            </template>
             <template slot="weldingMethod" slot-scope="{ row }">
                <el-input size="small" style="width: 98%;" clearable v-model="row.weldingMethod" placeholder="请输入"></el-input>
            </template>
            <template slot="weldingMaterialGrade" slot-scope="{ row }">
                <el-input size="small" style="width: 98%;" clearable v-model="row.weldingMaterialGrade" placeholder="请输入"></el-input>
            </template>
            <template slot="specifications" slot-scope="{ row }">
                <el-input size="small" style="width: 98%;" clearable v-model="row.specifications" placeholder="请输入"></el-input>
            </template>
            <template slot="weldingCurrent" slot-scope="{ row }">
                <el-input size="small" style="width: 98%;" clearable v-model="row.weldingCurrent" placeholder="请输入"></el-input>
            </template>
            <template slot="weldingVoltage" slot-scope="{ row }">
                <el-input size="small" style="width: 98%;" clearable v-model="row.weldingVoltage" placeholder="请输入"></el-input>
            </template>
            <template slot="weldingSpeed" slot-scope="{ row }">
                <el-input size="small" style="width: 98%;" clearable v-model="row.weldingSpeed" placeholder="请输入"></el-input>
            </template>
            <template slot="preheatingTemperature" slot-scope="{ row }">
                <el-input size="small" style="width: 98%;" clearable v-model="row.preheatingTemperature" placeholder="请输入"></el-input>
            </template>
            <template slot="interpassTemperature" slot-scope="{ row }">
                <el-input size="small" style="width: 98%;" clearable v-model="row.interpassTemperature" placeholder="请输入"></el-input>
            </template>
             <template slot="momNotes" slot-scope="{ row }">
                <el-input size="small" style="width: 98%;" clearable v-model="row.momNotes" placeholder="请输入"></el-input>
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
  components: {
    modals, VTable
  },

  data() {
    return {
      modal_title: '',//弹窗标题
      handleRowClickdata: {}, //主列表行点击数据
      // 组列表筛选条件
      queryVo: {
        structuralComponent:'',//结构件
        baseMaterial1:'', //母材1
        baseMaterial2: '',  //母材2
        weldingMethod: '',  //焊接方法
        specifications:'',  //焊材规格
      },
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据 
      tableData2:[],
      selectData2: [],
      columns: [
        {
          label: "审批状态",
          slot: "billStatus",
          align: "center",
        },
         {
          label: "结构件",
          prop: "structuralComponent",
          align: "center",
        },
        {
          label: "母材1",
          prop: "baseMaterial1",
          align: "center",
        },
        {
          label: "母材2",
          prop: "baseMaterial2",
          align: "center",
        },
        
        {
          label: '焊接方法',
          prop: 'weldingMethod',
          align: "center",
        },
        {
          label: '焊材牌号',
          prop: 'weldingMaterialGrade',
          align: "center",
        },
        {
          label: '焊接规格',
          prop: 'specifications',
          align: "center"
        },
        {
          label: '焊接电流',
          prop: 'weldingCurrent',
          align: "center"
        },
        {
          label: '焊接电压',
          prop: 'weldingVoltage',
          align: "center"
        },
         {
          label: '焊接速度',
          prop: 'weldingSpeed',
          align: "center"
        },
         {
          label: '预热温度',
          prop: 'preheatingTemperature',
          align: "center"
        },
        {
          label: '备注',
          prop: 'momNotes',
          align: "center"
        },
        {
          label: '操作',
          width:'130',
          slot: 'action',
          fixed: 'right',
          align: "center"
        },
      ],
      columns2:[
         {
          label: "结构件",
          width:'130',
          slot: "structuralComponent",
          align: "center",
        },
        {
          label: "母材1",
          width:'130',
          slot: "baseMaterial1",
          align: "center",
        },
        {
          label: "母材2",
          width:'130',
          slot: "baseMaterial2",
          align: "center",
        },
         {
          label: '焊接方法',
          width:'130',
          slot: 'weldingMethod',
          align: "center",
        },
        {
          label: '焊材牌号',
          width:'130',
          slot: 'weldingMaterialGrade',
          align: "center",
        },
        {
          label: '焊接规格',
          width:'130',
          slot: 'specifications',
          align: "center"
        },
        {
          label: '焊接电流',
          width:'130',
          slot: 'weldingCurrent',
          align: "center"
        },
        {
          label: '焊接电压',
          width:'130',
          slot: 'weldingVoltage',
          align: "center"
        },
         {
          label: '焊接速度',
          width:'130',
          slot: 'weldingSpeed',
          align: "center"
        },
         {
          label: '预热温度',
          width:'130',
          slot: 'preheatingTemperature',
          align: "center"
        },
        {
          label: '层间温度',
          width:'130',
          slot: 'interpassTemperature',
          align: "center"
        },
        {
          label: '备注',
          width:'160',
          slot: 'momNotes',
          align: "center"
        },
      ],
      tableHeight:'',
      tableHeight2:'',
      CanBeDeleted: false, //是否有权限删除 false没有 true有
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
        // 监听浏览器窗口变化，动态计算表格高度，
        window.onresize = () => {
        return (() => {
            this.tableHeight = window.innerHeight - 170 + "px";
            this.tableHeight2 = window.innerHeight - 270 + "px";
        })();
        };
  },
  created() {
    this.tableHeight = window.innerHeight - 170 + "px";
    this.tableHeight2 = window.innerHeight - 270 + "px";
    this.loadData()
    this.isPermission() //查询班组是否有权限删除
  },
  methods: {
    // 批量取消审批
    batchCancelchange(row){
      this.$confirm('确定取消审批吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.batchCancel(row)
      }).catch(() => {
        
      });
    },
    // 弹窗新增数据
    addData(){
        this.tableData2.push({
          ids:util.generateuuid(),
          baseMaterial1:'',
          baseMaterial2:'',
          momNotes:'',
          preheatingTemperature:'',
          interpassTemperature:'',
          specifications:'',
          structuralComponent:'',
          weldingCurrent:'',
          weldingMethod:'',
          weldingSpeed:'',
          weldingVoltage:'',
          weldingMaterialGrade:''
        })
    },
    // 弹窗删除数据
    delData(){
        this.selectData2.forEach((item1)=>{
            this.tableData2.forEach((item2,index2)=>{
                if(item1.ids==item2.ids){
                    this.tableData2.splice(index2,1)
                }
            })
        })
    },
    
     //查询班组是否有权限删除
    isPermission() {
      this.$http.post('/api/dgmompt/dgmomgl/v1.0/weldingMaterialCraft/weldingMaterialCraftService/isPermission ',{id:'fcd1fa25-55de-4907-ab3d-3da0523a74bf'}).then((res) => {
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.CanBeDeleted = res.data.result
          } else {
             this.CanBeDeleted = false
            this.$message({ type: 'error', message: res.data.message || '查询班组是否有权限失败！' });
          }
        }
      });
    },
    //  表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 查看弹窗弹窗取消
    cancellation(e) {
      this.$refs.modal.handchange(false);
      this.tableData2=[]
    },
    // 封装空值判断函数：undefined/null/空字符串(去除空格后) 视为空值，0/'0' 视为有效值
  isEmptyValue(value) {
    // 1. 先处理 undefined/null 场景
    if (value === undefined || value === null) {
        return true;
    }
    
    // 2. 处理字符串场景：去除空格后，空字符串视为空；"0" 视为非空
    if (typeof value === 'string') {
        const trimmedValue = value.trim();
        // 只有去除空格后是空字符串，才判定为空
        return trimmedValue === "";
    }
    
    // 3. 处理数字场景：0 是有效值，NaN 视为空
    if (typeof value === 'number') {
        return isNaN(value); // 只有 NaN 才判定为空，0/1/2 等数字都非空
    }
    
    // 4. 其他类型（布尔值、对象等）：除了空对象/空数组，都视为非空
    // （可选：如果需要处理空数组/空对象，可在这里补充逻辑）
    return false;
},
  // 验证逻辑
  validateTableData() {
      for (let index = 0; index < this.tableData2.length; index++) {
          const item = this.tableData2[index];
          if (this.isEmptyValue(item.structuralComponent)) {
              this.$message({ type: "error", message: "请输入第" + (index + 1) + "行的结构件" });
              return false;
          }
          if (this.isEmptyValue(item.baseMaterial1)) {
              this.$message({ type: "error", message: "请输入第" + (index + 1) + "行的母材1" });
              return false;
          }
          if (this.isEmptyValue(item.baseMaterial2)) {
              this.$message({ type: "error", message: "请输入第" + (index + 1) + "行的母材2" });
              return false;
          }
          if (this.isEmptyValue(item.weldingMethod)) {
              this.$message({ type: "error", message: "请输入第" + (index + 1) + "行的焊接方法" });
              return false;
          }
           if (this.isEmptyValue(item.weldingMaterialGrade)) {
              this.$message({ type: "error", message: "请输入第" + (index + 1) + "行的焊材牌号" });
              return false;
          }
          if (this.isEmptyValue(item.specifications)) {
              this.$message({ type: "error", message: "请输入第" + (index + 1) + "行的焊接规格" });
              return false;
          }
          if (this.isEmptyValue(item.weldingCurrent)) {
              this.$message({ type: "error", message: "请输入第" + (index + 1) + "行的焊接电流" });
              return false;
          }
          if (this.isEmptyValue(item.weldingVoltage)) {
              this.$message({ type: "error", message: "请输入第" + (index + 1) + "行的焊接电压" });
              return false;
          }
      }
      return true; // 所有验证通过
  },
    // 弹窗确定 焊接速度,预热温度,层间温度,备注 四个字段非必填  其余必填
    saveclick(e) {
       if (this.tableData2.length==0) {
        this.$message({ type: "error", message: "暂无可保存的数据!" }); return;
       }
       if(!this.validateTableData()){return}
      let loadingInstance = this.$Loading.service();
      this.$http.post(`/api/dgmompt/dgmomgl/v1.0/weldingMaterialCraft/weldingMaterialCraftService/add`, this.tableData2).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.$message({ type: 'success', message: '保存成功!' });
            this.cancellation()
            setTimeout(() => {
              this.loadData(1)
            }, 300);
          } else {
            this.$message({ type: 'error', message: res.data.message || '保存失败！' });
          }
        } 
      });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) { this.isPagination.pageNumber = 1 }
      this.queryVo = util.funtrim(this.queryVo);
      let datas = {
       ...this.queryVo,
        pageNum: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize
      }
      this.handleRowClickdata = {}
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/weldingMaterialCraft/weldingMaterialCraftService/getList", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.tableData = res.data.result
            this.isPagination.total = res.data.total
          } else {
            this.tableData = [];
            this.isPagination.total = 0
            this.$message({ type: 'error', message: res.data.message || '获取数据失败！'+res.data.code });
          }
        } else {
          this.tableData = [];
        }
      });
    },
    //   批量删除数据方法
    Deletedata() {
      let ids =  this.selectData.map(item => item.id)
      let loadingInstance = this.$Loading.service();
      this.$http.post('/api/dgmompt/dgmomgl/v1.0/weldingMaterialCraft/weldingMaterialCraftService/batchDelete',ids).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.$message({ type: 'success', message: '删除成功!' });
            setTimeout(() => {
              this.loadData(1)
            }, 300);
          } else {
            this.$message({ type: 'error', message: res.data.message || '删除失败！' });
          }
        }
      });
    },
    //   批量提交审批数据方法
    SubmitApproval() {
      let ids =this.selectData.map(item => item.id)
      let loadingInstance = this.$Loading.service();
      this.$http.post('/api/dgmompt/dgmomgl/v1.0/weldingMaterialCraft/weldingMaterialCraftService/batchSubmit',ids).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.$message({ type: 'success', message: '提交审批成功!' });
            setTimeout(() => {
              this.loadData()
            }, 300);
          } else {
            this.$message({ type: 'error', message: res.data.message || '提交审批失败！' });
          }
        }
      });
    },
    // 取消审批接口
    batchCancel(row){
      let loadingInstance = this.$Loading.service();
      this.$http.post('/api/dgmompt/dgmomgl/v1.0/weldingMaterialCraft/weldingMaterialCraftService/batchCancel',[row.processInstance]).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.$message({ type: 'success', message: '取消审批成功!' });
            setTimeout(() => {
              this.loadData()
            }, 300);
          } else {
            this.$message({ type: 'error', message: res.data.message || '取消审批失败！' });
          }
        }
      });
    },
    // 新增/编辑
    inspectclick(e) {
      this.modal_title = e == 1 ? '新增' : '修改'
      if (e == 1) {
        this.$refs.modal.handchange(true);
      } else if (e == 2) {
        for (let index = 0; index < this.selectData.length; index++) {
          const item = this.selectData[index];
          if(item.billStatus!='0'){
            this.$message({ type: 'error', message: '请选择制单中的数据提交审批!' });
            return
          }
        }
        this.$confirm('确定要将选中的数据提交审批吗?', '温馨提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.SubmitApproval()
        }).catch(() => {
        });
        // this.$refs.modal.handchange(true);
      } else if (e == 3) {
        for (let index = 0; index < this.selectData.length; index++) {
          const item = this.selectData[index];
          if(item.billStatus=='1'){
            this.$message({ type: 'error', message: '审批中的数据不能删除，请重新选择!' });
            return
          }
        }
        this.$confirm('确定要将选中的数据删除吗?', '温馨提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.Deletedata()
        }).catch(() => {
        });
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
    },
      // 弹窗列表行点击事件
    handleRowClick2(row) {
      if (!row.isChecked) {
        this.tableData.map((item) => {
          if (item.ids != row.ids) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
      }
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
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e;
    },
    // 弹窗获取选中的ids
    handleSelectionChange2(e) {
      this.selectData2 = e;
    },
  },
};
</script>
<style scoped>
:deep .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 15px;
}
.formview>div:nth-child(1) {
  width: 120px;
  text-align: right;
}

.formview {
  width: 100%;
  display: flex;
  align-items: center;
  padding-bottom: 30px;
}

.el-table__fixed-right {
  height: 100% !important;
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

.header_view>div>span {
  font-weight: 600;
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