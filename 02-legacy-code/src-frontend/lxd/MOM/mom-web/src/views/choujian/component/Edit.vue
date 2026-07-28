<template>
  <el-dialog v-model="visible" title="抽检比例维护" draggable :append-to-body="false" width="700px" :before-close="closeTip"
    center>
    <!-- 主体 -->
    <div class="edit-table fx-col" style="min-height: 40vh;">
      <el-form :model="formData" ref="ruleFrom" :rules="rules"  label-width="90px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="工序:" prop="momprocessid">
              <el-select v-model="formData.momprocess" filterable :loading="loading" value-key="id" @change="setContent" placeholder="请选择">
                <el-option v-for="item in gxOpt" :label="item.momprocessname" :value="item"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工序编码:" prop="momprocesscode">
              <el-input v-model="formData.momprocesscode" placeholder="请输入编码" readonly ></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="工序内容:" prop="momprocesscontent">
          <el-input v-model="formData.momprocesscontent" type="textarea" :rows="2" clearable readonly 
            placeholder="请输入内容"></el-input>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="生效车间:" prop="momfactoryid">
              <el-select v-model="formData.momfactoryid" filterable :loading="loading" placeholder="请选择">
                <el-option v-for="item in cjOpt" :label="item.momfactoryshortname" :value="item.id"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="抽检比例:" prop="momsamplingratio">
              <el-input v-model="formData.momsamplingratio" placeholder="请输入数字" type="number"></el-input>
            </el-form-item>
          </el-col>
        </el-row>


      </el-form>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="submitForm">保存</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { reactive, ref } from 'vue';
import { getTheme, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import { $post, } from '@/utils/request';
import { ElMessageBox, ElNotification, FormRules } from 'element-plus';
/* ✨ 1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit'): void,
}>()

/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
let loading = ref(false);
let modalType = ref(0); // 0 新增  1 修改
const ruleFrom = ref();
// 头部
let formData = reactive({
  "id": "",
  "momprocess": { id: '', momprocessname: '' },
  "momprocessid": "",//工序id
  "momprocessname": "",//工序名称
  "momprocesscode": "",//工序编码
  "momfactoryid": "",//车间id
  "momsamplingratio": '',// 抽检比例
  "momprocesscontent": '',
})
const rules = reactive<FormRules>({
  momprocessid: [
    {
      required: true,
      message: '请选择工序',
      trigger: 'blur',
    },
  ],
  momfactoryid: [
    {
      required: true,
      message: '请选择车间',
      trigger: 'blur',
    },
  ],
  momprocesscode: [
    {
      required: true,
      message: '请输入工序编码',
      trigger: 'blur',
    },
  ],
  momsamplingratio: [
    {
      required: true,
      message: '请输入数字',
      trigger: 'blur',
    },
    {
      required: true,
      message: '请输入正整数',
      trigger: 'blur',
      pattern: /^\+?[1-9]\d*$/
    },
  ],
})

let gxOpt = ref<any[]>([]);//工序下拉
let cjOpt = ref<any[]>([]);//车间下拉

/* ✨ 函数 */

// 新增初始化
async function init() {
  loading.value = true;
  Promise.all([
    $post("/api/dgmompt/dgmomgl/v1.0/SamplingRatioController/queryStandarProcessList", {}),
    $post("/api/dgmompt/dgmomgl/v1.0/SamplingRatioController/queryFactoryList", {}),
  ]).then((res: any[]) => {
    gxOpt.value = res[0].data;
    cjOpt.value = res[1].data;
    loading.value = false;
    visible.value = true;
  })
  return { status: 200 }
}

// 编辑初始化
function Edit(data: any) {
  init().then(() => {
    formData.id = data.id;
    formData.momprocessid = data.momprocessid;
    formData.momfactoryid = data.momfactoryid;
    formData.momprocesscontent = data.momprocesscontent;
    formData.momprocesscode = data.momprocesscode;
    formData.momsamplingratio = data.momsamplingratio;
    formData.momprocess = { id: data.momprocessid, momprocessname: data.momprocessname }
  })

}

// 取消
function reset() {
  ruleFrom.value.resetFields();
  visible.value = false;
}
// 保存
async function submitForm() {
  if (!ruleFrom) return
  formData.momprocessid = formData.momprocess.id;
  formData.momprocessname = formData.momprocess.momprocessname;
  await ruleFrom.value.validate((valid: any, fields: any) => {
    if (valid) {
      let url = modalType.value ? 'SamplingRatioController/updateSamplingRatio' : 'SamplingRatioController/addSamplingRatio';
      $post(`/api/dgmompt/dgmomgl/v1.0/${url}`, formData).then((res) => {
        if (res.status == 200) {
          ElNotification.success('保存成功！');
          reset();
          emit('submit');
        } else {
          ElNotification.error('保存失败！' + res.info);
        }
      })
    } else {
      console.log('error submit!', fields)
    }
  })
}

//设置工序内容、编码
function setContent(item:any) {
  if (Object.prototype.hasOwnProperty.call(item, 'momprocesscontent')) {
    formData.momprocesscontent = item['momprocesscontent'];
    formData.momprocesscode = item['momprocesscode'];
  }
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

defineExpose({
  init,
  Edit,
})
</script>
<style scoped>
.table-box {
  height: 400px;
}
</style>