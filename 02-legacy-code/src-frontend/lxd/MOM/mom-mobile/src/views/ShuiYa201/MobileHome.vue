<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <div class="fx-fill">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <el-input size="default" v-model="formData.mompackageno" placeholder="水压批次号" @keyup.enter="loadData">
                </el-input>
            </el-col>
            <el-col :span="12">
              <DateSelect @submit="DateRangeChange" :range="false"  :value="formData.mompackagetime"></DateSelect>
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

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" :card-class-name="()=>'slotBtm'"
            @click-card="clickCard">
            <template #default="{row}">
              <el-row style="padding:0px 20px 10px 0px;" justify="end">
                <el-button type="primary" size="small" @click.stop="toZJForm(row)">质检表单</el-button>
              </el-row>
            </template>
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
import { ElMessage } from "element-plus";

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
  momtype:"1",
})

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([])
// 卡片字段
let fieldConf = [{
  label: "批次号:",
  prop: "mompackageno",
},{
  label: "报工时间:",
  prop: "mompackagetime",
},  {
  label: "报工人:",
  prop: "mompacker",
},]


/* ✨ 函数 */

// 查询
async function loadData() {
  let res = await $post(`/api/dgmompt/dgmomgl/v1.0/Hydraulic101/getPackingData`, formData)
  listData.value = res.data;
}

// 新增
function Add() {
  router.push({ name: 'Shuiya201Add' })
}

// 日期选择
function DateRangeChange(range: Array<string>) {
  formData.mompackagetime = range[0];
}

// 跳转质检表单
function toZJForm(row: listType) { 
  if (!row.formid) {
    ElMessage.warning('没有质检表单id');
    return;
  }
  window.location.href = `/clf/mobile/index.html#/Qualitytesting_ZLJC?itemid=${row.formid}&luciflag=201`;
}

// 点击卡片
function clickCard(row:any) { 
  router.push({ name: 'Shuiya201Task' , state: { data: JSON.stringify(row) }})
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
