<template>
  <div id="DRAGLIST" ref="KONVADRAW" :style="{ width: props.Width + 'px' }">
  </div>
</template>
<script lang='ts' setup>
import Konva from 'konva';
import { computed, inject, nextTick, onMounted, ref, watch } from 'vue';
import { DrawItem, DrawData } from '../../types/liaodan';
import { debounce, deepClone } from '@/utils/tool';
import { Group } from 'konva/lib/Group';

/* 特殊属性 */
const props = defineProps({
  Data: { type: Object as () => DrawData, required: true }, // 数据
  Width: { type: Number, default: 700 }, // 画布宽度
  wRatio: { type: Number, default: 1, required: true }, // 宽度转换比例
  hRatio: { type: Number, default: 4 }, // 高度转化比例
  typeFilter: { type: Array as () => string[], default: () => [] },// 类型过滤数组
  isEdit: { type: Boolean, default: true }, // 是否可编辑状态
  momdatumterminal: { type: String, default: '左' }, // 基准点位置
  initData: { type: Object as () => any, default: () => (null) }, // 初始化数据
  scale: { type: Number, default: 1 }, // 缩放比例
})

const emit = defineEmits({
  clickItem: (data: any, event: any) => true, // 点击事件
  calcParams: () => true, // 重新计算参数
  init: (dom: any) => true, // 初始化
  setScale: (scale: number) => true, // 设置缩放比例
});
const headData = inject<any>('headData');

const dataList = computed(() => {
  let list = Object.values(props.Data);
  if (props.typeFilter.length !== 0) {
    list = list.filter(item => props.typeFilter.includes(item.type));
  }
  // 根据zIndex排序
  list.sort((a, b) => a.zindex || 0 - b.zindex || 0);
  return list;
}) // 数组形式的数据列表

/* ✨ 变量声明 */
const KONVADRAW = ref();
const Stage = ref<any>(null); // 画布实列
const ImageList = ref<{ [id: string]: any }>({}); // 图片缓存
const Layer = ref<any>(null); // 容器实例
const shapesList = ref<{ [id: string]: Group }>({});// 行的图形实例缓存(键：数据id)
// 画布初始高度
const inteHeight = ref(100);


// 高度计算
// const heightCalc = (num: number) => { return num * props.hRatio }
const widthCalc = (num: number) => { return num * props.wRatio }
// const offsetCalc = (val: number, rotate: number) => { return val * Math.pow(-1, rotate / 180 + 1) };


/* ✨ 功能操作 */



/* ✨ 事件监听 */

// 点击 事件
const _handleClick = (e: any) => {
  // 右键点击操作菜单
  const { id, parent } = e.target.attrs;
  console.log(e);// e.target.getClientRect()
  
  const ID = parent || id;
  if (ID) {
    // 回显参数到编辑框左侧
    emit("clickItem", ID, e)
  }

}
const handleClick = debounce(_handleClick, 50)

/**
* 绘制孔组件
*/
const DrawKong = (group: Group, data: DrawItem) => {
  const imgId = data.momkzjsketchid;
  // 创建一个图片
  let imageObj = new Image();
  const imgtext = new Konva.Text({
    text: "图片加载...",
    x: 1,
    y: 5,
    fill: 'black',
    fontSize: 14,
    align: 'center',
  });
  group.add(imgtext);

  imageObj.onload = function () {
    let yoda = new Konva.Image({
      type: 'image',
      id: data.id,
      momkzjsketchid: data.momkzjsketchid,
      x: 1,
      y: 0,
      image: imageObj,
      width: data.kongWidth,
      height: data.kongHeight,
    });

    imgtext.destroy();
    group.add(yoda);
    group.setAttr('momkzjsketchid', imgId);

    Layer.value.batchDraw();
  };

  imageObj.onerror = function () {
    imgtext.text("图片加载失败");
    Layer.value.batchDraw();
  };

  imageObj.src = '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + imgId;
}

/* ✨ 数据操作 */

// 根据图形边界点计算缩放
function calcPoints() { 
    //记录x坐标的最大最小值和y坐标的最大最小值，最后根据x、y的最值算出整个图的宽度、高度
  let maxX = 0, minX = 0, maxY = 0, minY = 0;
  const XArr:number[] = [], YArr:number[] = [];
  const PADDING = 20; // 画布边距
  const infoData = []
  for (const id in shapesList.value) {
    const data = props.Data[id];
    const shape = shapesList.value[id];
    let { x, y, width, height } = shape.getClientRect();

    // 如果data.type === 'gas' 则需要修正气管的坐标。gasCode为1的时候width应该取gasTopLen,为2的时候x应该加上gasTopLen
    if (data.type === 'gas') {
      const scope = height * Math.tan(0.3);
      const gasTop = (data.gasTop || 0) + data.momweldingposition1 + data.momweldingposition3,
        gasBottom = (data.gasBottom || 0) + data.momweldingposition2 + data.momweldingposition4;
      const rotateFlag = data.rotate === 0 || (data.rotate && (data.rotate % 360 === 0));
      const code1Len = Math.max(gasTop,gasBottom) / data.momindentationdistance;
      const code2Len = (data.momrequiredlength - Math.min(gasTop,gasBottom)) / data.momindentationdistance;
      if (data.gasCode === 1) {
        width = code1Len;
        if (!rotateFlag) {
          x += code2Len;
        }
        if (data.momlefttiltdirection) {
          width += scope;
        }
      } else {
        width = code2Len;
        if (rotateFlag) {
          x += code1Len;
        }
        if (data.momrighttiltdirection) {
          width += scope;
        }
      }
    }
    if (data.hide !== true) {
      XArr.push(x, x + width);
      YArr.push(y, y + height);
      infoData.push({
        id: data.id,
        y: y,
        "h": y + height
      })
    }
  }
  maxX = Math.max(...XArr);
  minX = Math.min(...XArr);
  maxY = Math.max(...YArr);
  minY = Math.min(...YArr);

  // 根据四个边界点计算出要在这个画板（KONVADRAW）中完整显示图形，需要的缩放比例
  const canvasW =  KONVADRAW.value.offsetWidth;
  // const canvasH =  KONVADRAW.value.offsetHeight;
  const w = maxX - minX + 2 * PADDING;
  const h = maxY - minY;
  
  // 只在图形宽度超出画板宽度时才缩放
  let scale = 1;
  if (w > canvasW) {
    const scaleX = canvasW / w;
    scale = Math.min(scaleX, 1);
    // 赋值缩放比例
    Stage.value.scale({ x: scale, y: scale });
  }
  // X Y 左边全部统一减去minX,minY
  for (const shap of Object.values(shapesList.value)) {
    shap.x(shap.x() - minX + PADDING);
    shap.y(shap.y() - minY + PADDING);
  }
  // 更新Stage的高
  inteHeight.value = (h + PADDING * 3);
  Stage.value.height(inteHeight.value * scale);
  emit('setScale', scale);
  
  Stage.value.batchDraw(); // 刷新画布，确保高度修改生效
  
}


/* ✨ 公共方法 */

/* 图形的 type 类型备注
Shape : rect 次大屏 kong 挖孔 gas 气割产物 gasrect 气割管
group : rowgroup 行组
*/
// 解析数据
function parseData() {
  reset();
  // 行循环
  dataList.value.forEach((item: DrawItem, index: number) => {
    // 根据JSON数据生成Konva对象
    if (typeof item.momgraphdata === 'string') {
      // gasrect 的momgraphdata格式不正确
      return;
    }
    const group = new Konva.Group(item.momgraphdata);
    item.momgraphdata.children?.forEach((child: any) => {
      if (child.className === 'Line') {
        // 不显示active的背景色
        child.attrs.fill = "transparent"
      }
      // 根据child的类型创建相应的Konva对象
      // @ts-ignore
      let shape = new Konva[child.className](child.attrs);
      // 补全id
      shape.setAttrs({
        'id': item.id,
        'parent': item.parent
      });
      // 图片
      if (child.className === 'Image') {
        DrawKong(group, item);
      }
      if (child.children) {
        child.children.forEach((grandchild: any) => { 
          // @ts-ignore
          let childshape = new Konva[grandchild.className](grandchild.attrs);
          shape.add(childshape);
        });
      }
      group.add(shape);
    });
    if (item.type === 'gas') {
      const { points } = item
      // 需要割去一部分，修正points的值
      const _points = deepClone(points);
      const top = widthCalc(item.gasTop || 0);
      const btm = widthCalc(item.gasBottom || 0);
      const offset = _points[0][0] - _points[3][0];
      if (item.gasCode === 1) {
        _points[0][0] = _points[0][0] - 1;
        _points[0][1] = _points[0][1] - 1;
        _points[1][0] = top + 1;
        _points[1][1] = _points[1][1] - 1;
        _points[2][0] = btm - offset;
        _points[2][1] = _points[2][1] + 1;
        _points[3][0] = _points[3][0] - 1;
        _points[3][1] = _points[3][1] + 1;
      } else if (item.gasCode === 2) {
        _points[0][0] += top;
        _points[3][0] += btm;
      }

      group.setAttr('clipFunc', function (ctx: any) {
        // 根据points坐标进行剪裁
        ctx.beginPath();
        ctx.moveTo(_points[0][0] - 1, _points[0][1] - 1);
        ctx.lineTo(_points[1][0] + 1, _points[1][1] - 1);
        ctx.lineTo(_points[2][0] + 1, _points[2][1] + 1);
        ctx.lineTo(_points[3][0] - 1, _points[3][1] + 1);
        ctx.closePath();
        ctx.clip();
      });
      // 共用段
      if (item.hide) {
        group.hide();
      }

    }
    group.setAttrs({
      "draggable": false,
      id: item.id,
    })

    shapesList.value[item.id] = group;
    Layer.value.add(group);
  })

  calcPoints();
}
// 初始化
const initKonva = () => {
  if (!KONVADRAW.value) { return; }
  // 图片实例清空
  for (let imgId in ImageList.value) {
    if (ImageList.value.hasOwnProperty(imgId)) {
      ImageList.value[imgId].destroy();
    }
  }
  ImageList.value = {};
  Stage.value = new Konva.Stage({
    draggable: true,
    type: 'stage',
    container: KONVADRAW.value,
    width: KONVADRAW.value.offsetWidth,
    height: KONVADRAW.value.offsetHeight,
  });

  let stage: any = Stage.value;

  // createGrid();

  // 画布层
  const layer = new Konva.Layer({
    // 透明背景色
    fill: 'transparent',
    name: 'Layer 1',
  });
  Layer.value = layer;
  stage.add(layer);

  // 解析数据
  parseData();

  stage.on('click', handleClick);
  
  Stage.value.batchDraw(); // 刷新画布

};


// 重置
function reset() {
  shapesList.value = {};
}

onMounted(() => {
  initKonva();
  nextTick(() => {
    emit('init', {
      dom: KONVADRAW.value,
      stage: Stage.value,
      data: props.initData || headData
    });
  })
})

// 监听缩放比例变化
watch(() => props.scale, (newVal) => {
  if (Stage.value) {
    Stage.value.height(inteHeight.value * newVal);
    Stage.value.scale({ x: newVal, y: newVal });
    Stage.value.batchDraw();
  }
}, { immediate: true });

// 暴露方法
defineExpose({
  initKonva,
  reset,
  parseData,
  DRAW: KONVADRAW,
  Stage: Stage,
})


</script>

<style scoped lang="scss">
#DRAGLIST {
  padding: 0;
  outline: 2px rgb(24, 181, 254) dashed;
}

.group-input {
  position: absolute;
  padding: 10px;
  background-color: #fff;
  border-radius: 5px;

  .el-button {
    margin-left: 10px;
  }
}

.tips {
  position: absolute;
  top: 5px;
  right: 0;
  padding: 5px 7px 0 0;
  background-color: #ffffff8f;
  font-size: 12px;
  text-align: right;

  .txt {
    margin-right: 5px;
    display: block;
  }
}

.base-box {
  position: absolute;
  top: 50%;
}

.base-left {
  left: 10px;
}

.base-right {
  right: 10px;
}
</style>