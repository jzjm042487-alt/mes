<template>
  <el-dialog
    title="选择工艺文件"
    :visible.sync="dialogVisible"
    width="60%"
    :close-on-click-modal="false"
    @close="handleClose"
  >
    <div style="margin-bottom: 15px; display: flex; align-items: center; gap: 10px">
      <el-input
        v-model="keyword"
        placeholder="请输入关键词搜索"
        style="width: 300px"
        size="small"
        @keyup.enter.native="handleSearch"
      >
        <el-button slot="append" icon="el-icon-search" @click="handleSearch"></el-button>
      </el-input>
      <span  style="color: #409EFF; font-size: 14px">
        已选择 {{ selectedCount }} 条
      </span>
      <el-button v-if="selectedCount > 0" size="small" @click="clearSelection">清空选中</el-button>
    </div>

    <el-table
      ref="fileTable"
      v-loading="loading"
      :data="tableData"
      border
      height="400"
      @selection-change="handleSelectionChange"
      @select="handleSelect"
      style="width: 100%"
    >
      <el-table-column type="selection" width="55" align="center"></el-table-column>
      <el-table-column prop="momfilenumbers" label="文件号" align="center"></el-table-column>
      <el-table-column prop="bjinfo" label="部件信息" align="center"></el-table-column>
      <el-table-column prop="drawing" label="零件图号" align="center"></el-table-column>
    </el-table>

    <span slot="footer" class="dialog-footer">
      <el-button @click="handleClose" size="small">取 消</el-button>
      <el-button type="primary" @click="handleConfirm" size="small">确 定</el-button>
    </span>
  </el-dialog>
</template>

<script>
export default {
  name: "FileSelectModal",
    data() {
    return {
      dialogVisible: false,
      keyword: "",
      tableData: [],
      currentRow: null,
      apiUrl: "",
      loading: false,
      selectedMap: {},
      isClearing: false,
    };
  },
  computed: {
    selectedCount() {
      return Object.keys(this.selectedMap).length;
    },
  },
  methods: {
    open(row) {
      this.currentRow = row;
      this.keyword = "";
      this.tableData = [];
      this.selectedMap = {};
      this.isClearing = false;

      // 根据 dataly 字段决定调用哪个接口
      if (row.dataly === "T5") {
        this.apiUrl = "/api/dgmompt/dgmomgl/v1.0/mom/BomController/findFileNameFuzzy";
      } else if (row.dataly === "一体化") {
        this.apiUrl = "/api/dgmompt/dgmomgl/v1.0/mom/BomController/findYthFileNumberFuzzy";
      }

      this.dialogVisible = true;
    },
    handleSearch() {
      if (!this.apiUrl) {
        this.$message.error("接口地址未配置");
        return;
      }

      this.tableData = [];
      this.isClearing = true;
      this.loading = true;

      this.$http
        .post(this.apiUrl, { keyword: this.keyword })
        .then((res) => {
          this.loading = false;
          if (res.status === 200 && res.data.code === 200) {
            const data = res.data.data || [];

            // 从返回数据中移除已缓存的数据，避免重复
            const cachedIds = new Set(Object.keys(this.selectedMap));
            const filteredData = data.filter((item) => !cachedIds.has(item.id));

            // 将缓存的选中数据添加到表格前列
            const cachedData = Object.values(this.selectedMap);
            this.tableData = [...cachedData, ...filteredData];

            // 恢复缓存数据的选中状态
            this.$nextTick(() => {
              cachedData.forEach((row) => {
                this.$refs.fileTable.toggleRowSelection(row, true);
              });
            });
          } else {
            this.$message.error(res.data.msg || "查询失败");
          }
        })
        .catch(() => {
          this.loading = false;
        })
        .finally(() => {
          this.isClearing = false;
        });
    },
    // 单行选中/取消事件
    handleSelect(selection, row) {
      if (this.isClearing) return;

      if (selection.includes(row)) {
        // 选中：添加到对象
        this.$set(this.selectedMap, row.id, row);
      } else {
        // 取消选中：从对象移除
        this.$delete(this.selectedMap, row.id);
      }
    },
    // 全选/取消全选事件
    handleSelectionChange(selection) {
      if (this.isClearing) return;

      // 通过对比找出新增和移除的项
      const currentIds = new Set(this.tableData.map((item) => item.id));
      const newSelectionIds = new Set(selection.map((item) => item.id));

      // 遍历当前表格数据，处理选中状态变化
      this.tableData.forEach((item) => {
        if (newSelectionIds.has(item.id)) {
          this.$set(this.selectedMap, item.id, item);
        } else if (currentIds.has(item.id)) {
          this.$delete(this.selectedMap, item.id);
        }
      });
    },
    clearSelection() {
      this.isClearing = true;
      this.selectedMap = {};
      this.$refs.fileTable.clearSelection();
      this.$nextTick(() => {
        this.isClearing = false;
      });
    },
    handleConfirm() {
      if (this.selectedCount === 0) {
        this.$message.warning("请至少选择一个文件");
        return;
      }

      // 用逗号拼接选中的文件号
      const selectedData = Object.values(this.selectedMap);
      const fileNumbers = selectedData.map((row) => row.id).join(",");

      this.$emit("confirm", {
        row: this.currentRow,
        fileNumbers: fileNumbers,
      });

      this.handleClose();
    },
    handleClose() {
      this.dialogVisible = false;
      this.keyword = "";
      this.tableData = [];
      this.selectedMap = {};
      this.currentRow = null;
      this.apiUrl = "";
      this.loading = false;
      this.isClearing = false;
    },
  },
};
</script>

<style scoped>
</style>
