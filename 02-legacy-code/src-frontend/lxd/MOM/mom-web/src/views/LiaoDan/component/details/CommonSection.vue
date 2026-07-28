<template>
  <el-dialog v-model="visible" :title="'共用段'" width="85%" top="5vh" :before-close="reset">

    <div class="fx" style="justify-content: space-between;">
      <ul>
        <li><b>当前编制：</b>{{ headData.compNo.drawing }}</li>
      </ul>
    </div>

    <el-divider style="margin: 0 0 10px 0;"></el-divider>
    
    <div class="fx fx-col" style="height: 70vh;">
      <VTable :table-data="tableData" :columns="columnsInfo" is-type="checkbox" style="padding: 10px 0;"
        @selection-change="handleSelectionChange" :small="true">
      </VTable>
    </div>

    <div class="fx-c-c">
      <el-button type="" @click="visible = false">关 闭</el-button>
      <el-button type="primary" @click="handleSubmit" :disabled="editAble">借 用</el-button>
    </div>
  </el-dialog>
</template>
<script lang='ts' setup>
import { $post } from '@/utils/request';
import { computed, reactive, ref, onMounted } from 'vue';
import VTable from "@/components/table/index.vue";
import { ElMessage } from 'element-plus';


/* ✨ 1.特殊属性 */

const editAble = computed(() => {
  return selections.value.length === 0;
}); // 是否可编辑


const emit = defineEmits(['submit']) // 事件声明

/* ✨ 2.变量声明 */
const visible = ref(false);


// 头部信息
const headData = reactive({
  id: "",
  ssbjid: "",
  momprojectname: '',
  momjobnumber: '',
  mompartsdrawingnumber: '',
  mompartsdrawingname: '',
  compNo: {
    drawing: '',
    name: '',
  },
  blList: []
})

const formData = reactive({
  momcomponentdrawingno: '',
  momrequiredlength: '', // 长度
  currentPage: 1,
  pageSize: 20,
});


const tableData = ref<any[]>([]);
// 字段信息
const columnsInfo = [
  { prop: "momcomponentdrawingno", label: "零件图号", width: 166, },
  { prop: "momrequiredlength", label: "长度", },
  { prop: "positionLabel", label: "位置", },
  { prop: "momrequirednumber", label: "管子总数", },
  { prop: "momsplicingscreenform", label: "拼屏形式", },
  { prop: "momscreennumber", label: "屏数", },
  { prop: "momsplicingscreengroup", label: "拼屏组", },
  { prop: "momsplicingscreenorder", label: "拼屏顺序", },
  { prop: "mombendingend", label: "成排弯端", },
  { prop: "momdatumterminal", label: "基准端", },
  { prop: "momslope", label: "斜率", },
  { prop: "momsectiondistance", label: "节距", },
  { prop: "momweldingposition1", label: "焊接左", },
  { prop: "momweldingposition2", label: "焊接右", },
  { prop: "momgascuttingform", label: "气割形式", },
]

// 选中项
const selections = ref<any[]>([]);


/* ✨ 3.函数声明 */

// 提交表单
function submitForm() {
  formData.momrequiredlength = "";
  formData.momcomponentdrawingno = "";
  formData.currentPage = 1;
  loadData();
}

// 加载数据
function loadData() {
  
  $post('/api/dgmompt/dgmomgl/v1.0/Material/queryCommonSectionZdh', {})
    .then((res) => {
      if (res.data) {
        const data:any[] = res.data || [];
        // 先用momrootid（其实就是parentid）为null的数据创建一个map,然后根据momrootid去创建父级的copydata
        data.forEach(item => {
          item.positionLabel = item.iscommonsection === "1" ? "第一段" : "第二段";
        });
        // 将map转为数组
        tableData.value = data;
        visible.value = true;
      }
    });
}

// 初始化
function init(row: any) {
  Object.assign(headData, row);
  submitForm();
}

// 提交
const handleSubmit = () => {
  if (selections.value.length === 0) {
    ElMessage.error('请选择数据！');
    return;
  }
  // 不能选择momcomponentdrawingno和当前编制图号相同的项
  if (selections.value.some(v => v.momcomponentdrawingno === headData.compNo.drawing)) {
    ElMessage.error('不能选择当前编制图号相同的项！');
    return;
  }
  emit('submit', selections.value, [])
  visible.value = false;
}


/* ✨ 4.事件声明 */
const reset = () => {
  tableData.value = [];
  visible.value = false;
  selections.value = [];
}
// 选中
const handleSelectionChange = (selection: any[]) => {
  selections.value = selection;
}

onMounted(() => {});

/* ✨ 5.方法声明 */

defineExpose({
  init,
})
</script>

<style lang="scss" scoped>
.nav {
  display: flex;

  .nav-list {
    // 禁止换行
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
    list-style: none;

    &>li {
      padding-right: 14px;
    }
  }

}

.tab-box {
  width: fit-content;
  display: flex;
  flex-direction: column;
  justify-content: end;
}
</style>