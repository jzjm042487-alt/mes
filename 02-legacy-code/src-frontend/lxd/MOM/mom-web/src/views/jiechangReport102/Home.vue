<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <!-- 日期选择 -->
        <template #time_range>
          <el-date-picker v-model="formData.TimeRanges" type="daterange" unlink-panels range-separator="到"
            start-placeholder="开始日期" end-placeholder="结束日期" :shortcuts="shortcuts" />
        </template>
        <!-- 班组 -->
        <template #groups_slot>
          <el-select v-model="formData.groups" placeholder="班组选择" clearable>
            <el-option v-for="item in groupsOpt" :label="item.momteamname" :value="item.momteamname"></el-option>
          </el-select>
        </template>
        <!-- 班组 -->
        <template #productionline_slot>
          <el-select v-model="formData.productionline" placeholder="工位选择" clearable>
            <el-option v-for="item in productionlineOpt" :label="item.momlinename"
              :value="item.momlinename"></el-option>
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
          <h4>接长计划</h4>
        </div>
        <div class="fx fx-group">
          <el-button style="color: #fff;" :color="__primary" @click="openPlan(0)" size="small">排 产</el-button>
          <!-- <el-button style="color: #fff;" :color="__primary" @click="openPlan(1)" size="small">整圈排产</el-button> -->
          <el-button style="color: #fff;" :color="__primary" @click="openEdit" size="small" :disabled="btnAble"
            v-if="false">编 辑</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable isType="radio" :columns="(Columns as any)" :table-data="tableData" :small="true"
        :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData"
        @selection-change="selectChange">
        <!-- 检验 -->
        <template #check_slot="{ row }">
          <el-switch v-model="row.momflawdetectionverification" active-text="是" inactive-text="否" active-value="0"
            inactive-value="1" inline-prompt @change="(val: any) => { checkStatus(row, val) }"></el-switch>
        </template>
        <!-- 状态 -->
        <template #status_slot="{ row }">
          <el-tag type="" v-if="row.status == 1" effect="dark">生产中</el-tag>
          <el-tag type="success" v-else-if="row.status == 2" effect="dark">已完成</el-tag>
          <el-tag type="info" v-else effect="dark">未开始</el-tag>
        </template>
        <!-- 操作 -->
        <template #action_slot="{ row }">
          <el-button @click="backPlan(row)" type="primary" size="small" :disabled="backAble(row)">撤
            回</el-button>
        </template>
      </VTable>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit @submit="submitEdit" ref="EDIT"></Edit>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, computed, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $get, $post } from "@/utils/request";
import { getTheme, parseTime } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import Edit from "./component/Edit.vue";
import { ElNotification } from "element-plus";

/* 1.特殊属性 */
// 筛选表单字段
const fieldConf = [
  {
    prop: "groups",
    label: "班组",
    slot: "groups_slot"
  }, {
    prop: "productionline",
    label: "工位",
    slot: "productionline_slot"
  }, {
    prop: "jobnumber",
    label: "工号"
  }, {
    prop: "partsdrawingnumber",
    label: "部件图号"
  }, {
    prop: "componentdrawingno",
    label: "零件图号"
  }, {
    prop: "username",
    label: "创建人"
  }, {
    prop: "TimeRanges",
    slot: 'time_range',
    label: "计划日期",
    span: 6,
  },]
// 表格字段配置
const Columns = [{
  label: "状态",
  prop: "status",
  sort: true,
  slot: 'status_slot',
  width: 100,
}, {
  label: "报工探伤校验",
  prop: "momflawdetectionverification",
  slot: "check_slot"
}, {
  label: "项目名称",
  prop: "projectname",
}, {
  label: "工号",
  prop: "jobnumber",
}, {
  label: "部件图号",
  prop: "partdrawingnumber",
}, {
  label: "部件名称",
  prop: "partname",
}, {
  label: "零件图号",
  prop: "componentdrawingno",
}, {
  label: "拼法",
  prop: "spelling",
  width: 260
}, {
  label: "连续管段",
  prop: "nos",
}, {
  label: "计划数量",
  prop: "planquantity",
  width: 100,
}, {
  label: "完成数量",
  prop: "completequantity",
  width: 100,
}, {
  label: "待完成数量",
  prop: "uncompletequantity",
  width: 100,
},
{
  label: "模式",
  prop: "modes",
  sort: true,
  format: (row: any, col: any, val: any) => {
    if (val == '1') { return '整圈排产' }
    else if (val == '0') { return '拼法排产' }
    else { return '——' }
  }
}, {
  label: "计划日期",
  prop: "plandate",
  format: (...data: any) => {
    const val: string = data[2];
    return val.substring(0, 10);
  },
}, {
  label: "工位",
  prop: "productionline",
  sort: true,
}, {
  label: "计划班组",
  prop: "groups",
}, {
  label: "创建人",
  prop: "username",
}, {
  label: "操作",
  prop: "groups",
  slot: "action_slot",
  fixed: "right",
  width: 100,
},
]
// 时间快捷选项
const shortcuts = [
  {
    text: '最近一周',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 7)
      return [start, end]
    },
  },
  {
    text: '最近一月',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
      return [start, end]
    },
  },
  {
    text: '最近三周',
    value: () => {
      const end = new Date()
      const start = new Date()
      start.setTime(start.getTime() - 3600 * 1000 * 24 * 90)
      return [start, end]
    },
  },
]
const EDIT = ref();
// 按钮禁用
let btnAble = computed(() => {
  return selection.value.length !== 1
})
const backAble = function (row: any) {
  return row.status == 2 
}
/* 2.变量声明 */

// 表单值
let formData = reactive({
  groups: '',//班组
  productionline: '',//设备/工位
  jobnumber: '',//工号
  partsdrawingnumber: '',//部件图号
  componentdrawingno: '',//零件图号
  TimeRanges: [null, null],//开始-结束日期
})
// 班组
let groupsOpt = ref<any[]>([]);
// 工位
let productionlineOpt = ref<any[]>([]);

//设备
let tableData = ref([]);//表格
let selection = ref<any[]>([]);
// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})

/* 3.事件函数 */

//加载数据
async function loadData() {
  let query: any = {};
  Object.assign(query, formData);
  if (formData.TimeRanges === null) {
    formData.TimeRanges = [null, null]
  }
  query.momplanstarttime = parseTime(formData.TimeRanges[0]);
  query.momplanendtime = parseTime(formData.TimeRanges[1]);
  query.currentPage = isPagination.value.pageNumber;
  query.pageSize = isPagination.value.pageSize;

  let res = await $post('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/selectExtensionData102', query)
  tableData.value = res.data;
  isPagination.value.total = res.countPage || 0;
}
// 查班组
function getTeamData() {
  $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/teamData102', {}, false).then((res) => {
    if (res.status == 200 && res.data) {
      groupsOpt.value = res.data;
    } else {
      ElNotification.error('班组查询出错，返回' + res.data)
    }
  })
}

// 查工位
function getLineData() {
  $get('/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/line102', {}, false).then((res) => {
    if (res.status == 200 && res.data) {
      productionlineOpt.value = res.data;
    } else {
      ElNotification.error('工位查询出错，返回' + res.data)
    }
  })
}

/* 4.功能按钮函数 */

async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}
// 修改校验状态
function checkStatus(row: any, status: string) {
  if (!row.jid) {
    return;
  }
  $get(`/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/check/${row.jid}/${status}`,).then((res) => {
    if (res.status == 200) {
      ElNotification.success("修改成功");
    } else {
      ElNotification.error("修改失败" + res.info)
    }
  })

}
// 撤回任务
function backPlan(row: any) {
  const URL = row.status === "1" ? "/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/withdrawProducing102/" : "/api/dgmompt/dgmomgl/v1.0/ExtensionPlan/withdraw/"
  $get(URL + row.jid,).then((res) => {
    if (res.status == 200) {
      ElNotification.success("撤回成功")
      loadData();
    } else {
      ElNotification.error("撤回失败。" + res.info)
    }
  })

}

// 选择结果
function selectChange(arr: Array<any>) {
  selection.value = arr;
}
// 打开新增计划
function openPlan(type: number) {
  EDIT.value.init(type);
}
// 打开编辑
function openEdit() {
  if (selection.value[0].status != '0') {
    ElNotification({
      title: '提示',
      message: '只能对未开始的计划进行编辑',
      type: 'warning',
    })
    return;
  }
  EDIT.value.init(2, selection.value[0]);
}
// 保存
function submitEdit() {
  loadData();
}

/* 5.默认执行函数 */

onMounted(() => {
  loadData();
  getTeamData();
  getLineData();
})
</script>

<style scoped>
.header-search {
  box-shadow: var(--el-box-shadow-light);
}
</style>
