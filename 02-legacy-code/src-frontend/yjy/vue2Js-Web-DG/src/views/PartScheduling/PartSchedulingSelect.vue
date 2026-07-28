<template>
  <el-dialog top="4vh" title="部件选择" :visible.sync="dialogVisible" width="80%" :before-close="handleClose">

    <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
      <div>
        <el-form-item label="开始日期">
          <el-date-picker value-format="yyyy-MM-dd" style="width: 130px;" v-model="formInline.scrollplandatestar"
            type="date" placeholder="选择日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="结束日期">
          <el-date-picker value-format="yyyy-MM-dd" style="width: 130px;" v-model="formInline.scrollplandatesend"
            type="date" placeholder="选择日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="工号">
          <el-select filterable @change="momjobnumberchange" clearable placeholder="工号" no-data-text="加载中..."
            v-model="formInline.momjobnumber">
            <el-option :label="item.momjobnumber" :value="item.momjobnumber" v-for="(item, index) in JobNumberlist"
              :key="index + 'X'">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="部件图号">
          <el-select filterable clearable placeholder="部件图号" v-model="formInline.mompartsdrawingnumber">
            <el-option :label="item.mompartsdrawingnumber" :value="item.mompartsdrawingnumber"
              v-for="(item, index) in PartNumberList" :key="index + 'c'">
            </el-option>
          </el-select>
        </el-form-item>
      </div>
      <div>
        <el-form-item>
          <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="search_click">筛选</button>
        </el-form-item>
      </div>
    </el-form>

    <VTable :height="'62vh'" :isBorder="true" isType="selection" :loading="loading" :columns="columns"
      :table-data="tableData" @selection-change="handleSelectionChange">
      <template slot="orgcode_slot" slot-scope="{row,index}">
        <el-select v-model="row.orgcode" style="width:98%" placeholder="选择" >
          <el-option v-for="item in orgcodeOpt"
            :key="item.value"
            :label="item.label"
            :value="item.value">
          </el-option>
        </el-select>
        
      </template>
      <template slot="strscrollplandate" slot-scope="{row,index}">
        <div @click.stop="changedata">
          <el-date-picker value-format="yyyy-MM-dd" style="width:98%" v-model="row.strscrollplandate" type="date"
            placeholder="选择日期">
          </el-date-picker>
        </div>
      </template>

    </VTable>
    <span slot="footer" class="dialog-footer">
      <!-- <el-button class="btn  bgcolor" @click="save_click">预览</el-button> -->
      <el-button class="btn  bgcolor" @click="Preview_click" :loading="loading">预览</el-button>
      <el-button class="btn" @click="handleClose">取 消</el-button>
    </span>

    <el-dialog width="70%" title="部件选中预览" :visible.sync="innerVisible" append-to-body top="4vh">
      <div>
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>选中的部件</h4>
          <div style="padding: 0 10px;">
            <el-date-picker value-format="yyyy-MM-dd HH:mm:ss" type="datetime" v-model="times" placeholder="选择日期">
            </el-date-picker>
          </div>
          <el-button class="btn  bgcolor" @click="times_change">确定</el-button>
        </div>
        <VTable :isBorder="true" :loading="loadinginner" :columns="columns" :table-data="Selectdata">
          <template slot="orgcode_slot" slot-scope="{row,index}">
        <el-select v-model="row.orgcode" disabled placeholder="选择" >
          <el-option v-for="item in orgcodeOpt"
            :key="item.value"
            :label="item.label"
            :value="item.value">
          </el-option>
        </el-select>
        
      </template>
          <template slot="strscrollplandate" slot-scope="{row,index}">
            <el-date-picker disabled value-format="yyyy-MM-dd" style="width: 130px;" v-model="row.strscrollplandate"
              type="date" placeholder="选择日期">
            </el-date-picker>
          </template>
        </VTable>
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4> 本次排产产线最早可用时间</h4>
        </div>
        <VTable :loading="findLineManagementlistloding" :height="'300px'" :isBorder="true" :columns="columnsinner"
          :table-data="findLineManagementlist">
          <template slot="strscrollplandate" slot-scope="{row,index}">
            <el-date-picker value-format="yyyy-MM-dd" style="width: 130px;" v-model="row.strscrollplandate" type="date"
              placeholder="选择日期">
            </el-date-picker>
          </template>
          <template slot="freetime" slot-scope="{row,index}">

            <el-date-picker value-format="yyyy-MM-dd HH:mm:ss" v-model="row.freetime" type="datetime"
              placeholder="选择日期">
            </el-date-picker>
          </template>

        </VTable>

      </div>
      <span slot="footer" class="dialog-footer">
        <el-button class="btn  bgcolor" @click="save_click" :loading="findLineManagementlistloding">保存</el-button>
        <el-button class="btn" @click="innerVisible = false">取 消</el-button>

      </span>

    </el-dialog>
    <el-dialog title="进度消息框" center :visible="msgVisible" width="70%" :close-on-click-modal="false"
      :append-to-body="true">

      <div class="msg-box" ref="MSGBOX">
        <p v-for="item in msgArr">{{ item }}</p>
      </div>
    </el-dialog>

  </el-dialog></template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import * as WS from '@/utils/socket'
export default {
  components: {
    VTable,
  },
  data () {
    return {

      times: '',

      innerVisible: false,
      findLineManagementlistloding: false,
      formInline: { mompartsdrawingnumber: '', momjobnumber: '', scrollplandatesend: '', scrollplandatestar: '' },
      tableData: [],
      Selectdata: [],
      orgcodeOpt: [{
        label: "一线",
        value: "A102",
        order: 1,
      }, {
        label: "二线",
        value: "A102-2",
        order: 2,
      }, 
      ],
      columnsinner: [
        {
          label: "工厂",
          prop: "momfactoryname",
          align: "center",
        },
        {
          label: "厂区",
          prop: "momareaname",
          align: "center",
        },
        {
          label: "产线",
          prop: "momlinename",
          align: "center",
        },
        {
          label: "最早可用时间",
          prop: "freetime",
          align: "center",
          slot: 'freetime'
        },
      ],
      columns: [
        {
          label: "工号",
          prop: "momjobnumber",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "mompartsdrawingnumber",
          align: "center",
        },
        {
          label: "滚动计划",
          prop: "scrollplandatestr",
          align: "center",
        },
        {
          label: "车间编码",
          prop: "orgcode",
          slot: 'orgcode_slot',
          width: '150px'
        },
        {
          label: "计划日期",
          prop: "strscrollplandate",
          align: "center",
          slot: 'strscrollplandate',
          width: '160px'
        },
        {
          label: "切管头数",
          prop: "qgnumber",
          align: "center",
        },
        {
          label: "倒角头数",
          prop: "djnumber",
          align: "center",
        },
        {
          label: "磨光头数",
          prop: "mgnumber",
          align: "center",
        },
        {
          label: "机焊头数",
          prop: "jhnumber",
          align: "center",
        },
        {
          label: "弯管头数",
          prop: "wgnumber",
          align: "center",
        },
        {
          label: "管屏数量",
          prop: "gpnumber",
          align: "center",
        },
      ],
      loading: false,
      loadinginner: false,
      dialogVisible: false,
      isPagination: {//分页
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      JobNumberlist: [],
      PartNumberList: [],
      findLineManagementlist: [],
      uid: "",// 会话id
      msgVisible: false,
      msgArr: ['服务已启动，等待处理结果...'], // 消息
    }
  },
  methods: {
    // 选择完成日期确定 
    times_change () {
      if (!this.times) {
        this.$message({ message: '请先选择日期时间', type: 'error' }); return
      }
      this.findLineManagementlist.forEach(item => {
        if (!item.freetime) {
          item.freetime = this.times
        }
        if (new Date(this.times).getTime() > new Date(item.freetime).getTime()) {
          item.freetime = this.times
        }
      })
      this.times = ''
      // this.$message({
      //         message: '未选择数据',
      //         type: 'error'
      //     });
    },
    changedata () { },
    Preview_click () {
      if (this.Selectdata.length == 0) {
        return this.$message({
          message: '未选择数据',
          type: 'error'
        });
      }
      let str = "";
      let data = [];
      let order = 1;
      this.Selectdata.some(item => {
        if (!item.strscrollplandate) {
          str += "计划日期必填,"
        }
        if (!item.orgcode) {
          str += "车间编码必填,"
        }
        data.push({
          id: item.id,
          strscrollplandate: item.strscrollplandate
        }) 
        order = this.orgcodeOpt.find(v => v.value == item.orgcode).order;
        return !!str;
      })
      if (str) {
        return this.$message({
          message: str,
          type: 'error'
        });
      }
      this.innerVisible = true;

      this.findLineManagement(order)
    },
    async findLineManagement (order) {
      this.findLineManagementlistloding = true
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/PartScheduling/findLineManagement', {
        momlinecode: order
      })//排产保存
      this.findLineManagementlist = res.data
      this.findLineManagementlistloding = false
    },
    async save_click () {
      let dgMomLineManagementList = this.findLineManagementlist.filter(item => {
        console.log(item.freetime);
        return item.freetime
      })
      if (dgMomLineManagementList.length == 0) {
        return this.$message({
          message: '无保存产线数据,请选中可用时间',
          type: 'warning'
        });
      }
      this.initWebSocket();
      let arr=[...this.Selectdata]
      arr.forEach(item => {
        item.linename = item.orgcode
      })
      let obj =
      {
        dgMomPartPlanInfoList: arr,
        dgMomLineManagementList: dgMomLineManagementList
      }
      // console.log(obj);return
      this.findLineManagementlistloding = true
      let res = await this.$post('http://10.81.132.31:8010/api/dgmompt/dgmomgl/v1.0/mom/PartScheduling/savePartPlanProductionScheduling',
        { ...obj ,uid:this.uid,})//排产保存

      if (res.code == 200) {
        this.$message({
          message: res.msg,
          type: 'success'

        });
        this.innerVisible = false
        this.handleClose()
        this.findLineManagementlist = []
        this.$emit('search_click')
        this.findLineManagementlistloding = false
      } else {
        this.findLineManagementlistloding = false
        this.$message({
          message: res.msg,
          type: 'warning'
        });
        this.msgVisible = false;
      }

    },
    async getPartPlanList () {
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
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/PartScheduling/findPartPlanList', {
        ...this.formInline
      })
      if(res.data){ 
        res.data.forEach(item => {
          item.orgcode = ''
        })
      }
      this.tableData = res.data
      // 设置默认的车间编码 
      const defaultCode = this.orgcodeOpt[0].value;
      this.tableData.forEach(v => v.orgcode = defaultCode);
      this.loading = false
    },
    handleClose () {
      this.findLineManagementlistloding = false
      this.dialogVisible = false
      this.formInline = { mompartsdrawingnumber: '', momjobnumber: '', scrollplandatesend: '', scrollplandatestar: '' }
    },
    async init () {
      this.dialogVisible = true
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/PartScheduling/queryJobNumber', {

      })
      this.JobNumberlist = res.data
      this.getbjth()
      // this.getPartPlanList()
    },
    async momjobnumberchange () {
      this.getbjth()
    },

    async getbjth () {
      this.formInline.mompartsdrawingnumber = ''
      let res1 = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/PartScheduling/queryPartNumber', {
        momjobnumber: this.formInline.momjobnumber
      })
      this.PartNumberList = res1.data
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
      this.getPartPlanList()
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