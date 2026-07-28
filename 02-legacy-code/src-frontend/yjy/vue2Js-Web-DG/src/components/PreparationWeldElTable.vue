<template>
  <el-table
    :data="data"
    :height="height"
    :row-key="rowKey"
    v-loading="loading"
    border
    class="weld-model-table"
    :class="`weld-model-table--${weldTabType}`"
    :header-cell-style="headerCellStyle"
    :show-overflow-tooltip="false"
    @selection-change="$emit('selection-change', $event)"
    ref="innerTable"
  >
    <el-table-column width="50" align="center" type="selection" />
    <el-table-column
      align="center"
      type="index"
      label="序号"
      fixed="left"
      width="50"
    />
    <el-table-column
      prop="weldTypeName"
      fixed="left"
      width="120"
      label="焊缝类型"
      align="center"
      show-overflow-tooltip
    />
    <el-table-column
      prop="processSeqNumber"
      fixed="left"
      label="流程号"
      width="100"
      align="center"
      show-overflow-tooltip
    />
    <el-table-column
      prop="weldTotalNum"
      label="焊缝条数"
      width="100"
      align="center"
    />
    <el-table-column label="母材信息" align="center">
      <el-table-column prop="baseMetal" label="材质" width="120" align="center" />
      <el-table-column prop="baseMetalDiameter" label="外径" width="80" align="center" />
      <el-table-column prop="baseMetalThickness" label="壁厚" width="80" align="center" />
    </el-table-column>
    <el-table-column width="280" label="子材信息" align="center">
      <el-table-column prop="sonMetal" label="材质" width="120" align="center" />
      <el-table-column prop="sonMetalDiameter" label="外径" width="80" align="center" />
      <el-table-column prop="sonMetalThickness" label="壁厚" width="80" align="center" />
    </el-table-column>
    <el-table-column prop="groove" label="坡口形式" width="100" align="center" />
    <el-table-column prop="weldingMethod" label="焊接方法" width="150" align="center">
      <template slot-scope="scope">
        <entrust-table-edit-cell
          :row="scope.row"
          field="weldingMethod"
          edit-type="weldingMethod"
          :active-key="editingCellKey"
          :cell-key="cellKey(scope.row, 'weldingMethod')"
          :disabled="!scope.row.editAble"
          :display-text="weldingMethodLabel(scope.row.weldingMethod)"
          placeholder="请选择"
          :welding-method-options="weldingMethodOptions"
          @activate="editingCellKey = $event"
          @deactivate="editingCellKey = null"
        />
      </template>
    </el-table-column>
    <el-table-column label="简图信息" align="center">
      <el-table-column prop="groovePicId" label="坡口简图" width="150" align="center">
        <template slot-scope="scope">
          <entrust-table-edit-cell
            :row="scope.row"
            field="groovePicId"
            edit-type="sketch0"
            :active-key="editingCellKey"
            :cell-key="cellKey(scope.row, 'groovePicId')"
            :disabled="!scope.row.editAble"
            :display-text="sketchLabel(scope.row.groovePicId, sketch0Options)"
            placeholder="请选择"
            :sketch0-options="sketch0Options"
            @activate="editingCellKey = $event"
            @deactivate="editingCellKey = null"
            @load-sketch0="$emit('load-sketch0')"
          />
        </template>
      </el-table-column>
      <el-table-column prop="weldPicId" label="探伤简图" width="150" align="center">
        <template slot-scope="scope">
          <entrust-table-edit-cell
            :row="scope.row"
            field="weldPicId"
            edit-type="sketch1"
            :active-key="editingCellKey"
            :cell-key="cellKey(scope.row, 'weldPicId')"
            :disabled="!scope.row.editAble"
            :display-text="sketchLabel(scope.row.weldPicId, sketch1Options)"
            placeholder="请选择"
            :sketch1-options="sketch1Options"
            @activate="editingCellKey = $event"
            @deactivate="editingCellKey = null"
            @load-sketch1="$emit('load-sketch1')"
          />
        </template>
      </el-table-column>
    </el-table-column>
    <el-table-column
      prop="weldCode"
      label="焊缝编码"
      width="100"
      align="center"
      show-overflow-tooltip
    />
    <el-table-column prop="weldProcessName" label="焊接工序" width="150" align="center" />
    <el-table-column
      v-for="(item, index) in columns"
      :key="`col_${item.prop}_${index}`"
      :label="item.label"
      width="160"
      align="center"
      :show-overflow-tooltip="true"
    >
      <template slot-scope="scope">
        <entrust-table-edit-cell
          v-if="item.edittype === 'selectbz'"
          :row="scope.row"
          :field="item.prop"
          edit-type="selectbz"
          :active-key="editingCellKey"
          :cell-key="cellKey(scope.row, item.prop)"
          :disabled="!scope.row.editAble"
          :display-text="standardLabel(scope.row[item.prop])"
          placeholder="检验标准"
          :standard-options="standardOptions"
          @activate="editingCellKey = $event"
          @deactivate="editingCellKey = null"
          @load-bz="(row, prop) => $emit('load-bz', row, prop)"
        />
        <entrust-table-edit-cell
          v-else-if="item.edittype === 'number'"
          :row="scope.row"
          :field="item.prop"
          edit-type="number"
          :active-key="editingCellKey"
          :cell-key="cellKey(scope.row, item.prop)"
          :disabled="!scope.row.editAble"
          :display-text="formatNumberDisplay(scope.row[item.prop])"
          placeholder="抽检比例"
          @activate="editingCellKey = $event"
          @deactivate="editingCellKey = null"
          @number-input="(row, prop, val) => $emit('number-input', row, prop, val)"
          @number-keypress="(e) => $emit('number-keypress', e)"
        />
      </template>
    </el-table-column>
    <el-table-column align="center" fixed="right" label="操作" width="80">
      <template slot-scope="{ row }">
        <button class="btn bgcolor" @click="$emit('view', row)" v-preventReClick>查看</button>
      </template>
    </el-table-column>
  </el-table>
</template>

<script>
import EntrustTableEditCell from "@/components/EntrustTableEditCell.vue";

export default {
  name: "PreparationWeldElTable",
  components: { EntrustTableEditCell },
  props: {
    /** preparation=备料焊缝 fixed=固定焊缝 */
    weldTabType: {
      type: String,
      default: "preparation",
      validator: (v) => ["preparation", "fixed"].includes(v),
    },
    data: { type: Array, default: () => [] },
    height: { type: String, default: "" },
    loading: { type: Boolean, default: false },
    columns: { type: Array, default: () => [] },
    rowKey: { type: Function, required: true },
    weldingMethodOptions: { type: Array, default: () => [] },
    sketch0Options: { type: Array, default: () => [] },
    sketch1Options: { type: Array, default: () => [] },
    standardOptions: { type: Array, default: () => [] },
    standardLabelMap: { type: Object, default: () => ({}) },
    sketch0LabelMap: { type: Object, default: () => ({}) },
    sketch1LabelMap: { type: Object, default: () => ({}) },
  },
  data() {
    return {
      editingCellKey: null,
      headerCellStyle: {
        "background-color": "#f0f2f5",
        "font-weight": "bold",
        color: "#303133",
      },
    };
  },
  watch: {
    data() {
      this.editingCellKey = null;
    },
    columns() {
      this.editingCellKey = null;
    },
  },
  methods: {
    doLayout() {
      const table = this.$refs.innerTable;
      if (table && table.doLayout) {
        table.doLayout();
      }
    },
    cellKey(row, prop) {
      return `${this.rowKey(row)}__${prop}`;
    },
    standardLabel(id) {
      if (id == null || id === "") return "";
      return this.standardLabelMap[id] || String(id);
    },
    weldingMethodLabel(value) {
      if (value == null || value === "" || value === undefined) return "";
      const strValue = String(value);
      if (!this.weldingMethodOptions || !Array.isArray(this.weldingMethodOptions) || this.weldingMethodOptions.length === 0) {
        return strValue;
      }
      const opt = this.weldingMethodOptions.find(item => item && item.value !== undefined && String(item.value) === strValue);
      return opt && opt.label ? opt.label : strValue;
    },
    sketchLabel(id, list) {
      if (id == null || id === "") return "";
      const map = list === this.sketch0Options ? this.sketch0LabelMap : this.sketch1LabelMap;
      return map[id] || "";
    },
    formatNumberDisplay(val) {
      return val === 0 || val ? String(val) : "";
    },
  },
};
</script>
