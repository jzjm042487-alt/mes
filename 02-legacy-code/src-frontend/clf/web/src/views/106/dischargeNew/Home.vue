<template>
  <div>
    <!-- 搜索栏-->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              材质：
              <el-select 
                style="width: 130px"
                @change="loadData(1)"
                v-model="queryVo.mommaterial"
                filterable
                clearable
                size="mini"
                placeholder="材质"
              >
                <el-option
                  v-for="(item, index) in materialList"
                  :key="index"
                  :label="item.momMaterialQuality"
                  :value="item.momMaterialQuality"
                ></el-option>
              </el-select>
            </div>
            <div>
              规格：
              <el-input
                style="width: 130px"
                v-model="queryVo.momspecification"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="规格"
                size="mini"
              ></el-input>
            </div>
            <div>
              排料人：
              <el-input
                style="width: 130px"
                v-model="queryVo.momcreateeditcreatedby"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="排料人"
                size="mini"
              ></el-input>
            </div>
            <div>
              排料时间：
              <el-date-picker size="mini" style="width: 130px"
                v-model="queryVo.momcreateeditcreatedon"
                type="date"
                @change="loadData(1)"
                placeholder="排料时间"
              >
              </el-date-picker>
            </div>
            <div>
              原材料信息：
              <el-input
                style="width: 130px"
                v-model="queryVo.yclxx"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="原材料信息"
                size="mini"
              ></el-input>
            </div>
            <div>
              下发人：
              <el-input
                style="width: 130px"
                v-model="queryVo.momby1"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="下发人"
                size="mini"
              ></el-input>
            </div>
            <div>
              下发时间： 
              <el-date-picker size="mini" style="width: 130px"
                v-model="queryVo.xfsj"
                @change="loadData(1)"
                type="date"
                placeholder="下发时间"
              >
              </el-date-picker>
            </div>
            <div>
              下发状态：
              <el-select
                style="width: 130px"
                @change="loadData(1)"
                v-model="queryVo.xfzt"
                filterable
                clearable
                size="mini"
                placeholder="下发状态"
              >
                <el-option label="未下发" value="0"></el-option>
                <el-option label="已下发" value="1"></el-option>
              </el-select>
            </div>
            <div>
              切割状态：
              <el-select
                style="width: 130px"
                @change="loadData(1)"
                v-model="queryVo.momby2"
                filterable
                clearable
                size="mini"
                placeholder="切割状态"
              >
                <el-option label="否" value="0"></el-option>
                <el-option label="是" value="1"></el-option>
              </el-select>
            </div>
             <div>
              切割时间：
              <el-date-picker @change="datetimechange"
              v-model="queryVo.datetime" 
              type="daterange" size="mini"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期">
            </el-date-picker>
            </div>
            <!-- <div>
              年：
              <el-date-picker
                style="width: 120px"
                v-model="queryVo.searchyear"
                @change="loadData(1)"
                type="year"
                placeholder="选择年"
              >
              </el-date-picker>
            </div>
            <div>
              月：
              <el-select
                style="width: 200px"
                multiple
                v-model="queryVo.searchmonth"
                @change="loadData(1)"
                filterable
                clearable
                size="mini"
                placeholder="项目计划月度"
              >
                <el-option
                  v-for="(item, index) in monthArr"
                  :key="index"
                  :label="item.month"
                  :value="item.id"
                ></el-option>
              </el-select>
            </div> -->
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
    <div class="main-table">
    <!-- 主页表格 -->
    <div >
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>106排料管理</h4>
        </div>
        <div class="fx fx-group">
         
            <el-button
            size="small"
            @click="inspectclick(3)"
            >同步下料软件</el-button
          >
          <el-button size="small" @click="inspectclick(1)">排料</el-button>
          <el-button
            size="small"
            :disabled="selectData.length == 0"
            @click="inspectclick(2)"
            >撤回</el-button
          >
        
        </div>
      </div>
      <!-- 表格主体  @checkbox-change="handleRowClick"-->
      <div class="table-body fx-fill">
        <VTable
          :isBorder="true"
          :handleRow="true"
          :Singlerow="true"
          isType="selection"
          :columns="columns"
          ref="multipleTable"
          height="35vh"
          :table-data="tableData"
          @handleRowClick="handleRowClick"
          :isPagination="isPagination"
          @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange"
        >
          <template slot="xfzt" slot-scope="{ row }">
              <el-tag size="mini" type="danger" v-if="!row.xfzt" effect="dark">未下发</el-tag>
              <el-tag size="mini" type="success" v-else effect="dark">已下发</el-tag>
          </template>
            <template slot="momcreateedit_CREATEDBY" slot-scope="{ row }">
              <el-tag size="mini" type="success" v-if="row.momcreateedit_CREATEDBY=='下料软件'" effect="dark">{{row.momcreateedit_CREATEDBY}}</el-tag>
              <span size="mini" v-else>{{ row.momcreateedit_CREATEDBY }}</span>
          </template>
          <template slot="momby2" slot-scope="{ row }">
              <el-tag size="mini" type="danger" v-if="!row.momby2" effect="dark">否</el-tag>
              <el-tag size="mini" type="success" v-else effect="dark">是</el-tag>
          </template>
          
          <!-- 下发JSON -->
          <template slot="sfjson" slot-scope="{ row }">
            {{ row.sfjson }}
            <!-- <el-button size="small" @click.stop="itemdata_change(row, 1)">查看</el-button
            > -->
          </template>
          <!-- 操作 -->
          <template slot="action" slot-scope="{ row }">
             <el-button
                size="mini" :disabled="row.momby1?true:false"
                @click.stop="itemdata_change(row, 4)"
                >材质代用</el-button
              >
            <el-button
              size="mini"
              :disabled="row.momby1?true:false"
              @click.stop="itemdata_change(row, 3)"
              >下发</el-button
            >
          </template>
        </VTable>
      </div>
    </div>
    <!-- 排料记录明细 -->
    <div style="padding-bottom: 20px; width: 98%; margin: auto">
      
       <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-bill">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>排料记录明细</h4>
        </div>
      </div>
      <div v-loading="loading" element-loading-text="加载中...">
        <el-table
          :data="FormrecordList"
          :border="true"
          height="40vh"
          :header-cell-style="tableHeaderColor"
          header-row-class-name="table-title"
          stripe
        >
          <el-table-column
            align="center"
            type="index"
            width="50"
            label="序号"
          ></el-table-column>
           <el-table-column
            align="center"
            label="排料进度"
            width='100'
            prop="momby3"
            resizable
          >
           <template slot-scope="{ row }">
              <el-tag size="mini" type="danger" v-if="!row.momby3" effect="dark">未完成</el-tag>
              <el-tag size="mini" type="success" v-else effect="dark">已完成</el-tag>
            </template>
        </el-table-column>
          <el-table-column
            align="center"
            label="工号"
            prop="momjobnumber"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="项目名称"
            prop="momprojectname"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="零件图号"
            prop="momcompdrawno"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="零件名称"
            prop="momcompdrawname"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="材质"
            prop="mommaterial"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="规格"
            prop="momspecification"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="单重"
            prop="momweight"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="排料比例"
            prop="plbl"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="排料方式"
            prop="plfs"
            resizable
          >
            <template slot-scope="{ row }">
              <span>{{ row.plfs == 0 ? "整体" : "分体" }}</span>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            label="备料计划总数量"
            prop="momblqty"
            resizable
          ></el-table-column>
          <el-table-column
            align="center"
            label="本次排料计划量"
            prop="momplqty"
            resizable
          ></el-table-column>
          <!-- <el-table-column align="center" label="更新人" prop="qdtDefaultId" resizable>
            <template slot-scope="{row}">
              <span>{{ row.momCreateEdit.lastChangedBy }}</span>
            </template>
          </el-table-column> -->
        </el-table>
      </div>
    </div>
  </div>
    <!-- 排版 -->
    <modals
      ref="modalrenwu"
      :modal_title="modal_title"
      :disabled="disabled"
      save_title="确认"
      @cancellation="cancellation(1)"
      top="4vh"
      modal_width="90%"
      @save="saveclick(1)"
    >
      <el-form size="small" label-width="80px">
        <div class="flex header_view">
          <div>
            工号：
            <el-input
              style="width: 130px"
              v-model="typesetting.momjobnumber"
              clearable
              placeholder="工号"
              size="mini"
            ></el-input>
          </div>
          <div>
            零件图号：
            <el-input
              style="width: 130px"
              v-model="typesetting.momcompdrawno"
              clearable
              placeholder="零件图号"
              size="mini"
            ></el-input>
          </div>
          <div>
            零件名称：
            <el-input
              style="width: 130px"
              v-model="typesetting.momcompdrawname"
              clearable
              placeholder="零件名称"
              size="mini"
            ></el-input>
          </div>
           <div>
            材质：
            <el-input
              style="width: 130px"
              v-model="typesetting.mommaterial"
              clearable
              placeholder="材质"
              size="mini"
            ></el-input>
          </div>
           <div>
            规格：
            <el-input
              style="width: 130px"
              v-model="typesetting.momspecification"
              clearable
              placeholder="规格"
              size="mini"
            ></el-input>
          </div>
           <div>
            单重：
            <el-input
              style="width: 130px"
              v-model="typesetting.momweight"
              clearable
              placeholder="单重"
              size="mini"
            ></el-input>
          </div>
          <div><el-button size="mini" type="primary" @click="queryChange">查询</el-button></div>
        </div>
        <div class="">
          <VTable
            :isBorder="true"
            :handleRow="true"
            isType="selection"
            :columns="columns2"
            ref="multipleTable2"
            height="63vh"
            :table-data="typesettingData"
            @selection-change="handleSelectionChange2"
          >
          </VTable>
          <div style="
              width: 100%;
              padding-top: 10px;
              display: flex;
              position: relative;
              justify-content: flex-end;
            ">
          <el-pagination :total="isPagination2.total" :current-page="isPagination2.pageNumber"
            :page-sizes="isPagination2.pageSizeOptions" :page-size="isPagination2.pageSize" :small="true"
            @size-change="(e) => sizePageSize(e)" @current-change="(e) => currentnumber(e)"
            layout="total, sizes, prev, pager, next" background></el-pagination>
        </div>
        </div>
      </el-form>
    </modals>
    <!-- 排料 -->
    <modals
      ref="modalpailiao"
      modal_title="排料"
      :disabled="disabled"
      save_title="保存"
      @cancellation="cancellation(2)"
      top="4vh"
      modal_width="90%"
      @save="saveclick(2)"
    >
      <el-form size="small" label-width="80px">
        <div
          class="flex header_view"
          style="align-items: center; position: relative"
        >
          <div>
            <span style="color: red">*</span>原料信息
            <el-input
              style="width: 130px"
              v-model="information"
              clearable
              placeholder="长*宽*高"
              size="mini"
            ></el-input>
          </div>
          <div>
            原料编号
            <el-input
              style="width: 130px"
              v-model="MaterialNumber"
              clearable
              placeholder="原料编号"
              size="mini"
            ></el-input>
          </div>
          <div>
            排版图号
            <el-input
              style="width: 130px"
              v-model="Layoutdrawingnumber"
              clearable
              placeholder="排版图号"
              size="mini"
            ></el-input>
          </div>
          <div>
            <span style="color: red">*</span>原料数量
            <el-input
              style="width: 100px"
              @blur="yclplnumberblur"
              v-model.number="yclplnumber"
              placeholder="原料数量"
              size="mini"
            ></el-input>
          </div>

          <div class="flex">
            <el-upload
              action
              :limit="1"
              ref="rawmateriauploadref1"
              :show-file-list="false"
              :http-request="UploadImage1"
              :file-list="fileList1"
            >
              <el-button size="small">上传切割文件</el-button>
            </el-upload>
            {{ filename1 }}
          </div>
          <div class="flex">
            <el-upload
              action
              :limit="1"
              ref="rawmateriauploadref2"
              :show-file-list="false"
              :http-request="UploadImage2"
              :file-list="fileList2"
            >
              <el-button size="small">上传套料文件</el-button>
            </el-upload>
            {{ filename2 }}
          </div>
        </div>
        <div class="fx-b-c">
          <el-tabs v-model="activeName" @tab-click="handleClick">
            <el-tab-pane label="初次排料" name="0"></el-tab-pane>
            <el-tab-pane label="二次排料" name="1"></el-tab-pane>
          </el-tabs>
          <div class="fx">
            <div v-show="activeName == 0" style="margin-right: 10px">
              材质：
              <el-select
                v-model="mommaterial"
                filterable
                clearable
                size="mini"
                placeholder="材质"
              >
                <el-option
                  v-for="(item, index) in materialList"
                  :key="index"
                  :label="item.momMaterialQuality"
                  :value="item.momMaterialQuality"
                ></el-option>
              </el-select>
            </div>
            <el-button size="mini"
              v-show="activeName == 0"
              :disabled="!mommaterial"
              @click="second_change(3)"
              >批量修改</el-button
            >
            <el-button size="mini" v-show="activeName == 0" @click="second_change(1)"
              >新增零件</el-button
            >
            <!-- <el-button
              v-show="activeName == 1"
              :disabled="secondDataids.length == 0"
              @click="second_change(2)"
              >批量删除</el-button
            > -->
          </div>
        </div>
        <!-- 初次排料 -->
        <div v-show="activeName == '0'">
          <VTable
            :isBorder="true"
            :columns="dischargecolumns1"
            height="25vh"
            :table-data="thefirsttimeData"
          >
            <!-- 排版方式 -->
            <template slot="plfs" slot-scope="{ row }">
              <el-select
                style="width: 96%"
                v-model="row.plfs"
                :disabled="row.isdisabled"
                @change="plfs_change(row)"
                filterable
                clearable
                size="mini"
                placeholder="排版方式"
              >
                <el-option label="分体排版" value="1"></el-option>
                <el-option label="整体排版" value="0"></el-option>
              </el-select>
            </template>
            <!-- 单位排版比例 -->
            <template slot="plbl" slot-scope="{ row }">
              <div v-if="!row.isdisabled" style="width: 96%">
                <el-input
                  style="width: 100%"
                  :disabled="row.plfs == 0"
                  maxlength="2"
                  v-model.number="row.plbl"
                  clearable
                  placeholder="请输入"
                  size="mini"
                ></el-input>
              </div>
              <div v-else style="width: 96%">
                <el-input
                  style="width: 100%"
                  disabled
                  maxlength="1"
                  oninput="value=value.replace(/\D|^0/g, '')"
                  v-model="row.plbl"
                  clearable
                  placeholder="请输入"
                  size="mini"
                ></el-input>
              </div>
            </template>
            <!-- 本次排料量 -->
            <template slot="mombcplqty" slot-scope="{ row }">
              <div style="width: 96%">
                <el-input
                  style="width: 100%"
                  maxlength="3"
                  v-model.number="row.mombcplqty"
                  clearable
                  placeholder="请输入"
                  size="mini"
                ></el-input>
              </div>
            </template>
            <!-- 操作 -->
            <template slot="action" slot-scope="{ row }">
              <el-button
                size="small"
                :disabled="row.isdisabled"
                @click="item_change(row, 1)"
                >确定</el-button
              >
              <!-- <el-button
                size="small"
                :disabled="row.isdisabled"
                @click="item_change(row, 2)"
                >取消</el-button
              > -->
            </template>
          </VTable>
          <!-- isType="selection" @selection-change="handleSelectionChange3" -->
          <VTable
            :isBorder="true"
            :columns="dischargecolumns2"
            :handleRow="false"
            height="32vh"
            :table-data="detailData"
          >
            <!-- 排料方式 -->
            <template slot="plfs" slot-scope="{ row }">
              {{ row.plfs == 0 ? "整体排料" : "分体排料" }}
            </template>
            <template slot="momby5" slot-scope="{ row }">
              <el-input
                style="width: 96%"
                clearable
                :disabled="row.plfs == 0"
                v-model.number="row.momby5"
                placeholder="分拼号"
                size="mini"
              ></el-input>
            </template>
            <template slot="mombcplqty" slot-scope="{ row }">
              <el-input
                style="width: 96%"
                maxlength="3"
                clearable
                v-model.number="row.mombcplqty"
                placeholder="本次排料量"
                size="mini"
              ></el-input>
            </template>

            <!-- 备注 -->
            <template slot="action" slot-scope="{ row }">
              <el-button
                size="small"
                v-if="row.momby3 === 'true'"
                :disabled="row.isdisabled"
                @click="detailData_change(row)"
                >删除</el-button
              >
            </template>
          </VTable>
        </div>
        <!-- 二次排料 -->
        <div v-show="activeName == '1'">
          <VTable
            :isBorder="true"
            ref="secondDataref"
            :columns="dischargecolumns3"
            @selection-change="handleSelectionChangesecond"
            isType="selection"
            :handleRow="false"
            height="57vh"
            :table-data="secondData"
          >
            <!-- 排料方式 -->
            <template slot="plfs" slot-scope="{ row }">
              {{ row.plfs == 0 ? "整体排料" : "分体排料" }}
            </template>
            <!-- 本次排料量 -->
            <template slot="momby10" slot-scope="{ row }">
              <el-input
                style="width: 96%"
                clearable
                maxlength="3"
                v-model.number="row.momby10"
                placeholder=""
                size="mini"
              ></el-input>
            </template>
          </VTable>
        </div>
      </el-form>
    </modals>
    <!-- json查看 -->
    <modals
      ref="modaljson"
      :button_show="false"
      modal_title="JSON查看"
      @cancellation="cancellation(3)"
      top="4vh"
      modal_width="60%"
    >
      <div style="height: 74vh; overflow: auto">
        <json-viewer
          :value="handleRowClickdata.sfjson"
          boxed
          :expand-depth="15"
          :copyable="copyable"
          theme="my-awesome-json-theme"
        ></json-viewer>
      </div>
    </modals>
    <!-- 材质代用 -->
     <EditMaterial ref="modalEdit" @saveclick="loadData"></EditMaterial>
  </div>
</template>

<script>
import axios from "axios";
import util from "@/utils/utils.js";
import modals from "@/components/modal/modal.vue";
import JsonViewer from "vue-json-viewer";
import EditMaterial from "./Editmaterial.vue"
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "HomeView",
  components: {
    modals,
    VTable,
    JsonViewer,EditMaterial
  },
  data() {
    return {
      queryidentifier:1,//  1：查询未分配给下料软件的任务和手动排料的未完成的任务            2：查询未分配给下料软件的任务和未手动排料的未任务
      mommaterial: "", //批量修改材质输入值
      copyable: {
        copyText: "复制JSON",
        copiedText: "JSON复制成功",
      },
      activeName: "0", //初次排料 二次排料
      FormrecordList: [], //排料记录表数据
      secondData: [], //二次排料数据
      secondDataids: [], //二次排料选中的数据
      fileList1: [], //切割文件
      fileList2: [], //套料文件
      attachmentId1: "",
      filename1: "",
      yclplnumber: "",
      attachmentId2: "",
      filename2: "",
      showAll: true, //收起/展开图标
      button_show: false, //是否开启弹窗底部按钮
      handleRowClickdata: {}, //主列表行点击数据
      // 主列表筛选条件
      queryVo: {
        datetime: [], //切割时间范围
        momby31: '', //开始时间
        momby32: '', //结束时间
        mommaterial: "", //材质
        momspecification: "", //规格
        momcreateeditcreatedby: "", //排料人
        momby1: "", //下发人
        momcreateeditcreatedon: "", //排料时间
        yclxx: "", //原材料信息
        xfsj: "", //下发时间
        xfzt:'', //下发状态 0未下发 1已下发
        momby2:'' //切割状态 0未否 1是
        // searchyear: "", //年度
        // searchmonth: [], //月度 多选
      },
      
      // 排版筛选条件
      typesetting: {
        momjobnumber: "", //工号
        momcompdrawno: "", //零件图号
        momcompdrawname: "", //零件名称
        mommaterial:'',//材质
        momspecification:'',//规格
        momweight:'', //单重
      },
      typesettingData: [], //排版列表的原数据
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      thefirsttimeData: [], //初次排料数据
      typesettingtids: [], //排版列表选中的数据
      detailData: [], //明细数据
      detailDataids: [], //明细列表选中的数据
      information: "", //原材料信息
      MaterialNumber: "", //原材料编号
      Layoutdrawingnumber: "", //排版图号
      modal_title:'',
      columns: [
         {
          label: "状态",
          align: "center",
          width: "100",
          slot: "xfzt",
        },
        {
          label: "排料人",
          width: "100",
          slot: "momcreateedit_CREATEDBY",
          align: "center",
        },
        {
          label: "排料时间",
          width: "150",
          prop: "momcreateedit_TIME",
          align: "center",
        },
        {
          label: "材质",
          width: "100",
          prop: "mommaterial",
          align: "center",
        },
        {
          label: "规格",
          width: "100",
          prop: "momspecification",
          align: "center",
        },
        {
          label: "原材料数量",
          width: "100",
          prop: "yclsl",
          align: "center",
        },
        {
          label: "原材料编号",
          width: "100",
          align: "center",
          prop: "yclbh",
        },
        {
          label: "原材料信息",
          width: "160",
          align: "center",
          prop: "yclxx",
        },
         {
          label: "代用材质",
          width: "160",
          align: "center",
          prop: "momby8",
        },
         {
          label: "代用原材料信息",
          width: "160",
          align: "center",
          prop: "momby9",
        },
        {
          label: "切割文件",
          align: "center",
          width: "120",
          prop: "wjmc1",
        },
        {
          label: "套料文件",
          align: "center",
          width: "120",
          prop: "wjmc2",
        },
        {
          label: "下发人",
          align: "center",
          width: "100",
          prop: "momby1",
        },
        {
          label: "下发时间",
          align: "center",
          width: "160",
          prop: "xfsj",
        },
        {
          label: "切割状态",
          align: "center",
          width: "100",
          slot: "momby2",
        },
        {
          label: "切割时间",
          align: "center",
          width: "160",
          prop: "momby3",
        },
        {
          label: "操作",
          align: "center",
          fixed: "right",
          width: "180",
          slot: "action",
        },
      ],
      columns2: [
        {
          label: "工号",
          prop: "momjobnumber",
          align: "center",
        },
        {
          label: "项目名称",
          prop: "momprojectname",
          align: "center",
        },
        {
          label: "零件图号",
          prop: "momcompdrawno",
          align: "center",
        },
        {
          label: "零件名称",
          prop: "momcompdrawname",
          align: "center",
        },
        {
          label: "材质",
          prop: "mommaterial",
          align: "center",
        },
        {
          label: "规格",
          prop: "momspecification",
          align: "center",
        },
        {
          label: "单重",
          prop: "momweight",
          align: "center",
        },
        {
          label: "计划数量",
          prop: "momblqty",
          align: "center",
        },
        {
          label: "已排数量",
          prop: "momplqty",
          align: "center",
        },
      ],
      dischargecolumns1: [
        {
          label: "排版方式",
          prop: "plfs",
          slot: "plfs",
          width: "120",
          align: "center",
        },
        {
          label: "单位排版比例",
          prop: "plbl",
          slot: "plbl",
          width: "120",
          align: "center",
        },
        {
          label: "本次排料量",
          slot: "mombcplqty",
          width: "120",
          align: "center",
        },
        {
          label: "设计数量",
          prop: "momblqty",
          align: "center",
        },
        {
          label: "已排数量",
          prop: "momplqty",
          align: "center",
        },
        {
          label: "工号",
          prop: "momjobnumber",
          align: "center",
        },
        {
          label: "项目名称",
          prop: "momprojectname",
          align: "center",
        },

        {
          label: "零件图号",
          prop: "momcompdrawno",
          align: "center",
        },
        {
          label: "零件名称",
          prop: "momcompdrawname",
          align: "center",
        },
        {
          label: "材质",
          prop: "mommaterial",
          align: "center",
        },
        {
          label: "规格",
          prop: "momspecification",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: "100",
          fixed: "right",
          align: "center",
        },
      ],
      dischargecolumns2: [
        {
          label: "排料序号",
          prop: "plxh",
          align: "center",
        },
        {
          label: "排料方式",
          slot: "plfs",
          align: "center",
        },
        {
          label: "零件图号",
          prop: "momcompdrawno",
          align: "center",
        },
        {
          label: "零件名称",
          prop: "momcompdrawname",
          align: "center",
        },
        {
          label: "材质",
          prop: "mommaterial",
          align: "center",
        },
        {
          label: "规格",
          prop: "momspecification",
          align: "center",
        },
        // {
        //   label: "下料尺寸",
        //   prop: "blanksize",
        //   width: "90",
        //   align: "center",
        // },

        {
          label: "设计数量",
          prop: "momblqty",
          align: "center",
        },
        {
          label: "计划排料量",
          prop: "momplqty",
          align: "center",
        },
        {
          label: "分拼号",
          slot: "momby5",
          width: "120",
          align: "center",
        },
        {
          label: "本次数量",
          slot: "mombcplqty",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: "100",
          align: "center",
        },
      ],
      materialList: [], //材质下拉数据
      dischargecolumns3: [
        {
          label: "工号",
          prop: "momjobnumber",
          align: "center",
        },
        {
          label: "零件图号",
          prop: "momcompdrawno",
          align: "center",
        },
        {
          label: "零件名称",
          prop: "momcompdrawname",
          align: "center",
        },
        {
          label: "材质",
          prop: "mommaterial",
          align: "center",
        },
        {
          label: "规格",
          prop: "momspecification",
          align: "center",
        },
        {
          label: "单重",
          prop: "momweight",
          align: "center",
        },
        {
          label: "计划排料总量",
          width: "120",
          prop: "momblqty",
          align: "center",
        },
        {
          label: "计划排料量",
          prop: "momplqty",
          align: "center",
        },
        {
          label: "排版方式",
          slot: "plfs",
          align: "center",
        },
        {
          label: "排料编号",
          prop: "plxh",
          align: "center",
        },
        {
          label: "分拼号",
          prop: "momby5",
          align: "center",
        },

        {
          label: "累计已排量",
          prop: "bcsjplqty",
          align: "center",
        },
        {
          label: "本次排料量",
          slot: "momby10",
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
      isPagination2: {
        pageNumber: 1,
        pageSize: 100,
        pageSizeOptions: [50,100,200, 300],
        total: 0,
      },
    };
  },
  computed: {
    // typesettingList() {
    //   return this.typesettingData.filter((item) => {
    //     let jobnumber = item.momjobnumber.toLowerCase().includes(this.typesetting.jobNumber.toLowerCase());
    //     let momcompdrawno = item.momcompdrawno.toLowerCase().includes(this.typesetting.momcompdrawno.toLowerCase());
    //     let momcompdrawname = item.momcompdrawname.toLowerCase().includes(this.typesetting.momcompdrawname.toLowerCase());
    //     let mommaterial = item.mommaterial.toLowerCase().includes(this.typesetting.mommaterial.toLowerCase());
    //     let momspecification = item.momspecification.toLowerCase().includes(this.typesetting.momspecification.toLowerCase());
    //     let momweight = item.momweight?item.momweight.toLowerCase().includes(this.typesetting.momweight.toLowerCase()):'';
    //     return jobnumber && momcompdrawno && momcompdrawname&& mommaterial&& momspecification&& momweight;
    //   });
    // },
  },
  watch: {},
  mounted() {
    
  },
  created() {
    // this.get_month(); //获取所有月份
    this.loadData(); //获取主页面数据
    this.get_material(); //获取材质数据
  },
  methods: {
    // 时间范围选择器改变事件
    datetimechange(e) {
      if(e){
         this.queryVo.momby31 = util.datachange2(e[0]);
         this.queryVo.momby32 = util.datachange2(e[1]);
      }else{
        this.queryVo.momby31 = '';
        this.queryVo.momby32 = '';
      }
      this.loadData(1);
    },
    // 初次排料明细删除事件
    detailData_change(row) {
      this.$confirm("确定要删除吗?", "温馨提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          const ids = this.detailData.filter(
            (item) => row.pbjlbid == item.pbjlbid
          );
          ids.forEach((item) => {
            this.detailData.forEach((items, index) => {
              if (item.pbjlbid == items.pbjlbid) {
                this.detailData.splice(index, 1);
              }
            });
          });
        })
        .catch(() => {});
    },
        // 详情分页条数
    sizePageSize(e) {
      this.isPagination2.pageSize = e;
      this.get_queryScOrderList();
    },
    // 详情分页点击
    currentnumber(e) {
      this.isPagination2.pageNumber = e;
      this.get_queryScOrderList();
    },
    // 获取材质下拉数据
    get_material() {
      let datas = {
        datalist: [],
        IsUsePagination: false,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/dgmomglhqyczglform_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          // console.log('获取材质下拉数据',res);
          if (res.status == 200) {
            if (
              res.data.returnValue.result &&
              res.data.returnValue.result.length
            ) {
              let uniqueArr = res.data.returnValue.result.filter(
                (item, index, self) =>
                  index ===
                  self.findIndex(
                    (t) => t.momMaterialQuality === item.momMaterialQuality
                  )
              );
              this.materialList = uniqueArr;
            }
          } else {
            this.materialList = [];
          }
        });
    },
    // 下发
    issueNcPlan(id,isStandaloneDb) {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/issueNcPlan106", { 
          id: id ,
          isStandaloneDb:isStandaloneDb
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message.success({ message: "下发成功！" });
              setTimeout(() => {
                this.loadData();
              }, 300);
            } else {
              this.$message.error({ message: res.data.info || "下发失败！" });
            }
          }
        });
    },

    // 1JSON查看  2撤回  3下发 4材质代用
    itemdata_change(row, type) {
      if (type == 1) {
        this.$refs.modaljson.handchange(true);
      } else if (type == 2) {
        this.$confirm("确定要撤回吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {})
          .catch(() => {});
      } else if (type == 3) {
         this.$msgbox({
            title: '温馨提示',
            message: `
              <div style="margin-bottom: 20px; font-size: 18px;">是否是立库下发?</div>
              <div style="font-size: 16px; letter-spacing: 1px;">
                <label style="margin-right: 20px; cursor: pointer;">
                  <input type="radio" name="isStandaloneDb" value="1" style="transform: scale(1.2); margin-right: 5px;">立库下发
                </label>
                <label style="cursor: pointer;">
                  <input type="radio" name="isStandaloneDb" value="0" checked style="transform: scale(1.2); margin-right: 5px;">平库下发
                </label>
              </div>
            `,
            showCancelButton: true,
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning',
            dangerouslyUseHTMLString: true, // 允许渲染HTML
            callback: (action, instance) => {
              if (action === 'confirm') {
                // 获取选中的单选框值
                const radio = instance.$el.querySelector('input[name="isStandaloneDb"]:checked');
                const isStandaloneDb = Number(radio.value); // 1:是 0:否
                this.issueNcPlan(row.id, isStandaloneDb);
              } else {
                // console.log('取消操作');
              }
            }
          });
        // this.$confirm("是否是立库下发?", "温馨提示", {
        //   confirmButtonText: "确定",
        //   cancelButtonText: "取消",
        //   type: "warning",
        // }).then(() => {
        //     this.issueNcPlan(row.id);
        // }).catch(() => {
        //   console.log('1', '')
        // });
      }else{
        this.$refs.modalEdit.init('', row);
      }
    },
    // 查询采用分体排料方式未排完的数据
    get_findPlJlMx() {
      this.secondData = [];
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/mom/PLGl/findPlJlMx", {})
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.secondData = res.data.data || [];
              this.secondData.forEach((item) => {
                item.totalnum = item.momplqty - item.bcsjplqty;
                item.momby10 = item.momplqty - item.bcsjplqty; //本次排料量 计划量-已排数量
              });
            } else {
              this.secondData = []; //清空数据
              this.$message({
                type: "error",
                message: res.data.msg || res.data.code,
              });
            }
          }
        });
    },
    // 1选择零件 2批量删除 3批量修改材质
    second_change(e) {
      if (e == 1) {
         this.typesettingData=[]
         this.isPagination2.pageNumber=1
        this.$refs.modalrenwu.handchange(true); //打开排版弹窗
        setTimeout(() => {
          this.get_queryScOrderList();
        }, 100);
      } else if (e == 2) {
        this.$confirm("确定要删除吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            this.secondDataids.forEach((item) => {
              this.secondData.forEach((items, index) => {
                if (item.id == items.id) {
                  this.secondData.splice(index, 1);
                }
              });
            });
          })
          .catch(() => {});
      } else {
        if (this.thefirsttimeData.length == 0) {
          this.$message({ message: "请先选择零件", type: "error" });
          return;
        }
        this.$confirm("确定要批量修改材质吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            this.thefirsttimeData.forEach((item) => {
              item.mommaterial = this.mommaterial;
            });
            if (this.detailData.length > 0) {
              this.detailData.forEach((item) => {
                item.mommaterial = this.mommaterial;
              });
            }

            this.mommaterial = "";
          })
          .catch(() => {});
      }
    },
    // tab切换
    handleClick(tab, event) {
      this.activeName = tab.index;
      this.$nextTick(() => {
        this.$refs.secondDataref.$refs.multipleTable.doLayout();
      });
      this.$forceUpdate();
    },
    // 表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 上传图片 请求后台接口
    async uploadimg(file, nums) {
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
          that.fileList1 = []; //清空数据
          that.$refs.rawmateriauploadref1.clearFiles();
          that.fileList2 = []; //清空数据
          that.$refs.rawmateriauploadref2.clearFiles();
          if (res.status == 200) {
            if (nums == 1) {
              that.attachmentId1 = res.data;
              that.filename1 = file.file.name;
            } else {
              that.attachmentId2 = res.data;
              that.filename2 = file.file.name;
            }

            that.$message({ message: "文件上传成功！", type: "success" });
          }
        })
        .catch(function (err) {
          that.$message({ message: "文件上传失败！", type: "error" });
          let loadingInstance = that.$Loading.service();
          that.$nextTick(() => {
            loadingInstance.close();
          });
          that.fileList1 = []; //清空数据
          that.$refs.rawmateriauploadref1.clearFiles();
          that.fileList2 = []; //清空数据
          that.$refs.rawmateriauploadref2.clearFiles();
        });
    },
    //上传套料文件按钮
    UploadImage2(file) {
      let name = file.file.name.split(".");
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["dxf", "DXF"].some((item) => item === types);
      // if (!fileType) {
      //   this.$message.error("格式错误！请重新选择dxf格式的文件");
      //   this.fileList2 = []; //清空数据
      //   return;
      // }
      if (file.file.name == this.filename1) {
        this.fileList2 = []; //清空数据
        this.$message.error("文件名不能重复！");
        return;
      }
      this.get_wjmcCFJC(file, 2);
      // this.uploadimg(file,2)
    },
    //上传切割文件按钮
    UploadImage1(file) {
      let name = file.file.name.split(".");
      const types = name[name.length - 1]; //获取文件后缀 GNC、TXT
      const fileType = ["GNC", "TXT", "gnc", "txt"].some(
        (item) => item === types
      );
      // if (!fileType) {
      //   this.$message.error("格式错误！请重新选择GNC、TXT格式的文件");
      //   this.fileList1 = []; //清空数据
      //   return;
      // }
      if (file.file.name == this.filename2) {
        this.fileList1 = []; //清空数据
        this.$message.error("文件名不能重复！");
        return;
      }
      // this.uploadimg(file,1)
      this.get_wjmcCFJC(file, 1);
    },
    // 校验排料文件
    get_wjmcCFJC(file, nums) {
      let ids = [];
      this.selectData.forEach((item) => {
        ids.push(item.id);
      });
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/mom/PLGl/wjmcCFJC/" + file.file.name,
          {}
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              setTimeout(() => {
                this.uploadimg(file, nums);
              }, 100);
            } else {
              this.fileList1 = []; //清空数据
              this.$message({
                type: "error",
                message: res.data.msg || res.data.code,
              });
            }
          }
        });
    },
    // 原材料数量输入
    yclplnumberblur() {
      if (!this.yclplnumber) {
        this.yclplnumber = 1;
      }
    },
    // 选择排版方式事件
    plfs_change(row) {
      if (row.plfs == 1) {
        row.plbl = "";
      } else {
        row.plbl = 1;
      }
    },
    // 判断本次数量
    checkArray(arr) {
      let maxNums = {};
      // 遍历数组，更新每个 id 对应的 num 最大值
      for (let item of arr) {
        if (!maxNums[item.componentorderbatchid]) {
          maxNums[item.componentorderbatchid] = item.mombcplqty;
        } else {
          maxNums[item.componentorderbatchid] = Math.max(
            maxNums[item.componentorderbatchid],
            item.mombcplqty
          );
        }
      }
      // 遍历存储最大值的对象，检查是否有 id 对应的最大值不大于 0
      for (let componentorderbatchid in maxNums) {
        if (maxNums[componentorderbatchid] <= 0) {
          return false;
        }
      }
      return true;
    },
    // 清除明细数据
    del_detaildata(row) {
      let arr = [];
      this.detailData.forEach((item, index) => {
        if (row.id == item.id) {
          arr.push(item.id);
        }
      });
      arr.forEach((items) => {
        this.detailData.forEach((item, index) => {
          if (items == item.id) {
            this.detailData.splice(index, arr.length);
          }
        });
      });
    },
    // 明细列表行操作
    item_change(row, type) {
      if (type == 1) {
        if (row.plfs == "" || row.plfs == null) {
          this.$message.error({ message: "请选择排料方式！" });
          return;
        }
        if (row.plbl < 1) {
          this.$message.error({ message: "单位排版比例不能小于1！" });
          return;
        }
        if (row.mombcplqty < 1) {
          this.$message.error({ message: "本次排料量不能小于1！" });
          return;
        }
        for (let index = 0; index < this.detailData.length; index++) {
          const item = this.detailData[index];
          if (
            row.id == item.id &&
            row.plfs == item.plfs &&
            row.plbl == item.plbl
          ) {
            this.$message.error({
              message: "同一个备料计划不能出现相同的，排料方式和排料比例",
            });
            return;
          }
        }
        // if(Number(row.plbl)>Number(row.qty)){
        //   this.$message.error({ message: "排版比例不能大于设计数量"+row.qty }); return
        // }
        // this.del_detaildata(row);
        if (row.momplqty > 0) {
          this.get_buildPbList(row);
        } else {
          this.get_buildPbList(row);
        }
      } else {
        this.del_detaildata(row);
      }
    },
    // 获取所有月份  当前年 月
    get_month() {
      var dataArr = [];
      var data = new Date();
      let currentYear = data.getFullYear(); // 获取当前的年
      let currentMonth = data.getMonth() + 1; // 获取当前的月份
      this.queryVo.searchyear = data.getTime();
      this.queryVo.searchmonth = [currentMonth];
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
    // 弹窗取消 1排版关闭 2排料关闭 3JSON弹窗关闭
    cancellation(e) {
      if (e == 1) {
        this.typesettingData = [];
        this.$refs.modalrenwu.handchange(false);
        this.isPagination2.pageNumber=1
        this.typesetting=util.resetForm(this.typesetting);
        // this.loadData();
      } else if (e == 2) {
        this.activeName = "0"; //默认显示初次排料tab
        this.information = ""; //清空原材料信息
        this.MaterialNumber = ""; //清空原材料编号
        this.Layoutdrawingnumber = ""; //排版图号
        this.yclplnumber = 1;
        this.thefirsttimeData = []; //清空排料第一个列表
        this.attachmentId1 = "";
        this.filename1 = "";
        this.attachmentId2 = "";
        this.filename2 = "";
        this.detailData = []; //清空明细数据
        this.secondData = []; //清空二次排料列表
        this.$refs.modalpailiao.handchange(false);
      } else {
        this.$refs.modaljson.handchange(false);
      }
    },
    // 二次排料提交
    updatePlJlMx(secondDataarr) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/mom/PLGl/updatePlJlMx", secondDataarr)
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({ type: "success", message: res.data.msg });
              setTimeout(() => {
                this.get_findPlJlMx();
              }, 200);
            } else {
              this.$message({
                type: "error",
                message: res.data.msg || "二次排料提交失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 弹窗确定 1排版 2排料
    saveclick(e) {
      if (e == 1) {
        if (this.typesettingtids.length == 0) {
          this.$message.error({ message: "请选择数据后再确认！" });
          return;
        }
        // let [mrl, thick, ids] = [
        //   this.typesettingtids[0].mrl,
        //   this.typesettingtids[0].thick,
        //   [],
        // ];
        // for (let index = 0; index < this.typesettingtids.length; index++) {
        //   if (
        //     this.typesettingtids[index].mrl != mrl ||
        //     this.typesettingtids[index].thick != thick
        //   ) {
        //     this.$message.error({
        //       message: "必须是同材质，同厚度的数据才可以操作！",
        //     });
        //     return;
        //   }
        //   if (
        //     this.typesettingtids[index].plfs != null &&
        //     this.typesettingtids[index].plbl != null
        //   ) {
        //     ids.push(this.typesettingtids[index]);
        //   }
        // }
        // this.yclplnumber = 1;
        if(this.queryidentifier==1){
           this.thefirsttimeData = this.thefirsttimeData.concat(
            this.typesettingtids
          );
           this.$refs.modalrenwu.handchange(false);
           this.typesetting=util.resetForm(this.typesetting);
           this.typesettingData = [];
        }else{
          let loadingInstance = this.$Loading.service();
           this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/PLGl/syncBlPlanToXS",{
            id:this.typesettingtids.map(item=>item.id).join(","),
           }).then((res) => {
            this.$nextTick(() => {loadingInstance.close();});
            if (res.status == 200) {
              if (res.data.code == 200) {
                this.$message({ type: "success", message: res.data.msg });
                this.typesettingData=[]
                this.typesetting=util.resetForm(this.typesetting);
                this.$refs.modalrenwu.handchange(false);
              } else {
                this.$message({
                  type: "error",
                  message: res.data.msg || "提交失败！" + res.data.code,
                });
              }
            }
          });
        }
        // if (ids.length > 0) {
        // setTimeout(() => {
          // this.get_buildPbList(ids);
        // }, 100);
        // }
      } else {
        // activeName==1就走二次排料保存 0就是初次排料
        if (this.activeName == 1) {
          if (this.secondDataids.length == 0) {
            this.$message.error({ message: "请选择需要保存的数据" });
            return;
          }
          const secondDataarr = this.secondDataids.filter((item) => item.momby10);
          if (secondDataarr.length == 0) {
            this.$message.error({ message: "请至少填写一个本次排料量!" });
            return;
          }
          for (let index = 0; index < this.secondDataids.length; index++) {
            const item = this.secondDataids[index];
            if (item.momby10 > item.totalnum) {
              this.$message.error({
                message:
                  "第" +
                  (index + 1) +
                  "条数据的，本次排料量不能大于" +
                  item.totalnum,
              });
              return;
            }
          }
          this.updatePlJlMx(secondDataarr);
          return;
        }
        if (this.detailData.length == 0) {
          this.$message.error({ message: "暂无可保存的数据" });
          return;
        }
        if (this.information == "") {
          this.$message.error({ message: "请输入长宽高" });
          return;
        }
        if (this.yclplnumber == "") {
          this.$message.error({ message: "请输入原料数量" });
          return;
        }
        if (this.attachmentId1 == "") {
          this.$message.error({ message: "请上传切割文件" });
          return;
        }
        if (this.attachmentId2 == "") {
          this.$message.error({ message: "请上传套料文件" });
          return;
        }
        let arrlist = [];
        for (let index = 0; index < this.detailData.length; index++) {
          const item = this.detailData[index];
          if (item.plfs == 1 && !item.momby5) {
            this.$message.error({
              message: "请输入第" + (index + 1) + "行的分拼号",
            });
            return;
          } else {
            if (!item.isdisabled) {
              arrlist.push(item);
            }
          }
        }

        if (!this.checkArray(arrlist)) {
          this.$message.error({
            message: "每一组数据的本次数量必须有一个大于0！",
          });
          return;
        }
        for (let index = 0; index < this.detailData.length; index++) {
          let item = this.detailData[index];
          if (!item.isdisabled) {
            // let nums = Number(item.momblqty) - Number(item.momplqty);
            // if (item.mombcplqty > nums) {
            // this.$message.error({
            //   message: "第" + (index + 1) + "行的本次数量不能大于" + nums,
            // });
            // return;
            // }else{
            item.mombcplqty = item.mombcplqty || 0;
            // }
          }
        }
        let loadingInstance = this.$Loading.service();
        this.information = util.trim(this.information);
        this.Layoutdrawingnumber = util.trim(this.Layoutdrawingnumber);
        this.MaterialNumber = util.trim(this.MaterialNumber);
        this.detailData.forEach((item) => {
          (item.wjmc1 = this.filename1 || ""),
            (item.wjid1 = this.attachmentId1),
            (item.wjmc2 = this.filename2 || ""),
            (item.wjid2 = this.attachmentId2);
          (item.yclxx = this.information),
            (item.yclbh = this.MaterialNumber),
            (item.yclsl = this.yclplnumber);
        });
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/mom/PLGl/savePlJlInfoList",
            this.detailData
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status == 200) {
              if (res.data.code == 200) {
                this.$message({ type: "success", message: res.data.msg });
                this.cancellation(2); //关闭弹窗清空数据
                setTimeout(() => {
                  this.loadData(1); //刷新查询生产订单
                }, 200);
              } else {
                this.$message({
                  type: "error",
                  message: res.data.msg || "提交失败！" + res.data.code,
                });
              }
            }
          });
      }
    },
    // 构建排料数据明细
    get_buildPbList(row) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/mom/PLGl/buildPbList/" + row.mombcplqty,
          row
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              if (res.data.data && res.data.data.length > 0) {
                res.data.data.forEach((item) => {
                  item.momblqty = item.momblqty || 0; //设计数量如果是null默认给0
                  item.momplqty = item.momplqty || 0; //已排数量如果是null默认给0
                  // 判断设计数量-已排数量是否可以输入
                  // if (Number(item.momblqty) - Number(item.momplqty) > 0) {
                  //   item.isdisabled = false;
                  // } else {
                  //   item.isdisabled = true;
                  // }
                });
                this.detailData = [...this.detailData, ...res.data.data];
              }
            } else {
              this.$message({
                type: "error",
                message: res.data.msg || "查询失败！" + res.data.code,
              });
            }
          }
        });
    },
    queryChange(){
      this.isPagination2.pageNumber=1
      this.get_queryScOrderList()
    },
    // 查询生产订单
    get_queryScOrderList() {
      let ids = [];
      this.selectData.forEach((item) => {
        ids.push(item.id);
      });
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/PLGl/queryBlPlanList/"+this.queryidentifier+'/'+this.isPagination2.pageNumber+'/'+this.isPagination2.pageSize, this.typesetting)
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              let arrlist = [];
              if (res.data.data && res.data.data.length > 0) {
                // if(this.queryidentifier==1){
                  res.data.data.forEach((item) => {
                  item.momweight=item.momweight || '0';
                   item.mommaterial = item.mommaterial||''
                   item.momspecification = item.momspecification||''
                  // 判断是否是整体排版 是的话就默认比例1 0整体 1分体
                  if (item.plfs == 1) {
                    item.plbl = 1;
                  }
                  // 判断是否是分体排版 是的话就禁用确定 取消按钮
                  item.isdisabled = item.plfs == 0 ? true : false;
                });
                const detailIds = new Set(
                  this.thefirsttimeData.map((item) => item.id)
                );
                arrlist = res.data.data.filter(
                  (items) => !detailIds.has(items.id)
                );
                // }
              }
              this.isPagination2.total = Number(res.data.totality);
              this.typesettingData = this.thefirsttimeData.length > 0 ? arrlist : res.data.data;
            } else {
              this.typesettingData = [];
              this.$message({
                type: "error",
                message: res.data.msg || "查询失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 查询排料操作的备料计划明细
    queryPlCzMxList(row) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/mom/PLGl/queryPlCzMxList", {
          id: row.id,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.FormrecordList = res.data.data || [];
            } else {
              this.$message({
                type: "error",
                message:
                  res.data.msg ||
                  "查询排料操作的备料计划明细失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 获取主列表数据方法
    loadData(e) {
      this.queryVo = util.funtrim(this.queryVo);
      this.queryVo.xfsj = this.queryVo.xfsj
        ? util.datachange2(this.queryVo.xfsj)
        : "";
      this.queryVo.momcreateeditcreatedon = this.queryVo.momcreateeditcreatedon
        ? util.datachange2(this.queryVo.momcreateeditcreatedon)
        : "";
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      let datas = {
        mommaterial: this.queryVo.mommaterial, //材质
        momspecification: this.queryVo.momspecification, //规格
      };
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/mom/PLGl/queryPlanList/" +
            this.isPagination.pageNumber +
            "/" +
            this.isPagination.pageSize,
          this.queryVo
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            this.handleRowClickdata = {}; //清空行点击事件的数据
            this.FormrecordList = []; //清空明细表数据
            if (res.data.code == 200) {
              if(res.data.data){
                res.data.data.forEach((item)=>{
                  item.xfsj=item.xfsj||''
                  item.xfzt=item.xfsj
                })
              }
              this.tableData = res.data.data || [];
              this.isPagination.total = res.data.totality
                ? Number(res.data.totality)
                : 0;
            } else {
              this.isPagination.total = 0;
              this.tableData = [];
              this.$message({
                type: "error",
                message: res.data.msg || "查询失败！" + res.data.code,
              });
            }
          } else {
            this.tableData = [];
          }
        });
    },
    // 撤回
    chPlanList(ids) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/mom/PLGl/chPlanList", {
          id: ids.join(","),
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message.success({ message: "撤回成功！" });
              setTimeout(() => {
                this.loadData();
              }, 300);
            } else {
              this.$message.error({
                message: res.data.msg || "撤回失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 1排料 2撤回 3同步下料软件
    inspectclick(e) {
      if (e == 1) {
        this.modal_title="排版"
        this.queryidentifier=1
        this.yclplnumber = 1; //原材料数量默认1
        this.$refs.modalpailiao.handchange(true); //打开排料弹窗
        setTimeout(() => {
          this.get_findPlJlMx(); //查询二次排料的数据
        }, 100);
      } else if(e==2){
        let ids = [];
        for (let index = 0; index < this.selectData.length; index++) {
          const item = this.selectData[index];
          if (item.xfsj) {
            this.$message.error({
              message: "已下发的数据不能撤回，请重新选择!",
            });
            return;
          }
          ids.push(item.id);
        }
        this.$confirm("确定要撤回吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            this.chPlanList(ids);
          })
          .catch(() => {});
      }else{
        this.modal_title="同步下料软件"
        this.queryidentifier=2
        this.isPagination2.pageNumber=1
        // this.typesettingList=[]
        this.$refs.modalrenwu.handchange(true); //打开排版弹窗
        setTimeout(() => {
          this.get_queryScOrderList(); //打开排版弹窗
        }, 100);
      }
    },
    // 主列表行点击事件
    handleRowClick(row) {
      //  if (!row.isChecked) {
      // this.tableData.map((item) => {
      //   if (item.id != row.id) {
      //     this.$set(item, "isChecked", false);
      //   } else {
      //     this.$set(item, "isChecked", true);
      //   }
      // });
      // }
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
    // 主列表获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e;
      if (e && e.length > 0) {
        this.queryPlCzMxList(e[e.length - 1]);
      }
    },
    // 排版列表获取选中的ids
    handleSelectionChange2(e) {
      this.typesettingtids = e;
    },
    // 明细列表获取选中的ids
    handleSelectionChange3(e) {
      this.detailDataids = e;
    },
    // 二次排料列表选中的数据
    handleSelectionChangesecond(e) {
      this.secondDataids = e;
    },
  },
};
</script>
<style scoped>
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 15px 15px 15px;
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
