<template>
  <el-dialog title="弯管常量" :close-on-click-modal="false" :visible.sync="dialogVisible" width="80%" top="4vh"
    :before-close="handleClose">
    <el-divider></el-divider>

    <el-form size="mini" :inline="true" :model="formInline">
      <el-form-item label="工号:">{{ formInline.momJobNumber }}
      </el-form-item>
      <el-form-item label="部件图号:">{{ formInline.momPartsDrawingNumber }}
      </el-form-item>
    </el-form>
    <div class="fx-b-c">
      <div class="fx" style="align-items: baseline;">
        <span class="f-title-icon f-text-orna-manage">
          <i class="f-icon f-icon-page-title-administer"></i>
        </span>
        <h4>详情</h4>
      </div>
      <div>
        <el-dropdown @command="addRow" trigger="click">
          <button style="margin-right: 10px;" class="btn  bgcolor">新增<i
              class="el-icon-arrow-down el-icon--right"></i></button>
          <el-dropdown-menu slot="dropdown">
            <el-dropdown-item v-for="(item,index) in mrlAndSpecOpt" :key="item.order" :command="item" :disabled="AddAble(item)">{{ item.mrl }} /
              {{ item.spec }}</el-dropdown-item>
          </el-dropdown-menu>
        </el-dropdown>

      </div>
    </div>
    <el-divider></el-divider>
    <el-tabs type="card" v-model="activeName">
      <el-tab-pane label="常量列表" name="second">
        <el-table :data="tableData" :height="tableheight" ref="tableDataref" v-loading="loading" border
          style="width: 100%" :header-cell-style="{ 'font-weight': 'bold', 'color': '#333' }">
          <el-table-column align="center" type="index" label="序号" width="50">
          </el-table-column>
          <el-table-column prop="mrl" label="材质">
          </el-table-column>
          <el-table-column prop="spec" label="规格">
          </el-table-column>
          <el-table-column prop="minWallThickness" label="直段最小壁厚">
            <template slot-scope="{ row }">
              <el-input-number v-model="row.minWallThickness" :min="0" label="请输入数字"></el-input-number>
            </template>
          </el-table-column>
          <el-table-column prop="corrosionAllowance" label="腐蚀裕量">
            <template slot-scope="{ row }">
              <el-input-number v-model="row.corrosionAllowance" :min="0" label="请输入数字" @change="computeBh(row)"></el-input-number>
            </template>
          </el-table-column>
          <el-table-column prop="negativeDeviation" label="-偏差(%)">
            <template slot-scope="{ row }">
              <el-input-number v-model="row.negativeDeviation" :min="0" :max="100" label="请输入数字"></el-input-number>
            </template>
          </el-table-column>
          <el-table-column prop="positiveDeviation" label="+偏差(%)">
            <template slot-scope="{ row }">
              <el-input-number v-model="row.positiveDeviation" :min="0" :max="100" label="请输入数字"></el-input-number>
            </template>
          </el-table-column>
        </el-table>
      </el-tab-pane>
    </el-tabs>
    <span slot="footer" class="dialog-footer">
      <el-button class="btn  bgcolor" @click="saveclick" :loading="loading">保 存</el-button>
      <el-button class="btn  " @click="handleClose">取 消</el-button>
    </span>


  </el-dialog>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";

export default {
  components: {
    VTable,
  },
  data () {
    return {
      tableheight: '400px',
      activeName: 'second',//卡片展示标识
      tableData: [],//表格数据
      yjyzzjyfromtab: [],//表格数据
      tableData1: [],//表格数据
      tableData2: [],//表格数据
      dialogVisible: false,//弹框显示
      innerVisible: false,//弹框显示
      formInline: { momlength: '', nextLength: '' },//表单
      WeldingProcedureList: [],
      mrlAndSpecOpt: [], // 材质规格列表
      selectOpt: {}, // 选中的材质规格
      loading: false,//加载数据状态
      // 切法的表头
      columns: [
      ],
    };
  },

  methods: {
    // 初始化
    async init (row) {
      this.formInline = JSON.parse(JSON.stringify(row))
      this.dialogVisible = true
      this.loadData()
    },
    // 加载数据
    loadData () {
      this.loading = true;
      let data =
      {
        "entityFilter": {
          "FilterConditions": [
            {
              "FilterField": "jobNumber",
              "Compare": 0,
              "Value": this.formInline.momJobNumber,
              "Expresstype": 0,
              "relation": 1
            }, {
              "FilterField": "partsDrawingNumber",
              "Compare": 0,
              "Value": this.formInline.momPartsDrawingNumber,
              "Expresstype": 0,
              "relation": 0
            }
          ],
          "IsUsePagination": false
        }
      };
      Promise.all([
        this.$get(`/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/mrlAndSpec/${this.formInline.momJobNumber}/${this.formInline.momPartsDrawingNumber}`, {
        }),
        this.$post('/api/dgmompt/dgmomgl/v1.0/elbowwtconfigpage_frm/extension/filter', data).then(res => {
          this.tableData = res.returnValue.result;
        })
      ]).then((res) => {
        this.tableData.forEach(item => {
          this.selectOpt[item.mrl + '_' + item.spec] = true;
        });
        this.mrlAndSpecOpt = res[0];
        this.mrlAndSpecOpt.forEach(item => { 
          item.order = item.mrl + '_' + item.spec;
        })
        
        this.loading = false;
      })

    },
    //  新增行
    async addRow (item) {
      const row = {
        order: item.mrl + '_' + item.spec,
        mrl: item.mrl,
        spec: item.spec,
        minWallThickness: 0,
        corrosionAllowance: 0.5,
        jobNumber: this.formInline.momJobNumber,
        partsDrawingNumber: this.formInline.momPartsDrawingNumber,
        positiveDeviation: 10,
        negativeDeviation: 10,
      }
      this.computeBh (row);
      this.tableData.push(row);
      this.selectOpt[item.order] = true;
    },
    AddAble (item) {
      return !!this.selectOpt[item.order]
    },
    // 保存
    saveclick () {
      this.loading = true
      this.$post('/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/elbowWtConfig',
        this.tableData.map((item, index, arr) => {
          return {
            "id": item.id,
            "mrl": item.mrl,
            "spec": item.spec,
            "minWallThickness": item.minWallThickness,
            "corrosionAllowance": item.corrosionAllowance,
            "jobNumber": this.formInline.momJobNumber,
            "partsDrawingNumber": this.formInline.momPartsDrawingNumber,
            "positiveDeviation": item.positiveDeviation,
            "negativeDeviation": item.negativeDeviation,
          }
        })
      ).then(res => {
        this.$message({
          message: '保存成功',
          type: 'success'
        });
        this.handleClose()
        this.$emit('search_click')
        this.loading = false
      }).catch((err) => {
        this.loading = false
      })
    },
    //关闭
    handleClose () {
      this.loading = false
      this.dialogVisible = false;
      this.selectOpt = {};
      this.columns = []
      this.tableData = []//表格数据= []
    },
    computeBh (row) {
      const i = row.spec.indexOf('×')+1;
      const j = row.spec.substring(i, row.spec.length)*1;
      if (j!== NaN) {
        row.minWallThickness = j * 0.9 - row.corrosionAllowance
      }
    },
  },
};
</script>
<style scoped>
.el-table__body-wrapper {
  height: 400px !important;
}

.MainHeader {
  display: flex;
  justify-content: space-between;
}

.el-form-item {
  padding: 0 18px;
}

/* .el-dialog__body {
    padding: 0
} */
</style>