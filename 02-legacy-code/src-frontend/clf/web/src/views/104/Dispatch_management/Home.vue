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
            <!-- <div>计划年度：
                            <el-date-picker style="width:120px" v-model="queryVo.partOrderPlanId_momPlanYear"
                                @change="getPartOrderDate(1)" type="year" placeholder="选择年度">
                            </el-date-picker>

                        </div>
                        <div>计划月度：
                            <el-select style="width:200px" multiple v-model="queryVo.partOrderPlanId_momPlanMonthly"
                                @change="getPartOrderDate(1)" filterable clearable size="mini" placeholder="计划月度">
                                <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                                    :value="item.id"></el-option>
                            </el-select>
                        </div> -->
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
          </div>
        </div>
      </div>
    </div>
    <!-- 主页表格 -->
    <div class="main-table">
      <div class="fx">
        <!-- 左侧树形 default-expand-all自动展开-->
        <div class="tree-container" style="width: 19%; border-right: 1px solid #999">
          <el-tree
            :style="{ height: 'calc(100vh - 100px)', overflow: 'auto' }"
            :data="treedata"
            ref="tree"
            highlight-current
            node-key="label"
            check-strictly
            :expand-on-click-node="false"
            :render-after-expand="false"
            :props="defaultProps"
            :default-expanded-keys="topLevelNodes"
            @node-click="handleNodeClick"
          ></el-tree>
        </div>
        <!-- 派工单；列表 -->
        <div style="width: 40%" class="table-body fx-fill">
          <div style="display: flex; justify-content: flex-end">
            <el-button size="small" @click="partdisassemblyclick" :disabled="leftdata.level !=3">零件拆分</el-button>
            <el-button
              size="small"
              :disabled="selectData.length == 0"
              @click="ForParallelApproval = true"
              >并序</el-button
            >
            <el-button
              size="small"
              :disabled="selectData.length == 0"
              @click="inspectclick"
              >调序申请</el-button
            >
            <el-button
              size="small"
              :disabled="selectData.length == 0"
              @click.stop="rowitem_change('', 1)"
              >普通派工</el-button
            >
            <el-button
              size="small"
              :disabled="selectData.length == 0"
              @click.stop="rowitem_change('', 2)"
              >焊接派工</el-button
            >
            <el-button
              size="small"
              :disabled="selectData.length != 1"
              @click.stop="Lastminutechanges"
              >临改</el-button
            >
          </div>
          <VTable
            :isBorder="true"
            :handleRow="true"
            :isIndex="false"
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
            <template slot="processcontent" slot-scope="{ row }">
              <span v-if="row.processname">{{ row.processname }}/</span>
              {{ row.processcontent }}
            </template>
            <!-- 0: 未开工,1: 执行中,2: 已完工,11: 已暂停,4: 关闭,12: 结束, -->
            <template slot="productionstatus" slot-scope="{ row }">
              <span v-if="row.productionstatus == '0'">未开工</span>
              <span v-if="row.productionstatus == '1'">执行中</span>
              <span v-if="row.productionstatus == '2'">已完工</span>
              <span v-if="row.productionstatus == '3'">已报检</span>
              <!-- <span v-if="row.productionstatus == '4'">关闭</span>
            <span v-if="row.productionstatus == '11'">已暂停</span>
            <span v-if="row.productionstatus == '12'">结束</span> -->
            </template>
            <template slot="isFreeze" slot-scope="{ row }">
              <el-tag size="mini" v-if="row.isFreeze == 1" type="danger" effect="dark"
                >是</el-tag
              >
              <el-tag size="mini" v-else type="success" effect="dark">否</el-tag>
            </template>
            <template slot="canStartStatus" slot-scope="{ row }">
              <span v-if="row.productionstatus == 2">已完工</span>
              <span v-if="row.productionstatus < 2">
                <span v-if="row.canStartStatus == 0">不可开工</span>
                <span v-if="row.canStartStatus == 1">可开工</span>
              </span>
              <span v-if="row.productionstatus == 3">已报检</span>
            </template>
            <template slot="momzcwjandhc" slot-scope="{ row }">
              <span v-html="row.momzcwjandhc"></span>
            </template>
            <!-- 0：H点   1：W点  9：未知 -->
            <template slot="qcpointtype" slot-scope="{ row }">
              <span v-if="row.qcpointtype == 0">H点</span>
              <span v-if="row.qcpointtype == 1">W点</span>
              <span v-if="row.qcpointtype == 9">无控制点</span>
            </template>
            <!-- <template slot="action" slot-scope="{ row }">
              <el-button size="small" :disabled="row.isFreeze==1" @click.stop="rowitem_change(row, 1)">普通派工</el-button>
              <el-button size="small" :disabled="row.isFreeze==1" @click.stop="rowitem_change(row, 2)">焊接派工</el-button>
            </template> -->
          </VTable>
        </div>
        <!-- 派工列表 -->
        <div style="width: 40%">
          <div class="flex" style="align-items: center">
            <div style="padding-right: 15px">
              选择班次：
              <el-select
                v-model="teamclasses"
                @change="teamclasses_change"
                size="mini"
                placeholder="班次"
              >
                <el-option
                  v-for="(item, index) in queryTeamClassList"
                  :key="index"
                  :label="item.momclassesname"
                  :value="item.id"
                ></el-option>
              </el-select>
            </div>
            <div>
              计划日期：
              <el-date-picker size="mini"
                @change="plandate_change"
                v-model="plandate"
                :clearable="false"
                type="date"
                placeholder="计划日期"
              >
              </el-date-picker>
            </div>
          </div>
          <el-tabs v-model="activeName" @tab-click="handleClick">
            <el-tab-pane
              v-for="(item, index) in groupstabList"
              :key="index"
              :label="item.momteamname"
              :name="item.id"
            ></el-tab-pane>
          </el-tabs>
          <div>
            <el-table
              :data="groupstabList?.[tabindex]?.list ?? []"
              :header-cell-style="tableHeaderColor"
              ref="DispatchworkListref"
              :height="tableHeight2"
              border
              :cell-style="cellStyle"
            >
              <!-- fixed="left"  -->
              <!-- <el-table-column width="45" align="center" type="selection" /> -->
              <el-table-column
                align="center"
                type="index"
                label="序号"
                width="50"
              >
              </el-table-column>
              <el-table-column
                align="center"
                prop="jobnumber"
                width="100"
                label="工号"
              >
                <template slot-scope="{ row }">
                  <!-- <div v-if="row.Addnews == 1" style="color: red">已派工</div> -->
                  <div>{{ row.jobnumber }}</div>
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                width="120"
                prop="partsdrawingnumber"
                label="部件图号"
              >
              </el-table-column>
              <el-table-column
                align="center"
                prop="componentdrawingnumber"
                width="120"
                label="零件图号"
              >
              </el-table-column>
                <el-table-column
                width="160"
                show-overflow-tooltip
                align="center"
                prop="processinfo"
                label="工序信息"
              >
              </el-table-column>
                 <el-table-column
                align="center"
                prop="canStartStatus2"
                width="120"
                label="开工状态"
              >
                <!-- !row.canStartStatus ||  clearable filterable-->
                <template slot-scope="{ row }">
                  <el-select
                    :disabled="row.Addnews == 1 || row.isdisable"
                    v-model="row.canStartStatus2"
                    size="mini"
                    placeholder="开工状态"
                  >
                    <el-option label="不未开工" value="0"></el-option>
                    <el-option label="可开工" value="1"></el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                width="150"
                prop="componentdrawingname"
                label="零件名称"
              >
              </el-table-column>
              <el-table-column
                align="center"
                width="100"
                prop="mrl"
                label="材质"
              >
              </el-table-column>
              <el-table-column align="center" prop="specification" label="规格">
              </el-table-column>
              <el-table-column align="center" prop="len" label="长度">
              </el-table-column>
              <el-table-column
                align="center"
                show-overflow-tooltip
                prop="processcontent"
                width="200"
                label="工序内容"
              >
              </el-table-column>
            
              <!-- executor -->
              <el-table-column
                width="160"
                align="center"
                prop="mainWelder"
                label="执行人员"
              >
                <template slot-scope="scope">
                  <el-select size="mini"
                    style="width: 90%"
                    @visible-change="dynamicValue_change(scope)"
                    clearable
                    filterable
                    :disabled="scope.row.type != 1"
                    v-model="scope.row.executor"
                  >
                    <el-option
                      v-for="(item, index) in scope.row?.userList"
                      :key="index"
                      :label="item.label"
                      :value="item.userid"
                    >
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <!-- v-if="is_welder==true" -->
              <el-table-column
                
                width="160"
                align="center"
                prop="weldingMethod"
                label="焊接方法"
              >
              </el-table-column>
              <el-table-column
                width="160"
                align="center"
                prop="mainWelder"
                label="主焊工"
              >
                <template slot-scope="{ row }">
                  <el-select size="mini"
                    style="width: 90%"
                    v-if="is_welder == true"
                    clearable
                    filterable multiple
                    disabled
                    v-model="row.mainWelder"
                  >
                    <el-option
                      v-for="(item, index) in queryUserTeamInfoList"
                      :key="index"
                      :label="item.name_chs"
                      :value="item.userid"
                    >
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column
                v-if="is_welder == true"
                width="160"
                align="center"
                prop="auxiliaryWelder"
                label="辅助焊工"
              >
                <template slot-scope="{ row }">
                  <el-select size="mini"
                    style="width: 90%"
                    clearable
                    disabled multiple
                    filterable
                    v-model="row.auxiliaryWelder"
                  >
                    <el-option
                      v-for="(item, index) in queryUserTeamInfoList"
                      :key="index"
                      :label="item.name_chs"
                      :value="item.userid"
                    >
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column
                align="center"
                prop="dispatchRemark"
                width="160"
                label="派工备注"
              >
                <!-- !row.canStartStatus ||  clearable filterable-->
                <template slot-scope="{ row }">
                  <el-input
                    style="width: 100%"
                    :disabled="row.Addnews == 1"
                    v-model="row.dispatchRemark"
                    clearable
                    placeholder="派工备注"
                    size="mini"
                  ></el-input>
                </template>
              </el-table-column>
           
              <el-table-column
                align="center"
                prop="action"
                fixed="right"
                width="80"
                label="操作"
              >
                <template slot-scope="scope">
                  <el-button
                    type="danger"
                    size="mini"
                    :disabled="scope.row.Addnews == 1"
                    @click="list_del_change(scope)"
                    >删除</el-button
                  >
                </template>
              </el-table-column>
            </el-table>
          </div>
          <div style="padding-top: 20px">
            <el-button
              size="small"
              :disabled="groupstabList.length == 0"
              @click="cancellation(1)"
              >清空</el-button
            >
            <el-button
              size="small"
              :disabled="groupstabList.length == 0"
              @click="submit_change"
              >确定派工</el-button
            >
          </div>
        </div>
      </div>
    </div>
    <!-- 选择班组 -->
    <el-dialog
      title="选择分配班组"
      top="10vh"
      center
      :visible.sync="groupspopup"
      width="40%"
      :close-on-click-modal="false"
      :show-close="false"
    >
      <div style="padding-bottom: 15px">
        分配班组：<span style="color: red">*</span>
        <el-select
          style="width: 60%"
          v-model="groupid"
          multiple
          filterable
          clearable
          size="mini"
          placeholder="分配班组"
        >
          <el-option
            v-for="(item, index) in groupsList"
            :key="index"
            :label="item.momteamname"
            :value="item.id"
          ></el-option>
        </el-select>
      </div>
       <div style="padding-bottom: 15px">
        派工备注：
        <el-input
          style="width: 60%"
          v-model="dispatchRemark"
          clearable
          placeholder="请输入"
          size="mini"
        ></el-input>
      </div>
      <div
        class="flex"
        style="align-items: center; justify-content: center; padding-top: 20px"
      >
        <el-button size="small" @click="groupspopup = false">取消</el-button>
        <el-button size="small" @click="groupsList_change">确定</el-button>
      </div>
    </el-dialog>

    <!-- 焊工派工弹窗 -->
    <modals
      ref="modalhangong"
      modal_title="焊工派工"
      save_title="确 定"
      @cancellation="cancellation(2)"
      top="4vh"
      modal_width="95%"
      @save="saveclick"
    >
      <VTable
        :isBorder="true"
        :columns="hanDispatchworkcolumns"
        :height="tableHeight2"
        :table-data="DispatchworkList"
      >
        <template slot="teamids" slot-scope="{ row }">
          <el-select
            style="width: 90%" size="small"
            clearable
            multiple
            filterable
            v-model="row.teamids"
          >
            <el-option
              v-for="(item, index) in groupsList"
              :key="index"
              :label="item.momteamname"
              :value="item.id"
            ></el-option>
          </el-select>
        </template>
        <template slot="specification" slot-scope="{ row }">
          <span>{{
            row.specification.length == 1 ? "-" : row.specification
          }}</span>
        </template>
        <!-- queryUserTeamInfoList -->
        <template slot="mainWelder" slot-scope="{ row }">
          <!-- <el-select
            style="width: 90%"
            clearable size="small"
            filterable
            v-model="row.mainWelder"
          >
            <el-option
              v-for="(item, index) in DetailDataByBztxAndFcmcAndXmdh"
              :key="index"
              :label="item.hgxm"
              :value="item.userId"
            >
            </el-option>
          </el-select> -->
          <el-select
            style="width: 90%"
            clearable size="small"
            filterable multiple
            v-model="row.mainWelder"
          >
            <el-option
              v-for="(item, index) in queryUserTeamInfoList"
              :key="index"
              :label="item.name_chs"
              :value="item.userid"
            >
            </el-option>
          </el-select>
        </template>
         <template slot="auxiliaryWelder" slot-scope="{ row }">
          <!--<el-select size="small"
            style="width: 90%"
            clearable
            filterable
            v-model="row.auxiliaryWelder"
          >
            <el-option
              v-for="(item, index) in DetailDataByBztxAndFcmcAndXmdh"
              :key="index"
              :label="item.hgxm"
              :value="item.userId"
            >
            </el-option>
          </el-select> -->
          <el-select
            style="width: 90%"
            clearable size="small"
            filterable multiple
            v-model="row.auxiliaryWelder"
          >
            <el-option
              v-for="(item, index) in queryUserTeamInfoList"
              :key="index"
              :label="item.name_chs"
              :value="item.userid"
            >
            </el-option>
          </el-select>
        </template>
      </VTable>
    </modals>

    <!-- 并序弹窗填写原因 -->
    <el-dialog
      title="并序"
      top="10vh"
      center
      :visible.sync="ForParallelApproval"
      width="40%"
      :close-on-click-modal="false"
      :show-close="false"
    >
      <div style="padding: 35px 0">
        并序原因：<span style="color: red">*</span>
        <el-input
          style="width: 75%"
          v-model="parallelReason"
          clearable
          placeholder="并序原因"
          size="small"
        ></el-input>
      </div>

      <div
        class="flex"
        style="align-items: center; justify-content: center; padding-top: 20px"
      >
        <el-button size="small" @click="ForParallelApprovalclose"
          >取消</el-button
        >
        <el-button size="small" @click="ForParallelApprovalchange"
          >确定</el-button
        >
      </div>
    </el-dialog>

    <!-- 调蓄弹窗 -->
    <modals
      ref="modaltiaoxu"
      modal_title="调序"
      save_title="确 定"
      @cancellation="tiaoxucancel"
      top="4vh"
      modal_width="95%"
      @save="tiaoxusaveclick"
    >
      <VTable
        :isBorder="true"
        :columns="Dispatchworkcolumns"
        :height="tableHeight2"
        :table-data="tiaoxuList"
      >
        <!-- 调序原因 默认值:生产调序-->
        <template slot="adjustReason" slot-scope="{ row }">
          <el-input
            style="width: 96%"
            v-model="row.adjustReason"
            clearable
            placeholder="调序原因"
            size="mini"
          ></el-input>
        </template>
        <!-- 调序工序 -->
        <template slot="adjustSerialNumber" slot-scope="{ row }">
          <el-select size="small"
            style="width: 98%"
            clearable
            filterable @change="adjustSerialNumber_change"
            v-model="row.adjustSerialNumber"
          >
            <el-option
              v-for="(item, index) in queryAdjustOrderList"
              :key="index"
              :label="item.processinfo"
              :value="item.processserialnumber"
            >
            </el-option>
          </el-select>
        </template>
        <template slot="specification" slot-scope="{ row }">
          <span>{{
            row.specification.length == 1 ? "-" : row.specification
          }}</span>
        </template>
      </VTable>
    </modals>
    <!-- 临改弹窗 -->
    <modals
      ref="lingaimodal"
      modal_title="临改"
      save_title="确 定"
      @cancellation="lingaicancel"
      top="4vh"
      modal_width="65%"
      @save="lingaisaveclick"
    >
      <VTable
        :isBorder="true"
        :columns="lingaicolumns"
        :height="tableHeight2"
        :table-data="lingaiList"
      >
        <template slot="processcontent" slot-scope="{ row }">
          <el-input
            style="width: 96%" type="textarea" :rows="3"
            v-model="row.processcontent"
            clearable
            placeholder="请输入"
            size="mini"
          ></el-input>
        </template>
         <template slot="momzcwjandhc" slot-scope="{ row }">
          <el-input
            style="width: 96%"
            v-model="row.momzcwjandhc"
            clearable
            placeholder="请输入"
            size="mini"
          ></el-input>
        </template>
         <template slot="momgz" slot-scope="{ row }">
          <el-input
            style="width: 96%"
            v-model="row.momgz"
            clearable
            placeholder="请输入"
            size="mini"
          ></el-input>
        </template>
        <template slot="momgzth" slot-scope="{ row }">
          <el-input
            style="width: 96%"
            v-model="row.momgzth"
            clearable
            placeholder="请输入"
            size="mini"
          ></el-input>
        </template>
          <template slot="qcpointtype" slot-scope="{ row }">
         <el-select
            style="width: 98%"
            v-model="row.qcpointtype"
          >
            <el-option label="H点" value="1"></el-option>
            <el-option label="W点" value="2"></el-option>
             <el-option label="无控制点" value="9"></el-option>
          </el-select>
        </template>
      </VTable>
    </modals>
    <!-- 零件拆分弹窗 -->
    <modals
      ref="lingjianmodal"
      modal_title="零件拆分"  
      save_title="确 定"
      @cancellation="lingjiancancel"
      top="4vh"
      modal_width="40%"
      @save="lingjiansaveclick"
    >
    <div style="position: relative;">
      <div style="position: absolute;top: -46px;left: 0;"> <el-button @click="addRow" type="primary" size="small">添加</el-button> </div>
        <VTable
        :isBorder="true"
        :columns="lingjancolumns"
        :height="tableHeight2"
        :table-data="lingjianList"
      >
        <template slot="materialcode" slot-scope="{ row }">
          <el-input
            style="width: 96%"
            v-model="row.materialcode"
            clearable
            placeholder="请输入"
            size="mini"
          ></el-input>
        </template>
         <template slot="action" slot-scope="{ row }">
          <el-button type="danger" size="mini" @click="deleteRow(row)">删除</el-button>
        </template>
        </VTable>
    </div>
    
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
      lingjancolumns:[ {
          label: "零件编号",
          slot: "materialcode",
          align: "center",
        },{
          label: "操作",
          width: "100",
          slot: "action",
          align: "center",
        }],
      lingjianList:[],

      parallelReason: "", //并序填写原因
      ForParallelApproval: false, //并序弹窗
      is_welder: false, //是否是焊工
      queryUserTeamInfoList: [], //主焊工辅助焊工选择数据
      hanDispatchworkcolumns: [
        {
          label: "执行班组",
          width: "170",
          slot: "teamids",
          align: "center",
        },
        // {
        //   label: "焊接方法",
        //   prop: "weldingMethod",
        //   align: "center",
        // },
        {
          label: "主焊工",
          prop: "mainWelder",
          width: "160",
          slot: "mainWelder",
          align: "center",
        },
        {
          label: "辅助焊工",
          width: "160",
          slot: "auxiliaryWelder",
          prop: "auxiliaryWelder",
          align: "center",
        },
        {
          label: "工号",
          width: "100",
          prop: "jobnumber",
          align: "center",
        },

        {
          label: "部件图号",
          width: "110",
          prop: "partsdrawingnumber",
          align: "center",
        },
        {
          label: "零件图号",
          width: "110",
          prop: "componentdrawingnumber",
          align: "center",
        },
        {
          label: "工序名称",
          width: "120",
          prop: "processname",
          align: "center",
        },

        {
          label: "焊缝编码",
          width: "120",
          prop: "weldNo",
          align: "center",
        },
        {
          label: "资质要求",
          width: "120",
          slot: "welderQuality",
          align: "center",
        },
        {
          label: "母材图号",
          width: "120",
          prop: "parentDrawing1",
          align: "center",
        },
         {
          label: "子材图号",
          width: "120",
          prop: "parentDrawing2",
          align: "center",
        },
          {
          label: "母材材质",
          width: "120",
          prop: "baseMetal1Grade",
          align: "center",
        },
         {
          label: "子材材质",
          width: "120",
          prop: "baseMetal2Grades",
          align: "center",
        },
         {
          label: "母材规格",
          width: "120",
          prop: "material1spec;",
          align: "center",
        },
         {
          label: "母材规格",
          width: "120",
          prop: "material1spec;",
          align: "center",
        },
        // {
        //   label: "工序内容",
        //   width: "200",
        //   prop: "processcontent",
        //   align: "center",
        // },

        // {
        //   label: "工序信息",
        //   prop: "processinfo",
        //   width: "120",
        //   align: "center",
        // },
      ],
      queryTeamClassList: [], //班次下拉数据
      teamclasses: "", //班次
      teamclassess: "",
      plandate: "", //计划日期
      plandates: "",
      groupid: [], //弹窗选择的班组ID
      groupsList: [], //班组选择弹窗下拉数据
      groupspopup: false, //选择班组弹窗
      dispatchRemark:'', //分配班组填写的备注
      groupstabList: [], //班组tab切换列表数据
      tabindex: 0, //切换的tab下标
      activeName: "", //班组切换tab
      topLevelNodes: [],
      leftdata: "",
      defaultProps: {
        children: "children",
        label: "label",
      },
      tableHeight: "",
      tableHeight2: "",
      treedata: [],
      declarantTime: [], //报检筛选日期
      handleRowClickdata: {}, //主列表行点击数据
      DispatchworkList: [],
      tiaoxuList: [], //调序数据
      queryAdjustOrderList: [], //调序下拉数据
      Dispatchworkcolumns: [
        {
          label: "调序原因",
          width: "220",
          slot: "adjustReason",
          align: "center",
        },
        {
          label: "工号",
          width: "100",
          prop: "jobnumber",
          align: "center",
        },
        {
          label: "项目名称",
          width: "120",
          prop: "projectname",
          align: "center",
        },
        {
          label: "部件图号",
          width: "120",
          prop: "partsdrawingnumber",
          align: "center",
        },
        {
          label: "部件名称",
          width: "120",
          prop: "partsdrawingname",
          align: "center",
        },
        {
          label: "零件图号",
          width: "120",
          prop: "componentdrawingnumber",
          align: "center",
        },
        {
          label: "零件名称",
          width: "160",
          prop: "componentdrawingname",
          align: "center",
        },
        {
          label: "调序工序",
          slot: "adjustSerialNumber",
          width: "180",
          align: "center",
        },
        {
          label: "工序信息",
          prop: "processinfo",
          align: "center",
        },
      ],
      // 主列表筛选条件
      queryVo: {
        jobnumber: "", //工号20250711
        partsdrawingnumber: "", //部件图号
        componentdrawingnumber: "", //零件图号
        craftfilenumber: "", //文件号
      },
      tableData: [], //主列表数据
      selectData: [], //主列表选中的数据
      lingaicolumns:[
         {
          label: "工序内容",
          width: "280",
          slot: "processcontent",
          prop: "processcontent",
          align: "center",
        },
         {
          label: "支撑文件及焊材",
          slot: "momzcwjandhc",
          align: "center",
        },
         {
          label: "工种",
          slot: "momgz",
          align: "center",
        },
        {
          label: "工装图号",
          slot: "momgzth",
          align: "center",
        },
          {
          label: "控制点",
          slot: "qcpointtype",
          align: "center",
        },
      ],
      columns: [
        {
          label: "工序序号",
          prop: "processserialnumber",
          align: "center",
        },
        {
          label: "工序内容",
          width: "280",
          slot: "processcontent",
          prop: "processcontent",
          align: "center",
        },
        {
          label: "任务状态",
          align: "center",
          width: "110",
          slot: "productionstatus",
        },
        {
          label: "是否冻结",
          width: "100",
          slot: "isFreeze",
          align: "center",
        },
        {
          label: "开工状态",
          align: "center",
          width: "110",
          slot: "canStartStatus",
        },
        {
          label: "支撑文件及焊材",
          width: "140",
          slot: "momzcwjandhc",
          align: "center",
        },
        {
          label: "派工班组",
          width: "170",
          prop: "teamsandgroups",
          align: "center",
        },
        {
          label: "设备",
          prop: "momsb",
          align: "center",
        },
        {
          label: "工种",
          prop: "momgz",
          align: "center",
        },
        {
          label: "工装图号",
          prop: "momgzth",
          align: "center",
        },
        {
          label: "控制点",
          slot: "qcpointtype",
          align: "center",
        },
        {
          label: "操作者",
          width: "130",
          prop: "reportingworker",
          align: "center",
        },

        {
          label: "检查员",
          align: "center",
          prop: "qualityinspectors",
        },
        // {
        //     label: "报告号",
        //     align: "center",
        //     prop: "momWeight",
        // },
        {
          label: "单件工时",
          prop: "djgs",
          align: "center",
        },
        {
          label: "合计工时",
          prop: "hjgs",
          align: "center",
        },
        {
          label: "准结工时",
          align: "center",
          prop: "zjgs",
        },
        // {
        //   label: "操作",
        //   slot: "action",
        //   width: "210px",
        //   fixed: "right",
        //   align: "center",
        // },
      ],

      disabled: false, //按钮禁用
      loading: false,
      monthArr: [], //获取今年的所有月份
      lingaiList:[],  //临改数据
      DetailDataByBztxAndFcmcAndXmdh:[], //分厂详情数据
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
        this.tableHeight = window.innerHeight - 150 + "px";
        this.tableHeight2 = window.innerHeight - 200 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 150 + "px";
    this.tableHeight2 = window.innerHeight - 200 + "px";
    this.get_queryTeamClass(); //获取班次下拉数据
    this.queryUserTeamInfo();
    this.getDetailDataByBztxAndFcmcAndXmdh()
  },
  methods: {
    // 零检拆分删除行
    deleteRow(row){
      this.lingjianList.splice(this.lingjianList.indexOf(row),1)
    },
    // 零检拆分添加行
    addRow(){
      this.lingjianList.push({
        materialcode:'',
      })
    },
    // 点击零检拆分按钮打开弹窗
    partdisassemblyclick(){
      this.lingjianList=[]
      this.$refs.lingjianmodal.handchange(true)
      setTimeout(() => {
        this.queryMaterialCodeListByRootOrderId()
      }, 100);
    },
    // 查询已拆分编号
    queryMaterialCodeListByRootOrderId(){
      let loadingInstance = this.$Loading.service();
       this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryMaterialCodeListByRootOrderId",{componentOrderId:this.leftdata.value}).then((res) => {
          this.$nextTick(() => { loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.lingjianList = res.data.data || []
            } else {
              this.lingjianList=[]
              this.$message({
                type: "error",
                message: res.data.info || "查询失败！",
              });
            }
          }
        }).catch(() => {
        });
    },
    // 零件拆分确定
    lingjiansaveclick(){
      if(this.lingjianList.length == 0){
        this.$message.error('暂无可保存的数据！');
        return
      }
      for (let index = 0; index < this.lingjianList.length; index++) {
        const element = this.lingjianList[index];
        if(element.materialcode == ''){
          this.$message.error('请输入第'+(index+1)+'行的零件编号！');
          return
        }
      }
      let loadingInstance = this.$Loading.service();
       this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/splitComponent",{
        componentOrderId:this.leftdata.value,
        materialCodes:this.lingjianList.map(item => item.materialcode)
       }).then((res) => {
          this.$nextTick(() => { loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message({ type: "success", message: res.data.info || "拆分成功！" });
              this.lingjiancancel()
              this.getPartOrderDate()
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "拆分失败！",
              });
            }
          }
        }).catch(() => {
        });
    },
    // 零件拆分弹窗关闭
    lingjiancancel(){
      this.lingjianList=[]
      this.$refs.lingjianmodal.handchange(false)
    },
   uniqueByHgxm(arr) {
      const map = new Map(); // 用Map记录已出现的hgxm
      return arr.filter(item => {
        // 过滤条件：hgxm不存在于Map中，且存入Map
        if (!map.has(item.hgxm)) {
          map.set(item.hgxm, true);
          return true;
        }
        return false;
      });
    },
    // 查询焊工派工人员数据
    getDetailDataByBztxAndFcmcAndXmdh(){
       this.$http.post("/api/dgmompt/dgmomgl/v1.0/standardSystem/getDetailDataByBztxAndFcmcAndXmdh",{
        bztx:'TSG',
        fcmc:'容器一分厂'
      }).then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              const uniqueData = this.uniqueByHgxm(res.data.data||[]);
              this.DetailDataByBztxAndFcmcAndXmdh=uniqueData
            } else {
              this.DetailDataByBztxAndFcmcAndXmdh=[]
              this.$message.error('通过标准体系、分厂名称、项目代号获取明细数据失败！');
            }
          }
        });
    },
    // 点击临改按钮
    Lastminutechanges(){
      this.lingaiList=JSON.parse(JSON.stringify(this.selectData));
      this.$refs.lingaimodal.handchange(true)
    },
    // 关闭临改弹窗
    lingaicancel(){
      this.$refs.lingaimodal.handchange(false)
    },
    // 临改确定
    lingaisaveclick(){
       this.$confirm(
        "确定要保存临改吗？",
        "提示",
        {
          confirmButtonText: "确定",
          showClose: false,
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
       let loadingInstance = this.$Loading.service();
       this.lingaiList.forEach(item => {
           item.dispatchingOrderId=item.id
      });
       this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/saveDispatchOrderChange",this.lingaiList[0]).then((res) => {
          this.$nextTick(() => { loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message({ type: "success", message: res.data.info || "临改保存成功！" });
              this.lingaicancel()
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "临改保存失败！",
              });
            }
          }
        });
        }).catch(() => {
        });
      
    },
    // 工序选择事件
    adjustSerialNumber_change(e){
      this.tiaoxuList.forEach(item => {
           item.adjustSerialNumber=e
      });
    },
    // 调序申请保存按钮
    tiaoxusaveclick() {
      let adjustSerialNumber=[]
      let processserialnumberarr=[]
      let processnamearr=[]
      for (let index = 0; index < this.tiaoxuList.length; index++) {
        let item = this.tiaoxuList[index];
        processserialnumberarr.push(item.processserialnumber)
         processnamearr.push(item.processname)
        if(item.adjustSerialNumber){
          adjustSerialNumber.push(item)
        }
      }
      if(adjustSerialNumber.length==0){
           this.$message({
            type: "error",
            message: "请至少选择一个调序工序!",
          });return
      }
      let datas={...this.tiaoxuList[0]}
      datas.processserialnumber=processserialnumberarr.join(",")
      datas.processname=processnamearr.join(",")
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/submitForApproval",datas).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message({ type: "success", message: "调序申请成功！" });
              this.tiaoxucancel();
              setTimeout(() => {
                this.loadData();
              }, 500);
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "调序申请失败！",
              });
            }
          }
        });
    },
    // 关闭调蓄弹窗
    tiaoxucancel() {
      this.tiaoxuList = [];
      this.$refs.modaltiaoxu.handchange(false);
    },
    // 查询调序工序
    get_queryAdjustOrderList() {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryAdjustOrderList", {
          batchComponentorderId: this.selectData[0].batchComponentorderId, //零件分批ID
          processserialnumber: this.selectData[0].processserialnumber, //工序序号
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.queryAdjustOrderList = res.data.data;
            } else {
              this.queryAdjustOrderList = [];
              this.$message({
                type: "error",
                message: res.data.info || "调序工序数据查询失败",
              });
            }
          } else {
            this.queryAdjustOrderList = [];
          }
        });
    },
    // 调序申请
    inspectclick() {
      for (let index = 0; index < this.selectData.length; index++) {
        if (this.selectData[index].productionstatus != 0) {
          this.$message({
            type: "error",
            message: "只有状态为【未开始】的数据才可以申请调序，请重新选择！",
          });
          return;
        }
      }
      this.$refs.modaltiaoxu.handchange(true);
      let DispatchworkList = [];
      this.selectData.forEach((item) => {
        DispatchworkList.push({
          batchComponentorderId: item.batchComponentorderId, //零件订单批次id
          dispatchingOrderId: item.id, // 派工单id
          partorderplanid: item.partorderplanid, //部件计划id
          partsdrawingnumber: item.partsdrawingnumber, //部件图号
          partsdrawingname: item.partsdrawingname, //部件名称
          jobnumber: item.jobnumber, //工号
          componentdrawingnumber: item.componentdrawingnumber, //零件图号
          componentdrawingname: item.componentdrawingname, //零件名称
          processserialnumber: item.processserialnumber, //工序序号
          processname: item.processname, //工序名称
          adjustReason: "生产调序", //调序原因
          adjustSerialNumber: "", //调序工序序号
          projectname: item.projectname,
          processinfo: item.processinfo,
        });
      });
      this.tiaoxuList = DispatchworkList;
      setTimeout(() => {
        this.$refs.modaltiaoxu.handchange(true);
        this.get_queryAdjustOrderList();
      }, 100);
    },
    // 关闭并序弹窗
    ForParallelApprovalclose() {
      this.parallelReason = "";
      this.ForParallelApproval = false;
    },

    // 点击并序按钮
    ForParallelApprovalchange() {
      if (!this.parallelReason) {
        this.$message.error("请填写并序原因");
        return;
      }
      let parallelSerialNumber = this.selectData.map(
        (item) => item.processserialnumber
      );
      let parallelProcessName = this.selectData.map((item) => item.processname);
      let item = this.selectData[0];
      let datas = {
        batchComponentorderId: item.batchComponentorderId,
        partorderplanid: item.partorderplanid,
        partsdrawingnumber: item.partsdrawingnumber,
        partsdrawingname: item.partsdrawingname,
        jobnumber: item.jobnumber,
        componentdrawingnumber: item.componentdrawingnumber,
        componentdrawingname: item.componentdrawingname,
        parallelSerialNumber: parallelSerialNumber.join(","),
        parallelProcessName: parallelProcessName.join(","),
        parallelReason: this.parallelReason,
      };
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/Material/submitForParallelApproval",
          datas
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message({
                type: "success",
                message: res.data.info,
              });
              this.ForParallelApprovalclose();
              setTimeout(() => {
                this.loadData(1);
              }, 300);
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "并序失败！",
              });
            }
          }
        });
    },
    // 获取当前班组下的用户数据
    dynamicValue_change(scope) {
      let data = {
        FilterConditions: [
          {
            filterField: "ParentID",
            value: this.groupstabList[this.tabindex].id,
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
            JSON.stringify(data),
          { dataChange: [], variableChange: null }
        )
        .then((res) => {
          if (res.status == 200) {
            res.data.returnValue.result.forEach((item) => {
              item.label = item.momEmployeeID.momEmployeeID_Name;
              item.userid = item.momEmployeeID.momEmployeeID;
            });
            scope.row.userList = res.data.returnValue.result;
          }
        });
    },

    // 根据派工单id查询焊缝派工数据
    get_queryWeldOrderList(ids, type) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldOrderList", {
          ids: ids,
        })
        .then((res) => {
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
    // 焊接派工弹窗确定
    saveclick(e) {
      let DispatchworkList = [];
      let teamids = [];
      if (this.DispatchworkList.length == 0) {
        this.$message({ type: "error", message: "暂无可派工的数据！" });
        return;
      }
      for (let index = 0; index < this.DispatchworkList.length; index++) {
        let item = this.DispatchworkList[index];
        if (item.teamids.length > 0) {
          teamids.push(item);
        }
        // if (this.DispatchworkList[index].teamids.length == 0) {
        //   this.$message({
        //     type: "error",
        //     message: "请选择第" + (index + 1) + "行的执行班组",
        //   });
        //   return;
        // }
        if (item.mainWelder.length > 0) {
          DispatchworkList.push(item);
        }
      }
      if (teamids.length == 0) {
        this.$message({
          type: "error",
          message: "请至少选择一个执行班组",
        });
        return;
      }
      if (DispatchworkList.length == 0) {
        this.$message({ type: "error", message: "请至少选择一个主焊工" });
        return;
      }
      for (let index = 0; index < this.DispatchworkList.length; index++) {
        let item = this.DispatchworkList[index];
        // 取数组，为空给默认 []
        let mainList = item.mainWelder || [];
        let auxList = item.auxiliaryWelder || [];
        // 判断：两个数组是否有交集（只要有一个人重复就报错）
        const hasSame = mainList.some(w => auxList.includes(w));
        if (hasSame) {
          this.$message.error(`第${index + 1}行的主焊工和辅助焊工不能存在相同人员`);
          return;
        }
      }
      let DispatchworkListarr=this.DispatchworkList.map(item=>{
        return {
         ...item
        }
      })
      this.encapsulatingdata2(2,DispatchworkListarr);
    },
    // 获取当前班组 用户数据
    queryUserTeamInfo() {
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldUserInfo", {})
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.queryUserTeamInfoList = res.data.data;
              this.is_welder = res.data.team.momteamname.includes("焊");
            } else {
              this.queryUserTeamInfoList = [];
              this.$message({
                type: "error",
                message: res.data.info || "数据查询失败！",
              });
            }
          }
        });
    },
    // 删除已选的派工单数据
    list_del_change(scope) {
      if (this.groupstabList[this.tabindex].list.length < 2) {
        this.groupstabList.splice(this.tabindex, 1);
        if (this.groupstabList.length > 0) {
          this.tabindex = 0;
          this.activeName = this.groupstabList[0].id;
        }
      } else {
        this.groupstabList[this.tabindex].list.splice(scope.$index, 1);
      }
      this.get_teamsandgroups();
    },
    groupByTeamId(arrlist) {
      // 创建一个Map用于临时存储分组结果
      const groupMap = new Map();
      // 遍历原始数组
      arrlist.forEach((item) => {
        const { teamid, momteamname, id } = item;
        // 如果Map中没有该teamid，初始化分组对象
        if (!groupMap.has(teamid)) {
          groupMap.set(teamid, {
            momteamname: momteamname, // 团队名称
            id: teamid, // 用teamid作为分组id
            list: [], // 存储该组下的所有子项
          });
        }
        // 将当前项添加到对应分组的list中
        groupMap.get(teamid).list.push(item);
      });
      // 将Map的值转换为数组，即最终需要的格式
      return Array.from(groupMap.values());
    },
    // 日期选择事件
    plandate_change(e) {
      const oldValue = this.plandates;
      this.plandates = e || "";
      this.$confirm(
        "更改后下面列表数据将会被清空，确定要更改选择吗？",
        "提示",
        {
          confirmButtonText: "确定",
          showClose: false,
          cancelButtonText: "取消",
          type: "warning",
        }
      )
        .then(() => {
          this.plandate = e;
          this.groupstabList = [];
          this.get_queryOrderByCondition();
        })
        .catch(() => {
          this.plandate = oldValue;
        });
    },
    // 班次选择事件
    teamclasses_change(e) {
      const oldValue = this.teamclassess;
      this.teamclassess = e || "";
      this.$confirm(
        "更改后下面列表数据将会被清空，确定要更改选择吗？",
        "提示",
        {
          confirmButtonText: "确定",
          showClose: false,
          cancelButtonText: "取消",
          type: "warning",
        }
      )
        .then(() => {
          this.teamclasses = e;
          this.groupstabList = [];
          this.get_queryOrderByCondition();
        })
        .catch(() => {
          this.teamclasses = oldValue;
        });
    },
    // 根据时间计算现在是属于哪个班次
    getCurrentShift() {
      const now = new Date();
      const currentHours = now.getHours();
      const currentMinutes = now.getMinutes();
      const currentTimeInMinutes = currentHours * 60 + currentMinutes;
      // 班次时间范围（转换为分钟）
      const morningStart = 8 * 60; // 08:00
      const morningEnd = 17 * 60 + 30; // 17:30
      const nightStart = 17 * 60; // 17:00
      const nightEnd = 24 * 60 + 1 * 60; // 次日01:00
      const thirdStart = 1 * 60; // 01:00
      const thirdEnd = 7 * 60; // 07:00

      // 判断逻辑
      if (
        currentTimeInMinutes >= morningStart &&
        currentTimeInMinutes < morningEnd
      ) {
        return "08:00:00-17:30:00";
      } else if (
        currentTimeInMinutes >= nightStart ||
        currentTimeInMinutes < thirdStart
      ) {
        // 夜班：17:00-23:59 或 00:00-01:00
        return "17:00:00-01:00:00";
      } else if (
        currentTimeInMinutes >= thirdStart &&
        currentTimeInMinutes < thirdEnd
      ) {
        // 三班：01:00-07:00
        return "01:00:00-07:00:00";
      }

      return "未知班次";
    },
    // 根据时间获取日期
    getShiftDay() {
      const now = new Date();
      const currentHours = now.getHours();
      const currentMinutes = now.getMinutes();
      const currentTimeInMinutes = currentHours * 60 + currentMinutes;
      // 班次分界点（转换为分钟）
      const morningStart = 8 * 60; // 08:00
      const morningEnd = 17 * 60 + 30; // 17:30
      const nightStart = 17 * 60; // 17:00
      const thirdShiftStart = 1 * 60; // 01:00
      // 创建明天日期
      const tomorrow = new Date(now);
      tomorrow.setDate(tomorrow.getDate() + 1);
      // 判断逻辑
      if (
        currentTimeInMinutes >= morningStart &&
        currentTimeInMinutes < morningEnd
      ) {
        // 白班：使用当前日期
        return now.toLocaleDateString();
      } else if (
        currentTimeInMinutes >= nightStart ||
        currentTimeInMinutes < morningStart
      ) {
        // 夜班：17:00-23:59 或 00:00-01:00 使用当前日期
        return now.toLocaleDateString();
      } else if (
        currentTimeInMinutes >= thirdShiftStart &&
        currentTimeInMinutes < morningStart
      ) {
        // 三班：01:00-07:59 使用明天日期
        return tomorrow.toLocaleDateString();
      }
      // 默认返回当前日期
      return now.toLocaleDateString();
    },
    cellStyle({ row, column, rowIndex, columnIndex }) {
      if (row && row.Addnews == 1) {
        // background-color:red;
        return "color:red;";
      }
    },
    // 选择班组后封装右侧列表数据
    encapsulatingdata(type) {
      // 0. 前置校验：selectData 不能为空
      if (!this.selectData || !this.selectData.length) {
        this.$message.warning("请选择要添加的派工单");
        return;
      }

      const targetGroupIds = this.groupid; // 目标分组ID数组
      const duplicateRecords = []; // 存储重复的记录信息

      // 1. 批量检查每条数据在目标分组中是否重复（收集所有重复项，不提前终止）
      for (const targetGroupId of targetGroupIds) {
        const targetGroup = this.groupstabList.find(
          (item) => item.id === targetGroupId
        );
        if (!targetGroup) continue;

        // 遍历选中的每条数据，检查是否在当前分组中重复
        this.selectData.forEach((dataItem) => {
          const isExist = targetGroup.list.some(
            (item2) => item2.id === dataItem.id
          );
          if (isExist) {
            duplicateRecords.push({
              dataId: dataItem.id,
              groupName: targetGroup.momteamname,
            });
          }
        });
      }
      // 1.1 有重复项则提示并终止
      if (duplicateRecords.length) {
        const duplicateMsg = duplicateRecords
          .map((item) => `派工单【${item.dataId}】已存在于${item.groupName}中`)
          .join("；");
        this.$message.error(duplicateMsg);
        return;
      }

      // 2. 批量处理添加逻辑（遍历每条选中的数据 + 每个目标分组）
      this.selectData.forEach((dataItem) => {
        // 给每条数据设置Addnews=0（保持原逻辑）
        dataItem.Addnews = 0;

        // 遍历每个目标分组，添加当前这条数据
        targetGroupIds.forEach((targetGroupId) => {
          if (this.groupstabList.length > 0) {
            // 找到目标分组并添加数据
            const groupIndex = this.groupstabList.findIndex(
              (item) => item.id === targetGroupId
            );
            if (groupIndex > -1) {
              // 深拷贝避免引用问题，只修改目标分组
              const newItem = {
                Addnews: 0,
                ...dataItem,
                teamclasses: this.teamclasses,
                dispatchRemark: this.dispatchRemark,
                type: type,
                executor: "", // 保持原默认值
              };
              this.groupstabList[groupIndex].list.push(newItem);
            } else {
              // 目标分组不存在时，从groupsList中获取并添加
              const newGroups = this.groupsList
                .filter((item) => item.id === targetGroupId)
                .map((group) => ({
                  ...group,
                  list: [
                    ...group.list,
                    {
                      ...dataItem,
                      teamclasses: this.teamclasses,
                      type: type,
                      executor: "",
                      dispatchRemark: this.dispatchRemark,
                    },
                  ],
                }));
              this.groupstabList = [...this.groupstabList, ...newGroups];
            }
          } else {
            // 分组列表为空时，直接创建新分组
            const newGroups = this.groupsList
              .filter((item) => item.id === targetGroupId)
              .map((group) => ({
                ...group,
                list: [
                  ...group.list,
                  {
                    ...dataItem,
                    teamclasses: this.teamclasses,
                    type: type,
                    executor: "",
                    dispatchRemark: this.dispatchRemark,
                  },
                ],
              }));
            this.groupstabList = newGroups;
            this.activeName = targetGroupId; // 默认激活第一个目标分组
          }
        });
      });

      // 3. 处理可开工状态（批量遍历所有数据）
      this.get_teamsandgroups();
      const regex = /(FM|FN|FS)/;
      this.groupstabList.forEach((item) => {
        item.list.forEach((item2) => {
          // 判断是否可以设置是否可开工
          if (item2.componentdrawingnumber) {
            item2.isdisable = !regex.test(item2.componentdrawingnumber);
          }
        });
      });

      // 4. 关闭弹窗并更新视图
      setTimeout(() => {
        this.groupspopup = false;
        this.dispatchRemark=''
        this.$nextTick(() => {
          this.$refs.multipleTable.$refs.multipleTable.clearSelection()
          this.$forceUpdate();
          this.$message.success("添加成功");
        });
      }, 100);
    },
 
    // 焊工派工处理数据到右侧列表
    encapsulatingdata2(type,DispatchworkListarr) {
      this.handleRowClickdata.Addnews = 0;
      for (let index1 = 0; index1 < DispatchworkListarr.length; index1++) {
        const element = DispatchworkListarr[index1];
        if (element.teamids.length > 0) {
          const targetGroupIds = element.teamids;
          const addedGroupIds = new Set();
          // 1. 检查当前数据是否重复
          for (const targetGroupId of targetGroupIds) {
            if (addedGroupIds.has(targetGroupId)) {
              continue;
            }
            // 统一类型为字符串比较
            const targetGroupIdStr = String(targetGroupId);
            const targetGroup = this.groupstabList.find(
              (item) => String(item.id) === targetGroupIdStr
            );

            if (!targetGroup) {
              continue;
            }
            // 以 "id + weldingMethod" 作为唯一标识检查重复
            const currentUniqueId = String(element.id + element.weldingMethod);
            const isExist = targetGroup.list.some((item2) => {
              const item2UniqueId = String(item2.id + item2.weldingMethod);
              return item2UniqueId === currentUniqueId;
            });

            if (isExist) {
              this.$message.error(
                `第${index1 + 1}条数据已存在于${targetGroup.momteamname}中`
              );
              // 检测到重复，立即终止整个函数（不再处理后续数据）
              return;
            }
          }
          // 2. 处理当前数据的添加（未重复时执行）
          for (const targetGroupId of targetGroupIds) {
            const targetGroupIdStr = String(targetGroupId);
            if (addedGroupIds.has(targetGroupIdStr)) {
              continue;
            }
            addedGroupIds.add(targetGroupIdStr);
            if (this.groupstabList.length > 0) {
              const groupIndex = this.groupstabList.findIndex(
                (item) => String(item.id) === targetGroupIdStr
              );
              if (groupIndex > -1) {
                const newItem = {
                  Addnews: 0,
                  ...element,
                  teamclasses: this.teamclasses,
                  dispatchRemark: "",
                  executor: "",
                  type: type,
                };
                this.groupstabList[groupIndex].list.push(newItem);
              } else {
                const newGroups = this.groupsList
                  .filter((item) => String(item.id) === targetGroupIdStr)
                  .map((group) => ({
                    ...group,
                    list: [
                      ...group.list,
                      {
                        ...element,
                        teamclasses: this.teamclasses,
                        dispatchRemark: "",
                        executor: "",
                        type: type,
                      },
                    ],
                  }));
                this.groupstabList = [...this.groupstabList, ...newGroups];
              }
            } else {
              const newGroups = this.groupsList
                .filter((item) => String(item.id) === targetGroupIdStr)
                .map((group) => ({
                  ...group,
                  list: [
                    ...group.list,
                    {
                      ...element,
                      teamclasses: this.teamclasses,
                      dispatchRemark: "",
                      type: type,
                    },
                  ],
                }));
              this.groupstabList = newGroups;
              this.activeName = targetGroupIdStr;
            }
          }
        }
      }

      // 所有数据处理完成后执行关闭弹窗并更新视图
      this.get_teamsandgroups();
      setTimeout(() => {
        this.cancellation(2);
        this.$nextTick(() => {
          this.$forceUpdate();
        });
      }, 100);
    },
    // 获取已经派工班组处理
    get_teamsandgroups() {
      this.tableData.forEach((item1) => {
        let teamsandgroups = [];
        this.groupstabList.forEach((item2) => {
          item2.list.forEach((item3) => {
            if (item1.id == item3.id) {
              teamsandgroups.push(item2.momteamname);
            }
          });
        });
        item1.teamsandgroups = teamsandgroups.join(",");
      });
      setTimeout(() => {
        this.$nextTick(() => {
          this.$forceUpdate();
        });
      }, 100);
    },
    // 选择班组弹窗确定按钮
    groupsList_change() {
      if (this.groupid.length == 0) {
        this.$message.error("请选择分配班组！");
        return;
      }
      this.encapsulatingdata(1);
    },
    // 切换班组
    handleClick(tab, event) {
      this.tabindex = tab.index;
    },
    // 根据日期和班次查询已派工信息
    get_queryOrderByCondition() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryOrderByCondition", {
          //   batchComponentorderId: this.leftdata.value,
          teamclasses: this.teamclasses,
          plandate: util.datachange2(this.plandate),
        })
        .then((res) => {
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.status == 200) {
              let arr = res.data.data || [];
              arr.forEach((item) => {
                item.Addnews = 1; //之前的派工记录标识
                item.mainWelder = item.mainWelder? item.mainWelder.split(',') : [];
                item.auxiliaryWelder = item.auxiliaryWelder? item.auxiliaryWelder.split(',') : [];
              });
              this.groupstabList = this.groupByTeamId(arr);
              this.activeName =this.groupstabList.length > 0 ? this.groupstabList[0].id : "";
              this.$nextTick(() => {
                this.$forceUpdate(); // 确保在DOM更新队列后执行
                this.$refs.DispatchworkListref.doLayout()
              });
              this.get_teamsandgroups();
            } else {
              this.$message.error(
                res.data.info || "根据派工单工序查询班组失败"
              );
            }
          }
        });
    },
    // 获取班次数据
    get_queryTeamClass() {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryTeamClass", {}).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                res.data.data.forEach((item) => {
                  item.time = item.momkqstarttime + "-" + item.momkqendtime;
                });
              }
              this.queryTeamClassList = res.data.data || [];
              //   处理默认值
              this.plandate = this.getShiftDay(); //获取班次时间日期
              this.plandates = this.getShiftDay();
              let teamclasses = this.getCurrentShift();
              this.queryTeamClassList.forEach((item) => {
                if (item.time == teamclasses) {
                  this.teamclasses = item.id;
                  this.teamclassess = item.id;
                }
              });
              this.get_queryOrderByCondition(); //根据当前时间 班次 查询数据
            } else {
              this.$message.error(
                res.data.info || "根据派工单工序查询班组失败"
              );
            }
          }
        });
    },
    // 派工 执行根据派工单工序查询班组接口 queryTeamByOrder
    rowitem_change(row, type) {
      for(let i = 0; i < this.selectData.length; i++){ 
        let item=this.selectData[i]
        if(item.isFreeze==1){
          this.$message.error("勾选的数据包含了已经冻结的，请重新选择！"); return
        }
      }
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryTeamList", {}).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.groupid = [];
              if (res.data.data && res.data.data.length > 0) {
                res.data.data.forEach((item) => {
                  item.list = [];
                });
              } else {
                this.$message.error("查询班组为空");
                return;
              }
              this.groupsList = res.data.data || [];
              // 是焊工this.is_welder
              if (type == 2) {
                this.$refs.modalhangong.handchange(true);
                setTimeout(() => {
                  let ids=this.selectData.map(item=>item.id)
                  this.get_queryWeldOrderList(ids.join(','), type);
                }, 100);
              } else {
                this.groupspopup = true;
                this.dispatchRemark=''
              }
            } else {
              this.$message.error(
                res.data.info || "根据派工单工序查询班组失败"
              );
            }
          }
        });
    },
  
    // 根据 二级label 查找 一级+二级 的value，用于展开
      findParentsBySecondLabel(tree, targetLabel) {
        // 遍历一级
        for (let level1 of tree) {
          // 遍历二级
          if (level1.children && level1.children.length) {
            for (let level2 of level1.children) {
              // 匹配 二级label
              if (level2.label == targetLabel) {
                return {
                  level1Id: level1.label,  // 一级ID
                  level2Id: level2.label   // 二级ID
                };
              }
            }
          }
        }
        return null;
      },
    // 获取左侧树数据  
    getPartOrderDate() {
      let isValid = false
      for (const key in this.queryVo) {
        if (this.queryVo[key] !== '') {
          isValid = true
          break
        }
      }
      if (!isValid) {
        this.$message.error('请输入查询条件后筛选！')
        return
      }

      this.queryVo = util.funtrim(this.queryVo)
      let loadingInstance = this.$Loading.service()
      this.handleRowClickdata = {}
      this.tableData = []
      this.$http.post('/api/dgmompt/dgmomgl/v1.0/Material/querySearchData', this.queryVo).then((res) => {
        this.$nextTick(() => { loadingInstance.close() })
        if (res.status == 200) {
          if (res.data.status == 200) {
            let treeData = res.data.data || []
            let expandKeys = []

            // ==========================================
            // ✅ 核心：用 二级label 匹配，永远不失效！
            // ==========================================
            if (this.leftdata && this.leftdata.label2) {
              // 传入二级label去查找
              const parentInfo = this.findParentsBySecondLabel(treeData, this.leftdata.label2);
              if (parentInfo) {
                expandKeys.push(parentInfo.level1Id); // 展开一级
                expandKeys.push(parentInfo.level2Id); // 展开二级
              }
            }

            this.treedata = treeData
            this.topLevelNodes = expandKeys
          } else {
            this.$message.error(res.data.info || '派工树状查询数据查询失败')
          }
        }
      })
    },
    // 树形点击最后一级
    handleNodeClick(data, node) {
      data.level = node.level
      
      // ==========================================
      // ✅ 关键：获取【上一级（父节点）的数据 & label
      // ==========================================
      let parentLabel = ''
      if (node.parent && node.parent.data) {
        parentLabel = node.parent.data.label // 上一级的 label
        // console.log('上一级label：', parentLabel)
        // console.log('上一级完整数据：', node.parent.data)
      }
      data.label2=parentLabel
      this.leftdata = data;
      // 你可以把父级也存起来
      this.parentData = node.parent?.data || null

      if (node.isLeaf) {
        this.isPagination.pageNumber = 1;
        this.loadData();
      }
    },

    // 获取所有月份  当前年 月
    get_month() {
      var dataArr = [];
      var data = new Date();
      // 获取当前的年
      let currentYear = data.getFullYear();
      // 获取当前的月份
      let currentMonth = data.getMonth() + 1;
      this.queryVo.partOrderPlanId_momPlanYear = data.getTime();
      this.queryVo.partOrderPlanId_momPlanMonthly = [currentMonth];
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
    // 1派工清空  2焊工派工弹窗关闭
    cancellation(e) {
      if (e == 1) {
        this.$confirm("确定要清空列表吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            this.groupstabList = [];
            this.tableData.forEach((item1) => {
             item1.teamsandgroups=''
            });
          })
          .catch(() => {});
      } else {
        this.DispatchworkList = [];
        this.$refs.modalhangong.handchange(false);
      }
    },
    // 确认派工事件
    submit_change() {
      let datas = [];
      this.groupstabList.forEach((item) => {
        item.list.forEach((items) => {
          if (items.Addnews != 1) {
            datas.push({
              id: items.id,
              qty: items.qty || "",
              begindate: util.datachange(this.plandate),
              enddate: util.datachange(this.plandate),
              canStartStatus: items.canStartStatus2,
              teamclasses: items.teamclasses,
              dispatchRemark: items.dispatchRemark,
              mainWelder: Array.isArray(items.mainWelder) ? items.mainWelder.join(',') : items.mainWelder,
              executor: items.executor, //执行人员
              weldingMethod: items.weldingMethod,
              auxiliaryWelder: Array.isArray(items.auxiliaryWelder) ? items.auxiliaryWelder.join(',') : items.auxiliaryWelder,
              teamids: item.id,
            });
          }
        });
      });
      if (datas.length == 0) {
        this.$message({ type: "error", message: "暂无可提交的数据！" });
        return;
      }
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/sendWork", datas)
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.groupstabList = [];
              this.$message({ type: "success", message: "提交成功！" });
              setTimeout(() => {
                this.get_queryOrderByCondition();
              }, 300);
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "提交失败",
              });
            }
          }
        });
    },
    // 获取主列表数据方法
    loadData() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post("/api/dgmompt/dgmomgl/v1.0/Material/queryOrderListByBatchId", {
          currentPage: this.isPagination.pageNumber,
          pageSize: this.isPagination.pageSize,
          batchComponentorderId: this.leftdata.value,
          momfilenumbers: this.leftdata.craftfilenumber,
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
                  item.processserialnumberList =
                    item.processserialnumber.split("-");
                  if (item.processserialnumberList[0] < 2) {
                    item.canStartStatus = "1";
                  }
                  item.userList = [];
                  item.teamsandgroups = "";
                  item.canStartStatus2 = !item.canStartStatus
                    ? "0"
                    : item.canStartStatus;
                });
              }

              this.tableData = res.data.data;
              this.isPagination.total = res.data.count;
              this.get_teamsandgroups();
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
    // 重置主列表筛选条件
    resetForm() {
      this.queryVo = util.resetForm(this.queryVo);
      this.isPagination.pageNumber = 1;
      // this.getPartOrderDate()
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
  },
};
</script>
<style scoped lang="scss">
:deep(.custom-date-picker .el-input__clear) {
  display: none;
}
::v-deep .el-dialog__body {
  padding: 5px 15px !important;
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

.tree-container {
  ::v-deep .el-tree-node.is-current>.el-tree-node__content {
    background-color: var(--color) !important;
    /* 更深的蓝色，可自定义 */
    color: #ffffff !important;
    /* 文字白色，对比更明显 */
    font-weight: bold !important;
    background-clip: content-box;
    /* 可选：防止背景溢出 */
  }
    /* 可选：优化hover样式，保持视觉统一 */
  ::v-deep .el-tree-node__content:hover {
    background-color: #e6f0ff !important;
  }
  }
</style>
