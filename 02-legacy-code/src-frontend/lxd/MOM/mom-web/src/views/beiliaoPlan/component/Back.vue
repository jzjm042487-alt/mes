<template>
  <el-dialog v-model="visible" width="90%" top="3vh" :show-close="false">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <el-tabs v-model="modelType" class="fx-col" @tab-change="tabChange">
        <el-tab-pane label="详情列表" :name="1">
          <!-- 表头功能栏 -->
          <div class="table-header fx-s-c"></div>
          <!-- 表格主体 -->
          <VTable :columns="Columns1" :table-data="tableData" is-type="default" @selection-change="selectChange"
            ref="TABLE">
          </VTable>
        </el-tab-pane>
        <el-tab-pane label="撤回记录" :name="2">
          <!-- 表头功能栏 -->
          <div class="table-header fx-s-c"></div>
          <!-- 表格主体 -->
          <VTable :columns="Columns2" :table-data="tableData" is-type="default" @selection-change="selectChange"
            ref="TABLE">
            <template #status_slot="{ row }">
              <el-tag type="danger" v-if="row.jkstatus == '0'" effect="dark">失败</el-tag>
              <el-tag type="success" v-else-if="row.jkstatus == '1'" effect="dark">成功</el-tag>
            </template>
          </VTable>
        </el-tab-pane>
      </el-tabs>


    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="back" :disabled="saveAble">撤回选中行</el-button>
      </div>
    </template>

    <!-- 撤回进度弹窗 -->
    <el-dialog title="撤回进度" v-model="stepsVisible" width="80%" :before-close="stepClose">
      <el-steps :active="activeStep" align-center>
        <el-step title="MOM撤回" icon="Box" description="MOM撤回之后会产生撤回记录" :status="statusColorArr[momStepStatus]">
          <template #title>
            <div class="el-step__title is-process">
              MOM撤回({{ statusTextArr[momStepStatus] }})
            </div>
          </template>
        </el-step>
        <el-step title="集控撤回" icon="SetUp" description="撤回失败可以到撤回记录中再次单独撤回集控任务" :status="statusColorArr[jkStepStatus]">
          <template #title>
            <div class="el-step__title is-process">
              集控撤回({{ statusTextArr[jkStepStatus] }})
            </div>
          </template>
        </el-step>
      </el-steps>

      <template #footer>
        <div class="fx-a-c">
          <el-button type="primary" @click="back" size="small" :disabled="momStepStatus === 1">撤 回</el-button>
          <el-button type="primary" @click="backJK" size="small" :disabled="btnAble">撤 回</el-button>
        </div>
      </template>
    </el-dialog>

  </el-dialog>
</template>
<script lang='ts' setup>
import { computed, ref } from 'vue';
import { Theme } from "@/utils/tool";
const { __primary } = Theme;//主题默认色
import VTable from "@/components/table/index.vue";
import { colConf } from "@/components/table/VTable";
import { $post } from '@/utils/request';
import { ElLoading, ElMessageBox, ElNotification } from 'element-plus';

defineEmits<{
  (event: 'submit', data: any[]): void,
}>()

const saveAble = computed(() => {
  return selections.value.length === 0;
})
/* ✨ 2.变量声明 */

const btnAble = computed(() => {
  return momStepStatus.value !== 1 || jkStepStatus.value === 1
}); // 按钮可用性
// 父级ID
let parentId = "";
// 弹窗
let modelType = ref<number | string | undefined>(1); // 弹窗类型  1 撤回列表  2 撤回记录
let visible = ref(false);
// 步骤条
const stepsVisible = ref(false);
const activeStep = ref(0);
const momStepStatus = ref(0); // MOM撤回状态
const jkStepStatus = ref(0); // 集控撤回状态
const statusTextArr = ["待执行", "成功", "失败"];
const statusColorArr = ["process", "success", "error"];

// 表格
const TABLE = ref<any>(); // 表格实例
const Columns1 = ref<colConf[]>([]);/* 字段 */
const Columns2 = ref<colConf[]>([]);/* 字段 */
const selections = ref<any[]>([]); // 选中行
//数据
let tableData = ref<any[]>([]);

/* ✨ 3.事件函数 */

// 加载数据
function loadData() {
  tableData.value = [];
  $post("/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/getSortData", {
    id: parentId,
    status: modelType.value,
  }).then((res) => {
    tableData.value = res.data;
    visible.value = true;
  })
}
// 初始化
function init(row: { id: string }, type: number | string) {
  parentId = row.id;
  modelType.value = type;
  $post("/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/getSortMeterHeader", {
    id: parentId
  })
    .then((res: { data: { lm: string, zd: string }[] }) => {
      res.data.map((item) => {
        let field;
        switch (item.zd) {
          case "momno":
            break;
          case "momspecifications":
            field = {
              prop: item.zd,
              label: item.lm,
              width: 200
            }
            break;
          default:
            field = {
              prop: item.zd,
              label: item.lm
            }
            break;
        }
        if (field) {
          Columns1.value.push(field);
          Columns2.value.push(field);
        }
      })
      Columns2.value.unshift({
        prop: "jkstatus", // 0 失败  1 成功
        slot: "status_slot",
        label: "集控状态",
      })
      Columns2.value.push({
        prop: "userdata",
        label: "操作记录",
        width: 156,
        fixed: "right",
      })
    })
    .then((res) => {
      loadData();
    })
}
/* ✨ 4.功能按钮函数 */
// 撤回
function back() {
  momStepStatus.value = 0;
  jkStepStatus.value = 0;
  stepsVisible.value = true;
  if (modelType.value === 1 && btnAble.value === true) {
  // if (false) {
    const server = ElLoading.service({
      lock: true,
      text: '撤回中...',
    });
    $post('/api/dgmompt/dgmomgl/v1.0/mom/StockPlan/momStockPreparationRevocation103', {
      id: parentId,
      qfids: selections.value.map((item: any) => item.id).join(','),
    }, false).then((res) => {
      server.close();
      ElNotification({
        type: "success",
        message: "撤回成功"
      })
      momStepStatus.value = 1;
      activeStep.value = 1;
    }).catch((err) => { server.close(); momStepStatus.value = 2; })

  } else {
    activeStep.value = 1;
    momStepStatus.value = 1;
    $post('/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/withdrawJK', {
      tasktype: 1,
      taskids: selections.value.filter((item: any) => item.jkstatus === "0").map((item: any) => item.id),
    }, {}, {
    }).then((res) => {
      jkStepStatus.value = 1;
      ElNotification({
        type: "success",
        message: "撤回成功"
      })
    }).catch((err) => { })
  }

}

// 撤回
function backJK() {
  momStepStatus.value = 0;
  jkStepStatus.value = 0;
  stepsVisible.value = true;
    activeStep.value = 1;
    momStepStatus.value = 1;
    $post('/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/withdrawJK', {
      tasktype: 1,
      taskids: selections.value.filter((item: any) => item.jkstatus === "0").map((item: any) => item.id),
    }, {}, {
    }).then((res) => {
      jkStepStatus.value = 1;
      ElNotification({
        type: "success",
        message: "撤回成功"
      })
    }).catch((err) => { })

}

function stepClose() {
  if (jkStepStatus.value !== 1) {
    ElMessageBox.confirm('集控任务尚未撤回，确认关闭吗？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      stepsVisible.value = false;
      activeStep.value = 0;
      loadData();
    }).catch(() => { });
  } else {
    stepsVisible.value = false;
    activeStep.value = 0;
    loadData();
  }
}
//tab切换
function tabChange(val: number) {
  selections.value = [];
  loadData();
}
/* ✨ 5.默认执行函数 */
// 行点击
function selectChange(arr: any[], cb: Function) {
  selections.value = arr
}
// 关闭
function reset() {
  tableData.value = [];
  Columns1.value = [];
  Columns2.value = [];
  visible.value = false;
}

defineExpose({
  init,
})
</script>
<style scoped>
.linkhover:hover {
  cursor: pointer;
}

.sort-anima {
  transform: rotate(180deg);
}

.el-tabs,
.el-tab-pane {
  height: 100%;
  display: flex;
  flex-direction: column;
}
</style>