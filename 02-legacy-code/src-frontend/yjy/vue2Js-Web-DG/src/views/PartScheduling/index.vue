<template>
  <div id="spmain">
    <el-container>
      <el-main>
        <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
          <div>
            <!-- <el-form-item label="排产人">
              <el-input clearable placeholder="排产人" style="width: 140px" @keyup.enter.native="search_click"
                v-model="formInline.momproschedulper"></el-input>
            </el-form-item> -->
            <el-form-item label="排产日期">
              <el-date-picker value-format="yyyy-MM-dd" v-model="formInline.momproschedultime" type="daterange"
                range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期">
              </el-date-picker>
            </el-form-item>
            <el-form-item label="排产状态">
              <el-select clearable placeholder="排产状态" v-model="formInline.momproschedulstatue">
                <el-option label="未返回" value="0">
                </el-option>
                <el-option label="已返回" value="1">
                </el-option>
              </el-select>
            </el-form-item>
          </div>
          <div>
            <!-- <router-link to="/FixedWelding">taas</router-link> -->
            <el-form-item>
              <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="search_click">筛选</button>
            </el-form-item>
            <el-form-item> <button class="btn  bgcolor" v-preventReClick icon="el-icon-search"
                @click="pc_click">排产</button>
            </el-form-item>
            <el-form-item>
            </el-form-item>
          </div>
        </el-form>

        <VTable :isBorder="true" isType="selection" height="75vh" :loading="loading" :columns="columns"
          :table-data="tableData" :isPagination="isPagination" @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber" @selection-change="handleSelectionChange">
          <template slot="momproschedulstatue" slot-scope="{row,index}">
            <el-tag effect="dark" type="info" v-if="row.momproschedulstatue == 0">未返回</el-tag>
            <el-tag effect="dark" type="success" v-if="row.momproschedulstatue == 1">已返回</el-tag>
          </template>
          <template slot="momproschedultime" slot-scope="{row,index}">
            {{ formatdata1(row.momproschedultime) }}
          </template>
          <template slot="momproschedultimeDate" slot-scope="{row,index}">
            {{ formatdata(row.momproschedultime) }}
          </template>
          <template slot="momproschedulreturn" slot-scope="{row,index}">
            {{ formatdata1(row.momproschedulreturn) }}
          </template>
          <template slot="option" slot-scope="{row,index}">
            <button class="btn  bgcolor" style="margin-right: 10px;" @click.stop="cx_click(row, 1)" v-preventReClick
              icon="el-icon-search">排产请求参数</button>
            <button class="btn  bgcolor" @click.stop="cx_click(row, 2)" v-preventReClick
              icon="el-icon-search">排产返回结果</button>
            <el-button type="warning" @click.stop="backReq(row)" v-preventReClick size="mini"
              style="margin-left: 8px;">撤回</el-button>
          </template>
        </VTable>
      </el-main>
    </el-container>
    <PartSchedulingSelect @search_click="search_click" ref="PartSchedulingSelect"></PartSchedulingSelect>
    <el-dialog title="排产查看" :visible.sync="dialogTableVisible" :before-close="handleClose">
      <div style="height: 600px;overflow:scroll;">
        <button class="btn  bgcolor" @click.stop="copyText" v-preventReClick icon="el-icon-search">复制</button>
        <button class="btn  bgcolor" @click.stop="repeatReq" v-preventReClick icon="el-icon-search"
          style="margin-left: 8px;">重发</button>
        <json-viewer v-loading="loadingjson" :value="findPartSchedulingParamterAndResult" :expand-depth=3>
        </json-viewer>
      </div>

    </el-dialog>
  </div>
</template>
<script>
import moment from 'moment';
import JsonViewer from 'vue-json-viewer'
import VTable from "@/components/Table_Component/Table_Component.vue";
import PartSchedulingSelect from "./PartSchedulingSelect.vue";
export default {
  components: {
    JsonViewer,
    VTable,
    PartSchedulingSelect
  },
  data () {
    return {
      formInline: { momproschedultime: [], momproschedulper: '', momproschedulstatue: "" },//搜索的内容
      loading: false,//表格加载
      loadingjson: false,//表格加载
      columns: [
        {
          label: "排产状态",
          prop: "momproschedulstatue",
          align: "center",
          slot: 'momproschedulstatue',
          width: '150px'
        },
        // {
        //   label: "排产人",
        //   prop: "momproschedulper",
        //   align: "center",
        //   width: '150px'
        // },
        {
          label: "排产日期",
          prop: "momproschedultime",
          align: "center",
          slot: 'momproschedultimeDate',
          width: '150px'
        },
        {
          label: "排产时间",
          prop: "momproschedultime",
          align: "center",
          slot: "momproschedultime",
          width: '250px'
        },
        {
          label: "部件计划信息",
          prop: "momby2",
          align: "center",
          width: '250px'
        },
        {
          label: "返回时间",
          prop: "momproschedulreturn",
          align: "center",
          slot: "momproschedulreturn"
          , width: '200px'
        },
        {
          label: "接口状态",
          prop: "momby5",
          align: "center",
        },
        {
          label: "接口返回信息",
          prop: "momby4",
          align: "center",
        },
        {
          label: "操作",
          prop: "option",
          align: "center",
          slot: "option",
          width: "330px"
        },
      ],//表格头
      tableData: [],//表格数据
      isPagination: {//分页
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      selectId: "",//选中行的id
      Selectdata: [],
      dialogTableVisible: false,
      findPartSchedulingParamterAndResult: '',
    }
  },
  created () {
    this.getmindata()
  },
  methods: {
    // 复制
    copyText () {
      let data = JSON.stringify(this.findPartSchedulingParamterAndResult)
      if (!data) {
        return this.$message.error('无复制数据')
      }
      console.log(navigator.clipboard, window.isSecureContext);
      if (navigator.clipboard && window.isSecureContext) {
        navigator.clipboard.writeText(data).then(() => {
          this.$message.success('复制成功')
        }).catch((error) => {
          this.$message.error('复制失败')
        })
      } else {
        // 创建text area
        let textArea = document.createElement("textarea");
        textArea.value = data;
        // 使text area不在viewport，同时设置不可见
        textArea.style.position = "absolute";
        textArea.style.opacity = 0;
        textArea.style.left = "-999999px";
        textArea.style.top = "-999999px";
        document.body.appendChild(textArea);
        textArea.focus();
        textArea.select();
        return new Promise((res, rej) => {
          // 执行复制命令并移除文本框
          document.execCommand('copy') ? res() : rej();
          textArea.remove();
          this.$message.success('复制成功')
        });
      }

    },
    // 重发
    repeatReq () {
      this.$post("http://10.81.132.31:8010/api/dgmompt/dgmomgl/v1.0/mom/PartScheduling/retransmissionPartPlanProductionScheduling", {
        id: this.selectId,
        requestparameterbody: JSON.stringify(this.findPartSchedulingParamterAndResult) 
      }).then((res) => {
        if (res.code === 200) {
          this.$message({
            message: res.msg,
            type: 'success'
          });
        }
      })

    },
    // 撤回
    backReq (row) {
      this.$post("http://10.81.132.31:8010/api/dgmompt/dgmomgl/v1.0/mom/PartScheduling/revocationPartPlanProductionScheduling", {
        id: row.id,
        momby2: row.momby2
      }).then((res) => {
        if (res.code === 200) {
          this.$message({
            message: res.msg,
            type: 'success'
          });
        }
        this.search_click();
      })

    },
    handleClose () {
      this.dialogTableVisible = false
    },
    //格式化时间
    formatdata (value) {
      let date = moment(value).format('YYYY-MM-DD')
      return date
    },
    //格式化时间
    formatdata1 (value) {
      if (value) {
        let date = moment(value).format('YYYY-MM-DD HH:mm:ss ')
        // let date = moment(value).format('YYYY-MM-DD hh:mm:ss ')
        return date
      } else {
        return ''
      }

    },
    async getmindata () {
      // let urlapi = "?limitlength=" + this.isPagination.pageSize + "&startpage=" + this.isPagination.pageNumber
      // 
      this.loading = true
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/PartScheduling/findPartPlanProductionSchedulingJL' + "/" + this.isPagination.pageSize + "/" + this.isPagination.pageNumber, {
        momproschedulper: this.formInline.momproschedulper,
        momproschedulstatue: this.formInline.momproschedulstatue,
        momproschedultimestar: this.formInline.momproschedultime ? this.formInline.momproschedultime[0] : '',
        momproschedultimeend: this.formInline.momproschedultime ? this.formInline.momproschedultime[1] : '',
      })

      this.tableData = res.data
      this.isPagination.total = res.totality
      this.loading = false
    },
    //排产
    pc_click () {
      this.$refs.PartSchedulingSelect.init()
    },
    //查询
    async cx_click (row, type) {
      this.dialogTableVisible = true
      this.loadingjson = true;
      this.selectId = row.id;
      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/PartScheduling/findPartSchedulingParamterAndResult', {
        id: row.id,
        paramtype: type
      })
      console.log(res);

      this.findPartSchedulingParamterAndResult = res.data || '';
      console.log(this.findPartSchedulingParamterAndResult, res.data);
      // if (this.Selectdata.length !== 1) {
      //     return this.$message({
      //         message: '请选择一条数据审批',
      //         type: 'warning'
      //     });
      // }
      // console.log(this.Selectdata);
      // this.$refs.PartSchedulingSelect.init(this.Selectdata[0])
      this.loadingjson = false
    },
    // 获取选中的ids
    handleSelectionChange (e) {
      console.log("选中", e);
      this.idsTablelist = e
      let ids = [];
      e.length && e.forEach((item) => {
        ids.push(item.id);
      });
      this.ids = e;
      this.Selectdata = e
    },
    handlePageNumber (e) {
      console.log("页码", e);
      this.isPagination.pageNumber = e;
    },
    // 一页显示条数
    handlePageSize (e) {
      console.log("一页显示条数", e);
      this.isPagination.pageSize = e;
      this.getmindata()
    },
    search_click () {
      this.getmindata()
    }
  },


}
</script>
<style scoped>
#spmain {
  padding: 10px
}

.MainHeader {
  display: flex;
  justify-content: space-between
}
</style>