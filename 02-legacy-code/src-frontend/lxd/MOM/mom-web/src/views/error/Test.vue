<template>
  <div id='VRequest' class="fx-fill">
    <el-divider>AJAX测试</el-divider>
    <div class="fx-col">
      <el-tabs v-model="activeTab" stretch class="fx-col" style="height: 100%;">
        <el-tab-pane name="post" label="POST" class="fx-col" style="height: 100%;">
          <div style="overflow: hidden;">
            <h4>1.参数</h4>
            <el-form :model="formData" label-width="70px" label-position="left" :rules="formRule" ref="FORM">
              <el-form-item label="URL：" prop="url">
                <el-input v-model="formData.url" placeholder="请求地址"></el-input>
              </el-form-item>

              <div class="form-json">
                <div>
                  <el-form-item label="Query：" prop="query">
                    <el-input v-model="formData.query" @focus="focusHandle(formData.query)" autosize
                      placeholder="QUERY参数将被拼接到URL" type="textarea"></el-input>
                  </el-form-item>
                  <el-form-item label="Body：" prop="body">
                    <el-input v-model="formData.body" @focus="focusHandle(formData.body)"
                      :autosize="{ minRows: 1, maxRows: 20 }" placeholder="BODY参数将转换为JSON" type="textarea"></el-input>
                  </el-form-item>
                  <el-form-item label="请求头：" prop="config">
                    <el-input v-model="formData.config" @focus="focusHandle(formData.config)"
                      :autosize="{ minRows: 1, maxRows: 20 }" placeholder="Content-Type等" type="textarea"></el-input>
                  </el-form-item>
                  <el-form-item label="Res：" prop="res">
                    <el-input v-model="formData.res" @focus="focusHandle(formData.res)" placeholder="请求结果" readonly
                      type="textarea"></el-input>
                  </el-form-item>
                  <el-form-item label="">
                    <el-button @click="submitFrom" :loading="loading" type="primary">请 求</el-button>
                  </el-form-item>
                </div>
                <div class="json-view">
                  <JsonViewer :value="formatJSON" :expand-depth=5 copyable sort></JsonViewer>
                </div>
              </div>

            </el-form>
          </div>
        </el-tab-pane>
        <el-tab-pane name="get" label="GET" class="fx-col" style="height: 100%;">
          <div style="overflow: hidden;">
            <h4>1.参数</h4>
            <el-form :model="formData" label-width="70px" label-position="left" :rules="formRule" ref="FORM">
              <el-form-item label="URL：" prop="url">
                <el-input v-model="formData.url" placeholder="请求地址"></el-input>
              </el-form-item>

              <div class="form-json">
                <div>
                  <el-form-item label="QUERY：" prop="query">
                    <el-input v-model="formData.query" @focus="focusHandle(formData.query)" autosize
                      placeholder="QUERY参数将被拼接到URL" type="textarea"></el-input>
                  </el-form-item>
                  <el-form-item label="请求头：" prop="config">
                    <el-input v-model="formData.config" @focus="focusHandle(formData.config)"
                      :autosize="{ minRows: 1, maxRows: 20 }" placeholder="Content-Type等" type="textarea"></el-input>
                  </el-form-item>
                  <el-form-item label="RES：" prop="res">
                    <el-input v-model="formData.res" @focus="focusHandle(formData.res)" placeholder="请求结果"
                      type="textarea"></el-input>
                  </el-form-item>
                  <el-form-item label="">
                    <el-button @click="submitFrom" :loading="loading" type="primary">请 求</el-button>
                  </el-form-item>
                </div>
                <div class="json-view">
                  <JsonViewer :value="formatJSON" :expand-depth=5 copyable sort></JsonViewer>
                </div>
              </div>
            </el-form>
          </div>
        </el-tab-pane>
      </el-tabs>
    </div>

  </div>
</template>
<script lang="ts" setup>
import { $post, $get } from "@/utils/request";
import { reactive, ref } from "vue";
import JsonViewer from 'vue-json-viewer';


// 页面控制
const FORM = ref();
const loading = ref(false);
const activeTab = ref("post");



let formData = reactive({
  url: "",
  query: "{}",
  body: "{}",
  config: "{}",
  res: ""
});
const formRule = {
  url: { required: true, message: '请求路径必填', trigger: 'blur' },
  query: { validator: objrule, trigger: 'change' },
  body: { validator: objrule, trigger: 'change' },
};

const formatJSON = ref('');// 格式化后的效果

/* ✨ 函数 */

// 提交请求
function submitFrom() {
  loading.value = true;
  FORM.value && FORM.value.validate(async (valid: any, fields: any) => {
    if (valid) {
      if (activeTab.value === 'post') {
        await $post(formData.url, JSON.parse(formData.body), JSON.parse(formData.query), JSON.parse(formData.config)).then((res) => {
          formData.res = JSON.stringify(res);
        })
      } else {
        await $get(formData.url, JSON.parse(formData.query), JSON.parse(formData.config)).then((res) => {
          formData.res = JSON.stringify(res);
        })
      }
    }
  })
  loading.value = false;
}

// 参数表单
function objrule(rule: any, value: string, callback: Function) {
  let val = value.trim()
  if (/^[\{\[][\S\s]*[\}\]]$/.test(val)) {
    try {
      JSON.parse(val);
      formatJSON.value = JSON.parse(val);
    } catch {
      formatJSON.value = val;
      callback(new Error('JSON字符串格式错误'));
    }
    callback();
  } else {
    callback(new Error('JSON字符串格式错误'));
  }
}
// 获取焦点时
function focusHandle(val: string) {
  try {
    JSON.parse(val);
    formatJSON.value = JSON.parse(val);
  } catch {
    formatJSON.value = val;
  }
}
</script>


<style lang='scss' scoped>
#VRequest {
  h4 {
    color: #333;
    padding: 0;
    padding-top: 10px;
  }

  .el-form {
    padding: 0 16px;
    border-bottom: 1px solid #f90;

    .form-json {
      display: grid;
      grid-template-columns: 1fr 1fr;
      grid-template-rows: 1fr;
      grid-column-gap: 10px;
    }

    .json-view {
      height: 500px;
      overflow-y: auto;
      border: 1px solid #f90;
    }
  }
}
</style>