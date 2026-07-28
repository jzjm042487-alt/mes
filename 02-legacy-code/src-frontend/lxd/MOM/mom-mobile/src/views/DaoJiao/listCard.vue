<template>
  <div class="card-box fx-fill" style="overflow: auto;" v-infinite-scroll="loadMore" infinite-scroll-distance="55"
    infinite-scroll-delay="600" v-if="props.Data.length" ref="CardBox">
    <el-card v-for="(item, index) in showData" class="card-item" :key="item.index" :body-style="{ 'padding': 0 }"
      @click="clickCard(index)" :class="props.cardClassName(item)">
      <van-checkbox-group v-model="item.checked" direction="horizontal" style="justify-content: space-between;">
        <el-row style="width: 100%;">
          <el-col :span="24" style="padding:0.2rem 0.2rem 0 0.2rem;">
            <el-row style="padding-bottom: 0.12rem;">
              <span>原料长度：L =</span>
              <span class="el-descriptions__content">{{ item.momlength }}</span>
            </el-row>
            <el-row style="padding-bottom: 0.12rem;">
              <span>规格/材质：</span>
              <span class="el-descriptions__content">{{ item.specifications }}</span>
            </el-row>
          </el-col>
        </el-row>
        <el-row style="width: 100%;padding: 0 0.2rem;">
          <el-col :span="12"  :class="{'chamfers-item':item.checked.includes(0)}">
            <van-checkbox :name="0" style="align-items: baseline;" :disabled="!(item.chamfers[0]['leftChamfer'])">
              <el-row style="padding-bottom: 0.12rem;">
                <span>左倒角：</span>
                <span class="el-descriptions__content">{{ item.chamfers[0]['leftChamfer'] }}</span>
              </el-row>
              <el-row style="padding-bottom: 0.12rem;">
                <span class="el-descriptions__label">用料数量:</span>
                <span class="el-descriptions__content">{{ item.chamfers[0]["planNumber"] }}</span>
              </el-row>
              <el-row style="padding-bottom: 0.12rem;">
                <span class="el-descriptions__label">完成数量:</span>
                <span class="el-descriptions__content">{{ item.chamfers[0]["completeNumber"] }}</span>
              </el-row>
            </van-checkbox>

          </el-col>
          <el-col :span="12"  :class="{'chamfers-item':item.checked.includes(1)}">
            <van-checkbox :name="1" style="align-items: baseline;" :disabled="!(item.chamfers[1]['rightChamfer'])">
              <el-row style="padding-bottom: 0.12rem;">
                <span>右倒角：</span>
                <span class="el-descriptions__content">{{ item.chamfers[1]['rightChamfer'] }}</span>
              </el-row>
              <el-row style="padding-bottom: 0.12rem;">
                <span class="el-descriptions__label">用料数量:</span>
                <span class="el-descriptions__content">{{ item.chamfers[1]["planNumber"] }}</span>
              </el-row>
              <el-row style="padding-bottom: 0.12rem;">
                <span class="el-descriptions__label">完成数量:</span>
                <span class="el-descriptions__content">{{ item.chamfers[1]["completeNumber"] }}</span>
              </el-row>
            </van-checkbox>
          </el-col>
        </el-row>
      </van-checkbox-group>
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
    <span>暂无数据</span>
  </div>
</template>

<script setup lang="ts">
/*
  ✨ 说明：这是一个移动端组件；
  默认不分页，使用前端缓存。如进行了分页请在showData中直接 return props.Data
*/
import { ref, computed, watch } from 'vue';
interface listType {
  [x: string]: any,
  momlength: string,//原料长度
  specifications: string,//材质
  momplannedquantitys: number | string,//用料数量
  mominventory: number | string,//库存
  momcompletedquantitys: number | string,//完成数量
  chamfers: Array<any>,
  checked: Array<any>,
}

const props = defineProps({
  Data: { type: Array<listType>, required: true },
  column: { type: Number, default: () => 1 },//卡片分为几列。fieldConf设置span属性控制该字段占用多少列
  cardClassName: { type: Function, default: () => '' },//类名函数，控制动态的类名后在common.css中仿造 .green 设置样式即可
})

const emit = defineEmits<{
  (event: 'loadData', cb: Function): void,
  (event: 'clickCard', obj: object, i?: number): void,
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
.chamfers-item{
  background-color: #b4e3f84a;
  border-radius: 5px;
}
</style>