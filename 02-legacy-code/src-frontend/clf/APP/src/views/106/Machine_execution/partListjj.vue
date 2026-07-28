<template>
  <div class="body-bg fx-col">
    <main style="overflow: auto; background-color: #eff2f5; height: 100%">
      <div class="no-search">
        <div class="el-tab-pane fx-col">
          <div
            class="fx"
            v-if="partDataList.length > 0"
            style="
              justify-content: space-between;
              width: 94%;
              margin: auto;
              padding-top: 10px;
            "
          >
            <div style="font-size: 15px">
              零件列表，共有 {{ partDataList.length }} 条数据
            </div>
            <div></div>
          </div>
          <div
            :class="item.isshow ? 'center_views2' : 'center_views'"
            v-for="(item, index) in partDataList"
            @click="
              () => {
                if (item.momIsCompleted == 0) {
                  item.isshow = !item.isshow;
                }
              }
            "
            :key="index"
          >
            <div>零件序号：{{ item.momComponentNo }}</div>
            <div>零件图号：{{ item.momComponentDrawNo }}</div>
            <div style="width: 100%">零件名称：{{ item.momComponentName }}</div>
            <div>尺寸：{{ item.momComponentSize || "-" }}</div>
            <div>备注：{{ item.momNotes || "-" }}</div>
            <div style="width: 100%">计划时间：{{ item.momPlanTime }}</div>
            <div>计划数：{{ item.momPlannedQuantity }}</div>
            <div>完成数：{{ item.momCompleteQuantity }}</div>
            <div>备注：{{ item.stocckComment }}</div>
            <div>
              本次报工量：
              <el-input
                :disabled="item.momIsCompleted == 1"
                size="default"
                style="width: 40%"
                v-model.number="item.reportQuantity"
                placeholder="报工数量"
              >
              </el-input>
            </div>
            <div class="fx-c-c" style="width: 100%">
              <el-button
                type="primary"
                v-if="item.momIsCompleted == 0 && item.nums <= 0"
                @click.stop="item_change(item, 1)"
                size="small"
                >任务完成</el-button
              >
              <el-button
                type="danger"
                v-if="item.momCompleteQuantity > 0"
                @click.stop="item_change(item, 2)"
                size="small"
                >撤回</el-button
              >
            </div>
          </div>
          <div v-if="partDataList.length == 0">
            <van-empty description="暂无数据" />
          </div>
          <div style="height: 8vh"></div>
          <!-- 底部按钮 -->
          <el-row
            justify="space-around"
            v-if="partDataList.length > 0"
            class="btn-group"
          >
            <el-button
              type="primary"
              @click="buttom_click(1)"
              size="large"
              style="width: 35%"
              :disabled="btnAble"
              >返回</el-button
            >
            <el-button
              type="primary"
              @click="buttom_click(2)"
              size="large"
              style="width: 35%"
              :disabled="btnAble"
              >下一步</el-button
            >
          </el-row>
        </div>
      </div>
    </main>
  </div>
</template>
<script setup lang="ts">
import { onMounted, ref, computed } from "vue";
import { useRouter } from "vue-router";
import { $post } from "@/utils/request";
import { ElMessage, ElMessageBox } from "element-plus";
const router = useRouter();

onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery.value, params);
  }
  getCompOrderData();
});
let btnAble = computed(() => {
  return false;
});
let routeQuery:any = ref({}); //上一个页面的传参
// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any;
}
let partDataList = ref<listType[]>([]); //已完成的数据显示
// 执行修改任务状态
async function updatePlanStatus(row: any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/materialPreparationReportService106/updatePlanStatus",
    { jid: row.id, status: row.momIsCompleted == 0 ? 1 : 0 }
  );
  if (res.status == 200) {
    ElMessage.success("操作成功!");
    setTimeout(() => {
      window.history.go(-1);
      // getCompOrderData();
    }, 300);
  } else {
    ElMessage.error(res.info);
  }
}
// 撤回
async function withdrawReportData(row: any) {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/materialPreparationReportService106/withdrawReportData/1",
    row
  );
  if (res.status == 200) {
    ElMessage.success("操作成功!");
    setTimeout(() => {
      // window.history.go(-1);
      getCompOrderData();
    }, 300);
  } else {
    ElMessage.error(res.info);
  }
}
// 任务完成按钮 1、任务完成 2、任务撤回
function item_change(row: any, num: any) {
  if (num == 1) {
    let title = row.momIsCompleted == 1 ? "未完成" : "已完成";
    ElMessageBox.confirm(
      "确定要将当前数据状态改成" + title + "吗？",
      "温馨提示",
      {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      }
    )
      .then(() => {
        updatePlanStatus(row);
      })
      .catch(() => {});
  }else{
  ElMessageBox.confirm(
    "确定要撤回吗？",
    "温馨提示",
    {
      confirmButtonText: "确定",
      cancelButtonText: "取消",
      type: "warning",
    }).then(() => {
      withdrawReportData(row);
    }).catch(() => {

    });
  }
}
// 点击底部按钮
function buttom_click(e: any) {
  if (e == 1) {
    window.history.go(-1);
    return;
  }
  let arr: any[] = [];
  partDataList.value.forEach((item: any) => {
    if (item.isshow) {
      arr.push(item);
    }
  });
  if (arr.length == 0) {
    ElMessage.error("请选择零件数据！");
    return;
  }
  if (arr.length == 1) {
    router.push({
      name: "production_processesjj",
      state: {
        params: JSON.stringify(arr),
        momComponentOrderId: routeQuery.value.momComponentOrderId,
      },
    });
  } else {
    router.push({
      name: "executejj",
      state: {
        params: JSON.stringify(arr),
        momComponentOrderId: routeQuery.value.momComponentOrderId,
      },
    });
  }
  //   router.push({
  //     name: "executejj",
  //     state: {
  //       params: JSON.stringify(arr),
  //       momComponentOrderId: routeQuery.value.momComponentOrderId,
  //     },
  //   });
}
// 获取数据
async function getCompOrderData() {
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/machiningReportService106/getCompOrderData",
    {
      momJobNumber: routeQuery.value.momJobNumber,
      momComponentDrawNo: routeQuery.value.momComponentDrawNo,
      status: routeQuery.value.status,
    }
  );
  if (res.status == 200) {
    if (res.data && res.data.length > 0) {
      res.data.forEach((item: any) => {
        // 计算本次报工数量 计划数-完成数
        item.nums = item.momPlannedQuantity - item.momCompleteQuantity;
        if (item.momPlannedQuantity - item.momCompleteQuantity > 0) {
          item.reportQuantity =
            item.momPlannedQuantity - item.momCompleteQuantity;
        } else {
          item.reportQuantity = 0;
        }
        item.Child_level = [];
      });
    }
    partDataList.value = res.data || [];
  } else {
    partDataList.value = [];
    ElMessage.error(res.info);
  }
}
</script>

<style scoped>
.custom-drawer .el-drawer__container {
  z-index: 1000; /* 设置一个足够高的值 */
}
.center_views > div,
.center_views2 > div {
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

.center_view > div > div {
  padding-left: 10px;
}

.center_view > div:nth-child(1) {
  border-bottom: 1px solid #c3c0c0;
  /* padding-bottom: 10px; */
  padding-top: 0;
  width: 100%;
  padding-left: 6px;
  font-weight: 600;
  font-size: 18px;
}

.center_view > div {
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

.header-search {
  padding-bottom: 10px;
}
</style>
