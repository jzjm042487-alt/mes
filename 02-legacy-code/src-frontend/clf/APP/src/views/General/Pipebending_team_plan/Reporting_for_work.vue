<template>
    <div class="fx-col" style="height: 100%;background-color: #fff;overflow: auto;">
        <main class="parent">
            <!-- 任务详情 -->
              <div class="fx" style="justify-content: flex-end;padding-top: 10px;padding-right: 10px;">
                     <el-button type="primary" size="small" :disabled="queryDataList.length==0" @click="elbow_detail(3)">临改查看</el-button>
                        <el-button style="margin-left: 10px;" type="primary" size="small" @click="elbow_detail(1)">弯管详情</el-button>
                        <el-button style="margin-left: 10px;"  type="primary" size="small" @click="popup=true">报工记录</el-button>
                        <el-button style="margin-left: 10px;"  type="primary" size="small" @click="elbow_detail(2)">SOP查看</el-button>
                   </div>
            <el-descriptions :column="2" class="minbox" style="overflow: hidden;" v-if="status_type==0">
               
                <el-descriptions-item min-width="130px" label="工号:">{{ clickdata.jobNumber }}</el-descriptions-item>
                <el-descriptions-item label="部件号:">{{ clickdata.partsDrawingNumber ||'-'}}</el-descriptions-item>
                <el-descriptions-item  label="零件名:">{{ clickdata.componentDrawingName||'-' }}</el-descriptions-item>
                <el-descriptions-item label="零件号:">{{ clickdata.componentDrawingNumber ||'-'}}</el-descriptions-item>
                <el-descriptions-item label="派工量:">{{ clickdata.qty}}
                </el-descriptions-item>
                <el-descriptions-item label="完成量:">{{ clickdata.finishQty}}
                </el-descriptions-item>
            </el-descriptions>
            <div style="border-bottom:1px solid #e5e2e2;width:100%"></div>
            <!-- 扫码上料 -->
            <div class="fx" style="width: 96%;margin: auto;justify-content: space-between;padding-top: 10px;">
                 <span>扫码上料</span>
                 <div class="fx">
                    <button style="margin-right: 10px;" class="btn bgcolor" @click="abnormal_change(1)">新增异常</button>
                    <button  class="btn bgcolor" @click="abnormal_change(2)">异常记录</button>
                    <!-- <button style="margin-left: 10px;" class="btn  bgcolor" @click="elbow_detail(2)">SOP查看</button> -->
                 </div>
              </div>
            <el-descriptions :column="1" class="minbox">
                <el-descriptions-item  label="管圈条码:" >
                    <el-input size="default" v-model="ScanCode.momTubeCoilTopCode" clearable @keyup.enter="momTubeCoilTopCodeclick" placeholder="管圈条码"
                        style="margin-right: 5px;width:60%">  </el-input>
                      <button  class="btn  bgcolor" @click="addscanQRCode">扫码</button>
                </el-descriptions-item>
                <el-descriptions-item  label="工号:" v-if="status_type==1">{{ ScanCode.momJobNumber||'-' }}</el-descriptions-item>
                <el-descriptions-item  label="零件图号:" v-if="status_type==1">{{ ScanCode.momPartDrawingNumber||'-' }}</el-descriptions-item>
                <el-descriptions-item  label="机焊时间:" >{{ ScanCode.momCreateEditCreatedOn||'-' }}</el-descriptions-item>
                <el-descriptions-item  label="机焊报工人员:">{{ ScanCode.reportingWorkers||'-' }}</el-descriptions-item>
                <el-descriptions-item  label="部件图号:">{{ ScanCode.momComponentDrawingNo ||'-'}}</el-descriptions-item>
                <el-descriptions-item  label="连续管段:">{{ ScanCode.momNos ||'-'}}</el-descriptions-item>
                <el-descriptions-item  label="下料长度:" v-if="ScanCode.lineEdgeLibraryInfo">{{ ScanCode.lineEdgeLibraryInfo.cuttingLength ||'-'}}</el-descriptions-item>
                <el-descriptions-item  label="弯头数:" v-if="ScanCode.lineEdgeLibraryInfo">{{ ScanCode.lineEdgeLibraryInfo.numberOfBends ||'-'}}</el-descriptions-item>
                <el-descriptions-item  label="规格:" v-if="ScanCode.lineEdgeLibraryInfo">{{ ScanCode.lineEdgeLibraryInfo.spec ||'-'}}</el-descriptions-item>
                <el-descriptions-item  label="材质:" v-if="ScanCode.lineEdgeLibraryInfo">{{ ScanCode.lineEdgeLibraryInfo.material ||'-'}}</el-descriptions-item>
                <el-descriptions-item  label="弯管信息:"  v-if="status_type==1">{{ ScanCode.bendRegionJson||'-' }}</el-descriptions-item>
               
            </el-descriptions>
            <div style="border-bottom:1px solid #e5e2e2;width:100%"></div>
             <!-- 上料情况 -->
             <el-descriptions :column="1" class="minbox" style="padding-bottom:0">
                <el-descriptions-item label="上料情况" ></el-descriptions-item>
            </el-descriptions>
            <div class="fx" style="width:95%;margin:auto;align-items: center" >
                    <div>小组选择：</div>
                    <!-- clearable -->
                    <el-select style="width: 76%;" :disabled="listData.length==0" v-model="groupid" @change="groupchange" placeholder="小组选择"  >
                        <el-option v-for="item in groupdata" :key="item.teamId" :label="item.teamName" :value="item.teamId">
                        </el-option>
                    </el-select>
            </div>

            <VTable :tableData="userdata" height="150px" :columns="usercolumns" :ispagination="ispagination">
                <template  v-slot:action="scope">
                    <button  class="btn bgcolor" @click="deletechange(scope,1)">删除</button>
                </template>
            </VTable>
            <VTable :tableData="listData" :columns="columns" :ispagination="ispagination">
                <template  v-slot:action="scope">
                    <button  class="btn bgcolor" @click="deletechange(scope,2)">删除</button>
                </template>
            </VTable>
            <div style="height: 60px;"></div>
             <!-- 底部按钮 -->
             <div class="button_bottom">
                <button  class="btn bgcolor" @click="work_change(2)">取 消</button>
                <button  class="btn bgcolor" @click="work_change(1)">报 工</button>
            </div>
             <!-- 选择人员 -->
            <el-drawer v-model="drawer" direction="btt" size="65vh" :close-on-click-modal="true"  :with-header="false">
                <div class="drawer_header_view">
                    <div @click="drawer=false">取消</div>
                    <div @click="user_save">确定</div>
                </div>
                <div style="padding-top: 40px;">
                    <div class="userlist_center" v-for="(item,index) in userList" :key="index" @click="name_click(index)">
                    <div :class="item.show==true?'userlist_name':''"><el-icon v-if="item.show==true" color="#1989fa" size="18"><Check /></el-icon> {{ item.momUserName }}</div>
                    </div>
                </div>
            </el-drawer>
        <!-- 弯管详情 -->
        <el-drawer v-model="elbowdetailpopup" direction="btt" size="85vh" :close-on-click-modal="true" :with-header="false">
            <div class="drawer_header_view">
                    <div></div>
                    <div>弯管详情</div>
                    <div></div>
            </div>
             <div style="padding-top:30px;word-wrap:break-word;text-align: left;">
               {{ elbowContentdata }}
            </div>
        </el-drawer>
        <!-- 报工记录 -->
        <el-drawer v-model="popup" direction="btt" size="85vh" :close-on-click-modal="true" :with-header="false">
            <div class="drawer_header_view">
                    <div></div>
                    <div>报工记录</div>
                    <div></div>
            </div>
             <div style="padding-top:30px">
            <ListCard :Data="Partselection_data" :field-conf="fieldConf"  :column=2>
            </ListCard>
        </div>
        </el-drawer>
        <!-- 新增异常 -->
        <el-drawer v-model="addabnormal_popup" direction="ttb" size="60vh" :close-on-click-modal="false" :with-header="false">
            <div class="drawer_header_view">
                    <div></div>
                    <div>新增异常</div>
                    <div></div>
            </div>
            <div style="margin-top:30px">
                <div style="height: 20px;"></div>
                <div class="fx addabnormal_center">
                    <div style="width:25%;">工号：<span style="color: red;">*</span></div>
                    <el-input  size="large" style="width: 75%;" v-model="addabnormal.jobNumber"  placeholder="工号" clearable/>
                </div>
                <div class="fx addabnormal_center">
                    <div style="width:25%;">部件图号：<span style="color: red;">*</span></div>
                    <el-input  size="large" style="width: 75%;" v-model="addabnormal.partsDrawingNumber"  placeholder="部件图号" clearable/>
                </div>
                <div class="fx addabnormal_center">
                    <div style="width:25%;">零件图号：</div>
                    <el-input  size="large" style="width: 75%;" v-model="addabnormal.componentDrawingNumber"  placeholder="零件图号" clearable/>
                </div>
                <div class="fx addabnormal_center">
                    <div style="width:25%;">异常类型：</div>
                    <el-select style="width: 75%;" v-model="addabnormal.errorDetail" @change="errorDetailchange"  placeholder="异常类型"  >
                        <el-option label="有码" value="有码"></el-option>
                        <el-option label="无码" value="无码"></el-option>
                        <el-option label="其他" value="其他"></el-option>
                    </el-select>
                </div>
                <div class="fx addabnormal_center" v-if="addabnormal.errorDetail=='其他'">
                    <div style="width:25%;">异常说明：</div>
                    <el-input  size="large" style="width: 75%;" v-model="addabnormal.errorDetails"  type="textarea"   placeholder="异常说明" clearable/>
                </div>
                <div class="fx" style="justify-content: center;padding-top: 10vh;">
                    <el-button  @click="addabnormal_submit(1)">取 消</el-button>
                    <el-button type="primary" @click="addabnormal_submit(2)">提 交</el-button>
                </div>
             </div>
        </el-drawer>
         <!-- 异常记录 -->
         <el-drawer v-model="addabnormallistpopup" direction="btt" size="85vh" :close-on-click-modal="true" :with-header="false">
            <div class="drawer_header_view">
                    <div></div>
                    <div>异常记录</div>
                    <div></div>
            </div>
            <div style="padding-top:40px"></div>
            <div class="fx" style="align-items: center;">
               <div style="width:27%;text-align: left;"> 工号：</div>
                    <el-input size="default" v-model="searchlist.jobNumber" @keyup.enter="search_addabnormal" placeholder="工作号"
                        style="padding-bottom: 5px;">
                    </el-input>
            </div>
            <div class="fx" style="align-items: center;">
                <div style="width:27%;text-align: left;">部件图号：</div>
                    <el-input size="default" v-model="searchlist.partsDrawingNumber" @keyup.enter="search_addabnormal" placeholder="部件图号">
                        <template #append><el-icon @click="search_addabnormal" style="color:#409eff ;"><Search /></el-icon>
                        </template>
                    </el-input>
            </div>
            <div style="display: flex;justify-content:space-between">
                <span></span>
                <el-pagination
                    style="margin:5px 10px -5px !important" small background layout="total,prev, pager, next" :total="totality"
                    @current-change="(value: number) => currentnumber(value)" v-model:current-page="currentPage"
                    class="mt-4"> </el-pagination>
            </div>
             <div >
               <ListCard :Data="addabnormallist_data" :field-conf="addabnormaConffieldConf"  :column=2>
               </ListCard>
             </div>
        </el-drawer>
          <!-- 临改数据 -->
            <el-drawer v-model="lastminutepopup" direction="btt" size="80vh" :close-on-click-modal="true" :with-header="false">
                <div class="drawer_header_view">
                    <div></div>
                    <div>临改查看</div>
                    <div></div>
                </div>
                <div style="padding-top:30px">
                    <ListCard :Data="queryDataList" :field-conf="lastminuteConf" :column=2>
                    </ListCard>
                </div>
            </el-drawer>
        <!-- 扫描 -->
        <!-- <qrcode-scanner @decodedCode="decodedCode" @errorCode="errorCode" ref="QRCODE"></qrcode-scanner>
        <el-drawer v-model="qrTypeShow" direction="btt" class="drawer-header" title="扫码方式">
            <el-button type="primary" link size="large" style="width: 35%;" >
                <label class="file-select">
                <b class="txt">相 册</b>
                <input class="files" type="file" id="myFileInput" style="width: 100%;height: 100%;opacity: 0;" @change="seleceFile" />
                </label>
            </el-button>
            <el-button type="primary" link size="large" style="width: 35%;" 
                @click="openCamera">摄像头</el-button>
        </el-drawer> -->
           <!-- sop列表 -->
           <el-drawer v-model="soppopup" direction="btt" size="80vh" :close-on-click-modal="true" :with-header="false">
                <div class="drawer_header_view">
                    <div></div>
                    <div>SOP列表</div>
                    <div></div>
                </div>
                <div style="padding-top:30px">
                    <VTable :tableData="sopList" height="72vh" style="padding: 0;" :ispagination="false"
                        :columns="sopcolumns">
                        <template #action="scope">
                            <button class="btn  bgcolor" @click="sop_click(scope.row)">预览</button>

                        </template>
                    </VTable>
                </div>
            </el-drawer>
        </main>
    </div>
</template>
<script setup lang="ts">
import { useRouter } from "vue-router";
import { onMounted,reactive, ref, } from "vue";
import { $post,$get } from '@/utils/request'
import qrcodeScanner from "@/components/QrcodeReader.vue";
import VTable from '@/components/table/index.vue'
import { scanQRCode } from "@/utils/tool";
import { ElMessage,ElMessageBox } from 'element-plus'
let clickdata: any = ref({});
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
// 扫码
let QRCODE = ref();
let qrTypeShow = ref(false);
// 异常列表筛选条件
let searchlist=reactive({
    jobNumber:'',
    partsDrawingNumber:'',
})
// 卡片列表
let addabnormal: any=ref({
    jobNumber:'',
    partsDrawingNumber:'',
    componentDrawingNumber:'',
    errorDetail:'',
    errorDetails:''
})
let listData = ref<listType[]>([]);//卡片
let groupid=ref('')    //小组id
let groupdata=ref<listType[]>([]);//小组下拉选择数据\

let teamClassesId=ref('')   //班组ID

let elbowdetailpopup=ref(false)  //弯管详情弹窗
let elbowContentdata=ref('')  //弯管详情数据
// 扫码请求接口后返回的数据
let ScanCode: any=ref({
    lineEdgeLibraryInfo:{},
    momTubeCoilTopCode:'',
    momJobNumber:'',
    momPartDrawingNumber:'',
    momCreateEditCreatedOn:'',
    momComponentDrawingNo:'',
    bendRegionJson:''
})
let queryDataList=ref<listType[]>([]); //临改数据
let lastminutepopup=ref(false); //临改查看弹窗
// 人员数据
let userList = ref<listType[]>([]);   //人员选择列表
let userdata= ref<listType[]>([]);   //人员已选数据
let Partselection_data=ref<listType[]>([]);   //报工记录数据
let drawer=ref(false)         //人员选择弹窗 
let popup=ref(false)          //报工记录弹窗
let ispagination=ref(false)   //列表是否开启分页
let status_type:any=ref(0)

// sop列表弹窗
let soppopup = ref(false)
let sopList = ref<listType[]>([]);
let sopcolumns = [{
    label: 'SOP名称',
    align: 'center',
    prop: 'sopName',
}, {
    label: '文件名称',
    align: 'center',
    prop: 'fileName',
}, {
    label: '操作',
    align: 'center',
    width: '85px',
    slot: 'action'
}];

let currentPage = ref(1)//当前页码
let totality = ref(0)//数据总条数
let addabnormallist_data=ref<listType[]>([]);//小异常记录数据
let addabnormal_popup=ref(false)  //新增异常弹窗
let addabnormallistpopup=ref(false)  //异常数据查看弹窗
// 小组下的人员数据表头
let usercolumns=[{
    label:'姓名',
    align:'center',
    prop:'label',
   },{
    label:'完成数',
    align:'center',
    prop:'reportNum',
    width:'100'
   },{
    label:'操作',
    align:'center',
    slot:'action',
    width:'75'
   }]
// 上料情况表头
let columns=[
   {
    label:'零件图号',
    align:'center',
    prop:'momPartDrawingNumber',
    width:'120'
   },{
    label:'需求量',
    align:'center',
    prop:'momNumber',
   },{
    label:'管圈条码',
    align:'center',
    prop:'momTubeCoilTopCodes',
    width:'120'
   }
   ,{
    label:'操作',
    align:'center',
    slot:'action',
    width:'75'
   }
]
// 报工记录卡片字段
let fieldConf = [{
    label: '批次号:',
    prop: 'batchNo',
}, {  label: '数量:',
    prop: 'reportQty',
}, {
   label: '报工时间:',
    prop: 'reportDate',
    span: 2,
},{
    label: '报工人员:',
    prop: 'detail',
    span: 2,
}]
// 异常记录卡片字段
let addabnormaConffieldConf = [{
    label: '工号:',
    prop: 'jobNumber',
}, {  label: '部件图号:',
    prop: 'partsDrawingNumber',
}, {
   label: '零件图号:',
    prop: 'componentDrawingNumber',
    span: 2,
},{
    label: '异常描述:',
    prop: 'errorDetail',
    span: 2,
}]
// 临改查看卡片字段
let lastminuteConf=[{
    label: '临改号:',
    prop: 'tempmodno',
    span: 2,
}, {
    label: '内容:',
    prop: 'affectedprocess',
    span: 2,
}, {
    label: '创建时间:',
    prop: 'momcreateedit_createdon',
    span: 2,
}, {
    label: '创建人:',
    prop: 'momcreateedit_createdby',
    span: 2,
}]
const router = useRouter();

onMounted(() => {
    //获取上一页传过来的值
    if(history.state.params){
        const params = JSON.parse(history.state.params);
        clickdata.value = params
    }
    listData.value=[]  //扫码完成返回的数据
    get_groupdata()   //获取小组数据
 
    if(sessionStorage.getItem('status_type')){
        status_type.value=sessionStorage.getItem('status_type')
        if(sessionStorage.getItem('status_type')=='0'){
             get_queryDataList('',''); //获取临改数据
            get_reportRecord();  //获取报工记录数据
        }
    }
    document.title ='弯管报工执行'
})  
// 获取临改数据
async function get_queryDataList(jobNumber,partsDrawingNumber) {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/partChangeInfo/queryDataList', {
        "startpage":1,
        "limitlength":100,
        "momjobnumber":jobNumber?jobNumber:clickdata.value.jobNumber,
        "mompartdrawingno":partsDrawingNumber?partsDrawingNumber:clickdata.value.partsDrawingNumber
    },false)
    if(res.status==200){
        queryDataList.value=res.data||[]
    }
}
//   异常类型选择
    function errorDetailchange(e:any){
        addabnormal.value.errorDetails=''
    }
// 清除新增异常输入框的数据
   function deladdabnormal(){
            addabnormal.value.jobNumber=''
            addabnormal.value.partsDrawingNumber=''
            addabnormal.value.componentDrawingNumber=''
            addabnormal.value.errorDetail=''
            addabnormal.value.errorDetails=''
            addabnormal_popup.value=false
   }
    // 新增异常弹窗 取消 提交按钮
    async function addabnormal_submit(params:any) {
        if(params==1){
            deladdabnormal()
        }else{
            let datas={
                jobNumber:addabnormal.value.jobNumber,
                partsDrawingNumber:addabnormal.value.partsDrawingNumber,
               componentDrawingNumber: addabnormal.value.componentDrawingNumber,
                errorDetail:addabnormal.value.errorDetail
            }
            if(!addabnormal.value.jobNumber){
                ElMessage({message: "请输入工号",type: 'error'});return
            }
            if(!addabnormal.value.partsDrawingNumber){
                ElMessage({message: "请输入部件图号",type: 'error'});return
            }
            if(addabnormal.value.errorDetail=='其他'){
                if(addabnormal.value.errorDetails==""){
                ElMessage({message: "请输入异常说明！",type: 'error'});return
            }
                datas.errorDetail="["+addabnormal.value.errorDetail+"],"+addabnormal.value.errorDetails
            }
            let res = await $post(`/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/reportError`,datas)
          if(!res){
            ElMessage({message: '异常提交成功',type: 'success'});
            deladdabnormal()
          }
        }
    }
    // 异常记录列表筛选事件
    function search_addabnormal(){
        currentPage.value=1
        get_addabnormaldata()
    }
    // 查询异常记录数据
    async function get_addabnormaldata() {
        let data: any ={
        datalist:[],
        IsUsePagination:true,
        pageNumber:currentPage.value,
        pageSize:20
      }
      for (let i in searchlist) { 
          if(searchlist[i]){
            data.datalist.push({
            'name':i,
            'value':searchlist[i],
            'Compare':6
          })
          }
      }
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/reporterrorrecordpage_frm/extension/filter',axiosdata(data))
        if(res.returnValue.result.length>0){
            totality.value=res.returnValue.pagination.totalCount
            addabnormallist_data.value=res.returnValue.result
        }else{
            addabnormallist_data.value=[]
        }
    }
    // 点击新增异常 异常记录 按钮
    function abnormal_change(e:any){
        if(e==1){
            addabnormal.value.jobNumber=clickdata.value.jobNumber
            addabnormal.value.partsDrawingNumber=clickdata.value.partsDrawingNumber
            addabnormal.value.componentDrawingNumber=clickdata.value.componentDrawingNumber
            addabnormal_popup.value=true
        }else{
            currentPage.value=1
            addabnormallistpopup.value=true
            get_addabnormaldata()
        }
    }
    //小组选择事件
    function groupchange(id:any){
        get_personneldata(id)
        groupdata.value.forEach((item:any)=>{ 
            if(id==item.teamId){
                teamClassesId.value=item.teamClassesId
            }
        })
    }    
    // 删除列表
    function deletechange(item:any,e:any){
        if(e==1){
            if(userdata.value.length==1){
                ElMessage({message: "至少保留一条数据",type: 'error'});return
            }
            userdata.value.splice(item.index,1)
            let nums = Averagescore(listData.value.length, userdata.value.length)
            if (!nums) {
                return '选择人员过多分不过来'
            }
            userdata.value.forEach((item:any, index:any) => {
                item.reportNum = nums[index] 
            })
        //    userdata.value=userids
        }else{
            if(listData.value.length==1){
                ElMessage({message: "至少保留一条数据",type: 'error'});return
            }
            listData.value.splice(item.index,1)
        }
        
    }
   
    function Averagescore(totalScore:any,numberOfPeople:any) {
      // 计算平均分
      let averageScore:any = totalScore / numberOfPeople;
      averageScore=averageScore.toFixed(2)
      // 分配平均分给每个人
      const distributedScores = Array(numberOfPeople).fill(averageScore);
      // 计算剩余的分数
      let remainingScore:any = totalScore - (averageScore * numberOfPeople);
      remainingScore=remainingScore.toFixed(2)
      // 将剩余的分数加到第一个人的得分上
      distributedScores[0] =Number(distributedScores[0])+Number(remainingScore);
     distributedScores[0]=distributedScores[0].toFixed(2)
      return distributedScores;
    }
    // 输入扫码输入框
    function momTubeCoilTopCodeclick(){
        for (let index = 0; index < listData.value.length; index++) {
            if(listData.value[index].momTubeCoilTopCodes==ScanCode.value.momTubeCoilTopCode){
                ElMessage({message: ScanCode.value.momTubeCoilTopCode+"管圈条码已上料，请重新扫码！",type: 'error'});return
            } 
        }
        get_Data_template_detail(ScanCode.value.momTubeCoilTopCode)
    }
    // 打开平台扫描功能
    function addscanQRCode() {
    scanQRCode().subscribe(decodedCode);
    }
    // 扫码成功回调
    function decodedCode(decodedText: any, decodedResult: any) {
        // document.getElementById('myFileInput').value = ''; // 清空已选的文件
        for (let index = 0; index < listData.value.length; index++) {
            if(listData.value[index].momTubeCoilTopCodes==decodedText){
                ElMessage({message: decodedText+"管圈条码已上料，请重新扫码！",type: 'error'});return
            } 
        }
        
        get_Data_template_detail(decodedText)
    }
    //选择文件
    function seleceFile(e: Event) {
        const dom = e.target as any
        QRCODE.value.Init(dom.files[0]);
        qrTypeShow.value = false;
    }
    // 打开扫码
    function openCamera() {
    QRCODE.value.Init();
    qrTypeShow.value = false;
    }
     // sop预览
     function sop_click(row:any){
        router.push({name:'pdf', state:{params:JSON.stringify(row)}})
    }
      // 获取sop列表
      async function  get_sopList(e:any) {
            let data = {
                datalist: [{ Compare: 0, name: "standardProcessId_MomProcessCode", value: 'S132301210'}],
                IsUsePagination: false
            }
            let res = await $post('/api/dgmompt/dgmomgl/v1.0/sopinfopage_frm/extension/filter',axiosdata(data))
            sopList.value=res.returnValue.result
          
    }
    //查看弯管详情事件
    function elbow_detail(e:any){
        if(e==1){
            elbowdetailpopup.value=true
            let elbowContent=clickdata.value.elbowContent||'暂无数据'
            elbowContentdata.value=elbowContent
        }else if(e==2){
            soppopup.value=true
            setTimeout(() => {
                get_sopList('')
            }, 100);
        }else{
            lastminutepopup.value=true
        }
       
    }
    // 报工 取消按钮事件
    async function work_change(e:any){
        if(e==1){
            if(listData.value.length==0){
                ElMessage({message: '请先扫描管圈条码',type: 'error'});return
            }
            if(userdata.value.length==0){
                ElMessage({message: '请选择报工人员',type: 'error'});return
            }
            let xbkIds:any[]=[]
            let reportWorkers:any[]=[]
            listData.value.forEach((item:any) => {
              xbkIds.push(item.id);
            });
            const uniqueArr = [...new Set(xbkIds)];
           userdata.value.forEach((item:any) => {
              if(item.reportNum>0){
                reportWorkers.push({
                teamId:teamClassesId.value,
                reportWorkerId:item.reportWorkerId,
                reportNum:item.reportNum
              })
          }
          });
          let datas={}
          let url=''
         
          if(status_type.value=='1'){
            url='/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/nonePlan/report'
            datas ={
              reportWorkers:reportWorkers,
              xbkIds:uniqueArr,
          };
          }else{
            url='/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/report'
            datas ={
            elbowClassPlanId:clickdata.value.id,
            xbkIds:uniqueArr,
            reportWorkers:reportWorkers
          };
          }
          let res = await $post(url,datas)
          if(!res){
            ElMessage({message: '报工成功',type: 'success'});
            window.history.back();
          }
        }else{
                ScanCode.value.momTubeCoilTopCode='',
                ScanCode.value.momJobNumber='',
                ScanCode.value.momPartDrawingNumber='',
                ScanCode.value.momCreateEditCreatedOn='',
                ScanCode.value.momComponentDrawingNo='',
                ScanCode.value.bendRegionJson=''
                 listData.value=[]
                 groupid.value=''
                 window.history.go(-1)
        }
    }
    // 选择用户
    function name_click(e:any){
        userList.value.forEach((item:any,index:any)=>{
            if(e==index){
                item.show=!item.show
            }
        })
        user_save(1)
    }
    // 选择完成人员后确定按钮
    function user_save(e:any){
        let userids: Array<{}> = []
        userList.value.forEach((item:any)=>{
            if(item.show==true){
                userids.push({
                    'id':item.momEmployeeID.momEmployeeID,
                    'label':item.momUserName
                })
            }
        })
        userdata.value=userids
        if(e==1){
            
        }else{
            drawer.value=false
        }
    }
    // 获取分组下的人员
    async function get_personneldata(teamId:any) {
        let data = {
                datalist: [{ Compare: 0, name: "ParentID", value: teamId}],
                IsUsePagination: false
            }
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/dgmomglhqybzxzglrylist_frm/extension/filter',axiosdata(data))
          let userids: Array<{}> = []
        res.returnValue.result.forEach((item:any)=>{
                userids.push({
                    'reportWorkerId':item.momEmployeeId.momEmployeeId,
                    'teamId':'',
                    'label':item.momEmployeeId.momEmployeeId_Name,
                    'reportNum':''
                })
        })
        let nums = Averagescore(listData.value.length, userids.length)
            if (!nums) {
                return '选择人员过多分不过来'
            }
            userids.forEach((item:any, index:any) => {
                item.reportNum = nums[index]
            })
           userdata.value=userids
    }
    // 查询小组数据数据
    async function get_groupdata() {
      let res = await $get('/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/user/team')
      groupdata.value=res
    }

    // 获取当前用户ID
    async function getuser() {
        let res = await $get('/api/runtime/sys/v1.0/websession')
        if(res.sessionId){
            let sessionId: Array<{}> = []
            userList.value.forEach((item:any)=>{
                if(res.sessionId==item.momEmployeeID.momEmployeeID_Code){
                    item.show=true
                    item.label=item.momUserName
                    item.teamId=item.id
                    item.reportWorkerId=item.momEmployeeID.momEmployeeID
                    sessionId.push(item)
                  
                }
            })
            userdata.value=sessionId
        }
    }
    // 请求参数封装方法
    function axiosdata(e:any){
        let FilterConditions: Array<{}> = []
        if(e){
            e.datalist.forEach((item:any)=>{
            FilterConditions.push({
                        "FilterField": item.name,   //字段名
                        "Compare": item.Compare,   //默认0  需要模糊查询就传6
                        "Value": item.value,   //参数值
                        "Relation": 1,
                        "Expresstype": 0,
                    })
            })
        }
        // relation":0   //如果是最后一个就加上这个
        if(FilterConditions.length>0){
            FilterConditions.forEach((item:any,index)=>{
            if(FilterConditions.length-1==index){
                item.relation=0
            }
            })
        }
        let datas={
            "entityFilter": {
                "FilterConditions": FilterConditions,
                "SortConditions": [],
                "IsUsePagination": e?e.IsUsePagination:false,   //是否需要分页
                "Pagination": {
                    "PageIndex": e?e.pageNumber:0,
                    "PageSize": e?e.pageSize:0,
                    "PageCount": 0,
                    "TotalCount": 0
                }
            }
        }
        return datas
    }
     // 根据选择的管圈id扫码查询库存详情
     async function get_Data_template_detail(id:any) {
        let url=status_type.value==0?'/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/lineEdgeLibrary/scanCode/'+clickdata.value.id:'/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/nonePlan/scanCode'
        let res = await $get(url+'/'+id)
        if(res.id){
            for (let index = 0; index < listData.value.length; index++) {
               if(listData.value[index].momTubeCoilTopCodes==ScanCode.value.momTubeCoilTopCode){
                   ElMessage({message: ScanCode.value.momTubeCoilTopCode+'条码已存在,请重新输入！',type: 'error',});
                   ScanCode.value.momTubeCoilTopCode='';
                   return
               }
            }
            
            res.momCreateEditCreatedOn=datachange(res.momCreateEditCreatedOn)
            ScanCode.value=res
             get_queryDataList(ScanCode.value.momJobNumber,ScanCode.value.momPartDrawingNumber); //获取临改数据
            let arr=[]
            res.momTubeCoilTopCodes=res.momTubeCoilTopCode
            ScanCode.value.momTubeCoilTopCode=''
            arr.push(res)
            listData.value=listData.value.concat(arr)
            let uniqueArr = listData.value.reduce((acc:any, curr:any) => {
                if (!acc.some((item:any) => item.id === curr.id)) {  // 使用 id 判断是否存在
                    acc.push(curr);
                }
                return acc;
                }, []);
                listData.value=uniqueArr

            // 默认选中小组
            if(listData.value.length==1){
                if(groupdata.value.length>0){
                    groupid.value=groupdata.value[0].teamId
                    groupchange(groupid.value)
                }
               
            }
            let nums = Averagescore(listData.value.length,  userdata.value.length)
            if (!nums) {
                return '选择人员过多分不过来'
            }
            userdata.value.forEach((item:any, index:any) => {
                item.reportNum = nums[index]
            })

        //    userdata.value=userids
        }
    }
    // 格式化日期
    function  datachange(e:any){
		if(e){
			var dt = new Date(e);
		}else{
			var dt = new Date();
		}
        let year = dt.getFullYear();
          let month = (dt.getMonth() + 1).toString().padStart(2,'0');
          let date = dt.getDate().toString().padStart(2,'0');
          let hour = dt.getHours().toString().padStart(2,'0');
          let minute = dt.getMinutes().toString().padStart(2,'0');
          let second = dt.getSeconds().toString().padStart(2,'0');
          return `${year}-${month}-${date} ${hour}:${minute}:${second}`;
      }
   // 查询报工记录数据
   async function get_reportRecord() {
        let res = await $get('/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/reportRecord/'+clickdata.value.id)
        // console.log("查询报工记录数据", res);
        if(res.length>0){
            Partselection_data.value=res
        }else{
            Partselection_data.value=[]
        }
    }
    async function findGpOrderProcessList() {
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/findGpOrderProcessList', {
            id: clickdata.value.id,
            tubepanellv: clickdata.value.tubepanellv
        },)
        if (res.code == 200) {
            listData.value = res.data
        } else {
            return ElMessage({
                message: res.msg,
                type: 'error',
            })
        }
    }
  
    // 点击卡片
    function cardClick(obj: object, index: any) {
        router.push({
            name: 'JobTasks', state: { DGXdata: JSON.stringify(obj), params: JSON.stringify(clickdata.value) }
        })
    }

</script>
<style scoped>
.addabnormal_center>div:nth-child(1){
    width: 30%;
    text-align: left;
    font-size: 15px;
}
.addabnormal_center{
    width: 100%;
    margin: auto;
    align-items: center;
    padding-bottom: 25px;
}
.button_bottom>button{
    height:35px;
    width:25%
}
.button_bottom{
    position:absolute;
    display:flex;
    align-items:center;
    justify-content: space-around;
    bottom:0;
    left:0;
    width:100%;
    background-color:white;
    z-index:32;
    padding:10px 0;
}
.userlist_name{
    color: #1989fa;
}
.userlist_center{
    font-size: 16px;
    padding-bottom: 10px;
    display: flex;
    align-items: center;
    justify-content: center;
}
.drawer_header_view{
    position: absolute;
    z-index: 2;
    top: 0;
    left: 3%;
    width: 94%;
    height: 50px;
    background-color: white;
    display: flex;
    align-items: center;
    justify-content: space-between;
    font-size: 18px;
}
.head-box {
    display: flex;
    justify-content: space-between;
    align-items: center;
    font-weight: 500;
    max-width: 100%;
    white-space: nowrap;
    text-overflow: ellipsis;
    color: #333;
    font-size: 17px;
}

.head-box::after {
    content: '';
}

.minbox {
    padding: 10px;
}

.box {
    position: fixed;
    bottom: 10px;
    width: 100%;
    height: 40px;
    z-index: 100000;
}
</style>