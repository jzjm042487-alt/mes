

<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm" :-label-width="'120px'"></VForm>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>标准工序模板</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" style="color: #fff;" :color="__primary" @click="editInit(0)">新 增</el-button>
          <el-button size="small" style="color: #fff;" :color="__primary" @click="editInit(1)" :disabled="btnAble">编 辑</el-button>
          <el-button size="small" type="danger" plain  :disabled="btnAble" @click="checkStatus(1)">停 用</el-button>
          <el-button size="small" type="success" :disabled="btnAble" @click="checkStatus(0)">启 用</el-button>
          <el-button size="small" type="danger" plain :disabled="btnAble" @click="remove">删 除</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable isType="default" :small="true" :columns="(Columns as any)" :table-data="tableData" :isPagination="isPagination"
        @handlePageSize="loadData" @handlePageNumber="loadData" @selection-change="selectChange">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #status_slot="{ row }">
          <el-tag type="danger" v-if="row.momlsabandon==1" effect="dark">已停用</el-tag>
          <el-tag type="success" v-else effect="dark">已启用</el-tag>
        </template>
        <template #date_slot="{ row }">
          <i>{{ row.date.substring(0, 10) }}</i>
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
import { reactive, ref, onMounted,computed } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { getTheme } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import Edit from "./component/Edit.vue";
import { ElMessageBox, ElNotification } from "element-plus";

/* ✨1.特殊属性 */
const EDIT = ref();
// 筛选表单字段
const fieldConf = [{
  prop: "momparttype",
  label: "部件类型",
  span:6,
}, {
  prop: "momcomponentcategory",
  label: "零件类型",
  span:6,
}, {
  prop: "momprocesstemplatename",
  label: "工序模板名称",
  span:6,
},]
// 表格字段配置
const Columns = [
  {
    label: "状态",
    prop: "momlsabandon",
    slot:"status_slot"
  }, {
    label: "所属工厂",
    prop: "momfactoryname",
  }, {
    label: "标准工序模板名称",
    prop: "momprocesstemplatename",
  }, {
    label: "部件类别(质量)",
    prop: "momparttype",
  }, {
    label: "零件类别",
    prop: "momcomponentcategory",
  }, {
    label: "工序模板类型",
    prop: "momtemplatetype",
    format:(r:any,c:any,val:any)=>tempOpt[val]
  },{
    label: "备注",
    prop: "momnotes",
  }, {
    label: "创建人",
    prop: "momcreateedit_CREATEDBY",
  }, {
    label: "创建时间",
    prop: "momcreateedit_CREATEDON",
  }, {
    label: "更新人",
    prop: "momcreateedit_LASTCHANGEDBY",
  }, {
    label: "更新时间",
    prop: "momcreateedit_LASTCHANGEDON",
  },
]
 // 模板类型
 const tempOpt:{[x:string]:any} = {
  "0":"总装工序模板",
  "1":"备料工序模板",
  "2":"质检工序模板"
 }
/* ✨2.变量声明 */

// 表单值
let formData = reactive({
  momparttype: '',
  momcomponentcategory: '',
  momprocesstemplatename: ''
})
//表格
let tableData = ref([]);
// 表格选中
let selectRow = ref<any[]>([]);
// 按钮状态
let btnAble = computed(() => {
  return !selectRow.value.length
})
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
  let query={
    currentPage:isPagination.value.pageNumber,
    pageSize:isPagination.value.pageSize,
    process:formData
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/getProcessListData', query)
  tableData.value = res.data||[];
  isPagination.value.total = res.totality;
}

/* ✨4.功能按钮函数 */
// 编辑
function editInit(type:number) {
  if (type===1&&selectRow.value.length!==1) {
    ElNotification({
      title: '提示',
      message: '只能选中一条数据编辑',
      type: 'warning',
    })
    return;
  }
  EDIT.value.init(type,selectRow.value[0]);
}
// 筛选
async function submitForm() {
  isPagination.value.pageNumber=1;
  loadData();
}
// 启用停用
async function checkStatus(type:number) {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/ProcessDataStatus',{
    ids:selectRow.value.map((item:any)=>item.id),"status":type});
  if (res.status==200) {
      ElNotification({
        type: 'success',
        message: "修改成功",
        title: "提示"
      })
      loadData();
    }
}
// 删除
function remove() {
  ElMessageBox.confirm('确认删除选中行吗？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(async() => {
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/deleteProcessData',{ids:selectRow.value.map((item:any)=>item.id)});
    if (res.status==200) {
       ElNotification({
         type: 'success',
         message: "删除成功",
         title: "提示"
       })
       loadData();
     }
  })
}
// 选择结果
function selectChange(arr: Array<any>) {
  selectRow.value=arr;
}

// 保存编辑，一般刷新页面
function submitEdit() {
  loadData();
}

/* 5.默认执行函数 */

onMounted(() => {
  loadData();
})
</script>

<style scoped>
.header-search {
  box-shadow: var(--el-box-shadow-light);
}
</style>
