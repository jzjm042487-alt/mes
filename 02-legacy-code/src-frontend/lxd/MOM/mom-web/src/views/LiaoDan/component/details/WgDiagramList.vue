<template>
  <el-dialog v-model="visible" title="弯管简图列表" width="75%" top="5vh">
    <div class="fx" style="justify-content: space-between;">
      <!-- 查询 -->
      <el-form :model="formData" label-width="80px" inline>
        <el-form-item label="简图编码" prop="mombendcode">
          <el-input v-model="formData.mombendcode" placeholder="简图编码"  @keyup.enter.native="loadData"></el-input>
        </el-form-item>
        <el-form-item label="简图名称" prop="mombendname">
          <el-input v-model="formData.mombendname" placeholder="请输入简图名称"  @keyup.enter.native="loadData"></el-input>
        </el-form-item>
      </el-form>
      <div class="btn-box ">
        <!-- 按钮 -->
        <el-button type="primary" @click="submitForm" style="color: #fff;margin-left: 12px;" :color="__primary">查 询</el-button>

      </div>
    </div>
    <el-divider style="margin: 0 0 10px 0;"></el-divider>

    <div class="fx fx-col" style="height: 60vh;overflow: auto;">
      <!-- 图片列表 -->
      <VTable :table-data="tableData" :columns="columns" is-type="radio" style="padding: 10px 0;" @selectionChange="handleSelectionChange">
        <template #imgurl_slot="{ row }">
          <img :src="row.imgurl" style="width: 420px;margin: 0 auto;display: block;">
        </template> 
      </VTable>
    </div>
    <!-- 分页器 -->
    <el-pagination background layout="total,sizes, prev, pager, next ,slot" v-model:page-size="formData.limitlength"
      :page-sizes="[10, 20, 30, 40, 50]" v-model:current-page="formData.startpage" :total="formData.total"
      style="align-items: center;height: 8%;" :small="true">
    </el-pagination>

    <template #footer>
      <div class="btn-box">
        <el-button type="primary" @click="submit" style="color: #fff;margin-left: 12px;" :color="__primary">确 认</el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang='ts' setup>
import { reactive, ref, watch } from 'vue'
import { Theme } from "@/utils/tool";
import { $post } from '@/utils/request';
import VTable from "@/components/table/index.vue";
import { getAttachmentUrl } from "@/utils/attachurl";
import { ElMessage } from 'element-plus';

const __primary = Theme.primary

/* ✨ 1.特殊属性 */

const emit = defineEmits(['submit']);

/* ✨ 2.变量声明 */
const visible = ref(false)
const parentRow = ref<any>({});

const formData = reactive({
  mombendcode: '', // 弯管编码
  mombendname: '', // 弯管名称
  limitlength: 10,
  startpage: 1,
  total: 0,
})

const tableData = ref<any[]>([]);
const selections = ref<any[]>([]);

const columns = [
  {
    prop: "mombendcode",
    label: "简图编号",
  },  {
    prop: "mombendname",
    label: "简图名称",
  }, {
    prop: "imgurl",
    label: "简图",
    slot: "imgurl_slot",
    width: 400,
  }
]


/* ✨ 3.函数声明 */
function init(row:any) {
  // 如果row.momschematicno没有值，代表是添加简图，点击确认后设置简图
  // 如果row.momschematicno有值，就在查询时给简图编码赋值，点击确认后设置简图编号
  if (row.momschematicno) {
    formData.mombendcode = row.momschematicno;
  }
  parentRow.value = row;
  // 初始数据
  loadData();
}


function loadData() {
  // 初始数据
  $post('/api/dgmompt/dgmomgl/v1.0/Material/queryWgDiagramList', formData)
    .then((res: any) => {
      tableData.value = res.data || [];
      formData.total = res.count || 0;
      tableData.value.forEach((item: any) => {
        const fileinfo = JSON.parse(item.momdrawfileup);
        const id = fileinfo.attachmentId;
        if (id) {
          item.imgurl = getAttachmentUrl(id);
        }
      });
      visible.value = true;
    })
}

function submitForm() {
  formData.startpage = 1;
  loadData();
}

const handleSelectionChange = (selection: any[]) => {
  selections.value = selection;
}

// 监听formData变化
watch(() => [ formData.limitlength, formData.startpage], () => {
  loadData();
})

function submit() {
  console.log(selections.value);
  
  if (selections.value.length === 0) {
    ElMessage.warning('请选择简图');
    return;
  }
  parentRow.value.momschematicno = selections.value[0].mombendcode;
  emit('submit');
  visible.value = false;
}
defineExpose({
  init,
})
</script>