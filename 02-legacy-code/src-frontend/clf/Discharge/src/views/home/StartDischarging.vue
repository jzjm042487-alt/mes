<template>
  <div id="vueapp">
    <!-- 顶部 零件数据列表 切法/拼法 原材料数据列表-->
    <div class="Startdischarging_header_view">
      <!-- 零件数据列表 -->
      <div class="Startdischarging_view" style="width: 47%;height: 335px;">
        <div class="flex" style="margin-bottom: 10px;">
          <div class="elinput">
            <el-select clearable size="small" v-model="formInline.momcomponentdrawingno" style="width: 160px" filterable
              @change="search_click(1)" placeholder="零件图号">
              <el-option v-for="(item, index) in componentDrawingNoList" :key="index" :label="item.text"
                :value="item.text"></el-option>
            </el-select>
          </div>
          <div class="elinput">
            <el-select clearable size="small" v-model="formInline.upperLength" style="width: 100px" filterable
              @change="search_click(1)" placeholder="长度上限">
              <el-option v-for="(item, index) in upperLength" :key="index" :label="item.text"
                :value="item.text"></el-option>
            </el-select>
          </div>
          <div class="elinput">
            <el-select clearable size="small" v-model="formInline.lowerLength" style="width: 100px" filterable
              @change="search_click(1)" placeholder="长度下限">
              <el-option v-for="(item, index) in lowerLength" :key="index" :label="item.text"
                :value="item.text"></el-option>
            </el-select>
          </div>
          <div class="elinput">
            是否弯管:
            <el-select size="small" v-model="formInline.isBend" style="width: 80px" filterable @change="search_click(1)"
              placeholder="弯管">
              <el-option label="否" value="0"></el-option>
              <el-option label="是" value="1"></el-option>
            </el-select>
          </div>
          <el-button size="small" :disabled="selectdata.length > 0 ? false : true" icon="el-icon-plus" type="primary"
            @click="MergeBlanking(1)">添加</el-button>
          <el-button size="small" :disabled="selectdata.length > 0 && tabbardataindex == 0 ? false : true" type="primary"
            @click="MergeBlanking(2)">合并长度</el-button>
        </div>
        <div v-if="formInline.isBend == '0'">
          <el-table :header-cell-style="tableHeaderColor" :data="selectListleft" :height="selectListleftheight" stripe
            ref="selectListleft" tooltip-effect="dark" :cell-style="{ padding: '5px 0', 'font-size': '13px' }"
            @row-click="handleRowClick_selectListleft" :row-key="getRowKeys"
            @selection-change="(e) => handleSelectionChange_selectListleft(e)" border>
            <el-table-column type="selection" :reserve-selection="true" width="45"></el-table-column>
            <el-table-column align="center" prop="momjobnumber" label="工号"> </el-table-column>
            <el-table-column align="center" prop="mompartdrawingno" width="100" label="部件图号"></el-table-column>
            <el-table-column align="center" prop="momcomponentdrawingno" width="110" label="零件图号"> </el-table-column>
            <el-table-column align="center" prop="mombuttjoint" label="是否对接">
              <template slot-scope="{row}">
                <div>{{ row.mombuttjoint == 0 ? '否' : '是' }}</div>
              </template>
            </el-table-column>
            <el-table-column align="center" prop="momblankinglength" label="长度"> </el-table-column>
            <el-table-column align="center" prop="momdesignnumber" label="数量"> </el-table-column>
            <el-table-column align="center" prop="momlayoutednumber" label="已排数量"> </el-table-column>
            <el-table-column align="center" prop="mommergelength" label="合并长度"> </el-table-column>
          </el-table>
        </div>
        <div v-else>
          <el-table :header-cell-style="tableHeaderColor" :data="selectListleft" :height="selectListleftheight" stripe
            ref="selectListleft" tooltip-effect="dark" :cell-style="{ padding: '5px 0', 'font-size': '13px' }"
            @row-click="handleRowClick_selectListleft" :row-key="getRowKeys"
            @selection-change="(e) => handleSelectionChange_selectListleft(e)" border>
            <el-table-column type="selection" :reserve-selection="true" width="45"></el-table-column>
            <el-table-column align="center" prop="momjobnumber" width="90" label="工号"> </el-table-column>
            <el-table-column align="center" prop="mompartdrawingno" width="100" label="部件图号"></el-table-column>
            <el-table-column align="center" prop="momcomponentdrawingno" width="116" label="零件图号"> </el-table-column>
            <el-table-column align="center" prop="momblankinglength" label="长度"> </el-table-column>
            <el-table-column align="center" prop="momdesignnumber" label="数量"> </el-table-column>
            <el-table-column align="center" prop="momlayoutednumber" label="已排料数量"> </el-table-column>
            <el-table-column align="center" prop="mommergelength" label="合并长度"> </el-table-column>
          </el-table>
        </div>
        <div style="display: flex;align-items: center;justify-content: flex-end; padding-top: 10px;">
          <el-pagination v-if="selectListleft.length > 0" background style="text-align: right; padding: 6px 0"
            @size-change="(e) => handlePageSize(e)" @current-change="(e) => handlePageNumber(e)" :small="true"
            :current-page="isPagination.pageNumber" :page-sizes="isPagination.pageSizeOptions"
            :page-size="isPagination.pageSize" layout="total, sizes, prev, pager, next" :total="isPagination.total" />
        </div>
      </div>
      <!-- 切法 拼法 -->
      <div class="Startdischarging_view" style="width: 30%;">
        <!-- tabbar头部切换 -->
        <div class="tabbar_view">
          <div :class="tabbardataindex == index ? 'tabbars_ac' : ''" v-for="(item, index) in tabbardata" :key="index"
            @click="tabbarclick(index)">{{ item }}</div>
        </div>
        <!-- 切法模块 -->
        <div class="Startdischarging_center_view" v-if="tabbardataindex == 0">
          <div class="Startdischarging_center_left" ref="mainscroll1">
            <div class="Startdischarging_center">
              <div class="Startdischarging_center_title">已选择的图号：</div>
              <div class="tuhao_center">
                <div v-for="(item, i) in qiefa.bujian2" :key="i">{{ item }}</div>
              </div>
              <div class="Startdischarging_center_title">落料长度：{{ qiefa.momblankinglength }}</div>
              <div class="Startdischarging_center_title">落料数量：{{ qiefa.Partlength || '0' }}</div>
              <div class="Startdischarging_center_title">当前下料量：{{ qiefa.momdesignnumber }}</div>
              <div class="Startdischarging_center_title">已下数量：{{ qiefa.currentnumber }}</div>
              <div class="Startdischarging_center_title">下料比例：{{ qiefa.Partproportion || '-' }}</div>
              <div class="flex starbottom">
                <div style="width:70px" @click="tianjiayuanliao(0)">添加原料</div>
                <div v-if="qiefa.Partlength > 0" style="background-color: red;" @click="delUndercovershow(0)">删除</div>
                <span v-else></span>
              </div>
            </div>
            <div class="Startdischarging_center" v-for="(item, index) in qiefa.datalist" :key="index">
              <div class="Startdischarging_center_title">套下{{ index + 1 }}：</div>
              <div class="tuhao_center">
                <div v-for="(items, index) in item.arr" :key="index">{{ items }}</div>
              </div>
              <div class="Startdischarging_center_title">长度：{{ item.momblankinglength }}</div>
              <div class="Startdischarging_center_title">数量：{{ item.Partlength || '0' }}</div>
              <div class="Startdischarging_center_title">当前下料量：{{ item.momdesignnumber }}</div>
              <div class="Startdischarging_center_title">已下数量：{{ item.currentnumber }}</div>
              <div class="Startdischarging_center_title">下料比例：{{ item.Partproportion || '-' }}</div>
              <div class="flex starbottom">
                <div v-if="qiefa.momblankinglength > 0 && item.momblankinglength == 0" style="width:65px"
                  @click="addUndercovershow(1, index)">添加零件</div>
                <div v-if="qiefa.momblankinglength > 0 & item.momblankinglength == 0" style="width:65px"
                  @click="tianjiayuanliao(index + 1,)">添加原料</div>
                <div v-if="item.momblankinglength > 0" style="background-color: red;" @click="delUndercovershow(1, index)">
                  删除
                </div>
                <span v-else></span>
              </div>
            </div>
          </div>
          <div class="Startdischarging_center_right">
            <div class="Startdischarging_center_title">已选择原料：</div>
            <div class="Startdischarging_center_title">长度：{{ qiefa.yuancailiao.lengths }}</div>
            <div class="Startdischarging_center_title">数量：{{ qiefa.yuancailiao.numbers }}</div>
            <div class="flex starbottom">
              <div v-if="qiefa.yuancailiao.lengths > 0" style="background-color: red;" @click="del_rawmaterial">删除</div>
            </div>
          </div>
        </div>
        <!-- 拼法模块 -->
        <div class="Startdischarging_center_view" v-if="tabbardataindex == 1">
          <div class="Startdischarging_center_right" style="border-right: 1px solid #dbdada;border-left: none;">
            <div class="Startdischarging_center_title">已选择的图号：</div>
            <div class="tuhao_center">
              <div v-for="(item, i) in pinfa.bujian2" :key="i">{{ item }}</div>
            </div>
            <div class="Startdischarging_center_title">落料长度：{{ pinfa.momblankinglength }}</div>
            <div class="Startdischarging_center_title">落料数量：{{ pinfa.Partlength }}</div>
            <div class="Startdischarging_center_title">当前下料量：{{ pinfa.momdesignnumber }}</div>
            <div class="Startdischarging_center_title">已下数量：{{ pinfa.currentnumber }}</div>
            <div class="flex starbottom">
              <span></span>
              <div v-if="pinfa.bujian.length > 0" style="background-color: red;" @click="delUndercovershow(2)">删除</div>
              <span v-else></span>
            </div>
          </div>
          <div class="Startdischarging_center_left" ref="mainscroll2">
            <div :class="item.Referenceend == true ? 'Startdischarging_centerac' : 'Startdischarging_center'"
              v-for="(item, index) in pinfa.datalist" :key="index" style="margin-right: 1.5%;margin-left: 0;">
              <div class="Startdischarging_center_title">
                <div>第{{ index + 1 }}段：</div>
                <div v-if="item.Referenceend == true" class="jizhunduan" style="width: 70px;font-size: 13px;">基准端</div>
              </div>
              <div class="flex starbottom">
                <div v-if="pinfa.bujian.length > 0" @click="addUndercovershow(2, index)">添加</div>
                <div v-if="item.momblankinglength > 0" style="background-color: red;" @click="delUndercovershow(3, index)">
                  删除
                </div>
                <span v-else></span>
              </div>
              <div class="Startdischarging_center_title">长度:{{ item.momblankinglength }}</div>
              <div class="Startdischarging_center_title">规格:{{ item.momspecification || '-' }}</div>
              <div class="Startdischarging_center_title">材质:{{ item.mommaterial || '-' }}</div>
              <div class="Startdischarging_center_title">数量:{{ item.Partlength }}</div>
              <div class="Startdischarging_center_title">下料比例:{{ item.Partproportion || '-' }}</div>
              <div class="Startdischarging_center_title" style="align-items:center">定向:{{ item.direction || '-' }}
              </div>
              <div class="Startdischarging_center_title">形式: <div>{{ item.Cuttingform || '-' }}</div>
              </div>
            </div>
          </div>
        </div>
      </div>
      <!-- 原材料数据列表 -->
      <div class="Startdischarging_view" style="width: 22%;height: 300px;">
        <div class="flex" style="margin-bottom: 10px;">
          <div class="elinput" style="display: flex;align-items: center;">
            来料形式：
            <el-input clearable size="small" v-model="Incomingformvalue" placeholder="输入关键字查询" style="width: 170px;"
              @keyup.enter.native="search_click(2)"></el-input>
          </div>
          <el-button size="small" type="primary" :disabled="rawmaterialids.length == 0 ? true : false"
            @click="addrawmaterial_click()">添加</el-button>
        </div>
        <div class="flex" style="margin-bottom: 10px;">
          <div class="elinput" style="display: flex;align-items: center;">
            材质/规格：
            <el-select clearable size="small" v-model="Materialdataid" style="width: 170px" filterable
              @change="Materialdata_click" placeholder="材质/规格">
              <el-option v-for="item in Materialdata" :key="item.text" :label="item.text" :value="item.text">
              </el-option>
            </el-select>
          </div>
        </div>
        <VTable :isBorder="true" isType="selection" :isIndex="false" :columns="selectListright_columns" height="300px"
          :table-data="selectListright" :isPagination="isPagination2" @handlePageSize="handlePageSize_selectListright"
          @handlePageNumber="handlePageNumber_selectListright" @selection-change="handleSelectionChange_addrawmaterial">
          <template slot="momissurplus" slot-scope="{ row }">
            <span v-if="row.momissurplus == 0 || row.momissurplus == null">否</span>
            <span v-else-if="row.momissurplus == 1">是</span>
            <span v-else>管段</span>
          </template>
        </VTable>
      </div>
    </div>
    <!-- 剩余数量 下料切 下料拼 是否余料 -->
    <div class="flex center_middle">
      <div style="font-size: 18px;">
        <span class="f-title-icon f-text-orna-manage">
          <i class="f-icon f-icon-page-title-administer"></i>
        </span>{{ tabbardataindex == 0 ? "切法" : '拼法' }}明细
      </div>
      <div class="flexcenter" v-if="tabbardataindex == 0">
        <div class="elinput">
          刀口余量(mm):
          <el-input clearable size="small" type="text" oninput="if(isNaN(value)) { value = parseFloat(value) } if(value.indexOf('.')>0){value=value.slice(0,value.indexOf('.')+3)}"
            @change="handleInputChange" v-model="Blademargin" :placeholder="Blademargin"
            style="width: 115px"></el-input>
        </div>
        <div class="elinput">
          剩余长度(mm):
          <el-input clearable size="small" disabled v-model="Remaininglength" :placeholder="Remaininglength"
            style="width: 115px"></el-input>
        </div>
        <div class="elinput">
          余料 <el-switch v-model="expectation" @change="switchclick" active-color="#2DC4DC"></el-switch>
        </div>
        <el-button size="small" type="primary" @click="blanking(1)">下料(切)</el-button>
      </div>
      <div class="flexcenter" v-if="tabbardataindex == 1">
        定向：
        <div style="margin-right: 10px;">
          <el-select clearable size="small" @change="directionclick" :disabled="directionshow" v-model="direction"
            style="width: 115px" filterable placeholder="选择方向">
            <el-option label="上下" value="1"></el-option>
            <el-option label="下上" value="2"></el-option>
            <el-option label="左右" value="3"></el-option>
            <el-option label="右左" value="4"></el-option>
          </el-select>
        </div>
        <div class="elinput">
          剩余长度(mm):
          <el-input clearable size="small" disabled v-model="pinRemaininglength" :placeholder="pinRemaininglength"
            style="width: 115px" @keyup.enter.native="search_click"></el-input>
        </div>
        <el-button size="small" type="primary" @click="blanking(2)">下料(拼)</el-button>
      </div>
    </div>
    <!-- 切法数据列表 -->
    <div style="margin: auto;width: 98.5%;" v-if="tabbardataindex == 0">
      <el-table :header-cell-style="tableHeaderColor" :data="CuttingmethodData" height="250px"
        @row-click="handleRowClickqie" @selection-change="(e) => handleSelectionChangeqie(e)" ref="CuttingmethodData"
        stripe :cell-style="{ padding: '5px 0', 'font-size': '13px' }" border>
        <!-- <el-table-column  width="45" align="center" type="selection"></el-table-column> -->
        <el-table-column align="center" width="55" type="index" label="序号"> </el-table-column>
        <el-table-column align="center" prop="mommaterialquality" label="材质"> </el-table-column>
        <el-table-column align="center" prop="momspecifications" label="规格"></el-table-column>
        <el-table-column align="center" prop="momlength" label="原料"> </el-table-column>
        <el-table-column align="center" prop="momnumber" label="数量"> </el-table-column>
        <el-table-column align="center" v-for="(val, k) in Discharge_format" :key="k" :prop="k" :label="k">
        </el-table-column>
      </el-table>
    </div>
    <!-- 拼法数据列表 -->
    <div style="margin: auto;width: 98.5%;" v-if="tabbardataindex == 1">
      <el-table :header-cell-style="tableHeaderColor" :data="SpellingData" height="250px" @row-click="handleRowClickpin"
        @selection-change="(e) => handleSelectionChangepin(e)" ref="pinCuttingmethodData"
        :cell-style="{ padding: '5px 0', 'font-size': '13px' }" border>
        <!-- <el-table-column width="45" align="center" type="selection"></el-table-column> -->
        <el-table-column type="index" align="center" label="序号" width="55"></el-table-column>
        <el-table-column align="center" prop="momjobnumber" label="工号"> </el-table-column>
        <el-table-column align="center" prop="mompartdrawingno" label="部件图号"></el-table-column>
        <el-table-column align="center" prop="momcomponentdrawingno" label="管屏图号"> </el-table-column>
        <el-table-column align="center" prop="momblankinglength" label="用料长度"> </el-table-column>
        <el-table-column align="center" prop="momrootnumber" label="数量"> </el-table-column>
        <el-table-column align="center" prop="spellingform" label="拼法形式"> </el-table-column>
        <el-table-column align="center" v-for="(val, k) in Spelling_format" :key="k" :prop="k" :label="k">
        </el-table-column>
      </el-table>
    </div>
    <div style="height: 70px;"></div>
    <!-- 页面底部按钮  返回排料管理页面 提交审核 查看排料日志 排料消耗记录 排料作废 撤回-->
    <div class="flex center_bottom">
      <el-button type="primary" size="small" icon="el-icon-arrow-left" @click="submit_click(0)">返回排料管理页面</el-button>
      <el-button type="primary" size="small" icon="el-icon-check" @click="submit_click(1)">提交审核</el-button>
      <el-button type="primary" size="small" icon="el-icon-view" @click="DischargeLogshow = true">查看排料日志</el-button>
      <el-button type="primary" size="small" @click="submit_click(2)">排料消耗记录</el-button>
      <el-button type="primary" size="small" @click="submit_click(3)">排料作废</el-button>
      <el-button type="primary" size="small" @click="submit_click(4)">统计</el-button>
      <el-button type="primary" size="small" @click="submit_click(5)">撤回</el-button>
    </div>
    <!-- 添加合并下料弹窗 -->
    <el-dialog title="合并长度" :visible.sync="MergeBlankingshow" width="50%" top="4vh" :close-on-click-modal="false"
      :before-close="addrawmaterialshow_close" center>
      <div>
        <VTable :isBorder="true" :loading="loading" :columns="selectdata_columns" :table-data="selectdata">
        </VTable>
      </div>
      <span slot="footer" class="footer">
        合并长度：
        <div style="margin-right: 10px;"><el-input clearable size="small" type="number" v-model="Partlength"
            placeholder="合并长度" style="width: 115px"></el-input>
        </div>
        <el-button size="small" :disabled="disabled" @click="addrawmaterialshow_close">取 消</el-button>
        <el-button type="primary" :disabled="disabled" size="small" @click="MergeBlankingshow_save">确定合并</el-button>
      </span>
    </el-dialog>
    <!-- 排料日志弹窗 -->
    <el-dialog title="排料日志" :visible.sync="DischargeLogshow" width="80%" top="4vh" :close-on-click-modal="false"
      :before-close="DischargeLogshow_close" center>
      <div style="height:63vh;overflow: auto;">
        <div id="export-content">
          <h4 style="text-align: center;">切法明细</h4>
          <div v-if="CuttingmethodData.length > 0">
            <div v-for="(item, index) in CuttingmethodData" :key="index" style="margin-bottom: 10px;font-size: 12px;">
              <div style="margin-bottom:3px">
                <span>
                  <span style="font-weight: 600;">{{ index + 1 }}：</span>
                </span> {{ item.momcomponentdrawingno }} <span>{{ item.momcutcomment }}</span>
              </div>
              <div style="margin-left: 30px;margin-top:0">
                原材料长度： {{ item.momrawmaterialcomment }} <span v-if="item.momcomponentdrawingno1">与 </span>
                <span v-if="item.momcomponentdrawingno1">{{ item.momcomponentdrawingno1 }},{{ item.momcutcomment1
                  }}、套下</span>
                <span v-if="item.momcomponentdrawingno2">{{ item.momcomponentdrawingno2 }},{{ item.momcutcomment2
                  }}、套下</span>
                <span v-if="item.momcomponentdrawingno3">{{ item.momcomponentdrawingno3 }},{{
              item.momcutcomment3 }}、套下</span>
                <span v-if="item.momcomponentdrawingno4">{{ item.momcomponentdrawingno4 }},{{ item.momcutcomment4
                  }}、套下</span>
              </div>
            </div>
          </div>
          <div v-else style="margin:100px 0;width:100%;text-align:center;font-size:14px">暂无切法明细数据!</div>
          <h4 style="text-align: center;">拼法明细</h4>
          <div v-if="SpellingData.length > 0">
            <div v-for="(item, index) in SpellingData" :key="index" style="margin-bottom: 10px;font-size: 12px;">
              <div style="margin-bottom:3px">
                <span>
                  <span style="font-weight: 600;">{{ index + 1 }}：</span>
                </span> {{ item.momcomponentdrawingno }} <span>落料长度：{{ item.momblankinglength }}，数量：{{
              item.momrootnumber
            }}</span>
              </div>
              <div style="margin-left: 30px;margin-top:0">
                <span v-for="(items, indexs) in item.arrlist" :key="indexs">{{ items.name }}：{{ items.numbers }}，{{
              items.name2 }}：{{ items.mommaterials }}
                  <span v-if="indexs != item.arrlist.length - 1"> 、拼接</span>
                </span>
              </div>
            </div>
          </div>
          <div v-else style="margin:100px 0;width:100%;text-align:center;font-size:14px">暂无拼法明细数据!</div>
        </div>
      </div>
      <span slot="footer">
        <el-button type="primary" size="small" :disabled="disabled" icon="el-icon-download"
          @click="exportToWord">导出Word文档</el-button>
        <el-button type="primary" size="small" @click="DischargeLogshow_close">确 定</el-button>
      </span>
    </el-dialog>
    <!-- 零件选择弹窗 -->
    <el-dialog title="零件选择" :visible.sync="partselectionshow" width="50%" top="4vh" :close-on-click-modal="false"
      :before-close="partselectionshow_close" center>
      <div>
        <!-- 表格主体 -->
        <div>
          <el-table :data="selectdata" :border="true" ref="multipleTableDevice" header-row-class-name="table-title"
            height="430px" :summary-method="getSummaries" show-summary :header-cell-style="tableHeaderColor"
            :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
            <el-table-column label="序号" type="index" align="center" width="90"></el-table-column>
            <el-table-column label="工号" prop="momjobnumber" align="center" resizable></el-table-column>
            <el-table-column label="部件图号" prop="mompartdrawingno" align="center" resizable></el-table-column>
            <el-table-column label="零件图号" prop="momcomponentdrawingno" align="center" resizable></el-table-column>
            <el-table-column label="长度" prop="momblankinglength" align="center" resizable></el-table-column>
            <el-table-column label="数量" prop="momdesignnumber" align="center" resizable></el-table-column>
          </el-table>
        </div>
      </div>
      <span slot="footer" class="footer">
        <div style="margin-right: 10px;">
          可排数：{{ partcount || '0' }}
        </div>
        <div style="margin-right: 10px;" v-if="tabbardataindex == 0">
          零件比例：<el-input clearable size="small" type="number" v-model="Partproportion" placeholder="零件比例" maxlength="3"
            style="width: 115px"></el-input>
        </div>
        <div style="margin-right: 10px;">
          数量：<el-input clearable size="small" type="number" v-model="Partlength" placeholder="数量"
            style="width: 115px"></el-input>
        </div>
        <el-button size="small" :disabled="disabled" @click="partselectionshow_close">取 消</el-button>
        <el-button type="primary" size="small" :disabled="disabled" :loading="disabled"
          @click="partselectionshow_save">确
          定</el-button>
      </span>
    </el-dialog>
    <!-- 拼法添加原材料弹窗 -->
    <el-dialog :title="pintitle" :visible.sync="pin_addrawmaterialshow" width="60%" top="4vh"
      :close-on-click-modal="false" :before-close="addrawmaterialshow_close" center>
      <div>
        <div class="flex" style="margin-bottom: 10px;">
          <div class="elinput" style="display: flex;align-items: center;">
            材质/规格：
            <el-select clearable size="small" v-model="Materialdataid" style="width: 170px" filterable
              @change="Materialdata_click" placeholder="材质/规格">
              <el-option v-for="item in Materialdata" :key="item.text" :label="item.text" :value="item.text">
              </el-option>
            </el-select>
          </div>
          <div class="elinput" style="display: flex;align-items: center;">
            来料形式：
            <el-input clearable size="small" v-model="Incomingformvalue" placeholder="输入关键字查询" style="width: 170px;"
              @keyup.enter.native="search_click(2)"></el-input>
          </div>
        </div>
        <VTable :isBorder="true" isType="selection" :columns="selectListright_columns2" height="400px" ref="rawmaterial"
          :table-data="selectListright" :isPagination="isPagination2" @handlePageSize="handlePageSize_selectListright"
          @handlePageNumber="handlePageNumber_selectListright" @selection-change="handleSelectionChange_addrawmaterial">
          <template slot="momissurplus" slot-scope="{ row }">
            <span v-if="row.momissurplus == 0 || row.momissurplus == null">否</span>
            <span v-else-if="row.momissurplus == 1">是</span>
            <span v-else>管段</span>
          </template>
        </VTable>
      </div>
      <span slot="footer" class="footer">
        刀口余量：
        <div style="margin-right: 10px;"><el-input oninput="value=value.replace(/[^0-9]/g,'')" clearable size="small"
            v-model="residuenum" placeholder="比例" maxlength="6" style="width: 90px"></el-input>
        </div>
        基准端：
        <div style="margin-right: 10px;">
          <el-switch v-model="Referenceend" active-color="#2DC4DC"></el-switch>
        </div>
        比例：
        <div style="margin-right: 10px;"><el-input clearable size="small" type="number" v-model="Partproportion"
            placeholder="比例" maxlength="3" style="width: 90px"></el-input>
        </div>
        长度：
        <div style="margin-right: 10px;"><el-input clearable size="small" type="number" v-model="Blankinglength"
            placeholder="长度" style="width: 90px"></el-input>
        </div>
        数量：
        <div style="margin-right: 10px;"><el-input clearable size="small" type="number" v-model="Partlength"
            placeholder="数量" style="width: 90px"></el-input>
        </div>

        <el-button size="small" :disabled="disabled" @click="addrawmaterialshow_close">取 消</el-button>
        <el-button type="primary" :disabled="disabled" size="small" :loading="disabled"
          @click="pin_addrawmaterialshow_save">确 定</el-button>
      </span>
    </el-dialog>
    <!-- 添加原材料弹窗 -->
    <el-dialog title="添加原材料" :visible.sync="addrawmaterialshow" width="50%" top="10vh" :close-on-click-modal="false"
      :before-close="addrawmaterialshow_close" center>
      <div>
        <!-- 表格主体-->
        <div>
          <VTable :isBorder="true" :columns="rawmaterialids_columns" :table-data="rawmaterialids">
            <template slot="momissurplus" slot-scope="{ row }">
              <span v-if="row.momissurplus == 0 || row.momissurplus == null">否</span>
              <span v-else-if="row.momissurplus == 1">是</span>
              <span v-else>管段</span>
            </template>
          </VTable>
          <br />
        </div>
      </div>
      <span slot="footer" class="footer">
        <div style="margin-right: 10px;"><el-input clearable size="small" type="number" v-model="Partlength"
            placeholder="输入支数" style="width: 115px"></el-input>
        </div>
        <el-button size="small" :disabled="disabled" @click="addrawmaterialshow_close">取 消</el-button>
        <el-button type="primary" :disabled="disabled" size="small" :loading="disabled"
          @click="addrawmaterialshow_save">确
          定</el-button>
      </span>
    </el-dialog>
    <!-- 套下添加弹窗 -->
    <el-dialog title="套下添加" :visible.sync="Undercovershow" width="60%" top="4vh" :close-on-click-modal="false"
      :before-close="Undercovershow_close" center>
      <div>
        <div class="flex" style="padding-bottom: 10px;width: 98.5%;align-items: center;margin: auto;">
          <div class="elinput">
            <el-select clearable size="small" v-model="formInline.momcomponentdrawingno" style="width: 160px" filterable
              @change="search_click(1)" placeholder="零件图号">
              <el-option v-for="(item, index) in componentDrawingNoList" :key="index" :label="item.text"
                :value="item.text"></el-option>
            </el-select>
          </div>
          <div class="elinput">
            <el-select clearable size="small" v-model="formInline.upperLength" style="width: 120px" filterable
              @change="search_click(1)" placeholder="长度上限">
              <el-option v-for="(item, index) in upperLength" :key="index" :label="item.text"
                :value="item.text"></el-option>
            </el-select>
          </div>
          <div class="elinput">
            <el-select clearable size="small" v-model="formInline.lowerLength" style="width: 120px" filterable
              @change="search_click(1)" placeholder="长度下限">
              <el-option v-for="(item, index) in lowerLength" :key="index" :label="item.text"
                :value="item.text"></el-option>
            </el-select>
          </div>
          <div class="elinput">
            是否弯管:
            <el-select size="small" v-model="formInline.isBend" style="width: 80px" filterable @change="search_click(1)"
              placeholder="弯管">
              <el-option label="否" value="0"></el-option>
              <el-option label="是" value="1"></el-option>
            </el-select>
          </div>
        </div>
        <!-- 表格主体 -->
        <div>
          <el-table :header-cell-style="tableHeaderColor" :data="selectListleft" stripe ref="Undercovershow"
            tooltip-effect="dark" height="55vh" @row-click="handleRowClick_Undercovershow"
            :row-key="UndercovershowgetRowKeys" @selection-change="(e) => handleSelectionChange_Undercovershow(e)"
            :cell-style="{ padding: '5px 0', 'font-size': '13px' }" border>
            <el-table-column type="selection" width="40">
            </el-table-column>
            <el-table-column label="序号" type="index" width="50" align="center"></el-table-column>
            <el-table-column align="center" prop="momjobnumber" label="工号"> </el-table-column>
            <el-table-column align="center" prop="mompartdrawingno" label="部件图号"></el-table-column>
            <el-table-column align="center" prop="momcomponentdrawingno" label="零件图号"> </el-table-column>
            <el-table-column align="center" prop="momblankinglength" width="80" label="长度"> </el-table-column>
            <el-table-column align="center" prop="momdesignnumber" width="80" label="数量"> </el-table-column>
            <el-table-column align="center" prop="momlayoutednumber" width="90" label="已排料数量"> </el-table-column>
            <el-table-column align="center" prop="mommergelength" label="合并长度"> </el-table-column>
          </el-table>
          <br />
          <div style="display: flex;align-items: center;justify-content: flex-end; ">
            <el-pagination v-if="selectListleft.length > 0" background style="text-align: right; padding: 6px 0"
              @size-change="(e) => handlePageSize(e)" @current-change="(e) => handlePageNumber(e)" :small="true"
              :current-page="isPagination.pageNumber" :page-sizes="isPagination.pageSizeOptions"
              :page-size="isPagination.pageSize" layout="total, sizes, prev, pager, next" :total="isPagination.total" />
          </div>
        </div>
      </div>
      <span slot="footer" class="footer">
        <div style="padding-right:20px"> 已选数量汇总：{{ Undercovershowidsnumber }}</div>
        零件比例：
        <div style="margin-right: 10px;"><el-input clearable size="small" type="number" v-model="Partproportion"
            placeholder="零件比例" maxlength="3" style="width: 115px"></el-input>
        </div>
        数量：
        <div style="margin-right: 10px;"><el-input clearable size="small" type="number" v-model="Partlength"
            placeholder="数量" style="width: 115px"></el-input>
        </div>
        <el-button size="small" :disabled="disabled" @click="Undercovershow_close">取 消</el-button>
        <el-button type="primary" :disabled="disabled" size="small" :loading="disabled" @click="Undercovershow_save">确
          定</el-button>
      </span>
    </el-dialog>
    <!-- 排料消耗记录 -->
    <el-dialog title="排料消耗记录" :visible.sync="Consumption_recordsshow" width="50%" top="4vh"
      :close-on-click-modal="false" :before-close="Consumption_recordsshow_close" center>
      <div>
        <div class="flex" style="justify-content: space-between;margin-bottom: 10px;">
          <div class="elinput">材汇汇总：{{ momquota2 }}</div>
          <div class="elinput">利用率：{{ utilizationRate }}%</div>
        </div>
        <!-- 表格主体-->
        <VTable :isBorder="true" height="55vh" :loading="loading" :columns="Consumptiondata_columns"
          :table-data="Consumptiondata" :isPagination="isPagination3" @handlePageSize="handlePageSize_Consumptiondata"
          @handlePageNumber="handlePageNumber_Consumptiondata">
        </VTable>
      </div>
      <span slot="footer" class="footer">
        <div style="margin-right: 10px;">已使用汇总：{{ usedMeter }}</div>
        <el-button size="small" :disabled="disabled" @click="Consumption_recordsshow_close">取 消</el-button>
        <el-button type="primary" :disabled="disabled" size="small" :loading="disabled"
          @click="Consumption_recordsshow_close">确 定</el-button>
      </span>
    </el-dialog>
    <!-- 统计 -->
    <el-dialog title="统计" :visible.sync="statistics_recordsshow" width="75%" top="4vh" :close-on-click-modal="false"
      :before-close="Consumption_recordsshow_close" center>
      <div>
        <!-- 表格主体-->
        <VTable :isBorder="true" height="65vh" :loading="loading" :columns="statistics_columns"
          :table-data="statisticsdata">
          <template slot-scope="{row}" slot="momlayoutednumber">
            <span>{{ row.momlayoutednumber || '0' }}</span>
          </template>
        </VTable>
      </div>
      <span slot="footer" class="footer">
        <div style="margin-right: 10px;">共计 {{ statisticsdata.length }} 条数据</div>
        <el-button type="primary" :disabled="disabled" size="small" :loading="disabled"
          @click="Consumption_recordsshow_close">确 定</el-button>
        <div style="margin-right: 10px;margin-left: 10px;">下料长度：{{ sumBlankingLength || '0' }}</div>
        <div style="margin-right: 10px;">原料长度：{{ sumRawMaterialLength || '0' }}</div>
        <div style="margin-right: 10px;">差值：{{ diffLength || '0' }}</div>
      </span>
    </el-dialog>
    <!-- 添加原料 -->
    <el-dialog :title="rawmaterial_title" :visible.sync="rawmaterial_show" width="50%" top="20vh"
      :close-on-click-modal="false" :before-close="rawmaterial_close" center>
      <div style="margin: auto;width:40%">
        <div style="align-items: center;margin-bottom: 10px;" class="flex">
          <div style="width: 80px;">零件比例：</div> <el-input clearable size="small" type="number" v-model="Partproportion"
            placeholder="零件比例" maxlength="3" style="width: 135px"></el-input>
        </div>
        <div style="align-items: center;margin-bottom: 10px;" class="flex">
          <div style="width: 80px;">长度：</div> <el-input clearable size="small" type="number" v-model="rawmateriallength"
            placeholder="长度" style="width: 135px"></el-input>
        </div>
        <div style="align-items: center;" class="flex">
          <div style="width: 80px;">数量：</div> <el-input clearable size="small" type="number" v-model="Partlength"
            placeholder="数量" style="width: 135px"></el-input>
        </div>
      </div>
      <span slot="footer" class="footer">
        <el-button size="small" :disabled="disabled" @click="rawmaterial_close">取 消</el-button>
        <el-button type="primary" :disabled="disabled" size="small" :loading="disabled" @click="rawmaterial_save">确
          定</el-button>
      </span>
    </el-dialog>
  </div>
</template>
<script>
// import utils from "@/utils/utils.js"; 
// npm install file-saver -S  npm install html-docx-js -S   HTML内容导出Word文档
import VTable from "@/components/Table_Component/Table_Component.vue";
import FileSaver from 'file-saver'
import htmlDocx from "html-docx-js/dist/html-docx"
const r = /^\+?[1-9][0-9]*$/;//正整数
export default {
  components: { VTable },
  data() {
    return {
      partcount: 0,  //零件已选数量汇总
      qiefadata: [],   //切法明细选中数据
      pinfadata: [],   //拼法明细选中数据
      sumBlankingLength: 0,
      sumRawMaterialLength: 0,
      diffLength: 0,
      selectListleftheight: '336px',
      componentDrawingNoList: [],   //零件图号下拉数据
      Referenceend: false,   //拼法选择原材料弹窗基准端开关值
      pintitle: '添加原材料',    //拼法选择原材料弹窗标题

      rawmaterial_title: '',   //添加原料弹窗标题
      rawmaterial_show: false,
      rawmateriallength: '',   //添加原料长度

      Blademargin: 0,   //刀口余量
      momquota2: 0, //材料汇总：
      utilizationRate: 0,  //利用率：
      usedMeter: 0,   //已使用汇总：
      statistics_recordsshow: false,  //统计弹窗
      statisticsdata: [],   //统计列表数据
      // 统计列表表头
      statistics_columns: [{
        label: "长度",
        prop: "length",
        width: '120',
        align: "center",
      },
      {
        label: "需求数",
        align: "center",
        width: '120',
        prop: "momdesignnumber",
      },
      {
        label: "已排料数",
        slot: "momlayoutednumber",
        width: '120',
        align: "center",
      }, {
        label: "图号",
        prop: "momcomponentdrawingno",
        align: "center",
      },],
      Consumptiondata_columns: [{
        label: "尺寸(M)",
        prop: "momlength",
        align: "center",
      },
      {
        label: "支数",
        align: "center",
        prop: "momusednumber",
      },
      {
        label: "米数",
        prop: "mommeter",
        align: "center",
      },
      ],
      Consumptiondata: [],   //消耗记录数据
      // 拼法选择原材料弹窗数据表头
      selectListright_columns2: [
        {
          label: "尺寸(M)",
          prop: "momlength",
          align: "center",
        },
        {
          label: "支数",
          align: "center",
          prop: "momnumber",
        },
        {
          label: "米数",
          prop: "mommeter",
          align: "center",
        },
        {
          label: "材质",
          prop: "mommaterial",
          align: "center",
        },
        {
          label: "规格",
          prop: "momspecification",
          align: "center",
        },
        {
          label: "是否余料",
          slot: "momissurplus",
          align: "center",
        },
      ],
      // 原材料数据列表表头数据
      selectListright_columns: [
        {
          label: "尺寸(M)",
          prop: "momlength",
          width: "70",
          align: "center",
        },
        {
          label: "支数",
          align: "center",
          width: "60",
          prop: "momnumber",
        },
        {
          label: "米数",
          prop: "mommeter",
          width: "70",
          align: "center",
        },
        {
          label: "是否余料",
          slot: "momissurplus",
          align: "center",
        },
      ],
      // 添加原材料弹窗表头数据
      rawmaterialids_columns: [
        {
          label: "尺寸(M)",
          prop: "momlength",
          align: "center",
        },
        {
          label: "支数",
          align: "center",
          prop: "momnumber",
        },
        {
          label: "米数",
          prop: "mommeter",
          align: "center",
        },
        {
          label: "是否余料",
          slot: "momissurplus",
          align: "center",
        },
      ],
      // 合并下料弹窗列表表头数据
      selectdata_columns: [
        {
          label: "工号",
          prop: "momjobnumber",
          align: "center",
        },
        {
          label: "部件图号",
          align: "center",
          prop: "mompartdrawingno",
        },
        {
          label: "长度",
          prop: "momblankinglength",
          align: "center",
        },
        {
          label: "数量",
          prop: "momdesignnumber",
          align: "center",
        },
        {
          label: "合并长度",
          prop: "mommergelength",
          align: "center",
        },
      ],
      upperLength: [],   //上线数据
      lowerLength: [],   //下线数据
      Consumption_recordsshow: false,   //排料消耗记录弹窗
      // 切法保存的数据 
      Remaininglength: 0,     //剩余长度
      expectation: false,         //余料开关
      qiefa: {
        momblankinglength: 0,  //落料长度
        momdesignnumber: 0,    //当前下料量
        Partproportion: '',   //下料比例
        Partlength: '',       //下料数量
        Partlength2: '',
        currentnumber: 0,    //当前下料量
        bujian: [],
        bujian2: [],
        yuancailiao: {
          lengths: 0,
          numbers: 0,
          datalist: []
        },
        datalist: [
          {
            momcomponentdrawingno: [],
            arr: [],
            momblankinglength: 0,
            momdesignnumber: 0,
            Partproportion: '',
            Partlength: 0,
            currentnumber: 0
          },
          {
            momcomponentdrawingno: [],
            arr: [],
            momblankinglength: 0,
            momdesignnumber: 0,
            Partproportion: '',
            Partlength: 0,
            currentnumber: 0
          },
          {
            momcomponentdrawingno: [],
            arr: [],
            momblankinglength: 0,
            momdesignnumber: 0,
            Partproportion: '',
            Partlength: 0,
            currentnumber: 0
          },
          {
            momcomponentdrawingno: [],
            arr: [],
            momblankinglength: 0,
            momdesignnumber: 0,
            Partproportion: '',
            Partlength: 0,
            currentnumber: 0
          },]
      },
      // 拼法保存数据
      residuenum: 0,   //每一段的刀口余量输入值
      directionshow: true,   //定向选择框是否禁用
      pinRemaininglength: 0,   //剩余长度
      Blankinglength: '',     //下料长度
      direction: '',         //选择方向
      pinfa: {
        momblankinglength: 0,  //落料长度
        momdesignnumber: 0,    //当前下料量
        Partproportion: '',   //下料比例
        Partlength: '',       //下料数量
        currentnumber: 0,    //当前下料量
        bujian: [],
        bujian2: [],
        datalist: [
          {
            id: '',
            residuenum: 0,
            momblankinglength: 0,
            Cuttingform: '',   //下料形式
            direction: '',   //方向
            Referenceend: false,  //基准端
            Partproportion: '',
            Partlength: 0,
            currentnumber: 0,
            Partlength2: '',
            mommaterial: '',
            momspecification: ''
          },
          {
            id: '',
            residuenum: 0,
            momblankinglength: 0,
            Cuttingform: '',   //下料形式
            direction: '',   //方向
            Referenceend: false,  //基准端
            Partproportion: '',
            Partlength: 0,
            currentnumber: 0,
            Partlength2: '',
            mommaterial: '',
            momspecification: ''
          },
          {
            id: '',
            residuenum: 0,
            momblankinglength: 0,
            Cuttingform: '',   //下料形式
            direction: '',   //方向
            Referenceend: false,  //基准端
            Partproportion: '',
            Partlength: 0,
            currentnumber: 0,
            Partlength2: '',
            mommaterial: '',
            momspecification: ''
          },
          {
            id: '',
            residuenum: 0,
            momblankinglength: 0,
            Cuttingform: '',   //下料形式
            direction: '',   //方向
            Referenceend: false,  //基准端
            Partproportion: '',
            Partlength: 0,
            Partlength2: '',
            currentnumber: 0,
            mommaterial: '',
            momspecification: ''
          },]
      },
      MergeBlankingdata: [],    //合并下料弹窗数据
      MergeBlankingnumber: '',   //合并下料长度
      MergeBlankingshow: false,   //合并下料弹窗

      Incomingformvalue: '',   //来料形式
      pin_addrawmaterialshow: false,  //拼法添加原材料弹窗

      Undercovershow: false,   //套下添加弹窗
      Undercovershowids: [],   //套下选中数据

      addrawmaterialdata: [],//添加原材料弹窗数据
      addrawmaterialshow: false,  //添加原材料弹窗
      rawmaterialids: [],   //原材料数据选中
      materialsnumber: '',   //原材料数量

      partselectionshow: false,   //零件选择弹窗
      Partlength: '',    //零件长度
      Partproportion: '1',   //零件比例

      disabled: false,     //禁用按钮状态
      DischargeLogshow: false,   //排料日志弹窗
      DischargeLogdata: [],   //排料日志弹窗数据

      CuttingmethodData: [],   //切法数据
      SpellingData: [],   //拼法数据
      tabbardata: ['切法', '拼法'],
      tabbardataindex: 0,
      selectListleft: [],   //左侧列表数据
      selectListright: [],   //右侧数据

      modal_type: "", //切法 2拼法
      modal_index: "", //切法 拼法选中下标
      mommaterial: '',
      momdiameter: '',
      formInline: {
        isBend: "0",   //是否弯管
        momcomponentdrawingno: '',    //零件图号
        mompartdrawingno: '',  //部件图号
        upperLength: '',    //长度上线
        lowerLength: '',   //长度下限
        partplanid: '',   //部件计划id
        mommaterial: '',    //材质 
        momdiameter: '',  //直径
        momwallthickness: ''  //壁厚
      },
      ids: [], //表格选中的id数组
      idslist: [],   //表格选中的数据
      selectList: [],   //导出表格数据
      loading: false, //loading
      isPagination: {
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      isPagination2: {
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      isPagination3: {
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },
      isPagination4: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
      selectdata: [],    //零件数据选中 
      Discharge_format: {},    //切法明细动态数据
      Spelling_format: {},      //拼法明细动态数据
      Undercovershowidsnumber: 0,   //套下弹窗记录已选数量汇总
      Materialdata: [],    //材质规格选择数据
      Materialdataid: '',    //选择后的材质规格数据id
      selectdatalist: [],   //排料管理传参过来的数组
      Blademargintype: true,  //刀口余量是否是小数点
      biliPartproportion: 0,   //提交的刀口余量
    };
  },
  created() {
    // 获取缓存里的数据 进行请求接口
    if (window.localStorage.getItem('data')) {
      let datalist = JSON.parse(window.localStorage.getItem('data'))
      this.selectdatalist = datalist
      let [mommaterial, momdiameter, momwallthickness] = [[], [], []]
      this.selectdatalist.forEach(item => {
        if (item.mommaterial) { mommaterial.push(item.mommaterial) }
        if (item.momdiameter) { momdiameter.push(item.momdiameter) }
        if (item.momwallthickness) { momwallthickness.push(item.momwallthickness) }
      })
      this.formInline.partplanid = datalist[0].ids
      this.formInline.mompartdrawingno = datalist[0].partdrawingno
      this.formInline.mommaterial = mommaterial.join(',')
      this.formInline.momdiameter = momdiameter.join(',')
      this.formInline.momwallthickness = momwallthickness.join(',')
    }
    this.$Loading.service();
    this.get_select_Data();  //获取零件信息
    this.get_rawmaterial_Data();   //原材料数据
    this.get_queryDischargeResultList_Data();   //获取切法明细
    this.get_Spelling_Details();     //获取拼法明细数据
  },
  mounted() {

  },
  methods: {
    // 删除切法原材料
    del_rawmaterial() {
      this.qiefa.yuancailiao.lengths = 0,
        this.qiefa.yuancailiao.numbers = 0,
        this.qiefa.momdesignnumber = 0
      this.qiefa.yuancailiao.datalist = []
      this.qiefa.datalist.forEach(item => { item.momdesignnumber = 0 })
      this.Calculated_number()
    },
    // 判断当前下料量不能大于落料数量
    get_quantity() {
      let show = true
      let Partproportion_number = Number(this.Partproportion) * Number(this.qiefa.yuancailiao.numbers)
      if (Partproportion_number > this.Partlength) {
        show = false
        this.$notify({ title: '温馨提示', message: '比例*数量(' + this.Partproportion + 'x' + this.qiefa.yuancailiao.numbers + '=' + (this.Partproportion * this.qiefa.yuancailiao.numbers) + ')不能大于落料数量' + this.Partlength, type: 'warning' });
      }
      return show
    },
    // 添加原料弹窗确定按钮
    rawmaterial_save() {
      if (!this.Partproportion) {
        this.$message({ title: '温馨提示', message: '请输入比例!', type: 'warning' }); return
      } else if (!r.test(this.Partproportion)) {
        this.$message({ title: '温馨提示', message: '比例请输入正整数！', type: 'warning' }); return
      } else if (!this.rawmateriallength) {
        this.$message({ title: '温馨提示', message: '请输入长度!', type: 'warning' }); return
      } else if (!r.test(this.rawmateriallength)) {
        this.$message({ title: '温馨提示', message: '长度请输入正整数！', type: 'warning' }); return
      } else if (!this.Partlength) {
        this.$message({ title: '温馨提示', message: '请输入数量!', type: 'warning' }); return
      } else if (!r.test(this.Partlength)) {
        this.$message({ title: '温馨提示', message: '数量请输入正整数！', type: 'warning' }); return
      } else {
        if (this.get_quantity() == false) {
          return false
        }
        if (this.rawmaterial_title == '添加原料') {
          this.qiefa.momblankinglength = this.rawmateriallength
          this.qiefa.Partlength = this.Partlength,
            this.qiefa.Partproportion = this.Partproportion
          this.qiefa.momdesignnumber = 0,    //当前下料量
            this.qiefa.currentnumber = 0,    //当前下料量
            this.qiefa.bujian = [],
            this.qiefa.bujian2 = []
        } else {
          this.qiefa.datalist.forEach((item, index) => {
            if (this.modal_type - 1 == index) {
              item.momblankinglength = this.rawmateriallength
              item.Partlength = this.Partlength,
                item.Partproportion = this.Partproportion,
                item.momdesignnumber = 0,    //当前下料量
                item.currentnumber = 0,    //当前下料量
                item.bujian = [],
                item.bujian2 = [],
                item.momcomponentdrawingno = [],
                item.arr = []
            }
          })
        }
        this.Calculated_number()
        this.rawmaterial_close()
      }

    },
    //  添加原料弹窗关闭事件
    rawmaterial_close() {
      this.Partlength = '',
        this.rawmateriallength = ''
      this.Partproportion = 1
      this.rawmaterial_show = false
      this.rawmaterial_title = ''
    },
    //  添加原料按钮
    tianjiayuanliao(e) {
      if (e == 0) {
        this.rawmaterial_title = '添加原料'
      } else {
        this.modal_type = e
        this.rawmaterial_title = '套下' + e + '添加原料'
      }
      this.rawmaterial_show = true
    },

    // 切法明细多选
    handleSelectionChangeqie(e) {
      return
      console.log(e)
      this.qiefadata = e
    },
    // 切法明细选中当前
    handleRowClickqie(row, column, event) {
      return
      this.$refs.CuttingmethodData.toggleRowSelection(row);
    },
    // 拼法明细多选
    handleSelectionChangepin(e) {
      return
      this.pinfadata = e
    },
    // 拼法明细选中当前
    handleRowClickpin(row, column, event) {
      return
      this.$refs.pinCuttingmethodData.toggleRowSelection(row);
    },
    // 切法是否余料开关
    // 开启：剩余长度 = 原料长度-零件长度-刀口余量（总下料比例-1）-刀口余量
    // 关闭：剩余长度 = 原料长度-零件长度-刀口余量（总下料比例-1）
    // biliPartproportion  刀口余量（总下料比例-1）Blademargin 刀口余量
    switchclick(e) {
      if (e == true) {
        let Remaininglength = this.Remaininglength
        this.biliPartproportion = Number(this.biliPartproportion) + Number(this.Blademargin)
        this.Remaininglength = Remaininglength - this.Blademargin
      } else {
        this.biliPartproportion = Number(this.biliPartproportion) - Number(this.Blademargin)
        this.Remaininglength = Number(this.Remaininglength) + Number(this.Blademargin)
      }
    },
    // 刀口余量输入监听
    handleInputChange(e) {
      this.Calculated_number()
    },
    // 获取排料消耗记录数据
    get_Consumptiondata() {
      this.loading = true
      let data = {
        partplanid: this.formInline.partplanid,
        limitlength: this.isPagination3.pageSize,
        startpage: this.isPagination3.pageNumber,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryConsumptionRecords", data).then((res) => {
        this.loading = false
        if (res.status == 200) {
          let utilizationRate = res.utilizationRate * 100
          this.Consumptiondata = res.data,
            this.momquota2 = res.momquota2,  //材料汇总
            this.utilizationRate = utilizationRate.toFixed(2), //利用率
            this.usedMeter = res.usedMeter   //已使用汇总
          this.isPagination3.total = res.count
        } else {
          this.isPagination3.total = 0
          this.Consumptiondata = [],
            this.momquota2 = 0,  //材料汇总
            this.utilizationRate = 0, //利用率
            this.usedMeter = 0   //已使用汇总
          this.$message.error({ title: '错误', message: res.info || '系统错误,请联系管理员!' });
        }
      });
    },
    // 排料消耗记录弹窗确定  取消按钮
    Consumption_recordsshow_close() {
      this.Consumption_recordsshow = false
      this.statistics_recordsshow = false

    },
    // 判断上下左右
    determine() {
      let show = false
      let datalistindex = []
      let datalist = this.pinfa.datalist
      this.pinfa.datalist.forEach((item, index) => {
        if (item.id != '') {
          datalistindex.push(index)
        }
      })
      if (datalistindex.length > 1) {
        this.directionshow = false
      } else {
        this.directionshow = true
        this.direction = ''
        this.pinfa.datalist.forEach(item => { item.direction = '' })
      }
      if (datalistindex.length == 2) {
        if (datalist[0].id != '' && datalist[1].id != '') {
          show = true
        } else {
          show = false
        }
      }
      if (datalistindex.length == 3) {
        if (datalist[0].id != '' && datalist[1].id != '' && datalist[2].id != '') {
          show = true
        } else {
          show = false
        }
      }
      if (datalistindex.length == 4) {
        if (datalist[0].id != '' && datalist[1].id != '' && datalist[2].id != '' && datalist[3].id != '') {
          show = true
        } else {
          show = false
        }
      }
      return show
    },
    // 选择方向111  192N1121MX   
    directionclick(e) {
      let [top1, top2] = ['', '']
      if (e == 1) {
        top1 = '上'
        top2 = '下'
      }
      if (e == 2) {
        top1 = '下'
        top2 = '上'
      }
      if (e == 3) {
        top1 = '左'
        top2 = '右'
      }
      if (e == 4) {
        top1 = '右'
        top2 = '左'
      }
      if (this.determine() == true) {
        let datalistindex = []
        let datalist = this.pinfa.datalist
        datalist.forEach((item, index) => {
          if (item.id != '') {
            datalistindex.push(index)
          }
        })
        if (datalistindex.length == 2) {
          this.pinfa.datalist[0].direction = top1
          this.pinfa.datalist[1].direction = top2
        } else if (datalistindex.length == 3) {
          this.pinfa.datalist[0].direction = top1
          this.pinfa.datalist[1].direction = ''
          this.pinfa.datalist[2].direction = top2
        } else {
          this.pinfa.datalist[0].direction = top1
          this.pinfa.datalist[1].direction = ''
          this.pinfa.datalist[2].direction = ''
          this.pinfa.datalist[3].direction = top2
        }
      } else {
        this.direction = ''
        this.$message({ title: '温馨提示', message: '请按顺序添加数据后再选择定向', type: 'warning' }); return
      }
    },
    //底部提交按钮 0返回上一页 1提交审核 2排料消耗记录 3排料作废 4统计
    submit_click(e) {
      if (e == 0) {
        window.localStorage.removeItem('data')
        this.$router.go(-1)
      } else if (e == 1) {
        if (this.selectListleft.length > 0) {
          this.$message.error({ message: '还未完成排料，无法提交审核' }); return
        } else {
          this.$confirm('确定要提交审核吗?', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
          }).then(() => {
            this.$Loading.service();
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/updateApproveStatus", {
              partplanid: this.formInline.partplanid,
              mommaterial: this.formInline.mommaterial,
              momdiameter: this.formInline.momdiameter,
              momwallthickness: this.formInline.momwallthickness,
            }).then((res) => {
              let loadingInstance = this.$Loading.service();
              this.$nextTick(() => { loadingInstance.close(); });
              if (res.status == 200) {
                this.$message.success({ title: '成功', message: '提交审核成功！' });
                setTimeout(() => {
                  window.localStorage.removeItem('data')
                  this.$router.go(-1)
                }, 500);
              } else {
                this.$message.error({ title: '错误', message: res.info || '系统错误,请联系管理员!' });
              }
            });
          }).catch(() => { });
        }
      } else if (e == 2) {
        this.isPagination3.pageNumber = 1
        this.get_Consumptiondata()
        this.Consumption_recordsshow = true
      } else if (e == 3) {
        if (this.CuttingmethodData.length == 0 && this.SpellingData.length == 0) {
          this.$message({ message: '暂无可作废数据！', type: 'error' }); return
        }
        // 全部没选
        if (this.pinfadata.length == 0 && this.qiefadata.length == 0) {
          this.$confirm('此操作会清空所有切法拼法已经排料的数据，确定吗?', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
          }).then(() => {
            this.get_cancel();   //作废方法
          }).catch(() => { });
          return
        }
        if (this.tabbardataindex == 0) {
          // 作废切法
          if (this.qiefadata.length == 0 && this.pinfadata.length > 0) {
            this.$confirm('此操作会清空所有切法拼法已经排料的数据，确定吗?', '提示', {
              confirmButtonText: '确定',
              cancelButtonText: '取消',
              type: 'warning'
            }).then(() => {
              this.get_cancel();   //作废方法
            }).catch(() => { });
            return
          } else {
            this.$confirm('确定作废已选中的切法排料明细数据吗?', '提示', {
              confirmButtonText: '确定',
              cancelButtonText: '取消',
              type: 'warning'
            }).then(() => {
              let ids = []
              this.qiefadata.forEach(item => {
                ids.push(item.id)
              })
              let data = {
                partplanid: this.formInline.partplanid,
                id: ids.join(","),
                url: '/api/dgmompt/dgmomgl/v1.0/Material/deleteCuttingDischargeRecodes'
              }
              this.get_cancel_data(data)
            }).catch(() => { });
          }
        } else {
          // 作废拼法
          if (this.pinfadata.length == 0 && this.qiefadata.length > 0) {
            this.$confirm('此操作会清空所有切法拼法已经排料的数据，确定吗?', '提示', {
              confirmButtonText: '确定',
              cancelButtonText: '取消',
              type: 'warning'
            }).then(() => {
              this.get_cancel();   //作废方法
            }).catch(() => { });
            return
          } else {
            this.$confirm('确定作废已选中的拼法排料明细数据吗?', '提示', {
              confirmButtonText: '确定',
              cancelButtonText: '取消',
              type: 'warning'
            }).then(() => {
              let ids = []
              this.pinfadata.forEach(item => {
                ids.push(item.id)
              })
              let data = {
                partplanid: this.formInline.partplanid,
                id: ids.join(","),
                url: '/api/dgmompt/dgmomgl/v1.0/Material/deleteSpellingDischargeRecodes'
              }
              this.get_cancel_data(data)
            }).catch(() => { });
          }
        }
      } else if (e == 4) {
        // 统计
        this.statistics_recordsshow = true
        this.get_statistics()
      } else {
        this.$confirm('是否确认撤回前一次排料操作?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.get_withdraw()
        }).catch(() => { });
      }

    },
    // 根据选中作废
    get_cancel_data(e) {
      this.$Loading.service();
      this.$http.post(e.url, {
        partplanid: e.partplanid,
        id: e.id
      }).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.$message.success({ title: '成功', message: '作废成功！' });
          if (this.tabbardataindex == 0) {
            this.qiefadata = []
            this.get_queryDischargeResultList_Data();   //获取切法明细
          } else {
            this.pinfadata = []
            this.get_Spelling_Details();     //获取拼法明细数据
          }
        } else {
          this.$message.error({ title: '错误', message: res.info || '系统错误,请联系管理员!' });
        }
      });
    },
    // 全部作废
    get_cancel() {
      this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/deleteDischargeRecodes", {
        partplanid: this.formInline.partplanid
      }).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => {
          loadingInstance.close();
        });
        if (res.status == 200) {
          this.$message.success({ title: '成功', message: '作废成功！' });
          this.isPagination.pageNumber = 1
          this.isPagination2.pageNumber = 1
          this.isPagination3.pageNumber = 1
          this.get_empty_data()
          this.get_select_Data();  //获取零件信息
          this.get_rawmaterial_Data();   //原材料数据
          this.get_queryDischargeResultList_Data();   //获取切法明细
          this.get_Spelling_Details();     //获取拼法明细数据
        } else {
          this.$message.error({ title: '错误', message: res.info || '系统错误,请联系管理员!' });
        }
      });
    },
    // 撤回
    get_withdraw() {
      this.$Loading.service();
      let data = {
        partplanid: this.formInline.partplanid,
        mommaterial: this.formInline.mommaterial,
        momdiameter: this.formInline.momdiameter,
        momwallthickness: this.formInline.momwallthickness,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/updateWithdrawalStatus", data).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close() });
        if (res.status == 200) {
          this.$message.success({ title: '成功', message: '撤回成功！' });
          this.isPagination.pageNumber = 1
          this.isPagination2.pageNumber = 1
          this.isPagination3.pageNumber = 1
          this.get_empty_data()
          this.get_select_Data();  //获取零件信息
          this.get_rawmaterial_Data();   //原材料数据
          this.get_queryDischargeResultList_Data();   //获取切法明细
          this.get_Spelling_Details();     //获取拼法明细数据
        } else {
          this.$message.error({ title: '错误', message: res.info || '系统错误,请联系管理员!' });
        }
      });
    },
    // 清空数据方法
    get_empty_data() {
      this.qiefa.momblankinglength = 0,
        this.qiefa.momdesignnumber = 0,
        this.qiefa.Partproportion = '',
        this.qiefa.Partlength = '',
        this.qiefa.currentnumber = 0,
        this.qiefa.bujian = [],
        this.qiefa.bujian2 = []
      this.qiefa.yuancailiao.lengths = 0,
        this.qiefa.yuancailiao.numbers = 0,
        this.qiefa.yuancailiao.datalist = []
      this.qiefa.datalist.forEach(item => {
        item.momcomponentdrawingno = []
        item.arr = []
        item.momblankinglength = 0
        item.momdesignnumber = 0
        item.Partproportion = ''
        item.Partlength = 0
        item.currentnumber = 0
      })

      // 拼法
      this.pinfa.momblankinglength = 0,
        this.pinfa.momdesignnumber = 0,
        this.pinfa.Partproportion = '',
        this.pinfa.Partlength = '',
        this.pinfa.currentnumber = 0,
        this.pinfa.bujian = [],
        this.pinfa.bujian2 = [],
        this.pinfa.datalist.forEach(item => {
          item.id = ''
          item.Cuttingform = ''
          item.direction = ''
          item.residuenum = 0
          item.Referenceend = false
          item.momblankinglength = 0
          item.Partproportion = ''
          item.Partlength = 0
          item.Partlength2 = ''
          item.mommaterial = ''
          item.currentnumber = 0
          item.momspecification = ''
        })

    },
    // 排料日志导出word文档
    exportToWord() {
      if (this.CuttingmethodData.length == 0 && this.SpellingData.length == 0) {
        this.$message({ message: '暂无可导出的数据！', type: 'error' }); return
      }
      const htmlContent = document.getElementById('export-content').innerHTML;
      let content = `<!DOCTYPE html><html>
            <head>
                <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
                <style>
                </style>
            </head>
            <body>
                ${htmlContent}
            </body>
            </html>`;
      let converted = htmlDocx.asBlob(content);
      FileSaver.saveAs(converted, '排料日志.docx');
      this.DischargeLogshow = false
      this.$notify({ title: '成功', message: '文档导出成功，正在下载!', type: 'success' });
    },
    // 计算已下数量 e没值切法  有值拼法
    Calculated_number(e) {
      if (e) {
        //  计算当前下料量 =拼接的其中一个的数量

        this.pinfa.momdesignnumber = this.pinfa.datalist[0].Partlength
        // 计算剩余长度
        let pinRemaininglength = 0
        this.pinfa.datalist.forEach(item => {
          if (item.momblankinglength > 0) {
            pinRemaininglength += Number(item.momblankinglength)
          }
        })
        this.pinRemaininglength = Number(pinRemaininglength) - Number(this.pinfa.momblankinglength)
        this.pinRemaininglength.toFixed(2)
        return
      }
      // 计算已选择图号  
      // 剩余长度 = 原材料长度-已选图号落料长度*下料比例-
      // 套下1长度*下料比例-套下2长度*下料比例-套下3长度*下料比例-套下4长度*下料比例
      if (this.qiefa.yuancailiao.numbers > 0 && this.qiefa.momblankinglength > 0) {
        this.qiefa.momdesignnumber = (this.qiefa.Partproportion * this.qiefa.yuancailiao.numbers)
        let momblankinglengthlist = []
        let biliPartproportion = 0
        this.qiefa.datalist.forEach(item => {
          biliPartproportion += Number(item.Partproportion)
          momblankinglengthlist.push(item.momblankinglength * item.Partproportion)
        })
        // biliPartproportion=Number(biliPartproportion)+Number(this.qiefa.Partproportion)
        let Remaininglengths = this.qiefa.yuancailiao.lengths - (this.qiefa.momblankinglength * this.qiefa.Partproportion)
        let numbera = 0
        momblankinglengthlist.forEach(item => {
          numbera += Number(item)
        })
        this.Remaininglength = Remaininglengths - numbera;
        // let chcangdu=this.Remaininglength
        this.Remaininglength.toFixed(2)

        // 原材料长度减去已选图号以及套下1-4的长度减去（切割数量的段数-1）乘以刀口余量=剩余长度
        let momblankinglength = 0
        let momblankinglengthindex = []
        this.qiefa.datalist.forEach(item => {
          if (item.momblankinglength > 0) {
            momblankinglengthindex.push(item.momblankinglength)
            momblankinglength += Number(item.momblankinglength)
          }
        })
        // 切割的段数
        // let momblankinglengthindex_num=momblankinglengthindex.length+1
        // 每一段的长度汇总  Partproportion：下料比例
        let [num1, num2, num3] = [0, 0, 0]
        biliPartproportion = Number(biliPartproportion) + Number(this.qiefa.Partproportion) - 1
        num1 = Number(this.qiefa.yuancailiao.lengths) - Number(this.qiefa.momblankinglength) * Number(this.qiefa.Partproportion)
        this.qiefa.datalist.forEach(item => {
          num1 = Number(num1) - Number(item.momblankinglength) * Number(item.Partproportion)
        })
        if (this.expectation == true && this.qiefa.datalist[0].momblankinglength > 0) {
          num3 = biliPartproportion * this.Blademargin
          num3 = num3 + Number(this.Blademargin)
        } else {

          if (biliPartproportion <= 0 && this.expectation == true) {
            biliPartproportion = this.qiefa.Partproportion
          }
          num3 = biliPartproportion * this.Blademargin
        }
        let Remaininglength = num1 - num3
        this.Remaininglength = Remaininglength.toFixed(2)
        this.biliPartproportion = Number(biliPartproportion) * Number(this.Blademargin)
      }
      this.qiefa.datalist.forEach(item => {
        if (this.qiefa.yuancailiao.numbers > 0 && item.Partlength > 0) {
          item.momdesignnumber = (item.Partproportion * this.qiefa.yuancailiao.numbers)
        }
      })
    },
    // 零件列表记录选中
    getRowKeys(row) { return row.id; },
    // 套下列表记录选中
    UndercovershowgetRowKeys(row) { return row.id; },
    //  获取选中零件数据的长度最大值
    getMaxValue(arr) {
      let maxValue = arr[0]; // 假设数组的第一个元素为最大值
      for (let i = 1; i < arr.length; i++) {
        if (arr[i] > maxValue) {
          maxValue = arr[i];
        }
      }
      return maxValue;
    },
    // 合并下料弹窗  确认
    MergeBlankingshow_save() {
      let [momblankinglength, data] = [[], []]
      this.selectdata.forEach(item => {
        momblankinglength.push(item.momblankinglength)
        data.push({ id: item.id, mommergelength: this.Partlength })
      })
      let max = this.getMaxValue(momblankinglength)
      if (this.Partlength == '') {
        this.$notify({ title: '温馨提示', message: '请输入合并长度!', type: 'warning' }); return
      }
      // else if(this.Partlength>max){
      //   this.$notify({ title: '温馨提示',message: '输入的合并长度，不能大于'+max,type: 'warning'});return
      // }
      else if (this.Partlength < 1) {
        this.$notify({ title: '温馨提示', message: '输入的合并长度，不能小于1', type: 'warning' }); return
      } else {
        this.disabled = true
        this.$Loading.service();
        this.$http.post(`/api/dgmompt/dgmomgl/v1.0/Material/updateMommergelength`, data).then((res) => {
          this.disabled = false
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            this.Partlength = ''
            this.MergeBlankingshow = false
            this.$notify.success({ title: '成功', message: `操作成功！` });
            this.$refs.selectListleft.clearSelection();
            this.get_select_Data()
          } else {
            this.$notify.error({ title: '错误', message: res.info });
          }
        });
      }
    },
    // 判断零件数据是否可以选择  是否是相同的数量
    get_count(arr) {
      let bool = false;
      if (arr && arr.length === 1) {
        bool = true;
        return bool;
      }
      const arrLength1 = arr.map(item => item.momblankinglength)
      const arrLength2 = new Set(arr.map(item => item.mommergelength))
      const arr2 = new Set(arrLength1);
      arr.forEach((item, index) => {
        let arr3 = []
        arr.forEach((itemtwo, indextwo) => {
          if (index != indextwo) arr3.push(itemtwo.momblankinglength)
        })
        if (arr3.includes(item.mommergelength)) {
          bool = true;
        } else {
          if (arr2.size === 1) {
            bool = true;
          } else {
            bool = arrLength2.size === 1 ? true : false;
            return false;
          }
        }
      })
      return bool;
    },
    // 判断零件图号是否一致
    get_count2(arr) {
      if (arr.length <= 1) {
        return true
      }
      let momcomponentdrawingno = arr[0].momcomponentdrawingno
      for (let i = 0; i < arr.length; i++) {
        if (momcomponentdrawingno != arr[i].momcomponentdrawingno) {
          return false
        }
      }
      return true
    },
    // 添加  合并下料
    MergeBlanking(e) {
      if (this.selectdata.length == 0) {
        this.$message({ title: '温馨提示', message: '请选择需要添加的数据!', type: 'warning' }); return
      }
      this.Partproportion = 1
      let arrlist = []
      this.selectdata.forEach((item, index) => {
        let obj = {
          mommergelength: item.mommergelength || index,
          momblankinglength: item.momblankinglength
        }
        arrlist.push(obj)
      })
      if (e == 1) {
        const test = this.get_count(arrlist)
        if (test === false) {
          this.$message({ title: '温馨提示', message: '已选中的数据长度不相等,请重新选择!', type: 'warning' }); return
        }
        // 0 添加切法  1添加拼法
        if (this.tabbardataindex == 0) {
          let countnumber = 0
          let Partlength = 0
          let Partlength2 = 0
          this.selectdata.forEach(item => {
            item.momdesignnumber = item.momdesignnumber - item.momlayoutednumber
            countnumber += Number(item.momdesignnumber)
            this.qiefa.bujian.forEach(items => {
              if (item.id == items.id) {
                Partlength += Number(items.Partlength)
              }
            })
          })
          this.qiefa.datalist.forEach(items => {
            this.selectdata.forEach(item => {
              items.momcomponentdrawingno.forEach(item1 => {
                if (item.id == item1.id) {
                  Partlength2 += Number(item1.Partlength)
                }
              })
            })
          })

          this.partcount = countnumber - Partlength - Partlength2
          this.partselectionshow = true

        } else {
          let tests = this.get_count(this.selectdata)
          if (tests === false) {
            this.$message({ title: '温馨提示', message: '已选中的数据长度不相等,请重新选择!', type: 'warning' }); return
          } else {
            let countnumber = 0
            this.selectdata.forEach((item, index) => {
              item.momdesignnumber = item.momdesignnumber - item.momlayoutednumber
              countnumber += Number(item.momdesignnumber)
            })
            this.partcount = countnumber
            this.partselectionshow = true
          }
        }
      } else {
        if (this.selectdata.length < 2) {
          this.$message({ title: '温馨提示', message: '请至少选择两条数据进行合并!', type: 'warning' }); return
        } else {
          for (let index = 0; index < this.selectdata.length; index++) {
            if (this.selectdata[index].momlayoutednumber > 0) {
              this.$message({ title: '温馨提示', message: '已选择的数据中包含已排数量大于0，请重新选择!', type: 'warning' }); return
            }
          }
          this.MergeBlankingshow = true
        }
      }

    },
    // 处理数据 动态表格 1切法  2拼法
    formatdata(e) {
      if (e == 1) {
        let obj = this.Discharge_format;
        this.CuttingmethodData = this.CuttingmethodData.map((item, i, arr) => {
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
      } else {
        let obj = this.Spelling_format;
        this.SpellingData = this.SpellingData.map((item, i, arr) => {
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
      }
    },
    // 下料切方法
    postCutting() {
      // 已选图号数据
      let [arr1, arr2, arr3, arr4, bujianids, momcomponentdrawingnoids] = [[], [], [], [], [], []];
      let [tuarr1, tuarr2, tuarr3, tuarr4] = [[], [], [], []];
      let yuancailiao = this.qiefa.yuancailiao.datalist  //定义接收原材料数据
      this.qiefa.bujian.forEach(item => { bujianids.push(item.id), momcomponentdrawingnoids.push(item.name) })
      // 套下数据
      this.qiefa.datalist.forEach((item, index) => {
        item.momcomponentdrawingno.forEach(item2 => {
          if (index == 0) {
            arr1.push(item2.id)
            tuarr1.push(item2.name)
          }
          if (index == 1) {
            arr2.push(item2.id)
            tuarr2.push(item2.name)
          }
          if (index == 2) {
            arr3.push(item2.id)
            tuarr3.push(item2.name)
          }
          if (index == 3) {
            arr4.push(item2.id)
            tuarr4.push(item2.name)
          }
        })
      })
      let data = {
        // 已选图号
        blankingCut: {
          blIds: bujianids.join(","),
          momcomponentdrawingno: momcomponentdrawingnoids.join(","),
          momblankinglength: this.qiefa.momblankinglength,
          blankingratio: this.qiefa.Partproportion,
          momdesignnumber: this.qiefa.momdesignnumber,
        },
        blankingCut1: {
          blIds: arr1.join(","),
          momcomponentdrawingno: tuarr1.join(","),
          momblankinglength: this.qiefa.datalist[0].momblankinglength,
          blankingratio: this.qiefa.datalist[0].Partproportion,
          momdesignnumber: this.qiefa.datalist[0].momdesignnumber
        },
        blankingCut2: {
          blIds: arr2.join(","),
          momcomponentdrawingno: tuarr2.join(","),
          momblankinglength: this.qiefa.datalist[1].momblankinglength,
          blankingratio: this.qiefa.datalist[1].Partproportion,
          momdesignnumber: this.qiefa.datalist[1].momdesignnumber
        },
        blankingCut3: {
          blIds: arr3.join(","),
          momcomponentdrawingno: tuarr3.join(","),
          momblankinglength: this.qiefa.datalist[2].momblankinglength,
          blankingratio: this.qiefa.datalist[2].Partproportion,
          momdesignnumber: this.qiefa.datalist[2].momdesignnumber
        },
        blankingCut4: {
          blIds: arr4.join(","),
          momcomponentdrawingno: tuarr4.join(","),
          momblankinglength: this.qiefa.datalist[3].momblankinglength,
          blankingratio: this.qiefa.datalist[3].Partproportion,
          momdesignnumber: this.qiefa.datalist[3].momdesignnumber
        },
        // 原材料数据
        rawMaterial: {
          rawMaterialIds: yuancailiao[0].id,
          momlength: yuancailiao[0].lengths,
          momnumber: yuancailiao[0].numbers
        },
        // 主列表数据
        partplanids: this.formInline.partplanid,  //部件id多个
        mommaterial: this.formInline.mommaterial,  //材质
        momdiameter: this.formInline.momdiameter,  //直径
        momwallthickness: this.formInline.momwallthickness, //壁厚
        momstocklength: this.Remaininglength || 0,   //剩余长度
        momissurplus: this.expectation == true ? 1 : 0,    //是否余料
        momblademargin: this.biliPartproportion   //刀口余量
      }
      this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/executeBlankingCut", data).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => {
          loadingInstance.close();
        });
        if (res.status == 200) {
          this.delformInline()
          this.get_queryDischargeResultList_Data()
          this.get_rawmaterial_Data();
          this.get_select_Data()
          // 使用数量（落料数量）-原料使用数量。如果数量=0，则对应区域的数据清空
          this.biliPartproportion = 0
          this.qiefa.Partlength = Number(this.qiefa.Partlength) - Number(this.qiefa.yuancailiao.numbers)
          this.qiefa.currentnumber = Number(this.qiefa.currentnumber) + Number(this.qiefa.momdesignnumber)
          if (this.qiefa.Partlength == 0) {
            this.qiefa.bujian = []
            this.qiefa.bujian2 = []
            this.qiefa.momblankinglength = 0
            this.qiefa.Partlength = 0
            this.qiefa.momdesignnumber = 0
            this.qiefa.currentnumber = 0
            this.qiefa.Partproportion = ''
          }
          let arrlist = this.qiefa.datalist
          arrlist.forEach(item => {
            item.Partlength = item.Partlength > 0 ? Number(item.Partlength) - Number(this.qiefa.yuancailiao.numbers) : 0
            item.currentnumber = item.currentnumber > 0 ? Number(item.currentnumber) + Number(item.momdesignnumber) : 0
            if (item.Partlength <= this.qiefa.yuancailiao.numbers) {
              item.momcomponentdrawingno = [],
                item.arr = [],
                item.momblankinglength = 0,
                item.momdesignnumber = 0,
                item.Partproportion = '',
                item.Partlength = 0,
                item.currentnumber = 0
            }
          })
          this.qiefa.datalist = arrlist
          this.Remaininglength = 0
          // 清空原材料数据   
          this.qiefa.yuancailiao.lengths = 0
          this.qiefa.yuancailiao.numbers = 0
          this.qiefa.yuancailiao.datalist = []
          this.expectation = false
          this.$message.success({ title: '成功', message: res.info });
        } else {
          this.$message.error({ title: '错误', message: res.info });
        }
      });
    },
    delformInline(){
      this.isPagination.pageNumber=1
      this.formInline.isBend="0"
      this.formInline.momcomponentdrawingno=""
      // this.formInline.mompartdrawingno=""
      this.formInline.upperLength=""
      this.formInline.lowerLength=""
      // this.formInline.partplanid=""
      // this.formInline.momdiameter=""
      // this.formInline.momwallthickness=""
  
    },
    // 下料拼方法
    Cuttingsplicing() {
      // 已选图号数据
      let [bujianids, momcomponentdrawingnoids, momjobnumber, mompartdrawingno] = [[], [], [], []];
      this.pinfa.bujian.forEach(item => {
        bujianids.push(item.id),
          momcomponentdrawingnoids.push(item.name),
          momjobnumber.push(item.momjobnumber),
          mompartdrawingno.push(item.mompartdrawingno)
      })
      // // 套下数据
      let arrlist = []
      let numbers = [];
      this.pinfa.datalist.forEach((item, index) => {
        arrlist.push(item)
        if (item.Partlength2) {
          numbers.push(Number(item.Partlength2))
        }
      })
      const minValue = Math.min(...numbers);
      let data = {
        blankingCut: {
          blIds: bujianids.join(","),
          momcomponentdrawingno: momcomponentdrawingnoids.join(","),
          momblankinglength: this.pinfa.momblankinglength,
          mompartorderplanid: this.pinfa.bujian[0].mompartorderplanid,
          momdesignnumber: this.pinfa.momdesignnumber,
          momjobnumber: momjobnumber.join(","),    //工号
          mompartdrawingno: mompartdrawingno.join(",")  //零件图号
        },
        rawMaterial1: {
          momblademargin: arrlist[0].residuenum,
          rawMaterialIds: arrlist[0].id,
          momisstandardend: arrlist[0].Referenceend == true ? 1 : 0,//是否基准段（0：否，1：是）
          momnumber: arrlist[0].Partlength2,
          momlength: arrlist[0].momblankinglength,
          momorientation: arrlist[0].direction,
          blankingratio: arrlist[0].Partproportion,
        },
        rawMaterial2: {
          momblademargin: arrlist[1].residuenum,
          rawMaterialIds: arrlist[1].id,
          momisstandardend: arrlist[1].Referenceend == true ? 1 : 0,//是否基准段（0：否，1：是）
          momnumber: arrlist[1].Partlength2,
          momlength: arrlist[1].momblankinglength,
          momorientation: arrlist[1].direction,
          blankingratio: arrlist[1].Partproportion,
        },
        rawMaterial3: {
          momblademargin: arrlist[2].residuenum,
          rawMaterialIds: arrlist[2].id,
          momisstandardend: arrlist[2].Referenceend == true ? 1 : 0,//是否基准段（0：否，1：是）
          momnumber: arrlist[2].Partlength2,
          momlength: arrlist[2].momblankinglength,
          momorientation: arrlist[2].direction,
          blankingratio: arrlist[2].Partproportion,

        },
        rawMaterial4: {
          momblademargin: arrlist[3].residuenum,
          rawMaterialIds: arrlist[3].id,
          momisstandardend: arrlist[3].Referenceend == true ? 1 : 0,//是否基准段（0：否，1：是）
          momnumber: arrlist[3].Partlength2,
          momlength: arrlist[3].momblankinglength,
          momorientation: arrlist[3].direction,
          blankingratio: arrlist[3].Partproportion,
        },
      }
      this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/executeBlankingSpell", data).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => {
          loadingInstance.close();
        });
        if (res.status == 200) {
          this.delformInline()
          this.get_Spelling_Details()
          this.get_rawmaterial_Data();
          this.get_select_Data()
          // 1(落料数量-当前下料量)=0 就清空已选图号的数据
          // 2已下数量=(已下数量+当前下料量)
          // 3四个原材料选的拼法的框每次提交完成都清空  不做计算

          this.pinfa.Partlength = Number(this.pinfa.Partlength) - Number(this.pinfa.momdesignnumber)
          this.pinfa.currentnumber = Number(this.pinfa.currentnumber) + Number(this.pinfa.momdesignnumber)
          if (this.pinfa.Partlength < 1) {
            this.pinfa.bujian = []
            this.pinfa.bujian2 = []
            this.pinfa.momblankinglength = 0
            this.pinfa.Partlength = 0
            this.pinfa.momdesignnumber = 0
            this.pinfa.currentnumber = 0
            this.pinfa.Partproportion = ''
          }
          this.pinfa.datalist.forEach(item => {
            item.id = '',
              item.residuenum = 0,
              item.momblankinglength = 0,
              item.Referenceend = false,   //基准端
              item.Cuttingform = '',   //下料形式
              item.direction = '',   //方向
              item.Partproportion = '',
              item.Partlength = 0,
              item.Partlength2 = '',
              item.currentnumber = 0,
              item.mommaterial = '',
              item.momspecification = ''
          })
          this.pinRemaininglength = 0,   //剩余长度
            this.direction = '',         //选择方向
            this.directionshow = true
          // 清空原材料数据
          this.$notify.success({ title: '成功', message: res.info });
        } else {
          this.$notify.error({ title: '错误', message: res.info });
        }
      });
    },
    // 下料(切)  下料(拼)
    blanking(e) {
      if (e == 1) {
        // let nums = /^\+?[1-9][0-9]*$/;//正整数
        if (this.qiefa.Partlength == 0) {
          this.$message({ title: '温馨提示', message: '请先添加零件!', type: 'warning' }); return
        }
        if (this.qiefa.yuancailiao.datalist.length == 0) {
          this.$message({ title: '温馨提示', message: '请选择原材料!', type: 'warning' }); return
        }

        if (this.Remaininglength < 0) {
          let Remaininglengthnumber = this.Remaininglength.toString()
          let Remaininglength = Remaininglengthnumber.split("-")
          this.$notify({ title: '温馨提示', message: '剩余长度为-' + Remaininglength[1] + '无法进行排料', type: 'error' }); return
          //   this.$confirm('长度不足，偏差：'+Remaininglength[1]+'mm，是否继续排料?', '提示', {
          //   confirmButtonText: '确定',
          //   cancelButtonText: '取消',
          //   type: 'warning'
          // }).then(() => {
          //   this.postCutting();
          // }).catch(() => {
          // //  console.log('取消排料')        
          // });
        } else {
          this.postCutting();
        }
      } else {
        if (this.pinfa.bujian.length == 0) {
          this.$message({ title: '温馨提示', message: '请先添加零件!', type: 'warning' }); return
        }
        // 判断是否已选择两个是、拼法  或者定向方向是否正确
        let datalistindex = []
        this.pinfa.datalist.forEach((item, index) => {
          if (item.momblankinglength > 0) {
            datalistindex.push(index)
          }
        })
        if (datalistindex.length == 0) {
          this.$message({ title: '温馨提示', message: '请添加原材料!', type: 'warning' }); return
        }
        if (datalistindex.length == 1) {
          this.$message({ title: '温馨提示', message: '请至少添加两种拼法!', type: 'warning' }); return
        }
        if (this.determine() == false) {
          this.$message({ title: '温馨提示', message: '请按顺序添加!', type: 'warning' }); return
        }
        if (this.direction == '') {
          this.$message({ title: '温馨提示', message: '请选择方向!', type: 'warning' }); return
        }
        if (datalistindex.length == 2) {
          if (this.pinfa.datalist[0].Referenceend == false && this.pinfa.datalist[1].Referenceend == false) {
            this.$message({ title: '温馨提示', message: '请选择一个基准端!', type: 'warning' }); return
          }
          if (this.pinfa.datalist[0].Referenceend == true && this.pinfa.datalist[1].Referenceend == true) {
            this.$message({ title: '温馨提示', message: '只能选择一个基准端!', type: 'warning' }); return
          }

        }
        if (datalistindex.length == 3) {
          if (this.pinfa.datalist[0].Referenceend == false && this.pinfa.datalist[1].Referenceend == false && this.pinfa.datalist[2].Referenceend == false) {
            this.$message({ title: '温馨提示', message: '请选择一个基准端!', type: 'warning' }); return
          }
          if (this.pinfa.datalist[0].Referenceend == true && this.pinfa.datalist[1].Referenceend == true) {
            this.$message({ title: '温馨提示', message: '只能选择第一段或者第三段作为基准端!', type: 'warning' }); return
          }
          if (this.pinfa.datalist[0].Referenceend == true && this.pinfa.datalist[2].Referenceend == true) {
            this.$message({ title: '温馨提示', message: '只能选择第一段或者第三段作为基准端!', type: 'warning' }); return
          }
        }
        if (datalistindex.length == 4) {
          if (this.pinfa.datalist[0].Referenceend == false && this.pinfa.datalist[1].Referenceend == false && this.pinfa.datalist[2].Referenceend == false && this.pinfa.datalist[3].Referenceend == false) {
            this.$message({ title: '温馨提示', message: '请选择一个基准端!', type: 'warning' }); return
          }
          if (this.pinfa.datalist[0].Referenceend == true && this.pinfa.datalist[1].Referenceend == true) {
            this.$message({ title: '温馨提示', message: '只能选择第一段或者第四段作为基准端!', type: 'warning' }); return
          }
          if (this.pinfa.datalist[0].Referenceend == true && this.pinfa.datalist[2].Referenceend == true) {
            this.$message({ title: '温馨提示', message: '只能选择第一段或者第四段作为基准端!', type: 'warning' }); return
          }
          if (this.pinfa.datalist[0].Referenceend == true && this.pinfa.datalist[3].Referenceend == true) {
            this.$message({ title: '温馨提示', message: '只能选择第一段或者第四段作为基准端!', type: 'warning' }); return
          }
        }
        if (this.pinRemaininglength < 0) {
          let Remaininglengthnumber = this.pinRemaininglength.toString()
          let pinRemaininglength = Remaininglengthnumber.split("-")
          this.$notify({ title: '温馨提示', message: '剩余长度为-' + pinRemaininglength[1] + '无法进行排料', type: 'error' }); return
          //   this.$confirm('长度不足，偏差：'+pinRemaininglength[1]+'mm，是否继续排料?', '提示', {
          //   confirmButtonText: '确定',
          //   cancelButtonText: '取消',
          //   type: 'warning'
          // }).then(() => {
          //   this.Cuttingsplicing();
          // }).catch(() => {
          // //  console.log('取消排料')         
          // });
        } else {
          this.Cuttingsplicing();
        }
      }
    },
    // 套下数据列表选中事件
    handleRowClick_Undercovershow(row) {
      this.$refs.Undercovershow.toggleRowSelection(row);
    },
    get_calculate() {
      let [numbers, momlayoutednumber] = [0, 0]
      this.Undercovershowids.forEach((item, index) => {
        item.momdesignnumber2 = item.momdesignnumber - item.momlayoutednumber
        numbers += Number(item.momdesignnumber2)

        momlayoutednumber += Number(item.momlayoutednumber)
      })
      let Partlength = 0
      let id = ''
      if (this.qiefa.datalist[0].Partlength > 0) {
        this.qiefa.datalist.forEach(items => {
          this.Undercovershowids.forEach(item => {
            items.momcomponentdrawingno.forEach(item1 => {
              if (item.id == item1.id) {
                id = item1.id
                Partlength += Number(item1.Partlength)
              }
            })
          })
        })
        this.Undercovershowidsnumber = numbers - Number(momlayoutednumber) - Number(this.qiefa.Partlength) - Partlength - Number(this.Partlength)
        this.selectListleft.forEach((item, index) => {
          if (id == item.id && this.Undercovershowidsnumber < 1) {
            this.selectListleft.splice(index, 1)
          }
        })
      } else {
        this.Undercovershowidsnumber = numbers - momlayoutednumber
      }


    },
    // 获取套下弹窗列表点击选中的数据
    handleSelectionChange_Undercovershow(e) {
      this.Undercovershowids = e
      let [numbers, momlayoutednumber] = [0, 0]
      this.Undercovershowids.forEach(item => {
        numbers += Number(item.momdesignnumber)
        momlayoutednumber += Number(item.momlayoutednumber)
      })
      this.Undercovershowidsnumber = numbers - momlayoutednumber
    },
    // 零件数据列表选中事件
    handleRowClick_selectListleft(row) {
      this.$refs.selectListleft.toggleRowSelection(row);
    },
    // 获取原材料弹窗列表点击选中的数据
    handleSelectionChange_selectListleft(e) {
      this.selectdata = e
    },
    // 拼法添加原材料弹窗确认事件
    pin_addrawmaterialshow_save() {
      const r = /^\+?[1-9][0-9]*$/;//正整数
      if (this.rawmaterialids.length == 0) {
        this.$message({ message: '请先选择原材料数据！', type: 'error' }); return
      } if (this.rawmaterialids.length > 1) {
        this.$message({ message: '一次性只能选择一条原材料数据进行添加！', type: 'error' }); return
      } else if (this.Partproportion == '') {
        this.$message({ title: '温馨提示', message: '请输入比例', type: 'warning' }); return
      } else if (!r.test(this.Partproportion)) {
        this.$message({ title: '温馨提示', message: '比例请输入正整数！', type: 'warning' }); return
      } else if (this.Partproportion < 1) {
        this.$message({ title: '温馨提示', message: '输入的比例不能小于1！', type: 'warning' }); return
      } else if (this.Blankinglength == '' && this.Partproportion != 1) {
        this.$message({ title: '温馨提示', message: '请输入长度!', type: 'warning' }); return
      } else if (!r.test(this.Blankinglength) && this.Partproportion < 1) {
        this.$message({ title: '温馨提示', message: '长度请输入正整数！', type: 'warning' }); return
      } else if (this.Partlength == '') {
        this.$message({ title: '温馨提示', message: '请输入数量!', type: 'warning' }); return
      } else if (!r.test(this.Partlength)) {
        this.$message({ title: '温馨提示', message: '数量请输入正整数！', type: 'warning' }); return
      } else if (this.Partlength < 1) {
        this.$message({ title: '温馨提示', message: '输入的数量不能小于1！', type: 'warning' }); return
      } else if (this.Partlength < 1) {
        this.$notify({ title: '温馨提示', message: '输入的数量不能大于原材料的数量' + this.rawmaterialids[0].momnumber + '请重新输入！', type: 'warning' }); return
      } else {
        if (Number(this.Partlength) * Number(this.Partproportion) > this.pinfa.Partlength) {
          this.$notify({ title: '温馨提示', message: '当前数量*比例大于已选图号的数量' + this.pinfa.Partlength + '，请重新输入！', type: 'warning' }); return
        }
        let rawmaterialidsmomlength = Number(this.rawmaterialids[0].momlength) * 1000
        rawmaterialidsmomlength = rawmaterialidsmomlength.toFixed(0)
        if (this.Blankinglength > Number(this.rawmaterialids[0].momlength) * 1000) {
          this.$notify({ title: '温馨提示', message: '当输入的长度不能大于原材料的长度' + rawmaterialidsmomlength + '，请重新输入！', type: 'warning' }); return
        }
        let bilinumberlist = []
        this.pinfa.datalist.forEach(item => {
          if (Number(item.Partproportion) > 1) {
            bilinumberlist.push(Number(item.Partlength) * Number(item.Partproportion))
          }
        })
        if (bilinumberlist.length > 0) {
          for (let index = 0; index < this.pinfa.datalist.length; index++) {
            if (this.pinfa.datalist[index].Partproportion > 1) {
              if (Number(this.Partlength) % Number(this.pinfa.datalist[index].Partproportion) > 0) {
                this.$message({ title: '温馨提示', message: '数量比例不正确，请重新输入！', type: 'warning' }); return
              }
            }
          }
        }
        //来料形式默认为空 数量汇总 拼接加号
        let [Cuttingform, totalnumber, Cuttingformdata, residuenum] = ['', 0, '', 0]
        this.rawmaterialids.forEach(item => {
          // 判断下料形式 根据比例
          let momlength = (Number(item.momlength) * 1000).toFixed(0)
          // 计算刀口余量
          if (this.Blankinglength) {
            residuenum = Number(momlength) - Number(this.Blankinglength) * Number(this.Partproportion) - (this.Partproportion * this.residuenum)
          }
          if (this.Partproportion == 1 && this.Blankinglength == '') {
            Cuttingform = momlength + '=' + momlength
          } else {
            // 使用比例循环拼接输入的长度  得出数组
            let arrnumber = []
            for (let index = 0; index < this.Partproportion; index++) {
              arrnumber.push(this.Blankinglength)
            }
            // 得出的数组进行循环数据汇总 计算原材料长度-汇总长度的出后面需要加多少
            arrnumber.forEach(item => {
              totalnumber += Number(item)
              Cuttingformdata += item + '+'
            })
            Cuttingform = momlength + '=' + Cuttingformdata + '' + residuenum.toFixed(0)
          }

          this.pinfa.datalist.forEach((item1, index) => {
            if (index == this.modal_index) {
              item1.Referenceend = this.Referenceend,
                item1.residuenum = this.residuenum,
                item1.id = item.id,
                item1.direction = this.direction,
                item1.momblankinglength = this.Blankinglength || momlength,
                item1.Partproportion = this.Partproportion,
                item1.Partlength2 = this.Partlength,
                item1.Partlength = Number(this.Partlength) * Number(this.Partproportion),
                item1.Cuttingform = Cuttingform,
                item1.mommaterial = item.mommaterial,
                item1.momspecification = item.momspecification
            }
          })
          let directionshowids = []
          this.pinfa.datalist.forEach(item => {
            if (item.id) {
              directionshowids.push(item.id)
            }
          })
          if (directionshowids.length > 1) {
            this.directionshow = false
          }
        })
        this.pinfa.datalist.forEach(item => {
          item.direction = ''
          this.direction = ''
        })
        this.pin_addrawmaterialshow = false
        this.Calculated_number(2);   //计算拼接已选图号的当前下料量方式
        this.addrawmaterialshow_close();
      }
    },
    // 删除套下 原材料  1删除切法  2删除拼法
    delUndercovershow(type, index) {
      this.$confirm('当前方框内的数据将会被清空，确定要删除吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        if (type == 0) {
          this.qiefa.momblankinglength = 0,
            this.qiefa.momdesignnumber = 0,
            this.qiefa.Partproportion = '',
            this.qiefa.currentnumber = 0
          this.qiefa.Partlength = 0,
            this.qiefa.bujian = []
          this.qiefa.bujian2 = []
          this.Calculated_number();
        } else if (type == 1) {
          this.qiefa.datalist.forEach((item, i) => {
            if (i == index) {
              item.momcomponentdrawingno = []
              item.arr = []
              item.momblankinglength = 0,
                item.momdesignnumber = 0,
                item.Partproportion = '',
                item.Partlength = 0,
                item.currentnumber = 0
            }
          })
          this.Calculated_number();
        } else if (type == 2) {
          this.pinfa.momblankinglength = 0,
            this.pinfa.momdesignnumber = 0,
            this.pinfa.Partproportion = '',
            this.pinfa.currentnumber = 0
          this.pinfa.Partlength = 0,
            this.pinfa.bujian = []
          this.pinfa.bujian2 = []
          this.Calculated_number(2);
        } else {
          this.pinfa.datalist.forEach((item, i) => {
            if (i == index) {
              item.id = ''
              item.Referenceend = false,
                item.momblankinglength = 0,
                item.Cuttingform = '',
                item.Partproportion = '',
                item.Partlength = 0,
                item.Partlength2 = '',
                item.direction = '',
                item.currentnumber = 0,
                item.mommaterial = '',
                item.momspecification = ''
            }
          })
          let datalistindex = []
          this.pinfa.datalist.forEach((item, index) => {
            if (item.id != '') {
              datalistindex.push(index)
            }
          })
          if (datalistindex.length > 1) {
            this.directionshow = false
          } else {
            this.directionshow = true
            this.direction = ''
            this.pinfa.datalist.forEach(item => { item.direction = '' })
          }
          this.Calculated_number(2);
        }
        this.$message({
          type: 'success',
          message: '删除成功!'
        });
      }).catch(() => { });
    },
    // 点击添加套下 拼法
    addUndercovershow(e, index) {
      this.modal_type = e
      this.pintitle = '第' + (index + 1) + '段添加原材料'
      this.modal_index = index
      this.Partproportion = 1
      if (e == 1) {
        this.Undercovershowids.forEach(item => {
          item.mommergelength = item.mommergelength - item.momdesignnumber
        })
        this.Undercovershow = true
      } else {
        if (index == 1) {
          if (this.pinfa.datalist[0].Cuttingform == '') {
            this.$message({ title: '温馨提示', message: '请按照顺序进行原材料添加!', type: 'warning' }); return
          }
        }
        if (index == 2) {
          if (this.pinfa.datalist[0].Cuttingform == '' || this.pinfa.datalist[1].Cuttingform == '') {
            this.$message({ title: '温馨提示', message: '请按照顺序进行原材料添加!', type: 'warning' }); return
          }
        }
        if (index == 3) {
          if (this.pinfa.datalist[0].Cuttingform == '' || this.pinfa.datalist[1].Cuttingform == '' || this.pinfa.datalist[2].Cuttingform == '') {
            this.$message({ title: '温馨提示', message: '请按照顺序进行原材料添加!', type: 'warning' }); return
          }
        }
        if (index == 0 && !this.pinfa.datalist[1].Cuttingform) {
          this.Referenceend = true
        } else {
          this.Referenceend = false
        }
        this.pin_addrawmaterialshow = true
      }
    },
    // 套下添加弹窗关闭
    Undercovershow_close() {
      this.delformInline()
      this.$refs.Undercovershow.clearSelection();
      this.Undercovershow = false
      this.Partlength = ''
      this.Partproportion = 1
      this.Undercovershowidsnumber = 0
      this.get_select_Data()
    },
    // 套下添加弹窗确定
    Undercovershow_save() {
      if (this.Undercovershowids.length == 0) {
        this.$message({ title: '温馨提示', message: '请选择需要添加的数据!', type: 'warning' }); return
      }
      let arrlist = []
      this.Undercovershowids.forEach((item, index) => {
        let obj = {
          mommergelength: item.mommergelength || index,
          momblankinglength: item.momblankinglength
        }
        arrlist.push(obj)
      })
      const test = this.get_count(arrlist)
      if (test === false) {
        this.$notify({ title: '温馨提示', message: '已选中的数据长度不相等,请重新选择!', type: 'warning' }); return
      } else if (Number(this.Partlength) > Number(this.qiefa.Partlength)) {
        this.$notify({ title: '温馨提示', message: '输入的数量大于已选图号的数量' + this.qiefa.Partlength + '请重新输入!', type: 'warning' }); return
      } else {
        let [numbers, momblankinglength, bujian, bujian2] = [0, 0, [], []]
        let Partproportion = this.Partproportion < 1 ? 1 : this.Partproportion
        this.Undercovershowids.forEach(item => {
          numbers += Number(item.momdesignnumber) - Number(item.momlayoutednumber)
          if (item.mommergelength) {
            momblankinglength = Math.max(item.mommergelength)
          } else {
            momblankinglength = Math.max(item.momblankinglength)
          }
        })
        bujian2 = Array.from(new Set(bujian2));
        if (this.Partlength == '') {
          this.$message({ title: '温馨提示', message: '请输入数量!', type: 'warning' }); return
        } else if (!r.test(this.Partproportion)) {
          this.$message({ title: '温馨提示', message: '比例请输入正整数！', type: 'warning' }); return
        } else if (!r.test(this.Partlength)) {
          this.$message({ title: '温馨提示', message: '请输入正整数！', type: 'warning' }); return
        } else if (this.Partlength > this.Undercovershowidsnumber) {
          this.$message({ title: '温馨提示', message: '输入的数量不能大于' + this.Undercovershowidsnumber, type: 'warning' }); return
        } else if (this.Partlength < 1) {
          this.$message({ title: '温馨提示', message: '输入的数量不能小于1', type: 'warning' }); return
        } else {
          if (this.get_quantity() == false) {
            return
          }
          let [Partlength, currentnumber] = [0, 0]
          this.qiefa.datalist[this.modal_index].momblankinglength = this.qiefa.datalist[this.modal_index].momblankinglength > 0 ? this.qiefa.datalist[this.modal_index].momblankinglength : momblankinglength
          if (this.qiefa.datalist[this.modal_index].momblankinglength == momblankinglength) {
            if (this.qiefa.datalist[this.modal_index].Partproportion > 0 && this.qiefa.datalist[this.modal_index].Partproportion != this.Partproportion) {
              this.$notify({ title: '温馨提示', message: '输入的比例不能大于' + this.qiefa.datalist[this.modal_index].Partproportion, type: 'warning' }); return
            }
            this.Undercovershowids.forEach(item => {
              bujian.push({
                id: item.id,
                name: item.momcomponentdrawingno,
                Partlength: this.Partlength,
                Partlength2: this.Partlength,
                Partproportion: Partproportion,
                currentnumber: item.momlayoutednumber
              })
            })
            this.qiefa.datalist[this.modal_index].momcomponentdrawingno.forEach((item1, index) => {
              bujian.forEach((item) => {
                if (item.name == item1.name) {
                  this.qiefa.datalist[this.modal_index].momcomponentdrawingno.splice(index, 1)
                }
              })
            })
            this.qiefa.datalist[this.modal_index].momcomponentdrawingno = this.qiefa.datalist[this.modal_index].momcomponentdrawingno.concat(bujian)
            this.qiefa.datalist[this.modal_index].momcomponentdrawingno.forEach(item => {
              bujian2.push(item.name)
            })
            bujian2 = Array.from(new Set(bujian2));
            this.qiefa.datalist[this.modal_index].momcomponentdrawingno.forEach(item => {
              Partlength += Number(item.Partlength)
              Partproportion += Number(item.Partproportion)
              currentnumber += Number(item.currentnumber)
            })
            this.qiefa.datalist.forEach((item, index) => {
              if (this.modal_index == index) {
                item.momblankinglength = item.momblankinglength > 0 ? item.momblankinglength : momblankinglength
                item.arr = bujian2
                item.Partlength = this.Partlength
                item.Partlength2 = this.Partlength,
                  item.currentnumber = currentnumber
                item.Partproportion = this.Partproportion
              }
            })
            this.$message({
              message: '添加成功',
              type: 'success'
            });
            this.Calculated_number()
            this.Undercovershow_close()
            this.$nextTick(() => {
              this.$refs.Undercovershow.clearSelection();
            })
            return
          } else {
            this.$confirm('已选择的图号”区域的数据长度不一致，是否覆盖?', '提示', {
              confirmButtonText: '确定',
              cancelButtonText: '取消',
              type: 'warning'
            }).then(() => {
              this.qiefa.datalist[this.modal_index].momcomponentdrawingno = []
              this.qiefa.datalist[this.modal_index].arr = []
              this.qiefa.datalist[this.modal_index].momblankinglength = 0
              this.Undercovershowids.forEach(item => {
                bujian.push({
                  id: item.id,
                  name: item.momcomponentdrawingno,
                  Partlength: this.Partlength,
                  Partlength2: this.Partlength,
                  Partproportion: Partproportion,
                  currentnumber: item.momlayoutednumber
                })
              })
              this.qiefa.datalist[this.modal_index].momcomponentdrawingno.forEach((item1, index) => {
                bujian.forEach((item) => {
                  if (item.name == item1.name) {
                    this.qiefa.datalist[this.modal_index].momcomponentdrawingno.splice(index, 1)
                  }
                })
              })
              this.qiefa.datalist[this.modal_index].momcomponentdrawingno = this.qiefa.datalist[this.modal_index].momcomponentdrawingno.concat(bujian)
              this.qiefa.datalist[this.modal_index].momcomponentdrawingno.forEach(item => {
                bujian2.push(item.name)
              })
              bujian2 = Array.from(new Set(bujian2));
              this.qiefa.datalist[this.modal_index].arr = bujian2
              this.qiefa.datalist[this.modal_index].momblankinglength = momblankinglength
              this.qiefa.datalist[this.modal_index].momcomponentdrawingno.forEach(item => {
                Partlength += Number(item.Partlength)
                currentnumber += Number(item.currentnumber)
              })
              this.qiefa.datalist[this.modal_index].Partlength = this.Partlength
              this.qiefa.datalist[this.modal_index].currentnumber = currentnumber
              this.qiefa.datalist[this.modal_index].Partproportion = Partproportion
              this.$message({
                message: '添加成功',
                type: 'success'
              });
              this.Calculated_number()
              this.Undercovershow_close()
              this.$nextTick(() => {
                this.$refs.Undercovershow.clearSelection();
              })
            }).catch(() => {

            });
          }

        }
      }
    },
    // 原材料弹窗列表行点击事件
    handleRowClick_addrawmaterial(row) {
      this.$refs.rawmaterial.toggleRowSelection(row);
    },
    // 获取原材料弹窗列表点击选中的数据
    handleSelectionChange_addrawmaterial(e) {
      this.rawmaterialids = e
    },
    // 点击添加原材料按钮
    addrawmaterial_click() {
      if (this.tabbardataindex == 0) {
        if (this.rawmaterialids.length > 1) {
          this.$message({ message: '一次性只能选择一条原材料数据进行添加！', type: 'warning' }); return
        } else {
          this.addrawmaterialshow = true
        }
      } else {
        this.$notify({ title: '温馨提示', message: '当前添加仅针对切法，如需给拼法添加原材料请点击拼法方框内对应的添加按钮！', type: 'warning' }); return
      }
    },
    // 选择原材料弹窗确定按钮
    addrawmaterialshow_save() {
      const integer = /^\+?[1-9][0-9]*$/;//正整数
      if (this.Partlength == '') {
        this.$message({ title: '温馨提示', message: '请输入数量!', type: 'warning' }); return
      } else if (!integer.test(this.Partlength)) {
        this.$message({ title: '温馨提示', message: '请输入正整数！', type: 'warning' }); return
      } else if (this.Partlength < 1) {
        this.$message({ title: '温馨提示', message: '输入的数量不能小于1', type: 'warning' }); return
      } else {
        if (this.qiefa.Partlength > 0) {
          if (Number(this.qiefa.Partproportion) * Number(this.Partlength) > this.qiefa.Partlength) {
            this.$notify({ title: '温馨提示', message: '已选图号的比例*输入的数量(' + this.qiefa.Partproportion + 'x' + this.Partlength + '=' + (this.qiefa.Partproportion * this.Partlength) + ')大于已选图号的落料数量' + this.qiefa.Partlength + '请重新输入!', type: 'warning' }); return
          }
        }
        for (let index = 0; index < this.qiefa.datalist.length; index++) {
          if (Number(this.qiefa.datalist[index].Partproportion) * Number(this.Partlength) > this.qiefa.datalist[index].Partlength) {
            this.$notify({ title: '温馨提示', message: '套下' + Number(index + 1) + '的比例*输入的数量(' + this.qiefa.datalist[index].Partproportion + 'x' + this.Partlength + '=' + (this.qiefa.datalist[index].Partproportion * this.Partlength) + ')大于套下' + Number(index + 1) + '的落料数量' + this.qiefa.datalist[index].Partlength + '请重新输入!', type: 'warning' }); return
          }
        }
        this.$message({ message: '添加成功', type: 'success' });
        let lengths = this.rawmaterialids[0].momlength * 1000
        this.qiefa.yuancailiao.datalist = [{
          id: this.rawmaterialids[0].id,
          lengths: lengths,
          numbers: this.Partlength
        }]
        this.qiefa.yuancailiao.numbers = this.Partlength
        this.qiefa.yuancailiao.lengths = lengths.toFixed(0)
        this.Calculated_number()
        this.isPagination2.pageNumber = 1
        this.get_rawmaterial_Data()
        this.rawmaterialids = []
        this.addrawmaterialshow = false
        this.Partlength = ''
      }
    },
    // 选择原材料弹窗取消按钮
    addrawmaterialshow_close() {
      this.isPagination.pageNumber = 1
      this.isPagination2.pageNumber = 1
      this.get_rawmaterial_Data()
      this.rawmaterialids = []
      this.materialsnumber = ''
      this.Partlength = ''
      this.pin_addrawmaterialshow = false
      this.addrawmaterialshow = false
      this.MergeBlankingshow = false
      this.Blankinglength = '',     //下料长度
        this.direction = '',         //选择方向
        this.Partproportion = ''    //比例
      this.residuenum = 0
    },
    // 零件选择弹窗合计数据
    getSummaries(param) {
      const { columns, data } = param;
      const sums = [];
      columns.forEach((column, index) => {
        if (index === 0) {
          sums[index] = '数量汇总';
          return;
        }
        const values = data.map(item => Number(item[column.property]));
        if (index == 5) {
          if (!values.every(value => isNaN(value))) {
            sums[index] = values.reduce((prev, curr) => {
              const value = Number(curr);
              if (!isNaN(value)) {
                return prev + curr;
              } else {
                return prev;
              }
            }, 0);
            sums[index];
          } else {
            sums[index];
          }
        }
      });

      return sums;
    },
    // 零件选择弹窗确定事件
    partselectionshow_save() {
      let [numbers, momblankinglength] = [0, 0];
      let [bujian, bujian2] = [[], []];
      let Partproportion = this.Partproportion < 1 ? 1 : this.Partproportion
      this.selectdata.forEach(item => {
        numbers += Number(item.momdesignnumber)
        if (item.mommergelength) {
          momblankinglength = Math.max(item.mommergelength)
        } else {
          momblankinglength = Math.max(item.momblankinglength)
        }
      })
      const r = /^\+?[1-9][0-9]*$/;//正整数
      if (this.tabbardataindex == 0) {
        if (this.Partlength == '') {
          this.$message({ title: '温馨提示', message: '请输入数量!', type: 'warning' }); return
        } else if (!r.test(this.Partproportion)) {
          this.$message({ title: '温馨提示', message: '比例请输入正整数！', type: 'warning' }); return
        } else if (!r.test(this.Partlength)) {
          this.$message({ title: '温馨提示', message: '请输入正整数！', type: 'warning' }); return
        } else if (this.Partlength > this.partcount) {
          this.$message({ title: '温馨提示', message: '输入的数量不能大于' + this.partcount, type: 'warning' }); return
        } else if (this.Partlength < 1) {
          this.$message({ title: '温馨提示', message: '输入的数量能小于1', type: 'warning' }); return
        } else {

          let Partlength = 0
          let currentnumber = 0
          this.qiefa.momblankinglength = this.qiefa.momblankinglength > 0 ? this.qiefa.momblankinglength : momblankinglength
          // 判断已选图号数据是否相同
          if (this.qiefa.momblankinglength == momblankinglength) {
            if (this.qiefa.Partproportion > 0 && this.qiefa.Partproportion != this.Partproportion) {
              this.$notify({ title: '温馨提示', message: '输入的比例不能大于' + this.qiefa.Partproportion, type: 'warning' }); return
            }
            this.qiefa.currentnumber = 0
            this.selectdata.forEach(item => {
              bujian.push({
                id: item.id,
                name: item.momcomponentdrawingno,
                Partlength: this.Partlength,
                Partlength2: this.Partlength,
                Partproportion: Partproportion,
                currentnumber: item.momlayoutednumber
              })
            })
            this.qiefa.bujian.forEach((item1, index) => {
              bujian.forEach((item) => {
                if (item.name == item1.name) {
                  this.qiefa.bujian.splice(index, 1)
                }
              })
            })
            this.qiefa.bujian = bujian
            this.qiefa.bujian.forEach(item => {
              bujian2.push(item.name)
            })
            // let Partlength=0
            bujian2 = Array.from(new Set(bujian2));
            this.qiefa.bujian2 = bujian2
            this.qiefa.momblankinglength = this.qiefa.momblankinglength > 0 ? this.qiefa.momblankinglength : momblankinglength
            this.qiefa.bujian.forEach(item => {
              Partlength += Number(item.Partlength)
              currentnumber += Number(item.currentnumber)
            })

            this.qiefa.Partlength = this.Partlength
            this.qiefa.currentnumber = currentnumber
            this.qiefa.Partproportion = this.Partproportion
            this.Calculated_number();   //计算已下数量
            this.$message({
              message: '添加成功',
              type: 'success'
            });
            this.partselectionshow_close()
            this.$nextTick(() => {
              this.$refs.selectListleft.clearSelection();
            })
            return
          } else {
            this.$confirm('已选择的图号”区域的数据长度不一致，是否覆盖?', '提示', {
              confirmButtonText: '确定',
              cancelButtonText: '取消',
              type: 'warning'
            }).then(() => {
              this.qiefa.bujian = []
              this.qiefa.bujian2 = []
              this.qiefa.momblankinglength = 0
              this.selectdata.forEach(item => {
                bujian.push({
                  id: item.id,
                  name: item.momcomponentdrawingno,
                  Partlength: this.Partlength,
                  Partlength2: this.Partlength,
                  Partproportion: Partproportion,
                  currentnumber: item.momlayoutednumber
                })
              })
              this.qiefa.bujian = this.qiefa.bujian.concat(bujian)
              this.qiefa.bujian.forEach(item => {
                bujian2.push(item.name)
              })
              bujian2 = Array.from(new Set(bujian2));
              this.qiefa.bujian2 = bujian2
              this.qiefa.momblankinglength = this.qiefa.momblankinglength > 0 ? this.qiefa.momblankinglength : momblankinglength
              this.qiefa.bujian.forEach(item => {
                Partlength += Number(item.Partlength)
                currentnumber += Number(item.currentnumber)
              })
              this.qiefa.Partlength = this.Partlength
              this.qiefa.currentnumber = currentnumber
              this.qiefa.Partproportion = Partproportion
              this.Calculated_number();   //计算已下数量
              this.$message({
                message: '添加成功',
                type: 'success'
              });
              this.partselectionshow_close()
              this.$nextTick(() => {
                this.$refs.selectListleft.clearSelection();
              })
            }).catch(() => {

            });
          }

        }
      } else {
        if (this.Partlength == '') {
          this.$message({ title: '温馨提示', message: '请输入数量!', type: 'warning' }); return
        } else if (!r.test(this.Partlength)) {
          this.$message({ title: '温馨提示', message: '数量请输入正整数！', type: 'warning' }); return
        } else if (this.Partlength > numbers) {
          this.$message({ title: '温馨提示', message: '输入的数量不能大于' + numbers, type: 'warning' }); return
        } else if (this.Partlength < 1) {
          this.$message({ title: '温馨提示', message: '输入的数量能小于1', type: 'warning' }); return
        } else {
          let [Partlength, currentnumber] = [0, 0];
          let show = false
          this.selectdata.forEach(item1 => {
            this.pinfa.bujian.forEach(item2 => {
              if (item2.name == item1.momcomponentdrawingno && this.pinfa.momblankinglength == momblankinglength) {
                show = true
              }
            })
          })
          // 判断已选图号数据是否相同
          if (show == true) {
            this.selectdata.forEach(item => {
              this.pinfa.bujian.forEach((item1, index) => {
                if (item.id == item1.id) {
                  this.pinfa.Partlength = this.Partlength
                }
              })
            })
            this.Calculated_number();   //计算已下数量
            this.$message({
              message: '添加成功',
              type: 'success'
            });
            this.partselectionshow_close()
            this.$nextTick(() => {
              this.$refs.selectListleft.clearSelection();
            })
            return
          } else {
            if (this.pinfa.bujian.length > 0) {
              this.$confirm('已选择的图号”区域的数据长度不一致，是否覆盖?', '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
              }).then(() => {
                this.pinfa.bujian = []
                this.pinfa.bujian2 = []
                this.pinfa.momblankinglength = 0
                this.selectdata.forEach(item => {
                  bujian.push({
                    id: item.id,
                    mompartorderplanid: item.mompartorderplanid,
                    momjobnumber: item.momjobnumber,
                    mompartdrawingno: item.mompartdrawingno,
                    name: item.momcomponentdrawingno,
                    Partlength: this.Partlength,
                    Partproportion: Partproportion,
                    currentnumber: item.momlayoutednumber
                  })
                })
                this.pinfa.bujian = this.qiefa.bujian.concat(bujian)
                this.pinfa.bujian.forEach(item => {
                  bujian2.push(item.name)
                })
                bujian2 = Array.from(new Set(bujian2));
                this.pinfa.bujian2 = bujian2
                this.pinfa.momblankinglength = this.pinfa.momblankinglength > 0 ? this.pinfa.momblankinglength : momblankinglength
                this.pinfa.bujian.forEach(item => {
                  Partlength += Number(item.Partlength)
                  currentnumber += Number(item.currentnumber)
                })

                this.pinfa.Partlength = this.Partlength
                this.pinfa.currentnumber = currentnumber
                this.pinfa.Partproportion = Partproportion
                this.Calculated_number();   //计算已下数量
                this.$message({
                  message: '添加成功',
                  type: 'success'
                });
                this.partselectionshow_close()
                this.$nextTick(() => {
                  this.$refs.selectListleft.clearSelection();
                })
              }).catch(() => {

              });
            } else {
              this.selectdata.forEach(item => {
                bujian.push({
                  id: item.id,
                  mompartorderplanid: item.mompartorderplanid,
                  momjobnumber: item.momjobnumber,
                  mompartdrawingno: item.mompartdrawingno,
                  name: item.momcomponentdrawingno,
                  Partlength: this.Partlength,
                  Partproportion: Partproportion,
                  currentnumber: item.momlayoutednumber
                })
              })
              this.pinfa.bujian = bujian
              this.pinfa.bujian.forEach(item => {
                currentnumber += Number(item.currentnumber)
                bujian2.push(item.name)
              })
              bujian2 = Array.from(new Set(bujian2));
              this.pinfa.bujian2 = bujian2
              this.pinfa.Partlength = this.Partlength
              this.pinfa.currentnumber = currentnumber
              this.pinfa.momblankinglength = momblankinglength
              this.pinfa.Partproportion = this.Partproportion
              this.partselectionshow_close()
              this.$nextTick(() => {
                this.$refs.selectListleft.clearSelection();
              })
            }
          }
        }
      }
    },
    // 零件选择弹窗取消事件
    partselectionshow_close() {
      this.Partlength = ''
      this.Partproportion = 1
      this.partselectionshow = false
      this.isPagination.pageNumber = 1
      this.$nextTick(() => {
        this.$refs.selectListleft.clearSelection();
      })
      this.get_select_Data()
    },
    // 排料日志弹窗取消，确定事件
    DischargeLogshow_close() {
      this.DischargeLogshow = false
    },
    // 切换tabbar
    tabbarclick(e) {
      this.tabbardataindex = e
      if (e == 0) {
        this.get_queryDischargeResultList_Data();
      } else {
        this.get_Spelling_Details()
      }

    },
    // 表格头部样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return 'color:rgb(55, 55, 55);font-size:13px;height:28px;background-color: #f8f6f6;'
      }
    },
    // 获取统计数据方法
    get_statistics() {
      this.loading = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/querySumBlankSheet", {
        partplanid: this.formInline.partplanid,   //部件计划id
        mommaterial: this.formInline.mommaterial,    //材质 
        momdiameter: this.formInline.momdiameter,  //直径
        momwallthickness: this.formInline.momwallthickness  //壁厚
      }).then((res) => {
        this.loading = false
        if (res.status == 200) {
          this.statisticsdata = res.data,
            this.sumRawMaterialLength = res.sumRawMaterialLength,
            this.sumBlankingLength = res.sumBlankingLength,
            this.diffLength = res.diffLength
        } else {
          this.$message.error({ title: '错误', message: res.info || '系统错误,请联系管理员!' });
        }
      });
    },
    // 获取零件数据方法
    get_select_Data() {
      this.formInline.limitlength = this.isPagination.pageSize,
        this.formInline.startpage = this.isPagination.pageNumber,
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryBlankSheetBl", this.formInline).then((res) => {
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status == 200) {
            if (res.data) {
              if (this.formInline.isBend == '1') {
                res.data.forEach(item => {
                  item.momdesignnumber = item.momrequirednumber
                })
              }
              this.selectListleft = res.data
            }
            let [lengthListstring, lengthList, componentDrawingNoListstring, componentDrawingNoList] = ['', [], '', []]
            if (res.lengthList) {
              lengthListstring = res.lengthList.split(",")
              lengthListstring.forEach(item => {
                if (item) {
                  lengthList.push({ text: item })
                }
              })
            }
            if (res.componentDrawingNoList) {
              componentDrawingNoListstring = res.componentDrawingNoList.split(",")
              componentDrawingNoListstring.forEach(item => {
                if (item) {
                  componentDrawingNoList.push({ text: item })
                }
              })
              this.componentDrawingNoList = componentDrawingNoList,  //零件图号下拉数据
                this.upperLength = lengthList,
                this.lowerLength = lengthList
            }
            this.isPagination.total = res.count
          } else {
            this.$message.error({ title: '错误', message: res.info || '系统错误,请联系管理员!' });
          }
        });
    },
    // 获取切法明细数据方法
    get_queryDischargeResultList_Data() {
      let data = {
        partplanid: this.formInline.partplanid,
        mommaterial: this.formInline.mommaterial,
        momdiameter: this.formInline.momdiameter,
        momwallthickness: this.formInline.momwallthickness,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryDischargeResultList", data).then((res) => {
        if (res.status == 200) {
          if (res.data.length > 0) {
            res.data.forEach((item, index) => {
              item.arrlist = []
              let mompipesection1 = item.mompipesection ? item.mompipesection.split(",") : []
              let mompipesection = []
              mompipesection1.forEach(item => {
                if (item) {
                  mompipesection.push(item)
                }
              })
              mompipesection.forEach((items, index) => {
                item.arrlist.push({
                  name: '第' + (index + 1) + '段',
                  numbers: Number(items).toFixed(2)
                })
              })
            });
            this.CuttingmethodData = res.data     //切法明细数组赋值
            this.formatdata(1);    //调用动态表格处理
          } else {
            this.CuttingmethodData = []
          }
        } else {
          this.$message.error({ title: '错误', message: res.info || '系统错误,请联系管理员!' });
        }
      });
    },
    // 获取拼法明细数据方法
    get_Spelling_Details() {
      let data = {
        partplanid: this.formInline.partplanid,
        mommaterial: this.formInline.mommaterial,
        momdiameter: this.formInline.momdiameter,
        momwallthickness: this.formInline.momwallthickness,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryComponentSpellingList", data).then((res) => {
        if (res.status == 200) {
          if (res.data.length > 0) {
            res.data.forEach((item, index) => {
              item.arrlist = []
              let [momlengthes, mommaterialsdata] = [[], []]
              let mompipesection1 = item.momlengthes ? item.momlengthes.split(",") : []
              let mommaterials = item.mommaterials ? item.mommaterials.split(",") : []
              mompipesection1.forEach(item => {
                if (item) {
                  momlengthes.push(item)
                }
              })
              mommaterials.forEach(item => {
                if (item) {
                  mommaterialsdata.push(item)
                }
              })
              mommaterialsdata.forEach((item2, indexs) => {
                item.arrlist.push({
                  name: '管子' + (indexs + 1),
                  name2: '材质/规格' + (indexs + 1),
                  numbers: momlengthes[indexs],
                  mommaterials: item2
                })
              })
            });
            this.SpellingData = res.data     //切法明细数组赋值
            this.formatdata(2);    //调用动态表格处理
          } else {
            this.SpellingData = []
          }
        } else {
          this.$notify.error({ title: '错误', message: res.info || '系统错误,请联系管理员!' });
        }
      });
    },
    // 获取原材料数据方法
    get_rawmaterial_Data() {
      let data = {
        partplanid: this.formInline.partplanid,
        limitlength: this.isPagination2.pageSize,
        startpage: this.isPagination2.pageNumber,
        mommaterial: this.mommaterial,
        momspecification: this.momdiameter || '',
        momwallthickness: this.formInline.momwallthickness,
        momlength: this.Incomingformvalue
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryRawMaterial", data).then((res) => {
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => {
          loadingInstance.close();
        });
        if (res.status == 200) {
          if (res.data) {
            let Materialdata = res.searchList.split(",")
            const filteredArray = Materialdata.filter(item => {
              return item !== "" && item !== null && item !== undefined;
            });
            let arr = []
            filteredArray.forEach(item => {
              arr.push({ text: item })
            })
            this.Materialdata = arr
            this.selectListright = res.data
            this.isPagination2.total = res.count
          }
        } else {
          this.$message.error({ title: '错误', message: res.info || '系统错误,请联系管理员!' });
        }
      });
    },
    // 选择材质规格
    Materialdata_click(e) {
      this.$Loading.service();
      let Materialdataid = e.split("/")
      this.mommaterial = Materialdataid[0]
      this.momdiameter = Materialdataid[1]
      this.get_rawmaterial_Data();
    },
    // 查询数据按钮
    search_click(e) {
      this.isPagination.pageNumber = 1
      this.isPagination2.pageNumber = 1
      this.$Loading.service();
      // 1查询零件数据
      if (e == 1) {
        this.selectListleft = []
        this.$refs.selectListleft.clearSelection();
        this.get_select_Data()
        // console.log('查询零件数据')
      } else if (e == 2) {
        this.get_rawmaterial_Data()
        // console.log('查询右侧原材料列表')
      } else if (e == 3) {
        this.$refs.Undercovershow.clearSelection();
        this.get_select_Data()
        // console.log('查询套下添加弹窗数据')
      } else if (e == 4) {
        this.get_rawmaterial_Data();
        // console.log('查询添加原材料弹窗数据')
      } else if (e == 5) {
        // console.log('查询排料日志数据')
      }
    },
    // 原材料分页
    handlePageSize_selectListright(e) {
      this.isPagination2.pageSize = e;
      this.$Loading.service();
      this.get_rawmaterial_Data()
    },
    // 页码 原材料分页
    handlePageNumber_selectListright(e) {
      this.$Loading.service();
      this.isPagination2.pageNumber = e;
      this.get_rawmaterial_Data()
    },
    // 零件分页 一页显示条数
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.$Loading.service();
      this.get_select_Data()
    },
    // 零件分页 页码
    handlePageNumber(e) {
      this.isPagination.pageNumber = e;
      this.$Loading.service();
      this.get_select_Data()
    },
    // 获取选中的ids
    handleSelectionChange(e) {
    },


    // 耗材记录分页
    handlePageSize_Consumptiondata(e) {
      this.isPagination3.pageSize = e;
      this.get_Consumptiondata()
    },
    // 页码 耗材记录分页
    handlePageNumber_Consumptiondata(e) {
      this.isPagination3.pageNumber = e;
      this.get_Consumptiondata()
    },



  },
};
</script>
<style>
.el-table__body-wrapper {
  height: calc(100% - 44px) !important;
}

.jizhunduan {
  background-color: var(--color);
  color: white;
  border-radius: 5px;
  font-size: 12px;
  text-align: center;
}

.center_middle {
  padding: 15px 0 10px 0;
  width: 98.5%;
  align-items: center;
  justify-content: space-between;
  margin: auto;
}

.Startdischarging_header_view {
  display: flex;
  width: 99%;
  justify-content: space-between;
  margin: auto;
  padding-top: 10px;
}

.center_bottom {
  align-items: center;
  padding: 15px 0;
  width: 100%;
  justify-content: center;
  position: fixed;
  bottom: 0;
  left: 0;
  z-index: 2;
  background-color: white;
}

.footer {
  display: flex;
  justify-content: center;
  align-items: center
}

.el-pagination {
  position: static;
  background-color: #fff;
}

.starbottom {
  width: 100%;
  justify-content: space-around;
  padding: 4px 0;
}

.starbottom>div:nth-child(1),
.starbottom>div:nth-child(2) {
  width: 45px;
  height: 22px;
  border-radius: 4px;
  font-size: 12px;
  color: white;
  background-color: var(--color);
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
}

.Startdischarging_center>div:nth-child(1),
.Startdischarging_center_right>div:nth-child(1) {
  font-weight: 600;
}

.tuhao_center>div {
  padding-top: 2px;
}

.tuhao_center {
  width: 86%;
  font-size: 13px;
  color: #4d4d4d;
  margin: auto;
}

.Startdischarging_center {
  width: 48%;
  height: 180px;
  border: 1px solid #dbdada;
  margin-left: 1.5%;
  margin-top: 5px;
  overflow-y: auto;
}

.Startdischarging_centerac {
  width: 48%;
  height: 180px;
  border: 1px solid #dbdada;
  background-color: var(--Qcolor);
  margin-left: 1.5%;
  margin-top: 5px;
  overflow-y: auto;
}

.Startdischarging_center_title {
  font-size: 13px;
  width: 92%;
  margin: auto;
  color: #4d4d4d;
  padding: 2px 0 2px 0;
  display: flex;
}

.Startdischarging_center_title>div {
  width: 76%;
  word-break: break-all;
}

.Startdischarging_center_right {
  width: 31%;
  height: 100%;
  border-left: 1px solid #dbdada;
}

.Startdischarging_center_left::-webkit-scrollbar {
  display: none;
}

.Startdischarging_center_left {
  width: 68%;
  display: flex;
  flex-wrap: wrap;
  height: 100%;
  overflow-y: auto;
  scroll-behavior: smooth;
}

.Startdischarging_center_view {
  width: 100%;
  border: 1px solid #dbdada;
  height: 380px;
  display: flex;
  justify-content: space-between;
}

.tabbars_ac {
  color: white;
  background-color: var(--color);

}

.tabbar_view>div {
  width: 100px;
  height: 28px;
  font-size: 14px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.tabbar_view {
  background-color: rgb(236, 235, 235);
  color: #000;
  font-size: 14px;
  cursor: pointer;
  width: 200px;
  display: flex;
  margin: auto;
  align-items: center;
  justify-content: center;
  overflow: hidden;
  border-radius: 50px;
  border: 1px solid #f7f6f6;
  margin-bottom: 10px;
}

.elinput {
  margin-right: 10px;
  font-size: 14px;
}

.Startdischarging_view {
  width: 33%;
}

.headertitle>div {
  padding-right: 25px;
}

.headertitle {
  display: flex;
  align-items: center;
  font-size: 14px;
}

.flexcenter {
  display: flex;
  align-items: center;
}

.flex {
  display: flex;
}

.el-table .el-table__cell {
  padding: 7px 0;
}

.el-form-item__label {
  font-size: 13px;
}
</style>