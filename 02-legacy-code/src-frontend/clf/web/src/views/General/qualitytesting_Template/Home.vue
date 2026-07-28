<template>
  <div>
    <!-- 搜索栏-->
    <div class=" f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%;">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              模版名称：
              <el-input style="width: 170px" v-model="queryVo.name" clearable @keyup.enter.native="loadData(1)"
                placeholder="模版名称" size="mini"></el-input>
            </div>
            <div>
              探伤方式：
              <el-select style="width: 170px" v-model="queryVo.flawDetecTypeId" @change="loadData(1)" clearable
                size="mini" placeholder="探伤方式">
                <el-option v-for="item in tslxList" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div>
              部件类型：
              <el-select style="width: 250px" multiple v-model="queryVo.partTypeId" @change="loadData(1)" clearable
                size="mini" placeholder="部件类型">
                <el-option v-for="item in PartTypedata" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div>
              模版类型：
              <el-select style="width: 170px" v-model="queryVo.performType" @change="loadData(1)" clearable size="mini"
                placeholder="模版类型">
                <el-option v-for="item in TemplateTypedata" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div>
              车间：
              <el-select style="width: 170px" v-model="queryVo.momWorkshopId" @change="loadData(1)" clearable
                size="mini" placeholder="车间">
                <el-option v-for="(item, index) in workshopList" :key="index" :label="item.momFactoryName"
                  :value="item.id"></el-option>
              </el-select>
            </div>
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group">
            <el-button size="small" class="btn btn-success" @click="loadData(1)">筛选</el-button>
            <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
              <span class="icon iconfont">&#xe6b1;</span>
            </button>
          </div>
        </div>
      </div>

    </div>
    <div class="main-table">
      <!-- 主页表格 -->
      <div id="page-main">
        <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>质检表单模版</h4>
          </div>
          <div class="fx fx-group">
            <el-button size="small" @click="inspectclick(1)">新增</el-button>
          </div>
        </div>
        <!-- 表格主体-->
        <div class="table-body fx-fill">
          <VTable :isBorder="true" :handleRow="false" isType="checkbox" :columns="columns" 
            height="30vh" :table-data="tableData" @checkbox-change="handleRowClick" @handleRowClick="handleRowClick"
            :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
            @selection-change="handleSelectionChange">
            <template slot="hasDisable" slot-scope="{ row }">
              <el-tag size="small" v-if="row.hasDisable == 0" type="success" effect="dark">已启用</el-tag>
              <el-tag size="small" v-else type="warning" effect="dark">已停用</el-tag>
            </template>
            <!-- 是否展示 -->
            <template slot="hasDisplay" slot-scope="{ row }">
              <el-switch v-model="row.hasDisplay2" @change="switch_change(row, 1)"></el-switch>
            </template>
            <!-- 是否归档 -->
            <template slot="hasArchive" slot-scope="{ row }">
              <el-switch v-model="row.hasArchive2" @change="switch_change(row, 2)"></el-switch>
            </template>
            <!-- active-text="是" inactive-text="否" -->
            <template slot="approvalSignature" slot-scope="{ row }">
              <el-switch v-model="row.approvalSignature2" @change="switch_change(row, 3)"></el-switch>
            </template>
            <template slot="performType" slot-scope="{ row }">
              <span v-if="row.performType == 1">检查</span>
              <span v-if="row.performType == 2">探伤</span>
              <span v-if="row.performType == 3">生产</span>
              <span v-if="row.performType == 4">缺陷</span>
              <span v-if="row.performType == 5">评片</span>
              <span v-if="row.performType == 6">巡检</span>
            </template>
            <template slot="action" slot-scope="{row}">
              <el-button type="success" size="mini" @click.stop="masterlist(row, 1,)"
                v-if="row.hasDisable == 1">启用</el-button>
              <el-button type="danger" style="background-color:#e6a23c;border:1px solid #e6a23c" size="mini"
                @click.stop="masterlist(row, 2,)" v-if="row.hasDisable == 0">停用</el-button>
              <el-button type="danger" size="mini" icon="el-icon-view" circle @click.stop="masterlist(row, 3)"></el-button>
              <el-button type="danger" size="mini" icon="el-icon-edit" circle @click.stop="masterlist(row, 5)"></el-button>
              <el-button type="danger" size="mini" icon="el-icon-delete" circle @click.stop="masterlist(row, 4)"></el-button>
            </template>
          </VTable>
        </div>
      </div>
      <!-- 检验标准明细 -->
      <div style="padding-bottom: 40px;width: 98%;margin: auto;">
        <div class="table-header fx-b-c" style="padding: 0px">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>检验标准明细</h4>
            <span style="padding-left: 20px;" v-if="handleRowClickdata.id">
              <span style="padding-right: 10px;"> 质检模版名称：{{ handleRowClickdata.name }} </span>
              <span style="padding-right: 10px;">探伤方式：{{ handleRowClickdata.flawDetecTypeName }}</span>
              <span>部件类型：{{ handleRowClickdata.partTypeName }}</span>
            </span>
          </div>
        </div>
        <!-- 表格主体-->
        <div class="" v-loading="loading" element-loading-text="加载中...">
          <el-table :data="material_detail" :border="true" height="25vh" :header-cell-style="tableHeaderColor"
            ref="ELTABLE1" @row-click="handleRowClick_mater" header-row-class-name="table-title" stripe>
            <el-table-column width="50" label="选择" align="center">
              <template slot-scope="{ row }">
                <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
              </template>
            </el-table-column>
            <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
            <el-table-column align="center" label="检验标准" prop="qcStandardNames" resizable></el-table-column>
            <el-table-column align="center" label="备注" width="350" prop="remark" resizable></el-table-column>
            <el-table-column align="center" width="120" label="操作" resizable>
              <template slot-scope="scope">
                <el-button type="danger" size="mini" @click="AddData_template(scope)">新增数据模版</el-button>
              </template>
            </el-table-column>
          </el-table>
          <div style="width:100%;padding-top: 10px;display: flex;justify-content: flex-end">
            <el-pagination :total="isPagination2.total" style="right: 16px" :current-page="isPagination2.pageNumber"
              :page-sizes="isPagination2.pageSizeOptions" :page-size="isPagination2.pageSize" :small="true"
              @size-change="(e) => sizePageSize(e)" @current-change="(e) => currentnumber(e)"
              layout="total, sizes, prev, pager, next" background></el-pagination>
          </div>
        </div>
      </div>
      <!-- 数据模版数据 -->
      <div style="margin-bottom: 30px;width: 98%;margin: auto;">
        <div class="table-header fx-b-c" style="padding: 0px">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>数据模板</h4>
          </div>
        </div>
        <!-- 表格主体-->
        <div class="" v-loading="loading2" element-loading-text="加载中...">
          <el-table :header-cell-style="tableHeaderColor" :data="Datatemplate_datalist" :border="true" height="25vh"
            ref="ELTABLE" header-row-class-name="table-title" stripe>
            <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
            <el-table-column align="center" label="模版名称" prop="name" resizable></el-table-column>
            <el-table-column align="center" label="备注" prop="remark" resizable></el-table-column>
            <el-table-column align="center" width="150" label="操作" resizable>
              <template slot-scope="scope">
                <el-button type="danger" size="mini" icon="el-icon-edit" circle @click="Datatemplateclick(scope, 1)"></el-button>
                <el-button type="danger" size="mini" icon="el-icon-view" circle @click="Datatemplateclick(scope, 2)"></el-button>
                <el-button type="danger" size="mini" icon="el-icon-delete" circle @click="Datatemplateclick(scope, 3)"></el-button>
              </template>
            </el-table-column>
          </el-table>
          <div style="width:100%;padding-top: 10px;display: flex;justify-content: flex-end">
            <el-pagination :total="isPagination3.total" style="right: 16px" :current-page="isPagination3.pageNumber"
              :page-sizes="isPagination3.pageSizeOptions" :page-size="isPagination3.pageSize" :small="true"
              @size-change="(e) => sizePageSize_Data(e)" @current-change="(e) => currentnumber_Data(e)"
              layout="total, sizes, prev, pager, next" background></el-pagination>
          </div>
        </div>
      </div>
    </div>
    <!-- 数据模版 新增/编辑 -->
    <modals ref="modal" :button_show="buttonshow" :modal_title="modal_title" :disabled="disabled" save_title="保 存"
      @cancellation="cancellation" top="4vh" modal_width="90%" @save="saveclick">
      <el-form size="small" label-width="80px">
        <div style="width: 100%;margin: auto;">
          <div class="flex" style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;">
            <div class=" flex Datatemplate"
              style="border-top: none;border-bottom: none;margin-bottom: 0;align-items:center">
              <div>模版类型：
                <!-- 1:检查,2:探伤,3:生产,4:缺陷,5:评片 -->
                <span v-if="Data_template_form.TemplateType == 1">检查模版</span>
                <span v-if="Data_template_form.TemplateType == 2">探伤模版</span>
                <span v-if="Data_template_form.TemplateType == 3">生产模版</span>
                <span v-if="Data_template_form.TemplateType == 4">缺陷模版</span>
                <span v-if="Data_template_form.TemplateType == 5">评片模版</span>
                <span v-if="Data_template_form.TemplateType == 6">巡检模版</span>
              </div>
              <div>部件类型：{{ Data_template_form.PartType || '-' }}</div>
              <div>模版名称：{{ Data_template_form.qcFormTemplateId_name || '-' }}</div>
              <div style="max-width: 250px;">检验标准：{{ Data_template_form.qcStandardNames || '-' }}</div>
              <div>数据模板名称 ：<span style="color:red">*</span>
                <span v-if="modal_title == '查看数据模版'">{{ Data_template_form.qcTemplateName || '-' }}</span>
                <el-input v-else style="width: 180px" v-model="Data_template_form.qcTemplateName" clearable
                  placeholder="请输入" size="mini"></el-input>
              </div>
              <div>备注
                <span v-if="modal_title == '查看数据模版'">{{ Data_template_form.remark || '-' }}</span>
                <el-input v-else style="width: 180px" v-model="Data_template_form.remark" clearable placeholder="请输入"
                  size="mini"></el-input>
              </div>
            </div>
          </div>
          <div>
            <div v-loading="loading" element-loading-text="加载中...">
              <el-table :data="Datatemplate_data" :header-cell-style="tableHeaderColor" :height="tableHeight2"
                highlight-current-row border :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column align="center" type="index" label="序号" width="50">
                </el-table-column>
                <el-table-column align="center" prop="groupName" width="100" label="项次分组">
                </el-table-column>
                <el-table-column align="center" prop="name" width="100" label="项次名称">
                </el-table-column>
                <el-table-column align="center" prop="qcType" width="100" label="项次分类">
                  <template slot-scope="{row}">
                    <span v-if="row.qcType == 1">定性</span>
                    <span v-if="row.qcType == 2">定量</span>
                    <span v-if="row.qcType == 3">自定义</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="Inspectionstandards" width="120" label="控件类型">
                  <template slot-scope="{row}">
                    <!-- (1:字符串输入框,2:数字输入框,3:单选框,4:多选框,5:文件上传) -->
                    <span v-if="row.moduleType == 1">字符串输入框</span>
                    <span v-if="row.moduleType == 2">数字输入框</span>
                    <span v-if="row.moduleType == 3">单选框</span>
                    <span v-if="row.moduleType == 4">多选框</span>
                    <span v-if="row.moduleType == 5">文件上传</span>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="itemValue2" width="100" label="控件值">
                </el-table-column>
                <el-table-column align="center" prop="downBoxDisplay" width="100" label="是否下拉">
                  <template slot-scope="{row}">
                    <el-switch :disabled="modal_title == '查看数据模版'" v-model="row.downBoxDisplay"></el-switch>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="technicalFile" width="120" label="技术要求">
                  <template slot-scope="{row}">
                    <div v-if="modal_title == '查看数据模版'">
                      <span>{{ row.technicalFile || '-' }}</span>
                    </div>
                    <div v-else>
                      <!-- v-if='handleRowClickdata.momWorkshopId != "a25ba54e-3a09-479b-aaff-d6b4181bce86"' -->
                      <span >{{row.technicalFile||'-' }}</span>
                      <el-input size="mini"  v-model="row.technicalFile" placeholder="请输入内容"></el-input>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="precisionNum" width="120" label="精度(小数位数)">
                  <template slot-scope="{row}">
                    <div v-if="row.moduleType == 2">
                      <el-input style="width:80px;margin-right:10px" maxlength="1" :disabled="modal_title == '查看数据模版'"
                        size="mini" type="text" v-model="row.precisionNum" placeholder="请输入"></el-input>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="dynamicValue" width="100" label="是否动态">
                  <template slot-scope="scope">
                    <el-select style="width: 98%" :disabled="modal_title == '查看数据模版'" size="mini"
                      @change="dynamicValue_change(scope, scope.$index)" v-model="scope.row.dynamicValue" 
                      placeholder="是否动态">
                      <el-option label="否" value="0"></el-option>
                      <el-option label="是" value="1"></el-option>
                    </el-select>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="sourceDataId" width="130" label="数据源">
                  <template slot-scope="scope">
                    <el-select style="width: 98%"
                      :disabled='modal_title == "查看数据模版" || scope.row.dynamicValue == 0 || scope.row.show == true'
                      @change="sourceDataId_change" v-model="scope.row.sourceDataId" clearable size="mini"
                      placeholder="数据源">
                      <el-option v-for="(item, indexs) in sourceDataId" :key="indexs" :label="item.name" :value="item.id"></el-option>
                    </el-select>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="referenceNames" width="170" label="过滤条件名称">
                  <template slot-scope="scope">
                    <el-select style="width: 98%" multiple :disabled="modal_title == '查看数据模版' || scope.row.dynamicValue == 0"
                      v-model="scope.row.referenceNames" clearable size="mini" placeholder="过滤条件名称">
                      <el-option v-for="(item, indexs) in sourceDataId" :label="item.name" :key="indexs"
                        :value="item.name"></el-option>
                    </el-select>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="dataSql" width="150" label="数据查询SQL">
                  <template slot-scope="scope">
                    <el-input size="mini" type="textarea" @input="dataSql_input(scope)" :rows="2" v-model="scope.row.dataSql"
                      :disabled="modal_title == '查看数据模版' || scope.row.dynamicValue == 0 || scope.row.sourceDataId != ''"
                      placeholder="请输入内容"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="hasConclusion" width="120" label="是否填写结论">
                  <template slot-scope="scope">
                    <el-select style="width: 98%" :disabled="modal_title == '查看数据模版'" v-model="scope.row.hasConclusion"
                      size="mini" placeholder="是否填写结论">
                      <el-option label="否" value="0"></el-option>
                      <el-option label="是" value="1"></el-option>
                    </el-select>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="notes" width="250" label="实测默认值">
                  <template slot-scope="scope">
                    <!-- 文本输入框 -->
                    <div v-if="scope.row.qcType == 3 && scope.row.moduleType == 1">
                      <el-input style="width:80px;margin-right:10px" :disabled="modal_title == '查看数据模版'" size="mini"
                        type="text" v-for="(item, index) in scope.row.resultSetsNum" :key="index" v-model="item.value"
                        placeholder="请输入"></el-input>
                    </div>
                    <div v-if="scope.row.qcType == 2 && scope.row.moduleType == 1">
                      <el-input style="width:80px;margin-right:10px" :disabled="modal_title == '查看数据模版'" size="mini"
                        type="text" v-for="(item, index) in scope.row.resultSetsNum" :key="index" v-model="item.value"
                        placeholder="请输入"></el-input>
                    </div>
                    <!-- 数字输入框 没有小数点 -->
                    <div v-if="scope.row.qcType == 3 && scope.row.moduleType == 2">
                      <el-input style="width:80px;margin-right:10px" :disabled="modal_title == '查看数据模版'" size="mini"
                        v-for="(item, index) in scope.row.resultSetsNum" :key="index" type="number" v-model="item.value"
                        placeholder="请输入"></el-input>
                    </div>
                    <!-- 数字输入框 有数点 -->
                    <div v-if="scope.row.qcType == 2 && scope.row.moduleType == 2">
                      <el-input style="width:80px;margin-right:10px" :disabled="modal_title == '查看数据模版'" size="mini"
                        v-for="(item, index) in scope.row.resultSetsNum" :key="index" type="number" v-model="item.value"
                        placeholder="请输入"></el-input>
                    </div>
                    <!-- 单选按钮 -->
                    <div v-if="scope.row.moduleType == 3 && scope.row.itemValue.length > 0">
                      <el-radio :disabled="modal_title == '查看数据模版'" v-model="scope.row.defaultValue" size="mini"
                        :label="item" v-for="(item, index) in scope.row.itemValue" :key="index"></el-radio>
                    </div>
                    <!-- 多选按钮 -->
                    <div v-if="scope.row.moduleType == 4 && scope.row.itemValue.length > 0">
                      <el-checkbox-group v-model="scope.row.defaultValue">
                        <el-checkbox :disabled="modal_title == '查看数据模版'" v-for="(item, index) in scope.row.itemValue"
                          :key="index" :label="item"></el-checkbox>
                      </el-checkbox-group>
                    </div>
                    <!-- 文件上传 multiple  :on-exceed="handleExceed" v-if="scope.row.moduleType==5"-->
                    <div v-if="scope.row.moduleType == 5" @click="uploadclick(scope)">
                      <div v-if="scope.row.defaultValue.length < 1">
                        <el-upload action :limit="1" ref="rawmateriauploadref" :show-file-list="false"
                          :http-request="UploadImage" :file-list="fileListyuancail">
                          <el-button size="small" :disabled="modal_title == '查看数据模版'">点击上传</el-button>
                        </el-upload>
                      </div>
                      <div v-else>
                        <div v-for="(itemimg, index) in scope.row.defaultValue" :key="index">
                          <el-button size="small" :disabled="modal_title == '查看数据模版'"
                            @click="img_change(itemimg, index, 1)">预览</el-button>
                          <el-button size="small" :disabled="modal_title == '查看数据模版'" 
                            @click="img_change(itemimg, index, 2)">删除</el-button>
                        </div>
                      </div>
                    </div>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="remark" width="150" label="备注">
                  <template slot-scope="scope">
                    <el-input size="mini" v-model="scope.row.remark" :disabled="modal_title == '查看数据模版'"
                      placeholder="请输入内容"></el-input>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
        </div>
      </el-form>
    </modals>
    <!-- 新增/修改质检模板  -->
    <el-dialog :title="templatetitle" :visible.sync="templatepopup" width="95%" top="4vh" :close-on-click-modal="false"
      :before-close="rawmaterialshow_close" center>
      <div :style="{height: tableHeight,overflow: 'auto'}">
        <div class="flex" style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;">
          <div class=" Datatemplate" style="display: flex;flex-wrap: wrap;">
            <div style="padding-bottom: 5px;">模版类型：
              <span style="color:red">*</span>
              <el-select style="width: 100px" :disabled="templatetitle == '查看质检模版'" v-model="templatedata.TemplateType"
                clearable @change="TemplateTypeclick" size="mini" placeholder="模版类型">
                <el-option v-for="item in TemplateTypedata" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div>探伤类型：
              <span style="color:red" v-if="templatedata.TemplateType == 2">*</span>
              <el-select style="width: 150px"
                :disabled="templatedata.TemplateType == 2 && templatetitle != '查看质检模版' ? false : true"
                v-model="templatedata.weldingQcTaskType" clearable size="mini" placeholder="探伤类型">
                <el-option v-for="item in tslxList" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div>部件类型：<span style="color:red">*</span>
              <el-select style="width: 250px" :disabled="templatetitle == '查看质检模版'" v-model="templatedata.PartType"
                multiple clearable size="mini" placeholder="部件类型">
                <el-option v-for="item in PartTypedata" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div>模版名称：<span style="color:red">*</span>
              <el-input style="width: 200px" :disabled="templatetitle == '查看质检模版'" v-model="templatedata.qcTemplateName"
                clearable placeholder="模版名称" size="mini"></el-input>
            </div>
            <div>
              车间：<span style="color:red">*</span>
              <el-select style="width: 150px" :disabled="templatetitle == '查看质检模版'" v-model="templatedata.momWorkshopId" clearable size="mini"
                placeholder="车间">
                <el-option v-for="(item, index) in workshopList" :key="index" :label="item.momFactoryName"
                  :value="item.id"></el-option>
              </el-select>
            </div>
            <div >
              报告地址：
               <el-input style="width: 200px" :disabled="templatetitle == '查看质检模版'" v-model="templatedata.reportUrl"
                clearable placeholder="报告地址" size="mini"></el-input>
            </div>
            
          </div>
        </div>
        <!-- 表单模板 -->
        <div class="flex"
          style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
          <div class="bujian_header" style="border-top: none;border-bottom: none;margin-bottom: 0;">
            <div style="font-size: 16px;font-weight: 600;">检验标准</div>
          </div>
          <div>
            <el-button v-if="templatetitle != '查看质检模版'" size="small" @click="formtemplatesadd">新增</el-button>
          </div>
        </div>
        <div>
          <div v-loading="loading" element-loading-text="加载中...">
            <el-table :data="formtemplates_data" :header-cell-style="tableHeaderColor" highlight-current-row
              @row-click="singleElection" border height="200px" :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
              <el-table-column align="center" width="55" label="选择">
                <template slot-scope="scope">
                  <div class="radio" v-if="scope.row.radio == false"><i class="el-icon-circle-check"></i></div>
                  <div v-if="scope.row.radio == true" class="radio"><i class="el-icon-success"></i></div>
                </template>
              </el-table-column>
              <el-table-column align="center" type="index" label="序号" width="50">
              </el-table-column>
              <el-table-column align="center" prop="Inspectionstandards" label="检验标准">
                <template slot-scope="scope">
                  <el-select style="width: 100%" :disabled="templatetitle == '查看质检模版'"
                    v-model="scope.row.Inspectionstandards" filterable multiple
                    @change="Inspectionstandardsclick($event, scope.$index)" clearable size="small" placeholder="检验标准">
                    <el-option v-for="item in Inspectionstandards" :key="item.value" :label="item.label"
                      :value="item.value">
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column align="center" width="250" prop="notes" label="备注">
                <template slot-scope="{row}">
                  <span v-if="templatetitle == '查看质检模版'">{{ row.notes || '-' }}</span>
                  <el-input v-else size="mini" v-model="row.notes" placeholder="请输入内容"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" width="250" label="操作" v-if="templatetitle != '查看质检模版'">
                <template slot-scope="scope">
                  <el-button size="small" @click="Inspectionstandards_click(scope, 1)">表单项次</el-button>
                  <el-button size="small" @click.stop="Inspectionstandards_click(scope, 2)">复制</el-button>
                  <el-button size="small" :disabled="scope.$index < 1"
                    @click.stop="Inspectionstandards_click(scope, 3)">删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </div>

        <!-- 模版明细 -->
        <div class="flex"
          style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
          <div class="bujian_header" style="border-top: none;border-bottom: none;margin-bottom: 0;">
            <div style="font-size: 16px;font-weight: 600;">项次</div>
          </div>
          <div>
            <el-button v-if="templatetitle != '查看质检模版'" size="small"  @click="AddItem">新增项次</el-button>
          </div>
        </div>
        <!-- 表格主体-->
        <div>
          <div v-loading="loading" element-loading-text="加载中..." v-if="formtemplates_data.length > 0">
            <el-table ref="multipleTables" :header-cell-style="tableHeaderColor"
              :data="formtemplates_data[templateSelectionindex].data" border height="300px"
              :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
              <el-table-column align="center" type="index" label="序号" width="50">
              </el-table-column>
              <el-table-column align="center" prop="name" label="质检项目">
              </el-table-column>
              <el-table-column align="center" width="110" prop="moduleType" label="控件类型">
                <template slot-scope="{row}">
                  <span v-if="row.moduleType == 1">字符串输入框</span>
                  <span v-if="row.moduleType == 2">数字输入框</span>
                  <span v-if="row.moduleType == 3">单选框</span>
                  <span v-if="row.moduleType == 4">多选框</span>
                  <span v-if="row.moduleType == 5">文件上传</span>
                </template>
              </el-table-column>
              <el-table-column align="center" width="180" prop="groupName" :show-overflow-tooltip="true" label="分组名称">
              </el-table-column>
              <el-table-column align="center" prop="resultSetsNum" label="结果组数">
                <template slot-scope="scope">
                  <el-input size="small" v-if="templatetitle != '查看质检模版'" maxlength="2" oninput="value=value.replace(/[^0-9]/g,'')"
                    v-model="scope.row.resultSetsNum"
                    :disabled="scope.row.qcType == 3 && (scope.row.moduleType == 1 || scope.row.moduleType == 2) ? false : true"
                    placeholder="请输入内容"></el-input>
                  <el-input size="small" v-else v-model="scope.row.resultSetsNum" disabled placeholder="请输入内容"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" prop="technicalFile" label="技术要求">
                <template slot-scope="{row}">
                  <div v-if="templatetitle == '查看质检模版'">
                    <span>{{ row.technicalFile || '-' }}</span>
                  </div>
                  <div v-else>
                    <span v-if='handleRowClickdata.momWorkshopId != "a25ba54e-3a09-479b-aaff-d6b4181bce86"'>{{
                      row.technicalFile||'-' }}</span>
                    <el-input v-else v-model="row.technicalFile" disabled placeholder="请输入内容"></el-input>
                  </div>
                </template>
              </el-table-column>

              <el-table-column align="center" width="320" fixed="right" label="操作" v-if="templatetitle != '查看质检模版'">
                <template slot-scope="scope">
                  <el-button size="mini" :disabled="scope.$index == 0"
                    @click.stop="getUpMove(scope.row, scope.$index)">↑</el-button>
                  <el-button size="mini"
                    :disabled="formtemplates_data[templateSelectionindex].data.length - 1 == scope.$index"
                    @click="getDownMove(scope.row, scope.$index)">↓</el-button>
                  <el-button size="mini" :disabled="scope.$index == 0"
                    @click.stop="groupgetUpMove(scope.row, scope.$index)">分组↑</el-button>
                  <el-button size="mini"
                    :disabled="formtemplates_data[templateSelectionindex].data.length - 1 == scope.$index"
                    @click="groupgetDownMove(scope.row, scope.$index)">分组↑</el-button>
                  <el-button size="mini" icon="el-icon-delete" 
                    @click.stop="TemplateDetails_del(scope, scope.$index)"></el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
          <div v-else style="text-align: center;padding: 100px;font-size: 14px;color: #999;">
            暂无数据,请点击新增项次
          </div>

        </div>
      </div>
      <span slot="footer" >
        <el-button type="primary" size="small" :disabled="templatetitle == '查看质检模版'" @click="rawmaterialshow_close">取 消</el-button>
        <el-button type="primary" :disabled="templatetitle == '查看质检模版'" size="small"
          @click="rawmaterialshow_save">{{ templatetitle == '查看质检模版' ? '确 定' : '保 存' }}</el-button>
      </span>
    </el-dialog>
    <!-- 新增质检项目弹窗 -->
    <el-dialog title="新增质检项目" top="4vh" center :visible.sync="Quality_inspection_items" width="50%"
      :close-on-click-modal="false" :show-close="false">
      <el-input placeholder="输入关键字进行过滤" v-model="filterText">
      </el-input>
      <div style="height: 58vh;overflow: auto;">
        <!--   :default-checked-keys="defaultcheckedkeys"  :default-expanded-keys="defaultexpandedkeys"-->
        <el-tree class="filter-tree" :data="treedata3" default-expand-all node-key="id" :props="defaultProps"
          show-checkbox @check-change="handleCheckChange" :filter-node-method="filterNode" ref="tree">
        </el-tree>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button type="primary" size="mini" @click="Quality_inspection_itemsclose">取 消</el-button>
        <el-button type="primary" size="mini" @click="Quality_inspection_itemsclick">确 定</el-button>
      </span>
    </el-dialog>
    <el-dialog title="预览" top="4vh" center :visible.sync="image_Preview" width="80%" :close-on-click-modal="true"
      :show-close="false">
      <el-image style="width: auto; height: auto" :src="imgUrl" :preview-src-list="srcList">
      </el-image>
    </el-dialog>

  </div>
</template>
<script>

import modals from '@/components/modal/modal.vue';
import VTable from "@/components/Table_Component/Table_Component.vue";
import util from "@/utils/utils.js"
import axios from 'axios';
export default {
  name: 'HomeView',
  components: {
    modals, VTable,
  },
  data() {
    return {
      workshopList: [], //车间下拉数据
      sourceDataId: [],  //数据源
      // 数据模版
      image_Preview: false, //图片预览弹窗
      fileListyuancail: [],   //上传文件数据
      upload_index: '',   //点击上传文件的时候获取的当前行下标
      Datatemplate_data: [],   //新增编辑弹窗表格数据
      Datatemplate_datalist: [],  //数据模版列表数组
      modal_title: '',   //新增编辑弹窗标题
      Data_template_form: {
        TemplateType: '',  //模版类型
        remark: '',  //备注
        qcFormTemplateId_name: '',  //模版名称
        qcStandardNames: '',  //检验标准
        PartType: '',   //部件类型
        qcTemplateName: '',   //质检模版名称
      },
      Inspection_standards_form: {},   //点击检验标准的数据
      loading2: false,   //数据模版加载信息loading 
      zhijianid: '',   //之间模版详情id
      buttonshow: true,
      handleRowClickdata: {},   //主列表行点击数据
      uodateid: '',   //修改的时候查询的ID
      templateSelectionform: {},
      qcStandardName: [],
      Inspectionstandardsids: [],
      id: '',   //修改的ID
      treedatalist: [],   //tree属性结构选中的数据
      selection: [],   //检验标准列表默认选中的数据
      templateSelectionindex: '0',   //检验标准下标 项次根据index根据显示对应的二维数组
      qcFormTemplateId: '',  //主表模版ID
      defaultexpandedkeys: [],    //设置已有项次回显数组
      defaultcheckedkeys: [],
      checkList: [],  //弹窗点击表单项次选中的数据
      FormItem: {},   //弹窗点击表单项次按钮赋值的数据
      filterText: '',
      Quality_inspection_items: false,   //新增质检项目弹窗
      treedata: [],   //项次树形结构
      treedata2: [],
      defaultProps: {
        children: 'children',
        label: 'label'
      },
      Inspectionstandards: [],   //检验标准下拉数据
      formtemplates_data: [{
        Inspectionstandards: '', notes: '', data: [], radio: true
      }], //表单模版数据
      // 新增修改质检模版弹窗 参数
      templatedata: {
        momWorkshopId: '',  //车间id
        TemplateType: '',  //模版类型
        weldingQcTaskType: '',  //探伤类型
        PartType: '',   //部件类型
        reportUrl:'',
        qcTemplateName: '',   //模版名称
      },
      templatepopup: false,   //新增修改质检模版弹窗 
      templatetitle: '',      //弹窗标题
      // 组列表筛选条件
      queryVo: {
        momWorkshopId: '',  //车间id
        name: '',   //模版名称
        flawDetecTypeId: '',   //探伤模式
        performType: '',      //模版类型
        partTypeId: []   //部件类型
      },
      tableData: [],   //主列表数据
      selectData: [],   //主列表选中的数据
      PartTypedata: [],  //部件类型数据
      imgUrl: '',    //图片预览的路径
      srcList: [],  //图片预览的数据数组
      // (1:检查,2:探伤,3:生产,4:缺陷,5:评片 6：巡检)
      TemplateTypedata: [
        {
          value: 1,
          label: "检查",

        }, {
          value: 2,
          label: "探伤",

        }, {
          value: 3,
          label: "生产",

        }, {
          value: 4,
          label: "缺陷",

        }, {
          value: 5,
          label: "评片",
        }, {
          value: 6,
          label: "巡检",

        }
      ],
      tslxList: [],   //探伤类型下拉数据 
      columns: [
        {
          label: "质检模板名称",
          prop: "name",
          width: '260',
          align: "center",
        },
        {
          label: "模版类型",
          align: "center",
          slot: "performType",
        },
        {
          label: "部件类型",
          align: "center",
          prop: "partTypeName",
        },
        {
          label: "探伤方式",
          prop: "flawDetecTypeName",
          align: "center",
        },
        {
          label: "备注",
          prop: "remark",
          align: "center",
        },
        {
          label: "是否展示",
          slot: "hasDisplay",
          align: "center",
        },
        {
          label: "是否归档",
          slot: "hasArchive",
          align: "center",
        },
        {
          label: "审批签名",
          slot: "approvalSignature",
          align: "center",
        },
        {
          label: "车间",
          prop: "workShopIdName",
          align: "center",
        },

        {
          label: "启用状态",
          slot: "hasDisable",
          width: '90',
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          width: "200px",
          align: "center",
        },
      ],
      material_detail: [],   //检验标准明细
      rawmaterialshow: false,   //新增/修改模版弹窗
      disabled: false,   //按钮禁用
      loading: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
      // 检验标准明细分页参数
      isPagination2: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
      tableHeight:'', //质检模版弹窗高度
      tableHeight2:'', //数据模版弹窗高度
      // 数据模版分页参数
      isPagination3: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
    }
  },
  computed: {
    treedata3() {
      return this.treedata.filter(item =>
        item.label.toLowerCase().includes(this.filterText.toLowerCase())
      );
    }
  },
  watch: {

  },
  mounted() {
    window.onresize = () => {
        return (() => {
          this.tableHeight = window.innerHeight - 220+'px' //质检模版
          this.tableHeight2 = window.innerHeight - 250+'px' //数据模版
        })()
      }
  },
  created() {
     this.tableHeight = window.innerHeight - 220+'px'
     this.tableHeight2 = window.innerHeight - 250+'px' 
    this.get_workshopList();
    this.get_PartTypedata();   //获取部件类型下拉数据
    this.get_tslxListdata();   //获取探伤类型下拉数据
    this.get_Inspectionstandards();  //检验标准下拉数据
    this.get_queryQcGroupItem();    //获取分组，项次数据
  },
  methods: {
    dataSql_input(scope) {
      if (scope.row.dataSql) {
        scope.row.show = true
      } else {
        scope.row.show = false
      }
      scope.row.sourceDataId = ''
    },
    // 获取车间数据
    get_workshopList() {
      let loadingInstance = this.$Loading.service();
      let datas = {
        datalist: [],
        IsUsePagination: false,
      };
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/gcjmsymgcglform_frm/extension/filter", this.$axiosdata(datas)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          res.data.returnValue.result.forEach(item => {
            item.name = item.momProcessCode + '/' + item.momProcessName
          })
          this.workshopList = res.data.returnValue.result
          setTimeout(() => {
            this.loadData(1)
          }, 100);
        } else {
          this.workshopList = [];
        }
      });
    },
    // 图片操作事件 1预览  2删除
    img_change(id, index, type) {
      if (type == 1) {
        this.imgUrl = ''
        this.srcList = []
        const imageUrl = 'http://' + location.host + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + id
        this.imgUrl = imageUrl;
        this.srcList.push(imageUrl);
        this.image_Preview = true
      } else {
        let loadingInstance = this.$Loading.service();
        this.$http.delete("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" + id).then((res) => {
          this.$nextTick(() => { loadingInstance.close(); });
          if (res) {
            this.Datatemplate_data[this.upload_index].defaultValue.splice(index, 1)
            this.$message.success({ message: '文件删除成功' });
          } else {
            this.$message.error({ message: '文件删除失败' });
          }
        });
      }
    },
    // 上传图片 请求后台接口
    async uploadimg(file) {
      let that = this
      that.$Loading.service();
      const formData = new FormData()
      formData.append('files', file.file)
      axios.post('/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload', formData,
        {
          headers: { //头部参数
            'Content-Type': 'multipart/form-data'
            // header('Access-Control-Allow-Origin:*')
          }
        }).then(function (res) { //请求成功
          let loadingInstance = that.$Loading.service();
          that.$nextTick(() => { loadingInstance.close(); });
          that.fileListyuancail = []; //清空数据
          that.$refs.rawmateriauploadref.clearFiles();
          if (res.status == 200) {
            that.Datatemplate_data[that.upload_index].defaultValue.push(res.data)
            that.$message({ message: '文件上传成功！', type: 'success' });
          }
        }).catch(function (err) {
            that.$message({ message: '文件上传失败！', type: 'error' });
             let loadingInstance = that.$Loading.service();
            that.$nextTick(() => { loadingInstance.close(); });
            that.fileListyuancail = []; //清空数据
            that.$refs.rawmateriauploadref.clearFiles();
         })

    },
    //上传图片按钮
    UploadImage(file) {
      let name = file.file.name.split('.')
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["jpg", "png", "jpeg"].some((item) => item === types);
      if (!fileType) {
        this.$message.error("格式错误！请重新选择png,jpg,jpeg格式的图片");
        this.fileListyuancail = []; //清空数据
        return;
      }
      this.uploadimg(file)
    },
    // 开关是否需要签名
    switch_change(row, type) {
      if (type == 1) {
        row.hasDisplay = row.hasDisplay2 == true ? '0' : '1'
      } else if (type == 2) {
        row.hasArchive = row.hasArchive2 == false ? '0' : '1'
      } else {
        row.approvalSignature = row.approvalSignature2 == false ? '0' : '1'
      }
      let loadingInstance = this.$Loading.service();
      let datas = {
        id: row.id,
        hasDisplay: row.hasDisplay,
        hasArchive: row.hasArchive,
        approvalSignature: row.approvalSignature,
        performType: row.performType,
        flawDetecTypeId: row.flawDetecTypeId.flawDetecTypeId,
        flawDetecTypeName: row.flawDetecTypeName
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/upsertQcFormTempldate", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status != 500) {
          // this.$message.success({ title: '修改成功', message: res.info });
        } else {
          this.$message.error({ title: '错误', message: '修改失败' });
        }
      });
    },
    // 中文英文逗号分割
    splitByComma(text) {
      // 匹配中文逗号或英文逗号
      var regex = /,|，/;
      // 使用正则表达式进行分割
      var parts = text.split(regex);
      return parts;
    },

    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 根据数据模版单条数据ID查询数据模版详情
    get_Data_template_detail(id) {
      this.loading = true
      this.disabled = true
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultById/" + id).then((res) => {
        this.loading = false;
        this.disabled = false
        if (res.status == 200) {
          let sourceDataId = []
          this.zhijianid = res.data.id
          this.Data_template_form.remark = res.data.remark
          this.Data_template_form.TemplateType = res.data.performType
          this.Data_template_form.PartType = res.data.partTypeName
          this.Data_template_form.qcStandardNames = res.data.qcStandardNames
          this.Data_template_form.qcFormTemplateId_name = res.data.qcFormTemplateName
          this.Data_template_form.qcTemplateName = res.data.qcDataTemplateName
          res.data.qcItemVoList.forEach(item => {
            sourceDataId.push({
              id: item.itemId,
              name: item.name
            })
            item.referenceNames = item.referenceNames ? item.referenceNames.split(',') : []
            item.dataSql = item.dataSql || ''
            item.sourceDataId = item.sourceDataId || ''
            item.itemValue2 = item.itemValue
            if(item.dataSql){
              item.itemValue =  [],
              item.defaultValue =  []
            }else{
              item.itemValue = item.itemValue ? this.splitByComma(item.itemValue) : [],
              item.defaultValue = item.defaultValue ? this.splitByComma(item.defaultValue) : []
            }
              
            item.resultSetsNum = item.resultSetsNum
            if (item.qcType == 3 && item.moduleType == 1 || item.qcType == 3 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 2 || item.qcType == 1 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 1) {
              let resultSetsNum = []
              for (let index = 0; index < item.resultSetsNum; index++) {
                resultSetsNum.push({ value: '' })
              }
              item.resultSetsNum = resultSetsNum
            }
          })
          res.data.qcItemVoList.forEach(item => {
            if (Array.isArray(item.defaultValue) && Array.isArray(item.resultSetsNum)) {
              item.defaultValue.forEach((it, in1) => {
                item.resultSetsNum.forEach((it2, in2) => {
                  if (in1 == in2) {
                    it2.value = it
                  }
                })
              })
            }
            if (item.moduleType == 3 && item.itemValue.length > 0) {
              item.defaultValue = item.defaultValue[0]
            }
          })
          this.sourceDataId = sourceDataId
          this.Datatemplate_data = res.data.qcItemVoList
        } else {
          this.Datatemplate_data = []
        }
      });
    },
    // 数据模版列表操作按钮 1修改 2查看 3删除
    Datatemplateclick(scope, type) {
      if (type == 1) {
        this.modal_title = '修改数据模版'
        this.get_Data_template_detail(scope.row.id) //查询数据模版详情数据
        this.$refs.modal.handchange(true);
        this.buttonshow = true
      } else if (type == 2) {
        this.get_Data_template_detail(scope.row.id) //查询数据模版详情数据
        this.modal_title = '查看数据模版'
        this.buttonshow = false
        this.$refs.modal.handchange(true);
      } else {
        this.$confirm('确定删除模版名称为[' + scope.row.name + ']的数据吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcdatatemplatelist_frm/batchdeleteandsave", {
            "ids": [scope.row.id]
          }).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
              this.$message.success({ message: '删除成功!' });
              this.isPagination3.pageNumber = 1
              this.get_Data_template(this.Inspection_standards_form.id)
            }
          });
        }).catch(() => {

        });
      }
    },
    // 选择文件的时候获取当前行的数据  index
    uploadclick(e) {
      this.upload_index = e.$index
    },
    handleExceed(files, fileList) {
      this.$message.error(`只能上传一个文件`);
    },
    // 文件列表移除file, fileList
    handleRemove(file, fileList) {
      // this.$http.get("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/"+file.id).then((res) => {
      // });
      setTimeout(() => {
        this.Datatemplate_data[this.upload_index].defaultValue = fileList
      }, 300);
    },
    // 文件上传失败
    handelerror(err, file, fileList) {
      this.$message.error({ message: '文件上传失败!' });
      // console.log('文件上传失败', err, file, fileList)
    },
    // 文件上传成功的事件
    handelsuccess(response, file, fileList) {
      // console.log('文件上传成功', response, file, fileList)
    },
    // 文件上传中的事件
    handleprogress(event, file, fileList) {
      // console.log('文件上传中的事件', event, file, fileList)
    },
    // 点击已经存在的文件 
    handlePreview(file) {
      // console.log('点击已经存在的文件', file);
    },
    // 新增数据模版弹窗保存事件
    saveclick() {
      if (this.modal_title == '查看数据模版') {
        this.cancellation(); return
      }
      if (!this.Data_template_form.qcTemplateName) {
        this.$message.error({ message: '请输入数据模板名称!' }); return
      }
      if (this.Datatemplate_data.length == 0) {
        this.$message.error({ message: '模版数据为空不允许保存!' }); return
      }
      let datas = {
        qcTemplateQcStandardId: this.Inspection_standards_form.id,  //数据模板ID qcFormTemplateId
        remark: this.Data_template_form.remark,
        name: this.Data_template_form.qcTemplateName,   //质检模版名称
        id: this.modal_title == '新增数据模版' ? '' : this.zhijianid,
        qdtDefaults: []
      }
      for (let index = 0; index < this.Datatemplate_data.length; index++) {
        if (Array.isArray(this.Datatemplate_data[index].resultSetsNum)) {
          this.Datatemplate_data[index].resultSetsNum.forEach((item, indexs) => {
            if (this.Datatemplate_data[index].precisionNum > 0) {
              if (this.Datatemplate_data[index].precisionNum > 0 && item.value != '') {
                let digitdata = item.value.split(".")
                if (digitdata.length > 1) {
                  if (digitdata[1].length > this.Datatemplate_data[index].precisionNum) {
                    this.$notify.error({ message: '数据模版的第' + Number(index + 1) + '条数据实测默认值第' + Number(indexs + 1) + '输入框的小数位数不能大于' + this.Datatemplate_data[index].precisionNum + '位' }); return
                  }
                }
              }
              if (this.Datatemplate_data[index].precisionNum == 0 && item.value != '') {
                let digitdata = item.value.split(".")
                if (digitdata.length > 1) {
                  this.$notify.error({ message: '数据模版的第' + Number(index + 1) + '条数据实测默认值第' + Number(indexs + 1) + '输入框的不能有小数点' }); return
                }
              }
            }
          })
        }
      }
      this.Datatemplate_data.forEach((item, index) => {
        if (item.qcType == 3 && item.moduleType == 1 || item.qcType == 3 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 2 || item.qcType == 1 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 1) {
          let defaultValue2 = []
          for (let index = 0; index < item.resultSetsNum.length; index++) {
            defaultValue2.push(item.resultSetsNum[index].value)
          }
          item.defaultValue2 = defaultValue2
        }
        if (item.moduleType == 4) {
          let defaultValue2 = []
          item.defaultValue.forEach(item2 => {
            defaultValue2.push(item2)
          })
          item.defaultValue2 = defaultValue2

        } else if (item.moduleType == 3) {
          item.defaultValue2 = [item.defaultValue]
        } else if (item.moduleType == 5) {
          item.defaultValue2 = item.defaultValue
        }
        datas.qdtDefaults.push({
          hasConclusion: item.hasConclusion,  //是否填写结论
          remark: item.remark || '',
          dynamicValue: item.dynamicValue,
          sourceDataId: item.sourceDataId,
          referenceNames: item.referenceNames.join(','),
          dataSql: item.dataSql,
          technicalFile: item.technicalFile,
          downBoxDisplay: item.downBoxDisplay,
          id: item.qdtDefaultId,    //质检数据模板实测默认值id
          defaultValue: item.defaultValue2 ? item.defaultValue2.join(",") : item.defaultValue2,    //实测默认值(多个用逗号隔开)
          upperLimits: item.upperLimits,   //上限值number
          lowerLimits: item.lowerLimits,  //下限值number
          itemId: item.itemId,      //项次id
          qcTemplateItemId: item.qcTemplateItemId, //表单项次ID
          precisionNum: item.precisionNum
        })
      })
      this.loading = true
      this.disabled = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/upsertQcDataTempldate", datas).then((res) => {
        this.loading = false
        this.disabled = false
        if (res.status != 500) {
          this.$message.success({ message: '保存成功！' });
          this.get_Data_template(this.Inspection_standards_form.id)
          this.cancellation()
        }
      });
      // this.cancellation()
    },
    // 新增数据模版弹窗关闭事件
    cancellation() {
      this.Data_template_form=util.resetForm(this.Data_template_form)
      this.Datatemplate_data = []
      this.zhijianid = ''
      this.defaultexpandedkeys = [],    //设置已有项次回显数组
        this.defaultcheckedkeys = [],
        this.$refs.modal.handchange(false);
    },
    // 新增数据模版
    AddData_template(scope) {
      this.Inspection_standards_form = scope.row
      this.Data_template_form.TemplateType = scope.row.qcFormTemplateId.qcFormTemplateId_performType
      this.Data_template_form.PartType = scope.row.qcFormTemplateId.qcFormTemplateId_partTypeName
      this.Data_template_form.qcStandardNames = scope.row.qcStandardNames
      this.Data_template_form.qcFormTemplateId_name = scope.row.qcFormTemplateId.qcFormTemplateId_name
      this.buttonshow = true
      this.modal_title = '新增数据模版'
      this.$refs.modal.handchange(true);
      this.get_Data_template_default(this.Inspection_standards_form.id)
    },
    // 分组下移
    groupgetDownMove(scope, index) {
      let datalist = this.formtemplates_data[this.templateSelectionindex].data
      let [indexdata, arrlist, topdata, bottomdata, arrdata, groupdata, groupindex, fenzuyis_data] = [[], [], [], [], [], [], [], []]
      datalist.forEach((item, indexs) => {
        if (scope.groupId == item.groupId) {
          indexdata.push(indexs)
          arrlist.push(item)
        }
      })
      let ins = indexdata[indexdata.length - 1]
      if (ins >= (datalist.length - 1)) {
        this.$message.error({ message: '当前分组已经在最后不可下移！' }); return
      }
      // 上一个分组的其中一个ID
      let groupid = datalist[indexdata[indexdata.length - 1] + 1].groupId
      datalist.forEach((item, index) => {
        if (item.groupId == groupid) {
          groupindex.push(index)
          groupdata.push(item)
        }
        if (index <= indexdata[0] - 1) {
          topdata.push(item)
        }
        if (index > indexdata[indexdata.length - 1]) {
          bottomdata.push(item)
        }
      })
      datalist.forEach((item, index) => {
        if (index < indexdata[0]) {
          fenzuyis_data.push(item)
        }
      })
      arrdata = topdata
      arrdata = arrdata.concat(bottomdata)
      arrdata = arrdata.concat(arrlist)
      this.formtemplates_data[this.templateSelectionindex].data = arrdata
    },
    // 分组上移
    groupgetUpMove(scope, index) {
      let datalist = this.formtemplates_data[this.templateSelectionindex].data
      let [indexdata, arrlist, topdata, bottomdata, arrdata, groupdata, groupindex, fenzuyis_data] = [[], [], [], [], [], [], [], []]
      datalist.forEach((item, indexs) => {
        if (scope.groupId == item.groupId) {
          indexdata.push(indexs)
          arrlist.push(item)
        }
      })
      let ins = indexdata[0] - 1
      if (ins < 0) {
        this.$message.error({ message: '当前分组已经在第一不可上移！' }); return
      }
      // 上一个分组的其中一个ID
      let groupid = datalist[indexdata[0] - 1].groupId
      datalist.forEach((item, index) => {
        if (item.groupId == groupid) {
          groupindex.push(index)
          groupdata.push(item)
        }
        if (index <= indexdata[0] - 1) {
          topdata.push(item)
        }
        if (index > indexdata[indexdata.length - 1]) {
          bottomdata.push(item)
        }

      })
      datalist.forEach((item, index) => {
        if (index < groupindex[0]) {
          fenzuyis_data.push(item)
        }
      })
      arrdata = fenzuyis_data
      arrdata = arrdata.concat(arrlist)
      arrdata = arrdata.concat(groupdata)
      arrdata = arrdata.concat(bottomdata)
      this.formtemplates_data[this.templateSelectionindex].data = arrdata
    },
    // 数据排序
    datasorting(datalist) {
      // 唯一值的数组
      let keys = [];
      datalist.forEach(item => { if (!keys.includes(item.groupId)) { keys.push(item.groupId) } })
      let temp = []
      keys.forEach(item => { datalist.forEach(cell => { if (item === cell.groupId) { temp.push(cell) } }) })
      return temp
    },

    // 选择数据源
    sourceDataId_change(scope) {
      // this.$forceUpdate()
    },
    // 选择是否动态字段 0否 1是
    dynamicValue_change(scope, index) {
      let row = scope.row
      this.$forceUpdate()
      if (row.dynamicValue == 1) {

      } else {
        row.sourceDataId = ''
        row.referenceNames = []
        row.dataSql = ''
      }
    },
    // 检验标准选择事件
    Inspectionstandardsclick(e, index) {
      let ids = []
      e.forEach(item => {
        this.Inspectionstandards.forEach(items => {
          if (item == items.value) {
            ids.push(items.label)
          }
        })
      })
      this.formtemplates_data[index].qcStandardName = ids
      this.$forceUpdate()
    },
    // 主列表操作按钮 1启用 2停用 3查看 4删除 5修改
    masterlist(scope, type) {
      if (type == 1 || type == 2) {
        this.$confirm('确定要操作质检模版名称为【' + scope.name + '】的表单模版吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          let loadingInstance = this.$Loading.service();
          let data = {
            "dataChange": [
              {
                "ChangeType": "Modify",
                "ChangeInfo": {
                  "DataId": scope.id,
                  "hasDisable": type == 2 ? '1' : '0'
                }
              }
            ]
          }
          this.$http.put("/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm", data).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
              this.tableData.forEach(item => {
                if (item.id == scope.id) {
                  item.hasDisable = type == 2 ? '1' : '0'
                }
              })
              this.$message.success({ message: '操作成功!' });
            } else {
              this.$message.error({ message: '操作失败!' });
            }
          });
        }).catch(() => {

        });

      } else if (type == 3) {
        this.formtemplates_data = []
         this.templatedata.reportUrl =scope.reportUrl
        this.templatetitle = '查看质检模版'
        this.get_queryQcGroupItemdetail(scope.id)
      } else if (type == 4) {
        this.$confirm('确定删除质检模版名称为[' + scope.name + ']的数据吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/batchdeleteandsave", {
            "ids": [scope.id]
          }).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
              this.$message.success({ message: '删除成功!' });
              this.isPagination.pageNumber = 1
              this.material_detail = []
              setTimeout(() => {
                this.loadData()
              }, 500);
            }
          });
        }).catch(() => {

        });
      } else {
         this.templatedata.reportUrl =scope.reportUrl
        this.uodateid = scope.id
        this.templatetitle = '修改质检模版'
        this.formtemplates_data = []
        this.get_queryQcGroupItemdetail(scope.id)

        this.templatepopup = true
      }
    },
    // 新增修改质检模版弹窗选择模版类型不是检查就清空探伤类型
    TemplateTypeclick() {
      if (this.templatedata.TemplateType != 2) {
        this.templatedata.weldingQcTaskType = ''
      }
    },
    get_qcStandardNames(item) {
      let arr = []
      if (item) {
        let qcStandardNames = []
        qcStandardNames = item.split(",")
        qcStandardNames.forEach(item => {
          this.Inspectionstandards.forEach(items => {
            if (item == items.label) {
              arr.push(items.value)
            }
          })
        })
      }
      return arr
    },
    // 获取表单模版详情数据
    get_queryQcGroupItemdetail(id) {
      let loadingInstance = this.$Loading.service();
      this.$http.get("api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcFormTempldateById/" + id).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          
          this.templatedata.momWorkshopId = res.data.momWorkshopId,
            this.templatedata.TemplateType = Number(res.data.performType),       //模版类型
            this.templatedata.weldingQcTaskType = res.data.flawDetecTypeId,  //探伤类型
            this.templatedata.PartType = res.data.partTypeId.split(","),      //部件类型
            this.templatedata.qcTemplateName = res.data.name      //模版名称
          res.data.qcStandardMains.forEach((item, index) => {
            if (index == 0) {
              item.radio = true
            } else {
              item.radio = false
            }
            item.notes = item.remark
            item.data = item.qcItems
            item.qtQsDetails.forEach(items => {
              item.qcStandardName = item.qcStandardNames.split(",")
              item.Inspectionstandards = this.get_qcStandardNames(item.qcStandardNames)
              item.id = item.id
            })
            item.data.forEach(item2 => {
              item2.groupId = item2.qcItem.groupId,
                item2.id = item2.id,
                item2.groupName = item2.qcItem.groupName
              item2.itemValue = item2.qcItem.itemValue
              item2.moduleType = item2.qcItem.moduleType
              item2.partTypeName = item2.qcItem.partTypeName
              item2.qcType = item2.qcItem.qcType
              item2.name = item2.qcItem.name
            })
          })
          this.formtemplates_data = res.data.qcStandardMains
          this.templatepopup = true
        }
      });
    },
    // 获取分组，项次数据
    get_queryQcGroupItem() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcGroupItem", {
        "performType": this.queryVo.performType,
        "partTypeIds": this.queryVo.partTypeId.join(",")
      }).then((res) => {
        if (res.status == 200) {
          res.data.forEach(item => {
            item.label = item.momItemGrouping || ''
            item.children = item.qcItems
            item.children.forEach(items => {
              items.label = items.name
              items.resultSetsNum = 1
            })
          })
          this.treedata = res.data
          this.treedata2 = res.data
        }
      });
    },
    // 获取部件类型下拉数据
    get_PartTypedata() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgyjyparttypezlformz_frm/extension/filter", this.$axiosdata()).then((res) => {
        if (res.status == 200) {
          let arr = []
          res.data.returnValue.result.forEach(item => {
            arr.push({
              value: item.id,
              label: item.momPartType
            })
          })
          this.PartTypedata = arr
        }
      });
    },
    // 获取探伤类型下拉数据
    get_tslxListdata() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmtsmethodz_frm/extension/filter", this.$axiosdata()).then((res) => {
        if (res.status == 200) {
          let arr = []
          res.data.returnValue.result.forEach(item => {
            arr.push({
              value: item.id,
              label: item.momTsMethod
            })
          })
          this.tslxList = arr
        }
      });
    },
    // 获取检验标准下拉数据
    get_Inspectionstandards() {
      let data = {
        datalist: [{ name: 'MomLevelSort', value: '1', relation: 2 }, { name: 'MomLevelSort', value: '2', relation: 2 }],
        IsUsePagination: false,
        pageNumber: 0,
        pageSize: 0,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter", this.axiosdata2(data)).then((res) => {
        if (res.status == 200) {
          let arr = []
          res.data.returnValue.result.forEach(item => {
            arr.push({
              value: item.id,
              label: item.momLLevelCode
            })
          })
          this.Inspectionstandards = arr
        }
      });
    },
    // 根据检验标准明细ID获取数据模版
    get_Data_template(id) {
      if (!id) {
        return
      }
      let data = {
        datalist: [{ name: 'qcTemplateQcStandardId', value: id }],
        IsUsePagination: true,
        pageNumber: this.isPagination3.pageNumber,
        pageSize: this.isPagination3.pageSize,
      }
      this.loading2 = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcdatatemplatelist_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        this.loading2 = false
        if (res.status == 200) {
          this.Datatemplate_datalist = res.data.returnValue.result;
          this.isPagination3.total = res.data.returnValue.pagination.totalCount
        } else {
          this.Datatemplate_datalist = [];
        }
      });
    },
    // 根据检验标准明细ID获取新增数据模版默认信息列表
    get_Data_template_default(id) {
      this.loading = true

      this.$http.get("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultByQcStandardMainId/" + id).then((res) => {
        this.loading = false
        if (res.status == 200) {
          this.zhijianid = res.data.id
          let [sourceDataId] = [[]]
          res.data.qcItemVoList.forEach(item => {
            item.itemValue2 = item.itemValue,
              item.hasConclusion = item.hasConclusion ? item.hasConclusion + '' : "0"
            item.itemValue = item.itemValue ? this.splitByComma(item.itemValue) : [],
              item.resultSetsNum = item.resultSetsNum
            item.dynamicValue = item.dynamicValue == null ? '0' : item.dynamicValue
            item.referenceNames = item.referenceNames == null ? [] : referenceNames
            if (item.moduleType == 3 || item.moduleType == 4 || item.moduleType == 5) {
              item.defaultValue = item.defaultValue ? this.splitByComma(item.defaultValue) : []
            }
            sourceDataId.push({
              id: item.itemId,
              name: item.name
            })
            if (item.moduleType == 5) {
              // item.defaultValue= [{
              //     name: 'food.jpeg',
              //     url: 'https://fuss10.elemecdn.com/3/63/4e7f3a15429bfda99bce42a18cdd1jpeg.jpeg?imageMogr2/thumbnail/360x360/format/webp/quality/100'
              //   }]
            }
            if (item.qcType == 3 && item.moduleType == 1 || item.qcType == 3 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 2 || item.qcType == 1 && item.moduleType == 2 || item.qcType == 2 && item.moduleType == 1) {
              let resultSetsNum = []
              for (let index = 0; index < item.resultSetsNum; index++) {
                resultSetsNum.push({ value: '' })
              }
              if (item.qcType == 3 && item.moduleType == 2) {
                if (item.precisionNum > 0) {
                  var result = "";
                  for (var i = 0; i < item.precisionNum; i++) {
                    result += "0";
                  }
                  resultSetsNum.forEach(item => {
                    if (item.precisionNum > 0) {
                      item.value = '0.' + result
                    }
                  })
                }
              }
              item.resultSetsNum = resultSetsNum
            }
          })
          this.Datatemplate_data = res.data.qcItemVoList
          this.sourceDataId = sourceDataId
        } else {
          this.Datatemplate_data = []
        }
      });
    },
    // 获取通过表单模板ID，查询检验标准主对象 检验标准明细
    get_Inspection_standards() {
      let data = {
        datalist: [{ name: 'qcFormTemplateId', value: this.qcFormTemplateId, Compare: 0 }],
        IsUsePagination: true,
        pageNumber: this.isPagination2.pageNumber,
        pageSize: this.isPagination2.pageSize,
      }
      this.loading = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qctemplateqcstandardlist_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        this.loading = false
        if (res.status == 200) {
          this.material_detail = res.data.returnValue.result;
          this.isPagination2.total = res.data.returnValue.pagination.totalCount
        } else {
          this.material_detail = [];
        }
      });
    },

    getfiles(e) {
      let arr = []
      e.partTypeId.forEach((item, index) => {
        arr.push({
          Compare: 0,
          Expresstype: 0,
          name: 'partTypeId',
          Relation: '2',
          value: item + ''
        })
      })
      if (arr.length > 1) {
        arr[0].Lbracket = '('
        arr[arr.length - 1].Rbracket = ')'
      }
      arr[arr.length - 1].Relation = 1
      return arr
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) { this.isPagination.pageNumber = 1 }
      this.queryVo = util.funtrim(this.queryVo);
      let data = {
        datalist: [],
        IsUsePagination: true,
        pageNumber: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize
      }
      for (var i in this.queryVo) {
        if (Array.isArray(this.queryVo[i])) {
          if (this.queryVo[i].length > 0) {
            data.datalist = this.getfiles(this.queryVo)
            //   data.datalist.push({
            //   name:i,
            //   value:Array.isArray(this.queryVo[i])?this.queryVo[i].join(","):this.queryVo[i],
            //   Compare:i=='name'||i=='partTypeId'?6:0
            // })
          }
        } else {
          if (this.queryVo[i]) {
            data.datalist.push({
              name: i,
              value: this.queryVo[i],
              Compare: i == 'name' ? 6 : 0
            })
          }
        }
      }
       let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter", this.$axiosdata(data)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.handleRowClickdata = {};    //清空行点击事件的数据
          this.Datatemplate_datalist = [],   //清空数据模版列表
            this.Inspection_standards_form = {}   //清空检验标准单条数据信息
          if (res.data.returnValue.result.length > 0) {
            res.data.returnValue.result.forEach(item => {
              item.approvalSignature2 = item.approvalSignature == '0' ? false : true
              item.hasDisplay2 = item.hasDisplay == '1' ? false : true
              item.hasArchive2 = item.hasArchive == '0' ? false : true
            })
            res.data.returnValue.result.forEach(item => {
              this.workshopList.forEach(items => {
                if (item.momWorkshopId == items.id) {
                  item.workShopIdName = items.momFactoryName
                }
              })

            })
          }
          this.tableData = res.data.returnValue.result;
          this.material_detail = []
          this.isPagination.total = res.data.returnValue.pagination.totalCount
        } else {
          this.tableData = [];
        }
      });
    },

    axiosdata2(e) {
      let FilterConditions = []
      if (e) {
        e.datalist.forEach(item => {
          FilterConditions.push({
            "FilterField": item.name,   //字段名
            "Compare": item.Compare,   //默认0  需要模糊查询就传6
            "Value": item.value,   //参数值
            "Relation": 1,
            "Expresstype": 0,
            'relation': item.relation
          })
        })
      }
      // relation":0   //如果是最后一个就加上这个
      if (FilterConditions.length > 0) {
        FilterConditions[FilterConditions.length - 1].relation = 0
      }
      let datas = {
        "entityFilter": {
          "FilterConditions": FilterConditions,
          "SortConditions": [],
          "IsUsePagination": e ? e.IsUsePagination : false,   //是否需要分页
          "Pagination": {
            "PageIndex": e ? e.pageNumber : 0,
            "PageSize": e ? e.pageSize : 0,
            "PageCount": 0,
            "TotalCount": 0
          }
        }
      }
      return datas
    },
    //上移
    getUpMove(row, index) {
      let arr = this.formtemplates_data[this.templateSelectionindex].data;
      if (arr[index - 1].groupId != arr[index].groupId) {
        this.$message.error({ message: '不同分组不可上移！' }); return
      } else {
        arr.splice(index - 1, 1, ...arr.splice(index, 1, arr[index - 1]));
      }
    },
    //下移
    getDownMove(row, index) {
      let arr = this.formtemplates_data[this.templateSelectionindex].data;
      if (arr[Number(index) + 1].groupId != arr[index].groupId) {
        this.$message.error({ message: '不同分组不可下移！' }); return
      } else {
        arr.splice(index, 1, ...arr.splice(index + 1, 1, arr[index]));
      }
    },
    // 弹窗检验标准列表选中数据
    singleElection(row) {
      this.templateSelectionindex = this.formtemplates_data.indexOf(row)
      this.formtemplates_data.forEach((item, index) => {
        if (this.formtemplates_data.indexOf(row) == index) {
          item.radio = true
        } else {
          item.radio = false
        }
      })
    },
    // 点击新增表单项次
    AddItem() {
      if (this.formtemplates_data.length == 0) {
        this.$message.error({ message: '请先新增检验标准数据在新增项次' }); return
      } else {
        if (this.formtemplates_data[this.templateSelectionindex].data.length > 0) {
          let defaultexpandedkey = []
          this.formtemplates_data[this.templateSelectionindex].data.forEach(item => {
            defaultexpandedkey.push(item.itemId)
          })
          this.defaultexpandedkey = defaultexpandedkey
          this.defaultcheckedkeys = defaultexpandedkey
        } else {
          this.defaultexpandedkey = []
          this.defaultcheckedkeys = []
        }
        this.defaultexpandedkey.forEach((it, ins) => {
          this.treedata.forEach((item, index) => {
            item.qcItems.forEach((items, indexs) => {
              if (item.qcItems.length == this.defaultexpandedkey.length) {
                this.$set(item, 'disabled', true)
              }
              if (it == items.id) {
                this.$set(items, 'disabled', true)
              }
            })
          })
        })
        this.defaultcheckedkeys.forEach((it, ins) => {
          this.treedata.forEach((item, index) => {
            item.qcItems.forEach((items, indexs) => {
              if (it == items.id) {
                this.$set(items, 'disabled', true)
              }
            })
          })
        })
        this.Quality_inspection_items = true
      }
    },
    // 弹窗表单模版列表点击事件 1表单项次  2复制  3删除
    Inspectionstandards_click(e, type) {
      if (type == 1) {
        this.FormItem = e.row
      } else if (type == 2) {
        if (this.formtemplates_data[e.$index].Inspectionstandards.length == 0) {
          this.$message.error({ message: '请选择当前数据的检验标准选择完成再复制!' }); return
        }
        let arr = {
          id: '',
          radio: false,
          data: this.formtemplates_data[e.$index].data,
          notes: this.formtemplates_data[e.$index].notes,
          Inspectionstandards: '',
          qcStandardName: this.formtemplates_data[e.$index].qcStandardName
        }
        this.formtemplates_data.push(arr)
      } else {
        if (e.row.id) {
          this.$confirm('确定删除当前的内容吗?', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
          }).then(() => {
             let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/qctemplateqcstandardlist_frm/batchdeleteandsave", { ids: [e.row.id] }).then((res) => {
              this.$nextTick(() => { loadingInstance.close(); });
              if (res.status == 200) {
                this.formtemplates_data.splice(e.$index, 1)
                this.$message.success({ message: '删除成功!' })
                this.formtemplates_data.forEach((item, index) => {
                  if (index == 0) {
                    item.radio = true
                  } else {
                    item.radio = false
                  }
                })
              } else {
                this.tableData = [];
              }
            });
          }).catch(() => {

          });
        } else {
          this.formtemplates_data.splice(e.$index, 1)
          if (this.formtemplates_data.length > 0) {
            this.formtemplates_data.forEach((item, index) => {
              if (index == 0) {
                item.radio = true
              } else {
                item.radio = false
              }
            })
            this.templateSelectionindex = 0
          } else {
            this.formtemplates_data = []
          }

        }
      }
    },
    // 点击新增表单模版
    formtemplatesadd() {
      let arrlist = this.formtemplates_data
      for (let index = 0; index < arrlist.length; index++) {
        if (arrlist[index].Inspectionstandards.length == 0) {
          this.$message.error({ message: '请选择第' + (index + 1) + '条数据的检验标准!' }); return
        }
      }
      let data = { Inspectionstandards: '', notes: '', data: [], radio: this.formtemplates_data.length == 0 ? true : false }
      this.formtemplates_data.push(data)
    },
    // 模版明细删除按钮
    TemplateDetails_del(e, index) {
      if (e.row.id && !e.row.show) {
        this.$confirm('确定删除当前项次吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
           let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/qctemplateitemlist_frm/batchdeleteandsave", {
            "ids": [e.row.id]
          }).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
              this.$message.success({ message: '删除成功!' });
              this.formtemplates_data[this.templateSelectionindex].data.splice(index, 1)
            }
          });
        }).catch(() => {

        });
      } else {
        this.formtemplates_data[this.templateSelectionindex].data.splice(e.$index, 1)

      }
    },
    // 树形结构选择
    handleCheckChange(data, checked, indeterminate) {
      let check = this.$refs.tree.getCheckedKeys()
      this.treedatalist = check
    },
    // 质检项目相关数据
    filterNode(value, data) {
      if (!value) return true;
      return data.label.indexOf(value) !== -1;
    },
    // 新增质检项目弹窗关闭事件
    Quality_inspection_itemsclose() {
      this.treedata.forEach(item => {
        this.$set(item, 'disabled', false)
        item.children.forEach(items => {
          this.$set(items, 'disabled', false)
        })
      })
      this.Quality_inspection_items = false
    },
    // 新增质检项目弹窗确定事件
    Quality_inspection_itemsclick() {
      if (this.treedatalist.length == 0) {
        this.$message({ type: 'error', message: '请勾选数据后再点击确定!' }); return
      } else {
        let arr = []
        this.treedatalist.forEach(item1 => {
          this.treedata.forEach(item2 => {
            item2.children.forEach(item3 => {
              if (item1 == item3.id) {
                arr.push(item3)
              }
            })
          })
        })
        arr.forEach(item => {
          item.show = 1   //证明是新添加的数据标识
          item.itemId = item.id
        })
        this.formtemplates_data[this.templateSelectionindex].data.forEach((item, index) => {
          arr.forEach(items => {
            if (item.itemId == items.itemId) {
              this.formtemplates_data[this.templateSelectionindex].data.splice(index, arr.length)
            }
          })
        })
        let datalist = this.formtemplates_data[this.templateSelectionindex].data.concat(arr)
        this.formtemplates_data[this.templateSelectionindex].data = datalist
        this.formtemplates_data[this.templateSelectionindex].data = this.datasorting(this.formtemplates_data[this.templateSelectionindex].data)
        this.Quality_inspection_itemsclose()

      }
    },

    // 检验标准按钮操作 1新增 2修改 3删除 4复制
    inspectclick(e) {
      this.get_queryQcGroupItem()
      if (e == 1) {
        this.templatetitle = '新增质检模版'
        this.formtemplates_data = []
        this.templatepopup = true
      } else if (e == 2) {
        if (this.selectData.length > 1) {
          this.$message.error({ message: '请选择一条记录进行修改操作!' }); return
        } else {
          this.uodateid = this.selectData[0].id
          this.templatetitle = '修改质检模版'
          this.get_queryQcGroupItemdetail(this.selectData[0].id)
          this.templatepopup = true
        }
      } else if (e == 3) {
        let ids = []
        this.selectData.forEach(item => { ids.push(item.id) })
        this.$confirm('确定删除选中的' + this.selectData.length + '条内容?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
           let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/batchdeleteandsave", {
            "ids": ids
          }).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.returnValue == null) {
              this.$message.success({ message: '删除成功!' });
              this.isPagination.pageNumber = 1
              this.material_detail = []
              setTimeout(() => {
                this.loadData()
              }, 500);
            }
          });
        }).catch(() => {

        });
      } else {
        if (this.selectData.length > 1) {
          this.$message.error({ message: '请选择一条记录进行复制操作!' }); return
        } else {

        }
      }
    },

    // 质检模版新增/修改弹窗关闭事件
    rawmaterialshow_close() {
      this.templatedata.reportUrl ='',
      this.templatedata.momWorkshopId = '',  //车间id
        this.templatedata.TemplateType = '',  //模版类型
        this.templatedata.weldingQcTaskType = '',  //探伤类型
        this.templatedata.PartType = '',   //部件类型
        this.templatedata.qcTemplateName = '',   //模版名称
        this.templateSelection = ''
      this.templateSelectionform = {}
      this.uodateid = ''
      this.templatepopup = false
    },
    get_updateid(data) {
      data.forEach((item, index) => {
        if (this.templatetitle == '新增质检模版') {
          item.id = ''
          item.sortNo = Number(index) + 1
        }
        if (this.templatetitle == '修改质检模版') {
          item.id = item.show == 1 ? '' : item.id
          item.sortNo = Number(index) + 1
        }
      })
      return data
    },
    // 封装新增模版检验标准数据的方法
    get_item(item) {
      let arr = []
      item.Inspectionstandards.forEach((items, index) => {
        arr.push({
          qcStandardId: items,
          id: '',
          qcStandardName: item.qcStandardName[index]
        })
      })
      return arr
    },
    // 检测是否有相同得检验标准
    hasDuplicates(arr) {
      for (var i = 0; i < arr.length; i++) {
        for (var j = i + 1; j < arr.length; j++) {
          if (arr[i] === arr[j]) {
            return true; // 存在相同的元素，返回 true
          }
        }
      }
      return false; // 没有相同的元素，返回 false
    },
    // 质检模版新增/修改弹窗确定按钮 
    rawmaterialshow_save(e) {
      if (this.templatetitle == '查看质检模版') {
        this.rawmaterialshow_close()
        return
      }
      if (!this.templatedata.TemplateType) {
        this.$notify.error({ title: '错误', message: '请选择模版类型' }); return
      }
      if (this.templatedata.TemplateType == 2 && !this.templatedata.weldingQcTaskType) {
        this.$notify.error({ title: '错误', message: '请选择探伤类型' }); return
      }
      if (this.templatedata.PartType.length == 0) {
        this.$notify.error({ title: '错误', message: '请选择部件类型' }); return
      }
      if (!this.templatedata.qcTemplateName) {
        this.$notify.error({ title: '错误', message: '请输入模版名称' }); return
      }
      if (!this.templatedata.momWorkshopId) {
        this.$notify.error({ title: '错误', message: '请选择车间' }); return
      }
      if (this.formtemplates_data.length == 0) {
        this.$notify.error({ title: '错误', message: '请点击新增添加检验标准数据' }); return
      }
      if (this.formtemplates_data.length > 0) {
        let [arrdata] = [[]]
        for (let index = 0; index < this.formtemplates_data.length; index++) {
          if (this.formtemplates_data[index].Inspectionstandards.length == 0) {
            this.$notify.error({ title: '错误', message: '请选择第' + (index + 1) + '条的检验标准' }); return
          }
          if (this.formtemplates_data[index].Inspectionstandards.length > 0) {
            arrdata.push(this.formtemplates_data[index].Inspectionstandards.join(","))
          }
        }
        arrdata = arrdata.join(",")
        if (this.hasDuplicates(arrdata.split(",")) == true) {
          this.$notify.error({ title: '错误', message: '不能选择重复的检验标准' }); return
        }

      }
      //  部件类型名称封装 
      let [partTypeName, flawDetecTypeName] = [[], '']
      this.templatedata.PartType.forEach(item => {
        this.PartTypedata.forEach(item2 => {
          if (item == item2.value) {
            partTypeName.push(item2.label)
          }
        })
      })

      let qcStandardMains = []
      this.formtemplates_data.forEach((item, index) => {
        qcStandardMains.push({
          qcItems: this.get_updateid(item.data),
          qtQsDetails: this.get_item(item),
          qcFormTemplateId: '',    //质检表单模板ID
          qcStandardNames: item.qcStandardName.join(','),   //检验标准(多个以逗号分隔)
          remark: item.notes,    //备注
          id: item.id || '',       //新增id没有值,修改id值必传
        })
      })
      // 解析ID对应的探伤名称
      this.tslxList.forEach(item1 => {
        if (this.templatedata.weldingQcTaskType == item1.value) {
          flawDetecTypeName = item1.label
        }
      })

      let datas = {
        reportUrl:this.templatedata.reportUrl,
        momWorkshopId: this.templatedata.momWorkshopId,
        partTypeId: this.templatedata.PartType.join(","),  //部件类型id
        performType: this.templatedata.TemplateType,   //模版类型ID
        partTypeName: partTypeName.join(","),     //部件类型名称
        name: this.templatedata.qcTemplateName,   //模版名称
        remark: '',  //备注可选
        id: this.uodateid || '',   //模版ID 新增可不传
        qcStandardMains: qcStandardMains,
        flawDetecTypeId: this.templatedata.weldingQcTaskType,     //探伤类型ID    可选
        flawDetecTypeName: flawDetecTypeName,   //探伤类型名称  可选

      }
       let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/upsertQcFormTempldate", datas).then((res) => {
        this.$nextTick(() => {
          loadingInstance.close();
        });
        if (res.status != 500) {
          this.rawmaterialshow_close()
          this.loadData()
          this.$notify.success({
            title: '保存成功',
            message: res.info
          });
        } else {
          this.$notify.error({
            title: '错误',
            message: '保存失败'
          });
        }
      });
    },
    // 主列表行点击事件
    handleRowClick(row) {
      // this.$refs.multipleTable.toggleRowSelection(row);
      // this.handleRowClickdata=row
      // this.qcFormTemplateId=row.id
      //  this.get_Inspection_standards()
      if (!row.isChecked) {
        this.tableData.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
      }
      this.handleRowClickdata = row
      this.qcFormTemplateId = row.id
      this.Datatemplate_datalist = []
      this.material_detail = []
      this.get_Inspection_standards()
    },
    // 检验标准列表行点击事件
    handleRowClick_mater(row) {
      this.Inspection_standards_form = row
      if (!row.isChecked) {
        this.material_detail.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
        this.Datatemplate_datalist = []
        this.get_Data_template(this.Inspection_standards_form.id);   //获取数据模版列表
      }
    },
    // 详情分页条数
    sizePageSize(e) {
      this.isPagination2.pageSize = e
      this.get_Inspection_standards();
    },
    // 详情分页点击
    currentnumber(e) {
      this.isPagination2.pageNumber = e
      this.get_Inspection_standards();
    },
    // 数据模版 分页条数
    sizePageSize_Data(e) {
      this.isPagination3.pageSize = e
      this.get_Data_template(this.Inspection_standards_form.id);   //获取数据模版列表
    },
    // 数据模版 分页点击
    currentnumber_Data(e) {
      this.isPagination3.pageNumber = e
      this.get_Data_template(this.Inspection_standards_form.id);   //获取数据模版列表
    },
    // 重置主列表筛选条件
    resetForm() {
      this.queryVo=util.resetForm(this.queryVo)
      this.loadData(1)
    },
    //主列表 一页显示条数  
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.loadData(1)
    },
    // 主列表 页码
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.loadData()
    },
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e
    },
  }
}
</script>
<style scoped>
::v-deep .el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 15px;
}
.Datatemplate {
  padding-bottom: 10px
}

.Datatemplate>div {
  padding-right: 20px
}

.el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 5px 15px 15px 15px;
}

.header_view {
  align-items: center;
  margin: auto;
  padding-bottom: 0px;
}

.header_view>div {
  margin-right: 20px;
  margin-bottom: 15px;
}

.bujian_header>div>span:nth-child(1) {
  font-weight: 500;
  font-size: 16px;
}

.bujian_header>div {
  /* max-width: 15%; */
  padding-right: 20px;
  padding-bottom: 0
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

.modal_view {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
}

.modal_view>div {
  width: 33%;
  padding-bottom: 14px;
  display: flex;
}
</style>