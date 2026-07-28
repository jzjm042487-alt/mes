<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search">
      <el-steps :active="activeStep" align-center>
        <el-step title="初始设置" icon="SetUp" :key="0" description="选择同步日期范围" />
        <el-step v-for="step in stepData" :title="'步骤 ' + step.value" :icon="step.icon" :key="step.value"
          :description="step.label" />
      </el-steps>
    </nav>

    <!-- 主体内容 -->
    <main class="main-table fx-col fx-fill">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4 style="white-space: nowrap;">同步MDM人员和组织</h4>
        </div>
        <div class="fx fx-group">
          <el-form v-model="formData" ref="form" :inline="true" class="title-form">
            <el-form-item label="开始日期:">
              <el-date-picker
                v-model="formData.startDate"
                type="date"
                placeholder="选择开始日期"
                clearable
                :disabled="syncing"
                style="width: 150px;"
                @change="changeStartDate"
              />
            </el-form-item>
            <el-form-item label="结束日期:">
              <el-date-picker
                v-model="formData.endDate"
                type="date"
                placeholder="选择结束日期"
                clearable
                :disabled="syncing"
                style="width: 150px;"
                ref="ENDDATE"
              />
            </el-form-item>
            <el-form-item label="" size="">
              <el-button type="primary" @click="startSync" :loading="syncing" :disabled="!canStartSync">
                开始同步
              </el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>

      <!-- 表格主体 -->
      <div class="table-body fx-col fx-fill">
        <!-- 步骤1和步骤2：双表格展示 -->
        <div v-if="activeStep === 1 || activeStep === 2" class="table-content-area fx-col fx-fill">
          <!-- 左上角单选按钮切换 + 搜索 -->
          <div class="table-type-selector fx-b-c">
            <div class="fx">
              <el-radio-group v-model="currentTableType" @change="handleTableTypeChange">
                <el-radio-button label="user">用户信息</el-radio-button>
                <el-radio-button label="org">组织信息</el-radio-button>
              </el-radio-group>
            </div>
            <div class="fx" v-if="currentTableType === 'user'">
              <el-input
                v-model="userSearchName"
                placeholder="请输入用户名称搜索"
                clearable
                style="width: 200px;"
                @keyup.enter="searchUserData"
              >
                <template #append>
                  <el-button icon="Search" @click="searchUserData" />
                </template>
              </el-input>
            </div>
            <div class="fx" v-else>
              <el-input
                v-model="orgSearchName"
                placeholder="请输入组织名称搜索"
                clearable
                style="width: 200px;"
                @keyup.enter="searchOrgData"
              >
                <template #append>
                  <el-button icon="Search" @click="searchOrgData" />
                </template>
              </el-input>
            </div>
          </div>

          <!-- 表格 -->
          <div class="table-wrapper fx-fill">
            <!-- 用户信息表格 -->
            <VTable
              v-if="currentTableType === 'user'"
              :columns="userColumns"
              :table-data="userTableData"
              :isPagination="userPagination"
              @handlePageNumber="handleUserPageChange"
            />

            <!-- 组织信息表格 -->
            <VTable
              v-else
              :columns="orgColumns"
              :table-data="orgTableData"
              :isPagination="orgPagination"
              @handlePageNumber="handleOrgPageChange"
            />
          </div>
        </div>

        <!-- 步骤3和步骤4：结果信息文本展示 -->
        <div v-else-if="activeStep === 3 || activeStep === 4" class="result-text-container fx-col fx-fill">
          <el-card class="result-card fx-fill">
            <template #header>
              <div class="card-header fx-b-c">
                <span><strong>{{ currentStepInfo }}</strong></span>
              </div>
            </template>
            <div class="result-content" v-html="resultText"></div>
          </el-card>
        </div>

        <!-- 底部操作按钮 -->
        <div class="bottom-action-bar">
          <div v-if="activeStep === 0">
            <el-alert
              title="请选择同步日期范围后点击「开始同步」按钮"
              type="info"
              :closable="false"
              show-icon
            />
          </div>
          <div v-else>
            <el-button
              v-if="activeStep < stepData.length"
              type="success"
              size="large"
              @click="nextStep"
              :disabled="!canNext"
            >
              {{ activeStep === stepData.length - 1 ? "完成" : "下一步" }}
              <el-icon style="margin-left: 10px;">
                <DArrowRight />
              </el-icon>
            </el-button>
            <el-button
              v-if="activeStep === stepData.length"
              type="primary"
              size="large"
              @click="resetSync"
            >
              重新同步
            </el-button>
          </div>
        </div>
      </div>
    </main>
  </div>
</template>

<script setup lang="ts">
import { ElMessage, ElNotification } from 'element-plus';
import { computed, reactive, ref } from 'vue';
import VTable from "@/components/table/index.vue";
import { $get, $post } from '@/utils/request';

// API基础地址
const BASE_URL_6800 = "http://10.81.132.31:6800"; // 接口1、2的地址
const BASE_URL_5200 = "http://10.81.132.33:5200"; // 接口3、4的地址// 步骤数据
const stepData = [
  { value: 1, label: "同步上游组织", icon: "OfficeBuilding", stepName: "syncUpstreamOrg" },
  { value: 2, label: "同步上游人员", icon: "User", stepName: "syncUpstreamUser" },
  { value: 3, label: "同步行政组织和组织机构", icon: "Management", stepName: "syncAdminOrg" },
  { value: 4, label: "同步行政人员和用户", icon: "UserFilled", stepName: "syncAdminUser" },
];

let activeStep = ref<number>(0); // 步骤条 (0=初始, 1-4=各步骤)
const syncing = ref<boolean>(false); // 同步中状态
const canNext = ref<boolean>(false); // 是否可点击下一步

// 表单数据
let formData = reactive({
  startDate: "", // 开始日期
  endDate: "", // 结束日期
});

// DOM
const ENDDATE = ref();
// 表格类型切换 (user/org)
const currentTableType = ref<string>('user');
// 搜索关键词
const userSearchName = ref<string>('');
const orgSearchName = ref<string>('');

// 表格数据
const userTableData = ref<any[]>([]);
const orgTableData = ref<any[]>([]);

// 结果文本
const resultText = ref<string>('');

// 当前步骤信息
const currentStepInfo = computed(() => {
  if (activeStep.value > 0 && activeStep.value <= stepData.length) {
    return stepData[activeStep.value - 1].label;
  }
  return '';
});

// 是否可以开始同步
const canStartSync = computed(() => {
  return formData.startDate !== '' && formData.endDate !== '' && !syncing.value;
});

// 用户表格列配置
const userColumns = [
  { label: '姓名', prop: 'cempName', },
  { label: '性别', prop: 'cempSex', width: 60 },
  { label: '出生日期', prop: 'cempBirthday',format: (row: any) => row.cempBirthday ? row.cempBirthday.substring(0, 10) : '' },
  { label: '员工组', prop: 'cempGroup' },
  { label: '部门', prop: 'cwerkstxt' },
  { label: '入职日期', prop: 'cempCompanydate',format: (row: any) => row.cempCompanydate ? row.cempCompanydate.substring(0, 10) : '' },
  { label: '职位', prop: 'cempJobfullname' },
  { label: '电话', prop: 'cempMobilenumber' },
  { label: '邮箱', prop: 'cemail' },
];

// 组织表格列配置
const orgColumns = [
  { label: '组织名称', prop: 'corgFullcname', width: 200 },
  { label: '简称', prop: 'corgSimplecname', },
  { label: '组织类别', prop: 'corgCatecode', width: 120 },
  { label: '上级组织', prop: 'corgParentid', },
  { label: '主要负责人', prop: 'cmainFzr', },
  { label: '成立日期', prop: 'corgStartdate', },
  { label: '状态', prop: 'status', width: 80 ,format: (row: any) => row.status === 1 ? '正常' : '停用'},
  { label: '是否联合组织', prop: 'corgJointorg', width: 80 },
  { label: '是否机构配置', prop: 'corgJgpz', width: 80 },
  { label: '是否虚拟组织', prop: 'corgFictitious', width: 80 },
  { label: '层级', prop: 'corgLevel', width: 80 },
];

// 分页配置
const userPagination = reactive({
  pageNum: 1,
  pageSize: 20,
  total: 0,
});

const orgPagination = reactive({
  pageNum: 1,
  pageSize: 20,
  total: 0,
});

const changeStartDate = () => {
  ENDDATE.value.focus();
}

// 日期转换为时间戳（毫秒）
function dateToTimestamp(date: any): number {
  if (!date) return 0;
  if (typeof date === 'number') return date;
  return new Date(date).getTime();
}

// 构建MDM请求体
function buildMdmRequestBody() {
  const startTimestamp = dateToTimestamp(formData.startDate);
  const endTimestamp = dateToTimestamp(formData.endDate);
  return {
    Parameters: {
      CREATE_TIME: {
        value: [startTimestamp, endTimestamp],
        type: "7"
      }
    }
  };
}

// 开始同步
async function startSync() {
  if (!canStartSync.value) {
    ElMessage.warning('请选择同步日期范围！');
    return;
  }

  if (formData.startDate > formData.endDate) {
    ElMessage.warning('开始日期不能大于结束日期！');
    return;
  }

  syncing.value = true;
  canNext.value = false;

  try {
    // 执行第一步：同步上游组织
    activeStep.value = 1;
    ElNotification.success('开始同步上游组织...');

    // 调用同步上游组织接口
    const requestBody = buildMdmRequestBody();
    const res: any = await $post(`${BASE_URL_6800}/yuejun/orginfo/org/sync`, requestBody);

    if (res && res.code === 200) {
      ElNotification.success(res.message || '同步上游组织成功');
    } else {
      throw new Error(res.message || '同步上游组织失败');
    }

    // 查询组织信息
    await loadOrgData();

    ElNotification.success('步骤1：上游组织同步完成');
    canNext.value = true;
  } catch (error: any) {
    ElNotification.error(error.message || '同步过程出现错误');
  } finally {
    syncing.value = false;
  }
}

// 下一步
async function nextStep() {
  if (!canNext.value) return;

  canNext.value = false;

  if (activeStep.value >= stepData.length) {
    // 完成所有步骤
    activeStep.value = stepData.length;
    ElNotification.success('所有同步步骤已完成！');
    return;
  }

  activeStep.value++;

  try {
    // 执行各步骤的同步逻辑
    if (activeStep.value === 2) {
      // 步骤2：同步上游人员
      ElNotification.success('开始同步上游人员...');

      // 调用同步上游人员接口
      const requestBody = buildMdmRequestBody();
      const res: any = await $post(`${BASE_URL_6800}/yuejun/userinfo/emp/sync`, requestBody);

      if (res && res.code === 200) {
        ElNotification.success(res.message || '同步上游人员成功');
      } else {
        throw new Error(res.message || '同步上游人员失败');
      }

      await loadUserData();
      ElNotification.success('步骤2：上游人员同步完成');
      canNext.value = true;
    } else if (activeStep.value === 3) {
      // 步骤3：同步行政组织和组织机构
      ElNotification.success('开始同步行政组织和组织机构...');

      // 调用同步行政组织接口
      const res: any = await $post(`${BASE_URL_5200}/api/dgmompt/dgmomgl/v1.0/mom/UserInfo/syncTOrgViaPumOrgBasicInfo`, {});

      if (res && res.code === 200) {
        const { okCount = 0, failCount = 0, skipCount = 0 } = res.data || {};
        resultText.value = `
          <div class="sync-result-item">
            <h4>同步结果汇总</h4>
            <ul>
              <li><strong>同步状态：</strong><span style="color: #67c23a;">✓ 成功</span></li>
              <li><strong>同步统计：</strong></li>
              <ul>
                <li>成功数量：<span style="color: #67c23a;">${okCount}</span> 条</li>
                <li>失败数量：<span style="color: #f56c6c;">${failCount}</span> 条</li>
                <li>跳过数量：<span style="color: #e6a23c;">${skipCount}</span> 条</li>
              </ul>
            </ul>
          </div>
        `;
        ElNotification.success(res.msg || '同步行政组织和组织机构成功');
      } else {
        throw new Error(res.msg || '同步行政组织和组织机构失败');
      }
      canNext.value = true;
    } else if (activeStep.value === 4) {
      // 步骤4：同步行政人员和用户
      ElNotification.success('开始同步行政人员和用户...');

      // 调用同步行政人员接口
      const res: any = await $post(`${BASE_URL_5200}/api/dgmompt/dgmomgl/v1.0/mom/UserInfo/syncTEmpViaPumEmpBasicInfo`, {});

      if (res && res.code === 200) {
        const { okCount = 0, failCount = 0, skipCount = 0, total = 0 } = res.data || {};
        resultText.value = `
          <div class="sync-result-item">
            <h4>同步结果汇总</h4>
            <ul>
              <li><strong>同步状态：</strong><span style="color: #67c23a;">✓ 成功</span></li>
              <li><strong>同步统计：</strong></li>
              <ul>
                <li>总数量：<span style="color: #409eff;">${total}</span> 条</li>
                <li>成功数量：<span style="color: #67c23a;">${okCount}</span> 条</li>
                <li>失败数量：<span style="color: #f56c6c;">${failCount}</span> 条</li>
                <li>跳过数量：<span style="color: #e6a23c;">${skipCount}</span> 条</li>
              </ul>
            </ul>
          </div>
        `;
        ElNotification.success(res.msg || '同步行政人员和用户成功');
      } else {
        throw new Error(res.msg || '同步行政人员和用户失败');
      }
      canNext.value = true;
    }
  } catch (error: any) {
    ElNotification.error(error.message || '同步步骤执行出现错误');
  }
}

// 加载用户数据
async function loadUserData(searchName: string = '') {
  try {
    const params = {
      name: searchName || '',
      pageNum: userPagination.pageNum,
      pageSize: userPagination.pageSize,
    };
    const res: any = await $get(`${BASE_URL_6800}/yuejun/userinfo/emp/getTEmpInfo`, params);
    if (res && res.data) {
      // 添加序号
      const list = res.data.rows || [];
      userTableData.value = list.map((item: any, index: number) => ({
        ...item,
        index: (userPagination.pageNum - 1) * userPagination.pageSize + index + 1,
      }));
      userPagination.total = res.data.total || 0;
    }
  } catch (error) {
    ElMessage.error('查询人员信息失败');
  }
}

// 加载组织数据
async function loadOrgData(searchName: string = '') {
  try {
    const params = {
      name: searchName || '',
      pageNum: orgPagination.pageNum,
      pageSize: orgPagination.pageSize,
    };
    const res: any = await $get(`${BASE_URL_6800}/yuejun/orginfo/org/getOrgInfo`, params);
    if (res && res.data) {
      // 添加序号
      const list = res.data.rows || [];
      orgTableData.value = list.map((item: any, index: number) => ({
        ...item,
        index: (orgPagination.pageNum - 1) * orgPagination.pageSize + index + 1,
      }));
      orgPagination.total = res.data.total || 0;
    }
  } catch (error) {
    ElMessage.error('查询组织信息失败');
  }
}

// 搜索用户数据
async function searchUserData() {
  await loadUserData(userSearchName.value);
}

// 搜索组织数据
async function searchOrgData() {
  await loadOrgData(orgSearchName.value);
}

// 表格类型切换
async function handleTableTypeChange(type: string) {
  if (type === 'user') {
    await loadUserData();
  } else {
    await loadOrgData();
  }
}

// 分页加载用户数据
function handleUserPageChange() {
  loadUserData(userSearchName.value);
}

// 分页加载组织数据
function handleOrgPageChange() {
  loadOrgData(orgSearchName.value);
}

// 重置同步
function resetSync() {
  activeStep.value = 0;
  formData.startDate = '';
  formData.endDate = '';
  userTableData.value = [];
  orgTableData.value = [];
  userSearchName.value = '';
  orgSearchName.value = '';
  currentTableType.value = 'user';
  resultText.value = '';
  canNext.value = false;
  ElMessage.info('已重置同步流程');
}
</script>

<style scoped>
.title-form .el-form-item {
  margin-bottom: 0px;
}

.table-type-selector {
  padding: 12px 16px;
  background-color: #f5f7fa;
  border-bottom: 1px solid #e4e7ed;
  flex-shrink: 0;
}

.table-content-area {
  min-height: 0;
  overflow: hidden;
}

.table-wrapper {
  min-height: 0;
  overflow: hidden;
  display: flex;
  flex-direction: column;
}

.table-wrapper > :deep(.table-body) {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.table-wrapper > :deep(.table-body > .el-table) {
  flex: 1;
}

.result-text-container {
  padding: 20px;
  min-height: 0;
  overflow: hidden;
}

.result-card {
  height: 100%;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.result-card :deep(.el-card__body) {
  flex: 1;
  overflow-y: auto;
  min-height: 0;
}

.result-content {
  padding: 10px 0;
  line-height: 1.8;
  font-size: 14px;
}

.result-content :deep(.sync-result-item) {
  padding: 10px;
}

.result-content :deep(.sync-result-item ul) {
  margin: 10px 0;
  padding-left: 20px;
}

.result-content :deep(.sync-result-item li) {
  margin: 5px 0;
}

.bottom-action-bar {
  height: 80px;
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
  padding: 10px 0;
}

.demo-tabs {
  height: 100%;
}
</style>
