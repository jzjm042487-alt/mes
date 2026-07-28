<template>
  <div class="empty" v-if="props.Data.length === 0">
    <span>暂无数据</span>
  </div>
  <div class="card-box" style="overflow: auto;"
     v-if="props.Data.length !== 0 || _show" ref="CardBox">
    <el-card v-for="( item, index ) in  showData " class="card-item" :key="item.index" :body-style="{ 'padding': 0 }"
      @click="clickCard(index)" :class="props.cardClassName(item)">
      <!-- 卡片 -->
      <el-descriptions :column="props.column" :border="props.border" :size="small ? 'small' : ''">
        <el-descriptions-item v-for="( field ) in  props.fieldConf " :label="field.label" :align="field.align"
          :key="field.prop" :span="field.span">
          <span v-if="field.format">{{ field.format(item[field.prop], item) }}</span>
          <span v-else-if="field.html" v-html="field.html(item[field.prop], item)"></span>
          <span v-else>{{ item[field.prop] }}</span>
        </el-descriptions-item>
      </el-descriptions>
      <!-- 列表中每个卡片底部附加的内容 #default -->
      <slot :row="item" :index="index"></slot>
    </el-card>
    <van-back-top bottom="0.5rem" />
    <slot name="footer">
    </slot>
  </div>
</template>

<script setup lang="ts">
/*
  ✨ 说明：这是一个移动端组件；
  默认不分页，使用前端缓存。如进行了分页请在showData中直接 return props.Data
*/
import { ref, computed } from 'vue';

const props = defineProps({
  Data: { type: Array<any>, required: true },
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
  },
  _show: { type: Boolean, default: false },// 强制显示
  border: { type: Boolean },
  small: { type: Boolean },
  column: { type: Number, default: () => 1 },//卡片分为几列。fieldConf设置span属性控制该字段占用多少列
  cardClassName: { type: Function, default: () => '' },//类名函数，控制动态的类名后在common.css中仿造 .green 设置样式即可
})

const emit = defineEmits<{
  (event: 'loadData', cb: Function): void,
  (event: 'clickCard', obj: object, i?: number): void,
}>()
// 展示的数据
let showData = computed(() => {
  return props.Data;
});
// DOM
let CardBox = ref();

/* 变量 */

/* 函数 */

// 卡片点击
function clickCard(i: number) {
  emit("clickCard", props.Data[i], i)
}

/* 周期函数 */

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


.load-text {
  padding: 50px 5px 100px 5px;
}

.load-text>span {
  font-size: 14px;
}
</style>