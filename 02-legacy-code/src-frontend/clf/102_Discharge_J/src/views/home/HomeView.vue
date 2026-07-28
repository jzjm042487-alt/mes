<template>
  <div class="web-body-bg fx-col" style="height: 100vh;overflow: auto;">
    <div class=" f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="solution-header fx-e-c">
        <div class="fx fx-group">
          <el-button class="btn btn-success" @click="loadData">筛选</el-button>
          <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
            <span class="icon iconfont">&#xe6b1;</span>
          </button>
        </div>
      </div>
      <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
        <div class="flex header_view">
          <div>
            工号：
            <el-input style="width: 140px" v-model="queryVo.momjobnumber" clearable @keyup.enter.native="loadData(1)"
              placeholder="工号" size="mini"></el-input>
          </div>
          <div>
            部件图号：
            <el-input style="width: 140px" v-model="queryVo.momcomponentdrawingno" clearable
              @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
          </div>
          <div>
            是否生成订单：
            <el-select style="width: 140px" v-model="queryVo.momisgenerateorder" clearable @change="loadData(1)"
              size="mini" placeholder="是否生成订单">
              <el-option v-for="item in momisgenerateorder" :key="item.value" :label="item.label" :value="item.value">
              </el-option>
            </el-select>
          </div>
          <div>
            是否生成订单分批：
            <el-select style="width: 140px" v-model="queryVo.momisgenerateorderbatch" clearable @change="loadData(1)"
              size="mini" placeholder="是否生成订单分批">
              <el-option v-for="item in momisgenerateorder" :key="item.value" :label="item.label" :value="item.value">
              </el-option>
            </el-select>
          </div>
          <div>
            是否生成派工单：
            <el-select style="width: 140px" v-model="queryVo.momisgeneratedispatchorder" clearable @change="loadData(1)"
              size="mini" placeholder="是否生成派工单">
              <el-option v-for="item in momisgenerateorder" :key="item.value" :label="item.label" :value="item.value">
              </el-option>
            </el-select>
          </div>

        </div>
      </el-form>
    </div>
    <!-- 主页表格 -->
    <div id="page-main" class="f-page-main ">
      <div class="table-header fx-b-c" style="padding: 12px 12px 10px 14px">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>102排料管理(技术员)</h4>
        </div>
        <!-- selectData.length!=1&& -->
        <div class="fx fx-group">
          <el-button class="btn" @click="addBalldiameter" :disabled="selectData.length != 1">通球直径</el-button>
          <el-upload action :limit="1" ref="originalfileListref" :show-file-list="false" :http-request="originalExcel"
            :file-list="originalfileList">
            <el-button class="btn " :disabled="selectData.length != 1" size="small">料单原始数据导入</el-button>
          </el-upload>
          <el-upload action :limit="1" ref="elementfileListref" :show-file-list="false" :http-request="elementExcel"
            :file-list="elementfileList">
            <el-button class="btn " :disabled="selectData.length != 1" size="small">元件图导入</el-button>
          </el-upload>
          <el-button class="btn" :disabled="selectData.length != 1" @click="add(6)">元件图预览</el-button>
          <el-upload action :limit="1" ref="rawmateriauploadref" :show-file-list="false"
            :http-request="rawmaterialExcel" :file-list="rawmaterialfileList">
            <el-button class="btn "
              :disabled="selectData.length != 1 || handleRowClickdata.momimportqf == 1 || handleRowClickdata.momisgenerateorder == 1"
              size="small">导入切法</el-button>
          </el-upload>
          
          <el-button class="btn" @click="add(4)" :disabled="selectData.length == 0">问题分解</el-button>
          <el-button class="btn" @click="add(1)" :disabled="selectData.length != 1">自动排料</el-button>
          <el-button 
            :disabled="selectData.length == 0 || handleRowClickdata.momimportjg == 1 || handleRowClickdata.momisgenerateorder == 1"
            @click="add(2)">结果导入</el-button>
          <el-button :disabled="selectData.length == 0" @click="add(5)">排料升版</el-button>
          <el-button :disabled="selectData.length == 0" @click="add(3)">排料预览</el-button>
        </div>
      </div>
      <!-- 表格主体-->
      <div class="fx-fill" style="padding: 0 12px;">
        <VTable :isBorder="true" :handleRow="false" isType="selection" :columns="columns" :margintop="margintop"
          height="35vh" :table-data="tableData" @handleRowClick="handleRowClick" :isPagination="isPagination"
          @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange">
           <!-- 原材料导入类型 -->
          <template slot="importType" slot-scope="{row}">
              <span v-if="row.importType == 0">整体导入</span>
              <span v-if="row.importType == 1">单材质规格导入</span>
          </template>
          <!-- 是否导入切法(0:否，1: 是) -->
          <template slot="momimportqf" slot-scope="{row}">
            <el-tag type="success" effect="dark" v-if="row.momimportqf == 1">是</el-tag>
            <el-tag type="warning" effect="dark" v-else>否</el-tag>
          </template>
          <!-- 是否导入结果(0:否，1: 是) -->
          <template slot="momimportjg" slot-scope="{row}">
            <el-tag type="success" effect="dark" v-if="row.momimportjg == 1">是</el-tag>
            <el-tag type="warning" effect="dark" v-else>否</el-tag>
          </template>
          <!-- 是否生成生产订单(0:否，1: 是) -->
          <template slot="momisgenerateorder" slot-scope="{row}">
            <el-tag type="success" effect="dark" v-if="row.momisgenerateorder == 1">是</el-tag>
            <el-tag type="warning" effect="dark" v-else>否</el-tag>
          </template>
          <!-- 是否生成订单分批(0:否，1: 是) -->
          <template slot="momisgenerateorderbatch" slot-scope="{row}">
            <el-tag type="success" effect="dark" v-if="row.momisgenerateorderbatch == 1">是</el-tag>
            <el-tag type="warning" effect="dark" v-else>否</el-tag>
          </template>
          <!-- 是否生成派工单(0:否，1: 是) -->
          <template slot="momisgeneratedispatchorder" slot-scope="{row}">
            <el-tag type="success" effect="dark" v-if="row.momisgeneratedispatchorder == 1">是</el-tag>
            <el-tag type="warning" effect="dark" v-else>否</el-tag>
          </template>
          <template slot="action" slot-scope="{row}">
            <el-button type="danger" size="mini" @click.stop="ProductionOrder(row, 1)">生成焊缝</el-button>
            <el-button type="danger" size="mini" :disabled="row.momisgenerateorder == 1"
              @click.stop="ProductionOrder(row, 2)">生成订单</el-button>
          </template>
        </VTable>
        <div class="table-header fx-b-c" style="padding: 0px 12px 0 0px">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>材料详情</h4>
          <span style="padding-left: 20px;" v-if="tableDatadata.momjobnumber">工号：{{ tableDatadata.momjobnumber }}
            部件图号：{{
              tableDatadata.momcomponentdrawingno }}</span>
        </div>
      </div>
      <!-- 表格主体-->
      <div  v-loading="loading" element-loading-text="加载中...">
        <el-table :data="material_detail" :border="true" :cell-style="styleBack" :header-cell-style="tableHeaderColor"
          height="37vh" ref="ELTABLE" header-row-class-name="table-title" stripe>
          <el-table-column align="center" type="index" width="50" label="序号">
          </el-table-column>
          <el-table-column align="center" label="材质" prop="mommaterialquality" resizable>
          </el-table-column>
          <el-table-column align="center" label="外径" prop="momoutsidediameter" resizable>
          </el-table-column>
          <el-table-column align="center" label="壁厚" prop="momwallthickness" resizable>
            <template slot-scope="{row}">
              <span>{{ row.momwallthickness || '-' }}</span>
            </template>
          </el-table-column>
          <el-table-column align="center" label="定额长度" prop="momquota2" resizable>
            <template slot-scope="{row}">
              <span>{{ row.momquota2 || '0' }}</span>
            </template>
          </el-table-column>
          <el-table-column align="center" label="导入长度" prop="momlength" resizable>
          </el-table-column>
          <el-table-column align="center" label="是否超定额 " prop="momisextended" resizable>
          </el-table-column>
          <el-table-column align="center" label="真实材质 " prop="momRealMaterialQuality" resizable>
          </el-table-column>
          <el-table-column align="center" label="真实规格 " prop="momRealSpecifications" resizable>
          </el-table-column>
          <el-table-column align="center" label="是否代用 " prop="momIsSubstitute" resizable>
            <template slot-scope="{row}">
              <span>{{ row.momIsSubstitute == 0 ? '否' : '是' }}</span>
            </template>
          </el-table-column>
        </el-table>
        <!-- <div style="padding-top: 50px;">
          <div style="width:100%;padding-top: 10px;display: flex;justify-content: flex-end">
            <el-pagination :total="total" :current-page="queryVo.currentPage" :page-size="queryVo.pageSize"
          :page-sizes="pageSizeOptions" :small="true" @size-change="(e) => sizePageSize(e)"
          @current-change="(e) => currentnumber(e)" layout="total, sizes, prev, pager, next" background></el-pagination>
          </div>
        </div> -->
        <br>
      </div>
      </div>
    </div>
    <!-- 弹窗组件 -->
    <tubei-zing v-show="tubeiZingShow" ref="tubeizing" :visible.sync="tubeiZingShow" :selectdata="selectData"
      @selectclick="selectDataclick11"></tubei-zing>
    <tubeizingDateclick v-show="tubeizingDateclickShow" ref="zingdetail" :visible1.sync="tubeizingDateclickShow"
      @tubeizing-dateclick-showclick="tubeizingDateclickShowclick"></tubeizingDateclick>
    
    <!-- 人工结果导入确认对话框 -->
    <el-dialog 
      title="确认导入人工结果" 
      :visible.sync="manualImportConfirmVisible" 
      width="600px" 
      :close-on-click-modal="false"
      center>
      <div style="padding: 20px;">
        <div style="font-size: 16px; margin-bottom: 20px;">
          <i class="el-icon-warning" style="color: #E6A23C; font-size: 20px; margin-right: 8px;"></i>
          <span style="font-weight: bold;">{{ manualImportMessage.title }}</span>
        </div>
        <div style="margin-left: 28px; line-height: 1.8; color: #606266;">
          <p v-for="(line, index) in manualImportMessage.lines" :key="index" style="margin: 8px 0;">
            {{ line }}
          </p>
        </div>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="cancelManualImport">取消</el-button>
        <el-button type="primary" @click="confirmManualImport">确认导入</el-button>
      </span>
    </el-dialog>
    
    <!-- 结果导入  -->
    <el-dialog :title="resultitle" :visible.sync="rawmaterialshow" width="90%" top="4vh" :close-on-click-modal="false"
      :before-close="rawmaterialshow_close" center>
      <div>
        <div class="flex" style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;">
          <div class="bujian_header" style="border-top: none;padding-top: 0;border-bottom: none;margin-bottom: 0;">
            <div>
              <span>工号：</span>
              <span v-for="(item, index) in momjobnumbers" :key="index">{{ item }}<span
                  v-if="index != momjobnumbers.length - 1">、</span></span>
            </div>
            <div>
              <span>部件图号：</span>
              <span v-for="(item, index) in mompartsdrawingnumbers" :key="index">{{ item }}
                <span v-if="index != mompartsdrawingnumbers.length - 1">、</span></span>
            </div>
          </div>
          <div class="flex">
           
            <el-upload action :limit="1" :show-file-list="false" :http-request="getExcelyuancail"
              :file-list="fileListyuancail">
              <el-button class="btn" size="small">点击上传</el-button>
            </el-upload>
            <div> <el-button class="btn" style="margin-left:10px" @click="resultdownload" size="small">模版下载</el-button>
            </div>
          </div>
        </div>
        <div v-if="resultitle == '排料升版'">
          <el-tabs v-model="activeName" @tab-click="handleClick">
            <el-tab-pane label="落料单" name="first">
            </el-tab-pane>
            <el-tab-pane label="切法" name="second">
            </el-tab-pane>
            <el-tab-pane label="共用段" name="gyd">
            </el-tab-pane>
            <div v-loading="loading" v-show="activeName == 'first'" element-loading-text="加载中...">
              <el-table :data="blankingList_data" :header-cell-style="tableHeaderColor" border :height="resultheight"
                :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column align="center" type="index" label="序号" fixed="left" width="50">
                </el-table-column>
                <el-table-column align="center" prop="jobnumber" label="工号">
                </el-table-column>
                <el-table-column align="center" width="110" prop="partdrawingno" label="部件图号">
                </el-table-column>
                <el-table-column align="center" width="110" prop="componentdrawingno" label="零件号">
                </el-table-column>
                <el-table-column align="center" prop="elementdrawingno" label="元件图号">
                </el-table-column>
                <el-table-column align="center" prop="segmentnumber" label="段号">
                </el-table-column>
                <el-table-column align="center" prop="specification" label="规格">
                </el-table-column>
                <el-table-column align="center" width="160" prop="material" label="材质">
                </el-table-column>
                <el-table-column align="center" prop="blankinglength" label="下料长度">
                </el-table-column>
                <el-table-column align="center" prop="blankingnumber" label="下料数量">
                </el-table-column>
                <el-table-column align="center" width="120" prop="momleftweld" label="左侧焊口">
                  <template slot-scope="{row}">
                    <el-input v-model="row.momleftweld" placeholder="请输入内容"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="120" prop="momleftchamfer" label="左倒角">
                  <template slot-scope="{row}">
                    <el-input v-model="row.momleftchamfer" placeholder="请输入内容"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="120" prop="momleftinsideboring" label="左内镗">
                  <template slot-scope="{row}">
                    <el-input v-model="row.momleftinsideboring" placeholder="请输入"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="120" prop="momrightchamfer" label="右倒角">
                  <template slot-scope="{row}">
                    <el-input v-model="row.momrightchamfer" placeholder="请输入内容"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="120" prop="momrightinsideboring" label="右内镗">
                  <template slot-scope="{row}">
                    <el-input v-model="row.momrightinsideboring" placeholder="请输入"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="120" prop="momleftpolish" label="左磨光">
                  <template slot-scope="{row}">
                    <el-input v-model="row.momleftpolish" placeholder="请输入"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="120" prop="momrightpolish" label="右磨光">
                  <template slot-scope="{row}">
                    <el-input v-model="row.momrightpolish" placeholder="请输入"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="120" prop="momleftnecking" label="左缩口">
                  <template slot-scope="{row}">
                    <el-input v-model="row.momleftnecking" placeholder="请输入"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="120" prop="momrightnecking" label="右缩口">
                  <template slot-scope="{row}">
                    <el-input v-model="row.momrightnecking" placeholder="请输入"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="120" prop="momrightweld" label="右侧焊口">
                  <template slot-scope="{row}">
                    <el-input v-model="row.momrightweld" placeholder="请输入"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="100" prop="mombendnumber" label="弯头数">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momextrusionnumber" label="挤压数">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momishandbend" label="是否手弯">
                  <!-- <template slot-scope="{row}">
                  <span v-if="row.momishandbend==1">手弯</span>
                  <span v-else>机弯</span>
              </template> -->
                </el-table-column>
                <el-table-column align="center" width="100" prop="mombendradius" label="弯管半径">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momballdiameter" label="通球直径">
                </el-table-column>
                <!-- <el-table-column align="center" width="100" prop="momWeldType" label="焊缝类型">
            </el-table-column> -->

                <el-table-column align="center" width="120" prop="momremark" label="备注">
                  <template slot-scope="{row}">
                    <el-input v-model="row.momremark" placeholder="备注"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="120" prop="tubepaneldrawingno" label="管屏图号">
                  <template slot-scope="{row}">
                    <el-input v-model="row.tubepaneldrawingno" placeholder="请输入"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="100" prop="momisspacebend" label="是否空间弯">
                  <template slot-scope="{row}">
                    <el-tag type="success" effect="dark" v-if="row.momisspacebend == 1">是</el-tag>
                    <el-tag type="warning" effect="dark" v-else>否</el-tag>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="80" prop="momisouterring" label="是否外圈">
                  <template slot-scope="{row}">
                    <el-tag type="success" effect="dark" v-if="row.momisouterring == 1">是</el-tag>
                    <el-tag type="warning" effect="dark" v-else>否</el-tag>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="80" prop="momisinnerring" label="是否内圈">
                  <!-- <template slot-scope="{row}">
                <el-tag type="success" effect="dark" v-if="row.momisinnerring==1">是</el-tag>
                <el-tag type="warning" effect="dark"  v-else>否</el-tag>
              </template> -->
                </el-table-column>
                <el-table-column align="center" width="80" prop="momweldingdirection" label="焊接方向">
                  <template slot-scope="{row}">
                    <!-- <span>{{ row.momweldingdirection||'-'}}</span> -->
                    <el-tag type="warning" effect="dark" v-if="row.momweldingdirection == 1">反</el-tag>
                    <el-tag type="success" effect="dark" v-else>正</el-tag>
                  </template>
                </el-table-column>

              </el-table>
            </div>
            <div v-loading="loading" v-show="activeName == 'second'" element-loading-text="加载中...">
              <el-table :data="Cuttingmethod" :header-cell-style="tableHeaderColor" border :height="resultheight"
                :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column align="center" type="index" label="序号" fixed="left" width="50">
                </el-table-column>
                <el-table-column align="center" prop="materiallength" label="用料长度">
                </el-table-column>
                <el-table-column align="center" prop="materialnumber" label="用料数量">
                </el-table-column>
                <el-table-column align="center" prop="material" label="材质">
                </el-table-column>
                <el-table-column align="center" prop="specification" label="规格">
                </el-table-column>
                <el-table-column align="center" prop="length1" label="长度1">
                </el-table-column>
                <el-table-column align="center" prop="number1" label="数量1">
                </el-table-column>
                <el-table-column align="center" prop="length2" label="长度2">
                </el-table-column>
                <el-table-column align="center" prop="number2" label="数量2">
                </el-table-column>
                <el-table-column align="center" prop="length3" label="长度3">
                </el-table-column>
                <el-table-column align="center" prop="number3" label="数量3">
                </el-table-column>
                <el-table-column align="center" prop="length4" label="长度4">
                </el-table-column>
                <el-table-column align="center" prop="number4" label="数量4">
                </el-table-column>
                <el-table-column align="center" prop="length5" label="长度5">
                </el-table-column>
                <el-table-column align="center" prop="number5" label="数量5">
                </el-table-column>
                <el-table-column align="center" prop="length6" label="长度6">
                </el-table-column>
                <el-table-column align="center" prop="number6" label="数量6">
                </el-table-column>
              </el-table>
            </div>
            <div v-loading="loading" v-show="activeName == 'gyd'" element-loading-text="加载中...">
              <el-table :data="Sharedsegmentdata" :header-cell-style="tableHeaderColor" border :height="resultheight"
                :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column align="center" type="index" label="序号" width="50">
                </el-table-column>
                <el-table-column align="center" width="100" prop="jobnumber" label="工号">
                </el-table-column>
                <el-table-column align="center" width="110" prop="partdrawingno" label="部件图号">
                </el-table-column>
                <el-table-column align="center" width="110" prop="componentdrawingno" label="零件号">
                </el-table-column>
                <el-table-column align="center" width="120" prop="elementdrawingno" label="元件图号">
                </el-table-column>
                <el-table-column align="center" width="120" prop="continuoussegmentnumber" label="连续段号">
                </el-table-column>
                <el-table-column align="center" width="100" prop="specification" label="规格">
                </el-table-column>
                <el-table-column align="center" width="160" prop="material" label="材质">
                </el-table-column>
                <el-table-column align="center" prop="blankinglength" label="长度">
                </el-table-column>
                <el-table-column align="center" prop="momleftchamfer" label="左倒角">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momrightchamfer" label="右倒角">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momleftpolish" label="左磨光">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momrightpolish" label="右磨光">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momleftinsideboring" label="左内镗">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momrightinsideboring" label="右内镗">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momleftweld" label="左侧焊口">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momrightweld" label="右侧焊口">
                </el-table-column>
                <el-table-column align="center" width="100" prop="mombendnumber" label="弯头数">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momextrusionnumber" label="挤压数">
                </el-table-column>
                <el-table-column align="center" width="100" prop="mombendradius" label="弯曲半径">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momweldwallthickness" label="焊口壁厚">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momdesignquantity" label="设计数量">
                </el-table-column>
                <el-table-column align="center" width="120" prop="momshareddesignquantity" label="共用设计总量">
                </el-table-column>
              </el-table>
            </div>
          </el-tabs>
        </div>
        <!-- 表格主体 -->
        <div v-else>
          <el-tabs v-model="activeName1">
            <el-tab-pane label="结果导入" name="first">
            </el-tab-pane>
            <el-tab-pane label="共用段" name="gyd">
            </el-tab-pane>
          </el-tabs>
          <div v-loading="loading" v-show="activeName1 == 'first'" element-loading-text="加载中...">
            <el-table :data="blankingList_data" :header-cell-style="tableHeaderColor" border :height="resultheight"
              :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
              <el-table-column align="center" type="index" label="序号" fixed="left" width="50">
              </el-table-column>
              <el-table-column align="center" prop="jobnumber" label="工号">
              </el-table-column>
              <el-table-column align="center" width="110" prop="partdrawingno" label="部件图号">
              </el-table-column>
              <el-table-column align="center" width="110" prop="componentdrawingno" label="零件号">
              </el-table-column>
              <el-table-column align="center" prop="elementdrawingno" label="元件图号">
              </el-table-column>
              <el-table-column align="center" prop="segmentnumber" label="段号">
              </el-table-column>
              <el-table-column align="center" prop="specification" label="规格">
              </el-table-column>
              <el-table-column align="center" width="160" prop="material" label="材质">
              </el-table-column>
              <el-table-column align="center" prop="blankinglength" label="下料长度">
              </el-table-column>
              <el-table-column align="center" prop="blankingnumber" label="下料数量">
              </el-table-column>
              <el-table-column align="center" width="120" prop="momleftweld" label="左侧焊口">
                <template slot-scope="{row}">
                  <el-input v-model="row.momleftweld" placeholder="请输入内容"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" width="120" prop="momleftchamfer" label="左倒角">
                <template slot-scope="{row}">
                  <el-input v-model="row.momleftchamfer" placeholder="请输入内容"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" width="120" prop="momleftinsideboring" label="左内镗">
                <template slot-scope="{row}">
                  <el-input v-model="row.momleftinsideboring" placeholder="请输入"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" width="120" prop="momrightchamfer" label="右倒角">
                <template slot-scope="{row}">
                  <el-input v-model="row.momrightchamfer" placeholder="请输入内容"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" width="120" prop="momrightinsideboring" label="右内镗">
                <template slot-scope="{row}">
                  <el-input v-model="row.momrightinsideboring" placeholder="请输入"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" width="120" prop="momleftpolish" label="左磨光">
                <template slot-scope="{row}">
                  <el-input v-model="row.momleftpolish" placeholder="请输入"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" width="120" prop="momrightpolish" label="右磨光">
                <template slot-scope="{row}">
                  <el-input v-model="row.momrightpolish" placeholder="请输入"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" width="120" prop="momleftnecking" label="左缩口">
                <template slot-scope="{row}">
                  <el-input v-model="row.momleftnecking" placeholder="请输入"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" width="120" prop="momrightnecking" label="右缩口">
                <template slot-scope="{row}">
                  <el-input v-model="row.momrightnecking" placeholder="请输入"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" width="120" prop="momrightweld" label="右侧焊口">
                <template slot-scope="{row}">
                  <el-input v-model="row.momrightweld" placeholder="请输入"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" width="100" prop="mombendnumber" label="弯头数">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momextrusionnumber" label="挤压数">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momishandbend" label="是否手弯">
                <!-- <template slot-scope="{row}">
                  <span v-if="row.momishandbend==1">手弯</span>
                  <span v-else>机弯</span>
              </template> -->
              </el-table-column>
              <el-table-column align="center" width="100" prop="mombendradius" label="弯管半径">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momballdiameter" label="通球直径">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momWeldType" label="焊缝类型">
              </el-table-column>
              <el-table-column align="center" width="120" prop="momremark" label="备注">
                <template slot-scope="{row}">
                  <el-input v-model="row.momremark" placeholder="备注"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" width="120" prop="tubepaneldrawingno" label="管屏图号">
                <template slot-scope="{row}">
                  <el-input v-model="row.tubepaneldrawingno" placeholder="请输入"></el-input>
                </template>
              </el-table-column>
              <el-table-column align="center" width="100" prop="momisspacebend" label="是否空间弯">
                <template slot-scope="{row}">
                  <el-tag type="success" effect="dark" v-if="row.momisspacebend == 1">是</el-tag>
                  <el-tag type="warning" effect="dark" v-else>否</el-tag>
                </template>
              </el-table-column>
              <el-table-column align="center" width="80" prop="momisouterring" label="是否外圈">
                <template slot-scope="{row}">
                  <el-tag type="success" effect="dark" v-if="row.momisouterring == 1">是</el-tag>
                  <el-tag type="warning" effect="dark" v-else>否</el-tag>
                </template>
              </el-table-column>
              <el-table-column align="center" width="80" prop="momisinnerring" label="是否内圈">
                <!-- <template slot-scope="{row}">
                <el-tag type="success" effect="dark" v-if="row.momisinnerring==1">是</el-tag>
                <el-tag type="warning" effect="dark"  v-else>否</el-tag>
              </template> -->
              </el-table-column>
              <el-table-column align="center" width="80" prop="momweldingdirection" label="焊接方向">
                <template slot-scope="{row}">
                  <!-- <span>{{ row.momweldingdirection||'-'}}</span> -->
                  <el-tag type="warning" effect="dark" v-if="row.momweldingdirection == 1">反</el-tag>
                  <el-tag type="success" effect="dark" v-else>正</el-tag>
                </template>
              </el-table-column>

            </el-table>
          </div>
          <div v-loading="loading" v-show="activeName1 == 'gyd'" element-loading-text="加载中...">
            <el-table :data="Sharedsegmentdata" :header-cell-style="tableHeaderColor" border :height="resultheight"
              :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
              <el-table-column align="center" type="index" label="序号" width="50">
              </el-table-column>
              <el-table-column align="center" width="100" prop="jobnumber" label="工号">
              </el-table-column>
              <el-table-column align="center" width="110" prop="partdrawingno" label="部件图号">
              </el-table-column>
              <el-table-column align="center" width="110" prop="componentdrawingno" label="零件号">
              </el-table-column>
              <el-table-column align="center" width="120" prop="elementdrawingno" label="元件图号">
              </el-table-column>
              <el-table-column align="center" width="120" prop="continuoussegmentnumber" label="连续段号">
              </el-table-column>
              <el-table-column align="center" width="100" prop="specification" label="规格">
              </el-table-column>
              <el-table-column align="center" width="160" prop="material" label="材质">
              </el-table-column>
              <el-table-column align="center" prop="blankinglength" label="长度">
              </el-table-column>
              <el-table-column align="center" prop="momleftchamfer" label="左倒角">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momrightchamfer" label="右倒角">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momleftpolish" label="左磨光">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momrightpolish" label="右磨光">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momleftinsideboring" label="左内镗">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momrightinsideboring" label="右内镗">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momleftweld" label="左侧焊口">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momrightweld" label="右侧焊口">
              </el-table-column>
              <el-table-column align="center" width="100" prop="mombendnumber" label="弯头数">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momextrusionnumber" label="挤压数">
              </el-table-column>
              <el-table-column align="center" width="100" prop="mombendradius" label="弯管半径">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momweldwallthickness" label="焊口壁厚">
              </el-table-column>
              <el-table-column align="center" width="100" prop="momdesignquantity" label="设计数量">
              </el-table-column>
              <el-table-column align="center" width="120" prop="momshareddesignquantity" label="共用设计总量">
              </el-table-column>
            </el-table>
          </div>
        </div>
      </div>
      <span slot="footer">
        <el-button type="primary" size="small" :disabled="disabled" @click="rawmaterialshow_close">取 消</el-button>
        <el-button type="primary" :disabled="disabled" size="small" @click="rawmaterialshow_save(1)">保 存</el-button>
      </span>
    </el-dialog>

    <!-- 排料预览弹窗 -->
    <el-dialog title="排料预览" top="4vh" :visible.sync="modal_show" width="90%" :before-close="cancellation"
      :close-on-click-modal="false" :show-close="true" right>
      <div style="position: absolute;top: 22px;left: 25px;">
        <el-button class="btn" @click="exportExcel" :disabled="disabled">导出排料结果</el-button>
      </div>
      <div class="flex" style="padding-bottom: 10px;">
        <div>
          <span style="font-weight: 600;">工号：</span>
          <span v-for="(item, index) in momjobnumbers" :key="index">{{ item }}<span
              v-if="index != momjobnumbers.length - 1">、</span></span>
        </div>
        <div style="padding-left: 10px;">
          <span style="font-weight: 600;">部件图号：</span>
          <span v-for="(item, index) in mompartsdrawingnumbers" :key="index">{{ item }}
            <span v-if="index != mompartsdrawingnumbers.length - 1">、</span></span>
        </div>
      </div>
      <el-tabs type="border-card">
        <el-tab-pane label="落料单">
          <div v-loading="loading" element-loading-text="加载中...">
            <el-table :data="blankingList" :header-cell-style="tableHeaderColor" id="out-table2" border :height="resultheight"
              :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
              <!-- <el-table-column align="center" type="index" label="序号" width="50">
            </el-table-column> -->
              <el-table-column align="center" prop="jobnumber" label="工号">
              </el-table-column>
              <el-table-column align="center" width="110" prop="partdrawingno" label="部件图号">
              </el-table-column>
              <el-table-column align="center" width="110" prop="componentdrawingno" label="零件图号">
              </el-table-column>
              <el-table-column align="center" prop="elementdrawingno" label="元件图号">
              </el-table-column>
              <el-table-column align="center" prop="segmentnumber" label="段号">
              </el-table-column>
              <el-table-column align="center" width="160" prop="material" label="材质">
              </el-table-column>
              <el-table-column align="center" prop="specification" label="规格">
              </el-table-column>
              <el-table-column align="center" prop="blankinglength" label="下料长度">
              </el-table-column>
              <el-table-column align="center" prop="blankingnumber" label="下料数量">
              </el-table-column>
              <el-table-column align="center" prop="tubepaneldrawingno" label="管屏图号">
              </el-table-column>
              <el-table-column :show-overflow-tooltip='true' width="100" align="center" prop="mompljlbid"
                label="排料主表id">
              </el-table-column>
            </el-table>
          </div>
        </el-tab-pane>
        <el-tab-pane label="切法">
          <div v-loading="loading" element-loading-text="加载中...">
            <el-table :header-cell-style="tableHeaderColor" :data="Discharge_results_data" border id="out-table1"
              :height="resultheight" :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
              <el-table-column type="index" label="序号" align="center" width="50">
              </el-table-column>
              <!-- 用料长度 -->
              <el-table-column prop="materiallength" align="center" label="用料长度" width="80">
              </el-table-column>
              <el-table-column prop="materialnumber" align="center" label="用料数量" width="80">
              </el-table-column>
              <el-table-column prop="material" align="center" label="材质" width="120">
              </el-table-column>
              <el-table-column prop="specification" align="center" label="规格">
              </el-table-column>
              <el-table-column prop="length1" align="center" label="长度1">
              </el-table-column>
              <el-table-column prop="number1" align="center" label="数量1">
              </el-table-column>
              <el-table-column prop="length2" align="center" label="长度2">
              </el-table-column>
              <el-table-column prop="number2" align="center" label="数量2">
              </el-table-column>
              <el-table-column prop="length3" align="center" label="长度3">
              </el-table-column>
              <el-table-column prop="number3" align="center" label="数量3">
              </el-table-column>
              <el-table-column prop="length4" align="center" label="长度4">
              </el-table-column>
              <el-table-column prop="number4" align="center" label="数量4">
              </el-table-column>
              <el-table-column prop="length5" align="center" label="长度5">
              </el-table-column>
              <el-table-column prop="number5" align="center" label="数量5">
              </el-table-column>
              <el-table-column prop="length6" align="center" label="长度6">
              </el-table-column>
              <el-table-column prop="number6" align="center" label="数量6">
              </el-table-column>
              <el-table-column prop="mergelength" align="center" label="合计总长">
              </el-table-column>
              <!-- <el-table-column v-for="(val, k) in Discharge_format" width="70" :key="k" :prop="k" :label="k">
              </el-table-column> -->
            </el-table>
          </div>
        </el-tab-pane>
      </el-tabs>
      <span slot="footer" class="dialog-footer">
        <el-button type="primary" size="mini" @click="cancellation(1)">取 消</el-button>
        <el-button type="primary" size="mini" @click="saveclick(1)">确 定</el-button>
      </span>
    </el-dialog>

    <!-- 问题列表 -->
    <el-dialog title="问题分解" top="4vh" :visible.sync="problem_show" width="97%" :before-close="cancellationclose"
      :close-on-click-modal="false" :show-close="true" center>
      <div v-loading="loading" element-loading-text="加载中...">
        <div class="flex" style="justify-content: space-between;padding-bottom: 10px;">
          <div class="flex" >
          <div>
            <span>工号：</span>
            <span v-for="(item, index) in momjobnumbers" :key="index">{{ item }}<span
                v-if="index != momjobnumbers.length - 1">、</span></span>
          </div>
          <div style="padding-left: 10px;">
            <span>部件图号：</span>
            <span v-for="(item, index) in mompartsdrawingnumbers" :key="index">{{ item }}
              <span v-if="index != mompartsdrawingnumbers.length - 1">、</span></span>
          </div>
        </div>
        <div class="flex buttons">
              <div >
            <el-button type="primary" :disabled="!problemListform.id" size="mini"
              @click="discharge_reault_change(1)">问题查看</el-button>
          </div>
          <div >
            <el-button type="primary" :disabled="!problemListform.id" size="mini"
              @click="discharge_reault_change(2)">结果查看</el-button>
          </div>
          <div >
            <el-button type="primary" :disabled="!problemListform.id" size="mini"
              @click="discharge_reault_change(3)">获取排料结果</el-button>
          </div>
          <div >
            <el-button type="success" size="mini" @click="downloadAllJsonResults" 
              :disabled="!hasSuccessfulResults">下载所有结果</el-button>
          </div>
          <div >
            <el-upload action :limit="1" ref="manualResultUploadRef" :show-file-list="false" 
              :http-request="handleManualResultUpload" :file-list="manualResultFileList"
              accept=".xls,.xlsx" style="display: inline-block;">
              <el-button type="warning" size="mini"
                :disabled="!problemListform.id">
                人工结果导入
              </el-button>
            </el-upload>
          </div>
          <div >
            <el-button type="primary" size="mini" @click="download">模版下载</el-button>
          </div>
        </div>
        </div>
          <el-table :data="problemList" @row-click="handleRowClick_mater" :header-cell-style="tableHeaderColor" border
            height="68vh" :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
            <el-table-column width="50" label="选择" align="center">
              <template slot-scope="{ row }">
                <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
              </template>
            </el-table-column>
            <el-table-column align="center" type="index" label="序号" width="50">
            </el-table-column>
            <el-table-column align="center" prop="mommaterial" label="材质">
            </el-table-column>
            <el-table-column align="center" prop="momoutsidediameter" label="外径">
            </el-table-column>
            <el-table-column align="center" prop="momwallthickness" label="壁厚">
            </el-table-column>
            <el-table-column align="center" prop="Feedratio" label="供料比">
            </el-table-column>
            <el-table-column align="center" prop="momsubmittime" label="提交时间">
            </el-table-column>
            <el-table-column align="center" prop="momcalculatetime" label="计算完成时间">
            </el-table-column>
              <el-table-column align="center" prop="Calculationduration" label="计算时长">
            </el-table-column>
            <el-table-column align="center" prop="momsubmitstatus" label="是否提交">
              <template slot-scope="{row}">
                <el-tag type="info" effect="dark" v-if="row.momsubmitstatus == '-1'">待导入</el-tag>
                <el-tag type="warning" effect="dark"
                  v-else-if="row.momsubmitstatus == '0' || row.momsubmitstatus == null">否</el-tag>
                <el-tag type="success" effect="dark" v-else>是</el-tag>
              </template>
            </el-table-column>
            <el-table-column align="center" prop="momcalculatestatus" label="是否计算">
              <template slot-scope="{row}">
                <!-- <span>{{ row.momcalculatestatus==0?'否':'是' }}</span> -->
                <el-tag type="info" effect="dark" v-if="row.momcalculatestatus == '-1'">待导入</el-tag>
                <el-tag type="warning" effect="dark"
                  v-else-if="row.momcalculatestatus == '0' && row.momsubmitstatus == '0'">未计算</el-tag>
                <el-tag type="" effect="dark"
                  v-else-if="row.momcalculatestatus == '0' && row.momsubmitstatus == '1'">计算中</el-tag>
                <el-tag type="success" effect="dark"
                  v-else-if="row.momcalculatestatus == '1' && row.momsubmitstatus == '1'">已计算</el-tag>
                <el-tag type="danger" effect="dark" v-else-if="row.momcalculatestatus == '2'">计算失败</el-tag>
              </template>
            </el-table-column>
            <el-table-column align="center" prop="momimportstatus" label="是否导入">
              <template slot-scope="{row}">
                <!-- <span>{{ row.momimportstatus=='0'||row.momimportstatus==null?'否':'是' }}</span> -->
                <el-tag type="warning" effect="dark"
                  v-if="row.momimportstatus == '0' || row.momimportstatus == null">否</el-tag>
                <el-tag type="success" effect="dark" v-else>是</el-tag>
              </template>
            </el-table-column>

            <el-table-column align="center" prop="specification" width="320" label="操作">
              <template slot-scope="{row}">
                <div class="flex" style="justify-content: center; flex-wrap: nowrap;">
                  <!-- 待导入数据的操作 -->
                  <template v-if="row.momsubmitstatus == '-1'">
                    <el-button type="success" size="mini" 
                      @click="resubmitProblem(row)">导入并提交</el-button>
                  </template>
                  <!-- 已有问题的操作 -->
                  <template v-else>
                    <el-button type="primary" size="mini" :disabled="row.momsubmitstatus == 1"
                      @click="problem_decomposition(row, 1)">提交排料</el-button>
                    <el-upload action :limit="1" ref="rawmateriauploadref2" style="width:100px" :show-file-list="false"
                      :http-request="rawmaterialExcel2" :file-list="rawmaterialfileList2">
                      <el-button @click="problem_decomposition(row, 4)" :disabled="row.momimportstatus == '1'"
                        size="small">结果导入</el-button>
                    </el-upload>
                    <el-button type="warning" size="mini" 
                      @click="resubmitProblem(row)"
                      style="margin-left: 5px;">重排</el-button>
                  </template>
                </div>
              </template>
            </el-table-column>
          </el-table>
        <div style="width:100%;margin:auto;text-align: center;padding-top: 10px">
          <span slot="footer" class="dialog-footer">
            <el-button type="primary" size="mini" :disabled="disabled" @click="cancellation(2)">重 排</el-button>
            <el-button type="success" size="mini" :disabled="disabled" @click="openMaterialScheduleDialog">生成排料单</el-button>
          </span>
        </div>
      </div>
    </el-dialog>
    
    <!-- 排料单生成对话框 -->
    <el-dialog title="生成排料单" :visible.sync="materialScheduleDialogVisible" width="95%" top="2vh"
      :close-on-click-modal="false" :show-close="true" center>
      <div v-loading="scheduleLoading" element-loading-text="正在加载数据...">
        <!-- 基本信息区 -->
        <div class="schedule-header" style="margin-bottom: 15px; padding: 10px; background: #f5f7fa; border-radius: 4px;">
          <el-row :gutter="20">
            <el-col :span="6"><strong>工号：</strong>{{ momjobnumbers.join('、') }}</el-col>
            <el-col :span="6"><strong>部件图号：</strong>{{ scheduleProjectNo }}</el-col>
            <el-col :span="6"><strong>零件数量：</strong>{{ schedulePartList.length }} 个</el-col>
            <el-col :span="6"><strong>材质规格数：</strong>{{ scheduleResultSummary.length }} 种</el-col>
          </el-row>
        </div>

        <el-tabs v-model="scheduleActiveTab">
          <!-- Tab1: 排料结果汇总 -->
          <el-tab-pane label="排料结果汇总" name="results">
            <el-table :data="scheduleResultSummary" border height="350px" 
              :header-cell-style="tableHeaderColor">
              <el-table-column type="index" label="序号" width="60" align="center"></el-table-column>
              <el-table-column prop="material" label="材质" width="150"></el-table-column>
              <el-table-column prop="spec" label="规格" width="120"></el-table-column>
              <el-table-column prop="source" label="数据来源" width="100">
                <template slot-scope="{row}">
                  <el-tag :type="row.source === '算法' ? 'success' : 'warning'" size="small">
                    {{ row.source }}
                  </el-tag>
                </template>
              </el-table-column>
              <el-table-column prop="patternCount" label="拼接方案数" width="100" align="center"></el-table-column>
              <el-table-column prop="cuttingCount" label="切法数" width="80" align="center"></el-table-column>
              <el-table-column prop="totalParts" label="涉及零件数" width="100" align="center"></el-table-column>
              <el-table-column prop="status" label="状态" width="100">
                <template slot-scope="{row}">
                  <el-tag :type="row.status === 'ready' ? 'success' : 'danger'" size="small">
                    {{ row.status === 'ready' ? '就绪' : '缺失' }}
                  </el-tag>
                </template>
              </el-table-column>
            </el-table>
          </el-tab-pane>

          <!-- Tab2: 手氩选择（4级联动选择，与CAD版本一致） -->
          <el-tab-pane label="手氩选择" name="argon">
            <div style="margin-bottom: 10px;">
              <el-alert title="提示：默认所有段为'机焊'，勾选的段将设为'手氩'（与CAD版本逻辑一致）" 
                type="info" :closable="false" show-icon></el-alert>
            </div>
            
            <!-- 4级联动选择面板 -->
            <el-row :gutter="10" style="height: 320px;">
              <!-- 第1列：零件号 -->
              <el-col :span="6">
                <div class="argon-panel">
                  <div class="argon-panel-header">1. 选择零件</div>
                  <div class="argon-list-container">
                    <el-scrollbar style="height: 100%;">
                      <div v-for="partNo in argonPartList" :key="partNo"
                        :class="['argon-list-item', { 'active': argonSelectedPart === partNo }]"
                        @click="onArgonPartSelect(partNo)">
                        {{ partNo }}
                      </div>
                      <div v-if="argonPartList.length === 0" class="argon-empty">暂无数据</div>
                    </el-scrollbar>
                  </div>
                </div>
              </el-col>
              
              <!-- 第2列：图号(NO) -->
              <el-col :span="4">
                <div class="argon-panel">
                  <div class="argon-panel-header">2. 选择图号</div>
                  <div class="argon-list-container">
                    <el-scrollbar style="height: 100%;">
                      <div v-for="elementNo in argonElementList" :key="elementNo"
                        :class="['argon-list-item', { 'active': argonSelectedElement === elementNo }]"
                        @click="onArgonElementSelect(elementNo)">
                        {{ elementNo }}
                      </div>
                      <div v-if="argonElementList.length === 0" class="argon-empty">请先选择零件</div>
                    </el-scrollbar>
                  </div>
                </div>
              </el-col>
              
              <!-- 第3列：材质规格 -->
              <el-col :span="7">
                <div class="argon-panel">
                  <div class="argon-panel-header">3. 选择材质规格</div>
                  <div class="argon-list-container">
                    <el-scrollbar style="height: 100%;">
                      <div v-for="matSpec in argonMaterialSpecList" :key="matSpec"
                        :class="['argon-list-item', { 'active': argonSelectedMaterialSpec === matSpec }]"
                        @click="onArgonMaterialSpecSelect(matSpec)">
                        {{ matSpec }}
                      </div>
                      <div v-if="argonMaterialSpecList.length === 0" class="argon-empty">请先选择图号</div>
                    </el-scrollbar>
                  </div>
                </div>
              </el-col>
              
              <!-- 第4列：段（可多选勾选） -->
              <el-col :span="7">
                <div class="argon-panel">
                  <div class="argon-panel-header" style="color: #67c23a;">4. 勾选手氩段</div>
                  <div class="argon-list-container">
                    <el-scrollbar style="height: 100%;">
                      <el-checkbox-group v-model="argonSelectedSegments" @change="onArgonSegmentChange">
                        <div v-for="segment in argonSegmentList" :key="segment.key"
                          class="argon-checkbox-item">
                          <el-checkbox :label="segment.key">
                            段{{ segment.segmentNo }} | {{ segment.length.toFixed(1) }}mm
                          </el-checkbox>
                        </div>
                      </el-checkbox-group>
                      <div v-if="argonSegmentList.length === 0" class="argon-empty">请先选择材质规格</div>
                    </el-scrollbar>
                  </div>
                </div>
              </el-col>
            </el-row>
            
            <!-- 已选择手氩段统计 -->
            <div style="margin-top: 10px; padding: 10px; background: #f0f9eb; border-radius: 4px; border: 1px solid #e1f3d8;">
              <el-row>
                <el-col :span="12">
                  <span style="color: #67c23a; font-weight: bold;">
                    <i class="el-icon-check"></i> 
                    已选择手氩段：{{ argonSelectedSegments.length }} 个
                  </span>
                </el-col>
                <el-col :span="12" style="text-align: right;">
                  <el-button size="mini" type="text" @click="clearAllArgonSelections">清空所有选择</el-button>
                  <el-button size="mini" type="text" @click="showArgonSummary">查看选择汇总</el-button>
                </el-col>
              </el-row>
            </div>
          </el-tab-pane>

          <!-- Tab3: 零件几何数据 -->
          <el-tab-pane label="零件几何数据" name="geometry">
            <el-table :data="schedulePartList" border height="350px" 
              :header-cell-style="tableHeaderColor">
              <el-table-column type="index" label="序号" width="60" align="center"></el-table-column>
              <el-table-column prop="partNo" label="零件号" width="180"></el-table-column>
              <el-table-column prop="pipeCount" label="管段数" width="80" align="center"></el-table-column>
              <el-table-column prop="material" label="材质" width="150"></el-table-column>
              <el-table-column prop="spec" label="规格" width="100"></el-table-column>
              <el-table-column prop="totalLength" label="总长度(mm)" width="120" align="center"></el-table-column>
              <el-table-column prop="geoDataStatus" label="几何数据" width="100">
                <template slot-scope="{row}">
                  <el-tag :type="row.geoDataStatus === 'loaded' ? 'success' : (row.geoDataStatus === 'loading' ? '' : 'danger')" size="small">
                    {{ row.geoDataStatus === 'loaded' ? '已加载' : (row.geoDataStatus === 'loading' ? '加载中' : '未加载') }}
                  </el-tag>
                </template>
              </el-table-column>
            </el-table>
          </el-tab-pane>
        </el-tabs>
      </div>

      <span slot="footer" class="dialog-footer">
        <el-button @click="materialScheduleDialogVisible = false">取 消</el-button>
        <el-button type="info" icon="el-icon-view" @click="openDebugWindow">调试窗口</el-button>
        <el-button type="warning" @click="refreshScheduleData">刷新数据</el-button>
        <el-button type="primary" 
          :disabled="!canGenerateSchedule"
          @click="generateScheduleExcel">生成排料单</el-button>
      </span>
    </el-dialog>
    
    <!-- 调试窗口 -->
    <el-dialog title="调试信息窗口" :visible.sync="debugWindowVisible" width="90%" top="3vh"
      :close-on-click-modal="false" :show-close="true" center>
      <div style="margin-bottom: 15px;">
        <el-button-group>
          <el-button size="small" type="primary" icon="el-icon-document-copy" @click="copyAllLogs">复制全部</el-button>
          <el-button size="small" type="success" icon="el-icon-download" @click="exportLogs">导出JSON</el-button>
          <el-button size="small" type="warning" icon="el-icon-delete" @click="clearLogs">清空日志</el-button>
          <el-button size="small" icon="el-icon-refresh" @click="refreshLogs">刷新</el-button>
        </el-button-group>
        <div style="float: right;">
          <el-tag type="info" size="small">共 {{ debugLogs.length }} 条日志</el-tag>
        </div>
      </div>
      
      <el-tabs v-model="debugActiveTab">
        <!-- Tab1: 全部日志 -->
        <el-tab-pane label="全部日志" name="all">
          <div style="height: 60vh; overflow-y: auto; background: #1e1e1e; color: #d4d4d4; padding: 15px; font-family: 'Consolas', 'Monaco', monospace; font-size: 12px; border-radius: 4px;">
            <div v-for="(log, index) in debugLogs" :key="index" 
              :style="{ 
                marginBottom: '8px', 
                padding: '5px 10px', 
                borderRadius: '3px',
                backgroundColor: getLogBgColor(log.level),
                borderLeft: `3px solid ${getLogColor(log.level)}`
              }">
              <div style="display: flex; align-items: center; margin-bottom: 3px;">
                <el-tag :type="getLogTagType(log.level)" size="mini" style="margin-right: 8px;">
                  {{ log.level }}
                </el-tag>
                <span style="color: #858585; font-size: 11px;">{{ formatTime(log.timestamp) }}</span>
                <span style="margin-left: 10px; color: #4ec9b0; font-weight: bold;">{{ log.category }}</span>
              </div>
              <div style="white-space: pre-wrap; word-break: break-all; color: #d4d4d4;">
                {{ formatLogMessage(log) }}
              </div>
              <div v-if="log.data" style="margin-top: 5px; padding: 8px; background: #252526; border-radius: 3px; overflow-x: auto;">
                <pre style="margin: 0; color: #ce9178; font-size: 11px;">{{ formatLogData(log.data) }}</pre>
              </div>
            </div>
            <div v-if="debugLogs.length === 0" style="text-align: center; color: #858585; padding: 50px;">
              暂无日志记录
            </div>
          </div>
        </el-tab-pane>
        
        <!-- Tab2: 错误日志 -->
        <el-tab-pane label="错误日志" name="error">
          <div style="height: 60vh; overflow-y: auto; background: #1e1e1e; color: #d4d4d4; padding: 15px; font-family: 'Consolas', 'Monaco', monospace; font-size: 12px; border-radius: 4px;">
            <div v-for="(log, index) in errorLogs" :key="index" 
              :style="{ 
                marginBottom: '8px', 
                padding: '5px 10px', 
                borderRadius: '3px',
                backgroundColor: '#3a1f1f',
                borderLeft: '3px solid #f48771'
              }">
              <div style="display: flex; align-items: center; margin-bottom: 3px;">
                <el-tag type="danger" size="mini" style="margin-right: 8px;">ERROR</el-tag>
                <span style="color: #858585; font-size: 11px;">{{ formatTime(log.timestamp) }}</span>
                <span style="margin-left: 10px; color: #4ec9b0; font-weight: bold;">{{ log.category }}</span>
              </div>
              <div style="white-space: pre-wrap; word-break: break-all; color: #d4d4d4;">
                {{ formatLogMessage(log) }}
              </div>
              <div v-if="log.data" style="margin-top: 5px; padding: 8px; background: #252526; border-radius: 3px; overflow-x: auto;">
                <pre style="margin: 0; color: #ce9178; font-size: 11px;">{{ formatLogData(log.data) }}</pre>
              </div>
            </div>
            <div v-if="errorLogs.length === 0" style="text-align: center; color: #858585; padding: 50px;">
              暂无错误日志
            </div>
          </div>
        </el-tab-pane>
        
        <!-- Tab3: API请求 -->
        <el-tab-pane label="API请求" name="api">
          <el-table :data="apiLogs" border height="60vh" size="small" 
            :header-cell-style="{background: '#f5f7fa', color: '#606266'}">
            <el-table-column type="index" label="序号" width="60" align="center"></el-table-column>
            <el-table-column prop="method" label="方法" width="80" align="center">
              <template slot-scope="{row}">
                <el-tag :type="row.method === 'GET' ? 'success' : 'primary'" size="mini">
                  {{ row.method }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="url" label="URL" min-width="300" show-overflow-tooltip></el-table-column>
            <el-table-column prop="status" label="状态" width="80" align="center">
              <template slot-scope="{row}">
                <el-tag :type="getStatusTagType(row.status)" size="mini">
                  {{ row.status || 'N/A' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="timestamp" label="时间" width="180">
              <template slot-scope="{row}">
                {{ formatTime(row.timestamp) }}
              </template>
            </el-table-column>
            <el-table-column label="操作" width="150" align="center">
              <template slot-scope="{row}">
                <el-button size="mini" type="text" @click="viewApiDetail(row)">查看详情</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        
        <!-- Tab4: 数据快照 -->
        <el-tab-pane label="数据快照" name="snapshot">
          <el-collapse v-model="snapshotActiveNames">
            <el-collapse-item title="BOM数据" name="bom">
              <div style="max-height: 300px; overflow-y: auto;">
                <pre style="background: #f5f7fa; padding: 15px; border-radius: 4px; font-size: 12px;">{{ formatSnapshot(bomDataCache) }}</pre>
              </div>
            </el-collapse-item>
            <el-collapse-item title="算法结果" name="algorithm">
              <div style="max-height: 300px; overflow-y: auto;">
                <pre style="background: #f5f7fa; padding: 15px; border-radius: 4px; font-size: 12px;">{{ formatSnapshot(algorithmResults) }}</pre>
              </div>
            </el-collapse-item>
            <el-collapse-item title="零件几何数据映射" name="partGeo">
              <div style="max-height: 300px; overflow-y: auto;">
                <pre style="background: #f5f7fa; padding: 15px; border-radius: 4px; font-size: 12px;">{{ formatSnapshot(partGeoDataMap) }}</pre>
              </div>
            </el-collapse-item>
            <el-collapse-item title="完整部件数据" name="component">
              <div style="max-height: 300px; overflow-y: auto;">
                <pre style="background: #f5f7fa; padding: 15px; border-radius: 4px; font-size: 12px;">{{ formatSnapshot(componentData) }}</pre>
              </div>
            </el-collapse-item>
            <el-collapse-item title="手氩选择列表" name="argon">
              <div style="max-height: 300px; overflow-y: auto;">
                <pre style="background: #f5f7fa; padding: 15px; border-radius: 4px; font-size: 12px;">{{ formatSnapshot(manualArgonOptions) }}</pre>
              </div>
            </el-collapse-item>
          </el-collapse>
        </el-tab-pane>
      </el-tabs>
      
      <span slot="footer" class="dialog-footer">
        <el-button @click="debugWindowVisible = false">关 闭</el-button>
        <el-button type="primary" icon="el-icon-document-copy" @click="copyAllLogs">复制全部日志</el-button>
        <el-button type="success" icon="el-icon-download" @click="exportLogs">导出JSON</el-button>
      </span>
    </el-dialog>
    
    <!-- API详情对话框 -->
    <el-dialog title="API请求详情" :visible.sync="apiDetailVisible" width="70%" top="5vh">
      <div v-if="currentApiDetail">
        <el-descriptions :column="1" border>
          <el-descriptions-item label="请求方法">{{ currentApiDetail.method }}</el-descriptions-item>
          <el-descriptions-item label="请求URL">{{ currentApiDetail.url }}</el-descriptions-item>
          <el-descriptions-item label="请求时间">{{ formatTime(currentApiDetail.timestamp) }}</el-descriptions-item>
          <el-descriptions-item label="响应状态">{{ currentApiDetail.status || 'N/A' }}</el-descriptions-item>
          <el-descriptions-item label="请求参数">
            <pre style="background: #f5f7fa; padding: 10px; border-radius: 4px; max-height: 200px; overflow-y: auto;">{{ formatSnapshot(currentApiDetail.requestData) }}</pre>
          </el-descriptions-item>
          <el-descriptions-item label="响应数据">
            <pre style="background: #f5f7fa; padding: 10px; border-radius: 4px; max-height: 300px; overflow-y: auto;">{{ formatSnapshot(currentApiDetail.responseData) }}</pre>
          </el-descriptions-item>
        </el-descriptions>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="apiDetailVisible = false">关 闭</el-button>
        <el-button type="primary" @click="copyApiDetail">复制详情</el-button>
      </span>
    </el-dialog>
    
    <el-dialog :title="dialogVisibletitle" :visible.sync="dialogVisible" :close-on-click-modal="false" center top="4vh"
      width="70%" :before-close="handleClose">
      <div v-if="dialogVisibletitle == '问题查看'" style="height:66vh;overflow: auto;">
        <json-viewer :value="momproblemjson" boxed :expand-depth=15 :copyable="copyable"></json-viewer>
      </div>
      <div v-else style="height:66vh;overflow: auto;">
        <json-viewer :value="momresultjson" boxed :expand-depth=15 :copyable="copyable"></json-viewer>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button type="success" @click="downloadCurrentJson">下载当前JSON</el-button>
        <el-button type="warning" @click="downloadAllJsonResults" :disabled="!hasSuccessfulResults">下载所有结果</el-button>
        <el-button type="primary" @click="dialogVisibleclick">确 定</el-button>
      </span>
    </el-dialog>
    
    <!-- 重排编辑弹窗 -->
    <el-dialog :title="resubmit_currentRow && resubmit_currentRow.momsubmitstatus === '-1' ? '导入原材料并提交' : '重排 - 材料调整'" :visible.sync="resubmit_popup" width="70%" center :close-on-click-modal="false"
      :show-close="true" top="4vh">
      <div class="searchFrom_header" style="padding-bottom: 15px; border-bottom: 1px solid #eee;">
        <div class="flex" style="font-size: 14px; justify-content: space-between; align-items: center;">
          <div class="flex">
            <div style="margin-right: 30px;">
              <span style="font-weight: 600;">材质：</span>
              <span>{{ resubmit_currentRow ? resubmit_currentRow.mommaterial : '' }}</span>
            </div>
            <div style="margin-right: 30px;">
              <span style="font-weight: 600;">规格：</span>
              <span>{{ resubmit_currentRow ? (resubmit_currentRow.momoutsidediameter + '×' + resubmit_currentRow.momwallthickness) : '' }}</span>
            </div>
            <div style="margin-right: 30px;">
              <span style="font-weight: 600;">供料比：</span>
              <span :style="{ color: getResubmitFeedratioColor(), fontWeight: 'bold' }">{{ resubmit_feedratio }}%</span>
            </div>
          </div>
          <div class="flex">
            <el-upload action :limit="1" ref="resubmitExcelUploadRef" :show-file-list="false"
              :http-request="resubmitExcelImport" :file-list="resubmit_excelFileList" style="margin-right: 10px;">
              <el-button type="success" size="small" icon="el-icon-upload2">导入Excel</el-button>
            </el-upload>
            <el-button type="primary" size="small" @click="addResubmitStockRow">添加行</el-button>
          </div>
        </div>
      </div>
      <div style="margin-top: 15px;">
        <el-table :data="resubmit_stockData" :header-cell-style="tableHeaderColor" border height="50vh"
          v-loading="resubmit_loading" element-loading-text="加载中..."
          :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
          <el-table-column type="index" align="center" width="55" label="序号"></el-table-column>
          <el-table-column align="center" prop="stock_length" label="长度(mm)">
            <template slot-scope="scope">
              <el-input v-model="scope.row.stock_length" type="number" size="mini" 
                placeholder="请输入长度" @input="calcResubmitFeedratio"></el-input>
            </template>
          </el-table-column>
          <el-table-column align="center" prop="stock_demand" label="数量">
            <template slot-scope="scope">
              <el-input v-model="scope.row.stock_demand" type="number" size="mini" 
                placeholder="请输入数量" @input="calcResubmitFeedratio"></el-input>
            </template>
          </el-table-column>
          <el-table-column align="center" prop="Is_Must" label="是否必用" width="120">
            <template slot-scope="scope">
              <el-select v-model="scope.row.Is_Must" size="mini" placeholder="请选择">
                <el-option label="是" value="是"></el-option>
                <el-option label="否" value="否"></el-option>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column align="center" label="操作" width="80">
            <template slot-scope="scope">
              <el-button type="danger" size="mini" @click="deleteResubmitStockRow(scope.$index)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div style="margin-top: 10px; color: #909399; font-size: 12px;">
        <span>提示：Excel文件需包含"长度"和"数量"列，可选"是否必用"列（默认为"是"）</span>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="resubmit_popup = false">取 消</el-button>
        <el-button type="primary" @click="confirmResubmitProblem" :loading="resubmit_loading">
          {{ resubmit_currentRow && resubmit_currentRow.momsubmitstatus === '-1' ? '导入并提交' : '确定重排' }}
        </el-button>
      </span>
    </el-dialog>
    
    <!-- 问题列表 -->
    <el-dialog title="通球执行" top="4vh" :visible.sync="Balldiameter_show" width="90%" :before-close="Balldiameterclose"
      :close-on-click-modal="false" :show-close="true" center>
      <div v-loading="loading" element-loading-text="加载中...">
        <div>
          <el-table :data="ballDiameterList" :header-cell-style="tableHeaderColor" border height="73vh"
            :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
            <el-table-column align="center" type="index" label="序号" width="50">
            </el-table-column>
            <el-table-column align="center" prop="jobNumber" label="工号">
            </el-table-column>
            <el-table-column align="center" prop="partsDrawingNumber" label="部件图号">
            </el-table-column>
            <el-table-column align="center" prop="tubeDrawingNumber" label="管屏图号">
            </el-table-column>
            <el-table-column align="center" prop="componentDrawingNumber" label="管圈图号">
            </el-table-column>

            <el-table-column align="center" prop="baseDiameter" label="通球直径">
              <template slot-scope="{row}">
                <el-input style="width: 100%" v-model="row.baseDiameter" clearable placeholder="通球直径"
                  size="mini"></el-input>
              </template>
            </el-table-column>
            <el-table-column align="center" prop="tubeType" label="管子类型">
            </el-table-column>
          </el-table>
        </div>
        <div style="width:100%;margin:auto;text-align: center;padding-top: 10px">
          <span slot="footer" class="dialog-footer">
            <el-button type="primary" size="mini" :disabled="disabled" @click="Balldiameterclose">取消</el-button>
            <el-button type="primary" size="mini" :disabled="disabled" @click="Balldiametersave">确定</el-button>
          </span>
        </div>
      </div>
    </el-dialog>
    <!-- pdf列表 -->
    <el-dialog title="元件图预览" :visible.sync="pdfshow" :close-on-click-modal="false" top="4vh" center width="60%"
      :before-close="pdfshowclose">
      <div class="flex" style="position: absolute;top: 50px;left: 25px;">
        <div>
          <span>工号：</span>
          <span v-for="(item, index) in momjobnumbers" :key="index">{{ item }}<span
              v-if="index != momjobnumbers.length - 1">、</span></span>
        </div>
        <div style="padding-left: 10px;">
          <span>部件图号：</span>
          <span v-for="(item, index) in mompartsdrawingnumbers" :key="index">{{ item }}
            <span v-if="index != mompartsdrawingnumbers.length - 1">、</span></span>
        </div>
      </div>
      <el-table :data="previewList" :header-cell-style="tableHeaderColor" border height="78vh"
        :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
        <el-table-column align="center" type="index" label="序号" width="55">
        </el-table-column>
        <el-table-column align="center" prop="address" label="地址">
        </el-table-column>
        <el-table-column align="center" width="80" label="操作">
          <template slot-scope="{row}">
            <el-button type="primary" size="mini" @click="previewclick(row)">预览</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-dialog>
  </div>
</template>

<script>
import * as XLSX from 'xlsx';
import { read, utils } from 'xlsx';
import JsonViewer from 'vue-json-viewer'
// import axios from 'axios';
import FileSaver from 'file-saver';
import JSZip from 'jszip';
import vuemodal from '@/components/modal/modal.vue';
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: 'HomeView',
  components: {
    vuemodal, VTable, JsonViewer,
    tubeiZing: () => import('@/views/tubei/tubeiZing.vue'),
    tubeizingDateclick: () => import('@/views/tubei/tubeizingDateclick.vue'),
    AddModal: () => import('/addModal1.vue')
  },
  data() {
    return {
      resultheight: '', //结果导入 排料升版弹窗高度
      copyable: {
        copyText: '复制JSON',
        copiedText: 'JSON复制成功'
      },
      // 通球执行
      Balldiameter_show: false,

      handleRowClickdata: {
        momimportqf: '1',
        momimportjg: '1',
        momisgenerateorder: '1'
      },
      pdfshow: false,
      previewList: [],   //pdf预览弹窗列表
      elementfileList: [],   //元件图导入数据
      originalfileList: [], //原始数据导入
      activeName1: 'first',
      resultitle: '',   //排料升版弹窗标题
      activeName: 'first',
      Cuttingmethod: [],   //切法数据


      momproblemjson: {},
      momresultjson: {},
      dialogVisibletitle: '',
      dialogVisible: false,
      problem_show: false,   //问题分解弹窗
      problemList: [],   //问题分解列表
      problemListform: {},  //单选的问题分解数据
      
      // 重排相关变量
      resubmit_popup: false,  // 重排编辑弹窗
      resubmit_currentRow: null,  // 当前重排的问题行
      resubmit_stockData: [],  // 重排的原材料数据
      resubmit_feedratio: 0,  // 重排的供料比
      resubmit_loading: false,  // 重排提交loading状态
      resubmit_excelFileList: [],  // 重排Excel上传文件列表

      // 排料单生成相关变量
      materialScheduleDialogVisible: false,  // 排料单生成对话框显示状态
      scheduleLoading: false,  // 排料单加载状态
      scheduleActiveTab: 'results',  // 当前激活的Tab
      scheduleProjectNo: '',  // 当前部件图号（最大版本）
      scheduleResultSummary: [],  // 排料结果汇总 [{material, spec, source, patternCount, cuttingCount, totalParts, status}]
      schedulePartList: [],  // 零件几何数据列表 [{partNo, pipeCount, material, spec, totalLength, geoDataStatus, geoData}]
      manualArgonOptions: [],  // 手氩选择列表 [{partNo, elementNo, material, spec, segmentNo, length, hasArc, weldingType}]
      
      // 手氩4级联动选择相关变量（与CAD版本ManualArgonSelectionForm一致）
      argonSelectedPart: '',  // 当前选中的零件号
      argonSelectedElement: '',  // 当前选中的图号(NO)
      argonSelectedMaterialSpec: '',  // 当前选中的材质规格
      argonSelectedSegments: [],  // 当前勾选的手氩段key数组
      
      algorithmResults: {},  // 算法结果（从problemList的momresultjson）
      partGeoDataMap: {},  // 零件几何数据映射 {partNo: geoData}
      componentData: { Name: '', Data: {} },  // 完整部件数据（与CAD版本ComponentPartData一致）
      bomDataCache: null,  // BOM数据缓存
      geoApiBase: 'http://10.81.132.31:3001',  // 几何数据API基础地址
      
      // 调试窗口相关变量
      debugWindowVisible: false,  // 调试窗口显示状态
      debugActiveTab: 'all',  // 调试窗口当前Tab
      debugLogs: [],  // 调试日志数组 [{timestamp, level, category, message, data}]
      apiLogs: [],  // API请求日志 [{timestamp, method, url, status, requestData, responseData}]
      snapshotActiveNames: [],  // 数据快照折叠面板激活项
      apiDetailVisible: false,  // API详情对话框显示状态
      currentApiDetail: null,  // 当前查看的API详情

      momisgenerateorder: [{ value: '0', label: '否' }, { value: '1', label: '是' }],
      fileListyuancail: [],
      margintop: '20',
      rawmaterialidsdisabled: true,
      momrawbatch: '',   //批次号
      BlankingExcelfileList: [],   //落料单导入的数据
      Blankingfile: '',   //上传的文件数据  
      filename: '',
      material_detail: [],   //材料详情
      rawmaterialshow: false,   //原材料导入弹窗
      rawmaterialids: [],   //原材料导入弹窗列表选中的数据
      rawmaterialdata: [],   //原材料导入弹窗数据
      rawmaterialfileList: [],   //切法上传文件数据
      rawmaterialfileList2: [],   //问题解说导入结果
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
      momresultrate: '',
      loadings: false,
      Discharge_results_data: [], //切法数据排料结果预览
      Discharge_format: {},
      blankingList: [],   //落料单排料结果预览
      importstatus_data: [{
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
      KittingData: [
        { value: '1', label: '已齐套' },
        { value: '0', label: '未齐套' }
      ],

      fileList: [],
      tubeiZingShow: false,
      tubeizingDateclickShow: false,
      selectID: '',
      loading: false,
      addShow: false,
      queryVo: {
        momisgenerateorder: '',
        momisgenerateorderbatch: '',
        momisgeneratedispatchorder: '',
        momjobnumber: '',
        momcomponentdrawingno: '',
      },
      ballDiameterList: [],//通球配置列表
      tableData: [],   //主列表数据
      selectData: [],
      selectDataform: {},
      maxrate: '',
      momrawbatchid: '',
      selectData2: [],   //原材料导入防止刷新的数据

      // 材料导入
      isPagination: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
      selectList: [],   //原材料弹窗选择的数据
      saveBlankSheet: [],   //排料结果提交后端数据
      tableDatadata: {},   //单击事件选中的部件图号 工号
      columns: [
        {
          label: "工号",
          prop: "momjobnumber",
          width: '150',
          align: "center",
        },
        {
          label: "部件图号",
          width: '150',
          align: "center",
          prop: "momcomponentdrawingno",
        },
        {
          label: "原材料导入类型",
          width: '150',
          slot: "importType",
          align: "center",
        },
        {
          label: "是否导入切法",
          width: '150',
          slot: "momimportqf",
          align: "center",
        },
        {
          label: "是否导入结果",
          width: '150',
          slot: "momimportjg",
          align: "center",
        },
        {
          label: "生成生产订单",
          width: '150',
          slot: "momisgenerateorder",
          align: "center",
        },
        {
          label: "生成订单分批",
          width: '150',
          slot: "momisgenerateorderbatch",
          align: "center",
        },
        {
          label: "生成派工单",
          width: '150',
          slot: "momisgeneratedispatchorder",
          align: "center",
        },
        {
          label: "原材料导入日期",
          prop: "momimporttime",
          width: '165',
          align: "center",
        },
        {
          label: "导入人员",
          prop: "momimportworker",
          width: '150',
          align: "center",
        },
        {
          label: "排料日期",
          width: '170',
          prop: "momdischargetime",
          align: "center",
        },
        {
          label: "排料人员",
          prop: "momdischargeworker",
          width: '150',
          align: "center",
        },
        {
          width: '200',
          label: "操作",
          slot: "action",
          fixed: 'right',
          align: "center",
        },
      ],
      momjobnumbers: [],   //工号
      mompartsdrawingnumbers: [],   //部件图号
      cuttingList_data: [],  //导入结果切法数据
      blankingList_data: [],//导入结果落料单数据
      Sharedsegmentdata: [], //共用段数据
      problemid: '',
      momisgenerateorders: 0,   //是否生成订单 1已生成
      filedata: '',
      
      // 人工结果导入相关
      manualResultFileList: [],  // 人工结果文件列表
      manualImportConfirmVisible: false,  // 确认对话框显示状态
      manualImportMessage: {  // 确认对话框提示信息
        title: '',
        lines: []
      },
      pendingManualImportFile: null  // 待导入的文件
    }
  },
  mounted() { 
        // 监听浏览器窗口变化，动态计算表格高度，
        window.onresize = () => {
          return (() => {
              this.resultheight = window.innerHeight - 310 + "px";
          })();
        };
  },
  computed: {
    // 是否可以生成排料单
    canGenerateSchedule() {
      // 检查是否有就绪的排料结果
      const hasReadyResult = this.scheduleResultSummary.some(item => item.status === 'ready');
      // 检查是否有零件几何数据加载完成
      const hasGeoData = this.schedulePartList.some(item => item.geoDataStatus === 'loaded');
      return hasReadyResult && hasGeoData && !this.scheduleLoading;
    },
    // 是否有成功的计算结果（用于下载所有结果按钮）
    hasSuccessfulResults() {
      if (!this.problemList || this.problemList.length === 0) return false;
      return this.problemList.some(item => 
        item.momcalculatestatus === '1' && item.momresultjson
      );
    },
    
    // ===== 手氩4级联动选择 - computed属性（与CAD版本ManualArgonSelectionForm一致）=====
    
    // 第1级：零件号列表（去重排序）
    argonPartList() {
      const parts = [...new Set(this.manualArgonOptions.map(o => o.partNo))];
      return parts.sort();
    },
    
    // 第2级：当前零件下的图号列表（去重，保持原始顺序）
    // 重要：图号已按 No1, No2, ... 顺序生成，不应字母排序（会导致 No1, No10, No11, No2 的错误顺序）
    argonElementList() {
      if (!this.argonSelectedPart) return [];
      const elements = [...new Set(
        this.manualArgonOptions
          .filter(o => o.partNo === this.argonSelectedPart)
          .map(o => o.elementNo)
      )];
      return elements; // 保持原始顺序（No1, No2, No3, ...）
    },
    
    // 第3级：当前零件下的材质规格列表（去重，保持jlxh顺序）
    // 修正：材质规格只按零件号过滤，不按NO过滤，因为一个零件的所有材质规格是固定的
    // 重要：保持原始顺序（按jlxh排序），不使用字母排序，与排料单生成顺序一致
    argonMaterialSpecList() {
      if (!this.argonSelectedPart) return [];
      // 使用 Set 去重，保持第一次出现的顺序（即按 jlxh 排序后的顺序）
      const matSpecs = [...new Set(
        this.manualArgonOptions
          .filter(o => o.partNo === this.argonSelectedPart)
          .map(o => `${o.material} ${o.spec}`)
      )];
      return matSpecs; // 不排序，保持原始顺序
    },
    
    // 第4级：当前零件+图号+材质规格下的段列表
    argonSegmentList() {
      if (!this.argonSelectedPart || !this.argonSelectedElement || !this.argonSelectedMaterialSpec) return [];
      return this.manualArgonOptions
        .filter(o => {
          const matSpec = `${o.material} ${o.spec}`;
          return o.partNo === this.argonSelectedPart 
            && o.elementNo === this.argonSelectedElement 
            && matSpec === this.argonSelectedMaterialSpec;
        })
        .sort((a, b) => a.segmentNo - b.segmentNo)
        .map(o => ({
          key: `${o.partNo}|${o.elementNo}|${o.material}|${o.spec}|段${o.segmentNo}`,
          segmentNo: o.segmentNo,
          length: o.length,
          hasArc: o.hasArc,
          originalItem: o
        }));
    }
  },
  created() {
    this.resultheight = window.innerHeight - 310 + "px";
    this.loadData();
  },
  methods: {
    // 通球直径确定
    Balldiametersave() {
      if (this.ballDiameterList.length == 0) {
        this.$message({ message: '暂无可保存的数据！', type: 'error' });
      }
      this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/ballDiameter", this.ballDiameterList).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
        if (!res) {
          this.$message({ message: '通球直径配置保存成功！', type: 'success' });
          this.Balldiameterclose()
        }
      });

    },
    // 通球直径关闭
    Balldiameterclose() {
      this.ballDiameterList = []
      this.Balldiameter_show = false
    },
    //  点击通球直径
    addBalldiameter() {
      if (this.selectData[0].momimportjg != 1) {
        this.$message.error("请选择已经导入结果的数据！"); return
      }
      this.Balldiameter_show = true
      setTimeout(() => {
        this.ballDiameter()
      }, 100);
    },
    // 查询通球配置
    ballDiameter() {
      this.$Loading.service();
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/ballDiameter/" + this.selectData[0].id).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
        if (res && res.length > 0) {
          res.forEach(item => {
            item.tubeDrawingNumber2 = item.tubeDrawingNumber.split("-")
            item.componentDrawingNumber2 = item.componentDrawingNumber.split("-")
          })
          res.sort((a, b) => a.tubeDrawingNumber2[1] - b.tubeDrawingNumber2[1]);
          res.sort((a, b) => a.componentDrawingNumber2[2] - b.componentDrawingNumber2[2]);
          this.ballDiameterList = res
        }
      });
    },
    pdfshowclose() {
      this.pdfshow = false
    },
    // pdf预览单个
    previewclick(e) {
      window.open(e.address); // 重新打开一个浏览器页进行预览
    },
    // 点击 1问题查看 2结果查看 3获取排料结果按钮
    discharge_reault_change(e) {
      if (e == 1) {
        this.problem_decomposition(this.problemListform, 2)
      } else if (e == 2) {
        this.problem_decomposition(this.problemListform, 3)
      } else {
        this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/getNestIdResult", { id: this.problemListform.id }).then((res) => {
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status == 200) {
            this.$message({ message: res.info, type: 'success' });
            this.problemListform = {}
            this.get_queryProblemDisasmList();
          } else {
            if (res.info == 'The program is running, wait a minute!') {
              this.$notify.warning({ title: '温馨提示', message: '案例正在计算过程中，请稍等...' });
            } else {
              this.$notify.error({ title: '错误', message: res.info });
            }
          }
        });
      }
    },
    // 问题列表单选
    handleRowClick_mater(row) {
      this.problemListform = row
      if (!row.isChecked) {
        this.problemList.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
      }
    },
    // 排料升版tab切换事件
    handleClick(tab, event) {

    },
    styleBack({ row, column, rowIndex, columnIndex }) {
      if (row.momisextended == '是') {
        return { color: "red" };
      }
    },
    // 排料结果导入模版下载
    resultdownload() {
      var link = "/clf/wlgljsy102/word/resultdownload.xlsx";  //文件路径,附件名称要改成英文的
      var a = document.createElement("a");
      a.download = "排料结果导入模版.xlsx";  //原本的中文名
      a.href = link;
      a.click()
    },
    download() {
      var link = "/clf/wlgljsy102/word/Singleproblem.xlsx";  //文件路径,附件名称要改成英文的
      var a = document.createElement("a");
      a.download = "单问题导入模板.xlsx";  //原本的中文名
      a.href = link;
      a.click()
    },
    // 下载当前查看的JSON文件
    downloadCurrentJson() {
      const isResultView = this.dialogVisibletitle === '结果查看';
      const jsonData = isResultView ? this.momresultjson : this.momproblemjson;
      const fileType = isResultView ? '结果' : '问题';
      
      if (!jsonData || Object.keys(jsonData).length === 0) {
        this.$message.warning('没有可下载的数据');
        return;
      }
      
      const jsonContent = JSON.stringify(jsonData, null, 2);
      const blob = new Blob([jsonContent], { type: 'application/json;charset=utf-8' });
      const url = window.URL.createObjectURL(blob);
      const a = document.createElement('a');
      const timestamp = new Date().toISOString().slice(0, 19).replace(/[:-]/g, '');
      const partNo = this.problemListform ? (this.problemListform.momnumber || this.problemListform.momguid || '') : '';
      a.href = url;
      a.download = fileType + '_' + partNo + '_' + timestamp + '.json';
      document.body.appendChild(a);
      a.click();
      document.body.removeChild(a);
      window.URL.revokeObjectURL(url);
      
      this.$message.success('JSON文件已下载');
    },
    // 下载所有成功的JSON结果文件（每个问题一个文件，打包成ZIP）
    async downloadAllJsonResults() {
      const successfulResults = this.problemList.filter(item => 
        item.momcalculatestatus === '1' && item.momresultjson
      );
      
      if (successfulResults.length === 0) {
        this.$message.warning('没有可下载的成功结果');
        return;
      }
      
      this.$Loading.service();
      
      try {
        const zip = new JSZip();
        const fileNameCount = {}; // 用于处理重名文件
        
        for (const item of successfulResults) {
          let resultData = item.momresultjson;
          if (typeof resultData === 'string') {
            try {
              resultData = JSON.parse(resultData);
            } catch (e) {
              // 保持原样
            }
          }
          
          // 根据材质和规格生成文件名（优先从结果JSON中获取）
          let material = item.mommaterial;
          let spec = item.momspecifications;
          
          // 如果问题列表中没有，尝试从结果JSON中获取
          if (!material && resultData) {
            material = resultData.GeneralInfo?.Material || 
                       resultData.OriginalProblem?.material || 
                       '未知材质';
          }
          if (!spec && resultData) {
            spec = resultData.GeneralInfo?.Specification || 
                   resultData.OriginalProblem?.specifications || 
                   '未知规格';
          }
          
          material = (material || '未知材质').replace(/[\\/:*?"<>|]/g, '_');
          spec = (spec || '未知规格').replace(/[\\/:*?"<>|]/g, '_');
          let baseFileName = material + '_' + spec;
          
          // 处理重名：添加序号
          if (fileNameCount[baseFileName]) {
            fileNameCount[baseFileName]++;
            baseFileName = baseFileName + '_' + fileNameCount[baseFileName];
          } else {
            fileNameCount[baseFileName] = 1;
          }
          
          const fileName = baseFileName + '.json';
          const jsonContent = JSON.stringify(resultData, null, 2);
          zip.file(fileName, jsonContent);
        }
        
        // 生成ZIP文件并下载
        const zipBlob = await zip.generateAsync({ type: 'blob' });
        const timestamp = new Date().toISOString().slice(0, 10);
        const componentNo = (this.componentDrawingNos && this.componentDrawingNos.length > 0) ? this.componentDrawingNos[0] : '全部';
        const zipFileName = '算法结果_' + componentNo + '_' + timestamp + '.zip';
        
        FileSaver.saveAs(zipBlob, zipFileName);
        
        this.$Loading.service().close();
        this.$message.success('已下载 ' + successfulResults.length + ' 个结果文件');
      } catch (error) {
        this.$Loading.service().close();
        console.error('打包下载失败:', error);
        this.$message.error('下载失败: ' + error.message);
      }
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:30px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },

    // 问题解说 导入结果
    rawmaterialExcel2(file) {
      let name = file.file.name.split('.')
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.rawmaterialfileList2 = []; //清空数据
        this.$message.error("格式错误！请重新选择");
        this.$refs.rawmateriauploadref2.clearFiles();
        return;
      }
      this.$Loading.service();
      this.uploadrawmaterial2(file)
      this.$refs.rawmateriauploadref2.clearFiles();
    },
    // 导入切法数据  请求后台接口
    async uploadrawmaterial2(file) {
      let that = this;
      const formData = new FormData()
      formData.append('file', file.file)
      let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/problemResultImport?problemid=" + this.problemid, {
        method: "post",
        headers: {
          "Content-Type": "multipart/form-data"
        }, body: formData
      })
      this.loading = false;
      res.json().then((data) => {
        this.disabled = false
        this.rawmaterialfileList2 = []; //清空数据
        this.$refs.rawmateriauploadref2.clearFiles();
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
        if (data.status == 200) {
          this.get_queryProblemDisasmList()
          this.$notify.success({ title: '成功', message: data.info });
        } else {
          this.$notify.error({ title: '错误', message: data.info || '系统错误！' });
        }
      })

    },
    // 原始数据导入
    originalExcel(file) {
      let name = file.file.name.split('.')
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.originalfileList = []; //清空数据
        this.$message.error("格式错误！请重新选择");
        this.$refs.originalfileListref.clearFiles();
        return;
      }
      setTimeout(() => {
        this.analysis(file).then((tableJson) => {
          this.filedata = file
          this.$Loading.service();
          if (tableJson && tableJson.length > 0) {
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close(); });
            let dataExcel = tableJson[0];
            for (let index = 0; index < dataExcel.sheet.length; index++) {
              if (this.hasEmail(dataExcel.sheet) == false) {
                this.originalfileList = []; //清空数据
                this.loading = false
                this.$message.error("模版中不存在是否手弯字段，请下载最新模版进行导入！"); return
              }
            }
            const result3 = dataExcel.sheet.map((obj) => {
              return {
                momjobnumber: obj["工号"],
                mompartdrawno: obj["部件图号"],
                momcompdrawno: obj["零件号"],
                momelementdrawno: obj["元件图号"],
                momno: obj["段号"],
                mommaterial: obj["材质"],
                momspecifications: obj['规格'],
                momsubstitution: obj['代用情况'],
                momcuttinglength: obj['下料长度'],
                momcuttingqty: obj['下料数量'],
                momleftweld: obj['左侧焊口'],
                momleftchamfer: obj['左倒角'],
                momleftinsideboring: obj['左内镗'],
                momrightchamfer: obj['右倒角'],
                momrightinsideboring: obj['右内镗'],
                momleftpolish: obj['左磨光'],
                momrightpolish: obj['右磨光'],
                momleftnecking: obj['左缩口'],
                momrightnecking: obj['右缩口'],
                momrightweld: obj['右侧焊口'],
                momnecking: obj['缩口'],
                mombendnumber: obj['弯头数'],
                momishandbend: obj['是否手弯'],
                momextrusionnumber: obj['挤压数'],
                mombendradius: obj['弯管半径'],
                mompassballdiameter: obj['通球直径'],
                momWeldType: obj['焊缝类型'],
                momnotes: obj['备注'],
                momleftchamfermanhours: obj['左倒角单件工时'],
                momrightchamfermanhours: obj['右倒角单件工时'],
                momleftinsideboringmanhours: obj['左内镗单件工时'],
                momrightinsideboringmanhours: obj['右内镗单件工时'],
                momleftpolishmanhours: obj['左磨光单件工时'],
                momrightpolishmanhours: obj['右磨光单件工时'],
                momleftneckingmanhours: obj['左缩口单件工时'],
                momrightneckingmanhours: obj['右缩口单件工时'],
                momneckingmanhours: obj['缩口单件工时'],
                mommachineweldmanhours: obj['机焊单件工时'],
                momhandargonmanhours: obj['手氩单件工时'],
                mommachinebendmanhours: obj['机弯单件工时'],
                mommachinebendrootmanhours: obj['机弯单根工时'],
                momhandbendmanhours: obj['手弯单件工时'],
                momhandbendrootmanhours: obj['手弯单根工时'],
                momweldwallthickness: obj['焊口壁厚'],
                mommaterialqualitymerge: obj['管子材质合并'],
                momweldingwiregrade: obj['锅规焊丝牌号'],
                momweldingwirespecs: obj['锅规焊丝规格'],
                momasmeweldingwiregrade: obj['asme焊丝牌号'],
                momasmeweldingwirespecs: obj['asme焊丝规格'],
                momweldingstandard: obj['锅规焊接规范'],
                momasmeweldingstandard: obj['asme焊接规范'],
                momlsaggregationtask: obj['是否生成聚合任务'],
                momlscommonsection: obj['是否可作为共用段'],
                momtubescreendrawnd: obj['管屏图号'],
                mompljlbid: '',
                momlsspatialcurvature: obj['是否空间弯'],
                momlsoutercircle: obj['是否外圈'],
                momlnnercircle: obj['是否内圈'],
                momweldingposition: obj['焊接方向']
              };
            });
            let show3 = true
            result3.forEach(item1 => {
              item1.momjobnumber = item1.momjobnumber + ''  //工号转成字符串形式
              item1.momlsspatialcurvature = item1.momlsspatialcurvature == '是' ? 1 : 0   //是否空间弯
              item1.momlsoutercircle = item1.momlsoutercircle == '是' ? 1 : 0   //是否外圈
              item1.momishandbend = item1.momishandbend == '1' ? '手弯' : '机弯'   //是否手弯
              // item1.momisinnerring=item1.momisinnerring=='是'?1:0  //是否内圈
              item1.momweldingposition = item1.momweldingposition == '正' ? 0 : 1  //焊接方向
              item1.mompljlbid = this.selectData[0].id
              this.momjobnumbers.forEach(item => {
                if (item1.jobnumber != item) {
                  show3 = false
                }
              })
            })
            this.originalfileList = []; //清空数据
            this.loading = false
            if (show3 == false) {
              this.$message.error("已选择工号与导入数据工号不一致，无法导入！"); return
            } else {

              this.saveBlankSheet = result3
              setTimeout(() => {
                this.$Loading.service();
                this.set_saveBillOfMaterials()
              }, 300);
            }
          } else {
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close(); });
            this.originalfileList = []; //清空数据
            this.$message.error("数据导入失败！");
          }
          setTimeout(() => {
            this.loading = false
          }, 500);
        });
      }, 100);
    },



    // 元件图pdf导入  
    elementExcel(file) {
      let name = file.file.name.split('.')
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["pdf"].some((item) => item === types);
      if (!fileType) {
        this.elementfileList = []; //清空数据
        this.$message.error("格式错误！请上传pdf文件");
        this.$refs.elementfileListref.clearFiles();
        return;
      }
      this.$Loading.service();
      this.uploadelement(file)
      this.$refs.elementfileListref.clearFiles();
    },
    // 导入元件图pdf请求接口
    async uploadelement(file) {
      const formData = new FormData()
      formData.append('files', file.file)
      let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/uploadElementDraw?pljlbid=" + this.selectData[0].id, {
        method: "post",
        headers: {
          "Content-Type": "multipart/form-data"
        }, body: formData
      })
      this.loading = false;
      res.json().then((data) => {
        this.disabled = false
        this.elementfileList = []; //清空数据
        this.$refs.elementfileListref.clearFiles();
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
        if (data.status == 200) {
          this.$notify.success({ title: '成功', message: data.info });
          setTimeout(() => {
            this.loadData()
          }, 500);
        } else {
          this.$notify.error({ title: '错误', message: data.info || '系统错误！' });
        }
      })

    },

    // 切法导入 导入文件  
    rawmaterialExcel(file) {
      let name = file.file.name.split('.')
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.rawmaterialfileList = []; //清空数据
        this.$message.error("格式错误！请重新选择");
        // this.$refs.rawmateriauploadref.clearFiles();
        return;
      }
      this.$Loading.service();
      this.uploadrawmaterial(file)
      // this.$refs.rawmateriauploadref.clearFiles();
    },

    // 导入切法数据  请求后台接口
    async uploadrawmaterial(file) {
      let that = this;
      const formData = new FormData()
      formData.append('file', file.file)
      let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/dischargeResultImport?pljlbid=" + this.selectData[0].id, {
        method: "post",
        headers: {
          "Content-Type": "multipart/form-data"
        }, body: formData
      })
      this.loading = false;
      res.json().then((data) => {
        this.disabled = false
        this.rawmaterialfileList = []; //清空数据
        // this.$refs.rawmateriauploadref.clearFiles();
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
        if (data.status == 200) {
          // this.$notify.success({ title: '成功', message: data.info });
          // setTimeout(() => {
          //   this.loadData()
          // }, 500);
        } else {
          this.$notify.error({ title: '错误', message: data.info || '系统错误！' });
        }
      })

    },


    dialogVisibleclick() {
      this.dialogVisible = false
      this.momproblemjson = {}
      this.momresultjson = {}
    },
    // 问题分解列表操作按钮  提交排料  问题查看  结果查看
    problem_decomposition(row, type) {
      if (type == 1) {
        this.loading = true
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/getNestSubResult", {
          id: row.id,
        }).then((res) => {
          this.loading = false
          if (res.status == 200) {
            this.$notify.success({ title: '成功', message: res.info });
            setTimeout(() => {
              this.get_queryProblemDisasmList()
            }, 500);
          } else {
            if (res.info == 'The program is running, wait a minute!') {
              this.$notify.warning({ title: '温馨提示', message: '案例正在计算过程中，请稍等...' });
            } else {
              this.$notify.error({ title: '错误', message: res.info });
            }
          }
        });
      } else if (type == 2) {
        this.dialogVisible = true
        this.dialogVisibletitle = '问题查看'
        this.momproblemjson = JSON.parse(row.momproblemjson)
        console.log(this.momproblemjson)
      } else if (type == 3) {
        this.dialogVisible = true
        this.dialogVisibletitle = '结果查看'
        this.momresultjson = JSON.parse(row.momresultjson)
      } else {
        this.problemid = row.id
      }
    },
    // 重排问题 - 打开编辑界面
    resubmitProblem(row) {
      this.resubmit_currentRow = row
      // 加载该问题对应的原材料数据
      this.loadResubmitStockData(row)
      // 打开重排编辑弹窗
      this.resubmit_popup = true
    },
    
    // 加载重排的原材料数据 - 优先从问题JSON中读取，如果没有则从数据库查询
    loadResubmitStockData(row) {
      // 对于待导入的数据（momsubmitstatus == '-1'），直接添加空行
      if (row.momsubmitstatus === '-1') {
        this.resubmit_stockData = [{
          stock_length: '',
          stock_demand: '',
          Is_Must: '是',
          id: this.uuidfun(),
          isNew: true
        }]
        this.resubmit_feedratio = 0
        return
      }
      
      // 方案1：优先从问题的momproblemjson中读取Stock数据（重排后保存的数据）
      if (row.momproblemjson) {
        try {
          const problemJson = typeof row.momproblemjson === 'string' 
            ? JSON.parse(row.momproblemjson) 
            : row.momproblemjson
          
          if (problemJson && problemJson.Stock && Array.isArray(problemJson.Stock) && problemJson.Stock.length > 0) {
            console.log('从问题JSON中加载原材料数据:', problemJson.Stock)
            this.resubmit_stockData = problemJson.Stock.map((item, index) => ({
              stock_length: item.stock_length || '',
              stock_demand: item.stock_demand || '',
              Is_Must: item.Is_Must || '是',
              id: item.id || null,  // JSON中可能没有ID，设为null让后端生成
              isNew: !item.id  // 如果没有ID，标记为新数据
            }))
            // 计算供料比
            this.calcResubmitFeedratio()
            return
          }
        } catch (e) {
          console.warn('解析问题JSON失败，将从数据库查询:', e)
        }
      }
      
      // 方案2：如果问题JSON中没有Stock数据，从数据库查询（兼容旧数据）
      const mommaterial = row.mommaterial
      const momoutsidediameter = row.momoutsidediameter
      const momwallthickness = row.momwallthickness
      // 规格格式：支持多种格式匹配（x、×、*）
      const specificationVariants = [
        momoutsidediameter + '×' + momwallthickness,  // 乘号（常用格式）
        momoutsidediameter + 'x' + momwallthickness,  // 小写x
        momoutsidediameter + 'X' + momwallthickness,  // 大写X
        momoutsidediameter + '*' + momwallthickness,  // 星号
      ]
      
      this.resubmit_loading = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryRawMaterialList", {
        mompljlbid: row.mompljlbid
      }).then((res) => {
        this.resubmit_loading = false
        console.log('从数据库查询原材料数据:', res.data)
        if (res.status === 200 && res.data && res.data.length > 0) {
          // 按材质和规格过滤出对应的原材料数据（支持多种规格格式）
          const matchedData = res.data.filter(item => {
            const specMatch = specificationVariants.some(spec => item.momspecifications === spec)
            console.log('匹配检查:', item.mommaterialquality, '===', mommaterial, item.momspecifications, 'in', specificationVariants, '结果:', specMatch)
            return item.mommaterialquality === mommaterial && specMatch
          })
          
          if (matchedData.length > 0) {
            this.resubmit_stockData = matchedData.map(item => ({
              stock_length: item.momlength,
              stock_demand: item.momrootnumber,
              Is_Must: item.momisuse || '是',
              id: item.id,  // 保留数据库ID，用于更新
              isNew: false,
              // 保留原始数据用于对比
              _original: {
                momlength: item.momlength,
                momrootnumber: item.momrootnumber,
                momisuse: item.momisuse
              }
            }))
          } else {
            // 没有匹配的数据，添加空行
            this.resubmit_stockData = [{
              stock_length: '',
              stock_demand: '',
              Is_Must: '是',
              id: this.uuidfun(),
              isNew: true
            }]
          }
        } else {
          // 没有数据，添加空行
          this.resubmit_stockData = [{
            stock_length: '',
            stock_demand: '',
            Is_Must: '是',
            id: this.uuidfun(),
            isNew: true
          }]
        }
        // 计算供料比
        this.calcResubmitFeedratio()
      }).catch((err) => {
        this.resubmit_loading = false
        console.error('加载原材料数据失败:', err)
        this.$notify.error({ title: '错误', message: '加载原材料数据失败' })
        // 加载失败，添加空行
        this.resubmit_stockData = [{
          stock_length: '',
          stock_demand: '',
          Is_Must: '是',
          id: this.uuidfun(),
          isNew: true
        }]
      })
    },
    
    // 计算重排供料比
    calcResubmitFeedratio() {
      if (!this.resubmit_currentRow) {
        this.resubmit_feedratio = 0
        return
      }
      
      let counts = 0
      let Stocknum = 0
      
      // 从问题JSON中获取零件总长度（使用Pipe数组，与原有逻辑一致）
      const problemJson = this.resubmit_currentRow.json || 
        (this.resubmit_currentRow.momproblemjson ? JSON.parse(this.resubmit_currentRow.momproblemjson) : null)
      
      if (problemJson && problemJson.Pipe) {
        problemJson.Pipe.forEach(item => {
          counts += Number(item.pipe_demand || 0) * Number(item.pipe_length || 0)
        })
      }
      
      // 计算库存总长度
      this.resubmit_stockData.forEach(item => {
        Stocknum += Number(item.stock_length || 0) * Number(item.stock_demand || 0)
      })
      
      if (Stocknum > 0) {
        this.resubmit_feedratio = ((counts / Stocknum) * 100).toFixed(2)
      } else {
        this.resubmit_feedratio = 0
      }
    },
    
    // 获取重排供料比颜色
    getResubmitFeedratioColor() {
      const ratio = parseFloat(this.resubmit_feedratio)
      if (ratio <= 99.25) {
        return 'rgb(103, 194, 58)' // 绿色
      } else if (ratio > 99.25 && ratio < 99.80) {
        return '#e6a23c' // 橙色
      } else if (ratio >= 99.80) {
        return 'red' // 红色
      }
      return ''
    },
    
    // 重排Excel导入 - 支持5列完整格式（材质、规格、长度、数量、是否必用）
    resubmitExcelImport(file) {
      let name = file.file.name.split('.')
      const types = name[name.length - 1]
      const fileType = ["xlsx", "xls"].some((item) => item === types)
      if (!fileType) {
        this.resubmit_excelFileList = []
        this.$message.error("格式错误！请选择Excel文件")
        if (this.$refs.resubmitExcelUploadRef) {
          this.$refs.resubmitExcelUploadRef.clearFiles()
        }
        return
      }
      
      this.resubmit_loading = true
      // 解析Excel文件
      this.parseResubmitExcel(file).then((data) => {
        this.resubmit_loading = false
        if (data && data.length > 0) {
          // 获取当前问题的材质和规格
          const currentMaterial = this.resubmit_currentRow.mommaterial || ''
          const currentOuterDiameter = parseFloat(this.resubmit_currentRow.momoutsidediameter) || 0
          const currentWallThickness = parseFloat(this.resubmit_currentRow.momwallthickness) || 0
          
          console.log('当前问题材质:', currentMaterial, '外径:', currentOuterDiameter, '壁厚:', currentWallThickness)
          
          // 检查是否包含材质和规格列（5列完整格式）
          const hasFullFormat = data.some(item => 
            (item['材质'] || item['材质（必填）'] || item.material) && 
            (item['规格'] || item['规格（必填）'] || item.specification)
          )
          
          let filteredData = []
          let totalRows = data.length
          
          if (hasFullFormat) {
            // 完整5列格式：根据材质和规格过滤匹配的数据
            filteredData = data.filter(item => {
              // 获取Excel中的材质
              const excelMaterial = (item['材质'] || item['材质（必填）'] || item.material || '').trim()
              // 获取Excel中的规格
              const excelSpec = (item['规格'] || item['规格（必填）'] || item.specification || '').trim()
              
              // 材质匹配（忽略空格和大小写）
              const materialMatch = this.normalizeMaterial(excelMaterial) === this.normalizeMaterial(currentMaterial)
              
              // 规格匹配：从规格字符串提取外径和壁厚
              const specMatch = this.matchSpecification(excelSpec, currentOuterDiameter, currentWallThickness)
              
              if (materialMatch && specMatch) {
                console.log('匹配成功:', excelMaterial, excelSpec)
                return true
              }
              return false
            })
            
            console.log(`Excel共${totalRows}行数据，匹配到${filteredData.length}行`)
          } else {
            // 简单3列格式：不过滤，直接使用所有数据
            filteredData = data
            console.log('简单格式，共', totalRows, '行数据')
          }
          
          // 将解析的数据填充到表格
          const newStockData = filteredData.map(item => ({
            stock_length: item.length || item['长度'] || item['长度(mm)'] || item['长度（mm）'] || item['长度（必填）'] || '',
            stock_demand: item.quantity || item['数量'] || item['根数'] || item['数量（必填）'] || '',
            Is_Must: this.normalizeIsMust(item.is_must || item['是否必用'] || item['是否必用是/否'] || item['是否必用是/否（必填）'] || '是'),
            id: this.uuidfun(),
            isNew: true
          })).filter(item => item.stock_length && item.stock_demand)  // 过滤掉空行
          
          if (newStockData.length > 0) {
            // 询问用户是追加还是替换
            const matchInfo = hasFullFormat ? `（从${totalRows}行中匹配到${newStockData.length}行）` : ''
            this.$confirm(`是否替换现有数据？${matchInfo}\n点击"确定"替换，点击"取消"追加到现有数据后面`, '导入方式', {
              confirmButtonText: '替换',
              cancelButtonText: '追加',
              type: 'info',
              distinguishCancelAndClose: true
            }).then(() => {
              // 替换
              this.resubmit_stockData = newStockData
              this.$message.success(`成功导入 ${newStockData.length} 条数据`)
              this.calcResubmitFeedratio()
            }).catch((action) => {
              if (action === 'cancel') {
                // 追加
                this.resubmit_stockData = [...this.resubmit_stockData, ...newStockData]
                this.$message.success(`成功追加 ${newStockData.length} 条数据`)
                this.calcResubmitFeedratio()
              }
            })
          } else {
            if (hasFullFormat) {
              this.$message.warning(`Excel中没有匹配当前问题（${currentMaterial} φ${currentOuterDiameter}×${currentWallThickness}）的数据`)
            } else {
              this.$message.warning('Excel中没有有效的数据，请检查列名是否包含"长度"和"数量"')
            }
          }
        } else {
          this.$message.warning('Excel解析失败或没有数据')
        }
        
        this.resubmit_excelFileList = []
        if (this.$refs.resubmitExcelUploadRef) {
          this.$refs.resubmitExcelUploadRef.clearFiles()
        }
      }).catch((err) => {
        this.resubmit_loading = false
        console.error('Excel解析错误:', err)
        this.$message.error('Excel解析失败')
        this.resubmit_excelFileList = []
        if (this.$refs.resubmitExcelUploadRef) {
          this.$refs.resubmitExcelUploadRef.clearFiles()
        }
      })
    },
    
    // 标准化材质名称（去除空格，统一大小写）
    normalizeMaterial(material) {
      if (!material) return ''
      return material.replace(/\s+/g, ' ').trim().toUpperCase()
    },
    
    // 匹配规格：从规格字符串（如 φ45×11 或 45x11）提取外径和壁厚进行比较
    matchSpecification(specStr, targetOuterDiameter, targetWallThickness) {
      if (!specStr) return false
      
      // 移除 φ 符号和空格
      let cleanSpec = specStr.replace(/[φΦ\s]/g, '')
      
      // 支持多种分隔符：× x X *
      const parts = cleanSpec.split(/[×xX\*]/)
      if (parts.length >= 2) {
        const outerDiameter = parseFloat(parts[0])
        const wallThickness = parseFloat(parts[1])
        
        // 允许小数点误差
        const odMatch = Math.abs(outerDiameter - targetOuterDiameter) < 0.1
        const wtMatch = Math.abs(wallThickness - targetWallThickness) < 0.1
        
        return odMatch && wtMatch
      }
      return false
    },
    
    // 标准化是否必用字段
    normalizeIsMust(value) {
      if (!value) return '是'
      const v = String(value).trim().toLowerCase()
      if (v === '否' || v === 'no' || v === 'false' || v === '0' || v === 'n') {
        return '否'
      }
      return '是'
    },
    
    // 解析重排Excel文件
    parseResubmitExcel(file) {
      return new Promise((resolve, reject) => {
        const reader = new FileReader()
        reader.onload = (e) => {
          try {
            const data = e.target.result
            const workbook = read(data, { type: 'binary' })
            // 获取第一个sheet
            const firstSheetName = workbook.SheetNames[0]
            const worksheet = workbook.Sheets[firstSheetName]
            // 转换为JSON
            const jsonData = utils.sheet_to_json(worksheet)
            resolve(jsonData)
          } catch (err) {
            reject(err)
          }
        }
        reader.onerror = (err) => {
          reject(err)
        }
        reader.readAsBinaryString(file.file)
      })
    },
    
    // 添加重排原材料行
    addResubmitStockRow() {
      this.resubmit_stockData.push({
        stock_length: '',
        stock_demand: '',
        Is_Must: '是',
        id: this.uuidfun(),
        isNew: true
      })
    },
    
    // 删除重排原材料行
    deleteResubmitStockRow(rowIndex) {
      this.$confirm('确定删除该行原材料数据吗?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.resubmit_stockData.splice(rowIndex, 1)
        this.$message.success('删除成功!')
        this.calcResubmitFeedratio()
      }).catch(() => {
        this.$message.info('已取消删除')
      })
    },
    
    // 确认重排提交
    confirmResubmitProblem() {
      // 数据验证
      for (let item of this.resubmit_stockData) {
        if (!item.stock_length || !item.stock_demand) {
          this.$notify.error({ title: '错误', message: '请填写完整的长度和数量' })
          return
        }
        if (Number(item.stock_length) <= 0 || Number(item.stock_demand) <= 0) {
          this.$notify.error({ title: '错误', message: '长度和数量必须大于0' })
          return
        }
      }
      
      // 判断是新建问题还是重排已有问题
      const isPendingProblem = this.resubmit_currentRow.momsubmitstatus === '-1'
      const confirmMsg = isPendingProblem 
        ? '确定要导入原材料数据并提交求解吗？' 
        : '确定要重新排料吗？将生成新的问题ID并重新计算'
      
      this.$confirm(confirmMsg, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.resubmit_loading = true
        
        // 准备原材料数据
        const materialsDischarger = this.resubmit_stockData.map(item => ({
          momMaterialQuality: this.resubmit_currentRow.mommaterial,
          momOutsideDiameter: this.resubmit_currentRow.momoutsidediameter,
          momWallThickness: this.resubmit_currentRow.momwallthickness,
          momLength: item.stock_length,
          momRootNumber: item.stock_demand,
          momIsUse: item.Is_Must,
          id: item.id,
          isNew: item.isNew
        }))
        
        // 根据是否是新建问题选择不同的接口
        const apiUrl = isPendingProblem 
          ? "/api/dgmompt/dgmomgl/v1.0/Material/createAndSubmitProblem"
          : "/api/dgmompt/dgmomgl/v1.0/Material/resubmitProblem"
        
        const requestData = isPendingProblem 
          ? {
              mompljlbid: this.resubmit_currentRow.mompljlbid,
              mommaterial: this.resubmit_currentRow.mommaterial,
              momoutsidediameter: this.resubmit_currentRow.momoutsidediameter,
              momwallthickness: this.resubmit_currentRow.momwallthickness,
              materialsDischarger: materialsDischarger
            }
          : {
              id: this.resubmit_currentRow.id,
              materialsDischarger: materialsDischarger
            }
        
        this.$http.post(apiUrl, requestData).then((res) => {
          this.resubmit_loading = false
          if (res.status == 200) {
            // 更新当前行的ID和状态
            if (res.data) {
              this.resubmit_currentRow.id = res.data.newId
              this.resubmit_currentRow.momsubmitstatus = res.data.momsubmitstatus
              this.resubmit_currentRow.momcalculatestatus = res.data.momcalculatestatus
              this.resubmit_currentRow.momsubmittime = res.data.momsubmittime
              this.resubmit_currentRow.momcalculatetime = res.data.momcalculatetime
            }
            const successMsg = isPendingProblem ? '创建问题并提交成功' : '重排提交成功'
            this.$notify.success({ title: '成功', message: successMsg })
            // 关闭弹窗
            this.resubmit_popup = false
            // 刷新问题列表
            setTimeout(() => {
              this.get_queryProblemDisasmList()
            }, 500)
          } else {
            this.$notify.error({ title: '错误', message: res.info || '操作失败' })
          }
        }).catch(() => {
          this.resubmit_loading = false
          this.$notify.error({ title: '错误', message: '操作失败，请重试' })
        })
      }).catch(() => {})
    },
    
    // 生成uuid
    uuidfun() {
      var s = [];
      var hexDigits = "0123456789abcdef";
      for (var i = 0; i < 36; i++) {
        s[i] = hexDigits.substr(Math.floor(Math.random() * 0x10), 1);
      }
      s[14] = "4";
      s[19] = hexDigits.substr((s[19] & 0x3) | 0x8, 1);
      s[8] = s[13] = s[18] = s[23] = "-";
      var uuid = s.join("");
      return uuid;
    },
    
    // 1生成焊缝 2生产订单
    ProductionOrder(row, type) {
      if (type == 2) {
        this.$confirm('确定要将当前数据生成订单吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/generatOrderByPjljbid", { mompljlbid: row.id }).then((res) => {
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
              this.$notify.success({ title: '成功', message: res.info });
              this.loadData()
            } else {
              this.$notify.error({ title: '错误', message: res.info });
            }
          });
        }).catch(() => {

        });
      } else {
         this.$confirm('确定要将当前数据生成焊缝吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
           this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/generatHfDataByPjljbid", { mompljlbid: row.id }).then((res) => {
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close(); });
            if (res.status == 200) {
              this.$notify.success({ title: '生成焊缝', message: res.info });
              // this.loadData()
            } else {
              this.$notify.error({ title: '错误', message: res.info });
            }
          });
        }).catch(() => {

        });
       
      }

    },
    // 判断数组内是否都是相同的
    isAllSame(arr) {
      return arr.length === 0 || arr.every(item => item === arr[0]);
    },
    // 判断数组最大数
    findMax(arr) {
      let max = Math.max(...arr);
      return max;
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
    // 判断是否存在 是否手弯 字段
    hasEmail(array) {
      for (let i = 0; i < array.length; i++) {
        if (array[i].hasOwnProperty('是否手弯')) {
          return true;
        }
      }
      return false;
    },
       // this.blankingList_data = result   //结果导入列表（吕霞的接口）
              // this.Sharedsegmentdata = Sharedsegmentdata  //共用端数据赋值
    // 计算料单
    calculateBlankSheet(blankingList_data,Sharedsegmentdata) {
      this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/calculateBlankSheet", {
        blankingSheetList: blankingList_data,
      }).then((res) => {
        this.loading = false
        if (res.status === 200) {
          this.blankingList_data = res.data
          this.Sharedsegmentdata = Sharedsegmentdata
          setTimeout(() => {
             let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close(); });
          }, 1000);
        } else {
          this.$notify.error({ title: '错误', message: res.info||'计算料单失败！'+res.status });
        }
      });
    },
    //导入文件
    getExcelyuancail(file) {
      this.blankingList_data = []
      let name = file.file.name.split('.')
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.$message.error("格式错误！请重新选择");
        this.fileListyuancail = []; //清空数据
        return;
      }
      this.loading = true
      setTimeout(() => {
        this.analysis(file).then((tableJson) => {
          this.filedata = file
          if (tableJson && tableJson.length > 0) {
            this.loading = true
            //成功解析出数据 dataExcel1落料单  dataExcel2切法
            // console.log(tableJson[tableJson.length-1])
            // if(tableJson[tableJson.length-1].sheetName=='共用段数据'){
            let Sharedsegment = tableJson[tableJson.length - 1].sheet
            const Sharedsegmentdata = Sharedsegment.map((obj) => {
              return {
                jobnumber: obj["工号"],
                partdrawingno: obj["部件图号"],
                componentdrawingno: obj["零件图号"],
                elementdrawingno: obj["元件图号"],
                continuoussegmentnumber: obj["连续段号"],
                material: obj["材质"],
                specification: obj['规格'],
                blankinglength: obj['长度'],
                momleftchamfer: obj['左倒角'],
                momrightchamfer: obj['右倒角'],
                momleftpolish: obj['左磨光'],
                momrightpolish: obj['右磨光'],
                momleftinsideboring: obj['左内镗'],
                momrightinsideboring: obj['右内镗'],
                momleftweld: obj['左侧焊口'],
                momrightweld: obj['右侧焊口'],
                mombendnumber: obj['弯头数'],
                momextrusionnumber: obj['挤压数'],
                mombendradius: obj['弯曲半径'],
                momweldwallthickness: obj['焊口壁厚'],
                momdesignquantity: obj['设计数量'],
                momshareddesignquantity: obj['共用设计总量'],
                mompljlbid: this.selectData[0].id,
              };
            });
            Sharedsegmentdata.forEach(item => {
              item.jobnumber = item.jobnumber + ''
            })

            // console.log('共用段原数据',Sharedsegment)
            // console.log('共用段封装后数据',this.Sharedsegmentdata)
            // }

            let dataExcel = tableJson[0];
            for (let index = 0; index < dataExcel.sheet.length; index++) {
              if (this.hasEmail(dataExcel.sheet) == false) {
                this.fileListyuancail = []; //清空数据
                this.loading = false
                this.$message.error("模版中不存在是否手弯字段，请下载最新模版进行导入！"); return
              }
            }
            let dataExcel2 = tableJson[1];
            const result = dataExcel.sheet.map((obj) => {
              return {
                jobnumber: obj["工号"],
                partdrawingno: obj["部件图号"],
                componentdrawingno: obj["零件号"],
                elementdrawingno: obj["元件图号"],
                segmentnumber: obj["段号"],
                material: obj["材质"],
                specification: obj['规格'],
                blankinglength: obj['下料长度'],
                blankingnumber: obj['下料数量'],
                momleftweld: obj['左侧焊口'],
                momleftchamfer: obj['左倒角'],
                momleftinsideboring: obj['左内镗'],
                momrightchamfer: obj['右倒角'],
                momrightinsideboring: obj['右内镗'],
                momleftpolish: obj['左磨光'],
                momrightpolish: obj['右磨光'],
                momleftnecking: obj['左缩口'],
                momrightnecking: obj['右缩口'],
                momrightweld: obj['右侧焊口'],
                mombendnumber: obj['弯头数'],
                momextrusionnumber: obj['挤压数'],
                momishandbend: obj['是否手弯'],
                mombendradius: obj['弯管半径'],
                momballdiameter: obj['通球直径'],
                momWeldType: obj['焊缝类型'],
                momremark: obj['备注'],
                tubepaneldrawingno: obj['管屏图号'],
                mompljlbid: '',
                momisspacebend: obj['是否空间弯'],
                momisouterring: obj['是否外圈'],
                momisinnerring: obj['是否内圈'],
                momweldingdirection: obj['焊接方向']
              };
            });

            const result2 = dataExcel2.sheet.map((obj) => {
              return {
                materiallength: obj["用料长度"],
                materialnumber: obj["用料数量"],
                material: obj["材质"],
                specification: obj["规格"],
                length1: obj["长度1"],
                number1: obj["数量1"],
                length2: obj["长度2"],
                number2: obj["数量2"],
                length3: obj["长度3"],
                number3: obj["数量3"],
                length4: obj["长度4"],
                number4: obj["数量4"],
                length5: obj["长度5"],
                number5: obj["数量5"],
                length6: obj["长度6"],
                number6: obj["数量6"],
              };
            });
            const result3 = dataExcel.sheet.map((obj) => {
              return {
                momjobnumber: obj["工号"],
                mompartdrawno: obj["部件图号"],
                momcompdrawno: obj["零件号"],
                momelementdrawno: obj["元件图号"],
                momno: obj["段号"],
                mommaterial: obj["材质"],
                momspecifications: obj['规格'],
                momsubstitution: obj['代用情况'],
                momcuttinglength: obj['下料长度'],
                momcuttingqty: obj['下料数量'],
                momleftweld: obj['左侧焊口'],
                momleftchamfer: obj['左倒角'],
                momleftinsideboring: obj['左内镗'],
                momrightchamfer: obj['右倒角'],
                momrightinsideboring: obj['右内镗'],
                momleftpolish: obj['左磨光'],
                momrightpolish: obj['右磨光'],
                momleftnecking: obj['左缩口'],
                momrightnecking: obj['右缩口'],
                momrightweld: obj['右侧焊口'],
                momnecking: obj['缩口'],
                mombendnumber: obj['弯头数'],
                momishandbend: obj['是否手弯'],
                momextrusionnumber: obj['挤压数'],

                mombendradius: obj['弯管半径'],
                mompassballdiameter: obj['通球直径'],
                momWeldType: obj['焊缝类型'],
                momnotes: obj['备注'],
                momleftchamfermanhours: obj['左倒角单件工时'],
                momrightchamfermanhours: obj['右倒角单件工时'],
                momleftinsideboringmanhours: obj['左内镗单件工时'],
                momrightinsideboringmanhours: obj['右内镗单件工时'],
                momleftpolishmanhours: obj['左磨光单件工时'],
                momrightpolishmanhours: obj['右磨光单件工时'],
                momleftneckingmanhours: obj['左缩口单件工时'],
                momrightneckingmanhours: obj['右缩口单件工时'],
                momneckingmanhours: obj['缩口单件工时'],
                mommachineweldmanhours: obj['机焊单件工时'],
                momhandargonmanhours: obj['手氩单件工时'],
                mommachinebendmanhours: obj['机弯单件工时'],
                mommachinebendrootmanhours: obj['机弯单根工时'],
                momhandbendmanhours: obj['手弯单件工时'],
                momhandbendrootmanhours: obj['手弯单根工时'],
                momweldwallthickness: obj['焊口壁厚'],
                mommaterialqualitymerge: obj['管子材质合并'],
                momweldingwiregrade: obj['锅规焊丝牌号'],
                momweldingwirespecs: obj['锅规焊丝规格'],
                momasmeweldingwiregrade: obj['asme焊丝牌号'],
                momasmeweldingwirespecs: obj['asme焊丝规格'],
                momweldingstandard: obj['锅规焊接规范'],
                momasmeweldingstandard: obj['asme焊接规范'],
                momlsaggregationtask: obj['是否生成聚合任务'],
                momlscommonsection: obj['是否可作为共用段'],
                momtubescreendrawnd: obj['管屏图号'],
                mompljlbid: '',
                momlsspatialcurvature: obj['是否空间弯'],
                momlsoutercircle: obj['是否外圈'],
                momlnnercircle: obj['是否内圈'],
                momweldingposition: obj['焊接方向']
              };
            });
            let show = true
            let show2 = true
            let show3 = true

            result.forEach(item1 => {
              item1.jobnumber = item1.jobnumber + ''  //工号转成字符串形式
              item1.momisspacebend = item1.momisspacebend == '是' ? 1 : 0   //是否空间弯
              item1.momisouterring = item1.momisouterring == '是' ? 1 : 0   //是否外圈
              item1.momishandbend = item1.momishandbend == '1' ? '手弯' : '机弯'   //是否手弯
              // item1.momisinnerring=item1.momisinnerring=='是'?1:0  //是否内圈
              item1.momweldingdirection = item1.momweldingdirection == '正' ? 0 : 1  //焊接方向
              item1.mompljlbid = this.selectData[0].id
              this.momjobnumbers.forEach(item => {
                if (item1.jobnumber != item) {
                  show = false
                }
              })
            })
            result.forEach(item1 => {
              if (!item1.componentdrawingno) {
                show3 = false
              }
              this.mompartsdrawingnumbers.forEach(item => {
                if (item1.partdrawingno != item) {
                  show2 = false
                }
              })
            })
            result2.forEach(item2 => {
              item2.length1 = item2.length1 || ''
              item2.number1 = item2.number1 || ''
              item2.length2 = item2.length2 || ''
              item2.number2 = item2.number2 || ''
              item2.length3 = item2.length3 || ''
              item2.number3 = item2.number3 || ''
              item2.length4 = item2.length4 || ''
              item2.number4 = item2.number4 || ''
              item2.length5 = item2.length5 || ''
              item2.number5 = item2.number5 || ''
              item2.length6 = item2.length6 || ''
              item2.number6 = item2.number6 || ''
            })
            result3.forEach(item1 => {
              item1.momjobnumber = item1.momjobnumber + ''  //工号转成字符串形式
              item1.momlsspatialcurvature = item1.momlsspatialcurvature == '是' ? 1 : 0   //是否空间弯
              item1.momlsoutercircle = item1.momlsoutercircle == '是' ? 1 : 0   //是否外圈
              item1.momishandbend = item1.momishandbend == '1' ? '手弯' : '机弯'   //是否手弯
              // item1.momisinnerring=item1.momisinnerring=='是'?1:0  //是否内圈
              item1.momweldingposition = item1.momweldingposition == '正' ? 0 : 1  //焊接方向
              item1.mompljlbid = this.selectData[0].id
            })
            this.fileListyuancail = []; //清空数据
            this.loading = false
            if (show == false) {
              this.$message.error("已选择工号与导入数据工号不一致，无法导入！"); return
            } else if (show2 == false) {
              this.$message.error("已选择部件图号与导入数据部件图号不一致，无法导入！"); return
            } else if (show3 == false) {
              this.$message.error("模版中的零件号字段未完善，请完善后重新导入！！"); return
            } else {
              let [mombendnumbershow, mombendnumbershow2] = [false, false]
              for (let index = 0; index < result.length; index++) {
                let item = result[index]
                if (!result[index].momWeldType) {
                  this.$message.error({ title: '温馨提示', message: "模版中存在焊缝类型为空的数据，请维护后再上传！" }); return
                }
                if (result[index].mombendnumber && !result[index].mombendradius) {
                  mombendnumbershow = true
                  mombendnumbershow2 = false
                }
                if (!result[index].mombendnumber && result[index].mombendradius) {
                  mombendnumbershow = false
                  mombendnumbershow2 = true
                }
                // 判断是否存在双R 是否有/ 是否有（）
                if(item.mombendradius){
                  item.mombendradius=item.mombendradius+''
                  let hasParentheses = /[\(\)（）]/.test(item.mombendradius)
                  if(this.ishasTwoRs(item.mombendradius)||item.mombendradius.includes('/')||hasParentheses){
                      // 是否有两个R  是否存在两个（）是否包含/ R后面是否有数字 判断（）里面是否有数字不允许小数
                      if(!this.ishasTwoRs(item.mombendradius)||!this.ishasTwoParentheses(item.mombendradius)||!item.mombendradius.includes('/')||!this.allRFollowedByNumber(item.mombendradius)||!this.hasValidNumbers(item.mombendradius)){
                        //  console.log("是否有两个R",this.ishasTwoRs(item.mombendradius),"是否存在两个（）",this.ishasTwoParentheses(item.mombendradius),"是否包含/",item.mombendradius.includes('/'),"R后面是否有数字",this.allRFollowedByNumber(item.mombendradius),"判断（）里面是否有数字不允许小数",this.hasValidNumbers(item.mombendradius));
                        this.$message.error({ title: '温馨提示', message: "请规范表格第"+(index+2)+"行的弯管半径格式！" }); return
                      }
                  }
                }
              }
              if (mombendnumbershow == true) {
                this.$notify.warning({ title: '温馨提示', message: "该料单未有对应的弯管半径，请查看！" });
              }
              if (mombendnumbershow2 == true) {
                this.$notify.warning({ title: '温馨提示', message: "该料单未有对应的弯头数，请查看！" });
              }
              let [specification1, specification2, numlist] = [[], [], []]
              result.forEach(item => {
                specification1 = item.specification.split('φ')
                specification2 = specification1[1].split('×')
                item.nums = specification2[0]
                numlist.push(specification2[0])
              })
              // 判断是否都是一样的就赋值内圈
              if (this.isAllSame(numlist) == true) {
                result.forEach(item => {
                  item.momisouterring = 1
                })
              } else {
                // 否则就走以前的逻辑
                result.forEach(item => {
                  if (item.nums == this.findMax(numlist)) {
                    item.momisouterring = 1
                  } else {
                    item.momisouterring = 0
                  }
                })
              }

              this.Cuttingmethod = result2   //排料升版列表
              this.saveBlankSheet = result3
              if(this.resultitle=='结果导入'){
                this.calculateBlankSheet(result,Sharedsegmentdata)
              }
           
            }
          } else {
            this.fileListyuancail = []; //清空数据
            this.$message.error("数据导入失败！");
          }
          setTimeout(() => {
            this.loading = false
          }, 500);
        });
      }, 100);
    },
    // 判断（）里面是否存在数字 不允许出现小数
    hasValidNumbers(title){
      // 匹配所有中英文括号及其内容
      // 捕获括号内的内容进行验证
      const regex = /([(（])(.*?)([)）])/g;
      let match;
      let allValid = true;

      // 逐个检查每个括号内的内容
      while ((match = regex.exec(title)) !== null) {
        const content = match[2]; // 获取括号内的内容
        // 检查内容是否为纯整数（不包含小数点）
        if (!/^\d+$/.test(content)) {
          allValid = false;
          break; // 发现无效内容立即退出循环
        }
      }
      return allValid; 
    },
    // 判断R后面是否存在数字
    allRFollowedByNumber(title) {
      // 先将标题转为字符串，避免非字符串类型报错
      const str = String(title);
      // 获取所有R的位置
      const rPositions = [];
      let index = str.indexOf('R');
      
      // 收集所有R的索引位置
      while (index !== -1) {
        rPositions.push(index);
        index = str.indexOf('R', index + 1);
      }
      
      // 检查每个R后面是否是数字
      return rPositions.every(pos => {
        // 确保不会超出字符串长度
        if (pos + 1 >= str.length) return false;
        // 检查R后面的字符是否为数字
        return !isNaN(parseInt(str[pos + 1], 10));
      });
    },
    // 判断是否存才两()
    ishasTwoParentheses(title){
      // 匹配所有英文括号()和中文括号（）
      const parenthesisMatches = title.match(/[()（）]/g);
      // 判断是否存在至少两个括号
      // 先检查是否有匹配结果，再判断数量是否>=2
      const hasAtLeastTwoParentheses = parenthesisMatches && parenthesisMatches.length >= 4;
      return hasAtLeastTwoParentheses;
    },
    // 判断是否有双R
    ishasTwoRs(title){
      const matches = title.match(/R/g);
      // 判断是否找到恰好两个R
      const hasTwoRs = matches && matches.length === 2;
      return hasTwoRs;
    },
    // 获取排料结果
    set_saveBillOfMaterials() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/saveBillOfMaterials", {
        billOfMaterials: this.saveBlankSheet
      }).then((res) => {
        if (res.status === 200) {
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => { loadingInstance.close(); });
          this.$notify.success({ title: '成功', message: res.info });
        } else {
          this.$notify.error({ title: '错误', message: res.info });
        }
      });
    },
    // 获取排料结果
    get_Discharge_results(id) {
      this.loading = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryTempDischargeResult", {
        mompljlbid: id,
      }).then((res) => {
        // console.log('获取排料结果数据',res)
        this.loading = false
        if (res.status === 200) {
          this.Discharge_results_data = res.cuttingList;
          this.blankingList = res.blankingList;
        } else {
          this.Discharge_results_data = [];
          this.blankingList = [];
          this.$notify.error({
            title: '错误',
            message: res.info
          });
        }
      });
    },
    // 主列表行点击事件
    handleRowClick(row) {
      this.loading = true
      this.handleRowClickdata = row
      // this.momimportqf=row.momimportqf
      this.tableDatadata = {
        momjobnumber: row.momjobnumber,
        momcomponentdrawingno: row.momcomponentdrawingno
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryRawMaterialList", {
        mompljlbid: row.id,
      }).then((res) => {
        this.loading = false
        if (res.status === 200) {
          this.material_detail = res.data;
        } else {
          this.material_detail = []
          this.$notify.error({
            title: '错误',
            message: res.info
          });
        }
      });
    },
    // 排料预览结果导出数据
    exportExcel() {
      if (this.Discharge_results_data.length == 0 && this.blankingList.length == 0) {
        this.$notify.error({ title: '温馨提示', message: '暂无可导出数据！' }); return
      }
      this.disabled = true
      var sheet1 = XLSX.utils.table_to_sheet(document.querySelector("#out-table1"))
      var sheet2 = XLSX.utils.table_to_sheet(document.querySelector("#out-table2"))
      var wb = XLSX.utils.book_new()
      XLSX.utils.book_append_sheet(wb, sheet2, "落料单")
      XLSX.utils.book_append_sheet(wb, sheet1, "切法")
      var wbout = XLSX.write(wb, {
        bookType: "xlsx",
        bookSST: true,
        type: "array"
      });
      setTimeout(() => {
        this.disabled = false
      }, 1000);
      try {
        FileSaver.saveAs(
          new Blob([wbout], { type: "application/octet-stream" }),
          "排料结果.xlsx"
        );
        this.$notify.success({ title: '成功', message: '排料结果导出成功！' })
      } catch (e) {
        // console.log('导出失败', e)
        this.$notify.error({ title: '失败', message: '排料结果导出失败！' })
      }
    },

    // 原材料导入弹窗关闭事件
    rawmaterialshow_close() {
      this.Cuttingmethod = []
      this.rawmaterialshow = false
      this.momrawbatchid = ''
      this.momrawbatch = ''
      this.loading = false
      this.Sharedsegmentdata = []
      this.materialcategoryids = []
      this.blankingList_data = []
    },
    // 1结果导入弹窗确定事件 
    rawmaterialshow_save(e) {
      if (this.resultitle == '排料升版') {
        this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/reImportDischargeResut", {
          blankingSheetList: this.blankingList_data,
          cuttingPipeList: this.Cuttingmethod,
          sharedSegmentList: this.Sharedsegmentdata
        }).then((res) => {
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status === 200) {
            this.rawmaterialshow = false
            this.blankingList_data = []
            this.Cuttingmethod = []
            this.Sharedsegmentdata = []
            this.$notify.success({ title: '成功', message: res.info });
            this.set_saveBillOfMaterials()
            // setTimeout(() => {
            //   this.rawmaterialExcel(this.filedata)
            //   this.set_saveBillOfMaterials()
            //   this.ProductionOrder(this.selectData[0],1)
            // }, 200);
          } else {
            this.$notify.error({
              title: '错误',
              message: res.info
            });
          }
        });
      } else {
        this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/saveBlankSheet", {
          blankingSheetList: this.blankingList_data,
          sharedSegmentList: this.Sharedsegmentdata
        }).then((res) => {
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => { loadingInstance.close(); });
          // console.log('导入排料结果',res)
          if (res.status === 200) {
            this.rawmaterialshow = false
            this.blankingList_data = []
            this.Sharedsegmentdata = []
            this.Cuttingmethod = []
            this.$notify.success({ title: '成功', message: res.info });
            this.set_saveBillOfMaterials()
          } else {
            this.$notify.error({ title: '失败', message: res.info });
          }
        });
      }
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
    saveclick(e) {
      if (e == 1) {
        this.Discharge_results_data = []
        this.blankingList = []
        this.modal_show = false;
        // this.problem_show=true
      } else {
        if (this.problemList.length == 0) {
          this.$notify.error({ title: '错误', message: '暂无数据可以合并' }); return
        }
        this.loading = true
        this.disabled = true
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/getMergeResult", { mompljlbid: this.selectData[0].id }).then((res) => {
          this.loading = false
          this.disabled = false
          if (res.status == 200) {
            this.problemList = []
            this.problem_show = false
            this.$notify.success({ title: '成功', message: res.info });
          } else {
            this.$notify.error({ title: '错误', message: res.info });
          }
        });

      }
    },
    cancellationclose() {
      this.loading = false
      this.disabled = false
      this.problemList = []
      this.problem_show = false
      this.loadData(1)
    },
    // 弹窗取消
    cancellation(e) {
      if (e == 2) {
        if (this.problemList.length == 0) {
          this.loading = false
          this.disabled = false
          this.problemList = []
          this.problem_show = false
          return
        }
        this.$confirm('此操作将会把问题列表和排料数据删除, 是否继续?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.loading = true
          this.disabled = true
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/deleteMaterialRecordDetail", { mompljlbid: this.selectData[0].id }).then((res) => {
            if (res.status == 200) {
              this.loading = false
              this.disabled = false
              this.problemList = []
              this.problem_show = false
              this.$message({
                type: 'success',
                message: '操作成功!'
              });
            } else {
              this.loading = false
              this.disabled = false
              this.$message({
                type: 'error',
                message: res.info
              });
            }
          });

        }).catch(() => {

        });

      } else {
        this.loading = false
        this.Discharge_results_data = []
        this.blankingList = []
        this.modal_show = false;
      }

    },

    tubeizingDateclickShowclick(e) {
      if(e==1){
        // console.log('提交排料完成回调',1)
        this.add(4)
      }
      this.tubeiZingShow = false
      this.tubeizingDateclickShow = false
      this.$refs.tubeizing.tableData = []
      this.$refs.tubeizing.clearSelectionclick();
    },
    // 详情分页条数
    sizePageSize(e) {
      // console.log(e)
      this.queryVo.limitlength = e;
    },
    // 详情分页点击
    currentnumber(e) {
      this.queryVo.startpage = e;
      this.loadData();
    },
    // 管子排料  第一个弹窗点击确定按钮
    selectDataclick11(e) {
      if (e.length == 0) {
        this.$message({
          type: 'error',
          message: '请选择需要排料的数据!'
        });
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
    // 结果导入文件  请求后台接口
    async uploadfun(file) {
      const formData = new FormData()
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
            this.$notify.success({
              title: '成功',
              message: data.info
            });
          } else {
            this.fileList = []; //清空数据
            this.$notify.error({
              title: '错误',
              message: data.info || '系统错误！'
            });
          }
        })
      }, 500);
    },
    //结果导入文件  
    getExcel(file) {
      let name = file.file.name.split('.')
      const types = name[name.length - 1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.$message("格式错误！请重新选择");
        this.fileList = []
        this.$refs.getExcelupload.clearFiles()
        return;
      }
      this.disabled = true
      this.fileList = []
      this.uploadfun(file);
      this.$refs.getExcelupload.clearFiles()
    },

    // 数据加载方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1
      }
      this.tableDatadata = {}
      this.material_detail = []
      let datas = this.queryVo
      datas.startpage = this.isPagination.pageNumber
      datas.limitlength = this.isPagination.pageSize
      this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryDischargeRecordList", JSON.stringify(datas)).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
        if (Array.isArray(res.data)) {
          this.tableData = res.data;
          this.isPagination.total = res.count
          if (res.data.length > 0) {
            res.data.forEach(item => {
              if (this.momrawbatchid == item.id) {
                this.momrawbatch = item.momrawbatch
              }
            })
          }
        } else {
          this.tableData = [];
        }
      }); return
    },
    //   继续执行  结果导入  排料预览 
    add(e) {
      window.localStorage.setItem('selectData', JSON.stringify(this.selectData))
      let [momjobnumbers, mompartsdrawingnumbers] = [[], []]
      this.selectData.forEach((item, index) => {
        momjobnumbers.push(item.momjobnumber);
        mompartsdrawingnumbers.push(item.momcomponentdrawingno);
      });
      this.momjobnumbers = Array.from(new Set(momjobnumbers));
      this.mompartsdrawingnumbers = Array.from(new Set(mompartsdrawingnumbers));

      if (e == 1) {
        if (this.selectData.length > 1) {
          this.$message({
            type: 'warning',
            message: '只能选择一条数据进行操作!'
          });
          return;
        } else {
          this.tubeiZingShow = true;
          this.$refs.tubeizing.loadData()
        }
        return
      } else if (e == 2) {
        this.selectData
        for (let index = 0; index < this.selectData.length; index++) {
          if (this.selectData[index].momisgenerateorder == 1) {
            this.$message.error("已选中的数据中包含订单已生成，请重新选择"); return
          }
        }
        this.resultitle = '结果导入'
        this.rawmaterialshow = true
      } else if (e == 3) {
        if (this.selectData.length > 1) {
          this.$message({
            type: 'warning',
            message: '只能选择一条数据进行预览!'
          });
          return;
        } else {
          this.get_Discharge_results(this.selectData[0].id)
          this.loadings = true;
          this.modal_show = true;
        }
      } else if (e == 4) {
           this.problem_show = true
        setTimeout(() => {
          this.get_queryProblemDisasmList()
        }, 100);
      } else if (e == 5) {
        this.resultitle = '排料升版'
        this.rawmaterialshow = true
      } else {
        if (this.selectData[0].momelementdrawpath) {
          let arr = JSON.parse(this.selectData[0].momelementdrawpath)
          this.previewList = arr.map(item=>({'address': item}))
          this.pdfshow = true
        } else {
          this.$message({ type: 'error', message: '暂无可预览的数据，请先上传!' });
        }
      }
    },
    handleClose() {
      this.dialogVisible = false
    },
    // 计算供料比方法
    methodofcalculation(json) {
      // this.arrlist.forEach(item=>{
      let Feedratio = 0 //供料比小于99.25%时显示绿色小圆标识，大于时显示红色（提示需加料）
      let counts = 0  //零件总长总长度
      let Stocknum = 0 //原材料总长度
      json.Pipe.forEach(items => {
        counts += Number(items.pipe_demand) * Number(items.pipe_length)
      })
      json.Stock.forEach(item2 => {
        Stocknum += Number(item2.stock_demand) * Number(item2.stock_length)
      })
      Feedratio = ((counts / Stocknum) * 100).toFixed(2)
      // })
      //  console.log(this.arrlist)
      return Feedratio
    },
    //计算日期-提交日期
    calculateTimeDiff(start, end) {
      try {
        const startDate = new Date(start);
        const endDate = new Date(end);
        if (isNaN(startDate) || isNaN(endDate)) {
          throw new Error('无效的日期格式，请使用 YYYY-MM-DD HH:MM:SS 格式');
        }
        const diff = endDate - startDate;
        if (diff < 0) return '结束时间早于开始时间';
        const seconds = Math.floor(diff / 1000);
        const minutes = Math.floor(seconds / 60);
        const hours = Math.floor(minutes / 60);
        const days = Math.floor(hours / 24);
        return {
          total_seconds: seconds,
          total_minutes: minutes,
          total_hours: hours,
          total_days: days,
          formatted: `${days}天 ${hours % 24}小时 ${minutes % 60}分`
          // 钟 ${seconds % 60}秒
        };
      } catch (e) {
        return { error: e.message };
      }
    },

    // 获取问题分解列表
    get_queryProblemDisasmList(isIncrementalUpdate = false) {
      // 如果是增量更新，不显示loading，静默查询
      if (!isIncrementalUpdate) {
        this.$Loading.service();
        this.loading = true
      }
      
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryProblemDisasmList", { mompljlbid: this.selectData[0].id }).then((res) => {
        this.loading = false
        if (res.status == 200) {
          // 保存当前选中的数据ID和选中状态
          const currentSelectedId = this.problemListform ? this.problemListform.id : null
          const currentCheckedIds = []
          if (this.problemList && this.problemList.length > 0) {
            this.problemList.forEach(item => {
              if (item.isChecked) {
                currentCheckedIds.push(item.id)
              }
            })
          }
          
          let momcalculatetimearr = []
          let hasNewResult = false // 标记是否有新的计算结果
          
          if (res.data && res.data.length > 0) {
            // 如果是增量更新，对比新旧数据，找出有计算结果的新数据
            if (isIncrementalUpdate && this.problemList && this.problemList.length > 0) {
              res.data.forEach(newItem => {
                // 跳过待导入的数据
                if (newItem.momsubmitstatus === '-1') {
                  return
                }
                
                // 找到对应的旧数据
                const oldItem = this.problemList.find(old => old.id === newItem.id)
                
                // 如果旧数据没有计算完成时间，但新数据有，说明计算完成了
                if (oldItem && !oldItem.momcalculatetime && newItem.momcalculatetime) {
                  hasNewResult = true
                  // 只更新这一条数据
                  const index = this.problemList.findIndex(item => item.id === newItem.id)
                  if (index !== -1) {
                    // 保留原有的选中状态
                    newItem.isChecked = oldItem.isChecked
                    // 计算供料比和时长
                    newItem.Feedratio = 0
                    // 安全解析momproblemjson
                    if (newItem.momproblemjson) {
                      try {
                        newItem.json = JSON.parse(newItem.momproblemjson)
                        newItem.Feedratio = this.methodofcalculation(newItem.json)
                      } catch (e) {
                        console.error('解析问题JSON失败:', e)
                        newItem.json = null
                      }
                    } else {
                      newItem.json = null
                    }
                    newItem.Calculationduration = newItem.momcalculatetime ? this.calculateTimeDiff(newItem.momsubmittime, newItem.momcalculatetime).formatted : ''
                    // 使用Vue.set确保响应式更新
                    this.$set(this.problemList, index, newItem)
                    this.$notify.success({ 
                      title: '计算完成', 
                      message: `材质 ${newItem.mommaterial} 规格 ${newItem.momoutsidediameter}×${newItem.momwallthickness} 的计算已完成` 
                    })
                  }
                } else if (oldItem) {
                  // 保持原有数据不变（包括选中状态）
                  const index = this.problemList.findIndex(item => item.id === newItem.id)
                  if (index !== -1) {
                    this.$set(this.problemList, index, oldItem)
                  }
                }
                
                // 检查是否还有未完成的数据（排除待导入的）
                if (!newItem.momcalculatetime && newItem.momsubmitstatus !== '-1') {
                  momcalculatetimearr.push(newItem)
                }
              })
            } else {
              // 首次加载或非增量更新，正常处理所有数据
              res.data.forEach(item => {
                // 待导入的数据（momsubmitstatus === '-1'）没有问题JSON，跳过计算
                if (item.momsubmitstatus === '-1') {
                  item.Feedratio = 0
                  item.json = null
                  item.Calculationduration = ''
                  return // 跳过待导入的数据
                }
                
                if (!item.momcalculatetime) {
                  momcalculatetimearr.push(item)
                }
                item.Feedratio = 0
                // 安全解析momproblemjson
                if (item.momproblemjson) {
                  try {
                    item.json = JSON.parse(item.momproblemjson)
                    item.Feedratio = this.methodofcalculation(item.json)
                  } catch (e) {
                    console.error('解析问题JSON失败:', e)
                    item.json = null
                  }
                } else {
                  item.json = null
                }
                item.Calculationduration = item.momcalculatetime ? this.calculateTimeDiff(item.momsubmittime, item.momcalculatetime).formatted : ''
                // 恢复选中状态
                if (currentCheckedIds.includes(item.id)) {
                  item.isChecked = true
                }
              })
              this.problemList = res.data
              
              // 恢复选中的数据
              if (currentSelectedId) {
                const selectedItem = this.problemList.find(item => item.id === currentSelectedId)
                if (selectedItem) {
                  this.problemListform = selectedItem
                }
              }
            }
          }
          
          if (!isIncrementalUpdate) {
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close(); });
          }
          
          // 如果没有计算时间的数组长度大于0 并且弹窗处于打开状态 就执行定时任务 60秒请求一次
          // 但只在有未完成数据时才继续轮询
          if (momcalculatetimearr.length > 0 && this.problem_show) {
            setTimeout(() => {
              if (this.problem_show) { // 再次确认弹窗还在打开状态
                this.get_queryProblemDisasmList(true) // 增量更新模式
              }
            }, 60000);
          }
         
        } else {
          this.$notify.error({ title: '错误', message: res.info });
        }
      });
    },

    // 查询排料结果数据
    async dischargeResult(id) {
      let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/fetchDischargeResult?orderId=" + id, {
        method: "get",
        headers: {
          "Content-Type": "application/json"
        },
      })
      this.loadings = false;
      setTimeout(() => {
        res.json().then((data) => {
          if (res.status == 200) {
            if (data.data.length > 0) {
              data.data.forEach((item, index) => {
                item.momresultrate = (item.momresultrate * 100)
                this.momresultrate = Math.max(Number(item.momresultrate))
                item.arrlist = []
                let mompipesection = item.mompipesection.split(",")
                mompipesection.forEach((items, index) => {
                  item.arrlist.push({
                    name: '管段' + (index + 1),
                    numbers: items
                  })
                })
              });
              this.momresultrate = this.momresultrate.toFixed(2)
              this.Discharge_results_data = data.data
              this.format()
            } else {
              this.momresultrate = ''
            }
            this.blankingList = data.blankingList
          } else {
            this.$notify.error({
              title: '错误',
              message: '系统繁忙，请稍后再试！'
            });
          }

        })
      }, 1000);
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
      this.queryVo.momjobnumber = '',
        this.queryVo.momcomponentdrawingno = '',
        this.isPagination.pageNumber = 1;
      this.queryVo.momisgenerateorder = '',
        this.queryVo.momisgenerateorderbatch = '',
        this.queryVo.momisgeneratedispatchorder = '',
        this.loadData()
      return
    },
    //101原材料弹窗 一页显示条数  
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.loadData()
    },
    // 101 原材料弹窗 页码
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.loadData()
    },
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e
    },
    
    // ========== 排料单生成相关方法 ==========
    
    // 打开排料单生成对话框
    async openMaterialScheduleDialog() {
      if (this.problemList.length === 0) {
        this.$notify.error({ title: '错误', message: '暂无问题分解数据' });
        return;
      }
      
      // 检查是否有已计算完成的问题
      const calculatedProblems = this.problemList.filter(p => p.momcalculatestatus === '1');
      if (calculatedProblems.length === 0) {
        this.$notify.warning({ title: '警告', message: '没有已计算完成的排料结果，请先等待计算完成' });
        return;
      }
      
      this.materialScheduleDialogVisible = true;
      this.scheduleLoading = true;
      this.scheduleActiveTab = 'results';
      
      this.addDebugLog('info', '排料单', '打开排料单生成对话框', {
        problemListCount: this.problemList.length,
        calculatedProblems: this.problemList.filter(p => p.momcalculatestatus === '1').length
      });
      
      try {
        // 1. 获取BOM数据（包含最大版本选择）
        await this.loadBomData();
        
        // 2. 加载算法排料结果
        this.loadAlgorithmResults();
        
        // 3. 加载零件几何数据
        await this.loadPartGeoData();
        
        // 4. 生成手氩选择列表
        this.generateManualArgonOptions();
        
        this.addDebugLog('info', '排料单', '排料单数据加载完成', {
          projectNo: this.scheduleProjectNo,
          partCount: this.schedulePartList.length,
          manualArgonOptionsCount: this.manualArgonOptions.length
        });
        
        this.$notify.success({ title: '成功', message: '数据加载完成' });
      } catch (error) {
        console.error('加载排料单数据失败:', error);
        this.addDebugLog('error', '排料单', `加载排料单数据失败: ${error.message}`, {
          error: error.toString(),
          stack: error.stack
        });
        this.$notify.error({ title: '错误', message: '加载数据失败: ' + error.message });
      } finally {
        this.scheduleLoading = false;
      }
    },
    
    // 获取BOM数据（自动选择最大版本号）- 通过后端代理
    async loadBomData() {
      try {
        this.addDebugLog('info', 'BOM数据', '开始获取BOM数据', {
          componentNumbers: this.mompartsdrawingnumbers
        });
        console.log('开始获取BOM数据...');
        console.log('当前部件图号列表:', this.mompartsdrawingnumbers);
        
        const apiUrl = '/api/dgmompt/dgmomgl/v1.0/Material/getBomDataProxy';
        const response = await this.$http.get(apiUrl);
        const data = response.data;
        
        // 记录API请求
        this.addApiLog('GET', apiUrl, response.status || 200, null, data);
        
        console.log('BOM API完整响应:', data);
        console.log('BOM API响应类型:', Array.isArray(data) ? 'Array' : typeof data, '长度:', Array.isArray(data) ? data.length : 'N/A');
        
        // 兼容不同的响应格式：
        // 格式1: 直接返回数组 [{ProjectNo: "...", ...}, ...]
        // 格式2: {code: 200, data: [...]}
        // 格式3: {Code: 200, Data: [...]}
        let bomData = null;
        let code = null;
        
        if (Array.isArray(data)) {
          // 格式1: 直接返回数组
          bomData = data;
          code = 200; // 假设成功
          console.log('✓ 检测到直接返回数组格式，共', bomData.length, '个BOM');
        } else if (data && typeof data === 'object') {
          // 格式2/3: 包装在对象中
          code = data.code || data.Code || data.status;
          bomData = data.data || data.Data;
          console.log('✓ 检测到对象包装格式，code:', code, 'data类型:', Array.isArray(bomData) ? 'Array' : typeof bomData);
        }
        
        if (bomData && Array.isArray(bomData)) {
          // 如果code是undefined但data存在，也认为成功（可能是后端格式问题）
          if (code === undefined || code === null) {
            console.warn('BOM API返回code为undefined/null，但data存在，继续处理');
            code = 200; // 假设成功
          }
          this.bomDataCache = bomData;
          
          // 根据部件图号找到最大版本
          const targetBaseNo = this.mompartsdrawingnumbers[0]?.replace(/-[A-Z]$/, '') || '';
          console.log('目标部件基础图号:', targetBaseNo);
          
          // 过滤出匹配的BOM并按版本号排序
          const matchedBoms = bomData.filter(bom => {
            const baseNo = bom.ProjectNo.replace(/-[A-Z]$/, '');
            return baseNo === targetBaseNo || bom.ProjectNo === targetBaseNo;
          });
          
          console.log('匹配的BOM数量:', matchedBoms.length, matchedBoms.map(b => b.ProjectNo));
          
          if (matchedBoms.length > 0) {
            // 按版本号排序，取最大版本
            matchedBoms.sort((a, b) => {
              const getVersionNum = (no) => {
                const match = no.match(/-([A-Z])$/);
                return match ? match[1].charCodeAt(0) : 0;
              };
              return getVersionNum(a.ProjectNo) - getVersionNum(b.ProjectNo);
            });
            
            const maxVersionBom = matchedBoms[matchedBoms.length - 1];
            this.scheduleProjectNo = maxVersionBom.ProjectNo;
            
            // 统计零件数量
            let totalParts = 0;
            if (maxVersionBom.PartNos) {
              Object.keys(maxVersionBom.PartNos).forEach(assNo => {
                totalParts += (maxVersionBom.PartNos[assNo] || []).length;
              });
            }
            
            console.log('选择的BOM版本:', this.scheduleProjectNo);
            console.log('装配体数量:', maxVersionBom.AssNos?.length || 0);
            console.log('零件总数:', totalParts);
            console.log('零件列表示例:', Object.values(maxVersionBom.PartNos || {})[0]?.slice(0, 3));
            
            this.addDebugLog('info', 'BOM数据', `BOM数据加载成功`, {
              selectedVersion: this.scheduleProjectNo,
              assemblyCount: maxVersionBom.AssNos?.length || 0,
              totalParts: totalParts,
              matchedBoms: matchedBoms.map(b => b.ProjectNo)
            });
          } else {
            this.scheduleProjectNo = this.mompartsdrawingnumbers[0] || '';
            console.warn('未找到匹配的BOM，使用默认部件号:', this.scheduleProjectNo);
            this.addDebugLog('warn', 'BOM数据', `未找到匹配的BOM，使用默认部件号: ${this.scheduleProjectNo}`, {
              targetBaseNo: targetBaseNo,
              availableBoms: bomData.map(b => b.ProjectNo).slice(0, 10)
            });
          }
        } else {
          console.error('BOM API返回异常:', data);
          const errorMsg = (data && typeof data === 'object' && (data.info || data.Info || data.message || data.Message)) || 
                          `无法解析BOM数据: response.data类型=${Array.isArray(data) ? 'Array' : typeof data}, bomData=${bomData ? (Array.isArray(bomData) ? 'Array' : typeof bomData) : 'null'}`;
          this.addDebugLog('error', 'BOM数据', `BOM数据获取失败: ${errorMsg}`, {
            responseDataType: Array.isArray(data) ? 'Array' : typeof data,
            responseDataLength: Array.isArray(data) ? data.length : 'N/A',
            bomDataType: bomData ? (Array.isArray(bomData) ? 'Array' : typeof bomData) : 'null',
            code: code
          });
          throw new Error('BOM数据获取失败: ' + errorMsg);
        }
      } catch (error) {
        console.error('获取BOM数据失败:', error);
        this.addDebugLog('error', 'BOM数据', `获取BOM数据异常: ${error.message}`, { error: error.toString(), stack: error.stack });
        throw new Error('获取BOM数据失败: ' + error.message);
      }
    },
    
    // 加载算法排料结果
    loadAlgorithmResults() {
      this.algorithmResults = {};
      this.scheduleResultSummary = [];
      
      console.log('开始加载算法结果, problemList长度:', this.problemList.length);
      
      // 遍历问题列表，收集算法结果
      this.problemList.forEach(problem => {
        console.log('处理问题:', {
          id: problem.id,
          material: problem.mommaterial,
          spec: `${problem.momoutsidediameter}×${problem.momwallthickness}`,
          calcStatus: problem.momcalculatestatus,
          hasResult: !!problem.momresultjson
        });
        
        if (problem.momcalculatestatus === '1' && problem.momresultjson) {
          let resultJson;
          try {
            resultJson = typeof problem.momresultjson === 'string' 
              ? JSON.parse(problem.momresultjson) 
              : problem.momresultjson;
            console.log('解析结果JSON成功, 字段:', Object.keys(resultJson));
          } catch (e) {
            console.error('解析结果JSON失败:', e);
            return;
          }
          
          const specKey = `${problem.mommaterial}_${problem.momoutsidediameter}×${problem.momwallthickness}`;
          
          // 解析Result字段（算法返回的实际结果在Result中）
          let actualResult = resultJson.Result || resultJson.result || resultJson;
          if (typeof actualResult === 'string') {
            try {
              actualResult = JSON.parse(actualResult);
            } catch (e) {
              console.warn('解析Result字段失败:', e);
            }
          }
          
          console.log('Result字段内容:', actualResult ? Object.keys(actualResult) : 'null');
          
          // 获取WeldingPattern和CuttingPattern
          let rawWeldingPattern = actualResult?.WeldingPattern || actualResult?.weldingPattern || 
                                  actualResult?.welding_pattern || actualResult?.Patterns ||
                                  resultJson.WeldingPattern || resultJson.weldingPattern;
          let rawCuttingPattern = actualResult?.CuttingPattern || actualResult?.cuttingPattern || 
                                  actualResult?.cutting_pattern || actualResult?.Cuttings ||
                                  resultJson.CuttingPattern || resultJson.cuttingPattern;
          
          console.log('原始WeldingPattern类型:', typeof rawWeldingPattern, 
                      '是否数组:', Array.isArray(rawWeldingPattern),
                      '值:', rawWeldingPattern);
          
          // 处理数据格式：WeldingPattern可能是单个对象{WeldingPipe: [...]}或数组
          let weldingPatterns = [];
          if (rawWeldingPattern) {
            if (Array.isArray(rawWeldingPattern)) {
              // 如果是数组，直接使用
              weldingPatterns = rawWeldingPattern;
            } else if (rawWeldingPattern.WeldingPipe || rawWeldingPattern.weldingPipe) {
              // 如果是单个对象且包含WeldingPipe，包装成数组
              weldingPatterns = [rawWeldingPattern];
            } else {
              // 其他情况，尝试转换
              weldingPatterns = Object.values(rawWeldingPattern);
            }
          }
          
          let cuttingPatterns = [];
          if (rawCuttingPattern) {
            if (Array.isArray(rawCuttingPattern)) {
              cuttingPatterns = rawCuttingPattern;
            } else if (rawCuttingPattern.CuttingPipe || rawCuttingPattern.cuttingPipe || rawCuttingPattern.Pattern) {
              cuttingPatterns = [rawCuttingPattern];
            } else {
              cuttingPatterns = Object.values(rawCuttingPattern);
            }
          }
          
          console.log('处理后weldingPatterns:', weldingPatterns.length, 
                      '第一个pattern的WeldingPipe:', weldingPatterns[0]?.WeldingPipe?.length);
          
          this.algorithmResults[specKey] = {
            problem: problem,
            result: resultJson,
            actualResult: actualResult,
            weldingPatterns: weldingPatterns,
            cuttingPatterns: cuttingPatterns
          };
          
          console.log('算法结果:', specKey, {
            weldingCount: weldingPatterns.length,
            cuttingCount: cuttingPatterns.length,
            resultFields: actualResult ? Object.keys(actualResult) : []
          });
          
          // 添加到结果汇总
          this.scheduleResultSummary.push({
            material: problem.mommaterial,
            spec: `${problem.momoutsidediameter}×${problem.momwallthickness}`,
            source: problem.momimportstatus === '1' ? '人工' : '算法',
            patternCount: weldingPatterns.length,
            cuttingCount: cuttingPatterns.length,
            totalParts: this.countPartsInResult(resultJson),
            status: 'ready'
          });
        } else if (problem.momsubmitstatus !== '-1') {
          // 未计算完成的问题
          this.scheduleResultSummary.push({
            material: problem.mommaterial,
            spec: `${problem.momoutsidediameter}×${problem.momwallthickness}`,
            source: '-',
            patternCount: 0,
            cuttingCount: 0,
            totalParts: 0,
            status: problem.momcalculatestatus === '0' ? '计算中' : '缺失'
          });
        }
      });
      
      console.log('结果汇总:', this.scheduleResultSummary);
    },
    
    // 统计结果中涉及的零件数
    countPartsInResult(resultJson) {
      const partSet = new Set();
      
      // 从Result字段中获取WeldingPattern
      const actualResult = resultJson.Result || resultJson.result || resultJson;
      let rawWeldingPattern = actualResult?.WeldingPattern || actualResult?.weldingPattern || 
                              resultJson.WeldingPattern || resultJson.weldingPattern;
      
      // 处理数据格式：WeldingPattern可能是单个对象{WeldingPipe: [...]}或数组
      let weldingPatterns = [];
      if (rawWeldingPattern) {
        if (Array.isArray(rawWeldingPattern)) {
          weldingPatterns = rawWeldingPattern;
        } else if (rawWeldingPattern.WeldingPipe || rawWeldingPattern.weldingPipe) {
          weldingPatterns = [rawWeldingPattern];
        } else {
          weldingPatterns = Object.values(rawWeldingPattern);
        }
      }
      
      weldingPatterns.forEach(pattern => {
        if (!pattern) return;
        const pipes = pattern.WeldingPipe || pattern.weldingPipe || pattern.welding_pipe || [];
        if (!Array.isArray(pipes)) return;
        
        pipes.forEach(pipe => {
          if (!pipe) return;
          // 零件号在FigureNumber字段中
          const figureNumber = pipe.FigureNumber || pipe.figureNumber || pipe.FigureNo || 
                              pipe.Id || pipe.id || pipe.pipe_id || '';
          if (figureNumber) {
            const partNo = figureNumber.split('[')[0].split('_')[0];
            if (partNo) {
              partSet.add(partNo);
            }
          }
        });
      });
      
      return partSet.size;
    },
    
    /**
     * 规范化零件号：去掉后缀 [x/y]，保留基础零件号
     * 例如：'43S211-1-1[1/1]' -> '43S211-1-1'
     *       '43S211-1-1' -> '43S211-1-1'
     */
    normalizePartNo(partNo) {
      if (!partNo) return '';
      // 去掉 [x/y] 后缀
      return String(partNo).split('[')[0].trim();
    },
    
    /**
     * 标准化规格字符串
     * 处理各种格式：φ45×10, Φ45*10, 45×10, 45*10 等
     */
    normalizeSpec(spec) {
      if (!spec) return '';
      let normalized = String(spec).trim();
      // 移除φ/Φ前缀
      normalized = normalized.replace(/^[φΦ]+/, '');
      // 统一乘号为×
      normalized = normalized.replace(/[*xX✕⨯]/g, '×');
      return normalized;
    },
    
    /**
     * 根据零件号获取几何数据（忽略后缀匹配）
     * 支持查询 '43S211-1-1' 或 '43S211-1-1[1/1]' 都能找到数据
     */
    getPartGeoData(partNo) {
      if (!partNo) return null;
      
      // 1. 直接查找原始key
      if (this.partGeoDataMap[partNo]) {
        return this.partGeoDataMap[partNo];
      }
      
      // 2. 尝试规范化后查找
      const normalizedPartNo = this.normalizePartNo(partNo);
      if (this.partGeoDataMap[normalizedPartNo]) {
        return this.partGeoDataMap[normalizedPartNo];
      }
      
      // 3. 遍历所有key，查找匹配的（去掉后缀后比较）
      for (const key of Object.keys(this.partGeoDataMap)) {
        if (this.normalizePartNo(key) === normalizedPartNo) {
          return this.partGeoDataMap[key];
        }
      }
      
      return null;
    },
    
    /**
     * 检查零件号是否匹配（忽略后缀）
     * 例如：matchPartNo('43S211-1-1[1/1]', '43S211-1-1') => true
     */
    matchPartNo(partNo1, partNo2) {
      return this.normalizePartNo(partNo1) === this.normalizePartNo(partNo2);
    },
    
    // 从算法结果中提取所有零件号
    extractPartNosFromResults() {
      const partNos = new Set();
      
      // 从所有算法结果中提取零件号
      Object.values(this.algorithmResults).forEach(resultData => {
        const weldingPatterns = resultData.weldingPatterns || [];
        const actualResult = resultData.actualResult || {};
        
        // 方式1：从WeldingPattern中提取WeldingPipe
        weldingPatterns.forEach(pattern => {
          if (!pattern) return;
          
          // WeldingPipe是管段数组
          let pipes = pattern.WeldingPipe || pattern.weldingPipe || pattern.welding_pipe || 
                      pattern.Pipes || pattern.pipes || [];
          
          // 确保pipes是数组
          if (!Array.isArray(pipes)) {
            pipes = pipes ? Object.values(pipes) : [];
          }
          
          pipes.forEach(pipe => {
            if (!pipe) return;
            // 零件号在FigureNumber字段中（如 '55S227-1-10' 或 '55S227-1-10[1/1]'）
            const figureNumber = pipe.FigureNumber || pipe.figureNumber || pipe.FigureNo || 
                                pipe.Id || pipe.id || pipe.pipe_id || pipe.PipeId || 
                                pipe.PartNo || pipe.partNo || pipe.Name || pipe.name || '';
            if (figureNumber) {
              // 规范化零件号（去掉后缀）
              const partNo = this.normalizePartNo(figureNumber);
              if (partNo) {
                partNos.add(partNo);
              }
            }
          });
        });
        
        // 方式2：从actualResult中直接提取（如果有PipeList字段）
        if (actualResult && (actualResult.PipeList || actualResult.pipeList)) {
          const pipeList = actualResult.PipeList || actualResult.pipeList;
          Object.keys(pipeList || {}).forEach(key => {
            const partNo = this.normalizePartNo(key);
            if (partNo) {
              partNos.add(partNo);
            }
          });
        }
        
        // 方式3：从OriginalProblem中获取Pipe数据（如果有零件号信息）
        const originalProblem = resultData.result?.OriginalProblem || {};
        if (originalProblem.Pipe) {
          const pipeArray = Array.isArray(originalProblem.Pipe) ? originalProblem.Pipe : Object.values(originalProblem.Pipe);
          pipeArray.forEach(pipe => {
            if (!pipe) return;
            // 优先使用 figure_number，其次是 pipe_id
            const figureNumber = pipe.figure_number || pipe.FigureNumber || pipe.figureNumber || 
                                pipe.pipe_id || pipe.Id || pipe.id || '';
            if (figureNumber) {
              const partNo = this.normalizePartNo(figureNumber);
              if (partNo) {
                partNos.add(partNo);
              }
            }
          });
        }
      });
      
      console.log('从算法结果提取的零件号:', Array.from(partNos));
      return Array.from(partNos);
    },
    
    // 加载零件几何数据（与CAD版本一致：从BOM获取完整零件号，组装成ComponentPartData结构）
    async loadPartGeoData() {
      this.schedulePartList = [];
      this.partGeoDataMap = {};
      
      // 初始化 componentData（与CAD版本一致的数据结构）
      this.componentData = {
        Name: this.scheduleProjectNo || '',
        Data: {}  // key: 零件号, value: Part对象（含PipeList）
      };
      
      this.addDebugLog('info', '零件几何数据', '开始加载零件几何数据', {
        projectNo: this.scheduleProjectNo,
        bomDataCacheLength: this.bomDataCache?.length || 0
      });
      
      console.log('=== 开始加载零件几何数据（CAD兼容模式）===');
      console.log('bomDataCache长度:', this.bomDataCache?.length || 0);
      console.log('scheduleProjectNo:', this.scheduleProjectNo);
      
      // 从BOM缓存中获取零件列表（带完整后缀，如 43S211-1-1[1/1]）
      let allPartNos = [];
      const targetBom = this.bomDataCache?.find(bom => bom.ProjectNo === this.scheduleProjectNo);
      
      if (targetBom && targetBom.PartNos) {
        console.log('✓ 从BOM获取零件列表, ProjectNo:', this.scheduleProjectNo);
        console.log('  装配体列表:', Object.keys(targetBom.PartNos));
        
        // 按装配体顺序收集零件（保持与CAD一致的顺序）
        Object.keys(targetBom.PartNos).forEach(assNo => {
          const parts = targetBom.PartNos[assNo] || [];
          console.log(`  装配体 ${assNo}: ${parts.length} 个零件`);
          parts.forEach(partNo => {
            if (!allPartNos.includes(partNo)) {
              allPartNos.push(partNo);
            }
          });
        });
        
        console.log('✓ 从BOM获取的零件总数:', allPartNos.length);
        console.log('  零件号示例:', allPartNos.slice(0, 5));
      } else {
        console.warn('✗ 未找到目标BOM或PartNos为空');
        console.log('  bomDataCache中的ProjectNo:', this.bomDataCache?.map(b => b.ProjectNo).slice(0, 10));
        
        // 备用方案：从算法结果提取（零件号可能没有后缀）
        console.warn('  尝试从算法结果提取零件号（可能缺少后缀）...');
        allPartNos = this.extractPartNosFromResults();
      }
      
      if (allPartNos.length === 0) {
        console.error('✗ 未找到任何零件数据');
        this.$notify.warning({ title: '警告', message: '未找到零件数据，请检查BOM是否存在' });
        return;
      }
      
      console.log(`待加载零件数量: ${allPartNos.length}`);
      
      // 初始化零件列表（用于UI显示）
      allPartNos.forEach(partNo => {
        this.schedulePartList.push({
          partNo: partNo,
          pipeCount: 0,
          material: '-',
          spec: '-',
          totalLength: 0,
          geoDataStatus: 'pending',
          geoData: null
        });
      });
      
      // 并行加载零件几何数据（限制并发数为5）
      const batchSize = 5;
      let successCount = 0;
      let failCount = 0;
      
      for (let i = 0; i < this.schedulePartList.length; i += batchSize) {
        const batch = this.schedulePartList.slice(i, i + batchSize);
        await Promise.all(batch.map(async (part) => {
          const success = await this.loadSinglePartGeoData(part);
          if (success) {
            successCount++;
            // 将成功加载的数据添加到componentData（与CAD版本一致）
            if (part.geoData) {
              this.componentData.Data[part.partNo] = part.geoData;
            }
          } else {
            failCount++;
          }
        }));
        
        // 显示进度
        console.log(`加载进度: ${Math.min(i + batchSize, this.schedulePartList.length)}/${this.schedulePartList.length}`);
      }
      
      console.log('');
      console.log('===== 零件几何数据加载完成 =====');
      console.log(`✓ 成功: ${successCount} 个`);
      console.log(`✗ 失败: ${failCount} 个`);
      console.log(`componentData.Data 包含 ${Object.keys(this.componentData.Data).length} 个零件`);
      console.log('================================');
      
      this.addDebugLog('info', '零件几何数据', `零件几何数据加载完成`, {
        total: allPartNos.length,
        success: successCount,
        failed: failCount,
        componentDataCount: Object.keys(this.componentData.Data).length
      });
    },
    
    // 加载单个零件的几何数据（返回是否成功）
    async loadSinglePartGeoData(part) {
      part.geoDataStatus = 'loading';
      
      try {
        const encodedPartNo = encodeURIComponent(part.partNo);
        // console.log('请求零件几何数据:', part.partNo);
        
        // 使用查询参数而非路径参数，避免特殊字符（如[]）导致400错误
        const apiUrl = `/api/dgmompt/dgmomgl/v1.0/Material/getPartGeoDataProxy?partNo=${encodedPartNo}`;
        const response = await this.$http.get(apiUrl);
        
        // 记录API请求
        this.addApiLog('GET', apiUrl, response.status || 200, { partNo: part.partNo }, response.data);
        
        // 添加详细日志（安全处理，避免substring错误）
        try {
          const dataStr = response.data ? JSON.stringify(response.data) : 'null';
          const dataPreview = dataStr && dataStr.length > 500 ? dataStr.substring(0, 500) + '...' : dataStr;
          console.log('API响应 [' + part.partNo + ']:', 'status:', response.status, 'data:', dataPreview);
        } catch (e) {
          console.log('API响应 [' + part.partNo + ']:', 'status:', response.status, 'data:', response.data);
        }
        
        const data = response.data;
        
        // 如果data为空或undefined，输出警告
        if (!data) {
          console.warn('响应数据为空:', part.partNo, 'response:', response);
          part.geoDataStatus = 'error';
          return;
        }
        
        // 兼容不同的响应格式：
        // 格式1: {code: 200, data: {Name: "", Data: "JSON字符串"}}
        // 格式2: {Code: 200, Data: {Name: "", Data: "JSON字符串"}}
        // 格式3: {status: 200, code: 200, data: {...}}
        // 格式4: 直接返回 {Name: "", Data: "JSON字符串"} （后端代理可能直接透传）
        // 格式5: code为undefined但data存在
        const code = data.code ?? data.Code ?? data.status;
        let rawData = data.data ?? data.Data;
        
        // 如果rawData不存在，检查data本身是否包含Name和Data字段（后端可能直接透传）
        if (!rawData && (data.Name || data.Data)) {
          rawData = data;
        }
        
        console.log('解析结果:', part.partNo, 'code:', code, 'rawData存在:', !!rawData, 'rawData.Data存在:', !!rawData?.Data);
        
        // 放宽条件：只要rawData存在且包含有效数据，就尝试解析
        // code可能是200、undefined或其他值
        const isSuccess = (code === 200 || code === undefined || code === null) && rawData;
        
        if (isSuccess) {
          // Data字段可能是 {Name: "", Data: "..."} 或直接是对象
          let geoData = null;
          
          if (rawData.Data) {
            // 格式: {Name: "", Data: "JSON字符串"}
            geoData = typeof rawData.Data === 'string' 
              ? JSON.parse(rawData.Data) 
              : rawData.Data;
          } else if (rawData.PipeList) {
            // 直接返回了Part对象
            geoData = rawData;
          } else if (typeof rawData === 'string') {
            // 直接是JSON字符串
            geoData = JSON.parse(rawData);
          }
          
          if (geoData) {
            part.geoData = geoData;
            part.geoDataStatus = 'loaded';
            
            this.addDebugLog('info', '零件几何数据', `零件 ${part.partNo} 几何数据加载成功`, {
              partNo: part.partNo,
              hasPipeList: !!geoData.PipeList,
              pipeCount: geoData.PipeList ? Object.keys(geoData.PipeList).length : 0
            });
            
            // 提取管段信息
            const pipeList = geoData.PipeList || {};
            const pipeKeys = Object.keys(pipeList);
            part.pipeCount = pipeKeys.length;
            
            if (pipeKeys.length > 0) {
              const firstPipe = pipeList[pipeKeys[0]];
              if (firstPipe?.M) {
                part.material = firstPipe.M.Material || '-';
                part.spec = firstPipe.M.Spec || '-';
              }
              
              // 计算总长度
              let totalLength = 0;
              pipeKeys.forEach(key => {
                const pipe = pipeList[key];
                if (pipe?.L) {
                  totalLength += parseFloat(pipe.L) || 0;
                }
              });
              part.totalLength = Math.round(totalLength);
            }
            
            // 缓存几何数据 - 同时存储带后缀和不带后缀的版本，便于后续匹配
            const originalPartNo = part.partNo;  // 原始零件号（可能带后缀）
            const normalizedPartNo = this.normalizePartNo(part.partNo);  // 规范化零件号（去掉后缀）
            const geoDataPartNo = geoData.Name || '';  // 几何数据中的零件号（通常带后缀如 [1/1]）
            
            // 存储多个key指向同一个geoData，方便查找
            this.partGeoDataMap[originalPartNo] = geoData;
            if (normalizedPartNo && normalizedPartNo !== originalPartNo) {
              this.partGeoDataMap[normalizedPartNo] = geoData;
            }
            if (geoDataPartNo && geoDataPartNo !== originalPartNo && geoDataPartNo !== normalizedPartNo) {
              this.partGeoDataMap[geoDataPartNo] = geoData;
              // 也存储几何数据零件号的规范化版本
              const normalizedGeoPartNo = this.normalizePartNo(geoDataPartNo);
              if (normalizedGeoPartNo && normalizedGeoPartNo !== geoDataPartNo) {
                this.partGeoDataMap[normalizedGeoPartNo] = geoData;
              }
            }
            
            // console.log(`✓ ${originalPartNo}: ${part.pipeCount}个管段`);
            return true;  // 成功
          } else {
            console.warn('✗ 无法解析几何数据:', part.partNo);
            this.addDebugLog('warn', '零件几何数据', `零件 ${part.partNo} 无法解析几何数据`, { rawData: rawData });
            part.geoDataStatus = 'error';
            return false;
          }
        } else {
          // 详细的错误日志
          console.warn('✗ 获取几何数据失败:', part.partNo, 'code:', code);
          this.addDebugLog('error', '零件几何数据', `零件 ${part.partNo} 获取几何数据失败`, {
            code: code,
            hasRawData: !!rawData,
            response: data
          });
          if (code === 400) {
            console.warn('  → 零件号格式可能不正确');
          } else if (code === 404) {
            console.warn('  → 零件不存在');
          }
          part.geoDataStatus = 'error';
          return false;
        }
      } catch (error) {
        console.error('✗ 加载异常:', part.partNo, error.message || error);
        this.addDebugLog('error', '零件几何数据', `零件 ${part.partNo} 加载异常: ${error.message}`, {
          error: error.toString(),
          stack: error.stack
        });
        part.geoDataStatus = 'error';
        return false;
      }
    },
    
    // 生成手氩选择列表（与后端多维数量匹配算法一致）
    // 后端逻辑：对每个零件，收集所有段，使用贪心算法分配NO
    generateManualArgonOptions() {
      this.manualArgonOptions = [];
      
      console.log('开始生成手氩选择列表（与CAD完全一致的逻辑）, algorithmResults数量:', Object.keys(this.algorithmResults).length);
      
      // ===== 步骤1：按零件号分组收集所有段信息 =====
      // 与CAD的GetPartSegments一致：每个WeldingPipe对应一个segment（按jlxh排序）
      // 关键：同一零件的同一材质规格可能有多个WeldingPipe（不同jlxh），都要保留！
      // partSegmentsMap: { partNo: [{ jlxh, material, spec, weldingPatterns: [{Part, Number}], geoData }] }
      const partSegmentsMap = {};
      
      Object.keys(this.algorithmResults).forEach(specKey => {
        const resultData = this.algorithmResults[specKey];
        const weldingPatterns = resultData.weldingPatterns || [];
        
        weldingPatterns.forEach(pattern => {
          if (!pattern) return;
          
          let pipes = pattern.WeldingPipe || pattern.weldingPipe || pattern.welding_pipe || 
                      pattern.Pipes || pattern.pipes || [];
          if (!Array.isArray(pipes)) {
            pipes = pipes ? Object.values(pipes) : [];
          }
          
          pipes.forEach(pipe => {
            if (!pipe) return;
            
            const figureNumber = pipe.FigureNumber || pipe.figureNumber || pipe.FigureNo || 
                                pipe.Id || pipe.id || pipe.Name || pipe.name || '';
            const partNo = this.normalizePartNo(figureNumber);
            
            // 获取jlxh（用于排序和唯一标识）
            const jlxh = pipe.jlxh || pipe.Jlxh || '';
            
            // 获取材质规格（优先使用 WeldingPipe 自身的材质）
            const material = pipe.Material || pipe.material || resultData.problem?.mommaterial || '';
            const spec = this.normalizeSpec(pipe.Specification || pipe.specification || 
                        `${resultData.problem?.momoutsidediameter || ''}×${resultData.problem?.momwallthickness || ''}`);
            
            // 获取Pattern数组（与CAD一致：每个WeldingPipe的Pattern数组）
            let patternItems = pipe.Pattern || [];
            if (!Array.isArray(patternItems)) {
              patternItems = patternItems ? Object.values(patternItems) : [];
            }
            
            if (patternItems.length === 0) return;
            
            // 初始化零件数据
            if (!partSegmentsMap[partNo]) {
              partSegmentsMap[partNo] = [];
            }
            
            // 获取几何数据
            const geoData = this.getPartGeoData(partNo);
            
            // 与CAD完全一致：为每个WeldingPipe创建一个segment
            // 即使材质规格相同，如果jlxh不同（对应PipeList不同位置），也要创建独立的segment
            const segment = {
              jlxh: jlxh,
              material: material,
              spec: spec,
              weldingPatterns: patternItems.map(p => ({
                Part: p.Part || p.part || '',
                Number: parseInt(p.Number || p.number || '1') || 1
              })).filter(p => p.Part.trim().length > 0),
              geoData: geoData
            };
            
            partSegmentsMap[partNo].push(segment);
          });
        });
      });
      
      // 对每个零件的segments按jlxh排序（与CAD一致）
      Object.keys(partSegmentsMap).forEach(partNo => {
        partSegmentsMap[partNo].sort((a, b) => {
          const jlxhA = parseInt(a.jlxh) || 0;
          const jlxhB = parseInt(b.jlxh) || 0;
          return jlxhA - jlxhB;
        });
      });
      
      console.log('按零件分组完成, 零件数:', Object.keys(partSegmentsMap).length);
      Object.keys(partSegmentsMap).forEach(partNo => {
        console.log(`  ${partNo}: ${partSegmentsMap[partNo].length} 个segment`);
      });
      
      // ===== 步骤2：与CAD一致的逻辑生成手氩选择列表 =====
      // CAD逻辑：NO数量 = max(各段的weldingPatterns.length)
      // 对于每个NO，遍历所有段，取对应索引的Pattern（或兜底用第一个）
      Object.keys(partSegmentsMap).sort().forEach(partNo => {
        const segments = partSegmentsMap[partNo];
        if (segments.length === 0) return;
        
        console.log(`处理零件 ${partNo}, 段数: ${segments.length}`);
        segments.forEach((seg, idx) => {
          console.log(`  段${idx}: ${seg.material} ${seg.spec}, Pattern数: ${seg.weldingPatterns.length}`);
        });
        
        // CAD逻辑：找到Pattern数量最多的segment，确定NO数量
        const maxPatternCount = Math.max(...segments.map(seg => seg.weldingPatterns?.length || 0), 0);
        if (maxPatternCount === 0) {
          console.log(`  零件 ${partNo} 没有有效的Pattern，跳过`);
          return;
        }
        
        console.log(`  maxPatternCount = ${maxPatternCount}，将生成 ${maxPatternCount} 个NO`);
        
        // 遍历每个NO（图号）- 与CAD完全一致
        for (let noIndex = 0; noIndex < maxPatternCount; noIndex++) {
          const elementNo = `No${noIndex + 1}`;
          let segmentNo = 1;
          
          // 获取该NO的数量（取第一个有效段的对应Pattern的Number）
          let noQuantity = 1;
          for (const seg of segments) {
            if (seg.weldingPatterns && seg.weldingPatterns.length > 0) {
              const selectedPattern = noIndex < seg.weldingPatterns.length 
                ? seg.weldingPatterns[noIndex] 
                : seg.weldingPatterns[0];
              noQuantity = selectedPattern.Number;
              break;
            }
          }
          
          console.log(`  生成 ${elementNo}, 数量: ${noQuantity}`);
          
          // 遍历每个segment（材质规格）- 与CAD完全一致
          segments.forEach(seg => {
            if (!seg.weldingPatterns || seg.weldingPatterns.length === 0) return;
            
            // 选择Pattern：如果有对应索引的Pattern就用，否则用第一个（与CAD一致）
            const selectedPattern = noIndex < seg.weldingPatterns.length 
              ? seg.weldingPatterns[noIndex] 
              : seg.weldingPatterns[0];
            
            // 解析Pattern.Part中的长度数组
            const lengths = selectedPattern.Part.trim().split(/\s+/).filter(s => s.length > 0);
            
            lengths.forEach((lengthStr) => {
              const length = parseFloat(lengthStr) || 0;
              if (length <= 0) return;
              
              // 判断是否有弯头（简化判断）
              let hasArc = false;
              if (seg.geoData && seg.geoData.PipeList) {
                Object.values(seg.geoData.PipeList).forEach(pipeGeo => {
                  if (pipeGeo && pipeGeo.Circle && Object.keys(pipeGeo.Circle).length > 0) {
                    hasArc = true;
                  }
                });
              }
              
              this.manualArgonOptions.push({
                partNo: partNo,
                elementNo: elementNo,
                material: seg.material,
                spec: seg.spec,
                segmentNo: segmentNo,
                length: length,
                hasArc: hasArc,
                weldingType: '机焊',  // 默认机焊
                quantity: selectedPattern.Number,  // 该NO的数量（来自Pattern.Number）
                geoDataFound: !!seg.geoData
              });
              
              segmentNo++;
            });
          });
        }
      });
      
      // 输出匹配结果统计
      const foundCount = this.manualArgonOptions.filter(o => o.geoDataFound).length;
      const totalCount = this.manualArgonOptions.length;
      const materialSpecCount = new Set(this.manualArgonOptions.map(o => `${o.material}_${o.spec}`)).size;
      const noCount = new Set(this.manualArgonOptions.map(o => `${o.partNo}|${o.elementNo}`)).size;
      console.log(`手氩选择列表生成完成, 总段数: ${totalCount}, 材质规格数: ${materialSpecCount}, NO数: ${noCount}, 找到几何数据: ${foundCount}`);
      
      // 清空4级联动选择状态
      this.argonSelectedPart = '';
      this.argonSelectedElement = '';
      this.argonSelectedMaterialSpec = '';
      this.argonSelectedSegments = [];
    },
    
    // ===== 手氩4级联动选择 - 方法（与CAD版本ManualArgonSelectionForm一致）=====
    
    // 第1级：选择零件号
    onArgonPartSelect(partNo) {
      this.argonSelectedPart = partNo;
      // 清空下级选择
      this.argonSelectedElement = '';
      this.argonSelectedMaterialSpec = '';
    },
    
    // 第2级：选择图号(NO)
    onArgonElementSelect(elementNo) {
      this.argonSelectedElement = elementNo;
      // 清空下级选择
      this.argonSelectedMaterialSpec = '';
    },
    
    // 第3级：选择材质规格
    onArgonMaterialSpecSelect(matSpec) {
      this.argonSelectedMaterialSpec = matSpec;
    },
    
    // 第4级：勾选段变化事件
    onArgonSegmentChange(selectedKeys) {
      // 更新manualArgonOptions中对应段的weldingType
      this.manualArgonOptions.forEach(option => {
        const key = `${option.partNo}|${option.elementNo}|${option.material}|${option.spec}|段${option.segmentNo}`;
        option.weldingType = selectedKeys.includes(key) ? '手氩' : '机焊';
      });
    },
    
    // 清空所有手氩选择
    clearAllArgonSelections() {
      this.$confirm('确定要清空所有手氩选择吗？', '提示', {
        type: 'warning'
      }).then(() => {
        this.argonSelectedSegments = [];
        // 将所有段设为机焊
        this.manualArgonOptions.forEach(option => {
          option.weldingType = '机焊';
        });
        this.$message.success('已清空所有手氩选择');
      }).catch(() => {});
    },
    
    // 查看手氩选择汇总
    showArgonSummary() {
      const selectedItems = this.manualArgonOptions.filter(o => o.weldingType === '手氩');
      if (selectedItems.length === 0) {
        this.$message.info('当前没有选择任何手氩段');
        return;
      }
      
      // 按零件号分组统计
      const summary = {};
      selectedItems.forEach(item => {
        const partKey = item.partNo;
        if (!summary[partKey]) {
          summary[partKey] = [];
        }
        summary[partKey].push(`${item.elementNo}-${item.material} ${item.spec}-段${item.segmentNo}(${item.length.toFixed(1)}mm)`);
      });
      
      let message = `<div style="max-height: 400px; overflow-y: auto;">`;
      message += `<p style="margin-bottom: 10px;"><strong>共选择 ${selectedItems.length} 个手氩段：</strong></p>`;
      Object.keys(summary).sort().forEach(partNo => {
        message += `<p style="margin: 5px 0; color: #409eff;"><strong>${partNo}:</strong></p>`;
        message += `<ul style="margin: 0 0 10px 20px; padding: 0;">`;
        summary[partNo].forEach(seg => {
          message += `<li style="margin: 2px 0;">${seg}</li>`;
        });
        message += `</ul>`;
      });
      message += `</div>`;
      
      this.$alert(message, '手氩选择汇总', {
        dangerouslyUseHTMLString: true,
        customClass: 'argon-summary-dialog'
      });
    },
    
    // 刷新排料单数据
    async refreshScheduleData() {
      this.scheduleLoading = true;
      try {
        await this.loadBomData();
        this.loadAlgorithmResults();
        await this.loadPartGeoData();
        this.generateManualArgonOptions();
        this.$notify.success({ title: '成功', message: '数据刷新完成' });
      } catch (error) {
        this.$notify.error({ title: '错误', message: '刷新数据失败: ' + error.message });
      } finally {
        this.scheduleLoading = false;
      }
    },
    
    // 生成排料单Excel
    async generateScheduleExcel() {
      if (!this.canGenerateSchedule) {
        this.$notify.warning({ title: '警告', message: '数据未就绪，无法生成排料单' });
        this.addDebugLog('warn', '排料单', '数据未就绪，无法生成排料单');
        return;
      }
      
      this.scheduleLoading = true;
      
      this.addDebugLog('info', '排料单', '开始生成排料单Excel', {
        projectNo: this.scheduleProjectNo,
        partCount: Object.keys(this.partGeoDataMap).length,
        componentDataCount: Object.keys(this.componentData.Data).length
      });
      
      try {
        // 构建请求数据
        const requestData = {
          projectNo: this.scheduleProjectNo,
          jobNumbers: this.momjobnumbers,
          algorithmResults: this.algorithmResults,
          partGeoDataMap: this.partGeoDataMap,
          componentData: this.componentData,  // 完整部件数据（与CAD版本一致）
          manualArgonOptions: this.manualArgonOptions,
          pljlbId: this.selectData[0]?.id
        };
        
        const apiUrl = '/api/dgmompt/dgmomgl/v1.0/Material/generateMaterialSchedule';
        
        // 调用后端API生成Excel
        const response = await this.$http.post(apiUrl, requestData);
        
        // 记录API请求
        this.addApiLog('POST', apiUrl, response.status || 200, {
          projectNo: requestData.projectNo,
          partCount: Object.keys(requestData.partGeoDataMap).length,
          componentDataCount: Object.keys(requestData.componentData.Data).length
        }, response.data);
        
        // ===== 处理响应数据 =====
        // 后端返回格式可能是：
        // 1. 框架提取后: response.data = { excelData, fileName, processingLogs, success }
        // 2. 直接返回: response.data = Base64 字符串
        // 3. 完整包装: response.data = { status, info, data: { excelData, fileName, processingLogs } }
        let responseData = response.data;
        let base64Content = null;
        let fileName = null;
        let processingLogs = null;
        
        console.log('===== 排料单API响应调试 =====');
        console.log('response.data 类型:', typeof responseData);
        
        if (typeof responseData === 'string') {
          // 情况1：response.data 直接是 Base64 字符串
          // 尝试解析为 JSON（可能是 JSON 字符串）
          try {
            const parsed = JSON.parse(responseData);
            if (parsed && typeof parsed === 'object') {
              responseData = parsed;
              console.log('成功将字符串解析为JSON对象');
            }
          } catch (e) {
            // 不是 JSON，直接是 Base64 数据
            console.log('response.data 是 Base64 字符串，长度:', responseData.length);
            base64Content = responseData;
          }
        }
        
        // 如果是对象，提取各字段
        if (responseData && typeof responseData === 'object') {
          console.log('responseData 字段:', Object.keys(responseData));
          
          // 新格式：框架提取后的 { excelData, fileName, processingLogs, success }
          if (responseData.excelData) {
            base64Content = responseData.excelData;
            fileName = responseData.fileName || null;
            processingLogs = responseData.processingLogs || null;
            console.log('使用新格式: excelData');
          }
          // 旧格式：完整包装 { status, info, data: { ... } }
          else if (responseData.data && typeof responseData.data === 'object' && responseData.data.excelData) {
            base64Content = responseData.data.excelData;
            fileName = responseData.data.fileName || null;
            processingLogs = responseData.data.processingLogs || null;
            console.log('使用完整包装格式: data.excelData');
          }
          // 兼容旧格式：直接 Base64 在 data 字段
          else if (responseData.data && typeof responseData.data === 'string') {
            base64Content = responseData.data;
            fileName = responseData.fileName || null;
            processingLogs = responseData.processingLogs || null;
            console.log('使用旧格式: data 是字符串');
          }
          
          console.log('processingLogs:', processingLogs ? `数组长度${processingLogs.length}` : '无');
        }
        
        // ===== 显示后端处理日志 =====
        if (processingLogs && Array.isArray(processingLogs) && processingLogs.length > 0) {
          console.group('===== 后端排料单生成日志 =====');
          processingLogs.forEach((log, idx) => {
            if (log.includes('[ERROR]') || log.includes('[WARN]')) {
              console.warn(`[${idx}] ${log}`);
            } else {
              console.log(`[${idx}] ${log}`);
            }
          });
          console.groupEnd();
          
          // 同时保存到调试日志
          this.addDebugLog('info', '排料单', `后端处理日志 (${processingLogs.length} 条)`, {
            logs: processingLogs
          });
        } else {
          console.log('后端未返回 processingLogs（可能后端版本未更新）');
        }
        
        // 检查是否有 Base64 数据
        if (base64Content && typeof base64Content === 'string' && base64Content.length > 100) {
          // 将Base64转换为Blob并下载
          const byteCharacters = atob(base64Content);
          const byteNumbers = new Array(byteCharacters.length);
          for (let i = 0; i < byteCharacters.length; i++) {
            byteNumbers[i] = byteCharacters.charCodeAt(i);
          }
          const byteArray = new Uint8Array(byteNumbers);
          const blob = new Blob([byteArray], { 
            type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' 
          });
          
          const finalFileName = fileName || `排料单_${this.scheduleProjectNo}_${new Date().toISOString().slice(0,10)}.xlsx`;
          FileSaver.saveAs(blob, finalFileName);
          
          this.addDebugLog('info', '排料单', `排料单Excel生成成功: ${finalFileName}`, {
            fileName: finalFileName,
            fileSize: blob.size
          });
          
          this.$notify.success({ title: '成功', message: '排料单生成完成' });
          
          // 日志弹窗已取消，只在控制台输出日志
          // if (processingLogs && processingLogs.length > 0) {
          //   this.showProcessingLogsDialog(processingLogs, '排料单生成成功');
          // }
          
          this.materialScheduleDialogVisible = false;
        } else {
          const errorMsg = (responseData && responseData.info) || '生成失败，未获取到Excel数据';
          this.addDebugLog('error', '排料单', `排料单生成失败: ${errorMsg}`, { responseData, base64Content: base64Content ? base64Content.substring(0, 100) : null });
          
          // 日志弹窗已取消
          // if (processingLogs && processingLogs.length > 0) {
          //   this.showProcessingLogsDialog(processingLogs, '排料单生成失败');
          // }
          
          throw new Error(errorMsg);
        }
      } catch (error) {
        console.error('生成排料单失败:', error);
        this.addDebugLog('error', '排料单', `生成排料单异常: ${error.message}`, {
          error: error.toString(),
          stack: error.stack
        });
        this.$notify.error({ title: '错误', message: '生成排料单失败: ' + error.message });
      } finally {
        this.scheduleLoading = false;
      }
    },
    
    // ========== 后端处理日志弹窗 ==========
    
    /**
     * 显示后端处理日志弹窗
     * @param {Array} logs - 日志数组
     * @param {String} title - 弹窗标题
     */
    showProcessingLogsDialog(logs, title = '后端处理日志') {
      if (!logs || logs.length === 0) {
        this.$message.info('没有后端处理日志');
        return;
      }
      
      // 统计日志类型
      const infoCount = logs.filter(l => l.includes('[INFO]')).length;
      const warnCount = logs.filter(l => l.includes('[WARN]')).length;
      const errorCount = logs.filter(l => l.includes('[ERROR]')).length;
      
      // 构建HTML内容
      let html = `
        <div style="margin-bottom: 10px; padding: 8px; background: #f5f7fa; border-radius: 4px;">
          <span style="margin-right: 15px;">📊 共 ${logs.length} 条日志</span>
          <span style="color: #409eff; margin-right: 10px;">ℹ INFO: ${infoCount}</span>
          <span style="color: #e6a23c; margin-right: 10px;">⚠ WARN: ${warnCount}</span>
          <span style="color: #f56c6c;">❌ ERROR: ${errorCount}</span>
        </div>
        <div style="max-height: 500px; overflow-y: auto; font-family: Consolas, monospace; font-size: 12px; line-height: 1.6; background: #1e1e1e; color: #d4d4d4; padding: 10px; border-radius: 4px;">
      `;
      
      logs.forEach((log, idx) => {
        let color = '#d4d4d4';  // 默认颜色
        let icon = '';
        
        if (log.includes('[ERROR]')) {
          color = '#f56c6c';
          icon = '❌';
        } else if (log.includes('[WARN]')) {
          color = '#e6a23c';
          icon = '⚠️';
        } else if (log.includes('[INFO]')) {
          color = '#67c23a';
          icon = 'ℹ️';
        }
        
        // 高亮关键信息
        let displayLog = log
          .replace(/材质=/g, '<span style="color:#569cd6">材质=</span>')
          .replace(/规格=/g, '<span style="color:#569cd6">规格=</span>')
          .replace(/Pattern=/g, '<span style="color:#ce9178">Pattern=</span>')
          .replace(/Part=/g, '<span style="color:#ce9178">Part=</span>')
          .replace(/✓/g, '<span style="color:#67c23a">✓</span>')
          .replace(/✗/g, '<span style="color:#f56c6c">✗</span>')
          .replace(/⚠/g, '<span style="color:#e6a23c">⚠</span>');
        
        html += `<div style="color: ${color}; margin: 2px 0; padding: 2px 0; border-bottom: 1px solid #333;">${icon} [${idx}] ${displayLog}</div>`;
      });
      
      html += '</div>';
      
      // 显示弹窗
      this.$msgbox({
        title: `📋 ${title} - 后端处理日志`,
        message: html,
        dangerouslyUseHTMLString: true,
        showCancelButton: true,
        confirmButtonText: '复制日志',
        cancelButtonText: '关闭',
        customClass: 'processing-logs-dialog',
        beforeClose: (action, instance, done) => {
          if (action === 'confirm') {
            // 复制日志到剪贴板
            const textLogs = logs.join('\n');
            this.copyToClipboard(textLogs);
            this.$message.success('日志已复制到剪贴板');
          }
          done();
        }
      }).catch(() => {});
    },
    
    // ========== 调试窗口相关方法 ==========
    
    // 打开调试窗口
    openDebugWindow() {
      this.debugWindowVisible = true;
      this.debugActiveTab = 'all';
      this.addDebugLog('info', '系统', '调试窗口已打开');
    },
    
    // 添加调试日志
    addDebugLog(level, category, message, data = null) {
      const log = {
        timestamp: new Date().toISOString(),
        level: level.toUpperCase(), // INFO, WARN, ERROR, DEBUG
        category: category,
        message: message,
        data: data
      };
      this.debugLogs.push(log);
      
      // 限制日志数量，保留最近1000条
      if (this.debugLogs.length > 1000) {
        this.debugLogs = this.debugLogs.slice(-1000);
      }
      
      // 同时输出到控制台
      const consoleMethod = console[level] || console.log;
      consoleMethod(`[${category}] ${message}`, data || '');
    },
    
    // 记录API请求
    addApiLog(method, url, status, requestData = null, responseData = null) {
      const log = {
        timestamp: new Date().toISOString(),
        method: method,
        url: url,
        status: status,
        requestData: requestData,
        responseData: responseData
      };
      this.apiLogs.push(log);
      
      // 限制API日志数量
      if (this.apiLogs.length > 500) {
        this.apiLogs = this.apiLogs.slice(-500);
      }
      
      // 同时添加到调试日志
      this.addDebugLog('info', 'API', `${method} ${url} - ${status || 'N/A'}`, {
        request: requestData,
        response: responseData
      });
    },
    
    // 获取日志背景色
    getLogBgColor(level) {
      const colors = {
        'INFO': '#1e3a3a',
        'WARN': '#3a2f1e',
        'ERROR': '#3a1f1f',
        'DEBUG': '#1e1e3a'
      };
      return colors[level] || '#1e1e1e';
    },
    
    // 获取日志颜色
    getLogColor(level) {
      const colors = {
        'INFO': '#4ec9b0',
        'WARN': '#dcdcaa',
        'ERROR': '#f48771',
        'DEBUG': '#569cd6'
      };
      return colors[level] || '#d4d4d4';
    },
    
    // 获取日志标签类型
    getLogTagType(level) {
      const types = {
        'INFO': 'info',
        'WARN': 'warning',
        'ERROR': 'danger',
        'DEBUG': ''
      };
      return types[level] || '';
    },
    
    // 格式化时间
    formatTime(timestamp) {
      if (!timestamp) return '';
      const date = new Date(timestamp);
      return date.toLocaleString('zh-CN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit',
        hour: '2-digit',
        minute: '2-digit',
        second: '2-digit',
        hour12: false
      });
    },
    
    // 格式化日志消息
    formatLogMessage(log) {
      return log.message || '';
    },
    
    // 格式化日志数据
    formatLogData(data) {
      if (!data) return '';
      try {
        return JSON.stringify(data, null, 2);
      } catch (e) {
        return String(data);
      }
    },
    
    // 格式化快照数据
    formatSnapshot(data) {
      if (!data) return '暂无数据';
      try {
        return JSON.stringify(data, null, 2);
      } catch (e) {
        return String(data);
      }
    },
    
    // 获取状态标签类型
    getStatusTagType(status) {
      if (!status) return 'info';
      if (status >= 200 && status < 300) return 'success';
      if (status >= 300 && status < 400) return 'warning';
      if (status >= 400) return 'danger';
      return 'info';
    },
    
    // 错误日志计算属性
    errorLogs() {
      return this.debugLogs.filter(log => log.level === 'ERROR');
    },
    
    // 复制全部日志
    copyAllLogs() {
      const logText = this.debugLogs.map(log => {
        const time = this.formatTime(log.timestamp);
        const dataStr = log.data ? '\n' + this.formatLogData(log.data) : '';
        return `[${time}] [${log.level}] [${log.category}] ${log.message}${dataStr}`;
      }).join('\n\n');
      
      this.copyToClipboard(logText);
      this.$notify.success({ title: '成功', message: '日志已复制到剪贴板' });
    },
    
    // 导出日志为JSON
    exportLogs() {
      const exportData = {
        timestamp: new Date().toISOString(),
        logs: this.debugLogs,
        apiLogs: this.apiLogs,
        snapshots: {
          bomData: this.bomDataCache,
          algorithmResults: this.algorithmResults,
          partGeoDataMap: this.partGeoDataMap,
          componentData: this.componentData,
          manualArgonOptions: this.manualArgonOptions
        }
      };
      
      const jsonStr = JSON.stringify(exportData, null, 2);
      const blob = new Blob([jsonStr], { type: 'application/json' });
      const url = URL.createObjectURL(blob);
      const a = document.createElement('a');
      a.href = url;
      a.download = `debug_logs_${new Date().toISOString().replace(/[:.]/g, '-')}.json`;
      a.click();
      URL.revokeObjectURL(url);
      
      this.$notify.success({ title: '成功', message: '日志已导出' });
    },
    
    // 清空日志
    clearLogs() {
      this.$confirm('确定要清空所有日志吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.debugLogs = [];
        this.apiLogs = [];
        this.addDebugLog('info', '系统', '日志已清空');
        this.$notify.success({ title: '成功', message: '日志已清空' });
      }).catch(() => {});
    },
    
    // 刷新日志
    refreshLogs() {
      this.addDebugLog('info', '系统', '日志已刷新');
      this.$notify.info({ title: '提示', message: '日志已刷新' });
    },
    
    // 查看API详情
    viewApiDetail(apiLog) {
      this.currentApiDetail = apiLog;
      this.apiDetailVisible = true;
    },
    
    // 复制API详情
    copyApiDetail() {
      if (!this.currentApiDetail) return;
      const detailText = `请求方法: ${this.currentApiDetail.method}\n` +
        `请求URL: ${this.currentApiDetail.url}\n` +
        `请求时间: ${this.formatTime(this.currentApiDetail.timestamp)}\n` +
        `响应状态: ${this.currentApiDetail.status || 'N/A'}\n\n` +
        `请求参数:\n${this.formatSnapshot(this.currentApiDetail.requestData)}\n\n` +
        `响应数据:\n${this.formatSnapshot(this.currentApiDetail.responseData)}`;
      
      this.copyToClipboard(detailText);
      this.$notify.success({ title: '成功', message: 'API详情已复制到剪贴板' });
    },
    
    // ===== 人工结果导入相关方法 =====
    
    // 处理人工结果上传
    handleManualResultUpload(param) {
      const file = param.file;
      const fileName = file.name;
      const fileType = fileName.substring(fileName.lastIndexOf('.') + 1);
      
      // 验证文件格式
      if (!['xlsx', 'xls'].includes(fileType.toLowerCase())) {
        this.$message.error('请选择Excel文件（.xlsx或.xls格式）');
        this.$refs.manualResultUploadRef.clearFiles();
        return;
      }
      
      // 获取当前问题：优先使用问题分解页面的problemListform，否则使用主页面的selectData
      let selectedProblem = null;
      if (this.problemListform && this.problemListform.id) {
        // 在问题分解页面
        selectedProblem = this.problemListform;
      } else if (this.selectData && this.selectData.length === 1) {
        // 在主页面
        selectedProblem = this.selectData[0];
      }
      
      // 验证是否选中了问题
      if (!selectedProblem) {
        this.$message.error('请选择一个问题');
        this.$refs.manualResultUploadRef.clearFiles();
        return;
      }
      
      // 检查问题状态并构建确认消息
      const hasImportedResult = selectedProblem.momimportjg == 1;
      const hasAlgorithmResult = selectedProblem.momcalculatestatus === '1' && selectedProblem.momresultjson;
      const isCalculating = selectedProblem.momcalculatestatus === '0';
      
      // 如果正在计算中、已有导入结果或已有算法结果，显示确认对话框
      if (isCalculating || hasImportedResult || hasAlgorithmResult) {
        this.pendingManualImportFile = file;
        
        // 构建确认消息
        if (isCalculating) {
          this.manualImportMessage = {
            title: '该问题正在算法计算中',
            lines: [
              '当前操作将导入人工Excel数据，算法计算将被忽略。',
              '导入成功后，即使算法计算完成，也不会使用算法结果。',
              '系统将直接使用您导入的人工数据。',
              '',
              '推荐场景：',
              '• 等待算法时间过长',
              '• 已有人工优化的拼接方案',
              '• 需要立即使用人工数据',
              '',
              '请确认是否继续？'
            ]
          };
        } else if (hasImportedResult) {
          this.manualImportMessage = {
            title: '该问题已导入过结果',
            lines: [
              '当前操作将用Excel中的人工数据覆盖已有的导入结果。',
              '覆盖后，原有的拼接方案、切法数据将被替换。',
              '',
              '请确认是否继续？'
            ]
          };
        } else if (hasAlgorithmResult) {
          this.manualImportMessage = {
            title: '该问题已有算法计算结果',
            lines: [
              '当前操作将用Excel中的人工数据替换算法计算的结果。',
              '替换后，算法生成的拼接方案和切法将被人工数据覆盖。',
              '',
              '推荐场景：',
              '• 算法结果不满足实际需求',
              '• 需要特殊的拼接方案',
              '• 人工优化后的切割方案',
              '',
              '请确认是否继续？'
            ]
          };
        }
        
        this.manualImportConfirmVisible = true;
        return;
      }
      
      // 没有任何结果（待导入状态），直接上传
      this.uploadManualResult(file);
    },
    
    // 取消人工导入
    cancelManualImport() {
      this.manualImportConfirmVisible = false;
      this.pendingManualImportFile = null;
      this.manualResultFileList = [];
      this.$refs.manualResultUploadRef.clearFiles();
      this.$message.info('已取消导入');
    },
    
    // 确认人工导入
    confirmManualImport() {
      this.manualImportConfirmVisible = false;
      if (this.pendingManualImportFile) {
        this.uploadManualResult(this.pendingManualImportFile);
        this.pendingManualImportFile = null;
      }
    },
    
    // 上传人工结果Excel到后端
    async uploadManualResult(file) {
      this.$Loading.service();
      
      try {
        const formData = new FormData();
        formData.append('file', file);
        
        // 🆕 获取选中的问题ID
        let selectedProblem = null;
        if (this.problemListform && this.problemListform.id) {
          // 在问题分解页面
          selectedProblem = this.problemListform;
        } else if (this.selectData && this.selectData.length === 1) {
          // 在主页面
          selectedProblem = this.selectData[0];
        }
        
        // 构建API URL，如果有问题ID则添加到查询参数中
        let apiUrl = '/api/dgmompt/dgmomgl/v1.0/Material/layoutImport';
        if (selectedProblem && selectedProblem.id) {
          apiUrl += '?problemId=' + encodeURIComponent(selectedProblem.id);
          console.log('🔑 传递问题ID:', selectedProblem.id);
        }
        
        // 使用fetch调用后端API
        const response = await fetch(apiUrl, {
          method: 'POST',
          body: formData,
          headers: {
            // FormData会自动设置Content-Type，不需要手动设置
          }
        });
        
        const data = await response.json();
        
        this.$Loading.service().close();
        this.manualResultFileList = [];
        this.$refs.manualResultUploadRef.clearFiles();
        
        if (data.status === 200) {
          this.$notify.success({ 
            title: '成功', 
            message: data.info || '人工结果导入成功' 
          });
          
          // 显示导入详情
          if (data.data && Array.isArray(data.data)) {
            console.log('=== 人工结果导入成功 ===');
            console.log('导入的材质规格数量:', data.data.length);
            console.log('详细数据:', data.data);
            
            // 构建详细的成功消息
            let successMessage = `成功导入 ${data.data.length} 个材质规格方案\n\n`;
            
            // 汇总信息
            let totalWeldingPatterns = 0;
            let totalCuttingPatterns = 0;
            
            data.data.forEach(item => {
              if (item.result && item.result.WeldingPattern) {
                totalWeldingPatterns += item.result.WeldingPattern.WeldingPipe?.length || 0;
              }
              if (item.result && item.result.CuttingPattern) {
                totalCuttingPatterns += item.result.CuttingPattern.CuttingPipe?.length || 0;
              }
            });
            
            successMessage += `拼接方案: ${totalWeldingPatterns} 条\n`;
            successMessage += `切法方案: ${totalCuttingPatterns} 条`;
            
            this.$message({
              type: 'success',
              message: successMessage,
              duration: 6000,
              showClose: true
            });
          }
          
          // 刷新列表：优先刷新问题分解页面的问题列表
          if (this.problemListform && this.problemListform.id && typeof this.get_queryProblemDisasmList === 'function') {
            // 在问题分解页面，刷新问题列表
            this.get_queryProblemDisasmList();
          } else if (typeof this.loadData === 'function') {
            // 在主页面，刷新主列表
            this.loadData();
          }
        } else {
          console.error('=== 人工结果导入失败 ===');
          console.error('错误信息:', data.info);
          this.$notify.error({ 
            title: '错误', 
            message: data.info || '导入失败' 
          });
        }
      } catch (error) {
        this.$Loading.service().close();
        console.error('=== 人工结果导入异常 ===');
        console.error('异常信息:', error);
        this.$notify.error({ 
          title: '错误', 
          message: '导入失败: ' + (error.message || '网络错误')
        });
      }
    },
    
    // 复制到剪贴板
    copyToClipboard(text) {
      const textarea = document.createElement('textarea');
      textarea.value = text;
      textarea.style.position = 'fixed';
      textarea.style.opacity = '0';
      document.body.appendChild(textarea);
      textarea.select();
      try {
        document.execCommand('copy');
      } catch (err) {
        console.error('复制失败:', err);
      }
      document.body.removeChild(textarea);
    },
  }
}
</script>
<style scoped>
.buttons>div{
  padding-left: 10px;
}
::v-deep .el-dialog__body {
    text-align: initial;
    padding: 15px !important;
}
.header_view {
  align-items: center;
  width: 99%;
  margin: auto;
  padding-bottom: 10px;
}

.header_view>div {
  margin-right: 30px;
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

/* ===== 手氩4级联动选择面板样式 ===== */
.argon-panel {
  height: 280px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  background: #fff;
  display: flex;
  flex-direction: column;
}

.argon-panel-header {
  padding: 8px 12px;
  background: #f5f7fa;
  border-bottom: 1px solid #dcdfe6;
  font-weight: bold;
  font-size: 13px;
  color: #606266;
}

.argon-list-container {
  flex: 1;
  overflow: hidden;
}

.argon-list-item {
  padding: 8px 12px;
  cursor: pointer;
  font-size: 12px;
  border-bottom: 1px solid #f0f0f0;
  transition: all 0.2s;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.argon-list-item:hover {
  background: #ecf5ff;
}

.argon-list-item.active {
  background: #409eff;
  color: #fff;
}

.argon-checkbox-item {
  padding: 6px 12px;
  border-bottom: 1px solid #f0f0f0;
}

.argon-checkbox-item:hover {
  background: #f0f9eb;
}

.argon-checkbox-item .el-checkbox {
  display: block;
  font-size: 12px;
}

.argon-empty {
  padding: 20px;
  text-align: center;
  color: #909399;
  font-size: 12px;
}

/* 手氩汇总对话框样式 */
.argon-summary-dialog {
  max-width: 600px;
}

/* 后端处理日志弹窗样式 */
.processing-logs-dialog {
  width: 900px !important;
  max-width: 90vw !important;
}

.processing-logs-dialog .el-message-box__message {
  max-height: 70vh;
  overflow: hidden;
}
</style>