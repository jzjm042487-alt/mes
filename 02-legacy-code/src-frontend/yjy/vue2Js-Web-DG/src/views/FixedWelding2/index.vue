<template>
  <div id="spmain">
    <el-container>
      <el-main>
        <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
          <div>
            <el-form-item label="工作号">
              <el-input clearable placeholder="工作号" style="width: 140px" @keyup.enter.native="search_click"
                v-model="formInline.jobnumber"></el-input>
            </el-form-item>
            <el-form-item label="部件图号">
              <el-input clearable placeholder="部件图号" style="width: 140px" @keyup.enter.native="search_click"
                v-model="formInline.partsdrawingnumber"></el-input>
            </el-form-item>
            <el-form-item label="状态">
              <el-select multiple clearable @change="search_click" placeholder="审批状态" v-model="formInline.checkstatus">
                <el-option label="未审批" value="0"> </el-option>
                <el-option label="已撤销" value="1"> </el-option>
                <el-option label="生产中" value="3"> </el-option>
                <el-option label="已驳回" value="2"> </el-option>
                <el-option label="已完成" value="4"> </el-option>
                <el-option label="已下发" value="5"> </el-option>
              </el-select>
            </el-form-item>
            <el-form-item>计划年度：
              <el-date-picker style="width:120px" v-model="formInline.searchyear" @change="search_click" type="year"  placeholder="年度">
            </el-date-picker>
            </el-form-item>
            <!-- filterable -->
            <el-form-item>计划月度： 
              <el-select style="width:120px" v-model="formInline.searchmonth" @change="search_click"  clearable size="mini" placeholder="月度">
                <el-option  v-for="(item,index) in monthArr" :key="index" :label="item.month" :value="item.id"></el-option>
              </el-select>
            </el-form-item>
          
          </div>
          <div>
            <el-form-item>
              <button class="btn bgcolor" v-preventReClick icon="el-icon-search" @click="search_click">
                查询
              </button>
            </el-form-item>
            <el-form-item>
              <button class="btn bgcolor" v-preventReClick icon="el-icon-search" @click="add_Click">
                新增
              </button>
            </el-form-item>
            <el-form-item>
              <button class="btn bgcolor" v-preventReClick icon="el-icon-search" @click="edit_Click">
                修改
              </button>
            </el-form-item>
            <el-form-item>
              <button class="btn bgcolor" v-preventReClick icon="el-icon-search" @click="sp_Click">
                审核
              </button>
            </el-form-item>
            <el-form-item>
              <button class="btn bgcolor" v-preventReClick icon="el-icon-search" @click="cx_click">
                撤销
              </button>
            </el-form-item>

            <el-form-item> </el-form-item>
          </div>
        </el-form>
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>固定焊</h4>
        </div>
        <div></div>
        <VTable :height="'550px'" :isBorder="true" isType="selection" :loading="loading" :columns="columns"
          :table-data="tableData" :isPagination="isPagination" @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber" @selection-change="handleSelectionChange" @row-click="handleRowClick">
          <template slot="wasteqty" slot-scope="{ row }">
            <span style="color: rgb(219, 6, 95)" v-if="row.selectdisable">{{
          row.wasteqty
        }}</span>
            <span v-else>{{ row.wasteqty }}</span>
          </template>
          <template slot="momapprovestatus" slot-scope="{ row }">
            <span>{{
          row.momapprovestatus === "0" ? "未审批" : "已审批"
        }}</span>
          </template>
          <template slot="UnfinishedQuantity" slot-scope="{ row }">
            <span style="color: rgb(219, 6, 95)" v-if="row.selectdisable">{{ row.qty ? row.qty - row.finishednum : ""}}</span>
            <span v-else>{{ row.qty ? row.qty - row.finishednum : "" }}</span>
          </template>
          <!-- <template slot="processname" slot-scope="{ row }">
            <span style="color: rgb(127, 146, 255)" v-if="row.processname == '固定焊（角焊缝）'">{{ row.processname }}</span>
            <span style="color: rgb(8, 124, 29)" v-else-if="row.processname == '固定焊（对接焊）'">{{ row.processname }}</span>
            <span style="color: rgb(219, 6, 95)" v-else>{{
          row.processname
        }}</span>
          </template> -->
          <template slot="djs" slot-scope="{ row }">
            <span>{{
            Number(row.momdjhnumber ? row.momdjhnumber : 0) * 2
          }}</span>
          </template>
          <template slot="apscurrentnum" slot-scope="{ row }">
            <span>{{Number(row.momjhfnumber) + Number(row.momdjhnumber)}}</span>
          </template>
          
          <template slot="dispatchtype" slot-scope="{ row }">
            <span v-if="row.dispatchtype == 5">固定焊手动生成</span>
            <span v-if="row.dispatchtype == 6">工段计划自动生成</span>
          </template>
          <template slot="checkstatus" slot-scope="{ row }">
            <span v-if="row.checkstatus == 0"> 待审核</span>
            <span v-if="row.checkstatus == 1">已撤销</span>
            <span v-if="row.checkstatus == 2">已驳回</span>
            <span v-if="row.checkstatus == 3"> 生产中</span>
            <span v-if="row.checkstatus == 4"> 已完成</span>
            <span v-if="row.checkstatus == 5"> 已下发</span>
          </template>
        </VTable>
      </el-main>
    </el-container>
    <AddDdh ref="addgdh" @search_click="search_click" />
    <EditGdh ref="editgdh" @search_click="search_click" />
    <ASPReview ref="addreview" @search_click="search_click" />
  </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import SelectMonths from "@/components/SelectMonths";
import AddDdh from "./AddDdh.vue";
import EditGdh from "./EditGdh.vue";
import ASPReview from "./ASPReview.vue";
export default {
  components: {
    VTable,
    SelectMonths,
    AddDdh,
    EditGdh,
    ASPReview,
  },
  data() {
    return {
      momcompletedquantno: 1, //返修数
      dialogVisible: false,
      monthArr:[],
      formInline: {
        jobnumber: "",
        partsdrawingnumber: "",
        checkstatus: ["3", "5"], //
        searchyear:'',
        searchmonth:'',
        componentdrawingnumber: "",
        scrollplandatestr1: "",
      }, //搜索的内容
   
      loading: false, //表格加载
      columns: [
        {
          label: "生成时间",
          prop: "momcreateeditcreated",
          align: "center",
          width: "180px",
        },
        {
          label: "下发状态",
          slot: "checkstatus",
          align: "center",
          width: "100px",
        },

        {
          label: "工号",
          prop: "jobnumber",
          align: "center",
          sortable:true,
          width: "120px",
        },
        {
          label: "部件图号",
          prop: "partsdrawingnumber",
          align: "center",
          width: "140px",
        }, {
          label: "项目名称",
          prop: "momprojectname",
          align: "center",
          width: "130px",
        },
        {
          label: "项目计划时间",
          prop: "momprojectplan",
          align: "center",
          width: "130px",
        },
        {
          label: "倒角数",
          slot: "djs",
          align: "center",
          width: "130px",
        },
        {
          label: "对接焊口数",
          prop: "momdjhnumber",
          align: "center",
          width: "130px",
        },
        {
          label: "角焊缝焊口数",
          prop: "momjhfnumber",
          align: "center",
          width: "130px",
        },
        {
          label: "总焊口数",
          prop: "apscurrentnum",
          slot:'apscurrentnum',
          align: "center",
          width: "130px",
        },
        {
          label: "生成方式",
          prop: "dispatchtype",
          align: "center",
          width: "140px",
          slot: "dispatchtype",
        },
        {
          label: "驳回原因",
          prop: "reason",
          align: "center",
          width: "130px",
        },
        {
          label: "备注",
          prop: "remark",
          align: "center",
          // width: "170px",
        },

      ], //表格头

      tableData: [], //表格数据
      isPagination: {
        //分页
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      Selectdata: [],
      loading1: false,
      dialogVisible: false,
    };
  },
  created() {
    this.getmindata();
    this.get_month()
  },
  methods: {
      // 获取所有月份  当前年 月
      get_month(){
      var dataArr = [];
      var data = new Date();
      // 获取当前的年
      let currentYear = data.getFullYear();
      // 获取当前的月份
      let currentMonth = data.getMonth() + 1;
      // this.previewdata.searchmonth=[currentMonth]
      this.formInline.searchyear=data.getTime()
      data.setMonth(data.getMonth() + 1, 1); //获取到当前月份,设置月份
      for (var i = 0; i < 12; i++) {
        data.setMonth(data.getMonth()- 1); //每次循环一次 月份值减1
        var m = data.getMonth() + 1;
        m = m;
        dataArr.push(m);
      }
      // 根据月份排序
      dataArr.sort((a, b) => {
         return a - b;
        });
      // 在月份后面拼接 月
      let monthArr=[]
      dataArr.forEach(item=>{ 
        monthArr.push({
          id:item,
          month:item+'月'
        })
      })
      this.monthArr=monthArr
    },

    async cx_click() {
      if (this.Selectdata.length == 0) {
        return this.$message({
          message: "请选择撤销数据",
          type: "warning",
        });
      }
      let flag = false;
      this.Selectdata.map((item) => {
        if (item.checkstatus !== "0" && item.checkstatus !== "2") {
          flag = true;
        }
      });
      if (flag) {
        return this.$message({
          message: "待审核和已驳回的数据才能撤销",
          type: "warning",
        });
      }
      this.$confirm("确认撤销选中数据?", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(async () => {
          let ids = this.Selectdata.map((item) => {
            return item.momtaskgroup;
          });

          let res = await this.$post(
            "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/deleteWeldingTask",
            { momtaskgroup: ids.toString() }
          );
          if (res.code == 200) {
            this.$message({
              message: res.msg,
              type: "success",
            });
            this.search_click();
          } else {
            this.$message({
              message: res.msg,
              type: "warning",
            });
          }
        })
        .catch(() => {
          this.$message({
            type: "info",
            message: "已取消操作",
          });
        });
    },
    //主表行点击事件
    async handleRowClick(row) {
      // if (row.selectdisable) {
      //     return
      // }
      // this.loadingxq = true
      // let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding/weldingTaskReportRecords', {
      //     id: row.id
      // })
      // this.tableDataxqbh = []
      // this.selectXQ = {}
      // this.tableDataxq = res.data
      // this.loadingxq = false
    },

    add_Click() {
      this.$refs.addgdh.init("add");
    },
    //审批打开弹框
    sp_Click() {
      if (this.Selectdata.length == 0) {
        return this.$message({
          message: "请选择审批数据",
          type: "warning",
        });
      }
      let flag = false;
      this.Selectdata.map((item) => {
        if (item.checkstatus !== "0" && item.checkstatus !== "2") {
          flag = true;
        }
      });
      if (flag) {
        return this.$message({
          message: "审核数据为待审核或者驳回才可以审核",
          type: "warning",
        });
      }
      this.$refs.addreview.init("sp", this.Selectdata);
    },
    //修改打开弹框
    edit_Click() {
      if (this.Selectdata.length == 0) {
        return this.$message({
          message: "请选择修改数据",
          type: "warning",
        });
      }
      let flag = false;
      this.Selectdata.map((item) => {
        if (item.checkstatus !== "0" && item.checkstatus !== "2") {
          flag = true;
        }
      });
      if (flag) {
        return this.$message({
          message: '待审核和驳回数据才可以修改',
          type: 'warning'
        });
      }
      this.$refs.editgdh.init("edit", this.Selectdata);
    },

    async getmindata() {
      let obj = { ...this.formInline };
      if(obj.searchyear){
        var data = new Date(obj.searchyear);
        obj.searchyear = data.getFullYear()+'';
      }
      obj.searchmonth=obj.searchmonth+''
      obj.checkstatus = obj.checkstatus.toString();
      this.loading = true;
      // ,
      let res = await this.$post(
        "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/findGdhPlanList/" + this.isPagination.pageSize + "/" + this.isPagination.pageNumber,
        {
          // pageNum:this.isPagination.pageNumber,
          // pageSize:this. isPagination.pageSize,
          ...obj,
        }
      );

      //   if (res.data.length > 0) {
      //     let allHKZS = 0;
      //     let allWCS = 0;
      //     let allFXS = 0;
      //     res.data.map((item) => {
      //       item.material = item.mrl;
      //       allHKZS += Number(item.qty);
      //       allWCS += Number(item.finishednum);
      //       allFXS += Number(item.wasteqty);
      //     });
      //     res.data.push({
      //       processname: "合计：",
      //       qty: allHKZS,
      //       finishednum: allHKZS,
      //       wasteqty: allFXS,
      //       selectdisable: true,
      //     });
      //   }
      if(res.data.length>0){
       
        res.data.sort(function(a,b){
          if (a.jobnumber !== b.jobnumber) {
              return a.jobnumber-b.jobnumber
            }
             // 如果jobnumber相同，则按照partsdrawingnumber属性进行升序排序
            return a.partsdrawingnumber.localeCompare(b.partsdrawingnumber);
          })
        
      }
      this.tableData = res.data;
      this.isPagination.total = res.totality;
      this.loading = false;
    },

    // 获取选中的ids
    handleSelectionChange(e) {
      this.Selectdata = e;
    },
    handlePageNumber(e) {
      console.log("页码", e);
      this.isPagination.pageNumber = e;
      this.getmindata();
    },
    // 一页显示条数
    handlePageSize(e) {
      console.log("一页显示条数", e);
      this.isPagination.pageSize = e;
      this.getmindata();
    },

    search_click() {
      this.loading = true;
      this.isPagination.pageNumber=1
      setTimeout(() => {
        this.getmindata();
      }, 500);
      this.tableDataxq = [];
      this.tableDataxqbh = [];
    },
  },
};
</script>
<style scoped>
#spmain {
  padding: 10px;
}

.MainHeader {
  display: flex;
  justify-content: space-between;
}
</style>
