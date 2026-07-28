
<template>
  <!-- 排料审批 改成 预览 -->
  <el-dialog title="预览" top="4vh" :visible.sync="dialogVisible" width="90%" :before-close="handleClose">
    <el-container>
      <el-main style="padding: 0;">
        <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
          <div>
            <el-form-item label="原料长度" v-if="activeName=='first'">
              <el-select clearable filterable @change="search_click(1)" v-model="formInline.momlength" placeholder="原料长度">
                <el-option v-for="item in momlengthoptions" :key="item.momlength" :label="item.momlength"
                  :value="item.momlength">
                </el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="下料长度" v-if="activeName=='second'">
              <el-input clearable placeholder="下料长度" v-model="formInline.nextLength" :min="1" 
                @keyup.enter.native="search_click(2)"  onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"  type="number"></el-input>
            </el-form-item>
          </div>
          <div>
            <el-form-item>
              <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="search_click(3)"
                v-if="activeName !== 'third'">查询</button>
            </el-form-item>
            <!-- <span v-show="selectiondata.momapprovestatus!=2">
            <el-form-item > <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                @click="addclick">新增</button>
            </el-form-item>
            <el-form-item> <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="Editclick"
                v-if="activeName !== 'third'">修改</button>
            </el-form-item>
            <el-form-item> <button class="btn ERRbgcolor" v-preventReClick icon="el-icon-search"
                @click="Delclick">删除</button>
            </el-form-item>
            <el-form-item> <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="TG_click"
                v-if="activeName !== 'third'">通过</button>
            </el-form-item></span> -->
          </div>
        </el-form>
        <el-tabs @tab-click="handleClick" type="card" v-model="activeName">
          <el-tab-pane label="切法" name="first">
            <div>
              <VTable :isBorder="true" isType="selection" ref="mainTable" height="57vh" :loading="loading" :columns="columns" :table-data="tableData"
                :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
                @selection-change="handleSelectionChange">
              </VTable>
            </div>
          </el-tab-pane>
          <el-tab-pane label="拼法" name="second">
            <VTable :isBorder="true" isType="selection" height="57vh" :loading="loading" :columns="columns1" :table-data="tableData1"
              :isPagination="isPagination1" @handlePageSize="handlePageSize1" @handlePageNumber="handlePageNumber1"
              @selection-change="handleSelectionChange1">
            </VTable>
          </el-tab-pane>
          <!-- <el-tab-pane label="原材料入库" name="third">
            <VTable :isBorder="true" isType="selection"  height="50vh" :loading="loading" :columns="columns2" :table-data="tableData2"
              :isPagination="isPagination2" @handlePageSize="handlePageSize2" @handlePageNumber="handlePageNumber2"
              @selection-change="handleSelectionChange2">
            </VTable>
          </el-tab-pane> -->
        </el-tabs>
      </el-main>
    </el-container>
    <EditandaddQf @search_click="search_click" ref="editandaddqfRef" :selectiondata="selectiondata"></EditandaddQf>
    <EditandaddPf @search_click="search_click" ref="editandaddpfRef" :selectiondata="selectiondata"></EditandaddPf>
    <el-dialog title="原材料入库新增" center @closed="YCLhandleClose" append-to-body :visible.sync="YCLVisible" width="80%"
      :before-close="YCLhandleClose">
      <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="YCLaddclick">新增</button>

      <!-- <el-form :model="formLabelAlign" :rules="rules" ref="formLabelAlign" label-width="100px" class="demo-ruleForm">
        <el-form-item label="材质" prop="mommaterialquality">
          <el-select style="width: 250px;" v-model="formLabelAlign.mommaterialquality" placeholder="请选择材质">
            <el-option label="区域一" value="shanghai"></el-option>
            <el-option label="区域二" value="beijing"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="规格" prop="momspecifications">
          <el-select style="width: 250px;" v-model="formLabelAlign.momspecifications" placeholder="请选择规格">
            <el-option label="区域一" value="shanghai"></el-option>
            <el-option label="区域二" value="beijing"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="长度" prop="momlength">
          <el-input style="width: 250px;" v-model.number="formLabelAlign.momlength"></el-input>
        </el-form-item>
        <el-form-item label="数量" prop="momnumber">
          <el-input style="width: 250px;" v-model.number="formLabelAlign.momnumber"></el-input>
        </el-form-item>
      </el-form> -->
      <el-form :model="formLabelAlign" :rules="rules" ref="formLabelAlign" label-width="100px" class="demo-ruleForm">
        <VTable :isBorder="true" isType="selection" :columns="columns2" :table-data="tableData3">
          <template slot="mommaterialquality" slot-scope="{row}">
            <el-form-item prop="mommaterialquality">
              <el-select v-model="formLabelAlign.mommaterialquality" placeholder="请选择材质">
                <el-option label="区域一" value="shanghai"></el-option>
                <el-option label="区域二" value="beijing"></el-option>
              </el-select>
            </el-form-item>
          </template>
          <template slot="momspecifications" slot-scope="{row}">
            <el-form-item prop="momspecifications">
              <el-select v-model="formLabelAlign.momspecifications" placeholder="请选择规格">
                <el-option label="区域一" value="shanghai"></el-option>
                <el-option label="区域二" value="beijing"></el-option>
              </el-select>
            </el-form-item>
          </template>
          <template slot="momlength" slot-scope="{row}">
            <el-form-item prop="momlength">
              <el-input v-model.number="formLabelAlign.momlength"></el-input>
            </el-form-item>
          </template>
          <template slot="momnumber" slot-scope="{row}">
            <el-form-item prop="momnumber">
              <el-input v-model.number="formLabelAlign.momnumber"></el-input>
            </el-form-item>
          </template>
        </VTable>
      </el-form>
      <span slot="footer" class="dialog-footer">
        <el-button class="btn  bgcolor" @click="YCLsaveclick">报 存</el-button>
        <el-button class="btn  " @click="YCLhandleClose">取 消</el-button>

      </span>
    </el-dialog>
  </el-dialog>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import EditandaddQf from "./EditandaddQf.vue"
import EditandaddPf from "./EditandaddPf.vue"
export default {
  components: {
    VTable,
    EditandaddQf,
    EditandaddPf
  },
  data() {
    return {
      rules: {
        momnumber: [
          { required: true, message: '请输入数量', trigger: 'blur' },
          { type: 'number', message: '数量必须为数字值' }
        ],
        momlength: [
          { required: true, message: '请输入长度', trigger: 'blur' },
          { type: 'number', message: '数量必须为数字值' }
        ],
        momspecifications: [
          { required: true, message: '请选择规格', trigger: 'change' }
        ],
        mommaterialquality: [
          { required: true, message: '请选择材质', trigger: 'change' }
        ],

      },
      momlengthoptions: [],//原料长度的下拉数据
      qfselect: [],//切法选中的数据
      pfselect: [],//切法选中的数据
      activeName: 'first',//卡片展示标识
      tableData: [],//表格数据
      tableData1: [],//表格数据
      tableData2: [],//表格数据
      formLabelAlign: { tableData2: [] },//表格数据
      dialogVisible: false,//弹框显示
      formInline: { momlength: '', nextLength: '' },//表单
      //切法的分页
      isPagination: {//分页
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 100,
      },
      //执法的分页
      isPagination1: {//分页
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 50,
      },
      isPagination2: {//分页
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 50,
      },
      loading: false,//加载数据状态
      // 切法的表头
      columns: [
      ],
      //执法的表头
      columns1: [
      ],
      //执法的表头
      columns2: [
        {
          label: "材质",
          prop: "mommaterialquality",
          align: "center",
          slot: "mommaterialquality",
        },
        {
          label: "规格",
          prop: "momspecifications",
          align: "center",
          slot: 'momspecifications'
        },
        {
          label: "长度",
          prop: "momlength",
          align: "center",
          slot: "momlength"
        },
        {
          label: "数量",
          prop: "momnumber",
          align: "center",
          slot: "momnumber",
        },
      ],
      selectiondata: {},//切法选中的数据
      YCLVisible: false,//原材料新增
      //原材料新增
      tableData3: [],
    };
  },
  updated(){
    this.$refs.mainTable.$refs.multipleTable.doLayout()
  },
  methods: {
    //通过
    TG_click(){
      // layoutApprovePass
      this.$confirm('审核后，不能再次调整切法和拼法数据')
        .then(async _ => {
          let res = await this.$post('api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/layoutApprovePass', {
        id:  this.selectiondata.id,
      })
      if (res.code == 200) {
        this.$message({
          message: res.msg,
          type: 'success'

        });
        this.dialogVisible = false
        this.$emit('search_click')
      } else {
        this.$message({
          message: res.msg,
          type: 'error'
        });
      }
        })
        .catch(_ => {

        });
    },
    YCLaddclick() {
      this.tableData3.push({})
    },
    //原材料
    YCLsaveclick() {
      this.$refs['formLabelAlign'].validate((valid) => {
        if (valid) {
          // return this.$message({
          //   message: '',
          //   type: 'warning'
          // });
        }
      })
    },
    //获取原材料库存数据
    async getMaterialData() {
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/findRawMaterialData', {
        momby1: this.selectiondata.momby1,
        momby2: this.selectiondata.momby2,
        id: this.selectiondata.id,
      })

      this.momlengthoptions = res.data
    },
    //删除
    Delclick() {
      let ids = []

      if (this.activeName == 'first') {
        if (this.qfselect.length == 0) {
          return this.$message({
            message: '未勾选数据',
            type: 'warning'
          });
        }
        this.qfselect.map(item => {
          ids.push(item.id)
        })
        this.qfdel('deleteQfData', ids)
      } else if (this.activeName == 'second') {
        if (this.pfselect.length == 0) {
          return this.$message({
            message: '未勾选数据',
            type: 'warning'
          });
        }
        this.pfselect.map(item => {
          ids.push(item.id)
        })
        this.qfdel('pfDelete', ids)
      }
    },
    //切法删除
    async qfdel(api, ids) {
      this.$confirm('确认删除选择数据')
        .then(async _ => {
          let res = await this.$post('api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/'+api, {
        id: ids.toString(),
      })
      console.log(res)
      if (res.code == 200) {
        this.$message({
          message: res.msg,
          type: 'success'

        });
        this.search_click()
      } else {
        this.$message({
          message: res.msg,
          type: 'error'
        });
      }

        })
        .catch(_ => {

        });

    },
    async getinitdataQF() {
      this.loading = true
      let urlapi = "?limitlength=" + this.isPagination.pageSize + "&startpage=" + this.isPagination.pageNumber
      //获取切法的表头
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/findQfTableHeard', { id: this.selectiondata.id })
      this.columns = res.data.map(item => {
        return { label: item.lm, prop: item.zd, align: 'center', with: '200px' }
      })
       this.columns.forEach(item=>{
        item.width = '120px'
      })
      //获取切法字段
      let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/findQfTableData/' + this.isPagination.pageSize + "/" + this.isPagination.pageNumber, {
        id: this.selectiondata.id,
        momlength:this.formInline.momlength
      })
      if (!res1.data) {
        this.loading = false
        this.$message({
          message: '！无数据',
          type: 'error'
        });
        return
      }
      this.isPagination.total = res1.totality
      this.tableData = res1.data.map(item => {
        if (item.momapprovestatus == 1) {
          item.momapprovestatus = '提交审批'
        } else {
          item.momapprovestatus = '已审批'
        }
        return item
      })
      this.loading = false
    },
    async getinitdataPF() {
      this.loading = true
      //获取拼法的表头
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/getHeadFiled',
        {
          id: this.selectiondata.id,
          nextLength: this.formInline.nextLength,
        })
      this.columns1 = res.data.map(item => {
        return { label: item.lm, prop: item.zd, align: 'center', with: '200px' }
      })
      this.columns1.forEach(item=>{
        item.width = '120px'
      })
      let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/pageSearchPFDetail', {
        id: this.selectiondata.id,
        nextLength:this.formInline.nextLength,
        pageNum: this.isPagination1.pageNumber,
        pageSize: this.isPagination1.pageSize
      })
      if (!res1.data) {
        this.loading = false
        this.$message({
          message: '！无数据',
          type: 'error'
        });
        return
      }
      this.isPagination1.total = res1.totality
      this.tableData1 = res1.data.map(item => {
        if (item.momapprovestatus == 1) {
          item.momapprovestatus = '提交审批'
        } else {
          item.momapprovestatus = '已审批'
        }
        return item
      })
      this.loading = false
    },
    addclick() {
      if (this.activeName == 'first') {
        this.$refs.editandaddqfRef.init()
      } else if (this.activeName == 'second') {
        this.$refs.editandaddpfRef.init()
      } else if (this.activeName == 'third') {
        this.YCLVisible = true
      }
    },
    Editclick() {
      if (this.activeName == 'first') {
        this.qfedit()
      } else if (this.activeName == 'second') {
        if (this.pfselect.length !== 1) {
          return this.$message({
            message: '请选择一条数据修改',
            type: 'warning'
          });
        }
        this.$refs.editandaddpfRef.editinit(this.pfselect[0])
      }

    },
    async qfedit() {
      if (this.qfselect.length !== 1) {
        return this.$message({
          message: '请选择一条数据修改',
          type: 'warning'
        });
      }
      if (this.qfselect[0].momstockdemand == '是') {
        let res = await this.$post('api/dgmompt/dgmomgl/v1.0/mom/LayoutApprove/editQfCheckData', {
          momby1: this.selectiondata.id,
          mommaterialquality: this.selectiondata.momby1,
          momspecifications: this.selectiondata.momby2,
          momlength: this.qfselect[0].momstocklength,
          momnumber: this.qfselect[0].momnumber,
          id: this.qfselect[0].id

        })
        console.log(res);
        if (res.code == 5000) {
          this.$message({
            message: res.msg + '无法修改',
            type: 'error'
          });
        } else {
          this.$refs.editandaddqfRef.editinit(this.qfselect[0])
        }
      } else {
        this.$refs.editandaddqfRef.editinit(this.qfselect[0])
      }

    },
    init(selectiondata) {
      this.selectiondata = selectiondata
      this.dialogVisible = true
      this.getinitdataQF()
      this.getMaterialData()
      this.getinitdataPF()
    },
    //加载数据
    search_click(e) {
      if (this.activeName == 'first') {
        if(e==1||e==3){
          this.isPagination.pageNumber=1
        }
        this.getinitdataQF()
      } else if (this.activeName == 'second') {
        if(e==2||e==3){
          this.isPagination1.pageNumber=1
        }
        this.getinitdataPF()
      }
    },
    //关闭弹框大
    handleClose(done) {
      done();
    },
    //关闭小弹框
    YCLhandleClose(done) {
      this.YCLVisible = false
    },
    // tab切换
    handleClick(tab, event) {
        // this.isPagination.pageNumber = 1;
      // this.search_click()
    },
    // 获取选中的ids切法的
    handleSelectionChange(e) {
      // console.log("选中", e);
      this.qfselect = e
      this.isPagination.pageNumber = 1;

    },
    //切法的分页
    handlePageNumber(e) {
      // console.log("页码", e);
      this.isPagination.pageNumber = e;
      this.search_click()
    },
    // 一页显示条数  //切法的分页
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.search_click()
    },
    //执法
    handleSelectionChange1(e) {
      this.pfselect = e;
      this.isPagination.pageNumber = 1;
      this.isPagination.pageSize = e;
    },
    //执法
    handlePageNumber1(e) {
      this.isPagination1.pageNumber = e;
      this.search_click()
    },
    // 一页显示条数 //执法
    handlePageSize1(e) {
      this.isPagination1.pageSize = e;
      this.search_click()
    },
    //执法
    handleSelectionChange2(e) {
      // console.log("选中", e);
      this.pfselect = e;
    },
    //执法
    handlePageNumber2(e) {
      // console.log("页码", e);
      // this.isPagination.pageNumber = e;

    },
    // 一页显示条数 //执法
    handlePageSize2(e) {
      // console.log("一页显示条数", e);
      // this.isPagination1.pageNumber = 1;
      // this.isPagination1.pageSize = e;
      this.search_click()
    },
  },
  created() {

  },
};
</script>
<style scoped>
.MainHeader {
  display: flex;
  justify-content: space-between;
}
</style>