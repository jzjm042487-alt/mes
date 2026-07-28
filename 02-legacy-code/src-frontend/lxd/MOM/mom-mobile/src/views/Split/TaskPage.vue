<template>
  <div class="body-bg fx-col">
    <!-- 主体列表 -->
    <main class="fx-fill" style="overflow: hidden;">
      <div class="fill-tabs no-search">
        <div class="el-tab-pane fx-col">
          <el-row :gutter="5" align="middle" justify="center" class="aside-search" style="box-shadow: none;">
            <el-col :span="5" class="card-tool">
              管段筛选：
            </el-col>
            <el-col :span="17">
              <el-select v-model="pipesection" @change="pipesection_click" style="width: 100%;" placeholder="请选择">
                <el-option v-for="item in pipesectiondata" :key="item.value" :label="item.label" :value="item.value">
                </el-option>
              </el-select>
            </el-col>
          </el-row>
          <el-divider style="margin: 0;"></el-divider>

          <el-descriptions :column="2" style="padding: 15px 30px 0 30px;">
            <el-descriptions-item :span="2" label="用料长度：L =">{{ routeQuery.momlength }}</el-descriptions-item>
            <el-descriptions-item :span="2" label="材质/规格:">{{ routeQuery.specifications }}</el-descriptions-item>
            <el-descriptions-item label="用料数量:">{{ routeQuery.momplannedquantitys }}</el-descriptions-item>
            <el-descriptions-item label="已完成数量:">{{ routeQuery.momcompletedquantitys }}</el-descriptions-item>
            <el-descriptions-item label="生产状态:">{{ routeQuery.status == 1 ? '生产中' : (routeQuery.status == 2 ? '已完成' :
              '未生产')
              }}</el-descriptions-item>
          </el-descriptions>

          <el-divider><b style="color: #1989fa;">任务信息</b></el-divider>
          <ListCard :Data="listData" :field-conf="fieldConf" :column="2" :card-class-name="() => 'slotBtm'">
            <template #default="{ row }">
              <div style="width: 93%;margin: auto;padding-bottom: 20px;" v-if="editAble">
                <el-row>
                  <el-col :span="17">
                    <el-input size="default" v-model.number="row.applicationsnumber" type="number"
                      placeholder="请输入原材料消耗数"></el-input>
                  </el-col>
                  <el-col :span="7">
                    <el-button size="default" type="primary" @click="Reportingforwork(row)">报工</el-button>
                  </el-col>
                </el-row>
              </div>
            </template>
          </ListCard>


        </div>
      </div>

    </main>
    <!-- 弹窗等 -->
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from "vue";
import ListCard from "@/components/listCard.vue";
import { ElMessage } from "element-plus";
import { $post } from '@/utils/request';
import { useRouter } from "vue-router";
const router = useRouter();


onMounted(() => {
  if (history.state.info) {
    const params = JSON.parse(history.state.info);
    Object.assign(routeQuery.value, params);
    editAble.value = history.state.tab === '0';
    routeQuery.value.momstatus = history.state.tab;
  } else {
    throw new Error('非法跳转！')
  }
  loadData();
})

// =========== 1.头部搜索 ===========

let routeQuery = ref<any>({ momlength: '', status: '' }) //上一个页面的传参
let pipscreen = ref('0')    //筛选默认0
// 标签页
const editAble = ref(false);

// =========== 2.主体列表 ===========
interface listType {
  [x: string]: any,
  id: string,
  name: string,
}
let listData = ref<listType[]>([]);
let reportId = ""; // 报工过的id,用于置顶此条记录 
let pipesection = ref('0')
let pipesectiondata = [{
  value: '0',
  label: '全部'
}, {
  value: '1',
  label: '弯管'
}, {
  value: '2',
  label: '接长管'
}]
// 卡片字段
let fieldConf = [{
  label: '切法:',
  prop: 'mompipesection',
  format: (val: string) => val === null ? '暂无' : val,
  span: 2
}, {
  label: '需求数量:',
  prop: 'momplannedquantity',
  format: (val: string) => val === null ? '0' : val,
}, {
  label: '已完成数:',
  prop: 'momcompletedquantity',
  format: (val: string) => val === null ? '0' : val,
},]


// 报工
function Reportingforwork(row: any) {
  if (row.applicationsnumber < 1) {
    ElMessage({ type: "warning", message: '报工数量不能小于1！' }); return
  } else if (row.applicationsnumber > row.momplannedquantity) {
    ElMessage({ type: "warning", message: '报工数量不能大于需求数量！' }); return
  } else {
    $post('/api/dgmompt/dgmomgl/v1.0/Preparation/reportingForWork', row).then((res) => {
      if (res.status === 200) {
        loadData().then((res) => {
          if (res.data.length === 0) {
            router.go(-1);
          }
        });
        ElMessage({
          type: "success",
          message: '报工成功！'
        })
        reportId = row.fid;
      } else {
        ElMessage({ type: "error", message: res.info });
      }
    })
  }
}

// 查询
async function loadData() {
  let res = await $post('/api/dgmompt/dgmomgl/v1.0/Preparation/getCuttingTaskDetailList', {
    jobnumber: routeQuery.value.jobnumber,
    partsdrawingnumbers: routeQuery.value.partsdrawingnumbers,
    momlength: routeQuery.value.momlength,
    pipscreen: pipscreen.value == '0' ? '0' : pipscreen,
    specifications: routeQuery.value.specifications,
    momstatus: routeQuery.value.momstatus,
  })
  if (res.status == 200 && res.data) {
    routeQuery.value.momcompletedquantitys = 0;
    let topindex = -1;
    res.data.forEach((item: any, i: number) => {
      if (item.fid === reportId) { topindex = i }
      item.applicationsnumber = item.momplannedquantity - item.momcompletedquantity;
      item.momplannedquantitys = item.momplannedquantity;
      item.momcompletedquantitys = item.momcompletedquantity;
      routeQuery.value.momcompletedquantitys += item.momcompletedquantity * 1;
    });
    listData.value = res.data;
    if (topindex >= 0) {
      let toprow = listData.value.splice(topindex, 1)[0];
      listData.value.unshift(toprow);
    }
  }
  return res
}

// 点击筛选下拉数据
function pipesection_click(e: any) {
  pipscreen = e
  console.log(pipscreen)
  loadData()

}


</script>

<style scoped>
.flexs {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.fieldConf_header {
  text-align: left;
  padding-top: 10px;
}

.pd-btm {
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

.aside-search {
  max-height: 55px;
  width: 100%;
  background-color: #fff;
  margin-top: 10px;
  padding-bottom: 10px;
  box-shadow: 2px 2px 4px 0 rgba(57, 66, 100, .08);
}
</style>