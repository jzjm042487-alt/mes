<template>
  <div>
    <el-dialog
      title="生产订单选择弹窗"
      :close-on-click-modal="false"
      :visible.sync="visible1"
      width="90%"
      top="4vh"
      center
      :show-close="false"
    >
     <el-form :model="searchFrom" label-width="100px" class="fx fx-warp">
          <div class="searchFrom_header" style="margin-top: 0;padding-top: 0;">
            <div class="flex">
              <div>
                <span style="font-weight: 600;">工号：</span>
                <span v-for="(item, index) in momjobnumbers" :key="index"
                  >{{ item
                  }}<span v-if="index != momjobnumbers.length - 1"
                    >、</span
                  ></span
                >
              </div>
              <div>
                <span style="font-weight: 600;">部件图号：</span>
                <span  v-for="(item, index) in mompartsdrawingnumbers" :key="index">{{ item }}
                  <span v-if="index != mompartsdrawingnumbers.length - 1">、</span>
                </span>
              </div>
            </div>
          </div>
        </el-form>
      <div style="height: 68vh; overflow: auto">
        <!-- 分组循环数据 -->
        <div v-for="(item, index) in arrlist" :key="index">
          <!-- <h5>材质分组{{ index + 1 }}</h5> -->
          <el-form :model="searchFrom" label-width="100px" class="fx fx-warp">
            <div class="formheader_form">
              <div style="font-size: 17px;font-weight: 500;padding-right: 30px;">材质分组{{ index + 1 }}</div>
              <div><span>材质：</span>{{ item.mommaterial }}</div>
              <div ><span>规格：</span>{{ item.formdatas[0].specification }}</div>
              <div>
                <span>原材料利用率：</span>
                <el-input v-model="item.materialrate" style="width: 100px" placeholder="请输入" clearable type="number" maxlength="7" size="mini"></el-input>
              </div>
              <div>
                <span>切法数量：</span>
                <el-input v-model="item.cutquantity" style="width: 100px" clearable maxlength="3" type="number" placeholder="请输入" size="mini"></el-input>
              </div>
              <div>
                <span>刀口余量：</span>
                <el-input v-model="item.Blademargin" style="width: 100px" clearable
                  maxlength="3" type="number" placeholder="请输入" size="mini"></el-input>
              </div>
            </div>
            <div class="searchFrom_header" style="padding-bottom: 10px">
              <div class="flex">
                <div style="white-space: nowrap;font-weight: 600;">落料长:</div>
                <el-input v-model="item.blankinglength" size="mini" type="number" style="width: 80px"></el-input>
                <el-input v-model="item.blankinglengthfloor" size="mini" type="number" style="width: 80px"></el-input>-
                <el-input v-model="item.blankinglengthceiling" type="number" style="width: 80px" size="mini"></el-input>
                <el-button class="btn" @click="change_blankinglength(item, index)"> 更新</el-button>
              </div>
              <div class="">
               <span style="font-weight: 600;">集箱端坡口形式:</span>
                <el-select v-model="item.leftslopeform" placeholder="请选择" style="width: 100px" size="mini">
                  <el-option label="211" value="232d"></el-option>
                </el-select>
                <span style="font-weight: 600;">集箱端坡口角度:</span>
                <el-input v-model="item.leftslopecorner" style="width: 100px" placeholder="请输入" size="mini"></el-input>
                <span style="font-weight: 600;">工地端坡口形式:</span>
                <el-select v-model="item.rightslopeform" placeholder="请选择" style="width: 100px" size="mini">
                  <el-option label="211" value="232d"></el-option>
                </el-select>
                <span style="font-weight: 600;">工地端坡口角度:</span>
                <el-input v-model="item.rightslopecorner" placeholder="请输入" style="width: 100px" size="mini" ></el-input>
                <el-button class="btn">确认</el-button>
              </div>
            </div>
          </el-form>
          <!-- 表格主体 -->
          <h5>生产订单</h5>
          <el-table :header-cell-style="tableHeaderColor"
            :data="item.formdatas"
            :border="true"
            header-row-class-name="table-title"
            stripe
            height="100%">
            <div>
              <el-table-column
                type="index"
                fixed="left"
                align="center"
                width="55"
                label="序号"></el-table-column>
              <el-table-column
                label="零件图号"
                align="center"
                prop="partsdrawingnumber"
                resizable></el-table-column>
              <el-table-column
                label="零件名称"
                align="center"
                prop="partsdrawingname"
                width="160"
                resizable></el-table-column>
              <el-table-column
                label="需求数量"
                align="center"
                prop="qty"
                resizable
              ></el-table-column>
              <el-table-column
                label="下料尺寸"
                align="center"
                prop="momcuttingsize"
                resizable
              ></el-table-column>
              <el-table-column label="落料长度" prop="blankinglength" resizable>
                <template slot-scope="scope">
                  <el-input
                    placeholder="落料长度"
                    maxlength="7"
                    type="number"
                    v-model="scope.row.blankinglength">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column
                label="展开长度"
                align="center"
                prop="developedlength"
                resizable
              >
                <template slot-scope="scope">
                  <el-input
                    placeholder="展开长度"
                    maxlength="7"
                    type="number"
                    v-model="scope.row.developedlength">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column label="弯管半径" align="center" prop="bendradius" resizable>
                <template slot-scope="scope">
                  <el-input
                    placeholder="弯管半径"
                    type="number"
                    maxlength="7"
                    v-model="scope.row.bendradius">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column label="弯管数量" align="center" prop="bendnumber" resizable>
                <template slot-scope="scope">
                  <el-input
                    placeholder="弯管数量"
                    maxlength="3"
                    type="number"
                    v-model="scope.row.bendnumber">
                  </el-input>
                </template>
              </el-table-column>  
              <el-table-column label="工艺备注" align="center" width="140" prop="momprocessremarks" resizable>
                <template slot-scope="scope">
                  <el-input
                    placeholder="工艺备注"
                    type="text"
                    v-model="scope.row.momprocessremarks">
                  </el-input>
                </template>
              </el-table-column>
              
              <el-table-column fixed="right" align="center" label="操作" width="80">
                <template slot-scope="scope">
                  <el-button
                    @click="formdatas_handleClick(scope.row)"
                    type="primary"
                    size="mini">查看</el-button>
                </template>
              </el-table-column>
            </div>
          </el-table>
          <!-- 原材料库存 -->
          <div class="flex" style="padding: 10px 0; align-items: center">
            <div style="font-weight: 600;">原材料库存</div>
            <span style="padding-left: 20px">材质：{{ item.mommaterial }}</span>
            <span style="padding-left: 20px">规格：{{ item.specification }}</span>
            <div style="padding-left: 20px">
              <el-button type="primary" @click="addStockRow(index)" size="mini">新增行</el-button>
            </div>
          </div>
          <div style="width: 50%; padding-bottom: 20px">
            <el-table :header-cell-style="tableHeaderColor"
              :data="item.Stock"
              :border="true"
              header-row-class-name="table-title"
              stripe
              height="200px"
              :row-class-name="tableRowClassName"
            >
              <el-table-column
                type="index"
                fixed="left" align="center"
                width="55"
                label="序号"
              ></el-table-column>
              <el-table-column label="长度" prop="stock_length" align="center" resizable >
                <template slot-scope="scope">
                  <el-input
                    placeholder="长度" size="mini" @blur="blurnumber(scope,item)"  @input="(val) => filterNumber(val, scope.row, 2,'stock_length')" :data-row="scope.row"
                    maxlength="7"
                    v-model="scope.row.stock_length">
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column label="数量" align="center" prop="stock_demand" resizable>
                <template slot-scope="scope">
                  <el-input size="mini"
                    placeholder="数量" @blur="blurnumber(scope,item)" @input="(val) => filterNumber(val, scope.row, 2,'stock_demand')" :data-row="scope.row"
                    maxlength="7"
                    v-model="scope.row.stock_demand">
                  </el-input>
                </template>
            </el-table-column>
              <el-table-column label="是否必用" align="center" prop="Is_Must" resizable>
              </el-table-column>
              <el-table-column label="是否接长" align="center" prop="momisextended" resizable>
              </el-table-column>
              <el-table-column label="操作" align="center" width="80" prop="action" resizable>
                <template slot-scope="scope">
                  <el-button
                    size="mini" style="background-color: #E08F8C;border-color: #E08F8C;"
                    type="danger" :disabled="item.Stock.length==1"
                    @click="handleDelete(index, scope)"
                  >
                    删除
                  </el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </div>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="cancel">取消</el-button>
        <el-button type="primary" class="btncorlor" @click="save"
          >预览</el-button
        >
      </span>
    </el-dialog>
    <!-- 预览弹窗 -->
    <el-dialog
      title="生产订单-预览"
      :close-on-click-modal="false"
      :visible.sync="Preview"
      width="90%"
      center
      top="4vh"
      :show-close="false"
    >
    <el-button type="primary" style="position: absolute;right: 20px;top: 20px;" size="mini" class="btncorlor" :disabled="downloadjsonshow" @click="downloadjson">下载JSON文件</el-button >
       <div class="searchFrom_header" style="padding: 0;margin-top: 0;">
            <div class="flex" style="justify-content: space-between;width: 100%;padding-bottom: 10px;">
              <div class="flex">
                <div style="padding-right: 10px;">
                <span style="font-weight: 600;">工号：</span>
                <span v-for="(item, index) in momjobnumbers" :key="index">{{ item}}<span v-if="index != momjobnumbers.length - 1">、</span></span>
              </div>
              <div>
                <span style="font-weight: 600;">部件图号：</span>
                <span
                  v-for="(item, index) in mompartsdrawingnumbers"
                  :key="index"
                  >{{ item }}
                  <span v-if="index != mompartsdrawingnumbers.length - 1"
                    >、</span
                  ></span
                >
              </div>
              </div>
            </div>
            <div></div>
          </div>
      <div style="height: 68vh; overflow: auto">
        <!-- 分组循环数据 -->
        <div v-for="(item, index) in arrlist" :key="index">
          <el-form :model="searchFrom" label-width="100px" class="fx fx-warp">
            <div class="formheader_form" >
              <div style="font-size: 17px;font-weight: 500;padding-right: 30px;">材质分组{{ index + 1 }}</div>
              <div><span>材质：</span>{{ item.mommaterial }}</div>
              <div><span>规格：</span>{{ item.formdatas[0].specification }}</div>
              <div><span>原材料利用率：</span>{{ item.materialrate || "-" }}</div>
              <div><span>切法数量：</span>{{ item.cutquantity || "-" }}</div>
              <div><span>刀口余量：</span>{{ item.Blademargin || "-" }}</div>
            </div>
           
          </el-form>
          <!-- 表格主体 -->
          <h5>生产订单</h5>
          <el-table
            :data="item.formdatas" :header-cell-style="tableHeaderColor"
            :border="true"
            header-row-class-name="table-title"
            stripe
            height="100%"
          >
            <div>
              <el-table-column
                type="index"
                fixed="left"
                width="55"
                align="center"
                label="序号"
              ></el-table-column>
              <el-table-column
                label="零件图号"
                align="center"
                prop="partsdrawingnumber"
                resizable
              ></el-table-column>
              <el-table-column
                label="零件名称"
                align="center"
                prop="partsdrawingname"
                resizable
              ></el-table-column>
              <el-table-column
                label="需求数量"
                align="center"
                prop="qty"
                resizable
              ></el-table-column>
              <el-table-column
                label="下料尺寸"
                align="center"
                prop="momcuttingsize"
                resizable
              ></el-table-column>
              <el-table-column label="落料长度" align="center" prop="blankinglength" resizable>
              </el-table-column>
              <el-table-column
                label="展开长度"
                align="center"
                prop="developedlength"
                resizable
              >
                <template slot-scope="scope">
                  {{scope.row.developedlength || "0"  }}
                </template>
              </el-table-column>
              <el-table-column label="弯管半径" align="center" prop="bendradius" resizable>
                <template slot-scope="scope">
                  {{ scope.row.bendradius || "-"  }}
                </template>
              </el-table-column>
              <el-table-column label="弯管数量" align="center" prop="bendnumber" resizable>
                <template slot-scope="scope">
                 {{ scope.row.bendnumber || "0"  }}
                </template>
              </el-table-column>
              <el-table-column label="工艺备注" align="center" prop="momprocessremarks" resizable>
              </el-table-column>
            </div>
          </el-table>
          <!-- 原材料库存 -->
          <div class="flex" style="padding: 10px 0; align-items: center">
            <div style="font-weight: 600;">原材料库存</div>
            <span style="padding-left: 20px">材质：{{ item.mommaterial }}</span>
            <span style="padding-left: 20px"
              >规格：{{ item.specification }}
            </span>
          </div>
          <div style="width: 50%; padding-bottom: 20px">
            <el-table
              :data="item.Stock" :header-cell-style="tableHeaderColor"
              :border="true"
              header-row-class-name="table-title"
              stripe
              height="200px"
              @row-click="selectRow"
              :row-class-name="tableRowClassName"
            >
              <el-table-column
                type="index"
                fixed="left" align="center"
                width="55"
                label="序号"
              ></el-table-column>
              <el-table-column
                label="长度"
                prop="stock_length" align="center"
                resizable
              ></el-table-column>
              <el-table-column
                label="数量"
                prop="stock_demand" align="center"
                resizable
              ></el-table-column>
              <el-table-column label="是否必用" prop="Is_Must" align="center" resizable>
              </el-table-column>
              <el-table-column label="是否接长" prop="momisextended" align="center" resizable>
              </el-table-column>
            </el-table>
          </div>
        </div>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="Preview = false">取消</el-button>
        <el-button type="primary" class="btncorlor" @click="toNestingInterface">确 定</el-button>
      </span>
    </el-dialog>
    <!-- 导入数据弹窗 -->
    <el-dialog
      title="原材料信息确认-弹窗"
      :visible.sync="import_popup"
      width="60%"
      center
      :close-on-click-modal="false"
      :show-close="false"
      top="4vh"
    >
      <span class="f-title-icon f-text-orna-manage">
        <i class="f-icon f-icon-page-title-administer"></i> </span
      >原材料信息确认
      <el-form :model="searchFrom" label-width="100px" class="fx fx-warp">
        <div class="searchFrom_header">
          <div class="flex">
            <div>
              <span>工号：</span>
              <span v-for="(item, index) in momjobnumbers" :key="index">{{ item}}<span v-if="index != momjobnumbers.length - 1">、</span></span
              >
            </div>
            <div>
              <span>部件图号：</span>
              <span v-for="(item, index) in mompartsdrawingnumbers" :key="index"
                >{{ item }}
                <span v-if="index != mompartsdrawingnumbers.length - 1">、</span></span>
            </div>
          </div>
          <div>
            <el-form-item>
              <div
                class="flex"
                style="
                  width: 210px;
                  align-items: center; justify-content: space-between;">
                <el-button class="btn">更新</el-button>
                <div style="margin: 0 10px">
                  <el-upload
                    action
                    :limit="1"
                    :show-file-list="false"
                    :http-request="getExcel"
                    :file-list="fileList">
                    <el-button class="btn" size="small">点击上传</el-button>
                  </el-upload>
                </div>
                <el-button class="btn" @click="download">模板下载</el-button>
              </div>
            </el-form-item>
          </div>
        </div>
      </el-form>
      <el-tabs v-model="activeName" type="card" @tab-click="handleClick">
        <el-tab-pane v-for="(item, index) in eltabList" :key="index" :label="item.lable" :name="item.name">
          <div v-if="activeName == 1" v-loading="loading" element-loading-text="加载中..." style="padding-bottom: 50px">
            <el-table :data="import_Data" height="300px" :border="true" ref="IMPORT" header-row-class-name="table-title"
              stripe @row-click="handleRowClick_import" @selection-change="(e) => handleSelectionChange_import(e)">
              <el-table-column type="selection" width="50"></el-table-column>
              <el-table-column type="index" width="55" label="序号"></el-table-column>
              <el-table-column label="材质" prop="MomMaterialQuality" resizable ></el-table-column>
              <el-table-column label="外径" prop="MomDiameter" resizable></el-table-column>
              <el-table-column label="壁厚" prop="MomWallThickness" resizable></el-table-column>
              <el-table-column label="长度" prop="MomLength" resizable></el-table-column>
              <el-table-column label="数量" prop="MomRootNumber" resizable></el-table-column>
              <el-table-column label="是否必用" prop="MomIsUse" resizable>
                <template slot-scope="scope">
                  <el-select v-model="scope.row.MomIsUse" placeholder="请选择">
                    <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value">
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column label="是否接长" prop="momisextended" resizable>
                <template slot-scope="scope">
                  <el-select v-model="scope.row.momisextended" placeholder="请选择">
                    <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value">
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
            </el-table>
            <br />
          </div>
        </el-tab-pane>
      </el-tabs>
      <span slot="footer" class="dialog-footer">
        <el-button @click="selectYCLDataclick_close">取 消</el-button>
        <el-button type="primary" @click="selectYCLDataclick">确 定</el-button>
      </span>
    </el-dialog>
    <!-- 标准工序查看-弹窗 -->
    <el-dialog title="标准工序查看-弹窗" :visible.sync="ProcessView"
      width="50%" :close-on-click-modal="false" center>
      <div class="modal_view">
        <div>典型工艺卡号:NC-260</div>
        <div>材质:SA-213T91</div>
        <div>壁厚:9.5</div>
        <div>外径:φ54</div>
        <div>工时系数:1.01</div>
      </div>
      <el-table :data="ProcessData" border style="width: 100%"
        :cell-style="{ padding: '6px 0', 'font-size': '13px' }">
        <el-table-column fixed prop="index" label="序号" width="50">
          <template slot-scope="scope">
            <span>{{ scope.$index + 1 }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="name" label="工序编码"> </el-table-column>
        <el-table-column prop="province" label="工序名称"> </el-table-column>
        <el-table-column prop="city" label="单件工时"> </el-table-column>
        <el-table-column prop="address" label="准结工时"> </el-table-column>
      </el-table>
      <span slot="footer">
        <el-button type="primary" size="small" @click="ProcessView = false">取 消</el-button>
        <el-button type="primary" size="small" @click="ProcessView = false">确定</el-button>
      </span>
    </el-dialog>
    <!-- 评价体系确认-弹窗 -->
    <el-dialog title="评价体系确认-弹窗" :visible.sync="Evaluation_system"
      width="40%" :close-on-click-modal="false" center="">
      <div class="modal_view">
        <div style="width: 50%">工号:W117528</div>
        <div style="width: 50%">部件图号:226M2211MX</div>
        <div style="width: 50%">
          评价体系:
        </div>
      </div>
      <span slot="footer">
        <el-button type="primary" size="small" @click="Evaluation_system = false">取 消</el-button>
        <el-button type="primary" size="small" @click="Evaluation_system = false" >确定</el-button>
      </span>
    </el-dialog>
    <!-- 排料过程-弹窗 -->
    <el-dialog
      title="排料过程-弹窗"
      :visible.sync="Discharging_process"
      width="50%"
      :close-on-click-modal="false"
      center
      :show-close="false">
      <div  v-loading="resultloading" element-loading-text="加载中...">
        <div class="modal_view" >
        <div style="width: 100%; color: red" v-if="resultlog_data.length==0">
          <!-- 提示：当前排料软件正在执行排料计算··· -->
          <el-button type="primary" size="small" @click="get_Material_discharge">获取排料结果</el-button>
        </div>
        <div style="width: 50%">
          工号:
          <span v-for="(item, index) in momjobnumbers" :key="index">{{ item}}
               <span v-if="index != momjobnumbers.length - 1">、</span>
          </span>
        </div>
        <div style="width: 50%;padding-bottom: 100px;">
          部件图号:
          <span v-for="(item, index) in mompartsdrawingnumbers" :key="index">{{item}} <span v-if="index!= mompartsdrawingnumbers.length - 1">、</span></span
          >
        </div>
      </div>
      <!-- <div slot="footer" style="width: 100%;display: flex;justify-content: center;">
        <el-button type="primary" size="small" @click="confirmprocess">确定</el-button>
      </div> -->
      </div>
    </el-dialog>
  </div>
</template>
<script>
import util from '@/utils/utils.js';
import {read,utils } from 'xlsx';
export default {
  components: {},
  //数据================
  props: {
    visible1: Boolean,
  },
  data() {
    return {
      disabled: true,
      Preview: false, //预览弹窗
      ProcessView: false, //标准工序查看弹窗
      ProcessData: [],    //标准工艺弹窗列表
      Evaluation_system: false, //评价体系确认弹窗
      Discharging_process: false, //排料过程弹窗
      activeName: "1",
      eltabList: [
        { lable: "手动导入", name: "1" },
        { lable: "一级库库存", name: "2" },
        { lable: "二级库库存", name: "3" },
      ],
      searchFrom: {},
      loading: false,
      addFrom: {},
      tableData: [],
      momjobnumbers: [], //工号
      mompartsdrawingnumbers: [], //部件图号
      mommaterials: [],
      arrlist: [], //数据
      import_popup: false, //导入弹窗
      import_Data: [], //导入数据弹窗列表
      import_select_Data: [],
      formdatas: {},
      options: [
        {
          value: "否",
          label: "否",
        },
        {
          value: "是",
          label: "是",
        },
      ],
      fileList: [],
      value: "",
      partorderplanids: [], //部件订单
      uuid: "",
      dischargingResult: {}, //排料结果
      materialVo: {}, //排料记录
      get_purecut_result:false, 
      formdatajson:{},   //下载json
      downloadjsonshow:false,
      resultlog_data:[],   //接收排料接口返回的日志
      resultloading:false,  //获取排料结果loading
    };
  },
  //函数================
  methods: {
     // 输入框处理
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
      // 原材料数量 长度输入 鼠标离开后
      blurnumber(scope,item) { 
        if(scope.row.stock_demand && scope.row.stock_length){
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/materialNew/addOrUpdateYCLData", {
            id:scope.row.id, //原材料id
            partplanid:item.id, //部件订单id
            mompljlbid:window.localStorage.getItem("pid"), //排料记录id
            mommaterialquality:item.mommaterial, //材质
            momspecifications:item.momdiameter+"x"+item.momwallthickness, //规格
            momlength:scope.row.stock_length, //长度
            momrootnumber:scope.row.stock_demand, //数量
            momisuse:'否', //是否必用
            momisextended:'否', //是否接长
            momoutsidediameter:item.momdiameter, //外径
            momwallthickness:item.momwallthickness, //壁厚
          }).then((res) => {
             if (res.status == 200) {
             scope.row.id=res.data;
            } else {
              this.$message.error(res.info);
            }
          });
        }
      },
    // 新增行的原材料
    addStockRow(index) {
      this.arrlist[index].Stock.push({
        id: '',
        stock_length: '',
        stock_demand: '',
        Is_Must: '否',
        momisextended: '否',
      });
    },
    // 删除行的原材料
    handleDelete(index, scope) {
      if(scope.row.id){
        this.$confirm('确定要删除吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          const loading = this.$loading({lock: true});
          this.$http.get("/api/dgmompt/dgmomgl/v1.0/materialNew/deleteYCLData?id="+scope.row.id).then((res) => {
            loading.close();
             if(res.status==200){
               this.arrlist[index].Stock.splice(scope.$index, 1);
             }else{
               this.$message.error(res.info);
             }
          });
        }).catch(() => {
          // console.log('取消删除')
        });
      }else{ 
        this.arrlist[index].Stock.splice(scope.$index, 1);
      }
    },
   tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 下载JSON文件
    downloadjson(){
      // 将JSON数据转化为字符串
      this.downloadjsonshow=true
      var jsonData_str = JSON.stringify(this.formdatajson);
      // 创建一个Blob对象
      var blob = new Blob([jsonData_str], {type: 'text/plain;charset=utf-8'});
      // 创建一个URL对象
      var url = window.URL.createObjectURL(blob);
      // 创建一个a标签
      var a = document.createElement('a');
      a.href = url;
      a.download = 'data.json';
      // 模拟用户点击下载链接
      var evt = document.createEvent('MouseEvents');
      evt.initEvent('click', true, true);
      a.dispatchEvent(evt);
      setTimeout(() => {
        this.downloadjsonshow=false
      }, 1500);
    },
  
    //请求排料服务接口
    async toNestingInterface() {
      if(this.formdatas.input.data[0].Items.length>0){
        this.saveMaterialDischargeRecord(this.materialVo);
      }else{
        this.saveMaterialDischargeRecord(this.materialVo,1);
      }
    },
    //排料按钮确认事件 
    confirmprocess() {
      this.Discharging_process = false;
      this.Preview = false; //预览弹窗
      this.import_Data = []; //导入数据弹窗列表
      this.import_select_Data = [];
      this.formdatas = {},
      this.arrlist = [];
      this.uuid = "";
      this.$emit("tubeizing-dateclick-showclick");
    },
    // 点击更新落料长度  更新按钮
    change_blankinglength(e, index) {
      if (e.blankinglength == "") {
        this.$message.warning("请输入落料长度");
        return;
      } else if (e.blankinglengthfloor == "" || e.blankinglengthceiling == "") {
        this.$message.warning("请输入落料长度范围");
        return;
      } else {
        this.arrlist[index].formdatas.forEach((item, index) => {
          if (item.blankinglength == "") {
            item.blankinglength = e.blankinglength;
          } else if (
            item.blankinglength >= e.blankinglengthfloor &&
            item.blankinglength <= e.blankinglengthceiling
          ) {
            item.blankinglength = e.blankinglength;
          }
        });
      }
    },
    // 生产订单查看按钮
    formdatas_handleClick(row) {
      this.ProcessView = true;
    },
    // 导入
    test() {
      if (this.$refs.upload.uploadFiles.length === 0) {
        this.$message.warning("没有待上传的文件");return;
      }
      this.$refs.upload.submit();
    },
    // (上传文件)
    uploadResult(res) {
      if (res.code === 500) {
        this.$message.error(res);
      } else {
        this.$message.success(res);
      }
    },
    // 模板下载
    download() {
      // window.open("/VuePages/static/word/原材料导入模板.xls");
      var link= "/clf/pailiao/static/word/ycl.xls";  //文件路径,附件名称要改成英文的
        var a=document.createElement("a");
        a.download="原材料导入模板.xls";  //原本的中文名
        a.href = link;
        a.click()
    },
    //解析excel
    analysis(file) {
      return new Promise(function (resolve, reject) {
        const reader = new FileReader();
        reader.onload = function (e) {
          const data = e.target.result;
          let datajson = read(data, { type: "binary",});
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
    getExcel(file) {
      const types = file.file.name.split(".")[1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.$message.error("格式错误！请重新选择");
        return;
      }
      this.loading=true
      this.analysis(file).then((tableJson) => {
        if (tableJson && tableJson.length > 0) {
          this.$message.success("数据导入成功！");
          //成功解析出数据
          let dataExcel = tableJson[0];
          const result = dataExcel.sheet.map((obj) => {
            return {
              MomMaterialQuality: obj["材质（必填）"],
              MomDiameter: obj["外径（必填）"],
              MomWallThickness: obj["壁厚（必填）"],
              MomLength: obj["长度（必填）"],
              MomRootNumber: obj["数量（必填）"],
              MomIsUse: obj["是否必用是/否（必填）"],
              momisextended:obj['是否接长是/否（必填）']
            };
          });
          this.import_Data = result;
          this.fileList = []; //清空数据
        }else{
          this.$message.error("数据导入失败！");
        }
        setTimeout(() => {
          this.loading=false
        }, 500);
      });
    },
    // 切换点击
    handleClick(tab, event) {
      // console.log(tab.index, event);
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
    selectDataclick() {
      this.$emit("selectclick", this.arrlist);
    },
    //
    selectYCLDataclick_close() {
      this.import_popup = false;
      this.import_Data = [];
      this.import_select_Data = [];
    },
    //原材料弹窗确认按钮
    selectYCLDataclick() {
      if (this.import_Data.length == 0) {
        this.$alert("原材料数据不能为空！", "温馨提示", {
          confirmButtonText: "确定",
          callback: (action) => {},
        });
        return;
      }
      if (this.import_select_Data.length == 0) {
        this.$alert("请选择原材料数据！", "温馨提示", {
          confirmButtonText: "确定",
          callback: (action) => {},
        });
        return;
      }
      let arrlist = this.arrlist;
      let type = false;
      arrlist.forEach((item, index) => {
        let arr = [];
        this.import_select_Data.forEach((item1, index) => {
          let specification = item1.MomDiameter + "x" + item1.MomWallThickness;
          if ( item.specification == specification &&item1.MomMaterialQuality == item.mommaterial) {
            type = true;
            arr.push({
              stock_length: item1.MomLength,
              stock_demand: item1.MomRootNumber,
              Is_Must: item1.MomIsUse,
              momisextended: item1.momisextended,  //0否  1是
            });
            return true;
          }
        });
        arrlist[index].Stock = arr;
      });
      if (type == false) {
        this.$alert("无法匹配到的材质规格数据!", "温馨提示", {
          confirmButtonText: "确定",
          callback: (action) => {},
        });
        return;
      } else {
        this.arrlist = arrlist;
        this.import_popup = false;
        this.import_Data = [];
        this.import_select_Data = [];
      }
    },
  
    loadData() {
      // 1、localStorage 取值 + 容错解析，防止 null / 格式错误报错
      const rawSelect = window.localStorage.getItem("selectlist");
      const rawYuanCai = window.localStorage.getItem("yuancail_data");
      const selectList = rawSelect ? JSON.parse(rawSelect) : [];
      const yuanCailData = rawYuanCai ? JSON.parse(rawYuanCai) : [];
      window.localStorage.removeItem("selectlist");
      // 定义收集数组
      const partOrderPlanIds = [];
      const momJobNumbers = [];
      const momPartsDrawingNumbers = [];
      const groupMap = new Map(); // key: 材质+规格 字符串，value: 同规格数组
      const allItemList = [];
      // 2、一次循环：计算规格 + 分组存入Map，避免双重循环
      selectList.forEach(item => {
        const spec = `${item.momdiameter}x${item.momwallthickness}`;
        const materialKey = `${item.mommaterial}${spec}`;
        item.specification = spec;
        item.formdatas = [];
        item.Stock = [];
        // 收集需要去重的ID、编号
        partOrderPlanIds.push(item.partorderplanid);
        momJobNumbers.push(item.jobnumber);
        momPartsDrawingNumbers.push(item.partsdrawingnumber);
        // 初始化固定默认字段
        Object.assign(item, {
          materialrate: "0.95",
          cutquantity: "",
          Blademargin: "10",
          blankinglength: "",
          blankinglengthfloor: "",
          blankinglengthceiling: "",
          leftslopeform: "",
          leftslopecorner: "",
          rightslopeform: "",
          rightslopecorner: "",
        });
        // 存入分组Map
        if (!groupMap.has(materialKey)) groupMap.set(materialKey, []);
        groupMap.get(materialKey).push(item);
        allItemList.push(item);
      });
      // 3、同材质同规格互相匹配填充 formdatas（替代双重forEach）
      allItemList.forEach(item => {
        const currentKey = `${item.mommaterial}${item.specification}`;
        const sameGroupList = groupMap.get(currentKey) || [];
        sameGroupList.forEach(item2 => {
          item.formdatas.push({
            mommaterialclasses: item2.mommaterialclasses,
            cid: item2.cid,
            momJobNumber: item.jobnumber,
            momComponentDrawingNo: item.partsdrawingnumber,
            momComponentOrderId: item.partorderplanid,
            mommaterial: item2.mommaterial,
            partsdrawingnumber: item2.componentdrawingnumber,
            partsdrawingname: item2.componentdrawingname,
            specification: `${item2.momdiameter}x${item2.momwallthickness}`,
            materialrate: "",
            qty: item2.qty,
            momcuttingsize: item2.momcuttingsize,
            cutquantity: "",
            blankinglength: item2.momcuttingsize,
            developedlength: "",
            bendradius: item.mombendradius,
            bendnumber: item.mombendnumber,
            momprocessremarks: item.momprocessremarks,
            leftslopeform: "",
            leftslopecorner: "",
            rightslopeform: "",
            rightslopecorner: "",
          });
        });
      });

      // 4、按材质规格去重，只保留每组第一条
      const existKeySet = new Set();
      const uniqueMaterialList = [];
      allItemList.forEach(item => {
        const key = `${item.mommaterial}${item.specification}`;
        if (!existKeySet.has(key)) {
          existKeySet.add(key);
          uniqueMaterialList.push(item);
        }
      });
      this.arrlist = uniqueMaterialList;

      // 5、原材料库存赋值
      if (yuanCailData.length && this.arrlist.length) {
        this.arrlist[0].Stock = yuanCailData.map(item => ({
          id: item.id,
          stock_length: item.momlength,
          stock_demand: item.momrootnumber,
          Is_Must: item.momisuse,
          momisextended: item.momisextended || "否",
        }));
      }

      // 数组自动去重赋值
      this.partorderplanids = [...new Set(partOrderPlanIds)];
      this.momjobnumbers = [...new Set(momJobNumbers)];
      this.mompartsdrawingnumbers = [...new Set(momPartsDrawingNumbers)];
    },
    // 默认事件，无需改动
    selectRow(row) {
      this.selectID = row.id;
      this.$refs.ELTABLE.toggleRowSelection(row, true);
    },
    tableRowClassName({ row, rowIndex }) {
      if (row.id === this.selectID) {
        return "select-bg";
      }
      return "";
    },
    cancel() {
      this.$emit("update:visible1", false);
       this.$emit("updatevisible1", '');
    },
   
    //预览
    async save() {
      for (let index = 0; index < this.arrlist.length; index++) {
        const item = this.arrlist[index];
        for (let index2 = 0; index2 < item.Stock.length; index2++) {
          const item2 = item.Stock[index2];
          if(!item2.stock_length){ 
            this.$message.error(`请填写材质分组${index + 1}，原材料库存列表的第${index2 + 1}行长度`);
            return;
          }
          if(!item2.stock_demand){ 
            this.$message.error(`请填写材质分组${index + 1}，原材料库存列表的第${index2 + 1}行数量`);
            return;
          }
        }
        
      }
      // 常量提取，避免重复定义
      const POSITIVE_INT_REG = /^\+?[1-9][0-9]*$/; // 正整数正则
      const EXCLUDE_MATERIAL_CLASS = ['短管接头', '工艺收口管', '大管接头', '短管油包管'];
      const pid = window.localStorage.getItem("pid") || "";
      this.uuid = util.generateuuid();

      // 校验收集容器
      const validateErr = {
        rateEmptyGroups: [],     // 利用率为空的分组
        cutQtyErrGroups: [],     // 切法数量非法分组
        bladeMarginErrGroups: [] // 刀口余量小于1分组
      };

      // 一次性遍历，同时做校验 + 收集组装所需数据，避免两次循环
      const formDataList = [];
      this.arrlist.forEach((item, index) => {
        const groupName = `材质分组${index + 1}`;

        // 1. 原材料利用率为空校验
        if (item.materialrate === "") {
          validateErr.rateEmptyGroups.push(groupName);
          return;
        }
        // 2. 切法数量为空 / 非正整数校验
        if (item.cutquantity === "" || !POSITIVE_INT_REG.test(item.cutquantity)) {
          validateErr.cutQtyErrGroups.push(groupName);
          return;
        }
        // 3. 刀口余量小于1校验
        if (Number(item.Blademargin) < 1) {
          validateErr.bladeMarginErrGroups.push(groupName);
          return;
        }

        // 收集当前分组有效数据
        const itemData = {
          item,
          cutQuantity: item.cutquantity,
          bladeMargin: item.Blademargin,
          materialRate: item.materialrate,
          material: item.mommaterial,
          spec: item.specification,
          items: [],
          stock: []
        };

        // 填充明细Items
        item.formdatas.forEach(detail => {
          if (item.mommaterial === detail.mommaterial && !EXCLUDE_MATERIAL_CLASS.includes(detail.mommaterialclasses)) {
            itemData.items.push({
              figure_number: detail.partsdrawingnumber,
              ID: detail.cid,
              item_length: detail.blankinglength,
              item_demand: detail.qty,
              momcuttingsize: detail.momcuttingsize
            });
          }
        });

        // 填充库存Stock
        item.Stock.forEach(stockItem => {
          itemData.stock.push({
            stock_length: stockItem.stock_length,
            stock_demand: stockItem.stock_demand,
            Is_Must: stockItem.Is_Must === "是" ? "0" : "1"
          });
        });

        formDataList.push(itemData);
      });

      // ===================== 统一校验弹窗提示 =====================
      if (validateErr.rateEmptyGroups.length) {
        this.$message.error({
          title: "温馨提示",
          message: `${validateErr.rateEmptyGroups.join("、")}：原材料利用率不能为空！`
        });
        return;
      }
      if (validateErr.cutQtyErrGroups.length) {
        this.$message.error({
          title: "温馨提示",
          message: `${validateErr.cutQtyErrGroups.join("、")}：切法数量不能为空且必须为大于0的正整数！`
        });
        return;
      }
      if (validateErr.bladeMarginErrGroups.length) {
        this.$message.error({
          title: "温馨提示",
          message: `${validateErr.bladeMarginErrGroups.join("、")}：刀口余量不能小于1！`
        });
        return;
      }

      // ===================== 组装预览用 formdata =====================
      const formdata = {
        input: {
          Plan_Id: pid,
          Cutting_type_number: "",
          Grouping_number: "40",
          Blademargin: "",
          data: []
        }
      };

      if (formDataList.length) {
        // 取全局最小切法数量、最小刀口余量（修复原 Math.min 单值无意义BUG）
        const allCutQty = formDataList.map(d => Number(d.cutQuantity));
        const allBladeMargin = formDataList.map(d => Number(d.bladeMargin));
        formdata.input.Cutting_type_number = Math.min(...allCutQty);
        formdata.input.Blademargin = Math.min(...allBladeMargin);

        // 填充每一组数据
        formDataList.forEach(d => {
          formdata.input.data.push({
            material: d.material,
            specifications: d.spec,
            Target_Util_Rate: d.materialRate,
            Items: d.items,
            Stock: d.stock
          });
        });
      }

      this.formdatas = formdata;
      this.formdatajson = formdata;
      this.Preview = true;

      // ===================== 组装后端提交 materialVo =====================
      const materialVo = {
        materialsDischarger: [],
        layoutDetailses: [],
        materialDischargeRecord: {}
      };
      const momMaterialRateArr = [];
      const momDischargerArr = [];

      this.arrlist.forEach(item => {
        momMaterialRateArr.push(item.materialrate);
        momDischargerArr.push(item.cutquantity);

        // 原材料库存数据
        item.Stock.forEach(stockItem => {
          materialVo.materialsDischarger.push({
            id: util.generateuuid(),
            mompljlbid: pid,
            momMaterialQuality: item.mommaterial,
            momSpecifications: item.specification,
            momLength: stockItem.stock_length,
            momRootNumber: stockItem.stock_demand,
            momIsUse: stockItem.Is_Must,
            momisextended: stockItem.momisextended
          });
        });

        // 排版明细数据
        item.formdatas.forEach(detail => {
          materialVo.layoutDetailses.push({
            mommaterialclasses: detail.mommaterialclasses,
            id: util.generateuuid(),
            mompljlbid: pid,
            momjobnumber: detail.momJobNumber,
            momcomponentdrawingno: detail.momComponentDrawingNo,
            mompartname: detail.partsdrawingname,
            momdemandquantity: detail.qty,
            momcuttingsize: detail.momcuttingsize,
            momproductionorderid: detail.cid,
            mommaterialquality: item.mommaterial,
            momspecifications: item.specification,
            momblankinglength: detail.blankinglength,
            momdevelopedlength: detail.developedlength,
            mombendnumber: detail.bendnumber,
            momprocessremarks: detail.momprocessremarks,
            momcutquantity: item.cutquantity,
            mommaterialrate: item.materialrate,
            momcomponentorderid: detail.momComponentOrderId,
            mombendradius: detail.bendradius,
            mompartsdrawingnumber: detail.partsdrawingnumber
          });
        });
      });

      // 排料主记录
      materialVo.materialDischargeRecord = {
        momComponentDrawingNo: this.mompartsdrawingnumbers.join(","),
        momMaterialRate: momMaterialRateArr.join(","),
        momJobNumber: this.momjobnumbers.join(","),
        id: pid,
        momComponentOrderId: this.partorderplanids.join(",")
      };

      this.materialVo = materialVo;
    },
    // 定时请求排料记录返回结果
    get_Material_discharge(){
      this.resultloading=true
        this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/getResult?planId="+window.localStorage.getItem("pid")).then((res) => {
        this.resultloading=false
          if(res.status==200){
            this.$message.success({  title: '排料成功', message: res.info});
            this.confirmprocess()
            window.localStorage.removeItem("yuancail_data");
            window.localStorage.removeItem("pid");
          }
      });
    },
    //保存排料记录
    async saveMaterialDischargeRecord(materialVo,show) {
      const loading = this.$loading({
                lock: true,
                text: "提交中...",
                spinner: "el-icon-loading",
            });
        // 传输给后端接口的数据
      let res = await fetch( "/api/dgmompt/dgmomgl/v1.0/Material/saveMaterialRecord", { 
          method: "post",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify(materialVo),
        });
      
      res.json().then((data) => {
         if(show&&data.status==200){
          loading.close();
            this.$notify.success({  title: '成功', message: '数据已保存至数据库，因为这是短管接头或者工艺收口管以及大管接头，所以并没有提交到第三方排料软件'});
          }
          if(data.status==200){
            if(!show){
                this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/sendDischargeData/"+window.localStorage.getItem("pid"),JSON.stringify(this.formdatas)).then((res2) => {
                // console.log('传输排料软件接口',res);
                  if(res2.status==200){
                    this.Discharging_process = true;
                    loading.close();
                  }else{
                    this.$message.error({  title: '错误', message: res2.info});
                  }
              });
            }
          }else{
            loading.close();
            this.$message.error({  title: '错误', message: data.info});
          }
      });
    },
  },
  computed: {},
  //周期================
  created() {
    this.uuid = util.generateuuid();
  },
  mounted() {
  },
  destroy() {},
};
</script>
<style>
.flex {
  display: flex;
}
/* 样式  */
.modal_view {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
}
.modal_view > div {
  width: 33%;
  padding-bottom: 14px;
}
.formheader_form > div >span{
  font-weight: 600;
}
.formheader_form > div {
  display: flex;
  align-items: center;
  padding-right: 20px;
}

.formheader_form {
  width: 100%;
  display: flex;
  align-items: center;
}

.searchFrom_header > div > div {
  padding-right: 10px;
}

.searchFrom_header {
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  border-bottom: 1px solid #dedada;
  margin: 10px 0;
  padding: 10px 0;
}


</style>