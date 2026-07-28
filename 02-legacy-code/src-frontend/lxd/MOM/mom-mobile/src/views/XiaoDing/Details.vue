<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <div class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" justify="end" class="aside-search" >
            <el-col :span="12">
              <div style="position: relative;" class="filter-item fx-c-c">
                <div class="select-mask" @click="drawerOpen(1)"></div>
                <el-input size="default" v-model="momendtime" placeholder="计划日期" prefix-icon="Calendar">
                </el-input>
              </div>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.componentdrawingnumber" @keyup.enter="confirmClick" placeholder="零件图号">
                <template #append><el-icon @click="confirmClick" style="color:#409eff ;">
                    <Search />
                  </el-icon></template>
              </el-input>
            </el-col>
          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" @click-card="goTask" :column="2"></ListCard>
        </div>
      </div>
    </div>
    <!-- 弹窗等 -->
    <el-drawer v-model="drawerShow" direction="btt" class="drawer-header" size="45%">

      <van-date-picker v-if="drawerType === 1" v-model="formData.time" title="选择日期" :formatter="formatter"
        :min-date="minDate" @confirm="drawerConfirm" @cancel="drawerClose" :loading="selectLoading"
        cancel-button-text="清空" />

    </el-drawer>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import { reactive } from "vue";

const router = useRouter();
const routeQuery = { jobnumber: '', partsdrawingnumber: '' } //上一个页面的传参

/* ✨ 默认执行函数 */
onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery, params);
    formData.jobnumber = routeQuery.jobnumber;
    formData.partsdrawingnumber = routeQuery.partsdrawingnumber;
    formData.momstatus = params.momstatus;
    loadData();
  } else {
    throw new Error('非法跳转！')
  }
})
// =========== 1.头部搜索 ===========

// 搜索
function confirmClick() {
  loadData();
}
let formData = reactive({
  jobnumber: "",
  partsdrawingnumber: "",//部件图号
  componentdrawingnumber: "",//零件图号
  time: [""],//计划时间
  plantime: "",
  momstatus: '0',//状态
})



// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([
])
// 卡片字段
let fieldConf = [{
  label: '批次号:',
  prop: 'batno'
},{
  label: '工号:',
  prop: 'jobnumber'
}, {
  label: '部件号:',
  prop: 'partsdrawingnumber',
}, {
  label: '零件图号:',
  prop: 'componentdrawingnumber'
}, {
  label: '计划日期:',
  prop: 'plantime',
  format: (val: string) => val.substring(0, 10)
},]

/* ✨ 弹窗 */
let drawerShow = ref(false);
let drawerType = ref(0);
let selectLoading = ref(false);
const minDate = new Date(2023, 0, 1)
//日期回显
let momendtime = computed(() => {
  if (formData.time[0] === '') {
    return ''
  }
  return formData.time.join('-');
});
// 日期选择器格式化
const formatter = (type: string, option: any) => {
  if (type === 'year') {
    option.text += '年';
  }
  if (type === 'month') {
    option.text += '月';
  }
  if (type === 'day') {
    option.text += '日';
  }
  return option;
};
// 查询
async function loadData() {
  formData.plantime = momendtime.value;
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/PinWelding/getPinWeldingPageData', formData)
  listData.value = res.data;
}

//打开弹窗选择
function drawerOpen(type: number) {
  drawerType.value = type;
  drawerShow.value = true;
}

//弹窗清空
function drawerClose() {
  switch (drawerType.value) {
    case 1:
      formData.time.fill('');
      break;
    default:
      break;
  }
  loadData();
  drawerShow.value = false;
}
// 弹窗确认
function drawerConfirm(e: { selectedValues: any }) {
  const { selectedValues } = e;
  switch (drawerType.value) {
    case 1:
      formData.time = selectedValues;
      break;
    default:
      break;
  }
  loadData();
  drawerShow.value = false;
}

// 点击卡片
function goTask(query: object) {
  router.push({ name: 'xiaodingTask', state: { params: JSON.stringify(query), activeName: formData.momstatus } })
}
</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}

.select-mask {
  width: 70%;
}
</style>