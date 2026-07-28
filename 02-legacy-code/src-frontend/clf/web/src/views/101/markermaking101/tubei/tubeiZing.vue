<template>
  <!-- id="AddFrom"  -->
  <div>
    <el-dialog :title="title" :visible.sync="visible" width="80%" top="4vh" :before-close="cancel">
      <div class="edit-table">
        <div>
          <!-- <h4>部件信息</h4> -->
          <div class="bujian_header" style="border-top: none;padding-top: 0;">
            <div>
              <span style="font-weight: 600;">工号：</span>
              <span v-for="(item, index) in momjobnumbers" :key="index">{{ item }}<span
                  v-if="index != momjobnumbers.length - 1">，</span></span>
            </div>
            <div>
              <span style="font-weight: 600;">部件图号：</span>
              <span v-for="(item, index) in mompartsdrawingnumbers" :key="index">{{ item }}
                <span v-if="index != mompartsdrawingnumbers.length - 1">，</span></span>
            </div>
            <div>
              <span style="font-weight: 600;">材质/规格：</span>
              <el-select v-model="Material_specifications" filterable clearable @change="specificationsList_change" size="mini"
                placeholder="材质/规格">
                <el-option v-for="item in specificationsList" :key="item.matAndSpe" :label="item.matAndSpe" :value="item.matAndSpe">
                </el-option>
              </el-select>
              <!-- <span>{{ Material_specifications||'-' }}</span> -->
            </div>
          </div>
          <!-- 表格主体 -->
          <div v-loading="loading" element-loading-text="加载中..." style="padding-bottom: 50px">
            <el-table :data="tableData" :border="true" :height="tableHeight" :header-cell-style="tableHeaderColor" ref="ELTABLE"
              @row-click="handleSelectionChange" header-row-class-name="table-title" stripe>
              <el-table-column width="50" label="选择" align="center">
                <template slot-scope="{ row }">
                  <el-checkbox v-model="row.isChecked" @change="handleSelectionChange(row)" />
                </template>
              </el-table-column>
              <el-table-column type="index" width="50" align="center" label="序号"></el-table-column>
              <el-table-column label="工号" align="center" width="100" prop="momjobnumber" resizable></el-table-column>
              <el-table-column label="部件图号" align="center" prop="mompartdrawingnumber" resizable></el-table-column>
              <el-table-column label="零件图号" align="center" prop="drawing" resizable></el-table-column>
              <el-table-column label="材质" align="center" prop="material" width="140" resizable></el-table-column>
              <el-table-column label="外径" align="center" prop="outDiameter" resizable></el-table-column>
              <el-table-column label="壁厚" align="center" prop="wallThickness" resizable></el-table-column>
              <el-table-column label="数量" align="center" prop="qty" resizable></el-table-column>
              <el-table-column label="物料类别" align="center" prop="ljlb" resizable></el-table-column>
              <!-- <el-table-column label="批次号" align="center" prop="batchno" resizable></el-table-column> -->
            </el-table>
            <el-pagination :total="total"  :small="true" :current-page="currentPage" :page-size="pageSize"
              @current-change="(e) => currentnumber(e)" layout="total,prev, pager, next" background></el-pagination>
          </div>
        </div>
        <div class="butsly">
          <el-button size="small" :disabled="loading" @click="cancel">取消</el-button>
          <el-button size="small" :disabled="arrlist.length==0" @click="selectDataclick">确认</el-button>
        </div>
      </div>
    </el-dialog>
  </div>
</template>
<script>
export default {
  components: {},
  //数据================
  props: {
    visible: Boolean,
    selectdata: {
      type: Array,
      value: [],
    },
  },
  data() {
    return {
      tableHeight:'',
      specifications:'',
      specificationsList: [],  //材质规格下拉数组
      title: '',  //弹窗标题
      selectdatas: [],
      value2: "",
      Materialcategory: [],
      Material_specifications: '',   //材质/规格
      Materialspecifications: [],
      option: [
        {
          value: "长管接头",
          label: "长管接头",
        },
        {
          value: "短管接头",
          label: "短管接头",
        },
        {
          value: "大管接头",
          label: "大管接头",
        },
      ],
      option2: [
        {
          value: "0",
          label: "未排料",
        },
        {
          value: "1",
          label: "已排料",
        },
      ],
      loading: false,
      tableData: [],
      selectID: [],
      arrlist: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,   //总数
      row: [],
      momjobnumbers: [], //工号
      mompartsdrawingnumbers: [], //部件图号
      checkedList: [],
      LayoutStatus: [],
      yuancail_data: [],   //原材料数据
    };
  },
  //函数================ 
  computed: {

  },
  methods: {
    // 选择规格事件
    specificationsList_change(e){
      let nums = this.title == '生产订单' ? 0 : 1
      this.Material_specifications=e
      this.loadData(nums)
    },
    // 表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:35px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    getRowKeys(row) {
      return row.cid;
    },
    currentnumber(e) {
      this.currentPage = e;
      let nums = this.title == '生产订单' ? 0 : 1
      
      this.loadData(nums)
    },
    // 点击当前行选中
    handleRowClick(row, column, event) {
      this.$refs.ELTABLE.toggleRowSelection(row);
    }, // 多选
    handleSelectionChange(row) {
      if (!row.isChecked) {
        this.tableData.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
      }
      this.arrlist = [row];
      let [mommaterialquality, momoutsidediameter, momwallthickness] = [[], [], []]
      this.arrlist.forEach(item => {
        mommaterialquality.push(item.mommaterial)
        momoutsidediameter.push(item.momdiameter)
        momwallthickness.push(item.momwallthickness)
      })
      let datas = {
        mommaterialquality: mommaterialquality,
        momoutsidediameter: momoutsidediameter,
        momwallthickness: momwallthickness
      }
      this.get_yuancailiao_data(datas)
    },
    clearSelectionclick() {
      this.$refs.ELTABLE.clearSelection();
    },

    // 确定按钮
    selectDataclick() {
      if (this.arrlist.length == 0) {
        this.$message.error({ title: '错误', message: '请选择一条数据进行操作！' }); return
      }
      this.$emit("selectclick", this.arrlist);
    },
    // 查询材质规格数据
     getSpeAndMaterial(ids, momproductionorderid) {
      let id=momproductionorderid.length==0?ids.join(','):momproductionorderid.join(',')
       this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/getSpeAndMaterial/"+id).then((res) => {
        if (res.status === 200) {
          if (res.data.status == 200) {
            this.specificationsList = res.data.data || []
          } else {
            this.specificationsList = []
            this.$notify.error({ title: '错误', message: res.data.message || res.data.info || '查询失败！' });
          }
        } else {
          this.$notify.error({ title: '错误', message: res.info });
        }
      });
    },
    intdata(e){
      let [momjobnumbers, mompartsdrawingnumbers, momproductionorderid, ids, Material_specifications,mompljlbid,momjobnumber,mompartdrawingnumber] = [[], [], [], [], '','',]
      if (this.selectdata.length > 0) {
        this.selectdata.forEach((item, index) => {
          if (item.momby1) {
            Material_specifications = item.momby1 + '/' + item.momby2
          } else {
            Material_specifications = ''
          }
          if(e==0){
            mompljlbid=item.pid;
          }else{
            mompljlbid=item.id;
          }
          momjobnumbers.push(item.momjobnumber);
          mompartsdrawingnumbers.push(item.momcomponentdrawingno || item.mompartsdrawingnumber);
          ids.push(item.id);
          if (item.momproductionorderid) {
            momproductionorderid.push(item.momproductionorderid)
          }
        });
        // this.momjobnumbers = Array.from(new Set(momjobnumbers));
        // this.mompartsdrawingnumbers = Array.from(new Set(mompartsdrawingnumbers));
        // this.Material_specifications = Material_specifications||this.Material_specifications
      }
      this.getSpeAndMaterial(ids,momproductionorderid)
    },
    // 查询列表数据
    async loadData(e) {
      this.arrlist=[]
      this.title = e == 0 ? '生产订单' : '排料审批'
      let [momjobnumbers, mompartsdrawingnumbers, momproductionorderid, ids, Material_specifications,mompljlbid,momjobnumber,mompartdrawingnumber] = [[], [], [], [], '','',]
      if (this.selectdata.length > 0) {
        
        this.selectdata.forEach((item, index) => {
          if (item.momby1) {
            Material_specifications = item.momby1 + '/' + item.momby2
          } else {
            Material_specifications = ''
          }
          if(e==0){
            mompljlbid=item.pid;
          
          }else{
            mompljlbid=item.id;
          }
         
          momjobnumbers.push(item.momjobnumber);
          mompartsdrawingnumbers.push(item.momcomponentdrawingno || item.mompartsdrawingnumber);
          ids.push(item.id);
          if (item.momproductionorderid) {
            momproductionorderid.push(item.momproductionorderid)
          }
        });
        if(!mompljlbid){
            this.selectdata[0].pid=window.localStorage.getItem("ljpid")
            mompljlbid=window.localStorage.getItem("ljpid")
          }
        this.momjobnumbers = Array.from(new Set(momjobnumbers));
        this.mompartsdrawingnumbers = Array.from(new Set(mompartsdrawingnumbers));
      }
      let orderVo = {
        momjobnumber:this.selectdata[0].momjobnumber||'',
        mompartdrawingnumber:this.selectdata[0].mompartsdrawingnumber||'',
        mompljlbid:mompljlbid,
        partorderplanid: momproductionorderid.length > 0 ? momproductionorderid.join(",") : ids.join(","),   //部件计划id
        materialspecifications: this.Material_specifications,
        startpage: this.currentPage,
        limitlength: this.pageSize,  //e ? 1000 : 
      };
      this.loading = true;
      this.getData(e, orderVo);
    },

    // 获取101原材料查看数据
    get_yuancailiao_data(e) {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryMaterialList", {
        mompljlbid: this.selectdata[0].id,
        mommaterialquality: e.mommaterialquality.join(","),
        momoutsidediameter: e.momoutsidediameter.join(","),
        momwallthickness: e.momwallthickness.join(",")
      }).then((res) => {
        window.localStorage.setItem("mompljlbid", this.selectdata[0].id);
        if (res.status === 200) {
          if (res.data.status == 200) {
            this.yuancail_data = res.data.data || []
            window.localStorage.setItem("yuancail_data", JSON.stringify(res.data.data || []));
          } else {
            this.yuancail_data = []
            this.$notify.error({ title: '错误', message: res.data.message || res.data.info || '查询失败！' });
          }
        } else {
          this.$notify.error({ title: '错误', message: res.info });
        }
      });
    },
    //获取列表数据 e:0和1  formdata：请求参数
    async getData(e, formdata) {
      window.localStorage.removeItem("ljpid");
      await this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryComponentBatchorder/" + e, JSON.stringify(formdata)).then((res) => {
        setTimeout(() => { this.loading = false; }, 500);
        if (res.status == 200) {
          if (res.data.status == 200) {
            const dataList = res.data.data || [];
            if (Array.isArray(dataList)) {
              dataList.forEach((item, index) => {
                item.mommaterial = item.material
                item.momdiameter = item.outDiameter
                item.momwallthickness = item.wallThickness
              });
              this.total = res.data.total || res.data.count || res.count || 0
              this.tableData = dataList;
              formdata.mompljlbid = res.data.pid || res.pid
              if (formdata.mompljlbid) {
                window.localStorage.setItem("ljpid", formdata.mompljlbid);
              }
            } else {
              this.tableData = [];
              this.total = 0
            }
          } else {
            this.tableData = [];
            this.total = 0
            this.$message.error(res.data.message || res.data.info || '查询失败！');
          }
        } else {
          this.$message.error(res.info);
          this.tableData = [];
          this.total = 0
        }
      }); 
    },
    // 默认事件，无需改动
    selectRow(row) {
      this.row = row;
      this.selectID = row.id;
      let arr = [];
      arr.push(row);
      this.arrlist = arr;
      this.$refs.ELTABLE.toggleRowSelection(row, true);
    },
    tableRowClassName({ row, rowIndex }) {
      if (row.id === this.selectID) {
        return "select-bg";
      }
      return "";
    },
    cancel() {
      this.Material_specifications=''
      this.specificationsList=[]
      this.Materialcategory = [];
      this.Materialspecifications = [];
      this.arrlist = []
      this.$refs.ELTABLE.clearSelection();
      this.currentPage = 1
      this.$emit("tubeiZingclose");
      this.$emit("update:visible", false);
    },
    save() {
      this.$refs["addFromRef"].validate((valid) => {
        if (valid) {
          this.$message({
            message: "保存成功！",
            type: "success",
          });
          this.$emit("update:visible", false);
          this.$parent.loadData();
        } else {
          return false;
        }
      });
    },
  },
  //周期================
 
  mounted() {
    window.onresize = () => {
		return (() => {
			this.tableHeight = window.innerHeight - 280+'px'
		})()
	}
  },
   created() {
    this.tableHeight = window.innerHeight - 280+'px'
  },
  destroy() { },
};
</script>
<style scoped>
.el-pagination{
  right: 10px;
}
.el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 1px 25px 30px;
}
.bujian_header>div>span:nth-child(1) {
  font-weight: 500;
  font-size: 16px;
}

.bujian_header>div {
  max-width: 46%;
  padding-right: 20px;
}

.bujian_header {
  border-bottom: 1px solid #cfcdcd;
  width: 100%;
  display: flex;
  justify-content: flex-start;
  margin-bottom: 0;
}

.butsly {
  width: 160px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  position: absolute;
  left: 45%;
  bottom: 30px;
  z-index: 2;
  background-color: #fff;

}
</style>