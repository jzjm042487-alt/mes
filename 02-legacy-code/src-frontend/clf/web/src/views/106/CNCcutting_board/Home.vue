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
              排版图号：
              <el-input
                style="width: 130px"
                v-model="queryVo.pbth"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="排版图号"
                size="mini"
              ></el-input>
            </div>
            <div>
              设备类型：
              <el-select size="mini"
                style="width: 140px"
                v-model="queryVo.sblx"
                filterable
                clearable
                placeholder="设备类型"
                @change="loadData(1)"
              >
                <el-option label="大足激光" value="0"></el-option>
                <el-option label="沪工激光 " value="1"></el-option>
                <el-option label="火焰" value="2"></el-option>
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
            <!-- <div class="show_more" :class="{ 'rotate-img': showAll }" @click="showAll = !showAll"><i
                                    class="el-icon-arrow-down"></i></div> -->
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
          <h4>数控切板计划管理</h4>
        </div>
        <div class="fx fx-group">
          <el-button
            size="small"
            :disabled="selectData.length == 0"
            @click="inspectclick(2)"
            >下载文件</el-button
          >
          <el-button
            size="small"
            :disabled="selectData.length == 0 || handleRowClickdata.momby2 == 1"
            @click="inspectclick(1)"
            >计划下发</el-button
          >
        </div>
      </div>
      <!-- 表格主体-->
      <div class="fx">
        <div style="width: 15%; border-right: 1px solid #999; ">
          <el-tree
            style="overflow: auto"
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
        <div style="width: 84%" class="table-body fx-fill">
          <!-- checkbox  selection-->
          <VTable
            :isBorder="true"
            :handleRow="true"
            :Singlerow="true"
            isType="checkbox"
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
            <!-- 下发状态 -->
            <template slot="momby2" slot-scope="{ row }">
              <el-tag
                type="warning" size="mini"
                effect="dark"
                v-if="row.momby2 == '0' || row.momby2 == null"
                >未下发</el-tag
              >
              <el-tag type="success" size="mini" effect="dark" v-if="row.momby2 == '1'"
                >已下发</el-tag
              >
            </template>
            <!-- 设备类型 -->
            <template slot="sblx" slot-scope="{ row }">
              <span v-if="row.sblx == 0">大足激光</span>
              <span v-if="row.sblx == 1">沪工激光</span>
              <span v-if="row.sblx == 2">火焰</span>
            </template>
          </VTable>
        </div>
      </div>
    </div>
    <!-- 计划编制 -->
    <modals
      ref="modalrenwu"
      modal_title="计划下发"
      :disabled="disabled"
      save_title="下 发"
      @cancellation="cancellation_renwu"
      top="4vh"
      modal_width="95%"
      @save="saveclick_renwu"
    >
      <el-form size="small" label-width="80px">
        <el-table
          :data="WeldDetails_data"
          :header-cell-style="tableHeaderColor"
          ref="Datatemplate_dataref"
          height="67vh"
          border
          :cell-style="{ padding: '5px 0', 'font-size': '13px' }"
        >
          <!-- fixed="left"  -->
          <!-- <el-table-column width="45" align="center" type="selection" /> -->
          <el-table-column align="center" type="index" label="序号" width="50">
          </el-table-column>
          <el-table-column
            align="center"
            prop="seqnumber"
            width="100"
            label="零件序号"
          >
          </el-table-column>
          <el-table-column
            align="center"
            width="100"
            prop="componentdrawingnumber"
            label="零件图号"
          >
          </el-table-column>
          <el-table-column
            align="center"
            prop="componentdrawingname"
            label="零件名称"
          >
          </el-table-column>
          <el-table-column align="center" width="100" prop="mrl" label="材质">
          </el-table-column>
          <el-table-column align="center" prop="plmguige" label="规格">
          </el-table-column>
          <el-table-column align="center" prop="thickness" label="壁厚">
          </el-table-column>
          <el-table-column align="center" prop="wl" label="物料">
          </el-table-column>
          <el-table-column align="center" prop="blanksize" label="下料尺寸">
          </el-table-column>
          <el-table-column align="center" prop="bcqty" label="数量">
          </el-table-column>
          <el-table-column align="center" prop="xftime" label="下发时间">
          </el-table-column>
        </el-table>
      </el-form>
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
      checkbox_index: 0,
      topLevelNodes: [],
      leftdata: "",
      defaultProps: {
        children: "children",
        label: "label",
      },
      treedata: [],
      showAll: true, //收起/展开图标
      WeldDetails_data: [], //工序调整数据
      handleRowClickdata: {}, //主列表行点击数据
      selection: [], //检验标准列表默认选中的数据

      // 主列表筛选条件
      queryVo: {
        pbth: "",
        sblx: "",
      },

      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "下发状态",
          width: "100",
          slot: "momby2",
          align: "center",
        },
        {
          label: "排版图号",
          width: "100",
          prop: "pbth",
          align: "center",
        },
        {
          label: "切割文件",
          width: "140",
          prop: "wjmc1",
          align: "center",
        },
        {
          label: "套料文件",
          width: "150",
          prop: "wjmc2",
          align: "center",
        },
        {
          label: "设备类型",
          width: "120",
          slot: "sblx",
          align: "center",
        },
        {
          label: "原料编号",
          width: "100",
          prop: "yclbh",
          align: "center",
        },
        {
          label: "板材规格",
          width: "100",
          prop: "bcgg",
          align: "center",
        },
        {
          label: "材质",
          width: "120",
          prop: "yclcz",
          align: "center",
        },

        {
          label: "厚度",
          align: "center",
          width: "100",
          prop: "thickness",
        },
        {
          label: "重量",
          align: "center",
          width: "100",
          prop: "weight",
        },
        {
          label: "零件种类",
          width: "100",
          prop: "ljzl",
          align: "center",
        },
        {
          label: "排版人",
          width: "100",
          prop: "momcreateedit_createdby",
          align: "center",
        },
        {
          label: "排版时间",
          align: "center",
          prop: "createdon",
          width: "100",
        },
        {
          label: "下发人",
          prop: "momby1",
          width: "100",
          align: "center",
        },
        {
          label: "下发时间",
          prop: "xftime",
          align: "center",
          width: "100",
        },

        // {
        //   label: "操作",
        //   slot: "action",
        //   width: "90px",
        //   fixed:"right",
        //   align: "center",
        // },
      ],
      NewProcess_columns: [
        {
          label: "工序编码",
          prop: "processCode",
          align: "center",
        },
        {
          label: "工序名称",
          width: "250",
          prop: "processName",
          align: "center",
        },
        {
          label: "工序内容",
          width: "350",
          prop: "processContent",
          align: "center",
        },
        {
          label: "工时",
          prop: "processHour",
          align: "center",
        },
        {
          label: "执行频率",
          prop: "processFrequency",
          align: "center",
        },
      ],
      disabled: false, //按钮禁用
      loading: false,
      tableHeight:0,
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
        this.tableHeight = window.innerHeight - 170 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 170+'px'
    this.get_month(); //获取所有月份
    this.getPartOrderDate(); //获取左侧数据列表
  },
  methods: {
    // 新增的数据背景变色
    cellStyle({ row, column, rowIndex, columnIndex }) {
      if (row.isAdd) {
        return "background-color:#fef6f6; padding: 5px 0, font-size: 13px";
      }
    },
    // 查询零件明细
    queryComponentDetail(row) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryComponentDetail", {
          pljl: this.handleRowClickdata.pljl,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.WeldDetails_data = res.data.data;
            } else {
              this.WeldDetails_data = [];
              this.$message.error(res.data.info);
            }
          }
        });
    },
    // 计划数输入
    jhsblur(row) {
      if (Number(row.momPlanQuantity) > row.xqs) {
        this.$message.error({ message: "计划数不能大于需求数！" });
        row.momPlanQuantity = "";
      }
    },
    // 查询左侧数据
    getPartOrderDate() {
      let loadingInstance = this.$Loading.service();
      this.handleRowClickdata = {};
      this.tableData = [];
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryPartPlanList", {})
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                res.data.data.forEach((item) => {
                  item.label =
                    item.momjobnumber + "-" + item.mompartsdrawingnumber;
                });
                this.treedata = res.data.data;
              } else {
                this.treedata = [];
              }
            } else {
              this.$message.error(res.data.info);
            }
          }
        });
    },
    // 点击二级工号部件图号的时候 请求右侧列表
    handleNodeClick(data) {
      if (data.id) {
        this.isPagination.pageNumber = 1;
        this.leftdata = data;
        this.loadData();
      }
    },
    // 获取所有月份  当前年 月
    get_month() {
      var dataArr = [];
      var data = new Date();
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
    // 弹窗取消
    cancellation_renwu() {
      this.WeldDetails_data = [];
      this.$refs.modalrenwu.handchange(false);
    },
    // 计划弹窗确定
    saveclick_renwu(e) {
      if (this.WeldDetails_data.length == 0) {
        this.$message.error({ message: "暂无可下发的数据！" });
        return;
      }
      const loading = this.$loading({
        lock: true,
        text: "正在下发...",
        spinner: "el-icon-loading",
      });
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/Material/issueNcPlan",
          this.WeldDetails_data
        )
        .then((res) => {
          loading.close();
          // console.log('保存计划数据',res)
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message.success({ message: "下发成功！" });
              this.cancellation_renwu();
              // this.inspectclick(2)
              this.loadData(1);
            } else {
              this.$message.error({ message: res.data.info || "下发失败！" });
            }
          }
        });
    },
    // 表单填写弹窗取消
    cancellation() {
      this.$refs.modalrenwu.handchange(false);
      this.loadData();
    },
    //
    getfiles(e) {
      let arr = [];
      e.partOrderPlanId_momPlanMonthly.forEach((item, index) => {
        arr.push({
          Compare: 0,
          Expresstype: 0,
          name: "partOrderPlanId.partOrderPlanId_momPlanMonthly",
          Relation: "2",
          value: item + "",
        });
      });
      if (arr.length > 1) {
        arr[0].Lbracket = "(";
        arr[arr.length - 1].Rbracket = ")";
      }
      arr[arr.length - 1].Relation = 1;
      return arr;
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      let loadingInstance = this.$Loading.service();
      this.queryVo = util.funtrim(this.queryVo);
      let datas = this.queryVo;
      datas.currentPage = this.isPagination.pageNumber;
      datas.pageSize = this.isPagination.pageSize;
      datas.partorderplanid = this.leftdata.id;
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryNcPlanList", datas)
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          // console.log('获取右侧列表数据', res)
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.tableData = res.data.data;
              this.isPagination.total = res.data.count;
            } else {
              this.tableData = [];
              this.$message.error(res.data.info);
            }
          } else {
            this.tableData = [];
          }
        });
    },

    // 1计划 2下载文件
    async inspectclick(e) {
      if (e == 1) {
        this.$refs.modalrenwu.handchange(true); //打开弹窗
        setTimeout(() => {
          this.queryComponentDetail();
        }, 100);
      } else {
        let fileList = [
          {
            id: this.selectData[0].wjid1,
            name: this.selectData[0].wjmc1,
          },
          {
            id: this.selectData[0].wjid2,
            name: this.selectData[0].wjmc2,
          },
        ];
        let loadingInstance = this.$Loading.service();
        fileList.forEach((item) => {
          if (item.id) {
            const fileUrl =
              "http://" +
              location.host +
              "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
              item.id;
            fetch(fileUrl)
              .then((response) => response.blob())
              .then((blob) => {
                const a = document.createElement("a");
                const url = URL.createObjectURL(blob);
                a.href = url;
                a.download = item.name;
                a.style.display = "none";
                document.body.appendChild(a);
                a.click();
                setTimeout(() => {
                  document.body.removeChild(a);
                  URL.revokeObjectURL(url);
                  this.$nextTick(() => {
                    loadingInstance.close();
                  });
                  this.$message.success({ message: item.name + "下载成功!" });
                }, 100);
              })
              .catch((error) => {
                this.$message.error({ message: item.name + "下载失败!" });
                console.error("下载失败:", error);
              });
          }
        });
      }
    },
    // 主列表行点击事件
    handleRowClick(row) {
      if (!row.isChecked) {
        this.tableData.map((item) => {
          if (item.pljl != row.pljl) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
      }
      this.handleRowClickdata = row;
    },
    // 重置主列表筛选条件
    resetForm() {
      (this.queryVo.pbth = ""),
        (this.queryVo.sblx = ""),
        (this.isPagination.pageNumber = 1);
      this.leftdata = {};
      this.getPartOrderDate();
      this.loadData(1);
    },
    //主列表 一页显示条数
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.isPagination.pageNumber = 1;
      this.loadData(this.leftdata);
    },
    // 主列表 页码
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.loadData(this.leftdata);
    },
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e;
    },
  },
};
</script>
<style scoped>
/* 合计行整体样式修改开始 */
.el-table .el-table__footer-wrapper tbody td {
  font-weight: bolder;
}

.left {
  border-left: 1px solid #ebeef5;
}

.header_view {
  flex-wrap: wrap;
  /* width: 99%; */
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
