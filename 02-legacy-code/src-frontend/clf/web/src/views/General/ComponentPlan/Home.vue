<template>
  <div>
    <!-- 搜索栏-->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp" @submit.native.prevent>
          <div class="flex header_view">
            <div>
              工号：
              <el-input
                style="width: 140px"
                v-model="queryVo.momJobNumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="工号"
                size="mini"
              ></el-input>
            </div>
            <div>
              部件图号：
              <el-input
                style="width: 140px"
                v-model="queryVo.momPartsDrawingNumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="部件图号"
                size="mini"
              ></el-input>
            </div>
            <div>
              车间：
              <el-select
                style="width: 140px"
                v-model="queryVo.productionWorkshop"
                @change="loadData(1)"
                filterable
                clearable
                size="mini"
                placeholder="车间"
              >
                <el-option v-for="(item, index) in workshopList" :key="index" :label="item.momFactoryShortName" :value="item.id" ></el-option>
              </el-select>
            </div>
            <div>
              下发状态：
              <el-select
                style="width: 140px"
                v-model="queryVo.momOrderStatus"
                @change="loadData(1)"
                filterable
                clearable
                size="mini"
                placeholder="下发状态"
              >
                <el-option label="未下发" value="WXF"></el-option>
                <el-option label="生产订单下发" value="SCDDXF"></el-option>
                <el-option label="派工单下发" value="PGDXF"></el-option>
              </el-select>
            </div>
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center">
            <el-button size="small" @click="loadData(1)">筛选</el-button>
            <button
              class="btn btn-secondary btn-icon fx-c-c"
              title="重置"
              @click="resetForm"
            >
              <span class="icon iconfont">&#xe6b1;</span>
            </button>
          </div>
        </div>
      </div>
    </div>
    <!-- 主页表格 -->
    <div class="main-table">
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>部件计划</h4>
        </div>
        <div class="fx fx-group">
          <el-button
            size="small"
            :disabled="tableids.length != 1"
            @click="inspectclick(4)"
            >复制</el-button
          >
         <!-- <el-button
            size="small"
            :disabled="tableids.length == 0"
            @click="inspectclick(3)"
            >部件撤回</el-button
          > -->
            <el-button
            size="small"
            :disabled="tableids.length == 0"
            @click="inspectclick(1)"
            >更改车间</el-button
          >
          <el-button
            size="small"
            :disabled="tableids.length == 0"
            @click="inspectclick(2)"
            >部件下发</el-button
          >
        </div>
      </div>
      <!-- 表格主体-->
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :handleRow="true"
          :reserveselection="false"
          :Singlerow="true"
          isType="selection"
          :columns="columns"
          ref="multipleTable"
          :height="tableHeight"
          :table-data="tableData"
          @checkbox-change="handleRowClick"
          @handleRowClick="handleRowClick"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange"
        >
          <template slot="momOrderStatus" slot-scope="{ row }">
            <el-tag size="mini" v-if="row.momOrderStatus == 'WXF'" type="info" effect="dark"
              >未下发</el-tag
            >
            <el-tag size="mini" v-if="row.momOrderStatus == 'SCDDXF'" type="" effect="dark"
              >生产订单下发</el-tag
            >
            <el-tag size="mini"
              v-if="row.momOrderStatus == 'PGDXF'"
              type="success"
              effect="dark"
              >派工单下发</el-tag
            >
          </template>
          <template slot="momMaterial" slot-scope="{ row }">
            <el-tag size="mini" v-if="row.momMaterial == 'N'" type="info" effect="dark"
              >未齐套</el-tag
            >
            <el-tag size="mini" v-if="row.momMaterial == 'Y'" type="success" effect="dark"
              >已齐套</el-tag
            >
          </template>
          <template slot="orderStatusOs" slot-scope="{ row }">
            <span v-if="row.orderStatusOs == 0">生产中</span>
            <span v-if="row.orderStatusOs == 1">领料中</span>
            <span v-if="row.orderStatusOs == 2">待下达</span>
            <span v-if="row.orderStatusOs == 3">已下达</span>
            <span v-if="row.orderStatusOs == 4">待材料</span>
            <span v-if="row.orderStatusOs == 11 || row.orderStatusOs == null"
              >无</span
            >
          </template>
          <template slot="momFullset" slot-scope="{ row }">
            <el-tag size="mini" v-if="row.momFullset == 'N'" type="info" effect="dark"
              >未齐套</el-tag
            >
            <el-tag size="mini" v-if="row.momFullset == 'Y'" type="success" effect="dark"
              >已齐套</el-tag
            >
          </template>
          <template slot="momIsSuspend" slot-scope="{ row }">
            <el-tag size="mini" v-if="row.momIsSuspend == 'N'" type="info" effect="dark"
              >否</el-tag
            >
            <el-tag size="mini" v-if="row.momIsSuspend == 'Y'" type="success" effect="dark"
              >是</el-tag
            >
          </template>
        </VTable>
      </div>
    </div>
    <!--  -->
    <Edit ref="edit" @saveclick="loadData" />

  </div>
</template>
<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import Edit from "./Edit.vue";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
    name: "HomeView",
    components: { modals, VTable,Edit },
    data() {
        return {
            productionWorkshop:'',  //更换车间选择的值
            handleRowClickdata: {}, //主列表行点击数据
            // 组列表筛选条件
            queryVo: {
                momJobNumber: '', //工号
                momPartsDrawingNumber: '', //部件图号
                productionWorkshop: '',  //车间
                momOrderStatus:''
            },
            monthArr: [],   //获取今年的所有月份
            workshopList: [],  //车间下拉数据
            tableData: [], //主列表数据
            selectData: [], //主列表选中的数据
            columns: [
                {
                    label: "下发状态",
                    width: '110',
                    slot: "momOrderStatus",
                    align: "center",
                },
                {
                    label: "项目名称",
                    prop: "momProjectName",
                    width: '130',
                    align: "center",
                },
                {
                    label: "工号",
                    width: '110',
                    prop: "momJobNumber",
                    align: "center",
                },
                {
                    label: "部件图号",
                    width: '130',
                    prop: "momPartsDrawingNumber",
                    align: "center",
                },
                {
                    label: "部件名称",
                    width: '130',
                    prop: "momPartsDrawingName",
                    align: "center",
                },
                {
                    label: "重量KG",
                     width: '110',
                    prop: "momTotalWeight",
                    align: "center",
                },
                {
                    label: "成台日期",
                    width: '150',
                    prop: "momTowerDate",
                    align: "center",
                },
                {
                    label: "计划出产",
                    width: '110',
                    prop: "momProjectPlan",
                    align: "center",
                },
                {
                    label: "车间",
                     width: '110',
                    prop: "momFactoryShortName",
                    align: "center",
                },
                {
                    label: "资料齐套",
                     width: '110',
                    slot: "momMaterial",
                    align: "center",
                },
                {
                    label: "订单状态",
                     width: '110',
                    slot: "orderStatusOs",
                    align: "center",
                },
                {
                    label: "原料齐套",
                     width: '110',
                    slot: "momFullset",
                    align: "center",
                },
                     {
                    label: "是否暂缓",
                     width: '110',
                    slot: "momIsSuspend",
                    align: "center",
                },

                {
                    label: "当前版本",
                    width: '110',
                    prop: "upGradedLog",
                    align: "center",
                },
                {
                    label: "最新版本",
                    width: '110',
                    prop: "momby17",
                    align: "center",
                },
                {
                    label: "备注",
                    prop: "momby15",
                    width: '150',
                    align: "center",
                },
                {
                    label: "技术变更",
                    width: '150',
                    prop: "momby16",
                    align: "center",
                },

            ],
            tableHeight:'',
            tableids:[],
            loading: false,
            loading2: false,
            // 主列表分页参数
            isPagination: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 30, 50, 100, 150],
                total: 0,
            },
        };
    },
    computed: {},
    watch: {},
    mounted() {
      // 监听浏览器窗口变化，动态计算表格高度，
      window.onresize = () => {
        return (() => {
          this.tableHeight = window.innerHeight - 170+'px'
        })()
      }
    },
    created() {
        this.tableHeight = window.innerHeight - 170+'px'
        // this.get_month()  //获取当前年月
        this.get_workshop()
        this.loadData(); //获取主页面数据

    },
    methods: {
        
        // 获取所有月份  当前年 月
        get_month(e) {
            var dataArr = [];
            var data = new Date();
            // 获取当前的年
            let currentYear = data.getFullYear();
            // 获取当前的月份
            let currentMonth = data.getMonth() + 1;
            if (e == 1) {
                this.yuedudata.momyear = data.getTime()
                this.yuedudata.mommonth = currentMonth
            } else {
                this.queryVo.momyear = data.getTime()
                this.queryVo.mommonth = [currentMonth]
            }
            data.setMonth(data.getMonth() + 1, 1); //获取到当前月份,设置月份
            for (var i = 0; i < 12; i++) {
                data.setMonth(data.getMonth() - 1); //每次循环一次 月份值减1
                var m = data.getMonth() + 1;
                m = m;
                dataArr.push(m);
            }
            // 根据月份排序
            dataArr.sort((a, b) => {
                return a - b;
            });
            // 在月份后面拼接 月
            let monthArr = []
            dataArr.forEach(item => {
                monthArr.push({
                    id: item,
                    month: item + '月'
                })
            })
            this.monthArr = monthArr
        },
  
        // 获取车间数据
        get_workshop() {
            let datas = {
                datalist: [],
                IsUsePagination: false,
            };
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/gcjmsymgcglform_frm/extension/filter", this.$axiosdata(datas)).then((res) => {
                if (res.status == 200) {
                    this.workshopList = res.data.returnValue.result;
                } else {
                    this.workshopList = [];
                }
            });
        },
        // 部件派工单下发接口
        dispatchfun(ids,type){
             const loading = this.$loading({
                lock: true,
                text: "派工单下发中...",
                spinner: "el-icon-loading",
            });
            this.$http.put("/api/dgmompt/dgmomgl/v1.0/dgmomglclfbjpgdxf_frm/service/dispatchfun", {ids:ids.join(',')}).then((res) => {
                 loading.close();
                if (res.status == 200) {
                    this.$message({ type: 'success', message:'派工单下发成功！' });
                    if(type==1){
                       this.$refs.multipleTable.$refs.multipleTable.clearSelection()
                      setTimeout(() => {
                          this.loadData()
                      }, 300);
                    }
                   
                }
            });
        },
        // 滚动计划的部件下发接口 PUT api/dgmompt/dgmomgl/v1.0/dgmomglclfbjpgdxf_frm/service/dispatchfun
        // {"ids":"231e6b95-255b-4d96-9a49-5a5440cde4eb,4a30aee6-f5f6-46c1-9942-165925267210","requestInfo":{"dataChange":[],"variableChange":null}}
        // 执行下发接口
        Executedistribution(ids1,ids2){
             const loading = this.$loading({
                lock: true,
                text: "部件下发中...",
                spinner: "el-icon-loading",
            });
            if(ids1.length>0){
                this.$http.put("/api/dgmompt/dgmomgl/v1.0/dgmomglclfscgl_frm/service/xiafa", {id:ids1.join(',')}).then((res) => {
                 loading.close();
                  let idsarr = []
                    if (res.status == 200) {
                      // 下发成功部件图号:[60S223MX];  下发失败部件图号[23MX];  
                      let returnValue=res.data.returnValue.split(';')
                      if(returnValue.length>0){
                         let title = returnValue[0];
                          // 步骤1：正则精准匹配 [] 内的所有成功图号（兼容单/多个图号）
                          const successReg = /下发成功部件图号:\[(.*?)\]/;
                          const successMatch = title.match(successReg);
                          // 步骤2：拆分多图号，形成精确的成功图号数组（去空格，避免格式问题）
                          const successPartNumbers = [];
                          if (successMatch && successMatch[1]) {
                            // 核心：用逗号拆分 + 遍历去空格（处理图号前后可能的空格，如 "60S223MX,  60S123MX"）
                            successMatch[1].split(',').forEach(num => {
                              const trimNum = num.trim();
                              if (trimNum) { // 过滤空字符串（避免拆分后出现空值）
                                successPartNumbers.push(trimNum);
                              }
                            });
                          }
                          // 步骤3：遍历tableids，精准匹配（数组includes是完整匹配，无.substring误判）
                          this.tableids.forEach(item => {
                            // 仅当状态为WXF，且图号在精确成功数组中时，才push id
                            if (item.momOrderStatus === 'WXF' && successPartNumbers.includes(item.momPartsDrawingNumber)) {
                              idsarr.push(item.id);
                            }
                          });
                      }
                      if(idsarr.length>0){
                        this.dispatchfun(idsarr,1)
                      }
                    }
                });
            }
            if(ids2.length>0){
                this.dispatchfun(ids2,ids1.length==0?1:0)
            }

        },
        // 主列表操作 1更改车间  2部件下发 3部件撤回 4复制
        inspectclick(e) {
            if(e==1){
             for (let index = 0; index < this.tableids.length; index++) {
                    let item = this.tableids[index];
                    if(item.momOrderStatus!='WXF'){
                        this.$message({ type: 'error', message:'只有未下发的数据才可以更改车间！' });return
                    }
                }
                this.$refs.edit.init(this.tableids)
            }else if(e==2){
                let ids1=[] //执行原来的下发接口
                let ids2=[] //执行滚动计划的下发接口
                for (let index = 0; index < this.tableids.length; index++) {
                    let item = this.tableids[index];
                    if(item.momOrderStatus=='PGDXF'){
                        this.$message({ type: 'error', message:'选中的数据中包含了派工单已下发的数据，请重新选择！' });return
                    }
                    if(item.momOrderStatus=='WXF'){
                        ids1.push(item.id)
                    }
                    if(item.momOrderStatus=='SCDDXF'){
                        ids2.push(item.id)
                    }
                }
                this.$confirm('确定要下发吗?', '温馨提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                    this.Executedistribution(ids1,ids2)
                }).catch(() => { });
            }else if(e==3){
              let ids=this.tableids.map(item=>item.id)
               this.$confirm('确定要撤回吗?', '温馨提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                   const loading = this.$loading({
                      lock: true,
                      text: "部件撤回中...",
                      spinner: "el-icon-loading",
                  });
                  let datas={"id":ids.join(','),"requestInfo":{"dataChange":[],"variableChange":null}}
                    this.$http.put("/api/dgmompt/dgmomgl/v1.0/dgmomglclfscgl_frm/service/revocation", datas).then((res) => {
                      loading.close();
                    if (res.status !=500 ) {
                      this.$message({
                          message: '部件撤回成功！',
                          type: 'success'
                      });
                      setTimeout(() => {
                        this.loadData(1);
                      }, 300);
                    }
                });
                }).catch(() => { });
            }else{
              let datas={...this.tableids[0]}
                  if(!datas.momPartsDrawingNumber){
                    this.$message({
                          message: '部件图号为空，不能复制！',
                          type: 'error'
                      });
                  }
                  if (datas.momPartsDrawingNumber.includes('B')) {
                    this.$message({
                      message: '这条数据已经是复制出来的，不允许再次复制！',
                      type: 'error'
                    });
                    return;
                  }
                  // datas.momOrderStatus='1'
                  datas.momPartsDrawingNumber=datas.momPartsDrawingNumber.split('M')[0]+'BMX'
              this.$confirm('确定要复制吗?', '温馨提示', {
                    confirmButtonText: '确定',
                    cancelButtonText: '取消',
                    type: 'warning'
                }).then(() => {
                  const loading = this.$loading({
                      lock: true,
                      text: "复制中...",
                      spinner: "el-icon-loading",
                  });
                    this.$http.post("/api/dgmompt/dgmomgl/v1.0/outSourcing/os/addPartsOrder", datas).then((res) => {
                      loading.close();
                    if (res.status !=500 ) {
                      this.$message({
                          message: '复制成功！',
                          type: 'success'
                      });
                      setTimeout(() => {
                        this.loadData();
                      }, 300);
                    }
                });
                }).catch(() => { });
              
            }
        },

        // 获取主列表数据方法
        loadData(e) {
            this.handleRowClickdata = {}; //清空行点击事件的数据
            if (e == 1) { this.isPagination.pageNumber = 1 }
            this.queryVo = util.funtrim(this.queryVo);
            let datas = {
                datalist: [],
                IsUsePagination: true,
                pageNumber: this.isPagination.pageNumber,
                pageSize: this.isPagination.pageSize,
                SortConditions: [
                    //       {
                    //     "sortField": "momJobNumber",
                    //     "sortType": "Asc"
                    // }
                ]
            };
            Object.entries(this.queryVo).forEach(([key, value]) => {
              if (value) {
                datas.datalist.push({
                  name: key,
                  value: value,
                  Compare: ['momJobNumber', 'momPartsDrawingNumber'].includes(key) ? 6 : 0
                })
              }
            })
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomglclfscgl_frm/extension/filter", this.$axiosdata(datas)).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if (res.status == 200) {
                    if (res.data.returnValue.result) {
                        res.data.returnValue.result.forEach(item => {
                            this.workshopList.forEach(items => {
                                if (item.momWorkshopld == items.id) {
                                    item.momFactoryShortName = items.momFactoryShortName
                                }
                            })
                        })
                    }
                    this.tableData = res.data.returnValue.result;
                    this.isPagination.total = res.data.returnValue.pagination.totalCount;
                } else {
                    this.tableData = [];
                    this.isPagination.total = 0
                }
            });
        },
        // 主列表行点击事件
        handleRowClick(row) {
            this.handleRowClickdata = row;
            if (!row.isChecked) {
                this.tableData.map((item) => {
                    if (item.id != row.id) {
                        this.$set(item, "isChecked", false);
                    } else {
                        this.$set(item, "isChecked", true);
                    }
                });
            }
        },
        // 重置主列表筛选条件
        resetForm() {
            this.queryVo=util.resetForm(this.queryVo)
            this.declarantTime = []
            this.loadData(1);
        },
        //主列表 一页显示条数
        handlePageSize(e) {
            this.isPagination.pageSize = e;
            this.loadData(1);
        },
        // 主列表 页码
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.loadData();
        },
        // 主列表获取选中的ids
        handleSelectionChange(e) {
            this.tableids=e
        },


    },
};
</script>
<style scoped>
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 15px;
}

.el-table-filter__list-item.is-active {
  background-color: var(--color);
  color: #fff;
}

.el-table th.el-table__cell > .cell.highlight {
  color: var(--color);
}

.el-table-filter__checkbox-group label.el-checkbox {
  text-align: center !important;
}

.header_view {
  flex-wrap: wrap;
  margin: auto;
  padding-bottom: 0;
}

.header_view > div {
  margin-right: 15px;
  margin-bottom: 10px;
}

.el-table--mini {
  font-size: 13px;
}

.el-table__empty-text {
  line-height: 200px;
}
</style>
