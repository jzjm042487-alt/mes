<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <el-input v-model="formData.jobNumber" @keyup.enter="confirmClick" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.pDrawingNumber" @keyup.enter="confirmClick"
                placeholder="部件图号"></el-input>
            </el-col>
          </el-row>

          <el-row :gutter="5" align="middle" class="aside-search">
            <el-col :span="24">
              <el-input v-model="formData.weldTypeName" @keyup.enter="confirmClick" placeholder="焊缝类型">
                <template #append><el-icon @click="loadData" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" @click-card="cardClick">
          </ListCard>
        </div>
      </div>
    </main>


    <!-- 弹窗等 -->
  </div>
</template>

<script setup lang="ts">
import { ref, onActivated } from "vue";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import { reactive } from "vue";
import router from "@/router";
import { filterParmsFormat } from "@/utils/tool";

/* ✨ 默认执行函数 */
onActivated(() => { loadData() });

// =========== 1.头部搜索 ===========

// 搜索
function confirmClick() {
  isPagination.currentPage = 1;
  loadData();
}
// 表单值
let formData = reactive<Record<any, string>>({
  pDrawingNumber: "", //部件图号
  jobNumber: "", //工号
  weldTypeName: "", //工号
})



// =========== 2.主体列表 ===========

// 分页器
const isPagination = reactive({
  currentPage: 1,
  pageSize: 999,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})


interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([]);
// 卡片字段
let fieldConf = [{
  label: "工号:",
  prop: "jobNumber",
}, {
  label: "部件图号:",
  prop: "pDrawingNumber",
}, {
  label: "探伤节点:",
  prop: "flawNode",
}, {
  label: "探伤方式:",
  prop: "flawType",
}, {
  label: "焊缝类型:",
  prop: "weldTypeName",
}, {
  label: "抽检比例:",
  prop: "samplingProportion",
}, {
  label: "探伤工序:",
  prop: "flawProcessCode",
}, {
  label: "检验标准:",
  prop: "qcStandardName",
}, {
  label: "已检比例:",
  prop: "finishSliceBitsNum",
},]

/* ✨ 函数 */

// 查询
async function loadData() {
  const data = [{ filed: "qcTaskType", value: "7", compare: 0 },]; 
  for (const key in formData) {
    if (Object.prototype.hasOwnProperty.call(formData, key)) {
      if(formData[key]!==""){
        data.push({ filed: key, value: formData[key], compare: 6 });
      }
    }
  }
  const query = filterParmsFormat(data);
  $post('/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter', query).then((res) => {
    listData.value = res.returnValue.result;
  })
}

// 查看详情
async function cardClick(row: any) {
  router.push({ name: 'TanShangTask', state: { params: JSON.stringify(row) } });
}


</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}

.select-mask {
  width: 70%;
}

.icon-mask {
  width: 70%;
}
</style>