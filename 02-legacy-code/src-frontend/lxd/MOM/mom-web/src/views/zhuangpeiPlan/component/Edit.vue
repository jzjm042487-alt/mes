<template>
  <el-dialog v-model="visible" title="计划编制" draggable :append-to-body="false" width="90%" :before-close="closeTip"
    top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-e-c">
      </div>

    <el-divider direction="horizontal" style="margin: 0px 0 14px 0"></el-divider>
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>列表</h4>
        </div>
        <div class="fx fx-group">
          <span class="item">作业组：</span>
          <div>
            <el-select v-model="headData.momAssemblyPlanTeam" placeholder="请选择作业组" filterable  clearable>
              <el-option v-for="item in selectGroupOpt" :label="item.momteamname" :value="item.id"></el-option>
            </el-select>
          </div>
          <span class="item">班次：</span>
          <div>
            <el-select v-model="headData.momClasses" placeholder="请选择班次" filterable  clearable>
              <el-option label="白班" value="白班"></el-option>
              <el-option label="夜班" value="夜班"></el-option>
            </el-select>
          </div>          
          <span class="item">计划时间：</span>
          <div>
            <el-date-picker v-model="headData.momAssemblyPlanTime" placeholder="日期" format="YYYY-MM-DD"></el-date-picker>
          </div>
          <el-button style="color: #fff;" :color="__primary" class="item" @click="edits"
          :disabled="planBtnAble">修改选中行</el-button>
        </div>
      </div>

      <!-- 表格主体 -->
      <VTable isType="checkbox" :columns="(Columns as any)" :table-data="tableData" @selection-change="handleSelectionChange">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #momPlanQty_slot="{ row }">
          <el-input v-model.number="row.momPlanQty" placeholder="本次下发数"></el-input>
        </template>
        <template #star_date="{ row }">
          <el-date-picker v-model="row.momAssemblyPlanTime" placeholder="日期" style="width: 150px;" format="YYYY-MM-DD"></el-date-picker>
        </template>
        <template #team_slot="{ row }">
          <el-select v-model="row.momAssemblyPlanTeam" placeholder="请选择作业组" filterable  clearable>
            <el-option v-for="item in selectGroupOpt" :label="item.momteamname" :value="item.id"></el-option>
          </el-select>
        </template>
        <template #class_slot="{ row }">
          <el-select v-model="row.momClasses" placeholder="请选择班次" filterable  clearable>
            <el-option label="白班" value="白班"></el-option>
            <el-option label="夜班" value="夜班"></el-option>
          </el-select>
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
import { $get, $post, } from '@/utils/request';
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
// 头部
let headData = reactive({
  momAssemblyPlanTeam: "", // 班组
  momAssemblyPlanTime: "", // 计划时间
  momClasses: "", // 计划数量
})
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
    label: "零件序号",
    prop: "momCompSerialNumber",
  }, {
    label: "零件图号",
    prop: "momCompDrawNo",
    width: 165,
  }, {
    label: "零件名称",
    prop: "momCompName",
    width: 165,
  }, {
    label: "设计数量",
    prop: "momDesignQty",
    width: 100,
  }, {
    label: "库存数量",
    prop: "momInventoryQty",
    width: 100,
  }, {
    label: "未下发数",
    prop: "qty",
    width: 100,
  }, {
    label: "本次下发数",
    prop: "momPlanQty",
    slot: "momPlanQty_slot",
    width: 100,
  }, {
    label: "班组",
    prop: "momAssemblyPlanTeam",
    slot: 'team_slot'
  }, {
    label: "班次",
    prop: "momClasses",
    slot: 'class_slot'
  }, {
    label: "计划日期",
    prop: "momAssemblyPlanTime",
    slot: "star_date",
    width: 200
  }
]
//数据
let tableData = ref<any[]>([]);
//选中行
let selections = ref<any[]>([]);
//班组
let selectGroupOpt = ref<any[]>([]); //下拉选项

/* ✨ 3.功能按钮函数 */

// 保存
function submit() {
  let str = "";
  selections.value.forEach((item: any) => { 
    let info = "";
    if (!item.momClasses) {
      info += `未选择班次;`;
    }
    if (!item.momAssemblyPlanTeam) {
      info += `未选择作业组;`;
    }
    if (!item.momAssemblyPlanTime) {
      info += `计划日期为空;`;
    }
    if (item.momPlanQty <= 0) {
      info += `本次下发数不正确;`;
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
    item.id = item._id || item.id;
    item.momAssemblyPlanTime = parseTime(item.momAssemblyPlanTime, "{y}-{m}-{d}");
  });
  $post("/api/dgmompt/dgmomgl/v1.0/assemblyPlanService106/saveAssemblyPlanData", {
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
    headData.momClasses && (item.momClasses = headData.momClasses);
    headData.momAssemblyPlanTeam && ( item.momAssemblyPlanTeam = headData.momAssemblyPlanTeam );
    headData.momAssemblyPlanTime && ( item.momAssemblyPlanTime = headData.momAssemblyPlanTime );
  })
}

/* ✨ 4.事件函数 */

// 获取班组
async function getGroupOpt() {
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/teamData', {});
  selectGroupOpt.value = res.data || [];
  visible.value = true;
}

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
function init(data: any[]) {
  tableData.value = deepClone(data);
  tableData.value.forEach((item: any, index: number) => { 
    item.momPlanQty = item.momDesignQty - item.momCompPlanQty;
    item.qty = item.momPlanQty;
    item.index = index + 1;
  });
  getGroupOpt();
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