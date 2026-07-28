<template>
  <div class="body-bg fx-col" v-loading="loading" element-loading-text="加载中...">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs">
        <div class="el-tab-pane fx-col">
          <!-- 搜索 -->
          <el-row :gutter="5" align="middle" justify="space-around" class="aside-search">
            <el-col :span="24">
              <el-input size="default" v-model="search.componentdrawingnumber" @keyup.enter="loadData" placeholder="零件图号">
                <template #append><el-icon @click="loadData" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>
          
          <el-descriptions class="form-card" border :column="2" style="padding: 0.1rem;">
            <el-descriptions-item label="工号:" :ref="1">{{ search.momjobnumber }}</el-descriptions-item>
            <el-descriptions-item label="部件图号:" :span="1">{{ search.partsdrawingnumber }}</el-descriptions-item>
            <el-descriptions-item label="部件图号:" :span="2">{{ search.specifications }}</el-descriptions-item>
          </el-descriptions>
          <van-divider content-position="left"
              :style="{ color: '#1989fa', borderColor: '#1989fa', padding: '0 16px' }">详情</van-divider>
          <!-- 卡片 -->
          <ListCard :Data="listData" :field-conf="fieldConf"  :column="2">
            <template #default="{ row }">
              <el-row justify="end" style="padding:0 20px 10px;margin-top: -10px;">
                <el-button @click="goLog(row)" type="primary">报工记录</el-button>
                <el-button @click="goTask(row)" type="primary">查看在制品</el-button>
                <el-button @click="submit(row)" type="primary">报 工</el-button>
              </el-row>
            </template>
          </ListCard>

        </div>
      </div>

    </main>
    <!-- 弹窗 -->
    <UserSelect :show="modalShow" :query="modalQuery"  @submit="commit" @close="closeModal" @refresh="loadData"></UserSelect>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import UserSelect from "./component/addUser.vue";
import { $get, $post } from '@/utils/request'
import { ElMessage } from "element-plus";
const router = useRouter();

/* ✨ 默认执行函数 */
onMounted(() => { 
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    search.momjobnumber = params.momjobnumber;
    search.partsdrawingnumber = params.partsdrawingnumber;
    search.specifications = params.specifications;
  }
  loadData() 
});

let loading = ref(false);
// 查询
let search = reactive({
  momjobnumber: '',
  partsdrawingnumber: '',
  length: '',
  componentdrawingnumber: '',
  specifications:''
})

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}

let listData = ref<listType[]>([])
let loadText = ref(true);//显示加载文字
// 卡片字段
let fieldConf = [{
  label: '零件图号:',
  prop: 'componentdrawingnumber',
}, {
  label: '生产状态:',
  prop: 'qty',
  format: (val: any, row: any) => { if (val == row.finishednum) { return '已完成' } return '生产中' }
}, {
  label: '拼法:',
  prop: 'spelling',
  html: (val: string, row: any) => {
    if (typeof val !== 'string') {
      return '拼法非字符'
    }
    let html = '';
    let arr = val.split(',');
    html += arr.map((item) => {
      if (item.indexOf('+') === -1) {
        return `<span>${item}</span>`;
      } else {
        let strArr = item.split('+');
        let strHtml = '';
        strHtml += strArr.map(item => `<b style='color:red'>${item}</b>`).join("<b style='color:red'>+</b>");
        return strHtml
      }
    }).join('+');
    return html + `（${row.qty}屏）`
  },
  span: 2
},]

/* ✨ 函数 */

// 加载数据
async function loadData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getSubLargeScreenPageData', search)
  if (res.status == 200) {
    listData.value = res.data;
    loadText.value = res.data.length <= 10 ? false : true;
  }
}
// 报工记录
async function goLog(obj: any) {
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getBGJLData/${obj.id}`);
  if (res.status==200&&res.data.length>0) {
    router.push({ name: 'PinPingLog', state: { params: JSON.stringify(res.data) } });
  }else{
    ElMessage.warning('没有记录');
  }
}
// 查看在制品
async function goTask(obj: any) {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/ViewWorkInProgress', obj);
  if (res.status==200&&res.data.length>0) {
    router.push({ name: 'PinPingTask', state: { params: JSON.stringify(res.data) } });
  }else{
    ElMessage.warning('没有在制品');
  }
}
// 点击报工
async function submit(row: any) {
  modalQuery.value=row;
  modalShow.value = true;
}
// 提交
function commit(user:any){
  console.log('user=>',user);
};
// 弹窗
let modalShow = ref(false);
let modalQuery = ref({});
function closeModal(){
  modalShow.value = false;
}


</script>

<style scoped>
</style>