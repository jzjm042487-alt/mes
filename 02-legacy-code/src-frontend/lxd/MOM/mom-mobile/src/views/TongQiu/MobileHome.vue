<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">

          <el-row :gutter="5" align="middle" justify="end" class="aside-search">
            <el-col :span="12">
              <el-input v-model="formData.momjobnumber" @keyup.enter="loadData" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.mompartdrawno" @keyup.enter="loadData" placeholder="部件图号">
                <template #append><el-icon @click="confirmClick" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>

          <el-row align="middle" justify="end" class="aside-search">
            <el-col :span="20">
              <el-pagination :total="formData.total" v-model:current-page="formData.pageNumber" :page-size="formData.pageSize"
                layout="total,slot" background small :pager-count="5"
                style="margin: 0 0 0 auto;"></el-pagination>
            </el-col>
            <el-col :span="4" style="padding-top: 0.05rem;">
              <el-button type="primary" size="small" @click="Add">新增</el-button>
            </el-col>

          </el-row>
          <ListCard :Data="listData" :field-conf="fieldConf" @click-card="goTask" ></ListCard>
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
import { $post } from '@/utils/request'

const router = useRouter();

// 表单
let formData = reactive<{ [x: string]: any }>({
  momjobnumber: '',//工号
  mompartdrawno: '',//部件图号
  total: 0,//总数
  pageNumber: 1,//页数
  pageSize: 20,
  status: "0",
})

function confirmClick() {
  formData.pageNumber = 1;
  loadData();
}

// ✨ 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([
])
// 卡片字段
let fieldConf = [{
  label: '工号:',
  prop: 'momjobnumber',
}, {
  label: '部件图号:',
  prop: 'mompartdrawno',
},]
// 查询
async function loadData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/StockFeeding/getStockFeedingMainData', formData)
  listData.value = res.data;
  formData.total = res.totality || 0;
}

// 点击卡片
function goTask(query: object) {
}

// 新增
function Add() {
  router.push({ name: 'tongqiuTask' })
}

/* ✨ 默认执行函数 */
onActivated(() => { loadData() });


</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}
</style>