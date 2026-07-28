<template>
  <el-drawer direction="btt" size="80%" title="人员选择" :close-on-click-modal="false" v-model="modalShow"
    :before-close="cancel" modal-class="small-modal">
    <slot></slot>
    <el-input v-model="userFilter" placeholder="搜索">
      <template #append><el-icon @click="loadData" style="color:#409eff ;">
          <Search />
        </el-icon></template>
    </el-input>
    <el-divider>人员列表</el-divider>
    <!-- 查询人员表格 -->
    <el-table :data="tableData" border size="large" :header-cell-style="tableHeaderColor">
      <el-table-column label="组织" property="sysOrgName" align="center"></el-table-column>
      <el-table-column label="姓名" property="name" align="center"></el-table-column>
      <el-table-column label="操作" align="center">
        <template #default="{ row }"><el-button type="primary" size="small" @click="addUser(row)"
            :disabled="ids[row.id]">选择</el-button></template>
      </el-table-column>
    </el-table>
    <!-- 分页 -->
    <el-pagination small background layout="total, prev, pager, next ,slot" :pager-count="5"
      v-model:page-size="isPagination.pageSize" :hide-on-single-page="hidePagination" v-model:current-page="pageNum"
      :total="isPagination.total">
    </el-pagination>

    <!-- 底部按钮 -->
  </el-drawer>
</template>
<script lang="ts" setup>
/*
  ✨ 说明：这是一个人员选择器；
  默认不分页，使用前端缓存。如进行了分页请在showData中直接 return props.Data
*/
import { computed, reactive, ref } from "vue";
import { $get } from '@/utils/request';

const emit = defineEmits<{
  (event: 'refresh'): void,
  (event: 'submit', val: {
    id: string,//用户id
    name: string,
    teamId: string, //组织id
    teamName: string,
  }[],
    cb: Function/* 传入Boolean（默认true）,是否执行数据刷新 */
  ): void,
}>();
//分页器显示
let hidePagination = computed(() => {
  return isPagination.total <= isPagination.pageSize;
});
// 分页器
let isPagination = reactive({
  pageNum: 1,
  total: 0,
  pageSize: 10,
})
// 页数
let pageNum = computed({
  get() {
    return isPagination.pageNum;
  },
  set(val: number) {
    if (isPagination.pageNum == val) {
      return;
    }
    isPagination.pageNum = val;
    loadData();
  }
})
/* 变量声明 */

// 弹窗
const loading = ref(false);
let modalShow = ref(false);

interface Row {
  id: string,
  name: string,
  sysOrgId: string,
  sysOrgName: string,
}
//人员
const userFilter = ref("");
let tableData = ref<Row[]>([]);// 快捷选择数据
let selectionsData = ref<Row[]>([]);//选中数据
let ids = ref<{ [x: string]: any }>({});//选中id(控制禁用状态)

const tableHeaderColor = {
  'backgroundColor': '#F4F4F4',
  "color": "rgba(0, 0, 0, .75)",
  "font-weight": "600",
  'font-size': '0.14rem'
}

async function loadData() {
  let query = {
    "pageIndex": pageNum.value, "pageSize": isPagination.pageSize, "withPermission": true, "withAllOrg": true, "withAllGroup": true, "notGetCurrentUser": true, "notGetInit": true, "authOp": "UserManage", "showOrgAllPath": true, "queryMode": "0003",
    "orgId": "", "codeOrName": userFilter.value
  };
  let queryStr = JSON.stringify(query);
  queryStr = encodeURI(queryStr);
  loading.value = true;
  let res = await $get('/api/runtime/sys/v1.0/users' + '?param=' + queryStr, false);
  if (res.data) {
    tableData.value = res.data;
    isPagination.total = res.totalCount;
    loading.value = false;
  }
}
// 打开后初始化
async function init() {
  modalShow.value = true;
  loadData();
}
//关闭
function cancel() {
  modalShow.value = false;
}

function addUser(row: Row) {
  selectionsData.value = [row];
  submit();
}
// 确认
async function submit() {
  if (selectionsData.value.length !== 0) {
    emit('submit',
      selectionsData.value.filter(v => v.id !== '').map((item: Row) => {
        return {
          id: item.id,//用户id
          name: item.name,
          teamId: item.sysOrgId, //组织id
          teamName: item.sysOrgName,
        }
      })
      , (f: boolean = true) => {
        if (f) {
          cancel();
          emit('refresh');
        }
      });
  }
}

defineExpose({
  init,
  cancel,
})
</script>

<style scoped>
.btn-group {
  padding-top: 20px;
}

.btn-tool {
  padding-top: 10px;
  padding-bottom: 10px;
}

.red-item {
  color: red;
}

.ping-item {
  font-size: 17px;
  display: inline-block;
  padding: 0 6px;
  font-weight: bold;
}
</style>