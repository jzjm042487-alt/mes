<template>
  <el-dialog  title="料单齐套信息" :visible.sync="dialogVisible" width="92%" :before-close="handleClose"
   top="3vh">
   <div style="height: 550px;"  v-loading="loading">
      <div class="fx-e-c" style="padding: 0 20px 10px 0;">
        <button class="btn  bgcolor" v-preventReClick @click="getExcel">导出</button>
      </div>
      <VTable :height="'520px'" :isBorder="true" isType="radio"   :columns="columns"
        :table-data="tableData" :row-class-name="rowClass" >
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
import {initExcel} from "@/utils/excel";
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
          label: "排料记录主表ID",
          prop: "mompljlbid",
          align: "center",
          // width: 'auto',
          minWidth:"200px"
        },
        {
          label: "物料编码",
          prop: "mommrlcode",
          align: "center",
          width: '150px'
        },
        {
          label: "材质",
          prop: "mommrlraw",
          align: "center",
          width: '156px'
        },
        {
          label: "规格",
          prop: "mommrlspec",
          align: "center",
          width: '156px'
        },
        {
          label: "长度",
          prop: "momlength",
          align: "center",
          width: '100px',
        },
        {
          label: "数量",
          prop: "momrootnumber",
          align: "center",
          width: '156px'
        }, {
          label: "库存数量",
          prop: "quantity",
          align: "center",
          width: '156px'
        }, {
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
      Selectdata: [],
      SelectGetdata: {},
      dialogVisible: false,
      innerVisible: false,
      innerVisible1: false,
      EXCEL:initExcel(),
      EXCEL_CLO:{},
    }
  },
  created () {
    this.columns.map((item,index,arr)=>{
      if(index === arr.length-1){return};
      this.EXCEL_CLO[item.label] = item.prop;
    })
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
    init (id) {
      this.dialogVisible = true
      this.loadData(id)
    },
    handleClose () {
      this.dialogVisible = false;
      this.tableData = [];
    },
    //加载数据
    async loadData (id) {
      this.loading = true

      let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/wms/queryMaterialListSet', { "partplanid": id })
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
      this.loading = false
    },
    //改变页码
    handlePageNumber (e) {
      this.isPagination.pageNumber = e;
      this.loadData()
    },
    // 一页显示条数
    handlePageSize (e) {
      this.isPagination.pageSize = e;
      this.loadData()
    },
    rowClass(row){
      if (row.isComplete=='0') {
        return 'bg-red';
      }
    },
    Analysis_click () {
      this.dialogVisible = false
      this.innerVisible = false
      this.innerVisible1 = false

    },
    //搜索
    search_click () {
      this.loadData()
    },
    close_click () {
      console.log('2112');
      this.handleClose()
      this.$emit('search_click')
    },
    // 导出
    getExcel(){
      const data = this.tableData.map((item,index,arr)=>{
        let obj={};
        for (const key in this.EXCEL_CLO) {
          obj[key]=item[this.EXCEL_CLO[key]];
        }
        return obj;
      })
      this.EXCEL.exportExcel({excelArr:data,excelName:"料单齐套信息"});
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