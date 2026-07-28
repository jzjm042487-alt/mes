<template>
  <el-drawer v-model="visible" direction="btt" size="95%" class="drawer-header" :before-close="cancel"
    modal-class="small-modal">
    <div class="fx-col" style="height: 93%;">
      <el-row :gutter="5" align="middle">
        <div class="el-col el-col-12 search-col" style="padding-right: 5px;">
          <DialogPicker :loading="selectLoad" :listData="selectOpt" @submit="(val: string) => { setSelect(0, val) }"
            title="工号" @init="getSelectOpt(0)" v-model="formData.momjobnumber" :filter="true"></DialogPicker>
        </div>
        <div class="el-col el-col-12 search-col">
          <DialogPicker :loading="selectLoad" :listData="selectOpt" @submit="(val: string) => { setSelect(1, val) }"
            title="部件图号" @init="getSelectOpt(1)" v-model="formData.mompartno" :filter="true"></DialogPicker>
        </div>
      </el-row>
      <el-row :gutter="5" align="middle" style="margin-bottom: 0.2rem;">
        <div class="el-col el-col-12 search-col" style="padding-right: 5px;">
          <DialogPicker :loading="selectLoad" :listData="selectOpt" @submit="(val: string) => { setSelect(2, val) }"
            title="零件图号" @init="getSelectOpt(2)" v-model="formData.momcompno"></DialogPicker>
        </div>
        <div class="el-col el-col-12 search-col">
          <DialogPicker :loading="selectLoad" :listData="selectOpt" @submit="(val: string) => { setSelect(3, val) }"
            @load-data="loadData" :icon="true" title="批次号" @init="getSelectOpt(3)" v-model="formData.batno">
          </DialogPicker>
        </div>
      </el-row>
      <div class="fx-fill fx-warp">
        <el-checkbox v-for="(item) in listData" :key="item.did" v-model="item.check" class="c-box"
          @change="(s: boolean) => { updateCache(s, item) }">
          <template #default>
            <span class="no-label"> {{ item.batno }} </span>
          </template>
        </el-checkbox>
        <p class="load-text" style="color: #999;" v-show="listData.length === 0">
          <span class="txt">暂无数据</span>
        </p>
      </div>
    </div>
    <!-- 底部按钮 -->
    <el-row justify="space-around" class="btn-group">
      <el-button style="width: 40%;" @click="cancel">
        取 消
      </el-button>
      <el-button type="primary" style="width: 40%;" @click="submit">
        确 认
      </el-button>
    </el-row>
  </el-drawer>
</template>
<script lang="ts" setup>
import { onMounted, reactive, ref } from "vue";
import { $post } from "@/utils/request";
import DialogPicker from "@/components/DialogPicker.vue";
import { ElMessage } from "element-plus";

const emit = defineEmits<{
  (event: 'close'): void,
  (event: 'submit', arr: Array<any>): void,
}>();

/* ✨ 变量 */

let visible = ref(false);
const selectLoad = ref(false);
const selectOpt = ref<any[]>([]);// 列表

// 表单值
const formData = reactive({
  "batno": "",//批次号
  "momjobnumber": "",
  "mompartno": "",
  "momcompno": "",
  "momtype": "2",
})

let listData = ref<any[]>([]); // 用于展示，最后仅通过check状态值判断是否被选中
let cacheData: { [id: string]: any } = {}; // 用于记录选中的数据

/* ✨ 函数 */

// 初始化
function initData(select: any[]/*父组件改变了选中状态*/) {
  if (select.length !== 0) {
    let idobj: { [id: string]: boolean } = {};
    select.forEach(element => {
      if (element.check === false) {
        idobj[element.id] = true;//这个id需要改变状态
        delete cacheData[element.id];
      }
    });
    // 改变选中状态
    listData.value.forEach(item => {
      if (idobj[item.id]) {
        item.check = false;
      }
    });
  }
  visible.value = true;
}

// 查询
async function loadData() {
  if (formData.momjobnumber === "" || formData.mompartno === "") {
    return ElMessage.warning("请选择工号、部件号")
  }
  let res = await $post(`/api/dgmompt/dgmomgl/v1.0/Hydraulic101/getXBKData`, formData)
  if (res.data) {
    listData.value = res.data;
    listData.value.forEach(v => {
      v.id = v.did;
      v.formid = res.formid;
      if (cacheData[v.id]) {
        v.check = true;
      }
    });
  }
}

// 取消
function cancel() {
  visible.value = false;
}

// 提交
function submit() {
  // 将cacheData数据转为一个数组
  const cacheArr = Object.values(cacheData);
  emit("submit", cacheArr);
  visible.value = false;
}

// 下拉列表选择后
function setSelect(type: 0 | 1 | 2 | 3, val: string) {
  switch (type) {
    case 0:
      formData.momjobnumber = val;
      formData.mompartno = "";
      formData.momcompno = "";
      formData.batno = "";
      getSelectOpt(1);
      break;
    case 1:
      formData.mompartno = val;
      formData.momcompno = "";
      formData.batno = "";
      getSelectOpt(2);
      break;
    case 2:
      formData.momcompno = val;
      formData.batno = "";
      getSelectOpt(3);
      break;
    case 3:
      formData.batno = val;
      break;
    default:
      break;
  }
}
// 获取下拉列表
function getSelectOpt(type: 0 | 1 | 2 | 3) {
  selectLoad.value = true;
  const query = {
    "batno": "",//批次号
    "momjobnumber": "",
    "mompartno": "",
    "momcompno": "",
    "momtype": "2",
  }
  switch (type) {
    case 0:
      break;
    case 1:
      query.momjobnumber = formData.momjobnumber;
      query.mompartno = "";
      query.momcompno = "";
      query.batno = "";
      break;
    case 2:
      query.momjobnumber = formData.momjobnumber;
      query.mompartno = formData.mompartno;
      query.momcompno = "";
      query.batno = "";
      break;
    case 3:
      query.momjobnumber = formData.momjobnumber;
      query.mompartno = formData.mompartno;
      query.momcompno = formData.momcompno;
      query.batno = "";
      break;
    default:
      break;
  }
  $post(`/api/dgmompt/dgmomgl/v1.0/Hydraulic101/pullDown/${type}`, query, false).then((res) => {
    switch (type) {
      // 获取工号
      case 0:
        selectOpt.value = res.data.map((v: any) => {
          return {
            value: v.momjobnumber,
            label: v.momjobnumber,
          }
        })
        break;
      // 获取部件号
      case 1:
        selectOpt.value = res.data.map((v: any) => {
          return {
            value: v.mompartno,
            label: v.mompartno,
          }
        })
        break;
      // 获取零件号
      case 2:
        selectOpt.value = res.data.map((v: any) => {
          return {
            value: v.momcompno,
            label: v.momcompno,
          }
        })
        break;
      // 获取批次号
      case 3:
        selectOpt.value = res.data.map((v: any) => {
          return {
            value: v.batno,
            label: v.batno,
          }
        })
        break;
      default:
        break;
    }
    selectLoad.value = false;
  })

}

// 更新缓存
function updateCache(status: boolean, item: any) {
  if (status) {
    cacheData[item.id] = item;
  } else {
    delete cacheData[item.id];
  }
}
/* ✨ 默认执行 */



onMounted(() => {
})
defineExpose({
  initData,
})
</script>

<style scoped>
.search-col {
  height: 40px;
}

.btn-group {
  width: 100%;
  padding-top: 10px;
  border-top: 1px solid rgba(57, 66, 100, .1);
}

.c-box {
  padding: 20px 7px;
  margin: 5px 10px;
  width: 45%;
  margin-right: 0;
  border: 1px solid rgba(57, 66, 100, .4);
  border-radius: 10px;
  box-sizing: border-box;
  background-color: #fafafa;
  box-shadow: 2px 2px 4px 0 rgba(57, 66, 100, .08);
}

.c-box.is-checked {
  background-color: var(--igix-checked);
}

.c-box.is-checked .no-label {
  color: #333 !important;
}

.fx-warp {
  align-content: flex-start;
  padding-top: 10px;
  padding-bottom: 100px;
}

.no-label {
  font-size: 20px;
  letter-spacing: 4px;
}

.load-text {
  width: 100%;
  text-align: center;
}

.load-text>.txt {
  font-size: 14px;
}
</style>