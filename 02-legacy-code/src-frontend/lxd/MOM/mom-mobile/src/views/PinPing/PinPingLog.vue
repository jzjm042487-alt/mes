<template>
  <div class="mobileForm fx-col">
    <!-- 表单 -->
    <el-form size="large" :model="formData" ref="HeaderSearch" :rules="formRules"
      style="padding: 0 ;overflow: auto;" class="fx-fill" label-width="90px" label-position="left">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" >
            <template #default="{row}">
                <el-table :data="row.bgjlDetailData" style="padding-bottom: 20px;"
                 border >
                  <el-table-column label="姓名" prop="username" align="center"></el-table-column>
                  <el-table-column label="班组" prop="teamname" align="center"></el-table-column>
                  <el-table-column label="结束时间" prop="endtime" align="center">
                    <template #default="{row}">{{row.endtime.substring?row.endtime.substring(0,10):''}}</template>
                  </el-table-column>
                </el-table>
              </template>
          </ListCard>
        </div>
      </div>
    </el-form>
  </div>
</template>
<script setup lang="ts">
import ListCard from "@/components/listCard.vue";
import { onMounted, reactive, ref, } from "vue";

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
    label: '',
    prop: 'spelling',
    span:2,
    align:'center',
    html:(val:string,row:any)=>{
      let html='';
      let arr=val===null?[]:val.split('+');
      html+=arr.map((item)=>`<b style='border:1px solid;border-radius:50%;padding:0 6.5px;color:#ee3f4d;font-size:20px'>${item}</b>`).join('+');
      return html
    }
  }, ]
let listData =  ref([]);
// 加载
async function loadData() {
  routeQuery.value.forEach((item:any)=>{item.checked=false})
  listData.value=routeQuery.value; 
}

//表单校验规则
const formRules = reactive({
  applicationsnumber: [
    { required: true, message: '请填写数量', trigger: 'blur' },
  ],
})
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
