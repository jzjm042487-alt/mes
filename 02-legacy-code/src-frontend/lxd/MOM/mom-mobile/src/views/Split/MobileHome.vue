<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="activeName" class="fill-tabs" @tab-change="handleClick" stretch style="height: 100%;">
        <el-tab-pane :label="tab.label" :name="tab.value" class="fx-col" v-for="tab in Tabs" >
          <el-row :gutter="5" align="middle" justify="end" class="aside-search">
            <el-col :span="12">
              <el-input  v-model="jobNum" @keyup.enter="loadData" placeholder="工号"
                ></el-input>
            </el-col>
            <el-col :span="12">
              <el-input  v-model="partNum" @keyup.enter="loadData" placeholder="部件图号">
                <template #append><el-icon @click="loadData" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>
            <ListCard :Data="listData" :field-conf="fieldConf" :column="2"  @click-card="goTask">
            </ListCard>
        </el-tab-pane>
      </el-tabs>

    </main>
    <!-- 弹窗等 -->
  </div>
</template>

<script setup lang="ts">
import { onActivated, ref } from "vue";
import { useRouter } from "vue-router";
import { Search } from '@element-plus/icons-vue';
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'

const router = useRouter();

/* ✨ 默认执行函数 */
onActivated(() => { loadData() });

// =========== 1.头部搜索 ===========

// 搜索
let partNum = ref('')
let jobNum=ref('')//工号
let momLength = ref ('');
// 标签页
const activeName = ref('0')
const handleClick = (tabName: string) => {
  loadData();
  // 根据tabName去请求不同的数据
}

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any
}
let listData = ref<listType[]>([
])
const Tabs = [
  { label:"未完成" ,value:"0" },
  { label:"已完成" ,value:"1" },
]
// 卡片字段
let fieldConf=[{
  label:'工号:',
  prop:'jobnumber',
  span:2,
},{
  label:'部件号:',
  prop:'partsdrawingnumber',
  span:2,
},{
  label:'材质/规格:',
  prop:'specifications',
  span:2,
},{
  label:'计划时间:',
  prop:'layoutplandate',
  span:2,
},]
// 查询
async function loadData() {
  let res =await $post('/api/dgmompt/dgmomgl/v1.0/Preparation/getCuttingTaskHomePageFirstData', {
     jobnumber:jobNum.value ,partsdrawingnumber:partNum.value,momstatus:activeName.value,
     momlength:momLength.value})
  if (res.status==200) {
    listData.value = res.data;
    listData.value.forEach((item:any) => {
      item.momstatus=activeName.value;
    })
  }
}



// 点击卡片
function goTask(obj:object){
  router.push({name:'SplitDetail',state:{ info: JSON.stringify(obj) ,tab: activeName.value }})
}
</script>

<style scoped>

</style>