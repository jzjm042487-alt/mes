<template>
  <div class="body-bg fx-col">
    <!-- 头部搜索 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div  class="el-tabs fill-tabs" stretch style="height: 100%;">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <el-input v-model="formData.jobNumber" @keyup.enter="confirmClick" placeholder="工号"></el-input>
            </el-col>
            <el-col :span="12">
              <el-input v-model="formData.partDrawingNumber" @keyup.enter="confirmClick"
                placeholder="部件图号"></el-input>
            </el-col>
          </el-row>
          <el-row :gutter="5" align="middle" class="aside-search" style="padding-bottom: 0;">
            <el-col :span="12">
              <el-input v-model="formData.assemblyBatchNo" @keyup.enter="confirmClick" placeholder="流程号"></el-input>
            </el-col>
            <el-col :span="12">
              <DialogPicker :listData="selectOpt" @submit="setSelect" @load-data="loadData"
                :icon="true" title="检查状态" v-model="formData.taskLabel" :cancle="false">
              </DialogPicker>
            </el-col>

          </el-row>
          <el-row align="middle" justify="end" class="aside-search">
            <el-col :span="16">
              <el-pagination :total="isPagination.total" v-model:current-page="pageNum"
                :page-size="isPagination.pageSize" layout="total, prev, pager, next ,slot" background small
                :pager-count="5" style="margin: 0 0 0 auto;"></el-pagination>
            </el-col>
            <el-col :span="8" style="padding-top: 0.05rem;">
              <el-button type="success" size="small" @click="selectAll">{{ selectStatus ? '全选' : '取消' }}</el-button>
              <el-button type="primary" size="small" @click="Add">提交</el-button>
            </el-col>

          </el-row>

          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" @click-card="cardClick"
            :show-check="true" :card-class-name="cardClass">
            <template #default="{row}">
              <el-row style="padding:0px 20px 10px 0px;" justify="end">
                <el-button type="primary" size="small" @click.stop="LookData(row)">详 情</el-button>
              </el-row>
            </template>
          </ListCard>
        </div>

      </div>
      <van-popup v-model:show="showPicker" position="bottom">
        <van-form @submit="submitForm" class="form-popup">  
            <el-row class="popup-form-item fx-b-c">
              <el-col :span="8" class="popup-form-label">
                筒身内部清洁度:
              </el-col>
              <el-col :span="16">
                <DialogPicker :listData="userList" @submit="(val,lab) => { userForm.checkA = val; userForm.checkALabel = lab; }"
                  :filter="true" title="负责人" v-model="userForm.checkALabel">
                </DialogPicker>
              </el-col>
            </el-row>

            <el-row class="popup-form-item fx-b-c">
              <el-col :span="8" class="popup-form-label">
                管子内部清洁度:
              </el-col>
              <el-col :span="16">
                <DialogPicker :listData="userList" @submit="(val,lab) => { userForm.checkB = val; userForm.checkBLabel = lab; }" 
                  :filter="true" title="负责人" v-model="userForm.checkBLabel">
                </DialogPicker>
              </el-col>
            </el-row>

            <el-row class="popup-form-item fx-b-c">
              <el-col :span="8" class="popup-form-label">
                表面一次清理:
              </el-col>
              <el-col :span="16">
                <DialogPicker :listData="userList" @submit="(val, lab) => { userForm.checkC = val; userForm.checkCLabel = lab; }" 
                  :filter="true" 
                  title="负责人" v-model="userForm.checkCLabel">
                </DialogPicker>
              </el-col>
            </el-row>

            <el-row class="popup-form-item fx-b-c">
              <el-col :span="8" class="popup-form-label">
                表面二次清理:
              </el-col>
              <el-col :span="16">
                <DialogPicker :listData="userList" @submit="(val, lab) => { userForm.checkD = val; userForm.checkDLabel = lab; }" 
                  :filter="true" 
                  title="负责人" v-model="userForm.checkDLabel">
                </DialogPicker>
              </el-col>
            </el-row>

            <div style="margin: 16px 10%;width:80%;position: absolute;bottom: 0.1rem;">
              <van-button round block type="primary" native-type="submit">
                保存
              </van-button>
            </div>
            
        </van-form>
      </van-popup>
      

    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onActivated } from "vue";
import ListCard from "@/components/listCard.vue";
import { $get, $post } from '@/utils/request'
import { useRouter } from "vue-router";
import { reactive } from "vue";
import { ElLoading, ElMessage } from "element-plus";
import { filterParmsFormat } from "@/utils/tool";
import DialogPicker from "@/components/DialogPicker.vue";
const router = useRouter();


/* ✨ 默认执行函数 */
onActivated(() => {
  // loadData();
  $get(`/api/dgmompt/dgmomgl/v1.0/AutomaticWelding/getUsers/1/999`, false)
    .then((res: any) => {
      if (res.data.length === 0) {
        ElMessage.warning('当前登录账号未绑定班组')
      } else {
        userList.value = res.data;
        userList.value.forEach((v: any) => { 
          v.value = v.id;
          v.label = v.momusername;
        })
        loadData();
      }
    })
});

// =========== 1.头部搜索 ===========

// 搜索
function confirmClick() {
  isPagination.pageNumber = 1;
  loadData();
}
// 表单值
let formData = reactive<any>({
  taskStatus: "", //完工状态
  taskLabel: "全部", //任务标签
  specialQcStatus: "0", //特殊质检状态
  qcFormTemplateName:"101集箱完工检查记录",
  jobNumber: "", //工号
  partDrawingNumber: "", //部件图号
  assemblyBatchNo: "", //流程号
})
const userForm = reactive<any>({
  checkA: "",
  checkALabel:"",
  checkB:"",
  checkBLabel:"",
  checkC:"",
  checkCLabel:"",
  checkD:"",
  checkDLabel:"",
});
let selectStatus = ref(true);// 是否全选
const selections = ref<any[]>([]);// 选中的数据

// 状态选择
let selectOpt: any[] = [{ label: '全部', value: '' },{ label: '未检查', value: '0' }, { label: '部分检查', value: '1' }, { label: '检查完成', value: '2' }];
const setSelect = (val: string,label:string) => {
  formData.specialQcStatus = val;
  formData.taskLabel = label;
}

// 人员选择
let showPicker = ref(false);
let userList = ref<any[]>([]);

// 分页器
const isPagination = reactive({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [10, 20, 30, 50],
  total: 0,
})
// 页数
let pageNum = computed({
  get() {
    return isPagination.pageNumber;
  },
  set(val: number) {
    if (isPagination.pageNumber == val) {
      return;
    }
    isPagination.pageNumber = val;
    loadData();
  }
})

const statusOpt = ["未检查", "部分检查", "检查完成"]

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
}
let listData = ref<listType[]>([
])
// 卡片字段
let fieldConf = [{
  prop: "jobNumber",
  label: "工号:",
}, {
  prop: "partDrawingNumber",
  label: "部件图号:"
}, {
  label: "流程号:",
  prop: "assemblyBatchNo",
}, {
  label: "检查状态:",
  prop: "specialQcStatus",
  format: (val: any) => statusOpt[val],
},]

// 查询
async function loadData() {
const query = filterParmsFormat([
      { compare: 0, filed: "taskStatus", value: formData.taskStatus },
      { compare: 0, filed: "specialQcStatus", value: formData.specialQcStatus },
      { compare: 6, filed: "jobNumber", value: formData.jobNumber },
      { compare: 6, filed: "partDrawingNumber", value: formData.partDrawingNumber },
      { compare: 6, filed: "assemblyBatchNo", value: formData.assemblyBatchNo },
      { compare: 6, filed: "qcFormTemplateName", value: formData.qcFormTemplateName },
    ],isPagination)
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/normalqctaskpage_frm/extension/filter', query)
  listData.value = res.returnValue.result || [];
  isPagination.total = res.returnValue.pagination.totalCount || 0;
}

// 添加
function Add() {
  selections.value = listData.value.filter((v: any) => v.check);
  if (selections.value.length === 0) {
    ElMessage.warning("请先选中数据");
    return;
  }

  userForm.checkA = "";
  userForm.checkALabel = "";
  userForm.checkB = "";
  userForm.checkBLabel = "";
  userForm.checkC = "";
  userForm.checkCLabel = "";
  userForm.checkD = "";
  userForm.checkDLabel = "";
  const select = selections.value.map((v: any) => v.id);

  const laodingserver = ElLoading.service({text: '查询信息中...'});
  Promise.all(select.map((id: any) => {
    const query = filterParmsFormat([{
      compare: 0,
      filed: "weldQcTaskId",
      value: id,
    }])
    return $post("/api/dgmompt/dgmomgl/v1.0/specialfinalqcpage_frm/extension/filter", query, false).then((res: any) => { 
      if (res.returnValue.result) {
        res.returnValue.result.forEach((item:any)=> {
          if (item.itemName === "筒身内部清洁度") {
            userForm.checkA = item.itemValue;
            userForm.checkALabel = item.userName ;
          } else if (item.itemName === "管子内部清洁度") {
            userForm.checkB = item.itemValue ;
            userForm.checkBLabel = item.userName;
          } else if (item.itemName === "表面一次清理") {
            userForm.checkC = item.itemValue ;
            userForm.checkCLabel = item.userName;
          } else if (item.itemName === "表面二次清理") {
            userForm.checkD = item.itemValue;
            userForm.checkDLabel = item.userName ;
          }
        });
      }
    })  
  })).then(() => {
    laodingserver.close();
    console.log('=>',userForm);
    showPicker.value = true;
  }).catch(() => {
    laodingserver.close();
  })

}

// 查看详情
function LookData(row: any) {
  router.push({ name: 'FinalInspectionD', state: { id: row.id } });
}


//点击卡片
function cardClick(row: any) {
  row.check = !row.check;
  selections.value = listData.value.filter((v: any) => v.check);
  
  if (selections.value.length > 1) {
    const flag = selections.value.some((v: any) => v.specialQcStatus === '1');
    console.log('=>',selections.value,flag);
    if (flag) {
      ElMessage.warning("部分检查的数据不允许批量操作");
    }
    row.check = !row.check;
    return;
  }
}

// 全选
function selectAll() {
  const flag = selectStatus.value;
  listData.value.forEach((v: any) => { v.check = flag });
  selectStatus.value = !flag;
}

// 提交
function submitForm() { 
  const body = {
    weldQcTaskIds: selections.value.map((v: any) => v.id),
    specialFinalQcValues: [{
      itemName: "筒身内部清洁度",
      itemValue: userForm.checkA,
    },{
      itemName: "管子内部清洁度",
      itemValue: userForm.checkB,
    },{
      itemName: "表面一次清理",
      itemValue: userForm.checkC,
    },{
      itemName: "表面二次清理",
      itemValue: userForm.checkD,
    },].filter(v=>v.itemValue)
  }

  $post("/api/dgmompt/dgmomgl/v1.0/qcPerform/weldQcTask/specialFinalQc",body).then(() => {
    ElMessage.success("保存成功");
    showPicker.value = false;
  })
}

const cardClass = (row: any) => {
  if (row.check) {
    return 'green slotBtm';
  } else {
    return 'slotBtm';
  }
}
</script>

<style scoped>
.pd-btm {
  padding-bottom: 10px;
}

.form-popup {
  min-height: 140px;
  padding: 20px 0 100px 0;
}
.popup-form-item{
  margin-bottom: 10px;
  padding-right: 20px;
}
.popup-form-label{
  font-size: 16px;

}
</style>