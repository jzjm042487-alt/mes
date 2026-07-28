<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="formData.status" class="fill-tabs" @tab-change="tabChange" stretch style="height: 100%;">

        <el-tab-pane :label="pane.label" class="fx-col dbl-search" v-for="pane in paneList" :name="pane.name">
          <!-- 搜索 -->
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
            <el-col :span="12">
              <el-input v-model="formData.momjobnumber" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.mompartno" placeholder="部件图号">
                <template #append><el-icon @click.stop="loadData" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>

          <!-- 卡片列表 -->
          <ListCard :Data="listData" :field-conf="fieldConf" :card-class-name="cardClass" :column="2">
            <template #qty_slot="{ row }">
              <el-input size="default" v-model.number="row.momnumber" type="number" @keyup.enter="loadData" placeholder="报工数量" style="width: 90px;"></el-input>
            </template>
            <template #default="{ row, index }">
              <div style="width: 93%;margin: auto;padding-bottom: 20px;" v-if="!formData.status">
                <el-row style="margin-top: 14px;">
                  <el-col :span="8">
                    <el-button @click="sopView(row)" size="default" type="primary">SOP查看</el-button>
                  </el-col>
                  <el-col :span="8">
                    <el-button @click="changeInfo(row)" size="default" type="primary">临改信息</el-button>
                  </el-col>
                  <el-col :span="8">
                    <el-button @click="submitForm(row, index)" size="default" type="primary">报 工</el-button>
                  </el-col>
                </el-row>
              </div>
            </template>
          </ListCard>
        </el-tab-pane>

      </el-tabs>
    </main>

    <el-drawer v-model="drawerShow" direction="btt" class="drawer-header" size="65%">
      <el-table :data="sopList" style="padding-bottom: 20px;" border >
        <el-table-column label="SOP名称" prop="sopName" align="center"></el-table-column>
        <el-table-column label="文件名称" prop="fileName" align="center"></el-table-column>
        <el-table-column label="操作" prop="fileName" align="center">
          <template #default="{ row }">
            <el-button type="text" @click="toPdfViewer(row)">查看</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-drawer>
    <el-drawer v-model="infoShow" direction="btt" class="drawer-header" size="85%">
      <div style="height: 80vh;" class="fx-col">
        <ListCard :Data="changeList" :field-conf="changeColumns" :column="2">
        </ListCard>
      </div>
    </el-drawer>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onActivated } from "vue";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import { ElMessage } from "element-plus";
import { filterParmsFormat } from "@/utils/tool";
import router from "@/router";

/*✨ 1.特殊属性 */
interface listType {
  [x: string]: any,
}

/* *✨ 2.变量声明 */
// 标签页
const paneList = [
  { name: 0, label: '未完成' },
  { name: 1, label: '已完成' },
]
// 表单
let formData = reactive<{ [x: string]: any }>({
  momjobnumber: "",//工号
  mompartno: "",//部件图号
  compno: [""],//零件图号
  momrow: 1,
  status: 0,
})
// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 100,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})

const drawerShow = ref(false);
const infoShow = ref(false);
const changeList = ref<any[]>([]);
const changeColumns = [
  {
    label: "工号",
    prop: "momjobnumber",
  }, {
    label: "部件图号",
    prop: "mompartdrawingno",
  }, {
    label: "临改号",
    prop: "tempmodno",
    span: 2,
  }, {
    label: "创建时间",
    prop: "momcreateedit_createdon",
    span: 2,
  }, {
    label: "创建人",
    prop: "momcreateedit_createdby",
    span: 2,
  },{
    label: "内容",
    prop: "affectedprocess",
    span: 2,
  }, 
]
const sopList = ref<any[]>([]);
// 卡片列表
let listData = ref<listType[]>([]);
// 卡片字段
let fieldConf = [{
  label: '工号:',
  prop: 'momjobnumber',
}, {
  label: '部件号:',
  prop: 'mompartno'
}, {
  label: '零件图号:',
  prop: 'momcompno',
}, {
  label: '连续管段:',
  prop: 'nos',
}, {
  label: '弯曲半径:',
  prop: 'mombendradius',
}, {
  label: '单根弯头数量:',
  prop: 'mombendnumber',
}, {
  label: '需求数量:',
  prop: 'qty',
}, {
  label: '完成数量:',
  prop: 'compqty',
}, {
  label: '管子长度:',
  prop: 'momlengthstr',
}, {
  label: '报工数量:',
  prop: 'momnumber',
  slot: 'qty_slot'
},]


/* ✨3.事件函数 */

// 查询、加载
async function loadData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/ManualElbow/getCompData', formData)
  listData.value = res.data;
}

/* ✨4.功能按钮函数 */

// 点击tab切换
const tabChange = (tabName: string) => {
  loadData();
}
// 报工
async function submitForm(row: any, index: number) {
  if (row.momnumber < 1) {
    ElMessage.warning(`报工数不能为零`)
    return
  } else if (row.momnumber * 1 > row.qty - row.compqty) {
    ElMessage.warning(`超出报工最大值`)
    return
  }
  $post('/api/dgmompt/dgmomgl/v1.0/ManualElbow/saveData', row).then((res) => {
    ElMessage.success("报工成功");
    loadData();
  })
}
// SOP查看
function sopView(row: any) {
  const data = filterParmsFormat([
    { compare: 0, filed: "standardProcessId_MomProcessCode", value: 'S132301120' },
  ])
  $post('/api/dgmompt/dgmomgl/v1.0/sopinfopage_frm/extension/filter',data).then((res) => {
    if (res.returnValue.result.length > 0) {
      drawerShow.value = true;
      sopList.value = res.returnValue.result;
    }else{
      ElMessage.warning("暂无数据")
    }
  })
}
function toPdfViewer(row: any) {
  router.push({ path: '/PdfViewer', state:{ url: '/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/'+ row.attachmentId } })
}

// 临改信息
function changeInfo(row: any) { 
  let query = {
    startpage: isPagination.value.pageNumber,
    limitlength: isPagination.value.pageSize,
    momjobnumber: row.momjobnumber, // 工号
    mompartdrawingno: row.mompartno, // 部件号
  };
  $post('/api/dgmompt/dgmomgl/v1.0/partChangeInfo/queryDataList', query).then((res: any) => { 
    changeList.value = res.data || [];
    isPagination.value.total = res.count || 0;
    infoShow.value = true;
  });
}
// 点击卡片
function cardClass() {
  return "slotBtm"
}
/* ✨5.默认执行函数 */
onActivated(() => { });
</script>

<style scoped></style>