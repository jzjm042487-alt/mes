<template>
  <div class="card-box fx-fill" style="overflow: auto;" v-if="props.Data.length" ref="CardBox">

    <el-collapse accordion v-model="activeNames">
      <el-collapse-item :name="index" v-for="(baritem, index) in Data">
        <template #title>
          <span style="padding-left: 20px;" :class="{'active': activeNames===index}">
            {{ baritem.bar }}
          </span>
        </template>
        <el-card v-for="item in baritem.details" class="card-item" :body-style="{ 'padding': 0 }"
          @click="clickCard(index)" :class="props.cardClassName(item)" v-if="activeNames===index">
          <!-- 卡片 -->
          <el-descriptions :column="props.column" :border="props.border" :size="small?'small':''">
            <el-descriptions-item v-for="(field) in props.fieldConf" :label="field.label" :align="field.align"
              :key="field.prop" :span="field.span">
              <span v-if="field.slot" style="word-break: break-all;">
                <slot :name="field.slot" :row="item" :index="index"></slot>
              </span>
              <span v-else-if="field.html" v-html="field.html(item[field.prop], item)"></span>
              <span v-else style="word-break: break-all;">{{ item[field.prop] }}</span>
            </el-descriptions-item>
          </el-descriptions>
        </el-card>
      </el-collapse-item>
    </el-collapse>

    <van-back-top bottom="0.5rem" :class="{'hide':!props.showBack}"/>
  </div>
  <div class="empty" v-else>
    <span>暂无数据</span>
  </div>
</template>

<script setup lang="ts">
/*
  ✨ 说明：这是一个移动端组件；
  默认不分页，使用前端缓存。如进行了分页请在showData中直接 return props.Data
  默认使用了fx-fill类，需要将该组件放在flex盒子中，会自动占满盒子剩余空间。应使用fx-col类名，如果是水平排列会直接触发滚动底部加载事件
*/
import { ref } from 'vue';

const props = defineProps({
  Data: { type: Array<any>, required: true },
  fieldConf: {
    // 卡片上展示的内容设置
    type: Array<{
      prop: string,//展示该字段
      label: string,//字段的名称
      slot?: string,//字段的简单格式化函数，自带两个参数1.该字段值 2.该卡片数据 请返回一个字符串
      span?: number,//占用多少行，需要绑定column后使用
      html?: Function,//自定义html模板，自带两个参数1.该字段值 2.该卡片数据，请返回一个HTML模板
      align?: string,//menu值: left center right
    }>, required: true
  },
  border: { type: Boolean },
  small: { type: Boolean },
  showBack: { type: Boolean, default: true },//是否显示返回顶部按钮
  column: { type: Number, default: () => 1 },//卡片分为几列。fieldConf设置span属性控制该字段占用多少列
  cardClassName: { type: Function, default: () => '' },//类名函数，控制动态的类名后在common.css中仿造 .green 设置样式即可
})

const emit = defineEmits<{
  (event: 'clickCard', obj: object, i?: number): void,
}>()
// DOM
let CardBox = ref();

/* 变量 */
const activeNames = ref(0);

/* 函数 */

// 卡片点击
function clickCard(i: number) {
  emit("clickCard", props.Data[i], i)
}

/* 周期函数 */
// 监听实现重新请求后页面回到顶部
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

.active{
  color: #f90;
  border-left: 3px solid #f90;
}
</style>