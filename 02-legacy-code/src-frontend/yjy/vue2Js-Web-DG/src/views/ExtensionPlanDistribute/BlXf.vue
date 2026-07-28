<template>
  <el-dialog top="50px" title="计划选择" :visible.sync="dialogVisible" width="90%" :before-close="handleClose">

    <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
      <div>
        <el-form-item label="开始日期">
          <el-date-picker style="width: 260px;" type="daterange" range-separator="至" start-placeholder="开始日期"
            end-placeholder="结束日期" value-format="yyyy-MM-dd" v-model="formInline.momplanstarttimestr"
            placeholder="选择日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="产线">
          <el-select filterable clearable placeholder="产线" style="width: 140px;" v-model="formInline.momlineid">
            <el-option :label="item.momlinename" :value="item.id" v-for="(item, index) in LineManagementList"
              :key="index + 'cm'">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="工号">
          <el-select filterable style="width: 140px;" @change="momjobnumberchange" clearable placeholder="工号"
            v-model="formInline.momjobnumber" no-data-text="加载中...">
            <el-option :label="item.momjobnumber" :value="item.momjobnumber" v-for="(item, index) in JobNumberlist"
              :key="index + 'X'">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="部件图号">
          <el-select filterable style="width: 140px;" clearable placeholder="部件图号" @change="getPartAble"
            v-model="formInline.mompartsdrawingnumber">
            <el-option :label="item.mompartsdrawingnumber" :value="item.mompartsdrawingnumber"
              v-for="(item, index) in PartNumberList" :key="index + 'c'">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="零件图号">
          <el-input v-model="formInline.momcomponentdrawingno" placeholder="零件图号"></el-input>
        </el-form-item>
        <el-form-item label="元件图号">
          <el-input v-model="formInline.jhno" placeholder="元件图号"></el-input>
        </el-form-item>
        <el-form-item label="下发状态">
          <el-select filterable style="width: 140px;" clearable placeholder="状态" v-model="formInline.momby5">
            <el-option label="已下发" :value="1"></el-option>
            <el-option label="未下发" :value="0"></el-option>
          </el-select>
        </el-form-item>

      </div>
      <div>
        <el-form-item>
          <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="search_click">筛选</button>
        </el-form-item>
      </div>
    </el-form>

    <VTable :height="'450px'" :isBorder="true" isType="selection" :loading="loading" :columns="columns"
      :table-data="tableData" @selection-change="handleSelectionChange">
      <template slot="momby5" slot-scope="{row,index}">
        {{ row.momby5 == 1 ? '已下发' : '未下发' }}
      </template>
    </VTable>
    <span slot="footer" class="dialog-footer">
      <el-button class="btn  bgcolor" @click="xf_click" :loading="loading" :disabled="submitAble">下发</el-button>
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
      formInline: {
        mompartsdrawingnumber: '',
        momjobnumber: '',
        momplanendtimestr: [],
        momplanstarttimestr: [],
        momcomponentdrawingno: "",//零件图号
        jhno: "",//元件图号
        momby5: 0,//状态
      },
      partValid: {}, // 部件id
      submitAble: true, // 表单提交按钮
      tableData: [],
      Selectdata: [],
      columns: [
        {
          label: "工号",
          prop: "momjobnumber",
          align: "center",
          width: '100px'
        },
        {
          label: "部件图号",
          prop: "mompartsdrawingnumber",
          align: "center",
          width: '130px'
        },
        {
          label: "零件图号",
          prop: "momcomponentdrawingno",
          align: "center",
          width: '130px'
        },
        {
          label: "元件图号",
          prop: "jhno",
          align: "center",
          width: '130px'
        },
        {
          label: "长度",
          prop: "momlength",
          align: "center",
          width: '80px'
        },
        {
          label: "拼法预览",
          prop: "momspellingdetail",
          align: "center",
          width: '250px'
        },
        {
          label: "计划数量",
          prop: "momplanquantity",
          align: "center",
          width: '80px'
        },
        {
          label: "产线",
          prop: "momlinename",
          align: "center",
          width: '100px'
        },
        {
          label: "开始时间",
          prop: "momplanstarttimestr",
          align: "center",
          width: '160px',
        },
        {
          label: "结束时间",
          prop: "momplanendtimestr",
          align: "center",
          width: '160px',
        },
        {
          label: "分组号",
          prop: "groupno",
          align: "center",
          width: '80px'
        },
        {
          label: "下发状态",
          prop: "momby5",
          align: "center",
          width: 'auto',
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
      let res = await this.$post('http://10.81.132.31:8010/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/xfExtensionPlanListWXF', {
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
    // 判断部件能否下发
    getPartAble (val) { 
      this.$post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/queryPartHKData', {
        id: this.partValid[val]
      }).then((res) => {
        this.submitAble = res.code !== 200;
        this.$message({
          message: res.msg,
          type: 'warning'
        });
       }).catch(err => { 
        this.submitAble = true;
      })
    },
    async PartSchedulingDate () {
      if (!this.formInline.momjobnumber) {
        return this.$message({
          message: "请选择工号",
          type: 'warning'
        });
      }
      if (!this.formInline.mompartsdrawingnumber) {
        return this.$message({
          message: "请选择部件图号",
          type: 'warning'
        });
      }

      this.loading = true

      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/findExtensionPlanListWXF', {
        momlineid: this.formInline.momlineid,
        momjobnumber: this.formInline.momjobnumber,
        mompartsdrawingnumber: this.formInline.mompartsdrawingnumber,
        momplanstarttimestr1: this.formInline.momplanstarttimestr ? this.formInline.momplanstarttimestr[0] : '',
        momplanstarttimestr2: this.formInline.momplanstarttimestr ? this.formInline.momplanstarttimestr[1] : '',
        momplanendtimestr1: this.formInline.momplanendtimestr ? this.formInline.momplanendtimestr[0] : '',
        momplanendtimestr2: this.formInline.momplanendtimestr ? this.formInline.momplanendtimestr[1] : '',

        momcomponentdrawingno: this.formInline.momcomponentdrawingno,//零件图号
        jhno: this.formInline.jhno,//元件图号
        momby5: this.formInline.momby5,//状态
      })
      this.tableData = res.data
      this.loading = false
    },
    handleClose () {
      this.dialogVisible = false;
      Object.assign(this.formInline, {
        mompartsdrawingnumber: '',
        momjobnumber: '',
        momplanendtimestr: [],
        momplanstarttimestr: [],
        momcomponentdrawingno: "",//零件图号
        jhno: "",//元件图号
        momby5: 0,//状态
      })
    },
    async init () {
      this.dialogVisible = true
      this.$post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/queryJobNumber', {
        linename  : 'A102-2',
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
      this.formInline.mompartsdrawingnumber = ''
      this.$post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/queryPartNumber', {
        momjobnumber: this.formInline.momjobnumber,
        linename  : 'A102-2',
      }).then((res1) => {
        this.PartNumberList = res1.data
        this.partValid = {};
        this.PartNumberList.forEach(item => {
          this.partValid[item.mompartsdrawingnumber] = item.id;
        });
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
      console.log('str=>', str);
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
  justify-content: space-between
}

.el-dialog__footer {
  text-align: center !important
}
.msg-box {
  overflow-y: auto;
  max-height: 60vh;
}
</style>