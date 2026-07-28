<template>
  <el-dialog top="10px" title="固定焊计划修改" center :visible.sync="dialogVisible" width="95%" :before-close="handleClose">
    <div class="fx" style="align-items: baseline">
      <span class="f-title-icon f-text-orna-manage">
        <i class="f-icon f-icon-page-title-administer"></i>
      </span>
      <h4>固定焊计划</h4>
    </div>
    <VTable :height="'63vh'" :isBorder="true" isType="selection" :loading="loading" :columns="columns"
      :table-data="tableDatazd" @selection-change="handleSelectionChange">
      <template slot="componentgid" slot-scope="{ row, index }">
          <el-select  clearable  placeholder="零件图号"
            filterable  v-model="row.componentgid"  >
            <el-option
              v-for="item in row.Partdrawingnumberdata"
              :key="item.id"
              :label="item.componentdrawingnumber"
              :value="item.id"
            >
            </el-option>
          </el-select>
        </template>
      <template slot="momdjhnumber" slot-scope="{ row }">
        <el-input v-model="row.momdjhnumber" onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
          type="number" min="1" label="对接焊口数"></el-input>
      </template>
      <template slot="momjhfnumber" slot-scope="{ row }">
        <el-input v-model="row.momjhfnumber" onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
          type="number" min="1" label="角焊缝焊口数"></el-input>
      </template>
      <template slot="remark" slot-scope="{ row }">
        <el-input v-model="row.remark" clearable></el-input>
      </template>
      <template slot="dispatchtype" slot-scope="{ row }">
        <span v-if="row.dispatchtype == 6">工段计划自动生成</span>
      </template>
      <template slot="apscurrentnum" slot-scope="{ row }">
        <span>{{ formatezhf(row) }}</span>
      </template>
      <template slot="djs" slot-scope="{ row }">
        <span>{{ formatedjh(row) }}</span>
      </template>
      <template slot="mrl" slot-scope="{ row, index }">
        <el-input clearable placeholder="材质" style="width: 120px" v-model="row.mrl"></el-input>
      </template>
      <template slot="diameter" slot-scope="{ row, index }">
        <el-input clearable placeholder="外径" style="width: 120px" v-model="row.diameter"></el-input>
      </template>
      <template slot="wallthick" slot-scope="{ row, index }">
        <el-input clearable placeholder="壁厚" style="width: 120px" v-model="row.wallthick"></el-input>
      </template>
      <template slot="djhks" slot-scope="{ row }">
        <el-input-number @change="zhkschange(row, 1)" v-model="row.djhks" :precision="0" :min="1"
          label="对接焊口数"></el-input-number>
      </template>
      <!--  @change="zhkschange(row, 2)" -->
      <template slot="jhfhks" slot-scope="{ row }">
        <el-input-number v-model="row.jhfhks" :precision="0" :min="1" label="角焊缝焊口数"></el-input-number>
      </template>
      <template slot="momlong" slot-scope="{ row }">
        <el-input v-model="row.momlong" type="number" clearable></el-input>
      </template>
      <template slot="momwidth" slot-scope="{ row }">
        <el-input v-model="row.momwidth" type="number" clearable></el-input>
      </template>
      <template slot="momheight" slot-scope="{ row }">
        <el-input v-model="row.momheight" type="number" clearable></el-input>
      </template>
      <template slot="remark" slot-scope="{ row }">
        <el-input v-model="row.remark" clearable></el-input>
      </template>
      <template slot="dispatchtype" slot-scope="{ row }">
        <span v-if="row.dispatchtype == 5">固定焊手动生成</span>
        <span v-if="row.dispatchtype == 6">工段计划自动生成</span>
      </template>
    </VTable>

    <span slot="footer" class="dialog-footer">
      <el-button class="btn bgcolor" :disabled="loading" @click="saveclick">提 交</el-button>
      <el-button class="btn" :disabled="loading" @click="handleClose">取 消</el-button>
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
      loading: false,
      jobnumberList: [],
      tableDatazd: [
        { zhks: 101, scmethod: "手动计划" },
        { zhks: 201, scmethod: "自动计划" },
      ],
      columns: [

        {
          label: "工号",
          prop: "jobnumber",
          align: "center",
          width: "150px",
        },
        {
          label: "部件图号",
          width: "150px",
          prop: "partsdrawingnumber",
          align: "center",
        }, {
          label: "项目名称",
          width: "150px",
          prop: "momprojectname",
          align: "center",
        },
        {
          label: "项目计划时间",
          prop: "momprojectplan",
          align: "center",
          width: "150px"
        },
        {
          label: "零件图号",
          prop: "componentgid",
          align: "center",
          width: "150px",
          slot:'componentgid'
        },
        {
          label: "总焊口数",
          prop: "apscurrentnum",
          align: "center",
          width: "120px",
          slot: 'apscurrentnum'
        },
        {
          label: "对接焊口数",
          prop: "momdjhnumber",
          align: "center",
          width: "130px",
          slot: "momdjhnumber",
        },
        {
          label: "角焊缝焊口数",
          prop: "momjhfnumber",
          align: "center",
          width: "130px",
          slot: "momjhfnumber",
        },
        {
          label: "长",
          prop: "momlong",
          align: "center",
          slot: "momlong",
          width: '100px'
        },
        {
          label: "宽",
          prop: "momwidth",
          align: "center",
          slot: "momwidth",
          width: '100px'
        },
        {
          label: "高",
          prop: "momheight",
          align: "center",
          slot: "momheight",
          width: '100px'
        },
        {
          label: "备注",
          prop: "remark",
          align: "center",
          slot: "remark",
          width: '150px'
        },
        {
          label: "材质",
          prop: "mrl",
          align: "center",
          width: "140px",
          slot: 'mrl'
        },
        {
          label: "外径",
          prop: "diameter",
          align: "center",
          width: "140px",
          slot: 'diameter'
        },
        {
          label: "壁厚",
          prop: "wallthick",
          align: "center",
          width: "140px",
          slot: 'wallthick'
        },
        {
          label: "倒角数",
          prop: "djs",
          align: "center",
          width: "120px",
          slot: 'djs'
        },
        {
          label: "生成方式",
          prop: "dispatchtype",
          align: "center",
          width: "140px",
          slot: "dispatchtype"
        },
        // {
        //   label: "材质",
        //   prop: "mrl",
        //   align: "center",
        //   width: "150px",
        //   slot:'mrl'
        // },
        // {
        //   label: "外径",
        //   prop: "diameter",
        //   align: "center",
        //   width: "150px",
        //   slot:'diameter'
        // },
        // {
        //   label: "壁厚",
        //   prop: "wallthick",
        //   align: "center",
        //   width: "150px",
        //   slot:'wallthick'
        // },
        // {
        //   label: "倒角数",
        //   prop: "djs",
        //   align: "center",
        //   width: "150px",
        //   slot: "djs",
        // },
        // {
        //   label: "对接焊口数",
        //   prop: "momdjhnumber",
        //   align: "center",
        //   width: "130px",
        //   slot: "momdjhnumber",
        // },
        // {
        //   label: "角焊缝焊口数",
        //   prop: "momjhfnumber",
        //   align: "center",
        //   width: "130px",
        //   slot: "momjhfnumber",
        // },
        // {
        //   label: "总焊口数",
        //   prop: "apscurrentnum",
        //   align: "center",
        //   width: "150px",
        //   slot: "apscurrentnum",
        // },
        // {
        //   label: "生成方式",
        //   prop: "dispatchtype",
        //   align: "center",
        //   width: "140px",
        //   slot: "dispatchtype",
        // },
        // {
        //   label: "备注",
        //   prop: "remark",
        //   align: "center",
        //   width: "150px",
        //   slot: "remark",
        // },
      ], //表格头
      loading:false,
    };
  },
  watch: {},
  methods: {
    formatezhf(row) {
      let m = 0;
      m = row.apscurrentnum =
        Number(row.momdjhnumber ? row.momdjhnumber : 0) +
        Number(row.momjhfnumber ? row.momjhfnumber : 0);

      return m;
    },
    formatedjh(row) {
      let m = 0;
      //  +
      Number(row.momjhfnumber ? row.momjhfnumber : 0)
      m = (Number(row.momdjhnumber ? row.momdjhnumber : 0)) * 2;
      return m;
    },
    async saveclick() {

      let flag = "";
      this.tableDatazd.map((item) => {
        item.apscurrentnum = Number(item.momdjhnumber ? item.momdjhnumber : 0) + Number(item.momjhfnumber ? item.momjhfnumber : 0)
        if (!(item.momjhfnumber || item.momdjhnumber)) {
          //判断是否有一个必填
          flag = "手动生成数据对接焊，角焊缝必填一个";
        }
      });
      for (let index = 0; index < this.tableDatazd.length; index++) {
        if (this.tableDatazd[index].momjhfnumber) {
          if (!this.tableDatazd[index].momlong || !this.tableDatazd[index].momwidth || !this.tableDatazd[index].momheight) {
            this.$message({ message: '长，宽，高，请填写完整', type: 'error' }); return
          }
          if (!this.tableDatazd[index].momlong<0 || !this.tableDatazd[index].momwidth<0 || !this.tableDatazd[index].momheight<0) {
            this.$message({ message: '长，宽，高，不能小于0', type: 'error' }); return
          }
        }
        if (!this.tableDatazd[index].momjhfnumber) {
          if (this.tableDatazd[index].momlong || this.tableDatazd[index].momwidth || this.tableDatazd[index].momheight) {
            this.$message({ message: '角焊缝焊口数未填，长，宽，高，不需要填写', type: 'error' }); return
          }
        }
      }
      if (flag) {
        return this.$message({
          message: flag,
          type: "warning",
        });
      }
      this.loading=true
      let res = await this.$post("/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/editSaveWeldingTask",this.tableDatazd);
      this.loading=false
      if (res.code == 200) {
        this.$message({ message: res.msg,type: "success",});
        this.handleClose();
        this.$emit("search_click");
      } else {
        this.$message({message: res.msg,type: "error",});
      }
    },
    zhkschange(row, type) {
      if (row.scmethod == "手动计划") {
        this.zhkschange2(row, type);
      } else {
        this.zhkschange1(row, type);
      }
    },
    zhkschange1(row, type) {
      if (type == 1) {
        row.jhfhks =
          Number(row.zhks ? row.zhks : 0) - Number(row.djhks ? row.djhks : 0);
      } else {
        row.djhks =
          Number(row.zhks ? row.zhks : 0) - Number(row.jhfhks ? row.jhfhks : 0);
      }
    },
    zhkschange2(row) {
      row.zhks =
        Number(row.jhfhks ? row.jhfhks : 0) + Number(row.djhks ? row.djhks : 0);
      row.djs = row.zhks * 2;
    },



    async init(y, table) {
      this.dialogVisible = true;
      let tableDatazd=JSON.parse(JSON.stringify(table));
     this.get_data(tableDatazd)
   
    },
     get_data(tableDatazd){
    tableDatazd.forEach(async(item,index) => {
        let res = await  this.$post("/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/queryComponentNumber",{ssbjid: item.ssbjid});
        tableDatazd[index].Partdrawingnumberdata = res.data;
        this.$set(tableDatazd, index, tableDatazd[index]);
      });
      this.tableDatazd = tableDatazd
      console.log( this.tableDatazd)
    },

    handleClose() {
      this.loading=false
      this.tableDatazd = [];
      this.dialogVisible = false;
    }, // 获取选中的ids
    handleSelectionChange(e) {
      this.Selectdata = e;
    },
  },
};
</script>
