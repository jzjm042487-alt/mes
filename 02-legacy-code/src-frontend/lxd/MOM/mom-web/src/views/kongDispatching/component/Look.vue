<template>
  <el-dialog v-model="visible" title="计划详情" draggable :append-to-body="false" width="90%" :before-close="closeTip"
  top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData">
        <!-- 使用下划线间隔命名slot方便搜索 -->
      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">关 闭</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { ref } from 'vue';
import VTable from "@/components/table/index.vue";
import { $post } from '@/utils/request';
/* ✨ 1.特殊属性 */

/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
// 表格
const Columns = [/* 字段 */
  {
    label: "零件图号",
    prop: "componentdrawingnumber",
  }, {
    label: "弯管图号",
    prop: "mombenddrawingno",
  }, {
    label: "管子长度",
    prop: "momrequiredlength",
  }, {
    label: "需求数量",
    prop: "momrequirednumber",
  }, {
    label: "弯曲半径",
    prop: "bendingradius",
  }, {
    label: "弯头数",
    prop: "angleheadqty",
  }, {
    label: "库存数量",
    prop: "inventoryqty",
  },
]
//数据
let tableData = ref<any[]>([{
  jobnumber: '',//工号
  mompartorderid: '',//部件图号
  mominventoryquantity: '',//库存
  pendingproduction: '',//待排产量
  schedulableproduction: '',//可排产量
  scheduledproduction: '',//本次排产量
  starttime: null,//开始时间
  endtime: null,//结束时间
  "momtype": 2
}]);

/* ✨ 3.事件函数 */


/* ✨ 4.功能按钮函数 */


/* ✨ 5.默认执行函数 */
// 加载数据
// 初始化
async function init(row: any) {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/HoleAssemblyPlan/QueryHoleAssemblyDetailData', row);
  if (res.data&&res.status==200) {
    tableData.value = res.data;
    visible.value = true;
  }
}
// 关闭提示
function closeTip(done: Function) {
  reset();
  done();
}
// 关闭
function reset() {
  tableData.value = [];
  visible.value = false;
}

defineExpose({
  init,
})
</script>
<style scoped>

.table-box {
  height: 400px;
}
</style>