<template>
  <div>
    <!-- 搜索栏-->
    <div
      class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted"
    >
      <div class="fx fx-evenlen" style="width: 100%">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view" style="padding-top: 0">
            <div>
              名称
              <el-input
                style="width: 140px"
                v-model="queryVo.momMaterialName"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="名称"
                size="mini"
              ></el-input>
            </div>
            <div>
              型号/规格
              <el-input
                style="width: 140px"
                v-model="queryVo.momModelNumber"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="型号/规格"
                size="mini"
              ></el-input>
            </div>
            <div>
              物料编码
              <el-input
                style="width: 140px"
                v-model="queryVo.momMaterialCode"
                clearable
                @keyup.enter.native="loadData(1)"
                placeholder="物料编码"
                size="mini"
              ></el-input>
            </div>
            <div class="fx" style="align-items: center">
              <span style="padding-right: 6px">库存不为0</span>
              <el-switch
                @change="isZero_change"
                v-model="queryVo.isZero"
                inactive-color="#dcdfe6"
              >
              </el-switch>
            </div>
            <div class="fx" style="align-items: center">
              <span style="padding-right: 6px">类型</span>
              <el-select
                style="width: 140px"
                v-model="queryVo.momTypeNew"
                @change="momTypeNew_change"
                clearable
                size="mini"
                placeholder="类型"
              >
                <el-option label="工具工装" value="0"></el-option>
                <el-option label="劳保" value="1"></el-option>
              </el-select>
              <!-- <el-switch @change="loadData(1)" v-model="queryVo.isZero" inactive-color="#dcdfe6">
                                </el-switch> -->
            </div>
            <div>
              物料类型
              <el-select
                style="width: 140px"
                v-model="queryVo.mommaterialtype"
                @change="loadData(1)"
                clearable
                size="mini"
                placeholder="物料类型"
              >
                <el-option label="工具" value="工具"></el-option>
                <el-option label="工装" value="工装"></el-option>
                <el-option label="劳保" value="劳保"></el-option>
              </el-select>
              <!-- <el-input style="width: 140px" v-model="queryVo.mommaterialtype" clearable
                                    @keyup.enter.native="loadData(1)" placeholder="物料类型" size="mini"></el-input> -->
            </div>
            <div>
              日期筛选
              <el-date-picker
                @change="dateclick_change" size="mini"
                v-model="datevalue"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
              >
              </el-date-picker>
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
    <div  class="main-table">
    <!-- 主页表格 -->
    <div >
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>106出入库</h4>
        </div>
        <div class="fx fx-group">
          <el-upload
            action
            :limit="1"
            ref="Inventoryref"
            :show-file-list="false"
            :http-request="InventoryImport_change"
            :file-list="InventoryList"
          >
            <el-button size="small"  style="margin-right: 10px;">导入库存</el-button>
          </el-upload>
          <el-button size="small" @click="TemplateDownload"
            >模版下载</el-button
          >
        </div>
      </div>
      <!-- 表格主体  -->
      <div class="table-body fx-fill">
        <div style="display: flex; justify-content: space-between">
          <div class="table_left">
            <div class="table_left_title">
              <el-checkbox
                v-if="cities.length > 0"
                :indeterminate="isIndeterminate"
                v-model="checkAll"
                @change="handleCheckAllChange"
                >全选</el-checkbox
              >
              分类({{ checkedList.length }})
            </div>
            <div style="height: 84%; overflow: auto">
              <div
                v-if="cities.length > 0"
                style="text-align: left; padding: 0 10px"
              >
                <el-checkbox-group
                  v-model="checkedCities"
                  @change="handleCheckedCitiesChange"
                >
                  <el-checkbox v-for="city in cities" :label="city" :key="city">
                    <div style="width: 100px">{{ city }}</div>
                  </el-checkbox>
                </el-checkbox-group>
              </div>
              <div
                v-if="checkedList.length == 0"
                style="color: #999; padding-top: 100px"
              >
                暂无分类数据
              </div>
            </div>
          </div>
          <div style="width: 86.5%">
            <VTable
              :isBorder="true"
              isType="selection"
              @checkbox-change="handleRowClick"
              @handleRowClick="handleRowClick"
              @selection-change="handleSelectionChange"
              @sortchange="sortchange"
              :handleRow="true"
              :Singlerow="true"
              :columns="columns"
              ref="multipleTable"
              height="35vh"
              :table-data="tableData"
              :isPagination="isPagination"
              @handlePageSize="handlePageSize"
              @handlePageNumber="handlePageNumber"
            >
              <template slot="momtypenew" slot-scope="{ row }">
                <span v-if="row.momtypenew == '0'">工具工装</span>
                <span v-else-if="row.momtypenew == '1'">劳保</span>
                <span v-else>暂无类型</span>
              </template>
              <template slot="momphysicalinventory" slot-scope="{ row }">
                <el-input
                  v-model.number="row.momphysicalinventory"
                  @blur="momphysicalinventory_blur(row, 1)"
                  style="width: 98%"
                  placeholder="当前库存数量"
                  size="mini"
                ></el-input>
              </template>
              <!-- 预警库存量 -->
              <template slot="mominventoryalert" slot-scope="{ row }">
                <el-input
                  v-model.number="row.mominventoryalert"
                  @blur="momphysicalinventory_blur(row, 2)"
                  style="width: 98%"
                  placeholder="预警库存量"
                  size="mini"
                ></el-input>
              </template>
              <template slot="action" slot-scope="{ row }">
                <el-button size="small" @click.stop="ViewRecords_change(row, 3)"
                  >出库记录</el-button
                >
                <el-button size="small" @click.stop="ViewRecords_change(row, 1)"
                  >入库记录</el-button
                >
                <el-button
                  size="small"
                  :disabled="!row.momreservoirareaname"
                  @click.stop="ViewRecords_change(row, 2)"
                  >货位调整</el-button
                >
              </template>
            </VTable>
          </div>
        </div>
      </div>
    </div>
    <!-- 申领明细 -->
    <div style="padding-bottom: 20px; width: 98%; margin: auto; position: relative">
      <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>出入库操作</h4>
          <div class="fx">
            <div class="tabsview">
              <el-tabs v-model="activeName" @tab-click="handleClick">
                <el-tab-pane label="入库" name="0"></el-tab-pane>
                <el-tab-pane label="出库" name="1"></el-tab-pane>
                <el-tab-pane label="借用出库" name="2"></el-tab-pane>
              </el-tabs>
            </div>
          </div>
        </div>
        <!-- v-if="activeName=='0'" -->
        <div class="fx">
          <div class="fx" style="padding-right: 10px; align-items: center">
            <span> {{ activeName == "0" ? "入库" : "出库" }}类型：</span>
            <el-select
              style="width: 100px"
              v-model="momTypeNew"
              @change="radio_change"
              size="mini"
              placeholder="类型"
            >
              <el-option label="工具工装" value="0"></el-option>
              <el-option label="劳保" value="1"></el-option>
            </el-select>
          </div>
          <!-- <el-button size="small" @click="inspectclick(1)" v-if="activeName=='0'"
                        :disabled="material_detailids.length == 0">批量绑定货位</el-button> -->
          <!-- <el-button size="small" v-if="activeName=='0'" @click="inspectclick(2)">新增{{momTypeNew=='0'?'工具工装':'劳保入库'}}</el-button> -->
          <el-button size="small" @click="inspectclick(7)"
            >唯一编号{{ activeName == "0" ? "新增" : "出库" }}</el-button
          >
          <el-button
            size="small"
            @click="inspectclick(8)"
            v-if="activeName == '0'"
            :disabled="material_detail1.length == 0 || !digit"
            >确认</el-button
          >
          <el-button
            size="small"
            @click="inspectclick(8)"
            v-if="activeName == '1' || activeName == '2'"
            :disabled="material_detail2.length == 0 || !digit"
            >确认</el-button
          >
          <el-button
            size="small"
            :disabled="selectData.length != 1"
            @click="inspectclick(6)"
            >新增已选择数据</el-button
          >
          <el-button size="small" :disabled="digit" @click="inspectclick(2)"
            >新增</el-button
          >
          <el-button
            size="small"
            @click="inspectclick(3)"
            :disabled="material_detailids.length == 0"
            >删除</el-button
          >
          <el-button
            size="small"
            @click="inspectclick(4)"
            :disabled="material_detailids.length == 0 || digit"
            >{{ activeName == "0" ? "入库" : "出库" }}</el-button
          >
          <el-button size="small" @click="inspectclick(5)"
            >新增基础数据</el-button
          >
        </div>
      </div>
      <!-- 表格主体 -->
      <div v-loading="loading" element-loading-text="加载中...">
        <div v-if="activeName == '0'">
          <VTable
            :isBorder="true"
            :handleRow="false"
            :Singlerow="false"
            isType="selection"
            :columns="material_columns1"
            ref="ELTABLE1"
            height="40vh"
            :table-data="material_detail1"
            @selection-change="handleSelectionChange1"
          >
            <template slot="mommodelnumberid" slot-scope="{ row }">
              <el-select
                v-model="row.mommodelnumberid"
                style="width: 90%"
                @change="mommodelnumber_change(row)"
                filterable size="mini"
                remote
                reserve-keyword
                placeholder="输入型号/规格搜索"
                :remote-method="remoteMethod"
              >
                <el-option
                  v-for="(item) in queryBasicInformationList"
                  :key="item.id"
                  :label="item.mommaterialname2"
                  :value="item.id"
                >
                </el-option>
              </el-select>
            </template>
            <template slot="mommaterialcode" slot-scope="{ row }">
              <el-select
                v-model="row.mommaterialcode"
                style="width: 90%"
                @change="mommodelnumber_change(row, 2)"
                filterable size="mini"
                remote
                reserve-keyword
                placeholder="物料编码搜索"
                :remote-method="remoteMethod"
              >
                <el-option
                  v-for="(item) in queryBasicInformationList"
                  :key="item.mommaterialcode"
                  :label="item.mommaterialcode"
                  :value="item.mommaterialcode"
                >
                </el-option>
              </el-select>
            </template>
            <!-- oninput="value = Number(value) || 0" -->
            <template slot="rknumber" slot-scope="{ row }">
              <el-input
                v-if="digit == true"
                v-model.number="row.rknumber"
                :maxlength="4"
                style="width: 90%"
                clearable
                placeholder="入库数量"
                size="mini"
              ></el-input>
              <el-input
                v-else
                v-model.number="row.rknumber"
                style="width: 90%"
                clearable
                placeholder="入库数量"
                size="mini"
              ></el-input>
            </template>
            <template slot="kqID" slot-scope="{ row }">
              <el-select
                v-model="row.kqID" size="mini"
                @change="warehouseList_change(row)"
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
            </template>
            <!-- @change="getHwAndKqInfoList_change(row)" -->
            <template slot="hwID" slot-scope="{ row }">
              <el-select
                v-model="row.hwID"
                style="width: 90%" size="mini"
                filterable
                placeholder="请选择"
              >
                <el-option
                  v-for="(item) in row.getHwAndKqInfoList"
                  :key="item.id"
                  :label="item.momGoodsAllocation"
                  :value="item.id"
                >
                </el-option>
              </el-select>
            </template>
            <template slot="momremark" slot-scope="{ row }">
              <el-input
                v-model="row.momremark"
                style="width: 90%"
                clearable
                placeholder="备注"
                size="mini"
              ></el-input>
            </template>
          </VTable>
        </div>
        <div v-else>
          <VTable
            :isBorder="true"
            :handleRow="false"
            :Singlerow="false"
            isType="selection"
            :columns="material_columns2"
            ref="ELTABLE1"
            height="40vh"
            :table-data="material_detail2"
            @selection-change="handleSelectionChange2"
          >
            <template slot="mommodelnumberid" slot-scope="{ row }">
              <el-select
                v-model="row.mommodelnumberid"
                style="width: 90%"
                @change="mommodelnumber_change(row)"
                filterable
                remote size="mini"
                reserve-keyword
                placeholder="请选择"
                :remote-method="remoteMethod"
              >
                <el-option
                  v-for="(item) in Toolsandfixturesalaist"
                  :key="item.kid"
                  :label="item.mommaterialname2"
                  :value="item.kid"
                >
                </el-option>
              </el-select>
            </template>
            <template slot="mommaterialname" slot-scope="{ row }">
              <el-select
                v-model="row.mommodelnumberid"
                style="width: 90%" size="mini"
                @change="mommodelnumber_change(row, 2)"
                filterable
                remote
                reserve-keyword
                placeholder="物料名称"
                :remote-method="remoteMethod"
              >
                <el-option
                  v-for="(item) in Toolsandfixturesalaist"
                  :key="item.kid"
                  :label="item.mommaterialname2"
                  :value="item.kid"
                >
                </el-option>
              </el-select>
            </template>
            <template slot="mommaterialcode" slot-scope="{ row }">
              <el-select size="mini"
                v-model="row.mommodelnumberid"
                style="width: 90%"
                @change="mommodelnumber_change(row, 2)"
                filterable
                remote
                reserve-keyword
                placeholder="物料编码搜索"
                :remote-method="remoteMethod"
              >
                <el-option
                  v-for="(item) in Toolsandfixturesalaist"
                  :key="item.kid"
                  :label="item.mommaterialcode2"
                  :value="item.kid"
                >
                </el-option>
              </el-select>
            </template>
            <template slot="rknumber" slot-scope="{ row }">
              <el-input 
                v-model.number="row.rknumber"
                :disabled="!row.wlID||row.momphysicalinventory<1"
                @blur="rknumber_blur(row)"
                :maxlength="4"
                style="width: 90%"
                clearable
                placeholder="出库数量"
                size="mini"
              ></el-input>
            </template>
            <!-- <template slot="hwID" slot-scope="{ row }">
              <el-select
                v-model="row.hwID"
                style="width: 90%"
                disabled
                @change="getHwAndKqInfoList_change(row)"
                filterable
                placeholder="请选择"
              >
                <el-option
                  v-for="(item, index) in getHwAndKqInfoList"
                  :key="item.hwid"
                  :label="item.momgoodsallocation"
                  :value="item.hwid"
                >
                </el-option>
              </el-select>
            </template> -->
            <template slot="OutboundMethod" slot-scope="{ row }">
              <el-select size="mini"
                v-model="row.OutboundMethod"
                style="width: 90%"
                filterable
                placeholder="请选择"
              >
                <el-option label="出库" value="0"></el-option>
                <el-option label="借用出库" value="1"></el-option>
              </el-select>
            </template>
            <template slot="momBorrowingStatus" slot-scope="{ row }">
              <el-select size="mini"
                v-model="row.momBorrowingStatus"
                style="width: 90%"
                filterable
                placeholder="请选择"
              >
                <el-option label="长借" value="1"></el-option>
                <el-option label="临借" value="2"></el-option>
              </el-select>
            </template>
            <template slot="userId" slot-scope="{ row }">
              <el-select size="mini"
                v-model="row.userId"
                style="width: 90%"
                @change="userId_change(row)"
                remote
                reserve-keyword
                :remote-method="(query) => userIdremoteMethod(query, row)"
                filterable
                placeholder="请选择" 
              >
                <el-option
                  v-for="(item, index) in row.userList"
                  :key="index"
                  :label="item.sysOrgName+'_'+item.name"
                  :value="item.uid"
                >
                </el-option>
              </el-select>
            </template>
            <template slot="groupid" slot-scope="{ row }">
              <el-select size="mini"
                v-model="row.groupid"
                style="width: 90%"
                @change="groupid_change(row)"
                filterable
                placeholder="请选择"
              >
                <el-option
                  v-for="(item) in row.groupList"
                  :key="item.id"
                  :label="item.momteamname"
                  :value="item.id"
                >
                </el-option>
              </el-select>
            </template>

            <template slot="momremark" slot-scope="{ row }">
              <el-input
                v-model="row.momremark"
                style="width: 90%"
                clearable
                placeholder="备注"
                size="mini"
              ></el-input>
            </template>
          </VTable>
        </div>
      </div>
    </div>
    </div>
    <!-- 批量绑定货位 -->
    <modals
      ref="modal"
      modal_title="批量绑定货位"
      :disabled="disabled"
      :button_show="true"
      save_title="确 定"
      @cancellation="cancellation"
      top="25vh"
      modal_width="35%"
      @save="saveclick"
    >
      <div>
        <!-- :model="detaildata"  -->
        <el-form label-width="100px" class="fx fx-warp">
          <div style="width: 100%; justify-content: space-between">
            <div class="flex header_view" style="padding-top: 0; width: 100%">
              <div>批量绑定数据：{{ material_detailids.length }} 条</div>
            </div>
            <div class="flex header_view" style="padding-top: 0; width: 100%">
              <div>
                <span style="color: red">*</span> 选择库区：
                <el-select
                  v-model="kqID"
                  style="width: 240px"
                  @change="warehouseList_batch"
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
              <div>
                <span style="color: red">*</span> 选择货位：
                <el-select
                  v-model="hwID"
                  style="width: 240px"
                  filterable
                  clearable
                  placeholder="请选择"
                >
                  <el-option
                    v-for="(item) in getHwAndKqInfoList2"
                    :key="item.id"
                    :label="item.momGoodsAllocation"
                    :value="item.id"
                  >
                  </el-option>
                </el-select>
              </div>
            </div>
          </div>
        </el-form>
      </div>
    </modals>
    <!-- 新增基础数据 -->
    <modals
      ref="AddDatamodal"
      modal_title="新增基础数据"
      :button_show="true"
      save_title="保 存"
      @cancellation="cancellation"
      top="15vh"
      modal_width="40%"
      @save="AddBasicdata_change"
    >
      <div>
        <!-- :model="detaildata"  -->
        <el-form label-width="100px" class="fx fx-warp">
          <div style="width: 100%; justify-content: space-between">
            <div
              class="flex header_view"
              style="padding-top: 0; width: 100%; flex-wrap: wrap"
            >
              <div class="flex" style="align-items: center; width: 100%">
                <div class="popup_title">物料编码/图号：</div>
                <el-input
                  style="width: 60%"
                  v-model="AddDataform.momMaterialCode"
                  clearable
                  placeholder="请输入"
                  size="small"
                ></el-input>
              </div>
              <div class="flex" style="align-items: center; width: 100%">
                <div class="popup_title">物料名称：</div>
                <el-input
                  style="width: 60%"
                  v-model="AddDataform.momMaterialName"
                  clearable
                  placeholder="请输入"
                  size="small"
                ></el-input>
              </div>
              <div class="flex" style="align-items: center; width: 100%">
                <div class="popup_title">物料类型：</div>
                <!-- <el-input
                  style="width: 60%"
                  v-model="AddDataform.momMaterialType"
                  clearable
                  placeholder="请输入"
                  size="small"
                ></el-input> -->
                <el-select
                  style="width: 60%"
                  v-model="AddDataform.momMaterialType"
                  size="mini"
                  placeholder="物料类型："
                >
                  <el-option label="工具" value="工具"></el-option>
                  <el-option label="工装" value="工装"></el-option>
                </el-select>
              </div>
              <div class="flex" style="align-items: center; width: 100%">
                <div class="popup_title">类型：</div>
                <el-select
                  style="width: 60%"
                  v-model="AddDataform.momTypeNew"
                  size="mini"
                  placeholder="单据状态"
                >
                  <el-option label="工具工装" value="0"></el-option>
                  <!-- <el-option label="劳保" value="1"></el-option> -->
                </el-select>
                <!-- <el-input style="width: 60%" v-model="AddDataform.momMaterialType" clearable placeholder="请输入"
                                size="small"></el-input> -->
              </div>
              <div class="flex" style="align-items: center; width: 100%">
                <div class="popup_title">型号/规格：</div>
                <el-input
                  style="width: 60%"
                  v-model="AddDataform.momModelNumber"
                  clearable
                  placeholder="请输入"
                  size="small"
                ></el-input>
              </div>
              <div class="flex" style="align-items: center; width: 100%">
                <div class="popup_title">分类：</div>
                <el-input
                  style="width: 60%"
                  v-model="AddDataform.momType"
                  clearable
                  placeholder="请输入"
                  size="small"
                ></el-input>
              </div>
              <div class="flex" style="align-items: center; width: 100%">
                <div class="popup_title">单位：</div>
                <el-input
                  style="width: 60%"
                  v-model="AddDataform.momUnit"
                  clearable
                  placeholder="请输入"
                  size="small"
                ></el-input>
              </div>
            </div>
          </div>
        </el-form>
      </div>
    </modals>
    <!-- 货位调整弹窗 -->
    <modals
      ref="storagelocationmodal"
      modal_title="货位调整"
      save_title="保 存"
      @save="storagelocationsave"
      @cancellation="cancellation"
      top="4vh"
      modal_width="30%"
    >
      <div class="fx">
        货位：
        <el-select size="mini"
          v-model="storagelocation_value"
          style="width: 80%"
          filterable
          placeholder="请选择"
        >
          <el-option
            v-for="(item) in storagelocationList"
            :key="item.id"
            :label="item.momGoodsAllocation"
            :value="item.id"
          >
          </el-option>
        </el-select>
      </div>
    </modals>
    <!-- 出入库明细数据 -->
    <modals
      ref="Inventorydetailsmodal"
      :modal_title="Recordstitle"
      :button_show="false"
      save_title="保 存"
      @cancellation="cancellation"
      top="4vh"
      modal_width="90%"
    >
      <div>
        <VTable
          :isBorder="true"
          isType=""
          :handleRow="true"
          :Singlerow="true"
          :columns="detailscolumns"
          ref="InventorydetailsTable"
          height="79vh"
          :table-data="InventorydetailsList"
        >
          <template slot="momNumber" slot-scope="{ row }">
            <span>{{ row.uniquenumber ? "1" : row.momNumber }}</span>
          </template>
          <template slot="momDocumentType" slot-scope="{ row }">
            <span v-if="row.momDocumentType == '0'">入库</span>
            <span v-else-if="row.momDocumentType == '1'">出库</span> 
            <!-- <span v-else-if="row.momDocumentType == '1'">劳保</span> -->
            <!-- <span v-else>暂无类型</span> -->
          </template>
          <template slot="momnotes" slot-scope="{ row }">
            <el-input
              v-model="row.momnotes"
              @blur="momnotes_blur(row)"
              style="width: 98%"
              placeholder="备注"
              size="mini"
            ></el-input>
          </template>
        </VTable>
      </div>
    </modals>
    <!-- 唯一编号入库、出库 -->
    <modals
      ref="onlymodal"
      :modal_title="onlymodal_title"
      :disabled="disabled"
      :button_show="true"
      save_title="确 定"
      @cancellation="cancellation(1)"
      top="4vh"
      modal_width="95%"
      @save="onlychange"
    >
      <div>
        <div
          class="flex"
          style="align-items: center; padding-bottom: 10px"
          v-if="activeName == '0'"
        >
          唯一编码：
          <el-input
            style="width: 160px"
            v-model="uniquenumber"
            clearable
            placeholder="唯一编码"
            size="mini"
          ></el-input>
          <el-button
            style="margin-left: 10px"
            :disabled="!uniquenumber"
            @click="BatchModify_change"
            >批量修改</el-button
          >
        </div>
        <div v-if="activeName == '0'">
          <!-- selection @selection-change="handleSelectionChange1"-->
          <VTable
            :isBorder="true"
            :handleRow="false"
            :Singlerow="false"
            isType=""
            :columns="only_columns1"
            ref="ELTABLE3"
            height="62vh"
            :table-data="only_detail1"
          >
            <template slot="mommodelnumberid" slot-scope="{ row }">
              <el-select size="mini"
                v-model="row.mommodelnumberid"
                style="width: 90%"
                disabled
                @change="mommodelnumber_change(row)"
                filterable
                remote
                reserve-keyword
                placeholder="输入型号/规格搜索"
                :remote-method="remoteMethod"
              >
                <el-option
                  v-for="(item) in queryBasicInformationList"
                  :key="item.id"
                  :label="item.mommaterialname2"
                  :value="item.id"
                >
                </el-option>
              </el-select>
            </template>
            <!-- oninput="value = Number(value) || 0" -->

            <template slot="momUniqueNumber" slot-scope="{ row }">
              <el-input 
                v-model="row.momUniqueNumber"
                style="width: 90%"
                clearable
                placeholder="唯一编码"
                size="mini"
              ></el-input>
            </template>
            <template slot="rknumber" slot-scope="{ row }">
              {{ row.rknumber }}
              <!-- <el-input v-model="row.rknumber" maxlength="4" style="width: 90%;" type="number" clearable
                                placeholder="入库数量" size="mini"></el-input> -->
            </template>
            <template slot="kqID" slot-scope="{ row }">
              <el-select
                v-model="row.kqID" size="mini"
                @change="warehouseList_change(row)"
                disabled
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
            </template>
            <!-- @change="getHwAndKqInfoList_change(row)" -->
            <template slot="hwID" slot-scope="{ row }">
              <el-select
                v-model="row.hwID" size="mini"
                style="width: 90%"
                filterable
                placeholder="请选择"
              >
                <el-option
                  v-for="(item) in row.getHwAndKqInfoList"
                  :key="item.id"
                  :label="item.momGoodsAllocation"
                  :value="item.id"
                >
                </el-option>
              </el-select>
            </template>
            <!-- <template slot="momremark" slot-scope="{row}">
                            <el-input v-model="row.momremark" style="width: 90%;" clearable placeholder="备注"
                                size="mini"></el-input>
                        </template> -->
          </VTable>
        </div>
        <div v-else>
          <VTable
            :isBorder="true"
            :handleRow="false"
            :Singlerow="false"
            isType="selection"
            :columns="material_columnsmodal3"
            ref="ELTABLE4"
            height="66vh"
            :table-data="only_detail2"
            @selection-change="handleSelectionChange2"
          >
          </VTable>
        </div>
      </div>
    </modals>
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
import axios from "axios";
export default {
  name: "HomeView",
  components: {
    modals,
    VTable,
  },
  data() {
    return {
      Recordstitle:'', //出入库记录弹窗标题
      storagelocationdata: {}, //点击货位调整的时候 当前这行数据
      storagelocation_value: "", //更换货位弹窗下拉选中的货位id
      storagelocationList: [], //更换货位弹窗下拉选择的数据
      InventoryList: [], //库存导入数据
      checkAll: false,
      checkedCities: [],
      cities: [],
      uniquenumber: "", //唯一编码维护弹窗 批量修改的值
      isIndeterminate: true,
      momTypeNew: "0", //类型  0工具工装 1劳保
      onlymodal_title: "", //唯一编号弹窗标题
      AddDataform: {
        cjId: "", //车间ID
        momTypeNew: "", //类型  0工具工装 1劳保
        momMaterialCode: "", //物料编码/图号
        momMaterialName: "", //物料名称
        momMaterialType: "", //物料类型
        momModelNumber: "", //型号/规格
        momSpecification: "", //规格
        momType: "", //分类
        momUnit: "", //单位
      },
      activeName: "0", //tab切换
      checkedList: [], //分类数据
      showAll: true, //收起/展开图标
      warehouseList: [], //库区下拉数据
      warehouseList2: [],
      handleRowClickdata: {}, //主列表行点击数据
      datevalue: "", //选择日期的值
      getHwAndKqInfoList: [], //获取库区下拉列表
      groupList: [], //班组下拉数据
      // 组列表筛选条件
      queryVo: {
        isSort: false, //是否需要排序
        lastRKTimeSort: "", //最新入库时间排序 降序：DESC  升序：ASC
        lastCKTimeSort: "", //最新出库时间排序 降序：DESC  升序：ASC
        momTypeNew: "", //类型 0工具工装  1劳保
        momMaterialName: "", //工具名称
        momModelNumber: "", //型号/规格
        momType: "", //分类
        hwName: "", //货位
        momMaterialCode: "", //物料编码
        rkStartTime: "",
        rkEndTime: "",
        isZero: false, //库存是否为0 （0：否 1： 是）
      },
      queryBasicInformationList: [], // 工具工装下拉数据
      getHwAndKqInfoList2: [],
      Toolsandfixturesalaist: [], //出库选择工具工装数据
      hwID: "", //弹窗选择的货位ID
      kqID: "", //弹窗选择的库区ID
      detailtableData: [], //弹窗列表数据
      detailtableData_ids: [], // 弹窗列表选中的数据
      WareHousesdata: [], //仓库下拉数据
      momjobnumberdata: [], //工号下拉数据
      mompartsdrawingnumberList: [], //部件图号下拉数据
      tableData: [], //主列表数据
      InventorydetailsList: [], //查看明细弹窗的数据
      material_detail1: [], //子表入库数据
      material_detail2: [], //子表出库数据
      material_detailids: [], // 子表出入库选中的数据
      selectData: [], //主列表选中的数据
      columns: [
         {
          label: "物料编码",
          width: "150",
          prop: "mommaterialcode",
          align: "center",
        },
        {
          label: "名称",
          prop: "mommaterialname",
          width: "150",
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
          label: "当前库存数量",
          width: "120",
          slot: "momphysicalinventory",
          align: "center",
        },
        {
          label: "预警库存量",
          width: "120",
          slot: "mominventoryalert",
          align: "center",
        },
         {
          label: "最近入库日期",
          width: "150",
          sortable: true,
          prop: "momzxrkdocumenttime",
          align: "center",
        },
        {
          label: "上次入库数量",
          width: "120",
          prop: "momzxrknumber",
          align: "center",
        },
       
         {
          label: "最近出库日期",
          width: "150",
          sortable: true,
          prop: "momzxckdocumenttime",
          align: "center",
        },
        {
          label: "出库数量",
          width: "120",
          prop: "momzxcknumber",
          align: "center",
        },
         {
          label: "经手人",
          width: "120",
          prop: "lastchangedby",
          align: "center",
        },
          {
          label: "累计入库",
          width: "120",
          prop: "momljrknumber",
          align: "center",
        },
         {
          label: "累计出库",
          width: "120",
          prop: "momljcknumber",
          align: "center",
        },
       
        {
          label: "分类",
          width: "120",
          prop: "momtype",
          align: "center",
        },
        {
          label: "类型",
          width: "120",
          // prop: 'momTypeNew',
          slot: "momtypenew",
          align: "center",
        },

        {
          label: "物料类型",
          width: "120",
          prop: "mommaterialtype",
          align: "center",
        },
        {
          label: "库区",
          width: "120",
          prop: "momreservoirareaname",
          align: "center",
        },
        {
          label: "货位",
          width: "120",
          prop: "momgoodsallocation",
          align: "center",
        },
        {
          label: "操作",
          width: "290",
          slot: "action",
          fixed: "right",
          align: "center",
        },
      ],
      // 子表表头
      material_columns1: [
        {
          label: "型号/规格",
          prop: "mommodelnumberid",
          slot: "mommodelnumberid",
          width: "200",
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
          width: "190",
          slot: "mommaterialcode",
          align: "center",
        },

        {
          label: "单位",
          prop: "momunit",
          align: "center",
        },
        {
          label: "入库数量",
          prop: "rknumber",
          slot: "rknumber",
          align: "center",
        },
        {
          label: "库区",
          prop: "kqID",
          slot: "kqID",
          align: "center",
        },
        {
          label: "货位",
          prop: "hwID",
          slot: "hwID",
          align: "center",
        },
        {
          label: "备注",
          prop: "momremark",
          width: "180",
          slot: "momremark",
          align: "center",
        },
      ],
      material_columns2: [
        {
          label: "型号/规格",
          prop: "mommodelnumberid",
          slot: "mommodelnumberid",
          width: "200",
          align: "center",
        },
        {
          label: "名称",
          slot: "mommaterialname",
          width: "180",
          align: "center",
        },
        {
          label: "分类",
          prop: "momtype",
          width: "120",
          align: "center",
        },

        {
          label: "物料编码",
          width: "190",
          slot: "mommaterialcode",
          align: "center",
        },

        {
          label: "单位",
          prop: "momunit",
          width: "120",
          align: "center",
        },
        {
          label: "当前库存量",
          width: "150",
          prop: "momphysicalinventory",
          align: "center",
        },
        
     
        {
          label: "出库数量",
          prop: "rknumber",
          slot: "rknumber",
          width: "150",
          align: "center",
        },
        //  {
        //     label: '出库方式',
        //     prop: 'OutboundMethod',
        //     width: '150',
        //     slot: 'OutboundMethod',
        //     align: "center"
        // },
        {
          label: "借用状态",
          prop: "momBorrowingStatus",
          width: "150",
          slot: "momBorrowingStatus",
          align: "center",
        },
        //  {
        //     label: '货位',
        //     prop: 'hwID',
        //     width: '150',
        //     slot: 'hwID',
        //     align: "center"
        // },
        {
          label: "申请人员",
          prop: "userId",
          width: "150",
          slot: "userId",
          align: "center",
        },
        {
          label: "班组",
          prop: "groupid",
          slot: "groupid",
          width: "150",
          align: "center",
        },

        {
          label: "备注",
          prop: "momremark",
          width: "150",
          slot: "momremark",
          align: "center",
        },
      ],

      material_columnsmodal3: [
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
      digit: false, //是否限制输入入库位数
      // 提交的基础信息
      Basicinformation: {
        ckID: "", //仓库id
        ckName: "", //仓库名称
        shopId: "", //车间id
        userId: "", //用户ID
        userName: "", //用户姓名
      },
      // 唯一编号表头
      only_detail1: [],
      only_columns1: [
        {
          label: "唯一编码",
          prop: "momUniqueNumber",
          width: "170",
          slot: "momUniqueNumber",
          align: "center",
        },
        {
          label: "型号/规格",
          prop: "mommodelnumberid",
          width: "280",
          slot: "mommodelnumberid",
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
          prop: "rknumber",
          slot: "rknumber",
          align: "center",
        },
        {
          label: "库区",
          prop: "kqID",
          slot: "kqID",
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
      only_detail2: [],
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
  computed: {
    detailscolumns(){
      return [
        {
          label: "唯一编码",
          prop: "momuniquenumber",
          align: "center",
        },
        {
          label: "名称",
          prop: "momMaterialName",
          align: "center",
        },
        {
          label: "单据编码",
          prop: "momCodeNumber",
          width: "170",
          align: "center",
        },
        {
          label: "物料类型",
          prop: "momMaterialType",
          align: "center",
        },
        {
          label: "规格",
          prop: "momSpecification",
          align: "center",
        },
        {
          label: "单位",
          prop: "momunit",
          align: "center",
        },
        {
          label: "单据类型",
          slot: "momDocumentType",
          align: "center",
        },
        {
          label: "物料分类",
          prop: "momType",
          align: "center",
        },
        {
          label: this.Recordstitle=='出库记录'?"出库数量":"入库数量",
          slot: "momNumber",
          align: "center",
        },
        {
          label: "操作时间",
          prop: "momDocumentTime",
          width: "170",
          align: "center",
        },
        {
          label: "备注",
          slot: "momnotes",
          width: "170",
          align: "center",
        },
      ]
    }
  },
  watch: {},
  mounted() {},
  created() {
    this.get_groupList(); //获取班组信息
    this.getDefaultLoginPersonAndTeam(); //获取当前登录人信息
    this.getDefaultCJInfo(); //根据当前登录人查询车间信息
  },
  methods: {
    // 备注失去聚焦的事件
    momnotes_blur(row) {
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/updateNotes",
          {
            mxId: row.id,
            notes: row.momnotes,
          }
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "备注修改失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 根据用户ID查询班组
    getTeamByUserId(index, row) {
      let userId = '';
      let sysOrgId = '';
      row.userList.forEach((item) => {
        if (row.userId == item.uid) {
          userId = item.id;
          sysOrgId = item.sysOrgId;  //班组ID
        }
      });
      row.groupList = [];
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/commonInterface/commonInterfaceService/getTeamByUserId",
          {
            id: userId,
          }
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.material_detail2[index].groupid = "";
              this.material_detail2[index].teamGroup = "";
              this.material_detail2[index].groupList = [];
              if (res.data.result&&res.data.result.length>0) {
                res.data.result.forEach((item) => {
                  item.uid =util.generateuuid();
                });
                this.material_detail2[index].groupList = res.data.result || [];
                this.material_detail2 = [...this.material_detail2]; // 解构生成新数组
                this.material_detail2[index].groupid = sysOrgId||res.data.result[0].id;
                this.material_detail2[index].teamGroup =
                  res.data.result[0].momteamname;
              }
              // this.material_detail2[index].groupList = res.data.result || [];
              // this.$forceUpdate()
              // console.log('根据用户ID查询班组',this.material_detail2[index].groupList)
            } else {
              this.material_detail2[index].groupList = res.data.result || [];
              this.$message({
                type: "error",
                message: res.data.message || "根据用户ID查询班组失败！",
              });
            }
          }
        });
    },
    // 用户搜索事件
    userIdremoteMethod(query, row) {
      if (query) {
        this.getAllPeople(query, row);
      }
    },
    // 获取已经绑定过班组的用户
    getAllPeople(query, row) {
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/commonInterface/commonInterfaceService/getTeamUserId",
          { userName: query }
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
              res.data.result.forEach((item) => {
                item.uid = util.generateuuid();
              });
              row.userList = res.data.result || [];
            } else {
              row.userList = [];
              this.$message({
                type: "error",
                message: res.data.message || "查询失败！",
              });
            }
          }
        });
    },
    // 1当前库存量  2预警库存量  失去聚焦事件
    momphysicalinventory_blur(row, nums) {
      if (nums == 1) {
        if (row.momphysicalinventory < 0 || row.momphysicalinventory == "") {
          row.momphysicalinventory = row.momphysicalinventory2;
        }
        row.momphysicalinventory+=''
        row.momphysicalinventory = util.trim(row.momphysicalinventory);
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/updateInventory",
            [
              {
                kcId: row.kid,
                momNumber: row.momphysicalinventory,
              },
            ]
          ).then((res) => {
            if (res.status == 200) {
              if (res.data.code == 200) {
              } else {
                row.momphysicalinventory = row.momphysicalinventory2;
                this.$message({
                  type: "error",
                  message:
                    res.data.message || "当前库存量调整失败！" + res.data.code,
                });
              }
            }
          });
      }else{
        if(!row.kid){
          this.$message({
            type: "error",
            message: "此工具暂未入库，请先入库再设置预警库存！",
          });return
        }
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/setInventoryAlert",
              {
                kcId: row.kid,
                momInventoryAlert: row.mominventoryalert,
              }
          ).then((res) => {
            if (res.status == 200) {
              if (res.data.code == 200) {
              } else {
                this.$message({
                  type: "error",
                  message:
                    res.data.message || "预警库存量调整失败！" + res.data.code,
                });
              }
            }
          });
      }
    },
    // 货位调整弹窗确定保存事件
    storagelocationsave() {
      if (!this.storagelocation_value) {
        this.$message({ message: "请选择需要更换的货位", type: "error" });
        return;
      }
      // storagelocationdata
      let data = [
        {
          kcId: this.storagelocationdata.kid,
          ckId: this.Basicinformation.ckID,
          kqId: this.storagelocationdata.momreservoirareaid,
          hwId: this.storagelocation_value,
          workShopId: this.Basicinformation.shopId,
          toolId: this.storagelocationdata.jid,
          number: this.storagelocationdata.momphysicalinventory,
        },
      ];
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/changeLocation",
          data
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
                this.loadData();
              }, 300);
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "货位调整失败！" + res.data.code,
              });
            }
          }
        });
    },
    // 上传图片 请求后台接口
    async InventoryImport(file) {
      let that = this;
      let loadingInstance = that.$Loading.service();
      const formData = new FormData();
      formData.append("files", file.file);
      axios
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/importInventory",
          formData,
          { headers: { "Content-Type": "multipart/form-data" } }
        )
        .then(function (res) {
          that.$nextTick(() => {
            loadingInstance.close();
          });
          that.InventoryList = []; //清空数据
          that.$refs.Inventoryref.clearFiles();
          if (res.status == 200) {
            if (res.data.code == 200) {
              that.$message({ message: "文件上传成功！", type: "success" });
              setTimeout(() => {
                that.loadData(1);
              }, 300);
            } else {
              that.$message({
                message: "文件上传失败！" + res.data.message,
                type: "error",
              });
            }
          }
        })
        .catch(function (err) {
          that.$message({ message: "文件上传失败！", type: "error" });
          that.$nextTick(() => {
            loadingInstance.close();
          });
          that.InventoryList = []; //清空数据
          that.$refs.Inventoryref.clearFiles();
        });
    },
    //点击库存导入按钮
    InventoryImport_change(file) {
      let name = file.file.name.split(".");
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.$message.error("请重新选择xlsx, xls格式的的文件");
        this.InventoryList = []; //清空数据
        return;
      }
      this.InventoryImport(file);
    },
    // 下载模版按钮
    TemplateDownload() {
      let loadingInstance = this.$Loading.service();
      window.open("/clf/web/工具工装库存导入.xlsx");
      setTimeout(() => {
        this.$nextTick(() => {
          loadingInstance.close();
        });
        this.$message.success({ message: "模版下载成功!" });
      }, 500);
    },
    // 批量修改唯一编号
    BatchModify_change() {
      this.$confirm(
        "确定要批量修改唯一编号为 " + this.uniquenumber + " 吗?",
        "提示",
        {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        }
      )
        .then(() => {
          if (this.activeName == "0") {
            this.only_detail1.forEach((item) => {
              item.momUniqueNumber = this.uniquenumber;
            });
          } else {
            this.only_detail2.forEach((item) => {
              item.momUniqueNumber = this.uniquenumber;
            });
          }
          this.uniquenumber = "";
        })
        .catch(() => {});
    },
    // 唯一编号入库、出库弹窗的确定按钮
    onlychange() {
      if (this.activeName == "0") {
        for (let index = 0; index < this.only_detail1.length; index++) {
          if (!this.only_detail1[index].momUniqueNumber) {
            this.$message({
              type: "error",
              message: "请维护第" + Number(index + 1) + "行的唯一编码",
            });
            return;
          }
        }
        const hasDuplicate =
          new Set(this.only_detail1.map((item) => item.momUniqueNumber))
            .size !== this.only_detail1.length;
        if (hasDuplicate) {
          this.$message({
            type: "error",
            message: "唯一编码存在重复值，请检查！",
          });
          return;
        }
        let datas = {
          childList: [],
          ckID: this.Basicinformation.ckID,
          ckName: this.Basicinformation.ckName,
          codeNumber: "",
          id: "",
          momNotes: "",
          shopId: this.Basicinformation.shopId,
          userId: this.Basicinformation.userId,
          userName: this.Basicinformation.userName,
        };
        this.only_detail1.forEach((item) => {
          datas.momTypeNew = this.momTypeNew;
          datas.childList.push({
            hwID: item.hwID,
            kcId: "",
            momUniqueNumber: item.momUniqueNumber,
            kqID: item.kqID,
            momNotes: item.momremark,
            momNumber: Number(item.rknumber),
            wlID: item.wlID,
          });
        });
         let loadingInstance = this.$Loading.service();
        this.$http
          .post(
            "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/saveRKDataWithUniqueNumber",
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
                  this.get_Toolsandfixturesalaist();
                  this.loadData(1);
                }, 300);
              } else {
                this.tableData = [];
                this.$message({
                  type: "error",
                  message: res.data.message || "接口执行失败！",
                });
              }
            } else {
              this.tableData = [];
            }
          });
      } else {
        if (this.material_detailids.length == 0) {
          this.$message({ type: "error", message: "请选择需要出库的数据" });
          return;
        }
        if (
          this.material_detailids.length > this.material_detail2[0].rknumber
        ) {
          this.$message({
            type: "error",
            message:
              "最多选择" + this.material_detail2[0].rknumber + "条数据出库",
          });
          return;
        }
        let datas = {
          childList: [],
          ckID: this.Basicinformation.ckID,
          ckName: this.Basicinformation.ckName,
          codeNumber: "",
          id: "",
          momNotes: "",
          shopId: this.Basicinformation.shopId,
          userId: this.Basicinformation.userId,
          userName: this.Basicinformation.userName,
        };
        if (this.activeName == "1") {
          let kcmxIds = this.material_detailids.map((item) => String(item.id));
          this.material_detail2.forEach((item) => {
            datas.momTypeNew = this.momTypeNew;
            datas.childList.push({
              kcmxIds: kcmxIds, //库存明细ID
              hwID: item.hwID,
              kcId: item.kcId,
              momBorrowingStatus: item.momBorrowingStatus,
              momApplicant: item.momApplicant, //用户
              teamGroup: item.teamGroup, //班组
              kqID: item.kqID,
              momNotes: item.momremark,
              momNumber: Number(item.rknumber),
              momUniqueNumber: "",
              wlID: item.wlID,
            });
          });
        } else {
          this.material_detail2.forEach((item) => {
            datas.momTypeNew = this.momTypeNew;
            this.material_detailids.forEach((item2) => {
              datas.childList.push({
                hwID: item.hwID,
                kcId: item.kcId,
                momBorrowingStatus: item.momBorrowingStatus,
                momApplicant: item.momApplicant, //用户
                teamGroup: item.teamGroup, //班组
                kqID: item.kqID,
                momNotes: item.momremark,
                momNumber: Number(item2.momnumber),
                momUniqueNumber: "",
                wlID: item.wlID,
                kcmxId: item2.id,
              });
            });
          });
        }
         let loadingInstance = this.$Loading.service();
        // 正常唯一编号出库saveCKData  借用出库saveSLData
        let url = this.activeName == "1" ? "saveCKData" : "saveSLData";
        this.$http.post(
            "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/" +
              url,
            datas).then((res) => {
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
                  message: res.data.message || "出库失败！" + res.data.code,
                });
              }
            } else {
              this.tableData = [];
            }
          });
      }
    },
    // 1查看明细按钮  2货位调整 3出库记录
    ViewRecords_change(row, type) {
      this.InventorydetailsList = [];
      if (type == 1) {
        this.Recordstitle="入库记录"
        this.$refs.Inventorydetailsmodal.handchange(true);
        setTimeout(() => {
          this.getRKRecords(row);
        }, 100);
      } else if (type == 2) {
        this.storagelocationdata = row;
        this.storagelocation_value = row.hwid;
        this.$refs.storagelocationmodal.handchange(true);
        setTimeout(() => {
          this.get_storagelocationList(row.momreservoirareaid);
        }, 100);
      }else{
        this.Recordstitle="出库记录"
        this.$refs.Inventorydetailsmodal.handchange(true);
        setTimeout(() => {
          this.getRKRecords(row);
        }, 100);
      }
    },
    // 获取入库,出库记录
    getRKRecords(row,type) {
      let loadingInstance = this.$Loading.service();
      let url=this.Recordstitle=="入库记录"?"getRKRecords":"getCKRecords";
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/"+url+"/" +row.jid).then((res) => {
          this.$nextTick(() => {loadingInstance?.close();});
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.InventorydetailsList = res.data.result || [];
            } else {
              this.InventorydetailsList = [];
              this.$message({
                type: "error",
                message: res.data.message || "记录查询失败！",
              });
            }
          }
        });
    },
  
    handleCheckAllChange(val) {
      this.checkedCities = val ? this.cities : [];
      this.isIndeterminate = false;
      let checkedCities = [];
      this.checkedCities.forEach((item) => {
        this.cities.forEach((item2) => {
          if (item2 == item) {
            checkedCities.push("'" + item2 + "'");
          }
        });
      });
      this.queryVo.momType = checkedCities.join(",");
      this.loadData(1);
    },
    handleCheckedCitiesChange(value) {
      let checkedCount = value.length;
      this.checkAll = checkedCount === this.cities.length;
      this.isIndeterminate =
        checkedCount > 0 && checkedCount < this.cities.length;
      let checkedCities = [];
      this.checkedCities.forEach((item) => {
        this.cities.forEach((item2) => {
          if (item2 == item) {
            checkedCities.push("'" + item2 + "'");
          }
        });
      });
      this.queryVo.momType = checkedCities.join(",");
      this.loadData(1);
    },
    // 选择工具工装 劳保
    radio_change(e) {
      this.material_detail1 = [];
      this.material_detail2 = [];
      let arrlist = [];
      this.warehouseList2.forEach((item) => {
        if (
          this.momTypeNew == "0" &&
          item.momReservoirAreaName.includes("工")
        ) {
          arrlist.push(item);
        }
        if (
          this.momTypeNew == "1" &&
          item.momReservoirAreaName.includes("劳")
        ) {
          arrlist.push(item);
        }
      });
      this.warehouseList = arrlist;
      this.get_queryBasicInformation();
      this.get_Toolsandfixturesalaist();
    },
    // 是否为零事件
    isZero_change() {
      this.get_queryType();
      this.loadData(1);
    },
    // 选择类型
    momTypeNew_change() {
      this.get_queryType();
      this.loadData(1);
    },
    // 新增基础数据保存按钮
    AddBasicdata_change() {
      if (this.AddDataform.momTypeNew == "1") {
        if (!this.AddDataform.momMaterialCode) {
          this.$message({ type: "error", message: "请输入物料编码" });
          return;
        }
        if (!this.AddDataform.momMaterialName) {
          this.$message({ type: "error", message: "请输入物料名称" });
          return;
        }
      } else {
        if (!this.AddDataform.momMaterialType) {
          this.$message({ type: "error", message: "请选择物料类型" });
          return;
        }
        if (!this.AddDataform.momTypeNew) {
          this.$message({ type: "error", message: "请选择类型" });
          return;
        }
        if (!this.AddDataform.momModelNumber) {
          this.$message({ type: "error", message: "请输入型号/规格" });
          return;
        }
        if (!this.AddDataform.momType) {
          this.$message({ type: "error", message: "请输入分类" });
          return;
        }
        if (!this.AddDataform.momUnit) {
          this.$message({ type: "error", message: "请输入单位" });
          return;
        }
      }

      let loadingInstance = this.$Loading.service();
      this.AddDataform.cjId = this.Basicinformation.shopId;
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/addToolBaseData",
          this.AddDataform
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance?.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message({ type: "success", message: "保存成功！" });

              this.cancellation();
              this.get_queryBasicInformation();
              this.get_warehouse(); //刷新库区ID
              this.loadData();
            } else {
              this.$message({
                type: "error",
                message: res.data.message || "接口执行失败！",
              });
            }
          }
        });
    },
    // 出库获取货位
    ckgetHwAndKqInfoList() {
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getHwAndKqInfo/" +
            this.Basicinformation.ckID
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.getHwAndKqInfoList = res.data.result || [];
            } else {
              this.getHwAndKqInfoList = [];
              this.$message({
                type: "error",
                message: res.data.message || "接口执行失败！",
              });
            }
          }
        });
    },
    //   弹窗选择库区事件
    warehouseList_batch(e) {
      this.hwID = "";
      this.getHwAndKqInfoList2 = [];
      this.get_getHwAndKqInfo(e);
    },
    // 选择库区事件
    warehouseList_change(e) {
      let index = this.material_detail1.findIndex((item) => {
        return item.id === e.id;
      });
      this.material_detail1[index].getHwAndKqInfoList = [];
      this.material_detail1[index].hwID = "";

      this.get_getHwAndKqInfo(e.kqID, index);
    },
    // 出库数量判断
    rknumber_blur(row) {
      if (Number(row.rknumber) > Number(row.momphysicalinventory)) {
        this.$message({
          type: "error",
          message: "出库数量不能大于" + row.momphysicalinventory,
        });
        setTimeout(() => {
          row.rknumber = row.momphysicalinventory;
        }, 300);
      }
    },
    // 人员选择事件
    userId_change(row) {
      let index = this.material_detail2.findIndex((item) => {
        return item.id === row.id;
      });
      let [momApplicant] = [""];
      row.userList.forEach((item) => {
        if (row.userId == item.uid) {
          momApplicant = item.name;
        }
      });
      this.material_detail2[index].momApplicant = momApplicant;
      this.getTeamByUserId(index, row);
    },
    // 班组选择事件
    groupid_change(row) {
      let index = this.material_detail2.findIndex((item) => {
        return item.id === row.id;
      });
      if (row.groupid) {
        let [teamGroup, momApplicant] = ["", ""];
        row.groupList.forEach((item) => {
          if (item.id == row.groupid) {
            teamGroup = item.momteamname;
          }
        });
        this.material_detail2[index].teamGroup = teamGroup;
      }
    },
    // 获取班组信息
    get_groupList() {
      let datas = { datalist: [], IsUsePagination: false };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/bzgllist_frm/extension/filter",
          this.$axiosdata(datas)
        )
        .then((res) => {
          if (res.status == 200) {
            this.groupList = res.data.returnValue.result;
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
                message: res.data.info || "接口执行失败！",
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
                let arrList = [];
                res.data.data.forEach((item) => {
                  if (
                    this.Basicinformation.shopId ==
                    item.momAffiliatedFactory.momAffiliatedFactory
                  ) {
                    if (item.momWarehouseName.includes("工")) {
                      arrList.push(item);
                    }
                  }
                });
                if (arrList.length == 0) {
                  this.$message({
                    type: "error",
                    message: "暂无查询到工具工装相关仓库信息",
                  });
                } else {
                  this.Basicinformation.ckID = arrList[0].id;
                  this.Basicinformation.ckName = arrList[0].momWarehouseName;
                  this.get_warehouse();
                  this.ckgetHwAndKqInfoList();
                }
              } else {
                this.$message({
                  type: "error",
                  message: "暂无查询到相关仓库信息，请先配置人员辅助信息",
                });
              }
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "接口执行失败！",
              });
            }
          }
        });
    },
    // 获取库区数据
    get_warehouse(e) {
      const loadingInstance = this.$Loading.service();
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
            loadingInstance?.close(); 
          });
          if (res.status == 200) {
            let arrlist = [];
            res.data.returnValue.result.forEach((item) => {
              if (
                this.momTypeNew == "0" &&
                item.momReservoirAreaName.includes("工")
              ) {
                arrlist.push(item);
              }
              if (
                this.momTypeNew == "1" &&
                item.momReservoirAreaName.includes("劳")
              ) {
                arrlist.push(item);
              }
            });

            this.warehouseList = arrlist;
            this.warehouseList2 = res.data.returnValue.result;
          } else {
            this.warehouseList = [];
          }
        });
    },
    // 根据当前登录人查询车间信息
    getDefaultCJInfo() {
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo").then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                // this.Basicinformation.shopId = res.data.data[0].id || "";
                this.Basicinformation.shopId ="3192aa47-9441-44ad-b494-87a3d17d3c9a";
                setTimeout(() => {
                  this.getDefaultCKInfo(); //根据当前登录人查询仓库信息
                  this.loadData(); //获取主页面数据
                  this.get_queryBasicInformation();
                  this.get_Toolsandfixturesalaist(); //查询出库工具工装下拉数据
                  this.get_queryType(); //获取分类数据方法
                }, 100);
              } else {
                this.$message({
                  type: "error",
                  message: "暂无查询到相关车间信息，请先配置人员辅助信息",
                });
              }
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "接口执行失败！",
              });
            }
          }
        });
    },
    // 主列表更换货位 查询货位库存信息数据
    get_storagelocationList(kqid) {
      let datas = {
        datalist: [
          {
            name: "momReservoirAreaMessage.momReservoirAreaMessage",
            value: kqid,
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
            this.storagelocationList = res.data.returnValue.result || [];
          }
        });
    },
    // 查询货位库存信息数据
    get_getHwAndKqInfo(e, ins) {
      if (!e) return;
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
            if (ins != undefined) {
              this.material_detail1[ins].getHwAndKqInfoList =
                res.data.returnValue.result;
            } else {
              this.getHwAndKqInfoList2 = res.data.returnValue.result;
            }
          }
        });
    },
 
    // 库位下拉选择
    getHwAndKqInfoList_change(e) {
      if (this.activeName == "0") {
        this.getHwAndKqInfoList.forEach((item1) => {
          if (item1.hwid == e.hwID) {
            this.material_detail1.forEach((item) => {
              if (item.id == e.id) {
                item.kqID = item1.kqid;
              }
            });
          }
        });
      } else {
        this.getHwAndKqInfoList.forEach((item1) => {
          if (item1.hwid == e.hwID) {
            this.material_detail2.forEach((item) => {
              if (item.id == e.id) {
                item.kqID = item1.kqid;
              }
            });
          }
        });
      }
    },
    hasDuplicates(arr) {
      let obj = {};
      for (let i = 0; i < arr.length; i++) {
        if (obj[arr[i].mommodelnumberid]) {
          return true;
        } else {
          obj[arr[i].mommodelnumberid] = true;
        }
      }
      return false;
    },
    //工具公装选择事件
    mommodelnumber_change(e, type) {
      if (this.activeName == "0") {
        let ins = this.material_detail1.findIndex((item) => {
          return item.id == e.id;
        });

        this.queryBasicInformationList.forEach((item2) => {
          if (type == 2) {
            if (e.mommaterialcode == item2.mommaterialcode) {
              let item = this.material_detail1[ins];
              item.mommodelnumberid = item2.id;
              item.momphysicalinventory = item2.momphysicalinventory;
              item.mommodelnumber = item2.mommodelnumber;
              item.mommaterialcode = item2.mommaterialcode;
              item.mommaterialname = item2.mommaterialname;
              item.mommaterialtype = item2.mommaterialtype;
              item.momtype = item2.momtype;
              item.momspecification = item2.momspecification;
              item.momunit = item2.momunit;
              item.wlID = item2.id;
            }
          } else {
            if (e.mommodelnumberid == item2.id) {
              let item = this.material_detail1[ins];
              item.momphysicalinventory = item2.momphysicalinventory;
              item.mommodelnumber = item2.mommodelnumber;
              item.mommaterialcode = item2.mommaterialcode;
              item.mommaterialname = item2.mommaterialname;
              item.mommaterialtype = item2.mommaterialtype;
              item.momtype = item2.momtype;
              item.momspecification = item2.momspecification;
              item.momunit = item2.momunit;
              item.wlID = item2.id;
            }
          }
        });
      } else {
        if (!e.mommodelnumberid && type != 2) {
          e.momphysicalinventory = "";
          e.mommodelnumberid = "";
          e.rknumber = "";
          e.momphysicalinventory = "";
          e.mommodelnumber = "";
          e.mommaterialcode = "";
          e.mommaterialname = "";
          e.mommaterialtype = "";
          e.momtype = "";
          e.momspecification = "";
          e.momunit = "";
          e.wlID = "";
          e.hwID = "";
          e.kqID = "";
          e.kcId = "";
          this.$message({
            type: "error",
            message: "数据的kid为空，无法选择！！！",
          });
          return;
        }
        if (this.hasDuplicates(this.material_detail2) == true) {
          e.mommodelnumberid = "";
          e.rknumber = "";
          e.momphysicalinventory = "";
          e.mommodelnumber = "";
          e.mommaterialcode = "";
          e.mommaterialname = "";
          e.mommaterialtype = "";
          e.momtype = "";
          e.momspecification = "";
          e.momunit = "";
          e.wlID = "";
          e.hwID = "";
          e.kqID = "";
          e.kcId = "";
          this.$message({
            type: "error",
            message: "不能选择重复的型号/规格！！！",
          });
        } else {
          this.Toolsandfixturesalaist.forEach((item2) => {
            this.material_detail2.forEach((item, index) => {
              // if(type==2){
              //     if (e.mommaterialcode == item2.mommaterialcode) {
              //       let item = this.material_detail2[index];
              //       item.mommodelnumberid=item2.kid;
              //       item.momphysicalinventory = item2.momphysicalinventory;
              //       item.mommodelnumber = item2.mommodelnumber;
              //       item.mommaterialcode = item2.mommaterialcode;
              //       item.mommaterialname = item2.mommaterialname;
              //       item.mommaterialtype = item2.mommaterialtype;
              //       item.momtype = item2.momtype;
              //       item.momspecification = item2.momspecification;
              //       item.momunit = item2.momunit;
              //       (item.wlID = item2.jid), (item.hwID = item2.hwid); //货位ID
              //       item.kqID = item2.momreservoirareaid; //库区ID
              //       item.kcId = item2.kid; //库存ID
              //     }
              // }else{
              if (item.mommodelnumberid == item2.kid) {
                // this.material_detail2[index].rknumber=item2.momphysicalinventory
                item.momphysicalinventory = item2.momphysicalinventory;
                item.mommodelnumber = item2.mommodelnumber;
                item.mommaterialcode = item2.mommaterialcode;
                item.mommaterialname = item2.mommaterialname;
                item.mommaterialtype = item2.mommaterialtype;
                item.momtype = item2.momtype;
                item.momspecification = item2.momspecification;
                item.momunit = item2.momunit;
                (item.wlID = item2.jid), (item.hwID = item2.hwid); //货位ID
                item.kqID = item2.momreservoirareaid; //库区ID
                item.kcId = item2.kid; //库存ID
              }
              // }
            });
          });
        }
      }
    },
    // 工具工装下拉搜索
    remoteMethod(query) {
      if (this.activeName == "0") {
        this.get_queryBasicInformation(query);
      } else {
        this.get_Toolsandfixturesalaist(query);
      }
    },
    // 工具工装选择事件
    checked_change(e) {
      let checkedList = [];
      this.checkedList.forEach((item) => {
        if (item.checked == true) {
          checkedList.push("'" + item.mommaterialtype + "'");
        }
      });
      this.queryVo.momType = checkedList.join(",");
      this.loadData(1);
    },
    // 获取分类数据
    get_queryType() {
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/queryType",
          {
            momTypeNew: this.queryVo.momTypeNew,
            cjId: this.Basicinformation.shopId,
            isZero: this.queryVo.isZero == false ? 0 : 1, //库存是否为0 （0：否 1： 是）
          }
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
              let cities = [];
              if (res.data.result && res.data.result.length > 0) {
                res.data.result.forEach((item) => {
                  item.checked = false;
                  cities.push(item.mommaterialtype);
                });
              }
              this.cities = cities;
              this.checkedList = res.data.result;
            } else {
              this.checkedList = [];
              this.$message({
                type: "error",
                message: res.data.message || "接口执行失败！",
              });
            }
          }
        });
    },
    // 获取工具工装下拉数据
    get_queryBasicInformation(e, ins) {
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/queryBasicInformation",
          {
            currentPage: 1,
            momModelNumber: e,
            cjId: this.Basicinformation.shopId,
            momTypeNew: this.momTypeNew,
            pageSize: 100,
          }
        )
        .then((res) => {
          if (res.status == 200) {
            if (res.data.code == 200) {
              if (res.data.result && res.data.result.length > 0) {
                res.data.result.forEach((item) => {
                  item.mommaterialname2 =
                    item.mommodelnumber +
                    "/" +
                    item.mommaterialname +
                    "/" +
                    item.momtype;
                });
              }
              this.queryBasicInformationList = res.data.result;
            } else {
              this.queryBasicInformationList = [];
              this.$message({
                type: "error",
                message: res.data.message || "接口执行失败！",
              });
            }
          }
        });
    },
    // tab切换事件
    handleClick(e) {
      // console.log(e)
    },
    // 选择筛选日期
    dateclick_change(e) {
      if (e) {
        this.queryVo.rkStartTime = util.datachange2(e[0]) + " " + "00:00:00";
        this.queryVo.rkEndTime = util.datachange2(e[1]) + " " + "23:59:59";
      } else {
        this.queryVo.rkStartTime = "";
        this.queryVo.rkEndTime = "";
      }
      this.loadData(1);
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },

    // 查看弹窗弹窗取消
    cancellation(e) {
      this.hwID = "";
      this.kqID = "";
      // 清空新增基础数据
      this.AddDataform = util.resetForm(this.AddDataform);
      this.$refs.modal.handchange(false);
      this.$refs.AddDatamodal.handchange(false);
      // 查看明细数据
      this.InventorydetailsList = [];
      this.$refs.Inventorydetailsmodal.handchange(false);
      // 唯一编号清空
      this.$refs.onlymodal.handchange(false);
      this.only_detail1 = [];
      this.only_detail2 = [];
      // if(e!=1){
      this.material_detail1 = [];
      this.material_detail2 = [];
      //  this.digit=false
      // }
      this.digit = false;
      //   清空关闭货位调整弹窗以及数据
      this.$refs.storagelocationmodal.handchange(false);
      this.storagelocationList = [];
    },
    // 批量编辑货位弹窗确定
    saveclick(e) {
      if (!this.kqID) {
        this.$message({ type: "error", message: "请选择库区！" });
        return;
      }
      if (!this.hwID) {
        this.$message({ type: "error", message: "请选择货位！" });
        return;
      }
      this.material_detailids.forEach((item) => {
        item.hwID = this.hwID;
        item.kqID = this.kqID;
        item.getHwAndKqInfoList = this.getHwAndKqInfoList2;
      });
      this.cancellation();
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1;
      }
      this.queryVo = util.funtrim(this.queryVo);
      this.handleRowClickdata = {};
      let queryVo = this.queryVo;
      let datas = {
        cjId: this.Basicinformation.shopId,
        momMaterialType: queryVo.mommaterialtype, //物料类型
        momMaterialCode: queryVo.momMaterialCode, //物料编码
        momTypeNew: queryVo.momTypeNew,
        momMaterialName: queryVo.momMaterialName, //工具名称
        momModelNumber: queryVo.momModelNumber, //型号/规格
        momType: queryVo.momType, //分类
        hwName: queryVo.hwName, //货位
        rkStartTime: queryVo.rkStartTime,
        rkEndTime: queryVo.rkEndTime,
        isZero: queryVo.isZero == false ? 0 : 1, //库存是否为0 （0：否 1： 是）
        currentPage: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize,
        isSort: queryVo.isSort, //是否需要排序
        lastRKTimeSort: queryVo.lastRKTimeSort, //最新入库时间排序 降序：DESC  升序：ASC
        lastCKTimeSort: queryVo.lastCKTimeSort, //最新出库时间排序 降序：DESC  升序：ASC
      };
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getKCDataList",
          datas
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance?.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              res.data.result.forEach((item, index) => {
                item.momphysicalinventory = item.momphysicalinventory || 0;
                item.momphysicalinventory2 = item.momphysicalinventory;
                item.id = util.generateuuid() + index;
                item.mommaterialname2 =
                  item.mommodelnumber +
                  "/" +
                  item.mommaterialname +
                  "/" +
                  item.mommaterialtype +
                  "/" +
                  item.momphysicalinventory;
              });
              this.tableData = res.data.result || [];
              this.isPagination.total = Number(res.data.total);
            } else {
              this.tableData = [];
              this.isPagination.total = 0;
              this.$message({
                type: "error",
                message: res.data.message || "接口执行失败！",
              });
            }
          } else {
            this.tableData = [];
          }
        });
    },
    // 获取出库工具工装下拉数据
    get_Toolsandfixturesalaist(query) {
      let datas = {
        cjId: this.Basicinformation.shopId,
        momModelNumber: query || "", //型号/规格
        isZero: 0, //库存是否为0 （0：否 1： 是）
        currentPage: 1,
        pageSize: 50,
        momTypeNew: this.momTypeNew,
        type: "ck",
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
                item.id = util.generateuuid() + index;
                item.mommaterialname2 =
                  item.mommodelnumber +
                  "/" +
                  item.mommaterialname +
                  "/" +
                  item.momtype +
                  "/" +
                  item.momphysicalinventory;
                item.mommaterialcode2 =
                  item.mommaterialcode +
                  "/" +
                  item.mommodelnumber +
                  "/" +
                  item.mommaterialname;
              });
              this.Toolsandfixturesalaist = res.data.result || [];
            } else {
              this.Toolsandfixturesalaist = [];
              this.$message({
                type: "error",
                message: res.data.message || "接口执行失败！",
              });
            }
          } else {
            this.Toolsandfixturesalaist = [];
          }
        });
    },
    // 1批量绑定货位 2新增 3删除 4入库出库 5新增基础数据 6新增已选择数据 7唯一编号新增 8入库，出库唯一编号弹窗打开
    inspectclick(e, isdigit) {
      if (e == 1) {
        this.get_getHwAndKqInfo();
        this.$refs.modal.handchange(true);
      } else if (e == 2) {
        if (isdigit) {
          this.digit = true;
        } else {
          this.digit = false;
        }
        if (this.activeName == "0") {
          for (let index = 0; index < this.material_detail1.length; index++) {
            let item = this.material_detail1[index];
            if (!item.mommodelnumberid) {
              this.$message({
                type: "error",
                message: "请选择第" + Number(index + 1) + "行的型号/规格",
              });
              return;
            }
            if (item.rknumber === "") {
              this.$message({
                type: "error",
                message: "请输入第" + Number(index + 1) + "行的入库数量",
              });
              return;
            }
            // if (item.rknumber === null || item.rknumber === undefined || item.rknumber === '') {
            //   this.$message({
            //     type: "error",
            //     message: "第" + Number(index + 1) + "行的入库数量不能为空",
            //   });
            //   return;
            // }
            if (item.rknumber <= 0 && this.digit) {
              this.$message({
                type: "error",
                message: "第" + Number(index + 1) + "行的入库数量不能小于等于0",
              });
              return;
            }
            // if (!this.material_detail1[index].kqID) {
            //     this.$message({ type: 'error', message: '请选择第' + Number(index + 1) + '行的货位' }); return
            // }
          }
        }
        if (this.activeName == "1") {
          for (let index = 0; index < this.material_detail2.length; index++) {
            let item = this.material_detail2[index];
            if (!item.mommodelnumberid) {
              this.$message({
                type: "error",
                message: "请选择第" + Number(index + 1) + "行的型号/规格",
              });
              return;
            }
            if (item.rknumber === "") {
              this.$message({
                type: "error",
                message: "请输入第" + Number(index + 1) + "行的入库数量",
              });
              return;
            }
            if (item.rknumber <= 0) {
              this.$message({
                type: "error",
                message: "第" + Number(index + 1) + "行的出库数量不能小于等于0",
              });
              return;
            }
            if (!item.kqID) {
              this.$message({
                type: "error",
                message: "请选择第" + Number(index + 1) + "行的货位",
              });
              return;
            }
            if (item.momBorrowingStatus == "") {
              this.$message({
                type: "error",
                message: "请选择第" + Number(index + 1) + "行的借用状态",
              });
              return;
            }
            // 如果班组 用户都没选  备注必填
            if (!item.groupid && !item.userId) {
              if (!item.momremark) {
                this.$message({ type: "error", message: "请输入备注" });
                return;
              }
            }
          }
          this.get_Toolsandfixturesalaist();
        }
        // this.get_getHwAndKqInfo();
        if (this.warehouseList.length == 0) {
          this.$message({
            type: "error",
            message:
              this.momTypeNew == "0"
                ? "未维护工具库区数据！"
                : "未维护劳保库区数据！",
          });
          return;
        }
        let datas = {
          getHwAndKqInfoList: [],
          id: util.generateuuid(),
          mommaterialname: "", //工具工装名称
          mommaterialtype: "", //分类
          mommaterialcode: "", //物料编码
          momspecification: "", //规格
          mommodelnumberid: "", //型号/规格id
          mommodelnumber: "", //型号/规格
          momunit: "", //单位
          groupid: "", //班组ID
          userId: "", //用户ID
          momphysicalinventory: 0, //当前库存量
          teamGroup: "", //班组名称
          momApplicant: "", //用户姓名
          userList: [], // 用户下拉数据
          rknumber: "", //入库出库数量
          kqID: "", //库区ID this.warehouseList[0].id
          hwID: "", //货位id 出库的时候获取主列表当前选中数据的货位id
          momremark: "", //备注
        };
        if (this.activeName == "0") {
          this.material_detail1.push(datas);
        } else {
          datas.momBorrowingStatus = ""; //借用状态
          this.material_detail2.push(datas);
        }
      } else if (e == 3) {
        this.$confirm("确定要将已选中的数据删除吗？", "温馨提示", {
          confirmButtonText: "确定",
          cancelButtonText: "取消",
          type: "warning",
        })
          .then(() => {
            if (this.activeName == "0") {
              this.material_detail1.forEach((item, index) => {
                this.material_detailids.forEach((item2, index2) => {
                  if (item.id == item2.id) {
                    this.material_detail1.splice(
                      index,
                      this.material_detailids.length
                    );
                  }
                });
              });
            }
            if (this.activeName == "1" || this.activeName == "2") {
              this.material_detail2.forEach((item, index) => {
                this.material_detailids.forEach((item2, index2) => {
                  if (item.id == item2.id) {
                    this.material_detail2.splice(
                      index,
                      this.material_detailids.length
                    );
                  }
                });
              });
            }
            this.digit = false;
            this.$message({ type: "success", message: "删除成功!" });
          })
          .catch(() => {});
      } else if (e == 4) {
        for (let index = 0; index < this.material_detailids.length; index++) {
          let item = this.material_detailids[index];
          if (!item.mommodelnumberid) {
            this.$message({ type: "error", message: "请选择型号/规格" });
            return;
          }
          if (item.rknumber === "") {
            if (this.activeName == "0") {
              this.$message({ type: "error", message: "请输入入库数量" });
              return;
            } else {
              this.$message({ type: "error", message: "请输入出库数量" });
              return;
            }
          }
          if (this.activeName != "0") {
            if (item.rknumber <= 0) {
              this.$message({
                type: "error",
                message: "出库数量不能小于等于0",
              });
              return;
            }
          }
          if (item.rknumber <= 0 && this.digit && this.activeName == "0") {
            this.$message({ type: "error", message: "入库数量不能小于等于0" });
            return;
          }
          // if (item.rknumber === null || item.rknumber === undefined || item.rknumber === '') {
          //   this.$message({
          //     type: "error",
          //     message: "第" + Number(index + 1) + "行的入库数量不能为空",
          //   });
          //   return;
          // }
          if (!item.kqID) {
            this.$message({ type: "error", message: "请选择库区" });
            return;
          }
          if (this.activeName == "0" && !item.hwID) {
            this.$message({ type: "error", message: "请选择货位" });
            return;
          }
          if (this.activeName != "0") {
            if (item.momBorrowingStatus == "") {
              this.$message({
                type: "error",
                message: "请选择第" + Number(index + 1) + "行的借用状态",
              });
              return;
            }
            // 如果班组 用户都没选  备注必填
            if (!item.groupid && !item.userId) {
              if (!item.momremark) {
                this.$message({ type: "error", message: "请输入备注" });
                return;
              }
            }
          }
        }
        let datas = {
          childList: [],
          ckID: this.Basicinformation.ckID,
          ckName: this.Basicinformation.ckName,
          codeNumber: "",
          id: "",
          momNotes: "",
          shopId: this.Basicinformation.shopId,
          userId: this.Basicinformation.userId,
          userName: this.Basicinformation.userName,
        };
        if (this.activeName == "0") {
          this.material_detail1.forEach((item) => {
            datas.momTypeNew = this.momTypeNew;
            datas.childList.push({
              hwID: item.hwID,
              kcId: "",
              kqID: item.kqID,
              momNotes: item.momremark,
              momNumber: Number(item.rknumber),
              wlID: item.wlID,
            });
          });
          this.$Loading.service();
          this.$http
            .post(
              "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/saveRKData",
              datas
            )
            .then((res) => {
              let loadingInstance = this.$Loading.service();
              this.$nextTick(() => {
                loadingInstance.close();
              });
              if (res.status == 200) {
                if (res.data.code == 200) {
                  this.$message({ type: "success", message: res.data.message });
                  this.material_detail1 = [];
                  this.get_Toolsandfixturesalaist();
                  setTimeout(() => {
                    this.loadData(1);
                  }, 300);
                } else {
                  this.tableData = [];
                  this.$message({
                    type: "error",
                    message: res.data.message || "接口执行失败！",
                  });
                }
              } else {
                this.tableData = [];
              }
            });
        } else {
          this.material_detail2.forEach((item) => {
            datas.momTypeNew = this.momTypeNew;
            // 出库 借用出库
            if (this.activeName == "1") {
              datas.childList.push({
                hwID: item.hwID,
                kcId: item.kcId,
                momBorrowingStatus: item.momBorrowingStatus,
                momApplicant: item.momApplicant, //用户
                teamGroup: item.teamGroup, //班组
                kqID: item.kqID,
                momNotes: item.momremark,
                momNumber: Number(item.rknumber),
                wlID: item.wlID,
              });
            } else {
              datas.childList.push({
                hwID: item.hwID,
                kcId: item.kcId,
                momBorrowingStatus: item.momBorrowingStatus,
                momApplicant: item.momApplicant, //用户
                teamGroup: item.teamGroup, //班组
                kqID: item.kqID,
                momNotes: item.momremark,
                momNumber: Number(item.rknumber),
                wlID: item.wlID,
              });
            }
          });
          let url = this.activeName == "1" ? "saveCKData" : "saveDCKDataApp";
          this.$Loading.service();
          this.$http
            .post(
              "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/" +
                url,
              datas
            )
            .then((res) => {
              let loadingInstance = this.$Loading.service();
              this.$nextTick(() => {
                loadingInstance.close();
              });
              // console.log('出库',res)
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
                    message: res.data.message || "接口执行失败！",
                  });
                }
              } else {
                this.tableData = [];
              }
            });
        }
      } else if (e == 5) {
        this.AddDataform.momTypeNew = "0";
        this.$refs.AddDatamodal.handchange(true);
        return;
      } else if (e == 6) {
        this.digit = false;
        let datalist = [];
        this.selectData.forEach((item) => {
          datalist.push({
            getHwAndKqInfoList: [],
            id: util.generateuuid(),
            mommaterialname: "", //工具工装名称
            mommaterialtype: "", //分类
            mommaterialcode: item.mommaterialcode, //物料编码
            momspecification: "", //规格
            mommodelnumberid: "", //型号/规格id
            mommodelnumber: "", //型号/规格
            momunit: "", //单位
            groupid: "", //班组ID
            userId: "", //用户ID
            momphysicalinventory: 0, //当前库存量
            teamGroup: "", //班组名称
            momApplicant: "", //用户姓名
            userList: [], // 用户下拉数据
            rknumber: "", //入库出库数量
            // kqID: this.warehouseList[0].id, //库区ID
            // hwID: "", //货位id
            kqID:
              this.activeName == "1"
                ? this.selectData[0].momreservoirareaid
                : "", //库区ID this.warehouseList[0].id
            hwID: this.activeName == "1" ? this.selectData[0].hwid : "", //货位id 出库的时候获取主列表当前选中数据的货位id
            wlID: item.jid,
            momremark: "", //备注})
          });
        });
        if (this.activeName == "0") {
          datalist.forEach((item1) => {
            this.$http
              .post(
                "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/queryBasicInformation",
                {
                  currentPage: 1,
                  momModelNumber: item1.mommaterialcode,
                  cjId: this.Basicinformation.shopId,
                  momTypeNew: this.momTypeNew,
                  pageSize: 100,
                }
              )
              .then((res) => {
                if (res.status == 200) {
                  if (res.data.code == 200) {
                    if (res.data.result && res.data.result.length > 0) {
                      this.queryBasicInformationList = res.data.result;
                      res.data.result.forEach((item) => {
                        item1.momtype = item.momtype;
                        item.mommaterialname2 =
                          item.mommodelnumber +
                          "/" +
                          item.mommaterialname +
                          "/" +
                          item.momtype;
                        item1.mommaterialname = item.mommaterialname;
                        item1.mommaterialtype = item.mommaterialtype;
                        item1.mommodelnumber = item.mommodelnumber;
                        item1.momunit = item.momunit;
                        item1.mommodelnumberid = item.id;
                      });
                    }
                  }
                }
              });
          });
          this.material_detail1 = datalist;
        } else {
          datalist.forEach((item1) => {
            let datas = {
              cjId: this.Basicinformation.shopId,
              momModelNumber: item1.mommaterialcode || "", //型号/规格
              isZero: 1, //库存是否为0 （0：否 1： 是）
              currentPage: 1,
              pageSize: 50,
              type: "ck",
            };
            this.$http
              .post(
                "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getKCDataList",
                datas
              )
              .then((res) => {
                // console.log('获取出库工具工装下拉数据',res)
                if (res.status == 200) {
                  if (res.data.code == 200) {
                    res.data.result.forEach((item, index) => {
                      item.id = util.generateuuid() + index;
                      item.mommaterialname2 =
                        item.mommodelnumber +
                        "/" +
                        item.mommaterialname +
                        "/" +
                        item.momtype +
                        "/" +
                        item.momphysicalinventory;
                    });
                    res.data.result.forEach((item) => {
                      this.Toolsandfixturesalaist = res.data.result;
                      item1.mommodelnumberid = item.kid;
                      item1.kid = item.kid;
                      item1.momphysicalinventory = item.momphysicalinventory;
                      item1.mommodelnumber = item.mommodelnumber;
                      item1.mommaterialcode = item.mommaterialcode;
                      item1.mommaterialname = item.mommaterialname;
                      item1.mommaterialtype = item.mommaterialtype;
                      item1.momtype = item.momtype;
                      item1.momspecification = item.momspecification;
                      item1.momunit = item.momunit;
                      (item1.wlID = item.jid), (item1.hwID = item.hwid); //货位ID
                      item1.kqID = item.momreservoirareaid; //库区ID
                      item1.kcId = item.kid; //库存ID
                    });
                  }
                }
              });
          });
          this.material_detail2 = datalist;
        }
      } else if (e == 7) {
        if (this.activeName == "0") {
          if (this.material_detail1.length == 0) {
            this.inspectclick(2, true);
            return;
          } else {
            this.$message({
              type: "error",
              message:
                "只需要新增一条数据，选择规格/型号，再维护一下入库数量，点击确认！",
            });
            return;
          }
        } else {
          if (this.material_detail2.length == 0) {
            this.inspectclick(2, true);
            return;
          } else {
            this.$message({
              type: "error",
              message:
                "只需要新增一条数据，选择规格/型号，再维护一下出库库数量,班组，申请人，点击确认！",
            });
            return;
          }
        }
      } else if (e == 8) {
        if (this.activeName == "0") {
          let arrlist = [];
          for (let index = 0; index < this.material_detail1.length; index++) {
            let item = this.material_detail1[index];
            item.momUniqueNumber = "";
            if (index < 1) {
              if (!item.mommodelnumberid) {
                this.$message({
                  type: "error",
                  message: "请选择第" + Number(index + 1) + "行的型号/规格",
                });
                return;
              }
              // if (item.rknumber === "") {
              //   this.$message({
              //     type: "error",
              //     message: "请输入第" + Number(index + 1) + "行的入库数量",
              //   });
              //   return;
              // }
              if (
                item.rknumber === null ||
                item.rknumber === undefined ||
                item.rknumber === ""
              ) {
                this.$message({
                  type: "error",
                  message: "第" + Number(index + 1) + "行的入库数量不能为空",
                });
                return;
              }

              if (item.rknumber <= 0 && this.digit) {
                this.$message({
                  type: "error",
                  message:
                    "第" + Number(index + 1) + "行的入库数量不能小于等于0",
                });
                return;
              }
              if (!item.kqID) {
                this.$message({ type: "error", message: "请选择库区" });
                return;
              }
              if (this.activeName == "0" && !item.hwID) {
                this.$message({ type: "error", message: "请选择货位" });
                return;
              }
            }
          }
          let rknumber = this.material_detail1[0].rknumber;
          for (let index = 0; index < rknumber; index++) {
            arrlist.push(this.material_detail1[0]);
          }
          this.onlymodal_title = "唯一编号新增";
          this.$refs.onlymodal.handchange(true);
          this.only_detail1 = arrlist.map((item) => ({ ...item, rknumber: 1 }));
        } else {
          for (let index = 0; index < this.material_detail2.length; index++) {
            let item = this.material_detail2[index];
            item.momUniqueNumber = "";
            if (index < 1) {
              if (!item.mommodelnumberid) {
                this.$message({
                  type: "error",
                  message: "请选择第" + Number(index + 1) + "行的型号/规格",
                });
                return;
              }
              if(item.momphysicalinventory<1){
                 this.$message({
                  type: "error",
                  message: "第" + Number(index + 1) + "行的库存数量为0，请重新选择",
                });
                return;
              }
              if (item.rknumber === "") {
                this.$message({
                  type: "error",
                  message: "请输入第" + Number(index + 1) + "行的出库数量",
                });
                return;
              }
              if (item.rknumber <= 0) {
                this.$message({
                  type: "error",
                  message:
                    "第" + Number(index + 1) + "行的出库数量不能小于等于0",
                });
                return;
              }

              if (item.momBorrowingStatus == "") {
                this.$message({
                  type: "error",
                  message: "请选择第" + Number(index + 1) + "行的借用状态",
                });
                return;
              }
              // 如果班组 用户都没选  备注必填
              if (!item.groupid && !item.userId) {
                if (!item.momremark) {
                  this.$message({ type: "error", message: "请输入备注" });
                  return;
                }
              }
            }
          }
          this.onlymodal_title = this.activeName == "1" ? "出库" : "借用出库";
          this.$refs.onlymodal.handchange(true);
          setTimeout(() => {
            this.get_KCMXByKcId();
          }, 100);
        }
      }
      if (e != 3 && e != 8 && e != 4) {
        this.loadData();
      }
    },
    // 获取唯一编号出库弹窗列表数据
    get_KCMXByKcId() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getKCMXByKcId/" +
            this.material_detail2[0].kcId
        )
        .then((res) => {
          
          this.$nextTick(() => {
            loadingInstance?.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.only_detail2 = res.data.result || [];
            } else {
              this.only_detail2 = [];
            }
          }
        });
    },
    // 主列表排序事件
    sortchange(e) {
      if (e) {
        if (e.prop == "momzxrkdocumenttime") {
          this.queryVo.lastCKTimeSort = "";
          if (e.order) {
            this.queryVo.lastRKTimeSort =
              e.order == "ascending" ? "ASC" : "DESC";
            this.queryVo.isSort = true;
          } else {
            this.queryVo.isSort = false;
            this.queryVo.lastRKTimeSort = "";
          }
        } else {
          this.queryVo.lastRKTimeSort = "";
          if (e.order) {
            this.queryVo.lastCKTimeSort =
              e.order == "ascending" ? "ASC" : "DESC";
            this.queryVo.isSort = true;
          } else {
            this.queryVo.isSort = false;
            this.queryVo.lastCKTimeSort = "";
          }
        }
      }
      this.loadData(1);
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
    // 底部入库列表选中的数据
    handleSelectionChange1(e) {
      this.material_detailids = e;
    },
    // 底部出库列表选中的数据
    handleSelectionChange2(e) {
      this.material_detailids = e;
    },

    // 弹窗列表选中的数据
    handleSelectionChangedetail(e) {
      this.detailtableData_ids = e;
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
    },
  },
};
</script>
<style scoped>
::v-deep .el-dialog__body {
  padding: 15px !important;
}
.popup_title {
  width: 165px;
  font-weight: 600;
  text-align: right;
}

::v-deep .el-tabs__item.is-active {
  color: var(--color) !important;
}

::v-deep .el-tabs__active-bar {
  background-color: var(--color) !important;
}

.tabsview {
  position: absolute;
  top: 18px;
  left: 30%;
  transform: translate(-50%, -50%);
}

/* switch 开关样式 */
::v-deep .el-switch.is-checked .el-switch__core {
  background-color: var(--color) !important;
  border: 1px solid var(--color) !important;
}

.table_left_view {
  text-align: left;
  padding: 2px 10px 2px 20px;
}

.table_left_title {
  padding: 10px;
  font-weight: 500;
  font-size: 15px;
  text-align: left;
}

.table_left {
  width: 12%;
  border: 1px solid #ebeef5;
  height: 39vh;
  overflow: auto;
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
