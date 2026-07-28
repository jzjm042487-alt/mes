<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
    <main class="minclass">
      <el-row>
        <el-col :span="14">
          <div class="text item">
            <span>工号：</span><span>{{ clickdata.jobnumber }}</span>
          </div>
          <div class="text item">
            <span>部件名：</span><span>{{ clickdata.partsdrawingname }}</span>
          </div>
          <div class="text item">
            <span>部件号：</span><span>{{ clickdata.partsdrawingnumber }}</span>
          </div>
          <div class="text item">
            <span>工序号：</span><span>{{ clickdata.processname }}</span>
          </div>
          <!-- <div class="text item">
            <span>计划数：</span><span>{{ clickdata.qty }}</span>
          </div> -->
        </el-col>
        <el-col :span="10">
          <div class="text item">
            <!-- apscurrentnum -->
            <span>计划量：</span><span>{{ clickdata.qty }}</span>
          </div>
          <div class="text item">
            <span>材质：</span><span>{{ clickdata.mrl }}</span>
          </div>
          <div class="text item">
            <span>壁厚：</span><span>{{ clickdata.wallthick }}</span>
          </div>
          <div class="text item">
            <span>直径：</span><span>{{ clickdata.diameter }}</span>
          </div>
        </el-col>
      </el-row>

      <el-form ref="clickdatas" :model="clickdata" label-width="100px">
        <el-form-item label="工步">
          <span style="color: red">*</span>
          <el-select v-model="clickdata.processidarr" value-format="number" @change="WeldingWorkStepList_click" multiple>
            <el-option
              v-for="item in WeldingWorkStepList"
              :label="`${item.momprocessname}( ${item.gbbgs})`"
              :value="item.id"
              :key="item.id"
             
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="零件图号">
          <span style="color: red">*</span>

          <el-select v-model="clickdata.componentgid" clearable @change="ljchange">
            <el-option
              v-for="item in ComponentNumberList"
              :key="item.id"
              :label="item.componentdrawingnumber"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
          <el-form-item label="对接焊计划量">
            <span>{{clickdata.totalbuttwelds}}</span>
          </el-form-item>
        <el-form-item label="报工数">
          <span style="color: red">*</span>
          <el-input-number
           v-if="gbbgsname=='倒角'"
            @change="bgChange"
            style="width: 200px" :disabled="!clickdata || !clickdata.processidarr || clickdata.processidarr.length === 0"
            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
            :min="1"
            :max="clickdata.qty"
            v-model="clickdata.hknumber"
          ></el-input-number>
          <el-input-number
           v-else
            @change="bgChange('对接焊')"
            style="width: 200px"
            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
            :min="1"
            :max="gbbgs" :disabled="!clickdata || !clickdata.processidarr || clickdata.processidarr.length === 0"
            v-model="clickdata.hknumber"
          ></el-input-number>
        </el-form-item>
      
        <el-form-item label="焊接长度" v-show="clickdata.activeName == 10">
          <!-- <span style="color: red">*</span> -->
          <el-input-number
            style="width: 200px"
            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
            :min="1"
            :disabled="clickdata.activeName == 10"
            v-model="clickdata.momweldlength"
          ></el-input-number>
        </el-form-item>
        <el-form-item label="焊接宽度" v-show="clickdata.activeName == 10">
          <!-- <span style="color: red">*</span> -->
          <el-input-number
            style="width: 200px"
            :disabled="clickdata.activeName == 10"
            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
            :min="1"
            v-model="clickdata.momweldwidth"
          ></el-input-number>
        </el-form-item>
          <el-form-item label="焊接厚度" v-show="clickdata.activeName == 10">
          <!-- <span style="color: red">*</span> -->
          <el-input-number
            style="width: 200px"
            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
            :min="1"
            :disabled="clickdata.activeName == 10"
            v-model="clickdata.momweldthickness"
          ></el-input-number>
        </el-form-item>
        <el-form-item label="焊口编号" v-show="clickdata.activeName == 9">
          <!-- <span style="color: red">*</span> -->
          <el-input-number 
            style="width: 100px"
            type="number"
            v-model="weldingnumber1"
            onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
            @change="bgChange"
            :min="1"
          ></el-input-number
          >-<el-input
            style="width: 100px"
            v-model="weldingnumber2"
            disabled
          ></el-input>
        </el-form-item>
        <el-form-item label="">
          <el-button type="primary" @click="ReportingClick">报工</el-button>
        </el-form-item>
      </el-form>
      <!-- 报工记录 -->
      <div >
        <el-tabs v-model="activeName"  @tab-click="handleClick">
      <el-tab-pane v-for="(item,index) in tablelist" :key="index" :label="item.momprocessname" :name="item.id"></el-tab-pane>
      <!-- <el-tab-pane label="配置管理" name="second"></el-tab-pane>
      <el-tab-pane label="角色管理" name="third"></el-tab-pane> -->
      <!-- <el-tab-pane label="定时任务补偿" name="fourth"></el-tab-pane> -->
    </el-tabs>
    <div v-if="tabpropslabel=='盖面'">
      <el-table :data="Operationrecords" :border="true" :height="Operationrecords_height" header-row-class-name="table-title" stripe 
                        >
                           <el-table-column label="零件号" prop="componentdrawingnumber" align="center"></el-table-column>
                           <el-table-column label="报工数" prop="momcompletedquantno" align="center"></el-table-column>
                           <el-table-column label="焊口编号" prop="momweldingnumber" align="center"></el-table-column>
                           <el-table-column label="焊口代码" show-overflow-tooltip prop="momby5" align="center"></el-table-column>
                           <el-table-column label="报工人员" prop="mompeportingworker" align="center"></el-table-column>
                           <el-table-column label="报工日期" prop="momendtimewg" align="center"></el-table-column>
                           
          </el-table>
    </div>
    <div v-else>
       <el-table :data="Operationrecords" :border="true" :height="Operationrecords_height" header-row-class-name="table-title" stripe 
                        >
                        <!-- <el-table-column align="center" type="index" label="序号" width="60">
                        </el-table-column> -->
                           <el-table-column label="零件号" prop="componentdrawingnumber" align="center"></el-table-column>
                           <el-table-column label="报工数" prop="momcompletedquantno" align="center"></el-table-column>
                           <el-table-column label="焊口编号" prop="momweldingnumber" align="center"></el-table-column>
                           <el-table-column label="报工人员" prop="mompeportingworker" align="center"></el-table-column>
                           <el-table-column label="报工日期" prop="momendtimewg" align="center"></el-table-column>
                           
          </el-table>
    </div>
       
          
      </div>
    </main>
  </div>
</template>

<script lang="ts" setup>
import { ref, onMounted } from "vue";
import { useRouter } from "vue-router";
import { ElMessage } from 'element-plus'
import { $post } from "@/utils/request";
const router = useRouter();
let activeName = ref("first");
/* 1.特殊属性 */
interface listType {
  [x: string]: any;
}
/* 2.变量声明 */
let loading = ref(false);
let WeldingWorkStepList = ref<listType[]>([]);
let tablelist=ref<listType[]>([]);
let ComponentNumberList = ref<listType[]>([]);
let Operationrecords=ref<listType[]>([]);
let clickdata: any = ref({});
let weldingnumber2 = ref(0);
let weldingnumber1 = ref(0);
let gbbgs=ref()   //倒角报工最大数量
let gbbgsname=ref()   //倒角报工
let tabpropslabel=ref('')
let Operationrecords_height=ref('40vh')
/* 5.默认执行函数 */ 
onMounted(() => {
  document.title = "固定焊报工";
 
  //获取上一页传过来的值
  const params = history.state.params?JSON.parse(history.state.params):'{}';
  clickdata.value = params;
  if(clickdata.value.activeName==10){
    Operationrecords_height.value ='43vh'
      if(clickdata.value.momlong){
        clickdata.value.momweldlength=clickdata.value.momlong
        clickdata.value.momweldwidth=clickdata.value.momwidth
        clickdata.value.momweldthickness=clickdata.value.momheight
        
      }
  }else{
    Operationrecords_height.value ='48vh'
  }
  queryComponentNumber();
  getfindWeldingWorkStep();
});
async function queryTaskReportRecords(mompeportingworker:any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/weldingTaskReportRecords",
    {
      id: clickdata.value.id,
      componentdrawingnumber:clickdata.value.componentdrawingnumber,
      momprocessname:mompeportingworker
    }
  );
  if(res.data.length>0){
    res.data.forEach((item:any)=>{
      item.momendtimewg=item.momendtimewg.substring(0, 10);
    })
  }
  Operationrecords.value = res.data;
}
function handleClick(tab:any) {
  tabpropslabel.value=tab.props.label
   queryTaskReportRecords(tab.props.label)
  }
// 工步选择事件
function WeldingWorkStepList_click(e:any){
  clickdata.value.hknumber=''
  clickdata.value.weldingnumber=''
  weldingnumber1.value=0
  weldingnumber2.value=0
    for (let index2 = 0; index2 < WeldingWorkStepList.value.length; index2++) {
      if(WeldingWorkStepList.value[index2].id==e&&WeldingWorkStepList.value[index2].momprocessname=='倒角'){
        gbbgs.value=WeldingWorkStepList.value[index2].gbbgs
        gbbgsname.value='倒角'
      }else{
        gbbgsname.value=''
      }
    
    }
}
// 根据工号 部件图号 零件图号 获取焊口数
    async function getNumberofweldjoints() { 
      let row=clickdata.value
      let res = await $post("/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/queryTotalButtWelds",{
        jobnumber:row.jobnumber,
        partsdrawingnumber:row.partsdrawingnumber,
        componentdrawingnumber:row.componentdrawingnumber,
      });
      if(res.code==200){
        clickdata.value.totalbuttwelds=res.data.totalbuttwelds||0
      }else{
         clickdata.value.totalbuttwelds=0
      }
    }
// 点击卡片 对接焊计划量
function ReportingClick() {

  let flag = '';
   if (!clickdata.value.processidarr) {
    return ElMessage({
      message: "焊缝工步必选",
      type: "error",
    });
  }
    if (!clickdata.value.componentgid) {
    return ElMessage({
      message: "零件图号必选",
      type: "error",
    });
  }
  if (clickdata.value.processidarr.length == 0) {
    return ElMessage({
      message: "焊缝工步必选",
      type: "error",
    });
  }
  let show=false
  if(clickdata.value.processidarr.length>1){
    for (let index = 0; index < clickdata.value.processidarr.length; index++) {
    for (let index2 = 0; index2 < WeldingWorkStepList.value.length; index2++) {
      if(WeldingWorkStepList.value[index2].momprocessname=='倒角'&&clickdata.value.ssbjid){
        show=true
        if(WeldingWorkStepList.value[index2].id== clickdata.value.processidarr[index]){
          ElMessage({ message: '倒角与其他工步不能同时选择',type: "error"});return
        }
      }
    }
  }
  }else{
    for (let index = 0; index < clickdata.value.processidarr.length; index++) {
    for (let index2 = 0; index2 < WeldingWorkStepList.value.length; index2++) {
      if(WeldingWorkStepList.value[index2].momprocessname=='倒角'){
        if(WeldingWorkStepList.value[index2].id== clickdata.value.processidarr[index]){
          show=true
        }
      }
    }
  }
  }
  if(show==false&&clickdata.value.ssbjid){
    if (!clickdata.value.componentgid) {
    return ElMessage({
      message: "零件图号必填",
      type: "warning",
    });
  }
  
  }
  if (! clickdata.value.hknumber ||clickdata.value.hknumber == 0) {
    return ElMessage({
      message: "报工数必填",
      type: "warning",
    });
  }

  if(clickdata.value.processidarr){
      clickdata.value.processidarr.map((selectitem:any) => {
    //循环选中的工步id数组
    WeldingWorkStepList.value.map((arritem) => {
      //工部下拉框数据
      if (selectitem == arritem.id) {
        //进行对比id选出选中的id对应的数据可报工数量和填入的报工焊口数进行对比
        if (arritem.gbbgs < clickdata.value.hknumber) {
          //如果填入的大于可报的就提示就开启
          // flag = "报工焊口数有超过选择的工步可报工数";
        }
      }
    });
  });
  }

  clickdata.value.processid = clickdata.value.processidarr.toString();
  if(show==false){
    if( clickdata.value.activeName==9){
     if (!weldingnumber1.value || weldingnumber1.value == 0) {
      flag="焊口编号必填不为0"

  }
  if (!clickdata.value.hknumber || clickdata.value.hknumber == 0) {
     flag="焊口编号必填不为0"
  }
  }else{
  //    if (!clickdata.value.momweldlength || clickdata.value.momweldlength == 0) {
  //    flag= "焊接长度不为0"
  // }
  //    if (!clickdata.value. momweldwidth   || clickdata.value. momweldwidth   == 0) {
  //    flag= "焊接宽度不为0"
  // }
  //    if (!clickdata.value.momweldthickness || clickdata.value.momweldthickness == 0) {
  //    flag= "焊接厚度不为0"
  // }
  }
  }
  

  
    if (flag) {
    return ElMessage({
      message: flag,
      type: "warning",
    });
  }
  saveEvent();
}
/* 3.事件函数 */
// 查询、加载
async function getfindWeldingWorkStep() {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/findWeldingWorkStep",
    {
      routingdetailid: clickdata.value.routingdetailid,
      id: clickdata.value.id,
    }
  );
  // res.data.map((item:any) => {
  //   item.gbbgs = Number(clickdata.value.qty) - Number(item.finishednum);
  // });
  res.data.map((item:any) => {
    if(item.momprocessname=='倒角'){
      item.gbbgs = Number(clickdata.value.qty)*2 - Number(item.finishednum);
    }else{
      item.gbbgs = Number(clickdata.value.qty) - Number(item.finishednum);
    }
   
  });
  WeldingWorkStepList.value = res.data;
  let arr:any=[]
  res.data.forEach((item:any)=>{
    if(item.momprocessname!='倒角'){
      arr.push(item)
    }
  })
  activeName.value=arr[0].id
  tablelist.value=arr
  tabpropslabel.value=arr[0].momprocessname
  queryTaskReportRecords(arr[0].momprocessname)
}
async function queryComponentNumber() {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/queryComponentNumber",
    {
      ssbjid: clickdata.value.ssbjid,
    }
  );
  ComponentNumberList.value = res.data;
  if(res.data&&clickdata.value.componentgid){
    ljchange()
  }
}
/* 4.功能按钮函数 */
async function getNextWeldingStartNumber(mompeportingworker:any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/getNextWeldingStartNumber",
    {
      id: clickdata.value.id,
      componentdrawingnumber:clickdata.value.componentdrawingnumber,
      momprocessname:mompeportingworker
    }
  );
 if(res.data){
  weldingnumber1.value=res.data.nextstartnumber
  weldingnumber2.value=Number(res.data.nextstartnumber)+Number(clickdata.value.hknumber)-1
   clickdata.value.weldingnumber = weldingnumber1.value + "-" + weldingnumber2.value;
 }else{
  weldingnumber1.value=1
  weldingnumber2.value=0
  clickdata.value.weldingnumber=''
 }
}
// 点击头部返回
// function goBack() {
//     router.back();
// }
function bgChange(type:any) {
  if(clickdata.value.activeName==10){
    return
  }
  if(type=='对接焊'&&clickdata.value.totalbuttwelds>0){
    const nameList = WeldingWorkStepList.value
    .filter(item => clickdata.value.processidarr.includes(item.id))
    .map(item => item.momprocessname)

  // 转成逗号分隔字符串（你界面上要用）
  const processNames = nameList.join(',')
  getNextWeldingStartNumber(processNames)
  }else{
    if (!clickdata.value.hknumber || !weldingnumber1.value) {
      clickdata.value.weldingnumber = "";
      weldingnumber2.value =0;
      return
    }
      weldingnumber2.value =
      Number(clickdata.value.hknumber) + Number(weldingnumber1.value - 1);
    clickdata.value.weldingnumber =
      weldingnumber1.value + "-" + weldingnumber2.value;
  }

}
async function ljchange() {
  weldingnumber1.value=0
  weldingnumber2.value=0
  clickdata.value.weldingnumber=''
  clickdata.value.hknumber=''
  if (!clickdata.value.componentgid) {
    // tabpropslabel.value=''
    clickdata.value.totalbuttwelds=0
    clickdata.value.componentdrawingnumber=''
    queryTaskReportRecords(tabpropslabel.value)
    return (clickdata.value.materialid = "");
    clickdata.value.wallthick = "";
    clickdata.value.diameter = "";
     
  }
  let v:any = {};
  v = ComponentNumberList.value.find((item:any) => {
    return item.id == clickdata.value.componentgid;
  });
  clickdata.value.componentdrawingnumber = v.componentdrawingnumber;

  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/queryComponentInfo",
    {
      ssbjid: clickdata.value.ssbjid||'111111',
      componentdrawingnumber: v.componentdrawingnumber,
    }
  );
 
  if( res.data.length>0){
    clickdata.value.mrl = res.data[0].mrl;
    clickdata.value.wallthick = res.data[0].wallthick;
    clickdata.value.diameter = res.data[0].diameter;
  }
  queryTaskReportRecords(tabpropslabel.value)
  getNumberofweldjoints()
}
async function saveEvent() {
  // console.log(clickdata.value);
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/weldingTaskReport",
    {
      ...clickdata.value,
    }
  );
  if (res.code == 200) {
    ElMessage({
      message: res.msg,
      type: "success",
    });
    // router.push({ path: "/DjhDetails" });
    console.log(clickdata.value);
    
    router.push({
      name: "DjhDetails",
      state: { params: JSON.stringify(clickdata.value) },
    });
  } else {
    ElMessage({
      message: res.msg,
      type: "warning",
    });
  }
}
</script>

<style scoped>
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
  content: "";
}
.item {
  margin: 10px 0;
  width: 100%;
  display: flex;
}
.serchbox {
  padding: 5px;
}
.minclass {
  margin: 10px;
}
</style>
