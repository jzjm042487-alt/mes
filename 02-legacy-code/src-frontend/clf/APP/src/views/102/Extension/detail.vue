<template>
    <div class="body-bg fx-col" style="height: 100%;background-color: #fff;overflow: auto;" v-loading="loading"
        element-loading-text="加载中...">
        <main class="parent">
            <el-descriptions :column="2" style="padding: 10px;padding-bottom: 0;">
                <el-descriptions-item min-width="130px" label="任务详情"></el-descriptions-item>
                <el-descriptions-item min-width="130px">
                </el-descriptions-item>
                <el-descriptions-item label="工号:">{{ clickdata.momjobnumber }}</el-descriptions-item>
                <el-descriptions-item label="部件号:">{{ clickdata.mompartsdrawingnumber || '-' }}</el-descriptions-item>
                <el-descriptions-item label="零件号:">{{ clickdata.momcomponentdrawingno || '-' }}</el-descriptions-item>
                <el-descriptions-item label="元件号:">{{ clickdata.jhno || '-' }}</el-descriptions-item>
                <el-descriptions-item label="派工量:">{{ clickdata.momplanquantity }}</el-descriptions-item>
                <el-descriptions-item label="完成量:">{{ clickdata.momcompletequantity }}</el-descriptions-item>
                <el-descriptions-item label="单根焊口数:">{{ clickdata.momoneweldjunction }}</el-descriptions-item>
                <el-descriptions-item label="总焊口数:">{{ clickdata.momspellingdetail ?
        (clickdata.momspellingdetail.split('+').length - 1) * clickdata.momplanquantity :
        '' }}</el-descriptions-item>
                <el-descriptions-item label="管段号:" style="width: 100%;">{{ clickdata.momnos }}</el-descriptions-item>
            </el-descriptions>
            <el-descriptions :column="2" style="padding: 10px;padding-top: 0;">
                <el-descriptions-item label="拼法预览:" style="width: 100%;">{{clickdata.momspellingdetail }}</el-descriptions-item>
            </el-descriptions>
            <!-- 焊接报工 -->
            <el-descriptions :column="2" style="padding: 10px;padding-top: 0;padding-bottom: 0;">
                <el-descriptions-item label="焊接报工"></el-descriptions-item>
            </el-descriptions>
            <el-descriptions :column="1" style="padding: 10px;padding-bottom: 0;padding-top: 0;">
                <div v-if="hasParenthesesshow == true">
                    <el-descriptions-item style="width: 100%;" label="头码">
                        <el-input  style="width: 65%;" clearable v-model="momheadercode"
                            placeholder="头码"></el-input>
                            <button style="margin-left: 10px;" class="btn bgcolor" @click="ScanCodeclick(1)">扫头码</button>
                    </el-descriptions-item>
                    <el-descriptions-item style="width: 100%;" label="尾码">
                        <el-input style="width: 65%;" clearable v-model="momtailcode" placeholder="尾码">
                        </el-input>
                        <button style="margin-left: 10px;" class="btn bgcolor" @click="ScanCodeclick(2)">扫尾码</button>
                    </el-descriptions-item>
                </div>
                <div v-if="hasParenthesesshow == false">
                    <el-descriptions-item style="width: 100%;" label="条码">
                        <el-input  style="width: 65%;" clearable v-model="momheadercode" @input="inputchange" placeholder="条码"></el-input>
                            <button style="margin-left: 10px;" class="btn bgcolor" @click="ScanCodeclick(1)">扫条码</button>
                    </el-descriptions-item>
                </div>
            </el-descriptions>
            <!-- 扫描条码 -->
            <el-descriptions :column="2" style="padding: 10px;padding-top: 0;padding-bottom: 0;">
                <el-descriptions-item label="扫描条码"></el-descriptions-item>
            </el-descriptions>
            <el-descriptions :column="1" style="padding: 10px;padding-bottom: 0;padding-top: 0;">
                <el-descriptions-item style="width: 100%;" label="条码">
                    <el-input style="width: 64%;" :disabled="hasParenthesesshow == true ? false : true"
                        @keyup.enter="momheadercodeenterkeyup" clearable v-model="tiaocode" placeholder="条码"></el-input>
                        <button v-if="isshowbutton" style="margin-left: 10px;" class="btn bgcolor" @click="Compulsory_feeding">强制上料</button>
                        <!-- Compulsory_feeding -->
                </el-descriptions-item>
            </el-descriptions>
            <VTable :tableData="import_Data" :columns="columns" height="40vh" :ispagination="ispagination">
                <template v-slot:momoverturn="scope">
                    <span v-if="scope.row.momoverturn == '0'">正向</span>
                    <span v-else-if="scope.row.momoverturn == '1'">反向</span>
                    <span v-else>-</span>
                </template>
                <template v-slot:mommaterialform="scope">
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
                <template v-slot:action="scope">
                    <button class="btn bgcolor" @click="deletechange(scope)">清空</button>
                </template>
            </VTable>

            <!-- 如果是102管屏的时候打开弹窗 -->
            <el-drawer v-model="prompt_popup" direction="btt" size="70vh" :close-on-click-modal="false"
                        :title="error_title" :with-header="false">
                       <div >
                        <div style="width: 94%;margin: auto;color: red;font-weight: 600;font-size: 16px;">{{ error_title }}</div>
                        <div style="width: 100%;margin: auto;height: 57vh;overflow: auto;"  >
                            <div v-for="(item,index) in prompttableData" :key="index" class="prompttableData">
                                <div>工号：{{ item.momjobnumber }}</div>
                                <div>部件图号：{{ item.mompartdrawingnumber }}</div>
                                <div>零件图号：{{ item.momcomponentdrawingno }}</div>
                                <div>头码：{{ item.momtubecoiltopcode }}</div>
                                <div>尾码：{{ item.momtubecoiltailcode }}</div>
                                <div>管段号：{{ item.momnos }}</div>
                                <div style="width: 100%;">拼法ID：{{ item.momspellingid }}</div>
                            </div>
                        </div>
                        <el-row justify="space-around" class="btn-group">
                            <el-button type="primary"  @click="prompt_popup = false" style="width: 76%;" >取消</el-button>
                        </el-row>
                       </div>
            </el-drawer>

            <div style="height: 60px;"></div>
            <!-- :disabled="details.momBakingStatus>'2'?true:false"  -->
            <div class="button_bottom" style="box-shadow: 0 -4px 2px -1px rgba(0, 0, 0, 0.1)">
                <button class="btn bgcolor" style="width: 50%;" @click="work_change">报工</button>
            </div>
            <!-- 扫描 -->
            <qrcode-scanner @decodedCode="decodedCode" @errorCode="errorCode" ref="QRCODE"></qrcode-scanner>
            <el-drawer v-model="qrTypeShow" direction="btt" class="drawer-header" title="扫码方式">
                <el-button type="primary" link size="large" style="width: 35%;" >
                    <label class="file-select">
                    <b class="txt">相 册</b>
                    <input class="files" type="file" id="myFileInput" style="width: 100%;height: 100%;opacity: 0;" @change="seleceFile" />
                    </label>
                </el-button>
                <el-button type="primary" link size="large" style="width: 35%;" 
                    @click="openCamera">摄像头</el-button>
            </el-drawer>
        </main>
    </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter } from "vue-router";
import { $post, $get } from '@/utils/request'
import { ElMessage } from 'element-plus'
import VTable from '@/components/table/index.vue'
import qrcodeScanner from "@/components/QrcodeReader.vue";
const router = useRouter();
let clickdata: any = ref({});   //上个页面传过来的值
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}

let error_title=ref('');
let prompt_popup = ref(false);
let prompttableData=ref<listType[]>([])  


let QRCODE = ref();
let qrTypeShow = ref(false);
let ispagination = ref(false)   //是否开启分页
let hasParenthesesshow = ref(true)  //是否禁用上料条码输入框
/* 2.变量声明 */
let loading = ref(false);
// 上料情况表头
let columns = [
    {
        label: '管段号',
        align: 'center',
        prop: 'nowppgd',
        width: '100',
        showoverflowtooltip:'true'
    }, {
        label: '条码信息',
        align: 'center',
        prop: 'momtubecoiltopcode',
        width: '130',
        showoverflowtooltip:true
    }, {
        label: '管段预览',
        align: 'center',
        prop: 'momextensionform',
        width: '120',
        showoverflowtooltip:true
    }, {
        label: '焊接方向',
        align: 'center',
        slot: 'momoverturn',
        width: '120',
        showoverflowtooltip:true
    },{
        label: '在制品特征',
        align: 'center',
        slot: 'mommaterialform',
        width: '120',
        showoverflowtooltip:true
    },
    {
        label: '操作',
        align: 'center',
        slot: 'action',
        width: '75'
    }]
// 搜索
let momheadercode = ref('')   //头码
let momtailcode = ref('')   //尾码
let tiaocode = ref('')   //条码
let momweldingdirection = ref('')  //正焊 反焊
let momnosstar = ref('')
let momnosend = ref('')
let  momserialnumbers=ref<listType[]>([])  //公用段管段

let gettime:any=ref('')
let ScanCodetype=ref()   //1头码 2尾码
let import_Data = ref<listType[]>([]); // 上料列表
// 是否显示强制上料按钮
let isshowbutton=ref(false)

/* 3.事件函数 */
// 点击扫码事件 1头码 2尾码
function ScanCodeclick(e:any){
    ScanCodetype.value=e
    qrTypeShow.value = true;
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
    // 手动输入条码
    function inputchange(e:any){
        momheadercode.value=e
        momtailcode.value=e
    }
   //扫码失败
   function errorCode(){
        document.getElementById('myFileInput').value = ''; // 清空已选的文件
    }
    // 扫码成功回调
    function decodedCode(decodedText: any, decodedResult: any) {
        document.getElementById('myFileInput').value = ''; // 清空已选的文件
        if(momheadercode.value==decodedText||momtailcode.value==decodedText){
            ElMessage({ message: '头码跟尾码不能相同', type: 'error' });return
        }
        if(hasParenthesesshow.value==false){
            momheadercode.value=decodedText
            momtailcode.value=decodedText
        }else{
            if( ScanCodetype.value==1){
                momheadercode.value=decodedText
            }else{
                momtailcode.value=decodedText
            }
        }
        
    }
 // 获取数据
 async function getdata() {
            let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/checkScanCodeToLoadMaterial', {
                ...clickdata.value,
            })
            if (res.code == 200) {
                let momserialnumberss: Array<{}> = []
                res.data.forEach((item:any)=>{
                    momserialnumberss.push(item.nowppgd)
                })
                momserialnumbers.value=momserialnumberss
                import_Data.value = res.data
            } else {
                // this.$message({ message: res.msg, type: 'error' })
            }
 }
// 报工
async function work_change() {
    let url = "/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/extensionPlanReportWorkBB";
    if (clickdata.value.momrepairweld !== "1") { 
      // 非补报
      url = '/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/extensionPlanReportWork';
      if(hasParenthesesshow.value==false){
          if(!momheadercode.value){ 
              ElMessage({ message: '请输入条码', type: 'error' });return
          }
      }else{
          if(!momheadercode.value){ 
              ElMessage({ message: '请输入头码', type: 'error' });return
          }
          if(!momtailcode.value){
              ElMessage({ message: '请输入尾码', type: 'error' });return
          }
      }
      for (let index = 0; index < import_Data.value.length; index++) {
          if (!import_Data.value[index].momnos) {
              ElMessage({ message: '当前任务还未完成上料,请先扫码上料后再点击报工操作！', type: 'error' });return
                      // this.$message({ message: '当前任务还未完成上料,请先扫码上料后再点击报工操作！', type: 'error' }); return
              }
      }      
      clickdata.value.extensionPlanInfoList = import_Data.value

    } else {
      // 补报
      momheadercode.value = '';
      momtailcode.value = '';
      clickdata.value.extensionPlanInfoList = null;
    }
 
    let Feedingd = {
        momheadercode: momheadercode.value,
        momtailcode: momtailcode.value,
        momweldingdirection: clickdata.value.momweldtype == '0' ? '正焊' : '反焊',
    }
    let res = await $post(url, {
        ...clickdata.value,
        ...Feedingd
    })
    if (res.code == 200) {
        ElMessage({ message: '报工成功!', type: 'success' });
        momheadercode.value = ''
        momtailcode.value = ''
        clickdata.value.momcompletequantity=Number(clickdata.value.momcompletequantity)+1
        import_Data.value.forEach((item: any) => {
            item.momnos = ''
            item.momoverturn = ''
            item.momtubecoiltopcode = ''
            item.id = ''
            item.momextensionform = '',
            item.mommaterialform=null
        })
        if(clickdata.value.momcompletequantity==clickdata.value.momplanquantity){
            window.history.back();
        }
    } else {
        ElMessage({ message: res.msg, type: 'warning' });
    }
}
function splitByParentheses(text: any) {
    // 使用正则表达式匹配括号，并将其替换为空字符串
    var result = text.replace(/[()]/g, '');
    // 返回替换后的结果
    return result;
}
// 清空以上料的数据
function deletechange(e: any) {
    import_Data.value[e.index].mommaterialform = null
    import_Data.value[e.index].momnos = ''
    import_Data.value[e.index].momby3 = ''
    import_Data.value[e.index].momoverturn = ''
    import_Data.value[e.index].momtubecoiltopcode = ''
    import_Data.value[e.index].id = ''
    import_Data.value[e.index].momextensionform = ''

    if (momheadercode.value == e.row.tm || momheadercode.value == e.row.wm) {
        momheadercode.value = ''
    }
    if (momtailcode.value == e.row.tm || momtailcode.value == e.row.wm) {
        momtailcode.value = ''
    }
      import_Data.value[e.index].tm = ''
      import_Data.value[e.index].wm = ''
}
// 强制上料
async function Compulsory_feeding() {
    for (let index = 0; index <import_Data.value.length; index++) {
                if(import_Data.value[index].momtubecoiltopcode){
                    import_Data.value[index].momtubecoiltopcode2=import_Data.value[index].momtubecoiltopcode.split('/')
                }
                if(import_Data.value[index].momtubecoiltopcode2&&import_Data.value[index].momtubecoiltopcode2.length>0){
                    if(tiaocode.value==import_Data.value[index].momtubecoiltopcode2[0]){
                        tiaocode.value=''
                        this.$message({ message: '当前条码已上料！', type: 'error' }); return
                    }
                }
    }
    let nowyjppgd: Array<{}> = []
    import_Data.value.forEach((item: any) => {
        if (item.momnos) {
            nowyjppgd.push(item.nowppgd)
        }
        item.momnosarr = splitByParentheses(item.nowppgd)
        item.momnosarrlist = item.nowppgd.split('+')
        item.momnosnum1 = item.momnosarrlist[0]
        item.momnosnum2 = item.momnosarrlist[item.momnosarrlist.length - 1]
    })
    let Feedingd = {
        momheadercode: tiaocode.value,
        momtailcode: '',//momtailcode.value
        momweldingdirection: clickdata.value.momweldtype == '0' ? '正焊' : '反焊',
    }
    clickdata.nowyjppgd = nowyjppgd.join(',')
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/qZscanCodeToLoadMaterial', {
        ...clickdata.value,
        ...Feedingd
    })
    if (res.code == 200) {
        isshowbutton.value=false
        let gettimedate = new Date().getTime()
        gettime.value = gettimedate
        if (import_Data.value.length > 0) {
            let importData:any = []
            import_Data.value.forEach((item: any,index:any) => {
                if (!item.momnos) {
                        importData.push(index)
                    }
                    if (!item.momnos && importData[0] == index) {
                // if (res.data.nowppgd == item.nowppgd) {
                    item.mommaterialform=res.data.mommaterialform //在制品特征
                    item.gettime = gettimedate
                    item.id = res.data.id,
                    item.momnos = res.data.momnos
                    item.momby3 = res.data.momby3
                    item.momoverturn = res.data.momoverturn
                    item.momtubecoiltopcode = res.data.momtubecoiltopcode + '/' + res.data.momtubecoiltailcode,
                    item.tm = res.data.momtubecoiltopcode
                    item.wm = res.data.momtubecoiltailcode
                    item.momextensionform = res.data.momextensionform
                    if (item.gettime = item.gettime) {
                        item.gdh = item.nowppgd.split('+')
                    }
                }
            })
            tiaocode.value = ''
            import_Data.value.forEach((item: any) => {
                if(import_Data.value.length==1){
                            if (momweldingdirection.value == '正焊') {
                                momheadercode.value = item.tm
                                momtailcode.value = item.wm
                            } else {
                                momheadercode.value = item.wm
                                momtailcode.value = item.tm
                            }
                }
                if(import_Data.value.length>1){
                            if (momweldingdirection.value == '正焊') {
                                momheadercode.value = import_Data.value[0].tm
                                momtailcode.value = import_Data.value[import_Data.value.length-1].wm
                            } else {
                                momheadercode.value = import_Data.value[import_Data.value.length-1].wm
                                momtailcode.value = import_Data.value[0].tm
                            }
                    }
             
            })
        }
    } else {
        isshowbutton.value=true
        ElMessage({ message: res.msg, type: 'error' }); return
    }
}
// 根据在制品条码，查询对应的在制品信息列表
async function get_errorData() {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/findZzpInfoByCode/'+tiaocode.value, {})
    if(res.code==200){
        prompttableData.value=res.data||[]
    }else{
        prompttableData.value=[]
    }
}
// 条码回车
async function momheadercodeenterkeyup() {
    for (let index = 0; index <import_Data.value.length; index++) {
                if(import_Data.value[index].momtubecoiltopcode){
                    import_Data.value[index].momtubecoiltopcode2=import_Data.value[index].momtubecoiltopcode.split('/')
                }
                if(import_Data.value[index].momtubecoiltopcode2&&import_Data.value[index].momtubecoiltopcode2.length>0){
                    if(tiaocode.value==import_Data.value[index].momtubecoiltopcode2[0]){
                        tiaocode.value=''
                        this.$message({ message: '当前条码已上料！', type: 'error' }); return
                    }
                }
    }
    if (import_Data.value.length == 0) {
        ElMessage({ message: '当前任务不需要上料操作！', type: 'error' }); return
    }
    if (!tiaocode.value) {
        ElMessage({ message: '请输入条码', type: 'error' }); return
    }
    let nowyjppgd: Array<{}> = []
    import_Data.value.forEach((item: any) => {
        if (item.momnos) {
            nowyjppgd.push(item.nowppgd)
        }
        item.momnosarr = splitByParentheses(item.nowppgd)
        item.momnosarrlist = item.nowppgd.split('+')
        item.momnosnum1 = item.momnosarrlist[0]
        item.momnosnum2 = item.momnosarrlist[item.momnosarrlist.length - 1]
    })
    let Feedingd = {
        momheadercode: tiaocode.value,
        momtailcode: '',//momtailcode.value
        momweldingdirection: clickdata.value.momweldtype == '0' ? '正焊' : '反焊',
    }
    clickdata.nowyjppgd = nowyjppgd.join(',')
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/scanCodeToLoadMaterial', {
        ...clickdata.value,
        ...Feedingd
    })
    if (res.code == 200) {
        isshowbutton.value=false
        let gettimedate = new Date().getTime()
        gettime.value = gettimedate
        if (import_Data.value.length > 0) {
            import_Data.value.forEach((item: any) => {
                if (res.data.nowppgd == item.nowppgd) {
                    item.mommaterialform=res.data.mommaterialform //在制品特征
                    item.gettime = gettimedate
                    item.id = res.data.id,
                    item.momnos = res.data.momnos
                    item.momby3 = res.data.momby3
                    item.momoverturn = res.data.momoverturn
                    item.momtubecoiltopcode = res.data.momtubecoiltopcode + '/' + res.data.momtubecoiltailcode,
                    item.tm = res.data.momtubecoiltopcode
                    item.wm = res.data.momtubecoiltailcode
                    item.momextensionform = res.data.momextensionform
                    if (item.gettime = item.gettime) {
                        item.gdh = item.nowppgd.split('+')
                    }
                }
            })
            tiaocode.value = ''
            import_Data.value.forEach((item: any) => {
                if(import_Data.value.length==1){
                            if (momweldingdirection.value == '正焊') {
                                momheadercode.value = item.tm
                                momtailcode.value = item.wm
                            } else {
                                momheadercode.value = item.wm
                                momtailcode.value = item.tm
                            }
                }
                if(import_Data.value.length>1){
                            if (momweldingdirection.value == '正焊') {
                                momheadercode.value = import_Data.value[0].tm
                                momtailcode.value = import_Data.value[import_Data.value.length-1].wm
                            } else {
                                momheadercode.value = import_Data.value[import_Data.value.length-1].wm
                                momtailcode.value = import_Data.value[0].tm
                            }
                    }
              
            })
        }
    } else {
        isshowbutton.value=true
        prompt_popup.value=true
        error_title.value= res.msg
        get_errorData()
    }
}


/* 4.功能按钮函数 */


function hasParentheses(text: any) {
    for (var i = 0; i < text.length; i++) {
        if (text[i] === '(' || text[i] === ')') {
            return true; // 如果找到括号，返回 true
        }
    }
    return false; // 如果循环结束都没有找到括号，返回 false
}
/* 5.默认执行函数 */
onMounted(() => {
    document.title = '接长执行(手氩102)-报工'
    if (history.state.params) {
        const params = JSON.parse(history.state.params);
        clickdata.value = params
        clickdata.value.momby2='102手氩'
    }
    momweldingdirection.value = clickdata.value.momweldtype == '0' ? '正焊' : '反焊'
    let momnosarr = splitByParentheses(clickdata.value.momnos)
    let momnosarrlist = momnosarr.split('+')
    momnosstar.value = momnosarrlist[0]
    momnosend.value = momnosarrlist[momnosarrlist.length - 1]
    hasParenthesesshow.value = hasParentheses(clickdata.value.momnos)

    setTimeout(() => {
        getdata()
    }, 500);
})

</script>

<style scoped>
.button_bottom>button {
    height: 35px;
    width: 25%
}
.prompttableData>div{
    width: 49%;
    margin-right: 1%;
    text-align: left;
    font-size: 14px;
    padding-bottom: 5px;
}
.prompttableData{
    width: 100%;
    margin: auto;
    display: flex;
    flex-wrap: wrap;
    padding: 15px 15px 10px 15px;
    background-color: #e7e6e6;
    margin-top: 20px;
    border-radius: 10px;
}
.button_bottom {
    position: absolute;
    display: flex;
    align-items: center;
    justify-content: space-around;
    bottom: 0;
    left: 0;
    width: 100%;
    background-color: white;
    z-index: 32;
    padding: 10px 0;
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

.serchbox {
    padding: 5px;
}
</style>