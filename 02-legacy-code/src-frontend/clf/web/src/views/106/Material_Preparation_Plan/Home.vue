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
                style="width: 130px"
                v-model="queryVo.jobNumber"
                clearable
                @keyup.enter.native="getPartOrderDate(1)"
                placeholder="工号"
                size="mini"
              ></el-input>
            </div>
            <div>
              计划年度：
              <el-date-picker size="mini"
                style="width: 120px"
                v-model="queryVo.partOrderPlanId_momPlanYear"
                @change="getPartOrderDate(1)"
                type="year"
                placeholder="选择年度"
              >
              </el-date-picker>
            </div>
            <div>
              计划月度：
              <el-select
                style="width: 200px"
                multiple
                v-model="queryVo.partOrderPlanId_momPlanMonthly"
                @change="getPartOrderDate(1)"
                filterable
                clearable
                size="mini"
                placeholder="计划月度"
              >
                <el-option
                  v-for="(item, index) in monthArr"
                  :key="index"
                  :label="item.month"
                  :value="item.id"
                ></el-option>
              </el-select>
            </div>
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
            <!-- <div class="show_more" :class="{ 'rotate-img': showAll }" @click="showAll = !showAll"><i
                            class="el-icon-arrow-down"></i></div> -->
          </div>
        </div>
      </div>
    </div>
    <div class="main-table">
      <!-- 表格主体-->
      <div class="fx">
        <div style="width: 11%; border-right: 1px solid #999;">
          <div class="table-header fx-b-c" style="padding: 12px 12px 12px 14px">
            <div class="fx" style="align-items: baseline">
              <span class="f-title-icon f-text-orna-manage">
                <i class="f-icon f-icon-page-title-administer"></i>
              </span>
              <h4>备料计划</h4>
            </div>
          </div>
          <el-tree
            style=" overflow: auto"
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
        <div style="width: 88%" class="table-body fx-fill">
          <div
            class="table-header"
            style="
              padding: 0 12px 12px 14px;
              display: flex;
              justify-content: space-between;
            "
          >
            <div class="fx" style="width: 95%; display: flex">
              <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
                <div class="flex header_views">
                  <div>
                    零件图号:
                    <el-input
                      style="width: 120px"
                      v-model="tableform.momComponentDrawNo"
                      clearable
                      @keyup.enter.native="inspectclick(2)"
                      placeholder="零件图号"
                      size="mini"
                    ></el-input>
                  </div>
                  <div>
                    零件名称:
                    <el-input
                      style="width: 120px"
                      v-model="tableform.momComponentName"
                      clearable
                      @keyup.enter.native="inspectclick(2)"
                      placeholder="零件名称"
                      size="mini"
                    ></el-input>
                  </div>
                  <div>
                    材质:
                    <el-input
                      style="width: 120px"
                      v-model="tableform.momMaterial"
                      clearable
                      @keyup.enter.native="inspectclick(2)"
                      placeholder="材质"
                      size="mini"
                    ></el-input>
                  </div>
                  <div>
                    壁厚:
                    <el-input
                      style="width: 120px"
                      v-model="tableform.momWallThickness"
                      clearable
                      @keyup.enter.native="inspectclick(2)"
                      placeholder="壁厚"
                      size="mini"
                    ></el-input>
                  </div>
                  <div>
                    工序短名:
                    <el-input
                      style="width: 120px"
                      v-model="tableform.momShortName"
                      clearable
                      @keyup.enter.native="inspectclick(2)"
                      placeholder="工序短名"
                      size="mini"
                    ></el-input>
                  </div>
                  <div>
                    下料形式:
                    <el-input
                      style="width: 120px"
                      v-model="tableform.momProcedureName"
                      clearable
                      @keyup.enter.native="inspectclick(2)"
                      placeholder="下料形式"
                      size="mini"
                    ></el-input>
                  </div>
                  
                </div>
              </el-form>
            </div>
            <div class="fx fx-group">
              <el-button
                size="small"
                style="height: 28px"
                :disabled="!handleRowClickdata.id"
                @click="inspectclick(2)"
                >查询</el-button
              >
              <el-button
                size="small"
                style="height: 28px"
                :disabled="selectData.length == 0"
                @click="inspectclick(1)"
                >计划</el-button
              >
              
            </div>
          </div>
          <!-- <VTable
            :isBorder="true"
            :handleRow="true"
            isType="selection"
            :columns="columns"
            ref="multipleTable"
            height="68vh"
            :table-data="tableData"
            @handleRowClick="handleRowClick"
            :isPagination="isPagination"
            @handlePageSize="handlePageSize"
            @handlePageNumber="handlePageNumber"
            @selection-change="handleSelectionChange"
          > -->
          <!-- 工艺路线状态 -->
          <!-- <template slot="craftFileStatus" slot-scope="{ row }">
                            <el-tag type="warning" effect="dark" v-if="row.craftFileStatus == '0'">未解析</el-tag>
                            <el-tag type="" effect="dark" v-if="row.craftFileStatus == '1'">部分解析</el-tag>
                            <el-tag type="success" effect="dark" v-if="row.craftFileStatus == '2'">完全解析</el-tag>
                        </template> -->
          <!-- </VTable> -->

          <el-table
            :data="tableData"
            :border="true"
            :height="tableHeight"
            ref="multipleTable"
            :expand-row-keys="expands"
            :row-key="getRowKeys"
            @row-click="handleRowClick"
            :header-cell-style="tableHeaderColor"
            @handlePageSize="handlePageSize"
            @handlePageNumber="handlePageNumber"
            @expand-change="handleExpandChange"
            @selection-change="handleSelectionChange"
            header-row-class-name="table-title"
            stripe
          >
            <el-table-column
              width="45"
              align="center"
              fixed="left"
              :selectable="checkSelectSet"
              type="selection"
            />
            <el-table-column
              align="center"
              type="index"
              width="50"
              label="序号"
            ></el-table-column>
            <el-table-column
              align="center"
              type="expand"
              label="展开"
              width="50"
            >
              <template slot-scope="scope">
                <el-table
                  :header-cell-style="tableHeaderColor"
                  :data="scope.row.dataFileList"
                >
                  <el-table-column
                    align="center"
                    type="index"
                    width="50"
                    label="序号"
                  ></el-table-column>
                  <el-table-column
                    align="center"
                    prop="momJobNumber"
                    label="工号"
                  ></el-table-column>
                  <el-table-column
                    align="center"
                    prop="momPartsDrawingNumber"
                    label="部件图号"
                  ></el-table-column>
                  <el-table-column
                    align="center"
                    prop="momComponentDrawNo"
                    label="零件图号"
                  >
                  </el-table-column>
                  <el-table-column
                    align="center"
                    prop="momComponentNo"
                    label="零件序号"
                  ></el-table-column>
                  <el-table-column
                    align="center"
                    prop="momDesignQuantity"
                    label="设计数量"
                  ></el-table-column>
                </el-table>
              </template>
            </el-table-column>
            
             <el-table-column
              align="center"
              label="零件序号"
              width="100"
              prop="momComponentNo"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              label="零件图号"
              width="140"
              prop="momComponentDrawNo"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              width="170"
              label="零件名称"
              prop="momComponentName"
              resizable
            ></el-table-column>
              <el-table-column
              align="center"
              width="120"
              label="零件类别"
              prop="momComponentType"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              width="120"
              label="材质"
              prop="momMaterial"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              width="120"
              label="壁厚"
              prop="momWallThickness"
            ></el-table-column>

            <el-table-column
              align="center"
              label="工序"
              prop="momShortName"
              width="120"
              resizable
            ></el-table-column>
               <el-table-column
              align="center"
              label="下料形式"
              width="120"
              prop="momProcedureName"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              width="120"
              label="合并数量"
              prop="momDesignQuantity"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              width="120"
              label="工艺路线"
              prop="momProcessRoute"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              width="120"
              label="库存数量"
              prop="momInventory"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              label="净需求"
              width="120"
              prop="momNetDemand"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              label="已计划数"
              width="120"
              prop="momPlannedQuantity"
              resizable
            ></el-table-column>
            <el-table-column
              align="center"
              width="120"
              label="备注"
              prop="momNotes"
              resizable
            ></el-table-column>
              <el-table-column
              align="center"
              width="180"
              label="操作"
              fixed="right"
              resizable
            >
             <template slot-scope="scope">
                <el-button :disabled="scope.row.processList.length == 0" size="mini" @click.stop="inspectclick(3,scope.row)">查看工序</el-button>
                <el-button size="mini"
                :disabled="scope.row.momPlannedQuantity<= 0"
                @click.stop="inspectclick(4,scope.row)"
                >撤回</el-button
              >
              </template>
          </el-table-column>
          </el-table>
          <div style="width: 98%;padding-bottom: 20px;">
            <el-pagination
              v-if="tableData.length > 0"
              background
              style="text-align: right; padding: 6px 0"
              @size-change="(e) => handlePageSize(e)"
              @current-change="(e) => handlePageNumber(e)"
              :small="true"
              :current-page="isPagination.pageNumber"
              :page-sizes="isPagination.pageSizeOptions"
              :page-size="isPagination.pageSize"
              layout="total, sizes, prev, pager, next"
              :total="isPagination.total"
            />
          </div>
        </div>
      </div>
    </div>
    <!-- 计划编制 -->
    <modals
      ref="modalrenwu"
      modal_title="计划"
      :disabled="disabled"
      save_title="保 存"
      @cancellation="cancellation_renwu"
      top="4vh"
      modal_width="90%"
      @save="saveclick_renwu(1)"
    >
      <el-form size="small" label-width="80px">
        <div
          class="flex"
          style="padding-bottom: 10px; justify-content: space-between"
          v-if="selectData.length > 0"
        >
          <!-- <div class="flex">
            <el-date-picker
              v-model="momPlanTime"
              type="date"
              placeholder="计划时间"
              size="mini"
            />
            <el-button
              style="margin-left: 10px"
              size="mini"
              @click="batchupdate_momPlanTime"
              >批量修改</el-button
            >
          </div> -->
          <div>
            <el-button size="mini" @click="exportExcel">导出</el-button>
          </div>
        </div>
        <el-table
          :data="selectData"
          :header-cell-style="tableHeaderColor"
          ref="Datatemplate_dataref"
          height="65vh"
          border
          :cell-style="{ padding: '5px 0', 'font-size': '13px' }"
        >
          <!-- fixed="left"  -->
          <!-- <el-table-column width="45" align="center" type="selection" /> -->
          <el-table-column align="center" type="index" label="序号" width="50">
          </el-table-column>
          <!-- <el-table-column align="center" prop="momComponentNo" width="100" label="零件序号">
                    </el-table-column> -->
          <el-table-column
            align="center"
            prop="momComponentDrawNo"
            label="零件图号"
          >
          </el-table-column>
          <el-table-column
            align="center"
            prop="momComponentName"
            label="零件名称"
          >
          </el-table-column>
          <el-table-column
            align="center"
            prop="momMaterial"
            label="材质"
          >
          </el-table-column>
          <!-- <el-table-column align="center" prop="momOutsideDiameter" label="外径">
                    </el-table-column> -->
          <el-table-column align="center" prop="momWallThickness" label="壁厚">
          </el-table-column>
          <!-- <el-table-column align="center" prop="momMatter" label="物料">
                    </el-table-column> -->
          <el-table-column
            align="center"
            prop="momShortName"
            label="工序"
          >
          </el-table-column>
          <!-- <el-table-column align="center" prop="momWeight" label="单重">
                    </el-table-column> -->
          <el-table-column
            align="center"
            prop="momProcessRoute"
            label="工艺路线"
          >
          </el-table-column>
          <el-table-column align="center" prop="xqs" label="需求数">
          </el-table-column>
          <el-table-column
            align="center"
            prop="momPlanQuantity"
            label="计划数"
          >
            <template slot-scope="{ row }">
              <el-input
                style="width: 95%"
                maxlength="5"
                oninput="value=value.replace(/[^0-9]/g,'')"
                v-model="row.momPlanQuantity"
                @blur="jhsblur(row)"
                placeholder="计划数"
                size="mini"
              ></el-input>
            </template>
          </el-table-column>
          <!-- <el-table-column
            align="center"
            prop="momPlanTime"
            width="150"
            label="计划时间"
          >
            <template slot-scope="{ row }">
              <el-date-picker
                style="width: 100%"
                v-model="row.momPlanTime"
                type="date"
                placeholder="计划时间"
                size="small"
              />
            </template>
          </el-table-column> -->
          <el-table-column
            align="center"
            width="120"
            prop="momProcedureName"
            label="下料形式"
          >
            <template slot-scope="{ row }">
              <div>
                {{ row.momProcedureName }}
              </div>
            </template>
          </el-table-column>
          <el-table-column
            align="center"
            fixed="right"
            width="80"
            prop="assemblyIssued"
            label="操作"
          >
            <template slot-scope="{ row }">
              <el-button size="mini" @click="view_change(row)">查看</el-button>
            </template>
          </el-table-column>
        </el-table>
        <!-- 导出的表格数据 -->
        <el-table
          :data="selectData"
          v-show="false"
          :header-cell-style="tableHeaderColor"
          id="exportData"
        >
          <el-table-column
            align="center"
            prop="momComponentDrawNo"
            label="零件图号"
          >
          </el-table-column>
          <el-table-column
            align="center"
            prop="momComponentName"
            label="零件名称"
          >
          </el-table-column>
          <el-table-column
            align="center"
            prop="momMaterial"
            label="材质"
          >
          </el-table-column>
          <el-table-column align="center" prop="momWallThickness" label="壁厚">
          </el-table-column>
          <el-table-column
            align="center"
            prop="momShortName"
            label="工序"
          >
          </el-table-column>
          <el-table-column
            align="center"
            prop="momProcessRoute"
            label="工艺路线"
          >
          </el-table-column>
          <el-table-column align="center" prop="xqs" label="需求数">
          </el-table-column>
          <el-table-column align="center" prop="momPlanQuantity" label="计划数">
          </el-table-column>
          <el-table-column
            align="center"
            prop="momProcedureName"
            label="下料形式"
          >
          </el-table-column>
        </el-table>
      </el-form>
    </modals>
    <!-- 工序调整 -->
    <modals
      ref="modalview"
      modal_title="工序调整"
      :disabled="disabled"
      save_title="保 存"
      @cancellation="cancellation_view(1)"
      top="4vh"
      modal_width="80%"
      @save="saveclick_view(1)"
    >
      <el-form size="small" label-width="80px">
        <div class="flex" style="padding-bottom: 10px">
          <el-button size="mini" @click="production_processes(1)"
            >新增工序</el-button
          >
          <el-button
            size="mini"
            :disabled="WeldDetails_selectdata.length == 0"
            @click="production_processes(2)"
            >删除工序</el-button
          >
        </div>
        <div style="margin-bottom: 10px">
          <el-table
            :data="WeldDetails_data"
            :cell-style="cellStyle"
            @row-click="Datatemplate_dataClick"
            @selection-change="(e) => Datatemplate_dataChange(e)"
            :header-cell-style="tableHeaderColor"
            ref="Datatemplate_dataref"
            height="63vh"
            border
          >
            <el-table-column width="45" align="center" type="selection" />
            <el-table-column
              align="center"
              type="index"
              label="序号"
              width="50"
            >
            </el-table-column>
            <el-table-column align="center" prop="processCode" label="工序编码">
            </el-table-column>
            <el-table-column
              align="center"
              width="250"
              prop="processName"
              label="工序名称"
            >
            </el-table-column>
            <el-table-column
              align="center"
              width="350"
              prop="processContent"
              label="工序内容"
            >
            </el-table-column>
            <!-- <el-table-column align="center"  prop="processType" label="工种">
                        </el-table-column> -->
            <el-table-column align="center" prop="processHour" label="工时">
            </el-table-column>
            <el-table-column
              align="center"
              prop="processFrequency"
              label="执行频率"
            >
            </el-table-column>
            <el-table-column align="center" width="120" prop="" label="操作">
              <template slot-scope="scope">
                <el-button
                  :disabled="scope.$index == 0"
                  @click.stop="moveUp(scope)"
                  >↑</el-button
                >
                <el-button
                  :disabled="scope.$index == WeldDetails_data.length - 1"
                  @click.stop="moveDown(scope)"
                  >↓</el-button
                >
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-form>
    </modals>
    <!-- 新增工序调整列表 -->
    <modals
      ref="addmodalview"
      modal_title="新增工序"
      :disabled="disabled"
      save_title="确 定"
      @cancellation="cancellation_view(2)"
      top="4vh"
      modal_width="80%"
      @save="saveclick_view(2)"
    >
      <el-form size="small" label-width="80px">
        <div style="margin-bottom: 10px">
            <div class="flex header_view">
            <div>
              工序名称：
              <el-input
                style="width: 150px"
                v-model="processName"
                clearable
                @keyup.enter.native="getStandardProcessData(1)"
                placeholder="工序名称"
                size="mini"
              ></el-input>
            </div>
           
          </div>
          <VTable
            :isBorder="true"
            :handleRow="true"
            isType="selection"
            :columns="NewProcess_columns"
            ref="NewProcess_dataref"
            height="62vh"
            :table-data="NewProcessList"
            @handleRowClick="NewProcess_dataClick"
            :isPagination="isPagination2"
            @handlePageSize="handlePageSize2"
            @handlePageNumber="handlePageNumber2"
            @selection-change="NewProcess_dataChange"
          >
          </VTable>
        </div>
      </el-form>
    </modals>
     <!-- 工序调整 -->
    <modals
      ref="viewtheprocess"
      modal_title="查看工序"
      :button_show="false"
      @cancellation="cancellation_view(3)"
      top="4vh"
      modal_width="80%"
    >
      <el-form size="small" label-width="80px">
        <div style="margin-bottom: 10px">
          <el-table
            :data="processList"
            :cell-style="cellStyle"
            :header-cell-style="tableHeaderColor"
            :height="tableHeight"
            border
          >
            <el-table-column
              align="center"
              type="index"
              label="序号"
              width="50"
            >
            </el-table-column>
            <el-table-column align="center" prop="processCode" label="工序编码">
            </el-table-column>
            <el-table-column
              align="center"
              prop="processName"
              label="工序名称"
            >
            </el-table-column>
            <el-table-column
              align="center"
              prop="processContent"
              label="工序内容"
            >
            </el-table-column>
            <!-- <el-table-column align="center"  prop="processType" label="工种">
                        </el-table-column> -->
            <el-table-column align="center" prop="processHour" label="工时">
            </el-table-column>
            <el-table-column
              align="center"
              prop="processFrequency"
              label="执行频率"
            >
            </el-table-column>
          
          </el-table>
        </div>
      </el-form>
    </modals>
  </div>
</template>

<script>
import * as XLSX from "xlsx";
import FileSaver from "file-saver";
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
      processList:[],  //工序查看弹窗数据 
      tableHeight:'',
      momPlanTime: "", //批量修改计划时间的值
      checkbox_index: 0,
      topLevelNodes: [],
      leftdata: "",
      defaultProps: {
        children: "children",
        label: "label",
      },
      treedata: [],
      showAll: true, //收起/展开图标
      WeldDetails_selectdata: [], //工序调整选中的数据
      WeldDetails_data: [], //工序调整数据

      NewProcessList: [], //新增工序的列表
      NewProcess_selectdata: [], //新增工序选中的数据
      declarantTime: [], //报检筛选日期
      Datatemplate_data: [],
      handleRowClickdata: {}, //主列表行点击数据
      selection: [], //检验标准列表默认选中的数据
      // 主列表筛选条件
      queryVo: {
        jobNumber: "", //工号
        // partDrawingNumber: '',   //部件图号
        partOrderPlanId_momPlanYear: "", //年度
        partOrderPlanId_momPlanMonthly: [], //月度 多选
      },
      tableform: {
        momShortName:'',
        momProcedureName:'',
        momComponentNo: "",
        momComponentDrawNo: "",
        momComponentName: "",
        momMaterial: "",
        momOutsideDiameter: "",
        momWallThickness: "",
        momMatter: "",
        momCuttingSize: "",
      },
      momBatchOrderId: "", //点击查看按钮获取的分批ID
      expands: [],
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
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
      processName:'', //工序名称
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
      // 新增工序分页参数
      isPagination2: {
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
      window.onresize = () => {
        return (() => {
          this.tableHeight = window.innerHeight - 170+'px'
        })()
      }
  },
  created() {
    this.tableHeight = window.innerHeight - 170+'px'
    this.get_month(); //获取所有月份
    this.getPartOrderDate(); //获取左侧数据列表
  },
  methods: {
    // 上移
    moveUp(scope) {
      let index = scope.$index;
      let temp = this.WeldDetails_data[index];
      this.WeldDetails_data.splice(index, 1);
      this.WeldDetails_data.splice(index - 1, 0, temp); // 插入到前一个位置
    },
    // 下移
    moveDown(scope) {
      let index = scope.$index;
      let temp = this.WeldDetails_data[index];
      this.WeldDetails_data.splice(index, 1);
      this.WeldDetails_data.splice(index + 1, 0, temp); // 插入到后一个位置
    },
    // 禁用多选框
    checkSelectSet(row, index) {
      //row 就是每行的数据
      //return : false  就是禁用
      //return : true  不禁用
      if (!row.selectdisable) {
        return true;
      } else {
        return false;
      }
    },
    // 点击暂开收起
    handleExpandChange(row, expandedRows) {
      let index = this.tableData.findIndex(function (item) {
        return item.momBatchOrderId === row.momBatchOrderId;
      });
      if (expandedRows.length > 0) {
        let loadingInstance = this.$Loading.service();
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106New/getDetailData",
            {
              momJobNumber: row.momJobNumber,
              momComponentDrawNo: row.momComponentDrawNo,
              momCompCode:row.momCompCode
            }
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status == 200) {
              if (res.data.status == 200) {
                this.tableData[index].dataFileList = res.data.data || [];
              } else {
                this.tableData[index].dataFileList = [];
                this.$message({
                  type: "error",
                  message: res.data.info || "查询失败！",
                });
              }
            } else {
              this.tableData[index].dataFileList = [];
            }
          });
      }
    },

    getRowKeys(row) {
      return row.momBatchOrderId;
    },
    // 导出数据
    exportExcel() {
      let loadingInstance = this.$Loading.service();
      this.selectData.forEach((item) => {
        if (item.momPlanTime) {
          item.momPlanTime = util.datachange2(item.momPlanTime);
        }
      });
      setTimeout(() => {
        var xlsxParam = { raw: true }; // 导出的内容只做解析，不进行格式转换
        let wb;
        wb = XLSX.utils.table_to_book(
          document.querySelector("#exportData"),
          xlsxParam
        );
        var wbout = XLSX.write(wb, {
          bookType: "xlsx",
          bookSST: true,
          type: "array",
        });
        try {
          FileSaver.saveAs(
            new Blob([wbout], { type: "application/octet-stream" }),
            "备料计划.xlsx"
          );
        } catch (e) {
          if (typeof console !== "undefined") {
          }
        }
        return wbout;
      }, 300);
      setTimeout(() => {
        this.$nextTick(() => {
          loadingInstance.close();
        });
        this.$message({ type: "success", message: "导出成功!" });
      }, 800);
    },
    // 批量修改计划时间
    batchupdate_momPlanTime() {
      if (!this.momPlanTime) {
        this.$message({ type: "error", message: "请先选择计划时间!" });
        return;
      }
      this.selectData.forEach((item) => {
        item.momPlanTime = this.momPlanTime;
      });
      this.momPlanTime = "";
    },
    // 新增的数据背景变色
    cellStyle({ row, column, rowIndex, columnIndex }) {
      if (row.isAdd == undefined) {
        return;
      }
      if (row.isAdd) {
        return "background-color:#fef6f6; padding: 5px 0, font-size: 13px";
      }
    },
    // 查询历史数据
    getLastHistoryProcessData(row) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106New/getLastHistoryProcessData",
          {
            momJobNumber: row.momJobNumber,
            momComponentDrawNo: row.momComponentDrawNo,
            momType: 0, //0备料 1机加
          }
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                this.$confirm("是否替换为上一次的历史工序数据?", "温馨提示", {
                  confirmButtonText: "确定",
                  cancelButtonText: "取消",
                  showClose: false,
                  type: "warning",
                })
                  .then(() => {
                    this.WeldDetails_data = res.data.data;
                  })
                  .catch(() => {
                    if (row.processList && row.processList.length > 0) {
                      this.WeldDetails_data = row.processList;
                    } else {
                      this.getProcessList(row);
                    }
                  });
              } else {
                this.getProcessList(row);
              }
            } else {
              this.$message.error(res.data.info || "获取历史数据失败!");
            }
          }
        });
    },
    // 新增工序 删除工序
    production_processes(type) {
      if (type == 1) {
        this.processName=''
        this.$refs.addmodalview.handchange(true);
        this.NewProcessList = [];
        this.isPagination2.pageNumber = 1;
        setTimeout(() => {
          this.getStandardProcessData();
        }, 100);
      } else {
        this.$confirm("确定要删除吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
            this.WeldDetails_selectdata.forEach((item, index) => {
              this.WeldDetails_data.forEach((item2, index2) => {
                if (item.processCode == item2.processCode) {
                  this.WeldDetails_data.splice(
                    index2,
                    this.WeldDetails_selectdata.length
                  );
                }
              });
            });
          })
          .catch(() => {});
      }
    },
    //主列表 一页显示条数
    handlePageSize2(e) {
      this.isPagination2.pageSize = e;
      this.getStandardProcessData();
    },
    // 主列表 页码
    handlePageNumber2(e) {
      this.isPagination2.pageNumber = e;
      this.getStandardProcessData();
    },
    // 获取新增工序调整列表
    getStandardProcessData(e) {
      if(e==1){this.isPagination2.pageNumber=1}
      let loadingInstance = this.$Loading.service();
      let processcodes = [];
      this.WeldDetails_data.forEach((item) => {
        processcodes.push(item.processCode);
      });
      this.processName = util.trim(this.processName);
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106New/getStandardProcessData",
          {
            processCodes: processcodes.join(","),
            processName:this.processName,
            currentPage: this.isPagination2.pageNumber,
            pageSize: this.isPagination2.pageSize,
          }
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          // console.log('新增工序调整列表', res)
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                res.data.data.forEach((item) => {
                  item.isAdd = true;
                });
              }
              this.isPagination2.total = res.data.totality;
              this.NewProcessList = res.data.data;
            } else {
              this.NewProcessList = [];
              this.isPagination2.total = 0;
              this.$message.error(res.data.info);
            }
          }
        });
    },
    // 查询工序调整列表
    getProcessList(row) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106New/getProcessList/" +
            row.momBatchOrderId
        )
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
      this.queryVo = util.funtrim(this.queryVo);
      this.tableform = util.resetForm(this.tableform);
      var data = this.queryVo.partOrderPlanId_momPlanYear
        ? new Date(this.queryVo.partOrderPlanId_momPlanYear)
        : "";
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106New/getJobNumberData",
          {
            momJobNumber: this.queryVo.jobNumber,
            // momPartsDrawingNumber: this.queryVo.partDrawingNumber,
            startYear: this.queryVo.partOrderPlanId_momPlanYear
              ? data.getFullYear() + ""
              : "",
            startMonth: this.queryVo.partOrderPlanId_momPlanMonthly.join(","),
          }
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                res.data.data.forEach((item) => {
                  item.label = item.date;
                });
                this.treedata = res.data.data;
                this.treedata.forEach((item, index) => {
                  item.children = item.data || [];
                  item.children.forEach((items) => {
                    items.label = items.momJobNumber;

                    // + '-' + items.momPartsDrawingNumber
                  });
                });
                // 判断是否展开第一级
                if (this.treedata.length == 1) {
                  this.topLevelNodes = [this.treedata[0].date];
                } else {
                  this.topLevelNodes = [];
                }

                // this.treedata.forEach((item,index)=>{
                //     if (index == 0) {
                //             if (item.children && item.children.length > 0) {
                //                 this.$refs.tree.setCurrentKey(item.children[0].id)
                //                 this.$forceUpdate()
                //             }
                //     }
                // })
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
        this.tableform = util.resetForm(this.tableform);
        this.handleRowClickdata = data;
        this.isPagination.pageNumber = 1;
        this.leftdata = data;
        this.loadData(data);
      }
    },
    // 点击查看按钮 打开查看弹窗
    view_change(row) {
      this.$refs.modalview.handchange(true);
      this.plandata = row;
      this.momBatchOrderId = row.momBatchOrderId;
      setTimeout(() => {
        this.getLastHistoryProcessData(row);
      }, 100);
    },
    // 工序调整弹窗保存 1工序调整保存 2新增工序确定
    saveclick_view(e) {
      if (e == 1) {
        if (this.WeldDetails_data.length == 0) {
          this.$message.error("请新增工序后再点击保存!");
          return;
        }
        this.selectData.forEach((item, index) => {
          if (item.momBatchOrderId == this.momBatchOrderId) {
            item.processList = [];
            item.processList = this.WeldDetails_data;
            item.processList.forEach((item, index) => {
              item.processSerialnumber = index + 1;
            });
          }
        });
        this.$message.success("工序调整成功！");
        this.WeldDetails_data = [];
        this.cancellation_view(1);
      
      } else {
        if (this.NewProcess_selectdata.length == 0) {
          this.$message.error("请选择工序!");
          return;
        }
        // 将数据拼接到工序调整列表前面
        // this.WeldDetails_data.unshift(...this.NewProcess_selectdata);
        this.WeldDetails_data = this.WeldDetails_data.concat(
          this.NewProcess_selectdata
        );
        // 关闭新增工序弹窗
        this.cancellation_view(2);
      }
    },
    // 关闭工序调整弹窗 1工序调整 2新增工序
    cancellation_view(e) {
      if (e == 1) {
        let isAddList = [];
        this.WeldDetails_data.forEach((item) => {
          if (item.isAdd) {
            isAddList.push(item);
          }
        });
        this.WeldDetails_data = [];
        this.$refs.modalview.handchange(false);
        // }
      } else if(e==2){
        this.$refs.addmodalview.handchange(false);
      }else{
         this.processList=[]
        this.$refs.viewtheprocess.handchange(false);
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
      this.queryVo.partOrderPlanId_momPlanMonthly = [util.formatMonth(currentMonth)];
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
          id: util.formatMonth(item),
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

    // 工序调整已选中的数据
    Datatemplate_dataChange(e) {
      this.WeldDetails_selectdata = e;
    },
    // 工序调整点击当前行选中
    Datatemplate_dataClick(row) {
      this.$refs.Datatemplate_dataref.toggleRowSelection(row);
    },
    // 新增工序已选中的数据
    NewProcess_dataChange(e) {
      this.NewProcess_selectdata = e;
    },
    // 新增工序行选中事件
    NewProcess_dataClick(row) {
      this.$refs.NewProcess_dataref.toggleRowSelection(row);
    },
    // 探伤任务弹窗取消
    cancellation_renwu() {
      this.$refs.modalrenwu.handchange(false);
    },
    // 计划弹窗确定
    saveclick_renwu(e) {
      if (this.selectData.length == 0) {
        this.$message.error({ message: "暂无可保存的数据！" });
        return;
      }
      for (let index = 0; index < this.selectData.length; index++) {
        if (this.selectData[index].momPlanQuantity == "") {
          this.$message.error({
            message: "请输入第" + (index + 1) + "行的计划数",
          });
          return;
        }
        if (this.selectData[index].momPlanTime == "") {
          this.$message.error({
            message: "请选择第" + (index + 1) + "行的计划时间",
          });
          return;
        }
        this.selectData[index].momPlanTime = util.datachange2(
          this.selectData[index].momPlanTime
        );
      }
      const loading = this.$loading({
        lock: true,
        text: "正在保存...",
        spinner: "el-icon-loading",
      });
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106New/savePlanData",
          this.selectData
        )
        .then((res) => {
          loading.close();
          // console.log('保存计划数据',res)
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message.success({ message: "数据保存成功！" });
              this.cancellation_renwu();
              this.loadData(this.leftdata);
            } else {
              this.$message.error({
                message: res.data.info || "数据保存失败！",
              });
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
    loadData(data) {
      this.tableform = util.funtrim(this.tableform);
      let loadingInstance = this.$Loading.service();
      data.currPage = this.isPagination.pageNumber;
      data.pageSize = this.isPagination.pageSize;
      data.momComponentNo = this.tableform.momComponentNo;
      data.momComponentDrawNo = this.tableform.momComponentDrawNo;
      data.momComponentName = this.tableform.momComponentName;
      data.momMaterial = this.tableform.momMaterial;
      data.momOutsideDiameter = this.tableform.momOutsideDiameter;
      data.momWallThickness = this.tableform.momWallThickness;
      data.momMatter = this.tableform.momMatter;
      data.momCuttingSize = this.tableform.momCuttingSize;
      data.momProcedureName=this.tableform.momProcedureName;
      data.momShortName=this.tableform.momShortName;
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106New/getMainData",
          data
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                res.data.data.forEach((item) => {
                  item.dataFileList = []; //子级列表默认空
                  item.momCuttingSize = item.momCuttingSize || "-"; //下料尺寸
                  item.momInventory = item.momInventory || 0; //库存数
                  item.momPlannedQuantity = item.momPlannedQuantity || 0; //已计划数
                  item.momNetDemand =
                    Number(item.momDesignQuantity) - Number(item.momInventory);
                  if (
                    Number(item.momDesignQuantity) -
                      Number(item.momPlannedQuantity) <
                    1
                  ) {
                    item.selectdisable = true;
                  } else {
                    item.selectdisable = false;
                  }
                });
              }
              this.tableData = res.data.data;
              this.isPagination.total = res.data.total;
              if(this.tableData.length>0){
                  this.$nextTick(() => {
                    this.$refs.multipleTable.doLayout();
                    // this.$refs.multipleTable.clearSelection();  // 假设你的表格有 ref="table"
                  });
              }
            
            } else {
              this.tableData = [];
              this.$message.error(res.data.info);
            }
          } else {
            this.tableData = [];
          }
        });
    },

    // 1计划 2查询 3查看计划 4撤回
    inspectclick(e,row) {
      if (e == 1) {
        this.inspecttype = e;
        this.selectData.forEach((item) => {
          // item.momPlanTime='', //计划时间
          item.xqs =
            Number(item.momDesignQuantity) - Number(item.momPlannedQuantity); //需求数
          item.momPlanQuantity = item.xqs; //本次计划量
        });
        this.$refs.modalrenwu.handchange(true); //打开弹窗
      } else if(e==2){
        this.isPagination.pageNumber = 1;
        this.loadData(this.handleRowClickdata);
      }else if (e == 3) {
         this.processList=row.processList
        this.$refs.viewtheprocess.handchange(true);
      }else{
        this.$confirm("确定要撤回吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
          const loading = this.$loading({
            lock: true,
            text: "正在撤回...",
            spinner: "el-icon-loading",
          });
          // momtype 备料0  机加1
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106New/withdraw/0",[row]).then((res) => {
              loading.close();
              if (res.status == 200) {
                if (res.data.status == 200) {
                  this.$message.success({ message: "撤回成功！" });
                  setTimeout(() => {
                    this.loadData(this.leftdata);
                  }, 300);
                } else {
                  this.$message.error({
                    message: res.data.info || "撤回失败！",
                  });
                }
              }
            });
        }).catch(() => {

        });
      }
    },
    // 主列表行点击事件
    handleRowClick(row) {
      if (row.selectdisable) {
        return;
      }
      this.tableData.forEach((item) => {
        if (row.momBatchOrderId == item.momBatchOrderId) {
          this.$refs.multipleTable.toggleRowSelection(row);
        }
      });
      // this.handleRowClickdata = row
    },

    // 重置主列表筛选条件
    resetForm() {
      this.queryVo = util.resetForm(this.queryVo);
      this.isPagination.pageNumber = 1;
      this.getPartOrderDate();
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
.el-pagination {
  position: absolute;
  right: 20px;
  padding: 0;
}
::v-deep .el-dialog__body {
  padding: 15px !important;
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

.header_views {
  flex-wrap: wrap;
  /* width: 99%; */
  margin: auto;
  padding-bottom: 0px;
}

.header_views > div {
  margin-right: 10px;
  margin-bottom: 10px;
}

.el-table--mini {
  font-size: 13px;
}

.el-table__empty-text {
  line-height: 200px;
}
</style>
