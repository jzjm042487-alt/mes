<template>
  <div>
    <modals ref="modal" modal_title="探伤委托" save_title="维护完成" @cancellation="cancellation(1)" top="4vh"
      :button_show="false" save_title2="单卡提交" modal_width="95%" @save="saveclick(1)" @save2="saveclick(2)">
      <div class="fx" style="justify-content: space-between">
        <div class="tree-container" style="width: 21%; border-right: 1px solid #ebeef5">
          <el-tree :style="{ height: tableHeight, overflow: 'auto' }" :data="treedata" ref="tree" highlight-current
            node-key="id" check-strictly :expand-on-click-node="false" :render-after-expand="false"
            :props="defaultProps" :default-expanded-keys="topLevelNodes" @node-click="handleNodeClick"
            @node-expand="handleNodeExpand" @node-collapse="handleNodeCollapse"
            :render-content="renderTreeNode"></el-tree>
          <!-- :render-content="renderTreeNode" -->
        </div>
        <div style="width: 78%">
          <div class="fx" style="justify-content: flex-end;padding-bottom: 10px;">
            <el-button size="mini"  @click="Maintenancecompleted(6)">简图上传</el-button>
            <el-button size="mini" :disabled="leftdata.level != 3" @click="Maintenancecompleted(5)">零件拆分</el-button>
            <el-button size="mini" :disabled="leftdata.level != 3" @click="Maintenancecompleted(7)">撤回零件拆分</el-button>
            <el-button size="mini" :disabled="leftdata.level != 3||leftdata.finishDetection == 1" @click="Maintenancecompleted(4)">零件维护完成</el-button>
            <el-button size="mini" :disabled="treedata.length == 0" @click="Maintenancecompleted(1)">焊缝查看</el-button>
            <!-- <el-button size="mini" :disabled="treedata.length == 0" @click="Maintenancecompleted(2)">部件维护完成</el-button> -->
            <el-button size="mini" :disabled="selectData1.length == 0" @click="Maintenancecompleted(3)">工序拆分</el-button>
            <el-button size="mini" :disabled="selectData1.length == 0" @click="Maintenancecompleted(8)">撤回工序拆分</el-button>
          </div>
          <el-table ref="multipleTable" :data="tableData" highlight-current-row hover
            :header-cell-style="tableHeaderColor" :border="true" :height="tableHeight3" :row-style="(row) => {
              if (row.row.hasWeld == true) {
                return { background: '#FFD6D6' };
              } else if (row.row.hasTs == true) {
                return { background: '#CAF982' };
              } else {
                return {};
              }
            }" @selection-change="(e) => handleSelectionChange(e)">
            <!--  :reserve-selection="reserveselection" :selectable="checkSelectSet" -->
            <el-table-column width="50" align="center" :selectable="checkSelectSet" type="selection" />
            <el-table-column align="center" width="90" prop="processSerialNumber" label="工序序号"></el-table-column>
            <el-table-column align="center" label="工序名称" show-overflow-tooltip prop="processName"
              resizable></el-table-column>
            <el-table-column align="center" label="工序内容" show-overflow-tooltip width="180" prop="processContent"
              resizable>
            </el-table-column>
            <el-table-column align="center" label="是否有焊缝" width="90" prop="hasWeld" resizable>
              <template slot-scope="{ row }">
                <el-tag v-if="!row.hasWeld" size="mini" type="danger" effect="dark">否</el-tag>
                <el-tag v-if="row.hasWeld" size="mini" type="success" effect="dark">是</el-tag>
              </template>
            </el-table-column>
            <el-table-column align="center" width="90" label="是否探伤" show-overflow-tooltip prop="hasTs" resizable>
              <template slot-scope="{ row }">
                <el-tag v-if="!row.hasTs" size="mini" type="danger" effect="dark">否</el-tag>
                <el-tag v-if="row.hasTs" size="mini" type="success" effect="dark">是</el-tag>
              </template>
            </el-table-column>
            <el-table-column align="center" label="焊缝编号" prop="weldNo" resizable>
              <template slot-scope="{ row }">
                <span style="text-decoration: underline;cursor: pointer;" @click.stop="weldNochange(row)"
                  v-if="row.weldNo">{{ row.weldNo }}</span>
                <span style="text-decoration: underline;cursor: pointer;" @click.stop="weldNochange(row)"
                  v-if="!row.weldNo && (row.hasWeld || row.hasTs)">配置</span>
                  <!-- && row.hasTs -->
                <span style="margin-left:10px" @click="row.weldNo = ''" v-if="!row.hasWeld  && row.weldNo&&row.momby7 != 1 && !row.momby4">
                  <i size="20" class="el-icon-error"></i>
                </span>
                <!-- row.momby7 != 1 && !row.momby4  row.hasTs && !row.weldNo-->
                <span style="padding-left:8px;cursor: pointer;" v-if="row.momby7 != 1 && !row.momby4 && !row.weldNo"
                  @click="copychange(row)">
                  <i size="24" class="el-icon-circle-plus"></i>
                </span>
              </template>
            </el-table-column>

            <el-table-column align="center" label="控制点" width="120" prop="qcPointType" resizable>
              <template slot-scope="{ row }">
                <div v-if="row.isqcPointTypeitem">
                  <span v-if="row.qcPointType === '0'">H</span>
                  <span v-if="row.qcPointType === '1'">W</span>
                  <span v-if="row.qcPointType === '9'">-</span>
                </div>
                <div v-else>
                  <el-select style="width: 98%" v-model="row.qcPointType" @change="qcPointTypechange(row)"
                    placeholder="选择控制点" size="mini">
                    <el-option label="H" value="0"></el-option>
                    <el-option label="W" value="1"></el-option>
                    <el-option label="无控制点" value="9"></el-option>
                  </el-select>
                </div>

              </template>
            </el-table-column>
            <el-table-column align="center" label="备注" width="140" prop="remark" resizable>
              <template slot-scope="{ row }">
                <el-input style="width: 98%" @blur="remark_blur(row)" type="textarea" :rows="1" v-model="row.remark" clearable placeholder="备注" size="mini"></el-input>
              </template>
            </el-table-column>
            <el-table-column align="center" show-overflow-tooltip label="支撑文件及焊材" prop="momZcwjandhc" resizable>
            </el-table-column>
          </el-table>
        </div>
      </div>
    </modals>
    <!-- 焊接工序 -->
    <modals ref="hanjie" modal_title="焊接工序" save_title="保 存" @cancellation="cancellation(2)" top="4vh" modal_width="90%"
      @save="saveclick(3)">
      <div class="fx" style="justify-content: flex-end; padding-bottom: 5px">
        <el-button size="small" @click="hanjiechange(1)">新增</el-button>
        <el-button size="small" :disabled="selectData2.length != 1" @click="hanjiechange(2)">复制</el-button>
        <el-button size="small" :disabled="selectData2.length == 0" @click="hanjiechange(3)">删除</el-button>
      </div>
      <VTable :isBorder="true" :columns="columns1" :handleRow="false" :Singlerow="false" ref="multipleTable1"
        :height="tableHeight2" @selection-change="handleSelectionChange2" isType="selection" :table-data="tableData2">
        <template slot="weldNo" slot-scope="{ row }">
          <el-input style="width: 96%" v-model="row.weldNo" clearable placeholder="焊缝编号" size="mini"></el-input>
        </template>
        <!-- :disabled="!!row.weldDetailId" -->
        <template slot="weldContext" slot-scope="{ row }">
          <el-input style="width: 96%" v-model="row.weldContext" clearable placeholder="焊缝内容" size="mini"></el-input>
        </template>
        <template slot="pseqNo" slot-scope="{ row }">
          <el-select style="width: 96%" filterable v-model="row.pseqNo" @change="pseqNochange(row)" placeholder="母材序号"
            size="mini">
            <el-option v-for="(item, index) in materialSpecsList" :key="index" :label="item.seqNo"
              :value="item.seqNo"></el-option>
          </el-select>
        </template>
        <!-- <template slot="pdrawing" slot-scope="{ row }">
          <el-select style="width: 96%"  v-model="row.pdrawing" clearable placeholder="母材图号" size="mini">
            <el-option v-for="item in materialSpecsList" :label="item.drawing" :value="item.drawing"></el-option>
          </el-select>
        </template>
       <template slot="pmrl" slot-scope="{ row }">
          <el-select style="width: 96%" v-model="row.pmrl" clearable placeholder="母材材质" size="mini">
            <el-option v-for="item in materialSpecsList" :label="item.mrl" :value="item.mrl"></el-option>
          </el-select>
        </template>
       <template slot="pspec" slot-scope="{ row }">
          <el-select style="width: 96%" v-model="row.pspec" clearable placeholder="母材规格" size="mini">
            <el-option v-for="item in materialSpecsList" :label="item.spec" :value="item.spec"></el-option>
          </el-select>
        </template> -->

        <template slot="sseqNo" slot-scope="{ row }">
          <el-select style="width: 96%" filterable v-model="row.sseqNo" @change="sseqNochange(row)" placeholder="子材序号"
            size="mini">
            <el-option v-for="(item, index) in materialSpecsList" :key="index" :label="item.seqNo"
              :value="item.seqNo"></el-option>
          </el-select>
        </template>
        <!-- <template slot="sdrawing" slot-scope="{ row }">
          <el-select style="width: 96%"  v-model="row.sdrawing" clearable placeholder="子材图号" size="mini">
            <el-option v-for="item in materialSpecsList" :label="item.drawing" :value="item.drawing"></el-option>
          </el-select>
        </template>
       <template slot="smrl" slot-scope="{ row }">
          <el-select style="width: 96%"  v-model="row.smrl" clearable placeholder="子材材质" size="mini">
            <el-option v-for="item in materialSpecsList" :label="item.mrl" :value="item.mrl"></el-option>
          </el-select>
        </template>
       <template slot="sspec" slot-scope="{ row }">
          <el-select style="width: 96%"  v-model="row.sspec" clearable placeholder="子材规格" size="mini">
            <el-option v-for="item in materialSpecsList" :label="item.spec" :value="item.spec"></el-option>
          </el-select>
        </template> -->
        <template slot="pkxs" slot-scope="{ row }">
          <el-select style="width: 96%" v-model="row.pkxs" clearable placeholder="坡口形式" size="mini">
            <el-option label="V" value="V"> </el-option>
            <el-option label="U" value="U"> </el-option>
            <el-option label="X" value="X"> </el-option>
          </el-select>
          <!-- <el-input style="width: 96%"  v-model="row.pkxs" clearable placeholder="坡口形式" size="mini"></el-input> -->
        </template>
        <template slot="momlength" slot-scope="{ row }">
          <el-input @input="(val) => filterNumber(val, row)" :data-row="row" maxlength="9" style="width: 96%"
            v-model="row.momlength" clearable placeholder="长度" size="mini"></el-input>
        </template>
        <template slot="weldMethod" slot-scope="{ row }">
          <el-select style="width: 96%" v-model="row.weldMethod" clearable placeholder="焊接方法" size="mini">
            <el-option label="手工" value="手工"> </el-option>
            <el-option label="自动" value="自动"> </el-option>
            <el-option label="手工+自动" value="手工+自动"> </el-option>
          </el-select>
          <!-- <el-input style="width: 96%"  v-model="row.weldMethod" clearable placeholder="焊接方法" size="mini"></el-input> -->
        </template>
      </VTable>
    </modals>
    <!-- 探伤工序 -->
    <modals ref="tanshang" modal_title="探伤工序" save_title="保 存" @cancellation="cancellation(3)" top="4vh"
      modal_width="90%" @save="saveclick(4)">
      <div class="fx" style="justify-content: flex-end; padding-bottom: 5px">
        <!-- <el-button size="small" @click="tanshangchange(1)">新增</el-button>
        <el-button size="small" @click="tanshangchange(2)">复制</el-button> -->
        <el-button size="small" :disabled="selectData3.length == 0" @click="tanshangchange(3)">删除</el-button>
      </div>
      <VTable :isBorder="true" :handleRow="false" :Singlerow="false" :columns="columns2" ref="multipleTable2"
        :height="tableHeight2" @selection-change="handleSelectionChange3" isType="selection" :table-data="tableData3">
        <template slot="beforeHtDesc" slot-scope="{ row }">
          <span v-if="row.beforeHtDesc" @click.stop="tableData3change(row, 'beforeHtDesc')">{{ row.beforeHtDesc
            }}</span>
          <el-button v-else size="mini" @click.stop="tableData3change(row, 'beforeHtDesc')">维护</el-button>
        </template>
        <template slot="afterHt1Desc" slot-scope="{ row }">
          <span v-if="row.afterHt1Desc" @click.stop="tableData3change(row, 'afterHt1Desc')">{{ row.afterHt1Desc
            }}</span>
          <el-button v-else size="mini" @click.stop="tableData3change(row, 'afterHt1Desc')">维护</el-button>
        </template>
        <template slot="afterHt2Desc" slot-scope="{ row }">
          <span v-if="row.afterHt2Desc" @click.stop="tableData3change(row, 'afterHt2Desc')">{{ row.afterHt2Desc
            }}</span>
          <el-button v-else size="mini" @click.stop="tableData3change(row, 'afterHt2Desc')">维护</el-button>
        </template>
        <template slot="afterHt3Desc" slot-scope="{ row }">
          <span v-if="row.afterHt3Desc" @click.stop="tableData3change(row, 'afterHt3Desc')">{{ row.afterHt3Desc
            }}</span>
          <el-button v-else size="mini" @click.stop="tableData3change(row, 'afterHt3Desc')">维护</el-button>
        </template>
        <template slot="afterWpDesc" slot-scope="{ row }">
          <span v-if="row.afterWpDesc" @click.stop="tableData3change(row, 'afterWpDesc')">{{ row.afterWpDesc }}</span>
          <el-button v-else size="mini" @click.stop="tableData3change(row, 'afterWpDesc')">维护</el-button>
        </template>
      </VTable>
    </modals>
    <!-- 维护探伤节点 -->
    <modals ref="tsjd" modal_title="探伤方式" save_title="保 存" @cancellation="cancellation(4)" top="4vh" modal_width="60%"
      @save="saveclick(5)">
      <el-button size="small" @click="tsjdchange(1)">新增</el-button>
      <el-table :data="tableData4" :header-cell-style="tableHeaderColor" :border="true" :height="tableHeight2"
        :row-class-name="setRowClassName" stripe>
        <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
        <el-table-column align="center" label="并且/或者" prop="operator" resizable>
          <template slot-scope="scope">
            <el-select style="width: 90%" :disabled="scope.$index < 1" @change="onOperatorChange(scope.row, $event)"
              v-model="scope.row.operator" clearable placeholder="并且/或者" size="mini">
              <el-option label="且" value="+"> </el-option>
              <el-option label="或" value="-"> </el-option>
            </el-select>
          </template>
        </el-table-column>
        <el-table-column align="center" label="探伤方式" prop="weldNo" resizable>
          <template slot-scope="{ row }">
            <el-select style="width: 98%" size="mini" clearable placeholder="探伤方式" v-model="row.weldNo">
              <el-option v-for="(item, index) in weldNoList" :key="index" :label="item.momTsMethod"
                :value="item.momTsMethod"> </el-option>
            </el-select>
          </template>
        </el-table-column>
        <el-table-column align="center" label="比例" prop="proportion" resizable>
          <template slot-scope="{ row }">
            <el-input style="width: 90%" v-model.number="row.proportion"
              @input="val => { if (val > 100) row.proportion = 100; }" :max="100" clearable placeholder="比例"
              size="mini"></el-input>%
          </template>
        </el-table-column>
        <!-- <el-table-column
            align="center"
            label="比例"
            prop="remark"
            resizable
          >
            <template slot-scope="{ row }">
              <el-input style="width: 90%"  v-model.number="row.remark" clearable placeholder="备注" size="mini"></el-input>
            </template>
          </el-table-column> -->

        <el-table-column align="center" label="操作" prop="" width="100" resizable>
          <template slot-scope="{ row }">
            <el-button @click="tableData4change(row, 2)" size="mini" type="">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </modals>
    <!-- 焊缝查看 -->
    <modals ref="hanfengchakan" modal_title="焊缝查看" :button_show="false" @cancellation="hanfengchakanclose" top="4vh"
      modal_width="90%">
      <div class="fx fx-evenlen" style="width: 100%;">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view" style="padding-top: 0;">
            <div>
              工号
              <el-input disabled style="width: 150px" v-model="queryVo.momJobNumber" clearable
                @keyup.enter.native="getweldseamData" placeholder="工号" size="mini"></el-input>
            </div>
            <div>
              部件图号
              <el-input style="width: 150px" v-model="queryVo.momPartsDrawingNumber" clearable
                @keyup.enter.native="getweldseamData" placeholder="部件图号" size="mini"></el-input>
            </div>
            <div>
              焊缝编号
              <el-input style="width: 150px" v-model="queryVo.weldNos" clearable @keyup.enter.native="getweldseamData"
                placeholder="焊缝编号" size="mini"></el-input>
            </div>
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center;">
            <el-button size="mini" @click="getweldseamData">查询</el-button>
          </div>
        </div>
      </div>
      <VTable :isBorder="true" :columns="columns4" :handleRow="false" :Singlerow="false" ref="multipleTable4"
        :height="tableHeight4" isType="" :table-data="weldseamDataList">
      </VTable>
    </modals>
    <!-- 焊缝查看 -->
    <modals ref="CopyNumbermodal" modal_title="选择焊缝编号复制" :button_show="true" @save="copyclick"
      @cancellation="copychakanclose" top="4vh" modal_width="30%">
      <VTable :isBorder="true" :columns="WeldNumbercolumns" :handleRow="false" :Singlerow="false" ref="multipleTable5"
        :height="tableHeight4" isType="selection" :table-data="WeldNumberDataList" @selection-change="WeldNumberChange">
      </VTable>
    </modals>
    <!-- 零件拆分弹窗 -->
    <modals ref="lingjianmodal" modal_title="零件拆分" save_title="确 定" @cancellation="lingjiancancel" top="4vh"
      modal_width="40%" @save="lingjiansaveclick">
      <div style="position: relative;">
        <!-- <div style="position: absolute;top: -46px;left: 0;"> <el-button @click="addRow" type="primary" size="small">添加</el-button> </div> -->
        <VTable :isBorder="true" :columns="lingjancolumns" :height="tableHeight4" :table-data="lingjianList">
          <template slot="materialCode" slot-scope="{ row }">
            <el-input style="width: 96%" v-model="row.materialCode" clearable placeholder="请输入" size="mini"></el-input>
          </template>
          <template slot="action" slot-scope="{ row }">
            <el-button type="danger" size="mini" @click="deleteRow(row)">删除</el-button>
          </template>
        </VTable>
      </div>

    </modals>
    <!-- 零件拆分弹窗 -->
    <modals ref="lingjianmodal2" modal_title="输入零件拆分数量" save_title="确 定" @cancellation="lingjiancancel2" top="10vh"
      modal_width="40%" @save="lingjiansaveclick2">
      <div style="position: relative;">
        <div>最多可输入：{{ WeldNumberDataList.length }}</div>
        <div class="flex" style="padding: 30px 0;">
          <div>零件拆分数量：<span style="color: red;">*</span></div>
          <el-input style="width: 80%" v-model.number="SplitQuantity" clearable placeholder="请输入"
            size="mini"></el-input>
        </div>
      </div>

    </modals>
    <!-- 简图上传 -->
     <uploadfile ref="uploadfile"></uploadfile>
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import uploadfile from "./upload.vue";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "detail",
  components: {
    modals,
    VTable,uploadfile
  },

  data() {
    return {
      lingjancolumns: [{
        label: "零件编号",
        slot: "materialCode",
        align: "center",
      }
        // ,{
        //   label: "操作",
        //   width: "100",
        //   slot: "action",
        //   align: "center",
        // }
      ],
      lingjianList: [],
      copyitemdata: {}, //点击复制当前行数据
      WeldNumberDataList: [], //复制弹窗焊缝编号列表
      WeldNumberDataListids: [], //复制弹窗选中的焊缝编号列表
      // 焊缝查看搜索条件
      queryVo: {
        weldNos: '',
        momPartsDrawingNumber: '',
        momJobNumber: ''
      },
      materialSpecsList: [], //母材子材材质规格序号
      weldNoList: [], //探伤节点下拉框选择
      itemdata: {}, //右侧列表当前行数据
      handleRowClickdata: {},
      treedata: [],
      topLevelNodes: [],
      leftdata: "",
      defaultProps: {
        children: "children",
        label: "label",
      },
      tableData3data: {},
      tableData: [], //主列表数据
      tableData2: [], //焊接工序数据
      tableData3: [], //探伤工序数据
      tableData4: [], //探伤节点维护数据
      selectData1: [], //右侧列表选中数据
      selectData2: [],
      selectData3: [],
      weldseamDataList: [],
      columns1: [
        {
          label: "焊缝编号",
          width: '130',
          slot: "weldNo",
          align: "center",
        },
        {
          label: "焊缝内容",
          width: '180',
          slot: "weldContext",
          align: "center",
        },
        {
          label: "母材序号",
          width: '130',
          slot: "pseqNo",
          align: "center",
        },
        {
          label: "母材图号",
          width: '130',
          prop: "pdrawing",
          align: "center",
        },
        {
          label: "母材材质",
          prop: "pmrl",
          width: '130',
          align: "center",
        },
        {
          label: "母材规格",
          prop: "pspec",
          width: '130',
          align: "center",
        },

        {
          label: "子材序号",
          width: '130',
          slot: "sseqNo",
          align: "center",
        },
        {
          label: "子材图号",
          width: '130',
          prop: "sdrawing",
          align: "center",
        },
        {
          label: "子材材质",
          width: '130',
          prop: "smrl",
          align: "center",
        },
        {
          label: "子材规格",
          width: '130',
          prop: "sspec",
          align: "center",
        },
        {
          label: "坡口形式",
          width: '130',
          slot: "pkxs",
          align: "center",
        },
        {
          label: "长度",
          width: '130',
          slot: "momlength",
          align: "center",
        },
        {
          label: "焊接方法",
          slot: "weldMethod",
          width: '150',
          align: "center",
        },
      ],

      columns2: [
        {
          label: "焊缝编号",
          prop: "weldNo",
          align: "center",
        },
        {
          label: "焊缝内容",
          prop: "weldContext",
          align: "center",
        },
        {
          label: "热处理前探伤节点",
          width: '180',
          slot: "beforeHtDesc",
          align: "center",
        },
        {
          label: "第一次热处理后探伤节点",
          width: '180',
          slot: "afterHt1Desc",
          align: "center",
        },
        {
          label: "第二次热处理后探伤节点",
          width: '180',
          slot: "afterHt2Desc",
          align: "center",
        },
        {
          label: "第三次热处理后探伤节点",
          width: '180',
          slot: "afterHt3Desc",
          align: "center",
        },
        {
          label: "水压后探伤节点",
          width: '180',
          slot: "afterWpDesc",
          align: "center",
        },
      ],
      columns3: [
        {
          label: "运算符",
          slot: "operator",
          align: "center",
        },
        {
          label: "探伤方式",
          slot: "weldNo",
          align: "center",
        },
        {
          label: "比例",
          slot: "proportion",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: '100',
          align: "center",
        },
      ],
      columns4: [
        {
          label: "工号",
          prop: "momJobNumber",
          width: '120',
          align: "center",
        },
        {
          label: '部件图号',
          width: '120',
          prop: 'momPartsDrawingNumber',
          align: "center",
        },
        {
          label: "焊缝编号",
          width: '120',
          prop: "weldNo",
          align: "center",
        },
        {
          label: "焊缝内容",
          width: '180',
          prop: "weldContext",
          align: "center",
        },
        {
          label: "母材序号",
          width: '110',
          prop: "pseqNo",
          align: "center",
        },
        {
          label: "母材图号",
          width: '120',
          prop: "pdrawing",
          align: "center",
        },
        {
          label: "母材材质",
          prop: "pmrl",
          width: '110',
          align: "center",
        },
        {
          label: "母材规格",
          prop: "pspec",
          width: '110',
          align: "center",
        },

        {
          label: "子材序号",
          width: '110',
          prop: "sseqNo",
          align: "center",
        },
        {
          label: "子材图号",
          width: '120',
          prop: "sdrawing",
          align: "center",
        },
        {
          label: "子材材质",
          width: '110',
          prop: "smrl",
          align: "center",
        },
        {
          label: "子材规格",
          width: '110',
          prop: "sspec",
          align: "center",
        },
        {
          label: "坡口形式",
          width: '120',
          prop: "pkxs",
          align: "center",
        },
        {
          label: "长度",
          width: '110',
          prop: "momlength",
          align: "center",
        },
        {
          label: "焊接方法",
          prop: "weldMethod",
          width: '120',
          align: "center",
        },
      ],
      SplitQuantity: '', // 零件拆分数量
      WeldNumbercolumns: [
        {
          label: "焊缝编号",
          prop: "name",
          align: "center",
        },
      ],
      tableHeight: "",
      tableHeight2: "",
      tableHeight3: '',
      tableHeight4: ''
    };
  },
  computed: {},
  watch: {},
  mounted() {
    // 监听浏览器窗口变化，动态计算表格高度，
    window.onresize = () => {
      return (() => {
        this.tableHeight = window.innerHeight - 140 + "px";
        this.tableHeight2 = window.innerHeight - 250 + "px";
        this.tableHeight3 = window.innerHeight - 180 + "px";
        this.tableHeight4 = window.innerHeight - 200 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 140 + "px";
    this.tableHeight2 = window.innerHeight - 250 + "px";
    this.tableHeight3 = window.innerHeight - 180 + "px";
    this.tableHeight4 = window.innerHeight - 200 + "px";
  },
  methods: {
    // 修改备注
    remark_blur(row) { 
      this.$http.put("/api/dgmompt/dgmomgl/v1.0/teamplan_frm",
        {
          "dataChange": [
            {
              "ChangeType": "Modify",
              "ChangeInfo": {
                "DataId": row.id,//派工单详情ID
                "remark": row.remark//备注改变
              }
            }
          ]
        }).then((res) => {
          if (res.status == 200) {
            // row.isqcPointTypeitem = true;
            // this.$message({ type: "success", message: "操作成功!" });
          }
        });
    },
    // 控制点类型改变 /api/dgmompt/dgmomgl/v1.0/teamplan_frm   put方法
    qcPointTypechange(row) {
      this.$http.put("/api/dgmompt/dgmomgl/v1.0/teamplan_frm",
        {
          "dataChange": [
            {
              "ChangeType": "Modify",
              "ChangeInfo": {
                "DataId": row.id,//派工单详情ID
                "qcPointType": row.qcPointType//类型改变
              }
            }
          ]
        }).then((res) => {
          if (res.status == 200) {
            // row.isqcPointTypeitem = true;
            // this.$message({ type: "success", message: "操作成功!" });
          }
        });
    },
    // 零件拆分确定
    lingjiansaveclick() {
      if (this.lingjianList.length == 0) {
        this.$message.error('暂无可保存的数据！');
        return
      }
      for (let index = 0; index < this.lingjianList.length; index++) {
        const element = this.lingjianList[index];
        if (element.materialCode == '') {
          this.$message.error('请输入第' + (index + 1) + '行的零件编号！');
          return
        }
      }
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/splitComponent", {
        componentOrderId: this.leftdata.componentOrderId,
        materialCodes: this.lingjianList.map(item => item.materialCode)
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.$message({ type: "success", message: res.data.info || "拆分成功！" });
            this.lingjiancancel()
            setTimeout(() => {
              this.tableData = []
              this.leftdata = util.resetForm(this.leftdata)
              this.init(this.handleRowClickdata);
            }, 500);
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
    lingjiancancel() {
      this.lingjianList = []
      this.$refs.lingjianmodal.handchange(false)
    },
    // 零件拆分输入数量弹窗确定
    lingjiansaveclick2() {
      if (!this.SplitQuantity || this.SplitQuantity <= 1) {
        this.$message.error('拆分数量必须大于1！');
        return
      }
      if (this.SplitQuantity > this.WeldNumberDataList.length) {
        this.$message.error('拆分数量不能大于'+this.WeldNumberDataList.length);
        return
      }
      let datas = this.selectData1.map((item) => {
              return {
                id: item.id,
                // weldNo: item.weldNo,
                weldsNumber:this.SplitQuantity
              }
       })
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/weldSeamSplitting", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.$message({ type: "success", message: "工序拆分完成！", });
            this.lingjiancancel2()
            setTimeout(() => {
              this.get_dispatchOrder(1)
            }, 300);
          } else {
            this.$message({ type: "error", message: res.data.info || '工序拆分失败' });
          }
        }
      });

    },
    // 零件拆分输入数量弹窗关闭
    lingjiancancel2() {
      this.SplitQuantity = ''
      this.WeldNumberDataList = []
      this.$refs.lingjianmodal2.handchange(false)
    },

    // 复制弹窗确定点击事件
    copyclick() {
      if (!this.WeldNumberDataListids.length) {
        this.$message.error('请选择焊缝编号');
        return;
      }
      let weldNo = this.WeldNumberDataListids.map(item => item.name).join(',');
      this.copyitemdata.weldNo = weldNo;
      this.copychakanclose()
    },
    // 关闭复制弹窗
    copychakanclose() {
      this.WeldNumberDataList = [];
      this.$refs.CopyNumbermodal.handchange(false)
    },
    // 焊缝编号复制弹窗选中的数据
    WeldNumberChange(e) {
      this.WeldNumberDataListids = e;
    },
    // 点击加高复制
    copychange(row) {
      this.copyitemdata = row;
      let allList = this.tableData.flatMap(item => {
        if (!item.weldNo) return [];
        return item.weldNo.split(',').map(str => str.trim());
      });
      let uniqueList = [...new Set(allList)];
      let weldNoList = uniqueList.map(item => ({
        name: item
      }));
      this.WeldNumberDataList = weldNoList;
      this.$refs.CopyNumbermodal.handchange(true)
    },

    checkSelectSet(row, index) {
      //row 就是每行的数据
      //return : false/true  就是禁用/不禁用
      //hasWeld : true  是否有焊缝，weldNo：焊缝编号，momby7：是否已拆分0未拆分1已拆分
      // row.hasWeld && row.weldNo && 
      return true
      // if ((row.momby7 != 1 && !row.momby4)) {
      //   return true
      // } else {
      //   return false
      // }

    },
    // 核心过滤方法（一行正则搞定核心限制）
    filterNumber(val, row) {
      // 边界判断：空值直接返回（保留清空功能）
      if (val === '' || val === null || !row) {
        this.$set(row, 'momlength', '');
        return;
      }

      // 核心修复：允许首次输入小数点（. → 0.），并保留小数限制逻辑
      let newVal = val.toString().replace(/[^\d.]/g, ''); // 仅保留数字和小数点

      // 修复1：允许开头输入小数点，自动补0（如 .12 → 0.12）
      if (newVal === '.') {
        newVal = '0.';
      }
      // 修复2：只保留第一个小数点
      else if (newVal.indexOf('.') !== newVal.lastIndexOf('.')) {
        newVal = newVal.substring(0, newVal.lastIndexOf('.'));
      }
      // 修复3：小数点后最多2位（关键：只对小数点后超过2位的情况截断）
      if (newVal.includes('.')) {
        const [integerPart, decimalPart] = newVal.split('.');
        newVal = `${integerPart}.${decimalPart.substring(0, 2)}`;
      }

      // 响应式更新行数据（必须用$set，确保表格刷新）
      this.$set(row, 'momlength', newVal);
    },
    // 选择并且/或者的事件
    onOperatorChange(row, val) {
      row.operator = val;
      this.tableData4 = this.tableData4.slice();
    },
    // 选择子材序号的事件
    sseqNochange(row) {
      let item = this.materialSpecsList.find(item => item.seqNo == row.sseqNo);
      if (item) {
        row.sdrawing = item.drawing;
        row.smrl = item.mrl;
        row.sspec = item.spec || '-';
      }
    },
    // 选择母材序号的事件
    pseqNochange(row) {
      let item = this.materialSpecsList.find(item => item.seqNo == row.pseqNo);
      if (item) {
        row.pdrawing = item.drawing;
        row.pmrl = item.mrl;
        row.pspec = item.spec || '-';
      }
    },
    //  查询母材材质规格 api/dgmompt/dgmomgl/v1.0/outSourcing/os/query/weld/mrlSpec/{partsOrderId}   get方法   参数：部件订单ID
    get_material_specs() {
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/outSourcing/os/query/weld/mrlSpec/" + this.handleRowClickdata.id).then((res) => {
        if (res.status == 200) {
          let uniqueArr = res.data.filter((item, index, arr) => {
            const isValidSeq = item.seqNo || item.seqNo === 0;
            if (!isValidSeq) return false;
            return arr.findIndex(i => i.seqNo === item.seqNo) === index;
          });
          this.materialSpecsList = uniqueArr || [];
        } else {
          this.materialSpecsList = [];
        }
      });
    },
    // 查询焊缝查看数据
    getweldseamData() {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/outSourcing/os/query/WeldModelingConfig104WithParts", this.queryVo).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.weldseamDataList = res.data || []
        } else {
          this.$message.error(res.statusText || '查询失败' + res.status)
        }
      });
    },
    // 关闭焊缝查看弹出
    hanfengchakanclose() {
      this.weldseamDataList = []
      this.queryVo = util.resetForm(this.queryVo)
      this.$refs.hanfengchakan.handchange(false)
    },
    // 提交前校验
    /**
   * 校验选中数据，并返回合规的数组
   * @returns { valid: boolean, type: 'weld' | 'noWeld', list: any[] }
   */
    getValidSelectedList() {
      const list = this.selectData1 || []
      // 1. 分组（严格区分）
      const hasWeldList = list.filter(item => {
        return item.weldNo != null && item.weldNo.trim() !== ''
      })

      const noWeldList = list.filter(item => {
        return !item.weldNo || item.weldNo.trim() === ''
      })

      // 2. 混合校验
      if (hasWeldList.length > 0 && noWeldList.length > 0) {
        this.$message.error('有焊缝编号和无焊缝编号不能同时选择！')
        return {
          valid: false,
          type: null,
          list: []
        }
      }

      // 3. 无焊缝编号 → 只能 1 条
      if (noWeldList.length > 1) {
        this.$message.error('无焊缝编号只能选择一条！')
        return {
          valid: false,
          type: 'noWeld',
          list: []
        }
      }

      // 4. 有焊缝编号
      if (hasWeldList.length > 0) {
        return {
          valid: true,
          type: 'weld',
          list: hasWeldList
        }
      }

      // 5. 无焊缝编号（合法）
      return {
        valid: true,
        type: 'noWeld',
        list: noWeldList
      }
    },
    // 1焊缝查看 2部件完成维护 3工序拆分 4零件维护完成 5零件拆分 6简图上传 7撤回零件拆分
    Maintenancecompleted(e) {
      if (e == 1) {
        this.queryVo.momJobNumber = this.handleRowClickdata.momJobNumber,
          this.queryVo.momPartsDrawingNumber = this.handleRowClickdata.momPartsDrawingNumber,
          this.$refs.hanfengchakan.handchange(true)
        setTimeout(() => {
          this.getweldseamData()
        }, 100);
      } else if (e == 2) {
        this.$confirm("该操作会生成整个部件的探伤任务,是否确认提交?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
          let loadingInstance = this.$Loading.service();
          // let datas = {
          //   "dataChange": [
          //     { "ChangeType": "Modify", "ChangeInfo": { "DataId": this.handleRowClickdata.id, "finishWeldTs": "1" } }
          //   ]
          // }
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/synchronizedWeldModel/104/" + this.handleRowClickdata.id, {}).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status != 500 && res.status != 404) {
              this.$message({
                type: "success",
                message: "维护完成！",
              });
              this.cancellation(1)
              setTimeout(() => {
                this.$emit('Maintenancecompleted')
              }, 500);
            }
          });
        }).catch(() => { });
      } else if (e == 3) {
        const { valid, type, list } = this.getValidSelectedList()
        // 校验不通过
        if (!valid) return
        let allList = this.tableData.flatMap(item => {
            if (!item.weldNo) return [];
            return item.weldNo.split(',').map(str => str.trim());
          });
          let uniqueList = [...new Set(allList)];
          let weldNoList = uniqueList.map(item => ({
            name: item
          }));
        for (let index = 0; index < this.selectData1.length; index++) {
          const item = this.selectData1[index];
          if(item.momby7 == 1 || item.momby4){
            this.$message.error('已拆分的工序不能拆分！');
            return
          }
        }
        // type 有焊缝编号  noWeld 无焊缝编号
        if (type == 'weld') {
          this.selectData1.forEach(item => {
            item.weldNonew = item.weldNo ? item.weldNo.split(',') : [];
          })
          for(let item of this.selectData1){
            if(item.weldNonew.length <= 1){
              this.$message.error('一条焊缝的不允许拆分！');
              return
            }
          }
          this.$confirm("确定将勾选中的数据工序拆分吗？", "温馨提示", {
            confirmButtonText: "确定",
            cancelButtonText: "取消",
            type: "warning",
          }).then(() => {
            let datas = this.selectData1.map((item) => {
              return {
                id: item.id,
                weldNo: item.weldNo
              }
            })
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/weldSeamSplitting", datas).then((res) => {
              this.$nextTick(() => { loadingInstance.close(); });
              if (res.status == 200) {
                if (res.data.status == 200) {
                  this.$message({ type: "success", message: "工序拆分完成！", });
                  setTimeout(() => {
                    this.get_dispatchOrder(1)
                  }, 300);
                } else {
                  this.$message({ type: "error", message: res.data.info || '工序拆分失败' });
                }
              }
            });
          }).catch(() => { });
        } else {
          if (weldNoList.length == 0) {
            this.$message.error('请先维护焊缝编号！');
            return
          }
           if(weldNoList.length <=1){
            this.$message.error('一条焊缝不允许拆分！');
            return
          }
          this.WeldNumberDataList = weldNoList;
          this.$refs.lingjianmodal2.handchange(true)
        }

      } else if (e == 4) {
        // this.setFinishStatus();return
        this.$confirm(`请确认零件图号[${this.leftdata.label}]，是否完成探伤维护?`, "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
          let loadingInstance = this.$Loading.service();
          let datas = {
            //  {"dataChange":[{"ChangeType":"Modify","ChangeInfo":{"DataId":"分批订单ID","finishDetection":"1"}}]}
            "dataChange": [
              { "ChangeType": "Modify", "ChangeInfo": { "DataId": this.leftdata.batchComponentOrderId, "finishDetection": "1" } }
            ]
          }
          this.$http.put("/api/dgmompt/dgmomgl/v1.0/dgmomglljfpdd_frm", datas).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status != 500) {
              this.setFinishStatus()
              this.$message({
                type: "success",
                message: "维护完成！",
              });
              this.get_dispatchOrder()
            }
          });
        }).catch(() => { });
      } else if(e==5){
        // 1. 先给每条数据生成数组
        this.tableData.forEach(item => {
          if (item.weldNo) {
            item.weldNoarr = item.weldNo.split(',')
          } else {
            item.weldNoarr = [] // 防止为空报错
          }
        })
        // 2. 筛选出 weldNoarr 长度 > 1 的数据
        const canSplitList = this.tableData.filter(item => {
          return item.weldNoarr && item.weldNoarr.length > 1
        })
        // 3. 判断有没有可拆分的数据
        if (canSplitList.length === 0) {
          this.$message.error('没有可以拆分的数据')
          return
        }
        // 👇 下面写你后续的逻辑（比如对 canSplitList 做处理）
        this.lingjianList = canSplitList[0].weldNoarr.map((item, index) => {
          return {
            materialCode: '',
          }
        })
        this.$refs.lingjianmodal.handchange(true)
      }else if (e == 6) {
        this.$refs.uploadfile.init(this.handleRowClickdata)
      }else if (e == 7) { 
        this.$confirm("确定要将零件撤回吗？", "温馨提示", {
            confirmButtonText: "确定",
            cancelButtonText: "取消",
            type: "warning",
          }).then(() => {
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/revokeComponentSplit", {
              "componentOrderId": this.leftdata.componentOrderId,
            }).then((res) => {
              this.$nextTick(() => { loadingInstance.close(); });
              if (res.status == 200) {
                if (res.data.status == 200) {
                  this.$message({ type: "success", message: "零件撤回完成！", });
                  setTimeout(() => {
                    this.tableData=[]
                    this.leftdata={}
                    this.get_partsDispatchOrder()
                  }, 300);
                } else {
                  this.$message({ type: "error", message: res.data.info || '零件撤回失败' });
                }
              }
            });
          }).catch(() => { });
      }else if(e==8){
        for (let index = 0; index < this.selectData1.length; index++) {
          const item = this.selectData1[index];
          if(item.momby7 != 1 && !item.momby4){
            this.$message.error('未拆分过的数据不允许撤回！');
            return
          }
        }
         let datas = this.selectData1.map((item) => item.id)
         this.$confirm("确定将勾选中的数据撤回拆分吗？", "温馨提示", {
            confirmButtonText: "确定",
            cancelButtonText: "取消",
            type: "warning",
          }).then(() => {
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/revokeWeldSeamSplitting", {orderIds:datas.join(',')}).then((res) => {
              this.$nextTick(() => { loadingInstance.close(); });
              if (res.status == 200) {
                if (res.data.status == 200) {
                  this.$message({ type: "success", message: "工序撤回拆分成功！", });
                  setTimeout(() => {
                    this.get_dispatchOrder(1)
                  }, 300);
                } else {
                  this.$message({ type: "error", message: res.data.info || '工序撤回失败' });
                }
              }
            });
          }).catch(() => { });
      }
    },
    // 探伤操作列表事件
    tableData3change(row, name) {
      row.name = name
      this.tableData3data = row
      this.$refs.tsjd.handchange(true)
      this.get_weldNoList()
      // 根据 name 的值判断解析哪个字段
      // name 可以为 'beforeHtDesc', 'afterHt1Desc', 'afterHt2Desc', 'afterHt3Desc', 'afterWpDesc'
      // 格式示例： '30%RT+70%UT' 或 '100%RT'
      this.tableData4 = [];
      let targetField = null;
      if (row && row.name) {
        switch (row.name) {
          case 'beforeHtDesc':
            targetField = row.beforeHtDesc;
            break;
          case 'afterHt1Desc':
            targetField = row.afterHt1Desc;
            break;
          case 'afterHt2Desc':
            targetField = row.afterHt2Desc;
            break;
          case 'afterHt3Desc':
            targetField = row.afterHt3Desc;
            break;
          case 'afterWpDesc':
            targetField = row.afterWpDesc;
            break;
          default:
            targetField = '';
        }
      }
      if (targetField) {
        // 使用正则表达式匹配：数字%方法名+或-，同时捕获运算符
        // const regex = /(\d+)%([^+-]+)([+-]|$)/g;
        // 匹配 数字% + 任意非&|字符 + &|符号/字符串结束
        const regex = /(\d+)%([^&|]+)([&|]|$)/g;
        let match;
        let idx = 0;
        let lastOperator = null; // 保存前一个元素的运算符

        while ((match = regex.exec(targetField)) !== null) {
          const proportion = parseInt(match[1]);
          const methodName = match[2].trim();
          const operator = match[3]; // 可能是 '+', '-' 或 ''（当前元素后面的运算符）
          // 通过weldNoList反查momTsMethod（节点）和探伤方式
          let weldNo = '';
          let methodObj = this.weldNoList.find(item => item.momTsMethod === methodName);
          if (methodObj) {
            weldNo = methodObj.momTsMethod;
          }
          // 第一个元素（idx === 0）不需要operator，从第二个元素开始才设置operator
          const item = {
            id: idx + 1,
            weldNo: weldNo,
            proportion: proportion,
            // remark:item.remark
          };
          // 使用前一个元素的运算符（lastOperator）赋给当前元素
          if (idx > 0 && lastOperator) {
            item.operator = lastOperator;
          }
          let operatortext = operator == '|' ? '-' : '+';
          this.tableData4.push(item);
          // 保存当前元素的运算符，供下一个元素使用
          lastOperator = operatortext || null;
          idx++;
        }
      }
    },
    // 新增探伤节点
    tsjdchange() {
      this.tableData4.push({
        weldNo: '',
        proportion: '',
        operator: ''
      })
    },
    // 探伤节点弹窗操作事件
    tableData4change(row, type) {
      if (type == 1) {
        this.tableData4.push(row)
      } else if (type == 2) {
        this.tableData4.splice(this.tableData4.indexOf(row), 1);
      }
    },
    handleNodeExpand(data) {
      // console.log('展开节点数据:', data);
    },
    handleNodeCollapse(data) {
      // console.log('节点折叠:', data);
    },
    // 获取探伤方式数据
    get_weldNoList() {
      let datas = { datalist: [], IsUsePagination: false };
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmtsmethodz_frm/extension/filter", this.$axiosdata(datas)).then((res) => {
        if (res.status == 200) {
          res.data.returnValue.result.sort((a, b) => a.momTsMethod.localeCompare(b.momTsMethod))
          this.weldNoList = res.data.returnValue.result || [];
        }
      });
    },
    // 查询焊缝  探伤弹窗数据
    get_weldConfig104(item) {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/outSourcing/os/query/weldConfig104", {
        dispatchOrderId: item.id, //派工单ID
        weldModelConfigIds: item.weldModelConfigIds,
        partsOrderId: this.handleRowClickdata.id, //处理行ID
        hasTs: item.hasTs,
        weldNos: item.weldNo
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data && res.data.length > 0) {
            res.data.forEach(item => { item.ids = util.generateuuid(); });
            // 根据weldNo字符串里面的第一个数字进行排序
            const sortAscList = [...res.data].sort((a, b) => {
              // 提取weldNo中第一个数字并转Number
              const getFirstNum = (str) => {
                // 1. 容错：如果str不是字符串/为null/undefined，直接转空字符串处理
                const validStr = String(str ?? '');
                // 2. 匹配数字：无匹配则返回空数组，避免取[0]报错
                const matchRes = validStr.match(/\d+/) || [];
                // 3. 有匹配则转数字，无匹配返回默认值0（可改null/''）
                return matchRes[0] ? Number(matchRes[0]) : 0;
              };
              const numA = getFirstNum(a.weldNo);
              const numB = getFirstNum(b.weldNo);
              return numA - numB; // 升序（numB - numA 则为降序）
            });
            if (item.hasWeld) {
              sortAscList.forEach(item => {
                item.pkxs = item.pkxs || 'V'; //坡口形式默认V
                item.weldMethod = (item.weldMethod && item.weldMethod.indexOf('-Fe') > -1) //焊接方法去除-Fe获取-Fe前的字符串
                  ? item.weldMethod.substring(0, item.weldMethod.indexOf('-Fe'))
                  : item.weldMethod;
              });
              this.tableData2 = sortAscList || [];
            } else {
              this.tableData3 = sortAscList || [];
            }
          }
        } else {
          if (item.hasWeld) {
            this.tableData2 = sortAscList || [];
          } else {
            this.tableData3 = sortAscList || [];
            this.$refs.multipleTable2.$refs.multipleTable.doLayout();
          }
        }
      });
    },
    // 点击焊缝编号打开弹窗
    weldNochange(item) {
      this.itemdata = item
      if (item.hasWeld) {
        this.$refs.hanjie.handchange(true);
      }
      if (item.hasTs) {
        this.$refs.tanshang.handchange(true);
      }
      setTimeout(() => {
        this.get_weldConfig104(item)
      }, 100);
    },
    // 焊接工序 1新增 2复制 3删除
    hanjiechange(e) {
      if (e == 1) {
        this.tableData2.push({
          ids: util.generateuuid(),
          weldNo: '',
          weldContext: '',
          pdrawing: '',
          partsOrderId: this.handleRowClickdata.id,
          pseqNo: '',
          pmrl: '',
          pspec: '',
          sdrawing: '',
          sseqNo: '',
          smrl: '',
          sspec: '',
          pkxs: 'V',
          weldMethod: ''
        });

      } else if (e == 2) {
        let data = JSON.parse(JSON.stringify(this.selectData2[0]))
        data.ids = util.generateuuid();
        data.id = ''
        data.weldNo = ''
        this.tableData2.push(data)
        // this.$refs.multipleTable1.$refs.multipleTable.clearSelection()
      } else if (e == 3) {
        this.$confirm("此操作删除探伤比例配置，是否确认删除？", "提示",
          {
            confirmButtonText: "确定",
            cancelButtonText: "取消",
            type: "warning",
          }
        ).then(() => {
          // 获取要删除的所有ID
          const deleteIds = this.selectData2.map(item => item.ids);
          // 过滤数组：只保留不在删除列表里的项
          this.tableData2 = this.tableData2.filter(item => !deleteIds.includes(item.ids));
        }).catch(() => { });
      }

    },
    // 探伤工序 新增 复制 删除
    tanshangchange(e) {
      this.$confirm("此操作删除探伤比例配置，是否确认删除？", "提示",
        {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }
      ).then(() => {
        this.selectData3.forEach(item => {
          this.tableData3.forEach((item2, index) => {
            if (item.id == item2.id) {
              this.tableData3.splice(index, 1)
            }
          })
        })
      }).catch(() => { });
    },
    // 焊接工序  探伤工序保存接口
    saveweldConfig104(datas, type) {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/outSourcing/os/save/weldConfig104", {
        componentDrawingNumber: this.leftdata.componentDrawingNumber, //组件图号
        materialCode: this.leftdata.materialCode, //组件材质
        dispatchOrderId: this.itemdata.id, //派工单ID
        caftFileNos: this.leftdata.craftFileNumbers, //caft文件号
        weldModelingConfigs: datas, //104焊缝配置ids
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status != 500) {
          this.$message({ type: 'success', message: '保存成功！' });
          let weldNoArrar = this.tableData3.map((item) => { return item.weldNo })
          this.tableData.forEach((item) => {
            if (item.id == this.itemdata.id) {
              item.weldNo = weldNoArrar.join(',')
            }
          })

          this.cancellation(type - 1)
          this.get_dispatchOrder();
        }
      });
    },
    // 1保存 2单卡提交 3焊接工序 4探伤工序 5探伤节点维护
    saveclick(e) {
      if (e == 1) {
        if (this.treedata.length == 0) {
          this.$message({ type: "error", message: "暂无可保存的数据！" }); return
        }
      } else if (e == 2) {
        if (this.tableData.length == 0) {
          this.$message({ type: "error", message: "暂无可提交的数据！" }); return
        }
      } else if (e == 3) {
        if (this.tableData2.length == 0) {
          this.$message({ type: "error", message: "暂无可保存的数据！" }); return
        }
        for (let index = 0; index < this.tableData2.length; index++) {
          // 除了坡口形式，焊接方法外，其余字段都必填
          const requiredFields = [
            { key: 'weldNo', label: '焊缝编号' },
            { key: 'weldContext', label: '焊缝内容' },
            // { key: 'pdrawing', label: '母材图号' },
            { key: 'pseqNo', label: '母材序号' },
            // { key: 'pmrl', label: '母材材质' },
            // { key: 'pspec', label: '母材规格' },
            // { key: 'sdrawing', label: '子材图号' },
            { key: 'sseqNo', label: '子材序号' },
            // { key: 'smrl', label: '子材材质' },
            // { key: 'sspec', label: '子材规格' }
          ];
          for (let rowIndex = 0; rowIndex < this.tableData2.length; rowIndex++) {
            const row = this.tableData2[rowIndex];
            for (let f = 0; f < requiredFields.length; f++) {
              const field = requiredFields[f];
              if (row[field.key] === undefined || row[field.key] === null || row[field.key] === '') {
                this.$message({
                  type: "error",
                  message: `请维护第${rowIndex + 1}行的${field.label}`
                });
                return;
              }
            }
          }
        }
        this.saveweldConfig104(this.tableData2, e)
      } else if (e == 4) {
        if (this.tableData3.length == 0) {
          this.$message({ type: "error", message: "暂无可保存的数据！" }); return
        }
        this.saveweldConfig104(this.tableData3, e)
      } else if (e == 5) {
        for (let index = 0; index < this.tableData4.length; index++) {
          const item = this.tableData4[index];
          if (!item.weldNo) {
            this.$message({ type: "error", message: "请选择第" + (index + 1) + "行的探伤节点" }); return
          }
          if (!item.proportion) {
            this.$message({ type: "error", message: "请选择第" + (index + 1) + "行的比例" }); return
          }
        }
        let beforeHtDesc = ''
        // 拼接时符号加在前面，第一个数据除外
        this.tableData4.forEach((item, idx) => {
          let symbol = '&';
          if (item.operator === '-') {
            symbol = '|';
          }
          let desc = '';
          this.weldNoList.forEach(item1 => {
            if (item1.momTsMethod == item.weldNo) {
              desc = item.proportion + '%' + item1.momTsMethod;
            }
          });
          // 除第一个元素外，拼接时符号加在前面
          if (idx != 0) {
            desc = symbol + desc;
          }
          beforeHtDesc += desc;
          // 仍然为该行赋当前 desc
          item.beforeHtDesc2 = desc;
          item.beforeHtDesc = desc;
        });
        // 如果tableData3data里的name字段与表字段相同则赋值
        if (this.tableData3data && this.tableData3data.name) {
          const fieldName = this.tableData3data.name;
          // 只处理支持的字段
          const validFields = ["beforeHtDesc", "afterHt1Desc", "afterHt2Desc", "afterHt3Desc", "afterWpDesc"];
          if (validFields.includes(fieldName)) {
            this.tableData3data[fieldName] = beforeHtDesc;
          }
        }

        this.cancellation(4)
      }
    },
    // 右侧列表获取选中的
    handleSelectionChange(e) {
      this.selectData1 = e;
    },
    // 获取选中的ids
    handleSelectionChange2(e) {
      this.selectData2 = e;
    },
    handleSelectionChange3(e) {
      this.selectData3 = e;
    },

    // 初始化
    init(datas) {
      this.$refs.modal.handchange(true);
      this.handleRowClickdata = { ...datas };
      setTimeout(() => {
        this.get_material_specs(); // 查询母材子材材质规格序号
        this.get_partsDispatchOrder();
      }, 100);
    },
    // 初始化左侧树递归为每一层新增id字段（uuid）
    addUuidToTree(data) {
      if (!data) return;
      // 兼容data为数组或对象
      if (Array.isArray(data)) {
        data.forEach((item) => this.addUuidToTree(item));
      } else if (typeof data === "object") {
        // 生成uuid
        data.id = util.generateuuid();

        // ==================================
        // 🔥 在这里加一行：默认值设为 0，干掉 null
        // ==================================
        data.finishDetection = data.finishDetection ?? 0;

        if (data.children && Array.isArray(data.children)) {
          this.addUuidToTree(data.children);
        }
      }
    },
    //   获取左侧树形数据
    get_partsDispatchOrder() {
      let loadingInstance = this.$Loading.service();
      this.$http.post(
        "/api/dgmompt/dgmomgl/v1.0/outSourcing/os/query/weld/partsDispatchOrder",
        { partsOrderId: this.handleRowClickdata.id }
      ).then((res) => {
        this.$nextTick(() => {
          loadingInstance.close();
        });
        if (res.status == 200) {
          if (res.data) {
            let datalist = [res.data];
            this.addUuidToTree(datalist);
            this.treedata = datalist;
           setTimeout(() => {
              if (this.treedata && this.treedata.length > 0) {
              // 拿到第一个一级节点
              const firstTopNode = this.treedata[0];

              // 如果它有子节点，就把【第一个二级节点】加入默认展开
              if (firstTopNode.children && firstTopNode.children.length > 0) {
                this.topLevelNodes = [firstTopNode.children[0].id];
              }
            }
           }, 100);
          } else {
            this.treedata = [];
          }
        }
      });
    },
    // 1. 优化版：判断节点是否为倒数第二级（性能+兼容性拉满）
    judgePenultimateLevel(nodeData) {
      if (!nodeData) return false;
      // 快速判定：当前节点无子节点 → 不是倒数第二级（提前终止逻辑）
      const children = nodeData.children;
      if (!Array.isArray(children) || children.length === 0) return false;
      // 逻辑反转：只要有一个子节点有children，就不是倒数第二级
      const hasNonLeafChild = children.some((child) => {
        // 子节点空值防护 + 快速判定子节点是否为非叶子节点
        return (
          child && Array.isArray(child.children) && child.children.length > 0
        );
      });
      // 无「非叶子子节点」= 所有子节点都是叶子节点 → 是倒数第二级
      return !hasNonLeafChild;
    },
    // 根据左侧查询右侧数据
    get_dispatchOrder(e) {
      let loadingInstance = this.$Loading.service();
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/outSourcing/os/query/weld/dispatchOrder/" + this.leftdata.batchComponentOrderId).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data) {
            res.data.forEach((item) => {
              // 判断不是探伤 且 工序名称包含 装 点 焊的设置为焊缝
              const hasProcess = ['装', '点', '焊'].some(key => item.processContent?.includes(key));
              if (!item.hasTs && hasProcess) {
                item.hasWeld = 1
              }
              // 判断是否有控制点
              item.isqcPointTypeitem = item.qcPointType != 9 ? true : false;
            });
            // 遍历 tableData 列表，更新所有 hasWeld == 1 的数据
            if (Array.isArray(this.tableData) && Array.isArray(res.data)) {
              this.tableData.forEach((tableItem, tableIdx) => {
                if (tableItem.momby4) {
                  tableItem.processSerialNumber = tableItem.processSerialNumber + '-' + tableItem.momby4;
                }
                if (tableItem.hasWeld == 1 && tableItem.id) {
                  const updateIndex = res.data.findIndex(item => item.id === tableItem.id);
                  if (updateIndex !== -1) {
                    // 保持响应式更新数据
                    this.$set(this.tableData, tableIdx, Object.assign({}, res.data[updateIndex]));
                  }
                }
              });
            }
            const found = this.tableData.find(item => item.id === (this.itemdata && this.itemdata.id));
            if (found) {
              // 如果 found 存在，处理其下方满足条件的子项
              if (Array.isArray(this.tableData)) {
                const foundIndex = this.tableData.findIndex(item => item.id === (this.itemdata && this.itemdata.id));
                if (foundIndex !== -1) {
                  // 向上找数据 直到 hasTs === true 为止，期间 hasWeld === true && row.weldNo 的都 push
                  let prevWeldNo = [];
                  for (let i = foundIndex - 1; i >= 0; i--) {
                    const prevRow = this.tableData[i];
                    if (prevRow && prevRow.hasTs === true) {
                      break;
                    }
                    if (prevRow && prevRow.hasWeld === true && prevRow.weldNo) {
                      prevWeldNo.push(prevRow.weldNo);
                    }
                  }

                  // 向下找数据
                  let nextWeldNo = [];
                  // 往下找的逻辑也跟往上找的一样
                  for (let i = foundIndex + 1; i < this.tableData.length; i++) {
                    const nextRow = this.tableData[i];
                    if (nextRow && nextRow.hasTs === true) {
                      break;
                    }
                    if (nextRow && nextRow.hasWeld === true && nextRow.weldNo) {
                      nextWeldNo.push(nextRow.weldNo);
                    }
                  }
                  prevWeldNo.push(found.weldNo); // 把found的weldNo也添加到prevWeldNo中
                  // 汇总 去重
                  let weldNoMerge = prevWeldNo.concat(nextWeldNo).filter(Boolean); // 合并
                  weldNoMerge = Array.from(new Set(weldNoMerge)); // 去重
                  // 合成一个字符串数组
                  let weldNoMergeArr = weldNoMerge.join(',').split(',').map(str => str.trim()).filter(Boolean);
                  weldNoMergeArr = Array.from(new Set(weldNoMergeArr)); // 再去重

                  const sortAscList = [...weldNoMergeArr].sort((a, b) => {
                    // 提取weldNo中第一个数字并转Number
                    const getFirstNum = (str) => {
                      // 1. 容错：如果str不是字符串/为null/undefined，直接转空字符串处理
                      const validStr = String(str ?? '');
                      // 2. 匹配数字：无匹配则返回空数组，避免取[0]报错
                      const matchRes = validStr.match(/\d+/) || [];
                      // 3. 有匹配则转数字，无匹配返回默认值0（可改null/''）
                      return matchRes[0] ? Number(matchRes[0]) : 0;
                    };
                    const numA = getFirstNum(a);
                    const numB = getFirstNum(b);
                    return numA - numB; // 升序（numB - numA 则为降序）
                  });
                  let weldNoMergeStr = sortAscList.join(',');
                  // 找到 found 后，遍历其后面的数据
                  for (let i = foundIndex + 1; i < this.tableData.length; i++) {
                    const row = this.tableData[i];
                    // 有 row.hasWeld === true && row.weldNo 没有值的不做处理
                    if (row && row.hasWeld === true && !row.weldNo) {
                      break;
                    }
                    if (row && row.hasTs === true && !row.weldNo) {
                      row.weldNo = weldNoMergeStr || found.weldNo;
                    }
                  }
                  // 去重
                  // let uniqueArray = Array.from(new Set(datas.map(item => item.id)));
                }
              }
            }
          }
          if (!this.itemdata.id || e == 1) {
            this.tableData = res.data || [];
          }
          setTimeout(() => {
            this.$refs.multipleTable.doLayout();
          }, 300);
        } else {
          this.tableData = [];
        }
      });
    },
    // 树节点自定义渲染
    renderTreeNode(h, { node, data }) {
      // 1、2级：正常显示文字（修复不显示问题）
      if (node.level !== 3) {
        // 关键：必须用 h() 创建文本节点，不能直接 return 字符串
        return h('span', node.label);
      }
      // 3级：文字 + 状态 Tag
      return h('div', { style: { display: 'inline-block', marginLeft: '1px' } }, [
        // 节点文字
        h('span', node.label),
        // 状态标签
        h('el-tag', {
          style: { marginLeft: '1px' },
          props: {
            size: 'mini',
            type: data.finishDetection == '1' ? 'success' : 'info'
          }
        }, data.finishDetection == '1' ? '已完成' : '未完成')
      ]);
    },
    setFinishStatus() {
      const targetId = this.leftdata?.batchComponentOrderId;
      if (!targetId) return;
      const updateTree = (list, level = 1) => {
        list.forEach(item => {
          if (level === 3) {
            if (item.batchComponentOrderId === targetId) {
              item.finishDetection = '1';
            }
          }
          if (item.children) {
            updateTree(item.children, level + 1);
          }
        });
      };

      updateTree(this.treedata);
      this.$forceUpdate();
    },
    // 树形点击事件
    handleNodeClick(nodeData, node) {
      nodeData.level = node.level;
      this.itemdata = {}
      this.leftdata = nodeData;
      this.$nextTick(() => {
        const isLeafNode = !nodeData.children || nodeData.children.length === 0;
        const isPenultimateLevel = this.judgePenultimateLevel(nodeData);
        if (isPenultimateLevel) {
          const { id, children, confirmation } = nodeData;
          this.currentTreeKey = id;
          this.$refs.tree.setCurrentKey(id);
          this.leftdata = nodeData;
          this.get_dispatchOrder()
          // console.log("点击的树形数据（倒数第二级）", nodeData);
        } else if (isLeafNode) {
          const parentData = node?.parent?.data || null;
          if (!parentData) return;
          this.$refs.tree.setCurrentKey("");
          this.currentTreeKey = nodeData.id;
          this.$refs.tree.setCurrentKey(nodeData.id);
          parentData.level = 4;
          this.leftdata = parentData;
          this.get_dispatchOrder()
          // console.log("最后一级", parentData);
        }
      });
    },
    // 探伤节点设置行样式
    setRowClassName({ row, rowIndex }) {
      if (rowIndex > 0 && (row && row.operator != '-')) {
        return 'target-row';
      }
      return '';
    },
    //  表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },

    // 查看弹窗弹窗取消
    cancellation(e) {
      if (e == 1) {
        this.$refs.modal.handchange(false);
        this.treedata = [];
        this.tableData = [];
        this.leftdata = {}
      } else if (e == 2) {
        this.tableData2 = []
        this.$refs.hanjie.handchange(false);
      } else if (e == 3) {
        this.tableData3 = []
        this.$refs.tanshang.handchange(false);
      } else {
        this.tableData4 = []
        this.$refs.tsjd.handchange(false);
      }
    },
  },
};
</script>
<style scoped lang="scss">
/* 穿透 Element 样式，给目标行的单元格加底部内边距 */
::v-deep .el-table .target-row>td {
  padding-top: 15px !important;
  padding-bottom: 15px !important;
  border-top: 1px dashed #5a5656;
  // border-bottom: 1px dashed #5a5656;
}

/* 关键：使用::v-deep 穿透scoped */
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

::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 10px 15px;
}

::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 10px 15px;
}

.header_view {
  flex-wrap: wrap;
  /* width: 99%; */
  margin: auto;
  padding-top: 10px;
  padding-bottom: 0;
}

.header_view>div>span {
  font-weight: 600;
}

.header_view>div {
  margin-right: 20px;
  margin-bottom: 15px;
}
</style>
