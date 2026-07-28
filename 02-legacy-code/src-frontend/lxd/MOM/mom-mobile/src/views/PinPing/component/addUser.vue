<template>
  <el-drawer direction="btt" size="80%" title="报工" :close-on-click-modal="false" v-model="modalShow"
    :before-close="cancel" modal-class="small-modal">
    <div v-loading="loading" element-loading-text="加载中...">
      <!-- 屏 -->
      <el-checkbox-group v-model="checkData" style="margin-bottom: 10px;">
        <el-row :gutter="10" class="fx-c-s">
          <div v-for="(item) in checkList" :key="item.key" style="padding: 0 7px;">
            <el-checkbox :label="item.value">
              <template #default>
                <span class="ping-item" :class="{ 'red-item': item.status }"> {{ item.label }} </span>
              </template>
            </el-checkbox>
          </div>
        </el-row>
      </el-checkbox-group>
      <!-- 功能按钮 -->
      <el-row justify="end" class="btn-tool">
        <el-button type="primary" size="small" @click="addRow">新 增</el-button>
      </el-row>
      <!-- 选中的人员 -->
      <el-table :data="multipleSelection" border size="large" :header-cell-style="tableHeaderColor" empty-text="请添加协助人员">
        <el-table-column label="班组" property="sysOrg" align="center">
          <template #default="{ row }">
            <el-select v-model="row.sysOrg" placeholder="班组" value-key="id" @change="clearUser(row)">
              <el-option v-for="item in classOpt" :label="item.momteamname" :value="item"></el-option>
            </el-select>
          </template>
        </el-table-column>
        <el-table-column label="协助人员" property="sysUser" align="center">
          <template #default="{ row }">
            <el-select v-model="row.sysUser" placeholder="人员" value-key="id" @change="setUser(row)">
              <el-option v-for="item in userOptCache[row.sysOrg.id]" :label="item.employeename" :value="item"></el-option>
            </el-select>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" min-width="55">
          <template #default="{ row , $index}"><el-button type="danger" size="small"
              @click="removeUser(row,$index)">移除</el-button></template>
        </el-table-column>
      </el-table>
      <el-divider>便捷添加人员</el-divider>
      <!-- 查询人员表格 -->
      <el-table :data="tableData" @row-click="selectRow" border size="large" :header-cell-style="tableHeaderColor"
        :row-class-name="tableRowClassName">
        <template #empty><el-button type="primary" link @click="loadSelfData">点击加载当前班组<br />以快速添加人员<el-icon>
              <Refresh />
            </el-icon></el-button></template>
        <el-table-column label="班组" property="momteamname" align="center"></el-table-column>
        <el-table-column label="姓名" property="name" align="center"></el-table-column>
        <el-table-column label="操作" align="center" >
          <template #default="{ row }"><el-button type="primary" size="small" @click="addUser(row)"
              :disabled="ids[row.id]">添加</el-button></template>
        </el-table-column>
      </el-table>
      <!-- 分页 -->
      <el-pagination small background layout="total, prev, pager, next ,slot" :pager-count="5"
        v-model:page-size="isPagination.pageSize" :hide-on-single-page="hidePagination" v-model:current-page="pageNum"
        :total="isPagination.total">
      </el-pagination>
    </div>

    <!-- 底部按钮 -->
    <template #footer>
      <el-row justify="space-around" class="btn-group" style="width: 100%;">
        <el-button type="primary" style="width: 75%;" @click="submit" round class="btn-evenly" :loading="btnLoading">
          确 认
        </el-button>
      </el-row>
    </template>

  </el-drawer>
</template>
<script lang="ts" setup>
import { computed, reactive, ref, watch } from "vue";
import { $get, $post } from '@/utils/request';
import { ElMessage, ElMessageBox } from "element-plus";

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
    if (isPagination.pageNum == val) {
      return;
    }
    isPagination.pageNum = val;
    if (userName.value) {
      loadData();
    } else {
      loadSelfData();
    }
  }
})
/* 变量声明 */

// 弹窗
let modalShow = ref(false);
let btnLoading = ref(false);
// 选择屏
let checkList = ref<{ label: string, key: any, value: any, status: boolean }[]>([]);
let checkData = ref<any[]>([]);
//人员
let userName = ref('');//搜索
let tableData = ref<any[]>([]);
let multipleSelection = ref<any[]>([]);//多选选中行
let ids = ref<{ [x: string]: any }>({});//选中id
let selectID = ref('');//点击行的id
let loading = ref(false);
let classOpt = ref<any[]>([]);//班组下拉选项
const userOptCache:{[id:string]:any[]} = {}; // 人员下拉缓存
let defaultTeam = ref<any>({});//默认班组

const tableHeaderColor = {
  'backgroundColor': '#F4F4F4',
  "color": "rgba(0, 0, 0, .75)",
  "font-weight": "600",
  'font-size': '0.14rem'
}

// 打开后初始化
async function init(row: any) {
  loading.value = true;
  Promise.all([
    $get("/api/dgmompt/dgmomgl/v1.0/holeComponents/reportingHoleComponents/getTeamNameData"),
    $post('/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getSubLargeScreenTaskDetailsData', row),
  ]).then((res: any) => {
    if (res[0].status == 200) {
      classOpt.value = res[0].data;
    }
    if (res[1].status == 200) {
      checkList.value = res[1].data.map((item: any, i: number) => {
        let value = { index: i };
        Object.assign(value, item);
        return {
          key: item.id,
          value,
          label: item.smallscreentype,
          status: item.smallscreentype.indexOf("+") !== -1,
        }
      })
    }
    loading.value = false;
  })

  modalShow.value = true;
}
// 加载数据
async function loadData() {
  let query = {
    "pageIndex": pageNum.value, "pageSize": isPagination.pageSize, "withPermission": true, "withAllOrg": true, "withAllGroup": true, "notGetCurrentUser": true, "notGetInit": true, "authOp": "UserManage", "showOrgAllPath": true, "queryMode": "0003",
    "orgId": "", "codeOrName": userName.value
  };
  let queryStr = JSON.stringify(query);
  queryStr = encodeURI(queryStr);
  let res = await $get('/api/runtime/sys/v1.0/users' + '?param=' + queryStr, false);
  if (res.data) {
    tableData.value = res.data;
    isPagination.total = res.totalCount;
  }
}
//加载当前班组
async function loadSelfData() {
  userName.value = "";
  loading.value = true;
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getUsers/${isPagination.pageNum}/${isPagination.pageSize}`, false);
  if( !res.data ){
    ElMessage.error('人员查询出错，返回' + res.data)
  }else if (res.data) {
    defaultTeam.value = {
      id: res.data[0]["teamid"],
      momteamname: res.data[0]["momteamname"],
    }
    tableData.value = res.data.map((item: any) => {
      return {
        id: item.id,
        name: item.momusername,
        momteamname: item.momteamname,
        teamid: item.teamid,
      }
    });
    isPagination.total = res.totality;
  } 
  loading.value = false;
}
// 根据班组查人
async function getEmployeeData(row: any) {
  if (row.sysOrg.id) {
    let res = await $post("/api/dgmompt/dgmomgl/v1.0/holeComponents/reportingHoleComponents/getEmployeeData",
      { id: row.sysOrg.id }, false);
    if (res.data) {
      res.data.forEach((v:any)=>{v.id=v.employeeid})
      userOptCache[row.sysOrg.id] = res.data;
    }
  }else{
    userOptCache[row.sysOrg.id] = [];
  }
}
//选择班组
function clearUser(row: any) {
  row.sysOrgId = row.sysOrg.momteamname,
    row.sysOrgName = row.sysOrg.id,
    row.id = "";
  row.name = "";
  row.sysUser = {};
  getEmployeeData(row);
}
// 选择用户
function setUser(row: any) {
  row.id = row.sysUser.id;
  row.name = row.sysUser.employeename;
  ids.value = {};
  multipleSelection.value.forEach((item) => {
    if (item.id !== '') {
      if (ids.value[item.id]) {
        ElMessage.warning("人员重复，请重新选择")
        row.id = "";
        row.name = "";
        row.sysUser = {};
        return;
      }
      ids.value[item.id] = true;
    }
  });
}
//添加行
function addRow() {
  multipleSelection.value.push({
    sysOrg: {
      id: defaultTeam.value.id,
      momteamname: defaultTeam.value.momteamname,
    },
    sysOrgId: defaultTeam.value.id,
    sysOrgName: defaultTeam.value.momteamname,
    sysUser: {},
    id: "",
    name: "",
  })
}
//关闭
function cancel() {
  checkData.value = [];
  multipleSelection.value = [];
  tableData.value = [];
  isPagination.total = 0;
  isPagination.pageNum = 1;
  ids.value = {};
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
function submit() {
  if (checkData.value.length <= 1 && checkList.value.length !== 1) {
    ElMessage.warning('请选择至少两条屏数据!')
    return;
  }
  checkData.value = checkData.value.sort((a: any, b: any) => a.index - b.index);
  let index = checkData.value[0].index;//首个选择的序号
  let flag = true;
  if (checkList.value.length === 1) {
    flag = false;
  } else {
    checkData.value.map((item: any) => {
      switch (item.index - index) {
        case 0:
          flag = true;//起始值
          break;
        case 1:
          index++;
          flag = false;//有相邻值
          break;
        default:
          if (flag) { return; }
          index = item.index;//不相邻时
          flag = true;
          break;
      }
    });
  }
  if (flag) { ElMessage.warning('请选择相邻的屏拼接'); return; };
  // 校验完成，提交表单
  const emitForm = async function () {
    btnLoading.value = true;
    checkData.value.forEach((v: any) => {
      v.collaborator = multipleSelection.value.map((v: any) => v.id)
    });
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/reportingSubLargeScreenForWork',
      { automaticWeldings: checkData.value, });
    btnLoading.value = false;
    if (res.status == 200) {
      ElMessage.success('报工成功');
      cancel();
      emit('close');
      emit('refresh');
    }
  }
  if (multipleSelection.value.length === 0) {
    ElMessageBox.confirm('尚未选择协助人员，是否继续？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      emitForm();
    })
  } else {
    emitForm();
  }

}
// 添加用户
function addUser(row: any) {
  if (ids.value[row.id]) { return; }
  getEmployeeData({ sysOrg: { id: row.teamid } })
  let info = {
    sysOrg: { momteamname: row.momteamname, id: row.teamid },
    sysOrgId: row.teamid,
    sysOrgName: row.momteamname,
    sysUser: { id: row.id, employeename: row.name },
    id: row.id,
    name: row.name,
  }
  multipleSelection.value.push(info);
  ids.value[row.id] = true;
}
//删除用户
function removeUser(row: any,i:number) {
  ids.value[row.id] = false;
  multipleSelection.value.splice(i,1);
}
watch(props, () => {
  if (props.show) {
    init(props.query);
  } else {
    modalShow.value = false;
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