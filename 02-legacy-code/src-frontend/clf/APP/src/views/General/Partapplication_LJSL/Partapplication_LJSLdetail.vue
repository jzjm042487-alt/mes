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
      <div  class="center_view" v-for="(item,index) in detaildata.detailChildVos"  :key="index">
        <div style="width:100%">零件名称：{{item.compname}}</div>
        <div>零件图号：{{ item.drawing }}</div>
        <div>材质：{{ item.mrl }}</div>
        <div>工艺路线：{{item.routeline}}</div>
        <div>数量：{{item.momnumber}}</div>
      </div>
      <!-- <div v-if="!detaildata.detailChildVos"><van-empty description="暂无数据" /></div> -->
    </div>
  
  
    </div>
  </template>
  <script setup lang="ts">
  // import ListCard from "@/components/listCard.vue";
  import { onMounted,  ref, computed } from "vue";
  import {  $get,$post } from "@/utils/request";
  import { ElMessage } from 'element-plus';
  onMounted(() => {
    if (history.state.params) {
      const params = JSON.parse(history.state.params);
      Object.assign(routeQuery.value, params)
    }
    getdetail_data();   //获取详情数据
  })

  let detaildata:any=ref({})
  let routeQuery:any = ref({
        id:'',
      }) //上一个页面的传参
  // 获取详情数据
  async function getdetail_data() {
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDetailData/'+routeQuery.value.id
    ,{},{
      headers:{"Content-Type":"application/x-www-form-urlencoded;"}
    }
    )
    if(res.status==200){
      detaildata.value=res.data
    }else{
      detaildata.value={}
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
  