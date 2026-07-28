<template>
    <div class="fx-col" style="height: 100%;background-color: #fff">
        <main class="parent">
            <el-descriptions :column="2" class="minbox" v-if="status_type==0">
                <el-descriptions-item min-width="130px" label="管圈信息"></el-descriptions-item>
                <el-descriptions-item min-width="130px" >
                </el-descriptions-item>
                <el-descriptions-item min-width="130px" label="工号:">{{ clickdata.momJobNumber }}</el-descriptions-item>
                <el-descriptions-item label="部件号:">{{ clickdata.momPartDrawingNo ||'-'}}</el-descriptions-item>
                <el-descriptions-item  label="零件名:">{{ clickdata.momComponentName||'-' }}</el-descriptions-item>
                <el-descriptions-item label="零件号:">{{ clickdata.momComponentDrawingNo ||'-'}}</el-descriptions-item>
                <el-descriptions-item label="NO号:">{{ clickdata.momNONumber}}
                </el-descriptions-item>
                 <!-- <el-descriptions-item label="返修长度(mm):">{{ clickdata.momBy1}}
                </el-descriptions-item> -->
                <el-descriptions-item label="探伤时间:">{{ clickdata.momDetectionTime}}
                </el-descriptions-item>
                <el-descriptions-item label="头码:">{{ clickdata.momHeaderCode}}
                </el-descriptions-item>
                <el-descriptions-item label="尾码:">{{ clickdata.momTailCode}}
                </el-descriptions-item>
            </el-descriptions>
            <div style="width:96%;margin:auto">
                <el-tabs v-model="activeName" class="demo-tabs" @tab-click="handleClick">
                <el-tab-pane label="返修执行" name="first"></el-tab-pane>
                <el-tab-pane label="返修记录" name="second"></el-tab-pane>
            </el-tabs>
            </div>
        <div style="height:67vh;overflow:auto">
           <div v-if="activeName=='first'">
             <div v-if="listData.length>0">
                <div  class="center_view" v-for="(item,index) in listData"  :key="index">
                <div>焊缝位置：{{item.weldLocation||'-'}}</div>
                <div>焊缝类型：{{item.weldTypeName}}</div>
                <div style="width:100%">材质组合：{{item.materialGroup}}</div>
                <div>规格组合：{{item.specificationGroup}}</div>
                <div>缺陷类型：{{item.momBy2}}</div>
                 <div>返修方法：{{item.momBy3}}</div>
                <div>返修长度(mm)：{{item.momBy1}}</div>
                <div style="width:100%">照片编号：{{item.photoNumber}}</div>
                <div style="display:flex;width:200px;align-items:center">是否返修：
                   <div>
                    <el-radio-group v-model="item.momlsRepair" >
                        <el-radio label="1">是</el-radio>
                        <el-radio label="0">否</el-radio>
                    </el-radio-group>
                   </div>
                </div>
                <div style="border-bottom:1px solid #e5e2e2;width:100%"></div>
            </div>
             </div>
             <div v-else class="nodata">暂无数据</div>
           </div>
           <div v-if="activeName=='second'">
            <div v-if="listData2.length>0">
                <div  class="center_view" v-for="(item,index) in listData2"  :key="index">
                <div>焊缝位置：{{item.weldLocation||'-'}}</div>
                <div>焊缝类型：{{item.weldTypeName}}</div>
                <div style="width:100%">材质组合：{{item.materialGroup}}</div>
                <div style="width:100%">规格组合：{{item.specificationGroup}}</div>
                <div style="width:100%">照片编号：{{item.photoNumber}}</div>
                <div style="display:flex;width:200px;align-items:center">是否返修：
                   <div>{{ item.momlsRepair=='0'?'否':'是' }}</div>
                </div>
                <div>返修长度(mm)：{{item.momBy1}}</div>
                <!-- momRepairTime -->
                <div style="width:100%">返修时间：{{item.momCreateEdit  .lastChangedOn}}</div>
                <!-- momRepairUser -->
                <div>返修人：{{item.momCreateEdit.lastChangedBy}}</div>
                <div style="border-bottom:1px solid #e5e2e2;width:100%"></div>
            </div>
            </div>
            <div v-else class="nodata">暂无数据</div>
           </div>
        </div>
        
            <!-- 底部按钮 -->
            <div class="button_bottom">
                    <button  class="btn bgcolor" @click="work_change(2)">取 消</button>
                    <button  class="btn bgcolor" @click="work_change(1)">提 交</button>
            </div>
           
        <!-- 扫描 -->
        <qrcode-scanner @decodedCode="decodedCode" @errorCode="errorCode" ref="QRCODE"></qrcode-scanner>
        <el-drawer v-model="qrTypeShow" direction="btt" class="drawer-header" title="扫码方式">
        <!-- <van-picker :columns="[{ text: '相册', value: 0 }, { text: '摄像头', value: 1 },]" v-model="qrType"
            :show-toolbar="false" :option-height="'50px'" :visible-option-num="5">
            <template #option="opt"> -->
            <el-button type="primary" link size="large" style="width: 35%;" >
                <label class="file-select">
                <b class="txt">相 册</b>
                <input class="files" type="file" id="myFileInput" style="width: 100%;height: 100%;opacity: 0;" @change="seleceFile" />
                </label>
            </el-button>
            <el-button type="primary" link size="large" style="width: 35%;" 
                @click="openCamera">摄像头</el-button>
            <!-- </template>
        </van-picker> -->
        </el-drawer>
        </main>
    </div>
</template>
<script setup lang="ts">
import { useRouter } from "vue-router";
import { onMounted, ref, } from "vue";
import { $post,$get,$put } from '@/utils/request'
import qrcodeScanner from "@/components/QrcodeReader.vue";
import { ElMessage,ElMessageBox,TabsPaneContext  } from 'element-plus'
let clickdata: any = ref({});
const handleClick = (tab: TabsPaneContext, event: Event) => {
}
const activeName = ref('first')
/* 1.特殊属性 */
interface listType {
    [x: string]: any,
}
// 扫码
let QRCODE = ref();
let qrTypeShow = ref(false);
// 卡片列表, valueEquals
let listData = ref<listType[]>([]);//卡片  返修执行
let listData2 = ref<listType[]>([]);//卡片 执行记录
// 扫码请求接口后返回的数据
let ScanCode: any=ref({
    momTubeCoilTopCode:'',
    momJobNumber:'',
    momPartDrawingNumber:'',
    momCreateEditCreatedOn:'',
    momComponentDrawingNo:'',
    bendRegionJson:''
})
// 人员数据
let sessionId=ref('');   //当前登录用户
let userList = ref<listType[]>([]);   //人员选择列表
let userdata= ref<listType[]>([]);   //人员已选数据
let Partselection_data=ref<listType[]>([]);   //报工记录数据
let drawer=ref(false)         //人员选择弹窗 
let status_type:any=ref(0)

const router = useRouter();

onMounted(() => {
    //获取上一页传过来的值
    if(history.state.params){
        const params = JSON.parse(history.state.params);
        clickdata.value = params
    }
    get_detail()   //获取数据
    getuser()
    if(sessionStorage.getItem('status_type')){
        status_type.value=sessionStorage.getItem('status_type')
        if(sessionStorage.getItem('status_type')=='0'){
            get_reportRecord();  //获取报工记录数据
        }
    }
    document.title ='返修执行'
})
    // 
    // 计算平均分方法 num1上料情况数据条数  num2人员个数
   function Averagescore(num1:any,num2:any){
      let number = num1;
      let count = num2; // 假设有5个变量需要赋值
      let variables = new Array(count).fill(0);
        let quotient = Math.floor(number / count);
        let remainder = number % count;
        for (let i = 0; i < count; i++) {
          variables[i] = quotient;
        }
        for (let i = 0; i < remainder; i++) {
          variables[i] += 1;
        }
      return variables
    }
    //扫码失败
    function errorCode(){
        document.getElementById('myFileInput').value = ''; // 清空已选的文件
    }
    // 扫码成功回调
    function decodedCode(decodedText: any, decodedResult: any) {
        document.getElementById('myFileInput').value = ''; // 清空已选的文件
        for (let index = 0; index < listData.value.length; index++) {
            if(listData.value[index].momTubeCoilTopCode==decodedText){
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

    // 报工 取消按钮事件
    async function work_change(e:any){
        if(e==1){
            if(listData.value.length==0){
                ElMessage({message: '暂无可提交的数据',type: 'error'});return
            }
            let dgmomgllxfxrwmxbs:any[]=[]
            listData.value.forEach((item:any) => {
                dgmomgllxfxrwmxbs.push({
                     'ChangeType':'Modify',
                    ChangeInfo:{
                        'DataId':item.id,
                        'momlsRepair':item.momlsRepair,
                        'momRepairUser':sessionId.value,
                        'momRepairTime':datachange('','')
                    }
                })
            });
           let datas={
            dataChange:[{
                ChangeType:'Modify',
                ChangeInfo:{
                    'DataId':clickdata.value.id,
                    dgmomgllxfxrwmxbs:dgmomgllxfxrwmxbs
                }
            }]
           }
          await $put(`/api/dgmompt/dgmomgl/v1.0/dgmomgllxfxrw_frm`,datas)
            ElMessage({message: '提交成功',type: 'success'});
            window.history.back();
         }else{
            window.history.back();
          }
    }
  
  
    // 获取当前用户ID
    async function getuser() {
        return 
        let res = await $get('/api/runtime/sys/v1.0/websession')
        sessionId.value=res.sessionId
    }
    // 查询数据
    async function get_detail() {
      let res = await $put('/api/dgmompt/dgmomgl/v1.0/dgmomgllxfxrw_frm/extension/retrieve/'+clickdata.value.id)
      if(res.returnValue.dgmomgllxfxrwmxbs.length>0){
        let arr1:any[]=[]
        let arr2:any[]=[]
        res.returnValue.dgmomgllxfxrwmxbs.forEach((item:any) => {
            if(!item.momRepairTime&&!item.momRepairUser){
                arr1.push(item)
            }else{
                arr2.push(item)
            }
        });
             listData.value=arr1
            listData2.value=arr2
        }else{
            listData.value=[]
            listData2.value=[]
        }
    }
  
     // 根据选择的管圈id扫码查询库存详情
     async function get_Data_template_detail(id:any) {
        let url=status_type.value==0?'/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/lineEdgeLibrary/scanCode/'+clickdata.value.id:'/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/nonePlan/scanCode'
        let res = await $get(url+'/'+id)
        // console.log("根据扫码查询库存详情", res);
        if(res.id){
            res.momCreateEditCreatedOn=datachange(res.momCreateEditCreatedOn)
            ScanCode.value=res
            let arr:any=[]
            arr.push(res)
            listData.value=listData.value.concat(arr)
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
  
 
</script>
<style scoped>
.nodata{
    width: 100%;
    text-align: center;
    font-size: 15px;
    color: #999;
    padding: 100px 0;
}
 .center_view>div{
  width: 48%;
  font-size: 14px;
  text-align: left;
  padding-left: 2%;
  padding-top: 10px;
}
.center_view{
  display: flex;
  flex-wrap: wrap;
  width: 96%;
  margin: auto;
  padding-bottom: 10px;
  background-color: rgb(206, 234, 240);
  border-radius: 5px;
  margin-top: 10px;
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