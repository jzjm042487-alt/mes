<template>
  <div>
    <!-- PDF下发记录弹窗 -->
    <modals
      ref="IssuedRecordmodal"
      modal_title="汽水分离器建模"
      save_title="确认"
      :button_show="true"
      @save="saveclick"
      @cancellation="cancellation"
      top="4vh"
      modal_width="95%"
    >
    <div class="flex header_view">
        <div>工号：{{ itemRowClickdata.jobNumber }}</div>
        <div>部件图号：{{ itemRowClickdata.partDrawingNumber }}</div>
        <div>
              是否水压：
              <el-select
                style="width: 150px"
                v-model="hasHydraulic"
                size="mini"
                placeholder="是否水压"
              >
                <el-option label="是" value="0">否</el-option>
                <el-option label="否" value="1">是</el-option>
              </el-select>
        </div>
    </div>
     <div class="flexw">
        <el-tabs v-model="activeName"  @tab-click="handleClick">
        <el-tab-pane label="纵缝和环缝" name="1"></el-tab-pane>
        <el-tab-pane label="角焊缝" name="2"></el-tab-pane>
    </el-tabs>
     <div class="flex" style="align-items: center;">
      <div style="position: relative;display: flex;">
        <div style="padding-right: 10px;" >
          比例字段：
          <el-select
            placeholder="比例字段" size="mini"
            style="width: 240px" filterable multiple collapse-tags
            v-model="procedureSamplingProportionname"
          >
            <el-option v-for="(item,index) in procedureSamplingProportionList"  :key="index" :label="item.name1" :value="item.value1"> </el-option>
          </el-select>
        </div>
        <div style="padding-right: 10px;" >
          比例：
          <el-input
                clearable type="number" size="mini"
                placeholder="比例" maxlength="3"
                style="width: 100px"
                v-model.trim="procedureSamplingProportion"
              ></el-input>
        </div>
         <div style="padding-right: 10px;" >
          标准字段：
          <el-select size="mini"
            placeholder="标准字段"
            style="width: 240px" filterable multiple collapse-tags
            v-model="standardIdname"
          >
            <el-option v-for="(item,index) in procedureSamplingProportionList"  :key="index" :label="item.name2" :value="item.value2"> </el-option>
          </el-select>
        </div>
        <div style="padding-right: 10px;" >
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
                    v-for="opt in qcStandardOpt"
                    :key="opt.id"
                    :label="opt.momLLevelCode"
                    :value="opt.id"
                  ></el-option>
                </el-select>
       
        </div>
         <div style="display: flex;align-items: center;">
           <el-button size="mini"
            style="margin-right: 10px"
            @click="batchupdate"
          >
            批量修改
          </el-button>
     
         </div>
      </div>
     </div>
     </div>
      <VTable
        :isBorder="true"
        isType="selection"
        :Singlerow="false"
        :handleRow="false"
        ref="tableDataref"
        :columns="columns1Conf"
        :height="tableHeight2"
        @selection-change="handleSelectionChange"
        :table-data="tableData"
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
              clearable size="mini"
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
            <span v-if="conf.type === 'selectbz'&&!row[conf.prop]" @click="handleMaintainClick(row, conf.prop)">维护</span>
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
              @change="() => this.$forceUpdate()"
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
              v-model.number="row[conf.prop]"
              @keypress="onlyNumberKeyPress"
              placeholder="请输入"
            ></el-input>
          </template>
      </VTable>
     
    </modals>
  </div>
</template>

<script>
import util from "@/utils/utils.js";
import modals from "@/components/modal/modal.vue";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "weldingModel",
  components: {
    modals,
    VTable,
  },
  data() {
    return {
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
      hasHydraulic: "0", // 是否水压 0否 1是
      activeName: "1", //默认选中第一个tab
      tableHeight2: "", //列表高度
      tableData: [], //列表数据
      itemRowClickdata: {},
      columns1:[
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
        { prop: "sonMetal", label: "子材材质",  width: "130px" },
        { slot: "sonMetalDiameter", label: "子材外径", width: "120px" },
        { slot: "sonMetalThickness", label: "子材壁厚",  width: "120px" },
        { prop: "groove", label: "坡口形式", width: "100px" },
        { prop: "weldingMethod", width: "150px", label: "焊接方法" },
        { slot: "groovePicId", width: "150px", label: "坡口简图" },
        { slot: "weldPicId", width: "150px", label: "探伤简图" },
        
        
        { prop: "weldProcessName", label: "焊接工序", width: "150px" },
      ],
      columnsConf: [], // 动态列
      queryFlawDetectionSketch0: [], // 0焊缝坡口
      queryFlawDetectionSketch1: [], // 1焊缝简图数据
      ProcessOpt: [], //探伤方式选项
      qcStandardOpt: [], // 检验标准选项
      rawdataList: [], // 原始数据列表
    };
  },
  mounted() {
    window.onresize = () => {
      return (() => {
        this.tableHeight2 = window.innerHeight - 270 + "px";
      })();
    };
  },
  created() {
    this.tableHeight2 = window.innerHeight - 270 + "px";
    
  },
  computed:{
     columns1Conf() {
      return [].concat(this.columns1, this.columnsConf);
    },
  },
  methods: {
    handleMaintainClick(row, prop) {
    // 点击维护这一刻，才给当前行挂载标准下拉选项
    // 使用 $set 确保响应式更新
    this.$set(row, 'bzOpt', structuredClone(this.qcStandardOpt || []));
    // 有选项就默认赋值第一条，v-model绑定后下拉框直接显示
    if (row.bzOpt.length > 0) {
      this.$set(row, prop, row.bzOpt[0].id);
    }
    // 刷新表格视图，立马从“维护文字”切换成下拉选择框
    this.$nextTick(() => {
      if (this.$refs.tableDataref?.$refs.multipleTable) {
        this.$refs.tableDataref.$refs.multipleTable.doLayout();
      }
      // 强制更新视图
      this.$forceUpdate();
    });
  },
    // 保存
    async saveclick() {
      let queryData = this.tableData,
        columnsData = this.columnsConf;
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
          if(this.tableData.length == 0){ 
          this.$message({
            message: "暂无可保存的数据",
            type: "error",
          });
          return;
         }
        
      let loadingInstance = this.$Loading.service();
      this.$http.post(
              "/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/synchronizedSaveWeldModel",
              {
                partOrderId: this.itemRowClickdata.partOrderId,
                qcTaskData: queryData,
                hasHydraulic: this.hasHydraulic,
                isConventionalWeld: true,
              }
            ).then((res) => {
              loadingInstance.close();
              this.tableData = [];
              this.$message({
                message: "正在生成任务，请留意任务是否生成成功",
                type: "success",
              });
            });
      
    },
    // 获取选中的ids
    handleSelectionChange(e) {
      this.selectData = e;
    },
    // 批量修改
    batchupdate(){
      if(this.selectData.length==0){
        this.$message.error('请选择需要批量修改的数据');return
      }
      let loading = this.$loading({
        lock: true,
        text: '批量修改中...',
        spinner: 'el-icon-loading',
      });
      let targetTableData = this.tableData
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
          
          // ========== 赋值检验标准下拉框数据 ==========
          // 确保每一行都有检验标准下拉框的数据
          if (!item.bzOpt || item.bzOpt.length === 0) {
            item.bzOpt = this.qcStandardOpt || [];
          }
        }
      });

    this.tableData = newTableData;
    // 等待表格更新完成后再关闭 loading
    this.$nextTick(() => {
      loading.close();
      this.$message.success('批量修改完成');
    });
    this.procedureSamplingProportionname=[]
    this.procedureSamplingProportion=''
    this.standardIdname=[]
    this.standardId=''
    },
    // 优化4：抽离数字输入限制逻辑
    handleNumberInput(row, prop, val) {
      // 只保留数字，限制0-100
      const numVal = val.replace(/\D/g, '');
      const finalVal = numVal > 100 ? 100 : (numVal < 0 ? '' : numVal);
      this.$set(row, prop, finalVal);
      // 强制更新视图
      this.$nextTick(() => {
        this.$forceUpdate();
      });
    },
    // 优化：数字按键限制
    onlyNumberKeyPress(e) {
      return /[\d]/.test(String.fromCharCode(e.keyCode));
    },
    // 获取弹窗列表数据
    getquerySynchronizedWeldModel(){
         const loader = this.$Loading.service("加载中...");
        this.$http.post(`/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/querySynchronizedWeldModel`,
          {
            partOrderId: this.itemRowClickdata.partOrderId,
            hasHydraulic: this.hasHydraulic,
            partOrderName: this.itemRowClickdata.partDrawingName,
            isConventionalWeld: true,
          }
        ).then((res) => {
          loader.close();
        //   console.log(res);
          if(res.status == 200){
           this.rawdataList = JSON.parse(JSON.stringify(res.data));
           let arrlist=[]
           const keywords = ["纵缝", "环缝"];
            const keywords2 = ["角焊缝"];
            this.rawdataList.forEach((item) => {
                if(this.activeName == "1"){
                    if (keywords.some(word => item.weldTypeName.includes(word))) {
                      arrlist.push(item);
                    }
                }else{
                      if (keywords2.some(word => item.weldTypeName.includes(word))) {
                         arrlist.push(item);
                        }
                }
               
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
           this.processConventionalWeldData(arrlist);
          }else {
            this.columnsConf = []
            this.rawdataList = [];
            this.tableData = [];
          }
        
        });
    },
    // 优化：处理常规焊缝数据 - 异步分批处理，避免阻塞UI
    processConventionalWeldData(res) {
      // 显示 loading
      const loader = this.$Loading.service("加载中...");
      
      res.forEach(item => {
        item.id = util.generateuuid()
      })
      this.tableData = res;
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
        loader.close(); // 关闭 loading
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
        } else {
          // 所有数据处理完成，关闭 loading
          this.$nextTick(() => {
            loader.close();
            if (this.$refs.tableDataref) {
              this.$refs.tableDataref.$refs.multipleTable.doLayout();
            }
          });
        }
      };
      // 开始处理
      processBatch();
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
      this.$set(item, 'columnsdispatchId', []);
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
          
          // 使用 $set 确保响应式更新
          this.$set(item, colPrefix + suffixId, itemproce.procedureId);
          this.$set(item, colPrefix + suffixProp, itemproce.procedureSamplingProportion);
          this.$set(item, colPrefix + suffixStd, itemproce.standardId);
          dispatchIds[j] = {
            procedureDetail: colPrefix + suffixDispatch,
            value: itemproce.dispatchId,
          };
        }
        this.$set(item, 'columnsdispatchId', dispatchIds);
      }
      // 优化：下拉选项延迟初始化，只在需要时创建
      // 使用 $set 确保响应式更新
      if (!item._bzOptInitialized) {
        this.$set(item, 'bzOpt', this.qcStandardOpt || []);
        this.$set(item, '_bzOptInitialized', true);
      }
      
      // 不再冻结数据，确保响应式更新
      // if (item.proceduresProportions) {
      //   Object.freeze(item.proceduresProportions);
      // }
    },    // 获取检验标准（返回 Promise）
    getqcStandard() {
      return new Promise((resolve) => {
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
        this.$http.post(
          "/api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter",
          query
        ).then((res) => {
          this.qcStandardOpt = res.data.returnValue.result;
          resolve();
        }).catch(() => {
          resolve();
        });
      });
    },
    // 格式化检验标准
    qcStandardFormat(row, index) {
      row.qcStandardsId = row.qcStandard.id;
      row.qcStandardsName = row.qcStandard.momLLevelCode;
      this.$set(this.tableData, index, row);
    },
    // 格式化探伤工序
    ProcessFormat(row, index) {
      row.flawDetectProcessId = row.Process.id;
      row.flawDetectProcessCode = row.Process.momProcessName;
      this.$set(this.tableData, index, row);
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
    // 检验标准下拉框展开/收起时更新 bzOpt 数据
    setbzRowOpt(row, index, isVisible) {
      if (isVisible && (!row.bzOpt || row.bzOpt.length === 0)) {
        // 下拉框展开时，如果 bzOpt 为空，则从 qcStandardOpt 获取数据
        this.$set(row, 'bzOpt', this.qcStandardOpt || []);
      }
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
      this.$http.post(
        "/api/dgmompt/dgmomgl/v1.0/dgyjystandardprocessmaintenance_frm/extension/filter",
        this.$axiosdata(data)
      ).then((res) => {
        this.ProcessOpt = res.data.returnValue.result;
      });
    },
    //附件焊缝删除行
    tableData2del(index) {
      if (this.tableData.length == 1) {
        this.$message({ type: "error", message: "至少保留一条数据!" });
        return;
      }
      this.tableData.splice(index, 1);
    },
    // 格式化抽检比例
    ratioFormat(row) {
      if (!isNaN(row.samplingRatio)) {
        row.samplingRatio = Math.floor(Math.abs(row.samplingRatio));
      }
    },
     // 查询  0焊缝坡口 1焊缝简图数据
    queryFlawDetectionSketch(type) {
      this.$http.post(
        `/api/dgmompt/dgmomgl/v1.0/flawDetectionSketch/queryFlawDetectionSketch`,
        {
          currentPage: 1,
          pageSize: 200,
        }
      ).then((res) => {
        if(res.status == 200){
             if (res.data.code == 200) {
                if (res.data.result.length > 0) {
                    if (type == 0) {
                    this.queryFlawDetectionSketch0 = res.data.result.filter(
                        (item) => item.momDiagramType == "0"
                    );
                    } else {
                    this.queryFlawDetectionSketch1 = res.data.result.filter(
                        (item) => item.momDiagramType == "1"
                    );
                    }
                }
            } else {
            this.$message({
                message: res.data.message,
                type: "error",
            });
            }
        }
       
      });
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      } else {
        return "height:25px;font-weight: 400;font-size:13px";
      }
    },
    // 切换tab
    handleClick(tab) {
    //    let arrlist=[]
       this.activeName=tab.name;
       this.getquerySynchronizedWeldModel()
    //    setTimeout(() => {
    //      if(tab.name==1){
    //        let  keywords = ["纵缝", "环缝"];
    //         this.rawdataList.forEach((item) => {
    //             if (keywords.some(word => item.weldTypeName.includes(word))) {
    //               arrlist.push(item);
    //             }
    //         });
           
    //    }else{
    //        let  keywords = ["角焊缝"];
    //         this.rawdataList.forEach((item) => {
    //             if (keywords.some(word => item.weldTypeName.includes(word))) {
    //               arrlist.push(item);
    //             }
    //         });
    //    }
    //    this.processConventionalWeldData(arrlist);
    //    }, 100);
    },
    init(row) {
      this.activeName="1";
      this.itemRowClickdata = {...row};
     
      this.$refs.IssuedRecordmodal.handchange(true);
      this.queryFlawDetectionSketch(0);
      this.queryFlawDetectionSketch(1);
      this.getProcess();  // 获取探伤工序
      this.getqcStandard(); // 获取检验标准
      setTimeout(() => {
        //this.getquerySynchronizedWeldModel(); //获取列表数据
      }, 100);
    },

    // 获取PDF下发记录列表
    getIssuedRecord() {
      let loadingInstance = this.$Loading.service();
      const datas = {
        jobNumber: this.itemRowClickdata.jobNumber,
        partDrawingNumber: this.itemRowClickdata.partDrawingNumber,
      };
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/delegationIssuance/queryPdfIssueRecord",
          datas
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            this.tableData = res.data.data || [];
          } else {
            this.tableData = [];
          }
        });
    },
    // 关闭PDF下发记录弹窗
    cancellation() {
      this.tableData = [];
      this.$refs.IssuedRecordmodal.handchange(false);
    },
  },
};
</script>
<style scoped>
::v-deep .el-tabs__header {
    margin: 0px !important;
}
.header_view {
    align-items: center;
    flex-wrap: wrap;
    margin: auto;
}
.header_view > div {
    margin-right: 15px;
    margin-bottom: 10px;
}
</style>
