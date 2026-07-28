<template>
  <div>
    <!-- 搜索栏-->
    <div class=" f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
      <div class="fx fx-evenlen" style="width: 100%;">
        <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
          <div class="flex header_view">
            <div>
              车间：
              <el-select style="width: 180px" v-model="queryVo.momcjid" clearable @change="search_change" size="mini"
                placeholder="车间">
                <el-option v-for="item in tslxList" :key="item.id" :label="item.momfactoryname" :value="item.id">
                </el-option>
              </el-select>
            </div>
            <div>
              部件类型：
              <el-select style="width: 180px" v-model="queryVo.mombjlxid" @change="search_change()" clearable
                size="mini" placeholder="部件类型">
                <el-option v-for="item in queryPartTypedata" :key="item.id" :label="item.momparttype" :value="item.id">
                </el-option>
              </el-select>
            </div>
            <div>
              在制品形式：
              <el-select style="width: 180px" v-model="queryVo.momzzpxs" @change="search_change()" clearable size="mini"
                placeholder="在制品形式">
                <el-option label="机焊后管圈" value="0"></el-option>
                <el-option label="弯管后管圈" value="1"></el-option>
                <el-option label="装配管屏" value="2"></el-option>
                <el-option label="热处理管屏" value="3"></el-option>
                <el-option label="水压管屏" value="4"></el-option>
                <el-option label="油包管屏" value="5"></el-option>
                <el-option label="备料管段" value="6"></el-option>
              </el-select>
            </div>
          </div>
        </el-form>
        <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center;">
            <el-button size="small" @click="search_change">筛选</el-button>
            <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
              <span class="icon iconfont">&#xe6b1;</span>
            </button>
          </div>
        </div>
      </div>

    </div>
    <div class="main-table">
    <!-- 主页表格 -->
    <div >
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>特殊检测配置</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" @click="inspectclick(1)">新增</el-button>
          <el-button size="small" :disabled="selectData.length == 0" @click="inspectclick(2)">编辑</el-button>
          <el-button size="small" style="border: 1px solid red;background-color: red;" :disabled="selectData.length == 0"
            @click="inspectclick(3)">删除</el-button>
        </div>
      </div>
      <!-- 表格主体  -->
      <div class="table-body fx-fill">
        <VTable :isBorder="true" :handleRow="true" isType="selection" :Singlerow="true" :columns="columns" ref="multipleTable" height="36vh" :table-data="tableData"
          @checkbox-change="handleRowClick" @handleRowClick="handleRowClick" :isPagination="isPagination"
          @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
          @selection-change="handleSelectionChange">
          <template slot="momjcle" slot-scope="{ row }">
            <span v-if="row.momjcle == '0'">壁厚检测</span>
            <span v-if="row.momjcle == '1'">弯管检测</span>
            <span v-if="row.momjcle == '2'">硬度检查</span>
          </template>
          <template slot="momzzpxs" slot-scope="{ row }">
            <span v-if="row.momzzpxs == '0'">机焊后管圈</span>
            <span v-if="row.momzzpxs == '1'">弯管后管圈</span>
            <span v-if="row.momzzpxs == '2'">装配管屏</span>
            <span v-if="row.momzzpxs == '3'">热处理管屏</span>
            <span v-if="row.momzzpxs == '4'">水压管屏</span>
            <span v-if="row.momzzpxs == '5'">油包管屏</span>
            <span v-if="row.momzzpxs == '6'">备料管段</span>
          </template>
          <template slot="momcreateeditcreatedon" slot-scope="{ row }">
            <span>{{ row.momcreateeditcreatedon ? row.momcreateeditcreatedon.substring(0, 16) : "-" }}</span>
          </template>
          <template slot="momcreateeditlastchangedon" slot-scope="{ row }">
            <span>{{ row.momcreateeditlastchangedon ? row.momcreateeditlastchangedon.substring(0, 16) : "-" }}</span>
          </template>
        </VTable>
      </div>
    </div>
    <!-- 明细 -->
    <div style="padding-bottom: 20px; width: 98%; margin: auto">
      <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-bill">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>壁厚检测明细</h4>
        </div>
      </div>
      <!-- 表格主体 -->
      <div v-loading="loading" element-loading-text="加载中...">
        <el-table :data="material_detail" :border="true" height="38vh" ref="ELTABLE1"
          :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
          <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
          <el-table-column align="center" label="材质" prop="mommommaterial" resizable></el-table-column>
          <el-table-column align="center" label="规格" prop="momgg" resizable>
            <template slot-scope="{row}">
              <span>{{ row.momgg || "-" }}</span>
            </template>
          </el-table-column>
          <el-table-column align="center" label="工号" prop="momjobnumber" resizable>
            <template slot-scope="{row}">
              <span>{{ row.momjobnumber || "-" }}</span>
            </template>
          </el-table-column>
          <el-table-column align="center" label="部件图号" prop="mompartsdrawingnumber" resizable>
            <template slot-scope="{row}">
              <span>{{ row.mompartsdrawingnumber || "-" }}</span>
            </template>
          </el-table-column>
          <el-table-column align="center" label="抽检根数" prop="momcjgs" resizable>
          </el-table-column>
          <el-table-column align="center" label="检查上限" prop="jcsx" resizable>
          </el-table-column>
          <el-table-column align="center" label="检查下限" prop="jcxx" resizable>
          </el-table-column>
          <el-table-column align="center" label="补偿值" prop="bcz" resizable>
          </el-table-column>
          <el-table-column align="center" label="抽检比例" prop="momcjbl" resizable>
            <template slot-scope="{row}">
              <span>{{ row.momcjbl || "-" }}</span><span v-if="row.momcjbl">%</span>
            </template>
          </el-table-column>
          <el-table-column align="center" label="操作" prop="qcResult" width="100">
            <template slot-scope="scope">
              <el-button style="border: 1px solid red;background-color: red;" size="mini"
                @click.stop="detail_del(scope)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
  
      </div>
    </div>
    </div>
    <!-- 弹窗 新增  修改 -->
    <modals ref="modalrenwu" :button_show="button_show" :modal_title="resulttitle" :disabled="disabled" save_title="确 定"
      @cancellation="cancellation_renwu" @save="saveclick" top="4vh" modal_width="95%">
      <el-form size="small" label-width="80px">
        <div style="width: 100%;margin: auto;">
          <div class="flex" style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;">
            <div class="flex header_view">
              <div style="font-size: 16px;font-weight: 600;">基础信息</div>
              <div>
                <span>检测类型：<span style="color: red;">*</span></span>
                <el-select style="width: 140px" v-model="addupdate.momjcle" size="mini" placeholder="检测类型">
                  <el-option label="壁厚检测" value="0"></el-option>
                  <el-option label="弯管检测" value="1"></el-option> 
                  <el-option label="硬度检查" value="2"></el-option>
                </el-select>
              </div>
              <div>
                <span>车间：<span style="color: red;">*</span></span>
                <el-select style="width: 140px" filterable v-model="addupdate.momcjid" size="mini" placeholder="车间">
                  <el-option v-for="item in tslxList" :key="item.id" :label="item.momfactoryname" :value="item.id">
                  </el-option>
                </el-select>
              </div>
              <div>
                <span>部件类型：<span style="color: red;">*</span></span>
                <el-select style="width: 140px" filterable v-model="addupdate.mombjlxid" size="mini" placeholder="部件类型">
                  <el-option v-for="item in queryPartTypedata" :key="item.id" :label="item.momparttype"
                    :value="item.id">
                  </el-option>
                </el-select>
              </div>
              <div>
                <span>在制品形式：<span style="color: red;">*</span></span>
                <el-select style="width: 140px" filterable v-model="addupdate.momzzpxs" size="mini" placeholder="在制品形式">
                  <el-option label="机焊后管圈" value="0"></el-option>
                  <el-option label="弯管后管圈" value="1"></el-option>
                  <el-option label="装配管屏" value="2"></el-option>
                  <el-option label="热处理管屏" value="3"></el-option>
                  <el-option label="水压管屏" value="4"></el-option>
                  <el-option label="油包管屏" value="5"></el-option>
                  <el-option label="备料管段" value="6"></el-option>
                </el-select>
              </div>
              <div>
                <span>工序编码：<span style="color: red;">*</span></span>
                <el-select style="width: 280px" filterable v-model="addupdate.momgxxxid" size="mini"
                  placeholder="工序/工序名称">
                  <el-option v-for="item in queryStandardProcessdata" :key="item.id" :label="item.momprocesscode"
                    :value="item.id">
                  </el-option>
                </el-select>
              </div>
              <div>
                <span>默认比例(%)：<span style="color: red;">*</span></span>
                <el-input style="width: 130px" type="number"
                  oninput="if(isNaN(value)) { value = parseFloat(value) } if(value.indexOf('.')>0){value=value.slice(0,value.indexOf('.')+3)}"
                  v-model="addupdate.mrbl" clearable placeholder="默认比例" size="mini"></el-input>
              </div>
            </div>
          </div>

          <!-- 规则配置 -->
          <div class="flex"
            style="width: 100%;justify-content: space-between;border-bottom: 1px solid #cfcdcd;align-items: center;">
            <div class="bujian_headers" style="border-top: none;border-bottom: none;margin-bottom: 0;">
              <div style="font-size: 16px;font-weight: 600;padding-right: 20px;">规则配置</div>
            </div>
            <div class="flex">
              <el-button type="danger" size="mini" @click.stop="addFilmreviewData">新增</el-button>
            </div>
          </div>
          <div>
            <div>
              <el-table :data="FilmreviewData" ref="PieceDetailss" :height="tableHeight" :header-cell-style="tableHeaderColor"
                highlight-current-row tooltip-effect="dark" border
                :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column align="center" type="index" label="序号" width="50">
                </el-table-column>
                <el-table-column align="center" prop="WELD_JOINT_TYPE" label="工号">
                  <template slot-scope="{row,$index}">
                    <el-select style="width: 100%" @change="momjobnumber_change(row, $index)" filterable
                      v-model="row.momjobnumber" size="mini" placeholder="工号">
                      <el-option v-for="(item, index) in momjobnumberList" :key="index" :label="item.momjobnumber"
                        :value="item.momjobnumber">
                      </el-option>
                    </el-select>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="WELD_JOINT_TYPE" label="部件图号">
                  <template slot-scope="{row,$index}">
                    <el-select style="width: 100%" @focus="momjobnumberfocus(row, $index)" filterable
                      v-model="row.mompartsdrawingnumber" size="mini" placeholder="部件图号">
                      <el-option v-for="(item, index) in row.mompartsdrawingnumberList" :key="index"
                        :label="item.mompartsdrawingnumber" :value="item.mompartsdrawingnumber">
                      </el-option>
                    </el-select>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="WELD_JOINT_TYPE" label="材质">
                  <template slot-scope="{row}">
                    <el-select style="width: 100%" filterable v-model="row.mommommaterial" size="mini" placeholder="材质">
                      <el-option v-for="(item, index) in queryMaterialdata" :key="index" :label="item.mommaterial"
                        :value="item.mommaterial">
                      </el-option>
                    </el-select>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="momwj" label="外径">
                  <template slot-scope="{row}">
                    <el-input style="width:100%" maxlength="4" size="mini"
                      oninput="if(isNaN(value)) { value = parseFloat(value) } if(value.indexOf('.')>0){value=value.slice(0,value.indexOf('.')+2)}"
                      v-model="row.momwj" placeholder="外径"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="mombh" label="壁厚">
                  <template slot-scope="{row}">
                    <el-input style="width:100%" maxlength="4" size="mini"
                      oninput="if(isNaN(value)) { value = parseFloat(value) } if(value.indexOf('.')>0){value=value.slice(0,value.indexOf('.')+2)}"
                      v-model="row.mombh" placeholder="壁厚"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="momgg" label="规格">
                  <template slot-scope="{row}">
                    <span v-if="row.momwj != ''">φ{{ row.momwj }}</span>
                    <span v-if="row.mombh != ''">×{{ row.mombh }}</span>
                  </template>
                </el-table-column>
                <!-- 主表，mrbl  默认比例           明细表，jcsx  检测上限，jcxx  检测下限 -->
                <el-table-column align="center" prop="bcz" label="补偿值">
                  <template slot-scope="{row}">
                    <el-input style="width:100%" maxlength="5" size="mini" v-model="row.bcz" placeholder="补偿值"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="momcjbl" label="检测上限">
                  <template slot-scope="{row}">
                    <el-input style="width:100%" maxlength="5" size="mini"
                      oninput="if(isNaN(value)) { value = parseFloat(value) } if(value.indexOf('.')>0){value=value.slice(0,value.indexOf('.')+3)}"
                      v-model="row.jcsx" placeholder="检测上限"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="momcjbl" label="检测下限">
                  <template slot-scope="{row}">
                    <el-input style="width:100%" maxlength="5" size="mini"
                      oninput="if(isNaN(value)) { value = parseFloat(value) } if(value.indexOf('.')>0){value=value.slice(0,value.indexOf('.')+3)}"
                      v-model="row.jcxx" placeholder="检测下限"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" prop="momcjbl" label="抽检比例(%)">
                  <template slot-scope="{row}">
                    <el-input style="width:100%" size="mini" maxlength="3" v-model.number="row.momcjbl"
                      placeholder="抽检比例"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" label="抽检根数">
                  <template slot-scope="{row}">
                    <el-input style="width:100%" size="mini" maxlength="4" v-model.number="row.momcjgs"
                      placeholder="抽检根数"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" width="100" label="操作">
                  <template slot-scope="scope">
                    <el-button style="border: 1px solid red;background-color: red;" size="mini"
                      @click.stop="del_FilmreviewData(scope)">删除</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>
        </div>
      </el-form>
    </modals>

  </div>
</template>

<script>

import modals from '@/components/modal/modal.vue';
import util from '@/utils/utils.js';
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: 'HomeView',
  components: {
    modals, VTable,
  },
  data() {
    return {
      // 新增 修改提交的参数
      addupdate: {
        momgxxxid: '',
        momcjid: '',
        momzzpxs: '',
        mombjlxid: '',
        momjcle: '',
        mrbl: ''  //默认比例

      },
      showAll: true,   //收起/展开图标
      resulttitle: '',   //弹窗标题
      button_show: true,   //是否开启弹窗底部按钮
      FilmreviewData: [],  //弹窗明细数据
      momjobnumberList: [],
      mompartsdrawingnumberList: [],
      declarantTime: [],  //报检筛选日期
      Datatemplate_data: [],
      queryPartTypedata: [],   //部件类型下拉数据
      queryStandardProcessdata: [],   //工序下拉数据
      queryMaterialdata: [],   //材质下拉数据
      tslxList: [],  //车间下拉数据
     
      handleRowClickdata: {},   //主列表行点击数据
      // 主列表筛选条件
      queryVo: {
        momcjid: '',   //车间
        mombjlxid: '',   //部件类型
        momzzpxs: '',   //在制品形式
      },
      material_detail: [],  //壁厚检测明细
      tableData: [],   //主列表数据
      selectData: [],   //主列表选中的数据
      columns: [
        {
          label: "抽检类型",
          slot: "momjcle",
          align: "center",
        },
        {
          label: "车间",
          prop: "momfactoryname",
          align: "center",
        },
        {
          label: "部件类型(质量)",
          prop: "momparttype",
          align: "center",
        },
        {
          label: "在制品形式",
          slot: "momzzpxs",
          align: "center",
        },
        {
          label: "硬度检测工序编码",
          prop: "momprocesscode",
          align: "center",
        },
        {
          label: "壁厚检测工序名称",
          prop: "momprocessname",
          align: "center",
        },
        {
          label: "默认比例(%)",
          width: '100',
          prop: "mrbl",
          align: "center",
        },
        {
          label: "创建人",
          width: '100',
          prop: "momcreateeditcreatedby",
          align: "center",
        },
        {
          label: "创建时间",
          slot: "momcreateeditcreatedon",
          align: "center",
        },
        {
          label: "更新人",
          width: '100',
          prop: "momcreateeditlastchangedby",
          align: "center",
        },
        {
          label: "更新时间",
          slot: "momcreateeditlastchangedon",
          align: "center",
        },
      ],
      disabled: false,   //按钮禁用
      loading: false,
      tableHeight: '',
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 10,
        pageSizeOptions: [10, 20, 30, 50, 100],
        total: 0,
      },

    }
  },
  computed: {

  },
  watch: {

  },
  mounted() {
     window.onresize = () => {
        return (() => {
          this.tableHeight = window.innerHeight - 340+'px'
        })()
      }
  },
  created() {
    this.tableHeight = window.innerHeight - 340+'px'
    this.loadData();   //获取主页面数据
    this.get_queryStandardProcess();  //获取工序下拉数据
    this.get_queryCj();   //获取车间数据
    this.get_queryPartType(); //获取部件类型数据
    this.get_queryMaterial();  //获取材质数据

  },
  methods: {
    // 部件图号获取焦点 请求数据
    momjobnumberfocus(row, index) {
      this.findMomPartsdrawingnumberQX(row.momjobnumber, index)
    },
    // 选择工号
    momjobnumber_change(row, index) {
      row.mompartsdrawingnumber = ''
      row.mompartsdrawingnumberList = []
      this.findMomPartsdrawingnumberQX(row.momjobnumber, index)

    },
    // 查询部件图号
    findMomPartsdrawingnumberQX(momjobnumber, index) {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findMomPartsdrawingnumberQX", {
        momjobnumber: momjobnumber
      }).then((res) => {
        if (res.status == 200 && res.data.code == 200) {
          this.FilmreviewData.forEach((item, indexs) => {
            if (index == indexs) {
              item.mompartsdrawingnumberList = res.data.data
            }
          })
          this.$forceUpdate()
        } else {
          this.$message.error({ message: res.msg });
        }
      });
    },
    // 查询工号
    findMomJobnumberQX() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findMomJobnumberQX", {}).then((res) => {
        if (res.status == 200 && res.data.code == 200) {
          this.momjobnumberList = res.data.data
        } else {
          this.momjobnumberList = []
          this.$message.error({ message: res.msg });
        }
      });
    },
    // 明细数据列表删除事件
    detail_del(scope) {
       let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/deleteWallThicknessMX", { id: scope.row.id }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200 && res.data.code == 200) {
          this.$message.success({ message: '删除成功！' });
          this.material_detail.splice(scope.$index, 1)
        } else {
          this.material_detail = []
          this.$message.error({ message: res.msg });
        }
      });
    },
    // 删除主表信息
    del_MainTable() {
       let loadingInstance = this.$Loading.service();
      let ids = []
      this.selectData.forEach(item => { ids.push(item.id) })
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/deleteWallThicknessZB", { id: ids.join(",") }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200 && res.data.code == 200) {
          this.isPagination.pageNumber = 1
          this.$message({ type: 'success', message: '删除成功!' });
          this.loadData()
        } else {
          this.$message.error({ message: res.msg });
        }
      });
    },
    // 删除规则
    del_FilmreviewData(scope) {
      this.FilmreviewData.splice(scope.$index, 1)
    },

    // 新增规则
    addFilmreviewData() {
      let FilmreviewData = [{
        momjobnumber: '',
        mompartsdrawingnumber: '',
        mommommaterial: '',  //材质
        momwj: '',   //外径
        mombh: '',   //壁厚
        momgg: '',   //规格
        momcjbl: '',  //抽检比例
        momcjgs: '',   //抽检根数
        jcsx: '',  //检测上线  
        jcxx: '',  //检测下限
        bcz: ''  //补偿值
      }]
      this.FilmreviewData = this.FilmreviewData.concat(FilmreviewData)
    },
    // 筛选
    search_change() {
      this.isPagination.pageNumber = 1
      this.loadData()
    },
    // 获取材质下拉数据
    get_queryMaterial() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/queryMaterial", {}).then((res) => {
        if (res.status == 200 && res.data.code == 200) {
          this.queryMaterialdata = res.data.data
        } else {
          this.queryMaterialdata = []
        }
      });
    },
    // 获取工序下拉数据
    get_queryStandardProcess() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/queryStandardProcess", {}).then((res) => {
        if (res.status == 200 && res.data.code == 200) {
          if (res.data.data.length > 0) {
            res.data.data.forEach(item => {
              item.momprocesscode = item.momprocesscode + '/' + item.momprocessname
            })
          }
          this.queryStandardProcessdata = res.data.data
        } else {
          this.queryStandardProcessdata = []
        }
      });
    },
    // 获取部件类型下拉数据
    get_queryPartType() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/queryPartType", {}).then((res) => {
        if (res.status == 200 && res.data.code == 200) {
          this.queryPartTypedata = res.data.data
        } else {
          this.queryPartTypedata = []
        }
      });
    },
    // 获取车间下拉数据
    get_queryCj() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/queryCj", {}).then((res) => {
        if (res.status == 200 && res.data.code == 200) {
          this.tslxList = res.data.data
        } else {
          this.tslxList = []
        }
      });
    },
    // 获取子表数据数据
    get_findWallThicknessMxDataList() {
       let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findWallThicknessMxDataList", { id: this.selectData[0].id }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200 && res.data.code == 200) {
          this.material_detail = res.data.data
        } else {
          this.material_detail = []
          this.$message.error({ message: res.msg });
        }
      });
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },

    // 探伤任务弹窗取消
    cancellation_renwu() {
      this.addupdate.mombjlxid = ''
      this.addupdate.momcjid = ''
      this.addupdate.momgxxxid = ''
      this.addupdate.momjcle = ''
      this.addupdate.momzzpxs = ''
      this.addupdate.mrbl = ''
      this.FilmreviewData = []
      this.$refs.modalrenwu.handchange(false);

    },
    // 表单填写弹窗确定
    saveclick() {
      if (this.addupdate.momjcle == "") {
        this.$message({ type: "error", message: "请选择检测类型！" }); return
      }
      if (this.addupdate.momcjid == "") {
        this.$message({ type: "error", message: "请选择车间！" }); return
      }
      if (this.addupdate.mombjlxid == "") {
        this.$message({ type: "error", message: "请选择部件类型！" }); return
      }
      if (this.addupdate.momzzpxs == "") {
        this.$message({ type: "error", message: "请选择在制品形式！" }); return
      }
      if (this.addupdate.momgxxxid == "") {
        this.$message({ type: "error", message: "请选择工序编码！" }); return
      }
      if (this.addupdate.mrbl == "") {
        this.$message({ type: "error", message: "请填写默认比例！" }); return
      }
      if (this.addupdate.mrbl > 100) {
        this.$message({ type: "error", message: "默认比例不能大于100！" }); return
      }
      for (let index = 0; index < this.FilmreviewData.length; index++) {
        if (this.FilmreviewData[index].mommommaterial != "" || this.FilmreviewData[index].momwj != "" || this.FilmreviewData[index].mombh != "" || this.FilmreviewData[index].momcjbl != "" || this.FilmreviewData[index].momcjgs != "") {
          // if(this.FilmreviewData[index].mommommaterial==""){
          //   this.$message({ type: "error", message: "请选择第"+Number(index+1)+"行的材质！" });return
          // }
          // if(this.FilmreviewData[index].momwj==""){
          //   this.$message({ type: "error", message: "请输入第"+Number(index+1)+"行的外径" });return
          // }
          // if(this.FilmreviewData[index].mombh==""){
          //   this.$message({ type: "error", message: "请输入第"+Number(index+1)+"行的壁厚" });return
          // }
          if (this.FilmreviewData[index].momcjbl == "") {
            this.$message({ type: "error", message: "请输入第" + Number(index + 1) + "行的抽检比例" }); return
          }
          if (this.FilmreviewData[index].momcjbl < 1 || this.FilmreviewData[index].momcjbl > 100) {
            this.$message({ type: "error", message: "第" + Number(index + 1) + "行的抽检比例,只能填写 1-100 之间" }); return
          }
          if (this.FilmreviewData[index].momcjgs == "") {
            this.$message({ type: "error", message: "请输入第" + Number(index + 1) + "行的抽检根数" }); return
          }
          if (this.FilmreviewData[index].momcjgs < 1) {
            this.$message({ type: "error", message: "第" + Number(index + 1) + "行的抽检根数,不能小于1" }); return
          }
        }
      }
      let FilmreviewData = []
      this.FilmreviewData.forEach(item => {
        // item.mommommaterial!=""&&item.momwj!=""&&item.mombh!=""&&
        if (item.momcjbl != "" && item.momcjgs != "") {
          if (item.momwj != "" && item.mombh != "") {
            item.momgg = 'φ' + item.momwj + '×' + item.mombh
          }
          FilmreviewData.push(item)
        }
      })
      if (this.FilmreviewData.length == 0) {
        this.$message({ type: "error", message: "暂无可提交的规则配置，请点击新增填写后再提交！" }); return
      }
      if (FilmreviewData.length == 0 && this.FilmreviewData.length > 0) {
        this.$message({ type: "error", message: "请填写后再提交！" }); return
      }
      let datas = this.addupdate;
      datas.dgMomWallthicknessMxList = FilmreviewData
       let loadingInstance = this.$Loading.service();
      if (this.resulttitle == '特殊检测配置-修改') {
        datas.id = this.selectData[0].id
        datas.momcreateeditcreatedby = this.selectData[0].momcreateeditcreatedby
        datas.momcreateeditcreatedon = this.selectData[0].momcreateeditcreatedon
        datas.momcreateeditlastchangedby = this.selectData[0].momcreateeditlastchangedby
        datas.momcreateeditlastchangedon = this.selectData[0].momcreateeditlastchangedon
      }
      let url = this.resulttitle == '特殊检测配置-新增' ? '/WallThickness/insertSaveWallThickness' : '/WallThickness/updateSaveWallThickness'
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom" + url, datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200 && res.data.code == 200) {
          this.$message.success({ message: "提交成功！" });
          this.cancellation_renwu();
          this.isPagination.pageNumber = 1
          this.loadData()
        } else {
          this.$message.error({ message: res.data.msg });
        }
      });

    },
    // 获取主列表数据方法 
    loadData(e) {
      this.material_detail = []  //清空子表数据
      this.handleRowClickdata = {};    //清空行点击事件的数据、
       let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findWallThicknessDataList/" + this.isPagination.pageSize + '/' + this.isPagination.pageNumber, this.queryVo).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200 && res.data.code == 200) {
          this.tableData = res.data.data
          this.isPagination.total = res.data.totality
        } else {
          this.tableData = [];
          this.isPagination.total = 0
        }
      });
    },
    // 1新增  2修改  3删除
    inspectclick(e) {
      if (e == 1) {
        this.findMomJobnumberQX();
        this.get_queryMaterial();  //获取材质数据
        this.resulttitle = '特殊检测配置-新增'
        this.$refs.modalrenwu.handchange(true);   //打开探伤任务弹窗
      } else if (e == 2) {
        if (this.selectData.length > 1) {
          this.$message.error('只能选择一条数据进行修改'); return
        }
        this.addupdate.mrbl = this.selectData[0].mrbl
        this.addupdate.mombjlxid = this.selectData[0].mombjlxid
        this.addupdate.momcjid = this.selectData[0].momcjid
        this.addupdate.momgxxxid = this.selectData[0].momgxxxid
        this.addupdate.momjcle = this.selectData[0].momjcle
        this.addupdate.momzzpxs = this.selectData[0].momzzpxs
        this.FilmreviewData = this.material_detail
        this.findMomJobnumberQX();
        this.get_queryMaterial();  //获取材质数据
        this.resulttitle = '特殊检测配置-修改'
        this.$refs.modalrenwu.handchange(true);   //打开探伤任务弹窗
      } else {
        this.$confirm('确定要将选中的数据删除吗?对应的子表数据也会被删除', '温馨提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.del_MainTable()
        }).catch(() => { });
      }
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
      this.get_findWallThicknessMxDataList()
    },


    // 重置主列表筛选条件
    resetForm() {
      this.queryVo=util.resetForm(this.queryVo)
      this.isPagination.pageNumber = 1
      this.loadData()

    },
    //主列表 一页显示条数  
    handlePageSize(e) {
      this.isPagination.pageSize = e;
      this.isPagination.pageNumber = 1
      this.loadData()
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
::v-deep .el-dialog__body{
  padding: 15px!important;
}
.header_view>div>span {
  font-weight: 600;
}

.pagination_view {
  width: 100%;
  padding-top: 10px;
  display: flex;
  position: relative;
  justify-content: flex-end;
}

.header_view {
  flex-wrap: wrap;
  /* width: 99%; */
  margin: auto;
  /* padding-bottom: 20px; */
}

.header_view>div {
  margin-right: 15px;
  margin-bottom: 10px;
}

.bujian_header>div>span:nth-child(1) {
  font-weight: 500;
  font-size: 16px;
}

.bujian_header>div {
  padding-bottom: 15px;
  width: 20%;
}

.bujian_headers {
  padding: 10px 0;
  border-bottom: 1px solid #cfcdcd;
  border-top: 1px solid #cfcdcd;
  width: 100%;
  display: flex;
  /* align-items: center; */
  justify-content: flex-start;
  margin-bottom: 15px;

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
</style>