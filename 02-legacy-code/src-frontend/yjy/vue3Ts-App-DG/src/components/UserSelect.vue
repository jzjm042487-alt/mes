<template>
  <el-drawer direction="btt" size="80%" title="跑屏报工" :close-on-click-modal="false" v-model="modalShow"
    :before-close="cancel" modal-class="small-modal">

      <el-table :data="multipleSelection" border size="large" :header-cell-style="tableHeaderColor" empty-text="请从下方添加协助人员">
        <el-table-column label="班组" property="sysOrgName" align="center"></el-table-column>
        <el-table-column label="协助人员" property="name" align="center"></el-table-column>
        <el-table-column label="操作" align="center" width="90">
          <template #default="{ row }"><el-button type="primary" size="small"
              @click="removeUser(row)">移除</el-button></template>
        </el-table-column>
      </el-table>
      <!-- 功能按钮 -->
      <el-row justify="space-around" class="btn-tool">
        <el-input v-model="userName" placeholder="请输入姓名" @keyup.enter="loadData">
          <template #append><el-icon @click="loadData" style="color:#409eff ;">
              <Search />
            </el-icon></template>
        </el-input>
      </el-row>
      <!-- 表格 -->
      <el-table :data="tableData" @row-click="selectRow" border size="large"
        :header-cell-style="tableHeaderColor" :row-class-name="tableRowClassName" v-loading="loading"
        element-loading-text="加载中...">
        <template #empty><el-button type="primary" link @click="loadData(OrgId)">点击加载当前班组<el-icon>
              <Refresh />
            </el-icon></el-button></template>
        <el-table-column label="班组" property="sysOrgName" align="center"></el-table-column>
        <el-table-column label="姓名" property="name" align="center"></el-table-column>
        <el-table-column label="操作" align="center" width="90">
          <template #default="{ row }"><el-button type="primary" size="small"
              @click="addUser(row)" :disabled="ids[row.id]">添加</el-button></template>
        </el-table-column>
      </el-table>
      <!-- 分页 -->
      <el-pagination small background layout="total, prev, pager, next ,slot" :pager-count="5"
        v-model:page-size="isPagination.pageSize" :hide-on-single-page="hidePagination" v-model:current-page="pageNum"
        :total="isPagination.total" class="mt-4">
      </el-pagination>

    <!-- 底部按钮 -->
    <template #footer>
      <el-row justify="space-around" class="btn-group">
        <el-button type="primary" style="min-width: 35%;" @click="submit">确认</el-button>
      </el-row>
    </template>
  </el-drawer>
</template>
<script lang="ts" setup>
import { ref, computed, reactive, } from "vue";
import cache from "@/utils/cache";
import { $get } from "@/utils/request";

/* 特殊属性 */
const props = defineProps({
  show: { type: Boolean, required: true },
})
const emit = defineEmits<{
  (event: 'close'): void,
  (event: 'refresh'): void,
  (event: 'submit', val: any): void,
}>();
// 弹窗显示
let modalShow = computed({
  get: () => {
    return props.show;
  },
  set: () => {
    cancel();
  }
});
//分页器显示
let hidePagination = computed(() => {
  return isPagination.total <= isPagination.pageSize;
});
// 页数
let pageNum = computed({
  get() {
    return isPagination.pageNum;
  },
  set(val: number) {
    if (isPagination.pageNum==val) {
      return;
    }
    isPagination.pageNum = val;
    if (userName) {
      loadData();
    }else{
      loadData(OrgId.value);
    }
  }
})
/* 变量声明 */
const OrgId = ref<string>(cache.session.get('orgId')+'');
const tableHeaderColor = {
  'backgroundColor': '#F4F4F4',
  "color": "rgba(0, 0, 0, .75)",
  "font-weight": "600",
  'font-size': '14px'
}
let tableData = ref<any[]>([]);//人员列表
let userName = ref('');//搜索
let multipleSelection = ref<any[]>([]);//选中
let ids = ref<{ [x: string]: any }>({});//选中id
let selectID = ref('');//点击行的id
let loading = ref(false);
// 分页器
let isPagination = reactive({
  pageNum: 1,
  total: 0,
  pageSize: 15,
})

/* 事件函数 */

// 加载数据
async function loadData(orgId?:string) {
  if(typeof orgId!=='string'){orgId=''}
  let query = { "pageIndex": pageNum.value, "pageSize": isPagination.pageSize, "withPermission": true, "withAllOrg": true, "withAllGroup": true, "notGetCurrentUser": true, "notGetInit": true, "authOp": "UserManage", "showOrgAllPath": true, "queryMode": "0003", 
  "orgId": orgId , "codeOrName":userName.value };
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
// 确认
function submit() {
  emit('submit', multipleSelection.value);
  emit('close');
  emit('refresh');
}
// 关闭
function cancel() {
  multipleSelection.value = [];
  ids.value={};
  userName.value='';
  tableData.value=[];
  emit('close');
}

/* 功能函数 */
//行点击
function selectRow(row: any) {
  selectID.value = row.id;
}
//点击行高亮样式
function tableRowClassName(e: { row: any; }) {
  const { row } = e
  if (row.id === selectID.value) {
    return 'select-bg';
  }
  return '';
}
// 添加其他班组的用户
function addUser(row: { id: string }) {
  if (ids.value[row.id]) { return; }
  multipleSelection.value.push(row);
  ids.value[row.id] = true;
}
function removeUser(row:any) {
  const ID=row.id;
  multipleSelection.value=multipleSelection.value.filter((item:any)=>{
    if (item.id===ID) {
      delete ids.value[row.id] 
      return false;
    }
    return true;
  })
}
/* setup函数 */
</script>

<style scoped>
.btn-group {
  padding-top: 20px;
}

.btn-tool {
  padding-top: 10px;
  padding-bottom: 10px;
}</style>