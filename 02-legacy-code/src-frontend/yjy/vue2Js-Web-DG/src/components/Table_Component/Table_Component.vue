<template>
  <div>
    <el-table :data="tableData" style="width: 100% ;position: relative;" id="out-table" stripe max-height='750px'
      :cell-style="{ padding: '6px 0', 'font-size': '14px' }" :border="isBorder" v-loading="loading" ref="multipleTable"
      :header-cell-style="tableHeaderColor" @row-click="handleRowClick" @cell-click="goCellclick" :row-key="rowKey"
      :highlight-current-row="highlightCurrentRow" :header-cell-class-name="leftheaderStyle" @select-all="selectableall"
      @selection-change="(e) => handleSelectionChange(e)" :height="height" :tree-props="treeProps"
      :row-class-name="tableRowClassName">
      <el-table-column :selectable="checkSelectSet" width="50" :reserve-selection="reserveselection" align="center"
        type="selection" v-if="!!isType" />
      <el-table-column :index="1" label="序号" fixed="left" width="60" type="index" align="center" v-if="isIndex" />
      <template v-for="(item, index) in columns">
        <!-- 插槽：文字需要特殊显示 | 操作 -->
        <el-table-column v-if="item.slot" :key="index" :sortable="item.sortable || false" :label="item.label"
          :fixed="item.fixed" :align="item.align || 'center'" :width="item.width" show-overflow-tooltip>
          <template slot-scope="{ row ,$index}">
            <slot :name="item.slot" :row="row" :index="$index"></slot>
          </template>
        </el-table-column>
        <!-- 文字不需要特殊显示 -->
        <el-table-column v-else :key="index" :prop="item.prop" :sortable="item.sortable || false" :label="item.label"
          :fixed="item.fixed" :width="item.width" :min-width="item.minWidth" :align="item.align || 'center'"
          show-overflow-tooltip>
          <template slot-scope="scope">
            <span v-if="scope.row[item.prop] == '是'" style="color: green;">{{ scope.row[item.prop] ?
              scope.row[item.prop] :
              "" }}</span>
            <span v-else-if="scope.row[item.prop] == '否'" style="color: red;">{{ scope.row[item.prop] ?
              scope.row[item.prop]
              : "" }}</span>
            <span v-else>{{ scope.row[item.prop] != null ? scope.row[item.prop] : '-' }}</span>
          </template>
        </el-table-column>
      </template>
    </el-table>
    <!-- 分页 -->
    <div v-if="isPagination && tableData.length > 0"
      style="margin:auto;display: flex;align-items: center;justify-content: flex-end;padding: 15px 0;">
      <el-pagination background style="text-align: right; padding: 6px 0" @size-change="(e) => handlePageSize(e)"
        @current-change="(e) => handlePageNumber(e)" :small="true" :current-page="isPagination.pageNumber"
        :page-sizes="isPagination.pageSizeOptions" :page-size="isPagination.pageSize"
        layout="total, sizes, prev, pager, next, jumper" :total="isPagination.total" />
    </div>
  </div>
</template>

<script>
export default {
  name: "",
  props: {
    selectable: { type: Boolean, default: () => false },  //是否开启行点击 默认关闭
    reserveselection: { type: Boolean, default: () => false },  //是否开启行点击 默认关闭
    handleRow: { type: Boolean, default: () => false },  //是否开启行点击 默认开启
    highlightCurrentRow: { type: Boolean, default: () => false }, //点击是否高亮
    isBorder: { type: Boolean, default: () => true }, //是否添加边框
    loading: { type: Boolean, default: () => false }, //是否展示loading效果
    clickRowSelcect: { type: Boolean, default: () => true }, //行点击选中
    isIndex: { type: Boolean, default: () => true }, //是否值展示
    isType: { type: String }, // radio | 单选  selection  | 多选
    height: { type: String }, // checkbox |  高度
    isPagination: { type: Object, default: () => { } }, //是否显示分页
    tableData: { type: Array, default: () => [] }, // 数据
    columns: { type: Array, default: () => [], required: true }, //表头
    rowKey: { type: [String, Function] }, //表头//树结构id
    selectIDfalg: { type: Boolean, default: () => false }, //默认第一行行高亮
    treeProps: { type: Object, default: () => { } }, //树结构字段数据
    rowClassName: { type: Function, default: () => { } }, //树结构字段数据
  },
  data () {
    return {
      selectID: ''
    }
  },
  mounted () {
    console.log('mounted=>',this.isType);
  },
  methods: {
    selectableall () {
      if (this.selectable == true) {
        this.$refs.multipleTable.clearSelection();
      }
    },
    leftheaderStyle ({ row, column, rowIndex, columnIndex }) {
      if (this.selectable == true) {
        if (columnIndex === 0) {
          return 'selectAllbtnDis'
        }
      }

    },
    checkSelectSet (row, index) {
      // console.log(row)
      //row 就是每行的数据
      // row.selectdisable值需要禁用是true,不需要是false
      //return : false  就是禁用
      //return : true  不禁用
      if (!row.selectdisable) {
        return true
      } else {
        return false
      }

    },
    tableHeaderColor ({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return 'background-color: #F0F0F1;color:black;font-size:14px;font-weight: 600;height:40px;'
      }
    },
    //行高亮
    tableRowClassName ({ row, rowIndex }) {
      if (typeof this.rowClassName) {
        return this.rowClassName(row);
      }
      return '';
    },
    // 点击当前行选中
    handleRowClick (row, column, event) {
      //给操作列设置不触发选中
      //如果有编辑删除按钮使用了模板函数，可以根据传递的column参数,判断里边的
      //label值，来判断是否触发选中
      // this.$nextTick(()=>{

      // })
      if (!this.selectIDfalg) {
        this.selectID = row.$index;

        this.$emit("row-click", row);
        if (!row.selectdisable) {
          if (this.handleRow == true || this.isType == "radio") {
            this.tableData.forEach(item => {
              if (row.id == item.id) {
                this.$refs.multipleTable.toggleRowSelection(item, true);
              } else {
                this.$refs.multipleTable.toggleRowSelection(item, false)
              }
            })
          } else {
            this.$refs.multipleTable.toggleRowSelection(row);//行点击选中
          }

        }
      }


    },
    // 单选
    handleChecked (row) {
      this.$emit("checkbox-change", row); return
      if (row.isChecked) {
        this.tableData.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          }
        });
        this.$emit("selection-change", row);
      } else {
        this.$emit("selection-change", "");
      }
    },
    // 一页显示条数
    handlePageSize (e) {
      this.$emit("handlePageSize", e);
    },
    // 页码
    handlePageNumber (e) {
      this.$emit("handlePageNumber", e);
    },
    // 多选
    handleSelectionChange (e) {
      this.$emit("selection-change", e);
    },
    goCellclick (row, column, event, cell) {
      // console.log('s',row,column,event,cell);
      this.$emit("cell-click", row, column, event, cell);

    },
  },
};
</script>

<style scoped>
::v-deep .selectAllbtnDis .cell .el-checkbox__inner {
  display: none;
}
::v-deep(.el-table__body-wrapper) {
  overflow: auto !important;
  padding-bottom: 1px !important;
}
::v-deep(.el-table__layout-table) {
  overflow: visible !important;
}
</style>