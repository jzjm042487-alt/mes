<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #material_slot>
          <el-select v-model="formData.plate_texture_val" placeholder="材质" clearable filterable @change="getThicknessOptions"
          value-key="id" @clear="clearThickness">
            <el-option v-for="item in materialOptions" :label="item.plateTexture" :value="item"></el-option>
          </el-select>
        </template>
        <template #thickness_slot>
          <el-select v-model="formData.plate_thickness" placeholder="请先选择材质" clearable filterable>
            <el-option v-for="item in thicknessOptions" :label="item.label" :value="item.value"></el-option>
          </el-select>
        </template>
      </VForm>
    </nav>

    <!-- 主体表格 -->
    <main class="main-table fx-col fx-fill">
      <div class="col-table-item fx-col" v-drag="'bottom'">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <h4>原材料</h4>
          </div>
        </div>
        <!-- 表格主体 -->
        <VTable :columns="(materialColumns as any)" :table-data="materialData" :row-click="loadMaterialDetail"
          :small="true" is-type="radio">
          <!-- 备注字段插槽 -->
          <template #remark_slot="{ row }">
            <el-input v-model="row.plate_location" placeholder="请输入备注" size="small" clearable
              @change="(val:string) => { updateRemark(row,val)}"></el-input>
          </template>
        </VTable>
      </div>

      <div class="col-table-item fx-col fx-fill">
        <!-- 表头功能栏 -->
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <h4>材料使用详情</h4>
          </div>
        </div>
        <VTable :columns="(detailColumns as any)" :table-data="detailData" :small="true" is-type="default">
          <!-- 操作按钮插槽 -->
          <template #action_slot="{ row }">
            <el-button type="primary" size="small" @click="openOccupyModal(row)">占用</el-button>
            <el-button type="success" size="small" @click="openReleaseModal(row)">释放</el-button>
          </template>
          <!-- CAD文件链接 -->
          <template #cad_link_slot="{ row }">
            <a :href="row.fileCad" target="_blank" v-if="row.fileCad">查看CAD</a>
            <span v-else>-</span>
          </template>
        </VTable>
      </div>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <el-dialog v-model="dialogVisible" :title="dialogTitle" width="400px">
        <el-form :model="dialogForm" label-position="top" :rules="dialogRules" ref="dialogFormRef">
          <el-form-item label="操作数量" prop="quantity">
            <el-input-number v-model="dialogForm.quantity" :min="1" :max="dialogMaxQuantity" placeholder="请输入数量"
              style="width: 100%;"></el-input-number>
          </el-form-item>
        </el-form>
        <template #footer>
          <span class="dialog-footer">
            <el-button @click="dialogVisible = false">取消</el-button>
            <el-button type="primary" @click="submitDialog">确定</el-button>
          </span>
        </template>
      </el-dialog>
    </footer>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, onMounted } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post} from "@/utils/request";
import { ElMessage } from "element-plus";

/* ✨1.特殊属性 */
const dialogFormRef = ref();
// 筛选表单字段
const fieldConf = [{
  prop: "plate_texture",
  label: "材质",
  slot: "material_slot"
}, {
  prop: "plate_thickness",
  label: "厚度",
  slot: "thickness_slot"
}]

// 表单值
const formData = reactive({
  plate_texture_val: "",
  plate_texture: '',
  plate_thickness: '',
})

// 材质和厚度选项
const materialOptions = ref<any[]>([]);
const thicknessOptions = ref<any[]>([]);

// 原材料表格字段配置
const materialColumns = [
  {
    label: "总数",
    prop: "total",
  }, {
    label: "可用数量",
    prop: "useNumber",
  }, {
    label: "占用数量",
    prop: "occNumber",
  }, {
    label: "长度",
    prop: "plate_length",
  }, {
    label: "宽度",
    prop: "plate_width",
  }, {
    label: "厚度",
    prop: "plate_thickness",
  }, {
    label: "材质",
    prop: "plate_texture",
  }, {
    label: "备注",
    prop: "plate_location",
    slot: "remark_slot"
  },
]

// 材料使用详情表格字段配置
const detailColumns = [
  {
    label: "长度",
    prop: "plate_length",
  }, {
    label: "宽度",
    prop: "plate_width",
  }, {
    label: "厚度",
    prop: "plate_thickness",
  }, {
    label: "材质",
    prop: "plate_texture",
  }, {
    label: "取样口1距离钢板南边的距离",
    prop: "sampling_gap1",
  }, {
    label: "取样口1检查长度",
    prop: "sampling_length1",
  }, {
    label: "取样口1检查宽度",
    prop: "sampling_width1",
  }, {
    label: "取样口1位置",
    prop: "sampling_position1", //0=无取样，1=东侧，2=西侧
    format: (row: any) => {
      if (row.sampling_position1 === '0') {
        return '无取样';
      } else if (row.sampling_position1 === '1') {
        return '东侧';
      } else if (row.sampling_position1 === '2') {
        return '西侧';
      }
    },
  }, {
    label: "取样口2距离钢板南边的距离",
    prop: "sampling_gap2",
  }, {
    label: "取样口2检查长度",
    prop: "sampling_length2",
  }, {
    label: "取样口2检查宽度",
    prop: "sampling_width2",
  }, {
    label: "取样口2位置",
    prop: "sampling_position2", //0=无取样，1=东侧，2=西侧
    format: (row: any) => {
      if (row.sampling_position1 === '0') {
        return '无取样';
      } else if (row.sampling_position1 === '1') {
        return '东侧';
      } else if (row.sampling_position1 === '2') {
        return '西侧';
      }
    },
  }, {
    label: "cad文件链接",
    prop: "file_cad",
    slot: "cad_link_slot"
  }, {
    label: "可用数量",
    prop: "useNumber",
  }, {
    label: "占用数量",
    prop: "occNumber",
  }, {
    label: "操作",
    prop: "action",
    slot: "action_slot",
    fixed: "right",
  },
]

/* ✨2.变量声明 */
let materialData = ref([])//原材料表格数据
let detailData = ref<any[]>([]);//材料使用详情表格数据

// 弹窗相关
const dialogVisible = ref(false);
const dialogTitle = ref('');
const dialogForm = reactive({
  quantity: 0
});
const dialogRules = reactive({
  quantity: [
    { required: true, message: '请输入操作数量', trigger: 'blur' },
    //占用数量最大等于可用数量，释放数量是最大等于占用数量
    {
      validator: (rule: any, value: number, callback: any) => {
        if (currentOperation.value === 'occupy') {
          if (value > dialogMaxQuantity.value) {
            callback('数量不能大于可用数量');
          } else {
            callback();
          }
        } else if (currentOperation.value ==='release') {
          if (value > currentRowData.value.occNumber) {
            callback('数量不能大于占用数量');
          } else {
            callback();
          }
        } else {
          callback();
        }
      }, message: '数量不正确', trigger: 'change'
    }
  ]
});
const dialogMaxQuantity = ref(0);
const currentOperation = ref('');// occupy 或 release
const clickRowData = ref<any>(null);// 点击的主表数据
const currentRowData = ref<any>(null); // 点击的子表数据

/* ✨3.事件函数 */

// 页面初始化
onMounted(() => {
  loadFilterOptions();
  loadMaterialData();
});

// 加载筛选选项
function loadFilterOptions() {
  // 模拟加载材质选项
  $post("/api/dgmompt/dgmomgl/v1.0/mom/steelInfo/getSpeGroup", {}).then((res: any) => {
    materialOptions.value = (res.data || []);
  });
}

// 设置厚度
function getThicknessOptions(val: any) {
  formData.plate_texture = val.plateTexture;
  formData.plate_thickness = '';
  thicknessOptions.value =  (val.plateThickness || []).map((v: any) => {
    return { label: v, value: v }
  });
}

const clearThickness = () => {
  formData.plate_thickness = '';
}
// 加载原材料数据
function loadMaterialData() {
  $post("/api/dgmompt/dgmomgl/v1.0/mom/steelInfo/getSteelInfo", formData).then((res: any) => {
    materialData.value = res.data || [];
  });
}

// 加载材料使用详情
function loadMaterialDetail(row: any) {
  if (!row) return;
  clickRowData.value = row;
  $post("/api/dgmompt/dgmomgl/v1.0/mom/steelInfo/getSteelInfoDetails", row).then((res: any) => {
    detailData.value = [res.data];
  });
}

// 修改备注 
const updateRemark = (row: any, value: string) => {
  $post("/api/dgmompt/dgmomgl/v1.0/mom/steelInfo/addSteelMemo", { ...row, plate_memo: value }).then((res: any) => {
    if (res.code === 200) {
      ElMessage.success('修改备注成功');
      loadMaterialData(); // 刷新主表数据
    }
  });
}

// 搜索表单提交
function submitForm() {
  loadMaterialData();
  detailData.value = []; // 清空子表数据
}

// 打开占用弹窗
function openOccupyModal(row: any) {
  dialogTitle.value = '占用材料';
  dialogVisible.value = true;
  dialogForm.quantity = 1;
  dialogMaxQuantity.value = row.availableQuantity;
  currentOperation.value = 'occupy';
  currentRowData.value = row;
}

// 打开释放弹窗
function openReleaseModal(row: any) {
  dialogTitle.value = '释放材料';
  dialogVisible.value = true;
  dialogForm.quantity = 1;
  dialogMaxQuantity.value = row.occupiedQuantity;
  currentOperation.value = 'release';
  currentRowData.value = row;
  dialogFormRef.value.validate();
}

// 提交弹窗表单
function submitDialog() {
  if (!dialogFormRef.value) return;
  dialogFormRef.value.validate((valid: any) => {
    if (valid) {
      let quantity = dialogForm.quantity;
      if (currentOperation.value === 'occupy') {

      } else if (currentOperation.value === 'release') {
        // 数量取负值
        quantity = -quantity;
      }
      $post("/api/dgmompt/dgmomgl/v1.0/mom/steelInfo/StockUing", {
        ...currentRowData.value,
        plate_Num: quantity,
      }).then((res: any) => {
        if (res.code === 200) {
          ElMessage.success('操作成功');
          dialogVisible.value = false;
          loadMaterialDetail(clickRowData.value); // 刷新子表数据
          loadMaterialData(); // 刷新主表数据
        }
      });
    }
  });
}
</script>

<style scoped lang="scss">
.header-search {
  box-shadow: var(--el-box-shadow-light);
}

.col-table-item {
  height: 50%;
  position: relative;
}

.table-header {
  white-space: nowrap;
}

.dialog-footer {
  text-align: right;
}
</style>