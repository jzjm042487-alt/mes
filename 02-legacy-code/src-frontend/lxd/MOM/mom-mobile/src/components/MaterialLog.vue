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
import { onMounted, reactive, ref, } from "vue";

/* ✨ 焊材物料记录 */
onMounted(() => {
  if (history.state.params) {
    const params = JSON.parse(history.state.params);
    routeQuery.value=params;
  }
  loadData();
})

// 表单
const HeaderSearch = ref()/* 声明ref DOM */
let routeQuery = ref([]) //上一个页面的传参
let formData = reactive({
  applicationsnumber: 0,
})

// 列表字段
let fieldConf = [
{
    label: "物料名称",
    prop: "mommaterialname",
  },  {
    label: "牌号",
    prop: "momweldingmaterialgrade",
  }, {
    label: "规格",
    prop: "momspecifications",
  },{
    label: "单位",
    prop: "momunit",
  }, {
    label: "库区:",
    prop: "momreservoirareaname",
  }, {
    label: "货位:",
    prop: "momgoodsallocationname",
  },{
    label: "检验编码",
    prop: "mominspectioncode",
  },{
    label: "数量",
    prop: "momquantity",
  },]
let listData =  ref([]);
// 加载
async function loadData() {
  listData.value=routeQuery.value; 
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
