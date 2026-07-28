<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #code_slot>
          <el-select v-model="formData.warehouseID" placeholder="仓库" @change="submitForm" clearable>
            <el-option v-for="item in codeOpt" :label="item.type" :value="item.parms"></el-option>
          </el-select>
        </template>
        <template #broove_slot1>
          <el-select v-model="formData.broove_1" placeholder="左倒角" clearable>
            <el-option label="是" :value="1"></el-option>
            <el-option label="否" :value="0"></el-option>
          </el-select>
        </template>
        <template #broove_slot2>
          <el-select v-model="formData.broove_2" placeholder="右倒角" clearable>
            <el-option label="是" :value="1"></el-option>
            <el-option label="否" :value="0"></el-option>
          </el-select>
        </template>
      </VForm>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>库存</h4>
          <i class="blue" style="margin-left: 12px;font-size: 16px;">库存总数：<b>{{ TOTAL }}</b></i>
        </div>
        <div class="fx fx-group">
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" @selection-change="selectChange" :small="true"
        is-type="radio" :isPagination="isPagination" @handle-page-number="loadData">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #type_slot="{ row }">
          <el-tag type="info" v-if="row.itemType == 10" effect="dark">原材料</el-tag>
          <el-tag type="warning" v-else-if="row.itemType == 21" effect="dark">管段</el-tag>
          <el-tag type="" v-else-if="row.itemType == 22" effect="dark">管圈</el-tag>
        </template>

      </VTable>

    </main>

    <!-- 弹窗等 -->
    <footer>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";

/* ✨1.特殊属性 */
const TOTAL = ref(0); //入库总数
// 筛选表单字段
const fieldConf = [{
  prop: "RackID",
  label: "仓库",
  slot: "code_slot",
}, {
  prop: "part_no",
  label: "工号",
}, {
  prop: "part_drawing_no",
  label: "部件图号",
}, {
  prop: "component_no",
  label: "零件图号",
}, {
  prop: "material_quality",
  label: "材质",
}, {
  prop: "outside_diameter",
  label: "外径",
}, {
  prop: "wall_thickness",
  label: "壁厚",
}, {
  prop: "material_length",
  label: "理论长度",
}, {
  prop: "material_reallength",
  label: "实际长度",
}, {
  prop: "broove_1",
  label: "左倒角",
  slot: "broove_slot1"
}, {
  prop: "broove_2",
  label: "右倒角",
  slot: "broove_slot2"
}, {
  prop: "splicing",
  label: "接长形式",
}, {
  prop: "pipe_property",
  label: "管段属性",
},]
// 表单值
let formData = reactive({
  "warehouseID": "",
  "RackID": "",
  "part_no": "",
  "part_drawing_no": "",
  "component_no": "",
  "material_quality": "",
  "outside_diameter": "",
  "wall_thickness": "",
  "material_length": "",
  "material_reallength": "",
  "pipe_property": "",
  "broove_1": "",
  "broove_2": "",
  "splicing": "",
  pageSize: 20,
  currentPage: 1,
})

// 表格字段配置
const Columns = [
  {
    label: "仓库id",
    prop: "rackID",
  }, {
    label: "数量",
    prop: "material_number",
  }, {
    label: "工号",
    prop: "part_no",
  }, {
    label: "部件图号",
    prop: "part_drawing_no",
  }, {
    label: "零件图号",
    prop: "component_no",
  }, {
    label: "材质",
    prop: "material_quality",
  }, {
    label: "外径",
    prop: "outside_diameter",
  }, {
    label: "壁厚",
    prop: "wall_thickness",
  }, {
    label: "理论长度",
    prop: "material_length",
  }, {
    label: "实际长度",
    prop: "material_reallength",
  }, {
    label: "左倒角",
    prop: "broove_1",
    format: (row: any, col: any, val: any) => { return val == 1 ? "倒角" : "否" }
  }, {
    label: "右倒角",
    prop: "broove_2",
    format: (row: any, col: any, val: any) => { return val == 1 ? "倒角" : "否" }
  }, {
    label: "接长形式",
    prop: "splicing",
  }, {
    prop: "pipe_property",
    label: "管段属性",
  },
]
// 仓库下拉
const codeOpt = [
  {
    type: "1号库",
    parms: "1",
  }, {
    type: "当班库",
    parms: "2",
  }, {
    type: "2号库",
    parms: "3",
  }, {
    type: "分拣库",
    parms: "4",
  },
]

/* ✨2.变量声明 */
// 分页器
const isPagination = reactive({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})
let tableData = ref([])//表格

// 表格选择
let selections = ref<any[]>([]);


/* ✨3.事件函数 */

function submitForm() {
  formData.currentPage = 1;
  loadData();
}
//加载数据
async function loadData() {
  formData.currentPage = isPagination.pageNumber;
  formData.pageSize = isPagination.pageSize;
  let query: any = { ...formData };
  query.broove_1 === "" && (delete query.broove_1);
  query.broove_2 === "" && (delete query.broove_2);
  if (formData.pipe_property === "") {
    query.pipe_property = null;
  }
  $post("/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataList",
    query,
  ).then((res) => {
    tableData.value = res.data;
    TOTAL.value = res.materialNumber || 0;
    isPagination.total = res.total || 0;
  })
}
// 多选
function selectChange(row: any) {
  selections.value = row;
}

/* ✨4.功能按钮函数 */



/* ✨5.默认执行函数 */

onMounted(() => {
  loadData();
})
</script>

<style scoped>
.header-search {
  box-shadow: var(--el-box-shadow-light);
}

.tree-box {
  border-right: 1px solid rgba(57, 66, 100, .08);
  padding: 20px 10px;
}
</style>
