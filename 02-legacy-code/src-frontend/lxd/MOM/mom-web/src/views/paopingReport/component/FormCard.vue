<template>
  <el-dialog v-model="visible" title="上料信息" width="85%" top="5vh" :before-close="cancel" style="overflow-x: auto;">

    <!-- 功能按钮 -->
    <el-row :gutter="30" style="padding-bottom: 10px;">
      <el-col :span="24">
        <el-form :model="formData" inline style="text-align: left;" ref="ruleFormRef">
          <el-form-item prop="selections" label="接长形式：" style="width: 85%;" :rules="selectRule">
            <el-select v-model="formData.selections" multiple value-key="id" style="width: 100%;">
              <el-option v-for="item in queryData.form" :value="item" :label="item.form">{{ item.form }}</el-option>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="loadData">查 询</el-button>
          </el-form-item>
        </el-form>
      </el-col>
    </el-row>
    <el-divider style="margin-top: 0;"></el-divider>
    <el-row :gutter="30">
      <el-col :span="24">
        <!-- 表格 -->
        <el-table :data="tableData" border size="large" :header-cell-style="tableHeaderColor" height="400">
          <el-table-column type="index" label="序号" width="64" align="center"></el-table-column>

          <el-table-column label="工号" property="momjobnumber" align="center" show-overflow-tooltip></el-table-column>
          <el-table-column label="部件图号" property="mompartsdrawingnumber" align="center"
            show-overflow-tooltip></el-table-column>
          <el-table-column label="零件图号" property="momcomponentdrawingno" align="center"
            show-overflow-tooltip></el-table-column>
          <el-table-column label="接长形式" property="extensionform" align="center" show-overflow-tooltip></el-table-column>
          <el-table-column label="长度" property="momlength" align="center" show-overflow-tooltip></el-table-column>
          <el-table-column label="数量" property="momnumber" align="center" show-overflow-tooltip></el-table-column>
        </el-table>
      </el-col>
    </el-row>

    <!-- 底部按钮 -->
    <template #footer>
      <el-row justify="space-around" class="btn-group">
        <el-button style="margin-left: auto;" @click="reset">取消</el-button>
        <el-button type="primary" @click="submit">确认上料</el-button>
      </el-row>
    </template>

  </el-dialog>
</template>

<script lang="ts" setup>
/* ✨ 仅查询系统用户组织，该组件暂已弃用 */
import { $post } from "@/utils/request";
import { ElNotification, FormInstance, FormItemRule } from "element-plus";
import { reactive, ref } from "vue";

/* 特殊属性 */
const emit = defineEmits<{
  (event: 'submit'): void,
}>();

const ruleFormRef = ref<FormInstance>()

const tableHeaderColor = {
  'backgroundColor': '#F4F4F4',
  "color": "rgba(0, 0, 0, .75)",
  "font-weight": "600",
  'font-size': '14px'
}

/* ✨ 变量声明 */
// 弹窗显示
let visible = ref(false);
// 接长信息,父组件传参
let queryData = reactive<{
  qty: number,
  bid: string,
  form: any[],
}>({
  qty: 0, // 上料数量
  bid: "", // 拼法id
  form: [], // 接长信息
});

// 表单
let formData = reactive<{ selections: { id: string, momnumber: string, form: string }[] }>({
  selections: []
})
const selectRule: FormItemRule = { required: true, message: "请选择接长形式", trigger: "blur" };

let tableData = ref<any[]>([]);//列表
let multipleSelection = ref<any[]>([]);//选择结果

/* ✨ 功能函数 */
// 加载数据
const loadData = async () => {
  await ruleFormRef.value?.validate((valid, fields) => {
    if (valid) {
      $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/checkFeeding", {
        ids: formData.selections.map((item) => item.id),
        qty: queryData.qty,
      }, {}).then((res) => {
        tableData.value = res.data;
      })
    }
  })
}
// 初始化
function init(forminfo: { formid: string, qty: number, form: string, momnumber: string, bid: string } /* 接长信息 */) {
  queryData.qty = forminfo.qty;
  queryData.bid = forminfo.bid;
  let formid = forminfo.formid.split(",");
  let formarr = forminfo.form.split(",");
  let momnumberarr = forminfo.momnumber.split(",");
  formid.forEach((id: any, i: number) => {
    queryData.form.push({
      id,
      form: formarr[i],
      momnumber: momnumberarr[i],
    })
  });
  visible.value = true;
}

/* ✨ 默认执行函数 */
// 关闭
function cancel() {
  reset();
}
// 重置
function reset() {
  multipleSelection.value = [];
  queryData.form = [];
  tableData.value = [];
  formData.selections = [];
  visible.value = false;
}
// 弹窗确认
function submit() {
  let msg = "", sum = 0;
  tableData.value.forEach((a) => { sum += a.momnumber });
  if (tableData.value.length === 0) {
    msg += "无上料信息！";
  }
  if (sum < queryData.qty) {
    msg += `上料数量不足${queryData.qty}`;
  }
  if (msg) {
    return ElNotification.warning(msg);
  }
  $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/saveFeeding", {
    "bid": queryData.bid,
    "workInProgresses": tableData.value
  }).then((res)=>{
    ElNotification.success("上料成功！");
    visible.value = false;
    emit("submit");
  })
}

/* setup函数 */
defineExpose({
  init,
})
</script>

<style scoped>
.btn-group {
  padding-top: 20px;
}

.btn-tool {
  padding-bottom: 10px;
}
</style>