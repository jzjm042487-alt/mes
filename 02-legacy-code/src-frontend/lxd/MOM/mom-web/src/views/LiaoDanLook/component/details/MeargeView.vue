<template>
  <el-dialog v-model="visible" title="合并长度" width="80%" top="5vh" :before-close="reset">
    <el-divider style="margin: 0 0 10px 0;"></el-divider>

    <div class="fx fx-col" style="height: 70vh;">

      <VTable :table-data="tableData" :columns="columnsInfo" is-type="radio" style="padding: 10px 0;"
        >
        <template #num_slot="{row}">
          <el-input v-model="row.mommergenumber" placeholder="请输入数量" type="number"></el-input>
        </template>
      </VTable>
    </div>

    <template #footer>
      <div class="fx-c-c">
        <el-input v-model="momdesignlength" placeholder="请输入合并长度" type="number" style="width: 240px;margin-right: 10px;"></el-input>
        <el-button type="" @click="visible = false">取 消</el-button>
        <el-button type="primary" @click="handleSubmit">确 认</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { ref } from 'vue';
import VTable from "@/components/table/index.vue";
import { deepClone } from '@/utils/tool';
import { ElMessage } from 'element-plus';


/* ✨ 1.特殊属性 */

const momdesignlength = ref('');

const emit = defineEmits(['submit']) // 事件声明
/* ✨ 2.变量声明 */
const visible = ref(false);

const tableData = ref<any[]>([]);
// 字段信息
const columnsInfo = [{
  prop: "momjobnumber",
  label: "工号",
},{
  prop: "mompartdrawingno",
  label: "部件图号",
  width: 166,
}, {
  prop: "momcomponentdrawingno",
  label: "零件图号",
  width: 166,
}, {
  prop: "mommaterial",
  label: "材质",
}, {
  prop: "momspecification",
  label: "规格",
}, {
  prop: "momdesignnumber",
  label: "数量",
}, {
  prop: "momblankinglength",
  label: "长度",
}, {
  prop: "mommergelength",
  label: "合并长度",
}, {
  prop: "mommergenumber",
  label: "合并数量",
  slot: "num_slot"
},]


/* ✨ 3.函数声明 */

// 初始化
function init(arr: any[]) {
  tableData.value = deepClone(arr);
  tableData.value.forEach(item => {
    item.mommergenumber = item.momdesignnumber;
  });
  visible.value = true;
}

const handleSubmit = ()=>{
  if(momdesignlength.value === '' || momdesignlength.value === undefined){
    ElMessage.warning('请输入合并长度');
    return;
  }
  tableData.value.forEach(item => {
    item.mommergelength = momdesignlength.value;
  })
  emit('submit', tableData.value)
  visible.value = false;
}


/* ✨ 4.事件声明 */
const reset = () => {
  tableData.value = [];
  visible.value = false;
}
/* ✨ 5.方法声明 */

defineExpose({
  init,
})
</script>

<style lang="scss" scoped>
.nav {
  display: flex;

  .nav-list {
    // 禁止换行
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
    list-style: none;

    &>li {
      padding-right: 14px;
    }
  }

}
</style>