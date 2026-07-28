<template>
    <div >
      <!-- 表单 -->
      <div class="header_box">
          <div class="header_view">
             <div style="display: flex;flex-wrap: wrap;">
                  <div class="header_center" style="width:75%">单据编号：{{detaildata.momoutcode}}</div>
                  <div class="header_center" >所属作业组：{{ detaildata.momteamname||'-' }}</div>
                  <div class="header_center" >申请人员：{{ detaildata.name_CHS }}</div>
                  <div class="header_center">单据时间：{{ detaildata.momdocumenttime }}</div>
                  <div class="header_center">工号：{{detaildata.momjobnumber}}</div>
                  <div class="header_center" style="padding-bottom:0">部件图号：{{detaildata.mompartsdrawingnumber}}</div>
                  <div class="header_center" style="padding-bottom:0">部件名称：{{detaildata.mompartsdrawingname}}</div>
             </div>
          </div>
      </div>
  
      <div style="height:74vh;overflow:auto;">
      <div  class="center_view" v-for="(item,index) in detailChildVos"  :key="index">
        <div style="width:100%">零件名称：{{item.compname}}</div>
        <div>零件图号：{{ item.drawing }}</div>
        <div>材质：{{ item.mrl }}</div>
        <div>工艺路线：{{item.routeline}}</div>
        <div>数量：{{item.momnumber}}</div>
        <div v-if="flag=='0'">可退库数量：{{item.returnableinventoryquantity}}</div>
        <div v-if="flag=='0'">退库数量：<el-input @input="holeDiggingclick(item,index)"  v-model="item.returnableinventorynumber" clearable style="width: 50%;" oninput="value=value.replace(/\D|^0/g, '')" placeholder="请输入"></el-input></div>
      </div>
    </div>
  
     <el-row justify="space-around" class="btn-group" v-if="flag=='0'">
            <el-button type="primary" style="width: 30%;" @click="buttom_click(1)" :disabled="btnAble">返回</el-button>
            <el-button type="primary" style="width: 30%;" @click="buttom_click(2)" :disabled="btnAble">提交</el-button>
      </el-row>
    </div>
  </template>
  <script setup lang="ts">
  import { onMounted,  ref, computed } from "vue";
  import {  $get,$post } from "@/utils/request";
  import { ElMessage } from 'element-plus';
  let btnAble = computed(() => {
      return false
    })
  onMounted(() => {
    if (history.state.params) {
      const params = JSON.parse(history.state.params);
      Object.assign(routeQuery.value, params)
    }
    let flags=sessionStorage.getItem('flag')
    if(flags){flag.value=flags}
    if(sessionStorage.getItem('flag')=='0'){
      document.title='可退库单据-详情'
    }else{
      document.title='退库历史-详情'
    }
    getdetail_data();   //获取详情数据
  })
  // =========== 2.主体列表 ===========
  interface listType {
    [x: string]: any,
  }
  let flag=ref('0')
  let detailChildVos=ref<listType[]>([]);
  let detaildata:any=ref({
    id:'',
    productionorderid:'',
    teamid:''
  })
  let routeQuery:any = ref({
        id:'',
      }) //上一个页面的传参
  // 报工 返回
   async function buttom_click(e:any){
    if(e==1){
      history.back()
    }else{
      let datalist: Array<{}> = []
      detailChildVos.value.forEach((item:any) => {
        datalist.push({
          mainId:detaildata.value.id,
          childId:item.id,
          productionorderid:detaildata.value.productionorderid,
          returnableinventorynumber:item.returnableinventorynumber||0,
          returnableinventoryquantity:item.returnableinventoryquantity,
          teamid:detaildata.value.teamid,
          mompartlist:item.mompartlist,
          momnumber:item.momnumber
        })
      });
      let res = await $post('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/insertTKData',datalist)
      if(res.status==200){
          ElMessage.success('提交成功');
          history.back()
      }else{
           ElMessage.error(res.info);
      }
    }
   
   }
    // 输入处理0开头的方法
    function holeDiggingclick(e:any,index:any){
           if(e.returnableinventorynumber>0){
              var str = e.returnableinventorynumber.toString(); // 将数字转换为字符串
              e.returnableinventorynumber = str.replace(/^0+/, ''); // 使用正则表达式替换掉前导零
              if( e.returnableinventorynumber>e.returnableinventoryquantity){
                ElMessage.error('当前输入的数量不能大于可退库数量'+e.returnableinventoryquantity);
                 setTimeout(() => {
                  e.returnableinventorynumber =''
                 }, 500);
              }
            }
    }
  // 获取详情数据
  async function getdetail_data() {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getTKDetailMainData/'+routeQuery.value.id+'/'+sessionStorage.getItem('flag')
    ,{},{
      headers:{"Content-Type":"application/x-www-form-urlencoded;"}
    }
    )
    if(res.status==200){
      detaildata.value=res.data
      detailChildVos.value=res.data.detailChildVos
    }else{
      detaildata.value.id='',
      detaildata.value.productionorderid='',
      detaildata.value.teamid='',
      ElMessage.error(res.info);
    }
   
  }
  
  </script>
  
  <style scoped>
  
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
    background-color: white;
    border-radius: 5px;
    margin-top: 10px;
  }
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
    padding-bottom: 10px;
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
  