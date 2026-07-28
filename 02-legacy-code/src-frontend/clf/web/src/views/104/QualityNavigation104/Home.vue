<template>
  <div style="">
    
    <!-- 筛选方案 -->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted" >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="formInline" ref="searchForm" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              工号：
              <el-input
                style="width: 150px"
                v-model="formInline.jobnumber"
                clearable
                @keyup.enter.native="searchdata2"
                placeholder="工号"
                size="mini"
              ></el-input>
            </div>
            <div>
              部件图号：
              <el-input
                style="width: 150px"
                v-model="formInline.partsDrawingNumber"
                clearable
                @keyup.enter.native="searchdata2"
                placeholder="部件图号"
                size="mini"
              ></el-input>
            </div>
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center">
            <el-button class="btn" @click="searchdata2">筛选</el-button>
            <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetting" >
              <span class="icon iconfont">&#xe6b1;</span>
            </button>
          </div>
        </div>
      </div>
    </div>
    <div class="main-table">
    <!-- 功能栏 -->
    <div class="table-header fx-b-c">
      <div class="fx" style="align-items: center">
        <span class="f-title-icon f-text-orna-manage">
          <i class="f-icon f-icon-page-title-administer"></i>
        </span>
        <h4>质量导航菜单104</h4>
      </div>
      <el-pagination
        background
        style="text-align: right; padding: 5px 0;right: 20px;"
        @size-change="(e) => handlePageSize(e)"
        @current-change="(e) => handlePageNumber(e)"
        :small="true"
        :current-page="isPagination.pageNumber"
        :page-sizes="isPagination.pageSizeOptions"
        :page-size="isPagination.pageSize"
        layout="total, sizes, prev, pager, next, jumper"
        :total="isPagination.total"
      />
    </div>
    <!-- 主表 -->
    <div style="padding: 0 16px 10px 16px; " >
      <el-table
        :data="tableData" border
        :height="tableHeight"
        @expand-change="expandchange"
        :header-cell-style="onetableHeaderColor"
      >
        <el-table-column type="expand">
          <template slot-scope="{ row }">
            <div class="tree-table" style="padding: 0 0% 0 1%">
              <el-table
                :data="childrenData[row.id]"
                size="small" border
                @expand-change="expandchange"
                :header-cell-style="twotableHeaderColor"
              >
                <el-table-column type="expand" align="center">
                  <template slot-scope="{ row }">
                    <div class="tree-table" style="padding: 0 0% 0 2%">
                      <el-table
                        :data="childrenData2[row.id]"
                        size="small" border
                        :header-cell-style="threetableHeaderColor"
                      >
                        <el-table-column label="工号" align="center" prop="jobnumber">
                        </el-table-column>
                        <el-table-column label="部件图号" align="center" prop="partdrawing">
                        </el-table-column>
                        <el-table-column label="零件图号" align="center" prop="drawing">
                        </el-table-column>
                        <el-table-column label="表单名称" align="center" width="240px" prop="qcname">
                        </el-table-column>
                        <el-table-column label="流程号" align="center" prop="batchno">
                        </el-table-column>
                        <el-table-column
                          label="生产批次号" align="center"
                          prop="momfurnacebatch"
                        >
                        </el-table-column>
                        <el-table-column label="报工人" align="center" prop="reporter">
                        </el-table-column>
                        <el-table-column label="报工时间" align="center" prop="reporttime">
                        </el-table-column>

                        <el-table-column label="报工结果" align="center" prop="result">
                          <!-- 0合格，1不合格，2未检 -->
                          <template slot-scope="scope">
                            <span v-if="scope.row.result">{{
                              scope.row.result
                            }}</span>
                            <span v-else>未检</span>
                          </template>
                        </el-table-column>
                        <el-table-column label="操作" align="center" prop="" width="110px">
                          <template slot-scope="scope">
                            <el-button
                              type="primary"
                              @click="reportView(scope.row, 3)"
                              size="mini"
                              >报告查看</el-button
                            >
                          </template>
                        </el-table-column>
                      </el-table>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column label="工号" align="center" prop="jobnumber">
                </el-table-column>
                <el-table-column label="部件号" align="center" prop="partdrawing">
                </el-table-column>
                <el-table-column label="表单名称" align="center" width="260px" prop="qcname">
                </el-table-column>
                <el-table-column label="表单数量" align="center" prop="totalqty">
                  <template slot-scope="scope">
                    <span>{{ scope.row.reported + scope.row.unreport }}</span>
                  </template>
                </el-table-column>
                <el-table-column label="已完成量" align="center" prop="reported">
                </el-table-column>
                <el-table-column label="状态" align="center" prop="status">
                  <template slot-scope="scope">
                    <span v-if="scope.row.status == 0">已完成</span>
                    <span v-else>待完成</span>
                  </template>
                </el-table-column>
                <el-table-column label="操作" align="center" prop="" width="170px">
                  <template slot-scope="scope">
                    <el-button
                      type="primary"
                      @click="reportView(scope.row)"
                      size="mini"
                      >报告查看</el-button
                    >
                     <el-button
                      type="primary"
                      @click="ArchiveWithdrawal(scope.row, 1)"
                      size="mini"
                      :disabled="isguidangbtn(scope.row)"
                      >归档</el-button
                    >
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="工号" align="center" prop="jobnumber"> </el-table-column>
        <el-table-column label="部件号" align="center" prop="partdrawing"> </el-table-column>
        <el-table-column label="是否完检" align="center" prop="status">
          <!-- //第一层（1为未完检，0为完检）   第二层（0-已完成，1待完成）  第三层-是否合格（0合格，1不合格，2未检） -->
          <template slot-scope="scope">
            <span v-if="scope.row.status == 0">已完检</span>
            <span v-else>未完检</span>
          </template>
        </el-table-column>
        
      </el-table>
    </div>
  </div>
    <!-- 模态框 -->
    <el-dialog
      width="95%"
      top="0vh"
      :fullscreen="false"
      :show-close="false"
      title="质量保证书"
      :visible.sync="dialogFormVisiblegpcheck"
    >
      <div>
        <!-- 筛选 -->
        <div>
          <!-- 筛选方案 -->
          <div
            class="fxspace-between"
            style="height: 8%; padding: 10px 0 0 16px"
          >
            <el-form
              label-position="left"
              :model="formInline2"
              label-width="100px"
              class="fx fx-warp"
              ref="searchForm"
            >
              <el-form-item class="mr30" label="工号:" prop="momJobNumber">
                <el-input
                  v-model="formInline2.momJobNumber"
                  placeholder=""
                  clearable
                  disabled
                ></el-input>
              </el-form-item>
              <el-form-item class="mr30" label="部件图号:" prop="momPartDrawNo">
                <el-input
                  v-model="formInline2.momPartDrawNo"
                  placeholder=""
                  clearable
                  disabled
                ></el-input>
              </el-form-item>
            </el-form>
          </div>
        </div>
        <!--  质量数据编辑-->
        <div>
          <!-- 功能栏 -->
          <div class="fx-b-c" style="padding: 12px 0px">
            <div class="fx" style="align-items: baseline">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>质量数据编辑</h4>
            </div>
            <div class="fx fx-group">
              <!-- <el-button type="primary" @click="addmotherrow" size="mini">添加行</el-button>
                            <el-button type="primary" @click="delmotherrow" size="mini">删除行</el-button> -->
            </div>
          </div>
          <div style="">
            <VTable
              :isBorder="true"
              isType=""
              :columns="gpjceditcolumns"
              :table-data="tableData2"
              :maxheight="maxheight"
              :height="height"
              :highlightselectionrow="highlightcurrentrow"
            
            >
              <template
                slot="momprocessnumber"
                slot-scope="scope"
              >
                <el-input
                  placeholder="请输入内容"
                  v-model="scope.row.momprocessnumber"
                  disabled
                  clearable
                >
                </el-input>
              </template>
              <template
                slot="momcompdrawno"
                slot-scope="scope"
              >
                <el-input
                  placeholder="请输入内容"
                  v-model="scope.row.momcompdrawno"
                  disabled
                  clearable
                >
                </el-input>
              </template>
              <template slot="momcompname" slot-scope="scope">
                <el-input
                  placeholder="请输入内容"
                  v-model="scope.row.momcompname"
                  disabled
                  clearable
                >
                </el-input>
              </template>
              <template slot="mommaterial" slot-scope="scope">
                <el-input
                  placeholder="请输入内容"
                  v-model="scope.row.mommaterial"
                  clearable
                >
                </el-input>
              </template>
              <template slot="momspecification" slot-scope="scope" >
                <el-input
                  placeholder="请输入内容"
                  v-model="scope.row.momspecification"
                  clearable
                >
                </el-input>
              </template>
              <template slot="momnumber" slot-scope="scope">
                <div style="width: 100%">
                  <el-input-number
                    v-model="scope.row.momnumber"
                    :min="0"
                    label="数量"
                    style="width: 100%"
                  ></el-input-number>
                </div>
              </template>
            </VTable>
          </div>
        </div>
      </div>
      <div slot="footer" class="dialog-footer" style="text-align: center">
        <el-button @click="resettingmodel">取 消</el-button>
        <el-button type="primary" @click="savecardmodel">确 定</el-button>
      </div>
    </el-dialog>
    <!-- 返回顶部 -->
    <div class="toTop" @click="toTop" v-show="bool">
      <i
        class="el-icon-top"
        style="color: blue; font-size: larger; font-weight: bolder"
      ></i>
    </div>
  </div>
</template>

<script>
import VTable from "@/components/Table_Component/Table_Component.vue"; //表格组件
import utils from "@/utils/utils";
const columnsgpjc = [
  {
    label: "流程号",
    prop: "momprocessnumber",
    slot: "momprocessnumber",
    // width: "156px",
  },
  {
    label: "零件图号",
    prop: "momcompdrawno",
    slot: "momcompdrawno",
    // width: "156px",
  },
  {
    label: "零件名称",
    prop: "momcompname",
    slot: "momcompname",
    // width: "156px",
  },
  {
    label: "材质",
    prop: "mommaterial",
    slot: "mommaterial",
    // width: "156px",
  },
  {
    label: "规格",
    prop: "momspecification",
    slot: "momspecification",
    // width: "156px",
  },
  {
    label: "数量",
    prop: "momnumber",
    slot: "momnumber",
    // width: "156px",
  },
];
export default {
  components: {
    VTable,
  },
  data() {
    return {
      childrenData: {},
      childrenData2: {},
      highlightcurrentrow: true, //是否要高亮当前行
      maxheight: "100%", //表格最高宽度,超出出现竖向滚动条
      height: "100%", //固定高度
      tableHeight:'',
      // 主表筛选条件
      formInline: {
        jobnumber: "",
        partsDrawingNumber: "", //部件图号
      },
      tableData: [], //主表
      // 分页
      isPagination: {
        pageNumber: 1, //页码
        pageSize: 20, //条数
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      mainTablelist: [], //主表选中数据
      bool: false,
      dialogFormVisiblegpcheck: false, //光谱检查编辑模态
      formInline2: {
        //光谱检查查询
        momJobNumber: "",
        momPartDrawNo: "",
      },
      tableData2: [],
      gpjceditcolumns: columnsgpjc, //表头
      handleScrollWrapper: (event) => this.handleScroll(event),
    };
  },

  created() {
    this.tableHeight = window.innerHeight - 150+'px'
    this.searchdata(); //筛选
  },
  mounted() {
    window.addEventListener("scroll", this.handleScrollWrapper); //返回顶部
    window.onresize = () => {
		return (() => {
			this.tableHeight = window.innerHeight - 150+'px'
		})()
	}
    // window.addEventListener('scroll', this.checkBottom);
  },

  methods: {
    onetableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "background-color: red;color:#fff;font-size:14px;height:30px;";
      }
    },
    twotableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "background-color: orange;color:#fff;font-size:14px;height:30px;";
      }
    },
    threetableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "background-color: green;color:#fff;font-size:14px;height:30px;";
      }
    },
    //质量数据编辑
    async zlEdit(row) {
      let res = await this.$http.post(
        `/api/dgmompt/dgmomgl/v1.0/spectrumInspect/queryData?momJobNumber=${row.jobnumber}&&momPartDrawNo=${row.partdrawing}`
      );
      this.dialogFormVisiblegpcheck = true;
      this.formInline2 = {
        momJobNumber: row.jobnumber,
        momPartDrawNo: row.partdrawing,
      };
      if (res.status == 200 && res.data) {
        this.tableData2 = res.data;
      }
    },
    //取消
    resettingmodel() {
      this.tableData2 = [];
      this.formInline2 = {};
      this.dialogFormVisiblegpcheck = false;
    },
    //确定
    async savecardmodel() {
      let res = await this.$http.post(
        `/api/dgmompt/dgmomgl/v1.0/spectrumInspect/saveData`,
        {
          inspects: this.tableData2,
        }
      );
      if (res.status == 200) {
        return this.$message.success(res.info);
      } else {
        return this.$message.error(res.info);
      }
    },
    //是否归档
    isguidangbtn(row) {
      const regex = /热处理|涂装|水压/i;
      const regex2 = /光谱/i;

      //  :disabled="(scope.row.reported + scope.row.unreport) != scope.row.reported"
      if (regex.test(row.qcname)) {
        return false;
      } else if (regex2.test(row.qcname) && row.status == 0) {
        return false;
      } else if (row.reported + row.unreport == row.xfqty) {
        return false;
      } else {
        return true;
      }
    },
    //归档撤回
    async ArchiveWithdrawal(row, flag) {
      //1 归档 0撤回

      if (flag == 0) {
        //撤回
        this.$confirm("请确认是否撤回, 是否继续?", "提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(async () => {
            let res = await this.$http.post(
              `/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/placeOnFile`,
              {
                jobNumber: row.jobnumber,
                qcName: row.qcname,
                partDrawing: row.partdrawing,
                flag: flag,
              }
            );

            if (res.code == 200 && res.success) {
              return this.$message.success("更新成功！");
            } else {
              this.$message.error("更新失败！");
            }
          })
          .catch(() => {
            this.$message({
              type: "info",
              message: "已取消",
            });
          });
        
      } else {
        this.$confirm("请确认是否归档, 是否继续?", "提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(async () => {
          this.$Loading.service();
            let res = await this.$http.post(
              `/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/placeOnFile106   `,
              {
                jobNumber: row.jobnumber,
                partDrawing: row.partdrawing,
                qcName: row.qcname,
                flag: flag,
              }
            );
            this.$nextTick(() => {this.$Loading.service().close();});
              if(res.status == 200){
                 if (res.data.code == 200) {
                  return this.$message.success("归档成功！");
                } else {
                  this.$message.error(res.data.message||"归档失败！");
                }
              }
           
          }).catch(() => {
           
          });
      }
    },
    //报表查看
    async reportView(row, num) {
      //第2层
      if (row.qcname && row.id && !num) {
         let loadingInstance = this.$Loading.service();
         let res = await  this.$http.get(
          `/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/getQcFormUrl/${row.qcname}/a25ba54e-3a09-479b-aaff-d6b4181bce86` //104
        );
        this.$nextTick(() => {loadingInstance.close();});
        if (res.status == 200) {
          if (res.data.code == 200) {
            if (res.data.result.url) {
              window.open(
                `${res.data.result.url}&GZH=${row.jobnumber}&BJTH=${row.partdrawing}`,
                "_blank"
              );
            } else {
              return this.$message.error("请先配置表单地址！");
            }
          } else {
            this.$message.error(
              res.data.message || "查询报表地址失败" + res.data.code
            );
          }
        }
       
      } //第3层
      else if (row.qcname && num) {
         let loadingInstance = this.$Loading.service();
         let res = await  this.$http.get(
          `/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/getQcFormUrl/${row.qcname}/a25ba54e-3a09-479b-aaff-d6b4181bce86` //104
        );
        this.$nextTick(() => {loadingInstance.close();});
        if (res.status == 200) {
          if (res.data.code == 200) {
            if (res.data.result.url) {
                 window.open(
                    `${res.data.result.url}&GZH=${row.jobnumber}&BJTH=${row.partdrawing}&SCPCH=${row.momfurnacebatch}&LCH=${row.batchno}`,
                    "_blank"
                  );
            } else {
              return this.$message.error("请先配置表单地址！");
            }
          } else {
            this.$message.error(
              res.data.message || "查询报表地址失败" + res.data.code
            );
          }
        }
      } else if (!row.qcname) {
        return this.$message.error("无表单名称！");
      }
    },
    async expandchange(row, expandedRows) {
      this.childrenData[row.id] = [];
      this.childrenData2[row.id] = [];
      const flag = expandedRows.findIndex((item, index) => { return row.id == item.id })
      if (row.firstindex) {
        if (flag != -1) {
          //-1就是没找到，否者返回第一次出现得下标
          // 当前是点击展开而不是折叠
          //调用第二层
          let searchbody = {
            jobNumber: row.jobnumber, //工号
            partNumber: row.partdrawing, //部件号
            qcName: row.qcname, //表单名称
          };
          let loadingInstance = this.$Loading.service();
          let res = await this.$http.post(
            `/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/getListByGHAndPartNumberTwo104`,
            searchbody
          );
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.code == 200) {
              res.data.result.forEach((item) => {
                item.seconedIndex = true;
              });
              this.childrenData[row.id].push(...res.data.result);
              this.tableData.forEach((val, index) => {
                this.childrenData2[val["id"]] = [];
              });
            } else {
              this.$message.error(
                res.data.message || "查询第二层数据失败！" + res.data.code
              );
            }
          }
        }
      } else if (row.seconedIndex) {
        if (flag != -1) {
          //-1就是没找到，否者返回第一次出现得下标
          // 当前是点击展开而不是折叠
          //调用第二层
          let searchbody = {
            jobNumber: row.jobnumber, //工号
            partNumber: row.partdrawing, //部件号
            qcName: row.qcname, //表单名称
          };
          let loadingInstance = this.$Loading.service();
          let res = await this.$http.post(`/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/getListByGHAndPartNumberThree104`,searchbody);
          
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.childrenData2[row.id].push(...res.data.result)
            } else {
              this.$message.error(
                res.data.message || "查询第三层数据失败！" + res.data.code
              );
            }
          }
        }
      }
    },

    async searchdata2() {
      this.isPagination.pageNumber = 1;
      this.searchdata();
    },

    //查询带条件初始化加载数据
    async searchdata() {
      let loadingInstance = this.$Loading.service();
      this.formInline=utils.funtrim(this.formInline)
      this.tableData = [];
      let searchbody = {
        jobNumber: this.formInline.jobnumber,
        partNumber: this.formInline.partsDrawingNumber,
        qcName: "",
        currentPage: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      let res = await this.$http.post(
        `/api/dgmompt/dgmomgl/v1.0/qualityNavigation/qualityNavigation/getListByGHAndPartNumberOne104`,
        searchbody
      );
       this.$nextTick(() => {loadingInstance.close();});
      if (res.status == 200) {
        if (res.data.code == 200) {
          res.data.result.forEach((item, index) => {
            (item.firstindex = true), (this.childrenData[item["id"]] = []);
          });
          this.tableData = res.data.result;
          this.isPagination.total = res.data.total;
        } else {
          this.$message.error(
            res.data.message || "查询数据失败" + res.data.code
          );
        }
      }
    },

    // 返回顶部
    returnTop() {
      var ksHeight = document.documentElement.offsetHeight;
      var scrollT =
        document.documentElement.scrollTop || document.body.scrollTop;
      var scrollH = document.body.scrollHeight;
      if (ksHeight + scrollT >= scrollH || scrollT > ksHeight) {
        window.scrollBy(0, -ksHeight);
      }
    },
    handleScroll() {
      var scrollT =
        document.documentElement.scrollTop || document.body.scrollTop;
      if (scrollT > 10) {
        this.bool = true;
      } else {
        this.bool = false;
      }
      return this.bool;
    },
    // 返回顶部
    toTop() {
      document.documentElement.scrollTop = 0;
    },

    // 修改显示条数
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.searchdata();
    },
    // 页码
    handlePageNumber(val) {
      this.isPagination.pageNumber = val;
      this.searchdata();
    },
    // 主表获取选中的数据
    handleSelectionChange(e) {
      this.mainTablelist = e;
      // console.log(e)
    },

    //主表点击事件
    async rowclick(row) {
      // console.log(row)
    },
    // 重置
    resetting() {
      this.isPagination.pageSize = 10;
      this.isPagination.pageNumber = 1;
      this.formInline =utils.resetForm(this.formInline)
      this.searchdata();
    },
  },
};
</script>

<style scoped>
  .el-table{
    overflow: auto!important;
  }
    .header_view > div {
     margin-right: 15px;
    }
.toTop {
  position: fixed;
  display: inline-block;
  width: 5%;
  bottom: 5rem;
  right: 1rem;
  border-radius: 50%;
  border: 1px solid #ccc;
  height: 2.6rem;
  line-height: 2.6rem;
  text-align: center;
  box-shadow: 2px 2px 6px 4px rgba(57, 66, 100, 0.08);
}

.el-input-number--small {
  width: 100%;
}
</style>
