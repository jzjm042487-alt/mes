<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #job_slot>
          <el-select v-model="formData.jobNumber" @change="getPartNo" placeholder="工号" filterable>
            <el-option v-for="item in jobNo" :label="item.jobNumber" :value="item.jobNumber"></el-option>
          </el-select>
        </template>
        <template #part_slot>
          <el-select v-model="formData.partsDrawingNumber" @change="getComponentNo" placeholder="部件图号" filterable>
            <el-option v-for="item in partNo" :label="item.partsDrawingNumber" :value="item.partsDrawingNumber"></el-option>
          </el-select>
        </template>
        <template #component_slot>
          <el-select v-model="formData.componentDrawingNumber" @change="submitForm" placeholder="零件图号" filterable>
            <el-option v-for="item in componentNo" :label="item.componentDrawingNumber" :value="item.componentDrawingNumber"></el-option>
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
          <h4>编辑</h4>
        </div>
        <div class="fx fx-group">
          <el-button type="primary" size="small" @click="Save" :color="__primary" style="color: #fff;">生成任务</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" @selection-change="selectChange" :small="true"
        is-type="checkbox">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #R_slot="{ row }">
          <el-input v-model="row.modifyBendingRadius"  placeholder="半径"></el-input>
        </template>

      </VTable>

    </main>

    <!-- 弹窗等 -->
    <footer>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $get, $post } from "@/utils/request";
import { ElMessage, ElMessageBox } from "element-plus";
import { Theme } from "@/utils/tool";
const { __primary } = Theme;

/* ✨1.特殊属性 */
// 筛选表单字段
const fieldConf = [{
  prop: "jobnumer",
  label: "工号",
  slot: "job_slot",
},{
  prop: "partNo",
  label: "部件图号",
  slot: "part_slot",
},{
  prop: "componentDrawingNumber",
  label: "零件图号",
  slot: "component_slot",
},]
// 表单值
let formData = reactive({
  jobNumber: '',
  partsDrawingNumber: '',
  componentDrawingNumber: '',
})

// 下拉
const jobNo = ref<any[]>([]);
const partNo = ref<any[]>([]);
const componentNo = ref<any[]>([]);

// 表格字段配置
const Columns = [
  {
    prop: "jobNumber",
    label: "工号",
  }, {
    prop: "partsDrawingNumber",
    label: "部件图号",
  }, {
    prop: "componentDrawingNumber",  
    label: "零件图号",
  }, {
    prop: "noNumber",  
    label: "元件图号",
  }, {
    prop: "serialNumber",  
    label: "段号",
    width: 100,
  }, {
    prop: "mrl",  
    label: "材质",
  }, {
    prop: "spec",  
    label: "规格",
  }, {
    prop: "elbowTotal",  
    label: "弯头数",
    width: 100,
  },{
    prop: "bendingRadius",
    label: "弯管半径",
  }, {
    prop: "modifyBendingRadius",
    label: "修改弯管半径",
    slot: "R_slot",
  }
]
/* ✨2.变量声明 */

let tableData = ref<any[]>([])//表格
// 表格选择
let selections = ref<any[]>([]);


/* ✨3.事件函数 */

//加载数据
async function loadData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/query/pf', formData);
  tableData.value = res || [];
}
// 多选
function selectChange(row: any) {
  selections.value = row;
}
// 查询工号下拉列表
async function getJobNo() {
  let res = await $get('/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/query/pf/jobNumber', {});
  jobNo.value = res || [];
}
// 查询部件图号下拉列表
async function getPartNo() {
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/query/pf/partsDrawingNumber/${formData.jobNumber}`, {});
  partNo.value = res || [];
}
// 查询零件图号下拉列表
async function getComponentNo() {
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/query/pf/componentDrawingNumber/${formData.jobNumber}/${formData.partsDrawingNumber}`, {});
  componentNo.value = res || [];
}




/* ✨4.功能按钮函数 */

// 查询
async function submitForm() {
  if (formData.partsDrawingNumber === '' || formData.componentDrawingNumber === '' || formData.jobNumber === '') {
    ElMessage.warning("请选择工号、部件号、零件号再查询")
  } else {
    loadData();
  }
}
// 保存
async function Save() {

  if (tableData.value.length === 0) {
    ElMessage.warning("无数据")
  } else {
    const query = tableData.value;
    ElMessageBox.confirm(`是否确认保存？`, '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      $post('/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/modify/pf', query).then(() => {
        ElMessage.success("保存成功")
        loadData();
      });
    })
    .catch(() => {});
  }
}


/* ✨5.默认执行函数 */

onMounted(() => {
  getJobNo();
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
