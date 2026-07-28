<template>
  <el-dialog v-model="visible" title="编辑" draggable :append-to-body="false" top="4vh" :before-close="reset"
    width="85%">
    <!-- 主体表格 -->
    <el-divider style="margin-top: 0;"></el-divider>

    <div class="edit-table fx-col">
      <!-- 搜索栏 -->
      <el-form :model="formData" ref="FORM" label-width="100px" inline class="fx-s-c fx-warp" label-suffix=":">
        <el-form-item label="工号" prop="momjobnumber">
          <span>{{ formData.momjobnumber }}</span>
        </el-form-item>
        <el-form-item label="项目名称" prop="momprojectname">
          <span>{{ formData.momprojectname }}</span>
        </el-form-item>
        <el-form-item label="部件图号" prop="mompartsdrawingnumber">
          <span>{{ formData.mompartsdrawingnumber }}</span>
        </el-form-item>
        <el-form-item label="质检类型" prop="qcTaskType">
          <el-select filterable v-model="formData.qcTaskType" clearable placeholder="质检类型">
            <el-option label="专检" value="2"></el-option>
            <!-- <el-option label="自检" value="3"></el-option> -->
            <el-option label="首检" value="4"></el-option>
            <el-option label="抽检" value="5"></el-option>
            <!-- <el-option label="互检" value="6"></el-option> -->
          </el-select>
        </el-form-item>
        <el-form-item label="表单名称" prop="qcFormTemplateId">
          <el-select style="width: 200px" @change="getStandard" filterable v-model="formData.qcFormTemplateId" clearable
            placeholder="表单名称">
            <el-option v-for="item in FormOpt" :key="item.id" :label="item.name" :value="item.id">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="技术要求" prop="actualStandard">
          <el-select style="width: 200px" @change="" filterable v-model="formData.actualStandard" clearable multiple
            placeholder="技术要求">
            <el-option v-for="item in StandardOpt" :key="item.id" :label="item.qcStandardName" :value="item">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="数据模版" prop="actualStandard">
          <el-select style="width: 200px" @change="" filterable v-model="formData.tempId" clearable multiple
            placeholder="数据模版">
            <el-option v-for="item in TempOpt" :key="item.id" :label="item.qcStandardName" :value="item">
            </el-option>
          </el-select>
        </el-form-item>
      </el-form>

      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
          <h4>明细</h4>
        </div>
        <div class="fx fx-group">
          <el-button @click="createForm" type="primary">生 成</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="Columns" :table-data="tableData" is-type="default">
        <template #notes_slot="{ row, index }">
          <div v-if="row.dynamicValue == 1">
            <el-select v-model="row.resultSetsNum" filterable clearable @visible-change="dynamicValue_change(row)"
              style="width: 90%;" placeholder="请选择">
              <el-option v-for="(items) in row.defaultValue3" :label="items" :value="items"></el-option>
            </el-select>
          </div>
          <div v-else>
            <!-- 文本输入框 -->
            <div v-if="row.qcType == 3 && row.moduleType == 1">
              <el-input style="width: 80%; margin-right: 10px" size="small" type="text"
                v-for="(item, index) in row.resultSetsNum" :key="index" v-model="item.value"
                placeholder="请输入"></el-input>
            </div>
            <div v-if="row.qcType == 2 && row.moduleType == 1">
              <el-input style="width: 80%; margin-right: 10px" size="small" type="text"
                v-for="(item, index) in row.resultSetsNum" :key="index" v-model="item.value"
                placeholder="请输入"></el-input>
            </div>
            <!-- 数字输入框 没有小数点 -->
            <div v-if="row.qcType == 3 && row.moduleType == 2">
              <!-- <el-input style="width:80px;margin-right:10px"    v-for="(item,index) in row.resultSetsNum" :key="index" oninput="value=value.replace(/[^0-9]/g,'')"  v-model="item.value"  placeholder="请输入"></el-input> -->
              <el-input style="width: 80%; margin-right: 10px" v-for="(item, index) in row.resultSetsNum" :key="index"
                type="number" v-model="item.value" placeholder="请输入"></el-input>
            </div>
            <!-- 数字输入框 有数点 -->
            <div v-if="row.qcType == 2 && row.moduleType == 2">
              <el-input style="width: 80%; margin-right: 10px" v-for="(item, index) in row.resultSetsNum" :key="index"
                type="number" v-model="item.value" placeholder="请输入"></el-input>
            </div>
            <!-- 单选按钮 -->
            <div v-if="
              row.moduleType == 3 &&
              row.itemValue.length > 0
            ">
              <el-radio v-model="row.defaultValue" size="mini" :label="item" v-for="(item, index) in row.itemValue"
                :key="index"></el-radio>
            </div>
            <!-- 多选按钮 -->
            <div v-if="row.moduleType == 4 && row.itemValue.length > 0">
              <div v-if="row.downBoxDisplay == false">
                <el-checkbox-group v-model="row.defaultValue">
                  <el-checkbox v-for="(item, index) in row.itemValue" :key="index" :label="item"></el-checkbox>
                </el-checkbox-group>
              </div>
              <div v-else>
                <el-select style="width: 100%" multiple v-model="row.defaultValue" clearable size="mini"
                  placeholder="请选择">
                  <el-option v-for="(item, index) in row.itemValue" :key="index" :label="item"
                    :value="item"></el-option>
                </el-select>
              </div>
            </div>
            <!-- 文件上传 multiple  :on-exceed="handleExceed" v-if="row.moduleType==5"-->
            <div v-if="row.moduleType == 5" @click="setRowIndex(index)">
              <div v-if="row.defaultValue.length < 1">
                <el-upload action :limit="1" ref="rawmateriauploadref" :show-file-list="false"
                  :http-request="UploadImage" :file-list="fileListyuancail">
                  <el-button class="btn" size="small">点击上传</el-button>
                </el-upload>
              </div>
              <div v-else>
                <div v-for="(itemimg, index) in row.defaultValue" :key="index">
                  <el-button class="btn" size="mini" @click="img_change(itemimg, index, 1)">预览</el-button>
                  <el-button class="btn" size="mini" @click="img_change(itemimg, index, 2)">删除</el-button>
                </div>
              </div>
            </div>
          </div>
        </template>
        <template #remark_slot="{ row }">
          <el-input v-model="row.momIsNewManufacturer" placeholder="备注"></el-input>
        </template>
      </VTable>
    </div>
    <template #footer>
      <pdfPreview ref="PREVIEW"></pdfPreview>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="submit">保 存</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { reactive, ref } from 'vue';
import { filterParmsFormat, getTheme, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import { $delete, $get, $post, } from '@/utils/request';
import VTable from "@/components/table/index.vue";
import { ElMessage, ElNotification, } from 'element-plus';
import pdfPreview from '@/components/file/preview.vue';

/* ✨ 1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit'): void,
}>();

const inputType = ['','字符串输入框','数字输入框','单选按钮','多选按钮','文件上传']
// 表格配置
const Columns = [
  {
    label: "项次分组",
    prop: "groupName",
  }, {
    label: "项次名称",
    prop: "name",
  }, {
    label: "项次分类",
    prop: "qcType",
    format: (row: any) => { return row.qcType == 1 ? '定性':(row.qcType == 2?'定量':'自定义') },
  }, {
    label: "控件类型",
    prop: "moduleType",
    format: (row: any) => { return inputType[row.moduleType]}
  }, {
    label: "控件值",
    prop: "itemValue2",
  }, {
    label: "技术要求",
    prop: "momProportion",
  }, {
    label: "实测值",
    prop: "notes",
    slot: "notes_slot"
  }, {
    label: "结论",
    prop: "hasConclusion",
    format: (row: any) => { return row.hasConclusion == 1 ? '合格':'不合格' },
  }, {
    label: "备注",
    prop: "remark",
    width: 100,
    slot: "remark_slot",
  },
]
const rawmateriauploadref = ref<any>();
const PREVIEW = ref<any>();
/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
const modelType = ref(0); // 0新增 1编辑
// 头部
const FORM = ref<any>();
const formData = reactive<any>({
  momjobnumber: "",//工号
  mompartsdrawingnumber: "",//部件图号
  momprojectname: "",//项目名称
  qcTaskType: "2",//质检类型
  qcFormTemplateId: "",//表单名称
  actualStandard: [], //技术要求
  qcStandardId: '',  //检验标准ID
  dispatchOrderId: '',  //派工单ID
  tempId: '', // 模板id
})

const TempOpt = ref<any[]>([]); // 表单模板列表
const FormOpt = ref<any[]>([]); // 表单列表
const StandardOpt = ref<any[]>([]); // 检验标准列表

const clickRowIndex = ref<number>(0); // 点击行索引
const fileListyuancail = ref<any[]>([]); // 上传图片列表
const Datatemplate_data = ref<any[]>([]); // 表单数据

//数据
const tableData = ref<any[]>([]);

/* ✨ 3.功能按钮函数 */
// 初始化
function init(data: any) {
  // 修改
  Object.assign(formData, data);
  modelType.value = data.momitem === '产品制造变更报告' ? 1 : 0;
  getTempOpt();
  visible.value = true;
}

// 提交
function submit() {
  $post('/api/dgmompt/dgmomgl/v1.0/inspectionDocument/addInspectionDocument', formData)
    .then(res => {
      ElNotification.success({ message: '保存成功' });
      emit('submit');
      reset();
    })
}

// 生成表单
function createForm() {
  let body = {
    dispatchOrderId: formData.dispatchOrderId,
    qcFormTemplateId: formData.qcFormTemplateId,
    qcTaskType: formData.qcTaskType,
    qcStandardId: formData.qcStandardId,
    actualStandardId: formData.actualStandard.map((v: any) => v.id).join(','),
    actualStandardName: formData.actualStandard.map((v: any) => v.qcStandardName).join(','),
  }
  // 查询任务id
  $post('/api/dgmompt/dgmomgl/v1.0/qc/projectModeling/createWeldQcTask', body, false).then(res => {
    formData.taskid = res;
  });
  // 查询模板
  $post('/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcDataTemplate', {
    qcFormTemplateId: formData.qcFormTemplateId,
    qcStandardId: formData.qcStandardId,
  }).then(res => {
    TempOpt.value = res || [];
    if (TempOpt.value.length > 0) {
      formData.tempId = TempOpt.value[0].id;
      // 查询列表
      $get(`/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQdtDefaultById/${formData.tempId}`).then(res => {
        tableData.value = res.qcItemVoList;
      });
    }
  });
}

/* ✨ 4.事件函数 */

// 获取表单模板列表
function getTempOpt() {
  let data = [{ filed: 'momWorkshopId', value: formData.momworkshopld, compare: 0 },
  { filed: 'performType', value: 1, compare: 0 }];
  $post("/api/dgmompt/dgmomgl/v1.0/qcformtemplatelist_frm/extension/filter",
    filterParmsFormat(data)).then((res) => {
      FormOpt.value = res.returnValue.result;
    });
}
// 获取检验标准
function getStandard(val: string) {
  $get("/api/dgmompt/dgmomgl/v1.0/qc/qcFormTemplate/queryQcFormTempldateById/" + val,).then(res => {
    let arr: any[] = [];
    res.qcStandardMains.forEach((item: any) => {
      if (item.qtQsDetails && item.qtQsDetails.length > 0) {
        arr = arr.concat(item.qtQsDetails)
      }
    })
    if (arr.length > 0) {
      formData.qcStandardId = arr[0].qcStandardId
    }
    StandardOpt.value = arr;
  });
}

// 触发动态表单的时候
function dynamicValue_change(row: any) {

}
// 设置点击行序号
const setRowIndex = (index: number) => {
  clickRowIndex.value = index;
}

//上传图片按钮
function UploadImage(file: any) {
  let name = file.file.name.split('.')
  const types = name[name.length - 1]; //获取文件后缀
  const fileType = ["jpg", "png", "jpeg", "tiff"].some((item) => item === types);
  if (!fileType) {
    ElMessage.error("格式错误！请重新选择png,jpg,jpeg,tiff格式的图片");
    fileListyuancail.value = []; //清空数据
    return;
  }
  uploadimg(file)
}

function uploadimg(file: any) {
  const formData = new FormData()
  formData.append('files', file.file)
  $post('/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload', formData, {},
    {
      headers: { //头部参数
        'Content-Type': 'multipart/form-data'
        // header('Access-Control-Allow-Origin:*')
      }
    }).then((res) => { //请求成功
      fileListyuancail.value = []; //清空数据
      rawmateriauploadref.value.clearFiles(); //清空上传列表
      if (res.status == 200) {
        Datatemplate_data.value[clickRowIndex.value].defaultValue.push(res.data)
        ElMessage.success('文件上传成功！');
      }
    })

}
// 图片操作事件 1预览  2删除
function img_change(id: string, index: any, type: any) {
  if (type == 1) {
    const imageUrl = 'http://' + location.host + '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/' + id
    if (imageUrl) {
      PREVIEW.value.init(imageUrl);
    } else {
      ElMessage.warning('暂无文件');
    }
  } else {
    $delete("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" + id).then((res) => {
      Datatemplate_data.value[clickRowIndex.value].defaultValue.splice(index, 1)
      ElMessage.success('文件删除成功');
    });
  }
}

/* ✨ 5.默认执行函数 */

// 关闭
function reset() {
  tableData.value = [];
  fileListyuancail.value = [];
  clickRowIndex.value = 0;
  FORM.value.resetFields();
  visible.value = false;
}

defineExpose({
  init,
})
</script>
<style scoped>
.table-box {
  height: 400px;
}

.table-header {
  padding-top: 0;
}

.out-border {
  padding: 10px;
  margin-bottom: 16px;
}
</style>