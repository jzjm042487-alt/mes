<template>
    <div class=" page-box">
        <div class="menu_view">
            <div v-for="(item,index) in menuList" @click="goTask(index+1)" :key="index">
                <el-icon v-if="index==0" size="24"><Notebook /></el-icon>
                <el-icon v-if="index==1" size="24"><Tickets /></el-icon>
                <el-icon v-if="index==2" size="24"><Collection /></el-icon>
                <el-icon v-if="index==3" size="24"><Postcard /></el-icon>
               <p style=" font-style: italic;padding-bottom:0;margin-bottom:0"> {{ item.name }}</p>
            </div>
        </div>
    </div>
  </template>
  
  <script setup lang="ts">
  import { ref, reactive , onMounted } from "vue";
  import { useRouter } from "vue-router";

  onMounted(()=>{
    document.title='探伤检查'
  })
  interface listType {
    [x: string]: any,
  }
  const router = useRouter();
  let menuList = ref<listType[]>([
    {name:'RT/TOFD探伤',title:'RT'},
    {name:'UT探伤',title:'UT'},
    {name:'MT/PT探伤',title:'MT'},
  ])
  // 点击菜单
  function goTask(obj:any){
        router.push({name:'TSJClist', state:{params:obj}})
  }
  </script>
  
  <style scoped>
  .menu_view>div{
    width: 33%;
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
 

  </style>