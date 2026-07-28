<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #type_slot>
          <el-select v-model="formData.momtype" placeholder="">
            <el-option label="原材料" :value="0"></el-option>
            <el-option label="焊接材料" :value="1"></el-option>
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
          <h4>文件信息</h4>
        </div>
        <div class="fx fx-group">
          <el-button style="color: #fff;" :color="__primary" @click="openEdit(0)" size="small">新 增</el-button>
          <el-button style="color: #fff;" :color="__primary" @click="openEdit(1)" size="small" :disabled="editBtnAble">修 改</el-button>
          <el-button type="danger" @click="remove" size="small" :disabled="delBtnAble">删 除</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" :small="true" @selection-change="selectChange"
        :isPagination="isPagination" @handle-page-number="loadData" is-type="default">
        <!-- 使用下划线间隔命名slot方便搜索 -->
         <template #act_slot="{row}">
          <el-button type="primary" @click="Preview(row)" size="small">预览</el-button>
         </template>
      </VTable>

    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit @submit="submitForm" ref="EDIT"></Edit>

      <el-dialog title="pdf预览" v-model="previewVisible" :close-on-click-modal="false" top="4vh" center width="80%">
        <iframe :src="fileUrl" frameborder="0" style="width: 100%; height: 800px"></iframe>
      </el-dialog>
    </footer>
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
import { ElMessageBox, ElNotification } from "element-plus";

/* ✨1.特殊属性 */
const EDIT = ref();
// 筛选表单字段
const fieldConf = [ {
  prop: "mominspectionnumber",
  label: "检验编号"
},{
  prop: "momtype",
  label: "类型",
  slot: "type_slot",
},]

// 表单值
let formData = reactive({
  mominspectionnumber: '', // 检验编号
  momtype: '', // 类型
})
// 表格字段配置
const Columns = [
  {
    label: "检验编号",
    prop: "mominspectionnumber",
  }, {
    label: "文件名称",
    prop: "momfilename",
  }, {
    label: "类型",
    prop: "momtype",
    format: (row: any) => row.momtype === '0' ? '原材料' : '焊接材料' ,
  }, {
    label: "操作",
    prop: "act",
    slot: "act_slot",
  }, 
]


// 计划下发按钮禁用
const editBtnAble = computed(() => {
  return selections.value.length !== 1;
})
const delBtnAble = computed(() => {
  return selections.value.length === 0;
})
/* ✨2.变量声明 */


let tableData = ref([])//表格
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

const previewVisible = ref(false);
const fileUrl = ref('');

/* ✨3.事件函数 */

//加载数据
async function loadData() {
  let query = {
    startpage: isPagination.value.pageNumber,
    limitlength: isPagination.value.pageSize,
    ...formData,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/inspectionDocument/queryDataList', query)
  tableData.value = res.data || [];
  isPagination.value.total = res.count || 0;
}

// 主表行点击
function selectChange(data: any[]) {
  selections.value = data || [];
}


/* ✨4.功能按钮函数 */

// 保存
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 打开编辑
function openEdit(type: number = 0) {
  if (type === 0) {
    EDIT.value.init(null);
  } else {
    if (!clickRow.value) {
      clickRow.value = selections.value[0];
    }
    EDIT.value.init(clickRow.value);
  }
}
// 预览
function Preview(row:any) {
  fileUrl.value = "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" + row.momfileid;
  previewVisible.value = true;
}

// 删除
function remove () { 
  const ids = selections.value.map((item: any) => item.id);
  ElMessageBox.confirm('确认删除选中行吗？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    $post(`/api/dgmompt/dgmomgl/v1.0/inspectionDocument/deleteInspectionDocument`, { ids: ids }).then(() => {
      ElNotification({
        title: '成功',
        message: '删除成功',
        type: 'success',
        duration: 2000,
      });
      loadData();
    });
  }).catch(() => {
    console.log('取消删除');
  });
}

// 预览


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
