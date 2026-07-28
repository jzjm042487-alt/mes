<template>
  <el-dialog v-model="visible" title="料单查看" width="90%" top="3vh" :before-close="reset">
    <el-divider style="margin: 0 0 10px 0;"></el-divider>

    <div class="fx" style="justify-content: space-between;">
      <!-- 查询 -->
      <el-form :model="formData" label-width="80px" inline>
        <el-form-item label="零件图号" prop="momcomponentdrawingno">
          <el-select v-model="formData.momcomponentdrawingno" placeholder="选择图号" filterable value-key="drawing" clearable>
            <el-option v-for="item in ComponentOpt" :key="item.id" :label="item.drawing" :value="item.drawing">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="长度上限" prop="upperLength">
          <el-select v-model="formData.upperLength" placeholder="请选择" clearable>
              <el-option v-for="item in lengthOpt" :key="item" :label="item" :value="item">
              </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="长度下限" prop="lowerLength">
          <el-select v-model="formData.lowerLength" placeholder="请选择" clearable>
              <el-option v-for="item in lengthOpt" :key="item" :label="item" :value="item">
              </el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div class="btn-box ">
        <!-- 按钮 -->
        <el-button type="primary" @click="submitForm" style="color: #fff;margin-left: 12px;" :color="__primary">查 询</el-button>

      </div>
    </div>

    <el-divider style="margin: 0 0 10px 0;"></el-divider>

    <div class="fx fx-col" style="height: 70vh;">
      <div class="fx-b-e">
        <el-radio-group v-model="activeTab" size="" @change="loadData">
          <el-radio-button v-for="item in Tabs" :label="item.key" :value="item.key">
            {{ item.label }}
          </el-radio-button>
        </el-radio-group>

        <div>
          <el-button type="primary" @click="exportExcel" :disabled="tableData.length === 0" size="small">导出Excel</el-button>
          <el-button type="success" @click="openMearge" :disabled="editAble" size="small">合并长度</el-button>
          <el-button type="primary" @click="lengthSummary" size="small">长度汇总</el-button>
        </div>
      </div>

      <VTable :table-data="tableData" :columns="columnsInfo" is-type="checkbox" style="padding: 10px 0;" :small="true"
        :isPagination="isPagination" @handle-page-number="loadData"  @selection-change="handleSelectionChange">
      </VTable>
    </div>

    <MeargeView @submit="mergeLength" ref="MEARGE"></MeargeView>
    <MeargeResult  ref="MEARGERESULT"></MeargeResult>
  </el-dialog>
</template>
<script lang='ts' setup>
import { $post } from '@/utils/request';
import { computed, reactive, ref } from 'vue';
import VTable from "@/components/table/index.vue";
import MeargeView from "./details/MeargeView.vue";
import MeargeResult from "./details/MeargeResult.vue";
import { Theme } from "@/utils/tool";
import { ElMessage } from 'element-plus';
const __primary = Theme.primary;
import ExcelJS from 'exceljs';
import saveAs from 'file-saver';

/* ✨ 1.特殊属性 */

const editAble = computed(() => {
  return selections.value.length === 0;
}); // 是否可编辑

const MEARGE = ref();
const MEARGERESULT = ref();
/* ✨ 2.变量声明 */
const visible = ref(false);
const activeTab = ref<number>(0);

// 头部信息
const headData = reactive({
  id: "",
  ssbjid: "",
  momprojectname: '',
  momjobnumber: '',
  mompartsdrawingnumber: '',
  mompartsdrawingname: '',
  ids: '',// 部件计划id
  num: 1, //绘制数量
  momqty: 0,// 设计数量
})

const formData = reactive({
  isBend: 0,
  momcomponentdrawingno: '',
  upperLength: '',
  lowerLength: '',
});

const isPagination = reactive({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
});

const Tabs = [
  {
    key: 0,
    label: '备 料'
  },
  {
    key: 1,
    label: '弯 管'
  },
  {
    key: 2,
    label: '装配'
  },
]

const dataCache = reactive<{ blList: any[], zdhList: any[], wgList: any[] }>({ blList: [], zdhList: [], wgList: [] });

const tableData = ref<any[]>([]);
// 字段信息
const columnsInfo = [{
  prop: "momjobnumber",
  label: "工号",
},{
  prop: "mompartdrawingno",
  label: "部件图号",
  width: 166,
}, {
  prop: "momcomponentdrawingno",
  label: "零件图号",
  width: 166,
}, {
  prop: "mommaterial",
  label: "材质",
}, {
  prop: "momspecification",
  label: "规格",
}, {
  prop: "momsectiondistance",
  label: "节距",
}, {
  prop: "momdesignnumber",
  label: "数量",
}, {
  prop: "momblankinglength",
  label: "长度",
}, {
  prop: "mommergelength",
  label: "合并长度",
}, {
  prop: "momconversionseq1",
  label: "转序",
}, {
  prop: "momconversionseqnumber1",
  label: "转序数",
},]
// 选中项
const selections = ref<any[]>([]);
// 长度下拉列表
const lengthOpt = ref<any[]>([]);
// 零件列表
const ComponentOpt = ref<any[]>([]);


/* ✨ 3.函数声明 */
// 加载数据
function loadData(val?: string) {
  $post('/api/dgmompt/dgmomgl/v1.0/Material/querySumBlankSheetBl', {
    ...formData,
    limitlength: isPagination.pageSize,
    startpage: isPagination.pageNumber,
    partplanid: headData.ids,
    isBend: activeTab.value,
  })
    .then((res) => {
      if (res.data) {
        tableData.value = res.data || [];
        tableData.value.forEach((item: any) => {
          activeTab.value && (item.momdesignnumber = item.momrequirednumber);
        });
        isPagination.total = res.count || 0;
        if (val==='init') {
          lengthOpt.value = res.lengthList.split(',');
        }
        visible.value = true;
      }
    });
}

// Component 列表
const getComponentList = () => { 
  return $post('/api/dgmompt/dgmomgl/v1.0/Material/queryGpComponentList', {
    ssbjguid: headData.ssbjid,
    partplanid: headData.id
  }, false).then((res: any) => {
    ComponentOpt.value = res.data;
  })
}

// 初始化
function init(row: any) {
  Object.assign(headData, row);
  getComponentList();
  loadData('init');
}
// 提交查询
function submitForm() {
  isPagination.pageNumber = 1;
  loadData();
}

const openMearge = () => {
  MEARGE.value && MEARGE.value.init(selections.value);
}
// 合并长度
function mergeLength(data: any[]) {
  $post('/api/dgmompt/dgmomgl/v1.0/Material/updateMommergelength', data.map((item) => {
    return {
      id: item.id,
      momdesignnumber: item.momdesignnumber,
      mommergelength: item.mommergelength,
      mommergenumber: item.mommergenumber,
    }
  }))
    .then((res) => {
      ElMessage.success('合并成功');
      loadData();  
    });
}

// 长度汇总
function lengthSummary() {
  $post('/api/dgmompt/dgmomgl/v1.0/Material/queryLengthSummary', {
      partplanid: headData.ids,
    })
    .then((res) => {
      MEARGERESULT.value && MEARGERESULT.value.init(res.data || []);
    });
}

async function exportExcel() {
  const workbook = new ExcelJS.Workbook();
  const Sheet1 = workbook.addWorksheet('Sheet1');
  const Sheet2 = workbook.addWorksheet('Sheet2');
  const Sheet3 = workbook.addWorksheet('Sheet3');

  // 添加表头
  Sheet1.addRow(['工号', '部件图号', '零件图号', '材质', '规格', '数量', '长度', '合并长度']);
  Sheet2.addRow(['工号', '部件图号', '零件图号', '材质', '规格', '数量', '长度', '合并长度']);
  Sheet3.addRow(['工号', '部件图号', '零件图号', '材质', '规格', '数量', '长度', '合并长度']);

  // sheet页名称
  Sheet1.name = '备料';
  Sheet2.name = '弯管';
  Sheet3.name = '装配';
  
  Promise.all([
    $post('/api/dgmompt/dgmomgl/v1.0/Material/querySumBlankSheetBl', {
      ...formData,
      limitlength: 9999,
      startpage: 1,
      partplanid: headData.ids,
      isBend: 0,
    }),
    $post('/api/dgmompt/dgmomgl/v1.0/Material/querySumBlankSheetBl', {
      ...formData,
      limitlength: 9999,
      startpage: 1,
      partplanid: headData.ids,
      isBend: 1,
    }),
    $post('/api/dgmompt/dgmomgl/v1.0/Material/querySumBlankSheetBl', {
      ...formData,
      limitlength: 9999,
      startpage: 1,
      partplanid: headData.ids,
      isBend: 2,
    }),
  ]).then(async res => {

    if (res[0].data) {
      // 添加数据
      res[0].data.forEach((item:any) => {
        Sheet1.addRow([ item.momjobnumber, item.mompartdrawingno, item.momcomponentdrawingno, item.mommaterial, item.momspecification, item.momdesignnumber, item.momblankinglength, item.mommergelength]);
      });
    }
    if (res[1].data) {
      // 添加数据
      res[1].data.forEach((item:any) => {
        Sheet2.addRow([ item.momjobnumber, item.mompartdrawingno, item.momcomponentdrawingno, item.mommaterial, item.momspecification, item.momrequirednumber, item.momblankinglength, item.mommergelength]);
      });
    }
    if (res[2].data) {
      // 添加数据
      res[2].data.forEach((item:any) => {
        Sheet3.addRow([ item.momjobnumber, item.mompartdrawingno, item.momcomponentdrawingno, item.mommaterial, item.momspecification, item.momrequirednumber, item.momblankinglength, item.mommergelength]);
      });
    }

    const blob = await workbook.xlsx.writeBuffer();

    saveAs(new Blob([blob]), '料单导出.xlsx');
      
  });

}

/* ✨ 4.事件声明 */
const reset = () => {
  tableData.value = [];
  visible.value = false;
  activeTab.value = 0;
  selections.value = [];
  dataCache.blList = [];
  dataCache.zdhList = [];
  dataCache.wgList = [];
}
// 选中
const handleSelectionChange = (selection: any[]) => {
  selections.value = selection;
}
/* ✨ 5.方法声明 */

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
</style>