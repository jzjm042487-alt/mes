<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm" :-label-width="'120px'">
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
          <h4>抽检比例列表</h4>
        </div>
        <div class="fx fx-group">
          <el-button style="color: #fff;" :color="__primary" @click="openAdd" size="small">新 增</el-button>
          <el-button style="color: #fff;" :color="__primary" @click="openEdit" :disabled="btnAble" size="small">修
            改</el-button>
          <el-button type="danger" :disabled="moveAble" size="small" @click="remove">删 除</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" @selection-change="selectChange" :small="true"
        is-type="radio" :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #status_slot="{ row }">
          <el-tag type="info" v-if="row.status == 0" effect="dark">未派发</el-tag>
          <el-tag type="warning" v-if="row.status == 1" effect="dark">部分派发</el-tag>
          <el-tag type="" v-if="row.status == 2" effect="dark">已派发</el-tag>
          <el-tag type="success" v-if="row.status == 3" effect="dark">已完成</el-tag>
        </template>

      </VTable>

    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit @submit="loadData" ref="EDIT"></Edit>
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
// 筛选表单字段
const fieldConf = [{
  prop: "searchValue",
  label: "工序名称或编码",
  span:6,
},]
// 表单值(子表筛选)
let formData = reactive({
  searchValue: '',
})

const EDIT = ref();
// 表格字段配置
const Columns = [
  {
    label: "工序编码",
    prop: "momprocesscode",
  },  {
    label: "工序名称",
    prop: "momprocessname",
  },  {
    label: "工序内容",
    prop: "momprocesscontent",
  },  {
    label: "抽检比例",
    prop: "momsamplingratio",
  },  {
    label: "生效车间",
    prop: "momfactoryshortname",
  },
]
const btnAble = computed(() => {
  return selections.value.length !== 1
})
const moveAble = computed(() => {
  return selections.value.length < 1
})
/* ✨2.变量声明 */


let tableData = ref([])//表格
// 表格选择
let selections = ref<any[]>([]);

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})
/* ✨3.事件函数 */

//加载数据
async function loadData() {
  let query = {
    startpage: isPagination.value.pageNumber,
    limitlength: isPagination.value.pageSize,
    searchValue: formData.searchValue,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/SamplingRatioController/querySamplingRatioList', query);
  if (res.status == 200 && res.data) {
    tableData.value = res.data;
    isPagination.value.total = res.count;
  }
}

// 多选
function selectChange(row: any) {
  selections.value = row;
}

/* ✨4.功能按钮函数 */

// 保存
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
    let query: any = { ids:'' };
    selections.value.forEach((item) => {
      query.ids += ',' + item.id;
    });
    $post('/api/dgmompt/dgmomgl/v1.0/SamplingRatioController/deleteSamplingRatio', query).then((res: any) => {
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
