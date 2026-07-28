<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #time_range>
          <el-date-picker v-model="formData.datatime" type="daterange" unlink-panels range-separator="到"
            start-placeholder="开始日期" end-placeholder="结束日期" :shortcuts="shortcuts" />
        </template>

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
            <h4>计划列表</h4>
          </div>
          <div class="fx fx-group">
          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData" :row-click="selectChange" :small="true"
          :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData">
          <!-- 使用下划线间隔命名slot方便搜索 -->
        </VTable>
      </div>

      <div class="col-table-item fx-col fx-fill">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <h4>工序明细</h4>
            <h4>计划列表（已选中{{ childrenSelections.length }}条）<el-button link type="primary"
                @click="clearSelection">清空</el-button>
            </h4>
          </div>
          <div class="fx-c-c fx-group">
            <label class="group-form-label">零件图号：</label>
            <el-input v-model="formData.momCompDrawNo" placeholder="零件图号"></el-input>
            <label class="group-form-label">零件名称：</label>
            <el-input v-model="formData.momCompName" placeholder="零件名称"></el-input>
            <el-button style="color: #fff;" :color="__primary" @click="loadChildData" class="item">筛选</el-button>
            <el-button style="color: #fff;" :color="__primary" @click="openEdit" class="item">计划编制</el-button>
            <el-button style="color: #fff;" :color="__primary" @click="Back" class="item">撤回</el-button>

          </div>
        </div>
        <VTable :columns="(childColumns as any)" :table-data="tableChildData" :small="true" is-type="default"
          :select-cache="true" @selection-change="selectChildChange" :is-pagination="ChildrenIsPagination"
          @handle-page-number="loadChildData" :tree="ChildTreeCof" ref="TABLE">
          <!-- 使用下划线间隔命名slot方便搜索 -->
          <template #tree_slot="{ row }">
            <div class="tree-table">
              <el-table :data="ChildTreeData[row.id]" size="small" header-row-class-name="header-row" border fit
                row-key="recordSerialNo" :tree-props="{ children: 'children', hasChildren: 'hasChildren' }" default-expand-all>
                <el-table-column :index="1" label="零件排序号" prop="recordSerialNo" align="center" />
                <el-table-column label="零件序号" prop="serialNo" align="center"></el-table-column>
                <el-table-column label="零件图号" prop="compDrawNo" align="center"></el-table-column>
                <el-table-column label="零件名称" prop="compName" align="center"></el-table-column>
                <el-table-column label="数量" prop="quantity" align="center"></el-table-column>
                <el-table-column label="备料计划数" prop="blPlanQty" align="center"></el-table-column>
                <el-table-column label="备料报工数" prop="blReportQty" align="center"></el-table-column>
                <el-table-column label="机加计划数" prop="machiningPlanQty" align="center"></el-table-column>
                <el-table-column label="机加报工数" prop="machiningReportQty" align="center"></el-table-column>
                <el-table-column label="装配计划数" prop="assemblyPlanQty" align="center"></el-table-column>
                <el-table-column label="装配报工数" prop="assemblyReportQty" align="center"></el-table-column>
              </el-table>
            </div>
          </template>
          <template #act_slot="{ row }">
            <el-button type="primary" @click.stop="planDetail(row)" size="small">查看详情</el-button>
          </template>
        </VTable>
      </div>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit @submit="loadChildData" ref="EDIT"></Edit>
      <Detail ref="DETAIL"></Detail>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { deepClone, getTheme, parseTime, shortcuts } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import Edit from "./component/Edit.vue";
import Detail from "./component/Detail.vue";
import { ElMessage } from "element-plus";
import { v4 as uuidv4 } from 'uuid';

/* ✨1.特殊属性 */
const EDIT = ref();
const DETAIL = ref();
// 筛选表单字段
const fieldConf = [{
  prop: "momJobNumber",
  label: "工号"
}, {
  prop: "momPartDrawNo",
  label: "部件图号"
}, {
  prop: "datatime",
  label: "计划时间",
  slot: "time_range",
  span: 6,
},]

// 表单值
let formData = reactive({
  "momJobNumber": "", // 工号
  "momPartDrawNo": "", // 部件图号
  "momCompDrawNo": "", // 零件图号
  "momCompName": "", // 零件名称
  "processName": "", // 工序
  datatime: []
})
// 表格字段配置
const Columns = [
  {
    label: "工号",
    prop: "momJobNumber",
  }, {
    label: "项目名称",
    prop: "momProjectName",
  }, {
    label: "部件图号",
    prop: "momPartDrawNo",
  }, {
    label: "部件名称",
    prop: "momPartName",
  }, {
    label: "项目计划",
    prop: "momProjectPlan",
  },
]
const childColumns = [
  {
    label: "工号",
    prop: "momJobNumber",
  }, {
    label: "部件图号",
    prop: "momPartDrawNo",
  }, {
    label: "零件序号",
    prop: "momCompSerialNumber",
  }, {
    label: "零件图号",
    prop: "momCompDrawNo",
  }, {
    label: "零件名称",
    prop: "momCompName",
  }, {
    label: "设计数量",
    prop: "momDesignQty",
    width: 100,
  }, {
    label: "装配计划数量",
    prop: "momCompPlanQty",
    width: 100,
  },
  {
    label: "备料齐套数量",
    prop: "momBLQty",
  }, {
    label: "机加齐套数量",
    prop: "momJJQty",
  }, {
    label: "备料是否齐套",
    prop: "momBLStatus",
    slot: true,
    type: 'status',
    status: [
      {
        value: '1',
        text: '是',
        type: 'success',
      },
      {
        value: '0',
        text: '否',
        type: 'info',
      }
    ]
  }, {
    label: "机加是否齐套",
    prop: "momJJStatus",
    type: 'status',
    slot: true,
    status: [
      {
        value: '1',
        text: '是',
        type: 'success',
      },
      {
        value: '0',
        text: '否',
        type: 'info',
      }
    ]
  },
  {
    label: "操作",
    prop: "-",
    fixed: "right",
    slot: "act_slot",
  }
]


/* ✨2.变量声明 */


let tableData = ref([])//表格
let tableChildData = ref([]);//子表
// 表格选择
let selections = ref({ momBatchOrderId: "", id: "" });
const TABLE = ref<any>();

const childrenSelections = ref<any[]>([]);

// 子表展开数据缓存
const ChildTreeData = ref<Record<string, any[]>>({});
// 子表展开配置
const ChildTreeCof = {
  slot: "tree_slot",
  click: function (row: any, expandedRows: any[]) {
    const rowId: string = row.id;
    const flag = expandedRows.some((item: any) => rowId === item.id);
    if (flag) {
      $post("/api/dgmompt/dgmomgl/v1.0/thirdPartyMomApi/momCompCompletion", {
        jobNumber: row.momJobNumber,
        partDrawNo: row.momPartDrawNo,
        serialNo: row.momCompSerialNumber,
      }).then((res) => {
        ChildTreeData.value[rowId] = res.data || [];
      })
    }
  }
}

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})

// 子分页器
const ChildrenIsPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [10, 20, 50, 100],
  total: 0,
})


/* ✨3.事件函数 */

//加载数据
async function loadData() {
  let query = {
    momJobNumber: formData.momJobNumber,
    momPartDrawNo: formData.momPartDrawNo,
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
    startTime: formData.datatime[0] ? parseTime(formData.datatime[0]) : '',
    endTime: formData.datatime[1] ? parseTime(formData.datatime[1]) : '',
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/assemblyPlanService106/getAssemblyPlanPartData', query)
  tableData.value = res.data || [];
  isPagination.value.total = res.total || 0;
  tableChildData.value = [];
}

// 主表行点击
function selectChange(row: any) {
  selections.value = deepClone(row);
  loadChildData();
  TABLE.value.clearSelectCache();
  clearSelection();
}

// 任务详情
function planDetail(row: any) {
  DETAIL.value.init(row);
}
//加载子表
function loadChildData() {
  $post('/api/dgmompt/dgmomgl/v1.0/assemblyPlanService106/getAssemblyPlanData', {
    ...selections.value,
    momCompDrawNo: formData.momCompDrawNo,
    momCompName: formData.momCompName,
    currentPage: ChildrenIsPagination.value.pageNumber,
    pageSize: ChildrenIsPagination.value.pageSize,
  }).then((res) => {
    tableChildData.value = res.data || [];
    tableChildData.value.forEach((item: any) => {
      item._id = item.id;
      item.id = uuidv4();
      item.children = [];
      item.hasChildren = true;
    })
    ChildTreeData.value = {};
    ChildrenIsPagination.value.total = res.total || 0;
  });

}


/* ✨4.功能按钮函数 */

// 查询
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 打开编辑
function openEdit() {
  if (childrenSelections.value.length === 0) {
    ElMessage.warning("请先选择数据");
    return;
  }
  EDIT.value.init(childrenSelections.value);
}
// 撤回
function Back() {
  if (childrenSelections.value.length === 0) {
    ElMessage.warning("请先选择数据");
    return;
  }
  $post('/api/dgmompt/dgmomgl/v1.0/assemblyPlanService106/revokeAssemblyPlanDetailData', childrenSelections.value).then(() => {
    ElMessage.success("撤回成功");
    loadData();
    loadChildData();
    clearSelection();
  });
}
// 主表清空选中
function clearSelection() {
  TABLE.value.clearSelection();
  TABLE.value.clearSelectCache();
}
// 子表多选
function selectChildChange(arr: any[], cb: Function) {
  childrenSelections.value = arr;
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

.tree-table {
  padding: 10px;
  background-color: #f5f7fa;
}

.tree-box {
  border-right: 1px solid rgba(57, 66, 100, .08);
  padding: 20px 10px;
}

.col-table-item {
  height: 50%;
  position: relative;
}

.group-form-label {
  white-space: nowrap;
  margin-left: 4px;
}
</style>
