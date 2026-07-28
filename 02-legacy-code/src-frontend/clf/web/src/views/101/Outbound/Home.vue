<template>
  <div id="vueapp">
    <!-- 切换tab -->
    <div class="header_div">
      <div
        :class="tabbarindex == index ? 'header_title_action' : 'header_title'"
        @click="tabbarclick(index)"
        v-for="(item, index) in tabbar"
        :key="index"
      >
        {{ item }}
      </div>
    </div>
    <el-col :span="24">
      <el-form
        size="mini"
        :inline="true"
        :model="formInline"
        class="demo-form-inline"
      >
        <div class="flex headerpadding">
          <div
            class="fx"
            style="flex-wrap: wrap; width: 97%; margin: auto; padding: 10px"
          >
            <div class="flex header_view">
              <div>
                单据编号：
                <el-input
                  style="width: 130px"
                  v-model="formInline.momnumber"
                  clearable
                  @keyup.enter.native="search_click(1)"
                  placeholder="单据编号"
                  size="mini"
                ></el-input>
              </div>
            </div>
            <div class="flex header_view">
              <div>
                出库仓库：
                <el-input
                  style="width: 130px"
                  v-model="formInline.momwarehousingwarehouse"
                  clearable
                  @keyup.enter.native="search_click(1)"
                  placeholder="出库仓库"
                  size="mini"
                ></el-input>
              </div>
            </div>
            <div class="flex header_view">
              <div>
                部门：
                <el-input
                  style="width: 130px"
                  v-model="formInline.mombranch"
                  clearable
                  @keyup.enter.native="search_click(1)"
                  placeholder="部门"
                  size="mini"
                ></el-input>
              </div>
            </div>
            <div class="flex header_view">
              <div>
                班组：
                <el-input
                  style="width: 130px"
                  v-model="formInline.mommaterialcode"
                  clearable
                  @keyup.enter.native="search_click(1)"
                  placeholder="班组"
                  size="mini"
                ></el-input>
              </div>
            </div>
            <div class="flex header_view">
              <div>
                经手人：
                <el-input
                  style="width: 130px"
                  v-model="formInline.momhandledby"
                  clearable
                  @keyup.enter.native="search_click(1)"
                  placeholder="经手人"
                  size="mini"
                ></el-input>
              </div>
            </div>
            <div class="flex header_view">
              <div>
                物料编号：
                <el-input
                  style="width: 130px"
                  v-model="formInline.mominspectioncode"
                  clearable
                  @keyup.enter.native="search_click(1)"
                  placeholder="物料编号"
                  size="mini"
                ></el-input>
              </div>
            </div>
            <div class="flex header_view">
              <div>
                单据状态：
                <el-select
                  clearable
                  style="width: 147px"
                  v-model="formInline.momdocumentstatus"
                  filterable
                  @change="search_click"
                  placeholder="单据状态"
                >
                  <el-option label="全部" value="3"></el-option>
                  <el-option label="已完成" value="1"></el-option>
                  <el-option label="草稿" value="0"></el-option>
                  <el-option label="已红冲" value="2"></el-option>
                </el-select>
              </div>
            </div>
            <div class="flex header_view">
              <div>
                日期筛选：
                <el-date-picker
                  v-model="datatime"
                  format="yyyy年MM月dd日"
                  type="daterange"
                  @change="datachange"
                  range-separator="至"
                  start-placeholder="开始日期"
                  end-placeholder="结束日期"
                >
                </el-date-picker>
              </div>
            </div>
          </div>
          <div style="display: flex">
            <el-form-item>
              <el-button
                type="primary"
                icon="el-icon-search"
                size="mini"
                @click="search_click"
                >查询</el-button
              >
            </el-form-item>
            <el-form-item>
              <el-button type="primary" size="mini" @click="resetting"
                >重置</el-button
              >
            </el-form-item>
          </div>
        </div>
      </el-form>
    </el-col>
    <el-main>
      <el-row>
        <!-- 新增  编辑  删除 导出-->
        <el-col :span="24">
          <div
            style="
              display: flex;
              align-items: center;
              justify-content: space-between;
            "
          >
            <div class="headertitle">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <div
                style="font-weight: 500; font-size: 20px"
                v-if="tabbarindex == 0"
              >
                出库明细
              </div>
              <div
                style="font-weight: 500; font-size: 20px"
                v-if="tabbarindex == 1"
              >
                报损明细
              </div>
              <div>出库总数量：{{ totalnumber || 0 }}</div>
              <div>出库总长度/m：{{ totallength || 0 }}</div>
            </div>
            <div>
              <el-form size="mini" :inline="true" class="demo-form-inline">
                <el-button type="primary" size="mini" @click="header_event(1)"
                  >新增出库</el-button
                >
                <el-button
                  type="primary"
                  size="mini"
                  :disabled="ids.length <= 0"
                  @click="header_event(2)"
                  >编辑</el-button
                >
                <el-button
                  type="primary"
                  size="mini"
                  :disabled="ids.length <= 0"
                  @click="header_event(3)"
                  >复制</el-button
                >
              </el-form>
            </div>
          </div>
        </el-col>
        <!-- 表格 -->
        <el-col :span="24" style="padding-top: 20px">
          <VTable
            :isBorder="true"
            isType="selection"
            :loading="loading"
            :columns="columns"
            height="60vh"
            :table-data="tableData"
            :isPagination="isPagination"
            @handlePageSize="handlePageSize"
            @handlePageNumber="handlePageNumber"
            @selection-change="handleSelectionChange"
          >
            <template slot="momdocumenttype" slot-scope="{ row }">
              <span
                type="success"
                v-if="row.momdocumenttype == '2'"
                size="small"
                effect="dark"
                >正常出库</span
              >
              <span v-else>报损出库</span>
            </template>
            <template slot="momassignmentgroup" slot-scope="{ row }">
              <span>{{
                !row.momassignmentgroup ? "-" : row.momassignmentgroup
              }}</span>
            </template>
            <template slot="momworkorderremarks" slot-scope="{ row }">
              <span>{{
                !row.momworkorderremarks ? "-" : row.momworkorderremarks
              }}</span>
            </template>
            <template slot="momdocumentstatus" slot-scope="{ row }">
              <el-tag
                v-if="row.momdocumentstatus == '0'"
                size="small"
                type=""
                effect="dark"
                >草稿</el-tag
              >
              <el-tag
                v-if="row.momdocumentstatus == '1'"
                size="small"
                type="success"
                effect="dark"
                >已完成</el-tag
              >
              <el-tag
                v-if="row.momdocumentstatus == '2'"
                size="small"
                type="danger"
                effect="dark"
                >已红冲</el-tag
              >
            </template>
            <template slot="action" slot-scope="{ row }">
              <el-button
                type="primary"
                @click.stop="HistoricalView(row)"
                size="mini"
                >查看</el-button
              >
            </template>
          </VTable>
        </el-col>
      </el-row>
    </el-main>
    <!-- 
        新增 编辑 出库 报损
        modal_title:弹窗标题
        modal_width:弹窗宽度
        cancellation:取消事件
        save:保存事件
      -->
    <modals
      ref="modal"
      :modal_title="modal_title"
      save_title="保 存"
      @cancellation="cancellation"
      @savedraft="savedraft"
      savedraftshow="true"
      modal_width="90%"
      @save="saveclick"
    >
      <div style="position: absolute; top: 40px">
        单据编号<span class="xingxing">*</span>：
        <span style="color: #169bd5">{{ formdata.momnumber }}</span>
      </div>
      <div class="modal_header_view">
        <div
          v-if="tabbarindex == 1"
          style="position: absolute; top: 33px; left: 240px"
        >
          出库单位<span class="xingxing">*</span>：
          <el-input
            clearable
            v-model="formdata.momwarehousingunit"
            placeholder="出库单位"
            style="width: 150px"
            maxlength="20"
            size="small"
          ></el-input>
        </div>
        <div class="modal_header">
          单据类型<span class="xingxing">*</span>：<span>{{
            formdata.momdocumenttype
          }}</span>
        </div>
        <div class="modal_header">
          出库仓库<span class="xingxing">*</span>：<span>{{
            formdata.momwarehousingwarehouse
          }}</span>
        </div>
        <div class="modal_header" style="display: flex">
          所属部门<span class="xingxing">*</span>：
          <div style="width: 120px">
            {{ formdata.mombranch }}
          </div>
        </div>
        <div class="modal_header">
          所属作业组<span class="xingxing">*</span>：<span>{{
            formdata.momassignmentgroup == "null"
              ? "暂无作业组"
              : formdata.momassignmentgroup
          }}</span>
        </div>
        <div class="modal_header">
          经手人<span class="xingxing">*</span>：<span>{{
            formdata.momhandledby
          }}</span>
        </div>
        <div class="modal_header" style="display: flex; width: 240px">
          <div>单据时间<span class="xingxing">*</span>：</div>
          <el-date-picker
            v-model="formdata.momdocumenttime"
            type="date"
            size="small"
            style="width: 140px"
            placeholder="选择日期"
          >
          </el-date-picker>
        </div>
      </div>
      <div
        style="
          display: flex;
          align-items: center;
          justify-content: space-between;
        "
      >
        <div style="display: flex; align-items: center" v-if="formdata.id">
          <div class="yuan">
            <div></div>
            未红冲
          </div>
          <div class="yuan" style="color: #409eff">
            <div style="background: #409eff"></div>
            被红冲
          </div>
          <div class="yuan" style="color: red">
            <div style="background: red"></div>
            已红冲
          </div>
        </div>
        <div v-else></div>
        <div>
          <el-form size="mini" :inline="true" class="demo-form-inline">
            <el-button
              type="primary"
              size="mini"
              v-if="formdata.id"
              @click="delorder"
              >删除单据</el-button
            >
            <el-button
              type="primary"
              size="mini"
              @click="AddLine"
              v-preventReClick
              >新增行</el-button
            >
            <el-button
              type="primary"
              size="mini"
              :disabled="idslist.length <= 0"
              @click="delLine"
              >删除行</el-button
            >
          </el-form>
        </div>
      </div>
      <!-- 表格数据 -->
      <!-- 表格数据 -->
      <el-table
        :data="popuptableData"
        border
        height="320px"
        :cell-style="cellstyle"
        ref="multipleTableadd"
        @selection-change="(e) => handleSelectionChangeadd(e)"
        :summary-method="getSummaries"
        show-summary
        style="width: 100%; margin-top: 20px"
      >
        <el-table-column type="selection" width="55"> </el-table-column>
        <el-table-column type="index" align="center" label="序号" width="50">
          <template slot-scope="row">
            <span>{{ row.$index + 1 }}</span>
          </template>
        </el-table-column>
        <el-table-column
          align="center"
          prop="momproductname"
          label="物料名称"
          width="240"
        >
          <template slot-scope="row">
            <el-select
              @change="momproductnamechange(row.$index)"
              v-model="row.row.momproductname"
              size="small"
              :disabled="row.row.momredflushstate == '0' ? false : true"
              filterable
              placeholder="物料名称"
            >
              <el-option
                v-for="(item, indexs) in mommaterialnamedata"
                :key="indexs"
                :label="item.mommaterialname"
                :value="item.id"
              ></el-option>
            </el-select>
          </template>
        </el-table-column>
        <el-table-column
          prop="momproductnumber"
          align="center"
          width="140"
          label="物料编号"
        >
        </el-table-column>
        <el-table-column
          prop="mominspectioncode"
          align="center"
          width="180"
          label="检验编码/长度"
        >
          <template slot-scope="scope">
            <el-select
              @change="codelist_click(scope.$index)"
              v-model="scope.row.mominspectioncode"
              size="small"
              :disabled="scope.row.momredflushstate == '0' ? false : true"
              filterable
              placeholder="物料名称"
            >
              <el-option
                v-for="(item, indexs) in scope.row.codelist"
                :key="indexs"
                :label="item.mominspectioncode"
                :value="item.mominspectioncode"
              ></el-option>
            </el-select>
          </template>
        </el-table-column>
        <el-table-column
          prop="mommaterialquality"
          width="75"
          align="center"
          label="材质"
        >
        </el-table-column>
        <el-table-column
          prop="momdiameter"
          width="75"
          align="center"
          label="外径"
        >
        </el-table-column>
        <el-table-column
          prop="momwallthickness"
          align="center"
          width="75"
          label="壁厚"
        >
        </el-table-column>
        <el-table-column prop="momunit" align="center" width="75" label="单位">
        </el-table-column>
        <el-table-column
          prop="momphysicalinventory"
          align="center"
          width="75"
          label="库存"
        >
        </el-table-column>
        <el-table-column
          prop="momquantity"
          align="center"
          width="110"
          label="数量"
        >
          <template slot-scope="scope">
            <el-input
              :disabled="scope.row.momredflushstate == '0' ? false : true"
              size="small"
              v-model="scope.row.momquantity"
              placeholder="数量"
              type="text"
              oninput="value=value.replace(/[^\d]/g,'')"
            ></el-input>
          </template>
        </el-table-column>
        <el-table-column
          prop="momlength"
          align="center"
          width="80"
          label="长度/m"
        >
        </el-table-column>
        <el-table-column
          prop="momjobnumber"
          align="center"
          width="130"
          label="工号"
        >
          <template slot-scope="scope">
            <el-input
              size="small"
              :disabled="scope.row.momredflushstate == '0' ? false : true"
              clearable
              v-model="scope.row.momjobnumber"
              placeholder="工号"
            ></el-input>
          </template>
        </el-table-column>
        <el-table-column
          prop="momcomponentdrawingno"
          width="140"
          align="center"
          label="部件图号"
        >
          <template slot-scope="scope">
            <el-input
              size="small"
              :disabled="scope.row.momredflushstate == '0' ? false : true"
              clearable
              v-model="scope.row.momcomponentdrawingno"
              placeholder="部件图号"
            ></el-input>
          </template>
        </el-table-column>
        <el-table-column
          prop="momnotes"
          align="center"
          width="200"
          label="备注"
        >
          <template slot-scope="scope">
            <el-input
              size="small"
              :disabled="scope.row.momredflushstate == '0' ? false : true"
              clearable
              v-model="scope.row.momnotes"
              placeholder="备注"
            ></el-input>
          </template>
        </el-table-column>
      </el-table>
      <el-form>
        <div style="padding-top: 20px"></div>
        <el-form-item label="工单备注">
          <el-input
            style="width: 94%"
            clearable
            v-model="formdata.momworkorderremarks"
            placeholder="工单备注"
          ></el-input>
        </el-form-item>
      </el-form>
      <div class="wxts">
        温馨提示：点击存草稿后本单据可以修改删除，点击保存后本单据将不允许修改删除
      </div>
    </modals>
    <!-- 查看历史记录 出库 报损 -->
    <el-dialog
      :title="modal_title"
      :visible.sync="history_show"
      width="90%"
      :close-on-click-modal="false"
      :show-close="true"
      :before-close="history_close"
      top="4vh"
      center
    >
      <div style="position: absolute; top: 40px">
        单据编号<span class="xingxing">*</span>：
        <span style="color: #169bd5">{{ formdata.momnumber }}</span>
      </div>
      <div class="modal_header_view">
        <div
          v-if="tabbarindex == 1"
          style="position: absolute; top: 33px; left: 240px"
        >
          出库单位<span class="xingxing">*</span>：
          <el-input
            clearable
            v-model="formdata.momwarehousingunit"
            placeholder="出库单位"
            style="width: 150px"
            maxlength="20"
            size="small"
          ></el-input>
        </div>
        <div class="modal_header">
          单据类型<span class="xingxing">*</span>：<span>{{
            formdata.momdocumenttype
          }}</span>
        </div>
        <div class="modal_header">
          出库仓库<span class="xingxing">*</span>：<span>{{
            formdata.momwarehousingwarehouse
          }}</span>
        </div>
        <div class="modal_header" style="display: flex">
          所属部门<span class="xingxing">*</span>：
          <div style="width: 120px">
            {{ formdata.mombranch }}
          </div>
        </div>
        <div class="modal_header">
          所属作业组<span class="xingxing">*</span>：<span>{{
            formdata.momassignmentgroup == "null"
              ? "暂无作业组"
              : formdata.momassignmentgroup
          }}</span>
        </div>
        <div class="modal_header">
          经手人<span class="xingxing">*</span>：<span>{{
            formdata.momhandledby
          }}</span>
        </div>
        <div class="modal_header" style="display: flex; width: 240px">
          <div>
            单据时间<span class="xingxing">*</span>：{{
              formdata.momdocumenttime
            }}
          </div>
        </div>
      </div>
      <div
        style="
          display: flex;
          align-items: center;
          justify-content: space-between;
        "
      >
        <div style="display: flex; align-items: center">
          <div class="yuan">
            <div></div>
            未红冲
          </div>
          <div class="yuan" style="color: #409eff">
            <div style="background: #409eff"></div>
            被红冲
          </div>
          <div class="yuan" style="color: red">
            <div style="background: red"></div>
            已红冲
          </div>
        </div>
        <div>
          <el-form size="mini" :inline="true" class="demo-form-inline">
            <el-button
              type="danger"
              size="mini"
              :disabled="idshistorylist.length <= 0"
              @click="Hongchong"
              >红冲</el-button
            >
          </el-form>
        </div>
      </div>
      <!-- 表格数据 -->
      <el-table
        :data="historytableData"
        border
        height="350px"
        :cell-style="cellstyle"
        ref="multipleTablehistory"
        @row-click="handleRowClickhistory"
        @selection-change="(e) => handleSelectionChangehistory(e)"
        :summary-method="getSummaries2"
        show-summary
        style="width: 100%; margin-top: 20px"
      >
        <el-table-column type="selection" width="55"> </el-table-column>
        <el-table-column type="index" label="序号" align="center" width="50">
          <template slot-scope="row">
            <span>{{ row.$index + 1 }}</span>
          </template>
        </el-table-column>
        <el-table-column
          prop="momproductname2"
          align="center"
          label="物料名称"
          width="110"
        >
          <template slot-scope="row">
            <span>{{ row.row.momproductname2 }}</span>
          </template>
        </el-table-column>
        <el-table-column
          prop="momproductnumber"
          align="center"
          width="110"
          label="物料编号"
        >
        </el-table-column>
        <el-table-column
          prop="mominspectioncode"
          align="center"
          width="110"
          label="检验编码"
        >
        </el-table-column>
        <el-table-column
          prop="mommaterialquality"
          align="center"
          width="80"
          label="材质"
        >
        </el-table-column>
        <el-table-column
          prop="momdiameter"
          align="center"
          width="80"
          label="外径"
        >
        </el-table-column>
        <el-table-column
          prop="momwallthickness"
          width="80"
          align="center"
          label="壁厚"
        >
        </el-table-column>
        <el-table-column prop="momunit" align="center" width="80" label="单位">
        </el-table-column>
        <el-table-column
          prop="momquantity"
          width="80"
          align="center"
          label="数量"
        >
        </el-table-column>
        <el-table-column
          prop="momlength"
          align="center"
          width="80"
          label="长度/m"
        >
          <template slot-scope="scope">
            <span v-if="scope.row.momdocumentstatus == '2'"
              >-{{ scope.row.momlength }}</span
            >
            <span v-else>{{ scope.row.momlength }}</span>
          </template>
        </el-table-column>
        <el-table-column
          prop="momjobnumber"
          align="center"
          width="120"
          label="工号"
        >
          <template slot-scope="scope">
            <span>{{
              !scope.row.momjobnumber ? "-" : scope.row.momjobnumber
            }}</span>
          </template>
        </el-table-column>
        <el-table-column
          prop="momcomponentdrawingno"
          align="center"
          width="120"
          label="部件图号"
        >
          <template slot-scope="scope">
            <span>{{
              !scope.row.momcomponentdrawingno
                ? "-"
                : scope.row.momcomponentdrawingno
            }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="momnotes" align="center" label="备注">
          <template slot-scope="scope">
            <span>{{ !scope.row.momnotes ? "-" : scope.row.momnotes }}</span>
          </template>
        </el-table-column>
      </el-table>
      <el-form>
        <div style="padding-top: 20px"></div>
        <el-form-item label="工单备注">
          <el-input
            clearable
            style="width: 94%"
            disabled="true"
            v-model="formdata.momworkorderremarks"
            placeholder="工单备注"
          ></el-input>
        </el-form-item>
      </el-form>
    </el-dialog>
  </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import utils from "@/utils/utils";
import modals from "@/components/modal/modal.vue";
export default {
  components: {
    VTable,
    modals,
  },
  data() {
    return {
      totalnumber: 0, //查询出库总数，出库总长度/m数据
      totallength: 0, //查询出库总数，出库总长度/m数据
      history_show: false, //出库报损历史记录
      idshistorylist: [], //出库 报损弹窗列表  选中数据
      historytableData: [
        {
          codelist: [], //下拉选择编码数据
          momphysicalinventory: "",
          momredflushstate: "0",
          momproductname: "",
          momproductnumber: "",
          mominspectioncode: "",
          somspecifications: "",
          mommaterialquality: "",
          momdiameter: "",
          momwallthickness: "",
          momunit: "",
          momquantity: "",
          momlength: "",
          momjobnumber: "",
          momcomponentdrawingno: "",
          momnotes: "",
        },
      ], //出库 报损弹窗列表表格数据
      mommaterialnamedata: [], //下拉选择数据
      popuptableData: [
        {
          codelist: [], //下拉选择编码数据
          momphysicalinventory: "",
          momredflushstate: "0",
          momproductname: "",
          momproductnumber: "",
          mominspectioncode: "",
          somspecifications: "",
          mommaterialquality: "",
          momdiameter: "",
          momwallthickness: "",
          momunit: "",
          momquantity: "",
          momlength: "",
          momjobnumber: "",
          momcomponentdrawingno: "",
          momnotes: "",
        },
      ], //弹窗列表数据
      tabbar: ["正常出库", "报损出库"], //tab切换数据
      tabbarindex: 0, //tab切换下标
      datatime: "", //选择日期
      row_index: "", //点击当前行下标
      modal_type: "", //1新增 2修改
      modal_title: "物料出库单", //弹窗标题
      // 筛选条件
      formInline: {
        momnumber: "", //单据编号
        momwarehousingwarehouse: "", //出库仓库
        mombranch: "", //部门
        momassignmentgroup: "", //班组
        momhandledby: "", //经手人
        momdocumenttimestart: "", //出库时间开始
        momdocumenttimeend: "", //出库时间结束
        momdocumentstatus: "3", //单据状态
        momproductname: "", //物料名称
        mominspectioncode: "", //物料编码
        momdiameter: "", //物料编码
        momwallthickness: "", //壁厚
      },
      // 新增  修改提交参数
      formdata: {
        momhandledbyid: "", //用户id
        momdocumentstatus: "", //0草稿  1保存
        id: "", //id
        momnumber: "", //单据编号
        momwarehousingunit: "", //出库单位
        momwarehousingwarehouse: "", //出库仓库
        mombranch: "",
        momassignmentgroup: "",
        momhandledby: "", //经手人
        momdocumenttime: "", //出库时间
        momdocumenttype: "", //出库类型
        momworkorderremarks: "", //工单备注
        momtotallength: 0, //总数
        momtotalnumber: 0, //总长度
        warehousingDetails: [], //数据
      },
      ids: [], //表格选中的id数组
      idsTablelist: [], //主页面表格选中的数据数组
      idslist: [], //表格选中的数据
      loading: false, //loading
      isPagination: {
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      Hongchongid: "", //点击历史记录查看按钮数据ID
      tableData: [],
      columns: [
        {
          label: "单据编号",
          prop: "momnumber",
          align: "center",
          width: "156px",
        },
        {
          label: "单据时间",
          align: "center",
          prop: "momdocumenttime",
          width: "106px",
        },
        {
          label: "出库时间",
          prop: "momwarehousingtime",
          width: "165px",
          align: "center",
        },
        {
          label: "出库仓库",
          prop: "momwarehousingwarehouse",
          width: "100px",
          align: "center",
        },
        {
          label: "单据类型",
          slot: "momdocumenttype",
          align: "center",
          width: "96px",
        },
        {
          label: "单据状态",
          slot: "momdocumentstatus",
          width: "96px",
          align: "center",
        },
        {
          label: "部门",
          prop: "mombranch",
          width: "130px",
          align: "center",
        },
        {
          label: "班组",
          slot: "momassignmentgroup",
          width: "120px",
          align: "center",
        },
        {
          label: "经手人",
          prop: "momhandledby",
          width: "90px",
          align: "center",
        },
        {
          label: "物料名称",
          prop: "momproductname",
          align: "center",
          width: "120px",
        },
        {
          label: "物料编号",
          prop: "momproductnumber",
          align: "center",
          width: "110px",
        },
        {
          label: "检验编码",
          prop: "mominspectioncode",
          align: "center",
          width: "120px",
        },
        {
          label: "出库数量",
          prop: "momtotalnumber",
          width: "90px",
          align: "center",
        },
        {
          label: "出库长度/m",
          prop: "momtotallength",
          width: "120px",
          align: "center",
        },
        {
          label: "工单备注",
          slot: "momworkorderremarks",
          width: "170px",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: "80px",
          align: "center",
          fixed: "right",
        },
      ],
    };
  },

  created() {
    //日期赋值 获取本月第一天 最后一天
    setTimeout(() => {
      this.datatime = [utils.getStartTime(), utils.getEndTime()];
      this.formInline.momdocumenttimestart = utils.datachange2(
        this.datatime[0]
      );
      this.formInline.momdocumenttimeend = utils.datachange2(this.datatime[1]);
      this.get_select_Data(); //获取列表数据
      this.get_selectMatterMangement(); //获取下拉选择物料数据
    }, 100);
  },
  methods: {
    // 下拉选择物料编码事件
    codelist_click(e) {
      let mominspectioncode = this.popuptableData[e].mominspectioncode;
      let momlength = 0;
      let momphysicalinventory = 0;
      this.popuptableData[e].codelist.forEach((item) => {
        if (item.mominspectioncode == mominspectioncode) {
          momlength = item.momphysicallength;
          momphysicalinventory = item.momphysicalinventory;
        }
      });
      this.popuptableData[e].momphysicalinventory = momphysicalinventory;
      this.popuptableData[e].momlength = momlength;
    },
    // 查询出库总数，出库总长度/m
    get_select_total(formdata) {
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/matter/getMonthData", formdata)
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status === 200) {
              if (res.data.data) {
                this.totalnumber = res.data.data[0].totalnumber || 0;
                this.totallength = res.data.data[0].totallength || 0;
              }
            } else {
              this.$notify.error({ title: "错误", message: res.data.info });
            }
          }
        });
    },
    // 查看历史记录列表动态更改字体颜色样式  momredflushstate  0未红冲 1被红冲 2已红冲
    cellstyle({ row }) {
      if (row.momredflushstate == "0") {
        return "color:#606266;padding:6px 0;'font-size:14px";
      }
      if (row.momredflushstate == "1") {
        return "color:#409eff;padding:6px 0;'font-size:14px";
      }
      if (row.momredflushstate == "2") {
        return "color:red;padding:6px 0;'font-size:14px";
      }
    },
    // 执行查询出库 报损历史记录接口方法
    selectHistor() {
      if (
        this.modal_title != "物料出库单历史记录查看" ||
        this.modal_title != "物料报损单历史记录查看"
      ) {
        this.$Loading.service();
      }
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/matter/modifyWarehousingData?id=" +
            this.Hongchongid
        )
        .then((res) => {
          if (
            this.modal_title != "物料出库单历史记录查看" ||
            this.modal_title != "物料报损单历史记录查看"
          ) {
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => {
              loadingInstance.close();
            });
          }
          if (res.status == 200) {
            if (res.data.status === 200) {
              (this.formdata.momhandledbyid = res.data.data.momhandledbyid), //用户ID
                (this.formdata.momdocumentstatus =
                  res.data.data.momdocumentstatus), //0草稿  1保存
                (this.formdata.id = res.data.data.id), //id
                (this.formdata.momnumber = res.data.data.momnumber), //单据编号
                (this.formdata.momwarehousingunit =
                  res.data.momwarehousingunit), //出库单位
                (this.formdata.momwarehousingwarehouse =
                  res.data.data.momwarehousingwarehouse), //出库仓库
                (this.formdata.mombranch = res.data.data.mombranch),
                (this.formdata.momassignmentgroup =
                  res.data.data.momassignmentgroup),
                (this.formdata.momhandledby = res.data.data.momhandledby), //经手人
                (this.formdata.momdocumenttime = res.data.data.momdocumenttime), //出库时间
                (this.formdata.momdocumenttype =
                  res.data.data.momdocumenttype == "2"
                    ? "正常出库"
                    : "报损出库"), //出库类型
                (this.formdata.momworkorderremarks =
                  res.data.data.momworkorderremarks), //工单备注
                (this.formdata.momtotallength = res.data.data.momtotallength), //总数
                (this.formdata.momtotalnumber = res.data.data.momtotalnumber), //总长度
                (this.modal_title =
                  res.data.data.momdocumenttype == "2"
                    ? "物料出库单历史记录查看"
                    : "物料报损单历史记录查看");
              this.history_show = true;
              res.data.data.warehousingDetails.forEach((item) => {
                this.mommaterialnamedata.forEach((items) => {
                  if (item.momproductname == items.id) {
                    item.momproductname2 = items.mommaterialnames;
                  }
                });
              });
              this.historytableData = res.data.data.warehousingDetails;
            } else {
              this.$notify.error({ title: "错误", message: res.data.info });
            }
          }
        });
    },
    // 出库 报损 历史记录查看按钮
    HistoricalView(row) {
      this.Hongchongid = row.id;
      this.selectHistor();
    },
    // 存草稿  保存,执行方法
    savefunction(e) {
      if (!this.formdata.momdocumenttime) {
        this.$notify.warning({ title: "温馨提示", message: "请选择单据时间" });
        return;
      }
      if (!this.formdata.momwarehousingunit && this.tabbarindex == 1) {
        this.$notify.warning({ title: "温馨提示", message: "请输入出库单位" });
        return;
      }
      if (this.popuptableData.length == 0) {
        this.$notify.warning({
          title: "温馨提示",
          message: "请新增物料信息后再保存",
        });
        return;
      }
      if (this.determine() == true) {
        this.formdata.warehousingDetails = this.popuptableData;
        let arr = this.popuptableData;
        this.formdata.warehousingDetails.forEach((item) => {
          let mominspectioncode = item.mominspectioncode.split("/");
          item.mominspectioncode = mominspectioncode[0];
        });
        this.formdata.momdocumenttime = utils.datachange2(
          this.formdata.momdocumenttime
        );
        this.formdata.momdocumentstatus = e;
        this.formdata.momdocumenttype =
          this.formdata.momdocumenttype == "正常出库" ? 2 : 3;
        this.$Loading.service();
        let url =
          this.modal_type == 1
            ? "/api/dgmompt/dgmomgl/v1.0/matter/insertWarehousing"
            : "/api/dgmompt/dgmomgl/v1.0/matter/updateWarehousing"; //1新增数据  2修改数据
        this.$http.post(url, JSON.stringify(this.formdata)).then((res) => {
          this.popuptableData = arr;
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status === 200) {
              this.delformdata(); //调用清空表单数据方法
              this.$refs.modal.handchange(false);
              this.$notify({
                title: "温馨提示",
                message: "保存成功！",
                type: "success",
              });
              setTimeout(() => {
                this.isPagination.pageNumber = 1;
                this.get_select_Data();
              }, 500);
            } else {
              this.$notify.error({ title: "错误", message: res.data.info });
            }
          }
        });
      }
    },
    // 获取物料名称数据
    get_selectMatterMangement() {
      this.$http
        .get("/api/dgmompt/dgmomgl/v1.0/matter/selectMatterMangement")
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status === 200) {
              res.data.data.forEach((item) => {
                (item.mommaterialnames = item.mommaterialname),
                  (item.mommaterialname =
                    item.mommaterialname +
                    "/" +
                    item.mommaterialcode +
                    "/" +
                    item.momdiameter +
                    "/" +
                    item.momwallthickness);
              });
              this.mommaterialnamedata = res.data.data;
            } else {
              this.$notify.error({ title: "错误", message: res.data.info });
            }
          }
        });
    },
    // 弹窗列表监听选择物料名称
    momproductnamechange(e) {
      let momproductnumber = ""; //编号
      let mommaterialquality = ""; //材质
      let momdiameter = ""; //外径
      let momwallthickness = ""; //壁厚
      let momunit = ""; //单位
      this.mommaterialnamedata.forEach((item, index) => {
        if (item.id == this.popuptableData[e].momproductname) {
          momproductnumber = item.mommaterialcode;
          mommaterialquality = item.mommaterialquality;
          momdiameter = item.momdiameter;
          momwallthickness = item.momwallthickness;
          momunit = item.momunit;
        }
      });
      this.popuptableData[e].mominspectioncode = "";
      this.popuptableData[e].momproductnumber = momproductnumber;
      this.popuptableData[e].mommaterialquality = mommaterialquality;
      this.popuptableData[e].momdiameter = momdiameter;
      this.popuptableData[e].momwallthickness = momwallthickness;
      this.popuptableData[e].momunit = momunit;
      // 根据物料名称id请求获取物料编码下拉数据
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/matter/getInspectioncodeData?materialId=" +
            this.popuptableData[e].momproductname
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status === 200) {
              if (res.data.data) {
                res.data.data.forEach((item) => {
                  item.mominspectioncode =
                    item.mominspectioncode + "/" + item.momphysicallength;
                });
                this.popuptableData[e].codelist = res.data.data;
              } else {
                this.popuptableData[e].codelist = [];
              }
            } else {
              this.$notify.error({ title: "错误", message: res.data.info });
            }
          }
        });
    },
    // 弹窗列表点击当前行选中
    handleRowClick(row, column, event) {
      this.$refs.multipleTableadd.toggleRowSelection(row);
    },
    // 报损 出库历史记录弹窗表格选中
    handleRowClickhistory(row, column, event) {
      this.$refs.multipleTablehistory.toggleRowSelection(row);
    },
    // 获取弹窗用户信息
    get_userData() {
      let tabbarindex = this.tabbarindex == 0 ? 2 : 3;
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/matter/getMaxWarehousingCode?nowDate=" +
            utils.datachange2("", 1) +
            "&status=" +
            tabbarindex
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status === 200) {
              this.formdata.momwarehousingunit = "101车间大管线";
              this.formdata.momhandledbyid = res.data.data.momhandledbyid;
              this.formdata.momhandledby = res.data.data.momhandledby;
              this.formdata.mombranch = res.data.data.mombranch;
              this.formdata.momassignmentgroup =
                res.data.data.momassignmentgroup;
              this.formdata.momnumber = res.data.data.momnumber;
            } else {
              this.$notify.error({ title: "错误", message: res.data.info });
            }
          }
        });
    },
    // 弹窗列表获取选中的ids
    handleSelectionChangeadd(e) {
      this.idslist = e;
    },
    // 报损 出库历史记录弹窗列表获取选中的ids
    handleSelectionChangehistory(e) {
      this.idshistorylist = e;
    },
    // 弹窗列表判断方法
    determine() {
      let show = true;
      let ind = "";
      for (let i = 0; i < this.popuptableData.length; i++) {
        ind = Number(i) + 1;
        if (this.popuptableData[i].momproductname == "") {
          show = false;
          this.$notify.warning({
            title: "温馨提示",
            message: "请选择第" + ind + "行的物料名称",
          });
        } else if (this.popuptableData[i].mominspectioncode == "") {
          show = false;
          this.$notify.warning({
            title: "温馨提示",
            message: "请选择第" + ind + "行的检验编码",
          });
        } else if (this.popuptableData[i].momquantity == "") {
          show = false;
          this.$notify.warning({
            title: "温馨提示",
            message: "请输入第" + ind + "行的数量",
          });
        } else if (
          this.popuptableData[i].momredflushstate == "0" &&
          this.popuptableData[i].momquantity < 1
        ) {
          show = false;
          this.$notify.warning({
            title: "温馨提示",
            message: "第" + ind + "行的数量不能小于1",
          });
        } else if (this.popuptableData[i].momlength == "") {
          show = false;
          this.$notify.warning({
            title: "温馨提示",
            message: "请输入第" + ind + "行的长度",
          });
        } else if (
          this.popuptableData[i].momredflushstate == "0" &&
          this.popuptableData[i].momlength < 1
        ) {
          show = false;
          this.$notify.warning({
            title: "温馨提示",
            message: "第" + ind + "行的长度不能小于1",
          });
        }
      }
      return show;
    },
    //  弹窗新增行事件
    AddLine() {
      if (this.formdata.momhandledby == "") {
        this.$notify.warning({
          title: "温馨提示",
          message: "获取用户数据接口异常，请联系管理员！",
        });
        return;
      }
      if (this.determine() == true) {
        let data = {
          codelist: [],
          id: this.uuidfunction(),
          momphysicalinventory: "",
          momredflushstate: "0",
          momproductname: "",
          momproductnumber: "",
          mominspectioncode: "",
          somspecifications: "",
          mommaterialquality: "",
          momdiameter: "",
          momwallthickness: "",
          momunit: "",
          momquantity: "",
          momlength: "",
          momjobnumber: "",
          momcomponentdrawingno: "",
          momnotes: "",
        };
        if (this.popuptableData.length > 0) {
          let arr = [];
          this.popuptableData.forEach((item, index) => {
            if (item.momredflushstate == "0") {
              arr.push(item);
            }
          });
          data.id = this.uuidfunction();
          (data.momredflushstate = "0"),
            (data.momproductnumber = arr[arr.length - 1].momproductnumber),
            (data.somspecifications = arr[arr.length - 1].somspecifications),
            (data.mommaterialquality = arr[arr.length - 1].mommaterialquality),
            (data.momdiameter = arr[arr.length - 1].momdiameter),
            (data.momwallthickness = arr[arr.length - 1].momwallthickness),
            (data.momunit = arr[arr.length - 1].momunit),
            (data.momquantity = arr[arr.length - 1].momquantity),
            (data.momlength = arr[arr.length - 1].momlength),
            (data.momjobnumber = arr[arr.length - 1].momjobnumber),
            (data.momcomponentdrawingno =
              arr[arr.length - 1].momcomponentdrawingno);
        }
        this.popuptableData.push(data);
      }
    },
    // 生成uuid
    uuidfunction() {
      var s = [];
      var hexDigits = "0123456789abcdef";
      for (var i = 0; i < 36; i++) {
        s[i] = hexDigits.substr(Math.floor(Math.random() * 0x10), 1);
      }
      s[14] = "4"; // bits 12-15 of the time_hi_and_version field to 0010
      s[19] = hexDigits.substr((s[19] & 0x3) | 0x8, 1); // bits 6-7 of the clock_seq_hi_and_reserved to 01
      s[8] = s[13] = s[18] = s[23] = "-";
      var uuid = s.join("");
      return uuid;
    },
    //  红冲执行方法
    Hongchong_function(e) {
      this.formdata.momdocumenttype =
        this.formdata.momdocumenttype == "正常出库" ? 2 : 3;
      this.formdata.warehousingDetails = this.idshistorylist;
      this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/matter/redFlush",
          JSON.stringify(this.formdata)
        )
        .then((res) => {
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status === 200) {
              this.$notify({
                title: "温馨提示",
                message: "操作成功！",
                type: "success",
                offset: 100,
              });
              this.selectHistor();
              setTimeout(() => {
                this.get_select_Data(); //执行刷新列表
              }, 500);
            } else {
              this.$notify.error({ title: "错误", message: res.data.info });
            }
          }
        });
    },
    //  红冲点击事件
    Hongchong() {
      for (let index = 0; index < this.idshistorylist.length; index++) {
        if (this.idshistorylist[index].momredflushstate != 0) {
          this.$notify.error({
            title: "错误",
            message:
              "勾选的数据包含了已红冲或被红冲的数据，请重新选择未红冲的数据！",
          });
          return;
        }
      }
      this.$confirm("确定要红冲已选中的数据吗?", "温馨提示", {
        distinguishCancelAndClose: true,
        confirmButtonText: "确定红冲",
        cancelButtonText: "取消红冲",
        closeOnClickModal: false,
        type: "warning",
      }).then(() => {
        this.Hongchong_function();
      });
    },
    // 新增出库，报损弹窗删除事件
    delLine() {
      for (let index = 0; index < this.idslist.length; index++) {
        if (this.idslist[index].momredflushstate != "0") {
          this.$notify.error({
            title: "错误",
            message: "被红冲或已红冲数据不能删除，请重新选择！",
          });
          return;
        }
      }
      this.$confirm("确定要移除已选中的数据吗?", "温馨提示", {
        distinguishCancelAndClose: true,
        confirmButtonText: "确定删除",
        cancelButtonText: "取消删除",
        closeOnClickModal: false,
        type: "warning",
      }).then(() => {
        let popuptableData = this.popuptableData;
        popuptableData.forEach((item, index) => {
          this.idslist.forEach((items) => {
            if (item.id == items.id) {
              popuptableData.splice(index, this.idslist.length);
            }
          });
        });
        this.popuptableData = popuptableData;
      });
    },
    // 新增编辑列表合计计算
    getSummaries(param) {
      const { columns, data } = param;
      let nums = 0;
      let nums2 = 0;
      data.forEach((item, index) => {
        item.nums = Number(item.momquantity) * Number(item.momlength);
        if (item.momredflushstate != 2) {
          nums += item.nums;
        }
        if (item.momredflushstate == 2) {
          nums2 += item.nums;
        }
      });
      let numberdata = nums - nums2;
      const sums = [];
      columns.forEach((column, index) => {
        if (index === 0) {
          sums[index] = "合计";
          return;
        }
        const values = data.map((item) => Number(item[column.property]));
        if (index == 10 || index == 11) {
          if (!values.every((value) => isNaN(value))) {
            sums[index] = values.reduce((prev, curr) => {
              const value = Number(curr);
              if (!isNaN(value)) {
                if (index == 10) {
                  this.formdata.momtotalnumber = prev + curr; //总数
                  return prev + curr;
                } else {
                  let numberdata2 = numberdata.toFixed(2);
                  this.formdata.momtotallength = numberdata2;
                  return numberdata2;
                }
              } else {
                return prev;
              }
            }, 0);
            sums[index];
          } else {
            sums[index] = "";
          }
        }
      });

      return sums;
    },
    // 查看历史详情计算
    getSummaries2(param) {
      const { columns, data } = param;
      let nums = 0;
      let nums2 = 0;
      data.forEach((item, index) => {
        item.nums = Number(item.momquantity) * Number(item.momlength);
        if (item.momredflushstate != 2) {
          nums += item.nums;
        }
        if (item.momredflushstate == 2) {
          nums2 += item.nums;
        }
      });
      let numberdata = nums - nums2;
      const sums = [];
      columns.forEach((column, index) => {
        if (index === 0) {
          sums[index] = "合计";
          return;
        }
        const values = data.map((item) => Number(item[column.property]));
        if (index == 9 || index == 10) {
          if (!values.every((value) => isNaN(value))) {
            sums[index] = values.reduce((prev, curr) => {
              const value = Number(curr);
              if (!isNaN(value)) {
                if (index == 9) {
                  this.formdata.momtotalnumber = prev + curr; //总数
                  return prev + curr;
                } else {
                  let numberdata2 = numberdata.toFixed(2);
                  this.formdata.momtotallength = numberdata2;
                  return numberdata2;
                }
              } else {
                return prev;
              }
            }, 0);
            sums[index];
          } else {
            sums[index] = "";
          }
        }
      });

      return sums;
    },
    // tab切换点击事件
    tabbarclick(e) {
      this.isPagination.pageNumber = 1;
      this.tabbarindex = e;
      this.modal_title = e == 0 ? "物料出库单" : "物料报损单";
      // this.formInline.momdocumentstatus=e==0?"1":"1"
      this.get_select_Data();
    },
    // 重置筛选方法
    resetting() {
      this.formInline = utils.resetForm(this.formInline);
      this.datatime = "";
      this.isPagination.pageNumber = 1;
      this.get_select_Data();
    },
    // 获取列表数据方法
    get_select_Data() {
      this.$Loading.service();
      let formdata = {
        momdocumenttype: this.tabbarindex == 0 ? 2 : 3,
        momnumber: this.formInline.momnumber,
        momwarehousingwarehouse: this.formInline.momwarehousingwarehouse,
        mombranch: this.formInline.mombranch,
        momassignmentgroup: this.formInline.momassignmentgroup,
        momhandledby: this.formInline.momhandledby,
        momdocumenttimestart: this.formInline.momdocumenttimestart,
        momdocumenttimeend: this.formInline.momdocumenttimeend,
        momdocumentstatus: this.formInline.momdocumentstatus,
        momproductname: this.formInline.momproductname,
        mominspectioncode: this.formInline.mominspectioncode,
        momdiameter: this.formInline.momdiameter,
        momwallthickness: this.formInline.momwallthickness,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/matter/selectWarehousingList",
          formdata
        )
        .then((res) => {
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status === 200) {
              if (res.data.data) {
                res.data.data.forEach((item) => {
                  item.momwarehousingtime = utils.datachange(
                    item.momwarehousingtime
                  );
                  item.momtotallength = (
                    item.momtotalnumber * item.momtotallength
                  ).toFixed(2);
                });
                this.tableData = res.data.data;
                this.isPagination.total = res.data.pageSum;
                this.get_select_total(formdata); //获取总数量 总长度
              } else {
                this.tableData = [];
              }
            } else {
              this.$notify.error({ title: "错误", message: res.data.info });
            }
          }
        });
    },
    // 清空新增 编辑表单数据
    delformdata() {
      this.formdata=utils.resetForm(this.formdata);
      this.modal_title = "";
      this.modal_type = "";
      this.popuptableData = [];
      this.historytableData = [];
      this.historytableData = [
        {
          codelist: [],
          momphysicalinventory: "",
          momredflushstate: "0",
          momproductname: "",
          momproductnumber: "",
          mominspectioncode: "",
          somspecifications: "",
          mommaterialquality: "",
          momdiameter: "",
          momwallthickness: "",
          momunit: "",
          momquantity: "",
          momlength: "",
          momjobnumber: "",
          momcomponentdrawingno: "",
          momnotes: "",
        },
      ];
      this.popuptableData = [
        {
          codelist: [],
          momphysicalinventory: "",
          momredflushstate: "0",
          momproductname: "",
          momproductnumber: "",
          mominspectioncode: "",
          somspecifications: "",
          mommaterialquality: "",
          momdiameter: "",
          momwallthickness: "",
          momunit: "",
          momquantity: "",
          momlength: "",
          momjobnumber: "",
          momcomponentdrawingno: "",
          momnotes: "",
        },
      ];
    },
    // 新增编辑弹窗删除主表订单
    delorder() {
      let title ="确定要删除单据编号为[" + this.formdata.momnumber + "]的数据吗？";
      this.$confirm(title, "温馨提示", {
        distinguishCancelAndClose: true,
        confirmButtonText: "确定删除",
        cancelButtonText: "取消删除",
        closeOnClickModal: false,
        type: "warning",
      }).then(() => {
        this.$Loading.service();
        this.$http.get("/api/dgmompt/dgmomgl/v1.0/matter/deleteWarehousing?id=" +this.formdata.id).then((res) => {
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => {loadingInstance.close();});
            if (res.status == 200) {
              if (res.data.status === 200) {
                this.delformdata(); //调用清空表单数据方法
                this.$refs.modal.handchange(false);
                this.$notify({
                  title: "温馨提示",
                  message: "删除成功！",
                  type: "success",
                });
                setTimeout(() => {
                  this.isPagination.pageNumber = 1;
                  this.get_select_Data();
                }, 500);
              } else {
                this.$notify.error({ title: "错误", message: res.data.info });
              }
            }
          });
      });
    },
    // 弹窗存草稿
    savedraft() {
      this.savefunction(0);
    },
    // 根据id查询单据详情数据
    select_id_data() {
      this.$Loading.service();
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/matter/modifyWarehousingData?id=" +this.idsTablelist[0].id ).then((res) => {
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status === 200) {
            (this.formdata.momhandledbyid = res.data.data.momhandledbyid), //用户ID
              (this.formdata.momdocumentstatus =
                res.data.data.momdocumentstatus), //0草稿  1保存
              (this.formdata.id = res.data.data.id), //id
              (this.formdata.momnumber = res.data.data.momnumber), //单据编号
              (this.formdata.momwarehousingunit =
                res.data.data.momwarehousingunit), //出库单位
              (this.formdata.momwarehousingwarehouse =
                res.data.data.momwarehousingwarehouse), //出库仓库
              (this.formdata.mombranch = res.data.data.mombranch),
              (this.formdata.momassignmentgroup =
                res.data.data.momassignmentgroup),
              (this.formdata.momhandledby = res.data.data.momhandledby), //经手人
              (this.formdata.momdocumenttime = res.data.data.momdocumenttime), //出库时间
              (this.formdata.momdocumenttype =
                res.data.data.momdocumenttype == "2" ? "正常出库" : "报损出库"), //出库类型
              (this.formdata.momworkorderremarks =
                res.data.data.momworkorderremarks), //工单备注
              (this.formdata.momtotallength = res.data.data.momtotallength), //总数
              (this.formdata.momtotalnumber = res.data.data.momtotalnumber), //总长度
              res.data.data.warehousingDetails.forEach((item) => {
                item.mominspectioncode =
                  item.mominspectioncode + "/" + item.momlength;
                item.codelist.forEach((items) => {
                  items.mominspectioncode =
                    items.mominspectioncode + "/" + items.momphysicallength;
                });
              });
            this.popuptableData = res.data.data.warehousingDetails;
            this.$refs.modal.handchange(true);
          } else {
            this.$notify.error({ title: "错误", message: res.info });
          }
        });
    },
    // 点击数据进行复制
    replication_data() {
      this.$Loading.service();
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/matter/copyWarehousingData?id=" +
            this.idsTablelist[0].id
        )
        .then((res) => {
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status === 200) {
              this.$notify.success({
                title: "温馨提示",
                message: "已成功复制一条新数据!",
              });
              setTimeout(() => {
                this.isPagination.pageNumber = 1;
                this.get_select_Data();
              }, 500);
            } else {
              this.$notify.error({ title: "错误", message: res.data.info });
            }
          }
        });
    },
    // 弹窗保存  新增  编辑 点击事件
    saveclick() {
      this.savefunction(1);
    },
    // 出库 退历史记录弹窗关闭
    history_close() {
      this.delformdata(); //清空表单数据
      this.history_show = false;
    },
    // 弹窗取消
    cancellation() {
      if (this.popuptableData.length > 1 && this.modal_type == 1) {
        this.$confirm("确定要关闭弹窗吗?关闭后数据将会被清空", "温馨提示", {
          distinguishCancelAndClose: true,
          confirmButtonText: "确定关闭",
          cancelButtonText: "取消关闭",
          closeOnClickModal: false,
          type: "warning",
        }).then(() => {
          this.delformdata(); //清空表单数据
          this.$refs.modal.handchange(false);
        });
      } else {
        this.delformdata(); //清空表单数据
        this.$refs.modal.handchange(false);
      }
    },
    // 查询数据按钮
    search_click() {
      this.isPagination.pageNumber = 1;
      this.get_select_Data();
    },
    //  选择日期
    datachange(e) {
      if (e) {
        this.formInline.momdocumenttimestart = utils.datachange2(e[0]);
        this.formInline.momdocumenttimeend = utils.datachange2(e[1]);
      } else {
        this.formInline.momdocumenttimestart = "";
        this.formInline.momdocumenttimeend = "";
      }
      this.search_click();
    },
    // 头部按钮点击事件   1新增 2修改 3复制 4删除
    header_event(type) {
      if (type == 1) {
        this.modal_type = type;
        this.modal_title =
          this.tabbarindex == 0 ? "物料出库单-新增" : "物料报损单-新增";
        this.formdata.momdocumenttype =
          this.tabbarindex == 0 ? "正常出库" : "报损出库";
        this.formdata.momdocumenttime = utils.datachange2();
        this.formdata.momwarehousingwarehouse = "大管库";
        this.get_userData(); //获取用户信息
        setTimeout(() => {
          if (this.popuptableData.length == 1) {
            if (!this.popuptableData[0].id) {
              this.popuptableData[0].id = this.uuidfunction();
            }
          }
        }, 500);
        this.$refs.modal.handchange(true);
      } else if (type == 2) {
        for (let index = 0; index < this.idsTablelist.length; index++) {
          if (this.idsTablelist[index].momdocumentstatus != 0) {
            this.$notify.warning({
              title: "温馨提示",
              message: "勾选的数据包含了已红冲或已完成的数据，请重新选择！",
            });
            return;
          }
        }
        if (this.ids.length > 1) {
          this.$notify({
            title: "温馨提示",
            message: "只能选择一条数据进行修改",
            type: "warning",
          });
        } else {
          this.modal_type = type;
          this.modal_title =
            this.tabbarindex == 0 ? "物料出库单-编辑" : "物料报损单-编辑";
          this.select_id_data();
        }
      } else if (type == 3) {
        if (this.ids.length > 1) {
          this.$notify({
            title: "温馨提示",
            message: "只能选择一条数据进行复制",
            type: "warning",
          });
        } else {
          this.replication_data(); //调用复制数据方法
        }
      }
    },
    // 一页显示条数
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.isPagination.pageNumber = 1;
      this.get_select_Data();
    },
    // 页码
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.get_select_Data();
    },
    // 获取选中的ids
    handleSelectionChange(e) {
      this.idsTablelist = e;
      let ids = [];
      e.length &&
        e.forEach((item) => {
          ids.push(item.id);
        });
      this.ids = ids;
    },
  },
};
</script>
<style scoped>
.fx {
  display: flex;
}

.header_view > div {
  margin-right: 15px;
  margin-bottom: 10px;
}

.wxts {
  position: absolute;
  bottom: 67px;
  width: 100%;
  left: 0;
  text-align: center;
  font-size: 14px;
  color: red;
}

.headertitle > div {
  padding-right: 25px;
}

.headertitle {
  display: flex;
  align-items: center;
  font-size: 14px;
}

.yuan {
  display: flex;
  align-items: center;
  margin-right: 20px;
}

.yuan > div {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: #606266;
  margin-right: 10px;
  font-size: 28px;
  color: #606266;
}

.btn {
  cursor: pointer;
  display: inline-block;
  font-weight: 400;
  text-align: center;
  white-space: nowrap;
  vertical-align: middle;
  -moz-user-select: none;
  user-select: none;
  padding: 0.1875rem 0.875rem;
  line-height: 1.4286;
  border-radius: 3px;
  transition: color 0.15s ease-in-out, background-color 0.15s ease-in-out,
    box-shadow 0.15s ease-in-out;
}

.btn,
.f-btn-icon {
  font-size: 0.8125rem;
}

.btn,
.modal-header .close {
  border: 1px solid transparent;
}

.modal_header {
  width: 210px;
}

.modal_header_view {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
  padding-bottom: 20px;
}

.xingxing {
  color: red;
}

.header_title_action {
  font-size: 20px;
  margin: 0 50px;
  font-weight: 600;
  cursor: pointer;
  border-bottom: 3px solid var(--color);
}

.header_title {
  font-size: 20px;
  margin: 0 50px;
  cursor: pointer;
  border-bottom: 3px solid #ffffff;
}

.header_div {
  width: 100%;
  padding-top: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.flex {
  display: flex;
  justify-content: space-between;
}

.modal_view {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
}

.modal_view > div {
  width: 33%;
  padding-bottom: 14px;
}

.dialog-footer {
  margin: auto;
  display: flex;
  align-items: center;
  justify-content: center;
}

.el-table .el-table__cell {
  padding: 7px 0;
}

.el-form-item__label {
  font-size: 13px;
}
</style>
