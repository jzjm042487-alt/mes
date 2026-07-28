<template>
  <el-dialog
    title="焊缝编号"
    :close-on-click-modal="false"
    :visible.sync="dialogVisible"
    width="95%"
    top="4vh"
    :z-index="999"
    :before-close="handleClose"
  >
    <div class="harderview">
      <div>工号：{{ formInline.momJobNumber }}</div>
      <div>部件图号：{{ formInline.momPartsDrawingNumber }}</div>
      <div>部件名称：{{ formInline.momPartsDrawingName }}</div>
      <div>项目名称：{{ formInline.momProjectName }}</div>
      <div>部件类型：{{ formInline.partTypeName }}</div>
      <div v-if="activeName!='5'">
        是否水压：
        <el-select
          placeholder="是否水压" size="mini"
          style="width: 140px"
          v-model="formInline.hasHydraulic"
        >
          <el-option label="是" value="0"> </el-option>
          <el-option label="否" value="1"> </el-option>
        </el-select>
      </div>
      <div v-if="activeName=='5'">
        探伤方法：
            <el-select size="mini" style="width:220px"
              filterable multiple
              clearable
              v-model="batchTsMethod"
            >
              <el-option
                v-for="(item, indekey) in tsfsList"
                :key="item.momTsMethod"
                :label="item.momTsMethod"
                :value="item.momTsMethod"
              >
              </el-option>
            </el-select>
      </div>
      <div v-if="activeName=='5'">
        检验标准：
            <el-select  filterable multiple style="width:260px" clearable v-model="batchqcStandardId"  size="mini" placeholder="检验标准"  >
                  <el-option
                    v-for="opt in yjyzzjyfromtab"
                    :key="opt.id"
                    :label="opt.momLLevelCode"
                    :value="opt.id"
                  ></el-option>
          </el-select>
      </div>
      <div v-if="activeName=='5'"><el-button type="primary" size="mini" @click="batchUpdate2">批量修改</el-button></div>
    </div>
    <el-divider></el-divider>
    <div class="fx-b-c"  v-if="activeName!='5'">
      <!-- <div class="fx" style="align-items: baseline">
        <span class="f-title-icon f-text-orna-manage">
          <i class="f-icon f-icon-page-title-administer"></i>
        </span>
        <h4>焊缝编号</h4>
      </div> -->
      <div style="position: relative;display: flex;" >
        <div style="padding-right: 10px;" v-if="activeName=='0'||activeName=='2'||activeName=='4'">
          比例字段：
          <el-select
            placeholder="比例字段" size="mini"
            style="width: 240px" filterable multiple collapse-tags
            v-model="procedureSamplingProportionname"
          >
            <el-option v-for="(item,index) in procedureSamplingProportionList"  :key="index" :label="item.name1" :value="item.value1"> </el-option>
          </el-select>
        </div>
        <div style="padding-right: 10px;" v-if="activeName=='0'||activeName=='2'||activeName=='4'">
          比例：
          <el-input size="mini"
                clearable type="number"
                placeholder="比例" maxlength="3"
                style="width: 100px"
                v-model.trim="procedureSamplingProportion"
              ></el-input>
        </div>
         <div style="padding-right: 10px;" v-if="activeName=='0'||activeName=='2'||activeName=='4'">
          标准字段：
          <el-select size="mini"
            placeholder="标准字段"
            style="width: 240px" filterable multiple collapse-tags
            v-model="standardIdname"
          >
            <el-option v-for="(item,index) in procedureSamplingProportionList"  :key="index" :label="item.name2" :value="item.value2"> </el-option>
          </el-select>
        </div>
        <div style="padding-right: 10px;" v-if="activeName=='0'||activeName=='2'||activeName=='4'">
          标准：
          <el-select 
                  filterable 
                  style="width: 140px" 
                  clearable 
                  v-model="standardId" 
                  size="mini"
                  placeholder="检验标准" 
                >
                  <el-option
                    v-for="opt in yjyzzjyfromtab"
                    :key="opt.id"
                    :label="opt.momLLevelCode"
                    :value="opt.id"
                  ></el-option>
          </el-select>
          <!-- <el-input
                clearable type="number"
                placeholder="比例" max="3"
                style="width: 100px"
                v-model.trim="standardIdname"
              ></el-input> -->
        </div>
         <div style="display: flex;align-items: center;">
           <button
            class="btn bgcolor"
            style="margin-right: 10px"
            v-preventReClick
            @click="batchupdate"
          >
            批量修改
          </button>
          <button
            class="btn bgcolor"
            style="margin-right: 10px"
            v-preventReClick
            @click="openPlatform"
          >
            简图上传
          </button>
          <button
            class="btn bgcolor"
            style="margin-right: 10px"
            v-preventReClick
            @click="innerVisible = true"
          >
            焊缝图
          </button>
        <!-- <button class="btn  bgcolor" style="margin-right: 10px;" v-preventReClick @click="SynchronousWelding"
          :loading="loading">同步焊缝</button> -->
        <button
          v-if="activeName == '2'"
          style="margin-right: 10px"
          class="btn bgcolor"
          v-preventReClick
          @click="add"
        >
          新 增
        </button>

        <div v-show="activeName == '3'" class=" fx">
          <label>选择模板:</label>
          <el-select
            v-model="formInline.templateId"
            placeholder="选择模板"
            clearable
            filterable
            style="width: 200px; margin-right: 10px"
            @change="loadFcgData"
          >
            <el-option
              v-for="item in templateList"
              :key="item.id"
              :label="item.momFormInfo"
              :value="item.id"
            >
            </el-option>
          </el-select>
          <button
            style="margin-right: 10px"
            class="btn bgcolor"
            v-preventReClick
            @click="addRow"
          >
            新增行
          </button>
        </div>
         </div>
      </div>
    </div>
    <el-divider  v-if="activeName!='5'"></el-divider>
    <el-tabs @tab-click="tabChange" type="card" v-model="activeName">
      <el-tab-pane label="备料焊缝" name="0">
        <!-- 1. 先判断数据是否加载完成，避免空渲染 -->
        <div v-if="!tableData.length && !loading" :style="{height: tableheight}" style="text-align: center;padding:30px 0" class="empty-tip">
          暂无备料焊缝数据
        </div>

        <preparation-weld-el-table
          v-else-if="activeName === '0'"
          ref="tableDataref"
          weld-tab-type="preparation"
          :data="tableData"
          :height="tableheight"
          :loading="loading"
          :columns="columns"
          :row-key="getRowKey"
          :welding-method-options="weldingMethodOptions"
          :sketch0-options="queryFlawDetectionSketch0"
          :sketch1-options="queryFlawDetectionSketch1"
          :standard-options="cachedStandardOptions"
          :standard-label-map="standardLabelMap"
          :sketch0-label-map="sketch0LabelMap"
          :sketch1-label-map="sketch1LabelMap"
          @selection-change="handleSelectionChange"
          @load-sketch0="visiblechange0(true)"
          @load-sketch1="visiblechange1(true)"
          @load-bz="(row, prop) => handleSelectVisibleChange(row, prop, 'bz')"
          @number-input="handleNumberInput"
          @number-keypress="onlyNumberKeyPress"
          @view="view_change"
        />
      </el-tab-pane>
      <el-tab-pane label="附件焊缝" name="1">
        <VTable isType="selection" @selection-change="handleSelectionChange"
          :isBorder="true"
          :loading="loading"
          :columns="columns2"
          :table-data="tableData2"
          :height="tableheight"
        >
          <template slot-scope="{ row, index }" slot="weldNum">
            <el-input size="mini"
              style="width: 98%"
              v-model.number="row.weldNum"
              placeholder="焊缝条数"
            ></el-input>
          </template>
          <template slot-scope="{ row, index }" slot="groovePicId">
            <el-select
              filterable size="mini"
              clearable
              @visible-change="visiblechange0"
              v-model="row.groovePicId"
            >
              <el-option
                v-for="(item, indekey) in queryFlawDetectionSketch0"
                :key="item.id"
                :label="item.momDiagramName"
                :value="item.id"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="weldPicId">
            <el-select
              filterable size="mini"
              clearable
              @visible-change="visiblechange1"
              v-model="row.weldPicId"
            >
              <el-option
                v-for="(item, indekey) in queryFlawDetectionSketch1"
                :key="item.id"
                :label="item.momDiagramName"
                :value="item.id"
              >
              </el-option>
            </el-select>
          </template>
          <template
            slot-scope="{ row, index }"
            slot="flawDetectProcessCode"
          >
            <span v-if="row.modifiable == 1">{{
              row.flawDetectProcessCode
            }}</span>
            <el-select size="mini"
              v-model="row.flawDetectProcessCode"
              value-key="id"
              placeholder="探伤工序"
              clearable
              filterable
              @change="ProcessFormat(row, index)"
              v-else
            >
              <el-option
                v-for="item in ProcessOpt"
                :key="item.id"
                :label="item.momProcessName"
                :value="item"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="qcStandardsName">
            <span v-if="row.modifiable == 1">{{ row.qcStandardsName }}</span>
            <el-select
              v-model="row.qcStandardsName"
              value-key="id" size="mini"
              placeholder="检验标准"
              clearable
              filterable
              @change="qcStandardFormat(row, index)"
              v-else
            >
              <el-option
                v-for="item in qcStandardOpt"
                :key="item.id"
                :label="item.momLLevelCode"
                :value="item"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row }" slot="samplingRatio">
            <span v-if="row.modifiable == 1">{{ row.samplingRatio }}</span>
            <el-input
              v-else size="mini"
              v-model="row.samplingRatio"
              @change="ratioFormat(row)"
              placeholder="探伤比例(%)"
              clearable
            ></el-input>
          </template>
          <template slot-scope="{ row, index }" slot="remark">
            <el-input size="mini"
              style="width: 98%"
              v-model="row.remark"
              placeholder="备注"
            ></el-input>
          </template>
          <template slot-scope="{ row, index }" slot="action">
            <el-button @click.stop="tableData2del(index)" size="mini" type="danger"
              >删除</el-button
            >
          </template>
        </VTable>
      </el-tab-pane>
      <el-tab-pane label="常规焊缝" name="2">
        <VTable
          :isBorder="true" isType="selection" @selection-change="handleSelectionChange"
          :loading="loading"
           ref="tableData3ref"
          :columns="columns3Conf"
          :table-data="tableData3"
          :height="tableheight"
        >
        <template slot-scope="{ row, index }" slot="weldCode"> 
            <el-input style="width:98%"
              clearable
              size="mini"
              v-model="row.weldCode"
              placeholder="请输入"
            ></el-input>
        </template>
        <template slot-scope="{ row, index }" slot="sonMetalDiameter"> 
            <el-input
              clearable
              size="mini"
              v-model="row.sonMetalDiameter"
              placeholder="请输入"
            ></el-input>
        </template>
         <template slot-scope="{ row, index }" slot="sonMetalThickness"> 
            <el-input
              clearable
              size="mini"
              v-model="row.sonMetalThickness"
              placeholder="请输入"
            ></el-input>
        </template>
        <template slot-scope="{ row, index }" slot="baseMetalDiameter"> 
            <el-input
              clearable
              size="mini"
              v-model="row.baseMetalDiameter"
              placeholder="请输入"
            ></el-input>
        </template>
         <template slot-scope="{ row, index }" slot="baseMetalThickness"> 
            <el-input
              clearable
              size="mini"
              v-model="row.baseMetalThickness"
              placeholder="请输入"
            ></el-input>
        </template>
          <template slot-scope="{ row, index }" slot="groovePicId">
            <el-select
              filterable
              clearable
              @visible-change="visiblechange0"
              v-model="row.groovePicId"
            >
              <el-option
                v-for="(item, indekey) in queryFlawDetectionSketch0"
                :key="item.id"
                :label="item.momDiagramName"
                :value="item.id"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="weldPicId">
            <el-select
              filterable
              clearable
              @visible-change="visiblechange1"
              v-model="row.weldPicId"
            >
              <el-option
                v-for="(item, indekey) in queryFlawDetectionSketch1"
                :key="item.id"
                :label="item.momDiagramName"
                :value="item.id"
              >
              </el-option>
            </el-select>
          </template>
          <template
            slot-scope="{ row, index }"
            v-for="conf in columnsConf"
            :slot="conf.slot"
          >
            <!-- <el-select
              filterable
              clearable
              v-model="row[conf.prop]"
              v-if="conf.type === 'selectgx'"
              @visible-change="(val) => setgxRowOpt(row, index, val)"
              style="width: 150px"
            >
              <el-option
                v-for="item in row.gxOpt"
                :key="item.id"
                :label="item.momProcessName"
                :value="item.id"
              >
              </el-option>
            </el-select> -->
            <span v-if="conf.type === 'selectbz'&&!row[conf.prop]" @click="row[conf.prop]=row.bzOpt.length>0?row.bzOpt[0].id:null">维护</span>
            <el-select
              v-if="conf.type === 'selectbz'&&row[conf.prop]"
              filterable
              style="width: 150px"
              clearable
              v-model="row[conf.prop]"
              placeholder="检验标准"
              :popper-append-to-body="true"
              size="mini"
              @visible-change="(val) => setbzRowOpt(row, index, val)"
              @change="handleMaintainClick(row, conf.prop)"
            >
            <!-- (row.bzOpt || yjyzzjyfromtab) -->
              <el-option
                v-for="item in row.bzOpt "
                :key="item.id"
                :label="item.momLLevelCode"
                :value="item.id"
              >
              </el-option>
            </el-select>

            <el-input
              v-else-if="conf.type === 'number'"
              clearable
              size="mini"
              @input="handleNumberInput(row, conf.prop, $event)"
              @keypress="onlyNumberKeyPress"
              v-model="row[conf.prop]"
              placeholder="请输入"
            ></el-input>
          </template>
        </VTable>
      </el-tab-pane>
      <el-tab-pane label="非常规焊缝" name="3">
        <VTable
          :isBorder="true"
          :loading="loading" :handleRow="false"
          isType="selection" @selection-change="handleSelectionChange"
          :columns="columns4Conf"
          :table-data="tableData4"
          :height="tableheight"
        >
          <template
            v-for="conf in columns4"
            slot-scope="{ row, index }"
            :slot="conf.slot"
          >
            <el-input style="width:98%" size="small" v-model="row[conf.prop]" placeholder="请输入"></el-input>
          </template>
          <template slot-scope="{ row, index }" slot="groovePicId">
            <el-select size="mini" style="width:98%"
              filterable 
              clearable
              @visible-change="visiblechange0"
              v-model="row.groovePicId"
            >
              <el-option
                v-for="(item, indekey) in queryFlawDetectionSketch0"
                :key="item.id"
                :label="item.momDiagramName"
                :value="item.id"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="weldPicId">
            <el-select
              filterable size="mini" style="width:98%"
              clearable
              @visible-change="visiblechange1"
              v-model="row.weldPicId"
            >
              <el-option
                v-for="(item, indekey) in queryFlawDetectionSketch1"
                :key="item.id"
                :label="item.momDiagramName"
                :value="item.id"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="samplingProportion"
          >
            <el-input style="width:98%"
            v-model.number="row.samplingProportion"
              clearable
              size="mini"
              maxlength="3"
            />
          </template>
           <template slot-scope="{ row, index }" slot="qcStandardId">
            <el-select size="mini" style="width:98%"
              filterable 
              clearable
              v-model="row.qcStandardId"
            >
              <el-option
                    v-for="opt in yjyzzjyfromtab"
                    :key="opt.id"
                    :label="opt.momLLevelCode"
                    :value="opt.id"
                  ></el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="act_slot">
            <el-button type="danger" @click.stop="removeRow(index)">删除</el-button>
          </template>
        </VTable>
      </el-tab-pane>
      <el-tab-pane label="固定焊缝" name="4">
        <!-- 1. 先判断数据是否加载完成，避免空渲染 -->
        <div v-if="!tableDataFixed.length && !loading" :style="{height: tableheight}" style="text-align: center;padding: 30px 0;" class="empty-tip">
          暂无固定焊缝数据
        </div>
        <preparation-weld-el-table
          v-else-if="activeName === '4'"
          ref="tableDataref2"
          weld-tab-type="fixed"
          :data="tableDataFixed"
          :height="tableheight"
          :loading="loading"
          :columns="columnsFixed"
          :row-key="getRowKey"
          :welding-method-options="weldingMethodOptions"
          :sketch0-options="queryFlawDetectionSketch0"
          :sketch1-options="queryFlawDetectionSketch1"
          :standard-options="cachedStandardOptions"
          :standard-label-map="standardLabelMap"
          :sketch0-label-map="sketch0LabelMap"
          :sketch1-label-map="sketch1LabelMap"
          @selection-change="handleSelectionChange"
          @load-sketch0="visiblechange0(true)"
          @load-sketch1="visiblechange1(true)"
          @load-bz="(row, prop) => handleSelectVisibleChange(row, prop, 'bz')"
          @number-input="handleNumberInput"
          @number-keypress="onlyNumberKeyPress"
          @view="view_change"
        />
      </el-tab-pane>
      <el-tab-pane label="成排/火工/绕焊" name="5">
        <div style="font-weight: 600;padding: 5px 0;">成排弯</div>
        <VTable isType="selection" ref="tableData51ref" @selection-change="tableData51SelectionChange"
          :isBorder="true" :handleRow="false" 
          :columns="columns51Conf" height="23vh"
          :table-data="tableData51"
        >
          <template slot-scope="{ row, index }" slot="flawNode">
            <el-select size="mini" style="width:98%"
              filterable
              clearable
              v-model="row.flawNode"
            >
              <el-option
                v-for="(item, indekey) in tsjdList"
                :key="item.momTsNode"
                :label="item.momTsNode"
                :value="item.momTsNode"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="flawType">
            <el-select size="mini" style="width:98%"
              filterable multiple
              clearable
              v-model="row.flawType"
            >
              <el-option
                v-for="(item, indekey) in tsfsList"
                :key="item.momTsMethod"
                :label="item.momTsMethod"
                :value="item.momTsMethod"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="samplingProportion">
              <el-input @input="(val) => filterNumber(val, row, 2,'samplingProportion')" :data-row="row" maxlength="6"
                        style="width: 98%" v-model ="row.samplingProportion" clearable placeholder="比例"
                        size="mini"></el-input>
          </template>
           <template slot-scope="{ row, index }" slot="flawNode02">
            <el-select size="mini" style="width:98%"
              filterable
              clearable
              v-model="row.flawNode02"
            >
              <el-option
                v-for="(item, indekey) in tsjdList"
                :key="item.momTsNode"
                :label="item.momTsNode"
                :value="item.momTsNode"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="flawType02">
            <el-select size="mini" style="width:98%"
              filterable multiple
              clearable
              v-model="row.flawType02"
            >
              <el-option
                v-for="(item, indekey) in tsfsList"
                :key="item.momTsMethod"
                :label="item.momTsMethod"
                :value="item.momTsMethod"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="samplingProportion02">
              <el-input @input="(val) => filterNumber(val, row, 2,'samplingProportion02')" :data-row="row" maxlength="6"
                        style="width: 98%" v-model ="row.samplingProportion02" clearable placeholder="比例2"
                        size="mini"></el-input>
          </template>
           <template slot-scope="{ row, index }" slot="qcStandardId">
            <el-select  filterable collapse-tags style="width: 98%" multiple clearable @change="qcStandardIdChange(row)" v-model="row.qcStandardId"  size="mini" placeholder="检验标准"  >
                  <el-option
                    v-for="opt in yjyzzjyfromtab"
                    :key="opt.id"
                    :label="opt.momLLevelCode"
                    :value="opt.id"
                  ></el-option>
          </el-select>
          </template>
        </VTable>
        <div style="font-weight: 600;padding: 5px 0;">火工弯</div>
         <VTable isType="selection" ref="tableData52ref" @selection-change="tableData52SelectionChange"
          :isBorder="true" :handleRow="false" 
          :columns="columns52Conf" height="23vh"
          :table-data="tableData52"
        >
         <template slot-scope="{ row, index }" slot="flawNode">
            <el-select size="mini" style="width:98%"
              filterable
              clearable
              v-model="row.flawNode"
            >
              <el-option
                v-for="(item, indekey) in tsjdList"
                :key="item.momTsNode"
                :label="item.momTsNode"
                :value="item.momTsNode"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="flawType">
            <el-select size="mini" style="width:98%"
              filterable multiple
              clearable
              v-model="row.flawType"
            >
              <el-option
                v-for="(item, indekey) in tsfsList"
                :key="item.momTsMethod"
                :label="item.momTsMethod"
                :value="item.momTsMethod"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="samplingProportion">
              <el-input @input="(val) => filterNumber(val, row, 2,'samplingProportion')" :data-row="row" maxlength="6"
                        style="width: 98%" v-model ="row.samplingProportion" clearable placeholder="比例1"
                        size="mini"></el-input>
          </template>
           <template slot-scope="{ row, index }" slot="flawNode02">
            <el-select size="mini" style="width:98%"
              filterable
              clearable
              v-model="row.flawNode02"
            >
              <el-option
                v-for="(item, indekey) in tsjdList"
                :key="item.momTsNode"
                :label="item.momTsNode"
                :value="item.momTsNode"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="flawType02">
            <el-select size="mini" style="width:98%"
              filterable multiple
              clearable
              v-model="row.flawType02"
            >
              <el-option
                v-for="(item, indekey) in tsfsList"
                :key="item.momTsMethod"
                :label="item.momTsMethod"
                :value="item.momTsMethod"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="samplingProportion02">
              <el-input @input="(val) => filterNumber(val, row, 2,'samplingProportion02')" :data-row="row" maxlength="6"
                        style="width: 98%" v-model ="row.samplingProportion02" clearable placeholder="比例2"
                        size="mini"></el-input>
          </template>
          <template slot-scope="{ row, index }" slot="qcStandardId">
            <el-select  filterable  style="width: 98%" collapse-tags multiple clearable @change="qcStandardIdChange(row)" v-model="row.qcStandardId"  size="mini" placeholder="检验标准"  >
                  <el-option
                    v-for="opt in yjyzzjyfromtab"
                    :key="opt.id"
                    :label="opt.momLLevelCode"
                    :value="opt.id"
                  ></el-option>
          </el-select>
          </template>
        </VTable>
         <div style="font-weight: 600;padding: 5px 0;">绕焊</div>
         <VTable isType="selection" ref="tableData53ref" @selection-change="tableData53SelectionChange"
          :isBorder="true" :handleRow="false" 
          :columns="columns53Conf" height="23vh"
          :table-data="tableData53"
        >
          <template slot-scope="{ row, index }" slot="flawNode">
            <el-select size="mini" style="width:98%"
              filterable
              clearable
              v-model="row.flawNode"
            >
              <el-option
                v-for="(item, indekey) in tsjdList"
                :key="item.momTsNode"
                :label="item.momTsNode"
                :value="item.momTsNode"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="flawType">
            <el-select size="mini" style="width:98%"
              filterable multiple
              clearable
              v-model="row.flawType"
            >
              <el-option
                v-for="(item, indekey) in tsfsList"
                :key="item.momTsMethod"
                :label="item.momTsMethod"
                :value="item.momTsMethod"
              >
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="qcStandardId">
            <el-select  filterable  style="width: 98%" collapse-tags multiple clearable @change="qcStandardIdChange(row)"  v-model="row.qcStandardId"  size="mini" placeholder="检验标准"  >
                  <el-option
                    v-for="opt in yjyzzjyfromtab"
                    :key="opt.id"
                    :label="opt.momLLevelCode"
                    :value="opt.id"
                  ></el-option>
          </el-select>
          </template>
           <template slot-scope="{ row, index }" slot="samplingProportion">
              <el-input @input="(val) => filterNumber(val, row, 2,'samplingProportion')" :data-row="row" maxlength="6"
                        style="width: 98%" v-model ="row.samplingProportion" clearable placeholder="抽检比例"
                        size="mini"></el-input>
          </template>
        </VTable>
      </el-tab-pane>
    </el-tabs>
    <span slot="footer" class="dialog-footer">
      <el-button type="warning" v-if="activeName != '4' && activeName != '5'" :loading="loading"  @click="revokehandle">撤回</el-button>
      <el-button type="" @click="handleClose">取 消</el-button>
      <el-button type="primary" @click="saveclick" :loading="loading">保 存</el-button>
    </span>
    <el-dialog
      width="30%"
      title="内层 Dialog"
      :visible.sync="innerVisible"
      append-to-body
    >
      <el-upload
        action="https://jsonplaceholder.typicode.com/posts/"
        list-type="picture-card"
        :on-preview="handlePictureCardPreview"
        :on-remove="handleRemove"
      >
        <i class="el-icon-plus"></i>
      </el-upload>
    </el-dialog>
    <!-- pdf列表 -->
    <el-dialog
      title="排料图查看"
      :visible.sync="pdfshow"
      append-to-body
      :close-on-click-modal="false"
      top="4vh"
      center
      width="60%"
      :before-close="pdfshowclose"
    >
      <div class="flex" style="padding-bottom: 10px">
        <span>工号：{{ formInline.momJobNumber }}</span>
        <span>部件图号：{{ formInline.momPartsDrawingNumber }}</span>
      </div>
      <el-table
        :data="previewList"
        :header-cell-style="tableHeaderColor"
        border
        height="70vh"
        :cell-style="{ padding: '5px 0', 'font-size': '13px' }"
      >
        <el-table-column align="center" type="index" label="序号" width="55">
        </el-table-column>
        <el-table-column align="center" prop="address" label="地址">
        </el-table-column>
        <el-table-column align="center" width="80" label="操作">
          <template slot-scope="{ row }">
            <el-button type="primary" size="mini" @click="previewclick(row)"
              >预览</el-button
            >
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>
    <!-- 焊缝编号列表 -->
    <el-dialog
      title="焊缝编号查看"
      :visible.sync="weldshow"
      append-to-body
      :close-on-click-modal="false"
      top="4vh"
      center
      width="60%"
      :before-close="pdfshowclose"
    >
      <el-table
        :data="weldseamnumberList"
        :header-cell-style="tableHeaderColor"
        border
        height="72vh"
        :cell-style="{ padding: '5px 0', 'font-size': '13px' }"
      >
        <el-table-column align="center" prop="seqNumber" label="流程号">
        </el-table-column>
        <el-table-column align="center" prop="weldCodes" label="焊缝编号合集">
        </el-table-column>
        <el-table-column align="center" prop="weldTotalNum" label="焊缝条数">
        </el-table-column>
      </el-table>
    </el-dialog>
  </el-dialog>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import PreparationWeldElTable from "@/components/PreparationWeldElTable.vue";
import { cloneDeep } from "@/utils/tool";
import { $Axiosdata } from "@/utils/requestpost";

// 空行
const EmptyRow = {
  weldTypeName: "",
  baseComponentDrawingNumber: "",
  subComponentDrawingNumber: "",
  baseMaterial: "",
  baseExternalDiameter: "",
  baseWallThickness: "",
  subMaterial: "",
  subExternalDiameter: "",
  subWallThickness: "",
  weldNum: "",
  flawDetectNodeName: "",
  flawDetectModeName: "",
  flawDetectProcessCode: "",
  qcStandardsName: "",
  samplingRatio: "",
  modifiable: 0, // 能否修改 0是 1否
};

const EmptyRow2 = {
  id: null,
  assemblyBatchNo: null,
  weldId: null,
  weldDetailId: null,
  flawNode: "",
  flawType: "",
  actualFlawType: null,
  projectName: "",
  jobNumber: "",
  partDrawingNumber: "",
  partDrawingName: "",
  baseMetal: "",
  baseMetalDiameter: "",
  baseMetalThickness: "",
  sonMetal: "",
  sonMetalDiameter: "",
  sonMetalThickness: "",
  groove: "",
  weldingMethod: "",
  declaranter: null,
  declarantTime: null,
  flawProcessId: null,
  flawProcessName: null,
  flawProcessCode: null,
  qcStandardId: null,
  qcStandardName: null,
  qcFormTemplateId: null,
  qcFormTemplateName: null,
  weldProcessId: null,
  weldProcessName: null,
  samplingProportion: 0,
  reportTime: null,
  dispatchWorker: null,
  dispatchTime: null,
  currentWorker: null,
  weldTypeName: "",
  weldTypeId: null,
  weldCode: null,
  weldCodes: null,
  weldTotalNum: 0,
  sliceBitStatus: null,
  weldLength: null,
  dispatchOrderId: null,
  qcPointTypeName: null,
  taskStatus: "0",
  qualified: "2", //未检
  baseMetalId: null,
  sonMetalId: null,
  weldSliceBitCount: null,
  qcTaskType: null,
  partOrderId: "",
  momWorkshopId: "",
  actualStandardName: null,
  actualStandardId: null,
  pdrawingName: null,
  pdrawingNumber: null,
  sdrawinglNumber: null,
  sdrawingName: null,
};
export default {
  components: {
    VTable,
    PreparationWeldElTable,
  },
  data() {
    return {
      batchTsMethod: [], // 批量探伤方法
      batchqcStandardId: [], // 批量检验标准
      tableData51:[],
      tableData52:[],
      tableData53:[],
      tableData51Selection:[],
      tableData52Selection:[],
      tableData53Selection:[],
      columns51Conf: [{
          prop: "componentDrawingNumber",
          align: "center",
          width: "120",
          label: "零件图号",
        },{
          prop: "baseMetal",
          align: "center",
          label: "母材材质",
        },{
          prop: "baseMetalDiameter",
          align: "center",
          label: "母材外径",
        },{
          prop: "baseMetalThickness",
          align: "center",
          label: "母材壁厚",
        },{
          prop: "packageNo",
          align: "center",
          label: "弯曲角度",
        },{
          slot: "flawNode",
          align: "center",
          width: "160",
          label: "探伤节点1",
        },{
          slot: "samplingProportion",
          align: "center",width: "120",
          label: "抽检比例1",
        },
        {
          slot: "flawNode02",
          align: "center",
          width: "160",
          label: "探伤节点2",
        },
        // {
        //   slot: "flawType02",
        //   align: "center",
        //   width: "180",
        //   label: "探伤方法2",
        // },
        {
          prop: "samplingProportion02",
          align: "center",width: "120",
          label: "抽检比例2",
        },
        {
          slot: "flawType",
          align: "center",
          width: "220",
          label: "探伤方法",
        },{
          slot: "qcStandardId",
          width: "250",
          align: "center",
          label: "检验标准",
        }],
       columns52Conf: [{
          prop: "componentDrawingNumber",
          align: "center",
          width: "120",
          label: "零件图号",
        },{
          prop: "baseMetal",
          align: "center",
          label: "母材材质",
        },{
          prop: "baseMetalDiameter",
          align: "center",
          label: "母材外径",
        },{
          prop: "baseMetalThickness",
          align: "center",
          label: "母材壁厚",
        },{
          prop: "packageNo",
          align: "center",
          label: "弯曲角度",
        },{
          slot: "flawNode",
          align: "center",
          width: "160",
          label: "探伤节点",
        },{
          slot: "samplingProportion",
          align: "center",width: "120",
          label: "抽检比例",
        },
        // {
        //   slot: "flawNode02",
        //   align: "center",
        //   width: "160",
        //   label: "探伤节点2",
        // },
        // {
        //   slot: "flawType02",
        //   align: "center",
        //   width: "180",
        //   label: "探伤方法2",
        // },
        // {
        //   prop: "samplingProportion02",
        //   align: "center",width: "120",
        //   label: "抽检比例2",
        // },
        {
          slot: "flawType",
          align: "center",
          width: "220",
          label: "探伤方法",
        },{
          slot: "qcStandardId",
          width: "260",
          align: "center",
          label: "检验标准",
        }],
      columns53Conf: [{
          prop: "componentDrawingNumber",
          align: "center",
          label: "零件图号",
        },{
          prop: "baseMetal",
          align: "center",
          label: "母材材质",
        },{
          prop: "baseMetalDiameter",
          align: "center",
          label: "母材外径",
        },{
          prop: "baseMetalThickness",
          align: "center",
          label: "母材壁厚",
        },{
          prop: "sonMetal",
          align: "center",
          label: "子材材质",
        },{
          slot: "flawNode",
          align: "center",
          label: "探伤节点",
        },{
          slot: "flawType",
          align: "center",
          width: "220",
          label: "探伤方法",
        },{
          slot: "qcStandardId",
          align: "center",
          width: "250",
          label: "检验标准",
        },{
          slot: "samplingProportion",
          align: "center",width: "140",
          label: "抽检比例",
        }],
      selectData:[], //列表选中的数据
      procedureSamplingProportionname:[],
      procedureSamplingProportion:'', // 抽检比例
      standardIdname:[], // 检验标准名称
      standardId:'', // 检验标准id
      procedureSamplingProportionList:[
            // 热处理前
            { value1: '热处理前-PAUT-procedureSamplingProportion', name1: '热处理前-PAUT-抽检比例', value2: '热处理前-PAUT-standardId', name2: '热处理前-PAUT-检验标准' },
            { value1: '热处理前-MT-procedureSamplingProportion', name1: '热处理前-MT-抽检比例', value2: '热处理前-MT-standardId', name2: '热处理前-MT-检验标准' },
            { value1: '热处理前-PT-procedureSamplingProportion', name1: '热处理前-PT-抽检比例', value2: '热处理前-PT-standardId', name2: '热处理前-PT-检验标准' },
            { value1: '热处理前-RT-procedureSamplingProportion', name1: '热处理前-RT-抽检比例', value2: '热处理前-RT-standardId', name2: '热处理前-RT-检验标准' },
            { value1: '热处理前-TOFD-procedureSamplingProportion', name1: '热处理前-TOFD-抽检比例', value2: '热处理前-TOFD-standardId', name2: '热处理前-TOFD-检验标准' },
            { value1: '热处理前-UT-procedureSamplingProportion', name1: '热处理前-UT-抽检比例', value2: '热处理前-UT-standardId', name2: '热处理前-UT-检验标准' },
            
            // 热处理后
            { value1: '热处理后-PAUT-procedureSamplingProportion', name1: '热处理后-PAUT-抽检比例', value2: '热处理后-PAUT-standardId', name2: '热处理后-PAUT-检验标准' },
            { value1: '热处理后-MT-procedureSamplingProportion', name1: '热处理后-MT-抽检比例', value2: '热处理后-MT-standardId', name2: '热处理后-MT-检验标准' },
            { value1: '热处理后-PT-procedureSamplingProportion', name1: '热处理后-PT-抽检比例', value2: '热处理后-PT-standardId', name2: '热处理后-PT-检验标准' },
            { value1: '热处理后-RT-procedureSamplingProportion', name1: '热处理后-RT-抽检比例', value2: '热处理后-RT-standardId', name2: '热处理后-RT-检验标准' },
            { value1: '热处理后-TOFD-procedureSamplingProportion', name1: '热处理后-TOFD-抽检比例', value2: '热处理后-TOFD-standardId', name2: '热处理后-TOFD-检验标准' },
            { value1: '热处理后-UT-procedureSamplingProportion', name1: '热处理后-UT-抽检比例', value2: '热处理后-UT-standardId', name2: '热处理后-UT-检验标准' },
         // 水压后
            { value1: '水压后-MT-procedureSamplingProportion', name1: '水压后-MT-抽检比例', value2: '水压后-MT-standardId', name2: '水压后-MT-检验标准' },
            { value1: '水压后-PT-procedureSamplingProportion', name1: '水压后-PT-抽检比例', value2: '水压后-PT-standardId', name2: '水压后-PT-检验标准' },
            { value1: '水压后-RT-procedureSamplingProportion', name1: '水压后-RT-抽检比例', value2: '水压后-RT-standardId', name2: '水压后-RT-检验标准' },
            { value1: '水压后-TOFD-procedureSamplingProportion', name1: '水压后-TOFD-抽检比例', value2: '水压后-TOFD-standardId', name2: '水压后-TOFD-检验标准' },
            { value1: '水压后-UT-procedureSamplingProportion', name1: '水压后-UT-抽检比例', value2: '水压后-UT-standardId', name2: '水压后-UT-检验标准' }
            
          ],
       // 1. 抽离焊接方法选项为常量，避免模板内重复定义
      weldingMethodOptions: [
        { label: "GTAW+SMAW+SAW", value: "GTAW+SMAW+SAW" },
        { label: "GTAW+SMAW", value: "GTAW+SMAW" },
        { label: "TIG", value: "TIG" },
        { label: "TIG+SAW", value: "TIG+SAW" }
      ],
      weldshow: false,
      pdfshow: false, //pdf数据查看弹窗
      previewList: [], //弹窗pdf列表数据
      weldseamnumberList: [], //查看焊缝序号列表
      templateList: [], //模板列表

      tableheight: "",
      activeName: "0", //卡片展示标识
      tableData: [], //备料焊缝表格数据
      tableDataFixed: [], //固定焊缝表格数据
      yjyzzjyfromtab: [], //表格数据
      tableData1: [], //表格数据
      tableData2: [], //表格数据
      tableData3: [], //常规焊缝数据
      tableData4: [], //非常规焊缝数据
      columns2: [
        {
          prop: "weldTypeName",
          label: "焊缝类型",
          fixed: "left",
          width: "156px",
        },
        {
          prop: "baseComponentDrawingNumber",
          label: "母材图号",
          width: "156px",
        },
        {
          prop: "subComponentDrawingNumber",
          label: "子材图号",
          width: "156px",
        },
        {
          prop: "baseMaterial",
          width: "100px",
          label: "母材材质",
        },
        {
          prop: "baseExternalDiameter",
          width: "100px",
          label: "母材外径",
        },
        {
          prop: "baseWallThickness",
          width: "100px",
          label: "母材壁厚",
        },
        {
          prop: "subMaterial",
          width: "100px",
          fixed: "left",
          label: "子材材质",
        },
        {
          prop: "subExternalDiameter",
          width: "100px",
          fixed: "left",
          label: "子材外径",
        },
        {
          prop: "subWallThickness",
          width: "100px",
          fixed:"left",
          label: "子材壁厚",
        },
        {
          slot: "weldNum",
          width: "140px",
          label: "焊缝条数",
        },
        {
          prop: "flawDetectNodeName",
          label: "探伤节点",
          width: "156px",
        },
        {
          slot: "groovePicId",
          width: "150px",
          label: "坡口简图",
        },
        {
          label: "探伤简图",
          slot: "weldPicId",
          width: "156px",
        },
        {
          prop: "flawDetectModeName",
          width: "100px",
          label: "探伤方式",
        },
        {
          prop: "flawDetectProcessCode",
          label: "探伤工序",
          slot: "flawDetectProcessCode",
          width: "186px",
        },
        {
          prop: "qcStandardsName",
          label: "检验标准",
          slot: "qcStandardsName",
          width: "186px",
        },
        {
          prop: "samplingRatio",
          label: "探伤比例(%)",
          slot: "samplingRatio",
          width: "156px",
        },
        {
          label: "备注",
          slot: "remark",
          width: "206px",
        },
        {
          slot: "action",
          label: "操作",
          fixed: "right",
          width: "90px",
        },
      ],
      columns3: [
        {
          prop: "weldTypeName",
          label: "焊缝类型",
          fixed: "left",
          width: "120px",
        },
        {
          prop: "processSeqNumber",
          label: "流程号",
          fixed: "left",
          width: "100px",
        },
       { prop: "weldTotalNum", label: "焊缝条数",  fixed: "left", width: "90px" },
        { slot: "weldCode", label: "焊缝编码",fixed: "left", width: "130px" },
        { prop: "baseMetal", label: "母材材质", width: "130px" },
        { slot: "baseMetalDiameter", label: "母材外径", width: "130px" },
        { slot: "baseMetalThickness", label: "母材壁厚", width: "130px" },
        { prop: "sonMetal", label: "子材材质", fixed:"left", width: "130px" },
        { slot: "sonMetalDiameter", label: "子材外径", fixed:"left", width: "120px" },
        { slot: "sonMetalThickness", label: "子材壁厚", fixed:"left", width: "120px" },
        { prop: "groove", label: "坡口形式", width: "100px" },
        { prop: "weldingMethod", width: "150px", label: "焊接方法" },
        { slot: "groovePicId", width: "150px", label: "坡口简图" },
        { slot: "weldPicId", width: "150px", label: "探伤简图" },
        
        
        { prop: "weldProcessName", label: "焊接工序", width: "150px" },
      ],
      columns4: [
        {
          prop: "weldTypeName",
          label: "焊缝类型",
          width: "120px",
          slot: "weldTypeName",
        },
        {
          prop: "weldCodes",
          label: "焊缝编码",
          slot: "weldCodes",
          width: "100px",
        },
        {
          prop: "baseMetal",
          label: "母材材质",
          width: "150px",
          slot: "baseMetal",
        },
        {
          prop: "baseMetalDiameter",
          label: "母材外径",
          width: "100px",
          slot: "baseMetalDiameter",
        },
        {
          prop: "baseMetalThickness",
          label: "母材壁厚",
          width: "100px",
          slot: "baseMetalThickness",
        },
        {
          label: "流程号",
          fixed:"left",
          width: "120px",
          slot: "assemblyBatchNo",
          prop: "assemblyBatchNo",
        },
        {
          prop: "sonMetal",
          label: "子材材质",
          fixed:"left",
          width: "120px",
          slot: "sonMetal",
        },
        
        {
          prop: "sonMetalDiameter",
          label: "子材外径",
          fixed:"left",
          width: "120px",
          slot: "sonMetalDiameter",
        },
        {
          prop: "sonMetalThickness",
          label: "子材壁厚",
          fixed:"left",
          width: "120px",
          slot: "sonMetalThickness",
        },
        { prop: "groove", label: "坡口形式", width: "100px", slot: "groove" },
        {
          prop: "weldingMethod",
          label: "焊接方法",
          width: "150px",
          slot: "weldingMethod",
        },
        { slot: "groovePicId", width: "150px", label: "坡口简图" },
        { slot: "weldPicId", width: "150px", label: "探伤简图" },
        {
          prop: "weldTotalNum",
          label: "焊缝条数",
          width: "100px",
          slot: "weldTotalNum",
        },
        {
          prop: "weldProcessName",
          label: "焊接工序",
          width: "150px",
          slot: "weldProcessName",
        },
         {
          prop: "flawNode",
          slot: "flawNode",
          label: "探伤节点",
          width: "156px",
        },
         {
          prop: "flawType",
          slot: "flawType",
          label: "探伤方式",
          width: "156px",
        },
         {
          prop: "samplingProportion",
          slot: "samplingProportion",
          label: "抽检比例",
          width: "156px",
        },
        {
          prop: "qcStandardId",
          slot: "qcStandardId",
          label: "检验标准",
          width: "156px",
        },
      ],
      columnsConf: [], // 动态列
      queryFlawDetectionSketch0: [], // 0焊缝坡口
      queryFlawDetectionSketch1: [], // 1焊缝简图数据
      ProcessOpt: [], //探伤方式选项
      topWin: "",
      qcStandardOpt: [], // 检验标准选项
      dialogVisible: false, //弹框显示
      innerVisible: false, //弹框显示
      formInline: { momlength: "", nextLength: "" }, //表单
      WeldingProcedureList: [],
      loading: false, //加载数据状态
      // 备料焊缝动态表头
      columns: [],
      tsjdList: [], //探伤节点下拉数据
      tsfsList: [], //探伤方式下拉数据
      // 固定焊缝动态表头
      columnsFixed: [],
      layoutTimer: null, // 表格重绘防抖定时器
      // 下拉选项缓存，避免重复创建
      selectOptionsCache: {
        gx: null, // 焊接工序选项缓存
        bz: null, // 检验标准选项缓存
      },
      // 已加载选项的行记录
      loadedSelectRows: new Set(), // 使用Set提高查找性能
    };
  },
  created() {
    this.tableheight = window.innerHeight - 340 + "px";
    let topWin = window.self;
    // 初始化时执行
    try {
      while (topWin.location.origin === topWin.parent.location.origin) {
        if (topWin != topWin.parent) {
          topWin = topWin.parent;
          this.topWin = topWin;
        } else {
          break;
        }
      }
    } catch (e) {
      throw new Error("未找到顶级window对象");
    }
  },
  mounted() {
    // 监听浏览器窗口变化，动态计算表格高度，
    window.onresize = () => {
      return (() => {
        this.tableheight = window.innerHeight - 340 + "px";
      })();
    };
  },
  methods: {
    // 选择成排弯
    tableData51SelectionChange(val){
      this.tableData51Selection = val;
    },
    // 选择火工弯
    tableData52SelectionChange(val){
      this.tableData52Selection = val;
    },
    // 选择绕焊
    tableData53SelectionChange(val){
      this.tableData53Selection = val;
    },
    // 顶部批量修改检验标准 探伤方式
    batchUpdate2(){
      if(this.batchqcStandardId==''){
        this.$message({
          message: '请选择检验标准',
          type: 'error'
        });
        return;
      }
      if(this.batchTsMethod.length==0){
        this.$message({
          message: '请选择探伤方式',
          type: 'error'
        });
        return;
      }
      if(this.tableData51Selection.length==0 && this.tableData52Selection.length==0 && this.tableData53Selection.length==0){
        this.$message({
          message: '请选择成排弯/火工弯/绕焊需要批量修改的数据',
          type: 'error'
        });
        return;
      }
      this.$confirm('确认批量修改吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
          const nameArr = this.yjyzzjyfromtab.filter(item => {
            return this.batchqcStandardId.includes(String(item.id))
          }).map(item => item.momLLevelCode)

          const qcStandardName = nameArr.join(',')
          this.tableData51Selection.forEach(item => {
            item.flawType = this.batchTsMethod;
            item.qcStandardId = this.batchqcStandardId;
            item.qcStandardName = qcStandardName;
          })
          this.tableData52Selection.forEach(item => {
            item.flawType = this.batchTsMethod;
            item.qcStandardId = this.batchqcStandardId;
            item.qcStandardName = qcStandardName;
          })
          this.tableData53Selection.forEach(item => {
            item.flawType = this.batchTsMethod;
            item.qcStandardId = this.batchqcStandardId;
            item.qcStandardName = qcStandardName;
          })
          this.$message({
            message: '批量修改成功',
            type: 'success'
          });
          console
          // 清空选择
          this.$refs.tableData51ref.$refs.multipleTable.clearSelection();
          this.$refs.tableData52ref.$refs.multipleTable.clearSelection();
          this.$refs.tableData53ref.$refs.multipleTable.clearSelection();
          this.batchqcStandardId = '';
          this.batchTsMethod = [];
      }).catch(() => {
       
      });
    },
    // 检验标准改变,时，更新探伤方式下拉数据
    qcStandardIdChange(row) {
      // 先判断是不是数组
      if (!Array.isArray(row.qcStandardId)) return;
      // 收集所有匹配名称
      const nameArr = [];
      this.yjyzzjyfromtab.forEach(item => {
        // 当前id是否在选中数组里，注意类型统一
        if (row.qcStandardId.includes(String(item.id))) {
          nameArr.push(item.momLLevelCode);
        }
      })
      // 逗号拼接赋值给名称
      row.qcStandardName = nameArr.join(',');
    },
     // 输入框处理 是否是  整数 小数  小数2位
      filterNumber(val, row, type, prpo) {
        // 1. 格式化
        let newVal = val + '';
        if (type === 2) {
            newVal = newVal.replace(/[^\d]/g, '');
        } else {
            newVal = newVal.replace(/[^\d.]/g, '');
            if (newVal === '.') newVal = '0.';
            let arr = newVal.split('.');
            if (arr.length > 2) newVal = arr[0] + '.' + arr[1];
            if (arr[1]?.length > 2) newVal = arr[0] + '.' + arr[1].substring(0, 2);
        }
        // 2. 直接赋值
        row[prpo] = newVal;
        //强制整个表格重新渲染
        // this.tableData2 = JSON.parse(JSON.stringify(this.tableData2));
      },
      // 获取探伤节点下拉数据
      get_tsjdListdata() {
            this.$post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmtsnodez_frm/extension/filter", this.$Axiosdata()).then((res) => {
                    this.tsjdList = res.returnValue.result
            });
      },
        // 获取探伤方式下拉数据
      get_tsfsListdata() {
            this.$post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmtsmethodz_frm/extension/filter", this.$Axiosdata()).then((res) => {
                    this.tsfsList = res.returnValue.result
            });
      },
    isFixedWeldTab() {
      return this.activeName === "4";
    },
    blWeldTableKey() {
      return this.isFixedWeldTab() ? "tableDataFixed" : "tableData";
    },
    blWeldColumnsKey() {
      return this.isFixedWeldTab() ? "columnsFixed" : "columns";
    },
    getBlWeldTableData() {
      return this[this.blWeldTableKey()];
    },
    getBlWeldColumns() {
      return this[this.blWeldColumnsKey()];
    },
    setBlWeldTableData(val) {
      this[this.blWeldTableKey()] = val;
    },
    clearBlWeldTableData() {
      this.setBlWeldTableData([]);
    },
    clearBlWeldColumns() {
      this[this.blWeldColumnsKey()] = [];
    },
    // 撤回
    revokehandle(){
      const typeMap = {
        0: { title: '备料焊缝', type: 1 },
        1: { title: '附件焊缝', type: 7 },
        2: { title: '常规焊缝', type: 8 },
        3: { title: '非常规焊缝', type: 9 },
      };

      // 直接取值
      const { title = '', type = '' } = typeMap[this.activeName] || {};
      // /api/dgmompt/dgmomgl/v1.0/qc/projectModeling/revocation/{partsOrderId}/{qcTaskType}  
      //  put方法  partsOrderId：部件订单ID，qcTaskType：常规 8 ;备料 1;附件 7 ;非常规 9
      this.$confirm(`确认撤回${title}吗？`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        let loading = this.$loading({
          lock: true,
          text: '撤回中...',
          background: 'rgba(0, 0, 0, 0.7)'
        })
        this.$put(`/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/revocation/${this.formInline.id}/${type}`).then(res=>{
          loading.close()
          if(res.status!=500){
            this.$message.success('撤回成功')
            if(this.activeName === "0"){
              this.tableData = [];
            }else if(this.activeName === "4"){
              this.tableDataFixed = [];
            }else if(this.activeName === "1"){
              this.tableData2 = [];
            }else if(this.activeName === "2"){
              this.tableData3 = [];
            }else if(this.activeName === "3"){
              this.tableData4 = [];
            }
          }else{
            this.$message.error('撤回失败')
          }
        })
      }).catch(() => {})
    },
    // 批量修改
    batchupdate(){
      if(this.selectData.length==0){
        this.$message.error('请选择需要批量修改的数据');return
      }
      let targetTableData = [];
      switch (this.activeName) {
        case '0':
          targetTableData = this.tableData;
          break;
        case '4':
          targetTableData = this.tableDataFixed;
          break;
        case '1':
          targetTableData = this.tableData2;
          break;
        case '2':
          targetTableData = this.tableData3;
          break;
        case '3':
          targetTableData = this.tableData4;
          break;
        default:
          this.$message.warning(`未知的标签页：${this.activeName}，请刷新重试`);
          return; // 未知标签页，直接退出
      }
      // 抽检比例字段列表
      const compareFields = this.procedureSamplingProportionList.map(item => item.value1);
      // 标准ID字段列表（假设standardIdList结构和procedureSamplingProportionList一致，value1为字段名）
      const compareStandardFields = this.procedureSamplingProportionList?.map(item => item.value2) || [];
      // 2. 深拷贝表格数据，保证响应式更新
      
      const newTableData = JSON.parse(JSON.stringify(targetTableData));
      newTableData.forEach((item, index) => {
        // 第一步：判断当前行是否被选中（selectData包含item.id）
        const selectIdList = this.selectData.map(selectItem => selectItem.weldId); 
        if (selectIdList.includes(String(item.weldId))) {
          // ========== 第一个数组：procedureSamplingProportionname 匹配+赋值 ==========
          const currentFieldArr = Array.isArray(this.procedureSamplingProportionname) 
            ? this.procedureSamplingProportionname 
            : [];
          const hasMatched = currentFieldArr.some(field => {
            const trimedField = (field || '').trim();
            return compareFields.includes(trimedField);
          });

          if (hasMatched) {
            const matchedFields = currentFieldArr.filter(field => {
              const trimedField = (field || '').trim();
              return compareFields.includes(trimedField);
            });
            // 修改抽检比例字段值
            matchedFields.forEach(field => {
              item[field] = this.procedureSamplingProportion;
            });
          }

          // ========== 第二个数组：standardIdname 匹配+赋值 ==========
          // 目标：匹配standardIdname数组中的字段名，修改为this.standardId值
          const currentStandardArr = Array.isArray(this.standardIdname) 
            ? this.standardIdname 
            : [];
          const hasStandardMatched = currentStandardArr.some(field => {
            const trimedField = (field || '').trim();
            return compareStandardFields.includes(trimedField);
          });
          if (hasStandardMatched) {
            const matchedStandardFields = currentStandardArr.filter(field => {
              const trimedField = (field || '').trim();
              return compareStandardFields.includes(trimedField);
            });
            // 修改标准ID字段值（假设赋值为this.standardId）
            matchedStandardFields.forEach(field => {
              item[field] = this.standardId; // 替换为你实际要赋值的变量
            });
          }
        }
      });

    // 2. 重新赋值tableData，触发Vue响应式更新（核心！）
    switch (this.activeName) {
      case '0':
        this.tableData = newTableData;
        break;
      case '4':
        this.tableDataFixed = newTableData;
        break;
      case '1':
        this.tableData2 = newTableData;
        break;
      case '2':
        this.tableData3 = newTableData;
        break;
      case '3':
        this.tableData4 = newTableData;
        break;
    }
    this.$message.success('批量修改完成');
    this.procedureSamplingProportionname=[]
    this.procedureSamplingProportion=''
    this.standardIdname=[]
    this.standardId=''
    },
    // 备料焊缝选中的数据
    handleSelectionChange(e){
      this.selectData=e
    },
    handleMaintainClick(row, prop) {
      this.$forceUpdate();
    },
    buildSketchLabelMap(list) {
      const map = {};
      if (!list || !list.length) return map;
      for (let i = 0; i < list.length; i++) {
        const item = list[i];
        map[item.id] = item.momDiagramName;
      }
      return map;
    },
    // 优化：行key生成函数，提高性能
    getRowKey(row) {
      if (row.id != null && row.id !== "") return String(row.id);
      if (row.weldId != null && row.weldId !== "") return String(row.weldId);
      if (row.weldDetailId != null && row.weldDetailId !== "") {
        return String(row.weldDetailId);
      }
      return `w_${row.processSeqNumber || ""}_${row.weldCode || ""}`;
    },
    // 优化6：延迟加载下拉选项，只在展开时加载
    handleSelectVisibleChange(row, prop, type) {
      const rowKey = `${row.id || row.weldId}_${prop}`;
      if (!this.loadedSelectRows.has(rowKey)) {
        // 标记为已加载，避免重复加载
        this.loadedSelectRows.add(rowKey);
        this.$set(row, `${prop}_loading`, false);
      }
    },
    // 优化7：按需获取下拉选项，使用缓存减少内存占用
    getSelectOptions(row, prop, type) {
      // 首次访问时缓存选项列表（只缓存一次）
      if (type === 'gx' && !this.selectOptionsCache.gx) {
        this.selectOptionsCache.gx = this.WeldingProcedureList || [];
      }
      if (type === 'bz' && !this.selectOptionsCache.bz) {
        this.selectOptionsCache.bz = this.yjyzzjyfromtab || [];
      }
      
      // 直接返回缓存的选项（已优化：选项列表只创建一次，所有下拉框共享）
      return type === 'gx' 
        ? (this.selectOptionsCache.gx || []) 
        : (this.selectOptionsCache.bz || []);
    },
    // 优化4：抽离数字输入限制逻辑
    handleNumberInput(row, prop, val) {
      // 只保留数字，限制0-100
      const numVal = val.replace(/\D/g, '');
      const finalVal = numVal > 100 ? 100 : (numVal < 0 ? '' : numVal);
      this.$set(row, prop, finalVal);
    },
    // 优化：数字按键限制
    onlyNumberKeyPress(e) {
      return /[\d]/.test(String.fromCharCode(e.keyCode));
    },
    //附件焊缝删除行
    tableData2del(index) {
      if (this.tableData2.length == 1) {
        this.$message({ type: "error", message: "至少保留一条数据!" });
        return;
      }
      this.tableData2.splice(index, 1);
    },
    // 坡口简图下拉
    visiblechange0(is) {
      if (is) {
        this.queryFlawDetectionSketch(0);
      }
    },
    // 探伤简图下拉
    visiblechange1(is) {
      if (is) {
        this.queryFlawDetectionSketch(1);
      }
    },
    // 查询  0焊缝坡口 1焊缝简图数据
    queryFlawDetectionSketch(type) {
      this.$post(
        `/api/dgmompt/dgmomgl/v1.0/flawDetectionSketch/queryFlawDetectionSketch`,
        {
          currentPage: 1,
          pageSize: 200,
        }
      ).then((res) => {
        if (res.code == 200) {
          if (res.result.length > 0) {
            if (type == 0) {
              this.queryFlawDetectionSketch0 = res.result.filter(
                (item) => item.momDiagramType == "0"
              );
            } else {
              this.queryFlawDetectionSketch1 = res.result.filter(
                (item) => item.momDiagramType == "1"
              );
            }
          }
        } else {
          this.$message({
            message: res.message,
            type: "error",
          });
        }
      });
    },
    // 查看按钮
    view_change(row) {
      this.weldshow = true;
      setTimeout(() => {
        const loading = this.$loading({
          lock: true,
          text: "查询中...",
          spinner: "el-icon-loading",
        });
        this.$get(
          `/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/seqNumber/${row.weldId}`
        ).then((res) => {
          loading.close();
          if (res && res.length > 0) {
            this.weldseamnumberList = res;
          } else {
            this.weldseamnumberList = [];
          }
        });
      }, 200);
    },
    getTempList() {
      let data = {
        datalist: [
          {
            name: "momWorkShop",
            Compare: 0,
            value: this.formInline.momWorkshopld,
          },
        ],
        IsUsePagination: false,
      };
      this.$post(
        "/api/dgmompt/dgmomgl/v1.0/unweldtesymhqylist_frm/extension/filter",
        this.$Axiosdata(data)
      ).then((res) => {
        if (res && res.returnValue.result.length > 0) {
          this.templateList = res.returnValue.result;
        } else {
          this.templateList = [];
        }
      });
    },
    // 查询非常规焊缝数据
    loadFcgData(id = "") {
      const loader = this.$Loading.service("加载中...");
      this.$get(
        `/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/unconventional/${this.formInline.id}/${id}`
      ).then((res) => {
        this.tableData4 = res || [];
      
        loader.close();
      });
    },
    // 点击查看排料图
    pdfshowdata() {
      this.pdfshow = true;
      this.getpdfList();
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:30px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 关闭pdf弹窗
    pdfshowclose() {
      this.pdfshow = false;
      this.weldshow = false;
      this.previewList = [];
      this.weldseamnumberList = [];
    },
    // 打开平台页签
    openPlatform() {
      const SESSION_ID = JSON.parse(
        window.sessionStorage.getItem("BE_SESSION_ID")
      ) || [
        {
          "eyJzZXNzaW9uSWQiOiI0ODgwYTNjMy00NTMzLTQ1OTEtOTliOC1hMzljNTk1OGZiYmIiLCJ0YWJJZCI6IjRkZDZmMDQxLWQ5MDktNDdmZC1hZmY5LThhZDU1ZTk4YjM5NiIsImZ1bmNJZCI6IjRkZDZmMDQxLWQ5MDktNDdmZC1hZmY5LThhZDU1ZTk4YjM5NiIsImFwcElkIjpudWxsLCJhcHBFbnRyYW5jZSI6bnVsbCwiYm9JZCI6IjJlMmNjZjM0LTBmMDgtMTQzOS05NmJjLTMyZTIyOTZhMzcxMCIsIm1lbnVOYW1lIjoi5YWs5Y%2B4566h55CGIn0%3D_4dd6f041-d909-47fd-aff9-8ad55e98b396_http://10.81.132.32:5200/api/dgmompt/dgmomgl/v1.0/gcjmhqygsglform_frm/service/createsession":
            "bef1debf68b98eb38a6777520bd4d5acc31",
        },
      ];
      if (typeof SESSION_ID == "object") {
        const SESSION_DATA = Object.keys(SESSION_ID)[0];
        let end = SESSION_DATA.search("_http");
        const TOKEN = SESSION_DATA.substring(0, end);
        this.topWin.gspframeworkService.rtf.func.openMenu({
          appMode: "spa",
          appType: "menu",
          formToken: TOKEN,
          token: TOKEN,
          funcId: "4f7dd618-82b3-7960-133f-103d5b3c1cdf",
          tabId: "4f7dd618-82b3-7960-133f-103d5b3c1cdf",
        });
      }
    },
    // tab切换
    tabChange(tabRef) {
      this.loading = true;
      console.log(tabRef.index);
      if (tabRef.index == "1") {
        this.$get(
          `/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/flawDetectModel/${this.formInline.id}`
        ).then((res) => {
          this.loading = false;
          if (res.status != 500) {
            this.tableData2 = res || [];
            this.tableData2.forEach((item) => {
              item.qcStandard = {
                id: item.qcStandardsId,
                momLLevelCode: item.qcStandardsName,
              };
              item.Process = {
                id: item.flawDetectProcessId,
                momProcessName: item.flawDetectProcessCode,
              };
            });
          } else {
            this.tableData2 = [];
          }
        });
      } else if (tabRef.index == "2") {
        this.$post(
          `/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/querySynchronizedWeldModel`,
          {
            partOrderId: this.formInline.id,
            hasHydraulic: this.formInline.hasHydraulic,
            partOrderName: this.formInline.momPartsDrawingName,
            isConventionalWeld: true,
          }
        ).then((res) => {
          this.loading = false;
          if (!res || !res.length) {
            this.tableData3 = [];
            this.columnsConf = [];
            return;
          }
          res.forEach((item) => {
            if (!item.processSeqNumber) {
              return;
            }
            const result = item.processSeqNumber
              .split(',')
              .filter(Boolean)
              .map(str => str.split('#')[0])  // 取 # 前面的数字
              .map(Number)                   // 转数字
              .sort((a, b) => a - b)         // 从小到大排序
              .map(num => num + '#')         // 重新加上 #
              .join(',');                    // 拼接成字符串

            item.processSeqNumber = result;
          });
          // res.sort((a, b) => a.processSeqNumber - b.processSeqNumber);
          // 优化：异步处理数据，避免阻塞UI
          this.processConventionalWeldData(res);
        });
      } else if (tabRef.index == "3") {
        const loader = this.$Loading.service("加载中...");
        this.$get(
          `/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/unconventional/${this.formInline.id}`
        ).then((res) => {
          this.tableData4 = res.data || [];
          loader.close();
          this.loading = false;
        });
      } else if (tabRef.index == "0"||tabRef.index == "4") {
        this.SynchronousWelding().then(() => {
          this.loading = false;
        });
      }else{
        const loader = this.$Loading.service("加载中...");
        this.$post(`/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/query103OtherWeldModel`,{
          partOrderId: this.formInline.id,
        }).then((res) => {
          loader.close();
          this.loading = false;
          if(Array.isArray(res)){
            const arr1 = [], arr2 = [], arr3 = []
            res.forEach(item => {
              item.qcStandardId=[]  // 标准ID
              item.qcStandardName=[]  // 标准名称
              // item.samplingProportion= item.packageNo>=90?100:10 //比例1
              item.samplingProportion02= item.packageNo>=90?5:0 //比例2
              item.samplingProportion= 100 //比例1
              item.flawNode='热处理前' // 节点
              item.flawNode02='热处理后' // 节点2
              item.flawType=[] // 探伤方式
              item.flawType02=[] // 探伤方式2
              if(item.type == 1) arr1.push(item)
              else if(item.type == 3)
              item.flawNode='弯制后',
              arr2.push(item)
              else if(item.type == 2) arr3.push(item)
            })
            this.tableData51 = arr1
            this.tableData52 = arr2
            this.tableData53 = arr3
          }
        });
      }
    },
    // 新增
    add() {
      this.tableData3.push(cloneDeep(EmptyRow));
    },
    // 新增非常规焊缝
    addRow() {
      let datas={...EmptyRow2}
      datas.jobNumber=this.formInline.momJobNumber
      datas.partDrawingNumber=this.formInline.momPartsDrawingNumber
      datas.partDrawingName=this.formInline.momPartsDrawingName
      datas.partOrderId=this.formInline.id
      this.tableData4.push(cloneDeep(datas));
    },
    // 删除行
    removeRow(index) {
      this.$confirm("是否确认删除行" + (index + 1) + "；保存后生效", {
        title: "系统提示！",
      }).then((res) => {
        this.tableData4.splice(index, 1);
        if (this.tableData4.length === 0) {
          this.formInline.templateId = "";
        }
      }).catch(() => {});
    },
    // 保存
    async saveclick() {
      let queryData = [],
        columnsData = [];
      switch (this.activeName) {
        case "0":
          queryData = this.tableData;
          columnsData = this.columns;
          break;
        case "2":
          queryData = this.tableData3;
          columnsData = this.columnsConf;
          break;
        case "4":
          queryData = this.tableDataFixed;
          columnsData = this.columnsFixed;
          break;
        default:
          break;
      }
      for (let index = 0; index < queryData.length; index++) {
        if (
          queryData[index].proceduresProportions &&
          queryData[index].proceduresProportions.length > 0
        ) {
          for (
            let index2 = 0;
            index2 < queryData[index].proceduresProportions.length;
            index2++
          ) {
            if (
              queryData[index][
                `${queryData[index].proceduresProportions[index2].columnName}-procedureId`
              ] &&
              queryData[index][
                `${queryData[index].proceduresProportions[index2].columnName}-procedureSamplingProportion`
              ] > 0 &&
              !queryData[index][
                `${queryData[index].proceduresProportions[index2].columnName}-standardId`
              ]
            ) {
              this.$message({
                message:
                  "请选择" +
                  queryData[index].proceduresProportions[index2].columnName +
                  "的检验标准",
                type: "error",
              });
              return;
            }
          }
        }
      }
      queryData.map((item) => {
        item["flawDatas"] = [];
        let datacolums = item.columnsdispatchId?[...item.columnsdispatchId]:[];
        columnsData.map((sonitem) => {
          datacolums.push({
            procedureDetail: sonitem.prop,
            value: item[sonitem.prop],
          });
        });
        item["flawDatas"] = datacolums;
      });
       if(this.activeName === "0"){
         if(this.tableData.length == 0){ 
          this.$message({
            message: "暂无可保存的数据",
            type: "error",
          });
          return;
         }
        }else if(this.activeName === "4"){
         if(this.tableDataFixed.length == 0){ 
          this.$message({
            message: "暂无可保存的数据",
            type: "error",
          });
          return;
         }
        }else if(this.activeName === "1"){
          if(this.tableData2.length == 0){ 
          this.$message({
            message: "暂无可保存的数据",
            type: "error",
          });
          return;
         }
        }else if(this.activeName === "2"){
          if(this.tableData3.length == 0){ 
          this.$message({
            message: "暂无可保存的数据",
            type: "error",
          });
          return;
         }
        }else if(this.activeName === "3"){
          if(this.tableData4.length == 0){ 
          this.$message({
            message: "暂无可保存的数据",
            type: "error",
          });
          return;
         }
          for (let index = 0; index < this.tableData4.length; index++) { 
          let item=this.tableData4[index];
          if(!item.flawNode){
            this.$message({
              message: "请输入"+(index+1)+"行"+"探伤节点",
              type: "error",
            });
            return;
          }
          if (!item.flawType) {
            this.$message({
              message: "请选择"+(index+1)+"行"+"探伤方式",
              type: "error",
            });
            return;
          }
          if (!item.samplingProportion) {
            this.$message({
              message: "请输入"+(index+1)+"行"+"抽检比例",
              type: "error",
            });
                       return;
          }
          if (!item.qcStandardId) {
            this.$message({
              message: "请选择"+(index+1)+"行"+"检验标准",
              type: "error",
            });
            return;
          }
        }
        }else{
          for (let index = 0; index < this.tableData51.length; index++) {
            const item = this.tableData51[index];
            if(item.qcStandardId.length == 0){
              this.$message({
                message: "请选择成排弯"+(index+1)+"行"+"检验标准",
                type: "error",
              });
              return;
            }
          }
           for (let index = 0; index < this.tableData52.length; index++) {
            const item = this.tableData52[index];
            if(item.qcStandardId.length == 0){
              this.$message({
                message: "请选择火工弯"+(index+1)+"行"+"检验标准",
                type: "error",
              });
              return;
            }
          }
           for (let index = 0; index < this.tableData53.length; index++) {
            const item = this.tableData53[index];
            if(item.qcStandardId.length == 0){
              this.$message({
                message: "请选择绕焊"+(index+1)+"行"+"检验标准",
                type: "error",
              });
              return;
            }
          }
        }
      // this.loading = true
       let loadingInstance = this.$Loading.service();
      let res;
      if (this.activeName == "0") {
        res = await this.$post(
          "/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/synchronizedSaveWeldModel",
          {
            partOrderId: this.formInline.id,
            qcTaskData: queryData,
            hasHydraulic: this.formInline.hasHydraulic,
          }
        );
      } else if (this.activeName == "1") {
        let query = this.tableData2;
        res = await this.$post(
          "/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/synchronizedFlawDetectModel",
          query
        );
      } else if (this.activeName == "2") {
        this.$get(
          `/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/alreadyModeled/${this.formInline.id}/8`
        ).then((res) => {
          if (res === true || res.data === true) {
            this.$confirm(
              "当前常规焊缝已生成探伤任务,如继续保存，会删除之前的所有探伤任务，并重新生成新任务",
              "提示",
              {
                confirmButtonText: "确定保存",
                cancelButtonText: "取消",
                type: "warning",
              }
            )
              .then(() => {
                this.$Loading.service();
                res = this.$post(
                  "/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/synchronizedSaveWeldModel",
                  {
                    partOrderId: this.formInline.id,
                    qcTaskData: queryData,
                    hasHydraulic: this.formInline.hasHydraulic,
                    isConventionalWeld: true,
                  }
                ).then(() => {
                   this.$Loading.service().close();
                   this.tableData3 = [];
                  this.$message({
                    message: "正在生成任务，请留意任务是否生成成功",
                    type: "success",
                  });
                  this.deldata();
                });
              })
              .catch(() => {});
          } else {
            this.$Loading.service();
            this.$post(
              "/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/synchronizedSaveWeldModel",
              {
                partOrderId: this.formInline.id,
                qcTaskData: queryData,
                hasHydraulic: this.formInline.hasHydraulic,
                isConventionalWeld: true,
              }
            ).then(() => {
              this.$Loading.service().close();
              this.tableData4 = [];
              this.$message({
                message: "正在生成任务，请留意任务是否生成成功",
                type: "success",
              });
              this.deldata();
            });
          }
        });
        this.$Loading.service().close();
        return;
        // res = await this.$post('/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/synchronizedSaveWeldModel',
        //   {
        //     partOrderId: this.formInline.id,
        //     qcTaskData: this.tableData,
        //     hasHydraulic: this.formInline.hasHydraulic
        //   }
        // );
      } else if (this.activeName == "3") {
        this.$post(
          `/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/${this.formInline.id}/unconventionalWeld/save`,
          this.tableData4
        ).then(() => {
          this.$message({
            message: "保存成功",
            type: "success",
          });
          this.deldata();
          // this.handleClose();
          this.$Loading.service().close();
        });
        return;
      }else if (this.activeName == "4") {
        res = await this.$post(
          "/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/synchronizedSaveWeldModel",
          {
            fixedWelding:true,
            partOrderId: this.formInline.id,
            qcTaskData: queryData,
            hasHydraulic: this.formInline.hasHydraulic,
          }
        );
      }else{
         let arr1 = JSON.parse(JSON.stringify(this.tableData51)), arr2 = JSON.parse(JSON.stringify(this.tableData52)), arr3 = JSON.parse(JSON.stringify(this.tableData53))
         arr1.forEach(item => {
            item.flawType=item.flawType.join(',');
            item.flawType02 = item.flawType;
            item.qcStandardId = item.qcStandardId.join(',');
            // item.qcStandardName = item.qcStandardName.join(',');
            
         })
         arr2.forEach(item => {
            item.flawType=item.flawType.join(',');
            item.flawType02 = item.flawType;
             item.qcStandardId = item.qcStandardId.join(',');
            // item.qcStandardName = item.qcStandardName.join(',');
         })
         arr3.forEach(item => {
            item.flawType=item.flawType.join(',');
            item.flawType02 = item.flawType;
             item.qcStandardId = item.qcStandardId.join(',');
            // item.qcStandardName = item.qcStandardName.join(',');
         })
         let datas=[...arr1,...arr2,...arr3]
         res = await this.$post("/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/save103OtherWeldModel",datas);
          this.$nextTick(() => {
          loadingInstance.close();
        });
        if (res.status != 500) {
          this.handleClose()
        }
      }
      this.$nextTick(() => {
       loadingInstance.close();
      });
      if (res.status != 500) {
        this.$message({
          message: "保存成功",
          type: "success",
        });
         this.deldata();
      }
     
    },
    deldata() { 
       if(this.activeName === "0"){
          this.tableData = [];
        }else if(this.activeName === "4"){
          this.tableDataFixed = [];
        }else if(this.activeName === "1"){
          this.tableData2 = [];
        }else if(this.activeName === "2"){
          this.tableData3 = [];
        }else if(this.activeName === "3"){
          this.tableData4 = [];
        }else{
          this.tableData51 = [];
          this.tableData52 = [];
          this.tableData53 = [];
        }
    },
    // 取消
    handleClose() {
      this.loading = false;
      this.dialogVisible = false;
      this.columns = [];
      this.columnsFixed = [];
      this.activeName = "0";
      this.tableData2 = [];
      this.tableData = [];
      this.tableDataFixed = [];
      // 清理防抖定时器
      clearTimeout(this.layoutTimer);
      // 清理下拉选项缓存
      this.loadedSelectRows.clear();
      this.selectOptionsCache.gx = null;
      this.selectOptionsCache.bz = null;
      this.$emit("search_click");
    },
    async SynchronousWelding() {
      if (!this.formInline.hasHydraulic) {
        return this.$message({
          message: "未选择是否水压",
          type: "warning",
        });
      }
      const loading = this.$loading({
        lock: true,
        text: "加载中...",
        spinner: "el-icon-loading",
      });
      try {
        let res = await this.$post(
          "/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/querySynchronizedWeldModel",
          {
            fixedWelding:this.activeName === "4"?true:false,
            partOrderId: this.formInline.id,
            hasHydraulic: this.formInline.hasHydraulic,
            partOrderName: this.formInline.momPartsDrawingName,
          }
        );
        // console.log("获取数据", res);
        // 数据非空才处理，避免空数据渲染
        if (res && Array.isArray(res) && res.length) {
          this.formateresdata(res);
        } else {
          this.clearBlWeldTableData();
        }
        return res;
      } catch (e) {
        console.error("数据请求失败", e);
        this.clearBlWeldTableData();
        return [];
      } finally {
        loading.close(); // 无论成功失败都关闭loading
      }
    },
    // pdf预览单个
    previewclick(e) {
      window.open(e.address); // 重新打开一个浏览器页进行预览
    },
    // 获取排料图数据
    async getpdfList() {
      let datas = {
        momfactoryshortname: "101",
        momjobnumber: this.formInline.momJobNumber,
        momcomponentdrawingno: this.formInline.momPartsDrawingNumber,
        startpage: 1,
        limitlength: 20,
      };
      let res = await this.$post(
        "/api/dgmompt/dgmomgl/v1.0/Material/queryDischargeRecordList",
        datas
      );
      if (res.status == 200) {
        let previewList = [];
        res.data.forEach((item) => {
          if (item.mombarrelchartpath) {
            item.mombarrelchartpath = JSON.parse(item.mombarrelchartpath);
            previewList = previewList.concat(item.mombarrelchartpath);
          }
        });
        let arrlist = [];
        previewList.forEach((item) => {
          arrlist.push({
            address: item,
          });
        });
        this.previewList = arrlist;
      } else {
        this.previewList = [];
      }
    },
    // 查询默认数据
    async init(row) {
      this.formInline = JSON.parse(JSON.stringify(row));
      this.formInline.templateId = "";
      this.queryFlawDetectionSketch(0); //查询坡口形式
      this.queryFlawDetectionSketch(1); //查询焊缝简图
      await this.getpartType();
      this.dialogVisible = true;
      this.getpdfList();
      this.getWeldingProcedure();
      this.getProcess();
      this.getqcStandard();
      this.getTempList();
      this.get_tsjdListdata(); //获取探伤节点下拉数据
      this.get_tsfsListdata(); //获取探伤方式下拉数据
      if (!row.qcProjectModelID || !row.qcProjectModelID.qcProjectModelID) {
        this.$message({
          message: "该部件需先完成质检建模",
          type: "error",
        });
      }
    },
    async querySynchronizedWeldModel() {
      // let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/querySynchronizedWeldModel',
      //     {
      //         partOrderId: this.formInline.id,
      //         hasHydraulic: 0,
      //         // hasHydraulic: this.formInline.hasHydraulic,
      //         partOrderName: this.formInline.momPartsDrawingName
      //     }
      // )
      let res = [
        {
          id: "string",
          weldId: "wel454dId",
          weldDetailId: "weldD45etailId",
          flawNode: "flawN54ode",
          flawType: "strin545g1",
          baseMetalId: "stri54ng2",
          sonMetalId: "strin45g3",
          baseMetal: "string544",
          baseMetalDiameter: "string5",
          baseMetalThickness: "string6",
          sonMetal: "string7",
          sonMetalDiameter: "string8",
          sonMetalThickness: "stri5454ng9",
          groove: "string11",
          weldingMethod: "string22",
          weldTypeName: "stri54ng33",
          weldTypeId: "strin545g44",
          weldProcessId: "string55",
          weldProcessName: "string66",
          weldCode: "string77",
          weldCodes: "string88",
          weldTotalNum: "0",
          dataStatus: "0",
          proceduresProportions: [
            {
              columnName: "热处理前-UT",
              procedureId: "dbbc1a44-319f-4f15-ae3c-266476cfd997",
              procedureName: "工序3erer名称1",
              standardId: "16001ba6-0036-49d9-82fb-718268c20c41",
              standardName: "检验标32准名称1",
              procedureSamplingProportion: 8,
              procedureEdit: true,
            },
            {
              columnName: "热处理后-UT",
              procedureId: "工序I2345D2",
              procedureName: "工序名2453称2",
              standardId: "检验标准I234523D2",
              standardName: "检验标准名称23232",
              procedureSamplingProportion: 7,
              procedureEdit: true,
            },
            {
              columnName: "热处理前-RT",
              procedureId: "工序ID332323",
              procedureName: "工序名称323232",
              standardId: "检验标准ID3323",
              standardName: "检验标准名称3323",
              procedureSamplingProportion: 8,
              procedureEdit: true,
            },
            {
              columnName: "热处理后-RT",
              procedureId: "工序ID423232",
              procedureName: "工序名称423323",
              standardId: "检验标准ID42323",
              standardName: "检验标准名称43232",
              procedureSamplingProportion: 9,
              procedureEdit: true,
            },
          ],
        },
        {
          id: "string",
          weldId: "weldId",
          weldDetailId: "weldDetailId",
          flawNode: "flawNode",
          flawType: "string1",
          baseMetalId: "string2",
          sonMetalId: "string3",
          baseMetal: "string4",
          baseMetalDiameter: "string5",
          baseMetalThickness: "string6",
          sonMetal: "string7",
          sonMetalDiameter: "string8",
          sonMetalThickness: "string9",
          groove: "string11",
          weldingMethod: "string22",
          weldTypeName: "string33",
          weldTypeId: "string44",
          weldProcessId: "string55",
          weldProcessName: "string66",
          weldCode: "string77",
          weldCodes: "string88",
          weldTotalNum: "0",
          dataStatus: "0",
          proceduresProportions: [
            {
              columnName: "热处理前-UT",
              procedureId: "56756657",
              procedureName: "工序名称1",
              standardId: "检验标准ID1",
              standardName: "检验标准名称1",
              procedureSamplingProportion: 80,
              procedureEdit: true,
            },
            {
              columnName: "热处理后-UT",
              procedureId: "工序ID2",
              procedureName: "工序名称2",
              standardId: "检验标准ID2",
              standardName: "检验标准名称2",
              procedureSamplingProportion: 70,
              procedureEdit: true,
            },
            {
              columnName: "热处理前-RT",
              procedureId: "工序ID3",
              procedureName: "工序名称3",
              standardId: "检验标准ID3",
              standardName: "检验标准名称3",
              procedureSamplingProportion: 88,
              procedureEdit: true,
            },
            {
              columnName: "热处理后-RT",
              procedureId: "工序ID4",
              procedureName: "工序名称4",
              standardId: "检验标准ID4",
              standardName: "检验标准名称4",
              procedureSamplingProportion: 99,
              procedureEdit: true,
            },
          ],
        },
      ];
      this.formateresdata(res);
    },
    // 优化后的 formateresdata 方法（核心）- 彻底优化性能
    formateresdata(res) {
      // 清理之前的缓存，避免内存泄漏
      this.loadedSelectRows.clear();
      
      const tableKey = this.blWeldTableKey();
      const columnsKey = this.blWeldColumnsKey();

      // 如果数据为空，直接返回
      if (!res || !res.length) {
        this[tableKey] = [];
        return;
      }
      
      // 1. 提前缓存动态列，避免重复生成（备料/固定各自维护一套表头）
      if (this[columnsKey].length === 0 && res[0]?.proceduresProportions) {
        const columnsTemp = [];
        const procedures = res[0].proceduresProportions;
        const procLen = procedures.length;
        // 批量生成动态列，用 for 循环替代 map（性能更高）
        for (let i = 0; i < procLen; i++) {
          const itemproce = procedures[i];
          const colPrefix = itemproce.columnName;
          // 预先计算字符串，避免模板字符串重复计算
          const prefixId = colPrefix + '-procedureId';
          const prefixProp = colPrefix + '-procedureSamplingProportion';
          const prefixStd = colPrefix + '-standardId';
          
          // 批量push，减少数组操作次数
          columnsTemp.push(
            // {
            //   label: colPrefix + '-工序',
            //   prop: prefixId,
            //   align: "center",
            //   width: "150px",
            //   edittype: "selectgx",
            // },
            {
              label: colPrefix + '-抽检比例',
              prop: prefixProp,
              align: "center",
              width: "150px",
              edittype: "number",
            },
            {
              label: colPrefix + '-检验标准',
              prop: prefixStd,
              align: "center",
              width: "150px",
              edittype: "selectbz",
            }
          );
        }
        // 一次性赋值，减少响应式更新次数
        this[columnsKey] = columnsTemp;
      }

      // 2. 异步分批处理数据，避免阻塞UI线程
      const dataLength = res.length;
      const dynamicColumnCount = this[columnsKey].length;
      
      // 根据数据量和列数动态调整处理批次大小
      // 列数越多，每批处理的数据越少
      const processBatchSize = dynamicColumnCount > 20 ? 10 : (dynamicColumnCount > 10 ? 20 : 50);
      const renderThreshold = dynamicColumnCount > 20 ? 20 : (dynamicColumnCount > 10 ? 30 : 100);
      
      // 如果数据量很大，先清空表格
      if (dataLength > renderThreshold) {
        this[tableKey] = [];
      }
      
      const processedData = [];
      let processIndex = 0;
      
      // 分批处理数据的函数
      const processBatch = () => {
        const endIndex = Math.min(processIndex + processBatchSize, dataLength);
        
        // 处理当前批次的数据
        for (let i = processIndex; i < endIndex; i++) {
          const sourceItem = res[i];
          
          // 直接修改原对象，减少对象创建开销（性能最优）
          // 注意：这会修改原始数据，但在这个场景下是可以接受的
          if (!sourceItem.editAble) {
            sourceItem.editAble = true;
          }
          if (!sourceItem.columnsdispatchId) {
            sourceItem.columnsdispatchId = [];
          }
          
          // 处理 proceduresProportions
          const procedures = sourceItem.proceduresProportions;
          if (procedures && procedures.length > 0) {
            const procLen = procedures.length;
            // 清空并重新填充数组
            const dispatchIds = [];
            dispatchIds.length = procLen; // 预分配数组长度
            
            // 预先定义常量字符串，避免重复创建
            const suffixId = '-procedureId';
            const suffixProp = '-procedureSamplingProportion';
            const suffixStd = '-standardId';
            const suffixDispatch = '-dispatchId';
            
            // 优化内层循环
            for (let j = 0; j < procLen; j++) {
              const itemproce = procedures[j];
              const colPrefix = itemproce.columnName;
              
              // 直接赋值到源对象，避免创建中间变量
              sourceItem[colPrefix + suffixId] = itemproce.procedureId;
              sourceItem[colPrefix + suffixProp] = itemproce.procedureSamplingProportion;
              sourceItem[colPrefix + suffixStd] = itemproce.standardId;
              
              dispatchIds[j] = {
                procedureDetail: colPrefix + suffixDispatch,
                value: itemproce.dispatchId,
              };
            }
            
            sourceItem.columnsdispatchId = dispatchIds;
          }
          
          processedData.push(sourceItem);
        }
        
        processIndex = endIndex;
        
        // 如果还有数据要处理，继续异步处理
        if (processIndex < dataLength) {
          // 使用 requestIdleCallback 或 setTimeout 实现异步处理
          if (window.requestIdleCallback) {
            requestIdleCallback(processBatch, { timeout: 100 });
          } else {
            setTimeout(processBatch, 0);
          }
        } else {
          // 所有数据处理完成，开始渲染
          this.renderTableData(processedData, dynamicColumnCount, renderThreshold);
        }
      };
      
      // 如果数据量较小，同步处理
      if (dataLength <= processBatchSize) {
        // 同步处理小数据量 - 直接修改原对象
        for (let i = 0; i < dataLength; i++) {
          const sourceItem = res[i];
          
          if (!sourceItem.editAble) {
            sourceItem.editAble = true;
          }
          if (!sourceItem.columnsdispatchId) {
            sourceItem.columnsdispatchId = [];
          }
          
          const procedures = sourceItem.proceduresProportions;
          if (procedures && procedures.length > 0) {
            const procLen = procedures.length;
            const dispatchIds = [];
            dispatchIds.length = procLen;
            
            const suffixId = '-procedureId';
            const suffixProp = '-procedureSamplingProportion';
            const suffixStd = '-standardId';
            const suffixDispatch = '-dispatchId';
            
            for (let j = 0; j < procLen; j++) {
              const itemproce = procedures[j];
              const colPrefix = itemproce.columnName;
              
              sourceItem[colPrefix + suffixId] = itemproce.procedureId;
              sourceItem[colPrefix + suffixProp] = itemproce.procedureSamplingProportion;
              sourceItem[colPrefix + suffixStd] = itemproce.standardId;
              
              dispatchIds[j] = {
                procedureDetail: colPrefix + suffixDispatch,
                value: itemproce.dispatchId,
              };
            }
            
            sourceItem.columnsdispatchId = dispatchIds;
          }
          
          processedData.push(sourceItem);
        }
        
        this.renderTableData(processedData, dynamicColumnCount, renderThreshold);
      } else {
        // 大数据量，异步分批处理
        processBatch();
      }
    },
    
    // 单独提取渲染逻辑，便于优化 - 关键性能优化
    renderTableData(processedData, dynamicColumnCount, threshold) {
      const tableKey = this.blWeldTableKey();
      const dataLength = processedData.length;
      
      // 关键优化1：冻结不需要响应式追踪的深层数据，减少Vue响应式系统开销
      // 只冻结深层嵌套数据，保持顶层数据可编辑
      for (let i = 0; i < dataLength; i++) {
        const item = processedData[i];
        // 冻结 proceduresProportions 数组（不需要编辑）
        if (item.proceduresProportions) {
          Object.freeze(item.proceduresProportions);
        }
        // 冻结 columnsdispatchId 数组结构（内部对象仍可修改）
        if (item.columnsdispatchId && item.columnsdispatchId.length > 0) {
          for (let j = 0; j < item.columnsdispatchId.length; j++) {
            Object.freeze(item.columnsdispatchId[j]);
          }
        }
      }
      
      // 关键优化2：根据数据量和列数决定渲染策略
      // 如果数据量非常大（超过100条且列数超过10列），采用更激进的策略
      const isLargeDataset = dataLength > 100 && dynamicColumnCount > 10;
      
      if (dataLength > threshold || isLargeDataset) {
        // 分批渲染 - 使用更小的批次
        this[tableKey] = [];
        
        // 根据数据规模和列数动态调整批次大小
        let batchSize;
        if (isLargeDataset) {
          // 大数据集：更小的批次
          batchSize = dynamicColumnCount > 20 ? 3 : (dynamicColumnCount > 15 ? 5 : 8);
        } else {
          batchSize = dynamicColumnCount > 20 ? 5 : (dynamicColumnCount > 10 ? 10 : 15);
        }
        
        let renderIndex = 0;
        let batchCount = 0;
        
        const renderBatch = () => {
          const endIndex = Math.min(renderIndex + batchSize, dataLength);
          const batch = processedData.slice(renderIndex, endIndex);
          
          // 关键优化3：使用 concat 一次性添加，只触发一次响应式更新
          // 这比循环 push 性能更好，因为只触发一次 Vue 的响应式更新
          this[tableKey] = this[tableKey].concat(batch);
          
          renderIndex = endIndex;
          batchCount++;
          
          if (renderIndex < dataLength) {
            // 根据批次数和数据规模调整延迟时间
            // 前几批快速渲染，后续批次逐渐增加延迟
            let delay = 0;
            if (isLargeDataset) {
              delay = batchCount <= 3 ? 0 : (batchCount <= 10 ? 30 : 50);
            } else {
              delay = batchCount <= 5 ? 10 : 30;
            }
            
            // 使用更优化的异步调度
            if (delay === 0 && window.requestAnimationFrame) {
              requestAnimationFrame(renderBatch);
            } else if (window.requestIdleCallback) {
              requestIdleCallback(renderBatch, { timeout: delay + 50 });
            } else {
              setTimeout(() => {
                if (window.requestAnimationFrame) {
                  requestAnimationFrame(renderBatch);
                } else {
                  renderBatch();
                }
              }, delay);
            }
          } else {
            // 渲染完成，延迟执行布局
            setTimeout(() => {
              this.$nextTick(() => {
                if(this.activeName === "0"){
                   if (this.$refs.tableDataref) {
                    clearTimeout(this.layoutTimer);
                    // 只执行一次布局，避免重复计算
                    this.$refs.tableDataref.doLayout();
                    this.layoutTimer = setTimeout(() => {}, 100);
                  }
                }else{
                   if (this.$refs.tableDataref2) {
                  clearTimeout(this.layoutTimer);
                  // 只执行一次布局，避免重复计算
                  this.$refs.tableDataref2.doLayout();
                  this.layoutTimer = setTimeout(() => {}, 100);
                }
                }
               
              });
            }, 150);
          }
        };
        
        // 立即开始渲染第一批
        renderBatch();
      } else {
        // 小数据量直接渲染
        this[tableKey] = processedData;
        
        // 延迟执行布局
        this.$nextTick(() => {
          setTimeout(() => {
            if(this.activeName === "0"){ 
              if (this.$refs.tableDataref) {
                clearTimeout(this.layoutTimer);
                this.$refs.tableDataref.doLayout();
                this.layoutTimer = setTimeout(() => {}, 50);
              }
            }else{
              if (this.$refs.tableDataref2) {
                clearTimeout(this.layoutTimer);
                this.$refs.tableDataref2.doLayout();
                this.layoutTimer = setTimeout(() => {}, 50);
              }
            }
            
          }, 50);
        });
      }
    },
    // 获取检验标准下拉选项
    async getWeldingProcedure() {
      let data = {
        entityFilter: {
          FilterConditions: [
            {
              FilterField: "momAffiliatedFactory",
              Compare: 0,
              Value: this.formInline.momWorkshopld,
              Relation: 0,
              Expresstype: 0,
              relation: 0,
            },
          ],
          IsUsePagination: false,
        },
      };
      let res = await this.$post(
        "/api/dgmompt/dgmomgl/v1.0/dgyjystandardprocessmaintenance_frm/extension/filter",
        data
      );
      this.WeldingProcedureList = res.returnValue.result;
      let data1 = {
        entityFilter: {
          FilterConditions: [
            {
              FilterField: "MomLevelSort",
              Compare: 0,
              Value: 1,
              Relation: 1,
              Lbracket: "(",
              Expresstype: 0,
              relation: 2,
            },
            {
              FilterField: "MomLevelSort",
              Compare: 0,
              Value: 2,
              Relation: 1,
              Rbracket: ")",
              Expresstype: 0,
              relation: 0,
            },
          ],
          IsUsePagination: false,
        },
      };
      let res1 = await this.$post(
        "api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter",
        data1
      );

      this.yjyzzjyfromtab = res1.returnValue.result;
    },
    async getpartType() {
      let res = await this.$get(
        "/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/partType/" +
          this.formInline.id
      );
      this.formInline["partTypeName"] = res.partTypeName;
      this.formInline["partTypeId"] = res.partTypeId;
    },
    // 获取探伤工序
    getProcess() {
      const data = {
        datalist: [
          {
            name: "MomProcessName",
            Compare: 6,
            value: "热处理",
          },
        ],
        IsUsePagination: false,
        pageNumber: 0,
        pageSize: 0,
      };
      this.$post(
        "/api/dgmompt/dgmomgl/v1.0/dgyjystandardprocessmaintenance_frm/extension/filter",
        $Axiosdata(data)
      ).then((res) => {
        this.ProcessOpt = res.returnValue.result;
      });
    },
    // 格式化探伤工序
    ProcessFormat(row, index) {
      if (row.flawDetectProcessCode && row.flawDetectProcessCode.id) {
        row.flawDetectProcessId = row.flawDetectProcessCode.id;
        row.flawDetectProcessCode = row.flawDetectProcessCode.momProcessName;
      } else {
        row.flawDetectProcessId = null;
        row.flawDetectProcessCode = '';
      }
      this.$set(this.tableData2, index, row);
    },
    // 获取检验标准
    getqcStandard() {
      const query = {
        FilterConditions: [
          {
            FilterField: "MomLevelSort",
            Compare: 0,
            Value: "1",
            Relation: 1,
            Expresstype: 0,
            Lbracket: "(",
            Rbracket: ")",
            relation: 0,
          },
        ],
        SortConditions: [],
        IsUsePagination: false,
        Pagination: {
          PageIndex: 1,
          PageSize: 20,
          PageCount: 0,
          TotalCount: 0,
        },
      };
      this.$post(
        "/api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter",
        query
      ).then((res) => {
        this.qcStandardOpt = res.returnValue.result;
      });
    },
    // 格式化检验标准
    qcStandardFormat(row, index) {
      if (row.qcStandardsName && row.qcStandardsName.id) {
        row.qcStandardsId = row.qcStandardsName.id;
        row.qcStandardsName = row.qcStandardsName.momLLevelCode;
      } else {
        row.qcStandardsId = null;
        row.qcStandardsName = '';
      }
      this.$set(this.tableData2, index, row);
    },
    // 格式化抽检比例
    ratioFormat(row) {
      if (!isNaN(row.samplingRatio)) {
        row.samplingRatio = Math.floor(Math.abs(row.samplingRatio));
      }
    },
    handleRemove(file, fileList) {
      // console.log(file, fileList);
    },
    handlePictureCardPreview(file) {
      this.dialogImageUrl = file.url;
      // this.dialogVisible = true;
    },
    generateUUID() {
      let d = new Date().getTime()
      let uuid = 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, function(c) {
        let r = (d + Math.random() * 16) % 16 | 0
        d = Math.floor(d / 16)
        return (c === 'x' ? r : (r & 0x3 | 0x8)).toString(16)
      })
      return uuid
    },
    // 优化：处理常规焊缝数据 - 异步分批处理，避免阻塞UI
    processConventionalWeldData(res) {
      res.forEach(item => {
        item.id = this.generateUUID()
      })
      this.tableData3 = res;
      let cloumnConf = []; // 动态列
      
      // 快速查找第一个有 proceduresProportions 的项
      for (let i = 0; i < res.length; i++) {
        if (res[i].proceduresProportions && res[i].proceduresProportions.length > 0) {
          cloumnConf = res[i].proceduresProportions;
          break;
        }
      }
      
      if (cloumnConf.length === 0) {
        this.columnsConf = [];
        return;
      }
      
      // 生成动态列配置
      this.generateColumnsConf(cloumnConf);
      
      // 异步处理数据，避免阻塞
      const dataLength = res.length;
      const processBatchSize = 20; // 每批处理20条
      let processIndex = 0;
      
      const processBatch = () => {
        const endIndex = Math.min(processIndex + processBatchSize, dataLength);
        
        // 处理当前批次
        for (let i = processIndex; i < endIndex; i++) {
          this.processConventionalWeldItem(res[i]);
        }
        
        processIndex = endIndex;
        
        if (processIndex < dataLength) {
          // 异步继续处理
          if (window.requestIdleCallback) {
            requestIdleCallback(processBatch, { timeout: 50 });
          } else {
            setTimeout(processBatch, 0);
          }
        }
      };
      
      // 开始处理
      processBatch();
        this.$nextTick(() => {
                if (this.$refs.tableData3ref) {
                  this.$refs.tableData3ref.$refs.multipleTable.doLayout()
                }
              });
    },
    
    // 生成动态列配置
    generateColumnsConf(cloumnConf) {
      this.columnsConf = [];
      const sortArrMap = {
        热处理前: [],
        热处理后: [],
        水压后: [],
      };
      const codeArr = ["RT", "UT", "TOFD", "PAUT", "MT", "PT"];
      
      // 使用 for 循环替代 map，性能更好
      for (let i = 0; i < cloumnConf.length; i++) {
        const itemproce = cloumnConf[i];
        let index1 = 0;
        let targetArr = null;
        const str = itemproce.columnName;
        
        if (typeof str === "string") {
          if (str.includes("热处理前")) {
            targetArr = sortArrMap["热处理前"];
          } else if (str.includes("热处理后")) {
            targetArr = sortArrMap["热处理后"];
          } else if (str.includes("水压后")) {
            targetArr = sortArrMap["水压后"];
          }
          index1 = codeArr.findIndex((item) => str.includes(item));
        }
        
        if (targetArr) {
          // 预计算字符串，避免重复拼接
          const suffixProp = "-procedureSamplingProportion";
          const suffixStd = "-standardId";
          
          targetArr.push({
            prop: str + suffixProp,
            label: str + "-抽检比例",
            slot: str + suffixProp,
            width: "180px",
            type: "number",
            index1,
          });
          targetArr.push({
            prop: str + suffixStd,
            label: str + "-检验标准",
            slot: str + suffixStd,
            width: "180px",
            type: "selectbz",
            index1,
          });
        }
      }
      
      // 排序
      Object.values(sortArrMap).forEach((arr) => {
        arr.sort((a, b) => a.index1 - b.index1);
      });
      
      // 合并列配置
      this.columnsConf = this.columnsConf.concat(
        sortArrMap["热处理前"],
        sortArrMap["热处理后"],
        sortArrMap["水压后"]
      );
    },
    
    // 处理单条常规焊缝数据
    processConventionalWeldItem(item) {
      item.columnsdispatchId = [];
      
      if (item.proceduresProportions && item.proceduresProportions.length > 0) {
        const procedures = item.proceduresProportions;
        const procLen = procedures.length;
        const dispatchIds = [];
        dispatchIds.length = procLen;
        
        // 预定义字符串常量
        const suffixId = "-procedureId";
        const suffixProp = "-procedureSamplingProportion";
        const suffixStd = "-standardId";
        const suffixDispatch = "-dispatchId";
        
        for (let j = 0; j < procLen; j++) {
          const itemproce = procedures[j];
          const colPrefix = itemproce.columnName;
          
          // 直接赋值
          item[colPrefix + suffixId] = itemproce.procedureId;
          item[colPrefix + suffixProp] = itemproce.procedureSamplingProportion;
          item[colPrefix + suffixStd] = itemproce.standardId;
          
          dispatchIds[j] = {
            procedureDetail: colPrefix + suffixDispatch,
            value: itemproce.dispatchId,
          };
        }
        
        item.columnsdispatchId = dispatchIds;
      }
      
      // 优化：下拉选项延迟初始化，只在需要时创建
      // 不再预先创建 gxOpt 和 bzOpt，而是在下拉框展开时才创建
      if (!item._bzOptInitialized) {
        item.bzOpt = this.yjyzzjyfromtab || [];
        item._bzOptInitialized = true;
      }
      
      // 冻结不需要响应式的深层数据
      if (item.proceduresProportions) {
        Object.freeze(item.proceduresProportions);
      }
    },
    
    // 优化：动态添加下拉选项，使用缓存避免重复创建
    setgxRowOpt(row, index, flag) {
      if (flag && !row._gxOptInitialized) {
        row.gxOpt = this.WeldingProcedureList || [];
        row._gxOptInitialized = true;
        // 不需要 $set，直接赋值即可（Vue会自动检测）
      }
    },
    setbzRowOpt(row, index, flag) {
      if (flag && !row._bzOptInitialized) {
        row.bzOpt = this.yjyzzjyfromtab || [];
        row._bzOptInitialized = true;
        // 不需要 $set，直接赋值即可
      }
    },
    updateRow(row, index) {
      this.$set(this.tableData3, index, row);
    },
  },
  computed: {
    cachedStandardOptions() {
      return this.selectOptionsCache.bz || this.yjyzzjyfromtab || [];
    },
    standardLabelMap() {
      const map = {};
      const list = this.yjyzzjyfromtab || [];
      for (let i = 0; i < list.length; i++) {
        const item = list[i];
        map[item.id] = item.momLLevelCode;
      }
      return map;
    },
    sketch0LabelMap() {
      return this.buildSketchLabelMap(this.queryFlawDetectionSketch0);
    },
    sketch1LabelMap() {
      return this.buildSketchLabelMap(this.queryFlawDetectionSketch1);
    },
    columns3Conf() {
      return [].concat(this.columns3, this.columnsConf);
    },
    columns4Conf() {
      return [].concat(this.columns4, [
        { prop: "id", label: "操作", slot: "act_slot", fixed: "right" },
      ]);
    },
  },
};
</script>
<style scoped>
.harderview > div {
  padding-right: 20px;
  padding-bottom: 10px;
  display: flex;
  align-items: center;
}
.harderview {
  display: flex;
  flex-wrap: wrap;
}
.el-table__body-wrapper {
  height: 400px !important;
}

.MainHeader {
  display: flex;
  justify-content: space-between;
}

.el-form-item {
  padding: 0 18px;
}
.fcg-headr {
  position: absolute;
  right: 0;
  top: 46px;
  align-items: center;
  white-space: nowrap;
  z-index: 2;
}
::v-deep .el-dialog__body {
  padding: 10px !important;
}
::v-deep .el-tabs__header {
  margin: 0px !important;
}

/* 下拉框性能优化样式 */
::deep .select-dropdown-optimize {
  max-height: 200px;
  overflow-y: auto;
}

/* 表格单元格优化 */
::deep .el-table__body-wrapper {
  overflow-x: auto;
  overflow-y: auto;
}

/* 减少表格重排 */
::deep .el-table__body {
  table-layout: fixed;
}

/* 优化下拉选项渲染 */
::deep .el-select-dropdown__item {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}
</style>
