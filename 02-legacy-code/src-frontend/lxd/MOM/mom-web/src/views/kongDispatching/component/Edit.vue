<template>
  <el-dialog v-model="visible" title="计划下发" draggable :append-to-body="false" width="90%" :before-close="closeTip"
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
            <span>分配班组：</span>
            <el-select v-model="headData.dispatchinggroup" placeholder="请选择班组" filterable @click.once="getGroupOpt" :load="selectLoading" clearable value-key="id">
              <el-option v-for="item in selectGroupOpt" :label="item.momteamname" :value="item"></el-option>
            </el-select>
          </div>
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
        <template #num_edit="{ row }">
          <el-input v-model="row.dispatchingqty" type="number"></el-input>
        </template>
        <template #group_edit="{ row }">
          <el-select v-model="row.momdispatchinggroup" placeholder="请选择班组" filterable @click.once="getGroupOpt" clearable >
            <el-option v-for="item in selectGroupOpt" :label="item.momteamname" :value="item.id"></el-option>
          </el-select>
        </template>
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
import { $get, $post, } from '@/utils/request';
import { ElMessageBox, ElNotification, } from 'element-plus';
/* ✨ 1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit'): void,
}>()
let selectLoading = ref(false);
// 按钮禁用
const planBtnAble = computed(() => {
  return selections.value.length === 0;
})

/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
// 头部
let headData = reactive({
  dispatchinggroup: {id:'',momteamname:''},
  momcompletetime: new Date(),
})
// 表格
const Columns = [/* 字段 */
  {
    label: "工号",
    prop: "jobnumber",
  },
  {
    label: "部件图号",
    prop: "partsdrawingnumber",
  }, {
    label: "管屏图号",
    prop: "componentdrawingnumber",
  }, {
    label: "孔组件编号",
    prop: "momholeassemblyno",
  }, {
    label: "需求数量",
    prop: "qty",
    width:100,
  }, {
    label: "完成数量",
    prop: "completeqty",
    width:100,
  },
  {
    label: "本次派发量",
    prop: "dispatchingqty",
    slot: "num_edit"
  },{
    label: "出产日期",
    prop: "leadtime",
  }, {
    label: "派发班组",
    prop: "momdispatchinggroup",
    slot: "group_edit"
  }, {
    label: "计划结束时间",
    prop: "momcompletetime",
    slot: "star_date",
    width: 200
  }, 
]
//数据
let tableData = ref<any[]>([]);
//选中行
let selections = ref<any[]>([]);
//班组
let selectGroupOpt = ref<any[]>([]); //下拉选项

/* ✨ 3.事件函数 */

function selectionChange(arr: any[]) {
  selections.value = arr;
}

/* ✨ 4.功能按钮函数 */

// 保存
function submit() {
  let msg: string = '';
  selections.value.some((item: any, index: number) => {
    if(item.dispatchingable){
      msg = `第${index + 1}行已经派发完成`;
    }else if (item.dispatchingqty <= 0 || item.dispatchingqty >item.qty ) {
      msg = `第${index + 1}行派发数量填写错误`;
    }else if ( item.momdispatchinggroup === '' ||item.momdispatchinggroup===null) {
      msg = `第${index + 1}行未选择班组`;
    } else if (item.momcompletetime===''||item.momcompletetime===null) {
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
  query["holeAssemblyDetails"]=selections.value.map((item:any)=>{
    let obj:any={};
    Object.assign(obj,item);
    obj.momcompletetime=parseTime(obj.momcompletetime,"{y}-{m}-{d}");
    obj.momplanstarttime=parseTime(new Date()) 
    return obj
  })
  $post('/api/dgmompt/dgmomgl/v1.0/HoleAssemblyPlan/saveHoleAssemblyPlanData' , query ).then((res: any) => {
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
    item.momdispatchinggroup = headData.dispatchinggroup.id;
    item.momdispatchinggroupname = headData.dispatchinggroup.momteamname;
    item.momcompletetime = headData.momcompletetime;
  })
}
// 批量下发

/* ✨ 5.默认执行函数 */

// 获取班组
async function getGroupOpt() {
    selectLoading.value=true;
    let res = await $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/teamData', {}, false);
    selectGroupOpt.value = res.data;
    selectLoading.value=false;
}

// 初始化
function init(data: any[]) {
  tableData.value = deepClone(data);
  tableData.value.forEach((item:any) => {
    item.dispatchingable=item.qty<=item.dispatchingqty;//是否可以派发
    item.dispatchingqty=item.qty;
    if (item.momdispatchinggroup) {
      selectGroupOpt.value.push({id:item.momdispatchinggroup,momteamname:item.momdispatchinggroupname})
    }
  })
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
  headData.dispatchinggroup = {id:'',momteamname:''};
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