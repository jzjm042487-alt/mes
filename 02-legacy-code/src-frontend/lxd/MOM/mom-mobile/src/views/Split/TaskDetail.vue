<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" justify="end" class="aside-search">
            <el-col :span="24" class="card-tool">
              <el-input size="default" v-model="formData.momlength" @keyup.enter="loadData" placeholder="长度" 
              type="number" style="padding-top: 5px;">
                <template #append><el-icon @click="loadData" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>
            <ListCard :Data="listData" :field-conf="fieldConf" :column="2"  @click-card="goTask">
            </ListCard>
        </div>
      </div>

    </main>
    <!-- 弹窗等 -->
  </div>
</template>

<script setup lang="ts">
import { onActivated, ref ,onMounted} from "vue";
import { useRouter } from "vue-router";
import { Search } from '@element-plus/icons-vue';
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import { reactive } from "vue";

const router = useRouter();

/* ✨ 默认执行函数 */
onActivated(() => { loadData() });

// =========== 1.头部搜索 ===========

const formData = reactive({
  id:"",
  momstatus:"",
  momlength:'',
})

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any
}
let listData = ref<listType[]>([
])
// 卡片字段
let fieldConf=[{
  label:'材料长度:',
  prop:'momlength',
  html:(val:any)=>{return `<b style="color:#fa4448" class="basefont">${val}</b>`}
},{
  label:'用料数量:',
  prop:'momplannedquantitys',
  html:(val:any)=>{return `<b class="basefont">${val}</b>`}
},{
  label:'材质/规格:',
  prop:'specifications',
  format:(val:string)=>val.replace(/\,/g,' , '),
  span:2
},{
  label:'工号:',
  prop:'jobnumber',
  span:2
},{
  label:'部件图号:',
  prop:'partsdrawingnumbers',
  format:(val:string)=>val.replace(/\//g,' / '),
  span:2
},{
  label:'已完成数量:',
  prop:'momcompletedquantitys',
},{
  label:'计划完成时间:',
  prop:'layoutplandate',
  format:(val:string)=>val===null?'暂无':val.substring(0,10)
},{
  label:'生产状态:',
  prop:'status',
  format:(val:any)=>{if(val==0){return '未生产'}else if(val==1){return '生产中'}else if(val==2){return '已完成'}}
}]
// 查询
async function loadData() {
  let res =await $post('/api/dgmompt/dgmomgl/v1.0/Preparation/getCuttingTaskHomePageData', formData)
  if (res.status==200) {
    listData.value = res.data;
  }
}



// 点击卡片
function goTask(obj:any){
  router.push({name:'SplitTask',state:{ info: JSON.stringify(obj) ,tab: formData.momstatus}})
}

// 周期
onMounted(() => {
  if (history.state.info) {
    const params = JSON.parse(history.state.info);
    formData.id = params.id;
    formData.momstatus = params.momstatus;
  } else {
    throw new Error('非法跳转！')
  }
  loadData();
})
</script>

<style scoped>

</style>