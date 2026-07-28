<template>
  <div>
    <!-- 搜索栏-->
    <div class=" f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%;">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp" @submit.native.prevent>
          <div class="flex header_view" style="padding-bottom: 0;">
            <div>
              模版名称：
              <el-input style="width: 170px" v-model="queryVo.name" clearable @keyup.enter.native="loadData(1)"
                placeholder="模版名称" size="mini"></el-input>
            </div>
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group">
            <el-button class="btn btn-success" @click="loadData(1)">筛选</el-button>
            <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
              <span class="icon iconfont">&#xe6b1;</span>
            </button>
          </div>
        </div>
      </div>

    </div>
    <div class="main-table">
        <!-- 主页表格 -->
        <div id="page-main" >
          <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
            <div class="fx" style="align-items: baseline;">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>质检点模版</h4>
            </div>
            <div class="fx fx-group">
              <el-button size="small" @click="inspectclick(1)">新增</el-button>
            </div>
          </div>
          <!-- 表格主体-->
          <div class="table-body fx-fill">
            <VTable :isBorder="true" :handleRow="false" isType="checkbox" :columns="columns" 
              height="36vh" :table-data="tableData" @checkbox-change="handleRowClick" @handleRowClick="handleRowClick"
              :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
              @selection-change="handleSelectionChange">
              <template slot="hasDisable" slot-scope="{ row }">
                <el-tag size="small" v-if="row.hasDisable == '0'" type="success" effect="dark">已启用</el-tag>
                <el-tag size="small" v-if="row.hasDisable == '1'" type="warning" effect="dark">已停用</el-tag>
              </template>
              <template slot="defaultTemplate" slot-scope="{ row }">
                <el-tag size="small" v-if="row.defaultTemplate == '1'" type="success" effect="dark">是</el-tag>
                <el-tag size="small" v-else type="warning" effect="dark">否</el-tag>
              </template>
              <template slot="action" slot-scope="scope">
                <el-button type="danger" size="mini" v-if="scope.row.hasDisable == 1"
                  @click.stop="masterlist(scope, 1)">启用</el-button>
                <el-button type="danger" style="background-color: #e6a23c;border: 1px solid #e6a23c;" size="mini"
                  v-if="scope.row.hasDisable == 0" @click.stop="masterlist(scope, 2)">停用</el-button>
                <el-button type="danger" icon="el-icon-view" circle size="mini" @click.stop="masterlist(scope.row, 3)"></el-button>
                <el-button type="danger" icon="el-icon-edit" size="mini" circle @click.stop="masterlist(scope.row, 5)"></el-button>
                <el-button type="danger" icon="el-icon-delete" circle size="mini"
                  @click.stop="masterlist(scope.row, 4)"></el-button>
              </template>
            </VTable>
          </div>
        </div>
        <!-- 质检点模版明细 -->
        <div style="padding-bottom: 40px;width: 98%;margin: auto;">
          <div class="table-header fx-b-c" style="padding: 0px">
            <div class="fx" style="align-items: baseline;">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>质检点模版明细</h4>
            </div>
          </div>
          <div class="" v-loading="loading" element-loading-text="加载中...">
            <el-table :data="material_detail" :border="true" :header-cell-style="tableHeaderColor" height="35vh"
              ref="ELTABLE1" header-row-class-name="table-title" stripe>
              <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
              <el-table-column align="center" label="工序编码" prop="processId" resizable>
                <template slot-scope="{row}">
                  <span v-if="row.processId">{{ row.processId.processId_MomProcessCode || '-' }}</span>
                  <span v-else>-</span>
                </template>
              </el-table-column>
              <el-table-column align="center" label="工序名称" prop="processId" resizable>
                <template slot-scope="{row}">
                  <span v-if="row.processId">{{ row.processId.processId_MomProcessName || '-' }}</span>
                  <span v-else>-</span>
                </template>
              </el-table-column>
              <el-table-column align="center" label="质检点" prop="processId" resizable>
                <template slot-scope="{row}">
                  <div v-if="row.processId">
                    <span v-if="row.processId.processId_MomControlPoint == 0">H</span>
                    <span v-else-if="row.processId.processId_MomControlPoint == 1">W</span>
                    <span v-else>-</span>
                  </div>
                  <!-- <span v-if="row.processId">{{ row.processId.processId_MomControlPoint||'-'}}</span> -->
                </template>
              </el-table-column>
              <el-table-column align="center" label="巡检表单模版" prop="spotQcTemplateId" resizable>
                <template slot-scope="{row}">
                  <span v-if="row.spotQcTemplateId">{{ row.spotQcTemplateId.spotQcTemplateId_name || '-' }}</span>
                </template>
              </el-table-column>
              <el-table-column align="center" label="自检表单模版" prop="selfQcTemplateId" resizable>
                <template slot-scope="{row}">
                  <span v-if="row.selfQcTemplateId">{{ row.selfQcTemplateId.selfQcTemplateId_name || '-' }}</span>
                </template>
              </el-table-column>
              <el-table-column align="center" label="互检表单模版" prop="mutualQcTemplateId" resizable>
                <template slot-scope="{row}">
                  <span v-if="row.mutualQcTemplateId">{{ row.mutualQcTemplateId.mutualQcTemplateId_name || '-' }}</span>
                </template>
              </el-table-column>
              <el-table-column align="center" label="专检表单模版" prop="specialQcTemplateId" resizable>
                <template slot-scope="{row}">
                  <span v-if="row.specialQcTemplateId">{{ row.specialQcTemplateId.specialQcTemplateId_name || '-' }}</span>
                </template>
              </el-table-column>
              <el-table-column align="center" label="首检表单模版" prop="firstQcTemplateId" resizable>
                <template slot-scope="{row}">
                  <span v-if="row.firstQcTemplateId">{{ row.firstQcTemplateId.firstQcTemplateId_name || '-' }}</span>
                </template>
              </el-table-column>
            </el-table>
            <div style="width:100%;padding-top: 10px;display: flex;justify-content: flex-end">
              <el-pagination :total="isPagination2.total" :current-page="isPagination2.pageNumber"
                :page-sizes="isPagination2.pageSizeOptions" :page-size="isPagination2.pageSize" :small="true"
                @size-change="(e) => sizePageSize(e)" @current-change="(e) => currentnumber(e)"
                layout="total, sizes, prev, pager, next" background></el-pagination>
            </div>
          </div>
        </div>
    </div>
    <!-- 新增/修改质检点模板  -->
    <el-dialog :title="templatetitle" :visible.sync="templatepopup" width="90%" top="4vh" :close-on-click-modal="false"
      :before-close="rawmaterialshow_close" center>
      <div :style="{height: tableHeight,overflow: 'auto'}">
        <div class="flex" style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;">
          <div class="flex Datatemplate" style="border-top: none;border-bottom: none;margin-bottom: 0;">
            <div>质检点模版名称：<span style="color:red">*</span>
              <el-input style="width: 200px" :disabled="templatetitle == '查看质检点模版'" v-model="templatedata.qcTemplateName"
                clearable placeholder="模版名称" size="mini"></el-input>
            </div>
            <div>标准工序模版：<span style="color:red">*</span>
              <el-select style="width: 200px" filterable :disabled="templatetitle == '查看质检点模版' || templatetitle == '修改质检点模版'"
                v-model="templatedata.TemplateType" @change="TemplateTypeclick" size="mini" placeholder="标准工序模版">
                <el-option v-for="item in StandardprocessData" :key="item.value" :label="item.label"
                  :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div>模板备注：
              <el-input style="width: 200px" :disabled="templatetitle == '查看质检点模版'" v-model="templatedata.remark"
                clearable placeholder="模板备注" size="mini"></el-input>
            </div>
            <div>是否默认：
              <el-switch v-model="templatedata.defaultTemplate" :disabled="templatetitle == '查看质检点模版'"></el-switch>
            </div>
          </div>
        </div>
        <!-- 质检点配置 -->
        <div>
          <div class="flex"
            style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
            <div class="flex Datatemplate" style="padding-top: 10px">
              <div style="font-size: 16px;font-weight: 600;">质检点配置</div>
              <div class="flex" style="align-items: center;" v-if="templatedata.TemplateType">
                质检点位：
                <el-select style="width: 170px" v-model="Qualityinspection" @change="Qualityinspectionpoints"
                  size="mini" placeholder="质检点位">
                  <el-option label="全部工序" :value="1"></el-option>
                  <el-option label="专检工序" :value="2"></el-option>
                  <el-option label="普通工序" :value="3"></el-option>
                </el-select>
              </div>
            </div>
          </div>
          <div v-loading="loading2" element-loading-text="加载中...">
            <!-- @row-click="singleElection" -->
            <el-table :data="formtemplates_data" :header-cell-style="tableHeaderColor" highlight-current-row border
              height="300px" :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
              <el-table-column align="center" type="index" label="序号" width="50">
              </el-table-column>
              <el-table-column align="center" width="100" prop="dataStatus" label="同步状态">
                <template slot-scope="{row}">
                  <span v-if="row.dataStatus == 1">新增</span>
                  <span v-else-if="row.dataStatus == 2">已删除</span>
                  <span v-else-if="row.dataStatus == 3">未变化</span>
                  <span v-else>-</span>
                </template>
              </el-table-column>
              <el-table-column align="center" show-overflow-tooltip prop="processCode" label="工序编码" width="110">
              </el-table-column>
              <el-table-column align="center" show-overflow-tooltip prop="processName" label="工序名称" width="120">
              </el-table-column>
              <el-table-column align="center" prop="momqualitypoint" label="质检点" width="70">
                <template slot-scope="{row}">
                  <span v-if="row.momqualitypoint == 0">H</span>
                  <span v-else-if="row.momqualitypoint == 1">W</span>
                  <span v-else>-</span>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="spotQcTemplateId" label="抽检模版">
                <template slot-scope="scope">
                  <div class="flex" style="align-items: center;">
                    <el-select style="width: 85%;" :disabled="templatetitle == '查看质检点模版'"
                      v-model="scope.row.spotQcTemplateId" filterable
                      @change="Inspectionstandardsclick($event, scope.$index)" clearable size="mini" placeholder="抽检模版">
                      <el-option v-for="item in Inspectionstandards" :key="item.value" :label="item.label"
                        :value="item.value">
                      </el-option>
                    </el-select>
                    <div class="eliconview" v-if="scope.row.spotQcTemplateId"
                      @click="viewclick(scope.row.spotQcTemplateId)">
                      <i class="el-icon-view"></i>
                    </div>
                  </div>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="specialQcTemplateId" label="专检模版">
                <template slot-scope="scope">
                  <div class="flex" style="align-items: center;">
                    <el-select style="width: 85%;" :disabled="templatetitle == '查看质检点模版'"
                      v-model="scope.row.specialQcTemplateId" filterable
                      @change="Inspectionstandardsclick($event, scope.$index)" clearable size="mini" placeholder="专检模版">
                      <el-option v-for="item in Inspectionstandards" :key="item.value" :label="item.label"
                        :value="item.value">
                      </el-option>
                    </el-select>
                    <div class="eliconview" v-if="scope.row.specialQcTemplateId"
                      @click="viewclick(scope.row.specialQcTemplateId)">
                      <i class="el-icon-view"></i>
                    </div>
                  </div>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="selfQcTemplateId" label="自检模版">
                <template slot-scope="scope">
                  <div class="flex" style="align-items: center;">
                    <el-select style="width: 85%;" :disabled="templatetitle == '查看质检点模版'"
                      v-model="scope.row.selfQcTemplateId" filterable
                      @change="Inspectionstandardsclick($event, scope.$index)" clearable size="mini" placeholder="自检模版">
                      <el-option v-for="item in Inspectionstandards" :key="item.value" :label="item.label"
                        :value="item.value">
                      </el-option>
                    </el-select>
                    <div class="eliconview" v-if="scope.row.selfQcTemplateId"
                      @click="viewclick(scope.row.selfQcTemplateId)">
                      <i class="el-icon-view"></i>
                    </div>
                  </div>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="mutualQcTemplateId" label="互检模版">
                <template slot-scope="scope">
                  <div class="flex" style="align-items: center;">
                    <el-select style="width: 85%;" :disabled="templatetitle == '查看质检点模版'"
                      v-model="scope.row.mutualQcTemplateId" filterable
                      @change="Inspectionstandardsclick($event, scope.$index)" clearable size="mini" placeholder="互检模版">
                      <el-option v-for="item in Inspectionstandards" :key="item.value" :label="item.label"
                        :value="item.value">
                      </el-option>
                    </el-select>
                    <div class="eliconview" v-if="scope.row.mutualQcTemplateId"
                      @click="viewclick(scope.row.mutualQcTemplateId)">
                      <i class="el-icon-view"></i>
                    </div>
                  </div>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="firstQcTemplateId" label="首检模版">
                <template slot-scope="scope">
                  <div class="flex" style="align-items: center;">
                    <el-select style="width: 85%;" :disabled="templatetitle == '查看质检点模版'"
                      v-model="scope.row.firstQcTemplateId" filterable
                      @change="Inspectionstandardsclick($event, scope.$index)" clearable size="mini" placeholder="首检模版">
                      <el-option v-for="item in Inspectionstandards" :key="item.value" :label="item.label"
                        :value="item.value">
                      </el-option>
                    </el-select>
                    <div class="eliconview" v-if="scope.row.firstQcTemplateId"
                      @click="viewclick(scope.row.firstQcTemplateId)">
                      <i class="el-icon-view"></i>
                    </div>
                  </div>
                </template>
              </el-table-column>
              <el-table-column align="center" width="90" prop="" label="操作">
                <template slot-scope="scope">
                  <el-button type="primary" size="mini" :disabled="templatetitle == '查看质检点模版'"
                    style="background-color: red;border: 1px solid red;"
                    @click="formtemplates_del(scope)">删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </div>
        <!-- 质检项目查看 -->
        <div>
          <div class="flex"
            style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
            <div class="bujian_header flex"
              style="border-top: none;border-bottom: none;margin-bottom: 0;align-items: center;">
              <div style="font-size: 16px;font-weight: 600;">质检项目查看</div>
              <div class="flex" style="align-items: center;" v-if="tslxListid">
                检验标准：
                <el-select style="width: 170px" v-model="tslxListid" @change="tslxListclick" size="mini"
                  placeholder="检验标准">
                  <el-option v-for="item in tslxList" :key="item.value" :label="item.label" :value="item.value">
                  </el-option>
                </el-select>
              </div>
            </div>
            <div>
              <!-- <el-button v-if="templatetitle!='查看质检点模版'" size="small" size="small" @click="AddItem" >新增项次</el-button> -->
            </div>
          </div>
          <!-- 表格主体 -->
          <div>
            <div v-loading="loading" element-loading-text="加载中...">
              <el-table ref="multipleTables" :data="Quality_inspection_itemsdata" :header-cell-style="tableHeaderColor"
                border height="300px" :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column align="center" type="index" label="序号" width="50">
                </el-table-column>
                <el-table-column align="center" prop="qcItem" label="项目分组">
                  <template slot-scope="{row}">
                    <span v-if="row.qcItem">{{ row.qcItem.groupName }}</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="qcItem" label="质检项目">
                  <template slot-scope="{row}">
                    <span v-if="row.qcItem">{{ row.qcItem.name }}</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="qcItem" label="项次qc类型">
                  <template slot-scope="{row}">
                    <div v-if="row.qcItem">
                      <span v-if="row.qcItem.qcType == 1">定性</span>
                      <span v-if="row.qcItem.qcType == 2">定量</span>
                      <span v-if="row.qcItem.qcType == 3">自定义</span>
                      <span v-if="row.qcItem.qcType == null">-</span>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="qcItem" label="项次控件类型">
                  <template slot-scope="{row}">
                    <div v-if="row.qcItem">
                      <span v-if="row.qcItem.performType == 1">字符串输入框</span>
                      <span v-if="row.qcItem.performType == 2">数字输入框</span>
                      <span v-if="row.qcItem.performType == 3">单选框</span>
                      <span v-if="row.qcItem.performType == 4">多选框</span>
                      <span v-if="row.qcItem.performType == 5">文件上传</span>
                      <span v-if="row.qcItem.performType == null">暂无类型</span>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="resultSetsNum" label="结果组数">
                  <template slot-scope="scope">
                    <span>{{ scope.row.resultSetsNum || '-' }}</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="qcItem" label="技术要求">
                  <template slot-scope="{row}">
                    <span v-if="row.qcItem">{{ row.qcItem.technicalFile || '-' }}</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="qcItem" label="控件值">
                  <template slot-scope="{row}">
                    <span v-if="row.qcItem">{{ row.qcItem.itemValue || '-' }}</span>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
        </div>
      </div>
      <span slot="footer">
        <el-button type="primary" size="small" :disabled="disabled" @click="rawmaterialshow_close">取 消</el-button>
        <el-button type="primary" :disabled="disabled" size="small"
          @click="rawmaterialshow_save">{{ templatetitle == '查看质检点模版' ? '确 定' : '保 存' }}</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import modals from '@/components/modal/modal.vue';
import util from '@/utils/utils.js';
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: 'HomeView',
  components: {
    modals, VTable,
  },
  data() {
    return {
      Qualityinspection: 1,   //质检点位默认值
      StandardprocessData: [],   //标准工序下拉数据
      handleRowClickdata: {},   //主列表行点击数据
      updatedata: {},   //当前行的数据
      templateSelectionform: {},
      qcStandardName: [],
      id: '',   //修改的ID
      selection: [],   //检验标准列表默认选中的数据
      templateSelectionindex: '0',   //检验标准下标 项次根据index根据显示对应的二维数组
      qcFormTemplateId: '',  //主表模版ID
      defaultexpandedkeys: [],    //设置已有项次回显数组
      defaultcheckedkeys: [],
      checkList: [],  //弹窗点击表单项次选中的数据
      Inspectionstandards: [],   //模版下拉数据
      formtemplates_data: [], //表单模版数据
      formtemplates_data1: [],
      Quality_inspection_itemsdata: [], //质检项目查看
      // 新增修改质检点模版弹窗 参数
      templatedata: {
        remark: '',   //备注
        defaultTemplate: 0,
        TemplateType: '',  //标准工序模版
        qcTemplateName: '',   //模版名称
      },
      templatepopup: false,   //新增修改质检点模版弹窗 
      templatetitle: '',      //弹窗标题
      // 主列表筛选条件
      queryVo: {
        name: '',   //模版名称
      },
      tableData: [],   //主列表数据
      selectData: [],   //主列表选中的数据
      tslxList: [],   //检验标准数据
      tslxListdata: [],
      tslxListid: '',   //检验标准选择的id
      columns: [

        {
          label: "标准工序模版",
          align: "center",
          prop: "processTemplateName",
        },

        {
          label: "质检点模板名称",
          prop: "name",
          align: "center",
        },
        {
          label: "备注",
          prop: "remark",
          align: "center",
        },
        {
          label: "新增日期",
          prop: "version",
          align: "center",
        },
        {
          label: "状态",
          align: "center",
          width: '100',
          slot: "hasDisable",
        },
        {
          label: "是否默认",
          align: "center",
          width: '100',
          slot: "defaultTemplate",
        },
        {
          label: "操作",
          slot: "action",
          width: "200px",
          align: "center",
        },
      ],
      material_detail: [],   //检验标准明细
      rawmaterialshow: false,   //新增/修改模版弹窗

      disabled: false,   //按钮禁用
      loading: false,
      loading2: false,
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
          this.tableHeight = window.innerHeight - 220+'px'
        })()
   }
  },
  created() {
     this.tableHeight = window.innerHeight - 220+'px'
    this.loadData();   //获取主页面数据
  },
  methods: {
    // 删除数据
    formtemplates_del(scope) {
      this.$confirm('确定要删除当前数据吗?', '温馨提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.formtemplates_data.splice(scope.$index, 1)
      }).catch(() => {

      });

    },

    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 检验标准选择 事件
    tslxListclick(e) {
      // 优化：直接找到对应项并赋值，无需遍历全部
      const found = this.tslxListdata.find(item => e == item.id)
      this.Quality_inspection_itemsdata = found ? found.qcItems : []
    },
    // 点击质检点位选择事件
    Qualityinspectionpoints(e) {
      if (e == 1) {
        this.formtemplates_data = this.formtemplates_data1
      } else {
        let arr = []
        this.formtemplates_data1.forEach(item => {
          if (e == 2) {
            if (item.momqualitypoint == 0 || item.momqualitypoint == 1) {
              arr.push(item)
            }
          }
          if (e == 3) {
            if (!item.momqualitypoint) {
              arr.push(item)
            }
          }
        })
        this.formtemplates_data = arr
      }

    },
    // 点击查看模版数据
    viewclick(e) {
      this.get_viewclick(e)
    },
    get_viewclick(e) {
      this.loading = true
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcFormTempldateById/" + e).then((res) => {
        this.loading = false
        if (res.status == 200) {
          // 优化：使用 map 映射代替 forEach，提升可读性和效率
          let arr = res.data.qcStandardMains.map(item => ({
            value: item.id,
            label: item.qcStandardNames
          }))
          this.tslxList = arr
          this.tslxListdata = res.data.qcStandardMains
          if (arr.length > 0) {
            this.tslxListid = arr[0].value
            let arrdata = []
            res.data.qcStandardMains.forEach(item => {
              if (arr[0].value == item.id) {
                arrdata = item.qcItems
              }
            })
            this.Quality_inspection_itemsdata = arrdata
          }
        }
      });
    },
    // 根据选择模版的id 请求质检项目数据
    Inspectionstandardsclick(e, index) {

    },
    // 主列表操作按钮 1启用 2禁用 3查看 4删除 5修改
    masterlist(scope, type) {
      if (type == 1 || type == 2) {
        this.$confirm('确定操作质检点模版名称为[' + scope.row.name + ']的数据吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
           let loadingInstance = this.$Loading.service();
          this.$http.put("/api/dgmompt/dgmomgl/v1.0/qcpointtemplatepage_frm", {
            "dataChange": [{
              ChangeType: 'Modify',
              ChangeInfo: {
                DataId: scope.row.id,
                hasDisable: scope.row.hasDisable == '0' ? '1' : '0'
              }
            }]
          }).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
              this.$message.success({ message: '操作成功!' });
              this.tableData.forEach((item, index) => {
                if (scope.row.id == item.id) {
                  this.tableData[index].hasDisable = scope.row.hasDisable == '0' ? '1' : '0'
                }
              })
            }
          });
        }).catch(() => {

        });
      } else if (type == 3) {
        this.templatetitle = '查看质检点模版'
        this.templatedata.defaultTemplate = scope.defaultTemplate == 1 ? true : false
        this.updatedata = scope
        this.get_queryQcGroupItemdetail(scope.id)
        this.templatepopup = true
      } else if (type == 4) {
        this.$confirm('确定删除质检点模版名称为[' + scope.name + ']的数据吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
           let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcpointtemplatepage_frm/batchdeleteandsave", {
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
        this.updatedata = scope
        this.templatedata.defaultTemplate = scope.defaultTemplate == 1 ? true : false
        this.templatetitle = '修改质检点模版'
        this.get_queryQcGroupItemdetail(scope.id)
        this.templatepopup = true
      }
    },
    // 获取质检点配置数据
    get_Quality_inspection_data() {
      this.loading2 = true
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/modifyProcessData/" + this.templatedata.TemplateType).then((res) => {
        this.loading2 = false
        if (res.data.status == 200) {
          let arrlist = res.data.data.processDetails
          if (this.templatetitle == '新增质检点模版') {
            arrlist.forEach(item => {
              item.processId = item.momprocessid
              item.processCode = item.momprocesscode
              item.processName = item.momprocessname
              item.qcPointType = item.momqualitypoint
              item.spotQcTemplateId = '',   //抽检质检表单id
                item.specialQcTemplateId = '',   //专检质检表单id
                item.selfQcTemplateId = '',   //自检质检表单id
                item.firstQcTemplateId = '',   //首检质检表单id
                item.mutualQcTemplateId = ''   //互检质检表单id
            })
          }
          this.formtemplates_data = arrlist
          this.formtemplates_data1 = arrlist
        } else {
          this.$message.success({ message: res.data.info });
        }
      });
    },
    // 新增修改质检点模版弹窗选择标准工序模版
    TemplateTypeclick() {
      this.get_Quality_inspection_data()
      this.get_modal_data()
    },
    // 获取表单模版详情数据
    get_queryQcGroupItemdetail(id) {
       let loadingInstance = this.$Loading.service();
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/qc/qcPointTemplate/" + id).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.templatedata.remark = res.data.remark,       //备注
            this.templatedata.TemplateType = res.data.processTemplateId,  //标准工序模版id
            this.templatedata.qcTemplateName = res.data.name      //模版名称
          res.data.qcPointTemplateDetail.forEach(item => {
            item.processCode = item.processCode
            item.processName = item.processName
            item.momqualitypoint = item.qcPointType
          })
          this.formtemplates_data = res.data.qcPointTemplateDetail
          this.formtemplates_data1 = res.data.qcPointTemplateDetail
          this.get_Inspectionstandards()
          this.get_modal_data()
        }
      });
    },
    // 获取弹窗模版下拉数据
    get_modal_data() {
      let data = {
        datalist: [
          // {name:'performType',value:1}
        ],
        IsUsePagination: false,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        if (res.status == 200) {
          if (res.status == 200) {
            let arr = []
            res.data.returnValue.result.forEach(item => {
              arr.push({
                value: item.id,
                label: item.name
              })
            })
            this.Inspectionstandards = arr
          }
        }
      });
    },
    // 获取弹窗标准工序模版下拉数据
    get_Inspectionstandards() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/getProcessListData", {
        currentPage: 1,
        pageSize: 2000,
        process: {}
      }).then((res) => {
        if (res.status == 200) {
          if (res.data.status == 200) {
            // 优化：直接赋值、使用map生成新数组，减少冗余判断和循环
            this.StandardprocessData = Array.isArray(res.data.data) ? res.data.data.map(item => ({
                  value: item.id,
                  label: item.momprocesstemplatename
                })) : [];
          }
        }
      });
    },
    // 获取通过主表ID，查询查询明细数据
    get_Inspection_standards() {
      let data = {
        datalist: [{ name: 'qcPointTemplateId', value: this.qcFormTemplateId, Compare: 0 }],
        IsUsePagination: true,
        pageNumber: this.isPagination2.pageNumber,
        pageSize: this.isPagination2.pageSize,
      }
      this.loading = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qctemplatedetailpage_frm/extension/filter", this.$axiosdata(data)).then((res) => {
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
      if (e == 1) {
        this.isPagination.pageNumber = 1
      }
      this.queryVo = util.funtrim(this.queryVo);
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
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcpointtemplatepage_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.tableData = res.data.returnValue.result;
          this.material_detail = []
          this.isPagination.total = res.data.returnValue.pagination.totalCount
        } else {
          this.isPagination.total =0
          this.tableData = [];
        }
      });
    },

    // 检验标准按钮操作 1新增 
    inspectclick(e) {
      if (e == 1) {
        this.templatedata.defaultTemplate = false
        this.get_Inspectionstandards();
        this.templatetitle = '新增质检点模版'
        this.templatepopup = true
      }
    },
    // 质检模版新增/修改弹窗关闭事件  
    rawmaterialshow_close() {
      this.Qualityinspection = 1
      this.updatedata = {},//修改  查看赋值的数据
        this.StandardprocessData = [],   //标准工序模版
        this.formtemplates_data = [],    //质检点配置 
        this.tslxList = [],  //质检项目查看
        this.Quality_inspection_itemsdata = [],  //质检项目查看
        this.templatedata=util.resetForm(this.templatedata),
      this.tslxListid = '',//检验标准的id
        this.templatepopup = false
    },

    // 质检模版新增/修改弹窗确定按钮 
    rawmaterialshow_save(e) {
      if (this.templatetitle == '查看质检点模版') {
        this.rawmaterialshow_close()
        return
      }
      // 标准工序模版
      if (!this.templatedata.qcTemplateName) {
        this.$notify.error({ title: '错误', message: '请输入模版名称' }); return
      }
      if (!this.templatedata.TemplateType) {
        this.$notify.error({ title: '错误', message: '请选择标准工序模版' }); return
      }
      if (this.formtemplates_data.length == 0) {
        this.$notify.error({ title: '错误', message: '暂无可保存的数据！' }); return
      }
      this.templatedata = util.funtrim(this.templatedata);
      let [qcPointTemplateDetail, processTemplateName] = [[], '']
      this.StandardprocessData.forEach(item => {
        if (this.templatedata.TemplateType == item.value) {
          processTemplateName = item.label
        }
      })
      this.formtemplates_data.forEach(item => {
        qcPointTemplateDetail.push({
          id: this.templatetitle == "修改质检点模版" ? item.id : '',
          processId: item.processId,   //标准工序模板绑定的工序ID
          processCode: item.processCode,  //标准工序编码
          processName: item.processName,  //标准工序名称
          qcPointType: item.qcPointType,  //质检点
          spotQcTemplateId: item.spotQcTemplateId,  //抽检质检表单id
          specialQcTemplateId: item.specialQcTemplateId,  //专检质检表单id
          selfQcTemplateId: item.selfQcTemplateId,   //自检质检表单id
          firstQcTemplateId: item.firstQcTemplateId,  //首检质检表单id
          mutualQcTemplateId: item.mutualQcTemplateId,   //互检质检表单id
        })
      })

      let datas = {
        id: this.updatedata.id || '',    //新增id值为空,编辑id必传值
        defaultTemplate: this.templatedata.defaultTemplate == true ? 1 : 0,  //是否默认0否 1是
        name: this.templatedata.qcTemplateName,  //模板名称
        processTemplateId: this.templatedata.TemplateType, //标准工序模板ID
        processTemplateName: processTemplateName,   //标准工序模板名称
        remark: this.templatedata.remark,   //备注
        qcPointTemplateDetail: qcPointTemplateDetail
      }
       let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qc/qcPointTemplate/upsertQcPointTempldate", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status != 500) {
          this.rawmaterialshow_close()
          this.loadData()
          this.$notify.success({
            title: '成功',
            message: '保存成功！'
          });
        }
      });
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
      this.handleRowClickdata = row
      this.qcFormTemplateId = row.id
      this.Datatemplate_datalist = []
      this.material_detail = []
      this.isPagination2.pageNumber = 1
      this.get_Inspection_standards()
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
      this.queryVo.name = '',
      this.loadData(1)
    },
    //主列表 一页显示条数  
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.loadData(1)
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
  padding: 15px;
}
.Datatemplate {
  padding-bottom: 10px
}

.Datatemplate>div {
  padding-right: 20px
}

/* switch 开关样式 */
::v-deep .el-switch.is-checked .el-switch__core {
  background-color: var(--color) !important;
  border: 1px solid var(--color) !important;
}

.eliconview {
  font-size: 18px;
  width: 30px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  height: 100%;
}

.header_view {
  align-items: center;
  margin: auto;
  padding-bottom: 0;
}

.header_view>div {
  margin-right: 20px;
  margin-bottom: 15px;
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