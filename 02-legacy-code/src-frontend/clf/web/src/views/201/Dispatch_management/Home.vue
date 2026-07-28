<template>
  <div>
    <!-- 搜索栏-->
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              工号：
              <el-input
                style="width: 140px"
                v-model="queryVo.jobnumber"
                clearable
                @keyup.enter.native="getPartOrderDate(1)"
                placeholder="工号"
                size="mini"
              ></el-input>
            </div>
            <div>
              部件图号：
              <el-input
                style="width: 140px"
                v-model="queryVo.partsdrawingnumber"
                clearable
                @keyup.enter.native="getPartOrderDate(1)"
                placeholder="部件图号"
                size="mini"
              ></el-input>
            </div>
            <div>
              零件图号：
              <el-input
                style="width: 140px"
                v-model="queryVo.componentdrawingnumber"
                clearable
                @keyup.enter.native="getPartOrderDate(1)"
                placeholder="零件图号"
                size="mini"
              ></el-input>
            </div>
            <div>
              流转卡号：
              <el-input
                style="width: 140px"
                v-model="queryVo.craftfilenumber"
                clearable
                @keyup.enter.native="getPartOrderDate(1)"
                placeholder="流转卡号"
                size="mini"
              ></el-input>
            </div>
            <!-- <div>计划年度：
                            <el-date-picker style="width:120px" v-model="queryVo.partOrderPlanId_momPlanYear"
                                @change="getPartOrderDate(1)" type="year" placeholder="选择年度">
                            </el-date-picker>

                        </div>
                        <div>计划月度：
                            <el-select style="width:200px" multiple v-model="queryVo.partOrderPlanId_momPlanMonthly"
                                @change="getPartOrderDate(1)" filterable clearable size="mini" placeholder="计划月度">
                                <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                                    :value="item.id"></el-option>
                            </el-select>
                        </div> -->
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center">
            <el-button size="small" @click="getPartOrderDate(1)">筛选</el-button>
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
      <div class="fx">
        <!-- 左侧树形 default-expand-all自动展开-->
        <div style="width: 19%; border-right: 1px solid #999">
          <el-tree
            :style="{ height: tableHeight, overflow: 'auto' }"
            :data="treedata"
            ref="tree"
            highlight-current
            node-key="date"
            check-strictly
            :expand-on-click-node="false"
            :render-after-expand="false"
            :props="defaultProps"
            :default-expanded-keys="topLevelNodes"
            @node-click="handleNodeClick"
          ></el-tree>
        </div>
        <!-- 派工单；列表 -->
        <div style="width: 40%" class="table-body fx-fill">
          <!-- selection -->
          <VTable
            :isBorder="true"
            :handleRow="true"
            :isIndex="false"
            isType=""
            :columns="columns"
            ref="multipleTable"
            :height="tableHeight"
            :table-data="tableData"
            @handleRowClick="handleRowClick"
            :isPagination="isPagination"
            @handlePageSize="handlePageSize"
            @handlePageNumber="handlePageNumber"
            @selection-change="handleSelectionChange"
          >
            <template slot="processcontent" slot-scope="{ row }">
              <span v-if="row.processname">{{ row.processname }}/</span>
              {{ row.processcontent }}
            </template>
            <!-- 0：H点   1：W点  9：未知 -->
            <template slot="qcpointtype" slot-scope="{ row }">
              <span v-if="row.qcpointtype == 0">H点</span>
              <span v-if="row.qcpointtype == 1">W点</span>
              <span v-if="row.qcpointtype == 9"></span>
            </template>

            <template slot="action" slot-scope="{ row }">
              <el-button size="small" @click.stop="rowitem_change(row, 1)"
                >普通派工</el-button
              >
              <el-button size="small" @click.stop="rowitem_change(row, 2)"
                >焊接派工</el-button
              >
            </template>
          </VTable>
        </div>
        <!-- 派工列表 -->
        <div style="width: 40%">
          <div class="flex" style="align-items: center">
            <div style="padding-right: 15px">
              选择班次：
              <el-select
                v-model="teamclasses"
                @change="teamclasses_change"
                size="mini"
                placeholder="班次"
              >
                <el-option
                  v-for="(item, index) in queryTeamClassList"
                  :key="index"
                  :label="item.momclassesname"
                  :value="item.id"
                ></el-option>
              </el-select>
            </div>
            <div>
              计划日期：
              <el-date-picker size="mini"
                @change="plandate_change"
                v-model="plandate"
                :clearable="false"
                type="date"
                placeholder="计划日期"
              >
              </el-date-picker>
            </div>
          </div>
          <el-tabs v-model="activeName" @tab-click="handleClick">
            <el-tab-pane
              v-for="(item, index) in groupstabList"
              :key="index"
              :label="item.momteamname"
              :name="item.id"
            ></el-tab-pane>
          </el-tabs>
          <div>
            <el-table
              :data="groupstabList?.[tabindex]?.list ?? []"
              :header-cell-style="tableHeaderColor"
              ref="DispatchworkListref"
              :height="tableHeight2"
              border
              :cell-style="cellStyle"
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
                prop="jobnumber"
                width="100"
                label="工号"
              >
                <template slot-scope="{ row }">
                  <div v-if="row.Addnews == 1" style="color: red">已派工</div>
                  <div>{{ row.jobnumber }}</div>
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                width="100"
                prop="partsdrawingnumber"
                label="部件图号"
              >
              </el-table-column>
              <el-table-column
                align="center"
                prop="componentdrawingnumber"
                label="零件图号"
              >
              </el-table-column>
              <el-table-column
                align="center"
                width="150"
                prop="componentdrawingname"
                label="零件名称"
              >
              </el-table-column>
              <el-table-column
                align="center"
                width="100"
                prop="mrl"
                label="材质"
              >
              </el-table-column>
              <el-table-column align="center" prop="specification" label="规格">
              </el-table-column>
              <el-table-column align="center" prop="len" label="长度">
              </el-table-column>
              <el-table-column
                align="center"
                prop="processcontent"
                width="200"
                label="工序内容"
              >
              </el-table-column>
              <el-table-column
                width="160"
                align="center"
                prop="processinfo"
                label="工序信息"
              >
              </el-table-column>
              <!-- executor -->
                <el-table-column
                width="160"
                align="center"
                prop="mainWelder"
                label="执行人员"
              >
                <template slot-scope="scope">
                  <el-select size="mini"
                    style="width: 90%" @visible-change="dynamicValue_change(scope)"
                    clearable
                    filterable
                    :disabled="scope.row.type!=1"
                    v-model="scope.row.executor"
                  >
                    <el-option
                      v-for="(item, index) in scope.row?.userList"
                      :key="index"
                      :label="item.label"
                      :value="item.userid"
                    >
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column
                v-if="is_welder"
                width="160"
                align="center"
                prop="weldingMethod"
                label="焊接方法"
              >
              </el-table-column>
                <el-table-column
                width="160"
                align="center"
                prop="mainWelder"
                label="主焊工"
              >
                <template slot-scope="{ row }">
                  <el-select size="mini"
                    style="width: 90%"
                    v-if="is_welder == true"
                    clearable
                    filterable
                    disabled
                    v-model="row.mainWelder"
                  >
                    <el-option
                      v-for="(item, index) in queryUserTeamInfoList"
                      :key="index"
                      :label="item.name_chs"
                      :value="item.userid"
                    >
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column
                v-if="is_welder == true"
                width="160"
                align="center"
                prop="auxiliaryWelder"
                label="辅助焊工"
              >
                <template slot-scope="{ row }">
                  <el-select size="mini"
                    style="width: 90%"
                    clearable
                    disabled
                    filterable
                    v-model="row.auxiliaryWelder"
                  >
                    <el-option
                      v-for="(item, index) in queryUserTeamInfoList"
                      :key="index"
                      :label="item.name_chs"
                      :value="item.userid"
                    >
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                prop="dispatchRemark"
                width="160"
                label="派工备注"
              >
                <!-- !row.canStartStatus ||  clearable filterable-->
                <template slot-scope="{ row }">
                  <el-input
                    style="width: 100%"
                    :disabled="row.Addnews == 1"
                    v-model="row.dispatchRemark"
                    clearable
                    placeholder="派工备注"
                    size="mini"
                  ></el-input>
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                prop="canStartStatus2"
                width="120"
                label="开工状态"
              >
                <!-- !row.canStartStatus ||  clearable filterable-->
                <template slot-scope="{ row }">
                  <el-select
                    :disabled="row.Addnews == 1"
                    v-model="row.canStartStatus2"
                    size="mini"
                    placeholder="开工状态"
                  >
                    <el-option label="不未开工" value="0"></el-option>
                    <el-option label="可开工" value="1"></el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                prop="action"
                fixed="right"
                width="80"
                label="操作"
              >
                <template slot-scope="scope">
                  <el-button
                    type="danger"
                    size="mini"
                    :disabled="scope.row.Addnews == 1"
                    @click="list_del_change(scope)"
                    >删除</el-button
                  >
                </template>
              </el-table-column>
            </el-table>
          </div>
          <div style="padding-top: 20px">
            <el-button
              size="small"
              :disabled="groupstabList.length == 0"
              @click="cancellation(1)"
              >清空</el-button
            >
            <el-button
              size="small"
              :disabled="groupstabList.length == 0"
              @click="submit_change"
              >确定派工</el-button
            >
          </div>
        </div>
      </div>
    </div>
    <!-- 选择班组 -->
    <el-dialog
      title="选择分配班组"
      top="10vh"
      center
      :visible.sync="groupspopup"
      width="40%"
      :close-on-click-modal="false"
      :show-close="false"
    >
      <div style="padding-bottom: 15px">
        分配班组：<span style="color: red">*</span>
        <el-select
          style="width: 60%"
          v-model="groupid"
          multiple
          filterable
          clearable
          size="mini"
          placeholder="分配班组"
        >
          <el-option
            v-for="(item, index) in groupsList"
            :key="index"
            :label="item.momteamname"
            :value="item.id"
          ></el-option>
        </el-select>
      </div>

      <div
        class="flex"
        style="align-items: center; justify-content: center; padding-top: 20px"
      >
        <el-button size="small" @click="groupspopup = false">取消</el-button>
        <el-button size="small" @click="groupsList_change">确定</el-button>
      </div>
    </el-dialog>

    <!-- 焊工派工弹窗 -->
    <modals
      ref="modalhangong"
      modal_title="焊工派工"
      save_title="确 定"
      @cancellation="cancellation(2)"
      top="4vh"
      modal_width="95%"
      @save="saveclick"
    >
      <VTable
        :isBorder="true"
        :columns="hanDispatchworkcolumns"
        height="63vh"
        :table-data="DispatchworkList"
      >
        <template slot="teamids" slot-scope="{ row }">
          <el-select
            style="width: 90%"
            clearable
            multiple
            filterable
            v-model="row.teamids"
          >
            <el-option
              v-for="(item, index) in groupsList"
              :key="index"
              :label="item.momteamname"
              :value="item.id"
            ></el-option>
          </el-select>
        </template>
        <template slot="specification" slot-scope="{ row }">
          <span>{{
            row.specification.length == 1 ? "-" : row.specification
          }}</span>
        </template>

        <template slot="mainWelder" slot-scope="{ row }">
          <el-select
            style="width: 90%"
            clearable
            filterable
            v-model="row.mainWelder"
          >
            <el-option
              v-for="(item, index) in queryUserTeamInfoList"
              :key="index"
              :label="item.name_chs"
              :value="item.userid"
            >
            </el-option>
          </el-select>
        </template>
        <template slot="auxiliaryWelder" slot-scope="{ row }">
          <el-select
            style="width: 90%"
            clearable
            filterable
            v-model="row.auxiliaryWelder"
          >
            <el-option
              v-for="(item, index) in queryUserTeamInfoList"
              :key="index"
              :label="item.name_chs"
              :value="item.userid"
            >
            </el-option>
          </el-select>
        </template>
      </VTable>
    </modals>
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
      is_welder: false, //是否是焊工
      queryUserTeamInfoList: [], //主焊工辅助焊工选择数据
      hanDispatchworkcolumns: [
        {
          label: "执行班组",
          width: "170",
          slot: "teamids",
          align: "center",
        },
        {
          label: "焊接方法",
          prop: "weldingMethod",
          align: "center",
        },
        {
          label: "主焊工",
          prop: "mainWelder",
          width: "160",
          slot: "mainWelder",
          align: "center",
        },
        {
          label: "辅助焊工",
          width: "160",
          slot: "auxiliaryWelder",
          prop: "auxiliaryWelder",
          align: "center",
        },
        {
          label: "工号",
          width: "100",
          prop: "jobnumber",
          align: "center",
        },

        {
          label: "部件图号",
          width: "110",
          prop: "partsdrawingnumber",
          align: "center",
        },
        {
          label: "零件图号",
          width: "110",
          prop: "componentdrawingnumber",
          align: "center",
        },
        {
          label: "零件名称",
          width: "110",
          prop: "componentdrawingname",
          align: "center",
        },

        {
          label: "材质",
          width: "100",
          prop: "mrl",
          align: "center",
        },
        {
          label: "规格",
          width: "100",
          slot: "specification",
          align: "center",
        },
        {
          label: "长度",
          width: "100",
          prop: "len",
          align: "center",
        },
        {
          label: "工序内容",
          width: "200",
          prop: "processcontent",
          align: "center",
        },

        {
          label: "工序信息",
          prop: "processinfo",
          width: "120",
          align: "center",
        },
      ],
      queryTeamClassList: [], //班次下拉数据
      teamclasses: "", //班次
      teamclassess: "",
      plandate: "", //计划日期
      plandates: "",
      groupid: [], //弹窗选择的班组ID
      groupsList: [], //班组选择弹窗下拉数据
      groupspopup: false, //选择班组弹窗
      groupstabList: [], //班组tab切换列表数据
      tabindex: 0, //切换的tab下标
      activeName: "", //班组切换tab
      topLevelNodes: [],
      leftdata: "",
      defaultProps: {
        children: "children",
        label: "label",
      },
      tableHeight: "",
      tableHeight2: "",
      treedata: [],
      declarantTime: [], //报检筛选日期
      handleRowClickdata: {}, //主列表行点击数据
      DispatchworkList: [],
      // 主列表筛选条件
      queryVo: {
        jobnumber: "", //工号20250711
        partsdrawingnumber: "", //部件图号
        componentdrawingnumber: "", //零件图号
        craftfilenumber: "", //文件号
      },

      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "工序序号",
          prop: "processserialnumber",
          align: "center",
        },
        {
          label: "工序内容",
          width: "280",
          slot: "processcontent",
          prop: "processcontent",
          align: "center",
        },
        {
          label: "支撑文件号及耗材",
          width: "140",
          prop: "momzcwjandhc",
          align: "center",
        },
        {
          label: "派工班组",
          width: "170",
          prop: "teamsandgroups",
          align: "center",
        },
        {
          label: "设备",
          prop: "momsb",
          align: "center",
        },
        {
          label: "工种",
          prop: "momgz",
          align: "center",
        },
        {
          label: "工装图号",
          prop: "momgzth",
          align: "center",
        },
        {
          label: "控制点",
          slot: "qcpointtype",
          align: "center",
        },
        {
          label: "操作者",
          width: "130",
          prop: "reportingworker",
          align: "center",
        },

        {
          label: "检查员",
          align: "center",
          prop: "qualityinspectors",
        },
        // {
        //     label: "报告号",
        //     align: "center",
        //     prop: "momWeight",
        // },
        {
          label: "单件工时",
          prop: "djgs",
          align: "center",
        },
        {
          label: "合计工时",
          prop: "hjgs",
          align: "center",
        },
        {
          label: "准结工时",
          align: "center",
          prop: "zjgs",
        },
        {
          label: "操作",
          slot: "action",
          width: "210px",
          fixed: "right",
          align: "center",
        },
      ],

      disabled: false, //按钮禁用
      loading: false,
      monthArr: [], //获取今年的所有月份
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
        this.tableHeight = window.innerHeight - 120 + "px";
        this.tableHeight2 = window.innerHeight - 200 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 120 + "px";
    this.tableHeight2 = window.innerHeight - 200 + "px";
    this.get_queryTeamClass(); //获取班次下拉数据
    this.queryUserTeamInfo();
  },
  methods: {
    // 获取当前班组下的用户数据
    dynamicValue_change(scope){
         let data = {"FilterConditions":[{"filterField":"ParentID","value":this.groupstabList[this.tabindex].id,"lbracket":"","rbracket":"","relation":0,"compare":0,"expresstype":0}],"SortConditions":[],"IsUsePagination":false,"Pagination":{"PageIndex":1,"PageSize":200,"PageCount":0,"TotalCount":0}};
       this.$http.put("/api/dgmompt/dgmomgl/v1.0/aboutuserslist_frm/extension/query?entityFilter="+JSON.stringify(data), {"dataChange":[],"variableChange":null}).then((res) => {
          if(res.status==200){
            res.data.returnValue.result.forEach((item) => { 
              item.label=item.momEmployeeID.momEmployeeID_Name
               item.userid=item.momEmployeeID.momEmployeeID
            }); 
            scope.row.userList = res.data.returnValue.result;
          }
         
        });
    },

    // 根据派工单id查询焊缝派工数据
    get_queryWeldOrderList(ids,type) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldOrderList", {
          ids: ids,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data) {
                res.data.data.forEach((item) => {
                  item.type=type; 
                  item.teamids = [];
                  item.mainWelder = "";
                  item.auxiliaryWelder = "";
                });
              }
              this.DispatchworkList = res.data.data;
            } else {
              this.DispatchworkList = [];
              this.$message({
                type: "error",
                message: res.data.info || "数据查询失败！",
              });
            }
          }
        });
    },
    // 焊接派工弹窗确定
    saveclick(e) {
      let DispatchworkList = [];
      let teamids = [];
      if (this.DispatchworkList.length == 0) {
        this.$message({ type: "error", message: "暂无可派工的数据！" });
        return;
      }
      for (let index = 0; index < this.DispatchworkList.length; index++) {
        let item = this.DispatchworkList[index];
        if (item.teamids.length > 0) {
          teamids.push(item);
        }
        // if (this.DispatchworkList[index].teamids.length == 0) {
        //   this.$message({
        //     type: "error",
        //     message: "请选择第" + (index + 1) + "行的执行班组",
        //   });
        //   return;
        // }
        if (item.mainWelder) {
          DispatchworkList.push(item);
        }
      }
      if (teamids.length == 0) {
        this.$message({
          type: "error",
          message: "请至少选择一个执行班组",
        });
        return;
      }
      if (DispatchworkList.length == 0) {
        this.$message({ type: "error", message: "请至少选择一个主焊工" });
        return;
      }
      for (let index = 0; index < this.DispatchworkList.length; index++) {
        if (this.DispatchworkList[index].mainWelder) {
          if (
            this.DispatchworkList[index].mainWelder ==
            this.DispatchworkList[index].auxiliaryWelder
          ) {
            this.$message({
              type: "error",
              message: "第" + (index + 1) + "行的主焊工和辅助焊工不能相同",
            });
            return;
          }
        }
      }
      this.encapsulatingdata2(2);
    },
    // 获取当前班组 用户数据
    queryUserTeamInfo() {
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldUserInfo", {})
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.queryUserTeamInfoList = res.data.data;
              this.is_welder = res.data.team.momteamname.includes("焊");
            } else {
              this.queryUserTeamInfoList = [];
              this.$message({
                type: "error",
                message: res.data.info || "数据查询失败！",
              });
            }
          }
        });
    },
    // 删除已选的派工单数据
    list_del_change(scope) {
      if (this.groupstabList[this.tabindex].list.length < 2) {
        this.groupstabList.splice(this.tabindex, 1);
        if (this.groupstabList.length > 0) {
          this.tabindex = 0;
          this.activeName = this.groupstabList[0].id;
        }
      } else {
        this.groupstabList[this.tabindex].list.splice(scope.$index, 1);
      }
    },
    groupByTeamId(arrlist) {
      // 创建一个Map用于临时存储分组结果
      const groupMap = new Map();
      // 遍历原始数组
      arrlist.forEach((item) => {
        const { teamid, momteamname, id } = item;
        // 如果Map中没有该teamid，初始化分组对象
        if (!groupMap.has(teamid)) {
          groupMap.set(teamid, {
            momteamname: momteamname, // 团队名称
            id: teamid, // 用teamid作为分组id
            list: [], // 存储该组下的所有子项
          });
        }
        // 将当前项添加到对应分组的list中
        groupMap.get(teamid).list.push(item);
      });

      // 将Map的值转换为数组，即最终需要的格式
      return Array.from(groupMap.values());
    },
    // 日期选择事件
    plandate_change(e) {
      const oldValue = this.plandates;
      this.plandates = e || "";
      this.$confirm(
        "更改后下面列表数据将会被清空，确定要更改选择吗？",
        "提示",
        {
          confirmButtonText: "确定",
          showClose: false,
          cancelButtonText: "取消",
          type: "warning",
        }
      )
        .then(() => {
          this.plandate = e;
          this.groupstabList = [];
          this.get_queryOrderByCondition();
        })
        .catch(() => {
          this.plandate = oldValue;
        });
    },
    // 班次选择事件
    teamclasses_change(e) {
      const oldValue = this.teamclassess;
      this.teamclassess = e || "";
      this.$confirm(
        "更改后下面列表数据将会被清空，确定要更改选择吗？",
        "提示",
        {
          confirmButtonText: "确定",
          showClose: false,
          cancelButtonText: "取消",
          type: "warning",
        }
      )
        .then(() => {
          this.teamclasses = e;
          this.groupstabList = [];
          this.get_queryOrderByCondition();
        })
        .catch(() => {
          this.teamclasses = oldValue;
        });
    },
    // 根据时间计算现在是属于哪个班次
    getCurrentShift() {
      const now = new Date();
      const currentHours = now.getHours();
      const currentMinutes = now.getMinutes();
      const currentTimeInMinutes = currentHours * 60 + currentMinutes;
      // 班次时间范围（转换为分钟）
      const morningStart = 8 * 60; // 08:00
      const morningEnd = 17 * 60 + 30; // 17:30
      const nightStart = 17 * 60; // 17:00
      const nightEnd = 24 * 60 + 1 * 60; // 次日01:00
      const thirdStart = 1 * 60; // 01:00
      const thirdEnd = 7 * 60; // 07:00

      // 判断逻辑
      if (
        currentTimeInMinutes >= morningStart &&
        currentTimeInMinutes < morningEnd
      ) {
        return "08:00:00-17:30:00";
      } else if (
        currentTimeInMinutes >= nightStart ||
        currentTimeInMinutes < thirdStart
      ) {
        // 夜班：17:00-23:59 或 00:00-01:00
        return "17:00:00-01:00:00";
      } else if (
        currentTimeInMinutes >= thirdStart &&
        currentTimeInMinutes < thirdEnd
      ) {
        // 三班：01:00-07:00
        return "01:00:00-07:00:00";
      }

      return "未知班次";
    },
    // 根据时间获取日期
    getShiftDay() {
      const now = new Date();
      const currentHours = now.getHours();
      const currentMinutes = now.getMinutes();
      const currentTimeInMinutes = currentHours * 60 + currentMinutes;
      // 班次分界点（转换为分钟）
      const morningStart = 8 * 60; // 08:00
      const morningEnd = 17 * 60 + 30; // 17:30
      const nightStart = 17 * 60; // 17:00
      const thirdShiftStart = 1 * 60; // 01:00
      // 创建明天日期
      const tomorrow = new Date(now);
      tomorrow.setDate(tomorrow.getDate() + 1);
      // 判断逻辑
      if (
        currentTimeInMinutes >= morningStart &&
        currentTimeInMinutes < morningEnd
      ) {
        // 白班：使用当前日期
        return now.toLocaleDateString();
      } else if (
        currentTimeInMinutes >= nightStart ||
        currentTimeInMinutes < morningStart
      ) {
        // 夜班：17:00-23:59 或 00:00-01:00 使用当前日期
        return now.toLocaleDateString();
      } else if (
        currentTimeInMinutes >= thirdShiftStart &&
        currentTimeInMinutes < morningStart
      ) {
        // 三班：01:00-07:59 使用明天日期
        return tomorrow.toLocaleDateString();
      }
      // 默认返回当前日期
      return now.toLocaleDateString();
    },
    cellStyle({ row, column, rowIndex, columnIndex }) {
      if (row && row.Addnews == 1) {
        // background-color:red;
        return "color:red;";
      }
    },
    // 选择班组后封装右侧列表数据
    encapsulatingdata(type) {
      this.handleRowClickdata.Addnews = 0;
      const targetGroupIds = this.groupid; // 现在是一个数组

      // 1. 检查每个目标分组中是否已存在该数据（去重）
      for (const targetGroupId of targetGroupIds) {
        const targetGroup = this.groupstabList.find(
          (item) => item.id === targetGroupId
        );
        if (targetGroup) {
          const isExist = targetGroup.list.some(
            (item2) => item2.id === this.handleRowClickdata.id
          );
          if (isExist) {
            this.$message.error(
              `当前派工单已存在于${targetGroup.momteamname}中`
            );
            return; // 这里会终止整个函数
          }
        }
      }

      // 2. 处理添加逻辑
      for (const targetGroupId of targetGroupIds) {
        if (this.groupstabList.length > 0) {
          // 找到目标分组并添加数据
          const groupIndex = this.groupstabList.findIndex(
            (item) => item.id === targetGroupId
          );
          if (groupIndex > -1) {
            // 深拷贝避免引用问题，只修改目标分组
            const newItem = {
              Addnews: 0,
              ...this.handleRowClickdata,
              teamclasses: this.teamclasses,
              dispatchRemark: "",
              type:type
            };
            this.groupstabList[groupIndex].list.push(newItem);
          } else {
            // 目标分组不存在时，从groupsList中获取并添加
            const newGroups = this.groupsList
              .filter((item) => item.id === targetGroupId)
              .map((group) => ({
                ...group,
                list: [
                  ...group.list,
                  { ...this.handleRowClickdata, teamclasses: this.teamclasses,type:type,executor:'', dispatchRemark: "", },
                ],
              }));
            this.groupstabList = [...this.groupstabList, ...newGroups];
          }
        } else {
          // 分组列表为空时，直接创建新分组
          const newGroups = this.groupsList
            .filter((item) => item.id === targetGroupId)
            .map((group) => ({
              ...group,
              list: [
                ...group.list,
                { ...this.handleRowClickdata, teamclasses: this.teamclasses,type:type,executor:'', dispatchRemark: "", },
              ],
            }));
          this.groupstabList = newGroups;
          this.activeName = targetGroupId;
        }
      }

      this.get_teamsandgroups();

      // 3. 关闭弹窗并更新视图
      setTimeout(() => {
        this.groupspopup = false;
        this.$nextTick(() => {
          this.$forceUpdate();
        });
      }, 100);
    },
    // 焊工派工处理数据到右侧列表
    encapsulatingdata2(type) {
      this.handleRowClickdata.Addnews = 0;
      for (let index1 = 0; index1 < this.DispatchworkList.length; index1++) {
        const element = this.DispatchworkList[index1];
        if (element.teamids.length > 0) {
          const targetGroupIds = element.teamids;
          const addedGroupIds = new Set();
          // 1. 检查当前数据是否重复
          for (const targetGroupId of targetGroupIds) {
            if (addedGroupIds.has(targetGroupId)) {
              continue;
            }
            // 统一类型为字符串比较
            const targetGroupIdStr = String(targetGroupId);
            const targetGroup = this.groupstabList.find(
              (item) => String(item.id) === targetGroupIdStr
            );
            if (!targetGroup) {
              continue;
            }
            // 以 "id + weldingMethod" 作为唯一标识检查重复
            const currentUniqueId = String(element.id + element.weldingMethod);
            const isExist = targetGroup.list.some((item2) => {
              const item2UniqueId = String(item2.id + item2.weldingMethod);
              return item2UniqueId === currentUniqueId;
            });
            if (isExist) {
              this.$message.error(
                `第${index1 + 1}条数据已存在于${targetGroup.momteamname}中`
              );
              // 检测到重复，立即终止整个函数（不再处理后续数据）
              return;
            }
          }

          // 2. 处理当前数据的添加（未重复时执行）
          for (const targetGroupId of targetGroupIds) {
            const targetGroupIdStr = String(targetGroupId);
            if (addedGroupIds.has(targetGroupIdStr)) {
              continue;
            }
            addedGroupIds.add(targetGroupIdStr);

            if (this.groupstabList.length > 0) {
              const groupIndex = this.groupstabList.findIndex(
                (item) => String(item.id) === targetGroupIdStr
              );
              if (groupIndex > -1) {
                const newItem = {
                  Addnews: 0,
                  ...element,
                  teamclasses: this.teamclasses,
                  dispatchRemark: "",
                  executor:'',
                  type:type
                };
                this.groupstabList[groupIndex].list.push(newItem);
              } else {
                const newGroups = this.groupsList
                  .filter((item) => String(item.id) === targetGroupIdStr)
                  .map((group) => ({
                    ...group,
                    list: [
                      ...group.list,
                      {
                        ...element,
                        teamclasses: this.teamclasses,
                        dispatchRemark: "",
                        executor:'',
                        type:type
                      },
                    ],
                  }));
                this.groupstabList = [...this.groupstabList, ...newGroups];
              }
            } else {
              const newGroups = this.groupsList
                .filter((item) => String(item.id) === targetGroupIdStr)
                .map((group) => ({
                  ...group,
                  list: [
                    ...group.list,
                    {
                      ...element,
                      teamclasses: this.teamclasses,
                      dispatchRemark: "",
                      type:type
                    },
                  ],
                }));
              this.groupstabList = newGroups;
              this.activeName = targetGroupIdStr;
            }
          }
        }
      }

      // 所有数据处理完成后执行
      this.get_teamsandgroups();

      // 关闭弹窗并更新视图
      setTimeout(() => {
        this.cancellation(2);
        this.$nextTick(() => {
          this.$forceUpdate();
        });
      }, 100);
    },
    // 获取已经派工班组处理
    get_teamsandgroups() {
      this.tableData.forEach((item1) => {
        let teamsandgroups = [];
        this.groupstabList.forEach((item2) => {
          item2.list.forEach((item3) => {
            if (item1.id == item3.id) {
              teamsandgroups.push(item2.momteamname);
            }
          });
        });
        item1.teamsandgroups = teamsandgroups.join(",");
      });
      setTimeout(() => {
        this.$nextTick(() => {
          this.$forceUpdate();
        });
      }, 100);
    },
    // 选择班组弹窗确定按钮
    groupsList_change() {
      if (this.groupid.length == 0) {
        this.$message.error("请选择分配班组！");
        return;
      }

      this.encapsulatingdata(1);
    },
    // 切换班组
    handleClick(tab, event) {
      this.tabindex = tab.index;
    },
    // 根据日期和班次查询已派工信息
    get_queryOrderByCondition() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryOrderByCondition", {
          //   batchComponentorderId: this.leftdata.value,
          teamclasses: this.teamclasses,
          plandate: util.datachange2(this.plandate),
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              let arr = res.data.data || [];
              arr.forEach((item) => {
                item.Addnews = 1; //之前的派工记录标识
              });
              this.groupstabList = this.groupByTeamId(arr);
              this.activeName =this.groupstabList.length > 0 ? this.groupstabList[0].id : "";
              this.$nextTick(() => {
                this.$forceUpdate(); // 确保在DOM更新队列后执行
              });
              this.get_teamsandgroups();
            } else {
              this.$message.error(
                res.data.info || "根据派工单工序查询班组失败"
              );
            }
          }
        });
    },
    // 获取班次数据
    get_queryTeamClass() {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryTeamClass", {}).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                res.data.data.forEach((item) => {
                  item.time = item.momkqstarttime + "-" + item.momkqendtime;
                });
              }
              this.queryTeamClassList = res.data.data || [];
              //   处理默认值
              this.plandate = this.getShiftDay(); //获取班次时间日期
              this.plandates = this.getShiftDay();
              let teamclasses = this.getCurrentShift();
              this.queryTeamClassList.forEach((item) => {
                if (item.time == teamclasses) {
                  this.teamclasses = item.id;
                  this.teamclassess = item.id;
                }
              });
              this.get_queryOrderByCondition(); //根据当前时间 班次 查询数据
            } else {
              this.$message.error(
                res.data.info || "根据派工单工序查询班组失败"
              );
            }
          }
        });
    },
    // 派工 执行根据派工单工序查询班组接口
    rowitem_change(row, type) {
      let loadingInstance = this.$Loading.service();
      this.handleRowClickdata = row;
      let processname = row.processinfo.split("/");
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryTeamByOrder", {
          processname: processname[1],
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.groupid = [];
              if (res.data.data && res.data.data.length > 0) {
                res.data.data.forEach((item) => {
                  item.list = [];
                });
              } else {
                this.$message.error("查询班组为空");
                return;
              }
              this.groupsList = res.data.data || [];

              // 是焊工this.is_welder
              if (type == 2) {
                this.$refs.modalhangong.handchange(true);
                setTimeout(() => {
                  this.get_queryWeldOrderList(row.id,type);
                }, 100);
              } else {
                this.groupspopup = this.groupsList.length > 1 ? true : false;
                if (this.groupsList.length == 1) {
                  this.groupid = [this.groupsList[0].id];
                  this.encapsulatingdata(type);
                }
              }
            } else {
              this.$message.error(
                res.data.info || "根据派工单工序查询班组失败"
              );
            }
          }
        });
    },
    // 查询左侧数据
    getPartOrderDate() {
      let isValid = false;
      for (const key in this.queryVo) {
        if (this.queryVo[key] !== "") {
          isValid = true;
          break;
        }
      }
      if (!isValid) {
        this.$message.error("请输入查询条件后筛选！");
        return;
      }
      this.queryVo = util.funtrim(this.queryVo);
      let loadingInstance = this.$Loading.service();
      this.handleRowClickdata = {};
      this.tableData = [];
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/Material/querySearchData",
          this.queryVo
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.treedata = res.data.data || [];
            } else {
              this.$message.error(res.data.info || "派工树状查询数据查询失败");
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

    // 获取所有月份  当前年 月
    get_month() {
      var dataArr = [];
      var data = new Date();
      // 获取当前的年
      let currentYear = data.getFullYear();
      // this.previewdata.planYear = data.getTime()
      // 获取当前的月份
      let currentMonth = data.getMonth() + 1;
      // this.previewdata.planMonthly = [currentMonth]
      this.queryVo.partOrderPlanId_momPlanYear = data.getTime();
      this.queryVo.partOrderPlanId_momPlanMonthly = [currentMonth];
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
      let monthArr = [];
      dataArr.forEach((item) => {
        monthArr.push({
          id: item,
          month: item + "月",
        });
      });
      this.monthArr = monthArr;
    },

    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
      if (rowIndex === 1) {
        return "color:red";
      }
    },
    // 1派工清空  2焊工派工弹窗关闭
    cancellation(e) {
      if (e == 1) {
        this.$confirm("确定要清空列表吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            this.groupstabList = [];
          })
          .catch(() => {});
      } else {
        this.DispatchworkList = [];
        this.$refs.modalhangong.handchange(false);
      }
    },
    // 确认派工事件
    submit_change() {
      let datas = [];
      this.groupstabList.forEach((item) => {
        item.list.forEach((items) => {
          if (items.Addnews != 1) {
            datas.push({
              id: items.id,
              qty: items.qty || "",
              begindate: util.datachange(this.plandate),
              enddate: util.datachange(this.plandate),
              canStartStatus: items.canStartStatus2,
              teamclasses: items.teamclasses,
              dispatchRemark: items.dispatchRemark,
              mainWelder: items.mainWelder,
              executor:items.executor,  //执行人员
              weldingMethod: items.weldingMethod,
              auxiliaryWelder: items.auxiliaryWelder,
              teamids: item.id,
            });
          }
        });
      });
      if (datas.length == 0) {
        this.$message({ type: "error", message: "暂无可提交的数据！" });
        return;
      }
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/sendWork", datas)
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.groupstabList = [];
              this.$message({ type: "success", message: "提交成功！" });
              setTimeout(() => {
                this.get_queryOrderByCondition();
              }, 300);
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "提交失败",
              });
            }
          }
        });
    },
    // 获取主列表数据方法
    loadData() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryOrderListByBatchId", {
          currentPage: this.isPagination.pageNumber,
          pageSize: this.isPagination.pageSize,
          batchComponentorderId: this.leftdata.value,
          momfilenumbers: this.leftdata.label,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                res.data.data.forEach((item) => {
                  item.userList=[]
                  item.teamsandgroups = "";
                  item.canStartStatus2 = !item.canStartStatus
                    ? "0"
                    : item.canStartStatus;
                });
              }
              this.tableData = res.data.data;
              this.isPagination.total = res.data.count;
              this.get_teamsandgroups();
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
      // this.getPartOrderDate()
    },
    //主列表 一页显示条数
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.isPagination.pageNumber = 1;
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

.el-table__empty-text {
  line-height: 200px;
}
</style>
