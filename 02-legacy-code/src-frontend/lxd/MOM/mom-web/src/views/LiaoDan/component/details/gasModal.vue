<!-- 查看气割信息 -->
<template>
  <el-dialog v-model="visible" title="气割信息" width="80%" :before-close="close" top="3vh" >
    <!-- 绘图区 -->
    <div class="draw-box">
      <ul class="fx nav-list">
        <li><b>图号：</b>{{ headData.compNo.drawing }}</li>
      </ul>

      <div class="draw-area">
        <DrawHorizontal ref="DRAWHORIZONTAL" :Data="Data" :w-ratio="drawConfig.wRatio" :h-ratio="drawConfig.hRatio"
          @click-item="clickItem" @delete-item="deleteItem" @copy-item="copyItem" @calc-params="calcParams" 
          @open-detail="detail" :is-edit="false" @set-is-hover="()=>{}" :momdatumterminal="drawConfig.momdatumterminal"></DrawHorizontal>
      </div>

      <div>
        <div class="gas-remark">
          <p v-for="(txt, txtIndex) in (headData.gasRemark as any[])">
            <i class="remark-tag" :style="{ backgroundColor: txt.color }"></i>
            <b>{{ txtIndex + 1 }}</b>
            .&nbsp;{{ txt.text }}<br>
          </p>
        </div>
      </div>
    </div>
  </el-dialog>
</template>

<script lang='ts' setup>
import { inject, reactive, ref, nextTick, computed } from 'vue';
import { DrawData, DrawItem } from '../../types/liaodan';
import DrawHorizontal from '../edits/Draw.vue';
import { deepClone } from '@/utils/tool';

/* ✨特殊属性 */
const props = defineProps({
  Data: { type: Object as () => DrawData, required: true }, // 数据
})
const DRAWHORIZONTAL = ref<any>();
const headData = inject<any>('headData');

// 配置信息
const drawConfig = reactive({
  wRatio: 0.15, // 宽度比例
  momdatumterminal: '左',// 基准端
  hRatio: 6,// 高度比例
  padding: 40, // 画布内边距
});
const heightCalc = (num: number) => { if (num < 5) { return 5 * drawConfig.hRatio } return num * drawConfig.hRatio }
const widthCalc = (num: number) => { return num * drawConfig.wRatio };

/* ✨ 1.变量 */

// 弹窗
let visible = ref(false);
const close = () => { visible.value = false }

// 设置一个props.Data的计算属性，对数据自动对齐排列
const Data = computed(() => {
  const data = deepClone(props.Data);
  const arr = Object.values(data);
  baseAlign(arr);
  const obj: DrawData = {};
  arr.forEach((v) => {
    obj[v.id] = v;
    drawConfig.momdatumterminal = v.momdatumterminal;
  });

  return obj;
})


const clickItem = () => { }
const deleteItem = () => { }
const copyItem = () => { }
const calcParams = () => { }
const detail = () => { }

/* ✨ 2.函数 */
const init = () => {
  visible.value = true;
  nextTick(() => {
    calcRatio();
    setTimeout(() => {
      DRAWHORIZONTAL.value.reset();
      DRAWHORIZONTAL.value.initKonva();
    }, 1);
  })
}


/**
 * 基准端对齐
 */
function baseAlign(data: DrawItem[]) {
  let maxOffset = 0; // 最大偏移值
  const _baseMpa: any = {
    "左": '1',
    "右": '2',
  }
  const base = _baseMpa[drawConfig.momdatumterminal];
  let _offset = 0; // 实际偏移量
  if (data.length > 0) {
    let preItem = data[0];
    preItem.momlinenumber = 10;
    preItem.momcolumnnumber = drawConfig.padding * 2;
    _offset = preItem.momcolumnnumber;
    data.forEach((v, index: number) => {
      const _preHeight = heightCalc(preItem.momrequirednumber) + 50;
      // const preRealOffset = _preHeight * Math.tan(0.3); // 上一行的实际偏移量
      const preRealOffset = 0;
      if (base === '1') {
        const preslope = preItem.momlefttiltdirection * 1;
        // 左基准
        switch (preslope) {
          case 0:

            break;
          case 1:
            _offset += preRealOffset; // 右移
            break;
          case 2:
            _offset -= preRealOffset; // 左移
            break;

          default:
            break;
        }
      } else if (base === '2') {
        const preslope = preItem.momrighttiltdirection * 1;
        // 右基准
        switch (preslope) {
          case 0:

            break;
          case 1:
            _offset += preRealOffset; // 右移
            break;
          case 2:
            _offset -= preRealOffset; // 左移
            break;

          default:
            break;
        }
      }
      if (Math.abs(_offset) > maxOffset) {
        maxOffset = _offset;
      }
      v.momcolumnnumber = _offset;
      v.momlinenumber = preItem.momlinenumber + _preHeight;
      preItem = v;
    });
  }
}

/**
 * 计算宽比例
 */
function calcRatio() {
  const container = DRAWHORIZONTAL.value.DRAW;
  if (container) {
    const maxWidth = container.offsetWidth - drawConfig.padding * 4;
    let maxLength = 0;
    Object.values(Data.value).forEach((v) => {
      if (v.momrequiredlength > maxLength) {
        maxLength = v.momrequiredlength;
      }
    });
    drawConfig.wRatio = maxWidth / maxLength;
  }
  //记录x坐标的最大最小值和y坐标的最大最小值，最后根据x、y的最值算出整个图的宽度、高度
  let maxX = 0, minX = 0, maxY = 0, minY = 0;
  const dataList = Object.values(Data.value);
  dataList.forEach(item => {
    // 计算points坐标信息
    const _x = item.momcolumnnumber, _y = item.momlinenumber, _width = widthCalc(item.momrequiredlength), _height = heightCalc(item.momrequirednumber);
    const _l = item.momlefttiltdirection, _r = item.momrighttiltdirection;
    const offset = Math.tan(0.3) * _height;
    // _x , _y 左上角坐标  _width, _height 长宽 _l, _r 左右是否倾斜（0 直线 1 左倾 2 右倾）倾斜时对下顶点进行偏移
    const points = [
      [0, 0],
      [_width, 0],
      [_width, _height],
      [0, _height],
    ];
    if (_l === 1) { // 左侧左倾斜
      points[3][0] += offset;
    } else if (_l === 2) { // 左侧右倾斜
      points[3][0] -= offset;
    }
    if (_r === 1) { // 右侧左倾斜
      points[2][0] += offset;
    } else if (_r === 2) { // 右侧右倾斜
      points[2][0] -= offset;
    }
    item.points = points;
    item.points.forEach(p => {
      if (p[0] + _x > maxX) {
        maxX = p[0] + _x;
      }
      if (p[0] + _x < minX) {
        minX = p[0] + _x;
      }
      if (p[1] + _y > maxY) {
        maxY = p[1] + _y;
      }
      if (p[1] + _y < minY) {
        minY = p[1] + _y;
      }
    });
  })
}

/* ✨ 3.事件 */
defineExpose({
  init
})

</script>
<style scoped lang="scss">
.draw-box {
  position: relative;
  overflow: auto;
  width: 100%;
  height: 100%;
  padding: 10px 5px;
  .draw-area {
    position: relative;
  }
}

.gas-remark {
  padding: 8px 0;
  text-align: left;
  text-indent: 1em;

  >p {
    margin: 0;
  }

  .remark-tag {
    display: inline-block;
    width: 12px;
    height: 12px;
    border-radius: 2px;
    margin: 0 5px 3px 0;
    vertical-align: middle;
  }
}
</style>