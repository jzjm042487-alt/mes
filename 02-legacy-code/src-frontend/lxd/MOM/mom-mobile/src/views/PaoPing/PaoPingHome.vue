<template>
  <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs">
        <div class="el-tab-pane fx-col">
          <!-- 搜索 -->
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
            <el-col :span="12">
              <el-input size="default" v-model="search.momjobnumber" @keyup.enter="loadData" placeholder="工作号"
                style="padding-bottom: 5px;">
              </el-input>
              <el-input size="default" v-model="search.componentdrawingnumber" @keyup.enter="loadData" placeholder="零件图号">
              </el-input>
            </el-col>
            <el-col :span="12">
              <el-input size="default" v-model="search.partsdrawingnumber" @keyup.enter="loadData" placeholder="部件号"
                style="padding-bottom: 5px;">
              </el-input>
              <el-input size="default" v-model="search.length" @keyup.enter="loadData" placeholder="长度" type="number">
                <template #append><el-icon @click="loadData" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>
          
            <ListCard :Data="listData" :field-conf="fieldConf"  @click-card="goTask" :column="2">
            </ListCard>

        </div>
      </div>

    </main>
    <!-- 弹窗等 -->
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onActivated } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post  } from '@/utils/request'
const router = useRouter();

/* ✨ 默认执行函数 */
onActivated(() => { loadData() });

// =========== 1.头部搜索 ===========
let loading=ref(false);
// 查询
let search = reactive({
  momjobnumber:'',
  partsdrawingnumber:'',
  length:'',
  componentdrawingnumber:''
})
// 加载数据
async function loadData() {
  let res =await $post('/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getAutomaticWeldingHomePageData', search)
  if (res.status==200) {
    listData.value = res.data;
  }
}


// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([])
// 卡片字段
let fieldConf=[{
  label:'工作号：',
  prop:'momjobnumber'
},{
  label:'部件图号：',
  prop:'partsdrawingnumber'
},{
  label:'规格/材质：',
  prop:'specifications',
  span:2
},{
  label:'零件图号：',
  prop:'componentdrawingnumber',
  span:2
},{
  label:'管子数量：',
  prop:'numberofpipes'
},{
  label:'长度：',
  prop:'momlength'
},]
// 点击卡片
function goTask(obj:any){
  router.push({name:'PaoPingForm', state:{params:JSON.stringify(obj)}})
}

</script>

<style scoped>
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