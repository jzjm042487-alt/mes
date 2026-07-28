<template>
  <div id="AddFrom">
    <div class="modal-bg">
      <div class="fx" style="align-items: baseline">
        <span class="f-title-icon f-text-orna-manage">
          <i class="f-icon f-icon-page-title-administer"></i>
        </span>
        <h5>生产订单选择弹窗</h5>
      </div>
      <div>
        <!-- <h4>部件信息</h4> -->
        <div class="bujian_header" style="border-top: none;">
          <div>
            <span>工号：</span>
            <span v-for="(item, index) in momjobnumbers" :key="index">{{ item}}<span v-if="index != momjobnumbers.length - 1">、</span></span>
          </div>
          <div>
            <span>部件图号：</span>
            <span v-for="(item, index) in mompartsdrawingnumbers" :key="index"
              >{{ item }}
              <span v-if="index != mompartsdrawingnumbers.length - 1">、</span></span>
          </div>
        </div>
        <el-form label-width="100px" class="fx fx-warp">
          <div style="display: flex; align-items: center; padding-bottom: 15px">
            <span>物料类别：</span>
            <div>
              <el-select
                v-model="Materialcategory"
                @change="Materialcategory_change"
                multiple
                size="mini"
                placeholder="请选择">
                <el-option
                  v-for="item in option"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value">
                </el-option>
              </el-select>
            </div>
            <span style="padding-left: 30px">材质规格：</span>
            <div>
              <el-select
                v-model="Materialspecifications"
                @change="Materialspecifications_change"
                size="mini"
                placeholder="请选择">
                <el-option
                  v-for="item in option1"
                  :key="item.value"
                  :label="item.materialSpecifications" :value="item.materialSpecifications">
                </el-option>
              </el-select>
            </div>
            <span style="padding-left: 30px">状态：</span>
            <div>
              <el-select
                v-model="LayoutStatus"
                @change="LayoutStatus_change"
                multiple
                size="mini"
                placeholder="请选择">
                <el-option
                  v-for="item in option2"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value">
                </el-option>
              </el-select>
            </div>
          </div>
        </el-form>
        <!-- 表格主体 -->
        <div
          v-loading="loading"
          element-loading-text="加载中..."
          style="padding-bottom: 50px">
          <el-table
            :data="tableData"
            :border="true"
            height="58vh" :header-cell-style="tableHeaderColor"
            ref="ELTABLE"
            header-row-class-name="table-title"
            stripe
            @select-change="chickchange"
            :row-class-name="tableRowClassName"
            @row-click="handleRowClick"
            :row-key="getRowKeys"
            @selection-change="(e) => handleSelectionChange(e)"
          >
            <el-table-column
              type="selection"
              width="45"
              align="center"
              :reserve-selection="true"
            ></el-table-column>
            <el-table-column
              type="index"
              width="50"
              align="center"
              label="序号"
            ></el-table-column>
             <el-table-column
              label="排料状态"
              align="center"
              width="100"
              prop="layoutStatus"
              resizable
            >
            <template slot-scope="scope">
              <el-tag v-if="scope.row.layoutStatus == 1" type="success">已排料</el-tag>
              <el-tag v-else type="warning">未排料</el-tag>
            </template>
          </el-table-column>
            <el-table-column
              label="工号"
              align="center"
              width="120"
              prop="jobnumber"
              resizable
            ></el-table-column>
            <el-table-column
              label="部件图号"
              align="center"
              prop="partsdrawingnumber"
              resizable
            ></el-table-column>
            <el-table-column
              label="零件图号"
              align="center"
              prop="componentdrawingnumber"
              resizable
            ></el-table-column>
            <el-table-column
              label="材质"
              align="center"
              prop="mommaterial"
              resizable
            ></el-table-column>
            <el-table-column
              label="外径"
              align="center"
              prop="momdiameter"
              resizable
            ></el-table-column>
            <el-table-column
              label="壁厚"
              align="center"
              prop="momwallthickness"
              resizable
            ></el-table-column>
            <el-table-column
              label="数量"
              align="center"
              prop="qty"
              resizable
            ></el-table-column>
            <el-table-column
              label="部件名称"
              align="center"
              prop="partsdrawingname"
              resizable
            ></el-table-column>
            <el-table-column
              label="物料类别"
              align="center"
              prop="mommaterialclasses"
              resizable
            ></el-table-column>
            <el-table-column
              label="零件名称"
              align="center"
              prop="componentdrawingname"
              resizable
            ></el-table-column> 
          </el-table>
          <br />
          <el-pagination
             small
            :total="total"
            :current-page="currentPage"
            :page-size="pageSize"
            :page-sizes="pageSizeOptions"
            @size-change="(e) => handlePageSizehome(e)"
            @current-change="(e) => currentnumber(e)"
            layout="total,sizes,prev, pager, next"
            background></el-pagination>
        </div>
      </div>
      <div class="butsly">
        <el-button class="btn   " @click="cancel">取消</el-button>
        <el-button class="btn   " @click="selectDataclick">确认</el-button>
      </div>
    </div>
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
      pageSizeOptions: [20, 30, 50, 100],
      selectdatas: [],
      value2: "",
      Materialcategory: [],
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
      value3: "",
      option1: [],
      loading: false,
      tableData: [],
      selectID: [],
      arrlist: [],
      currentPage: 1,
      pageSize: 20,
      total:0,   //总数
      row: [],
      momjobnumbers: [], //工号
      mompartsdrawingnumbers: [], //部件图号
      checkedList: [],
      LayoutStatus: [],
    };
  },
  //函数================
  computed: {

  },
  methods: {
    getRowKeys(row) {
      return row.cid;
    },
    handlePageSizehome(e){
      this.pageSize = e;
      this.loadData()
    },
    currentnumber(e) {
      this.currentPage = e;
      this.loadData()
    },
    // 点击当前行选中
    handleRowClick(row, column, event) {
      this.$refs.ELTABLE.toggleRowSelection(row);
    }, // 多选
    handleSelectionChange(e) {
      this.arrlist = e;
    },
    clearSelectionclick() {
      this.$refs.ELTABLE.clearSelection();
    },

    // 选择材质规格
    Materialspecifications_change(e) {
      this.currentPage=1
      this.Materialspecifications=[e]
      this.loadData();
    },
    // 选择物料类别
    Materialcategory_change(e) {
      this.currentPage=1
      this.loadData();
    },
    LayoutStatus_change(e) {
      this.currentPage=1
      this.loadData();
    },
    selectDataclick() {
      // 允许共存的4个类型
      const allowedTypes = ['短管接头', '工艺收口管', '大管接头', '短管油包管'];
      const hasLockedData = this.arrlist.some(item => item.layoutstatus == 1);
      if (hasLockedData) {
        this.$message.error({
          title: '错误',
          message: '存在已排料的数据，无法再次进行排料！'
        });
        return;
      }
      // 检查：是否存在【不属于这4个】的材料
      const hasOtherType = this.arrlist.some(item => {
        return !allowedTypes.includes(item.mommaterialclasses);
      });
      // 检查：是否存在【属于这4个】的材料
      const hasAllowedType = this.arrlist.some(item => {
        return allowedTypes.includes(item.mommaterialclasses);
      });
      // 规则：两类不能同时存在！
      if (hasOtherType && hasAllowedType) {
        this.$message.error({
          title: '错误',
          message: '【短管接头/工艺收口管/大管接头/短管油包管】不能与其他类型混排！'
        });
        return;
      }
      this.$emit("selectclick", this.arrlist);
    },
    async loadData() {
      let [momjobnumbers,mompartsdrawingnumbers]=[[],[]]
      if(this.selectdata.length>0){
        this.selectdata.forEach((item, index) => {
        momjobnumbers.push(item.momjobnumber);
        mompartsdrawingnumbers.push(item.momcomponentdrawingno);
      });
      this.Materialspecifications=[this.selectdata[0].mommaterialquality+'/'+this.selectdata[0].momspecifications]
      this.momjobnumbers = Array.from(new Set(momjobnumbers));
      this.mompartsdrawingnumbers = Array.from(new Set(mompartsdrawingnumbers));
      this.get_yuancailiao_data()
      this.getMaterialspecifications()
      }
      let orderVo = {
        momjobnumbers: this.momjobnumbers,
        mompartsdrawingnumbers: this.mompartsdrawingnumbers,
        materialcategorys: this.Materialcategory,
        materialspecifications: this.Materialspecifications,
        layoutstatus: this.LayoutStatus,
        currentPage: this.currentPage,
        pageSize: this.pageSize,
        id: window.localStorage.getItem("ids"),
      };
      this.loading = true;
      this.getData(orderVo);
    },
    // 获取101原材料导入弹窗规格选择数据
    getMaterialspecifications(){
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/getMaterialspecifications").then((res) => {
          if(res.status==200){
            this.option1 = res.data||[];
          }else{
            this.$message.error({ title: '错误', message: res.info});
          }
      });
    },
      // 获取101原材料查看数据
      get_yuancailiao_data(){
      this.loading=true
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/viewDetails?id="+window.localStorage.getItem("pid")).then((res) => {
        this.loading=false
           if(res.status===200){
            window.localStorage.setItem("yuancail_data",JSON.stringify(res.data));
           }else{
            this.$message.error({  title: '错误', message: res.info});
           }
        });
    },
    //获取列表数据
    async getData(formdata) {
      const loading = this.$loading({
                lock: true,
                text: "加载中...",
                spinner: "el-icon-loading",
            });
      await this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/orderList", JSON.stringify(formdata)).then((res) => {
         loading.close();
         this.loading = false;
         if(Array.isArray(res.data)){
          this.tableData = res.data;
          this.total=res.countPage
          // 拼接材质规格数据
          let [arr] = [[]];
            res.data.forEach((item, index) => {
              arr.push(item.mommaterial +"/" + item.momdiameter + "x" +item.momwallthickness);
            });
         }else{
          this.tableData = [];
         }
      });return
  
    },
     tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    chickchange(e) {
      // console.log(e);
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
      this.Materialspecifications=[]
      this.option1=[]
      this.Materialcategory=[]
      this.LayoutStatus=[]
      this.$refs.ELTABLE.clearSelection();
      this.$emit("update:visible", false);
    },
    save() {
      this.$refs["addFromRef"].validate((valid) => {
        if (valid) {
          this.$message({ message: "保存成功！",type: "success",});
          this.$emit("update:visible", false);
          this.$parent.loadData();
        } else {
          return false;
        }
      });
    },
  },
  //周期================
  created() {
  },
  mounted() {
  
  },
  destroy() {},
};
</script>
<style>
.modal-bg {
  width: 90%;
}
.bujian_header > div > span:nth-child(1) {
  font-weight: 500;
  font-size: 16px;
}
.bujian_header > div {
  max-width: 46%;
  padding-right: 20px;
}
.bujian_header {
  padding: 15px 0;
  border-bottom: 1px solid #cfcdcd;
  /* border-top: 1px solid #cfcdcd; */
  width: 100%;
  display: flex;
  /* align-items: center; */
  justify-content: flex-start;
  margin-bottom: 15px;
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