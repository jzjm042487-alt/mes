<template>
  <div class="body-bg ">
    <!-- iframe展示formUrl -->
    <iframe :src="formUrl" style="width: 100%; height: 100%; border: none;"></iframe>

    <el-collapse v-model="activeNames" @change="queryApprovalRecord" style="padding-left: 20px;">
      <el-collapse-item title="审批记录" name="1">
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
                      处理时间：{{ des.lastModifiedTime }}
                    </div>
                  </div>
                  <div class="log-terminal">
                    来自：{{ des.terminal === 'web' ? '电脑端' : '移动端' }}
                  </div>
                </div>
                <div v-else>待处理（{{ des.readTime ? '已读' : '未读' }}）</div>
              </div>
            </template>
          </el-step>
        </el-steps>
      </el-collapse-item>
    </el-collapse>

    <div class="act-box">
      <div class="act-btn">
        <el-radio-group v-model="formData.code" @change="queryProcessInfo">
          <el-radio v-for="item in btnList" :value="item.code" :label="item.code" size="small" border>{{ item.name
          }}</el-radio>
        </el-radio-group>
      </div>

      <div class="act-content">

        <div v-if="formData.code === 'Transfer'">
          <p class="label">移交给到:</p>
          <el-input v-model="formData.userName" placeholder="请选择人员" clearable readonly
            @click="openUserSelect"></el-input>
        </div>

        <div v-else-if="formData.code === 'Comment'">
          <p class="label">评论:</p>
          <el-input v-model="formData.remark" placeholder="请输入" clearable type="textarea"
            :autosize="{ minRows: 3 }"></el-input>
        </div>

        <div v-else>
          <p class="label">备注:</p>
          <el-input v-model="formData.remark" placeholder="备注" clearable type="textarea"
            :autosize="{ minRows: 3 }"></el-input>
          <p class="label">附件:</p>
          <div class="file-box" v-for="item in fileList">
            <span class="file-name">{{ item.fileName }}</span>
            <el-button type="primary" @click="deleteFile(item)" link>删除</el-button>
          </div>
          <input type="file" clearable ref="FILE" @change="uploadFile" />

          <p class="label" v-if="formData.code === 'Pass'">下一个流程:</p>
          <p class="label" v-if="formData.code === 'Back'">驳回到:</p>
          <DialogPicker :list-data="simulationPaths" @submit="(val: any, lab: any) => { formData.simulationName = lab }"
            title="请选择" :filter="true" @init="" v-model="formData.simulationName"></DialogPicker>
        </div>

      </div>

      <el-button type="primary" size="large" @click="submit" round style="width: 90%;">提 交</el-button>

    </div>

    <!-- 弹窗 -->
    <UserSelect ref="USERSLECT" @submit="setUser">
    </UserSelect>
  </div>
</template>

<script setup lang="ts">
import { $get, $post, $put } from '@/utils/request';
import { ElMessage, ElMessageBox } from 'element-plus';
import { onMounted, reactive, ref } from 'vue';
import DialogPicker from "@/components/DialogPicker.vue";
import UserSelect from "./component/UserDraw.vue";
import { useRouter } from 'vue-router';
import { parseTime } from '@/utils/tool';
import { v4 as uuidv4 } from 'uuid'

const router = useRouter();

/* ✨ 变量声明 */
const USERSLECT = ref<any>();
const FILE = ref<any>();
const formUrl = ref('');
const routeQuery = reactive({
  appId: '',
  id: '',
  sourceId: '',
  categoryId: '',
  processInstanceId: '',
});

const activeNames = ref<string[]>([]); // 审批记录折叠面板
const tableData = ref<any[]>([]); // 审批记录数据

const btnList = ref<any[]>([]); // 按钮列表
const simulationPaths = ref<any[]>([]); // 流程路径
const fileList = ref<any[]>([]); // 文件列表


interface IFormData {
  code: string;
  remark: string;
  procDefs: any;
  simulation: string;
  simulationName: string;
  user: string;
  userName: string;
}

const formData = reactive<IFormData>({
  code: "",
  remark: "",
  procDefs: [],
  simulation: "",
  simulationName: "",
  user: "",
  userName: "",
});

const setUser = (val: any[], cb: any) => {
  formData.user = val[0].id;
  formData.userName = val[0].name;
  cb();
};
/* ✨ 功能声明 */
// 点击查询流程信息
function queryProcessInfo() {
  $post('/api/runtime/wf/v1.0/workItems/complete-simulation', {
    conclusionValue: formData.code,
    workItemId: routeQuery.sourceId
  })
    .then((res) => {
      formData.procDefs = res.procDefs;
      simulationPaths.value = res.simulationPaths;
      simulationPaths.value.forEach(item => {
        item.label = item.name;
        item.value = item.id;
      });
      formData.simulation = res.simulationPaths[0].id;
      formData.simulationName = res.simulationPaths[0].name;
    })
}

// 查询审批记录
function queryApprovalRecord() {
  if (activeNames.value.includes('1')) {
    // 加载数据
    tableData.value = [];
    $post('/api/runtime/task/v1.0/comment/list', {
      "bizInstId": null,
      "procInstId": routeQuery.processInstanceId,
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
}

// 上传文件
function uploadFile(e: any) {
  const file = FILE.value.files[0];
  const main = () => {
    const body = new FormData();
    const fileId = uuidv4();
    body.append('file', file);
    const info = {
      "formId": routeQuery.processInstanceId,
      "metadataId": fileId,
      "mode": 1,
      "rootId": "wf_attachment",
      "size": file.size,
      "fileName": file.name,
    }
    body.append('uploadEntity', JSON.stringify(info));
    $post('/api/runtime/dfs/v1.0/formdoc/single', body, {}, {
      headers: {
        "content-type": 'multipart/form-data;'
      }
    }).then((res) => {
      fileList.value.push({
        file,
        metadataId: fileId,
        fileName: file.name,
        fileSize: file.size,
      })
    })
    FILE.value.value = '';
  }
  fileList.value.some((item, index) => {
    if (item.fileName === file.name) {
      ElMessageBox.confirm('文件已存在，是否覆盖？', '系统提示', {
        confirmButtonText: '确认',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        deleteFile(item).then(() => {
          main();
         });
      })
      return true;
    }
    if (index === fileList.value.length - 1) {
      main();
    }
  })

}
// 删除文件
function deleteFile(item: any) {
  return $put('/api/runtime/dfs/v1.0/formdoc/cancel', {
    "metadataIdList": [
      item.metadataId
    ],
    "rootId": "wf_attachment"
  })
    .then(() => {
      const index = fileList.value.findIndex(file => file.metadataId === item.metadataId);
      fileList.value.splice(index, 1);
    })
}

// 提交
function submit() {
  let str = "";
  if (formData.code === "") {
    str = '请选择意见;'
  }
  if (formData.simulationName === "") {
    str = '未设置下一流程;'
  }
  if (str) {
    ElMessage.error();
    return;
  }
  $get('/api/runtime/task/v1.0/event', {
    taskCategoryId: routeQuery.categoryId,
    processInstanceId: routeQuery.processInstanceId,
  }).then((res) => {
    if (formData.code === 'Transfer' && formData.user) {
      $post('/api/runtime/wf/v1.0/workItems/transfer', {
        "workItemId": routeQuery.sourceId,
        "assignee": formData.user,
        "comment": formData.remark,
        "addendum": {},
        "priority": 0
      }).then(() => {
        ElMessage.success('操作成功');
        router.go(-1);
      })
    } else if (formData.code === 'Pass' || formData.code === 'Back') {
      $post('/api/runtime/wf/v1.0/workItems/complete', {
        comment: formData.remark,
        addendum: {},
        conclusionValue: formData.code,
        nextFlowNodes: simulationPaths.value.find(item => item.id === formData.simulation)?.nodeInfoList || [],
        priority: 0,
        signAssignees: [],
        otherAssignNodes: [],
        workItemId: routeQuery.sourceId,
      }).then(() => {
        ElMessage.success('操作成功');
        router.go(-1);
      })
    } else if (formData.code === 'Comment') {
      $post('/api/runtime/wf/v1.0/workItems/comment', {
        "workItemId": routeQuery.sourceId,
        "comment": formData.remark,
        "addendum": {}
      }).then(() => {
        ElMessage.success('评论成功');
      })
    }
  })
}

/* ✨ 其他函数声明 */
// 打开人员选择
function openUserSelect() {
  USERSLECT.value.init();
}
// 获取按钮信息
function getButtonInfo() {
  $get(`/api/runtime/task/v1.0/tasks/${routeQuery.id}/action-definition-list?&actionGroup=additional,undo,complete`).then((res) => {
    btnList.value = res || [];
    if (res.length) {
      formData.code = res[0].code;
      queryProcessInfo();
    }
  })
}
// 获取文件列表信息
function getFileList() {
  $get('/api/runtime/dfs/v1.0/rootsetting/info?id=wf_attachment', {}).then((fileinfo) => { 
    if (fileinfo.allowedMultiUpload) {
      $get('/api/runtime/dfs/v1.0/formdoc/uploadedfile/infolist', {
        rootid: 'wf_attachment',
        formid: routeQuery.processInstanceId,
      }).then((res) => {
        fileList.value = res || [];
      });
    }
  })
}
// 初始化
function init() {
  getButtonInfo();
  getFileList();
}

/* ✨ 默认函数 */

onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    Object.assign(routeQuery, params);

    const formInfo = JSON.parse(history.state.formInfo);
    Object.assign(routeQuery, { appId: formInfo.appId })
    if (formInfo.appId) {
      $get(`/api/runtime/sys/v1.0/functions/funcInvok/${formInfo.appId}?eventPara=dGFzayZhcHByb3ZhbA==`, {}).then((res) => {
        formUrl.value = res.invokingConfig.url;
        init();
      });
    } else if(formInfo.url) {
      formUrl.value = formInfo.url;
      if (Array.isArray(formInfo.parameters)) {
        formInfo.parameters.forEach((item: any) => {
          formUrl.value += '&' + item.code + '=' + item.value;
        });
      }
      const query = {
        'workItemId': params.sourceId,
        'procInstId': params.processInstanceId,
        'taskState': params.state,
        'isAssign': false,
        'UIStateInProcess': 'Approving',
        // 'formFormatConfigToken': '9eb987d0-eaf8-613d-d07b-feb352ab9917'
      }
      for (const key in query) {
        formUrl.value += '&' + key + '=' + query[key as keyof typeof query];
      }
      init();
    }
  }
})
</script>

<style scoped lang="scss">
.body-bg {
  overflow: auto;
}

.act-box {
  margin: 20px 0;

  .act-content {
    margin-top: 20px;
    padding: 0 20px 20px 20px;
    text-align: left;
  }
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

.file-box {
  display: flex;
  justify-content: space-between;
  background: #f5f8fc;
  margin-bottom: 10px;
  padding: 0 5px;
  .file-name {
    padding: 5px 0;
    width: 70%;
  }
}
</style>