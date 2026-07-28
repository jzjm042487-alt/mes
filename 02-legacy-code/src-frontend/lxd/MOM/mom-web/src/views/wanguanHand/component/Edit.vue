<template>
  <el-dialog v-model="visible" title="计划下发" draggable :append-to-body="false" width="90%" :before-close="closeTip"
    top="3vh">
    <!-- 主体表格 -->
    <div class="dialog-body">

      <!-- 分割线 -->
      <div class="edit-table fx-col">
        <!-- 表头功能栏 -->
        <el-divider content-position="left" style="margin-top: 10px;">
          <span class="f-title-icon f-text-orna-manage"><i class="f-icon f-icon-page-title-administer"></i></span>
          <span>计划</span></el-divider>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData" ref="PLANTABLE">
          <!-- 使用下划线间隔命名slot方便搜索 -->
          <template #handbend_slot="{ row }">
            <el-switch v-model="row.momishandbend" active-text="机弯" inactive-text="手弯" active-value="机弯"
              inactive-value="手弯" inline-prompt style="--el-switch-off-color: #13ce66"></el-switch>
          </template>
        </VTable>
      </div>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="submit">确 认</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { reactive, ref } from 'vue';
import { getTheme, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VTable from "@/components/table/index.vue";
import { $post, } from '@/utils/request';
import { ElMessageBox, ElNotification, } from 'element-plus';
/* ✨ 1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit'): void,
}>()


const PLANTABLE = ref();
/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
// 头部
let headData = reactive({
  mommachineweldtype: 1,// 1手氩 
  lineinfo: { uid: "", id: "" },
  distributionQty: "",
  momweldtype: "0",
  lid: "",
  pid: "",
  pfid: "",
  tubecoilno: "",
  fullTurn: "0",
})
// 表格
const Columns = [
  {
    label: "弯法",
    prop: "momishandbend",
    slot: "handbend_slot"
  }, {
    label: "设计数量",
    prop: "planqty",
    width: 100,
  }, {
    label: "已派数量",
    prop: "hasdispatchedqty",
    width: 100,
  }, {
    label: "库存数量",
    prop: "inventoryqty",
    width: 100,
  }, {
    label: "长度",
    prop: "length",
  }, {
    label: "段号",
    prop: "no",
    width: 100,
  }, {
    label: "连续段号",
    prop: "nos",
  }, {
    label: "左焊口",
    prop: "momleftweld",
  }, {
    label: "右焊口",
    prop: "momrightweld",
  }, {
    label: "材质",
    prop: "material",
    width: 156,
  }, {
    label: "规格",
    prop: "specifications",
    width: 156,
  },
]
//数据
let tableData = ref<any[]>([]);

/* ✨ 3.事件函数 */

/* ✨ 4.功能按钮函数 */

// 保存
function submit() {
  let query: any = {
    spellings: tableData.value,
  };
  $post('/api/dgmompt/dgmomgl/v1.0/ManualElbow/saveManualElbowData', query).then((res: any) => {
    ElNotification({
      title: '提示',
      message: '派发成功',
      type: 'success',
    })
    emit("submit");
    reset();
  })
}
// 批量下发

/* ✨ 5.默认执行函数 */


// 初始化
function init(row: {
  pfid: string,
  lid: string,
  pid: string,
  momworkshopld: string,
  tubecoilno: string,
}) {
  Object.assign(headData, row);
  $post("/api/dgmompt/dgmomgl/v1.0/ManualElbow/getManualElbowSpellingData", { pfid: row.pfid })
    .then((res) => {
      tableData.value = res.data;
      tableData.value.forEach((element) => {
        element.momworkshopld = row.momworkshopld;
        element.momishandbend = element.momishandbend || "机弯";
      });
      visible.value = true;
    })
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
  Object.assign(headData, {
    lineinfo: {},
    distributionQty: "",
    momweldtype: "0",
    lid: "",
    pid: "",
    pfid: "",
    tubecoilno: "",
    fullTurn: "0",
  })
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

.dialog-body {
  text-align: left;
}

.fx-group {
  padding-bottom: 5px;
}

.edit-table {
  height: 55vh;
  min-height: auto;
}
</style>