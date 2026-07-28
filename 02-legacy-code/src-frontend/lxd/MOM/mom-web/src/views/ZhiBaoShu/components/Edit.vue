<template>
  <el-dialog
    v-model="visible"
    title="质量证明书 QUALITY CERTIFICATE"
    width="95%"
    top="20px"
    :close-on-click-modal="false"
    :before-close="reset"
    class="quality-certificate-dialog"
  >
    <div class="quality-certificate-page">
      <!-- Tab切换区域 -->
      <div class="tab-header">
        <div class="tab-actions">
          <el-button type="primary" @click="openExportDialog('pdf')" :loading="exporting">
            <el-icon v-if="!exporting"><Download /></el-icon>
            导出PDF
          </el-button>
          <el-button type="success" @click="openExportDialog('word')" :loading="exportingWord">
            <el-icon v-if="!exportingWord"><Document /></el-icon>
            导出Word
          </el-button>
          <el-divider direction="vertical" style="height: 30px;"/>   
          <el-button type="warning" @click="handleSaveCurrentTab" :loading="saving">
            <el-icon v-if="!saving"><Check /></el-icon>
            保存当前页
          </el-button>
          <el-button type="success" @click="handleSaveAll" :loading="savingAll">
            <el-icon v-if="!savingAll"><FolderChecked /></el-icon>
            全部保存
          </el-button>
          <!-- <el-button @click="handleReset">重置</el-button> -->
        </div>
        <el-tabs v-model="activeTab" class="template-tabs">
          <el-tab-pane
            v-for="tab in templateTabs"
            :key="tab.index"
            :name="tab.index"
          >
            <template #label>
              <div class="tab-label">
                <span class="tab-cn">{{ tab.titleCn }}</span>
                <span class="tab-en">{{ tab.titleEn }}</span>
              </div>
            </template>
          </el-tab-pane>
        </el-tabs>
      </div>

      <!-- 导出选择弹窗 -->
      <el-dialog v-model="exportDialogVisible" title="选择导出项" width="400px" :close-on-click-modal="false">
        <el-checkbox-group v-model="exportSelectedTabs">
          <el-checkbox
            v-for="tab in templateTabs"
            :key="tab.index"
            :label="tab.index"
            class="export-checkbox-item"
          >
            <span class="tab-cn">{{ tab.titleCn }}</span>
            <span class="tab-en">{{ tab.titleEn }}</span>
          </el-checkbox>
        </el-checkbox-group>
        <template #footer>
          <el-button @click="exportDialogVisible = false">取消</el-button>
          <el-button @click="selectAllTabs">全选</el-button>
          <el-button type="primary" @click="confirmExport">确认导出</el-button>
        </template>
      </el-dialog>

      <!-- 模板内容区域 - 最大高度80vh，超出滚动 -->
      <div class="templates-container" v-loading="!!exportPreviewing">
        <template v-for="tab in templateTabs" :key="tab.index">
          <div v-show="previewTabs.length > 0 ? previewTabs.includes(tab.index) : activeTab === tab.index">
            <!-- 遍历该Tab的每一页数据 -->
            <div
              v-for="(pageData, pageIndex) in getPaginatedData(tab.index)"
              :key="`${tab.index}-page-${pageIndex}`"
              class="template-panel"
            >
              <component
                :is="tab.component"
                :ref="(el: any) => setTemplateRef(`${tab.index}-${pageIndex}`, el)"
                v-model="formData[`template${tab.index}_${pageIndex}`]"
                :element-id="`zhibaoshu-table-${tab.index}-${pageIndex}`"
                :table-data="pageData"
                :product-no="productNo"
                :drawing-no="drawingNo"
                :is-preview="previewTabs.includes(tab.index)"
              />
            </div>
          </div>
        </template>
      </div>
    </div>
  </el-dialog>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, nextTick, markRaw } from 'vue';
import { ElMessage } from 'element-plus';
import { Download, Document, Check, FolderChecked } from '@element-plus/icons-vue';
import TemplatePage1 from './TemplatePage1.vue';
import TemplatePage2 from './TemplatePage2.vue';
import TemplatePage3 from './TemplatePage3.vue';
import TemplatePage9 from './TemplatePage9.vue';
import TemplatePage10 from './TemplatePage10.vue';
import { exportMultiElementPdf } from '@/utils/exportPdf';
import { exportMultiElementWord } from '@/utils/exportWord';
import { $post } from '@/utils/request';
import { filterParmsFormat } from '@/utils/tool';


// ============================================
// 弹窗控制变量
// ============================================
let visible = ref(false);
let partsOrderId = ref('');
let productNo = ref('');    // 工号 = 产品编号
let drawingNo = ref('');     // 部件图号 = 产品图号

// ============================================
// 弹窗初始化方法
// ============================================
function init(row: any) {
  partsOrderId.value = row.id || '';
  productNo.value = row.momJobNumber || '';        // 工号 -> 产品编号
  drawingNo.value = row.momPartsDrawingNumber || ''; // 部件图号 -> 产品图号
  visible.value = true;
  
  // 清空原始数据
  for (const key of Object.keys(rawDataByKey)) {
    rawDataByKey[key] = [];
  }
  
  // 重置表单数据
  // formData 是嵌套结构：{ template1_0: {...}, template2_0: {...} }
  for (const key of Object.keys(formData)) {
    if (key.startsWith('template')) {
      // 清空每个模板的表单数据
      const subData = formData[key] as Record<string, string>;
      for (const subKey of Object.keys(subData)) {
        subData[subKey] = '';
      }
    } else {
      // productNo 和 drawingNo
      (formData as any)[key] = '';
    }
  }
  
  
  nextTick(() => {
    initFormData();
  });
}

// ============================================
// 弹窗关闭/重置方法
// ============================================
function reset() {
  visible.value = false;
  // emit('submit');
}

// ============================================
// 模板配置
// ============================================

// Tab切换激活状态
const activeTab = ref(1);

// 分页大小配置
const PAGE_SIZE_DEFAULT = 20;
const PAGE_SIZE_HEAT_TREATMENT = 3;

// 模板Tab配置（包含标题信息）
const templateTabs = [
  { 
    index: 1, 
    component: markRaw(TemplatePage1), 
    titleCn: '主要受压元件原材料', 
    titleEn: 'MAIN PRESSURE RAW MATERIALS',
    paginationKey: 'materials_main',
    apiPath: '/api/dgmompt/dgmomgl/v1.0/qcguaranteepmpage_frm/extension/filter',
    savePath: '/api/dgmompt/dgmomgl/v1.0/outSourcing/os/qcGuaranteePm',
    type: '1',  // 主要原材料
    fallbackApiPath: '/api/dgmompt/dgmomgl/v1.0/thirdIs/common/statistics',
    fallbackInterfaceCode: 'qc.report.104.pm01',
  },
  { 
    index: 2, 
    component: markRaw(TemplatePage2), 
    titleCn: '其他受压元件原材料', 
    titleEn: 'OTHER PRESSURE RAW MATERIALS',
    paginationKey: 'materials_other',
    apiPath: '/api/dgmompt/dgmomgl/v1.0/qcguaranteepmpage_frm/extension/filter',
    savePath: '/api/dgmompt/dgmomgl/v1.0/outSourcing/os/qcGuaranteePm',
    type: '2',  // 其他原材料
    fallbackApiPath: '/api/dgmompt/dgmomgl/v1.0/thirdIs/common/statistics',
    fallbackInterfaceCode: 'qc.report.104.pm01',
  },
  { 
    index: 3, 
    component: markRaw(TemplatePage3), 
    titleCn: '焊接材料', 
    titleEn: 'WELDING MATERIALS',
    paginationKey: 'welding_materials',
    apiPath: '/api/dgmompt/dgmomgl/v1.0/qcguaranteewm_frm/extension/filter',
    savePath: '/api/dgmompt/dgmomgl/v1.0/outSourcing/os/qcGuaranteeWm',
    fallbackApiPath: '/api/dgmompt/dgmomgl/v1.0/thirdIs/common/statistics',
    fallbackInterfaceCode: 'qc.report.104.wm',
  },
  { 
    index: 4, 
    component: markRaw(TemplatePage9), 
    titleCn: '热处理', 
    titleEn: 'HEAT TREATMENT',
    paginationKey: 'heat_treatment',
    apiPath: '/api/dgmompt/dgmomgl/v1.0/qcguaranteehtpage_frm/extension/filter',
    savePath: '/api/dgmompt/dgmomgl/v1.0/outSourcing/os/qcGuaranteeHt',
    pageSize: PAGE_SIZE_HEAT_TREATMENT,
    fallbackApiPath: '/api/dgmompt/dgmomgl/v1.0/thirdIs/common/statistics',
    fallbackInterfaceCode: 'qc.report.104.ht',
  },
  { 
    index: 5, 
    component: markRaw(TemplatePage10), 
    titleCn: '焊接', 
    titleEn: 'WELDING',
    paginationKey: 'welding',
    apiPath: '/api/dgmompt/dgmomgl/v1.0/qcguaranteeweldingpage_frm/extension/filter',
    savePath: '/api/dgmompt/dgmomgl/v1.0/outSourcing/os/qcGuaranteeWelding',
    fallbackApiPath: '/api/dgmompt/dgmomgl/v1.0/thirdIs/common/statistics',
    fallbackInterfaceCode: 'qc.report.104.welding',
  },
];

// 获取某个Tab的分页大小
const getPageSize = (tabIndex: number) => {
  const tab = templateTabs.find(t => t.index === tabIndex);
  return tab?.pageSize || PAGE_SIZE_DEFAULT;
};

// 根据paginationKey分组原始数据
const rawDataByKey: Record<string, any[]> = {
  materials_main: [],
  materials_other: [],
  welding_materials: [],
  heat_treatment: [],
  welding: [],
};

// 根据tab index存储分页后的数据（每项是一个数组，代表一页）
const paginatedDataByTab = ref<Record<number, any[][]>>({});

// 计算分页数据
const calculatePaginatedData = () => {
  // 清除旧数据
  const result: Record<number, any[][]> = {};

  // 按paginationKey分组处理
  const groupedByKey: Record<string, any[]> = {};

  for (const tab of templateTabs) {
    const key = tab.paginationKey;
    if (!groupedByKey[key]) {
      groupedByKey[key] = rawDataByKey[key] || [];
    }
  }

  // 对每个Tab进行分页
  for (const tab of templateTabs) {
    const key = tab.paginationKey;
    const data = groupedByKey[key] || [];
    const pageSize = getPageSize(tab.index);
    result[tab.index] = [];

    // 分页处理
    for (let i = 0; i < data.length; i += pageSize) {
      const pageData = data.slice(i, i + pageSize);
      result[tab.index].push(pageData);
    }

    // 如果没有数据，也添加一个空页
    if (result[tab.index].length === 0) {
      result[tab.index].push([]);
    }
  }

  paginatedDataByTab.value = result;
};

// 获取某个Tab的分页数据
const getPaginatedData = (tabIndex: number) => {
  return paginatedDataByTab.value[tabIndex] || [[]];
};

const exporting = ref(false);
const exportingWord = ref(false);
const saving = ref(false);
const savingAll = ref(false);

// 导出相关变量
const exportDialogVisible = ref(false);
const exportSelectedTabs = ref<number[]>([]);
const currentExportType = ref<'pdf' | 'word'>('pdf');
const previewTabs = ref<number[]>([]);   // 导出预览时临时显示的Tab列表
const exportPreviewing = ref(false);       // 导出预览中（控制Loading覆盖层）

// 动态生成的模板Ref映射（key格式：tabIndex-pageIndex）
const templateRefs = ref<Record<string, any>>({});

// 设置模板Ref
const setTemplateRef = (key: string, el: any) => {
  if (el) {
    templateRefs.value[key] = el;
  }
};

// 表单数据
const formData = reactive<Record<string, Record<string, string>>>({});

// 获取所有组件的表单数据（支持分页）
const getAllFormData = () => {
  const data: Record<string, Record<string, string>> = {};
  for (const key of Object.keys(templateRefs.value)) {
    const ref = templateRefs.value[key];
    data[key] = ref?.getFormData() || formData[key] || {};
  }
  return data;
};

// 获取选中的Tab对应的元素ID
const getSelectedElementIds = (): string[] => {
  const ids: string[] = [];
  for (const tabIndex of exportSelectedTabs.value) {
    const pages = getPaginatedData(tabIndex);
    for (let pageIndex = 0; pageIndex < pages.length; pageIndex++) {
      ids.push(`zhibaoshu-table-${tabIndex}-${pageIndex}`);
    }
  }
  return ids;
};

// 打开导出弹窗
const openExportDialog = (type: 'pdf' | 'word') => {
  currentExportType.value = type;
  // 默认全选
  exportSelectedTabs.value = templateTabs.map(t => t.index);
  exportDialogVisible.value = true;
};

// 全选
const selectAllTabs = () => {
  exportSelectedTabs.value = templateTabs.map(t => t.index);
};

// 确认导出
const confirmExport = async () => {
  if (exportSelectedTabs.value.length === 0) {
    ElMessage.warning('请至少选择一个导出项');
    return;
  }
  exportDialogVisible.value = false;

  // 进入预览状态：临时切换显示选中的Tab
  previewTabs.value = [...exportSelectedTabs.value];
  exportPreviewing.value = true;

  await nextTick();

  if (currentExportType.value === 'pdf') {
    await handleExportPdf();
  } else {
    await handleExportWord();
  }

  // 恢复原状态
  previewTabs.value = [];
  exportPreviewing.value = false;
};

// 导出PDF
const handleExportPdf = async () => {
  try {
    exporting.value = true;
    ElMessage.info('正在生成PDF，请稍候...');

    const elements = getSelectedElementIds().map((id, index) => ({
      id,
      name: `质保书${index + 1}`,
    }));

    if (elements.length === 0) {
      ElMessage.warning('没有可导出的内容');
      return;
    }

    await exportMultiElementPdf(elements, '质量证明书.pdf');
    ElMessage.success('PDF导出成功');
  } catch (error) {
    console.error('导出PDF失败:', error);
    ElMessage.error('导出PDF失败，请重试');
  } finally {
    exporting.value = false;
  }
};

// 导出Word
const handleExportWord = async () => {
  try {
    exportingWord.value = true;
    ElMessage.info('正在生成Word，请稍候...');

    const elements = getSelectedElementIds().map((id, index) => ({
      id,
      name: `质保书${index + 1}`,
    }));

    if (elements.length === 0) {
      ElMessage.warning('没有可导出的内容');
      return;
    }

    await exportMultiElementWord(elements, '质量证明书.docx');
    ElMessage.success('Word导出成功');
  } catch (error) {
    console.error('导出Word失败:', error);
    ElMessage.error('导出Word失败，请重试');
  } finally {
    exportingWord.value = false;
  }
};


// 保存单个Tab的数据
const handleSaveCurrentTab = async () => {
  const currentTabIndex = activeTab.value;
  const tab = templateTabs.find(t => t.index === currentTabIndex);
  
  if (!tab) {
    ElMessage.warning('未找到当前Tab配置');
    return;
  }
  
  await saveTabData(tab);
};

// 保存单个Tab的数据
const saveTabData = async (tab: typeof templateTabs[0]) => {
  if (!tab.savePath) {
    ElMessage.warning(`Tab ${tab.titleCn} 暂不支持保存`);
    return;
  }
  
  try {
    saving.value = true;
    
    // 获取该Tab的原始数据
    const rawData = rawDataByKey[tab.paginationKey] || [];
    
    // 获取该Tab对应的表单数据（可编辑字段）
    const tabFormData = getTabFormData(tab.index);
    
    let saveDataList: any[] = [];

    // 遍历 tabFormData 中所有行（包含原始行 + 新增行）
    for (const [rowKey, fields] of Object.entries(tabFormData)) {
      const originalIndex = parseInt(rowKey.replace('row_', ''));
      const originalItem = rawData[originalIndex];
      saveDataList.push({
        ...(originalItem || {}),
        ...fields,
        partsOrderId: partsOrderId.value,
        type: tab.type || originalItem?.type,
      });
    }
    
    // 如果没有数据需要保存，提示并返回
    if (saveDataList.length === 0) {
      ElMessage.warning(`${tab.titleCn} 没有数据需要保存`);
      return;
    }
    
    await $post(tab.savePath, saveDataList);
    
    ElMessage.success(`${tab.titleCn} 保存成功`);
    // 重新加载数据
    await loadTabData(tab);
  } catch (error) {
    console.error(`保存${tab.titleCn}失败:`, error);
    ElMessage.error(`${tab.titleCn} 保存失败，请重试`);
  } finally {
    saving.value = false;
  }
};

// 获取某个Tab的表单数据
const getTabFormData = (tabIndex: number): Record<string, Record<string, string>> => {
  const result: Record<string, Record<string, string>> = {};
  const tab = templateTabs.find(t => t.index === tabIndex);
  const pages = getPaginatedData(tabIndex);
  
  for (let pageIndex = 0; pageIndex < pages.length; pageIndex++) {
    const ref = templateRefs.value[`${tabIndex}-${pageIndex}`];
    if (ref?.getFormData) {
      const formData = ref.getFormData();
      // 解析formData，提取每行的可编辑字段
      // 按视觉顺序遍历行（而非 formData 的 key 顺序），保证插入后顺序正确
      const visualRows = ref.getTableData ? ref.getTableData() : [];
      for (const row of visualRows) {
        const rowKey = row.key;
        result[rowKey] = {};
        // 零件名称
        if (formData[rowKey + '_partName'] !== undefined) {
          result[rowKey]['componentName'] = formData[rowKey + '_partName'];
        }
        // 零件图号
        if (formData[rowKey + '_drawingNo'] !== undefined) {
          result[rowKey]['componentDrawing'] = formData[rowKey + '_drawingNo'];
        }
        // 牌号/规格
        if (formData[rowKey + '_material'] !== undefined) {
          result[rowKey]['gradeSpec'] = formData[rowKey + '_material'];
        }
        // 检验编号（无后缀）
        if (formData[rowKey] !== undefined) {
          result[rowKey]['inspectionNumber'] = formData[rowKey];
        }
        // 代用单号
        if (formData[rowKey + '_msfNo'] !== undefined) {
          result[rowKey]['substituteNumber'] = formData[rowKey + '_msfNo'];
        }
        // 焊材牌号 / 焊接材料牌号
        if (tab?.paginationKey === 'welding') {
          // welding tab 使用 weldingGrade 字段
          if (formData[rowKey + '_weldingGrade'] !== undefined) {
            result[rowKey]['weldingGrade'] = formData[rowKey + '_weldingGrade'];
          }
        } else if (tab?.paginationKey === 'welding_materials') {
          // welding_materials tab 使用 partName 字段
          if (formData[rowKey + '_partName'] !== undefined) {
            result[rowKey]['weldingGrade'] = formData[rowKey + '_partName'];
          }
        }
        // 焊材规格
        if (formData[rowKey + '_drawingNo'] !== undefined && tab?.paginationKey && ['welding_materials', 'welding'].includes(tab.paginationKey)) {
          result[rowKey]['weldingSpec'] = formData[rowKey + '_drawingNo'];
        }
        // 焊缝编号
        if (formData[rowKey + '_weldingLocation'] !== undefined && tab?.paginationKey === 'welding') {
          result[rowKey]['weldingLocation'] = formData[rowKey + '_weldingLocation'];
        }
        // 焊接种类
        if (formData[rowKey + '_weldingTypes'] !== undefined && tab?.paginationKey === 'welding') {
          result[rowKey]['weldingTypes'] = formData[rowKey + '_weldingTypes'];
        }
        // 焊工代号
        if (formData[rowKey + '_welderCode'] !== undefined) {
          result[rowKey]['welderCode'] = formData[rowKey + '_welderCode'];
        }
        // 焊接工艺
        if (formData[rowKey + '_weldingProcess'] !== undefined) {
          result[rowKey]['weldingProcess'] = formData[rowKey + '_weldingProcess'];
        }
        // 施焊日期
        if (formData[rowKey + '_weldingDate'] !== undefined) {
          result[rowKey]['weldingDate'] = formData[rowKey + '_weldingDate'];
        }
        // 热处理字段
        if (tab?.paginationKey === 'heat_treatment') {
          // 工件名称
          if (formData[rowKey + '_workpieceName'] !== undefined) {
            result[rowKey]['workpieceName'] = formData[rowKey + '_workpieceName'];
          }
          // 方法
          if (formData[rowKey + '_method'] !== undefined) {
            result[rowKey]['method'] = formData[rowKey + '_method'];
          }
          // 入炉温度
          if (formData[rowKey + '_interTemp'] !== undefined) {
            result[rowKey]['entryTemperature'] = formData[rowKey + '_interTemp'];
          }
          // 升温速度
          if (formData[rowKey + '_heatingRate'] !== undefined) {
            result[rowKey]['heatingRate'] = formData[rowKey + '_heatingRate'];
          }
          // 保温温度
          if (formData[rowKey + '_holdingTemp'] !== undefined) {
            result[rowKey]['holdingTemperature'] = formData[rowKey + '_holdingTemp'];
          }
          // 保温时间
          if (formData[rowKey + '_holdingTime'] !== undefined) {
            result[rowKey]['heatDuration'] = formData[rowKey + '_holdingTime'];
          }
          // 降温速度
          if (formData[rowKey + '_coolingRate'] !== undefined) {
            result[rowKey]['coolingRate'] = formData[rowKey + '_coolingRate'];
          }
          // 冷却方式
          if (formData[rowKey + '_coolingMethod'] !== undefined) {
            result[rowKey]['coolingMethod'] = formData[rowKey + '_coolingMethod'];
          }
          // 出炉温度
          if (formData[rowKey + '_disTemperature'] !== undefined) {
            result[rowKey]['disTemperature'] = formData[rowKey + '_disTemperature'];
          }
        }
      }
    }
  }

  return result;
};

// 保存所有Tab的数据
const handleSaveAll = async () => {
  try {
    savingAll.value = true;
    
    let successCount = 0;
    let failCount = 0;
    
    for (const tab of templateTabs) {
      if (!tab.savePath) continue;
      
      try {
        await saveTabData(tab);
        successCount++;
      } catch {
        failCount++;
      }
    }
    
    if (failCount === 0) {
      ElMessage.success('全部保存成功');
    } else {
      ElMessage.warning(`保存完成：成功 ${successCount} 个，失败 ${failCount} 个`);
    }
  } finally {
    savingAll.value = false;
  }
};

// 加载单个Tab的数据
const loadTabData = async (tab: typeof templateTabs[0]) => {
  const params: any[] = [{
    compare: 6,
    filed: 'partsOrderId',
    value: partsOrderId.value,
  }];
  
  // 如果有type参数（原材料区分主要和其他）
  if (tab.type) {
    params.push({
      compare: 6,
      filed: 'type',
      value: tab.type,
    });
  }
  
  const body = filterParmsFormat(params);
  
  try {
    const res: any = await $post(tab.apiPath, body);
    let data = res?.returnValue?.result || [];
    
    // 如果主接口返回空数组，尝试调用备用接口
    if (Array.isArray(data) && data.length === 0 && tab.fallbackApiPath) {
      data = await loadFallbackData(tab);
    }
    
    // 根据paginationKey存储数据
    rawDataByKey[tab.paginationKey] = data;
  } catch (error) {
    console.error(`加载${tab.titleCn}数据失败:`, error);
    // 主接口失败时，尝试备用接口
    if (tab.fallbackApiPath) {
      try {
        const fallbackData = await loadFallbackData(tab);
        rawDataByKey[tab.paginationKey] = fallbackData;
      } catch (fallbackError) {
        console.error(`加载${tab.titleCn}备用数据失败:`, fallbackError);
        rawDataByKey[tab.paginationKey] = [];
      }
    } else {
      rawDataByKey[tab.paginationKey] = [];
    }
  }
};

// 加载备用数据
const loadFallbackData = async (tab: typeof templateTabs[0]): Promise<any[]> => {
  const res: any = await $post(
    tab.fallbackApiPath,
    { params: {p1: partsOrderId.value} },
    {},
    { headers: { momInterfaceCode: tab.fallbackInterfaceCode , Repeat: false} },
    false  // 不显示loading
  );
  return res?.data || [];
};

// 加载所有Tab的数据
const loadData = async () => {
  // 清空原始数据
  for (const key of Object.keys(rawDataByKey)) {
    rawDataByKey[key] = [];
  }
  
  // 并行加载所有Tab的数据
  await Promise.all(templateTabs.map(tab => loadTabData(tab)));
  
  // 计算分页
  calculatePaginatedData();
  
  // 数据加载完成后，等待模板渲染，然后更新表单数据
  await nextTick();
  await nextTick();
  
  // 为每个模板页更新表单数据
  for (const tab of templateTabs) {
    const pages = getPaginatedData(tab.index);
    for (let pageIndex = 0; pageIndex < pages.length; pageIndex++) {
      const key = `template${tab.index}_${pageIndex}`;
      const ref = templateRefs.value[`${tab.index}-${pageIndex}`];
      if (ref?.getDefaultFields) {
        // 更新表单数据（使用组件内部的方法会重新初始化）
        formData[key] = { ...ref.getDefaultFields() };
      }
    }
  }
};

// 提交表单数据到后端
const submitData = async () => {
  // TODO: 调用后端API提交数据
  // const allFormData = getAllFormData();
  // await api.saveZhiBaoShuData(allFormData);
  console.log('提交数据:', getAllFormData());
};

// 初始化表单数据（等待模板组件渲染完成后执行）
const initFormData = async () => {
  await nextTick();
  await nextTick(); // 等待两次确保所有组件都渲染完成

  // 初始化分页数据
  calculatePaginatedData();

  // 为每个模板页生成初始表单数据
  for (const tab of templateTabs) {
    const pages = getPaginatedData(tab.index);
    for (let pageIndex = 0; pageIndex < pages.length; pageIndex++) {
      const key = `template${tab.index}_${pageIndex}`;
      const ref = templateRefs.value[`${tab.index}-${pageIndex}`];
      if (ref?.getDefaultFields) {
        formData[key] = ref.getDefaultFields();
      } else {
        formData[key] = {};
      }
    }
  }

  // 数据初始化完成后加载后端数据
  loadData();
};

onMounted(() => {
  // 不再在此处初始化，改为由父组件调用 init 方法
});

// 暴露方法给父组件
defineExpose({
  init,
  getFormData: getAllFormData,
  submitData,
  loadData,
});
</script>

<style scoped lang="scss">
.quality-certificate-dialog {
  .el-dialog__body {
    padding: 0;
  }
}

.quality-certificate-page {
  min-height: calc(100vh - 140px);
  background: #f0f2f5;
  padding: 0;
  position: relative;
  display: flex;
  flex-direction: column;
}

/* Tab头部区域 */
.tab-header {
  position: sticky;
  top: 0;
  z-index: 10;
  background: #fff;
  border-bottom: 1px solid #e4e7ed;
  padding: 12px 16px 0 0;
}

.tab-actions {
  display: flex;
  justify-content: flex-end;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
}

/* 自定义Tab样式 */
.template-tabs {
  :deep(.el-tabs__header) {
    margin: 0;
  }

  :deep(.el-tabs__nav-wrap) {
    &::after {
      height: 1px;
    }
  }

  :deep(.el-tabs__item) {
    height: auto;
    padding: 0 20px;
    line-height: 1;
    border: 1px solid #e4e7ed;
    border-bottom: none;
    border-radius: 4px 4px 0 0;
    margin-right: 4px;
    background: #f5f7fa;
    transition: all 0.2s;

    &.is-top:last-child {
      padding-right: 20px;
    }
    &.is-top:nth-child(2) {
      padding-left: 20px;
    }

    &:hover {
      color: var(--el-color-primary);
      background: #ecf5ff;
    }

    &.is-active {
      background: #fff;
      border-bottom-color: #fff;
      color: var(--el-color-primary);

      .tab-label {
        border-bottom: 2px solid var(--el-color-primary);
        padding-bottom: 2px;
      }
    }
  }

  :deep(.el-tabs__active-bar) {
    display: none;
  }

  :deep(.el-tabs__content) {
    display: none;
  }
}

/* Tab标签内容 */
.tab-label {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 8px 0;
  gap: 2px;
}

.tab-cn {
  font-size: 13px;
  font-weight: 500;
  color: inherit;
  line-height: 1.3;
}

.tab-en {
  font-size: 10px;
  color: inherit;
  font-family: 'Times New Roman', serif;
  line-height: 1.2;
}

/* 导出选择弹窗样式 */
.export-checkbox-item {
  display: flex;
  align-items: flex-start;
  margin-bottom: 16px;
  width: 100%;
  
  :deep(.el-checkbox__label) {
    display: flex;
    flex-direction: column;
    align-items: flex-start;
    padding-left: 8px;
  }
  
  .tab-cn {
    font-size: 14px;
    font-weight: 500;
    line-height: 1.4;
  }
  
  .tab-en {
    font-size: 12px;
    color: #909399;
    line-height: 1.4;
  }
}
.export-checkbox-item-content {
  display: flex;
  flex-direction: column;
}

/* 模板内容容器 - 最大高度80vh，超出滚动 */
.templates-container {
  flex: 1;
  max-height: 70vh;
  overflow-y: auto;
  padding: 16px;
  scroll-behavior: smooth;
}

/* 单个模板面板 */
.template-panel {
  margin-bottom: 16px;

  &:last-child {
    margin-bottom: 0;
  }
}

/* 滚动条美化 */
.templates-container::-webkit-scrollbar {
  width: 8px;
}

.templates-container::-webkit-scrollbar-track {
  background: #f1f5f9;
}

.templates-container::-webkit-scrollbar-thumb {
  background: #cbd5e1;
  border-radius: 4px;

  &:hover {
    background: #94a3b8;
  }
}
</style>
