<template>
  <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
    <!-- 头部标题 -->
    <nav class="header-search ">
      <div class="head-box">
        <el-icon size="20px" @click="goBack">
          <ArrowLeft />
        </el-icon>
        <span>报工列表页</span>
      </div>
    </nav>
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="activeTab" class="fill-tabs" @tab-change="tabChange" stretch style="height: 100%;">

        <!-- Tab1 -->
        <el-tab-pane label="已报工" name="first" class="fx-col dbl-search">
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
          <!-- 卡片列表 -->
          <ListCard :Data="listData1" :field-conf="fieldConf" @load-data="setCardData" @click-card="cardClick" :column="2" >
          </ListCard>
        </el-tab-pane>

        <!-- Tab2 -->
        <el-tab-pane label="未报工" name="second" class="fx-col">
          <!-- 搜索 -->
          <el-row :gutter="5" align="middle" justify="end" class="aside-search">
            <el-col :span="10">
              <el-input size="large" v-model="search.momjobnumber" @keyup.enter="loadData" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="10">
              <el-input size="large" v-model="search.componentdrawingnumber" @keyup.enter="loadData"
                placeholder="部件图号"></el-input>
            </el-col>
            <el-col :span="4" class="card-tool">
              <el-button type="primary" plain size="default" @click="loadData">搜索</el-button>
            </el-col>
          </el-row>
          <!-- 卡片列表 -->
          <ListCard :Data="listData2" :field-conf="fieldConf" @click-card="cardClick" :card-class-name="cardClass">
          </ListCard>
        </el-tab-pane>
      </el-tabs>
    </main>
    <!-- 弹窗等 -->

  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
const router = useRouter();

/* 1.特殊属性 */
interface listType {
  [x: string]: any,
}
/* 2.变量声明 */
let loading = ref(false);
// 标签页
const activeTab = ref('first')
// 搜索
let search = reactive({
  momjobnumber: '',
  componentdrawingnumber: '',
  partsdrawingnumber: '',
  length: ''
})
// 卡片列表
let listData1 = ref<listType[]>([]);
let listData2 = ref<listType[]>([]);
// 卡片字段
let fieldConf = [{
  label: '工号:',
  prop: 'momjobnumber',
  html:(val:string,row:any)=>`<i style="color:red">${val}</i>`
}, {
  label: '部件图号:',
  prop: 'partsdrawingnumber'
}, {
  label: '规格/材质:',
  prop: 'specifications'
}, {
  label: '零件图号:',
  prop: 'componentdrawingnumber'
}, {
  label: '计划完成时间:',
  prop: 'date',
  format:(val:string)=>val.substring(0,10)
},]
/* 3.事件函数 */
// 查询、加载
async function loadData() {
  // 使用/mock开头的是模拟接口
  let res = await $post('/mock/dgmompt/dgmomgl/v1.0/Material/taskList', search,)
  console.log('res=>', res);
  if (res.status === 200) {
    if(activeTab.value==='first'){
      listData1.value = res.data;
    }else if(activeTab.value==='second'){
      listData2.value = res.data;
    }
  }
}
// 加载更多
function setCardData(cb:Function){
  cb&&cb();
}
/* 4.功能按钮函数 */
// 点击头部返回
function goBack() {
  router.back();
}
// 点击tab切换
const tabChange = (tabName: string) => {
  console.log(tabName)
}
// 点击卡片
function cardClick(obj: object,index:any) {
  console.log(`点击的数据是=>${index}：`, obj);
}
/* 5.默认执行函数 */
onMounted(() => {
  loadData();
})
// 卡片动态样式，到common.css中搜索 .green 类名可以设置,可实现点击改变背景
function cardClass(item: any) {
  if (item.status) {
    return 'green'
  }
  return ''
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
  content: '';
}
</style>