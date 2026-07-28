<template>
  <el-dialog v-model="visible" title="新增任务" :append-to-body="false" width="94%" :before-close="closeTip" top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <el-divider style="margin: 0;"></el-divider>
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-dict"><i class="f-icon f-icon-page-title-administer"></i></span>
          <h4>料单</h4>
        </div>
        <div class="fx fx-group">
          <el-form :model="formDatas" ref="form" :inline="true">
            <el-row :gutter="20" justify="end">
              <el-col :xl="5" :lg="5" :md="6" :sm="6" :xs="8">
                <el-form-item label="工号:">
                  <el-select v-model="formDatas.momjobnumber" placeholder="工号选择" filterable clearable @change="getPartDrawNo" :loading="selectLoad">
                      <el-option v-for="item in jobOpt" :key="item.momjobnumber" :label="item.momjobnumber" :value="item.momjobnumber">
                      </el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :xl="5" :lg="5" :md="6" :sm="6" :xs="8">
                <el-form-item label="部件图号:">
                  <el-select v-model="formDatas.mompartdrawno" placeholder="部件图号选择" filterable clearable :loading="selectLoad">
                      <el-option v-for="item in partOpt" :key="item.mompartdrawno" :label="item.mompartdrawno" :value="item.mompartdrawno">
                      </el-option>
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :xl="5" :lg="5" :md="6" :sm="6" :xs="8">
                <el-form-item label="转序:">
                  <el-input v-model="formDatas.momconversionseq1" placeholder="请输入"></el-input>
                </el-form-item>
              </el-col>
              <el-col :xl="5" :lg="5" :md="6" :sm="6" :xs="8">
                <el-form-item label="长度:">
                  <el-input v-model.number="formDatas.momlength" placeholder="请输入长度"></el-input>
                </el-form-item>
              </el-col>
              <el-button style="color: #fff;" :color="__primary" @click="submitForm">获取料单</el-button>
              <el-button style="color: #fff;" :color="__primary" @click="addPlan"
                :disabled="addBtnAble">添加任务</el-button>
            </el-row>
          </el-form>
        </div>
      </div>

      <!-- 表格主体 -->
      <el-tabs v-model="formDatas.status" type="border-card" class="el-tabs-fill" @tab-change="submitForm">
        <el-tab-pane :label="'备 料( '+tabQty.dataB+' )'" :name="0" class="fx-col">
          <VTable isType="checkbox" :columns="Columns" :table-data="tableData" @selection-change="selectionChange"
            :row-click="selectable" :isPagination="isPagination" @handlePageNumber="loadData" :small="true"
            ref="BLTABLE" :cell-class="disableClass">
            <template #qty_slot="{ row }">
              <el-input-number v-model="row.qty" :min="1" :max="row.momunconverqty" :disabled="selectable(row)" />
            </template>
            <template #action_slot="{ row, index }">
              <el-button type="primary" plain size="small" @click="getStockData(row, index)" :loading="row.loading">查询库存</el-button>
            </template>
          </VTable>
        </el-tab-pane>
        <el-tab-pane :label="'弯 管( '+tabQty.dataW+' )'" :name="1">
          <VTable isType="checkbox" :columns="Columns" :table-data="tableData" @selection-change="selectionChange"
            ref="WGTABLE" :cell-class="disableClass" :isPagination="isPagination" @handlePageNumber="loadData" :small="true">
            <template #qty_slot="{ row }">
              <el-input-number v-model="row.qty" :min="1" :max="row.momunconverqty" :disabled="selectable(row)" />
            </template>
            <template #action_slot="{ row, index }">
              <el-button type="primary" plain size="small" @click="getStockData(row, index)" :loading="row.loading">查询库存</el-button>
            </template>
          </VTable>
        </el-tab-pane>
        <el-tab-pane :label="'接 长( '+tabQty.dataJ+' )'" :name="2">
          <VTable isType="checkbox" :columns="ColumnsJ" :table-data="tableData" @selection-change="selectionChange"
            ref="WGTABLE" :cell-class="disableClass" :isPagination="isPagination" @handlePageNumber="loadData" :small="true">
            <template #qty_slot="{ row }">
              <el-input-number v-model="row.qty" :min="1" :max="row.momunconverqty" :disabled="selectable(row)" />
            </template>
            <template #action_slot="{ row, index }">
              <el-button type="primary" plain size="small" @click="getStockData(row, index)" :loading="row.loading">查询库存</el-button>
            </template>
          </VTable>
        </el-tab-pane>
      </el-tabs>

      <!-- 计划数据 -->
      <div class="fx-col plan-table el-tabs-fill">
        <div class="table-header fx-b-c">
          <div class="fx" style="align-items: baseline;">
            <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
            <h4>料单任务</h4>
          </div>
          <div class="fx fx-group">
            <div class="formnav">
              <span>取料仓：</span>
              <el-select v-model="editForm.qlc" placeholder="仓库选择" clearable>
                <el-option v-for="item in houseOpt" :label="item.label" :value="item.value"></el-option>
              </el-select>
            </div>
            <div class="formnav">
              <span>目的仓：</span>
              <el-select v-model="editForm.mdc" placeholder="仓库选择" clearable>
                <el-option v-for="item in houseOpt" :label="item.label" :value="item.value"></el-option>
              </el-select>
            </div>
            <el-button type="primary" @click="editSlectRows">修改选中行</el-button>
            <el-button type="danger" plain @click="deleteSlectRows">移除选中行</el-button>
          </div>
        </div>

        <VTable isType="checkbox" :columns="PlanColumns" :table-data="planData" @selection-change="PlanSelectionChange"
        :span-method="arraySpanMethod">
          <template #name_slot="{ row }">
            <el-input v-model="row.momconversionseq1" placeholder="名称输入" clearable></el-input>
          </template>
          <template #qlc_slot="{ row }">
            <el-select v-model="row.qlc" placeholder="仓库选择" clearable>
              <el-option v-for="item in houseOpt" :label="item.label" :value="item.value"></el-option>
            </el-select>
          </template>
          <template #mdc_slot="{ row }">
            <el-select v-model="row.mdc" placeholder="仓库选择" clearable>
              <el-option v-for="item in houseOpt" :label="item.label" :value="item.value"></el-option>
            </el-select>
          </template>
          <template #status_slot="{ row }">
            <el-tag type="success" v-if="row.momstatus === 0" effect="dark">成功</el-tag>
            <el-tag type="danger" v-else-if="row.momstatus === 1" effect="dark">失败</el-tag>
            <el-tag type="" v-else effect="dark">无</el-tag>
          </template>
        </VTable>
      </div>

    </div>
    <template #footer>
      <div class="fx-c-c ">
        <el-button type="" @click="reset">关 闭</el-button>
        <el-button type="primary" @click="Report" style="color: #fff;" :color="__primary" :disabled="planBtnAble">任务下发</el-button>
        <!-- <el-button style="color: #fff;" :color="__primary" @click="submit" :disabled="planBtnAble">保 存</el-button> -->
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { computed, reactive, ref } from 'vue';
import { deepClone, Theme } from "@/utils/tool";
const { __primary } = Theme;//主题默认色
import VTable from "@/components/table/index.vue";
import { $post, } from '@/utils/request';
import { ElMessage, ElMessageBox, ElNotification, } from 'element-plus';

/* ✨ 1.特殊属性 */

let visible = ref(false);
const BLTABLE = ref();
const WGTABLE = ref();
interface SpanMethodProps {
  row: any,
  column: any,
  rowIndex: number
  columnIndex: number
}

const emit = defineEmits<{
  (event: 'submit'): void,
}>()
// 按钮禁用
const addBtnAble = computed(() => {
  return selections.value.length === 0;
})
const planBtnAble = computed(() => {
  return planData.value.length === 0;
})
// 表单
let formDatas = reactive({
  "momconversionseq1": "",
  "momjobnumber": "",
  "mompartdrawno": "",
  "momlength": "",
  "status": 0, // 0 备料 1 弯管
})
let tabQty = reactive({
  dataB:"-",
  dataW:"-",
  dataJ:"-"
})

/* ✨ 2.变量声明 */

// 表格
const Columns = [/* 字段 */
  {
    label: "工号",
    prop: "momjobnumber",
    width: 120,
  }, {
    label: "部件图号",
    prop: "mompartdrawno",
  }, {
    label: "零件图号",
    prop: "momcompdrawno",
  }, {
    label: "材质",
    prop: "mommaterial",
  }, {
    label: "规格",
    prop: "momspecifications",
  }, {
    label: "长度",
    prop: "momlength",
    width: 90,
  }, {
    label: "合并长度",
    prop: "mommergedlength",
    width: 90,
  }, {
    label: "转序",
    prop: "momconversionseq1",
  }, {
    label: "1号库存数",
    prop: "momstockqty1",
    width: 100,
  }, {
    label: "2号库存数",
    prop: "momstockqty2",
    width: 100,
  }, {
    label: "数量",
    prop: "momconverqty",
    width: 90,
  }, {
    label: "待转数",
    prop: "momunconverqty",
    width: 90,
  }, {
    label: "已下数量",
    prop: "momhasconverqty",
    width: 90,
  }, {
    label: "已转数量",
    prop: "momhasconverqty",
    width: 90,
  }, {
    label: "任务数量",
    prop: "qty",
    slot: "qty_slot",
    width: 180,
  }, {
    label: "操作",
    prop: "loading",
    width: 110,
    fixed: "right",
    slot: "action_slot",
  },
]
const ColumnsJ = [/* 字段 */
  {
    label: "工号",
    prop: "momjobnumber",
    width: 120,
  }, {
    label: "部件图号",
    prop: "mompartdrawno",
  }, {
    label: "零件图号",
    prop: "momcompdrawno",
  }, {
    label: "材质",
    prop: "mommaterial",
  }, {
    label: "规格",
    prop: "momspecifications",
  }, {
    label: "长度",
    prop: "momlength",
    width: 90,
  }, {
    label: "接长形式",
    prop: "momform",
  }, {
    label: "2号库存数",
    prop: "momstockqty2",
    width: 100,
  }, {
    label: "数量",
    prop: "qty",
    width: 90,
  }, {
    label: "待转数",
    prop: "momunconverqty",
    width: 90,
  }, {
    label: "已下数量",
    prop: "momhasconverqty",
    width: 90,
  }, {
    label: "已转数量",
    prop: "momhasconverqty",
    width: 90,
  }, {
    label: "任务数量",
    prop: "qty",
    slot: "qty_slot",
    width: 180,
  }, {
    label: "操作",
    prop: "loading",
    width: 110,
    fixed: "right",
    slot: "action_slot",
  },
]
const PlanColumns = [/* 字段 */
  {
    label:"名称",
    prop:"momconversionseq1",
    slot: "name_slot",
  },{
    label:"取料仓",
    prop:"qlc",
    slot: "qlc_slot",    
  },{
    label:"目的仓",
    prop:"qlc",
    slot: "mdc_slot",    
  }, {
    label: "材质",
    prop: "mommaterial",
  }, {
    label: "规格",
    prop: "momspecifications",
  }, {
    label: "长度",
    prop: "len",
    width: 90,
  }, {
    label: "接长形式",
    prop: "momform",
  }, {
    label: "左倒角",
    prop: "momleftchamfer",
    width: 100,
  }, {
    label: "右倒角",
    prop: "momrightchamfer",
    width: 100,
  }, {
    label: "数量",
    prop: "qty",
    width: 100,
  }, {
    label: "转运数",
    prop: "qtyTotal",
    width: 100,
  }, {
    label: "状态",
    prop: "status",
    slot: "status_slot",
  },
]

let tableData = ref<any[]>([]); //料单
let planData = ref<any[]>([]); // 计划数据
//下拉框
const selectLoad = ref(false);
const jobOpt = ref<any[]>([]);
const partOpt = ref<any[]>([]);
const houseOpt = ref<any[]>([
  {value: 1, label: '1号库'},
  {value: 2, label: '当班库'},
  {value: 3, label: '2号库'},
  {value: 4, label: '分拣库'},
  {value: 6, label: '转跨'},
]);
// 编辑表单
let editForm = ref<any>({
  qlc:"",
  mdc:"",
});
//选中行
let selections = ref<any[]>([]);
let planSelections:any[] = [];
let planidStr = ref<{ [id: string]: boolean }>({});//计划预览的id,用于判断是否存在相同的任务


// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 10,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})

/* ✨ 3.事件函数 */

// 多选
function selectionChange(arr: any[]) {
  selections.value = arr;
}
const PlanSelectionChange = (arr:any[])=>{
  planSelections = arr;
}
// 切换tab
function submitForm(val:number) {
  isPagination.value.pageNumber = 1;
  loadData();
  getMaterialsData();
}

/* ✨ 4.功能按钮函数 */

// 获取数据
function loadData() {
  let query = {
    currentPage: isPagination.value.pageNumber,
    pageSize: isPagination.value.pageSize,
    ...formDatas,
  };
  $post("/api/dgmompt/dgmomgl/v1.0/turnOverTask/selectMaterialsData", query).then((res: any) => {
    tableData.value = res.data || [];
    tableData.value = tableData.value.filter((v:any) => {
      v.qty = v.momunconverqty;
      v.type = formDatas.status;
      v.type === 2 ? '' : v.momform = "";
      v.len = v.mommergedlength ? v.mommergedlength : v.momlength;
      v.loading = false;
      v.pipeProperty = getPartData(v);
      
      return v.qty > 0;
    });
    isPagination.value.total = res.total || 0;
  })
}

// 管段属性查询
function getPartData(data:any) { 
  if (formDatas.status === 0) {
    // 备料
    const momconversionseq1 = data.momconversionseq1;
    if (!momconversionseq1) {
      return "MPM";
    } else if (typeof momconversionseq1 === "string") {
      if (momconversionseq1.includes('自动焊')) {
        return "MPM";
      } else if (momconversionseq1.includes('装配')) {
        return "装配管";
      } else if (momconversionseq1.includes('油包')) {
        return "油包管";
      } else { return null }
    }
  } else if (formDatas.status === 1) { 
    return "弯管";
  } else { return null }
}

// 查询库存
function getStockData(item: any, index: number) { 
  const spec = item.momspecifications? item.momspecifications.split(',')[0] : '';
  const body = {
      appId: "1872185896766279682",
      pageSize: 999,
      currentPage: 1,
      splicing:"1",
      part_no: item.momjobnumber,
      part_drawing_no: item.mompartdrawno,
      material_length: item.len,
      material_quality: item.mommaterial,
      outside_diameter: spec.split('×')[0].replace('φ',''),
      wall_thickness: spec.split('×')[1],
      pipe_property: getPartData(item),
  }
  item.momstockqty1 = "查询中...";
  item.momstockqty2 = "查询中...";
  item.loading = true;
    
  $post("/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataListNew",
    {
      ...body,
      warehouseID: "3",
      splicing:item.momform,
    },
    {},
    { headers: { Repeat: false } },
    false
  ).then((res) => {
    tableData.value[index].momstockqty2 = res.materialNumber || 0;
    if (formDatas.status != 2) {
      $post("/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataListNew",
        {
          ...body,
          warehouseID: "1",
        },
        {},
        { headers: { Repeat: false } },
        false
      ).then((res) => {
        tableData.value[index].momstockqty1 = res.materialNumber || 0;
        item.loading = false;
      }).catch((err) => { item.loading = false; tableData.value[index].momstockqty1 = '查询失败'})
    } else {
      item.loading = false;
    }
  }).catch((err) => {
    tableData.value[index].momstockqty2 = '查询失败';
    tableData.value[index].momstockqty1 = '查询失败';
    item.loading = false;
  })
}
// 获取完成数
function getMaterialsData() {
  let query = {
    ...formDatas,
  };
  tabQty.dataB = "-";
  tabQty.dataW = "-";
  tabQty.dataJ = "-";
  $post("/api/dgmompt/dgmomgl/v1.0/turnOverTask/queryMaterialsData", query).then((res: any) => {
    Object.assign(tabQty,res.data);
  })
}
// 保存
function submit(data:any) {
  let query: any = {
    status:0,
    materialsData:data,
  };
  $post('/api/dgmompt/dgmomgl/v1.0/turnOverTask/saveZKData', query).then((res: any) => {
    ElNotification({
      title: '提示',
      message: '保存成功',
      type: 'success',
    })
    emit("submit");
    // reset();
  })
}
// 添加任务
function addPlan() {
  let msg: string = "";
  if (selections.value.some((item) => !item.qty)) {
    msg = "请填写任务数量；";
  }
  if (selections.value.some((item) => planidStr.value[item.id])) {
    msg += "任务已存在；";
  }
  if (msg) {
    ElNotification({
      title: '提示',
      message: msg,
      type: 'warning',
    });
    return;
  }
  mergeMethod(selections.value);
  BLTABLE.value.clearSelection();
  WGTABLE.value.clearSelection();
}
// 修改选中行
function editSlectRows() {
  if (planSelections.length === 0) {
    ElMessage.warning('请先选择需要修改的行');
    return;
  }else{
    planSelections.map((item) => {
      item.qlc = editForm.value.qlc;
      item.mdc = editForm.value.mdc;
    })
  }
}
// 删除选中行
function deleteSlectRows() {
  if (planSelections.length === 0) {
    ElMessage.warning('请先选择需要移除的行');
    return;
  }
  
  // 收集所有需要删除的 ID
  const idsToDelete = new Set<any>();
  planSelections.forEach(item => {
    idsToDelete.add(item.id);
  });
  
  // 过滤掉需要删除的行
  planData.value = planData.value.filter((item) => !idsToDelete.has(item.id));
  
  // 重新构建 planidStr
  planidStr.value = {};
  planData.value.forEach((item) => {
    if (typeof item.id === 'string') {
      planidStr.value[item.id] = true;
    }
  });
  
  planSelections = [];
  // 删除后重新合并，让 ColSpanInfo 和其他合并信息重新计算
  mergeMethod([]);
}
// 任务下发
function Report() {
  let msg: string = "";
  if (planData.value.length === 0) {
    msg = "请先添加任务；";
  }
  planData.value.forEach((item, index) => {
    if (item.ColSpanInfo&&(item.qlc==="" || item.mdc==="" || item.mdc===item.qlc)) {
      msg += (index+1)+"、";
    }
  })
  if (msg) {
    ElNotification({
      title: '提示',
      message: `第(${msg})行请选择目的仓和取料仓,且目的仓与取料仓不能相同；`,
      type: 'warning',
    });
    return;
  }

  const data:any[] = [];
  planData.value.map(item=>{
    if (item.ColSpanInfo) {
      const spec = item.momspecifications? item.momspecifications.split(',')[0] : '';
      data.push({
        ...item,
        momlength:item.len,
        materialname:item.momconversionseq1,
        qty:item.qtyTotal,
        momspecifications: spec,
      })
    }
  })
  $post("/api/dgmompt/dgmomgl/v1.0/turnOverTask/queryJk",{materialsData:data}).then((res: any) => {
    let msg = "";
    planData.value.forEach((item,index) => {
      if (Object.hasOwnProperty.call(res.data, item.id)) {
        planData.value[index].momstatus = res.data[item.id].status;
        if (res.data[item.id].status === 1) {
          msg += ""+(index+1)+"、"+ (res.data[item.id].json.mesg)+"";
        }
      }
    });
    if (msg) {
      ElNotification.error(msg)
    }else{
      submit(data);
    }
  })
}

// 表格合并信息解析
const arraySpanMethod = ({ row, column, rowIndex, columnIndex }: SpanMethodProps) => {
  if ((columnIndex>1 && columnIndex<8) || columnIndex === 13 || columnIndex === 12) {
    if (row.ColSpanInfo) {
      return [row.ColSpanInfo, 1]
    } else if (row.spaned) {
      return {
        rowspan: 0,
        colspan: 0,
      }
    } else {
      return {
        rowspan: 1,
        colspan: 1,
      }
    }
  }
}
// 表格合并方法
const mergeMethod = (rows: any[]) => {
  if (rows.length) {
    planData.value.forEach((item,i) => {
      if(item.ColSpanInfo>1){
        for (let index = 0; index < item.ColSpanInfo; index++) {
          planData.value[i+index].momconversionseq1 = item.momconversionseq1;
        }
      }
    });
  }
  const BinObj:{[x:string]:any[]} = {};
  planData.value = Array.prototype.concat(planData.value, deepClone(rows)) || [];
  planData.value.forEach((item) => {
    if (typeof item.id === 'string') {
      planidStr.value[item.id] = true;
    }
    // 合并相同的料单
    const binKey = `${item.momconversionseq1},${item.momjobnumber},${item.mommaterial},${item.momspecifications},${item.len},${item.momform}`;
    const binRow = BinObj[binKey];
    if (binRow) {
      binRow[0].ColSpanInfo += 1;
      item.spaned = true;

      binRow[0].qtys.push(item.qty);
      binRow[0].idArr.push(item.id);
      binRow[0].qtyTotal += item.qty;

      binRow.push(item);
    }else {
      item.qtys = [item.qty];
      item.idArr = [item.id];
      item.qtyTotal = item.qty;

      item.ColSpanInfo = 1;
      BinObj[binKey] = [item];
    }
  })

  planData.value = Object.values(BinObj).flat(); // 展开对象中的所有数组
}
/* ✨ 5.默认执行函数 */
// 工号下拉框
function getMomjobnumber() {
  selectLoad.value = true;
  $post('/api/dgmompt/dgmomgl/v1.0/turnOverTask/queryJobNumberOrPartDrawNo',{status:0},false).then((res: any) => {
    jobOpt.value = res.data || [];
    selectLoad.value = false;
  })
}
// 部件号下拉框
function getPartDrawNo() {
  selectLoad.value = true;
  formDatas.mompartdrawno = "";
  $post('/api/dgmompt/dgmomgl/v1.0/turnOverTask/queryJobNumberOrPartDrawNo',{status:1,momjobnumber:formDatas.momjobnumber},false).then((res: any) => {
    partOpt.value = res.data || [];
    selectLoad.value = false;
  })
}

// 初始化
function init() {
  visible.value = true;
  getMomjobnumber();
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

// 禁用后样式
type rowType = { row: { id: string } }
function disableClass(row: rowType) {
  if (planidStr.value[row.row.id]) {
    return 'grey'
  }
  return ""
}
// 复选禁用
function selectable(row: { id: string }) {
  if (row.id) {
    return planidStr.value[row.id]
  }
  return true;
}
// 关闭
function reset() {
  tableData.value = [];
  planidStr.value = {};
  planData.value = [];
  selections.value = [];
  isPagination.value.pageNumber = 1;
  visible.value = false;
}

defineExpose({
  init,
})
</script>
<style scoped>
.el-form-item {
  margin-bottom: 10px;
  margin-right: 5px;
}

.el-tabs {
  height: 50%;
  min-height: 350px;
  display: flex;
  flex-direction: column;
}

.el-tab-pane {
  height: 100%;
}

.edit-table {
  height: 100vh;
  max-height: 800px;
}

.plan-table {
  height: 50%;
}
.formnav{
  margin-right: 12px;
}
</style>