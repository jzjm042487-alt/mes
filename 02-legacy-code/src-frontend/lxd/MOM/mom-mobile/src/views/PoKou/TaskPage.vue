<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search" v-if="false">
            <el-col :span="24">
              <el-select v-model="formData.canstatus" @change="confirmClick" style="width: 100%;" placeholder="状态">
                <el-option label="可加工" :value="0"></el-option>
                <el-option label="不可加工" :value="1"></el-option>
              </el-select>
            </el-col>
          </el-row>

          <TreeListCard :Data="listData" :field-conf="fieldConf" :column="2" :children-conf="childrenConf" :card-class-name="classConf"
          @get-children="loadChildrenData">
            <template #default="{ row,index }">
              <el-row justify="end" style="padding:10px 20px 10px 20px;" :gutter="10" v-if="!formData.status">
                <el-col :span="12">
                  <el-input-number v-model.number="row.qty" :min="0" placeholder="报工数量"/>
                </el-col>
                <el-col :span="12">
                  <el-button @click="OverForm(row,index)" type="success" :disabled="row.headcount!=0">完工</el-button>
                  <el-button @click="submitForm(row,index)" type="primary" :disabled="row.canstatus!=1">报工</el-button>
                </el-col>
              </el-row>
            </template>
          </TreeListCard>
          <!-- 弹窗 -->
          <UserSelect  @refresh="loadData" @submit="onConfirm" ref="USERSLECT">
          </UserSelect>

        </div>
      </div>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, reactive } from "vue";
import TreeListCard from "@/components/TreeListCard.vue";
import { $get, $post } from '@/utils/request'
import { ElMessage } from "element-plus";
import UserSelect from "@/components/UserSelect.vue";


/* ✨ 变量 */
let routeQuery = { status: '', momjobnumber: '' ,mompartsdrawingnumber:""} //上一个页面的传参


// 表单
let formData = reactive<{ [x: string]: any }>({
  canstatus: 0,//是否可操作
  total: 0,//总数
  currentPage: 1,//页数
  pageSize: 9999,
  status:"0",
})
let reportId = ""; // 报工过的id,用于置顶此条记录 

// 弹窗
const USERSLECT = ref();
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
  label: '材质:',
  prop: 'mommaterialquality',
}, {
  label: '规格:',
  prop: 'momspecifications',
}, {
  label: '头数:',
  prop: 'headcount'
},{
  label: '已完成头数:',
  prop: 'momcompheadcount'
},]
const childrenConf = [{
  label: '零件图号:',
  prop:"componentdrawingnumber"
},{
  label: '数量:',
  prop:"momcompletedquantno"
},{
  label: '报工人:',
  prop:"reporter"
},{
  label: '报工时间:',
  prop:"reporttime"
},]

let listData = ref<any[]>([])
const classConf = (row:any)=> (row.children||formData.status===0) ? '':'warning'

/* ✨ 函数 */
// 查询
async function loadData() {
  if (formData.status) {
    formData.canstatus = 1;
  }
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/finishededge/selectFinishedEdgeDetailListData', formData)
  listData.value = res.data;
  listData.value.forEach((item)=>{
      item.children = formData.status ? [] : true;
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
// 加载子数据
async function loadChildrenData(row: any,index: number) {
  //点击展开
  row.expend = !row.expend;
  if (row.expend) {
    let res = await $get(`/api/dgmompt/dgmomgl/v1.0/gasCutting/getBGJLData/${row.did}`, {})
    let data: any[] = res.data||[];
    row.children = data;
    listData.value.splice(index + 1, 0, ...data);
  } else {
    listData.value.splice(index + 1, row.children.length);
  }
}
// 点击查询
function confirmClick() {
  loadData();
}
// 点击报工
async function submitForm(row: any, index: number) {
  reportId = row.id;
  if (row.qty < 1) {
    ElMessage.warning(`报工数不能为零`)
    return
  } else if (row.qty > row.headcount*1-row.momcompheadcount) {
    if (row.headcount != 0) {
      ElMessage.warning(`${row.qty}超出报工最大值${row.headcount-row.momcompheadcount}`)
      return
    }
  }
  clickIndex.value = index;
  USERSLECT.value.init();
}

// 确认报工
async function onConfirm(val: any[]/*选择的人员*/, cb: Function) {
  let query: any = { collaborator: '', id: '', qty: '' };
  Object.assign(query, listData.value[clickIndex.value]);
  query.collaborator = val.map((item)=>item.id);
  query.teamIds = val.map((item) => item.teamId);
  
  const url = query.headcount == 0 && reportId == "" ? '/api/dgmompt/dgmomgl/v1.0/finishededge/completedFinishedEdgeData' : '/api/dgmompt/dgmomgl/v1.0/finishededge/reportingFinishedEdgeData';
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

// 完工
async function OverForm(row: any, index: number) {
  reportId = "";
  clickIndex.value = index;
  USERSLECT.value.init();
}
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