<template>
  <el-dialog v-model="visible" title="排序信息" :append-to-body="false" width="90%" top="3vh">
    <div style="padding: 10px 20px;" class="fx-s-c">
      <span>用 途：</span>
      <el-select v-model="formData.filterVal" placeholder="请选择" clearable multiple :style="{ width: filterWidth + 'px', minWidth: '200px' }">
          <el-option v-for="item in filterOpt" :key="item" :label="item" :value="item">
          </el-option>
      </el-select>
      <span style="margin-left: 15px;">顺 序：</span>
      <el-switch v-model="formData.sort" active-color="#13ce66" inactive-color="rgb(56, 143, 255)" active-text="正序" inactive-text="反序"
       :active-value="1" :inactive-value="0" inline-prompt></el-switch>
      <el-button type="primary" style="margin-left: auto;" @click="loadData">排 序</el-button>
    </div>
    <!-- 主体表格 -->
    <div class="edit-table fx">
      <el-col :span="4" class="filter-tree">
        <h4>原料长度</h4>
        <el-divider style="margin: 0 0 10px 0;"></el-divider>
        <!-- 树状图 -->
        <el-tree :data="treeData" :props="treeProps" accordion @node-click="handleNodeClick" ref="treeRef"
          :highlight-current="true" />
      </el-col>
      <!-- 表格主体 -->
      <VTable :columns="Columns" :table-data="tableData" v-show="!previewOk">
        <!-- 使用下划线间隔命名slot方便搜索 -->

        <template #action_slot="{ row }">
          <el-button type="" plain icon="Top" size="small" title="上移" @click="move(1, row)"></el-button>
          <el-button type="" plain icon="Bottom" size="small" title="下移" @click="move(2, row)"></el-button>
          <el-button type="primary" plain icon="Upload" size="small" title="置顶" @click="move(3, row)"></el-button>
          <el-button type="primary" plain icon="Download" size="small" title="置底" @click="move(4, row)"></el-button>
        </template>
      </VTable>
      <!-- 结果预览 -->
      <VTable :columns="previewColumns" :table-data="previewData" v-show="previewOk" :is-index="false" :cell-class="OneColor">
        <!-- 使用下划线间隔命名slot方便搜索 -->
      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset" v-show="!previewOk">取 消</el-button>
        <el-button type="" @click="cancelPreview" v-show="previewOk">取消预览</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="preview" v-show="!previewOk">预 览</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="submit" v-show="previewOk">保 存</el-button>
      </div>
    </template>

  </el-dialog>
</template>
<script lang='ts' setup>
import { computed, reactive, ref } from 'vue';
import { Theme } from "@/utils/tool";
const { __primary } = Theme;//主题默认色
import VTable from "@/components/table/index.vue";
import { colConf } from "@/components/table/VTable";
import { $get, $post } from '@/utils/request';
import { ElNotification } from 'element-plus';


// 树配置
const treeProps = {
  label: 'materiallength',
  class: "out-border",
}
let treeData = ref<any[]>([]);

/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
let previewOk = ref(false); // 是否预览
// 表格
const Columns = ref<colConf[]>([]);/* 字段 */
const previewColumns = ref<colConf[]>([]);/* 预览字段 */
//数据
const parentData = ref<any>(null);
let tableData = ref<any[]>([]);
let filterData: { [key: string]: any[] | undefined } = {}; //分组数据
const previewData = ref<any[]>([]);

const formData = reactive({
  filterVal: [], // 用途筛选值
  sort: 1,
});
const filterOpt = ref<any[]>([]); // 用途筛选选项

const filterWidth = computed(() => { 
  return formData.filterVal.length * 65 + 50;
});

/* ✨ 3.事件函数 */

// 加载数据
function loadData() {
  const row = parentData.value;
  tableData.value = [];
  for (const key in filterData) {
    if (Object.prototype.hasOwnProperty.call(filterData, key)) {
      delete filterData[key];
    }
  }
  
  $post("/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/getSortData", {
    id: row.id,
    momPurpose: formData.filterVal.join(","),
    sort: formData.sort,
  }).then((res) => {
    // tableData.value = res.data;
    // 按materiallength分组
    res.data.forEach((item: any, index: number) => {
      if (!filterData[item.materiallength]) {
        filterData[item.materiallength] = [];
      }
      filterData[item.materiallength]?.push(item);
    })
    treeData.value = Object.keys(filterData).map((key) => {
      return {
        materiallength: key,
      }
    })
    tableData.value = res.data;
    visible.value = true;
  })
}
// 初始化
function init(row: { id: string }) {
  parentData.value = row;
  reset();
  $post("/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/getSortMeterHeader", {
    id: row.id
  })
    .then((res: { data: { lm: string, zd: string }[] }) => {
      res.data.forEach((item) => {
        let field;
        switch (item.zd) {
          case "momno":
            break;
          case "momspecifications":
            field = {
              prop: item.zd,
              label: item.lm,
              width: 200
            }
            break;
          default:
            field = {
              prop: item.zd,
              label: item.lm
            }
            break;
        }
        if (field) {
          Columns.value.push(field);
          previewColumns.value.push(field);
        }
      })
      Columns.value.push({
        prop: "momno",
        label: "操作",
        slot: "action_slot",
        fixed: "right",
        width: 220
      })
      previewColumns.value.unshift({
        prop: "momno",
        label: "顺序号",
      });

    })
    .then((res) => {
      previewOk.value = false;
      loadData();
      getFilterOptions(row);
    })
}

// 获取用途筛选选项
function getFilterOptions(row:any) { 
 $get("/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/getPurpose/"+row.id, { })
   .then(res => {
     filterOpt.value = res.data;
  })
}

// 树点击
const handleNodeClick = async (data: any) => {
  tableData.value = filterData[data.materiallength] || [];
  tableData.value.forEach((item: any, index: number) => item.momno = index);
  previewOk.value = false;
}
/* ✨ 4.功能按钮函数 */
// 提交
function submit() {
  $post("/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/saveSortData", previewData.value)
    .then((res) => {
      if (res.status === 200) {
        ElNotification.success("保存成功");
        reset();
      }
    })
}
// 预览
function preview() {
  previewOk.value = true;
  let query: any[] = [];
  for (const item of Object.values(filterData)) {
    if (item) {
      item.forEach((item: any, index: number) => item.momno = index+1);
      query = Array.prototype.concat.call(query, item);
    }
  }
  previewData.value = query;
}
// 取消预览
function cancelPreview() {
  previewOk.value = false;
  previewData.value = [];
}
// 移动顺序
function move(type: number/* 1上移 2下移 3置顶 4置底 */, row: any) {
  const Arr = tableData.value;
  const i = row.momno;
  let exchangeIndex: number = -1; // 交换位置
  if (type === 1) {
    if (i > 0) {
      exchangeIndex = i - 1;
    }
  } else if (type === 2) {
    if (i < Arr.length) {
      exchangeIndex = i + 1;
    }
  } else if (type === 3) {
    const topItme =  Arr.splice(i, 1);
    Arr.unshift(topItme[0]);
  } else if (type === 4) {
    const bottomItme =  Arr.splice(i, 1);
    Arr.push(bottomItme[0]);
  }
  if (exchangeIndex >= 0) {
    [Arr[i], Arr[exchangeIndex]] = [Arr[exchangeIndex], Arr[i]];
  }
  tableData.value.forEach((item: any, index: number) => item.momno = index);
}
/* ✨ 5.默认执行函数 */
// 1序号颜色
function OneColor({ row,columnIndex }: any) {
  if (columnIndex === 0 && row.momno === 1) {
    return "red"
  }
  return "";
}
// 关闭
function reset() {
  tableData.value = [];
  Columns.value = [];
  previewColumns.value = [];
  filterData = {};
  treeData.value = [];
  visible.value = false;
  formData.filterVal = [];
  formData.sort = 1;
}

defineExpose({
  init,
})
</script>
<style scoped>
.linkhover:hover {
  cursor: pointer;
}

.sort-anima {
  transform: rotate(180deg);
}

.filter-tree {
  height: calc(100% - 5px);
  overflow-y: auto;
  padding: 10px 12px 10px 14px;
  border: 1px solid #dcdfe6;
  border-radius: 10px;
}

.tree-leaf {
  border: 1px solid #dcdfe6;
}
</style>