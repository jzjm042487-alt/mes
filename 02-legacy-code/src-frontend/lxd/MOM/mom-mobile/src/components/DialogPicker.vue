<template>
  <div class="filter-item fx-s-c" :class="{ 'is-mask-mode': isMask }" id="DialogPicker">
    <div class="select-mask" @click="init" :class="{ 'mask-width': props.icon }"></div>
    <el-input size="default" v-model="selectVal" :placeholder="title" readonly v-show="!isMask">
      <template #append v-if="props.icon">
        <div @click="loadData" style="color:#409eff ;" class="fx-c-c">
          <el-icon>
            <Search />
          </el-icon>
        </div>
      </template>
      <template #suffix v-else>
        <el-icon>
          <ArrowDown />
        </el-icon>
      </template>
    </el-input>
    <!-- 弹窗等 -->
    <el-dialog v-model="show" width="80%" class="small-modal" :title="props.title" :show-close="false">
      <div class="fx-fill fx-col" v-loading="loading" element-loading-text="加载中...">
        <p class="load-text" style="color: #999;" v-show="nodata">
          <span class="txt">暂无数据</span>
        </p>
        <el-input v-model="keyword" placeholder="关键字筛选" clearable @change="filterData" v-show="filter&&!nodata"
          class="filter-input"></el-input>

        <el-radio-group v-model="radioVal" class="radio-group-col" @change="handleChange"
          v-if="type === 'radio' && !nodata">
          <el-radio v-for="item in filterData" :key="item.value" :label="item.value" :border="true">
            {{ item.label }}
          </el-radio>
        </el-radio-group>
        <el-checkbox-group v-model="checkVal" @change="handleChange" v-else-if="type === 'checkbox' && !nodata"
          class="checkbox-group-col">
          <el-checkbox v-for="item in filterData" :key="item.value" :label="item.value" :border="true">
            {{ item.label }}
          </el-checkbox>
        </el-checkbox-group>
      </div>
      <div slot="footer" class="dialog-footer">
        <div class="fx fx-around" style="margin-top: 15px;">
          <el-button type="" @click="reset" v-show="cancle">清 空</el-button>
          <el-button type="primary" @click="checkOver" :loading="loading">确 定</el-button>
        </div>
      </div>
    </el-dialog>
  </div>
</template>
<script setup lang="ts">
/* ✨ 类似于下拉的弹窗选择器
 注意： 该组件只能识别change事件更新submit，使用for循环渲染该组件时请绑定不同的值 */
import { computed } from "vue";
import { ref } from "vue";

interface itemType {
  value: string,
  label: string
}

const props = defineProps({
  type: { type: String, default: 'radio' },//radio/checkbox
  showLabel: { type: Boolean, default: false },//是否显label名
  icon: { type: Boolean, default: false },//是否显示搜索图标
  title: { type: String, default: '选择器' },
  loading: { type: Boolean, default: false },
  cancle: { type: Boolean, default: true }, // 取消按钮
  listData: { type: Array<itemType>, required: true },
  filter: { type: Boolean, default: false },//是否显示筛选
  isMask: { type: Boolean, default: false },//是否渲染为遮罩
  modelValue: { type: String, required: true ,default: '' }, // 值
})

const emit = defineEmits<{
  (event: 'submit', val: any,label?:any): void, // 必传，选择事件
  (event: 'loadData'): void, // 点击查询事件
  (event: 'init'): void, // 初始化事件
  (event: 'update:modelValue', val: string): void,
}>();

let show = ref(false);//弹窗显隐
const nodata = computed(() => {
  return props.listData.length === 0
})

/* ✨ 变量 */
const radioVal = ref<string>("");
const checkVal = ref<string[]>([]);
const selectVal = computed({
  get: () => { 
    if (props.showLabel) {
      return props.listData.find(item => item.value === props.modelValue)?.label || props.modelValue
    }
    return props.modelValue 
  },
  set: (val: string) => {
    emit('update:modelValue', val)
  }
})
// 筛选
const keyword = ref("");
const filterData = computed((): itemType[] => {
  if (!props.filter || keyword.value.trim() === "") {
    return props.listData;
  } else {
    return props.listData.filter(item => item.label.includes(keyword.value));
  }
})

// 弹窗显隐
const init = () => {
  show.value = true;
  emit("init");
}
/* ✨ 函数 */
function handleChange(val: any) {
  if (props.type === 'radio') {
    show.value = false;
    selectVal.value = val;
    emit("submit", val, props.listData.find(item => item.value === val)?.label);
  } else {
    selectVal.value = val.join(',');
  }
}
// 确认按钮
function checkOver() {
  if (props.type === 'checkbox') {
    emit("submit", checkVal.value, checkVal.value.map(item => props.listData.find(v => v.value === item)?.label));
  }else {
    emit("submit", radioVal.value, props.listData.find(item => item.value === radioVal.value)?.label);
  }
  show.value = false;
}

// 重置
function reset() {
  radioVal.value = "";
  checkVal.value = [];
  selectVal.value = "";
  emit("submit", props.type === 'radio' ? "" : [], props.type === 'radio' ? "" : []);
  show.value = false;
}
// 点击查询
function loadData() {
  emit("loadData");
}

</script>
<style lang="scss">
#DialogPicker {
  .mask-width {
    width: 70%;
  }

  &.filter-input{
    position: relative;
  }

  &.is-mask-mode{
    position: absolute;
    top: 0;
    left: 0;
  }

  .filter-input {
    --el-input-placeholder-color: #f90;
  }

  .load-text {
    width: 100%;
    text-align: center;
  }

  .load-text>.txt {
    font-size: 14px;
  }

  .fx-fill {
    max-height: 55vh;
    min-height: 150px;
    overflow: auto;
  }

  .radio-group-col,
  .checkbox-group-col {
    height: 100%;
    overflow-x: hidden;
    flex-wrap: nowrap;
    overflow-y: auto;
    width: 100%;
    flex-direction: column;
  }

  .radio-group-col .el-radio,
  .checkbox-group-col .el-checkbox {
    margin: 0;
    margin-top: 2px;
    padding: 5px 0 5px 5px;
    width: 100%;
    height: fit-content;
  }

  .radio-group-col .el-radio .el-radio__label,
  .checkbox-group-col .el-checkbox .el-checkbox__label {
    max-width: 90%;
    word-wrap: break-word;
    overflow-wrap: break-word;
    white-space: normal;
  }
}
</style>
