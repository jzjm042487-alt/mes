<template>
  <div class="card-box fx-fill" style="overflow: auto;" v-infinite-scroll="loadMore" infinite-scroll-distance="55"
    infinite-scroll-delay="600" v-if="props.Data.length" ref="CardBox">
    <el-card v-for="(item, index) in showData" class="card-item" :key="item.index" :body-style="{ 'padding': 0 }"
      @click="clickCard(index)" :class="props.cardClassName(item)">
      <div class="descriptions-header" >
        <span  class="radio-icon"  v-if="showCheck"><i :class="{'radio-c':item.check}"></i></span>
        <slot name="title" :row="item">
          <span class="header-label">{{item.title}}</span>
        </slot>
      </div>
      <!-- 卡片 -->
      <el-descriptions :column="props.column" :border="props.border" :size="small?'small':''" >
        <el-descriptions-item v-for="(field) in (item.children ? props.fieldConf : props.childrenConf)" :label="field.label" :align="field.align"
          :key="field.prop" :span="field.span">
          <span v-if="field.format" style="word-break: break-all;">{{ field.format(item[field.prop], item) }}</span>
          <span v-else-if="field.html" v-html="field.html(item[field.prop], item)"></span>
          <slot v-else-if="field.slot" :name="field.slot" :row="item" :index="index"></slot>
          <span v-else style="word-break: break-all;">{{ item[field.prop] }}</span>
        </el-descriptions-item>
      </el-descriptions>
      <!-- 列表中每个卡片底部附加的内容 #default -->
      <slot :row="item" :index="index"></slot>
      <div v-if="Array.isArray(item.children)" @click.stop="expendClick(item, index)" class="expend-card" :class="{ 'rotate-anima': item.expend }">
        展开<el-icon :size="16" style="transition: 0.5s ease;">
          <CaretTop />
        </el-icon>
      </div>
    </el-card>
    <van-back-top bottom="0.5rem" :class="{'hide':!props.showBack}"/>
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
  ✨ 说明：listCard 组件的的树状展开列表
*/
import { ref, computed, watch } from 'vue';
type filedType = {
  prop: string,//展示该字段
  label: string,//字段的名称
  format?: Function,//字段的简单格式化函数，自带两个参数1.该字段值 2.该卡片数据 请返回一个字符串
  span?: number,//占用多少行，需要绑定column后使用
  html?: Function,//自定义html模板，自带两个参数1.该字段值 2.该卡片数据，请返回一个HTML模板
  align?: string,//menu值: left center right
  slot?: string,//自定义slot模板，自带两个参数1.该卡片数据 2.该卡片索引
};

const props = defineProps({
  Data: { type: Array<any>, required: true },
  fieldConf: {
    // 卡片上展示的内容设置
    type: Array<filedType>, required: true
  },
  childrenConf: {
    // 树状结构的子节点设置
    type: Array<filedType>, required: true
  },
  showCheck: { type: Boolean ,default: false },
  border: { type: Boolean },
  small: { type: Boolean },
  showBack: { type: Boolean, default: true },//是否显示返回顶部按钮
  column: { type: Number, default: () => 1 },//卡片分为几列。fieldConf设置span属性控制该字段占用多少列
  cardClassName: { type: Function, default: (item:any) => item.children? '':'warning' },//类名函数，控制动态的类名后在common.css中仿造 .green 设置样式即可
})

const emit = defineEmits<{
  (event: 'clickCard', obj: object, i?: number): void,
  (event: 'getChildren', obj: any, i: number): void,
}>()
// 展示的数据
let showData = computed(() => {
  return props.Data.slice(0, dataLen.value);
});
// DOM
let CardBox = ref();

/* 变量 */
const dataLen = ref(0);//展示的数据条数
let loadText = ref(true);

/* 函数 */

//点击展开
function expendClick(row: any, index: number) {
  emit("getChildren", row, index)
}
// 卡片点击
function clickCard(i: number) {
  emit("clickCard", props.Data[i], i)
}
// 滚动到底部加载更多  
function loadMore() {
  if (props.Data.length > dataLen.value) {
    loadText.value = true;
    dataLen.value += 10;
  } else {
    loadText.value = false;
    return;
  }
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
  margin: 15px 10px;
}

.empty {
  display: block;
  color: #969799;
  font-size: 14px;
  line-height: 50px;
}

.el-card {
  overflow: hidden;
  border-radius: 10px
}

.card-box {
  background-color: #fafafa;
}

.load-text {
  padding: 50px 5px 100px 5px;
}

.load-text>span {
  font-size: 14px;
}

.descriptions-header{
	padding: 16px 0px 4px 15px;
	display: flex;
	align-items: center;
  position: relative;
}
.expend-card {
  background-color: #cfcfcf;
}
.radio-icon{
	width: 14px;
	height: 14px;
  border-radius: 2px;
  margin-right: 5px;
	border: #666 1px solid;
	box-sizing: border-box;
	display: flex;
	justify-content: center;
	align-items: center;
	background-color: #fff;
  position: absolute;
  top: 4px;
  left: 4px;
}
.radio-c{
	display: block;
	width: 7px;
	height: 7px;
  border-radius: 1px;
	background-color: var(--igix-btn);
}
.radio-index{
	display: block;
  font-weight: bold;
	padding: 0 4px 0 4px;
}
.header-label{
	font-size: 16px;
	line-height: 16px;
	color: #fa4448;
	font-weight: bold;
	text-align: left;
	flex: 1;
}

.rotate-anima {
  color: #f60;
}
.rotate-anima .el-icon{
  transform: rotate(180deg);
}
</style>