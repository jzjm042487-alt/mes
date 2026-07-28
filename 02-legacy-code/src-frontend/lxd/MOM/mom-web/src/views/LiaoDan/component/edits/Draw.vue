<template>
  <div class="grid-container" ref="GRIDCONTAINER"></div>
  <div id="DRAGLIST" ref="KONVADRAW">
  </div>
  <ParamsModal ref="PARAMSMODAL" :wRatio="wRatio" :hRatio="hRatio"></ParamsModal>
  <div class="tips" :class="{'show-tip': showScaleTip}">
    <i title="缩放比例">
      <span class="scale-icon">🔍</span>
      <span class="scale-value">{{ (stageScale * 100).toFixed(0) }}%</span>
    </i>
  </div>
  <div class="base-box"
    :class="{ 'base-left': props.momdatumterminal === '左', 'base-right': props.momdatumterminal === '右' }">
    <b title="基准端">{{ props.momdatumterminal }}</b>
  </div>
</template>
<script lang='ts' setup>
import Konva from 'konva';
import { computed, inject, nextTick, ref } from 'vue';
import { DrawItem, DrawData } from '../../types/liaodan';
import ParamsModal from './ParamsModal.vue';
import { Group } from 'konva/lib/Group';
import { Text } from 'konva/lib/shapes/Text';
import { debounce, deepClone } from '@/utils/tool';
import { ElMessage } from 'element-plus';
import { Shape, ShapeConfig } from 'konva/lib/Shape';

/* 特殊属性 */
const props = defineProps({
  Data: { type: Object as () => DrawData, required: true }, // 数据
  wRatio: { type: Number, default: 1, required: true }, // 宽度转换比例
  hRatio: { type: Number, default: 4 }, // 高度转化比例
  typeFilter: { type: Array as () => string[], default: () => [] },// 类型过滤数组
  isEdit: { type: Boolean, default: true }, // 是否可编辑状态
  momdatumterminal: { type: String, default: '左' }, // 基准点位置
})

const emit = defineEmits({
  clickItem: (data: any, event: any) => true, // 点击事件
  deleteItem: (id: string) => true, // 删除事件
  copyItem: (id: string) => true, // 复制事件
  calcParams: () => true, // 重新计算参数
  openDetail: (tab?: number) => true, // 打开料单详情
  setIsHover: (val: boolean) => true, // 设置是否悬浮
  doubleClickItem: () => true, // 双击事件
});

const saveParams = inject('saveParams', (val: any) => { });


const dataList = computed(() => {
  let list = Object.values(props.Data);
  if (props.typeFilter.length !== 0) {
    list = list.filter(item => props.typeFilter.includes(item.type));
  }
  // 根据zIndex排序
  list.sort((a, b) => a.zindex || 0 - b.zindex || 0);
  return list;
}) // 数组形式的数据列表
const dataMap = computed(() => {
  const obj: { [id: string]: DrawItem } = {};
  dataList.value.forEach(item => {
    obj[item.id] = item;
  });
  return obj;
});
const maxZIndex = computed(() => {
  let max = 0;
  dataList.value.forEach(item => {
    if (item.zindex > max) {
      max = item.zindex;
    }
  });
  return max;
});


/* ✨ 变量声明 */
const KONVADRAW = ref();
const GRIDCONTAINER = ref<HTMLElement>();
const PARAMSMODAL = ref<any>();
const Stage = ref<any>(null); // 画布实列
const shapesList = ref<{ [id: string]: Group }>({});// 行的图形实例缓存(键：数据id)
const ImageList = ref<{ [id: string]: any }>({}); // 图片缓存
const Layer = ref<any>(null); // 容器实例
const Tooltip = ref<any>(null); // 提示窗口实例
const tooltip = ref<string>(''); // 提示信息
const Action = ref<Group | null>(null); // 操作菜单实例
const GUIDELINE_OFFSET = 5; // 吸附距离

// 高度计算
const heightCalc = (num: number) => { return num * props.hRatio }
const widthCalc = (num: number) => { return num * props.wRatio }
const findGroup = (id: string) => { return shapesList.value[id] }
const offsetCalc = (val: number, rotate: number) => { return val * Math.pow(-1, rotate / 180 + 1) };

const isDev = process.env.NODE_ENV === 'development';

const stageScale = ref<number>(0.9); // 缩放比例
const showScaleTip = ref<boolean>(false); // 是否显示缩放提示
let scaleTipTimer: ReturnType<typeof setTimeout> | null = null; // 缩放提示定时器
/* ✨ 功能操作 */
/**
 * 焊接及扁钢线绘制 
 * @param linePosition 线的位置 1 2 3 4
*/
const DrawWeldLine = (group: Group, data: DrawItem, lentext: Text) => {
  const ColorConf = [
    { line: "#8BC34A", text: "green" },
    { line: "#2196F3", text: "blue" },
    { line: "#F44336", text: "red" },
    { line: "", text: "red" },
    { line: "#F44336", text: "" },
  ];
  let lineInfo: any[] = []; // 几个位置的线的信息  points 线的两端点坐标
  const _h = heightCalc(data.momrequirednumber), _ratio = props.wRatio, _points = data.points;
  // 如果同时存在焊接位置1和焊接位置2，则将lentext的x坐标设置为焊接位置1到焊接位置2中间
  let hasWeldLine: null | { pos1: number, pos2: number } = null;
  if (data.momflatsteelposition1) {
    const obj: any = {
      tip: `扁钢位置1`,
      val: data.momflatsteelposition1,
      valPos: -25,
      points: [data.momflatsteelposition1 * _ratio + _points[3][0], _h, data.momflatsteelposition1 * _ratio + _points[0][0], 0,],
      colorNo: 1,
      issolid: false,
      arrow: [],
    }
    obj.arrow = [obj.points[0] - 5, obj.points[1] + 10, _points[3][0] + 5, _points[3][1] + 10];
    lineInfo.push(obj);
  }
  if (data.momweldingposition1) {
    const obj: any = {
      tip: `焊接位置1`,
      valPos: -25,
      val: data.momweldingposition1,
      points: [data.momweldingposition1 * _ratio + _points[0][0], 0, data.momweldingposition1 * _ratio + _points[3][0], _h],
      colorNo: 0,
      issolid: data.momweldingposition1 === data.momflatsteelposition1,
      arrow: [],
    }
    obj.arrow = [obj.points[0] - 5, obj.points[1] - 10, _points[0][0] + 5, _points[0][1] - 10];
    lineInfo.push(obj);
    hasWeldLine = hasWeldLine || { pos1: obj.points[0] + obj.points[2], pos2: 0 };
  }
  if (data.momflatsteelposition2) {
    const obj: any = {
      tip: `扁钢位置2`,
      val: data.momflatsteelposition2,
      points: [_points[2][0] - data.momflatsteelposition2 * _ratio, _h, _points[1][0] - data.momflatsteelposition2 * _ratio, 0,],
      colorNo: 1,
      issolid: false,
      arrow: [],
    }
    obj.arrow = [_points[2][0] - 5, _points[2][1] + 10, obj.points[0] + 5, obj.points[1] + 10,];
    lineInfo.push(obj);
  }
  if (data.momweldingposition2) {
    const obj: any = {
      tip: `焊接位置2`,
      val: data.momweldingposition2,
      points: [_points[1][0] - data.momweldingposition2 * _ratio, 0, _points[2][0] - data.momweldingposition2 * _ratio, _h],
      colorNo: 0,
      issolid: data.momweldingposition2 === data.momflatsteelposition2,
      arrow: [],
    }
    obj.arrow = [_points[1][0] - 5, _points[1][1] - 10, obj.points[0] + 5, obj.points[1] - 10,];
    lineInfo.push(obj);
    hasWeldLine = { pos1: hasWeldLine?.pos1 || 0, pos2: obj.points[0] + obj.points[2] };
  }
  if (hasWeldLine && hasWeldLine.pos1 && hasWeldLine.pos2) {
    lentext.x((hasWeldLine.pos1 + hasWeldLine.pos2) / 4);
  }
  // 气割
  if (data.momgascuttingform) {
    const [gasTop, gasBtm] = data.momgascuttingform.split('+').map(v => Number(v));
    if (isNaN(gasTop) || isNaN(gasBtm)) { console.warn('气割形式不正确!'); return; };
    const gasobj: any = {
      tip: `气割线${data.momgascuttingform}`,
      val: " 气",
      points: [_points[0][0] + gasTop * _ratio, 0, _points[3][0] + gasBtm * _ratio, _h],
      colorNo: 2,
      issolid: false,
    }
    lineInfo.push(gasobj);
    const gasobj1: any = {
      tip: `气割线${data.momgascuttingform}`,
      val: "割",
      points: [_points[3][0] + gasBtm * _ratio, _h, _points[0][0] + gasTop * _ratio, 0],
      colorNo: 3,
      issolid: false,
    }
    if (data.momrequirednumber <= 5) {
      gasobj.colorNo = 4;
    } else {
      lineInfo.push(gasobj1);
    }

    if (data.momweldingposition3) {
      let weldLen = data.momweldingLeftLen;
      const obj1: any = {
        tip: `左焊接长度1`,
        val: `${weldLen}`,
        points: [_points[0][0] + (weldLen + data.momweldingposition1) * _ratio / 2, 0, _points[3][0] + (weldLen + data.momweldingposition1) * _ratio / 2, _h],
        colorNo: 3,
        issolid: false,
        arrow: [gasobj.points[2] - data.momweldingposition4 * _ratio - 5, -10, data.momweldingposition1 * _ratio + 5, -10,]
      }
      lineInfo.push(obj1);

      const _p3 = gasobj.points[2] - data.momweldingposition4 * _ratio;
      const obj: any = {
        tip: `焊接位置3`,
        val: data.momweldingposition3,
        points: [_p3, 0, _p3, _h ],
        colorNo: 0,
        issolid: true,
        arrow: [],
      }
      obj.arrow = [gasobj.points[0] - 5, gasobj.points[1] - 10, obj.points[0] + 5, obj.points[1] - 10];
      lineInfo.push(obj);
      // 右焊接长度2
      // const _len = data.momweldingposition3; // 左上的气割线距离 和 右下的气割线距离相等
      // const _weldX = (data.momweldingRightLen / 2 + gasBtm + _len) * _ratio + _points[3][0] - _points[0][0];
      // lineInfo.push({
      //   tip: `右焊接长度2`,
      //   val: `${data.momrequiredlength - data.momweldingposition4 - gasBtm - data.momweldingposition2}`,
      //   points: [_weldX, _h, _weldX, 0,],
      //   colorNo: 3,
      //   issolid: false,
      //   arrow: [_points[2][0] - data.momweldingposition2 * _ratio - 5, _h + 15, gasobj.points[0] + data.momweldingposition4 * _ratio + 5, _h + 15]
      // });
    }
    if (data.momweldingposition4) {
      let weldLen = data.momweldingRightLen; // （总长减去气割上边长）再减去焊接位置2、焊接位置4
      lineInfo.push({
        tip: `右焊接长度1`,
        val: `${data.flip ? (data.momrequiredlength - data.momweldingposition4 - gasBtm - data.momweldingposition2): data.momweldingRightLen}`,
        points: [_points[0][0] + weldLen * _ratio / 2 + (gasTop + data.momweldingposition4) * _ratio, 0, _points[0][0] + weldLen * _ratio / 2 + (gasTop + data.momweldingposition4) * _ratio, _h,],
        colorNo: 3,
        issolid: false,
        arrow: [_points[1][0] - data.momweldingposition2 * _ratio - 5, -10, gasobj.points[0] + data.momweldingposition4 * _ratio + 5, -10,]
      });

      const _p3 = gasobj.points[0] + data.momweldingposition4 * _ratio;
      const obj: any = {
        tip: `焊接位置4`,
        val: data.momweldingposition4,
        valPos: -25,
        points: [_p3, 0, _p3, _h ],
        colorNo: 0,
        issolid: true,
        arrow: [],
      }
      obj.arrow = [obj.points[0] - 5, obj.points[1] - 10, gasobj.points[0] + 5, gasobj.points[1] - 10];
      lineInfo.push(obj);
      // 右上的气割线距离 和 左下的气割线距离相等
      // const _len = gasBtm - data.momweldingposition4 - data.momweldingposition1;
      // lineInfo.push({
      //   tip: `左焊接长度2`,
      //   val: `${gasBtm - data.momweldingposition3 - data.momweldingposition1}`,
      //   points: [(data.momweldingposition1 + _len / 2) * _ratio, _h, (data.momweldingposition1 + data.momweldingLeftLen / 2) * _ratio, 0,],
      //   colorNo: 3,
      //   issolid: false,
      //   arrow: [gasobj.points[2] - data.momweldingposition4 * _ratio - 5, _h + 15, _points[3][0] + data.momweldingposition1 * _ratio + 5, _h + 15]
      // });
    }
  }
  lineInfo.forEach(item => {
    // 绘制线
    const { line, text } = ColorConf[item.colorNo];
    if (line) {
      const weldLine = new Konva.Line({
        tip: item.tip,
        points: item.points,
        stroke: line,
        strokeWidth: 3,
        dash: item.issolid ? [] : [5, 2],
      })
      group.add(weldLine);
    }
    if (data.type === "gasrect" && item.arrow && item.arrow.length > 0) {
      // 箭头标注
      const arrow = new Konva.Arrow({
        x: _points[0][0],
        y: _points[0][1],
        points: item.arrow,
        pointerLength: 5,
        pointerWidth: 5,
        fill: 'black',
        stroke: 'black',
        strokeWidth: 1
      });
      group.add(arrow);

      const arrline1 = new Konva.Line({
        tip: item.tip,
        points: [item.arrow[0] + 5, item.arrow[1] + 10, item.arrow[0] + 5, item.arrow[1] - 10],
        stroke: line,
        strokeWidth: 3,
        dash: [],
      })
      group.add(arrline1);

      const arrline2 = new Konva.Line({
        tip: item.tip,
        points: [item.arrow[2] - 5, item.arrow[3] + 10, item.arrow[2] - 5, item.arrow[3] - 10],
        stroke: line,
        strokeWidth: 3,
        dash: [],
      })
      group.add(arrline2);

      const arrowTxt = new Konva.Text({
        tip: item.tip,
        text: item.val + "",
        x: (item.arrow[2] + item.arrow[0]) / 2 - 7,
        y: item.arrow[1] + (item.arrow[1] <= 0 ? -10 : 4),
        fill: text,
        fontSize: 10,
        align: 'center',
      })
      group.add(arrowTxt);
      return;
    }
    if (text) {
      let weldTextY = 0;
      switch (true) {
        case item.tip.includes('扁钢位置'):
          weldTextY = _h - 12 ;
          break;
        case item.tip.includes('焊接位置'):
          weldTextY = 2;
          break;
        default:
          weldTextY = item.points[1] === 0 ? 2 : (item.points[1] < 20 ? 2 : item.points[1] - 9 );
          break;
      }
      const weldText = new Konva.Text({
        tip: item.tip,
        text: item.val + "",
        x: item.points[0] + 3 + (item.valPos || 0),
        y: weldTextY,
        fill: text,
        fontSize: 10,
        align: 'center',
      })
      group.add(weldText);
    }
  })
}
/**
 * 绘制孔组件
 */
const DrawKong = (group: Group, data: DrawItem) => {
  if (data.type === "kong") {
    // 图片孔组件
    if (data.momkzjsketchid) {
      // 如果没有momrequiredlength 或者 kongWidth 则按照比例计算一次
      if (!data.momrequiredlength) {
        data.momrequiredlength = Number((data.kongWidth / props.wRatio).toFixed(2));
        data.momrequirednumber = Number((data.kongHeight / props.hRatio).toFixed(2));
      } else {
        data.kongWidth = Number((data.momrequiredlength * props.wRatio).toFixed(2));
        data.kongHeight = Number((data.momrequirednumber * props.hRatio).toFixed(2));
      }
      
      const momkzjsketchid = data.momkzjsketchid;
      const imageCache = ImageList.value[momkzjsketchid];
      if (imageCache) {
        imageCache.x(0);
        imageCache.y(0);
        imageCache.width(data.kongWidth);
        imageCache.height(data.kongHeight);
        group.add(imageCache);
        group.setAttr('momkzjsketchid', momkzjsketchid);
        // 创建一个 Transformer 并附加到图片上
        const transformer = new Konva.Transformer({
          nodes: [imageCache],
          resizeEnabled: false,
          rotateEnabled: false,
          borderStroke: 'transparent',
          boundBoxFunc: function (oldBox, newBox) {
            const { width, height } = newBox;
            const w = Math.floor(width / stageScale.value);
            const h = Math.floor(height / stageScale.value);
            data.momrequiredlength = Number((width / props.wRatio).toFixed(2));
            data.momrequirednumber = Number((height / props.hRatio).toFixed(2));
            data.momlinenumber = Number((newBox.y / stageScale.value));
            data.momcolumnnumber = Number((newBox.x / stageScale.value));
            data.kongWidth = w;
            data.kongHeight = h;
            group.setAttr('kongWidth', w);
            group.setAttr('kongHeight', h);
            console.log(data.momrequiredlength,data.momrequirednumber);
            return newBox;
          }
        });

        group.add(transformer);
        return;
      }

      const _height = data.kongHeight;
      const _width = data.kongWidth;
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
          width: _width,
          height: _height,
        });

        // 蒙板，去除图片背景
        // yoda.cache();
        // yoda.filters([Konva.Filters.Mask]);
        // yoda.threshold(0.01);

        imgtext.destroy();
        group.add(yoda);
        group.setAttr('momkzjsketchid', momkzjsketchid);
        // @ts-ignore
        ImageList.value[momkzjsketchid] = yoda;

        // 创建一个 Transformer 并附加到图片上
        const transformer = new Konva.Transformer({
          nodes: [yoda],
          rotateEnabled: false,
          resizeEnabled: false,
          borderStroke: 'transparent',
          boundBoxFunc: function (oldBox, newBox) {
            const { width, height } = newBox;
            const w = Math.floor(width / stageScale.value);
            const h = Math.floor(height / stageScale.value);
            data.momrequiredlength = Number((width / props.wRatio).toFixed(2));
            data.momrequirednumber = Number((height / props.hRatio).toFixed(2));
            data.momlinenumber = Number((newBox.y / stageScale.value));
            data.momcolumnnumber = Number((newBox.x / stageScale.value));
            data.kongWidth = w;
            data.kongHeight = h;
            group.setAttr('kongWidth', w);
            group.setAttr('kongHeight', h);
            return newBox;
          }
        });

        group.add(transformer);
        Layer.value.batchDraw();
      };

      imageObj.onerror = function () {
        imgtext.text("图片加载失败");
        Layer.value.batchDraw();
      };

      imageObj.src = '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + data.momkzjsketchid;
    } else {
      const R = heightCalc(data.momrequirednumber) / 3;
      const _x = data.kongLeftDistance ? widthCalc(data.kongLeftDistance) : widthCalc(data.momrequiredlength) / 2 - R;
      const _y = heightCalc(data.momrequirednumber) / 2;
      const kongCricle = new Konva.Circle({
        type: 'kong',
        tip: `孔组件`,
        x: _x,
        y: _y,
        radius: R,
        fill: '#ffccff8f',
        stroke: '#681752',
        opacity: 0.5,
        strokeWidth: 2,
      })
      const _points = data.points;

      const DrawTipLineP = [[(_points[0][0] + _points[3][0]) / 2, _points[0][1]], [_x, _y], [_x, _y], _points[3]];
      const DrawTipLineP2 = [[_x, _y], [(_points[1][0] + _points[2][0])/2, _points[0][1]], _points[2], [_x, _y]];
      DrawTipLine(group, DrawTipLineP, `${data.kongLeftDistance}`);
      DrawTipLine(group, DrawTipLineP2, `${data.kongRightDistance}`);
      // 左右挖孔文本，放到DrawTipLine中心点
      if (data.momholenumber && data.holeInfoList) {
        let [kong1, kong2, kong3] = [0, 0, 0];
        data.holeInfoList.forEach((item: any) => {
          if (item.location == "0") {
            kong1 += item.number;
          } else if (item.location == "1") {
            kong2 += item.number;
          } else if (item.location == "2") {
            kong3 += item.number;
          }
        });
        if (kong2 > 0) {
          const kongText1 = new Konva.Text({
            id: data.id,
            text: `挖${kong2}根`,
            x: _x - 15,
            y: _y + 5,
            fontSize: 12,
            align: 'center',
          })
          group.add(kongText1);
        }
        if (kong1 > 0) { 
          const kongText2 = new Konva.Text({
            id: data.id,
            text: `挖${kong1}根`,
            x: (DrawTipLineP[0][0] + DrawTipLineP[1][0]) / 2 - 15,
            y: (DrawTipLineP[0][1] + DrawTipLineP[1][1]) / 2 + 24,
            fontSize: 12,
            align: 'center',
          })
          group.add(kongText2);
        }
        if (kong3 > 0) {
          const kongText3 = new Konva.Text({
            id: data.id,
            text: `挖${kong3}根`,
            x: (DrawTipLineP2[0][0] + DrawTipLineP2[1][0]) / 2 - 15,
            y: (DrawTipLineP2[0][1] + DrawTipLineP2[1][1]) / 2 + 24,
            fontSize: 12,
            align: 'center',
          })
          group.add(kongText3);
        }
      }

      // 编号
      const kongText = new Konva.Text({
        id: data.id,
        text: data.momholeassemblyno + "",
        x: 0,
        y: 0,
        fill: '#681752',
        fontSize: 12,
        align: 'center',
        fontStyle: 'bold',
      })
      // 编号文本Label背景
      const kongTextBg = new Konva.Label({
        x: _y < 15 ? ( data.kongLeftDistance >data.momrequiredlength/2 ? (_x - 20): _x + 15):_x,
        y: 2,
        width: kongText.width(),
        height: kongText.height(),
        fill: '#681752',
      })
      kongTextBg.add(kongText);
      group.add(kongTextBg);

      // 在标点画一个中线
      const midLine = new Konva.Line({
        points: [_x, 0, _x, 2 * _y ],
        stroke: '#681752',
        strokeWidth: 1,
        dash: [5, 5],
      })
      kongText.x(kongText.x() - kongText.width() / 2);
      group.add(midLine);
      group.add(kongCricle);
    }

  }
}
/**
 * 创建挖孔
 */
const DrawHelo = (group: Group, data: DrawItem) => {
  if (data.momholenumber && data.holeInfoList) {
    let kongArr = data.holeInfoList;
    // 挖孔
    const R = heightCalc(data.momrequirednumber) / 4;
    const Pos = heightCalc(data.momrequirednumber) / 2;
    let [kong1, kong2, kong3] = [0, 0, 0];
    kongArr.forEach((item: any, i: number) => {
      let _x = 0;
      // 圆孔1
      if (item.location == "0") {
        _x = 10 + R * (2 * kong1 + 1);
        kong1++;
      } else if (item.location == "1") {
        _x = widthCalc(data.momrequiredlength) / 2 - R * (2 * kong2);
        kong2++;
      } else if (item.location == "2") {
        _x = widthCalc(data.momrequiredlength) - R * (2 * kong3 + 1);
        kong3++;
      }
      const kongCricle = new Konva.Circle({
        type: 'kong',
        tip: `挖孔${item.number}根`,
        x: _x,
        y: Pos,
        radius: R,
        stroke: '#9C27B0',
        opacity: 0.5,
        strokeWidth: 2,
      })
      const kongText = new Konva.Text({
        text: item.number + "",
        x: _x - 5,
        y: Pos - 5,
        fill: '#9C27B0',
        fontSize: 14,
        align: 'center',
      })
      group.add(kongCricle);
      group.add(kongText);
    })

  } else {
    data.holeInfoList = [];
  }
}
/**
 * 气割矩形处理
 */
const DrawGasRect = (group: Group, data: DrawItem, lineText: Text) => {
  if (data.type === 'gas') {
    const gasTop = (data.gasTop || 0) * props.wRatio;
    const _points = data.points;

    lineText.text(`${lineText.text()},第${data.gasCode}段`);
    const lineX = data.gasCode === 1 ? (gasTop - _points[3][0]) / 2 : (widthCalc(data.momrequiredlength) - gasTop / 2);
    lineText.x(lineX);
    lineText.y(_points[2][1] / 2 - 7);

    if (data.rotate) {
      group.rotate(data.rotate);
    }

    // 遍历group的children,找到tip属性包含‘焊接长度’的元素，设置x位置为 lineText.x - 30
    const keyword = data.gasCode === 1 ? ['左焊接长度1', '左焊接长度2'] : ['右焊接长度1', '右焊接长度2'];
    group.children.forEach((item: any) => {
      if (item.attrs.tip && keyword.includes(item.attrs.tip)) {
        item.x(lineX - 30);
      }
    })
  }
  if (data.type === 'gas' && data.rotate) {
    const _rotate = data.rotate;
    if ((_rotate % 360) !== 0) {
      lineText.setAttrs({
        x: lineText.x() + lineText.width() / 2,
        y: lineText.y() + lineText.height() / 2,
      });
      lineText.offsetX(lineText.width() / 2);
      lineText.offsetY(lineText.height() / 2);
      lineText.rotate(180);
      group.children.some((item: any) => {
        if (item instanceof Konva.Text) {
          // 文字回正
          item.setAttrs({
            x: item.x() + item.width() / 2,
            y: item.y() + item.height() / 2 - 2,
          });
          item.offsetX(item.width() / 2);
          item.offsetY(item.height() / 2);
          item.rotate(180);
        }
      })
    }
  }
}
/**
 * 编组 号绘制
 */
function DrawGroupNo(group: Group, data: DrawItem, lineText: Text) {
  let group_str = "";
  if (data.momsplicingscreengroup) {
    group_str = data.momsplicingscreengroup + "#" + data.momsplicingscreenorder;
  }
  if (data._no) {
    group_str = data._no;
  }
  if (!group_str || group_str === "#") { return; }

  let groupTextX = lineText.x();
  const gasTop = (data.gasTop || 0) * props.wRatio;
  const _h = heightCalc(data.momrequirednumber);
  const scope = Math.tan(0.3) * heightCalc(data.momrequirednumber); // 斜边长度

  if (data.type === "gas" && data.gasCode === 2) {
    if (data.rotate === 180) {
      groupTextX = widthCalc(data.momrequiredlength) - scope - 10;
    } else {
      groupTextX += gasTop;
    }
  }
  if (data.type === "gas" && data.gasCode === 1) {
    groupTextX = gasTop ? gasTop - 30 : 5;
  }
  const abs = (data.rotate ? -1 : 1);
  const groupText = new Konva.Text({
    tip: `编组：${data.momsplicingscreengroup}\n 编号：${data.momsplicingscreenorder}\n `,
    id: data.id,
    text: group_str,
    x: lineText.x() + abs * lineText.width(),
    y: _h / 2 - 4,
    fontSize: 12,
    align: 'center',
    fill: "#D56E02",
  })
  if (data.rotate) {
    // 文字回正
    groupText.setAttrs({
      x: groupText.x() - abs * groupText.width() / 2,
      y: groupText.y() - abs * groupText.height() / 2,
    });
    groupText.offsetX(groupText.width() / 2);
    groupText.offsetY(groupText.height() / 2);
    groupText.rotate(180);
  }
  group.add(groupText);
}
/**
 * 绘制标注线
 */
function DrawTipLine(group: Group, _points: number[][], comments: string) {
  // 绘制两个箭头指向左右两边，中间绘制标注值
  const mX = (_points[0][0] + _points[1][0]) / 2, mY = (_points[0][1] + _points[3][1]) / 2;
  const txt = comments + "";
  const arrow1 = new Konva.Arrow({
    x: 0,
    y: 0,
    points: [mX - txt.length * 5, mY, _points[0][0] + 2, mY],
    pointerLength: 5,
    pointerWidth: 5,
    fill: 'black',
    stroke: 'black',
    strokeWidth: 1
  });
  group.add(arrow1);
  const arrow2 = new Konva.Arrow({
    x: mX + txt.length * 5 - 2,
    y: 0,
    points: [_points[3][0] - _points[0][0], mY, mX - txt.length * 5 - _points[0][0], mY],
    pointerLength: 5,
    pointerWidth: 5,
    fill: 'black',
    stroke: 'black',
    strokeWidth: 1
  });
  group.add(arrow2);
  const tipLabel = new Konva.Label({
    x: mX - txt.length * 4,
    y: mY - 5,
    opacity: 0.9,
  })
  const tipLabelBg = new Konva.Rect({
    x: 0,
    y: -2,
    width: txt.length * 8,
    height: 16,
    fill: 'white',
    cornerRadius: 5,
  })
  const tipText = new Konva.Text({
    text: txt,
    fill: 'red',
    fontSize: 12,
    align: 'center',
  })
  tipLabel.add(tipLabelBg)
  tipLabel.add(tipText)
  group.add(tipLabel);
  const l1 = new Konva.Text({
    text: "|",
    x: _points[0][0],
    y: mY - 6,
    fill: 'black',
    fontSize: 12,
    align: 'center',
  })
  group.add(l1);
  const l2 = new Konva.Text({
    text: "|",
    x: _points[1][0] - 2,
    y: mY - 6,
    fill: 'black',
    fontSize: 12,
    align: 'center',
  })
  group.add(l2);
}
/**
 * 创建提示框
 */
function createTooltip() {
  // 提示窗口
  Tooltip.value = new Konva.Label({
    type: 'tooltip',
    x: 0,
    y: 0,
    opacity: 0.75
  });
  Tooltip.value.add(
    new Konva.Tag({
      type: 'tooltip',
      fill: 'black',
      pointerDirection: 'top',
      pointerWidth: 10,
      pointerHeight: 10,
      lineJoin: 'round',
      shadowColor: 'black',
      shadowBlur: 10,
      shadowOffsetX: 10,
      shadowOffsetY: 10,
      shadowOpacity: 0.5,
      cornerRadius: 5,
    })
  );

  Tooltip.value.add(
    new Konva.Text({
      type: 'tooltip',
      text: '提示信息',
      fontFamily: 'Calibri',
      fontSize: 14,
      padding: 5,
      fill: 'white'
    })
  );

  Tooltip.value.hide();
  Layer.value.add(Tooltip.value);
}
// 创建操作框
function createAction() {
  let _x = 0, _y = 0;
  const actionHeight = 22, actionWidth = 75;
  const act = [{
    type: 'edit',
    text: '编辑',
  }, {
    type: 'copy',
    text: '复制',
  }, {
    type: 'delete',
    text: '删除',
  }, {
    type: 'rotate',
    text: '旋转',
  }, {
    type: 'flip',
    text: '翻转',
  }, {
    type: 'disband',
    text: '解除编组',
  }, {
    type: 'unsplice',
    text: '解除拼接',
  }, {
    type: 'top',
    text: '置于上层',
  }, {
    type: 'bottom',
    text: '置于下层',
  },
  ];
  const label = new Konva.Label({
    x: 0,
    y: 0,
    opacity: 0.9,
    draggable: true,
  });
  const bg = new Konva.Rect({
    type: 'bg',
    fill: '#fafafa',
    stroke: 'transparent', // 设置边框颜色
    strokeWidth: 1, // 设置边框宽度
    x: 0,
    y: 0,
    width: actionWidth, // 根据你的需求调整宽度
    height: act.length * actionHeight, // 根据你的需求调整高度
    shadowBlur: 10,
    shadowColor: "#444444",
  });
  label.add(bg);
  act.forEach((item) => {
    const tag = new Konva.Rect({
      type: item.type,
      tag: true,
      fill: '#fafafa',
      stroke: '#666666', // 设置边框颜色
      strokeWidth: 1, // 设置边框宽度
      x: _x,
      y: _y,
      width: actionWidth, // 根据你的需求调整宽度
      height: actionHeight, // 根据你的需求调整高度
    });
    label.add(tag);
    label.add(new Konva.Text({
      type: item.type,
      text: item.text,
      x: _x,
      y: _y,
      fontFamily: 'Calibri',
      fontSize: 14,
      padding: 5,
      fill: 'black',
      width: actionWidth,
      align: 'center',
      fontStyle: 'bold',
      verticalAlign: 'middle',
    }));
    _y += actionHeight;
  })
  label.hide();
  Action.value = label;
  Layer.value.add(label);
}
// 显示操作菜单  备注  actionId ： 操作的目标数据id
function showAction(e: any, ids: string[] | string, action: string[]) {
  let _x = 0, _y = 0;
  const actionHeight = 22;
  const keyMap: any = {};
  // console.log('具备操作', action);
  if (Array.isArray(action)) {
    if (Action.value !== null) {
      const { layerX, layerY } = e;
      Action.value.setAttrs({
        x: (layerX + 10 - Stage.value.x()) / stageScale.value,
        y: (layerY + 3 - Stage.value.y()) / stageScale.value,
      });
      Action.value?.children.forEach((item: any, index: number) => {
        const { type } = item.attrs;
        if (action.includes(type)) {
          if (typeof keyMap[type] === 'number') {
            item.setAttrs({
              actionId: ids,
              x: _x,
              y: keyMap[type],
            });
          } else {
            item.setAttrs({
              actionId: ids,
              x: _x,
              y: _y,
            });
            keyMap[type] = _y;
            _y += actionHeight;
          }
          item.show();
        } else if (type === 'bg') {
          item.setAttrs({
            height: action.length * actionHeight,
          })
          item.show();
        } else {
          item.hide();
        }
      });
      Action.value.show();
      Action.value.moveToTop();
    }
  } else {
    console.warn("没有action操作列表");
  }
}

// 创建一个Layer图层用来放置网格线 - CSS/HTML方式
function createGrid() {
  if (!GRIDCONTAINER.value) return;

  const scale = stageScale.value;
  const stageW = KONVADRAW.value.offsetWidth;
  const stageH = KONVADRAW.value.offsetHeight;

  // 根据缩放比例计算网格间距，保持1格 = 1000单位长度
  const gridSize = 1000 * props.wRatio * scale;
  const hGridSize = props.hRatio * 10 * scale;

  // 计算网格重复次数（基于容器原始尺寸）
  const vLines = Math.ceil(stageW / gridSize) + 1;
  const hLines = Math.ceil(stageH / hGridSize) + 1;

  let html = `
    <div class="grid-lines" style="
      position: absolute;
      top: 0;
      left: 0;
      width: ${stageW}px;
      height: ${stageH}px;
      pointer-events: none;
    ">
      <div class="v-lines" style="
        position: absolute;
        top: 0;
        left: 0;
        width: ${stageW}px;
        height: ${stageH}px;
      ">
  `;

  // 纵向网格线
  for (let i = 0; i <= vLines; i++) {
    const x = i * gridSize;
    if (x > stageW) break; // 超出容器则停止
    html += `<div class="grid-line-v" style="
      position: absolute;
      left: ${x}px;
      top: 0;
      width: 1px;
      height: ${stageH}px;
      border-right: 1px dashed lightgray;
    "><span style="
      position: absolute;
      top: 2px;
      left: 4px;
      font-size: 11px;
      color: #888;
      white-space: nowrap;
    ">${i * 1000}</span></div>`;
  }

  html += `</div><div class="h-lines" style="
    position: absolute;
    top: 0;
    left: 0;
    width: ${stageW}px;
    height: ${stageH}px;
  ">`;

  // 横向网格线
  for (let i = 1; i <= hLines; i++) {
    const y = i * hGridSize;
    if (y > stageH) break; // 超出容器则停止
    html += `<div class="grid-line-h" style="
      position: absolute;
      top: ${y}px;
      left: 0;
      width: ${stageW}px;
      height: 1px;
      border-bottom: 1px dashed lightgray;
    "><span style="
      position: absolute;
      left: 4px;
      top: -1px;
      font-size: 11px;
      color: #888;
    ">${i * 10}</span></div>`;
  }

  html += `</div></div>`;

  GRIDCONTAINER.value.innerHTML = html;
}

// 可以在哪里对齐
function getLineGuideStops(skipShape: Konva.Shape) {
  const vertical: any[] = [];
  const horizontal: any[] = [];

  // 对齐画布上每个对象的边缘和中心
  Stage.value.find('.object').forEach((guideItem: Shape<ShapeConfig>) => {
    if (guideItem.attrs.id === skipShape.attrs.id) {
      return;
    }
    const box = guideItem.getClientRect();
    // 我们可以对齐形状的所有边缘
    vertical.push([box.x + 1, box.x + box.width - 2]);
    horizontal.push([box.y + 1, box.y + box.height - 2]);
  });
  return {
    vertical: vertical.flat(),
    horizontal: horizontal.flat(),
  };
}
// 边缘
function getObjectSnappingEdges(node: any) {
  const box = node.getClientRect();
  const absPos = node.absolutePosition();

  return {
    vertical: [
      {
        guide: Math.round(box.x),
        offset: Math.round(absPos.x - box.x),
        snap: 'start',
      },
      {
        guide: Math.round(box.x + box.width),
        offset: Math.round(absPos.x - box.x - box.width),
        snap: 'end',
      },
    ],
    horizontal: [
      {
        guide: Math.round(box.y),
        offset: Math.round(absPos.y - box.y),
        snap: 'start',
      },
      {
        guide: Math.round(box.y + box.height),
        offset: Math.round(absPos.y - box.y - box.height),
        snap: 'end',
      },
    ],
  };
}
// 查找所有对齐的可能性
function getGuides(lineGuideStops: { vertical: any; horizontal: any; }, itemBounds: { vertical: any; horizontal: any; }) {
  const resultV: any[] = [];
  const resultH: any[] = [];

  lineGuideStops.vertical.forEach((lineGuide: any) => {
    itemBounds.vertical.forEach((itemBound: { guide: number; snap: any; offset: any; }) => {
      const diff = Math.abs(lineGuide - itemBound.guide);
      // 如果导线和对象对齐点之间的距离很近，我们可以考虑这次对齐
      if (diff < GUIDELINE_OFFSET) {
        resultV.push({
          lineGuide: lineGuide,
          diff: diff,
          snap: itemBound.snap,
          offset: itemBound.offset,
        });
      }
    });
  });

  lineGuideStops.horizontal.forEach((lineGuide: number) => {
    itemBounds.horizontal.forEach((itemBound: { guide: number; snap: any; offset: any; }) => {
      const diff = Math.abs(lineGuide - itemBound.guide);
      if (diff < GUIDELINE_OFFSET) {
        resultH.push({
          lineGuide: lineGuide,
          diff: diff,
          snap: itemBound.snap,
          offset: itemBound.offset,
        });
      }
    });
  });

  const guides = [];

  // 找到最近的对齐
  const minV = resultV.sort((a, b) => a.diff - b.diff)[0];
  const minH = resultH.sort((a, b) => a.diff - b.diff)[0];
  if (minV) {
    guides.push({
      lineGuide: minV.lineGuide,
      offset: minV.offset,
      orientation: 'V',
      snap: minV.snap,
    });
  }
  if (minH) {
    guides.push({
      lineGuide: minH.lineGuide,
      offset: minH.offset,
      orientation: 'H',
      snap: minH.snap,
    });
  }
  return guides;
}

// 清除所有轴线
function clearGuides() {
  Layer.value.find('.guid-line').forEach((l: { destroy: () => any; }) => l.destroy());
}
// 绘制轴线 
function drawGuides(guides: any[]) {
  guides.forEach((lg) => {
    if (lg.orientation === 'H') {
      const line = new Konva.Line({
        points: [-6000, 0, 6000, 0],
        stroke: 'rgb(0, 161, 255)',
        strokeWidth: 1,
        name: 'guid-line',
        dash: [4, 6],
      });
      Layer.value.add(line);
      line.absolutePosition({
        x: 0,
        y: lg.lineGuide,
      });
    } else if (lg.orientation === 'V') {
      const line = new Konva.Line({
        points: [0, -6000, 0, 6000],
        stroke: 'rgb(0, 161, 255)',
        strokeWidth: 1,
        name: 'guid-line',
        dash: [4, 6],
      });
      Layer.value.add(line);
      line.absolutePosition({
        x: lg.lineGuide,
        y: 0,
      });
    }
  });
}
// 显示轴线 
function _showGuides(e: { target: Shape<ShapeConfig>; }) {
  // 清除屏幕上所有之前的线
  clearGuides();

  // 查找可能的对齐线
  const lineGuideStops = getLineGuideStops(e.target);
  // 查找当前对象的对齐点
  const itemBounds = getObjectSnappingEdges(e.target);

  // 现在查找我们可以将当前对象对齐的位置
  const guides = getGuides(lineGuideStops, itemBounds);

  // 如果没有对齐则不做任何操作
  if (!guides.length) {
    return;
  }

  drawGuides(guides);

  const absPos = e.target.absolutePosition();
  // 现在强制设置对象位置
  guides.forEach((lg) => {
    switch (lg.orientation) {
      case 'V': {
        absPos.x = lg.lineGuide + lg.offset;
        break;
      }
      case 'H': {
        // 边框修正（绘图时设置的strokeWidth会导致getClientRect获取到的宽高有边框误差）
        absPos.y = lg.lineGuide + lg.offset + (lg.offset > 0 ? (0) : 1); 
        break;
      }
    }
  });
  e.target.absolutePosition(absPos);
}
// 显示轴线 - 防抖
const showGuides = debounce(_showGuides, 10);

/* ✨ 事件监听 */

// 鼠标移入事件
const handleMouseover = (e: any) => {
  emit("setIsHover", true);
  const { tip, type, actionId } = e.target.attrs;

  tooltip.value = tip;
  // if (tip && Tooltip.value && isDev) {
  //   const tiptext = Tooltip.value.children[1];
  //   const { layerX, layerY } = e.evt;
  //   Tooltip.value.setAttrs({
  //     x: layerX + 10 - Stage.value.x(),
  //     y: layerY + 10 - Stage.value.y(),
  //   });
  //   tiptext.text(tip);
  //   Tooltip.value.moveToTop();
  //   Tooltip.value.show();
  // } else if (type === 'stage') {
  //   Tooltip.value && Tooltip.value.hide();
  // }
  if (type) {
    if (type === 'stage') {
      // Action.value && Action.value.hide();
    } else if (actionId) {
      // 遍历Action菜单，将type相等的,Rect项fill设置为浅蓝色
      if (Action.value) {
        Action.value.children.forEach((item: any) => {
          if (item.attrs.tag === true) {
            if (item.attrs.type === type) {
              item.setAttrs({
                fill: '#2A87FF8F',
              })
            } else {
              item.setAttrs({
                fill: '#FAFAFA',
              })
            }
          }
        })
      }
    }
  }
  Layer.value.batchDraw();
}
// 鼠标移出事件
const handleMouseout = (e: any) => {
  const { type } = e.target.attrs;
  if (type === 'stage') {
    emit("setIsHover", false);
  }
}
// 拖拽开始事件
const handleDragStart = (e: any) => {
  const { type, id } = e.target.attrs;
  if (type && type.includes('group')) {
    e.target.opacity(0.5);
  }
  // 置顶
  if (id && type) {
    e.target.moveToTop();
    Action.value && Action.value.hide();
  }
  Stage.value.container().style.cursor = 'grabbing';
  Layer.value.batchDraw();
}
// 拖拽移动事件
const handleDragMove = (e: any) => {
  const { type } = e.target.attrs;
  if (type === 'rowgroup') {
    //   // 获取当前鼠标指针位置
    //   let pos = Stage.value.getPointerPosition();
    //   Layer.value.draw();
    showGuides(e);
  }
};

// 拖拽 结束事件
const handleDragEnd = (e: any) => {
  const { type, x, y, id } = e.target.attrs;
  // handleDragMove.cancel();
  if (type === 'rowgroup') {
    const data = dataMap.value[id];
    if (data) {
      data.momcolumnnumber = x;
      data.momlinenumber = y;
    }
  } else if (type === 'listgroup' || type === 'yzggroup') {
    // 组拖拽，将组children中的所有rowgroup坐标加上偏移量，并将组左边重置到(0,0)
    const { x: _x, y: _y } = e.target.attrs;
    e.target.children.forEach((item: any) => {
      if (item.attrs.type === 'rowgroup') {
        const { x, y, id: rowId } = item.attrs;
        item.setAttrs({
          x: x + _x,
          y: y + _y,
        });
        const data = dataMap.value[rowId];
        data.momcolumnnumber = x + _x;
        data.momlinenumber = y + _y;

      }
    });
    e.target.setAttrs({
      x: 0,
      y: 0,
    });
  } else if (type === "stage") {
    // 拖拽不影响网格线，无需更新
  }

  clearGuides();
  e.target.opacity(1);
  Stage.value.container().style.cursor = 'default';
  // Stage.value.draw();
  emit("calcParams");
  parseData();

}
// 点击 事件
const _handleClick = (e: any) => {
  // 右键点击操作菜单
  const { actionId, id, type } = e.target.attrs;
  if (id && e.evt.button === 2) {
    const data = dataMap.value[id];
    if (data) {
      showAction(e.evt, id, data.action);
    }
  }
  // 执行操作菜单
  else if (actionId) {
    const data = dataMap.value[actionId];
    const target = shapesList.value[actionId];
    Action.value && Action.value.hide();
    console.log('执行操作=>', actionId, id, type);
    // 执行操作
    switch (type) {
      case 'copy':
        emit("copyItem", actionId);
        break;
      case 'rotate':
        if (data.momsplicingscreengroup) {
          ElMessage.warning("请先解除编组再操作！");
          return;
        }
        const copydata = data.copydata;
        if (copydata && data.gasCode) {
          const val = data.rotate ? 0 : 180;
          data.rotate = val;
          // 因为旋转圆心是左上角顶点，所以要位置修正避免超出画板 
          data.momcolumnnumber += offsetCalc((data.offsetX || 0), val);
          data.momlinenumber += offsetCalc((data.offsetY || 0), val);
        }
        break;
      case 'flip':
        const v = dataMap.value[actionId];
        const parent = v.parent; // 这里读取不到parent
        if (v.momsplicingscreengroup) {
          ElMessage.warning("请先解除编组再操作！");
          return;
        }
        const copydata1 = v.copydata;
        if (copydata1 && v.gasCode) {
          const val1 = v.flip ? 0 : 1;
          v.flip = val1;
          saveParams(parent);
          return;
        }
        break;
      case 'delete':
        emit("deleteItem", actionId);
        break;
      case 'edit':
        handleDbclick(e, actionId)
        break;
      case 'disband':
        const momsplicingscreengroup = data.momsplicingscreengroup;
        if (momsplicingscreengroup) {
          dataList.value.forEach((item: DrawItem, index: number) => {
            if (item.momsplicingscreengroup === momsplicingscreengroup) {
              item.momsplicingscreengroup = "";
              item.momsplicingscreenorder = "";
            }
          });
        }
        break;
      case 'unsplice':
        const yzg = data.yzg;
        if (yzg) {
          dataList.value.forEach((item: DrawItem, index: number) => {
            if (item.yzg === yzg) {
              item.yzg = "";
            }
          });
        }
        break;
      case 'top':
        target.setAttrs({
          zindex: maxZIndex.value + 1,
        });
        data.zindex = maxZIndex.value + 1;
        break;
      case 'bottom':
        target.setAttrs({
          zindex: 0,
        });
        data.zindex = 0;
        break;
      default:
        console.warn("未解析的操作类型");
        break;
    }
    nextTick(() => {
      parseData();
    })
  } else {
    // 左键点击
    // group.moveToTop();
    if (id) {
      console.log(dataMap.value[id]);
      // 回显参数到编辑框左侧
      emit("clickItem", id, e)
    }

    // 选中项处理
    // parseData();
    dataList.value.forEach((item: DrawItem, index: number) => {
      const group = findGroup(item.id);
      if (!group) {
        console.log("单击未找到group进行处理");
      }
      const active = id ? item.active : false, type = item.type;
      group.children.some((item: any) => {
        if (item.attrs.isShape) {
          if (type === "tipline") {
            if (active) {
              item.setAttrs({
                active: true,
                stroke: '#66B2FF',
              });
            } else {
              item.setAttrs({
                active: false,
                stroke: 'transparent',
              });
            }
          } else {
            if (active) {
              item.setAttrs({
                active: true,
                fill: '#B6DEFF',
              });
            } else {
              item.setAttrs({
                active: false,
                fill: '#FFFFFFEF',
              });
            }
          }
        }
        if (item.boundBoxFunc) {
          // 如果active为false,停止变化
          item.setAttr("borderStroke", active ? "#66B2FF" : "transparent ")
          item.setAttr('resizeEnabled', active);
        }
      });
    });
    // Tooltip.value.moveToTop();
  }
  if (!id){
    dataList.value.forEach((item) => {
      item.active = false;
    })

    Action.value && Action.value.hide();
  }

}
const handleClick = debounce(_handleClick, 50)

// 双击事件
const handleDbclick = (e: any, ID?: string) => {
  // 如果e是字符串认为是id
  const id = ID || e.target.attrs?.id;
  const parent = dataMap.value[id]?.parent || e.target.attrs.parent;
  if (e.evt.button === 0) {
    if (id) {
      const ele = dataMap.value[id];
      // 如果是孔组件，双击打开
      if (ele.type === "kong" && !ID) { 
        emit("doubleClickItem")
      } else if (ele.type === "gas") {
        // 借用的不允许
        if (ele.isborrow === 1) {
          ElMessage.warning("借用的共用管屏不允许编辑！");
          return;
        }
        if (props.Data[parent]) {
          PARAMSMODAL.value.init(props.Data[parent]);
        }
      } else if (ele.type === "tipline") {
        // 弹出输入框
        const result = prompt('请输入标注长度：', '');
        if (result !== null && !Number.isNaN(Number(result))) {
          ele.comments = Number(result);
          emit("calcParams");
          parseData();
        } else {
          ElMessage.error('请输入正确的数字！');
        }
      } else {

        PARAMSMODAL.value.init(ele);
      }
    }
  }
}
// 滚动事件
const handleWheel = (e: any) => {
  const delta = e.evt.deltaY;
  const scale = delta > 0 ? -0.05 : 0.05;
  stageScale.value = Number((stageScale.value + scale).toFixed(2));
  Stage.value.scale({ x: stageScale.value, y: stageScale.value });
  createGrid();
  Stage.value.draw();

  // 显示缩放提示，2秒后自动隐藏
  if (scaleTipTimer) {
    clearTimeout(scaleTipTimer);
  }
  showScaleTip.value = true;
  scaleTipTimer = setTimeout(() => {
    showScaleTip.value = false;
    scaleTipTimer = null;
  }, 2000);
}
// 右键监听阻止默认事件
const handleContextmenu = () => {
  const canvasDom = KONVADRAW.value.querySelectorAll('canvas');
  canvasDom.forEach((element: HTMLCanvasElement) => {
    element.oncontextmenu = function (e: any) {
      e.preventDefault();
    }
  });
}
/* ✨ 数据操作 */



/* ✨ 公共方法 */

/* 图形的 type 类型备注
Shape : rect 次大屏 kong 挖孔 gas 气割产物 gasrect 气割管
group : rowgroup 行组
*/
// 解析数据
function parseData() {
  reset();
  if (dataList.value.length > 0) {
    let baseGroup = new Konva.Group({
      type: 'listgroup',
      y: 0,
      x: 0,
      draggable: props.isEdit,
    });
    const GroupMap = new Map();

    const YZGMap = new Map();

    dataList.value.forEach((item: DrawItem, index: number) => {
      // 先创建好异种钢YZGMap
      if (item.yzg) {
        if (YZGMap.has(item.yzg)) {
        } else {
          YZGMap.set(item.yzg, new Konva.Group({
            type: 'yzggroup',
            y: 0,
            x: 0,
            yzg: item.yzg,
            draggable: props.isEdit,
          }));
          Layer.value.add(YZGMap.get(item.yzg));
        }
      }
    });

    // 行循环
    dataList.value.forEach((item: DrawItem, index: number) => {

      // 根据JSON数据生成Konva对象
      // if (item.momgraphdata) {
      //   const group = new Konva.Group(JSON.parse(item.momgraphdata))
      //   Layer.value.add(group);
      //   return;
      // }
      let _w = widthCalc(item.momrequiredlength), _h = heightCalc(item.momrequirednumber);
      let points = item.points;
      // 为每一项item创建一个group组
      const group = new Konva.Group({
        type: 'rowgroup',
        shapeType: item.type,
        id: item.id,
        parent: item.parent,
        y: item.momlinenumber,
        x: item.momcolumnnumber,
        action: item.action, // 操作列表
        zindex: item.zindex, // 层级
        yzg: item.yzg, // 异种钢组
        draggable: true,
        kongWidth: item.kongWidth,
        kongHeight: item.kongHeight,
        name: "object",
      });
      // 异种钢组
      if (item.yzg) {
        const yzgGroup = YZGMap.get(item.yzg);
        if (yzgGroup) {
          // 放进异种钢组
          yzgGroup.add(group);
          group.draggable(false);
        }
      }
      // 编组
      if (item.momsplicingscreengroup) {
        let splicingGroup = group;
        if (item.yzg) {
          splicingGroup = YZGMap.get(item.yzg);
        }
        splicingGroup.draggable(false);
        if (GroupMap.has(item.momsplicingscreengroup)) {
          const myGroup = GroupMap.get(item.momsplicingscreengroup);
          myGroup.add(splicingGroup);
        } else {
          baseGroup.add(splicingGroup);
          GroupMap.set(item.momsplicingscreengroup, baseGroup)
          Layer.value.add(baseGroup);
          baseGroup = new Konva.Group({
            type: 'listgroup',
            y: 0,
            x: 0,
            draggable: props.isEdit,
          });
        }
      } else if (!item.yzg) {
        Layer.value.add(group);
      }

      shapesList.value[item.id] = group;

      // 自定义多边形
      let color = item.type === 'gasrect' ? item.gasColor + "3F" : '#FFFFFFEF';
      if (item.type === "tipline") {
        color = "transparent";
      } else if (item.active) {
        color = "#87C6F9";
      }
      const rectPoly = new Konva.Line({
        tip: isDev ? ` id：${item.id}\n type：${item.type}\n zindex：${item.zindex}` : '',
        isShape: true,
        id: item.id,
        type: item.type,
        parent: item.parent,
        points: points.flat(),
        closed: true,
        opacity: 1,
        stroke: 'black',
        fill: color,
        strokeWidth: 2,
      })

      group.add(rectPoly);

      // 长度描述信息
      const lentext = new Konva.Text({
        text: "",
        id: item.id,
        x: _w / 2,
        y: _h > 17 ? (_h - 15) : 0,
        fill: 'black',
        fontSize: _w < 75.75 ? 9 : 14,
        align: 'center',
      })

      if (item.type === "kong") {
        if (item.momkzjsketchid) {
          rectPoly.hide();
        }
        // 孔组件
        DrawKong(group, item);
        group.setAttrs({
          kongLeftDistance: item.kongLeftDistance,
          kongRightDistance: item.kongRightDistance,
        });
      } else if (item.type === "rect" || item.type === "gasrect") {
        lentext.text("L=" + item.momrequiredlength + "(" + item.momrequirednumber + "根)")
      } else if (item.type === "gas") {
        const isborrow = item.isborrow === 1 ? `${item.momcomponentdrawingno}借` : ``;
        lentext.text(isborrow + "L=" + item.momrequiredlength + "(" + item.momrequirednumber + "根)")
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
        points = _points;
        group.setAttr('clipFunc', function (ctx: any) {
          // 根据points坐标进行剪裁
          ctx.beginPath();
          ctx.moveTo(points[0][0] - 1, points[0][1] - 1);
          ctx.lineTo(points[1][0] + 1, points[1][1] - 1);
          ctx.lineTo(points[2][0] + 1, points[2][1] + 1);
          ctx.lineTo(points[3][0] - 1, points[3][1] + 1);
          ctx.closePath();
          ctx.clip();
        });
        // 共用段
        if (item.hide) {
          group.hide();
        }
      } else if (item.type === "tipline") {
        rectPoly.setAttr('stroke', 'transparent');
        // 标注线
        DrawTipLine(group, item.points, item.comments);
        const transformer = new Konva.Transformer({
          nodes: group.children,
          rotateEnabled: false,
          resizeEnabled: false,
          borderStroke: 'transparent',
          boundBoxFunc: function (oldBox, newBox) {
            const { width, height } = newBox;
            item.momrequiredlength = Number((width / props.wRatio / stageScale.value));
            item.momrequirednumber = Number((height / props.hRatio / stageScale.value));
            item.momlinenumber = newBox.y / stageScale.value;
            item.momcolumnnumber = newBox.x / stageScale.value;
            item.points = [[0,0],[width,0],[width,height],[0,height]];
            return newBox;
          }
        })
        group.add(transformer);
        rectPoly.moveToTop();
        return;
      }
      if (item.yzg) {
        lentext.text(lentext.text() + `,${item.yzg}`);
      }
      lentext.x((_w - lentext.width()) / 2);

      // 挖孔
      if (!item.momkzjsketchid && item.type !== "kong") {
        if (item.momholenumber && Array.isArray(item.holeInfoList)) {
          const falg = item.holeInfoList.some(item => item.location == 1);
          if (!falg) {
            lentext.y(_h / 2 - 6)
          }
          DrawHelo(group, item)
        } else {
          lentext.y(_h / 2 - 6)
          item.holeInfoList = [];
        }
      }
      // 焊接及扁钢线
      DrawWeldLine(group, item, lentext)
      // 气割管处理
      DrawGasRect(group, item, lentext)
      // 编组号处理
      DrawGroupNo(group, item, lentext);


      group.add(lentext);
      return;
    })
  }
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
    type: 'stage',
    container: KONVADRAW.value,
    width: KONVADRAW.value.offsetWidth,
    height: KONVADRAW.value.offsetHeight,
    draggable: true,
  });
  Stage.value.scale({ x: stageScale.value, y: stageScale.value });

  let stage: any = Stage.value;

  createGrid();

  // 画布层
  const layer = new Konva.Layer({
    // 透明背景色
    fill: 'transparent',
    draggable: true,
  });
  Layer.value = layer;
  stage.add(layer);

  createTooltip();
  createAction();

  // 解析数据
  parseData();
  // 鼠标移入元素时
  stage.on('mouseover', handleMouseover);
  stage.on('mouseout', handleMouseout);
  stage.on('wheel', handleWheel);

  handleContextmenu();

  stage.on('dragend', handleDragEnd);
  if (props.isEdit) {
    // 监听拖拽事件
    stage.on('dragstart', handleDragStart);
    stage.on('dragmove', handleDragMove);

    stage.on('click', handleClick);
    stage.on('dblclick', handleDbclick);

  }

  stage.draw();

  resetJSONData();
};

// 设置图形JSON数据
function setJSONData() {
  dataList.value.forEach((item: DrawItem) => {
    const group = shapesList.value[item.id] || ImageList.value[item.id] || {};
    const jsondata = group?.toJSON();
    item.momgraphdata = jsondata;
    // console.log(`%c${item.type}:`, 'color:red', jsondata);
  })
}

// 初始化图形JSON数据
function resetJSONData() {
  dataList.value.forEach((item: DrawItem) => {
    item.momgraphdata = {};
  })
}

// 重置
function reset() {
  // 图形实例清空
  for (let shapeId in shapesList.value) {
    if (shapesList.value.hasOwnProperty(shapeId)) {
      const { momkzjsketchid } = shapesList.value[shapeId].attrs;
      if (momkzjsketchid) {
        shapesList.value[shapeId].remove();
      } else {
        shapesList.value[shapeId].destroy();
      }
    }
  }

  shapesList.value = {};
}

// 暴露方法
defineExpose({
  initKonva,
  reset,
  parseData,
  setJSONData,
  DRAW: KONVADRAW,
  Stage: Stage,
  createGrid,
  GRIDCONTAINER,
  shapesList,
})


</script>

<style scoped lang="scss">
#DRAGLIST {
  width: 100%;
  height: 75vh;
  min-height: 400px;
  min-width: 600px;
  padding: 0;
  position: relative;
}

.grid-container {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  z-index: 1;
}

/* 确保 Konva canvas 在网格上方 */
#DRAGLIST :deep(canvas) {
  position: relative;
  z-index: 2;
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
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  padding: 12px 16px;
  font-size: 14px;
  text-align: center;
  transition: all 0.3s ease;
  opacity: 0;
  z-index: 2;

  &.show-tip {
    opacity: 1;
  }

  i {
    display: flex;
    align-items: center;
    gap: 8px;
    color: #3db5f0;
    font-style: normal;
    font-weight: 500;
  }

  .scale-icon {
    font-size: 16px;
  }

  .scale-value {
    font-size: 18px;
    font-weight: 600;
    text-shadow: 0 1px 2px rgba(0, 0, 0, 0.2);
  }

  .txt {
    margin-top: 5px;
    display: block;
    color: #fff;
    font-size: 12px;
    opacity: 0.9;
  }
}

.base-box {
  position: absolute;
  color: #f15151;
  top: 50%;
}

.base-left {
  left: 10px;
}

.base-right {
  right: 10px;
}
</style>