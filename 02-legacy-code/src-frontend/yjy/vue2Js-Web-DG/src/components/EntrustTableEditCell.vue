<template>
  <div class="entrust-table-cell">
    <span
      v-if="!isActive"
      class="cell-display"
      :class="{ 'is-disabled': disabled, 'is-empty': !currentDisplayText }"
      :title="currentDisplayText"
      @click.stop="activate"
    >{{ currentDisplayText || placeholder }}</span>
    <!-- <el-select
      v-else-if="editType === 'weldingMethod'"
      ref="editor"
      v-model="row[field]"
      filterable
      allow-create
      default-first-option
      placeholder="请选择"
      size="mini"
      :disabled="disabled"
      :popper-append-to-body="true"
      @blur="deactivate"
      @change="deactivate"
    >
      <el-option
        v-for="opt in weldingMethodOptions"
        :key="opt.value"
        :label="opt.label"
        :value="opt.value"
      />
    </el-select> -->
   <el-select
      v-else-if="editType === 'weldingMethod'"
      ref="editor"
      v-model="row[field]"
      filterable
      clearable
      size="mini"
      :disabled="disabled"
      :popper-append-to-body="true"
      @change="deactivate"
    >
      <el-option
        v-for="item in weldingMethodOptions"
        :key="item.value"
        :label="item.label"
        :value="item.value"
      />
    </el-select>
    <el-select
      v-else-if="editType === 'sketch0'"
      ref="editor"
      v-model="row[field]"
      filterable
      clearable
      size="mini"
      :disabled="disabled"
      :popper-append-to-body="true"
      @visible-change="onSketch0Visible"
      @change="deactivate"
    >
      <el-option
        v-for="item in sketch0Options"
        :key="item.id"
        :label="item.momDiagramName"
        :value="item.id"
      />
    </el-select>
    <el-select
      v-else-if="editType === 'sketch1'"
      ref="editor"
      v-model="row[field]"
      filterable
      clearable
      size="mini"
      :disabled="disabled"
      :popper-append-to-body="true"
      @visible-change="onSketch1Visible"
      @change="deactivate"
    >
      <el-option
        v-for="item in sketch1Options"
        :key="item.id"
        :label="item.momDiagramName"
        :value="item.id"
      />
    </el-select>
    <el-select
      v-else-if="editType === 'selectbz'"
      ref="editor"
      v-model="row[field]"
      filterable
      clearable
      style="width: 100%"
      size="mini"
      placeholder="检验标准"
      :disabled="disabled"
      :popper-append-to-body="true"
      popper-class="select-dropdown-optimize"
      @visible-change="onBzVisible"
      @change="deactivate"
    >
      <el-option
        v-for="opt in standardOptions"
        :key="opt.id"
        :label="opt.momLLevelCode"
        :value="opt.id"
      />
    </el-select>
    <el-input
      v-else-if="editType === 'number'"
      ref="editor"
      v-model="row[field]"
      clearable
      size="mini"
      :disabled="disabled"
      @input="onNumberInput"
      @keypress.native="onNumberKeypress"
      @blur="deactivate"
    />
  </div>
</template>

<script>
export default {
  name: "EntrustTableEditCell",
  props: {
    row: { type: Object, required: true },
    field: { type: String, required: true },
    editType: { type: String, required: true },
    activeKey: { type: String, default: null },
    cellKey: { type: String, required: true },
    disabled: { type: Boolean, default: false },
    displayText: { type: String, default: "" },
    placeholder: { type: String, default: "点击编辑" },
    weldingMethodOptions: { type: Array, default: () => [] },
    sketch0Options: { type: Array, default: () => [] },
    sketch1Options: { type: Array, default: () => [] },
    standardOptions: { type: Array, default: () => [] },
  },
  data() {
    return {
      cachedDisplayText: ''
    };
  },
  computed: {
    isActive() {
      return this.activeKey === this.cellKey;
    },
    currentDisplayText() {
      return this.cachedDisplayText;
    }
  },
  watch: {
    isActive(val) {
      if (val) {
        this.$nextTick(() => {
          const editor = this.$refs.editor;
          if (editor && editor.focus) {
            editor.focus();
          }
        });
      } else {
        this.updateDisplayText();
      }
    },
    row: {
      deep: true,
      handler() {
        this.updateDisplayText();
      }
    },
    weldingMethodOptions: {
      deep: true,
      handler() {
        this.updateDisplayText();
      }
    },
    displayText() {
      this.updateDisplayText();
    }
  },
  mounted() {
    this.updateDisplayText();
  },
  methods: {
    updateDisplayText() {
      const value = this.row[this.field];
      if (!value && value !== 0) {
        this.cachedDisplayText = '';
        return;
      }
      
      if (this.editType === 'weldingMethod') {
        const strValue = String(value);
        if (this.weldingMethodOptions && Array.isArray(this.weldingMethodOptions)) {
          const opt = this.weldingMethodOptions.find(item => 
            item && item.value !== undefined && String(item.value) === strValue
          );
          if (opt && opt.label) {
            this.cachedDisplayText = opt.label;
            return;
          }
        }
        this.cachedDisplayText = strValue;
        return;
      }
      
      this.cachedDisplayText = this.displayText || (value !== null && value !== undefined ? String(value) : '');
    },
    activate() {
      if (this.disabled || this.isActive) return;
      this.$emit("activate", this.cellKey);
    },
    deactivate() {
      this.$emit("deactivate");
      setTimeout(() => {
        this.updateDisplayText();
        this.$forceUpdate();
      }, 0);
    },
    onSketch0Visible(val) {
      if (val) this.$emit("load-sketch0");
    },
    onSketch1Visible(val) {
      if (val) this.$emit("load-sketch1");
    },
    onBzVisible(val) {
      if (val) this.$emit("load-bz", this.row, this.field);
    },
    onNumberInput(val) {
      this.$emit("number-input", this.row, this.field, val);
    },
    onNumberKeypress(e) {
      this.$emit("number-keypress", e);
    },
  },
};
</script>

<style scoped>
.entrust-table-cell {
  min-height: 28px;
  line-height: 28px;
}
.cell-display {
  display: block;
  cursor: pointer;
  padding: 0 4px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  font-size: 12px;
}
.cell-display.is-disabled {
  cursor: not-allowed;
  color: #c0c4cc;
}
.cell-display.is-empty {
  color: #c0c4cc;
}
</style>
