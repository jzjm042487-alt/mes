<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <div class="fx-fill">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <el-input size="default" v-model="formData.mompackageno" placeholder="包装" @keyup.enter="loadData">
                </el-input>
            </el-col>
            <el-col :span="12">
              <DateSelect @submit="DateRangeChange" :range="false" :value="formData.mompackagetime"></DateSelect>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" justify="space-between" class="aside-search" >
            <el-col :span="12">
              <el-input size="default" v-model="formData.mompacker" placeholder="报工人" @keyup.enter="loadData">
                </el-input>
            </el-col>
            <el-col :span="12">
              <el-button type="primary" @click="Add" icon="Plus">新增</el-button>
              <el-button type="primary" @click="confirmClick" icon="Search">查询</el-button>
            </el-col>
          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" >
          </ListCard>
        </div>
      </div>
    </div>


  </div>
</template>

<script setup lang="ts">
import { ref, onActivated } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import DateSelect from "@/components/DateRange.vue";
import { reactive } from "vue";

const router = useRouter();

/* ✨ 默认执行函数 */
onActivated(() => { loadData();});

// =========== 1.头部搜索 ===========

// 搜索
function confirmClick() {
  loadData();
}
// 表单值
let formData = reactive({
  mompackageno: "",//包号
  mompackagetime: "", //时间
  mompacker: "", //人员
  momtype:"0",
})

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([])
// 卡片字段
let fieldConf = [{
  label: "包号:",
  prop: "mompackageno",
},{
  label: "报工时间:",
  prop: "mompackagetime",
},  {
  label: "报工人:",
  prop: "mompacker",
}, ]


/* ✨ 函数 */

// 查询
async function loadData() {
  let res = await $post(`/api/dgmompt/dgmomgl/v1.0/packing/getPackingData`, formData)
  listData.value = res.data;
}

// 点击卡片
function Add() {
  router.push({ name: 'BaoZhuangTask' })
}

// 日期选择
function DateRangeChange(range: Array<string>) {
  formData.mompackagetime = range[0];
}

</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}

.select-mask {
  width: 70%;
}
</style>