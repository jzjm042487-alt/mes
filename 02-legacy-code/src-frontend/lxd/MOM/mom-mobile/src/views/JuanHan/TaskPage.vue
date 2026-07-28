<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
            <el-col :span="24">
              工号:{{ formData.momJobNumber }} &nbsp;&nbsp; 零件: {{ formData.componentDrawingNumber }} &nbsp;&nbsp; 共: {{ formData.total }}条
            </el-col>
          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" @click-card="details" :column="2" :card-class-name="classConf">
            <!-- <template #default="{ row,index }">
              <el-row justify="end" style="padding:10px 20px 10px 20px;" :gutter="10">
                <el-col :span="12">
                  <el-input-number v-model.number="row.num" :min="0" placeholder="报工数量"/>
                </el-col>
                <el-col :span="12">
                  <el-button @click="submitForm(row,index)" type="primary" >报工</el-button>
                </el-col>
              </el-row>
            </template> -->
          </ListCard>
          <!-- 弹窗 -->
          <UserSelect ref="USERSLECT" @refresh="loadData" @submit="onConfirm">
          </UserSelect>

        </div>
      </div>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, reactive } from "vue";
import ListCard from "@/components/listCard.vue";
import {  $post } from '@/utils/request'
import { useRouter } from "vue-router";
import { ElMessage } from "element-plus";
import UserSelect from "@/components/UserSelect.vue";
const router = useRouter();

/* ✨ 变量 */
let routeQuery = { status: '', momjobnumber: '' ,mompartsdrawingnumber:""} //上一个页面的传参


// 表单
let formData = reactive<{ [x: string]: any }>({
  canstatus: 0,//是否可操作
  total: 0,//总数
  currentPage: 1,//页数
  pageSize: 9999,
  status:0,
})
let reportId = ""; // 报工过的id,用于置顶此条记录 

// 弹窗
const USERSLECT = ref();
let clickIndex = ref(0);//点击报工的卡片序号

// 卡片字段
const fieldConf = [{
  label: '零件图号:',
  prop: 'componentDrawingNumber'
}, {
  label: '零件名称:',
  prop: 'componentDrawingName',
}, {
  label: '计划数量:',
  prop: 'qty',
}, {
  label: '完成数量:',
  prop: 'reportQty'
},]

let listData = ref<any[]>([])

/* ✨ 函数 */
// 跳转详情
function details(item:object){
  router.push({ name: 'juanhandetail', state: { params: JSON.stringify(item), activeName: formData.status } })
}
// 查询
async function loadData() {
  if (formData.status) {
    formData.canstatus = 1;
  }
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/rollWeldingReportService106/getRollWeldingDetailData', formData)
  listData.value = res.data;
  formData.total = res.total;
  listData.value.forEach((item)=>{
    item.num = item.qty - item.reportQty; // 报工数量
  })
  let topindex = -1;
  res.data.forEach((item:any, i:number) => {
    if (item.id === reportId) { topindex = i }
  })
  if (topindex >= 0) {
    let toprow = listData.value.splice(topindex, 1)[0];
    listData.value.unshift(toprow);
  }
}
// 点击报工
// async function submitForm(row: any, index: number) {
//   reportId = row.id;
//   if (row.num < 1) {
//     ElMessage.warning(`报工数不能为零`)
//     return
//   } 
//   clickIndex.value = index;
//   USERSLECT.value.init();
// }

// 确认报工
async function onConfirm(val: any[]/*选择的人员*/, cb: Function) {
  const compDataList = listData.value[clickIndex.value];
  const {num} = listData.value[clickIndex.value];
  let query: any = {
    userIds: val.map((item) => item.id), reportQuantity: num, compDataList: [{
      id: compDataList.id,
      momComponentDrawNo: compDataList.componentDrawingNumber,
      momComponentName: compDataList.componentDrawingName,
      momJobNumber: compDataList.momJobNumber,
  }] };

  const url = '/api/dgmompt/dgmomgl/v1.0/rollWeldingReportService106/rollWeldingDataReport106';
  let res = await $post(url , query)

  if (res.status == 200) {
    ElMessage({
      type: "success",
      message: '报工成功！'
    })
    USERSLECT.value.cancel();
    loadData();
  } else {
    ElMessage({
      type: "error",
      message: res.info,
    })
  }
};

const classConf = (row:any)=> (row.children||formData.status===0) ? '':'warning'

/* ✨ 默认执行函数 */

onMounted(() => {
  if (history.state.params) {
    // 上一个页面的传参方式：router.push({name:'PaoPingTask', state:{params:JSON.stringify(query)}})
    const params = JSON.parse(history.state.params);
    formData.status = history.state.activeName;
    Object.assign(formData, params);
    Object.assign(routeQuery, params)
  }
  loadData();
})
</script>

<style scoped>
.aside-search {
  position: sticky;
  top: 0;
}
</style>