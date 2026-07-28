<template>
  <div>
    <el-dialog title="生产订单-选择" :visible.sync="visible" width="95%" top="4vh" :before-close="cancel">
      <div class="edit-table">
        <div v-loading="loading" element-loading-text="加载中...">
          <div class="bujian_header"
            style="border-top: none;padding-top: 0;align-items: center;justify-content: space-between;padding-bottom: 10px;margin-bottom: 0;">
            <div class="flex">
              <div class="header_titles">
                <span>工号：</span>
                <span v-for="(item, index) in momjobnumbers" :key="index">{{ item }}<span
                    v-if="index != momjobnumbers.length - 1">，</span></span>
              </div>
              <div class="header_titles">
                <span>部件图号：</span>
                <span v-for="(item, index) in mompartsdrawingnumbers" :key="index">{{ item }}
                  <span v-if="index != mompartsdrawingnumbers.length - 1">，</span></span>
              </div>
              <div class="header_titles">列表共 <span>{{ tableData.length }}</span> 条数据</div>
            </div>
            <el-button size="mini" @click="synchronization" v-if="tableData.length > 0" class="btn">不可拼接区域同步</el-button>
          </div>
          <!-- 表格主体 -->
          <div style="padding-bottom: 50px">
            <!-- <div class="flex" style="justify-content: flex-start;" v-if="tableData.length>0">
            <el-button @click="SelectAllclick" class="btn">全部选中</el-button>
          </div> -->
            <el-table :data="tableData" :border="true" :height="tableHeight" :header-cell-style="tableHeaderColor" ref="ELTABLE"
              header-row-class-name="table-title" stripe @select-change="chickchange"
              :row-class-name="tableRowClassName" @row-click="handleRowClick" :row-key="getRowKeys"
              @selection-change="(e) => handleSelectionChange(e)">
              <el-table-column type="selection" width="45" align="center" :reserve-selection="true"></el-table-column>
              <el-table-column type="index" width="50" align="center" label="序号"></el-table-column>
              <el-table-column label="工号" align="center" width="100" prop="jobnumber" resizable></el-table-column>
              <el-table-column label="部件图号" align="center" prop="partsdrawingnumber" resizable></el-table-column>
              <el-table-column label="零件图号" align="center" prop="componentdrawingnumber" resizable></el-table-column>
              <el-table-column label="材质" align="center" prop="mommaterial" width="140" resizable></el-table-column>
              <el-table-column label="外径" align="center" prop="momdiameter" resizable></el-table-column>
              <el-table-column label="壁厚" align="center" prop="momwallthickness" resizable></el-table-column>
              <el-table-column label="长度" align="center" prop="len" resizable></el-table-column>
              <el-table-column label="不可拼区域" align="center" width="520" prop="unweldablearea" resizable>
                <template slot-scope="{row}">
                  <span>{{ row.unweldablearea || '-' }}</span>
                </template>
              </el-table-column>
            </el-table>
            <!-- <el-pagination
            :total="total"
            small
            :current-page="currentPage"
            :page-size="pageSize"
            @current-change="(e) => currentnumber(e)"
            layout="total,prev, pager, next"
            background></el-pagination> -->
          </div>
        </div>
        <div class="butsly">
          <el-button class="btn" :disabled="loading" @click="cancel">取消</el-button>
          <el-button class="btn" :disabled="loading" @click="selectDataclick">确认</el-button>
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
      default: () => [],
    },
  },
  data() {
    return {
      tableHeight: "", //表格高度
      selectdatas: [],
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
   mounted() { 
        // 监听浏览器窗口变化，动态计算表格高度，
        window.onresize = () => {
          return (() => {
              this.tableHeight = window.innerHeight - 230 + "px";
          })();
        };
  },
  methods: {
    // 不可拼区域同步
    synchronization() {
      this.loading = true
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/updateNonSplicedAreas/" + this.selectdata[0].id + '/' + this.selectdata[0].momcomponentdrawingno).then((res) => {
        this.loading = false
        if (res.status == 200) {
          this.$notify.success({ title: '成功', message: res.info });
          setTimeout(() => {
            this.currentPage = 1
            this.loadData()
          }, 500);
        } else {
          this.$notify.error({ title: '错误', message: res.info });
        }
      });
    },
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
      this.loadData()
    },
    // 点击当前行选中
    handleRowClick(row, column, event) {
      this.$refs.ELTABLE.toggleRowSelection(row);
    }, // 多选
    handleSelectionChange(e) {
      this.arrlist = e;
      if (e.length > 0) {
        let [mommaterialquality, momoutsidediameter, momwallthickness] = [[], [], []]
        e.forEach(item => {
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
      }

    },
    clearSelectionclick() {
      this.$refs.ELTABLE.clearSelection();
    },
    // 确定按钮
    selectDataclick() {
      // 判断是否已经排过料的 arrData数组长度==0就等于已经全部排完了 则进行提示 否则走之前的排料流程
      const arrData=this.arrlist.filter(item=>item.issubmit!=1)
       this.$emit("selectclick", this.arrlist);
    },
    // 查询生产订单列表数据
    async loadData(e) {
      this.tableHeight = window.innerHeight - 230 + "px";
      this.arrlist = []
      let [momjobnumbers, mompartsdrawingnumbers, momproductionorderid, ids] = [[], [], [], []]
      if (this.selectdata && this.selectdata.length > 0) {
        this.selectdata.forEach((item, index) => {
          momjobnumbers.push(item.momjobnumber);
          mompartsdrawingnumbers.push(item.momcomponentdrawingno);
          ids.push(item.id);
          momproductionorderid.push(item.momproductionorderid)
        });
        this.momjobnumbers = Array.from(new Set(momjobnumbers));
        this.mompartsdrawingnumbers = Array.from(new Set(mompartsdrawingnumbers));
      }
      let orderVo = {
        partorderplanid: momproductionorderid.join(","),   //部件计划id
        id: ids.join(","),
        startpage: this.currentPage,
        // limitlength: e?1000:this.pageSize,
        limitlength: 1000,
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
          this.yuancail_data = res.data
          window.localStorage.setItem("yuancail_data", JSON.stringify(res.data));
        } else {
          this.$message.error({  message: res.info });
        }
      });
    },
    //获取列表数据
    async getData(e, formdata) {
      await this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryComponentOrderList", JSON.stringify(formdata)).then((res) => {
        setTimeout(() => {
          this.loading = false;
        }, 500);

        if (res.status == 200) {
          if (Array.isArray(res.data)) {
            res.data.forEach((item, index) => {
              item.mommaterial = item.mrl
              item.momquota = item.momquota || 0  ///材料定额表中长度
              item.materialrate = item.qty * (Number(item.len) / item.momquota)  //计算材料利用率
              item.materialrate = item.materialrate > 0 ? item.materialrate.toFixed(2) : item.materialrate
              item.momdiameter = item.diameter
              item.momwallthickness = item.wallthick
            });
            if (!e) {
              this.total = res.count
              this.tableData = res.data;
            } else {
              this.arrlist = res.data;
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
              setTimeout(() => {
                this.$emit("selectclick", this.arrlist);
              }, 1000);
            }
          }
        } else {
          this.tableData = [];
          this.$message.error({  message: res.info });
        }
      }); return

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
      this.Materialcategory = [];
      this.Materialspecifications = [];
      this.$refs.ELTABLE.clearSelection();
      this.$emit("update:visible", false);
      // Tool.resetFrom(this.addFrom);
    },
   
  },
  //周期================
  created() {
  },
 
  destroy() { },
};
</script>
<style scoped>
.header_titles>span:nth-child(1){
  font-weight: 600;
}
.header_titles{
  padding-right: 10px;
}
::v-deep .el-dialog__body {
    padding: 15px !important;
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