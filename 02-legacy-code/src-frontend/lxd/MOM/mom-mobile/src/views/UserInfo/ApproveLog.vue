<template>
  <div class="body-bg ">
    <el-steps direction="vertical" space="100px">
      <el-step v-for="item in tableData" :title="item.name" status="process">
        <template #description>
          <div class="des-row" v-for="des in item.Details">
            <div class="log-operator-name">{{ des.operatorName }}</div>
            <div class="log-start-time">{{ des.startTime }}</div>
            <div class="log-message-and-times" v-if="des.action">
              <div class="log-message">{{ des.message }}</div>
              <div>
                <div class="log-log-time">
                  处理时间：{{des.lastModifiedTime}}
                </div>
              </div>
              <div class="log-terminal">
                来自：{{des.terminal === 'web'? '电脑端' : '移动端'}}
              </div>
            </div>
            <div v-else>待处理（{{ des.readTime? '已读' : '未读' }}）</div>
          </div>
        </template>
      </el-step>
    </el-steps>
  </div>
</template>

<script setup lang="ts">
import { $post } from '@/utils/request';
import { parseTime } from '@/utils/tool';
import { onMounted, reactive, ref } from 'vue';


/* ✨ 变量声明 */
const routeQuery = reactive({
  appId: '',
  id: '',
  sourceId: '',
  categoryId: '',
  processInstanceId: '',
  flowInstanceId: '',
});

const tableData = ref<any[]>([]);

/* ✨ 功能声明 */

// 加载数据
function loadData() {
  tableData.value = [];
  $post('/api/runtime/task/v1.0/comment/list', {
    "bizInstId": null,
    "procInstId": routeQuery.processInstanceId || routeQuery.flowInstanceId,
    "includeHistory": false,
    "includeRetrieve": false,
    "onlyIncludeCurrentProcInst": true,
    "includeAdminOperate": false,
    "isAdminOperateView": false
  }).then((res) => {
    const data = res || [];
    // 将tableData按每项的taskName分组
    const groupData: { [x: string]: any } = {};
    data.forEach((item: any) => {
      item.sortTime = parseTime(item.sortTime);
      item.startTime = parseTime(item.startTime);
      item.logTime = parseTime(item.logTime);
      item.lastModifiedTime = parseTime(item.lastModifiedTime);
      item.createdTime = parseTime(item.createdTime);

      if (groupData[item.taskName]) {
        groupData[item.taskName].Details.push(item);
      } else {
        groupData[item.taskName] = {
          name: item.taskName,
          Details: [item]
        };
        tableData.value.push(groupData[item.taskName]);
      }
    });

  });
}

/* ✨ 其他函数声明 */
// 初始化
function init() {
  loadData();
}

/* ✨ 默认函数 */

onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery, params);
    init();
  }
})
</script>

<style scoped lang="scss">
.body-bg {
  overflow: auto;
  padding: 20px 20px 0 10px;
  box-sizing: border-box;
}

.log-operator-name {
  font-size: 13px;
  color: #4297fa;
  text-align: left;
  overflow: hidden;
  text-overflow: ellipsis;
}

.des-row {
  margin-bottom: 10px;
}

.log-start-time {
  font-size: 12px;
  color: #848C9A;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.log-message-and-times {
  background: #f5f8fc;
  border-radius: 3px;
  padding: 8px;
  margin-top: 4px;
  font-size: 12px;
  color: #848C9A;
}

.log-message {
  font-size: 13px;
  color: #2D2F33;
  padding-bottom: 4px;
  white-space: pre-wrap;
  word-break: break-all;
}
</style>