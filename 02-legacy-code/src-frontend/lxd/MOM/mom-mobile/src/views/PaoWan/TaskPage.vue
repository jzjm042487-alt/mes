<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">

          <el-row class="el-descriptions" style="justify-content: flex-start;text-align: left;">
            <el-col v-for="(field) in headFieldConf" :span="field.span" :key="field.prop" class="card-col">
              <div style="padding: 0.1rem 0.04rem 0.1rem 0.16rem;">
                <span class="van-field__label">{{ field.label }}</span>
                <span>{{ routeQuery[field.prop] }}</span>
              </div>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" justify="end" class="aside-search">
            <el-col :span="24">
              <DialogPicker v-model="formData.momlength" :list-data="lenOpt" @submit="" title="长度筛选"
                :filter="true"></DialogPicker>
            </el-col>
          </el-row>
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" :card-class-name="() => 'slotBtm'">
            <template #default="{ row, index }">
              <el-row justify="end" style="padding:10px 20px 10px 20px;" :gutter="10">
                <el-col :span="18">
                  <el-input v-model="row.qty" placeholder="报工数量" type="number"></el-input>
                </el-col>
                <el-col :span="6">
                  <el-button @click="submitForm(row, index)" type="primary">报工</el-button>
                </el-col>
              </el-row>
            </template>
          </ListCard>

        </div>
      </div>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, reactive, computed } from "vue";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import { ElMessage } from "element-plus";
import DialogPicker from "@/components/DialogPicker.vue";


/* ✨ 变量 */
let routeQuery = reactive<{ [x: string]: any }>({ status: '', id: "" }) //上一个页面的传参
// 标签页
const activeName = ref('0')

const formData = reactive({
  momlength: '',//长度
})
// 卡片字段
const fieldConf = [{
  label: '长度:',
  prop: 'momlength',
  span: 2,
}, {
  label: '材质:',
  prop: 'mommaterialquality',
}, {
  label: '规格:',
  prop: 'momspecifications'
}, {
  label: '需求数量:',
  prop: 'momnumber'
}, {
  label: '待完成数量:',
  prop: 'momuncompnumber'
},]
const headFieldConf = [{
  label: '工号:',
  prop: 'momjobnumber',
  span: 24,
}, {
  label: '部件号:',
  prop: 'mompartno',
  span: 24,
}, {
  label: '材质:',
  prop: 'mommaterialquality',
  span: 12,
}, {
  label: '规格:',
  prop: 'momspecifications',
  span: 12,
},]

const listData = computed(() => {
  return cacheData.value.filter(item => {
    if (formData.momlength === '') {
      return true;
    }
    return item.momlength == formData.momlength;
  })
});
const cacheData = ref<any[]>([]);
const lenOpt = ref<any[]>([]);

/* ✨ 函数 */
// 查询
async function loadData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/ShotBlasting/getShotBlastingAppDetailData', {
    id: routeQuery.id,
    status: activeName.value,
  }).then(res => {
    cacheData.value = res.data;
  })
  return res;
}

// 提交
async function submitForm(row: any, index: number) {
  row.qty = row.qty * 1;
  if (row.qty < 1) {
    ElMessage.warning(`报工数不能为零`)
    return
  } else if (row.qty * 1 > row.momuncompnumber * 1) {
    ElMessage.warning(`${row.qty}超出报工最大值${row.momuncompnumber}`)
    return
  }
  let query: any = {};
  Object.assign(query, listData.value[index]);
  query.momjobnumber = routeQuery.momjobnumber;
  query.mompartno = routeQuery.mompartno;

  let res = await $post('/api/dgmompt/dgmomgl/v1.0/ShotBlasting/reportingForWork', query)

  if (res.status == 200) {
    ElMessage({
      type: "success",
      message: '报工成功！'
    })
    loadData();
  } else {
    ElMessage({
      type: "error",
      message: res.info,
    })
  }
}


/* ✨ 默认执行函数 */

onMounted(() => {
  if (history.state.params) {
    // 上一个页面的传参方式：router.push({name:'PaoPingTask', state:{params:JSON.stringify(query)}})
    const params = JSON.parse(history.state.params);
    activeName.value = history.state.activeName;
    Object.assign(routeQuery, params);
  }
  loadData().then(() => {
    const _obj: any = {};
    lenOpt.value = cacheData.value.map(item => {
      _obj[item.momlength] = 1;
    })
    lenOpt.value = Object.keys(_obj).map(item => ({ value: item, label: item })).sort((a:any, b:any) => a.value - b.value)
  });
})
</script>

<style scoped></style>