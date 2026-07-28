<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="formData.status" class="fill-tabs" @tab-change="handleClick" stretch style="height: 100%;">

        <!-- Tab1 -->
        <el-tab-pane :label="item.label" :name="item.name" class="fx-col  dbl-search" v-for="item in Tabs">
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
            <el-col :span="12">
              <el-input v-model="formData.momJobNumber" @keyup.enter="loadData" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.componentDrawingNumber" @keyup.enter="loadData" placeholder="零件图号">
                <template #append><el-icon @click="loadData" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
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
import { ref, reactive, onActivated } from "vue";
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

// 表单
let formData = reactive<{ [x: string]: any }>({
  momJobNumber: '',//工号
  componentDrawingNumber: '',//部件图号
  total: 0,//总数
  pageNumber: 1,//页数
  pageSize: 9999,
  status:0,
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
  prop: 'momJobNumber'
}, {
  label: '零件图号:',
  prop: 'componentDrawingNumber',
}, {
  label: '零件名称:',
  prop: 'componentDrawingName',
  span: 2
}, {
  label: '需求数:',
  prop: 'qty',
}, {
  label: '完成数:',
  prop: 'reportQty',
},]
// 查询
async function loadData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/rollWeldingReportService106/getRollWeldingData', formData)
  listData.value = res.data;
  formData.total = res.totality || 0 ;
}

// 点击卡片
function goTask(query: object) {
  router.push({ name: 'juanhanTask', state: { params: JSON.stringify(query), activeName: formData.status } })
}
/* ✨5.默认执行函数 */
</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}
.filter-item{
  align-items: center;
}
</style>