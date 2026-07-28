<template>
  <el-dialog v-model="visible" title="" draggable :append-to-body="false" width="90%" :before-close="closeTip"
    top="3vh">
    <el-divider direction="horizontal" style="margin: 14px 0" content-position="left">计划列表</el-divider>
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-e-c" v-show="modalType === 1">
        <div class="fx fx-group">
          <span class="item">工号：</span>
          <div >
            <el-input v-model="formData.momJobNumber" placeholder="工号"></el-input>
          </div>
          <span class="item">部件图号：</span>
          <div >
            <el-input v-model="formData.momPartDrawNo" placeholder="部件图号"></el-input>
          </div>
          <div>
            <span class="item">年度：</span>
            <el-date-picker v-model="formData.momPlanYear" placeholder="年度" type="year"></el-date-picker>
          </div>
          <div>
            <span class="item">月份：</span>
            <el-select v-model="formData.momPlanMonthly" placeholder="月份" multiple collapse-tags
                collapse-tags-tooltip clearable>
              <el-option v-for="item in dateMoth" :label="item.label" :value="item.value"></el-option>
            </el-select>
          </div>
          <el-button style="color: #fff;" :color="__primary" class="item" @click="loadData">查询</el-button>
        </div>
      </div>

    <el-divider direction="horizontal" style="margin: 8px 0 14px 0"></el-divider>
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>计划编制</h4>
        </div>
        <div class="fx fx-group">
          <span class="item">周计划内容：</span>
          <div>
            <el-input v-model="headData.momPlanContent" placeholder="请输入" clearable type="textarea" :rows="1"></el-input>
          </div>
          <span class="item">计划出产时间：</span>
          <div>
            <el-date-picker v-model="headData.momPlanEndTime" placeholder="日期" format="YYYY-MM-DD" :disabled="modalType === 0"></el-date-picker>
          </div>
          <el-button style="color: #fff;" :color="__primary" class="item" @click="edits"
          :disabled="planBtnAble">修改选中行</el-button>
        </div>
      </div>

      <!-- 表格主体 -->
      <VTable isType="checkbox" :columns="(Columns as any)" :table-data="tableData" @selection-change="handleSelectionChange">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #qty_slot="{ row }">
          <el-input v-model.number="row.momIssuedQtyNew" placeholder="数量" :disabled="modalType === 0"></el-input>
        </template>
        <template #Serial_slot="{ row }">
          <el-input v-model.number="row.momSerialNumber" placeholder="序号"></el-input>
        </template>
        <template #content_slot="{ row }">
          <el-input v-model.number="row.momPlanContent" placeholder="计划内容"></el-input>
        </template>
        <template #remark_slot="{ row }">
          <el-input v-model.number="row.momRemark" placeholder="备注" :disabled="modalType === 0"></el-input>
        </template>
        <template #end_date="{ row }">
          <el-date-picker v-model="row.momPlanEndTime" placeholder="日期" style="width: 150px;" format="YYYY-MM-DD" :disabled="modalType === 0"></el-date-picker>
        </template>
      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="submit" :disabled="planBtnAble">保存选中行</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { computed, reactive, ref } from 'vue';
import { deepClone, getTheme, parseTime, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VTable from "@/components/table/index.vue";
import { $post, } from '@/utils/request';
import { ElMessage, ElMessageBox, ElNotification, } from 'element-plus';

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
const modalType = ref(1); // 1新增 0编辑 2导入
// 头部
let headData = reactive({
  momPlanEndTime: "", // 计划结束时间
  momPlanContent:""
})
const formData = reactive<any>({
  momJobNumber: "", // 工号
  momPartDrawNo: "", // 部件图号
  momPlanYear: new Date(), // 年度
  momPlanMonthly: [], // 月份
});

const dateMoth = [
  { label: "一月", value: 1 },
  { label: "二月", value: 2 },
  { label: "三月", value: 3 },
  { label: "四月", value: 4 },
  { label: "五月", value: 5 },
  { label: "六月", value: 6 },
  { label: "七月", value: 7 },
  { label: "八月", value: 8 },
  { label: "九月", value: 9 },
  { label: "十月", value: 10 },
  { label: "十一月", value: 11 },
  { label: "十二月", value: 12 },
]
// 表格
const Columns = [/* 字段 */
  {
    label: "工号",
    prop: "momJobNumber",
    width: 120,
  }, {
    label: "部件图号",
    prop: "momPartDrawNo",
  }, {
    label: "部件名称",
    prop: "momPartName",
  }, {
    label: "数量",
    prop: "momIssuedQtyNew",
    slot: 'qty_slot'
  }, {
    label: "总重量",
    prop: "momSumWeight",
  }, {
    label: "项目名称",
    prop: "momProjectName",
  }, {
    label: "计划数量",
    prop: "momPlanQty",
    width: 100,
  }, {
    label: "序号",
    prop: "momSerialNumber",
    width: 100,
    slot: 'Serial_slot'
  }, {
    label: "周计划内容",
    prop: "momPlanContent",
    slot: 'content_slot'
  },
    {
    label: "计划出产时间",
    prop: "momPlanEndTime",
    slot: "end_date",
    width: 200
  },   {
    label: "备注",
    prop: "momRemark",
    slot: "remark_slot",
    width: 200
  },
]
//数据
let tableData = ref<any[]>([]);
//选中行
let selections = ref<any[]>([]);

/* ✨ 3.功能按钮函数 */

// 加载数据
function loadData() {
  $post("/api/dgmompt/dgmomgl/v1.0/weeklyPlanPreparationService106/getWeeklyPlanData", {
    ...formData, 
    momPlanMonthly: formData.momPlanYear ? formData.momPlanMonthly.join(","): "" ,
    momPlanYear: formData.momPlanYear ? formData.momPlanYear.getFullYear() : "" })
    .then(res => {
      tableData.value = res.data || []; 
      tableData.value.forEach((item: any , index: number) => {
        item.qty = item.momPlanQty - item.momIssuedQty;
        item.momIssuedQtyNew = item.qty;
        item.index = index+1;
      })
  })
}

// 保存
function submit() {
  let str = "";
  selections.value.forEach((item: any) => { 
    let info = "";
    if ( !item.momPlanEndTime) {
      info += `计划日期为空;`;
    }
    if (info !== "") {
      str += `第${item.index}行` + info;
    }
  });
  if (str !== "") {
    ElNotification.warning({
      title: '提示',
      message: str,
    });
    return;
  }

  selections.value.forEach((item: any) => {
    item.momPlanEndTime = parseTime(item.momPlanEndTime, "{y}-{m}-{d}");
  });
  const url = modalType.value ? "/api/dgmompt/dgmomgl/v1.0/weeklyPlanPreparationService106/saveWeeklyPlanData" : "/api/dgmompt/dgmomgl/v1.0/weeklyPlanPreparationService106/updateWeeklyPlan";
  $post(url, {
    weeklyPlans: selections.value,
  })
    .then(res => { 
      ElMessage.success("保存成功");
      emit('submit');
      reset();
    });

}
// 批量编辑
function edits() {
  selections.value.forEach((item: any) => {
    if (modalType.value) {
      item.momPlanEndTime = headData.momPlanEndTime;
    }
    item.momPlanContent = headData.momPlanContent;
  })
}

/* ✨ 4.事件函数 */

// 选择行
function handleSelectionChange(val: any) {
  selections.value = val;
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

// 重置
function reset() {
  tableData.value = [];
  visible.value = false;
}
/* ✨ 5.默认执行函数 */

// 初始化
function init(type: number = 1 , data: any[] = []) {
  modalType.value = type;
  if (type === 1) {
    // 新增
    formData.momPlanMonthly = [new Date().getMonth() + 1];
    formData.momPlanYear = new Date();
    visible.value = true;
  } else if (type === 0) {
    // 编辑
    tableData.value = deepClone(data);
    visible.value = true;
  } else if (type === 2) { 
    tableData.value = data;
    tableData.value.forEach((item: any , index: number) => {
      item.qty = item.momPlanQty - item.momIssuedQty;
      item.momIssuedQtyNew = item.qty;
      item.index = index+1;
    })
    visible.value = true;
  }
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
  .fx-group {
    align-items: center;
  }
}
</style>