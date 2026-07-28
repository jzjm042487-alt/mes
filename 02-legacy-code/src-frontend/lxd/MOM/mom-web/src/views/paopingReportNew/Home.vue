<template>
  <div class="web-body-bg fx-col" style="height: 100%;min-width: 1024px;">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="FormData" :field-conf="fieldConf" @submit="submitForm" :line="true">
        <template #job_slot>
          <el-input v-model="FormData.momJobNumber" placeholder="工号">
            <template #suffix><el-icon class="show-more-icon" @click="FilterPart">
                <More />
              </el-icon></template>
          </el-input>
        </template>
        <template #part_slot>
          <el-input v-model="FormData.momPartsDrawingNumber" placeholder="部件图号">
            <template #suffix><el-icon class="show-more-icon" @click="FilterPart">
                <More />
              </el-icon></template>
          </el-input>
        </template>
        <template #workcenter_slot>
          <el-input v-model="FormData.workcenter" placeholder="区域" :disabled="true">
          </el-input>
        </template>
        <template #status_slot>
          <el-select v-model="FormData.taskStatus" placeholder="任务状态" clearable>
            <el-option label="未开工" value="0"></el-option>
            <el-option label="已开工" value="1"></el-option>
            <el-option label="已完工" value="2"></el-option>
          </el-select>
        </template>
      </VForm>
    </nav>
    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">

      <div class="col-table-item fx-col" style="height: 70%;padding-bottom: 6px;" v-drag="'bottom'">
        <div class="table-header fx-b-c child-table">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
            <h4>管屏信息</h4>
            <i style="color: #999;font-size: 12px;margin-left: 20px;">报工提示：若管屏编号、长度、小拼形式等与计划不一致，请先核对后再调整报工数量。</i>
          </div>
          <div class="fx fx-group">
            <div class="user-list">
              <el-tag v-for="user in userData">{{ user.name }}</el-tag>
            </div>
            <el-button type="primary" @click="addUser" size="small" style="color: #fff;"
              :color="__primary">配置协作人员</el-button>
          </div>
        </div>
        <el-row style="height: 90%;overflow-y: hidden;">
          <!-- 右 -->
          <el-col :span="24" class="fx" style="height: 100%;overflow-y: auto;">
            <VTable :columns="(ColumnsR as any)" :table-data="rTableData" :small="true"
               style="width: 100%;" :isPagination="isPagination" @handle-page-number="loadData">
              <!-- 使用下划线间隔命名slot方便搜索 -->
              <template #qty_slot="{ row }">
                <el-input-number v-model="row.reportQty" :min="0" :max="row.maxQty" label="报工数量"
                size="small" @change="(val: any) => handleCompQtyChange(row, val)" style="width: 85px;"></el-input-number>
              </template>
            </VTable>
          </el-col>
        </el-row>
      </div> 

      <div class="fx-col fx-fill" style="height: 30%;">
        <!-- 子表 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>报工记录</h4>
          </div>
          <div class="fx fx-group main-btm">
            <div class="btn" style="color: #409EFF;">
              报工池: {{ selectionData.length }} 条
            </div>
            <el-button type="danger" @click="clearSelection" size="small" :disabled="reportAble">清空</el-button>
            <el-button type="primary" @click="detailVisible = true" size="small" :disabled="reportAble">详情</el-button>
            <el-button type="primary" @click="reportData" size="small" style="color: #fff;" :color="__primary"
              :disabled="reportAble">报工</el-button>
          </div>
        </div>

        <el-row style="height: 88%;overflow-y: hidden;" v-loading="logTableLoading">
          <VTable :columns="(ColumnsB as any)" :table-data="bTableData">
            <template #action="{ row }">
              <el-button type="primary" size="small" @click="backPlan(row)">撤回</el-button>
            </template>
          </VTable>
        </el-row>
      </div>

    </main>

    <!-- 弹窗等 -->
    <footer>
      <UserSelect @submit="checkUser" ref="ADDUSER" :cache="true"></UserSelect>
      <PartFilter ref="PARTFILTER" @select="handlePartSelect"></PartFilter>
      <!-- 报工池详情弹窗 -->
      <el-dialog v-model="detailVisible" title="报工池详情" width="600px" :append-to-body="true">
        <el-table :data="selectionData" border size="small" max-height="400">
          <el-table-column prop="momComponentDrawingNo" label="管屏图号"></el-table-column>
          <el-table-column prop="qty" label="屏数" align="center"></el-table-column>
          <el-table-column prop="reportQty" label="报工数量" align="center"></el-table-column>
        </el-table>
        <template #footer>
          <el-button @click="detailVisible = false">关闭</el-button>
        </template>
      </el-dialog>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, computed } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { Theme } from "@/utils/tool";
const { __primary } = Theme;//主题默认色
import UserSelect from "@/components/select/TeamUserSelect.vue";
import PartFilter from "./component/PartFilter.vue";
import { ElNotification } from "element-plus";

/* 1.特殊属性 */
// 筛选表单字段
const fieldConf = [{
  prop: "momJobNumber",
  label: "工号",
  slot: "job_slot"
}, {
  prop: "momPartsDrawingNumber",
  label: "部件图号",
  slot: "part_slot"
}, {
  prop: "momComponentDrawingNo",
  label: "管屏图号"
}, {
  prop: "sectionDistance",
  label: "节距"
}, {
  prop: "tubeLength",
  label: "长度"
}, {
  prop: "smallScreenForm",
  label: "小屏形式"
}, {
  prop: "taskStatus",
  label: "任务状态",
  slot: "status_slot",
},]


// 表格字段配置(右)
const ColumnsR = [{
  label: "管屏图号",
  prop: "momComponentDrawingNo",
}, {
  label: "任务状态",
  prop: "taskStatus",
  slot: true,
  width: 90,
  type: "status",
  status: [
    {
      value: 0,
      text: "未开工",
      type: "info",
    },
    {
      value: 1,
      text: "已开工",
      type: "",
    },
    {
      value: 2,
      text: "已完工",
      type: "success",
    }
  ]
}, {
  label: "材质",
  prop: "momMaterial",
}, {
  label: "规格",
  prop: "momSpecification",
}, {
  label: "长度",
  prop: "tubeLength",
  width: 80,
}, {
  label: "节距",
  prop: "sectionDistance",
}, {
  label: "斜率",
  prop: "momSlope",
  width: 120,
}, {
  label: "错边长",
  prop: "offsetLength",
}, {
  label: "基准端",
  prop: "momDatumTerminal",
}, {
  label: "气割",
  prop: "momGasCuttingForm",
},{
  label: "左边距",
  prop: "momWeldingPosition1",
},{
  label: "左焊长",
  prop: "leftWeldLength",
},{
  label: "不焊长",
  prop: "nonWeldLength",
},{
  label: "右焊长",
  prop: "rightWeldLength",
},{
  label: "右边距",
  prop: "momWeldingPosition2",
},{
  label: "焊长",
  prop: "weldLength",
},{
  label: "是否接长",
  prop: "momForm",
},{
  label: "根数",
  prop: "tubeNum",
},{
  label: "小屏形式",
  prop: "smallScreenType",
},{
  label: "屏数",
  prop: "qty",
  fixed: "right",
  width: 90,
},{
  label: "完成数",
  prop: "compQty",
  fixed: "right",
  width: 90,
},{
  label: "报工数量",
  prop: "reportQty",
  fixed: "right",
  slot: "qty_slot",
},

]
// 表格字段配置
const ColumnsB = [
  {
    label: "小屏形式",
    prop: "spellings",
  },
  {
    label: "管屏图号",
    prop: "momComponentDrawingNo",
  },
  {
    label: "长度",
    prop: "tubeLength",
  },
  {
    label: "报工人",
    prop: "reportworker",
  }, {
    label: "班组",
    prop: "reportteam",
  }, {
    label: "报工时间",
    prop: "reporttime",
    width: 100,
  }, {
    label: "报工数量",
    prop: "compqty",
    width: 100,
  }, {
    label: "操作",
    prop: "-",
    slot: 'action',
    fixed: "right",
    width: 'auto'
  },
]

/* 2.变量声明 */

// 选中缓存
let selectionData = ref<any[]>([]);
const reportAble = computed(() => {
  return selectionData.value.length === 0;
})
// 详情弹窗
const detailVisible = ref(false);
// 表单值
let FormData = reactive({
  id: "", // 主表id
  momJobNumber: "", // 工号
  momPartsDrawingNumber: "", // 部件号
  momComponentDrawingNo: "", // 管屏图号
  sectionDistance: "", // 节距
  tubeLength: '',//长度
  smallScreenForm: '',// 小屏形式
  taskStatus: "",// 状态
  workcenter: "", // 区域
})

let logTableLoading = ref(false);//报工记录表格加载状态
let rTableData = ref<any[]>([])//右子表格
let bTableData = ref([])//下子表格
// 人员列表
const ADDUSER = ref();
// 部件筛选弹窗
const PARTFILTER = ref();
// 人员列表
const userData = ref<any[]>([]);

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})

function FilterPart() {
  PARTFILTER.value.open();
}

/* 3.事件函数 */

// 报工数量变化处理
function handleCompQtyChange(row: any, val: number) {
  // 如果数量大于 屏数-完成数 ，则将数量设置为 屏数-完成数
  if (val > row.qty - row.compQty) {
    row.reportQty = row.qty - row.compQty;
  } else {
    row.reportQty = val;
  }
  if (val > 0) {
    // 如果数量大于0，加入选中缓存（如果不存在）
    const exists = selectionData.value.find(item => item.id === row.id);
    if (!exists) {
      selectionData.value.push(row);
    }
  } else {
    // 如果数量等于0，从选中缓存中移除
    selectionData.value = selectionData.value.filter(item => item.id !== row.id);
  }
}

// 部件选择回调
function handlePartSelect(data: any) {
  // 回显到 FormDataL
  FormData.momJobNumber = data.momjobnumber;
  FormData.momPartsDrawingNumber = data.mompartsdrawingnumber;
  FormData.id = data._fullRow.id;
  // 加载右侧数据
  loadData();
  loadDataLog();
}


// 加载明细表数据
async function loadData() {
  if (!FormData.momPartsDrawingNumber && !FormData.momJobNumber) {
    ElNotification.warning("未选择工号或部件")
  } else {
    bTableData.value = [];
    rTableData.value = [];
    let res = await $post(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingPaoNew/getDetailDataByDto`, {
      ...FormData,
      pageSize: isPagination.value.pageSize,
      currentPage: isPagination.value.pageNumber
    })
    rTableData.value = res.data;
    rTableData.value.forEach(item => {
      item.reportQty = 0;
      item.maxQty = item.qty - item.compQty;
    })
    bTableData.value = [];
    isPagination.value.total = res.total;
  }
}
// 加载报工记录数据
async function loadDataLog() {
  logTableLoading.value = true;
  let res = await $post(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingPaoNew/reportingRecords`, {
    id: FormData.id
  })
  logTableLoading.value = false;
  bTableData.value = res.data;
}
/* 4.功能按钮函数 */
// 撤回计划
function backPlan(row: any) {
  $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/Quash", row).then((res) => {
    ElNotification.success("撤回成功");
    Promise.all([
      loadData(),
      loadDataLog()
    ]);
  })
}

// 手动查询（先调用/api/dgmompt/dgmomgl/v1.0/automaticWeldingPaoNew/getDataByDto查到工号部件号，取返回结果的第一条工号部件号以及id，然后调用/api/dgmompt/dgmomgl/v1.0/automaticWeldingPaoNew/getDetailDataByDto查询管屏信息）
async function submitForm() {
  let res = await $post(`/api/dgmompt/dgmomgl/v1.0/automaticWeldingPaoNew/getDataByDto`, {
    pageSize: 10,
    currentPage: 1,
    momJobNumber: FormData.momJobNumber,
    momPartsDrawingNumber: FormData.momPartsDrawingNumber,
  })
  if (res.data.length > 0) {
    FormData.id = res.data[0].id;
  }
  isPagination.value.pageNumber = 1;
  loadData();
  loadDataLog();
}

// 报工
function reportData() {
  if (userData.value.length === 0) {
    ElNotification.warning("请先配置协助人员!");
    addUser();
    return;
  }

  if (selectionData.value.length === 0) {
    return ElNotification.warning("请选择报工数据");
  }

  const userIds = userData.value.map((item: any) => item.id);

  // 逐条请求报工接口
  selectionData.value.forEach((item: any) => {
    const query = {
      smallScreenTypes: [{
        id: item.id,
        tubenum: item.tubeNum,
        compqty: item.compQty,
        qty: item.reportQty
      }],
      userIds,
      detail: {
        slope: item.momSlope,
      },
      workInProgresses: []
    };
    $post("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao/saveData", query);
  });

  ElNotification.success("报工成功");
  loadData();
  clearSelection();
  loadDataLog();
}

// 主表清空选中
function clearSelection() {
  // 把报工数值为零
  selectionData.value.forEach((item: any) => {
    item.reportQty = 0;
  });
  selectionData.value = [];
}
// 选择人员
function checkUser(data: any[]) {
  userData.value = data;
}
// 添加人员
function addUser() {
  ADDUSER.value.open();
}
/* 5.默认执行函数 */

</script>

<style scoped>
.header-search {
  box-shadow: var(--el-box-shadow-light);
}

.child-table {
  border-top: 1px var(--el-border-color) var(--el-border-style);
  padding-top: 10px;
  padding-bottom: 10px;
}

.not-margin {
  margin-bottom: 0;
  width: 200px;
  margin-right: 20px;
}

@media only screen and (max-width:1024px) {
  .not-margin {
    width: 160px;
  }
}

.user-list {
  display: flex;
  flex-wrap: wrap;
  margin-right: 10px;
  gap: 5px;

  .el-tag {
    margin-bottom: 5px;
  }
}

.show-more-icon {
  cursor: pointer;
  font-size: 16px;
  color: #999;
  transition: all 0.3s ease;

  &:hover {
    color: #666;
  }
}

.plantimes {
  width: 280px;
}

.main-btm {
  border-left: 1px solid var(--el-border-color);
  border-bottom: 1px solid var(--el-border-color);
  padding-bottom: 5px;
}
</style>
