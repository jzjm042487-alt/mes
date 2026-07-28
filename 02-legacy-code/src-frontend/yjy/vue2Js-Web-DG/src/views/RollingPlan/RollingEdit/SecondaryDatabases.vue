<template>
  <el-dialog  title="库存查询" :visible.sync="dialogVisible" width="85%" :before-close="handleClose">
    <!-- 搜索条件 -->
    <div style="height: 500px;">
      <el-form size="mini" :inline="true" :model="formInline" class="MainHeader">
        <div>
          <el-form-item label="仓库编码">
            <el-select v-model="formData.wareCode" @change="search_click" placeholder="仓库编码">
              <el-option v-for="(item,index) in codeOpt" :key="index" :label="item.type" :value="item.parms"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="物料标识编码">
            <el-select v-model="formData.itemNo" placeholder="物料标识编码" remote :remote-method="getNoOpt" filterable >
              <el-option v-for="(item,index) in noOpt" :key="index" :label="item.itemCode" :value="item.itemCode"></el-option>
            </el-select>
          </el-form-item>
        </div>
        <div>
          <el-form-item>
            <button class="btn  bgcolor" v-preventReClick icon="el-icon-search" @click="search_click">筛选</button>
          </el-form-item>
        </div>
      </el-form>
      <VTable :height="'480px'" :isBorder="true" isType="selection" :loading="loading" :columns="columns"
        :table-data="tableData" @selection-change="handleSelectionChange">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #type_slot="{ row }">
          <el-tag type="info" v-if="row.itemType == 10" effect="dark">原材料</el-tag>
          <el-tag type="warning" v-else-if="row.itemType == 21" effect="dark">管段</el-tag>
          <el-tag type="" v-else-if="row.itemType == 22" effect="dark">管圈</el-tag>
        </template>
      </VTable>


    </div>
    <span slot="footer" class="dialog-footer">
      <!-- <el-button class="btn  bgcolor" @click="select_click">确认</el-button> -->
      <el-button class="btn" @click="handleClose">取 消</el-button>
    </span>
  </el-dialog>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
// 编码下拉
export default {
  components: {
    VTable,
  },
  data () {
    return {
      //查询条件
      formData: {
        wareCode: '',
        itemNo: '',
      },
      codeOpt: [
        {
          type: "原材料智能立库",
          parms: "RawAuto",
        }, {
          type: "原材料地装人工库",
          parms: "RawManual",
        }, {
          type: "半成品地堆库",
          parms: "SemiManual",
        }, {
          type: "焊前智能立体库",
          parms: "GphqAuto",
        }, {
          type: "焊前地堆人工库",
          parms: "GphqManual",
        }, {
          type: "中间智能立体库",
          parms: "GphhAuto",
        },
      ],
      noOpt: [],
      formInline: {},//搜索的内容
      loading: false,//表格加载
      columns: [
        {
          label: "WMS物料标识",
          prop: "itemId",
          width:"156px",
        }, {
          label: "物料名称",
          prop: "itemName",
          width:"156px",
        }, {
          label: "物料编码",
          prop: "itemCode",
          width:"156px",
        }, {
          label: "目标仓库编码",
          prop: "wareCode",
          width:"156px",
        }, {
          label: "WMS货位编码",
          prop: "cellCode",
          width:"156px",
        }, {
          label: "物料数量",
          prop: "quantity",
          width:"156px",
        }, {
          label: "长度(mm)",
          prop: "length",
          width:"156px",
        }, {
          label: "外径",
          prop: "externalDiameter",
          width:"156px",
        }, {
          label: "壁厚",
          prop: "thickNess",
          width:"156px",
        }, {
          label: "材质",
          prop: "mrl",
          width:"156px",
        }, {
          label: "左坡口",
          prop: "leftChamfer",
          width:"156px",
        }, {
          label: "右坡口",
          prop: "rightChamfer",
          width:"156px",
        }, {
          label: "左内镗",
          prop: "leftinsideboring",
          width:"156px",
        }, {
          label: "右内镗",
          prop: "rightinsideboring",
          width:"156px",
        }, {
          label: "左缩口",
          prop: "leftnecking",
          width:"156px",
        }, {
          label: "右缩口",
          prop: "rightnecking",
          width:"156px",
        }, {
          label: "左磨光",
          prop: "leftpolish",
          width:"156px",
        }, {
          label: "右磨光",
          prop: "rightpolish",
          width:"156px",
        }, {
          label: "左焊口",
          prop: "leftweld",
          width:"156px",
        }, {
          label: "右焊口",
          prop: "rightweld",
          width:"156px",
        }, {
          label: "物料类型",
          prop: "itemType",
          width:"156px",
          slot: "type_slot"
        },
      ],//表格头
      tableData: [],
      AreaList: [],
      Selectdata: [],
      dialogVisible: false,
      innerVisible: false,
      innerVisible1: false,
    }
  },
  methods: {

    select_click () {

    },
    jhydchange (row) {
      let Data = new Date().getDate()
      let Month = new Date().getMonth() + 1
      console.log(Month);
      let FullYear = new Date().getFullYear()
      if (row.jhyd == 1) {
        if (Month == 12) {
          FullYear = FullYear + 1
          Month = 1
        } else {
          Month = Month + 1
        }

      } else if (row.jhyd == 2) {
        if (Month == 12) {
          FullYear = FullYear + 1
          Month = 2
        } else if (Month == 11) {
          FullYear = FullYear + 1
          Month = 1
        } else {
          Month = Month + 2
        }
      }
      if (Month < 10) {
        Month = '0' + Month
      }
      if (Data < 10) {
        Data = '0' + Data
      }
      row.scrollplandatestr = FullYear + '-' + Month + '-' + Data
    },
    // 查询编号
    getNoOpt (val) {
      if (val=="") {
        return;
      }
      this.$post("api/dgmompt/dgmomgl/v1.0/wms/queryProductCatalog", { searchValue: val }, false).then((res) => {
        if (res.data.length>100) {
          this.noOpt = res.data.slice(0,100);
        }else{
          this.noOpt = res.data || [];
        }
      })
    },
    init (row) {
      this.formData.itemNo = row.mommrlcode;
      this.dialogVisible = true
      this.getmindata()
    },
    momareanamechange (row) {
      this.AreaList.map(item => {
        if (item.id == row.momareaid) {
          row.momareaname = item.momareaname
        }
      })

    },
    handleClose () {
      this.formInline = {},//搜索的内容
        this.dialogVisible = false


    },
    //加载数据
    async getmindata () {
      this.loading = true

      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/wms/queryAllStockItem', { ...this.formData })
      if (res.status == 200) {
        this.loading = false
        this.tableData = res.data
      } else {
        this.loading = false
        this.$message({
          message: res.info,
          type: 'warning'
        });
      }
      this.loading = false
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
    Analysis_click () {
      this.dialogVisible = false
      this.innerVisible = false
      this.innerVisible1 = false

    },
    //搜索
    search_click () {
      this.getmindata()
    },

  }

}
</script>
<style scoped>
#spmain {
  padding: 20px 30px 0px;


}

.maindatasty {
  background-color: #f7f7f7;
  padding: 7px;

  .bordermain {
    border-radius: 10px;
    min-height: 700px;
  }
}

.MainHeader {
  display: flex;
  justify-content: space-between
}
</style>