

<template>
  <div class="web-body-bg fx-col" >
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-rules="formRules" :form-data="formData" :field-conf="fieldConf" 
       @submit="submitForm"></VForm>
    </nav>
    
    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>排料管理</h4>
        </div>
        <div class="fx fx-group">
          <el-button style="color: #fff;" :color="__primary"  @click="dialogVisible = true">新增</el-button>
          <el-button type="danger" plain>删除</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :isBorder="true" isType="selection" :columns="(Columns as any)" :table-data="tableData"
      :isPagination="isPagination" @handlePageSize="loadData"
      @handlePageNumber="loadData" @selection-change="selectChange">
      <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #date_slot="{row,index}">
          <i>{{ index }}:{{ row.date.substring(0,10) }}</i>
        </template>
      </VTable>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <el-dialog v-model="dialogVisible" title="弹窗标题" :before-close="handleClose">
        <div class="fx-e-c dialog-btns">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="dialogVisible = false">
            确认
          </el-button>
        </div>
      </el-dialog>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted,  } from "vue";
import { ElMessageBox } from "element-plus";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { getTheme } from "@/utils/tool";
const{ __primary }=getTheme();//主题默认色

/* 1.特殊属性 */
// 筛选表单字段
const fieldConf = [{
  prop:"name",
  label:"用户"
},{
  prop:"age",
  label:"年龄"
},]
// 表格字段配置
const Columns=[
{
    label: "用户",
    prop: "name",
  }, {
    label: "性别",
    prop: "sex",
    sort: true,
    format:(...data:any/* data接收所有参数，分别为0:row,1:col,2:value,3:index */)=>{
      const val:any=data[2];
      return val?'男':'女'
    }
  },{
    label: "年龄",
    prop: "age",
    sort: true,
  },{
    label: "日期插槽",
    prop: "date",
    slot: "date_slot",
  },{
    label: "编码",
    prop: "code",
  },{
    label: "描述",
    prop: "text",
    width:'auto'//自动分配
  },
]

/* 2.变量声明 */

// 表单值
let formData = reactive({
  name: '',
  age: 2,
  time: ''
})
//表单校验规则
const formRules = reactive({
  name: { required: true, message: 'Please input name', trigger: 'blur' },
})
let tableData = ref([])//表格
// 分页器
const isPagination= ref({
        pageNumber: 1,
        pageSize: 20,
        pageSizeOptions: [ 20, 30, 50, 100],
        total: 0,
      })
let dialogVisible = ref(false);//弹窗

/* 3.事件函数 */

//加载数据
async function loadData() {
  let res = await $post('/mock/dgmompt/dgmomgl/v1.0/Material/listAll', isPagination)
  console.log('res=>',res);
  tableData.value = res.data;
  isPagination.value.total=res.totalCount;
}

/* 4.功能按钮函数 */

async function submitForm() {
  console.log('提交表单筛选=>',);
}

// 选择结果
function selectChange(arr:Array<any>) {
  console.log('选择结果=>',arr);
}

const handleClose = (done: () => void) => {
  ElMessageBox.confirm('有内容未保存，确认关闭弹窗?')
    .then(() => {
      done()
    })
    .catch(() => {
      // catch error
    })
}

/* 5.默认执行函数 */

onMounted(() => {
  loadData();
})
</script>

<style scoped>
.header-search{
  box-shadow: var(--el-box-shadow-light);
}
</style>
