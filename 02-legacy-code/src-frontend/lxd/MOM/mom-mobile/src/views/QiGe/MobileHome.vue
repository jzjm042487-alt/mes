<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="formData.status" class="fill-tabs" @tab-change="handleClick" stretch style="height: 100%;">

        <!-- Tab1 -->
        <el-tab-pane :label="item.label" :name="item.name" class="fx-col  dbl-search" v-for="item in Tabs">
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
            <el-col :span="12">
              <el-input v-model="formData.momjobnumber" @keyup.enter="loadData" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.mompartsdrawingnumber" @keyup.enter="loadData" placeholder="部件图号">
              </el-input>
            </el-col>

            <el-col :span="12">
              <div>
                <el-select v-model="formData.starttime" placeholder="年度" clearable>
                    <el-option v-for="item in yearOpt" :key="item" :label="item" :value="item">
                      {{ item }}年
                    </el-option>
                </el-select>
              </div>
            </el-col>
            <el-col :span="12">
              <div class="filter-item fx">
                <div class="fx-fill">
                  <el-select v-model="formData.endtime" placeholder="月度" clearable>
                      <el-option v-for="item in 12" :key="item" :label="item" :value="item">
                        {{ item }}月
                      </el-option>
                  </el-select>
                </div>
                <el-button type="primary" @click="loadData">
                  <el-icon><Search /></el-icon>
                </el-button>
              </div>
            </el-col>
          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" @click-card="goTask" :column="2"></ListCard>
        </el-tab-pane>

      </el-tabs>

    </main>
    <!-- 弹窗等 -->
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onActivated, onMounted } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'

const router = useRouter();

/* ✨ 默认执行函数 */
onActivated(() => { loadData() });

// =========== 1.头部搜索 ===========
// function goBack() {
//   router.back();
// }
const Tabs = [
  { name: 0, label: "未完成" },
  { name: 1, label: "已完成" },
];
let yearOpt = ref<number[]>([]);

// 表单
let formData = reactive<{ [x: string]: any }>({
  momjobnumber: '',//工号
  mompartsdrawingnumber: '',//部件图号
  total: 0,//总数
  pageNumber: 1,//页数
  pageSize: 9999,
  status:0,
  starttime:'',
  endtime:'',
})

// 标签页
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
let fieldConf = [{
  label: '工号:',
  prop: 'momjobnumber'
}, {
  label: '部件号:',
  prop: 'mompartsdrawingnumber',
}, {
  label: '部件名称:',
  prop: 'mompartsdrawingname',
  span: 2,
}, {
  label: '需求数:',
  prop: 'momplanquantity',
}, {
  label: '完成数:',
  prop: 'momcompletedquantity',
},]
// 查询
async function loadData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/gasCutting/selectGasCuttingListData', formData)
  listData.value = res.data;
  formData.total = res.totality || 0 ;
}

// 点击卡片
function goTask(query: object) {
  router.push({ name: 'qigeTask', state: { params: JSON.stringify(query), activeName: formData.status } })
}
/* ✨5.默认执行函数 */
onMounted(() => {
  formData.starttime = new Date().getFullYear();
  formData.endtime = new Date().getMonth() + 1;
  yearOpt.value = Array.from(new Array(20), (_, i) => i + formData.starttime - 10);
})
</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}
.filter-item{
  align-items: center;
}
</style>