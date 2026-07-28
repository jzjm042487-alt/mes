<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #status_slot>
          <el-select v-model="formData.status" placeholder="">
            <el-option label="全部" :value="''"></el-option>
            <el-option label="未下发" :value="0"></el-option>
            <el-option label="部分下发" :value="1"></el-option>
            <el-option label="已下发" :value="2"></el-option>
            <el-option label="已完成" :value="3"></el-option>
          </el-select>
        </template>
        <template #month_slot>
          <el-date-picker v-model="formData.plantime" type="month" placeholder="日期" value-format="YYYY-MM" />
        </template>
      </VForm>
    </nav>

    <!-- 主体 -->
    <main class="main-table fx-col fx-fill">
      <el-row style="height: 100%;">
        <el-col :span="4" class="filter-tree">
          <el-form-item label="计划时间:">
            <el-input v-model="filterText" clearable placeholder="筛选" />
          </el-form-item>
          <el-divider style="margin: 0 0 10px 0;"></el-divider>

          <!-- 树状图 -->
          <el-tree :data="treeData" :props="treeProps" accordion @node-click="handleNodeClick"
            :filter-node-method="filterNode" ref="treeRef" />
        </el-col>
        <el-col :span="20" class="fx-col" style="height: 100% ;overflow: hidden;">
          <div class="col-table-item drag-box" style="padding-top: 12px;" v-drag="'bottom'">
            <!-- 主表 -->
            <VTable :columns="(Columns as any)" :table-data="tableData" :row-click="selectChange" :small="true"
              :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData">
              <template #status_slot="{ row }">
                <el-tag type="info" v-if="row.status == '0'" effect="dark">未下发</el-tag>
                <el-tag type="warning" v-else-if="row.status == '1'" effect="dark">部分下发</el-tag>
                <el-tag type="" v-else-if="row.status == '2'" effect="dark">已下发</el-tag>
                <el-tag type="success" v-else effect="dark">已完成</el-tag>
              </template>
            </VTable>
          </div>

          <div class="col-table-item fx-col fx-fill">
            <!-- 子表 -->
            <div class="table-header fx-b-c">
              <div class="fx" style="align-items: baseline;">
                <h4>任务明细</h4>
              </div>
              <div class="fx fx-group">
                <el-input v-model="selections.compdrawingno" @keyup.enter="loadChildData" placeholder="零件图号"
                  style="padding-right: 20px;">
                  <template #append>
                    <span style="color:#409eff ;" class="search-btn" @click="loadChildData">
                      <el-icon>
                        <Search />
                      </el-icon>查询
                    </span>
                  </template>
                </el-input>
                <el-button style="color: #fff;" :color="__primary" @click="openEdit"
                  :disabled="planBtnAble">选择工位</el-button>
              </div>
            </div>
            <VTable :columns="(childColumns as any)" :table-data="tableChildData" :small="true"
              :isPagination="ChildPagination" @handlePageSize="loadChildData" @handlePageNumber="loadChildData"
              is-type="radio" @selection-change="selectChildChange" :tree="ChildTreeCof">
              <!-- 使用下划线间隔命名slot方便搜索 -->
              <template #tree_slot="{ row }">
                <div class="tree-table">
                  <el-table :data="ChildTreeData[row.pfid]" size="small" header-row-class-name="header-row" border fit>
                    <el-table-column :index="1" label="序号" width="56" type="index" align="center" />
                    <el-table-column label="设计数量" prop="planqty" align="center" width="90"></el-table-column>
                    <el-table-column label="已派工数量" prop="hasdispatchedqty" align="center" width="90"></el-table-column>
                    <el-table-column label="长度" prop="length" align="center"></el-table-column>
                    <el-table-column label="段号" prop="no" align="center" width="90"></el-table-column>
                    <el-table-column label="连续段号" prop="nos" align="center"></el-table-column>
                    <el-table-column label="材质" prop="material" align="center"></el-table-column>
                    <el-table-column label="规格" prop="specifications" align="center"></el-table-column>
                    <el-table-column label="是否手弯" prop="iselbow" align="center">
                      <el-tag type="" v-if="row.iselbow == '1'" effect="dark">是</el-tag>
                      <span v-else>否</span>
                    </el-table-column>
                    <el-table-column label="左焊口" prop="momleftweld" align="center"></el-table-column>
                    <el-table-column label="右焊口" prop="momrightweld" align="center"></el-table-column>
                  </el-table>
                </div>
              </template>
              <template #status_slot="{ row }">
                <el-tag type="info" v-if="row.status == '0'" effect="dark">未下发</el-tag>
                <el-tag type="warning" v-else-if="row.status == '1'" effect="dark">部分下发</el-tag>
                <el-tag type="" v-else-if="row.status == '2'" effect="dark">已下发</el-tag>
                <el-tag type="success" v-else effect="dark">已完成</el-tag>
              </template>

            </VTable>
          </div>

        </el-col>
      </el-row>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit @submit="loadChildData" ref="EDIT"></Edit>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, computed, watch, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $get, $post } from "@/utils/request";
import { getTheme } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import Edit from "./component/Edit.vue";

/* ✨1.特殊属性 */
// 筛选
const fieldConf = [{
  prop: "state",
  label: "订单状态",
  slot: "status_slot"
}, {
  prop: "jobnumber",
  label: "工号"
}, {
  prop: "partdrawingno",
  label: "部件图号"
}, {
  prop: "month",
  label: "计划时间",
  slot: "month_slot",
  span: 6,
},]
// 表单值
let formData = reactive({
  jobnumber: '',//工号
  partdrawingno: '',//部件图号
  plantime: "",//计划日期
  month: [null, null],//日期
  status: '',//状态
})

//DOM
const treeRef = ref();
const EDIT = ref();

// 表格字段配置
const Columns = [
  {
    label: "工号",
    prop: "jobnumber",
  }, {
    label: "部件图号",
    prop: "partdrawingno",
  }, {
    label: "工艺临改状态",
    prop: "A",
    format: () => "否"
  }, {
    label: "设计临改状态",
    prop: "A",
    format: () => "否"
  }, {
    label: "工序编码",
    prop: "A",
    format: () => "S214011110"
  }, {
    label: "工序名称",
    prop: "A",
    format: () => "手工焊接长"
  }, {
    label: "计划时间",
    prop: "plantime",
  }, {
    label: "产品物料名称",
    prop: "partdrawingname",
  }, {
    label: "计划任务量",
    prop: "planqty",
  }, {
    label: "已派工任务量",
    prop: "hasdispqty",
  }, {
    label: "已完工任务量",
    prop: "completeqty",
  },
]
const childColumns = [
  {
    label: "工号",
    prop: "jobnumber",
  }, {
    label: "部件图号",
    prop: "partdrawingno",
  }, {
    label: "零件图号",
    prop: "compdrawingno",
  }, {
    label: "元件图号",
    prop: "tubecoilno",
  }, {
    label: "设计数量",
    prop: "requirement",
  }, {
    label: "已派工整圈数量",
    prop: "mommachineweldingoutput",
  }, {
    label: "完工数量",
    prop: "completeqty",
  },
]
// 按钮禁用
const planBtnAble = computed(() => {
  return childSelections.value.length !== 1;
})
// 日期树配置
const treeProps = {
  children: 'children',
  label: 'plantime',
  isLeaf: 'leaf',
  class: "out-border",
}
// 日期树选项
let treeData = ref([]);
// 日期树过滤
const filterText = ref('');

/* ✨2.表格 */

//表格
let tableData = ref([])
let tableChildData = ref<any[]>([]);//子表
// 表格选择
let selections = ref({ id: '', currentPage: 1, pageSize: 20, partdrawingno: "", compdrawingno: "", momworkshopld: "" });
let childSelections = ref<any[]>([]);

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})
const ChildPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})
// 子表树

const ChildTreeData = ref<Record<string, any[]>>({}); //缓存

// 加载子表树
const ChildTreeCof = {
  slot: "tree_slot",
  click: function (row: any, expandedRows: any[]) {
    const pfid: string = row.pfid;
    const flag = expandedRows.some((item: any) => pfid === item.pfid);
    if (flag) {
      $post("/api/dgmompt/dgmomgl/v1.0/MachineWelding/getMachineWeldingSpellingData", { mommachineweldtype: 1, pfid }).then((res) => {
        ChildTreeData.value[pfid] = res.data;
      })
    }
  }
}

/* ✨3.事件函数 */

//主表加载数据
async function loadData() {
  let query = {
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
    jobnumber: formData.jobnumber,
    orderstatus: formData.status,
    partdrawingno: formData.partdrawingno,
    plantime: formData.plantime,
    mommachineweldtype: 1,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/MachineWelding/getMachineWeldingHomePageData', query)
  tableData.value = res.data;
  isPagination.value.total = res.total;
  tableChildData.value = [];
  selections.value.id = '';
}
// 主表行点击
function selectChange(row: any) {
  if (row.id !== selections.value.id) {
    Object.assign(selections.value, row);
    ChildPagination.value.pageNumber = 1;
    loadChildData();
    ChildTreeData.value = {};
  }
}

//加载子表
async function loadChildData() {
  if (selections.value.id === "") { return };
  let query = {
    id: selections.value.id,
    currentPage: ChildPagination.value.pageNumber,
    pageSize: ChildPagination.value.pageSize,
    compdrawingno: selections.value.compdrawingno,
    mommachineweldtype: 1,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/MachineWelding/getMachineWeldingHomeDetailData', query)
  tableChildData.value = res.data;
  tableChildData.value.forEach((item: any) => {
    item.children = [];
    item.hasChildren = true;
  });
  ChildPagination.value.total = res.total;
}

// 树点击
const handleNodeClick = async (data: any) => {
  formData.plantime = data.plantime;
  loadData();
  return;
}
// 树节点过滤
const filterNode = (value: string, data: any) => {
  if (!value) return true
  return data.plantime.includes(value)
}

/* ✨4.功能按钮函数 */

// 保存
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 打开编辑
function openEdit() {
  if (childSelections.value.length === 1) {
    const row = {
      pfid: childSelections.value[0].pfid,
      lid: childSelections.value[0].lid,
      tubecoilno: childSelections.value[0].tubecoilno,
      pid: selections.value.id,
      momworkshopld: selections.value.momworkshopld,
    };
    EDIT.value.init(row);
  }
}

// 子表多选
function selectChildChange(arr: any) {
  childSelections.value = arr;
}

/* ✨5.默认执行函数 */
watch(filterText, (val) => {
  treeRef.value!.filter(val)
})

onMounted(async () => {
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/MachineWelding/getMachineWeldingStartTimesData', {});
  treeData.value = res.data;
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

.filter-tree {
  height: 100%;
  overflow-y: auto;
  padding: 10px 12px 10px 14px;
  border-right: 1px solid #dcdfe6;
  border-radius: 10px;
}

.tree-leaf {
  border: 1px solid #dcdfe6;
}

.search-btn:hover {
  cursor: pointer;
}

.col-table-item {
  height: 50%
}
</style>
