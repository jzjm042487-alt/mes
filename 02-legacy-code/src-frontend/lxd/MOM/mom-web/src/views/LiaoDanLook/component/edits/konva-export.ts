import Konva from 'konva';

interface ExportOptions {
  padding?: number;
  pixelRatio?: number;
  mimeType?: string;
  quality?: number;
  backgroundColor?: string | null;
}

interface ShapeInfo {
  id: string;
  name: string;
  type: string;
  data: string;
  position: { x: number; y: number };
  size: { width: number; height: number };
}

class KonvaShapeExporter {
  
  constructor() {
  }
  
  // 转换单个图形
  exportShape(shape: Konva.Node, options: ExportOptions = {}, size?: { width: number; height: number }): string {
    const {
      padding = 10,
      pixelRatio = 2,
      mimeType = 'image/png',
      quality = 1,
      backgroundColor = null
    } = options;
    
    
    // 如果没有传入size，则计算图形的实际尺寸
    const shapeSize = size || this.getShapeSize(shape);
    
    // Word文档最大宽度
    // const WORD_MAX_WIDTH = 600;
    
    // 计算缩放比例以适应Word宽度
    // 规则：图形宽度 <= 600时保持原大小，> 600时按比例缩小
    // const scale = Math.min(1, WORD_MAX_WIDTH / shapeSize.width);
    const scale = 1;
    
    // 使用缩放后的尺寸创建临时stage
    const width = shapeSize.width + 2*padding + shape.x() * scale;
    const height = shapeSize.height + 2*padding + shape.y() * scale;
    
    const tempStage = new Konva.Stage({
      container: document.createElement('div'),
      width: width,
      height: height
    });
    
    const tempLayer = new Konva.Layer();
    tempStage.add(tempLayer);
    
    // 如果有背景色
    if (backgroundColor) {
      const bg = new Konva.Rect({
        width: width,
        height: height,
        fill: backgroundColor
      });
      tempLayer.add(bg);
    }
    
    const cloned = shape.clone();
    
    // 应用缩放并放置在临时stage中
    tempStage.scale({ x: scale, y: scale });
    cloned.x(padding);
    cloned.y(padding);
    
    tempLayer.add(cloned);
    tempLayer.draw();
    
    const dataURL = tempStage.toDataURL({
      pixelRatio,
      mimeType,
      quality
    });
    
    tempStage.destroy();
    
    return dataURL;
  }


  // 获取图形的实际尺寸
  private getShapeSize(shape: Konva.Node): { width: number; height: number } {
    // 对于Group，使用getClientRect()获取实际尺寸
    if (shape.className === 'Group') {
      const rect = shape.getClientRect();
      return { width: rect.width, height: rect.height };
    }
    
    // 对于Circle，使用半径计算直径
    if (shape.className === 'Circle') {
      const radius = (shape as Konva.Circle).radius() || 0;
      return { width: radius * 2, height: radius * 2 };
    }
    
    // 对于Ellipse，使用半径X和半径Y
    if (shape.className === 'Ellipse') {
      const ellipse = shape as Konva.Ellipse;
      const radiusX = ellipse.radiusX() || 0;
      const radiusY = ellipse.radiusY() || 0;
      return { width: radiusX * 2, height: radiusY * 2 };
    }
    
    // 对于Line，计算所有点的边界框
    if (shape.className === 'Line') {
      const line = shape as Konva.Line;
      const points = line.points();
      if (points.length > 0) {
        let minX = points[0];
        let maxX = points[0];
        let minY = points[1];
        let maxY = points[1];
        
        for (let i = 0; i < points.length; i += 2) {
          minX = Math.min(minX, points[i]);
          maxX = Math.max(maxX, points[i]);
          if (i + 1 < points.length) {
            minY = Math.min(minY, points[i + 1]);
            maxY = Math.max(maxY, points[i + 1]);
          }
        }
        
        return { width: maxX - minX, height: maxY - minY };
      }
    }
    
    // 对于Text，计算文本的实际尺寸
    if (shape.className === 'Text') {
      const text = shape as Konva.Text;
      const textWidth = text.width();
      const textHeight = text.height();
      return { width: textWidth, height: textHeight };
    }
    
    // 对于Arc，使用外接矩形尺寸
    if (shape.className === 'Arc') {
      const arc = shape as Konva.Arc;
      const outerRadius = arc.outerRadius() || 0;
      
      // 简化计算，使用外接矩形
      const width = outerRadius * 2;
      const height = outerRadius * 2;
      return { width, height };
    }
    
    // 对于其他图形，尝试使用getClientRect()
    try {
      const rect = shape.getClientRect();
      return { width: rect.width, height: rect.height };
    } catch (e) {
      // 如果getClientRect()失败，使用width()和height()
      return { width: shape.width() || 0, height: shape.height() || 0 };
    }
  }

  // 获取图形信息列表
  getShapeInfoList(layer: Konva.Layer, options: ExportOptions = {}): ShapeInfo[] {
    const shapes = layer.getChildren((node) => 
      !['Stage', 'Layer', 'Group'].includes(node.className) && !!node.id()
    );

    // 最后创建一个Group，包含所有图形
    const group = new Konva.Group({
      x: 0,
      y: 0,

    });
    // 最小的x坐标和最小的y坐标
    let minX = 0;
    let minY = 0;
    shapes.forEach(shape => { 
      // 记录所有图形的x,y坐标
      minX = Math.min(minX, shape.x());
      minY = Math.min(minY, shape.y());
    });
    shapes.forEach(shape => { 
      // 移动所有图形到Group的左上角
      const _shape = shape.clone();
      _shape.x(shape.x() - minX - 20);
      _shape.y(shape.y() - minY - 20);
      group.add(_shape);
    });

    shapes.push(group);
    
    return shapes.map((shape, index) => {
      const size = this.getShapeSize(shape);
      return {
        id: shape.id(),
        name: shape.name() || shape.className,
        type: shape.attrs.type,
        data: this.exportShape(shape, options, size),
        position: { x: shape.x(), y: shape.y() },
        size
      };
    });
  }
  
  // 清空缓存
  clearCache(): void {
  }

  // 导出整个画板为图片
  exportStage(stage: Konva.Stage, options: ExportOptions = {}, drawData: any = {}): any {
    const {
      padding = 0,
      pixelRatio = 2,
      mimeType = 'image/png',
      quality = 1,
    } = options;


    // 使用画板的原始大小
    const width = stage.width() + 2 * padding;
    const height = stage.height() + 2 * padding;

    // 导出为DataURL
    const dataURL = stage.toDataURL({
      pixelRatio,
      mimeType,
      quality
    });

    
    return {
      ...drawData,
      size: { width, height },
      position: { x: padding, y: padding },
      data: dataURL,
    };
  }
}

// 使用示例
// 1. 导出单个图形
// const exporter = new KonvaShapeExporter();
// const shapesData = exporter.exportAll(myLayer, {
//   padding: 20,
//   backgroundColor: 'white',
//   pixelRatio: 3
// });

// 2. 导出整个画板
// const exporter = new KonvaShapeExporter();
// const stageDataURL = exporter.exportStage(myStage, {
//   padding: 10, // 可选，默认0
//   backgroundColor: 'white', // 可选，默认null
//   pixelRatio: 2, // 可选，默认2
//   mimeType: 'image/png', // 可选，默认'image/png'
//   quality: 1 // 可选，默认1
// });
// 
// // 然后可以将dataURL用于图片显示或下载
// const img = document.createElement('img');
// img.src = stageDataURL;
// document.body.appendChild(img);

export { KonvaShapeExporter };
export type { ExportOptions, ShapeInfo };