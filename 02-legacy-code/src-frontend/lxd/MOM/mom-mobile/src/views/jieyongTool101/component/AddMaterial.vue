<template>
  <el-drawer v-model="visible" direction="btt" size="90%" class="drawer-header" :before-close="cancel"
    modal-class="small-modal">
    <div class="fx-col" style="height: 93%;">
      <el-row :gutter="5" align="middle">
        <div class="el-col el-col-12 search-col" style="padding-right: 5px;">
          <el-input v-model="formData.momModelNumber" @keyup.enter="submitForm" placeholder="型号">
          </el-input>
        </div>
        <div class="el-col el-col-12 search-col" style="padding-right: 5px;">
          <el-input v-model="formData.mommaterialcode" @keyup.enter="submitForm" placeholder="编码">
            <template #append>
              <el-icon @click="openCamera" style="color:#409eff ;">
                <FullScreen />
              </el-icon>
            </template>
          </el-input>
        </div>
      </el-row>
      <el-row :gutter="5" align="middle">
        <div class="el-col el-col-24 search-col" style="padding-right: 5px;">
          <el-input v-model="formData.momMaterialName" @keyup.enter="submitForm" placeholder="名称">
            <template #append>
              <el-icon @click="submitForm" style="color:#409eff ;">
                <Search />
              </el-icon>
            </template>
          </el-input>
        </div>
      </el-row>

      <FormCard :Data="listData" :field-conf="fieldConf" :column="2" @click-card="cardClick"
        :card-class-name="cardClass">
        <template #footer>
          <span style="color: #999;" v-if="noMore">没有更多数据了</span>
          <el-button link type="primary" @click="loadMore" v-else>继续加载更多</el-button>
        </template>
      </FormCard>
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
import { $get, $post } from "@/utils/request";
import FormCard from "@/components/FormCard.vue";
import { ElMessage } from "element-plus";
import { scanQRCode } from "@/utils/tool";

const emit = defineEmits<{
  (event: 'close'): void,
  (event: 'submit', arr: Array<any>): void,
}>();

/* ✨ 变量 */

let visible = ref(false);
const noMore = ref(false); //没有更多数据了

// 表单值
const formData = reactive({
  momMaterialName: "",//名称
  momType: "",//分类
  momModelNumber: "",// 型号
  hwName: "",// 货位
  isZero: 1,// 库存是否为零
  currentPage: 1,
  pageSize: 100,
  momTypeNew: "",// 类型
  cjId: "",// 车间
  mommaterialcode: "",// 编码
  ckId: "",// 仓库
})

let listData = ref<any[]>([]); // 用于展示，最后仅通过check状态值判断是否被选中
// 卡片字段
let fieldConf = [{
  label: "物料名称:",
  prop: "mommaterialname",
}, {
  label: "编码:",
  prop: "mommaterialcode",
}, {
  label: "分类:",
  prop: "momtype",
}, {
  label: "货区:",
  prop: "momreservoirareaname",
}, {
  label: "可用库存:",
  prop: "momphysicalinventory",
}, {
  label: "货位:",
  prop: "momgoodsallocation",
}, {
  label: "型号:",
  prop: "mommodelnumber",
}, {
  label: "单位:",
  prop: "momunit",
},]

const selections = ref<any[]>([]); // 选中的数据
/* ✨ 函数 */

// 初始化
function initData(select: any[]/*父组件改变了选中状态*/, momTypeNew: string, ckId: string) {
  formData.momTypeNew = momTypeNew;
  formData.ckId = ckId;
  if (select.length !== 0) {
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
  } else {
    $get("/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo").then(res => {
      if (res.data.length === 0) {
        ElMessage.error("当前用户没有默认车间");
        return;
      }
      formData.cjId = res.data[0].id;
      submitForm();
    })
  }
  visible.value = true;
}

// 查询
function loadData() {
  $post(`/api/dgmompt/dgmomgl/v1.0/toolsAndFixtures/toolsAndFixturesService/getKCDataList`, formData).then(res => {
    if (res.result) {
      if (formData.currentPage === 1) {
        listData.value = res.result;
      } else {
        Array.prototype.concat(listData.value, res.result);
      }
      noMore.value = listData.value.length === res.total;
    }
  })
}

// 提交查询
function submitForm() {
  formData.currentPage = 1;
  loadData();
}

function loadMore() {
  formData.currentPage += 1;
  loadData();
}
// 打开扫码
function openCamera() {
  scanQRCode().subscribe(decodedCode);
}
// 扫码成功回调
function decodedCode(decodedText: any, decodedResult: any) {
  formData.mommaterialcode = decodedText;
  loadData();
}
//点击卡片
function cardClick(row: any, i?: number) {
  if (typeof i === 'number') {
    row.check = true;
  } else {
    row.check = !row.check;
  }
  const flag = selections.value.some(item => item == row);
  if (row.check && !flag) {
    selections.value.push(row);
  }
}

// 取消
function cancel() {
  visible.value = false;
  selections.value = [];
}

// 提交
function submit() {
  const arr = selections.value.filter(item => item.check);
  arr.forEach(item => { item.cjId = formData.cjId });
  emit("submit", arr);
  cancel();
}


/* ✨ 默认执行 */

const cardClass = (row: any) => {
  if (row.check) {
    return 'green not-mg';
  } else {
    return 'not-mg';
  }
}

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

.load-text {
  width: 100%;
  text-align: center;
}

.load-text>.txt {
  font-size: 14px;
}
</style>