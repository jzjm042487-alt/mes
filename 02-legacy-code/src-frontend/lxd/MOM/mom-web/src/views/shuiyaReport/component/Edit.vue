<template>
  <el-dialog v-model="visible" title="水压计划-弹窗" draggable :append-to-body="false" width="90%" top="3vh" :before-close="closeTip">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
          <h4>计划编制</h4>
        </div>
        <div class="fx fx-group">
          <el-button type="primary" @click="addRow" size="small">新 增</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable  :columns="(Columns as any)" :table-data="tableData">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #job_edit="{ row }">
          <VSelect :value="row.jobnumber" valuefield="jobnumber" labelfield="jobnumber" :options="selectJobOpt" :loading="selectLoading"
            @update="(val) => { row.jobnumber = val }" @change="()=>{row.mompartorderid=''}"></VSelect>
        </template>
        <template #part_edit="{ row }">
          <VSelect :value="row.mompartorderid" valuefield="id" labelfield="partsdrawingnumber" :options="selectPartOpt"
            :loading="selectLoading" @update="(val) => { row.mompartorderid = val }" @click="loadPartOpt(row)"
            :disabled="!row.jobnumber" @change="(val: any) => { getRowData(val, row) }"></VSelect>
        </template>
        <template #num_edit="{ row }">
          <el-input v-model="row.scheduledproduction" placeholder="请输入" type="number"></el-input>
        </template>
        <template #star_date="{ row }">
          <el-date-picker v-model="row.starttime" placeholder="请选择" style="width: 145px;"></el-date-picker>
        </template>
        <template #end_date="{ row }">
          <el-date-picker v-model="row.endtime" placeholder="请选择" style="width: 145px;"></el-date-picker>
        </template>
        <template #team_slot="{ row }">
          <el-select v-model="row.momteam" placeholder="请选择" value-key="id" @click.once="getTeamOpt" :loading="selectLoading">
            <el-option v-for="item in teamOpt" :label="item.momteamname" :value="item"></el-option>
          </el-select>
        </template>
        <template #action="{ row,index }">
          <el-button type="danger" @click="remove(row,index)" size="small">删除</el-button>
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
import {  parseTime } from "@/utils/tool";
import VTable from "@/components/table/index.vue";
import VSelect from "@/components/select/index.vue";
import { $get, $post } from '@/utils/request';
import { ElMessageBox, ElNotification } from 'element-plus';
/* ✨ 1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit'): void,
}>()
let selectLoading=ref(false);
/* ✨ 2.变量声明 */
// 弹窗
let visible = ref(false);
// 表格
const Columns = [/* 字段 */
  {
    label: "工号",
    prop: "jobnumber",
    slot: "job_edit",
    width: 200
  },
  {
    label: "部件图号",
    prop: "mompartorderid",
    slot: "part_edit",
    width: 200
  },
  {
    label: "待排产量",
    prop: "pendingproduction",
  },
  {
    label: "库存量",
    prop: "mominventoryquantity",
  },
  {
    label: "可排产量",
    prop: "schedulableproduction",
  },
  {
    label: "计划班组",
    prop: "momteam",
    slot:"team_slot"
  },
  {
    label: "本次排产量",
    prop: "scheduledproduction",
    slot: "num_edit"
  },
  {
    label: "开始日期",
    prop: "starttime",
    slot: "star_date",
    width: 200
  },
  {
    label: "结束日期",
    prop: "endtime",
    slot: "end_date",
    width: 200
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
let tableData = ref<any[]>([{
  jobnumber: '',//工号
  mompartorderid: '',//部件图号
  mominventoryquantity: '',//库存
  pendingproduction: '',//待排产量
  schedulableproduction: '',//可排产量
  scheduledproduction: '',//本次排产量
  momteam:'',//班组
  starttime: null,//开始时间
  endtime: null,//结束时间
  "momtype":1,
}]);
//空行
const EmptyRow = {
  jobnumber: '',//工号
  mompartorderid: '',//部件图号
  mominventoryquantity: '',//库存
  pendingproduction: '',//待排产量
  schedulableproduction: '',//可排产量
  scheduledproduction: '',//本次排产量
  starttime: null,//开始时间
  endtime: null,//结束时间
  "momtype":1,
};
//工号
let selectJobOpt = ref([]); //下拉选项
//部件号
let selectPartOpt = ref([]); //下拉选项
//班组
let teamOpt=ref<any[]>([]);
//部件图号缓存
let partOptCache = ref<any>({});
/* ✨ 3.事件函数 */

function getRowData(id: string, row: any) {
  $get('/api/dgmompt/dgmomgl/v1.0/teamPlan/getQuantityData/' + id + '/1', {}, false).then((res: any) => {
    row.pendingproduction = res.data.pendingproduction;
    row.schedulableproduction = res.data.schedulableproduction;
    row.scheduledproduction = res.data.scheduledproduction;
    row.mominventoryquantity=res.data.mominventoryquantity;
  });
}

// 获取班组
async function getTeamOpt() {
    selectLoading.value=true;
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/teamData', {}, false);
    teamOpt.value = res.data;
    selectLoading.value=false;
}
/* ✨ 4.功能按钮函数 */

// 保存
function submit() {
  let msg: string = '';
  tableData.value.some((item: any, index: number) => {
    if(item.scheduledproduction <=0){
      msg = `第${index + 1}排产数量未填写`;
    }else if (item.jobnumber === '' || item.mompartorderid === ''  ) {
      msg = `第${index + 1}存在字段未填写`;
    } else if (item.starttime === null || item.endtime === null || new Date(item.starttime).getTime() > new Date(item.endtime).getTime()) {
      msg = `第${index + 1}行未选择计划日期或计划日期有误`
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
  query["planningDataVos"]=tableData.value.map((item:any)=>{
    let obj:any={};
    Object.assign(obj,item);
    obj.momstarttime=parseTime(obj.starttime,'{y}-{m}-{d}');
    obj.momendtime=parseTime(obj.endtime,'{y}-{m}-{d}');
    obj.momteamname=obj.momteam.momteamname;
    obj.momteamid=obj.momteam.id;
    return obj
  })
  $post('/api/dgmompt/dgmomgl/v1.0/teamPlan/savePlanData' , query).then((res: any) => {
    ElNotification({
      title: '提示',
      message: '保存成功',
      type: 'success',
    })
    emit("submit");
    reset();
  });
}
// 删除
function remove(row: any,index:number) {
  ElMessageBox.confirm('确认删除该行吗？', '系统提示', {
  confirmButtonText: '确认',
  cancelButtonText: '取消',
  type: 'warning'
  }).then(()=>{
    tableData.value.splice(index,1)
  })
}

// 增加
function addRow() {
  let obj = {};
  Object.assign(obj, EmptyRow)
  tableData.value.push(obj);
}

/* ✨ 5.默认执行函数 */
// 获取工号
async function getJobOpt() {
  selectLoading.value=true;
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/teamPlan/getJobData', {});
  selectJobOpt.value = res.data;
  selectJobOpt.value.forEach((item:any) => {
    item.momteam='';
  });;
  visible.value = true;
  selectLoading.value=false;
}
// 获取部件号
function getPartOpt(jobnumber: string, row: any) {
  //有缓存就读缓存
  if (partOptCache.value[jobnumber]) {
    return partOptCache.value[jobnumber]
  }
  selectLoading.value = true;
  $get('/api/dgmompt/dgmomgl/v1.0/teamPlan/getPartData/' + jobnumber, {}, false).then((res: any) => {
    selectPartOpt.value = res.data;
    partOptCache.value[jobnumber] = res.data;
    selectLoading.value = false;
  });
}
// 触发部件号加载
function loadPartOpt(row: any) {
  getPartOpt(row.jobnumber, row);
}
// 初始化
function init() {
  getJobOpt();
}
// 关闭提示
function closeTip(done:Function){
  ElMessageBox.confirm('内容尚未保存，确认关闭？', '系统提示', {
  confirmButtonText: '确认',
  cancelButtonText: '取消',
  type: 'warning'
  }).then(
    () => {
      reset();
      done()
    }
  ).catch(()=>{})

}
// 关闭
function reset() {
  let obj=Object.assign({},EmptyRow);
  tableData.value=[obj];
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