<template>
  <van-popup v-model:show="visible" position="bottom" class="bihou-drawer" @closed="cancel" style="height: 85%;"
    closeable>
    <div class="fx-col popup-header" style="height: 90%;">
      <div class="title">壁厚检查记录</div>
      <el-divider style="margin: 0;"></el-divider>
      <ListCard :Data="listData" :field-conf="fieldConf" :column="2" :card-class-name="cardClass">
      </ListCard>
    </div>
    <!-- 底部按钮 -->
    <el-divider style="margin: 0;"></el-divider>
    <el-row justify="space-around" class="btn-group" style="width: 100%;padding-top: 0.1rem;" v-show="!activeTab">
      <el-button type="success" style="width: 90%;" @click="submitConfirm" round>
        壁厚检查完成
      </el-button>
    </el-row>
  </van-popup>
</template>
<script lang="ts" setup>
import { ref } from "vue";
import ListCard from "@/components/listCard.vue";
import { $post, } from "@/utils/request";
import { ElMessage, ElMessageBox } from "element-plus";

defineProps({
  activeTab:Number
})
/* ✨ 变量 */

let visible = ref(false);

let headData = {momjobnumber:"",mompartsdrawingnumber:""}; // 父页面数据
let listData = ref<any[]>([]); // 用于展示，最后仅通过check状态值判断是否被选中
// 卡片字段
let fieldConf = [{
  label: "材质:",
  prop: "mommaterial",
}, {
  label: "规格:",
  prop: "momspecification",
}, {
  label: "抽检根数:",
  prop: "momcjgs",
}, {
  label: "抽检比例:",
  prop: "momcjbl",
  format:(val:any)=>val+"%"
}, {
  label: "已检根数:",
  prop: "yjnumber",
}, {
  label: "已检比例:",
  prop: "yjbl",
  format:(val:any)=>val+"%"
}, {
  label: "管子根数:",
  prop: "momrootnumber",
},]

const cardClass = (row: any) => {
  if (row.check) {
    return 'green not-mg';
  } else {
    return 'not-mg';
  }
}
/* ✨ 函数 */

// 初始化
function initData(form: { momjobnumber: string, mompartsdrawingnumber: string }) {
  headData = form;
  $post(`/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/findPfbInfo`, {
    "momjobnumber": form.momjobnumber,
    "mompartsdrawingnumber": form.mompartsdrawingnumber,
  }).then((res) => {
    if (res.data) {
      listData.value = res.data;
      visible.value = true;
    } else {
      ElMessage.warning('暂无记录');
    }
  })
}

// 取消
function cancel() {
  listData.value = [];
  visible.value = false;
}

// 提交
function submit() {
  $post(`/api/dgmompt/dgmomgl/v1.0/mom/WallThickness/checkWallThicknessWc`, {
    "momjobnumber": headData.momjobnumber,
    "mompartsdrawingnumber": headData.mompartsdrawingnumber,
  }).then((res) => {
    if (res.code === 200) {
      ElMessage.success('壁厚检查完成');
    }
  })
  visible.value = false;
}
function submitConfirm() {
  const flag = listData.value.some((item) => {
    return item.yjnumber<item.momcjgs || item.yjbl<item.momcjbl;
  });
   if (flag) {
     ElMessageBox.confirm('存在未完成的壁厚检查记录，是否继续？', '系统提示', {
       confirmButtonText: '确认',
       cancelButtonText: '取消',
       type: 'warning'
     }).then(() => {
       submit();
     }).catch((err) => {
     })
   }
}

/* ✨ 默认执行 */



defineExpose({
  initData,
})
</script>

<style>
.bihou-drawer {
  background-color: #fafafa;
  padding: 20px 20px 0 20px;
  height: 60%;
  overflow: hidden;
}

.popup-header>.title {
  font-size: 14px;
  padding-bottom: 10px;
  color: var(--igix-primary);
}
</style>