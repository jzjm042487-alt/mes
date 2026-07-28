<template>
  <div class="table-body fx-fill">
    <el-table :data="tableData" :border="isBorder" :row-class-name="tableRowClassName" :height="height" style="overflow: auto; "
      :cell-style="{ padding: '6px 0' }" ref="VTable" stripe :header-cell-style="tableHeaderColor" @row-click="selectRow"
      @selection-change="handleSelectionChange">

      <el-table-column fixed width="55" label="选择" align="center" v-if="isType == 'checkbox'">
        <template #default="{ row }">
          <el-checkbox v-model="row.isChecked" @change="handleChecked(row)" />
        </template>
      </el-table-column>
      <el-table-column fixed width="55" align="center" type="selection" v-else-if="isType == 'selection'" />
      <el-table-column fixed :index="1" label="序号" width="56" type="index" align="center" v-if="isIndex" />
      <el-table-column v-for="(item, index) in columns" :key="index" :label="item.label" :fixed="item.fixed"
        :sortable="item.sort" :align="item.align || 'center'" :width="item.width "
        :formatter="item.format || format" :prop="item.prop" :show-overflow-tooltip="item.showoverflowtooltip==true?false:true">
        <!-- 插槽列 -->
        <template #default="{ row, $index }" v-if="item.slot">
          <slot :name="item.slot" :row="row" :index="$index"></slot>
        </template>
      </el-table-column>

    </el-table>
    <!-- 分页 sizes-->
    <div v-if="ispagination">
      <el-pagination small background layout="total, prev, pager, next ,slot" v-model:page-size="watchPageSize"
      :page-sizes="isPagination.pageSizeOptions" v-model:current-page="watchPageNum" :total="watchTotal" class="mt-4">
    </el-pagination>
    </div>
  </div>
</template>
   
<script lang="ts" setup>
import { log } from "console";
import { ref, computed } from "vue";
/* 特殊属性 */
const props = defineProps({
  isBorder: { type: Boolean, default: () => true }, //是否添加边框
  hand: { type: Boolean, default: () => true }, //是否添加边框
  isIndex: { type: Boolean, default: () => true }, //是否值展示
  ispagination:{ type: Boolean, default: () => true }, //是否显示分页
  height:{ type: String, default: () => '200' }, //高度
  isType: { type: String }, // checkbox | selection 单选 | 多选
  isPagination: { type: Object, default: () => { return { pageSize: 10, pageNumber: 1, total: 0 } } }, //分页
  tableData: { type: Array<object>, default: () => [] }, // 数据
  columns: {
    type: Array<{
      prop: string,//展示字段
      width?: string|number,//宽度，默认156px
      align?: string,//排列，默认居中
      label: string,//表头
      fixed?: boolean,//固定列
      slot?: string,//动态插槽
      sort?: boolean,//排序，默认false
      format?: [Function: string],//列模板，默认下方format函数
    }>, default: () => [], required: true
  }, //表头
})

const emit = defineEmits<{
  (event: 'handlePageSize'): void
  (event: 'handlePageNumber'): void
  (event: 'selectionChange', arr: Array<any>): void
}>()

const watchPageSize = computed({
  get: () => props.isPagination.pageSize,
  set: (val) => {
    props.isPagination.pageSize = val;
    emit('handlePageSize');
  }
})

const watchPageNum = computed({
  get: () => props.isPagination.pageNumber,
  set: (val) => {
    props.isPagination.pageNumber = val;
    emit('handlePageNumber',val);
  }
})

const watchTotal = computed(() => props.isPagination.total);
const VTable = ref();//DOM

/* 变量声明 */

const selectID = ref('');//点击行的ID
// 表头样式
const tableHeaderColor = {
  'backgroundColor': '#F0F0F1',
  "color": "rgba(0, 0, 0, .75)",
  "font-weight": "600",
  "height": "40px",
  'font-size': '14px'
}

/* 默认执行函数 */

/**
 * 行点击
 * @param {object} row 行数据
 */
function selectRow(row: any) {
  selectID.value = row.id;
  props.tableData.forEach(item=>{
              if(row.id==item.id){
                item.isChecked=true
              }else{
                item.isChecked=false
              }
          })
          emit("row-click", row)
  VTable.value!.toggleRowSelection(row);
}
//点击行高亮
function tableRowClassName(e: { row: any; }) {
  const { row } = e
  if (row.id === selectID.value) {
    return 'select-bg';
  }
  return '';
}
// 多选
function handleSelectionChange(selection: any) {
  emit("selectionChange", selection)
}
// 单选
function handleChecked(row: { isChecked: boolean, id: string }) {
         props.tableData.forEach(item=>{
              if(row.id==item.id){
                item.isChecked=true
              }else{
                item.isChecked=false
              }
          })
  if (row.isChecked) {
    console.log('被选中的行id=>', row.id);
  }
}
// 格式化
function format(row: any, col: any, val: any) {
  return val ? val : '-'
}
</script>
   
<style lang="" scoped>
</style>