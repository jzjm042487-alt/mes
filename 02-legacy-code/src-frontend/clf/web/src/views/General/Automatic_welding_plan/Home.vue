<template>
  <div >
    <!-- 搜索栏-->
    <div class="f-section-scheme f-section-in-managelist f-section f-section-accordion ng-star-inserted">
        <div class="fx fx-evenlen" style="width: 100%;">
          <el-form :model="queryVo" label-width="100px" class="fx fx-warp">
            <div class="flex header_view" style="padding-top: 0;">
              <div>
                工号：
                <el-input style="width: 130px" v-model="queryVo.momjobnumber" clearable
                  @keyup.enter.native="loadData(1)" placeholder="工号" size="mini"></el-input>
              </div>
              <div>
                部件图号：
                <el-input style="width: 130px" v-model="queryVo.mompartsdrawingnumber" clearable
                  @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
              </div>
              <div>
                计划年度：
                <el-date-picker 
                  size="mini" 
                  style="width:130px" 
                  v-model="queryVo.searchyear" 
                  @change="loadData(1)" 
                  type="year"
                  placeholder="年度"
                  :picker-options="{ disabledDate: (time) => time.getFullYear() > 2026 }"
                >
                </el-date-picker>
              </div>
              <div>
                计划月度：
                <el-select style="width:130px" v-model="queryVo.searchmonth" @change="loadData(1)" clearable size="mini"
                  placeholder="月度">
                  <el-option v-for="(item, index) in monthArr" :key="index" :label="item.month"
                    :value="item.id" :disabled="item.id > 5"></el-option>
                </el-select>
              </div>
            </div>
          </el-form>
          <div class="solution-header fx-e-c">
          <div class="fx fx-group flex" style="align-items: center;">
            <el-button size="small" @click="loadData(1)">筛选</el-button>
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
          <div class="fx" style="align-items: baseline">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>自动焊下发集控</h4>
          </div>
          <div class="fx fx-group">
          </div>
        </div>
        <!-- 表格主体  -->
        <div class="table-body fx-fill">
          <VTable :isBorder="true" :handleRow="true" :Singlerow="true" isType="checkbox" :columns="columns"
            ref="multipleTable" height="35vh" :table-data="tableData"
            @checkbox-change="handleRowClick" @handleRowClick="handleRowClick" :isPagination="isPagination"
            @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber"
            @selection-change="handleSelectionChange">
            <template slot="status" slot-scope="{row}">
              <el-tag type="danger" size="small" v-if="row.yxfnumber == 0" effect="dark">未下发</el-tag>
              <el-tag type="" size="small" v-if="row.yxfnumber > 0 && row.yxfnumber < row.cdpsl" effect="dark">部分下发</el-tag>
              <el-tag type="success" size="small" v-if="row.yxfnumber > 0 && row.yxfnumber == row.cdpsl" effect="dark">已下发</el-tag>
            </template>
          </VTable>
        </div>
      </div>
      <!-- 明细 -->
      <div style="padding-bottom: 20px; width: 98%; margin: auto">
        <div class="table-header fx-b-c" style="padding: 0px">
          <div class="fx" style="align-items: center;">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>明细</h4>
            <div style="padding-left: 20px">
              <el-tabs v-model="activeName" @tab-click="handleClick">
                <el-tab-pane label="有次大屏" name="0"></el-tab-pane>
                <el-tab-pane label="无次大屏" name="1"></el-tab-pane>
              </el-tabs>
            </div>
          </div>
          <div class="fx fx-group">
            <el-button size="small"  :disabled="Subtable_select.length == 0" @click="view_change(1, 1)">下发集控</el-button>
          </div>
        </div>
        <div style="padding-bottom: 20px;" v-show="activeName == '0'" v-loading="loading" element-loading-text="加载中...">
          <el-table :data="material_detail" :border="true" height="36vh" ref="ELTABLE1" :expand-row-keys="expands"
            :row-key="getRowKeys" @row-click="handleRowClick2" :header-cell-style="tableHeaderColor"
            @expand-change="handleExpandChange" @selection-change="Subtable_handleSelectionChange"
            @filter-change="filterChange" header-row-class-name="table-title" stripe>
            <el-table-column width="45" align="center" fixed="left" type="selection" />
            <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
            <el-table-column align="center" type="expand" label="展开" width="50">
              <template slot-scope="scope">
                <el-table :header-cell-style="tableHeaderColor" :data="scope.row.dataFileList">
                  <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                  <el-table-column align="center" prop="lengthnum" label="长度"></el-table-column>
                  <el-table-column align="center" prop="fileName" label="材质/规格">
                    <template slot-scope="{row}">
                      {{ row.material }}/{{ row.specification }}
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="qty" label="需求数量"></el-table-column>
                  <el-table-column align="center" prop="jcxs" label="接长形式">
                    <template slot-scope="{row}">
                      {{ row.jcxs || '-' }}
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="kc" label="库存数量"></el-table-column>
                </el-table>
              </template>
            </el-table-column>
            
            <el-table-column align="center" label="零件图号" prop="drawing" resizable></el-table-column>
            <el-table-column align="center" width="170" label="材质/规格" prop="material" resizable>
              <template slot-scope="{row}">
                {{ row.material }}/{{ row.specification }}
              </template>
            </el-table-column>
            <el-table-column align="center" prop="lengthnum" label="管子长度"></el-table-column>
            <el-table-column align="center" label="类型" prop="ljlb" resizable></el-table-column>
            <el-table-column align="center" label="节距" prop="momsectiondistance" resizable></el-table-column>
            <el-table-column align="center" label="扁钢宽度" prop="momflatsteelwidth" resizable></el-table-column>
            <el-table-column align="center" label="斜率" prop="momslope" resizable></el-table-column>
            <el-table-column align="center" label="形式" prop="ppxs" resizable></el-table-column>
            <el-table-column align="center" label="屏数" prop="qty" resizable></el-table-column>
            <el-table-column align="center" width="160" label="操作时间" prop="momby9" resizable>
              <template slot-scope="{row}">
                <span>{{ row.momby9 || '-' }}</span>
              </template>
            </el-table-column>
            <el-table-column align="center" label="状态" prop="momby7" :label="'状态(' + statustitle + ')'"
              column-key="status" :filter-multiple="false" :filters="stateList" resizable>
              <!-- momby7：0未下发  1已下发 -->
              <template slot-scope="{row}">
                <el-tag type="danger" size="small" v-if="row.momby7 == '0'" effect="dark">未下发</el-tag>
                <el-tag type="success" size="small" v-if="row.momby7 == '1'" effect="dark">已下发</el-tag>

              </template>
            </el-table-column>
            <el-table-column align="center" label="操作" width="100">
              <template slot-scope="scope">
                <el-button size="small" @click.stop="view_change(scope, 2)">查看</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
        <div style="padding-bottom: 20px;" v-show="activeName == '1'" v-loading="loading" element-loading-text="加载中...">
          <el-table :data="material_detail2" :border="true" height="36vh" ref="ELTABLE2" :expand-row-keys="expands"
            :row-key="getRowKeys"  @expand-change="handleExpandChange2"
            :header-cell-style="tableHeaderColor" @selection-change="Subtable_handleSelectionChange"
            @row-click="handleRowClick3" @filter-change="filterChange" header-row-class-name="table-title" stripe>
            <el-table-column width="45" align="center" fixed="left" type="selection" />
            <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
            <el-table-column align="center" type="expand" label="展开" width="50">
              <template slot-scope="scope">
                <el-table :header-cell-style="tableHeaderColor" :data="scope.row.dataFileList">
                  <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                    <el-table-column align="center" prop="lengthnum" label="管子长度"></el-table-column>
                  <el-table-column align="center" label="类型" prop="ljlb" resizable></el-table-column>
                    <el-table-column align="center" label="拼屏形式" prop="ppxs" resizable></el-table-column>
                    <el-table-column align="center" label="接长形式" prop="jcxs" resizable></el-table-column>
                    <el-table-column align="center" label="屏数" prop="qty" resizable></el-table-column>
                    <el-table-column align="center" label="管段数" prop="gds" resizable></el-table-column>
                    <el-table-column align="center" label="库存数" prop="kc" resizable></el-table-column>
                </el-table>
              </template>
            </el-table-column>
            <el-table-column align="center" type="default" label="零件图号" prop="drawing" resizable>
              <template slot-scope="{row}">
                <span>{{ row.drawing || '-' }}</span>
              </template>
            </el-table-column>
            
            <el-table-column align="center" label="材质/规格" prop="material" resizable>
              <template slot-scope="{row}">
                {{ row.material }}/{{ row.specification }}
              </template>
            </el-table-column>
            <el-table-column align="center" prop="lengthnum" label="管子长度"></el-table-column>
            <el-table-column align="center" label="类型" prop="ljlb" resizable></el-table-column>
            <el-table-column align="center" label="节距" prop="momsectiondistance" resizable></el-table-column>
            <el-table-column align="center" label="扁钢宽度" prop="momflatsteelwidth" resizable></el-table-column>
            <el-table-column align="center" label="斜率" prop="momslope" resizable></el-table-column>
            <el-table-column align="center" label="拼屏形式" prop="ppxs" resizable></el-table-column>
            <el-table-column align="center" label="接长形式" prop="jcxs" resizable></el-table-column>
            <el-table-column align="center" label="屏数" prop="qty" resizable></el-table-column>
            <el-table-column align="center" label="管段数" prop="gds" resizable></el-table-column>
            <el-table-column align="center" label="操作时间" prop="momby9" resizable>
              <template slot-scope="{row}">
                <span>{{ row.momby9 || '-' }}</span>
              </template>
            </el-table-column>
            <el-table-column width="100" align="center" label="状态" prop="momby7" :label="'状态(' + statustitle + ')'"
              column-key="status" :filter-multiple="false" :filters="stateList" resizable>
              <!-- momby7：0未下发  1已下发 -->
              <template slot-scope="{row}">
                <el-tag type="danger" size="small" v-if="row.momby7 == '0'" effect="dark">未下发</el-tag>
                <el-tag type="success" size="small" v-else-if="row.momby7 == '1'" effect="dark">已下发</el-tag>
                <span v-else>-</span>
              </template>
            </el-table-column>
            <el-table-column align="center" label="操作" width="100">
              <template slot-scope="scope">
                <el-button size="small" @click.stop="view_change(scope, 2)">查看</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </div>
    </div>
    <!-- 查看详情弹窗 -->
    <modals ref="modal" modal_title="详情" :disabled="disabled" :button_show="false" save_title="确 定"
      @cancellation="cancellation(1)" top="4vh" modal_width="90%" @save="saveclick">
      <el-form size="small" label-width="80px">
        <VTable :isBorder="true" :columns="detailcolumns" height="73vh"
          @handlePageSize="handlePageSize2" @handlePageNumber="handlePageNumber2" :table-data="detailtableData"
          :isPagination="isPagination2">
          <template slot="action" slot-scope="scope">
            <el-button type="danger" size="mini" @click.stop="Requestparameters(scope)">查看请求参数</el-button>
          </template>
        </VTable>
        <div style="height: 20px;"></div>
      </el-form>
    </modals>
    <!-- 详情弹窗 -->
    <modals ref="modal2" modal_title="参数详情" :disabled="disabled" :button_show="false" save_title="确 定"
      @cancellation="cancellation(2)" top="4vh" modal_width="70%" @save="saveclick">
      <el-form size="small" label-width="80px">
        <div style="width: 100%; margin: auto; height: 75vh; overflow: auto" v-loading="loading"
          element-loading-text="加载中...">
          <div v-if="Detailform">
            <json-viewer :value="Detailform" :copyable="copyable" theme="my-awesome-json-theme"></json-viewer>
          </div>
          <div v-else style="width: 100%;text-align: center;padding: 100px 0">
            暂无数据
          </div>

        </div>
      </el-form>
    </modals>
    <!-- 物料库存信息 -->
    <modals ref="Materialinventory_modal" modal_title="物料库存信息" :disabled="disabled" :button_show="true"
      save_title="确定下发" @cancellation="cancellation(3)" top="4vh" modal_width="90%" @save="view_change(3)">
      <el-form size="small" label-width="80px">
        <div style="padding-bottom: 10px;">是否校验库存：<el-switch v-model="switchvalue"></el-switch>
        </div>
        <VTable :isBorder="true" :columns="Materialinventorycolumns" height="63vh"
          :table-data="MaterialinventoryData">
        </VTable>
      </el-form>
    </modals>
  </div>
</template>

<script>
import JsonViewer from 'vue-json-viewer'
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "HomeView",
  components: {
    modals, VTable, JsonViewer
  },
  data() {
    return {
      switchvalue:true, //是否校验库存
      jkjson1:'',  
      jkjson2:'',  
      activeName: '0',  //0有次大屏 1无次大屏
      monthArr: [],  //月度选择数据
      showAll: true,   //收起/展开图标
      expands: [],
      Subtable: [],  //子表选中的数据
      handleRowClickdata: {}, //主列表行点击数据
      view_id: '',  //查询查看数据弹窗的id
      // json展示组件配置内容
      copyable: {
        copyText: '复制JSON',
        copiedText: 'JSON复制成功'
      },
      // 组列表筛选条件
      queryVo: {
        momjobnumber: "", //工号
        mompartsdrawingnumber: "", //部件图号
        searchyear: '',  //年、
        searchmonth: '',  //月
      },
      detailtableData: [],  //查看弹窗的数据
      tableData: [], //主列表数据
      MaterialinventoryData: [],  //物料库存信息数据
      selectData: [], //主列表选中的数据 
      columns: [
        {
          label: "工号",
          sortable: true,
          prop: "momjobnumber",
          align: "center",
        },
        {
          label: "部件图号",
          prop: "mompartsdrawingnumber",
          align: "center",
        },
        {
          label: "项目计划",
          prop: "scrollplandatestr",
          align: "center",
        },
        {
          label: "管屏总数",
          prop: "zpsnumber",
          align: "center",
        },
      ],
      statustitle: '全部',
      stateList: [  // 下拉的数据
        { text: '未下发', value: '0' },
        { text: '已下发', value: '1' },
      ],
      // 查看弹窗列表头
      detailcolumns: [
        {
          label: "下发日期",
          prop: "xfdate",
          align: "center",
        },
        {
          label: "下发人",
          prop: "momproschedulper",
          align: "center",
        },
        {
          label: "下发时间",
          prop: "xftime",
          align: "center",
        },
        {
          label: "操作",
          slot: "action",
          align: "center",
        },
      ],
      // 物料库存信息弹窗
      Materialinventorycolumns: [
        {
          label: "工号",
          prop: "jobnumber",
          align: "center",
        }, {
          label: "部件图号",
          prop: "partsdrawingnumber",
          align: "center",
        }, {
          label: "材质",
          prop: "material_quality",
          align: "center",
        }, {
          label: "外径",
          prop: "outside_diameter",
          align: "center",
        }, {
          label: "壁厚",
          prop: "wall_thickness",
          align: "center",
        }, {
          label: "长度",
          prop: "material_length",
          align: "center",
        }, {
          label: "数量",
          prop: "gznumber",
          align: "center",
        }, {
          label: "接长形式",
          prop: "splicestyle",
          align: "center",
        },
         {
          label: "分拣库",
          prop: "fjkkc",
          // slot: 'fjkkc',
          align: "center",
        },
        {
          label: "2号库",
          prop: "bdkc",
          // slot: 'lkkc',
          align: "center",
        },
      ],
      Detailform: null,  //查看详情JSON
      material_detail: [], //明细数据列表
      material_detail2: [],
      datalist: [],
      Subtable_select: [], //子表选中的数据
      disabled: false, //按钮禁用
      loading: false,
      // 主列表分页参数
      isPagination: {
        pageNumber: 1,
        pageSize: 5,
        pageSizeOptions: [5, 15, 25, 35, 100],
        total: 0,
      },
      // 主列表分页参数
      isPagination2: {
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [20, 30, 50, 100],
        total: 0,
      },
    };
  },
  computed: {},
  watch: {

  },
  mounted() { },
  created() {
    this.get_month();
    this.loadData(); //获取主页面数据
  },
  methods: {
    // tab点击切换
    handleClick(e) {
      this.statustitle = '全部'
      this.datalist = []
      this.Subtable_select = []
      this.material_detail = []
      this.material_detail2 = []
      this.get_Subtable()
    },
    // 获取所有月份  当前年 月
    get_month() {
      var dataArr = [];
      var data = new Date();
      // 获取当前的年
      // let currentYear = data.getFullYear();
      // this.queryVo.searchyear = data.getTime()
      // 获取当前的月份
      let currentMonth = data.getMonth() + 1;
      // this.queryVo.searchmonth = currentMonth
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
      let monthArr = []
      dataArr.forEach(item => {
        monthArr.push({
          id: item,
          month: item + '月'
        })
      })
      this.monthArr = monthArr
    },
    filterChange(val, row, column) {
      this.statustitle = val.status.length == 0 ? '全部' : this.stateList[val.status[0]].text
      if (this.activeName == '0') {
        let material_detail = []
        this.datalist.forEach((item) => {
          if (val.status[0] == 0) {
            if (item.momby7 == 0) {
              material_detail.push(item)
            }
          } else if (val.status[0] == 1) {
            if (item.momby7 == 1) {
              material_detail.push(item)
            }
          } else {
            material_detail.push(item)
          }
        })
        this.material_detail = material_detail
      } else {
        let material_detail2 = []
        this.datalist.forEach((item) => {
          if (val.status[0] == 0) {
            if (item.momby7 == 0) {
              material_detail2.push(item)
            }
          } else if (val.status[0] == 1) {
            if (item.momby7 == 1) {
              material_detail2.push(item)
            }
          } else {
            material_detail2.push(item)
          }
        })
        this.material_detail2 = material_detail2
      }
    },
    // 复制JSON
    copyJSON() {
      var input = document.createElement('input') // 创建input标签
      input.value = JSON.stringify(this.queryVo); // 将input的值设置为需要复制的内容
      document.body.appendChild(input) // 添加input标签
      input.select()  // 选中input标签
      document.execCommand('copy') // 执行复制
      this.$message.success('JSON数据复制成功!') // 成功提示信息
      document.body.removeChild(input) // 移除input标签
    },
    // 查看请求参数
    Requestparameters(scope) {
      this.$refs.modal2.handchange(true);
       let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/findZDHParamterAndResult", {
        id: scope.row.id,
        paramtype: 1
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.Detailform = res.data.data
          } else {
            this.Detailform = null
            this.$message({ type: 'error', message: res.data.msg || '后端接口异常，请联系管理员！' });
          }
        }
      });
    },
    // 获取物料库存数据
    get_MaterialinventoryData() {
      let loadingInstance = this.$Loading.service();
      let ids = []
      this.Subtable_select.forEach(item => {
          ids.push(item.id)
      })
      let url = this.activeName == '0' ? 'xfAutomaticWeldTask' : 'xfAutomaticWeldTaskXp'
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/"+url+"/0", {
        id: ids.join(',')
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.jkjson1=res.data.data.jkjson1
            this.jkjson2=res.data.data.jkjson2
            this.MaterialinventoryData = res.data.data.listjson
          } else {
            this.MaterialinventoryData = [];
            this.$message({ type: 'error', message: res.data.msg || '后端接口异常，请联系管理员！' });
          }
        } else {
          this.MaterialinventoryData = [];
        }
      });
    },
    //获取子表的数据
    get_Subtable() {
      if (!this.handleRowClickdata.id) { return }
      let loadingInstance = this.$Loading.service();
      let url = this.activeName == '0' ? 'xfAutomaticWeldTaskCdpList' : 'xfAutomaticWeldTaskXpListNotCdp'
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/" + url, {
        partorderplanid: this.handleRowClickdata.id
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            this.datalist = res.data.data
            if(res.data.data){
              res.data.data.forEach(item => {
                item.kc=0,
                item.gds = Number(item.ppxs) * Number(item.qty)
                item.wallthickness = item.specification.split('×')
                item.diameter = item.wallthickness[0].split('φ')
              })
            }
            if (this.activeName == '0') {
              this.material_detail = res.data.data;
              this.$refs.ELTABLE1.doLayout()
            } else {
              this.material_detail2 = res.data.data;
              this.$refs.ELTABLE2.doLayout()
              // this.getLKMainDataList()
            }
          } else {
            this.material_detail = [];
            this.material_detail2 = []
            this.$message({ type: 'error', message: res.data.msg || '后端接口异常，请联系管理员！' });
          }
        } else {
          this.material_detail = [];
        }
      });
    },
    // 查询库存数据
   async getLKMainDataList() {
            let arr= []
             this.material_detail2.forEach((item,ins1)=>{
              arr.push(
                   this.$http.post("/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataList", {
                    "warehouseID": "3",
                    "RackID": "",
                    "part_no": this.handleRowClickdata.momjobnumber,
                    "part_drawing_no": this.handleRowClickdata.mompartsdrawingnumber,
                    "component_no": "",
                    "material_quality": "",
                    "outside_diameter": item.diameter[1],
                    "wall_thickness": item.wallthickness[1],
                    "material_length": item.lengthnum,
                    "material_reallength": "",
                    "splicing": "",
                    "pageSize": 500,
                    "currentPage": 1
                  })
                  )
            })
           await Promise.all(arr).then(res=>{
            res.forEach((it,ins)=>{
                  this.material_detail2.forEach((item2,index2)=>{
                     let total = 0
                     if (it.status==200&&it.data.code == 200&& it.data.data.length > 0) {
                       it.data.data.forEach(items => {
                           if(items.splicing){
                              if(item2.jcxs){
                                total += Number(items.material_number)
                              }
                            }else{
                              if(!item2.jcxs){
                                total += Number(items.material_number)
                              }
                            }
                      })
                      item2.kc=total
                     } else{
                      item2.kc=total
                     }
                  })
                  this.material_detail2.forEach((item,index)=>{
                    this.$set(this.material_detail2, index, item)
                  })  
              })
            })
          
    },
    //获取查看弹窗的数据
    get_findZDHProductionSchedulingJL103() {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/findZDHProductionSchedulingJL103/" + this.isPagination2.pageSize + '/' + this.isPagination2.pageNumber, {
        momby1: this.view_id
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            if (res.data.data.length > 0) {
              res.data.data.forEach((item) => {
                item.xfdate = util.datachange2(item.momproschedultime)
                item.xftime = util.datachange(item.momproschedultime)
              })
            }
            this.detailtableData = res.data.data
            this.isPagination2.total = res.data.totality
          } else {
            this.detailtableData = []
            this.$message({ type: 'error', message: res.data.msg || '后端接口异常，请联系管理员！' });
          }
        }
      });
    },
    // 提交给李江
    saveZKData() {
      let datas = {
        materialsData: [],
        momconversionseq1: false
      }
      this.MaterialinventoryData.forEach(item => {
        datas.materialsData.push({
          "id": "",//(非必填)
          "momcompdrawno": "",   //零件图号(非必填)
          "momconverqty": 0,        // 转跨数量(非必填)
          "momconversionseq1": "自动焊",//工序(根据计划写)
          "momform": item.jcxs,//接长形式
          "momhasconverqty": 0,//已转跨数量(非必填)
          "momjobnumber": item.momjobnumber,//工号
          "momleftchamfer": "",//左倒角(非必填)
          "momlength": item.lengthnum,//长度
          "mommaterial": item.material,//材质
          "mompartdrawno": item.mompartsdrawingnumber,//部件图号
          "momprocess": "",//工序(非必填)
          "momrightchamfer": "",//右倒角(非必填)
          "momspecifications": item.specification,//规格
          "momstockqty": 0,//库存量(非必填)
          "momunconverqty": 0,//待转跨量(非必填)
          "qty": 0,//需求量
        })
      })
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/turnOverTask/saveZKData", datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        // console.log('提交给李江',res)
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.$message({ type: 'success', message: res.data.info });
            this.MaterialinventoryData = []
            this.material_detail = []
            this.material_detail2 = []
            this.Subtable_select = []
            this.$refs.Materialinventory_modal.handchange(false)
            setTimeout(() => {
              this.get_Subtable()
            }, 500);
          } else {
            this.$message({ type: 'error', message: res.data.info || '后端接口异常，请联系管理员！' });
          }
        }
      });
    },
    // 执行下发自动焊
    get_execute() {
      let [ids] = [[]]
      this.Subtable_select.forEach((item, index) => {
        ids.push(item.id)
      })
      let loadingInstance = this.$Loading.service();
      // /AutomaticWelding/xfAutomaticWeldTask/{cztype}   下发集控按钮
      let url = this.activeName == '0' ? 'xfAutomaticWeldTask' : 'xfAutomaticWeldTaskXp'
      // this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/" + url, {
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/"+url+"/1", {
        id: ids.join(','),
        jkjson2:this.jkjson2
      }).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.code == 200) {
            setTimeout(() => {
              this.saveZKData()
            }, 200);
          } else {
            this.$message({ type: 'error', message: res.data.msg || '后端接口异常，请联系管理员！' });
          }
        }
      });
    },

    // 列表查看按钮事件 1下发集控 2查看 3确认下发
    view_change(row, type) {
      if (type == 1) {
        let [momby7arr1,momby7arr2]=[[],[]]
        for (let index = 0; index < this.Subtable_select.length; index++) {
          if(this.Subtable_select[index].momby7==0){
            momby7arr1.push(this.Subtable_select[index])
          }
          if(this.Subtable_select[index].momby7==1){
            momby7arr2.push(this.Subtable_select[index])
          }
        }
        if(momby7arr2.length>0&&momby7arr1.length>0){
            this.$message({ type: 'error', message: '未下发跟已下发的数据，不能同时下发集控操作!' }); return
        }
        this.switchvalue=true
        this.$refs.Materialinventory_modal.handchange(true)
        setTimeout(() => {
          this.get_MaterialinventoryData()
        }, 300);
      } else if (type == 2) {
        this.$refs.modal.handchange(true);
        this.view_id = row.row.id
        setTimeout(() => {
          this.get_findZDHProductionSchedulingJL103()
        }, 300);
      } else {
        if (this.MaterialinventoryData.length == 0) {
          this.$message({ type: 'error', message: '暂无可下发的数据!' }); return
        }
        if(this.switchvalue){
          for(let i=0;  i< this.MaterialinventoryData.length;i++){
          let item=this.MaterialinventoryData[i]
            if(Number(item.bdkc)+Number(item.fjkkc)<item.gznumber){
              this.$message({ type: 'error', message: '第'+Number(i+1)+'行的库存不足！！' }); return
            }
          }
        }
        this.get_execute()
      }
    },
    // 子表选中的数据
    Subtable_handleSelectionChange(e) {
      this.Subtable_select = e
    },
    // 点击暂开收起
    handleExpandChange(row, expandedRows) {
      // console.log('行展开或折叠:', row,'当前展开的行:', expandedRows);
      let index = this.material_detail.findIndex(function (item) {
        return item.id === row.id;
      });
      if (expandedRows.length > 0) {
        let loadingInstance = this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/xfAutomaticWeldTaskXpList", { componentorderid: row.componentorderid }).then((res) => {
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.material_detail[index].dataFileList = res.data.data;
              // this.material_detail.forEach((item)=>{
                if(this.material_detail[index].dataFileList){
                  this.material_detail[index].dataFileList.forEach((item2,index2)=>{
                  this.$http.post("/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataList", {
                    "warehouseID": "3",
                    "RackID": "",
                    "part_no": this.handleRowClickdata.momjobnumber,
                    "part_drawing_no": this.handleRowClickdata.mompartsdrawingnumber,
                    "component_no": "",
                    "material_quality": item2.material,
                    "outside_diameter": row.diameter[1],
                    "wall_thickness": row.wallthickness[1],
                    "material_length": item2.lengthnum,
                    "material_reallength": "",
                    "splicing": item2.jcxs||'1',
                    "pageSize": 500,
                    "currentPage": 1
                  }).then((res2) => {
                    if (res2.status == 200) {
                      if (res2.data.code == 200) {
                        if (res2.data.data.length > 0) {
                          let total = 0
                          res2.data.data.forEach((item3) => {
                            if(item3.splicing&&row.jcxs){
                                total += Number(item3.material_number)
                            }else{
                              if(!row.jcxs&&!item3.splicing){
                                total += Number(item3.material_number)
                              }
                            }
                          })
                          item2.kc = total
                        } else {
                          item2.kc = 0
                        }
                        this.$set(this.material_detail, index, this.material_detail[index])
                      }
                    }
                  });
                })
                }
              // })
            
            } else {
              this.material_detail[index].dataFileList = [];
              this.$message({ type: 'error', message: res.data.msg || '查询失败！' });
            }
          } else {
            this.material_detail[index].dataFileList = [];
          }
        });
      }
    },
     // 点击暂开收起 无次大屏
     handleExpandChange2(row, expandedRows) {
      let index = this.material_detail2.findIndex(function (item) {
        return item.id === row.id;
      });
      if (expandedRows.length > 0) {
        this.$Loading.service();
              this.material_detail2[index].dataFileList = [{
                drawing: this.material_detail2[index].drawing,
                material: this.material_detail2[index].material,
                specification: this.material_detail2[index].specification,
                lengthnum: this.material_detail2[index].lengthnum,
                ljlb: this.material_detail2[index].ljlb,
                ppxs: this.material_detail2[index].ppxs,
                jcxs: this.material_detail2[index].jcxs,
                qty: this.material_detail2[index].qty,
                gds: this.material_detail2[index].gds,
                kc: this.material_detail2[index].kc,
              }];
                if(this.material_detail2[index].dataFileList){
                  this.material_detail2[index].dataFileList.forEach((item2,index2)=>{
                  this.$http.post("/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataList", {
                    "warehouseID": "3",
                    "RackID": "",
                    "part_no": this.handleRowClickdata.momjobnumber,
                    "part_drawing_no": this.handleRowClickdata.mompartsdrawingnumber,
                    "component_no": "",
                    "material_quality": "",
                    "outside_diameter":  this.material_detail2[index].diameter[1],
                    "wall_thickness":  this.material_detail2[index].wallthickness[1],
                    "material_length": item2.lengthnum,
                    "material_reallength": "",
                    "splicing": "",
                    "pageSize": 500,
                    "currentPage": 1
                  }).then((res2) => {
                    let loadingInstance = this.$Loading.service();
                    this.$nextTick(() => { loadingInstance.close(); });
                    if (res2.status == 200) {
                      if (res2.data.code == 200) {
                        if (res2.data.data.length > 0) {
                          let total = 0
                          res2.data.data.forEach((item3) => {
                            if(item3.splicing&&row.jcxs){
                                total += Number(item3.material_number)
                            }else{
                              if(!item3.splicing&&!row.jcxs){
                                total += Number(item3.material_number)
                              }
                             
                            }
                          })
                          item2.kc = total
                        } else {
                          item2.kc = 0
                        }
                        this.$set(this.material_detail2, index, this.material_detail2[index])
                      }
                    }
                  });
                })
                }
      }
    },
    getRowKeys(row) {
      return row.id
    },
    handleRowClick2(row, event, column) {
      this.$refs.ELTABLE1.toggleRowSelection(row);
    },
    handleRowClick3(row, event, column) {
      this.$refs.ELTABLE2.toggleRowSelection(row);
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 查看弹窗弹窗取消
    cancellation(e) {
      if (e == 1) {
        this.detailtableData = []
        this.isPagination2.pageNumber = 1
        this.$refs.modal.handchange(false);
      } else if (e == 2) {
        this.$refs.modal2.handchange(false);
        this.Detailform = null
      } else {
        this.switchvalue=true
        this.$refs.Materialinventory_modal.handchange(false);
        this.MaterialinventoryData = []
      }
    },
    // 弹窗确定
    saveclick(e) {
      if (e) {
        if (!this.Dispatchingpersonnel) {
          this.$message({ type: "error", message: "请选择人员！" });
          return;
        } else {
          this.disabled = true;
          let ids = [];
          this.selectData.forEach((item) => {
            ids.push(item.id);
          });
          let datas = [
            {
              id: ids.join(","),
              dispatchWorker: this.Dispatchingpersonnel,
            },
          ];
          this.$http
            .post(
              "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcDispatch",
              datas
            )
            .then((res) => {
              this.disabled = false;
              if (res.status != 500) {
                this.$message({ type: "success", message: "派工成功!" });
                this.cancellation();
                setTimeout(() => {
                  this.loadData();
                }, 500);
              }
            });
        }
      } else {
        if (!this.formtemplatesListdata) {
          this.$message({ type: "error", message: "请选择产线！" });
          return;
        }
        this.Datatemplate_data.forEach(item => {
          item.lineId = this.formtemplatesListdata
        })
        this.loading = true;
        this.disabled = true;
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/saveElbowClassPlan", this.Datatemplate_data).then((res) => {
          this.loading = false;
          this.disabled = false;
          if (res.status != 500) {
            this.$message.success({ message: "排产成功！" });
            this.cancellation();
            this.isPagination.pageNumber = 1
            this.loadData()
            setTimeout(() => {
              this.loadData();
            }, 500);
          }
        });
      }
    },
    // 获取主列表数据方法
    loadData(e) {
      if (e == 1) {
        this.isPagination.pageNumber = 1
      }
      this.queryVo = util.funtrim(this.queryVo);
      this.activeName = '0'
      let datas = {
        momjobnumber: this.queryVo.momjobnumber,
        mompartsdrawingnumber: this.queryVo.mompartsdrawingnumber,
        searchyear: this.queryVo.searchyear,
        searchmonth: this.queryVo.searchmonth + ''
      }
      if (datas.searchyear) {
        var data = new Date(datas.searchyear);
        datas.searchyear = data.getFullYear() + '';
      }
      this.handleRowClickdata = {}; //清空行点击事件的数据
      this.datalist = []
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/mom/AutomaticWelding/xfAutomaticWeldTaskList/" + this.isPagination.pageSize + '/' + this.isPagination.pageNumber, datas).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          this.handleRowClickdata = {}; //清空行点击事件的数据
          this.material_detail = [] //清空明细数据
          if (res.data.code == 200) {
            this.tableData = res.data.data;
            this.isPagination.total = res.data.totality;
          } else {
            this.tableData = [];
            this.isPagination.total = 0
            this.$message({ type: 'error', message: res.data.msg || '查询失败！' });
          }
        } else {

          this.tableData = [];
          this.isPagination.total = 0
        }
      });
    },
    // 1下发集控 2撤销
    inspectclick(e) {
      if (e == 1) {
        //   this.$refs.modal.handchange(true);
      } else {
        this.$confirm('撤销后不可恢复，确定要将已选中的数据进行撤销吗?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.$message({
            type: 'success',
            message: '撤销成功!'
          });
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
      this.activeName = '0'
      this.handleRowClickdata = row;
      this.get_Subtable()
    },

    // 重置主列表筛选条件
    resetForm() {
      this.queryVo=util.resetForm(this.queryVo)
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
    // 查看弹窗 页码
    handlePageNumber2(e) {
      this.isPagination2.pageNumber = e;
      this.get_findZDHProductionSchedulingJL103()
    },
    //一页显示条数 查看弹窗
    handlePageSize2(e) {
      this.isPagination2.pageSize = e;
      this.get_findZDHProductionSchedulingJL103()
    },
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e;
    },
  },
};
</script>
<style scoped>
.el-tree--highlight-current .el-tree-node.is-current>.el-tree-node__content {
  color: #000;
  background-color: var(--Qcolor);
}

.el-table-filter__list-item.is-active {
  background-color: var(--color);
  color: #fff;
}

.el-table th.el-table__cell>.cell.highlight {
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

.header_view>div {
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