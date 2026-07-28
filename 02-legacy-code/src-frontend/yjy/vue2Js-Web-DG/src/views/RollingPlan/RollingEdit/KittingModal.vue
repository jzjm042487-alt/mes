<template>
  <el-dialog  title="原材料齐套信息" :visible.sync="dialogVisible" width="92%" :before-close="handleClose">
    <!-- 搜索条件 -->
    <div style="height: 500px;">
      <VTable :height="'480px'" :isBorder="true" isType="selection" :loading="loading" :columns="columns"
        :table-data="tableData" @selection-change="handleSelectionChange" >
        <template slot="Complete_slot" slot-scope="{row}">
          <el-tag type="info" v-if="row.isComplete == 0">未齐套</el-tag>
          <el-tag type="primary" v-else-if="row.isComplete == 1">已齐套</el-tag>
        </template>
        <template slot="act_slot" slot-scope="{row}">
          <el-button class="btn" @click="ClickDetaile(row)" type="primary">查看详情</el-button>
        </template>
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
          label: "材料名称",
          prop: "mommrlname",
          align: "center",
          width: '150px'
        },
        {
          label: "物料标志编码",
          prop: "mommrlcode",
          align: "center",
          width: '150px'
        },
        {
          label: "材料牌号",
          prop: "mommrlraw",
          align: "center",
          width: '156px'
        },
        {
          label: "材料规格",
          prop: "mommrlspec",
          align: "center",
          width: '156px'
        },
        {
          label: "单位",
          prop: "dw",
          align: "center",
          width: '100px',
        },
        {
          label: "消耗定额",
          prop: "quota",
          align: "center",
          width: '156px'
        }, {
          label: "WMS库存",
          prop: "stockLength",
          align: "center",
          width: '156px'
        }, {
          label: "是否齐套",
          prop: "isComplete",
          align: "center",
          slot: "Complete_slot"
        },{
          label: "操作",
          width:"145px",
          prop: "-",
          align: "center",
          fixed:"right",
          slot:"act_slot"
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
    // 查询二级库存
    ClickDetaile(row){
      this.$emit("ShowDetaile",row);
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

      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/wms/queryRawMaterialSet', { "partplanid": id })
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
    Analysis_click () {
      this.dialogVisible = false
      this.innerVisible = false
      this.innerVisible1 = false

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