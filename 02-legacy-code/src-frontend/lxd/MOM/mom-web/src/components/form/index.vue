<template>
  <div class="v-formbox" :class="{'hide-anima':collapse}">
    <el-form :model="formData" :label-width="LabelWidth" class="fx-s-c fx-warp v-form" ref="VForm" 
    @submit.native.prevent>
      <el-row style="width: 100%;">
        <el-col :xl="5" :lg="item.span?item.span:5" :md="6" :sm="6" :xs="8" v-for="(item) in fieldConf" class="form-col-item">
          <el-form-item  :label="item.label" :prop="item.prop">
            <!-- 自定义插槽 -->
            <template v-if="item.slot" #default="scope">
              <slot :name="item.slot" :scope="scope"></slot>
            </template>
            <!-- 下拉选择 -->
            <template v-else-if="item.type === 'select'" #default>
              <el-select
                v-model="formData[item.prop]"
                :placeholder="item.label"
                clearable
                class="default-input"
                style="width: 100%;"
              >
                <el-option
                  v-for="opt in item.options"
                  :key="opt.value"
                  :label="opt.label"
                  :value="opt.value"
                />
              </el-select>
            </template>
            <!-- 日期 -->
            <template v-else-if="item.type === 'date'" #default>
              <el-date-picker
                v-model="formData[item.prop]"
                type="date"
                :placeholder="item.label"
                value-format="YYYY-MM-DD"
                clearable
                class="default-input"
                style="width: 100%;"
              />
            </template>
            <!-- 普通 input -->
            <template v-else #default>
              <el-input clearable v-model="formData[item.prop]" :placeholder="item.label" class="default-input"
                @keyup.enter.native="Submit"></el-input>
            </template>
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>

    <div class="mg-btm">
      <el-row class="fx-e-s fx-group mg-btm" >
        <el-button style="color: #fff;" :color="__primary" @click="Submit" size="small">查询</el-button>
        <button class="btn btn-icon fx-c-c btn-secondary" title="重置" @click="Reset">
          <span class="icon iconfont">&#xe60e;</span>
        </button>
        <span style="margin:0 8px;color: #c4c2c2;">|</span>
        <el-button type="" link @click="collapse=!collapse">
          <span class="icon-group-packup ng-star-inserted" style="transition: 0.5s ease;" :class="{'rotate-anima':collapse}"
           :title="collapse?'展开':'收起'"><span class="f-icon f-icon-packup"></span>
          </span>
        </el-button>
      </el-row>
      <el-row justify="end">
        <slot name="actions"></slot>
      </el-row>
    </div>
  </div>
</template>
   
<script lang="ts" setup>
import { ref, type PropType } from "vue";
import { getTheme } from "@/utils/tool";
import type { FormFieldConf } from "./types";
const{ __primary }=getTheme()
const VForm = ref();
/*
  ✨ 说明：组件主要用于列表上方的筛选
  点击筛选按钮和重置都会触发父组件提供的 submit 方法
*/
defineProps({
  LabelWidth: { type: String, default: () => '100px' },
  formData: { type: Object, required: true }, // 数据
  fieldConf: {
    type: Array as PropType<FormFieldConf[]>,
    required: true,
  },
  line:{ type: Boolean ,default:false }, // 行内模式
})

const emit = defineEmits<{
  (event: 'submit'): void,
  // (event: '@update:page-size', val: number): void,
}>()

let collapse = ref(false);//是否折叠

// 提交
function Submit() {
  emit("submit")
}
// 重置
function Reset() { 
  VForm.value.resetFields()/* 访问ref的属性等也需要加value */
  emit("submit")
} 
</script>
   
<style lang="scss" scoped>

.rotate-anima{
  transform: rotate(180deg);
}
.v-formbox{
  width: 100%;
  display: grid;
  grid-template-columns: 1fr 180px;
  grid-template-rows: 1fr ;
  transition: 0.3s;
  overflow: hidden;
  will-change: height;
  max-height: 400px;

  .mg-btm{
    margin-bottom: 12px;
  }
  &.hide-anima{
    max-height: 40px;
  }
  .el-form-item{
    margin-bottom: 12px;
  }
}

</style>