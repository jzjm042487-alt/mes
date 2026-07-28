
<template>
  <el-dialog v-model="visible" title="标准工序模板" width="90%" top="3vh" :before-close="closeTip">
    <!-- 弹窗高度溢出页面请关闭 draggable -->
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 基础信息 -->
      <div class="table-header fx-b-c">
        <el-divider content-position="left" style="margin-right: 16px;">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
            <h4>模板基础信息</h4>
          </div>
        </el-divider>
        <span></span>
      </div>
      <el-row :gutter="15">
        <el-col :span="8" :lg="6">
          <el-form-item label-width="90px">
            <template #label> <span class="form-label">部件类型</span></template>
            <el-select v-model="formData.partVal" placeholder="" filterable>
              <el-option v-for="item in partOpt" :label="item.parttype" :value="item.id"></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8" :lg="6">
          <el-form-item label="零件类型：" label-width="90px">
            <template #label> <span class="form-label">零件类型</span></template>
            <el-select v-model="formData.componentVal" placeholder="" filterable>
              <el-option v-for="item in componentOpt" :label="item.componenttype" :value="item.componenttype"></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8" :lg="6">
          <el-form-item label="模板类型：" label-width="90px">
            <template #label> <span class="form-label">模板类型</span></template>
            <el-select v-model="formData.tempVal" placeholder="">
              <el-option v-for="item in tempOpt" :label="item.name" :value="item.id"></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8" :lg="6">
          <el-form-item label="模板名称：" label-width="90px">
            <template #label> <span class="form-label">模板名称</span></template>
            <el-input v-model="formData.tempName" placeholder="模板名称" style="max-width: 240px;"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="8" :lg="6">
          <el-form-item label="所属工厂：" label-width="90px">
            <template #label> <span class="form-label">所属工厂</span></template>
            <el-select v-model="formData.factoryId" placeholder="" @change="getProduction">
              <el-option v-for="item in factoryOpt" :label="item.momfactoryname" :value="item.momfactoryid"></el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12" :lg="10">
          <el-form-item label="备注：" label-width="90px">
            <el-input v-model="formData.momnotes" placeholder="备注" style="width: 300px;" type="textarea"></el-input>
          </el-form-item>
        </el-col>
      </el-row>
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <el-divider content-position="left" style="margin-right: 16px;margin-top: 0;">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-manage"><i class="f-icon f-icon-page-title-administer"></i></span>
            <h4>工序模板详情</h4>
          </div>
        </el-divider>
        <div class="fx fx-group" style="margin-top: -24px;">
          <el-button @click="addRow" type="primary" size="small">新 增</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :is-fill="true" :columns="(Columns as any)" :table-data="tableData">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #part_edit="{ row }">
          <el-select v-model="row.momprocess" placeholder="请选择工序" @change="(val: any) => { getRowData(val, row) }"
            value-key="momprocessid" filterable :disabled="productionBan">
            <el-option v-for="item in productionOpt" :label="item.momprocessname" :value="item"></el-option>
          </el-select>
        </template>
        <template #technology_slot="{ row }">
          <el-select v-model="row.momprocessparametername" placeholder="请选择工艺" clearable>
            <el-option v-for="item in technologyOpt" :label="item.name" :value="item.name"></el-option>
          </el-select>
        </template>
        <template #control_slot="{ row }">
          <el-select v-model="row.momneeddistributecontrol" placeholder="是否下发集控" clearable>
            <el-option label="是" value="1"></el-option>
            <el-option label="否" value="0"></el-option>
          </el-select>
        </template>
        <template #note_slot="{ row }">
          <el-input v-model="row.momnotes" placeholder="备注"></el-input>
        </template>
        <template #action="{ row, index }">
          <el-button type="danger" @click="remove(row, index)" size="small">删除</el-button>
        </template>
      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button @click="reset">取消</el-button>
        <el-button type="primary" @click="submit">
          确认
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { ElMessageBox, ElNotification, ElLoadingService } from 'element-plus';
import VTable from "@/components/table/index.vue";
import { computed, reactive, ref } from 'vue';
import { $get, $post } from '@/utils/request';


/* ✨1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit'): void,
}>()


/* ✨2.变量声明 */
let visible = ref(false);
//弹窗类型
let modalType = ref(0);
let formData = reactive<{ [x: string]: any }>({
  "id": '',//编辑时使用
  "partVal": '',// 部件类型
  "componentVal": '',// 零件类型
  "momnotes": '',// 备注
  "tempName": '',// 模板名称
  "tempVal": '',// 模板类型
  "factoryId": '',// 所属工厂
})
// 部件类型
let partOpt = ref<any[]>([]);
// 零件类型
let componentOpt = ref<any[]>([]);
// 模板类型
let tempOpt = ref<any[]>([
  { name: "总装工序模板", id: "0" },
  { name: "备料工序模板", id: "1" },
  { name: "质检工序模板", id: "2" },
]);
// 工厂
let factoryOpt = ref<any[]>();
// 工序
let productionBan = computed(() => {
  return !formData.factoryId
});
let productionOpt = ref<any[]>([]); //下拉选项
// 工艺
const technologyOpt = [
  { name: '左倒角' },
  { name: '左磨光' },
  { name: '左内镗' },
  { name: '左缩口' },
  { name: '右倒角' },
  { name: '右磨光' },
  { name: '右内镗' },
  { name: '右缩口' },
  { name: '机焊' },
  { name: '手氩' },
  { name: '弯管' },
  { name: '孔组件' },
  { name: '自动焊' },
  { name: '成排弯' },
];
// 表格
//空行
const EmptyRow = {
  momprocesscode: '',//工序编码
  momprocess: '',//工序名称
  momqualitypoint: '',//质检点
  momprocessparametername: '',//工艺参数
  momneeddistributecontrol:'0',
  momnotes: '',//备注
};
const Columns = [/* 字段 */
  {
    label: "工序编码",
    prop: "momprocesscode",
  },
  {
    label: "工序名称",
    prop: "momprocess",
    slot: "part_edit"
  },
  {
    label: "质检点",
    prop: "momqualitypoint",
    format: (...data: any) => {
      let val = data[2];
      if (val == '0') {
        return 'H'
      } else if (val == '1') {
        return 'W'
      }
      return val
    }
  },
  {
    label: "工艺参数",
    prop: "momprocessparametername",
    slot: "technology_slot"
  },  {
    label: "是否下发集控",
    prop: "momneeddistributecontrol",
    slot: "control_slot"
  },
  {
    label: "备注",
    prop: "momnotes",
    slot: "note_slot",
    width: 'auto'
  },
  {
    label: "操作",
    prop: "-",
    slot: 'action',
    fixed: "right",
  },
]
//数据
let tableData = ref<any[]>([]);


/* ✨4.功能按钮函数 */
// 增加
function addRow() {
  let obj = {};
  Object.assign(obj, EmptyRow)
  tableData.value.push(obj);
}
// 删除
function remove(row: any, index: number) {
  ElMessageBox.confirm('确认删除该行吗？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    tableData.value.splice(index, 1)
  })
}
//保存
function submit() {
  let msg: string = '';
  if (formData.partVal === '' || formData.tempName === '' || formData.tempVal === '' || formData.componentVal === '') {
    msg = '模板基础信息未填写完成';
  }
  else if (tableData.value.length === 0) {
    msg = `工序模板详情详情不能为空`
  } else {
    tableData.value.some((item: any, index: any) => {
      if (item.momprocess === '') {
        msg = `第${index + 1}行工序名称未填写`
        return true
      }
    })
  }
  if (msg) {
    ElNotification({
      title: '提示',
      message: msg,
      type: 'warning',
    })
    return;
  }

  let query: any = {
    process: {
      id: modalType.value === 1 ? formData.id : undefined,
      mompartcategory: formData.partVal,
      momcomponentcategory: formData.componentVal,
      momtemplatetype: formData.tempVal,
      momnotes: formData.momnotes,
      momprocesstemplatename: formData.tempName,
      momfactoryid: formData.factoryId,
    },
  };
  tableData.value.forEach((item: any, index: number) => { item.momserialnumber = index + 1 })
  query.processDetails = tableData.value;
  let URL = modalType.value === 1 ? 'saveModifyProcessData' : 'saveInsertProcessData';
  $post('/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/' + URL, query).then((res) => {
    if (res.status == 200) {
      ElNotification({
        type: 'success',
        message: "保存成功",
        title: "提示"
      })
      emit("submit");
      reset();
      visible.value = false;
    }
  });
}


/* ✨3.事件函数 */
// 初始化 
async function init(type: number, row: any) {
  modalType.value = type;
  let Serve = ElLoadingService({ text: "加载中，请稍候..." });
  // 获取部件类型、零件类型、工序
  if (type == 0) {
    Promise.all([
      $get('/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/getPartTypeData', {}).then((res) => { partOpt.value = res.data; }),
      $get('/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/getComponentTypeData', {}).then((res) => { componentOpt.value = res.data; }),
      $get('/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/getFactoryData', {}).then((res) => { factoryOpt.value = res.data; }),
    ]).then((res) => {
      addRow();
      visible.value = true;
      Serve.close();
    })
  } else if (type == 1 && row) {
    Promise.all([
      $get('/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/getPartTypeData', {}, false).then((res) => { partOpt.value = res.data; }),
      $get('/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/getComponentTypeData', {}, false).then((res) => { componentOpt.value = res.data; }),
      $get('/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/getFactoryData', {}, false).then((res) => { factoryOpt.value = res.data; }),
      $get('/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/modifyProcessData/' + row.id, {}, false).then((res) => {
        if (res.data) {
          formData.partVal = res.data.process.mompartcategory;
          formData.componentVal = res.data.process.momcomponentcategory;
          formData.tempVal = res.data.process.momtemplatetype;
          formData.momnotes = res.data.process.momnotes;
          formData.tempName = res.data.process.momprocesstemplatename;
          formData.id = res.data.process.id;
          formData.factoryId = res.data.process.momfactoryid;
          tableData.value = res.data.processDetails || [];
          tableData.value.forEach((item: any) => {
            item.momprocess = {
              momprocessid: item.momprocessid,
            }
          });
        }
      }),
      $get('/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/getProcessDetailData/' + row.momfactoryid, {}, false).then((res) => { productionOpt.value = res.data; })
    ]).then((res) => {
      visible.value = true;
      Serve.close();
    }
    )
  }
}
// 获取工序
async function getProduction(id: string) {
  tableData.value.forEach((item: any) => {
    item.momprocesscode = '';
    item.momqualitypoint = '';
    item.momprocess = '';
  });
  $get('/api/dgmompt/dgmomgl/v1.0/ProcessTemplate/getProcessDetailData/' + id, {}, false)
  .then((res) => { 
    productionOpt.value = res.data;
    if (res.data.length===0) {
      ElNotification.warning("此工厂无工序信息！")
    }
   })
}
// 获取行数据
function getRowData(val: any, row: any) {
  row.momqualitypoint = val.momqualitypoint;
  row.momprocesscode = val.momprocesscode;
  row.momprocessname = val.momprocessname;
  row.momprocessid = val.momprocessid;
}
// 关闭提示
function closeTip(done: Function) {
  ElMessageBox.confirm('内容尚未保存，确认关闭？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    reset();
    done();
  }).catch(() => { })
}
// 关闭
function reset() {
  tableData.value = [];
  for (const key in formData) {
    if (Object.prototype.hasOwnProperty.call(formData, key)) {
      formData[key] = '';
    }
  }
  visible.value = false;
}


/* ✨4.默认执行函数 */
defineExpose({
  init,
})
</script>
<style scoped>
.form-label::after {
  content: "*";
  color: red;
  margin-left: 2px;
}
</style>