<template>
  <div>
     <modals
      ref="modal"
      modal_title="焊接记录填报"
      style="padding-top: 0"
      save_title="确 定"
      @cancellation="cancellation"
      top="4vh"
      :disabled="button_show"
      modal_width="95%"
      @save="saveclick"
    >
    <!-- 头部信息 -->
      <div class="flex" >
            <div class="bujian_header flex Datatemplate" style="border-top: none;border-bottom: none;margin-bottom: 0;flex-wrap: wrap;padding: 0;">
              <div>
                <span>工号：</span>{{ handleRowClickdata.jobnumber || "-" }}
              </div>
              <div>
                <span>部件图号：</span
                >{{ handleRowClickdata.partsdrawingnumber || "-" }}
              </div>
              <div>
                <span>焊接工艺规程编号：</span>{{handleRowClickdata.momzcwjandhc||'-'}}
              </div>
            </div>
            <div> </div>
      </div>
      <!-- tab @tab-click="handleClick"-->
      <el-tabs v-model="hanactiveName1" @tab-click="wpshandleClick">
        <el-tab-pane v-for="item in wpstabList" :key="item.wpsCode" :label="item.wpsCode" :name="item.wpsCode"></el-tab-pane>
      </el-tabs>
       <el-tabs v-model="hanactiveName2" @tab-click="hjhandleClick">
         <el-tab-pane name="1" v-for="item in hjtabstabList" :key="item.combineText" :label="item.combineText" :name="item.combineText">
            <template #label>
              <span v-if="item.hasData==1"><i class="el-icon-success" style="color: #5DB055;"></i></span>
              {{item.combineText}}
            </template>
          </el-tab-pane>
      </el-tabs>
      <div class="fx" style="padding:10px 0">填报类型：
        <!-- @change="handleChange" :disabled="!queryWeldReportdata.id"-->
        <el-radio-group v-model="weldType" :disabled="handleRowClickdata.WeldingRecordid?true:false" @change="weldTypeChange" >
          <el-radio label="0">自动焊焊接过程质量记录表</el-radio>
          <el-radio label="1">手动焊焊接过程质量记录表</el-radio>
        </el-radio-group>
      </div>
      <el-form size="small" label-width="80px">
        <div :style="{height:tableHeight,overflow: 'auto'}"  element-loading-text="加载中..." >
          <!-- 自动焊 -->
          <div v-if="weldType==0" style="height: 94%;display: flex;flex-direction: column;">
            <!--  -->
            <div style="flex: 1 1 0%;">
              <el-table :data="hanTableData1" highlight-current-row border :header-cell-style="tableHeaderColor" :cell-style="{ padding: '5px 0', 'font-size': '13px' }"
                >
                  <el-table-column
                    align="center"
                    type="index"
                    label="序号"
                    width="50"
                  >
                  </el-table-column>
                  <el-table-column align="center" prop="baseMetal1Spec" label="母材1材质规格">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="mini"
                        type="text"
                        v-model="scope.row.baseMetal1Spec"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="baseMetal2Spec" label="母材2材质规格">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="mini"
                        type="text"
                        v-model="scope.row.baseMetal2Spec"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="weldWireMarkSpec" label="焊丝/带,牌号规格">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="mini"
                        type="text"
                        v-model="scope.row.weldWireMarkSpec"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="weldWireTestNo" label="焊丝/带,试验号">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="mini"
                        type="text"
                        v-model="scope.row.weldWireTestNo"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="fluxMark" label="焊剂牌号">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="mini"
                        type="text"
                        v-model="scope.row.fluxMark"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="fluxNo" label="焊剂编号">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="mini"
                        type="text"
                        v-model="scope.row.fluxNo"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="weldSeamPosition" label="焊缝部位">
                    <template slot-scope="scope">
                      <el-select
                        style="width:98%"
                        v-model="scope.row.weldSeamPosition"
                        @change="weldSeamPosition_change(scope.row)"
                        filterable
                        size="mini"
                        placeholder="焊缝部位"
                      >
                        <el-option v-for="item in weldSeamPositionList" :key="item.weldSeamPositionList" :label="item.weldSeamPositionList" :value="item.weldSeamPositionList"></el-option>
                      </el-select>
                      <!-- <el-input
                        style="width: 98%;" clearable
                        size="small"
                        type="text"
                        v-model="scope.row.weldSeamPosition"
                        placeholder="请输入"
                      ></el-input> -->
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="grooveType" label="坡口形式">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="small"
                        type="text"
                        v-model="scope.row.grooveType"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="welderStampSign" label="焊工签名(焊工钢印)">
                  <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="small"
                        type="text"
                        v-model="scope.row.welderStampSign"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                
            </el-table>
            </div>
            <div style="flex: 1 1 0%;">
                <el-table :data="hanTableData2"  highlight-current-row border :header-cell-style="tableHeaderColor" :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
                <el-table-column label="序号" type="index" align="center"  width="50" />
                <!-- 动态渲染列，和配置列表一一对应 -->
                <el-table-column align="center" 
                  v-for="col in tableColumnList2" :width="col.key === 'weldTime' ? 240 : undefined"
                  :key="col.key"
                  :label="col.name"
                  :prop="col.key"
                >
                  <template #default="{ row }">
                    <!-- 1. 普通输入列：除了表面质量、施焊时间 -->
                    <el-input :disabled="row.show"
                      v-if="col.key !== 'surfaceQuality' && col.key !== 'weldTime'"
                      v-model="row[col.key]"
                      placeholder="请输入"
                      size="mini"
                    />

                    <!-- 2. 表面质量：双选项（符合/不符合，和你截图一致） -->
                    <template v-else-if="col.key === 'surfaceQuality'">
                      <el-radio
                        size="mini"
                        :disabled="row.show"
                        v-model="row.surfaceQuality"
                        label="0"
                      >
                        符合
                      </el-radio>

                      <el-radio
                        size="mini"
                        :disabled="row.show"
                        v-model="row.surfaceQuality"
                        label="1"
                      >
                        不符合
                      </el-radio>
                    </template>
                    <!-- 3. 施焊时间：区间日期选择器（Element UI 日期范围选择） -->
                    <el-date-picker style="width: 100%" :disabled="row.show"
                      v-else-if="col.key === 'weldTime'"
                      v-model="row.weldTime"
                      type="datetimerange"
                      range-separator="~"
                      start-placeholder="开始日期"
                      end-placeholder="结束日期"
                      format="yyyy-MM-dd HH:mm:ss"
                      value-format="yyyy-MM-dd HH:mm:ss"
                      size="mini"
                    />
                  </template>
                </el-table-column>
              </el-table>
            </div>
           
           </div>
           <!-- 手动焊 -->
           <div v-else style="height: 94%;display: flex;flex-direction: column;">
            <el-table :data="hanTableData1" highlight-current-row border :header-cell-style="tableHeaderColor" :cell-style="{ padding: '5px 0', 'font-size': '13px' }"
                >
                  <el-table-column
                    align="center"
                    type="index"
                    label="序号"
                    width="50"
                  >
                  </el-table-column>
                  <el-table-column align="center" prop="partAssemblyDrawNo" label="零、组件图号">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="mini"
                        type="text"
                        v-model="scope.row.partAssemblyDrawNo"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="weldSeamPosition" label="焊缝部位">
                    <template slot-scope="scope">
                      <el-select
                        style="width:98%"
                        v-model="scope.row.weldSeamPosition"
                        @change="weldSeamPosition_change(scope.row)"
                        filterable
                        size="mini"
                        placeholder="焊缝部位"
                      >
                        <el-option v-for="item in weldSeamPositionList" :key="item.weldSeamPositionList" :label="item.weldSeamPositionList" :value="item.weldSeamPositionList"></el-option>
                      </el-select>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="weldJointNum" label="焊接头数">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="mini"
                        type="text"
                        v-model="scope.row.weldJointNum"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="baseMetal1Spec" label="母材1材质规格">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="mini"
                        type="text"
                        v-model="scope.row.baseMetal1Spec"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="baseMetal2Spec" label="母材2材质规格">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="mini"
                        type="text"
                        v-model="scope.row.baseMetal2Spec"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="weldMaterialSpec" label="焊材牌号、规格">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="mini"
                        type="text"
                        v-model="scope.row.weldMaterialSpec"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="weldMaterialCheckNo" label="焊材检验编号">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="mini"
                        type="text"
                        v-model="scope.row.weldMaterialCheckNo"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="welderStampSign" label="焊工签名(焊工钢印)">
                    <template slot-scope="scope">
                      <el-input
                        style="width: 98%;" clearable
                        size="mini"
                        type="text"
                        v-model="scope.row.welderStampSign"
                        placeholder="请输入"
                      ></el-input>
                    </template>
                  </el-table-column>
                    <el-table-column align="center" prop="weldDate" width="200" label="焊接日期">
                    <template slot-scope="scope">
                       <el-date-picker
                        style="width: 100%" size="mini"
                        v-model="scope.row.weldDate"
                        type="datetime"
                        placeholder="选择日期时间">
                      </el-date-picker>
                    </template>
                  </el-table-column>
                 
            </el-table>
             <el-table :data="hanTableData2" highlight-current-row border :header-cell-style="tableHeaderColor" :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
              <el-table-column label="序号" type="index" align="center"  width="50" />
              <!-- 动态渲染列，和配置列表一一对应 -->
              <el-table-column align="center" 
                v-for="col in tableColumnList2" :width="col.key === 'weldTime' ? 240 : undefined"
                :key="col.key"
                :label="col.name"
                :prop="col.key"
              >
                <template #default="{ row }">
                  <!-- 1. 普通输入列：除了表面质量、施焊时间 -->
                  <el-input :disabled="row.show"
                    v-if="col.key !== 'surfaceQuality' && col.key !== 'weldTime'"
                    v-model.number="row[col.key]"
                    placeholder="请输入"
                    size="mini"
                  />
                  <!-- 2. 表面质量：双选项（符合/不符合，和你截图一致） -->
                  <template v-else-if="col.key === 'surfaceQuality'">
                      <el-radio
                        size="mini"
                        :disabled="row.show"
                        v-model="row.surfaceQuality"
                        label="0"
                      >
                        符合
                      </el-radio>

                      <el-radio
                        size="mini"
                        :disabled="row.show"
                        v-model="row.surfaceQuality"
                        label="1"
                      >
                        不符合
                      </el-radio>
                    </template>
                  <!-- 3. 施焊时间：区间日期选择器（Element UI 日期范围选择） -->
                  <el-date-picker style="width: 100%"
                    v-else-if="col.key === 'weldTime'" :disabled="row.show"
                    v-model="row.weldTime"
                    type="daterange"
                    range-separator="~"
                    start-placeholder="开始日期"
                    end-placeholder="结束日期"
                    format="yyyy-MM-dd"
                    value-format="yyyy-MM-dd"
                    size="mini"
                  />
                </template>
              </el-table-column>
            </el-table>
           </div>
          
        </div>
          <div class="fl">
              <div>制造分厂：{{handleRowClickdata.momFactoryShortName}}</div>
              <div>生产班组组长签名：{{handleRowClickdata.momIsTeamLeadername}}</div>
              <div>检查员：</div>
              <div style="width:170px">检查日期：</div>
            </div>
      </el-form>
    </modals>
 
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import util from "@/utils/utils.js";
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  name: "detail",
  components: {
    modals,
    VTable,
  },

  data() {
    return {
      weldSeamPositionList: [],//焊接缝部位下拉列表
      button_show:false,//是否开放保存按钮
      queryWeldReportdata: {}, // 焊接过程质量记录表数据
      queryWeldReportdataList: [], // 焊接过程质量记录表数据列表
      wpstabList: [], // wpsList: [], // 焊接过程质量记录表数据列表
      wpstabList: [], // wps列表数据
      hjtabstabList: [], // 焊接工序tab列表数据
      userName: '', // 当前登录人姓名
      weldType:'0', // 填报类型 0：自动焊 1：手动焊
      hanactiveName1:'',// // wps默认选中第一个
      hanactiveName2:'1',
      modal_title:'自动焊焊接过程质量记录表',
      tableColumnList2: [],
      hanTableData1: [], //探伤工序数据
      hanTableData2: [], //焊接工序数据
      handleRowClickdata: {},
      tableHeight: "",
    };
  },
  computed: {},
  watch: {},
  mounted() {
    // 监听浏览器窗口变化，动态计算表格高度，
    window.onresize = () => {
      return (() => {
        this.tableHeight = window.innerHeight - 370 + "px";
      })();
    };
  },
  created() {
    this.tableHeight = window.innerHeight - 370 + "px";
  },
  methods: {
    // 焊缝部位选择事件
    weldSeamPosition_change(row){
      this.weldSeamPositionList.forEach(item=>{
        if(item.weldSeamPosition==row.weldSeamPosition){
          row.grooveType=item.grooveType
          row.baseMetal1Spec=item.baseMetal1Spec
          row.baseMetal2Spec=item.baseMetal2Spec
          row.weldWireMarkSpec=item.weldWireMarkSpec
          row.weldWireTestNo=item.weldWireTestNo
          row.fluxMark=item.fluxMark
          row.fluxNo=item.fluxNo
          row.partAssemblyDrawNo=item.partAssemblyDrawNo
          row.weldJointNum=item.weldJointNum
        }
      })
      
    },
    // 获取wps工艺规程数据
    getqueryDataList(wpsnumber){
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/wps/queryDataList",{
        wpsnumber:wpsnumber,
        startpage:1,
        limitlength:20
      }).then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              if(res.data.data.length>0){
              this.$http.post("/api/dgmompt/dgmomgl/v1.0/wps/queryDetailList",{
                id:res.data.data[0].id,
              }).then((res) => {
                let datas=this.hjtabstabList.find(item =>item.combineText == this.hanactiveName2)
                  if (res.status == 200) {
                    if (res.data.status == 200) {
                      let  arr=[]
                      res.data.data.forEach(item=>{
                        if(item.fillermetaldiameter.includes(datas.momSpecifications.split('φ')[1])){
                          if(this.weldType==0){
                              arr.push({
                                actualPreheatTemp:item.maxyltemperature,
                                actualWeldCurrent:item.maxcurrent,
                                actualWeldVoltage:item.maxvoltage,
                                actualWireFeedSpeed:item.maxlineenergy,
                                actualWeldSpeed:item.protectivegas,
                                actualInterlayerTemp:item.maxyltemperature,
                                actualPostHeatTemp:item.maxhrtemperature,
                                actualPostHeatHour:item.maxhrtime,
                                show:true
                              })
                            }else{
                              arr.push({
                                shieldGasTypeConc:item.protectivegas,
                                actualWeldCurrent:item.maxcurrent,
                                actualWeldVoltage:item.maxvoltage,
                                actualInterlayerTemp:item.maxyltemperature,
                                show:true
                              })
                            }
                        }
                      })
                      this.hanTableData2=[...arr,...this.hanTableData2]
                    }
                  }
                })
              }
            }
          }
        }).catch((err) => {
          console.log('获取wps工艺规程数据失败',err);
        });
    },
    // 选择填报类型后，切换tab
    weldTypeChange(e) {
       this.weldTypealaist()
       this.getqueryWeldBaseInfo()
      if(this.queryWeldReportdata.id){
        this.getqueryWeldReport()
      }else{
        let datas=this.hjtabstabList.find(item =>item.combineText == this.hanactiveName2)
        this.getqueryDataList(datas.momWps)
      }
      
    },
    // 焊接工序点击tab切换
    hjhandleClick(tab) {
    //  console.log('焊接工序点击tab切换',tab);
     this.getqueryWeldReport()
     this.getqueryWeldBaseInfo()
    },
    // wps点击tab切换
    wpshandleClick(tab) {
    //  console.log('wps点击tab切换',tab);
     this.getqueryWeldReport()
     this.getqueryWeldBaseInfo()
    },
    // 1保存
    saveclick(e) {
      // if(!this.queryWeldReportdata.id){
      //   this.$message({
      //     type: "error",
      //     message: "暂无可保存的数据",
      //   });return
      // }
        this.hanTableData1.forEach(item => {
          item.weldType = this.weldType
          if(this.weldType == '1'){
            item.weldDate =item.weldDate?util.datachange(item.weldDate):''
          }
        })
         this.hanTableData2.forEach(item => {
          item.weldType = this.weldType
            if(this.weldType == '0'){
            item.weldStartTime =item.weldTime?util.datachange(item.weldTime[0]):''
            item.weldEndTime =item.weldTime?util.datachange(item.weldTime[1]):''
          }
        })
      
      let data=this.hjtabstabList.find(item =>item.combineText == this.hanactiveName2)
      let datas={
        'weldType': this.weldType,
        "id": this.queryWeldReportdata.id || '',
        "dispatchingOrderId": this.handleRowClickdata.id || '',
        "momzcwjandhc": this.hanactiveName1 || '',
        "momMaterialName": data.momMaterialName || '',
        "momMark": data.momMark || '',
        "momSpecifications": data.momSpecifications || '',
        "submitter": this.userName || '',
        "submitTime": util.datachange(new Date()),
        "manufactureBranch": this.handleRowClickdata.momFactoryShortName || '',
        "teamLeader": this.handleRowClickdata.momIsTeamLeadername || '',
        "weldBaseParamList": this.hanTableData1.filter(item=>!item.show),
        "weldActualParamList": this.hanTableData2.filter(item=>!item.show),
      }
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/addWeldReport", datas).then((res) => {
          this.$nextTick(() => { loadingInstance.close();});
          // console.log('保存',res);

          this.$emit('hansaveclick', this.handleRowClickdata.WeldingRecordid);
          if (res.status == 200) {
            if (res.data.status == 200) {
              this.$message({
                message: '保存成功',
                type: 'success'
              })
              // 保存成功后，更新tab列表数据状态
              let index = this.hjtabstabList.findIndex(item =>item.combineText == this.hanactiveName2)
              this.hjtabstabList[index].hasData = 1
              // 编辑保存后，关闭弹窗 刷新列表
              if(this.handleRowClickdata.WeldingRecordid){
                this.cancellation()
                this.$emit('hansaveclick', this.handleRowClickdata.WeldingRecordid);
              }
               
            } else {
              this.$message({
                message: res.data.info || '保存失败',
                type: 'error'
              })
            }
          }
        });
       
    },
    // 初始化列表头
     weldTypealaist(){
       if(this.weldType == '0'){
        this.hanTableData1=[
          {
            actualPreheatTemp: '',
            actualWeldCurrent: '',
            actualWeldVoltage: '',
            actualWireFeedSpeed: '',
            actualWeldSpeed: '',
            actualInterlayerTemp: '',
            actualPostHeatTemp: '',
            actualPostHeatHour: '',
            surfaceQuality: '0',
            // weldDate: '',
            weldJointNum: ''
          }
        ]
         this.tableColumnList2=[
        { name: '实际预热温度℃', key: 'actualPreheatTemp' },
        { name: '实际焊接电流A', key: 'actualWeldCurrent' },
        { name: '实际焊接电压V', key: 'actualWeldVoltage' },
        { name: '实际送丝速度m/h', key: 'actualWireFeedSpeed' },
        { name: '实际焊接速度m/h', key: 'actualWeldSpeed' },
        { name: '实际层间温度℃', key: 'actualInterlayerTemp' },
        { name: '实际后热温度℃', key: 'actualPostHeatTemp' },
        { name: '实际后热时间H', key: 'actualPostHeatHour' },
        { name: '表面质量', key: 'surfaceQuality' },
        { name: '施焊时间', key: 'weldTime' }
      ]
      this.hanTableData2=[{
        actualPreheatTemp: '',
        actualWeldCurrent: '',
        actualWeldVoltage: '',
        actualWireFeedSpeed: '',
        actualWeldSpeed: '',
        actualInterlayerTemp: '',
        actualPostHeatTemp: '',
        actualPostHeatHour: '',
        surfaceQuality: '0',
        weldTime: [],
        weldStartTime: '',
        weldEndTime: '',
        weldJointNum: ''
      }]
       }else{
        this.hanTableData1=[
          {
            actualPreheatTemp: '',
            actualInterlayerTemp: '',
            actualWeldCurrent: '',
            actualWeldVoltage: '',
            shieldGasTypeConc: '',
            surfaceQuality: '0',
            weldDate: '',
            weldJointNum: ''
          }
        ]
        this.tableColumnList2=[
            { name: '实际层间温度℃', key: 'actualInterlayerTemp' },
            { name: '实际施焊电流(A)', key: 'actualWeldCurrent' },
            { name: '实际施焊电压(V)', key: 'actualWeldVoltage' },
            { name: '保护气体种类、浓度', key: 'shieldGasTypeConc' },
            { name: '焊缝表面质量', key: 'surfaceQuality' }
          ]
          this.hanTableData2=[ {
            actualPreheatTemp: '',
            actualInterlayerTemp: '',
            actualWeldCurrent: '',
            actualWeldVoltage: '',
            shieldGasTypeConc: '',
            surfaceQuality: '0'
          }]
       }
        
     },
    // 初始化
    init(datas) {
      this.$refs.modal.handchange(true);
      this.handleRowClickdata = { ...datas };
      this.button_show=this.handleRowClickdata.update==true?false:true
      this.weldType='0'  //默认自动焊
      this.weldTypealaist()
      this.getWeldInfoByOrderId(); //查询头部tab wps，焊材
      this.getDefaultLoginPersonAndTeam(); //根据当前登录人
    },
    // 根据当前登录人
    getDefaultLoginPersonAndTeam() {
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/bendReporting/bendReportingForWork/getDefaultLoginPersonAndTeam" ).then((res) => {
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                this.userName = res.data.data[0].employeename;
              }
            }
          }
        });
    },
    // 查询焊接基础信息  第一个列表
    getqueryWeldBaseInfo() {
      let loadingInstance = this.$Loading.service();
      let datas=this.hjtabstabList.find(item =>item.combineText == this.hanactiveName2)
      let querydata={}
        querydata={
          dispatchingOrderId: this.handleRowClickdata.id, //派工单id
          momWps:this.hanactiveName1, //wps号
          momMark:datas.momMark || '', //焊材牌号
          momSpecifications:datas.momSpecifications || '', //焊材规格
        }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldBaseInfo", querydata).then((res) => {
          this.$nextTick(() => { loadingInstance.close();});
          // console.log('根据派工单ID查询焊接基础信息',res);
          if (res.status == 200) {
            this.weldSeamPositionList=res.data || []
          }else{
            this.weldSeamPositionList=[]
            this.$message.error('查询焊接基础信息失败')
          }
        });
    },
    // 根据派工单ID查询自动焊、手工焊数据
    getqueryWeldReport() {
      let loadingInstance = this.$Loading.service();
      let datas=this.hjtabstabList.find(item =>item.combineText == this.hanactiveName2)
      let querydata={}
      if(this.handleRowClickdata.WeldingRecordid){
        querydata={
          id:this.handleRowClickdata.WeldingRecordid
        }
      }else{
        querydata={
          dispatchingOrderId: this.handleRowClickdata.id, //派工单id
          momzcwjandhc:this.hanactiveName1, //wps号
          momMaterialName:datas.momMaterialName || '', //焊材类型
          momMark:datas.momMark || '', //焊材牌号
          momSpecifications:datas.momSpecifications || '', //焊材规格
          weldType:this.weldType, //焊接类型
        }
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldReport", querydata).then((res) => {
          this.$nextTick(() => { loadingInstance.close();});
          // console.log('根据派工单ID查询自动焊、手工焊数据',res);
          if (res.status == 200) {
            if (res.data.status == 200) {
              if(!res.data.data){
                this.queryWeldReportdata={}
                return
              }
              this.weldType=res.data.data.weldType || '0'
              this.weldTypealaist()
              this.queryWeldReportdata=res.data.data
              if(this.handleRowClickdata.WeldingRecordid){
                this.handleRowClickdata.momFactoryShortName=res.data.data.manufactureBranch || this.handleRowClickdata.momFactoryShortName || ''
                this.handleRowClickdata.momIsTeamLeadername=res.data.data.teamLeader || this.handleRowClickdata.momIsTeamLeadername || ''
              }
              if(res.data.data.weldBaseParamList.length>0){
                this.hanTableData1=res.data.data.weldBaseParamList
              }
              if (res.data.data.weldActualParamList.length > 0) {
              let newList = res.data.data.weldActualParamList.map(item => {
                return {
                  ...item,
                  weldTime: item.weldStartTime && item.weldEndTime 
                    ? [item.weldStartTime, item.weldEndTime] 
                    : []
                };
              });
              this.$set(this, 'hanTableData2', newList); // 强制 Vue 响应式更新
            }
            } else {
              this.queryWeldReportdata={}
            }
          }
        });
    },
    //   根据派工单ID查询自动焊、手工焊数据 tab
    getWeldInfoByOrderId() {
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/getWeldInfoByOrderId", { dispatchingOrderId: this.handleRowClickdata.id, }).then((res) => {
          this.$nextTick(() => { loadingInstance.close();});
          if (res.status == 200) {
            if (res.data.status == 200) {
              if(res.data.data.length==0){
                this.button_show=true //禁用底部保存按钮
                this.$message({
                  type: "error",
                  message: "该工序暂未进行焊材申领!",
                });return
              }
               this.button_show=false
              const list = res.data.data.map(item => ({
                ...item,
                combineText: `${item.momMark}_${item.momSpecifications}`
              }));
            // 2. 按 momWps 分组（先做成对象）
            const groupObj = {};
            list.forEach(item => {
              const key = item.momWps;
              if (!groupObj[key]) {
                groupObj[key] = [];
              }
              groupObj[key].push(item);
            });
            // 3. 转成你要的【数组+字段名】格式
            const groupResult = Object.entries(groupObj).map(([wpsCode, list]) => ({
              wpsCode: wpsCode,   // 把原来的key存到字段里
              list: list          // 分组的数组存到list字段
            }));
            this.wpstabList = groupResult;
            this.hanactiveName1 = groupResult.length > 0 ? groupResult[0].wpsCode : '';
            this.hjtabstabList =groupResult.length > 0 ? groupResult[0].list : [] ; //默认赋值第二级数据
            this.hanactiveName2 = this.hjtabstabList.length > 0 ? this.hjtabstabList[0].combineText : '';
            if(this.hanactiveName2){
              this.getqueryWeldReport()
              this.getqueryDataList(list[0].momWps)
            }
            }else{
              this.hanactiveName1 = '';
              this.wpstabList = [];
            }
          }
        });
    },
  
    //  表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    
    // 查看弹窗弹窗取消
    cancellation(e) {
       this.$refs.modal.handchange(false);
    },
  },
};
</script>
<style scoped lang="scss">
  ::v-deep .el-tabs__header{
    margin: 0;
  }
  /* 穿透 Element 样式，给目标行的单元格加底部内边距 */
  ::v-deep .el-table .target-row > td {
    padding-top: 15px !important; 
    padding-bottom:15px !important; 
    border-top: 1px dashed #5a5656;
    // border-bottom: 1px dashed #5a5656;
}

/* 关键：使用::v-deep 穿透scoped */
.tree-container {
  ::v-deep .el-tree-node.is-current > .el-tree-node__content {
    background-color: var(--color) !important; /* 更深的蓝色，可自定义 */
    color: #ffffff !important; /* 文字白色，对比更明显 */
    font-weight: bold !important;
    background-clip: content-box; /* 可选：防止背景溢出 */
  }

  /* 可选：优化hover样式，保持视觉统一 */
  ::v-deep .el-tree-node__content:hover {
    background-color: #e6f0ff !important;
  }
}
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 10px;
}
::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 10px;
}
.bujian_header > div > span:nth-child(1) {
  font-weight: 600;
}

.bujian_header > div {
  padding-right: 50px;
  padding-bottom: 5px;
}

.bujian_headers {
  padding: 15px 0;
  border-bottom: 1px solid #cfcdcd;
  border-top: 1px solid #cfcdcd;
  width: 100%;
  display: flex;
  justify-content: flex-start;
  margin-bottom: 15px;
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
</style>
