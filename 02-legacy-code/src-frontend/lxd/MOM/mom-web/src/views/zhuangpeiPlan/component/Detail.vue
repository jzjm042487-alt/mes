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
        <template #status_slot="{ row }">
          <el-tag type="" v-if="row.reportStatus == '1'" effect="dark">已报工</el-tag>
          <el-tag type="success" v-else-if="row.reportStatus == '2'" effect="dark">已完工</el-tag>
          <el-tag type="warning" v-else-if="row.reportStatus == '3'" effect="dark">已暂停</el-tag>
          <el-tag type="info" v-else effect="dark">未报工</el-tag>
        </template>

      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">关 闭</el-button>
      </div>
    </template>

  </el-dialog>
</template>
<script lang='ts' setup>
import { reactive, ref } from 'vue';
import VTable from "@/components/table/index.vue";
import { $post } from '@/utils/request';

/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
const headData = reactive({
  bid: '',
});
// 头部
let formData = reactive({
  momcompletetime: new Date(),
  processName: '',
})
// 表格
const Columns = [
  {
    label: "状态",
    prop: "reportStatus",
    slot: "status_slot",
  }, {
    label: "工序序号",
    prop: "processSerialNumber",
  }, {
    label: "工序编码",
    prop: "processNo",
  }, {
    label: "工序名称",
    prop: "processName",
    width: 165,
  }, {
    label: "工序内容",
    prop: "processContent",
    width: 165,
  }, {
    label: "单件工时(分)",
    prop: "singleManHour",
    width: 100,
  }, {
    label: "计划数量",
    prop: "momPlanQuantity",
    width: 100,
  }, {
    label: "完成数量",
    prop: "momPlanQty",
    width: 100,
  }, {
    label: "作业组",
    prop: "momTeamName",
  }, {
    label: "最近报工日期",
    prop: "momPlanTime",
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

/* ✨ 3.事件函数 */

// 加载数据
function loadData() {
  $post('/api/dgmompt/dgmomgl/v1.0/assemblyPlanService106/getAssemblyPlanDetailData', {
    id: headData.bid,
  })
    .then((res) => {
      tableData.value = res.data;
      visible.value = true;
      isPagination.value.total = res.totality || 0;
    })
}

/* ✨ 4.功能按钮函数 */

/* ✨ 5.默认执行函数 */


// 初始化
function init(row: any) {
  Object.assign(headData, row);
  loadData();
}
// 关闭
function reset() {
  tableData.value = [];
  formData.momcompletetime = new Date();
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