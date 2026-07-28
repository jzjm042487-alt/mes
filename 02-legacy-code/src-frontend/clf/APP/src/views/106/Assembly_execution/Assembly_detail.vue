<template>
  <div class="body-bg fx-col">
    <main style="overflow: auto;background-color: #f8f8f8;height: 100%;">
      <div class="no-search">
        <div class="">
          <div>
            <div class="center_views">
              <div>零件序号：{{ routeQuery.momCompSerialNumber }}</div>
              <div>零件图号：{{ routeQuery.momCompDrawNo }}</div>
              <div>计划数：{{ routeQuery.momPlanQty }}</div>
              <div>完成数：{{ routeQuery.momCompleteQty }}</div>
              <div style="width: 100%;">零件名称：{{ routeQuery.momCompName }}</div>
            </div>
            <div class="process" v-if="routeQuery.process" v-for="(items, indexs) in routeQuery.process" :key="indexs">
              <div style="width: 100%;">工序编码：{{ items.processCode }}</div>
              <div style="width: 100%;">工序名称：{{ items.processName }}</div>
              <div style="width: 100%;">单件工时：{{ items.processHour }}</div>
            </div>
          </div>
          <!-- 报工数量 -->
          <div class="flex" style="justify-content: flex-start;text-align: left;width: 94%;margin: auto;padding-top: 10px;">
            报工数量：
            <el-input size="default" type="number" :disabled="routeQuery.nums < 1" oninput="this.value = this.value.replace(/\\D/g,'')" clearable style="width: 78%;" v-model="Reportingforwork_num" placeholder="报工数量">
            </el-input>
          </div>
          <!-- 调用人员选择组件 -->
          <div class="flex" style="justify-content: flex-start;text-align: left;width: 94%;margin: auto;padding-top: 10px;">
            报工人员：
            <div style="width: 78%;">
              <SelectUser 
                v-model="collaborateid" 
                :userList="TeamUserList" 
                placeholder="请选择报工人员"
                @change="handleUserChange"
                @clear-all="handleClearAll"
              />
            </div>
          </div>
           <!-- <div
                      class="flex"
                      style="
                        justify-content: flex-start;
                        text-align: left;
                        width: 94%;
                        margin: auto;
                        padding-top: 10px;
                      "
                    >
                      报工人员：
                      <el-select
                        v-model="collaborateid"
                        style="width: 78%"
                        multiple
                        ref="selectblur"
                        @visible-change="momallocationidVisible"
                        filterable
                        clearable
                        placeholder="请选择"
                      >
                        <el-option
                          v-for="item in TeamUserList"
                          :key="item.momEmployeeId"
                          :label="item.name"
                          :value="item.momEmployeeId"
                        >
                        </el-option>
                      </el-select>
                    </div> -->

          <div style="padding-top: 10px;text-align: left;padding-left: 15px;">报工记录</div>
          <VTable :tableData="Partselection_data" :height="'40vh'" :isIndex="false" :ispagination="false" :columns="tableDataRYPP_columns">
          </VTable>
          <div style="height: 8vh;"></div>
          <!-- 底部按钮 -->
          <el-row justify="space-around" class="btn-group" v-if="routeQuery.status == 0">
            <el-button type="primary" @click="buttom_click(1)" size="large" style="width: 35%;">返回</el-button>
            <el-button type="primary" @click="buttom_click(2)" size="large" style="width: 35%;">报工</el-button>
          </el-row>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref,onUnmounted, computed, watch, nextTick } from "vue";
import VTable from '@/components/table/index.vue';
// 引入人员选择组件
import SelectUser from '@/components/SelectUser.vue';
import { useRouter } from 'vue-router';
import { $get, $post, $put, $del } from "@/utils/request"; 
import { ElMessage } from 'element-plus';

let tableDataRYPP_columns = [
  { label: '姓名', align: 'center', width: '100', prop: 'reportWorker' },
  { label: '完成数', width: '70', align: 'center', prop: 'momCompletedQty' },
  { label: '工时', width: '70', align: 'center', prop: 'singleManHour' },
  { label: '时间', align: 'center', prop: 'reportTime' },
];

// 表单数据
let Partselection_data = ref([]) // 报工记录
let routeQuery:any = ref({}) // 上一个页面的传参
let Reportingforwork_num = ref(0) // 报工数量
let collaborateid = ref<string[]>([]) // 报工人员ID（绑定组件v-model）
let TeamUserList = ref<any[]>([]) // 人员列表

// 人员选择变化回调
const handleUserChange = (selectedIds: string[]) => {
//   console.log('选中的人员ID：', selectedIds);
  // 可添加额外的业务逻辑
};
// 监听清空全部事件
const handleClearAll = () => {
//   console.log('用户点击了清空全部');
  // 可添加清空后的业务逻辑，比如提示、重置其他数据等
//   ElMessage.info('已清空所有选中的报工人员');
};
// 点击底部按钮
async function buttom_click(e: any) {
  if (e == 1) {
    window.history.go(-1); return
  } else {
    if (routeQuery.value.nums < 1) {
      ElMessage.error('当前报工数量已报完！'); return
    }
    if (Reportingforwork_num.value < 1) {
      ElMessage.error('报工数量不能小于1'); return
    }
    if (Reportingforwork_num.value > routeQuery.value.nums) {
      ElMessage.error('报工数量不能大于' + routeQuery.value.nums); return
    }
    if (collaborateid.value.length == 0) {
      ElMessage.error('请选择报工人员'); return
    }
    let datas = {
      reportQuantity: Reportingforwork_num.value,
      userIds: collaborateid.value,
      assemblyReportData: [routeQuery.value]
    }
    let res = await $post('/api/dgmompt/dgmomgl/v1.0/assemblyReportService106/saveReportData', datas)
    if (res.status == 200) {
      ElMessage.success('报工成功!');
      setTimeout(() => {
        window.history.go(-2); return
      }, 300);
    } else {
      ElMessage.error(res.info);
    }
  }
}

// 获取报工记录数据
async function getReportData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/assemblyReportService106/getReportData', { id: routeQuery.value.id })
  if (res.status == 200) {
    Partselection_data.value = res.data
  } else {
    Partselection_data.value = []
  }
}

// 获取班组列表
async function get_teamList() {
  let res = await $post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldUserInfo");
  if (res.status == 200) {
    get_userList(res.team.id);
  } else {
    ElMessage.error("获取所在班组失败！");
  }
}

// 获取人员列表
async function get_userList(id: any) {
  let data: any = {
    "FilterConditions": [{ "filterField": "ParentID", "value": id, "lbracket": "", "rbracket": "", "relation": 0, "compare": 0, "expresstype": 0 }],
    "SortConditions": [],
    "IsUsePagination": false,
    "Pagination": { "PageIndex": 1, "PageSize": 200, "PageCount": 0, "TotalCount": 0 }
  };
  let res = await $put("/api/dgmompt/dgmomgl/v1.0/aboutuserslist_frm/extension/query?entityFilter=" + JSON.stringify(data), { "dataChange": [], "variableChange": null });
  if (res.returnValue.result) {
    res.returnValue.result.forEach((item: any) => {
      item.name = item.momEmployeeID.momEmployeeID_Name;
      item.momEmployeeId_Code = item.momEmployeeID.momEmployeeID_Code;
      item.momEmployeeId = item.momEmployeeID.momEmployeeID;
    });
    TeamUserList.value = res.returnValue.result || [];
    getuser();
  }
}

// 获取当前用户ID并默认选中
async function getuser() {
  let res = await $get('/api/runtime/sys/v1.0/websession')
  if (res.sessionId) {
    TeamUserList.value.forEach((item: any) => {
      if (res.sessionId == item.momEmployeeId_Code) {
        collaborateid.value = [item.momEmployeeId]
      }
    });
  }
}

onMounted(() => {
  // 初始化参数
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    routeQuery.value = params._value
    routeQuery.value.nums = Number(routeQuery.value.momPlanQty) - Number(routeQuery.value.momCompleteQty)
    Reportingforwork_num.value = routeQuery.value.nums
    getReportData()
  }
  // 获取人员列表
  get_teamList()
})
</script>

<style scoped>
/* 原有样式保留 */
.process>div {
  padding-top: 5px;
}
.process {
  width: 94%;
  margin: auto;
  text-align: left;
  margin-top: 14px;
  font-size: 14px;
  background-color: white;
  padding: 10px;
}
.custom-drawer .el-drawer__container {
  z-index: 1000;
}
.center_views>div,
.center_views2>div {
  width: 47%;
  font-size: 14px;
  text-align: left;
  padding-left: 3%;
  padding-top: 12px;
}
.center_views {
  display: flex;
  flex-wrap: wrap;
  width: 95%;
  margin: auto;
  padding-bottom: 10px;
  background-color: white;
  border-radius: 5px;
  margin-top: 10px;
  box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
}
.center_views2 {
  display: flex;
  flex-wrap: wrap;
  width: 95%;
  margin: auto;
  padding-bottom: 10px;
  box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
  background-color: #c8dbee;
  border-radius: 5px;
  margin-top: 10px;
}
.center_view>div>div {
  padding-left: 10px;
}
.center_view>div:nth-child(1) {
  border-bottom: 1px solid #c3c0c0;
  padding-top: 0;
  width: 100%;
  padding-left: 6px;
  font-weight: 600;
  font-size: 18px;
}
.center_view>div {
  font-size: 16px;
  text-align: left;
  padding-top: 10px;
}
.center_view {
  padding-top: 10px;
  display: flex;
  flex-wrap: wrap;
  width: 96%;
  margin: auto;
  padding-bottom: 10px;
  background-color: white;
}
.btn-group {
  width: 100%;
  position: absolute;
  bottom: 0;
  left: 0;
  z-index: 2;
  padding-top: 10px;
  padding-bottom: 10px;
}
</style>