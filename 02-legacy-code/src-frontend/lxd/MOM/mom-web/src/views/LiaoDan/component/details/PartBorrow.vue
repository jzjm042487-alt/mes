<template>
  <el-dialog v-model="visible" :title="'借用'" width="85%" top="5vh" :before-close="reset">
    <el-divider style="margin: 0 0 10px 0;"></el-divider>

    <div class="fx" style="justify-content: space-between;">
      <!-- 查询 -->
      <el-form :model="formData" label-width="80px" inline class="fx">
        <el-form-item :label="activeTab === 2 ? '零件图号':'弯管图号'" prop="momcomponentdrawingno">
          <el-input v-model="formData.momcomponentdrawingno" placeholder="请输入图号" clearable @keyup.enter.prevent="loadData"></el-input>
        </el-form-item>
        <el-form-item label="孔编号" prop="momholeassemblyno" v-if="activeTab !== 2">
          <el-input v-model="formData.momholeassemblyno" placeholder="孔组件编号" clearable></el-input>
        </el-form-item>
        <el-form-item label="材质" prop="mommaterial" v-if="activeTab !== 2">
          <el-input v-model="formData.mommaterial" placeholder="材质" clearable></el-input>
        </el-form-item>
        <el-form-item label="长度" prop="momrequiredlength">
          <el-input v-model="formData.momrequiredlength" placeholder="长度" clearable></el-input>
        </el-form-item>
        <el-form-item label="创建人" prop="momcreateedit_createdby" v-if="activeTab !== 2">
          <el-input v-model="formData.momcreateedit_createdby" placeholder="创建人" clearable></el-input>
        </el-form-item>
      </el-form>
      <div class="btn-box ">
        <!-- 按钮 -->
        <el-button type="primary" @click="loadData" style="color: #fff;margin-left: 12px;" :color="__primary">查
          询</el-button>

      </div>
    </div>

    <el-divider style="margin: 0 0 10px 0;"></el-divider>
    <div class="tab-box">
      <el-radio-group v-model="activeTab" size="" @change="submitForm" >
        <el-radio-button v-for="item in Tabs" :label="item.key" :value="item.key" v-show="activeTab !== 2" >
          {{ item.label }}
        </el-radio-button>
      </el-radio-group>
    </div>
    <div class="fx fx-col" style="height: 70vh;">

      <VTable :table-data="tableData" :columns="columnsInfo[activeTab]" is-type="checkbox" style="padding: 10px 0;"
        @selection-change="handleSelectionChange" :isPagination="isPagination" @handle-page-number="loadData"
        :small="true">
        <template #R_header="{  }">
          <div class="fx-b-c">
            <span></span>
            <span>右孔距</span>
            <span style="color: #777">（投影长-左孔距-中孔距）</span>
            <span></span>
          </div>
        </template>
        <template #A_header="{  }">
          <div style="border-bottom: 1px solid #cecece;" class="fx-b-c">
            <span></span>
            <span>A</span>
            <span style="color: #777">（左孔距-弯管投影长1/2）</span>
            <span></span>
          </div>
        </template>
        <template #B_header="{  }">
          <div style="border-bottom: 1px solid #cecece;" class="fx-b-c">
            <span></span>
            <span>B</span>
            <span style="color: #777">（右孔距-弯管投影长2/2）</span>
            <span></span>
          </div>
        </template>
        <template #C_header="{  }">
          <div style="border-bottom: 1px solid #cecece;" class="fx-b-c">
            <span></span>
            <span>C</span>
            <span style="color: #777">（中孔距-弯管投影长1/2-弯管投影长2/2）</span>
            <span></span>
          </div>
        </template>
        <template #T_header="{  }">
          <div style="border-bottom: 1px solid #cecece;" class="fx-b-c">
            <span></span>
            <span>展开长</span>
            <span style="color: #777">（投影长+标准孔展开长1-标准孔投影长1+标准孔展开长2-标准孔投影长2）</span>
            <span></span>
          </div>
        </template>

        <!-- 弯管标准库 slot -->
        <template #wg_slot="{ row }">
          <el-input clearable v-model="row.mombenddrawingno" placeholder="弯管图号"></el-input>
        </template>
        <template #wg_slot2="{ row }">
          <el-input clearable v-model="row.mombenddrawingno2" placeholder="弯管图号2"></el-input>
        </template>
        <template #hole_slot="{ row }">
          <el-input clearable v-model="row.momholeassemblyno" placeholder="孔组件编号"></el-input>
        </template>
        <template #momrequirednumber_slot="{ row }">
          <el-input clearable v-model="row.momrequirednumber" type="number" placeholder="管子总数"
            @change="calculateMomElbowHeadNumber(row)"></el-input>
        </template>
        <template #wt_slot="{ row }">
          <el-input clearable v-model="row.momsingleelbowheadnumber" type="number" placeholder="单根弯头数"
            @change="calculateMomElbowHeadNumber(row)"></el-input>
        </template>
        <template #r1_slot="{ row }">
          <el-input clearable v-model="row.mombendingradiusr1" type="number" placeholder="弯曲半径1"></el-input>
        </template>
        <template #r2_slot="{ row }">
          <el-input clearable v-model="row.mombendingradiusr2" type="number" placeholder="弯曲半径2"></el-input>
        </template>
        <template #moml3length_slot="{ row }">
          <el-input clearable v-model="row.moml3length" type="number" placeholder="投影长"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #moml1length_slot="{ row }">
          <el-input clearable v-model="row.moml1length" type="number" placeholder="左孔距"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #momxlength_slot="{ row }">
          <el-input clearable v-model="row.momxlength" type="number" placeholder="中孔距"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #momzlength_slot="{ row }">
          <el-input clearable v-model="row.momzlength" type="number" placeholder="标准孔投影长1"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #moml2length_slot="{ row }">
          <el-input clearable v-model="row.moml2length" type="number" placeholder="标准孔投影长2"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #momstraightlength3_slot="{ row }">
          <el-input clearable v-model="row.momstraightlength3" type="number" placeholder="标准孔展开长1"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #momstraightlength4_slot="{ row }">
          <el-input clearable v-model="row.momstraightlength4" type="number" placeholder="标准孔展开长2"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #momstraightlength1_slot="{ row }">
          <el-input clearable v-model="row.momstraightlength1" type="number" placeholder="弯管投影长1"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #momstraightlength2_slot="{ row }">
          <el-input clearable v-model="row.momstraightlength2" type="number" placeholder="弯管投影长2"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>

        <template #momlowerend_slot="{ row }">
          <el-input clearable v-model="row.momlowerend" placeholder="下(B)端"></el-input>
        </template>
        <template #material_slot="{ row }">
          <el-select v-model="row.material" placeholder="材质规格" size="small" filterable @change="setMaterial(row)"
            value-key="id">
            <el-option v-for="item in MaterialOpt" :key="item.id" :label="item.label" :value="item">
            </el-option>
          </el-select>
        </template>
        <template #momleftstraightlength_slot="{ row }">
          <el-input clearable v-model="row.momleftstraightlength" type="number" placeholder="余量左"
            @change="calculateBlankingLength(row)"></el-input>
        </template>
        <template #momrightstraightlength_slot="{ row }">
          <el-input clearable v-model="row.momrightstraightlength" type="number" placeholder="余量右"
            @change="calculateBlankingLength(row)"></el-input>
        </template>
        <template #momupperstraightlength_slot="{ row }">
          <el-input clearable v-model="row.momupperstraightlength" type="number" placeholder="余量上"
            @change="calculateBlankingLength(row)"></el-input>
        </template>
        <template #momlowerstraightlength_slot="{ row }">
          <el-input clearable v-model="row.momlowerstraightlength" type="number" placeholder="余量下"
            @change="calculateBlankingLength(row)"></el-input>
        </template>
        <template #momblankinglength_slot="{ row }">
          <el-input clearable v-model="row.momblankinglength" placeholder="落料长度（展开长+余量）"></el-input>
        </template>
        <template #zx_slot="{ row }">
          <el-input clearable v-model="row.momreorder" placeholder="转序"></el-input>
        </template>
        <template #zxnum_slot="{ row }">
          <el-input clearable v-model="row.momreordernumber" type="number" placeholder="转序数"></el-input>
        </template>
        <template #jt_slot="{ row }">
          <div v-if="row.momschematicno">
            <el-button type="primary" @click="lookJt(row)" link>
              {{ row.momschematicno }}
            </el-button>
            <el-button type="danger" @click="removeJt(row)" link>
              清空
            </el-button>
          </div>
          <el-button type="primary" @click="addJt(row)" link v-else>
            添加简图
          </el-button>
        </template>
        <!-- 备注 -->
        <template #remark_slot="{ row }">
          <el-input v-model="row.momremark" placeholder="备注" clearable type="textarea"></el-input>
        </template>

        <!-- 自动焊 slot -->
        <template #comp_slot="{ row }">
          <el-input clearable v-model="row.momcomponentdrawingno" placeholder="零件图号"></el-input>
        </template>
        <template #momrequiredlength_slot="{ row }">
          <el-input clearable v-model="row.momrequiredlength" type="number" placeholder="设计长度"
            @change="calculateUnfoldedLength(row)"></el-input>
        </template>
        <template #momrequirednumber_slot_zdh="{ row }">
          <el-input clearable v-model="row.momrequirednumber" type="number" placeholder="管子总数"></el-input>
        </template>

        <template #momrequirednumberA_slot="{ row }">
          <el-input clearable v-model="row.momsplicingscreenform" placeholder="拼屏形式"></el-input>
        </template>
        <template #momrequirednumberB_slot="{ row }">
          <el-input clearable v-model="row.momscreennumber" type="number" placeholder="屏数"></el-input>
        </template>
        <template #momrequirednumberC_slot="{ row }">
          <el-input clearable v-model="row.momsplicingscreengroup" placeholder="拼屏组"></el-input>
        </template>
        <template #momrequirednumberD_slot="{ row }">
          <el-input clearable v-model="row.momsplicingscreenorder" placeholder="拼屏顺序"></el-input>
        </template>

        <template #mombendingend_slot="{ row }">
          <el-select v-model="row.mombendingend" placeholder="请选择">
            <el-option label="上" value="上"></el-option>
            <el-option label="下" value="下"></el-option>
            <el-option label="左" value="左"></el-option>
            <el-option label="右" value="右"></el-option>
          </el-select>
        </template>
        <template #momisbending_slot="{ row }">
          <el-input v-model="row.momisbending" placeholder="请输入"></el-input>
        </template>
        <template #momdatumterminal_slot="{ row }">
          <el-select v-model="row.momdatumterminal" placeholder="请选择">
            <el-option label="左" value="左"></el-option>
            <el-option label="右" value="右"></el-option>
          </el-select>
        </template>
        <template #momslope_slot="{ row }">
          <el-input clearable v-model="row.momslope" placeholder="斜率"></el-input>
        </template>
        <template #momsectiondistance_slot="{ row }">
          <el-input clearable v-model="row.momsectiondistance" type="number" placeholder="节距"></el-input>
        </template>
        <template #momweldingposition1_slot="{ row }">
          <el-input clearable v-model="row.momweldingposition1" type="number" placeholder="焊接左"></el-input>
        </template>
        <template #momweldingposition2_slot="{ row }">
          <el-input clearable v-model="row.momweldingposition2" type="number" placeholder="焊接右"></el-input>
        </template>
        <template #momgascuttingform_slot="{ row }">
          <el-input clearable v-model="row.momgascuttingform" placeholder="气割形式"></el-input>
        </template>
        <template #remark_slot_zdh="{ row }">
          <el-input v-model="row.momremark" placeholder="备注" clearable type="textarea"></el-input>
        </template>
      </VTable>
    </div>

    <div class="fx-c-c">
      <el-button type="" @click="visible = false">关 闭</el-button>
      <el-button type="success" @click="saveData" :loading="saveDataLoading">保 存</el-button>
      <el-button type="primary" @click="confirmBorrow" :disabled="editAble">确 认</el-button>
    </div>
  </el-dialog>
</template>
<script lang="ts" setup>
import { $post } from '@/utils/request';
import { computed, reactive, ref } from 'vue';
import VTable from "@/components/table/index.vue";
import { Theme } from "@/utils/tool";
import { ElMessage } from 'element-plus';
const __primary = Theme.primary;


/* ✨ 1.特殊属性 */

const editAble = computed(() => {
  return selections.value.length === 0;
}); // 是否可编辑


const activeTab = ref(2); // 2 自动焊 0 弯管标准库 0  弯管零件清单库
const emit = defineEmits(['submit']) // 事件声明

const Tabs = [
  {
    key: 0,
    label: '弯管标准库'
  },
  {
    key: 1,
    label: '弯管零件清单库'
  },
]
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
  blList: []
})

const formData = reactive({
  mompartdrawingno: '',
  momrequiredlength: '', // 长度
  momcomponentdrawingno: '', // 零件图号
  mombenddrawingno: "",// 弯管图号
  mommaterial: "",// 材质
  momholeassemblyno:"",// 孔组件编号
  momcreateedit_createdby: '',
  currentPage: 1,
  pageSize: 20,
});

// 分页器
const isPagination = reactive({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})

const tableData = ref<any[]>([]);
const dataCache = reactive<{ zdhList: any[]; wgList: any[] }>({ zdhList: [], wgList: [] });
const MaterialOpt = ref<any[]>([]);
const saveDataLoading = ref(false);
// 字段信息
const columnsInfo = [
  //标准库
  [ {
    prop: "mombenddrawingno",
    label: "弯管图号",
    width: 176,
    slot: "wg_slot",
  },{
    prop: "mombenddrawingno2",
    label: "弯管图号2",
    width: 176,
    slot: "wg_slot2",
  },{
    prop: "momholeassemblyno",
    label: "孔组件编号",
    slot: "hole_slot",
  }, {
    prop: "momrequirednumber",
    label: "管子总数",
    slot: "momrequirednumber_slot",
  }, {
    prop: "momsingleelbowheadnumber",
    label: "单根弯头数",
    slot: "wt_slot",
  }, {
    prop: "momelbowheadnumber",
    label: "总弯头数",
  }, {
    prop: "mombendingradiusr1",
    label: "弯曲半径1",
    slot: "r1_slot",
  }, {
    prop: "mombendingradiusr2",
    label: "弯曲半径2",
    slot: "r2_slot",
  },   {
    prop: "moml3length",
    label: "投影长",
    slot: "moml3length_slot",
  }, {
    prop: "moml1length",
    label: "左孔距",
    slot: "moml1length_slot",
  }, {
    prop: "momxlength",
    label: "中孔距",
    slot: "momxlength_slot",
  },  {
    prop: "momylength",
    label: "右孔距",
    header: "R_header",
    width:240,
  },  {
    prop: "momstraightlength1",
    label: "弯管投影长1",
    slot: "momstraightlength1_slot",
  }, {
    prop: "momstraightlength2",
    label: "弯管投影长2",
    slot: "momstraightlength2_slot",
  },  {
    prop: "momupperend",
    label: "A端",
    header: "A_header",
    width:200,
  }, {
    prop: "momlowerend",
    label: "B端",
    header: "B_header",
    width:200,
    slot: "momlowerend_slot",
  }, {
    prop: "momcend",
    label: "C端",
    header: "C_header",
    width:280,
  }, {
    prop: "momzlength",
    label: "标准孔投影长1",
    slot: "momzlength_slot",
  }, {
    prop: "moml2length",
    label: "标准孔投影长2",
    slot: "moml2length_slot",
  }, {
    prop: "momstraightlength3",
    label: "标准孔展开长1",
    slot: "momstraightlength3_slot",
  }, {
    prop: "momstraightlength4",
    label: "标准孔展开长2",
    slot: "momstraightlength4_slot",
  }, {
    prop: "momunfoldedlength",
    label: "展开长度",
    header: "T_header",
    width: 520,
  }, {
    prop: "material",
    label: "材质规格",
    slot: "material_slot",
    width: 176,
  }, {
    prop: "momhalffrontandback",
    label: "正反",
  }, {
    prop: "momleftstraightlength",
    label: "余量左",
    slot: "momleftstraightlength_slot",
  }, {
    prop: "momrightstraightlength",
    label: "余量右",
    slot: "momrightstraightlength_slot",
  }, {
    prop: "momupperstraightlength",
    label: "余量上",
    slot: "momupperstraightlength_slot",
  }, {
    prop: "momlowerstraightlength",
    label: "余量下",
    slot: "momlowerstraightlength_slot",
  }, {
    prop: "momblankinglength",
    label: "落料长度（展开长+余量）",
    width:240,
    slot: "momblankinglength_slot",
  }, {
    prop: "momreorder",
    label: "转序",
    slot: "zx_slot",
  }, {
    prop: "momreordernumber",
    label: "转序数",
    slot: "zxnum_slot",
  }, {
    prop: "momwgattachmentid",
    label: "简图",
    slot: "jt_slot",
  }, {
    prop: "momremark",
    label: "备注",
    slot: "remark_slot",
  }, {
    prop: "momcreateedit_createdby",
    label: "创建人",
  },]
  //零件库
  , [{
    prop: "mombenddrawingno",
    label: "弯管图号",
  }, {
    prop: "momrequiredlength",
    label: "设计长度",
  }, {
    prop: "momupperend",
    label: "上(A)端",
  }, {
    prop: "momlowerend",
    label: "下(B)端",
  }, {
    prop: "mombendingradiusr1",
    label: "R1",
  }, {
    prop: "mombendingradiusr2",
    label: "R2",
  }, {
    prop: "momelbowheadnumber",
    label: "弯头数",
  }, {
    prop: "mommaterial",
    label: "材质",
  }, {
    prop: "momspecification",
    label: "规格",
  }, {
    prop: "momupperstraightlength",
    label: "余量上",
  }, {
    prop: "momlowerstraightlength",
    label: "余量下",
  }, {
    prop: "momleftstraightlength",
    label: "余量左",
  }, {
    prop: "momrightstraightlength",
    label: "余量右",
  }, {
    prop: "momcreateedit_createdby",
    label: "创建人",
  },]
  // 自动焊
  , [{
    prop: "momcomponentdrawingno",
    label: "零件图号",
    width: 166,
    slot: "comp_slot",
  }, {
    prop: "momrequiredlength",
    label: "长度",
    slot: "momrequiredlength_slot"
  }, {
    prop: "momrequirednumber",
    label: "管子总数",
    slot: "momrequirednumber_slot_zdh"
  }, {
    prop: "momsplicingscreenform",
    label: "拼屏形式",
    slot: "momrequirednumberA_slot"
  }, {
    prop: "momscreennumber",
    label: "屏数",
    slot: "momrequirednumberB_slot"
  }, {
    prop: "momsplicingscreengroup",
    label: "拼屏组",
    slot: "momrequirednumberC_slot"
  }, {
    prop: "momsplicingscreenorder",
    label: "拼屏顺序",
    slot: "momrequirednumberD_slot"
  }, {
    prop: "mombendingend",
    label: "成排弯端",
    slot: "mombendingend_slot"
  }, {
    prop: "momisbending",
    label: "成排弯R",
    slot: "momisbending_slot"
  }, {
    prop: "momdatumterminal",
    label: "基准端",
    slot: "momdatumterminal_slot"
  }, {
    prop: "momslope",
    label: "斜率",
    slot: "momslope_slot"
  }, {
    prop: "momsectiondistance",
    label: "节距",
    slot: "momsectiondistance_slot"
  }, {
    prop: "momweldingposition1",
    label: "焊接左",
    slot: "momweldingposition1_slot"
  }, {
    prop: "momweldingposition2",
    label: "焊接右",
    slot: "momweldingposition2_slot"
  }, {
    prop: "momgascuttingform",
    label: "气割形式",
    slot: "momgascuttingform_slot"
  }, {
    prop: "-",
    label: "焊接简图",
  }, {
    prop: "momremark",
    label: "备注",
    slot: "remark_slot_zdh"
  },]]
// 选中项
const selections = ref<any[]>([]);


/* ✨ 3.函数声明 */

// 提交表单
function submitForm() {
  formData.mommaterial = "";
  formData.momrequiredlength = "";
  formData.mompartdrawingno = "";
  formData.momholeassemblyno = "";
  formData.currentPage = 1;
  loadData();
}
const calculateUnfoldedLength = (row: any) => {
  row.momunfoldedlength = row.momrequiredlength;
}
// 计算总弯头数
const calculateMomElbowHeadNumber = (row: any) => {
  row.momelbowheadnumber = row.momrequirednumber * 1 * row.momsingleelbowheadnumber * 1;
}
// 通用数值转换函数，处理 null、空字符串等
const toNum = (val: any) => isNaN(val) || val === '' || val === null ? 0 : val * 1;
// 计算弯管各端长、右孔距、展开长度
const calculateMomEndLengths = (row: any) => {
  const touyingchang = toNum(row.moml3length); // 投影长
  const zuokongju = toNum(row.moml1length); // 左孔距
  const zhongkongju = toNum(row.momxlength); // 中孔距

  const touyingchangyi = toNum(row.momstraightlength1); // 弯管投影长一
  const touyingchanger = toNum(row.momstraightlength2); // 弯管投影长二
  const bztouyingchang = toNum(row.momzlength); // 标准孔投影长1
  const bzl2touyingchang = toNum(row.moml2length); // 标准孔投影长2
  const biaozhunkongzhanchang1 = toNum(row.momstraightlength3); // 标准孔展开长1
  const biaozhunkongzhanchang2 = toNum(row.momstraightlength4); // 标准孔展开长2

  // 右孔距 = 投影长 - 左孔距 - 中孔距
  if (touyingchang) {
    row.momylength = touyingchang - zuokongju - zhongkongju;
  }

  // A端长 = 左孔距 - 弯管投影长一/2
  if (zuokongju) {
    row.momupperend = zuokongju - touyingchangyi / 2;
  }

  // B端长 = 右孔距 - 弯管投影长二/2
  if (row.momylength) {
    row.momlowerend = row.momylength - touyingchanger / 2;
  }

  // C端长 = 中孔距 - 弯管投影长一/2 - 弯管投影长二/2
  if (zhongkongju) {
    row.momcend = zhongkongju - touyingchangyi / 2 - touyingchanger / 2;
  }

  // 展开长度 = 投影长 + 标准孔展开长1 - 标准孔投影长一 + 标准孔展开长2 - 标准孔投影长二
  row.momunfoldedlength = touyingchang + biaozhunkongzhanchang1 - bztouyingchang + biaozhunkongzhanchang2 - bzl2touyingchang;

  // JS中减法精度问题，所以全部需要toFixed(2)
  row.momunfoldedlength = Number(toNum(row.momunfoldedlength).toFixed(2));
  row.momupperend = Number(toNum(row.momupperend).toFixed(2));
  row.momlowerend = Number(toNum(row.momlowerend).toFixed(2));
  row.momcend = Number(toNum(row.momcend).toFixed(2));
  if (row.momcend) {
    console.log(1111,row.momcend);
  }
  
  row.momylength = Number(toNum(row.momylength).toFixed(2));

  calculateBlankingLength(row);
}
// 计算落料长度 落料长度=展开长度+余量左+余量右+余量上+余量下
const calculateBlankingLength = (row: any) => {
  row.momblankinglength = toNum(row.momunfoldedlength) + toNum(row.momleftstraightlength) + toNum(row.momrightstraightlength) + toNum(row.momupperstraightlength) + toNum(row.momlowerstraightlength);
  row.momblankinglength = Number(toNum(row.momblankinglength).toFixed(2));
}
// 加载数据
function loadData() {
  formData.currentPage = isPagination.pageNumber;
  formData.pageSize = isPagination.pageSize;
  if (activeTab.value === 2) {
    $post('/api/dgmompt/dgmomgl/v1.0/Material/queryZdhStandardLibraryList', {
      ...formData,
    })
      .then((res) => {
        if (res.data) {
          tableData.value = (res.data || []).map((item: any) => {
            const row = { ...item };
            if (row.material) {
              row.mommaterial = row.material.mommaterial || row.mommaterial;
              row.momdiameter = row.material.momdiameter || row.momdiameter;
              row.momwallthickness = row.material.momwallthickness || row.momwallthickness;
            }
            return row;
          });
          dataCache.zdhList = tableData.value;
          isPagination.total = res.count || tableData.value.length;
          visible.value = true;
        }
      });
  } else if (activeTab.value === 0) {
    $post('/api/dgmompt/dgmomgl/v1.0/Material/queryWgStandardLibraryList', {
      ...formData,
      type: activeTab.value,
    })
      .then((res) => {
        if (res.data) {
          tableData.value = (res.data || []).map((item: any) => {
            const row = { ...item };
            if (row.material) {
              row.mommaterial = row.material.mommaterial || row.mommaterial;
              row.momdiameter = row.material.momdiameter || row.momdiameter;
              row.momwallthickness = row.material.momwallthickness || row.momwallthickness;
            }
            return row;
          });
          dataCache.wgList = tableData.value;
          isPagination.total = res.count || tableData.value.length;
          visible.value = true;
          tableData.value.forEach(calculateUnfoldedLength);
        }
      });
  } else if (activeTab.value === 1) {
    $post('/api/dgmompt/dgmomgl/v1.0/Material/queryWgStandardLibraryList', {
      ...formData,
      type: activeTab.value,
      ssbjguid: headData.ssbjid,
    })
      .then((res) => {
        if (res.data) {
          tableData.value = (res.data || []).map((item: any) => {
            const row = { ...item };
            if (row.material) {
              row.mommaterial = row.material.mommaterial || row.mommaterial;
              row.momdiameter = row.material.momdiameter || row.momdiameter;
              row.momwallthickness = row.material.momwallthickness || row.momwallthickness;
            }
            return row;
          });
          dataCache.wgList = tableData.value;
          isPagination.total = res.countPage || tableData.value.length;
          visible.value = true;
        }
      });
  }
}

// 初始化
function init(row: any, type: number = 2 /* 2 自动焊 0 弯管标准库 0  弯管零件清单库 */) {
  activeTab.value = type;
  Object.assign(headData, row);
  // 如果是弯管 ，就不带momcomponentdrawingno字段去查
  formData.momcomponentdrawingno = type === 0 ? "":( row.compNo && row.compNo.drawing);
  getMaterial();
  submitForm();
}

// 确认借用
const confirmBorrow = () => {
  if (selections.value.length === 0) {
    ElMessage.error('请选择数据！');
    return;
  }
  emit('submit', selections.value, []);
  visible.value = false;
};
// 保存编辑
const saveData = () => {
  if (tableData.value.length === 0) {
    ElMessage.error('没有可保存的数据！');
    return;
  }
  const payload = tableData.value.map((item) => {
    const row = { ...item };
    if (row.material) {
      row.mommaterial = row.material.mommaterial || row.mommaterial;
      row.momdiameter = row.material.momdiameter || row.momdiameter;
      row.momwallthickness = row.material.momwallthickness || row.momwallthickness;
    }
    return row;
  });
  const api =
    activeTab.value === 2
      ? '/api/dgmompt/dgmomgl/v1.0/Material/updateZdhStandardLibraryList'
      : '/api/dgmompt/dgmomgl/v1.0/Material/updateWgStandardLibraryList';
  saveDataLoading.value = true;
  $post(api, payload)
    .then(() => {
      ElMessage.success('保存成功');
      loadData();
    })
    .catch(() => {
      ElMessage.error('保存失败，请重试');
    })
    .finally(() => {
      saveDataLoading.value = false;
    });
};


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

// 获取材质规格
const getMaterial = () => {
  $post('/api/dgmompt/dgmomgl/v1.0/Material/queryMaterialByConditions', {
    partdrawingno: headData.mompartsdrawingnumber,
  }).then((res: any) => {
    res.data.forEach((v: any) => {
      v.label = v.mommaterial + ' / φ' + v.momdiameter + "×" + v.momwallthickness;
    })
    MaterialOpt.value = res.data;
  })
}

/* ✨ 5.方法声明 */

// 查看简图
function lookJt(row:any) {
  if (activeTab.value !== 2) {
    // DIAGRAMLIST not available in PartBorrow, skip schematic preview
  }
}
// 添加简图
function addJt(row:any) {
  if (activeTab.value !== 2) {
    // DIAGRAMLIST not available in PartBorrow, skip schematic preview
  }
}
// 移除简图
function removeJt(row:any) {
  row.momschematicno = "";
}

// 设置材质规格
const setMaterial = (row: any) => {
  if (row.material) {
    row.mommaterial = row.material.mommaterial; // 材质
    row.momdiameter = row.material.momdiameter; // 外径
    row.momwallthickness = row.material.momwallthickness; // 壁厚
  }
}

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
