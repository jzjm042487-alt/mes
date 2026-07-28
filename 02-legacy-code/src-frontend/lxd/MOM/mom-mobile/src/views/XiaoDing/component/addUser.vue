<template>
  <el-drawer direction="btt" size="80%" title="报工" :close-on-click-modal="false" v-model="modalShow"
    :before-close="cancel" modal-class="small-modal">
    <slot></slot>
    <!-- 功能按钮 -->
    <el-row justify="end" class="btn-tool">
      <el-button type="primary" size="small" @click="autoSet">自动分配</el-button>
      <el-button type="primary" size="small" @click="addRow">新 增</el-button>
    </el-row>
    <!-- 选中的人员 -->
    <div class="el-table" style="border:  var(--el-table-border);">
      <div class="el-table__header-wrapper">
        <el-row>
          <el-col :span="6" class="v-cell">
            <th class="is-center is-leaf el-table__cell">
              <div class="cell">班组</div>
            </th>
          </el-col>
          <el-col :span="5" class="v-cell">
            <th class="is-center is-leaf el-table__cell">
              <div class="cell">姓名</div>
            </th>
          </el-col>
          <el-col :span="5" class="v-cell">
            <th class="is-center is-leaf el-table__cell">
              <div class="cell">数量</div>
            </th>
          </el-col>
          <el-col :span="8" class="v-cell">
            <th class="is-center is-leaf el-table__cell">
              <div class="cell">进度占比%</div>
            </th>
          </el-col>
        </el-row>
      </div>
      <div class="el-table__body-wrapper">
        <van-swipe-cell v-for="(row,i) in multipleSelection" :key="i">
          <el-row>
            <el-col :span="6" class="v-cell">
              <tr class="is-center is-leaf el-table__cell">
                <div class="cell">
                  <el-select v-model="row.sysOrg" value-key="id" @change="clearUser(row)" placeholder="班组"
                    class="noticon">
                    <el-option v-for="item in classOpt" :label="item.momteamname" :value="item"></el-option>
                  </el-select>
                </div>
              </tr>
            </el-col>
            <el-col :span="5" class="v-cell">
              <tr class="is-center is-leaf el-table__cell">
                <div class="cell">
                  <el-select v-model="row.sysUser" placeholder="人员" value-key="id" @change="setUser(row)" class="noticon"
                    :loading="selectLoad">
                    <el-option v-for="item in userOptCache[row.sysOrg.id]" :label="item.employeename" :value="item"></el-option>
                  </el-select>
                </div>
              </tr>
            </el-col>
            <el-col :span="5" class="v-cell">
              <tr class="is-center is-leaf el-table__cell">
                <div class="cell num-cell">
                  <!-- <el-input v-model="row.momNumber" type="number" @change="setCompProportion(row)" readonly ></el-input> -->
                  {{ row.momNumber }}
                </div>
              </tr>
            </el-col>
            <el-col :span="8" class="v-cell">
              <tr class="is-center is-leaf el-table__cell">
                <div class="cell"><van-stepper v-model="row.compProportion" min="0" :max="reportRatio" input-width="0.4rem"
                    @plus="setMomNumber(row)" @minus="setMomNumber(row)" @blur="setMomNumber(row)"/></div>
              </tr>
            </el-col>
          </el-row>
          <template #right>
            <van-button square type="danger" text="删除" @click="removeUser(row,i)" style="height: 100%;" />
          </template>
        </van-swipe-cell>
        <div class="el-table__empty-block" v-show="emptyShow">
          暂无数据
        </div>
      </div>
    </div>
    <el-divider>便捷添加人员</el-divider>
    <!-- 查询人员表格 -->
    <el-table :data="tableData" @row-click="selectRow" border size="large" :header-cell-style="tableHeaderColor"
      :row-class-name="tableRowClassName" v-loading="loading" element-loading-text="加载中...">
      <!-- <template #empty><el-button type="primary" link @click="loadSelfData">点击加载当前班组<br />以快速添加人员<el-icon>
            <Refresh />
          </el-icon></el-button></template> -->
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
import { useUserStore } from "@/stores/user";

const userStore = useUserStore();

const props = defineProps({
  show: { type: Boolean, required: true },
  row: { type: Object, required: true }
})
const emit = defineEmits<{
  (event: 'close'): void,
  (event: 'refresh'): void,
  (event: 'submit', val: any[], cb: Function): void,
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

let emptyShow = computed(() => {
  return multipleSelection.value.length === 0
})

/* ✨ 变量声明 */

// 弹窗
let modalShow = ref(false);

//人员
let userName = ref('');//搜索
let tableData = ref<any[]>([]);
let multipleSelection = ref<any[]>([]);//多选选中行
let ids = ref<{ [x: string]: any }>({});//选中id
let selectID = ref('');//点击行的id
let classOpt = ref<any[]>([]);//班组下拉选项
const userOptCache:{[id:string]:any[]} = {}; // 人员下拉缓存
let loading = ref(false);
let selectLoad = ref(false);
let defaultTeam = ref<{ id: string, momteamname: string }>({ id: '', momteamname: '' });//默认班组
let reportRatio = ref(0);//报工百分比

const tableHeaderColor = {
  'backgroundColor': '#F4F4F4',
  "color": "rgba(0, 0, 0, .75)",
  "font-weight": "600",
  'font-size': '0.14rem'
}

// 设置进度
function setCompProportion(row: any) {
  row.compProportion = Math.round(10000 * row.momNumber / props.row.qty) / 100;
}
// 设置数量
function setMomNumber(row: any) {
  setTimeout(() => {
    row.momNumber = Math.floor(row.compProportion / 100 * props.row.qty)
  }, 0);
}
// 自动分配
function autoSet() {
  const len = multipleSelection.value.length;
  if (len === 0) {
    return;
  }
  const remainder = props.row.momtotalnumber % len;
  const num = Math.floor(props.row.momtotalnumber / len);
  multipleSelection.value.forEach((item: any, i: number) => {
    if (i === 0) {
      item.momNumber = num + remainder;
    } else {
      item.momNumber = num;
    }
    setCompProportion(item);
  })
}

// 打开后初始化
function init() {
  reportRatio.value = props.row.reportRatio || 0;
  // 加载当前班组及当前班组的下拉选项
  loadSelfData().then(() => {
    $get("/api/dgmompt/dgmomgl/v1.0/holeComponents/reportingHoleComponents/getTeamNameData").then((res: any) => {
      if (res.status == 200) {
        classOpt.value = res.data;
      }
      addUser({
        id: userStore.userInfo.id,
        name: userStore.userInfo.name,
        teamid: defaultTeam.value.id,
        momteamname: defaultTeam.value.momteamname,
      });
      modalShow.value = true;
    })
  })
}
//加载当前班组
async function loadSelfData() {
  userName.value = "";
  loading.value = true;
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getUsers/${isPagination.pageNum}/${isPagination.pageSize}`, false);
  if (!res.data) {
    ElMessage.error('人员查询出错，返回' + res.data)
  } else if (res.data.length === 0) {
    ElMessage.warning('人员查询返回空数组[]')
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
  return res
}
// 根据班组查人
async function getEmployeeData(row: any) {
  selectLoad.value = true;
  if (row.sysOrg.id) {
    return $post("/api/dgmompt/dgmomgl/v1.0/holeComponents/reportingHoleComponents/getEmployeeData",
      { id: row.sysOrg.id },{},{ headers:{Repeat:false}} ).then(res=>{
        if (res.data) {
          res.data.forEach((v:any)=>{v.id=v.employeeid})
          userOptCache[row.sysOrg.id] = res.data;
        }
        selectLoad.value = false;
      });
  }else{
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
    teamId: defaultTeam.value.id,
    sysOrgName: defaultTeam.value.momteamname,
    sysUser: {},
    userId: "",
    name: "",
    momNumber: "",
    compProportion: "",
  })
}
//选择班组
function clearUser(row: any) {
  row.teamId = row.sysOrg.id,
    row.sysOrgName = row.sysOrg.momteamname,
    row.userId = "";
  row.name = "";
  row.sysUser = {};
  getEmployeeData(row);
}
// 选择用户
function setUser(row: any) {
  row.userId = row.sysUser.id;
  row.name = row.sysUser.employeename;
  ids.value = {};
  multipleSelection.value.forEach((item) => {
    if (item.userId !== '') {
      if (ids.value[item.userId]) {
        ElMessage.warning("人员重复，请重新选择")
        row.userId = "";
        row.name = "";
        row.sysUser = {};
        return;
      }
      ids.value[item.userId] = true;
    }
  });
}
//关闭
function cancel() {
  multipleSelection.value = [];
  ids.value = {};
  tableData.value = [];
  isPagination.total = 0;
  isPagination.pageNum = 1;
  emit('close');
}

//行点击
function selectRow(row: any) {
  selectID.value = row.userId;
}
//点击行高亮样式
function tableRowClassName(e: { row: any; }) {
  const { row } = e
  if (row.userId === selectID.value) {
    return 'select-bg';
  }
  return '';
}
// 提交
async function submit() {
  if (multipleSelection.value.length === 0) {
    ElMessage.warning('请填写报工详情');
    return;
  }
  let str = '';
  multipleSelection.value.map((item, index, arr) => {
    if (item.teamId === "" || item.userId === "") {
      str += `第${index + 1}行未选择人员;`
    } else if (item.momNumber < 1) {
      str += `第${index + 1}行未填写报工数量;`
    }
  })
  if (str !== '') {
    ElMessage.warning(str);
    return;
  }
  let qty = 0, comp = 0;
  multipleSelection.value.forEach((item) => {
    qty += item.momNumber;
    comp += item.compProportion;
  })
  if (qty > props.row.momtotalnumber) {
    ElMessage.warning(`报工总数量超出( ${props.row.momtotalnumber} )`);
    return;
  } else if (qty < props.row.momtotalnumber) {
    ElMessageBox.confirm(`当前报工数量( ${qty} )不足${reportRatio.value}%，是否将缺少的数量平均分配给人员？`, '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      const len = multipleSelection.value.length;
      const remainder = (props.row.momtotalnumber - qty) % len;
      const num = Math.floor((props.row.momtotalnumber - qty) / len);
      multipleSelection.value.forEach((item: any, i: number) => {
        if (i === 0) {
          item.momNumber += num + remainder;
        } else {
          item.momNumber += num;
        }
      })
      emit('submit', multipleSelection.value, (f: boolean = true) => {
        if (f) {
          cancel();
        }
      });
    }).catch(()=>{})
  } else {
    emit('submit', multipleSelection.value, (f: boolean = true) => {
      if (f) {
        cancel();
      }
    });
  }


}
// 添加用户
function addUser(row: any) {
  if (ids.value[row.id]) { return; }
  getEmployeeData({ sysOrg: { id: row.teamid } }).then(() => {
    let info = {
      sysOrg: { momteamname: row.momteamname, id: row.teamid },
      teamId: row.teamid,
      sysOrgName: row.momteamname,
      sysUser: { id: row.id, employeename: row.name },
      userId: row.id,
      name: row.name,
      momNumber: "",
      compProportion: "",
    }
    multipleSelection.value.push(info);
    ids.value[row.id] = true;

    console.log('=>',info);
    console.log('=>',classOpt,userOptCache);
  
    autoSet();
  })
}
//删除用户
function removeUser(row: any,i:number) {
  ids.value[row.userId] = false;
  multipleSelection.value.splice(i,1);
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

.v-cell {
  border: var(--el-table-border);
  border-left: none;
}

.v-cell>th.el-table__cell {
  display: block;
  background-color: #F4F4F4;
  color: rgba(0, 0, 0, .75);
  font-weight: 600;
  font-size: 14px;
}

.v-cell>tr.el-table__cell {
  display: block;
  font-weight: 400;
  font-size: 14px;
}

.v-cell>tr.el-table__cell>.cell {
  padding: 0 4px;
}

.num-cell {
  height: 100%;
  line-height: 30px;
}
</style>