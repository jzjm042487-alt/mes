<template>
  <div class="table-body">
    <el-table :data="tableData" :style="{ 'height': isPagination ? '92%' : '100%' }" ref="VTable" border stripe
      header-row-class-name="header-row" @row-click="selectRow" @selection-change="handleSelectionChange" v-bind="dynamicProps"
      :highlight-current-row="true" :cell-class-name="cellClass" @expand-change="tree.click" :span-method="spanMethod"
      :row-key="rowKey" :expand-row-keys="expandRowKeys">

      <el-table-column fixed width="50" align="center" type="selection" v-if="isType" />

      <el-table-column fixed :index="1" label="序号" width="56" type="index" align="center" v-if="isIndex" />

      <el-table-column type="expand" v-if="tree.slot" label="展开" width="56">
        <template #default="{ row, $index }">
          <slot :name="tree.slot" :row="row" :index="$index"></slot>
        </template>
      </el-table-column>

      <el-table-column v-for="(item, index) in columns" :key="index" :label="item.label" :fixed="item.fixed"
        :sortable="item.sort" :align="item.align || 'center'" :min-width="item.width || '142px'" resizable
        :formatter="item.format || undefined" :prop="item.prop" show-overflow-tooltip>
        <!-- 插槽列 -->
        <template #header="{ column, $index }" v-if="item.header">
          <slot :name="item.header" :col="column" :index="$index"></slot>
        </template>
        <template #default="{ row, $index, column }" v-if="item.slot">
          <el-input v-model="row[item.prop]" :placeholder="item.label" v-if="item.type==='input'"></el-input>
          <!-- 如果是数字类型，渲染数字输入框 -->
          <el-input-number v-model="row[item.prop]" :placeholder="item.label" :min="0" :step="1" style="width: 100%;" v-else-if="item.type === 'number'"></el-input-number>
          <div v-else-if="item.status">
            <el-tag :type="sItem.type" effect="dark" v-for="sItem in item.status" :class="{'hide-none':row[item.prop]!==sItem.value }">{{sItem.text}}</el-tag>
          </div>
          <slot :name="item.slot" :row="row" :col="column" :index="$index" v-else></slot>
        </template>
      </el-table-column>

    </el-table>
    <!-- 分页 -->
    <el-pagination v-if="isPagination" background layout="total,sizes, prev, pager, next ,slot"
      v-model:page-size="watchPageSize" :page-sizes="isPagination.pageSizeOptions" v-model:current-page="watchPageNum"
      :total="watchTotal" style="align-items: center;height: 8%;" :small="small">
    </el-pagination>
  </div>
</template>

<script lang="ts" setup>
import { ref, computed, PropType, nextTick, watch, onMounted, onUnmounted } from "vue";
import { ElTable } from "element-plus";
import { SpanMethodProps } from "./VTable"
/*
  ✨ 说明：使用分页器时，必须绑定handlePageNumber方法；
  ✨ 设置父元素高度后才会自适应占据容器，父元素需要使用flex布局
  绑定selectionChange方法可以接收到选中的列
*/
/* 特殊属性 */
const props = defineProps({
  isIndex: { type: Boolean, default: () => true }, //是否值展示
  isType: { type: String }, // checkbox | radio | default  多选 | 单选 | 自动
  isPagination: { type: Object, default: () => null }, //分页
  tableData: { type: Array<any>, required: true }, // 数据
  small: { type: Boolean, default: () => false },//使用小型分页器
  tree: { type: Object as PropType<{ slot: string, click: (...args: any[]) => void }>, default: {} },//树状表格配置 { slot:插槽 ，click:展开折叠事件 }
  columns: {
    type: Array<{
      prop: string,//展示字段
      type?: string,//input | status
      width?: string | number,//宽度，默认156px
      align?: string,//排列，默认居中
      label: string,//表头
      fixed?: boolean|string,//固定列
      slot?: string,//动态插槽  input插槽可直接设置type 为input
      sort?: boolean,//排序，默认false
      status?: any[],//状态 {text:'',value:'',type:''}
      format?: (...arg: any[]) => string,//列模板
      header?: string,//头插槽
    }>, required: true
  }, //表头
  selectCache: { type: Boolean, default: () => false }, // 选中缓存(翻页仍保留)数据必须有唯一的id
  rowClick: { type: Function },
  cellClass: {
    type: [String, Function] as PropType<string | ((...arg: any[]) => string)>
  },
  // 动态属性对象
  dynamicProps:{ type: Object, default: () => {} },
  spanMethod: {
    type: Function as PropType<({ row, column, rowIndex, columnIndex }: SpanMethodProps) => any[] | {
      rowspan: number;
      colspan: number;
    } | undefined>
  }, // 合并单元格方法，返回{rowspan: 0,colspan: 0,}的单元格将被隐藏。例如前面的单元格设置了rowspan: 2，则它后面的1个单元格必须被隐藏
  // 树形展开：行唯一标识字段名或函数，用于 expand-row-keys
  rowKey: { type: [String, Function] as PropType<string | ((row: any) => string)>, default: undefined },
  // 树形展开：受控的已展开行 key 数组，传入后由父组件控制展开/收起，可避免子内容点击误触折叠
  expandRowKeys: { type: Array as PropType<any[]>, default: undefined },
})

const emit = defineEmits<{
  (event: 'handlePageNumber'): void
  (event: 'selectionChange', arr: Array<any>, cb: Function): void // 回调函数cb用于切换table某一行的选中状态，参数为行数据
}>()

const watchPageSize = computed({
  get: () => props.isPagination.pageSize,
  set: (val) => {
    props.isPagination.pageSize = val;
    props.isPagination.pageNumber = 1;
    emit('handlePageNumber');
  }
})

const watchPageNum = computed({
  get: () => props.isPagination.pageNumber,
  set: (val) => {
    props.isPagination.pageNumber = val;
    emit('handlePageNumber');
  }
})

const watchTotal = computed(() => props.isPagination.total);
const VTable = ref<InstanceType<typeof ElTable>>();//DOM
const selectionsObj = ref<{ [key: string]: any }>({}); // 选中缓存
const isMounted = ref(false);
const tableDataChanged = ref(false); // 标记表格数据是否刚刚变化
const tableDataChangeTimeout = ref<number | null>(null); // 用于清除定时器的引用

onMounted(() => {
  isMounted.value = true;
});

onUnmounted(() => {
  isMounted.value = false;
  // 清除定时器，避免内存泄漏
  if (tableDataChangeTimeout.value !== null) {
    clearTimeout(tableDataChangeTimeout.value);
  }
});

/* 变量声明 */

/* 默认执行函数 */

/**
 * 行点击
 * @param {object} row 行数据
 */
function selectRow(row: any, col: any) {
  let disabled = props.rowClick && props.rowClick(row, col);
  if (props.isType === undefined || disabled === true) { return };
  const type = props.isType;
  if (type === 'radio') {
    VTable.value!.clearSelection();
    VTable.value!.toggleRowSelection(row, true);
  } else if (type === 'checkbox') {
    VTable.value!.toggleRowSelection(row, true);
  } else if (type === 'default') {
    VTable.value!.toggleRowSelection(row, undefined as any);
  }
}
// 多选
function handleSelectionChange(selection: any[]) {
  
  if (props.selectCache) {
    // 只有当不是表格数据刷新导致的选择变化时，才清除当前页在缓存中的记录
    if (!tableDataChanged.value) {
      // 遍历当前页数据，清除当前页在缓存中的记录
      props.tableData.forEach((item) => {
        if (!item.id) {
          return console.warn('请设置id否则无法缓存选中项');
        }
        delete selectionsObj.value[item.id];
      });
    }

    // 根据当前选择更新缓存
    selection.forEach((item) => {
      if (!item.id) {
        return console.warn('请设置id否则无法缓存选中项');
      }
      selectionsObj.value[item.id] = item;
    });

    // 发射事件，传递所有缓存的选中项
    const arr = Object.values(selectionsObj.value);
    emit("selectionChange", arr, toggleRowSelection);
  } else {
    emit("selectionChange", selection, toggleRowSelection);
  }
}
// 清空
function clearSelection() {
  VTable.value!.clearSelection();
}
// 全选
function allSelection() {
  VTable.value!.toggleAllSelection();
}
// 切换选中状态
function toggleRowSelection(row: any, status: boolean) {
  VTable.value!.toggleRowSelection(row, status );
}

// 切换展开状态
function toggleRowExpansion(row: any, expanded?: boolean) {
  (VTable.value as any)?.toggleRowExpansion(row, expanded);
}

// 清空选中缓存
function clearSelectCache() { 
  selectionsObj.value = {};
  emit("selectionChange", [], ()=>{});
}

// 监听tableData变化，自动应用缓存的选中状态
watch(
  () => props.tableData,
  (newData) => {
    // 设置表格数据变化标记
    tableDataChanged.value = true;
    
    // 清除之前的定时器
    if (tableDataChangeTimeout.value !== null) {
      clearTimeout(tableDataChangeTimeout.value);
    }
    
    // 设置新的定时器，500ms后重置标记
    tableDataChangeTimeout.value = window.setTimeout(() => {
      tableDataChanged.value = false;
    }, 500);
    
    if (props.selectCache && VTable.value) {
      nextTick(() => {
        // 确保组件仍然挂载
        if (!isMounted.value) return;
        
        // 遍历当前页数据，根据缓存设置选中状态
        newData.forEach((item: any) => {
          if (!item.id) {
            return console.warn('请设置id否则无法缓存选中项');
          }
          const isSelected = !!selectionsObj.value[item.id];
          VTable.value!.toggleRowSelection(item, isSelected);
        });
      });
    }
  },
  { immediate: true, deep: true }
);

defineExpose({
  clearSelectCache,
  clearSelection,
  allSelection,
  toggleRowSelection,
  toggleRowExpansion,
})
</script>

<style lang="" scoped>
</style>