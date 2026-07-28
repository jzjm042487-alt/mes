<template>
  <el-dialog v-model="visible" width="600px" title="补报" :before-close="handleClose">
    <div class="fx-col">
      <el-form :model="formData" ref="ruleFrom" :rules="rules" label-width="90px">
        <el-form-item label="申请人:" prop="userName">
          {{ formData.userName }}
        </el-form-item>

        <el-row>
          <el-col :span="12">
            <el-form-item label="焊接方向:" prop="momweldtype">
              <el-select v-model="formData.momweldtype" placeholder="请选择" :disabled="true">
                <el-option value="0" label="正焊"></el-option>
                <el-option value="1" label="反焊"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="产线:" prop="productionline">
              {{ formData.productionline }}
            </el-form-item>
          </el-col>
        </el-row>


        <el-row>
          <el-col :span="12">
            <el-form-item label="头码:" prop="tm">
              <el-input v-model="formData.tm" placeholder="头码"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="尾码:" prop="wm">
              <el-input v-model="formData.wm" placeholder="尾码"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="补报原因:" prop="bbyy">
          <el-input v-model="formData.bbyy" placeholder="补报原因" type="textarea" autosize></el-input>
        </el-form-item>

      </el-form>
    </div>
    <!-- 底部按钮 -->
    <template #footer>
      <div class="fx-e-c">
        <el-button type="primary" @click="submitForm">提 交</el-button>
        <el-button @click="handleClose">关 闭</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang='ts' setup>
import { ref, reactive } from 'vue';
import { $post } from '@/utils/request';
import { parseTime } from '@/utils/tool';
import { ElNotification, FormRules } from 'element-plus';
import { getInfo } from '@/api';


const ruleFrom = ref();
const formData = reactive<{ [key: string]: any }>({
  jobnumber: '', //工号
  partdrawingnumber: '', //部件图号
  bbyy: '', //补报原因
  tm: '', //头码
  wm: '', //尾码
  userName: '', //报工人员
  userid: '', //报工人员ID
  momweldtype: '', //焊接类型  0 正焊 1 反焊
  productionline: '', //产线
  momproductionlinesid: '', //产线id
});
let visible = ref(false);
const rules = reactive<FormRules>({
  tm: [
    {
      required: true,
      message: '头码不能为空',
      trigger: 'blur',
    },
  ],
  wm: [
    {
      required: true,
      message: '尾码不能为空',
      trigger: 'blur',
    },
  ],
  bbyy: [
    {
      required: true,
      message: '补报原因不能为空',
      trigger: 'blur',
    },
  ],
})

/* ✨ 功能函数 */
// 初始化
function init(row: any) {
  Object.assign(formData, row);
  getInfo().then((res) => {
    formData.userName = res.userInfo.name;
    formData.userid = res.userInfo.id;
    visible.value = true;
  });
}

// 102补报
function handleReport(row: any) {
  $post('/api/dgmompt/dgmomgl/v1.0/mom/ExtensionPlan/scadaReportWorkToMomBb', {
    "order_id": formData.momDispatchingDetailOrderId,//派工单明细id
    "plan_id": formData.jid,//接长计划id
    "num": 1,//报工数量
    "line_id": formData.momproductionlinesid,//产线id
    "endtime": parseTime(new Date(), '{y}/{m}/{d} {h}:{i}:{s}'),//报工时间
    "barcode": formData.tm + "," + formData.wm,//头码/尾码
    "task_id": formData.momBatchProductionOrderId, //分批订单id
    "peportingworkerid": formData.userid, // 报工人员ID
    "part_drawing_no": formData.partdrawingnumber, // 部件图号
    "drawingnum": formData.componentdrawingno + "/" + formData.jhno, // 零件图号/元件号
    "weldingdirection": formData.momweldtype, // 焊接方向
    "part_no": formData.jobnumber, // 工号
    "bbyy": formData.bbyy, // 补报原因
  }).then((res) => {
    ElNotification.success({
      title: '系统提示',
      message: '补报成功',
      duration: 2000,
    })
  })
}
/* ✨ 默认函数 */
async function submitForm() {
  await ruleFrom.value.validate((valid: any, fields: any) => {
    if (valid) {
      handleReport(formData);

    }
  });
}


// 关闭
function reset() {
  visible.value = false;
}
// 关闭提示
function handleClose(done: Function) {
  reset();
}

defineExpose({
  init,
})
</script>

<style scoped>
.el-form-item {
  font-weight: bold;
}
</style>