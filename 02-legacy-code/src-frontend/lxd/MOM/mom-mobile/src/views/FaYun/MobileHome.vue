<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="formData.status" class="fill-tabs" @tab-change="handleClick" stretch style="height: 100%;">

        <!-- Tab1 -->
        <el-tab-pane :label="item.label" :name="item.name" class="fx-col" v-for="item in Tabs">
          <el-row :gutter="5" align="middle" justify="end" class="aside-search">
            <el-col :span="12">
              <el-input v-model="formData.momjobnumber" @keyup.enter="loadData" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.mompartsdrawingnumber" @keyup.enter="loadData" placeholder="部件图号">
                <template #append><el-icon @click="confirmClick" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
            <el-pagination :total="formData.total" v-model:current-page="formData.pageNumber" small :pager-count="5"
              :page-size="formData.pageSize" @current-change="loadData" layout="total, slot" background
              style="margin: 0 0 0 auto;"></el-pagination>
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

// =========== 1.头部搜索 ===========
// function goBack() {
//   router.back();
// }
const Tabs = [
  { name: "0", label: "未完成" },
  { name: "1", label: "已完成" },
];

// 表单
let formData = reactive<{ [x: string]: any }>({
  momjobnumber: '',//工号
  mompartsdrawingnumber: '',//部件图号
  total: 0,//总数
  pageNumber: 1,//页数
  pageSize: 20,
  status:"0",
})

function confirmClick() {
  formData.pageNumber = 1;
  loadData();
}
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
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/shipping/selectShippingListData', formData)
  listData.value = res.data;
  formData.total = res.totality || 0 ;
}

// 点击卡片
function goTask(query: object) {
  if (formData.status === '0') {
    router.push({ name: 'fayunTask', state: { params: JSON.stringify(query), activeName: formData.status } })
  }
}

/* ✨ 默认执行函数 */
onActivated(() => { loadData() });
</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}
</style>