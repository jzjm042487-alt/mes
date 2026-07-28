<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="activeName" class="fill-tabs" @tab-change="handleClick" stretch style="height: 100%;">

        <!-- Tab1 -->
        <el-tab-pane :label="item.label" :name="item.name" class="fx-col" v-for="item in Tabs">
          <el-row :gutter="5" align="middle" justify="end" class="aside-search">
            <el-col :span="12">
              <el-input   v-model="jobNum" @keyup.enter="loadData" placeholder="工号"
                ></el-input>
            </el-col>
            <el-col :span="12">
              <el-input   v-model="partNum" @keyup.enter="loadData" placeholder="部件图号">
                <template #append><el-icon @click="confirmClick" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>
          
            <ListCard :Data="listData" :field-conf="fieldConf"  @click-card="goTask"></ListCard>
        </el-tab-pane>

      </el-tabs>

    </main>
    <!-- 弹窗等 -->
  </div>
</template>

<script setup lang="ts">
import { ref , onActivated } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'

const router = useRouter();


// =========== 1.头部搜索 ===========
const Tabs = [
  { name: "0", label: "未完成" },
  { name: "1", label: "已完成" },
];
// 搜索
let partNum = ref('')
let jobNum=ref('')//工号
function confirmClick() {
  loadData();
}
// 标签页
const activeName = ref('0')
const handleClick = (tabName: string) => {
  loadData();
  // 根据tabName去请求不同的数据
}

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([
])
// 卡片字段
let fieldConf=[{
  label:'工号:',
  prop:'jobnumber'
},{
  label:'部件图号:',
  prop:'partsdrawingnumbers',
  format:(val:string)=>val.replace(/\//g,' / ')
},{
  label:'规格/材质:',
  prop:'specifications',
  format:(val:string)=>val.replace(/\,/g,' , ')
},{
  label:'计划完成时间:',
  prop:'layoutplandate',
  format:(val:string)=>val===null?'暂无':val.substring(0,10)
},]
// 查询
async function loadData() {
  let res =await $post('/api/dgmompt/dgmomgl/v1.0/Preparation/getChamferHomePageData ', { jobnumber:jobNum.value ,partsdrawingnumbers:partNum.value,status:activeName.value})
  listData.value = res.data;
}

// 点击卡片
function goTask(query:object){
  router.push({name:'chamferTask', state:{params:JSON.stringify(query),activeName:activeName.value}})
}
/* ✨ 默认执行函数 */

onActivated(() => { loadData() });
</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}

</style>