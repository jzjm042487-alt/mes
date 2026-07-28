<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
            <el-col :span="24">
              <el-select v-model="formData.canstatus" @change="confirmClick" style="width: 100%;" placeholder="状态">
                <el-option label="可发运" value="0"></el-option>
                <el-option label="不可发运" value="1"></el-option>
              </el-select>
            </el-col>
            <el-pagination :total="formData.total" v-model:current-page="formData.currentPage" small :pager-count="5"
              :page-size="formData.pageSize" @current-change="loadData" layout="total, prev, pager, next ,slot" background
              style="margin: 0 0 0 auto;"></el-pagination>
          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" :card-class-name="() => 'slotBtm'">
            <template #default="{ row,index }">
              <el-row justify="end" style="padding:10px 20px 10px 20px;" :gutter="10">
                <el-col :span="18">
                  <el-input v-model="row.qty" placeholder="报工数量" type="number"></el-input>
                </el-col>
                <el-col :span="6">
                  <el-button @click="submitForm(row,index)" type="primary">报工</el-button>
                </el-col>
              </el-row>
            </template>
          </ListCard>
          <!-- 弹窗 -->
          <UserSelect :show="drawer" @close="drawer = false" @refresh="loadData" @submit="onConfirm">
          </UserSelect>

        </div>
      </div>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, reactive } from "vue";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import { ElMessage } from "element-plus";
import UserSelect from "@/components/addUser.vue";


/* ✨ 变量 */
let routeQuery = { status: '', momjobnumber: '' ,mompartsdrawingnumber:""} //上一个页面的传参


// 表单
let formData = reactive<{ [x: string]: any }>({
  canstatus: '0',//是否可操作
  total: 0,//总数
  currentPage: 1,//页数
  pageSize: 10,
  status:"0",
})

// 弹窗
let drawer = ref(false);
let clickIndex = ref(0);//点击报工的卡片序号

// 卡片字段
const fieldConf = [{
  label: '零件图号:',
  prop: 'componentdrawingnumber',
  span: 2,
}, {
  label: '批次号:',
  prop: 'nos'
}, {
  label: '状态:',
  prop: 'canstatus',
  format: (val:any)=>val==1?'可发运':'不可发运'
}, {
  label: '计划数量:',
  prop: 'momplanquantity'
},]

let listData = ref<any[]>([
])

/* ✨ 函数 */
// 查询
async function loadData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/shipping/selectShippingDetailListData', formData)
  listData.value = res.data;
}
// 点击查询
function confirmClick() {
  formData.currentPage = 1;
  loadData();
}
// 提交
async function submitForm(row: any, index: number) {
  if (row.qty < 1) {
    ElMessage.warning(`报工数不能为零`)
    return
  } else if (row.qty > row.momplanquantity*1) {
    ElMessage.warning(`${row.qty}超出报工最大值${row.momplanquantity}`)
    return
  }
  clickIndex.value = index;
  drawer.value = true;
}

// 确认报工
async function onConfirm(val: any[]/*选择的人员*/, cb: Function) {

  let query: any = { collaborator: '', id: '', qty: '' };
  Object.assign(query, listData.value[clickIndex.value]);
  query.collaborator = val.map((item)=>item.id);
  query.teamIds = val.map((item)=>item.sysOrgId);

  let res = await $post('/api/dgmompt/dgmomgl/v1.0/shipping/reportingShippingData', query)

  if (res.status == 200) {
    ElMessage({
      type: "success",
      message: '报工成功！'
    })
    cb();
  } else {
    ElMessage({
      type: "error",
      message: res.info,
    })
  }
};


/* ✨ 默认执行函数 */

onMounted(() => {
  if (history.state.params) {
    // 上一个页面的传参方式：router.push({name:'PaoPingTask', state:{params:JSON.stringify(query)}})
    const params = JSON.parse(history.state.params);
    formData.status = history.state.activeName;
    formData.mompartsdrawingnumber=params.mompartsdrawingnumber;
    formData.momjobnumber=params.momjobnumber;
    Object.assign(routeQuery, params)
  }
  loadData();
})
</script>

<style scoped></style>