<template>
  <el-dialog v-model="visible" title="计划下发" draggable :append-to-body="false" width="90%" :before-close="closeTip"
    top="3vh">
    <!-- 主体表格 -->
    <div class="dialog-body">
      <el-divider content-position="left" style="margin-top: 10px;">
        <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
        <span>工位</span></el-divider>
      <el-form :model="headData" inline>
        <el-form-item label="工位：" prop="lineinfo" :rules="[{ required: true, message: '请选择工位', trigger: 'blur' }]">
          <el-select v-model="headData.lineinfo" placeholder="工位选择" filterable style="width: 100%;" value-key="uid">
            <el-option v-for="item in worknameOpt" :label="item.momequipmentname" :value="item"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="派工数量：" :rules="validateNumber" prop="distributionQty">
          <el-input v-model="headData.distributionQty" placeholder="数量" type="number" min="0"></el-input>
        </el-form-item>
        <el-form-item label="正反焊：">
          <el-radio-group v-model="headData.momweldtype">
            <el-radio label="0" border>正焊</el-radio>
            <el-radio label="1" border>反焊</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="是否整圈：">
          <el-radio-group v-model="headData.fullTurn" @change="fullTurnClick">
            <el-radio label="1" border>是</el-radio>
            <el-radio label="0" border>否</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="是否补焊：">
          <el-radio-group v-model="headData.momRepairWeld">
            <el-radio label="1" border>是</el-radio>
            <el-radio label="0" border>否</el-radio>
          </el-radio-group>
        </el-form-item>

      </el-form>

      <!-- 分割线 -->
      <div class="edit-table fx-col">
        <!-- 表头功能栏 -->
        <el-divider content-position="left" style="margin-top: 10px;">
          <span class="f-title-icon f-text-orna-manage"><i class="f-icon f-icon-page-title-administer"></i></span>
          <span>计划</span></el-divider>
        <!-- 表格主体 -->
        <VTable isType="default" :columns="(Columns as any)" :table-data="tableData" ref="PLANTABLE"
          @selection-change="selectionChange">
          <!-- 使用下划线间隔命名slot方便搜索 -->
           <template #iselbow_slot="{row}">
             <el-tag type="" v-if="row.iselbow == '1'" effect="dark">是</el-tag>
              <span v-else>否</span>
           </template>
        </VTable>
      </div>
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
import { getTheme, } from "@/utils/tool";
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
  return selections.value.length < 1;
})

// 校验
const validateNumber = [
  {
    validator: function (rule: any, value: string, callback: Function) {
      if (/[-+\.]/g.test(value)) {
        callback(new Error('只能输入大于零的整数'));
      } else {
        callback();
      }
    }, message: '只能输入大于零的整数', trigger: 'change'
  },
  { required: true, message: '请输入派工数量', trigger: 'blur' }
];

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
  momRepairWeld: "0",
})
// 工位下拉 
const worknameOpt = ref<any[]>([]);
// 表格
const Columns = [
  {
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
    label:"是否手弯",
    prop:"iselbow",
    slot:"iselbow_slot"
  } 
  ,{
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
//选中行
let selections = ref<any[]>([]);

/* ✨ 3.事件函数 */

function selectionChange(arr: any[]) {
  selections.value = arr;
}
// 自动全选
function fullTurnClick(val: string) {
  if (val === "1" && selections.value.length !== tableData.value.length) {
    const reg = new RegExp(/\+/, "g");
    if (!selections.value.some((item: any) => reg.test(item.nos))) {
      PLANTABLE.value.allSelection();
      selections.value = tableData.value;
    }
  } else if (val === "0") {
    PLANTABLE.value.clearSelection();
    selections.value = [];
  }
}
//获取工位
function getWorkOpt() {
  $post('/api/dgmompt/dgmomgl/v1.0/MachineWelding/getMachineWeldingDeviceData/' + headData.mommachineweldtype, {}).then((res) => {
    worknameOpt.value = res.data;
  }).catch((err) => {
    ElMessage.error("获取工位失败")
  })
}
/* ✨ 4.功能按钮函数 */

// 保存
function submit() {
  let msg: string = '';
  if (Number(headData.distributionQty) < 1) {
    msg += `派发数量错误；`;
  }
  if (!headData.lineinfo.uid) {
    msg += `未选择工位;`;
  }
  // selections.value.some((item) => {
  //   if ((Number(headData.distributionQty) > item.planqty - item.hasdispatchedqty)&&!item.length.includes("+")) {
  //     return msg += '派工数量超出设计数量；';
  //   }
  // })
  // 判断连续
  let flag: boolean | undefined = false;
  if (selections.value.length === 1) {
    // 单个管段
    msg += `单管段不允许派发;`;
    // flag = tableData.value.length !== 1;
  } else if (msg === '') {
    // 多个管段
    const nos: string[] = selections.value.map((item) => item.nos).join("+").split("+").sort((a, b) => Number(a) - Number(b)) || [];
    // 先排好顺序，在校验是否是等差数列
    let diff = 0;
    flag = nos.some((nos: any, i: number) => {
      if (i === 0) {
        diff = nos * 1 - i;
      }
      return diff !== nos * 1 - i;
    })
    // 是否整圈
    if (!flag) {
      const isFull = (nos[0] === tableData.value[0].no && nos[nos.length - 1] === tableData.value[tableData.value.length - 1].no) ? '1' : '0';
      headData.fullTurn = isFull;
    }
    if (flag) { msg += '管段重复或不相邻；' };
  }
  if (msg) {
    ElNotification({
      title: '提示',
      message: msg,
      type: 'warning',
    })
    return;
  }
  let query: any = {
    spellings: selections.value.sort((a, b) => a.index - b.index),
    mommachineweldtype: headData.mommachineweldtype,
    lineId: headData.lineinfo.id,
  };
  Object.assign(query, headData);
  $post('/api/dgmompt/dgmomgl/v1.0/MachineWelding/saveData', query).then((res: any) => {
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
  $post("/api/dgmompt/dgmomgl/v1.0/MachineWelding/getMachineWeldingSpellingData", { mommachineweldtype: headData.mommachineweldtype, pfid: row.pfid })
    .then((res) => {
      tableData.value = res.data;
      tableData.value.forEach((element, index) => {
        element.index = index;
        element.momworkshopld = row.momworkshopld;
      });
      visible.value = true;
      getWorkOpt();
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
  selections.value = [];
  Object.assign(headData, {
    lineinfo: {},
    distributionQty: "",
    momweldtype: "0",
    lid: "",
    pid: "",
    pfid: "",
    tubecoilno: "",
    fullTurn: "0",
    momRepairWeld: "0",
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