<!-- 装配编组组件 -->
<template>
  <el-dialog v-model="visible" title="装配编组" :before-close="() => { visible = false }" top="3vh" width="90%">
    <!-- 步骤区域 -->
    <div class="step-bar">
      <div class="step-buttons">
        <el-tag
          v-for="(_, index) in steps"
          :key="index"
          :type="currentStep === index ? 'primary' : 'info'"
          class="step-tag"
          @click="selectStep(index)"
          :closable="false"
        >
          编组步骤{{ index + 1 }}
        </el-tag>
        <el-button type="primary" @click="addStep" size="small">
          继续编组
        </el-button>
        <el-button @click="resetGroup" size="small" v-if="steps.length > 1" type="danger">
          重新编组
        </el-button>
      </div>
      <div class="step-hint">
        <span v-if="currentStep !== null">
          <span v-if="currentStep === 0">
            步骤1：请选择需要编组的图形（可多选）
          </span>
          <span v-else>
            当前编组已包含 {{ getCumulativeShapeCount(currentStep) }} 个图形，
            本步骤新增 {{ steps[currentStep].shapeIds.length }} 个图形
          </span>
          <span v-if="steps[currentStep]?.shapeIds.length === 0" style="color: #e6a23c;">（请在画布上点击图形进行选择）</span>
        </span>
      </div>
    </div>

    <!-- 画布区域 -->
    <div id="DRAGLIST" ref="KONVADRAW" class="konva-container"></div>

    <!-- 已选图形列表 -->
    <div class="selected-list" v-if="currentStep !== null && steps[currentStep]?.shapeIds.length > 0">
      <span class="selected-label">本步骤新增图形：</span>
      <div class="shape-tags">
        <el-tag
          v-for="id in steps[currentStep].shapeIds"
          :key="id"
          class="shape-tag"
          :closable="false"
        >
          <!-- @close="removeShapeFromStep(id)" -->
          {{ getShapeDisplayText(id) }}
        </el-tag>
      </div>
    </div>

    <!-- 编组预览 -->
    <div class="group-preview" v-if="currentStep !== null">
      <span class="preview-label">当前编组预览（共 {{ getCumulativeShapeCount(currentStep) }} 个图形）：</span>
      <div class="shape-tags">
        <el-tag
          v-for="id in getCumulativeShapeIds(currentStep)"
          :key="id"
          :type="isNewShapeInCurrentStep(id) ? 'success' : 'info'"
          class="shape-tag"
          :closable="false"
        >
          {{ getShapeDisplayText(id) }}
        </el-tag>
      </div>
    </div>

    <template #footer>
      <el-button type="primary" @click="confirmGroup">确认编组</el-button>
      <el-button @click="visible = false">取消</el-button>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import Konva from 'konva';
import { computed, inject, nextTick, ref, watch } from 'vue';
import { DrawItem, DrawData } from '../../types/liaodan';
import { debounce, deepClone } from '@/utils/tool';
import { Group } from 'konva/lib/Group';
import { ElMessage } from 'element-plus';

/* 特殊属性 */
const props = defineProps({
  Data: { type: Object as () => DrawData, required: true },
  Width: { type: Number, default: 700 },
  wRatio: { type: Number, default: 1, required: true },
  hRatio: { type: Number, default: 4 },
  typeFilter: { type: Array as () => string[], default: () => [] },
  isEdit: { type: Boolean, default: true },
  momdatumterminal: { type: String, default: '左' },
  initData: { type: Object as () => any, default: () => (null) },
  scale: { type: Number, default: 1 },
})

defineEmits({
  clickItem: (data: any, event: any) => true,
  calcParams: () => true,
  init: (dom: any) => true,
  setScale: (scale: number) => true,
});
const _headData = inject<any>('headData');
void _headData;

const dataList = computed(() => {
  let list = Object.values(props.Data);
  if (props.typeFilter.length !== 0) {
    list = list.filter(item => props.typeFilter.includes(item.type));
  }
  list.sort((a, b) => a.zindex || 0 - b.zindex || 0);
  return list;
})

/* ✨ 变量声明 */
const visible = ref(false);
const KONVADRAW = ref();
const Stage = ref<any>(null);
const ImageList = ref<{ [id: string]: any }>({});
const Layer = ref<any>(null);
const shapesList = ref<{ [id: string]: Group }>({});
const inteHeight = ref(100);

/* ✨ 编组相关变量 */
interface StepData {
  shapeIds: string[]; // 当前步骤新增的图形ID列表
}
const steps = ref<StepData[]>([
  { shapeIds: [] }
]);
const currentStep = ref(0);
const currentStepNewShapes = ref<Set<string>>(new Set()); // 当前步骤新增的图形
const shapeNameMap = ref<{ [id: string]: string }>({}); // 图形ID到名称的映射

// 主编组（整个装配过程的最终编组）
let mainGroup: any = null;
// 暂存区：每个步骤的图形快照
const stepSnapshots = ref<{ [stepIndex: number]: any }>({});
// 暂存区 Layer
let snapshotLayer: any = null;
// 编组中所有图形的原始绝对位置记录（用于恢复）
const shapeOriginalPositions = ref<{ [id: string]: { absX: number, absY: number } }>({});
// 图形主体的原始颜色记录
const shapeBodyOriginalColors = ref<{ [id: string]: { stroke: string, fill: string } }>({});
// 是否已初始化（避免首次 rebuildGroup 时误恢复位置）
let isInitialized = false;

/* ✨ 功能操作 */

// 获取图形显示文本
const getShapeDisplayText = (id: string): string => {
  const item = dataList.value.find(d => d.id === id);
  if (item) {
    const length = item.momrequiredlength || '-';
    const number = item.momrequirednumber || '-';
    return `L=${length}(${number}根)`;
  }
  return shapeNameMap.value[id] || id;
};

// 获取截至指定步骤的累计图形ID列表
const getCumulativeShapeIds = (stepIndex: number): string[] => {
  const ids: string[] = [];
  for (let i = 0; i <= stepIndex; i++) {
    steps.value[i].shapeIds.forEach(id => {
      if (!ids.includes(id)) {
        ids.push(id);
      }
    });
  }
  return ids;
};

// 获取截至指定步骤的累计图形数量
const getCumulativeShapeCount = (stepIndex: number): number => {
  return getCumulativeShapeIds(stepIndex).length;
};

// 判断图形是否是当前步骤新增的
const isNewShapeInCurrentStep = (id: string): boolean => {
  return currentStep.value !== null && steps.value[currentStep.value].shapeIds.includes(id);
};

/**
 * 添加新步骤
 * 将上一步选中的图形和主编组合并，再复制一份图形数据（类似暂存区），这样每个步骤都可以单独查看
 * */ 
const addStep = () => {
  if (currentStep.value !== null && steps.value[currentStep.value].shapeIds.length === 0) {
    ElMessage.warning('请先选择图形再继续编组');
    return;
  }

  steps.value.push({ shapeIds: [] });
  currentStep.value = steps.value.length - 1;
  ElMessage.success(`已添加步骤${steps.value.length}`);
  rebuildGroup();
};

// 重新编组
const resetGroup = () => {
  init();
};

// 选择步骤
const selectStep = (index: number) => {
  if (index === currentStep.value) {
    return;
  }
  currentStep.value = index;
  currentStepNewShapes.value = new Set(steps.value[index].shapeIds);
  // 显示暂存区中的快照
  showStepSnapshot(index);
  // 显示主编组并更新颜色
  showMainGroup();
  // 更新图形颜色（主编组中橙色，当前选中蓝色）
  updateShapeSelection();
};

// 构建/重建主编组（包含暂存区功能）
const rebuildGroup = () => {
  // 首次调用时，isInitialized 为 false，需要初始化
  if (!isInitialized) {
    isInitialized = true;
    // 初始化时记录所有图形的当前绝对位置
    Object.keys(shapesList.value).forEach(id => {
      const shape = shapesList.value[id];
      if (shape && !shapeOriginalPositions.value[id]) {
        const absPos = shape.getAbsolutePosition();
        shapeOriginalPositions.value[id] = {
          absX: absPos.x,
          absY: absPos.y
        };
      }
    });
  }

  // 保存当前步骤的快照到暂存区
  saveStepSnapshot();

  // 获取截至当前步骤的所有图形ID
  const allShapeIds = getCumulativeShapeIds(currentStep.value);
  if (allShapeIds.length === 0) {
    Layer.value?.batchDraw();
    return;
  }

  // 销毁旧的 mainGroup
  if (!mainGroup) {
    // 创建新的主组
    mainGroup = new Konva.Group({
      draggable: true,
      name: 'mainGroup'
    });
  }

  // 将每个图形添加到主组中（保持绝对位置）
  allShapeIds.forEach(id => {
    const shape = shapesList.value[id];
    if (shape) {
      const originalPos = shapeOriginalPositions.value[id];

      // 先从原父级移除（如果已经在某个父级中）
      shape.remove();

      if (originalPos) {
        // 使用 setAbsolutePosition 保持绝对位置
        shape.setAbsolutePosition({ x: originalPos.absX, y: originalPos.absY });
      }

      // 设置图形不可单独拖动
      shape.draggable(false);

      // 添加到主组
      mainGroup.add(shape);
    }
  });

  // 将主组添加到 Layer
  Layer.value.add(mainGroup);

  // 更新主编组图形颜色
  updateMainGroupShapeColors();

  Layer.value.batchDraw();
  console.log('编组已重建，包含图形:', allShapeIds);
};

// 保存当前步骤的快照到暂存区
const saveStepSnapshot = () => {
  // 获取截至当前步骤的所有图形ID
  const allShapeIds = getCumulativeShapeIds(currentStep.value);
  if (allShapeIds.length === 0) {
    return;
  }

  // 创建快照组
  const snapshotGroup = new Konva.Group({
    name: `snapshot_step_${currentStep.value}`
  });

  // 复制图形到快照组
  allShapeIds.forEach(id => {
    const shape = shapesList.value[id];
    const originalPos = shapeOriginalPositions.value[id];
    if (shape && originalPos) {
      // 克隆图形
      const clonedShape = shape.clone();
      // 使用 setAbsolutePosition 保持绝对位置
      clonedShape.setAbsolutePosition({ x: originalPos.absX, y: originalPos.absY });
      // 设置不可拖动和不可交互
      clonedShape.draggable(false);
      snapshotGroup.add(clonedShape);
    }
  });

  // 保存到暂存区
  stepSnapshots.value[currentStep.value] = snapshotGroup;
  console.log(`步骤${currentStep.value}快照已保存到暂存区`);
};

// 切换步骤时显示暂存区的快照
const showStepSnapshot = (stepIndex: number) => {
  // 隐藏主组
  if (mainGroup) {
    mainGroup.hide();
  }

  // 隐藏其他快照
  Object.keys(stepSnapshots.value).forEach(key => {
    const snapshot = stepSnapshots.value[Number(key)];
    if (snapshot) {
      if (Number(key) === stepIndex) {
        // 显示目标步骤的快照
        if (!snapshot.parent) {
          snapshotLayer?.add(snapshot);
        }
        snapshot.show();
      } else {
        snapshot.hide();
      }
    }
  });

  Layer.value?.batchDraw();
};

// 隐藏暂存区，显示主编组
const showMainGroup = () => {
  // 隐藏所有快照
  Object.keys(stepSnapshots.value).forEach(key => {
    const snapshot = stepSnapshots.value[Number(key)];
    if (snapshot) {
      snapshot.hide();
    }
  });

  // 显示主组
  if (mainGroup) {
    mainGroup.show();
  }

  Layer.value?.batchDraw();
};

/* ✨ 事件监听 */

// 点击图形事件
const _handleClick = (e: any) => {
  const { id, parent } = e.target.attrs;
  const ID = parent || id;

  console.log(e);
  
  if (!ID || !shapesList.value[ID]) {
    return;
  }

  // 检查图形是否已经在之前的步骤中被编组
  const allPreviousShapeIds = getCumulativeShapeIds(currentStep.value);
  if (allPreviousShapeIds.includes(ID) && !steps.value[currentStep.value].shapeIds.includes(ID)) {
    ElMessage.warning('该图形已在之前的步骤中被编组，不能重复添加');
    // 打印已编组的图形
    console.log('已编组的图形', allPreviousShapeIds);
    return;
  }

  // 检查图形是否在主组中（已经编组）
  if (mainGroup) {
    const children = mainGroup.getChildren();
    const isInGroup = children.some((child: any) => child.id() === ID || child.attrs?.id === ID);
    if (isInGroup && !steps.value[currentStep.value].shapeIds.includes(ID)) {
      ElMessage.warning('该图形已在当前编组中');
      return;
    }
  }

  toggleShapeSelection(ID, e);
};
const handleClick = debounce(_handleClick, 50);

// 切换图形选中状态
const toggleShapeSelection = (id: string, e: any) => {
  if (!currentStepNewShapes.value.has(id)) {
    // 选中图形（添加到当前步骤）
    currentStepNewShapes.value.add(id);
    steps.value[currentStep.value].shapeIds.push(id);
    highlightShape(id, true);
  } else {
    // 取消选中（从当前步骤移除）
    currentStepNewShapes.value.delete(id);
    const idx = steps.value[currentStep.value].shapeIds.indexOf(id);
    if (idx > -1) {
      steps.value[currentStep.value].shapeIds.splice(idx, 1);
    }
    highlightShape(id, false);
  }

  // 阻止冒泡
  e.cancelBubble = true;
};

// 获取图形主体（isShape: true 的子图形）
const getShapeBody = (group: any): any => {
  if (!group) return null;
  const children = group.getChildren();
  for (let i = 0; i < children.length; i++) {
    if (children[i].getAttr('isShape') === true) {
      return children[i];
    }
  }
  return null;
};

// 高亮/取消高亮图形（设置图形主体颜色）
const highlightShape = (id: string, highlight: boolean) => {
  const shape = shapesList.value[id];
  if (shape) {
    const body = getShapeBody(shape);
    if (body) {
      // 保存原始颜色（仅在首次高亮时保存）
      if (highlight && !shapeBodyOriginalColors.value[id]) {
        shapeBodyOriginalColors.value[id] = {
          stroke: body.stroke() || 'black',
          fill: body.fill() || ''
        };
      }
      // 设置为蓝色
      if (highlight) {
        body.stroke('#409EFF');
        body.fill('#87C6F9');
      } else {
        // 恢复原始颜色
        const original = shapeBodyOriginalColors.value[id];
        if (original) {
          body.stroke(original.stroke);
          body.fill(original.fill);
        } else {
          body.stroke('black');
          body.fill('');
        }
      }
    }
    Layer.value.batchDraw();
  }
};

// 更新主编组中所有图形的颜色
const updateMainGroupShapeColors = () => {
  if (!mainGroup) return;
  const children = mainGroup.getChildren();
  const currentIds = new Set(steps.value[currentStep.value].shapeIds);

  children.forEach((shape: any) => {
    const id = shape.id() || shape.attrs?.id;
    const body = getShapeBody(shape);
    if (body) {
      if (currentIds.has(id)) {
        // 当前步骤选中的图形：蓝色（优先显示）
        body.stroke('#409EFF');
        body.fill('#87C6F9');
      } else {
        // 主编组中的图形：橙色
        body.stroke('#f60');
        body.fill('#FFD699');
      }
    }
  });
  Layer.value?.batchDraw();
};

// 更新所有图形的选中状态显示
const updateShapeSelection = () => {
  const currentIds = new Set(steps.value[currentStep.value].shapeIds);
  Object.keys(shapesList.value).forEach(id => {
    const isSelected = currentIds.has(id);
    const shape = shapesList.value[id];
    if (shape) {
      const body = getShapeBody(shape);
      if (body) {
        if (isSelected) {
          // 当前步骤选中的图形：蓝色
          body.stroke('#409EFF');
          body.fill('#87C6F9');
        } else {
          // 检查是否在主编组中
          if (mainGroup) {
            const children = mainGroup.getChildren();
            const inMainGroup = children.some((child: any) => child.id() === id || child.attrs?.id === id);
            if (inMainGroup) {
              // 主编组中的图形：橙色
              body.stroke('#f60');
              body.fill('#FFD699');
            } else {
              // 恢复原始颜色
              const original = shapeBodyOriginalColors.value[id];
              if (original) {
                body.stroke(original.stroke);
                body.fill(original.fill);
              } else {
                body.stroke('black');
                body.fill('');
              }
            }
          } else {
            // 恢复原始颜色
            const original = shapeBodyOriginalColors.value[id];
            if (original) {
              body.stroke(original.stroke);
              body.fill(original.fill);
            } else {
              body.stroke('black');
              body.fill('');
            }
          }
        }
      }
    }
  });
  Layer.value?.batchDraw();
};

/**
* 绘制孔组件
*/
const DrawKong = (group: Group, data: DrawItem) => {
  const imgId = data.momkzjsketchid;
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

/* ✨ 公共方法 */

// 解析数据
function parseData() {
  console.log("解析数据", dataList.value);

  reset();
  dataList.value.forEach((item: DrawItem, index: number) => {
    if (typeof item.momgraphdata === 'string') {
      item.momgraphdata = JSON.parse(item.momgraphdata);
    }
    const group = new Konva.Group(item.momgraphdata);
    item.momgraphdata.children?.forEach((child: any) => {
      if (child.className === 'Line') {
        child.attrs.fill = "transparent"
      }
      // @ts-ignore
      let shape = new Konva[child.className](child.attrs);
      shape.setAttrs({
        'id': item.id,
        'parent': item.parent
      });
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
        ctx.beginPath();
        ctx.moveTo(_points[0][0] - 1, _points[0][1] - 1);
        ctx.lineTo(_points[1][0] + 1, _points[1][1] - 1);
        ctx.lineTo(_points[2][0] + 1, _points[2][1] + 1);
        ctx.lineTo(_points[3][0] - 1, _points[3][1] + 1);
        ctx.closePath();
        ctx.clip();
      });
      if (item.hide) {
        group.hide();
      }
    }

    // 保存图形名称映射
    shapeNameMap.value[item.id] = item.mombomname || item.momgraphdata?.name || item.id;

    group.setAttrs({
      "draggable": true,
      id: item.id,
    })

    // 添加拖动事件监听，记录拖动后的位置
    group.on('dragend', () => {
      const absPos = group.getAbsolutePosition();
      shapeOriginalPositions.value[item.id] = {
        absX: absPos.x,
        absY: absPos.y
      };
      console.log(`图形 ${item.id} 新位置:`, absPos);
    });

    shapesList.value[item.id] = group;
    console.log("添加图形", group);

    Layer.value.add(group);
  })
}

// 初始化
const initKonva = () => {
  if (!KONVADRAW.value) { return; }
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

  // 创建主 Layer
  const layer = new Konva.Layer({
    fill: 'transparent',
    name: 'Layer 1',
  });
  Layer.value = layer;
  stage.add(layer);

  // 创建暂存区 Layer（用于显示步骤快照）
  snapshotLayer = new Konva.Layer({
    fill: 'transparent',
    name: 'SnapshotLayer'
  });
  stage.add(snapshotLayer);

  parseData();

  stage.on('click', handleClick);

  // 初始构建空的主组
  mainGroup = new Konva.Group({
    draggable: true,
    name: 'mainGroup'
  });
  Layer.value.add(mainGroup);

  Stage.value.batchDraw();
};

// 重置
function reset() {
  // 销毁主组
  if (mainGroup) {
    mainGroup.destroy();
    mainGroup = null;
  }

  // 销毁暂存区的所有快照
  Object.keys(stepSnapshots.value).forEach(key => {
    const snapshot = stepSnapshots.value[Number(key)];
    if (snapshot) {
      snapshot.destroy();
    }
  });
  stepSnapshots.value = {};

  // 恢复所有图形的原始状态
  Object.keys(shapeOriginalPositions.value).forEach(id => {
    const shape = shapesList.value[id];
    if (shape) {
      const originalPos = shapeOriginalPositions.value[id];
      // 使用 setAbsolutePosition 恢复绝对位置
      if (originalPos) {
        shape.setAbsolutePosition({ x: originalPos.absX, y: originalPos.absY });
      }
      // 恢复可拖动状态
      shape.draggable(true);
      // 恢复图形主体原始颜色
      const body = getShapeBody(shape);
      const originalColors = shapeBodyOriginalColors.value[id];
      if (body && originalColors) {
        body.stroke(originalColors.stroke);
        body.fill(originalColors.fill);
      } else if (body) {
        body.stroke('black');
        body.fill('');
      }
      // 从当前父级移除
      shape.remove();
      // 添加到 Layer
      Layer.value?.add(shape);
    }
  });

  shapeOriginalPositions.value = {};
  shapesList.value = {};
  shapeNameMap.value = {};
  shapeBodyOriginalColors.value = {};
  isInitialized = false;
}

// 初始化
const init = () => {
  visible.value = true;
  // 重置编组数据
  steps.value = [{ shapeIds: [] }];
  currentStep.value = 0;
  currentStepNewShapes.value = new Set();
  shapeOriginalPositions.value = {};
  shapeBodyOriginalColors.value = {};
  isInitialized = false;
  nextTick(() => {
    initKonva();
  })
}

// 确认编组
const confirmGroup = () => {
  // 校验：至少有一个步骤，且步骤1至少选择一个图形
  if (steps.value.length === 0 || steps.value[0].shapeIds.length === 0) {
    ElMessage.warning('请至少选择一个图形进行编组');
    return;
  }

  // 获取最终的编组数据
  const finalShapeIds = getCumulativeShapeIds(steps.value.length - 1);

  // 构建输出数据
  const groupData = {
    totalSteps: steps.value.length,
    finalShapeCount: finalShapeIds.length,
    steps: steps.value.map((step, index) => ({
      stepNumber: index + 1,
      shapeIds: step.shapeIds,
      shapeDetails: step.shapeIds.map(id => {
        const item = dataList.value.find(d => d.id === id);
        return {
          id: id,
          name: shapeNameMap.value[id] || id,
          momrequiredlength: item?.momrequiredlength,
          momrequirednumber: item?.momrequirednumber,
          displayText: getShapeDisplayText(id)
        };
      }),
      shapeCount: step.shapeIds.length
    })),
    allShapes: finalShapeIds.map(id => {
      const item = dataList.value.find(d => d.id === id);
      return {
        id: id,
        name: shapeNameMap.value[id] || id,
        momrequiredlength: item?.momrequiredlength,
        momrequirednumber: item?.momrequirednumber,
        displayText: getShapeDisplayText(id)
      };
    }),
    timestamp: new Date().toISOString()
  };

  console.log('========== 装配编组数据 ==========');
  console.log(JSON.stringify(groupData, null, 2));
  console.log('===================================');

  // 输出简要信息
  let summary = `编组完成！共 ${finalShapeIds.length} 个图形，分为 ${steps.value.length} 个步骤\n`;
  steps.value.forEach((step, index) => {
    summary += `  步骤${index + 1}：新增 ${step.shapeIds.length} 个图形\n`;
  });
  ElMessage.success(summary);

  visible.value = false;
}

// 监听缩放比例变化
watch(() => props.scale, (newVal) => {
  if (Stage.value) {
    Stage.value.height(inteHeight.value * newVal);
    Stage.value.scale({ x: newVal, y: newVal });
    Stage.value.batchDraw();
  }
}, { immediate: true });

const widthCalc = (num: number) => { return num * props.wRatio }

// 暴露方法
defineExpose({
  initKonva,
  reset,
  init,
  parseData,
  confirmGroup,
  DRAW: KONVADRAW,
  Stage: Stage,
})

</script>

<style scoped lang="scss">
#DRAGLIST {
  padding: 0;
  outline: 2px rgb(24, 181, 254) dashed;
  height: 60vh;
  min-height: 400px;
}

.step-bar {
  margin-bottom: 15px;
  padding: 10px;
  border-radius: 4px;
  border: 1px solid #e6e6e6;

  .step-buttons {
    display: flex;
    align-items: center;
    gap: 10px;
    flex-wrap: wrap;
    margin-bottom: 10px;
  }

  .step-hint {
    font-size: 13px;
    color: #606266;
  }
}

.step-tag {
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 5px;

  .step-close {
    margin-left: 2px;

    &:hover {
      color: #f56c6c;
    }
  }
}

.selected-list {
  margin-top: 10px;
  padding: 10px;
  background-color: #fff;
  border: 1px solid #dcdfe6;
  border-radius: 4px;

  .selected-label {
    font-size: 13px;
    color: #606266;
    margin-right: 10px;
    display: block;
    margin-bottom: 8px;
  }

  .shape-tags {
    display: flex;
    flex-wrap: wrap;
    gap: 8px;
  }

  .shape-tag {
    font-size: 13px;
  }
}

.group-preview {
  margin-top: 10px;
  padding: 10px;
  background-color: #f0f9ff;
  border: 1px solid #b3d8fd;
  border-radius: 4px;

  .preview-label {
    font-size: 13px;
    color: #409eff;
    margin-right: 10px;
    display: block;
    margin-bottom: 8px;
  }

  .shape-tags {
    display: flex;
    flex-wrap: wrap;
    gap: 8px;
  }

  .shape-tag {
    font-size: 13px;
  }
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

.konva-container {
  position: relative;
}
</style>
