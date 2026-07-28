<template>
  <el-dialog v-model="visible" :title="modelType === 0 ? '新增' : '编辑' " draggable :append-to-body="false" width="90%" :before-close="closeTip"
    top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>参数填写</h4>
        </div>
      </div>
      <el-form :model="formData" :rules="rules" ref="FORM" label-width="100px" inline>
        <div class="fx-s-c">
          <el-form-item label="标书号" prop="momBidNumber">
            <el-input v-model="formData.momBidNumber" placeholder="请输入"></el-input>
          </el-form-item>
          <el-form-item label="中标通知书总金额" prop="momTotalAmount" label-width="150px">
            <el-input v-model="formData.momTotalAmount" type="number" placeholder="请输入"></el-input>
          </el-form-item>
          <el-form-item label="预算金额" prop="momBudgetAmount">
            <el-input v-model="formData.momBudgetAmount" type="number" placeholder="请输入"></el-input>
          </el-form-item>
          <el-form-item label="定标金额" prop="momFixedAmount">
            <el-input v-model="formData.momFixedAmount" type="number" placeholder="请输入"></el-input>
          </el-form-item>
        </div>
      </el-form>
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
          <h4>明细</h4>
        </div>
        <div class="fx fx-group">
          <el-button @click="addRow" type="primary" size="small">新增行</el-button>
          <el-button type="danger" @click="removeRow" size="small" :disabled="delBtnAble">删除行</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="Columns" :table-data="tableData" @selection-change="selectChange" is-type="default">
        <template #Manufacturer_slot="{ row }">
          <el-input v-model="row.momManufacturer" placeholder="承制厂商"></el-input>
        </template>
        <template #PipeBend_slot="{ row }"> 
          <el-input v-model="row.momWinningBidAmount" placeholder="中标通知书金额" type="number"></el-input>
        </template>
        <template #Proportion_slot="{ row }">
          <el-input v-model="row.momProportion" placeholder="比例" type="number"></el-input>
        </template>
        <template #IsNewManufacturer_slot="{ row }">
          <el-switch v-model="row.momIsNewManufacturer" active-color="#13ce66" inactive-color="#999999"
            active-text="是" inactive-text="否" active-value="1" inactive-value="0" inline-prompt></el-switch>
        </template>
      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="Save">保 存</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { computed, reactive, ref } from 'vue';
import { getTheme, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VTable from "@/components/table/index.vue";
import { $get, $post, } from '@/utils/request';
import { ElMessageBox, ElNotification, } from 'element-plus';

/* ✨ 1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit'): void,
}>()

const delBtnAble = computed(() => {
  return selections.value.length === 0;
})
/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
const modelType = ref(0); // 0新增 1编辑
// 头部
const FORM = ref<any>();
const formData = reactive<any>({
  "momBidNumber": "",
  "momTotalAmount": "",
  "momBudgetAmount": "",
  "momFixedAmount": "",
})
const rules = {
  momBidNumber: {
    required: true,
    message: '标书号必填',
    trigger: 'blur',
  },
  momTotalAmount: [{
    required: true,
    message: '中标通知书总金额必填',
    trigger: 'blur',
  },{
    validator: function (rule: any, value: string, callback: Function) {
      if (value == '0') {
        callback(new Error('只能输入大于零的数'));
      } else {
        callback();
      }
    }, message: '只能输入大于零的数', trigger: 'change'
  },],
  momBudgetAmount: [{
    validator: function (rule: any, value: string, callback: Function) {
      if (value == '0') {
        callback(new Error('只能输入大于零的数'));
      } else {
        callback();
      }
    }, message: '只能输入大于零的数', trigger: 'change'
  },],
  momFixedAmount: [{
    validator: function (rule: any, value: string, callback: Function) {
      if (value == '0') {
        callback(new Error('只能输入大于零的数'));
      } else {
        callback();
      }
    }, message: '只能输入大于零的数', trigger: 'change'
  },],
}
const Columns = [
  {
    label: "承制厂商",
    prop: "momManufacturer",
    slot: "Manufacturer_slot",
  }, {
    label: "中标通知书金额",
    prop: "momWinningBidAmount",
    slot: "PipeBend_slot",
  }, {
    label: "比例",
    prop: "momProportion",
    width: 100,
    slot: "Proportion_slot",
  }, {
    label: "新增供货方",
    prop: "momIsNewManufacturer",
    width: 100,
    slot: "IsNewManufacturer_slot",
  }, 
]
//数据
let tableData = ref<any[]>([]);
// 表格选择
let selections = ref<any[]>([]);

/* ✨ 3.功能按钮函数 */
// 初始化
function init(data: any) {
  if (data) {
    modelType.value = 1;
    Object.assign(formData, data);
    //加载子表
    return $post('/api/dgmompt/dgmomgl/v1.0/bidConfigureService/queryBsMxData', { 
      id: data.id,
    }).then((res: any) => {
      tableData.value = res.data;
      visible.value = true;
    });
  } else {
    modelType.value === 0;
    visible.value = true;
  }
}

// 保存
function Save() {
  FORM.value.validate((valid: boolean) => {
    if (valid) {
      if (modelType.value === 0) {
        $post('/api/dgmompt/dgmomgl/v1.0/bidConfigureService/saveBsData', { ...formData, details: tableData.value })
          .then(res => {
            ElNotification.success({ message: '保存成功' });
            emit('submit');
            reset();
          })
      } else {
        $post('/api/dgmompt/dgmomgl/v1.0/bidConfigureService/updateBsData', { ...formData, details: tableData.value })
          .then(res => {
            ElNotification.success({ message: '修改成功' });
            emit('submit');
            reset();
          })
      }
    }
  })
}

// 新增行
function addRow() { 
  tableData.value.push({
    "momManufacturer": "",
    "momWinningBidAmount": "",
    "momProportion": "",
    "momIsNewManufacturer": "0",
  });
}
// 删除行
function removeRow() {
  ElMessageBox.confirm('确认删除选中行吗？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => { 
    const editarr = selections.value.filter((item) => item.id);
    if (editarr.length > 0) {
      const ids = selections.value.map((item: any) => item.id);
      $get(`/api/dgmompt/dgmomgl/v1.0/bidConfigureService/deleteBsMxData/${ids}`, { }).then(() => {
        ElNotification({
          title: '成功',
          message: '删除成功',
          type: 'success',
          duration: 2000,
        });
        tableData.value = tableData.value.filter((item, index) => {
          return !selections.value.includes(item);
        });
      });
    } else {
      ElNotification.success('删除成功');
      tableData.value = tableData.value.filter((item, index) => {
        return !selections.value.includes(item);
      });
    }
  })
}
/* ✨ 4.事件函数 */
// 行点击
function selectChange(data: any[]) {
  selections.value = data || [];
}

/* ✨ 5.默认执行函数 */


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
  FORM.value.resetFields();
  formData.momPartDrawNo = "";
  tableData.value = [];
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
</style>