<template>
  <el-dialog v-model="visible" title="详情" :append-to-body="false" width="90%" top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" :isPagination="isPagination" @handlePageNumber="loadData">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #star_date="{ row }">
          <el-date-picker v-model="row.momcompletetime" placeholder="日期" style="width: 150px;"></el-date-picker>
        </template>

        <template #act_slot="{ row }">
          <el-button style="color: #fff;" :color="__primary" @click="getParams(row)" size="small">查看请求参数</el-button>
        </template>

      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">关 闭</el-button>
      </div>
    </template>

    <el-dialog v-model="jsonVisible" title="参数详情" center width="70%">
      <div style="height: 50vh;overflow: auto;">
        <JsonViewer :value="jsonData" :expand-depth=5 copyable   sort></JsonViewer>
      </div>
    </el-dialog>
  </el-dialog>
</template>
<script lang='ts' setup>
import { reactive, ref } from 'vue';
import { getTheme, parseTime, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VTable from "@/components/table/index.vue";
import { $post } from '@/utils/request';
import JsonViewer from 'vue-json-viewer';

/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
let jsonVisible = ref(false);
const parentId = ref('');
// 头部
let headData = reactive({
  momcompletetime: new Date(),
})
// 表格
const Columns = [/* 字段 */
  {
    label: "下发日期",
    prop: "momproschedultime",
    format: (...data: any[]) => { if (typeof data[2] === 'string') { return data[2].substring(0, 10) } }
  }, {
    label: "下发人",
    prop: "momproschedulper",
  }, {
    label: "下发时间",
    prop: "momproschedultime",
    format: (...data: any[]) => { if (typeof data[2] === 'string') { return parseTime(data[2]) } }
  }, {
    label: "操作",
    prop: "-",
    slot: "act_slot",
    width: 120
  },
]
// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 10,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})
//数据
let tableData = ref<any[]>([]);

let jsonData = ref<any>({})

/* ✨ 3.事件函数 */

// 加载数据
function loadData() {
  $post(`/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/findPartPlanProductionSchedulingJL103/${isPagination.value.pageSize}/${isPagination.value.pageNumber}`, {
    momby1: parentId.value,
  })
    .then((res) => {
      tableData.value = res.data;
      visible.value = true;
      isPagination.value.total = res.totality || 0;
    })
}

/* ✨ 4.功能按钮函数 */

// 请求参数
function getParams(row: any) {
  $post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/findPartSchedulingParamterAndResult', { id: row.id, paramtype: 1 }).then((res) => {
    jsonData.value = res.data;
    jsonVisible.value = true;
  })
}

/* ✨ 5.默认执行函数 */


// 初始化
function init(row: { pid: string }) {
  parentId.value = row.pid;
  loadData();
}
// 关闭
function reset() {
  tableData.value = [];
  headData.momcompletetime = new Date();
  visible.value = false;
}

defineExpose({
  init,
})
</script>
<style scoped>
.table-box {
  height: 400px;
}
</style>