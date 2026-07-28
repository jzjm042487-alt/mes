<template>
  <el-dialog v-model="visible" title="工艺卡绑定" draggable :append-to-body="false" width="90%" :before-close="closeTip"
    top="3vh">
    <!-- 主体表格 -->
    <div class="edit-table fx-col">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-bill"><i class="f-icon f-icon-page-title-record"></i></span>
          <h4>管屏信息</h4>
        </div>
        <div class="fx fx-group">
          <div class="item fx">
            <el-input v-model="headData.mompartdrawingno" placeholder="部件图号" style="width: 260px;padding-left: 20px;"
              @keyup.enter.native="loadData">
              <template #append>
                <el-dropdown trigger="click" @command="suffixChange">
                  <span>{{ suffix }}&nbsp;<el-icon color="#409eff">
                      <ArrowDown />
                    </el-icon></span>
                  <template #dropdown>
                    <el-dropdown-menu>
                      <el-dropdown-item command="MX">MX</el-dropdown-item>
                      <el-dropdown-item command="BMX">BMX</el-dropdown-item>
                      <el-dropdown-item command="PMX">PMX</el-dropdown-item>
                    </el-dropdown-menu>
                  </template>
                </el-dropdown>
              </template>
            </el-input>
            <el-button @click="loadData" type="primary" class="item" style="color: #fff;" :color="__primary">查 询</el-button>
          </div>
          <div class="item">
            <el-input v-model="fileName" placeholder="请输入文件名称"></el-input>
          </div>
          <el-button style="color: #fff;" :color="__primary" class="item" @click="edits"
            :disabled="planBtnAble">修改选中行</el-button>
        </div>
      </div>
      <!-- 表格主体 -->
      <VTable isType="checkbox" :columns="(Columns as any)" :table-data="tableData" @selection-change="selectionChange"
        v-loading="loading">
        <!-- 使用下划线间隔命名slot方便搜索 -->
        <template #file_slot="{ row }">
          <el-input v-model="row.momfilennmber" placeholder="请输入文件名称"></el-input>
        </template>
      </VTable>
    </div>
    <template #footer>
      <div class="fx-e-c ">
        <el-button type="" @click="reset">取 消</el-button>
        <el-button style="color: #fff;" :color="__primary" @click="submit">保存</el-button>
      </div>
    </template>
  </el-dialog>
</template>
<script lang='ts' setup>
import { computed, reactive, ref } from 'vue';
import { getTheme, } from "@/utils/tool";
const { __primary } = getTheme();//主题默认色
import VTable from "@/components/table/index.vue";
import { $post, } from '@/utils/request';
import { ElMessageBox, ElNotification, } from 'element-plus';
/* ✨ 1.特殊属性 */
const emit = defineEmits<{
  (event: 'submit' ,...args: any[]): void,
}>()
// 按钮禁用
const planBtnAble = computed(() => {
  return selections.value.length === 0;
})

/* ✨ 2.变量声明 */

// 弹窗
let visible = ref(false);
let loading = ref(false);
// 头部
let headData = reactive({
  mompartdrawingno: '',
  ssbjid: ''
})

let suffix = ref('MX');

let fileName = ref('');
// 表格
const Columns = [/* 字段 */
  {
    label: "零件图号",
    prop: "momcomponentdrawingno",
  }, {
    label: "零件名称",
    prop: "compname",
  },
  {
    label: "文件名称",
    prop: "momfilennmber",
    slot: "file_slot"
  },
]
//数据
let tableData = ref<any[]>([]);
//选中行
let selections = ref<any[]>([]);

/* ✨ 3.事件函数 */

//加载数据
async function loadData() {
  loading.value = true;
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/ProcessCardBindingController/queryComponentList', {
    mompartdrawingno: headData.mompartdrawingno + suffix.value,
    ssbjid: headData.ssbjid
  }, false);
  if (res.status == 200 && res.data) {
    tableData.value = res.data;
  }
  loading.value = false;
}

/* ✨ 4.功能按钮函数 */

// 保存
function submit() {
  let msg: string = '';

  let query: any = tableData.value.filter((item) => {
    item.momfilennmber = item.momfilennmber.trim();
    return item.momfilennmber
  });
  if (query.length == 0) {
    msg = '请选择文件';
  }
  if (msg) {
    ElNotification({
      title: '提示',
      message: msg,
      type: 'warning',
    })
    return;
  }
  $post('/api/dgmompt/dgmomgl/v1.0/ProcessCardBindingController/addProcessCardBinding', query).then((res: any) => {
    ElNotification({
      title: '提示',
      message: '保存成功',
      type: 'success',
    })
    emit("submit",{ "mompartdrawingno": query[0].mompartdrawingno, "ssbjid": query[0].ssbjid });
    reset();
  })
}
// 批量编辑
function edits() {
  selections.value.forEach((item: any) => {
    item.momfilennmber = fileName.value;
  })
}
// 选择后缀
function suffixChange(val: string) {
  suffix.value = val;
}

/* ✨ 5.默认执行函数 */

function selectionChange(arr: any[]) {
  selections.value = arr;
}
// 初始化
function init(row: any) {
  visible.value = true;
}
// 修改
function Edit(row: any) {
  headData.ssbjid = row.ssbjid;
  loadData();
  visible.value = true;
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
// 关闭
function reset() {
  tableData.value = [];
  headData.mompartdrawingno = '';
  headData.ssbjid = '';
  visible.value = false;
}

defineExpose({
  init,
  Edit,
})
</script>
<style scoped>
.table-box {
  height: 400px;
}
</style>