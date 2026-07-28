<template>
  <el-drawer direction="btt" size="80%" title="人员选择" :close-on-click-modal="false" v-model="modalShow"
    :before-close="cancel" modal-class="small-modal">
    <slot></slot>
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
        <template #default="{ row, $index }"><el-button type="danger" size="small"
            @click="removeUser(row, $index)">移除</el-button></template>
      </el-table-column>
    </el-table>
    <el-divider>便捷添加人员</el-divider>
    <!-- 查询人员表格 -->
    <el-table :data="tableData" @row-click="selectRow" border size="large" :header-cell-style="tableHeaderColor"
      :row-class-name="tableRowClassName" v-loading="loading" element-loading-text="加载中...">
      <template #empty><el-button type="primary" link @click="loadSelfData">点击加载当前班组<br />以快速添加人员<el-icon>
            <Refresh />
          </el-icon></el-button></template>
      <el-table-column label="班组" property="momteamname" align="center"></el-table-column>
      <el-table-column label="姓名" property="name" align="center"></el-table-column>
      <el-table-column label="操作" align="center">
        <template #default="{ row }"><el-button type="primary" size="small" @click="addUser(row)"
            :disabled="ids[row.id]">添加</el-button></template>
      </el-table-column>
    </el-table>
    <!-- 分页 -->
    <el-pagination small background layout="total, prev, pager, next ,slot" :pager-count="5"
      v-model:page-size="isPagination.pageSize" :hide-on-single-page="hidePagination" v-model:current-page="pageNum"
      :total="isPagination.total">
    </el-pagination>

    <!-- 底部按钮 -->
    <template #footer>
      <el-row justify="space-around" class="btn-group" style="width: 100%;">
        <el-button type="primary" style="width: 75%;" @click="submit" round class="btn-evenly">
          确 认
        </el-button>
      </el-row>
    </template>
  </el-drawer>
</template>
<script lang="ts" setup>
/*
  ✨ 说明：这是一个人员选择器；
  默认不分页，使用前端缓存。如进行了分页请在showData中直接 return props.Data
*/
import { computed, reactive, ref, watch } from "vue";
import { $get, $post } from '@/utils/request';
import { ElMessage, ElMessageBox } from "element-plus";

const props = defineProps({
  show: { type: Boolean, required: true },
})
const emit = defineEmits<{
  (event: 'close'): void,
  (event: 'refresh'): void,
  (event: 'submit', val: {
    id: string,//用户id
    name: string,
    sysOrgId: string, //组织id
    sysOrgName: string,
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
    loadSelfData();
  }
})
/* 变量声明 */

// 弹窗
let modalShow = ref(false);

//人员
let userName = ref('');//搜索
let tableData = ref<any[]>([]);
let multipleSelection = ref<any[]>([]);//多选选中行
let ids = ref<{ [x: string]: any }>({});//选中id
let selectID = ref('');//点击行的id
let loading = ref(false);
let classOpt = ref<any[]>([]);//班组下拉选项
const userOptCache: { [id: string]: any[] } = {}; // 人员下拉缓存
let defaultTeam = ref<any>({});//默认班组

const tableHeaderColor = {
  'backgroundColor': '#F4F4F4',
  "color": "rgba(0, 0, 0, .75)",
  "font-weight": "600",
  'font-size': '0.14rem'
}


// 打开后初始化
async function init() {
  Promise.all([
    $get("/api/dgmompt/dgmomgl/v1.0/holeComponents/reportingHoleComponents/getTeamNameData"),
  ]).then((res: any) => {
    if (res[0].status == 200) {
      classOpt.value = res[0].data;
    }
  })
  modalShow.value = true;
}
//加载当前班组
async function loadSelfData() {
  userName.value = "";
  loading.value = true;
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getUsers/${isPagination.pageNum}/${isPagination.pageSize}`, false);
  if (!res.data) {
    ElMessage.error('人员查询出错，返回' + res.data)
  } else if (res.data.length === 0) {
    ElMessage.warning('当前登录账号未绑定班组')
  } else if (res.data) {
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
  } else {
    userOptCache[row.sysOrg.id] = [];
  }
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
//选择班组
function clearUser(row: any) {
  row.sysOrgId = row.sysOrg.id;
  row.sysOrgName = row.sysOrg.momteamname;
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
//关闭
function cancel() {
  multipleSelection.value = [];
  ids.value = {};
  // tableData.value = [];
  // isPagination.total = 0;
  // isPagination.pageNum = 1;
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
  if (multipleSelection.value.length === 0) {
    await ElMessageBox.confirm('尚未选择协助人员，是否继续？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      emit('submit', multipleSelection.value, (f: boolean = true) => {
        if (f) {
          cancel();
          emit('close');
          emit('refresh');
        }
      });
    }).catch((err) => {
    })
  } else {
    emit('submit', multipleSelection.value, (f: boolean = true) => {
      if (f) {
        cancel();
        emit('close');
        emit('refresh');
      }
    });
  }
}
// 添加用户
async function addUser(row: any) {
  if (ids.value[row.id]) { return; }
  await getEmployeeData({ sysOrg: { id: row.teamid } });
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
function removeUser(row: any, i: number) {
  ids.value[row.id] = false;
  multipleSelection.value.splice(i, 1);
}
watch(props, () => {
  if (props.show) {
    init();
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