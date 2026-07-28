<template>
  <div  style="height: 100vh;overflow: auto;" >
    <div style="display: flex;justify-content: space-between;padding: 20px;box-shadow: 2px 2px 4px 0 rgba(57, 66, 100, .08);padding-bottom: 0;">
     <div style="width: 90%;">
      <el-form :model="queryVo" label-width="80px" class="fx fx-warp">
        <div class="flex header_view">
          <div>
            工号：
            <el-input style="width: 130px" v-model="queryVo.momJobNumber" clearable @keyup.enter.native="loadData(1)"
              placeholder="工号" size="mini"></el-input>
          </div>
          <div>
            部件图号：
            <el-input style="width: 130px" v-model="queryVo.momPartsDrawingNumber" clearable
              @keyup.enter.native="loadData(1)" placeholder="部件图号" size="mini"></el-input>
          </div>
          <div>
            是否齐套：
            <el-select style="width: 130px" v-model="queryVo.momfullset" @change="loadData(1)" multiple size="mini"
              placeholder="是否齐套">
              <el-option v-for="item in KittingData" :key="item.value" :label="item.label" :value="item.value">
              </el-option>
            </el-select>
          </div>
          <div>
            导入状态：
            <el-select style="width: 260px" v-model="queryVo.dischargeStatus" @change="loadData(1)" multiple size="mini"
              placeholder="导入状态">
              <el-option v-for="item in importstatus_data" :key="item.value" :label="item.label" :value="item.value">
              </el-option>
            </el-select>
          </div>
        </div>
      </el-form>
     </div>
        <div class="fx">
          <div style="margin-right: 10px;"><el-button size="small" @click="loadData(1)">筛选</el-button></div>
          <button class="btn btn-secondary btn-icon fx-c-c" title="重置" @click="resetForm">
            <span class="icon iconfont">&#xe6b1;</span>
          </button>
        </div>
    </div>
    <!-- 表格 -->
    <div class="f-page-main fx-fill" style="position: relative;">
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>102排料管理(材料员)</h4>
        </div>
        <div class="fx fx-group">
          <div style="position: relative;">
            <el-button size="small" :disabled="selectData.length == 0 || selectData.length > 1 ? true : false"
              @click="add(2)">原材料导入</el-button>
          </div>
        </div>
      </div>
      <!-- 表格主体 -->
      <div class="table-body fx-fill">
        <el-table :data="tableData" :border="true" :header-cell-style="tableHeaderColor" height="32vh" ref="ELTABLE"
          header-row-class-name="table-title" stripe @row-click="selectRow" :row-class-name="tableRowClassName"
          @selection-change="(selection) => { selectData = selection }">
          <el-table-column align="center" type="selection" width="45"></el-table-column>
          <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
          <el-table-column align="center" label="状态" prop="materialimportstatus" width="100px" resizable>
            <template slot-scope="{row}">
              <span v-if="row.materialimportstatus == 0 || row.materialimportstatus == null">未导入</span>
              <span v-if="row.materialimportstatus == 1">部分导入</span>
              <span v-if="row.materialimportstatus == 2">已导入</span>
            </template>
          </el-table-column>
          <el-table-column align="center" label="工号" prop="momjobnumber" resizable></el-table-column>
          <el-table-column align="center" label="项目名称"  prop="momprojectname" resizable></el-table-column>
          <el-table-column align="center" label="部件图号" prop="mompartsdrawingnumber" resizable></el-table-column>
          <el-table-column align="center" label="部件名称"  prop="mompartsdrawingname"
            resizable></el-table-column>
          <el-table-column align="center" label="原材料齐套" prop="momfullset" resizable>
            <template slot-scope="{row}">
              <span v-if="row.momfullset == '0'">未齐套</span>
              <span v-if="row.momfullset == '1'">已齐套</span>
            </template>
          </el-table-column>
        </el-table>
        <div style="padding-top: 10px;" v-if="tableData.length > 0">
          <el-pagination style="right: 20px;" :page-sizes="isPagination.pageSizeOptions" :total="isPagination.total" small :current-page="isPagination.pageNumber"
            :page-size="isPagination.pageSize" @size-change="(e) => sizePageSize(e)" @current-change="(e) => currentnumber(e)"
            layout="total, sizes,prev, pager, next" background></el-pagination>
        </div>
        <br>
      </div>
    </div>
    <!-- 排料主表 -->
    <div style="padding-bottom: 40px;width: 97%;margin: auto;position: relative;">
      <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-bill">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>排料主表</h4>
        </div>
        <el-button size="small" :disabled="!Inspection_standards_formid" @click="add(3)">原材料覆盖导入</el-button>
      </div>
      <!-- 表格主体-->
      <div >
        <el-table :data="material_detail1" :border="true" height="30vh" :header-cell-style="tableHeaderColor"
          ref="ELTABLE1" @row-click="handleRowClick_mater" header-row-class-name="table-title" stripe>
          <el-table-column width="50" label="选择" align="center">
            <template slot-scope="{ row }">
              <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
            </template>
          </el-table-column>
          <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
           
          <el-table-column align="center" label="工号" prop="momjobnumber" resizable></el-table-column>
          <el-table-column align="center" label="部件图号" prop="momcomponentdrawingno" resizable></el-table-column>
          <el-table-column align="center" label="生成生产订单" prop="momisgenerateorder" resizable>
            <template slot-scope="{row}">
              <el-tag size="small" type="success" effect="dark" v-if="row.momisgenerateorder == 1">是</el-tag>
              <el-tag size="small" type="warning" effect="dark" v-else>否</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="原材料导入类型" prop="importType" resizable>
            <template slot-scope="{row}">
              <span v-if="row.importType == 0">整体导入</span>
              <span v-if="row.importType == 1">单材质规格导入</span>
            </template>
           </el-table-column>
          <el-table-column align="center" label="生成订单分批" prop="momisgenerateorderbatch" resizable>
            <template slot-scope="{row}">
              <el-tag size="small" type="success" effect="dark" v-if="row.momisgenerateorderbatch == 1">是</el-tag>
              <el-tag size="small" type="warning" effect="dark" v-else>否</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="生成派工单" prop="momisgeneratedispatchorder" resizable>
            <template slot-scope="{row}">
              <el-tag size="small" type="success" effect="dark" v-if="row.momisgeneratedispatchorder == 1">是</el-tag>
              <el-tag size="small" type="warning" effect="dark" v-else>否</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="原材料导入日期" prop="momimporttime" resizable>
            <template slot-scope="{row}">
              {{ row.momimporttime || '-' }}
            </template>
          </el-table-column>
          <el-table-column align="center" label="导入人员" prop="momimportworker" resizable>
            <template slot-scope="{row}">
              {{ row.momimportworker || '-' }}
            </template>
          </el-table-column>
          <el-table-column align="center" label="排料日期" prop="momdischargetime" resizable>
            <template slot-scope="{row}">
              {{ row.momdischargetime || '-' }}
            </template>
          </el-table-column>
          <el-table-column align="center" label="排料人员" prop="momdischargeworker" resizable>
            <template slot-scope="{row}">
              {{ row.momdischargeworker || '-' }}
            </template>
          </el-table-column>

        </el-table>
        <div style="width:100%;padding-top: 10px;display: flex;justify-content: flex-end">
          <el-pagination :total="isPagination2.total" :current-page="isPagination2.pageNumber"
            :page-sizes="isPagination2.pageSizeOptions" :page-size="isPagination2.pageSize" :small="true"
            @size-change="(e) => sizePageSize2(e)" @current-change="(e) => currentnumber2(e)"
            layout="total, sizes, prev, pager, next" background></el-pagination>
        </div>
      </div>
    </div>
    <!-- 数据模版数据 -->
    <div style="margin-bottom: 30px;width: 97%;margin: auto;position: relative;">
      <div class="table-header fx-b-c" style="padding: 0px">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-bill">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>材料详情</h4>
        </div>
      </div>
      <!-- 表格主体-->
      <div style="margin-bottom: 20px;">
        <el-table :data="material_detail2" :border="true" :cell-style="styleBacks" :header-cell-style="tableHeaderColor"
          height="35vh" header-row-class-name="table-title" stripe>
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
      </div>
    </div>

    <!-- 102导入原材料数据弹窗 -->
    <el-dialog :title="title" :visible.sync="import_popup" width="85%" center :close-on-click-modal="false"
      :show-close="false" top="4vh">
      <el-form label-width="100px" class="fx fx-warp">
        <div class="searchFrom_header">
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
          <div v-if="title!='原材料覆盖导入信息确认-弹窗'">
            导入类型:
             <el-select style="width: 150px" v-model="importType"  size="mini" placeholder="导入类型">
              <el-option  label="整体导入" value="0"></el-option>
              <el-option  label="单材质规格导入" value="1"></el-option>
            </el-select>
          </div>
              <div class="flex" style=" align-items: center; justify-content: space-between;">
                <!-- <el-button class="btn  ">更新</el-button> -->
                <div style="margin: 0 10px">
                  <el-upload action :limit="1" :show-file-list="false" :http-request="getExcelyuancail" :file-list="fileListyuancail">
                     <el-button size="small" >点击上传</el-button>
                  </el-upload>
                </div>
                <el-button size="small"  @click="download">模板下载 </el-button>
              </div>
        </div>
      </el-form>
      <el-tabs v-model="activeName" type="card" @tab-click="activeNameclick">
        <el-tab-pane v-for="(item, index) in eltabList" :key="index" :label="item.lable" :name="item.name">
          <div v-if="activeName == 1"  >
            <el-table :data="import_Data" :height="tableHeight" :border="true" :header-cell-style="tableHeaderColor"
              ref="IMPORTimport_Data" header-row-class-name="table-title" stripe @row-click="handleRowClick_import"
              @selection-change="(e) => handleSelectionChange_import(e)">
              <el-table-column type="selection" align="center" width="45"></el-table-column>
              <el-table-column type="index" width="55" align="center" label="序号"></el-table-column>
              <el-table-column label="材质" align="center" prop="momMaterialQuality" resizable></el-table-column>
              <el-table-column label="外径" align="center" prop="momOutsideDiameter" resizable></el-table-column>
              <el-table-column label="壁厚" align="center" prop="momWallThickness" resizable></el-table-column>
              <el-table-column label="长度" align="center" prop="momLength" resizable></el-table-column>
              <el-table-column label="数量" align="center" prop="momRootNumber" resizable></el-table-column>
              <el-table-column label="是否必用" align="center" prop="momIsUse" resizable>
                <template slot-scope="scope">
                  <el-select size="mini" v-model="scope.row.momIsUse" placeholder="请选择">
                    <el-option v-for="item in isoptions" :key="item.value" :label="item.label" :value="item.value">
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column label="真实材质" align="center" prop="momRealMaterialQuality" resizable></el-table-column>
              <el-table-column label="真实规格" align="center" prop="momRealSpecifications" resizable></el-table-column>
              <el-table-column label="是否代用" align="center" prop="momIsSubstitute" resizable>
                <template slot-scope="scope">
                  <span>{{ scope.row.momIsSubstitute == '0' ? '否' : '是' }}</span>
                </template>
              </el-table-column>
            </el-table>
          </div>
          <div v-if="activeName == 2">
            <VTable :isBorder="true" :columns="Quotaverification_columns" :height="tableHeight"
              :isIndex="false" :styleBack="styleBack" :table-data="Quotaverification">
              <template slot="index" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{ row.index }}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{ row.index }}</span>
              </template>
              <template slot="momMaterialQuality" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{ row.momMaterialQuality }}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{ row.momMaterialQuality }}</span>
              </template>
              <template slot="momOutsideDiameter" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{ row.momOutsideDiameter }}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{ row.momOutsideDiameter }}</span>
              </template>
              <template slot="momWallThickness" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{ row.momWallThickness }}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{ row.momWallThickness }}</span>
              </template>
              <template slot="momquota2" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{ row.momquota2 || '-' }}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{ row.momquota2 || '-' }}</span>
              </template>
              <template slot="momLength" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{ row.momLength }}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{ row.momLength }}</span>
              </template>
              <!-- ratio  百分比 -->
              <template slot="ratio" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{ row.ratio || '0' }}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{ row.ratio || '0' }}</span>
              </template>
              <template slot="momisextended" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{ row.momisextended }}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{ row.momisextended }}</span>
              </template>
            </VTable>
          </div>
        </el-tab-pane>
      </el-tabs>
      <span slot="footer" class="dialog-footer">
        <el-button  size="mini" @click="selectYCLDataclick_close">取 消</el-button>
        <el-button  size="mini" type="primary" @click="selectYCLDataclick">确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { read, utils } from 'xlsx';
import vuemodal from '@/components/modal/modal.vue';
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: 'HomeViews',
  components: {
    vuemodal, VTable,
  },
  data() {
    return {
      importType:'0', //导入类型 0:整体导入 1:单材质规格导入
      mainid: '',   //主列表ID
      Inspection_standards_formid: '',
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
    
      material_detail1: [],
      material_detail2: [],
      Materialspecifications: [],
      blankingList: [],   //落料单
      importstatus_data: [
        { value: '0', label: '未导入' },
        { value: '1', label: '部分导入' },
        { value: '2', label: '已导入' }
      ],
      KittingData: [
        { value: '1', label: '已齐套' },
        { value: '0', label: '未齐套' }
      ],
      selectID: '',
      queryVo: {
        momJobNumber: '',
        momPartsDrawingNumber: '',
        momfullset: [],
        dischargeStatus: [],
      },
      tableData: [],
      selectData: [],
      selectData2: [],   //原材料导入防止刷新的数据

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
      title: '',  //弹窗标题
      import_Data: [],     //原材料数据导入暂存数据
      Quotaverification: [],   //原材料数据导入定额校验数据
      momjobnumbers: [],    //工号数组
      mompartsdrawingnumbers: [],   //部件图号 数组
      import_select_Data: [],   //原材料导入已解析完的数据  选中数据
      eltabList: [ //tab切换的数组
        { lable: "导入情况", name: "1" },
        { lable: "定额校验", name: "2" },
      ],
      activeName: "1",
      fileListyuancail: [],   //上传文件数据
      import_popup: false,    //原材料导入弹窗
      selectList: [],   //原材料弹窗选择的数据
      // 定额表头
      Quotaverification_columns: [{
        label: "序号",
        slot: "index",
        width: '60',
        align: "center",
      }, {
        label: "材质",
        slot: "momMaterialQuality",
        align: "center",
      }, {
        label: "外径",
        align: "center",
        slot: "momOutsideDiameter",
      },
      {
        label: "壁厚",
        slot: "momWallThickness",
        align: "center",
      },
      {
        label: "定额长度",
        slot: "momquota2",
        align: "center",
      }, {
        label: "导入长度",
        slot: "momLength",
        align: "center",
      }, {
        label: "超定额比例",
        slot: "ratio",
        align: "center",
      }, {
        label: "是否超定额",
        slot: "momisextended",
        align: "center",
      }],
      tableHeight:'',
      styleBack: {}
    }
  },
  computed: {

  },
  mounted() {
      // 监听浏览器窗口变化，动态计算表格高度，
      window.onresize = () => {
        return (() => {
          this.tableHeight = window.innerHeight - 300+'px'
        })()
      }
    },
  created() {
    this.tableHeight = window.innerHeight - 300+'px'
    this.loadData();
  },

  methods: {
    styleBacks({ row, column, rowIndex, columnIndex }) {
      if (row.momisextended == '是') {
        return { color: "red" };
      }
    },
     // 详情分页条数
     sizePageSize(e) {
      this.isPagination.pageSize = e;
      this.loadData(1)
    },
    // 详情分页条数
    sizePageSize2(e) {
      this.isPagination2.pageNumber=1
      this.isPagination2.pageSize = e;
      this.queryDischargeRecordList()
    },
    // 主表行点击事件
    handleRowClick_mater(row) {
      this.Inspection_standards_formid = row.id
      this.Inspection_standards_form = row
      if (!row.isChecked) {
        this.material_detail1.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
        this.getdetaildata()
      }
    },
    // 获取材料详情数据
    getdetaildata() {
      this.material_detail2 = []
      let loading=this.$loading({lock: true});
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryRawMaterialList", {
        mompljlbid: this.Inspection_standards_formid,
      }).then((res) => {
        loading.close()
        if (res.status == 200) {
          if (res.data.status === 200) {
            this.material_detail2 = res.data.data;
          } else {
            this.$notify.error({ title: '错误', message: res.data.info });
          }
        }
      });
    },
    download() {
      window.open("/clf/web/102原材料导入模板.xls");
      setTimeout(() => {
        this.$message.success("模版下载成功！");
      }, 500);
      // var link= "/clf/wlglcly102/static/word/ycl.xls";  //文件路径,附件名称要改成英文的
      //   var a=document.createElement("a");
      //   a.download="原材料导入模板.xls";  //原本的中文名
      //   a.href = link;
      //   a.click()
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:35px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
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
      this.import_popup = false;
      this.Quotaverification = []
      this.import_Data = [];
      this.import_select_Data = [];
    },

    // 获取定额数据
    get_queryQuotaList() {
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
        materialsDischarger: this.import_Data,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryQuotaList", datas).then((res) => {
        if (res.status == 200) {
          if (res.data.status === 200) {
            res.data.data.forEach((item, index) => {
              item.index = Number(index) + 1
            })
            this.Quotaverification = res.data.data || []
          } else {
            this.$notify.error({ title: '错误', message: res.data.info });
          }
        }
      });
    },
    // 获取主表数据
    queryDischargeRecordList() {
      let loading=this.$loading({lock: true});
      this.Inspection_standards_formid = ''
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryDischargeRecordList", {
        momproductionorderid: this.mainid,
        startpage: this.isPagination2.pageNumber,
        limitlength: this.isPagination2.pageSize
      }).then((res) => {
        loading.close()
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.material_detail1 = res.data.data || []
            if (this.material_detail1.length == 0) {
              this.material_detail2 = []
            }
            this.isPagination2.total = res.data.count
          } else {
            this.isPagination2.total = 0
            this.$notify.error({ title: '错误', message: res.data.info });
          }
        }
      });
    },

    //原材料弹窗确认按钮  
    selectYCLDataclick() {
      if (this.import_Data.length == 0) {
        this.$message.error("请先导入原材料数据！"); return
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
      // 初始化对象
      const materialDischargeRecord = {};
      const isImportModal = this.title === '原材料覆盖导入信息确认-弹窗';
      if (isImportModal) {
        const item = this.Inspection_standards_form;
        // 导入弹窗赋值
        Object.assign(materialDischargeRecord, {
          momComponentDrawingNo: item.mompartsdrawingnumber,
          momJobNumber: item.momjobnumber,
          momComponentOrderId: item.id,
          importType: item.importType || '0', //覆盖导入的时候直接从排料主表获取
          id: this.Inspection_standards_formid
        });
      } else {
        // 普通场景数组拼接赋值
        Object.assign(materialDischargeRecord, {
          momComponentDrawingNo: momComponentDrawingNo.join(","),
          momJobNumber: momJobNumber.join(","),
          momComponentOrderId: momComponentOrderId.join(","),
          importType: this.importType //获取选择的导入类型
        });
      }
      // 组装提交数据
      const datas = {
        materialDischargeRecord,
        materialsDischarger: this.import_select_Data,
      };
      let loading=this.$loading({lock: true});
      let url = this.title == '原材料覆盖导入信息确认-弹窗' ? '/api/dgmompt/dgmomgl/v1.0/Material/reImportRawMaterials' : '/api/dgmompt/dgmomgl/v1.0/Material/saveRawMaterials'
      this.$http.post(url, datas).then((res) => {
        loading.close()
        if (res.status == 200) {
          if (res.data.status === 200) {
            this.selectYCLDataclick_close()
            this.$notify.success({ title: '成功', message: res.data.info });
            setTimeout(() => {
              if(this.title == '原材料覆盖导入信息确认-弹窗'){
                this.getdetaildata()
              }else{
                this.loadData();
              }
            }, 500);
          } else {
            this.$notify.error({ title: '错误', message: res.data.info });
          }
        }
      });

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
      const types = file.file.name.split(".")[1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.$message("格式错误！请重新选择");
        this.fileListyuancail = []; //清空数据
        return;
      }
      let loading=this.$loading({lock: true});
      this.analysis(file).then((tableJson) => {
        if (tableJson && tableJson.length > 0) {
          //成功解析出数据
          let dataExcel = tableJson[0];
          const result = dataExcel.sheet.map((obj) => {
            return {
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
            let item = result[index]
            loading.close()
            this.fileListyuancail = []; //清空数据
            // MomMaterialQuality2 = item.momMaterialQuality + item.momOutsideDiameter + item.momWallThickness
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
            this.$message.success("数据导入成功！");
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
            result.forEach(item => {
              item.momOutsideDiameter = item.waijing[1]
              item.momWallThickness = item.guige[1]
            })
            this.import_Data = result;
            this.import_Data.forEach(item => {
              this.$nextTick(() => {
                this.$refs.IMPORTimport_Data[0].toggleRowSelection(item, true)
              })
            })
            this.fileListyuancail = []; //清空数据
            this.get_queryQuotaList();   //获取定额数据
          }
        } else {
          this.fileListyuancail = []; //清空数据
          loading.close()
          this.$message.error("数据导入失败！");
        }
        setTimeout(() => {
          loading.close()
        }, 500);
      });
    },
    // 原材料导入切换
    activeNameclick() {
      if (this.activeName == 1) {
        this.import_Data.forEach(item => {
          this.$nextTick(() => {
            this.$refs.IMPORTimport_Data[0].toggleRowSelection(item, true)
          })
        })
      }
    },

    // 分页点击
    currentnumber(e) {
      this.isPagination.pageNumber = e;
      this.loadData();
    },
    currentnumber2(e){
      this.isPagination2.pageNumber = e;
      this.queryDischargeRecordList()
    },


    // 数据加载方法
    loadData(e) {
      this.mainid = ''
      this.Inspection_standards_formid = ''
      if (e == 1) {
        this.isPagination.pageNumber = 1
      }
      let datas = {
        currentPage: this.isPagination.pageNumber,
        momfactoryshortname: '102',
        pageSize: this.isPagination.pageSize ,
        momJobNumber: this.queryVo.momJobNumber,
        momPartsDrawingNumber: this.queryVo.momPartsDrawingNumber,
        momfullset: this.queryVo.momfullset,
        dischargeStatus: [],
        materialimportStatus: this.queryVo.dischargeStatus.join(","),
      }
      this.material_detail1=[]
      this.material_detail2=[]
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryDischargeList", JSON.stringify(datas)).then((res) => {
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {
          if (res.data.status == 200) {
            this.tableData = res.data.data;
            this.isPagination.total = res.data.countPage
          } else {
            this.isPagination.total = 0
            this.tableData = [];
          }
        }
      });

    },
    //  1原材料查看 2原材料导入 
    add(e) {
      if (this.selectData.length === 0) {
        this.$message({ type: 'warning', message: '未选中数据!' });
        return;
      }
      if (e == 1) {
      } else if (e == 2) {
        this.importType = '0';
        this.title = '原材料信息确认-弹窗'
        let [momjobnumbers, mompartsdrawingnumbers] = [[], []]
        this.selectData2 = this.selectData
        this.selectData2.forEach(item => {
          momjobnumbers.push(item.momjobnumber)
          mompartsdrawingnumbers.push(item.mompartsdrawingnumber)
        })
        this.momjobnumbers = Array.from(new Set(momjobnumbers));
        this.mompartsdrawingnumbers = Array.from(new Set(mompartsdrawingnumbers));
        this.import_popup = true;
      } else {
        this.importType ='0';
        this.title = '原材料覆盖导入信息确认-弹窗'
        let [momjobnumbers, mompartsdrawingnumbers] = [[], []]
        this.selectData2 = this.selectData
        this.selectData2.forEach(item => {
          momjobnumbers.push(item.momjobnumber)
          mompartsdrawingnumbers.push(item.mompartsdrawingnumber)
        })
        this.momjobnumbers = Array.from(new Set(momjobnumbers));
        this.mompartsdrawingnumbers = Array.from(new Set(mompartsdrawingnumbers));
        this.import_popup = true;
      }
    },
    // 默认事件，无需改动
    selectRow(row) {
      this.tableData.forEach(item => {
        if (row.id == item.id) {
          this.$refs.ELTABLE.toggleRowSelection(item, true);
        } else {
          this.$refs.ELTABLE.toggleRowSelection(item, false)
        }
      })
      this.mainid = row.id
      this.queryDischargeRecordList()

    },
    tableRowClassName({ row, rowIndex }) {
      if (row.id === this.selectID) {
        return 'select-bg';
      }
      return '';
    },
    resetForm() {
      this.queryVo.momJobNumber = '',
      this.queryVo.momPartsDrawingNumber = '',
      this.queryVo.momfullset = [],
      this.queryVo.dischargeStatus = []
      this.loadData(1)
    },

  }
}
</script>
<style scoped>
.el-pagination {
  right: 0;
}
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 15px;
}
.searchFrom_header>div>div {
  padding-right: 10px
}

.searchFrom_header {
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  border-bottom: 1px solid #dedada;
  /* margin: 10px 0 */

}

.header_view {
  display: flex;
  align-items: center;
  width: 99%;
  margin: auto;
  padding-bottom: 20px;
}

.header_view>div {
  margin-right: 20px;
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

</style>