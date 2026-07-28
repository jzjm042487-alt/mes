<template>
  <div>
    <!-- 搜索栏-->
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
      style="position: relative"
    >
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
      <!-- 切换 -->
      <div class="tabview">
        <el-tabs v-model="activeName" @tab-click="handleClick">
          <el-tab-pane label="发放" name="0"></el-tab-pane>
          <el-tab-pane label="归还/更换" name="1"></el-tab-pane>
        </el-tabs>
      </div>
      <div>
        <div v-if="activeName == '0'">
          <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
            <div class="flex header_view" style="padding-top: 0">
              <div>
                单据编号
                <el-input
                  style="width: 140px"
                  v-model="queryVo.codeNumber"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="单据编号"
                  size="mini"
                ></el-input>
              </div>
              <div>
                名称
                <el-input
                  style="width: 140px"
                  v-model="queryVo.mommaterialName"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="名称"
                  size="mini"
                ></el-input>
              </div>
              <div>
                物料编码/图号
                <el-input
                  style="width: 140px"
                  v-model="queryVo.mommaterialCode"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="物料编码/图号"
                  size="mini"
                ></el-input>
              </div>
              <div>
                单据状态：
                <el-select
                  style="width: 140px"
                  v-model="queryVo.docStatus"
                  @change="loadData(1)"
                  clearable
                  size="mini"
                  placeholder="单据状态"
                >
                  <el-option label="待发放" value="0"></el-option>
                  <!-- <el-option label="部分发放" value="1"></el-option> -->
                  <el-option label="已发放" value="2"></el-option>
                </el-select>
              </div>
               <div>
                借用状态：
                <el-select
                  style="width: 140px"
                  v-model="queryVo.momBorrowingStatus"
                  @change="loadData(1)"
                  clearable
                  size="mini"
                  placeholder="借用状态"
                >
                  <el-option label="临借" value="2"></el-option>
                  <el-option label="长借" value="1"></el-option>
                  <el-option label="续借" value="3"></el-option>
                </el-select>
              </div>
              <div>
                申请人
                <el-input
                  style="width: 140px"
                  v-model="queryVo.momApplicant"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="申请人"
                  size="mini"
                ></el-input>
              </div>
              <div>
                作业组
                <el-input
                  style="width: 140px"
                  v-model="queryVo.teamGroup"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="作业组"
                  size="mini"
                ></el-input>
              </div>
              <div>
                物料类型
                <el-select
                  style="width: 140px"
                  v-model="queryVo.momMaterialType"
                  @change="loadData(1)"
                  clearable
                  size="mini"
                  placeholder="物料类型"
                >
                  <el-option label="工具" value="工具"></el-option>
                  <el-option label="工装" value="工装"></el-option>
                  <el-option label="劳保" value="劳保"></el-option>
                </el-select>
                <!-- <el-input style="width: 140px" v-model="queryVo.momMaterialType" clearable
                                        @keyup.enter.native="loadData(1)" placeholder="物料类型" size="mini"></el-input> -->
              </div>
              <div>
                申请日期：
                <el-date-picker size="mini"
                  @change="dateclick_change"
                  v-model="datevalue1"
                  type="daterange"
                  range-separator="至"
                  start-placeholder="开始日期"
                  end-placeholder="结束日期"
                >
                </el-date-picker>
              </div>
              <div>
                归还状态
                <el-select
                  style="width: 140px"
                  v-model="queryVo.returnStatus"
                  @change="loadData(1)"
                  clearable
                  size="mini"
                  placeholder="归还状态:"
                >
                  <el-option label="已归还" value="0"></el-option>
                  <el-option label="未归还" value="1"></el-option>
                  <el-option label="部分归还" value="2"></el-option>
                </el-select>
              </div>
            </div>
          </el-form>
        </div>
        <div v-if="activeName == '1'">
          <el-form :model="replace" label-width="100px" class="fx fx-warp">
            <div class="flex header_view" style="padding-top: 0">
              <div>
                名称
                <el-input
                  style="width: 140px"
                  v-model="replace.mommaterialname"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder=" 名称"
                  size="mini"
                ></el-input>
              </div>
              <div>
                分类：
                <el-select
                  style="width: 140px"
                  v-model="replace.toolType"
                  @change="loadData(1)"
                  clearable
                  size="mini"
                  placeholder="分类"
                >
                  <el-option
                    v-for="(item, index) in checkedList"
                    :key="index"
                    :label="item.mommaterialtype"
                    :value="item.mommaterialtype"
                  ></el-option>
                </el-select>
              </div>
              <div>
                物料编码/图号
                <el-input
                  style="width: 140px"
                  v-model="replace.mommaterialcode"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="物料编码/图号"
                  size="mini"
                ></el-input>
              </div>

              <div>
                物料类型
                <el-select
                  style="width: 140px"
                  v-model="replace.momMaterialType"
                  @change="loadData(1)"
                  clearable
                  size="mini"
                  placeholder="物料类型"
                >
                  <el-option label="工具" value="工具"></el-option>
                  <el-option label="工装" value="工装"></el-option>
                  <el-option label="劳保" value="劳保"></el-option>
                </el-select>
              </div>
              <div>
                申请日期：
                <el-date-picker size="mini"
                  @change="dateclick_change"
                  v-model="datevalue2"
                  type="daterange"
                  range-separator="至"
                  start-placeholder="开始日期"
                  end-placeholder="结束日期"
                >
                </el-date-picker>
              </div>
              <div>
                申请人
                <el-input
                  style="width: 140px"
                  v-model="replace.momApplicant"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="申请人"
                  size="mini"
                ></el-input>
              </div>
              <div>
                作业组
                <el-input
                  style="width: 140px"
                  v-model="replace.teamGroup"
                  clearable
                  @keyup.enter.native="loadData(1)"
                  placeholder="作业组"
                  size="mini"
                ></el-input>
              </div>
              <div class="fx" style="align-items: center">
                <span style="padding-right: 6px">待处理申请</span>
                <el-switch
                  @change="loadData(1)"
                  v-model="isZeros"
                  inactive-color="#dcdfe6"
                >
                </el-switch>
              </div>
            </div>
          </el-form>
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
          <h4>106借用{{ activeName == "0" ? "发放" : "归还/更换" }}</h4>
        </div>
        <div class="fx fx-group">
          <el-button
            size="mini"
            v-if="activeName == '0'"
            :disabled="selectData.length != 1"
            @click="inspectclick(1)"
            >删除</el-button
          >
          <el-button
            size="mini"
            v-if="activeName == '0'"
            :disabled="selectData.length == 0"
            @click="inspectclick(2)"
            >发放</el-button
          >
        </div>
      </div>
      <!-- 表格主体  -->
      <div class="table-body fx-fill">
        <div v-show="activeName == '0'">
          <VTable
            :isBorder="true"
            :handleRow="true"
            :Singlerow="true"
            isType="selection"
            :columns="columns"
            ref="multipleTable"
            :height="tableHeight"
            :table-data="tableData"
            @checkbox-change="handleRowClick"
            @handleRowClick="handleRowClick"
            @selection-change="handleSelectionChange"
            :isPagination="isPagination"
            @handlePageSize="handlePageSize"
            @handlePageNumber="handlePageNumber"
          >
          <!-- 单据状态 -->
            <template slot="momdistributionstatus" slot-scope="{ row }">
              <el-tag
                v-if="row.momdistributionstatus == '0'"
                type="danger"
                effect="dark" size="mini"
                >待发放</el-tag
              >
              <el-tag
                v-if="row.momdistributionstatus == '1'"
                type="" size="mini"
                effect="dark"
                >部分发放</el-tag
              >
              <el-tag
                v-if="row.momdistributionstatus == '2'"
                type="success" size="mini"
                effect="dark"
                >已发放</el-tag
              >
            </template>
                 <!-- 归还状态 -->
            <template slot="returnStatus" slot-scope="{ row }">
               <el-tag
                v-if="row.returnStatus == '0'" size="mini"
                type="success"
                effect="dark"
                >已归还</el-tag
              >
              <el-tag
                v-if="row.returnStatus == '1'" size="mini"
                type="danger"
                effect="dark"
                >未归还</el-tag
              >
              <el-tag
                v-if="row.returnStatus == '2'" size="mini"
                type=""
                effect="dark"
                >部分归还</el-tag
              >
             
            </template>
            <!-- 借用状态 -->
            <template slot="momborrowingstatus" slot-scope="{ row }">
               <span v-if="!row.momborrowingstatus">未知</span>
              <span v-if="row.momborrowingstatus == 1">长借</span>
              <span v-if="row.momborrowingstatus == 2">临借</span>
              <span v-if="row.momborrowingstatus == 3">续借</span>
             
            </template>
            <template slot="kffnumber" slot-scope="{ row }">
              <span v-if="row.kffnumber < 1" style="color: red">{{
                row.kffnumber
              }}</span>
              <span v-else>{{ row.kffnumber }}</span>
            </template>
            <template slot="ffnumber" slot-scope="{ row }">
              <span>{{ row.ffnumber }}</span>
              <!-- <el-input v-model="row.ffnumber"
                                :disabled="row.momdistributionstatus == '2' || row.kffnumber == 0 || row.momphysicalinventory == 0"
                                @blur="ffnumber_blur(row)" maxlength="4" style="width: 90%;" type="number" clearable
                                placeholder="发放数量" size="mini"></el-input> -->
            </template>
            <template slot="momphysicalinventory" slot-scope="{ row }">
              <span v-if="row.momphysicalinventory < 1" style="color: red">{{
                row.momphysicalinventory
              }}</span>
              <span v-else>{{ row.momphysicalinventory }}</span>
            </template>
             <template slot="momnotes" slot-scope="{ row }">
               <el-input v-model="row.momnotes" @blur="momnotes_blur(row)" style="width: 98%;"   placeholder="备注" size="mini"></el-input>
            </template>
          </VTable>
        </div>
        <div v-show="activeName == '1'">
          <VTable
            :isBorder="true"
            :handleRow="true"
            :Singlerow="true"
            isType="checkbox"
            :columns="columns2"
            ref="multipleTable2"
            height="38vh"
            :table-data="tableData2"
            @checkbox-change="handleRowClick2"
            @handleRowClick="handleRowClick2"
            @selection-change="handleSelectionChange"
            :isPagination="isPagination"
            @handlePageSize="handlePageSize"
            @handlePageNumber="handlePageNumber"
          >
            <template slot="state" slot-scope="{ row }">
              <el-tag size="mini" v-if="row.state == 0" type="danger" effect="dark"
                >待处理</el-tag
              >
              <el-tag size="mini" v-if="row.state == 1" type="success" effect="dark"
                >已处理</el-tag
              >
            </template>
            <template slot="momscrapquantity" slot-scope="{ row }">
              <span
                >{{ row.momscrapquantity }} / {{ row.kmomscrapquantity }}</span
              >
            </template>
            <template slot="momlendreturnnumber" slot-scope="{ row }">
              <span
                >{{ row.momlendreturnnumber }} /
                {{ row.kmomlendreturnnumber }}</span
              >
            </template>
            <template slot="momreplacenumber" slot-scope="{ row }">
              <span
                >{{ row.momreplacenumber }} / {{ row.kmomreplacenumber }}</span
              >
            </template>
          </VTable>
          <!-- 更换明细 -->
          <div>
            <div class="table-header fx-b-c" style="padding: 0px">
              <div class="fx" style="align-items: baseline">
                <span class="f-title-icon f-text-orna-manage">
                  <i class="f-icon f-icon-page-title-administer"></i>
                </span>
                <h4>明细</h4>
              </div>
            </div>
            <!-- 表格主体 -->
            <div class="" v-loading="loading" element-loading-text="加载中...">
              <el-table
                :data="material_detail"
                :border="true"
                height="35vh"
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
                  label="名称"
                  width="150"
                  prop="momToolinaId"
                  resizable
                >
                  <template slot-scope="{ row }">
                    {{ row.momToolinaId.momToolinaId_MomMaterialName }}
                  </template>
                </el-table-column>
                <el-table-column
                  align="center"
                  label="型号/规格"
                  width="160"
                  prop="momToolinaId"
                  resizable
                >
                  <template slot-scope="{ row }">
                    {{ row.momToolinaId.momToolinaId_MomModelNumber }}
                  </template>
                </el-table-column>
                <el-table-column
                  align="center"
                  label="类型"
                  prop="momReplaceReturnState"
                  resizable
                >
                  <template slot-scope="{ row }">
                    <span v-if="row.momReplaceReturnState == '0'">更换</span>
                    <span v-if="row.momReplaceReturnState == '1'">归还</span>
                    <span v-if="row.momReplaceReturnState == '2'">报废</span>
                    <span v-if="row.momReplaceReturnState == '3'">续借</span>
                  </template>
                </el-table-column>

                <el-table-column
                  align="center"
                  label="数量"
                  prop="momNumber"
                  resizable
                >
                </el-table-column>
                <el-table-column
                  align="center"
                  label="单位"
                  prop="momToolinaId"
                  resizable
                >
                  <template slot-scope="{ row }">
                    {{ row.momToolinaId.momToolinaId_MomUnit }}
                  </template>
                </el-table-column>
                <el-table-column
                  align="center"
                  label="库区"
                  prop="momToomomReservoirAreaIdlinaId"
                  resizable
                >
                  <template slot-scope="{ row }">
                    {{
                      row.momReservoirAreaId
                        .momReservoirAreaId_MomReservoirAreaName
                    }}
                  </template>
                </el-table-column>
                <!-- <el-table-column  align="center" label="货位" prop="momGoodSalLocationId" resizable>
                                    <template slot-scope="{row}">
                                        {{ row.momGoodSalLocationId.momGoodSalLocationId_MomGoodsAllocation }}
                                    </template>
                                </el-table-column> -->
                <el-table-column
                  align="center"
                  label="时间"
                  width="155"
                  prop="momReplacementTime"
                  resizable
                ></el-table-column>
                <el-table-column
                  align="center"
                  label="原因"
                  prop="momReplaceReason"
                  resizable
                ></el-table-column>
                <el-table-column
                  align="center"
                  label="经手人"
                  prop="momCreateEdit"
                  resizable
                >
                  <template slot-scope="{ row }">
                    {{ row.momCreateEdit.createdBy }}
                  </template>
                </el-table-column>
                <el-table-column
                  align="center"
                  label="是否通过"
                  prop="momPassOrNotPass"
                  resizable
                >
                  <template slot-scope="{ row }">
                    <el-tag size="mini"
                      v-if="row.momPassOrNotPass == '0'"
                      type="success"
                      effect="dark"
                      >是</el-tag
                    >
                    <el-tag size="mini"
                      v-if="row.momPassOrNotPass == '1'"
                      type="danger"
                      effect="dark"
                      >否</el-tag
                    >
                  </template>
                </el-table-column>
                <el-table-column
                  align="center"
                  label="操作"
                  width="240"
                  prop="action"
                  resizable
                >
                  <template slot-scope="{ row }">
                    <div v-if="row.momReplaceReturnState == 0">
                      <el-button
                        size="mini"
                        v-show="
                          row.inOrOutStatus === '0' &&
                          row.momIsReturn === '0' &&
                          row.momIsScrapped === '0'
                        "
                        :disabled="row.momPassOrNotPass != ''"
                        @click="flag_change(row, 0, 1)"
                        >报废</el-button
                      >
                      <el-button
                        size="mini"
                        v-show="
                          row.inOrOutStatus === '0' &&
                          row.momIsReturn === '0' &&
                          row.momIsScrapped === '0'
                        "
                        :disabled="row.momPassOrNotPass != ''"
                        @click="flag_change(row, 0, 0)"
                        >入库</el-button
                      >
                      <el-button size="mini"
                        v-show="
                          row.inOrOutStatus === '0' &&
                          row.momIsReturn === '0' &&
                          row.momIsScrapped === '0'
                        "
                        style="border: 1px solid red; background-color: red"
                        :disabled="row.momPassOrNotPass != ''"
                        @click="flag_change(row, 1)"
                        >不通过</el-button
                      >
                    </div>
                    <div v-else>
                      <el-button
                        size="mini"
                        v-show="
                          row.inOrOutStatus === '0' &&
                          row.momIsReturn === '0' &&
                          row.momIsScrapped === '0'
                        "
                        :disabled="row.momPassOrNotPass != ''"
                        @click="flag_change(row, 0)"
                        >通过</el-button
                      >
                      <el-button
                        size="mini"
                        v-show="
                          row.inOrOutStatus === '0' &&
                          row.momIsReturn === '0' &&
                          row.momIsScrapped === '0'
                        "
                        style="border: 1px solid red; background-color: red"
                        :disabled="row.momPassOrNotPass != ''"
                        @click="flag_change(row, 1)"
                        >不通过</el-button
                      >
                    </div>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
        </div>
      </div>
    </div>
    <!-- 报废 更换 归还-->
    <modals
      ref="modal"
      :modal_title="modal_title"
      :disabled="disabled"
      :button_show="true"
      save_title="确 定"
      @cancellation="cancellation"
      top="10vh"
      modal_width="30%"
      @save="saveclick"
    >
      <div>
        <el-form label-width="100px" class="fx fx-warp">
          <div style="width: 100%">
            <div class="flex header_view" style="width: 100%">
              <span style="padding-right: 10px"
                ><span style="color: red">*</span>{{ modal_title }}数量：</span
              >
              <div>
                <el-input
                  v-model="handleRowClickdata.num"
                  type="number"
                  clearable
                  placeholder="请输入"
                  size="mini"
                ></el-input>
              </div>
            </div>
            <div
              class="flex header_view"
              style="width: 100%"
              v-if="modal_title != '归还'"
            >
              <span style="padding-right: 10px"
                ><span style="color: white">*</span
                >{{ modal_title }}原因：</span
              >
              <div>
                <el-input
                  v-model="handleRowClickdata.replaceReason"
                  clearable
                  placeholder="选填"
                  size="mini"
                ></el-input>
              </div>
            </div>

            <div
              class="flex header_view"
              style="width: 100%"
              v-if="modal_title == '更换'"
            >
              <span style="padding-right: 10px"
                ><span style="color: red">*</span>更换库区：</span
              >
              <el-select
                v-model="handleRowClickdata.ckKcID"
                @change="KCKQHWInfoList_change"
                filterable
                placeholder="请选择"
              >
                <el-option
                  v-for="(item) in KCKQHWInfoList"
                  :key="item.kcid"
                  :label="item.momreservoirareaname"
                  :value="item.kcid"
                >
                </el-option>
              </el-select>
            </div>
            <div
              class="flex header_view"
              style="width: 100%"
              v-if="modal_title == '更换'"
            >
              <span style="padding-right: 10px"
                ><span style="color: red">*</span>更换货位：</span
              >
              <el-select
                v-model="handleRowClickdata.ckhwID"
                filterable
                @change="KCKQHWInfohwList_change"
                placeholder="请选择"
              >
                <el-option
                  v-for="(item) in KCKQHWInfohwList"
                  :key="item.kcid"
                  :label="item.momgoodsallocation"
                  :value="item.kcid"
                >
                </el-option>
              </el-select>
            </div>

            <div
              class="flex header_view"
              style="width: 100%"
              v-if="modal_title != '报废'"
            >
              <span style="padding-right: 10px"
                ><span style="color: red">*</span>回收库区：</span
              >
              <el-select
                v-model="handleRowClickdata.kqid"
                @change="getHwAndKqInfoList_change"
                filterable
                placeholder="请选择"
              >
                <el-option
                  v-for="(item) in warehouseList"
                  :key="item.id"
                  :label="item.momReservoirAreaName"
                  :value="item.id"
                >
                </el-option>
              </el-select>
            </div>
            <div
              class="flex header_view"
              style="width: 100%"
              v-if="modal_title != '报废'"
            >
              <span style="padding-right: 10px"
                ><span style="color: red">*</span>回收货位：</span
              >
              <el-select
                v-model="handleRowClickdata.hwid"
                filterable
                placeholder="请选择"
              >
                <el-option
                  v-for="(item) in getHwAndKqInfoList"
                  :key="item.id"
                  :label="item.momGoodsAllocation"
                  :value="item.id"
                >
                </el-option>
              </el-select>
            </div>
          </div>
        </el-form>
      </div>
    </modals>
    <!-- 发放弹窗  -->
    <modals
      ref="grantmodal"
      modal_title="发放"
      :button_show="true"
      save_title="临 借"
      @cancellation="cancellation"
      top="4vh"
      modal_width="90%"
      @save="grantchange(2)"
     @save2="grantchange(1)"
      save_title2="长 借"
    >
      <div>
        <VTable
          :isBorder="true"
          :handleRow="true"
          :Singlerow="false"
          isType="selection"
          :columns="only_columns1"
          ref="multipleTable"
          height="65vh"
          :table-data="grantData"
          @selection-change="handleSelectionChange2"
        >
        </VTable>
      </div>
    </modals>
    <!-- 审核类型选择 -->
    <el-dialog
      title="选择处理类型"
      :visible.sync="handletypeShow"
      :close-on-click-modal="false"
      width="30%"
      center
    >
      <div class="fx" style="justify-content: center">
        <!-- <el-button type="primary" @click="handletypeShow_change(3)"
          >维修</el-button
        > -->
        <el-button size="small" type="primary" @click="handletypeShow_change(2)"
          >报废</el-button
        >
        <el-button size="small" @click="handletypeShow = false">取消</el-button>
      </div>
    </el-dialog>
    <!-- 确认弹窗-->
    <modals
      ref="confirmmodal"
      modal_title=""
      :button_show="true"
      save_title="确 定"
      @cancellation="cancellation"
      top="4vh"
      modal_width="90%"
      @save="confirmmodal_change"
    >
      <div>
        <h5>更换列表(最多选择{{ flagrow.momNumber }}条数据)</h5>
        <VTable
          :isBorder="true"
          :handleRow="true"
          :Singlerow="false"
          isType="selection"
          :columns="confirmDatacolumns1"
          :height="flagrow.momReplaceReturnState == 1 ? '58vh' : '29vh'"
          :table-data="confirmData1"
          @selection-change="confirmDataChange1"
        >
        </VTable>
        <div v-if="flagrow.momReplaceReturnState != 1">
          <h5>换出列表(最多选择{{ flagrow.momNumber }}条数据)</h5>
          <VTable
            :isBorder="true"
            :handleRow="true"
            :Singlerow="false"
            isType="selection"
            :columns="confirmDatacolumns1"
            height="29vh"
            :table-data="confirmData2"
            @selection-change="confirmDataChange2"
          >
          </VTable>
        </div>
      </div>
    </modals>
    <!-- 没有唯一编号的时候选择临借  长借 -->
    <el-dialog
      title="借用类型选择"
      :visible.sync="Borrowingtype"
      :close-on-click-modal="false"
      width="30%"
      center
    >
      <div class="fx" style="justify-content: center;padding: 20px 0;">
        <el-button type="primary" @click="Borrowingtype_change(2)"
          >临借</el-button
        >
        <el-button type="primary" @click="Borrowingtype_change(1)"
          >长借</el-button
        >
        <!-- <el-button @click="Borrowingtype = false">取消</el-button> -->
      </div>
    </el-dialog>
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
      Borrowingtype: false, //临借弹窗
      // 通过弹窗数据
      confirmData1: [],
      confirmData1ids: [],
      confirmData2: [],
      confirmData2ids: [],
      // 发放弹窗
      only_columns1: [
        {
          label: "唯一编码",
          prop: "momuniquenumber",
          align: "center",
        },
        {
          label: "型号/规格",
          prop: "momspecification",
          //   width: "280",
          align: "center",
        },
        {
          label: "名称",
          prop: "mommaterialname",

          align: "center",
        },
        {
          label: "分类",
          prop: "momtype",
          align: "center",
        },

        {
          label: "物料编码",
          prop: "mommaterialcode",
          align: "center",
        },

        {
          label: "单位",
          prop: "momunit",
          align: "center",
        },

        {
          label: "入库数量",
          prop: "momnumber",
          align: "center",
        },
        {
          label: "物料类型",
          prop: "mommaterialtype",
          align: "center",
        },
        // {
        //     label: '货位',
        //     prop: 'hwID',
        //     slot: 'hwID',
        //     align: "center"
        // },
        // {
        //     label: '备注',
        //     prop: 'momremark',
        //     width: '180',
        //     slot: 'momremark',
        //     align: "center"
        // }
      ],
      // 通过弹窗的表头
      confirmDatacolumns1: [
        {
          label: "统一编码",
          prop: "momuniquenumber",
          align: "center",
        },
        {
          label: " 名称",
          width: "120",
          prop: "mommaterialname",
          align: "center",
        },
        {
          label: "物料编码/图号",
          width: "140",
          prop: "mommaterialcode",
          align: "center",
        },
        {
          label: "物料类型",
          width: "120",
          prop: "mommaterialtype",
          align: "center",
        },
        {
          label: "型号",
          prop: "mommodelnumber",
          align: "center",
        },
        {
          label: "规格",
          prop: "momspecification",
          align: "center",
        },
        {
          label: "单位",
          prop: "momunit",
          align: "center",
        },
        {
          label: "分类",
          prop: "momtype",
          align: "center",
        },
      ],
      // 选择处理类型
      handletypeShow: false, //选择处理类型弹窗
      flagrow: {}, //明细的行数据
      KCKQHWInfoList: [], //更换库区数据
      KCKQHWInfohwList: [], //更换货位的数据
      getHwAndKqInfoList: [], //货位下拉数据
      warehouseList: [], //库区下拉数据
      goodsallocationLiat: [], //货位下拉数据
      modal_title: "", //弹窗标题
      material_detail: [], //更换明细数据
      activeName: "0", //发放  归还/更换
      showAll: true, //收起/展开图标
      handleRowClickdata: {}, //主列表行点击数据
      checkedList: [], //分类下拉数据
      // 发放筛选条件
      queryVo: {
         returnStatus:'', //（0：已归还 1：未归还 2：部分归还）
        momBorrowingStatus:'', //2临借 1长借
        mommaterialName: "",
        mommaterialCode: "",
        momMaterialType: "",
        codeNumber: "", //单据编号
        docStatus: "", //单据状态
        momApplicant: "", //申请人
        teamGroup: "", //作业组
        startTime: "", //开始时间
        endTime: "", //结束时间
      },
      momFactoryShortName: "", //工厂短名
      datevalue1: "", //选择日期的值
      // 归还更换筛选条件
      isZeros: true,
      replace: {
        momMaterialType: "",
        mommaterialname: "", // 名称
        toolType: "", //分类
        mommaterialcode: "",
        momApplicant: "", //申请人
        teamGroup: "", //作业组
        startTime: "", //开始时间
        endTime: "", //结束时间
      },
      datevalue2: "", //选择日期的值
      tableData: [], //主列表数据
      tableData2: [], //主列表数据
      selectData: [], //主列表选中的数据
      ToolsandfixturesList: [], // 下拉数据
      columns: [
        {
          label: " 名称",
          width: "120",
          prop: "mommaterialname",
          align: "center",
        },
        {
          label: "物料编码/图号",
          width: "140",
          prop: "mommaterialcode",
          align: "center",
        },
         {
          label: "型号/规格",
          width: "130",
          prop: "mommodelnumber",
          align: "center",
        },
         {
          label: "唯一编号",
          width: "130",
          prop: "momuniquenumber",
          align: "center",
        },
        
          {
          label: "库存数量",
          width: "100",
          prop: "momphysicalinventory",
          slot: "momphysicalinventory",
          align: "center",
        },
           {
          label: "已下发数量",
          width: "100",
          prop: "momdistributionnumber",
          align: "center",
        },
        {
          label: "单据状态",
          width: "100",
          prop: "momdistributionstatus",
          slot: "momdistributionstatus",
          align: "center",
        },
         {
          label: "归还状态",
          width: "100",
          prop: "returnStatus",
          slot: "returnStatus",
          align: "center",
        },
         {
          label: "借用状态",
          width: "100",
          prop: "momborrowingstatus",
          slot: "momborrowingstatus",
          align: "center",
        },
         {
          label: "作业组",
          width: "110",
          prop: "momassignmentgroup",
          align: "center",
        },
        {
          label: "申请人",
          width: "100",
          prop: "momapplicant",
          align: "center",
        },
         {
          label: "申请日期",
          width: "150",
          prop: "momdocumenttime",
          align: "center",
        },
       
        {
          label: "单位",
          width: "80",
          prop: "momunit",
          align: "center",
        },
        {
          label: "借用/借出数量",
          width: "110",
          prop: "momnumber",
          align: "center",
        },
        {
          label: "物料类型",
          width: "120",
          prop: "mommaterialtype",
          align: "center",
        },
       
        // 发放量 已归还数量
     
        // {
        //   label: "可发放量",
        //   width: "90",
        //   prop: "kffnumber",
        //   slot: "kffnumber",
        //   align: "center",
        // },
        // {
        //   label: "可发放数量",
        //   width: "140",
        //   prop: "ffnumber",
        //   slot: "ffnumber",
        //   align: "center",
        // },
       {
            label: '已报废数',
            width:'100',
            prop: 'momscrapquantity',
            align: "center"
        },
        {
            label: '已归还数',
            width:'100',
            prop: 'momlendreturnnumber',
            align: "center"
        },
        // {
        //     label: '预计归还日期',
        //     width:'150',
        //     prop: 'momreturntime',
        //     align: "center"
        // },
        // {
        //   label: "借用/借出原因",
        //   width: "170",
        //   prop: "momapplicationreason",
        //   align: "center",
        // },
        {
          label: "单据编号",
          width: "170",
          prop: "momcodenumber",
          align: "center",
        },
        {
          label: "经手人",
          width: "90",
          prop: "handledby",
          align: "center",
        },
        {
          label: "备注",
          width: "200",
          slot: "momnotes",
          align: "center",
        },
      ],
      columns2: [
        {
          label: "名称",
          width: "120",
          prop: "mommaterialname",
          align: "center",
        },
        {
          label: "唯一编码",
          width: "120",
          prop: "momuniquenumber",
          align: "center",
        },
        {
          label: "物料编码/图号",
          width: "140",
          prop: "mommaterialcode",
          align: "center",
        },
        {
          label: "状态",
          width: "100",
          slot: "state",
          align: "center",
        },

        {
          label: "物料类型",
          width: "120",
          prop: "mommaterialtype",
          align: "center",
        },
        {
          label: "型号/规格",
          width: "140",
          prop: "mommodelnumber",
          align: "center",
        },

        {
          label: "单位",
          width: "100",
          prop: "momunit",
          align: "center",
        },
        {
          label: "借用/借出数量",
          width: "120",
          prop: "momnumber",
          align: "center",
        },
        {
          label: "库存量",
          width: "120",
          prop: "momphysicalinventory",
          align: "center",
        },

        {
          label: "申请更换数",
          width: "140",
          prop: "applyreplacementnumber",
          // slot:'momscrapquantity',
          align: "center",
        },
        {
          label: "申请归还数",
          width: "140",
          prop: "applyreturnnumber",
          // slot:'momlendreturnnumber',
          align: "center",
        },
        {
          label: "申请报废数",
          width: "140",
          prop: "applyscrappingnumber",
          // slot:'momreplacenumber',
          align: "center",
        },
         {
          label: "已归还数",
          width: "120",
          prop: "momlendreturnnumber",
          align: "center",
        },
         {
          label: "已更换数",
          width: "120",
          prop: "momreplacenumber",
          align: "center",
        },
        {
          label: "报废数",
          width: "120",
          prop: "momscrapquantity",
          align: "center",
        },
        {
          label: "借用/借出日期",
          width: "140",
          prop: "momdocumenttime",
          align: "center",
        },
        {
          label: "借用/借出人",
          width: "110",
          prop: "momapplicant",
          align: "center",
        },
        {
          label: "所属作业组",
          width: "110",
          prop: "momassignmentgroup",
          align: "center",
        },
        {
          label: "借用/借出原因",
          width: "120",
          prop: "momreplacereason",
          align: "center",
        },

        {
          label: "经手人",
          width: "90",
          prop: "momhandledby",
          align: "center",
        },
        {
          label: "备注",
          // width:'120',
          prop: "momnotes",
          align: "center",
        },
      ],
      grantdatas: [], //发放弹窗选中的数据
      grantData: [], // 发放弹窗列表数据
      Basicinformation: {
        userId: "", //用户ID
        userName: "", //用户名称
        ckID: "", //仓库ID
        ckName: "", //仓库名称
        shopId: "", //车间ID
      },
      tableHeight: "",
      sessionId: "", //当前用户
      disabled: false, //按钮禁用
      loading: false,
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
        this.tableHeight = window.innerHeight - 260 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 260 + "px";
    this.loadData(); //获取主页面数据
    this.sendOverdueMsgToZYDF()
  },
  methods: {
    // 发送消息接口
    sendOverdueMsgToZYDF(){
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/sendOverdueMsgToZYDF",{}).then((res) => {});
    },
    // 备注失去聚焦的事件
    momnotes_blur(row){
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/updateNotes",{
        "mxId": row.mxid,
        "notes": row.momnotes
      }).then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
            } else {
              this.$message({type: "error",message: res.data.message ||"单据编号【"+row.momcodenumber+ "】，备注修改失败！" + res.data.code});
            }
          }
        });
    },
    // 没有唯一编号的时候 2临借 1长借按钮
    Borrowingtype_change(e) {
      let title = e == 2 ? "临借" : "长借";
      this.$confirm("确定要进行"+title+"操作吗?", "温馨提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      }).then(() => {
         this.toolDistribution(e);
      }).catch(() => {});
    },
    // 更换 换出 弹窗确认事件
    confirmmodal_change() {
      if (this.confirmData1ids.length == 0) {
        this.$message({ type: "error", message: "请选择更换列表的数据！" });
        return;
      }
      if (this.confirmData1ids.length > this.flagrow.momNumber) {
        this.$message({
          type: "error",
          message: "更换列表的数据只能选择" + this.flagrow.momNumber + "条",
        });
        return;
      }
      if (this.flagrow.momReplaceReturnState != 1) {
        if (this.confirmData2ids.length == 0) {
          this.$message({ type: "error", message: "请选择换出列表的数据！" });
          return;
        }
        if (this.confirmData2ids.length > this.flagrow.momNumber) {
          this.$message({
            type: "error",
            message: "换出列表的数据只能选择" + this.flagrow.momNumber + "条",
          });
          return;
        }
      }
      let [arr1, arr2, datas, data] = [[], [], [], this.handleRowClickdata];
      this.confirmData1ids.forEach((item) => {
        arr1.push({
          isGhBf: this.flagrow.isGhBf,
          MXID: data.mxid, //出入库明细ID
          kcmxID: item.id, //库存明细ID
          kcID: data.kcid, //库存ID
          mainId: data.mainid, //出入主表Id
          wlId: data.jid, //工具id
          ID: this.flagrow.id, //借用还回ID
          flag: "0", //是否通过 0：通过 1：不通过
          type: this.flagrow.momReplaceReturnState==3 ? 4 : this.flagrow.momReplaceReturnState, //类型（0：更换 1：还回 2：报废 3：维修）
          hrhcType: 0, //换入换出类型（0：换入 1：换出 ）
          momNumber: 1, //数量
          kqId: this.flagrow.momReservoirAreaId.momReservoirAreaId, //库区id
          hwId: this.flagrow.momGoodSalLocationId.momGoodSalLocationId, //货位id
          shopId: this.Basicinformation.shopId, //车间id
        });
      });
      this.confirmData2ids.forEach((item) => {
        arr2.push({
          isGhBf: this.flagrow.isGhBf,
          MXID: data.mxid, //出入库明细ID
          kcmxID: item.id, //库存明细ID
          kcID: data.kcid, //库存ID
          mainId: data.mainid, //出入主表Id
          wlId: data.jid, //工具id
          ID: this.flagrow.id, //借用还回ID
          flag: "0", //是否通过 0：通过 1：不通过
           type: this.flagrow.momReplaceReturnState==3 ? 4 : this.flagrow.momReplaceReturnState, //类型（0：更换 1：还回 2：报废 3：维修）
          hrhcType: 1, //换入换出类型（0：换入 1：换出 ）
          momNumber: 1, //数量
          kqId: this.flagrow.momReservoirAreaId.momReservoirAreaId, //库区id
          hwId: this.flagrow.momGoodSalLocationId.momGoodSalLocationId, //货位id
          shopId: this.Basicinformation.shopId, //车间id
        });
      });
      datas = arr1.concat(arr2);
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/examinePassOrNotPassLastest",
          datas
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({ type: "success", message: res.data.message });
              this.cancellation();
              setTimeout(() => {
                this.loadData(1);
              }, 300);
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "接口执行失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 获取更换列表数据
    getKCMXYFFByKcId(row) {
      let loadingInstance = this.$Loading.service();
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getKCMXYFFByKcId/" +
            this.handleRowClickdata.mxid
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              if (res.data.result && res.data.result.length > 0) {
                this.$refs.confirmmodal.handchange(true);
              } else {
                // 如果是还回
                if (
                  this.flagrow.momReplaceReturnState == 0 ||
                  this.flagrow.momReplaceReturnState == 1||this.flagrow.momReplaceReturnState == 3
                ) {
                  setTimeout(() => {
                    let loadingInstance = this.$Loading.service();
                    this.$http
                      .post(
                        "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/examinePassOrNotPass",
                        [
                          {
                            isGhBf:
                              row.momReplaceReturnState == 0
                                ? this.flagrow.isGhBf
                                : "", //是否更换后报废（0：更换后入库 1：更换后报废  ）
                            kqId: this.flagrow.momReservoirAreaId
                              .momReservoirAreaId, //库区id
                            hwId: this.flagrow.momGoodSalLocationId
                              .momGoodSalLocationId, //货位id
                            shopId: this.Basicinformation.shopId, //车间id
                            wlId: this.handleRowClickdata.jid, //工具id
                            MXID: this.handleRowClickdata.mxid, //明细ID
                            isProduct: 0, //0不需要 1需要
                            ID: row.id, //借用还回ID
                            flag: "0", //是否通过 0：通过 1：不通过
                            type: row.momReplaceReturnState == 3 ? 4 : row.momReplaceReturnState, //类型（0：更换 1：还回 2：报废  3：维修）
                            momNumber: row.momNumber, //数量
                            ckKcID: this.handleRowClickdata.kcid, //出库库存ID
                          },
                        ]
                      )
                      .then((res) => {
                        this.$nextTick(() => {
                          loadingInstance.close();
                        });
                        if (res.status == 200) {
                          if (res.data.code == 200) {
                            this.$message({
                              type: "success",
                              message: "操作成功！",
                            });
                            setTimeout(() => {
                              this.loadData(1);
                              // this.get_detailList(this.handleRowClickdata.mxid);
                            }, 200);
                          } else {
                            this.$message({
                              type: "error",
                              message:
                                res.data.message ||
                                "接口执行失败！" + res.data.code,
                            });
                          }
                        }
                      });
                  }, 200);
                }
              }
              this.confirmData1 = res.data.result || [];
            } else {
              this.confirmData1 = [];
            }
          }
        });
    },
    // 获取换出列表数据
    get_KCMXByKcId() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getKCMXByKcId/" +
            this.handleRowClickdata.kcid
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.confirmData2 = res.data.result || [];
            } else {
              this.confirmData2 = [];
            }
          }
        });
    },
    // 发放弹窗确定 2临借 1长借
    grantchange(e) {
      if (this.grantdatas.length == 0) {
        this.$message({ type: "error", message: "请选择需要发放的明细数据！" });
        return;
      }
      if (this.grantdatas.length > this.handleRowClick.momnumber) {
        this.$message({
          type: "error",
          message: "最多只能选择" + this.handleRowClick.momnumber + "条数据",
        });
        return;
      }
      let submitlist = [];
      this.grantdatas.forEach((item) => {
        submitlist.push({
          momBorrowingStatus:e, //2临借 1长借
          kcMxId: item.id,
          momtypenew: this.selectData[0].momtypenew, //类型
          kcId: this.selectData[0].kcid, //库存ID
          mxId: this.selectData[0].mxid, //明细ID
          mainId: this.selectData[0].mainid, //出入库ID
          applyNumber: Number(this.selectData[0].momnumber), //申请数量
          momNumber: Number(item.momnumber), //本次下发量
        });
      });
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/toolDistributionNew",submitlist).then((res) => {
          
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({ type: "success", message: "发放成功！" });
              
              this.$refs.grantmodal.handchange(false);
              setTimeout(() => {
                this.loadData(1);
              }, 300);
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "接口执行失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 选择类型弹窗确定按钮 3维修 2报废
    handletypeShow_change(e) {
      let loadingInstance = this.$Loading.service();
      let item=this.handleRowClickdata
        let arr=[{
          isGhBf: null,
          MXID: item.mxid, //出入库明细ID
          kcmxID: item.kcmxid, //库存明细ID
          kcID: item.kcid, //库存ID
          mainId: item.mainid, //出入主表Id
          wlId: item.jid, //工具id
          ID: this.flagrow.id, //借用还回ID
          flag: "0", //是否通过 0：通过 1：不通过
          type: this.flagrow.momReplaceReturnState, //类型（0：更换 1：还回 2：报废 3：维修）
          hrhcType: 0, //换入换出类型（0：换入 1：换出 ）
          momNumber: 1, //数量
          kqId: item.momReservoirAreaId, //库区id
          hwId: item.momGoodSalLocationId, //货位id
          shopId: this.Basicinformation.shopId, //车间id
        }];
      // 带唯一编号
      if(this.handleRowClickdata.momuniquenumber){
        // console.log(arr);return
         this.$http.post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/examinePassOrNotPassLastest",arr).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.handletypeShow = false;
              this.$message({ type: "success", message: "操作成功！" });
              setTimeout(() => {
                this.loadData(1);
              }, 200);
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "接口执行错误！",
              });
            }
          }
        });
      }else{
        this.$http.post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/examinePassOrNotPass",
          [
            {
              MXID: this.handleRowClickdata.mxid, //明细ID
              isProduct: 1, //0不需要 1需要
              ID: this.flagrow.id, //借用还回ID
              flag: "0", //是否通过 0：通过 1：不通过
              type: e, //类型（0：更换 1：还回 2：报废  3：维修）
              momNumber: this.flagrow.momNumber, //数量
              ckKcID: this.handleRowClickdata.kcid, //出库库存ID
            },
          ]
        ).then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          // console.log('是否通过',res)
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.handletypeShow = false;
              this.$message({ type: "success", message: "操作成功！" });
              setTimeout(() => {
                this.loadData(1);
                // this.get_detailList(this.handleRowClickdata.mxid);
              }, 200);
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "接口执行错误！",
              });
            }
          }
        });
      }
      
    },
    // 是否通过 0通过(更换0：更换后入库 1：更换后报废  ) 1不通过 2报废
    flag_change(row, e, isGhBf) {
      row.isGhBf = isGhBf;
      this.flagrow = row;
      if (e == 0) {
        // 更换 还回
        if (row.momReplaceReturnState == 0 || row.momReplaceReturnState == 1) {
          // if (e == 0) {
            // 更换的情况下打开弹窗
            setTimeout(() => {
              this.getKCMXYFFByKcId(row);
              this.get_KCMXByKcId();
            }, 100);
            return;
          // }
        } else if (row.momReplaceReturnState == 2) {
          // this.momFactoryShortName == "104" &&
          // if (e == 0) {
            this.handletypeShow = true;
            return;
          // }
        }else{
          let loadingInstance = this.$Loading.service();
           this.$http.post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/examinePassOrNotPass",
                        [
                          {
                            isGhBf:
                              row.momReplaceReturnState == 0
                                ? this.flagrow.isGhBf
                                : "", //是否更换后报废（0：更换后入库 1：更换后报废  ）
                            kqId: this.flagrow.momReservoirAreaId
                              .momReservoirAreaId, //库区id
                            hwId: this.flagrow.momGoodSalLocationId
                              .momGoodSalLocationId, //货位id
                            shopId: this.Basicinformation.shopId, //车间id
                            wlId: this.handleRowClickdata.jid, //工具id
                            MXID: this.handleRowClickdata.mxid, //明细ID
                            isProduct: 0, //0不需要 1需要
                            ID: row.id, //借用还回ID
                            flag: "0", //是否通过 0：通过 1：不通过
                            type: row.momReplaceReturnState==3 ? 4 : row.momReplaceReturnState, //类型（0：更换 1：还回 2：报废  3：维修）
                            momNumber: row.momNumber, //数量
                            ckKcID: this.handleRowClickdata.kcid, //出库库存ID
                          },
                        ]
                      )
                      .then((res) => {
                        this.$nextTick(() => {
                          loadingInstance.close();
                        });
                        if (res.status == 200) {
                          if (res.data.code == 200) {
                            this.$message({
                              type: "success",
                              message: "操作成功！",
                            });
                            setTimeout(() => {
                              this.loadData(1);
                              // this.get_detailList(this.handleRowClickdata.mxid);
                            }, 200);
                          } else {
                            this.$message({
                              type: "error",
                              message:
                                res.data.message ||
                                "接口执行失败！" + res.data.code,
                            });
                          }
                        }
                      });
        }
        return
      } else if (e == 1) {
       
        let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/examinePassOrNotPass",
            [
              {
                MXID: this.handleRowClickdata.mxid, //明细ID
                isProduct: 0, //0不需要 1需要
                ID: row.id, //借用还回ID
                flag: e + "", //是否通过 0：通过 1：不通过
                type: row.momReplaceReturnState, //类型（0：更换 1：还回 2：报废  3：维修）
                momNumber: row.momNumber, //数量
                ckKcID: this.handleRowClickdata.kcid, //出库库存ID
              },
            ]
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            // console.log('是否通过',res)
            if (res.status == 200) {
              if (res.data.code == 200) {
                this.$message({ type: "success", message: "操作成功！" });
                setTimeout(() => {
                  this.loadData(1);
                  // this.get_detailList(this.handleRowClickdata.mxid);
                }, 200);
              } else {
                this.$message({
                  type: "error",
                  message: res.data.message || "接口执行失败！" + res.data.code,
                });
              }
            }
          });
      }
    },
    // 获取库区数据
    getKCKQHWInfo() {
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getKCKQHWInfo/" +
            this.handleRowClickdata.jid +
            "/" +
            1,
          {}
        )
        .then((res) => {
          // console.log('更换的时候获取更换库区数据',res)
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.KCKQHWInfoList = res.data.result || [];
            } else {
              this.KCKQHWInfoList = [];
            }
          }
        });
    },

    // 获取库区数据
    get_warehouse(e) {
      let loadingInstance = this.$Loading.service();
      let datas = {
        datalist: [
          {
            name: "momWarehouseName.momWarehouseName_ID",
            value: this.Basicinformation.ckID,
          },
        ],
        IsUsePagination: false,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/dgmomglyjykqfromz_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            this.warehouseList = res.data.returnValue.result;
          } else {
            this.warehouseList = [];
          }
        });
    },
    // 出库选择货位的事件
    KCKQHWInfohwList_change(e) {
      let [momphysicalinventory] = [0];
      this.KCKQHWInfoList.forEach((item) => {
        if (e == item.kcid) {
          momphysicalinventory = item.momphysicalinventory;
        }
      });
      if (momphysicalinventory < 1) {
        this.handleRowClickdata.ckhwID = "";
        this.$message({
          type: "error",
          message: "当前货位下暂无库存，无法更换！",
        });
        return;
      }
    },
    // 出库选择更换库区事件
    KCKQHWInfoList_change(e) {
      this.KCKQHWInfohwList = [];
      this.handleRowClickdata.ckhwID = "";
      let [id, momphysicalinventory] = ["", 0];
      this.KCKQHWInfoList.forEach((item) => {
        if (e == item.kcid) {
          id = item.kqid;
        }
      });

      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getKCKQHWInfo/" +
            this.handleRowClickdata.jid +
            "/" +
            id,
          {}
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.KCKQHWInfohwList = res.data.result || [];
            } else {
              this.KCKQHWInfohwList = [];
            }
          }
        });
    },
    // 选择货位事件
    getHwAndKqInfoList_change(e) {
      this.getHwAndKqInfoList = [];
      this.handleRowClickdata.hwid = "";
      this.get_getHwAndKqInfo(e);
    },
    // 弹窗确定事件
    saveclick() {
      let item = this.handleRowClickdata;
      if (this.modal_title == "报废") {
        if (item.num === "") {
          this.$message({ type: "error", message: "请输入报废数量！" });
          return;
        }
        if (Number(item.num) < 1) {
          this.$message({ type: "error", message: "报废数量不能小于1！" });
          return;
        }
        if (Number(item.num) > Number(item.kmomscrapquantity)) {
          this.$message({
            type: "error",
            message: "报废数量不能大于" + item.kmomscrapquantity,
          });
          return;
        }

        let datas = {
          childId: item.mxid,
          toolId: item.jid,
          number: item.num,
          reason: item.replaceReason,
        };
        let loadingInstance = this.$Loading.service();
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/baoFei",
            datas
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status == 200) {
              if (res.data.code == 200) {
                this.$message({ type: "success", message: "报废成功！" });
                this.cancellation();
                setTimeout(() => {
                  this.loadData();
                }, 300);
              } else {
                this.$message({
                  type: "error",
                  message: res.data.message || "接口执行失败！" + res.data.code,
                });
              }
            }
          });
      } else if (this.modal_title == "归还") {
        if (item.num === "") {
          this.$message({ type: "error", message: "请输入归还数量！" });
          return;
        }
        if (Number(item.num) < 1) {
          this.$message({ type: "error", message: "归还数量不能小于1！" });
          return;
        }
        if (Number(item.num) > Number(item.kmomlendreturnnumber)) {
          this.$message({
            type: "error",
            message: "归还数量不能大于" + item.kmomlendreturnnumber,
          });
          return;
        }

        if (!item.kqid) {
          this.$message({ type: "error", message: "请选择库区！" });
          return;
        }
        if (!item.hwid) {
          this.$message({ type: "error", message: "请选择货位！" });
          return;
        }
        let datas = {
          childList: [
            {
              hwID: item.hwid,
              kcId: "",
              kqID: item.kqid,
              replaceReason: item.replaceReason,
              momNumber: item.num,
              wlID: item.jid,
              childId: item.mxid,
            },
          ],
          ckID: this.Basicinformation.ckID,
          ckName: this.Basicinformation.ckName,
          type: "1", // 0更换 1还回
          codeNumber: "",
          id: "",
          momNotes: "",
          shopId: this.Basicinformation.shopId,
          userId: this.Basicinformation.userId,
          userName: this.Basicinformation.userName,
        };
       let loadingInstance = this.$Loading.service();
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/saveRKData",
            datas
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status == 200) {
              if (res.data.code == 200) {
                this.$message({ type: "success", message: "归还成功！" });
                this.cancellation();
                setTimeout(() => {
                  this.loadData();
                }, 300);
              } else {
                this.$message({
                  type: "error",
                  message: res.data.message || "接口执行失败！" + res.data.code,
                });
              }
            }
          });
      } else {
        if (item.num === "") {
          this.$message({ type: "error", message: "请输入更换数量！" });
          return;
        }
        if (Number(item.num) < 1) {
          this.$message({ type: "error", message: "更换数量不能小于1！" });
          return;
        }
        if (Number(item.num) > Number(item.kmomreplacenumber)) {
          this.$message({
            type: "error",
            message: "更换数量不能大于" + item.kmomreplacenumber,
          });
          return;
        }
        if (!item.ckKcID) {
          this.$message({ type: "error", message: "请选择更换库区！" });
          return;
        }
        if (!item.ckhwID) {
          this.$message({ type: "error", message: "请选择更换货位！" });
          return;
        }
        if (!item.kqid) {
          this.$message({ type: "error", message: "请选择回收库区！" });
          return;
        }
        if (!item.hwid) {
          this.$message({ type: "error", message: "请选择回收货位！" });
          return;
        }
        let datas = {
          childList: [
            {
              hwID: item.hwid,
              kcId: "",
              ckKcID: item.ckKcID,
              kqID: item.kqid,
              replaceReason: item.replaceReason,
              momNumber: item.num,
              wlID: item.jid,
              childId: item.mxid,
            },
          ],
          ckID: this.Basicinformation.ckID,
          ckName: this.Basicinformation.ckName,
          type: "0", // 0更换 1还回
          codeNumber: "",
          id: "",
          momNotes: "",
          shopId: this.Basicinformation.shopId,
          userId: this.Basicinformation.userId,
          userName: this.Basicinformation.userName,
        };
        let loadingInstance = this.$Loading.service();
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/saveRKData",
            datas
          )
          .then((res) => {
            this.$nextTick(() => {
              loadingInstance.close();
            });
            if (res.status == 200) {
              if (res.data.code == 200) {
                this.$message({ type: "success", message: "更换成功！" });
                this.cancellation();
                setTimeout(() => {
                  this.loadData();
                }, 300);
              } else {
                this.$message({
                  type: "error",
                  message: res.data.message || "接口执行失败！" + res.data.code,
                });
              }
            }
          });
      }
    },
    // 弹窗关闭事件
    cancellation() {
      this.handleRowClickdata.num = "";
      this.handleRowClickdata.kqid = "";
      this.handleRowClickdata.hwid = "";
      this.handleRowClickdata.replaceReason = "";
      this.$refs.modal.handchange(false);
      this.$refs.grantmodal.handchange(false);
      this.$refs.confirmmodal.handchange(false); //关闭通过弹窗
      this.confirmData1 = [];
      this.confirmData2 = [];
    },
    // 公装选择事件
    mommodelnumber_change(e) {
      if (!e.newKcId) {
        e.newKcId = "";
        e.replaceReason = "";
        e.mommodelnumber2 = "";
        this.$message({
          type: "error",
          message: "数据的kid为空，无法选择！！！",
        });
        return;
      }
      if (e.newKcId == e.kcid) {
        e.newKcId = "";
        e.replaceReason = "";
        e.mommodelnumber2 = "";
        this.$message({ type: "error", message: "不能更换到同一个 ！！！" });
      } else {
        let index = this.tableData2.findIndex((item) => {
          return item.id === e.id;
        });
        this.ToolsandfixturesList.forEach((item2) => {
          if (e.newKcId == item2.kid) {
            this.tableData2[index].mommodelnumber2 = item2.mommodelnumber;
            this.tableData2[index].momunit2 = item2.momunit;
            this.tableData2[index].newToolId = item2.jid;
          }
        });
      }
    },
    del_selectData() {
      let loadingInstance = this.$Loading.service();
      let datas = [];
      this.selectData.forEach((item, index) => {
        datas.push(item.mxid);
      });
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/deleteApplicationData",
          datas
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({ type: "success", message: "删除成功！" });
              setTimeout(() => {
                this.loadData(1);
              }, 300);
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "接口执行失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 查询根据库存id查询库存明细
    getKCMXByKcId() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getKCMXByKcId/" +
            this.selectData[0].kcid
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.grantData = res.data.result || [];
              //  如果有数据则走 唯一编号发放流程 否则走之前的发放流程
              if (this.grantData.length > 0) {
                this.$refs.grantmodal.handchange(true);
              } else {
                this.Borrowingtype=true;return
                this.toolDistribution();
              }
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "根据库存id查询库存明细失败！",
              });
            }
          }
        });
    },
    // 如果没有明细数据 则执行原来的发放流程
    toolDistribution(e) {
      let submitlist = [];
      for (let index = 0; index < this.selectData.length; index++) {
        let item = this.selectData[index];
        submitlist.push({
          momBorrowingStatus:e, //2临借 1长借
          momtypenew: item.momtypenew, //类型
          kcId: item.kcid, //库存ID
          mxId: item.mxid, //明细ID
          mainId: item.mainid, //出入库ID
          applyNumber: Number(item.momnumber), //申请数量
          momNumber: Number(item.ffnumber), //本次下发量
        });
      }
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/toolDistribution",submitlist).then((res) => {
          
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({ type: "success", message: "发放成功！" });
              this.Borrowingtype=false
              setTimeout(() => {
                this.loadData(1);
              }, 300);
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "发放失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 确认发放
    claimConfirmation() { 
      let submitlist = [];
      for (let index = 0; index < this.selectData.length; index++) {
        let item = this.selectData[index];
        submitlist.push({
          momBorrowingStatus:item.momborrowingstatus, //2临借 1长借
          momtypenew: item.momtypenew, //类型
          kcMxId: item.kcmxid, //库存明细ID
          kcId: item.kcid, //库存ID
          mxId: item.mxid, //明细ID
          mainId: item.mainid, //出入库ID
          applyNumber: Number(item.momnumber), //申请数量
          momNumber: Number(item.ffnumber), //本次下发量
        });
      }
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/claimConfirmation",submitlist).then((res) => {
          
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({ type: "success", message: "发放成功！" });
              setTimeout(() => {
                this.loadData(1);
              }, 300);
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "发放失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 确认删除
   deleteApplicationData() { 
      let ids = [];
      for (let index = 0; index < this.selectData.length; index++) {
        let item = this.selectData[index];
        ids.push(item.mxid);
      }
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/deleteApplicationData",ids).then((res) => {
          
          this.$nextTick(() => {loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({ type: "success", message: "删除成功！" });
              setTimeout(() => {
                this.loadData(1);
              }, 300);
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "删除失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 1删除  2发放 
    inspectclick(e) {
      if(e==1){
        this.$confirm("确定要进行删除操作吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
          this.deleteApplicationData(); //确认删除
        }).catch(() => {});
      }else{
         // this.getKCMXByKcId();
         this.$confirm("确定要进行发放操作吗?", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }).then(() => {
          this.claimConfirmation(); //确认发放
        }).catch(() => {});
      }
       
    },
    // 查询货位库存信息数据
    get_getHwAndKqInfo(e) {
      let datas = {
        datalist: [
          {
            name: "momReservoirAreaMessage.momReservoirAreaMessage",
            value: e,
          },
        ],
        IsUsePagination: false,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/dgmomglyjyhwfromz_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          if (res.status == 200) {
            this.getHwAndKqInfoList = res.data.returnValue.result;
          }
        });
    },
    // 发放数量判断
    ffnumber_blur(row) {
      if (Number(row.ffnumber) > Number(row.momphysicalinventory)) {
        this.$message({
          type: "error",
          message: "发放数量不能大于库存数量" + row.momphysicalinventory,
        });
        setTimeout(() => {
          row.ffnumber = row.kffnumber;
        }, 300);
        return;
      }
      if (Number(row.ffnumber) > Number(row.kffnumber)) {
        this.$message({
          type: "error",
          message: "发放数量不能大于可发放数量" + row.kffnumber,
        });
        setTimeout(() => {
          row.ffnumber = row.kffnumber;
        }, 300);
      }
    },
    //分类去重
    uniqueByProperty(arr, prop) {
      return [...new Map(arr.map((item) => [item[prop], item])).values()];
    },
    // 获取分类数据
    get_queryType() {
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/queryType",
          {
            momTypeNew: "",
            isZero: 1,
            cjId:this.Basicinformation.shopId
          }
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
              res.data.result = this.uniqueByProperty(
                res.data.result,
                "mommaterialtype"
              );
              this.checkedList = res.data.result;
            } else {
              this.checkedList = [];
              this.$message({
                type: "error",
                message: res.data.message || "接口执行失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 日期选择
    dateclick_change(e) {
      if (e) {
        if (this.activeName == "0") {
          this.datevalue1 = [
            util.datachange2(e[0]) + " " + "00:00:00",
            util.datachange2(e[1]) + " " + "23:59:59",
          ];
          this.queryVo.startTime = this.datevalue1[0];
          this.queryVo.endTime = this.datevalue1[1];
        } else {
          this.datevalue2 = [
            util.datachange2(e[0]) + " " + "00:00:00",
            util.datachange2(e[1]) + " " + "23:59:59",
          ];
          this.replace.startTime = this.datevalue2[0];
          this.replace.endTime = this.datevalue2[1];
        }
      } else {
        if (this.activeName == "0") {
          this.datevalue1 = "";
          this.queryVo.startTime = "";
          this.queryVo.endTime = "";
        } else {
          this.datevalue2 = "";
          this.replace.startTime = "";
          this.replace.endTime = "";
        }
      }
      this.loadData(1);
    },
    // tab点击切换
    handleClick(e) {
      this.isPagination.pageNumber = 1;
      this.tableData = [];
      this.tableData2 = [];
      this.material_detail = [];
      this.loadData(1);
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },

    //  下拉搜索
    remoteMethod(query) {
      this.getKCDataList(query);
    },
    // 获取 下拉数据方法
    getKCDataList(query) {
      let datas = {
        momModelNumber: query || "", //型号
        isZero: 1, //库存是否为0 （0：否 1： 是）
        currentPage: 1,
        pageSize: 50,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getKCDataList",
          datas
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
              res.data.result.forEach((item, index) => {
                item.mommaterialname2 =
                  item.mommaterialname +
                  "/" +
                  item.mommodelnumber +
                  "/" +
                  item.mommaterialtype;
              });
              this.ToolsandfixturesList = res.data.result || [];
            } else {
              this.ToolsandfixturesList = [];
              this.$message({
                type: "error",
                message: res.data.message || "接口执行失败！" + res.data.code,
              });
            }
          } else {
            this.ToolsandfixturesList = [];
          }
        });
    },

    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      this.queryVo = util.funtrim(this.queryVo);
      this.replace = util.funtrim(this.replace);
      this.material_detail = [];
      let loadingInstance = this.$Loading.service();
      let datas = this.activeName == "0" ? this.queryVo : this.replace;
      if (this.activeName == "1") {
        datas.isZero = this.isZeros == false ? 0 : 1; //库存是否为0 （0：否 1： 是）
        datas.isZero = datas.isZero + "";
      }
      datas.currentPage = this.isPagination.pageNumber;
      datas.pageSize = this.isPagination.pageSize;
      let url = this.activeName == "0" ? "getApplicationList" : "getJYHHList"; //0查询发放的列表 1查询归还更换的列表
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/" +
            url,
          datas
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              if (res.data.result && res.data.result.length > 0) {
                res.data.result.forEach((item, index) => {
                  item.id = util.generateuuid() + index;
                  // 发放的数据处理
                  if (this.activeName == "0") {
                    // 库存数量没有值的时候重置为0
                    item.momphysicalinventory =
                      item.momphysicalinventory == null
                        ? 0
                        : item.momphysicalinventory;
                    //   可发放数量=申请数量-已发放数量
                    (item.kffnumber =
                      Number(item.momnumber) -
                      Number(item.momdistributionnumber)),
                      (item.ffnumber = ""); //输入发放数量的字段
                    //    判断可发放数量小于库存数量的时候 给发放数量付默认值=可发放数量 设置默认值
                    if (
                      Number(item.kffnumber) < Number(item.momphysicalinventory)
                    ) {
                      item.ffnumber = item.kffnumber; //发放数量字段
                    } else {
                      // 否则发放数量等于库存数量
                      item.ffnumber = item.momphysicalinventory;
                    }
                    // 判断是否已发放完成 可发放数量=0 库存数量=0 禁用不允许选中
                    if (
                      item.momdistributionstatus == "2" ||
                      item.kffnumber == 0 ||
                      item.momphysicalinventory == 0
                    ) {
                      item.selectdisable = true;
                    }
                    if (item.momdistributionstatus == "0") {
                      item.handledby = null;
                    }
                    // 如果库存数量为0  可发放数也变成0
                    if (item.momphysicalinventory == 0) {
                      item.kffnumber = 0;
                    }

                     // 设置归还状态 （0：已归还 1：未归还 2：部分归还
                    // 已报废 momscrapquantity  已归还momlendreturnnumber
                    if(item.momscrapquantity+item.momlendreturnnumber==item.momnumber&&item.momnumber>0){
                      item.returnStatus=0
                    }else if(item.momscrapquantity+item.momlendreturnnumber==0){
                      item.returnStatus=1
                    }else{
                      item.returnStatus=2
                    }
                  } else {
                    item.state = 0; //设置状态初始值 0待处理 1已处理
                    if (
                      item.applyreplacementnumber > 0 ||
                      item.applyreturnnumber > 0 ||
                      item.applyscrappingnumber > 0
                    ) {
                      item.state = 0;
                    } else {
                      item.state = 1;
                    }
                    (item.momlendreturnnumber =
                      item.momlendreturnnumber == null
                        ? 0
                        : item.momlendreturnnumber), //已归还数量
                      (item.momscrapquantity =
                        item.momscrapquantity == null
                          ? 0
                          : item.momscrapquantity), //已报废数量
                      (item.momreplacenumber =
                        item.momreplacenumber == null
                          ? 0
                          : item.momreplacenumber), //已更换数量
                      (item.kmomlendreturnnumber =
                        Number(item.momnumber) -
                        Number(item.momlendreturnnumber)); //可归还数量
                    item.kmomscrapquantity =
                      Number(item.momnumber) - Number(item.momscrapquantity); //可报废数量
                    item.kmomscrapquantity =
                      Number(item.kmomscrapquantity) -
                      Number(item.momlendreturnnumber); //可报废数量
                    // 借用/借出数量 -已报废-已归还
                    item.kmomreplacenumber =
                      Number(item.momnumber) -
                      Number(item.momlendreturnnumber) -
                      Number(item.momscrapquantity); //可更换数量
                    item.kmomlendreturnnumber =
                      Number(item.kmomlendreturnnumber) -
                      Number(item.momscrapquantity); //可归还数量
                    // 归还 更换的数据处理 新增字段
                    (item.ckKcID = ""), //出库选择的库存id
                      (item.ckhwID = ""), //出库选择的库存id
                      (item.num = "");
                    (item.hwid = ""), //货位ID
                      (item.kqid = ""), //库区ID
                      (item.replaceReason = ""); //更换原因字段
                  }
                });
              }
              if (this.activeName == "0") {
                this.tableData = res.data.result;
              } else {
                res.data.result.sort((a, b) => {
                  return a.state - b.state;
                });
                this.tableData2 = res.data.result;
              }
              this.isPagination.total = res.data.total;
            } else {
              if (this.activeName == "0") {
                this.tableData = [];
              } else {
                this.tableData2 = [];
              }
              this.$message({
                type: "error",
                message: res.data.message || "接口执行失败！" + res.data.code,
              });
            }
           
            this.getKCDataList();
            this.getDefaultLoginPersonAndTeam(); //获取当前登录人信息
            this.getDefaultCJInfo(); //根据当前登录人查询车间信息
            this.getDefaultCKInfo(); //根据当前登录人查询仓库信息
          }
        });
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
                this.Basicinformation.userId = res.data.data[0].id;
                this.Basicinformation.userName = res.data.data[0].employeename;
              }
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "接口执行失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 根据当前登录人查询仓库信息
    getDefaultCKInfo() {
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCKInfo"
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                this.Basicinformation.ckID = res.data.data[0].id;
                this.Basicinformation.ckName =
                  res.data.data[0].momWarehouseName;
                this.get_warehouse();
              } else {
                this.$message({
                  type: "error",
                  message: "暂无查询到相关仓库信息，请先配置人员辅助信息",
                });
              }
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "接口执行失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 根据当前登录人查询车间信息
    getDefaultCJInfo() {
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo"
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                // this.Basicinformation.shopId = res.data.data[0].id || "";
                this.Basicinformation.shopId =
                  "3192aa47-9441-44ad-b494-87a3d17d3c9a";
                   this.get_queryType(); //获取分类数据
                // this.momFactoryShortName =
                //   res.data.data[0].momFactoryShortName || "";
              } else {
                this.$message({
                  type: "error",
                  message: "暂无查询到相关车间信息，请先配置人员辅助信息",
                });
              }
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "接口执行失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 获取子表数据
    get_detailList(e) {
      let loadingInstance = this.$Loading.service();
      let datas = {
        datalist: [{ name: "ParentID", value: e }],
        IsUsePagination: false,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/gjgzjyhhjllist_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            let arrlist = [];
            if (
              res.data.returnValue.result &&
              res.data.returnValue.result.length > 0
            ) {
              res.data.returnValue.result.forEach((item) => {
                item.momPassOrNotPass = item.momPassOrNotPass || "";
                item.inOrOutStatus = item.inOrOutStatus || "0"; //换入换出状态
                item.momIsReturn = item.momIsReturn || "0"; //归还状态
                item.momIsScrapped = item.momIsScrapped || "0"; //报废状态
                if (
                  item.inOrOutStatus === "0" &&
                  item.momIsReturn === "0" &&
                  item.momIsScrapped === "0"
                ) {
                  arrlist.push(item);
                }
              });
            }
            this.material_detail = arrlist;
          } else {
            this.material_detail = [];
          }
        });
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
    // 归还 更换列表行点击事件
    handleRowClick2(row) {
      if (!row.isChecked) {
        this.tableData2.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
      }
      this.handleRowClickdata = row;
      this.get_detailList(this.handleRowClickdata.mxid);
    },
    // 主列表行点击事件 发放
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
      // this.handleRowClickdata = row;
    },

    // 重置主列表筛选条件
    resetForm() {
      if (this.activeName == "0") {
        this.queryVo = util.resetForm(this.queryVo);
        this.datevalue1 = ""; //选择日期的值
      } else {
        this.isZeros = true;
        this.replace = util.resetForm(this.replace);
        this.datevalue2 = ""; //选择日期的值
      }
      this.loadData(1);
    },
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e;
    },
    // /发放弹窗列表选中的数据
    handleSelectionChange2(e) {
      this.grantdatas = e;
    },
    // 通过弹窗列表1选中的数据
    confirmDataChange1(e) {
      this.confirmData1ids = e;
    },
    // 通过弹窗列表2选中的数据
    confirmDataChange2(e) {
      this.confirmData2ids = e;
    },
  },
};
</script>
<style scoped>
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 15px;
}
.header_view {
  flex-wrap: wrap;
  width: 99%;
  margin: auto;
  padding-top: 10px;
  padding-bottom: 0;
}

.header_view > div {
  margin-right: 20px;
  margin-bottom: 15px;
  align-items: center;
}

.tabview {
  position: absolute;
  top: 0;
  left: 50%;
  transform: translate(-50%, -0%);
}

.el-table__fixed-right {
  height: 100% !important;
}

.el-tree--highlight-current .el-tree-node.is-current > .el-tree-node__content {
  color: #000;
  background-color: var(--Qcolor);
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
  width: 99%;
  margin: auto;
  padding-top: 10px;
  padding-bottom: 0;
}

.header_view > div {
  margin-right: 20px;
  margin-bottom: 15px;
}

.el-table--mini {
  font-size: 13px;
}

.el-table__empty-text {
  line-height: 200px;
}
</style>
