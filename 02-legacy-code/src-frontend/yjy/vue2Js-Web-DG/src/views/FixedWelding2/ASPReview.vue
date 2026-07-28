<template>
  <el-dialog
    title="任务审批"
    center
    :visible.sync="dialogVisible"
    width="95%"
    :before-close="handleClose"
  >
    <el-container>
      <el-main>
        <VTable :isBorder="true" :columns="columns" :table-data="tableData">
         <template slot="djs" slot-scope="{ row }">
          <span>{{Number(row.apscurrentnum?row.apscurrentnum:0)*2  }}</span>
        </template>
          <template slot="dispatchtype" slot-scope="{ row }">
          <span v-if="row.dispatchtype == 5">固定焊手动生成</span>
          <span v-if="row.dispatchtype == 6">工段计划自动生成</span>
        </template>
          <template slot="checkstatus" slot-scope="{ row }">
            <el-switch
              active-color="var(--color)"
              inactive-color="#ccc"
              v-model="row.checkstatus"
            >
            </el-switch>
          </template>
          <template slot="reason" slot-scope="{ row }">
            <el-input v-model="row.reason" label="驳回原因"></el-input>
          </template>
          <template slot="cz" slot-scope="{ row }">
            <button class="btn ERRbgcolor" @click="delData_click(row)">
              删除
            </button>
          </template>
        </VTable>
      </el-main>
    </el-container>
    <span slot="footer" class="dialog-footer">
      <el-button class="btn bgcolor" @click="sp_Event">审批保存</el-button>
      <el-button class="btn" @click="handleClose">取 消</el-button>
    </span>
  </el-dialog>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  components: {
    VTable,
  },
  data() {
    return {
      dialogVisible: false,
      columns: [
      
        {
          label: "工号",
          prop: "jobnumber",
          align: "center",
          width: "150px",
        },
        {
          label: "部件图号",
          prop: "partsdrawingnumber",
          align: "center",
          width: "150px",
        },  {
          label: "项目名称",
          prop: "momprojectname",
          align: "center",
        },
        {
          label: "项目计划时间",
          prop: "momprojectplan",
          align: "center",
          width: "150px",
        },
        {
          label: "倒角数",
          slot: "djs",
          align: "center",
          width: "80px",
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
          align: "center",
          width: "150px",
        },
        {
          label: "生成方式",
          prop: "dispatchtype",
          align: "center",
          width: "140px",
          slot: "dispatchtype",
        },
        {
          label: "备注",
          prop: "remark",
          align: "center",
          width: "150px",
        },
        {
          label: "是否驳回",
          prop: "checkstatus",
          align: "center",
          slot: "checkstatus",
        },
        {
          label: "驳回原因",
          prop: "reason",
          align: "center",
          slot: "reason",
          width: "200px",
        },
      ],
      tableData: [],
    };
  },
  watch: {},
  methods: {
    //审批事件
    async sp_Event() {
      let flag = false;
      let data = this.tableData.map((item) => {
        if (item.checkstatus && !item.reason) {
          flag = true;
        }
        return {
          momtaskgroup: item.momtaskgroup,
          checkstatus: item.checkstatus,
          reason: item.reason,
        };
      });
      if (flag) {
        return this.$message({
          message: "驳回数据,需要填写驳回原因",
          type: "warning",
        });
      }
      let res = await this.$post(
        "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/checkWeldingTask",
        data
      );
      if (res.code == 200) {
        this.$message({
          message: res.msg,
          type: "success",
        });
        this.handleClose();
        this.$emit("search_click");
      } else {
        this.$message({
          message: res.msg,
          type: "warning",
        });
      }
      //
    },

    async init(TKtype, data) {
      this.dialogVisible = true;
      this.tableData =JSON.parse(JSON.stringify(data)) ;
    },
    handleClose() {
      this.tableData = [];
      this.dialogVisible = false;
    },
  },
};
</script>
<style>
.filename_box {
  position: relative;
}

.filename_select {
  width: 200px;
}

.filename_input {
  width: 200px;
  position: absolute;
}
</style>
