<template>
  <el-dialog top="50px" title="计划选择" :visible.sync="dialogVisible" width="90%" :before-close="handleClose">

    <el-form size="mini" :inline="true" :model="formInline" class="MainHeader" label-width="90px">
      <el-form-item label="产线">
        <el-select filterable clearable placeholder="产线" style="width: 140px;" v-model="formInline.momlineid">
          <el-option :label="item.momlinename" :value="item.id" v-for="(item, index) in LineManagementList"
            :key="index + 'cm'">
          </el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="工号">
        <el-select filterable style="width: 140px;" @change="momjobnumberchange" clearable placeholder="工号"
          v-model="formInline.jobnumber" no-data-text="加载中...">
          <el-option :label="item.momjobnumber" :value="item.momjobnumber" v-for="(item, index) in JobNumberlist"
            :key="index + 'X'">
          </el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="部件图号">
        <el-select filterable style="width: 140px;" clearable placeholder="部件图号"
          v-model="formInline.partsdrawingnumber">
          <el-option :label="item.mompartsdrawingnumber" :value="item.mompartsdrawingnumber"
            v-for="(item, index) in PartNumberList" :key="index + 'c'">
          </el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="零件图号">
        <el-input v-model="formInline.componentdrawingnumber" placeholder="零件图号"></el-input>
      </el-form-item>
      <el-form-item label="下发状态">
        <el-select filterable style="width: 140px;" clearable placeholder="状态" v-model="formInline.xfzt">
          <el-option label="已下发" :value="1"></el-option>
          <el-option label="未下发" :value="0"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="开始日期">
        <el-date-picker type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期"
          value-format="yyyy-MM-dd" v-model="formInline.momplanstarttimestr" placeholder="选择日期" style="width: 220px;">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="结束日期" style="margin-right: auto;">
        <el-date-picker value-format="yyyy-MM-dd" v-model="formInline.momplanendtimestr" type="daterange"
          range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" placeholder="选择日期" style="width: 220px;">
        </el-date-picker>
      </el-form-item>
      <el-form-item>
        <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="search_click">筛选</button>
      </el-form-item>
      <div>
      </div>
    </el-form>

    <VTable :height="'450px'" :isBorder="true" isType="selection" :loading="loading" :columns="columns"
      :table-data="tableData" @selection-change="handleSelectionChange">
      <template slot="plan_start_time" slot-scope="{row,index}">
        {{ row.begindatestr }}
      </template>
      <template slot="plan_end_time" slot-scope="{row,index}">
        {{ row.enddatestr }}
      </template>
      <template slot="momby5" slot-scope="{row,index}">
        {{ row.momby5 == 1 ? '已下发' : '未下发' }}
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
  </el-dialog></template>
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
      formInline: { partsdrawingnumber: '', jobnumber: '', momplanendtimestr: [], momplanstarttimestr: [], xfzt: 0, componentdrawingnumber: "" },
      tableData: [],
      Selectdata: [],
      columns: [
        {
          label: "工号",
          prop: "jobnumber",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "partsdrawingnumber",
          align: "center",
        },
        {
          label: "零件图号",
          prop: "componentdrawingnumber",
          align: "center",
        },
        {
          label: "计划数量",
          prop: "momdemandqty",
          align: "center",
          width:'90px'
        },
        {
          label: "产线",
          prop: "momlinename",
          align: "center",
        },
        {
          label: "开始时间",
          prop: "plan_start_time",
          align: "center",
          width: '110px',
          slot: 'plan_start_time',
          width:'156px'
        },
        {
          label: "结束时间",
          prop: "plan_end_time",
          align: "center",
          width: '110px',
          slot: 'plan_end_time',
          width:'156px'
        },
        // {
        //   label: "分组号",
        //   prop: "groupno",
        //   align: "center",
        //   width: '80px'
        // },
        {
          label: "下发状态",
          prop: "momby5",
          align: "center",
          slot: 'momby5'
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
      if (!value) {
        return ''
      }
      let date = moment(value).format('YYYY-MM-DD')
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
      let res = await this.$post('http://10.81.132.31:8010/api/dgmompt/dgmomgl/v1.0/mom/PartScheduling/bendingPlanToScada/6', {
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
    },
    async PartSchedulingDate () {
      if (!this.formInline.jobnumber) {
        return this.$message({
          message: "请选择工号",
          type: 'warning'
        });
      }
      if (!this.formInline.partsdrawingnumber) {
        return this.$message({
          message: "请选择部件图号",
          type: 'warning'
        });
      }
      this.loading = true

      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/PartScheduling/findBendingPlanToScada', {
        momlineid: this.formInline.momlineid,
        jobnumber: this.formInline.jobnumber,
        partsdrawingnumber: this.formInline.partsdrawingnumber,
        momplanstarttimestr1: this.formInline.momplanstarttimestr ? this.formInline.momplanstarttimestr[0] : '',
        momplanstarttimestr2: this.formInline.momplanstarttimestr ? this.formInline.momplanstarttimestr[1] : '',
        momplanendtimestr1: this.formInline.momplanendtimestr ? this.formInline.momplanendtimestr[0] : '',
        momplanendtimestr2: this.formInline.momplanendtimestr ? this.formInline.momplanendtimestr[1] : '',
        xfzt: this.formInline.xfzt, 
        componentdrawingnumber: this.formInline.componentdrawingnumber,
      })
      this.tableData = res.data
      this.loading = false
    },
    handleClose () {
      this.dialogVisible = false
      this.formInline = {
        partsdrawingnumber: '', jobnumber: '', momplanendtimestr: [], momplanstarttimestr: [], xfzt: 0,
        componentdrawingnumber: ""
      }
    },
    async init () {
      this.dialogVisible = true
      this.$post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/queryJobNumber', {linename  : 'A102-2'}).then((res) => {
        this.JobNumberlist = res.data
      })
      this.$post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/queryLineManagementList', {
      }).then((res) => {
        this.LineManagementList = res.data
      })
      this.getbjth()
      // this.PartSchedulingDate()
    },
    async momjobnumberchange () {
      this.getbjth()
    },

    async getbjth () {
      this.formInline.partsdrawingnumber = ''
      this.$post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/queryPartNumber', {
        momjobnumber: this.formInline.jobnumber,
        linename  : 'A102-2'
      }).then((res)=>{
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
        this.$refs.MSGBOX && this.$refs.MSGBOX.scrollBy(0, 40);
        if (str.includes('最终结束')) {
          setTimeout(() => {
            this.msgArr = ['服务已启动，等待处理结果...'];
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
    console.log('初始化=>', this.uid);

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
  flex-wrap: wrap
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