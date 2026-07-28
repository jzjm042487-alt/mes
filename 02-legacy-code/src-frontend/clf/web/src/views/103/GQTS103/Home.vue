<template>
  <div>
    <!-- 搜索栏-->
    <div class=" f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%;">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              产线选择：
              <el-select style="width: 180px" v-model="lineid" clearable @change="lineidchange" size="mini"
                placeholder="产线">
                <el-option v-for="item in tslxList" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <!-- 103  工号 部件图号  零件图号 -->
            <div>
              工号：<span style="color:red">*</span>
              <el-input style="width: 130px" v-model="queryVo.jobNumber" clearable
                @keyup.enter.native="search_change(1)" placeholder="工号" size="mini"></el-input>
            </div>
            <div>
              部件图号：<span style="color:red">*</span>
              <el-input style="width: 130px" v-model="queryVo.partDrawingNumber" clearable
                @keyup.enter.native="search_change(1)" placeholder="部件图号" size="mini"></el-input>
            </div>
            <div>
              管圈条码：
              <el-input style="width: 130px" v-model="queryVo.allCode" clearable @keyup.enter.native="search_change(1)"
                placeholder="管圈条码" size="mini"></el-input>
            </div>
            <div>
              是否探伤：
              <el-select style="width: 100px" v-model="queryVo.hasFlawDetection" @change="search_change(1)" clearable
                size="mini" placeholder="是否探伤">
                <el-option label="否" value="0"> </el-option>
                <el-option label="是" value="1"> </el-option>
              </el-select>
            </div>
            <div>
              是否合格：
              <el-select style="width: 100px" v-model="queryVo.qualified" @change="search_change(1)" clearable
                size="mini" placeholder="是否合格">
                <el-option label="合格" value="0"></el-option>
                <el-option label="不合格" value="1"></el-option>
              </el-select>
            </div>
            <!-- <div>
              焊口总数：
              <el-input style="width: 100px" v-model="queryVo.weldsTotal" clearable
                @keyup.enter.native="search_change(1)" placeholder="焊口总数" size="mini"></el-input>
            </div> -->
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center;">
            <el-button size="small" @click="search_change(1)">筛选</el-button>
            <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
              <span class="icon iconfont">&#xe6b1;</span>
            </button>
          </div>
        </div>
      </div>
    </div>
    <!-- 主页表格 -->
    <div class="main-table">
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>探伤记录-103</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="mini" :disabled="selectData.length == 0" @click="inspectclick(1)">探伤</el-button>
          <el-button size="mini" :disabled="selectData.length == 0" @click="inspectclick(2)">查看</el-button>
          <el-button size="mini" :disabled="selectData.length == 0" @click="inspectclick(3)">返修</el-button>
        </div>
      </div>
      <!-- 表格主体    :isPagination="isPagination"-->
      <div class="table-body fx-fill">
        <VTable :isBorder="true" :handleRow="true" isType="checkbox" :Singlerow="true" :columns="columns" ref="multipleTable" :height="tableHeight" :table-data="tableData"
          @checkbox-change="handleRowClick" @handleRowClick="handleRowClick" :isPagination="isPagination"
          @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange">
          <template slot="taskStatus" slot-scope="{ row }">
            <span v-if="row.taskStatus == '0'">待报检</span>
            <span v-if="row.taskStatus == '1'">已报检</span>
            <span v-if="row.taskStatus == '2'">已派工</span>
            <span v-if="row.taskStatus == '3'">录入已完工</span>
            <span v-if="row.taskStatus == '4'">评片已完</span>
          </template>
          <template slot="hasFlawDetection" slot-scope="{ row }">
            <el-tag type="danger" size="small" v-if="row.hasFlawDetection == 0 || row.hasFlawDetection == null" effect="dark">否</el-tag>
            <el-tag type="success" size="small" v-if="row.hasFlawDetection == 1" effect="dark">是</el-tag>
          </template>
          <template slot="qualified" slot-scope="{ row }">
            <el-tag type="success" size="small" v-if="row.qualified == 0" effect="dark">合格</el-tag>
            <el-tag type="danger" size="small" v-if="row.qualified == 1" effect="dark">不合格</el-tag>
          </template>
          <template slot="generateQcReport" slot-scope="{ row }">
            <span v-if="row.generateQcReport == 0 || row.generateQcReport == null">未生成</span>
            <span v-else-if="row.generateQcReport == 1">已生成</span>
            <span v-else>-</span>
          </template>
          <!-- 报检日期 -->
          <template slot="declarantTime" slot-scope="{ row }">
            <span>{{
              row.declarantTime ? row.declarantTime.substring(0, 10) : "-"
            }}</span>
          </template>
          <!-- 派工日期 -->
          <template slot="dispatchTime" slot-scope="{ row }">
            <span>{{
              row.dispatchTime ? row.dispatchTime.substring(0, 10) : "-"
            }}</span>
          </template>

        </VTable>
      </div>
    </div>
    <!-- 探伤执行 20240509  200N1115AMX-->
    <modals ref="modalrenwu" :button_show="button_show" :modal_title="resulttitle" :disabled="disabled" save_title="提交"
      @cancellation="cancellation_renwu" @save="save_change" top="4vh" modal_width="95%">
      <el-form size="small" label-width="80px">
        <div style="width: 100%;margin: auto;height:70vh;overflow: auto;">
          <div class="flex" style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;">
            <div class="flex header_view">
              <div style="font-size: 16px;font-weight: 600;">基础信息</div>
              <div>
                <span>产线：</span>
                <el-select style="width: 180px" v-model="lineid" disabled clearable size="mini" placeholder="产线">
                  <el-option v-for="item in tslxList" :key="item.value" :label="item.label" :value="item.value">
                  </el-option>
                </el-select>
              </div>
              <div><span>工号：</span>{{ handleRowClickdata.jobNumber || '-' }}</div>
              <div><span>部件图号：</span>{{ handleRowClickdata.partDrawingNumber || '-' }}</div>
              <div><span>零件图号：</span>{{ handleRowClickdata.componentDrawingNumber || '-' }}</div>
              <div><span>是否探伤：</span>{{ handleRowClickdata.hasFlawDetection == 1 ? '是' : '否' }}</div>
              <div><span>是否合格：</span>{{ handleRowClickdata.qualified == 0 ? '合格' : '不合格' }}</div>
              <div><span>管圈条码：</span>{{ handleRowClickdata.allCode || '-' }}</div>
              <div><span>焊口总数：</span>{{ handleRowClickdata.weldsTotal || '-' }}</div>
            </div>
          </div>
          <!-- 评片录入 -->
          <div class="flex"
            style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
            <div class="bujian_headers" style="border-top: none;border-bottom: none;margin-bottom: 0;">
              <div style="font-size: 16px;font-weight: 600;padding-right: 20px;">评片录入</div>
            </div>
            <div class="flex">
              <!-- <el-button type="danger" size="mini" :disabled="resulttitle=='探伤执行查看'" @click.stop="submit_change(2)">评片提交</el-button> -->
            </div>
          </div>
          <div>
            <div>
              <el-table :data="FilmreviewData" ref="PieceDetailss" height="35vh" :header-cell-style="tableHeaderColor"
                highlight-current-row tooltip-effect="dark" border
                :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column align="center" type="index" label="序号" width="50">
                </el-table-column>
                <el-table-column align="center" prop="WELD_JOINT_TYPE" label="焊口类型">
                </el-table-column>
                <el-table-column align="center" prop="MRL_RAW" label="材质组合">
                </el-table-column>
                <el-table-column align="center" prop="MRL_SPEC" label="规格组合">
                </el-table-column>
                <el-table-column align="center" prop="PHOTO_NUMBER" label="片位号">
                </el-table-column>
                <el-table-column align="center" prop="CREATE_NAME" label="焊工">
                </el-table-column>
                <el-table-column align="center" label="是否合格">
                  <template slot-scope="{row}">
                    <el-select style="width: 130px" :disabled="resulttitle == '探伤执行查看'" v-model="row.QUALIFIED"
                      size="mini" placeholder="是否合格">
                      <el-option label="合格" value="0"> </el-option>
                      <el-option label="不合格" value="1"> </el-option>
                    </el-select>
                  </template>
                </el-table-column>
                <el-table-column align="center" label="缺陷类型">
                  <template slot-scope="{row}">
                    <el-select style="width: 130px" :disabled="resulttitle == '探伤执行查看' || row.QUALIFIED == 0"
                      v-model="row.WELDED_JUNCTION" size="mini" placeholder="缺陷类型">
                      <el-option v-for="item in defectdata" :key="item.id" :label="item.defectType" :value="item.id">
                      </el-option>
                    </el-select>

                  </template>
                </el-table-column>

              </el-table>
            </div>
          </div>
          <!-- 人员选择 -->
          <div class="flex" v-if="resulttitle == '探伤执行'" style="width: 100%;border-bottom: 1px solid #cfcdcd;">
            <div class="bujian_headers"
              style="border-top: none;border-bottom: none;margin-bottom: 0;align-items: center">
              <div style="font-size: 16px;font-weight: 600;padding-right: 20px;">人员确认</div>
              <span>人员选择：</span><span style="color:red">*</span>
              <el-select style="width: 500px" :disabled="resulttitle == '探伤执行查看'" v-model="personnelselection" multiple
                filterable clearable size="mini" placeholder="请选择">
                <el-option v-for="item in personnelList" :key="item.id" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
          </div>
          <!-- 表单填写 -->
          <div class="flex" v-if="Datatemplate_data2.length == 0"
            style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
            <div class="bujian_headers"
              style="border-top: none;border-bottom: none;margin-bottom: 0;align-items: center;">
              <div style="font-size: 16px;font-weight: 600;padding-right: 20px;">表单填写</div>
              <span v-if="resulttitle == '探伤执行'">数据模版：</span><span style="color:red" v-if="resulttitle == '探伤执行'">*</span>
              <el-select v-if="resulttitle == '探伤执行'" style="width: 500px" :disabled="resulttitle == '探伤执行查看'"
                @change="formtemplatesList_click" filterable v-model="formtemplatesListdata" size="mini"
                placeholder="表单模版">
                <el-option v-for="item in formtemplatesList" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div class="flex">
              <!-- <el-button type="danger" size="mini" :disabled="resulttitle=='探伤执行查看'" @click.stop="submit_change(1)">表单提交</el-button> -->
            </div>
          </div>
          <div v-loading="loading" element-loading-text="加载中..." v-if="resulttitle == '探伤执行'">
            <el-table :data="Datatemplate_data" highlight-current-row height="40vh" border
              :header-cell-style="tableHeaderColor" :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
              <el-table-column align="center" type="index" label="序号" width="50">
              </el-table-column>
              <el-table-column align="center" prop="groupName" label="项次分组">
              </el-table-column>
              <el-table-column align="center" prop="name" label="项次名称">
              </el-table-column>
              <el-table-column align="center" prop="qcType" label="项次分类">
                <template slot-scope="{row}">
                  <span v-if="row.qcType == 1">定性</span>
                  <span v-if="row.qcType == 2">定量</span>
                  <span v-if="row.qcType == 3">自定义</span>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="Inspectionstandards" label="控件类型">
                <template slot-scope="{row}">
                  <!-- (1:字符串输入框,2:数字输入框,3:单选框,4:多选框,5:文件上传) -->
                  <span v-if="row.moduleType == 1">字符串输入框</span>
                  <span v-if="row.moduleType == 2">数字输入框</span>
                  <span v-if="row.moduleType == 3">单选框</span>
                  <span v-if="row.moduleType == 4">多选框</span>
                  <span v-if="row.moduleType == 5">文件上传</span>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="itemValue2" label="控件值">
              </el-table-column>
              <el-table-column align="center" prop="technicalFile" label="技术要求">
                <template slot-scope="{row}">
                  <span>{{ row.technicalFile || '-' }}</span>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="precisionNum" label="精度(小数位数)">
                <template slot-scope="{row}">
                  <div v-if="row.moduleType == 2">
                    <el-input style="width:80px;margin-right:10px" maxlength="1" size="mini" type="text"
                      v-model="row.precisionNum" placeholder="请输入"></el-input>
                  </div>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="notes" width="270" label="默认值">
                <template slot-scope="scope">
                  <!-- 文本输入框 -->
                  <div v-if="scope.row.qcType == 3 && scope.row.moduleType == 1">
                    <el-input style="width:80px;margin-right:10px" size="mini" type="text"
                      v-for="(item, index) in scope.row.resultSetsNum" :key="index" v-model="item.value"
                      placeholder="请输入"></el-input>
                  </div>
                  <div v-if="scope.row.qcType == 2 && scope.row.moduleType == 1">
                    <el-input style="width:80px;margin-right:10px" size="mini" type="text"
                      v-for="(item, index) in scope.row.resultSetsNum" :key="index" v-model="item.value"
                      placeholder="请输入"></el-input>
                  </div>
                  <!-- 数字输入框 没有小数点 -->
                  <div v-if="scope.row.qcType == 3 && scope.row.moduleType == 2">
                    <el-input style="width:80px;margin-right:10px" v-for="(item, index) in scope.row.resultSetsNum"
                      :key="index" oninput="value=value.replace(/[^0-9]/g,'')" v-model="item.value"
                      placeholder="请输入"></el-input>
                  </div>
                  <!-- 数字输入框 有数点 -->
                  <div v-if="scope.row.qcType == 2 && scope.row.moduleType == 2">
                    <el-input style="width:80px;margin-right:10px" v-for="(item, index) in scope.row.resultSetsNum"
                      :key="index" type="number" v-model="item.value" placeholder="请输入"></el-input>
                  </div>
                  <!-- 单选按钮 -->
                  <div v-if="scope.row.moduleType == 3 && scope.row.itemValue.length > 0">
                    <el-radio v-model="scope.row.defaultValue" size="mini" :label="item"
                      v-for="(item, index) in scope.row.itemValue" :key="index"></el-radio>
                  </div>
                  <!-- 多选按钮 -->
                  <div v-if="scope.row.moduleType == 4 && scope.row.itemValue.length > 0">
                    <el-checkbox-group v-model="scope.row.defaultValue">
                      <el-checkbox v-for="(item, index) in scope.row.itemValue" :key="index" :label="item"></el-checkbox>
                    </el-checkbox-group>
                  </div>
                </template>
              </el-table-column>
            </el-table>
          </div>
          <div v-loading="loading" element-loading-text="加载中..." v-if="resulttitle == '探伤执行查看'">
            <el-table :data="Datatemplate_data" highlight-current-row height="40vh" border
              :header-cell-style="tableHeaderColor" :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
              <el-table-column align="center" type="index" label="序号" width="50">
              </el-table-column>
              <el-table-column align="center" prop="groupName" label="项次分组">
              </el-table-column>
              <el-table-column align="center" prop="name" label="项次名称">
              </el-table-column>
              <el-table-column align="center" prop="qcType" label="项次分类">
                <template slot-scope="{row}">
                  <span v-if="row.qcType == 1">定性</span>
                  <span v-if="row.qcType == 2">定量</span>
                  <span v-if="row.qcType == 3">自定义</span>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="Inspectionstandards" label="控件类型">
                <template slot-scope="{row}">
                  <!-- (1:字符串输入框,2:数字输入框,3:单选框,4:多选框,5:文件上传) -->
                  <span v-if="row.moduleType == 1">字符串输入框</span>
                  <span v-if="row.moduleType == 2">数字输入框</span>
                  <span v-if="row.moduleType == 3">单选框</span>
                  <span v-if="row.moduleType == 4">多选框</span>
                  <span v-if="row.moduleType == 5">文件上传</span>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="qcResult" label="结果值">
              </el-table-column>
            </el-table>
          </div>
        </div>
      </el-form>
    </modals>
  </div>
</template>

<script>
import axios from 'axios';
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
      queryWeldData: {},  //评片提交的数据对象
      showAll: true,   //收起/展开图标
      resulttitle: '',   //弹窗标题
      button_show: true,   //是否开启弹窗底部按钮
      PieceDetails_data: [],  //片位明细数据
      FilmreviewData: [],  //评片列表数据
      personnelselection: [],   //已选人员数据
      formtemplatesListdata: '',  //选择数据模版后的数据
      tslxList: [],  //探伤方式下拉数据
      declarantTime: [],  //报检筛选日期
      personnelList: [],  //人员数据选择数据
      Dispatchingpersonnel: '',   //派工选择的人员
      PieceDetailsids: [],  //片位明细已选中的数据
      formtemplatesList: [],   //表单模版下拉数据
      Datatemplate_data: [],
      Datatemplate_data2: [],
      defectdata: [],   //缺陷下拉数据
      handleRowClickdata: {},   //主列表行点击数据
      lineid: '',   //产线ID
      // 主列表筛选条件
      queryVo: {
        qcTaskType: '1',   //必传参数
        jobNumber: '',   //工号
        projectName: '',   //项目名称
        partDrawingNumber: '',   //部件图号
        partDrawingName: '',   //部件名称
        componentDrawingNumber: '',  //零件图号
        hasFlawDetection: '',   //是否探伤(0:否,1:是)
        qualified: '',   //是否合格(0:合格,1:不合格)
        weldsTotal: '',   //焊口总数
        allCode: '',  //管圈条码
        pagination: {
          pageSize: 20,
          pageIndex: 1
        }
      },
      tableData: [],   //主列表数据
      selectData: [],   //主列表选中的数据
      columns: [
        {
          label: "状态",
          align: "center",
          width: '110',
          slot: "taskStatus",
        },
        {
          label: "是否探伤",
          align: "center",
          width: '110',
          slot: "hasFlawDetection",
        },
        {
          label: "是否合格",
          width: "110",
          slot: "qualified",
          align: "center",
        },
        {
          label: "工号",
          width: '110',
          sortable: true,
          prop: "jobNumber",
          align: "center",
        },
        {
          label: "部件图号",
          width: '110',
          prop: "partDrawingNumber",
          align: "center",
        },
        {
          label: "零件图号",
          width: '110',
          prop: "componentDrawingNumber",
          align: "center",
        },
        {
          label: "管圈头码",
          width: '120',
          prop: "headerQrCode",
          align: "center",
        },
        {
          label: "管圈尾码",
          width: '120',
          prop: "tailQrCode",
          align: "center",
        },
        {
          label: "返修次数",
          width: '110',
          prop: "repairNum",
          align: "center",
        },
        {
          label: "焊口总数",
          width: '110',
          prop: "weldsTotal",
          align: "center",
        },
        {
          label: "合格数量",
          width: '110',
          prop: "qualifiedTotal",
          align: "center",
        },
        {
          label: "不合格数量",
          width: '110',
          prop: "noneQualifiedTotal",
          align: "center",
        },
        {
          label: "首次探伤人",
          width: '110',
          prop: "firstUser",
          align: "center",
        },
        {
          label: "首次探伤时间",
          width: '120',
          prop: "firstDate",
          align: "center",
        },
        {
          label: "末次探伤人",
          width: '110',
          prop: "lastUser",
          align: "center",
        },
        {
          label: "末次探伤时间",
          width: '120',
          prop: "lastDate",
          align: "center",
        },
        // {
        //   label: "操作",
        //   slot: "action",
        //   width: "150px",
        //   fixed:"right",
        //   align: "center",
        // },
      ],
      disabled: false,   //按钮禁用
      loading: false,
      tableHeight:'',
      SliceID: '',  //接口返回的片位ID
      // 主列表分页参数
      isPagination: {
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
      // 监听浏览器窗口变化，动态计算表格高度，
	window.onresize = () => {
		return (() => {
			this.tableHeight = window.innerHeight - 160+'px'
		})()
	}
  },
  created() {
    this.tableHeight = window.innerHeight - 160+'px'
    this.get_users();
    this.get_Productionline();   //获取产线数据
    this.get_defectdata();   //获取缺陷下拉数据
  },
  methods: {
    // 提交按钮
    save_change() {
      this.saveclick();
    },
    search_change() {
      this.isPagination.pageNumber = 1
      this.$Loading.service();
      this.loadData()
    },
    // 选择产线
    lineidchange() {

    },
    // 获取评片数据-吕霞的接口
    async get_queryWeldData() {
      let that = this;
      let datas = {
        headCode: this.handleRowClickdata.headerQrCode,
        line: this.lineid
      }
      axios.post('/api/dgmompt/dgmomgl/v1.0/Material/queryWeldData', datas,
        { headers: { 'Content-Type': 'application/x-www-form-urlencoded' } }).then(function (res) { //请求成功
          if (res.status == 200 && res.data.status == 200) {
            if (res.data.data.WELD_DATA.length > 0) {
              that.queryWeldData = res.data.data
              res.data.data.WELD_DATA.forEach(item => {
                if (item.QUALIFIED == "") {
                  item.QUALIFIED = '0'  //是否合格
                }
                item.WELDED_JUNCTION = item.WELDED_JUNCTION || ''  //缺陷类型
              })
            }
            that.FilmreviewData = res.data.data.WELD_DATA;
          } else {
            that.$message.error({
              title: '错误',
              message: res.data.info
            });
          }
        })

    },
    // 获取缺陷下拉数据
    get_defectdata() {
      let data = {
        datalist: [],
        IsUsePagination: false,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/hqytypesofdefects_frm/extension/filter", this.axiosdata(data)).then((res) => {
        if (res.status == 200) {
          this.defectdata = res.data.returnValue.result
        } else {
          this.defectdata = []
        }
      });
    },
    // 获取产线下拉数据
    get_Productionline() {
      let data = {
        datalist: [{ name: 'MomLineName', value: '焊', Compare: 6 }],
        IsUsePagination: false,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgyjylinemanagementfromz_frm/extension/filter", this.axiosdata(data)).then((res) => {
        if (res.status == 200) {
          let arr = []
          res.data.returnValue.result.forEach(item => {
            arr.push({
              value: item.id,
              label: item.momLineName
            })
          })
          this.tslxList = arr
        }
      });
    },
    // 下拉选择数据模版
    formtemplatesList_click(e) {
      this.Datatemplate_data = [];
      this.get_Data_template_detail2(e);
    },
    // 获取表单模版下拉选择数据
    get_formtemplates() {
      let param = {
        qcFormTemplateId: this.handleRowClickdata.qcFormTemplateId,
        qcStandardId: this.handleRowClickdata.qcStandardId,
      };
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcDataTemplate", JSON.stringify(param)).then((res) => {
        if (res.status == 200) {
          let arr = [];
          res.data.forEach((item) => {
            arr.push({
              value: item.id,
              label: item.name,
            });
          });
          this.formtemplatesList = arr;
        }
      });
    },
    //获取当前用户
    get_currentuser() {
      this.$http.get("/api/runtime/sys/v1.0/websession").then((res) => {
        if (res.status == 200) {
          this.sessionId = res.data.sessionId;
        }
      });
    },
    // 获取用户数据
    get_users(name) {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcUsers", { teamNames: ['质检班组'] }).then((res) => {
        if (res.status == 200) {
          res.data.forEach((item) => {
            (item.value = item.userId),
              (item.label = item.teamName + '_' + item.userName)
          });
          this.personnelList = res.data
        }
      });
    },
    remoteMethod(query) {
      this.get_users(query);
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 根据数据模版单条数据ID查询数据模版详情
    get_Data_template_detail(id) {
      let ids = id == '' ? this.PieceDetails_data[0].id : id
      let data = {
        datalist: [{ name: 'qcRelationId', value: ids }],
        IsUsePagination: false,
        pageNumber: 0,
        pageSize: 0,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qctypeinresultpage_frm/extension/filter", this.axiosdata(data)).then((res) => {
        // console.log('查看结果',res);
        if (res.status == 200) {
          res.data.returnValue.result.forEach(item => {
            item.itemValue2 = item.qdtDefaultId.qdtDefaultId_itemId_itemValue,
              item.itemValue = item.qdtDefaultId.qdtDefaultId_itemId_itemValue ? item.qdtDefaultId.qdtDefaultId_itemId_itemValue.split(",") : [],
              item.defaultValue = item.qcResult ? item.qcResult.split(",") : []
            item.resultSetsNum = item.qdtDefaultId.qdtDefaultId_qcTemplateItemId_resultSetsNum
            item.groupName = item.qcGroupName
            item.name = item.qcItemName
            item.moduleType = item.qdtDefaultId.qdtDefaultId_itemId_moduleType
            item.qcType = item.qdtDefaultId.qdtDefaultId_itemId_qcType
            item.technicalFile = item.qdtDefaultId.qdtDefaultId_itemId_technicalFile
            item.precisionNum = item.qdtDefaultId.qdtDefaultId_precisionNum
            item.qdtDefaultId = item.qdtDefaultId.qdtDefaultId
            if (item.qcType == 3 && item.moduleType == 1 || item.qcType == 3 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 2 || item.qcType == 1 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 1) {
              let resultSetsNum = []
              for (let index = 0; index < item.resultSetsNum; index++) {
                resultSetsNum.push({ value: '' })
              }
              item.resultSetsNum = resultSetsNum
            }
          })
          res.data.returnValue.result.forEach(item => {
            if (Array.isArray(item.defaultValue) && Array.isArray(item.resultSetsNum)) {
              item.defaultValue.forEach((it, in1) => {
                item.resultSetsNum.forEach((it2, in2) => {
                  if (in1 == in2) {
                    it2.value = it
                  }
                })
              })
            }
            if (item.moduleType == 3 && item.itemValue.length > 0) {
              item.defaultValue = item.defaultValue[0]
            } else if (item.moduleType == 3 && item.itemValue.length == 0) {
              item.defaultValue = '合格';
              item.itemValue = ['合格', '不合格']
            }
          })
          this.Datatemplate_data = res.data.returnValue.result
          this.Datatemplate_data2 = res.data.returnValue.result
        } else {
          this.Datatemplate_data = []
        }
      });
    },
    get_Data_template_detail2(id) {
      const loading = this.$loading({
        lock: true,
        text: "查询中...",
        spinner: "el-icon-loading",
      });
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultById/" + id).then((res) => {
        loading.close();
        if (res.status == 200) {
          res.data.qcItemVoList.forEach(item => {
            item.itemValue2 = item.itemValue,
              item.itemValue = item.itemValue ? item.itemValue.split(",") : [],
              item.defaultValue = item.defaultValue ? item.defaultValue.split(",") : []
            item.resultSetsNum = item.resultSetsNum
            item.moduleType = item.moduleType
            if (item.qcType == 3 && item.moduleType == 1 || item.qcType == 3 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 2 || item.qcType == 1 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 1) {
              let resultSetsNum = []
              for (let index = 0; index < item.resultSetsNum; index++) {
                resultSetsNum.push({ value: '' })
              }
              item.resultSetsNum = resultSetsNum
            }
          })
          res.data.qcItemVoList.forEach(item => {
            if (Array.isArray(item.defaultValue) && Array.isArray(item.resultSetsNum)) {
              item.defaultValue.forEach((it, in1) => {
                item.resultSetsNum.forEach((it2, in2) => {
                  if (in1 == in2) {
                    it2.value = it
                  }
                })
              })
            }
            if (item.moduleType == 3 && item.itemValue.length > 0) {
              item.defaultValue = item.defaultValue[0]
            } else if (item.moduleType == 3 && item.itemValue.length == 0) {
              item.defaultValue = '合格';
              item.itemValue = ['合格', '不合格']
            }
          })
          this.Datatemplate_data = res.data.qcItemVoList
        } else {
          this.Datatemplate_data = []
        }
      });
    },
    // 1表单提交  2评片提交
    submit_change(type) {
      if (type == 1) {
        this.saveclick();
      } else {
        if (this.FilmreviewData.length == 0) {
          this.$message.error({ message: "暂无可提交的数据！" });
        }
        this.queryWeldData.WELD_DATA = this.FilmreviewData
        let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/updateWeldPpResult", this.queryWeldData).then((res) => {
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message.success({ message: "评片提交成功！" });
            } else {
              this.$message.error({ message: res.data.info });
            }
          }
        });
      }
    },

    // 探伤任务弹窗取消
    cancellation_renwu() {
      this.formtemplatesListdata = ''  //清空数据模版选择
      this.personnelselection = [],   //清空已选人员 
        this.Datatemplate_data = []
      this.FilmreviewData = []
      this.$refs.modalrenwu.handchange(false);
    },

    // 表单填写弹窗确定
    saveclick(e) {
      if (this.personnelselection.length == 0) {
        this.$message({ type: "error", message: "请选择人员！" });
        return;
      }
      if (this.Datatemplate_data.length == 0 && this.Datatemplate_data2.length == 0) {
        this.$message({ type: "error", message: "请选择数据模版！" });
        return;
      }
      let sliceBitIds = []
      this.PieceDetails_data.forEach(item => {
        sliceBitIds.push(item.id)
      })
      let datas = {
        id: this.handleRowClickdata.id, //焊缝明细ID
        reportWorkerIds: this.personnelselection, //报工人Id(多个用逗号隔开)
        qdtDefaultId: this.formtemplatesListdata, //数据模版ID
        sliceBitIds: sliceBitIds,
        qcTypeInResults: [],
      };
      let show = true;
      for (let index = 0; index < this.Datatemplate_data.length; index++) {
        if (Array.isArray(this.Datatemplate_data[index].resultSetsNum)) {
          this.Datatemplate_data[index].resultSetsNum.forEach(
            (item, indexs) => {
              if (this.Datatemplate_data[index].precisionNum > 0) {
                if (
                  this.Datatemplate_data[index].precisionNum > 0 &&
                  item.value != ""
                ) {
                  let digitdata = item.value.split(".");
                  if (digitdata.length > 1) {
                    if (
                      digitdata[1].length >
                      this.Datatemplate_data[index].precisionNum
                    ) {
                      show = false;
                      this.$notify.error({
                        message: "数据模版的第" + Number(index + 1) + "条数据默认值第" + Number(indexs + 1) + "输入框的小数位数不能大于" +
                          this.Datatemplate_data[index].precisionNum + "位",
                      });
                      return;
                    }
                  }
                }
                if (this.Datatemplate_data[index].precisionNum == 0 && item.value != "") {
                  let digitdata = item.value.split(".");
                  if (digitdata.length > 1) {
                    show = false;
                    this.$notify.error({ message: "数据模版的第" + Number(index + 1) + "条数据默认值第" + Number(indexs + 1) + "输入框的不能有小数点", });
                    return;
                  }
                }
              }
            }
          );
        }
      }
      if (!show) {
        return;
      }
      this.Datatemplate_data.forEach((item, index) => {
        if (
          (item.qcType == 3 && item.moduleType == 1) ||
          (item.qcType == 3 && item.moduleType == 2) ||
          (item.qcType == 2 && item.moduleType == 2) ||
          (item.qcType == 1 && item.moduleType == 2) ||
          (item.qcType == 2 && item.moduleType == 1)
        ) {
          let defaultValue2 = [];
          for (let index = 0; index < item.resultSetsNum.length; index++) {
            defaultValue2.push(item.resultSetsNum[index].value);
          }
          item.defaultValue2 = defaultValue2;
        }
        if (item.moduleType == 4) {
          let defaultValue2 = [];
          item.defaultValue.forEach((item2) => {
            defaultValue2.push(item2);
          });
          item.defaultValue2 = defaultValue2;
        } else if (item.moduleType == 3) {
          item.defaultValue2 = [item.defaultValue];
        }
        datas.qcTypeInResults.push({
          id: "", //数据ID 不传值可选
          qcRelationId: "", //普通质检ID,探伤片位ID 不传值可选
          qdtDefaultId: item.qdtDefaultId,
          qcGroupName: item.groupName, //项次分组名称
          qcItemName: item.name, //项次名称
          qcResult: item.defaultValue2 ? item.defaultValue2.join(",") : item.defaultValue2, //默认值(多个用逗号隔开)
        });
      });
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/weld/typeIn", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status != 500) {
          this.$message.success({ message: "表单提交成功！" });
          this.cancellation_renwu()
          this.search_change()
          if (this.FilmreviewData.length > 0) {
            this.submitdata();
          }
        }
      });

    },
    // 提交评片数据
    submitdata() {
      this.queryWeldData.WELD_DATA = this.FilmreviewData
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/updateWeldPpResult", this.queryWeldData).then((res) => {
        if (res.status == 200) {
          if (res.data.status == 200) {
            //  this.$message.success({ message: "评片提交成功！" });
          } else {
            this.$message.error({ message: res.data.info });
          }
        }
      });
    },
    // 获取表单模版详情数据
    get_queryQcGroupItemdetail(id) {
      let loadingInstance = this.$Loading.service();
      this.$http.get("api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcFormTempldateById/" + id).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          res.data.qcStandardMains.forEach((item, index) => {
            if (index == 0) {
              item.radio = true
            } else {
              item.radio = false
            }
            item.notes = item.remark
            item.data = item.qcItems
            item.qtQsDetails.forEach(items => {
              item.qcStandardName = items.qcStandardName.split(",")
              item.Inspectionstandards = item.qcStandardNames.split(",")
              item.id = item.id
            })
            item.data.forEach(item2 => {
              item2.groupId = item2.qcItem.groupId,
                item2.id = item2.qcItem.id,
                item2.groupName = item2.qcItem.groupName
              item2.itemValue = item2.qcItem.itemValue
              item2.moduleType = item2.qcItem.moduleType
              item2.partTypeName = item2.qcItem.partTypeName
              item2.qcType = item2.qcItem.qcType
              item2.name = item2.qcItem.name
            })
          })
          this.formtemplates_data = res.data.qcStandardMains
          this.templatepopup = true
        }
      });
    },
    // 参数封装方法 焊缝明细参数
    axiosdata2(e) {
      let FilterConditions = []
      if (e) {
        e.datalist.forEach(item => {
          FilterConditions.push({
            "FilterField": item.name,   //字段名
            "Compare": item.Compare,   //默认0  需要模糊查询就传6
            "Value": item.value,   //参数值
            "Relation": 2,
            "Expresstype": 0,
          })
        })
      }
      // relation":0   //如果是最后一个就加上这个
      if (FilterConditions.length > 0) {
        FilterConditions[0].Lbracket = '('
        FilterConditions[FilterConditions.length - 1].Rbracket = ')'
        FilterConditions[FilterConditions.length - 1].relation = 0
        FilterConditions[FilterConditions.length - 1].Relation = 1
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

    // 获取主列表数据方法 
    loadData(e) {
      this.queryVo.pagination.pageSize = this.isPagination.pageSize
      this.queryVo.pagination.pageIndex = this.isPagination.pageNumber
      if (this.queryVo.weldsTotal) {
        this.queryVo.weldsTotal = Number(this.queryVo.weldsTotal)
      }
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/weld/queryQcWeldTask", this.queryVo).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.handleRowClickdata = {};    //清空行点击事件的数据、
          this.material_detail = []
          if (!res.data.qcWeldPipeTasks) { this.tableData = []; return }
          res.data.qcWeldPipeTasks.forEach(item => {
            if (item.weldPipeRepair) {
              item.firstUser = item.weldPipeRepair.firstUser
              item.lastUser = item.weldPipeRepair.lastUser
              item.firstDate = item.weldPipeRepair.firstDate
              item.lastDate = item.weldPipeRepair.lastDate
            }
            if (item.firstDate) { item.firstDate = util.datachange2(item.firstDate) }
            if (item.lastDate) { item.lastDate = util.datachange2(item.lastDate) }
            item.declarantTime = item.declarantTime ? util.datachange2(item.declarantTime) : ''
            item.dispatchTime = item.dispatchTime ? util.datachange2(item.dispatchTime) : ''
          })
          this.tableData = res.data.qcWeldPipeTasks
          this.isPagination.total = res.data.pagination.totalCount
        } else {
          this.tableData = [];
        }
      });
    },
    // 参数封装方法
    axiosdata(e) {
      let FilterConditions = []
      if (e) {
        e.datalist.forEach(item => {
          if (item.Lbracket) {
            FilterConditions.push({
              "FilterField": item.name,   //字段名
              "Compare": item.Compare,   //默认0  需要模糊查询就传6
              "Value": item.value,   //参数值
              "Relation": item.Relation ? item.Relation : 1,
              "Expresstype": 0,
              'Lbracket': item.Lbracket
            })
          } else if (item.Rbracket) {
            FilterConditions.push({
              "FilterField": item.name,   //字段名
              "Compare": item.Compare,   //默认0  需要模糊查询就传6
              "Value": item.value,   //参数值
              "Relation": item.Relation ? item.Relation : 1,
              "Expresstype": 0,
              'Rbracket': item.Rbracket
            })
          } else {
            FilterConditions.push({
              "FilterField": item.name,   //字段名
              "Compare": item.Compare,   //默认0  需要模糊查询就传6
              "Value": item.value,   //参数值
              "Relation": item.Relation ? item.Relation : 1,
              "Expresstype": 0,
            })
          }

        })
      }
      // relation":0   //如果是最后一个就加上这个
      if (FilterConditions.length > 0) {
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
    // 默认生成片位
    Generatetiles() {
      let loadingInstance = this.$Loading.service();
      let idslist = this.handleRowClickdata.id.split(",")
      this.$http.post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/weld/tube/preSlice', idslist).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status != 500) {
          this.get_weldslicebitpage()
        }
      });
    },
    // 查询片位明细
    get_weldslicebitpage(e) {
      let data = {
        datalist: [],
        IsUsePagination: false,
        pageNumber: 0,
        pageSize: 0,
      };
      let idslist = this.handleRowClickdata.id.split(",")
      idslist.forEach(item => {
        data.datalist.push({
          name: 'weldQcTaskId',
          value: item,
          Compare: 0,
          Expresstype: 0,
          Relation: '2'
        });
      })
      data.datalist.forEach((item, index) => {
        if (index == 0 && data.datalist.length > 1) {
          item.Relation = '2'
          item.Lbracket = '('
        }
        if (data.datalist.length > 1 && index == data.datalist.length - 1) {
          item.Rbracket = ')'
        }
      })
      // Relation  第一个  Lbracket( Rbracket)
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/weldslicebitpage_frm/extension/filter", this.axiosdata(data)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          res.data.returnValue.result.forEach(item => {
            item.typeInTime = util.FormatTime(item.typeInTime)
            item.checkInTime = util.FormatTime(item.checkInTime)
          })
          this.PieceDetails_data = res.data.returnValue.result
          if (this.resulttitle == '探伤执行查看') {
            this.get_Data_template_detail()
          }
          if (e) {
            this.get_Data_template_detail()
          }
          // 设置默认人员  当前用户
          let sessionId = ''
          this.personnelList.forEach(item => {
            if (this.sessionId == item.userCode) {
              sessionId = item.userCode
            }
          })
          this.personnelselection = sessionId ? [sessionId] : []
          // 获取片位明细后打开弹窗

          this.$refs.modalrenwu.handchange(true);   //打开探伤任务弹窗
          this.get_formtemplates();   //获取表单模版下拉数据
          this.get_queryWeldData();  //获取评片列表数据
        }
      });
    },
    // 通过工号 部件图号 查询已经录入完成的片位ID
    get_weldSliceBitId() {
      let loadingInstance = this.$Loading.service();
      this.$http.get('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/weld/alreadyTypeIn/weldSliceBitId/' + this.handleRowClickdata.jobNumber + '/' + this.handleRowClickdata.partDrawingNumber).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.SliceID = res.data
          if (res.data) {
            this.get_Data_template_detail(res.data)  //查看新增过的数据模版信息
          }
        } else {
          this.SliceID = ''
        }
      });
    },
    // 1探伤  2查看  3返修
    inspectclick(e) {
      // 请求吕霞的评片数据接口  必须选择产线ID  参数必传
      if (e <= 2) {
        if (!this.lineid) {
          this.$message.error({ message: "请先选择产线!" }); return
        }
      }
      if (e == 1) {
        this.button_show = true
        /** 
         * 判断是否生成片位(0:未生成,1:已生成) sliceBitStatus
         * 如果没有生成则调用生成片位接口 生成后再调用查询片位明细接口(提交时用到)
         * 如果生成了则调用片位明细接口获取数据提交时用到
        */
        this.resulttitle = '探伤执行'
        if (this.handleRowClickdata.sliceBitStatus == 0) {
          this.Generatetiles()  //生成片位
        } else {
          if (this.handleRowClickdata.taskStatus == "3" || this.handleRowClickdata.taskStatus == "4") {
            this.get_weldslicebitpage(1);  //片位明细

          } else {
            this.get_weldslicebitpage();  //片位明细
          }
        }
        if (this.handleRowClickdata.taskStatus == "3" || this.handleRowClickdata.taskStatus == "4") {

        } else {
          this.get_weldSliceBitId()
        }


      } else if (e == 2) {
        this.button_show = false
        this.resulttitle = '探伤执行查看'
        this.get_weldslicebitpage()
        this.$refs.modalrenwu.handchange(true);   //打开探伤任务弹窗
      } else {
        this.$message.error('功能开发中！');
      }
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
      this.handleRowClickdata = row;
    },


    // 重置主列表筛选条件
    resetForm() {
      this.isPagination.pageNumber = 1
      this.queryVo=util.resetForm(this.queryVo)
      this.lineid = ''
      this.loadData()
    },
    //主列表 一页显示条数  
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.isPagination.pageNumber = 1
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
.header_view>div>span {
  font-weight: 600;
}

.pagination_view {
  width: 100%;
  padding-top: 10px;
  display: flex;
  position: relative;
  justify-content: flex-end;
}

.header_view {
  flex-wrap: wrap;
  /* width: 99%; */
  margin: auto;
  padding-bottom: 0px;
}

.header_view>div {
  margin-right: 15px;
  margin-bottom: 10px;
}

.bujian_header>div>span:nth-child(1) {
  font-weight: 500;
  font-size: 16px;
}

.bujian_header>div {
  padding-bottom: 15px;
  width: 20%;
}

.bujian_headers {
  padding: 10px 0;
  border-bottom: 1px solid #cfcdcd;
  border-top: 1px solid #cfcdcd;
  width: 100%;
  display: flex;
  justify-content: flex-start;
  margin-bottom: 15px;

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