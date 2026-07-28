<template>
  <el-dialog v-model="visible" width="80%" title="库存信息" :before-close="handleClose">
    <VTable :isIndex="false" :columns="(Columns as any)" :table-data="tableData" @selection-change="slectChange"
      style="padding: 0;" >
    </VTable>
    <!-- 底部按钮 -->
    <template #footer>
      <div class="fx-e-c">
        <el-button @click="reset">取 消</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang='ts' setup>
import { ref } from 'vue';
import VTable from "@/components/table/index.vue";



let visible = ref(false);
let tableData = ref<any[]>([]);
let selections = ref<any[]>([]);

// 表格字段配置
const Columns = [
  {
    label: "WMS物料标识",
    prop: "itemId",
  }, {
    label: "物料名称",
    prop: "itemName",
  }, {
    label: "物料编码",
    prop: "itemCode",
  }, {
    label: "目标仓库编码",
    prop: "wareCode",
  }, {
    label: "WMS货位编码",
    prop: "cellCode",
  }, {
    label: "物料数量",
    prop: "quantity",
  }, {
    label: "长度(mm)",
    prop: "length",
  }, {
    label: "外径",
    prop: "externalDiameter",
  }, {
    label: "壁厚",
    prop: "thickNess",
  }, {
    label: "材质",
    prop: "mrl",
  }, {
    label: "左坡口",
    prop: "leftChamfer",
  }, {
    label: "右坡口",
    prop: "rightChamfer",
  }, {
    label: "左内镗",
    prop: "leftinsideboring",
  }, {
    label: "右内镗",
    prop: "rightinsideboring",
  }, {
    label: "左缩口",
    prop: "leftnecking",
  }, {
    label: "右缩口",
    prop: "rightnecking",
  },{
    label: "左磨光",
    prop: "leftpolish",
  }, {
    label: "右磨光",
    prop: "rightpolish",
  }, {
    label: "左焊口",
    prop: "leftweld",
  }, {
    label: "右焊口",
    prop: "rightweld",
  },{
    label: "物料类型",
    prop: "itemType",
    slot: "type_slot"
  },
]
// 关闭提示
function handleClose(done: Function) {
  reset();
}

/* ✨ 默认函数 */

// 关闭
function reset() {
  tableData.value = [];
  visible.value = false;
}
function slectChange(val: any) {
  selections.value = val;
}

function init(arr:any[]){
  tableData.value = arr;
  visible.value = true;
}

defineExpose({
  init,
})
</script>