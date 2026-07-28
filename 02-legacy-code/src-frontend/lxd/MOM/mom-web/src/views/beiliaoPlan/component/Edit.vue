<template>
  <el-dialog v-model="visible" title="计划下发" :append-to-body="false" width="90%" :before-close="closeTip"
    top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
          <h4>批量编辑</h4>
        </div>
        <div class="fx fx-group">
          <div class="item">
            <span>计划结束时间：</span>
            <el-date-picker v-model="headData.momcompletetime" placeholder="日期"></el-date-picker>
          </div>
          <el-button style="color: #fff;" :color="__primary" class="item" @click="edits"
            :disabled="planBtnAble">修改选中行</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable isType="checkbox" :columns="(Columns as any)" :table-data="tableData" @selection-change="selectionChange">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #star_date="{ row }">
          <el-date-picker v-model="row.momcompletetime" placeholder="日期"  style="width: 150px;"></el-date-picker>
        </template>
      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="submit" :disabled="planBtnAble">派发选中行</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { computed, reactive, ref } from 'vue';
import { deepClone, getTheme, parseTime, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VTable from "@/components/table/index.vue";
import {  $post, } from '@/utils/request';
import { ElMessageBox, ElNotification, } from 'element-plus';
/* ✨ 1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit'): void,
}>()
// 按钮禁用
const planBtnAble = computed(() => {
  return selections.value.length === 0;
})

/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
// 头部
let headData = reactive({
  momcompletetime: new Date(),
})
// 表格
const Columns = [/* 字段 */
  {
    label: "工号",
    prop: "momjobnumber",
  }, {
    label: "部件图号",
    prop: "momcomponentdrawingnane",
  }, {
    label: "部件名称",
    prop: "momcomponentdrawingnane",
  }, {
    label: "材质规格",
    prop: "materialspecifications",
  }, {
    label: "倒角数量",
    prop: "chamfernumber",
  }, {
    label: "焊口数",
    prop: "weldtotalnumber",
  }, {
    label: "计划结束时间",
    prop: "momcompetetime",
    slot: "star_date",
    width: 200
  }, 
]
//数据
let tableData = ref<any[]>([]);
//选中行
let selections = ref<any[]>([]);

/* ✨ 3.事件函数 */

function selectionChange(arr: any[]) {
  selections.value = arr;
}

/* ✨ 4.功能按钮函数 */

// 保存
function submit() {
  let msg: string = '';
  selections.value.some((item: any, index: number) => {
   if (item.momcompletetime===''||item.momcompletetime===null) {
      msg = `第${index + 1}行未选择计划日期`
      return true
    }
  })
  if (msg) {
    ElNotification({
      title: '提示',
      message: msg,
      type: 'warning',
    })
    return;
  }
  let query:any = {};
  query["materialPreparationDetails"]=selections.value.map((item:any)=>{
    let obj:any={};
    Object.assign(obj,item);
    obj.momcompletetime=parseTime(obj.momcompletetime,"{y}-{m}-{d}");
    return obj
  })
  $post('/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/saveMaterialPreparationPlanData' , query ).then((res: any) => {
    ElNotification({
      title: '提示',
      message: '派发成功',
      type: 'success',
    })
    emit("submit");
    reset();
  })
}
// 批量编辑
function edits() {
  selections.value.forEach((item: any) => {
    item.momcompletetime = headData.momcompletetime;
  })
}
// 批量下发

/* ✨ 5.默认执行函数 */


// 初始化
function init(data: any[]) {
  tableData.value = deepClone(data);
  visible.value = true;
}
// 关闭提示
function closeTip(done: Function) {
  ElMessageBox.confirm('内容尚未保存，确认关闭？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    reset();
    done();
  }).catch(() => { })
}
// 关闭
function reset() {
  tableData.value = [];
  headData.momcompletetime = new Date();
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