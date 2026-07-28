<template>
    <div class=" page-box">
        <div class="menu_view">
          <div v-for="(item,index) in menuList" @click="goTask(index+1)" :key="index">
                <el-icon v-if="index==0" size="24"><Notebook /></el-icon>
                <el-icon v-if="index==1" size="24"><Tickets /></el-icon>
                <el-icon v-if="index==2" size="24"><Collection /></el-icon>
               <p style=" font-style: italic;padding-bottom:0;margin-bottom:0"> {{ item.name }}</p>
            </div>
        </div>
    </div>
  </template>
  
  <script setup lang="ts">
  import { ref, reactive , onMounted } from "vue";
  import { useRouter } from "vue-router";
  onMounted(()=>{
    document.title='探伤派工'
  })
  const router = useRouter();
  let menuList = ref<listType[]>([
    {name:'RT派工'},
    {name:'UT派工'},
    {name:'MT/PT派工'}
    // ,{name:'管圈派工'}
])
  interface listType {
    [x: string]: any,
  }
  // 点击菜单
  function goTask(obj:any){
    router.push({name:'TSPGlist', state:{params:obj}})
  }

  </script>
  
  <style scoped>
  .menu_view>div{
    width: 25%;
    text-align: center;
    font-size: 16px;
    font-weight: 600;
    padding: 20px 0;
  }
.page-box{
    background-color: #fff;
    height: 100vh;
}
  .menu_view{
    width: 90%;
    margin: auto;
    display: flex;
    flex-wrap: wrap;
  }
  .pd-btm {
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
  
  .load-text{
    padding: 50px 5px 100px 5px;
  }
  
  </style>