<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" justify="center" class="aside-search">
            <el-col :span="19">
              <el-input size="large" v-model="search" @keyup.enter="loadData" placeholder="原料长度"
                prefix-icon="search"></el-input>
            </el-col>
            <el-col :span="3" class="card-tool">
              <el-button type="primary" plain size="default" @click="confirmClick">搜索</el-button>
            </el-col>
          </el-row>

          <ListCard :Data="listData">
            <template #default="{ row }">
              <div style="padding:10px 20px 10px 20px;">
                <el-row justify="end" :gutter="10" v-show="editAble">
                  <el-col :span="18">
                    <el-input v-model="row.applicationsnumber" placeholder="报工数量" type="number"></el-input>
                  </el-col>
                  <el-col :span="6">
                    <el-button @click="submitForm(row)" type="primary">报工</el-button>
                  </el-col>
                </el-row>
              </div>
            </template>
          </ListCard>

        </div>
      </div>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, reactive, computed } from "vue";
import ListCard from "./listCard.vue";
import { $post } from '@/utils/request'
import { ElMessage } from "element-plus";
import { deepClone } from "@/utils/tool";

onMounted(() => {
  if (history.state.params) {
    // 上一个页面的传参方式：router.push({name:'PaoPingTask', state:{params:JSON.stringify(query)}})
    const params = JSON.parse(history.state.params);
    routeQuery.status = history.state.activeName;
    Object.assign(routeQuery, params)
  }
  loadData();
})

let routeQuery = reactive({ momlength: '', status: '', jobnumber: '' }) //上一个页面的传参
let search = ref('')
// 侧边弹窗
let drawer = ref(false);
const editAble = computed(() => {
  return !Number(routeQuery.status)
})
// 点击查询
function confirmClick() {
  loadData();
  drawer.value = false
}

// =========== 2.主体列表 ===========
let listData = ref<any[]>([])
let reportLength = ""; // 报工过的管子长度,用于置顶此条记录 

// 查询
function loadData() {
  routeQuery.momlength = search.value;
  $post('/api/dgmompt/dgmomgl/v1.0/Preparation/getChamferList', routeQuery).then((res) => {
    let topindex = -1;
    listData.value = res.data;
    listData.value.forEach((item: any, i: number) => {
      if (item.momlength === reportLength) { topindex = i };
      const chamfers = item.chamfers[0]["leftChamfer"] ? item.chamfers[0] : item.chamfers[1];
      item.applicationsnumber = chamfers["planNumber"] - chamfers["completeNumber"];
      item.jobnumber = routeQuery.jobnumber;
      item.checked = [];
      if (item.chamfers[0]['leftChamfer']) {
        item.checked.push(0);
      }
      if (item.chamfers[1]['rightChamfer']) {
        item.checked.push(1);
      }
    });
    // 置顶
    if (topindex >= 0) {
      let toprow = listData.value.splice(topindex, 1)[0];
      listData.value.unshift(toprow);
    }
  })
}

// 提交
async function submitForm(row: any) {
  let max: number = 0;
  row.chamfers.some((item: any) => {
    let num = item.planNumber - item.completeNumber;
    if (num > max) {
      max = num;
      return true
    }
  })
  if (row.checked.length == 0) {
    ElMessage.warning(`请选择至少一个倒角`)
    return
  } else if (row.applicationsnumber < 1) {
    ElMessage.warning(`报工数不能为零`)
    return
  } else if (row.applicationsnumber > max) {
    ElMessage.warning(`超出报工最大值${max}`)
    return
  }
  let query = deepClone(row);
  query.chamfers = query.chamfers.filter((item: any, i: number) => row.checked.includes(i));
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/Preparation/reportingForWorkD', query)
  if (res.status == 200) {
    ElMessage.success('报工成功！');
    reportLength = row.momlength;
    loadData();
  }
}

</script>

<style scoped></style>