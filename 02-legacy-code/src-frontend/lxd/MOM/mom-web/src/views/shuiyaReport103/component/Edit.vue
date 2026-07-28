<template>
  <el-dialog v-model="visible" title="水压计划-弹窗" draggable :append-to-body="false" width="90%" top="3vh"
    :before-close="closeTip">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
          <h4>计划编制</h4>
        </div>
        <div class="fx fx-group">
          <div class="item">
            <span>班组：</span>
            <el-select v-model="groupInfo" placeholder="请选择" value-key="id">
              <el-option v-for="item in teamOpt" :label="item.momteamname" :value="item"></el-option>
            </el-select>
          </div>
          <div class="item">
            <span>计划结束时间：</span>
            <el-date-picker v-model="date" placeholder="日期" value-format="YYYY-MM-DD"></el-date-picker>
          </div>
          <el-button type="primary" class="item" @click="edits" size="small">修改选中行</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" @selection-change="selectChange" is-type="checkbox">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #end_date="{ row }">
          <el-date-picker v-model="row.momendtime" placeholder="请选择" style="width: 100%;" value-format="YYYY-MM-DD"></el-date-picker>
        </template>
        <template #team_slot="{ row }">
          <el-select v-model="row.momteam" placeholder="请选择" value-key="id">
            <el-option v-for="item in teamOpt" :label="item.momteamname" :value="item"></el-option>
          </el-select>
        </template>
        <template #action="{ row, index }">
          <el-button type="danger" @click="remove(row, index)" size="small">删除</el-button>
        </template>
      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button @click="reset">取 消</el-button>
        <el-button type="primary" @click="submit">确 认</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { ref } from 'vue';
import VTable from "@/components/table/index.vue";
import { $get, $post } from '@/utils/request';
import { ElMessageBox, ElNotification } from 'element-plus';
import cache from '@/utils/cache';
/* ✨ 1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit', data: any): void,
}>()
/* ✨ 2.变量声明 */
// 弹窗
let visible = ref(false);
// 表格
const Columns = [/* 字段 */
  {
    label: "零件图号",
    prop: "componentno",
  }, {
    label: "零件名称",
    prop: "componentname",
  }, {
    label: "可下发数量",
    prop: "mominventoryquantity",
  }, {
    label: "派发班组",
    prop: "teamid",
    slot: "team_slot",
  }, {
    label: "计划完成日期",
    prop: "momendtime",
    slot: "end_date",
  },
  {
    label: "操作",
    prop: "-",
    slot: 'action',
    fixed: "right",
    width: 'auto'
  },
]
//数据
let tableData = ref<any[]>([]);
//班组
let teamOpt = ref<any[]>([]);
//批量修改
let groupInfo = ref({ id: '', momteamname: '' });
let date = ref('');
let selection = ref<any[]>([]);

/* ✨ 3.事件函数 */


// 获取班组
async function getTeamOpt() {
  const userId = cache.session.get("userId")||"";
  $get(`/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getTeamGroup/${userId}`, false).then((res: any) => {
    if (res.result.length) {
      groupInfo.value = res.result[0];
    }
  });
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/teamData', {});
  teamOpt.value = res.data;
  visible.value = true;
}
/* ✨ 4.功能按钮函数 */

// 保存
function submit() {
  let msg: string = '';
  tableData.value.some((item: any, index: number) => {
    if (item.momteam.id==='') {
      msg += `第${index + 1}未选择班组`;
    }  else if (!item.momendtime) {
      msg += `第${index + 1}行未选择计划日期`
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
  let query: any = {};
  query["planningDataVos"] = tableData.value.map((item: any) => {
    let obj: any = {};
    Object.assign(obj, item);
    obj.momteamname = obj.momteam.momteamname;
    obj.momteamid = obj.momteam.id;
    obj.pendingproduction = obj.mominventoryquantity;
    obj.mominventoryquantity = obj.mominventoryquantity;
    obj.schedulableproduction = obj.mominventoryquantity;
    obj.momcompid = obj.id; 
    obj.nos = obj.batchno; 
    return obj
  })
  $post('/api/dgmompt/dgmomgl/v1.0/teamPlan/savePlanData103', query).then((res: any) => {
    ElNotification({
      title: '提示',
      message: '保存成功',
      type: 'success',
    })
    reset();
    emit("submit", {
      momJobNumber: query["planningDataVos"][0].jobnumber,
      momPartDrawNo: query["planningDataVos"][0].partno,
    });
  });
}
// 删除
function remove(row: any, index: number) {
  ElMessageBox.confirm('确认删除该行吗？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    tableData.value.splice(index, 1)
  })
}

// 批量编辑
function edits() {
  selection.value.forEach((item: any) => {
    item.momendtime = date.value;
    item.momteam.id =groupInfo.value.id;
    item.momteam.momteamname =groupInfo.value.momteamname;
  })
}
// 选择结果
function selectChange(arr: Array<any>) {
  selection.value = arr;
}
/* ✨ 5.默认执行函数 */
// 初始化
function init(selections: any[]) {
  getTeamOpt();
  tableData.value = selections;
  tableData.value.forEach((item: any) => {
    item.momteam = { id: '', momteamname: '' };
  });
}
// 关闭提示
function closeTip(done: Function) {
  ElMessageBox.confirm('内容尚未保存，确认关闭？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(
    () => {
      reset();
      done()
    }
  ).catch(() => { })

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