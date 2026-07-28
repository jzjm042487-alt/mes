<template>
    <div class="body-bg fx-col">
        <main style="overflow: auto;background-color: #eff2f5;height: 100%;">
            <div class=" no-search">
                <div class="el-tab-pane fx-col">
                    <div v-if="Signature==true"><SignatureBoard @bindCloseFlag="bindCloseFlag" @seaveImages="seaveImages"></SignatureBoard></div>
                    <!-- 表单 -->
                    <div class="header_box">
                        <div class="header_view">
                            <div style="display: flex;flex-wrap: wrap;">
                                <div class="header_center">工号：{{ routeQuery.jobNumber || '-' }}</div>
                                <div class="header_center">部件图号：{{ routeQuery.partsDrawingNumber || '-' }}</div>
                                <div class="header_center">管屏图号：{{ routeQuery.componentDrawingNumber || '-' }}</div>
                                <div class="header_center">总量：{{ routeQuery.total }}</div>
                                <div class="header_center">已检数量：{{ routeQuery.checkedTotal }}</div>
                                <div class="header_center">待检数量：{{ routeQuery.total-routeQuery.checkedTotal }}</div>
                            </div>
                        </div>
                        <div  style="padding-top: 10px;"></div>
                        <div class="fx" style="align-items: center;justify-content: space-between;width: 96%;margin: auto">
                            <div style="font-size: 16px" >批量报工</div>
                            <el-button type="primary" :disabled=" routeQuery.total-routeQuery.checkedTotal==0" @click="Batchnumber_change">选择批量报工</el-button>
                        </div>
                        <div class="header_center" v-if="checkedassemblyBatchNoList.length>0" style="width: 96%;margin: auto;padding-bottom: 0;padding-top: 10px;">
                            <div><span v-for="(item,index) in checkedassemblyBatchNoList" :key="index">{{ item }}<span v-if="index!=checkedassemblyBatchNoList.length-1">，</span></span></div>
                        </div>
                    </div>
                    <div style=" height: 69vh; overflow: auto;padding-bottom:80px;">
                        <VTable :tableData="Checkingdata" style="padding: 0;" height="100%" :ispagination="false" :columns="Checkingcolumns">
                            <template  v-slot:actualDiameter="scope">
                               <el-input :disabled="routeQuery.total-routeQuery.checkedTotal==0" size="default" style="width: 98%;" v-model="scope.row.actualDiameter" placeholder=""/>
                            </template>
                        </VTable>
                    </div>
                      <!-- 选择批次号 -->
                      <el-drawer v-model="Batchnumber" direction="btt" size="90vh" :close-on-click-modal="true"
                        title="I am the title" :with-header="false">
                        <div class="drawer_header_view">
                            <div @click="Batchnumber = false">取消</div>
                            <div @click="Batchnumber=false">确定</div>
                        </div>
                        <div style="padding-top: 32px;text-align: left">
                            <el-checkbox v-model="checkAll"  :indeterminate="isIndeterminate" @change="handleCheckAllChange" > 全选
                            </el-checkbox>
                            <el-checkbox-group v-model="checkedassemblyBatchNoList"  @change="handleCheckedCitiesChange">
                                <el-checkbox v-for="item in assemblyBatchNoList" :key="item.id" :label="item.batchNo" :value="item.batchNo">
                                {{ item.batchNo }}
                                </el-checkbox>
                            </el-checkbox-group>
                        </div>
                    </el-drawer>
                    <!-- 选择人员 -->
                    <el-drawer v-model="drawer" direction="btt" size="5vh" :close-on-click-modal="true"
                        title="I am the title" :with-header="false">
                        <div class="drawer_header_view">
                            <div @click="drawer = false">取消</div>
                            <div @click="user_save">确定</div>
                        </div>
                        <div style="padding-top: 70px;">
                            <div class="userlist_center" v-for="(item, index) in userList" :key="index"
                                @click="name_click(index)">
                                <div :class="item.show == true ? 'userlist_name' : ''">
                                    <el-icon v-if="item.show == true" color="#1989fa" size="18">
                                        <Check />
                                    </el-icon>{{ index + 1 }}:{{ item.label }}
                                </div>
                            </div>
                        </div>
                    </el-drawer>
                    <!-- 预览弹出 -->
                    <el-drawer v-model="popup" direction="btt" size="90vh" style="z-index: 1000;" :close-on-click-modal="true"
                        title="I am the title" :with-header="false">
                        <div class="drawer_header_view">
                            <el-button type="" @click="popup = false"  >取消</el-button>
                            <el-button type="primary" @click="submit_save" >提交</el-button>
                        </div>
                        <div style="padding-top: 70px;">
                            <div class="header_center" style="width: 100%;align-items: center;">信息模板：
                                <el-select v-model="Templateid" style="width: 70%;" disabled @change="Template_click"
                                    clearable placeholder="请选择">
                                    <el-option v-for="item in Templatedata" :key="item.id" :label="item.name"
                                        :value="item.id">
                                    </el-option>
                                </el-select>
                            </div>
                            <div class="header_center" style="width: 100%;align-items: center;">报工时间：
                                <el-date-picker style="width: 76%;" disabled v-model="qcReportingDate" clearable
                                    type="datetime" placeholder="报工时间" />
                            </div>
                            <div class="header_center" style="width: 100%;align-items: center;">
                                 <div>批量报工：</div>
                                 <div style="width: 80%" >
                                    <div>
                                        <span v-for="(item,index) in checkedassemblyBatchNoList" :key="index">{{ item }} <span v-if="index!=checkedassemblyBatchNoList.length-1">，</span></span>
                                    </div>
                                 </div>
                            </div>
                            <div class="header_center" style="width: 100%;padding-bottom: 0;align-items: center;">检验结果：
                                <span v-if="resulthg=='0'">合格</span>
                                <span v-if="resulthg=='1'">不合格</span>
                                <!-- <span v-else>未检</span> -->
                            </div>
                            <div>
                                <div class="center_view" v-for="(item0, index0) in qcItemVoList" :key="index0">
                                    <div style="padding-bottom: 10px;display: flex;justify-content: space-between;"
                                        @click="qcItemVoListclick(index0)">
                                        <div style="padding-left: 0;"><span>{{ index0 + 1 }}</span> <span>{{ item0.groupName
                                                }}</span> </div>
                                                <!-- qcItemVoListindex == index0 -->
                                        <div style="padding-right: 10px;" v-if="item0.show==true"><el-icon>
                                                <ArrowUp />
                                            </el-icon></div>
                                        <div style="padding-right: 10px;" v-else><el-icon>
                                                <ArrowDown />
                                            </el-icon></div>
                                    </div>
                                    <div v-for="(item, index) in item0.qcItems"  v-if="item0.show==true"
                                        :key="index" style="width: 100%;">
                                        <div style="width: 100%;font-weight: 600;"><span>{{ Number(index) + 1 }}</span> {{ item.name
                                            }}</div>
                                        <!-- 文本输入框 -->
                                        <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 1"
                                            v-for="(items, indexs) in item.resultSetsNum">
                                            <div style="padding: 10px 0;">第{{ Number(indexs) + 1 }}组：{{ items.value }}</div>
                                            <!-- <el-input size=""  type="text" :key="index"  v-model="items.value" placeholder="请输入" ></el-input> -->
                                        </div>
                                        <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 1"
                                            v-for="(items, indexs) in item.resultSetsNum">
                                            <div style="padding: 10px 0;">第{{ Number(indexs) + 1 }}组：{{ items.value }}</div>
                                            <!-- <el-input size=""  type="text" :key="index"  v-model="items.value" placeholder="请输入" ></el-input> -->
                                        </div>
                                        <!-- 数字输入框 没有小数点 -->
                                        <div style="width: 90%;" v-if="item.qcType == 3 && item.moduleType == 2"
                                            v-for="(items, indexs) in item.resultSetsNum">
                                            <div style="padding: 10px 0;">第{{ Number(indexs) + 1 }}组：{{ items.value }}</div>
                                            <!-- <el-input size=""  type="text" :key="index" oninput="value=value.replace(/[^0-9]/g,'')" v-model="items.value" placeholder="请输入" ></el-input> -->
                                        </div>
                                        <!-- 数字输入框 有小数点 -->
                                        <div style="width: 90%;" v-if="item.qcType == 2 && item.moduleType == 2"
                                            v-for="(items, indexs) in item.resultSetsNum">
                                            <div style="padding: 10px 0;">第{{ Number(indexs) + 1 }}组：{{ items.value }}</div>
                                            <!-- <el-input size=""  type="text" :key="index"  v-model="items.value" placeholder="请输入" ></el-input> -->
                                        </div>
                                        <!-- 单选按钮 -->
                                        <div style="width: 100%;"
                                            v-if="item.moduleType == 3 && item.itemValue.length > 0">
                                            <div style="padding: 0 10px;">
                                                <el-radio disabled v-model="item.defaultValue" size="small"
                                                    :label="items" v-for="(items, indexs) in item.itemValue"
                                                    :key="indexs"></el-radio>
                                            </div>
                                        </div>
                                        <!-- 多选按钮 -->
                                        <div style="width: 100%;"
                                            v-if="item.moduleType == 4 && item.itemValue.length > 0">
                                            <div style="padding: 0 10px;">
                                                <el-checkbox-group v-model="item.defaultValue">
                                                    <el-checkbox disabled v-for="(item2, index2) in item.itemValue"
                                                        :key="index2" :label="item2"></el-checkbox>
                                                </el-checkbox-group>
                                            </div>
                                        </div>
                                         <!-- 文件上传 -->
                                 <div v-if="item.moduleType == 5" @click="getindex(index)">
                                        <div v-if="item.defaultValue.length<1">暂无图片</div>
                                        <van-uploader v-if="item.defaultValue.length>0" v-model="item0.fileList" :max-count="1"  :deletable="false" preview-size="5rem" />
                                 </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </el-drawer>
                      <!-- 如果是102管屏的时候打开弹窗 -->
                      <el-drawer v-model="signature" direction="btt" size="75vh" :close-on-click-modal="false"
                        title="I am the title" :with-header="false">
                        <el-row justify="space-around" class="btn-group">
                            <el-button type="primary"  @click="signature = false" size="large" style="width: 35%;">取消</el-button>
                            <el-button type="primary" @click="submitchange" size="large" style="width: 35%;">保存</el-button>
                        </el-row>
                        <div style="padding-bottom: 10px">
                           <div style="text-align: left;font-size: 16px;"> 检查人：<span style="color: red;" >*</span> </div>
                            <el-input size="default" clearable  v-model="username" maxlength="6" placeholder="请输入检查人姓名"> </el-input>
                        </div>
                        <div>
                           <div style="text-align: left;font-size: 16px"> 检查人电子签名：</div>
                           <el-button type="primary"   @click="addSignature" >{{!signature_image?'去签名':'重新签名'}}</el-button>
                           <img  style="width: 100%;height: auto;" :src="signature_image" alt="">
                        </div>
                    </el-drawer>
                    <!-- 底部按钮 -->
                    <el-row justify="space-around" class="btn-group">
                        <el-button type="primary"  @click="buttom_click(1)" size="large" style="width: 35%;">返回</el-button>
                        <el-button type="primary" @click="buttom_click(2)" size="large" style="width: 35%;"
                        :disabled="routeQuery.total-routeQuery.checkedTotal==0">报工</el-button>
                    </el-row>
                </div>
            </div>
        </main>
    </div>
</template>
<script setup lang="ts">
import SignatureBoard from  '@/components/SignatureBoard.vue'
import { onMounted, ref, computed } from "vue";
import VTable from '@/components/table/index.vue'
import utils from '@/utils/utils'
import { $get, $post,$put,$del } from "@/utils/request"; 
import { ElMessage } from 'element-plus';
const handleCheckAllChange = (val: boolean) => {
     let arrlist:any[]=[]
     assemblyBatchNoList.value.forEach((item:any) => {
        arrlist.push(item.batchNo)
     });
    checkedassemblyBatchNoList.value = val ? arrlist : []
   
   isIndeterminate.value = false
}
const handleCheckedCitiesChange = (value: string[]) => {
  const checkedCount = value.length
  checkAll.value = checkedCount === assemblyBatchNoList.value.length
  isIndeterminate.value = checkedCount > 0 && checkedCount < assemblyBatchNoList.value.length
}
onMounted(() => {
    qcReportingDate.value = utils.datachange('','')
    if (history.state.params) {
        const params = JSON.parse(history.state.params);
        Object.assign(routeQuery.value, params)
    }
    checkedassemblyBatchNoList.value=routeQuery.value.checkedassemblyBatchNoList
    if(window.sessionStorage.getItem('checkedassemblyBatchNoList')){
        checkedassemblyBatchNoList.value=JSON.parse(window.sessionStorage.getItem('checkedassemblyBatchNoList')||'{}')
    }
    getconfigurationList(); //获取通球直径配置列表
})

let Checkingcolumns=[{
    label:'管圈图号',
    align:'center',
    prop:'componentDrawingNumber',
   },
   {
    label:'实际通球直径',
    align:'center',
    slot:'actualDiameter',
    prop:'actualDiameter',
   }]
let Checkingdata=ref([]);
let actionUrl=ref('')  //获取当前浏览器地址
let imguploadindex=ref('')
let routeQuery = ref<any>({})
let resulthg = ref('0')
let qcReportingDate = ref('')   //报工时间
// =========== 2.主体列表 ===========
interface listType {
    [x: string]: any,
}
let signatureList= ref<listType[]>([])   //返回的签名数组
let Signature=ref(false) //打开电子签名组件
let signature_image=ref('')  //签名完成的照片
let username=ref('')   //姓名签名
let signature=ref(false)   //102管屏的时候打开的弹窗
let drawer = ref(false)   //自定义人员选择弹窗
let popup = ref(false)    //预览弹窗
let Batchnumber=ref(false)  //批次号弹窗
let Templateid = ref('')    //信息模板选择的id
let qcItemVoList = ref<listType[]>([])   //信息模板详情
let returnValue=ref<listType[]>([])   //已完成的数据显示
// 下拉选择模板数据
let Templatedata = ref<listType[]>([])
let userList = ref<listType[]>([])   //人员选择数据
let userdata = ref<listType[]>([])   //人员已选后
let approvalSignature=ref('0')  //是否签名->approvalSignature：（0：否，1：是）
let assemblyBatchNoList=ref<listType[]>([])   //批次号数据
let checkedassemblyBatchNoList = ref<listType[]>([])
let checkAll = ref(false)
let isIndeterminate = ref(true)
    // 通球直径配置列表
    async function getconfigurationList() {
        let data={
            datalist:[
                {name:'jobNumber',value:routeQuery.value.jobNumber},
                {name:'tubeDrawingNumber',value:routeQuery.value.componentDrawingNumber},
                {name:'partsDrawingNumber',value:routeQuery.value.partsDrawingNumber}
            ],
            IsUsePagination:false,
        }
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/balldiameterconfigpage_frm/extension/filter', utils.axiosdata(data))
        if(res.returnValue.result.length>0){
            res.returnValue.result.forEach((item:any)=>{
                item.actualDiameter=item.baseDiameter||""
                item.componentDrawingNumber2=item.componentDrawingNumber.split("-")
            })
            res.returnValue.result.sort((a:any,b:any)=>{
                return a.componentDrawingNumber2[2]-b.componentDrawingNumber2[2]
            })
        }
          Checkingdata.value=res.returnValue.result
    }
    // 获取图片上传的index
    function getindex(e:any){
        imguploadindex.value=e
    }
  // 获取签名数据
  async function getsignatureList() {
    let data={
        datalist:[{name:'weldQcTaskid',value:routeQuery.value.id}],
        IsUsePagination:false,
      }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcperformdocument_frm/extension/filter', utils.axiosdata(data))
    if(res.returnValue.result.length>0){
        signatureList.value=res.returnValue.result
        username.value=res.returnValue.result[0].userCode
        signature_image.value=res.returnValue.result[0].qcAttachment
    }
  }
// 点击去签名
function addSignature(){
    signature.value=false
    Signature.value=true
}

// 输入名称 弹窗确定事件 
async function submitchange(){
    if(!username.value){
        ElMessage.error('请输入检查人姓名');return
    }
    if(username.value.length<2){
        ElMessage.error('检查人姓名最少输入两个字');return
    }
    // if(!signature_image.value){
    //     ElMessage.error('请点击去签名！');return
    // }
        let  dataChange:any[]=[]
        returnValue.value.forEach((item:any,index:any)=>{
            dataChange.push({
                ChangeType: "Modify",
                ChangeInfo:{
                    DataId:item.id,
                    qcResult:item.qcResult
                }
            })
        })
         let datas={
            dataChange:dataChange
        }
        let res = await $put('/api/dgmompt/dgmomgl/v1.0/qctypeinresultpage_frm',datas)
        if(res.innerDataChange.length>0){
            signature.value=false
            ElMessage.success('保存成功！');
            let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcPerformDocument',{
                    id:signatureList.value.length>0?signatureList.value[0].id:'',
                    qcAttachment:signature_image.value,
                    weldQcTaskid:routeQuery.value.id,
                    userCode:username.value
                })
            if(!res){
                getsignatureList()
            }
        }
   
  
}
// 签名关闭弹窗事件
function bindCloseFlag(){
    signature.value=true
    Signature.value=false
    // console.log('关闭签名弹窗')
}
// 签名完成点击保存按钮
function seaveImages(e:any){
    signature.value=true
    Signature.value=false
    signature_image.value=e
    // console.log('签名完成',e)
}
// 点击分组展开收起
function qcItemVoListclick(e: any) {
    qcItemVoList.value[e].show=!qcItemVoList.value[e].show
}
// 选择完成人员后确定按钮
function user_save(e: any) {
    let userids: Array<{}> = []
    userList.value.forEach((item: any) => {
        if (item.show == true) {
            userids.push({
                'id': item.userCode,
                'label': item.label
            })
        }
    })
    userdata.value = userids
    if (e == 1) {

    } else {
        drawer.value = false
    }
}
// 选择用户
function name_click(e: any) {
    userList.value.forEach((item: any, index: any) => {
        if (e == index) {
            item.show = !item.show
        }
    })
    user_save(1)
}
// 点击选择批次号
function Batchnumber_change(){
    getassemblyBatchNo()
    Batchnumber.value=true
}
// 获取批次号数据
async function getassemblyBatchNo() {
    let data={
        SortConditions:[{sortField:'batchNo',sortType:'Asc'}],
        datalist:[
            {name:'ballDiameterId',value:routeQuery.value.id},
            {name:'reportStatus',value:'0'}
        ],
        IsUsePagination:false,
      }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/bdqcdetailpage_frm/extension/filter', utils.axiosdata(data))
    res.returnValue.result.forEach((item:any)=>{
        item.batchNo2=item.batchNo.split("#")
    })
    res.returnValue.result.sort((a:any,b:any)=>{
        return a.batchNo2[0]-b.batchNo2[0]
    })
    assemblyBatchNoList.value=res.returnValue.result
}

// 获取信息模板详情数据
async function getTemplate_detail(id: any) {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultById/app/' + id)
    if (res.qcGroups.length > 0) {
        res.qcGroups.forEach((item1: any) => {
            item1.show=true
            item1.fileList=[]
            item1.qcItems.forEach((item: any) => {
                (item.itemValue2 = item.itemValue),
                    (item.itemValue = item.itemValue
                        ? item.itemValue.split(",")
                        : []),
                    (item.defaultValue = item.defaultValue
                        ? item.defaultValue.split(",")
                        : []);
                item.resultSetsNum = item.resultSetsNum;
                if (
                    (item.qcType == 3 && item.moduleType == 1) ||
                    (item.qcType == 3 && item.moduleType == 2) ||
                    (item.qcType == 2 && item.moduleType == 2) ||
                    (item.qcType == 1 && item.moduleType == 2) ||
                    (item.qcType == 2 && item.moduleType == 1)
                ) {
                    let resultSetsNum = [];
                    for (let index = 0; index < item.resultSetsNum; index++) {
                        resultSetsNum.push({ value: "" });
                    }
                    item.resultSetsNum = resultSetsNum;
                }
            });
            item1.qcItems.forEach((item: any) => {
                if (
                    Array.isArray(item.defaultValue) &&
                    Array.isArray(item.resultSetsNum)
                ) {
                    item.defaultValue.forEach((it: any, in1: any) => {
                        item.resultSetsNum.forEach((it2: any, in2: any) => {
                            if (in1 == in2) {
                                it2.value = it;
                            }
                        });
                    });
                }
                if (item.moduleType == 3 && item.itemValue.length > 0) {
                    item.defaultValue = item.defaultValue[0];
                }
                if(item.defaultValue){
                    item1.fileList=[{
                        id:item.defaultValue[0],
                        url:'http://'+actionUrl.value+'/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/'+item.defaultValue[0],isImage:true
                    }]
                }
               
            });
            
        })
        qcItemVoList.value = res.qcGroups
    } else {
        qcItemVoList.value = [qcItemVoList.value]
    }

}
//   选择模板事件
function Template_click(id: any) {
    if(!id){
        qcItemVoList.value=[];return
    }
    getTemplate_detail(id)
}
// 报工
async function submit_save() {
    let reportWorkerIds: Array<{}> = []
    // let sliceBitIds: any[] = []
    userdata.value.forEach((item: any) => {
        reportWorkerIds.push(item.id)
    })
    let checkedassemblyBatchNoListarrlist=[routeQuery.value.id]
    checkedassemblyBatchNoList.value.forEach((item:any) => {
        assemblyBatchNoList.value.forEach((item2:any) => {
            if(item==item2.batchNo){
                checkedassemblyBatchNoListarrlist.push(item2.id)
            }
        });
    });
    let datas: any = {
        id: checkedassemblyBatchNoList.value.length>0?checkedassemblyBatchNoListarrlist.join(','):routeQuery.value.id, //普通质检任务
        reportWorkerIds: reportWorkerIds, //报工人Id(多个用逗号隔开)
        qdtDefaultId: Templateid.value, //数据模版ID
        qcReportingDate: qcReportingDate.value,  //报工时间
        qcTypeInResults: [],
        qualified: resulthg.value
    };
    qcItemVoList.value.forEach((item1: any) => {
        item1.qcItems.forEach((item: any, index: any) => {
            if (
                (item.qcType == 3 && item.moduleType == 1) ||
                (item.qcType == 3 && item.moduleType == 2) ||
                (item.qcType == 2 && item.moduleType == 2) ||
                (item.qcType == 1 && item.moduleType == 2) ||
                (item.qcType == 2 && item.moduleType == 1)
            ) {
                let defaultValue2 = [];
                for (let index = 0; index < item.resultSetsNum.length; index++) {
                    defaultValue2.push(item.resultSetsNum[index].value);
                }
                item.defaultValue2 = defaultValue2;
            }
            if (item.moduleType == 4) {
                let defaultValue2: Array<{}> = []
                item.defaultValue.forEach((item2: any) => {
                    defaultValue2.push(item2);
                });
                item.defaultValue2 = defaultValue2;
            } else if (item.moduleType == 3) {
                item.defaultValue2 = [item.defaultValue];
            } else if (item.moduleType == 5) {
                item.defaultValue2 = [item.defaultValue];
            }
            datas.qcTypeInResults.push({
                id: "", //数据ID 不传值可选
                qcRelationId: "", //普通质检ID,探伤片位ID 不传值可选
                qdtDefaultId: item.qdtDefaultId,
                qcGroupName: item.groupName, //项次分组名称
                qcItemName: item.name, //项次名称
                qcResult: item.defaultValue2
                    ? item.defaultValue2.join(",")
                    : item.defaultValue2, //默认值(多个用逗号隔开)
            });
        });
    })
    await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/normal/typeIn', datas)
    ElMessage.success('报工成功！');
      if(routeQuery.value.isreturn==='true'){
        window.localStorage.setItem('Qualitytesting_ZLJC', true)
        window.history.go(-5); return
    }else if(routeQuery.value.waterpressure==='true'){
        window.history.go(-2); return
    }else{
        window.sessionStorage.setItem('checkedassemblyBatchNoList',JSON.stringify(checkedassemblyBatchNoList.value))
        let qcFormTemplateId=window.sessionStorage.getItem('qcFormTemplateId')
        if(qcFormTemplateId){
            if(qcFormTemplateId=='f2d3fec3-affe-4d2c-a434-eb0863f017a9'){
                window.sessionStorage.setItem('qcFormTemplateId','3220a181-4a62-40a5-a9f4-f3e73a028c48')
                window.sessionStorage.setItem('partDrawingNumber',routeQuery.value.partDrawingNumber)
                window.sessionStorage.setItem('jobNumber',routeQuery.value.jobNumber)
            }else{
                sessionStorage.removeItem('checkedassemblyBatchNoList')
            }
        }else{
            sessionStorage.removeItem('checkedassemblyBatchNoList')
        }
        window.history.go(-1);
    }
}
// 根据表单模版ID 或者名称查询对应的数据 是否签名->approvalSignature：（0：否，1：是）
async function  get_FormName(){
    let data: any ={
        datalist:[{name:'id',value:routeQuery.value.qcFormTemplateId}],
        IsUsePagination:false
      }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter', utils.axiosdata(data))
    if(res.returnValue.result.length>0){
        approvalSignature.value=res.returnValue.result[0].approvalSignature
    }
 }
// 确定
async function buttom_click(e: any) {
    if (e == 1) {
        window.history.go(-1); return
    }
    let bdQcDetailIds:any[]=[]
    checkedassemblyBatchNoList.value.forEach((item:any)=>{
        assemblyBatchNoList.value.forEach((items:any) => {
            if(items.batchNo==item){
                bdQcDetailIds.push(items.id)
            }
        });
    })
    let bdTypeInDetails:any[]=[]
    Checkingdata.value.forEach((item:any)=>{
        bdTypeInDetails.push({
            // id:item.id,
            componentDrawingNumber:item.componentDrawingNumber,
            baseDiameter:item.baseDiameter,
            actualDiameter:item.actualDiameter
        })
    })
    let datas={
        ballDiameterQcId:routeQuery.value.id,
        bdQcDetailIds:bdQcDetailIds,
        bdTypeInDetails:bdTypeInDetails
    }
        let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/typeIn/ballDiameter',datas)
        if(!res){
            ElMessage.success('保存成功！');
            setTimeout(() => {
                window.history.go(-1);
            }, 300);
        }
    

}


</script>

<style scoped>
.custom-drawer .el-drawer__container {
  z-index: 1000; /* 设置一个足够高的值 */
}
  .center_views>div{
    width: 48%;
    font-size: 14px;
    text-align: left;
    padding-left: 2%;
    padding-top: 10px;
  }
  .center_views{
    display: flex;
    flex-wrap: wrap;
    width: 96%;
    margin: auto;
    padding-bottom: 10px;
    background-color: white;
    border-radius: 5px;
    margin-top: 10px;
  }
.userlist_name {
    color: #1989fa;
}

.userlist_center {
    font-size: 16px;
    padding-bottom: 10px;
    display: flex;
    align-items: center;
    justify-content: center;
}

.drawer_header_view {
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

.center_view>div>div {
    padding-left: 10px;
}

.center_view>div:nth-child(1) {
    border-bottom: 1px solid #c3c0c0;
    /* padding-bottom: 10px; */
    padding-top: 0;
    width: 100%;
    padding-left: 6px;
    font-weight: 600;
    font-size: 18px;
}

.center_view>div {
    font-size: 16px;
    text-align: left;
    padding-top: 10px;
}

.center_view {
    padding-top: 10px;
    display: flex;
    flex-wrap: wrap;
    width: 96%;
    margin: auto;
    padding-bottom: 10px;
    background-color: white;

}

.qrcode_view {
    position: relative;
    width: 100%;
    background-color: white;
    padding: 10px 0;
    margin-top: 2px;
}

.header_center {
    width: 50%;
    font-size: 14px;
    text-align: left;
    padding-bottom: 10px;
    display: flex;
}

.header_viewtitle {
    text-align: left;
    font-size: 17px;
    font-weight: 600;
    width: 100%;
    padding-bottom: 10px;
    margin-bottom: 15px;
    border-bottom: 1px solid #d3d0d0;
}

.header_view {
    width: 94%;
    margin: auto;
}

.header_box {
    width: 100%;
    margin: auto;
    background-color: white;
    padding: 20px 0;
}

.btn-group {
    width: 100%;
    position: absolute;
    bottom: 0;
    left: 0;
    z-index: 2;
    padding-top: 10px;
    padding-bottom: 10px;
}

.mobileForm {
    position: relative;
    height: 100%;
    overflow: auto;
    background-color: #fff;
}

.header-search {
    padding-bottom: 10px;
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
</style>