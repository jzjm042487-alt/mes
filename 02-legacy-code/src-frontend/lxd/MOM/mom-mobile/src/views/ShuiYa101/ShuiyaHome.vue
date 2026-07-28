<template>
  <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="activeTab" class="fill-tabs" @tab-change="tabChange" stretch style="height: 100%;">

        <el-tab-pane :label="pane.label" class="fx-col dbl-search" v-for="pane in paneList" :name="pane.name">
          <!-- 搜索 -->
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
            <el-col :span="12">
              <div style="position: relative;" class="filter-item">
                <el-input size="default" v-model="formData.jobnumber" placeholder="工作号" @keyup.enter="loadData">
                </el-input>
              </div>
            </el-col>

            <el-col :span="12">
              <div style="position: relative;" class="filter-item">
                <el-input size="default" v-model="formData.partno" placeholder="部件号" @keyup.enter="loadData">
                  <template #append><el-icon @click="loadData" style="color:#409eff ;">
                      <Search />
                    </el-icon></template>
                </el-input>
              </div>
            </el-col>
          </el-row>
          <!-- 卡片列表 -->
          <ListCard :Data="listData1" :field-conf="fieldConf" @click-card="cardClick" :column="2">
          </ListCard>
        </el-tab-pane>

      </el-tabs>
    </main>


  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, onActivated } from "vue";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import router from "@/router";

/*✨ 1.特殊属性 */
interface listType {
  [x: string]: any,
}

/* *✨ 2.变量声明 */
let loading = ref(false);
// 标签页
const activeTab = ref('0');
const paneList = [
  { name: "0", label: '未完成' },
  { name: "1", label: '已完成' },
]
// 表单
let formData = reactive<{ [x: string]: any }>({
  jobnumber: '',//工号
  partno: '',//部件图号
})


/* ✨ 弹窗 */

// 卡片列表
let listData1 = ref<listType[]>([]);
// 卡片字段
let fieldConf = [{
  label: '工号:',
  prop: 'jobnumber',
}, {
  label: '部件号:',
  prop: 'partno'
}, {
  label: '管屏数量:',
  prop: 'tubeqty',
}, {
  label: '需求数量:',
  prop: 'momplanquantity',
}, {
  label: '完成数量:',
  prop: 'momcompletedquantity',
},]


/* ✨3.事件函数 */

// 查询、加载
async function loadData() {
  let query = {
    jobnumber: formData.jobnumber,//工号
    partno: formData.partno,//部件图号
    type: 0,// 首页
    momtype: 2,//接口类型 
    status: activeTab.value,//完工状态
  };
  // 使用/mock开头的是模拟接口
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/teamPlan/getTeamPlanListData101', query,)
  listData1.value = res.data;
}

/* ✨4.功能按钮函数 */

// 点击tab切换
const tabChange = (tabName: string) => {
  loadData();
}
// 点击卡片
function cardClick(obj: object, index: any) {
  router.push({ name: 'Shuiya101Task', state: { params: JSON.stringify(obj), tab: activeTab.value } })
}
/* ✨5.默认执行函数 */
onMounted(() => {
})
onActivated(() => { loadData() });
</script>

<style scoped>
.icon-mask {
  width: 70%;
}
</style>