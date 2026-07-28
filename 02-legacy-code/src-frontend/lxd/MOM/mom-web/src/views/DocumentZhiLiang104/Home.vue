<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #plan_slot>
          <el-date-picker v-model="formData.momprojectplan" size="" placeholder="选择日期">
          </el-date-picker>
        </template>
      </VForm>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <div class="col-table-item fx-col" v-drag="'bottom'">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-manage">
              <i class="f-icon f-icon-page-title-administer"></i>
            </span>
            <h4>项目</h4>
          </div>
          <div class="fx fx-group">
          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(Columns as any)" :table-data="tableData" :row-click="loadChildData" :small="true"
          @selection-change="selectChange" :isPagination="isPagination" @handle-page-number="loadData" is-type="radio">
          <!-- 使用下划线间隔命名slot方便搜索 -->
          <template #act_slot="{ row }">
            <el-button type="primary" size="small" @click.stop="createFile(row)" link>生成</el-button>
            <el-button type="primary" size="small" @click.stop="preview(row)" link>预览</el-button>
            <el-button type="primary" size="small" @click.stop="download(row)" link>下载</el-button>
            <el-button type="primary" size="small" @click.stop="approval(row)" link>审批</el-button>
          </template>
        </VTable>
      </div>

      <div class="col-table-item fx-col fx-fill">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <h4>证明书详情</h4>
          </div>
          <div class="fx fx-group">
          </div>
        </div>
        <VTable :columns="(childColumns as any)" :table-data="tableChildData" :small="true" is-type="">
          <template #edit_slot="{ row }">
            <el-button type="primary" size="small" @click.stop="openEdit(row)" link v-if="row.edittype">编辑</el-button>
            <el-button type="primary" size="small" @click.stop="previewReport(row)" link v-if="row.url">预览</el-button>
          </template>
          <template #act_slot="{ row }">
            <el-button type="primary" size="small" @click="uploadFile(row)" link v-if="row.hasfile === 1">上传</el-button>
            <el-button type="primary" size="small" @click="preview(row)" link>查看</el-button>
            <el-button type="primary" size="small" @click="download(row)" link>下载</el-button>
          </template>
        </VTable>
      </div>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <pdfPreview ref="PREVIEW"></pdfPreview>
      <Edit @submit="submitForm" ref="EDIT"></Edit>
      <UploadFile @submit="submitForm" ref="UPLOAD"></UploadFile>
      <FanRuan ref="FANRUAN"></FanRuan>
      <CreateFile ref="CREATE"></CreateFile>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import Edit from "./component/Edit.vue";
import UploadFile from "./component/UploadFile.vue";
import FanRuan from "./component/FanRuan.vue";
import CreateFile from "./component/CreateFile.vue";
import pdfPreview from '@/components/file/preview.vue';
import { ElMessage } from "element-plus";
import { getAttachmentUrl } from "@/utils/attachurl";
import { parseTime } from "@/utils/tool";

/* ✨1.特殊属性 */
const UPLOAD = ref<any>();
const EDIT = ref();
const PREVIEW = ref<any>();
const FANRUAN = ref();
const CREATE = ref();
// 筛选表单字段
const fieldConf = [{
  prop: "momjobnumber",
  label: "工号"
}, {
  prop: "mompartsdrawingnumber",
  label: "部件图号"
}, {
  prop: "momprojectplan",
  label: "项目计划",
  slot: "plan_slot"
},]

// 表单值
let formData = reactive<any>({
  momjobnumber: '',
  mompartsdrawingnumber: '',
  momprojectplan: '',
})
// 表格字段配置
const Columns = [
  {
    label: "项目名称",
    prop: "momprojectname",
  }, {
    label: "工号",
    prop: "momjobnumber",
  }, {
    label: "部件图号",
    prop: "mompartsdrawingnumber",
  }, {
    label: "部件名称",
    prop: "mompartsdrawingname",
  }, {
    label: "项目计划",
    prop: "momprojectplan",
  }, {
    label: "是否生成",
    prop: "isgeneratefile",
    width: 100,
    format: (row: any) => row.isgeneratefile === '1' ? '是' : '否',
  }, {
    label: "审批节点",
    prop: "AA",
    width: 100,
  }, {
    label: "操作",
    prop: "act",
    slot: "act_slot",
    fixed: "right",
    width: 200,
  },
]
const childColumns = [
  {
    label: "项目",
    prop: "momitem",
  }, {
    label: "生成人",
    prop: "username",
  }, {
    label: "生成时间",
    prop: "createtime",
  }, {
    label: "维护",
    prop: "edittype",
    slot: "edit_slot",
  }, {
    label: "文件操作",
    prop: "act",
    slot: "act_slot",
    fixed: "right",
    width: 200,
  },
]


/* ✨2.变量声明 */


let tableData = ref([])//表格
// 子表数据
/*
edittype 哪种编辑弹窗 0 无弹窗 1 Edit组件  2 帆软表单  3 上传文件
hasfile 是否需要文件
url 预览地址
*/
const childData = [{
  momitem: '质量证明书首页',
  edittype: 1,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '压力容器产品合格证',
  edittype: 2,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '目录',
  edittype: 0,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 0,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '容器压力产品数据表',
  edittype: 2,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '容器简图',
  edittype: 3,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 0,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '主要受压元件原材料',
  edittype: 0,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '原材料检验数据',
  edittype: 0,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 0,
  filetype: 1,
  url: '',
}, {
  momitem: '其他受压元件原材料',
  edittype: 0,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '焊接材料',
  edittype: 0,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '焊接材料检验数据',
  edittype: 0,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 0,
  filetype: 1,
  url: '',
}, {
  momitem: '焊接',
  edittype: 0,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '焊缝无损探伤',
  edittype: 3,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '产品制造变更报告',
  edittype: 1,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '光谱检验',
  edittype: 0,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '热处理',
  edittype: 0,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '热处理自动记录曲线',
  edittype: 3,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 0,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '产品焊接试板力学性能及弯曲性能检验',
  edittype: 2,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '压力试验报告',
  edittype: 0,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '固定式压力容器使用证',
  edittype: 2,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 1,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '产品铭牌拓印件',
  edittype: 3,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 0,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
}, {
  momitem: '压力容器质量计划',
  edittype: 3,
  momfileid: '',
  username: '',
  createtime: '',
  hasfile: 0,
  filetype: 1,
  url: 'http://10.81.132.31:8080/webroot/decision/view/report?viewlet=104%252FCertificate%252F1.%25E8%25B4%25A8%25E9%2587%258F%25E8%25AF%2581%25E6%2598%258E%25E4%25B9%25A6%25E9%25A6%2596%25E9%25A1%25B5.cpt&ref_t=design&ref_c=e94d8ea0-0b4d-482a-9a5b-dae42e90b29b',
},]
const dataMap: { [momitem: string]: any } = {};

const tableChildData = ref<any[]>([]);//子表
// 表格选择
const selections = ref<any[]>([]);
// 表格点击
const clickRow = ref<any>();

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
  clickRow.value = null;
  let query = {
    startpage: isPagination.value.pageNumber,
    limitlength: isPagination.value.pageSize,
    ...formData,
  };
  // 如果formData.momprojectplan 是时间类型
  if (formData.momprojectplan instanceof Date) {
    query.momprojectplan = parseTime(formData.momprojectplan, '{y}-{m}-{d}')
  }
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/qualityCertificate/queryPartPlanList', query)
  tableData.value = res.data || [];
  isPagination.value.total = res.count || 0;
  tableChildData.value = [];
}

// 主表行点击
function selectChange(data: any[]) {
  selections.value = data || [];
}

//加载子表
function loadChildData(row: any) {
  if (!row) return;
  clickRow.value = row;
  $post('/api/dgmompt/dgmomgl/v1.0/qualityCertificate/queryDataList', { mompartorderplanid: row.id })
    .then((res: any) => {
      if (res.data.length > 0) {
        res.data.forEach((item: any) => {
          const ITEM = dataMap[item.momitem];
          if (ITEM) {
            Object.assign(ITEM, item);
          }
        });
      }
      childData.forEach((item: any) => {
        Object.assign(item, row);
        item.mompartorderplanid = row.id;
      });
      tableChildData.value = childData;
    });
}

/* ✨4.功能按钮函数 */

// 生成文件
function createFile(row: any) {
  if (row.qualitycertificateid) {
    CREATE.value.init(row, clickRow.value);
  } else {
    ElMessage.warning('请先上传文件');
  }
}
// 预览(查看)文件
function preview(row: any) {
  if (row.momfileid) {
    PREVIEW.value.init(row.momfileid);
  } else {
    ElMessage.warning('暂无文件');
  }
}
// 下载
function download(row: any) {
  if (row.momfileid) {
    const url = getAttachmentUrl(row.momfileid, 'mom-attachments');
    window.open(url);
  } else {
    ElMessage.warning('暂无文件');
  }
}

// 上传文件
function uploadFile(row: any) {
  UPLOAD.value.init(row, clickRow.value)
}

// 审批
function approval(row: any) {
  $post('/api/dgmompt/dgmomgl/v1.0/qualityCertificate/addQualityCertificateApproval', row)
    .then((res: any) => {
      ElMessage.success('发起成功');
      loadData();
    });
}

// 编辑
function openEdit(row: any) {
  if (row.edittype === 0) {

  } else if (row.edittype === 1) {
    // 表单
    EDIT.value.init(row);
  } else if (row.edittype === 2) {
    // 帆软表单
    FANRUAN.value.init(row.url + `?GH=${clickRow.value.momjobnumber}&BJH=${clickRow.value.mompartsdrawingnumber}`);
  } else if (row.edittype === 3) {
    // 上传文件
    UPLOAD.value.init(row);
  }
}

// 预览报表
function previewReport(row: any) {
  // 帆软表单
  FANRUAN.value.init(row.url + `?GH=${clickRow.value.momjobnumber}&BJH=${clickRow.value.mompartsdrawingnumber}`);
}

// 保存回调
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

/* ✨5.默认执行函数 */

onMounted(() => {
  loadData();
  childData.forEach((item: any) => {
    dataMap[item.momitem] = item;
  });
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
