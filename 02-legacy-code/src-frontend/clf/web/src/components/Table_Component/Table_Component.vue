<template>
  <div style="position: relative; " class="vtabel">
    <el-table
      :data="tableData"
      stripe highlight-current-row hover :row-class-name="tableRowClassName"
      :cell-style="cellStyle"
      :border="isBorder"
      v-loading="loading"
      :row-key="getRowKeys"
      ref="multipleTable"
      :height="height"
      :header-cell-style="tableHeaderColor"
      @row-click="handleRowClick"
      @sort-change="sortchange"
      @selection-change="(e) => handleSelectionChange(e)"
    >
      <el-table-column width="50" label="选择" :fixed="fixed" align="center" v-if="isType == 'checkbox'">
        <template slot-scope="{ row }">
          <el-checkbox v-model="row.isChecked" @change="handleChecked(row)" />
        </template>
      </el-table-column>
      <el-table-column width="45" align="center" :reserve-selection="reserveselection" :selectable="checkSelectSet" :fixed="fixed" type="selection" v-else-if="isType == 'selection'"/>
      <el-table-column :index="1" label="序号" width="56" :fixed="fixed" type="index" align="center" v-if="isIndex"/>
      
      <template v-for="(item, index) in columns">
        <el-table-column v-if="item.slot" :fixed="item.fixed" :show-overflow-tooltip="item.showOverflowTooltip!==false" :sortable="item.sortable||false" :key="'slot-' + index" :label="item.label" :align="item.align" :width="item.width">
          <template slot-scope="{ row }">
            <slot :name="item.slot" :row="row"></slot>
          </template>
        </el-table-column>
        <el-table-column v-else :fixed="item.fixed" :show-overflow-tooltip="item.showOverflowTooltip!==false" :sortable="item.sortable||false" :key="'normal-' + index" :prop="item.prop" :label="item.label" :width="item.width" :align="item.align">
          <template slot-scope="scope">
            <span>{{ scope.row[item.prop] != null ? scope.row[item.prop] : '-' }}</span>
          </template>
        </el-table-column>
      </template>
    </el-table>

    <!-- 分页 -->
    <div style="flex-shrink: 0; margin-top: 6px;padding-bottom: 10px; text-align: right;" v-if="isPagination && tableData.length > 0">
      <el-pagination
        background
        :small="true"
        @size-change="(e) => handlePageSize(e)"
        @current-change="(e) => handlePageNumber(e)"
        :current-page="isPagination.pageNumber"
        :page-sizes="isPagination.pageSizeOptions"
        :page-size="isPagination.pageSize"
        layout="total, sizes, prev, pager, next"
        :total="isPagination.total"
      />
    </div>
  </div>
</template>

<script>
export default {
  name: "VTable",
  props: {
    reserveselection:{type: Boolean, default: false },
    detailid:{type: Boolean, default: false },
    handleRow:{type: Boolean, default: true },
    Singlerow:{type: Boolean, default: false },
    isBorder: { type: Boolean, default: true },
    loading: { type: Boolean, default: false },
    isIndex: { type: Boolean, default: true },
    isType: { type: String },
    fixed:{type: Boolean, default: true },
    height:{ type: [String, Number], default: '100%' },
    isPagination: { type: Object, default: () => {} },
    tableData: { type: Array, default: () => [] },
    columns: { type: Array, default: () => [], required: true },
    cellStyle: {
      type: Function,
      default: () => {
        return { padding: "5px 0", fontSize: "13px" };
      }
    },
  },
  watch: {
    tableData: {
      handler() {
        this.$nextTick(() => {
          if (this.$refs.multipleTable) {
            this.$refs.multipleTable.doLayout();
          }
        });
      },
      deep: true
    }
  },
  methods: {
     tableRowClassName({ rowIndex }) {
      return `row-${rowIndex}`;
    },
    sortchange(e) { this.$emit("sortchange", e); },
    getRowKeys(row) { if (this.reserveselection && row.id) return row.id; },
    checkSelectSet(row) { return !row.selectdisable; },
    tableHeaderColor() {
      return "color:rgba(0,0,0,.65);height:40px;font-weight:600;background:#F0F0F1;font-size:14px";
    },
    handleRowClick(row) {
      if (row.selectdisable) return;
      if (this.Singlerow) {
        this.tableData.forEach(item => {
          const same = this.detailid ? item.detailid === row.detailid : item.id === row.id;
          this.$refs.multipleTable.toggleRowSelection(item, same);
        });
      }
      this.$emit("handleRowClick", row);
    },
    handlePageSize(e) { this.$emit("handlePageSize", e); },
    handlePageNumber(e) { this.$emit("handlePageNumber", e); },
    handleSelectionChange(e) { this.$emit("selection-change", e); },
    handleChecked(row) {
      if (row.isChecked) this.tableData.forEach(i => i.id !== row.id && (i.isChecked = false));
      this.$emit("checkbox-change", row);
    },
  },
};
</script>

<style scoped>

::v-deep .el-table__body tr.hover-row td,
::v-deep .el-table__fixed-body-wrapper tr.hover-row td,
::v-deep .el-table__fixed-right-body-wrapper tr.hover-row td {
  background-color: var(--Qcolor) !important;
}
/* 选中行 */
::v-deep .el-table__body tr.current-row > td {
  /* background-color: var(--Qcolor) !important; */
}
/*鼠标移入某行时的背景色*/
::v-deep .el-table--enable-row-hover .el-table__body tr:hover > td {
  background-color: var(--Qcolor);
}
::v-deep .el-table{
  padding-bottom: 44px !important;
}


</style>