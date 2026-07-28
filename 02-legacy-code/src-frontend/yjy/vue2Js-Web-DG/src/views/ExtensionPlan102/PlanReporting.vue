<template>
    <div id="bgstyle">
        <el-dialog title="报工" center @closed="handleClose" append-to-body top="4vh" :visible.sync="dialogVisible"
            width="95%" :before-close="handleClose">
            <el-container v-loading="loading">
                <el-main style="padding-top: 0;height: 77vh;overflow: auto;">
                    <el-form size="mini" :inline="true" :model="formInline" class="MainHeader"
                        style="justify-content: flex-start;padding-bottom: 13px;">
                        <div><span>工号：</span>{{ formInline.momjobnumber }}</div>
                        <div><span>部件图号：</span>{{ formInline.mompartsdrawingnumber }}</div>
                        <div><span>零件图号：</span>{{ formInline.momcomponentdrawingno }}</div>
                        <div><span>派工量：</span>{{ formInline.momplanquantity }}</div>
                        <div><span>完成量：</span>{{ formInline.momcompletequantity }}</div>
                        <div style="margin-right:20px;font-size: 17px;"><span>单根焊口数:</span>{{
                            formInline.momoneweldjunction }}</div>
                    </el-form>
                    <div style="width: 100%;display: flex;height: 260px;" v-show="formInline.momstatus != 2">
                        <div style="width: 40%">
                            <div v-show="formInline.momstatus != 2" class="fx"
                                style="align-items: baseline;justify-content: space-between;">
                                <div
                                    style="display: flex;align-items: center;justify-content: space-between;width: 100%;">
                                    <div style="display: flex;align-items: center;">
                                        <span class="f-title-icon f-text-orna-manage">
                                            <i class="f-icon f-icon-page-title-administer"></i>
                                        </span>
                                        <h4>焊接报工</h4>
                                    </div>
                                    <el-button v-show="formInline.momstatus != 2"
                                        style="width: 100px;height: 40px;font-size: 18px;margin-right: 20px;"
                                        type="primary" class="btn bgcolor" @click="cf_click">报工
                                    </el-button>
                                </div>
                                <!-- <el-button  type="primary" class="btn  bgcolor" @click="shangliao_click">上料</el-button> -->
                            </div>
                            <div v-show="formInline.momstatus != 2"
                                style="display: flex;justify-content: space-between;">
                                <div>
                                    <el-radio-group @change="momweldingdirectionchange"
                                        v-model="ruleForm.momweldingdirection" style="padding: 10px;">
                                        <el-radio label="正焊" border>正焊</el-radio>
                                        <el-radio label="反焊" border>反焊</el-radio>
                                    </el-radio-group>
                                    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" v-show="!isRepairweld">
                                        <div style="display: flex;align-items: center;padding:10px 0 30px 0;">
                                            <span style="color: red;">*</span><span
                                                style="font-size: 18px;font-weight: 600;">头码：</span>
                                            <el-input class="ip" @change="headerblur" clearable style="width: 350px;"
                                                ref="autoFocus1" v-model="ruleForm.momheadercode"
                                                placeholder="请输入头码"></el-input>
                                            <el-button
                                                style="width: 80px;height: 50px;font-size: 18px;margin-left: 10px;"
                                                type="primary" class="btn  bgcolor" @click="codefocus(1)">头码</el-button>
                                        </div>
                                        <div style="display: flex;align-items: center;">
                                            <span style="color: red;">*</span><span
                                                style="font-size: 18px;font-weight: 600;">尾码：</span>
                                            <el-input class="ip" @change="headerblur" clearable ref="autoFocus1"
                                                style="width: 350px;" v-model="ruleForm.momtailcode"
                                                placeholder="请输入尾码"></el-input>
                                            <el-button
                                                style="width: 80px;height: 50px;font-size: 18px;margin-left: 10px;"
                                                type="primary" class="btn  bgcolor" @click="codefocus(2)">尾码</el-button>
                                        </div>
                                    </el-form>
                                </div>
                            </div>
                        </div>
                        <div style="width: 60%;">
                            <div style="height: 60vh;" v-loading="Feedingloading">
                                <div class="fx" style="justify-content: space-between;">
                                    <el-form>
                                        <el-form-item label="扫描条码:" style="display: flex;">
                                            <el-input clearable style="width: 400px;" class="ip"
                                                :disabled="hasParenthesesshow == true ? false : true"
                                                @keydown.enter.native.prevent @keyup.enter.native="momheadercodeenter"
                                                v-model="Feedingd.momheadercode" placeholder="请输入内容"></el-input>
                                        </el-form-item>
                                    </el-form>
                                    <div>
                                      <el-button type="primary" class="btn bgcolor" @click="viewChanges" :disabled="changeData.length===0">临改查看</el-button>
                                      <el-button type="primary" class="btn bgcolor" @click="sopview_change">SOP查看</el-button>
                                    </div>
                                </div>

                                <el-table :data="import_Data" :border="true" height="200px"
                                    :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
                                    <el-table-column align="center" type="index" label="序号" width="50">
                                    </el-table-column>
                                    <el-table-column label="管段号" prop="nowppgd" align="center"></el-table-column>
                                    <el-table-column label="在制品条码信息" prop="momtubecoiltopcode" align="center">
                                        <template slot-scope="{row}">
                                            <span>{{ row.momtubecoiltopcode }}</span>
                                        </template>
                                    </el-table-column>
                                    <el-table-column width="150" label="条码对应的管段号" prop="momnos"
                                        align="center"></el-table-column>
                                    <el-table-column label="管段预览" prop="momextensionform"
                                        align="center"></el-table-column>
                                    <el-table-column label="焊接方向" prop="momoverturn" align="center">
                                        <template slot-scope=" scope ">
                                            <span v-if="scope.row.momoverturn == '0'">正向</span>
                                            <span v-if="scope.row.momoverturn == '1'">反向</span>
                                        </template>
                                    </el-table-column>
                                    <el-table-column label="在制品特征" prop="mommaterialform" align="center">
                                        <template slot-scope=" scope ">
                                            <span v-if="scope.row.mommaterialform == '0'">整圈机焊后管圈</span>
                                            <span v-if="scope.row.mommaterialform == '1'">整圈弯管后管圈</span>
                                            <span v-if="scope.row.mommaterialform == '2'"> 装配管屏</span>
                                            <span v-if="scope.row.mommaterialform == '3'">热处理管屏</span>
                                            <span v-if="scope.row.mommaterialform == '4'">水压管屏</span>
                                            <span v-if="scope.row.mommaterialform == '5'">油包管屏</span>
                                            <span v-if="scope.row.mommaterialform == '6'">备料管段</span>
                                            <span v-if="scope.row.mommaterialform == '7'">非整圈机焊后管圈</span>
                                            <span v-if="scope.row.mommaterialform == '8'">非整圈弯后管圈</span>
                                        </template>
                                    </el-table-column>
                                    <el-table-column label="操作" width="80" prop="action" align="center">
                                        <template slot-scope=" scope ">
                                            <el-button size="mini" :disabled="!scope.row.momtubecoiltopcode"
                                                type="primary" class="btn  bgcolor" @click="del(scope)">清空</el-button>
                                        </template>
                                    </el-table-column>
                                </el-table>
                            </div>
                            <div style="display: flex;justify-content: center;">
                                <!-- <el-button size="mini" type="primary" :disabled="Feedingloading"
                                    @click="handleCloseFeeding" class="btn  bgcolor">取消</el-button> -->
                                <!-- <el-button size="mini" type="primary" @click="Feedingloading_submit"
                                    class="btn  bgcolor">报工</el-button> -->
                            </div>
                        </div>
                    </div>
                    <div style="width: 100%">
                        <div class="fx" style="align-items: baseline;">
                            <span class="f-title-icon f-text-orna-manage">
                                <i class="f-icon f-icon-page-title-administer"></i>
                            </span>
                            <h4>拼法详情</h4>
                        </div>
                        <div class="pfstyle" v-loading="loadingcard">
                            <div class="box-card" :key="index + '21'" v-for="(item, index) in CardList"
                                style="width:18%;margin: 0 10px 10px 0;position: relative;"
                                :style="{ backgroundColor: item.identificationcolor }">
                                <div class="yestop" v-if="item.show == 1">已上料</div>
                                <div style="width: 100%;display: flex;padding-bottom: 10px;">
                                    <div style="width: 50%;">段号:{{ item.momserialnumber }}</div>
                                    <div style="width: 50%;">长度:{{ item.momlength }}</div>
                                </div>
                                <div style="width: 100%;padding-bottom: 10px;">材质:{{ item.mommaterial }}</div>
                                <div style="width: 100%;display: flex;padding-bottom: 10px;">
                                    规格:{{ item.momspecification }}
                                    <!-- <div style="padding-bottom: 10px;width: 50%;">规格:{{ item.momspecification }}</div>
                                         <div style="padding-bottom: 10px;width: 50%;">焊材规格:-</div> -->
                                </div>
                                <div style="width: 100%;padding-bottom: 10px;">焊材牌号：{{item.momweldingwiregrade||'-'}}</div>
                                <div style="width: 100%;padding-bottom: 10px;">焊材规格：{{item.momweldingwirespecs||'-'}}</div>
                            </div>
                        </div>
                    </div>

                </el-main>
            </el-container>
        </el-dialog>
        <!-- 上料弹窗 已废弃 -->
        <el-dialog title="上料" center @closed="handleCloseFeeding" append-to-body top="20px"
            :visible.sync="FeedingdialogVisible" width="60%" :close-on-click-modal="handleCloseFeedingshow">
            <el-container v-loading="loading">
                <el-main>
                    <div class="fx" style="align-items: baseline;">
                        <span class="f-title-icon f-text-orna-manage">
                            <i class="f-icon f-icon-page-title-administer"></i>
                        </span>
                        <h4>材料条码</h4>
                    </div>
                    <div style="height: 60vh;" v-loading="Feedingloading">
                        <div>
                            <el-form>
                                <el-form-item label="扫描条码:" style="display: flex;">
                                    <el-input clearable style="width: 400px;"
                                        :disabled="hasParenthesesshow == true ? false : true" @keydown.enter.native.prevent
                                        @keyup.enter.native="momheadercodeenter" v-model="Feedingd.momheadercode"
                                        placeholder="请输入内容"></el-input>
                                </el-form-item>
                                <!-- <el-form-item label="尾码:" style="display: flex;">
                                     <el-input clearable style="width: 400px;" @keyup.enter.native="momheadercodeenter" v-model="Feedingd.momtailcode" placeholder="请输入内容"></el-input>
                                </el-form-item> -->
                            </el-form>
                        </div>
                        <div class="fx" style="align-items: baseline;">
                            <span class="f-title-icon f-text-orna-manage">
                                <i class="f-icon f-icon-page-title-administer"></i>
                            </span>
                            <div>
                                <h4>材料详情</h4>
                            </div>


                        </div>
                        <el-table :data="import_Data" :border="true" height="100px" header-row-class-name="table-title"
                            stripe>
                            <el-table-column align="center" type="index" label="序号" width="50">
                            </el-table-column>
                            <el-table-column label="管段号" prop="nowppgd" align="center"></el-table-column>
                            <el-table-column label="在制品条码信息" prop="momtubecoiltopcode" align="center">
                                <template slot-scope="{row}">
                                    <span>{{ row.momtubecoiltopcode }}</span>
                                </template>
                            </el-table-column>
                            <el-table-column label="条码对应的管段号" prop="momnos" align="center"></el-table-column>
                            <el-table-column label="管段预览" prop="momextensionform" align="center"></el-table-column>
                            <el-table-column label="操作" prop="action" align="center">
                                <template slot-scope=" scope ">
                                    <el-button size="mini" :disabled="!scope.row.momtubecoiltopcode" type="primary"
                                        class="btn  bgcolor" @click="del(scope)">清空</el-button>
                                </template>
                            </el-table-column>
                        </el-table>
                    </div>
                    <div style="display: flex;justify-content: center;">
                        <el-button size="mini" type="primary" :disabled="Feedingloading" @click="handleCloseFeeding"
                            class="btn  bgcolor">取消</el-button>
                        <el-button size="mini" type="primary" @click="Feedingloading_submit"
                            class="btn  bgcolor">报工</el-button>
                    </div>
                </el-main>
            </el-container>
        </el-dialog>
        <!-- sop列表 -->
        <el-dialog title="SOP列表" center @closed="handleCloseFeeding" append-to-body top="4vh"
            :visible.sync="soplist_popup" width="85%" :close-on-click-modal="handleCloseFeedingshow">
                    <!-- <div class="fx" style="padding-bottom: 10px"> <span>工序信息：</span><span style="color: red;">*</span>
                                <el-select  @change="get_sopdataList(1)" style="width: 300px;" clearable filterable placeholder="工序编码/名称" v-model="queryVo.standardProcessId">
                                    <el-option v-for="(item,index) in StandardprocessList" :key="index" :label="item.name" :value="item.id"></el-option>
                                </el-select>
                    </div> -->
                    <VTable :height="'64vh'" :isBorder="true" :isPagination="isPagination" @handlePageSize="handlePageSize" @handlePageNumber="handlePageNumber" :columns="sopcolumn" :table-data="soptableData">
                        <template slot="createdBy" slot-scope="{row}">
                        <span>{{ row.momCreateEdit.createdBy||'-' }}</span>
                        </template>
                        <template slot="createdOn" slot-scope="{row}">
                        <span>{{ row.momCreateEdit.createdOn||'-' }}</span>
                        </template>
                        <template slot="hasAvailable" slot-scope="{row}">
                            <el-tag v-if="row.hasAvailable=='1'" type="success" effect="dark">是</el-tag>
                            <el-tag v-else type="danger" effect="dark">否</el-tag>
                        </template>
                        <template slot="action" slot-scope="{row}">
                            <el-button class="bgcolor" type="primary"  @click="Preview_change(row)">预览</el-button>
                        </template>
                    </VTable>
        </el-dialog>
        <!-- 预览弹窗 -->
        <el-dialog :title="handledata.fileName" center @closed="handleClosePreview" append-to-body top="4vh"
            :visible.sync="Preview_popup" width="80%" :close-on-click-modal="handleCloseFeedingshow">
            <iframe :src="fileUrl" id="iframeBox" ref="iframeRef" frameborder="0" style="width: 100%; height: 75vh" ></iframe>
        </el-dialog>
        <!-- 扫码报错提示弹窗 -->
        <el-dialog title="温馨提示" center @closed="handleCloseprompt" append-to-body top="4vh" :close-on-click-modal="handleCloseFeedingshow" :visible.sync="prompt_popup" width="80%" >
            <div style="text-align: center;padding-bottom: 20px;font-size: 20px;color: red;">{{error_title}}</div>
            <VTable :height="'60vh'" :isBorder="true" :columns="promptcolumn" :table-data="prompttableData">
            </VTable>
            <span slot="footer" class="dialog-footer">
                <el-button type="primary" size="small" @click="handleCloseprompt">取 消</el-button>
            </span>
        </el-dialog>
        <ViewChange ref="VIEWCHANGE"></ViewChange>
    </div>
</template>
<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import utils from "@/utils/utils";
import ViewChange from "./ViewChange.vue";

export default {
    components: {
        VTable,
        ViewChange
    },
    data() {
        return {
            // 错误提示弹窗
            error_title:'',
            prompt_popup:false,
            prompttableData:[],
            promptcolumn:[
                {
                    label: "工号",
                    prop: "momjobnumber",
                    align: "center",
                },
                {
                    label: '部件图号',
                    prop: 'mompartdrawingnumber',
                    align: "center",
                },
                {
                    label: '零件图号',
                    prop: 'momcomponentdrawingno',
                    align: "center",
                },
                {
                    label: '头码',
                    prop: 'momtubecoiltopcode',
                    align: "center"
                },
                {
                    label: '尾码',
                    prop: 'momtubecoiltailcode',
                    align: "center"
                },
                {
                    label: '管段号',
                    prop: 'momnos',
                    align: "center"
                },
                {
                    label: '拼法ID',
                    width:'300',
                    prop: 'momspellingid',
                    align: "center"
                },
            ],

            viewBeginTime:'', //预览开始时间
            fileUrl:'', ///pdf预览地址
            queryVo: {
                standardProcessId: "", //
            },
            Preview_popup:false,  //文件预览弹窗
            handledata:{fileName:''},  //当前预览的数据
            StandardprocessList:[], //标准工序数据
            // sop列表分页参数
            isPagination: {
                pageNumber: 1,
                pageSize: 20,
                pageSizeOptions: [20, 30, 50, 100],
                total: 0,
            },
            sopcolumn: [
                {
                    label: "工序信息",
                    prop: "standardProcessname",
                    align: "center",
                },
                {
                    label: '工步信息',
                    prop: 'stepInformation',
                    align: "center",
                },
                {
                    label: 'SOP名称',
                    prop: 'sopName',
                    align: "center",
                },
                {
                    label: '文件名称',
                    prop: 'fileName',
                    align: "center"
                },
                {
                    label: '创建人',
                    slot: 'createdBy',
                    width: '100',
                    align: "center"
                },
                {
                    label: '创建时间',
                    slot: 'createdOn',
                    align: "center"
                },
                // {
                //     label: '是否启用',
                //     slot:'hasAvailable',
                //     width: '100',
                //     align: "center"
                // },
                {
                    label: '操作',
                    slot: 'action',
                    width: '120',
                    align: "center"
                },
            ],
            soptableData:[], //sop列表
            soplist_popup:false,  //sop列表
            hasParenthesesshow: true,   //是否禁用上料
            momnosstar: '',   //首段
            momnosend: '',   //尾段
            momserialnumbers: [],  //公用段管段

            import_Data: [],
            handleCloseFeedingshow: false,
            Feedingloading: false,
            // 上料弹窗输入框
            Feedingd: {
                momheadercode: '',
                momtailcode: '',
                momweldingdirection: '正焊',
            },

            FeedingdialogVisible: false,
            loading: false,
            loadingcard: false,
            ruleForm: {
                momheadercode: '',
                momtailcode: '',
                momweldingdirection: '正焊',
            },
            rules: {
                momheadercode: [
                    { required: true, message: '请输入头码', trigger: 'blur' },
                ],
                momtailcode: [
                    { required: true, message: '请输入尾码', trigger: 'blur' },
                ],
            },
            formInline: {},
            dialogVisible: false,
            CardList: [],
            isRepairweld: false,  //是否补报
            changeData:[],
        }
    },
    created() {
    },
    mounted() {


    },
    methods: {
        // 错误提示弹窗关闭
        handleCloseprompt(){
            this.prompt_popup=false
            this.prompttableData=[]
            this.error_title=''
        },

        // 预览关闭弹窗
        async handleClosePreview(){
            let datas={
                jobNumber:this.formInline.momjobnumber,
                partsDrawingNumber:this.formInline.mompartsdrawingnumber,
                componentDrawingNumber:this.formInline.momcomponentdrawingno,
                processNo:this.handledata.standardProcessId.standardProcessId_MomProcessCode,
                processName:this.handledata.standardProcessId.standardProcessId_MomProcessName,
                viewBeginTime:utils.datachange(this.viewBeginTime),
                viewEndTime:utils.datachange(),
                sopInfoId:this.handledata.id
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/sopViewRecords',datas)
        },
        // 预览
        Preview_change(row){
            this.handledata=row
            this.Preview_popup=true
            this.fileUrl='http://'+location.host+'/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/'+row.attachmentId
           
        },
        // 获取派工单详情
        async get_plandispatchdetail(){
            let res = await this.$get('/api/dgmompt/dgmomgl/v1.0/plandispatch_frm/'+this.formInline.momdispatchingdetailorderid)
            res.dispatchOrderId.dispatchOrderId_processNo
            this.get_Standardprocess(res.dispatchOrderId.dispatchOrderId_processNo)
        },
        // 获取标准工序维护数据
        async get_Standardprocess(e){
            let datas = {
                    datalist: [{name:'momProcessCode',value:e}],
                    IsUsePagination: false,
            };
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/dgyjystandardprocessmaintenance_frm/extension/filter',this.$Axiosdata(datas))
            if(res.returnValue.result.length>0){
                // res.returnValue.result.forEach(item=>{
                //     item.name=item.momProcessCode+'/'+item.momProcessName
                // })
                // this.StandardprocessList=res.returnValue.result
                // res.returnValue.result[0].momProcessCode
                  this.get_sopdataList('S214011110');  //获取sop列表
            }else{
                this.StandardprocessList=[]
            }
        },
        // 获取sop列表数据
        async get_sopdataList(e){
            // if (e == 1) { this.isPagination.pageNumber = 1 }
            this.$Loading.service();
            let datas = {
                datalist: [{name:'standardProcessId_MomProcessCode',value:e}],
                IsUsePagination: true,
                pageNumber: this.isPagination.pageNumber,
                pageSize: this.isPagination.pageSize,
            };
            for (var i in this.queryVo) {
            if (Array.isArray(this.queryVo[i])) {
                if (this.queryVo[i].length > 0) {
                datas.datalist.push({
                    name: i,
                    value: Array.isArray(this.queryVo[i])
                    ? this.queryVo[i].join(",")
                    : this.queryVo[i],
                    Compare:0,
                });
                }
            } else {
                if (this.queryVo[i]) {
                datas.datalist.push({
                    name: i,
                    value: this.queryVo[i],
                    Compare: 0,
                });
                }
            }
            }
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/sopinfopage_frm/extension/filter',this.$Axiosdata(datas))
            // console.log('获取列表数据',res)
            let loadingInstance = this.$Loading.service();
            this.$nextTick(() => { loadingInstance.close(); });
            if(res.returnValue.result.length>0){
                  res.returnValue.result.forEach(item=>{
                        item.elswitch=item.hasAvailable=='0'?false:true
                        item.standardProcessname=item.standardProcessId.standardProcessId_MomProcessCode+'/'+item.standardProcessId.standardProcessId_MomProcessName
                    })
                this.isPagination.total=res.returnValue.pagination.totalCount
                this.soptableData=res.returnValue.result
            }else{
                this.isPagination.total=0
                this.soptableData=[]
            }
         
        },
        //一页显示条数
        handlePageSize(e) {
        this.isPagination.pageSize = e;
        this.loadData();
        },
        // 页码
        handlePageNumber(e) {
            this.isPagination.pageNumber = e;
            this.loadData();
        },
        // sop查看按钮
        sopview_change(){
            this.get_plandispatchdetail()
            this.viewBeginTime=new Date()
            this.soptableData=[]
            this.queryVo.standardProcessId=''
            // this.get_Standardprocess()  //获取标准工序数据
            // this.get_sopdataList();  //获取sop列表
            this.soplist_popup=true
      },
      // 查看变更
      viewChanges () {
          this.$refs.VIEWCHANGE.init(this.changeData)
      },
      getChangeData () {
        this.$post("/api/dgmompt/dgmomgl/v1.0/partChangeInfo/queryDataList", {
          momjobnumber: this.formInline.momjobnumber,
           mompartdrawingno: this.formInline.mompartsdrawingnumber,
          limitlength: 999,
           startpage:1
        }).then(res => {
          this.changeData = res.data || [];
          })
        },
        // 表头样式
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return 'background-color: #F0F0F1;color:black;font-size:14px;font-weight: 600;height:42px;'
            }
        },
        // 头码尾码 聚焦事件
        async codefocus(e) {
            if (e == 1) {
                this.ruleForm.momheadercode = ''
            } else {
                this.ruleForm.momtailcode = ''
            }
            if (!this.ruleForm.momheadercode || !this.ruleForm.momtailcode) {
                const loading = this.$loading({
                    lock: true,
                    text: "获取中...",
                    spinner: "el-icon-loading",
                });
                let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/getHeadAndTailCode/' + this.formInline.momproductionlinesid, {})
                loading.close();
                if (res.code == 200) {
                    if (e == 1) {
                        this.ruleForm.momheadercode = res.data
                    } else {
                        this.ruleForm.momtailcode = res.data
                    }
                } else {
                    this.$message({ message: res.msg, type: 'error' }); return
                }
            }
        },
        // 报工判断
        async Feedingloading_submit() {
            if (this.import_Data.length == 0) {
                this.$message({ message: '当前任务不需要上料操作！', type: 'error' }); return
            }
            for (let index = 0; index < this.import_Data.length; index++) {
                if (!this.import_Data[index].momnos) {
                    this.$message({ message: '当前任务还未完成上料！', type: 'error' }); return
                }
            }
            this.formInline.extensionPlanInfoList = this.import_Data
            this.loading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/extensionPlanReportWork', {
                ...this.formInline,
                ...this.ruleForm
            })
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'
                });
                this.handleCloseFeeding()
                this.$emit('search_click')
                this.saveinitdata()

            } else {
                this.loading = false
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
            }
        },
        del(e) {
            this.import_Data[e.$index].mommaterialform = null
            this.import_Data[e.$index].momnos = ''
            this.import_Data[e.$index].momby3 = ''
            this.import_Data[e.$index].momoverturn = ''
            this.import_Data[e.$index].momtubecoiltopcode = ''
            this.import_Data[e.$index].id = ''
            this.import_Data[e.$index].momextensionform = ''

            this.Feedingd.momheadercode = ''
            if (this.ruleForm.momheadercode == e.row.tm || this.ruleForm.momheadercode == e.row.wm) {
                this.ruleForm.momheadercode = ''
            }
            if (this.ruleForm.momtailcode == e.row.tm || this.ruleForm.momtailcode == e.row.wm) {
                this.ruleForm.momtailcode = ''
            }
            this.import_Data[e.$index].tm = ''
            this.import_Data[e.$index].wm = ''
            e.row.gdh.forEach(item => {
                this.CardList.forEach(item2 => {
                    if (item == item2.momserialnumber) {
                        item2.show = ''
                    }
                })
            })
        },
        // 上料按钮点击
        shangliao_click() {
            this.FeedingdialogVisible = true
            this.getdata()
        },
        // 获取数据
        async getdata() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/checkScanCodeToLoadMaterial', {
                ...this.formInline,
                // ...this.Feedingd
            })
            if (res.code == 200) {
                let momserialnumbers = []
                res.data.forEach(item => {
                    momserialnumbers.push(item.nowppgd)
                })
                this.momserialnumbers = momserialnumbers
                this.import_Data = res.data
                this.searchdata()
                this.getChangeData();
            } else {
                this.$message({ message: res.msg, type: 'error' })
            }
        },
        splitByParentheses(text) {
            // 使用正则表达式匹配括号，并将其替换为空字符串
            var result = text.replace(/[()]/g, '');
            // 返回替换后的结果
            return result;
        },

        hasParentheses(text) {
            for (var i = 0; i < text.length; i++) {
                if (text[i] === '(' || text[i] === ')') {
                    return true; // 如果找到括号，返回 true
                }
            }
            return false; // 如果循环结束都没有找到括号，返回 false
        },
        // 根据在制品条码，查询对应的在制品信息列表
        async get_errorData(){
            const loading = this.$loading({lock: true,text: "获取中...", spinner: "el-icon-loading",});
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/findZzpInfoByCode/'+this.Feedingd.momheadercode, {})
            loading.close()
            // console.log('根据在制品条码，查询对应的在制品信息列表',res)
            if (res.code == 200) {
               this.prompttableData=res.data||[]
            } else {
                this.$message({ message: res.msg, type: 'error' }); return
            }
        },
        // 头码 尾码  回车
        async momheadercodeenter() {
            for (let index = 0; index < this.import_Data.length; index++) {
                if (this.import_Data[index].momtubecoiltopcode) {
                    this.import_Data[index].momtubecoiltopcode2 = this.import_Data[index].momtubecoiltopcode.split('/')
                }
                if (this.import_Data[index].momtubecoiltopcode2 && this.import_Data[index].momtubecoiltopcode2.length > 0) {
                    if (this.Feedingd.momheadercode == this.import_Data[index].momtubecoiltopcode2[0]) {
                        this.$message({ message: '当前条码已上料！', type: 'error' }); return
                    }
                }

            }
            if (this.CardList.length == 0) {
                this.$message({ message: '暂无可上料数据', type: 'error' }); return
            }
            if (this.import_Data.length == 0) {
                this.$message({ message: '当前任务不需要上料操作！', type: 'error' }); return
            }
            if (!this.Feedingd.momheadercode) {
                this.$message({ message: '请输入条码', type: 'error' }); return
            }
            let nowyjppgd = []
            this.import_Data.forEach(item => {
                if (item.momnos) {
                    nowyjppgd.push(item.nowppgd)
                }
                item.momnosarr = this.splitByParentheses(item.nowppgd)
                item.momnosarrlist = item.nowppgd.split('+')
                item.momnosnum1 = item.momnosarrlist[0]
                item.momnosnum2 = item.momnosarrlist[item.momnosarrlist.length - 1]
            })
            const loading = this.$loading({
                lock: true,
                text: "获取中...",
                spinner: "el-icon-loading",
            });
            this.formInline.nowyjppgd = nowyjppgd.join(',')
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/scanCodeToLoadMaterial', {
                ...this.formInline,
                ...this.Feedingd
            })
            loading.close()
            if (res.code == 200) {
                let gettime = new Date().getTime()
                this.gettime = gettime
                if (this.import_Data.length > 0) {
                    let gdh = []
                    this.import_Data.forEach(item => {
                        if (res.data.nowppgd == item.nowppgd) {
                            item.mommaterialform = res.data.mommaterialform
                            item.gettime = gettime
                            item.id = res.data.id,
                                item.momby3 = res.data.momby3
                            item.momnos = res.data.momnos
                            item.momoverturn = res.data.momoverturn
                            item.momtubecoiltopcode = res.data.momtubecoiltopcode + '/' + res.data.momtubecoiltailcode,
                                item.tm = res.data.momtubecoiltopcode
                            item.wm = res.data.momtubecoiltailcode
                            item.momextensionform = res.data.momextensionform
                            if (item.gettime = item.gettime) {
                                item.gdh = item.nowppgd.split('+')
                                gdh = item.gdh
                            }
                        }
                    })
                    gdh.forEach(item => {
                        this.CardList.forEach(item2 => {
                            if (item == item2.momserialnumber) {
                                item2.show = 1
                            }
                        })
                    })
                    this.Feedingd.momheadercode = ''
                    this.import_Data.forEach(item => {
                        if (this.momnosstar == item.momnosnum1) {
                            if (this.ruleForm.momweldingdirection == '正焊') {
                                this.ruleForm.momheadercode = item.tm
                            } else {
                                this.ruleForm.momtailcode = item.tm
                            }
                        }
                        if (this.momnosend == item.momnosnum2) {
                            if (this.ruleForm.momweldingdirection == '正焊') {
                                this.ruleForm.momtailcode = item.wm
                            } else {
                                this.ruleForm.momheadercode = item.wm
                            }
                        }
                    })
                }
             
                // this.Feedingloading=false
            } else {
                this.error_title=res.msg
                this.prompt_popup=true
                setTimeout(() => {
                    this.get_errorData()
                }, 200);
                // this.$message({ message: res.msg, type: 'error' }); return
            }

        },
        headerblur() {
            if (this.ruleForm.momheadercode) {
                // this.$refs.autoFocus1.focus();
            } else {
                // this.$refs.autoFocus.focus();
            }
        },//改变
        sctime(value) {
            this.ruleForm[value] = new Date().getTime()
        },
        momweldingdirectionchange(value) {

            this.searchdata()
        },
        async searchdata() {
            this.loadingcard = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/findPfMxListByID', {
                momjobnumber:this.formInline.momjobnumber,
                        mompartsdrawingnumber:this.formInline.mompartsdrawingnumber,
                        momcomponentdrawingno:this.formInline.momcomponentdrawingno,
                momspellingid: this.formInline.momspellingid,
                momspellingdetail: this.formInline.momspellingdetail,
                hjfs: this.ruleForm.momweldingdirection == '正焊' ? 'asc' : 'desc',
                momnos: this.formInline.momnos,
                momserialnumbers: this.momserialnumbers.join(",")
            })
            this.loadingcard = false
            if (res.code != 200) {
                this.$message({ message: res.msg, type: 'error' });
            } else {
                this.CardList = res.data
            }

        },
        // 上料弹窗关闭
        handleCloseFeeding() {
            this.soplist_popup=false
            this.FeedingdialogVisible = false
            this.Feedingd.momheadercode = ''
            this.Feedingd.momtailcode = ''
        },
        handleClose() {

            this.dialogVisible = false
            this.ruleForm = {
                momheadercode: '',
                momtailcode: '',
                momweldingdirection: '',
            }
            this.CardList = []
        },
      init (row) {
            this.formInline = JSON.parse(JSON.stringify(row))
            this.formInline.momby2 = '102机焊'
            this.Feedingd.momweldingdirection = this.formInline.momweldtype == '0' ? '正焊' : '反焊'
            this.ruleForm.momweldingdirection = this.formInline.momweldtype == '0' ? '正焊' : '反焊'
            this.dialogVisible = true
            this.hasParenthesesshow = this.hasParentheses(this.formInline.momnos)
            let momnosarr = this.splitByParentheses(this.formInline.momnos)
            let momnosarrlist = momnosarr.split('+')
            this.momnosstar = momnosarrlist[0]
            this.momnosend = momnosarrlist[momnosarrlist.length - 1]
            this.isRepairweld = row.momrepairweld == '1' ? true : false;
        
            this.$nextTick((_) => {
                if (this.ruleForm.momheadercode) {
                    // this.$refs.autoFocus1.focus();
                } else {
                    // this.$refs.autoFocus.focus();
                }
            })

        },
      async cf_click () {
          let url = "/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/extensionPlanReportWorkBB";
        
            if (this.formInline.momrepairweld !== "1") {
              // 非补报
              url = "/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/extensionPlanReportWork";
              if (!this.ruleForm.momheadercode) {
                  this.$message({ title: '温馨提示', message: '请输入头码', type: 'error' }); return
              }
              if (!this.ruleForm.momtailcode) {
                  this.$message({ title: '温馨提示', message: '请输入尾码', type: 'error' }); return
              }
              for (let index = 0; index < this.import_Data.length; index++) {
                  if (!this.import_Data[index].momnos) {
                      this.$message({ message: '当前任务还未完成上料,请先扫码上料后再点击报工操作！', type: 'error' }); return
                  }
              }
              this.formInline.extensionPlanInfoList = this.import_Data
            } else {
              // 补报
              this.ruleForm.momheadercode = '';
              this.ruleForm.momtailcode = '';
              this.formInline.extensionPlanInfoList = null;
            }
            this.loading = true

            let res = await this.$post(url, {
                ...this.formInline,
                ...this.ruleForm
            })
            if (res.code == 200) {
                this.$notify({title: '成功', message: res.msg, type: 'success' });
                this.import_Data.forEach(item => {
                    item.momnos = ''
                    item.momoverturn = ''
                    item.momtubecoiltopcode = ''
                    item.id = ''
                    item.momextensionform = ''
                    item.tm = ''
                    item.wm = ''
                    item.mommaterialform = null
                })
                this.ruleForm.momheadercode = ''
                this.ruleForm.momtailcode = ''
                this.searchdata()
                this.$emit('search_click')
                this.saveinitdata()
            } else {
                this.loading = false
                this.$message({message: res.msg, type: 'warning'});
            }
        },
        async saveinitdata() {
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/findExtensionPlanList' + '/' + 1 + "/" + 1, {
                id: this.formInline.id
            })
            this.formInline = { ...res.data[0] }
            if (this.formInline.momplanquantity == this.formInline.momcompletequantity) {
                this.handleClose()
                this.$emit('search_click')
            }
            this.ruleForm = {
                momheadercode: '',
                momtailcode: '',
                momweldingdirection: '正焊',
            }
            this.loading = false
        }
    }
}
</script>
<style scoped>
.box-card {
    padding: 10px;
    border-radius: 10px;
    overflow: hidden;
}

.el-input {
    height: 50px;
    line-height: 50px;
}

.ip /deep/.el-input__inner {
    font-size: 34px;
    font-weight: 600;
    height: 50px;
    line-height: 50px;
}

.yestop {
    background-color: red;
    color: white;
    padding: 2px 10px;
    border-radius: 0 0 0 5px;
    position: absolute;
    top: 0;
    right: 0;
}

.bgbtnstyle {
    padding-right: 100px;

}

#spmain {
    padding: 10px
}

.MainHeader>div>span {
    font-weight: 600;
}

.MainHeader>div {
    margin-right: 30px;
    font-size: 17px;
}

.MainHeader {
    display: flex;
    justify-content: flex-start;
}

.pfstyle {
    display: flex;
    flex-wrap: wrap;
    min-width: 100%;
}

.bgstyle {
    font-size: 24px;
}
</style>