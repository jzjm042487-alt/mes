<template>
  <div
    class="body-bg fx-col"
    v-loading="loading"
    element-loading-text="加载中..."
  >
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden">
      <div class="fill-tabs">
        <div class="el-tab-pane fx-col">
          <!-- 搜索 -->
          <el-row
            :gutter="5"
            align="middle"
            justify="space-around"
            class="aside-search"
          >
            <el-col>
              <div style="display: flex; flex-wrap: wrap; padding-bottom: 10px">
                <div class="headerview" style="width: 100%">
                  发放时间：
                  <el-date-picker
                    style="width: 58%"
                    v-model="search.Loadingtime"
                    clearable
                    @change="Loadingtime_change"
                    type="date"
                    placeholder="发放时间"
                  />
                  <el-button
                    type="primary"
                    style="margin-left: 10px"
                    @click.stop="record_change"
                    >上料记录</el-button
                  >
                </div>
              </div>
            </el-col>
          </el-row>
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2">
            <template #default="{ row }">
              <button
                class="btn bgcolor"
                style="margin-bottom: 10px"
                @click.stop="item_change(row)"
              >
                上料
              </button>
            </template>
          </ListCard>
        </div>
      </div>
    </main>
    <!-- 上料 -->
    <el-drawer
      v-model="drawer"
      title="上料"
      :close-on-click-modal="false"
      :with-header="false"
      direction="btt"
      size="60%"
    >
      <template #default>
        <div>
          <div
            style="
              width: 100%;
              padding: 5px 0 20px 0;
              text-align: center;
              font-size: 17px;
              font-weight: 600;
            "
          >
            上料
          </div>
          <div class="flex" style="padding-bottom: 20px">
            <div>设备名称：</div>
            <el-select
              style="width: 80%"
              v-model="handleRowClickdata.momDeviceName"
              clearable
              placeholder="设备名称"
            >
              <el-option
                label="自动组队焊1#线"
                value="自动组队焊1#线"
              ></el-option>
              <el-option
                label="自动组队焊2#线"
                value="自动组队焊2#线"
              ></el-option>
              <el-option
                label="自动组队焊3#线"
                value="自动组队焊3#线"
              ></el-option>
              <el-option
                label="自动组队焊4#线"
                value="自动组队焊4#线"
              ></el-option>
            </el-select>
          </div>
          <div class="flex" style="padding-bottom: 20px">
            <div>枪号：</div>
            <el-select
              style="width: 80%"
              v-model="handleRowClickdata.momGunCode"
              clearable
              placeholder="枪号"
            >
              <el-option label="1#枪" value="1#枪"></el-option>
              <el-option label="2#枪" value="2#枪"></el-option>
              <el-option label="3#枪" value="3#枪"></el-option>
            </el-select>
          </div>
          <div class="flex">
            <div>上料时间：</div>
            <el-date-picker
              style="width: 80%"
              v-model="handleRowClickdata.momLoadingTime"
              clearable
              type="datetime"
              placeholder="上料时间"
            />
          </div>
          <div style="width: 100%; position: fixed; bottom: 20px; left: 0">
            <el-button @click="cancelclick" size="large" style="width: 35%"
              >取消</el-button
            >
            <el-button
              type="primary"
              @click="saveclick"
              size="large"
              style="width: 35%"
              >确定</el-button
            >
          </div>
        </div>
      </template>
    </el-drawer>
    <!-- 上料 -->
    <el-drawer
      v-model="recorddrawer"
      :close-on-click-modal="true"
      :with-header="false"
      direction="btt"
      size="85%"
    >
      <template #default>
        <div style="height: 90%; overflow: auto">
          <div v-if="recordList.length>0"
            class="center_views"
            v-for="(item, index) in recordList"
            :key="index"
          >
            <div>焊材名称：{{ item.momMaterialName }}</div>
             <div>焊材牌号：{{ item.momMaterialGrade }}</div>
              <div>焊材规格：{{ item.momSpecification }}</div>
             <div>检验编号：{{ item.momInspectionNumber }}</div>
              <div>枪号：{{ item.momGunCode }}</div>
            <div style="width: 100%">设备名称：{{ item.momDeviceName }}</div>
            <div style="width: 100%">上料时间：{{ item.momLoadingTime }}</div>
            <div style="width: 100%">上料人：{{ item.momLoadingWorker }}</div>
          </div>
          <div v-else><van-empty description="暂无上料记录" /></div>
        </div>
      </template>
    </el-drawer>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from "vue";
import { useRouter, useRoute } from "vue-router";
import ListCard from "@/components/listCard.vue";
import { $post } from "@/utils/request";
import utils from "@/utils/utils";
import { TabsPaneContext, ElMessage } from "element-plus";
onMounted(() => {
  document.title = "焊材上料";
  let params = {};
  params = route.query;
  search.value.Loadingtime = utils.datachange2("", "");
  loadData();
});

const route = useRoute();
let loading = ref(false);
let drawer = ref(false); // 上料弹窗
let recorddrawer = ref(false); // 上料记录弹窗
// 查询
let search = ref<any>({
  Loadingtime: "", //时间
});
// 提交参数
let submit = reactive({
  DeviceName: "", //设备名称
  Gunnumber: "", //枪号
  Loadingtime: "", //上料时间
});
interface listType {
  [x: string]: any;
}
let handleRowClickdata:any = ref({}); //当前行的数据
let listData = ref<listType[]>([]); //主列表数据
let recordList = ref<listType[]>([{}]); //上料记录
// 卡片字段
let fieldConf = [
  {
    label: "名称:",
    prop: "momMaterialName",
  },
  {
    label: "牌号:",
    prop: "momMaterialGrade",
  },
  {
    label: "规格:",
    prop: "momSpecification",
  },
  {
    label: "检验编号:",
    prop: "momInspectionNumber",
  },
  {
    label: "发放时间:",
    span: 2,
    prop: "momInOrOutBoundTime",
  },
];
// 上料记录
async function record_change() {
    let res = await $post("/api/dgmompt/dgmomgl/v1.0/materialLoading102/getMaterialLoadingRecord",{momLoadingTime:utils.datachange2("", "")});
  if (res.status == 200) {
    recorddrawer.value = true;
    if (res.data && res.data.length > 0) {
        res.data.forEach((item:any) => {
            item.momLoadingTime=utils.datachange(item.momLoadingTime,'')
        });
    }
    recordList.value = res.data || [];
  } else {
    recordList.value = [];
    ElMessage.error(res.info);
  }
}
// 领用时间选择事件
function Loadingtime_change(e: any) {
  search.value.Loadingtime = e ? utils.datachange(e, "") : "";
  loadData();
}
// 上料弹窗取消
function cancelclick() {
  drawer.value = false;
  submit=utils.resetForm(submit);
  handleRowClickdata.value = {};
}
// 上料弹窗确定事件
async function saveclick() {
  if (!handleRowClickdata.value.momDeviceName) {
    ElMessage({ message: "请选择设备名称", type: "error" });
    return;
  }
  if (!handleRowClickdata.value.momGunCode) {
    ElMessage({ message: "请选择枪号", type: "error" });
    return;
  }
  if (!handleRowClickdata.value.momLoadingTime) {
    ElMessage({ message: "请选择选择上料时间", type: "error" });
    return;
  }
  handleRowClickdata.value.momLoadingTime=utils.datachange(handleRowClickdata.value.momLoadingTime, "");
  let res = await $post("/api/dgmompt/dgmomgl/v1.0/materialLoading102/saveMaterialLoadingData",handleRowClickdata.value );
  if (res.status == 200) {
    ElMessage.success("上料成功！");
    cancelclick();
    setTimeout(() => {
      loadData();
    }, 500);
  } else {
    ElMessage.error(res.info || "上料失败！" + res.status);
  }
}
// 上料
function item_change(row: any) {
  handleRowClickdata.value = row;
  handleRowClickdata.value.momLoadingTime = utils.datachange("", "");
  drawer.value = true;
}
// 加载数据
async function loadData() {
  let res = await $post("/api/dgmompt/dgmomgl/v1.0/materialLoading102/getMaterialLoadingList",{momInOrOutBoundTime:search.value.Loadingtime});
  if (res.status == 200) {
    if (res.data && res.data.length > 0) {}
    listData.value = res.data || [];
  } else {
    listData.value = [];
    ElMessage.error(res.info);
  }
}

</script>

<style scoped>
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
.headerview {
  width: 50%;
  display: flex;
  align-items: center;
  padding-top: 8px;
}

.pd-btm {
  padding-bottom: 10px;
}

.load-text {
  padding: 50px 5px 100px 5px;
}
</style>
