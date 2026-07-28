<template>
  <div>
    <!-- 搜索栏-->
    <div class=" f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%;">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              部件类型：
              <el-select style="width: 170px" filterable v-model="queryVo.partTypeId" @change="loadData(1)" clearable
                size="mini" placeholder="部件类型">
                <el-option v-for="item in PartTypedata" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div>
              制造标准：
              <el-select style="width: 170px" filterable v-model="queryVo.facStandardId" @change="loadData(1)" clearable
                size="mini" placeholder="制造标准">
                <el-option v-for="item in Inspectionstandards3" :key="item.value" :label="item.label"
                  :value="item.value">
                </el-option>
              </el-select>
            </div>
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group">
            <el-button size="small" class="btn btn-success" @click="loadData(1)">筛选</el-button>
            <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
              <span class="icon iconfont">&#xe6b1;</span>
            </button>
          </div>
        </div>
      </div>

    </div>
    <div class="main-table">
        <!-- 主页表格 -->
        <div id="page-main">
          <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
            <div class="fx" style="align-items: baseline;">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-record"></i>
              </span>
              <h4>制造标准关联主表</h4>
            </div>
            <div class="fx fx-group">
              <el-button size="small" @click="inspectclick">新增</el-button>
            </div>
          </div>
          <!-- 表格主体-->
          <div class="table-body fx-fill">
            <VTable :isBorder="true" :handleRow="false" isType="checkbox" :columns="columns"
              ref="multipleTable" height="33vh" :table-data="tableData" @checkbox-change="handleRowClick"
              @handleRowClick="handleRowClick" :isPagination="isPagination" @handlePageSize="handlePageSize"
              @handlePageNumber="handlePageNumber" @selection-change="handleSelectionChange">
              <template slot="partTypeId" slot-scope="{ row }">
                <span>{{ row.partTypeId.partTypeId_MomPartType }}</span>
              </template>
              <template slot="facStandardId" slot-scope="{ row }">
                <span>{{ row.facStandardId.facStandardId_MomLLevelCode }}</span>
              </template>
              <template slot="action" slot-scope="scope">
                <el-button type="danger" icon="el-icon-edit" circle size="mini" @click.stop="withdraw(scope, 1)"></el-button>
                <el-button type="danger" icon="el-icon-delete" circle size="mini" style="background-color: red;border: 1px solid red;"
                  @click.stop="withdraw(scope, 4)"></el-button>
              </template>
            </VTable>
          </div>
        </div>
        <!-- 质检明细 -->
        <div style="padding-bottom: 20px;width: 98%;margin: auto;">
          <div class="table-header fx-b-c" style="padding: 0px">
            <div class="fx" style="align-items: baseline;">
              <span class="f-title-icon f-text-orna-bill">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>工序检验标准关联</h4>
              <span style="padding-left: 20px;" v-if="handleRowClickdata.id">
                <span style="padding-right: 10px;"> 质检模版名称：{{ handleRowClickdata.name }} </span>
                <span style="padding-right: 10px;">探伤方式：{{ handleRowClickdata.flawDetecTypeName }}</span>
                <span>部件类型：{{ handleRowClickdata.partTypeName }}</span>
              </span>
            </div>
          </div>
          <el-tabs v-model="activeName" @tab-click="handleClick">
            <el-tab-pane :label="item.processTemplateName" :name="item.processTemplateId"
              v-for="(item, index) in tabsdataList" :key="index"></el-tab-pane>
          </el-tabs>
          <!-- 表格主体 -->
          <div  v-loading="loading" element-loading-text="加载中...">
            <el-table :data="material_detail" :header-cell-style="tableHeaderColor" :border="true" height="36vh"
              ref="ELTABLE1" header-row-class-name="table-title" stripe>
              <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
              <el-table-column align="center" label="工序序号" prop="serialNumber" resizable></el-table-column>
              <el-table-column align="center" label="工序编码" prop="processCode" resizable></el-table-column>
              <el-table-column align="center" label="工序名称" prop="processName" resizable></el-table-column>
              <el-table-column align="center" label="质检点" prop="qcPointType" resizable>
                <template slot-scope="{row}">
                  <span v-if="row.qcPointType == 0">H</span>
                  <span v-else-if="row.qcPointType == 1">W</span>
                  <span v-else>-</span>
                </template>
              </el-table-column>
              <el-table-column align="center" label="检验标准" prop="qcStandardName" resizable></el-table-column>
            </el-table>
            <!-- <div  style="width:100%;padding-top: 10px;display: flex;justify-content: flex-end" >
                <el-pagination :total="isPagination2.total"  :current-page="isPagination2.pageNumber"
                :page-sizes="isPagination2.pageSizeOptions"
                :page-size="isPagination2.pageSize" :small="true" @size-change="(e) => sizePageSize(e)"
                @current-change="(e) => currentnumber(e)" layout="total, sizes, prev, pager, next" background></el-pagination>
                </div> -->
          </div>
        </div>
    </div>
    <!-- 新增/编辑数据 -->
    <el-dialog :title="templatetitle" :visible.sync="templatepopup" width="85%" top="4vh" :close-on-click-modal="false"
      :before-close="rawmaterialshow_close" center>
      <div >
        <div class="flex" style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;">
          <div class="bujian_header" style="border-top: none;border-bottom: none;margin-bottom: 0;">
            <div>部件类型：<span style="color:red">*</span>
              <el-select style="width: 170px" filterable :disabled="templatetitle == '制造标准关联修改'" @change="PartTypeclick"
                v-model="templatedata.PartType" size="mini" placeholder="部件类型">
                <el-option v-for="item in PartTypedata" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div>制造标准：<span style="color:red">*</span>
              <el-select style="width: 230px" filterable v-model="templatedata.Inspectionstandards" size="mini"
                placeholder="制造标准">
                <el-option v-for="item in Inspectionstandards2" :key="item.value" :label="item.label"
                  :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div>备注：
              <el-input style="width: 200px" v-model="templatedata.remark" clearable placeholder="备注"
                size="mini"></el-input>
            </div>
          </div>
        </div>
        <!-- 质检点配置 -->
        <div v-loading="loading" element-loading-text="加载中...">
          <div style="border-bottom: 1px solid #cfcdcd;">
            <!-- <div style="font-size: 16px;font-weight: 600;">质检点配置</div> :closable="item.dataStatus != 3"-->
            <el-tabs v-model="activeNameupdate" @tab-click="handleClickupdate" @tab-remove="tabremove">
              <el-tab-pane :label="item.processTemplateName" closable :name="item.processTemplateId"
                v-for="(item, index) in activeNameupdatedata" :key="index">
                <span slot="label" class="jiaobiao">
                  {{ item.processTemplateName }}
                  <span class="count" v-if="item.dataStatus == 1">新增</span>
                  <span class="count" v-if="item.dataStatus == 2">已删除</span>
                </span>
              </el-tab-pane>
            </el-tabs>
            <!-- v-if="formtemplates_data.length > 0" -->
            <div  class="flex" style="align-items: center;padding-bottom: 10px;">
              检验标准：
              <el-select style="width: 260px;" :disabled="formtemplates_data.length==0" v-model="qcStandardId" filterable @change="Inspectionstandardsclick"
                clearable size="small" placeholder="检验标准">
                <el-option v-for="item in Inspectionstandards3" :key="item.value" :label="item.label"
                  :value="item.value">
                </el-option>
              </el-select>
            </div>
          </div>
          <div>
            <el-table :data="formtemplates_data" :height="tableHeight" :header-cell-style="tableHeaderColor" highlight-current-row border
              :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
              <el-table-column align="center" type="index" label="序号" fixed="left" width="50">
              </el-table-column>
              <el-table-column align="center" width="120" prop="dataStatus" label="同步状态">
                <template slot-scope="{row}">
                  <span v-if="row.dataStatus == 1">新增</span>
                  <span v-if="row.dataStatus == 2">已删除</span>
                  <span v-if="row.dataStatus == 3">未变化</span>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="processCode" label="工序编码">
              </el-table-column>
              <el-table-column align="center" prop="processName" label="工序名称">
              </el-table-column>
              <el-table-column align="center" prop="qcPointType" label="质检点">
                <template slot-scope="{row}">
                  <span v-if="row.qcPointType == 0">H</span>
                  <span v-else-if="row.qcPointType == 1">W</span>
                  <span v-else>-</span>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="qcStandardId" width="300" label="检验标准">
                <template slot-scope="scope">
                  <el-select style="width: 260px;" v-model="scope.row.qcStandardId" filterable
                    @change="Inspectionstandards3change(scope)" clearable size="mini" placeholder="检验标准">
                    <el-option v-for="item in Inspectionstandards3" :key="item.value" :label="item.label"
                      :value="item.value">
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column align="center" width="80" prop="" label="操作">
                <template slot-scope="{index}">
                  <el-button type="primary" icon="el-icon-edit" circle size="mini" style="background-color: red;border: 1px solid red;"
                    @click="formtemplates_del(index)"></el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </div>
      </div>
      <span slot="footer">
        <el-button type="primary" size="small" :disabled="disabled" @click="rawmaterialshow_close">取 消</el-button>
        <el-button type="primary" :disabled="disabled" size="small" @click="rawmaterialshow_save">保 存</el-button>
      </span>
    </el-dialog>

  </div>
</template>
<script>
import modals from '@/components/modal/modal.vue';
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: 'HomeView',
  components: {
    modals, VTable,

  },
  data() {
    return {
      qcStandardId: '',   //顶部选择检验模版的值
      templatepopup: false, //新增修改弹窗
      templatetitle: '',  //新增编辑弹窗标题
      activeNameupdate: '',  //新增/修改弹窗tab切换默认值
      activeNameupdatedata: [],
      // 列表tab切换数据
      activeName: '',
      tabsdataList: [],
      handleRowClickdata: {},   //主列表行点击数据
      qcStandardName: [],
      updateid: '',   //修改的ID
      qcFormTemplateId: '',  //主表模版ID
      defaultexpandedkeys: [],    //设置已有项次回显数组
      defaultcheckedkeys: [],
      checkList: [],  //弹窗点击表单项次选中的数据
      Inspectionstandards1: [],   //筛选检验标准下拉数据
      Inspectionstandards2: [],  //新增编辑弹窗下拉选择
      Inspectionstandards3: [],
      formtemplates_data: [], //表单模版数据
      // 新增修改质检模版弹窗 参数
      templatedata: {
        PartType: '',   //部件类型
        Inspectionstandards: '',  //制造标准
        remark: '',   //模版备注
      },
      // 组列表筛选条件
      queryVo: {
        partTypeId: '',   //部件类型
        facStandardId: '',   //制造标准
      },
      tableData: [],   //主列表数据
      selectData: [],   //主列表选中的数据
      PartTypedata: [],  //部件类型数据

      tslxList: [],   //探伤类型下拉数据
      columns: [
        {
          label: "部件类别（质量）",
          slot: "partTypeId",
          align: "center",
        },
        {
          label: "制造标准",
          slot: "facStandardId",
          align: "center",
        },
        {
          label: "备注",
          prop: "remark",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: "100px",
          fixed: "right",
          align: "center",
        },
      ],
      material_detail: [],   //检验标准明细
      rawmaterialshow: false,   //新增/修改模版弹窗
      tabindex: 0,
      disabled: false,   //按钮禁用
      loading: false,
      tableHeight:'',
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
      // 检验标准明细分页参数
      isPagination2: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
    }
  },
  computed: {

  },
  watch: {

  },
  mounted() {
    window.onresize = () => {
      return (() => {
        this.tableHeight = window.innerHeight - 360+'px'
      })()
    }
  },
  created() {
    this.tableHeight = window.innerHeight - 360+'px'
    this.loadData();   //获取主页面数据
    this.get_PartTypedata();   //获取部件类型下拉数据
    this.get_Inspectionstandards1();  //筛选检验标准下拉数据
    this.get_Inspectionstandards2();  //新增编辑弹窗下制造标准下拉数据
    this.get_Inspectionstandards3();  //新增编辑弹窗下列表制造标准下拉数据
  },
  methods: {

    // 点击删除tab
    tabremove(e) {
      if (this.activeNameupdatedata.length == 1) {
        this.$message.error('至少保留一条数据！'); return
      }
      var index = this.activeNameupdatedata.findIndex(function (item) {
        return item.processTemplateId === e;
      });
      this.$confirm('确定要删除吗?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {

        this.activeNameupdatedata.splice(index, 1)
        this.formtemplates_data = []
        this.activeNameupdate = this.activeNameupdatedata[0].processTemplateId
        this.formtemplates_data = this.activeNameupdatedata[0].fpisProcessList

      }).catch(() => {
      });

    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 选择检验标准
    Inspectionstandardsclick(e) {
      this.$confirm('此操作将会把列表上已选检验标准全部覆盖, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        let name = ''
        this.Inspectionstandards3.forEach(item => {
          if (e == item.value) {
            name = item.label
          }
        })
        this.formtemplates_data.forEach(item => {
          item.qcStandardId = e
          item.qcStandardName = name
        })
        this.activeNameupdatedata.forEach(item => {
          item.fpisProcessList.forEach(items => {
            items.qcStandardId = e
            items.qcStandardName = name
          })
        })
      }).catch(() => {
        this.qcStandardId = ''
      });

    },
    // 选择检验标准
    Inspectionstandards3change(e) {
      let name = ''
      this.Inspectionstandards3.forEach(item => {
        if (e.row.qcStandardId == item.value) {
          name = item.label
        }
      })
      this.activeNameupdatedata.forEach(item => {
        if (item.processTemplateId == this.activeNameupdate) {
          item.fpisProcessList.forEach((items, index) => {
            if (e.$index == index) {
              items.qcStandardName = name
            }
          })
        }

      })
    },
    // 新增/修改 部件类型选择
    PartTypeclick(e) {
      this.loading = true
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/qc/fpis/fpisDetail/" + e).then((res) => {
        this.loading = false
        if (res.status == 200) {
          if (res.data.length > 0) {
            this.activeNameupdatedata = res.data
            this.activeNameupdate = res.data[0].processTemplateId
            this.formtemplates_data = res.data[0].fpisProcessList
          } else {
            this.activeNameupdatedata = []
            this.activeNameupdate = ''
            this.formtemplates_data = []
          }
        }
      });
    },

    // 新增/修改弹窗确定事件
    rawmaterialshow_save() {
      if (!this.templatedata.PartType) {
        this.$message.error('请选择部件类型！'); return
      }
      if (!this.templatedata.Inspectionstandards) {
        this.$message.error('请选择制造标准！'); return
      }
      // 部件类型名称  制造标准名称
      let [partTypeName, facStandardName] = ['', '']
      this.PartTypedata.forEach(item => {
        if (this.templatedata.PartType == item.value) {
          partTypeName = item.label
        }
      })
      this.Inspectionstandards2.forEach(item => {
        if (this.templatedata.Inspectionstandards == item.value) {
          facStandardName = item.label
        }
      })
      let datas = {
        id: this.templatetitle == '制造标准关联修改' ? this.updateid : '',  //id 新增不传 编辑必传
        partTypeId: this.templatedata.PartType,   //部件类型
        partTypeName: partTypeName,   //部件类型名称
        facStandardId: this.templatedata.Inspectionstandards,  //制造标准ID
        facStandardName: facStandardName,   //制造标准名称
        remark: this.templatedata.remark,    //备注
        fpisDetail: this.activeNameupdatedata

      }
      this.loading = true
      this.disabled = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qc/fpis/upsertFpis", datas).then((res) => {
        this.loading = false
        this.disabled = false
        if (res.status != 500) {
          this.rawmaterialshow_close()
          this.$message.success('保存成功！');
          this.isPagination.pageNumber = 1
          this.loadData()
          this.material_detail = []
        }
      });
    },
    // 新增/修改弹窗关闭事件
    rawmaterialshow_close() {
      this.qcStandardId = ''
      this.templatepopup = false
      this.formtemplates_data = []
      this.activeNameupdate = '',
        this.activeNameupdatedata = []
      this.templatedata.PartType = '',   //部件类型
        this.templatedata.Inspectionstandards = '',  //制造标准
        this.templatedata.remark = ''   //模版备注
    },
    // 删除数据
    formtemplates_del(index) {
      this.$confirm('确定要删除当前数据吗?', '温馨提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.formtemplates_data.splice(index, 1)
      }).catch(() => {

      });

    },
    // 新增/修改弹窗tab切换
    handleClickupdate(tab) {
      this.tabindex = tab.index
      this.formtemplates_data = this.activeNameupdatedata[tab.index].fpisProcessList
    },
    // 列表tab切换
    handleClick(tab, event) {
      this.material_detail = this.tabsdataList[tab.index].fpisProcessList
    },
    // 主列表操作按钮  1编辑  2停用  3启用  4删除 
    withdraw(scope, type) {
      if (type == 1) {
        this.templatetitle = '制造标准关联修改'
        this.updateid = scope.row.id
        this.get_queryQcGroupItemdetail(scope.row.id, '/edit')
      } else if (type == 2 || type == 3) {
        let title = type == 2 ? '停用' : '启用'
        this.$confirm('确定要' + title + '当前数据吗?', '温馨提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/batchdeleteandsave", {
            "ids": [scope.id]
          }).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
              this.$message.success({ message: '删除成功!' });
              this.isPagination.pageNumber = 1
              this.material_detail = []
              setTimeout(() => {
                this.loadData()
              }, 500);
            }
          });
        }).catch(() => {

        });
      } else {
        this.$confirm('删除后不可恢复，确定要删除当前数据吗?', '温馨提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/fpispage_frm/batchdeleteandsave", {
            "ids": [scope.row.id]
          }).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
              this.$message.success({ message: '删除成功!' });
              this.isPagination.pageNumber = 1
              this.material_detail = []
              setTimeout(() => {
                this.loadData()
              }, 500);
            }
          });
        }).catch(() => {

        });
      }
    },
    // 获取表单模版详情数据
    get_queryQcGroupItemdetail(id, type) {
      let loadingInstance = this.$Loading.service();
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/qc/fpis/" + id + type).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (this.templatetitle == '制造标准关联修改') {
            this.templatepopup = true
            this.templatedata.Inspectionstandards = res.data.facStandardId,       //模版类型
              this.templatedata.remark = res.data.remark,  //探伤类型
              this.templatedata.PartType = res.data.partTypeId      //部件类型
            if (res.data.fpisDetail.length > 0) {

              this.activeNameupdatedata = res.data.fpisDetail
              this.activeNameupdate = res.data.fpisDetail[0].processTemplateId
              this.formtemplates_data = res.data.fpisDetail[0].fpisProcessList
            } else {
              this.activeNameupdatedata = []
              this.activeNameupdate = ''
              this.formtemplates_data = []
            }
            return
          } else {
            if (res.data.fpisDetail.length > 0) {
              this.tabsdataList = res.data.fpisDetail
              this.activeName = res.data.fpisDetail[0].processTemplateId
              this.material_detail = res.data.fpisDetail[0].fpisProcessList
            } else {
              this.tabsdataList = []
              this.activeName = ''
              this.material_detail = []
            }
          }
        }
      });
    },
    // 获取部件类型下拉数据
    get_PartTypedata() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgyjyparttypezlformz_frm/extension/filter", this.$axiosdata()).then((res) => {
        if (res.status == 200) {
          let arr = []
          res.data.returnValue.result.forEach(item => {
            arr.push({
              value: item.id,
              label: item.momPartType
            })
          })
          this.PartTypedata = arr
        }
      });
    },
    // 获取筛选检验标准下拉数据
    get_Inspectionstandards1() {
      let data = {
        datalist: [{ name: 'MomLevelSort', value: '1' }],
        IsUsePagination: false,
        pageNumber: 0,
        pageSize: 0,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter", this.axiosdata2(data)).then((res) => {
        if (res.status == 200) {
          let arr = []
          res.data.returnValue.result.forEach(item => {
            arr.push({
              value: item.id,
              label: item.momLLevelCode
            })
          })
          this.Inspectionstandards1 = arr
        }
      });
    },
    // 获取筛选检验标准下拉数据
    get_Inspectionstandards2() {
      let data = {
        datalist: [{ name: 'MomLevelSort', value: '0', relation: 2 }, { name: 'MomLevelSort', value: '2', relation: 2 }],
        IsUsePagination: false,
        pageNumber: 0,
        pageSize: 0,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter", this.axiosdata2(data)).then((res) => {
        if (res.status == 200) {
          let arr = []
          res.data.returnValue.result.forEach(item => {
            arr.push({
              value: item.id,
              label: item.momLLevelCode
            })
          })
          this.Inspectionstandards2 = arr
        }
      });
    },
    // 获取筛选检验标准下拉数据
    get_Inspectionstandards3() {
      let data = {
        datalist: [{ name: 'MomLevelSort', value: '1', relation: 2 }, { name: 'MomLevelSort', value: '2', relation: 2 }],
        IsUsePagination: false,
        pageNumber: 0,
        pageSize: 0,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter", this.axiosdata2(data)).then((res) => {
        if (res.status == 200) {
          let arr = []
          res.data.returnValue.result.forEach(item => {
            arr.push({
              value: item.id,
              label: item.momLLevelCode
            })
          })
          this.Inspectionstandards3 = arr
        }
      });
    },
    // 获取通过表单模板ID，查询检验标准主对象 检验标准明细
    get_Inspection_standards() {
      let data = {
        datalist: [{ name: 'qcFormTemplateId', value: this.qcFormTemplateId, Compare: 0 }],
        IsUsePagination: true,
        pageNumber: this.isPagination2.pageNumber,
        pageSize: this.isPagination2.pageSize,
      }
      this.loading = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qctemplateqcstandardlist_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        this.loading = false
        if (res.status == 200) {
          this.material_detail = res.data.returnValue.result;
          this.isPagination2.total = res.data.returnValue.pagination.totalCount
        } else {
          this.material_detail = [];
        }
      });
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) { this.isPagination.pageNumber = 1 }
      let data = {
        datalist: [],
        IsUsePagination: true,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize
      }
      for (var i in this.queryVo) {
        if (Array.isArray(this.queryVo[i])) {
          if (this.queryVo[i].length > 0) {
            data.datalist.push({
              name: i,
              value: Array.isArray(this.queryVo[i]) ? this.queryVo[i].join(",") : this.queryVo[i],
              Compare: i == 'name' || i == 'partTypeId' ? 6 : 0
            })
          }
        } else {
          if (this.queryVo[i]) {
            data.datalist.push({
              name: i,
              value: this.queryVo[i],
              Compare: i == 'name' ? 6 : 0
            })
          }
        }
      }
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/fpispage_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.handleRowClickdata = {};    //清空行点击事件的数据
          this.Datatemplate_datalist = [],   //清空数据模版列表
            this.tableData = res.data.returnValue.result;
          this.tabsdataList = []
          this.activeName = ''
          this.material_detail = []
          this.isPagination.total = res.data.returnValue.pagination.totalCount
        } else {
          this.tableData = [];
        }
      });
    },

    axiosdata2(e) {
      let FilterConditions = []
      if (e) {
        e.datalist.forEach(item => {
          FilterConditions.push({
            "FilterField": item.name,   //字段名
            "Compare": item.Compare,   //默认0  需要模糊查询就传6
            "Value": item.value,   //参数值
            "Relation": 1,
            "Expresstype": 0,
            'relation': item.relation
          })
        })
      }
      // relation":0   //如果是最后一个就加上这个

      if (FilterConditions.length > 0) {
        FilterConditions[0].Lbracket = '('
        FilterConditions[FilterConditions.length - 1].Rbracket = ')'
        FilterConditions[FilterConditions.length - 1].relation = 0
      }
      let datas = {
        "entityFilter": {
          "FilterConditions": FilterConditions,
          "SortConditions": [],
          "IsUsePagination": e ? e.IsUsePagination : false,   //是否需要分页
          "Pagination": {
            "PageIndex": e ? e.pageNumber : 0,
            "PageSize": e ? e.pageSize : 0,
            "PageCount": 0,
            "TotalCount": 0
          }
        }
      }
      return datas
    },
    // 主列表新增按钮
    inspectclick(e) {
      this.templatetitle = '制造标准关联新增'
      this.templatepopup = true
    },

    // 封装新增模版检验标准数据的方法
    get_item(item) {
      let arr = []
      item.Inspectionstandards.forEach((items, index) => {
        arr.push({
          qcStandardId: items,
          id: '',
          qcStandardName: item.qcStandardName[index]
        })
      })
      return arr
    },

    // 主列表行点击事件
    handleRowClick(row) {
      if (!row.isChecked) {
        this.tableData.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
      }
      this.templatetitle = ''
      this.get_queryQcGroupItemdetail(row.id, '/query')

    },

    // 详情分页条数
    sizePageSize(e) {
      this.isPagination2.pageSize = e
      this.get_Inspection_standards();
    },
    // 详情分页点击
    currentnumber(e) {
      this.isPagination2.pageNumber = e
      this.get_Inspection_standards();
    },

    // 重置主列表筛选条件
    resetForm() {
      this.queryVo.partTypeId = '',
        this.queryVo.facStandardId = '',
        this.isPagination.pageNumber = 1;
      this.loadData()
    },
    //主列表 一页显示条数  
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.isPagination.pageNumber = 1;
      this.loadData()
    },
    // 主列表 页码
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.loadData()
    },
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e
    },
  }
}
</script>
<style scoped>
  ::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 10px 15px;
}
.jiaobiao {
  position: relative;
}

.count {
  position: absolute;
  top: -13px;
  left: 0;
  background-color: red;
  display: inline-block;
  height: 15px;
  min-width: 18px;
  line-height: 15px;
  text-align: center;
  color: #fff;
  font-size: 11px;
  padding: 0 4px;
}

.header_view {
  flex-wrap: wrap;
  margin: auto;
  padding-bottom: 20px;
}

.header_view>div {
  margin-right: 20px;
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
  /* align-items: center; */
  justify-content: flex-start;
  margin-bottom: 15px;
}

.el-table--mini {
  font-size: 13px;
}

.el-table__empty-text {
  line-height: 200px;
}

.modal_view {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
}

.modal_view>div {
  width: 33%;
  padding-bottom: 14px;
  display: flex;
}
</style>