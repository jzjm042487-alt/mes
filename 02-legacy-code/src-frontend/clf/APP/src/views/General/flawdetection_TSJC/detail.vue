<template>
  <div>
    <!-- 表单 -->
    <div class="header_box">
      <div class="header_view">
        <div style="display: flex; flex-wrap: wrap">
          <div class="header_center">
            工号：{{ routeQuery.jobNumber || "-" }}
          </div>
          <div class="header_center">
            部件图号：{{ routeQuery.partDrawingNumber || "-" }}
          </div>
          <div class="header_center">
            部件名称：{{ routeQuery.partDrawingName || "-" }}
          </div>
          <div class="header_center">
            母材材质：{{ routeQuery.baseMetal || "-" }}
          </div>
          <div class="header_center">
            子材材质：{{ routeQuery.sonMetal || "-" }}
          </div>
          <div class="header_center">
            焊缝类型：{{ routeQuery.weldTypeName || "-" }}
          </div>
          <div class="header_center">
            探伤方式：{{ routeQuery.flawType || "-" }}
          </div>
          <div class="header_center">
            规格：φ{{ routeQuery.baseMetalDiameter || "-" }}x{{
              routeQuery.baseMetalThickness || "-"
            }}
          </div>
          <div class="header_center" style="width: 100%; align-items: center">
            操作指导书编号：
            <el-select
              v-model="routeQuery.guidingId"
              :disabled="['3', '4'].includes(routeQuery.taskStatus)"
              style="width: 68%"
              clearable
              placeholder="请选择"
            >
              <el-option
                v-for="item in userList"
                :key="item.id"
                :label="item.label"
                :value="item.id"
              >
              </el-option>
            </el-select>
          </div>
          <div class="header_center" style="width: 100%; align-items: center">
            表面状态：
            <el-select
              v-model="routeQuery.surfaceCondition"
              :disabled="['3', '4'].includes(routeQuery.taskStatus)"
              style="width: 68%"
              clearable
              placeholder="请选择"
            >
              <el-option
                v-for="item in userList"
                :key="item.id"
                :label="item.label"
                :value="item.id"
              >
              </el-option>
            </el-select>
          </div>
          <div class="header_center" style="width: 100%; align-items: center">
            坡口形式：
            <el-select
              v-model="routeQuery.bevelForm"
              :disabled="['3', '4'].includes(routeQuery.taskStatus)"
              style="width: 68%"
              clearable
              placeholder="请选择"
            >
              <el-option
                v-for="item in userList"
                :key="item.id"
                :label="item.label"
                :value="item.id"
              >
              </el-option>
            </el-select>
          </div>
          <div class="header_center">
            焊接方法：{{ routeQuery.weldingMethod || "-" }}
          </div>
          <div class="header_center">
            探伤节点：{{ routeQuery.flawNode || "-" }}
          </div>
          <div class="header_center">
            抽检比例：{{ routeQuery.samplingProportion || "0" }}
          </div>
          <div class="header_center">
            已检米数：{{ routeQuery.finishSliceBitsLen || "0" }}
          </div>
        </div>
      </div>
    </div>

    <!-- Testingtype==1 RT/TOFD探伤 -->
    <!-- Testingtype==2 UT探伤 -->
    <!-- Testingtype==3 MT/PT探伤 -->
    <div
      class="center_view"
      v-for="(item, index) in listData"
      @click="goTask(item)"
      :key="index"
    >
      <div>焊缝编号：{{ item.weldCode }}</div>
      <div v-if="Testingtype == '1'">
        透照张数：{{ item.sliceBitsNum || "0" }}
      </div>
      <div v-if="Testingtype == '1'">
        透照米数：{{ item.finishSliceBitsLen || "0" }}
      </div>
      <div v-if="Testingtype == '1'">
        不合格米数：{{ item.unqualifiedNum || "0" }}
      </div>

      <div v-if="Testingtype == '2'">
        探伤点位：{{ item.sliceBitsNum || "-" }}
      </div>
      <div v-if="Testingtype == '2'">
        执行进度：{{ item.finishSliceBitsNum || "0" }}
      </div>

      <div v-if="Testingtype == '3'">
        透照张数：{{ item.sliceBitsNum || "0" }}
      </div>
      <div v-if="Testingtype == '3'">
        透照米数：{{ item.finishSliceBitsLen || "0" }}
      </div>
      <div v-if="Testingtype == '3'">
        不合格米数：{{ item.unqualifiedNum || "0" }}
      </div>
      <div>
        评片状态：
        <el-tag
          v-if="item.qualified == '0' || item.qualified == null"
          type=""
          effect="dark"
          >未检</el-tag
        >
        <el-tag v-if="item.qualified == '1'" type="danger" effect="dark"
          >不合格</el-tag
        >
        <el-tag v-if="item.qualified == '2'" type="success" effect="dark"
          >合格</el-tag
        >
      </div>
    </div>
    <div style="height: 10vh"></div>

    <!-- 底部按钮 -->
    <el-row
      justify="space-around"
      class="btn-group"
      v-if="!['3', '4'].includes(routeQuery.taskStatus)"
    >
      <el-button
        type="primary"
        icon="Back"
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
        >提交</el-button
      >
    </el-row>
  </div>
</template>
<script setup lang="ts">
import { onMounted, ref, computed } from "vue";
import { useRouter } from "vue-router";
import { $post } from "@/utils/request";
import utils from "@/utils/utils";
import { ElMessage } from "element-plus";
onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery.value, params);
  }
  let [getTestingtype] = [sessionStorage.getItem("Testingtype")];
  if (getTestingtype) {
    Testingtype.value = getTestingtype;
    if (getTestingtype == "1") {
      document.title = "RT/TOFD探伤";
    } else if (getTestingtype == "2") {
      document.title = "UT探伤";
    } else {
      document.title = "MT/PT探伤";
    }
  }

  getuserList(); //获取派工人员数据
  getdetail(); //查询焊缝编码列表
});
let Testingtype = ref("");
let btnAble = computed(() => {
  return false;
});
const router = useRouter();
let routeQuery:any = ref({
  id: "",
  taskStatus: "",
  jobNumber: "", //工号
  partDrawingNumber: "", //部件图号
  partDrawingName: "", //部件名称
  baseMetalDiameter: "", //外径
  baseMetalThickness: "", //壁厚
  weldingMethod: "", //焊接方法
  // weldTotalNum:'',   //焊缝条数
  flawType: "", //探伤方式
  samplingProportion: "", //抽检比例
  flawNode: "", //抽检时机
  glgx: "", //关联工序
  pDrawingNumber: "", //母材图号
  sDrawinglNumber: "", //子材图号
  baseMetal: "", //母材材质
  sonMetal: "", //子材材质

  guidingId: "", //指导书id
  surfaceCondition: "", //表面状态
  bevelForm: "", //坡口形式id
}); //上一个页面的传参
interface listType {
  [x: string]: any;
}
// 下拉选择数据
let userList = ref<listType[]>([]);
let listData = ref<listType[]>([]);
// 获取人员数据
async function getdetail() {
  let data = {
    datalist: [
      {
        name: "ID",
        value: routeQuery.value.id,
        Compare: 0,
      },
    ],
    IsUsePagination: false,
  };
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter",
    utils.axiosdata(data)
  );
  // console.log('获取查询焊缝编码列表数据',res)
  if (res.returnValue.result.length > 0) {
    res.returnValue.result.forEach((item: any) => {
      if (item.qualified == null || item.qualified == 0) {
        item.ppzt = "未检";
      } else if (item.qualified == 1) {
        item.ppzt = "不合格";
      } else {
        item.ppzt = "合格";
      }
    });
    listData.value = res.returnValue.result;
  }
}
// 获取人员数据
async function getuserList() {
  let data = {
    datalist: [],
    IsUsePagination: false,
  };
  let res = await $post(
    "/api/dgmompt/dgmomgl/v1.0/gzglanduservo/extension/filter",
    utils.axiosdata(data)
  );
  if (res.returnValue.result.length > 0) {
    res.returnValue.result.forEach((item: any) => {
      item.label = item.momUserName;
    });
    //  userList.value=res.returnValue.result;
  }
}


// 确定
async function buttom_click(e: any) {
  if (e == 1) {
    window.history.go(-1);
    return;
  }
  await $post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/submit", {
    id: routeQuery.value.id,
    guidingId: routeQuery.value.guidingId,
    surfaceCondition: routeQuery.value.surfaceCondition,
    bevelForm: routeQuery.value.bevelForm,
  });
  window.history.go(-1);
  ElMessage.success("提交成功！");
}
// 点击卡片
async function goTask(obj: any) {
  if (Testingtype.value == "1") {
    router.push({ name: "RTBG", state: { params: JSON.stringify(obj) } });
  } else if (Testingtype.value == "2" || Testingtype.value == "3") {
    if (obj.sliceBitStatus == 1) {
      router.push({ name: "UTBG", state: { params: JSON.stringify(obj) } });
    } else {
      await $post(
        "/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/weld/default/doSlice",
        {
          weldQcTaskId: routeQuery.value.id,
          // weldLength:0,
        }
      );
      setTimeout(() => {
        router.push({ name: "UTBG", state: { params: JSON.stringify(obj) } });
      }, 500);
    }
  }
}
</script>

<style scoped>
.center_view > div {
  width: 48%;
  font-size: 16px;
  text-align: left;
  padding-left: 2%;
  padding-top: 10px;
}
.center_view {
  display: flex;
  flex-wrap: wrap;
  width: 96%;
  margin: auto;
  padding-bottom: 10px;
  background-color: white;
  border-radius: 5px;
  margin-top: 10px;
}
.qrcode_view {
  position: relative;
  width: 100%;
  background-color: white;
  padding: 10px 0;
  margin-top: 2px;
}
.header_center {
  width: 50%;
  font-size: 14px;
  text-align: left;
  padding-bottom: 15px;
  display: flex;
}
.header_viewtitle {
  text-align: left;
  font-size: 17px;
  font-weight: 600;
  width: 100%;
  padding-bottom: 10px;
  margin-bottom: 15px;
  border-bottom: 1px solid #d3d0d0;
}
.header_view {
  width: 94%;
  margin: auto;
}
.header_box {
  width: 100%;
  margin: auto;
  background-color: white;
  padding: 20px 0;
}
.btn-group {
  width: 100%;
  position: absolute;
  bottom: 0;
  left: 0;
  padding-top: 10px;
  padding-bottom: 10px;
}

.mobileForm {
  position: relative;
  height: 100%;
  overflow: auto;
  background-color: #fff;
}

.header-search {
  padding-bottom: 10px;
}

.head-box {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 500;
  max-width: 100%;
  white-space: nowrap;
  text-overflow: ellipsis;
  color: #333;
  font-size: 17px;
}

.head-box::after {
  content: "";
}
</style>
