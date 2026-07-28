<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <VForm :form-data="formData" :field-conf="fieldConf" @submit="submitForm">
        <template #status_slot>
          <el-select v-model="formData.status" placeholder="状态">
            <el-option label="全部" value="5"></el-option>
            <el-option label="未派发" value="0"></el-option>
            <el-option label="部分派发" value="1"></el-option>
            <el-option label="已派发" value="2"></el-option>
            <el-option label="已完成" value="3"></el-option>
          </el-select>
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
          <h4>备料计划（已选中{{selectionData.length}}条）<el-button link type="primary" @click="clearSelection">清空</el-button></h4>
        </div>
        <div class="fx fx-group">
            <el-button style="color: #fff;" :color="__primary" @click="exportFile" :disabled="exportAble">导出选中</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" :row-click="rowClick" :small="true"
        :isPagination="isPagination" @handlePageSize="loadData" @handlePageNumber="loadData" :select-cache="true" 
        ref="TABLE" is-type="checkbox" @selection-change="selectChange">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #status_slot="{ row }">
          <el-tag type="info" v-if="row.status == 0" effect="dark">未派发</el-tag>
          <el-tag type="warning" v-if="row.status == 1" effect="dark">部分派发</el-tag>
          <el-tag type="" v-if="row.status == 2" effect="dark">已派发</el-tag>
          <el-tag type="success" v-if="row.status == 3" effect="dark">已完成</el-tag>
        </template>

        <!-- 重量表头 -->
        <template #weight_header="{ col }">
          <span>{{ col.label }}(共:{{totalWeight}})</span>
        </template>

      </VTable>

      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <h4>任务明细</h4>
        </div>
        <div class="fx fx-group">
          <el-button style="color: #fff;" :color="__primary" @click="sortPlan" :disabled="sortAble">排序</el-button>
          <el-button type="warning" @click="stopPlan" :disabled="btnAble">暂停</el-button>
          <el-button type="warning" @click="backPlan" :disabled="btnAble">撤回</el-button>
          <el-button style="color: #fff;" :color="__primary" @click="reportPlan" :disabled="reportAble">下发集控</el-button>
          <el-button style="color: #fff;" :color="__primary" @click="openEdit" :disabled="planBtnAble">任务下发</el-button>
        </div>
      </div>
      <VTable :columns="(childColumns as any)" :table-data="tableChildData" :small="true" :isPagination="ChildPagination"
        @handlePageSize="loadChildData" @handlePageNumber="loadChildData" is-type="default" :dynamic-props="dynamicProps"
        @selection-change="selectChildChange">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #material_head="{ col }">
          <el-dropdown trigger="click" @command="headFilter" style="line-height: 23px;">
            <span>
              {{ col.label }}
              <el-icon class="el-icon--right">
                <CaretBottom />
              </el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item :command="''">全部</el-dropdown-item>
                <el-dropdown-item v-for="item in MaterialOpt" :key="item.materialspecifications"
                 :command="item.materialspecifications" :class="{'dropdown-active':Material===item.materialspecifications}" 
                 style="justify-content: center;">{{item.materialspecifications}}</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>

        <template #status_slot="{ row }">
          <el-tag type="info" v-if="row.status == 0" effect="dark">未下发</el-tag>
          <el-tag type="" v-if="row.status == 1" effect="dark">已下发</el-tag>
        </template>
        <template #act_slot="{ row }">
          <el-button type="primary" @click.stop="planDetail(row)" size="small">查看详情</el-button>
        </template>
      </VTable>
    </main>

    <!-- 弹窗等 -->
    <footer>
      <Edit @submit="loadData" ref="EDIT"></Edit>
      <Detail ref="DETAIL"></Detail>
      <Sort ref="SORT"></Sort>
      <Report ref="REPORT"></Report>
      <Back ref="BACK"></Back>
    </footer>
  </div>
</template>

<script setup lang="ts">
/* ref定义基本数据类型，reactive定义引用数据类型 */
import { reactive, ref, onMounted, computed, } from "vue";
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { $post } from "@/utils/request";
import { getTheme } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import type { VNode } from 'vue'
import { h } from 'vue'
import Edit from "./component/Edit.vue";
import Detail from "./component/Detail.vue";
import Sort from "./component/Sort.vue";
import Report from "./component/Report.vue";
import Back from "./component/Back.vue";
import { ElLoading, ElNotification } from "element-plus";
import ExcelJS from 'exceljs';
import saveAs from 'file-saver';

/* ✨1.特殊属性 */
// 筛选表单字段
const fieldConf = [{
  prop: "momjobnumber",
  label: "工号"
}, {
  prop: "momcomponentdrawingno",
  label: "部件图号"
},  {
  prop: "status",
  label: "状态",
  slot: "status_slot"
},]
// 父表筛选
let Material = ref('');
let MaterialOpt=ref<any[]>([]);
// 表单值(子表筛选)
let formData = reactive({
  status:'5',
  momjobnumber: '',
  momcomponentdrawingno: '',
})

const TABLE = ref<any>();
const EDIT = ref();
const DETAIL = ref();
const SORT = ref();
const REPORT = ref();
const BACK = ref();
// 表格字段配置
const Columns = [
  {
    label: "项目名称",
    prop: "momprojectname",
  },{
    label: "工作号",
    prop: "momjobnumber",
  },{
    label: "部件图号",
    prop: "momcomponentdrawingno",
  }, {
    label: "部件名称",
    prop: "partname",
  }, {
    label: "排料人员",
    prop: "momdischarger",
  },{
    label: "刀口数",
    prop: "edgeqty",
  },{
    label: "原材料数",
    prop: "rawmaterialsqty",
  },{
    label: "重量",
    prop: "weight",
    header: "weight_header",
  },{
    label: "已切原料",
    prop: "cutrawmaterialsqty",
  }, {
    label: "切管段数",
    prop: "tubecuttingqty",
  }, {
    label: "左倒角",
    prop: "leftchemfersqty",
  }, {
    label: "右倒角",
    prop: "rightchemfersqty",
  }, {
    label: "左右倒角",
    prop: "leftandrightchemfersqty",
  }, {
    label: "倒角总数",
    prop: "totalchamferqty",
  }, {
    label: "倒角完成数",
    prop: "chamfercompleteqty",
    width: 100,
  }, {
    label: "焊口数",
    prop: "weldtotalnumber",
    width: 100,
  }, {
    label: "焊口完成数",
    prop: "weldcompleteqty",
    width: 100,
  }, {
    label: "管段完成数",
    prop: "tubecompleteqty",
  },  {
    label: "屏米数",
    prop: "screenmeterqty",
  },  {
    label: "排料时间",
    prop: "momdischargingtime",
    format: (row: any) => row.momdischargingtime ? row.momdischargingtime.substring(0, 10) : ''
  }, {
    label: "状态",
    prop: "status",
    slot: "status_slot",
  },
]
const childColumns = [
  {
    label: "工作号",
    prop: "momjobnumber",
  }, {
    label: "部件图号",
    prop: "momcomponentdrawingno",
  }, {
    label: "部件名称",
    prop: "momcomponentdrawingnane",
  }, {
    label: "材质规格",
    prop: "materialspecifications",
    header: "material_head",
    width:200,
  }, {
    label: "倒角数量",
    prop: "chamfernumber",
    width: 100,
  },{
    label: "倒角完成数",
    prop: "chamfercompleteqty",
    width: 100,
  }, {
    label: "焊口数",
    prop: "weldtotalnumber",
    width: 100,
  }, {
    label: "焊口完成数",
    prop: "weldcompleteqty",
    width: 100,
  }, {
    label: "项目计划",
    prop: "momprojectplan",
  }, {
    label: "开始时间",
    prop: "starttime",
    format: (row: any, col: any, val: any) => typeof val==='string' ? val.substring(0,10) : ""
  }, {
    label: "结束时间",
    prop: "endtime",
    format: (row: any, col: any, val: any) => typeof val==='string' ? val.substring(0,10) : ""
  },  {
    label: "下发集控",
    prop: "momissuedstatus",
    sort: true,
    format: (r: any, c: any, val: any) => val == 1 ? '是' : '否',
  }, {
    label: "状态",
    prop: "status",
    slot: "status_slot"
  }, {
    label: "操作",
    prop: "-",
    fixed:"right",
    slot: "act_slot",
  },
]

const exportAble = computed(() => {
  return selectionData.value.length === 0;
})
// 计划下发按钮禁用
const sortAble = computed(() => {
  return !selections.value.id;
})
const planBtnAble = computed(() => {
  return childSelections.value.length===0;
})
const btnAble = computed(() => {
  return childSelections.value.length===0||childSelections.value.some((item:any) => item.status!=1 );
})
const reportAble = computed(() => {
  // return childSelections.value.length===0||childSelections.value.some((item:any) => item.status!=1||item.momissuedstatus=="1" );
  return !selections.value.id
})
/* ✨2.变量声明 */


let tableData = ref([])//表格
let tableChildData = ref([]);//子表
// 表格选择
let selections = ref({ momproductionorderid: '', currentPage: 1, pageSize: 10 ,id:""});
let childSelections = ref([]);
let selectionData = ref<any[]>([]);
// 当前tableData中的合计重量
const totalWeight = computed(() => {
  return tableData.value.reduce((acc: number, cur: any) => acc + (cur.weight || 0), 0);
})

// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 10,
  pageSizeOptions: [10, 20, 30, 50, 100],
  total: 0,
})
const ChildPagination = ref({
  pageNumber: 1,
  pageSize: 10,
  pageSizeOptions: [10, 20, 30, 50, 100],
  total: 0,
})
/* ✨3.事件函数 */

//加载数据
async function loadData() {
  let query = {
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
    status: formData.status==='5'?'':formData.status,
    momjobnumber:formData.momjobnumber,
    momcomponentdrawingno: formData.momcomponentdrawingno,
  };
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/getMainListData', query);
  if (res.status==200 && res.data) {
    tableData.value = res.data;
    tableData.value.forEach((item: any) => { 
      item.totalchamferqty = (item.leftchemfersqty + item.rightchemfersqty + item.leftandrightchemfersqty) || 0;
    })
    isPagination.value.total = res.totality;
    tableChildData.value = [];
    selections.value.momproductionorderid = '';/*使得行点击可以触发*/
    ChildPagination.value.pageNumber=1;
    Material.value='';
  }
}

// 导出
async function exportFile() {
  if (selectionData.value.length) {
    const loadingService = ElLoading.service({
      lock: true,
      text: '正在导出数据，请稍后...',
    });
    // 添加数据
    const workbook = new ExcelJS.Workbook();
    const worksheet = workbook.addWorksheet('Data');
    
    worksheet.properties.defaultRowHeight = 15;
    worksheet.properties.defaultColWidth = 20;
    // 添加表头（将Columns字段名映射到excel表头）
    const head = Columns.map((item: any) => { 
      return item.label;
    });
    worksheet.addRow(head);
    const cellname = ['A1','B1','C1','D1','E1','F1','G1','H1','I1','J1','K1','L1','M1','N1','O1','P1','Q1','R1','S1','T1','U1','V1','W1','X1','Y1','Z1'];
    const headstyle = {
      type: 'pattern',
      pattern: 'solid',
      fgColor: { argb: 'FFC0C0C0' },
    }
    cellname.forEach((cell, index) => {
      worksheet.getCell(cell).fill = headstyle;
    });     
    selectionData.value.forEach((item: any) => { 
      const valConf = Columns.map((conf: any) => { 
        if (conf.prop === "status") {
          return item.status == 0 ? '未下发' : item.status == 1 ? "部分派发": item.status == 2 ? "已派发" : "已完成";
        }
        return item[conf.prop];
      });
      worksheet.addRow(valConf);        
    });
    loadingService.setText('正在下载，请稍后...');
    const blob = await workbook.xlsx.writeBuffer();
    saveAs(new Blob([blob]), '备料计划导出.xlsx');
    
    loadingService.close();
  }
}
// 主表行选择
const selectChange = function (data: any[]) {
  selectionData.value = data || [];
}
// 主表清空选中
function clearSelection() {
  TABLE.value.clearSelection();
  TABLE.value.clearSelectCache();
}

// 获取材质规格
async function loadMaterialSpeData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/getMaterialSpeData', selections.value, false);
  if (res.status==200&&res.data) {
    MaterialOpt.value=res.data;
  }
}
// 主表表头筛选
function headFilter(val:string){
  Material.value=val;
  ChildPagination.value.pageNumber=1;
  loadChildData();
}

// 合计
const dynamicProps = {
  'show-summary':true,
  'summary-method':function ({columns, data }:any) {
    const sums: (string | VNode)[] = []
    const keyArr:string[] = ["chamfernumber", "chamfercompleteqty", "weldtotalnumber", "weldcompleteqty"];
    columns.forEach((column:any, index:number) => {
      if (index === 0) {
        sums[index] = h('div', { style: { fontSize: '12px' } }, [
          '总',
        ])
      } else {
        const values = data.map((item:any) => Number(item[column.property]))
        if (keyArr.includes(column.property)) {
          sums[index] = `${values.reduce((prev:any, curr:any) => {
            const value = Number(curr)
            if (!Number.isNaN(value)) {
              return prev + curr
            } else {
              return prev
            }
          }, 0)}`
        } else {
          sums[index] = '-'
        }
      }
    });
    return sums;
  }
}


// 行点击
function rowClick(row: any) {
  if (row.momproductionorderid !== selections.value.momproductionorderid) {
    selections.value = row;
    ChildPagination.value.pageNumber=1;
    loadChildData();
    loadMaterialSpeData();
  }
}

//加载子表
async function loadChildData() {
  let query:any={};
  Object.assign(query,selections.value);
  query.currentPage = ChildPagination.value.pageNumber;
  query.pageSize = ChildPagination.value.pageSize;
  query.materialspecifications = Material.value;
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/getDetailListData', query)
  if (res.status===200&&res.data) {
    tableChildData.value = res.data;
    ChildPagination.value.total = res.totality;
  }
}
/* ✨4.功能按钮函数 */

// 保存
async function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}

// 任务下发详情
function planDetail(row:any) {
  DETAIL.value.init(row);
}
// 暂停任务
function stopPlan() {
  ElNotification({
    type:"success",
    message:"任务已暂停"
  })
}
// 排序
function sortPlan() {
  SORT.value.init(selections.value);
}
// 撤回任务
function backPlan() {
  BACK.value.init(selections.value,1);
}
// 下发集控
function reportPlan() {
  REPORT.value.init(selections.value,0);
}
// 打开编辑
function openEdit() {
  const flag=childSelections.value.some((item:any) => item.status==2)
  if (flag) {
    ElNotification({
      type:"warning",
      message:'选中行包含了已下发的任务，请重新选择'
    })
    return;
  }
  EDIT.value.init(childSelections.value);
}

// 子表多选
function selectChildChange(arr: any) {
  childSelections.value = arr;
}

/* ✨5.默认执行函数 */

onMounted(() => {
  loadData();
})
</script>

<style scoped>
.header-search {
  box-shadow: var(--el-box-shadow-light);
}

.tree-box {
  border-right: 1px solid rgba(57, 66, 100, .08);
  padding: 20px 10px;
}</style>
