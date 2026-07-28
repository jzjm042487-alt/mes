<template>
  <!-- 头部搜索 -->
  <nav class="header-search">
    <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
      <template #time_range>
        <el-date-picker v-model="formData.times" type="daterange" unlink-panels range-separator="到"
          start-placeholder="开始日期" end-placeholder="结束日期" :shortcuts="shortcuts" />
      </template>
      <template #status_slot>
        <el-select v-model="formData.momstatus" placeholder="状态" class="default-input">
          <el-option label="全部" value=""></el-option>
          <el-option label="待审核" value="0"></el-option>
          <el-option label="通过" value="1"></el-option>
          <el-option label="已驳货" value="2"></el-option>
        </el-select>
      </template>

    </VForm>
  </nav>
  <!-- 表格 -->
  <main class="main-table fx-col fx-fill">
    <!-- 表头功能栏 -->
    <div class="table-header fx-b-c">
      <div class="fx" style="align-items: baseline;">
        <span class="f-title-icon f-text-orna-manage">
          <i class="f-icon f-icon-page-title-administer"></i>
        </span>
        <h4>单据明细</h4>
      </div>
      <div class="fx fx-group">
        <el-button type="primary" @click.stop="Approved" size="small" :disabled="editAble">审核通过</el-button>
      </div>
    </div>

    <!-- 表格主体 -->
    <VTable :columns="(Columns as any)" :table-data="tableData" :small="true" :isPagination="isPagination"
      @handlePageSize="loadData" @handlePageNumber="loadData" @selection-change="selectChange" :is-type="'default'">
      <!-- 使用下划线间隔命名slot方便搜索 -->
      <template #status_slot="{ row }">
        <el-tag type="info" v-if="row.momstatus == 0" effect="dark">待审核</el-tag>
        <el-tag type="success" v-else-if="row.momstatus == 1" effect="dark">审核通过</el-tag>
        <el-tag type="danger" v-else-if="row.momstatus == 2" effect="dark">已驳货</el-tag>
      </template>
      <template #date_slot="{ row }">
        {{ row.momdocumenttime == null ? '' : row.momdocumenttime.substring(0, 10) }}
      </template>
    </VTable>
    <OutHouse ref="OUTHOUSE" @refresh="loadData" />
  </main>
</template>

<script lang="ts" setup>
import { reactive, ref, computed } from 'vue';
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import OutHouse from "../component/OutHouse.vue";
import { parseTime, shortcuts } from "@/utils/tool";
import { $post } from '@/utils/request';
import { ElNotification } from 'element-plus';
import { v4 as uuidv4 } from 'uuid';


/* ✨ 常量 */
const OUTHOUSE = ref();
// 筛选表单字段
const fieldConf = [{
  prop: "momnumber",
  label: "单据编号"
}, {
  prop: "momweldingmaterialgrade",
  label: "牌号"
}, {
  prop: "momspecifications",
  label: "规格"
}, {
  prop: "mominspectioncode",
  label: "检验编码"
}, {
  prop: "momwarehousename",
  label: "仓库"
}, {
  prop: "momauthor",
  label: "提交人"
}, {
  prop: "momdocumentstatus",
  label: "单据状态",
  slot: "status_slot"
}, {
  prop: "times",
  label: "单据时间",
  slot: "time_range",
  span: 6,
},]
// 表格字段配置
const Columns = [
  {
    label: "单据编号",
    prop: "momnumber",
    width: 200,
    sort: true,
  },
  {
    label: "单据时间",
    prop: "momdocumenttime",
    slot: "date_slot",
  },
  {
    label: "仓库",
    prop: "momwarehousename",
  },
  {
    label: "单据状态",
    prop: "momdocumentstatus",
    slot: "status_slot",
  },
  {
    label: "物料名称",
    prop: "mommaterialname",
  }, {
    label: "焊材牌号",
    prop: "momweldingmaterialgrade",
  },
  {
    label: "规格",
    prop: "momspecifications",
  }, {
    label: "检验编码",
    prop: "mominspectioncode",
  },
  {
    label: "有效期",
    prop: "momperiodvalidity",
    format: (...data: any[]) => { if (typeof data[2] === 'string') { return data[2].substring(0, 10) } }
  },
  {
    label: "烘焙次数",
    prop: "mombakingcount",
  },
  {
    label: "数量",
    prop: "mombfqty",
  },
  {
    label: "提交人",
    prop: "momauthor",
  },
  {
    label: "提交时间",
    prop: "momsubmissiontime",
  },
  {
    label: "审核人",
    prop: "momreviewer",
  },
  {
    label: "审核时间",
    prop: "momreviewertime",
  },
  {
    label: "备注",
    prop: "momremark",
  },
]
// 按钮禁用
let editAble = computed(() => {
  let flag = selections.value.length === 0 || selections.value.some((item) => item.momstatus != 0)
  return flag
})
/* ✨ 变量 */
// 表单值
let formData = reactive({
  momnumber: "", //单据编号
  momweldingmaterialgrade: "", //焊材牌号
  momspecifications: "", //规格
  mominspectioncode: "", //检验编码
  momwarehousename: "", //出入库仓库
  momauthor: "", //申请人
  momreviewer: "", //审核人
  momstatus: "", //单据状态
  times: ["", ""]
})
//表格
let tableData = ref<any[]>([]);
// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})
// 复选框
let selections = ref<any[]>([]);
let keyObj: { [id: string]: any[] } = {}; // 按id分组

/* ✨ 函数 */
// 筛选
function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}
// 初始化
async function initData() {
  loadData();
}

// 加载数据
async function loadData() {
  keyObj = {};
  // 查询
  let query: any = {
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
    times:
      formData.times === null
        ? ["", ""]
        : [parseTime(formData.times[0]), parseTime(formData.times[1])], //单据时间
  };
  Object.assign(query, formData);

  let res = await $post('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/queryBFData', query)
  tableData.value = res.data;
  tableData.value.forEach((item: any) => {
    item.uuid = uuidv4();
    keyObj[item.id] = keyObj[item.id] || [];
    keyObj[item.id].push(item);
  });

  isPagination.value.total = res.total || 0;
}

// 审核
function Approved(row: any) {
  // 根据id去重
  const arr = [...new Set(selections.value)];
  const ids = arr.map((item: any) => item.id);
  $post('/api/dgmompt/dgmomgl/v1.0/inOrOutBound/approvalBFData/' + ids, {}).then((res: any) => {
    if (res.status == 200) {
      ElNotification.success({ title: "提示", message: "审核成功" });
      loadData();
    } else {
      ElNotification.error({ title: "错误", message: res.info });
    }
  })
}

/* ✨ 默认执行函数 */
// 复选框变化
function selectChange(data: any, cb: Function) {
  selections.value = data;

}

defineExpose({
  initData,
})

</script>