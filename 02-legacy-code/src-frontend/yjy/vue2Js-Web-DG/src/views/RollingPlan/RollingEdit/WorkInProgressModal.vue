<template>
  <el-dialog  title="在制品信息" :visible.sync="dialogVisible" width="85%" :before-close="handleClose">
    <!-- 搜索条件 -->
    <div style="height: 500px;">
      <VTable :height="'480px'" :isBorder="true" isType="selection" :loading="loading" :columns="columns"
        :table-data="tableData" @selection-change="handleSelectionChange" >
      </VTable>


    </div>
    <span slot="footer" class="dialog-footer">
      <!-- <el-button class="btn  bgcolor" @click="select_click">确认</el-button> -->
      <el-button class="btn" @click="handleClose">取 消</el-button>
    </span>
    <TonnageView ref="TonnageView" @close_click="close_click" :SelectGetdata="SelectGetdata"></TonnageView>
  </el-dialog>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import TonnageView from './TonnageView.vue'
export default {
  components: {
    VTable,
    TonnageView,
  },
  data () {
    return {
      //查询条件
      loading: false,//表格加载
      columns: [
        {
          label: "材质",
          prop: "material",
          align: "center",
          width: '150px'
        },
        {
          label: "规格",
          prop: "specification",
          align: "center",
          width: '150px'
        },
        {
          label: "长度",
          prop: "lengthnum",
          align: "center",
          width: '156px'
        },
        {
          label: "左内镗",
          prop: "leftinsideboring",
          align: "center",
          width: '156px'
        },
        {
          label: "右内镗",
          prop: "rightlnsideboring",
          align: "center",
          width: '156px'
        }, {
          label: "左磨光",
          prop: "leftpolish",
          align: "center",
          width: '156px'
        }, {
          label: "右磨光",
          prop: "rightpolish",
          align: "center",
          width: '156px'
        }, {
          label: "左倒角",
          prop: "leftchamfer",
          align: "center",
          width: '156px'
        }, {
          label: "右倒角",
          prop: "rightchamfer",
          align: "center",
          width: '156px'
        }, {
          label: " 需求数量",
          prop: "qty",
          align: "center",
          width: '150px',
        }, {
          label: "库存数量",
          prop: "stockQuantity",
          align: "center",
          width: '156px'
        }
      ],//表格头
      tableData: [],
      isPagination: {//分页
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      AreaList: [],
      Selectdata: [],
      SelectGetdata: {},
      dialogVisible: false,
      innerVisible: false,
      innerVisible1: false,
    }
  },
  created () {
    //加载数据项目建模
    // this.getmindata()

  },
  methods: {

    select_click () {
      let flag = this.Selectdata.length == 0 ? '未选择数据' : ''

      this.Selectdata.map(item => {
        if (!item.jhyd) {
          flag = '计划月度'
        }
        if (!item.scrollplandatestr) {
          flag = '滚动计划未填'
        }
        if (!item.momareaid) {
          flag = '区域未选择'
        }

      })
      if (flag) {
        return this.$message({
          message: flag,
          type: 'warning'
        });
      }
      this.$refs.TonnageView.init(this.Selectdata)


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
    init (id) {
      this.dialogVisible = true
      this.getmindata(id)
    },
    momareanamechange (row) {
      this.AreaList.map(item => {
        if (item.id == row.momareaid) {
          row.momareaname = item.momareaname
        }
      })

    },
    handleClose () {
      this.dialogVisible = false;
      this.tableData = [];


    },
    //加载数据
    async getmindata (id) {
      this.loading = true

      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/wms/queryProcessedSet', { "partplanid": id })
      if (res.status == 200) {
        this.loading = false
        this.tableData = res.data
        this.isPagination.total = res.count
      } else {
        this.loading = false
        this.$message({
          message: res.info,
          type: 'warning'
        });
      }
      this.AreaList = res.data
      this.loading = false
    },
    // 获取选中的ids
    handleSelectionChange (e) {
      this.Selectdata = e
    },
    Analysis_click () {
      this.dialogVisible = false
      this.innerVisible = false
      this.innerVisible1 = false

    },
    //改变页码
    handlePageNumber (e) {
      this.isPagination.pageNumber = e;
      this.getmindata()
    },
    // 一页显示条数
    handlePageSize (e) {
      console.log("一页显示条数", e);
      this.isPagination.pageSize = e;
      this.getmindata()
    },
    //搜索
    search_click () {
      this.getmindata()
    },
    close_click () {
      console.log('2112');
      this.handleClose()
      this.$emit('search_click')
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