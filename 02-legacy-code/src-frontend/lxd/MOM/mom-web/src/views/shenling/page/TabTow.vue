<template>
  <!-- 头部搜索 -->
  <nav class="header-search">
    <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
      <template #time_range>
        <el-date-picker v-model="formData.datatime" type="daterange" unlink-panels range-separator="到"
          start-placeholder="开始日期" end-placeholder="结束日期" :shortcuts="shortcuts" />
      </template>
      <template #status_slot>
        <el-select v-model="formData.momdocumentstatus" placeholder="状态" class="default-input">
          <el-option label="全部" value="9"></el-option>
          <el-option label="已完成" value="1"></el-option>
          <el-option label="草稿" value="0"></el-option>
          <el-option label="已红冲" value="2"></el-option>
          <el-option label="待出库" value="3"></el-option>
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
        <h4>申领出库明细</h4>
        <i class="blue" style="margin-left: 12px;font-size: 16px;">出库总数：<b>{{ TOTAL }}</b></i>
      </div>
      <div class="fx fx-group">
        <el-button @click="ShowAdd" size="small" style="color: #fff;" :color="__primary">新增</el-button>
        <el-button @click="CopyRowInBound" size="small" :disabled="btnAble" style="color: #fff;"
          :color="__primary">复制</el-button>
        <el-button @click="EditRowInBound" size="small" :disabled="editAble" style="color: #fff;"
          :color="__primary">编辑</el-button>
        <el-button type="danger" @click="RemoveRow" size="small" :disabled="removeAble">删除</el-button>
        <el-button @click="OutRowInBound" size="small" :disabled="outAble" style="color: #fff;"
          :color="__primary">出库</el-button>
        <el-button @click="Exit" size="small" :disabled="exitAble" style="color: #fff;"
          :color="__primary">退库</el-button>
      </div>
    </div>

    <!-- 表格主体 -->
    <VTable :columns="(Columns as any)" :table-data="tableData" :small="true" :isPagination="isPagination"
      @handlePageSize="loadData" @handlePageNumber="loadData" @selection-change="selectChange" :is-type="'radio'">
      <!-- 使用下划线间隔命名slot方便搜索 -->
      <template #status_slot="{ row }">
        <el-tag type="" v-if="row.momdocumentstatus == 0" effect="dark">草稿</el-tag>
        <el-tag type="success" v-else-if="row.momdocumentstatus == 1" effect="dark">已完成</el-tag>
        <el-tag type="danger" v-else-if="row.momdocumentstatus == 2" effect="dark">已红冲</el-tag>
        <el-tag type="info" v-else-if="row.momdocumentstatus == 3" effect="dark">待出库</el-tag>
      </template>
      <template #action_slot="{ row }">
        <el-button type="primary" @click.stop="ShowHistoryHouse(row)" size="small">查看</el-button>
      </template>
      <template #date_slot="{ row }">
        {{ row.momdocumenttime == null ? '' : row.momdocumenttime.substring(0, 10) }}
      </template>
      <template #type_slot="{row}">
        {{  documentType[row.momdocumenttype] }}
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
import { getTheme, parseTime ,shortcuts } from "@/utils/tool";
import { $get, $post } from '@/utils/request';
import { ElMessageBox, ElNotification } from 'element-plus';
const { __primary } = getTheme();//主题默认色

/* ✨ 常量 */
const OUTHOUSE = ref();
// 筛选表单字段
const fieldConf = [{
  prop: "momnumber",
  label: "单据编号"
}, {
  prop: "mommaterialname",
  label: "物料名称"
}, {
  prop: "mommaterialcode",
  label: "物料编码"
}, {
  prop: "momweldingmaterialgrade",
  label: "焊材牌号"
}, {
  prop: "mominspectioncode",
  label: "检验编码"
},{
  prop: "momspecifications",
  label: "规格"
},  {
  prop: "momwarehouse",
  label: "出库仓库"
}, {
  prop: "momapplicant",
  label: "申请人"
}, {
  prop: "momassignmentgroup",
  label: "所属班组"
}, {
  prop: "momjobnumber",
  label: "工号",
}, {
  prop: "momcomponentdrawing",
  label: "部件图号"
}, {
  prop: "momdocumentstatus",
  label: "单据状态",
  slot: "status_slot"
}, {
  prop: "datatime",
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
    label: "出库仓库",
    prop: "momwarehousename",
  },
  {
    label: "单据状态",
    prop: "momdocumentstatus",
    slot: "status_slot",
  },
  {
    label: "所属作业组",
    prop: "momassignmentgroup",
  },
  {
    label: "物料名称",
    prop: "mommaterialname",
  },
  {
    label: "物料编码",
    prop: "mommaterialcode",
  },
  {
    label: "出库类型",
    prop: "momdocumenttype",
    slot: "type_slot",
  },
  {
    label: "检验编码",
    prop: "mominspectioncode",
  },
  {
    label: "焊材牌号",
    prop: "momweldingmaterialgrade",
  },
  {
    label: "规格",
    prop: "momspecifications",
  },
  {
    label: "有效期",
    prop: "momperiodvalidity",
    format: (...data: any[]) => { if (typeof data[2] === 'string') { return data[2].substring(0, 10) } }
  },
  {
    label: "单位",
    prop: "momunit",
  },
  {
    label: "出库数量",
    prop: "momquantity",
  },
  {
    label: "实际发放量",
    prop: "canreturnstock",
  },
  {
    label: "出库货位",
    prop: "momgoodsallocationname",
  },
  {
    label: "申请人",
    prop: "momapplicant",
  },{
    prop: "momjobnumber",
    label: "工号",
  }, {
    prop: "momcomponentdrawing",
    label: "部件图号"
  },
  {
    label: "出库时间",
    prop: "mominoroutboundtime",
  },
  {
    label: "备注",
    prop: "momnotes",
  },

  {
    label: "操作",
    slot: "action_slot",
    width: "80px",
    fixed: "right",
  },
]
//单据类型
const documentType:any = {
  //出库类型
  0: "申领入库",
  1: "申领出库",
  2: "退库",
  3: "借出",
  4: "借入",
  5: "报损",
  6: "报溢",
  7: "其他入库",
  8: "其他出库",
}
// 按钮禁用
let btnAble = computed(() => {
  return selections.value.length !== 1
}
)
let removeAble = computed(() => {
  let flag = selections.value.length === 0 || selections.value.some((item) => item.momdocumentstatus != 0 && item.momdocumentstatus != 3)
  return flag
})
let editAble = computed(() => {
  let flag = selections.value.length !== 1 || selections.value.some((item) => item.momdocumentstatus != 0)
  return flag
})
let outAble = computed(() => {
  let flag = selections.value.length !== 1 || selections.value.some((item) => item.momdocumentstatus != 3)
  return flag
})
let exitAble = computed(() => {
  let flag = selections.value.length !== 1 || selections.value.some((item) => item.momdocumentstatus != 1)
  return flag
})
/* ✨ 变量 */
// 表单值
let formData = reactive({
  momnumber: "", //单据编号
  mommaterialname: "", //物料名称
  mommaterialcode: "", //物料编码
  momweldingmaterialgrade: "", //焊材牌号
  mominspectioncode: "", //检验编码
  momwarehouse: "", //出出库仓库
  momhandledby: "", //经手人
  momapplicant: "", //申请人
  momassignmentgroup: "", //所属班组
  momjobnumber: "", //工号
  momcomponentdrawing: "", //部件图号
  momdocumentstatus: "9", //单据状态
  momdocumenttype: "1",//出库类型
  momspecifications: "", //规格
  datatime: null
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
let TOTAL = ref(0);//出入库总数

/* ✨ 函数 */
// 筛选
function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}
// 初始化
async function initData(){
  loadData();
}

// 加载数据
async function loadData() {
  let query = {
    momDocumentTime:
      formData.datatime === null
        ? null
        : [parseTime(formData.datatime[0]), parseTime(formData.datatime[1])], //单据时间
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
  };
  Object.assign(query, formData);
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getInOrOutBoundList",
    query
  );
  if (res.status === 200 && res.inOrOutBounds !== null) {
    tableData.value = res.inOrOutBounds;
    isPagination.value.total = res.pageCount;
    TOTAL.value=res.total;
  } else if (res.inOrOutBounds !== null) {
    ElNotification.error({ title: "错误", message: res.info });
  }
}
// 转换确认
function ShowAdd(data: any) {
  OUTHOUSE.value.initData(data);
}
// 查看历史
function ShowHistoryHouse(row: any) {
  OUTHOUSE.value.LookData(row);
}
// 复制
async function CopyRowInBound() {
  let query = { id: selections.value[0].id };
  let res = await $get(
    "/api/dgmompt/dgmomgl/v1.0/inOrOutBound/copyInOrOutBound",
    query
  );
  if (res.status == 200) {
    ElNotification.success({ title: "提示", message: "复制成功" });
    loadData();
  } else {
    ElNotification.error({ title: "错误", message: res.info });
  }
}
// 编辑
function EditRowInBound() {
  OUTHOUSE.value.editData(selections.value[0]);
}
// 删除
function RemoveRow() {
  ElMessageBox.confirm('是否确认删除选中数据？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async () => {
    let query = { ids: selections.value.map((item: any) => item.id) };
    let res = await $post(
      "/api/dgmompt/dgmomgl/v1.0/inOrOutBound/deleteBatData",
      query
    );
    if (res.status == 200) {
      ElNotification.success('删除成功');
      loadData();
    }
  }).catch(() => { })
}
// 退库
async function Exit(){
  let res = await $get(
    `/api/dgmompt/dgmomgl/v1.0/inOrOutBound/returnStock?id=${selections.value[0].id}`
  );
  if (res.status === 200) {
    ElNotification.success({ title: '成功', message: res.info });
    initData();
  }
}
// 出库
function OutRowInBound() {
  OUTHOUSE.value.OutData(selections.value[0]);
}
/* ✨ 默认执行函数 */
function selectChange(data: any) {
  selections.value = data;
}

defineExpose({
  initData,
})

</script>