<template>
  <el-drawer v-model="visible" direction="btt" size="95%" class="drawer-header" :before-close="cancel" modal-class="small-modal index99">
    <div class="fx-col" style="height: 93%;">
      <el-row :gutter="5" align="middle">
        <div class="el-col el-col-12 search-col" style="padding-right: 5px;">
          <DialogPicker :loading="selectLoad" :listData="selectOpt" @submit="(val: string) => { setSelect(0, val) }"
            title="工号" @init="getSelectOpt(0)" v-model="formData.momjobnumber" :filter="true"></DialogPicker>
        </div>
        <div class="el-col el-col-12 search-col">
          <div class="filter-item fx-s-c">
            <DialogPicker :loading="selectLoad" :listData="selectOpt" @submit="(val: string) => { setSelect(1, val) }"
              title="部件图号" @init="getSelectOpt(1)" v-model="formData.mompartno" ></DialogPicker>
          </div>
        </div>
      </el-row>
      <el-row :gutter="5" align="middle" style="margin-bottom: 0.05rem;">
        <div class="el-col el-col-12 search-col" style="padding-right: 5px;">
          <div class="filter-item fx-s-c">
            <DialogPicker :loading="selectLoad" :listData="selectOpt" @submit="(val: string) => { setSelect(2, val) }"
              title="零件图号" @init="getSelectOpt(2)" v-model="formData.momcompno" ></DialogPicker>
          </div>
        </div>
        <div class="el-col el-col-12 search-col">
          <div class="filter-item fx-s-c">
            <DialogPicker :loading="selectLoad" :listData="selectOpt" @submit="(val: string) => { setSelect(3, val) }"
              @load-data="loadData" :icon="true" title="批次号" @init="getSelectOpt(3)" v-model="formData.batno"></DialogPicker>
          </div>
        </div>
      </el-row>
      <ListCard :Data="listData" :field-conf="fieldConf" :column="6" :card-class-name="cardClass"
        @click-card="cardClick" :show-back="visible">
      </ListCard>
    </div>
    <!-- 底部按钮 -->
    <el-row justify="space-around" class="btn-group">
      <el-button style="width: 40%;" @click="cancel"> 取 消 </el-button>
      <el-button type="primary" style="width: 40%;" @click="submit">
        确 认
      </el-button>
    </el-row>
  </el-drawer>
</template>
<script lang="ts" setup>
import { onMounted, reactive, ref } from "vue";
import ListCard from "@/components/listCard.vue";
import { $post, } from "@/utils/request";
import DialogPicker from "@/components/DialogPicker.vue";
import { ElMessage } from "element-plus";

const emit = defineEmits<{
  (event: 'close'): void,
  (event: 'submit', arr: Array<any>): void,
}>();

/* ✨ 变量 */

let visible = ref(false);
const selectOpt = ref<any[]>([]);// 列表
const selectLoad = ref(false);

// 表单值
const formData = reactive({
  "batno": "",//批次号
  "momjobnumber": "",
  "mompartno": "",
  "momcompno": "",
  "momtype": "6",
})

let listData = ref<any[]>([]); // 用于展示，最后仅通过check状态值判断是否被选中
// 卡片字段
const fieldConf = [{
  label: "工号:",
  prop: "momjobnumber",
  span: 2,
}, {
  label: "部件图号:",
  prop: "mompartno",
  span: 4,
}, {
  label: "零件图号:",
  prop: "momcompno",
  span: 6,
}, {
  label: "材质:",
  prop: "mommaterialquality",
  span: 3,
}, {
  label: "规格:",
  prop: "momspecifications",
  span: 3,
}, {
  label: "批次号:",
  prop: "batno",
  span: 3,
}, {
  label: "数量:",
  prop: "momnumber",
  span: 3,
},]

const cardClass = (row: any) => {
  if (row.check) {
    return 'green ';
  } else {
    return '';
  }
}
/* ✨ 函数 */

// 初始化
function initData(select: any[]/*父组件改变了选中状态*/) {
  if (select.length === 0) {
    visible.value = true;
  } else {
    let idobj: { [id: string]: boolean } = {};
    select.forEach(element => {
      if (element.check === false) {
        idobj[element.id] = true;//这个id需要改变状态
      }
    });
    // 改变选中状态
    listData.value.forEach(item => {
      if (idobj[item.id]) {
        item.check = false;
      }
    });
    visible.value = true;
  }
}

// 查询
async function loadData() {
  if (formData.momjobnumber && formData.mompartno) {
    let res = await $post(`/api/dgmompt/dgmomgl/v1.0/packing/getXBKData`, formData)
    if (res.data) {
      listData.value = res.data;
      listData.value.forEach(v => { v.id = v.did });
    }
  } else {
    ElMessage.warning("请选择工号和部件图号");
  }
}

// 取消
function cancel() {
  visible.value = false;
}

// 提交
function submit() {
  const arr = listData.value.filter(item => item.check);
  emit("submit", arr);
  visible.value = false;
}

// 下拉列表选择后
function setSelect(type: 0 | 1 | 2 | 3, val: string) {
  switch (type) {
    case 0:
      formData.mompartno = "";
      formData.momcompno = "";
      formData.batno = "";
      break;
    case 1:
      formData.momcompno = "";
      formData.batno = "";
      break;
    case 2:
      formData.batno = "";
      break;
    case 3:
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
    "momtype": "6",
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
  $post(`/api/dgmompt/dgmomgl/v1.0/packing/pullDown/${type}`, query, false).then((res) => {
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

//点击卡片
function cardClick(row: any, i?: number) {
  row.check = !row.check;
}

/* ✨ 默认执行 */

//重置
// function reset() {
//   listData.value = [];
//   formData.batno = "";
//   formData.momjobnumber = "";
//   formData.mompartno = "";
//   formData.momcompno = "";
// }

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
</style>
