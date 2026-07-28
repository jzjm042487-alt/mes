<template>
  <div id="NEWDRAW" ref="NEWDRAW"></div>
</template>

<script lang='ts' setup>
import Konva from 'konva';
import { computed, ref } from 'vue';
import { DrawData, DrawItem } from '../../types/liaodan';

/* 特殊属性 */
const props = defineProps({
  data: { type: Object as () => DrawData, required: true }, // 数据
  wRatio: { type: Number, default: 1 }, // 宽度转换比例
  hRatio: { type: Number, default: 6 }, // 高度转化比例
});

const emit = defineEmits({
  itemClick: (id: string, item: DrawItem) => true,
  itemDragEnd: (id: string, item: DrawItem) => true,
});

// 数据列表
const dataList = computed(() => Object.values(props.data));

// 生成示例数据（用于测试）
const generateSampleData = () => {
  return {
    rect1: {
      id: 'rect1',
      type: 'rect' as const,
      momcolumnnumber: 50,
      momlinenumber: 50,
      momrequiredlength: 400,
      momrequirednumber: 8,
      momlefttiltdirection: 0,
      momrighttiltdirection: 0,
      momflatsteelposition1: 100,
      momflatsteelposition2: 300,
      momsplicingscreengroup: 'A',
      momsplicingscreenorder: 1,
    },
    rect2: {
      id: 'rect2',
      type: 'rect' as const,
      momcolumnnumber: 50,
      momlinenumber: 200,
      momrequiredlength: 400,
      momrequirednumber: 6,
      momlefttiltdirection: 1,
      momrighttiltdirection: 2,
      momsplicingscreengroup: 'A',
      momsplicingscreenorder: 2,
    },
    kong1: {
      id: 'kong1',
      type: 'kong' as const,
      momcolumnnumber: 500,
      momlinenumber: 50,
      momrequiredlength: 200,
      momrequirednumber: 4,
      momholeassemblyno: 'K001',
    },
    gas1: {
      id: 'gas1',
      type: 'gas' as const,
      momcolumnnumber: 500,
      momlinenumber: 200,
      momrequiredlength: 300,
      momrequirednumber: 5,
      momgascuttingform: '100+200',
      gasCode: 1,
      gasColor: '#FF0000',
    },
  };
};

// Konva 相关 refs
const NEWDRAW = ref<HTMLElement>();
const Stage = ref<any>(null);
const Layer = ref<any>(null);
const shapesList = ref<{ [id: string]: Konva.Group }>({});

// 坐标转换函数
const widthCalc = (val: number) => val / props.wRatio;
const heightCalc = (val: number) => val * props.hRatio;

// 判断是否为气割图形（gasrect）
// const isGasRect = (item: DrawItem): boolean => {
//   return !!(item.type === 'gasrect' && item.copydata && Array.isArray(item.copydata));
// };

// 计算四边形的四个顶点坐标
function calculateRectPoints(data: DrawItem): number[][] {
  const x = data.momcolumnnumber;
  const y = data.momlinenumber;
  const w = widthCalc(data.momrequiredlength);
  const h = heightCalc(data.momrequirednumber);

  const leftTilt = data.momlefttiltdirection || 0; // 0:直, 1:左倾, 2:右倾
  const rightTilt = data.momrighttiltdirection || 0;

  // 计算倾斜偏移
  const leftOffset = leftTilt === 1 ? h : leftTilt === 2 ? -h : 0;
  const rightOffset = rightTilt === 1 ? h : rightTilt === 2 ? -h : 0;

  return [
    [x + leftOffset, y],           // 左上
    [x + w + rightOffset, y],      // 右上
    [x + w, y + h],                // 右下
    [x, y + h]                     // 左下
  ];
}

// 绘制次大屏（rect）
function drawRect(group: Konva.Group, data: DrawItem) {
  const points = calculateRectPoints(data);
  
  data.points = points; // 保存points供其他函数使用

  // 绘制主体四边形
  const rect = new Konva.Line({
    points: [...points[0], ...points[1], ...points[2], ...points[3]],
    closed: true,
    stroke: '#000',
    fill: '#FFFFFFEF',
    strokeWidth: 2,
  });
  group.add(rect);

  // 绘制扁钢线
  if (data.momflatsteelposition1 !== undefined) {
    drawFlatSteelLine(group, data, points, data.momflatsteelposition1);
  }
  if (data.momflatsteelposition2 !== undefined) {
    drawFlatSteelLine(group, data, points, data.momflatsteelposition2, true);
  }

  // 绘制长度标注
  const lengthText = `L=${data.momrequiredlength}(${data.momrequirednumber}根)`;
  const text = new Konva.Text({
    text: lengthText,
    x: points[0][0] + (points[1][0] - points[0][0]) / 2,
    y: points[0][1] - 20,
    fontSize: 14,
    fill: '#000',
    align: 'center',
  });
  text.offsetX(text.width() / 2);
  group.add(text);

  // 绘制组号（如果有）
  if (data.momsplicingscreengroup) {
    const groupNo = `${data.momsplicingscreengroup}#${data.momsplicingscreenorder}`;
    const groupText = new Konva.Text({
      text: groupNo,
      x: points[0][0] + (points[1][0] - points[0][0]) / 2,
      y: points[0][1] + heightCalc(data.momrequirednumber) / 2,
      fontSize: 12,
      fill: '#D56E02',
      align: 'center',
    });
    groupText.offsetX(groupText.width() / 2);
    groupText.offsetY(groupText.height() / 2);
    group.add(groupText);
  }
}

// 绘制扁钢线（蓝色虚线）
function drawFlatSteelLine(group: Konva.Group, data: DrawItem, points: number[][], position: number, isRight: boolean = false) {
  const _h = heightCalc(data.momrequirednumber);
  const ratio = props.wRatio;

  // 根据倾斜方向计算线的斜率
  const leftTilt = data.momlefttiltdirection || 0;
  const rightTilt = data.momrighttiltdirection || 0;

  // 计算扁钢线的起点和终点（需要考虑倾斜）
  let startX: number, startY: number;
  let endX: number, endY: number;

  if (isRight) {
    // 右侧扁钢线
    const rightTopX = points[1][0];
    const rightBottomX = points[2][0];
    startX = rightTopX - position * ratio;
    endX = rightBottomX - position * ratio;
    startY = points[0][1]; // 上边Y坐标
    endY = points[3][1];   // 下边Y坐标

    // 如果右侧有倾斜，调整端点位置
    if (rightTilt === 1) {
      // 右侧左倾斜
      const tiltOffset = position * ratio * (_h / widthCalc(data.momrequiredlength));
      startX = rightTopX - position * ratio + tiltOffset / 2;
      endX = rightBottomX - position * ratio - tiltOffset / 2;
    } else if (rightTilt === 2) {
      // 右侧右倾斜
      const tiltOffset = position * ratio * (_h / widthCalc(data.momrequiredlength));
      startX = rightTopX - position * ratio - tiltOffset / 2;
      endX = rightBottomX - position * ratio + tiltOffset / 2;
    }
  } else {
    // 左侧扁钢线
    const leftTopX = points[0][0];
    const leftBottomX = points[3][0];
    startX = leftTopX + position * ratio;
    endX = leftBottomX + position * ratio;
    startY = points[0][1];
    endY = points[3][1];

    // 如果左侧有倾斜，调整端点位置
    if (leftTilt === 1) {
      // 左侧左倾斜
      const tiltOffset = position * ratio * (_h / widthCalc(data.momrequiredlength));
      startX = leftTopX + position * ratio - tiltOffset / 2;
      endX = leftBottomX + position * ratio + tiltOffset / 2;
    } else if (leftTilt === 2) {
      // 左侧右倾斜
      const tiltOffset = position * ratio * (_h / widthCalc(data.momrequiredlength));
      startX = leftTopX + position * ratio + tiltOffset / 2;
      endX = leftBottomX + position * ratio - tiltOffset / 2;
    }
  }

  const line = new Konva.Line({
    points: [startX, startY, endX, endY],
    stroke: '#2196F3',
    strokeWidth: 2,
    dash: [5, 5],
  });
  group.add(line);

  // 添加标注文字
  const label = new Konva.Text({
    text: `${position}`,
    x: (startX + endX) / 2 + 5,
    y: startY + 2,
    fontSize: 10,
    fill: '#2196F3',
  });
  group.add(label);
}

// 绘制孔组件（kong）
function drawKong(group: Konva.Group, data: DrawItem) {
  const x = data.momcolumnnumber;
  const y = data.momlinenumber;
  const w = widthCalc(data.momrequiredlength);
  const h = heightCalc(data.momrequirednumber);
  const R = h / 3; // 半径

  const centerX = x + w / 2;
  const centerY = y + h / 2;

  // 绘制矩形背景（如果没有图片）
  if (!data.momkzjsketchid) {
    const rect = new Konva.Line({
      points: [x, y, x + w, y, x + w, y + h, x, y + h],
      closed: true,
      stroke: '#681752',
      fill: '#ffccff8f',
      strokeWidth: 2,
    });
    group.add(rect);
  }

  // 绘制中心圆
  const circle = new Konva.Circle({
    x: centerX,
    y: centerY,
    radius: R,
    stroke: '#681752',
    fill: 'transparent',
    strokeWidth: 2,
  });
  group.add(circle);

  // 绘制孔编号
  const text = new Konva.Text({
    text: data.momholeassemblyno || '',
    x: centerX,
    y: centerY,
    fontSize: 12,
    fill: '#681752',
    align: 'center',
    verticalAlign: 'middle',
  });
  text.offsetX(text.width() / 2);
  text.offsetY(text.height() / 2);
  group.add(text);
}

// 绘制气割图形（gas）
function drawGas(group: Konva.Group, data: DrawItem) {
  const points = calculateRectPoints(data);
  data.points = points;

  // 解析气割形式 "2000+3000"
  if (!data.momgascuttingform) return;

  const [gasTop, gasBottom] = data.momgascuttingform.split('+').map(Number);
  if (isNaN(gasTop) || isNaN(gasBottom)) return;

  const gasTopX = widthCalc(gasTop);
  const gasBottomX = widthCalc(gasBottom);

  // 根据 gasCode 决定是左侧还是右侧气割
  const isLeft = data.gasCode === 1;

  // 绘制气割图形
  const gasPoints = isLeft ? [
    [points[0][0], points[0][1]],       // 左上
    [points[0][0] + gasTopX, points[0][1]], // 气割上点
    [points[3][0] + gasBottomX, points[3][1]], // 气割下点
    [points[3][0], points[3][1]]         // 左下
  ] : [
    [points[1][0] - gasTopX, points[1][1]], // 气割上点
    [points[1][0], points[1][1]],           // 右上
    [points[2][0], points[2][1]],           // 右下
    [points[2][0] - gasBottomX, points[2][1]] // 气割下点
  ];

  const gasShape = new Konva.Line({
    points: [
      gasPoints[0][0], gasPoints[0][1],
      gasPoints[1][0], gasPoints[1][1],
      gasPoints[2][0], gasPoints[2][1],
      gasPoints[3][0], gasPoints[3][1]
    ],
    closed: true,
    stroke: '#000',
    fill: data.gasColor ? data.gasColor + '3F' : '#FF00003F',
    strokeWidth: 2,
  });
  group.add(gasShape);

  // 添加气割标注
  const label = new Konva.Text({
    text: `气割${data.gasCode === 1 ? '左' : '右'}`,
    x: isLeft ? gasTopX / 2 : points[1][0] - gasTopX / 2,
    y: points[0][1] - 20,
    fontSize: 12,
    fill: '#F44336',
    align: 'center',
  });
  label.offsetX(label.width() / 2);
  group.add(label);
}

// 绘制气割管（gasrect）- 根据 copydata 展开为多个 gas 图形
function drawGasRect(
  group: Konva.Group,
  data: DrawItem,
  layer: any,
  shapesMap: { [id: string]: Konva.Group }
) {
  // 确保有 copydata
  if (!data.copydata || !Array.isArray(data.copydata) || data.copydata.length === 0) {
    console.warn('gasrect 缺少 copydata');
    return;
  }

  // 解析气割形式 "2000+3000"
  if (!data.momgascuttingform) {
    console.warn('gasrect 缺少 momgascuttingform');
    return;
  }

  const [gasTop, gasBottom] = data.momgascuttingform.split('+').map(Number);
  if (isNaN(gasTop) || isNaN(gasBottom)) {
    console.warn('momgascuttingform 格式错误');
    return;
  }

  const totalWidth = widthCalc(data.momrequiredlength);
  const totalHeight = heightCalc(data.momrequirednumber);
  const gasTopWidth = widthCalc(gasTop);
  const gasBottomWidth = widthCalc(gasBottom);

  // 倾斜偏移量（例如 10% 的宽度）
  const tiltOffset = totalWidth * 0.1;

  // 遍历 copydata，为每个气割段创建一个独立的 gas 图形
  data.copydata.forEach((segment: any, index: number) => {
    // momrequiredlength: 1 = 左段, 2 = 右段
    const isLeftSegment = segment.momrequiredlength === 1;
    const isRightSegment = segment.momrequiredlength === 2;

    // 创建新的图形组（作为子组）
    const gasGroup = new Konva.Group({
      id: `${data.id}_gas_${index}`,
      x: segment.momcolumnnumber,
      y: segment.momlinenumber,
      draggable: true,
    });

    // 计算梯形四个顶点（考虑倾斜）
    // 注意：倾斜是分割前的 gasrect 属性
    // 左段的左侧受 momlefttiltdirection 影响，右侧是气割线（坐标由计算得出）
    // 右段的左侧是气割线，右侧受 momrighttiltdirection 影响
    let targetPoints: number[][];

    if (isLeftSegment) {
      // 左段：左侧受 momlefttiltdirection 影响，右侧是气割线
      let topLeft = [0, 0];
      let topRight = [gasTopWidth, 0];
      let bottomRight = [gasBottomWidth, totalHeight];
      let bottomLeft = [0, totalHeight];

      // 应用左侧倾斜（momlefttiltdirection 影响左段的左侧边）
      if (data.momlefttiltdirection === 1) {
        topLeft[0] -= tiltOffset;
        bottomLeft[0] -= tiltOffset;
      } else if (data.momlefttiltdirection === 2) {
        topLeft[0] += tiltOffset;
        bottomLeft[0] += tiltOffset;
      }
      // 左段的右侧是气割线，无需额外倾斜

      targetPoints = [topLeft, topRight, bottomRight, bottomLeft];
    } else if (isRightSegment) {
      // 右段：左侧是气割线，右侧受 momrighttiltdirection 影响
      let topLeft = [gasTopWidth, 0];
      let topRight = [totalWidth, 0];
      let bottomRight = [totalWidth, totalHeight];
      let bottomLeft = [gasBottomWidth, totalHeight];

      // 应用右侧倾斜（momrighttiltdirection 影响右段的右侧边）
      if (data.momrighttiltdirection === 1) {
        topRight[0] -= tiltOffset;
        bottomRight[0] -= tiltOffset;
      } else if (data.momrighttiltdirection === 2) {
        topRight[0] += tiltOffset;
        bottomRight[0] += tiltOffset;
      }
      // 右段的左侧是气割线，无需倾斜

      targetPoints = [topLeft, topRight, bottomRight, bottomLeft];
    } else {
      return; // 未知段类型，跳过
    }

    // 应用旋转（180度）
    if (segment.rotate === 1) {
      targetPoints = targetPoints.map(([x, y]) => [
        totalWidth - x,
        totalHeight - y
      ]);
    }

    // 应用翻转
    if (segment.flip === 1) {
      targetPoints = targetPoints.map(([x, y]) => [totalWidth - x, y]);
    }

    // 绘制主四边形（梯形）
    const rect = new Konva.Line({
      points: [
        targetPoints[0][0], targetPoints[0][1],
        targetPoints[1][0], targetPoints[1][1],
        targetPoints[2][0], targetPoints[2][1],
        targetPoints[3][0], targetPoints[3][1]
      ],
      closed: true,
      stroke: '#000',
      fill: '#FFFFFFEF',
      strokeWidth: 2,
    });
    gasGroup.add(rect);

    // 绘制扁钢位置1（蓝色虚线）- 左侧从0开始计算
    // 扁钢位置1 主要受左侧倾斜影响
    if (data.momflatsteelposition1 !== undefined) {
      let flatPos = widthCalc(data.momflatsteelposition1);
      // 考虑左侧倾斜偏移
      if (data.momlefttiltdirection === 1) {
        flatPos -= tiltOffset;
      } else if (data.momlefttiltdirection === 2) {
        flatPos += tiltOffset;
      }
      flatPos = Math.max(0, Math.min(totalWidth, flatPos));

      const flatLine = new Konva.Line({
        points: [flatPos, 0, flatPos, totalHeight],
        stroke: '#2196F3',
        strokeWidth: 2,
        dash: [5, 2],
      });
      gasGroup.add(flatLine);

      const flatText = new Konva.Text({
        text: `${data.momflatsteelposition1}`,
        x: flatPos + 2,
        y: totalHeight / 2 - 10,
        fontSize: 10,
        fill: '#2196F3',
        align: 'left',
      });
      gasGroup.add(flatText);
    }

    // 绘制扁钢位置2（蓝色虚线）- 右侧从总宽度减去
    // 扁钢位置2 主要受右侧倾斜影响
    if (data.momflatsteelposition2 !== undefined) {
      let flatPos = totalWidth - widthCalc(data.momflatsteelposition2);
      // 考虑右侧倾斜偏移
      if (data.momrighttiltdirection === 1) {
        flatPos -= tiltOffset;
      } else if (data.momrighttiltdirection === 2) {
        flatPos += tiltOffset;
      }
      flatPos = Math.max(0, Math.min(totalWidth, flatPos));

      const flatLine = new Konva.Line({
        points: [flatPos, 0, flatPos, totalHeight],
        stroke: '#2196F3',
        strokeWidth: 2,
        dash: [5, 2],
      });
      gasGroup.add(flatLine);

      const flatText = new Konva.Text({
        text: `${data.momflatsteelposition2}`,
        x: flatPos + 2,
        y: totalHeight / 2 - 10,
        fontSize: 10,
        fill: '#2196F3',
        align: 'left',
      });
      gasGroup.add(flatText);
    }

    // 绘制气割线（红色虚线）
    if (isLeftSegment) {
      // 左段的气割线在右侧
      const gasLine = new Konva.Line({
        points: [
          gasTopWidth, 0,
          gasBottomWidth, totalHeight
        ],
        stroke: '#F44336',
        strokeWidth: 2,
        dash: [5, 2],
      });
      gasGroup.add(gasLine);

      // 气割标注
      const gasLabel = new Konva.Text({
        text: '割',
        x: gasTopWidth - 15,
        y: totalHeight / 2 - 10,
        fontSize: 12,
        fill: '#F44336',
        align: 'center',
      });
      gasGroup.add(gasLabel);
    } else if (isRightSegment) {
      // 右段的气割线在左侧
      const gasLine = new Konva.Line({
        points: [
          gasTopWidth, 0,
          gasBottomWidth, totalHeight
        ],
        stroke: '#F44336',
        strokeWidth: 2,
        dash: [5, 2],
      });
      gasGroup.add(gasLine);

      // 气割标注
      const gasLabel = new Konva.Text({
        text: '气',
        x: gasTopWidth + 5,
        y: totalHeight / 2 - 10,
        fontSize: 12,
        fill: '#F44336',
        align: 'center',
      });
      gasGroup.add(gasLabel);
    }

    // 绘制焊接线（绿色实线）- 根据 momweldingposition1 和 momweldingposition2 确定位置
    // 焊接位置1 - 从左侧开始计算距离
    if (data.momweldingposition1 !== undefined) {
      let weldPos = widthCalc(data.momweldingposition1);
      // 考虑左侧倾斜偏移
      if (data.momlefttiltdirection === 1) {
        weldPos -= tiltOffset;
      } else if (data.momlefttiltdirection === 2) {
        weldPos += tiltOffset;
      }
      weldPos = Math.max(0, Math.min(totalWidth, weldPos));

      const weldLine = new Konva.Line({
        points: [weldPos, 0, weldPos, totalHeight],
        stroke: '#8BC34A',
        strokeWidth: 3,
      });
      gasGroup.add(weldLine);

      // 焊接位置1标注
      const weldText = new Konva.Text({
        text: `焊1:${data.momweldingposition1}`,
        x: weldPos + 2,
        y: totalHeight - 10,
        fontSize: 10,
        fill: '#8BC34A',
        align: 'left',
      });
      gasGroup.add(weldText);
    }

    // 焊接位置2 - 从右侧开始计算距离
    if (data.momweldingposition2 !== undefined) {
      let weldPos = totalWidth - widthCalc(data.momweldingposition2);
      // 考虑右侧倾斜偏移
      if (data.momrighttiltdirection === 1) {
        weldPos -= tiltOffset;
      } else if (data.momrighttiltdirection === 2) {
        weldPos += tiltOffset;
      }
      weldPos = Math.max(0, Math.min(totalWidth, weldPos));

      const weldLine = new Konva.Line({
        points: [weldPos, 0, weldPos, totalHeight],
        stroke: '#8BC34A',
        strokeWidth: 3,
      });
      gasGroup.add(weldLine);

      // 焊接位置2标注
      const weldText = new Konva.Text({
        text: `焊2:${data.momweldingposition2}`,
        x: weldPos + 2,
        y: totalHeight - 10,
        fontSize: 10,
        fill: '#8BC34A',
        align: 'left',
      });
      gasGroup.add(weldText);
    }

    // 如果没有指定焊接位置，则绘制左右两条边作为默认焊接线
    if (data.momweldingposition1 === undefined && data.momweldingposition2 === undefined) {
      // 左侧焊接线：使用左上和左下点
      const leftWeldLine = new Konva.Line({
        points: [
          targetPoints[0][0], targetPoints[0][1],
          targetPoints[3][0], targetPoints[3][1]
        ],
        stroke: '#8BC34A',
        strokeWidth: 3,
      });
      gasGroup.add(leftWeldLine);

      // 右侧焊接线：使用右上和右下点
      const rightWeldLine = new Konva.Line({
        points: [
          targetPoints[1][0], targetPoints[1][1],
          targetPoints[2][0], targetPoints[2][1]
        ],
        stroke: '#8BC34A',
        strokeWidth: 3,
      });
      gasGroup.add(rightWeldLine);
    }

    // 绘制长度标注
    const segmentLength = isLeftSegment
      ? gasTop.toString()
      : (data.momrequiredlength - gasTop).toString();

    const lengthText = new Konva.Text({
      text: `L=${segmentLength}`,
      x: targetPoints[0][0] + (targetPoints[1][0] - targetPoints[0][0]) / 2,
      y: 0,
      fontSize: 14,
      fill: '#000',
      align: 'center',
    });
    lengthText.offsetX(lengthText.width() / 2);
    gasGroup.add(lengthText);

    // 绘制第几段标注
    const segmentLabel = new Konva.Text({
      text: isLeftSegment ? '第1段' : '第2段',
      x: targetPoints[0][0] + (targetPoints[1][0] - targetPoints[0][0]) / 2,
      y: totalHeight / 2,
      fontSize: 12,
      fill: '#666',
      align: 'center',
    });
    segmentLabel.offsetX(segmentLabel.width() / 2);
    segmentLabel.offsetY(segmentLabel.height() / 2);
    gasGroup.add(segmentLabel);

    // 添加子图形的事件
    gasGroup.on('dragstart', () => {
      gasGroup.opacity(0.7);
    });

    gasGroup.on('dragend', (e: any) => {
      gasGroup.opacity(1);
      // 更新 copydata 中的坐标
      segment.momcolumnnumber = Math.round(e.target.x());
      segment.momlinenumber = Math.round(e.target.y());
      console.log("拖拽结束",segment.momcolumnnumber, segment.momlinenumber);
    });

    gasGroup.on('click', () => {
      console.log('点击了气割图形:', gasGroup.id(), data);
      emit('itemClick', gasGroup.id(), data);
    });

    // 将子图形添加到图层和映射中
    shapesMap[`${data.id}_gas_${index}`] = gasGroup;
    layer.add(gasGroup);
  });
}

// 初始化 Konva 画布
const initKonva = () => {
  if (!NEWDRAW.value) return;

  // 清理旧的实例
  if (Stage.value) {
    Stage.value.destroy();
  }

  // 创建 Stage
  Stage.value = new Konva.Stage({
    container: NEWDRAW.value as HTMLDivElement,
    width: NEWDRAW.value.offsetWidth,
    height: NEWDRAW.value.offsetHeight,
  });
  
  // 创建 Layer
  Layer.value = new Konva.Layer();
  Stage.value.add(Layer.value);

  // 渲染所有图形
  renderShapes();

  // 监听窗口大小变化
  window.addEventListener('resize', handleResize);
};

// 渲染所有图形
const renderShapes = () => {
  if (!Layer.value) return;

  // 清空图层
  Layer.value.destroyChildren();
  shapesList.value = {};

  dataList.value.forEach((item) => {
    if (!item.id) return;

    // 创建图形组
    const group = new Konva.Group({
      id: item.id,
      x: item.momcolumnnumber,
      y: item.momlinenumber,
      draggable: true,
    });

    // 根据类型绘制
    switch (item.type) {
      case 'rect':
        drawRect(group, item);
        break;
      case 'kong':
        drawKong(group, item);
        break;
      case 'gas':
        drawGas(group, item);
        break;
      case 'gasrect':
        // gasrect 类型需要展开为多个 gas 图形
        drawGasRect(group, item, Layer.value, shapesList.value);
        break;
    }

    // 添加拖拽事件
    group.on('dragstart', () => {
      group.opacity(0.7);
    });

    group.on('dragend', (e: any) => {
      group.opacity(1);
      // 更新数据中的位置
      item.momcolumnnumber = Math.round(e.target.x());
      item.momlinenumber = Math.round(e.target.y());
      console.log("拖拽结束",item.momcolumnnumber, item.momlinenumber);
      
    });

    // 添加点击事件
    group.on('click', () => {
      console.log('点击了图形:', item.id, item);
      emit('itemClick', item.id, item);
    });

    shapesList.value[item.id] = group;
    Layer.value.add(group);
  });

  console.log("图形",shapesList.value);

  Layer.value.batchDraw();
};

// 窗口大小调整
const handleResize = () => {
  if (NEWDRAW.value && Stage.value) {
    Stage.value.width(NEWDRAW.value.offsetWidth);
    Stage.value.height(NEWDRAW.value.offsetHeight);
    Stage.value.batchDraw();
  }
};


// 暴露方法
defineExpose({
  initKonva,
  renderShapes,
  Stage: Stage,
  Layer: Layer,
  shapesList: shapesList,
  generateSampleData,
  DRAW: NEWDRAW,
});

</script>

<style scoped>
#NEWDRAW {
  width: 100%;
  height: 100%;
  min-height: 600px;
  background: #f5f5f5;
}
</style>
