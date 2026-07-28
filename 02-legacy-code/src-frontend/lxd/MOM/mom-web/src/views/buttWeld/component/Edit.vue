<template>
  <el-dialog v-model="visible" title="编辑固定焊缝" draggable :append-to-body="false" :before-close="reset" width="900px">
    <el-row :gutter="24" class="edit-container">
      <!-- 左侧：零件图号列表 -->
      <el-col :span="8">
        <div class="panel-left">
          <div class="panel-header">
            <el-icon><DocumentCopy /></el-icon>
            <span>零件图号</span>
          </div>
          <div class="tree-wrapper">
            <el-input v-model="treeFilter" placeholder="搜索零件图号..." clearable class="tree-search" />
            <el-tree
              :data="treeData"
              :props="treeProps"
              accordion
              @node-click="handleNodeClick"
              :filter-node-method="filterNode"
              ref="treeRef"
              highlight-current
              class="custom-tree"
            >
              <template #default="{ data }">
                <div class="tree-node">
                  <el-icon class="node-icon"><Files /></el-icon>
                  <span class="node-label">{{ data.momComponentDrawingNo }}</span>
                  <el-tag v-if="data.totalButtWelds" size="small" type="info" class="node-tag">{{ data.totalButtWelds }}口</el-tag>
                </div>
              </template>
            </el-tree>
          </div>
        </div>
      </el-col>
      <!-- 右侧：表单数据 -->
      <el-col :span="16">
        <div class="panel-right">
          <div class="panel-header">
            <el-icon><EditPen /></el-icon>
            <span>部件信息</span>
          </div>
          <el-form :model="formData" label-width="100px" class="form-wrapper">
            <el-form-item label="工号">
              <el-input v-model="formData.momJobNumber" disabled />
            </el-form-item>
            <el-form-item label="部件图号">
              <el-input v-model="formData.momPartDrawingNo" disabled />
            </el-form-item>
            <el-form-item label="部件名称">
              <el-input v-model="formData.momPartDrawingName" disabled />
            </el-form-item>
            <el-form-item label="零件图号">
              <el-input v-model="formData.momComponentDrawingNo" disabled />
            </el-form-item>
            <el-form-item label="总孔数">
              <el-input-number v-model="formData.momHoleCount" :min="0" controls-position="right" disabled />
            </el-form-item>
            <el-form-item label="总对接焊口数" class="highlight-item">
              <el-input-number v-model="formData.totalButtWelds" :min="0" controls-position="right" />
            </el-form-item>
          </el-form>
        </div>
      </el-col>
    </el-row>

    <template #footer>
      <div class="fx-e-c">
        <el-button @click="reset">关 闭</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="save">保 存</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang='ts' setup>
import { reactive, ref, watch } from 'vue';
import { getTheme } from "@/utils/tool";
import { DocumentCopy, Files, EditPen } from '@element-plus/icons-vue';
const { __primary } = getTheme();
import { $post } from '@/utils/request';
import { ElMessage } from 'element-plus';

const emit = defineEmits<{
  (event: 'submit'): void,
}>()

/* ✨1.特殊属性 */
let visible = ref(false);

const formData = reactive<any>({
  momJobNumber: '',
  momPartDrawingNo: '',
  momPartDrawingName: '',
  momComponentDrawingNo: '',
  momPartOrderPlanId: '',
  totalButtWelds: 0,
  momHoleCount: 0,
})

// 零件树状图
const treeData = ref<any[]>([]);
const treeFilter = ref('');
const treeRef = ref();
// 树配置
const treeProps = {
  children: 'children',
  label: 'momComponentDrawingNo',
  isLeaf: 'leaf',
}

// 监听树过滤
watch(treeFilter, (val) => {
  treeRef.value?.filter(val);
});
/* ✨2.功能函数 */
// 初始化
function init(data: any) {
  if (data) {
    Object.assign(formData, {
      momJobNumber: data.momJobNumber || '',
      momPartDrawingNo: data.momPartDrawingNo || '',
      momPartDrawingName: data.momPartDrawingName || '',
      momPartOrderPlanId: data.momPartOrderPlanId || '',
    });
    treeData.value = data.componentList || [];
    // 默认选中第一个
    if (treeData.value.length > 0) {
      handleNodeClick(treeData.value[0]);
    }
    
    visible.value = true;
  }
}

// 树点击
const handleNodeClick = async (data: any) => {
  formData.momComponentDrawingNo = data.momComponentDrawingNo;
  formData.totalButtWelds = data.totalButtWelds;
  formData.momHoleCount = data.momHoleCount;
  return;
}
// 树节点过滤
const filterNode = (value: string, data: any) => {
  if (!value) return true
  return data.momComponentDrawingNo.includes(value)
}

// 保存
function save() {
  const payload = {
    momComponentDrawingNo: formData.momComponentDrawingNo,
    momPartOrderPlanId: formData.momPartOrderPlanId,
    totalButtWelds: formData.totalButtWelds,
  };

  $post("/api/dgmompt/dgmomgl/v1.0/Material/updateButtwelds", payload).then((res: any) => {
    if (res.status === 200) {
      ElMessage.success(res.info || '保存成功');
      visible.value = false;
    } else {
      ElMessage.error(res.info || '保存失败');
    }
  });
}

// 重置
function reset() {
  formData.momJobNumber = '';
  formData.momPartDrawingNo = '';
  formData.momPartDrawingName = '';
  formData.momComponentDrawingNo = '';
  formData.momPartOrderPlanId = '';
  formData.totalButtWelds = 0;
  visible.value = false;
  emit("submit");
}

defineExpose({
  init,
})
</script>

<style scoped>
/* 对话框内容容器 */
.edit-container {
  min-height: 420px;
}

/* 左侧面板 */
.panel-left {
  background: #f8fafc;
  border-radius: 8px;
  border: 1px solid #e2e8f0;
  overflow: hidden;
  height: 100%;
  display: flex;
  flex-direction: column;
}

/* 右侧面板 */
.panel-right {
  background: #fff;
  border-radius: 8px;
  border: 1px solid #e2e8f0;
  padding-bottom: 8px;
  height: 100%;
}

/* 面板头部 */
.panel-header {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 12px 16px;
  background: linear-gradient(135deg, var(--el-color-primary) 0%, #4f8fd6 100%);
  color: #fff;
  font-weight: 600;
  font-size: 14px;
}

.panel-header .el-icon {
  font-size: 16px;
}

/* 树形控件容器 */
.tree-wrapper {
  padding: 12px;
  flex: 1;
  overflow-y: auto;
  max-height: 450px;
}

/* 树形搜索框 */
.tree-search {
  margin-bottom: 12px;
}

.tree-search :deep(.el-input__wrapper) {
  border-radius: 6px;
}

/* 自定义树形节点 */
.custom-tree {
  background: transparent;
}

.custom-tree :deep(.el-tree-node__content) {
  height: 36px;
  border-radius: 6px;
  margin-bottom: 4px;
  transition: all 0.2s ease;
}

.custom-tree :deep(.el-tree-node__content:hover) {
  background: rgba(64, 158, 255, 0.08);
}

.custom-tree :deep(.el-tree-node.is-current > .el-tree-node__content) {
  background: linear-gradient(90deg, rgba(64, 158, 255, 0.15) 0%, rgba(64, 158, 255, 0.05) 100%);
  border: 1px solid rgba(64, 158, 255, 0.3);
}

.custom-tree :deep(.el-tree-node__expand-icon) {
  color: #94a3b8;
}

.custom-tree :deep(.el-tree-node__expand-icon.is-leaf) {
  color: transparent;
}

/* 树节点自定义内容 */
.tree-node {
  display: flex;
  align-items: center;
  gap: 8px;
  width: 100%;
  padding-right: 8px;
}

.node-icon {
  color: #64748b;
  font-size: 14px;
  flex-shrink: 0;
}

.node-label {
  flex: 1;
  font-size: 13px;
  color: #334155;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.node-tag {
  flex-shrink: 0;
  font-size: 11px;
  padding: 0 6px;
  height: 20px;
  line-height: 18px;
}

/* 表单容器 */
.form-wrapper {
  padding: 16px 16px 0;
}

/* 表单项样式 */
.form-wrapper :deep(.el-form-item) {
  margin-bottom: 16px;
}

.form-wrapper :deep(.el-form-item__label) {
  font-weight: 500;
  color: #475569;
}

.form-wrapper :deep(.el-input__wrapper),
.form-wrapper :deep(.el-input-number .el-input__wrapper) {
  border-radius: 6px;
  box-shadow: 0 0 0 1px #e2e8f0 inset;
}

.form-wrapper :deep(.el-input.is-disabled .el-input__wrapper),
.form-wrapper :deep(.el-input-number.is-disabled .el-input__wrapper) {
  background: #f1f5f9;
  box-shadow: 0 0 0 1px #e2e8f0 inset;
}

/* 高亮可编辑项 */
.highlight-item :deep(.el-form-item__label) {
  color: var(--el-color-primary);
}

.highlight-item :deep(.el-input-number .el-input__wrapper) {
  box-shadow: 0 0 0 1px var(--el-color-primary-light-5) inset;
  border: 1px solid var(--el-color-primary-light-5);
}

/* 滚动条美化 */
.tree-wrapper::-webkit-scrollbar {
  width: 6px;
}

.tree-wrapper::-webkit-scrollbar-track {
  background: #f1f5f9;
  border-radius: 3px;
}

.tree-wrapper::-webkit-scrollbar-thumb {
  background: #cbd5e1;
  border-radius: 3px;
}

.tree-wrapper::-webkit-scrollbar-thumb:hover {
  background: #94a3b8;
}
</style>
