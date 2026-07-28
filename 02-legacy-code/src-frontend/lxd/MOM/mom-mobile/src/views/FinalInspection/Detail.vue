<template>
  <div class="mobileForm fx-col">
    <!-- 表单 -->
    <el-form size="large" :model="formData" ref="HeaderSearch" 
      style="padding: 0 ;overflow: auto;" class="fx-fill" label-width="90px" label-position="left">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" :border="true" :small="true">
          </ListCard>
        </div>
      </div>
    </el-form>
  </div>
</template>
<script setup lang="ts">
import ListCard from "@/components/listCard.vue";
import { $post } from "@/utils/request";
import { filterParmsFormat } from "@/utils/tool";
import { onMounted, reactive, ref, } from "vue";

/* ✨ 焊材物料记录 */
onMounted(() => {
  if (history.state.id) {
    parentId.value =  history.state.id;
  }
  loadData();
})

// 表单
const HeaderSearch = ref()/* 声明ref DOM */
let parentId = ref("") //父级id
let formData = reactive({
  applicationsnumber: 0,
})

// 列表字段
let fieldConf = [{
    label: "检查项",
    prop: "itemName",
  },{
    label: "检查人",
    prop: "userName",
  },]
let listData =  ref([]);
// 加载
function loadData() {
  const query = filterParmsFormat([{
    compare: 0,
    filed: "weldQcTaskId",
    value: parentId.value,
  }])
  $post("/api/dgmompt/dgmomgl/v1.0/specialfinalqcpage_frm/extension/filter", query).then((res: any) => { 
    listData.value = res.returnValue.result;
  })
}

</script>

<style scoped>
.btn-group {
  width: 100%;
  height: 80px;
  position: absolute;
  bottom: 0;
  left: 0;
  padding-top: 20px;
  padding-bottom: 25px;
  border-top: 1px solid rgba(57, 66, 100, .08);
}

.mobileForm {
  position: relative;
  height: 100%;
  overflow: auto;
  background-color: #fff;
}

.header-search {
  padding-bottom: 10px;
}

.head-box {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 500;
  max-width: 100%;
  white-space: nowrap;
  text-overflow: ellipsis;
  color: #333;
  font-size: 17px;
}

.head-box::after {
  content: '';
}
</style>
