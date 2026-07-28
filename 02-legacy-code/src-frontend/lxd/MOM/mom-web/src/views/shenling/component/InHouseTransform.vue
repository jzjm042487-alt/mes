<template>
  <el-dialog v-model="visible" title="下发转换" draggable :append-to-body="false" width="90%" top="3vh">
    <el-divider style="margin: 0;"></el-divider>
    <div class="edit-table fx-col">
      <!-- 筛选 -->
      <div class="table-header">
        <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
          <template #time_range>
            <el-date-picker v-model="formData.datatime" type="daterange" unlink-panels range-separator="到"
              start-placeholder="开始日期" end-placeholder="结束日期" />
          </template>
        </VForm>
      </div>
      <!-- 表格主体 -->
      <VTable isType="checkbox" :columns="(Columns as any)" :table-data="tableData" :small="true"
        :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData"
        @selection-change="selectChange">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #date_slot="{ row }">
          {{ row.momperiodvalidity == null ? '' : row.momperiodvalidity.substring(0, 10) }}
        </template>
      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="visible = false">取 消</el-button>
        <el-button type="primary" @click="Save" :disabled="btnAble">确 认</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="ts" setup>
import { reactive, ref, computed } from 'vue';
import VTable from "@/components/table/index.vue";
import VForm from "@/components/form/index.vue";
import { $post } from '@/utils/request';
import { parseTime } from "@/utils/tool";
import { ElNotification } from 'element-plus';

const emit = defineEmits<{
  (event: 'transform', selections: any[]): void,
}>()
/* ✨ 常量 */
const Columns = [
  {
    label: "物料名称",
    prop: "mommaterialname",
    width: "156px",
  },
  {
    label: "物料编号",
    prop: "mommaterialcode",
    width: "156px",
  },  {
    label: "sap单号",
    prop: "momorderno",
  },
  {
    label: "规格",
    prop: "momspecifications",
    width: "156px",
  },
  {
    label: "牌号",
    prop: "momweldingmaterialgrade",
    width: "156px",
  },
  {
    label: "检验编码",
    prop: "mominspectioncode",
    width: "156px",
  },
  {
    label: "单位",
    prop: "momunit",
    width: "100px",
  },
  {
    label: "数量",
    prop: "momquantity",
    width: "100px",
  },
  {
    label: "超期时间",
    prop: "momperiodvalidity",
    width: "156px",
    slot: "date_slot",
  },
  {
    label: "发放时间",
    prop: "momshiptime",
  },{
    prop: "momjobnumber",
    label: "工号",
  },{
    prop: "momcomponentdrawing",
    label: "部件图号",
  },{
    prop: "momisspecialuse",
    label: "是否专用",
    format:(...data:any[])=>data[2]==="1"?'是':'否'
  },
];
// 筛选表单字段
const fieldConf = [{
  prop: "mommaterialname",
  label: "物料名称",
  span:6,
}, {
  prop: "mommaterialcode",
  label: "物料编号",
  span:6,
}, {
  prop: "mominspectioncode",
  label: "检验编码",
  span:6,
}, {
  prop: "momweldingmaterialgrade",
  label: "牌号",
    span:6,
},{
  prop: "momspecifications",
  label: "规格",
  span:6,
}, {
  prop: "datetime",
  label: "发放时间",
  slot: "time_range",
  span:6,
},]
// 按钮禁用
let btnAble = computed(() => {
  return selections.value.length === 0
}
)

/* ✨ 变量 */
let visible = ref(false);

//搜索栏
let formData = reactive({
  mommaterialname: "", //物料名称
  mommaterialcode: "", //物料编号
  momweldingmaterialgrade: "", //牌号
  momspecifications: "", //规格
  mominspectioncode: "", //检验编码
  datatime: null,//发放时间
})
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

/* ✨ 函数 */
// 筛选
function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}
// 加载数据
async function loadData() {
  let query = {
    momDocumentTime:
      formData.datatime === null
        ? null
        : [parseTime(formData.datatime[0]), parseTime(formData.datatime[1])], //时间
    pageSize: isPagination.value.pageSize,
    currentPage: isPagination.value.pageNumber,
  };
  Object.assign(query, formData);
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/inOrOutBound/getBasicData",
    query
  );
  if (res.status === 200 && res.data) {
    tableData.value = res.data;
    isPagination.value.total = res.total;
    visible.value = true;
  } else {
    ElNotification.error({ title: "错误", message: res.info });
  }
}
// 确认下发
function Save() {
  visible.value = false;
  emit('transform', selections.value);
}

/* ✨ 默认执行函数 */
// 复选
function selectChange(data: any) {
  selections.value = data;
}
defineExpose({
  loadData,
})
</script>

<style scoped></style>