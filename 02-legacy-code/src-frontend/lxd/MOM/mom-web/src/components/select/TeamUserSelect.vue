<template>
  <el-dialog v-model="visible" title="人员添加-弹窗" width="85%" top="5vh" :before-close="cancel" style="overflow-x: auto;">
    <!-- 功能按钮 -->
    <el-row :gutter="30" style="padding-bottom: 10px;">
      <el-col :span="24">
        <el-form :model="formData" inline style="text-align: left">
          <el-form-item label="班组" label-width="100px">
            <el-select v-model="formData.team" placeholder="请选择" filterable style="width: 100%;"
              @change="getEmployeeData" value-key="id">
              <el-option v-for="item in teamOpt" :label="item.momteamname" :value="item"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="姓名" label-width="100px">
            <el-input v-model="formData.name" placeholder="姓名"
              @keyup.enter.native="getEmployeeData(formData.team)"></el-input>
          </el-form-item>
        </el-form>
      </el-col>
    </el-row>
    <el-divider style="margin-top: 0;"></el-divider>
    <el-row :gutter="30" style="height: 60vh;min-height: 400px;">
      <el-col :span="11" style="height: 100%;">
        <!-- 表格 -->
        <el-table :data="tableData" border size="large" :header-cell-style="tableHeaderColor" v-loading="loading"
          :row-class-name="disableClass" height="100%" element-loading-text="加载中..." @selection-change="leftCheck"
          ref="LTABLE" @row-click="selectRowL">
          <el-table-column type="selection" :selectable="selectable"></el-table-column>
          <el-table-column type="index" label="序号" width="64" align="center"></el-table-column>

          <el-table-column label="班组" property="sysOrgName" align="center" show-overflow-tooltip></el-table-column>
          <el-table-column label="姓名" property="name" align="center" show-overflow-tooltip></el-table-column>
        </el-table>
      </el-col>
      <el-col :span="2" style="height: 100%;">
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
      <el-col :span="11" style="height: 100%;">
        <el-table :data="multipleSelection" border size="large" :header-cell-style="tableHeaderColor"
          empty-text="请从左边添加协助人员" height="100%" @selection-change="rightCheck" ref="RTABLE" @row-click="selectRowR">
          <el-table-column type="selection"></el-table-column>
          <el-table-column type="index" label="序号" width="64" align="center"></el-table-column>
          <el-table-column label="班组" property="sysOrgName" align="center" show-overflow-tooltip></el-table-column>
          <el-table-column label="姓名" property="name" align="center" show-overflow-tooltip></el-table-column>
        </el-table>
      </el-col>
    </el-row>


    <!-- 底部按钮 -->

    <template #footer>
      <el-row justify="space-around" class="btn-group">
        <el-button style="margin-left: auto;" @click="visible = false">取消</el-button>
        <el-button type="primary" @click="submit">确认</el-button>
      </el-row>
    </template>

  </el-dialog>
</template>

<script lang="ts" setup>
/* ✨ 仅查询系统用户组织，该组件暂已弃用 */
import { ref, reactive, onMounted, } from "vue";
import { $get, $post } from "@/utils/request";
import { ElMessageBox, } from "element-plus";
import { deepClone } from "@/utils/tool";
import cache from "@/utils/cache";

/* 特殊属性 */
const emit = defineEmits<{
  (event: 'submit', val: any): void,
}>();

const props = defineProps({
  cache: { type: Boolean, default: false },
})

const LTABLE = ref();
const RTABLE = ref();

const tableHeaderColor = {
  'backgroundColor': '#F4F4F4',
  "color": "rgba(0, 0, 0, .75)",
  "font-weight": "600",
  'font-size': '14px'
}

/* ✨ 变量声明 */
// 筛选表单
let formData = reactive({
  team: {},
  teamId: "", //班组
  teamName: "",//班组名称
  name: '',
})
// 弹窗显示
let visible = ref(false);

let tableData = ref<any[]>([]);//人员列表
let multipleSelection = ref<any[]>([]);//选择结果
let ids = ref<{ [x: string]: any }>({});//选中id
let loading = ref(false);

// 班组下拉
let teamOpt = ref<any[]>([]);

// 左侧选中
let selectionsL = ref<any[]>([]);
let selectionsR = ref<any[]>([]);



/* ✨ 功能函数 */

// 根据班组查人,无参数时默认查本班组
async function getEmployeeData(team?: any) {
  if (!team) {
    $get("/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getUsers/1/999", false).then((res) => {
      if (res.data && res.data[0]) {
        formData.team = {
          id: res.data[0]["teamid"],
          momteamname: res.data[0]["momteamname"],
        }
      }
      tableData.value = res.data.map((item: any) => {
        return {
          id: item.id,
          name: item.momusername,
          sysOrgName: item.momteamname,
          sysOrgId: item.teamid,
        }
      });

    });
  } else {
    formData.team = team;
    formData.teamId = team.id;
    formData.teamName = team.momteamname;
    let res = await $post("/api/dgmompt/dgmomgl/v1.0/holeComponents/reportingHoleComponents/getEmployeeData",
      { id: formData.teamId });
    if (res.data) {
      tableData.value = res.data.filter((item: any) => {
        if (typeof item.employeename === 'string' && formData.name !== '') {
          return item.employeename.includes(formData.name);
        }
        return true;
      }).map((item: any) => {
        return {
          id: item.employeeid,
          name: item.employeename,
          sysOrgName: team.momteamname,
        }
      });
    }
  }
}
// 查询上次报工使用的协助人员
function getUserDataLog() {
  $post("/api/dgmompt/dgmomgl/v1.0/commonInterface/commonInterfaceService/queryCollaborator",{momLoginPersonId:cache.session.get("userId")}).then((res) => {
    if(res.result&&res.result.length>0){
      const idArr = res.result[0]["momcollaboratorid"].split(",");
      const nameArr = res.result[0]["momcollaborator"].split(",");
      const teamArr = res.result[0]["momteamgroupids"].split(",");
      const teamNameArr = res.result[0]["momteamgroupnames"].split(",");
      multipleSelection.value = idArr.map((item:any,index:number) => {
        return {
          id: item,
          name: nameArr[index],
          sysOrgId: teamArr[index],
          sysOrgName: teamNameArr[index],
        }
      });
      console.log(multipleSelection.value)
      ids.value = multipleSelection.value.reduce((prev, curr) => {
        prev[curr.id] = true;
        return prev;
      }, {});
      emit('submit', deepClone(multipleSelection.value));
    }
  })
}
//班组下拉列表
function getTeamOpt() {
  $get("/api/dgmompt/dgmomgl/v1.0/holeComponents/reportingHoleComponents/getTeamNameData", false).then((res) => {
    teamOpt.value = res.data;
  })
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
  // formData.team = {};
  // formData.teamId = '';
  // formData.teamName = '';
  selectionsL.value = [];
  selectionsR.value = [];
  // tableData.value = [];
  loading.value = false;
}
// 弹窗确认
function submit() {
  const query = {
    momLoginPersonId:cache.session.get("userId"),
    momCollaborator:multipleSelection.value.map((item:any) => item.name).join(","),
    momCollaboratorId:multipleSelection.value.map((item:any) => item.id).join(","),
    momTeamGroupIds:multipleSelection.value.map((item:any) => item.sysOrgId).join(","),
    momTeamGroupNames:multipleSelection.value.map((item:any) => item.sysOrgName).join(","),
  }
  // 保存协助人员
  $post("/api/dgmompt/dgmomgl/v1.0/commonInterface/commonInterfaceService/updateCollaborator",query).then((res) => {})
  emit('submit', deepClone(multipleSelection.value));
  if (!props.cache) {
    reset();
  }
  visible.value = false;
}
/* ✨ 默认执行函数 */


// 打开
function open() {
  visible.value = true;
}

// 复选禁用
function selectable(row: { id: string }) {
  return !ids.value[row.id]
}
// 禁用后样式
type rowType = { row: { id: string } }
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
onMounted(() => {
  getEmployeeData();
  getTeamOpt();
  getUserDataLog();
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