<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #code_slot>
          <el-select v-model="formData.wareCode" @change="submitForm" placeholder="仓库编码">
            <el-option v-for="item in codeOpt" :label="item.type" :value="item.parms"></el-option>
          </el-select>
        </template>
        <template #no_slot>
          <VSelect :value="formData.itemNo" valuefield="itemCode" labelfield="itemCode" clearable :options="noOpt"
            :isremote="getNoOpt" :loading="selectLoad" @update="(val: any) => { formData.itemNo = val }">
          </VSelect>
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
        </div>
        <div class="fx fx-group">
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" @selection-change="selectChange" :small="true"
        is-type="radio" :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData">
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
import { ElMessage } from "element-plus";
import VSelect from "@/components/select/index.vue";

/* ✨1.特殊属性 */
// 筛选表单字段
const fieldConf = [{
  prop: "itemNo",
  label: "物料标识编码",
  slot: "no_slot",
  span: 5,
}, {
  prop: "wareCode",
  label: "仓库编码",
  slot: "code_slot",
  span: 5,
},]
// 表单值
let formData = reactive({
  wareCode: '',
  itemNo: '',
})

// 表格字段配置
const Columns = [
  {
    label: "WMS物料标识",
    prop: "itemId",
  }, {
    label: "物料名称",
    prop: "itemName",
  }, {
    label: "物料编码",
    prop: "itemCode",
  }, {
    label: "目标仓库编码",
    prop: "wareCode",
  }, {
    label: "WMS货位编码",
    prop: "cellCode",
  }, {
    label: "物料数量",
    prop: "quantity",
  }, {
    label: "长度(mm)",
    prop: "length",
  }, {
    label: "外径",
    prop: "externalDiameter",
  }, {
    label: "壁厚",
    prop: "thickNess",
  }, {
    label: "材质",
    prop: "mrl",
  }, {
    label: "左坡口",
    prop: "leftChamfer",
  }, {
    label: "右坡口",
    prop: "rightChamfer",
  }, {
    label: "左内镗",
    prop: "leftinsideboring",
  }, {
    label: "右内镗",
    prop: "rightinsideboring",
  }, {
    label: "左缩口",
    prop: "leftnecking",
  }, {
    label: "右缩口",
    prop: "rightnecking",
  },{
    label: "左磨光",
    prop: "leftpolish",
  }, {
    label: "右磨光",
    prop: "rightpolish",
  }, {
    label: "左焊口",
    prop: "leftweld",
  }, {
    label: "右焊口",
    prop: "rightweld",
  },{
    label: "物料类型",
    prop: "itemType",
    slot: "type_slot"
  },
]
// 编码下拉
const codeOpt = [
  {
    type: "原材料智能立库",
    parms: "RawAuto",
  }, {
    type: "原材料地装人工库",
    parms: "RawManual",
  }, {
    type: "半成品地堆库",
    parms: "SemiManual",
  }, {
    type: "焊前智能立体库",
    parms: "GphqAuto",
  }, {
    type: "焊前地堆人工库",
    parms: "GphqManual",
  }, {
    type: "中间智能立体库",
    parms: "GphhAuto",
  },
]
// 编号下拉
let selectLoad = ref(false);
const noOpt = ref<any[]>([]);

/* ✨2.变量声明 */

let tableData = ref([])//表格
// 表格选择
let selections = ref<any[]>([]);

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})

/* ✨3.事件函数 */

//加载数据
async function loadData() {
  let query = {
    startpage: isPagination.value.pageNumber,
    limitlength: isPagination.value.pageSize,
    wareCode: formData.wareCode,
    itemNo: formData.itemNo,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/wms/queryStockItem', query);
  if (res.status == 200 && res.data) {
    tableData.value = res.data;
    isPagination.value.total = res.count || 0;
  }
}
// 查询编号
function getNoOpt(val: string) {
  selectLoad.value = true;
  $post("api/dgmompt/dgmomgl/v1.0/wms/queryProductCatalog", { searchValue: val }, false).then((res) => {
    selectLoad.value = false;
    noOpt.value = res.data || [];
  })
}
// 多选
function selectChange(row: any) {
  selections.value = row;
}

/* ✨4.功能按钮函数 */

// 保存
async function submitForm() {
  if (formData.wareCode !== '') {
    isPagination.value.pageNumber = 1;
    loadData();
  } else {
    ElMessage.warning("请先选择仓库编码")
  }
}


/* ✨5.默认执行函数 */

onMounted(() => {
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
