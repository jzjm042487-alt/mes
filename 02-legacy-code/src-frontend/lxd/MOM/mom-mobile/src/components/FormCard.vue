<template>
  <div class="card-box fx-fill" style="overflow: auto;" v-infinite-scroll="loadMore" infinite-scroll-distance="55"
    infinite-scroll-delay="600" v-if="props.Data.length" ref="CardBox">
    <el-card v-for="(item, index) in showData" class="card-item" :key="item.index" :body-style="{ 'padding': 0 }"
      @click="clickCard(item)" :class="props.cardClassName(item)">
      <!-- 卡片 -->
      <el-row class="el-descriptions">
        <span class="close-icon" @click="closeCard(item)" v-if="_showClose(item)">×</span>
        <el-col v-for="(field) in props.fieldConf" :span="field.span||12" :key="field.prop" class="card-col">
          <div v-if="field.slot" class="slot-item">
            <span class="van-field__label">{{ field.label }}</span>
            <slot :name="field.slot" :row="item" :index="index"></slot>
          </div>
          <div v-else-if="!field.type" class="normal">
            <span class="van-field__label">{{ field.label }}</span>
            <span style="word-break: break-all;">{{ field.format ? field.format(item[field.prop], item) : item[field.prop] }}</span>
          </div>
          <van-field v-else-if="field.type === 'number'" v-model.number="item[field.prop]" :label="field.label" @blur="onValChange(item)"
            label-width="auto" clearable class="card-input normal" type="number" @click.stop="() => { clickCard(item, index) }"
            :rules="validatorNum" />
          <van-field v-else v-model="item[field.prop]" :label="field.label" label-width="auto" clearable
            class="card-input normal" @click.stop="() => { clickCard(item, index, field.prop) }" :readonly="field.read" />
        </el-col>
      </el-row>
      <!-- 列表中每个卡片底部附加的内容 #default -->
      <slot :row="item" :index="index"></slot>
      <div :class="{'card-mask':showMask}" style="position: absolute"></div>
    </el-card>
    <slot name="footer">
      <p class="load-text" style="color: #999;">
        <span v-if="loadText">上滑加载更多</span>
        <span v-else="loadText">没有更多数据了</span>
      </p>
    </slot>
  </div>
  <div class="empty" v-else>
    <span>暂无数据</span>
  </div>
</template>

<script setup lang="ts">
/*
  ✨ 说明：这是一个移动端组件；
  父组件必须加display:flex,否则拖拽滚动会失效。应使用fx-col类名，如果是水平排列会直接触发滚动底部加载事件
  默认不分页，使用前端缓存。如进行了分页请在showData中直接 return props.Data
  字段配置组（fieldConf）优先识别插槽，未传type则展示为文本，type==='number'则展示为数字输入框，否则为一般输入框。一般输入框可接收到当前点击的字段
*/
import { ref, computed, watch } from 'vue';
// DOM
let CardBox = ref();

const props = defineProps({
  Data: { type: Array<any>, required: true },
  fieldConf: {
    // 卡片上展示的内容设置
    type: Array<{
      prop: string,//展示该字段
      label: string,//字段的名称
      read?: boolean,//只读
      format?: Function,//字段的简单格式化函数，自带两个参数1.该字段值 2.该卡片数据 请返回一个字符串
      span?: number,//占用多少行，需要绑定column后使用
      html?: Function,//自定义html模板，自带一个参数1.该字段值，请返回一个HTML模板
      align?: string,//menu值: left center right
      type?: string,
      slot?: string, //插槽
    }>, required: true
  },
  border: { type: Boolean },
  small: { type: Boolean },
  showClose: { type: [Boolean,Function], default: false },// 显示关闭图标,为函数时必须返回一个Boolean值
  showMask: { type: Boolean, default: false },// 显示遮罩
  cardClassName: { type: Function, default: () => '' },//类名函数，控制动态的类名后在common.css中仿造 .green 设置样式即可
})

const emit = defineEmits<{
  /* 点击输入框传i，点击number之外的输入框传prop */ 
  (event: 'clickCard', obj: any, i?: number, prop?: string): void,
  (event: 'closeCard', obj: any ): void,
  (event: 'ValChange', val: any ): void,
  (event: 'loadMore', star: number , end: number ): any[],
}>()

// 展示的数据
let showData = computed(() => {
  return props.Data.slice(0, dataLen.value);
});

// 检验数字
const validatorNum = [{ validator: (value: any) => Number(value) >= 0, message: "非法数字" }]

/* 变量 */
const dataLen = ref(10);//展示的数据条数
let loadText = ref(true);

/* 函数 */

// 移除
function closeCard(row: any) {
  row.check = false;
  emit("closeCard",row);
}
// 显示移除
function _showClose(row:any) {
  if (typeof props.showClose === 'function') {
    return props.showClose(row);
  }else{
    return props.showClose;
  }
}
// 卡片点击
function clickCard(row: any, i?: number, prop?: string) {
  emit("clickCard", row, i, prop)
}
// 滚动到底部加载更多  
function loadMore() {
  emit("loadMore", dataLen.value , dataLen.value + 10);
  if (props.Data.length > dataLen.value) {
    loadText.value = true;
    dataLen.value += 10;
  } else {
    loadText.value = false;
    return;
  }
}

// 脱离焦点
function onValChange(item:any) {
  emit("ValChange", item)
}

/* 周期函数 */
// 监听实现重新请求后页面回到顶部
let Data = computed(() => {
  return props.Data;
});
watch(Data, () => {
  if (CardBox.value && CardBox.value.scrollTop) {
    dataLen.value = 10;
    loadText.value = true;
    CardBox.value.scrollTop = 0;
  }
})
</script>

<style scoped>
.card-item {
  position: relative;
  margin: 15px 10px;
}

.empty {
  display: block;
  color: #969799;
  font-size: 14px;
  line-height: 50px;
  width: 100%;
}

.el-card {
  overflow: hidden;
  border-radius: 10px;
}


.load-text {
  padding: 50px 5px 0px 5px;
}

.load-text>span {
  font-size: 14px;
}

.el-descriptions {
  width: 100%;
  position: relative;
  padding-top: 16px;
}

.card-col {
  display: flex;
}

.card-box {
  background-color: transparent;
  padding-bottom: 100px;
}

.close-icon {
  position: absolute;
  top: 0;
  right: 8px;
  font-size: 24px;
  color: rgba(250, 35, 32, 0.959) !important;
}

.van-field__label {
  white-space: wrap;
}

.slot-item{
  padding: 0px 4px 9px 16px;
  display: flex;
  align-items: center;
}
.not-mg .slot-item{
  padding-left: 10px;
}
.normal{
  padding: 0px 4px 9px 16px;
}
.not-mg .normal{
  padding-left: 10px;
}
.slot-item>.van-field__label{
  width: fit-content;
}
.card-mask{
  height: 100%;
  width: 100%;
  z-index: 3;
  top: 0;
  left: 0;
  background-color: rgba(30, 30, 30, 0.1);
}
</style>