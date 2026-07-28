<template>
  <div class="card-box fx-fill" style="overflow: auto;" v-infinite-scroll="loadMore" infinite-scroll-distance="55"
    infinite-scroll-delay="600" v-if="props.Data.length" ref="CardBox" >
    <el-card v-for="(item, index) in showData" class="card-item" :key="item.index" :body-style="{ 'padding': 0 }"
      @click="clickCard(index)" :class="props.cardClassName(item)">
      <!-- 卡片 -->
      <el-descriptions :column="props.column">
        <el-descriptions-item v-for="(field) in props.fieldConf" :label="field.label" :align="field.align"
          :key="field.prop" :span="field.span">
          <span v-if="field.format">{{ field.format(item[field.prop], item) }}</span>
          <span v-else-if="field.html" v-html="field.html(item[field.prop], item)"></span>
          <span v-else>{{ item[field.prop] }}</span>
        </el-descriptions-item>
      </el-descriptions>
      <!-- 列表中每个卡片底部附加的内容 #default -->
      <slot :row="item" :index="index"></slot>
    </el-card>
    <slot name="footer">
      <p class="load-text" style="color: #999;">
        <span v-if="loadText">上滑加载更多</span>
        <span v-else="loadText">没有更多数据了</span>
      </p>
    </slot>
  </div>
  <div class="empty" v-else>
    <van-empty description="暂无数据" />
    <!-- <span>暂无数据</span> -->
  </div>
</template>

<script setup lang="ts">
import { ref , computed ,watch } from 'vue';

const props = defineProps({
  Data: { type: Array<any>, required: true  },
  fieldConf: {
    // 卡片上展示的内容设置
    type: Array<{
      prop: string,//展示该字段
      label: string,//字段的名称
      format?: Function,//字段的简单格式化函数，自带两个参数1.该字段值 2.该卡片数据 请返回一个字符串
      span?: number,//占用多少行，需要绑定column后使用
      html?: Function,//自定义html模板，自带一个参数1.该字段值，请返回一个HTML模板
      align?: string,//menu值: left center right
    }>, required: true
  },//
  column: { type: Number, default: () => 1 },//卡片分为几列。fieldConf设置span属性控制该字段占用多少列
  cardClassName: { type: Function, default: () => '' },//类名函数，控制动态的类名后在common.css中仿造 .green 设置样式即可
})

const emit = defineEmits<{
  (event: 'loadData', cb: Function): void,
  (event: 'clickCard', obj: object, i?: number): void,
}>()
// 展示的数据
let showData = computed(()=>{
  return props.Data.slice(0, dataLen.value);
});
// DOM
let CardBox=ref();

/* 变量 */
const dataLen = ref(0);//展示的数据条数
let loadText = ref(true);

/* 函数 */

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
let Data=computed(()=>{
  return props.Data;
});
watch(Data,()=>{
  if (CardBox.value&&CardBox.value.scrollTop) {
    dataLen.value=10;
    loadText.value = true;
    CardBox.value.scrollTop=0;
  }
})
</script>
<!-- scoped -->
<style >
.el-descriptions__cell .el-descriptions__label:not(.is-bordered-label) {
    margin-right: .06rem;
    font-weight: 700;
}
.el-descriptions__label:not(.is-bordered-label) {
    margin-right: 3px!important
}
.card-box .el-descriptions .el-descriptions__body{
  padding: 15px!important
}
.card-item {
  margin: 15px 10px;
}

.empty {
  display: block;
  color: #969799;
  font-size: 14px;
  line-height: 50px;
  padding: 50px 0;
}

.el-card {
  overflow: hidden;
  border-radius: 10px
}
.card-box {
  background-color: #fff;
}

.load-text {
  padding: 50px 5px 100px 5px;
}
</style>