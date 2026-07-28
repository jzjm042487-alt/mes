<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
    <!-- 零件图号  报工人筛选 -->
    <div class="search_view">
      <!-- <el-input
            size="default"
            v-model="search.jobnumber"
            placeholder="零件图号"
            @keyup.enter="queryTaskReportRecords"
            style="width: 46%;margin-right: 10px;"
          >
          </el-input> -->
      <el-select
        v-model="search.jobnumber"
        clearable
        placeholder="零件图号"
        style="width: 46%; margin-right: 10px"
        @change="queryTaskReportRecords"
      >
        <el-option
          v-for="item in ComponentNumberList"
          :key="item.id"
          :label="item.componentdrawingnumber"
          :value="item.componentdrawingnumber"
        />
      </el-select>
      <el-input
        size="default"
        v-model="search.momusername"
        placeholder="报工人员"
        @keyup.enter="queryTaskReportRecords"
        style="width: 46%; margin-right: 10px"
      >
      </el-input>
      <!-- <el-select v-model="search.userid"   style="width: 46%;"  @change="queryTaskReportRecords" clearable>
            <el-option
              v-for="item in userList"
              :label="item.momEmployeeID.momEmployeeID_Name"
              :value="item.ids"
              :key="item.ids"
            ></el-option>
          </el-select> -->
    </div>
    <!-- 卡片列表 -->
    <ListCard
      v-show="clickdata.activeName == 9"
      :Data="listData"
      :field-conf="fieldConf"
      :card-class-name="cardClass"
      :column="2"
    >
      <template #default="{ row }">
        <div style="margin-bottom: 10px">
          <el-button size="small" type="primary" @click="fx_click(row, 1)"
            >返修</el-button
          >
          <el-button size="small" type="primary" @click="fxjl_click(row, 1)"
            >返修记录</el-button
          >
          <el-button size="small" type="primary" @click="fx_click(row, 2)"
            >一键撤回</el-button
          >
          <!-- <el-button size="small" type="primary" @click="fxjl_click(row,2)">撤回记录</el-button> -->
          <!-- <el-button size="small" type="primary" @click="fxjl_click(row,2)">撤回记录</el-button> -->
        </div>
      </template>
    </ListCard>
    <ListCard
      v-show="clickdata.activeName == 10"
      :Data="listData"
      :field-conf="fieldConf1"
      :card-class-name="cardClass"
      :column="2"
    >
      <template #default="{ row }">
        <div style="margin-bottom: 10px">
          <el-button size="small" type="primary" @click="djhfx_click(row, 1)"
            >返修</el-button
          >
          <el-button size="small" type="primary" @click="fxjl_click(row, 1)"
            >返修记录</el-button
          >
          <el-button size="small" type="primary" @click="djhfx_click(row, 2)"
            >一键撤回</el-button
          >
          <!--<el-button size="small" type="primary" @click="fxjl_click(row,2)">撤回记录</el-button>-->
        </div>
      </template>
    </ListCard>
    <el-dialog v-model="dialogVisible" :title="dialogtitle" width="80%" center>
      <span>
        <el-table
          :data="tableData"
          @selection-change="handleSelectionChange"
          height="250"
          ref="multipleTableRef"
          style="width: 100%"
        >
          <el-table-column
            :selectable="selectable"
            type="selection"
            width="55"
          />
          <el-table-column
            prop="weldingnumber"
            label="编号"
            v-if="clickdata.activeName == 9"
            width="60"
          />
          <el-table-column
            prop="momcompletedquantno"
            label="数量"
            v-else
            width="60"
          />
          <!--v-if="clickdata.activeName==9&&dialogtitle.indexOf('记录')!==-1"-->
          <el-table-column
            prop="momemployeeid"
            v-if="
              clickdata.activeName == 9 && dialogtitle.indexOf('记录') !== -1
            "
            :label="dialogtitle == '返修记录' ? '返修人' : '撤回人'"
            width="70"
          />
          <el-table-column
            v-if="
              clickdata.activeName == 9 && dialogtitle.indexOf('记录') !== -1
            "
            prop="momcreateeditcreated"
            :label="dialogtitle == '返修记录' ? '返修时间' : '撤回时间'"
            width="100"
          />
        </el-table>
      </span>
      <template #footer>
        <span class="dialog-footer">
          <el-button
            type="primary"
            @click="save_click"
            v-if="dialogtitle == '返修' || dialogtitle == '撤回'"
          >
            确定
          </el-button>
        </span>
      </template>
    </el-dialog>
    <el-dialog v-model="dialogVisible1" :title="dialogtitle" width="80%">
      <div v-if="dialogtitle == '返修'">
        <el-input-number
          style="width: 200px"
          onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
          :min="0"
          :max="editclick.allmax"
          v-model="editclick.momrepairsnumber"
        ></el-input-number>
      </div>
      <div v-else>
        <el-input-number
          disabled="dialogtitle == '撤回'"
          style="width: 200px"
          onkeypress="return (/[\d]/.test(String.fromCharCode(event.keyCode)))"
          :min="0"
          :max="editclick.allmax"
          v-model="editclick.momrepairsnumber"
        ></el-input-number>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button
            type="primary"
            @click="djhsave_click"
            v-if="dialogtitle == '返修' || dialogtitle == '撤回'"
          >
            确认
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ElMessage } from "element-plus";
import {
  ref,
  onMounted,
  getCurrentInstance,
  ComponentInternalInstance,
  reactive,
} from "vue";
// import { useRouter } from "vue-router";
// import ListCard from "@/components/listCard.vue";
import { $post } from "@/utils/request";

const multipleTableRef = ref();
// const router = useRouter();
const multipleSelection = ref<listType[]>([]);
const handleSelectionChange = (val: listType[]) => {
  multipleSelection.value = val;
};

/* 1.特殊属性 */
interface listType {
  [x: string]: any;
}
// 搜索
let search = reactive({
  jobnumber: "",
  momusername: "",
});
let dialogtitle = ref(""); //
let editclick = ref({
  allmax: 0,
  momrepairsnumber: 0,
}); //

/* 2.变量声明 */
let loading = ref(false);
let dialogVisible = ref(false);
let dialogVisible1 = ref(false);
// 搜索
// 卡片列表
let tableData = ref<listType[]>([]);
let ComponentNumberList = ref<listType[]>([]);
let listData = ref<listType[]>([]);
let clickdata: any = ref({});
let fieldConf = [
  {
    label: "零件图号:",
    prop: "componentdrawingnumber",
  },
  {
    label: "工步:",
    prop: "momprocessname",
  },
  {
    label: "报工人:",
    prop: "mompeportingworker",
  },
  {
    label: "报工数:",
    prop: "momcompletedquantno",
  },
  {
    label: "报工时间:",
    prop: "momendtimewg",
  },
  {
    label: "报工编号:",
    prop: "momweldingnumber",
  },
  {
    label: "返修数:",
    prop: "momby1",
  },
];
let fieldConf1 = [
  {
    label: "零件图号:",
    prop: "componentdrawingnumber",
  },
  {
    label: "工步:",
    prop: "momprocessname",
  },
  {
    label: "报工人:",
    prop: "mompeportingworker",
  },
  {
    label: "报工数:",
    prop: "momcompletedquantno",
  },
  {
    label: "报工时间:",
    prop: "momendtimewg",
  },

  {
    label: "焊接长度:",
    prop: "momby2",
  },
  {
    label: "焊接宽度:",
    prop: "momby3",
  },
  {
    label: "焊接厚度:",
    prop: "momby4",
  },
  {
    label: "返修数:",
    prop: "momby1",
  },
];
/* 5.默认执行函数 */
onMounted(() => {
  document.title = "报工详情";
  //获取上一页传过来的值
  const params = JSON.parse(history.state.params);
  clickdata.value = params;
  getusername();
  queryComponentNumber();
  //getuser()
  //get_userlistdata();
});
async function queryComponentNumber() {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/queryComponentNumber",
    {
      ssbjid: clickdata.value.ssbjid,
    }
  );
  ComponentNumberList.value = res.data;
}
// 获取当前用户名称
async function getusername() {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/mom/AssemblyPlan/findLoginPersonInfo",
    {}
  );
  search.momusername = res.data.momusername;
  queryTaskReportRecords();
}

async function fxjl_click(row: any, type: number) {
  let b = await RepairReportRecords(row, type);
  dialogVisible.value = true;
  if (type == 1) {
    dialogtitle.value = "返修记录";
  }
  if (type == 2) {
    dialogtitle.value = "撤回记录";
  }

  tableData.value = b.data.map((item: any) => {
    item.weldingnumber = item.momby1;
    return item;
  });
}
async function djhsave_click() {
  if (
    !editclick.value.momrepairsnumber ||
    editclick.value.momrepairsnumber == 0
  ) {
    return ElMessage({
      message: " 数量必填",
      type: "warning",
    });
  }
  let a = dialogtitle.value == "返修" ? 1 : 2;
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/weldingTaskRepairReport/" + a,
    [editclick.value]
  );
  if (res.code == 200) {
    ElMessage({
      message: res.msg,
      type: "success",
    });
    dialogVisible1.value = false;
    queryTaskReportRecords();
  } else {
    ElMessage({
      message: res.msg,
      type: "warning",
    });
  }
}
async function save_click() {
  if (multipleSelection.value.length == 0) {
    return ElMessage({
      message: " 未选中数据",
      type: "warning",
    });
  }
  let list = multipleSelection.value.map((item) => {
    return {
      ...item,
      momsingleweldingnumber: item.weldingnumber, //有编号的编号
      momrepairsnumber: 1, //有编号的返修数量为1
    };
  });
  let a = dialogtitle.value == "返修" ? 1 : 2;
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/weldingTaskRepairReport/" + a,
    list
  );
  if (res.code == 200) {
    ElMessage({
      message: res.msg,
      type: "success",
    });
    dialogVisible.value = false;
    queryTaskReportRecords();
  } else {
    ElMessage({
      message: res.msg,
      type: "warning",
    });
  }
}
//返修记录
async function RepairReportRecords(row: any, type: Number) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/findRepairReportRecords/" +
      type,
    {
      id: row.id,
    }
  );
  return res;
}
/* 3.事件函数 */
async function hkbhtable(row: any, type: Number) {
  let res = await RepairReportRecords(row, type);
  let weldingnumber = row.momweldingnumber;
  let a = weldingnumber.substring(0, weldingnumber.indexOf("-")); //截取焊口起始编号
  let b = weldingnumber.substring(weldingnumber.indexOf("-") + 1); //截取焊口结束编号
  // let c = Number(b) - Number(a); //相减
  let list: any = [];
  let index = a;
  for (index; index <= b; index++) {
    //相减的就是几条焊口编号数据进行循环
    list.push({ weldingnumber: index, ...row });
  }
  if (res.data.length != 0) {
    res.data.forEach((item: any) => {
      list.forEach((item1: any, index: any) => {
        if (item1.weldingnumber == item.momby1) {
          list.splice(index, 1);
        }
      });
    });
  }
  tableData.value = list;
}
// 查询、加载
async function queryTaskReportRecords() {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/weldingTaskReportRecords",
    {
      id: clickdata.value.id,
      componentdrawingnumber: search.jobnumber,
      mompeportingworker: search.momusername,
    }
  );
  listData.value = res.data;
}
const selectable = (row: any, index: number) => {
  if (dialogtitle.value == "撤回") {
    return false;
  } else {
    return true;
  }
};

/* 4.功能按钮函数 */
// 点击头部返回
// function goBack() {
//     router.back();
// }
function fx_click(row: any, type: number) {
  if (clickdata.value.activeName == 10) {
    return;
  } else {
    tableData.value = [];
    hkbhtable(row, type);
    dialogVisible.value = true;
  }
  if (type == 1) {
    dialogtitle.value = "返修";
    return;
  }
  if (type == 2) {
    dialogtitle.value = "撤回";
    setTimeout(() => {
      tableData.value.forEach((row: any) => {
        multipleTableRef.value.toggleRowSelection(row, true);
      });
    }, 2000);
  }
}
function djhfx_click(row: any, type: number) {
  editclick.value = { ...row };
  dialogVisible1.value = true;
  if (type == 1) {
    editclick.value.allmax =
      Number(row.momcompletedquantno) -
      Number(row.momby1 ? row.momby1 : 0) -
      Number(row.momby5 ? row.momby5 : 0);
    dialogtitle.value = "返修";
    editclick.value.momrepairsnumber = Number(row.momcompletedquantno);
    const { proxy } = getCurrentInstance() as ComponentInternalInstance;
    proxy!.$forceUpdate();
  } else {
    dialogtitle.value = "撤回";
    editclick.value.momrepairsnumber = Number(row.momcompletedquantno);
    const { proxy } = getCurrentInstance() as ComponentInternalInstance;
    proxy!.$forceUpdate();
    editclick.value.allmax =
      Number(row.momcompletedquantno) - Number(row.momby5 ? row.momby5 : 0);
  }
  if (editclick.value.allmax < 0) {
    editclick.value.allmax = 0;
  }
}
function cardClass(item: any) {
  // if (item.productionstatus == 0) {
  //     return 'green'
  // }
  return "";
}
// function handleClose() {
//   dialogVisible.value=false
//       }
</script>

<style scoped>
.search_view {
  width: 100%;
  background-color: #fff;
  padding: 10px 0;
}
.head-box {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 500;
  max-width: 100%;
  white-space: nowrap;
  text-overflow: ellipsis;
  color: #333;
  font-size: 17px;
}

.head-box::after {
  content: "";
}
.item {
  margin: 10px 0;
  width: 50%;
  display: flex;
  justify-content: space-between;
}
.serchbox {
  padding: 5px;
}
.minclass {
  margin: 10px;
}
</style>
