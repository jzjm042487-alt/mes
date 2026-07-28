<template>
    <div >
      <!-- 搜索栏-->
      <div class=" f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
        <div class="solution-header fx">
          <div class="flex header_view" style="padding-bottom: 10px">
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
              审批状态：
              <el-select size="mini" style="width: 140px" v-model="queryVo.momapprovestatus" @change="loadData(1)" clearable
                placeholder="审批状态">
                <el-option label="已排料" value="1"></el-option>
                <el-option label="待审批" value="2"></el-option>
              </el-select>
            </div>
          </div>
          <div class="fx fx-group">
            <div><el-button size="mini" class="btn btn-success" @click="loadData">筛选</el-button></div>
            <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
              <span class="icon iconfont">&#xe6b1;</span>
            </button>
          </div>
        </div>
        <el-form v-show="false" :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view" style="padding-bottom: 10px">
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
          </div>
        </el-form>
      </div>
      <div class="main-table">
          <div >
            <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
              <div class="fx" style="align-items: baseline;">
                <span class="f-title-icon f-text-orna-manage">
                  <i class="f-icon f-icon-page-title-administer"></i>
                </span>
                <h4>排料管理(技术员)</h4>
              </div>
              <div class="fx fx-group">
                <!-- <el-button size="small"  :disabled="selectData.length == 0 ? true : false" @click="add(3)">排料审批</el-button> -->
                <!-- <el-button size="small" :disabled="selectData.length != 1 ? true : false" @click="add(2)">排料图查看</el-button> -->
                <el-button size="small" @click="add(1)">自动排料</el-button>
                <!-- <el-upload action :limit="1" ref="rawmateriauploadref" :show-file-list="false"
                  :http-request="rawmaterialExcel" :file-list="rawmaterialfileList">
                  <el-button class="btn " :disabled="selectData.length != 1 || momischartimported == 1"
                    size="small">排料图导入</el-button>
                </el-upload> -->
              </div>
            </div>
            <!-- 表格主体-->
            <div class="table-body fx-fill">
              <VTable :isBorder="true" :handleRow="true" isType="selection" :columns="columns"  :Singlerow="true"
                height="35vh" :table-data="tableData" @handleRowClick="handleRowClick" :isPagination="isPagination"
                @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
                @selection-change="handleSelectionChange">
                <!-- 是否导入排料图(0:否，1: 是) -->
                <template slot="momischartimported" slot-scope="{row}">
                  <el-tag size="small" type="success" effect="dark" v-if="row.momischartimported == 1">是</el-tag>
                  <el-tag size="small" type="warning" effect="dark" v-else>否</el-tag>
                </template>
                <!-- 是否筒身排料(0:否，1: 是) -->
                <template slot="momischarge" slot-scope="{row}">
                  <el-tag size="small" type="success" effect="dark" v-if="row.momischarge == 1">是</el-tag>
                  <el-tag size="small" type="warning" effect="dark" v-else>否</el-tag>
                </template>
                <!-- 是否工序拼接(0:否，1: 是) -->
                <template slot="isapprove" slot-scope="{row}">
                  <el-tag size="small" type="success" effect="dark" v-if="row.isapprove == 0">是</el-tag>
                  <el-tag size="small" type="warning" effect="dark" v-else>否</el-tag>
                </template>
                <template slot="action" slot-scope="{row}">
                  <!-- <el-button type="danger" size="mini" @click.stop="ProductionOrder(row, 1)">生成焊缝</el-button> -->
                  <el-button type="danger" size="mini" :disabled="row.momisgenerateorder == 1"
                    @click.stop="ProductionOrder(row, 2)">生成订单</el-button>
                </template>
              </VTable>
            </div>
          </div>
          <!-- 材料详情 -->
          <div  style="padding-bottom: 20px;width: 98%;margin: auto;">
            <div class="table-header fx-b-c" style="padding: 0px 12px 0 0px">
              <div class="fx" style="align-items: baseline;">
                <span class="f-title-icon f-text-orna-bill">
                  <i class="f-icon f-icon-page-title-administer"></i>
                </span>
                <div class="flex header_view">
                  <h4>拼法详情</h4>
                  <div style="padding-left: 20px" v-if="handleRowClickdata.id">
                    排料状态：
                    <el-select style="width: 140px" v-model="detail.layoutstatus" clearable @change="get_material_detail"
                      size="mini" placeholder="排料状态">
                      <el-option v-for="item in momisgenerateorder" :key="item.value" :label="item.label" :value="item.value">
                      </el-option>
                    </el-select>
                  </div>
                  <div v-if="handleRowClickdata.id">
                    是否生成焊缝：
                    <el-select style="width: 140px" v-model="detail.momissynchf" clearable @change="get_material_detail"
                      size="mini" placeholder="是否生成焊缝">
                      <el-option label="否" value="0"></el-option>
                      <el-option label="是" value="1"></el-option>
                    </el-select>
                  </div>
                  <div v-if="handleRowClickdata.id">
                    是否生成派工单：
                    <el-select style="width: 140px" v-model="detail.momisgeneratedispatchorder" clearable
                      @change="get_material_detail" size="mini" placeholder="是否生成派工单">
                      <el-option label="否" value="0"></el-option>
                      <el-option label="是" value="1"></el-option>
                    </el-select>
                  </div>
                </div>
              </div>
      
              <div>
                <el-button size="small" @click="del_detail(1)" :disabled="material_detailids.length == 0">打印</el-button>
                <el-button type="danger" size="mini" :disabled="material_detailids.length == 0"
                  @click.stop="del_detail(2)">撤销明细</el-button>
              </div>
            </div>
            <div class=""  v-loading="loading" element-loading-text="加载中...">
              <el-table :data="material_detail" :border="true" :cell-style="styleBack" :header-cell-style="tableHeaderColor"
                height="38vh" ref="detailref" header-row-class-name="table-title" stripe @row-click="detailrowclick"
                @selection-change="(e) => detailrowclickChange(e)">
                <el-table-column type="selection" align="center" width="45"></el-table-column>
                <el-table-column align="center" type="index" width="50" label="序号">
                </el-table-column>
                <el-table-column align="center" width="120" label="零件图号" prop="momcomponentdrawingno" resizable>
                </el-table-column>
                <el-table-column align="center"  label="流程号" prop="momcodenumber" resizable>
                </el-table-column>
                <el-table-column align="center"  label="材质" prop="mommaterial" resizable>
                </el-table-column>
                <el-table-column align="center"  label="规格" prop="momspecification" resizable>
                </el-table-column>
                <el-table-column align="center" width="120" label="排料状态" prop="layoutstatus" resizable>
                  <template slot-scope="{row}">
                    <el-tag size="small" type="" effect="dark" v-if="row.layoutstatus == 0">未排料</el-tag>
                    <el-tag size="small" type="success" effect="dark" v-if="row.layoutstatus == 1">已排料</el-tag>
                    <el-tag size="small" type="warning" effect="dark" v-if="row.layoutstatus == 2">待审批</el-tag>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="140" label="是否生成焊缝 " prop="momissynchf" resizable>
                  <template slot-scope="{row}">
                    <el-tag size="small" type="success" effect="dark" v-if="row.momissynchf == 1">是</el-tag>
                    <el-tag size="small" type="warning" effect="dark" v-else>否</el-tag>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="140" label="是否生成派工单 " prop="momisgeneratedispatchorder" resizable>
                  <template slot-scope="{row}">
                    <el-tag size="small" type="success" effect="dark" v-if="row.momisgeneratedispatchorder == 1">是</el-tag>
                    <el-tag size="small" type="warning" effect="dark" v-else>否</el-tag>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="140" label="是否生成订单 " prop="momisgenerateorder" resizable>
                  <template slot-scope="{row}">
                    <el-tag size="small" type="success" effect="dark" v-if="row.momisgenerateorder == 1">是</el-tag>
                    <el-tag size="small" type="warning" effect="dark" v-else>否</el-tag>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="140" label="是否生成分批 " prop="momisgenerateorderbatch" resizable>
                  <template slot-scope="{row}">
                    <el-tag size="small" type="success" effect="dark" v-if="row.momisgenerateorderbatch == 1">是</el-tag>
                    <el-tag size="small" type="warning" effect="dark" v-else>否</el-tag>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="90" label="排料人" prop="nester" resizable>
                </el-table-column>
                <el-table-column align="center" width="160" label="排料时间" prop="nesttime" resizable>
                </el-table-column>
              </el-table>
            </div>
          </div>
        </div>
      <!-- 弹窗组件 -->
      <tubei-zing v-show="tubeiZingShow" ref="tubeizing" :visible.sync="tubeiZingShow" @tubeiZingclose="tubeiZingclose"
        :selectdata="selectDataList" @selectclick="selectDataclick11"></tubei-zing>
      <tubeizingDateclick v-show="tubeizingDateclickShow" ref="zingdetail" :visible1.sync="tubeizingDateclickShow"
        @tubeizing-dateclick-showclick="tubeizingDateclickShowclick"></tubeizingDateclick>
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
              <!-- <el-upload action :limit="1" :show-file-list="false" ref="getExcelupload" :http-request="getExcel"
              :file-list="fileList">
              <el-button size="small" :disabled="selectData.length==0?true:false"  size="small">结果导入</el-button>
            </el-upload> -->
              <el-upload action :limit="1" :show-file-list="false" :http-request="getExcelyuancail"
                :file-list="fileListyuancail">
                <el-button size="small" >点击上传</el-button>
              </el-upload>
              <div> <el-button size="small" style="margin-left:10px" @click="resultdownload" >模版下载</el-button>
              </div>
            </div>
          </div>
          <div v-if="resultitle == '排料升版'">
            <el-tabs v-model="activeName" @tab-click="handleClick">
              <el-tab-pane label="落料单" name="first"></el-tab-pane>
              <el-tab-pane label="切法" name="second"></el-tab-pane>
              <div v-loading="loading" v-if="activeName == 'first'" element-loading-text="加载中...">
                <el-table :data="blankingList_data" :header-cell-style="tableHeaderColor" border height="52vh"
                  :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                  <el-table-column align="center" type="index" label="序号" fixed="left" width="50">
                  </el-table-column>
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
                  <el-table-column align="center" width="100" prop="mombendradius" label="弯管半径">
                  </el-table-column>
                  <el-table-column align="center" width="100" prop="momballdiameter" label="通球直径">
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
                    <template slot-scope="{row}">
                      <el-tag type="success" effect="dark" v-if="row.momisinnerring == 1">是</el-tag>
                      <el-tag type="warning" effect="dark" v-else>否</el-tag>
                    </template>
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
              <div v-loading="loading" v-if="activeName == 'second'" element-loading-text="加载中...">
                <el-table :data="Cuttingmethod" :header-cell-style="tableHeaderColor" border height="52vh"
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
            </el-tabs>
          </div>
          <!-- 表格主体 -->
          <div v-else>
            <div v-loading="loading" element-loading-text="加载中...">
              <el-table :data="blankingList_data" :header-cell-style="tableHeaderColor" border height="58vh"
                :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column align="center" type="index" label="序号" fixed="left" width="50">
                </el-table-column>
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
                <el-table-column align="center" width="100" prop="mombendradius" label="弯管半径">
                </el-table-column>
                <el-table-column align="center" width="100" prop="momballdiameter" label="通球直径">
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
                  <template slot-scope="{row}">
                    <el-tag type="success" effect="dark" v-if="row.momisinnerring == 1">是</el-tag>
                    <el-tag type="warning" effect="dark" v-else>否</el-tag>
                  </template>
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
          <el-button size="small" @click="exportExcel" :disabled="disabled">导出排料结果</el-button>
        </div>
        <div class="flex" style="position: absolute;top: 59px;left: 25px;">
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
        <el-tabs type="border-card">
          <el-tab-pane label="落料单">
            <div v-loading="loading" element-loading-text="加载中...">
              <el-table :data="blankingList" :header-cell-style="tableHeaderColor" id="out-table2" border height="53vh"
                :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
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
                height="53vh" :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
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
      <el-dialog title="问题分解" top="4vh" :visible.sync="problem_show" width="90%" :before-close="cancellationclose"
        :close-on-click-modal="false" :show-close="true" center>
        <div class="flex" style="position: absolute;top: 52px;left: 20px;">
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
        <div style="position: absolute;top: 52px;right: 27px;">
          <el-button type="primary" size="mini" @click="download">模版下载</el-button>
        </div>
        <div v-loading="loading" element-loading-text="加载中...">
          <el-table :data="problemList" :header-cell-style="tableHeaderColor" id="out-table2" border height="63vh"
            :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
            <el-table-column align="center" type="index" label="序号" width="50">
            </el-table-column>
            <el-table-column align="center" prop="mommaterial" label="材质">
            </el-table-column>
            <el-table-column align="center" prop="momoutsidediameter" label="外径">
            </el-table-column>
            <el-table-column align="center" prop="momwallthickness" label="壁厚">
            </el-table-column>
            <el-table-column align="center" prop="mommaterialrate" label="原材料利用率">
            </el-table-column>
            <el-table-column align="center" width="80" prop="momsubmitstatus" label="是否提交">
              <template slot-scope="{row}">
                <!-- <span>{{ row.momsubmitstatus==0?'否':'是' }}</span> -->
                <el-tag type="warning" effect="dark"
                  v-if="row.momsubmitstatus == '0' || row.momsubmitstatus == null">否</el-tag>
                <el-tag type="success" effect="dark" v-else>是</el-tag>
              </template>
            </el-table-column>
            <el-table-column align="center" width="80" prop="momcalculatestatus" label="是否计算">
              <template slot-scope="{row}">
                <!-- <span>{{ row.momcalculatestatus==0?'否':'是' }}</span> -->
                <el-tag type="warning" effect="dark"
                  v-if="row.momcalculatestatus == '0' || row.momcalculatestatus == null">否</el-tag>
                <el-tag type="success" effect="dark" v-else>是</el-tag>
              </template>
            </el-table-column>
            <el-table-column align="center" width="80" prop="momimportstatus" label="是否导入">
              <template slot-scope="{row}">
                <!-- <span>{{ row.momimportstatus=='0'||row.momimportstatus==null?'否':'是' }}</span> -->
                <el-tag type="warning" effect="dark"
                  v-if="row.momimportstatus == '0' || row.momimportstatus == null">否</el-tag>
                <el-tag type="success" effect="dark" v-else>是</el-tag>
              </template>
            </el-table-column>
  
            <el-table-column align="center" prop="specification" width="380" label="操作">
              <template slot-scope="{row}">
                <div class="flex">
                  <el-button type="primary" size="mini"
                    :disabled="row.momsubmitstatus == 1 && row.momcalculatestatus == 1"
                    @click="problem_decomposition(row, 1)">提交排料</el-button>
                  <el-button type="primary" size="mini" @click="problem_decomposition(row, 2)">问题查看</el-button>
                  <el-button type="primary" size="mini" @click="problem_decomposition(row, 3)">结果查看</el-button>
                  <el-upload action :limit="1" ref="rawmateriauploadref2" style="width:100px" :show-file-list="false"
                    :http-request="rawmaterialExcel2" :file-list="rawmaterialfileList2">
                    <el-button size="small" @click="problem_decomposition(row, 4)" :disabled="row.momimportstatus == '1'">结果导入</el-button>
                  </el-upload>
                </div>
              </template>
            </el-table-column>
          </el-table>
        </div>
        <span slot="footer" class="dialog-footer">
          <el-button type="primary" size="mini" :disabled="disabled" @click="cancellation(2)">重 排</el-button>
          <el-button type="primary" size="mini" :disabled="disabled" @click="saveclick(2)">合 并</el-button>
        </span>
      </el-dialog>
      <el-dialog :title="dialogVisibletitle" :visible.sync="dialogVisible" :close-on-click-modal="false" center
        width="50%" :before-close="handleClose">
        <div v-if="dialogVisibletitle == '问题查看'">{{ momproblemjson }}</div>
        <div v-else>{{ momresultjson }}</div>
        <span slot="footer" class="dialog-footer">
          <el-button type="primary" @click="dialogVisibleclick">确 定</el-button>
        </span>
      </el-dialog>
      <!-- 筒身排料 -->
      <Simplifiedbody ref="Simplifiedbody" @Simplifiedbodyworkoutsucces="Simplifiedbodyworkoutsucces"></Simplifiedbody>
      <!-- pdf列表 -->
      <el-dialog title="排料图查看" :visible.sync="pdfshow" :close-on-click-modal="false" top="4vh" center width="60%"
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
        <el-table :data="previewList" :header-cell-style="tableHeaderColor" border height="74vh"
          :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
          <el-table-column align="center" type="index" label="序号" width="55">
          </el-table-column>
          <el-table-column align="center" prop="url" label="地址">
          </el-table-column>
          <el-table-column align="center" width="80" label="操作">
            <template slot-scope="{row}">
              <el-button type="primary" size="mini" @click="previewclick(row)">预览</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-dialog>
      <el-dialog title="pdf预览" :visible.sync="pdf2show" :close-on-click-modal="false" top="4vh" center width="80%"
        :before-close="pdfshowclose(2)">
        <iframe :src="fileUrl" id="iframeBox" ref="iframeRef" frameborder="0" style="width: 100%; height: 800px"></iframe>
      </el-dialog>
      <!-- 选择材料员数据列表 -->
      <el-dialog title="选择材料员数据列表" :visible.sync="materialmanshow" :close-on-click-modal="false" top="4vh" center
        width="90%" :before-close="pdfshowclose">
        <el-form :model="materialmanform" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              工号：
              <el-input style="width: 140px" v-model="materialmanform.momJobNumber" clearable
                @keyup.enter.native="getmaterialmanList(1)" placeholder="工号" size="mini"></el-input>
            </div>
            <div>
              部件图号：
              <el-input style="width: 140px" v-model="materialmanform.momPartsDrawingNumber" clearable
                @keyup.enter.native="getmaterialmanList(1)" placeholder="部件图号" size="mini"></el-input>
            </div>
            <div>
              状态：
              <el-select style="width: 260px" v-model="materialmanform.barrellayoutstatus" @change="getmaterialmanList(1)"
                multiple size="mini" placeholder="状态">
                <el-option v-for="item in importstatus_data" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </div>
          </div>
        </el-form>
        <el-table :data="materialmanList" :header-cell-style="tableHeaderColor" border :height="tableHeight" ref="materialmanref"
          :cell-style="{ padding: '5px 0', 'font-size': '13px' }" @row-click="handleRowClick_materialman"
          @selection-change="(e) => handleSelectionChange_materialman(e)">
          <el-table-column type="selection" align="center" width="45"></el-table-column>
          <el-table-column align="center" type="index" label="序号" width="55"></el-table-column>
          <el-table-column align="center" label="状态" prop="barrellayoutstatus" resizable>
            <template slot-scope="{row}">
              <span v-if="row.barrellayoutstatus == 0 || row.barrellayoutstatus == null">筒身未排料</span>
              <span v-if="row.barrellayoutstatus == 1">筒身部分排料</span>
              <span v-if="row.barrellayoutstatus == 2">筒身已排料</span>
            </template>
          </el-table-column>
          <el-table-column align="center" label="工号" prop="momjobnumber" resizable></el-table-column>
          <el-table-column align="center" label="项目名称" prop="momprojectname" resizable></el-table-column>
          <el-table-column align="center" label="部件图号" prop="mompartsdrawingnumber" resizable></el-table-column>
          <el-table-column align="center" label="部件名称" prop="mompartsdrawingname" resizable></el-table-column>
          <el-table-column align="center" label="总根数" prop="totalRootsNumber" resizable></el-table-column>
          <el-table-column align="center" label="导入根数" prop="importRootsNumber" resizable></el-table-column>
        </el-table>
        <div style="padding-top: 10px;">
          <el-pagination style="right: 20px;" :total="materialmantotal" small :current-page="materialmanform.currentPage"
            :page-size="materialmanform.pageSize" @current-change="(e) => materialmannumber(e)"
            layout="total,prev, pager, next" background></el-pagination>
        </div>
        <span slot="footer" class="dialog-footer">
          <el-button size="small" @click="pdfshowclose">取 消</el-button>
          <el-button size="small" type="primary" :disabled="materialmanListids.length != 1" @click="materialmanchange">确 定</el-button>
        </span>
      </el-dialog>
      <!-- 101导入原材料数据弹窗 -->
      <el-dialog title="原材料导入" :visible.sync="import_popup" width="85%" center :close-on-click-modal="false"
        :show-close="false" top="4vh">
        <el-form label-width="100px" class="fx fx-warp">
          <div class="flex searchFrom_header">
            <div class="flex">
              <div style="margin: 0 10px">
                <el-upload action :limit="1" :show-file-list="false" :http-request="materialrequest"
                  :file-list="materialfileList">
                  <el-button size="small" :disabled="loading" >点击上传</el-button>
                </el-upload>
              </div>
              <el-button size="small" :disabled="loading" @click="materialdownload">模板下载 </el-button>
            </div>
          </div>
        </el-form>
        <el-table :data="import_Data" height="60vh" :border="true" :header-cell-style="tableHeaderColor"
          ref="importmaterials" header-row-class-name="table-title" stripe @row-click="handleRowClick_import"
          @selection-change="(e) => handleSelectionChange_import(e)">
          <el-table-column type="selection" align="center" width="45"></el-table-column>
          <el-table-column type="index" width="55" align="center" label="序号"></el-table-column>
          <el-table-column label="检验编码" align="center" prop="momjobnumber" resizable></el-table-column>
          <el-table-column label="材质" align="center" prop="momcomponentdrawingno" resizable></el-table-column>
          <el-table-column label="检验编码" align="center" prop="mominspectioncode" resizable></el-table-column>
          <el-table-column label="材质" align="center" prop="momMaterialQuality" resizable></el-table-column>
          <el-table-column label="外径" align="center" prop="momOutsideDiameter" resizable></el-table-column>
          <el-table-column label="壁厚" align="center" prop="momWallThickness" resizable></el-table-column>
          <el-table-column label="长度" align="center" prop="momLength" resizable></el-table-column>
          <el-table-column label="数量" align="center" prop="momRootNumber" resizable></el-table-column>
          <el-table-column label="是否必用" align="center" prop="momIsUse" resizable>
            <template slot-scope="scope">
              <el-select v-model="scope.row.momIsUse" placeholder="请选择">
                <el-option v-for="item in isoptions" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </template>
          </el-table-column>
        </el-table>
        <span slot="footer" class="dialog-footer">
          <el-button :disabled="disabled" @click="selectYCLDataclick_close">取 消</el-button>
          <el-button :disabled="disabled" type="primary" @click="selectYCLDataclick">确 定</el-button>
        </span>
      </el-dialog>
      <!-- 打印预览弹窗 -->
      <print ref="printdialog"></print>
    </div>
  </template>
  
  <script>
  import * as XLSX from 'xlsx';
  import { read, utils } from 'xlsx';
  import axios from 'axios';
  import FileSaver from 'file-saver';
  import vuemodal from '@/components/modal/modal.vue';
  import VTable from "@/components/Table_Component/Table_Component.vue";
  import Simplifiedbody from "./tubei/Simplifiedbody.vue";
  import print from "@/components/print/print.vue";
  import util from '@/utils/utils';
  export default {
    name: 'HomeView',
    components: {
      vuemodal, VTable, Simplifiedbody, print,
      tubeiZing: () => import('./tubei/tubeiZing.vue'),
      tubeizingDateclick: () => import('./tubei/tubeizingDateclick.vue'),
    //   AddModal: () => import('./addModal1.vue')
    },
    data() {
      return {
        tableHeight:'',
        // 明细筛选字段
        detail: {
          layoutstatus: '',
          momissynchf: '',
          momisgeneratedispatchorder: ''
        },
        handleRowClickdata: {},
        material_detailids: [],  //明细表选中的数据
        pdf2show: false,
        fileUrl: 'http://xjrbmgl.ts.cn/newspaper/2024-08-29/19/30-4749670.pdf',
        selectDataList: [],
        materialmanshow: false,  //选择材料员数据弹窗
        materialmanListids: [],
        materialmanList: [],
        materialmantotal: 0,
        materialmanform: {
          momJobNumber: '',
          momPartsDrawingNumber: '',
          currentPage: 1,
          pageSize: 20,
          barrellayoutstatus: [],
        },
        import_Data: [], //原材料导入解析的数据
        materialfileList: [],  //原材料导入的上传文件数据
        import_popup: false, //原材料导入弹窗
        isoptions: [{ value: "否", label: "否", }, { value: "是", label: "是", },],
        import_select_Data: [], //原材料导入弹窗选中的数据
        momischartimported: '',
        pdfshow: false,
        previewList: [],   //pdf预览弹窗列表
        resultitle: '',   //排料升版弹窗标题
        activeName: 'first',
        Cuttingmethod: [],   //切法数据
  
        momproblemjson: {},
        momresultjson: {},
        dialogVisibletitle: '',
        dialogVisible: false,
        problem_show: false,   //问题分解弹窗
        problemList: [],   //问题分解列表
  
        momisgenerateorder: [{ value: '0', label: '否' }, { value: '1', label: '是' }],
        fileListyuancail: [],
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
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,   //分页总数
        queryVo: {
          momapprovestatus: '',  //0未审批 1已审批
          momfactoryshortname: '101',
          momisgenerateorder: '',
          momisgenerateorderbatch: '',
          momisgeneratedispatchorder: '',
          momjobnumber: '',
          momcomponentdrawingno: '',
        },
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
        tableDatadata: {},   //单击事件选中的部件图号 工号
        columns: [
          {
            label: "工号",
            prop: "momjobnumber",
            align: "center",
          },
          {
            label: "部件图号",
            align: "center",
            prop: "momcomponentdrawingno",
          },
          {
            label: "是否导入排料图",
            slot: "momischartimported",
            align: "center",
          },
          {
            label: "是否筒身排料",
            slot: "momischarge",
            align: "center",
          },
          {
            label: "是否工序拼接",
            slot: "isapprove",
            align: "center",
          },
  
          {
            label: "原材料导入日期",
            prop: "momimporttime",
            width: '155',
            align: "center",
          },
          {
            label: "导入人员",
            prop: "momimportworker",
            align: "center",
          },
          {
            label: "排料日期",
            prop: "momdischargetime",
            width: '155',
            align: "center",
          },
          {
            label: "排料人员",
            prop: "momdischargeworker",
            align: "center",
          },
          {
            width: '110',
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
        problemid: '',
        momfactoryshortname:''
      }
    },
    computed: {
  
    },
     mounted() { 
        // 监听浏览器窗口变化，动态计算表格高度，
        window.onresize = () => {
          return (() => {
            this.tableHeight = window.innerHeight - 310+'px'
          })()
        }
      },
    created() {
      this.tableHeight = window.innerHeight - 310+'px'
      this.loadData();
      this.getDefaultCJInfo();
    },
    methods: {
      // 获取车间信息
      getDefaultCJInfo(){
        this.$http.get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo").then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              if(res.data.data && res.data.data.length > 0){
                this.momfactoryshortname = res.data.data[0].momFactoryShortName;
              } else {
                this.momfactoryshortname = '';
              }
            } else {
              this.momfactoryshortname = '';
              this.$message.error(res.data.message || res.data.info || '获取车间信息失败');
            }
          } else {
            this.momfactoryshortname = '';
            this.$message.error(res.info || '获取车间信息失败');
          }
        });
      },
      // 1打印 2拼法详情删除
      del_detail(e) {
        if (e == 1) {
          this.$refs.printdialog.print_close(true)
          let ids = []
          this.material_detailids.forEach(item => {
            ids.push(item.id)
          })
          this.$refs.printdialog.queryPrintDataByPljlbIds(ids.join(","))
          return
        }
        let pfids = []
        for (let index = 0; index < this.material_detailids.length; index++) {
          let item = this.material_detailids[index];
          // if (this.material_detailids[index].momisgeneratedispatchorder == 1) {
          //   this.$message.error({ message: '选中的数据当中包含了已生成订单，请重新选择！' }); return
          // }
          pfids.push(item.id)
        }
        this.$confirm('确定要撤销选中的数据吗?', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
          }).then(() => {
             const loading = this.$loading({
              lock: true,
              text: "正在撤销...",
              spinner: "el-icon-loading",
            });
            this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/revokeSpellingData?pfids=" + pfids.join(',')).then((res) => {
              loading.close()
              if (res.status == 200) {
                if (res.data.status == 200) {
                  this.$notify.success({ title: '成功', message: res.data.message || res.data.info || '撤销成功！' });
                  setTimeout(() => {
                    this.tableDatadata = {
                      momjobnumber: this.handleRowClickdata.momjobnumber,
                      momcomponentdrawingno: this.handleRowClickdata.momcomponentdrawingno
                    }
                    this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/getSpellingData?mompljlbid=" + this.handleRowClickdata.id +
                      '&layoutstatus=' + this.detail.layoutstatus + '&momissynchf=' + this.detail.momissynchf + '&momisgeneratedispatchorder=' + this.detail.momisgeneratedispatchorder + '&momjobnumber=' + this.handleRowClickdata.momjobnumber + '&mompartdrawno=' + this.handleRowClickdata.momcomponentdrawingno).then((res) => {
                        this.loading = false
                        if (res.status === 200) {
                          if (res.data.status == 200) {
                            this.material_detail = res.data.result || res.data.data || [];
                          } else {
                            this.material_detail = []
                            this.$notify.error({ title: '错误', message: res.data.message || res.data.info || '查询失败！' });
                          }
                        } else {
                          this.material_detail = []
                          this.$notify.error({ title: '错误', message: res.info });
                        }
                      });
                  }, 300);
                } else {
                  this.$notify.error({ title: '错误', message: res.data.message || res.data.info || '撤销失败！' });
                }
              } else {
                this.$notify.error({ title: '错误', message: res.info });
              }
            });
          }).catch(() => {
  
          });
       
      },
      // 拼法详情行点击事件
      detailrowclick(row) {
        this.material_detail.forEach(item => {
          if (item.id == row.id) {
            this.$nextTick(() => {
              this.$refs.detailref.toggleRowSelection(item, true);
            });
          } else {
            this.$nextTick(() => {
              this.$refs.detailref.toggleRowSelection(item, false);
            });
          }
        })
      },
      // 拼法详情选中的数据
      detailrowclickChange(e) {
        this.material_detailids = e
      },
      // 选择订单关闭事件
      tubeiZingclose() {
        this.getmaterialmanList()
      },
      // 材料员弹窗点击确定按钮
      materialmanchange() {
        this.selectDataList = this.materialmanListids
        window.localStorage.setItem("selectDataList", JSON.stringify(this.selectDataList));
        setTimeout(() => {
          this.utilsdata(this.materialmanListids)
          this.tubeiZingShow = true;
          this.$refs.tubeizing.intdata(0)
          this.$refs.tubeizing.loadData(0)  //参数0代表自动排料 1代表排料审批
        }, 100);
      },
      //  材料员数据分页
      materialmannumber(e) {
        this.materialmanform.currentPage = e
        this.getmaterialmanList()
      },
      // 获取材料员数据
      getmaterialmanList(e) {
        if(!this.momfactoryshortname){
          this.$message.error('当前车间未设置，请先设置车间！');
          return;
        }
        if (e == 1) {
          this.materialmanform.currentPage = 1
        }
        let datas = {
          currentPage: this.materialmanform.currentPage,
          momfactoryshortname: this.momfactoryshortname,
          pageSize: this.materialmanform.pageSize,
          momJobNumber: this.materialmanform.momJobNumber,
          momPartsDrawingNumber: this.materialmanform.momPartsDrawingNumber,
          momfullset: [],
          dischargeStatus: [],
          barrellayoutstatus: this.materialmanform.barrellayoutstatus || [],
        }
        window.localStorage.removeItem("ljpid");
        this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/listAll", JSON.stringify(datas)).then((res) => {
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status == 200) {
            if (res.data.status == 200) {
              const dataList = res.data.result || res.data.data || [];
              if (dataList && dataList.length > 0) {
                dataList.forEach(item => {
                  if (this.momrawbatchid == item.id) {
                    this.momrawbatch = item.momrawbatch
                  }
                })
              }
              this.materialmanList = dataList;
              this.materialmantotal = res.data.total || res.data.countPage || res.countPage || 0
            } else {
              this.materialmanList = [];
              this.materialmantotal = 0
              this.$message({ type: 'error', message: res.data.message || res.data.info || '查询失败！' });
            }
          } else {
            this.$message({ type: 'error', message: res.info });
            this.materialmantotal = 0
            this.materialmanList = [];
          }
        });
      },
      // 选择原材料数据选中的数据
      handleSelectionChange_materialman(e) {
        this.materialmanListids = e
      },
      // 选择原材料数据选中行的事件
      handleRowClick_materialman(row) {
        this.materialmanList.forEach(item => {
          if (item.id == row.id) {
            this.$nextTick(() => {
              this.$refs.materialmanref.toggleRowSelection(item, true);
            });
          } else {
            this.$nextTick(() => {
              this.$refs.materialmanref.toggleRowSelection(item, false);
            });
          }
        })
      },
      // 原材料模版下载
      materialdownload() {
        var link = "/clf/web/101ycl.xls";  //文件路径,附件名称要改成英文的
        var a = document.createElement("a");
        a.download = "原材料导入模板.xls";  //原本的中文名
        a.href = link;
        a.click()
      },
      // 导入弹窗点击当前行选中
      handleRowClick_import(row) {
        this.$nextTick(() => {
          this.$refs.importmaterials[0].toggleRowSelection(row);
        });
      }, // 多选
      handleSelectionChange_import(e) {
        this.import_select_Data = e;
      },
      // 原材料弹窗关闭
      selectYCLDataclick_close() {
        this.import_popup = false;
        this.import_Data = [];
      },
      //原材料弹窗确认按钮  
      selectYCLDataclick() {
        if (this.import_Data.length == 0) {
          this.$message.error("请先导入原材料数据！"); return
        }
        if (this.import_select_Data.length == 0) {
          this.$message.error("请选择需要保存的原材料数据！"); return
        }
        let [momComponentDrawingNo, momJobNumber, momComponentOrderId] = [[], [], []]
        this.import_select_Data.forEach(item => {
          momComponentDrawingNo.push(item.momcomponentdrawingno)
          momJobNumber.push(item.momjobnumber)
        })
        let datas = {
          materialDischargeRecord: {
            momComponentDrawingNo: momComponentDrawingNo.join(','),
            momJobNumber: momJobNumber.join(','),
            momComponentOrderId: ''
          },
          materialsDischarger: this.import_select_Data,
        }
        const loading = this.$loading({
          lock: true,
          text: "正在导入原材料...",
          spinner: "el-icon-loading",
        });
        this.$http.post(`/api/dgmompt/dgmomgl/v1.0/Material/saveBarrelRawMaterials`, datas).then((res) => {
          loading.close();
          if (res.status === 200) {
            if (res.data.status == 200) {
              this.$message.success({ title: '成功', message: res.data.message || res.data.info || '保存成功！' });
              this.selectYCLDataclick_close()
              setTimeout(() => {
                this.loadData();
              }, 300);
            } else {
              this.$message.error({ title: '错误', message: res.data.message || res.data.info || '保存失败！' });
            }
          } else {
            this.$message.error({ title: '错误', message: res.info });
          }
        });
      },
      //解析原材料导入的excel
      material_analysis(file) {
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
      materialrequest(file) {
        let name = file.file.name.split('.')
        const types = name[name.length - 1]; //获取文件后缀
        const fileType = ["xlsx", "xls"].some((item) => item === types);
        if (!fileType) {
          this.$message.error("新选择Excel文件！");
          this.materialfileList = []; //清空数据
          return;
        }
        const loading = this.$loading({
          lock: true,
          text: "正在解析Excel...",
          spinner: "el-icon-loading",
        });
        this.material_analysis(file).then((tableJson) => {
          if (tableJson && tableJson.length > 0) {
            //成功解析出数据
            let dataExcel = tableJson[0];
            const result = dataExcel.sheet.map((obj) => {
              return {
                momjobnumber: obj["工号（必填）"],
                momcomponentdrawingno: obj["部件图号（必填）"],
                mominspectioncode: obj["检验编码（必填）"],
                momMaterialQuality: obj["材质（必填）"],
                guige: obj['规格（必填）'],
                momRealMaterialQuality: obj["真实材质（必填）"],
                momRealSpecifications: obj['真实规格（必填）'],
                // momOutsideDiameter: obj["外径（必填）"],
                // momWallThickness: obj["壁厚（必填）"],
                momLength: obj["长度（必填）"],
                momRootNumber: obj["数量（必填）"],
                momIsUse: obj["是否必用是/否（必填）"],
              };
            });
            let [MomMaterialQuality2, show] = ['', true]
            for (let index = 0; index < result.length; index++) {
              let item = result[index];
              loading.close();
              this.materialfileList = []; //清空数据
              MomMaterialQuality2 = item.momMaterialQuality + item.momOutsideDiameter + item.momWallThickness
              if (!item.momjobnumber) {
                this.$message.error("表格第" + Number(index + 1) + "行的工号字段为空，请重新编辑后导入！"); return
              }
              if (!item.momcomponentdrawingno) {
                this.$message.error("表格第" + Number(index + 1) + "行的部件图号字段为空，请重新编辑后导入！"); return
              }
              if (!item.mominspectioncode) {
                this.$message.error("表格第" + Number(index + 1) + "行的检验编码字段为空，请重新编辑后导入！"); return
              }
              if (!item.momMaterialQuality) {
                this.$message.error("表格第" + Number(index + 1) + "行的材质字段为空，请重新编辑后导入！"); return
              }
              if (!item.guige) {
                this.$message.error("表格第" + Number(index + 1) + "行的规格字段为空，请重新编辑后导入！"); return
              }
              if (!item.momLength) {
                this.$message.error("表格第" + Number(index + 1) + "行的长度字段为空，请重新编辑后导入！"); return
              }
              if (!item.momIsUse) {
                this.$message.error("表格第" + Number(index + 1) + "行的是否必用字段为空，请重新编辑后导入！"); return
              }
  
            }
            if (show == true) {
              result.forEach(item => {
                item.guige3 = item.guige
                if (!item.momRealMaterialQuality) {
                  item.momRealMaterialQuality = item.momMaterialQuality
                }
                if (!item.momRealSpecifications) {
                  item.momRealSpecifications = item.guige3
                }
                if (item.momRealMaterialQuality == item.momMaterialQuality && item.guige == item.momRealSpecifications) {
                  item.momIsSubstitute = 0
                } else {
                  item.momIsSubstitute = 1
                }
                item.guige = item.guige.split('×')
                item.waijing = item.guige[0].split('φ')
              })
              for (let index = 0; index < result.length; index++) {
                if (result[index].guige.length < 2) {
                  this.$message.error("原材料导入模版的规格字段格式不正确！"); return
                }
              }
              this.$message.success("数据导入成功！");
              result.forEach(item => {
                item.momOutsideDiameter = item.waijing[1]
                item.momWallThickness = item.guige[1]
              })
              this.import_Data = result;
              this.import_Data.forEach(item => {
                this.$nextTick(() => {
                  this.$refs.importmaterials.toggleRowSelection(item, true)
                })
              })
              this.materialfileList = []; //清空数据
            }
          } else {
            this.materialfileList = []; //清空数据
            loading.close();
            this.$message.error("数据导入失败！");
          }
          setTimeout(() => {
            loading.close();
          }, 500);
        });
      },
      // pdf预览单个
      previewclick(e) {
        window.open(e.address); // 重新打开一个浏览器页进行预览
      },
      // 关闭pdf弹窗
      pdfshowclose(e) {
        if (e == 2) {
          this.pdfshow2 = false
        } else {
          this.materialmanform.momJobNumber = ''
          this.materialmanform.momPartsDrawingNumber = ''
          this.materialmanform.barrellayoutstatus = ''
          this.materialmanshow = false
          this.materialmanList = []
          this.materialmanListids = []
          this.materialmanform.currentPage = 1
          this.pdfshow = false
          this.previewList = []
          this.loadData()
        }
      },
      // pdf文件上传成功回调事件
      Simplifiedbodyworkoutsucces(e) {
        setTimeout(() => {
          this.utilsdata(this.materialmanListids)
          this.$refs.tubeizing.intdata(e)
          this.$refs.tubeizing.loadData(e)  //参数0代表自动排料 1代表排料审批
        }, 100);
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
        var link = "/wlgljsy101/static/word/resultdownload.xlsx";  //文件路径,附件名称要改成英文的
        var a = document.createElement("a");
        a.download = "排料结果导入模版.xlsx";  //原本的中文名
        a.href = link;
        a.click()
      },
      download() {
        var link = "/wlgljsy101/static/word/Singleproblem.xlsx";  //文件路径,附件名称要改成英文的
        var a = document.createElement("a");
        a.download = "单问题导入模板.xlsx";  //原本的中文名
        a.href = link;
        a.click()
      },
      tableHeaderColor({ row, column, rowIndex, columnIndex }) {
        if (rowIndex === 0) {
          return "color:rgba(0, 0, 0, .65);height:30px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
        }
      },
      // 问题解说 导入结果
      rawmaterialExcel2(file) {
        const types = file.file.name.split(".")[1]; //获取文件后缀
        const fileType = ["xlsx", "xls"].some((item) => item === types);
        if (!fileType) {
          this.rawmaterialfileList2 = []; //清空数据
          this.$message.error("请选择Excel文件");
          this.$refs.rawmateriauploadref2.clearFiles();
          return;
        }
        this.$Loading.service();
        this.uploadrawmaterial2(file)
        this.$refs.rawmateriauploadref2.clearFiles();
      },
      // 导入切法数据  请求后台接口
      async uploadrawmaterial2(file) {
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
      // 切法导入 导入文件  
      rawmaterialExcel(file) {
        const types = file.file.name.split(".")[1]; //获取文件后缀
        const fileType = ["xlsx", "xls"].some((item) => item === types);
        if (!fileType) {
          this.rawmaterialfileList = []; //清空数据
          this.$message("格式错误！请重新选择");
          this.$refs.rawmateriauploadref.clearFiles();
          return;
        }
        this.$Loading.service();
        this.uploadrawmaterial(file)
        this.$refs.rawmateriauploadref.clearFiles();
      },
      // 导入切法数据  请求后台接口
      async uploadrawmaterial(file) {
        const formData = new FormData()
        formData.append('file', file.file)
        let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/dischargeChartImport?pljlbid=" + this.selectData[0].id, {
          method: "post",
          headers: {
            "Content-Type": "multipart/form-data"
          }, body: formData
        })
        this.loading = false;
        res.json().then((data) => {
          this.disabled = false
          this.rawmaterialfileList = []; //清空数据
          this.$refs.rawmateriauploadref.clearFiles();
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => { loadingInstance.close(); });
          if (data.status == 200) {
            this.$notify.success({ title: '成功', message: data.info });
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
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/getNestSubResult", { id: row.id }).then((res) => {
            this.loading = false
            if (res.status == 200) {
              if (res.data.status == 200) {
                this.$notify.success({ title: '成功', message: res.data.message || res.data.info || '操作成功！' });
                setTimeout(() => {
                  this.get_queryProblemDisasmList()
                }, 500);
              } else {
                this.$notify.error({ title: '错误', message: res.data.message || res.data.info || '操作失败！' });
              }
            } else {
              this.$notify.error({ title: '错误', message: res.info });
            }
          });
        } else if (type == 2) {
          this.dialogVisible = true
          this.dialogVisibletitle = '问题查看'
          this.momproblemjson = JSON.parse(row.momproblemjson)
        } else if (type == 3) {
          this.dialogVisible = true
          this.dialogVisibletitle = '结果查看'
          this.momresultjson = JSON.parse(row.momresultjson)
        } else {
          this.problemid = row.id
        }
      },
      // 派工单生成工时
      dispatchOrderHours(row) {
        let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/dispatchOrderHours", { mompljlbid: row.id }).then((res) => {
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$notify.success({ title: '成功', message: res.data.message || '工时计算成功！' });
            } else {
              this.$notify.error({ title: '错误', message: res.data.message || res.data.info || '工时计算失败！' });
            }
          } else {
            this.$notify.error({ title: '错误', message: res.info });
          }
        });
      },
      // 1生成焊缝 2生产订单 3排料图查看
      ProductionOrder(row, type,isloading) {
        if (type == 2) {
          this.$confirm('确定要将当前数据生成订单吗?', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
          }).then(() => {
            let loadingInstance = this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/generatPfOrderByPjljbidnew", { mompljlbid: row.id }).then((res) => {
              this.$nextTick(() => { loadingInstance.close(); });
              if (res.status == 200) {
                if (res.data.status == 200) {
                  this.$notify.success({ title: '成功', message: res.data.message || res.data.info || '生成订单成功！' });
                
                } else {
                  this.$notify.error({ title: '错误', message: res.data.message || res.data.info || '生成订单失败！' });
                }
              } else {
                this.$notify.error({ title: '错误', message: res.info });
              }
              setTimeout(() => {
                 this.dispatchOrderHours(row)   //派工单生成工时
              }, 300);
            });
            this.ProductionOrder(row, 1)
          }).catch(() => {
  
          });
        } else if (type == 1) {
          // if(isloading!=1){
            //  this.$Loading.service();
            // }
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/generatHfDataByPjljbid101", {
            mompljlbid: row.id,
            momweldtypename: '筒节环缝'
          }).then((res) => {
            if (res.status == 200) {
              if (res.data.status == 200) {
                this.$notify.success({ title: '成功', message: res.data.message || res.data.info || '生成焊缝成功！' });
                this.get_material_detail()
              } else {
                this.$notify.error({ title: '错误', message: res.data.message || res.data.info || '生成焊缝失败！' });
              }
            } else {
              this.$notify.error({ title: '错误', message: res.info });
            }
          });
        } else {
          
        }
  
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
          this.$message.error("请选择excel文件");
          this.fileListyuancail = []; //清空数据
          return;
        }
        this.loading = true
        this.analysis(file).then((tableJson) => {
          if (tableJson && tableJson.length > 0) {
            //成功解析出数据 dataExcel1落料单  dataExcel2切法
            let dataExcel = tableJson[0];
            let dataExcel2 = tableJson[1];
            const result = dataExcel.sheet.map((obj) => {
              return {
                jobnumber: obj["工号"].toString(),
                partdrawingno: obj["部件图号"],
                componentdrawingno: obj["零件图号"],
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
                mombendradius: obj['弯管半径'],
                momballdiameter: obj['通球直径'],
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
            let show = true
            let show2 = true
            result.forEach(item1 => {
              item1.momisspacebend = item1.momisspacebend == '是' ? 1 : 0
              item1.momisouterring = item1.momisouterring == '是' ? 1 : 0
              item1.momisinnerring = item1.momisinnerring == '是' ? 1 : 0
              item1.momweldingdirection = item1.momweldingdirection == '正' ? 0 : 1
              item1.mompljlbid = this.selectData[0].id
              this.momjobnumbers.forEach(item => {
                if (item1.jobnumber != item) {
                  show = false
                }
              })
            })
            result.forEach(item1 => {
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
            this.fileListyuancail = []; //清空数据
            this.loading = false
            if (show == false) {
              this.$message.error("已选择工号与导入数据工号不一致，无法导入！"); return
            } else if (show2 == false) {
              this.$message.error("已选择部件图号与导入数据部件图号不一致，无法导入！"); return
            } else {
              let [specification1, specification2] = [[], []]
              result.forEach(item => {
                specification1 = item.specification.split('φ')
                specification2 = specification1[1].split('×')
                item.nums = specification2[0]
              })
              let maxnum = result[0].nums
              result.forEach(item => {
                if (item.nums > maxnum) {
                  maxnum = item.nums;
                }
                if (maxnum == item.nums) {
                  item.momisouterring = 1
                } else {
                  item.momisouterring = 0
                }
              })
              this.Cuttingmethod = result2
              this.blankingList_data = result
            }
          } else {
            this.fileListyuancail = []; //清空数据
            this.$message.error("数据导入失败！");
          }
          setTimeout(() => {
            this.loading = false
          }, 500);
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
            if (res.data.status == 200) {
              this.Discharge_results_data = res.data.result?.cuttingList || res.data.cuttingList || [];
              this.blankingList = res.data.result?.blankingList || res.data.blankingList || [];
            } else {
              this.Discharge_results_data = [];
              this.blankingList = [];
              this.$notify.error({
                title: '错误',
                message: res.data.message || res.data.info || '查询失败！'
              });
            }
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
      // 查询明细数据方法
      get_material_detail() {
        this.loading = true
        this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/getSpellingData?mompljlbid=" + this.handleRowClickdata.id +
          '&layoutstatus=' + this.detail.layoutstatus + '&momissynchf=' + this.detail.momissynchf + '&momisgeneratedispatchorder=' + this.detail.momisgeneratedispatchorder + '&momjobnumber=' + this.handleRowClickdata.momjobnumber + '&mompartdrawno=' + this.handleRowClickdata.momcomponentdrawingno).then((res) => {
            this.loading = false
            if (res.status === 200) {
              if (res.data.status == 200) {
                this.material_detail = res.data.result || res.data.data || [];
              } else {
                this.material_detail = []
                this.$notify.error({ title: '错误', message: res.data.message || res.data.info || '查询失败！' });
              }
            } else {
              this.material_detail = []
              this.$notify.error({ title: '错误', message: res.info });
            }
          });
      },
      // 主列表行点击事件
      handleRowClick(row) {
        return
        this.handleRowClickdata = row
        this.tableDatadata = {
          momjobnumber: row.momjobnumber,
          momcomponentdrawingno: row.momcomponentdrawingno
        }
        this.get_material_detail()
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
          console.log('导出失败', e)
          this.$notify.error({ title: '失败', message: '排料结果导出失败！' })
        }
      },
  
      // 原材料导入弹窗关闭事件
      rawmaterialshow_close() {
        this.printdialog = false
        this.rawmaterialshow = false
        this.momrawbatchid = ''
        this.momrawbatch = ''
        this.loading = false
        this.materialcategoryids = []
        this.blankingList_data = []
      },
      // 1结果导入弹窗确定事件 
      rawmaterialshow_save(e) {
        if (this.resultitle == '排料升版') {
           let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/reImportDischargeResut", {
            blankingSheetList: this.blankingList_data,
            cuttingPipeList: this.Cuttingmethod
          }).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            // console.log('导入排料结果',res)
            if (res.status === 200) {
              if (res.data.status == 200) {
                this.rawmaterialshow = false
                this.blankingList_data = []
                this.Cuttingmethod = []
                this.$notify.success({
                  title: '成功',
                  message: res.data.message || res.data.info || '导入成功！'
                });
              } else {
                this.$notify.error({
                  title: '错误',
                  message: res.data.message || res.data.info || '导入失败！'
                });
              }
            } else {
              this.$notify.error({
                title: '错误',
                message: res.info
              });
            }
          });
        } else {
           let loadingInstance = this.$Loading.service();
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/saveBlankSheet", {
            blankingSheetList: this.blankingList_data,
          }).then((res) => {
            this.$nextTick(() => { loadingInstance.close(); });
            // console.log('导入排料结果',res)
            if (res.status === 200) {
              if (res.data.status == 200) {
                this.rawmaterialshow = false
                this.blankingList_data = []
                this.Cuttingmethod = []
                this.$notify.success({
                  title: '成功',
                  message: res.data.message || res.data.info || '保存成功！'
                });
              } else {
                this.$notify.error({
                  title: '错误',
                  message: res.data.message || res.data.info || '保存失败！'
                });
              }
            } else {
              this.$notify.error({
                title: '错误',
                message: res.info
              });
            }
          });
        }
      },
      // 弹窗保存
      saveclick(e) {
        if (e == 1) {
          this.Discharge_results_data = []
          this.blankingList = []
          this.modal_show = false;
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
              if (res.data.status == 200) {
                this.problemList = []
                this.problem_show = false
                this.$notify.success({ title: '成功', message: res.data.message || res.data.info || '合并成功！' });
              } else {
                this.$notify.error({ title: '错误', message: res.data.message || res.data.info || '合并失败！' });
              }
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
                if (res.data.status == 200) {
                  this.loading = false
                  this.disabled = false
                  this.problemList = []
                  this.problem_show = false
                  this.$message({
                    type: 'success',
                    message: res.data.message || '操作成功!'
                  });
                } else {
                  this.loading = false
                  this.disabled = false
                  this.$message({
                    type: 'error',
                    message: res.data.message || res.data.info || '操作失败！'
                  });
                }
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
      tubeizingDateclickShowclick() {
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
      // 管子排料  第一个弹窗点击确定按钮 119092 46S2433MX
      selectDataclick11(e) {
        this.materialmanListids = e
        window.localStorage.setItem('selectlist', JSON.stringify(e))
        this.$refs.Simplifiedbody.Simplifiedbodyworkout = true
        if (e[0].layoutstatus == 1) {
          setTimeout(() => {
            this.$refs.Simplifiedbody.get_queryTSData()
          }, 200);
        }
        this.$nextTick(() => {
          this.$refs.Simplifiedbody.get_list_data()
        })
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
        window.localStorage.removeItem("ljpid");
        this.tableDatadata = {}
        this.material_detail = []
        let datas = this.queryVo
        datas.startpage = this.isPagination.pageNumber
        datas.limitlength = this.isPagination.pageSize
        let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryDischargeRecordList", JSON.stringify(datas)).then((res) => {
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status == 200) {
            if (res.data.status == 200) {
              const dataList = res.data.result || res.data.data || [];
              this.tableData = dataList;
              this.isPagination.total = res.data.total || res.data.count || res.count || 0
              if (dataList && dataList.length > 0) {
                dataList.forEach(item => {
                  if (this.momrawbatchid == item.id) {
                    this.momrawbatch = item.momrawbatch
                  }
                })
              }
            } else {
              this.tableData = [];
              this.isPagination.total = 0
              this.$message({
                type: 'error',
                message: res.data.message || res.data.info || '查询失败！'
              });
            }
          } else {
            this.$message({
              type: 'error',
              message: res.info ? res.info + '' + res.status : '查询失败！'
            });
            this.tableData = [];
          }

        }); return
      },
      // 
      utilsdata(arrlist) {
        window.localStorage.setItem('selectData', JSON.stringify(arrlist))
        let [momjobnumbers, mompartsdrawingnumbers] = [[], []]
        arrlist.forEach((item, index) => {
          momjobnumbers.push(item.momjobnumber);
          mompartsdrawingnumbers.push(item.momcomponentdrawingno);
        });
        this.momjobnumbers = Array.from(new Set(momjobnumbers));
        this.mompartsdrawingnumbers = Array.from(new Set(mompartsdrawingnumbers));
      },
      //    1结果导入  2排料预览  3排料审批 
      add(e) {
        if (e != 1) {
          this.selectDataList = this.selectData
          this.utilsdata(this.selectData)
        }
        if (e == 1) {
          this.materialmanshow = true
          setTimeout(() => {
            this.getmaterialmanList()
          }, 200);
          // this.tubeiZingShow=true;
          // this.$refs.tubeizing.loadData(0)  //参数0代表自动排料 1代表排料审批
        } else if (e == 2) {
          if (this.selectData[0].mombarrelchartpath) {
            let arr = JSON.parse(this.selectData[0].mombarrelchartpath)
            let previewList = []
            arr.forEach(item => {
              let url = item.split("_")
              previewList.push({
                "url": url.length == 2 ? url[1] : url[1] + '_' + url[2],
                'address': item
              })
            })
            this.previewList = previewList
            this.pdfshow = true
          } else {
            this.$message({ type: 'warning', message: '暂无可查看数据!' });
          }
        } else if (e == 3) {
          setTimeout(() => {
            this.tubeiZingShow = true;
            this.$refs.tubeizing.intdata(1)
            this.$refs.tubeizing.loadData(1)
          }, 200);
        }
      },
      handleClose() {
        this.dialogVisible = false
      },
      // 获取问题分解列表
      get_queryProblemDisasmList() {
        this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryProblemDisasmList", { mompljlbid: this.selectData[0].id }).then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.problem_show = true
              this.problemList = res.data.result || res.data.data || []
              let loadingInstance = this.$Loading.service();
              this.$nextTick(() => { loadingInstance.close(); });
            } else {
              this.problemList = []
              this.$notify.error({ title: '错误', message: res.data.message || res.data.info || '查询失败！' });
            }
          } else {
            this.problemList = []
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
              if (data.code == 200) {
                const dataList = data.result?.data || data.data || [];
                if (Array.isArray(dataList) && dataList.length > 0) {
                  dataList.forEach((item, index) => {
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
                  this.Discharge_results_data = dataList
                } else {
                  this.momresultrate = ''
                  this.Discharge_results_data = []
                }
                this.blankingList = data.result?.blankingList || data.blankingList || []
              } else {
                this.Discharge_results_data = []
                this.blankingList = []
                this.momresultrate = ''
              }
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
        this.queryVo.momapprovestatus = '', //清空审批状态
          this.queryVo.momjobnumber = '',
          this.queryVo.momcomponentdrawingno = '',
          this.isPagination.pageNumber = 1;
        this.queryVo.momisgenerateorder = '',
          this.queryVo.momisgenerateorderbatch = '',
          this.queryVo.momisgeneratedispatchorder = '',
          this.loadData()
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
        if (e.length > 0) {
            let row=e[e.length-1]
            this.handleRowClickdata = row
            this.tableDatadata = {
            momjobnumber: row.momjobnumber,
            momcomponentdrawingno: row.momcomponentdrawingno
            }
          this.momischartimported = row.momischartimported
          this.get_material_detail()
        }
      },
    }
  }
  </script>
  <style scoped>
  .header_view {
    align-items: center;
    width: 99%;
    margin: auto;
    padding-bottom: 20px;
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