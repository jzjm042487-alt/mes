<template>
  <div>
    <!-- 搜索栏-->
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" @submit.native.prevent label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              工号：
              <el-input
                style="width: 140px"
                v-model="queryVo.momjobnumber"
                clearable
                @keyup.enter.native="getPartOrderDate()"
                placeholder="工号"
                size="mini"
              ></el-input>
            </div>
           
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center">
            <el-button size="small" @click="getPartOrderDate()">筛选</el-button>
             <el-button size="small" :disabled="tableData.length==0" @click="release_change">发布</el-button>
            
          </div>
        </div>
      </div>
    </div>
    <!-- 主页表格 -->
    <div class="main-table">
      <div class="fx">
        <!-- 左侧树形 default-expand-all自动展开-->
        <div style="width: 17%; border-right: 1px solid #999">
          <el-tree
            :style="{ height: tableHeight, overflow: 'auto' }"
            :data="treedata"
            ref="tree"
            highlight-current
            node-key="id"
            check-strictly
            :expand-on-click-node="false"
            :render-after-expand="false"
            :props="defaultProps"
            :default-expanded-keys="topLevelNodes"
            @node-click="handleNodeClick"
             @node-expand="handleNodeExpand"
             @node-collapse="handleNodeCollapse"
          ></el-tree>
        </div>
        <!-- 右侧列表 -->
        <div style="width: 82%" class="table-body fx-fill">
          <el-table
            :data="tableData"
            :header-cell-style="tableHeaderColor"
            ref="multipleTable"
            :cell-style="getCellStyle"
            :height="tableHeight"
            :span-method="combinedSpanMethod"
            border
          >
            <!-- fixed="left"  -->
            <!-- <el-table-column width="45" align="center" type="selection" /> -->
            <el-table-column
              align="center"
              type="index"
              label="序号"
              width="50"
            >
            </el-table-column>
            <el-table-column
              align="center"
               width="120"
              prop="momJobNumber"
              label="工号"
            >
            </el-table-column>
            <el-table-column
              align="center"
              prop="momPartDrawingNo"
              width="120"
              label="部件图号"
            >
            </el-table-column>
            <el-table-column
              align="center"
               width="120"
              prop="componentDrawingNumber"
              label="零件图号"
            >
            </el-table-column>
            <el-table-column
              align="center"
              width="120"
              prop="momProjectPlan"
              label="项目计划"
            >
            </el-table-column>
            <el-table-column
              align="center"
              width="120"
              prop="momSerialNumber"
              label="大工序序号"
            >
            </el-table-column>
            <el-table-column
              align="center"
              width="170" show-overflow-tooltip
              prop="momProcessName"
              label="大工序名称"
            >
            </el-table-column>
            <el-table-column
              align="center"
              width="120"
              prop="momProductionTime"
              label="理论生产周期"
            >
            </el-table-column>
            <el-table-column
              align="center"
              width="120"
              prop="practicalProductionTime"
              label="实际生产周期"
            >
            </el-table-column>
            <el-table-column
              align="center"
              width="120"
              prop="planBeginDate"
              label="理论开始时间"
            >
          
            </el-table-column>
            <el-table-column
              align="center"
              width="120"
              label="理论结束时间"
              prop="planEndDate"
            >
            </el-table-column>
            <el-table-column
              align="center"
              width="120"
              prop="practicalBeginDateStr"
              label="实际开始时间"
            >
           
            </el-table-column>
            <el-table-column
              align="center"
              width="120"
              prop="practicalEndDateStr"
              label="实际结束时间"
            >
            </el-table-column>
            <el-table-column
              align="center"
              width="150"
              prop="momKittingReminder"
              label="物料齐套提醒"
            >
             <template slot-scope="{row}">
                 <el-input
                  style="width: 97%" aria-placeholder="请输入"
                  maxlength="2"
                  v-model.number="row.momKittingReminder"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              prop="action"
              fixed="right"
              width="120"
              label="操作"
            >
              <template slot-scope="scope">
                <el-button
                  type="danger"
                  size="mini"
                  :disabled="scope.row.Addnews == 1"
                  @click="item_change(scope.row)"
                  >齐套查看</el-button
                >
              </template>
            </el-table-column>
          </el-table>
        </div>
      </div>
    </div>
    <!-- 齐套查看 -->
    <el-dialog
      title="齐套查看"
      top="4vh"
      center
      :visible.sync="Completesetview"
      width="60%"
      :close-on-click-modal="false"
      :show-close="true"
    >
      <el-table
        :data="kitcompletenessList"
        :header-cell-style="tableHeaderColor"
        height="70vh"
        border
      >
        <el-table-column align="center" type="index" label="序号" width="50">
        </el-table-column>
        <el-table-column
          align="center"
          width="100"
          prop="jobnumber"
          label="零件类型"
        >
        </el-table-column>
        <el-table-column
          align="center"
          prop="partsdrawingnumber"
          label="所需数量"
        >
        </el-table-column>
        <el-table-column
          align="center"
          prop="partsdrawingnumber"
          label="库存数量"
        >
        </el-table-column>
        <el-table-column
          align="center"
          prop="partsdrawingnumber"
          label="齐套状态"
        >
        </el-table-column>
      </el-table>
      <div
        class="flex"
        style="align-items: center; justify-content: center; padding-top: 20px"
      >
        <el-button size="small" @click="Completesetview = false">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>
<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "HomeView",
  components: {
    modals,
    VTable,
  },
  data() {
    return {
      Completesetview: false, //齐套查看弹窗
      kitcompletenessList: [], //齐套查看列表
      topLevelNodes: [],
      leftdata: "",
      defaultProps: {
        children: "children",
        label: "label",
      },
      tableHeight: "",
      treedata: [],
      handleRowClickdata: {}, //主列表行点击数据
      DispatchworkList: [],
      // 主列表筛选条件
      queryVo: {
        jobnumber: "", //工号20250711
        partsdrawingnumber: "", //部件图号
      },

      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      pos: "",
      spanArr: [], //用于存放每一行记录的合并数
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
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
        this.tableHeight = window.innerHeight - 110 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 110 + "px";
    this.getPartOrderDate(); //获取左侧数据列表
  },
  methods: {
    // 发布
    release_change(){
       let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/manualScheduling/addManualScheduling",this.tableData).then((res) => {
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message.success("发布成功！");
              this.tableData=[]
              setTimeout(() => {
                this.loadData()
              }, 500);
            } else {
              this.$message.error(res.data.info || "发布失败"+res.data.status);
            }
          }
        });
    },
    // 展开树结构事件
     handleNodeExpand(data) {
      // console.log('展开节点数据:', data);
       const fullIndex = this.findNodeIndex(this.treedata, data.id);
       if(fullIndex.length==1){
           this.getqueryDrawingnumberByJobnumber(data)
       }else{
        this.getqueryComponentList(data)
       }
     
    },
    
    // 递归查找节点在原始数据中的完整索引路径
    findNodeIndex(nodes, targetId, currentPath = []) {
      for (let i = 0; i < nodes.length; i++) {
        if (nodes[i].id === targetId) {
          // 找到目标节点，返回完整路径
          return [...currentPath, i];
        }
        // 如果有子节点，递归查找
        if (nodes[i].children && nodes[i].children.length > 0) {
          const result = this.findNodeIndex(nodes[i].children, targetId, [...currentPath, i]);
          if (result) {
            return result;
          }
        }
      }
      // 未找到节点
      return null;
    },
    // 节点折叠时触发
    handleNodeCollapse(data) {
      // console.log('节点折叠:', data);
      // 在这里可以执行折叠节点后的操作
    },
    // 查询齐套查看数据
    get_kitcompleteness(){
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/manualScheduling/addManualScheduling",this.tableData).then((res) => {
          this.$nextTick(() => {loadingInstance.close();});
          // console.log('查询齐套查看数据',res);
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.kitcompletenessList=res.data.data||[]
            } else {
              this.$message.error(res.data.info || "查询数据失败"+res.data.status);
            }
          }
        });
    },
    // 齐套查看
    item_change() {
      this.kitcompletenessList = [];
      this.Completesetview = true;
      setTimeout(() => {
        // this.get_kitcompleteness()
      }, 100);
    },
    // 合并行方法
    combinedSpanMethod({ row, column, rowIndex, columnIndex }) {
      if (
        columnIndex === 0 ||
        columnIndex === 1 ||
        columnIndex === 2 ||
        columnIndex === 3 ||
        columnIndex === 4
      ) {
        const _row = this.spanArr[rowIndex];
        const _col = _row > 0 ? 1 : 0;
        return {
          // [0,0] 表示这一行不显示， [2,1]表示行的合并数
          rowspan: _row,
          colspan: _col,
        };
      }
    },
    getCellStyle({ row, column }) {
      // 判断开始时间是否小于计划开始时间
      if (column.property === "practicalBeginDateStr") {
        if (!row.planBeginDate) return {};
        const today = new Date();
        today.setHours(0, 0, 0, 0); // 今天0点，统一时间维度
        const planDate = new Date(row.planBeginDate);
        planDate.setHours(0, 0, 0, 0); // 计划时间转成0点，避免时分秒干扰
        // 条件：当前时间 >= 计划开始时间 且 实际开始时间为空
        if (today >= planDate && !row.practicalBeginDateStr) {
          return {
            backgroundColor: "#f56c6c", 
            // color: "#fff",
          };
        }
        // 如果实际时间小于理论时间背景绿色 大于就显示黄色
        if(row.practicalBeginDateStr){
          if(new Date(row.practicalBeginDateStr)<=new Date(row.planBeginDate)){
            return {
              backgroundColor: "#67c23a", // 浅绿背景
              // color: "#fff", // 绿色文字
            };
          }else{
            return {
              backgroundColor: "#FECE00", 
              // color: "#fff",
            };
          }
        }

      }
      // 判断结束时间是否小于计划开始时间 大于就显示黄色
     if (column.property === "practicalEndDateStr") {
       if (!row.planEndDate) return {};
        const today = new Date();
        today.setHours(0, 0, 0, 0); // 今天0点，统一时间维度
        const planDate = new Date(row.planEndDate);
        planDate.setHours(0, 0, 0, 0); // 计划时间转成0点，避免时分秒干扰
        // 条件：当前时间 >= 计划开始时间 且 实际开始时间为空
        if (today >= planDate && !row.practicalEndDateStr) {
          return {
            backgroundColor: "#f56c6c", // 浅红背景
            // color: "#fff",
          };
        }
         // 如果实际时间小于理论时间背景绿色
        if(row.practicalEndDateStr){
          if(new Date(row.practicalEndDateStr)<=new Date(row.planEndDate)){
            return {
              backgroundColor: "#67c23a", // 浅绿背景
              // color: "#fff", // 绿色文字
            };
          }else{
            return {
            backgroundColor: "#FECE00", 
            // color: "#fff",
          };
          }
        }
      }
      return {};
    },
  
    reassignTreeIds(nodes) {
    // 遍历当前层级的所有节点
    return nodes.map(node => {
        // 为当前节点生成新ID
        const newNode = {
          ...node,
          id: util.generateuuid() // 重新赋值ID
        };
        // 如果有子节点，递归处理子节点
        if (node.children && node.children.length > 0) {
          newNode.children = this.reassignTreeIds(node.children);
        }
        return newNode;
      });
  },
      /**
     * 根据下标数组给树形结构中的节点设置children
     * @param {Array} tree 树形数据
     * @param {Array} indexPath 下标数组，如[4, 0]
     * @param {Array} newChildren 要设置的子节点数组
     * @returns {boolean} 是否成功设置
     */
    setTreeChildrenByIndex(tree, indexPath, newChildren) {
      // 边界条件处理
      if (!tree || !Array.isArray(tree) || !indexPath || indexPath.length === 0) {
        return false;
      }
      // 递归查找目标节点
      function findAndSet(nodeArray, pathIndex) {
        // 获取当前层级的索引
        const currentIndex = indexPath[pathIndex];
        // 检查当前索引是否有效
        if (currentIndex < 0 || currentIndex >= nodeArray.length) {
          return false;
        }
        const targetNode = nodeArray[currentIndex];
        // 如果是最后一级索引，设置children
        if (pathIndex === indexPath.length - 1) {
          targetNode.children = newChildren;
          return true;
        }
        // 如果不是最后一级，确保有children数组再继续递归
        if (!targetNode.children) {
          targetNode.children = [];
        }
        
        // 递归处理下一级
        return findAndSet(targetNode.children, pathIndex + 1);
      }

      // 从根节点开始查找（初始路径索引为0）
      return findAndSet(tree, 0);
    },
    // 设置下级数据
    get_children(fullIndex,datalist){
      // 执行设置
      const isSuccess = this.setTreeChildrenByIndex(this.treedata, fullIndex, datalist);
    },
    // 查询工号数据 
    getPartOrderDate() {
      let loadingInstance = this.$Loading.service();
      this.handleRowClickdata = {};
      this.queryVo = util.funtrim(this.queryVo);
      this.tableData = [];
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryJobnumberList",{
        "momjobnumber":this.queryVo.momjobnumber,
        "limitlength": 300,
        "startpage": 1
      }).then((res) => {
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.status == 200) {
              if(res.data.data){
                res.data.data.forEach(item => {
                  item.children=[{}]
                  item.label=item.momjobnumber
                });
                const newTreeData = this.reassignTreeIds(res.data.data);  
                 this.treedata = newTreeData
              }else{
                  this.treedata = [];
              }
            } else {
              this.$message.error(res.data.info || "查询工号数据失败");
            }
          }
        });
    },
     // 根据工号查询部件图号
    getqueryDrawingnumberByJobnumber(data) {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryDrawingnumberByJobnumber",{
        "momjobnumber":data.momjobnumber
      }).then((res) => {
          this.$nextTick(() => {loadingInstance.close();});
          // console.log('根据工号查询部件图号',res);
          if (res.status == 200) {
            if (res.data.status == 200) {
              if(res.data.data){
                res.data.data.forEach(item => {
                  item.children=[{}]
                  item.label=item.mompartsdrawingnumber
                });
                // const newTreeData = this.reassignTreeIds(res.data.data);  
                  // 通过节点ID在原始数据中查找完整索引
                  const fullIndex = this.findNodeIndex(this.treedata, data.id);
                  this.get_children(fullIndex,res.data.data)
              }
            } else {
              this.$message.error(res.data.info || "根据工号查询部件图号失败");
            }
          }
        });
    },
     // 根据部件id查询零件图号
    getqueryComponentList(data) {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/manualScheduling/queryComponentList",{
        "id":data.id
      }).then((res) => {
          this.$nextTick(() => {loadingInstance.close();});
          // console.log('根据部件id查询零件图号',res);return
          if (res.status == 200) {
            if (res.data.status == 200) {
              if(res.data.data){
                res.data.data.forEach(item => {
                  item.label=item.componentdrawingnumber
                });
                // const newTreeData = this.reassignTreeIds(res.data.data);  
                  // 通过节点ID在原始数据中查找完整索引
                  const fullIndex = this.findNodeIndex(this.treedata, data.id);
                  this.get_children(fullIndex, res.data.data)
              }
            } else {
              this.$message.error(res.data.info || "根据工号查询部件图号失败");
            }
          }
        });
    },
    // 树形点击最后一级
    handleNodeClick(data, node) {
      if (node.isLeaf) {
        this.leftdata = data;
        this.isPagination.pageNumber = 1;
        this.loadData();
      }
    },

    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
      if (rowIndex === 1) {
        return "color:red";
      }
    },
    // 获取主列表数据方法
    loadData() {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/manualScheduling/queryDgxList", {
          componentOrderId: this.leftdata.id,
        }).then((res) => {
          this.$nextTick(() => {loadingInstance.close();});
          // console.log('根据零件分批订单查询派工单数据', res);
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                for (var i = 0; i < res.data.data.length; i++) {
                  let item = res.data.data[i];
                  if (i === 0) {
                    this.spanArr.push(1);
                    this.pos = 0;
                  } else {
                    if (
                      item.partorderplanid ===
                      res.data.data[i - 1].partorderplanid
                    ) {
                      this.spanArr[this.pos] += 1;
                      this.spanArr.push(0);
                    } else {
                      this.spanArr.push(1);
                      this.pos = i;
                    }
                  }
                  
                }
              }
              res.data.data.sort(function (a, b) { 
                  return a.momSerialNumber - b.momSerialNumber
                })
              this.tableData = res.data.data;
              this.isPagination.total = res.data.count;
              this.$nextTick(() => {
                this.$refs.multipleTable.doLayout();
              });
            } else {
              this.tableData = [];
              this.$message.error(
                res.data.info || "根据零件分批订单查询派工单数据失败"
              );
            }
          } else {
            this.tableData = [];
          }
        });
    },
    // 主列表行点击事件
    handleRowClick(row) {
      this.handleRowClickdata = row;
    },
    // 重置主列表筛选条件
    resetForm() {
      this.queryVo = util.resetForm(this.queryVo);
      this.isPagination.pageNumber = 1;
      this.getPartOrderDate();
    },
    //主列表 一页显示条数
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.loadData();
    },
    // 主列表 页码
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.loadData();
    },
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e;
    },
  },
};
</script>
<style scoped>
:deep(.custom-date-picker .el-input__clear) {
  display: none;
}
::v-deep .el-dialog__body {
  padding: 15px !important;
}
::v-deep .el-tree-node__label {
  font-size: 13px !important;
}

/* 合计行整体样式修改开始 */
.el-table .el-table__footer-wrapper tbody td {
  font-weight: bolder;
}

.left {
  border-left: 1px solid #ebeef5;
}

.header_view {
  flex-wrap: wrap;
  margin: auto;
  padding-bottom: 0px;
}

.header_view > div {
  margin-right: 15px;
  margin-bottom: 10px;
}

.el-table--mini {
  font-size: 13px;
}

</style>
