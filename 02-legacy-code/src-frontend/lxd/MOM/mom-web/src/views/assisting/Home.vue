<template>
  <div class="web-body-bg fx-col">
    <!-- 头部搜索 -->
    <nav class="header-search" style="padding-top: 1.625rem;">
      <VForm :form-data="filterData" :field-conf="fieldConf" @submit="submitForm" :line="true">
      </VForm>
    </nav>

    <main class="main-table fx-col fx-fill">
      <!-- 表头功能栏 -->
      <div class="table-header fx-b-c">
        <div class="fx" style="align-items: baseline;">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>协助人员信息</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" @click="edits" :disabled="editsBtnAble" style="color: #fff;"
            :color="__primary">批量编辑</el-button>
          <el-button size="small" @click="remove" :disabled="removeAble" type="danger">删除</el-button>
          <el-button size="small" @click="ShowModal" style="color: #fff;" :color="__primary">新增</el-button>
        </div>
      </div>

      <!-- 表格主体 -->
      <VTable :columns="(Columns as any)" :table-data="tableData" :small="true" :isPagination="isPagination"
        @handlePageSize="loadData" @handlePageNumber="loadData" :row-click="rowClick" @selection-change="selectChange"
        :is-type="'radio'">
        <!-- 使用下划线间隔命名slot方便搜索 -->
      </VTable>
      <div style="height: 350px;padding: 6px 14px;border: 1px solid rgba(57, 66, 100, .08);">
        <el-form :model="formData" style="height: 200px;" inline ref="TABFORM" class="edit-form">
          <el-tabs v-model="activeName" style="height: 100%;">
            <el-tab-pane name="1" label="数据权限">
              <el-form-item label="车间：">
                <el-select v-model="factory" remote :remote-method="getFactory" filterable :disabled="editAble" multiple
                  :loading="selectLoad" placeholder="请选择" value-key="id" collapse-tags :max-collapse-tags="3"  style="width: 420px;">
                  <el-option v-for="item in factoryOpt" :label="item.momfactoryshortname" :value="item"></el-option>
                </el-select>
              </el-form-item>
            </el-tab-pane>
            <el-tab-pane name="2" label="工种">
              <el-form-item label="工种：">
                <el-select v-model="typework" remote :remote-method="getTypework" filterable :disabled="editAble"
                  multiple :loading="selectLoad" placeholder="请选择" value-key="id" style="width: 400px;">
                  <el-option v-for="item in typeworkOpt" :label="item.momtypeworkname" :value="item"></el-option>
                </el-select>
              </el-form-item>
            </el-tab-pane>
            <el-tab-pane name="3" label="焊工资质">
              <el-form-item label="钢印号:">
                <el-input v-model="formData.welderList[0].momsteelsealnumber" :disabled="editAble"
                  placeholder=""></el-input>
              </el-form-item>
              <el-form-item label="资质类型:">
                <el-input v-model="formData.welderList[0].momqualificationtype" :disabled="editAble"
                  placeholder=""></el-input>
              </el-form-item>
              <el-form-item label="资质项目:">
                <el-input v-model="formData.welderList[0].momqualificationproject" :disabled="editAble"
                  placeholder=""></el-input>
              </el-form-item>
              <el-form-item label="是否有效:">
                是
              </el-form-item>
              <el-form-item label="到期时间:">
                <el-date-picker v-model="formData.welderList[0].momexpirationtime" :disabled="editAble"
                  format="YYYY-MM-DD" placeholder="日期"></el-date-picker>
              </el-form-item>
            </el-tab-pane>
            <el-tab-pane name="4" label="质检资质">
              <el-form-item label="质检类型:">
                <el-input v-model="formData.inspectionList[0].mominspectiontype" :disabled="editAble"
                  placeholder=""></el-input>
              </el-form-item>
              <el-form-item label="类型等级:">
                <el-input v-model="formData.inspectionList[0].momtyperank" :disabled="editAble"
                  placeholder=""></el-input>
              </el-form-item>
              <el-form-item label="证书编号:">
                <el-input v-model="formData.inspectionList[0].momcertificatenumber" :disabled="editAble"
                  placeholder=""></el-input>
              </el-form-item>
              <el-form-item label="到期时间:">
                <el-date-picker v-model="formData.inspectionList[0].momexpirationtime" :disabled="editAble"
                  format="YYYY-MM-DD" placeholder="日期"></el-date-picker>
              </el-form-item>
            </el-tab-pane>
            <el-tab-pane name="5" label="仓库权限">
              <el-form-item label="仓库名称：">
                <el-select v-model="house" filterable :disabled="editAble" multiple :loading="selectLoad"
                  placeholder="请选择" value-key="id" collapse-tags :max-collapse-tags="3" style="min-width: 420px;">
                  <el-option v-for="item in houseOpt" :label="item.momwarehousename" :value="item"></el-option>
                </el-select>
              </el-form-item>
            </el-tab-pane>
            <el-tab-pane name="6" label="电子签名">
              <div class="fx">
                <div class="el-upload-list--picture-card" style="position: relative;margin:5px 20px 0 0;">
                  <el-image style="width: 140px; height: 140px;" :src="formData.momesignature" fit="contain"
                    v-show="!!formData.momesignature" alt="电子签名图片"></el-image>
                  <span class="el-upload-list__item-actions">
                    <span class="el-upload-list__item-preview" @click="handlePictureCardPreview({url: formData.momesignature})">
                      <el-icon><zoom-in /></el-icon>
                    </span>
                  </span>
                </div>
                <el-upload action="/api/dgmompt/dgmomgl/v1.0/UserAssistInfo/uploadSignature" list-type="picture-card"
                  :on-change="handleUpload" :limit="1" :on-exceed="handleExceed" :auto-upload="false"
                  accept=".png,.jpg,.jpeg" :disabled="editAble" ref="UPLOAD" :http-request="uploadFile">
                  <div style="width: 100%;" class="fx-col fx-c-c">
                    <el-icon style="color: #07c160;"><Upload /></el-icon>
                    <div style="padding: 0.2rem 0;" class="red">图片名请勿包含中文</div>
                  </div>
                  <template #file="{ file }">
                    <div>
                      <img class="el-upload-list__item-thumbnail" :src="file.url" alt="电子签名图片" />
                      <span class="el-upload-list__item-actions">
                        <span class="el-upload-list__item-preview" @click="handlePictureCardPreview(file)">
                          <el-icon><zoom-in /></el-icon>
                        </span>
                      </span>
                    </div>
                  </template>
                </el-upload>
              </div>

              <el-dialog v-model="dialogVisible">
                <img w-full :src="dialogImageUrl" alt="Preview Image" />
              </el-dialog>
            </el-tab-pane>
          </el-tabs>
        </el-form>
        <div class="fx-e-c ">
          <el-button size="small" @click="editAble = true">取消</el-button>
          <el-button size="small" @click="edit" :disabled="editBtnAble" style="color: #fff;"
            :color="__primary">编辑</el-button>
          <el-button @click="SaveFile" :disabled="editAble" size="small" type="success">保存</el-button>
        </div>
      </div>
    </main>

    <!-- 弹窗 -->
    <AddUser @submit="commit" ref="ADDUSER" />
  </div>
</template>

<script lang="ts" setup>
import { reactive, ref, onMounted, computed } from 'vue';
import VForm from "@/components/form/index.vue";
import VTable from "@/components/table/index.vue";
import { getTheme } from "@/utils/tool";
const { __primary } = getTheme()
import AddUser from "@/components/select/UserSelect.vue";
import { $post } from '@/utils/request';
import { ElMessageBox, ElNotification } from 'element-plus';


/* ✨ 常量 */
// 筛选表单字段
const fieldConf = [{
  prop: "code",
  label: "账号"
}, {
  prop: "name",
  label: "姓名"
},]
// 表格字段配置
const Columns = [
  {
    label: "账号",
    prop: "code",
  },
  {
    label: "用户名",
    prop: "name",
  },
  {
    label: "所属车间",
    prop: "momfactoryshortname",
  },
  {
    label: "班组名称",
    prop: "momteamname",
  },
  {
    label: "隶属组织",
    prop: "name_chs",
  },
  {
    label: "备注",
    prop: "remark",
    width: 300
  },
]

const TABFORM = ref();
const ADDUSER = ref();
/* ✨ 变量 */

let removeAble = computed(() => {
  return selections.value.length === 0
});
let editBtnAble = computed(() => {
  return selections.value.length !== 1
});
// 批量编辑
let editsBtnAble = computed(() => {
  return selections.value.length <= 1
});
let activeName = ref("1");
// 弹窗
let editAble = ref(true);

// 筛选表单
let filterData = reactive({
  code: "", //账号
  name: "", //姓名
})
//表格
let tableData = ref<any[]>([]);
// 复选框
let selections = ref<any[]>([]);
// 分页器
const isPagination = ref({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})

// 表单
let formData = reactive({
  "id": "",
  ids: "",
  "momesignature": "",
  "momfactoryid": "",
  "momfactoryshortname": "",
  "momtypeworkid": "",
  "momtypeworkname": "",
  "momwarehouseid": "",
  "momwarehousename": "",
  "welderList": [{
    "id": "",
    "momsteelsealnumber": "",
    "momqualificationtype": "",
    "momqualificationproject": "",
    "momexpirationtime": ""
  }],
  "inspectionList": [{
    "id": "",
    "momcertificatenumber": "",
    "mominspectiontype": "",
    "momtyperank": "",
    "momexpirationtime": ""
  }]
})
// 下拉选项
let selectLoad = ref(false);
// 班组
let factory = ref<any[]>([]);
let factoryOpt = ref<any[]>([]);
// 工种
let typework = ref<any[]>([]);
let typeworkOpt = ref<any[]>([]);
// 仓库
let house = ref<any[]>([]);
let houseOpt = ref<any[]>([]);

// 文件上传
const UPLOAD = ref<any>()
const laodImage = ref(false) // 是否上传图片
const dialogImageUrl = ref('')  // 预览
const dialogVisible = ref(false)

// 预览文件
const handlePictureCardPreview = (file: any) => {
  dialogImageUrl.value = file.url!
  dialogVisible.value = true
}

const handleExceed = (file: any) => {
  UPLOAD.value.clearFiles();
  UPLOAD.value.handleStart(file[0]);
}
const handleUpload = () => {
  formData.momesignature = "";
  laodImage.value = true;
}

/* ✨ 事件函数 */

// 加载数据
async function loadData() {
  Reset();
  await $post("/api/dgmompt/dgmomgl/v1.0/UserAssistInfo/queryUserAssistInfoList", {
    "code": filterData.code,
    "name": filterData.name,
    "limitlength": isPagination.value.pageSize,
    "startpage": isPagination.value.pageNumber
  })
    .then((res: any) => {
      if (res.status == 200) {
        tableData.value = res.data || [];
        isPagination.value.total = res.count;
      }
    })
}

// 班组
async function getFactory(searchValue: string) {
  selectLoad.value = true;
  await $post("/api/dgmompt/dgmomgl/v1.0/UserAssistInfo/queryFactoryList ", { searchValue: searchValue }, false)
    .then((res: any) => {
      if (res.status == 200) {
        factoryOpt.value = res.data;
        selectLoad.value = false;
      }
    })
}
// 工种
async function getTypework(searchValue: string) {
  selectLoad.value = true;
  await $post("/api/dgmompt/dgmomgl/v1.0/UserAssistInfo/queryTypeWorkList", { searchValue: searchValue }, false)
    .then((res: any) => {
      if (res.status == 200) {
        typeworkOpt.value = res.data;
        selectLoad.value = false;
      }
    })
}
// 仓库
async function getHouse() {
  selectLoad.value = true;
  await $post("/api/dgmompt/dgmomgl/v1.0/UserAssistInfo/queryWareHouseList", {}, false)
    .then((res: any) => {
      if (res.status == 200) {
        houseOpt.value = res.data;
        selectLoad.value = false;
      }
    })
}
/* ✨ 功能按钮 */
// 筛选
function submitForm() {
  isPagination.value.pageNumber = 1;
  loadData();
}
// 编辑
function edit() {
  if (formData.ids !== selections.value[0].id) {
    rowClick(selections.value[0]);
  }
  editAble.value = false;
}
// 批量编辑
function edits() {
  Reset();
  editAble.value = false;
}
// 删除
async function remove() {
  ElMessageBox.confirm('是否删除选中数据？', '系统提示', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    $post("/api/dgmompt/dgmomgl/v1.0/UserAssistInfo/deleteUserAssistInfo", { id: selections.value.map((v) => v.id).join(',') })
      .then((res: any) => {
        if (res.status == 200) {
          ElNotification.success("删除成功")
          loadData();
        }
      })
  })
}
//重置
function Reset() {
  UPLOAD.value.clearFiles();
  formData.ids = "";
  editAble.value = true;
  factory.value = [];
  typework.value = [];
  house.value = [];
  for (const key in formData.welderList[0]) {
    (formData.welderList[0] as any)[key] = "";
  }
  for (const key in formData.inspectionList[0]) {
    (formData.inspectionList[0] as any)[key] = "";
  }
  TABFORM.value.resetFields();
}

// 上传文件
async function SaveFile() {
  let flag = false;
  if (selections.value.length === 0) { return; }
  else if (selections.value.length === 1) {
    flag = true;
  }
  else if (selections.value.length > 1) {
    await ElMessageBox.confirm('当前选中多条数据，是否执行批量修改（注意：无法批量上传电子签名）？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then((res) => {
      UPLOAD.value.clearFiles();
      flag = true;
    }).catch((err) => { })
  }
  if (flag) {
    if (laodImage.value) {
      UPLOAD.value.submit();
    }else{
      Save();
    }
  }
}
// 上传文件请求
const uploadFile = (options: any) => {
  $post("/api/dgmompt/dgmomgl/v1.0/UserAssistInfo/uploadSignature", { files: options.file }, {}, {
    headers: { "Content-Type": "multipart/form-data" }
  }).then((res: any) => {
    if (res.status == 200) {
      ElNotification.success("文件上传成功");
      formData.momesignature = res.data;
      laodImage.value = false;
      Save();
    }
  })
}
// 保存
async function Save() {
  formData.ids = selections.value.map((item) => item.id).join(',');
  formData.momfactoryid = factory.value.map((item) => item.id).join(',');
  formData.momfactoryshortname = factory.value.map((item) => item.momfactoryshortname).join(',');
  formData.momtypeworkid = typework.value.map((item) => item.id).join(',');
  formData.momtypeworkname = typework.value.map((item) => item.momtypeworkname).join(',');
  formData.momwarehouseid = house.value.map((item) => item.id).join(',');
  formData.momwarehousename = house.value.map((item) => item.momwarehousename).join(',');
  $post("/api/dgmompt/dgmomgl/v1.0/UserAssistInfo/updateBatchUserAssistInfo", formData)
    .then((res: any) => {
      if (res.status == 200) {
        editAble.value = true;
        ElNotification.success("修改成功");
        loadData();
      }
    })
}

/* ✨ 弹窗 */

// 提交
async function commit(user: any[]) {
  await $post("/api/dgmompt/dgmomgl/v1.0/UserAssistInfo/addUserAssistInfo", user)
    .then((res: any) => {
      if (res.status == 200) {
        ElNotification.success("添加成功！");
        submitForm();
      }
    })
};

/* ✨ 默认执行函数 */
onMounted(() => {
  loadData();
  getFactory("");
  getTypework("");
  getHouse();
})

async function selectChange(data: any[]) {
  selections.value = data;
  if (editAble.value === false) {
    Reset();
  }
}

async function rowClick(row: any) {
  Reset();
  await $post("/api/dgmompt/dgmomgl/v1.0/UserAssistInfo/queryUserAssistInfo", { id: row.id }).then((res) => {
    if (res.status == 200) {
      let opt = res.data;
      formData.ids = opt.id;
      formData.momesignature = opt.momesignature;
      const factoryIds = opt.momfactoryid ? opt.momfactoryid.split(',') : [];
      const factoryNames = opt.momfactoryshortname ? opt.momfactoryshortname.split(',') : [];

      const typeworkIds = opt.momtypeworkid ? opt.momtypeworkid.split(',') : [];
      const typeworkNames = opt.momtypeworkname ? opt.momtypeworkname.split(',') : [];

      const houseIds = opt.momwarehouseid ? opt.momwarehouseid.split(',') : [];
      const houseNames = opt.momwarehousename ? opt.momwarehousename.split(',') : [];
      if (factoryIds.length !== factoryNames.length || typeworkIds.length !== typeworkNames.length) {
        ElNotification.error("车间/工种的id和name长度不一致")
        return;
      }
      factory.value = factoryIds.map((item: any, i: number) => {
        return {
          id: item,
          momfactoryshortname: factoryNames[i],
        }
      });
      typework.value = typeworkIds.map((item: any, i: number) => {
        return {
          id: item,
          momtypeworkname: typeworkNames[i],
        }
      });
      house.value = houseIds.map((item: any, i: number) => {
        return {
          id: item,
          momwarehousename: houseNames[i],
        }
      });
      Object.assign(formData.inspectionList[0], (Array.isArray(opt.inspectionList) && opt.inspectionList[0]) ? opt.inspectionList[0] : {});
      Object.assign(formData.welderList[0], (Array.isArray(opt.welderList) && opt.welderList[0]) ? opt.welderList[0] : {});
    }

  })
}
// 新增
async function ShowModal(row: any) {
  ADDUSER.value.open();
}
</script>

<style scoped>
.el-tab-pane {
  padding-top: 10px;
  text-align: left;
}

.edit-form {
  position: relative;
}

.edit-btn {
  position: absolute;
  top: 10px;
  right: 20px;
}
</style>