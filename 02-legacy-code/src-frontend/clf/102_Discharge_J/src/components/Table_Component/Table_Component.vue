<template>
    <div>
      <div style="position: relative;">
        <el-table
        :data="tableData"
        style="width: 100%"
        :cell-style="{padding:'5px 0','font-size':'13px'}"
        :border="isBorder"
        v-loading="loading"
        ref="multipleTable"
        :height="height"
        :header-cell-style="tableHeaderColor"
        @row-click="handleRowClick" 
        @selection-change="(e) => handleSelectionChange(e)"
      >
        <el-table-column    width="45"  label="选择" align="center" v-if="isType == 'checkbox'">
          <template slot-scope="{ row }">
            <el-checkbox v-model="row.isChecked" @change="handleChecked(row)" />
          </template>
        </el-table-column>
        <el-table-column  width="45" align="center" type="selection" v-else-if="isType == 'selection'"/>
        <el-table-column  :index="1" label="序号" width="56" type="index" align="center" v-if="isIndex"/>
        <template v-for="(item, index) in columns">
          <!-- 插槽：文字需要特殊显示 | 操作 :fixed="item.fixed"-->
          <el-table-column v-if="item.slot" :key="index" :fixed="item.fixed" :label="item.label"  :align="item.align"
            :width="item.width"
          >
            <template slot-scope="{ row }">
              <slot :name="item.slot" :row="row"></slot>
            </template>
          </el-table-column>
          <!-- 文字不需要特殊显示  :fixed="item.fixed"-->
          <el-table-column v-else :key="index" :prop="item.prop" :label="item.label"
            :width="item.width"
            :align="item.align"
          >
            <template slot-scope="scope">
              <span>{{scope.row[item.prop] ? scope.row[item.prop] : "-" }}</span>
            </template>
          </el-table-column>
        </template>
      </el-table>
      <!-- 分页 -->
      <div style="margin:auto;display: flex;align-items: center;justify-content: flex-end;" v-if="!margintop">
          <el-pagination
        v-if="isPagination&&tableData.length>0"
        background
        style="text-align: right; padding: 6px 0"
        @size-change="(e) => handlePageSize(e)"
        @current-change="(e) => handlePageNumber(e)"
        :small="true"
        :current-page="isPagination.pageNumber"
        :page-sizes="isPagination.pageSizeOptions"
        :page-size="isPagination.pageSize"
        layout="total, sizes, prev, pager, next"
        :total="isPagination.total"
      />
      </div>
      <div v-else style="margin:auto;display: flex;align-items: center;justify-content: flex-end;margin-top: 20px;">
          <el-pagination
        v-if="isPagination&&tableData.length>0"
        background
        style="text-align: right; padding: 6px 0"
        @size-change="(e) => handlePageSize(e)"
        @current-change="(e) => handlePageNumber(e)"
        :small="true"
        :current-page="isPagination.pageNumber"
        :page-sizes="isPagination.pageSizeOptions"
        :page-size="isPagination.pageSize"
        layout="total, sizes, prev, pager, next"
        :total="isPagination.total"
      />
      </div>
      </div>
    </div>
  </template>
   
  <script>
  export default {
    name: "",
    props: {
      handleRow:{type: Boolean, default: () => true },  //是否开启行点击 默认开启
      margintop:{type: String, },//分页样式
      isBorder: { type: Boolean, default: () => true }, //是否添加边框
      loading: { type: Boolean, default: () => false }, //是否展示loading效果
      isIndex: { type: Boolean, default: () => true }, //是否值展示
      isType: { type: String }, // checkbox | selection 单选 | 多选
      height:{type: String }, // 高度
      isPagination: { type: Object, default: () => {} }, //是否显示分页
      tableData: { type: Array, default: () => [] }, // 数据
      columns: { type: Array, default: () => [], required: true }, //表头
    },
    methods: {
      tableHeaderColor({ row, column, rowIndex, columnIndex }) {
        if (rowIndex === 0) {
          return "color:rgba(0, 0, 0, .65);height:30px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
        }
      },
      // 点击当前行选中
      handleRowClick(row, column, event){
        this.tableData.forEach(item=>{
        if(row.id==item.id){
          this.$refs.multipleTable.toggleRowSelection(item,true);
        }else{
          this.$refs.multipleTable.toggleRowSelection(item, false)
        }
      })
      this.$emit("handleRowClick", row);
      //给操作列设置不触发选中
      //如果有编辑删除按钮使用了模板函数，可以根据传递的column参数,判断里边的
      //label值，来判断是否触发选中
      // this.$nextTick(()=>{
        
      // })
      // if(this.handleRow==true){
      //   this.$refs.multipleTable.toggleRowSelection(row);
      // }else{
      //   this.$emit("handleRowClick", row);
      // }
    },
      // 一页显示条数
      handlePageSize(e) {
        this.$emit("handlePageSize", e);
      },
      // 页码
      handlePageNumber(e) {
        this.$emit("handlePageNumber", e);
      },
      // 多选
      handleSelectionChange(e) {
        this.$emit("selection-change", e);
      },
      // 单选
      handleChecked(row) {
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
    },
  };
  </script>
   
  <style lang="" scoped>

  </style>