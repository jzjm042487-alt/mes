<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
      </VForm>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <div class="col-table-item fx-col" v-drag="'bottom'">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>数据列表</h4>
          </div>
          <div class="fx fx-group">
          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData" :row-click="loadChildData" :small="true"
          @selection-change="selectChange" :isPagination="isPagination" @handle-page-number="loadData" is-type="">
          <!-- 使用下划线间隔命名slot方便搜索 -->
          <template #act_slot="{ row }">
            <el-button style="color: #fff;" :color="__primary" @click="editRow(row)" size="small" v-show="!row.able">修
              改</el-button>
            <el-button type="success" @click="saveRow(row)" size="small" v-show="row.able">保 存</el-button>
            <el-button type="info" @click="cancelSave(row)" size="small" v-show="row.able">取消</el-button>
          </template>
          <template #momBudgetAmount="{ row }">
            <el-input v-model.number="row.momBudgetAmount" placeholder="请输入" type="number" v-if="row.able"></el-input>
            <span v-else>{{ row.momBudgetAmount }}</span>
          </template>
          <template #momFixedAmount="{ row }">
            <el-input v-model.number="row.momFixedAmount" placeholder="请输入" type="number" v-if="row.able"></el-input>
            <span v-else>{{ row.momFixedAmount }}</span>
          </template>
        </VTable>
      </div>

      <div class="col-table-item fx-col fx-fill">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <h4>详情</h4>
          </div>
          <div class="fx fx-group">
            <el-input v-model="formData.momManufacturer" placeholder="承制厂商"></el-input>
            <el-button type="primary" size="small" @click="loadChildData(clickRow)" style="margin: 2px 5px 0 15px;">筛
              选</el-button>
          </div>
        </div>
        <VTable :columns="(childColumns as any)" :table-data="tableChildData" :small="true" is-type="" :tree="{
          slot: 'tree-node',
          click: loadTreeData
        }">
          <template #tree-node="{ row }">
            <div class="tree-table">
              <el-table :data="ChildTreeData[row.id]" size="small" header-row-class-name="header-row" border fit>
                <el-table-column label="申请行号" prop="rfqitemid" align="center"></el-table-column>
                <el-table-column label="物料描述" prop="materialname" align="center"></el-table-column>
                <el-table-column label="中标数量" prop="bidquantity" align="center"></el-table-column>
                <el-table-column label="成交单价" prop="conbidprice" align="center"></el-table-column>
                <el-table-column label="税率" prop="taxrate" align="center"></el-table-column>
                <el-table-column label="成交金额" prop="bidvalue" align="center"></el-table-column>
                <el-table-column label="交货地点" prop="customfield5" align="center"></el-table-column>
                <el-table-column label="交货日期" prop="customfield1" align="center"></el-table-column>
              </el-table>
            </div>
          </template>

          <template #momProportion="{ row }">
            <el-input v-model.number="row.momProportion" placeholder="请输入" v-if="row.able"></el-input>
            <span v-else>{{ row.momProportion }}</span>
          </template>
          <template #momIsNewManufacturer="{ row }">
            <el-switch v-model="row.momIsNewManufacturer" v-if="row.able" active-value="1"
              inactive-value="0"></el-switch>
            <span v-else>{{ row.momIsNewManufacturer === '1' ? '是' : '否' }}</span>
          </template>
          <template #act_slot="{ row }">
            <el-button style="color: #fff;" :color="__primary" @click="editRow(row)" size="small" v-show="!row.able">修
              改</el-button>
            <el-button type="success" @click="saveRow(row)" size="small" v-show="row.able">保存</el-button>
            <el-button type="info" @click="cancelSave(row)" size="small" v-show="row.able">取消</el-button>
          </template>
        </VTable>
      </div>
    </main>

    <!-- 弹窗等 -->
    <footer>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { getTheme } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import { ElNotification } from "element-plus";

/* ✨1.特殊属性 */
// 筛选表单字段
const fieldConf = [{
  prop: "momBidNumber",
  label: "标书号"
},]

// 表单值
let formData = reactive({
  momBidNumber: '',
  momManufacturer: '',
})
// 表格字段配置
const Columns = [
  {
    label: "标书号",
    prop: "momBidNumber",
  }, {
    label: "中标通知书总金额",
    prop: "momTotalAmount",
  }, {
    label: "预算金额",
    prop: "momBudgetAmount",
    slot: "momBudgetAmount",
  }, {
    label: "定标金额",
    prop: "momFixedAmount",
    slot: "momFixedAmount",
  }, {
    label: "操作",
    slot: "act_slot",
  },
]
const childColumns = [
  {
    label: "承制厂商",
    prop: "momManufacturer",
    width: 100,
  }, {
    label: "中标通知书金额",
    prop: "momWinningBidAmount",
    width: 100,
  }, {
    label: "比例",
    prop: "momProportion",
    slot: "momProportion",
  }, {
    label: "新增供货方",
    prop: "momIsNewManufacturer",
    slot: "momIsNewManufacturer",
  }, {
    label: "操作",
    slot: "act_slot",
  },
]

// 编辑行
function editRow(row: any) {
  row.able = !row.able;
}
// 保存行
function saveRow(row: any) {
  // 父表格修改，只传row ， 子表格修改，传父级row和子表数据
  const data = row.isChild ? clickRow.value : row;
  const query: any = { ...data, details: null };
  if (row.isChild) {
    query.details = tableChildData.value;
  }
  $post('/api/dgmompt/dgmomgl/v1.0/bidConfigureService/updateBsData', query)
    .then(res => {
      ElNotification.success({ message: '修改成功' });
      row.able = false;
      loadData();
    })
}

// 取消保存
function cancelSave(row: any) {
  row.able = false;
}

/* ✨2.变量声明 */


let tableData = ref([])//表格
let tableChildData = ref([]);//子表
// 表格选择
let selections = ref<any[]>([]);
// 表格点击
const clickRow = ref<any>();

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})

/* ✨3.事件函数 */

//加载数据
async function loadData() {
  clickRow.value = null;
  formData.momManufacturer = '';
  selections.value = [];
  ChildTreeData.value = {};
  let query = {
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
    momBidNumber: formData.momBidNumber,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/bidConfigureService/queryBsData', query)
  tableData.value = res.data || [];
  isPagination.value.total = res.total || 0;
  tableChildData.value = [];
}

// 主表行点击
function selectChange(data: any[]) {
  selections.value = data || [];
}

//加载子表
function loadChildData(row: any) {
  if (!row || (clickRow.value && row.id === clickRow.value.id)) { return };
  clickRow.value = row;
  return $post('/api/dgmompt/dgmomgl/v1.0/bidConfigureService/queryBsMxData', {
    id: row.id,
    momManufacturer: formData.momManufacturer,
    momBidNumber: row.momBidNumber,
  }).then((res: any) => {
    tableChildData.value = res.data || [];
    tableChildData.value.forEach((item: any) => {
      item.momBidNumber = row.momBidNumber;
      item.isChild = true;
    })
  });
}

// 加载树
const ChildTreeData = ref<Record<string, any[]>>({}); //树状数据缓存

function loadTreeData(row: any, expandedRows: any[]) {
  const id: string = row.id;
  const flag = expandedRows.some((item: any) => id === item.id);
  if (flag) {
    $post("/api/dgmompt/dgmomgl/v1.0/bidConfigureService/queryBsJsData", {
      momBidNumber: row.momBidNumber,
      momManufacturer: row.momManufacturer,
    }).then((res) => {
      ChildTreeData.value[id] = res.data;
    })
  }
}

/* ✨4.功能按钮函数 */

// 保存
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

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

.col-table-item {
  height: 50%;
  position: relative;
}
</style>
