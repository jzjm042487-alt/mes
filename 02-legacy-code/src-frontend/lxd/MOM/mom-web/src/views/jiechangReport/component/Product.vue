<template>
  <el-dialog v-model="visible" width="85%" title="在制品信息" top="3vh" :before-close="handleClose">
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>数据列表</h4>
        </div>
        <div class="fx fx-group">
        </div>
      </div>
      <VTable is-type="" :columns="(Columns as any)" :table-data="tableData" @selection-change="slectChange"
        style="padding: 0;" >
        <!-- 操作 -->
         <template #action_slot="{ row }">
          <el-button type="primary" size="small" @click="backPlan(row)" :disabled="row.isdetective === '已探伤'">撤回</el-button>
         </template>
      </VTable>
    </div>
    <!-- 底部按钮 -->
    <template #footer>
      <div class="fx-e-c">
        <el-button @click="handleClose">关 闭</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang='ts' setup>
import { ref, reactive } from 'vue';
import VTable from "@/components/table/index.vue";
import { $post } from '@/utils/request';
import { ElMessage } from 'element-plus';


const headData = reactive<{ [key: string]: any }>({});
let visible = ref(false);
const tableData = ref<any[]>([]);
const selections = ref<any[]>([]);

// 表格字段配置
const Columns = [
  {
    label: "工号",
    prop: "momjobnumber",
  }, {
    label: "部件号",
    prop: "momcomponentdrawingno"
  }, {
    label: "零件图号",
    prop: "mompartdrawingnumber"
  }, {
    label: "元件图号",
    prop: "momnonumber"
  }, {
    label: "头码",
    prop: "momtubecoiltopcode",
  }, {
    label: "尾码",
    prop: "momtubecoiltailcode",
  }, {
    label: "焊口数",
    prop: "hks",
  }, {
    label: "产线",
    prop: "momlinename",
  }, {
    label: "探伤状态",
    prop: "isdetective",
  }, {
    label: "创建时间",
    prop: "momcreateeditcreatedon",
  }, {
    label: "操作",
    prop: "id",
    width: 100,
    align: 'center',
    fixed: 'right',
    slot: 'action_slot',
  }
]

/* ✨ 功能函数 */
// 初始化
function init(row: any) {
  Object.assign(headData, row);
  loadData();
}
// 加载数据
function loadData() {
  $post(`/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/findZzpInfo/${headData.jid}`, {
  }).then((res) => {
    tableData.value = res.data;
    tableData.value.forEach((item: any, i: number) => { 
      item.able = !(headData.momfactoryshortname.includes('102') && headData.momissued === '1')
     })
    visible.value = true;
  })
}

// 撤回
const backPlan = (row: any) => { 
  if (row.hks == 0) {
    ElMessage.error('该工单已撤回');
    return;
  }
  $post(`/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/scadaReportWorkToMomCancel`, {
    zzpid: row.id,
  }).then((res) => {
    ElMessage.success('撤回成功');
    loadData();
  })
}

/* ✨ 默认函数 */



// 关闭
function reset() {
  tableData.value = [];
  visible.value = false;
}
// 选择变化
function slectChange(val: any) {
  selections.value = val;
}
// 关闭提示
function handleClose(done: Function) {
  reset();
}

defineExpose({
  init,
})
</script>

<style scoped>
.el-form-item {
  font-weight: bold;
}
</style>