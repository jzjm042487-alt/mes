<!-- 生成一个弹窗组件 -->
<template>
  <div>
    <el-dialog :title="title" :visible.sync="visible" width="75%" :before-close="handleClose"
      :close-on-click-modal="false" :close-on-press-escape="false">
      <VTable :height="'60vh'" :isBorder="true" :columns="Column" :table-data="tableData">
      </VTable>
      <div slot="footer" class="dialog-footer">
        <el-button @click="visible = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import VTable from "@/components/Table_Component/Table_Component.vue";

export default {
  name: "ViewChange",
  components: {
      VTable
  },
  data () {
    return {
      visible: false,
      title: "临改查看",
      Column: [
        {
          label: "工号",
          prop: "momjobnumber",
        }, {
          label: "部件图号",
          prop: "mompartdrawingno",
        }, {
          label: "临改号",
          prop: "tempmodno",
        }, {
          label: "临改内容",
          prop: "affectedprocess",
        }, {
          label: "创建时间",
          prop: "momcreateedit_createdon",
        }, {
          label: "创建人",
          prop: "momcreateedit_createdby",
        },
      ],
      tableData: [],
    };
  },
  methods: {
    handleClose () {
      this.visible = false;
    },
    init (data) {
      this.visible = true;
      this.tableData = data;
    },
  },
};
</script>