<template>
  <div class="user-info fx-col">
    <van-skeleton :loading="userLoading" style="padding:20px 0;">
      <template #template>
        <div :style="{ display: 'flex', width: '100%' }">
          <van-skeleton avatar :avatar-size="60" />
          <div :style="{ flex: 1, marginLeft: '16px' }">
            <van-skeleton-paragraph row-width="60%" />
            <van-skeleton-paragraph />
            <van-skeleton-paragraph />
          </div>
        </div>
      </template>
    </van-skeleton>
    <div v-show="!userLoading">
      <el-row class="header">
        <el-col :span="8" class="fx-c-c avatar-col">
          <div class="avatar-wrapper">
            <el-avatar size="large" alt="头像" :src="userInfo.userSetting.imgblob" v-if="userInfo.userSetting.imgblob"/>
            <el-icon v-else><User /></el-icon>
          </div>
        </el-col>
        <el-col :span="16" class="title">
          <div class="user-name">{{ userInfo.name }}</div>
          <div class="user-meta">
            <div class="meta-item">
              <van-icon name="user-o" />
              <span class="meta-label">账号</span>
              <span class="meta-value">{{ userInfo.code }}</span>
            </div>
            <div class="meta-item">
              <van-icon name="shop-o" />
              <span class="meta-label">组织</span>
              <span class="meta-value">{{ userInfo.orgName }}</span>
            </div>
            <div class="meta-item">
              <van-icon name="friends-o" />
              <span class="meta-label">班组</span>
              <span class="meta-value">{{ groupName }}</span>
            </div>
          </div>
          <el-link type="warning" class="help" @click="goHelp">
            <van-icon name="setting-o" />
            设置
          </el-link>
        </el-col>
      </el-row>
    </div>

    <van-skeleton :loading="mesLoading" style="padding:20px 0;">
      <template #template>
        <div :style="{ display: 'flex', width: '100%' }">
          <div :style="{ flex: 1, marginLeft: '16px' }">
            <van-skeleton-paragraph row-width="60%" />
            <van-skeleton-paragraph />
            <van-skeleton-paragraph />
          </div>
        </div>
      </template>
    </van-skeleton>

    <main class="fx-fill" style="overflow: hidden;">
      <el-tabs v-model="activeTab" class="fill-tabs" @tab-change="loadData" stretch style="height: 100%;">
        <el-tab-pane :label="pane.label" class="fx-col dbl-search" v-for="pane in paneList" :name="pane.name">
          <div class="user-msg fx-fill" v-show="!mesLoading">
            <div v-for="category in approvalMessageCategory" :key="category.id" v-show="category.isDetail" class="user-msg-item">
              <b class="user-msg-title">{{ category.name }}</b>
              <van-badge :content="category.DetailLen"></van-badge>
              <div v-for="item in category.Detail" class="user-msg-item-detail" :key="item.id"
                @click="handleMessage(item)">
                <div class="fx-b-c" style="width: 95%;">
                  <span>创建人: {{ item.creator }}</span>
                  <span v-show="activeTab === 2">{{ item.conclusionName }}</span>
                  <span v-show="activeTab === 1">{{ item.stateName }}</span>
                </div>
                创建时间: {{ toLocalTime(item.createdTime) }} <br>
                任务节点: {{ item.name }} <br>
                <span v-show="activeTab === 1">当前办理人: {{ item.currentParticipantName }}</span>
              </div>
            </div>
          </div>
        </el-tab-pane>
      </el-tabs>
    </main>


    <van-tabbar v-model="active" route>
      <van-tabbar-item to="/" name="home">
        <div class="fx-col menu-item" style="height: 100%;">
          <el-icon size="0.25rem">
            <HomeFilled />
          </el-icon>
          <span class="menu-item-title">生产管理</span>
        </div>
      </van-tabbar-item>
      <van-tabbar-item to="/reportrecords" name="search">
        <div class="fx-col menu-item" style="height: 100%;">
          <el-icon size="0.25rem">
            <Tickets />
          </el-icon>
          <span class="menu-item-title">报工记录</span>
        </div>
      </van-tabbar-item>
      <van-tabbar-item to="/user" name="user">
        <div class="fx-col menu-item" style="height: 100%;">
          <el-icon size="0.25rem">
            <Avatar />
          </el-icon>
          <span class="menu-item-title">个人中心</span>
        </div>
      </van-tabbar-item>
    </van-tabbar>
  </div>
</template>
<script lang="ts" setup>
import { ref, onMounted, computed } from "vue";
import { $get, $post } from "@/utils/request";
import router from "@/router";
import { useRoute } from "vue-router";
import { useUserStore } from "@/stores/user";

const route = useRoute();
const userStore = useUserStore();

// 使用 computed 获取 store 中的数据
const userInfo = computed(() => userStore.userInfo);
const groupName = computed(() => userStore.groupName);
const userLoading = computed(() => !userStore.isLoaded);


let active = ref('user')
const mesLoading = ref(false);

// 标签页
const activeTab = ref(0);
const paneList = [
  {
    name: 0, label: '我的待办',
    CategoryUrl: "/api/runtime/task/v1.0/tasks/categoryVO",
    MessageUrl: "/api/runtime/task/v1.0/tasks/pageList",
    CategoryBody: {
      "stateList": [
        1,
        2
      ],
      "displayTerminal": "web",
      "onlyIncludeApprovalTask": true
    },
    MessageBody: {
      "stateList": [
        1,
        2
      ],
      "pageable": true,
      "pageIndex": 0,
      "pageSize": 999,
      "displayTerminal": "web",
      "descOrderBy": "startTime",
      "onlyIncludeApprovalTask": true
    }

  },
  {
    name: 1, label: '我发起的',
    CategoryUrl: "/api/runtime/task/v1.0/instances/categories",
    MessageUrl: "/api/runtime/task/v1.0/instances/pageList",
    CategoryBody: { searchList: [] },
    MessageBody: {
      "searchList": [],
      "pageable": true,
      "pageIndex": 0,
      "pageSize": 999,
      "descOrderBy": "startTime",
      "taskCategoryIdList": []
    },
  },
  {
    name: 2, label: '我处理的',
    CategoryUrl: "/api/runtime/task/v1.0/tasks/categoryVO",
    MessageUrl: "/api/runtime/task/v1.0/tasks/pageList",
    CategoryBody: {
      "searchList": [],
      "stateList": [
        5
      ],
      "displayTerminal": "web",
      "onlyIncludeApprovalTask": true,
      "onlyIncludeReadTask": false,
      "withTaskCount": false
    },
    MessageBody: {
      "searchList": [],
      "stateList": [
        5
      ],
      "pageable": true,
      "pageIndex": 0,
      "pageSize": 999,
      "descOrderBy": "endTime",
      "displayTerminal": "web",
      "categoryIdList": [],
      "onlyIncludeApprovalTask": true,
      "onlyIncludeReadTask": false
    }
  },
]

const toLocalTime = (time: string) => { return new Date(time).toLocaleString() };

// 审批消息类目
const approvalMessageCategory = ref<any[]>([]);
// 审批消息列表
const approvalMessageList = ref<any[]>([]);

// 帮助
function goHelp() {
  router.push({ path: '/help' });
}


// 获取审批消息类目
function getApprovalMessageCategory() {
  const data = paneList[activeTab.value];
  if (data) {
    const { CategoryBody, CategoryUrl } = data;
    return $post(CategoryUrl, CategoryBody).then(res => {
      approvalMessageCategory.value = res || [];
    })
  }
}
// 获取审批消息
function getApprovalMessage() {
  const data = paneList[activeTab.value];
  if (data) {
    const { MessageBody, MessageUrl } = data;
    return $post(MessageUrl, MessageBody).then(res => {
      approvalMessageList.value = res.content || [];
    })
  }
}
// 点击处理消息
function handleMessage(item: any) {
  if (activeTab.value === 0) {
    // 获取表单id
    $get(`/api/runtime/wf/v1.0/workItems/${item.sourceId}/formInfo`, {})
      .then(res => {
        router.push({ name: 'userApprove', state: { params: JSON.stringify(item), formInfo: JSON.stringify(res) } })
      })
  } else {
    router.push({ name: 'userApproveLog', state: { params: JSON.stringify(item) } })
  }
}

function loadData() {
  // 设置路由参数 tab = 0 待办 1 已处理
  router.push({ query: { tab: activeTab.value } });
  // 加载审批消息
  Promise.all([getApprovalMessageCategory(), getApprovalMessage()]).then(() => {
    approvalMessageList.value.forEach(item => {
      if (activeTab.value === 1) {
        item.stateName = item.state === 2 ? '运行中' : '已结束';
        item.name = item.currentActivityName;
      }
      approvalMessageCategory.value.forEach(category => {
        if (category.id === item.categoryId || category.id === item.taskCategoryId) {
          category.Detail = category.Detail || [];
          category.Detail.push(item);
          category.DetailLen = category.Detail.length;
        }
      })
    })
    
    mesLoading.value = false;
  })
}

/* ✨ 生命周期 */
onMounted(async () => {
  // 确保用户信息已加载
  await userStore.loadUserInfo();

  const { tab } = route.query;
  if (tab && typeof tab === 'string') {
    if (activeTab.value === parseInt(tab)) {
      loadData()
    }
    activeTab.value = parseInt(tab);
  } else {
    loadData()
  }
})
</script>
<style scoped>
.user-info {
  height: 100%;
}

.font {
  font-size: 14px;
  color: #fafaf8;
}

.header {
  padding: 24px 16px 32px;
  background: linear-gradient(135deg, var(--igix-icon) 0%, color-mix(in srgb, var(--igix-icon) 80%, white) 100%);
  position: relative;
  overflow: hidden;
}

.header::after {
  content: '';
  position: absolute;
  top: -50%;
  right: -20%;
  width: 200px;
  height: 200px;
  background: rgba(255, 255, 255, 0.1);
  border-radius: 50%;
}

.header::before {
  content: '';
  position: absolute;
  bottom: -30%;
  left: -10%;
  width: 150px;
  height: 150px;
  background: rgba(255, 255, 255, 0.08);
  border-radius: 50%;
}

.avatar-col {
  position: relative;
  z-index: 1;
}

.avatar-wrapper {
  position: relative;
}

.avatar-wrapper::after {
  content: '';
  position: absolute;
  inset: -4px;
  border-radius: 50%;
  border: 2px solid rgba(255, 255, 255, 0.3);
}

.avatar-wrapper :deep(.el-avatar) {
  border: 3px solid rgba(255, 255, 255, 0.9);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.title {
  font-size: 16px;
  text-align: left;
  color: #fafaf8;
  position: relative;
  z-index: 1;
  padding-left: 8px;
}

.user-name {
  font-size: 22px;
  font-weight: 600;
  margin-bottom: 16px;
  letter-spacing: 1px;
}

.user-meta {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.meta-item {
  display: flex;
  align-items: center;
  font-size: 15px;
  opacity: 0.95;
}

.meta-item .van-icon {
  margin-right: 8px;
  font-size: 16px;
  opacity: 0.8;
}

.meta-label {
  min-width: 42px;
  opacity: 0.85;
}

.meta-value {
  flex: 1;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}


.menu-item-title {
  height: 16px;
  line-height: 16px;
  font-size: 14px;
}

.menu-item {
  width: 100%;
  align-items: center;
  justify-content: space-around;
}

.el-link.help {
  color: rgba(255, 255, 255, 0.9);
  position: absolute;
  right: 0px;
  top: 0;
  background: rgba(255, 255, 255, 0.15);
  padding: 4px 12px;
  border-radius: 20px;
  backdrop-filter: blur(4px);
  border: 1px solid rgba(255, 255, 255, 0.2);
}

.el-link.help:hover {
  background: rgba(255, 255, 255, 0.25);
}

.el-link.help .van-icon {
  margin-right: 4px;
}

.user-msg {
  padding: 0 10px 100px 10px;
}

.user-msg-item {
  text-align: left;
  padding-top: 20px;
}

.user-msg .user-msg-title {
  font-size: 16px;
  color: #333;
  border-radius: 5px;
  background-color: var(--igix-icon);
  padding: 2px 4px;
  display: inline-block;
}

.user-msg-item-detail {
  box-shadow: var(--el-box-shadow-light);
  border: 1px solid #ccc;
  border-radius: 4px;
  margin-top: 10px;
  padding: 7px 0 0 7px;
  color: #444;
}
</style>