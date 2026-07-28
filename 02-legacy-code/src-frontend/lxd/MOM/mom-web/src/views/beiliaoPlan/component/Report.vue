<template>
  <el-dialog v-model="visible" :title="'详情'" width="90%" top="3vh" >
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-s-c">
      </div>
      <!-- 表格主体 -->
      <VTable :columns="Columns" :table-data="showData" is-type="default" @selection-change="selectChange" ref="TABLE"
        :cell-class="disableClass" :is-pagination="isPagination" @handle-page-number="handlePageNumber">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #sort_slot="{ col }">
          <div @click="sortHandle" class="linkhover" title="按数量、原料长度进行排序">
            {{ col.label }} <el-icon color="#2A87FF" :class="{ 'sort-anima': sortOK }" style="transition: 0.3s;">
              <Sort />
            </el-icon>
          </div>
        </template>

      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="submit" :disabled="saveAble">下 发</el-button>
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
import { $post } from '@/utils/request';
import { ElNotification } from 'element-plus';

defineEmits<{
  (event: 'submit', data: any[]): void,
}>()

const saveAble = computed(() => {
  return selections.value.length === 0;
})
/* ✨ 2.变量声明 */

let parentId = "";
// 弹窗
let visible = ref(false);
let sortOK = ref(false); // 是否排序

// 表格
const TABLE = ref<any>(); // 表格实例
const checkAll = ref(false); // 全选
const Columns = ref<colConf[]>([]);/* 字段 */
const selections = ref<any[]>([]); // 选中行
//数据
let tableData = ref<any[]>([]);

// 分页器
const isPagination = reactive({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [ 20, 30, 50],
  total: 0,
})

const handlePageNumber = () => {

}

const showData = computed(() => {
  isPagination.total = tableData.value.length;
  return tableData.value.slice(
    (isPagination.pageNumber - 1) * isPagination.pageSize,
    isPagination.pageSize*isPagination.pageNumber
  )
})

/* ✨ 3.事件函数 */

// 加载数据
function loadData() {
  selections.value = [];
  $post("/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/getSortData", {
    id: parentId,
    status: 0,
  }).then((res) => {
    tableData.value = res.data;
    if (res.data.some((item: { momno: number; }) => item.momno)) {
      tableData.value.sort((a: any, b: any) => a.momno - b.momno);
    } else {
      tableData.value.forEach((item: any, i: number) => {
        item.momno = i + 1;
      });
    }
    visible.value = true;
  })
}
// 初始化
function init(row: { id: string }, type: number | string) {
  parentId = row.id;
  $post("/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/getSortMeterHeader", {
    id: parentId
  })
    .then((res: { data: { lm: string, zd: string }[] }) => {
      Columns.value = [];
      res.data.map((item) => {
        let field;
        switch (item.zd) {
          case "momno":
            //   field = {
            //     prop: item.zd,
            //     label: item.lm,
            //     slot: "no_slot"
            //   }
            break;
          case "momnumber":
            field = {
              prop: item.zd,
              label: item.lm,
              header: "sort_slot"
            }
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
        }
      })
    })
    .then((res) => {
      loadData();
    })
}
/* ✨ 4.功能按钮函数 */
// 提交
function submit() {
  const ids = selections.value.map((item: any) => item.id).join(',');
  $post('/api/dgmompt/dgmomgl/v1.0/MaterialPreparation/getIssued', { ids }).then((res) => {
    if (res.status === 200) {
      visible.value = false;
      ElNotification({
        type: "success",
        message: "下发成功"
      })
    }
  })
}
// 排序
function sortHandle() {
  tableData.value.sort((a: any, b: any) => {
    let lab;
    if (sortOK.value) {
      lab = a.momnumber === b.momnumber ? a.materiallength - b.materiallength : a.momnumber - b.momnumber;
    } else {
      lab = a.momnumber === b.momnumber ? b.materiallength - a.materiallength : b.momnumber - a.momnumber;
    }
    return lab;
  });
  sortOK.value = !sortOK.value;
  tableData.value.forEach((item: any, i: number) => {
    item.momno = i + 1;
  });
}
/* ✨ 5.默认执行函数 */
// 行点击
function selectChange(arr: any[], cb: Function) {
  if (checkAll.value) {
      if (arr.length === tableData.value.length) {
        checkAll.value = false;
        TABLE.value.clearSelection();
        selections.value = [];
      }
    } else {
      if (arr.length === tableData.value.length) {
        checkAll.value = true;
      }
    }
    selections.value = arr.filter((item: any) => {
      if (item.status == "1") {
        cb(item, false);
        return false;
      }
      return true;
    })
}
// 禁用
function disableClass(data: any) {
  if (data.row.status == "1") {
    return 'grey'
  }
}
// 关闭
function reset() {
  tableData.value = [];
  Columns.value = [];
  visible.value = false;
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
</style>