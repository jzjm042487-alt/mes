<template>
  <el-dialog top="50px" title="计划选择" :visible.sync="dialogVisible" width="90%" :before-close="handleClose">

    <el-form size="mini" :model="formInline" class="MainHeader" label-width="90px">
      <el-form-item label="开始日期">
        <el-date-picker value-format="yyyy-MM-dd" style="width: 150px;" v-model="formInline.scrollplandatestar"
          type="date" placeholder="选择日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="结束日期">
        <el-date-picker value-format="yyyy-MM-dd" style="width: 150px;" v-model="formInline.scrollplandatesend"
          type="date" placeholder="选择日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="工号">
        <el-select filterable @change="momjobnumberchange" clearable placeholder="工号" v-model="formInline.part_no"
        no-data-text="加载中...">
          <el-option :label="item.momjobnumber" :value="item.momjobnumber" v-for="(item, index) in JobNumberlist"
            :key="index + 'X'">
          </el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="部件图号">
        <el-select filterable clearable placeholder="部件图号" v-model="formInline.part_drawing_no">
          <el-option :label="item.mompartsdrawingnumber" :value="item.mompartsdrawingnumber"
            v-for="(item, index) in PartNumberList" :key="index + 'c'">
          </el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="产线">
        <el-select filterable clearable placeholder="产线" v-model="formInline.momlineid">
          <el-option :label="item.momlinename" :value="item.id" v-for="(item, index) in LineManagementList"
            :key="index + 'cm'">
          </el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="材质">
        <el-input v-model="formInline.qfbmommaterialquality" placeholder="材质"></el-input>
      </el-form-item>
      <el-form-item label="外径">
        <el-input v-model="formInline.qfbmomoutsidediameter" placeholder="外径"></el-input>
      </el-form-item>
      <el-form-item label="壁厚">
        <el-input v-model="formInline.qfbmomwallthickness" placeholder="壁厚"></el-input>
      </el-form-item>
      <el-form-item label="长度">
        <el-input v-model="formInline.qfbmomlength" placeholder="长度"></el-input>
      </el-form-item>
      <el-form-item label="切法明细">
        <el-input v-model="formInline.qfbmompipesection" placeholder="切法明细"></el-input>
      </el-form-item>
      <el-form-item label="下发状态" style="margin-right: auto;">
        <el-select filterable style="width: 140px;" clearable placeholder="状态" v-model="formInline.jkstatus">
          <el-option label="已下发" :value="1"></el-option>
          <el-option label="未下发" :value="0"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button class="btn  bgcolor" v-preventReClick icon="el-icon-search" :loading="loading"
          @click="search_click">筛选</el-button>
      </el-form-item>
    </el-form>

    <VTable :height="'55vh'" :isBorder="true" isType="selection" :loading="loading" :columns="columns"
      :table-data="tableData" @selection-change="handleSelectionChange">
      <template slot="plan_start_time" slot-scope="{row,index}">
        {{ formatdata(row.plan_start_time) }}
      </template>
      <template slot="plan_end_time" slot-scope="{row,index}">
        {{ formatdata(row.plan_end_time) }}
      </template>

    </VTable>
    <span slot="footer" class="dialog-footer">
      <el-button class="btn  bgcolor" @click="xf_click" :loading="loading">下发</el-button>
      <el-button class="btn" @click="handleClose">取 消</el-button>
    </span>

    <el-dialog title="下发进度消息框" center :visible="msgVisible" width="70%" :close-on-click-modal="false"
      :append-to-body="true">

      <div class="msg-box" ref="MSGBOX">
        <p v-for="item in msgArr">{{ item }}</p>
      </div>
    </el-dialog>

  </el-dialog>
</template>
<script>
import moment from 'moment';
import VTable from "@/components/Table_Component/Table_Component.vue";
import * as WS from '@/utils/socket'

export default {
  components: {
    VTable,
  },
  data () {
    return {
      formInline: {
        part_drawing_no: '',
        part_no: '',
        scrollplandatesend: '',
        scrollplandatestar: '',
        qfbmommaterialquality: "", //材质
        qfbmomoutsidediameter: "", //外径
        qfbmomwallthickness: "", //壁厚
        qfbmomlength: "", //长度
        qfbmompipesection: "", //明细
        jkstatus: 0, //状态
      },
      tableData: [],
      Selectdata: [],
      columns: [
        {
          label: "工号",
          prop: "part_no",
          align: "center",
          width: '100px'
        },
        {
          label: "部件图号",
          prop: "part_drawing_no",
          align: "center",
          width: '100px'
        },
        {
          label: "材质",
          prop: "materia_quality",
          align: "center",
          width: '160px'
        },
        {
          label: "外径",
          prop: "outside_diameter",
          align: "center",
          width: '80px'
        },
        {
          label: "壁厚",
          prop: "wall_thickness",
          align: "center",
          width: '80px'
        },
        {
          label: "长度",
          prop: "material_length",
          align: "center",
          width: '80px'
        },
        {
          label: "切法预览",
          prop: "qfbmompipesection",
          align: "center",
          minWidth: '200px'
        },
        {
          label: "根数",
          prop: "material_number",
          align: "center",
          width: '80px'
        },
        {
          label: "产线",
          prop: "line_name",
          align: "center",
          width: '200px'
        },
        {
          label: "开始时间",
          prop: "plan_start_time",
          align: "center",
          minWidth: '150px',
          slot: 'plan_start_time'
        },
        {
          label: "结束时间",
          prop: "plan_end_time",
          align: "center",
          minWidth: '150px',
          slot: 'plan_end_time'
        },
        {
          label: "分组号",
          prop: "sequence_no",
          align: "center",
          width: '80px'
        },
      ],
      loading: false,
      dialogVisible: false,
      isPagination: {//分页
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      JobNumberlist: [],
      PartNumberList: [],
      LineManagementList: [],
      uid: "",// 会话id
      msgVisible: false,
      msgArr: ['服务已启动，等待处理结果...'], // 消息
    }
  },
  methods: {
    formatdata (value) {
      let date = moment(value).format('YYYY-MM-DD HH:mm:ss')
      return date
    },
    async xf_click () {
      if (this.Selectdata.length == 0) {
        return this.$message({
          message: '未选择下发数据',
          type: 'warning'
        });
      }
      this.initWebSocket();
      let idList = this.Selectdata.map(item => {
        return item.id
      })
      this.loading = true
      console.log('下发=>', this.uid);
      this.$post("/api/dgmompt/dgmomgl/v1.0/productCatalog/insertProductCatalogData", {
      }).then(res0 => {
        if (res0.code===200) {
          this.$post("/api/dgmompt/dgmomgl/v1.0/productCatalog/dataPush", {}).then(async (res1) => {
            if (res1.code === 200) {

              let res = await this.$post('http://10.81.132.31:8010/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/momToJKPostProductionPlanBLX', {
                id: idList.toString(),
                uid:this.uid,
              })

              if (res.code == 200) {
                this.$message({
                  message: res.msg,
                  type: 'success'

                });
                this.handleClose()
                this.$emit('search_click')
                this.loading = false
              } else {
                this.loading = false
                this.$message({
                  message: res.msg,
                  type: 'error'
                });
                this.msgVisible = false;
              }

            }
          })
        }
      })
      

    },
    // 加载数据
    async PartSchedulingDate () {
      if (!this.formInline.part_no) {
        return this.$message({
          message: "请选择工号",
          type: 'warning'
        });
      }
      if (!this.formInline.part_drawing_no) {
        return this.$message({
          message: "请选择部件图号",
          type: 'warning'
        });
      }

      this.loading = true
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/queryPartSchedulingDate', {
        ...this.formInline,
        uid: this.uid,
      })
      this.tableData = res.data
      this.loading = false
    },
    handleClose () {
      this.dialogVisible = false;
      Object.assign(this.formInline,{
        part_drawing_no: '',
        part_no: '',
        scrollplandatesend: '',
        scrollplandatestar: '',
        qfbmommaterialquality: "", //材质
        qfbmomoutsidediameter: "", //外径
        qfbmomwallthickness: "", //壁厚
        qfbmomlength: "", //长度
        qfbmompipesection: "", //明细
        jkstatus: 0, //状态
      })
    },
    async init () {
      this.dialogVisible = true
      this.$post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/queryJobNumber', {

      }).then((res) => {
        this.JobNumberlist = res.data
      })
      this.$post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/queryLineManagementList', {

      }).then((res1) => {
        this.LineManagementList = res1.data
      })
      this.getbjth()
      // this.PartSchedulingDate()
    },
    async momjobnumberchange () {
      this.getbjth()
    },

    async getbjth () {
      this.formInline.part_drawing_no = ''
      this.$post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/queryPartNumber', {
        momjobnumber: this.formInline.part_no
      }).then((res) => {
        this.PartNumberList = res.data
      })
    },
    // 获取选中的ids
    handleSelectionChange (e) {
      this.idsTablelist = e
      let ids = [];
      e.length && e.forEach((item) => {
        ids.push(item.id);
      });
      this.ids = e;
      this.Selectdata = e
    },
    search_click () {
      this.PartSchedulingDate()
    },

    initWebSocket () {
      this.msgVisible = true;
      WS.init(this.uid, this.handleWebSocket);
    },
    // 消息回调
    handleWebSocket (str) {
      if (typeof str === 'string') {
        this.msgArr.push(str);
        this.$refs.MSGBOX&&this.$refs.MSGBOX.scrollBy(0,40);
        if (str.includes('最终结束')) {
          setTimeout(() => {
            this.msgArr=['服务已启动，等待处理结果...'];
            this.msgVisible = false;
          }, 1000);
        }
      }
    },
  },
  created () {
    for (let i = 0; i < 8; i++) {
      this.uid += '' + parseInt(Math.random() * 10);
    }
    this.uid += new Date().getTime();
    console.log('初始化=>',this.uid );

  },
  mounted () {
    // 初始化weosocket
    WS.init(this.uid);
  },
  destroyed () {
    WS.close()
    console.log('结束=>',);
    // 离开路由之后断开websocket连接
  },
}
</script>
<style>
.MainHeader {
  display: flex;
  flex-wrap: wrap;
}

.el-dialog__footer {
  text-align: center !important
}

.el-select,
.el-input {
  width: 150px;
}

.msg-box {
  overflow-y: auto;
  max-height: 60vh;
}
</style>