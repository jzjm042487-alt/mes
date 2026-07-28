<template>
  <el-dialog v-model="visible" title="部件筛选（双击选择）" width="60%" draggable :append-to-body="true" top="5vh">
    <!-- 顶部筛选 -->
    <div style="margin-bottom: 15px;">
      <el-form inline >
        <el-form-item label="日期范围">
          <el-date-picker
            v-model="searchForm.planTimes"
            type="daterange"
            range-separator="至"
            start-placeholder="开始时间"
            end-placeholder="结束时间"
            value-format="YYYY-MM-DD"
            @change="handleSearch"
            :shortcuts="shortcuts"
            style="width: 380px;">
          </el-date-picker>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
        </el-form-item>
      </el-form>
    </div>
    <!-- 表格 -->
    <div style="height: 450px;overflow-y: auto;" v-loading="tableLoading">
      <el-table 
        :data="tableData" 
        border 
        stripe 
        :height="450"
        size="small"
        highlight-current-row
        header-row-class-name="header-row"
        @row-dblclick="handleDblClick">
        <el-table-column fixed :index="1" label="序号" width="56" type="index" align="center" />
        <el-table-column label="工号" prop="momjobnumber" align="center"></el-table-column>
        <el-table-column label="部件图号" prop="mompartsdrawingnumber" align="center"></el-table-column>
        <el-table-column label="区域" prop="workcenter" align="center"></el-table-column>
      </el-table>
    </div>
    <!-- 分页 -->
    <el-pagination
      background 
      layout="total,sizes, prev, pager, next"
      v-model:page-size="isPagination.pageSize" 
      :page-sizes="isPagination.pageSizeOptions" 
      v-model:current-page="isPagination.pageNumber"
      :total="isPagination.total"
      @size-change="handleSizeChange"
      @current-change="handlePageChange"
      style="margin-top: 10px;">
    </el-pagination>
  </el-dialog>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from "vue";
import { $post } from "@/utils/request";
import { parseTime, shortcuts } from "@/utils/tool";

/* 事件 */
const emit = defineEmits<{
  (event: 'select', row: any): void
}>();

/* 变量 */
let visible = ref(false);
let tableLoading = ref(false);
let tableData = ref<any[]>([]);

// 搜索表单
let searchForm = reactive<any>({
  planTimes: [],
});

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
});

/* 方法 */

// 打开弹窗
function open() {
  visible.value = true;
  isPagination.value.pageNumber = 1;
  loadData();
}

// 关闭弹窗
function close() {
  visible.value = false;
}

// 查询
function handleSearch() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 加载数据
function loadData() {
  tableLoading.value = true;
  /*
    "pageSize": 0,
    "currentPage": 0,
    "status": "string",
    "planTimes": [
        "string"
    ],
    "momJobNumber": "string",
    "momPartsDrawingNumber": "string",
    "momComponentDrawingNo": "string",
    "sectionDistance": 0,
    "tubeLength": 0,
    "smallScreenForm": "string",
    "taskStatus": "string"  
  */
 let query = {
    pageSize: isPagination.value.pageSize,
    currentPage: isPagination.value.pageNumber,
    planTimes: searchForm.planTimes?.length === 2 
      ? [parseTime(searchForm.planTimes[0],'{y}-{m}-{d}'), parseTime(searchForm.planTimes[1],'{y}-{m}-{d}')]
      : [],
  };
  $post('/api/dgmompt/dgmomgl/v1.0/automaticWeldingPaoNew/getDataByDto', query, false).then((res) => {
    tableData.value = res.data;
    isPagination.value.total = res.total;
    tableLoading.value = false;
  });
}

// 页码变化
function handlePageChange() {
  loadData();
}

// 每页条数变化
function handleSizeChange() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 双击选中
function handleDblClick(row: any) {
  emit('select', {
    momjobnumber: row.momjobnumber,
    mompartsdrawingnumber: row.mompartsdrawingnumber,
    workcenter: row.workcenter,
    _fullRow: row  // 传递完整行数据
  });
  close();
}

onMounted(() => {
  // 初始化本月日期范围
  const now = new Date();
  const firstDay = new Date(now.getFullYear(), now.getMonth(), 1);
  searchForm.planTimes = [
    parseTime(firstDay, '{y}-{m}-{d} 00:00:00'),
    parseTime(now, '{y}-{m}-{d} {h}:{i}:{s}')
  ];
})
/* 暴露方法 */
defineExpose({
  open,
  close
});
</script>

<style scoped>
</style>
