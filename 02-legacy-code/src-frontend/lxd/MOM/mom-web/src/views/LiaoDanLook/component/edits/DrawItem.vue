<template>
  <div id="DRAGITEM" ref="KONVADRAW" :style="{ width: props.Width + 'px', height: props.Height + 'px' }">

  </div>
</template>

<script setup lang='ts'>
import Konva from 'konva';
import { DrawItem } from '../../types/liaodan';
import { nextTick, onMounted, ref } from 'vue';
import { Group } from 'konva/lib/Group';
import { deepClone } from '@/utils/tool';
import { Text } from 'konva/lib/shapes/Text';

/* ✨ 特殊属性 */
const props = defineProps({
  Data: { type: Object as () => DrawItem, required: true }, // 数据
  Width: { type: Number, default: 400 }, // 画布宽度
  Height: { type: Number, default: 40 }, // 画布高度
  Margin: { type: Number, default: 10 }, // 画布边距
})

const emit = defineEmits(["init"]);

/* ✨ 变量声明 */
const KONVADRAW = ref();
const Stage = ref<any>(null); // 画布实列
const Layer = ref<any>(null); // 图层实例
// 边距
const MARGIN = props.Data.kongType === 1 ? 0 : Math.tan(0.3) * props.Height;
// 固定图形长度
const CANVAS_WIDTH = props.Width - 2 * MARGIN;
// 固定图形高度
const CANVAS_HEIGHT = props.Height - 2 * props.Margin;

// 长度转换比例（将在parseData中计算）
let lengthScale = 1;

/* ✨ 公共方法 */
// 长度转换函数已在下方定义
// 其他公共方法可在此添加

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
  const tipText = new Konva.Text({
    text: txt,
    x: mX - txt.length * 4,
    y: mY - 5,
    fill: 'red',
    fontSize: 12,
    align: 'center',
  })
  group.add(tipText);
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
* 绘制孔组件
*/
const DrawKong = (group: Group, data: DrawItem) => {
  if (data.type === "kong") {
    // 图片孔组件
    if (data.momkzjsketchid) {
      const momkzjsketchid = data.momkzjsketchid;

      const _width = CANVAS_WIDTH;
      const _height = CANVAS_HEIGHT;
      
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

        imgtext.destroy();
        group.add(yoda);
        group.setAttr('momkzjsketchid', momkzjsketchid);

        Layer.value.batchDraw();
      };

      imageObj.onerror = function () {
        imgtext.text("图片加载失败");
        Layer.value.batchDraw();
      };

      imageObj.src = '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + data.momkzjsketchid;
    } else {
      const R = CANVAS_HEIGHT / 4;
      const _x = data.kongLeftDistance ? scaleLength(data.kongLeftDistance) : CANVAS_WIDTH / 2 - R;
      const _y = CANVAS_HEIGHT / 2;
      const kongCricle = new Konva.Circle({
        type: 'kong',
        tip: `孔组件`,
        x: _x,
        y: _y,
        radius: R,
        fill: '#ffccff',
        stroke: '#681752',
        opacity: 0.5,
        strokeWidth: 2,
      })
      const _points = data._points;

      // 绘制标注线
      DrawTipLine(group, [[(_points[0][0] + _points[3][0]) / 2, _y], [_x, _y], [_x, _y], [0, _y]], `${data.kongLeftDistance}`);
      DrawTipLine(group, [[_x, _y], [CANVAS_WIDTH + (_points[2][0] - _points[1][0]) / 2, _y], [CANVAS_WIDTH, _y], [_x, _y]], `${data.kongRightDistance}`);
      const kongText = new Konva.Text({
        id: data.id,
        text: data.momholeassemblyno + "",
        x: _x,
        y: 2,
        fill: '#681752',
        fontSize: 12,
        align: 'center',
        fontStyle: 'bold',
      })
      kongText.x(kongText.x() - kongText.width() / 2);
      group.add(kongCricle);
      group.add(kongText);
    }

  }
}

/**
 * 创建挖孔
 */
const DrawHelo = (group: Group, data: DrawItem) => {
  let kongArr = data.holeInfoList;
  // 挖孔
  const R = CANVAS_HEIGHT / 4;
  const Pos = CANVAS_HEIGHT / 2;
  let [kong1, kong2, kong3] = [0, 0, 0];
  kongArr.forEach((item: any, i: number) => {
    let _x = 0;
    // 圆孔1
    if (item.location == "0") {
      _x = 10 + R * (2 * kong1 + 1);
      kong1++;
    } else if (item.location == "1") {
      _x = scaleLength(data.momrequiredlength) / 2 - R * (2 * kong2);
      kong2++;
    } else if (item.location == "2") {
      _x = scaleLength(data.momrequiredlength) - R * (2 * kong3 + 1);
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


}
/**
 * 气割矩形处理
 */
const DrawGasRect = (group: Group, data: DrawItem, lineText: Text) => {
  if (data.type === 'gas') {
    const gasTop = (data.gasTop || 0) * lengthScale;
    const _points = data._points;

    lineText.text(`${lineText.text()},第${data.gasCode}段`);
    const lineX = data.gasCode === 1 ? (gasTop - _points[3][0]) / 2 : (scaleLength(data.momrequiredlength) - gasTop / 2);
    lineText.x(lineX);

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
    let offsetXVal = 0, offsetYVal = 0;
    if (data.gasTop) {
      const gasTop = data.gasTop * lengthScale * Math.pow(-1, (data.gasCode || 0) + 1);
      offsetXVal = data.momrequiredlength * lengthScale - gasTop;
      offsetYVal = CANVAS_HEIGHT;
    }
    const _rotate = data.rotate;
    if ((_rotate % 360) !== 0) {
      group.offsetX(offsetXVal);
      group.offsetY(offsetYVal);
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
            y: item.y() + item.height() / 2,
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
 * 焊接及扁钢线绘制 
 * @param linePosition 线的位置 1 2 3 4
*/
const DrawWeldLine = (group: Group, data: DrawItem) => {
  const ColorConf = [
    { line: "#8BC34A", text: "green" },
    { line: "#2196F3", text: "blue" },
    { line: "#F44336", text: "red" },
    { line: "", text: "red" },
    { line: "#F44336", text: "" },
  ];
  let lineInfo: any[] = []; // 几个位置的线的信息  points 线的两端点坐标
  const _h = CANVAS_HEIGHT, _ratio = lengthScale, _points = data._points;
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
        points: [_p3, 0, _p3, _h],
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
      //   arrow: [_points[2][0] - data.momweldingposition2 * _ratio - 5, _h + 10, gasobj.points[0] + data.momweldingposition4 * _ratio + 5, _h + 10]
      // });
    }
    if (data.momweldingposition4) {
      let weldLen = data.momweldingRightLen; // （总长减去气割上边长）再减去焊接位置2、焊接位置4
      lineInfo.push({
        tip: `右焊接长度1`,
        val: `${data.momweldingRightLen}`,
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
        points: [_p3, 0, _p3, _h],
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
      //   arrow: [gasobj.points[2] - data.momweldingposition4 * _ratio - 5, _h + 10, _points[3][0] + data.momweldingposition1 * _ratio + 5, _h + 10]
      // });
    }
  }
  
  const textElements: Array<{ text: any, background: any }> = [];
  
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
        fontSize: 12,
        align: 'center',
      })
      
      const arrowTextWidth = arrowTxt.measureSize(item.val + "").width;
      const arrowTextHeight = arrowTxt.measureSize(item.val + "").height;
      
      const arrowTextBackground = new Konva.Rect({
        x: arrowTxt.x() - 2,
        y: arrowTxt.y() - 2,
        width: arrowTextWidth + 4,
        height: arrowTextHeight + 4,
        fill: 'white',
        cornerRadius: 2,
      })
      
      textElements.push({ text: arrowTxt, background: arrowTextBackground });
      return;
    }
    if (text) {
      const textValue = item.val + "";
      const textX = item.points[0] + 3 + (item.valPos || 0);
      const textY = item.points[1] === 0 ? 2 : (item.points[1] < 20 ? 2 : item.points[1] - 12);
      
      const weldText = new Konva.Text({
        tip: item.tip,
        text: textValue,
        x: textX,
        y: textY,
        fill: text,
        fontSize: 14,
        align: 'center',
      })
      
      const textWidth = weldText.measureSize(textValue).width;
      const textHeight = weldText.measureSize(textValue).height;
      
      const textBackground = new Konva.Rect({
        x: textX - 2,
        y: textY - 1,
        width: textWidth + 4,
        height: textHeight - 2,
        fill: 'white',
        cornerRadius: 2,
      })
      
      textElements.push({ text: weldText, background: textBackground });
    }
  })
  
  // 第二阶段：绘制所有文字和背景，确保在最上层
  textElements.forEach(({ text, background }) => {
    group.add(background);
    group.add(text);
  })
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
  if (!group_str) { return; }

  let groupTextX = lineText.x();
  const gasTop = (data.gasTop || 0) * lengthScale;
  const _h = CANVAS_HEIGHT;
  const scope = Math.tan(0.3) * CANVAS_HEIGHT; // 斜边长度

  if (data.type === "gas" && data.gasCode === 2) {
    if (data.rotate === 180) {
      groupTextX = scaleLength(data.momrequiredlength) - scope - 10;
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
    fontSize: 20,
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


// 解析数据
function parseData() {
  const { Data: item } = props;

  // 计算points坐标信息
  const _l = item.momlefttiltdirection, _r = item.momrighttiltdirection;
  const offset = Math.tan(0.3) * CANVAS_HEIGHT;
  // _x , _y 左上角坐标  _width, _height 长宽 _l, _r 左右是否倾斜（0 直线 1 左倾 2 右倾）倾斜时对下顶点进行偏移
  const points = [
    [0, 0],
    [CANVAS_WIDTH, 0],
    [CANVAS_WIDTH, CANVAS_HEIGHT],
    [0, CANVAS_HEIGHT],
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
  item._points = points;
  // 计算长度转换比例
  const actualLength = item.momrequiredlength || 1000; // 默认实际长度为1000
  lengthScale = CANVAS_WIDTH / actualLength;

  // 为每一项item创建一个group组
  const group = new Konva.Group({
    type: 'rowgroup',
    shapeType: item.type,
    id: item.id,
    parent: item.parent,
    y: props.Margin,
    x: MARGIN,
    action: item.action, // 操作列表
    zindex: item.zindex, // 层级
    yzg: item.yzg, // 异种钢组
    kongWidth: item.kongWidth,
    kongHeight: item.kongHeight,
  });

  // 背景色
  let color = "";
  if (item.type === 'gasrect' || item.type === 'gas') {
    color = item.gasColor + "3F";
  } else if (item.type === "tipline") {
    color = "transparent";
  } else {
    color = "#FFFFFFEF"
  }

  // 绘制矩形
  const rectPoly = new Konva.Line({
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

  // 长度描述
  const lentext = new Konva.Text({
    text: item.momrequiredlength ? `${item.momrequiredlength}` : '',
    id: item.id,
    x: CANVAS_WIDTH / 2,
    y: CANVAS_HEIGHT - 17,
    fill: 'black',
    fontSize: 20,
    align: 'center',
  })
  lentext.text("L=" + item.momrequiredlength + "(" + item.momrequirednumber + "根)")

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
  } else if (item.type === "gas") {
    // 需要割去一部分，修正points的值
    const _points = deepClone(item._points);
    const top = scaleLength(item.gasTop || 0);
    const btm = scaleLength(item.gasBottom || 0);
    const offset = _points[0][0] - _points[3][0];
    if (item.gasCode === 1) {
      _points[0][0] = _points[0][0] - 1;
      _points[0][1] = _points[0][1] - 1;
      _points[1][0] = top;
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
  }

  if (item.yzg) {
    lentext.text(lentext.text() + `,${item.yzg}`);
  }
  lentext.x((CANVAS_WIDTH - lentext.width()) / 2);

  // 挖孔
  if (item.type !== "kong") {
    if (item.momholenumber && Array.isArray(item.holeInfoList)) {
      const falg = item.holeInfoList.some(item => item.location == 1);
      if (!falg) {
        lentext.y(CANVAS_HEIGHT / 2 - 6)
      }
      DrawHelo(group, item)
    } else {
      lentext.y(CANVAS_HEIGHT / 2 - 6)
      item.holeInfoList = [];
    }
  }
  // 焊接及扁钢线
  DrawWeldLine(group, item)
  // 气割管处理
  DrawGasRect(group, item, lentext)
  // 编组号处理
  DrawGroupNo(group, item, lentext);

  // 孔组件图片直接原大小渲染，且不需要lentext
  if (MARGIN) {
    group.add(lentext);
  }
  Layer.value.add(group); // 添加到图层

  Stage.value.batchDraw(); // 刷新画布
}

/**
 * 长度转换函数：将实际长度转换为画布坐标
 * @param actualLength 实际长度
 * @returns 转换后的画布坐标
 */
function scaleLength(actualLength: number): number {
  return actualLength * lengthScale;
}


// 初始化
const initKonva = () => {
  Stage.value = new Konva.Stage({
    name: 'STAGE',
    container: KONVADRAW.value,
    width: props.Width,
    height: props.Height,
  });

  // 画布层
  Layer.value = new Konva.Layer({
    // 透明背景色
    fill: 'transparent',
    name: 'LAYER',
  });
  Stage.value.add(Layer.value);
  parseData();
}

// 获取Stage对象
const getStage = () => {
  return Stage.value;
}


/* ✨ 生命周期方法 */

onMounted(() => {
  nextTick(() => {
    initKonva();
    emit('init', {
      dom: KONVADRAW.value,
      stage: Stage.value,
      data: props.Data
    });
  })
})

defineExpose({
  initKonva,
  parseData,
  getStage,
})
</script>

<style scoped>
#DRAGITEM {
  outline: 1px solid #ccc;
}
</style>