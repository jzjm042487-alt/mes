<template>
  <el-dialog v-model="visible" width="90%" title="公用段识别弹窗" :before-close="handleClose" top="3vh">
    <div class="dialog-body">

      <el-divider content-position="left" style="margin-top: 10px;">
        <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
        <span>计划列表</span></el-divider>

      <div class="fx-col">
        <div class="fx-e-c fx-group">
          <div class="item">
            <span>计划结束时间：</span>
            <el-date-picker v-model="endtime" placeholder="日期"></el-date-picker>
          </div>
          <el-button type="primary" class="item" @click="edits" size="small">修改选中行</el-button>
        </div>
        <div v-loading="planLoading" element-loading-svg-view-box="-25, -25, 100, 100" style="height: 70vh;">
          <VTable is-type="checkbox" :columns="(planColumns as any)" :table-data="planData" ref="V_Table"
            @selection-change="planChange" style="padding: 0;">
            <template #want_num="{ row }">
              <el-input v-model="row.quantity" type="number"
                @input="row.quantity = row.quantity.replace(/^-/, '')"></el-input>
            </template>
            <template #star_date="{ row }">
              <el-date-picker v-model="row.starttime" placeholder="日期" style="width: 100%;"
                v-if="row.showtime"></el-date-picker>
              <el-input v-model="row.starttime" placeholder="日期" readonly prefix-icon="Calendar"
                @click="() => { row.showtime = true; }" v-else></el-input>
            </template>
            <template #end_date="{ row }">
              <el-date-picker v-model="row.endtime" placeholder="日期" style="width: 100%;"
                v-if="row.showtime"></el-date-picker>
              <el-input v-model="row.endtime" placeholder="日期" readonly prefix-icon="Calendar"
                @click="() => { row.showtime = true; }" v-else></el-input>
            </template>
          </VTable>
        </div>
      </div>

    </div>
    <!-- 底部按钮 -->
    <template #footer>
      <div class="fx-e-c">
        <el-button @click="reset">取 消</el-button>
        <el-button type="primary" @click="submit" :disabled="btnAble">
          添 加
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { ref, computed, watch } from 'vue';
import { ElMessageBox, ElNotification } from "element-plus";
import VTable from "@/components/table/index.vue";
import { $get } from '@/utils/request';
import { v4 as uuidv4 } from 'uuid';

/* ✨ 特殊值 */
const V_Table = ref();
const treeRef = ref();

const emit = defineEmits<{
  (event: 'submit', data: any[]): void,
}>()

let btnAble = computed((): boolean => {
  return selectPlan.value.length === 0
})

/* ✨ 2.变量声明 =》=》=》=》=》=》*/
let visible = ref(false);
//产线
let chanxian = ref("");

//班组
let classInfo = ref<any>(null);

// 部件树选项
let partTree = ref([]);
//过滤
const filterText = ref('');

//零件字段 
let endtime = ref('');//结束日期
// 零件表格
const pieceData = ref([]);
let selectPiece = ref([]);//选中的零件计划

//计划字段 
const planColumns = [{
  label: "工号",
  prop: "momjobnumber",
}, {
  label: "部件图号",
  prop: "mompartdrawingno",
}, {
  label: "管圈图号",
  prop: "momcomponentdrawingno",
}, {
  label: "元件图号",
  prop: "momnonumber",
}, {
  label: "连续管段",
  prop: "nos",
}, {
  label: "需求量",
  prop: "requirement",
}, {
  label: "已排产量",
  prop: "mompublicscheduledproduction",
}, {
  label: "待排产量",
  prop: "momunpublicscheduledproduction",
}, {
  label: "本次排产量",
  prop: "quantity",
  slot: "want_num"
}, {
  label: "开始日期",
  prop: "starttime",
  slot: "star_date",
  width: 200,
}, {
  label: "结束日期",
  prop: "endtime",
  slot: "end_date",
  width: 200,
},]
// 计划预览表格
let planQty = ref<{ [x: string]: number[] }>({});// 数量校验 id:number
let planData = ref<{ [x: string]: any }[]>([]);
let selectPlan = ref([]);//选中的计划
let planLoading = ref(false);// 计划loading

let chanxianTxt = ref('');//编辑计划

/* 3.事件函数 =》=》=》=》=》=》 */
// 初始化
function init(row: any) {
  const { id } = row;
  $get(`/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/commonSectionData/${id}`).then((res) => {
    planData.value = res.data;
    planData.value.forEach((item: any) => {
      item.quantity = item.momunpublicscheduledproduction;
      item.endtime = '';
      item.starttime = '';
      item.showtime = false; // 直接使用date-picker 会出现卡顿
      item.momproductionorderid = row.momproductionorderid;//生产订单id
    });
    visible.value = true;
  })
}

// 关闭
function reset() {
  partTree.value = [];
  planData.value = [];
  pieceData.value = [];
  chanxian.value = "";
  chanxianTxt.value = '';
  selectPlan.value = [];
  selectPiece.value = [];
  classInfo.value = null;
  visible.value = false;
  planQty.value = {};
  filterText.value = "";
}
// 关闭提示
function handleClose(done: Function) {
  ElMessageBox.confirm("内容尚未保存，确认关闭？", '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  })
    .then(() => {
      reset();
      done();
    })
    .catch(() => { });
}


/* 4.功能按钮函数 =》=》=》=》=》=》*/

// 提交
async function submit() {
  let arr = selectPlan.value.map((item: any) => {
    return {
      //父级弹窗未使用字段
      "momlength": null,
      "momatypeofsteel": null,
      "momdischargelength": null,
      "mombatchproductionorderid": null,
      "momproductionorderid": item.momproductionorderid,//生产订单分批id
      "spelling": item.spellingpreview,//拼法
      "spellingid": item.id,//拼法id
      "momspellingdetailids": item.momspellingdetailids,//拼法详情id
      "nos": item.nos,//连续管段
      // 父级弹窗使用字段
      "id": uuidv4(),
      "momisfullturn": item.momisfullturn,//共用排产
      "jobnumber": item.momjobnumber,
      "partnumber": item.mompartdrawingno,
      "spellingpreview": item.spellingpreview,//拼法预览
      "scheduleproduction": item.momunpublicscheduledproduction,//待排产量
      "scheduledproduction": item.mompublicscheduledproduction,//已排产量
      "requirement": item.requirement,//需求量
      "tubecoilnumber": item.momcomponentdrawingno, // 管圈图号
      "tubecoilno": item.momnonumber,//元件图号
      "quantity": item.quantity,//本次排产量
      "starttime": item.starttime,//开始日期
      "endtime": item.endtime,//结束日期
      "momblankingid": item.mompljlbid //落料单id
    }
  })
  ElNotification({
    title: '提示',
    message: '添加成功',
    type: 'success',
  })
  emit("submit", arr);
  reset();
  visible.value = false;
}
// 批量编辑
function edits() {
  selectPlan.value.forEach((item: any) => {
    item.endtime = endtime.value;
  })
}

/* ✨  默认执行函数*/
defineExpose({
  init,
})

watch(filterText, (val) => {
  treeRef.value!.filter(val)
})
// 多选改变
function planChange(val: any) {
  selectPlan.value = val;
}


</script>
<style scoped lang="scss">
.dialog-body {
  text-align: left;
}

h4 {
  margin-bottom: 0;
}

.fx-group {
  padding-bottom: 5px;
}
</style>