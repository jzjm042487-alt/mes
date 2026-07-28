<template>
  <div>
    <modals
      ref="modal"
      :button_show="false"
      modal_title="中台部件升版"
      save_title="中台部件升版"
      @cancellation="cancellation(1)"
      top="4vh"
      modal_width="90%"
      @save="saveclick(1)"
    >
      <div class="fx" style="justify-content: space-between">
        <div
          class="tree-container"
          style="width: 25%; border-right: 1px solid #ebeef5"
        >
          <el-tree
            :style="{ height: tableHeight, overflow: 'auto' }"
            :data="treedata"
            ref="tree"
            :default-expand-all="false"
            highlight-current
            :render-after-expand="true"
            node-key="id"
            check-strictly
            :expand-on-click-node="false"
            :props="defaultProps"
            :default-expanded-keys="topLevelNodes"
            @node-click="handleNodeClick"
          >
            <template #default="{ node, data }">
              <div class="fx">
                <span v-if="data.labels" :style="{ marginRight: '6px' }">
                  <el-tag
                    size="mini"
                    :type="
                      data.labels === '(相同)'
                        ? 'warning'
                        : data.labels === '(新增)'
                        ? 'success'
                        : data.labels === '(删除)'
                        ? 'danger'
                        : 'default'
                    "
                    disable-transitions
                    style="vertical-align: middle"
                  >
                    {{ data.labels }}
                  </el-tag>
                </span>
                <span>{{ node.label }}</span>
              </div>
            </template>
          </el-tree>
        </div>
        <div style="width: 73%">
          <div class="fl" style="padding-bottom: 10px">
            <div class="fx">
              <div class="fx" style="align-items: center; padding-right: 20px">
                旧版文件号：
                <el-select
                  :disabled="leftdata.confirmation == false ? true : false"
                  style="width: 280px"
                  v-model="updateform.craftFileNumbers"
                  filterable
                  size="mini"
                  
                  placeholder="旧版文件号"
                >
                  <el-option 
                    v-for="(item) in FileNumbersList"
                    :disabled="item.processCompareList.length>0?true:false"
                    :label="item.craftFileNumbers"
                    :value="item.craftFileNumbers"
                    :key="item.craftFileNumbers"
                  ></el-option>
                </el-select>
              </div>
              <div class="fx" style="align-items: center">
                新版文件号：
                <el-select
                  :disabled="leftdata.confirmation == false ? true : false"
                  style="width: 280px"
                  v-model="updateform.newCraftFileNumbers"
                  filterable
                  size="mini"
                  placeholder="新版文件号"
                >
                  <el-option
                    v-for="(item) in FileNumbersList"
                    :disabled="item.processCompareList.length>0?true:false"
                    :label="item.newCraftFileNumbers"
                    :value="item.newCraftFileNumbers"
                    :key="item.newCraftFileNumbers"
                  ></el-option>
                </el-select>
              </div>
            </div>
            <!-- <div class="fx">
              <el-button
                size="mini"
                :disabled="leftdata.confirmation == false ? true : false"
                type="primary"
                @click="selectData"
                >查询</el-button
              >
              <el-button
                size="mini"
                :disabled="leftdata.confirmation == false ? true : false"
                type="primary"
                @click="savechange"
                >确认</el-button
              >
              <el-button
                size="mini"
                :disabled="leftdata.confirmation == false ? true : false"
                type="primary"
                @click="resetData"
                >重置</el-button
              >
            </div> -->
          </div>
          <VTable
            :isBorder="true"
            isType=""
            :columns="columns1"
            ref="multipleTable"
            :height="tableHeight2"
            :table-data="tableData"
          >
            <template #status_slot="{ row }">
              <!-- 0:相同,1:不同,2:新增,3:删除 -->
              <span v-if="row.status == 0">相同</span>
              <span v-if="row.status == 1">不同</span>
              <span v-if="row.status == 2">新增</span>
              <span v-if="row.status == 3">删除</span>
              
            </template>
            <!-- 新工序序号 -->
            <template #upGradedYthgxxh="{ row }">
              <el-input size="mini"
                :disabled="
                  row.status == 0 || row.status == 2 || row.status == 3
                "
                v-model="row.upGradedYthgxxh"
                placeholder="新工序序号"
              ></el-input>
            </template>
            <!-- 升版设备 -->
            <template #upGradedMomSb="{ row }">
              <el-input size="mini"
                :disabled="row.status !=1"
                v-model="row.upGradedMomSb"
                placeholder="升版设备"
              ></el-input>
            </template>
            <!-- 升版工种 -->
            <template #upGradedMomGz="{ row }">
              <el-input size="mini"
                :disabled="row.status !=1"
                v-model="row.upGradedMomGz"
                placeholder="升版工种"
              ></el-input>
            </template>
            <!-- 升版工装图号 -->
            <template #upGradedMomGzth="{ row }">
              <el-input size="mini"
                :disabled="row.status !=1"
                v-model="row.upGradedMomGzth"
                placeholder="升版工装图号"
              ></el-input>
            </template>
            <!-- 升版控制点 -->
            <template #upGradedQcPointType="{ row }">
              <el-select size="mini"
                v-model="row.upGradedQcPointType"
                placeholder="请选择"
                :disabled="row.status !=1"
              >
                <el-option label="H" value="H"></el-option>
                <el-option label="W" value="W"></el-option>
              </el-select>
            </template>
            <!-- 升版准节工时 -->
            <template #upGradedQuasiManHour="{ row }">
              <el-input size="mini"
                :disabled="row.status !=1"
                v-model="row.upGradedQuasiManHour"
                placeholder="升版准节工时"
              ></el-input>
            </template>
            <!-- 升版定额工时 -->
            <template #upGradedBaseTotalManHour="{ row }">
              <el-input size="mini"
                :disabled="row.status !=1"
                v-model="row.upGradedBaseTotalManHour"
                placeholder="升版定额工时"
              ></el-input>
            </template>
          </VTable>
        </div>
      </div>
    </modals>
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "detail",
  components: {
    modals,
    VTable,
  },

  data() {
    return {
      FileNumbersList: [], //文件号列表
      updateform: {
        craftFileNumbers: "", //旧版文件号
        newCraftFileNumbers: "", //新版文件号
      },
      currentTreeKey: "", // 存储当前选中的倒数第二级节点key
      treedata: [],
      topLevelNodes: [],
      handleRowClickdata: {},
      leftdata: {
        confirmation: false,
        processCompareList:[]
      },
      defaultProps: {
        children: "children",
        label: "label",
      },
      tableData: [], //主列表数据
      columns1: [
        {
          label: "升版类型",
          prop: "status",
          width: "100",
          slot: "status_slot",
          align: "center",
        },
        {
          label: "当前版本号",
          prop: "curVersion",
          align: "center",
          width: "120",
        },
        {
          label: "升版版本号",
          prop: "upGradedVersion",
          align: "center",
          width: "120",
        },
        {
          label: "旧工序序号",
          prop: "ythgxxh",
          align: "center",
          width: "120",
        },
        {
          label: "新工序序号",
          align: "center",
          slot: "upGradedYthgxxh",
          align: "center",
          width: "120",
        },
         {
          label: "旧工序名称",
          prop: "processName",
          align: "center",
          width: "120",
        },
        {
          label: "新工序名称",
          prop: "upGradedProcessName",
          align: "center",
          width: "120",
        },
         {
          label: "旧工序内容",
          prop: "processContent",
          align: "center",
          width: "150",
        },
        {
          label: "新工序内容",
          prop: "upGradedProcessContent",
          align: "center",
          width: "150",
        },
        { label: "原设备", prop: "momSb", align: "center", width: "120" },
        {
          label: "升版设备",
          slot: "upGradedMomSb",
          align: "center",
          width: "120",
        },
        { label: "原工种", prop: "momGz", align: "center", width: "120" },
        {
          label: "升版工种",
          slot: "upGradedMomGz",
          align: "center",
          width: "120",
        },
        { label: "原工装图号", prop: "momGzth", align: "center", width: "120" },
        {
          label: "升版工装图号",
          slot: "upGradedMomGzth",
          align: "center",
          width: "130",
        },
        { label: "控制点", prop: "qcPointType", align: "center", width: "120" },
        {
          label: "升版控制点",
          slot: "upGradedQcPointType",
          align: "center",
          width: "120",
        },
        {
          label: "准接工时",
          prop: "quasiManHour",
          align: "center",
          width: "120",
        },
        {
          label: "升版准节工时",
          slot: "upGradedQuasiManHour",
          align: "center",
          width: "120",
        },
        {
          label: "定额工时",
          prop: "baseTotalManHour",
          align: "center",
          width: "120",
        },
      
        {
          label: "升版定额工时",
          slot: "upGradedBaseTotalManHour",
          align: "center",
          width: "120",
        },
      ],
      tableHeight: "",
      tableHeight2: "",
    };
  },
  computed: {},
  watch: {},
  mounted() {
    // 监听浏览器窗口变化，动态计算表格高度，
    window.onresize = () => {
      return (() => {
        this.tableHeight = window.innerHeight - 200 + "px";
        this.tableHeight2 = window.innerHeight - 220 + "px";
      })();
    };
  },
  created() {},
  methods: {
    // 重置数据
    resetData(){
      this.$confirm(
        "确定要将"+this.leftdata.label+"下的文件号列表重置吗？",
        "提示",
        {
          confirmButtonText: "确定",
          showClose: false,
          cancelButtonText: "取消",
          type: "warning",
        }
      ).then(() => {
          this.leftdata.children.forEach(item => {
            item.processCompareList = [];
            item.newCraftFileNumbers2='' 
          });
          this.leftdata.confirmation=true
          this.$message.success("重置成功！");
      }).catch(() => {
          
      });
    },
    // 确认
    savechange() {
      if (!this.updateform.craftFileNumbers) {
        this.$message.error("请选择旧版文件号");
        return;
      }
      if (!this.updateform.newCraftFileNumbers) {
        this.$message.error("请选择新版文件号");
        return;
      }
      if(this.tableData.length==0){
        this.$message.error("暂无可确认的数据！");return
      }
      // 处理下拉框多条 可选的情况下 把数据分配到对应的里面
      if(this.leftdata.confirmation==true){
        let isconfirmationnum=0
        this.leftdata.children.forEach((item) => { 
          if(this.updateform.craftFileNumbers==item.craftFileNumbers){
            item.newCraftFileNumbers2=this.updateform.newCraftFileNumbers
            item.processCompareList=this.tableData
          }
          if(item.processCompareList){
            if(item.processCompareList.length>0){
              isconfirmationnum++
            }
          }
        });
        this.leftdata.confirmation=isconfirmationnum==this.leftdata.children.length?false:true
        this.updateform=util.resetForm(this.updateform);
        this.tableData=[];
        this.$message.success("确认成功！");
      }
    },
    // 查询右侧列表
    selectData() {
      if (!this.updateform.craftFileNumbers) {
        this.$message.error("请选择旧版文件号");
        return;
      }
      if (!this.updateform.newCraftFileNumbers) {
        this.$message.error("请选择新版文件号");
        return;
      }
      let datas = {
        status: this.leftdata.status, //0:相同,1:新增,2:删除
        craftFileNumbers: this.updateform.craftFileNumbers, //旧文件号
        newCraftFileNumbers: this.updateform.newCraftFileNumbers, //新文件号
        upGradedVersion: this.handleRowClickdata.versionDetailsList[0].version, //升版版本号
        curVersion: this.handleRowClickdata.curVersion, //当前版本号
      };
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/outSourcing/os/query/process/upGraded",datas).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            this.tableData = res.data || [];
          } else {
            this.tableData = [];
          }
        });
    },
      // 递归判断treedata及其所有子节点，只要有confirmation==true的，提示 labels+"请先处理有多个的情况"
     checkConfirmation(nodes) {
      let that=this
        if (!Array.isArray(nodes)) return false;
        for (let item of nodes) {
          if (item.confirmation === true) {
            // 有labels且不为空字符串
            const labelMsg = item.label ? item.label : '';
            that.$message({
              type: "error",
              message:  "零件图号["+labelMsg +"]有多个文件号，请先处理后再提交！"
            });
            return true;
          }
          // 多子级：递归判断children
          if (item.children && Array.isArray(item.children) && item.children.length > 0) {
            if (that.checkConfirmation(item.children)) {
              return true;
            }
          }
        }
        return false;
      },
    // 提交
    saveclick() {
      if(this.treedata.length==0){
        this.$message({ type: "error", message: "暂无可升版的数据！" });return
      }
      // 校验处理
      if (this.checkConfirmation(this.treedata)) {
        return;
      }
      let ids = this.treedata.map(item => item)
      // 循环 ids（即 this.treedata），递归将所有 newCraftFileNumbers2 字段赋值给 newCraftFileNumbers
      this.setNewCraftFileNumbers(ids);
      this.$confirm(
        "确定要部件升版吗？",
        "提示",
        {
          confirmButtonText: "确定",
          showClose: false,
          cancelButtonText: "取消",
          type: "warning",
        }
      ).then(() => {
       let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/outSourcing/os/submit/parts/upGraded",ids[0]).then((res) => {
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status != 500) {
            this.$message({
              message: "部件升版成功!",
              type: "success",
            });
            this.cancellation()
            this.$emit('saveclick')
          }
        });
      }).catch(() => {
          
      });
      
    },
   setNewCraftFileNumbers(nodes) {
        if (!Array.isArray(nodes)) return;
        nodes.forEach(item => {
          if ('newCraftFileNumbers2' in item) {
            item.newCraftFileNumbers = item.newCraftFileNumbers2;
          }
          // 对子集递归处理
          if (Array.isArray(item.children) && item.children.length > 0) {
            this.setNewCraftFileNumbers(item.children);
          }
        });
      },
    // 获取选中的ids
    handleSelectionChange2(e) {
      this.selectData2 = e;
    },
    handleSelectionChange3(e) {
      this.selectData3 = e;
    },
    // 查询左侧树
    get_treedata() {
      let item = this.handleRowClickdata;
      let datas = {
        partsOrderId: item.orderId, //部件订单ID
        componentId: item.versionDetailsList[0].componentId, //零件清单ID
        upGradedVersion: item.versionDetailsList[0].version, //升版版本号
        curVersion: item.curVersion, //当前版本号
      };
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/outSourcing/os/query/parts/upGraded",datas).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            let dataList = [];
            if (res.data) {
              dataList = [res.data];
            }
            this.addUUIDToTree(dataList);
            this.treedata = dataList;
          } else {
            this.treedata = [];
          }
        });
    },
    // 处理树形数据
    addUUIDToTree(data) {
      // 针对需求：最后一层的 processCompareList（如有）也要加 id
      if (Array.isArray(data)) {
        data.forEach((item) => {
          if (
            item.processCompareList &&
            Array.isArray(item.processCompareList)
          ) {
            item.processCompareList.forEach((proc) => {
              proc.id = util.generateuuid();
            });
          }
        });
      } else if (typeof data === "object" && data !== null) {
        if (data.processCompareList && Array.isArray(data.processCompareList)) {
          data.processCompareList.forEach((proc) => {
            proc.id = util.generateuuid();
          });
        }
      }
      // 新增labels加上状态
      let statusStr = "";
      if (Array.isArray(data)) {
        data.forEach((item) => {
          // 状态判定优先以item.status为准
          if (item.status === 0) {
            statusStr = "(相同)";
          } else if (item.status === 1) {
            statusStr = "(新增)";
          } else if (item.status === 2) {
            statusStr = "(删除)";
          } else {
            statusStr = "";
          }
          item.labels = statusStr;
        });
      } else if (typeof data === "object" && data !== null) {
        if (data.status === 0) {
          statusStr = "(相同)";
        } else if (data.status === 1) {
          statusStr = "(新增)";
        } else if (data.status === 2) {
          statusStr = "(删除)";
        } else {
          statusStr = "";
        }
        data.labels = statusStr;
      }
      data.forEach((item) => {
        item.id = util.generateuuid();
        if (item.children && item.children.length > 0) {
          this.addUUIDToTree(item.children);
        }
      });
      this.addNewCraftFileNumbersField(data);
    },
    // 每一层加一个newCraftFileNumbers, 有就不用加
    addNewCraftFileNumbersField(node) {
      if (Array.isArray(node)) {
        node.forEach(this.addNewCraftFileNumbersField);
      } else if (typeof node === "object" && node !== null) {
        // 如果没有 newCraftFileNumbers 字段则加上，默认为""
        if (
          !Object.prototype.hasOwnProperty.call(node, "newCraftFileNumbers")
        ) {
          node.newCraftFileNumbers = "";
        }
        // 对 children 递归
        if (
          node.children &&
          Array.isArray(node.children) &&
          node.children.length > 0
        ) {
          this.addNewCraftFileNumbersField(node.children);
        }
        // 针对最后一层的 processCompareList 也递归
        if (node.processCompareList && Array.isArray(node.processCompareList)) {
          node.processCompareList.forEach((proc) => {
            if (
              !Object.prototype.hasOwnProperty.call(proc, "newCraftFileNumbers")
            ) {
              proc.newCraftFileNumbers = "";
            }
          });
        }
      }
    },
    // 初始化
    init(datas) {
      this.handleRowClickdata = { ...datas };
      this.$refs.modal.handchange(true);
      this.tableHeight = window.innerHeight - 200 + "px";
      this.tableHeight2 = window.innerHeight - 220 + "px";
      setTimeout(() => {
        this.get_treedata();
      }, 100);
    },
    // 判断节点是否为倒数第二级
    judgePenultimateLevel(nodeData) {
      if (!nodeData) return false;
      const children = nodeData.children;
      if (!Array.isArray(children) || children.length === 0) return false;
      // 只要有一个子节点有children，就不是倒数第二级
      const hasNonLeafChild = children.some((child) => {
        return (
          child && Array.isArray(child.children) && child.children.length > 0
        );
      });

      return !hasNonLeafChild;
    },

    // 优化版：树形节点点击逻辑（彻底分离高亮和大数据赋值）
    handleNodeClick(nodeData, node) {
      this.$nextTick(() => {
        const isLeafNode = !nodeData.children || nodeData.children.length === 0;
        const isPenultimateLevel = this.judgePenultimateLevel(nodeData);
        let loadingInstance = null; // 声明全局 Loading 实例
        if (isPenultimateLevel) {
          const { id, children, confirmation } = nodeData;
          // 第一步：优先执行高亮逻辑（同步，无延迟）
          this.currentTreeKey = id;
          this.$refs.tree.setCurrentKey(id);
          this.leftdata = nodeData;
          this.FileNumbersList = children || [];

          // 文件号赋值（轻量操作）
          const firstChild = children[0] || {};
          this.updateform.craftFileNumbers =
            children.length === 1 ? firstChild.craftFileNumbers : "";
          this.updateform.newCraftFileNumbers =
            children.length === 1 ? firstChild.newCraftFileNumbers : "";

          // 第二步：开启全局 Loading（渲染大数据前）
          loadingInstance = this.$Loading.service({
            text: "表格数据加载中...", // 自定义 Loading 提示
            background: "rgba(0, 0, 0, 0.6)", // 半透明背景，提升体验
          });

          // 异步赋值大数据 + 关闭 Loading
          setTimeout(() => {
            // 赋值大数据
            this.tableData = !confirmation
              ? firstChild.processCompareList || []
              : [];
            // 确保表格 DOM 渲染完成后关闭 Loading
            this.$nextTick(() => {
              if (loadingInstance) {
                loadingInstance.close(); // 关闭全局 Loading
                loadingInstance = null; // 清空实例，避免内存泄漏
              }
            });
          }, 100);

          // console.log("点击的树形数据（倒数第二级）", nodeData);
        } else if (isLeafNode) {
          const parentData = node?.parent?.data || null;
          if (!parentData) return;

          // 优先执行高亮逻辑（同步）
          this.$refs.tree.setCurrentKey("");
          this.currentTreeKey = nodeData.id;
          this.$refs.tree.setCurrentKey(nodeData.id);

          // 轻量数据同步赋值
          this.leftdata = parentData;
          this.FileNumbersList = parentData.children || [];
          if (parentData.confirmation) {
            this.updateform.craftFileNumbers = "";
            this.updateform.newCraftFileNumbers = "";
          } else {
            this.updateform.craftFileNumbers = nodeData.craftFileNumbers || "";
            this.updateform.newCraftFileNumbers =
              nodeData.newCraftFileNumbers || "";
          }

          // 开启全局 Loading
          loadingInstance = this.$Loading.service({
            text: "表格数据加载中...",
            background: "rgba(0, 0, 0, 0.6)",
          });

          // 异步赋值大数据 + 关闭 Loading
          setTimeout(() => {
            this.tableData = nodeData.processCompareList || [];
            this.$nextTick(() => {
              if (loadingInstance) {
                loadingInstance.close();
                loadingInstance = null;
              }
            });
          }, 100);
        } else {
          // 其他层级：清空选中 + 关闭可能残留的 Loading
          this.currentTreeKey = "";
          this.$refs.tree.setCurrentKey("");
          this.tableData = [];
          if (loadingInstance) {
            loadingInstance.close();
            loadingInstance = null;
          }
        }
      });
    },

    //  表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 查看弹窗弹窗取消
    cancellation(e) {
      this.treedata = [];
        this.leftdata = util.resetForm(this.leftdata);
        this.updateform = util.resetForm(this.updateform);
        this.FileNumbersList = [];
        this.tableData = [];
        this.$refs.modal.handchange(false);
    },
  },
};
</script>
<style scoped lang="scss">
/* 关键：使用::v-deep 穿透scoped */
.tree-container {
  ::v-deep .el-tree-node.is-current > .el-tree-node__content {
    background-color: var(--color) !important; /* 更深的蓝色，可自定义 */
    color: #ffffff !important; /* 文字白色，对比更明显 */
    font-weight: bold !important;
    background-clip: content-box; /* 可选：防止背景溢出 */
  }

  /* 可选：优化hover样式，保持视觉统一 */
  ::v-deep .el-tree-node__content:hover {
    background-color: #e6f0ff !important;
  }
}
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 10px 15px;
}
</style>
