<template>
  <div class="home fx-col" style="height: 100vh;" v-loading="loading" element-loading-text="加载中...">
    <!-- 搜索栏-->
    <div class=" f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%;justify-content: space-between;">
        <div style="width:94%">
          <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
            <div class="flex" style="margin-right: 20px;align-items: center;padding-bottom: 10px;">
              <div style="padding-left: 20px;">工号：</div>
              <el-input style="width: 130px;" v-model="queryVo.momJobNumber" clearable @keyup.enter.native="loadData(1)"
                placeholder="工号" size="mini"></el-input>
            </div>
            <div class="flex" style="margin-right: 20px;align-items: center;padding-bottom: 10px;">
              <div>部件图号：</div>
              <el-input style="width: 130px;" v-model="queryVo.momPartsDrawingNumber" clearable
                @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
            </div>
            <div class="flex" style="margin-right: 20px;align-items: center;padding-bottom: 10px;">
              <div>是否齐套：</div>
              <el-select style="width: 130px;" v-model="queryVo.momfullset" @change="loadData(1)" multiple size="mini"
                placeholder="是否齐套">
                <el-option v-for="item in option1" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div class="flex" style="margin-right: 20px;align-items: center;padding-bottom: 10px;">
              <div>排料状态：</div>
              <el-select style="width: 130px;" v-model="queryVo.dischargeStatus" @change="loadData(1)" multiple
                size="mini" placeholder="排料状态">
                <el-option v-for="item in option" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div class="flex" style="margin-right: 20px;align-items: center;padding-bottom: 10px;">
              <div>落料单导入：</div>
              <el-select style="width: 130px;" v-model="queryVo.blankingimportStatus" @change="loadData(1)" multiple
                size="mini" placeholder="落料单导入">
                <el-option v-for="item in blankingimportStatusoption" :key="item.value" :label="item.label"
                  :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div class="flex" style="margin-right: 20px;align-items: center;padding-bottom: 10px;">
              <div>原材料导入：</div>
              <el-select style="width: 130px;" v-model="queryVo.materialimportStatus" @change="loadData(1)" multiple
                size="mini" placeholder="原材料导入">
                <el-option v-for="item in materialimportStatusoption" :key="item.value" :label="item.label"
                  :value="item.value">
                </el-option>
              </el-select>
            </div>
            <div style="padding-bottom: 10px;margin-right: 20px;">计划年度：
              <el-date-picker size="mini" style="width:120px" v-model="queryVo.momYear" @change="loadData(1)" type="year"
                placeholder="选择年">
              </el-date-picker>
            </div>
            <div style="padding-bottom: 10px;">计划月度：
              <el-select style="width:200px" multiple v-model="queryVo.momMonth" @change="loadData(1)" filterable
                clearable size="mini" placeholder="项目计划月度">
                <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                  :value="item.id"></el-option>
              </el-select>
            </div>
          </el-form>
        </div>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group">
            <el-button @click="loadData">筛选</el-button>
            <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
              <span class="icon iconfont">&#xe6b1;</span>
            </button>
          </div>
        </div>
      </div>
    </div>
    <!-- 主列表表格 -->
    <div id="page-main" class="f-page-main fx-fill" style="padding-bottom: 30px;">
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>排料管理</h4>
        </div>
        <div class="fx fx-group">
          <el-button class="btn" @click="tableData_exportExcel" :disabled="tableData.length == 0">导出数据</el-button>
          <el-button class="btn" @click="add(9)" :disabled="selectData.length != 1 ? true : false">弯管数据</el-button>
          <el-button class="btn" @click="add(8)" :disabled="selectData.length == 0 ? true : false">删除落料单</el-button>
          <el-button class="btn" @click="add(7)" :disabled="selectData.length == 0 ? true : false">生成落料单订单</el-button>
          <!-- <el-button class="btn" @click="add(6)" :disabled="selectData.length == 0 ? true : false">开始排料</el-button> -->
          <el-button class="btn" @click="add(4)" :disabled="selectData.length == 0 ? true : false">落料单导入</el-button>
          <div style="position: relative;">
            <el-button class="btn  " :disabled="selectData.length == 0 ? true : false" @click="add(5)">原材料导入</el-button>
            <div class="yuacnailiao_data_view" v-if="workshopshow">
              <div @click="workshopclick(101)">101</div>
              <div @click="workshopclick(103)">103</div>
            </div>
            <div class="workshop_popup" @click="workshopshow = false" v-if="workshopshow"></div>
          </div>
          <el-upload action :limit="1" :disabled="disabled" :show-file-list="false" ref="getExcelupload"
            :http-request="getExcel" :file-list="fileList">
            <el-button class="btn" size="small">管子排料导入</el-button>
          </el-upload>
          <!-- </div> -->
          <el-button class="btn  " :disabled="selectData.length == 0 ? true : false" @click="tubeiZingTK">管子排料</el-button>
        </div>
      </div>
      <div class="table-body fx-fill">
        <el-table :data="tableData" :border="true" :header-cell-style="tableHeaderColor" :height="tableHeight" ref="ELTABLE"
          header-row-class-name="table-title" stripe @row-click="selectRow" :row-class-name="tableRowClassName"
          @selection-change="(selection) => { selectData = selection }">
          <el-table-column align="center" type="selection" width="45"></el-table-column>
          <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
          <el-table-column align="center" label="状态" prop="layoutstatus" width="100px" resizable>
            <template slot-scope="{row}">
              <el-tag v-if="row.layoutstatus == '0'" type="warning" effect="dark">未排料</el-tag>
              <el-tag v-if="row.layoutstatus == '1'" type="" effect="dark">部分排料</el-tag>
              <el-tag v-if="row.layoutstatus == '2'" type="success" effect="dark">已完成排料</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="项目名称" show-overflow-tooltip prop="momprojectname"
            resizable></el-table-column>
          <el-table-column align="center" label="工号" width="105px" prop="momjobnumber" resizable></el-table-column>
          <el-table-column align="center" label="部件图号" width="130px" prop="mompartsdrawingnumber"
            resizable></el-table-column>
          <el-table-column align="center" label="项目计划" width="100" prop="layoutplandate" resizable>
            <template slot-scope="{row}">
              <div>{{ row.layoutplandate || '-' }}</div>
            </template>
          </el-table-column>
          <el-table-column align="center" label="生成落料单" width="100" prop="hascreateblanking" resizable>
            <template slot-scope="{row}">
              <el-tag v-if="row.hascreateblanking == '0'" type="warning" effect="dark">未生成</el-tag>
              <el-tag v-if="row.hascreateblanking == '1'" type="success" effect="dark">已生成</el-tag>
              <el-tag v-if="row.hascreateblanking == '2'" type="" effect="dark">生成中</el-tag>
              <el-tag v-if="row.hascreateblanking == '3'" type="danger" effect="dark">生成异常</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" width="180" label="落料单生成订单异常信息" prop="blankingErrMsg" resizable>
            <template slot-scope="{row}">
              <div>{{ row.blankingErrMsg || '-' }}</div>
            </template>
          </el-table-column>
          <el-table-column align="center" label="落料单导入" width="100" prop="blankingimport" resizable>
            <template slot-scope="{row}">
              <el-tag v-if="row.blankingimport == '0' || row.blankingimport == null" type="warning"
                effect="dark">未导入</el-tag>
              <el-tag v-if="row.blankingimport == '1'" type="success" effect="dark">已导入</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="原材料导入" width="100" prop="momrawbatch" resizable>
            <template slot-scope="{row}">
              <el-tag v-if="!row.momrawbatch" type="warning" effect="dark">未导入</el-tag>
              <el-tag v-else type="success" effect="dark">已导入</el-tag> 
            </template>
          </el-table-column>
          <el-table-column align="center" label="原材料齐套" width="100" prop="momfullset" resizable>
            <template slot-scope="{row}">
              <el-tag v-if="row.momfullset == '0'" type="warning" effect="dark">未齐套</el-tag>
              <el-tag v-if="row.momfullset == '1'" type="success" effect="dark">已齐套</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="生产部件类型" show-overflow-tooltip width="120" prop="mompartsdrawingname"
            resizable></el-table-column>
          <el-table-column align="center" label="部件名称" show-overflow-tooltip prop="mompartsdrawingname"
            resizable></el-table-column>
          <el-table-column align="center" label="生产车间" prop="productionworkshop" resizable>
            <template slot-scope="{row}">
              <div>{{ row.productionworkshop || '-' }}</div>
            </template>
          </el-table-column>
        </el-table>
        <el-table :data="tableData" :border="true" v-show="tableData == 1" id="tabledata1"
          :header-cell-style="tableHeaderColor" height="70vh" header-row-class-name="table-title" stripe
          @row-click="selectRow" :row-class-name="tableRowClassName"
          @selection-change="(selection) => { selectData = selection }">
          <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
          <el-table-column align="center" label="状态" prop="layoutstatus" width="100px" resizable>
            <template slot-scope="{row}">
              <el-tag v-if="row.layoutstatus == '0'" type="warning" effect="dark">未排料</el-tag>
              <el-tag v-if="row.layoutstatus == '1'" type="" effect="dark">部分排料</el-tag>
              <el-tag v-if="row.layoutstatus == '2'" type="success" effect="dark">已完成排料</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="项目名称" width="150px" prop="momprojectname" resizable></el-table-column>
          <el-table-column align="center" label="工号" width="105px" prop="momjobnumber" resizable></el-table-column>
          <el-table-column align="center" label="部件图号" width="120px" prop="mompartsdrawingnumber"
            resizable></el-table-column>
          <el-table-column align="center" label="项目计划" prop="layoutplandate" resizable>
            <template slot-scope="{row}">
              <div>{{ row.layoutplandate || '-' }}</div>
            </template>
          </el-table-column>
          <el-table-column align="center" label="生成落料单" prop="hascreateblanking" resizable>
            <template slot-scope="{row}">
              <el-tag v-if="row.hascreateblanking == '0'" type="warning" effect="dark">未生成</el-tag>
              <el-tag v-if="row.hascreateblanking == '1'" type="success" effect="dark">已生成</el-tag>
              <el-tag v-if="row.hascreateblanking == '2'" type="" effect="dark">生成中</el-tag>
              <el-tag v-if="row.hascreateblanking == '3'" type="danger" effect="dark">生成异常</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="落料单导入" prop="blankingimport" resizable>
            <template slot-scope="{row}">
              <el-tag v-if="row.blankingimport == '0' || row.blankingimport == null" type="warning"
                effect="dark">未导入</el-tag>
              <el-tag v-if="row.blankingimport == '1'" type="success" effect="dark">已导入</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="原材料导入" prop="momrawbatch" resizable>
            <template slot-scope="{row}">
              <el-tag v-if="!row.momrawbatch" type="warning" effect="dark">未导入</el-tag>
              <el-tag v-else type="success" effect="dark">已导入</el-tag> 
              <!-- <el-tag v-if="row.materialimportstatus == '0' || row.materialimportstatus == null" type="warning"
                effect="dark">未导入</el-tag>
              <el-tag v-if="row.materialimportstatus == '1'" type="primary" effect="dark">部分导入</el-tag>
              <el-tag v-if="row.materialimportstatus == '2'" type="success" effect="dark">已导入</el-tag> -->
            </template>
          </el-table-column>
          <el-table-column align="center" label="原材料齐套" prop="momfullset" resizable>
            <template slot-scope="{row}">
              <el-tag v-if="row.momfullset == '0'" type="warning" effect="dark">未齐套</el-tag>
              <el-tag v-if="row.momfullset == '1'" type="success" effect="dark">已齐套</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="生产部件类型" width="170px" prop="mompartsdrawingname"
            resizable></el-table-column>
          <el-table-column align="center" label="部件名称" width="170px" prop="mompartsdrawingname"
            resizable></el-table-column>
          <el-table-column align="center" label="生产车间" prop="productionworkshop" resizable>
            <template slot-scope="{row}">
              <div>{{ row.productionworkshop || '-' }}</div>
            </template>
          </el-table-column>
        </el-table>
        <div style="width:100%;padding-top: 10px;display: flex;justify-content: flex-end;" v-if="tableData.length > 0">
          <el-pagination :total="total" :small="true" :current-page="queryVo.currentPage"
            @size-change="(e) => handlePageSizehome(e)" :page-size="queryVo.pageSize"
            @current-change="(e) => currentnumber(e)" layout="total,sizes,prev, pager, next" background></el-pagination>
        </div>
        <br>
      </div>
    </div>
    <!-- 弹窗组件 -->
    <add-modal v-show="addShow" :visible.sync="addShow"></add-modal>
    <tubei-zing v-show="tubeiZingShow" ref="tubeizing" :visible.sync="tubeiZingShow" :selectdata="selectList"
      @selectclick="selectDataclick11"></tubei-zing>
    <tubeizingDateclick v-show="tubeizingDateclickShow" ref="zingdetail" @updatevisible1="updatevisible1" :visible1.sync="tubeizingDateclickShow"
      @tubeizing-dateclick-showclick="tubeizingDateclickShowclick"></tubeizingDateclick>
    <add-modal v-show="addShow" :visible.sync="addShow"></add-modal>
    <!-- 101原材料导入弹窗 -->
    <vuemodal ref="vuemodal" modal_width="90%" @save="cancellation_save" @cancellation="cancellation_close"
      save_title="确 定" :modal_title="modal_title">
      <div class="vuemodal_view">
        <div class="flex" style="align-items: center;">材质规格：
          <el-select v-model="Materialspecifications_value" filterable style="width: 350px" multiple
            @change="get_Material_layoutView()" clearable size="mini" placeholder="材质规格">
            <el-option v-for="item in MaterialspecificationsData" :key="item.value" :label="item.materialSpecifications"
              :value="item.materialSpecifications">
            </el-option>
          </el-select>
        </div>
        <div class="flex">
          <el-button v-if="vuemodalDatatype == 0" class="btn  " @click="vuemodal_click(0)">导入</el-button>
          <div v-if="vuemodalDatatype == 1" style='padding-right: 10px'>
            <el-button class="btn" :disabled="selectList.length != 1 && vuemodalDatatype == 1"
              @click="vuemodal_click(4)">排料撤销</el-button>
          </div>
          <el-button class="btn" :disabled="selectList.length != 1" @click="vuemodal_click(2)">查看</el-button>
          <el-button class="btn" :disabled="selectList.length == 0" @click="vuemodal_click(3)">删除</el-button>
        </div>
      </div>
      <div v-if="vuemodalDatatype == 0">
        <VTable :isBorder="true"  isType="selection" :loading="loading" :columns="columns"
          height="66vh" :table-data="vuemodalData" :isPagination="isPagination" @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber" @selection-change="handleSelectionChange">
        </VTable>
      </div>
      <div v-else>
        <VTable :isBorder="true" isType="selection" :loading="loading" :columns="columns1"
          height="66vh" :table-data="vuemodalData" :isPagination="isPagination" @handlePageSize="handlePageSize"
          @handlePageNumber="handlePageNumber" @selection-change="handleSelectionChange">
          <template slot="momdischargestatus" slot-scope="{ row }">
            <span v-if="row.momdischargestatus == 0">是</span>
            <span v-else-if="row.momdischargestatus == 1">否</span>
            <span type="success" v-else size="small" effect="dark">未排料</span>
          </template>
        </VTable>
      </div>
    </vuemodal>
    <!-- 落料单导入 -->
    <el-dialog title="落料单导入" :visible.sync="Blankinglistshow" :show-close="false" width="35%"
      :close-on-click-modal="false" :before-close="Blankinglistshow_close" center>
      <div class="modal_view">
        <div>工号:{{ selectDataform.momjobnumber }}</div>
        <div>部件图号:{{ selectDataform.mompartsdrawingnumber }}</div>
        <div style="width: 100%;padding-top: 10px;">
          <div style="display: flex;align-items: center;margin: auto;">
            <!-- <el-upload action :limit="1" :disabled="disabled" :http-request="BlankingExcel"
              :file-list="BlankingExcelfileList" :on-remove="handleRemove" ref="BlankingExceupload"
              >
              <el-button class="btn  " :disabled="disabled">选择文件</el-button>
              <div slot="tip" class="el-upload__tip">只能上传xlsx,xls格式的文件</div>
            </el-upload> -->
            <el-upload class="upload-demo" drag action :limit="1" :disabled="disabled" :http-request="BlankingExcel"
              :file-list="BlankingExcelfileList" :on-remove="handleRemove" ref="BlankingExceupload"
              :show-file-list="false">
              <i class="el-icon-upload"></i>
              <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
              <div class="el-upload__tip" slot="tip">只能上传xlsx,xls格式的文件</div>
            </el-upload>

          </div>
        </div>



        <div style="position: absolute;top: 20px;left: 20px;">
          <el-button class="btn  " style="cursor: pointer;height: 27px;" :disabled="disabled"
            @click="Blankingdownload(1)">下载模版</el-button>
        </div>
        <div style="width: 50%;">{{ filename }}</div>
      </div>
      <!-- 版本提示 -->
      <div style="color: red;font-weight: 500;width:100%">
        <div>当前落料单版本为24.8.21</div>
        <div>更新内容为:</div>
        <div style="padding-left: 20px">
          <div>1.自动焊模板取消 '小屏形式' 的填写</div>
        </div>
      </div>
      <span slot="footer">
        <el-button type="primary" size="small" :disabled="disabled" @click="Blankinglistshow_close">取 消</el-button>
        <el-button type="primary" :disabled="disabled" size="small" @click="Blankinglistshow_save">确 定</el-button>
      </span>
    </el-dialog>
    <el-dialog title="温馨提示" :visible.sync="Importinfo" width="60%" top="4vh" :close-on-click-modal="false"
      :before-close="Blankinglistshow_close" center>
      <div class="modal_view">
        <div>工号:{{ selectDataform.momjobnumber }}</div>
        <div>部件图号:{{ selectDataform.mompartsdrawingnumber }}</div>
        <div style="width: 100%;padding-top: 10px;height: 60vh;overflow: auto;">
          {{ datainfo }}，是否继续导入？
        </div>
      </div>
      <span slot="footer">
        <el-button type="primary" size="small" @click="Importinfoclick">取消导入</el-button>
        <el-button type="primary" size="small" @click="uploadfile">继续导入</el-button>
      </span>
    </el-dialog>
    <!-- 原材料导入弹窗  -->
    <el-dialog title="原材料导入弹窗" :visible.sync="rawmaterialshow" width="80%" top="4vh" :close-on-click-modal="false"
      :before-close="rawmaterialshow_close" center>
      <div>
        <div style="position: absolute;top: 22px;left: 27px;">
          <el-button class="btn  " style="cursor: pointer;height: 27px;" :disabled="disabled"
            @click="Blankingdownload(2)">下载模版</el-button>
        </div>
        <div class="bujian_header " style="border-top: none;padding-top: 0;justify-content: space-between;">
          <div class="flex" style="align-items: center;">
            <div>
              <span>工号：</span>
              <span v-for="(item, index) in selectData2" :key="index">{{ item.momjobnumber }}<span
                  v-if="index != selectData2.length - 1">、</span></span>
            </div>
            <div style="padding-left: 20px;">
              <span>部件图号：</span>
              <span v-for="(item, index) in selectData2" :key="index">{{ item.mompartsdrawingnumber }}
                <span v-if="index != selectData2.length - 1">、</span></span>
            </div>
          </div>
          <el-upload class="upload-demo" drag action :limit="1" ref="rawmateriauploadref"
            :http-request="rawmaterialExcel" :file-list="rawmaterialfileList" :show-file-list="false">
            <i class="el-icon-upload"></i>
            <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
            <div class="el-upload__tip" slot="tip">只能上传xlsx,xls格式的文件</div>
          </el-upload>

        </div>
        <!-- 表格主体 -->
        <div>
          <el-table :data="rawmaterialdata" :border="true" height="37vh" v-loading="loading" ref="multipleTableDevice"
            header-row-class-name="table-title" stripe @row-click="handleRowClick_rawmaterial"
            @selection-change="(e) => handleSelectionChange_rawmaterial(e)">
            <el-table-column align="center" type="selection" width="50"></el-table-column>
            <el-table-column align="center" type="index" width="55" label="序号"></el-table-column>
            <el-table-column align="center" label="材质" width="130" prop="mommaterial" resizable></el-table-column>
            <el-table-column align="center" label="原材料导入" prop="momrawbatch" width="120" resizable>
              <template slot-scope="{row}">
                <span v-if="!row.momrawbatch">未导入</span>
                <span v-else>已导入</span>
              </template>
            </el-table-column>
            <el-table-column align="center" label="外径" prop="momdiameter" resizable></el-table-column>
            <el-table-column align="center" label="壁厚" prop="momwallthickness" resizable></el-table-column>
            <el-table-column align="center" label="部件名称" prop="partdrawingname" resizable></el-table-column>
            <el-table-column align="center" label="物料类别" prop="mommaterialclasses" resizable></el-table-column>
            <el-table-column align="center" width="80px" label="操作">
              <template slot-scope="{row}">
                <el-button size="mini" :disabled="disabled" @click.stop="Deleterawmaterials(row)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
          <br />
        </div>
      </div>
      <span slot="footer">
        <el-button type="primary" size="small" :disabled="disabled" @click="rawmaterialshow_close">取 消</el-button>
        <el-button type="primary" :disabled="disabled" size="small" @click="rawmaterialshow_save(1)">确 定</el-button>
      </span>
    </el-dialog>
    <!-- 排料材质选择弹窗  -->
    <el-dialog title="排料材质选择弹窗" :visible.sync="Materialofdischargeshow" width="80%" top="4vh"
      :close-on-click-modal="false" :before-close="rawmaterialshow_close" center>
      <div>
        <div class="bujian_header" style="border-top: none;padding-top: 0;">
          <div>
            <span>工号：</span>
            <span v-for="(item, index) in selectData2" :key="index">{{ item.momjobnumber }}<span
                v-if="index != selectData2.length - 1">、</span></span>
          </div>
          <div>
            <span>部件图号：</span>
            <span v-for="(item, index) in selectData2" :key="index">{{ item.mompartsdrawingnumber }}
              <span v-if="index != selectData2.length - 1">、</span></span>
          </div>
        </div>
        <!-- 表格主体 -->
        <div>
          <VTable :isBorder="true" isType="selection" ref="mater" :loading="loading" :columns="rawmaterialdata_columns"
            height="59vh" :table-data="rawmaterialdata" @selection-change="handleSelectionChange_mater">
          </VTable>
        </div>
      </div>
      <span slot="footer">
        <el-button type="primary" size="small" :disabled="disabled" @click="rawmaterialshow_close">取 消</el-button>
        <el-button type="primary" :disabled="loading" size="small" @click="rawmaterialshow_save(2)">确 定</el-button>
      </span>
    </el-dialog>
    <!-- 排料预览弹窗 -->
    <el-dialog title="排料预览" top="4vh" :visible.sync="modal_show" width="85%" :before-close="cancellation"
      :close-on-click-modal="false" :show-close="true" right>
      <div class="modal_view" style="padding: 10px 0;justify-content: space-between;">
        <div style="width: 70%;">
          材料利用率:{{ momresultrate || '0' }}%，
          实际使用长度：{{ momactuallength || '0' }}，
          定额长度：{{ momquotalength || '0' }}，
          定额量：{{ momquotaqty || '0' }}
        </div>
        <!-- <el-button class="btn"  @click="printTable" :disabled="disabled">打印</el-button> -->
        <el-button class="btn" @click="exportExcel" :disabled="disabled">导出排料结果</el-button>
      </div>
      <el-tabs type="border-card">
        <el-tab-pane label="切法">
          <div v-loading="loadings" element-loading-text="加载中...">
            <div id="out-table1">
              <el-table :header-cell-style="tableHeaderColor" :data="Discharge_results_data" border height="55vh"
                :cell-style="{ padding: '6px 0', 'font-size': '13px' }">
                <el-table-column type="index" align="center" label="序号" width="50">
                </el-table-column>
                <el-table-column prop="momjobnumber" align="center" label="工号" width="100">
                </el-table-column>
                <el-table-column prop="momcomponentdrawingno" align="center" label="部件图号" width="110">
                </el-table-column>
                <!-- <el-table-column prop="momactuallength" align="center" label="实际使用长度" width="110">
              </el-table-column>
              <el-table-column prop="momquotalength" align="center" label="定额长度" width="80">
              </el-table-column>
              <el-table-column prop="momquotaqty" align="center" label="定额量" width="80">
              </el-table-column>
              <el-table-column prop="momresultrate" align="center" label="原材料利用率" width="110">
                <template slot-scope="{row}">
                  {{ row.momresultrate||'0' }}%
                </template>
              </el-table-column> -->
                <el-table-column prop="momblademargin" align="center" label="刀口余量" width="80">
                </el-table-column>
                <el-table-column prop="momstocklength" align="center" label="余料" width="80">
                </el-table-column>
                <el-table-column prop="mommaterialquality" align="center" label="材质" width="120">
                </el-table-column>
                <el-table-column prop="momspecifications" align="center" label="规格">
                </el-table-column>
                <el-table-column prop="momlength" align="center" label="长度">
                </el-table-column>
                <el-table-column prop="momnumber" align="center" label="数量">
                </el-table-column>
                <el-table-column align="center" v-for="(val, k) in Discharge_format" width="70" :key="k" :prop="k"
                  :label="k">
                </el-table-column>
              </el-table>
            </div>
          </div>
        </el-tab-pane>
        <el-tab-pane label="落料单">
          <el-table :data="blankingList" id="out-table2" border height="55vh" :header-cell-style="tableHeaderColor"
            :cell-style="{ padding: '6px 0', 'font-size': '13px' }">
            <el-table-column align="center" type="index" label="序号" width="50">
            </el-table-column>
            <el-table-column align="center" prop="momjobnumber" label="工号">
            </el-table-column>
            <el-table-column align="center" width="110" prop="momcomponentdrawingno" label="部件图号">
            </el-table-column>
            <el-table-column align="center" width="110" prop="mompartsdrawingnumber" label="零件图号">
            </el-table-column>
            <el-table-column align="center" prop="momspecifications" label="规格">
            </el-table-column>
            <el-table-column align="center" width="160" prop="mommaterialquality" label="材质">
            </el-table-column>
            <el-table-column align="center" prop="momdemandquantity" label="数量">
            </el-table-column>
            <el-table-column align="center" prop="mommaterialclasses" label="零件类别">
            </el-table-column>
            <el-table-column align="center" prop="momdevelopedlength" label="展开长度">
            </el-table-column>
            <el-table-column align="center" prop="mombendradius" label="弯管半径">
            </el-table-column>
            <el-table-column align="center" prop="mombendnumber" label="弯管数量">
            </el-table-column>
            <el-table-column align="center" prop="momblankinglength" label="落料长度">
            </el-table-column>
          </el-table>
        </el-tab-pane>
      </el-tabs>
      <span slot="footer" class="dialog-footer">
        <el-button type="primary" size="mini" @click="cancellation">取 消</el-button>
        <el-button type="primary" size="mini" @click="saveclick">确 定</el-button>
      </span>
    </el-dialog>
    <!-- 101 导入原材料数据弹窗 -->
    <el-dialog title="原材料信息确认-弹窗" :visible.sync="import_popup" width="80%" center :close-on-click-modal="false"
      :show-close="false" top="4vh">
      <el-form label-width="100px" class="fx fx-warp">
        <div class="searchFrom_header" style="margin: 0;">
          <div class="flex" style="font-size: 14px;">
            <div>
              <span>工号：</span>
              <span v-for="(item, index) in momjobnumbers" :key="index">{{ item }}<span
                  v-if="index != momjobnumbers.length - 1">,</span></span>
            </div>
            <div>
              <span>部件图号：</span>
              <span v-for="(item, index) in mompartsdrawingnumbers" :key="index">{{ item }}
                <span v-if="index != mompartsdrawingnumbers.length - 1">,</span></span>
            </div>
          </div>
          <div>
            <el-form-item>
              <div class="flex" style="align-items: center; justify-content: space-between;">
                <div style="margin: 0 10px">
                  <el-upload action :limit="1" :show-file-list="false" :http-request="getExcelyuancail"
                    :file-list="fileListyuancail">
                    <el-button class="btn  " size="small">点击上传</el-button>
                  </el-upload>
                </div>
                <el-button class="btn  " @click="download">模板下载</el-button>
              </div>
            </el-form-item>
          </div>
        </div>
      </el-form>
      <el-tabs v-model="activeName" type="card">
        <el-tab-pane v-for="(item, index) in eltabList" :key="index" :label="item.lable" :name="item.name">
          <div v-if="activeName == 1" v-loading="loading" element-loading-text="加载中..." style="padding-bottom: 20px">
            <el-table :data="import_Data" height="330px" :border="true" ref="IMPORT" header-row-class-name="table-title"
              stripe @row-click="handleRowClick_import" @selection-change="(e) => handleSelectionChange_import(e)">
              <el-table-column type="selection" align="center" width="45"></el-table-column>
              <el-table-column type="index" width="55" align="center" label="序号"></el-table-column>
              <el-table-column label="材质" align="center" prop="MomMaterialQuality" resizable></el-table-column>
              <el-table-column label="外径" align="center" prop="MomOutsideDiameter" resizable></el-table-column>
              <el-table-column label="壁厚" align="center" prop="MomWallThickness" resizable></el-table-column>
              <el-table-column label="长度" align="center" prop="MomLength" resizable></el-table-column>
              <el-table-column label="数量" align="center" prop="MomRootNumber" resizable></el-table-column>
              <el-table-column label="是否必用" align="center" prop="MomIsUse" resizable>
                <template slot-scope="scope">
                  <el-select v-model="scope.row.MomIsUse" placeholder="请选择">
                    <el-option v-for="item in isoptions" :key="item.value" :label="item.label" :value="item.value">
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column label="是否接长" align="center" prop="momisextended" resizable>
                <template slot-scope="scope">
                  <el-select v-model="scope.row.momisextended" placeholder="请选择">
                    <el-option v-for="item in isoptions" :key="item.value" :label="item.label" :value="item.value">
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column label="真实材质" align="center" prop="momRealMaterialQuality" resizable></el-table-column>
              <el-table-column label="真实规格" align="center" prop="momRealSpecifications" resizable></el-table-column>
            </el-table>
            <br />
          </div>
        </el-tab-pane>
      </el-tabs>

      <span slot="footer" class="dialog-footer">
        <el-button :disabled="disabled" @click="selectYCLDataclick_close">取 消</el-button>
        <el-button :disabled="disabled" type="primary" @click="selectYCLDataclick">确 定</el-button>
      </span>
    </el-dialog>
    <!-- 101原材料查看 -->
    <el-dialog title="原材料查看" :visible.sync="yuancail_popup" width="75%" center :close-on-click-modal="false"
      :show-close="false" top="4vh">
      <div class="searchFrom_header" style="border-bottom:none;margin-top: 0;" v-if="selectList.length > 0">
        <div class="flex" style="font-size: 14px;">
          <div>
            <span>工号：{{ selectList[0].momjobnumber }}</span>
          </div>
          <div>
            <span>部件图号：{{ selectList[0].momcomponentdrawingno }}</span>
          </div>
        </div>
      </div>
      <VTable :isBorder="true" :loading="loading" :columns="yuancail_data_columns" height="420px"
        :table-data="yuancail_data">
      </VTable>
      <span slot="footer" class="dialog-footer">
        <el-button :disabled="disabled" @click="yuancail_close">取 消</el-button>
        <el-button :disabled="disabled" type="primary" @click="yuancail_close">确 定</el-button>
      </span>
    </el-dialog>
    <!-- 弯管数据弹窗 -->
    <el-dialog title="弯管数据" :visible.sync="Benddata" width="94%" center :close-on-click-modal="false"
      :show-close="false" top="4vh">
      <div class="searchFrom_header" style="position: absolute;top: 0px;left: 10px;">
        <el-button :disabled="loading" type="primary" @click="Benddata_add">新增行</el-button>
      </div>
      <VTable :isBorder="true" :loading="loading" :columns="Benddata_columns" :height="tableHeight" :table-data="Benddata_data">
        <template slot="mombendnumber" slot-scope="{ row }">
          <el-input style="width: 100%;" v-model="row.mombendnumber" clearable placeholder="弯数" size="mini"></el-input>
        </template>
        <template slot="momstraightlength" slot-scope="{ row }">
          <el-input style="width: 100%;" v-model="row.momstraightlength" clearable placeholder="直管段"
            size="mini"></el-input>
        </template>
        <template slot="momcorner" slot-scope="{ row }">
          <el-input style="width: 100%;" v-model="row.momcorner" clearable placeholder="转角" size="mini"></el-input>
        </template>
        <template slot="momcurvedangle" slot-scope="{ row }">
          <el-input style="width: 100%;" v-model="row.momcurvedangle" clearable placeholder="曲角" size="mini"></el-input>
        </template>
        <template slot="momclr" slot-scope="{ row }">
          <el-input style="width: 100%;" v-model="row.momclr" clearable placeholder="弯曲半径" size="mini"></el-input>
        </template>
        <template slot="mompipelength" slot-scope="{ row }">
          <el-input style="width: 100%;" v-model="row.mompipelength" clearable placeholder="管长" size="mini"></el-input>
        </template>
        <template slot="momouterdiameter" slot-scope="{ row }">
          <el-input style="width: 100%;" v-model="row.momouterdiameter" clearable placeholder="管外径"
            size="mini"></el-input>
        </template>
        <template slot="momtaillength" slot-scope="{ row }">
          <el-input style="width: 100%;" v-model="row.momtaillength" clearable placeholder="尾料长" size="mini"></el-input>
        </template>
        <template slot="mompipematerial" slot-scope="{ row }">
          <el-input style="width: 100%;" v-model="row.mompipematerial" clearable placeholder="管材质"
            size="mini"></el-input>
        </template>
        <template slot="momwallthickness" slot-scope="{ row }">
          <el-input style="width: 100%;" v-model="row.momwallthickness" clearable placeholder="壁厚"
            size="mini"></el-input>
        </template>
        <template slot="momcompdrawingno" slot-scope="{ row }">
          <el-input style="width: 100%;" v-model="row.momcompdrawingno" clearable placeholder="零件图号"
            size="mini"></el-input>
        </template>
        <template slot="action" slot-scope="scope">
          <el-button type="danger" style="background-color: red;border: 1px solid red;"
            @click="Benddata_del(scope)">删除</el-button>
        </template>
      </VTable>
      <span slot="footer" class="dialog-footer">
        <el-button :disabled="loading" @click="Benddata_close">取 消</el-button>
        <el-button :disabled="loading" type="primary" @click="Benddata_submit">确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>
<script>
import * as XLSX from 'xlsx';
import { read, utils } from 'xlsx';
import FileSaver from 'file-saver';
import vuemodal from '@/components/modal/modal.vue';
import VTable from "@/components/Table_Component/Table_Component.vue";
import Simplifiedbody from '@/components/Simplifiedbody/Simplifiedbody.vue'
import printJS from 'print-js'
import util from "@/utils/utils"
export default {
  name: 'HomeView',
  components: {
    vuemodal, VTable, Simplifiedbody,
    tubeiZing: () => import('@/views/tubei/tubeiZing.vue'),
    tubeizingDateclick: () => import('@/views/tubei/tubeizingDateclick.vue'),
    AddModal: () => import('/addModal1.vue')
  },
  data() {
    return {
      monthArr: [],
      datainfo: {},   //落料单导入返回的msg
      formData: '',
      Importinfo: false,
      Simplifiedbodyshow: false,

      Benddata: false,   //弯管数据弹窗
      Benddata_data: [],
      Benddata_columns: [
        {
          label: "弯数",
          prop: "mombendnumber",
          align: "center",
          slot: 'mombendnumber'
        },
        {
          label: "直管段(Y)",
          align: "center",
          prop: "momstraightlength",
          slot: 'momstraightlength'
        },
        {
          label: "转角(B)",
          prop: "momcorner",
          align: "center",
          slot: 'momcorner'
        },
        {
          label: "曲角(C)",
          prop: "momcurvedangle",
          align: "center",
          slot: 'momcurvedangle'
        },
        {
          label: "CLR(弯曲半径)",
          prop: "momclr",
          align: "center",
          slot: 'momclr'
        },
        {
          label: "管长",
          prop: "mompipelength",
          align: "center",
          slot: 'mompipelength'
        },
        {
          label: "管外径",
          prop: "momouterdiameter",
          align: "center",
          slot: 'momouterdiameter'
        },
        {
          label: "尾料长",
          prop: "momtaillength",
          align: "center",
          slot: 'momtaillength'
        },
        {
          label: "管材质",
          prop: "mompipematerial",
          align: "center",
          slot: 'mompipematerial'
        },
        {
          label: "壁厚",
          prop: "momwallthickness",
          align: "center",
          slot: 'momwallthickness'
        },
        {
          label: "零件图号",
          prop: "momcompdrawingno",
          width: '160',
          align: "center",
          slot: 'momcompdrawingno'
        },
        {
          label: "操作",
          width: '80',
          align: "center",
          slot: 'action'
        },
      ],

      showAll: true,   //收起/展开图标
      margintop: '20',
      workshopshow: false,   //选择车间是否打开
      Materialofdischargeshow: false,   //排料材质选择
      rawmaterialidsdisabled: true,
      momrawbatch: '',   //批次号
      Blankinglistshow: false,   //落料单导入弹窗
      BlankingExcelfileList: [],   //落料单导入的数据
      Blankingfile: '',   //上传的文件数据  
      filename: '',
      rawmaterialshow: false,   //原材料导入弹窗
      rawmaterialids: [],   //原材料导入弹窗列表选中的数据
      rawmaterialdata: [],   //原材料导入弹窗数据
      rawmaterialfileList: [],   //原材料上传文件数据
      Materialcategory: [],
      Materialspecifications: [],
      optionMater: [
        {
          value: "长管接头",
          label: "长管接头",
        },
        {
          value: "短管接头",
          label: "短管接头",
        },
        {
          value: "大管接头",
          label: "大管接头",
        },
      ],
      disabled: false,   //按钮禁用
      momresultrate: '',  //利用率
      momactuallength: '',  //实际使用长度 
      momquotalength: '',   //定额长度
      momquotaqty: '',    //定额量


      loadings: false,
      Discharge_results_data: [], //排料结果 切法数据 
      Discharge_format: {},
      blankingList: [],   //落料单
      blankingimportStatusoption: [
        {
          value: '0',
          label: '否'
        },
        {
          value: '1',
          label: '是'
        }],
      materialimportStatusoption: [
        {
          value: '0',
          label: '未导入'
        },
        {
          value: '1',
          label: '部分导入'
        }, {
          value: '2',
          label: '已导入'
        }],
      option: [{
        value: '0',
        label: '未排料'
      },
      {
        value: '2',
        label: '已排料'
      },
      {
        value: '1',
        label: '部分排料'
      }],
      modal_show: false,
      option1: [{
        value: '1',
        label: '已齐套'
      },
      {
        value: '0',
        label: '未齐套'
      }],
      fileList: [],
      addShow: false,
      tubeiZingShow: false,
      tubeizingDateclickShow: false,
      PreviewShow: false,
      selectID: '',
      loading: false,
      addShow: false,
      total: 0,   //分页总数
      queryVo: {
        currentPage: 1,
        pageSize: 20,
        momJobNumber: '',
        momYear: '',
        momMonth: [],
        momPartsDrawingNumber: '',
        momfullset: [],
        dischargeStatus: [],
        blankingimportStatus: [],  //落料单导入
        materialimportStatus: []   //原材料导入
      },
      tableData: [],
      selectData: [],
      selectDataform: {},
      maxrate: '',
      momrawbatchid: '',
      selectData2: [],   //原材料导入防止刷新的数据
      materialcategoryids: [],  //排料材质选中的数据
      // 101原材料导入弹窗数据
      yuancail_data: [],     //原材料查看数据
      yuancail_popup: false,  //原材料查看弹窗
      modal_title: '',
      isoptions: [
        {
          value: "否",
          label: "否",
        },
        {
          value: "是",
          label: "是",
        },
      ],
      import_Data: [],
      momjobnumbers: [],    //工号数组
      mompartsdrawingnumbers: [],   //部件图号 数组
      import_select_Data: [],   //原材料导入已解析完的数据  选中数据
      eltabList: [ //tab切换的数组
        { lable: "手动导入", name: "1" },
        { lable: "一级库库存", name: "2" },
        { lable: "二级库库存", name: "3" },
      ],
      activeName: "1",
      fileListyuancail: [],   //上传文件数据
      import_popup: false,
      vuemodalData: [],
      vuemodalDatatype: 0,   //0导入  1查看
      MaterialspecificationsData: [],   //材质规格选择数据
      Materialspecifications_value: [],   //选择的材质规格数据
      isPagination: {
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      selectList: [],   //原材料弹窗选择的数据
      columns: [
        {
          label: "工号",
          prop: "momjobnumber",
          align: "center",
          width: "160px",
        },
        {
          label: "部件图号",
          align: "center",
          prop: "momcomponentdrawingno",
          width: "170px",
        },
        {
          label: "材质",
          width: "130px",
          prop: "mommaterialquality",
          align: "center",
        },
        {
          label: "规格",
          prop: "momspecifications",
          align: "center",
          width: "110px",
        },
        {
          label: "原材料导入日期",
          prop: "momimporttime",
          width: "160px",
          align: "center",
        },
        {
          label: "导入人员",
          prop: "momimportworker",
          width: "100px",
          align: "center",
        },
        {
          label: "排料日期",
          prop: "momdischargetime",
          width: "160px",
          align: "center",
        },
        {
          label: "排料人员",
          prop: "momdischargeworker",
          width: "120px",
          align: "center",
        },
        {
          label: "定额重量",
          prop: "momratedweight",
          width: "120px",
          align: "center",
        },
        {
          label: "定额长度",
          prop: "momratedlength",
          width: "120px",
          align: "center",
        },
        {
          label: "导入重量",
          prop: "momimportweight",
          width: "120px",
          align: "center",
        },
        {
          label: "导入米数",
          prop: "momimportmeters",
          width: "120px",
          align: "center",
        },

      ],
      tableHeight:'',
      columns1: [
        {
          label: "工号",
          prop: "momjobnumber",
          align: "center",
          width: "160px",
        },
        {
          label: "部件图号",
          align: "center",
          prop: "momcomponentdrawingno",
          width: "160px",
        },
        {
          label: "材质",
          width: "130px",
          prop: "mommaterialquality",
          align: "center",
        },
        {
          label: "规格",
          prop: "momspecifications",
          align: "center",
          width: "110px",
        },
        {
          label: "原材料导入日期",
          prop: "momimporttime",
          width: "160px",
          align: "center",
        },
        {
          label: "导入人员",
          prop: "momimportworker",
          width: "120px",
          align: "center",
        },
        {
          label: "排料日期",
          prop: "momdischargetime",
          width: "160px",
          align: "center",
        },
        {
          label: "排料人员",
          prop: "momdischargeworker",
          width: "120px",
          align: "center",
        },
        {
          label: "定额重量",
          prop: "momratedweight",
          width: "120px",
          align: "center",
        },
        {
          label: "定额长度",
          prop: "momratedlength",
          width: "120px",
          align: "center",
        },
        {
          label: "导入重量",
          prop: "momimportweight",
          width: "120px",
          align: "center",
        },
        {
          label: "导入米数",
          prop: "momimportmeters",
          width: "120px",
          align: "center",
        },
        {
          label: "自动排料",
          slot: "momdischargestatus",
          width: "120px",
          fixed: 'right',
          align: "center",
        },
      ],
      // 材质选择列表表头
      rawmaterialdata_columns: [
        {
          label: "材质",
          prop: "mommaterial",
          align: "center",
        },
        {
          label: "外径",
          align: "center",
          prop: "momdiameter",
        },
        {
          label: "壁厚",
          prop: "momwallthickness",
          align: "center",
        },
        {
          label: "部件名称",
          prop: "partdrawingname",
          align: "center",
        },
        {
          label: "物料类别",
          prop: "mommaterialclasses",
          align: "center",
        },
      ],
      // 101原材料查看弹窗数据
      yuancail_data_columns: [
        {
          label: "材质",
          prop: "mommaterialquality",
          align: "center",
        },
        {
          label: "外径",
          align: "center",
          prop: "momoutsidediameter",
        },
        {
          label: "壁厚",
          prop: "momwallthickness",
          align: "center",
        },
        {
          label: "长度",
          prop: "momlength",
          align: "center",
        },
        {
          label: "数量",
          prop: "momrootnumber",
          align: "center",
        },
        {
          label: "是否必用",
          prop: "momisuse",
          align: "center",
        },
        {
          label: "是否接长",
          prop: "momisextended",
          align: "center",
        },
      ],
    }
  },
  computed: {

  },
  mounted() {
      // 监听浏览器窗口变化，动态计算表格高度，
      window.onresize = () => {
        return (() => {
          this.tableHeight = window.innerHeight - 210+'px'
        })()
      }
    },
  created() {
     this.tableHeight = window.innerHeight - 210+'px'
    if (this.getRequest().WEB_FORM_ROUTE_PARAMS) {
      let datas = JSON.parse(this.getRequest().WEB_FORM_ROUTE_PARAMS)
      this.queryVo.momJobNumber = datas.jobNumebr
      this.queryVo.momPartsDrawingNumber = datas.partsDrawingNumber
    }
    this.get_month()
    this.loadData();
  },
  methods: {
  //  生产订单选择弹窗取消
  updatevisible1(val) {
    this.$refs.tubeizing.get_yuancailiao_data()
  },
    
    // 主列表分页条数
    handlePageSizehome(e) {
      this.queryVo.pageSize = e
      this.loadData()
    },
    exportlist() {
      this.$Loading.service();
      var sheet1 = XLSX.utils.table_to_sheet(document.querySelector("#tabledata1"))
      var wb = XLSX.utils.book_new()
      XLSX.utils.book_append_sheet(wb, sheet1, "排料计划")
      var wbout = XLSX.write(wb, {
        bookType: "xlsx",
        bookSST: true,
        type: "array"
      });
      setTimeout(() => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
      }, 1500);
      try {
        FileSaver.saveAs(new Blob([wbout], { type: "application/octet-stream" }), "排料计划.xlsx");
        this.$message.success({ title: '成功', message: '排料计划导出成功！' })
      } catch (e) {
        this.$message.error({ title: '失败', message: '排料计划导出失败！' })
      }
    },
    // 导出列表数据
    tableData_exportExcel() {
      if (this.tableData.length == 0) {
        this.$message.error({ title: '温馨提示', message: '暂无可导出数据！' }); return
      }
      if (this.tableData.length < this.total) {
        this.$confirm('当前数据存在多页，导出可能不完整。是否继续?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.exportlist()
        }).catch(() => { });
      } else {
        this.exportlist()
      }

    },
     formatMonth(num) {
      // 先转数字再补零，兼容字符串/数字类型的输入
      return Number(num).toString().padStart(2, '0');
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
      this.queryVo.partOrderPlanId_momPlanMonthly = [this.formatMonth(currentMonth)];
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
          id: this.formatMonth(item),
          month: item + "月",
        });
      });
      this.monthArr = monthArr;
    },
    // 打印
    printTable() {
      const table = document.getElementById('out-table1'); // 获取需要打印的元素
      printJS({
        printable: table, // 打印的元素
        type: 'html', // 打印的元素类型
        header: '切法打印', // 打印的标题
        // css: '', // 打印时引用的CSS文件
        // gridHeaderStyle: 'color: black;  border: 2px solid #3971A5;',
        gridStyle: 'border: 1px solid #3971A5;',
        // style: 'print { .url-container {  display: none;  } .navbar, .footer, .no-print {  display: none;  }',
        style: 'table tr td,th { border-collapse: collapse;padding:15px 0;border:1px #000 solid;text-align:center;}' // 表格样式

      })
    },
    guid() {
      return 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, function (c) {
        var r = Math.random() * 16 | 0,
          v = c == 'x' ? r : (r & 0x3 | 0x8);
        return v.toString(16);
      });
    },
    // 弯管数据删除
    Benddata_del(scope) {
      this.Benddata_data.forEach((item, index) => {
        if (scope.row.uuid == item.uuid) {
          this.Benddata_data.splice(index, 1)
        }
      })
    },
    // 弯管数据新增行
    Benddata_add() {
      for (let index = 0; index < this.Benddata_data.length; index++) {
        if (!this.Benddata_data[index].mombendnumber) {
          this.$message.error({ title: '错误', message: '请输入弯数' }); return
        }
        if (!this.Benddata_data[index].momstraightlength) {
          this.$message.error({ title: '错误', message: '请输入直管段' }); return
        }
        if (!this.Benddata_data[index].momcorner) {
          this.$message.error({ title: '错误', message: '请输入转角' }); return
        }
        if (!this.Benddata_data[index].momcurvedangle) {
          this.$message.error({ title: '错误', message: '请输入曲角' }); return
        }
        if (!this.Benddata_data[index].momclr) {
          this.$message.error({ title: '错误', message: '请输入弯曲半径' }); return
        }
        if (!this.Benddata_data[index].mompipelength) {
          this.$message.error({ title: '错误', message: '请输入管长' }); return
        }
        if (!this.Benddata_data[index].momouterdiameter) {
          this.$message.error({ title: '错误', message: '请输入管外径' }); return
        }
        if (!this.Benddata_data[index].momtaillength) {
          this.$message.error({ title: '错误', message: '请输入尾料长' }); return
        }
        if (!this.Benddata_data[index].mompipematerial) {
          this.$message.error({ title: '错误', message: '请输入管材质' }); return
        }
        if (!this.Benddata_data[index].momwallthickness) {
          this.$message.error({ title: '错误', message: '请输入管壁厚' }); return
        }
        if (!this.Benddata_data[index].momcompdrawingno) {
          this.$message.error({ title: '错误', message: '请输入管零件图号' }); return
        }
      }
      let data = {
        mombendnumber: '',
        momstraightlength: '',
        momcorner: '',
        momcurvedangle: '',
        momclr: '',
        mompipelength: '',
        momouterdiameter: '',
        MomTailLength: '',
        mompipematerial: '',
        momwallthickness: '',
        momcompdrawingno: '',
        uuid: this.guid()
      }
      // this.Benddata_data.unshift(data)   //push到数组前面
      this.Benddata_data.push(data)
    },
    // 弯管数据保存
    Benddata_submit() {
      if (this.Benddata_data.length == 0) {
        this.$message.error({ title: '错误', message: '暂无可提交的数据' }); return
      }
      for (let index = 0; index < this.Benddata_data.length; index++) {
        if (!this.Benddata_data[index].mombendnumber) {
          this.$message.error({ title: '错误', message: '请输入弯数' }); return
        }
        if (!this.Benddata_data[index].momstraightlength) {
          this.$message.error({ title: '错误', message: '请输入直管段' }); return
        }
        if (!this.Benddata_data[index].momcorner) {
          this.$message.error({ title: '错误', message: '请输入转角' }); return
        }
        if (!this.Benddata_data[index].momcurvedangle) {
          this.$message.error({ title: '错误', message: '请输入曲角' }); return
        }
        if (!this.Benddata_data[index].momclr) {
          this.$message.error({ title: '错误', message: '请输入弯曲半径' }); return
        }
        if (!this.Benddata_data[index].mompipelength) {
          this.$message.error({ title: '错误', message: '请输入管长' }); return
        }
        if (!this.Benddata_data[index].momouterdiameter) {
          this.$message.error({ title: '错误', message: '请输入管外径' }); return
        }
        if (!this.Benddata_data[index].momtaillength) {
          this.$message.error({ title: '错误', message: '请输入尾料长' }); return
        }
        if (!this.Benddata_data[index].mompipematerial) {
          this.$message.error({ title: '错误', message: '请输入管材质' }); return
        }
        if (!this.Benddata_data[index].momwallthickness) {
          this.$message.error({ title: '错误', message: '请输入管壁厚' }); return
        }
        if (!this.Benddata_data[index].momcompdrawingno) {
          this.$message.error({ title: '错误', message: '请输入管零件图号' }); return
        }
      }
      let arrlist = []
      this.Benddata_data.forEach(item => {
        arrlist.push(item)
      })
      arrlist.forEach(item => {
        item.workshopld = this.selectData[0].productionworkshop
        item.MomPartPlanId = this.selectData[0].id
      })
      this.$confirm('是否确认提交数据?', '温馨提示', {
        confirmButtonText: '确定提交',
        cancelButtonText: '暂不提交',
        type: 'warning'
      }).then(() => {
        this.loading = true
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/saveBendRecords", {
          bendPipeRecords: arrlist
        }).then((res) => {
          this.loading = false
          if (res.status === 200) {
            this.Benddata_data = []
            this.Benddata = false
            this.$message({ type: 'success', message: res.info });
          }
        });
      }).catch(() => {

      });
    },
    // 弯管数据关闭
    Benddata_close() {
      this.Benddata_data = []
      this.Benddata = false
    },
    // 截取路径参数
    getRequest() {
      var url = window.location.href;
      var theRequest = new Object();
      if (url.indexOf("?") != -1) {
        var str = url.split("?")[1];
        var strs = str.split("&");
        for (var i = 0; i < strs.length; i++) {
          theRequest[strs[i].split("=")[0]] = unescape(strs[i].split("=")[1]);
        }
      }
      return theRequest;
    },
    // 表格头部样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 删除原材料导入的数据，已导入的才能删除
    Deleterawmaterials(e) {
      if (!e.momrawbatch) {
        this.$message.error("当前数据的原材料未导入，无法删除！"); return
      } else {
        this.$confirm('此操作将永久删除该数据, 是否继续?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          let partplanid = []
          this.loading = true
          this.selectData.forEach(item => { partplanid.push(item.id) })
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/deleteRawMaterial", {
            partplanid: partplanid.join(","),
            momrawbatch: e.momrawbatch,
            mommaterial: e.mommaterial,
            momdiameter: e.momdiameter,
            momwallthickness: e.momwallthickness
          }).then((res) => {
            this.loading = false
            if (res.status === 200) {
              this.loadData()
              this.get_rawmaterialdata(true)
              this.$message({ type: 'success', message: '删除成功!' });
            } else {
              this.$message.error({ title: '错误', message: res.info });
            }
          });
        }).catch(() => { });
      }

    },
    // 导入弹窗点击当前行选中
    handleRowClick_import(row) {
      this.$nextTick(() => {
        this.$refs.IMPORT[0].toggleRowSelection(row);
      });
    }, // 多选
    handleSelectionChange_import(e) {
      this.import_select_Data = e;
    },
    selectYCLDataclick_close() {
      this.loading = false
      this.import_popup = false;
      this.import_Data = [];
      this.import_select_Data = [];
    },
    // 获取101原材料弹窗已导入的数据
    get_Material_layoutView() {
      let ids = []
      this.vuemodalData = []
      this.selectList = []
      this.selectData.forEach(item => { ids.push(item.id) })
      this.loading = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/layoutView", {
        ids: ids.join(","),
        materialspecifications: this.Materialspecifications_value,
        currentPage: this.isPagination.pageNumber,
        pageSize: this.isPagination.pageSize
      }).then((res) => {
        this.loading = false
        if (res.status === 200) {
          this.isPagination.total = res.countPage
          this.vuemodalData = res.data || []
        } else {
          this.$message.error({ title: '错误', message: res.info });
        }
      });
    },
    // 获取101原材料查看数据
    get_yuancailiao_data() {
      this.loading = true
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/viewDetails?id=" + this.selectList[0].pid).then((res) => {
        this.loading = false
        if (res.status === 200) {
          this.yuancail_data = res.data || []
        } else {
          this.$message.error({ title: '错误', message: res.info });
        }
      });
    },
    //原材料弹窗确认按钮
    selectYCLDataclick() {
      if (this.import_Data.length == 0) {
        this.$message.error("原材料数据不能为空！"); return
      }
      if (this.import_select_Data.length == 0) {
        this.$message.error("请选择原材料数据！"); return
      }
      let [momComponentDrawingNo, momJobNumber, momComponentOrderId] = [[], [], []]
      this.selectData.forEach(item => {
        momComponentDrawingNo.push(item.mompartsdrawingnumber)
        momJobNumber.push(item.momjobnumber)
        momComponentOrderId.push(item.id)
      })
      let materialDischargeRecord = {
        momComponentDrawingNo: momComponentDrawingNo.join(","),
        momJobNumber: momJobNumber.join(","),
        momComponentOrderId: momComponentOrderId.join(",")
      }
      let datas = {
        materialDischargeRecord: materialDischargeRecord,
        materialsDischarger: this.import_select_Data,
        layoutDetailses: []
      }
      this.disabled = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/saveRawMaterials", datas).then((res) => {
        if (res.status === 200) {
          this.isPagination.pageNumber = 1
          this.import_popup = false;
          this.import_Data = [];
          this.import_select_Data = [];
          this.$message.success({ title: '成功', message: res.info });
          this.get_Material_layoutView()
        } else {
          this.$message.error({ title: '错误', message: res.info });
        }
        setTimeout(() => {
          this.disabled = false
        }, 1000);
      });

    },
    // 101 原材料模板下载
    download() {
      var link = "/clf/pailiao/word/ycl.xls";  //文件路径,附件名称要改成英文的
      var a = document.createElement("a");
      a.download = "原材料导入模板.xls";  //原本的中文名
      a.href = link;
      a.click()
    },
    //解析excel
    analysis(file) {
      return new Promise(function (resolve, reject) {
        const reader = new FileReader();
        reader.onload = function (e) {
          const data = e.target.result;
          let datajson = read(data, {
            type: "binary",
          });
          const result = [];
          datajson.SheetNames.forEach((sheetName) => {
            result.push({
              sheetName: sheetName,
              sheet: utils.sheet_to_json(datajson.Sheets[sheetName]),
            });
          });
          resolve(result);
        };
        reader.readAsBinaryString(file.file);
      });
    },
    //导入文件
    getExcelyuancail(file) {
      let name = file.file.name.split('.')
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.fileListyuancail = []; //清空数据
        this.$message.error("格式错误！请重新选择");
        return;
      }
      this.loading = true
      this.analysis(file).then((tableJson) => {
        if (tableJson && tableJson.length > 0) {
          //成功解析出数据
          let dataExcel = tableJson[0];
          const result = dataExcel.sheet.map((obj) => {
            return {
              MomMaterialQuality: obj["材质（必填）"],
              MomOutsideDiameter: obj["外径（必填）"],
              guige: obj["规格（必填）"],
              momRealSpecificationsguige: obj["规格（必填）"],
              MomWallThickness: obj["壁厚（必填）"],
              MomLength: obj["长度（必填）"],
              MomRootNumber: obj["数量（必填）"],
              MomIsUse: obj["是否必用是/否（必填）"],
              momisextended: obj['是否接长是/否（必填）'],
              id: "",
              mompljlbid: "",
              momRealMaterialQuality: obj['真实材质（非必填）'],
              momRealSpecifications: obj['真实规格（非必填）'],
            };
          });
          result.forEach(item => {
            item.guige = item.guige.split('×')
            item.MomMaterialQuality1 = item.guige[0].split('φ')
            item.MomOutsideDiameter = item.MomMaterialQuality1[1]
            item.MomWallThickness = item.guige[1]
            item.momRealMaterialQuality = item.momRealMaterialQuality || item.MomMaterialQuality
            item.momRealSpecifications = item.momRealSpecifications || item.momRealSpecificationsguige
          })
          let MomMaterialQuality = result[0].MomMaterialQuality + result[0].MomOutsideDiameter + result[0].MomWallThickness
          let [MomMaterialQuality2, show] = ['', true]
          for (let index = 0; index < result.length; index++) {
            this.loading = false
            this.fileListyuancail = []; //清空数据
            MomMaterialQuality2 = result[index].MomMaterialQuality + result[index].MomOutsideDiameter + result[index].MomWallThickness
            if (MomMaterialQuality != MomMaterialQuality2) {
              show = false
              this.fileListyuancail = []; //清空数据
              this.$message.error("材质或规格不一致，请重新导入！"); return
            }
            if (!result[index].MomMaterialQuality) {
              this.$message.error("表格第" + Number(index + 1) + "行的材质字段为空，请重新编辑后导入！"); return
            }
            if (!result[index].MomOutsideDiameter || !result[index].MomWallThickness) {
              this.$message.error("表格第" + Number(index + 1) + "行的规格字段为空，请重新编辑后导入！"); return
            }
            // if(!result[index].MomWallThickness){
            //   this.$message.error("表格第"+Number(index+1)+"行的壁厚字段为空，请重新编辑后导入！");return
            // }
            if (!result[index].MomLength) {
              this.$message.error("表格第" + Number(index + 1) + "行的长度字段为空，请重新编辑后导入！"); return
            }
            if (!result[index].MomIsUse) {
              this.$message.error("表格第" + Number(index + 1) + "行的是否必用字段为空，请重新编辑后导入！"); return
            }
            if (!result[index].momisextended) {
              this.$message.error("表格第" + Number(index + 1) + "行的是否接长字段为空，请重新编辑后导入！"); return
            }
            // if(!result[index].momRealMaterialQuality){
            //   this.$message.error("表格第"+Number(index+1)+"行的真实材质字段为空，请重新编辑后导入！");return
            // }
            // if(!result[index].momRealSpecifications){
            //   this.$message.error("表格第"+Number(index+1)+"行的真实规格字段为空，请重新编辑后导入！");return
            // }
          }
          if (show == true) {
            this.$message.success("数据导入成功！");
            this.import_Data = result;
            this.import_Data.forEach(item => {
              this.$nextTick(() => {
                this.$refs.IMPORT[0].toggleRowSelection(item, true);
              })
            })
            this.fileListyuancail = []; //清空数据
          }
        } else {
          this.fileListyuancail = []; //清空数据
          this.loading = false
          this.$message.error("数据导入失败！");
        }
        setTimeout(() => {
          this.loading = false
        }, 500);
      });
    },
    // 101落料单弹窗确认事件 
    cancellation_save() {
      if (this.vuemodalDatatype == 1) {
        if (this.selectList.length == 0) {
          this.$message.error({ title: '温馨提示', message: '请选择数据再点击确定！' }); return
        }
      }
      this.isPagination.pageNumber = 1
      if (this.vuemodalDatatype == 0) {
        this.Materialspecifications_value = []
        this.vuemodalData = []
        this.$refs.vuemodal.handchange(false)
        this.selectList = []
        this.vuemodalDatatype = 0
        this.loadData()
      } else {
        if (this.selectList.length > 1) {
          this.$message.error({ title: '温馨提示', message: '一次性只能选择一条数据进行操作！' }); return
        } else {
          window.localStorage.setItem("pid", this.selectList[0].pid);
          this.selectList = []
          this.$refs.vuemodal.handchange(false)
          this.tubeiZingShow = true;
          this.$refs.tubeizing.loadData()
        }

      }

    },
    // 101落料单弹窗关闭
    cancellation_close() {
      this.loading = false
      this.Materialspecifications_value = []
      this.isPagination.pageNumber = 1
      this.vuemodalDatatype = 0
      this.selectList = []
      this.vuemodalData = []
      this.$refs.vuemodal.handchange(false)
      this.loadData()
    },
    // 原材料导入  选择车间事件
    workshopclick(e) {
      this.workshopshow = false
      if (e == '101') {
        this.vuemodalDatatype = 0
        this.modal_title = '原材料导入'
        let [momjobnumbers, mompartsdrawingnumbers] = [[], []]
        this.selectData.forEach(item => {
          momjobnumbers.push(item.momjobnumber)
          mompartsdrawingnumbers.push(item.mompartsdrawingnumber)
        })
        this.momjobnumbers = Array.from(new Set(momjobnumbers));
        this.mompartsdrawingnumbers = Array.from(new Set(mompartsdrawingnumbers));
        this.getMaterialspecifications()
        this.get_Material_layoutView()
        this.$refs.vuemodal.handchange(true)

      } else {
        for (let index = 0; index < this.selectData.length; index++) {
          if (this.selectData[index].blankingimport != 1) {
            this.workshopshow = false
            this.$message.error({ title: '温馨提示', message: '勾选的数据当中包含落料单未导入的，请重新选择！' }); return
          }
        }
        this.rawmaterialshow = true
        this.selectData2 = this.selectData
        this.get_rawmaterialdata(true)
      }
    },
    // 排料预览结果导出数据
    exportExcel() {
      if (this.Discharge_results_data.length == 0 && this.blankingList.length == 0) {
        this.$message.error({ title: '温馨提示', message: '暂无可导出数据！' }); return
      }
      this.disabled = true
      var sheet1 = XLSX.utils.table_to_sheet(document.querySelector("#out-table1"))
      var sheet2 = XLSX.utils.table_to_sheet(document.querySelector("#out-table2"))
      var wb = XLSX.utils.book_new()
      XLSX.utils.book_append_sheet(wb, sheet1, "切法")
      XLSX.utils.book_append_sheet(wb, sheet2, "落料单")
      var wbout = XLSX.write(wb, {
        bookType: "xlsx",
        bookSST: true,
        type: "array"
      });
      setTimeout(() => {
        this.disabled = false
      }, 1500);
      try {
        FileSaver.saveAs(new Blob([wbout], { type: "application/octet-stream" }), "排料结果.xlsx");
        this.$message.success({ title: '成功', message: '排料结果导出成功！' })
      } catch (e) {
        this.$message.error({ title: '失败', message: '排料结果导出失败！' })
      }
    },
    // 点击导入判断是否已导入
    rawmaterialidsdisabledclick() {
      if (this.rawmaterialids.length == 0) {
        this.$message.error({ title: '温馨提示', message: '请选择数据后再导入！' }); return
      } else {
        this.$message.error({ title: '温馨提示', message: '您选择的数据包含已导入，请重新选择！' }); return
      }
    },
    //  导入文件删除事件
    handleRemove(file, fileList) {
    },
    // 获取原材料弹窗数据
    async get_rawmaterialdata(e) {
      this.loading = true;
      let idsarr = []
      this.selectData2.forEach(item => {
        idsarr.push(item.mompartsdrawingnumber)
      })
      idsarr = Array.from(new Set(idsarr));
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryMaterialByConditions", {
        partdrawingno: idsarr.join(","),
        momrawbatch: this.momrawbatch
      }).then((res) => {
        this.loading = false;
        this.rawmaterialdata = []
        if (res.status === 200) {
          this.rawmaterialdata = res.data;
          if (e) {
            this.$nextTick(() => {
              this.rawmaterialdata.forEach(item => {
                this.$refs.multipleTableDevice.toggleRowSelection(item);
              })
            });
          }
        } else {
          this.$notify.error({ title: '错误', message: res.info });
        }
      }); return

      let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/queryMaterialByConditions", {
        method: "post",
        headers: {
          "Content-Type": "application/json"
        },
        body: {
          partdrawingno: idsarr.join(","),
          momrawbatch: this.momrawbatch
        }
      })
      setTimeout(() => {
        this.loading = false;
        res.json().then((data) => {
          if (res.status == 200) {
            this.rawmaterialdata = data;
            if (e) {
              this.$nextTick(() => {
                this.rawmaterialdata.forEach(item => {
                  this.$refs.multipleTableDevice.toggleRowSelection(item);
                })
              });
            }
          } else {
            this.$notify.error({
              title: '错误',
              message: '系统繁忙，请稍后再试！'
            });
          }

        })
      }, 500);

    },
    // 原材料导入 导入文件
    rawmaterialExcel(file) {
      let name = file.file.name.split('.')
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.rawmaterialfileList = []; //清空数据
        this.$message.error("格式错误！请重新选择");
        this.$refs.rawmateriauploadref.clearFiles();
        return;
      }
      this.disabled = true
      this.uploadrawmaterial(file)
      this.$refs.rawmateriauploadref.clearFiles();
    },
    // 导入原材料数据  请求后台接口
    async uploadrawmaterial(file) {
      const formData = new FormData()
      formData.append('file', file.file)
      let arrlist = []
      let partplianid = []
      this.selectData.forEach(item => {
        if (item.id) {
          partplianid.push(item.id)
        }
      })
      this.rawmaterialids.forEach(item => {
        arrlist.push({
          mommaterial: item.mommaterial,
          momdiameter: item.momdiameter,
          momwallthickness: item.momwallthickness
        })
      })
      let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/rawMaterialImport?param=" + encodeURIComponent(JSON.stringify(arrlist)) + '&partplianid=' + partplianid + '&momrawbatch=' + this.momrawbatch, {
        method: "post",
        headers: {
          "Content-Type": "multipart/form-data"
        }, body: formData
      })
      this.disabled = false
      res.json().then((data) => {
        if (data.status == 200) {
          this.rawmaterialfileList = []; //清空数据
          this.filename = ''
          this.Blankingfile = ''
          this.$message.success({ title: '成功', message: data.info });
          this.loadData();
          setTimeout(() => {
            this.get_rawmaterialdata();
          }, 1000);
        } else {
          this.rawmaterialfileList = []; //清空数据
          this.$message.error({ title: '错误', message: data.info || '系统错误！' });
        }
      })
    },
    // 原材料导入弹窗关闭事件
    rawmaterialshow_close() {
      this.rawmaterialshow = false
      this.momrawbatchid = ''
      this.momrawbatch = ''
      this.loading = false
      this.Materialofdischargeshow = false
      this.materialcategoryids = []

    },
    // 1原材料导入弹窗确定事件 2有值就是排料材质选择确定跳转
    rawmaterialshow_save(e) {
      if (e == 2) {
        if (this.materialcategoryids.length == 0) {
          this.$message.error({ title: '温馨提示', message: '请选择排料材质！' }); return
        }
        if (this.materialcategoryids.length > 1) {
          this.$message.error({ title: '温馨提示', message: '只能选择一条数据!' }); return
        }
        this.Materialofdischargeshow = false
        let ids = []
        this.selectData.forEach(item => { ids.push(item.id) })
        this.materialcategoryids[0].ids = ids.join(',')
        window.localStorage.setItem('data', JSON.stringify(this.materialcategoryids))
        this.$router.push({
          path: "/StartDischarging",
          query: {},
        });
        this.selectData = []
        this.selectData2 = []
        this.materialcategoryids = []
      } else {
        this.rawmaterialshow = false
        this.momrawbatchid = ''
        this.momrawbatch = ''
      }
    },
    //  落料单导入确定按钮
    Blankinglistshow_save() {
      if (!this.filename) {
        this.$message.error("请先选择上传文件！");
        return
      } else {
        this.disabled = true
        this.uploadBlanking(this.Blankingfile)
      }
    },
    // 落料单导入  原材料 模板下载
    Blankingdownload(e) {
      this.disabled = true
      if (e == 1) {
        var link = "/clf/pailiao/word/ImportOfBlankingOrder.xlsx";  //文件路径,附件名称要改成英文的
        var a = document.createElement("a");
        a.download = "落料单导入模版24.8.21版.xlsx";  //原本的中文名
        a.href = link;
        a.click()
      }
      if (e == 2) {
        var link = "/clf/pailiao/word/ImportOfRawMaterials.xlsx";  //文件路径,附件名称要改成英文的
        var a = document.createElement("a");
        a.download = "原材料导入模版.xlsx";  //原本的中文名
        a.href = link;
        a.click()
      }
      setTimeout(() => {
        this.disabled = false
      }, 1000);
    },
    // 落料单导入弹窗关闭按钮
    Blankinglistshow_close() {
      this.loading = false
      this.Blankinglistshow = false
      this.BlankingExcelfileList = []
      this.filename = ''
      this.Blankingfile = ''
    },
    // 落料单导入  导入文件
    BlankingExcel(file) {
      let name = file.file.name.split('.')
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.$message.error("格式错误！请重新选择");
        this.$refs.BlankingExceupload.clearFiles()
        return;
      }
      this.filename = file.file.name
      this.Blankingfile = file
      this.$refs.BlankingExceupload.clearFiles()
    },
    // 生成落料单
    get_luoliadan() {
      this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/generateLldComponentOrder", {
        partplanid: this.selectData[0].id
      }).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.$message({ type: 'success', message: '操作成功，正在生成中！' });
          setTimeout(() => {
            this.loadData();
          }, 500);
        } else {
          this.$message({ type: 'error', message: res.info });
        }
      });
    },
    Importinfoclick() {
      this.Importinfo = false
      this.disabled = false
    },
    async uploadfile() {
      this.Importinfo = false
      const loading = this.$loading({
        lock: true,
        text: "文件上传中...",
        spinner: "el-icon-loading",
      });
      let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/blankingSheetImport?partplanid=" + this.selectData[0].id, {
        method: "post",
        headers: {
          "Content-Type": "multipart/form-data"
        }, body: this.formData
      })
      loading.close();
      this.loading = false;
      res.json().then((data) => {
        this.disabled = false
        if (data.status == 200) {
          this.BlankingExcelfileList = []; //清空数据
          this.filename = ''
          this.Blankingfile = ''
          this.$message.success({ title: '成功', message: data.info });
          this.Blankinglistshow = false
          // this.get_luoliadan();
          this.loadData()
        } else {
          this.BlankingExcelfileList = []; //清空数据
          this.$message.error({ title: '错误', message: data.info || '系统错误！' });
        }
      })
    },
    addNewLineAtFixedCharacter(str, fixedChar) {
      return str.replace(new RegExp(fixedChar, 'g'), `${fixedChar}\r\n`);
    },
    // 导入落料单数据  请求后台接口
    async uploadBlanking(file) {
      const formData = new FormData()
      formData.append('file', file.file)
      let res1 = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/verifyBlankingSheet?partplanid=" + this.selectData[0].id, {
        method: "post",
        headers: {
          "Content-Type": "multipart/form-data"
        }, body: formData
      })
      res1.json().then((data) => {
        this.formData = formData
        if (data.status == 200) {
          this.uploadfile()
        } else {
          this.datainfo = data.info
          this.Importinfo = true
        }
      })
    },
    // 处理数据  动态表格方法
    format() {
      let obj = this.Discharge_format;
      this.Discharge_results_data = this.Discharge_results_data.map((item, i, arr) => {
        const arrList = item.arrlist ? item.arrlist : []
        let discharge = { ...item };
        arrList.map((item, i, arr) => {
          discharge[item.name] = item.numbers;
          if (obj.hasOwnProperty(item.name)) {
            return
          } else {
            obj[item.name] = 1;
          }
        })
        return discharge;
      })
    },
    // 弹窗保存
    saveclick() {
      this.Discharge_results_data = []
      this.blankingList = []
      this.modal_show = false;
    },
    // 弹窗取消
    cancellation() {
      this.loading = false
      this.Discharge_results_data = []
      this.blankingList = []
      this.modal_show = false;
    },
    tubeizingDateclickShowclick() {
      this.tubeiZingShow = false
      this.tubeizingDateclickShow = false
      this.$refs.tubeizing.tableData = []
      this.$refs.tubeizing.clearSelectionclick();
      this.loadData()
    },
    // 分页点击
    currentnumber(e) {
      this.queryVo.currentPage = e;
      this.loadData();
    },
    // 管子排料  第一个弹窗点击确定按钮
    selectDataclick11(e) {
      if (e.length == 0) {
        this.$message({ type: 'error', message: '未选中数据!' });
        return;
      } else {
        window.localStorage.setItem('selectlist', JSON.stringify(e))
        this.tubeizingDateclickShow = true
        this.$nextTick(() => {
          this.$refs.zingdetail.loadData()
        })
      }

    },
    Dataclick(row) {
      this.tubeizingDateclickShow = true
    },
    // 导入文件  管子排料  请求后台接口
    async uploadfun(file) {
      const formData = new FormData()
      this.loading = true;
      formData.append('file', file.file)
      let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/layoutImport", {
        method: "post",
        headers: {
          "Content-Type": "multipart/form-data"
        },
        body: formData
      })
      setTimeout(() => {
        this.loading = false;
        res.json().then((data) => {
          this.disabled = false
          if (data.status == 200) {
            this.fileList = []; //清空数据
            this.loadData();
            this.$message.success({ title: '成功', message: data.info });
          } else {
            this.fileList = []; //清空数据
            this.$message.error({ title: '错误', message: data.info || '系统错误！' });
          }
        })
      }, 500);
    },
    //导入文件  管子排料
    getExcel(file) {
      let name = file.file.name.split('.')
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.$message.error("格式错误！请重新选择");
        this.fileList = []
        this.$refs.getExcelupload.clearFiles()
        return;
      }
      this.disabled = true
      this.fileList = []
      this.uploadfun(file);
      this.$refs.getExcelupload.clearFiles()
    },
    // 获取101原材料导入弹窗规格选择数据
    getMaterialspecifications() {
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/getMaterialspecifications").then((res) => {
        if (res.status == 200) {
          this.MaterialspecificationsData = res.data || [];
        } else {
          this.$message.error({ title: '错误', message: res.info });
        }
      });
    },
    // 101原材料弹窗关闭
    yuancail_close() {
      this.yuancail_data = []
      this.yuancail_popup = false
    },
    //101 导入 原材料弹窗操作按钮 0导入  1更新 2查看 3删除  4撤销排料
    vuemodal_click(e) {
      if (e == 0) {
        this.import_popup = true
      } else if (e == 1) {

      } else if (e == 2) {
        // 0查看原材料数据 1查看排料结果数据  
        if (this.vuemodalDatatype == 0) {
          if (this.selectList.length > 1) {
            this.$message.error({ title: '错误', message: '一次性只能选择一条进行查看!' });
          } else {
            this.get_yuancailiao_data()
            this.yuancail_popup = true
          }
        } else {
          this.dischargeResult(this.selectList[0].pid)
          this.modal_show = true
        }
      } else if (e == 3) {
        if (this.vuemodalDatatype == '1') {
          for (let index = 0; index < this.selectList.length; index++) {
            if (!this.selectList[index].momimportworker) {
              this.$notify.error({ title: '错误', message: '明细表数据为空，不能删除!' }); return
            }
          }
        }
        let ids = []
        this.selectList.forEach(item => { ids.push(item.pid) })
        this.$confirm('确定要删除已选中的数据吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.del_Materialspecifications(ids)
        }).catch(() => {
          // console.log('取消删除')
        });
      } else {
        if (this.selectList[0].momdischargestatus != 0) {
          this.$message.error({ message: '当前选中的数据排料状态为[未排料]，无需撤销!' }); return
        }
        this.$confirm('排料撤销后无法恢复，确定吗?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' }).then(() => {
          this.$Loading.service();
          this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/revoke/" + this.selectList[0].pid).then((res) => {
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close() });
            if (res.status == 200) {
              this.$message.success({ title: '成功', message: res.info });
              setTimeout(() => {
                this.get_Material_layoutView()
              }, 500);
            } else {
              this.$message.error({ title: '错误', message: res.info });
            }
          });
        }).catch(() => {
          // console.log('取消删除')
        });

      }
    },
    // 101原材料导入删除数据
    del_Materialspecifications(pid) {
      this.$Loading.service();
      let url = this.vuemodalDatatype == 0 ? 'api/dgmompt/dgmomgl/v1.0/Material/deleteRawMaterials?ids=' : 'api/dgmompt/dgmomgl/v1.0/Material/deleteDetails?ids='
      this.$http.get(url + pid.join(",")).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close() });
        if (res.status == 200) {
          this.isPagination.pageNumber = 1
          this.get_Material_layoutView()
          this.$message.success({ title: '成功', message: res.info });
        }
        // else{
        //   this.$message.error({ title: '错误', message: res.info});
        // }
      });
    },
    // 数据加载方法
    async loadData(e) {
      if (e == 1) {
        this.queryVo.currentPage = 1
      }
      let datas = {
        momYear: this.queryVo.momYear,
        momMonth: this.queryVo.momMonth ? this.queryVo.momMonth.join(",") : '',
        currentPage: this.queryVo.currentPage,
        pageSize: this.queryVo.pageSize,
        momJobNumber: this.queryVo.momJobNumber,
        momPartsDrawingNumber: this.queryVo.momPartsDrawingNumber,
        momfullset: this.queryVo.momfullset,
        dischargeStatus: this.queryVo.dischargeStatus,
        blankingimportStatus: this.queryVo.blankingimportStatus.join(","),  //落料单导入
        materialimportStatus: this.queryVo.materialimportStatus.join(",")   //原材料导入
      }
      if (datas.momYear) {
        var data = new Date(datas.momYear);
        datas.momYear = data.getFullYear() + '';
      }
      this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/listAll", JSON.stringify(datas)).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close() });
        if (Array.isArray(res.data)) {
          this.tableData = res.data;
          this.total = res.countPage
          if (res.data.length > 0) {
            res.data.forEach(item => {
              item.hascreateblanking = item.hascreateblanking || '0'
              if (this.momrawbatchid == item.id) {
                this.momrawbatch = item.momrawbatch
              }
            })
          }
        } else {
          this.tableData = [];
        }
      }); return
      let query = this.queryVo;
      this.loading = true;
      let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/listAll", {
        method: "post",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify(query)
      })
      setTimeout(() => {
        this.loading = false;
        res.json().then((data) => {
          if (res.status == 200) {
            this.tableData = data;
            if (data.length > 0) {
              data.forEach(item => {
                if (this.momrawbatchid == item.id) {
                  this.momrawbatch = item.momrawbatch
                }
              })
            }
          } else {
            this.$notify.error({
              title: '错误',
              message: '系统繁忙，请稍后再试！'
            });
          }

        })
      }, 500);
    },
    //  落料单导入 原材料导入  管子排料导入  管子排料  简身排料  查看排料结果  按钮点击事件  生成落料单订单 删除落料单 弯管数据 简身排料
    add(e) {
      this.disabled = false
      if (e == 1 || e == 2) {
        this.$alert("功能开发中", "温馨提示",
          {
            confirmButtonText: "确定",
            callback: (action) => { },
          }
        );
        return;
      } else if (e == 3) {
        if (this.selectData.length === 0) {
          this.$message({
            type: 'warning',
            message: '未选中数据!'
          });
          return;
        } else if (this.selectData.length > 1) {
          this.$message({
            type: 'warning',
            message: '只能选择一条数据进行预览!'
          });
          return;
        } else {
          this.dischargeResult(this.selectData[0].id)
          this.loadings = true;
          this.modal_show = true;
        }
      } else if (e == 4) {
        // 落料单导入
        if (this.selectData.length === 0) {
          this.$message({ type: 'warning', message: '未选中数据!' }); return;
        } else if (this.selectData.length > 1) {
          this.$message({ type: 'warning', message: '只能选择一条数据导入!' }); return;
        } else {
          // if(this.selectData[0].blankingimport==1){
          //   this.$message({ type: 'warning', message: '当前数据落料单已导入!' }); return;
          // }else{
          this.selectDataform = this.selectData[0]
          this.Blankinglistshow = true
          // }
        }
      } else if (e == 5) {
        // 原材料导入
        this.vuemodalDatatype = 0
        if (this.selectData.length === 0) {
          this.$message({ type: 'error', message: '未选中数据!' }); return;
        } else {
          let arr2 = []
          for (let index = 0; index < this.selectData.length; index++) {
            arr2.push(this.selectData[index].momrawbatch)
          }
          this.momrawbatchid = this.selectData[0].id
          if (arr2.length > 0) {
            let momrawbatch = arr2[0]
            let show = true
            for (let index = 0; index < arr2.length; index++) {
              if (momrawbatch != arr2[index]) {
                this.$message({ type: 'error', message: '原材料批次不一致!' }); show = false
                return;
              }
            }
            if (show == true) {
              arr2.forEach(item => {
                if (item) {
                  this.momrawbatch = item
                }
              })
              this.workshopshow = !this.workshopshow
            }
          } else {
            this.selectData2 = this.selectData
            this.rawmaterialshow = true
            this.get_rawmaterialdata(true)
          }
        }
      } else if (e == 6) {
        if (this.selectData.length === 0) {
          this.$message({ type: 'warning', message: '未选中数据!' }); return;
        } else {
          let arr2 = []
          for (let index = 0; index < this.selectData.length; index++) {
            arr2.push(this.selectData[index].momrawbatch)
          }
          let momrawbatch = arr2[0]
          let show = true
          for (let index = 0; index < arr2.length; index++) {
            if (momrawbatch != arr2[index]) {
              this.$message({ type: 'warning', message: '原材料批次不一致!' }); show = false
              return;
            }
          }
          this.momrawbatchid = this.selectData[0].id
          if (arr2.length > 0) {
            if (show == true) {
              arr2.forEach(item => {
                if (item) {
                  this.momrawbatch = item
                }
              })
              this.Materialofdischargeshow = true
              this.selectData2 = this.selectData
              this.get_rawmaterialdata()
            }
          } else {
            this.selectData2 = this.selectData
            this.Materialofdischargeshow = true
            this.get_rawmaterialdata()
          }
        }
      } else if (e == 7) {
        for (let index = 0; index < this.selectData.length; index++) {
          let item = this.selectData[index]
          if (item.blankingimport == "0" || item.blankingimport == null) {
            this.$message({ type: 'error', message: '已选数据中包含未导入落料单，请重新选择!' }); return
          }
          if (item.hascreateblanking == 1) {
            this.$message({ type: 'error', message: '勾选的数据中包含了已生成的，请重新选择！' }); return
          }
          if (item.hascreateblanking == 2 && item.momby18) {
            // 将字符串时间转换为Date对象（替换空格为T，并添加时区信息）
            const targetTime = new Date(item.momby18.replace(' ', 'T') + 'Z');
            const currentTime = new Date();
            const allowedTime = new Date(targetTime.getTime() + 30 * 60 * 1000);
            const delayedTime = allowedTime.toISOString().slice(0, 19).replace('T', ' ');
            if (currentTime < Date.parse(delayedTime)) {
              this.$message({ type: 'error', message: "勾选的数据当中工号为[" + item.momjobnumber + "]部件图号为[" + item.mompartsdrawingnumber + "]的数据请在" + delayedTime + "后再进行操作！" }); return
            }
          }
        }
        this.$confirm('确定要将已选中的数据生成落料单订单吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          let partplanid = []
          this.selectData.forEach(item => { partplanid.push(item.id) });
          this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/generateLldComponentOrder", {
            partplanid: partplanid.join(",")
          }).then((res) => {
            // console.log('生成落料单订单',res);
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
              this.$message({
                type: 'success',
                message: '操作成功，正在生成中！'
              });
              this.loadData()
            } else {
              this.$message({
                type: 'error',
                message: res.info
              });
            }
          });
        }).catch(() => {

        });

      } else if (e == 8) {
        if (this.selectData.length > 1) {
          this.$message({ type: 'error', message: '只能选择一条数据进行删除!' }); return
        }
        if (this.selectData[0].layoutstatus == '1'||this.selectData[0].layoutstatus == '2') {
          this.$message({ type: 'error', message: '当前数据已被排料，不能删除落料单!' }); return
        }
        if (this.selectData[0].blankingimport == '0' || this.selectData[0].blankingimport == null) {
          this.$message({ type: 'error', message: '当前数据还未导入落料单，请选择其他数据进行删除!' }); return
        }
        this.$confirm('确定要将已选中的数据的落料单删除吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/deleteLldComponentOrder", {
            partplanid: this.selectData[0].id
          }).then((res) => {
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
              this.$message({ type: 'success', message: '落料单删除成功!' });
              this.loadData()
            } else {
              this.$message({ type: 'error', message: res.info });
            }
          });
        }).catch(() => {

        });
      } else if (e == 9) {
        this.Benddata = true
        this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/getBendRecords?id=" + this.selectData[0].id).then((res) => {
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => { loadingInstance.close(); });
          // console.log('查询弯管数据',res)
          if (res.status === 200) {
            if (res.data.length > 0) {
              res.data.forEach(item => {
                item.uuid = this.guid()
              })
              this.Benddata_data = res.data
              console.log(this.Benddata_data)
            } else {
              this.Benddata_data = [{
                mombendnumber: '',
                momstraightlength: '',
                momcorner: '',
                momcurvedangle: '',
                momclr: '',
                mompipelength: '',
                momouterdiameter: '',
                momtaillength: '',
                mompipematerial: '',
                momwallthickness: '',
                momcompdrawingno: '',
                uuid: this.guid()
              }]
            }
          } else {
            this.Benddata_data = [{
              mombendnumber: '',
              momstraightlength: '',
              momcorner: '',
              momcurvedangle: '',
              momclr: '',
              mompipelength: '',
              momouterdiameter: '',
              momtaillength: '',
              mompipematerial: '',
              momwallthickness: '',
              momcompdrawingno: '',
              uuid: this.guid()
            }]
          }
        });


      } else {

      }
    },
    // 查询排料结果数据
    async dischargeResult(id) {

      // const loading = this.$loading({
      //           lock: true,
      //           text: "获取中...",
      //           spinner: "el-icon-loading",
      //       });
      this.loadings = true
      let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/fetchDischargeResult?orderId=" + id, {
        method: "get",
        headers: { "Content-Type": "application/json" },
      })
      this.loadings = false;
      // loading.close();
      setTimeout(() => {
        res.json().then((data) => {
          if (data.status == 200) {
            if (data.data.length > 0) {
              data.data.forEach((item, index) => {
                item.momresultrate = (item.momresultrate * 100)
                item.momresultrate = Math.max(Number(item.momresultrate))
                item.momresultrate = item.momresultrate.toFixed(2)
                this.momactuallength = item.momactuallength
                this.momquotalength = item.momquotalength
                this.momquotaqty = item.momquotaqty
                this.momresultrate = item.momresultrate
                item.arrlist = []
                let mompipesection = item.mompipesection.split(",")
                mompipesection.forEach((items, index) => {
                  item.arrlist.push({
                    name: '管段' + (index + 1),
                    numbers: items
                  })
                })
              });

              this.Discharge_results_data = data.data
              this.format()
            } else {
              this.momresultrate = ''
            }
            this.blankingList = data.blankingList
          } else {
            this.$message.error({ title: '错误', message: data.info });
          }
        })
      }, 1000);
    },
    tubeiZingTK() {
      if (this.selectData.length === 0) {
        this.$message({ type: 'warning', message: '未选中数据!' });
        return;
      }
      if (this.selectData.length > 1) {
        this.$message({ type: 'error', message: '只能选择一条数据进行操作!' });
        return;
      }
      window.localStorage.setItem("ids", this.selectData[0].id);
      this.vuemodalDatatype = 1
      this.modal_title = '排料查看'

      this.getMaterialspecifications()
      this.get_Material_layoutView();
      this.$refs.vuemodal.handchange(true)


    },
    // 提示框
    remove() {
      if (this.selectData.length === 0) {
        this.$message({ type: 'error', message: '未选中数据!' }); return;
      }
      this.$confirm('此操作将永久删除该数据, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        // 消息框
        this.$message({ type: 'success', message: '删除成功!' });
      }).catch(() => { });
    },
    handleSelectionChange_mater(e) {
      this.materialcategoryids = e
    },
    // 原材料导入弹窗列表获取选中的数据事件
    handleSelectionChange_rawmaterial(e) {
      this.rawmaterialids = e
      if (e.length == 0) {
        this.rawmaterialidsdisabled = true
      } else {
        let show = true
        for (let index = 0; index < e.length; index++) {
          if (this.rawmaterialids[index].momrawbatch) {
            show = false
          }
        }
        if (show == true) {
          this.rawmaterialidsdisabled = false
        } else {
          this.rawmaterialidsdisabled = true
        }
      }

    },
    // 原材料导入弹窗列表选中行事件
    handleRowClick_rawmaterial(row) {
      this.$refs.multipleTableDevice.toggleRowSelection(row)
    },
    // 排料材质弹窗列表选中行事件
    handleRowClick_mater(row) {
      this.$refs.mater.toggleRowSelection(row)
    },
    // 默认事件，无需改动
    selectRow(row) {
      this.selectID = row.id;
      this.$refs.ELTABLE.toggleRowSelection(row)
    },
    tableRowClassName({ row, rowIndex }) {
      if (row.id === this.selectID) {
        return 'select-bg';
      }
      return '';
    },
    resetForm() {
      this.queryVo = {
        currentPage: 1,
        pageSize: 20,
        momJobNumber: '',
        momPartsDrawingNumber: '',
        momfullset: [],
        dischargeStatus: [],
        blankingimportStatus: [],  //落料单导入
        materialimportStatus: []   //原材料导入
      }
      this.loadData()
    },
    //101原材料弹窗 一页显示条数
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.get_Material_layoutView()
    },
    // 101 原材料弹窗 页码
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.get_Material_layoutView()
    },
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectList = e
    },
  }
}
</script>
<style scoped>
::v-deep  .el-dialog__body {
  text-align: initial;
  padding:10px 15px;
}
/* 选中某行时的背景色*/
.el-table__body tr.current-row>td {
  background-color: var(--Qcolor);
}

/*鼠标移入某行时的背景色*/
.el-table--enable-row-hover .el-table__body tr:hover>td {
  background-color: var(--Qcolor);
}

.vuemodal_view {
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 10px;
}

.workshop_popup {
  position: fixed;
  width: 100%;
  height: 100%;
  z-index: 1;
  top: 0;
  left: 0;
  bottom: 0;
  right: 0;
}

.yuacnailiao_data_view {
  width: 94%;
  position: absolute;
  z-index: 2;
  top: 26px;
  left: 7px;
  background-color: white;
  border: 1px solid var(--color);

}

.yuacnailiao_data_view>div {
  color: var(--color);
  cursor: pointer;
  padding: 4px 0;
}

.bujian_header>div>span:nth-child(1) {
  font-weight: 500;
  font-size: 16px;
}

.bujian_header>div {
  max-width: 46%;
  padding-right: 20px;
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

.el-tabs__header {
  margin: 0;
}
</style>