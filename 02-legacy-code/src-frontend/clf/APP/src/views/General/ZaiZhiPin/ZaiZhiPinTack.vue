<template>
    <div >
      <!-- 表单 -->
      <div class="header_box">
          <div class="header_view">
             <div class="header_viewtitle">信息确认</div>
             <div style="display: flex;flex-wrap: wrap;">
                  <div class="header_center">工号：{{routeQuery.momJobNumber||'-'}}</div>
                  <div class="header_center">部件图号：<div style="width: 55%;white-space: pre-line;word-wrap: break-word;">{{routeQuery.momComponentDrawingNo||'-'}}</div></div>
                  <div class="header_center">零件图号：{{routeQuery.momPartDrawingNumber||'-'}}</div>
                  <div class="header_center">材质：{{routeQuery.momMaterialQuality||'-'}}</div>
                  <div class="header_center">规格：{{routeQuery.momSpecifications||'-'}}</div>
                  <div class="header_center">长度：{{routeQuery.momLength||'-'}}</div>
                  <div class="header_center">待打捆量：{{routeQuery.momNumber||'-'}}</div>
                  <div class="header_center">左倒角：{{routeQuery.momLeftChamfer||'-'}}</div>
                  <div class="header_center"> 左内镗：{{routeQuery.momLeftInsideBoring||'-'}}</div>
                  <div class="header_center">左磨光：{{routeQuery.momLeftPolish||'-'}}</div>
                  <div class="header_center">右内镗：{{routeQuery.momRightInsideBoring||'-'}}</div>
                  <div class="header_center">右磨光：{{routeQuery.momRightPolish||'-'}}</div>
                  <div class="header_center">批次号：{{routeQuery.momBatchNo||'-'}}</div>
                  <div class="header_center" style="width: 100%;align-items: center;">打捆数量：<span style="color:red">*</span>
                       <el-input size="default" type="number" oninput="value=value.replace(/[^0-9]/g,'')" v-model="momNumbers"  placeholder="请输入"
                    style="padding-bottom: 5px;width: 70%;">
                  </el-input>
                  </div>
                  <div class="header_center" style="width: 100%;align-items: center;">打印张数：<span style="color:red">*</span>
                       <el-input size="default" type="number" oninput="value=value.replace(/[^0-9]/g,'')" v-model="printernum" placeholder="请输入"
                    style="padding-bottom: 5px;width: 70%;">
                  </el-input>
                  </div>
                  <div class="header_center" style="width: 100%;align-items: center;">打印地址：<span style="color:red">*</span>
                      <el-select style="width: 70%;" v-model="momIpAddressid" @change="Warehouse_change" clearable placeholder="请选择">
                      <el-option v-for="item in ipdata" :key="item.id" :label="item.momMobilelCode" :value="item.id">
                      </el-option>
                    </el-select>
                  </div>
                  
             </div>
          </div>
      </div>
      <!-- 底部按钮 -->
      <el-row justify="space-around" class="btn-group">
        <el-button type="primary" @click="submitForm" size="large" style="width: 90%;" :disabled="btnAble">打捆</el-button>
      </el-row>
  
  
    </div>
  </template>
  <script setup lang="ts">
  import { onMounted,  ref, computed } from "vue";
  import { useRouter } from 'vue-router'
  import {  $post } from "@/utils/request";
  import { ElMessage } from 'element-plus';
  
  onMounted(() => {
    if (history.state.params) {
      const params = JSON.parse(history.state.params);
      Object.assign(routeQuery.value, params)
      let momSpecifications=routeQuery.value.momSpecifications?routeQuery.value.momSpecifications.replace("φ", "").replace("Φ", "").replace("×", "x").split("x"):['0','1']
      let qrcodedata={
          'T1':routeQuery.value.momBatchProductionOrderId,
          'T2':'管段',
          'T3':momNumbers.value,
          'T4':routeQuery.value.momLength,
          'T5':momSpecifications[0],
          'T6':momSpecifications[1],
          'T7':routeQuery.value.momJobNumber
      }
      routeQuery.value.qrcodedata=JSON.stringify(qrcodedata)
    }
    if(sessionStorage.getItem('momIpAddressid')){
      momIpAddressid.value=sessionStorage.getItem('momIpAddressid')
      momIpAddress.value=sessionStorage.getItem('momIpAddress')
    }
    getIp()   //获取下拉IP地址数据
  })
  let btnAble = computed(() => {
    return false
  })
  // 打印张数
  let printernum=ref(1)   //打印张数默认为1
  // 表单
  let routeQuery = ref({
         momBatchProductionOrderId:'',
        dataUrl:'',
        qrcodedata:'',
        id:'',
         momJobNumber: '',  //工号
        momPartDrawingNumber: '',  //部件图号
        momComponentDrawingNo: '',  //零件图号
        momMaterialQuality: '',   //材质
        momSpecifications:'',   //规格
        momLength:'',   //长度
        momNumber:'',   //数量
        momLeftChamfer:'',   //左倒角
        momRightChamfer:'',   //右倒角
        momLeftInsideBoring:'',   //左内镗
        momRightInsideBoring:'',   //右内镗
        momLeftPolish:'',   //左磨光
        momRightPolish:'',   //右磨光
        momBatchNo:'',   //批次号
      })
  let momIpAddressid:any=ref('')  //ip地址ID
  let momIpAddress:any=ref('')    //IP地址
  
  let listData =  ref([]);
  interface listType {
    [x: string]: any,
  }
  let ipdata = ref<listType[]>([])
  // 获取ip数据的方法
  async function getIp(){
    let data = {
      datalist: [],
      IsUsePagination: false,
    }
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/mobileipgl_frm/extension/filter',axiosdata(data))
    if(res.returnValue.result.length>0){
      ipdata.value=res.returnValue.result
    }else{
      ipdata.value=[]
    }
  }
  // 选择IP地址
  function Warehouse_change(e:any){
    window.sessionStorage.setItem('momIpAddressid', e)
  ipdata.value.forEach((item:any)=>{
    if(item.id==e){
      window.sessionStorage.setItem('momIpAddress', item.momIpAddress)
      momIpAddress.value=item.momIpAddress
    }
  })
  }

  async function PrintingClick(){
    let momSpecifications=routeQuery.value.momSpecifications?routeQuery.value.momSpecifications.replace("φ", "").replace("Φ", "").replace("×", "x").split("x"):['0','1']
    
    // 工号 部件图号 零件图号 材质 外径 壁厚 数量 左坡口 左磨光 左内镗 
        let [flag,align,printStr,width,height]=[false,1,'',300,300]
        printStr='工号:'+routeQuery.value.momJobNumber+'  订单ID:'+routeQuery.value.momBatchProductionOrderId+'  部件图号:'+routeQuery.value.momComponentDrawingNo+'  零件图号:'+routeQuery.value.momPartDrawingNumber
        +'  材质:'+routeQuery.value.momMaterialQuality+'  外径:'+momSpecifications[0]+'  壁厚:'+momSpecifications[1]+'  长度:'+routeQuery.value.momLength+'  数量:'+momNumbers.value+'  左坡口:'+routeQuery.value.momLeftChamfer+'  左磨光:'+routeQuery.value.momLeftPolish+
        '  左内镗:'+routeQuery.value.momLeftInsideBoring +'  右内镗:'+routeQuery.value.momRightInsideBoring+'  右磨光:'+routeQuery.value.momRightPolish+'  右坡口:'+routeQuery.value.momRightChamfer
        let qrcodedata={
          'T1':routeQuery.value.momBatchProductionOrderId,
          'T2':'管段',
          'T3':momNumbers.value,
          'T4':routeQuery.value.momLength,
          'T5':momSpecifications[0],
          'T6':momSpecifications[1],
          'T7':routeQuery.value.momJobNumber
      }
          const bodydata=new FormData()
          bodydata.append('flag',flag)
          bodydata.append('str',JSON.stringify(qrcodedata))
          bodydata.append('align',align)
          bodydata.append('printStr',printStr)
          bodydata.append('width',width)
          bodydata.append('height',height)
        fetch('http://'+momIpAddress.value+':8080/printer/printQRWithContent',{
          method:'POST',
          // headers:{"Content-Type":"multipart/form-data:"},
          body:bodydata
        }).then(res=>{
          return res.json()
        }).then(res=>{
          ElMessage.success(JSON.stringify(res));
        }).catch(error=>{
          // ElMessage.error(JSON.stringify(error));
        })
      }  

  // 打捆数量
  let momNumbers=ref('')

  // 参数封装方法
  function axiosdata(e: any) {
    let FilterConditions: Array<{}> = []
    if (e) {
      e.datalist.forEach((item: any) => {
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
    if (FilterConditions.length > 0) {
      FilterConditions.forEach((item: any, index) => {
        if (FilterConditions.length - 1 == index) {
          item.relation = 0
        }
      })
      // FilterConditions[FilterConditions.length-1].relation=0 
    }
    let datas = {
      "entityFilter": {
        "FilterConditions": FilterConditions,
        "SortConditions": [],
        "IsUsePagination": e ? e.IsUsePagination : false,   //是否需要分页
        "Pagination": {
          "PageIndex": e ? e.pageNumber : 0,
          "PageSize": e ? e.pageSize : 0,
          "PageCount": 0,
          "TotalCount": 0
        }
      }
    }
    return datas
  }
  
  // 确定
  async function submitForm() {
  
    if(!routeQuery.value.momBatchProductionOrderId){
      ElMessage.error('当前数据分批ID为空，无法进行打捆！');return
    }
    if(!momNumbers.value){
      ElMessage.error('请输入打捆数量');return
    }
    if(momNumbers.value<'1'){
      ElMessage.error('打捆数量不能小于1');return
    }
    if(momNumbers.value>routeQuery.value.momNumber){
      ElMessage.error('打捆数量不能大于'+routeQuery.value.momNumber);return
    }
    if(!printernum.value){
      ElMessage.error('请输入打印张数');return
    }
    if(printernum.value<1){
      ElMessage.error('打印张数不能小于1');return
    }
    if(!momIpAddressid.value){
      ElMessage.error('请选择打印地址！');return
    }
    
    let res =await $post('/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/lineEdgeLibrary/outbound',{
      id:routeQuery.value.id,
      momNumber:momNumbers.value
    })
      for (let index = 0; index < printernum.value; index++) {
        PrintingClick()
      }
      ElMessage.success('打捆成功！');
    //   setTimeout(() => {
        window.history.go(1);
    //   router.push({path:'/'});
    //   }, 500);
  }
  </script>
  
  <style scoped>
  .qrcode_view{
    position: relative;
    width: 100%;
    background-color: white;
    padding: 10px 0;
    margin-top: 2px;
  }
  .header_center{
    width: 50%;
    font-size: 14px;
    text-align: left;
    padding-bottom: 15px;
    display: flex;
  }
  .header_viewtitle{
    text-align: left;
    font-size: 17px;
    font-weight: 600;
    width: 100%;
    padding-bottom: 10px;
    margin-bottom: 15px;
    border-bottom: 1px solid #d3d0d0;
  }
  .header_view{
    width: 94%;
    margin: auto;
  }
  .header_box{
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
    padding-top: 20px;
    padding-bottom: 25px;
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
  