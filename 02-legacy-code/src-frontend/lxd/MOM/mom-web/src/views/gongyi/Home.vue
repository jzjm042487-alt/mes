<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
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
          <h4>管子工艺卡绑定</h4>
        </div>
        <div class="fx fx-group">
          <el-button style="color: #fff;" :color="__primary" @click="openAdd" size="small">新 增</el-button>
          <el-button style="color: #fff;" :color="__primary" @click="openEdit" :disabled="btnAble" size="small">修
            改</el-button>
          <el-button type="danger" :disabled="btnAble" size="small" @click="remove">删 除</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" @selection-change="selectChange" :small="true"
        :row-click="loadChildData" is-type="radio" :isPagination="isPagination" @handle-page-number="loadData">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #status_slot="{ row }">
          <el-tag type="info" v-if="row.status == 0" effect="dark">未派发</el-tag>
          <el-tag type="warning" v-if="row.status == 1" effect="dark">部分派发</el-tag>
          <el-tag type="" v-if="row.status == 2" effect="dark">已派发</el-tag>
          <el-tag type="success" v-if="row.status == 3" effect="dark">已完成</el-tag>
        </template>
        <template #action_slot="{ row }">
          <el-button style="color: #fff;" :color="__primary" size="small"
            @click.stop="syncVersion(row)">同步最新版本</el-button>
          <el-button style="color: #fff;" :color="__primary" size="small" @click.stop="syncFileName(row)">同步文件号</el-button>
          <!-- ssbjid -->
          <el-button style="color: #fff;" :color="__primary" size="small" @click.stop="syncProcessRoute(row)">生成工艺路线明细</el-button>
        </template>
      </VTable>

      <!-- 子表头功能栏 -->
      <div class="table-header fx-b-c" style="padding-top: 0;">
        <div class="fx" style="align-items: baseline;">
          <h4>管屏明细</h4>
        </div>
        <div class="fx fx-group">
        </div>
      </div>
      <VTable :columns="(childColumns as any)" :table-data="tableChildData" :small="true">
        <template #file_slot="{ row }">
          <el-button link @click="openIframe(row)" type="primary">{{ row.momfilennmber }}</el-button>
        </template>
        <template #status_slot="{ row }">
          <el-tag type="info" v-if="row.status == 0" effect="dark">未下发</el-tag>
          <el-tag type="" v-if="row.status == 1" effect="dark">已下发</el-tag>
        </template>
      </VTable>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit @submit="addOK" ref="EDIT"></Edit>
    </footer>
    <el-dialog v-model="iframeVisible" width="85%" title="工艺卡信息" top="4vh" >
      <div style="height: 80vh;">
        <iframe :src="iframeSrc" width="100%" height="100%">浏览器暂不支持外链显示</iframe>
      </div>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, computed, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { getTheme } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import Edit from "./component/Edit.vue";
import { ElMessage, ElMessageBox, ElNotification } from "element-plus";

/* ✨1.特殊属性 */
// 筛选表单字段
const fieldConf = [{
  prop: "mompartdrawingno",
  label: "部件图号",
},]
// 表单值
let formData = reactive({
  mompartdrawingno: '',
})

const EDIT = ref();
// 表格字段配置
const Columns = [
  {
    label: "部件版本",
    prop: "ssbjbb",
  }, {
    label: "部件图号",
    prop: "mompartdrawingno",
  }, {
    label: "管屏数",
    prop: "gpCount",
  },
  {
    label: "已维护数",
    prop: "maintainedCount",
  }, {
    label: "操作",
    prop: "-",
    slot: "action_slot",
    width: '300px',
  },
]
const childColumns = [
  {
    label: "零件图号",
    prop: "momcomponentdrawingno",
  }, {
    label: "零件名称",
    prop: "compname",
  }, {
    label: "工艺卡名称",
    prop: "momfilennmber",
    slot: "file_slot",
  }, {
    label: "创建人",
    prop: "momcreateedit_createdby",
    width: 110,
  }, {
    label: "创建时间",
    prop: "createdon",
    width: 120,
  }, {
    label: "修改人",
    prop: "momcreateedit_lastchangedby",
    width: 110,
  }, {
    label: "修改时间",
    prop: "lastchangedon",
    width: 120,
  }, {
    label: "所属车间",
    prop: "workshopid",
  },
]
const btnAble = computed(() => {
  return selections.value.length !== 1
})
/* ✨2.变量声明 */


let tableData = ref([])//表格
let tableChildData = ref([]);//子表
// 表格选择
let selections = ref<any[]>([]);

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 10,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})

// 弹窗
let iframeVisible = ref(false);
let iframeSrc = ref("");


/* ✨3.事件函数 */

//加载数据
async function loadData() {
  let query = {
    startpage: isPagination.value.pageNumber,
    limitlength: isPagination.value.pageSize,
    mompartdrawingno: formData.mompartdrawingno,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/ProcessCardBindingController/queryBindingSumList', query);
  if (res.status == 200 && res.data) {
    tableData.value = res.data;
    isPagination.value.total = res.count || 0;
    tableChildData.value = [];
  }
}

// 多选
function selectChange(data: any) {
  selections.value = data;
}
// 打开弹窗
function openIframe(row: any) {
  iframeSrc.value = `http://10.81.132.31:8080/webroot/decision/view/report?viewlet=GYK.cpt&WJMC=${row.momfilennmber}&BB=${selections.value[0]["ssbjbb"]}`
  iframeVisible.value = true;
}
//加载子表
async function loadChildData(row: any) {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/ProcessCardBindingController/queryBindingList', row)
  if (res.status === 200 && res.data) {
    tableChildData.value = res.data;
  }
}
/* ✨4.功能按钮函数 */

// 筛选
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}
// 删除
function remove() {
  ElMessageBox.confirm('是否确认删除选中行？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    let query: any = { ssbjids: '' };
    query.ssbjids = selections.value.map((item) => item.ssbjid).join(',');
    $post('/api/dgmompt/dgmomgl/v1.0/ProcessCardBindingController/deleteProcessCardBinding', query).then((res: any) => {
      ElNotification({
        title: '提示',
        message: '删除成功',
        type: 'success',
      })
      loadData();
    })
  }).catch(() => {
  })
}

// 新增完成
function addOK(row:any) {
  syncVersion(row).then(()=>{
    syncFileName(row).then(()=>{
      syncProcessRoute(row).then((res)=>{
        loadData();
      })
    })
  })
}

// 版本同步
function syncVersion(row: any) {
  return $post("/api/dgmompt/dgmomgl/v1.0/ProcessCardBindingController/syncSsbjbb",
    { "mompartdrawingno": row.mompartdrawingno, "ssbjid": row.ssbjid }).then((res) => {
      if (res.status == 200 || res.code == 200) {
        ElMessage.success("同步最新版本成功")
      }
    })
}

function syncFileName(row:any) {
  return $post("/api/dgmompt/dgmomgl/v1.0/mom/DispatchOrderSettleAccounts/synchronizationWjh",
    { "ssbjid": row.ssbjid }).then((res) => {
      if (res.status == 200 || res.code == 200) {
        ElMessage.success("同步文件号成功")
      }
    })
}

function syncProcessRoute(row:any) {
  return $post("/api/dgmompt/dgmomgl/v1.0/mom/DispatchOrderSettleAccounts/generateGylxmx",
    { "ssbjid": row.ssbjid }).then((res) => {
      if (res.status == 200 || res.code == 200) {
        ElMessage.success("生成工艺路线成功")
      }
    })
}
// 打开新增
function openAdd() {
  EDIT.value.init();
}


// 打开编辑
function openEdit() {
  EDIT.value.Edit(selections.value[0]);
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
</style>
