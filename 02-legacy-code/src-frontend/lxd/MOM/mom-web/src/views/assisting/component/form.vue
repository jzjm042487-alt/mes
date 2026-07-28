<template>
  <!-- <el-row class="fx-e-c fx-group mg-btm">
    <el-button style="color: #fff;" :color="__primary" @click="Submit" size="small">筛选</el-button>
    <button class="btn btn-icon fx-c-c btn-secondary" title="重置" @click="Reset">
      <span class="icon iconfont">&#xe6b1;</span>
    </button>
    <span style="margin:0 8px;color: #c4c2c2;">|</span>
    <el-button type="" link @click="collapse=!collapse">
      <span class="icon-group-packup ng-star-inserted" style="transition: 0.5s ease;" :class="{'rotate-anima':collapse}"
       :title="collapse?'展开':'收起'"><span class="f-icon f-icon-packup"></span>
      </span>
    </el-button>
  </el-row> -->
  <el-form :model="formData" :label-width="LabelWidth" class="fx-s-c fx-warp v-form" ref="VForm" :rules="formRules" :class="{'hide-anima':collapse}">
    <el-row style="width: 100%;">
      <el-col :md="6" :sm="8" :xs="12" v-for="(item, index) in fieldConf" :key="index">
        <el-form-item  :label="item.label" :prop="item.prop">
          <!-- 其他输入类型 -->
          <template v-if="item.slot" #default="scope">
            <slot :name="item.slot" :scope="scope"></slot>
          </template>
          <!-- 普通input -->
          <template #default="scope" v-else>
            <el-input clearable v-model="formData[item.prop]" :placeholder="item.label" class="default-input"
              @keyup.enter.native="Submit"></el-input>
          </template>
        </el-form-item>
      </el-col>

      <el-form-item style="margin-left:auto;margin-right:15px;">
        <el-button style="color: #fff;" :color="__primary" type="" @click="Submit" size="small">筛选</el-button>
        <el-button type=""  @click="Reset" size="small">重置</el-button>
      </el-form-item>
    </el-row>
  </el-form>
</template>
   
<script lang="ts" setup>
import { ref } from "vue";
import { getTheme } from "@/utils/tool";
const{ __primary }=getTheme()
const VForm = ref();
/*
  ✨ 说明：组件主要用于列表上方的筛选
  点击筛选按钮和重置都会触发父组件提供的 submit 方法
*/
defineProps({
  LabelWidth: { type: String, default: () => '100px' },
  formData: { type: Object, required: true }, // 数据
  fieldConf: { type: Array<{ prop: string,  label: string,  slot?: string, span?:number }>,  required: true }, //字段
  formRules:{ type: Object, default: () => {} }
})

const emit = defineEmits<{
  (event: 'submit'): void,
  // (event: '@update:page-size', val: number): void,
}>()

let collapse = ref(false);//是否折叠

// 提交
function Submit() {
  VForm.value.validate((valid: boolean, fields: any) => {
    if (valid) {
      emit("submit")
    }
  })
}
// 重置
function Reset() { 
  VForm.value.resetFields()/* 访问ref的属性等也需要加value */
  emit("submit")
} 
</script>
   
<style lang="scss" scoped>
.mg-btm{
  margin-bottom: 10px;
}
.rotate-anima{
  transform: rotate(180deg);
}
.v-form{
  overflow: hidden;
  transition: 0.3s;
  max-height: 400px;
  will-change: height;
}
.hide-anima{
  max-height: 0;
}

</style>