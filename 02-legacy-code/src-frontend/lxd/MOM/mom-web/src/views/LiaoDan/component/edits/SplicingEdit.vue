<template>
  <el-dialog v-model="visible" title="手动录入拼屏信息" :append-to-body="false" width="90%" top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
      </div>
      <!-- 表格主体 -->
      <VTable :columns="(columnsInfo as any)" :table-data="tableData">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #momrequirednumberA_slot="{ row }">
          <el-input v-model="row.momsplicingscreenform" placeholder="拼屏形式"></el-input>
        </template>

      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">关 闭</el-button>
        <el-button type="primary" @click="Save">确 认</el-button>
      </div>
    </template>

  </el-dialog>
</template>
<script lang='ts' setup>
import { ref } from 'vue';
import VTable from "@/components/table/index.vue";
import { $post } from '@/utils/request';
import { ElMessage } from 'element-plus';

/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
// 头部
const query = ref<any>({});
// 表格
// 自动焊
const columnsInfo = [ {
    prop: "momdesignlength",
    label: "设计长度",
  }, {
    prop: "momrequiredlength",
    label: "实际长度",
  }, {
    prop: "momsplicingscreenform",
    label: "拼屏形式",
    slot: "momrequirednumberA_slot"
  }, {
    prop: "momrequirednumber",
    label: "管子数量",
  }, {
    prop: "momsectiondistance",
    label: "节距",
  }, {
    prop: "momsplicingscreengroup",
    label: "拼屏组",
  }, {
    prop: "momsplicingscreenorder",
    label: "拼屏顺序",
  }, {
    prop: "momflatsteelwidth",
    label: "扁钢宽度",
  }, {
    prop: "momweldingposition1",
    label: "焊接左",
  }, {
    prop: "momweldingposition2",
    label: "焊接右",
  }, {
    prop: "momgascuttingform",
    label: "气割形式",
  },]
//数据
let tableData = ref<any[]>([]);

/* ✨ 3.事件函数 */


/* ✨ 4.功能按钮函数 */
function Save() {
  const flag = tableData.value.some((item: any) => {
    item.momsplicingscreenform = item.momsplicingscreenform.trim();
    if (!item.momsplicingscreenform) {
      ElMessage.error('拼屏形式不能为空');
      return true;
    }
  });
  if (flag) {
    return;
  }
  // 根据 id 找到 对应的数据将momsplicingscreenform赋值
  const zdhList = query.value.zdhList;
  zdhList.forEach((item: any) => {
    const index = tableData.value.findIndex((i: any) => i.id === item.id);
    if (index !== -1) {
      item.momsplicingscreenform = tableData.value[index].momsplicingscreenform;
    }
  });
  $post("/api/dgmompt/dgmomgl/v1.0/Material/addOnlineBlankingSheet", query.value).then((res: any) => {
    ElMessage.success('保存成功');
    visible.value = false;
  })
}

/* ✨ 5.默认执行函数 */


// 初始化
function init(data: {zdhList: any[]}) {
  query.value = data;
  tableData.value = data.zdhList;
  visible.value = true;
}
// 关闭
function reset() {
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
</style>