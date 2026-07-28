<template>
  <!-- <el-row class="fx-e-c fx-group mg-btm">
    <el-button style="color: #fff;" :color="__primary" @click="Submit">筛选</el-button>
    <button class="btn btn-icon fx-c-c btn-secondary" title="重置" @click="Reset">
      <span class="icon iconfont">&#xe6b1;</span>
    </button>
  </el-row> -->
  <el-form :model="formData" :label-width="LabelWidth" class="fx fx-warp" ref="VForm" :rules="formRules">
    <el-form-item v-for="(item, index) in fieldConf" :key="index" :label="item.label" :prop="item.prop">
      <!-- 其他输入类型 -->
      <template v-if="item.slot" #default="{ row }">
        <slot :name="item.slot" :row="row"></slot>
      </template>
      <!-- 普通input -->
      <template #default="scope" v-else>
        <el-input clearable v-model="formData[item.prop]" :placeholder="item.label" style="width: 200px"
          @keyup.enter.native="Submit"></el-input>
      </template>
    </el-form-item>
    <el-form-item style="margin-left:auto;margin-right:15px;">
      <el-button style="color: #fff;" :color="__primary" type="" @click="Submit" >筛选</el-button>
      <el-button type=""  @click="Reset">重置</el-button>
    </el-form-item>
  </el-form>
</template>
   
<script lang="ts" setup>
import { ref } from "vue";
import { getTheme } from "@/utils/tool";
const{ __primary }=getTheme()
const VForm = ref();
// using Object syntax
defineProps({
  LabelWidth: { type: String, default: () => '100px' },
  formData: { type: Object, required: true }, // 数据
  fieldConf: { type: Array<{ prop: string,  label: string,  slot?: string, }>,  required: true }, //字段
  formRules:{ type: Object, default: () => {} }
})

const emit = defineEmits<{
  (event: 'submit'): void,
  // (event: '@update:page-size', val: number): void,
}>()
// 提交
function Submit() {
  VForm.value.validate((valid: boolean, fields: any) => {
    if (valid) {
      console.log('submit!')
      emit("submit")
    } else {
      console.log('error submit!', fields)
    }
  })
}
// 重置
function Reset() { 
  VForm.value.resetFields()/* 访问ref的属性等也需要加value */
  emit("submit")
} 
</script>
   
<style lang="" scoped>
</style>