<template>
  <el-dialog  title="料单齐套详情" :visible.sync="dialogVisible" width="85%" :before-close="handleClose">
    <!-- 搜索条件 -->
    <div style="height: 500px;">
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
        momlength: '',
        itemNo: '',
      },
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
          prop: "momlength",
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

    init (row) {
      this.formData.itemNo = row.mommrlcode;
      this.formData.momlength = row.momlength;
      this.dialogVisible = true
      this.getmindata()
    },
    handleClose () {
      this.formInline = {},//搜索的内容
        this.dialogVisible = false


    },
    //加载数据
    async getmindata () {
      this.loading = true

      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/wms/queryAllStockItemByLength', { ...this.formData })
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