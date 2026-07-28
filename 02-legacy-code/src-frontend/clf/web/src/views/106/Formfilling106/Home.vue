<template>
    <div>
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
                  v-model="queryVo.jobNumber"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="工号"
                  size="mini"
                ></el-input>
              </div>
              <div>
                部件图号：
                <el-input
                  style="width: 140px"
                  v-model="queryVo.partDrawingNumber"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="部件图号"
                  size="mini"
                ></el-input>
              </div>
                <div>
                录入人:
                <el-input
                  style="width: 140px"
                  v-model="queryVo.currentWorker"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="录入人"
                  size="mini"
                ></el-input>
              </div>
               <div>
                录入日期：
                <el-date-picker size="mini" @change="dateclick_change2" v-model="datevalue2" type="daterange" range-separator="至"
                  start-placeholder="开始日期" end-placeholder="结束日期">
                </el-date-picker>
              </div>
              <div>
                表单名称：
                <el-select
                  style="width: 260px"
                  v-model="queryVo.qcFormTemplateId"
                  @change="loadData(1)"
                  clearable
                  filterable
                  size="mini"
                  placeholder="表单名称"
                >
                  <el-option
                    v-for="(item) in qcFormTemplateNamelist"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                  ></el-option>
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
            <h4>106车间质检表单编辑</h4>
          </div>
          <div class="fx fx-group">
            <!-- <el-button size="small" @click.stop="inspectclick(1)"
              >表单填写</el-button
            > -->
          </div>
        </div>
        <!-- 表格主体-->
        <div class="table-body fx-fill">
          <VTable
            :isBorder="true"
            :handleRow="true"
            :Singlerow="true"
            isType="selection"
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
            <template slot="action" slot-scope="{ row }">
              <el-button size="mini" @click.stop="material_change(row, 3)"
                >预览</el-button
              >
              <el-button
                size="mini"
                :disabled="!row.qcFormTemplateId"
                @click.stop="material_change(row, 1)"
                >编辑</el-button
              >
              <el-button size="mini" @click.stop="material_change(row, 2)"
                >删除</el-button
              >
            </template>
          </VTable>
        </div>
      </div>
  
      <!-- 报工弹窗 -->
      <modals
        ref="modal"
        :modal_title="modal_title"
        style="padding-top: 0"
        :disabled="disabled"
        save_title="确 定"
        @cancellation="cancellation"
        top="4vh"
        modal_width="90%"
        @save="saveclick"
      >
        <el-form size="small" label-width="80px">
          <div
            style="width: 100%; margin: auto; overflow: auto"
            v-loading="loading"
            element-loading-text="加载中..."
          >
            <!-- 表单创建 -->
            <div
              class="flex"
              style="
                width: 100%;
                justify-content: space-between;
                border-bottom: 1px solid #cfcdcd;
                align-items: center;
              "
            >
              <div
                class="bujian_headers flex"
                style="
                  border-top: none;
                  border-bottom: none;
                  margin-bottom: 0;
                  align-items: center;
                "
              >
                <div style="padding-right: 0">
                  工号：<span style="color: red">*</span>
                </div>
                <el-select
                  style="width: 150px"
                  :disabled="modal_title == '编辑质检表单'"
                  v-model="generate_form.jobNumber"
                  clearable
                  filterable
                  size="mini"
                  placeholder="表单名称"
                  remote
                  reserve-keyword
                  @change="momjobnumberchange"
                  :remote-method="momjobnumberremoteMethod"
                >
                  <el-option
                    v-for="(item) in momjobnumberDataList"
                    :key="item.momjobnumber"
                    :label="item.momjobnumber"
                    :value="item.momjobnumber"
                  ></el-option>
                </el-select>
                <!-- <el-input
                  style="width: 150px" :disabled="modal_title == '编辑质检表单'"
                  v-model="generate_form.jobNumber"
                  clearable
                  placeholder="工号"
                  size="mini"
                ></el-input> -->
                <div style="padding-left: 20px">
                  部件图号：<span style="color: red">*</span>
                </div>
                <el-select
                  style="width: 150px"
                  :disabled="modal_title == '编辑质检表单'"
                  v-model="generate_form.partsDrawingNumber"
                  clearable
                  filterable
                  size="mini"
                  placeholder="表单名称"
                >
                  <el-option
                    v-for="(item) in DrawingnumberDataList"
                    :key="item.mompartsdrawingnumber"
                    :label="item.mompartsdrawingnumber"
                    :value="item.mompartsdrawingnumber"
                  ></el-option>
                </el-select>
                <!-- <el-input
                  style="width: 150px" :disabled="modal_title == '编辑质检表单'"
                  v-model="generate_form.partsDrawingNumber"
                  clearable
                  placeholder="部件图号"
                  size="mini"
                ></el-input> -->
  
                <div style="padding-left: 20px">
                  表单名称：<span style="color: red">*</span>
                </div>
                <el-select
                  style="width: 240px"
                  @change="qcFormTemplateId_change"
                  :disabled="modal_title == '编辑质检表单'"
                  filterable
                  v-model="generate_form.qcFormTemplateId"
                  clearable
                  size="mini"
                  placeholder="表单名称"
                >
                  <el-option
                    v-for="item in qcFormTemplateNamelist"
                    :key="item.id"
                    :label="item.name"
                    :value="item.id"
                  >
                  </el-option>
                </el-select>
              </div>
              <el-button
                type="danger"
                size="mini"
                v-if="modal_title == '质检表单'"
                :disabled="taskid ? true : false"
                @click.stop="generate_change"
                >生成</el-button
              >
            </div>
            <!-- 人员确认 -->
            <div
              class="flex"
              v-if="taskid"
              style="
                width: 100%;
                justify-content: space-between;
                border-bottom: 1px solid #cfcdcd;
                align-items: center;
              "
            >
              <div
                class="bujian_headers flex"
                style="
                  border-top: none;
                  border-bottom: none;
                  margin-bottom: 0;
                  align-items: center;
                "
              >
                <div style="padding-right: 0">人员选择：</div>
                <el-select
                  style="width: 600px"
                  multiple
                  filterable
                  :disabled="modal_title == '编辑质检表单'"
                  v-model="personnelselection"
                  clearable
                  size="mini"
                  placeholder="人员选择"
                >
                  <el-option
                    v-for="item in personnelList"
                    :key="item.id"
                    :label="item.label"
                    :value="item.value"
                  >
                  </el-option>
                </el-select>
                <div style="padding-left: 10px">
                  报告出具时间：<span style="color: red">*</span>
                </div>
                <el-date-picker size="mini"
                  v-model="qcReportingDate"
                  :disabled="modal_title == '编辑质检表单'"
                  type="datetime"
                  placeholder="选择报告出具时间"
                >
                </el-date-picker>
              </div>
            </div>
            <!-- 数据模版 -->
            <div
              class="flex"
              v-if="taskid"
              style="
                width: 100%;
                justify-content: space-between;
                border-bottom: 1px solid #cfcdcd;
                align-items: center;
              "
            >
              <div
                class="bujian_headers"
                style="border-top: none; border-bottom: none; margin-bottom: 0"
              >
                <div
                  style="padding-right: 0"
                  v-if="modal_title != '编辑质检表单'"
                >
                  数据模版：<span style="color: red">*</span>
                </div>
                <el-select
                  v-if="modal_title != '编辑质检表单'"
                  style="width: 600px"
                  filterable
                  :disabled="modal_title == '编辑质检表单'"
                  @change="formtemplatesList_click"
                  v-model="formtemplatesListdata"
                  size="mini"
                  placeholder="数据模版"
                >
                  <el-option
                    v-for="item in formtemplatesList"
                    :key="item.value"
                    :label="item.label"
                    :value="item.value"
                  >
                  </el-option>
                </el-select>
                <!-- <span v-else>{{ handleRowClickdata.qcFormTemplateName }}</span> -->
              </div>
            </div>
            <div v-if="taskid">
              <div v-loading="loading" element-loading-text="加载中...">
                <el-table
                  :data="Datatemplate_data"
                  highlight-current-row
                  border
                  :height="tableHeight2"
                  :header-cell-style="tableHeaderColor"
                  :cell-style="{ padding: '5px 0', 'font-size': '13px' }"
                >
                  <el-table-column
                    align="center"
                    type="index"
                    label="序号"
                    width="50"
                  >
                  </el-table-column>
                  <el-table-column
                    align="center"
                    prop="groupName"
                    label="项次分组"
                  >
                  </el-table-column>
                  <el-table-column align="center" prop="name" label="项次名称">
                  </el-table-column>
                  <el-table-column
                    align="center"
                    prop="technicalFile"
                    label="技术要求"
                  >
                    <template slot-scope="scope">
                      <div v-if="scope.row.dynamicValue == 1">
                        <el-select
                          v-model="scope.row.technicalFile"
                          filterable
                          clearable
                          @visible-change="dynamicValue_change(scope.row)"
                          style="width: 82%"
                          placeholder="请选择"
                        >
                          <el-option
                            v-for="(items) in scope.row.defaultValue3"
                            :label="items"
                            :value="items"
                            :key="items"
                          ></el-option>
                        </el-select>
                        <span
                          style="cursor: pointer"
                          @click="copy_change(scope.$index)"
                          >复制</span
                        >
                      </div>
                      <div v-else>
                        <el-input
                          style="width: 82%"
                          size="small"
                          type="text"
                          v-model="scope.row.technicalFile"
                          placeholder="请输入"
                        ></el-input>
                        <span v-if="scope.row.resultSetsNum.length>1"
                          style="cursor: pointer"
                          @click="copy_change(scope.$index)"
                          >复制</span
                        >
                      </div>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="notes" label="实测值">
                    <template slot-scope="scope">
                      <div>
                        <!-- 文本输入框 -->
                        <div
                          v-if="
                            scope.row.qcType == 3 && scope.row.moduleType == 1
                          "
                        >
                          <el-input
                            style="width: 80%; margin-right: 10px"
                            size="small"
                            type="text"
                            v-for="(item, index) in scope.row.resultSetsNum"
                            :key="index"
                            v-model="item.value"
                            placeholder="请输入"
                          ></el-input>
                        </div>
                        <div
                          v-if="
                            scope.row.qcType == 2 && scope.row.moduleType == 1
                          "
                        >
                          <el-input
                            style="width: 80%; margin-right: 10px"
                            size="small"
                            type="text"
                            v-for="(item, index) in scope.row.resultSetsNum"
                            :key="index"
                            v-model="item.value"
                            placeholder="请输入"
                          ></el-input>
                        </div>
                        <!-- 数字输入框 没有小数点 -->
                        <div
                          v-if="
                            scope.row.qcType == 3 && scope.row.moduleType == 2
                          "
                        >
                          <!-- <el-input style="width:80px;margin-right:10px"    v-for="(item,index) in scope.row.resultSetsNum" :key="index" oninput="value=value.replace(/[^0-9]/g,'')"  v-model="item.value"  placeholder="请输入"></el-input> -->
                          <el-input
                            style="width: 80%; margin-right: 10px"
                            v-for="(item, index) in scope.row.resultSetsNum"
                            :key="index"
                            type="number"
                            v-model="item.value"
                            placeholder="请输入"
                          ></el-input>
                        </div>
                        <!-- 数字输入框 有数点 -->
                        <div
                          v-if="
                            scope.row.qcType == 2 && scope.row.moduleType == 2
                          "
                        >
                          <el-input
                            style="width: 80%; margin-right: 10px"
                            v-for="(item, index) in scope.row.resultSetsNum"
                            :key="index"
                            type="number"
                            v-model="item.value"
                            placeholder="请输入"
                          ></el-input>
                        </div>
                        <!-- 单选按钮 -->
                        <div
                          v-if="
                            scope.row.moduleType == 3 &&
                            scope.row.itemValue.length > 0
                          "
                        >
                          <el-radio
                            v-model="scope.row.defaultValue"
                            size="mini"
                            :label="item"
                            v-for="(item, index) in scope.row.itemValue"
                            :key="index"
                          ></el-radio>
                        </div>
                        <!-- 多选按钮 -->
                        <div
                          v-if="
                            scope.row.moduleType == 4 &&
                            scope.row.itemValue.length > 0
                          "
                        >
                          <div v-if="scope.row.downBoxDisplay == false">
                            <el-checkbox-group v-model="scope.row.defaultValue">
                              <el-checkbox
                                v-for="(item, index) in scope.row.itemValue"
                                :key="index"
                                :label="item"
                              ></el-checkbox>
                            </el-checkbox-group>
                          </div>
                          <div v-else>
                            <el-select
                              style="width: 100%"
                              multiple
                              v-model="scope.row.defaultValue"
                              clearable
                              size="mini"
                              placeholder="请选择"
                            >
                              <el-option
                                v-for="(item, index) in scope.row.itemValue"
                                :key="index"
                                :label="item"
                                :value="item"
                              ></el-option>
                            </el-select>
                          </div>
                        </div>
                        <!-- 文件上传 multiple  :on-exceed="handleExceed" v-if="scope.row.moduleType==5"-->
                        <div
                          v-if="scope.row.moduleType == 5"
                          @click="uploadclick(scope)"
                        >
                        <div style="width: 100%;display: flex;flex-wrap: wrap;" >
                          <div v-for="(itemimg,insimg) in scope.row.defaultValue" :key="insimg" style="position: relative;" >
                            <div @click.stop="img_change(itemimg, insimg, 2)" style="position: absolute;right: 0;top: 0px;cursor: pointer;"><i  style="font-size: 18px;" class="el-icon-error"></i></div>
                            <img  @click.stop="img_change(itemimg, insimg, 1)" style="width: 45px;height: 50px;cursor: pointer;margin:0 3px 3px 0;" :src="imageUrl+itemimg" alt=""/>
                          </div>
                        <el-upload v-if="scope.row.defaultValue.length <= 9"
                              action
                              :limit="1"
                              ref="rawmateriauploadref"
                              :show-file-list="false"
                              :http-request="UploadImage"
                              :file-list="fileListyuancail"
                            >
                              <el-button size="small"
                                >上传</el-button
                              >
                            </el-upload>
                        </div>
                        
                        </div>
                      </div>
                    </template>
                  </el-table-column>
                  <el-table-column
                    align="center"
                    prop="hasConclusion"
                    label="结论"
                  >
                    <template slot-scope="{ row }">
                      <div v-if="row.hasConclusion == 1">
                        <el-radio
                          v-model="row.conformResult"
                          size="mini"
                          label="合格"
                        ></el-radio>
                        <el-radio
                          v-model="row.conformResult"
                          size="mini"
                          label="不合格"
                        ></el-radio>
                      </div>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="remark" label="备注">
                    <template slot-scope="{ row }">
                      <el-input
                        style="width: 100%"
                        size="small"
                        type="text"
                        v-model="row.remark"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                </el-table>
              </div>
            </div>
            <div v-if="!taskid" :style="{height: tableHeight3}"></div>
          </div>
        </el-form>
      </modals>
  
      <!-- 图片预览弹窗 -->
      <el-dialog
        title="预览"
        top="4vh"
        center
        :visible.sync="image_Preview"
        width="40%"
        :close-on-click-modal="true"
        :show-close="false"
      >
        <el-image
          style="width: auto; height: auto"
          :src="imgUrl"
          :preview-src-list="srcList"
        >
        </el-image>
      </el-dialog>
      
    </div>
  </template>
  
  <script>
  import axios from "axios";
  import modals from "@/components/modal/modal.vue";
  import util from "@/utils/utils.js";
  import VTable from "@/components/Table_Component/Table_Component.vue";
  export default {
    name: "HomeView",
    components: {
      modals,
      VTable
    },
    data() {
      return {
        showViewer:false,
        tableHeight: "",
        tableHeight2:'',
        tableHeight3:'',
        fileList: [],
  
        imgUrl: "", //图片预览的路径
        srcList: [], //图片预览的数据数组
        upload_index: "", //上传图片点击的当前行
        image_Preview: false, //预览图片弹窗
        fileListyuancail: [],
        imageUrl :"http://" + location.host + "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/",
        queryTeamUserList: [], //检查人下拉数据
        modal_title: "质检表单",
        taskid: "", //生成的任务id
        formtemplatesListdata: "", //数据模版选择的ID
        sessionId: "", //系统当前用户ID
        personnelselection: [], //报工弹窗已选人员数据
        formtemplatesList: [], //表单模版下拉数据
        personnelList: [], //选择人员下拉数据
        Datatemplate_data: [],
        qcReportingDate: "", //报告出具时间
        handleRowClickdata: {}, //主列表行点击数据
        id: "", //修改的ID
        selection: [], //检验标准列表默认选中的数据
        qcFormTemplateId: "", //主表模版ID
        actualStandardNameData: [], //技术要求下拉数据
        // 生成的表单参数
        generate_form: {
          jobNumber: "", //工号
          partsDrawingNumber: "", //部件图号
          qcFormTemplateId: "", //表单ID
          normal: true,
          // qcTaskType: "2", //类型
        },
        // 组列表筛选条件
        queryVo: {
          currentWorker:'', //当前处理人
          qcTaskType: "2",
          jobNumber: "", //工号
          partDrawingNumber: "", //部件图号
          qcFormTemplateId: "", //表单名称ID
        },
        qcStandardNameData: [], //检验标准下拉数据
        qcFormTemplateNamelist: [], //表单名称下拉数据
        declarantTime: [], //报检日期开始 结束
         datevalue2: "", //选择报工录入日期的值
        declarantTime2: [], //录入报工日期开始 结束
        tableData: [], //主列表数据
        selectData: [], //主列表选中的数据
        columns: [
          {
            label: "工号",
            prop: "jobNumber",
            align: "center",
          },
          {
            label: "部件图号",
            prop: "partDrawingNumber",
            align: "center",
          },
          {
            label: "表单名称",
            prop: "qcFormTemplateName",
            align: "center",
          },
          {
            label: "录入时间",
            prop: "createdOn",
            align: "center",
          },
          {
            label: "录入人",
            prop: "createdBy",
            align: "center",
          },
          {
            label: "更新时间",
            prop: "typeInDate",
            align: "center",
          },
          {
            label: "更新人",
            prop: "lastChangedBy",
            align: "center",
          },
          {
            label: "操作",
            slot: "action",
            width: "250px",
            fixed: "right",
            align: "center",
          },
        ],
        employeenamedata: "", //当前登录人信息数据
        material_detail: [], //明细数据列表
        disabled: false, //按钮禁用
        loading: false,
        momjobnumberDataList: [], //工号下拉数据
        DrawingnumberDataList: [], //部件图号下拉数据
        momIsTeamLeader:'', //是否是班组长 1是 0否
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
          this.tableHeight2 = window.innerHeight - 360 + "px";
          this.tableHeight3 = window.innerHeight - 270 + "px";
        })();
      };
    },
    created() {
      this.tableHeight = window.innerHeight - 170 + "px";
      this.tableHeight2 = window.innerHeight - 360 + "px";
      this.tableHeight3 = window.innerHeight - 270 + "px";
      this.loadData(); //获取主页面数据
      this.get_users(); //获取用户数据
      this.get_currentuser(); //获取当前用户
      this.get_qcFormTemplateName(); //获取表单名称下拉数据
      this.getDefaultLoginPersonAndTeam();
      
    },
    methods: {
      // 选择报工录入筛选日期
      dateclick_change2(e) {
        if (e) {
          this.declarantTime2 = [util.datachange2(e[0]) + ' ' + '00:00:00', util.datachange2(e[1]) + ' ' + '23:59:59']
        } else {
          this.declarantTime2 = []
        }
        this.loadData()
      },
      // 获取当前班组 用户数据
      queryUserTeamInfo() {
        this.$http
          .post("/api/dgmompt/dgmomgl/v1.0/Material/queryUserTeamInfo", {})
          .then((res) => {
            if (res.status == 200) {
              if (res.data.status == 200) {
                // console.log('获取当前班组 用户数据',res);
                let datas = {
                  FilterConditions: [
                    {
                      filterField: "ParentID",
                      value: res.data.team ? res.data.team.id : "",
                      lbracket: "",
                      rbracket: "",
                      relation: 0,
                      compare: 0,
                      expresstype: 0,
                    },
                  ],
                  SortConditions: [],
                  IsUsePagination: false,
                  Pagination: {
                    PageIndex: 1,
                    PageSize: 200,
                    PageCount: 0,
                    TotalCount: 0,
                  },
                };
                this.$http
                  .put(
                    "/api/dgmompt/dgmomgl/v1.0/aboutuserslist_frm/extension/query?entityFilter=" +
                      JSON.stringify(datas),
                    { dataChange: [], variableChange: null }
                  )
                  .then((res) => {
                    if (res.status == 200) {
                      res.data.returnValue.result.forEach((item) => {
                        if(this.sessionId==item.momEmployeeID.momEmployeeID_Code){
                          this.momIsTeamLeader=item.momIsTeamLeader;
                        }
                      });
                    }
                  });
              }
            }
          });
      },
      // 工号选择事件
      momjobnumberchange(val) {
        this.generate_form.partsDrawingNumber = "";
        this.DrawingnumberDataList = [];
        if (val) {
          this.getqueryDrawingnumberByJobnumber(val);
        }
      },
      // 工号下拉搜索
      momjobnumberremoteMethod(val) {
        this.generate_form.partsDrawingNumber = "";
        this.DrawingnumberDataList = [];
        if (val) {
          this.getPartOrderDate(val);
        }
      },
      // 根据工号查询部件图号
      getqueryDrawingnumberByJobnumber(momjobnumber) {
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/Material/queryDrawingnumberByJobnumber",
            {
              momjobnumber: momjobnumber,
            }
          )
          .then((res) => {
            if (res.status == 200) {
              if (res.data.status == 200) {
                this.DrawingnumberDataList = res.data.data || [];
              } else {
                this.$message.error(res.data.info || "根据工号查询部件图号失败");
              }
            }
          });
      },
      // 获取检验标准数据
      get_qcStandardName(id) {
        this.$http
          .get(
            "/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcFormTempldateById/" +
              id
          )
          .then((res) => {
            if (res.status == 200) {
              if (res.data) {
                let qcStandardNameData = [];
                res.data.qcStandardMains.forEach((item) => {
                  if (item.qtQsDetails && item.qtQsDetails.length > 0) {
                    qcStandardNameData = qcStandardNameData.concat(
                      item.qtQsDetails
                    );
                  }
                });
                if (qcStandardNameData.length > 0) {
                  this.generate_form.qcStandardId =
                    qcStandardNameData[0].qcStandardId;
                }
                // this.qcStandardNameData = qcStandardNameData;
              }
            }
          });
      },
      // 复制技术文件给实测值
      copy_change(index) {
        if (!this.Datatemplate_data[index].technicalFile) {
          this.$message.error({ message: "请先维护数据再点击复制" });
          return;
        } else {
          this.Datatemplate_data[index].resultSetsNum[0].value =
            this.Datatemplate_data[index].technicalFile;
          this.$message.success({ message: "复制成功" });
        }
      },
      // 根据当前登录人
      getDefaultLoginPersonAndTeam() {
        this.$http
          .get(
            "/api/dgmompt/dgmomgl/v1.0/bendReporting/bendReportingForWork/getDefaultLoginPersonAndTeam"
          )
          .then((res) => {
            if (res.status == 200) {
              if (res.data.status == 200) {
                if (res.data.data && res.data.data.length > 0) {
                  this.getqueryTeamUserList(res.data.data[0].id); //查询检查人下拉数据
                }
              } else {
                this.$message({ type: "error", message: res.data.info });
              }
            }
          });
      },
  
      // 触发动态表单的时候
      dynamicValue_change(e) {
        let defaultValueArr = [];
        if (e.name) {
          for (let i = 0; i < e.defaultValues.length; i++) {
            let item = e.defaultValues[i];
            for (const key in item) {
              if (item.hasOwnProperty(key)) {
                if (e.name && e.name == key) {
                  defaultValueArr.push(item[key]);
                }
              }
            }
          }
        }
        if (e.referenceNames) {
          let arrlist = [];
          let referenceNames = e.referenceNames.split(",");
          this.Datatemplate_data.forEach((items) => {
            referenceNames.forEach((item3) => {
              if (item3 == items.name) {
                for (let i = 0; i < items.defaultValues.length; i++) {
                  let item2 = items.defaultValues[i];
                  for (const key in item2) {
                    if (item2.hasOwnProperty(key)) {
                      if (
                        items.technicalFile &&
                        items.technicalFile == item2[key]
                      ) {
                        arrlist.push(item2);
                      }
                    }
                  }
                }
              }
            });
          });
          for (let i = 0; i < arrlist.length; i++) {
            let item2 = arrlist[i];
            for (const key in item2) {
              if (item2.hasOwnProperty(key)) {
                if (e.name && e.name == key) {
                  defaultValueArr.push(item2[key]);
                }
              }
            }
          }
        }
        if (defaultValueArr.length > 0) {
          e.defaultValue3 = Array.from(new Set(defaultValueArr));
        }
      },
  
      // 图片操作事件 1预览  2删除
      rejectimg_change(item, index, type, indexs) {
        if (type == 1) {
          this.imgUrl = "";
          this.srcList = [];
          const imageUrl =
            "http://" +
            location.host +
            "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
            item.attachmentId;
          this.imgUrl = imageUrl;
          this.srcList.push(imageUrl);
          this.image_Preview = true;
        } else {
          let loadingInstance = this.$Loading.service();
          this.$http
            .delete(
              "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
                item.attachmentId[indexs]
            )
            .then((res) => {
              this.$nextTick(() => {
                loadingInstance.close();
              });
              if (res) {
                this.reject_data[index].attachmentId.splice(indexs, 1);
                this.reject_data[index].srcList.splice(indexs, 1);
              } else {
                this.$message.error({ message: "文件删除失败" });
              }
            });
        }
      },
      // 上传图片 请求后台接口
      async rejectuploadimg(file) {
        let that = this;
        that.$Loading.service();
        const formData = new FormData();
        formData.append("files", file.file);
        axios
          .post(
            "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload",
            formData,
            {
              headers: {
                //头部参数
                "Content-Type": "multipart/form-data",
                // header('Access-Control-Allow-Origin:*')
              },
            }
          )
          .then(function (res) {
            //请求成功
            let loadingInstance = that.$Loading.service();
            that.$nextTick(() => {
              loadingInstance.close();
            });
            that.fileList = []; //清空数据
            // that.$refs.rawmateriauploadref.clearFiles();
            if (res.status == 200) {
              const imageUrl =
                "http://" +
                location.host +
                "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
                res.data;
              that.imgUrl = imageUrl;
              that.reject_data[that.images_index].srcList.push(imageUrl);
              that.reject_data[that.images_index].attachmentId.push(res.data);
              that.$message({ message: "文件上传成功！", type: "success" });
            }
          })
          .catch(function (err) {
            that.$message({ message: "文件上传失败！", type: "error" });
            let loadingInstance = that.$Loading.service();
            that.$nextTick(() => {
              loadingInstance.close();
            });
            that.fileList = []; //清空数据
          });
      },
  
      // 查询检查人下拉数据  id是传过来的用户ID
      getqueryTeamUserList(id) {
        this.$http
          .post("/api/dgmompt/dgmomgl/v1.0/Material/queryTeamUserList", {})
          .then((res) => {
            if (res.status == 200) {
              if (res.data.status == 200) {
                this.queryTeamUserList = res.data.data || [];
                if (this.queryTeamUserList.length > 0) {
                  this.queryTeamUserList.forEach((item) => {
                    if (item.userid == id) {
                      this.employeenamedata = item;
                    }
                  });
                }
              } else {
                this.$message({
                  type: "error",
                  message: res.data.info || "查询检查人数据失败",
                });
              }
            }
          });
      },
      // 根据质检类型，表单名称生成
      generate_change() {
        if (!this.generate_form.jobNumber) {
          this.$message.error({ message: "选择工号" });
          return;
        }
        if (!this.generate_form.partsDrawingNumber) {
          this.$message.error({ message: "请选择部件图号" });
          return;
        }
        if (!this.generate_form.qcFormTemplateId) {
          this.$message.error({ message: "请选择质检表单名称" });
          return;
        }
        if (!this.generate_form.qcStandardId) {
          this.$message.error({ message: "请选择当前表单未配置检验标准" });
          return;
        }
        let loadingInstance = this.$Loading.service();
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/createWeldQcTask",
            this.generate_form
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status != 500) {
              if (res.data) {
                this.taskid = res.data;
                this.$message({ type: "success", message: "生成成功!" });
                this.get_formtemplates();
              } else {
                this.$message({ type: "error", message: "生成后未返回任务ID!" });
              }
            }
          });
      },
      // 删除接口
      delete_fun(id) {
        this.$Loading.service(id);
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/batchdeleteandsave",
            { ids: [id] }
          )
          .then((res) => {
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status != 500) {
              this.$message({ type: "success", message: "删除成功!" });
              setTimeout(() => {
                this.loadData(1);
              }, 200);
            }
          });
      },
      // 撤回接口
      withdraw_fun(id) {
        let loadingInstance = this.$Loading.service();
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/typeIn/withdraw",
            [id]
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status != 500) {
              setTimeout(() => {
                this.delete_fun(id);
              }, 100);
            }
          });
      },
      // 获取表单模版详情数据
      queryQcFormTempldateById(row) {
        let loadingInstance = this.$Loading.service();
        this.$http
          .get(
            "api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcFormTempldateById/" +
              row.qcFormTemplateId
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status == 200) {
              if (res.data.reportUrl) {
                let datas =
                  "&GH=" +
                  row.jobNumber +
                  "&BH=" +
                  row.partDrawingNumber +
                  "&LH=" +
                  row.pDrawingNumber;
                window.open(res.data.reportUrl + datas);
              } else {
                this.$message({
                  message: "请先维护表单模版的报告地址！",
                  type: "error",
                });
              }
            }
          });
      },
      isOver24Hours(targetTime) {
        const targetTimestamp = new Date(targetTime).getTime();
        const currentTimestamp = new Date().getTime();
        // 差值大于 24小时（24*60*60*1000 毫秒）返回 true（禁止操作）
        return (currentTimestamp - targetTimestamp) > (24 * 60 * 60 * 1000);
      },
      // 表单明细点击操作事件 1编辑  2删除 3报告查看
      material_change(row, type) {
        if (type == 1) {
           this.handleRowClickdata = row;
        //   if(this.momIsTeamLeader=='0'&&this.isOver24Hours(row.createdOn)){
        //     this.$message.error({ message: "当前表单填写至今已超过24小时，禁止编辑操作！" });return
        //   }
         
          this.modal_title = "编辑质检表单";
          this.generate_form.jobNumber = row.jobNumber;
          this.generate_form.partsDrawingNumber = row.partDrawingNumber;
          this.generate_form.qcStandardId = row.qcStandardId; // 类型
          this.generate_form.qcFormTemplateId = row.qcFormTemplateId; //表单名称id
          this.taskid = row.id; //任务id
          this.formtemplatesListdata = row.qdtDefaultId;
          (this.momjobnumberDataList = [{ momjobnumber: row.jobNumber }]), //工号下拉数据
            (this.DrawingnumberDataList = [
              { mompartsdrawingnumber: row.partDrawingNumber },
            ]), //部件图号下拉数据
            this.$refs.modal.handchange(true);
          this.get_qcFormTemplateName();
          this.get_qcStandardName(row.qcFormTemplateId);
          this.get_qcreportrecordpage_frm(row.id);
          setTimeout(() => {
            this.get_Data_template_detail2(row.id);
          }, 300);
        } else if (type == 2) {
          this.$confirm("此操作将永久删除该数据, 是否继续?", "提示", {
            confirmButtonText: "确定",
            cancelButtonText: "取消",
            type: "warning",
          })
            .then(() => {
              this.withdraw_fun(row.id);
            })
            .catch(() => {});
        } else if (type == 3) {
          this.queryQcFormTempldateById(row);
        } else {
        }
      },
      // 图片操作事件 1预览  2删除
      img_change(id, index, type) {
        if (type == 1) {
          this.imgUrl = "";
          this.srcList = [];
          const imageUrl =
            "http://" +
            location.host +
            "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" +
            id;
          this.imgUrl = imageUrl;
          this.srcList.push(imageUrl);
            // this.imageList=[imageUrl]
          this.image_Preview = true;
        } else {
          let loadingInstance = this.$Loading.service();
          this.$http
            .delete("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" + id)
            .then((res) => {
              this.$nextTick(() => {
                loadingInstance.close();
              });
              if (res) {
                this.Datatemplate_data[this.upload_index].defaultValue.splice(
                  index,
                  1
                );
                this.$message.success({ message: "文件删除成功" });
              } else {
                this.$message.error({ message: "文件删除失败" });
              }
            });
        }
      },
      // 上传图片 请求后台接口
      async uploadimg(file) {
        let that = this;
        that.$Loading.service();
        const formData = new FormData();
        formData.append("files", file.file);
        axios
          .post(
            "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload",
            formData,
            {
              headers: {
                //头部参数
                "Content-Type": "multipart/form-data",
                // header('Access-Control-Allow-Origin:*')
              },
            }
          )
          .then(function (res) {
            //请求成功
            let loadingInstance = that.$Loading.service();
            that.$nextTick(() => {
              loadingInstance.close();
            });
            that.fileListyuancail = []; //清空数据
            that.$refs.rawmateriauploadref.clearFiles();
            if (res.status == 200) {
              that.Datatemplate_data[that.upload_index].defaultValue.push(
                res.data
              );
              that.$message({ message: "文件上传成功！", type: "success" });
            }
          })
          .catch(function (err) {
            that.$message({ message: "文件上传失败！", type: "error" });
            let loadingInstance = that.$Loading.service();
            that.$nextTick(() => {
              loadingInstance.close();
            });
            that.fileListyuancail = []; //清空数据
            that.$refs.rawmateriauploadref.clearFiles();
          });
      },
      //上传图片按钮
      UploadImage(file) {
        let name = file.file.name.split(".");
        const types = name[name.length - 1]; //获取文件后缀
        const fileType = ["jpg", "png", "jpeg", "tiff"].some(
          (item) => item === types
        );
        if (!fileType) {
          this.$message.error("格式错误！请重新选择png,jpg,jpeg,tiff格式的图片");
          this.fileListyuancail = []; //清空数据
          return;
        }
        this.uploadimg(file);
      },
      // 选择文件的时候获取当前行的数据  index
      uploadclick(e) {
        this.upload_index = e.$index;
      },
      tableHeaderColor({ row, column, rowIndex, columnIndex }) {
        if (rowIndex === 0) {
          return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
        }
      },
      // 检查报工弹窗 新增表单按钮
      Formaddition() {},
      // 选择表单后查询检验标准
      qcFormTemplateId_change(id) {
        this.taskid = "";
        this.qcStandardNameData = [];
        if (id) {
          this.get_qcStandardName(id);
        }
      },
  
      // 弹窗取消
      cancellation() {
        // this.qcFormTemplateNamelist = [];
        this.checkRemark = "";
        this.reject = false;
        this.reject_data = [];
        this.generate_form = util.resetForm(this.generate_form);
        // this.formtemplatesList = []; //清空数据模版下拉数据
        this.personnelselection = []; //清空报工弹窗选择人员的列表
        this.formtemplatesListdata = ""; //清空报工弹窗选择的表单ID
        this.Datatemplate_data = []; //清空报工弹窗的表单明细
        this.$refs.modal.handchange(false);
        // this.$refs.modalpaigong.handchange(false);
      },
      // 弹窗确定
      saveclick(e) {
        if (e) {
          if (!this.Dispatchingpersonnel) {
            this.$message({ type: "error", message: "请选择人员！" });
            return;
          } else {
            this.disabled = true;
            let ids = [];
            this.selectData.forEach((item) => {
              ids.push(item.id);
            });
            let datas = [
              {
                id: ids.join(","),
                dispatchWorker: this.Dispatchingpersonnel,
              },
            ];
            this.$http
              .post(
                "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcDispatch",
                datas
              )
              .then((res) => {
                this.disabled = false;
                if (res.status != 500) {
                  this.$message({ type: "success", message: "派工成功!" });
                  this.cancellation();
                  setTimeout(() => {
                    this.loadData();
                  }, 500);
                }
              });
          }
        } else {
          if (this.taskid == "") {
            this.$message({ type: "error", message: "请先点击生成按钮!" });
            return;
          }
          // if (this.personnelselection.length == 0) {
          //   this.$message({ type: "error", message: "请选择人员！" });
          //   return;
          // }
          if (!this.qcReportingDate) {
            this.$message({ type: "error", message: "请选择报告出具时间！" });
            return;
          }
          if (!this.formtemplatesListdata) {
            this.$message({ type: "error", message: "请选择数据模版！" });
            return;
          }
          let datas = {
            id: this.taskid, //普通质检任务
            reportWorkerIds: this.personnelselection, //报工人Id(多个用逗号隔开)
            qdtDefaultId: this.formtemplatesListdata, //数据模版ID
            // actualStandardName: this.generate_form.actualStandardName.join(","), //技术标准名称
            // actualStandardId: this.generate_form.actualStandardId.join(","), //技术标准id
            // qcStandardId:this.generate_form.qcStandardId,
            qcReportingDate: util.datachange(this.qcReportingDate),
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
                            message:
                              "数据模版的第" +
                              Number(index + 1) +
                              "条数据实测值第" +
                              Number(indexs + 1) +
                              "输入框的小数位数不能大于" +
                              this.Datatemplate_data[index].precisionNum +
                              "位",
                          });
                          return;
                        }
                      }
                    }
                    if (
                      this.Datatemplate_data[index].precisionNum == 0 &&
                      item.value != ""
                    ) {
                      let digitdata = item.value.split(".");
                      if (digitdata.length > 1) {
                        show = false;
                        this.$notify.error({
                          message:
                            "数据模版的第" +
                            Number(index + 1) +
                            "条数据实测值第" +
                            Number(indexs + 1) +
                            "输入框的不能有小数点",
                        });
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
            } else if (item.moduleType == 5) {
              item.defaultValue2 = [item.defaultValue];
            }
            if (item.dynamicValue == 1) {
              let arrData = [];
              item.resultSetsNum.forEach((it) => {
                arrData.push(it.value);
              });
              item.defaultValue2 = arrData;
            }
  
            datas.qcTypeInResults.push({
              // hasConclusion: item.hasConclusion,
              conformResult: item.conformResult,
              id: "", //数据ID 不传值可选
              qcRelationId: this.taskid, //普通质检ID,探伤片位ID 不传值可选
              remark: item.remark,
              technicalFile: item.technicalFile,
              qdtDefaultId: item.qdtDefaultId,
              qcGroupName: item.groupName, //项次分组名称
              qcItemName: item.name, //项次名称
              qcResult: item.defaultValue2
                ? item.defaultValue2.join(",")
                : item.defaultValue2, //实测值(多个用逗号隔开)
            });
          });
  
          this.loading = true;
          this.disabled = true;
          this.$http
            .post(
              "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/normal/typeIn",
              datas
            )
            .then((res) => {
              this.loading = false;
              this.disabled = false;
              if (res.status != 500) {
                this.$message.success({ message: "报工成功！" });
                this.cancellation();
                setTimeout(() => {
                  this.loadData();
                }, 500);
              }
            });
        }
      },
  
      // 主列表操作按钮
      withdraw(scope, type) {},
      // 下拉选择数据模版
      formtemplatesList_click(e, type) {
        this.Datatemplate_data = [];
        if (this.modal_title != "编辑质检表单") {
          this.get_Data_template_detail(e);
        }
      },
      // 查询工号数据
      getPartOrderDate(val) {
        this.$http
          .post("/api/dgmompt/dgmomgl/v1.0/Material/queryJobnumberList", {
            momjobnumber: val || "",
            limitlength: 100,
            startpage: 1,
          })
          .then((res) => {
            // console.log('获取工号数据',res);return
            if (res.status == 200) {
              if (res.data.status == 200) {
                this.momjobnumberDataList = res.data.data || [];
              } else {
                this.$message.error(res.data.info || "查询工号数据失败");
              }
            }
          });
      },
      // 获取表单名称下拉数据
      get_qcFormTemplateName() {
        let data = {
          datalist: [
            // {
            //   name: "momWorkshopId",
            //   value: this.handleRowClickdata.momworkshopld,
            // },
            { name: "performType", value: 1 },
            // Compare:6
          ],
          IsUsePagination: true,
          pageNumber: 1,
          pageSize: 100,
        };
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter",
            this.$axiosdata(data)
          )
          .then((res) => {
            this.loading = false;
            if (res.status == 200) {
              this.qcFormTemplateNamelist = res.data.returnValue.result;
            }
          });
      },
      // 获取表单模版下拉选择数据
      get_formtemplates() {
        let param = {
          qcFormTemplateId: this.generate_form.qcFormTemplateId,
          qcStandardId: this.generate_form.qcStandardId,
        };
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcDataTemplate",
            JSON.stringify(param)
          )
          .then((res) => {
            if (res.status == 200) {
              let arr = [];
              res.data.forEach((item) => {
                arr.push({
                  value: item.id,
                  label: item.name,
                });
              });
              if (arr.length > 0) {
                this.formtemplatesListdata = arr[0].value;
                this.formtemplatesList_click(this.formtemplatesListdata, 1);
              }
              this.Datatemplate_data = [];
              this.formtemplatesList = arr;
            }
          });
      },
    
      // 获取单个用户，日期数据
      get_qcreportrecordpage_frm(id) {
        let data = {
          datalist: [{ name: "reportSourceId", value: id }],
          IsUsePagination: false,
        };
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/qcreportrecordpage_frm/extension/filter",
            this.$axiosdata(data)
          )
          .then((res) => {
            if (res.status == 200) {
              if (
                res.data.returnValue.result &&
                res.data.returnValue.result.length > 0
              ) {
                let arr = [];
                this.qcReportingDate = res.data.returnValue.result[0].reportTime;
                res.data.returnValue.result.forEach((item) => {
                  arr.push(item.reportWorkerId);
                });
                this.personnelselection = arr;
              }
            }
          });
      },
      // 判断是JSON还是字符串
      safeParse(str) {
        try {
          JSON.parse(str);
          return true;
        } catch (e) {
          return false;
        }
      },
      // 根据数据模版单条数据ID查询数据模版详情
      get_Data_template_detail(id) {
        this.loading = true;
        this.$http
          .get(
            "/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultById/" +
              id
          )
          .then((res) => {
            this.loading = false;
            if (res.status == 200) {
              res.data.qcItemVoList.forEach((item) => {
                item.conformResult = item.hasConclusion == 1 ? "合格" : "";
                (item.itemValue2 = item.itemValue),
                  (item.itemValue = item.itemValue
                    ? item.itemValue.split(",")
                    : []),
                  (item.resultSetsNum = item.resultSetsNum);
                if (item.dynamicValue == 1) {
                  if (this.safeParse(item.defaultValue)) {
                    item.defaultValues = item.defaultValue
                      ? JSON.parse(item.defaultValue)
                      : [];
                    if (item.defaultValues.length > 0) {
                      item.defaultValue = [];
                    } else {
                      item.defaultValue = [item.defaultValues];
                    }
                  } else {
                    item.defaultValues = item.defaultValue
                      ? item.defaultValue.split(",")
                      : [];
                    item.defaultValue = item.defaultValues;
                  }
                  item.defaultValue3 = [];
                } else {
                  item.defaultValue = item.defaultValue
                    ? item.defaultValue.split(",")
                    : [];
                }
                if (
                  (item.qcType == 3 && item.moduleType == 1) ||
                  (item.qcType == 3 && item.moduleType == 2) ||
                  (item.qcType == 2 && item.moduleType == 2) ||
                  (item.qcType == 1 && item.moduleType == 2) ||
                  (item.qcType == 2 && item.moduleType == 1)
                ) {
                  let resultSetsNum = [];
                  for (let index = 0; index < item.resultSetsNum; index++) {
                    resultSetsNum.push({ value: "" });
                  }
                  item.resultSetsNum = resultSetsNum;
                }
              });
              res.data.qcItemVoList.forEach((item) => {
                if (
                  Array.isArray(item.defaultValue) &&
                  Array.isArray(item.resultSetsNum)
                ) {
                  item.defaultValue.forEach((it, in1) => {
                    item.resultSetsNum.forEach((it2, in2) => {
                      if (in1 == in2) {
                        it2.value = it;
                      }
                    });
                  });
                }
                if (item.moduleType == 3 && item.itemValue.length > 0) {
                  item.defaultValue = item.defaultValue[0];
                } else if (item.moduleType == 3 && item.itemValue.length == 0) {
                  item.defaultValue = "合格";
                  item.itemValue = ["合格", "不合格"];
                }
              });
              res.data.qcItemVoList.sort((a, b) => {
                return a.sortNo - b.sortNo;
              });
              this.Datatemplate_data = res.data.qcItemVoList;
            } else {
              this.Datatemplate_data = [];
            }
          });
      },
      // 根据数据任务id查询已保存的表单项
      get_Data_template_detail2(id) {
        let datas = {
          datalist: [{ name: "qcRelationId", value: id }],
          IsUsePagination: false,
        };
        let loadingInstance = this.$Loading.service();
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/qctypeinresultpage_frm/extension/filter",
            this.$axiosdata(datas)
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            // console.log('查询已保存的数据模版',res);
            if (res.status == 200) {
              res.data.returnValue.result.forEach((item) => {
                item.groupName = item.qcGroupName;
                item.name = item.qcItemName;
                item.sortNo =
                  item.qdtDefaultId.qdtDefaultId_qcTemplateItemId_sortNo;
                item.technicalFile = item.technicalFile;
                item.precisionNum =
                  item.qdtDefaultId.qdtDefaultId_itemId_precisionNum;
                (item.itemValue2 =
                  item.qdtDefaultId.qdtDefaultId_itemId_itemValue),
                  (item.itemValue = item.qdtDefaultId
                    .qdtDefaultId_itemId_itemValue
                    ? item.qdtDefaultId.qdtDefaultId_itemId_itemValue.split(",")
                    : []);
                item.qcResult2 = item.qcResult ? item.qcResult.split(",") : [];
                item.hasConclusion=item.qdtDefaultId.qdtDefaultId_hasConclusion||0;
                if (item.qcResult) {
                  // 移除逗号和{合格}
                  let modified = "";
                  if (item.qcResult2.length > 1) {
                    modified = item.qcResult.replace(/, *\{[^}]*\}/, "");
                  } else {
                    modified = item.qcResult.replace(/\{[^}]*\}/, "");
                  }
  
                  item.qcResult = modified;
                }
                item.defaultValue = item.qcResult ? item.qcResult.split(",") : [];
                item.resultSetsNum =
                  item.qdtDefaultId.qdtDefaultId_qcTemplateItemId_resultSetsNum;
                item.moduleType =
                  item.qdtDefaultId.qdtDefaultId_itemId_moduleType;
                item.qcType = item.qdtDefaultId.qdtDefaultId_itemId_qcType;
                item.qdtDefaultId = item.qdtDefaultId.qdtDefaultId;
  
                if (
                  (item.qcType == 3 && item.moduleType == 1) ||
                  (item.qcType == 3 && item.moduleType == 2) ||
                  (item.qcType == 2 && item.moduleType == 2) ||
                  (item.qcType == 1 && item.moduleType == 2) ||
                  (item.qcType == 2 && item.moduleType == 1)
                ) {
                  let resultSetsNum = [];
                  for (let index = 0; index < item.resultSetsNum; index++) {
                    resultSetsNum.push({ value: "" });
                  }
                  item.resultSetsNum = resultSetsNum;
                }
              });
              res.data.returnValue.result.forEach((item) => {
                if (
                  Array.isArray(item.defaultValue) &&
                  Array.isArray(item.resultSetsNum)
                ) {
                  item.defaultValue.forEach((it, in1) => {
                    item.resultSetsNum.forEach((it2, in2) => {
                      if (in1 == in2) {
                        it2.value = it;
                      }
                    });
                  });
                }
                if (item.moduleType == 3 && item.itemValue.length > 0) {
                  item.defaultValue = item.defaultValue[0];
                } else if (item.moduleType == 3 && item.itemValue.length == 0) {
                  item.defaultValue = "合格";
                  item.itemValue = ["合格", "不合格"];
                }
              });
              res.data.returnValue.result.sort((a, b) => {
                return a.sortNo - b.sortNo;
              });
              this.Datatemplate_data = res.data.returnValue.result;
            } else {
              this.Datatemplate_data = [];
            }
          });
      },
      //获取当前用户数据
      get_currentuser() {
        this.$http.get("/api/runtime/sys/v1.0/websession").then((res) => {
          if (res.status == 200) {
            this.sessionId = res.data.sessionId;
            this.queryUserTeamInfo();
          }
        });
      },
      // 获取用户数据
      get_users(name) {
        this.$http
          .post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcUsers", {
            teamNames: ["质检班组"],
          })
          .then((res) => {
            if (res.status == 200) {
              res.data.forEach((item) => {
                (item.value = item.userId),
                  (item.label = item.teamName + "_" + item.userName);
              });
              this.personnelList = res.data;
            }
          });
      },
      // 获取主列表数据方法
      loadData(e) {
        if (e == 1) {
          this.isPagination.pageNumber = 1;
          
        }
        let [datearr, datearr2] = [[], []]
        if (this.declarantTime2.length > 0) {
          datearr2 = [{
            name: 'typeInDate',
            value: this.declarantTime2[0],
            Compare: 3
          }, {
            name: 'typeInDate',
            value: this.declarantTime2[1],
            Compare: 5
          }]
        }
        let data = {
          datalist: [],
          IsUsePagination: true,
          pageNumber: this.isPagination.pageNumber,
          pageSize: this.isPagination.pageSize,
        };
        if (datearr2.length > 0) {
          data.datalist = data.datalist.concat(datearr2)
        }
        this.queryVo = util.funtrim(this.queryVo);
        for (var i in this.queryVo) {
          if (Array.isArray(this.queryVo[i])) {
            if (this.queryVo[i].length > 0) {
              data.datalist.push({
                name: i,
                value: Array.isArray(this.queryVo[i])
                  ? this.queryVo[i].join(",")
                  : this.queryVo[i],
                Compare: i == "jobNumber" || i == "partDrawingNumber" ||i=='currentWorker'? 6 : 0,
              });
            }
          } else {
            if (this.queryVo[i]) {
              data.datalist.push({
                name: i,
                value: this.queryVo[i],
                Compare: i == "jobNumber" || i == "partDrawingNumber" ||i=='currentWorker'? 6 : 0,
              });
            }
          }
        }
        data.datalist.forEach((item) => {
          if (item.name == "currentWorker") {
            item.name = 'momCreateEdit.createdBy';
          }
        });
        let loadingInstance = this.$Loading.service();
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter",
            this.$axiosdata(data)
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status == 200) {
              this.handleRowClickdata = {}; //清空行点击事件的数据
              (this.material_detail = []), //清空明细数据
                res.data.returnValue.result.forEach((item) => {
                  item.createdBy = item.momCreateEdit.createdBy;
                  item.createdOn = item.momCreateEdit.createdOn;
                  item.lastChangedBy = item.momCreateEdit.lastChangedBy;
                  item.lastChangedOn = item.momCreateEdit.lastChangedOn;
                });
              this.tableData = res.data.returnValue.result || [];
              this.material_detail = [];
              this.isPagination.total =
                res.data.returnValue.pagination.totalCount;
            } else {
              this.tableData = [];
            }
          });
      },
  
      // 1新增表单填写
      inspectclick(e) {
        if (e == 1) {
          this.taskid=''
          this.generate_form.normal=true;
          this.modal_title = "质检表单";
          this.getPartOrderDate(); //查询工号
          this.$refs.modal.handchange(true);
          this.qcReportingDate = util.datachange(this.qcReportingDate); //报工日期赋值当前日期
          this.get_qcFormTemplateName();
        }
      },
      // 主列表行点击事件
      handleRowClick(row) {
        this.handleRowClickdata = row;
      },
      // 重置主列表筛选条件
      resetForm() {
        this.queryVo = util.resetForm(this.queryVo);
        this.loadData(1);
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
        this.selectData = e;
        if (e && e.length > 0) {
          this.handleRowClickdata = e[e.length - 1];
        }
      },
    },
  };
  </script>
  <style scoped>
  ::v-deep .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 15px;
  }
  .el-radio input[aria-hidden="true"] {
    display: none !important;
  }
  
  .el-radio:focus:not(.is-focus):not(:active):not(.is-disabled) .el-radio__inner {
    box-shadow: none !important;
  }
  
  .reject_left > div {
    padding-right: 15px;
  }
  
  .reject_left {
    width: 100%;
    display: flex;
    flex-wrap: wrap;
    padding-bottom: 15px;
  }
  
  .reject {
    width: 100%;
    display: flex;
    justify-content: space-between;
    margin-bottom: 20px;
  
    padding: 10px;
    box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
  }
  
  .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 10px 25px 30px;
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
    /* width: 99%; */
    margin: auto;
    padding-bottom: 0;
    /* padding-top: 10px; */
  }
  
  .header_view > div {
    margin-right: 15px;
    margin-bottom: 10px;
  }
  
  .bujian_header > div > span:nth-child(1) {
    font-weight: 600;
    /* font-size: 16px; */
  }
  
  .bujian_header > div {
    /* width: 20%; */
    padding-right: 50px;
    padding-bottom: 15px;
  }
  
  .bujian_headers {
    padding: 15px 0;
    border-bottom: 1px solid #cfcdcd;
    border-top: 1px solid #cfcdcd;
    width: 100%;
    display: flex;
    /* align-items: center; */
    justify-content: flex-start;
    margin-bottom: 15px;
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
  </style>
  