<template>
  <el-dialog v-model="visible" title="人员添加-弹窗" width="90%" top="4vh" :before-close="cancel" style="overflow-x: auto;">
    <!-- 功能按钮 -->
    <el-row :gutter="30" style="padding-bottom: 10px;">
      <el-col :span="24">
        <VForm :field-conf="fieldConf" :form-data="formData" @submit="submitForm" :line="true">
          <template #org_slot>
            <el-select v-model="formData.orgId" placeholder="请搜索选择" filterable remote :remote-method="getOrgOpt"
              style="width: 100%;">
              <el-option v-for="item in orgOpt" :label="item.name" :value="item.id"></el-option>
            </el-select>
          </template>
        </VForm>
      </el-col>
    </el-row>
    <el-divider style="margin-top: 0;"></el-divider>
    <el-row :gutter="30">
      <el-col :span="11">
        <!-- 表格 -->
        <el-table :data="tableData" border size="large" :header-cell-style="tableHeaderColor" v-loading="loading"
          :row-class-name="disableClass" height="400" element-loading-text="加载中..." @selection-change="leftCheck"
          ref="LTABLE" @row-click="selectRowL">
          <el-table-column type="selection" :selectable="selectable"></el-table-column>
          <el-table-column label="组织" property="sysOrgName" align="center"></el-table-column>
          <el-table-column label="账号" property="code" align="center"></el-table-column>
          <el-table-column label="姓名" property="name" align="center"></el-table-column>
        </el-table>
      </el-col>
      <el-col :span="2">
        <div class="fx-col fx-c-c" style="height: 100%;">
          <el-button type="primary" size="small" @click="addUser">添加<el-icon>
              <ArrowRightBold />
            </el-icon></el-button>
          <div style="margin-top: 1rem;">
            <el-button type="danger" size="small" @click="removeUser">
              <el-icon>
                <ArrowLeftBold />
              </el-icon>移除
            </el-button>
          </div>
        </div>
      </el-col>
      <el-col :span="11">
        <el-table :data="multipleSelection" border size="large" :header-cell-style="tableHeaderColor"
          empty-text="请从左边添加协助人员" height="400" @selection-change="rightCheck" ref="RTABLE" @row-click="selectRowR">
          <el-table-column type="selection"></el-table-column>
          <el-table-column label="组织" property="sysOrgName" align="center"></el-table-column>
          <el-table-column label="账号" property="code" align="center"></el-table-column>
          <el-table-column label="姓名" property="name" align="center"></el-table-column>
        </el-table>
      </el-col>
    </el-row>

    <!-- 分页 -->
    <el-row :gutter="30">
      <el-col :span="11">
        <el-pagination small background layout="total,sizes, prev, pager, next ,slot" :pager-count="5"
          v-model:page-size="pageSize" v-model:current-page="pageNum" :total="isPagination.total">
        </el-pagination>
      </el-col>
    </el-row>


    <!-- 底部按钮 -->

    <template #footer>
      <el-row justify="space-around" class="btn-group">
        <el-button style="margin-left: auto;" @click="cancel">取消</el-button>
        <el-button type="primary" @click="submit">确认</el-button>
      </el-row>
    </template>

  </el-dialog>
</template>

<script lang="ts" setup>
/* ✨ 仅查询系统用户组织，该组件暂已弃用 */
import { ref, computed, reactive, } from "vue";
import { $get } from "@/utils/request";
import { ElMessageBox, } from "element-plus";
import VForm from "@/components/form/index.vue";

/* 特殊属性 */
const emit = defineEmits<{
  (event: 'submit', val: any): void,
}>();

const props = defineProps({
  cache: { type: Boolean, default: false },
})

const LTABLE = ref();
const RTABLE = ref();
// 页数
let pageNum = computed({
  get() {
    return isPagination.pageNum;
  },
  set(val: number) {
    isPagination.pageNum = val;
    loadData();
  }
})
// 页大小
let pageSize = computed({
  get() {
    return isPagination.pageSize;
  },
  set(val: number) {
    isPagination.pageNum = 1;
    isPagination.pageSize = val;
    loadData();
  }
})
// 筛选表单字段
const fieldConf = [{
  prop: "orgId",
  label: "组织",
  slot: "org_slot",
}, {
  prop: "userName",
  label: "姓名/账号",
},]

const tableHeaderColor = {
  'backgroundColor': '#F4F4F4',
  "color": "rgba(0, 0, 0, .75)",
  "font-weight": "600",
  'font-size': '14px'
}

/* ✨ 变量声明 */
// 筛选表单
let formData = reactive({
  orgId: "", //组织
  userName: "",//姓名
})
// 弹窗显示
let visible = ref(false);
let tableData = ref<any[]>([]);//人员列表
let multipleSelection = ref<any[]>([]);//选择结果
let ids = ref<{ [x: string]: any }>({});//选中id
let loading = ref(false);
// 组织下拉
let orgOpt = ref<any[]>([]);
// 左侧选中
let selectionsL = ref<any[]>([]);
let selectionsR = ref<any[]>([]);

// 分页器
let isPagination = reactive({
  pageNum: 1,
  total: 0,
  pageSize: 10,
})


/* ✨ 功能函数 */

// 加载数据
async function loadData() {
  let query = {
    "pageIndex": pageNum.value, "pageSize": isPagination.pageSize, "withPermission": true, "withAllOrg": true, "withAllGroup": true, "notGetCurrentUser": true, "notGetInit": true, "authOp": "UserManage", "showOrgAllPath": true, "queryMode": "0003",
    "orgId": formData.orgId, "codeOrName": formData.userName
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
// 添加其他班组的用户
function addUser() {
  selectionsL.value.forEach(row => {
    if (ids.value[row.id]) { return; }
    multipleSelection.value.push(row);
    ids.value[row.id] = true;
  });
  LTABLE.value.clearSelection();
}
// 移除
function removeUser() {
  selectionsR.value.forEach(row => {
    const ID = row.id;
    multipleSelection.value = multipleSelection.value.filter((item: any) => {
      if (item.id === ID) {
        delete ids.value[row.id]
        return false;
      }
      return true;
    })
  });
  RTABLE.value.clearSelection();
}
// 关闭
function cancel() {
  ElMessageBox.confirm('内容尚未保存，确认关闭？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then((res) => {
    if (!props.cache) {
      reset();
    }
    visible.value = false;
  }).catch(() => { })
}
// 重置
function reset() {
  multipleSelection.value = [];
  ids.value = {};
  formData.userName = '';
  formData.orgId = '';
  selectionsL.value = [];
  selectionsR.value = [];
  tableData.value = [];
  isPagination.total = 0;
  isPagination.pageNum = 1;
  loading.value = false;
}
// 弹窗确认
function submit() {
  emit('submit', multipleSelection.value);
  if (!props.cache) {
    reset();
  }
  visible.value = false;
}
/* ✨ 默认执行函数 */


// 组织搜索
async function getOrgOpt(val: string) {
  if (val == "") { return; }
  let query = { "withPermission": true, "authOp": "UserManage", "isSearchTree": true, "codeOrName": val };
  let queryStr = JSON.stringify(query);
  queryStr = encodeURIComponent(queryStr);
  let res = await $get('/api/runtime/sys/v1.0/sysOrgs' + '?param=' + queryStr, false);
  orgOpt.value = res;
}
// 筛选
function submitForm() {
  isPagination.pageNum = 1;
  loadData();
}
// 打开
function open() {
  loadData();
  visible.value = true;
}

// 复选禁用
function selectable(row: { id: string }) {
  return !ids.value[row.id]
}
// 禁用后样式
type rowType = { row:{id:string} }
function disableClass(row: rowType) {
  if (ids.value[row.row.id]) {
    return 'grey'
  }
}
// 复选事件
function leftCheck(data: any[]) {
  selectionsL.value = data;
}
function rightCheck(data: any[]) {
  selectionsR.value = data;
}
// 点击行选中
function selectRowL(row: any) {
  if (!ids.value[row.id]) {
    LTABLE.value.toggleRowSelection(row);
  }
}
// 点击行选中
function selectRowR(row: any) {
  RTABLE.value.toggleRowSelection(row);
}
/* setup函数 */
defineExpose({
  open,
  reset,
})
</script>

<style scoped>
.btn-group {
  padding-top: 20px;
}

.btn-tool {
  padding-bottom: 10px;
}
</style>