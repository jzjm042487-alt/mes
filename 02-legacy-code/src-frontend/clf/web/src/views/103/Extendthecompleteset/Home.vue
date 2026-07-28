<template>
    <div class="home fx-col" style="height: 100vh;" v-loading="loading" element-loading-text="加载中...">
        <div id="page-main" class="main-table fx-fill" style="padding-bottom: 30px;">
            <!-- 表头功能栏 -->
            <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
                <div class="fx" style="align-items: baseline;">
                    <span class="f-title-icon f-text-orna-manage">
                        <i class="f-icon f-icon-page-title-administer"></i>
                    </span>
                    <h4>接长齐套查询</h4>
                    <div style="padding-left: 30px;">
                      <span style="color: red;">*</span>工号：
                        <el-select style="width: 150px" clearable  filterable  remote reserve-keyword :remote-method="remoteMethod1" :loading="loading1" v-model="search.momJobNumber"
                            @change="momJobNumber_changhe" size="mini" placeholder="工号">
                            <el-option v-for="item in momJobNumberList" :key="item.momJobNumber" :label="item.momJobNumber"
                                :value="item.momJobNumber">
                            </el-option>
                        </el-select>
                    </div>
                    <div style="padding-left: 30px;">
                        <span style="color: red;">*</span>部件图号：
                        <el-select style="width: 150px"  filterable remote reserve-keyword :remote-method="remoteMethod2" :loading="loading1" v-model="search.momPartsDrawingNumber"
                            @change="get_LoadData(1)" size="mini" placeholder="部件图号">
                            <el-option v-for="item in momPartsDrawingNumberList" :key="item.momPartsDrawingNumber" :label="item.momPartsDrawingNumber"
                                :value="item.momPartsDrawingNumber">
                            </el-option>
                        </el-select>
                    </div>
                    <el-button style="margin-left: 20px;" size="small" @click="get_LoadData(1)">查询</el-button>
                </div>
                <div class="fx fx-group">

                </div>
            </div>
            <!-- 表格主体 @filter-change="filterChange" @row-click="handleRowClick"  @selection-change="(e) => handleSelectionChange(e)"-->
            <div class="table-body fx-fill">
                <el-table :data="tableData" :span-method="combinedSpanMethod" :cell-style="cellStyle"  :header-cell-style="tableHeaderColor"
                    :border="true" :height="tableHeight" ref="multipleTable">
                    <!-- <el-table-column align="center" type="selection" width="45"></el-table-column> -->
                  <el-table-column align="center" label="序号" width="50">
                    <template slot-scope="scope">
                        {{ getGroupIndex(scope.$index) }}
                    </template>
                    </el-table-column>
                    <el-table-column align="center" label="工号" prop="momJobNumber" resizable></el-table-column>
                    <el-table-column align="center" label="部件图号" prop="momPartsDrawingNumber"
                        resizable></el-table-column>
                    <el-table-column align="center" label="零件图号" prop="momComponentDrawingNo"
                        resizable></el-table-column>
                    <el-table-column align="center" label="长度" prop="momBlankingLength" resizable></el-table-column>
                    <el-table-column align="center" label="计划数" prop="momRootNumber" resizable></el-table-column>
                    <el-table-column align="center" label="已下发数" prop="momMachineWeldingOutput"
                        resizable></el-table-column>
                    <el-table-column align="center" label="接长形式" prop="momExtensionForm" resizable></el-table-column>
                    <el-table-column align="center" label="接长管段" prop="pipeSection" resizable></el-table-column>
                    <el-table-column align="center" label="材质" prop="momMaterial" resizable></el-table-column>
                    <el-table-column align="center" label="规格" prop="momSpecification" resizable></el-table-column>
                    <el-table-column align="center" label="需求数" prop="momQty" resizable></el-table-column>
                    <el-table-column align="center" label="库存数" prop="momInventoryQty" resizable></el-table-column>
                    <el-table-column align="center" label="可焊接数" prop="momWeldingQty" resizable></el-table-column>
                </el-table>
                <!-- 分页 v-if="isPagination&&tableData.length>0"-->
                <div v-if="tableData.length > 0"
                    style="margin:auto;display: flex;align-items: center;justify-content: flex-end;margin-top: 20px;margin-right: 30px;">
                    <el-pagination background style="text-align: right; padding: 6px 0;right: 20px;"
                        @size-change="(e) => handlePageSize(e)" @current-change="(e) => handlePageNumber(e)"
                        :small="true" :current-page="isPagination.pageNumber" :page-sizes="isPagination.pageSizeOptions"
                        :page-size="isPagination.pageSize" layout="total, sizes, prev, pager, next"
                        :total="isPagination.total" />
                </div>
            </div>
        </div>

    </div>
</template>

<script>
import util from '@/utils/utils.js'
export default {
    name: 'HomeView',
    components: {
    },
    data() {
        return {
            // 主列表分页参数
            isPagination: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 30, 50, 100],
                total: 0,
            },
            // 筛选条件
            search: {
                momJobNumber: '',
                momPartsDrawingNumber: '',
            },
            loading1: false,
            tableHeight:'',
            loading: false,
            tableData: [],  //列表数据
            momJobNumberList: [],  //工号下拉数据
            momPartsDrawingNumberList:[],  //部件图号下拉数据
            pos:'',
            spanArr: [],//用于存放每一行记录的合并数

        }
    },
    computed: {

    },
    mounted() { 
         // 监听浏览器窗口变化，动态计算表格高度，
        window.onresize = () => {
        return (() => {
            this.tableHeight = window.innerHeight - 120 + "px";
        })();
        };
    },
    created() {
         this.tableHeight = window.innerHeight - 120 + "px";
        this.get_momJobNumber('',0,'')  //查询工号下拉数据 
      
    },

    methods: {
        customIndex(index) {
            // index 是从0开始的行索引，+1就是1、2、3...
            return index + 1
        },
        // 部件图号远程搜索
        remoteMethod2(e) {
            if (e) {
                this.get_momJobNumber(this.search.momJobNumber,1,e)
            } 
        },
        // 工号远程搜索
        remoteMethod1(e) {
            if (e) {
                this.get_momJobNumber(e,0,'') 
            } 
        },
     
        // 工号选择的事件
        momJobNumber_changhe(e){
           this.momPartsDrawingNumberList=[]
           this.search.momPartsDrawingNumber=''
           if(e){
            this.get_momJobNumber(this.search.momJobNumber,1,'')
           }else{
            this.tableData=[]
           }
        
        },
        // 校验数据列表变色
        cellStyle({ row, column, rowIndex, columnIndex }) {
            if (row.momWeldingQty > 0) {
                return 'background-color:#42b983;color:white;padding:4px 0'
            }else{
                 return 'padding:4px 0'
            }
        },
         getGroupIndex(rowIndex) {
            let groupNum = 0;
            // 遍历到当前行之前，统计所有“合并起点”的数量
            for (let i = 0; i <= rowIndex; i++) {
            if (this.spanArr[i] > 0) {
                groupNum++;
            }
            }
            return groupNum;
        },
        // 合并行方法
       combinedSpanMethod({ row, column, rowIndex, columnIndex }) {
            if ([0, 1, 2, 3, 4, 5, 6, 7, 13].includes(columnIndex)) {
            const _row = this.spanArr[rowIndex];
            const _col = _row > 0 ? 1 : 0;
            return {
                rowspan: _row,
                colspan: _col
            };
            }
        },


        handlePageNumber(e) {
            this.isPagination.pageNumber=e
            this.get_LoadData()
        },
        handlePageSize(e) {
            this.isPagination.pageNumber=1
            this.isPagination.pageSize=e
            this.get_LoadData()
        },
        // 表头样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }else{
               
            }
        },
         // 查询工号数据
         get_momJobNumber(e,type,momPartsDrawingNumber) {
            this.loading1=true
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/getProductionOrderData",{
                momJobNumber:e,
                status:type,
                momPartsDrawingNumber:momPartsDrawingNumber,
                currentPage:1,
                pageSize:50
            }).then((res) => {
              this.loading1=false
              if(res.status==200){
                if(res.data.status==200){
                     if(res.data.data&&res.data.data.length>0){
                        res.data.data.sort((a,b)=>{
                            return a.momJobNumber-b.momJobNumber
                        })
                    }
                    if(type==0){
                        this.momJobNumberList=res.data.data
                    }else{
                        this.momPartsDrawingNumberList=res.data.data
                    }
                }else{
                       if(type==0){
                            this.momJobNumberList=[]
                        }else{
                            this.momPartsDrawingNumberList=[]
                        }
                    this.$message({ type: "error", message: res.data.info||'查询失败！'+res.data.status,});
                }
               
               
              }
            });
        },
        //  查询接长形式 
        getExtensionType(){
            let arrList=[]
            this.tableData.forEach(item=>{
                arrList.push({
                    id:item.pid
                })
            })
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/getExtensionType",{
                extensionForms:arrList
            }).then((res) => {
              this.loading1=false
              if(res.status==200){
                if(res.data.status==200){
                  if(res.data.data.extensionForms&&res.data.data.extensionForms.length>0){
                    for (let index = 0; index < res.data.data.extensionForms.length; index++) {
                        for (let index1 = 0; index1 < this.tableData.length; index1++) {
                            if(index==index1){
                                this.tableData[index1].momExtensionForm=res.data.data.extensionForms[index].form;
                            }
                        }
                    }
                  }
                }else{
                    this.$message({ type: "error", message: res.data.info||'接长形式查询失败！'+res.data.status,});
                }
              }
            });
        },
        // 获取列表数据
        get_LoadData(e) {
            if(!this.search.momJobNumber){
                this.$message({ type: "error", message: '请选择工号',});return
            }
            if(!this.search.momPartsDrawingNumber){
                this.$message({ type: "error", message: '请选择部件图号',});return
            }
            this.search = util.funtrim(this.search);
            if (e == 1) { this.isPagination.pageNumber = 1 }
            this.tableData=[]
            this.spanArr=[]
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/kitting",{
                momJobNumber:this.search.momJobNumber,
                momPartsDrawingNumber:this.search.momPartsDrawingNumber,
                currentPage:this.isPagination.pageNumber,
                pageSize:this.isPagination.pageSize
            }).then((res) => {
                this.$nextTick(() => { loadingInstance.close(); });
                if(res.status==200){
                    if(res.data.status==200){
                        res.data.data.sort((a,b)=>{
                            return a.momBlankingLength-b.momBlankingLength
                        })
                        this.isPagination.total=res.data.total
                        this.tableData=res.data.data
                          //    判断pid是否相同
                        for (var i = 0; i < this.tableData.length; i++) {
                            if (i === 0) {
                                this.spanArr.push(1);
                                this.pos = 0;
                            } else {
                                if (this.tableData[i].pid === this.tableData[i - 1].pid) {
                                    this.spanArr[this.pos] += 1;
                                    this.spanArr.push(0);
                                } else {
                                    this.spanArr.push(1);
                                    this.pos = i;
                                }
                            }
                        }
                        this.$nextTick(()=>{
                            this.$refs.multipleTable.doLayout()
                        })
                        this.getExtensionType()
                    }else{
                        this.$message({ type: "error", message: res.data.info||'查询失败！'+res.data.status,});
                        this.isPagination.total=0
                        this.tableData=[]
                    }
                }
            });
        },

    }
}
</script>
<style scoped>
.el-table-filter__list-item.is-active {
    background-color: var(--color);
    color: #fff;
}

.el-table th.el-table__cell>.cell.highlight {
    color: var(--color);
}

.el-table-filter__checkbox-group label.el-checkbox {
    text-align: center !important;
}

.header_view {
    align-items: center;
    margin: auto;
    padding-bottom: 20px;
}

.header_view>div {
    margin-right: 50px;
}
.bujian_header>div>span:nth-child(1) {
    font-weight: 500;
    font-size: 16px;
}

.bujian_header>div {
    max-width: 46%;
    padding-right: 20px;
}

.bujian_header {
    padding: 15px 0;
    border-bottom: 1px solid #cfcdcd;
    border-top: 1px solid #cfcdcd;
    width: 100%;
    display: flex;
    justify-content: flex-start;
    margin-bottom: 15px;
}

.el-table--mini {
    font-size: 13px;
}

.el-table__empty-text {
    line-height: 200px;
}

</style>