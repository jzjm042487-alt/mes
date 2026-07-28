<template>
  <div>
    <!-- 表单 -->
    <div class="header_box">
      <div class="header_view">
        <div style="display: flex;flex-wrap: wrap;">
          <div class="header_center">工号：{{ routeQuery.jobNumber || '-' }}</div>
          <div class="header_center">部件图号：{{ routeQuery.partDrawingNumber || '-' }}</div>
          <div class="header_center">焊缝类型：{{ routeQuery.weldTypeName || '-' }}</div>
          <div class="header_center">焊缝条数：{{ routeQuery.weldTotalNum || '-' }}</div>
          <div class="header_center">探伤类型：{{ routeQuery.flawType || '-' }}</div>
          <div class="header_center">抽检比例：{{ routeQuery.samplingProportion || '-' }}</div>
          <div class="header_center" style="width: 100%;align-items: center;">检验时机：
            {{ routeQuery.flawNode }}
          </div>
          <div class="header_center" style="width: 100%;align-items: center;">关联工序：
            {{ routeQuery.glgx }}
          </div>
          <div class="header_center">母材图号：{{ routeQuery.pDrawingNumber || '-' }}</div>
          <div class="header_center">母材材质：{{ routeQuery.baseMetal || '-' }}</div>
          <div class="header_center">子材图号：{{ routeQuery.sDrawinglNumber || '-' }}</div>
          <div class="header_center">子材材质：{{ routeQuery.sonMetal || '-' }}</div>
          <div class="header_center" style="width: 100%;align-items: center;">执行日期：
            <el-date-picker style="width: 76%;" v-model="dispatchTime" clearable type="date" placeholder="执行日期" />
          </div>
          <div class="header_center" style="width: 100%;align-items: center;">执行人员：
            <el-select v-model="dispatchWorker" ref="selectblur" filterable  @visible-change="momallocationidVisible" style="width: 76%;" clearable placeholder="请选择">
              <el-option v-for="item in userList" :key="item.id" :label="item.label" :value="item.userId">
              </el-option>
            </el-select>
          </div>
        </div>
      </div>
    </div>
    <!-- 底部按钮 -->
    <el-row justify="space-around" class="btn-group" v-if="!['3', '4'].includes(routeQuery.taskStatus)">
      <!-- <el-button type="primary" icon="CameraFilled" @click="qrTypeShow = true" size="large"
          style="width: 35%;" >扫描上料</el-button> -->
      <el-button type="primary" icon="Back" @click="buttom_click(1)" size="large" style="width: 35%;">返回</el-button>
      <el-button type="primary" @click="buttom_click(2)" size="large" style="width: 35%;">确定</el-button>
    </el-row>


  </div>
</template>
<script setup lang="ts">
import { onMounted, ref, computed } from "vue";
import { $get, $post } from "@/utils/request";
import { ElMessage } from 'element-plus';
import utils from '@/utils/utils.ts'
onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery.value, params)
  }
  getuserList();   //获取派工人员数据
})
let dispatchTime = ref('') // 执行时间
let dispatchWorker = ref('') // 指定派工人
let selectblur = ref(null)
let routeQuery = ref({
  id: '',
  taskStatus: '',
  jobNumber: '',  //工号
  partDrawingNumber: '',  //部件图号
  weldTypeName: '',   //焊缝类型
  weldTotalNum: '',   //焊缝条数
  flawType: '',   //探伤方式
  samplingProportion: '',   //抽检比例
  flawNode: '',    //抽检时机
  glgx: '',   //关联工序
  pDrawingNumber: '',  //母材图号
  sDrawinglNumber: '',   //子材图号
  baseMetal: '',   //母材材质
  sonMetal: ''     //子材材质
}) //上一个页面的传参
interface listType {
  [x: string]: any,
}
let userList = ref<listType[]>([])// 下拉选择数据
function momallocationidVisible(data) {
  if (!data) {
    selectblur.value.blur();
  }
}
// 获取人员数据
async function getuserList() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcUsers', { teamNames: ['质检班组'] })
  if (res.length > 0) {
    res.forEach((item: any) => {
      item.label = item.teamName + '_' + item.userName
      item.show = false
    })
    userList.value = res
    getuser()
  }

}
// 获取当前用户ID
async function getuser() {
  let res = await $get('/api/runtime/sys/v1.0/websession')
  if (res.sessionId) {
    let sessionId = ''    //信息模板选择的id
    userList.value.forEach((item: any) => {
      if (res.sessionId == item.userCode) {
        item.show = true
        sessionId = item.userId
      }
    })
    dispatchWorker.value = sessionId
  }
}

// 确定
async function buttom_click(e: any) {
  if (e == 1) {
    window.history.go(-1); return
  }
  if (!dispatchTime.value) {
    ElMessage.error('请选择执行日期'); return
  }
  if (!dispatchWorker.value) {
    ElMessage.error('请选择指定的派工人'); return
  }
  let arr = [{
    id: routeQuery.value.id,
    dispatchWorker: dispatchWorker.value,
    dispatchTime:utils.datachange2(dispatchTime.value,'')
  }]
  await $post('/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/qcDispatch', arr)
  window.history.go(-1);
  ElMessage.success('派工成功！');
}

</script>

<style scoped>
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
  content: '';
}
</style>