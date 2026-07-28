<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="formData.momstatus" class="fill-tabs" @tab-change="handleClick" stretch style="height: 100%;">

        <!-- Tab1 -->
        <el-tab-pane v-model="activeTab" :label="pane.label" class="fx-col" v-for="pane in paneList" :name="pane.name">
          <el-row :gutter="5" align="middle" justify="end" class="aside-search" >
            <el-col :span="12">
              <el-input v-model="formData.jobnumber" @keyup.enter="confirmClick" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.partsdrawingnumber" @keyup.enter="confirmClick" placeholder="部件图号">
              </el-input>
            </el-col>

            <el-col :span="12">
              <div>
                <el-select v-model="formData.starttime" placeholder="年度" clearable>
                    <el-option v-for="item in yearOpt" :key="item" :label="item" :value="item">
                      {{ item }}年
                    </el-option>
                </el-select>
              </div>
            </el-col>
            <el-col :span="12">
              <div class="filter-item fx">
                <div class="fx-fill">
                  <el-select v-model="formData.endtime" placeholder="月度" clearable>
                      <el-option v-for="item in 12" :key="item" :label="item" :value="item">
                        {{ item }}月
                      </el-option>
                  </el-select>
                </div>
                <el-button type="primary" @click="loadData">
                  <el-icon><Search /></el-icon>
                </el-button>
              </div>
            </el-col>
          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" @click-card="goTask" :column="2"></ListCard>
        </el-tab-pane>

      </el-tabs>

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, onActivated, onMounted } from "vue";
import { useRouter } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from '@/utils/request'
import { reactive } from "vue";

const router = useRouter();

/* ✨ 默认执行函数 */
onActivated(() => { loadData() });

// =========== 1.头部搜索 ===========
const activeTab = ref("0");
const paneList = [
  { name: "0", label: '未完成' },
  { name: "1", label: '已完成' },
]
let yearOpt = ref<number[]>([]);

// 搜索
function confirmClick() {
  loadData();
}
let formData = reactive<{ [x: string]: any }>({
  jobnumber: "",
  partsdrawingnumber: "",//部件图号
  componentdrawingnumber: "",//零件图号
  plantime: "",
  momstatus: '0',//状态
  starttime:'',
  endtime:'',
})


// 标签页
const handleClick = (tabName: string) => {
  formData.momstatus = tabName;
  loadData();
  // 根据tabName去请求不同的数据
}

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([
])
// 卡片字段
let fieldConf = [{
  label: '工号:',
  prop: 'jobnumber'
}, {
  label: '部件号:',
  prop: 'partsdrawingnumber',
},]

/* ✨ 弹窗 */
// 查询
async function loadData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/PinWelding/getPinWeldingPageFirstData', formData)
  listData.value = res.data;
}


// 点击卡片
function goTask(query: object) {
  if (activeTab.value === "0") {
    router.push({ name: 'xiaodingDetail', state: { params: JSON.stringify(query), } })
  }
}
/* ✨5.默认执行函数 */
onMounted(() => {
  formData.starttime = new Date().getFullYear();
  formData.endtime = new Date().getMonth() + 1;
  yearOpt.value = Array.from(new Array(20), (_, i) => i + formData.starttime - 10);
})
</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}

.select-mask {
  width: 70%;
}
.filter-item{
  align-items: center;
}
</style>