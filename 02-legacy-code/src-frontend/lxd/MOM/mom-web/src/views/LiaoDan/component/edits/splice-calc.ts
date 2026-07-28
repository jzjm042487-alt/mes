/**
 * 图形相邻边计算模块
 * 用于分析图形顶点坐标，计算相邻图形之间的邻接关系
 */

type Point = number[]

interface ShapeData {
  id: string;
  points: Point[];
  type: string;
}

interface Edge {
  startPoint: Point;
  endPoint: Point;
  centerX: number;
  centerY: number;
  angle: number;
  length: number;
}

interface BoundingBox {
  minX: number;
  maxX: number;
  minY: number;
  maxY: number;
}

interface AdjacencyResult {
  shapeAId: string;
  shapeBId: string;
  adjacencyType: 'horizontal' | 'vertical';
  edgeA: Edge;
  edgeB: Edge;
  overlapLength: number;
}

interface EdgeIdentification {
  leftEdges: Edge[];
  rightEdges: Edge[];
  topEdges: Edge[];
  bottomEdges: Edge[];
}

/**
 * 图形类
 * 用于封装单个图形的数据和操作
 */
class Shape {
  private readonly id: string;
  private readonly type: string;
  private readonly points: Point[];
  private readonly boundingBox: BoundingBox;
  private readonly edges: Edge[];

  constructor(data: ShapeData) {
    this.id = data.id;
    this.type = data.type;
    this.points = data.points;
    this.boundingBox = this.calculateBoundingBox();
    this.edges = this.generateEdges();
  }

  getId(): string {
    return this.id;
  }

  getType(): string {
    return this.type;
  }

  getPoints(): Point[] {
    return [...this.points];
  }

  getBoundingBox(): BoundingBox {
    return { ...this.boundingBox };
  }

  getEdges(): Edge[] {
    return [...this.edges];
  }

  private calculateBoundingBox(): BoundingBox {
    if (this.points.length === 0) {
      return { minX: 0, maxX: 0, minY: 0, maxY: 0 };
    }

    const xValues = this.points.map(p => p[0]);
    const yValues = this.points.map(p => p[1]);

    return {
      minX: Math.min(...xValues),
      maxX: Math.max(...xValues),
      minY: Math.min(...yValues),
      maxY: Math.max(...yValues)
    };
  }

  private generateEdges(): Edge[] {
    const edges: Edge[] = [];
    const pointCount = this.points.length;

    for (let i = 0; i < pointCount; i++) {
      const startPoint = this.points[i];
      const endPoint = this.points[(i + 1) % pointCount];

      edges.push({
        startPoint,
        endPoint,
        centerX: (startPoint[0] + endPoint[0]) / 2,
        centerY: (startPoint[1] + endPoint[1]) / 2,
        angle: Math.atan2(endPoint[1] - startPoint[1], endPoint[0] - startPoint[0]),
        length: Math.sqrt(
          Math.pow(endPoint[0] - startPoint[0], 2) + 
          Math.pow(endPoint[1] - startPoint[1], 2)
        )
      });
    }

    return edges;
  }

  /**
   * 识别图形的左右边缘
   */
  private identifyLeftRightEdges(): { leftEdges: Edge[]; rightEdges: Edge[] } {
    const leftEdges: Edge[] = [];
    const rightEdges: Edge[] = [];
    
    // 计算图形的中心点
    const centerX = this.points.reduce((sum, point) => sum + point[0], 0) / this.points.length;
    
    const edgeTypes: Array<{ edge: Edge; type: 'left' | 'right'; distance: number }> = [];
    
    for (const edge of this.edges) {
      const edgeCenterX = (edge.startPoint[0] + edge.endPoint[0]) / 2;
      
      if (Math.abs(edgeCenterX - centerX) < 0.1) continue;
      else if (edgeCenterX < centerX) {
        edgeTypes.push({ edge, type: 'left', distance: centerX - edgeCenterX });
      } else {
        edgeTypes.push({ edge, type: 'right', distance: edgeCenterX - centerX });
      }
    }
    
    const leftEdgeCandidates = edgeTypes.filter(item => item.type === 'left');
    const rightEdgeCandidates = edgeTypes.filter(item => item.type === 'right');
    
    leftEdgeCandidates.sort((a, b) => b.distance - a.distance);
    rightEdgeCandidates.sort((a, b) => b.distance - a.distance);
    
    if (leftEdgeCandidates.length > 0) leftEdges.push(leftEdgeCandidates[0].edge);
    if (rightEdgeCandidates.length > 0) rightEdges.push(rightEdgeCandidates[0].edge);
    
    return { leftEdges, rightEdges };
  }

  /**
   * 检查点是否在直线上（给定公差）
   */
  private isPointOnLine(point: Point, lineStart: Point, lineEnd: Point, tolerance: number): boolean {
    // 计算线段长度
    const lineLength = Math.sqrt(
      Math.pow(lineEnd[0] - lineStart[0], 2) + Math.pow(lineEnd[1] - lineStart[1], 2)
    );
    
    // 计算点到线段的距离
    const distance = Math.abs(
      (lineEnd[1] - lineStart[1]) * point[0] - 
      (lineEnd[0] - lineStart[0]) * point[1] + 
      lineEnd[0] * lineStart[1] - 
      lineEnd[1] * lineStart[0]
    ) / lineLength;
    
    // 检查点是否在线段上（距离小于公差）
    if (distance > tolerance) return false;
    
    // 检查点是否在线段的端点之间
    const dotProduct = 
      (point[0] - lineStart[0]) * (lineEnd[0] - lineStart[0]) + 
      (point[1] - lineStart[1]) * (lineEnd[1] - lineStart[1]);
    
    if (dotProduct < 0) return false;
    
    const squaredLength = 
      (lineEnd[0] - lineStart[0]) * (lineEnd[0] - lineStart[0]) + 
      (lineEnd[1] - lineStart[1]) * (lineEnd[1] - lineStart[1]);
    
    return dotProduct <= squaredLength;
  }

  /**
   * 检查点是否在右边缘上
   */
  isPointOnRightEdge(point: Point, tolerance: number = 0.1): boolean {
    const { rightEdges } = this.identifyLeftRightEdges();
    
    // 检查点是否在任何右边缘上
    for (const edge of rightEdges) {
      if (this.isPointOnLine(point, edge.startPoint, edge.endPoint, tolerance)) {
        return true;
      }
    }
    
    return false;
  }

  /**
   * 检查点是否在左边缘上
   */
  isPointOnLeftEdge(point: Point, tolerance: number = 0.1): boolean {
    const { leftEdges } = this.identifyLeftRightEdges();
    
    // 检查点是否在任何左边缘上
    for (const edge of leftEdges) {
      if (this.isPointOnLine(point, edge.startPoint, edge.endPoint, tolerance)) {
        return true;
      }
    }
    
    return false;
  }

  /**
   * 识别图形的上下边缘
   */
  private identifyTopBottomEdges(): { topEdges: Edge[]; bottomEdges: Edge[] } {
    const topEdges: Edge[] = [];
    const bottomEdges: Edge[] = [];
    
    // 找出所有边缘中的最小和最大y值
    let minYEdge: Edge | null = null;
    let maxYEdge: Edge | null = null;
    let minY = Infinity;
    let maxY = -Infinity;
    
    for (const edge of this.edges) {
      // 计算边缘的y范围
      const edgeMinY = Math.min(edge.startPoint[1], edge.endPoint[1]);
      const edgeMaxY = Math.max(edge.startPoint[1], edge.endPoint[1]);
      
      // 更新最小y边缘
      if (edgeMinY < minY) {
        minY = edgeMinY;
        minYEdge = edge;
      }
      
      // 更新最大y边缘
      if (edgeMaxY > maxY) {
        maxY = edgeMaxY;
        maxYEdge = edge;
      }
    }
    
    // 如果找到最小和最大y边缘，则它们是顶边缘和底边缘
    if (minYEdge) {
      topEdges.push(minYEdge);
    }
    if (maxYEdge) {
      bottomEdges.push(maxYEdge);
    }
    
    return { topEdges, bottomEdges };
  }

  /**
   * 检查点是否在顶边缘上
   */
  isPointOnTopEdge(point: Point, tolerance: number = 0.1): boolean {
    const { topEdges } = this.identifyTopBottomEdges();
    
    // 检查点是否在任何顶边缘上
    for (const edge of topEdges) {
      if (this.isPointOnLine(point, edge.startPoint, edge.endPoint, tolerance)) {
        return true;
      }
    }
    
    return false;
  }

  /**
   * 检查点是否在底边缘上
   */
  isPointOnBottomEdge(point: Point, tolerance: number = 0.1): boolean {
    const { bottomEdges } = this.identifyTopBottomEdges();
    
    // 检查点是否在任何底边缘上
    for (const edge of bottomEdges) {
      if (this.isPointOnLine(point, edge.startPoint, edge.endPoint, tolerance)) {
        return true;
      }
    }
    
    return false;
  }
}

/**
 * 拼接收计算类
 * 用于分析图形之间的相邻关系
 */
class SpliceCalc {
  private readonly shapes: Map<string, Shape>;
  private readonly tolerance: number;

  constructor(shapesData: ShapeData[] = [], tolerance: number = 1) {
    this.tolerance = tolerance;
    this.shapes = this.initializeShapes(shapesData);
  }

  /**
   * 初始化图形数据
   */
  private initializeShapes(shapesData: ShapeData[]): Map<string, Shape> {
    const shapeMap = new Map<string, Shape>();

    for (const data of shapesData) {
      if (!data.id) {
        console.warn('Shape data missing ID, skipping:', data);
        continue;
      }

      const normalizedPoints = this.normalizePoints(data.points);
      const shape = new Shape({
        id: data.id,
        type: data.type,
        points: normalizedPoints
      });

      shapeMap.set(data.id, shape);
    }

    return shapeMap;
  }

  /**
   * 规范化点数据，确保格式统一
   */
  private normalizePoints(points: Point[] | number[][]): Point[] {
    if (points.length === 0) {
      return [];
    }

    const firstPoint = points[0];
    if (Array.isArray(firstPoint) && typeof firstPoint[0] === 'number') {
      return (points as number[][]).map(point => {
        const p = point as Point;
        p[0] = point[0];
        p[1] = point[1];
        return p;
      });
    }

    return points as Point[];
  }

  /**
   * 添加或更新图形数据
   */
  addShape(data: ShapeData): void {
    const normalizedPoints = this.normalizePoints(data.points);
    const shape = new Shape({
      id: data.id,
      type: data.type,
      points: normalizedPoints
    });

    this.shapes.set(data.id, shape);
  }

  /**
   * 移除图形
   */
  removeShape(id: string): boolean {
    return this.shapes.delete(id);
  }

  /**
   * 清空所有图形
   */
  clear(): void {
    this.shapes.clear();
  }

  /**
   * 获取所有图形ID
   */
  getShapeIds(): string[] {
    return Array.from(this.shapes.keys());
  }

  /**
   * 根据ID获取图形
   */
  getShape(id: string): Shape | undefined {
    return this.shapes.get(id);
  }

  /**
   * 识别图形的四边
   */
  identifyEdges(shape: Shape): EdgeIdentification {
    const edges = shape.getEdges();
    const tolerance = this.tolerance;

    const result: EdgeIdentification = {
      leftEdges: [],
      rightEdges: [],
      topEdges: [],
      bottomEdges: []
    };

    for (const edge of edges) {
      const startOnRight = shape.isPointOnRightEdge(edge.startPoint, tolerance);
      const endOnRight = shape.isPointOnRightEdge(edge.endPoint, tolerance);
      const startOnLeft = shape.isPointOnLeftEdge(edge.startPoint, tolerance);
      const endOnLeft = shape.isPointOnLeftEdge(edge.endPoint, tolerance);
      const startOnTop = shape.isPointOnTopEdge(edge.startPoint, tolerance);
      const endOnTop = shape.isPointOnTopEdge(edge.endPoint, tolerance);
      const startOnBottom = shape.isPointOnBottomEdge(edge.startPoint, tolerance);
      const endOnBottom = shape.isPointOnBottomEdge(edge.endPoint, tolerance);

      if (startOnRight && endOnRight) {
        result.rightEdges.push(edge);
      } else if (startOnLeft && endOnLeft) {
        result.leftEdges.push(edge);
      } else if (startOnTop && endOnTop) {
        result.topEdges.push(edge);
      } else if (startOnBottom && endOnBottom) {
        result.bottomEdges.push(edge);
      }
    }

    return result;
  }

  /**
   * 检查两条边是否平行
   */
  areEdgesParallel(edge1: Edge, edge2: Edge): boolean {
    let angleDiff = Math.abs(edge1.angle - edge2.angle);
    
    // 标准化角度差到 [0, π] 范围
    angleDiff = angleDiff % Math.PI;
    
    return angleDiff < 0.1 || Math.abs(angleDiff - Math.PI) < 0.1;
  }

  /**
   * 计算两条边的重叠长度
   */
  calculateOverlap(edge1: Edge, edge2: Edge): number {
    // 计算两条平行边在垂直于它们的方向上的投影范围
    const [, range1, range2] = this.getProjectionRanges(edge1, edge2);
    
    const overlapStart = Math.max(range1.start, range2.start);
    const overlapEnd = Math.min(range1.end, range2.end);

    return Math.max(0, overlapEnd - overlapStart);
  }

  /**
   * 获取两条平行边在垂直于它们的方向上的投影范围
   */
  private getProjectionRanges(edge1: Edge, edge2: Edge): [string, { start: number; end: number }, { start: number; end: number }] {
    // 计算边的角度
    let angle = edge1.angle;
    
    // 标准化角度到 [0, π/2] 范围，以便判断投影方向
    angle = Math.abs(angle % Math.PI);
    if (angle > Math.PI / 2) {
      angle = Math.PI - angle;
    }
    
    // 如果角度接近0或π，说明边接近水平，投影到垂直方向（y轴）
    if (angle < 0.1) {
      return [
        'y',
        { start: Math.min(edge1.startPoint[1], edge1.endPoint[1]), end: Math.max(edge1.startPoint[1], edge1.endPoint[1]) },
        { start: Math.min(edge2.startPoint[1], edge2.endPoint[1]), end: Math.max(edge2.startPoint[1], edge2.endPoint[1]) }
      ];
    }
    // 如果角度接近π/2，说明边接近垂直，投影到水平方向（x轴）
    else if (Math.abs(angle - Math.PI / 2) < 0.1) {
      return [
        'x',
        { start: Math.min(edge1.startPoint[0], edge1.endPoint[0]), end: Math.max(edge1.startPoint[0], edge1.endPoint[0]) },
        { start: Math.min(edge2.startPoint[0], edge2.endPoint[0]), end: Math.max(edge2.startPoint[0], edge2.endPoint[0]) }
      ];
    }
    // 对于倾斜的边，根据角度决定投影方向
    else if (angle < Math.PI / 4) {
      // 接近水平的倾斜边，投影到y轴
      return [
        'y',
        { start: Math.min(edge1.startPoint[1], edge1.endPoint[1]), end: Math.max(edge1.startPoint[1], edge1.endPoint[1]) },
        { start: Math.min(edge2.startPoint[1], edge2.endPoint[1]), end: Math.max(edge2.startPoint[1], edge2.endPoint[1]) }
      ];
    } else {
      // 接近垂直的倾斜边，投影到x轴
      return [
        'x',
        { start: Math.min(edge1.startPoint[0], edge1.endPoint[0]), end: Math.max(edge1.startPoint[0], edge1.endPoint[0]) },
        { start: Math.min(edge2.startPoint[0], edge2.endPoint[0]), end: Math.max(edge2.startPoint[0], edge2.endPoint[0]) }
      ];
    }
  }


  /**
   * 检查两条边是否相邻
   */
  areEdgesAdjacent(edge1: Edge, edge2: Edge): boolean {
    if (!this.areEdgesParallel(edge1, edge2)) {
      return false;
    }

    const overlap = this.calculateOverlap(edge1, edge2);
    
    if (overlap < 0) {
      return false;
    }

    const gap = this.calculateGap(edge1, edge2);
    return gap < this.tolerance;
  }

  /**
   * 计算两条边之间的距离
   */
  private calculateGap(edge1: Edge, edge2: Edge): number {
    // 计算两条平行边之间的垂直距离
    const A = edge1.endPoint[1] - edge1.startPoint[1];
    const B = edge1.startPoint[0] - edge1.endPoint[0];
    const C = edge1.endPoint[0] * edge1.startPoint[1] - edge1.startPoint[0] * edge1.endPoint[1];
    
    // 计算edge2的两个端点到edge1所在直线的距离
    const distance1 = Math.abs(A * edge2.startPoint[0] + B * edge2.startPoint[1] + C) / Math.sqrt(A * A + B * B);
    const distance2 = Math.abs(A * edge2.endPoint[0] + B * edge2.endPoint[1] + C) / Math.sqrt(A * A + B * B);
    
    // 返回较小的距离作为间隙
    return Math.min(distance1, distance2);
  }

  /**
   * 查找两个图形之间的水平邻接关系
   */
  findHorizontalAdjacencies(
    shapeA: Shape, 
    shapeB: Shape
  ): AdjacencyResult[] {
    const adjacencies: AdjacencyResult[] = [];
    const edgesA = this.identifyEdges(shapeA);
    const edgesB = this.identifyEdges(shapeB);

    // 检查 A右边 与 B左边 的邻接
    for (const edgeA of edgesA.rightEdges) {
      for (const edgeB of edgesB.leftEdges) {
        if (this.areEdgesAdjacent(edgeA, edgeB)) {
          adjacencies.push({
            shapeAId: shapeA.getId(),
            shapeBId: shapeB.getId(),
            adjacencyType: 'horizontal',
            edgeA,
            edgeB,
            overlapLength: this.calculateOverlap(edgeA, edgeB)
          });
        }
      }
    }

    // 检查 B右边 与 A左边 的邻接
    for (const edgeB of edgesB.rightEdges) {
      for (const edgeA of edgesA.leftEdges) {
        if (this.areEdgesAdjacent(edgeB, edgeA)) {
          adjacencies.push({
            shapeAId: shapeB.getId(),
            shapeBId: shapeA.getId(),
            adjacencyType: 'horizontal',
            edgeA: edgeB,
            edgeB: edgeA,
            overlapLength: this.calculateOverlap(edgeB, edgeA)
          });
        }
      }
    }

    return adjacencies;
  }

  /**
   * 查找两个图形之间的垂直邻接关系
   */
  findVerticalAdjacencies(
    shapeA: Shape, 
    shapeB: Shape
  ): AdjacencyResult[] {
    const adjacencies: AdjacencyResult[] = [];
    const edgesA = this.identifyEdges(shapeA);
    const edgesB = this.identifyEdges(shapeB);

    // 检查 A底边 与 B顶边 的邻接
    for (const edgeA of edgesA.bottomEdges) {
      for (const edgeB of edgesB.topEdges) {
        if (this.areEdgesAdjacent(edgeA, edgeB)) {
          adjacencies.push({
            shapeAId: shapeA.getId(),
            shapeBId: shapeB.getId(),
            adjacencyType: 'vertical',
            edgeA,
            edgeB,
            overlapLength: this.calculateOverlap(edgeA, edgeB)
          });
        }
      }
    }

    // 检查 B底边 与 A顶边 的邻接
    for (const edgeB of edgesB.bottomEdges) {
      for (const edgeA of edgesA.topEdges) {
        if (this.areEdgesAdjacent(edgeB, edgeA)) {
          adjacencies.push({
            shapeAId: shapeB.getId(),
            shapeBId: shapeA.getId(),
            adjacencyType: 'vertical',
            edgeA: edgeB,
            edgeB: edgeA,
            overlapLength: this.calculateOverlap(edgeB, edgeA)
          });
        }
      }
    }

    return adjacencies;
  }

  /**
   * 主函数：查找所有图形之间的邻接关系
   */
  findAllAdjacencies(includeVertical: boolean = false): AdjacencyResult[] {
    const shapes = Array.from(this.shapes.values());
    const adjacencies: AdjacencyResult[] = [];

    for (let i = 0; i < shapes.length; i++) {
      for (let j = i + 1; j < shapes.length; j++) {
        const shapeA = shapes[i];
        const shapeB = shapes[j];

        // 查找水平邻接
        const horizontalAdjacencies = this.findHorizontalAdjacencies(shapeA, shapeB);
        adjacencies.push(...horizontalAdjacencies);

        // 如果需要，查找垂直邻接
        if (includeVertical) {
          const verticalAdjacencies = this.findVerticalAdjacencies(shapeA, shapeB);
          adjacencies.push(...verticalAdjacencies);
        }
      }
    }

    return adjacencies;
  }

  /**
   * 获取特定图形的邻接关系
   */
  getAdjacenciesForShape(shapeId: string, includeVertical: boolean = false): AdjacencyResult[] {
    const targetShape = this.shapes.get(shapeId);
    
    if (!targetShape) {
      console.warn(`Shape with id ${shapeId} not found`);
      return [];
    }

    const shapes = Array.from(this.shapes.values());
    const adjacencies: AdjacencyResult[] = [];

    for (const shape of shapes) {
      if (shape.getId() === shapeId) continue;

      const horizontalAdjacencies = this.findHorizontalAdjacencies(targetShape, shape);
      adjacencies.push(...horizontalAdjacencies.filter(a => 
        a.shapeAId === shapeId || a.shapeBId === shapeId
      ));

      if (includeVertical) {
        const verticalAdjacencies = this.findVerticalAdjacencies(targetShape, shape);
        adjacencies.push(...verticalAdjacencies.filter(a => 
          a.shapeAId === shapeId || a.shapeBId === shapeId
        ));
      }
    }

    return adjacencies;
  }

  /**
   * 生成邻接关系摘要
   */
  generateAdjacencySummary(adjacencies: AdjacencyResult[]): string {
    const summary: { [key: string]: number } = {};
    
    for (const adjacency of adjacencies) {
      const key = `${adjacency.shapeAId}-${adjacency.shapeBId}`;
      const reverseKey = `${adjacency.shapeBId}-${adjacency.shapeAId}`;
      
      if (!summary[key] && !summary[reverseKey]) {
        summary[key] = 0;
      }
      summary[key]++;
    }

    return JSON.stringify(summary, null, 2);
  }
}

export { 
  SpliceCalc, 
  Shape, 
};

export default SpliceCalc;
