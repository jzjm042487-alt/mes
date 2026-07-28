<template>
  <div class="body-bg fx-col">
    <main style="overflow: auto; background-color: #eff2f5; height: 100%">
      <div class="no-search">
        <div class="el-tab-pane fx-col">
          <div v-for="(item, index) in idsDataList" :key="index">
            <div class="center_views">
              <div>零件序号：{{ item.momComponentNo }}</div>
              <div>零件图号：{{ item.momComponentDrawNo }}</div>
              <div style="width: 100%">
                零件名称：{{ item.momComponentName }}
              </div>
              <div>尺寸：{{ item.momComponentSize || "-" }}</div>
              <div v-if="idsDataList.length > 1">
                本次报工量：
                <el-input
                  size="default"
                  style="width: 40%"
                  v-model.number="item.reportQuantity"
                  placeholder="报工数量"
                >
                </el-input>
              </div>
              <div>计划数：{{ item.momPlannedQuantity }}</div>
              <div>完成数：{{ item.momCompleteQuantity }}</div>
            </div>
            <div
              class="child"
              v-for="(items, indexs) in item.Child_level"
              :key="indexs"
            >
              <div style="width: 100%">工序名称：{{ items.processName }}</div>
              <div class="flex" style="padding-top: 5px">
                <div>工序编码：{{ items.processCode }}</div>
                <div style="width: 50%">工序工时：{{ items.processHour }}</div>
              </div>
            </div>
          </div>
          <!-- 报工数量 -->
          <div
            v-if="idsDataList.length < 2"
            class="flex"
            style="
              justify-content: flex-start;
              text-align: left;
              width: 94%;
              margin: auto;
              padding-top: 10px;
            "
          >
            报工数量：
            <el-input
              size="default"
              type="number"
              oninput="this.value = this.value.replace(/\\D/g,'')"
              clearable
              style="width: 78%"
              v-model="Reportingforwork_num"
              placeholder="报工数量"
            >
            </el-input>
          </div>
          <!-- 调用人员选择组件 -->
          <!-- <div class="flex" style="justify-content: flex-start;text-align: left;width: 94%;margin: auto;padding-top: 10px;">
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
          </div> -->
          <div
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
          </div>
          <div
            class="flex"
            style="
              justify-content: flex-start;
              text-align: left;
              width: 94%;
              margin: auto;
              padding-top: 10px;
            "
          >
            <span style="padding-right: 30px">备注：</span>
            <el-input
              size="default"
              clearable
              style="width: 78%"
              v-model="machiningComment"
              placeholder="备注"
            >
            </el-input>
          </div>
          <div style="height: 8vh"></div>
          <!-- 底部按钮 -->
          <el-row justify="space-around" class="btn-group">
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
              >报工</el-button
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
import { $get, $post, $put, $del } from "@/utils/request";
import { ElMessage } from "element-plus";
const selectblur = ref(); //人员下拉框
function momallocationidVisible(data: any) {
  if (!data) {
    selectblur.value.blur();
  }
}
onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery.value, history.state);
    idsDataList.value = params;
    if (params[0].momPlannedQuantity - params[0].momCompleteQuantity < 1) {
      Reportingforwork_num.value = 0;
    } else {
      Reportingforwork_num.value =
        params[0].momPlannedQuantity - params[0].momCompleteQuantity;
    }
  }
  get_teamList();
});
let btnAble = computed(() => {
  return false;
});
// 表单
let routeQuery = ref({}); //上一个页面的传参
let Reportingforwork_num = ref(); //报工数量
let machiningComment = ref(""); //备注
let collaborateid:any = ref([]); //报工人员多选
let TeamUserList = ref<listType[]>([]); //人员下拉选择数据
// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any;
}
let idsDataList = ref<listType[]>([]); //上个页面穿过来的数据

// 点击底部按钮
async function buttom_click(e: any) {
  if (e == 1) {
    window.history.go(-1);
    return;
  } else {
    if (idsDataList.value.length < 2 && Reportingforwork_num.value < 1) {
      ElMessage.error("报工数量不能小于1");
      return;
    }
    if (collaborateid.value.length == 0) {
      ElMessage.error("请选择报工人员");
      return;
    }
    let momComponentOrderId: any[] = [];
    idsDataList.value.forEach((item: any) => {
      item.process = item.Child_level;
      momComponentOrderId.push(item.momComponentOrderId);
    });
    let datas = {
      reportQuantity: Reportingforwork_num.value,
      userIds: collaborateid.value,
      compDataList: idsDataList.value,
      machiningComment: machiningComment.value,
      momComponentOrderId: momComponentOrderId.join(","),
    };
    let res = await $post(
      "/api/dgmompt/dgmomgl/v1.0/machiningReportService106/saveReportData",
      datas
    );
    // console.log('报工',res)
    if (res.status == 200) {
      ElMessage.success("报工成功!");
      setTimeout(() => {
        window.history.go(-3);
        return;
      }, 300);
    } else {
      ElMessage.error(res.info);
    }
  }
}

// 获取数据
async function get_teamList() {
  let res = await $post("/api/dgmompt/dgmomgl/v1.0/Material/queryWeldUserInfo");
  if(res.status == 200){
    get_userList(res.team.id);
  }else {
    ElMessage.error("获取所在班组失败！");
  }
}
// 获取数据
async function get_userList(id: any) {
  let data: any = {"FilterConditions":[{"filterField":"ParentID","value":id,"lbracket":"","rbracket":"","relation":0,"compare":0,"expresstype":0}],"SortConditions":[],"IsUsePagination":false,"Pagination":{"PageIndex":1,"PageSize":200,"PageCount":0,"TotalCount":0}};
  let res = await $put("/api/dgmompt/dgmomgl/v1.0/aboutuserslist_frm/extension/query?entityFilter="+JSON.stringify(data),{"dataChange":[],"variableChange":null});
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
// 获取当前用户ID
async function getuser() {
  let res = await $get("/api/runtime/sys/v1.0/websession");
  if (res.sessionId) {
    TeamUserList.value.forEach((item: any) => {
      if (res.sessionId == item.momEmployeeId_Code) {
        collaborateid.value = [item.momEmployeeId];
      }
    });
  }
}

</script>

<style scoped>
.custom-drawer .el-drawer__container {
  z-index: 1000;
  /* 设置一个足够高的值 */
}
.child {
  width: 95%;
  margin: auto;
  text-align: left;
  margin-top: 10px;
  font-size: 14px;
  box-shadow: 0px 0px 12px rgba(0, 0, 0, 0.12);
  padding: 7px;
  border-radius: 5px;
  background-color: rgb(244, 248, 248);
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
