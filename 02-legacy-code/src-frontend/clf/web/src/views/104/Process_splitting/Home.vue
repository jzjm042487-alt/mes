<template>
  <div>
    <!-- 搜索栏-->
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form
          :model="queryVo"
          @submit.native.prevent
          label-width="100px"
          class="fx fx-warp"
        >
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
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center">
            <el-button size="small" @click="getPartOrderDate(1)">筛选</el-button>
            <el-button size="small" :disabled="tableData.length==0" @click="ADDbreakdown">拆分</el-button>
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
        <!-- 右侧列表 -->
        <div style="width: 80%" class="table-body fx-fill">
          <!-- selection -->
          <VTable
            :isBorder="true"
            :handleRow="false"
            :isIndex="false"
            isType=""
            :columns="columns"
            ref="multipleTable"
            :height="tableHeight"
            :table-data="tableData"
            :isPagination="isPagination"
            @handlePageSize="handlePageSize"
            @handlePageNumber="handlePageNumber"
          >
            <template slot="processcontent" slot-scope="{ row }">
              <span v-if="!row.isupdate">{{ row.processcontent }}</span>
              <el-input
                v-else size="small"
                type="textarea"
                style="width: 98%"
                :rows="4"
                placeholder="工序内容"
                v-model="row.processcontent"
              >
              </el-input>
            </template>
            <template slot="djgs" slot-scope="{ row }">
              <span v-if="!row.isupdate">{{ row.djgs }}</span>
              <el-time-select
                v-else size="small"
                style="width: 98%"
                v-model="row.djgs"
                :picker-options="{
                  start: '00:01',
                  step: '00:01',
                  end: '59:59',
                }"
                placeholder="单件工时"
              >
              </el-time-select>
            </template>
            <template slot="hjgs" slot-scope="{ row }">
              <span v-if="!row.isupdate">{{ row.hjgs }}</span>
              <el-time-select
                v-else size="small"
                style="width: 98%"
                v-model="row.hjgs"
                :picker-options="{
                  start: '00:01',
                  step: '00:01',
                  end: '59:59',
                }"
                placeholder="合计工时"
              >
              </el-time-select>
            </template>
            <template slot="zjgs" slot-scope="{ row }">
              <span v-if="!row.isupdate">{{ row.zjgs }}</span>
              <el-time-select
                v-else size="small"
                style="width: 98%"
                v-model="row.zjgs"
                :picker-options="{
                  start: '00:01',
                  step: '00:01',
                  end: '59:59',
                }"
                placeholder="准结工时"
              >
              </el-time-select>
            </template>
            <!-- 0：H点   1：W点  9：未知 -->
            <template slot="qcpointtype" slot-scope="{ row }">
              <span v-if="row.qcpointtype == 0">H点</span>
              <span v-if="row.qcpointtype == 1">W点</span>
              <span v-if="row.qcpointtype == 9"></span>
            </template>

            <template slot="action" slot-scope="{ row }">
              <el-button
                size="small"
                v-if="!row.isupdate"
                @click.stop="rowitem_change(row, 1)"
                >编辑</el-button
              >
              <el-button
                size="small"
                style="
                  background-color: rgb(103, 194, 58);
                  border-color: rgb(103, 194, 58);
                "
                v-else
                @click.stop="rowitem_change(row, 2)"
                >保存</el-button
              >
            </template>
          </VTable>
        </div>
      </div>
    </div>
    <!-- 同步拆分弹窗 -->
    <el-dialog
      title="同步拆分"
      top="4vh"
      center
      :visible.sync="synchronizepopup"
      width="90%"
      :close-on-click-modal="false"
      :show-close="false"
    >
      <div >
        <VTable
          :isBorder="true"
          :handleRow="true"
          :isIndex="false"
          isType="selection"
          :columns="synchronizecolumns"
          ref="multipleTable2"
          height="30vh"
          :table-data="synchronizeList"
          @checkbox-change="handleRowClick"
          @handleRowClick="handleRowClick"
          @selection-change="handleSelectionChange"
        >
          <!-- 下发状态（0：未下发 1：已下发） -->
          <template slot="hasissued" slot-scope="{ row }">
             <el-tag size="small" type="success" v-if="row.hasissued == '1'" effect="dark">已下发</el-tag>
             <el-tag size="small" type="" v-else effect="dark">未下发</el-tag>
          </template>
          <!-- 生产状态（0：未生产 1：已生产） -->
          <template slot="orderStatus" slot-scope="{ row }">
             <el-tag size="small" type="success" v-if="row.orderStatus == '1'" effect="dark">已生产</el-tag>
             <el-tag size="small" type="" v-else effect="dark">未生产</el-tag>
          </template>
           <!-- 备注 -->
          <template slot="remarks" slot-scope="{ row }">
             <span v-if="row.hasissued == '1'">会将已派发已生产的任务进行撤回拆分后,请重新进行下发和报工</span>
             <span v-else>可正常进行拆分</span>
          </template>
        </VTable>
        <div style="padding-bottom:10px;font-weight: 600;">拆分详情</div>
        <VTable
          :isIndex="false"
          :columns="synchronizecolumns2"
          height="36vh"
          :table-data="hanDispatchworkList"
        >
          <template slot="processcontent" slot-scope="{ row }">
            <span v-if="!row.isupdate">{{ row.processcontent }}</span>
            <el-input
              v-else size="small"
              type="textarea"
              style="width: 98%"
              :rows="4"
              placeholder="工序内容"
              v-model="row.processcontent"
            >
            </el-input>
          </template>
          <template slot="djgs" slot-scope="{ row }">
            <span v-if="!row.isupdate">{{ row.djgs }}</span>
            <el-time-select
              v-else size="small"
              style="width: 98%"
              v-model="row.djgs"
              :picker-options="{
                start: '00:01',
                step: '00:01',
                end: '59:59',
              }"
              placeholder="单件工时"
            >
            </el-time-select>
          </template>
          <template slot="hjgs" slot-scope="{ row }">
            <span v-if="!row.isupdate">{{ row.hjgs }}</span>
            <el-time-select
              v-else size="small"
              style="width: 98%"
              v-model="row.hjgs"
              :picker-options="{
                start: '00:01',
                step: '00:01',
                end: '59:59',
              }"
              placeholder="合计工时"
            >
            </el-time-select>
          </template>
          <template slot="zjgs" slot-scope="{ row }">
            <span v-if="!row.isupdate">{{ row.zjgs }}</span>
            <el-time-select
              v-else size="small"
              style="width: 98%"
              v-model="row.zjgs"
              :picker-options="{
                start: '00:01',
                step: '00:01',
                end: '59:59',
              }"
              placeholder="准结工时"
            >
            </el-time-select>
          </template>
          <!-- 0：H点   1：W点  9：未知 -->
          <template slot="qcpointtype" slot-scope="{ row }">
            <span v-if="row.qcpointtype == 0">H点</span>
            <span v-if="row.qcpointtype == 1">W点</span>
            <span v-if="row.qcpointtype == 9"></span>
          </template>
        </VTable>
      </div>
      <div
        class="flex"
        style="align-items: center; justify-content: center; padding-top: 20px"
      >
        <el-button size="small" @click="cancellation(3)">取消</el-button>
        <el-button size="small" @click="saveclick(2)">拆分</el-button>
      </div>
    </el-dialog>
    <!-- 按范围拆分弹窗 clearable-->
    <el-dialog
      title="按范围拆分"
      top="4vh"
      center
      :visible.sync="scopepopup"
      width="90%"
      :close-on-click-modal="false"
      :show-close="false"
    >
      <div>
        <el-form
          :model="Splitbyscopeform"
          @submit.native.prevent
          label-width="100px"
          class="fx fx-warp"
        >
          <div
            class="flex header_view"
            style="justify-content: flex-start;align-items: center; width: 100%"
          >
            <div>
              <span style="color: red">*</span>
              开始工序：
              <el-select 
                style="width: 150px"
                v-model="Splitbyscopeform.startprocessserialnumber"
                filterable
                
                size="mini"
                placeholder="开始工序"
              >
                <el-option
                  v-for="(item, index) in queryProcedureList"
                  :key="index"
                  :label="item.processinfo"
                  :value="item.processserialnumber"
                ></el-option>
              </el-select>
            </div>
            <div>
              <span style="color: red">*</span>
              结束工序：
              <el-select
                style="width: 150px"
                v-model="Splitbyscopeform.endprocessserialnumber"
                filterable
                
                size="mini"
                placeholder="结束工序"
              >
                <el-option
                  v-for="(item, index) in queryProcedureList"
                  :key="index"
                  :label="item.processinfo"
                  :value="item.processserialnumber"
                ></el-option>
              </el-select>
            </div>
            <div>
              <el-button size="small"
                :disabled="
                  !Splitbyscopeform.endprocessserialnumber ||
                  !Splitbyscopeform.startprocessserialnumber
                "
                @click="get_SplitbyscopeList"
                >查询</el-button
              >
            </div>
             <div>
              <el-button size="small"
                :disabled="SplitbyscopeList.length == 0"
                @click="WeldNumberList_change"
                >拆分</el-button
              >
            </div>
          </div>
        </el-form>
        <VTable
          :isIndex="true"
          isType="selection"
          ref="SplitbyscopeListref"
           @selection-change="handleSelectionChange3"
          :columns="Splitbyscopecolumns"
          :height="tableHeight3"
          :table-data="SplitbyscopeList"
        >
          <template slot="processcontent" slot-scope="{ row }">
            <span v-if="!row.isupdate">{{ row.processcontent }}</span>
            <el-input
              v-else size="small"
              type="textarea"
              style="width: 98%"
              :rows="4"
              placeholder="工序内容"
              v-model="row.processcontent"
            >
            </el-input>
          </template>
          <template slot="djgs" slot-scope="{ row }">
            <span v-if="!row.isupdate">{{ row.djgs }}</span>
            <el-time-select
              v-else size="small"
              style="width: 98%"
              v-model="row.djgs"
              :picker-options="{
                start: '00:01',
                step: '00:01',
                end: '59:59',
              }"
              placeholder="单件工时"
            >
            </el-time-select>
          </template>
          <template slot="hjgs" slot-scope="{ row }">
            <span v-if="!row.isupdate">{{ row.hjgs }}</span>
            <el-time-select
              v-else size="small"
              style="width: 98%"
              v-model="row.hjgs"
              :picker-options="{
                start: '00:01',
                step: '00:01',
                end: '59:59',
              }"
              placeholder="合计工时"
            >
            </el-time-select>
          </template>
          <template slot="zjgs" slot-scope="{ row }">
            <span v-if="!row.isupdate">{{ row.zjgs }}</span>
            <el-time-select
              v-else size="small"
              style="width: 98%"
              v-model="row.zjgs"
              :picker-options="{
                start: '00:01',
                step: '00:01',
                end: '59:59',
              }"
              placeholder="准结工时"
            >
            </el-time-select>
          </template>
          <!-- 0：H点   1：W点  9：未知 -->
          <template slot="qcpointtype" slot-scope="{ row }">
            <span v-if="row.qcpointtype == 0">H点</span>
            <span v-if="row.qcpointtype == 1">W点</span>
            <span v-if="row.qcpointtype == 9"></span>
          </template>

          <template slot="action" slot-scope="{ row }">
             
            <el-button
              size="small"
              v-if="!row.isupdate"
              @click.stop="rowitem_change(row, 1)"
              >编辑</el-button
            >
            <el-button
              size="small"
              style="
                background-color: rgb(103, 194, 58);
                border-color: rgb(103, 194, 58);
              "
              v-else
              @click.stop="rowitem_change(row, 2)"
              >保存</el-button
            >
            <el-button size="small" v-if="row.isshowcopy" @click.stop="rowitem_change(row, 3)">复制</el-button >
          </template>
        </VTable>
      </div>
      <div
        class="flex"
        style="align-items: center; justify-content: center; padding-top: 20px"
      >
        <el-button size="small" @click="cancellation(1)">取消</el-button>
        <el-button size="small" @click="saveclick(3)">确定</el-button>
      </div>
    </el-dialog>

    <!-- 拆分弹窗 -->
    <modals
      ref="modalbreakdown"
      modal_title="拆分"
      save_title="同步拆分"
      @cancellation="cancellation(2)"
      top="4vh"
      modal_width="90%"
      @save="saveclick(1)"
    >
      <div style="position: absolute; top: 25px; left: 17px">
        <el-button size="small" :disabled="hanDispatchworkList.length==0" @click="Splitbyscopechange"
          >按范围拆分</el-button
        >
      </div>
      <VTable
        :isIndex="false"
        :columns="hanDispatchworkcolumns"
        :height="tableHeight2"
        :table-data="hanDispatchworkList"
      >
        <template slot="processcontent" slot-scope="{ row }">
          <span v-if="!row.isupdate">{{ row.processcontent }}</span>
          <el-input
            v-else size="small"
            type="textarea"
            style="width: 98%"
            :rows="4"
            placeholder="工序内容"
            v-model="row.processcontent"
          >
          </el-input>
        </template>
        <template slot="djgs" slot-scope="{ row }">
          <span v-if="!row.isupdate">{{ row.djgs }}</span>
          <el-time-select
            v-else size="small"
            style="width: 98%" 
            v-model="row.djgs"
            :picker-options="{
              start: '00:01',
              step: '00:01',
              end: '59:59',
            }"
            placeholder="单件工时"
          >
          </el-time-select>
        </template>
        <template slot="hjgs" slot-scope="{ row }">
          <span v-if="!row.isupdate">{{ row.hjgs }}</span>
          <el-time-select
            v-else size="small"
            style="width: 98%"
            v-model="row.hjgs"
            :picker-options="{
              start: '00:01',
              step: '00:01',
              end: '59:59',
            }"
            placeholder="合计工时"
          >
          </el-time-select>
        </template>
        <template slot="zjgs" slot-scope="{ row }">
          <span v-if="!row.isupdate">{{ row.zjgs }}</span>
          <el-time-select
            v-else size="small"
            style="width: 98%"
            v-model="row.zjgs"
            :picker-options="{
              start: '00:01',
              step: '00:01',
              end: '59:59',
            }"
            placeholder="准结工时"
          >
          </el-time-select>
        </template>
        <!-- 0：H点   1：W点  9：未知 -->
        <template slot="qcpointtype" slot-scope="{ row }">
          <span v-if="row.qcpointtype == 0">H点</span>
          <span v-if="row.qcpointtype == 1">W点</span>
          <span v-if="row.qcpointtype == 9"></span>
        </template>

        <template slot="action" slot-scope="{ row }">
          <el-button
            size="small"
            v-if="!row.isupdate"
            @click.stop="rowitem_change(row, 1)"
            >编辑</el-button
          >
          <el-button
            size="small"
            style="
              background-color: rgb(103, 194, 58);
              border-color: rgb(103, 194, 58);
            "
            v-else
            @click.stop="rowitem_change(row, 2)"
            >保存</el-button
          >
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
      totalWeldNumber:'', //总焊缝数
      WeldNumber:[], //焊缝编号选择的数据
      WeldNumberList:[],  //焊口编号下拉数据
      // 同步拆分弹窗
      synchronizeList: [],
      synchronizecolumns: [
        {
          label: "工号",
          width: "120",
          prop: "momjobnumber",
          align: "center",
        },
        {
          label: "部件图号",
          width: "120",
          prop: "mompartdrawingnumber",
          align: "center",
        },
        {
          label: "零件图号",
          width: "120",
          prop: "componentdrawingnumber",
          align: "center",
        },
        {
          label: "流转卡号",
          width: "250",
          prop: "craftfilenumber",
          align: "center",
        },
        {
          label: "下发状态",
          width: "120",
          slot: "hasissued",
          align: "center",
        },
        {
          label: "生产状态",
          width: "120",
          slot: "orderStatus",
          align: "center",
        },
        {
          label: "备注",
          slot: "remarks",
          align: "center",
        },
      ],
      synchronizecolumns2:[
        {
          label: "工序序号",
          width: "100",
          prop: "processserialnumber",
          align: "center",
        },
        {
          label: "焊缝编号",
          width: "120",
          prop: "weldNo",
          align: "center",
        },
        {
          label: "焊缝数量",
          width: "120",
          prop: "weldsNumber",
          align: "center",
        },
        {
          label: "拆分数量",
          width: "120",
          prop: "qty",
          align: "center",
        },
        {
          label: "工序名称",
          width: "120",
          prop: "processname",
          align: "center",
        },
        {
          label: "工序内容",
          width: "280",
          slot: "processcontent",
          align: "center",
        },
        {
          label: "单件工时",
          width: "150",
          prop: "djgs",
          slot: "djgs",
          align: "center",
        },
        {
          label: "合计工时",
          width: "150",
          prop: "hjgs",
          slot: "hjgs",
          align: "center",
        },
        {
          label: "准结工时",
          width: "150",
          align: "center",
          prop: "zjgs",
          slot: "zjgs",
        },
        {
          label: "WPS号",
          width: "120",
          prop: "momzcwjandhc",
          align: "center",
        },
        {
          label: "设备",
          width: "120",
          prop: "momsb",
          align: "center",
        },
        {
          label: "工种",
          width: "120",
          prop: "momgz",
          align: "center",
        },
        {
          label: "工装图号",
          width: "120",
          prop: "momgzth",
          align: "center",
        },
        {
          label: "控制点",
          width: "120",
          slot: "qcpointtype",
          align: "center",
        },
      ],
      // 按范围拆分弹窗数据
      SplitbyscopeList: [], //按范围拆分列表数据
      SplitbyscopeListids:[], //选中的数据
      Splitbyscopecolumns: [
        {
          label: "工序序号",
          width: "100",
          prop: "processserialnumber",
          align: "center",
        },
        {
          label: "焊缝编号",
          width: "120",
          prop: "weldNos",
          align: "center",
        },
        {
          label: "焊缝数量",
          width: "120",
          prop: "weldsNumber",
          align: "center",
        },
        {
          label: "拆分数量",
          width: "120",
          prop: "qty",
          align: "center",
        },
        {
          label: "工序名称",
          width: "120",
          prop: "processname",
          align: "center",
        },
        {
          label: "工序内容",
          width: "280",
          slot: "processcontent",
          align: "center",
        },
        {
          label: "单件工时",
          width: "150",
          prop: "djgs",
          slot: "djgs",
          align: "center",
        },
        {
          label: "合计工时",
          width: "150",
          prop: "hjgs",
          slot: "hjgs",
          align: "center",
        },
        {
          label: "准结工时",
          width: "150",
          align: "center",
          prop: "zjgs",
          slot: "zjgs",
        },
        {
          label: "WPS号",
          width: "120",
          prop: "momzcwjandhc",
          align: "center",
        },
        {
          label: "设备",
          width: "120",
          prop: "momsb",
          align: "center",
        },
        {
          label: "工种",
          width: "120",
          prop: "momgz",
          align: "center",
        },
        {
          label: "工装图号",
          width: "120",
          prop: "momgzth",
          align: "center",
        },
        {
          label: "控制点",
          width: "120",
          slot: "qcpointtype",
          align: "center",
        },

        {
          label: "操作",
          slot: "action",
          width: "150px",
          fixed: "right",
          align: "center",
        },
      ],
      queryProcedureList: [], //工序下拉数据
      Splitbyscopeform: {
        startprocessserialnumber: "", //开始工序序号
        endprocessserialnumber: "", //结束工序序号
      },
      originalData:[], //原始数据
      hanDispatchworkList: [], //拆分弹窗数据
      hanDispatchworkcolumns: [
        {
          label: "工序序号",
          width: "100",
          prop: "processserialnumber",
          align: "center",
        },
        {
          label: "焊缝编号",
          width: "120",
          prop: "weldNo",
          align: "center",
        },
        {
          label: "焊缝数量",
          width: "120",
          prop: "weldsNumber",
          align: "center",
        },
        {
          label: "拆分数量",
          width: "120",
          prop: "qty",
          align: "center",
        },
        {
          label: "工序名称",
          width: "120",
          prop: "processname",
          align: "center",
        },
        {
          label: "工序内容",
          width: "280",
          slot: "processcontent",
          align: "center",
        },
        {
          label: "单件工时",
          width: "150",
          prop: "djgs",
          slot: "djgs",
          align: "center",
        },
        {
          label: "合计工时",
          width: "150",
          prop: "hjgs",
          slot: "hjgs",
          align: "center",
        },
        {
          label: "准结工时",
          width: "150",
          align: "center",
          prop: "zjgs",
          slot: "zjgs",
        },
        {
          label: "WPS号",
          width: "120",
          prop: "momzcwjandhc",
          align: "center",
        },
        {
          label: "设备",
          width: "120",
          prop: "momsb",
          align: "center",
        },
        {
          label: "工种",
          width: "120",
          prop: "momgz",
          align: "center",
        },
        {
          label: "工装图号",
          width: "120",
          prop: "momgzth",
          align: "center",
        },
        {
          label: "控制点",
          width: "120",
          slot: "qcpointtype",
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
      synchronizepopup: false, //同步拆分弹窗
      scopepopup: false, //范围拆分弹窗
      topLevelNodes: [],
      leftdata: "",
      defaultProps: {
        children: "children",
        label: "label",
      },
      tableHeight: "",
      tableHeight2: "",
      tableHeight3: "",
      treedata: [],
      declarantTime: [], //报检筛选日期
      handleRowClickdata: {}, //主列表行点击数据
      // 主列表筛选条件
      queryVo: {
        jobnumber: "", //工号250918
        partsdrawingnumber: "", //部件图号
        componentdrawingnumber: "", //零件图号
        craftfilenumber: "", //文件号
      },

      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      columns: [
        {
          label: "工序序号",
          width: "100",
          prop: "processserialnumber",
          align: "center",
        },
         {
          label: "焊缝编号",
          width: "120",
          prop: "weldNo",
          align: "center",
        },
        {
          label: "工序名称",
          width: "120",
          prop: "processname",
          align: "center",
        },
        {
          label: "工序内容",
          width: "280",
          slot: "processcontent",
          align: "center",
        },
        {
          label: "单件工时",
          width: "150",
          prop: "djgs",
          slot: "djgs",
          align: "center",
        },
        {
          label: "合计工时",
          width: "150",
          prop: "hjgs",
          slot: "hjgs",
          align: "center",
        },
        {
          label: "准结工时",
          width: "150",
          align: "center",
          prop: "zjgs",
          slot: "zjgs",
        },
        {
          label: "WPS号",
          width: "120",
          prop: "momzcwjandhc",
          align: "center",
        },
        {
          label: "设备",
          width: "120",
          prop: "momsb",
          align: "center",
        },
        {
          label: "工种",
          width: "120",
          prop: "momgz",
          align: "center",
        },
        {
          label: "工装图号",
          width: "120",
          prop: "momgzth",
          align: "center",
        },
        {
          label: "控制点",
          width: "120",
          slot: "qcpointtype",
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
        this.tableHeight2 = window.innerHeight - 230 + "px";
        this.tableHeight3 = window.innerHeight - 270 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 120 + "px";
    this.tableHeight2 = window.innerHeight - 230 + "px";
    this.tableHeight3 = window.innerHeight - 270 + "px";
    // this.getPartOrderDate(); //获取左侧数据列表
  },
  methods: {
    // 处理焊缝编码
    segmentation(arr){
      // 处理数组，拆分包含~的weldNo
      const result = arr.flatMap(item => {
        // 检查weldNo是否包含~
        if (item.weldNo.includes('~')) {
          // 拆分字符串
          const [start, end] = item.weldNo.split('~');
          // 提取前缀（如B）和起始数字（如1）
          const prefix = start.replace(/\d+/, '');
          const startNum = parseInt(start.replace(prefix, ''), 10);
          const endNum = parseInt(end.replace(prefix, ''), 10);
          
          // 生成从start到end的所有weldNo
          const splitItems = [];
          for (let i = startNum; i <= endNum; i++) {
            splitItems.push({
              ...item,
              weldNo: `${prefix}${i}`,
              weldsNumber: 1  // 拆分后每个单项的数量为1
            });
          }
          return splitItems;
        } else {
          // 不包含~的项直接返回
          return [item];
        }
      });
      return result;
    },
    // 选择编码事件
    WeldNumber_change(){
      let totalWeldNumber=0
      let WeldNumberArrList=[]
      this.WeldNumber.forEach(item1=>{
        this.WeldNumberList.forEach(item2=>{
            if(item1==item2.id){
              totalWeldNumber+=item2.weldsNumber
              WeldNumberArrList.push(item2)
            }
        })
      })
      this.totalWeldNumber=totalWeldNumber  //总焊缝数量
      let weldNoarr=this.segmentation(WeldNumberArrList).map(item=>item.weldNo)
      this.originalData.forEach((item)=>{
        item.weldNoList=weldNoarr,
        item.weldsNumber=totalWeldNumber
      })
    },
    // 选择编码后拆分事件
    WeldNumberList_change(){
         let isweldNoList=true
         for (let index = 0; index < this.SplitbyscopeList.length; index++) {
            const item = this.SplitbyscopeList[index];
            if(!item.weldNoList||item.weldNoList.length==0){
              isweldNoList=false
            }
          }
          let weldNoList=this.SplitbyscopeList.filter(item=>item.weldNos && !item.processserialnumber.includes('-'))
          let weldNoList2=this.SplitbyscopeList.filter(item=>!item.weldNos)
           let weldNoList3=this.SplitbyscopeList.filter(item=>item.weldNos && item.processserialnumber.includes('-'))
          if(!isweldNoList){
            if(weldNoList.length>0){
              this.$confirm("存在无焊缝编码的任务,是否继续拆分?",
              "提示",{
                confirmButtonText: "确定",
                cancelButtonText: "取消",
                type: "warning",
              }).then(() => {
                if(weldNoList.length>0){
                  this.SplitbyscopeList= weldNoList3.concat(this.processWeldData(weldNoList));
                }
                 this.SplitbyscopeList= this.SplitbyscopeList.concat(weldNoList2);
                this.SplitbyscopeList.forEach(item=>{
                  item.processserialnumber2=item.processserialnumber.includes('-')?item.processserialnumber.split('-')[0]:item.processserialnumber
                })
                 this.SplitbyscopeList.sort((a,b)=>a.processserialnumber2-b.processserialnumber2)
                this.$message({type: "success",message:"拆分成功！"});
              }).catch(() => {});
            }else{
              this.$message({type: "error",message:"暂无可拆分的数据!"});
            }
          }else{
            if(weldNoList.length==0&&weldNoList2.length==0){
              this.$message({type: "error",message:"已全部拆分完毕!"});return
            }
              if(weldNoList.length>0){
                  this.SplitbyscopeList= weldNoList3.concat(this.processWeldData(weldNoList));
               }
              this.SplitbyscopeList= this.SplitbyscopeList.concat(weldNoList2);
              this.SplitbyscopeList.forEach(item=>{
                  item.processserialnumber2=item.processserialnumber.includes('-')?item.processserialnumber.split('-')[0]:item.processserialnumber
                })
                 this.SplitbyscopeList.sort((a,b)=>a.processserialnumber2-b.processserialnumber2)
              this.$message({type: "success",message:"拆分成功！"});
          }
          
    },
     //查询焊缝编码下拉列表
    get_queryWeldConfigList() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldConfigList",
          { partorderplanid: this.hanDispatchworkList[0].partorderplanid }
        ).then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              if(res.data.data){
                let WeldNumberList = res.data.data.filter(item => item && item.weldNo)
                let WeldNumberList2 = WeldNumberList.filter(item => item && item.weldsNumber)
                 this.WeldNumberList = WeldNumberList2
              }
             
            } else {
              this.WeldNumberList = [];
              this.$message({
                type: "error",
                message:
                  res.data.info ||
                  "查询焊缝编码下拉列表失败！" + res.data.status,
              });
            }
          }
        });
    },
    // 查询按范围拆分弹窗工序下拉列表
    get_queryProcedureList() {
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/Material/queryProcedureListByBatchId",
          { batchComponentorderId: this.leftdata.value }
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.queryProcedureList = res.data.data || [];
            } else {
              this.queryProcedureList = [];
              this.$message({
                type: "error",
                message:
                  res.data.info ||
                  "根据零件分批订单查询所有工序列表失败！" + res.data.status,
              });
            }
          }
        });
    },
    // 点击按范围拆分按钮
    Splitbyscopechange() {
      this.Splitbyscopeform = {
        startprocessserialnumber: "",
        endprocessserialnumber: "",
      };
      this.scopepopup = true;
      this.get_queryProcedureList();
      this.get_queryWeldConfigList()
    },
    // 根据流转卡号查询分批订单
    get_queryBatchOrderByCraftfileNumber() {
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/Material/queryBatchOrderByCraftfileNumber",
          {
            craftfilenumber: this.leftdata.label,
            jobnumber: this.hanDispatchworkList[0].jobnumber,
            partsdrawingnumber: this.hanDispatchworkList[0].partsdrawingnumber,
          }
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.synchronizeList = res.data.data || [];
            } else {
              this.synchronizeList = [];
              this.$message({
                type: "error",
                message:
                  res.data.info ||
                  "根据流转卡号查询分批订单失败" + res.data.status,
              });
            }
          }
        });
    },
    // 根据weldsNumber的数量复制出新的数据 拆分序号 工时
    processWeldData(data) {
      // 辅助函数：将分钟数转换为时分格式(HH:MM)
      const formatMinutesToTime = (totalMinutes) => {
        if (totalMinutes <= 0) return "00:00";
        // 提取小时和分钟
        const hours = Math.floor(totalMinutes / 60);
        const minutes = Math.floor(totalMinutes % 60);

        // 格式化为两位数
        return `${hours.toString().padStart(2, "0")}:${minutes
          .toString()
          .padStart(2, "0")}`;
      };
      return data.flatMap((item) => {
        // 获取基础工时（分钟），默认为0
        const baseTotalManhour = Number(item.basetotalmanhour) || 0;
        const singleManhour = Number(item.singlemanhour) || 0;
        const quasiManhour = Number(item.quasimanhour) || 0;
        const weldsNumber = item.weldsNumber || 0;
        // 计算每个分项基础工时和余数（总工时 / 数量）
        // 使用整数运算处理，确保余数能被正确分配
        const hjgsBase =
          weldsNumber > 0 ? Math.floor(baseTotalManhour / weldsNumber) : 0;
        const hjgsRemainder =
          weldsNumber > 0 ? baseTotalManhour % weldsNumber : 0;

        const djgsBase =
          weldsNumber > 0 ? Math.floor(singleManhour / weldsNumber) : 0;
        const djgsRemainder = weldsNumber > 0 ? singleManhour % weldsNumber : 0;

        const zjgsBase =
          weldsNumber > 0 ? Math.floor(quasiManhour / weldsNumber) : 0;
        const zjgsRemainder = weldsNumber > 0 ? quasiManhour % weldsNumber : 0;

        return Array.from({ length: weldsNumber }, (_, index) => {
          const sequenceNumber = index + 1;
          const baseSerial = item.processserialnumber || "";
          const serialWithNumber = baseSerial
            ? `${baseSerial}-${sequenceNumber}`
            : "";

          // 计算当前项的工时，第一条记录加上余数
          const currentHjgsMinutes =
            hjgsBase + (index === 0 ? hjgsRemainder : 0);
          const currentDjgsMinutes =
            djgsBase + (index === 0 ? djgsRemainder : 0);
          const currentZjgsMinutes =
            zjgsBase + (index === 0 ? zjgsRemainder : 0);

          // 格式化为时分形式
          const currentHjgsTime = formatMinutesToTime(currentHjgsMinutes);
          const currentDjgsTime = formatMinutesToTime(currentDjgsMinutes);
          const currentZjgsTime = formatMinutesToTime(currentZjgsMinutes);

          return {
            ...item,
            id: "",
            oldprocessserialnumber: item.processserialnumber, // 派工单序号原数据
            weldNos: item.weldNoList[index] || "",
            weldNo: item.weldNoList[index] || "",
            processserialnumber: serialWithNumber,
            hjgs: currentHjgsTime, // 基于basetotalmanhour均分后的工时(HH:MM)
            djgs: currentDjgsTime, // 基于singlemanhour均分后的工时(HH:MM)
            zjgs: currentZjgsTime, // 基于quasimanhour均分后的工时(HH:MM)
          };
        });
      });
    },

    //根据开始结束工序 查询按范围拆分弹窗列表
    get_SplitbyscopeList() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryAllOrderListByBatchId", {
          batchComponentorderId: this.leftdata.value,
          startprocessserialnumber:
            this.Splitbyscopeform.startprocessserialnumber || "",
          endprocessserialnumber:
            this.Splitbyscopeform.endprocessserialnumber || "",
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data) {
                res.data.data.forEach((item) => {
                  item.weldNo=item.weldNos
                  item.isupdate = false;
                  if(item.weldNoList&&item.weldNoList.length>0){
                    item.isshowcopy=true;
                  }else{
                    item.isshowcopy=false;
                  }
                  item.selectdisable=item.isshowcopy?true:false;
                });
                this.originalData=res.data.data || [];
                this.SplitbyscopeList =res.data.data 
              } else {
                this.SplitbyscopeList = [];
              }
            } else {
              this.SplitbyscopeList = [];
              this.$message({
                type: "error",
                message:
                  res.data.info ||
                  "根据零件分批订单查询所有派工单失败" + res.data.status,
              });
            }
          }
        });
    },
    //点击拆分按钮
    ADDbreakdown() {
      this.hanDispatchworkList = this.tableData.map((item) => ({ ...item }));
      this.$refs.modalbreakdown.handchange(true);
    },
    // 根据派工单id查询焊缝派工数据
    get_queryWeldOrderList(ids, type) {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldOrderList", {
          ids: ids,
        }).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data) {
                res.data.data.forEach((item) => {
                  item.type = type;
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
    // 新增拆分数据
    addSplitOrderList(){
      let orderList=[]
      this.hanDispatchworkList.forEach(item=>{
        orderList.push({
          id: item.id,
          qty: item.qty,
          batchComponentorderId: item.batchComponentorderId,
          processserialnumber: item.processserialnumber,
          djgs: item.djgs,
          zjgs: item.zjgs,
          hjgs: item.hjgs,
          weldsNumber: item.weldsNumber,
          oldprocessserialnumber: item.oldprocessserialnumber,
          weldNo: item.weldNo,
          processname:item.processname,
          processcontent:item.processcontent,
          momzcwjandhc:item.momzcwjandhc,
          momsb:item.momsb,
          momgz:item.momgz,
          momgzth:item.momgzth
        })
      })
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/addSplitOrderList", {
          batchOrderList: this.synchronizeList,
          orderList:orderList
        }).then((res) => {
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message({type: "success",message: res.data.info});
              this.$refs.modalbreakdown.handchange(false);
               this.scopepopup = false;
               this.synchronizepopup=false
               this.synchronizeList=[]
               this.SplitbyscopeList=[]
               this.hanDispatchworkList=[]
               this.queryProcedureList=[]
               setTimeout(() => {
                this.loadData();
               }, 500);
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "新增拆分数据失败！",
              });
            }
          }
        });
    },
    //1同步拆分 2同步拆分弹窗确认事件 3按范围拆分弹窗确认事件
    saveclick(e) {
      if (e == 1) {
        for (let index = 0; index < this.hanDispatchworkList.length; index++) {
          const item = this.hanDispatchworkList[index];
          if (item.id) {
            this.$message({
              type: "error",
              message: "还未进行按范围拆分！",
            });
            return;
          }
        }
        this.synchronizepopup = true;
        setTimeout(() => {
          this.get_queryBatchOrderByCraftfileNumber();
        }, 100);
      } else if (e == 2) {
        if(this.selectData.length == 0){
           this.$message({
            type: "error",
            message: "请选择需要拆分的派工单！",
          });
          return;
        }
        let ids = this.selectData.filter(item => item.hasissued == '1').map(item => item.id);
        // 如果勾选数据当中包含了已下发的数据
        if(ids.length>0){
          this.$confirm("会将已派发已生产的任务进行撤回拆分后,请重新进行下发和报工", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
            this.addSplitOrderList()
        }).catch(() => {});
        }else{
           this.addSplitOrderList()
        }
      } else if (e == 3) {
        if (this.SplitbyscopeList.length == 0) {
          this.$message({
            type: "error",
            message: "暂无要拆分的派工单！",
          });
          return;
        }
             this.hanDispatchworkList = this.SplitbyscopeList;
            this.SplitbyscopeList = [];
            this.WeldNumberList=[]
            this.WeldNumber=[]
            this.totalWeldNumber=0
            this.scopepopup = false;
      }
    },

    cellStyle({ row, column, rowIndex, columnIndex }) {
      if (row && row.Addnews == 1) {
        // background-color:red;
        return "color:red;";
      }
    },

    // 主列表 1编辑 2保存 3复制
    rowitem_change(row, type) {
      if (type == 1) {
        row.isupdate = true;
      } else if(type==2){
        let loadingInstance = this.$Loading.service();
        let data = {
          id: row.id,
          processcontent: row.processcontent,
          djgs: row.djgs,
          hjgs: row.hjgs,
          zjgs: row.zjgs,
          processname:row.processname,
          momzcwjandhc:row.momzcwjandhc,
          momsb:row.momsb,
          momgz:row.momgz,
          momgzth:row.momgzth,
          qcpointtype: row.qcpointtype
        };
        this.$http
          .post("/api/dgmompt/dgmomgl/v1.0/Material/updateDispatchOrder", {
            oldOrder: JSON.stringify(data),
            updateOrder: JSON.stringify(data),
            dispatchorderId: row.id,
          })
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status == 200) {
              if (res.data.status == 200) {
                this.$message.success("保存成功");
                row.isupdate = false;
              } else {
                this.$message.error(
                  res.data.info || "编辑派工单失败" + res.data.status
                );
              }
            }
          });
      } else{
        if(this.SplitbyscopeListids.length==0){
          this.$message.error("请选择数据后再点击复制！");return
        }
        for (let index = 0; index < this.SplitbyscopeListids.length; index++) {
          const item = this.SplitbyscopeListids[index];
          item.weldNoList=row.weldNoList
          item.weldNos=row.weldNos
          item.weldsNumber=row.weldsNumber
          this.$message.success("复制成功！");
        }
        this.$nextTick(()=>{
            this.$refs.SplitbyscopeListref.$refs.multipleTable.clearSelection()
        })
      }
    },
    // 查询左侧数据
    getPartOrderDate() {
      let isValid = false;
      this.queryVo = util.funtrim(this.queryVo);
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
              // 判断是否展开第一级
              // if (this.treedata.length == 1) {
              //     this.topLevelNodes = [this.treedata[0].date]
              // } else {
              //     this.topLevelNodes = []
              // }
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
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
      if (rowIndex === 1) {
        return "color:red";
      }
    },
    // 1按范围拆分弹窗  2拆分弹窗  3同步拆分弹窗
    cancellation(e) {
      if (e == 1) {
        this.scopepopup = false;
        this.SplitbyscopeList = [];
      } else if (e == 2) {
        this.$refs.modalbreakdown.handchange(false);
        this.loadData();
      } else if (e == 3) {
        this.synchronizepopup = false;
      }
    },

    // 获取主列表数据方法
    loadData() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryOrderListByBatchId", {
          currentPage: this.isPagination.pageNumber,
          pageSize: this.isPagination.pageSize,
          batchComponentorderId: this.leftdata.value,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          // console.log('根据零件分批订单查询派工单数据', res);
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                res.data.data.forEach((item) => {
                  item.isupdate = false;
                });
              }
              this.tableData = res.data.data;
              this.isPagination.total = res.data.count;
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
    // 按范围拆分选中的数据
    handleSelectionChange3(e) { 
      this.SplitbyscopeListids=e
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

</style>
