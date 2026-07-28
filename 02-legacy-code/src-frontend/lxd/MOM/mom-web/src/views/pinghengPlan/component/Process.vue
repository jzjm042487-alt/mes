<template>
  <el-dialog v-model="visible" title="工序选择" draggable :append-to-body="false" width="82%"
    :before-close="reset" top="4vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <nav>
        <VForm :form-data="formData" :field-conf="fieldConf" @submit="loadData">
          <template #star_slot>
            <el-input-number v-model="formData.starIndex" placeholder="起始序号"></el-input-number>
          </template>
          <template #end_slot>
            <el-input-number v-model="formData.endIndex" placeholder="结束序号"></el-input-number>
          </template>
        </VForm>
      </nav>
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
        </div>
        <div class="fx fx-group">
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="Columns" :table-data="tableData" @selection-change="selectChange" is-type="checkbox" :is-index="false"
      ref = "VTABLE">
        <template #index_slot="{ row }">
          <el-input-number v-model="row.processSerialNumber" label="" :min="0" :step="1" v-if="row.editAble" 
          style="width: 100px;">
          </el-input-number>
          <span v-else>{{ row.processSerialNumber }}</span>
        </template>
        <template #name_slot="{ row }">
          <el-input v-model="row.processName" placeholder="名称" v-if="row.editAble"></el-input>
          <span v-else>{{ row.processName }}</span>
        </template>
        <template #content_slot="{ row }">
          <el-input v-model="row.processContent" placeholder="内容" v-if="row.editAble" type="textarea"></el-input>
          <span v-else>{{ row.processContent }}</span>
        </template>
        <template #unit_slot="{ row }">
          <el-input-number v-model="row.unitWorkingHours" label="" :min="0" :step="1" v-if="row.editAble" @change="setTime(row)" placeholder="单件工时(分钟)">
          </el-input-number>
          <span v-else>{{ row.unitWorkingHours }}</span>
        </template>
        <template #hour_slot="{ row }">
          <!-- <el-input v-model.number="row.hour" placeholder="时" style="width: 70px;" type="number"></el-input> -->
          <b>{{ row.hour }}</b><span style="font-size: 12px;"> 小时 </span>
          <b>{{ row.minm }}</b><span style="font-size: 12px;"> 分钟</span>
          <!-- <el-input v-model.number="row.minm" placeholder="分" style="width: 70px;" type="number"></el-input> -->
        </template>
        <template #balanced_slot="{ row }">
          <el-switch v-model="row.balanced" active-color="#13ce66" inactive-color="#ff4949" v-if="row.editAble"
          active-text="是" inactive-text="否" inline-prompt></el-switch>
          <span v-else>
            <el-tag type="success" v-if="row.balanced === true" effect="dark">是</el-tag>
            <el-tag type="info" v-else effect="dark">否</el-tag>
          </span>
        </template>
        <template #qty_slot="{ row }">
          <el-input-number v-model.number="row.qty" @change="setTime(row)" :min="1"  :max="row.maxQty" :step="1" placeholder="数量"></el-input-number>
        </template>
      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="Save">确 认</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { nextTick, reactive, ref } from 'vue';
import { getTheme, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { ElMessage } from 'element-plus';

/* ✨ 1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit', arr:any): void,
}>()
const VTABLE = ref();
/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
// 父信息
const formData = reactive<any>({
  starIndex: 0, // 起始
  endIndex: 0, // 结束
})

// 筛选表单字段
const fieldConf = [ {
  prop: "starIndex",
  label: "起始序号:",
  slot: "star_slot",
  span:8,
}, {
  prop: "endIndex",
  label: "中止序号:",
  slot: "end_slot",
  span:8,
},]

const Columns = [
  {
    label: "工序序号",
    prop: "processSerialNumber",
    sort: true,
    width: 100,
    slot: "index_slot",
  }, {
    label: "工序名称",
    prop: "processName",
    slot: "name_slot",
  }, {
    label: "工序内容",
    prop: "processContent",
    slot: "content_slot",
  }, {
    label: "是否平衡",
    prop: "balanced",
    slot: "balanced_slot",
    width: 100,
  }, {
    label: "数量",
    prop: "qty",
    slot: "qty_slot",
  }, {
    label: "单件工时(分钟)",
    prop: "unitWorkingHours",
    slot: "unit_slot",
  }, {
    label: "合计工时",
    prop: "workingHours",
    slot: "hour_slot",
  }
]
//数据
const cacheTableData = ref<any[]>([]);
const tableData = ref<any[]>([]);
// 表格选择
const selections = ref<any[]>([]);


const setTime = (row: any) => {
  row.workingHours = row.unitWorkingHours * (row.qty || 1);
  row.hour = Math.floor(row.workingHours / 60);
  row.minm = Number(row.workingHours % 60).toFixed(2);
}

/* ✨ 3.功能按钮函数 */
// 初始化
function init(data: any) {
  if (data) {
    cacheTableData.value = data || [];
    cacheTableData.value.forEach((v: any) => {
      v.processSerialNumber = Number(v.processSerialNumber);
      v.hour = v.hour || 0;
      v.minm = v.minm || 0;
    });
    tableData.value = data || [];
    if (tableData.value[0] && !Object.hasOwnProperty.call(tableData.value[0], "unitWorkingHours")) {
      tableData.value.forEach((v: any) => { 
        // 根据合计工时 workingHours 计算 单件工时 unitWorkingHours
        v.unitWorkingHours = v.workingHours / (v.qty || 1);
        // workingHours 在提交时用来存总工时，此时根据单件工时 和需求数量算出 hour 和 minm
        v.hour = Math.floor(v.workingHours / 60);
        v.minm = v.workingHours % 60;
      });
    }
    visible.value = true;
    // 遍历数组，如果check为true，则选中
    nextTick(() => { 
      tableData.value.forEach((item: any) => { 
        if (item.check === true) {
          VTABLE.value.toggleRowSelection(item, true);
        }
      });
    });
  } else {
    ElMessage.warning("没有工序数据");
  }
}

// 加载数据
function loadData() {
  let arr = cacheTableData.value;
  if (formData.starIndex) {
    arr = arr.filter((item: any) => item.processSerialNumber && item.processSerialNumber >= formData.starIndex );
  }
  if (formData.endIndex) {
    arr = arr.filter((item: any) =>  item.processSerialNumber && item.processSerialNumber <=  formData.endIndex);
  }
  tableData.value = arr;
}

// 保存
function Save() {
  // 如果选择了没有dispatchOrderId的项次（新增项），则要求必须填写工序内容、工序名称、数量
  const addItem = selections.value.filter((item: any) => !item.dispatchOrderId);
  const msg = "请填写完工序内容、工序名称、数量";
  if (addItem.length > 0) {
    const noContent = addItem.filter((item: any) => !item.processContent);
    const noName = addItem.filter((item: any) => !item.processName);
    const noQty = addItem.filter((item: any) => !item.qty);
    if (noContent.length > 0 || noName.length > 0 || noQty.length > 0) {
      ElMessage.warning(msg);
      return;
    }
  }
    
  tableData.value.forEach((item: any) => { 
    item.check = false;
  });
  selections.value.forEach((item: any) => { 
    item.qty = Math.abs(item.qty);
    item.workingHours = (item.hour * 60 + item.minm * 1);
    item.check = true;
  });
  
  emit('submit', selections.value);
  visible.value = false;
}

/* ✨ 4.事件函数 */
// 行点击
function selectChange(data: any[]) {
  selections.value = data || [];
}

/* ✨ 5.默认执行函数 */

// 关闭
function reset() {
  tableData.value = [];
  visible.value = false;
  selections.value = [];
  cacheTableData.value = [];
  formData.starIndex = 0;
  formData.endIndex = 0;
}

defineExpose({
  init,
})
</script>
<style scoped>
.table-box {
  height: 400px;
}

.table-header {
  padding-top: 0;
}
</style>