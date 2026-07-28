<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <!-- 日期选择 -->
        <template #time_range>
          <el-date-picker v-model="formData.TimeRanges" type="daterange" unlink-panels range-separator="到"
            start-placeholder="开始日期" end-placeholder="结束日期" :shortcuts="shortcuts" @change="getPartJobOpt" />
        </template>
        <!-- 工号、部件图号 -->
        <template #job_part>
          <el-select v-model="formData.ssbjid" placeholder="请选择" filterable clearable multiple value-key="bjinfo"
            :loading="partJobLoading">
            <el-option v-for="item in partJobOpt" :key="item.bjinfo" :value="item" :label="item.bjinfo">
              {{ item.bjinfo }}
            </el-option>
          </el-select>
        </template>
        <!-- 文件号 -->
        <template #file_number>
          <el-select v-model="formData.momfilenumbers" placeholder="" clearable>
            <el-option label="无" :value="0"></el-option>
            <el-option label="有" :value="1"></el-option>
          </el-select>
        </template>
        <!-- 工艺路线 -->
        <template #slot_routeline>
          <div class="fx">
            <el-switch v-model="formData.routeline_type" active-text="排除" inactive-text="包含" inactive-color="#409eff"
              active-color="#999999" inline-prompt></el-switch>
            <el-input v-model="formData.routeline" placeholder=""></el-input>
          </div>
        </template>
        <!-- 零件名称 -->
         <template #slot_compname>
          <el-input v-model="formData.compname" placeholder="请输入零件名称"></el-input>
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
          <h4>数据列表</h4>
        </div>
        <div class="fx fx-group">
          <el-button type="primary" @click="generateRouteline" size="small" >生成工艺路线</el-button>
          <el-button type="primary" @click="triggerScrollPlan" size="small" >二次触发滚动计划</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable isType="default" :columns="(Columns as any)" :table-data="tableData" :small="true"
        @selection-change="selectChange">
        <!-- 文件号 -->
        <template #file_number='{ row }'>
          <el-input v-model="row.momnewfilenumbers" placeholder="请输入文件号" clearable @blur="saveFileNumber(row)">
          </el-input>
        </template>
        <!-- 零件类型下拉框 -->
        <template #file_type='{ row }'>
          <el-select v-model="row.momby9" placeholder="请选择" @change="fileTypeChange(row)">
            <el-option label="自制件" :value="'0'"></el-option>
            <el-option label="借用件" :value="'1'"></el-option>
            <el-option label="标准件" :value="'2'"></el-option>
          </el-select>
        </template>
      </VTable>
    </main>

    <!-- 弹窗等 -->
     <!-- 弹窗修改零件类型 -->
      <el-dialog title="修改零件类型" v-model="dialogVisible" width="30%">
        <el-select v-model="clickRow.momby9" placeholder="请选择">
          <el-option label="自制件" :value="'0'"></el-option>
          <el-option label="借用件" :value="'1'"></el-option>
          <el-option label="标准件" :value="'2'"></el-option>
        </el-select>
        <template #footer>
          <el-button type="primary" @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="confirmFileTypeChange">确定</el-button>
        </template>
      </el-dialog>
    <footer>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { parseTime, shortcuts } from "@/utils/tool";
import { ElMessageBox, ElNotification } from "element-plus";

/* 1.特殊属性 */

// 筛选表单字段
const fieldConf = [{
  prop: "momendtime",
  label: "计划月度",
  slot: "time_range",
  span: 8
}, {
  prop: "momJobNumber",
  label: "部件信息",
  slot: "job_part",
  span: 16
}, {
  prop: "routeline",
  label: "工艺路线",
  slot: "slot_routeline",
}, {
  prop: "momfilenumbers",
  label: "有无文件号",
  slot: "file_number",
}, {
  label: "零件名称",
  prop: "compname ",
  slot: "slot_compname",
},]
// 表格字段配置
const Columns = [{
  label: "所属部件juid",
  prop: "ssbjguid",
}, {
  label: "部件图号",
  prop: "ssbjdh",
}, {
  label: "部件版本",
  prop: "momversionnumber",
  width: 90,
}, {
  label: "零件图号",
  prop: "drawing",
}, {
  label: "零件名称",
  prop: "compname",
}, {
  label: "工艺序号",
  prop: "seqno",
  width: 90,
}, {
  label: "工艺路线",
  prop: "routeline",
}, {
  label: "零件类型",
  prop: "momby9",
  slot: "file_type",
}, {
  label: "当前文件号",
  prop: "momfilenumbers",
  width: 150,
}, {
  label: "新文件号",
  prop: "momnewfilenumbers",
  slot: "file_number",
},
]

/* 2.变量声明 */
// 弹窗修改零件类型
const dialogVisible = ref(false);
const clickRow = ref<any>({});

// 表单值
let formData = reactive<any>({
  ssbjid: [],//接长计划id
  TimeRanges: [null, null],//开始-结束日期
  momfilenumbers: 0,//是否有文件号
  routeline: "外购",//工艺路线
  routeline_type: true,//工艺路线筛选类型
  compname: "",//零件名称
})
let tableData = ref([]);//表格
let selection = ref<any[]>([]);

const partJobLoading = ref(false);//部件、工号列表加载中
const partJobOpt = ref<any[]>([]);//部件、工号列表


/* 3.事件函数 */

//加载数据
async function loadData() {
  let query: any = { ssbjid: formData.ssbjid.map((v: { ssbjid: any; }) => v.ssbjid).join(',') };
  if (!formData.ssbjid || formData.ssbjid.length == 0) {
    ElNotification.warning({ title: '提示', message: '请选择部件信息！' });
    return;
  }

  let res = await $post('/api/dgmompt/dgmomgl/v1.0/mom/BomController/findprocessRouteList', query);
  if (res.code == 200) {
    tableData.value = res.data || [];
    tableData.value = tableData.value.filter((item: any) => {
      let flag1 = false, flag2 = false, flag3 = true;
      let flag = item.routeline && item.routeline.includes(formData.routeline);// 包含工艺路线
      flag3 = !(item.drawing && item.drawing.includes("MX"));// 包含零件名称
      if (formData.routeline === "") {
        flag1 = true;
      } else if (formData.routeline_type) {
        // 排除工艺路线
        flag1 = !flag;
      } else {
        // 包含工艺路线
        flag1 = flag;
      }
      if (formData.momfilenumbers === "") {
        flag2 = true;
      } else if (formData.momfilenumbers == 0) {
        flag2 = !item.momfilenumbers;
      } else if (formData.momfilenumbers == 1) {
        flag2 = item.momfilenumbers;
      }
      item.momnewfilenumbers = "";
      item.disabled = false;
      item.fileType = item.momby9;
      return flag1 && flag2 && flag3;
    });
  }
}
// 查询工号部件号列表
function getPartJobOpt() {
  partJobOpt.value = [];
  partJobLoading.value = true;
  $post("/api/dgmompt/dgmomgl/v1.0/mom/BomController/findBjddList", {
    momprojectplanstart: parseTime(formData.TimeRanges[0], '{y}-{m}-{d}'),
    momprojectplanend: parseTime(formData.TimeRanges[1], '{y}-{m}-{d}')
  }, false).then((res: any) => {
    partJobOpt.value = res.data || [];
    partJobLoading.value = false;
  });
}

// 修改零件类型
function fileTypeChange(row: any) {
  row.disabled = true;
  ElMessageBox.confirm('是否修改零件类型？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    $post('/api/dgmompt/dgmomgl/v1.0/mom/BomController/updateBomLjLb', row, false).then((res: any) => {
      ElNotification.success({ title: '提示', message: '操作成功！' });
      row.disabled = false;
      row.fileType = row.momby9;
    });
  }).catch(() => {
    row.momby9 = row.fileType;
    row.disabled = false;
  });
}

// 确认修改零件类型
function confirmFileTypeChange() {
  dialogVisible.value = false;
  $post('/api/dgmompt/dgmomgl/v1.0/mom/BomController/updateBomLjLb', clickRow.value, false).then((res: any) => {
    ElNotification.success({ title: '提示', message: '操作成功！' });
    clickRow.value.fileType = clickRow.value.momby9;
  });
}

// 保存文件号
function saveFileNumber(row: any) {
  row.disabled = true;
  if (row.momnewfilenumbers) {
    $post('/api/dgmompt/dgmomgl/v1.0/mom/BomController/updateProcessRoutList', [{
      ...row,
      id: row.id,
      momnewfilenumbers: row.momnewfilenumbers,
    }], false).then((res: any) => {
      ElNotification.success({ title: '提示', message: '保存成功！' });
      dialogVisible.value = true;
      clickRow.value = row;
      row.momfilenumbers = row.momnewfilenumbers;
      row.momnewfilenumbers = "";
      row.disabled = false;
    });
  }
}

// 生成工艺路线
function generateRouteline() { 
  if (!formData.ssbjid || formData.ssbjid.length == 0) {
    ElNotification.warning({ title: '提示', message: '请选择部件信息！' });
    return;
  }
  $post("/api/dgmompt/dgmomgl/v1.0/mom/BomController/createProcessRoute", formData.ssbjid.map((v: any) => v.bjinfo))
    .then((res: any) => {
      ElNotification.success({ title: '提示', message: '生成工艺路线成功！' });
  })
}

// 触发滚动计划
function triggerScrollPlan() {
  if (!formData.ssbjid || formData.ssbjid.length == 0) {
    ElNotification.warning({ title: '提示', message: '请选择部件信息！' });
    return;
  }
  $post("/api/dgmompt/dgmomgl/v1.0/mom/BomController/createScrollPlanTwo", formData.ssbjid.map((v: any) => v.bjinfo))
    .then((res: any) => {
      ElNotification.success({ title: '提示', message: '触发滚动计划成功！' });
    })

}

/* 4.功能按钮函数 */

async function submitForm() {
  loadData();
}
// 选择结果
function selectChange(arr: Array<any>) {
  selection.value = arr;
}


/* 5.默认执行函数 */

onMounted(() => {
  const end = new Date()
  const start = new Date()
  start.setTime(start.getTime() - 3600 * 1000 * 24 * 30)
  formData.TimeRanges = [start, end];
  getPartJobOpt();
})
</script>

<style scoped>
.header-search {
  box-shadow: var(--el-box-shadow-light);
}
</style>
