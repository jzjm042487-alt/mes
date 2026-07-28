<template>
  <el-drawer direction="btt" size="80%" title="报工" :close-on-click-modal="false" v-model="modalShow"
    :before-close="cancel" modal-class="small-modal">
    <!-- 屏 -->
    <el-checkbox-group v-model="checkData" style="margin-bottom: 10px;">
      <el-row :gutter="10" class="fx-c-c">
        <div v-for="(item) in checkList" :key="item.key" style="padding: 0 7px;">
          <el-checkbox :label="item.value">
            <template #default>
              <span class="ping-item" :class="{'red-item':item.status}"> {{ item.label }} </span>
            </template>
          </el-checkbox>
        </div>
      </el-row>
    </el-checkbox-group>
      <!-- 选中的人员 -->
      <el-table :data="multipleSelection" border size="large" :header-cell-style="tableHeaderColor" empty-text="请从下方添加协助人员">
        <el-table-column label="班组" property="sysOrgName" align="center"></el-table-column>
        <el-table-column label="协助人员" property="name" align="center"></el-table-column>
        <el-table-column label="操作" align="center" >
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
      <!-- 查询人员表格 -->
      <el-table :data="tableData" @row-click="selectRow" border size="large"
        :header-cell-style="tableHeaderColor" :row-class-name="tableRowClassName" v-loading="loading"
        element-loading-text="加载中...">
        <template #empty><el-button type="primary" link @click="loadSelfData">点击加载当前班组<el-icon>
              <Refresh />
            </el-icon></el-button></template>
        <el-table-column label="班组" property="sysOrgName" align="center"></el-table-column>
        <el-table-column label="姓名" property="name" align="center"></el-table-column>
        <el-table-column label="操作" align="center" >
          <template #default="{ row }"><el-button type="primary" size="small"
              @click="addUser(row)" :disabled="ids[row.id]">添加</el-button></template>
        </el-table-column>
      </el-table>
      <!-- 分页 -->
      <el-pagination small background layout="total, prev, pager, next ,slot" :pager-count="5"
        v-model:page-size="isPagination.pageSize" :hide-on-single-page="hidePagination" v-model:current-page="pageNum"
        :total="isPagination.total" >
      </el-pagination>

    <!-- 底部按钮 -->
    <template #footer>
      <el-row justify="space-around" class="btn-group">
        <el-button type="primary" style="width: 36%;" @click="submit" round class="btn-evenly">
          <span>确</span><span>认</span>
        </el-button>
      </el-row>
    </template>
  </el-drawer>
</template>
<script lang="ts" setup>
import { computed, reactive, ref, watch } from "vue";
import { $get, $post } from '@/utils/request';
import { ElMessage } from "element-plus";

const props = defineProps({
  show: { type: Boolean, required: true },
  query: { type: Object, required: true }
})
const emit = defineEmits<{
  (event: 'close'): void,
  (event: 'refresh'): void,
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
    if (isPagination.pageNum==val) {
      return;
    }
    isPagination.pageNum = val;
    if (userName.value) {
      loadData();
    }else{
      loadSelfData();
    }
  }
})
/* 变量声明 */

// 弹窗
let modalShow = ref(false);
// 选择屏
let checkList = ref<{ label: string, key: any, value: any ,status:boolean}[]>([]);
let checkData = ref<any[]>([]);
//人员
let userName = ref('');//搜索
let tableData = ref<any[]>([]);
let multipleSelection = ref<any[]>([]);//多选选中行
let ids = ref<{ [x: string]: any }>({});//选中id
let selectID = ref('');//点击行的id
let loading = ref(false);

const tableHeaderColor = {
  'backgroundColor': '#F4F4F4',
  "color": "rgba(0, 0, 0, .75)",
  "font-weight": "600",
  'font-size': '0.14rem'
}

// 打开后初始化
async function init(row: any) {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getSubLargeScreenTaskDetailsData', row);
  if (res.status == 200) {
    checkList.value = res.data.map((item: any,i:number) => {
      let value={index:i};
      Object.assign(value,item);
      return {
        key: item.lid,
        value,
        label:item.smallscreentype,
        status:item.smallscreentype.indexOf("+")!==-1,
      }
    })
  }
  modalShow.value = true;
}
// 加载数据
async function loadData() {
  let query = { "pageIndex": pageNum.value, "pageSize": isPagination.pageSize, "withPermission": true, "withAllOrg": true, "withAllGroup": true, "notGetCurrentUser": true, "notGetInit": true, "authOp": "UserManage", "showOrgAllPath": true, "queryMode": "0003", 
  "orgId": "" , "codeOrName":userName.value };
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
//加载当前班组
async function loadSelfData() {
  userName.value="";
  loading.value = true;
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getUsers/${isPagination.pageNum}/${isPagination.pageSize}` , false);
  if (res.data) {
    tableData.value = res.data.map((item:any)=>{
      return {
        id:item.id,
        name:item.momusername,
        sysOrgName:item.momteamname,
      }
    });
    isPagination.total = res.totality;
    loading.value = false;
  }
}
//关闭
function cancel() {
  checkData.value = [];
  multipleSelection.value = [];
  tableData.value = [];
  isPagination.total=0;
  isPagination.pageNum=1;
  emit('close');
}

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
// 确认
async function submit() {
  if (checkData.value.length <= 1) {
    ElMessage.warning('请选择至少两条屏数据!')
    return;
  }
  checkData.value=checkData.value.sort((a: any, b: any) => a.index-b.index);
  let index=checkData.value[0].index;//首个选择的序号
  let flag=true;
  checkData.value.map((item:any)=>{
    switch (item.index-index) {
      case 0:
        flag = true;//起始值
        break;
      case 1:
        index++;
        flag = false;//有相邻值
        break;
      default:
        if (flag) {return;}
        index = item.index;//不相邻时
        flag = true;
        break;
    }
  });
  if(flag){ElMessage.warning('请选择相邻的屏拼接');return;};

  let res = await $post('/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/reportingSubLargeScreenForWork',
    { automaticWeldings: checkData.value, collaborator:multipleSelection.value.map((v:any)=>v.id) })
  if (res.status == 200) {
    ElMessage.success('报工成功');
    emit('close');
    emit('refresh');
  }
}
// 添加用户
function addUser(row: { id: string }) {
  if (ids.value[row.id]) { return; }
  multipleSelection.value.push(row);
  ids.value[row.id] = true;
}
//删除用户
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
watch(props, () => {
  if (props.show) {
    init(props.query);
  }else{
    modalShow.value=false;
  }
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
.red-item{
  color: red;
}
.ping-item{
  font-size: 17px;
  display: inline-block;
  padding: 0 6px;
  font-weight: bold;
}
</style>