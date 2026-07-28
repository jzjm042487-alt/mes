<template>
  <el-drawer direction="btt" size="80%" title="人员选择" :close-on-click-modal="false" v-model="modalShow"
    :before-close="cancel" modal-class="small-modal">
    <slot></slot>
    <!-- 功能按钮 -->
    <el-row justify="end" class="btn-tool">
      <el-button type="primary" size="small" @click="addRow">新 增</el-button>
    </el-row>
    <!-- 选中的人员 -->
    <el-table :data="selectionsData" border size="large" :header-cell-style="tableHeaderColor" empty-text="请添加协助人员">
      <el-table-column label="班组/小组" property="team" align="center">
        <template #default="{ row }">
          <el-select v-model="row.team" placeholder="班组/小组" value-key="id" @change="clearUser(row)">
            <el-option v-for="item in teamOpt" :label="item.name" :value="item"></el-option>
          </el-select>
        </template>
      </el-table-column>
      <el-table-column label="协助人员" property="user" align="center">
        <template #default="{ row }">
          <el-select v-model="row.user" placeholder="人员" value-key="id" @change="setUser(row)" :loading="selectLoad">
            <el-option v-for="item in userOptCache[row.team.id]" :label="item.name" :value="item"></el-option>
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
    <el-table :data="tableData" border size="large" :header-cell-style="tableHeaderColor">
      <el-table-column :label="title" property="teamName" align="center"></el-table-column>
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
import { computed, reactive, ref } from "vue";
import { $get, $post } from '@/utils/request';
import { ElMessage, ElMessageBox } from "element-plus";
import { getTeamList } from "@/api/index.ts";
import { deepClone } from "@/utils/tool";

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
    loadSelfData();
  }
})
/* 变量声明 */

// 弹窗
let modalShow = ref(false);

interface Row {
  user: { id: string, name: string },
  team: { id: string, name: string },
  id: string,
  name: string,
  teamName: string,
}
interface Team {
  id: string,
  name: string,
}
//人员
const selectLoad = ref(false);
let initStatus: boolean = false;// 是否已初始化
let tableData = ref<Row[]>([]);// 快捷选择数据
let selectionsData = ref<Row[]>([]);//选中数据
let ids = ref<{ [x: string]: any }>({});//选中id(控制禁用状态)
let teamOpt = ref<Team[]>([]);//班组下拉选项
const userOptCache: { [id: string]: Row[] } = {}; // 人员下拉缓存
let defaultTeam = { id: "", name: "" };//默认班组
let title = ref("班组");

const tableHeaderColor = {
  'backgroundColor': '#F4F4F4',
  "color": "rgba(0, 0, 0, .75)",
  "font-weight": "600",
  'font-size': '0.14rem'
}


// 打开后初始化
async function init() {
  modalShow.value = true;
  if (!initStatus) {
    await $get("/api/dgmompt/dgmomgl/v1.0/holeComponents/reportingHoleComponents/getTeamNameData").then((res) => {
      if (res.status == 200) {
        teamOpt.value = res.data.map((item: any) => {
          return {
            id: item.id,
            name: item.momteamname
          }
        });
      }
    })
    loadSelfData();
  }
}
//加载当前班组/小组
function loadSelfData() {
  $get('/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/user/team', {}).then((data) => {
    initStatus = true;
    if (!data || data.length === 0) {
      title.value = "班组";
      // 没有小组，显示本班组
      $get(`/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getUsers/${isPagination.pageNum}/${isPagination.pageSize}`).then((res) => {
        if (res.data && res.data.length) {
          // 默认班组
          defaultTeam = {
            id: res.data[0]["teamid"],
            name: res.data[0]["momteamname"],
          }
          tableData.value = res.data.map((item: any) => {
            return {
              id: item.id,
              name: item.momusername,
              teamName: item.momteamname,
              user: { id: item.id, name: item.momusername },
              team: { id: item.teamid, name: item.momteamname },
            }
          });
          isPagination.total = res.totality;
        }
      })
    } else {
      title.value = "小组";
      // 默认班组
      defaultTeam = { id: data[0]["teamId"], name: data[0]["teamName"], }
      // 显示小组
      teamOpt.value.push({ name: data[0]['teamName'], id: data[0]['teamId'] });
      getTeamList(data[0]['teamId'], isPagination.pageNum, isPagination.pageSize).then((res) => {
        tableData.value = res.returnValue.result.map((item: any) => {
          const row = {
            id: item.momEmployeeId.momEmployeeId,
            name: item.momEmployeeId.momEmployeeId_Name,
            teamName: data[0]['teamName'],
            user: { id: item.momEmployeeId.momEmployeeId, name: item.momEmployeeId.momEmployeeId_Name },
            team: { id: item.parentID, name: data[0]['teamName'] },
          }
          addUser(deepClone(row));
          return row;
        });
        userOptCache[data[0]['teamId']] = tableData.value;
        isPagination.total = res.returnValue.pagination.totalCount || 0;
      });
    }
  });
}
// 根据班组查人
async function getEmployeeData(row: Row) {
  if (row.team.id) {
    selectLoad.value = true;
    let res = await $post("/api/dgmompt/dgmomgl/v1.0/holeComponents/reportingHoleComponents/getEmployeeData",
      { id: row.team.id }, false);
    selectLoad.value = false;
    if (res.data) {
      userOptCache[row.team.id] = res.data.map((item: any) => {
        return {
          id: item.employeeid,
          name: item.employeename,
          teamName: item.momdispatchinggroup,
          user: { id: item.employeeid, name: item.employeename },
          team: { id: item.teanid, name: item.momdispatchinggroup },
        }
      });
    }
  } else {
    userOptCache[row.team.id] = [];
  }
}
//添加行
function addRow() {
  if (selectionsData.value.length >= 1) {
    selectionsData.value.unshift(deepClone(selectionsData.value[0]));
    selectionsData.value[0]["id"] = "";
    selectionsData.value[0]["name"] = "";
    selectionsData.value[0]["user"] = {id:"",name:""};
  } else {
    selectionsData.value.push({
      team: {
        id: defaultTeam.id,
        name: defaultTeam.name,
      },
      user: { id: "", name: "" },
      id: '',
      name: '',
      teamName: '',
    })
  }
}
//选择班组
function clearUser(row: any) {
  row.user = {};
  if (row.team.id !== defaultTeam.id) {
    getEmployeeData(row);
  }
}
// 选择用户
function setUser(row: any) {
  row.id = row.user.id;
  ids.value = {};
  selectionsData.value.forEach((item) => {
    if (item.id !== '') {
      if (ids.value[item.id]) {
        ElMessage.warning("人员重复，请重新选择")
        row.id = "";
        row.name = "";
        row.user = {};
        return;
      }
      ids.value[item.id] = true;
    }
  });
}
//关闭
function cancel() {
  modalShow.value = false;
}

// 确认
async function submit() {
  const main = function () {
    emit('submit',
      selectionsData.value.filter(v=>v.id!== '').map((item: Row) => {
        return {
          id: item.user.id,//用户id
          name: item.user.name,
          teamId: item.team.name, //组织id
          teamName: item.team.name,
        }
      })
      , (f: boolean = true) => {
        if (f) {
          cancel();
          emit('refresh');
        }
      });
  }
  if (selectionsData.value.length === 0) {
    await ElMessageBox.confirm('尚未选择协助人员，是否继续？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      main();
    }).catch((err) => {
    })
  } else {
    main();
  }
}
// 添加用户
async function addUser(row: Row) {
  let thisTeam = userOptCache[row.team.id];
  if (thisTeam) {
    if (typeof ids.value[row.id] !== "boolean") {
      thisTeam.push(row);
    }
  } else {
    userOptCache[row.team.id] = [row];
  }
  selectionsData.value.push(deepClone(row));
  ids.value[row.id] = true;
}
//删除用户
function removeUser(row: any, i: number) {
  ids.value[row.id] = false;
  console.log('1=>', selectionsData.value);
  selectionsData.value.splice(i, 1);
  console.log('2=>', selectionsData.value);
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