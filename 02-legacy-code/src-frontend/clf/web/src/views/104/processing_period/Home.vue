<template>
  <div>
    <!-- 搜索栏-->
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex" style="padding-top: 0">
            <div style="padding-right: 15px">
              部件类型
              <el-input
                style="width: 160px"
                v-model="queryVo.momPartTypeName"
                clearable
                @keyup.enter.native="getPartOrderDate"
                placeholder="部件类型"
                size="mini"
              ></el-input>
            </div>
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center">
            <el-button size="small" @click="getPartOrderDate">筛选</el-button>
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
          <h4>104加工期量表</h4>
        </div>
        <div class="fx fx-group">
          <el-button
            size="mini"
            :disabled="!leftdata.id"
            @click="inspectclick(1)"
            >新增</el-button
          >
          <el-button size="mini" @click="inspectclick(2)">类型维护</el-button>
          <el-button
            size="mini"
            :disabled="selectData.length == 0"
            @click="inspectclick(3)"
            >物料绑定</el-button
          >
        </div>
      </div>
      <div class="fx">
        <div style="width: 19%; border-right: 1px solid #999">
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
          ></el-tree>
        </div>
        <div class="table-body fx-fill">
          <!-- isType="checkbox"@checkbox-change="handleRowClick" -->
          <VTable
            :isBorder="true"
            :handleRow="true"
            :Singlerow="true"
            :columns="columns"
            ref="multipleTable"
            :height="tableHeight"
            isType="checkbox"
            @checkbox-change="handleRowClick"
            :table-data="tableData"
            @selection-change="handleSelectionChange"
            :isPagination="isPagination"
            @handleRowClick="handleRowClick"
            @handlePageSize="handlePageSize"
            @handlePageNumber="handlePageNumber"
          >
            <template slot="createdBy" slot-scope="{ row }">
              <span>{{ row.momCreateEdit.createdBy || "-" }}</span>
            </template>
            <template slot="action" slot-scope="{ row }">
              <el-button size="mini" @click.stop="datalist_change(row, 1)"
                >编辑</el-button
              >
              <el-button
                size="mini"
                style="background-color: #f78989; border: 1px solid #f78989"
                @click.stop="datalist_change(row, 2)"
                >删除</el-button
              >
            </template>
          </VTable>
        </div>
      </div>
    </div>
    <!-- 新增/编辑 -->
    <modals
      ref="modal"
      :modal_title="modal_title"
      :button_show="true"
      save_title="保 存"
      @cancellation="cancellation(1)"
      top="4vh"
      modal_width="85%"
      @save="saveclick(1)"
    >
      <div>
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div
            class="flex"
            style="
              padding-top: 0;
              justify-content: space-between;
              width: 100%;
              padding-bottom: 10px;
            "
          >
            <div>
              <el-button size="mini" @click="Addrow_change">新增行</el-button>
            </div>
          </div>
        </el-form>
        <div class="draggable">
          <el-table
            :data="material_detail"
            ref="dataTable"
            class="sortable-list"
            :border="true"
            row-key="ids"
            :height="tableHeight2"
            :header-cell-style="tableHeaderColor"
          >
            <el-table-column
              align="center"
              fixed="left"
              type="index"
              width="50"
              label="序号"
            ></el-table-column>
            <el-table-column
              align="center"
              label="大工序"
              width="220"
              prop="momprocessname"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  v-model="row.momprocessname"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="所需时间(天)"
              prop="momproductiontime"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                   maxlength="2"
                  v-model.number="row.momproductiontime"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
               width="280"
              label="开始工序编码"
              prop="momstartprocessid"
              resizable
            >
              <template slot-scope="scope">
                <div>
                  <el-select size="mini"
                    style="width: 97%"
                    @visible-change="indexchange(scope)"
                    filterable
                    placeholder="开始工序编码"
                    remote
                    reserve-keyword
                    :remote-method="startremoteMethod"
                    v-model="scope.row.momstartprocessid"
                  >
                    <el-option
                      v-for="(item, index) in scope.row.startqueryProcessList"
                      :key="index"
                      :label="item.gxmc"
                      :value="item.id"
                    ></el-option>
                  </el-select>
                </div>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              label="结束工序编码"
              width="280"
              prop="momendprocessid"
              resizable
            >
              <template slot-scope="scope">
                <div>
                  <el-select size="mini"
                    style="width: 97%"
                    @visible-change="indexchange(scope)"
                    remote
                    reserve-keyword
                    :remote-method="endremoteMethod"
                    filterable
                    placeholder="结束工序编码"
                    v-model="scope.row.momendprocessid"
                  >
                    <el-option
                      v-for="(item, index) in scope.row.endqueryProcessList"
                      :key="index"
                      :label="item.gxmc"
                      :value="item.id"
                    ></el-option>
                  </el-select>
                </div>
              </template>
            </el-table-column>
             <el-table-column
              align="center"
              label="物料齐套提醒(天)"
              prop="momkittingreminder"
              resizable
            >
              <template slot-scope="{ row }">
                <el-input
                  style="width: 97%"
                  maxlength="2"
                  v-model.number="row.momkittingreminder"
                  clearable
                  size="mini"
                ></el-input>
              </template>
            </el-table-column>
            <el-table-column
              align="center"
              width="100"
              label="操作"
              prop=""
              resizable
            >
              <template slot-scope="scope">
                <el-button size="small" @click="detect_change(scope)"
                  >删除</el-button
                >
              </template>
            </el-table-column>
          </el-table>
        </div>
      </div>
    </modals>
    <!--类型维护 -->
    <modals
      ref="typemodal"
      modal_title="类型维护"
      :button_show="false"
      save_title="保 存"
      @cancellation="cancellation(2)"
      top="4vh"
      modal_width="50%"
      @save="saveclick(2)"
    >
      <div class="tree_div fx" v-if="treedata.length == 0">
        部件类型：
        <el-input
          style="width: 160px"
          v-model="momPartTypeName"
          clearable
          placeholder="部件类型"
          size="mini"
        ></el-input>
        <el-button
          style="margin-left: 10px"
          type="primary"
          size="mini"
          @click="momPartTypeName_save"
          >保存</el-button
        >
      </div>
      <div style="height: 78vh; overflow: auto">
        <Tree
          :data="treedata"
          :props="defaultProps"
          :default-expanded-keys="expandedKeys"
          node-key="id"
          highlight-current
          :highligh-color="highlighColor"
          :show-btn-group="showBtnGroup"
          :draggable="true"
          @addSibling="addSibling"
          @node-click="nodeClick"
          @editNodeSubmit="addNode"
          @deleteNodeSubmit="deleteNode"
          @node-drag-end="handleDragEnd"
        />
      </div>
    </modals>
    <!--类型维护 -->
    <modals
      ref="bindingmodal"
      modal_title="物料绑定"
      :button_show="true"
      save_title="保 存"
      @cancellation="cancellation(3)"
      top="4vh"
      modal_width="65%"
      @save="saveclick(3)"
    >
      <div class="fx" style="justify-content: center; width: 100%">
        <el-transfer
          v-model="bingingvalue"
          filterable
          :titles="['物料类型', '已选']"
          :button-texts="['到左边', '到右边']"
          :data="bingingdata"
        ></el-transfer>
      </div>
    </modals>
  </div>
</template>

<script>
import Sortable from "sortablejs";
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
import Tree from "@/components/tree/tree.vue";
export default {
  name: "HomeView",
  components: {
    modals,
    VTable,
    Tree,
  },
  data() {
    return {
      bingingdata: [], // 物料绑定的数据
      bingingvalue: [], //物料已经绑定的数据
      momPartTypeName: "", //没有数据的时候单个输入
      highlighColor: {
        color: "#1989fa",
        bgColor: "#ecf5ff",
      },
      showBtnGroup: true,
      treedata: [],
      expandedKeys: [], // 展开节点
      leftdata: {}, //当前点击的树状数据
      topLevelNodes: [],
      defaultProps: {
        children: "children",
        label: "label",
      },

      queryProcessList: [], //开始 结束工序下拉数据
      mompartid: "", //新增修改弹窗的产品类型id
      producttypeList: [], //产品类型下拉数据
      modal_title: "", //弹窗标题
      handleRowClickdata: {}, //主列表行点击数据
      // 组列表筛选条件
      queryVo: {
        momPartTypeName: "", //部件类型
      },
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "产品类型",
          prop: "mompartname",
          align: "center",
        },
        {
          label: "大工序",
          prop: "momprocessname",
          align: "center",
        },
        {
          label: "生产所需时间(天)",
          prop: "momproductiontime",
          align: "center",
        },
        {
          label: "开始工序编码",
          prop: "momstartprocesscode",
          align: "center",
        },
        {
          label: "结束工序编码",
          prop: "momendprocesscode",
          align: "center",
        },
        {
          label: "物料齐套提醒(天)",
          prop: "momkittingreminder",
          align: "center",
        },
        
        {
          label: "操作",
          slot: "action",
          width: "180",
          align: "center",
        },
      ],
      material_detail: [], //弹窗列表数据
      loading: false,
      tableHeight: "",
      tableHeight2: "",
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
        this.tableHeight = window.innerHeight - 170 + "px";
        this.tableHeight2 = window.innerHeight - 250 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 170 + "px";
    this.tableHeight2 = window.innerHeight - 250 + "px";
    this.getPartOrderDate(); //获取左侧数据列表
    this.get_queryPartTyeList(); //获取产品类型下拉数据
    this.get_queryProcessList(); //开始结束工序列表
  },
  methods: {
    // 获取物料类型数据
    get_materialType() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/materialType/queryDataList",
          this.queryVo
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data) {
                res.data.data.forEach((item) => {
                  item.key = item.id;
                  item.label = item.momMaterialTypeName;
                });
              }
              this.bingingdata = res.data.data || [];
            } else {
              this.$message({ type: "error", message: res.data.info });
            }
          } else {
            this.bingingdata = [];
          }
        });
    },
    // 获取已经绑定的物料类型数据
    get_queryMaterialTypeKitting(id) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/processingPeriod/queryMaterialTypeKitting",
          {
            parentId: id,
          }
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data) {
                let arr = res.data.data.map((item) => {
                  return String(item.momMaterialTypeId);
                });
                this.bingingvalue = arr;
              }
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "查询已绑定的物料类型数失败",
              });
            }
          }
        });
    },
    // 类型维护弹窗没有数据的时候单个保存
    momPartTypeName_save() {
      if (!this.momPartTypeName) {
        this.$message.error({ message: "请填写类型名称" });
        return;
      }
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/partType/addPartType", {
          momPartTypeName: this.momPartTypeName,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message.success("保存成功！");
              setTimeout(() => {
                this.getPartOrderDate(); //获取左侧数据列表
              }, 300);
            } else {
              this.$message.error(
                res.data.info || "操作失败" + res.data.status
              );
            }
          }
        });
    },
    /**
     * @param data 当前node节点数据
     * @param node node节点
     * @param component 当前组件本身
     */
    nodeClick(data, node, component) {
      //   console.log(data, node, component);
    },
    /**
     * @param node node节点
     * @param data 当前node节点数据
     * @param currentLabel 输入框的值
     * @param callback 回调函数
     */
    addNode({ node, data, currentLabel, callback }) {
      let loadingInstance = this.$Loading.service();
      let datas = {};
      if (node.data.isNew) {
        datas = {
          momPartTypeName: node.data.label,
          momPPartTypeId: node.parent.data.id,
          momPLevelCode: node.parent.data.momLevelCode,
        };
      } else {
        datas = {
          id: node.data.id,
          momPartTypeName: node.data.label,
        };
      }
      let url = node.data.isNew ? "addPartType" : "updatePartType";
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/partType/" + url, datas)
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              callback(true);
              this.traverseTree(this.treedata)
              this.getPartOrderDate();
            } else {
              this.$message.error(
                res.data.info || "操作失败" + res.data.status
              );
            }
          }
        });
    },
    /**
     * @param node node节点
     * @param data 当前node节点数据
     * @param callback 回调函数
     */
    deleteNode({ node, data, callback }) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/partType/deletePartType", {
          momLevelCode: node.data.momLevelCode,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.traverseTree(this.treedata)
              callback(true);
            } else {
              this.$message.error(
                res.data.info || "操作失败" + res.data.status
              );
            }
          }
        });
    },
    /**
     * @param beDrag 被拖拽节点对应的 Node
     * @param toDrag 结束拖拽时最后进入的节点
     * @param position 被拖拽节点的放置位置(before、after、inner)
     * @param event event事件
     */
    handleDragEnd(beDrag, toDrag, position, event) {},
    // 左侧树形点击最后一级
    handleNodeClick(data, node) {
      //   if (node.isLeaf) {
      this.leftdata = data;
      this.isPagination.pageNumber = 1;
      this.loadData();
      //   }
    },
    // 加载完成添加status字段
    traverseTree(items) {
      for (const item of items) {
        item.status = true;
        if (item.children && item.children.length > 0) {
          this.traverseTree(item.children); // 递归进入下一级
        }
      }
    },
       traverseTree2(items) {
        for (const item of items) {
          item.status = false;
          if (item.children && item.children.length > 0) {
            this.traverseTree2(item.children); // 递归进入下一级
          }
        }
      },
    addSibling(){
     this.traverseTree2(this.treedata)
    },
    // 查询左侧数据
    getPartOrderDate() {
      let loadingInstance = this.$Loading.service();
      this.handleRowClickdata = {};
      this.tableData = [];
      this.queryVo = util.funtrim(this.queryVo);
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/partType/queryDataList", this.queryVo)
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.treedata = res.data.data || [];
              // 判断是否展开第一级
              if (this.treedata.length > 0) {
                this.topLevelNodes = [this.treedata[0].id];
                setTimeout(() => {
                  this.leftdata=this.treedata[0]
                  this.$refs.tree.setCurrentKey(this.treedata[0].id);
                  this.loadData(1)
                }, 300);
                this.traverseTree(this.treedata);
              }
            } else {
              this.$message.error(res.data.info || "派工树状查询数据查询失败");
            }
          }
        });
    },
    // 弹窗选择产品类型的事件
    producttypeList_change(e) {
      this.material_detail = [];
      let loadingInstance = this.$Loading.service();
      let datas = {
        startpage: 1,
        limitlength: 100,
        mompartid: this.leftdata.id,
      };
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/processingPeriod/queryDataList", datas).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                res.data.data.forEach((item) => {
                    item.startqueryProcessList =item.momstartprocessid?[{id:item.momstartprocessid,gxmc:item.momstartprocesscode}]:[]
                    item.endqueryProcessList = item.momendprocessid?[{id:item.momendprocessid,gxmc:item.momendprocesscode}]:[]

                  item.ids = item.id;
                });
                res.data.data.sort((a, b) => {
                  return a.momserialnumber - b.momserialnumber;
                });
              }
              this.material_detail = res.data.data || [];
             if(res.data.data.length>0){
                this.$refs.dataTable.doLayout();
             }
              this.initSort(); //初始化拖拽
            } else {
              this.material_detail = [];
              this.$message({
                type: "error",
                message: res.data.info || "根据产品类型获取数据失败！",
              });
            }
          }
        });
    },
    // 弹窗列表点击获取下标
    indexchange(scope) {
      this.itemindex = scope.$index;
    },
    // 开始工序编码搜索
    endremoteMethod(e) {
      this.get_queryProcessList(e, "", 2);
    },
    // 开始工序编码搜索
    startremoteMethod(e) {
      this.get_queryProcessList(e, 1, "");
    },
    // 新增行操作
    Addrow_change() {
      let arr = [
        {
          startqueryProcessList: this.queryProcessList,
          endqueryProcessList: this.queryProcessList,
          id: "",
          ids: util.generateuuid(),
          momserialnumber: "",
          mompartid: "",
          mompartname: "",
          momprocessname: "",
          momproductiontime: 0,
          momstartprocessid: "",
          momstartprocesscode: "",
          momendprocessid: "",
          momendprocesscode: "",
        },
      ];
      this.material_detail = this.material_detail.concat(arr);
    },
    // 删除行操作
    detect_change(scope) {
      this.material_detail.splice(scope.$index, 1);
    },
    // 拖拽排序
    initSort() {
      const el = document.querySelectorAll(
        ".draggable .el-table__body-wrapper > table > tbody"
      )[0];
      const sortable = new Sortable(el, {
        delay: 0,
        onEnd: (evt) => {
          // 监听拖动结束事件
          const currRow = this.material_detail.splice(evt.oldIndex, 1)[0];
          this.material_detail.splice(evt.newIndex, 0, currRow);
        },
      });
    },
    // 获取产品类型下拉数据
    get_queryPartTyeList() {
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/processingPeriod/queryPartTyeList", {})
        .then((res) => {
          // console.log('获取产品类型数据',res)
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.producttypeList = res.data.data;
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "获取产品类型失败！",
              });
            }
          }
        });
    },
    // 根据开始结束下拉数据
    get_queryProcessList(searchvalue, num1, num2) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/processingPeriod/queryProcessList", {
          limitlength: 10,
          startpage: 1,
          searchvalue: searchvalue || "",
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          // console.log('根据开始结束下拉数据', res)
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (num1 == 1) {
                this.material_detail[this.itemindex].startqueryProcessList =
                  res.data.data;
              } else if (num2 == 2) {
                this.material_detail[this.itemindex].endqueryProcessList =
                  res.data.data;
              } else {
                this.queryProcessList = res.data.data;
              }
            } else {
              this.queryProcessList = [];
              this.$message({
                type: "error",
                message: res.data.info || "获取工序列表数据失败！",
              });
            }
          }
        });
    },

    //主列表 1编辑  2删除
    datalist_change(row, type) {
      if (type == 1) {
        this.modal_title = "编辑";
        this.handleRowClickdata = row;
        this.$refs.modal.handchange(true);
        setTimeout(() => {
          this.producttypeList_change();
        }, 100);
      } else if (type == 2) {
        this.$confirm("删除后不可恢复，确定要删除吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            let loadingInstance = this.$Loading.service();
            this.$http
              .post(
                "/api/dgmompt/dgmomgl/v1.0/processingPeriod/deleteProcessingPeriod",
                {
                  ids: row.id,
                }
              )
              .then((res) => {
                this.$nextTick(() => {
                  loadingInstance.close();
                });
                if (res.status == 200) {
                  if (res.data.status == 200) {
                    this.$message({ type: "success", message: "删除成功！" });
                    setTimeout(() => {
                      this.loadData(1);
                    }, 300);
                  } else {
                    this.$message({
                      type: "error",
                      message: res.data.info || "删除失败！",
                    });
                  }
                }
              });
          })
          .catch(() => {});
      } else {
        this.fileUrl =
          "http://" +
          location.host +
          "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
          row.attachmentId;
        this.Preview_popup = true;
      }
    },
    //   表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 弹窗弹窗取消  1新增编辑  2类型维护 3物料绑定
    cancellation(e) {
     
      if (e == 1) {
        this.mompartid = "";
        this.$refs.modal.handchange(false);
        this.material_detail = [];
         this.handleRowClickdata = {};
      } else if (e == 2) {
         this.handleRowClickdata = {};
        this.$refs.typemodal.handchange(false);
        this.getPartOrderDate(); //获取左侧数据列表
      } else {
        this.$refs.bindingmodal.handchange(false);
        (this.bingingdata = []), // 物料绑定的数据
          (this.bingingvalue = []); //物料已经绑定的数据
      }
    },
    // 弹窗确定 1新增编辑确认 2类型维护确认 3物料绑定确认
    saveclick(e) {
      if (e == 1) {
        if (this.material_detail.length == 0) {
          this.$message({ type: "error", message: "暂无可保存的数据！" });
          return;
        }
        for (let index = 0; index < this.material_detail.length; index++) {
          let item = this.material_detail[index];
          if (item.momprocessname == "") {
            this.$message({
              type: "error",
              message: "请输入第" + (index + 1) + "行的大工序",
            });
            return;
          }
          if (item.momproductiontime == "" || item.momproductiontime < 0) {
            this.$message({
              type: "error",
              message: "请输入第" + (index + 1) + "行的所需时间",
            });
            return;
          }
          if (item.momstartprocessid == "") {
            this.$message({
              type: "error",
              message: "请选择第" + (index + 1) + "行的开始工序编码",
            });
            return;
          }
          if (item.momendprocessid == "") {
            this.$message({
              type: "error",
              message: "请选择第" + (index + 1) + "行的结束工序编码",
            });
            return;
          }
          // this.momprocessname = util.trim(item.momprocessname);
          // this.momproductiontime = util.trim(item.momproductiontime);
          // this.momstartprocessid = util.trim(item.momstartprocessid);
          // this.momendprocessid = util.trim(item.momendprocessid);
          item.mompartid = this.leftdata.id;
          item.momserialnumber = index + 1;
          item.startqueryProcessList.forEach((startitem) => {
            if (item.momstartprocessid == startitem.id) {
              item.momstartprocesscode = startitem.gxmc;
            }
          });
          item.endqueryProcessList.forEach((startitem) => {
            if (item.momendprocessid == startitem.id) {
              item.momendprocesscode = startitem.gxmc;
            }
          });
          //   this.producttypeList.forEach((it) => {
          //     if (it.id == item.mompartid) {
          item.mompartname = this.leftdata.label;
          //     }
          //   });
        }
        let loadingInstance = this.$Loading.service();
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/processingPeriod/addProcessingPeriod",
            this.material_detail
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            // console.log('提交接口',res)
            if (res.status == 200) {
              if (res.data.status == 200) {
                this.$message({ type: "success", message: "提交成功！" });
                this.cancellation(1);
                setTimeout(() => {
                  this.loadData(1);
                }, 300);
              } else {
                this.$message({
                  type: "error",
                  message: res.data.info || "提交失败！",
                });
              }
            }
          });
      } else if (e == 2) {
      } else {
       let loadingInstance = this.$Loading.service();
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/processingPeriod/addMaterialTypeKitting",
            {
              parentId: this.handleRowClickdata.id,
              materialTypeIds: this.bingingvalue.join(","),
            }
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            // console.log('提交接口',res)
            if (res.status == 200) {
              if (res.data.status == 200) {
                this.$message({ type: "success", message: "保存成功！" });
                this.cancellation(3);
              } else {
                this.$message({
                  type: "error",
                  message: res.data.info || "保存失败！" + res.data.status,
                });
              }
            }
          });
      }
    },

    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      this.handleRowClickdata = {};
      let loadingInstance = this.$Loading.service();
      let datas = {
        mompartid: this.leftdata.id,
        startpage: this.isPagination.pageNumber,
        limitlength: this.isPagination.pageSize,
      };
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/processingPeriod/queryDataList", datas)
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if(res.data.data){
                res.data.data.sort((a,b)=>{
                    return a.momserialnumber - b.momserialnumber;
                })
              }
              this.tableData = res.data.data || [];
              this.isPagination.total = res.data.count;
            } else {
              this.isPagination.total = 0;
              this.tableData = [];
              this.$message({
                type: "error",
                message: res.data.info || "获取数据失败！",
              });
            }
          } else {
            this.isPagination.total = 0;
            this.tableData = [];
          }
        });
    },

    // 1新增  2类型维护  3物料绑定
    inspectclick(e) {
      if (e == 1) {
        this.modal_title = "新增";
        this.$refs.modal.handchange(true);
        setTimeout(() => {
          this.initSort(); //初始化拖拽
        }, 500);
      } else if (e == 2) {
        this.$refs.typemodal.handchange(true);
      } else {
        this.$refs.bindingmodal.handchange(true);
        setTimeout(() => {
          this.get_materialType();
          this.get_queryMaterialTypeKitting(this.selectData[0].id);
        }, 100);
      }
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
      this.selectData = [row];
    },
    // 重置主列表筛选条件
    resetForm() {
      this.getPartOrderDate();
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
    // 获取选中的ids
    handleSelectionChange(e) {
      if(e.length>0){
        this.handleRowClickdata=e[0]
      }
      this.selectData = e;
    },
  },
};
</script>
<style scoped>
.fx >>> .el-transfer-panel {
  width: 280px;
  height: 70vh;
}

::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 15px;
}

.el-table__fixed-right {
  height: 100% !important;
}

.el-tree--highlight-current .el-tree-node.is-current > .el-tree-node__content {
  color: #000;
  background-color: var(--Qcolor);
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
  padding-top: 10px;
  padding-bottom: 0;
}

.header_view > div > span {
  font-weight: 600;
}

.header_view > div {
  margin-right: 20px;
  margin-bottom: 15px;
}

.el-table--mini {
  font-size: 13px;
}

.el-table__empty-text {
  line-height: 200px;
}
</style>
