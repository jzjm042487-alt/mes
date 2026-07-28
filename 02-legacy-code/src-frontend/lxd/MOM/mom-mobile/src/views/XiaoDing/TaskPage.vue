<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" :card-class-name="() => 'slotBtm'">
            <template #default="{ row }">
              <el-row justify="start" style="padding:0 20px 10px 20px;" :gutter="10">
                <el-col :span="3"><el-button type="info" @click="reduce(row)">-</el-button></el-col>
                <el-col :span="8">
                  <el-input v-model="row.reportRatio" placeholder="报工百分比%" type="number"
                    @change="(val: any) => { reportChange(val, row) }" ></el-input>
                </el-col>
                <el-col :span="2" style="line-height: 1.6;font-size: 0.2rem;">%</el-col>
                <el-col :span="3"><el-button type="info" @click="add(row)">+</el-button></el-col>
                <el-col :span="6" :push="2">
                  <el-button @click="openForm(row)" type="primary">报 工</el-button>
                </el-col>
              </el-row>
            </template>
          </ListCard>

        </div>
      </div>

    </main>

    <!-- 弹窗 -->
    <UserSelect :show="drawer" :row="selectRow" @close="drawer = false" @refresh="loadData" @submit="submitForm">
    </UserSelect>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from "vue";
import ListCard from "@/components/listCard.vue";
import UserSelect from "./component/addUser.vue";
import { $get, $post } from '@/utils/request'
import { ElMessage } from "element-plus";

onMounted(() => {
  if (history.state.params) {
    // 上一个页面的传参方式：router.push({name:'PaoPingTask', state:{params:JSON.stringify(query)}})
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery, params)
  }
  loadData();
})

let routeQuery = { momlength: '', status: '', jobnumber: '', bid: '' } //上一个页面的传参

let selectRow = ref<any>({});
/* ✨  弹窗*/
let drawer = ref(false);

// =========== 2.主体列表 ===========
let listData = ref<any[]>([])

// 卡片字段
let fieldConf = [{
  label: '零件名称:',
  prop: 'componentdrawingname',
  span: 2,
}, {
  label: '材质:',
  prop: 'materialquality'
}, {
  label: '直径:',
  prop: 'diameter'
}, {
  label: '长度(L):',
  prop: 'length'
}, {
  label: '销钉总数:',
  prop: 'qty'
}, {
  label: '未完成数:',
  prop: 'uncompleteqty'
}, {
  label: '完成进度:',
  prop: 'compProgress',
  format: (val: any) => val + '%'
},]
// 查询
async function loadData() {
  let res = await $get(`/api/dgmompt/dgmomgl/v1.0/PinWelding/getPinWeldingDetailData/${routeQuery.bid}`, {})
  listData.value = res.data;
  listData.value.forEach((item:any) => {
    if (!item.reportRatio) {
      item.reportRatio=0
    }
  });
}
//打开表单
function openForm(row: any) {
  if (row.momtotalnumber < 1) {
    ElMessage.warning("请填写报工百分比")
    return;
  }
  drawer.value = true;
  selectRow.value = row;
}
// 报工百分比改变(加、减、输入)
function add(row: any) {
  if (row.reportRatio > 100 - row.compProgress) {
    row.reportRatio = 100 - row.compProgress
  } else {
    row.reportRatio = row.reportRatio * 1 + 1;
  }
  setTotalnumber(row);
}
function reduce(row: any) {
  if (row.reportRatio <= 1) {
    row.reportRatio = 0;
  } else {
    row.reportRatio -= 1;
  }
  setTotalnumber(row);
}
function reportChange(val: any, row: any) {
  if (val > 100 - row.compProgress) {
    row.reportRatio = 100 - row.compProgress;
  }else{
    row.reportRatio = row.reportRatio*1;
  }
  setTotalnumber(row);
}
// 设置报工数量
function setTotalnumber(row: any) {
  let num = Number(row.reportRatio) == 100 - row.compProgress ? (row.qty - row.finishqty) : (row.qty * row.reportRatio / 100);
  if (isNaN(num)) {
    ElMessage.error('字段错误，非法的报工数量')
  }
  // 有小数
  const intNum = Math.floor(num);
  if (num != intNum && (intNum + row.uncompleteqty * 1 < row.qty)) {
    row.momtotalnumber = intNum + 1;
  } else {
    row.momtotalnumber = intNum;
  }
}
// 提交
async function submitForm(table: any, cb: Function) {
  selectRow.value.reportWorkData = table;
  await $post("/api/dgmompt/dgmomgl/v1.0/PinWelding/reportingForWork", selectRow.value).then((res) => {
    if (res.status == 200) {
      ElMessage.success("报工成功");
      cb();
      loadData();
    } else {
      ElMessage.error("报工失败!" + res.info);
    }
  })
}

</script>

<style scoped></style>